package com.anthropic.bedrock.backends

import com.anthropic.aws.auth.AwsAuthUtil
import com.anthropic.backends.Backend
import com.anthropic.core.checkRequired
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.bodyToJson
import com.anthropic.core.http.json
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicException
import com.anthropic.internal.credentials.fetchCredentials
import com.fasterxml.jackson.core.JsonProcessingException
import java.util.Optional
import kotlin.jvm.optionals.getOrNull
import software.amazon.awssdk.auth.credentials.AwsCredentials
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
import software.amazon.awssdk.regions.Region

/**
 * The Bedrock Mantle backend that manages the AWS credentials or API key required to access
 * Anthropic's AI models via the Bedrock Mantle service and signs requests using AWS SigV4.
 *
 * Only the Messages API (`/v1/messages`) and its subpaths are supported on Bedrock Mantle.
 *
 * Unless using an API key, requests are cryptographically signed using credentials issued by AWS.
 * These can be provided via system properties, environment variables, or other AWS facilities. They
 * can be resolved automatically by the default AWS provider chain by calling [Builder.fromEnv].
 * Alternatively, a custom AWS credentials provider can be configured on the builder.
 *
 * If using an API key, the key can be set directly, or provided via the `AWS_BEARER_TOKEN_BEDROCK`
 * environment variable (falls back to `ANTHROPIC_AWS_API_KEY`).
 *
 * Both the credentials (or API key) and the region can be resolved independently and passed to
 * [Builder.awsCredentials] (or [Builder.apiKey]) and [Builder.region] should an alternative method
 * of resolution be required.
 *
 * See the AWS documentation for details on how to configure AWS credentials.
 */
class BedrockMantleBackend
private constructor(
    private val awsCredentialsProvider: AwsCredentialsProvider?,
    private val apiKey: String?,
    private val region: Region?,
    private val skipAuth: Boolean,
    private val baseUrlOverride: String?,
) : Backend {

    private val jsonMapper = jsonMapper()

    fun awsCredentialsProvider(): Optional<AwsCredentialsProvider> =
        Optional.ofNullable(awsCredentialsProvider)

    fun apiKey(): Optional<String> = Optional.ofNullable(apiKey)

    fun region(): Optional<Region> = Optional.ofNullable(region)

    fun skipAuth(): Boolean = skipAuth

    companion object {
        /** The AWS SigV4 service signing name for the Bedrock Mantle service. */
        private const val SERVICE_SIGNING_NAME = "bedrock-mantle"

        private const val HEADER_AUTHORIZATION = "authorization"
        private const val HEADER_USER_PROFILE_ID = "anthropic-user-profile-id"
        private const val ENV_API_KEY = "AWS_BEARER_TOKEN_BEDROCK"
        private const val ENV_API_KEY_FALLBACK = "ANTHROPIC_AWS_API_KEY"
        private const val ENV_BASE_URL = "ANTHROPIC_BEDROCK_MANTLE_BASE_URL"

        private val USER_PROFILE_ID_BODY_PATHS =
            setOf(listOf("v1", "messages"), listOf("v1", "messages", "count_tokens"))

        @JvmStatic fun builder() = Builder()

        @JvmStatic fun fromEnv() = builder().fromEnv().build()
    }

    fun awsCredentials(): AwsCredentials =
        awsCredentialsProvider?.let { fetchCredentials(it::resolveCredentials) }
            ?: throw IllegalStateException("AWS credentials provider was not set.")

    override fun supportsMessageThreads(): Boolean = false

    override fun baseUrl(): String {
        if (baseUrlOverride != null) return baseUrlOverride
        checkNotNull(region) { "No region configured to derive base URL." }
        return "https://bedrock-mantle.${region.id()}.api.aws/anthropic"
    }

    override fun openTelemetryProviderName(): String = "aws.bedrock"

    override fun openTelemetryPlatform(): Optional<String> = Optional.of("bedrock")

    override fun prepareRequest(request: HttpRequest): HttpRequest {
        if (request.pathSegments.getOrNull(1) == "user_profiles") {
            throw AnthropicException("Service is not supported for Bedrock Mantle: user_profiles.")
        }

        return moveUserProfileIdToBody(request)
    }

    // Bedrock Mantle reads the user profile from the body and does not pass the header through.
    private fun moveUserProfileIdToBody(request: HttpRequest): HttpRequest {
        val userProfileIds = request.headers.values(HEADER_USER_PROFILE_ID)
        if (userProfileIds.isEmpty() || request.pathSegments !in USER_PROFILE_ID_BODY_PATHS) {
            return request
        }

        val jsonBody =
            try {
                bodyToJson(jsonMapper, request.body().getOrNull())
            } catch (_: JsonProcessingException) {
                null
            } ?: return request

        if (!jsonBody.has("user_profile_id")) {
            jsonBody.put("user_profile_id", userProfileIds.joinToString(", "))
        }

        return request
            .toBuilder()
            .removeHeaders(HEADER_USER_PROFILE_ID)
            .body(json(jsonMapper, jsonBody))
            .build()
    }

    override fun authorizeRequest(request: HttpRequest): HttpRequest {
        if (skipAuth) {
            return request
        }

        // Authorization already provided (e.g. by an interceptor) wins over backend credentials.
        if (request.headers.names().contains(HEADER_AUTHORIZATION)) {
            return request
        }

        if (awsCredentialsProvider != null) {
            return AwsAuthUtil.signRequestWithSigV4(
                request,
                awsCredentials(),
                checkRequired("region", region),
                SERVICE_SIGNING_NAME,
            )
        }

        if (apiKey != null) {
            return AwsAuthUtil.authorizeWithApiKey(request, apiKey)
        }

        throw IllegalStateException("AWS credentials provider or API key must be set.")
    }

    override fun close() {}

    /**
     * A builder for a [BedrockMantleBackend] used to connect an Anthropic client to the Bedrock
     * Mantle backend service.
     *
     * The AWS credentials and region can be extracted from the environment and set on the builder
     * by calling [fromEnv] before calling [build] to create the [BedrockMantleBackend].
     * Alternatively, set the AWS credentials and region explicitly via [awsCredentials] and
     * [region] before calling [build]. A custom AWS credentials provider can be passed to [fromEnv]
     * or [awsCredentialsProvider].
     *
     * You should set _either_ the AWS credentials provider _or_ the API key, but not both. If both
     * are set, an error will occur.
     */
    class Builder internal constructor() {
        private val signIn = AwsSignInOptions()
        private var skipAuth: Boolean = false

        /**
         * Resolves the AWS credentials from the environment, or other sources configured by the
         * credentials provider.
         *
         * Auth resolution follows a 5-level precedence order:
         * 1. [apiKey] set directly on the builder -> API key mode
         * 2. [awsAccessKey] + [awsSecretAccessKey] set on the builder -> SigV4 with explicit creds
         * 3. [awsProfile] set on the builder -> SigV4 with named profile
         * 4. `AWS_BEARER_TOKEN_BEDROCK` env var (falls back to `ANTHROPIC_AWS_API_KEY`) -> API key
         *    mode (only when no explicit auth constructor args were provided)
         * 5. Default AWS credential chain -> SigV4
         *
         * The base URL is resolved from `ANTHROPIC_BEDROCK_MANTLE_BASE_URL`.
         */
        @JvmOverloads
        fun fromEnv(awsCredentialsProvider: AwsCredentialsProvider? = null) = apply {
            signIn.resolveFromEnv(
                awsCredentialsProvider,
                getEnv(ENV_API_KEY) ?: getEnv(ENV_API_KEY_FALLBACK),
                getEnv(ENV_BASE_URL),
            )
        }

        @Suppress("EnvironmentReadOutsideFromEnv")
        @JvmSynthetic
        internal fun getEnv(name: String): String? = System.getenv(name)

        fun awsCredentialsProvider(awsCredentialsProvider: AwsCredentialsProvider) = apply {
            signIn.awsCredentialsProvider = awsCredentialsProvider
        }

        fun awsCredentials(awsCredentials: AwsCredentials) =
            awsCredentialsProvider(AwsAuthUtil.providerOf(awsCredentials))

        fun awsAccessKey(awsAccessKey: String) = apply { signIn.awsAccessKey = awsAccessKey }

        fun awsSecretAccessKey(awsSecretAccessKey: String) = apply {
            signIn.awsSecretAccessKey = awsSecretAccessKey
        }

        fun awsSessionToken(awsSessionToken: String?) = apply {
            signIn.awsSessionToken = awsSessionToken
        }

        fun awsProfile(awsProfile: String) = apply { signIn.awsProfile = awsProfile }

        fun apiKey(apiKey: String) = apply { signIn.apiKey = apiKey }

        fun region(region: Region) = apply { signIn.region = region }

        fun skipAuth(skipAuth: Boolean) = apply { this.skipAuth = skipAuth }

        fun baseUrl(baseUrl: String) = apply { signIn.baseUrl = baseUrl }

        fun build(): BedrockMantleBackend {
            signIn.complete(skipAuth)
            return BedrockMantleBackend(
                signIn.awsCredentialsProvider,
                signIn.apiKey,
                signIn.region,
                skipAuth,
                signIn.baseUrl,
            )
        }
    }
}

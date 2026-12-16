package com.anthropic.bedrock.backends

import com.anthropic.backends.Backend
import com.anthropic.bedrock.backends.BedrockBackend.Companion.HEADER_PAYLOAD_CONTENT_TYPE
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.bodyToJson
import com.anthropic.core.http.json
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.AnthropicIoException
import com.anthropic.internal.credentials.fetchCredentials
import com.anthropic.internal.telemetry.traceContextHeaderNames
import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ObjectNode
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.FilterInputStream
import java.io.IOException
import java.io.InputStream
import java.io.InterruptedIOException
import java.io.PipedInputStream
import java.io.PipedOutputStream
import java.util.Base64
import java.util.Optional
import java.util.concurrent.CancellationException
import java.util.concurrent.ExecutionException
import java.util.concurrent.Executors
import java.util.concurrent.Future
import java.util.concurrent.FutureTask
import java.util.concurrent.ThreadFactory
import java.util.concurrent.atomic.AtomicLong
import kotlin.jvm.optionals.getOrNull
import software.amazon.awssdk.auth.credentials.AwsCredentials
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
import software.amazon.awssdk.http.ContentStreamProvider
import software.amazon.awssdk.http.SdkHttpMethod
import software.amazon.awssdk.http.SdkHttpRequest
import software.amazon.awssdk.http.auth.aws.signer.AwsV4HttpSigner
import software.amazon.awssdk.http.auth.spi.signer.SignRequest
import software.amazon.awssdk.identity.spi.AwsCredentialsIdentity
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.regions.providers.DefaultAwsRegionProviderChain
import software.amazon.eventstream.MessageDecoder

/**
 * The Amazon Bedrock backend that manages the AWS credentials or API key required to access an
 * Anthropic AI model on the Bedrock service and adapts requests and responses to Bedrock's
 * requirements.
 *
 * Unless using an API key, Amazon Bedrock requires cryptographically-signed requests using
 * credentials issued by AWS. These can be provided via system properties, environment variables, or
 * other AWS facilities. They can be resolved automatically by the default AWS provider chain by
 * calling [Builder.fromEnv]. Alternatively, a custom AWS credentials provider can be configured on
 * the builder and used to resolve the credentials.
 *
 * If using an API key, the key can be set directly, or provided via the `AWS_BEARER_TOKEN_BEDROCK`
 * environment variable. If that variable is set, it will be resolved by [Builder.fromEnv] unless an
 * AWS credentials provider is specified explicitly to that method.
 *
 * Both the credentials (or API key) and the region can be resolved independently and passed to
 * [Builder.awsCredentials] (or [Builder.apiKey]) and [Builder.region] should an alternative method
 * of resolution be required.
 *
 * The Managed Agents API of Amazon Bedrock is under `beta().bedrock()` of the client. Its requests
 * are sent to `https://bedrock.<region>.amazonaws.com/anthropic`, unless [Builder.baseUrl] or
 * `withOptions()` of the client has set another base URL, which then gets every request.
 *
 * See the Amazon Bedrock and AWS documentation for details on how to configure AWS credentials.
 */
class BedrockBackend
private constructor(
    private val awsCredentialsProvider: AwsCredentialsProvider?,
    private val apiKey: String?,
    @get:JvmName("region") val region: Region,
    private val baseUrlOverride: String?,
) : Backend {

    fun awsCredentialsProvider(): Optional<AwsCredentialsProvider> =
        Optional.ofNullable(awsCredentialsProvider)

    fun apiKey(): Optional<String> = Optional.ofNullable(apiKey)

    private val jsonMapper = jsonMapper()

    private val sseThreadPool =
        Executors.newCachedThreadPool(
            object : ThreadFactory {
                private val threadFactory = Executors.defaultThreadFactory()
                private val count = AtomicLong(0)

                override fun newThread(runnable: Runnable): Thread =
                    threadFactory.newThread(runnable).apply {
                        name = "bedrock-sse-pipeline-${count.getAndIncrement()}"
                        // These threads only _produce_ data: they transcode the AWS
                        // EventStream response and feed it to a consumer on another
                        // thread. They do no useful work of their own, so once no
                        // non-daemon thread remains to consume that data there is no
                        // reason for them to keep the JVM alive. Marking them daemon
                        // also means an idle worker parked for the cached pool's 60s
                        // keep-alive cannot block JVM exit after a stream completes.
                        isDaemon = true
                    }
            }
        )

    /**
     * Gets the AWS credentials resolved from the configured AWS credentials provider. Accessing
     * this will result in an error if an API key was used instead of an AWS credentials provider.
     */
    val awsCredentials: AwsCredentials
        // Depending on the source of the credentials, they may need to be periodically refreshed.
        // This can be done in the background if a credentials provider is configured to do so.
        // Typically, a provider will cache the periodically refreshed credentials, so resolving
        // them is a simple cache read and does not add much overhead.
        @JvmName("awsCredentials")
        get() =
            awsCredentialsProvider?.let { fetchCredentials(it::resolveCredentials) }
                ?: throw IllegalStateException("AWS credentials provider was not set.")

    companion object {
        private const val HEADER_ANTHROPIC_BETA = "anthropic-beta"
        private const val HEADER_ANTHROPIC_VERSION = "anthropic-version"
        private const val HEADER_USER_PROFILE_ID = "anthropic-user-profile-id"
        private const val HEADER_CONTENT_LENGTH = "content-length"
        private const val HEADER_CONTENT_TYPE = "content-type"
        private const val HEADER_AUTHORIZATION = "authorization"
        private const val CONTENT_TYPE_JSON = "application/json"
        private const val PATH_SEGMENT_COUNT_TOKENS = "count-tokens"
        private const val COUNT_TOKENS_DEFAULT_MAX_TOKENS = 1024L

        /**
         * The name of the header that identifies the content type for the "payloads" of AWS
         * _EventStream_ messages in streaming responses from Bedrock.
         */
        private const val HEADER_PAYLOAD_CONTENT_TYPE = "x-amzn-bedrock-content-type"

        /**
         * The content type for Bedrock responses containing data in the AWS _EventStream_ format.
         * The value of the [HEADER_PAYLOAD_CONTENT_TYPE] header identifies the content type of the
         * "payloads" in this stream.
         */
        private const val CONTENT_TYPE_AWS_EVENT_STREAM = "application/vnd.amazon.eventstream"

        /**
         * The content type for Anthropic responses containing Bedrock data after it has been
         * translated into the Server-Sent Events (SSE) stream format.
         */
        private const val CONTENT_TYPE_SSE_STREAM = "text/event-stream; charset=utf-8"

        /**
         * The name of the environment variable that may hold the API key for authorization. If this
         * variable is set, it will take precedence over the AWS credentials resolved from all other
         * sources.
         */
        private const val ENV_API_KEY = "AWS_BEARER_TOKEN_BEDROCK"

        private const val ENV_BASE_URL = "ANTHROPIC_BEDROCK_BASE_URL"

        @JvmStatic fun builder() = Builder()

        /**
         * Creates a Bedrock Backend configured to use the default AWS credentials provider. See
         * [Builder.fromEnv] for more details, or to configure a different provider.
         */
        @JvmStatic fun fromEnv() = builder().fromEnv().build()

        @JvmSynthetic
        internal fun providerOf(awsCredentials: AwsCredentials) =
            object : AwsCredentialsProvider {
                override fun resolveCredentials() = awsCredentials
            }
    }

    override fun supportsMessageThreads(): Boolean = false

    override fun baseUrl(): String =
        // Could use the AWS "BedrockEndpointProvider" in "fromEnv()", but that is a large
        // dependency that brings in all the competing AWS SDK classes for Bedrock that are not
        // desired in this SDK.
        baseUrlOverride ?: "https://bedrock-runtime.$region.amazonaws.com"

    override fun openTelemetryProviderName(): String = "aws.bedrock"

    override fun openTelemetryPlatform(): Optional<String> = Optional.of("bedrock")

    override fun prepareRequest(request: HttpRequest): HttpRequest =
        prepareRequest(request, emptyMap())

    override fun prepareRequest(
        request: HttpRequest,
        qualifiers: Map<String, String>,
    ): HttpRequest {
        // Only the methods under `beta().bedrock()` have this qualifier.
        if (qualifiers["bedrock"] == "true") {
            return request
                .toBuilder()
                .baseUrl(
                    if (baseUrlOverride == null && request.baseUrl == baseUrl())
                        "https://bedrock.$region.amazonaws.com/anthropic"
                    else request.baseUrl
                )
                .build()
        }

        val pathSegments = request.pathSegments

        if (pathSegments.isEmpty()) {
            throw AnthropicInvalidDataException("Request missing all path segments.")
        }

        require(pathSegments[0] != "model") { "Request already prepared for Bedrock." }

        if (pathSegments[0] != "v1") {
            throw AnthropicInvalidDataException("Expected first 'v1' path segment.")
        }

        if (pathSegments.size <= 1) {
            throw AnthropicInvalidDataException("Missing service name from request URL.")
        }

        when (pathSegments[1]) {
            "messages" -> {
                if (pathSegments.size > 2) {
                    when (pathSegments[2]) {
                        "batches" ->
                            throw AnthropicException("Batch API is not supported for Bedrock.")
                        "count_tokens" -> {}
                        else ->
                            throw AnthropicException(
                                "Service is not supported for Bedrock: messages/${pathSegments[2]}."
                            )
                    }
                }
            }
            else ->
                throw AnthropicException(
                    "Service is not supported for Bedrock: ${pathSegments[1]}."
                )
        }

        val isCountTokens = isCountTokens(request)
        val jsonBody: ObjectNode =
            bodyToJson(jsonMapper, request.body().getOrNull())
                ?: throw AnthropicInvalidDataException("Request has no body")

        // An interceptor's `putHeader` adds its value after the client's default.
        request.headers.values(HEADER_ANTHROPIC_VERSION).lastOrNull()?.let {
            jsonBody.put("anthropic_version", it)
        }

        // Bedrock's InvokeModel API takes beta flags in the body's "anthropic_beta" array, not
        // the "anthropic-beta" header. Merge header betas into any betas already in the body
        // (body values keep their positions; header values are appended) — never clobber a body
        // array the caller set. The header itself is removed below, before the request is signed.
        val headerBetaVersions =
            request.headers
                .values(HEADER_ANTHROPIC_BETA)
                .flatMap { it.split(",") }
                .map { it.trim() }
                .filter { it.isNotEmpty() }

        if (headerBetaVersions.isNotEmpty()) {
            val bodyBetaVersions = jsonBody.get("anthropic_beta")?.map { it.asText() }.orEmpty()
            val betaVersions = (bodyBetaVersions + headerBetaVersions).distinct()

            jsonBody.replace("anthropic_beta", jsonMapper.valueToTree(betaVersions))
        }

        val userProfileIds = request.headers.values(HEADER_USER_PROFILE_ID)
        if (!isCountTokens && userProfileIds.isNotEmpty() && !jsonBody.has("user_profile_id")) {
            jsonBody.put("user_profile_id", userProfileIds.joinToString(", "))
        }

        val model =
            jsonBody.remove("model")
                ?: throw AnthropicInvalidDataException("No model found in body.")
        val modelId = model.asText()
        // For Bedrock, the "stream" property must be removed from the body. This differs from
        // Vertex where the property is retained.
        val isStream = jsonBody.remove("stream")?.asBoolean() ?: false

        return request
            .toBuilder()
            .replaceAllPathSegments("model", modelId)
            .addPathSegment(
                when {
                    isCountTokens -> PATH_SEGMENT_COUNT_TOKENS
                    isStream -> "invoke-with-response-stream"
                    else -> "invoke"
                }
            )
            // Bedrock takes betas, the API version and the user profile ID in the body, so the
            // headers must not be signed or sent.
            .removeHeaders(HEADER_ANTHROPIC_BETA)
            .removeHeaders(HEADER_ANTHROPIC_VERSION)
            .removeHeaders(HEADER_USER_PROFILE_ID)
            .body(json(jsonMapper, if (isCountTokens) countTokensBody(jsonBody) else jsonBody))
            .build()
    }

    /** Whether a request counts tokens, before or after [prepareRequest] has adapted it. */
    private fun isCountTokens(request: HttpRequest): Boolean {
        val pathSegments = request.pathSegments

        return pathSegments.take(3) == listOf("v1", "messages", "count_tokens") ||
            (pathSegments.firstOrNull() == "model" &&
                pathSegments.last() == PATH_SEGMENT_COUNT_TOKENS)
    }

    private fun countTokensBody(invokeBody: ObjectNode): ObjectNode {
        // Bedrock answers 400 if "max_tokens" is missing or is not above the thinking budget.
        if (!invokeBody.hasNonNull("max_tokens")) {
            val thinkingBudget = invokeBody.path("thinking").path("budget_tokens").asLong()

            invokeBody.put("max_tokens", maxOf(COUNT_TOKENS_DEFAULT_MAX_TOKENS, thinkingBudget + 1))
        }

        return jsonMapper.createObjectNode().apply {
            putObject("input")
                .putObject("invokeModel")
                .put(
                    "body",
                    Base64.getEncoder().encodeToString(jsonMapper.writeValueAsBytes(invokeBody)),
                )
        }
    }

    override fun authorizeRequest(request: HttpRequest): HttpRequest {
        // Authorization already provided (e.g. by an interceptor) wins over backend credentials.
        if (request.headers.names().contains(HEADER_AUTHORIZATION)) {
            return request
        }

        if (awsCredentialsProvider != null) {
            return authorizeRequestWithCredentials(request)
        }

        if (apiKey != null) {
            return authorizeRequestWithApiKey(request)
        }

        // Probably a bug in the `Builder` class. This will make it easy to find the problem.
        throw IllegalStateException("AWS credentials provider or API key must be set.")
    }

    private fun authorizeRequestWithCredentials(request: HttpRequest): HttpRequest {
        val awsSignRequest =
            SdkHttpRequest.builder()
                .uri(request.baseUrl)
                .method(SdkHttpMethod.fromValue(request.method.toString()))
                .apply {
                    // For the signature, copy the content type header from the body if the request
                    // object has no content type header. A request without a body needs none.
                    if (request.headers.values(HEADER_CONTENT_TYPE).isEmpty()) {
                        if (request.body().getOrNull()?.contentType() != null) {
                            appendHeader(HEADER_CONTENT_TYPE, request.body().get().contentType())
                        } else if (request.body().isPresent) {
                            throw AnthropicInvalidDataException(
                                "No content type in request headers or body."
                            )
                        }
                    }
                    // The trace context headers may be replaced by an HTTP client
                    // instrumentation after signing, so they must not be included in the
                    // signature. They stay on the request that is sent.
                    val unsigned = traceContextHeaderNames()
                    request.headers.names().forEach { name ->
                        if (name.lowercase() !in unsigned) {
                            request.headers.values(name).forEach { value ->
                                appendHeader(name, value)
                            }
                        }
                    }
                }
                .build()

        // Buffer the body so hashing it for the signature doesn't consume a one-shot stream and
        // leave nothing to send.
        val bufferedRequest = request.buffered()
        val bodyData = ByteArrayOutputStream()

        bufferedRequest.body().getOrNull()?.writeTo(bodyData)

        val awsSignedRequest: SdkHttpRequest =
            AwsV4HttpSigner.create()
                .sign { r: SignRequest.Builder<AwsCredentialsIdentity?> ->
                    r.identity(awsCredentials)
                        .request(awsSignRequest)
                        .payload(ContentStreamProvider.fromByteArray(bodyData.toByteArray()))
                        // The service *signing* name "bedrock" is not the same as the service name
                        // in the URL ("bedrock-runtime").
                        .putProperty(AwsV4HttpSigner.SERVICE_SIGNING_NAME, "bedrock")
                        .putProperty(AwsV4HttpSigner.REGION_NAME, region.id())
                }
                .request()

        // Overwrite any headers with the same names already present.
        return bufferedRequest.toBuilder().replaceAllHeaders(awsSignedRequest.headers()).build()
    }

    private fun authorizeRequestWithApiKey(request: HttpRequest): HttpRequest =
        // When using an API key, the request is not signed.
        request.toBuilder().putHeader(HEADER_AUTHORIZATION, "Bearer $apiKey").build()

    /** An SSE `error` event's data, which the stream handler raises as an error. */
    private fun errorEventJson(type: String?, message: String?): String =
        jsonMapper.writeValueAsString(
            mapOf("type" to "error", "error" to mapOf("type" to type, "message" to message))
        )

    override fun prepareResponse(request: HttpRequest, response: HttpResponse): HttpResponse {
        if (!isCountTokens(request) || response.statusCode() !in 200..299) {
            return prepareResponse(response)
        }

        val headers = response.headers().toBuilder().remove(HEADER_CONTENT_LENGTH).build()

        return object : HttpResponse {
            // Read on demand, so a failure to read reaches whoever reads the body.
            private val body: ByteArray by lazy {
                renameInputTokens(response.body().use { it.readBytes() })
            }

            override fun statusCode(): Int = response.statusCode()

            override fun headers(): Headers = headers

            override fun body(): InputStream = ByteArrayInputStream(body)

            override fun close() = response.close()
        }
    }

    private fun renameInputTokens(countTokensBody: ByteArray): ByteArray {
        val json =
            try {
                jsonMapper.readValue(countTokensBody, ObjectNode::class.java)
            } catch (e: JsonProcessingException) {
                return countTokensBody
            }
        val inputTokens = json.remove("inputTokens") ?: return countTokensBody

        json.set<JsonNode>("input_tokens", inputTokens)
        return jsonMapper.writeValueAsBytes(json)
    }

    override fun prepareResponse(response: HttpResponse): HttpResponse {
        if (
            !response.headers().values(HEADER_CONTENT_TYPE).contains(CONTENT_TYPE_AWS_EVENT_STREAM)
        ) {
            return response
        }

        val payloadContentType = response.headers().values(HEADER_PAYLOAD_CONTENT_TYPE)

        if (!payloadContentType.contains(CONTENT_TYPE_JSON)) {
            throw AnthropicInvalidDataException(
                "Expected streamed Bedrock events to have content type of " +
                    "$CONTENT_TYPE_JSON, but was $payloadContentType."
            )
        }

        val responseInput = response.body()
        val pipedInput = PipedInputStream()
        val pipedOutput = PipedOutputStream(pipedInput)

        //
        // A decoded AWS EventStream message's payload is JSON. It might look like this (abridged):
        //
        //   {"bytes":"eyJ0eXBlIjoi...ZXJlIn19","p":"abcdefghijkl"}
        //
        // The value of the "bytes" field is a base-64 encoded JSON string (UTF-8). When decoded, it
        // might look like this:
        //
        //   {"type":"content_block_delta","index":0,"delta":{"type":"text_delta","text":"Hello"}}
        //
        // Parse the "type" field to allow the construction of a server-sent event (SSE) that might
        // look like this:
        //
        //   event: content_block_delta
        //   data:
        // {"type":"content_block_delta","index":0,"delta":{"type":"text_delta","text":"Hello"}}
        //
        // Print the SSE (with a blank line after) to the piped output stream to complete the
        // translation process.
        //
        // A thread avoids deadlocking the pipe. If everything is on the same thread, a "read" that
        // blocks waiting for more data to be written, would block the thread from executing the
        // necessary "write" and cause a deadlock.
        //
        val pipeline = FutureTask {
            responseInput.use { input ->
                // "use" closes the piped output stream when done, which signals
                // the end-of-file to the reader of the piped input stream.
                pipedOutput.use { output ->
                    // When fed enough data (see loop, below) to create a new
                    // "Message", the "Consumer.accept" lambda here is fired.
                    val messageDecoder = MessageDecoder { message ->
                        val headers = message.headers
                        val sseJson =
                            when (headers[":message-type"]?.string) {
                                null,
                                "event" ->
                                    String(
                                        Base64.getDecoder()
                                            .decode(
                                                jsonMapper
                                                    .readTree(message.payload)
                                                    .get("bytes")
                                                    .asText()
                                            )
                                    )
                                "exception" ->
                                    errorEventJson(
                                        headers[":exception-type"]?.string,
                                        jsonMapper
                                            .readTree(message.payload)
                                            .get("message")
                                            ?.textValue(),
                                    )
                                "error" ->
                                    errorEventJson(
                                        headers[":error-code"]?.string,
                                        headers[":error-message"]?.string,
                                    )
                                else -> return@MessageDecoder
                            }
                        val sseEventType =
                            jsonMapper.readTree(sseJson).get("type")?.textValue()
                                ?: return@MessageDecoder

                        output.write("event: $sseEventType\ndata: $sseJson\n\n".toByteArray())
                        output.flush()
                    }

                    val buffer = ByteArray(4096)
                    val frameTracker = EventStreamFrameTracker()
                    var bytesRead: Int
                    while (input.read(buffer).also { bytesRead = it } != -1) {
                        messageDecoder.feed(buffer, 0, bytesRead)
                        frameTracker.feed(buffer, 0, bytesRead)
                    }
                    if (frameTracker.isMidFrame) {
                        throw IOException("Bedrock event stream ended mid-frame")
                    }
                }
            }
        }
        sseThreadPool.execute(pipeline)

        val body = PipelineFailurePropagatingInputStream(pipedInput, pipeline)

        return object : HttpResponse {
            override fun statusCode(): Int = response.statusCode()

            override fun headers(): Headers =
                response
                    .headers()
                    .toBuilder()
                    .replace(HEADER_CONTENT_TYPE, CONTENT_TYPE_SSE_STREAM)
                    .build()

            override fun body(): InputStream = body

            override fun close() {
                try {
                    // Close the body first, so the pipeline failures the steps below cause don't
                    // surface to a reader.
                    body.close()
                    // Ends a pipeline blocked reading the network, and releases the connection.
                    response.close()
                    // Ends a pipeline blocked writing to the pipe, or keeps it from starting.
                    pipeline.cancel(true)
                } finally {
                    // Ends a read blocked on the pipe even if the pipeline never ran to close it.
                    pipedOutput.close()
                }
            }
        }
    }

    /**
     * Rethrows a failure of [pipeline] when [input] reaches end-of-file. The pipeline closes its
     * end of the pipe even when it fails, so without this a failure mid-stream would look like a
     * complete stream to the reader. A read that reaches end-of-file because this stream was closed
     * fails as closed instead, since the pipeline's failure is then a result of the close.
     */
    private class PipelineFailurePropagatingInputStream(
        input: InputStream,
        private val pipeline: Future<*>,
    ) : FilterInputStream(input) {

        @Volatile private var closed = false

        override fun read(): Int = super.read().also { if (it == -1) awaitPipeline() }

        override fun read(b: ByteArray, off: Int, len: Int): Int =
            super.read(b, off, len).also { if (it == -1) awaitPipeline() }

        override fun close() {
            closed = true
            super.close()
        }

        private fun awaitPipeline() {
            if (closed) {
                throw IOException("Stream closed")
            }
            try {
                pipeline.get()
            } catch (e: ExecutionException) {
                throw if (closed) IOException("Stream closed")
                else IOException("Failed to decode Bedrock event stream", e.cause)
            } catch (e: CancellationException) {
                // Only `close` cancels the pipeline.
                throw IOException("Stream closed", e)
            } catch (e: InterruptedException) {
                Thread.currentThread().interrupt()
                throw InterruptedIOException().apply { initCause(e) }
            }
        }
    }

    /**
     * Tracks AWS EventStream frame boundaries using each frame's leading total-length field.
     * [MessageDecoder] silently buffers a trailing partial frame, so this detects a stream that
     * ends mid-frame.
     */
    private class EventStreamFrameTracker {
        private var totalLength = 0L
        private var totalLengthBytesRead = 0
        private var bytesLeftInFrame = 0L

        val isMidFrame: Boolean
            get() = totalLengthBytesRead > 0 || bytesLeftInFrame > 0

        fun feed(bytes: ByteArray, offset: Int, length: Int) {
            var i = offset
            val end = offset + length
            while (i < end) {
                if (bytesLeftInFrame > 0) {
                    val skipped = minOf(bytesLeftInFrame, (end - i).toLong()).toInt()
                    bytesLeftInFrame -= skipped
                    i += skipped
                } else {
                    totalLength = (totalLength shl 8) or (bytes[i++].toLong() and 0xFF)
                    if (++totalLengthBytesRead == 4) {
                        bytesLeftInFrame = totalLength - 4
                        totalLength = 0
                        totalLengthBytesRead = 0
                    }
                }
            }
        }
    }

    override fun close() {
        sseThreadPool.shutdown()
    }

    /**
     * A builder for a [BedrockBackend] used to connect an Anthropic client to an Amazon Bedrock
     * backend service.
     *
     * The AWS credentials and region can be extracted from the environment and set on the builder
     * by calling [fromEnv] before calling [build] to create the [BedrockBackend]. Alternatively,
     * set the AWS credentials and region explicitly via [awsCredentials] and [region] before
     * calling [build]. A custom AWS credentials provider can be passed to [fromEnv] or
     * [awsCredentialsProvider].
     *
     * You should set _either_ the AWS credentials provider _or_ the API key, but not both. If both
     * are set, an error will occur.
     */
    class Builder internal constructor() {
        private var awsCredentialsProvider: AwsCredentialsProvider? = null
        private var apiKey: String? = null
        private var region: Region? = null
        private var baseUrlOverride: String? = null

        /**
         * Resolves the AWS credentials from the environment, or other sources configured by the
         * credentials provider. If no provider is given, the AWS `DefaultCredentialsProvider` is
         * used, which is suitable for many use cases. The configuration of that provider follows
         * its usual defaults, so asynchronous refreshing is not enabled. See the AWS documentation
         * for details. For other use cases, pass a credentials provider configured as required. The
         * provider, whether given explicitly or by default, overrides any provider set via
         * [awsCredentialsProvider] or [awsCredentials].
         *
         * If an API key is set via the `AWS_BEARER_TOKEN_BEDROCK` environment variable and no
         * credentials provider is given, the API key will be used instead of the default
         * credentials provider.
         *
         * The region is also resolved immediately using the default AWS region provider chain. Once
         * resolved here, the region will not be changed again.
         *
         * The base URL is resolved from the `ANTHROPIC_BEDROCK_BASE_URL` environment variable if
         * set.
         *
         * When called, this method will immediately attempt to resolve the AWS credentials (or API
         * key) and region. An error will occur if they cannot be resolved.
         *
         * @param awsCredentialsProvider The AWS credentials provider to use. If `null`, the API key
         *   defined in the environment variables will be used if available, otherwise the default
         *   AWS credentials provider will be used.
         */
        @JvmOverloads
        fun fromEnv(awsCredentialsProvider: AwsCredentialsProvider? = null) = apply {
            var effectiveCredentialsProvider = awsCredentialsProvider

            if (effectiveCredentialsProvider == null) {
                val apiKey = getEnv(ENV_API_KEY)

                if (apiKey == null) {
                    effectiveCredentialsProvider = DefaultCredentialsProvider.builder().build()
                } else {
                    apiKey(apiKey)
                }
            }

            if (effectiveCredentialsProvider != null) {
                awsCredentialsProvider(effectiveCredentialsProvider)

                try {
                    // A fail-fast check to ensure that the provider and the environment are
                    // properly configured. There is no need to store the result.
                    fetchCredentials(effectiveCredentialsProvider::resolveCredentials)
                } catch (e: AnthropicIoException) {
                    throw e
                } catch (e: Exception) {
                    throw IllegalStateException(
                        "No AWS access key ID or AWS secret access key found.",
                        e,
                    )
                }
            }

            try {
                region = DefaultAwsRegionProviderChain.builder().build().region
            } catch (e: Exception) {
                throw IllegalStateException("No AWS region found.", e)
            }

            getEnv(ENV_BASE_URL)?.let { baseUrlOverride = it }
        }

        /**
         * Wraps access to system environment variables to allow mocking of environment variables
         * when testing.
         */
        @Suppress("EnvironmentReadOutsideFromEnv")
        @JvmSynthetic
        internal fun getEnv(name: String): String? = System.getenv(name)

        /**
         * Sets the AWS credentials provider that will be used to resolve credentials. Credentials
         * will not be resolved immediately. If misconfigured, an error may not be reported until
         * the first client request is made. To set a credentials provider _and_ confirm that it can
         * resolve credentials, call [fromEnv]. If called after [fromEnv], this overrides the
         * credentials provider configured by [fromEnv].
         */
        fun awsCredentialsProvider(awsCredentialsProvider: AwsCredentialsProvider) = apply {
            this.awsCredentialsProvider = awsCredentialsProvider
        }

        /**
         * Creates and sets an AWS credentials provider that provides only the given credentials.
         * This is a convenience for simple use cases, such as when testing. The provider overrides
         * any provider previously set by [awsCredentialsProvider] or [fromEnv].
         */
        fun awsCredentials(awsCredentials: AwsCredentials) =
            awsCredentialsProvider(providerOf(awsCredentials))

        /**
         * Sets the API key to used as the Bedrock "bearer token". This will be set automatically
         * from the `AWS_BEARER_TOKEN_BEDROCK` environment variable if that variable is set when
         * [fromEnv] is called.
         */
        fun apiKey(apiKey: String) = apply {
            if (awsCredentialsProvider != null) {
                throw IllegalStateException("Credentials provider already set.")
            }
            this.apiKey = apiKey
        }

        /**
         * Sets the region to use when constructing the base URL for requests. Alternatively, this
         * may be resolved from the environment by calling [fromEnv]. If called after [fromEnv],
         * this overrides the region resolved by [fromEnv].
         */
        fun region(region: Region) = apply { this.region = region }

        /**
         * Overrides the base URL for requests, such as with the URL of a VPC interface endpoint.
         * When set, this takes precedence over the URL derived from the region, which is still used
         * to sign requests. Alternatively, this may be resolved from the
         * `ANTHROPIC_BEDROCK_BASE_URL` environment variable by calling [fromEnv]. If called after
         * [fromEnv], this overrides the base URL resolved by [fromEnv].
         */
        fun baseUrl(baseUrl: String) = apply { this.baseUrlOverride = baseUrl }

        fun build(): BedrockBackend {
            if (awsCredentialsProvider != null && apiKey != null) {
                throw IllegalStateException(
                    "An AWS credentials provider or an API key must be set, but not both."
                )
            }
            if (awsCredentialsProvider == null && apiKey == null) {
                throw IllegalStateException("No AWS credentials provider or API key was set.")
            }
            return BedrockBackend(
                awsCredentialsProvider,
                apiKey,
                checkRequired("region", region),
                baseUrlOverride,
            )
        }
    }
}

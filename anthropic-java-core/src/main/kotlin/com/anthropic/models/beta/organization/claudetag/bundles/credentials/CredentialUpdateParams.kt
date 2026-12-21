package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Change a credential of a Bundle. It keeps its identifier. If any field is refused, no field is
 * stored. A field left out is unchanged. You must include the secret if the update lets the
 * credential match requests that it did not match before or changes a setting in `auth`. A
 * credential whose `read_only` is true is changed in claude.ai.
 */
class CredentialUpdateParams
private constructor(
    private val bundleId: String,
    private val credentialId: String?,
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** The Bundle's identifier, starting with `capp_`. */
    fun bundleId(): String = bundleId

    /** The credential's identifier, starting with `apc_`. */
    fun credentialId(): Optional<String> = Optional.ofNullable(credentialId)

    /**
     * This endpoint is in beta: requests must send `experimental-claude-tag-2026-10-21` in this
     * header.
     */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * The hosts to send the credential to, as the whole list. 1 to 100 entries. An entry is a
     * hostname, or `*.` followed by a domain.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun allowedHosts(): Optional<List<String>> = body.allowedHosts()

    /**
     * How the credential authenticates. Its `type` must match the credential's. For `bearer` and
     * `basic`, it replaces the whole object. For `gcp_service_account_key` and `oauth2_jwt_bearer`,
     * a field left out is unchanged.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun auth(): Optional<BetaClaudeTagBundleCredentialAuthUpdate> = body.auth()

    /**
     * A single-line name, up to 255 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun displayName(): Optional<String> = body.displayName()

    /**
     * The starts of the paths to send the credential to, as the whole list. Up to 8 entries of up
     * to 128 bytes, each starting with `/`. Null or an empty list allows every path.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun pathPrefixes(): Optional<List<String>> = body.pathPrefixes()

    /**
     * Returns the raw JSON value of [allowedHosts].
     *
     * Unlike [allowedHosts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _allowedHosts(): JsonField<List<String>> = body._allowedHosts()

    /**
     * Returns the raw JSON value of [auth].
     *
     * Unlike [auth], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _auth(): JsonField<BetaClaudeTagBundleCredentialAuthUpdate> = body._auth()

    /**
     * Returns the raw JSON value of [displayName].
     *
     * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _displayName(): JsonField<String> = body._displayName()

    /**
     * Returns the raw JSON value of [pathPrefixes].
     *
     * Unlike [pathPrefixes], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _pathPrefixes(): JsonField<List<String>> = body._pathPrefixes()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CredentialUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .bundleId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CredentialUpdateParams]. */
    class Builder internal constructor() {

        private var bundleId: String? = null
        private var credentialId: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(credentialUpdateParams: CredentialUpdateParams) = apply {
            bundleId = credentialUpdateParams.bundleId
            credentialId = credentialUpdateParams.credentialId
            betas = credentialUpdateParams.betas?.toMutableList()
            body = credentialUpdateParams.body.toBuilder()
            additionalHeaders = credentialUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = credentialUpdateParams.additionalQueryParams.toBuilder()
        }

        /** The Bundle's identifier, starting with `capp_`. */
        fun bundleId(bundleId: String) = apply { this.bundleId = bundleId }

        /** The credential's identifier, starting with `apc_`. */
        fun credentialId(credentialId: String?) = apply { this.credentialId = credentialId }

        /** Alias for calling [Builder.credentialId] with `credentialId.orElse(null)`. */
        fun credentialId(credentialId: Optional<String>) = credentialId(credentialId.getOrNull())

        /**
         * This endpoint is in beta: requests must send `experimental-claude-tag-2026-10-21` in this
         * header.
         */
        fun betas(betas: List<AnthropicBeta>?) = apply { this.betas = betas?.toMutableList() }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<AnthropicBeta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [AnthropicBeta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: AnthropicBeta) = apply {
            betas = (betas ?: mutableListOf()).apply { add(beta) }
        }

        /**
         * Sets [addBeta] to an arbitrary [String].
         *
         * You should usually call [addBeta] with a well-typed [AnthropicBeta] constant instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun addBeta(value: String) = addBeta(AnthropicBeta.of(value))

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [allowedHosts]
         * - [auth]
         * - [displayName]
         * - [pathPrefixes]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The hosts to send the credential to, as the whole list. 1 to 100 entries. An entry is a
         * hostname, or `*.` followed by a domain.
         */
        fun allowedHosts(allowedHosts: List<String>) = apply { body.allowedHosts(allowedHosts) }

        /**
         * Sets [Builder.allowedHosts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowedHosts] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun allowedHosts(allowedHosts: JsonField<List<String>>) = apply {
            body.allowedHosts(allowedHosts)
        }

        /**
         * Adds a single [String] to [allowedHosts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAllowedHost(allowedHost: String) = apply { body.addAllowedHost(allowedHost) }

        /**
         * How the credential authenticates. Its `type` must match the credential's. For `bearer`
         * and `basic`, it replaces the whole object. For `gcp_service_account_key` and
         * `oauth2_jwt_bearer`, a field left out is unchanged.
         */
        fun auth(auth: BetaClaudeTagBundleCredentialAuthUpdate) = apply { body.auth(auth) }

        /**
         * Sets [Builder.auth] to an arbitrary JSON value.
         *
         * You should usually call [Builder.auth] with a well-typed
         * [BetaClaudeTagBundleCredentialAuthUpdate] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun auth(auth: JsonField<BetaClaudeTagBundleCredentialAuthUpdate>) = apply {
            body.auth(auth)
        }

        /**
         * Alias for calling [auth] with `BetaClaudeTagBundleCredentialAuthUpdate.ofBearer(bearer)`.
         */
        fun auth(bearer: BetaClaudeTagBundleCredentialBearerAuthParam) = apply { body.auth(bearer) }

        /**
         * Alias for calling [auth] with the following:
         * ```java
         * BetaClaudeTagBundleCredentialBearerAuthParam.builder()
         *     .headers(headers)
         *     .build()
         * ```
         */
        fun bearerAuth(headers: List<BetaClaudeTagBundleCredentialHeaderParam>) = apply {
            body.bearerAuth(headers)
        }

        /**
         * Alias for calling [auth] with `BetaClaudeTagBundleCredentialAuthUpdate.ofBasic(basic)`.
         */
        fun auth(basic: BetaClaudeTagBundleCredentialBasicAuthParam) = apply { body.auth(basic) }

        /**
         * Alias for calling [auth] with
         * `BetaClaudeTagBundleCredentialAuthUpdate.ofGcpServiceAccountKey(gcpServiceAccountKey)`.
         */
        fun auth(
            gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate
        ) = apply { body.auth(gcpServiceAccountKey) }

        /**
         * Alias for calling [auth] with
         * `BetaClaudeTagBundleCredentialAuthUpdate.ofOAuth2JwtBearer(oauth2JwtBearer)`.
         */
        fun auth(oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate) = apply {
            body.auth(oauth2JwtBearer)
        }

        /** A single-line name, up to 255 characters. */
        fun displayName(displayName: String) = apply { body.displayName(displayName) }

        /**
         * Sets [Builder.displayName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.displayName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun displayName(displayName: JsonField<String>) = apply { body.displayName(displayName) }

        /**
         * The starts of the paths to send the credential to, as the whole list. Up to 8 entries of
         * up to 128 bytes, each starting with `/`. Null or an empty list allows every path.
         */
        fun pathPrefixes(pathPrefixes: List<String>?) = apply { body.pathPrefixes(pathPrefixes) }

        /** Alias for calling [Builder.pathPrefixes] with `pathPrefixes.orElse(null)`. */
        fun pathPrefixes(pathPrefixes: Optional<List<String>>) =
            pathPrefixes(pathPrefixes.getOrNull())

        /**
         * Sets [Builder.pathPrefixes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pathPrefixes] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun pathPrefixes(pathPrefixes: JsonField<List<String>>) = apply {
            body.pathPrefixes(pathPrefixes)
        }

        /**
         * Adds a single [String] to [pathPrefixes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPathPrefix(pathPrefix: String) = apply { body.addPathPrefix(pathPrefix) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [CredentialUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .bundleId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CredentialUpdateParams =
            CredentialUpdateParams(
                checkRequired("bundleId", bundleId),
                credentialId,
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> bundleId
            1 -> credentialId ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("experimental-claude-tag-2026-10-21") - it) }
                                .joinToString(","),
                        )
                    }
                }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.claude_tag.bundles.credentials.update",
            route = "/v1/organizations/claude_tag/bundles/{bundle_id}/credentials/{credential_id}",
            attributes =
                mapOf(
                    "anthropic.organization.claude_tag.bundle.id" to _pathParam(0),
                    "anthropic.organization.claude_tag.bundle.credential.id" to _pathParam(1),
                ),
        )

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val allowedHosts: JsonField<List<String>>,
        private val auth: JsonField<BetaClaudeTagBundleCredentialAuthUpdate>,
        private val displayName: JsonField<String>,
        private val pathPrefixes: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("allowed_hosts")
            @ExcludeMissing
            allowedHosts: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("auth")
            @ExcludeMissing
            auth: JsonField<BetaClaudeTagBundleCredentialAuthUpdate> = JsonMissing.of(),
            @JsonProperty("display_name")
            @ExcludeMissing
            displayName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("path_prefixes")
            @ExcludeMissing
            pathPrefixes: JsonField<List<String>> = JsonMissing.of(),
        ) : this(allowedHosts, auth, displayName, pathPrefixes, mutableMapOf())

        /**
         * The hosts to send the credential to, as the whole list. 1 to 100 entries. An entry is a
         * hostname, or `*.` followed by a domain.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun allowedHosts(): Optional<List<String>> = allowedHosts.getOptional("allowed_hosts")

        /**
         * How the credential authenticates. Its `type` must match the credential's. For `bearer`
         * and `basic`, it replaces the whole object. For `gcp_service_account_key` and
         * `oauth2_jwt_bearer`, a field left out is unchanged.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun auth(): Optional<BetaClaudeTagBundleCredentialAuthUpdate> = auth.getOptional("auth")

        /**
         * A single-line name, up to 255 characters.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun displayName(): Optional<String> = displayName.getOptional("display_name")

        /**
         * The starts of the paths to send the credential to, as the whole list. Up to 8 entries of
         * up to 128 bytes, each starting with `/`. Null or an empty list allows every path.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun pathPrefixes(): Optional<List<String>> = pathPrefixes.getOptional("path_prefixes")

        /**
         * Returns the raw JSON value of [allowedHosts].
         *
         * Unlike [allowedHosts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("allowed_hosts")
        @ExcludeMissing
        fun _allowedHosts(): JsonField<List<String>> = allowedHosts

        /**
         * Returns the raw JSON value of [auth].
         *
         * Unlike [auth], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("auth")
        @ExcludeMissing
        fun _auth(): JsonField<BetaClaudeTagBundleCredentialAuthUpdate> = auth

        /**
         * Returns the raw JSON value of [displayName].
         *
         * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("display_name")
        @ExcludeMissing
        fun _displayName(): JsonField<String> = displayName

        /**
         * Returns the raw JSON value of [pathPrefixes].
         *
         * Unlike [pathPrefixes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("path_prefixes")
        @ExcludeMissing
        fun _pathPrefixes(): JsonField<List<String>> = pathPrefixes

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var allowedHosts: JsonField<MutableList<String>>? = null
            private var auth: JsonField<BetaClaudeTagBundleCredentialAuthUpdate> = JsonMissing.of()
            private var displayName: JsonField<String> = JsonMissing.of()
            private var pathPrefixes: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                allowedHosts =
                    body.allowedHosts.map { it.toMutableList() }.takeUnless { it.isMissing() }
                auth = body.auth
                displayName = body.displayName
                pathPrefixes =
                    body.pathPrefixes.map { it.toMutableList() }.takeUnless { it.isMissing() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The hosts to send the credential to, as the whole list. 1 to 100 entries. An entry is
             * a hostname, or `*.` followed by a domain.
             */
            fun allowedHosts(allowedHosts: List<String>) = allowedHosts(JsonField.of(allowedHosts))

            /**
             * Sets [Builder.allowedHosts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowedHosts] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun allowedHosts(allowedHosts: JsonField<List<String>>) = apply {
                this.allowedHosts = allowedHosts.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [allowedHosts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAllowedHost(allowedHost: String) = apply {
                allowedHosts =
                    (allowedHosts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("allowedHosts", it).add(allowedHost)
                    }
            }

            /**
             * How the credential authenticates. Its `type` must match the credential's. For
             * `bearer` and `basic`, it replaces the whole object. For `gcp_service_account_key` and
             * `oauth2_jwt_bearer`, a field left out is unchanged.
             */
            fun auth(auth: BetaClaudeTagBundleCredentialAuthUpdate) = auth(JsonField.of(auth))

            /**
             * Sets [Builder.auth] to an arbitrary JSON value.
             *
             * You should usually call [Builder.auth] with a well-typed
             * [BetaClaudeTagBundleCredentialAuthUpdate] value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun auth(auth: JsonField<BetaClaudeTagBundleCredentialAuthUpdate>) = apply {
                this.auth = auth
            }

            /**
             * Alias for calling [auth] with
             * `BetaClaudeTagBundleCredentialAuthUpdate.ofBearer(bearer)`.
             */
            fun auth(bearer: BetaClaudeTagBundleCredentialBearerAuthParam) =
                auth(BetaClaudeTagBundleCredentialAuthUpdate.ofBearer(bearer))

            /**
             * Alias for calling [auth] with the following:
             * ```java
             * BetaClaudeTagBundleCredentialBearerAuthParam.builder()
             *     .headers(headers)
             *     .build()
             * ```
             */
            fun bearerAuth(headers: List<BetaClaudeTagBundleCredentialHeaderParam>) =
                auth(
                    BetaClaudeTagBundleCredentialBearerAuthParam.builder().headers(headers).build()
                )

            /**
             * Alias for calling [auth] with
             * `BetaClaudeTagBundleCredentialAuthUpdate.ofBasic(basic)`.
             */
            fun auth(basic: BetaClaudeTagBundleCredentialBasicAuthParam) =
                auth(BetaClaudeTagBundleCredentialAuthUpdate.ofBasic(basic))

            /**
             * Alias for calling [auth] with
             * `BetaClaudeTagBundleCredentialAuthUpdate.ofGcpServiceAccountKey(gcpServiceAccountKey)`.
             */
            fun auth(
                gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate
            ) =
                auth(
                    BetaClaudeTagBundleCredentialAuthUpdate.ofGcpServiceAccountKey(
                        gcpServiceAccountKey
                    )
                )

            /**
             * Alias for calling [auth] with
             * `BetaClaudeTagBundleCredentialAuthUpdate.ofOAuth2JwtBearer(oauth2JwtBearer)`.
             */
            fun auth(oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate) =
                auth(BetaClaudeTagBundleCredentialAuthUpdate.ofOAuth2JwtBearer(oauth2JwtBearer))

            /** A single-line name, up to 255 characters. */
            fun displayName(displayName: String) = displayName(JsonField.of(displayName))

            /**
             * Sets [Builder.displayName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.displayName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun displayName(displayName: JsonField<String>) = apply {
                this.displayName = displayName
            }

            /**
             * The starts of the paths to send the credential to, as the whole list. Up to 8 entries
             * of up to 128 bytes, each starting with `/`. Null or an empty list allows every path.
             */
            fun pathPrefixes(pathPrefixes: List<String>?) =
                pathPrefixes(JsonField.ofNullable(pathPrefixes))

            /** Alias for calling [Builder.pathPrefixes] with `pathPrefixes.orElse(null)`. */
            fun pathPrefixes(pathPrefixes: Optional<List<String>>) =
                pathPrefixes(pathPrefixes.getOrNull())

            /**
             * Sets [Builder.pathPrefixes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pathPrefixes] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pathPrefixes(pathPrefixes: JsonField<List<String>>) = apply {
                this.pathPrefixes = pathPrefixes.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [pathPrefixes].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPathPrefix(pathPrefix: String) = apply {
                pathPrefixes =
                    (pathPrefixes ?: JsonField.of(mutableListOf())).also {
                        checkKnown("pathPrefixes", it).add(pathPrefix)
                    }
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    (allowedHosts ?: JsonMissing.of()).map { it.toImmutable() },
                    auth,
                    displayName,
                    (pathPrefixes ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            allowedHosts()
            auth().ifPresent { it.validate() }
            displayName()
            pathPrefixes()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (allowedHosts.asKnown().getOrNull()?.size ?: 0) +
                (auth.asKnown().getOrNull()?.validity() ?: 0) +
                (if (displayName.asKnown().isPresent) 1 else 0) +
                (pathPrefixes.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                allowedHosts == other.allowedHosts &&
                auth == other.auth &&
                displayName == other.displayName &&
                pathPrefixes == other.pathPrefixes &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(allowedHosts, auth, displayName, pathPrefixes, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{allowedHosts=$allowedHosts, auth=$auth, displayName=$displayName, pathPrefixes=$pathPrefixes, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CredentialUpdateParams &&
            bundleId == other.bundleId &&
            credentialId == other.credentialId &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(bundleId, credentialId, betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CredentialUpdateParams{bundleId=$bundleId, credentialId=$credentialId, betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

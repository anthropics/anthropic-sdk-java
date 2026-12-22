package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A secret a Bundle holds for an outside service. Claude Tag adds it to the requests that a session
 * sends to that service, and does not give it to the session.
 */
class BetaClaudeTagBundleCredential
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val allowedHosts: JsonField<List<String>>,
    private val auth: JsonField<BetaClaudeTagBundleCredentialAuth>,
    private val bundleId: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val displayName: JsonField<String>,
    private val lastUsedAt: JsonField<OffsetDateTime>,
    private val pathPrefixes: JsonField<List<String>>,
    private val readOnly: JsonField<Boolean>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("allowed_hosts")
        @ExcludeMissing
        allowedHosts: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("auth")
        @ExcludeMissing
        auth: JsonField<BetaClaudeTagBundleCredentialAuth> = JsonMissing.of(),
        @JsonProperty("bundle_id") @ExcludeMissing bundleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("display_name")
        @ExcludeMissing
        displayName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("last_used_at")
        @ExcludeMissing
        lastUsedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("path_prefixes")
        @ExcludeMissing
        pathPrefixes: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("read_only") @ExcludeMissing readOnly: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(
        id,
        allowedHosts,
        auth,
        bundleId,
        createdAt,
        displayName,
        lastUsedAt,
        pathPrefixes,
        readOnly,
        type,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * The credential's identifier. Starts with `apc_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The hosts the credential is sent to. An entry is a hostname, or `*.` followed by a domain,
     * which covers the hosts under that domain and not the domain itself. Never empty.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun allowedHosts(): List<String> = allowedHosts.getRequired("allowed_hosts")

    /**
     * How the credential authenticates.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun auth(): BetaClaudeTagBundleCredentialAuth = auth.getRequired("auth")

    /**
     * The Bundle's identifier. Starts with `capp_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bundleId(): String = bundleId.getRequired("bundle_id")

    /**
     * Time the credential was created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The credential's name. Always set.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun displayName(): String = displayName.getRequired("display_name")

    /**
     * Time the credential was last sent. Null when it never was. It can trail the last use.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lastUsedAt(): Optional<OffsetDateTime> = lastUsedAt.getOptional("last_used_at")

    /**
     * The starts of the paths the credential is sent to. Empty when every path is allowed. Null
     * when `read_only` is true.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun pathPrefixes(): Optional<List<String>> = pathPrefixes.getOptional("path_prefixes")

    /**
     * True when this API cannot update or delete the credential. A person changes it in claude.ai.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun readOnly(): Boolean = readOnly.getRequired("read_only")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("bundle_credential")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Time of the last change to the credential.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [allowedHosts].
     *
     * Unlike [allowedHosts], this method doesn't throw if the JSON field has an unexpected type.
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
    fun _auth(): JsonField<BetaClaudeTagBundleCredentialAuth> = auth

    /**
     * Returns the raw JSON value of [bundleId].
     *
     * Unlike [bundleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bundle_id") @ExcludeMissing fun _bundleId(): JsonField<String> = bundleId

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [displayName].
     *
     * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("display_name")
    @ExcludeMissing
    fun _displayName(): JsonField<String> = displayName

    /**
     * Returns the raw JSON value of [lastUsedAt].
     *
     * Unlike [lastUsedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("last_used_at")
    @ExcludeMissing
    fun _lastUsedAt(): JsonField<OffsetDateTime> = lastUsedAt

    /**
     * Returns the raw JSON value of [pathPrefixes].
     *
     * Unlike [pathPrefixes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("path_prefixes")
    @ExcludeMissing
    fun _pathPrefixes(): JsonField<List<String>> = pathPrefixes

    /**
     * Returns the raw JSON value of [readOnly].
     *
     * Unlike [readOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("read_only") @ExcludeMissing fun _readOnly(): JsonField<Boolean> = readOnly

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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

        /**
         * Returns a mutable builder for constructing an instance of
         * [BetaClaudeTagBundleCredential].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .allowedHosts()
         * .auth()
         * .bundleId()
         * .createdAt()
         * .displayName()
         * .lastUsedAt()
         * .pathPrefixes()
         * .readOnly()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaClaudeTagBundleCredential]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var allowedHosts: JsonField<MutableList<String>>? = null
        private var auth: JsonField<BetaClaudeTagBundleCredentialAuth>? = null
        private var bundleId: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var displayName: JsonField<String>? = null
        private var lastUsedAt: JsonField<OffsetDateTime>? = null
        private var pathPrefixes: JsonField<MutableList<String>>? = null
        private var readOnly: JsonField<Boolean>? = null
        private var type: JsonValue = JsonValue.from("bundle_credential")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaClaudeTagBundleCredential: BetaClaudeTagBundleCredential) = apply {
            id = betaClaudeTagBundleCredential.id
            allowedHosts =
                betaClaudeTagBundleCredential.allowedHosts
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            auth = betaClaudeTagBundleCredential.auth
            bundleId = betaClaudeTagBundleCredential.bundleId
            createdAt = betaClaudeTagBundleCredential.createdAt
            displayName = betaClaudeTagBundleCredential.displayName
            lastUsedAt = betaClaudeTagBundleCredential.lastUsedAt
            pathPrefixes =
                betaClaudeTagBundleCredential.pathPrefixes
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            readOnly = betaClaudeTagBundleCredential.readOnly
            type = betaClaudeTagBundleCredential.type
            updatedAt = betaClaudeTagBundleCredential.updatedAt
            additionalProperties = betaClaudeTagBundleCredential.additionalProperties.toMutableMap()
        }

        /** The credential's identifier. Starts with `apc_`. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * The hosts the credential is sent to. An entry is a hostname, or `*.` followed by a
         * domain, which covers the hosts under that domain and not the domain itself. Never empty.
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

        /** How the credential authenticates. */
        fun auth(auth: BetaClaudeTagBundleCredentialAuth) = auth(JsonField.of(auth))

        /**
         * Sets [Builder.auth] to an arbitrary JSON value.
         *
         * You should usually call [Builder.auth] with a well-typed
         * [BetaClaudeTagBundleCredentialAuth] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun auth(auth: JsonField<BetaClaudeTagBundleCredentialAuth>) = apply { this.auth = auth }

        /** Alias for calling [auth] with `BetaClaudeTagBundleCredentialAuth.ofBearer(bearer)`. */
        fun auth(bearer: BetaClaudeTagBundleCredentialBearerAuth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofBearer(bearer))

        /**
         * Alias for calling [auth] with the following:
         * ```java
         * BetaClaudeTagBundleCredentialBearerAuth.builder()
         *     .headers(headers)
         *     .build()
         * ```
         */
        fun bearerAuth(headers: List<BetaClaudeTagBundleCredentialHeader>) =
            auth(BetaClaudeTagBundleCredentialBearerAuth.builder().headers(headers).build())

        /** Alias for calling [auth] with `BetaClaudeTagBundleCredentialAuth.ofBasic(basic)`. */
        fun auth(basic: BetaClaudeTagBundleCredentialBasicAuth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofBasic(basic))

        /**
         * Alias for calling [auth] with
         * `BetaClaudeTagBundleCredentialAuth.ofAnthropicOidc(anthropicOidc)`.
         */
        fun auth(anthropicOidc: BetaClaudeTagBundleCredentialAnthropicOidcAuth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofAnthropicOidc(anthropicOidc))

        /**
         * Alias for calling [auth] with `BetaClaudeTagBundleCredentialAuth.ofAwsSigV4(awsSigV4)`.
         */
        fun auth(awsSigV4: BetaClaudeTagBundleCredentialAwsSigV4Auth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofAwsSigV4(awsSigV4))

        /**
         * Alias for calling [auth] with `BetaClaudeTagBundleCredentialAuth.ofBodyParam(bodyParam)`.
         */
        fun auth(bodyParam: BetaClaudeTagBundleCredentialBodyParamAuth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofBodyParam(bodyParam))

        /**
         * Alias for calling [auth] with
         * `BetaClaudeTagBundleCredentialAuth.ofGcpServiceAccountKey(gcpServiceAccountKey)`.
         */
        fun auth(gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofGcpServiceAccountKey(gcpServiceAccountKey))

        /**
         * Alias for calling [auth] with `BetaClaudeTagBundleCredentialAuth.ofMcpOAuth(mcpOAuth)`.
         */
        fun auth(mcpOAuth: BetaClaudeTagBundleCredentialMcpOAuthAuth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofMcpOAuth(mcpOAuth))

        /**
         * Alias for calling [auth] with
         * `BetaClaudeTagBundleCredentialAuth.ofOAuth2AuthorizationCode(oauth2AuthorizationCode)`.
         */
        fun auth(
            oauth2AuthorizationCode: BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth
        ) =
            auth(
                BetaClaudeTagBundleCredentialAuth.ofOAuth2AuthorizationCode(oauth2AuthorizationCode)
            )

        /**
         * Alias for calling [auth] with
         * `BetaClaudeTagBundleCredentialAuth.ofOAuth2ClientCredentials(oauth2ClientCredentials)`.
         */
        fun auth(
            oauth2ClientCredentials: BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth
        ) =
            auth(
                BetaClaudeTagBundleCredentialAuth.ofOAuth2ClientCredentials(oauth2ClientCredentials)
            )

        /**
         * Alias for calling [auth] with
         * `BetaClaudeTagBundleCredentialAuth.ofOAuth2JwtBearer(oauth2JwtBearer)`.
         */
        fun auth(oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofOAuth2JwtBearer(oauth2JwtBearer))

        /** Alias for calling [auth] with `BetaClaudeTagBundleCredentialAuth.ofGcpIap(gcpIap)`. */
        fun auth(gcpIap: BetaClaudeTagBundleCredentialGcpIapAuth) =
            auth(BetaClaudeTagBundleCredentialAuth.ofGcpIap(gcpIap))

        /** The Bundle's identifier. Starts with `capp_`. */
        fun bundleId(bundleId: String) = bundleId(JsonField.of(bundleId))

        /**
         * Sets [Builder.bundleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bundleId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bundleId(bundleId: JsonField<String>) = apply { this.bundleId = bundleId }

        /** Time the credential was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The credential's name. Always set. */
        fun displayName(displayName: String) = displayName(JsonField.of(displayName))

        /**
         * Sets [Builder.displayName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.displayName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun displayName(displayName: JsonField<String>) = apply { this.displayName = displayName }

        /** Time the credential was last sent. Null when it never was. It can trail the last use. */
        fun lastUsedAt(lastUsedAt: OffsetDateTime?) = lastUsedAt(JsonField.ofNullable(lastUsedAt))

        /** Alias for calling [Builder.lastUsedAt] with `lastUsedAt.orElse(null)`. */
        fun lastUsedAt(lastUsedAt: Optional<OffsetDateTime>) = lastUsedAt(lastUsedAt.getOrNull())

        /**
         * Sets [Builder.lastUsedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastUsedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun lastUsedAt(lastUsedAt: JsonField<OffsetDateTime>) = apply {
            this.lastUsedAt = lastUsedAt
        }

        /**
         * The starts of the paths the credential is sent to. Empty when every path is allowed. Null
         * when `read_only` is true.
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

        /**
         * True when this API cannot update or delete the credential. A person changes it in
         * claude.ai.
         */
        fun readOnly(readOnly: Boolean) = readOnly(JsonField.of(readOnly))

        /**
         * Sets [Builder.readOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.readOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun readOnly(readOnly: JsonField<Boolean>) = apply { this.readOnly = readOnly }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("bundle_credential")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Time of the last change to the credential. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [BetaClaudeTagBundleCredential].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .allowedHosts()
         * .auth()
         * .bundleId()
         * .createdAt()
         * .displayName()
         * .lastUsedAt()
         * .pathPrefixes()
         * .readOnly()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagBundleCredential =
            BetaClaudeTagBundleCredential(
                checkRequired("id", id),
                checkRequired("allowedHosts", allowedHosts).map { it.toImmutable() },
                checkRequired("auth", auth),
                checkRequired("bundleId", bundleId),
                checkRequired("createdAt", createdAt),
                checkRequired("displayName", displayName),
                checkRequired("lastUsedAt", lastUsedAt),
                checkRequired("pathPrefixes", pathPrefixes).map { it.toImmutable() },
                checkRequired("readOnly", readOnly),
                type,
                checkRequired("updatedAt", updatedAt),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): BetaClaudeTagBundleCredential = apply {
        if (validated) {
            return@apply
        }

        id()
        allowedHosts()
        auth().validate()
        bundleId()
        createdAt()
        displayName()
        lastUsedAt()
        pathPrefixes()
        readOnly()
        _type().let {
            if (it != JsonValue.from("bundle_credential")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        updatedAt()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (id.asKnown().isPresent) 1 else 0) +
            (allowedHosts.asKnown().getOrNull()?.size ?: 0) +
            (auth.asKnown().getOrNull()?.validity() ?: 0) +
            (if (bundleId.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (displayName.asKnown().isPresent) 1 else 0) +
            (if (lastUsedAt.asKnown().isPresent) 1 else 0) +
            (pathPrefixes.asKnown().getOrNull()?.size ?: 0) +
            (if (readOnly.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("bundle_credential")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleCredential &&
            id == other.id &&
            allowedHosts == other.allowedHosts &&
            auth == other.auth &&
            bundleId == other.bundleId &&
            createdAt == other.createdAt &&
            displayName == other.displayName &&
            lastUsedAt == other.lastUsedAt &&
            pathPrefixes == other.pathPrefixes &&
            readOnly == other.readOnly &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            allowedHosts,
            auth,
            bundleId,
            createdAt,
            displayName,
            lastUsedAt,
            pathPrefixes,
            readOnly,
            type,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagBundleCredential{id=$id, allowedHosts=$allowedHosts, auth=$auth, bundleId=$bundleId, createdAt=$createdAt, displayName=$displayName, lastUsedAt=$lastUsedAt, pathPrefixes=$pathPrefixes, readOnly=$readOnly, type=$type, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}

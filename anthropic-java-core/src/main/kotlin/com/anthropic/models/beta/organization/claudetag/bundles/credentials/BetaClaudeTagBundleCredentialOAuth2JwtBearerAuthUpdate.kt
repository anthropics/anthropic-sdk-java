package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Send an access token that Claude Tag gets with a signed JWT (RFC 7523). A field left out is
 * unchanged.
 */
class BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val type: JsonValue,
    private val audience: JsonField<String>,
    private val issuer: JsonField<String>,
    private val jwtLifetimeSeconds: JsonField<Int>,
    private val privateKey: JsonField<String>,
    private val scope: JsonField<String>,
    private val subject: JsonField<String>,
    private val tokenEndpoint: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("audience") @ExcludeMissing audience: JsonField<String> = JsonMissing.of(),
        @JsonProperty("issuer") @ExcludeMissing issuer: JsonField<String> = JsonMissing.of(),
        @JsonProperty("jwt_lifetime_seconds")
        @ExcludeMissing
        jwtLifetimeSeconds: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("private_key")
        @ExcludeMissing
        privateKey: JsonField<String> = JsonMissing.of(),
        @JsonProperty("scope") @ExcludeMissing scope: JsonField<String> = JsonMissing.of(),
        @JsonProperty("subject") @ExcludeMissing subject: JsonField<String> = JsonMissing.of(),
        @JsonProperty("token_endpoint")
        @ExcludeMissing
        tokenEndpoint: JsonField<String> = JsonMissing.of(),
    ) : this(
        type,
        audience,
        issuer,
        jwtLifetimeSeconds,
        privateKey,
        scope,
        subject,
        tokenEndpoint,
        mutableMapOf(),
    )

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("oauth2_jwt_bearer")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * The JWT's `aud` claim.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun audience(): Optional<String> = audience.getOptional("audience")

    /**
     * The JWT's `iss` claim.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun issuer(): Optional<String> = issuer.getOptional("issuer")

    /**
     * How many seconds each JWT is valid, 1 to 3,600. Null resets it to 300.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun jwtLifetimeSeconds(): Optional<Int> = jwtLifetimeSeconds.getOptional("jwt_lifetime_seconds")

    /**
     * An unencrypted RSA private key in PEM format. Required when the update changes another field
     * of `auth` or lets the credential match requests that it did not match before. A new key sent
     * alone keeps the current `token_endpoint`, so check that URL first. Never returned.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun privateKey(): Optional<String> = privateKey.getOptional("private_key")

    /**
     * The JWT's `scope` claim. Null sends none.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun scope(): Optional<String> = scope.getOptional("scope")

    /**
     * The JWT's `sub` claim. Null sends none.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun subject(): Optional<String> = subject.getOptional("subject")

    /**
     * The HTTPS URL that exchanges the JWT for an access token.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tokenEndpoint(): Optional<String> = tokenEndpoint.getOptional("token_endpoint")

    /**
     * Returns the raw JSON value of [audience].
     *
     * Unlike [audience], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("audience") @ExcludeMissing fun _audience(): JsonField<String> = audience

    /**
     * Returns the raw JSON value of [issuer].
     *
     * Unlike [issuer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("issuer") @ExcludeMissing fun _issuer(): JsonField<String> = issuer

    /**
     * Returns the raw JSON value of [jwtLifetimeSeconds].
     *
     * Unlike [jwtLifetimeSeconds], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("jwt_lifetime_seconds")
    @ExcludeMissing
    fun _jwtLifetimeSeconds(): JsonField<Int> = jwtLifetimeSeconds

    /**
     * Returns the raw JSON value of [privateKey].
     *
     * Unlike [privateKey], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("private_key") @ExcludeMissing fun _privateKey(): JsonField<String> = privateKey

    /**
     * Returns the raw JSON value of [scope].
     *
     * Unlike [scope], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("scope") @ExcludeMissing fun _scope(): JsonField<String> = scope

    /**
     * Returns the raw JSON value of [subject].
     *
     * Unlike [subject], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("subject") @ExcludeMissing fun _subject(): JsonField<String> = subject

    /**
     * Returns the raw JSON value of [tokenEndpoint].
     *
     * Unlike [tokenEndpoint], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("token_endpoint")
    @ExcludeMissing
    fun _tokenEndpoint(): JsonField<String> = tokenEndpoint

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
         * [BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate]. */
    class Builder internal constructor() {

        private var type: JsonValue = JsonValue.from("oauth2_jwt_bearer")
        private var audience: JsonField<String> = JsonMissing.of()
        private var issuer: JsonField<String> = JsonMissing.of()
        private var jwtLifetimeSeconds: JsonField<Int> = JsonMissing.of()
        private var privateKey: JsonField<String> = JsonMissing.of()
        private var scope: JsonField<String> = JsonMissing.of()
        private var subject: JsonField<String> = JsonMissing.of()
        private var tokenEndpoint: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate:
                BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate
        ) = apply {
            type = betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.type
            audience = betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.audience
            issuer = betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.issuer
            jwtLifetimeSeconds =
                betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.jwtLifetimeSeconds
            privateKey = betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.privateKey
            scope = betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.scope
            subject = betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.subject
            tokenEndpoint = betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.tokenEndpoint
            additionalProperties =
                betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.additionalProperties
                    .toMutableMap()
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("oauth2_jwt_bearer")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** The JWT's `aud` claim. */
        fun audience(audience: String) = audience(JsonField.of(audience))

        /**
         * Sets [Builder.audience] to an arbitrary JSON value.
         *
         * You should usually call [Builder.audience] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun audience(audience: JsonField<String>) = apply { this.audience = audience }

        /** The JWT's `iss` claim. */
        fun issuer(issuer: String) = issuer(JsonField.of(issuer))

        /**
         * Sets [Builder.issuer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.issuer] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun issuer(issuer: JsonField<String>) = apply { this.issuer = issuer }

        /** How many seconds each JWT is valid, 1 to 3,600. Null resets it to 300. */
        fun jwtLifetimeSeconds(jwtLifetimeSeconds: Int?) =
            jwtLifetimeSeconds(JsonField.ofNullable(jwtLifetimeSeconds))

        /**
         * Alias for [Builder.jwtLifetimeSeconds].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun jwtLifetimeSeconds(jwtLifetimeSeconds: Int) =
            jwtLifetimeSeconds(jwtLifetimeSeconds as Int?)

        /**
         * Alias for calling [Builder.jwtLifetimeSeconds] with `jwtLifetimeSeconds.orElse(null)`.
         */
        fun jwtLifetimeSeconds(jwtLifetimeSeconds: Optional<Int>) =
            jwtLifetimeSeconds(jwtLifetimeSeconds.getOrNull())

        /**
         * Sets [Builder.jwtLifetimeSeconds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.jwtLifetimeSeconds] with a well-typed [Int] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun jwtLifetimeSeconds(jwtLifetimeSeconds: JsonField<Int>) = apply {
            this.jwtLifetimeSeconds = jwtLifetimeSeconds
        }

        /**
         * An unencrypted RSA private key in PEM format. Required when the update changes another
         * field of `auth` or lets the credential match requests that it did not match before. A new
         * key sent alone keeps the current `token_endpoint`, so check that URL first. Never
         * returned.
         */
        fun privateKey(privateKey: String) = privateKey(JsonField.of(privateKey))

        /**
         * Sets [Builder.privateKey] to an arbitrary JSON value.
         *
         * You should usually call [Builder.privateKey] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun privateKey(privateKey: JsonField<String>) = apply { this.privateKey = privateKey }

        /** The JWT's `scope` claim. Null sends none. */
        fun scope(scope: String?) = scope(JsonField.ofNullable(scope))

        /** Alias for calling [Builder.scope] with `scope.orElse(null)`. */
        fun scope(scope: Optional<String>) = scope(scope.getOrNull())

        /**
         * Sets [Builder.scope] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scope] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun scope(scope: JsonField<String>) = apply { this.scope = scope }

        /** The JWT's `sub` claim. Null sends none. */
        fun subject(subject: String?) = subject(JsonField.ofNullable(subject))

        /** Alias for calling [Builder.subject] with `subject.orElse(null)`. */
        fun subject(subject: Optional<String>) = subject(subject.getOrNull())

        /**
         * Sets [Builder.subject] to an arbitrary JSON value.
         *
         * You should usually call [Builder.subject] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun subject(subject: JsonField<String>) = apply { this.subject = subject }

        /** The HTTPS URL that exchanges the JWT for an access token. */
        fun tokenEndpoint(tokenEndpoint: String) = tokenEndpoint(JsonField.of(tokenEndpoint))

        /**
         * Sets [Builder.tokenEndpoint] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tokenEndpoint] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tokenEndpoint(tokenEndpoint: JsonField<String>) = apply {
            this.tokenEndpoint = tokenEndpoint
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
         * Returns an immutable instance of
         * [BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate(
                type,
                audience,
                issuer,
                jwtLifetimeSeconds,
                privateKey,
                scope,
                subject,
                tokenEndpoint,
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
    fun validate(): BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate = apply {
        if (validated) {
            return@apply
        }

        _type().let {
            if (it != JsonValue.from("oauth2_jwt_bearer")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        audience()
        issuer()
        jwtLifetimeSeconds()
        privateKey()
        scope()
        subject()
        tokenEndpoint()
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
        type.let { if (it == JsonValue.from("oauth2_jwt_bearer")) 1 else 0 } +
            (if (audience.asKnown().isPresent) 1 else 0) +
            (if (issuer.asKnown().isPresent) 1 else 0) +
            (if (jwtLifetimeSeconds.asKnown().isPresent) 1 else 0) +
            (if (privateKey.asKnown().isPresent) 1 else 0) +
            (if (scope.asKnown().isPresent) 1 else 0) +
            (if (subject.asKnown().isPresent) 1 else 0) +
            (if (tokenEndpoint.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate &&
            type == other.type &&
            audience == other.audience &&
            issuer == other.issuer &&
            jwtLifetimeSeconds == other.jwtLifetimeSeconds &&
            privateKey == other.privateKey &&
            scope == other.scope &&
            subject == other.subject &&
            tokenEndpoint == other.tokenEndpoint &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            type,
            audience,
            issuer,
            jwtLifetimeSeconds,
            privateKey,
            scope,
            subject,
            tokenEndpoint,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate{type=$type, audience=$audience, issuer=$issuer, jwtLifetimeSeconds=$jwtLifetimeSeconds, privateKey=REDACTED, scope=$scope, subject=$subject, tokenEndpoint=REDACTED, additionalProperties=$additionalProperties}"
}

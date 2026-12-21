package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** An access token that Claude Tag gets with a signed JWT (RFC 7523). */
class BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val audience: JsonField<String>,
    private val issuer: JsonField<String>,
    private val jwtLifetimeSeconds: JsonField<Int>,
    private val scope: JsonField<String>,
    private val subject: JsonField<String>,
    private val tokenEndpoint: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("audience") @ExcludeMissing audience: JsonField<String> = JsonMissing.of(),
        @JsonProperty("issuer") @ExcludeMissing issuer: JsonField<String> = JsonMissing.of(),
        @JsonProperty("jwt_lifetime_seconds")
        @ExcludeMissing
        jwtLifetimeSeconds: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("scope") @ExcludeMissing scope: JsonField<String> = JsonMissing.of(),
        @JsonProperty("subject") @ExcludeMissing subject: JsonField<String> = JsonMissing.of(),
        @JsonProperty("token_endpoint")
        @ExcludeMissing
        tokenEndpoint: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(
        audience,
        issuer,
        jwtLifetimeSeconds,
        scope,
        subject,
        tokenEndpoint,
        type,
        mutableMapOf(),
    )

    /**
     * The JWT's `aud` claim.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun audience(): String = audience.getRequired("audience")

    /**
     * The JWT's `iss` claim.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun issuer(): String = issuer.getRequired("issuer")

    /**
     * How many seconds each JWT is valid.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun jwtLifetimeSeconds(): Int = jwtLifetimeSeconds.getRequired("jwt_lifetime_seconds")

    /**
     * The JWT's `scope` claim. Null when it has none.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun scope(): Optional<String> = scope.getOptional("scope")

    /**
     * The JWT's `sub` claim. Null when it has none.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun subject(): Optional<String> = subject.getOptional("subject")

    /**
     * The URL that exchanges the JWT for an access token.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun tokenEndpoint(): String = tokenEndpoint.getRequired("token_endpoint")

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
         * [BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth].
         *
         * The following fields are required:
         * ```java
         * .audience()
         * .issuer()
         * .jwtLifetimeSeconds()
         * .scope()
         * .subject()
         * .tokenEndpoint()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth]. */
    class Builder internal constructor() {

        private var audience: JsonField<String>? = null
        private var issuer: JsonField<String>? = null
        private var jwtLifetimeSeconds: JsonField<Int>? = null
        private var scope: JsonField<String>? = null
        private var subject: JsonField<String>? = null
        private var tokenEndpoint: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("oauth2_jwt_bearer")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaClaudeTagBundleCredentialOAuth2JwtBearerAuth:
                BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth
        ) = apply {
            audience = betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.audience
            issuer = betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.issuer
            jwtLifetimeSeconds = betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.jwtLifetimeSeconds
            scope = betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.scope
            subject = betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.subject
            tokenEndpoint = betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.tokenEndpoint
            type = betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.type
            additionalProperties =
                betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.additionalProperties.toMutableMap()
        }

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

        /** How many seconds each JWT is valid. */
        fun jwtLifetimeSeconds(jwtLifetimeSeconds: Int) =
            jwtLifetimeSeconds(JsonField.of(jwtLifetimeSeconds))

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

        /** The JWT's `scope` claim. Null when it has none. */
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

        /** The JWT's `sub` claim. Null when it has none. */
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

        /** The URL that exchanges the JWT for an access token. */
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
         * Returns an immutable instance of [BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .audience()
         * .issuer()
         * .jwtLifetimeSeconds()
         * .scope()
         * .subject()
         * .tokenEndpoint()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth(
                checkRequired("audience", audience),
                checkRequired("issuer", issuer),
                checkRequired("jwtLifetimeSeconds", jwtLifetimeSeconds),
                checkRequired("scope", scope),
                checkRequired("subject", subject),
                checkRequired("tokenEndpoint", tokenEndpoint),
                type,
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
    fun validate(): BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth = apply {
        if (validated) {
            return@apply
        }

        audience()
        issuer()
        jwtLifetimeSeconds()
        scope()
        subject()
        tokenEndpoint()
        _type().let {
            if (it != JsonValue.from("oauth2_jwt_bearer")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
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
        (if (audience.asKnown().isPresent) 1 else 0) +
            (if (issuer.asKnown().isPresent) 1 else 0) +
            (if (jwtLifetimeSeconds.asKnown().isPresent) 1 else 0) +
            (if (scope.asKnown().isPresent) 1 else 0) +
            (if (subject.asKnown().isPresent) 1 else 0) +
            (if (tokenEndpoint.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("oauth2_jwt_bearer")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth &&
            audience == other.audience &&
            issuer == other.issuer &&
            jwtLifetimeSeconds == other.jwtLifetimeSeconds &&
            scope == other.scope &&
            subject == other.subject &&
            tokenEndpoint == other.tokenEndpoint &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            audience,
            issuer,
            jwtLifetimeSeconds,
            scope,
            subject,
            tokenEndpoint,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth{audience=$audience, issuer=$issuer, jwtLifetimeSeconds=$jwtLifetimeSeconds, scope=$scope, subject=$subject, tokenEndpoint=REDACTED, type=$type, additionalProperties=$additionalProperties}"
}

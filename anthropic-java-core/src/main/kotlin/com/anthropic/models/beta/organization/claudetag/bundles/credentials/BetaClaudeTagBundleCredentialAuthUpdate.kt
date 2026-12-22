package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** How the credential authenticates. */
@JsonDeserialize(using = BetaClaudeTagBundleCredentialAuthUpdate.Deserializer::class)
@JsonSerialize(using = BetaClaudeTagBundleCredentialAuthUpdate.Serializer::class)
class BetaClaudeTagBundleCredentialAuthUpdate
private constructor(
    private val bearer: BetaClaudeTagBundleCredentialBearerAuthParam? = null,
    private val basic: BetaClaudeTagBundleCredentialBasicAuthParam? = null,
    private val gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate? =
        null,
    private val oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            bearer != null -> Type.BEARER
            basic != null -> Type.BASIC
            gcpServiceAccountKey != null -> Type.GCP_SERVICE_ACCOUNT_KEY
            oauth2JwtBearer != null -> Type.OAUTH2_JWT_BEARER
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun scope(): Optional<String> =
        when {
            bearer != null -> Optional.empty()
            basic != null -> Optional.empty()
            gcpServiceAccountKey != null -> gcpServiceAccountKey.scope()
            oauth2JwtBearer != null -> oauth2JwtBearer.scope()
            else -> _json.getProperty<String>("scope").asKnown()
        }

    fun subject(): Optional<String> =
        when {
            bearer != null -> Optional.empty()
            basic != null -> Optional.empty()
            gcpServiceAccountKey != null -> gcpServiceAccountKey.subject()
            oauth2JwtBearer != null -> oauth2JwtBearer.subject()
            else -> _json.getProperty<String>("subject").asKnown()
        }

    /** Send fixed headers. Each replaces a header of the same name that the session sent. */
    fun bearer(): Optional<BetaClaudeTagBundleCredentialBearerAuthParam> =
        Optional.ofNullable(bearer)

    /** Send a username and password by HTTP Basic authentication. */
    fun basic(): Optional<BetaClaudeTagBundleCredentialBasicAuthParam> = Optional.ofNullable(basic)

    /**
     * Send an access token that Claude Tag gets with a Google Cloud service-account key. A field
     * left out is unchanged.
     */
    fun gcpServiceAccountKey():
        Optional<BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate> =
        Optional.ofNullable(gcpServiceAccountKey)

    /**
     * Send an access token that Claude Tag gets with a signed JWT (RFC 7523). A field left out is
     * unchanged.
     */
    fun oauth2JwtBearer(): Optional<BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate> =
        Optional.ofNullable(oauth2JwtBearer)

    fun isBearer(): Boolean = bearer != null

    fun isBasic(): Boolean = basic != null

    fun isGcpServiceAccountKey(): Boolean = gcpServiceAccountKey != null

    fun isOAuth2JwtBearer(): Boolean = oauth2JwtBearer != null

    /** Send fixed headers. Each replaces a header of the same name that the session sent. */
    fun asBearer(): BetaClaudeTagBundleCredentialBearerAuthParam = bearer.getOrThrow("bearer")

    /** Send a username and password by HTTP Basic authentication. */
    fun asBasic(): BetaClaudeTagBundleCredentialBasicAuthParam = basic.getOrThrow("basic")

    /**
     * Send an access token that Claude Tag gets with a Google Cloud service-account key. A field
     * left out is unchanged.
     */
    fun asGcpServiceAccountKey(): BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate =
        gcpServiceAccountKey.getOrThrow("gcpServiceAccountKey")

    /**
     * Send an access token that Claude Tag gets with a signed JWT (RFC 7523). A field left out is
     * unchanged.
     */
    fun asOAuth2JwtBearer(): BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate =
        oauth2JwtBearer.getOrThrow("oauth2JwtBearer")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.anthropic.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = betaClaudeTagBundleCredentialAuthUpdate.accept(new BetaClaudeTagBundleCredentialAuthUpdate.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitBearer(BetaClaudeTagBundleCredentialBearerAuthParam bearer) {
     *         return Optional.of(bearer.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            bearer != null -> visitor.visitBearer(bearer)
            basic != null -> visitor.visitBasic(basic)
            gcpServiceAccountKey != null -> visitor.visitGcpServiceAccountKey(gcpServiceAccountKey)
            oauth2JwtBearer != null -> visitor.visitOAuth2JwtBearer(oauth2JwtBearer)
            else -> visitor.unknown(_json)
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
    fun validate(): BetaClaudeTagBundleCredentialAuthUpdate = apply {
        if (validated) {
            return@apply
        }

        when {
            bearer != null -> bearer.validate()
            basic != null -> basic.validate()
            gcpServiceAccountKey != null -> gcpServiceAccountKey.validate()
            oauth2JwtBearer != null -> oauth2JwtBearer.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaClaudeTagBundleCredentialAuthUpdate: $_json"
                )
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
        when {
            bearer != null -> bearer.validity()
            basic != null -> basic.validity()
            gcpServiceAccountKey != null -> gcpServiceAccountKey.validity()
            oauth2JwtBearer != null -> oauth2JwtBearer.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleCredentialAuthUpdate &&
            bearer == other.bearer &&
            basic == other.basic &&
            gcpServiceAccountKey == other.gcpServiceAccountKey &&
            oauth2JwtBearer == other.oauth2JwtBearer
    }

    override fun hashCode(): Int =
        Objects.hash(bearer, basic, gcpServiceAccountKey, oauth2JwtBearer)

    override fun toString(): String =
        when {
            bearer != null -> "BetaClaudeTagBundleCredentialAuthUpdate{bearer=$bearer}"
            basic != null -> "BetaClaudeTagBundleCredentialAuthUpdate{basic=$basic}"
            gcpServiceAccountKey != null ->
                "BetaClaudeTagBundleCredentialAuthUpdate{gcpServiceAccountKey=$gcpServiceAccountKey}"
            oauth2JwtBearer != null ->
                "BetaClaudeTagBundleCredentialAuthUpdate{oauth2JwtBearer=$oauth2JwtBearer}"
            _json != null -> "BetaClaudeTagBundleCredentialAuthUpdate{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaClaudeTagBundleCredentialAuthUpdate")
        }

    companion object {

        /** Send fixed headers. Each replaces a header of the same name that the session sent. */
        @JvmStatic
        fun ofBearer(bearer: BetaClaudeTagBundleCredentialBearerAuthParam) =
            BetaClaudeTagBundleCredentialAuthUpdate(bearer = bearer)

        /**
         * Returns an immutable instance of [BetaClaudeTagBundleCredentialAuthUpdate] whose
         * [ofBearer] variant is built from the given required [headers].
         */
        @JvmStatic
        fun ofBearer(headers: List<BetaClaudeTagBundleCredentialHeaderParam>) =
            ofBearer(BetaClaudeTagBundleCredentialBearerAuthParam.of(headers))

        /** Send a username and password by HTTP Basic authentication. */
        @JvmStatic
        fun ofBasic(basic: BetaClaudeTagBundleCredentialBasicAuthParam) =
            BetaClaudeTagBundleCredentialAuthUpdate(basic = basic)

        /**
         * Send an access token that Claude Tag gets with a Google Cloud service-account key. A
         * field left out is unchanged.
         */
        @JvmStatic
        fun ofGcpServiceAccountKey(
            gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate
        ) = BetaClaudeTagBundleCredentialAuthUpdate(gcpServiceAccountKey = gcpServiceAccountKey)

        /**
         * Send an access token that Claude Tag gets with a signed JWT (RFC 7523). A field left out
         * is unchanged.
         */
        @JvmStatic
        fun ofOAuth2JwtBearer(
            oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate
        ) = BetaClaudeTagBundleCredentialAuthUpdate(oauth2JwtBearer = oauth2JwtBearer)
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaClaudeTagBundleCredentialAuthUpdate] to a value of type [T].
     */
    interface Visitor<out T> {

        /** Send fixed headers. Each replaces a header of the same name that the session sent. */
        fun visitBearer(bearer: BetaClaudeTagBundleCredentialBearerAuthParam): T

        /** Send a username and password by HTTP Basic authentication. */
        fun visitBasic(basic: BetaClaudeTagBundleCredentialBasicAuthParam): T

        /**
         * Send an access token that Claude Tag gets with a Google Cloud service-account key. A
         * field left out is unchanged.
         */
        fun visitGcpServiceAccountKey(
            gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate
        ): T

        /**
         * Send an access token that Claude Tag gets with a signed JWT (RFC 7523). A field left out
         * is unchanged.
         */
        fun visitOAuth2JwtBearer(
            oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate
        ): T

        /**
         * Maps an unknown variant of [BetaClaudeTagBundleCredentialAuthUpdate] to a value of type
         * [T].
         *
         * An instance of [BetaClaudeTagBundleCredentialAuthUpdate] can contain an unknown variant
         * if it was deserialized from data that doesn't match any known variant. For example, if
         * the SDK is on an older version than the API, then the API may respond with new variants
         * that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaClaudeTagBundleCredentialAuthUpdate: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaClaudeTagBundleCredentialAuthUpdate>(
            BetaClaudeTagBundleCredentialAuthUpdate::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaClaudeTagBundleCredentialAuthUpdate {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "bearer" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialBearerAuthParam>(),
                        )
                        ?.let { BetaClaudeTagBundleCredentialAuthUpdate(bearer = it, _json = json) }
                        ?: BetaClaudeTagBundleCredentialAuthUpdate(_json = json)
                }
                "basic" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialBasicAuthParam>(),
                        )
                        ?.let { BetaClaudeTagBundleCredentialAuthUpdate(basic = it, _json = json) }
                        ?: BetaClaudeTagBundleCredentialAuthUpdate(_json = json)
                }
                "gcp_service_account_key" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<
                                BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate
                            >(),
                        )
                        ?.let {
                            BetaClaudeTagBundleCredentialAuthUpdate(
                                gcpServiceAccountKey = it,
                                _json = json,
                            )
                        } ?: BetaClaudeTagBundleCredentialAuthUpdate(_json = json)
                }
                "oauth2_jwt_bearer" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate>(),
                        )
                        ?.let {
                            BetaClaudeTagBundleCredentialAuthUpdate(
                                oauth2JwtBearer = it,
                                _json = json,
                            )
                        } ?: BetaClaudeTagBundleCredentialAuthUpdate(_json = json)
                }
            }

            return BetaClaudeTagBundleCredentialAuthUpdate(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaClaudeTagBundleCredentialAuthUpdate>(
            BetaClaudeTagBundleCredentialAuthUpdate::class
        ) {

        override fun serialize(
            value: BetaClaudeTagBundleCredentialAuthUpdate,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.bearer != null -> generator.writeObject(value.bearer)
                value.basic != null -> generator.writeObject(value.basic)
                value.gcpServiceAccountKey != null ->
                    generator.writeObject(value.gcpServiceAccountKey)
                value.oauth2JwtBearer != null -> generator.writeObject(value.oauth2JwtBearer)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException("Invalid BetaClaudeTagBundleCredentialAuthUpdate")
            }
        }
    }

    class Type private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val BEARER = Type(JsonField.of("bearer"))

            @JvmField val BASIC = Type(JsonField.of("basic"))

            @JvmField val GCP_SERVICE_ACCOUNT_KEY = Type(JsonField.of("gcp_service_account_key"))

            @JvmField val OAUTH2_JWT_BEARER = Type(JsonField.of("oauth2_jwt_bearer"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "bearer" -> BEARER
                    "basic" -> BASIC
                    "gcp_service_account_key" -> GCP_SERVICE_ACCOUNT_KEY
                    "oauth2_jwt_bearer" -> OAUTH2_JWT_BEARER
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            BEARER,
            BASIC,
            GCP_SERVICE_ACCOUNT_KEY,
            OAUTH2_JWT_BEARER,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            BEARER,
            BASIC,
            GCP_SERVICE_ACCOUNT_KEY,
            OAUTH2_JWT_BEARER,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                BEARER -> Value.BEARER
                BASIC -> Value.BASIC
                GCP_SERVICE_ACCOUNT_KEY -> Value.GCP_SERVICE_ACCOUNT_KEY
                OAUTH2_JWT_BEARER -> Value.OAUTH2_JWT_BEARER
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                BEARER -> Known.BEARER
                BASIC -> Known.BASIC
                GCP_SERVICE_ACCOUNT_KEY -> Known.GCP_SERVICE_ACCOUNT_KEY
                OAUTH2_JWT_BEARER -> Known.OAUTH2_JWT_BEARER
                else -> throw AnthropicInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                AnthropicInvalidDataException("Value is not a String")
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
        fun validate(): Type = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }
}

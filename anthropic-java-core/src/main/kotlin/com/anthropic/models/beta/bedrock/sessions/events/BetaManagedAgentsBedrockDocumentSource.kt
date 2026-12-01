package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.core.toField
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64DocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsPlainTextDocumentSource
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

/** Union type for document source variants on Amazon Bedrock. */
@JsonDeserialize(using = BetaManagedAgentsBedrockDocumentSource.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsBedrockDocumentSource.Serializer::class)
class BetaManagedAgentsBedrockDocumentSource
private constructor(
    private val base64: BetaManagedAgentsBase64DocumentSource? = null,
    private val text: BetaManagedAgentsPlainTextDocumentSource? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            base64 != null -> Type.BASE64
            text != null -> Type.TEXT
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun data(): String =
        when {
            base64 != null -> base64.data()
            text != null -> text.data()
            else -> _json.getProperty<String>("data").getRequired("data")
        }

    fun mediaType(): String =
        when {
            base64 != null -> base64.mediaType()
            text != null -> text._mediaType().toField<String>().getRequired("media_type")
            else -> _json.getProperty<String>("media_type").getRequired("media_type")
        }

    /** Base64-encoded document data. */
    fun base64(): Optional<BetaManagedAgentsBase64DocumentSource> = Optional.ofNullable(base64)

    /** Plain text document content. */
    fun text(): Optional<BetaManagedAgentsPlainTextDocumentSource> = Optional.ofNullable(text)

    fun isBase64(): Boolean = base64 != null

    fun isText(): Boolean = text != null

    /** Base64-encoded document data. */
    fun asBase64(): BetaManagedAgentsBase64DocumentSource = base64.getOrThrow("base64")

    /** Plain text document content. */
    fun asText(): BetaManagedAgentsPlainTextDocumentSource = text.getOrThrow("text")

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
     * Optional<String> result = betaManagedAgentsBedrockDocumentSource.accept(new BetaManagedAgentsBedrockDocumentSource.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitBase64(BetaManagedAgentsBase64DocumentSource base64) {
     *         return Optional.of(base64.toString());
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
            base64 != null -> visitor.visitBase64(base64)
            text != null -> visitor.visitText(text)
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
    fun validate(): BetaManagedAgentsBedrockDocumentSource = apply {
        if (validated) {
            return@apply
        }

        when {
            base64 != null -> base64.validate()
            text != null -> text.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsBedrockDocumentSource: $_json"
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
            base64 != null -> base64.validity()
            text != null -> text.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockDocumentSource &&
            base64 == other.base64 &&
            text == other.text
    }

    override fun hashCode(): Int = Objects.hash(base64, text)

    override fun toString(): String =
        when {
            base64 != null -> "BetaManagedAgentsBedrockDocumentSource{base64=$base64}"
            text != null -> "BetaManagedAgentsBedrockDocumentSource{text=$text}"
            _json != null -> "BetaManagedAgentsBedrockDocumentSource{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsBedrockDocumentSource")
        }

    companion object {

        /** Base64-encoded document data. */
        @JvmStatic
        fun ofBase64(base64: BetaManagedAgentsBase64DocumentSource) =
            BetaManagedAgentsBedrockDocumentSource(base64 = base64)

        /** Plain text document content. */
        @JvmStatic
        fun ofText(text: BetaManagedAgentsPlainTextDocumentSource) =
            BetaManagedAgentsBedrockDocumentSource(text = text)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockDocumentSource] whose [ofText]
         * variant is built from the given required [data].
         */
        @JvmStatic
        fun ofText(data: String) = ofText(BetaManagedAgentsPlainTextDocumentSource.of(data))
    }

    /**
     * An interface that defines how to map each variant of [BetaManagedAgentsBedrockDocumentSource]
     * to a value of type [T].
     */
    interface Visitor<out T> {

        /** Base64-encoded document data. */
        fun visitBase64(base64: BetaManagedAgentsBase64DocumentSource): T

        /** Plain text document content. */
        fun visitText(text: BetaManagedAgentsPlainTextDocumentSource): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsBedrockDocumentSource] to a value of type
         * [T].
         *
         * An instance of [BetaManagedAgentsBedrockDocumentSource] can contain an unknown variant if
         * it was deserialized from data that doesn't match any known variant. For example, if the
         * SDK is on an older version than the API, then the API may respond with new variants that
         * the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsBedrockDocumentSource: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsBedrockDocumentSource>(
            BetaManagedAgentsBedrockDocumentSource::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsBedrockDocumentSource {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "base64" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBase64DocumentSource>(),
                        )
                        ?.let { BetaManagedAgentsBedrockDocumentSource(base64 = it, _json = json) }
                        ?: BetaManagedAgentsBedrockDocumentSource(_json = json)
                }
                "text" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsPlainTextDocumentSource>(),
                        )
                        ?.let { BetaManagedAgentsBedrockDocumentSource(text = it, _json = json) }
                        ?: BetaManagedAgentsBedrockDocumentSource(_json = json)
                }
            }

            return BetaManagedAgentsBedrockDocumentSource(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsBedrockDocumentSource>(
            BetaManagedAgentsBedrockDocumentSource::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsBedrockDocumentSource,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.base64 != null -> generator.writeObject(value.base64)
                value.text != null -> generator.writeObject(value.text)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException("Invalid BetaManagedAgentsBedrockDocumentSource")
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

            @JvmField val BASE64 = Type(JsonField.of("base64"))

            @JvmField val TEXT = Type(JsonField.of("text"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "base64" -> BASE64
                    "text" -> TEXT
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            BASE64,
            TEXT,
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
            BASE64,
            TEXT,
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
                BASE64 -> Value.BASE64
                TEXT -> Value.TEXT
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
                BASE64 -> Known.BASE64
                TEXT -> Known.TEXT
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

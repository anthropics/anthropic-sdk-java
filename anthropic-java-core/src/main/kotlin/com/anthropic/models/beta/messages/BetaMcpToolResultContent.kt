package com.anthropic.models.beta.messages

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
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

@JsonDeserialize(using = BetaMcpToolResultContent.Deserializer::class)
@JsonSerialize(using = BetaMcpToolResultContent.Serializer::class)
class BetaMcpToolResultContent
private constructor(
    private val text: BetaTextBlock? = null,
    private val image: BetaMcpToolResultImageBlock? = null,
    private val _json: JsonValue? = null,
) {

    fun toParam(): BetaMcpToolResultContentParam =
        when {
            text != null -> BetaMcpToolResultContentParam.ofText(text.toParam())
            image != null -> BetaMcpToolResultContentParam.ofImage(image.toParam())
            else -> checkNotNull(_json?.convert(jacksonTypeRef<BetaMcpToolResultContentParam>()))
        }

    fun type(): Type =
        when {
            text != null -> Type.TEXT
            image != null -> Type.IMAGE
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun text(): Optional<BetaTextBlock> = Optional.ofNullable(text)

    /**
     * An image that an MCP tool returned. A `text` block takes the place of an image that is left
     * out.
     */
    fun image(): Optional<BetaMcpToolResultImageBlock> = Optional.ofNullable(image)

    fun isText(): Boolean = text != null

    fun isImage(): Boolean = image != null

    fun asText(): BetaTextBlock = text.getOrThrow("text")

    /**
     * An image that an MCP tool returned. A `text` block takes the place of an image that is left
     * out.
     */
    fun asImage(): BetaMcpToolResultImageBlock = image.getOrThrow("image")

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
     * Optional<String> result = betaMcpToolResultContent.accept(new BetaMcpToolResultContent.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitText(BetaTextBlock text) {
     *         return Optional.of(text.toString());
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
            text != null -> visitor.visitText(text)
            image != null -> visitor.visitImage(image)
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
    fun validate(): BetaMcpToolResultContent = apply {
        if (validated) {
            return@apply
        }

        when {
            text != null -> text.validate()
            image != null -> image.validate()
            else -> throw AnthropicInvalidDataException("Unknown BetaMcpToolResultContent: $_json")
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
            text != null -> text.validity()
            image != null -> image.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaMcpToolResultContent && text == other.text && image == other.image
    }

    override fun hashCode(): Int = Objects.hash(text, image)

    override fun toString(): String =
        when {
            text != null -> "BetaMcpToolResultContent{text=$text}"
            image != null -> "BetaMcpToolResultContent{image=$image}"
            _json != null -> "BetaMcpToolResultContent{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaMcpToolResultContent")
        }

    companion object {

        @JvmStatic fun ofText(text: BetaTextBlock) = BetaMcpToolResultContent(text = text)

        /**
         * An image that an MCP tool returned. A `text` block takes the place of an image that is
         * left out.
         */
        @JvmStatic
        fun ofImage(image: BetaMcpToolResultImageBlock) = BetaMcpToolResultContent(image = image)

        /**
         * Returns an immutable instance of [BetaMcpToolResultContent] whose [ofImage] variant is
         * built from the given required [source].
         */
        @JvmStatic
        fun ofImage(source: BetaMcpToolResultImageBlock.Source) =
            ofImage(BetaMcpToolResultImageBlock.of(source))

        /**
         * Alias for calling [ofImage] with `BetaMcpToolResultImageBlock.Source.ofBase64(base64)`.
         */
        @JvmStatic
        fun ofImage(base64: BetaBase64ImageSource) =
            ofImage(BetaMcpToolResultImageBlock.Source.ofBase64(base64))
    }

    /**
     * An interface that defines how to map each variant of [BetaMcpToolResultContent] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        fun visitText(text: BetaTextBlock): T

        /**
         * An image that an MCP tool returned. A `text` block takes the place of an image that is
         * left out.
         */
        fun visitImage(image: BetaMcpToolResultImageBlock): T

        /**
         * Maps an unknown variant of [BetaMcpToolResultContent] to a value of type [T].
         *
         * An instance of [BetaMcpToolResultContent] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaMcpToolResultContent: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaMcpToolResultContent>(BetaMcpToolResultContent::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaMcpToolResultContent {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "text" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaTextBlock>())?.let {
                        BetaMcpToolResultContent(text = it, _json = json)
                    } ?: BetaMcpToolResultContent(_json = json)
                }
                "image" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaMcpToolResultImageBlock>())
                        ?.let { BetaMcpToolResultContent(image = it, _json = json) }
                        ?: BetaMcpToolResultContent(_json = json)
                }
            }

            return BetaMcpToolResultContent(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaMcpToolResultContent>(BetaMcpToolResultContent::class) {

        override fun serialize(
            value: BetaMcpToolResultContent,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.text != null -> generator.writeObject(value.text)
                value.image != null -> generator.writeObject(value.image)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaMcpToolResultContent")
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

            @JvmField val TEXT = Type(JsonField.of("text"))

            @JvmField val IMAGE = Type(JsonField.of("image"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "text" -> TEXT
                    "image" -> IMAGE
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            TEXT,
            IMAGE,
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
            TEXT,
            IMAGE,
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
                TEXT -> Value.TEXT
                IMAGE -> Value.IMAGE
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
                TEXT -> Known.TEXT
                IMAGE -> Known.IMAGE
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

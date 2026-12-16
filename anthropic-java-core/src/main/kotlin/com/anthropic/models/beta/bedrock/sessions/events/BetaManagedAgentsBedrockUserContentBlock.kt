package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64DocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64ImageSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsPlainTextDocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsTextBlock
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

/** Content block in a user message. Can be `text`, `image`, or `document`. */
@JsonDeserialize(using = BetaManagedAgentsBedrockUserContentBlock.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsBedrockUserContentBlock.Serializer::class)
class BetaManagedAgentsBedrockUserContentBlock
private constructor(
    private val text: BetaManagedAgentsTextBlock? = null,
    private val image: BetaManagedAgentsBedrockImageBlock? = null,
    private val document: BetaManagedAgentsBedrockDocumentBlock? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            text != null -> Type.TEXT
            image != null -> Type.IMAGE
            document != null -> Type.DOCUMENT
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** Regular text content. */
    fun text(): Optional<BetaManagedAgentsTextBlock> = Optional.ofNullable(text)

    /**
     * Image content, specified directly as base64 data. Amazon Bedrock does not take an image by
     * URL or by file ID.
     */
    fun image(): Optional<BetaManagedAgentsBedrockImageBlock> = Optional.ofNullable(image)

    /**
     * Document content, specified directly as base64 data or as text. Amazon Bedrock does not take
     * a document by URL or by file ID. A base64 document must be a PDF, with `media_type` set to
     * `application/pdf`.
     */
    fun document(): Optional<BetaManagedAgentsBedrockDocumentBlock> = Optional.ofNullable(document)

    fun isText(): Boolean = text != null

    fun isImage(): Boolean = image != null

    fun isDocument(): Boolean = document != null

    /** Regular text content. */
    fun asText(): BetaManagedAgentsTextBlock = text.getOrThrow("text")

    /**
     * Image content, specified directly as base64 data. Amazon Bedrock does not take an image by
     * URL or by file ID.
     */
    fun asImage(): BetaManagedAgentsBedrockImageBlock = image.getOrThrow("image")

    /**
     * Document content, specified directly as base64 data or as text. Amazon Bedrock does not take
     * a document by URL or by file ID. A base64 document must be a PDF, with `media_type` set to
     * `application/pdf`.
     */
    fun asDocument(): BetaManagedAgentsBedrockDocumentBlock = document.getOrThrow("document")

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
     * Optional<String> result = betaManagedAgentsBedrockUserContentBlock.accept(new BetaManagedAgentsBedrockUserContentBlock.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitText(BetaManagedAgentsTextBlock text) {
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
            document != null -> visitor.visitDocument(document)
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
    fun validate(): BetaManagedAgentsBedrockUserContentBlock = apply {
        if (validated) {
            return@apply
        }

        when {
            text != null -> text.validate()
            image != null -> image.validate()
            document != null -> document.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsBedrockUserContentBlock: $_json"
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
            text != null -> text.validity()
            image != null -> image.validity()
            document != null -> document.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockUserContentBlock &&
            text == other.text &&
            image == other.image &&
            document == other.document
    }

    override fun hashCode(): Int = Objects.hash(text, image, document)

    override fun toString(): String =
        when {
            text != null -> "BetaManagedAgentsBedrockUserContentBlock{text=$text}"
            image != null -> "BetaManagedAgentsBedrockUserContentBlock{image=$image}"
            document != null -> "BetaManagedAgentsBedrockUserContentBlock{document=$document}"
            _json != null -> "BetaManagedAgentsBedrockUserContentBlock{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsBedrockUserContentBlock")
        }

    companion object {

        /** Regular text content. */
        @JvmStatic
        fun ofText(text: BetaManagedAgentsTextBlock) =
            BetaManagedAgentsBedrockUserContentBlock(text = text)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockUserContentBlock] whose
         * [ofText] variant is built from the given required [text].
         */
        @JvmStatic fun ofText(text: String) = ofText(BetaManagedAgentsTextBlock.of(text))

        /**
         * Image content, specified directly as base64 data. Amazon Bedrock does not take an image
         * by URL or by file ID.
         */
        @JvmStatic
        fun ofImage(image: BetaManagedAgentsBedrockImageBlock) =
            BetaManagedAgentsBedrockUserContentBlock(image = image)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockUserContentBlock] whose
         * [ofImage] variant is built from the given required [source].
         */
        @JvmStatic
        fun ofImage(source: BetaManagedAgentsBedrockImageSource) =
            ofImage(BetaManagedAgentsBedrockImageBlock.of(source))

        /**
         * Alias for calling [ofImage] with `BetaManagedAgentsBedrockImageSource.ofBase64(base64)`.
         */
        @JvmStatic
        fun ofImage(base64: BetaManagedAgentsBase64ImageSource) =
            ofImage(BetaManagedAgentsBedrockImageSource.ofBase64(base64))

        /**
         * Document content, specified directly as base64 data or as text. Amazon Bedrock does not
         * take a document by URL or by file ID. A base64 document must be a PDF, with `media_type`
         * set to `application/pdf`.
         */
        @JvmStatic
        fun ofDocument(document: BetaManagedAgentsBedrockDocumentBlock) =
            BetaManagedAgentsBedrockUserContentBlock(document = document)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockUserContentBlock] whose
         * [ofDocument] variant is built from the given required [source].
         */
        @JvmStatic
        fun ofDocument(source: BetaManagedAgentsBedrockDocumentSource) =
            ofDocument(BetaManagedAgentsBedrockDocumentBlock.of(source))

        /**
         * Alias for calling [ofDocument] with
         * `BetaManagedAgentsBedrockDocumentSource.ofBase64(base64)`.
         */
        @JvmStatic
        fun ofDocument(base64: BetaManagedAgentsBase64DocumentSource) =
            ofDocument(BetaManagedAgentsBedrockDocumentSource.ofBase64(base64))

        /**
         * Alias for calling [ofDocument] with
         * `BetaManagedAgentsBedrockDocumentSource.ofText(text)`.
         */
        @JvmStatic
        fun ofDocument(text: BetaManagedAgentsPlainTextDocumentSource) =
            ofDocument(BetaManagedAgentsBedrockDocumentSource.ofText(text))
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaManagedAgentsBedrockUserContentBlock] to a value of type [T].
     */
    interface Visitor<out T> {

        /** Regular text content. */
        fun visitText(text: BetaManagedAgentsTextBlock): T

        /**
         * Image content, specified directly as base64 data. Amazon Bedrock does not take an image
         * by URL or by file ID.
         */
        fun visitImage(image: BetaManagedAgentsBedrockImageBlock): T

        /**
         * Document content, specified directly as base64 data or as text. Amazon Bedrock does not
         * take a document by URL or by file ID. A base64 document must be a PDF, with `media_type`
         * set to `application/pdf`.
         */
        fun visitDocument(document: BetaManagedAgentsBedrockDocumentBlock): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsBedrockUserContentBlock] to a value of type
         * [T].
         *
         * An instance of [BetaManagedAgentsBedrockUserContentBlock] can contain an unknown variant
         * if it was deserialized from data that doesn't match any known variant. For example, if
         * the SDK is on an older version than the API, then the API may respond with new variants
         * that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsBedrockUserContentBlock: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsBedrockUserContentBlock>(
            BetaManagedAgentsBedrockUserContentBlock::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsBedrockUserContentBlock {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "text" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsTextBlock>())?.let {
                        BetaManagedAgentsBedrockUserContentBlock(text = it, _json = json)
                    } ?: BetaManagedAgentsBedrockUserContentBlock(_json = json)
                }
                "image" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockImageBlock>(),
                        )
                        ?.let { BetaManagedAgentsBedrockUserContentBlock(image = it, _json = json) }
                        ?: BetaManagedAgentsBedrockUserContentBlock(_json = json)
                }
                "document" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockDocumentBlock>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockUserContentBlock(document = it, _json = json)
                        } ?: BetaManagedAgentsBedrockUserContentBlock(_json = json)
                }
            }

            return BetaManagedAgentsBedrockUserContentBlock(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsBedrockUserContentBlock>(
            BetaManagedAgentsBedrockUserContentBlock::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsBedrockUserContentBlock,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.text != null -> generator.writeObject(value.text)
                value.image != null -> generator.writeObject(value.image)
                value.document != null -> generator.writeObject(value.document)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException("Invalid BetaManagedAgentsBedrockUserContentBlock")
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

            @JvmField val DOCUMENT = Type(JsonField.of("document"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "text" -> TEXT
                    "image" -> IMAGE
                    "document" -> DOCUMENT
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
            DOCUMENT,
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
            DOCUMENT,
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
                DOCUMENT -> Value.DOCUMENT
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
                DOCUMENT -> Known.DOCUMENT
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

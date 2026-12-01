package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64DocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64ImageSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsPlainTextDocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsTextBlock
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/** Parameters for sending a user message to the session. */
class BetaManagedAgentsBedrockUserMessageEventParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val content: JsonField<List<BetaManagedAgentsBedrockUserContentBlock>>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("content")
        @ExcludeMissing
        content: JsonField<List<BetaManagedAgentsBedrockUserContentBlock>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(content, type, mutableMapOf())

    /**
     * Array of content blocks for the user message.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun content(): List<BetaManagedAgentsBedrockUserContentBlock> = content.getRequired("content")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("user.message")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content")
    @ExcludeMissing
    fun _content(): JsonField<List<BetaManagedAgentsBedrockUserContentBlock>> = content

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
         * [BetaManagedAgentsBedrockUserMessageEventParams].
         *
         * The following fields are required:
         * ```java
         * .content()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockUserMessageEventParams] with
         * the required [content] set to the given value.
         */
        @JvmStatic
        fun of(content: List<BetaManagedAgentsBedrockUserContentBlock>) =
            builder().content(content).build()
    }

    /** A builder for [BetaManagedAgentsBedrockUserMessageEventParams]. */
    class Builder internal constructor() {

        private var content: JsonField<MutableList<BetaManagedAgentsBedrockUserContentBlock>>? =
            null
        private var type: JsonValue = JsonValue.from("user.message")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockUserMessageEventParams:
                BetaManagedAgentsBedrockUserMessageEventParams
        ) = apply {
            content =
                betaManagedAgentsBedrockUserMessageEventParams.content
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            type = betaManagedAgentsBedrockUserMessageEventParams.type
            additionalProperties =
                betaManagedAgentsBedrockUserMessageEventParams.additionalProperties.toMutableMap()
        }

        /** Array of content blocks for the user message. */
        fun content(content: List<BetaManagedAgentsBedrockUserContentBlock>) =
            content(JsonField.of(content))

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed
         * `List<BetaManagedAgentsBedrockUserContentBlock>` value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun content(content: JsonField<List<BetaManagedAgentsBedrockUserContentBlock>>) = apply {
            this.content = content.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockUserContentBlock] to [Builder.content].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addContent(content: BetaManagedAgentsBedrockUserContentBlock) = apply {
            this.content =
                (this.content ?: JsonField.of(mutableListOf())).also {
                    checkKnown("content", it).add(content)
                }
        }

        /**
         * Alias for calling [addContent] with
         * `BetaManagedAgentsBedrockUserContentBlock.ofText(text)`.
         */
        fun addContent(text: BetaManagedAgentsTextBlock) =
            addContent(BetaManagedAgentsBedrockUserContentBlock.ofText(text))

        /**
         * Alias for calling [addContent] with the following:
         * ```java
         * BetaManagedAgentsTextBlock.builder()
         *     .text(text)
         *     .build()
         * ```
         */
        fun addTextContent(text: String) =
            addContent(BetaManagedAgentsTextBlock.builder().text(text).build())

        /**
         * Alias for calling [addContent] with
         * `BetaManagedAgentsBedrockUserContentBlock.ofImage(image)`.
         */
        fun addContent(image: BetaManagedAgentsBedrockImageBlock) =
            addContent(BetaManagedAgentsBedrockUserContentBlock.ofImage(image))

        /**
         * Alias for calling [addContent] with the following:
         * ```java
         * BetaManagedAgentsBedrockImageBlock.builder()
         *     .source(source)
         *     .build()
         * ```
         */
        fun addImageContent(source: BetaManagedAgentsBedrockImageSource) =
            addContent(BetaManagedAgentsBedrockImageBlock.builder().source(source).build())

        /**
         * Alias for calling [addImageContent] with
         * `BetaManagedAgentsBedrockImageSource.ofBase64(base64)`.
         */
        fun addImageContent(base64: BetaManagedAgentsBase64ImageSource) =
            addImageContent(BetaManagedAgentsBedrockImageSource.ofBase64(base64))

        /**
         * Alias for calling [addContent] with
         * `BetaManagedAgentsBedrockUserContentBlock.ofDocument(document)`.
         */
        fun addContent(document: BetaManagedAgentsBedrockDocumentBlock) =
            addContent(BetaManagedAgentsBedrockUserContentBlock.ofDocument(document))

        /**
         * Alias for calling [addContent] with the following:
         * ```java
         * BetaManagedAgentsBedrockDocumentBlock.builder()
         *     .source(source)
         *     .build()
         * ```
         */
        fun addDocumentContent(source: BetaManagedAgentsBedrockDocumentSource) =
            addContent(BetaManagedAgentsBedrockDocumentBlock.builder().source(source).build())

        /**
         * Alias for calling [addDocumentContent] with
         * `BetaManagedAgentsBedrockDocumentSource.ofBase64(base64)`.
         */
        fun addDocumentContent(base64: BetaManagedAgentsBase64DocumentSource) =
            addDocumentContent(BetaManagedAgentsBedrockDocumentSource.ofBase64(base64))

        /**
         * Alias for calling [addDocumentContent] with
         * `BetaManagedAgentsBedrockDocumentSource.ofText(text)`.
         */
        fun addDocumentContent(text: BetaManagedAgentsPlainTextDocumentSource) =
            addDocumentContent(BetaManagedAgentsBedrockDocumentSource.ofText(text))

        /**
         * Alias for calling [addDocumentContent] with the following:
         * ```java
         * BetaManagedAgentsPlainTextDocumentSource.builder()
         *     .data(data)
         *     .build()
         * ```
         */
        fun addTextDocumentContent(data: String) =
            addDocumentContent(
                BetaManagedAgentsPlainTextDocumentSource.builder().data(data).build()
            )

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("user.message")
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockUserMessageEventParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .content()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockUserMessageEventParams =
            BetaManagedAgentsBedrockUserMessageEventParams(
                checkRequired("content", content).map { it.toImmutable() },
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
    fun validate(): BetaManagedAgentsBedrockUserMessageEventParams = apply {
        if (validated) {
            return@apply
        }

        content().forEach { it.validate() }
        _type().let {
            if (it != JsonValue.from("user.message")) {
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
        (content.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            type.let { if (it == JsonValue.from("user.message")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockUserMessageEventParams &&
            content == other.content &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(content, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockUserMessageEventParams{content=$content, type=$type, additionalProperties=$additionalProperties}"
}

package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64DocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsPlainTextDocumentSource
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Document content, specified directly as base64 data or as text. Amazon Bedrock does not take a
 * document by URL or by file ID. A base64 document must be a PDF, with `media_type` set to
 * `application/pdf`.
 */
class BetaManagedAgentsBedrockDocumentBlock
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val source: JsonField<BetaManagedAgentsBedrockDocumentSource>,
    private val type: JsonValue,
    private val context: JsonField<String>,
    private val title: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("source")
        @ExcludeMissing
        source: JsonField<BetaManagedAgentsBedrockDocumentSource> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("context") @ExcludeMissing context: JsonField<String> = JsonMissing.of(),
        @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
    ) : this(source, type, context, title, mutableMapOf())

    /**
     * The source of the document data.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun source(): BetaManagedAgentsBedrockDocumentSource = source.getRequired("source")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("document")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Additional context about the document for the model.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun context(): Optional<String> = context.getOptional("context")

    /**
     * The title of the document.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun title(): Optional<String> = title.getOptional("title")

    /**
     * Returns the raw JSON value of [source].
     *
     * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("source")
    @ExcludeMissing
    fun _source(): JsonField<BetaManagedAgentsBedrockDocumentSource> = source

    /**
     * Returns the raw JSON value of [context].
     *
     * Unlike [context], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("context") @ExcludeMissing fun _context(): JsonField<String> = context

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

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
         * [BetaManagedAgentsBedrockDocumentBlock].
         *
         * The following fields are required:
         * ```java
         * .source()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockDocumentBlock] with the
         * required [source] set to the given value.
         */
        @JvmStatic
        fun of(source: BetaManagedAgentsBedrockDocumentSource) = builder().source(source).build()

        /**
         * Alias for calling [of] with `BetaManagedAgentsBedrockDocumentSource.ofBase64(base64)`.
         */
        @JvmStatic
        fun of(base64: BetaManagedAgentsBase64DocumentSource) =
            of(BetaManagedAgentsBedrockDocumentSource.ofBase64(base64))

        /** Alias for calling [of] with `BetaManagedAgentsBedrockDocumentSource.ofText(text)`. */
        @JvmStatic
        fun of(text: BetaManagedAgentsPlainTextDocumentSource) =
            of(BetaManagedAgentsBedrockDocumentSource.ofText(text))
    }

    /** A builder for [BetaManagedAgentsBedrockDocumentBlock]. */
    class Builder internal constructor() {

        private var source: JsonField<BetaManagedAgentsBedrockDocumentSource>? = null
        private var type: JsonValue = JsonValue.from("document")
        private var context: JsonField<String> = JsonMissing.of()
        private var title: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockDocumentBlock: BetaManagedAgentsBedrockDocumentBlock
        ) = apply {
            source = betaManagedAgentsBedrockDocumentBlock.source
            type = betaManagedAgentsBedrockDocumentBlock.type
            context = betaManagedAgentsBedrockDocumentBlock.context
            title = betaManagedAgentsBedrockDocumentBlock.title
            additionalProperties =
                betaManagedAgentsBedrockDocumentBlock.additionalProperties.toMutableMap()
        }

        /** The source of the document data. */
        fun source(source: BetaManagedAgentsBedrockDocumentSource) = source(JsonField.of(source))

        /**
         * Sets [Builder.source] to an arbitrary JSON value.
         *
         * You should usually call [Builder.source] with a well-typed
         * [BetaManagedAgentsBedrockDocumentSource] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun source(source: JsonField<BetaManagedAgentsBedrockDocumentSource>) = apply {
            this.source = source
        }

        /**
         * Alias for calling [source] with
         * `BetaManagedAgentsBedrockDocumentSource.ofBase64(base64)`.
         */
        fun source(base64: BetaManagedAgentsBase64DocumentSource) =
            source(BetaManagedAgentsBedrockDocumentSource.ofBase64(base64))

        /**
         * Alias for calling [source] with `BetaManagedAgentsBedrockDocumentSource.ofText(text)`.
         */
        fun source(text: BetaManagedAgentsPlainTextDocumentSource) =
            source(BetaManagedAgentsBedrockDocumentSource.ofText(text))

        /**
         * Alias for calling [source] with the following:
         * ```java
         * BetaManagedAgentsPlainTextDocumentSource.builder()
         *     .data(data)
         *     .build()
         * ```
         */
        fun textSource(data: String) =
            source(BetaManagedAgentsPlainTextDocumentSource.builder().data(data).build())

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("document")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Additional context about the document for the model. */
        fun context(context: String?) = context(JsonField.ofNullable(context))

        /** Alias for calling [Builder.context] with `context.orElse(null)`. */
        fun context(context: Optional<String>) = context(context.getOrNull())

        /**
         * Sets [Builder.context] to an arbitrary JSON value.
         *
         * You should usually call [Builder.context] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun context(context: JsonField<String>) = apply { this.context = context }

        /** The title of the document. */
        fun title(title: String?) = title(JsonField.ofNullable(title))

        /** Alias for calling [Builder.title] with `title.orElse(null)`. */
        fun title(title: Optional<String>) = title(title.getOrNull())

        /**
         * Sets [Builder.title] to an arbitrary JSON value.
         *
         * You should usually call [Builder.title] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun title(title: JsonField<String>) = apply { this.title = title }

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
         * Returns an immutable instance of [BetaManagedAgentsBedrockDocumentBlock].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .source()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockDocumentBlock =
            BetaManagedAgentsBedrockDocumentBlock(
                checkRequired("source", source),
                type,
                context,
                title,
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
    fun validate(): BetaManagedAgentsBedrockDocumentBlock = apply {
        if (validated) {
            return@apply
        }

        source().validate()
        _type().let {
            if (it != JsonValue.from("document")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        context()
        title()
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
        (source.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("document")) 1 else 0 } +
            (if (context.asKnown().isPresent) 1 else 0) +
            (if (title.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockDocumentBlock &&
            source == other.source &&
            type == other.type &&
            context == other.context &&
            title == other.title &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(source, type, context, title, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockDocumentBlock{source=$source, type=$type, context=$context, title=$title, additionalProperties=$additionalProperties}"
}

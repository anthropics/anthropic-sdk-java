package com.anthropic.models.beta.messages

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.allMaxBy
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.core.toImmutable
import com.anthropic.core.toJsonString
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class BetaToolResultBlockParam
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val toolUseId: JsonField<String>,
    private val type: JsonValue,
    private val cacheControl: JsonField<BetaCacheControlEphemeral>,
    private val content: JsonField<Content>,
    private val isError: JsonField<Boolean>,
    private val status: JsonField<Status>,
    private val toolsetName: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("tool_use_id")
        @ExcludeMissing
        toolUseId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("cache_control")
        @ExcludeMissing
        cacheControl: JsonField<BetaCacheControlEphemeral> = JsonMissing.of(),
        @JsonProperty("content") @ExcludeMissing content: JsonField<Content> = JsonMissing.of(),
        @JsonProperty("is_error") @ExcludeMissing isError: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("toolset_name")
        @ExcludeMissing
        toolsetName: JsonField<String> = JsonMissing.of(),
    ) : this(toolUseId, type, cacheControl, content, isError, status, toolsetName, mutableMapOf())

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun toolUseId(): String = toolUseId.getRequired("tool_use_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("tool_result")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Create a cache control breakpoint at this content block.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cacheControl(): Optional<BetaCacheControlEphemeral> =
        cacheControl.getOptional("cache_control")

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun content(): Optional<Content> = content.getOptional("content")

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isError(): Optional<Boolean> = isError.getOptional("is_error")

    /**
     * The state of the tool call after this result. `running` keeps the call open, so that later
     * `user` messages can send more results for it. `running` works only for a call to a custom
     * tool that the request defines, and only when the model made that call directly, not from code
     * execution. The request must then declare the `wait_20261101` tool. `completed` and `failed`
     * end the call, and `failed` means the same as `is_error: true`. `status` and `is_error` cannot
     * be sent together. Without `status`, the call ends as `failed` if `is_error` is true, and as
     * `completed` otherwise.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun status(): Optional<Status> = status.getOptional("status")

    /**
     * For a toolset member tool_result, the toolset family of the paired tool_use.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun toolsetName(): Optional<String> = toolsetName.getOptional("toolset_name")

    /**
     * Returns the raw JSON value of [toolUseId].
     *
     * Unlike [toolUseId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tool_use_id") @ExcludeMissing fun _toolUseId(): JsonField<String> = toolUseId

    /**
     * Returns the raw JSON value of [cacheControl].
     *
     * Unlike [cacheControl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cache_control")
    @ExcludeMissing
    fun _cacheControl(): JsonField<BetaCacheControlEphemeral> = cacheControl

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content") @ExcludeMissing fun _content(): JsonField<Content> = content

    /**
     * Returns the raw JSON value of [isError].
     *
     * Unlike [isError], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_error") @ExcludeMissing fun _isError(): JsonField<Boolean> = isError

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [toolsetName].
     *
     * Unlike [toolsetName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("toolset_name")
    @ExcludeMissing
    fun _toolsetName(): JsonField<String> = toolsetName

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
         * Returns a mutable builder for constructing an instance of [BetaToolResultBlockParam].
         *
         * The following fields are required:
         * ```java
         * .toolUseId()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaToolResultBlockParam] with the required [toolUseId]
         * set to the given value.
         */
        @JvmStatic fun of(toolUseId: String) = builder().toolUseId(toolUseId).build()
    }

    /** A builder for [BetaToolResultBlockParam]. */
    class Builder internal constructor() {

        private var toolUseId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("tool_result")
        private var cacheControl: JsonField<BetaCacheControlEphemeral> = JsonMissing.of()
        private var content: JsonField<Content> = JsonMissing.of()
        private var isError: JsonField<Boolean> = JsonMissing.of()
        private var status: JsonField<Status> = JsonMissing.of()
        private var toolsetName: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaToolResultBlockParam: BetaToolResultBlockParam) = apply {
            toolUseId = betaToolResultBlockParam.toolUseId
            type = betaToolResultBlockParam.type
            cacheControl = betaToolResultBlockParam.cacheControl
            content = betaToolResultBlockParam.content
            isError = betaToolResultBlockParam.isError
            status = betaToolResultBlockParam.status
            toolsetName = betaToolResultBlockParam.toolsetName
            additionalProperties = betaToolResultBlockParam.additionalProperties.toMutableMap()
        }

        fun toolUseId(toolUseId: String) = toolUseId(JsonField.of(toolUseId))

        /**
         * Sets [Builder.toolUseId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolUseId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun toolUseId(toolUseId: JsonField<String>) = apply { this.toolUseId = toolUseId }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("tool_result")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Create a cache control breakpoint at this content block. */
        fun cacheControl(cacheControl: BetaCacheControlEphemeral?) =
            cacheControl(JsonField.ofNullable(cacheControl))

        /** Alias for calling [Builder.cacheControl] with `cacheControl.orElse(null)`. */
        fun cacheControl(cacheControl: Optional<BetaCacheControlEphemeral>) =
            cacheControl(cacheControl.getOrNull())

        /**
         * Sets [Builder.cacheControl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cacheControl] with a well-typed
         * [BetaCacheControlEphemeral] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun cacheControl(cacheControl: JsonField<BetaCacheControlEphemeral>) = apply {
            this.cacheControl = cacheControl
        }

        fun content(content: Content) = content(JsonField.of(content))

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed [Content] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun content(content: JsonField<Content>) = apply { this.content = content }

        /** Alias for calling [content] with `Content.ofString(string)`. */
        fun content(string: String) = content(Content.ofString(string))

        /**
         * Sets the content to a string representing the JSON serialized form of a given object.
         * This is useful when passing data that is the result of a tool use invocation.
         *
         * @see content
         */
        fun contentAsJson(toolUseResult: Any) = apply { content(toJsonString(toolUseResult)) }

        /** Alias for calling [content] with `Content.ofBlocks(blocks)`. */
        fun contentOfBlocks(blocks: List<Content.Block>) = content(Content.ofBlocks(blocks))

        fun isError(isError: Boolean) = isError(JsonField.of(isError))

        /**
         * Sets [Builder.isError] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isError] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun isError(isError: JsonField<Boolean>) = apply { this.isError = isError }

        /**
         * The state of the tool call after this result. `running` keeps the call open, so that
         * later `user` messages can send more results for it. `running` works only for a call to a
         * custom tool that the request defines, and only when the model made that call directly,
         * not from code execution. The request must then declare the `wait_20261101` tool.
         * `completed` and `failed` end the call, and `failed` means the same as `is_error: true`.
         * `status` and `is_error` cannot be sent together. Without `status`, the call ends as
         * `failed` if `is_error` is true, and as `completed` otherwise.
         */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /** For a toolset member tool_result, the toolset family of the paired tool_use. */
        fun toolsetName(toolsetName: String?) = toolsetName(JsonField.ofNullable(toolsetName))

        /** Alias for calling [Builder.toolsetName] with `toolsetName.orElse(null)`. */
        fun toolsetName(toolsetName: Optional<String>) = toolsetName(toolsetName.getOrNull())

        /**
         * Sets [Builder.toolsetName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolsetName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun toolsetName(toolsetName: JsonField<String>) = apply { this.toolsetName = toolsetName }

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
         * Returns an immutable instance of [BetaToolResultBlockParam].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .toolUseId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaToolResultBlockParam =
            BetaToolResultBlockParam(
                checkRequired("toolUseId", toolUseId),
                type,
                cacheControl,
                content,
                isError,
                status,
                toolsetName,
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
    fun validate(): BetaToolResultBlockParam = apply {
        if (validated) {
            return@apply
        }

        toolUseId()
        _type().let {
            if (it != JsonValue.from("tool_result")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        cacheControl().ifPresent { it.validate() }
        content().ifPresent { it.validate() }
        isError()
        status().ifPresent { it.validate() }
        toolsetName()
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
        (if (toolUseId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("tool_result")) 1 else 0 } +
            (cacheControl.asKnown().getOrNull()?.validity() ?: 0) +
            (content.asKnown().getOrNull()?.validity() ?: 0) +
            (if (isError.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (toolsetName.asKnown().isPresent) 1 else 0)

    @JsonDeserialize(using = Content.Deserializer::class)
    @JsonSerialize(using = Content.Serializer::class)
    class Content
    private constructor(
        private val string: String? = null,
        private val blocks: List<Block>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun blocks(): Optional<List<Block>> = Optional.ofNullable(blocks)

        fun isString(): Boolean = string != null

        fun isBlocks(): Boolean = blocks != null

        fun asString(): String = string.getOrThrow("string")

        fun asBlocks(): List<Block> = blocks.getOrThrow("blocks")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = content.accept(new Content.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitString(String string) {
         *         return Optional.of(string.toString());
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
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                string != null -> visitor.visitString(string)
                blocks != null -> visitor.visitBlocks(blocks)
                else -> visitor.unknown(_json)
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
        fun validate(): Content = apply {
            if (validated) {
                return@apply
            }

            when {
                string != null -> {}
                blocks != null -> blocks.forEach { it.validate() }
                else -> throw AnthropicInvalidDataException("Unknown Content: $_json")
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                string != null -> 1
                blocks != null -> blocks.sumOf { it.validity().toInt() }
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Content && string == other.string && blocks == other.blocks
        }

        override fun hashCode(): Int = Objects.hash(string, blocks)

        override fun toString(): String =
            when {
                string != null -> "Content{string=$string}"
                blocks != null -> "Content{blocks=$blocks}"
                _json != null -> "Content{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Content")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Content(string = string)

            @JvmStatic fun ofBlocks(blocks: List<Block>) = Content(blocks = blocks.toImmutable())
        }

        /**
         * An interface that defines how to map each variant of [Content] to a value of type [T].
         */
        interface Visitor<out T> {

            fun visitString(string: String): T

            fun visitBlocks(blocks: List<Block>): T

            /**
             * Maps an unknown variant of [Content] to a value of type [T].
             *
             * An instance of [Content] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Content: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Content>(Content::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Content {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                Content(string = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<List<Block>>())?.let {
                                Content(blocks = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Content(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Content>(Content::class) {

            override fun serialize(
                value: Content,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.blocks != null -> generator.writeObject(value.blocks)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Content")
                }
            }
        }

        @JsonDeserialize(using = Block.Deserializer::class)
        @JsonSerialize(using = Block.Serializer::class)
        class Block
        private constructor(
            private val text: BetaTextBlockParam? = null,
            private val image: BetaImageBlockParam? = null,
            private val searchResult: BetaSearchResultBlockParam? = null,
            private val document: BetaRequestDocumentBlock? = null,
            private val toolReference: BetaToolReferenceBlockParam? = null,
            private val browserState: BetaBrowserStateBlockParam? = null,
            private val _json: JsonValue? = null,
        ) {

            fun type(): Type =
                when {
                    text != null -> Type.TEXT
                    image != null -> Type.IMAGE
                    searchResult != null -> Type.SEARCH_RESULT
                    document != null -> Type.DOCUMENT
                    toolReference != null -> Type.TOOL_REFERENCE
                    browserState != null -> Type.BROWSER_STATE
                    else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
                }

            fun cacheControl(): Optional<BetaCacheControlEphemeral> =
                when {
                    text != null -> text.cacheControl()
                    image != null -> image.cacheControl()
                    searchResult != null -> searchResult.cacheControl()
                    document != null -> document.cacheControl()
                    toolReference != null -> toolReference.cacheControl()
                    browserState != null -> browserState.cacheControl()
                    else -> _json.getProperty<BetaCacheControlEphemeral>("cache_control").asKnown()
                }

            fun title(): Optional<String> =
                when {
                    text != null -> Optional.empty()
                    image != null -> Optional.empty()
                    searchResult != null -> Optional.of(searchResult.title())
                    document != null -> document.title()
                    toolReference != null -> Optional.empty()
                    browserState != null -> Optional.empty()
                    else -> _json.getProperty<String>("title").asKnown()
                }

            fun text(): Optional<BetaTextBlockParam> = Optional.ofNullable(text)

            fun image(): Optional<BetaImageBlockParam> = Optional.ofNullable(image)

            fun searchResult(): Optional<BetaSearchResultBlockParam> =
                Optional.ofNullable(searchResult)

            fun document(): Optional<BetaRequestDocumentBlock> = Optional.ofNullable(document)

            /** Tool reference block that can be included in tool_result content. */
            fun toolReference(): Optional<BetaToolReferenceBlockParam> =
                Optional.ofNullable(toolReference)

            /**
             * The caller's browser state after a browser toolset member call — the full inventory
             * of open tabs, which tab is active, and any side effects (tabs opened, download state
             * changes) the call produced.
             *
             * At most one per `tool_result`, only on a non-error result answering a browser toolset
             * member `tool_use`. The server renders the model-visible text from it; the model never
             * sees the raw fields.
             */
            fun browserState(): Optional<BetaBrowserStateBlockParam> =
                Optional.ofNullable(browserState)

            fun isText(): Boolean = text != null

            fun isImage(): Boolean = image != null

            fun isSearchResult(): Boolean = searchResult != null

            fun isDocument(): Boolean = document != null

            fun isToolReference(): Boolean = toolReference != null

            fun isBrowserState(): Boolean = browserState != null

            fun asText(): BetaTextBlockParam = text.getOrThrow("text")

            fun asImage(): BetaImageBlockParam = image.getOrThrow("image")

            fun asSearchResult(): BetaSearchResultBlockParam =
                searchResult.getOrThrow("searchResult")

            fun asDocument(): BetaRequestDocumentBlock = document.getOrThrow("document")

            /** Tool reference block that can be included in tool_result content. */
            fun asToolReference(): BetaToolReferenceBlockParam =
                toolReference.getOrThrow("toolReference")

            /**
             * The caller's browser state after a browser toolset member call — the full inventory
             * of open tabs, which tab is active, and any side effects (tabs opened, download state
             * changes) the call produced.
             *
             * At most one per `tool_result`, only on a non-error result answering a browser toolset
             * member `tool_use`. The server renders the model-visible text from it; the model never
             * sees the raw fields.
             */
            fun asBrowserState(): BetaBrowserStateBlockParam =
                browserState.getOrThrow("browserState")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.anthropic.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = block.accept(new Block.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitText(BetaTextBlockParam text) {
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
             * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    text != null -> visitor.visitText(text)
                    image != null -> visitor.visitImage(image)
                    searchResult != null -> visitor.visitSearchResult(searchResult)
                    document != null -> visitor.visitDocument(document)
                    toolReference != null -> visitor.visitToolReference(toolReference)
                    browserState != null -> visitor.visitBrowserState(browserState)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Block = apply {
                if (validated) {
                    return@apply
                }

                when {
                    text != null -> text.validate()
                    image != null -> image.validate()
                    searchResult != null -> searchResult.validate()
                    document != null -> document.validate()
                    toolReference != null -> toolReference.validate()
                    browserState != null -> browserState.validate()
                    else -> throw AnthropicInvalidDataException("Unknown Block: $_json")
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                when {
                    text != null -> text.validity()
                    image != null -> image.validity()
                    searchResult != null -> searchResult.validity()
                    document != null -> document.validity()
                    toolReference != null -> toolReference.validity()
                    browserState != null -> browserState.validity()
                    else -> 0
                }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Block &&
                    text == other.text &&
                    image == other.image &&
                    searchResult == other.searchResult &&
                    document == other.document &&
                    toolReference == other.toolReference &&
                    browserState == other.browserState
            }

            override fun hashCode(): Int =
                Objects.hash(text, image, searchResult, document, toolReference, browserState)

            override fun toString(): String =
                when {
                    text != null -> "Block{text=$text}"
                    image != null -> "Block{image=$image}"
                    searchResult != null -> "Block{searchResult=$searchResult}"
                    document != null -> "Block{document=$document}"
                    toolReference != null -> "Block{toolReference=$toolReference}"
                    browserState != null -> "Block{browserState=$browserState}"
                    _json != null -> "Block{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Block")
                }

            companion object {

                @JvmStatic fun ofText(text: BetaTextBlockParam) = Block(text = text)

                /**
                 * Returns an immutable instance of [Block] whose [ofText] variant is built from the
                 * given required [text].
                 */
                @JvmStatic fun ofText(text: String) = ofText(BetaTextBlockParam.of(text))

                @JvmStatic fun ofImage(image: BetaImageBlockParam) = Block(image = image)

                /**
                 * Returns an immutable instance of [Block] whose [ofImage] variant is built from
                 * the given required [source].
                 */
                @JvmStatic
                fun ofImage(source: BetaImageBlockParam.Source) =
                    ofImage(BetaImageBlockParam.of(source))

                /**
                 * Alias for calling [ofImage] with `BetaImageBlockParam.Source.ofBase64(base64)`.
                 */
                @JvmStatic
                fun ofImage(base64: BetaBase64ImageSource) =
                    ofImage(BetaImageBlockParam.Source.ofBase64(base64))

                /** Alias for calling [ofImage] with `BetaImageBlockParam.Source.ofUrl(url)`. */
                @JvmStatic
                fun ofImage(url: BetaUrlImageSource) =
                    ofImage(BetaImageBlockParam.Source.ofUrl(url))

                /** Alias for calling [ofImage] with `BetaImageBlockParam.Source.ofFile(file)`. */
                @JvmStatic
                fun ofImage(file: BetaFileImageSource) =
                    ofImage(BetaImageBlockParam.Source.ofFile(file))

                @JvmStatic
                fun ofSearchResult(searchResult: BetaSearchResultBlockParam) =
                    Block(searchResult = searchResult)

                @JvmStatic
                fun ofDocument(document: BetaRequestDocumentBlock) = Block(document = document)

                /**
                 * Returns an immutable instance of [Block] whose [ofDocument] variant is built from
                 * the given required [source].
                 */
                @JvmStatic
                fun ofDocument(source: BetaRequestDocumentBlock.Source) =
                    ofDocument(BetaRequestDocumentBlock.of(source))

                /**
                 * Alias for calling [ofDocument] with
                 * `BetaRequestDocumentBlock.Source.ofBase64(base64)`.
                 */
                @JvmStatic
                fun ofDocument(base64: BetaBase64PdfSource) =
                    ofDocument(BetaRequestDocumentBlock.Source.ofBase64(base64))

                /**
                 * Alias for calling [ofDocument] with
                 * `BetaRequestDocumentBlock.Source.ofText(text)`.
                 */
                @JvmStatic
                fun ofDocument(text: BetaPlainTextSource) =
                    ofDocument(BetaRequestDocumentBlock.Source.ofText(text))

                /**
                 * Alias for calling [ofDocument] with
                 * `BetaRequestDocumentBlock.Source.ofContent(content)`.
                 */
                @JvmStatic
                fun ofDocument(content: BetaContentBlockSource) =
                    ofDocument(BetaRequestDocumentBlock.Source.ofContent(content))

                /**
                 * Alias for calling [ofDocument] with `BetaRequestDocumentBlock.Source.ofUrl(url)`.
                 */
                @JvmStatic
                fun ofDocument(url: BetaUrlPdfSource) =
                    ofDocument(BetaRequestDocumentBlock.Source.ofUrl(url))

                /**
                 * Alias for calling [ofDocument] with
                 * `BetaRequestDocumentBlock.Source.ofFile(file)`.
                 */
                @JvmStatic
                fun ofDocument(file: BetaFileDocumentSource) =
                    ofDocument(BetaRequestDocumentBlock.Source.ofFile(file))

                /** Tool reference block that can be included in tool_result content. */
                @JvmStatic
                fun ofToolReference(toolReference: BetaToolReferenceBlockParam) =
                    Block(toolReference = toolReference)

                /**
                 * Returns an immutable instance of [Block] whose [ofToolReference] variant is built
                 * from the given required [toolName].
                 */
                @JvmStatic
                fun ofToolReference(toolName: String) =
                    ofToolReference(BetaToolReferenceBlockParam.of(toolName))

                /**
                 * The caller's browser state after a browser toolset member call — the full
                 * inventory of open tabs, which tab is active, and any side effects (tabs opened,
                 * download state changes) the call produced.
                 *
                 * At most one per `tool_result`, only on a non-error result answering a browser
                 * toolset member `tool_use`. The server renders the model-visible text from it; the
                 * model never sees the raw fields.
                 */
                @JvmStatic
                fun ofBrowserState(browserState: BetaBrowserStateBlockParam) =
                    Block(browserState = browserState)

                /**
                 * Returns an immutable instance of [Block] whose [ofBrowserState] variant is built
                 * from the given required [tabs].
                 */
                @JvmStatic
                fun ofBrowserState(tabs: List<BetaBrowserStateTabEntry>) =
                    ofBrowserState(BetaBrowserStateBlockParam.of(tabs))
            }

            /**
             * An interface that defines how to map each variant of [Block] to a value of type [T].
             */
            interface Visitor<out T> {

                fun visitText(text: BetaTextBlockParam): T

                fun visitImage(image: BetaImageBlockParam): T

                fun visitSearchResult(searchResult: BetaSearchResultBlockParam): T

                fun visitDocument(document: BetaRequestDocumentBlock): T

                /** Tool reference block that can be included in tool_result content. */
                fun visitToolReference(toolReference: BetaToolReferenceBlockParam): T

                /**
                 * The caller's browser state after a browser toolset member call — the full
                 * inventory of open tabs, which tab is active, and any side effects (tabs opened,
                 * download state changes) the call produced.
                 *
                 * At most one per `tool_result`, only on a non-error result answering a browser
                 * toolset member `tool_use`. The server renders the model-visible text from it; the
                 * model never sees the raw fields.
                 */
                fun visitBrowserState(browserState: BetaBrowserStateBlockParam): T

                /**
                 * Maps an unknown variant of [Block] to a value of type [T].
                 *
                 * An instance of [Block] can contain an unknown variant if it was deserialized from
                 * data that doesn't match any known variant. For example, if the SDK is on an older
                 * version than the API, then the API may respond with new variants that the SDK is
                 * unaware of.
                 *
                 * @throws AnthropicInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw AnthropicInvalidDataException("Unknown Block: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Block>(Block::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Block {
                    val json = JsonValue.fromJsonNode(node)
                    val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                    when (type) {
                        "text" -> {
                            return tryDeserialize(node, jacksonTypeRef<BetaTextBlockParam>())?.let {
                                Block(text = it, _json = json)
                            } ?: Block(_json = json)
                        }
                        "image" -> {
                            return tryDeserialize(node, jacksonTypeRef<BetaImageBlockParam>())
                                ?.let { Block(image = it, _json = json) } ?: Block(_json = json)
                        }
                        "search_result" -> {
                            return tryDeserialize(
                                    node,
                                    jacksonTypeRef<BetaSearchResultBlockParam>(),
                                )
                                ?.let { Block(searchResult = it, _json = json) }
                                ?: Block(_json = json)
                        }
                        "document" -> {
                            return tryDeserialize(node, jacksonTypeRef<BetaRequestDocumentBlock>())
                                ?.let { Block(document = it, _json = json) } ?: Block(_json = json)
                        }
                        "tool_reference" -> {
                            return tryDeserialize(
                                    node,
                                    jacksonTypeRef<BetaToolReferenceBlockParam>(),
                                )
                                ?.let { Block(toolReference = it, _json = json) }
                                ?: Block(_json = json)
                        }
                        "browser_state" -> {
                            return tryDeserialize(
                                    node,
                                    jacksonTypeRef<BetaBrowserStateBlockParam>(),
                                )
                                ?.let { Block(browserState = it, _json = json) }
                                ?: Block(_json = json)
                        }
                    }

                    return Block(_json = json)
                }
            }

            internal class Serializer : BaseSerializer<Block>(Block::class) {

                override fun serialize(
                    value: Block,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.text != null -> generator.writeObject(value.text)
                        value.image != null -> generator.writeObject(value.image)
                        value.searchResult != null -> generator.writeObject(value.searchResult)
                        value.document != null -> generator.writeObject(value.document)
                        value.toolReference != null -> generator.writeObject(value.toolReference)
                        value.browserState != null -> generator.writeObject(value.browserState)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid Block")
                    }
                }
            }

            class Type private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val TEXT = Type(JsonField.of("text"))

                    @JvmField val IMAGE = Type(JsonField.of("image"))

                    @JvmField val SEARCH_RESULT = Type(JsonField.of("search_result"))

                    @JvmField val DOCUMENT = Type(JsonField.of("document"))

                    @JvmField val TOOL_REFERENCE = Type(JsonField.of("tool_reference"))

                    @JvmField val BROWSER_STATE = Type(JsonField.of("browser_state"))

                    @JvmStatic
                    fun of(value: String): Type =
                        // Intern known values so `==` works
                        when (value) {
                            "text" -> TEXT
                            "image" -> IMAGE
                            "search_result" -> SEARCH_RESULT
                            "document" -> DOCUMENT
                            "tool_reference" -> TOOL_REFERENCE
                            "browser_state" -> BROWSER_STATE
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
                    SEARCH_RESULT,
                    DOCUMENT,
                    TOOL_REFERENCE,
                    BROWSER_STATE,
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    TEXT,
                    IMAGE,
                    SEARCH_RESULT,
                    DOCUMENT,
                    TOOL_REFERENCE,
                    BROWSER_STATE,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        TEXT -> Value.TEXT
                        IMAGE -> Value.IMAGE
                        SEARCH_RESULT -> Value.SEARCH_RESULT
                        DOCUMENT -> Value.DOCUMENT
                        TOOL_REFERENCE -> Value.TOOL_REFERENCE
                        BROWSER_STATE -> Value.BROWSER_STATE
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws AnthropicInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        TEXT -> Known.TEXT
                        IMAGE -> Known.IMAGE
                        SEARCH_RESULT -> Known.SEARCH_RESULT
                        DOCUMENT -> Known.DOCUMENT
                        TOOL_REFERENCE -> Known.TOOL_REFERENCE
                        BROWSER_STATE -> Known.BROWSER_STATE
                        else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws AnthropicInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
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
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws AnthropicInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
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
    }

    /**
     * The state of the tool call after this result. `running` keeps the call open, so that later
     * `user` messages can send more results for it. `running` works only for a call to a custom
     * tool that the request defines, and only when the model made that call directly, not from code
     * execution. The request must then declare the `wait_20261101` tool. `completed` and `failed`
     * end the call, and `failed` means the same as `is_error: true`. `status` and `is_error` cannot
     * be sent together. Without `status`, the call ends as `failed` if `is_error` is true, and as
     * `completed` otherwise.
     */
    class Status private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val RUNNING = Status(JsonField.of("running"))

            @JvmField val COMPLETED = Status(JsonField.of("completed"))

            @JvmField val FAILED = Status(JsonField.of("failed"))

            @JvmStatic
            fun of(value: String): Status =
                // Intern known values so `==` works
                when (value) {
                    "running" -> RUNNING
                    "completed" -> COMPLETED
                    "failed" -> FAILED
                    else -> Status(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Status =
                value.asString().getOrNull()?.let { of(it) } ?: Status(value)
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            RUNNING,
            COMPLETED,
            FAILED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RUNNING,
            COMPLETED,
            FAILED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                RUNNING -> Value.RUNNING
                COMPLETED -> Value.COMPLETED
                FAILED -> Value.FAILED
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
                RUNNING -> Known.RUNNING
                COMPLETED -> Known.COMPLETED
                FAILED -> Known.FAILED
                else -> throw AnthropicInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaToolResultBlockParam &&
            toolUseId == other.toolUseId &&
            type == other.type &&
            cacheControl == other.cacheControl &&
            content == other.content &&
            isError == other.isError &&
            status == other.status &&
            toolsetName == other.toolsetName &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            toolUseId,
            type,
            cacheControl,
            content,
            isError,
            status,
            toolsetName,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaToolResultBlockParam{toolUseId=$toolUseId, type=$type, cacheControl=$cacheControl, content=$content, isError=$isError, status=$status, toolsetName=$toolsetName, additionalProperties=$additionalProperties}"
}

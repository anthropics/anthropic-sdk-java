package com.anthropic.models.beta.messages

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

class BetaRawContentBlockStopEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val index: JsonField<Long>,
    private val type: JsonValue,
    private val incomplete: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("index") @ExcludeMissing index: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("incomplete")
        @ExcludeMissing
        incomplete: JsonField<Boolean> = JsonMissing.of(),
    ) : this(index, type, incomplete, mutableMapOf())

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun index(): Long = index.getRequired("index")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("content_block_stop")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * `true` when the block is left out of `content`, because the response stopped or a fallback
     * model took over before the block was complete. A `fallback` block that follows has the same
     * `index`. Do not run an incomplete `tool_use` block, or parse the input of an incomplete
     * `tool_use`, `server_tool_use` or `mcp_tool_use` block. `false` when the block is in
     * `content`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun incomplete(): Optional<Boolean> = incomplete.getOptional("incomplete")

    /**
     * Returns the raw JSON value of [index].
     *
     * Unlike [index], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("index") @ExcludeMissing fun _index(): JsonField<Long> = index

    /**
     * Returns the raw JSON value of [incomplete].
     *
     * Unlike [incomplete], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("incomplete") @ExcludeMissing fun _incomplete(): JsonField<Boolean> = incomplete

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
         * Returns a mutable builder for constructing an instance of [BetaRawContentBlockStopEvent].
         *
         * The following fields are required:
         * ```java
         * .index()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaRawContentBlockStopEvent] with the required [index]
         * set to the given value.
         */
        @JvmStatic fun of(index: Long) = builder().index(index).build()
    }

    /** A builder for [BetaRawContentBlockStopEvent]. */
    class Builder internal constructor() {

        private var index: JsonField<Long>? = null
        private var type: JsonValue = JsonValue.from("content_block_stop")
        private var incomplete: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaRawContentBlockStopEvent: BetaRawContentBlockStopEvent) = apply {
            index = betaRawContentBlockStopEvent.index
            type = betaRawContentBlockStopEvent.type
            incomplete = betaRawContentBlockStopEvent.incomplete
            additionalProperties = betaRawContentBlockStopEvent.additionalProperties.toMutableMap()
        }

        fun index(index: Long) = index(JsonField.of(index))

        /**
         * Sets [Builder.index] to an arbitrary JSON value.
         *
         * You should usually call [Builder.index] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun index(index: JsonField<Long>) = apply { this.index = index }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("content_block_stop")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * `true` when the block is left out of `content`, because the response stopped or a
         * fallback model took over before the block was complete. A `fallback` block that follows
         * has the same `index`. Do not run an incomplete `tool_use` block, or parse the input of an
         * incomplete `tool_use`, `server_tool_use` or `mcp_tool_use` block. `false` when the block
         * is in `content`.
         */
        fun incomplete(incomplete: Boolean) = incomplete(JsonField.of(incomplete))

        /**
         * Sets [Builder.incomplete] to an arbitrary JSON value.
         *
         * You should usually call [Builder.incomplete] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun incomplete(incomplete: JsonField<Boolean>) = apply { this.incomplete = incomplete }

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
         * Returns an immutable instance of [BetaRawContentBlockStopEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .index()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaRawContentBlockStopEvent =
            BetaRawContentBlockStopEvent(
                checkRequired("index", index),
                type,
                incomplete,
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
    fun validate(): BetaRawContentBlockStopEvent = apply {
        if (validated) {
            return@apply
        }

        index()
        _type().let {
            if (it != JsonValue.from("content_block_stop")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        incomplete()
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
        (if (index.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("content_block_stop")) 1 else 0 } +
            (if (incomplete.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaRawContentBlockStopEvent &&
            index == other.index &&
            type == other.type &&
            incomplete == other.incomplete &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(index, type, incomplete, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaRawContentBlockStopEvent{index=$index, type=$type, incomplete=$incomplete, additionalProperties=$additionalProperties}"
}

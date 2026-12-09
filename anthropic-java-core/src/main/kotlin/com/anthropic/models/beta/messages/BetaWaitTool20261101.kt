package com.anthropic.models.beta.messages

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
 * The tool that the model calls when it has nothing to do until a running tool call has a result.
 *
 * Declare it from the first request of a conversation, so that `tools` does not change midway. A
 * request must declare it once `messages` holds a `tool_result` whose `status` is `running`, or a
 * later result for the same call.
 *
 * The API does not wait. After a `wait` call, send your next request when a result is ready, or
 * when any `timeout_seconds` in the `wait` call's input or your `max_wait_seconds` has passed. In
 * that request, answer the `wait` call with a `tool_result` of its own, and send each ready result
 * as a `tool_result` with the `tool_use_id` of the call that it belongs to.
 */
class BetaWaitTool20261101
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val name: JsonValue,
    private val type: JsonValue,
    private val cacheControl: JsonField<BetaCacheControlEphemeral>,
    private val maxWaitSeconds: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("name") @ExcludeMissing name: JsonValue = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("cache_control")
        @ExcludeMissing
        cacheControl: JsonField<BetaCacheControlEphemeral> = JsonMissing.of(),
        @JsonProperty("max_wait_seconds")
        @ExcludeMissing
        maxWaitSeconds: JsonField<Long> = JsonMissing.of(),
    ) : this(name, type, cacheControl, maxWaitSeconds, mutableMapOf())

    /**
     * Name of the tool.
     *
     * This is how the tool will be called by the model and in `tool_use` blocks.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("wait")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonValue = name

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("wait_20261101")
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
     * The longest that one wait may last, in seconds. The model is told this limit. The API does
     * not enforce it, so your code must end the wait.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maxWaitSeconds(): Optional<Long> = maxWaitSeconds.getOptional("max_wait_seconds")

    /**
     * Returns the raw JSON value of [cacheControl].
     *
     * Unlike [cacheControl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cache_control")
    @ExcludeMissing
    fun _cacheControl(): JsonField<BetaCacheControlEphemeral> = cacheControl

    /**
     * Returns the raw JSON value of [maxWaitSeconds].
     *
     * Unlike [maxWaitSeconds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_wait_seconds")
    @ExcludeMissing
    fun _maxWaitSeconds(): JsonField<Long> = maxWaitSeconds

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

        /** Returns a mutable builder for constructing an instance of [BetaWaitTool20261101]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaWaitTool20261101]. */
    class Builder internal constructor() {

        private var name: JsonValue = JsonValue.from("wait")
        private var type: JsonValue = JsonValue.from("wait_20261101")
        private var cacheControl: JsonField<BetaCacheControlEphemeral> = JsonMissing.of()
        private var maxWaitSeconds: JsonField<Long> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaWaitTool20261101: BetaWaitTool20261101) = apply {
            name = betaWaitTool20261101.name
            type = betaWaitTool20261101.type
            cacheControl = betaWaitTool20261101.cacheControl
            maxWaitSeconds = betaWaitTool20261101.maxWaitSeconds
            additionalProperties = betaWaitTool20261101.additionalProperties.toMutableMap()
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("wait")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun name(name: JsonValue) = apply { this.name = name }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("wait_20261101")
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

        /**
         * The longest that one wait may last, in seconds. The model is told this limit. The API
         * does not enforce it, so your code must end the wait.
         */
        fun maxWaitSeconds(maxWaitSeconds: Long) = maxWaitSeconds(JsonField.of(maxWaitSeconds))

        /**
         * Sets [Builder.maxWaitSeconds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxWaitSeconds] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun maxWaitSeconds(maxWaitSeconds: JsonField<Long>) = apply {
            this.maxWaitSeconds = maxWaitSeconds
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
         * Returns an immutable instance of [BetaWaitTool20261101].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BetaWaitTool20261101 =
            BetaWaitTool20261101(
                name,
                type,
                cacheControl,
                maxWaitSeconds,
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
    fun validate(): BetaWaitTool20261101 = apply {
        if (validated) {
            return@apply
        }

        _name().let {
            if (it != JsonValue.from("wait")) {
                throw AnthropicInvalidDataException("'name' is invalid, received $it")
            }
        }
        _type().let {
            if (it != JsonValue.from("wait_20261101")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        cacheControl().ifPresent { it.validate() }
        maxWaitSeconds()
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
        name.let { if (it == JsonValue.from("wait")) 1 else 0 } +
            type.let { if (it == JsonValue.from("wait_20261101")) 1 else 0 } +
            (cacheControl.asKnown().getOrNull()?.validity() ?: 0) +
            (if (maxWaitSeconds.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaWaitTool20261101 &&
            name == other.name &&
            type == other.type &&
            cacheControl == other.cacheControl &&
            maxWaitSeconds == other.maxWaitSeconds &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(name, type, cacheControl, maxWaitSeconds, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaWaitTool20261101{name=$name, type=$type, cacheControl=$cacheControl, maxWaitSeconds=$maxWaitSeconds, additionalProperties=$additionalProperties}"
}

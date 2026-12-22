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
import kotlin.jvm.optionals.getOrNull

class BetaIncompleteToolUseBlock
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val name: JsonField<String>,
    private val partialJson: JsonField<String>,
    private val toolUseId: JsonField<String>,
    private val toolsetName: JsonField<String>,
    private val type: JsonValue,
    private val caller: JsonField<BetaToolUseCaller>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("partial_json")
        @ExcludeMissing
        partialJson: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tool_use_id")
        @ExcludeMissing
        toolUseId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("toolset_name")
        @ExcludeMissing
        toolsetName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("caller")
        @ExcludeMissing
        caller: JsonField<BetaToolUseCaller> = JsonMissing.of(),
    ) : this(name, partialJson, toolUseId, toolsetName, type, caller, mutableMapOf())

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * The input so far. It can be empty, and it can be invalid JSON.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun partialJson(): String = partialJson.getRequired("partial_json")

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun toolUseId(): String = toolUseId.getRequired("tool_use_id")

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun toolsetName(): Optional<String> = toolsetName.getOptional("toolset_name")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("incomplete_tool_use")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Which party invoked the tool call: the model directly, or a server tool on its behalf.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun caller(): Optional<BetaToolUseCaller> = caller.getOptional("caller")

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [partialJson].
     *
     * Unlike [partialJson], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("partial_json")
    @ExcludeMissing
    fun _partialJson(): JsonField<String> = partialJson

    /**
     * Returns the raw JSON value of [toolUseId].
     *
     * Unlike [toolUseId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tool_use_id") @ExcludeMissing fun _toolUseId(): JsonField<String> = toolUseId

    /**
     * Returns the raw JSON value of [toolsetName].
     *
     * Unlike [toolsetName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("toolset_name")
    @ExcludeMissing
    fun _toolsetName(): JsonField<String> = toolsetName

    /**
     * Returns the raw JSON value of [caller].
     *
     * Unlike [caller], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("caller") @ExcludeMissing fun _caller(): JsonField<BetaToolUseCaller> = caller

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
         * Returns a mutable builder for constructing an instance of [BetaIncompleteToolUseBlock].
         *
         * The following fields are required:
         * ```java
         * .name()
         * .partialJson()
         * .toolUseId()
         * .toolsetName()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaIncompleteToolUseBlock]. */
    class Builder internal constructor() {

        private var name: JsonField<String>? = null
        private var partialJson: JsonField<String>? = null
        private var toolUseId: JsonField<String>? = null
        private var toolsetName: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("incomplete_tool_use")
        private var caller: JsonField<BetaToolUseCaller> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaIncompleteToolUseBlock: BetaIncompleteToolUseBlock) = apply {
            name = betaIncompleteToolUseBlock.name
            partialJson = betaIncompleteToolUseBlock.partialJson
            toolUseId = betaIncompleteToolUseBlock.toolUseId
            toolsetName = betaIncompleteToolUseBlock.toolsetName
            type = betaIncompleteToolUseBlock.type
            caller = betaIncompleteToolUseBlock.caller
            additionalProperties = betaIncompleteToolUseBlock.additionalProperties.toMutableMap()
        }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** The input so far. It can be empty, and it can be invalid JSON. */
        fun partialJson(partialJson: String) = partialJson(JsonField.of(partialJson))

        /**
         * Sets [Builder.partialJson] to an arbitrary JSON value.
         *
         * You should usually call [Builder.partialJson] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun partialJson(partialJson: JsonField<String>) = apply { this.partialJson = partialJson }

        fun toolUseId(toolUseId: String) = toolUseId(JsonField.of(toolUseId))

        /**
         * Sets [Builder.toolUseId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolUseId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun toolUseId(toolUseId: JsonField<String>) = apply { this.toolUseId = toolUseId }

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

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("incomplete_tool_use")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * Which party invoked the tool call: the model directly, or a server tool on its behalf.
         */
        fun caller(caller: BetaToolUseCaller) = caller(JsonField.of(caller))

        /**
         * Sets [Builder.caller] to an arbitrary JSON value.
         *
         * You should usually call [Builder.caller] with a well-typed [BetaToolUseCaller] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun caller(caller: JsonField<BetaToolUseCaller>) = apply { this.caller = caller }

        /** Alias for calling [caller] with `BetaToolUseCaller.ofDirect(direct)`. */
        fun caller(direct: BetaDirectCaller) = caller(BetaToolUseCaller.ofDirect(direct))

        /**
         * Alias for calling [caller] with
         * `BetaToolUseCaller.ofCodeExecution20250825(codeExecution20250825)`.
         */
        fun caller(codeExecution20250825: BetaServerToolCaller) =
            caller(BetaToolUseCaller.ofCodeExecution20250825(codeExecution20250825))

        /**
         * Alias for calling [caller] with the following:
         * ```java
         * BetaServerToolCaller.builder()
         *     .toolId(toolId)
         *     .build()
         * ```
         */
        fun codeExecution20250825Caller(toolId: String) =
            caller(BetaServerToolCaller.builder().toolId(toolId).build())

        /**
         * Alias for calling [caller] with
         * `BetaToolUseCaller.ofCodeExecution20260120(codeExecution20260120)`.
         */
        fun caller(codeExecution20260120: BetaServerToolCaller20260120) =
            caller(BetaToolUseCaller.ofCodeExecution20260120(codeExecution20260120))

        /**
         * Alias for calling [caller] with the following:
         * ```java
         * BetaServerToolCaller20260120.builder()
         *     .toolId(toolId)
         *     .build()
         * ```
         */
        fun codeExecution20260120Caller(toolId: String) =
            caller(BetaServerToolCaller20260120.builder().toolId(toolId).build())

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
         * Returns an immutable instance of [BetaIncompleteToolUseBlock].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .name()
         * .partialJson()
         * .toolUseId()
         * .toolsetName()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaIncompleteToolUseBlock =
            BetaIncompleteToolUseBlock(
                checkRequired("name", name),
                checkRequired("partialJson", partialJson),
                checkRequired("toolUseId", toolUseId),
                checkRequired("toolsetName", toolsetName),
                type,
                caller,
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
    fun validate(): BetaIncompleteToolUseBlock = apply {
        if (validated) {
            return@apply
        }

        name()
        partialJson()
        toolUseId()
        toolsetName()
        _type().let {
            if (it != JsonValue.from("incomplete_tool_use")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        caller().ifPresent { it.validate() }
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
        (if (name.asKnown().isPresent) 1 else 0) +
            (if (partialJson.asKnown().isPresent) 1 else 0) +
            (if (toolUseId.asKnown().isPresent) 1 else 0) +
            (if (toolsetName.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("incomplete_tool_use")) 1 else 0 } +
            (caller.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIncompleteToolUseBlock &&
            name == other.name &&
            partialJson == other.partialJson &&
            toolUseId == other.toolUseId &&
            toolsetName == other.toolsetName &&
            type == other.type &&
            caller == other.caller &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(name, partialJson, toolUseId, toolsetName, type, caller, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaIncompleteToolUseBlock{name=$name, partialJson=$partialJson, toolUseId=$toolUseId, toolsetName=$toolsetName, type=$type, caller=$caller, additionalProperties=$additionalProperties}"
}

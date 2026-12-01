package com.anthropic.models.beta.bedrock.sessions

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

/**
 * A folder or file that the session's sandbox already holds. Nothing is mounted, and the path is
 * not checked to exist. The session's agent must have the `read` tool enabled.
 */
class BetaManagedAgentsSandboxPathResourceParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val path: JsonField<String>,
    private val type: JsonValue,
    private val description: JsonField<String>,
    private val instructions: JsonField<String>,
    private val isOutput: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("instructions")
        @ExcludeMissing
        instructions: JsonField<String> = JsonMissing.of(),
        @JsonProperty("is_output") @ExcludeMissing isOutput: JsonField<Boolean> = JsonMissing.of(),
    ) : this(path, type, description, instructions, isOutput, mutableMapOf())

    /**
     * Absolute path of the folder or file. Up to 1024 printable ASCII characters, with no ".."
     * segment and no template variable.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun path(): String = path.getRequired("path")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("sandbox_path")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * What the path holds. Given to the model as context. Up to 1024 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * How the agent should use the path. Given to the model as context. Up to 4096 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun instructions(): Optional<String> = instructions.getOptional("instructions")

    /**
     * Whether the agent writes finished work here. If true, the model is told to put finished work
     * there. Defaults to false, which null also selects.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isOutput(): Optional<Boolean> = isOutput.getOptional("is_output")

    /**
     * Returns the raw JSON value of [path].
     *
     * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [instructions].
     *
     * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("instructions")
    @ExcludeMissing
    fun _instructions(): JsonField<String> = instructions

    /**
     * Returns the raw JSON value of [isOutput].
     *
     * Unlike [isOutput], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_output") @ExcludeMissing fun _isOutput(): JsonField<Boolean> = isOutput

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
         * [BetaManagedAgentsSandboxPathResourceParams].
         *
         * The following fields are required:
         * ```java
         * .path()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaManagedAgentsSandboxPathResourceParams] with the
         * required [path] set to the given value.
         */
        @JvmStatic fun of(path: String) = builder().path(path).build()
    }

    /** A builder for [BetaManagedAgentsSandboxPathResourceParams]. */
    class Builder internal constructor() {

        private var path: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("sandbox_path")
        private var description: JsonField<String> = JsonMissing.of()
        private var instructions: JsonField<String> = JsonMissing.of()
        private var isOutput: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsSandboxPathResourceParams: BetaManagedAgentsSandboxPathResourceParams
        ) = apply {
            path = betaManagedAgentsSandboxPathResourceParams.path
            type = betaManagedAgentsSandboxPathResourceParams.type
            description = betaManagedAgentsSandboxPathResourceParams.description
            instructions = betaManagedAgentsSandboxPathResourceParams.instructions
            isOutput = betaManagedAgentsSandboxPathResourceParams.isOutput
            additionalProperties =
                betaManagedAgentsSandboxPathResourceParams.additionalProperties.toMutableMap()
        }

        /**
         * Absolute path of the folder or file. Up to 1024 printable ASCII characters, with no ".."
         * segment and no template variable.
         */
        fun path(path: String) = path(JsonField.of(path))

        /**
         * Sets [Builder.path] to an arbitrary JSON value.
         *
         * You should usually call [Builder.path] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun path(path: JsonField<String>) = apply { this.path = path }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("sandbox_path")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** What the path holds. Given to the model as context. Up to 1024 characters. */
        fun description(description: String?) = description(JsonField.ofNullable(description))

        /** Alias for calling [Builder.description] with `description.orElse(null)`. */
        fun description(description: Optional<String>) = description(description.getOrNull())

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /**
         * How the agent should use the path. Given to the model as context. Up to 4096 characters.
         */
        fun instructions(instructions: String?) = instructions(JsonField.ofNullable(instructions))

        /** Alias for calling [Builder.instructions] with `instructions.orElse(null)`. */
        fun instructions(instructions: Optional<String>) = instructions(instructions.getOrNull())

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun instructions(instructions: JsonField<String>) = apply {
            this.instructions = instructions
        }

        /**
         * Whether the agent writes finished work here. If true, the model is told to put finished
         * work there. Defaults to false, which null also selects.
         */
        fun isOutput(isOutput: Boolean?) = isOutput(JsonField.ofNullable(isOutput))

        /**
         * Alias for [Builder.isOutput].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isOutput(isOutput: Boolean) = isOutput(isOutput as Boolean?)

        /** Alias for calling [Builder.isOutput] with `isOutput.orElse(null)`. */
        fun isOutput(isOutput: Optional<Boolean>) = isOutput(isOutput.getOrNull())

        /**
         * Sets [Builder.isOutput] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isOutput] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isOutput(isOutput: JsonField<Boolean>) = apply { this.isOutput = isOutput }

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
         * Returns an immutable instance of [BetaManagedAgentsSandboxPathResourceParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .path()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsSandboxPathResourceParams =
            BetaManagedAgentsSandboxPathResourceParams(
                checkRequired("path", path),
                type,
                description,
                instructions,
                isOutput,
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
    fun validate(): BetaManagedAgentsSandboxPathResourceParams = apply {
        if (validated) {
            return@apply
        }

        path()
        _type().let {
            if (it != JsonValue.from("sandbox_path")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        description()
        instructions()
        isOutput()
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
        (if (path.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("sandbox_path")) 1 else 0 } +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (instructions.asKnown().isPresent) 1 else 0) +
            (if (isOutput.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsSandboxPathResourceParams &&
            path == other.path &&
            type == other.type &&
            description == other.description &&
            instructions == other.instructions &&
            isOutput == other.isOutput &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(path, type, description, instructions, isOutput, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsSandboxPathResourceParams{path=$path, type=$type, description=$description, instructions=$instructions, isOutput=$isOutput, additionalProperties=$additionalProperties}"
}

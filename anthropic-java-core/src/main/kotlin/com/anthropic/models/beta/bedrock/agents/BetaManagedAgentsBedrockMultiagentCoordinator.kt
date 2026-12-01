package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentReference
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/** Resolved coordinator topology with a concrete agent roster. */
class BetaManagedAgentsBedrockMultiagentCoordinator
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val agents: JsonField<List<BetaManagedAgentsBedrockMultiagentRosterEntry>>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("agents")
        @ExcludeMissing
        agents: JsonField<List<BetaManagedAgentsBedrockMultiagentRosterEntry>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(agents, type, mutableMapOf())

    /**
     * Agents the coordinator may spawn as session threads, each resolved to a specific version.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun agents(): List<BetaManagedAgentsBedrockMultiagentRosterEntry> = agents.getRequired("agents")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("coordinator")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [agents].
     *
     * Unlike [agents], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agents")
    @ExcludeMissing
    fun _agents(): JsonField<List<BetaManagedAgentsBedrockMultiagentRosterEntry>> = agents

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
         * [BetaManagedAgentsBedrockMultiagentCoordinator].
         *
         * The following fields are required:
         * ```java
         * .agents()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockMultiagentCoordinator] with the
         * required [agents] set to the given value.
         */
        @JvmStatic
        fun of(agents: List<BetaManagedAgentsBedrockMultiagentRosterEntry>) =
            builder().agents(agents).build()
    }

    /** A builder for [BetaManagedAgentsBedrockMultiagentCoordinator]. */
    class Builder internal constructor() {

        private var agents: JsonField<MutableList<BetaManagedAgentsBedrockMultiagentRosterEntry>>? =
            null
        private var type: JsonValue = JsonValue.from("coordinator")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockMultiagentCoordinator:
                BetaManagedAgentsBedrockMultiagentCoordinator
        ) = apply {
            agents =
                betaManagedAgentsBedrockMultiagentCoordinator.agents
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            type = betaManagedAgentsBedrockMultiagentCoordinator.type
            additionalProperties =
                betaManagedAgentsBedrockMultiagentCoordinator.additionalProperties.toMutableMap()
        }

        /**
         * Agents the coordinator may spawn as session threads, each resolved to a specific version.
         */
        fun agents(agents: List<BetaManagedAgentsBedrockMultiagentRosterEntry>) =
            agents(JsonField.of(agents))

        /**
         * Sets [Builder.agents] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agents] with a well-typed
         * `List<BetaManagedAgentsBedrockMultiagentRosterEntry>` value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agents(agents: JsonField<List<BetaManagedAgentsBedrockMultiagentRosterEntry>>) = apply {
            this.agents = agents.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockMultiagentRosterEntry] to [agents].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAgent(agent: BetaManagedAgentsBedrockMultiagentRosterEntry) = apply {
            agents =
                (agents ?: JsonField.of(mutableListOf())).also {
                    checkKnown("agents", it).add(agent)
                }
        }

        /**
         * Alias for calling [addAgent] with
         * `BetaManagedAgentsBedrockMultiagentRosterEntry.ofAgent(agent)`.
         */
        fun addAgent(agent: BetaManagedAgentsAgentReference) =
            addAgent(BetaManagedAgentsBedrockMultiagentRosterEntry.ofAgent(agent))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("coordinator")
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockMultiagentCoordinator].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .agents()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockMultiagentCoordinator =
            BetaManagedAgentsBedrockMultiagentCoordinator(
                checkRequired("agents", agents).map { it.toImmutable() },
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
    fun validate(): BetaManagedAgentsBedrockMultiagentCoordinator = apply {
        if (validated) {
            return@apply
        }

        agents().forEach { it.validate() }
        _type().let {
            if (it != JsonValue.from("coordinator")) {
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
        (agents.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            type.let { if (it == JsonValue.from("coordinator")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockMultiagentCoordinator &&
            agents == other.agents &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(agents, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockMultiagentCoordinator{agents=$agents, type=$type, additionalProperties=$additionalProperties}"
}

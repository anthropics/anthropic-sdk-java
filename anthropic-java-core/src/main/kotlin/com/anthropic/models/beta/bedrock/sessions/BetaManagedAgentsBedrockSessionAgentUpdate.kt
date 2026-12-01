package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomToolParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolsetParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentToolParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsMemoryToolset20261030Params
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Mid-session agent configuration update. Only `tools` and `mcp_servers` are updatable. Full
 * replacement: the provided array becomes the new value. To preserve existing entries, GET the
 * session, modify the array, and POST it back.
 */
class BetaManagedAgentsBedrockSessionAgentUpdate
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServerParams>>,
    private val tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("mcp_servers")
        @ExcludeMissing
        mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServerParams>> = JsonMissing.of(),
        @JsonProperty("tools")
        @ExcludeMissing
        tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>> = JsonMissing.of(),
    ) : this(mcpServers, tools, mutableMapOf())

    /**
     * Replacement MCP server list. Full replacement: the provided array becomes the new value. Send
     * an empty array or null to clear; omit to preserve.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mcpServers(): Optional<List<BetaManagedAgentsGatewayMcpServerParams>> =
        mcpServers.getOptional("mcp_servers")

    /**
     * Replacement tool list. Full replacement: the provided array becomes the new value. Send an
     * empty array or null to clear; omit to preserve. `web_fetch` and `web_search` are not
     * supported on Amazon Bedrock: a `configs` entry that names either fails with a 400 error.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tools(): Optional<List<BetaManagedAgentsBedrockAgentToolParams>> =
        tools.getOptional("tools")

    /**
     * Returns the raw JSON value of [mcpServers].
     *
     * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mcp_servers")
    @ExcludeMissing
    fun _mcpServers(): JsonField<List<BetaManagedAgentsGatewayMcpServerParams>> = mcpServers

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tools")
    @ExcludeMissing
    fun _tools(): JsonField<List<BetaManagedAgentsBedrockAgentToolParams>> = tools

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
         * [BetaManagedAgentsBedrockSessionAgentUpdate].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockSessionAgentUpdate]. */
    class Builder internal constructor() {

        private var mcpServers: JsonField<MutableList<BetaManagedAgentsGatewayMcpServerParams>>? =
            null
        private var tools: JsonField<MutableList<BetaManagedAgentsBedrockAgentToolParams>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockSessionAgentUpdate: BetaManagedAgentsBedrockSessionAgentUpdate
        ) = apply {
            mcpServers =
                betaManagedAgentsBedrockSessionAgentUpdate.mcpServers
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            tools =
                betaManagedAgentsBedrockSessionAgentUpdate.tools
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            additionalProperties =
                betaManagedAgentsBedrockSessionAgentUpdate.additionalProperties.toMutableMap()
        }

        /**
         * Replacement MCP server list. Full replacement: the provided array becomes the new value.
         * Send an empty array or null to clear; omit to preserve.
         */
        fun mcpServers(mcpServers: List<BetaManagedAgentsGatewayMcpServerParams>?) =
            mcpServers(JsonField.ofNullable(mcpServers))

        /** Alias for calling [Builder.mcpServers] with `mcpServers.orElse(null)`. */
        fun mcpServers(mcpServers: Optional<List<BetaManagedAgentsGatewayMcpServerParams>>) =
            mcpServers(mcpServers.getOrNull())

        /**
         * Sets [Builder.mcpServers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpServers] with a well-typed
         * `List<BetaManagedAgentsGatewayMcpServerParams>` value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun mcpServers(mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServerParams>>) =
            apply {
                this.mcpServers = mcpServers.map { it.toMutableList() }
            }

        /**
         * Adds a single [BetaManagedAgentsGatewayMcpServerParams] to [mcpServers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMcpServer(mcpServer: BetaManagedAgentsGatewayMcpServerParams) = apply {
            mcpServers =
                (mcpServers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("mcpServers", it).add(mcpServer)
                }
        }

        /**
         * Alias for calling [addMcpServer] with
         * `BetaManagedAgentsGatewayMcpServerParams.ofAwsAgentcoreGateway(awsAgentcoreGateway)`.
         */
        fun addMcpServer(awsAgentcoreGateway: BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams) =
            addMcpServer(
                BetaManagedAgentsGatewayMcpServerParams.ofAwsAgentcoreGateway(awsAgentcoreGateway)
            )

        /**
         * Replacement tool list. Full replacement: the provided array becomes the new value. Send
         * an empty array or null to clear; omit to preserve. `web_fetch` and `web_search` are not
         * supported on Amazon Bedrock: a `configs` entry that names either fails with a 400 error.
         */
        fun tools(tools: List<BetaManagedAgentsBedrockAgentToolParams>?) =
            tools(JsonField.ofNullable(tools))

        /** Alias for calling [Builder.tools] with `tools.orElse(null)`. */
        fun tools(tools: Optional<List<BetaManagedAgentsBedrockAgentToolParams>>) =
            tools(tools.getOrNull())

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed
         * `List<BetaManagedAgentsBedrockAgentToolParams>` value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun tools(tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>>) = apply {
            this.tools = tools.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockAgentToolParams] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: BetaManagedAgentsBedrockAgentToolParams) = apply {
            tools =
                (tools ?: JsonField.of(mutableListOf())).also { checkKnown("tools", it).add(tool) }
        }

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(agentToolset20260401)`.
         */
        fun addTool(agentToolset20260401: BetaManagedAgentsAgentToolset20260401Params) =
            addTool(
                BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(agentToolset20260401)
            )

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentToolParams.ofMcpToolset(mcpToolset)`.
         */
        fun addTool(mcpToolset: BetaManagedAgentsMcpToolsetParams) =
            addTool(BetaManagedAgentsBedrockAgentToolParams.ofMcpToolset(mcpToolset))

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * BetaManagedAgentsMcpToolsetParams.builder()
         *     .mcpServerName(mcpServerName)
         *     .build()
         * ```
         */
        fun addMcpToolsetTool(mcpServerName: String) =
            addTool(
                BetaManagedAgentsMcpToolsetParams.builder().mcpServerName(mcpServerName).build()
            )

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentToolParams.ofCustom(custom)`.
         */
        fun addTool(custom: BetaManagedAgentsCustomToolParams) =
            addTool(BetaManagedAgentsBedrockAgentToolParams.ofCustom(custom))

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentToolParams.ofMemoryToolset20261030(memoryToolset20261030)`.
         */
        fun addTool(memoryToolset20261030: BetaManagedAgentsMemoryToolset20261030Params) =
            addTool(
                BetaManagedAgentsBedrockAgentToolParams.ofMemoryToolset20261030(
                    memoryToolset20261030
                )
            )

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
         * Returns an immutable instance of [BetaManagedAgentsBedrockSessionAgentUpdate].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BetaManagedAgentsBedrockSessionAgentUpdate =
            BetaManagedAgentsBedrockSessionAgentUpdate(
                (mcpServers ?: JsonMissing.of()).map { it.toImmutable() },
                (tools ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): BetaManagedAgentsBedrockSessionAgentUpdate = apply {
        if (validated) {
            return@apply
        }

        mcpServers().ifPresent { it.forEach { it.validate() } }
        tools().ifPresent { it.forEach { it.validate() } }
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
        (mcpServers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockSessionAgentUpdate &&
            mcpServers == other.mcpServers &&
            tools == other.tools &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(mcpServers, tools, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockSessionAgentUpdate{mcpServers=$mcpServers, tools=$tools, additionalProperties=$additionalProperties}"
}

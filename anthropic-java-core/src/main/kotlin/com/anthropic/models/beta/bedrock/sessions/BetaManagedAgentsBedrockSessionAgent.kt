package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomTool
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolset
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServer
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentTool
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsGatewayMcpServer
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsMemoryToolset20261030
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsS3MountSkill
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsSandboxPathSkill
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsSandboxSkill
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Resolved `agent` definition for a `session` on Amazon Bedrock. Snapshot of the `agent` at
 * `session` creation time.
 */
class BetaManagedAgentsBedrockSessionAgent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val description: JsonField<String>,
    private val mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServer>>,
    private val model: JsonField<BetaManagedAgentsModelConfig>,
    private val multiagent: JsonField<BetaManagedAgentsBedrockSessionMultiagent>,
    private val name: JsonField<String>,
    private val skills: JsonField<List<BetaManagedAgentsSandboxSkill>>,
    private val system: JsonField<String>,
    private val tools: JsonField<List<BetaManagedAgentsBedrockAgentTool>>,
    private val type: JsonValue,
    private val version: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("mcp_servers")
        @ExcludeMissing
        mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServer>> = JsonMissing.of(),
        @JsonProperty("model")
        @ExcludeMissing
        model: JsonField<BetaManagedAgentsModelConfig> = JsonMissing.of(),
        @JsonProperty("multiagent")
        @ExcludeMissing
        multiagent: JsonField<BetaManagedAgentsBedrockSessionMultiagent> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skills")
        @ExcludeMissing
        skills: JsonField<List<BetaManagedAgentsSandboxSkill>> = JsonMissing.of(),
        @JsonProperty("system") @ExcludeMissing system: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tools")
        @ExcludeMissing
        tools: JsonField<List<BetaManagedAgentsBedrockAgentTool>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("version") @ExcludeMissing version: JsonField<Int> = JsonMissing.of(),
    ) : this(
        id,
        description,
        mcpServers,
        model,
        multiagent,
        name,
        skills,
        system,
        tools,
        type,
        version,
        mutableMapOf(),
    )

    /**
     * Unique identifier of the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Description of what the agent does. Null if unset.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * MCP servers the agent connects to.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mcpServers(): List<BetaManagedAgentsGatewayMcpServer> =
        mcpServers.getRequired("mcp_servers")

    /**
     * Model the agent uses.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun model(): BetaManagedAgentsModelConfig = model.getRequired("model")

    /**
     * Resolved multiagent orchestration configuration. Null when the agent is single-threaded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun multiagent(): Optional<BetaManagedAgentsBedrockSessionMultiagent> =
        multiagent.getOptional("multiagent")

    /**
     * Human-readable name of the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Folders of skills available to the agent, with `{session_id}` filled in.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun skills(): List<BetaManagedAgentsSandboxSkill> = skills.getRequired("skills")

    /**
     * System prompt. Null if unset.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun system(): Optional<String> = system.getOptional("system")

    /**
     * Tool configurations available to the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun tools(): List<BetaManagedAgentsBedrockAgentTool> = tools.getRequired("tools")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("agent")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Version of the agent the session was created from.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun version(): Int = version.getRequired("version")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [mcpServers].
     *
     * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mcp_servers")
    @ExcludeMissing
    fun _mcpServers(): JsonField<List<BetaManagedAgentsGatewayMcpServer>> = mcpServers

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model")
    @ExcludeMissing
    fun _model(): JsonField<BetaManagedAgentsModelConfig> = model

    /**
     * Returns the raw JSON value of [multiagent].
     *
     * Unlike [multiagent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("multiagent")
    @ExcludeMissing
    fun _multiagent(): JsonField<BetaManagedAgentsBedrockSessionMultiagent> = multiagent

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [skills].
     *
     * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skills")
    @ExcludeMissing
    fun _skills(): JsonField<List<BetaManagedAgentsSandboxSkill>> = skills

    /**
     * Returns the raw JSON value of [system].
     *
     * Unlike [system], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("system") @ExcludeMissing fun _system(): JsonField<String> = system

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tools")
    @ExcludeMissing
    fun _tools(): JsonField<List<BetaManagedAgentsBedrockAgentTool>> = tools

    /**
     * Returns the raw JSON value of [version].
     *
     * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("version") @ExcludeMissing fun _version(): JsonField<Int> = version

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
         * [BetaManagedAgentsBedrockSessionAgent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .description()
         * .mcpServers()
         * .model()
         * .multiagent()
         * .name()
         * .skills()
         * .system()
         * .tools()
         * .version()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockSessionAgent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var description: JsonField<String>? = null
        private var mcpServers: JsonField<MutableList<BetaManagedAgentsGatewayMcpServer>>? = null
        private var model: JsonField<BetaManagedAgentsModelConfig>? = null
        private var multiagent: JsonField<BetaManagedAgentsBedrockSessionMultiagent>? = null
        private var name: JsonField<String>? = null
        private var skills: JsonField<MutableList<BetaManagedAgentsSandboxSkill>>? = null
        private var system: JsonField<String>? = null
        private var tools: JsonField<MutableList<BetaManagedAgentsBedrockAgentTool>>? = null
        private var type: JsonValue = JsonValue.from("agent")
        private var version: JsonField<Int>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockSessionAgent: BetaManagedAgentsBedrockSessionAgent
        ) = apply {
            id = betaManagedAgentsBedrockSessionAgent.id
            description = betaManagedAgentsBedrockSessionAgent.description
            mcpServers =
                betaManagedAgentsBedrockSessionAgent.mcpServers
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            model = betaManagedAgentsBedrockSessionAgent.model
            multiagent = betaManagedAgentsBedrockSessionAgent.multiagent
            name = betaManagedAgentsBedrockSessionAgent.name
            skills =
                betaManagedAgentsBedrockSessionAgent.skills
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            system = betaManagedAgentsBedrockSessionAgent.system
            tools =
                betaManagedAgentsBedrockSessionAgent.tools
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            type = betaManagedAgentsBedrockSessionAgent.type
            version = betaManagedAgentsBedrockSessionAgent.version
            additionalProperties =
                betaManagedAgentsBedrockSessionAgent.additionalProperties.toMutableMap()
        }

        /** Unique identifier of the agent. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Description of what the agent does. Null if unset. */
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

        /** MCP servers the agent connects to. */
        fun mcpServers(mcpServers: List<BetaManagedAgentsGatewayMcpServer>) =
            mcpServers(JsonField.of(mcpServers))

        /**
         * Sets [Builder.mcpServers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpServers] with a well-typed
         * `List<BetaManagedAgentsGatewayMcpServer>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun mcpServers(mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServer>>) = apply {
            this.mcpServers = mcpServers.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsGatewayMcpServer] to [mcpServers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMcpServer(mcpServer: BetaManagedAgentsGatewayMcpServer) = apply {
            mcpServers =
                (mcpServers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("mcpServers", it).add(mcpServer)
                }
        }

        /**
         * Alias for calling [addMcpServer] with
         * `BetaManagedAgentsGatewayMcpServer.ofAwsAgentcoreGateway(awsAgentcoreGateway)`.
         */
        fun addMcpServer(awsAgentcoreGateway: BetaManagedAgentsAwsAgentCoreGatewayMcpServer) =
            addMcpServer(
                BetaManagedAgentsGatewayMcpServer.ofAwsAgentcoreGateway(awsAgentcoreGateway)
            )

        /** Model the agent uses. */
        fun model(model: BetaManagedAgentsModelConfig) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [BetaManagedAgentsModelConfig]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun model(model: JsonField<BetaManagedAgentsModelConfig>) = apply { this.model = model }

        /**
         * Resolved multiagent orchestration configuration. Null when the agent is single-threaded.
         */
        fun multiagent(multiagent: BetaManagedAgentsBedrockSessionMultiagent?) =
            multiagent(JsonField.ofNullable(multiagent))

        /** Alias for calling [Builder.multiagent] with `multiagent.orElse(null)`. */
        fun multiagent(multiagent: Optional<BetaManagedAgentsBedrockSessionMultiagent>) =
            multiagent(multiagent.getOrNull())

        /**
         * Sets [Builder.multiagent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.multiagent] with a well-typed
         * [BetaManagedAgentsBedrockSessionMultiagent] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun multiagent(multiagent: JsonField<BetaManagedAgentsBedrockSessionMultiagent>) = apply {
            this.multiagent = multiagent
        }

        /**
         * Alias for calling [multiagent] with
         * `BetaManagedAgentsBedrockSessionMultiagent.ofCoordinator(coordinator)`.
         */
        fun multiagent(coordinator: BetaManagedAgentsBedrockSessionMultiagentCoordinator) =
            multiagent(BetaManagedAgentsBedrockSessionMultiagent.ofCoordinator(coordinator))

        /**
         * Alias for calling [multiagent] with the following:
         * ```java
         * BetaManagedAgentsBedrockSessionMultiagentCoordinator.builder()
         *     .agents(agents)
         *     .build()
         * ```
         */
        fun coordinatorMultiagent(agents: List<BetaManagedAgentsBedrockSessionRosterEntry>) =
            multiagent(
                BetaManagedAgentsBedrockSessionMultiagentCoordinator.builder()
                    .agents(agents)
                    .build()
            )

        /** Human-readable name of the agent. */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** Folders of skills available to the agent, with `{session_id}` filled in. */
        fun skills(skills: List<BetaManagedAgentsSandboxSkill>) = skills(JsonField.of(skills))

        /**
         * Sets [Builder.skills] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skills] with a well-typed
         * `List<BetaManagedAgentsSandboxSkill>` value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun skills(skills: JsonField<List<BetaManagedAgentsSandboxSkill>>) = apply {
            this.skills = skills.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsSandboxSkill] to [skills].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSkill(skill: BetaManagedAgentsSandboxSkill) = apply {
            skills =
                (skills ?: JsonField.of(mutableListOf())).also {
                    checkKnown("skills", it).add(skill)
                }
        }

        /**
         * Alias for calling [addSkill] with
         * `BetaManagedAgentsSandboxSkill.ofSandboxPath(sandboxPath)`.
         */
        fun addSkill(sandboxPath: BetaManagedAgentsSandboxPathSkill) =
            addSkill(BetaManagedAgentsSandboxSkill.ofSandboxPath(sandboxPath))

        /**
         * Alias for calling [addSkill] with the following:
         * ```java
         * BetaManagedAgentsSandboxPathSkill.builder()
         *     .path(path)
         *     .build()
         * ```
         */
        fun addSandboxPathSkill(path: String) =
            addSkill(BetaManagedAgentsSandboxPathSkill.builder().path(path).build())

        /** Alias for calling [addSkill] with `BetaManagedAgentsSandboxSkill.ofS3Mount(s3Mount)`. */
        fun addSkill(s3Mount: BetaManagedAgentsS3MountSkill) =
            addSkill(BetaManagedAgentsSandboxSkill.ofS3Mount(s3Mount))

        /** System prompt. Null if unset. */
        fun system(system: String?) = system(JsonField.ofNullable(system))

        /** Alias for calling [Builder.system] with `system.orElse(null)`. */
        fun system(system: Optional<String>) = system(system.getOrNull())

        /**
         * Sets [Builder.system] to an arbitrary JSON value.
         *
         * You should usually call [Builder.system] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun system(system: JsonField<String>) = apply { this.system = system }

        /** Tool configurations available to the agent. */
        fun tools(tools: List<BetaManagedAgentsBedrockAgentTool>) = tools(JsonField.of(tools))

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed
         * `List<BetaManagedAgentsBedrockAgentTool>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun tools(tools: JsonField<List<BetaManagedAgentsBedrockAgentTool>>) = apply {
            this.tools = tools.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockAgentTool] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: BetaManagedAgentsBedrockAgentTool) = apply {
            tools =
                (tools ?: JsonField.of(mutableListOf())).also { checkKnown("tools", it).add(tool) }
        }

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentTool.ofAgentToolset20260401(agentToolset20260401)`.
         */
        fun addTool(agentToolset20260401: BetaManagedAgentsAgentToolset20260401) =
            addTool(BetaManagedAgentsBedrockAgentTool.ofAgentToolset20260401(agentToolset20260401))

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentTool.ofMcpToolset(mcpToolset)`.
         */
        fun addTool(mcpToolset: BetaManagedAgentsMcpToolset) =
            addTool(BetaManagedAgentsBedrockAgentTool.ofMcpToolset(mcpToolset))

        /**
         * Alias for calling [addTool] with `BetaManagedAgentsBedrockAgentTool.ofCustom(custom)`.
         */
        fun addTool(custom: BetaManagedAgentsCustomTool) =
            addTool(BetaManagedAgentsBedrockAgentTool.ofCustom(custom))

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentTool.ofMemoryToolset20261030(memoryToolset20261030)`.
         */
        fun addTool(memoryToolset20261030: BetaManagedAgentsMemoryToolset20261030) =
            addTool(
                BetaManagedAgentsBedrockAgentTool.ofMemoryToolset20261030(memoryToolset20261030)
            )

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("agent")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Version of the agent the session was created from. */
        fun version(version: Int) = version(JsonField.of(version))

        /**
         * Sets [Builder.version] to an arbitrary JSON value.
         *
         * You should usually call [Builder.version] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun version(version: JsonField<Int>) = apply { this.version = version }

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
         * Returns an immutable instance of [BetaManagedAgentsBedrockSessionAgent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .description()
         * .mcpServers()
         * .model()
         * .multiagent()
         * .name()
         * .skills()
         * .system()
         * .tools()
         * .version()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockSessionAgent =
            BetaManagedAgentsBedrockSessionAgent(
                checkRequired("id", id),
                checkRequired("description", description),
                checkRequired("mcpServers", mcpServers).map { it.toImmutable() },
                checkRequired("model", model),
                checkRequired("multiagent", multiagent),
                checkRequired("name", name),
                checkRequired("skills", skills).map { it.toImmutable() },
                checkRequired("system", system),
                checkRequired("tools", tools).map { it.toImmutable() },
                type,
                checkRequired("version", version),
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
    fun validate(): BetaManagedAgentsBedrockSessionAgent = apply {
        if (validated) {
            return@apply
        }

        id()
        description()
        mcpServers().forEach { it.validate() }
        model().validate()
        multiagent().ifPresent { it.validate() }
        name()
        skills().forEach { it.validate() }
        system()
        tools().forEach { it.validate() }
        _type().let {
            if (it != JsonValue.from("agent")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        version()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (mcpServers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (model.asKnown().getOrNull()?.validity() ?: 0) +
            (multiagent.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (skills.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (system.asKnown().isPresent) 1 else 0) +
            (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            type.let { if (it == JsonValue.from("agent")) 1 else 0 } +
            (if (version.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockSessionAgent &&
            id == other.id &&
            description == other.description &&
            mcpServers == other.mcpServers &&
            model == other.model &&
            multiagent == other.multiagent &&
            name == other.name &&
            skills == other.skills &&
            system == other.system &&
            tools == other.tools &&
            type == other.type &&
            version == other.version &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            description,
            mcpServers,
            model,
            multiagent,
            name,
            skills,
            system,
            tools,
            type,
            version,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockSessionAgent{id=$id, description=$description, mcpServers=$mcpServers, model=$model, multiagent=$multiagent, name=$name, skills=$skills, system=$system, tools=$tools, type=$type, version=$version, additionalProperties=$additionalProperties}"
}

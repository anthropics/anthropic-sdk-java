package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.allMaxBy
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomToolParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolsetParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentToolParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockModelConfigParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsMemoryToolset20261030Params
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsS3MountSkillParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsSandboxPathSkillParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsSandboxSkillParams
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

/**
 * Reference to an `agent` plus optional configuration overrides. Each provided field replaces the
 * agent's value for this session; the agent resource is unchanged.
 */
class BetaManagedAgentsBedrockAgentWithOverridesParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val type: JsonValue,
    private val mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServerParams>>,
    private val model: JsonField<Model>,
    private val skills: JsonField<List<BetaManagedAgentsSandboxSkillParams>>,
    private val system: JsonField<String>,
    private val tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>>,
    private val version: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("mcp_servers")
        @ExcludeMissing
        mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServerParams>> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
        @JsonProperty("skills")
        @ExcludeMissing
        skills: JsonField<List<BetaManagedAgentsSandboxSkillParams>> = JsonMissing.of(),
        @JsonProperty("system") @ExcludeMissing system: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tools")
        @ExcludeMissing
        tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>> = JsonMissing.of(),
        @JsonProperty("version") @ExcludeMissing version: JsonField<Int> = JsonMissing.of(),
    ) : this(id, type, mcpServers, model, skills, system, tools, version, mutableMapOf())

    /**
     * The `agent` ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("agent_with_overrides")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Replacement MCP server list. Full replacement: the provided array becomes the MCP servers.
     * Send an empty array or null to clear; omit to preserve the agent's servers. Maximum 20.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mcpServers(): Optional<List<BetaManagedAgentsGatewayMcpServerParams>> =
        mcpServers.getOptional("mcp_servers")

    /**
     * Replacement model. Amazon Bedrock takes an inference profile ID, such as
     * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or `global.`,
     * decides where the model runs. Amazon Bedrock refuses these with a 400 error: a Claude model
     * name (`claude-sonnet-5-5`), an ID with no geography prefix (`anthropic.claude-sonnet-5-5`)
     * and an inference profile ARN. Send the inference profile ID as a string, or as `id` in an
     * object. Omit to use the agent's model.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun model(): Optional<Model> = model.getOptional("model")

    /**
     * Replacement list of skills folders. Full replacement: the provided array becomes the skills.
     * Send an empty array or null to clear; omit to preserve the agent's skills. Maximum 20.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun skills(): Optional<List<BetaManagedAgentsSandboxSkillParams>> = skills.getOptional("skills")

    /**
     * Replacement system prompt. Up to 100,000 characters. Set to null to clear the agent's system
     * prompt; omit to preserve it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun system(): Optional<String> = system.getOptional("system")

    /**
     * Replacement tool list. Full replacement: the provided array becomes the tool configuration.
     * Send an empty array or null to clear; omit to preserve the agent's tools. Maximum 128.
     * `web_fetch` and `web_search` are not supported on Amazon Bedrock: a `configs` entry that
     * names either fails with a 400 error.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tools(): Optional<List<BetaManagedAgentsBedrockAgentToolParams>> =
        tools.getOptional("tools")

    /**
     * The specific `agent` version to use. Omit, or send null, to use the latest version.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun version(): Optional<Int> = version.getOptional("version")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [mcpServers].
     *
     * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mcp_servers")
    @ExcludeMissing
    fun _mcpServers(): JsonField<List<BetaManagedAgentsGatewayMcpServerParams>> = mcpServers

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

    /**
     * Returns the raw JSON value of [skills].
     *
     * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skills")
    @ExcludeMissing
    fun _skills(): JsonField<List<BetaManagedAgentsSandboxSkillParams>> = skills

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
    fun _tools(): JsonField<List<BetaManagedAgentsBedrockAgentToolParams>> = tools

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
         * [BetaManagedAgentsBedrockAgentWithOverridesParams].
         *
         * The following fields are required:
         * ```java
         * .id()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockAgentWithOverridesParams] with
         * the required [id] set to the given value.
         */
        @JvmStatic fun of(id: String) = builder().id(id).build()
    }

    /** A builder for [BetaManagedAgentsBedrockAgentWithOverridesParams]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("agent_with_overrides")
        private var mcpServers: JsonField<MutableList<BetaManagedAgentsGatewayMcpServerParams>>? =
            null
        private var model: JsonField<Model> = JsonMissing.of()
        private var skills: JsonField<MutableList<BetaManagedAgentsSandboxSkillParams>>? = null
        private var system: JsonField<String> = JsonMissing.of()
        private var tools: JsonField<MutableList<BetaManagedAgentsBedrockAgentToolParams>>? = null
        private var version: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockAgentWithOverridesParams:
                BetaManagedAgentsBedrockAgentWithOverridesParams
        ) = apply {
            id = betaManagedAgentsBedrockAgentWithOverridesParams.id
            type = betaManagedAgentsBedrockAgentWithOverridesParams.type
            mcpServers =
                betaManagedAgentsBedrockAgentWithOverridesParams.mcpServers
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            model = betaManagedAgentsBedrockAgentWithOverridesParams.model
            skills =
                betaManagedAgentsBedrockAgentWithOverridesParams.skills
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            system = betaManagedAgentsBedrockAgentWithOverridesParams.system
            tools =
                betaManagedAgentsBedrockAgentWithOverridesParams.tools
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            version = betaManagedAgentsBedrockAgentWithOverridesParams.version
            additionalProperties =
                betaManagedAgentsBedrockAgentWithOverridesParams.additionalProperties.toMutableMap()
        }

        /** The `agent` ID. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("agent_with_overrides")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * Replacement MCP server list. Full replacement: the provided array becomes the MCP
         * servers. Send an empty array or null to clear; omit to preserve the agent's servers.
         * Maximum 20.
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
         * Replacement model. Amazon Bedrock takes an inference profile ID, such as
         * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or
         * `global.`, decides where the model runs. Amazon Bedrock refuses these with a 400 error: a
         * Claude model name (`claude-sonnet-5-5`), an ID with no geography prefix
         * (`anthropic.claude-sonnet-5-5`) and an inference profile ARN. Send the inference profile
         * ID as a string, or as `id` in an object. Omit to use the agent's model.
         */
        fun model(model: Model) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { this.model = model }

        /** Alias for calling [model] with `Model.ofString(string)`. */
        fun model(string: String) = model(Model.ofString(string))

        /**
         * Alias for calling [model] with
         * `Model.ofBetaManagedAgentsBedrockModelConfigParams(betaManagedAgentsBedrockModelConfigParams)`.
         */
        fun model(
            betaManagedAgentsBedrockModelConfigParams: BetaManagedAgentsBedrockModelConfigParams
        ) =
            model(
                Model.ofBetaManagedAgentsBedrockModelConfigParams(
                    betaManagedAgentsBedrockModelConfigParams
                )
            )

        /**
         * Replacement list of skills folders. Full replacement: the provided array becomes the
         * skills. Send an empty array or null to clear; omit to preserve the agent's skills.
         * Maximum 20.
         */
        fun skills(skills: List<BetaManagedAgentsSandboxSkillParams>?) =
            skills(JsonField.ofNullable(skills))

        /** Alias for calling [Builder.skills] with `skills.orElse(null)`. */
        fun skills(skills: Optional<List<BetaManagedAgentsSandboxSkillParams>>) =
            skills(skills.getOrNull())

        /**
         * Sets [Builder.skills] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skills] with a well-typed
         * `List<BetaManagedAgentsSandboxSkillParams>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun skills(skills: JsonField<List<BetaManagedAgentsSandboxSkillParams>>) = apply {
            this.skills = skills.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsSandboxSkillParams] to [skills].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSkill(skill: BetaManagedAgentsSandboxSkillParams) = apply {
            skills =
                (skills ?: JsonField.of(mutableListOf())).also {
                    checkKnown("skills", it).add(skill)
                }
        }

        /**
         * Alias for calling [addSkill] with
         * `BetaManagedAgentsSandboxSkillParams.ofSandboxPath(sandboxPath)`.
         */
        fun addSkill(sandboxPath: BetaManagedAgentsSandboxPathSkillParams) =
            addSkill(BetaManagedAgentsSandboxSkillParams.ofSandboxPath(sandboxPath))

        /**
         * Alias for calling [addSkill] with the following:
         * ```java
         * BetaManagedAgentsSandboxPathSkillParams.builder()
         *     .path(path)
         *     .build()
         * ```
         */
        fun addSandboxPathSkill(path: String) =
            addSkill(BetaManagedAgentsSandboxPathSkillParams.builder().path(path).build())

        /**
         * Alias for calling [addSkill] with
         * `BetaManagedAgentsSandboxSkillParams.ofS3Mount(s3Mount)`.
         */
        fun addSkill(s3Mount: BetaManagedAgentsS3MountSkillParams) =
            addSkill(BetaManagedAgentsSandboxSkillParams.ofS3Mount(s3Mount))

        /**
         * Replacement system prompt. Up to 100,000 characters. Set to null to clear the agent's
         * system prompt; omit to preserve it.
         */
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

        /**
         * Replacement tool list. Full replacement: the provided array becomes the tool
         * configuration. Send an empty array or null to clear; omit to preserve the agent's tools.
         * Maximum 128. `web_fetch` and `web_search` are not supported on Amazon Bedrock: a
         * `configs` entry that names either fails with a 400 error.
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

        /** The specific `agent` version to use. Omit, or send null, to use the latest version. */
        fun version(version: Int?) = version(JsonField.ofNullable(version))

        /**
         * Alias for [Builder.version].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun version(version: Int) = version(version as Int?)

        /** Alias for calling [Builder.version] with `version.orElse(null)`. */
        fun version(version: Optional<Int>) = version(version.getOrNull())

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
         * Returns an immutable instance of [BetaManagedAgentsBedrockAgentWithOverridesParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockAgentWithOverridesParams =
            BetaManagedAgentsBedrockAgentWithOverridesParams(
                checkRequired("id", id),
                type,
                (mcpServers ?: JsonMissing.of()).map { it.toImmutable() },
                model,
                (skills ?: JsonMissing.of()).map { it.toImmutable() },
                system,
                (tools ?: JsonMissing.of()).map { it.toImmutable() },
                version,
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
    fun validate(): BetaManagedAgentsBedrockAgentWithOverridesParams = apply {
        if (validated) {
            return@apply
        }

        id()
        _type().let {
            if (it != JsonValue.from("agent_with_overrides")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        mcpServers().ifPresent { it.forEach { it.validate() } }
        model().ifPresent { it.validate() }
        skills().ifPresent { it.forEach { it.validate() } }
        system()
        tools().ifPresent { it.forEach { it.validate() } }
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
            type.let { if (it == JsonValue.from("agent_with_overrides")) 1 else 0 } +
            (mcpServers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (model.asKnown().getOrNull()?.validity() ?: 0) +
            (skills.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (system.asKnown().isPresent) 1 else 0) +
            (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (version.asKnown().isPresent) 1 else 0)

    /**
     * Replacement model. Amazon Bedrock takes an inference profile ID, such as
     * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or `global.`,
     * decides where the model runs. Amazon Bedrock refuses these with a 400 error: a Claude model
     * name (`claude-sonnet-5-5`), an ID with no geography prefix (`anthropic.claude-sonnet-5-5`)
     * and an inference profile ARN. Send the inference profile ID as a string, or as `id` in an
     * object. Omit to use the agent's model.
     */
    @JsonDeserialize(using = Model.Deserializer::class)
    @JsonSerialize(using = Model.Serializer::class)
    class Model
    private constructor(
        private val string: String? = null,
        private val betaManagedAgentsBedrockModelConfigParams:
            BetaManagedAgentsBedrockModelConfigParams? =
            null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        /** An object that defines additional configuration control over model use */
        fun betaManagedAgentsBedrockModelConfigParams():
            Optional<BetaManagedAgentsBedrockModelConfigParams> =
            Optional.ofNullable(betaManagedAgentsBedrockModelConfigParams)

        fun isString(): Boolean = string != null

        fun isBetaManagedAgentsBedrockModelConfigParams(): Boolean =
            betaManagedAgentsBedrockModelConfigParams != null

        fun asString(): String = string.getOrThrow("string")

        /** An object that defines additional configuration control over model use */
        fun asBetaManagedAgentsBedrockModelConfigParams():
            BetaManagedAgentsBedrockModelConfigParams =
            betaManagedAgentsBedrockModelConfigParams.getOrThrow(
                "betaManagedAgentsBedrockModelConfigParams"
            )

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
         * Optional<String> result = model.accept(new Model.Visitor<Optional<String>>() {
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
                betaManagedAgentsBedrockModelConfigParams != null ->
                    visitor.visitBetaManagedAgentsBedrockModelConfigParams(
                        betaManagedAgentsBedrockModelConfigParams
                    )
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
        fun validate(): Model = apply {
            if (validated) {
                return@apply
            }

            when {
                string != null -> {}
                betaManagedAgentsBedrockModelConfigParams != null ->
                    betaManagedAgentsBedrockModelConfigParams.validate()
                else -> throw AnthropicInvalidDataException("Unknown Model: $_json")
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
                betaManagedAgentsBedrockModelConfigParams != null ->
                    betaManagedAgentsBedrockModelConfigParams.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Model &&
                string == other.string &&
                betaManagedAgentsBedrockModelConfigParams ==
                    other.betaManagedAgentsBedrockModelConfigParams
        }

        override fun hashCode(): Int =
            Objects.hash(string, betaManagedAgentsBedrockModelConfigParams)

        override fun toString(): String =
            when {
                string != null -> "Model{string=$string}"
                betaManagedAgentsBedrockModelConfigParams != null ->
                    "Model{betaManagedAgentsBedrockModelConfigParams=$betaManagedAgentsBedrockModelConfigParams}"
                _json != null -> "Model{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Model")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Model(string = string)

            /** An object that defines additional configuration control over model use */
            @JvmStatic
            fun ofBetaManagedAgentsBedrockModelConfigParams(
                betaManagedAgentsBedrockModelConfigParams: BetaManagedAgentsBedrockModelConfigParams
            ) =
                Model(
                    betaManagedAgentsBedrockModelConfigParams =
                        betaManagedAgentsBedrockModelConfigParams
                )

            /**
             * Returns an immutable instance of [Model] whose
             * [ofBetaManagedAgentsBedrockModelConfigParams] variant is built from the given
             * required [id].
             */
            @JvmStatic
            fun ofBetaManagedAgentsBedrockModelConfigParams(id: String) =
                ofBetaManagedAgentsBedrockModelConfigParams(
                    BetaManagedAgentsBedrockModelConfigParams.of(id)
                )
        }

        /** An interface that defines how to map each variant of [Model] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T

            /** An object that defines additional configuration control over model use */
            fun visitBetaManagedAgentsBedrockModelConfigParams(
                betaManagedAgentsBedrockModelConfigParams: BetaManagedAgentsBedrockModelConfigParams
            ): T

            /**
             * Maps an unknown variant of [Model] to a value of type [T].
             *
             * An instance of [Model] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Model: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Model>(Model::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Model {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<BetaManagedAgentsBedrockModelConfigParams>(),
                                )
                                ?.let {
                                    Model(
                                        betaManagedAgentsBedrockModelConfigParams = it,
                                        _json = json,
                                    )
                                },
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                Model(string = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Model(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Model>(Model::class) {

            override fun serialize(
                value: Model,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.betaManagedAgentsBedrockModelConfigParams != null ->
                        generator.writeObject(value.betaManagedAgentsBedrockModelConfigParams)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Model")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockAgentWithOverridesParams &&
            id == other.id &&
            type == other.type &&
            mcpServers == other.mcpServers &&
            model == other.model &&
            skills == other.skills &&
            system == other.system &&
            tools == other.tools &&
            version == other.version &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            type,
            mcpServers,
            model,
            skills,
            system,
            tools,
            version,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockAgentWithOverridesParams{id=$id, type=$type, mcpServers=$mcpServers, model=$model, skills=$skills, system=$system, tools=$tools, version=$version, additionalProperties=$additionalProperties}"
}

package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.allMaxBy
import com.anthropic.core.checkKnown
import com.anthropic.core.getOrThrow
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomToolParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolsetParams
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

/** Update Agent */
class BedrockAgentUpdateParams
private constructor(
    private val agentId: String?,
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Unique identifier of the agent to update. */
    fun agentId(): Optional<String> = Optional.ofNullable(agentId)

    /** This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Description. Omit to preserve; send null to clear.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * MCP servers. Full replacement. Omit to preserve; send empty array or `null` to clear. Names
     * must be unique. Maximum 20. Every server must be referenced by an `mcp_toolset` in the
     * agent's resulting `tools`; unreferenced servers are rejected.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mcpServers(): Optional<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>> =
        body.mcpServers()

    /**
     * Changes to the metadata. Set a key to a string to add or replace it, or to null to delete it.
     * Omit this field to keep the metadata as it is. Do not set the whole field to null. It does
     * not clear the metadata: the service either ignores the null or fails the request with a 400
     * error and saves nothing. To clear the metadata, set each key to null. The stored metadata is
     * limited to 16 keys (up to 64 characters each) with values up to 512 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = body.metadata()

    /**
     * Model identifier. Amazon Bedrock takes an inference profile ID, such as
     * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or `global.`,
     * decides where the model runs. Amazon Bedrock refuses these with a 400 error: a Claude model
     * name (`claude-sonnet-5-5`), an ID with no geography prefix (`anthropic.claude-sonnet-5-5`)
     * and an inference profile ARN. Send the inference profile ID as a string, or as `id` in an
     * object. Full replacement. Omit to preserve. Cannot be cleared.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun model(): Optional<Model> = body.model()

    /**
     * Multiagent orchestration configuration. Amazon Bedrock supports only the `coordinator` type:
     * a request with any other type fails with a 400 error. Full replacement. Omit to preserve;
     * send null to clear.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun multiagent(): Optional<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
        body.multiagent()

    /**
     * Human-readable name. Must be non-empty. Omit to preserve. Cannot be cleared.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * Folders of skills. Full replacement. Omit to preserve; send empty array or null to clear.
     * Maximum 20.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun skills(): Optional<List<BetaManagedAgentsSandboxSkillParams>> = body.skills()

    /**
     * System prompt. Omit to preserve; send null to clear.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun system(): Optional<String> = body.system()

    /**
     * Tool configurations available to the agent. Full replacement. Omit to preserve; send empty
     * array or null to clear. Maximum 128. `web_fetch` and `web_search` are not supported on Amazon
     * Bedrock: a `configs` entry that names either fails with a 400 error.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tools(): Optional<List<BetaManagedAgentsBedrockAgentToolParams>> = body.tools()

    /**
     * The agent's current version, used to prevent concurrent overwrites. Obtain this value from a
     * create or retrieve response. Must be at least 1 if specified. When supplied, the request
     * fails if it does not match the server's current version; omit, or send null, to apply the
     * update unconditionally.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun version(): Optional<Int> = body.version()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [mcpServers].
     *
     * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _mcpServers(): JsonField<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>> =
        body._mcpServers()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<Metadata> = body._metadata()

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _model(): JsonField<Model> = body._model()

    /**
     * Returns the raw JSON value of [multiagent].
     *
     * Unlike [multiagent], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _multiagent(): JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
        body._multiagent()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [skills].
     *
     * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _skills(): JsonField<List<BetaManagedAgentsSandboxSkillParams>> = body._skills()

    /**
     * Returns the raw JSON value of [system].
     *
     * Unlike [system], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _system(): JsonField<String> = body._system()

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tools(): JsonField<List<BetaManagedAgentsBedrockAgentToolParams>> = body._tools()

    /**
     * Returns the raw JSON value of [version].
     *
     * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _version(): JsonField<Int> = body._version()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): BedrockAgentUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [BedrockAgentUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BedrockAgentUpdateParams]. */
    class Builder internal constructor() {

        private var agentId: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(bedrockAgentUpdateParams: BedrockAgentUpdateParams) = apply {
            agentId = bedrockAgentUpdateParams.agentId
            betas = bedrockAgentUpdateParams.betas?.toMutableList()
            body = bedrockAgentUpdateParams.body.toBuilder()
            additionalHeaders = bedrockAgentUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = bedrockAgentUpdateParams.additionalQueryParams.toBuilder()
        }

        /** Unique identifier of the agent to update. */
        fun agentId(agentId: String?) = apply { this.agentId = agentId }

        /** Alias for calling [Builder.agentId] with `agentId.orElse(null)`. */
        fun agentId(agentId: Optional<String>) = agentId(agentId.getOrNull())

        /**
         * This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header.
         */
        fun betas(betas: List<AnthropicBeta>?) = apply { this.betas = betas?.toMutableList() }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<AnthropicBeta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [AnthropicBeta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: AnthropicBeta) = apply {
            betas = (betas ?: mutableListOf()).apply { add(beta) }
        }

        /**
         * Sets [addBeta] to an arbitrary [String].
         *
         * You should usually call [addBeta] with a well-typed [AnthropicBeta] constant instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun addBeta(value: String) = addBeta(AnthropicBeta.of(value))

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [description]
         * - [mcpServers]
         * - [metadata]
         * - [model]
         * - [multiagent]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Description. Omit to preserve; send null to clear. */
        fun description(description: String?) = apply { body.description(description) }

        /** Alias for calling [Builder.description] with `description.orElse(null)`. */
        fun description(description: Optional<String>) = description(description.getOrNull())

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        /**
         * MCP servers. Full replacement. Omit to preserve; send empty array or `null` to clear.
         * Names must be unique. Maximum 20. Every server must be referenced by an `mcp_toolset` in
         * the agent's resulting `tools`; unreferenced servers are rejected.
         */
        fun mcpServers(mcpServers: List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>?) =
            apply {
                body.mcpServers(mcpServers)
            }

        /** Alias for calling [Builder.mcpServers] with `mcpServers.orElse(null)`. */
        fun mcpServers(
            mcpServers: Optional<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>>
        ) = mcpServers(mcpServers.getOrNull())

        /**
         * Sets [Builder.mcpServers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpServers] with a well-typed
         * `List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>` value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun mcpServers(
            mcpServers: JsonField<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>>
        ) = apply { body.mcpServers(mcpServers) }

        /**
         * Adds a single [BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams] to [mcpServers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMcpServer(mcpServer: BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams) = apply {
            body.addMcpServer(mcpServer)
        }

        /**
         * Changes to the metadata. Set a key to a string to add or replace it, or to null to delete
         * it. Omit this field to keep the metadata as it is. Do not set the whole field to null. It
         * does not clear the metadata: the service either ignores the null or fails the request
         * with a 400 error and saves nothing. To clear the metadata, set each key to null. The
         * stored metadata is limited to 16 keys (up to 64 characters each) with values up to 512
         * characters.
         */
        fun metadata(metadata: Metadata?) = apply { body.metadata(metadata) }

        /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
        fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { body.metadata(metadata) }

        /**
         * Model identifier. Amazon Bedrock takes an inference profile ID, such as
         * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or
         * `global.`, decides where the model runs. Amazon Bedrock refuses these with a 400 error: a
         * Claude model name (`claude-sonnet-5-5`), an ID with no geography prefix
         * (`anthropic.claude-sonnet-5-5`) and an inference profile ARN. Send the inference profile
         * ID as a string, or as `id` in an object. Full replacement. Omit to preserve. Cannot be
         * cleared.
         */
        fun model(model: Model) = apply { body.model(model) }

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { body.model(model) }

        /** Alias for calling [model] with `Model.ofString(string)`. */
        fun model(string: String) = apply { body.model(string) }

        /**
         * Alias for calling [model] with
         * `Model.ofBetaManagedAgentsBedrockModelConfigParams(betaManagedAgentsBedrockModelConfigParams)`.
         */
        fun model(
            betaManagedAgentsBedrockModelConfigParams: BetaManagedAgentsBedrockModelConfigParams
        ) = apply { body.model(betaManagedAgentsBedrockModelConfigParams) }

        /**
         * Multiagent orchestration configuration. Amazon Bedrock supports only the `coordinator`
         * type: a request with any other type fails with a 400 error. Full replacement. Omit to
         * preserve; send null to clear.
         */
        fun multiagent(multiagent: BetaManagedAgentsBedrockMultiagentCoordinatorParams?) = apply {
            body.multiagent(multiagent)
        }

        /** Alias for calling [Builder.multiagent] with `multiagent.orElse(null)`. */
        fun multiagent(multiagent: Optional<BetaManagedAgentsBedrockMultiagentCoordinatorParams>) =
            multiagent(multiagent.getOrNull())

        /**
         * Sets [Builder.multiagent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.multiagent] with a well-typed
         * [BetaManagedAgentsBedrockMultiagentCoordinatorParams] value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun multiagent(multiagent: JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams>) =
            apply {
                body.multiagent(multiagent)
            }

        /**
         * Alias for calling [multiagent] with the following:
         * ```java
         * BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
         *     .agents(agents)
         *     .build()
         * ```
         */
        fun coordinatorMultiagent(
            agents: List<BetaManagedAgentsBedrockMultiagentRosterEntryParams>
        ) = apply { body.coordinatorMultiagent(agents) }

        /** Human-readable name. Must be non-empty. Omit to preserve. Cannot be cleared. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /**
         * Folders of skills. Full replacement. Omit to preserve; send empty array or null to clear.
         * Maximum 20.
         */
        fun skills(skills: List<BetaManagedAgentsSandboxSkillParams>?) = apply {
            body.skills(skills)
        }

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
            body.skills(skills)
        }

        /**
         * Adds a single [BetaManagedAgentsSandboxSkillParams] to [skills].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSkill(skill: BetaManagedAgentsSandboxSkillParams) = apply { body.addSkill(skill) }

        /**
         * Alias for calling [addSkill] with
         * `BetaManagedAgentsSandboxSkillParams.ofSandboxPath(sandboxPath)`.
         */
        fun addSkill(sandboxPath: BetaManagedAgentsSandboxPathSkillParams) = apply {
            body.addSkill(sandboxPath)
        }

        /**
         * Alias for calling [addSkill] with the following:
         * ```java
         * BetaManagedAgentsSandboxPathSkillParams.builder()
         *     .path(path)
         *     .build()
         * ```
         */
        fun addSandboxPathSkill(path: String) = apply { body.addSandboxPathSkill(path) }

        /**
         * Alias for calling [addSkill] with
         * `BetaManagedAgentsSandboxSkillParams.ofS3Mount(s3Mount)`.
         */
        fun addSkill(s3Mount: BetaManagedAgentsS3MountSkillParams) = apply {
            body.addSkill(s3Mount)
        }

        /** System prompt. Omit to preserve; send null to clear. */
        fun system(system: String?) = apply { body.system(system) }

        /** Alias for calling [Builder.system] with `system.orElse(null)`. */
        fun system(system: Optional<String>) = system(system.getOrNull())

        /**
         * Sets [Builder.system] to an arbitrary JSON value.
         *
         * You should usually call [Builder.system] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun system(system: JsonField<String>) = apply { body.system(system) }

        /**
         * Tool configurations available to the agent. Full replacement. Omit to preserve; send
         * empty array or null to clear. Maximum 128. `web_fetch` and `web_search` are not supported
         * on Amazon Bedrock: a `configs` entry that names either fails with a 400 error.
         */
        fun tools(tools: List<BetaManagedAgentsBedrockAgentToolParams>?) = apply {
            body.tools(tools)
        }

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
            body.tools(tools)
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockAgentToolParams] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: BetaManagedAgentsBedrockAgentToolParams) = apply { body.addTool(tool) }

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(agentToolset20260401)`.
         */
        fun addTool(agentToolset20260401: BetaManagedAgentsAgentToolset20260401Params) = apply {
            body.addTool(agentToolset20260401)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentToolParams.ofMcpToolset(mcpToolset)`.
         */
        fun addTool(mcpToolset: BetaManagedAgentsMcpToolsetParams) = apply {
            body.addTool(mcpToolset)
        }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * BetaManagedAgentsMcpToolsetParams.builder()
         *     .mcpServerName(mcpServerName)
         *     .build()
         * ```
         */
        fun addMcpToolsetTool(mcpServerName: String) = apply {
            body.addMcpToolsetTool(mcpServerName)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentToolParams.ofCustom(custom)`.
         */
        fun addTool(custom: BetaManagedAgentsCustomToolParams) = apply { body.addTool(custom) }

        /**
         * Alias for calling [addTool] with
         * `BetaManagedAgentsBedrockAgentToolParams.ofMemoryToolset20261030(memoryToolset20261030)`.
         */
        fun addTool(memoryToolset20261030: BetaManagedAgentsMemoryToolset20261030Params) = apply {
            body.addTool(memoryToolset20261030)
        }

        /**
         * The agent's current version, used to prevent concurrent overwrites. Obtain this value
         * from a create or retrieve response. Must be at least 1 if specified. When supplied, the
         * request fails if it does not match the server's current version; omit, or send null, to
         * apply the update unconditionally.
         */
        fun version(version: Int?) = apply { body.version(version) }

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
        fun version(version: JsonField<Int>) = apply { body.version(version) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [BedrockAgentUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BedrockAgentUpdateParams =
            BedrockAgentUpdateParams(
                agentId,
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> agentId ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("managed-agents-2026-04-01") - it) }
                                .joinToString(","),
                        )
                    }
                }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.agents.update",
            route = "/v1/agents/{agent_id}",
            attributes = mapOf("gen_ai.agent.id" to _pathParam(0)),
        )

    /**
     * Request parameters for updating an `agent` on Amazon Bedrock. Omit a field to preserve its
     * current value.
     */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val description: JsonField<String>,
        private val mcpServers:
            JsonField<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>>,
        private val metadata: JsonField<Metadata>,
        private val model: JsonField<Model>,
        private val multiagent: JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams>,
        private val name: JsonField<String>,
        private val skills: JsonField<List<BetaManagedAgentsSandboxSkillParams>>,
        private val system: JsonField<String>,
        private val tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>>,
        private val version: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mcp_servers")
            @ExcludeMissing
            mcpServers: JsonField<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>> =
                JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
            @JsonProperty("multiagent")
            @ExcludeMissing
            multiagent: JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
                JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("skills")
            @ExcludeMissing
            skills: JsonField<List<BetaManagedAgentsSandboxSkillParams>> = JsonMissing.of(),
            @JsonProperty("system") @ExcludeMissing system: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>> = JsonMissing.of(),
            @JsonProperty("version") @ExcludeMissing version: JsonField<Int> = JsonMissing.of(),
        ) : this(
            description,
            mcpServers,
            metadata,
            model,
            multiagent,
            name,
            skills,
            system,
            tools,
            version,
            mutableMapOf(),
        )

        /**
         * Description. Omit to preserve; send null to clear.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * MCP servers. Full replacement. Omit to preserve; send empty array or `null` to clear.
         * Names must be unique. Maximum 20. Every server must be referenced by an `mcp_toolset` in
         * the agent's resulting `tools`; unreferenced servers are rejected.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun mcpServers(): Optional<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>> =
            mcpServers.getOptional("mcp_servers")

        /**
         * Changes to the metadata. Set a key to a string to add or replace it, or to null to delete
         * it. Omit this field to keep the metadata as it is. Do not set the whole field to null. It
         * does not clear the metadata: the service either ignores the null or fails the request
         * with a 400 error and saves nothing. To clear the metadata, set each key to null. The
         * stored metadata is limited to 16 keys (up to 64 characters each) with values up to 512
         * characters.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * Model identifier. Amazon Bedrock takes an inference profile ID, such as
         * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or
         * `global.`, decides where the model runs. Amazon Bedrock refuses these with a 400 error: a
         * Claude model name (`claude-sonnet-5-5`), an ID with no geography prefix
         * (`anthropic.claude-sonnet-5-5`) and an inference profile ARN. Send the inference profile
         * ID as a string, or as `id` in an object. Full replacement. Omit to preserve. Cannot be
         * cleared.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun model(): Optional<Model> = model.getOptional("model")

        /**
         * Multiagent orchestration configuration. Amazon Bedrock supports only the `coordinator`
         * type: a request with any other type fails with a 400 error. Full replacement. Omit to
         * preserve; send null to clear.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun multiagent(): Optional<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
            multiagent.getOptional("multiagent")

        /**
         * Human-readable name. Must be non-empty. Omit to preserve. Cannot be cleared.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Folders of skills. Full replacement. Omit to preserve; send empty array or null to clear.
         * Maximum 20.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun skills(): Optional<List<BetaManagedAgentsSandboxSkillParams>> =
            skills.getOptional("skills")

        /**
         * System prompt. Omit to preserve; send null to clear.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun system(): Optional<String> = system.getOptional("system")

        /**
         * Tool configurations available to the agent. Full replacement. Omit to preserve; send
         * empty array or null to clear. Maximum 128. `web_fetch` and `web_search` are not supported
         * on Amazon Bedrock: a `configs` entry that names either fails with a 400 error.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tools(): Optional<List<BetaManagedAgentsBedrockAgentToolParams>> =
            tools.getOptional("tools")

        /**
         * The agent's current version, used to prevent concurrent overwrites. Obtain this value
         * from a create or retrieve response. Must be at least 1 if specified. When supplied, the
         * request fails if it does not match the server's current version; omit, or send null, to
         * apply the update unconditionally.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun version(): Optional<Int> = version.getOptional("version")

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [mcpServers].
         *
         * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mcp_servers")
        @ExcludeMissing
        fun _mcpServers(): JsonField<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>> =
            mcpServers

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

        /**
         * Returns the raw JSON value of [multiagent].
         *
         * Unlike [multiagent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("multiagent")
        @ExcludeMissing
        fun _multiagent(): JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
            multiagent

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var description: JsonField<String> = JsonMissing.of()
            private var mcpServers:
                JsonField<MutableList<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>>? =
                null
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var model: JsonField<Model> = JsonMissing.of()
            private var multiagent: JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
                JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var skills: JsonField<MutableList<BetaManagedAgentsSandboxSkillParams>>? = null
            private var system: JsonField<String> = JsonMissing.of()
            private var tools: JsonField<MutableList<BetaManagedAgentsBedrockAgentToolParams>>? =
                null
            private var version: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                description = body.description
                mcpServers =
                    body.mcpServers.map { it.toMutableList() }.takeUnless { it.isMissing() }
                metadata = body.metadata
                model = body.model
                multiagent = body.multiagent
                name = body.name
                skills = body.skills.map { it.toMutableList() }.takeUnless { it.isMissing() }
                system = body.system
                tools = body.tools.map { it.toMutableList() }.takeUnless { it.isMissing() }
                version = body.version
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Description. Omit to preserve; send null to clear. */
            fun description(description: String?) = description(JsonField.ofNullable(description))

            /** Alias for calling [Builder.description] with `description.orElse(null)`. */
            fun description(description: Optional<String>) = description(description.getOrNull())

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            /**
             * MCP servers. Full replacement. Omit to preserve; send empty array or `null` to clear.
             * Names must be unique. Maximum 20. Every server must be referenced by an `mcp_toolset`
             * in the agent's resulting `tools`; unreferenced servers are rejected.
             */
            fun mcpServers(mcpServers: List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>?) =
                mcpServers(JsonField.ofNullable(mcpServers))

            /** Alias for calling [Builder.mcpServers] with `mcpServers.orElse(null)`. */
            fun mcpServers(
                mcpServers: Optional<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>>
            ) = mcpServers(mcpServers.getOrNull())

            /**
             * Sets [Builder.mcpServers] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mcpServers] with a well-typed
             * `List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>` value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun mcpServers(
                mcpServers: JsonField<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>>
            ) = apply { this.mcpServers = mcpServers.map { it.toMutableList() } }

            /**
             * Adds a single [BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams] to [mcpServers].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addMcpServer(mcpServer: BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams) =
                apply {
                    mcpServers =
                        (mcpServers ?: JsonField.of(mutableListOf())).also {
                            checkKnown("mcpServers", it).add(mcpServer)
                        }
                }

            /**
             * Changes to the metadata. Set a key to a string to add or replace it, or to null to
             * delete it. Omit this field to keep the metadata as it is. Do not set the whole field
             * to null. It does not clear the metadata: the service either ignores the null or fails
             * the request with a 400 error and saves nothing. To clear the metadata, set each key
             * to null. The stored metadata is limited to 16 keys (up to 64 characters each) with
             * values up to 512 characters.
             */
            fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

            /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
            fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /**
             * Model identifier. Amazon Bedrock takes an inference profile ID, such as
             * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or
             * `global.`, decides where the model runs. Amazon Bedrock refuses these with a 400
             * error: a Claude model name (`claude-sonnet-5-5`), an ID with no geography prefix
             * (`anthropic.claude-sonnet-5-5`) and an inference profile ARN. Send the inference
             * profile ID as a string, or as `id` in an object. Full replacement. Omit to preserve.
             * Cannot be cleared.
             */
            fun model(model: Model) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [Model] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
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
             * Multiagent orchestration configuration. Amazon Bedrock supports only the
             * `coordinator` type: a request with any other type fails with a 400 error. Full
             * replacement. Omit to preserve; send null to clear.
             */
            fun multiagent(multiagent: BetaManagedAgentsBedrockMultiagentCoordinatorParams?) =
                multiagent(JsonField.ofNullable(multiagent))

            /** Alias for calling [Builder.multiagent] with `multiagent.orElse(null)`. */
            fun multiagent(
                multiagent: Optional<BetaManagedAgentsBedrockMultiagentCoordinatorParams>
            ) = multiagent(multiagent.getOrNull())

            /**
             * Sets [Builder.multiagent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.multiagent] with a well-typed
             * [BetaManagedAgentsBedrockMultiagentCoordinatorParams] value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun multiagent(
                multiagent: JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams>
            ) = apply { this.multiagent = multiagent }

            /**
             * Alias for calling [multiagent] with the following:
             * ```java
             * BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
             *     .agents(agents)
             *     .build()
             * ```
             */
            fun coordinatorMultiagent(
                agents: List<BetaManagedAgentsBedrockMultiagentRosterEntryParams>
            ) =
                multiagent(
                    BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                        .agents(agents)
                        .build()
                )

            /** Human-readable name. Must be non-empty. Omit to preserve. Cannot be cleared. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /**
             * Folders of skills. Full replacement. Omit to preserve; send empty array or null to
             * clear. Maximum 20.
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
             * `List<BetaManagedAgentsSandboxSkillParams>` value instead. This method is primarily
             * for setting the field to an undocumented or not yet supported value.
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

            /** System prompt. Omit to preserve; send null to clear. */
            fun system(system: String?) = system(JsonField.ofNullable(system))

            /** Alias for calling [Builder.system] with `system.orElse(null)`. */
            fun system(system: Optional<String>) = system(system.getOrNull())

            /**
             * Sets [Builder.system] to an arbitrary JSON value.
             *
             * You should usually call [Builder.system] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun system(system: JsonField<String>) = apply { this.system = system }

            /**
             * Tool configurations available to the agent. Full replacement. Omit to preserve; send
             * empty array or null to clear. Maximum 128. `web_fetch` and `web_search` are not
             * supported on Amazon Bedrock: a `configs` entry that names either fails with a 400
             * error.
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
             * `List<BetaManagedAgentsBedrockAgentToolParams>` value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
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
                    (tools ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
            }

            /**
             * Alias for calling [addTool] with
             * `BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(agentToolset20260401)`.
             */
            fun addTool(agentToolset20260401: BetaManagedAgentsAgentToolset20260401Params) =
                addTool(
                    BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(
                        agentToolset20260401
                    )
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

            /**
             * The agent's current version, used to prevent concurrent overwrites. Obtain this value
             * from a create or retrieve response. Must be at least 1 if specified. When supplied,
             * the request fails if it does not match the server's current version; omit, or send
             * null, to apply the update unconditionally.
             */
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
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    description,
                    (mcpServers ?: JsonMissing.of()).map { it.toImmutable() },
                    metadata,
                    model,
                    multiagent,
                    name,
                    (skills ?: JsonMissing.of()).map { it.toImmutable() },
                    system,
                    (tools ?: JsonMissing.of()).map { it.toImmutable() },
                    version,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            description()
            mcpServers().ifPresent { it.forEach { it.validate() } }
            metadata().ifPresent { it.validate() }
            model().ifPresent { it.validate() }
            multiagent().ifPresent { it.validate() }
            name()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (description.asKnown().isPresent) 1 else 0) +
                (mcpServers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (model.asKnown().getOrNull()?.validity() ?: 0) +
                (multiagent.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (skills.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (system.asKnown().isPresent) 1 else 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (version.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                description == other.description &&
                mcpServers == other.mcpServers &&
                metadata == other.metadata &&
                model == other.model &&
                multiagent == other.multiagent &&
                name == other.name &&
                skills == other.skills &&
                system == other.system &&
                tools == other.tools &&
                version == other.version &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                description,
                mcpServers,
                metadata,
                model,
                multiagent,
                name,
                skills,
                system,
                tools,
                version,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{description=$description, mcpServers=$mcpServers, metadata=$metadata, model=$model, multiagent=$multiagent, name=$name, skills=$skills, system=$system, tools=$tools, version=$version, additionalProperties=$additionalProperties}"
    }

    /**
     * Changes to the metadata. Set a key to a string to add or replace it, or to null to delete it.
     * Omit this field to keep the metadata as it is. Do not set the whole field to null. It does
     * not clear the metadata: the service either ignores the null or fails the request with a 400
     * error and saves nothing. To clear the metadata, set each key to null. The stored metadata is
     * limited to 16 keys (up to 64 characters each) with values up to 512 characters.
     */
    class Metadata
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Metadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                additionalProperties = metadata.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Metadata = Metadata(additionalProperties.toImmutable())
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
    }

    /**
     * Model identifier. Amazon Bedrock takes an inference profile ID, such as
     * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or `global.`,
     * decides where the model runs. Amazon Bedrock refuses these with a 400 error: a Claude model
     * name (`claude-sonnet-5-5`), an ID with no geography prefix (`anthropic.claude-sonnet-5-5`)
     * and an inference profile ARN. Send the inference profile ID as a string, or as `id` in an
     * object. Full replacement. Omit to preserve. Cannot be cleared.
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

        return other is BedrockAgentUpdateParams &&
            agentId == other.agentId &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(agentId, betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "BedrockAgentUpdateParams{agentId=$agentId, betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

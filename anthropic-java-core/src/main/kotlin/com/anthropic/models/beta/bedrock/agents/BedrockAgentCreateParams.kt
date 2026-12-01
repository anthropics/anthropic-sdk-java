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
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentityParams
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

/** Create Agent */
class BedrockAgentCreateParams
private constructor(
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * The IAM role, in your account, that a session of this agent can take when its create-session
     * request names no role (see the text of `execution_identity` on create session), as an object:
     * `{"type": "aws_role", "role_arn": "<role ARN>"}`. This field is required: if a create-agent
     * request names no role, or an empty one, Amazon Bedrock refuses it with a 400 error. The role
     * cannot be set, changed or removed after the agent is created: a different role needs a new
     * agent. This field does not limit the roles of the agent's sessions: a create-session request
     * can name another role. It is not the execution role of the session's sandbox. Only a caller
     * that signs in as an IAM role can send a role, so only such a caller can create an agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun executionIdentity(): BetaManagedAgentsAwsRoleExecutionIdentityParams =
        body.executionIdentity()

    /**
     * Model identifier. Amazon Bedrock takes an inference profile ID, such as
     * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or `global.`,
     * decides where the model runs. Amazon Bedrock refuses these with a 400 error: a Claude model
     * name (`claude-sonnet-5-5`), an ID with no geography prefix (`anthropic.claude-sonnet-5-5`)
     * and an inference profile ARN. Send the inference profile ID as a string, or as `id` in an
     * object.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun model(): Model = body.model()

    /**
     * Human-readable name for the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = body.name()

    /**
     * Description of what the agent does.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * MCP servers this agent connects to. Maximum 20. Names must be unique within the array. Every
     * server must be referenced by an `mcp_toolset` in `tools`; unreferenced servers are rejected.
     * Null is treated as an empty array.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mcpServers(): Optional<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>> =
        body.mcpServers()

    /**
     * Arbitrary key-value metadata. Maximum 16 pairs, keys up to 64 chars, values up to 512 chars.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = body.metadata()

    /**
     * Multiagent orchestration configuration. Amazon Bedrock supports only the `coordinator` type:
     * a request with any other type fails with a 400 error.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun multiagent(): Optional<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
        body.multiagent()

    /**
     * Folders of skills available to the agent. Maximum 20. Null is treated as an empty array.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun skills(): Optional<List<BetaManagedAgentsSandboxSkillParams>> = body.skills()

    /**
     * System prompt for the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun system(): Optional<String> = body.system()

    /**
     * Tool configurations available to the agent. Maximum 128. Null is treated as an empty array.
     * `web_fetch` and `web_search` are not supported on Amazon Bedrock: a `configs` entry that
     * names either fails with a 400 error.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tools(): Optional<List<BetaManagedAgentsBedrockAgentToolParams>> = body.tools()

    /**
     * Returns the raw JSON value of [executionIdentity].
     *
     * Unlike [executionIdentity], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _executionIdentity(): JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
        body._executionIdentity()

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _model(): JsonField<Model> = body._model()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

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
     * Returns the raw JSON value of [multiagent].
     *
     * Unlike [multiagent], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _multiagent(): JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
        body._multiagent()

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

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockAgentCreateParams].
         *
         * The following fields are required:
         * ```java
         * .executionIdentity()
         * .model()
         * .name()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BedrockAgentCreateParams]. */
    class Builder internal constructor() {

        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(bedrockAgentCreateParams: BedrockAgentCreateParams) = apply {
            betas = bedrockAgentCreateParams.betas?.toMutableList()
            body = bedrockAgentCreateParams.body.toBuilder()
            additionalHeaders = bedrockAgentCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = bedrockAgentCreateParams.additionalQueryParams.toBuilder()
        }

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
         * - [executionIdentity]
         * - [model]
         * - [name]
         * - [description]
         * - [mcpServers]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The IAM role, in your account, that a session of this agent can take when its
         * create-session request names no role (see the text of `execution_identity` on create
         * session), as an object: `{"type": "aws_role", "role_arn": "<role ARN>"}`. This field is
         * required: if a create-agent request names no role, or an empty one, Amazon Bedrock
         * refuses it with a 400 error. The role cannot be set, changed or removed after the agent
         * is created: a different role needs a new agent. This field does not limit the roles of
         * the agent's sessions: a create-session request can name another role. It is not the
         * execution role of the session's sandbox. Only a caller that signs in as an IAM role can
         * send a role, so only such a caller can create an agent.
         */
        fun executionIdentity(executionIdentity: BetaManagedAgentsAwsRoleExecutionIdentityParams) =
            apply {
                body.executionIdentity(executionIdentity)
            }

        /**
         * Sets [Builder.executionIdentity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.executionIdentity] with a well-typed
         * [BetaManagedAgentsAwsRoleExecutionIdentityParams] value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun executionIdentity(
            executionIdentity: JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams>
        ) = apply { body.executionIdentity(executionIdentity) }

        /**
         * Alias for calling [executionIdentity] with the following:
         * ```java
         * BetaManagedAgentsAwsRoleExecutionIdentityParams.builder()
         *     .roleArn(roleArn)
         *     .build()
         * ```
         */
        fun awsRoleExecutionIdentity(roleArn: String) = apply {
            body.awsRoleExecutionIdentity(roleArn)
        }

        /**
         * Model identifier. Amazon Bedrock takes an inference profile ID, such as
         * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or
         * `global.`, decides where the model runs. Amazon Bedrock refuses these with a 400 error: a
         * Claude model name (`claude-sonnet-5-5`), an ID with no geography prefix
         * (`anthropic.claude-sonnet-5-5`) and an inference profile ARN. Send the inference profile
         * ID as a string, or as `id` in an object.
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

        /** Human-readable name for the agent. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /** Description of what the agent does. */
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
         * MCP servers this agent connects to. Maximum 20. Names must be unique within the array.
         * Every server must be referenced by an `mcp_toolset` in `tools`; unreferenced servers are
         * rejected. Null is treated as an empty array.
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
         * Arbitrary key-value metadata. Maximum 16 pairs, keys up to 64 chars, values up to 512
         * chars.
         */
        fun metadata(metadata: Metadata) = apply { body.metadata(metadata) }

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { body.metadata(metadata) }

        /**
         * Multiagent orchestration configuration. Amazon Bedrock supports only the `coordinator`
         * type: a request with any other type fails with a 400 error.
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

        /**
         * Folders of skills available to the agent. Maximum 20. Null is treated as an empty array.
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

        /** System prompt for the agent. */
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
         * Tool configurations available to the agent. Maximum 128. Null is treated as an empty
         * array. `web_fetch` and `web_search` are not supported on Amazon Bedrock: a `configs`
         * entry that names either fails with a 400 error.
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
         * Returns an immutable instance of [BedrockAgentCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .executionIdentity()
         * .model()
         * .name()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BedrockAgentCreateParams =
            BedrockAgentCreateParams(
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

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
        SpanData(name = "anthropic.agents.create", route = "/v1/agents")

    /** Request parameters for creating an `agent` on Amazon Bedrock. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val executionIdentity: JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams>,
        private val model: JsonField<Model>,
        private val name: JsonField<String>,
        private val description: JsonField<String>,
        private val mcpServers:
            JsonField<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>>,
        private val metadata: JsonField<Metadata>,
        private val multiagent: JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams>,
        private val skills: JsonField<List<BetaManagedAgentsSandboxSkillParams>>,
        private val system: JsonField<String>,
        private val tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("execution_identity")
            @ExcludeMissing
            executionIdentity: JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
                JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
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
            @JsonProperty("multiagent")
            @ExcludeMissing
            multiagent: JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
                JsonMissing.of(),
            @JsonProperty("skills")
            @ExcludeMissing
            skills: JsonField<List<BetaManagedAgentsSandboxSkillParams>> = JsonMissing.of(),
            @JsonProperty("system") @ExcludeMissing system: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<BetaManagedAgentsBedrockAgentToolParams>> = JsonMissing.of(),
        ) : this(
            executionIdentity,
            model,
            name,
            description,
            mcpServers,
            metadata,
            multiagent,
            skills,
            system,
            tools,
            mutableMapOf(),
        )

        /**
         * The IAM role, in your account, that a session of this agent can take when its
         * create-session request names no role (see the text of `execution_identity` on create
         * session), as an object: `{"type": "aws_role", "role_arn": "<role ARN>"}`. This field is
         * required: if a create-agent request names no role, or an empty one, Amazon Bedrock
         * refuses it with a 400 error. The role cannot be set, changed or removed after the agent
         * is created: a different role needs a new agent. This field does not limit the roles of
         * the agent's sessions: a create-session request can name another role. It is not the
         * execution role of the session's sandbox. Only a caller that signs in as an IAM role can
         * send a role, so only such a caller can create an agent.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun executionIdentity(): BetaManagedAgentsAwsRoleExecutionIdentityParams =
            executionIdentity.getRequired("execution_identity")

        /**
         * Model identifier. Amazon Bedrock takes an inference profile ID, such as
         * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or
         * `global.`, decides where the model runs. Amazon Bedrock refuses these with a 400 error: a
         * Claude model name (`claude-sonnet-5-5`), an ID with no geography prefix
         * (`anthropic.claude-sonnet-5-5`) and an inference profile ARN. Send the inference profile
         * ID as a string, or as `id` in an object.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun model(): Model = model.getRequired("model")

        /**
         * Human-readable name for the agent.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun name(): String = name.getRequired("name")

        /**
         * Description of what the agent does.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * MCP servers this agent connects to. Maximum 20. Names must be unique within the array.
         * Every server must be referenced by an `mcp_toolset` in `tools`; unreferenced servers are
         * rejected. Null is treated as an empty array.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun mcpServers(): Optional<List<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>> =
            mcpServers.getOptional("mcp_servers")

        /**
         * Arbitrary key-value metadata. Maximum 16 pairs, keys up to 64 chars, values up to 512
         * chars.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * Multiagent orchestration configuration. Amazon Bedrock supports only the `coordinator`
         * type: a request with any other type fails with a 400 error.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun multiagent(): Optional<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
            multiagent.getOptional("multiagent")

        /**
         * Folders of skills available to the agent. Maximum 20. Null is treated as an empty array.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun skills(): Optional<List<BetaManagedAgentsSandboxSkillParams>> =
            skills.getOptional("skills")

        /**
         * System prompt for the agent.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun system(): Optional<String> = system.getOptional("system")

        /**
         * Tool configurations available to the agent. Maximum 128. Null is treated as an empty
         * array. `web_fetch` and `web_search` are not supported on Amazon Bedrock: a `configs`
         * entry that names either fails with a 400 error.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tools(): Optional<List<BetaManagedAgentsBedrockAgentToolParams>> =
            tools.getOptional("tools")

        /**
         * Returns the raw JSON value of [executionIdentity].
         *
         * Unlike [executionIdentity], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("execution_identity")
        @ExcludeMissing
        fun _executionIdentity(): JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
            executionIdentity

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
         * Returns the raw JSON value of [multiagent].
         *
         * Unlike [multiagent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("multiagent")
        @ExcludeMissing
        fun _multiagent(): JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
            multiagent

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .executionIdentity()
             * .model()
             * .name()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var executionIdentity:
                JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams>? =
                null
            private var model: JsonField<Model>? = null
            private var name: JsonField<String>? = null
            private var description: JsonField<String> = JsonMissing.of()
            private var mcpServers:
                JsonField<MutableList<BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams>>? =
                null
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var multiagent: JsonField<BetaManagedAgentsBedrockMultiagentCoordinatorParams> =
                JsonMissing.of()
            private var skills: JsonField<MutableList<BetaManagedAgentsSandboxSkillParams>>? = null
            private var system: JsonField<String> = JsonMissing.of()
            private var tools: JsonField<MutableList<BetaManagedAgentsBedrockAgentToolParams>>? =
                null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                executionIdentity = body.executionIdentity
                model = body.model
                name = body.name
                description = body.description
                mcpServers =
                    body.mcpServers.map { it.toMutableList() }.takeUnless { it.isMissing() }
                metadata = body.metadata
                multiagent = body.multiagent
                skills = body.skills.map { it.toMutableList() }.takeUnless { it.isMissing() }
                system = body.system
                tools = body.tools.map { it.toMutableList() }.takeUnless { it.isMissing() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The IAM role, in your account, that a session of this agent can take when its
             * create-session request names no role (see the text of `execution_identity` on create
             * session), as an object: `{"type": "aws_role", "role_arn": "<role ARN>"}`. This field
             * is required: if a create-agent request names no role, or an empty one, Amazon Bedrock
             * refuses it with a 400 error. The role cannot be set, changed or removed after the
             * agent is created: a different role needs a new agent. This field does not limit the
             * roles of the agent's sessions: a create-session request can name another role. It is
             * not the execution role of the session's sandbox. Only a caller that signs in as an
             * IAM role can send a role, so only such a caller can create an agent.
             */
            fun executionIdentity(
                executionIdentity: BetaManagedAgentsAwsRoleExecutionIdentityParams
            ) = executionIdentity(JsonField.of(executionIdentity))

            /**
             * Sets [Builder.executionIdentity] to an arbitrary JSON value.
             *
             * You should usually call [Builder.executionIdentity] with a well-typed
             * [BetaManagedAgentsAwsRoleExecutionIdentityParams] value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun executionIdentity(
                executionIdentity: JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams>
            ) = apply { this.executionIdentity = executionIdentity }

            /**
             * Alias for calling [executionIdentity] with the following:
             * ```java
             * BetaManagedAgentsAwsRoleExecutionIdentityParams.builder()
             *     .roleArn(roleArn)
             *     .build()
             * ```
             */
            fun awsRoleExecutionIdentity(roleArn: String) =
                executionIdentity(
                    BetaManagedAgentsAwsRoleExecutionIdentityParams.builder()
                        .roleArn(roleArn)
                        .build()
                )

            /**
             * Model identifier. Amazon Bedrock takes an inference profile ID, such as
             * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or
             * `global.`, decides where the model runs. Amazon Bedrock refuses these with a 400
             * error: a Claude model name (`claude-sonnet-5-5`), an ID with no geography prefix
             * (`anthropic.claude-sonnet-5-5`) and an inference profile ARN. Send the inference
             * profile ID as a string, or as `id` in an object.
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

            /** Human-readable name for the agent. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** Description of what the agent does. */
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
             * MCP servers this agent connects to. Maximum 20. Names must be unique within the
             * array. Every server must be referenced by an `mcp_toolset` in `tools`; unreferenced
             * servers are rejected. Null is treated as an empty array.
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
             * Arbitrary key-value metadata. Maximum 16 pairs, keys up to 64 chars, values up to 512
             * chars.
             */
            fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /**
             * Multiagent orchestration configuration. Amazon Bedrock supports only the
             * `coordinator` type: a request with any other type fails with a 400 error.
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

            /**
             * Folders of skills available to the agent. Maximum 20. Null is treated as an empty
             * array.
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

            /** System prompt for the agent. */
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
             * Tool configurations available to the agent. Maximum 128. Null is treated as an empty
             * array. `web_fetch` and `web_search` are not supported on Amazon Bedrock: a `configs`
             * entry that names either fails with a 400 error.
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
             *
             * The following fields are required:
             * ```java
             * .executionIdentity()
             * .model()
             * .name()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("executionIdentity", executionIdentity),
                    checkRequired("model", model),
                    checkRequired("name", name),
                    description,
                    (mcpServers ?: JsonMissing.of()).map { it.toImmutable() },
                    metadata,
                    multiagent,
                    (skills ?: JsonMissing.of()).map { it.toImmutable() },
                    system,
                    (tools ?: JsonMissing.of()).map { it.toImmutable() },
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

            executionIdentity().validate()
            model().validate()
            name()
            description()
            mcpServers().ifPresent { it.forEach { it.validate() } }
            metadata().ifPresent { it.validate() }
            multiagent().ifPresent { it.validate() }
            skills().ifPresent { it.forEach { it.validate() } }
            system()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (executionIdentity.asKnown().getOrNull()?.validity() ?: 0) +
                (model.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (mcpServers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (multiagent.asKnown().getOrNull()?.validity() ?: 0) +
                (skills.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (system.asKnown().isPresent) 1 else 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                executionIdentity == other.executionIdentity &&
                model == other.model &&
                name == other.name &&
                description == other.description &&
                mcpServers == other.mcpServers &&
                metadata == other.metadata &&
                multiagent == other.multiagent &&
                skills == other.skills &&
                system == other.system &&
                tools == other.tools &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                executionIdentity,
                model,
                name,
                description,
                mcpServers,
                metadata,
                multiagent,
                skills,
                system,
                tools,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{executionIdentity=$executionIdentity, model=$model, name=$name, description=$description, mcpServers=$mcpServers, metadata=$metadata, multiagent=$multiagent, skills=$skills, system=$system, tools=$tools, additionalProperties=$additionalProperties}"
    }

    /**
     * Model identifier. Amazon Bedrock takes an inference profile ID, such as
     * `us.anthropic.claude-sonnet-5-5`. The prefix of the ID, such as `us.`, `eu.` or `global.`,
     * decides where the model runs. Amazon Bedrock refuses these with a 400 error: a Claude model
     * name (`claude-sonnet-5-5`), an ID with no geography prefix (`anthropic.claude-sonnet-5-5`)
     * and an inference profile ARN. Send the inference profile ID as a string, or as `id` in an
     * object.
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

    /**
     * Arbitrary key-value metadata. Maximum 16 pairs, keys up to 64 chars, values up to 512 chars.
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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockAgentCreateParams &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "BedrockAgentCreateParams{betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

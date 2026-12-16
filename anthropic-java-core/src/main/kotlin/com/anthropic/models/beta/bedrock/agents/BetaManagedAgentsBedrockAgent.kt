package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentity
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomTool
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolset
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A Managed Agents `agent` on Amazon Bedrock. */
class BetaManagedAgentsBedrockAgent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val archivedAt: JsonField<OffsetDateTime>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdBy: JsonField<BetaManagedAgentsCallerIdentity>,
    private val description: JsonField<String>,
    private val mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServer>>,
    private val metadata: JsonField<Metadata>,
    private val model: JsonField<BetaManagedAgentsModelConfig>,
    private val multiagent: JsonField<BetaManagedAgentsBedrockMultiagent>,
    private val name: JsonField<String>,
    private val resourceArn: JsonField<String>,
    private val skills: JsonField<List<BetaManagedAgentsSandboxSkill>>,
    private val system: JsonField<String>,
    private val tools: JsonField<List<BetaManagedAgentsBedrockAgentTool>>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val version: JsonField<Int>,
    private val executionIdentity: JsonField<BetaManagedAgentsBedrockExecutionIdentity>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("archived_at")
        @ExcludeMissing
        archivedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by")
        @ExcludeMissing
        createdBy: JsonField<BetaManagedAgentsCallerIdentity> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("mcp_servers")
        @ExcludeMissing
        mcpServers: JsonField<List<BetaManagedAgentsGatewayMcpServer>> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("model")
        @ExcludeMissing
        model: JsonField<BetaManagedAgentsModelConfig> = JsonMissing.of(),
        @JsonProperty("multiagent")
        @ExcludeMissing
        multiagent: JsonField<BetaManagedAgentsBedrockMultiagent> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("resource_arn")
        @ExcludeMissing
        resourceArn: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skills")
        @ExcludeMissing
        skills: JsonField<List<BetaManagedAgentsSandboxSkill>> = JsonMissing.of(),
        @JsonProperty("system") @ExcludeMissing system: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tools")
        @ExcludeMissing
        tools: JsonField<List<BetaManagedAgentsBedrockAgentTool>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("version") @ExcludeMissing version: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("execution_identity")
        @ExcludeMissing
        executionIdentity: JsonField<BetaManagedAgentsBedrockExecutionIdentity> = JsonMissing.of(),
    ) : this(
        id,
        archivedAt,
        createdAt,
        createdBy,
        description,
        mcpServers,
        metadata,
        model,
        multiagent,
        name,
        resourceArn,
        skills,
        system,
        tools,
        type,
        updatedAt,
        version,
        executionIdentity,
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
     * When the agent was archived. Null if not archived.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun archivedAt(): Optional<OffsetDateTime> = archivedAt.getOptional("archived_at")

    /**
     * When version 1 was created. The same on every version.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The caller that created the agent. The same on every version. Null when no creator was
     * recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdBy(): Optional<BetaManagedAgentsCallerIdentity> = createdBy.getOptional("created_by")

    /**
     * Description of what the agent does. Null until set.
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
     * Arbitrary key-value metadata.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun metadata(): Metadata = metadata.getRequired("metadata")

    /**
     * Model the agent uses.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun model(): BetaManagedAgentsModelConfig = model.getRequired("model")

    /**
     * Multiagent orchestration configuration. Null when the agent is single-threaded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun multiagent(): Optional<BetaManagedAgentsBedrockMultiagent> =
        multiagent.getOptional("multiagent")

    /**
     * Human-readable name of the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * ARN of the agent itself, not of an IAM role. It never changes. Null for an agent that was
     * created without one.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resourceArn(): Optional<String> = resourceArn.getOptional("resource_arn")

    /**
     * Folders of skills available to the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun skills(): List<BetaManagedAgentsSandboxSkill> = skills.getRequired("skills")

    /**
     * System prompt. Null until set.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun system(): Optional<String> = system.getOptional("system")

    /**
     * Tool configurations available to the agent, with every default filled in.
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
     * When this version was written.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * The agent's current version. Starts at 1 and increments when an update changes the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun version(): Int = version.getRequired("version")

    /**
     * The IAM role that a session of this agent can take when its create-session request names no
     * role (see the text of `execution_identity` on create session), as an object: `{"type":
     * "aws_role", "role_arn": "<role ARN>"}`. This field does not limit the roles of the agent's
     * sessions: a create-session request can name another role. It is not the execution role of the
     * session's sandbox. This field is null only for an agent that was stored with no role, which
     * no request can create.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun executionIdentity(): Optional<BetaManagedAgentsBedrockExecutionIdentity> =
        executionIdentity.getOptional("execution_identity")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [archivedAt].
     *
     * Unlike [archivedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("archived_at")
    @ExcludeMissing
    fun _archivedAt(): JsonField<OffsetDateTime> = archivedAt

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [createdBy].
     *
     * Unlike [createdBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_by")
    @ExcludeMissing
    fun _createdBy(): JsonField<BetaManagedAgentsCallerIdentity> = createdBy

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
    fun _multiagent(): JsonField<BetaManagedAgentsBedrockMultiagent> = multiagent

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [resourceArn].
     *
     * Unlike [resourceArn], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resource_arn")
    @ExcludeMissing
    fun _resourceArn(): JsonField<String> = resourceArn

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
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [version].
     *
     * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("version") @ExcludeMissing fun _version(): JsonField<Int> = version

    /**
     * Returns the raw JSON value of [executionIdentity].
     *
     * Unlike [executionIdentity], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("execution_identity")
    @ExcludeMissing
    fun _executionIdentity(): JsonField<BetaManagedAgentsBedrockExecutionIdentity> =
        executionIdentity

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
         * [BetaManagedAgentsBedrockAgent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .archivedAt()
         * .createdAt()
         * .createdBy()
         * .description()
         * .mcpServers()
         * .metadata()
         * .model()
         * .multiagent()
         * .name()
         * .resourceArn()
         * .skills()
         * .system()
         * .tools()
         * .updatedAt()
         * .version()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockAgent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var archivedAt: JsonField<OffsetDateTime>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdBy: JsonField<BetaManagedAgentsCallerIdentity>? = null
        private var description: JsonField<String>? = null
        private var mcpServers: JsonField<MutableList<BetaManagedAgentsGatewayMcpServer>>? = null
        private var metadata: JsonField<Metadata>? = null
        private var model: JsonField<BetaManagedAgentsModelConfig>? = null
        private var multiagent: JsonField<BetaManagedAgentsBedrockMultiagent>? = null
        private var name: JsonField<String>? = null
        private var resourceArn: JsonField<String>? = null
        private var skills: JsonField<MutableList<BetaManagedAgentsSandboxSkill>>? = null
        private var system: JsonField<String>? = null
        private var tools: JsonField<MutableList<BetaManagedAgentsBedrockAgentTool>>? = null
        private var type: JsonValue = JsonValue.from("agent")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var version: JsonField<Int>? = null
        private var executionIdentity: JsonField<BetaManagedAgentsBedrockExecutionIdentity> =
            JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaManagedAgentsBedrockAgent: BetaManagedAgentsBedrockAgent) = apply {
            id = betaManagedAgentsBedrockAgent.id
            archivedAt = betaManagedAgentsBedrockAgent.archivedAt
            createdAt = betaManagedAgentsBedrockAgent.createdAt
            createdBy = betaManagedAgentsBedrockAgent.createdBy
            description = betaManagedAgentsBedrockAgent.description
            mcpServers =
                betaManagedAgentsBedrockAgent.mcpServers
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            metadata = betaManagedAgentsBedrockAgent.metadata
            model = betaManagedAgentsBedrockAgent.model
            multiagent = betaManagedAgentsBedrockAgent.multiagent
            name = betaManagedAgentsBedrockAgent.name
            resourceArn = betaManagedAgentsBedrockAgent.resourceArn
            skills =
                betaManagedAgentsBedrockAgent.skills
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            system = betaManagedAgentsBedrockAgent.system
            tools =
                betaManagedAgentsBedrockAgent.tools
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            type = betaManagedAgentsBedrockAgent.type
            updatedAt = betaManagedAgentsBedrockAgent.updatedAt
            version = betaManagedAgentsBedrockAgent.version
            executionIdentity = betaManagedAgentsBedrockAgent.executionIdentity
            additionalProperties = betaManagedAgentsBedrockAgent.additionalProperties.toMutableMap()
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

        /** When the agent was archived. Null if not archived. */
        fun archivedAt(archivedAt: OffsetDateTime?) = archivedAt(JsonField.ofNullable(archivedAt))

        /** Alias for calling [Builder.archivedAt] with `archivedAt.orElse(null)`. */
        fun archivedAt(archivedAt: Optional<OffsetDateTime>) = archivedAt(archivedAt.getOrNull())

        /**
         * Sets [Builder.archivedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.archivedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun archivedAt(archivedAt: JsonField<OffsetDateTime>) = apply {
            this.archivedAt = archivedAt
        }

        /** When version 1 was created. The same on every version. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * The caller that created the agent. The same on every version. Null when no creator was
         * recorded.
         */
        fun createdBy(createdBy: BetaManagedAgentsCallerIdentity?) =
            createdBy(JsonField.ofNullable(createdBy))

        /** Alias for calling [Builder.createdBy] with `createdBy.orElse(null)`. */
        fun createdBy(createdBy: Optional<BetaManagedAgentsCallerIdentity>) =
            createdBy(createdBy.getOrNull())

        /**
         * Sets [Builder.createdBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdBy] with a well-typed
         * [BetaManagedAgentsCallerIdentity] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun createdBy(createdBy: JsonField<BetaManagedAgentsCallerIdentity>) = apply {
            this.createdBy = createdBy
        }

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsCallerIdentity.ofPersonActor(personActor)`.
         */
        fun createdBy(personActor: BetaManagedAgentsPersonActor) =
            createdBy(BetaManagedAgentsCallerIdentity.ofPersonActor(personActor))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor)`.
         */
        fun createdBy(roleActor: BetaManagedAgentsRoleActor) =
            createdBy(BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor)`.
         */
        fun createdBy(iamUserActor: BetaManagedAgentsIamUserActor) =
            createdBy(BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor)`.
         */
        fun createdBy(rootUserActor: BetaManagedAgentsRootUserActor) =
            createdBy(BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor))

        /**
         * Alias for calling [createdBy] with the following:
         * ```java
         * BetaManagedAgentsRootUserActor.builder()
         *     .arn(arn)
         *     .build()
         * ```
         */
        fun rootUserActorCreatedBy(arn: String) =
            createdBy(BetaManagedAgentsRootUserActor.builder().arn(arn).build())

        /** Description of what the agent does. Null until set. */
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

        /** Arbitrary key-value metadata. */
        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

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

        /** Multiagent orchestration configuration. Null when the agent is single-threaded. */
        fun multiagent(multiagent: BetaManagedAgentsBedrockMultiagent?) =
            multiagent(JsonField.ofNullable(multiagent))

        /** Alias for calling [Builder.multiagent] with `multiagent.orElse(null)`. */
        fun multiagent(multiagent: Optional<BetaManagedAgentsBedrockMultiagent>) =
            multiagent(multiagent.getOrNull())

        /**
         * Sets [Builder.multiagent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.multiagent] with a well-typed
         * [BetaManagedAgentsBedrockMultiagent] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun multiagent(multiagent: JsonField<BetaManagedAgentsBedrockMultiagent>) = apply {
            this.multiagent = multiagent
        }

        /**
         * Alias for calling [multiagent] with
         * `BetaManagedAgentsBedrockMultiagent.ofCoordinator(coordinator)`.
         */
        fun multiagent(coordinator: BetaManagedAgentsBedrockMultiagentCoordinator) =
            multiagent(BetaManagedAgentsBedrockMultiagent.ofCoordinator(coordinator))

        /**
         * Alias for calling [multiagent] with the following:
         * ```java
         * BetaManagedAgentsBedrockMultiagentCoordinator.builder()
         *     .agents(agents)
         *     .build()
         * ```
         */
        fun coordinatorMultiagent(agents: List<BetaManagedAgentsBedrockMultiagentRosterEntry>) =
            multiagent(
                BetaManagedAgentsBedrockMultiagentCoordinator.builder().agents(agents).build()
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

        /**
         * ARN of the agent itself, not of an IAM role. It never changes. Null for an agent that was
         * created without one.
         */
        fun resourceArn(resourceArn: String?) = resourceArn(JsonField.ofNullable(resourceArn))

        /** Alias for calling [Builder.resourceArn] with `resourceArn.orElse(null)`. */
        fun resourceArn(resourceArn: Optional<String>) = resourceArn(resourceArn.getOrNull())

        /**
         * Sets [Builder.resourceArn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resourceArn] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun resourceArn(resourceArn: JsonField<String>) = apply { this.resourceArn = resourceArn }

        /** Folders of skills available to the agent. */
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

        /** System prompt. Null until set. */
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

        /** Tool configurations available to the agent, with every default filled in. */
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

        /** When this version was written. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /**
         * The agent's current version. Starts at 1 and increments when an update changes the agent.
         */
        fun version(version: Int) = version(JsonField.of(version))

        /**
         * Sets [Builder.version] to an arbitrary JSON value.
         *
         * You should usually call [Builder.version] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun version(version: JsonField<Int>) = apply { this.version = version }

        /**
         * The IAM role that a session of this agent can take when its create-session request names
         * no role (see the text of `execution_identity` on create session), as an object: `{"type":
         * "aws_role", "role_arn": "<role ARN>"}`. This field does not limit the roles of the
         * agent's sessions: a create-session request can name another role. It is not the execution
         * role of the session's sandbox. This field is null only for an agent that was stored with
         * no role, which no request can create.
         */
        fun executionIdentity(executionIdentity: BetaManagedAgentsBedrockExecutionIdentity?) =
            executionIdentity(JsonField.ofNullable(executionIdentity))

        /** Alias for calling [Builder.executionIdentity] with `executionIdentity.orElse(null)`. */
        fun executionIdentity(
            executionIdentity: Optional<BetaManagedAgentsBedrockExecutionIdentity>
        ) = executionIdentity(executionIdentity.getOrNull())

        /**
         * Sets [Builder.executionIdentity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.executionIdentity] with a well-typed
         * [BetaManagedAgentsBedrockExecutionIdentity] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun executionIdentity(
            executionIdentity: JsonField<BetaManagedAgentsBedrockExecutionIdentity>
        ) = apply { this.executionIdentity = executionIdentity }

        /**
         * Alias for calling [executionIdentity] with
         * `BetaManagedAgentsBedrockExecutionIdentity.ofAwsRole(awsRole)`.
         */
        fun executionIdentity(awsRole: BetaManagedAgentsAwsRoleExecutionIdentity) =
            executionIdentity(BetaManagedAgentsBedrockExecutionIdentity.ofAwsRole(awsRole))

        /**
         * Alias for calling [executionIdentity] with the following:
         * ```java
         * BetaManagedAgentsAwsRoleExecutionIdentity.builder()
         *     .roleArn(roleArn)
         *     .build()
         * ```
         */
        fun awsRoleExecutionIdentity(roleArn: String) =
            executionIdentity(
                BetaManagedAgentsAwsRoleExecutionIdentity.builder().roleArn(roleArn).build()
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockAgent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .archivedAt()
         * .createdAt()
         * .createdBy()
         * .description()
         * .mcpServers()
         * .metadata()
         * .model()
         * .multiagent()
         * .name()
         * .resourceArn()
         * .skills()
         * .system()
         * .tools()
         * .updatedAt()
         * .version()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockAgent =
            BetaManagedAgentsBedrockAgent(
                checkRequired("id", id),
                checkRequired("archivedAt", archivedAt),
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("description", description),
                checkRequired("mcpServers", mcpServers).map { it.toImmutable() },
                checkRequired("metadata", metadata),
                checkRequired("model", model),
                checkRequired("multiagent", multiagent),
                checkRequired("name", name),
                checkRequired("resourceArn", resourceArn),
                checkRequired("skills", skills).map { it.toImmutable() },
                checkRequired("system", system),
                checkRequired("tools", tools).map { it.toImmutable() },
                type,
                checkRequired("updatedAt", updatedAt),
                checkRequired("version", version),
                executionIdentity,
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
    fun validate(): BetaManagedAgentsBedrockAgent = apply {
        if (validated) {
            return@apply
        }

        id()
        archivedAt()
        createdAt()
        createdBy().ifPresent { it.validate() }
        description()
        mcpServers().forEach { it.validate() }
        metadata().validate()
        model().validate()
        multiagent().ifPresent { it.validate() }
        name()
        resourceArn()
        skills().forEach { it.validate() }
        system()
        tools().forEach { it.validate() }
        _type().let {
            if (it != JsonValue.from("agent")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        updatedAt()
        version()
        executionIdentity().ifPresent { it.validate() }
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
            (if (archivedAt.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (createdBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (mcpServers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            (model.asKnown().getOrNull()?.validity() ?: 0) +
            (multiagent.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (resourceArn.asKnown().isPresent) 1 else 0) +
            (skills.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (system.asKnown().isPresent) 1 else 0) +
            (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            type.let { if (it == JsonValue.from("agent")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (if (version.asKnown().isPresent) 1 else 0) +
            (executionIdentity.asKnown().getOrNull()?.validity() ?: 0)

    /** Arbitrary key-value metadata. */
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

        return other is BetaManagedAgentsBedrockAgent &&
            id == other.id &&
            archivedAt == other.archivedAt &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            description == other.description &&
            mcpServers == other.mcpServers &&
            metadata == other.metadata &&
            model == other.model &&
            multiagent == other.multiagent &&
            name == other.name &&
            resourceArn == other.resourceArn &&
            skills == other.skills &&
            system == other.system &&
            tools == other.tools &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            version == other.version &&
            executionIdentity == other.executionIdentity &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            archivedAt,
            createdAt,
            createdBy,
            description,
            mcpServers,
            metadata,
            model,
            multiagent,
            name,
            resourceArn,
            skills,
            system,
            tools,
            type,
            updatedAt,
            version,
            executionIdentity,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockAgent{id=$id, archivedAt=$archivedAt, createdAt=$createdAt, createdBy=$createdBy, description=$description, mcpServers=$mcpServers, metadata=$metadata, model=$model, multiagent=$multiagent, name=$name, resourceArn=$resourceArn, skills=$skills, system=$system, tools=$tools, type=$type, updatedAt=$updatedAt, version=$version, executionIdentity=$executionIdentity, additionalProperties=$additionalProperties}"
}

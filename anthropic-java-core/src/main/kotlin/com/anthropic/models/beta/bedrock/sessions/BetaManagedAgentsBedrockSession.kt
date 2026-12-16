package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockExecutionIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsIamUserActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRootUserActor
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.anthropic.models.beta.sessions.BetaManagedAgentsOutcomeEvaluationResource
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionStats
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionUsage
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A Managed Agents `session` on Amazon Bedrock. */
class BetaManagedAgentsBedrockSession
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val agent: JsonField<BetaManagedAgentsBedrockSessionAgent>,
    private val archivedAt: JsonField<OffsetDateTime>,
    private val budget: JsonField<BetaManagedAgentsBudgetLimit>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdBy: JsonField<BetaManagedAgentsCallerIdentity>,
    private val environmentId: JsonField<String>,
    private val metadata: JsonField<Metadata>,
    private val outcomeEvaluations: JsonField<List<BetaManagedAgentsOutcomeEvaluationResource>>,
    private val resourceArn: JsonField<String>,
    private val resources: JsonField<List<BetaManagedAgentsBedrockSessionResource>>,
    private val stats: JsonField<BetaManagedAgentsSessionStats>,
    private val status: JsonField<Status>,
    private val title: JsonField<String>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val usage: JsonField<BetaManagedAgentsSessionUsage>,
    private val workingDirectory: JsonField<String>,
    private val executionIdentity: JsonField<BetaManagedAgentsBedrockExecutionIdentity>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agent")
        @ExcludeMissing
        agent: JsonField<BetaManagedAgentsBedrockSessionAgent> = JsonMissing.of(),
        @JsonProperty("archived_at")
        @ExcludeMissing
        archivedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("budget")
        @ExcludeMissing
        budget: JsonField<BetaManagedAgentsBudgetLimit> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by")
        @ExcludeMissing
        createdBy: JsonField<BetaManagedAgentsCallerIdentity> = JsonMissing.of(),
        @JsonProperty("environment_id")
        @ExcludeMissing
        environmentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("outcome_evaluations")
        @ExcludeMissing
        outcomeEvaluations: JsonField<List<BetaManagedAgentsOutcomeEvaluationResource>> =
            JsonMissing.of(),
        @JsonProperty("resource_arn")
        @ExcludeMissing
        resourceArn: JsonField<String> = JsonMissing.of(),
        @JsonProperty("resources")
        @ExcludeMissing
        resources: JsonField<List<BetaManagedAgentsBedrockSessionResource>> = JsonMissing.of(),
        @JsonProperty("stats")
        @ExcludeMissing
        stats: JsonField<BetaManagedAgentsSessionStats> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("usage")
        @ExcludeMissing
        usage: JsonField<BetaManagedAgentsSessionUsage> = JsonMissing.of(),
        @JsonProperty("working_directory")
        @ExcludeMissing
        workingDirectory: JsonField<String> = JsonMissing.of(),
        @JsonProperty("execution_identity")
        @ExcludeMissing
        executionIdentity: JsonField<BetaManagedAgentsBedrockExecutionIdentity> = JsonMissing.of(),
    ) : this(
        id,
        agent,
        archivedAt,
        budget,
        createdAt,
        createdBy,
        environmentId,
        metadata,
        outcomeEvaluations,
        resourceArn,
        resources,
        stats,
        status,
        title,
        type,
        updatedAt,
        usage,
        workingDirectory,
        executionIdentity,
        mutableMapOf(),
    )

    /**
     * Unique identifier of the session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The session's copy of its agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun agent(): BetaManagedAgentsBedrockSessionAgent = agent.getRequired("agent")

    /**
     * When the session was archived. Null if not archived.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun archivedAt(): Optional<OffsetDateTime> = archivedAt.getOptional("archived_at")

    /**
     * The session's enforced spend ceiling, or null when no budget is set. The field can also be
     * absent: read that as no budget.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun budget(): Optional<BetaManagedAgentsBudgetLimit> = budget.getOptional("budget")

    /**
     * When the session was created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The caller that created the session. Null when no creator was recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdBy(): Optional<BetaManagedAgentsCallerIdentity> = createdBy.getOptional("created_by")

    /**
     * ARN of the sandbox where the session's built-in tools run.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun environmentId(): String = environmentId.getRequired("environment_id")

    /**
     * Arbitrary key-value metadata.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun metadata(): Metadata = metadata.getRequired("metadata")

    /**
     * Per-outcome evaluation state. Amazon Bedrock does not support outcomes, so the list is empty
     * unless the session already holds one.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun outcomeEvaluations(): List<BetaManagedAgentsOutcomeEvaluationResource> =
        outcomeEvaluations.getRequired("outcome_evaluations")

    /**
     * ARN of the session itself, not of an IAM role. It never changes. Null for a session that was
     * created without one.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resourceArn(): Optional<String> = resourceArn.getOptional("resource_arn")

    /**
     * Resources of the session's sandbox. They cannot be changed after the session is created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun resources(): List<BetaManagedAgentsBedrockSessionResource> =
        resources.getRequired("resources")

    /**
     * Timing statistics for the session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun stats(): BetaManagedAgentsSessionStats = stats.getRequired("stats")

    /**
     * Current status of the session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): Status = status.getRequired("status")

    /**
     * Human-readable session title. Null until set.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun title(): Optional<String> = title.getOptional("title")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("session")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * When the session was last updated.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Cumulative token usage for the session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun usage(): BetaManagedAgentsSessionUsage = usage.getRequired("usage")

    /**
     * Absolute path in the sandbox where the session's built-in tools start.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun workingDirectory(): String = workingDirectory.getRequired("working_directory")

    /**
     * The IAM role that the session runs as, as an object: `{"type": "aws_role", "role_arn": "<role
     * ARN>"}`. The role is set when the session is created and does not change. It is not the
     * execution role of the sandbox that `environment_id` names. This field is null only for a
     * session that was stored with no role, which no request can create.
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
     * Returns the raw JSON value of [agent].
     *
     * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent")
    @ExcludeMissing
    fun _agent(): JsonField<BetaManagedAgentsBedrockSessionAgent> = agent

    /**
     * Returns the raw JSON value of [archivedAt].
     *
     * Unlike [archivedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("archived_at")
    @ExcludeMissing
    fun _archivedAt(): JsonField<OffsetDateTime> = archivedAt

    /**
     * Returns the raw JSON value of [budget].
     *
     * Unlike [budget], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("budget")
    @ExcludeMissing
    fun _budget(): JsonField<BetaManagedAgentsBudgetLimit> = budget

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
     * Returns the raw JSON value of [environmentId].
     *
     * Unlike [environmentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("environment_id")
    @ExcludeMissing
    fun _environmentId(): JsonField<String> = environmentId

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [outcomeEvaluations].
     *
     * Unlike [outcomeEvaluations], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("outcome_evaluations")
    @ExcludeMissing
    fun _outcomeEvaluations(): JsonField<List<BetaManagedAgentsOutcomeEvaluationResource>> =
        outcomeEvaluations

    /**
     * Returns the raw JSON value of [resourceArn].
     *
     * Unlike [resourceArn], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resource_arn")
    @ExcludeMissing
    fun _resourceArn(): JsonField<String> = resourceArn

    /**
     * Returns the raw JSON value of [resources].
     *
     * Unlike [resources], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resources")
    @ExcludeMissing
    fun _resources(): JsonField<List<BetaManagedAgentsBedrockSessionResource>> = resources

    /**
     * Returns the raw JSON value of [stats].
     *
     * Unlike [stats], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stats")
    @ExcludeMissing
    fun _stats(): JsonField<BetaManagedAgentsSessionStats> = stats

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [usage].
     *
     * Unlike [usage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("usage")
    @ExcludeMissing
    fun _usage(): JsonField<BetaManagedAgentsSessionUsage> = usage

    /**
     * Returns the raw JSON value of [workingDirectory].
     *
     * Unlike [workingDirectory], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("working_directory")
    @ExcludeMissing
    fun _workingDirectory(): JsonField<String> = workingDirectory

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
         * [BetaManagedAgentsBedrockSession].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .agent()
         * .archivedAt()
         * .budget()
         * .createdAt()
         * .createdBy()
         * .environmentId()
         * .metadata()
         * .outcomeEvaluations()
         * .resourceArn()
         * .resources()
         * .stats()
         * .status()
         * .title()
         * .updatedAt()
         * .usage()
         * .workingDirectory()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockSession]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var agent: JsonField<BetaManagedAgentsBedrockSessionAgent>? = null
        private var archivedAt: JsonField<OffsetDateTime>? = null
        private var budget: JsonField<BetaManagedAgentsBudgetLimit>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdBy: JsonField<BetaManagedAgentsCallerIdentity>? = null
        private var environmentId: JsonField<String>? = null
        private var metadata: JsonField<Metadata>? = null
        private var outcomeEvaluations:
            JsonField<MutableList<BetaManagedAgentsOutcomeEvaluationResource>>? =
            null
        private var resourceArn: JsonField<String>? = null
        private var resources: JsonField<MutableList<BetaManagedAgentsBedrockSessionResource>>? =
            null
        private var stats: JsonField<BetaManagedAgentsSessionStats>? = null
        private var status: JsonField<Status>? = null
        private var title: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("session")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var usage: JsonField<BetaManagedAgentsSessionUsage>? = null
        private var workingDirectory: JsonField<String>? = null
        private var executionIdentity: JsonField<BetaManagedAgentsBedrockExecutionIdentity> =
            JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaManagedAgentsBedrockSession: BetaManagedAgentsBedrockSession) =
            apply {
                id = betaManagedAgentsBedrockSession.id
                agent = betaManagedAgentsBedrockSession.agent
                archivedAt = betaManagedAgentsBedrockSession.archivedAt
                budget = betaManagedAgentsBedrockSession.budget
                createdAt = betaManagedAgentsBedrockSession.createdAt
                createdBy = betaManagedAgentsBedrockSession.createdBy
                environmentId = betaManagedAgentsBedrockSession.environmentId
                metadata = betaManagedAgentsBedrockSession.metadata
                outcomeEvaluations =
                    betaManagedAgentsBedrockSession.outcomeEvaluations
                        .map { it.toMutableList() }
                        .takeUnless { it.isMissing() }
                resourceArn = betaManagedAgentsBedrockSession.resourceArn
                resources =
                    betaManagedAgentsBedrockSession.resources
                        .map { it.toMutableList() }
                        .takeUnless { it.isMissing() }
                stats = betaManagedAgentsBedrockSession.stats
                status = betaManagedAgentsBedrockSession.status
                title = betaManagedAgentsBedrockSession.title
                type = betaManagedAgentsBedrockSession.type
                updatedAt = betaManagedAgentsBedrockSession.updatedAt
                usage = betaManagedAgentsBedrockSession.usage
                workingDirectory = betaManagedAgentsBedrockSession.workingDirectory
                executionIdentity = betaManagedAgentsBedrockSession.executionIdentity
                additionalProperties =
                    betaManagedAgentsBedrockSession.additionalProperties.toMutableMap()
            }

        /** Unique identifier of the session. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The session's copy of its agent. */
        fun agent(agent: BetaManagedAgentsBedrockSessionAgent) = agent(JsonField.of(agent))

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed
         * [BetaManagedAgentsBedrockSessionAgent] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<BetaManagedAgentsBedrockSessionAgent>) = apply {
            this.agent = agent
        }

        /** When the session was archived. Null if not archived. */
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

        /**
         * The session's enforced spend ceiling, or null when no budget is set. The field can also
         * be absent: read that as no budget.
         */
        fun budget(budget: BetaManagedAgentsBudgetLimit?) = budget(JsonField.ofNullable(budget))

        /** Alias for calling [Builder.budget] with `budget.orElse(null)`. */
        fun budget(budget: Optional<BetaManagedAgentsBudgetLimit>) = budget(budget.getOrNull())

        /**
         * Sets [Builder.budget] to an arbitrary JSON value.
         *
         * You should usually call [Builder.budget] with a well-typed [BetaManagedAgentsBudgetLimit]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun budget(budget: JsonField<BetaManagedAgentsBudgetLimit>) = apply { this.budget = budget }

        /**
         * Alias for calling [budget] with the following:
         * ```java
         * BetaManagedAgentsBudgetLimit.builder()
         *     .maxListCost(maxListCost)
         *     .build()
         * ```
         */
        fun limitBudget(maxListCost: BetaMonetaryAmount) =
            budget(BetaManagedAgentsBudgetLimit.builder().maxListCost(maxListCost).build())

        /** When the session was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The caller that created the session. Null when no creator was recorded. */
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

        /** ARN of the sandbox where the session's built-in tools run. */
        fun environmentId(environmentId: String) = environmentId(JsonField.of(environmentId))

        /**
         * Sets [Builder.environmentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.environmentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun environmentId(environmentId: JsonField<String>) = apply {
            this.environmentId = environmentId
        }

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

        /**
         * Per-outcome evaluation state. Amazon Bedrock does not support outcomes, so the list is
         * empty unless the session already holds one.
         */
        fun outcomeEvaluations(
            outcomeEvaluations: List<BetaManagedAgentsOutcomeEvaluationResource>
        ) = outcomeEvaluations(JsonField.of(outcomeEvaluations))

        /**
         * Sets [Builder.outcomeEvaluations] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outcomeEvaluations] with a well-typed
         * `List<BetaManagedAgentsOutcomeEvaluationResource>` value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun outcomeEvaluations(
            outcomeEvaluations: JsonField<List<BetaManagedAgentsOutcomeEvaluationResource>>
        ) = apply { this.outcomeEvaluations = outcomeEvaluations.map { it.toMutableList() } }

        /**
         * Adds a single [BetaManagedAgentsOutcomeEvaluationResource] to [outcomeEvaluations].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOutcomeEvaluation(outcomeEvaluation: BetaManagedAgentsOutcomeEvaluationResource) =
            apply {
                outcomeEvaluations =
                    (outcomeEvaluations ?: JsonField.of(mutableListOf())).also {
                        checkKnown("outcomeEvaluations", it).add(outcomeEvaluation)
                    }
            }

        /**
         * ARN of the session itself, not of an IAM role. It never changes. Null for a session that
         * was created without one.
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

        /**
         * Resources of the session's sandbox. They cannot be changed after the session is created.
         */
        fun resources(resources: List<BetaManagedAgentsBedrockSessionResource>) =
            resources(JsonField.of(resources))

        /**
         * Sets [Builder.resources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resources] with a well-typed
         * `List<BetaManagedAgentsBedrockSessionResource>` value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun resources(resources: JsonField<List<BetaManagedAgentsBedrockSessionResource>>) = apply {
            this.resources = resources.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockSessionResource] to [resources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addResource(resource: BetaManagedAgentsBedrockSessionResource) = apply {
            resources =
                (resources ?: JsonField.of(mutableListOf())).also {
                    checkKnown("resources", it).add(resource)
                }
        }

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionResource.ofMemoryStore(memoryStore)`.
         */
        fun addResource(memoryStore: BetaManagedAgentsBedrockMemoryStoreResource) =
            addResource(BetaManagedAgentsBedrockSessionResource.ofMemoryStore(memoryStore))

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionResource.ofS3Mount(s3Mount)`.
         */
        fun addResource(s3Mount: BetaManagedAgentsS3MountResource) =
            addResource(BetaManagedAgentsBedrockSessionResource.ofS3Mount(s3Mount))

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionResource.ofS3Object(s3Object)`.
         */
        fun addResource(s3Object: BetaManagedAgentsS3ObjectResource) =
            addResource(BetaManagedAgentsBedrockSessionResource.ofS3Object(s3Object))

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionResource.ofSandboxPath(sandboxPath)`.
         */
        fun addResource(sandboxPath: BetaManagedAgentsSandboxPathResource) =
            addResource(BetaManagedAgentsBedrockSessionResource.ofSandboxPath(sandboxPath))

        /** Timing statistics for the session. */
        fun stats(stats: BetaManagedAgentsSessionStats) = stats(JsonField.of(stats))

        /**
         * Sets [Builder.stats] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stats] with a well-typed [BetaManagedAgentsSessionStats]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun stats(stats: JsonField<BetaManagedAgentsSessionStats>) = apply { this.stats = stats }

        /** Current status of the session. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /** Human-readable session title. Null until set. */
        fun title(title: String?) = title(JsonField.ofNullable(title))

        /** Alias for calling [Builder.title] with `title.orElse(null)`. */
        fun title(title: Optional<String>) = title(title.getOrNull())

        /**
         * Sets [Builder.title] to an arbitrary JSON value.
         *
         * You should usually call [Builder.title] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun title(title: JsonField<String>) = apply { this.title = title }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("session")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** When the session was last updated. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /** Cumulative token usage for the session. */
        fun usage(usage: BetaManagedAgentsSessionUsage) = usage(JsonField.of(usage))

        /**
         * Sets [Builder.usage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.usage] with a well-typed [BetaManagedAgentsSessionUsage]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun usage(usage: JsonField<BetaManagedAgentsSessionUsage>) = apply { this.usage = usage }

        /** Absolute path in the sandbox where the session's built-in tools start. */
        fun workingDirectory(workingDirectory: String) =
            workingDirectory(JsonField.of(workingDirectory))

        /**
         * Sets [Builder.workingDirectory] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workingDirectory] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun workingDirectory(workingDirectory: JsonField<String>) = apply {
            this.workingDirectory = workingDirectory
        }

        /**
         * The IAM role that the session runs as, as an object: `{"type": "aws_role", "role_arn":
         * "<role ARN>"}`. The role is set when the session is created and does not change. It is
         * not the execution role of the sandbox that `environment_id` names. This field is null
         * only for a session that was stored with no role, which no request can create.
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockSession].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .agent()
         * .archivedAt()
         * .budget()
         * .createdAt()
         * .createdBy()
         * .environmentId()
         * .metadata()
         * .outcomeEvaluations()
         * .resourceArn()
         * .resources()
         * .stats()
         * .status()
         * .title()
         * .updatedAt()
         * .usage()
         * .workingDirectory()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockSession =
            BetaManagedAgentsBedrockSession(
                checkRequired("id", id),
                checkRequired("agent", agent),
                checkRequired("archivedAt", archivedAt),
                checkRequired("budget", budget),
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("environmentId", environmentId),
                checkRequired("metadata", metadata),
                checkRequired("outcomeEvaluations", outcomeEvaluations).map { it.toImmutable() },
                checkRequired("resourceArn", resourceArn),
                checkRequired("resources", resources).map { it.toImmutable() },
                checkRequired("stats", stats),
                checkRequired("status", status),
                checkRequired("title", title),
                type,
                checkRequired("updatedAt", updatedAt),
                checkRequired("usage", usage),
                checkRequired("workingDirectory", workingDirectory),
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
    fun validate(): BetaManagedAgentsBedrockSession = apply {
        if (validated) {
            return@apply
        }

        id()
        agent().validate()
        archivedAt()
        budget().ifPresent { it.validate() }
        createdAt()
        createdBy().ifPresent { it.validate() }
        environmentId()
        metadata().validate()
        outcomeEvaluations().forEach { it.validate() }
        resourceArn()
        resources().forEach { it.validate() }
        stats().validate()
        status().validate()
        title()
        _type().let {
            if (it != JsonValue.from("session")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        updatedAt()
        usage().validate()
        workingDirectory()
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
            (agent.asKnown().getOrNull()?.validity() ?: 0) +
            (if (archivedAt.asKnown().isPresent) 1 else 0) +
            (budget.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (createdBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (environmentId.asKnown().isPresent) 1 else 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            (outcomeEvaluations.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (resourceArn.asKnown().isPresent) 1 else 0) +
            (resources.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (stats.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (title.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("session")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (usage.asKnown().getOrNull()?.validity() ?: 0) +
            (if (workingDirectory.asKnown().isPresent) 1 else 0) +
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

    /** Current status of the session. */
    class Status private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            /** Transient error occurred, retrying automatically. */
            @JvmField val RESCHEDULING = Status(JsonField.of("rescheduling"))

            /** Agent is actively executing. */
            @JvmField val RUNNING = Status(JsonField.of("running"))

            /**
             * Agent is waiting for input, including user messages or tool confirmations. Sessions
             * start in idle.
             */
            @JvmField val IDLE = Status(JsonField.of("idle"))

            /** Session has ended, either due to an error or completion. */
            @JvmField val TERMINATED = Status(JsonField.of("terminated"))

            @JvmStatic
            fun of(value: String): Status =
                // Intern known values so `==` works
                when (value) {
                    "rescheduling" -> RESCHEDULING
                    "running" -> RUNNING
                    "idle" -> IDLE
                    "terminated" -> TERMINATED
                    else -> Status(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Status =
                value.asString().getOrNull()?.let { of(it) } ?: Status(value)
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            /** Transient error occurred, retrying automatically. */
            RESCHEDULING,
            /** Agent is actively executing. */
            RUNNING,
            /**
             * Agent is waiting for input, including user messages or tool confirmations. Sessions
             * start in idle.
             */
            IDLE,
            /** Session has ended, either due to an error or completion. */
            TERMINATED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            /** Transient error occurred, retrying automatically. */
            RESCHEDULING,
            /** Agent is actively executing. */
            RUNNING,
            /**
             * Agent is waiting for input, including user messages or tool confirmations. Sessions
             * start in idle.
             */
            IDLE,
            /** Session has ended, either due to an error or completion. */
            TERMINATED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                RESCHEDULING -> Value.RESCHEDULING
                RUNNING -> Value.RUNNING
                IDLE -> Value.IDLE
                TERMINATED -> Value.TERMINATED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                RESCHEDULING -> Known.RESCHEDULING
                RUNNING -> Known.RUNNING
                IDLE -> Known.IDLE
                TERMINATED -> Known.TERMINATED
                else -> throw AnthropicInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                AnthropicInvalidDataException("Value is not a String")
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
        fun validate(): Status = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockSession &&
            id == other.id &&
            agent == other.agent &&
            archivedAt == other.archivedAt &&
            budget == other.budget &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            environmentId == other.environmentId &&
            metadata == other.metadata &&
            outcomeEvaluations == other.outcomeEvaluations &&
            resourceArn == other.resourceArn &&
            resources == other.resources &&
            stats == other.stats &&
            status == other.status &&
            title == other.title &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            usage == other.usage &&
            workingDirectory == other.workingDirectory &&
            executionIdentity == other.executionIdentity &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            agent,
            archivedAt,
            budget,
            createdAt,
            createdBy,
            environmentId,
            metadata,
            outcomeEvaluations,
            resourceArn,
            resources,
            stats,
            status,
            title,
            type,
            updatedAt,
            usage,
            workingDirectory,
            executionIdentity,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockSession{id=$id, agent=$agent, archivedAt=$archivedAt, budget=$budget, createdAt=$createdAt, createdBy=$createdBy, environmentId=$environmentId, metadata=$metadata, outcomeEvaluations=$outcomeEvaluations, resourceArn=$resourceArn, resources=$resources, stats=$stats, status=$status, title=$title, type=$type, updatedAt=$updatedAt, usage=$usage, workingDirectory=$workingDirectory, executionIdentity=$executionIdentity, additionalProperties=$additionalProperties}"
}

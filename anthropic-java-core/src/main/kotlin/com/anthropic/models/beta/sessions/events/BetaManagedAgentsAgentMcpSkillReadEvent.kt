package com.anthropic.models.beta.sessions.events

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Event emitted when the agent asks to read one file of a skill from an MCP server. */
class BetaManagedAgentsAgentMcpSkillReadEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val evaluatedPermission: JsonField<BetaManagedAgentsAgentEvaluatedPermission>,
    private val evaluation: JsonField<BetaManagedAgentsAgentToolEvaluation>,
    private val mcpServerName: JsonField<String>,
    private val path: JsonField<String>,
    private val processedAt: JsonField<OffsetDateTime>,
    private val sessionThreadId: JsonField<String>,
    private val skillDescription: JsonField<String>,
    private val skillName: JsonField<String>,
    private val skillUri: JsonField<String>,
    private val skillVersion: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("evaluated_permission")
        @ExcludeMissing
        evaluatedPermission: JsonField<BetaManagedAgentsAgentEvaluatedPermission> =
            JsonMissing.of(),
        @JsonProperty("evaluation")
        @ExcludeMissing
        evaluation: JsonField<BetaManagedAgentsAgentToolEvaluation> = JsonMissing.of(),
        @JsonProperty("mcp_server_name")
        @ExcludeMissing
        mcpServerName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("session_thread_id")
        @ExcludeMissing
        sessionThreadId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skill_description")
        @ExcludeMissing
        skillDescription: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skill_name") @ExcludeMissing skillName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skill_uri") @ExcludeMissing skillUri: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skill_version")
        @ExcludeMissing
        skillVersion: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(
        id,
        evaluatedPermission,
        evaluation,
        mcpServerName,
        path,
        processedAt,
        sessionThreadId,
        skillDescription,
        skillName,
        skillUri,
        skillVersion,
        type,
        mutableMapOf(),
    )

    /**
     * Unique identifier for this event.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The result of the permission check for this read. If the result is `ask`, the agent will wait
     * for a `user.mcp_skill_confirmation` event.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun evaluatedPermission(): BetaManagedAgentsAgentEvaluatedPermission =
        evaluatedPermission.getRequired("evaluated_permission")

    /**
     * The permission policy or earlier confirmation that produced `evaluated_permission`. Null when
     * the read was denied before any policy applied.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun evaluation(): Optional<BetaManagedAgentsAgentToolEvaluation> =
        evaluation.getOptional("evaluation")

    /**
     * Name of the MCP server providing the skill.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mcpServerName(): String = mcpServerName.getRequired("mcp_server_name")

    /**
     * Path of the file to read, relative to the directory that contains `SKILL.md`. The file can be
     * `SKILL.md` itself or a supporting file.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun path(): String = path.getRequired("path")

    /**
     * Timestamp when this event was processed.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun processedAt(): OffsetDateTime = processedAt.getRequired("processed_at")

    /**
     * The subagent's thread, when this event was cross-posted to the primary thread's stream to ask
     * for confirmation. Null on a thread's own events.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sessionThreadId(): Optional<String> = sessionThreadId.getOptional("session_thread_id")

    /**
     * Skill description provided by the MCP server. This field is null if the server hasn't listed
     * the skill.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun skillDescription(): Optional<String> = skillDescription.getOptional("skill_description")

    /**
     * Skill name provided by the MCP server. Multiple skills can have the same name. This field is
     * null if the server hasn't listed the skill.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun skillName(): Optional<String> = skillName.getOptional("skill_name")

    /**
     * URI of the skill's `SKILL.md`, which identifies the skill on its server.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun skillUri(): String = skillUri.getRequired("skill_uri")

    /**
     * Opaque value that changes when any file in the skill changes. The agent will only receive
     * content from this version. This field is null if the version isn't known yet, such as when
     * the MCP server hasn't listed the skill.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun skillVersion(): Optional<String> = skillVersion.getOptional("skill_version")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("agent.mcp_skill_read")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [evaluatedPermission].
     *
     * Unlike [evaluatedPermission], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("evaluated_permission")
    @ExcludeMissing
    fun _evaluatedPermission(): JsonField<BetaManagedAgentsAgentEvaluatedPermission> =
        evaluatedPermission

    /**
     * Returns the raw JSON value of [evaluation].
     *
     * Unlike [evaluation], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("evaluation")
    @ExcludeMissing
    fun _evaluation(): JsonField<BetaManagedAgentsAgentToolEvaluation> = evaluation

    /**
     * Returns the raw JSON value of [mcpServerName].
     *
     * Unlike [mcpServerName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mcp_server_name")
    @ExcludeMissing
    fun _mcpServerName(): JsonField<String> = mcpServerName

    /**
     * Returns the raw JSON value of [path].
     *
     * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

    /**
     * Returns the raw JSON value of [processedAt].
     *
     * Unlike [processedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("processed_at")
    @ExcludeMissing
    fun _processedAt(): JsonField<OffsetDateTime> = processedAt

    /**
     * Returns the raw JSON value of [sessionThreadId].
     *
     * Unlike [sessionThreadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("session_thread_id")
    @ExcludeMissing
    fun _sessionThreadId(): JsonField<String> = sessionThreadId

    /**
     * Returns the raw JSON value of [skillDescription].
     *
     * Unlike [skillDescription], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("skill_description")
    @ExcludeMissing
    fun _skillDescription(): JsonField<String> = skillDescription

    /**
     * Returns the raw JSON value of [skillName].
     *
     * Unlike [skillName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skill_name") @ExcludeMissing fun _skillName(): JsonField<String> = skillName

    /**
     * Returns the raw JSON value of [skillUri].
     *
     * Unlike [skillUri], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skill_uri") @ExcludeMissing fun _skillUri(): JsonField<String> = skillUri

    /**
     * Returns the raw JSON value of [skillVersion].
     *
     * Unlike [skillVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skill_version")
    @ExcludeMissing
    fun _skillVersion(): JsonField<String> = skillVersion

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
         * [BetaManagedAgentsAgentMcpSkillReadEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .evaluatedPermission()
         * .evaluation()
         * .mcpServerName()
         * .path()
         * .processedAt()
         * .sessionThreadId()
         * .skillDescription()
         * .skillName()
         * .skillUri()
         * .skillVersion()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsAgentMcpSkillReadEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var evaluatedPermission: JsonField<BetaManagedAgentsAgentEvaluatedPermission>? =
            null
        private var evaluation: JsonField<BetaManagedAgentsAgentToolEvaluation>? = null
        private var mcpServerName: JsonField<String>? = null
        private var path: JsonField<String>? = null
        private var processedAt: JsonField<OffsetDateTime>? = null
        private var sessionThreadId: JsonField<String>? = null
        private var skillDescription: JsonField<String>? = null
        private var skillName: JsonField<String>? = null
        private var skillUri: JsonField<String>? = null
        private var skillVersion: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("agent.mcp_skill_read")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsAgentMcpSkillReadEvent: BetaManagedAgentsAgentMcpSkillReadEvent
        ) = apply {
            id = betaManagedAgentsAgentMcpSkillReadEvent.id
            evaluatedPermission = betaManagedAgentsAgentMcpSkillReadEvent.evaluatedPermission
            evaluation = betaManagedAgentsAgentMcpSkillReadEvent.evaluation
            mcpServerName = betaManagedAgentsAgentMcpSkillReadEvent.mcpServerName
            path = betaManagedAgentsAgentMcpSkillReadEvent.path
            processedAt = betaManagedAgentsAgentMcpSkillReadEvent.processedAt
            sessionThreadId = betaManagedAgentsAgentMcpSkillReadEvent.sessionThreadId
            skillDescription = betaManagedAgentsAgentMcpSkillReadEvent.skillDescription
            skillName = betaManagedAgentsAgentMcpSkillReadEvent.skillName
            skillUri = betaManagedAgentsAgentMcpSkillReadEvent.skillUri
            skillVersion = betaManagedAgentsAgentMcpSkillReadEvent.skillVersion
            type = betaManagedAgentsAgentMcpSkillReadEvent.type
            additionalProperties =
                betaManagedAgentsAgentMcpSkillReadEvent.additionalProperties.toMutableMap()
        }

        /** Unique identifier for this event. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * The result of the permission check for this read. If the result is `ask`, the agent will
         * wait for a `user.mcp_skill_confirmation` event.
         */
        fun evaluatedPermission(evaluatedPermission: BetaManagedAgentsAgentEvaluatedPermission) =
            evaluatedPermission(JsonField.of(evaluatedPermission))

        /**
         * Sets [Builder.evaluatedPermission] to an arbitrary JSON value.
         *
         * You should usually call [Builder.evaluatedPermission] with a well-typed
         * [BetaManagedAgentsAgentEvaluatedPermission] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun evaluatedPermission(
            evaluatedPermission: JsonField<BetaManagedAgentsAgentEvaluatedPermission>
        ) = apply { this.evaluatedPermission = evaluatedPermission }

        /**
         * The permission policy or earlier confirmation that produced `evaluated_permission`. Null
         * when the read was denied before any policy applied.
         */
        fun evaluation(evaluation: BetaManagedAgentsAgentToolEvaluation?) =
            evaluation(JsonField.ofNullable(evaluation))

        /** Alias for calling [Builder.evaluation] with `evaluation.orElse(null)`. */
        fun evaluation(evaluation: Optional<BetaManagedAgentsAgentToolEvaluation>) =
            evaluation(evaluation.getOrNull())

        /**
         * Sets [Builder.evaluation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.evaluation] with a well-typed
         * [BetaManagedAgentsAgentToolEvaluation] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun evaluation(evaluation: JsonField<BetaManagedAgentsAgentToolEvaluation>) = apply {
            this.evaluation = evaluation
        }

        /**
         * Alias for calling [evaluation] with
         * `BetaManagedAgentsAgentToolEvaluation.ofAlwaysAllow(alwaysAllow)`.
         */
        fun evaluation(alwaysAllow: BetaManagedAgentsAgentToolEvaluationAlwaysAllow) =
            evaluation(BetaManagedAgentsAgentToolEvaluation.ofAlwaysAllow(alwaysAllow))

        /**
         * Alias for calling [evaluation] with
         * `BetaManagedAgentsAgentToolEvaluation.ofAlwaysAsk(alwaysAsk)`.
         */
        fun evaluation(alwaysAsk: BetaManagedAgentsAgentToolEvaluationAlwaysAsk) =
            evaluation(BetaManagedAgentsAgentToolEvaluation.ofAlwaysAsk(alwaysAsk))

        /**
         * Alias for calling [evaluation] with `BetaManagedAgentsAgentToolEvaluation.ofAuto(auto)`.
         */
        fun evaluation(auto: BetaManagedAgentsAgentToolEvaluationAuto) =
            evaluation(BetaManagedAgentsAgentToolEvaluation.ofAuto(auto))

        /**
         * Alias for calling [evaluation] with the following:
         * ```java
         * BetaManagedAgentsAgentToolEvaluationAuto.builder()
         *     .evaluatedPermission(evaluatedPermission)
         *     .build()
         * ```
         */
        fun autoEvaluation(evaluatedPermission: BetaManagedAgentsAgentAutoEvaluatedPermission) =
            evaluation(
                BetaManagedAgentsAgentToolEvaluationAuto.builder()
                    .evaluatedPermission(evaluatedPermission)
                    .build()
            )

        /**
         * Alias for calling [autoEvaluation] with
         * `BetaManagedAgentsAgentAutoEvaluatedPermission.ofAllow(allow)`.
         */
        fun autoEvaluation(allow: BetaManagedAgentsAgentAutoEvaluatedPermissionAllow) =
            autoEvaluation(BetaManagedAgentsAgentAutoEvaluatedPermission.ofAllow(allow))

        /**
         * Alias for calling [autoEvaluation] with
         * `BetaManagedAgentsAgentAutoEvaluatedPermission.ofAsk(ask)`.
         */
        fun autoEvaluation(ask: BetaManagedAgentsAgentAutoEvaluatedPermissionAsk) =
            autoEvaluation(BetaManagedAgentsAgentAutoEvaluatedPermission.ofAsk(ask))

        /**
         * Alias for calling [autoEvaluation] with the following:
         * ```java
         * BetaManagedAgentsAgentAutoEvaluatedPermissionAsk.builder()
         *     .reasonCode(reasonCode)
         *     .build()
         * ```
         */
        fun askAutoEvaluation(reasonCode: String) =
            autoEvaluation(
                BetaManagedAgentsAgentAutoEvaluatedPermissionAsk.builder()
                    .reasonCode(reasonCode)
                    .build()
            )

        /**
         * Alias for calling [autoEvaluation] with
         * `BetaManagedAgentsAgentAutoEvaluatedPermission.ofDeny(deny)`.
         */
        fun autoEvaluation(deny: BetaManagedAgentsAgentAutoEvaluatedPermissionDeny) =
            autoEvaluation(BetaManagedAgentsAgentAutoEvaluatedPermission.ofDeny(deny))

        /**
         * Alias for calling [autoEvaluation] with the following:
         * ```java
         * BetaManagedAgentsAgentAutoEvaluatedPermissionDeny.builder()
         *     .reasonCode(reasonCode)
         *     .build()
         * ```
         */
        fun denyAutoEvaluation(reasonCode: String) =
            autoEvaluation(
                BetaManagedAgentsAgentAutoEvaluatedPermissionDeny.builder()
                    .reasonCode(reasonCode)
                    .build()
            )

        /**
         * Alias for calling [evaluation] with
         * `BetaManagedAgentsAgentToolEvaluation.ofPreviouslyConfirmed(previouslyConfirmed)`.
         */
        fun evaluation(
            previouslyConfirmed: BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed
        ) =
            evaluation(
                BetaManagedAgentsAgentToolEvaluation.ofPreviouslyConfirmed(previouslyConfirmed)
            )

        /**
         * Alias for calling [evaluation] with the following:
         * ```java
         * BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed.builder()
         *     .confirmationId(confirmationId)
         *     .build()
         * ```
         */
        fun previouslyConfirmedEvaluation(confirmationId: String) =
            evaluation(
                BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed.builder()
                    .confirmationId(confirmationId)
                    .build()
            )

        /**
         * Alias for calling [evaluation] with
         * `BetaManagedAgentsAgentToolEvaluation.ofAskOnce(askOnce)`.
         */
        fun evaluation(askOnce: BetaManagedAgentsAgentToolEvaluationAskOnce) =
            evaluation(BetaManagedAgentsAgentToolEvaluation.ofAskOnce(askOnce))

        /** Name of the MCP server providing the skill. */
        fun mcpServerName(mcpServerName: String) = mcpServerName(JsonField.of(mcpServerName))

        /**
         * Sets [Builder.mcpServerName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpServerName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun mcpServerName(mcpServerName: JsonField<String>) = apply {
            this.mcpServerName = mcpServerName
        }

        /**
         * Path of the file to read, relative to the directory that contains `SKILL.md`. The file
         * can be `SKILL.md` itself or a supporting file.
         */
        fun path(path: String) = path(JsonField.of(path))

        /**
         * Sets [Builder.path] to an arbitrary JSON value.
         *
         * You should usually call [Builder.path] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun path(path: JsonField<String>) = apply { this.path = path }

        /** Timestamp when this event was processed. */
        fun processedAt(processedAt: OffsetDateTime) = processedAt(JsonField.of(processedAt))

        /**
         * Sets [Builder.processedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.processedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun processedAt(processedAt: JsonField<OffsetDateTime>) = apply {
            this.processedAt = processedAt
        }

        /**
         * The subagent's thread, when this event was cross-posted to the primary thread's stream to
         * ask for confirmation. Null on a thread's own events.
         */
        fun sessionThreadId(sessionThreadId: String?) =
            sessionThreadId(JsonField.ofNullable(sessionThreadId))

        /** Alias for calling [Builder.sessionThreadId] with `sessionThreadId.orElse(null)`. */
        fun sessionThreadId(sessionThreadId: Optional<String>) =
            sessionThreadId(sessionThreadId.getOrNull())

        /**
         * Sets [Builder.sessionThreadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionThreadId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sessionThreadId(sessionThreadId: JsonField<String>) = apply {
            this.sessionThreadId = sessionThreadId
        }

        /**
         * Skill description provided by the MCP server. This field is null if the server hasn't
         * listed the skill.
         */
        fun skillDescription(skillDescription: String?) =
            skillDescription(JsonField.ofNullable(skillDescription))

        /** Alias for calling [Builder.skillDescription] with `skillDescription.orElse(null)`. */
        fun skillDescription(skillDescription: Optional<String>) =
            skillDescription(skillDescription.getOrNull())

        /**
         * Sets [Builder.skillDescription] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skillDescription] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun skillDescription(skillDescription: JsonField<String>) = apply {
            this.skillDescription = skillDescription
        }

        /**
         * Skill name provided by the MCP server. Multiple skills can have the same name. This field
         * is null if the server hasn't listed the skill.
         */
        fun skillName(skillName: String?) = skillName(JsonField.ofNullable(skillName))

        /** Alias for calling [Builder.skillName] with `skillName.orElse(null)`. */
        fun skillName(skillName: Optional<String>) = skillName(skillName.getOrNull())

        /**
         * Sets [Builder.skillName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skillName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun skillName(skillName: JsonField<String>) = apply { this.skillName = skillName }

        /** URI of the skill's `SKILL.md`, which identifies the skill on its server. */
        fun skillUri(skillUri: String) = skillUri(JsonField.of(skillUri))

        /**
         * Sets [Builder.skillUri] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skillUri] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun skillUri(skillUri: JsonField<String>) = apply { this.skillUri = skillUri }

        /**
         * Opaque value that changes when any file in the skill changes. The agent will only receive
         * content from this version. This field is null if the version isn't known yet, such as
         * when the MCP server hasn't listed the skill.
         */
        fun skillVersion(skillVersion: String?) = skillVersion(JsonField.ofNullable(skillVersion))

        /** Alias for calling [Builder.skillVersion] with `skillVersion.orElse(null)`. */
        fun skillVersion(skillVersion: Optional<String>) = skillVersion(skillVersion.getOrNull())

        /**
         * Sets [Builder.skillVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skillVersion] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun skillVersion(skillVersion: JsonField<String>) = apply {
            this.skillVersion = skillVersion
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("agent.mcp_skill_read")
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
         * Returns an immutable instance of [BetaManagedAgentsAgentMcpSkillReadEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .evaluatedPermission()
         * .evaluation()
         * .mcpServerName()
         * .path()
         * .processedAt()
         * .sessionThreadId()
         * .skillDescription()
         * .skillName()
         * .skillUri()
         * .skillVersion()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsAgentMcpSkillReadEvent =
            BetaManagedAgentsAgentMcpSkillReadEvent(
                checkRequired("id", id),
                checkRequired("evaluatedPermission", evaluatedPermission),
                checkRequired("evaluation", evaluation),
                checkRequired("mcpServerName", mcpServerName),
                checkRequired("path", path),
                checkRequired("processedAt", processedAt),
                checkRequired("sessionThreadId", sessionThreadId),
                checkRequired("skillDescription", skillDescription),
                checkRequired("skillName", skillName),
                checkRequired("skillUri", skillUri),
                checkRequired("skillVersion", skillVersion),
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
    fun validate(): BetaManagedAgentsAgentMcpSkillReadEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        evaluatedPermission().validate()
        evaluation().ifPresent { it.validate() }
        mcpServerName()
        path()
        processedAt()
        sessionThreadId()
        skillDescription()
        skillName()
        skillUri()
        skillVersion()
        _type().let {
            if (it != JsonValue.from("agent.mcp_skill_read")) {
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (evaluatedPermission.asKnown().getOrNull()?.validity() ?: 0) +
            (evaluation.asKnown().getOrNull()?.validity() ?: 0) +
            (if (mcpServerName.asKnown().isPresent) 1 else 0) +
            (if (path.asKnown().isPresent) 1 else 0) +
            (if (processedAt.asKnown().isPresent) 1 else 0) +
            (if (sessionThreadId.asKnown().isPresent) 1 else 0) +
            (if (skillDescription.asKnown().isPresent) 1 else 0) +
            (if (skillName.asKnown().isPresent) 1 else 0) +
            (if (skillUri.asKnown().isPresent) 1 else 0) +
            (if (skillVersion.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("agent.mcp_skill_read")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsAgentMcpSkillReadEvent &&
            id == other.id &&
            evaluatedPermission == other.evaluatedPermission &&
            evaluation == other.evaluation &&
            mcpServerName == other.mcpServerName &&
            path == other.path &&
            processedAt == other.processedAt &&
            sessionThreadId == other.sessionThreadId &&
            skillDescription == other.skillDescription &&
            skillName == other.skillName &&
            skillUri == other.skillUri &&
            skillVersion == other.skillVersion &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            evaluatedPermission,
            evaluation,
            mcpServerName,
            path,
            processedAt,
            sessionThreadId,
            skillDescription,
            skillName,
            skillUri,
            skillVersion,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsAgentMcpSkillReadEvent{id=$id, evaluatedPermission=$evaluatedPermission, evaluation=$evaluation, mcpServerName=$mcpServerName, path=$path, processedAt=$processedAt, sessionThreadId=$sessionThreadId, skillDescription=$skillDescription, skillName=$skillName, skillUri=$skillUri, skillVersion=$skillVersion, type=$type, additionalProperties=$additionalProperties}"
}

package com.anthropic.models.beta.sessions.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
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

/**
 * Event emitted when the agent calls a custom tool. When `evaluated_permission` is present, act on
 * it as soon as this event arrives, without waiting for `session.status_idle`: on `allow`, run the
 * tool and send `user.custom_tool_result`; on `ask`, send `user.tool_confirmation`; on `deny`, do
 * not run the tool. The session stays `running` while it has other work to do, so an idle event for
 * this call can come much later, or never. When `evaluated_permission` is absent, no decision is
 * shown and the server may have refused the call: run it only once a `session.status_idle` lists
 * its id in `stop_reason.event_ids`, even if that takes a long time or never happens. In either
 * case, the server can close a call before the client answers it, for example at an interrupt: a
 * result for this event's id that the client did not send then appears on the thread that made the
 * call. The call is then over: do not start the tool, stop it if it is running, and send nothing
 * more for this id.
 */
class BetaManagedAgentsAgentCustomToolUseEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val input: JsonField<Input>,
    private val name: JsonField<String>,
    private val processedAt: JsonField<OffsetDateTime>,
    private val type: JsonValue,
    private val evaluatedPermission: JsonField<BetaManagedAgentsAgentEvaluatedPermission>,
    private val evaluation: JsonField<BetaManagedAgentsAgentToolEvaluation>,
    private val sessionThreadId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("input") @ExcludeMissing input: JsonField<Input> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("evaluated_permission")
        @ExcludeMissing
        evaluatedPermission: JsonField<BetaManagedAgentsAgentEvaluatedPermission> =
            JsonMissing.of(),
        @JsonProperty("evaluation")
        @ExcludeMissing
        evaluation: JsonField<BetaManagedAgentsAgentToolEvaluation> = JsonMissing.of(),
        @JsonProperty("session_thread_id")
        @ExcludeMissing
        sessionThreadId: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        input,
        name,
        processedAt,
        type,
        evaluatedPermission,
        evaluation,
        sessionThreadId,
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
     * Input parameters for the tool call.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun input(): Input = input.getRequired("input")

    /**
     * Name of the custom tool being called.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Timestamp when this tool use was processed.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun processedAt(): OffsetDateTime = processedAt.getRequired("processed_at")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("agent.custom_tool_use")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * The server's permission decision for this call. allow: the call waits for the client to run
     * the tool and send `user.custom_tool_result`. ask: the call waits for a
     * `user.tool_confirmation` naming this event's id; if the client allows the call, it then runs
     * the tool and sends `user.custom_tool_result` for the same id, and no new
     * `agent.custom_tool_use` event comes for it. deny: the call is not for the client to run; the
     * server closes it with an error result itself, and any result the client sends for this id has
     * no effect. Can be absent, for example on events recorded before custom tools carried a
     * permission policy. An absent value is not a decision, and the server may have refused the
     * call: run such a call only once a `session.status_idle` lists its id in
     * `stop_reason.event_ids`. If `evaluated_permission` is present, do not wait for an idle event.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun evaluatedPermission(): Optional<BetaManagedAgentsAgentEvaluatedPermission> =
        evaluatedPermission.getOptional("evaluated_permission")

    /**
     * Which resolved permission_policy produced evaluated_permission: always_allow, always_ask, or
     * auto (with the server's per-invocation judgement). Absent when evaluated_permission is
     * absent, and when the server refused the call before any policy applied (for example, the tool
     * was removed from the session); such a refusal has evaluated_permission deny.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun evaluation(): Optional<BetaManagedAgentsAgentToolEvaluation> =
        evaluation.getOptional("evaluation")

    /**
     * When set, this event was cross-posted from a subagent's thread to surface its custom tool use
     * on the primary thread's stream. Empty on the thread's own events. Informational only: the
     * server routes the matching `user.custom_tool_result` by `custom_tool_use_id`, so clients do
     * not send it back.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sessionThreadId(): Optional<String> = sessionThreadId.getOptional("session_thread_id")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [input].
     *
     * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<Input> = input

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [processedAt].
     *
     * Unlike [processedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("processed_at")
    @ExcludeMissing
    fun _processedAt(): JsonField<OffsetDateTime> = processedAt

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
     * Returns the raw JSON value of [sessionThreadId].
     *
     * Unlike [sessionThreadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("session_thread_id")
    @ExcludeMissing
    fun _sessionThreadId(): JsonField<String> = sessionThreadId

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
         * [BetaManagedAgentsAgentCustomToolUseEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .input()
         * .name()
         * .processedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsAgentCustomToolUseEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var input: JsonField<Input>? = null
        private var name: JsonField<String>? = null
        private var processedAt: JsonField<OffsetDateTime>? = null
        private var type: JsonValue = JsonValue.from("agent.custom_tool_use")
        private var evaluatedPermission: JsonField<BetaManagedAgentsAgentEvaluatedPermission> =
            JsonMissing.of()
        private var evaluation: JsonField<BetaManagedAgentsAgentToolEvaluation> = JsonMissing.of()
        private var sessionThreadId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsAgentCustomToolUseEvent: BetaManagedAgentsAgentCustomToolUseEvent
        ) = apply {
            id = betaManagedAgentsAgentCustomToolUseEvent.id
            input = betaManagedAgentsAgentCustomToolUseEvent.input
            name = betaManagedAgentsAgentCustomToolUseEvent.name
            processedAt = betaManagedAgentsAgentCustomToolUseEvent.processedAt
            type = betaManagedAgentsAgentCustomToolUseEvent.type
            evaluatedPermission = betaManagedAgentsAgentCustomToolUseEvent.evaluatedPermission
            evaluation = betaManagedAgentsAgentCustomToolUseEvent.evaluation
            sessionThreadId = betaManagedAgentsAgentCustomToolUseEvent.sessionThreadId
            additionalProperties =
                betaManagedAgentsAgentCustomToolUseEvent.additionalProperties.toMutableMap()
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

        /** Input parameters for the tool call. */
        fun input(input: Input) = input(JsonField.of(input))

        /**
         * Sets [Builder.input] to an arbitrary JSON value.
         *
         * You should usually call [Builder.input] with a well-typed [Input] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun input(input: JsonField<Input>) = apply { this.input = input }

        /** Name of the custom tool being called. */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** Timestamp when this tool use was processed. */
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
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("agent.custom_tool_use")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * The server's permission decision for this call. allow: the call waits for the client to
         * run the tool and send `user.custom_tool_result`. ask: the call waits for a
         * `user.tool_confirmation` naming this event's id; if the client allows the call, it then
         * runs the tool and sends `user.custom_tool_result` for the same id, and no new
         * `agent.custom_tool_use` event comes for it. deny: the call is not for the client to run;
         * the server closes it with an error result itself, and any result the client sends for
         * this id has no effect. Can be absent, for example on events recorded before custom tools
         * carried a permission policy. An absent value is not a decision, and the server may have
         * refused the call: run such a call only once a `session.status_idle` lists its id in
         * `stop_reason.event_ids`. If `evaluated_permission` is present, do not wait for an idle
         * event.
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
         * Which resolved permission_policy produced evaluated_permission: always_allow, always_ask,
         * or auto (with the server's per-invocation judgement). Absent when evaluated_permission is
         * absent, and when the server refused the call before any policy applied (for example, the
         * tool was removed from the session); such a refusal has evaluated_permission deny.
         */
        fun evaluation(evaluation: BetaManagedAgentsAgentToolEvaluation) =
            evaluation(JsonField.of(evaluation))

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

        /**
         * When set, this event was cross-posted from a subagent's thread to surface its custom tool
         * use on the primary thread's stream. Empty on the thread's own events. Informational only:
         * the server routes the matching `user.custom_tool_result` by `custom_tool_use_id`, so
         * clients do not send it back.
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
         * Returns an immutable instance of [BetaManagedAgentsAgentCustomToolUseEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .input()
         * .name()
         * .processedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsAgentCustomToolUseEvent =
            BetaManagedAgentsAgentCustomToolUseEvent(
                checkRequired("id", id),
                checkRequired("input", input),
                checkRequired("name", name),
                checkRequired("processedAt", processedAt),
                type,
                evaluatedPermission,
                evaluation,
                sessionThreadId,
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
    fun validate(): BetaManagedAgentsAgentCustomToolUseEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        input().validate()
        name()
        processedAt()
        _type().let {
            if (it != JsonValue.from("agent.custom_tool_use")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        evaluatedPermission().ifPresent { it.validate() }
        evaluation().ifPresent { it.validate() }
        sessionThreadId()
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
            (input.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (processedAt.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("agent.custom_tool_use")) 1 else 0 } +
            (evaluatedPermission.asKnown().getOrNull()?.validity() ?: 0) +
            (evaluation.asKnown().getOrNull()?.validity() ?: 0) +
            (if (sessionThreadId.asKnown().isPresent) 1 else 0)

    /** Input parameters for the tool call. */
    class Input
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

            /** Returns a mutable builder for constructing an instance of [Input]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Input]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(input: Input) = apply {
                additionalProperties = input.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Input].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Input = Input(additionalProperties.toImmutable())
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
        fun validate(): Input = apply {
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

            return other is Input && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Input{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsAgentCustomToolUseEvent &&
            id == other.id &&
            input == other.input &&
            name == other.name &&
            processedAt == other.processedAt &&
            type == other.type &&
            evaluatedPermission == other.evaluatedPermission &&
            evaluation == other.evaluation &&
            sessionThreadId == other.sessionThreadId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            input,
            name,
            processedAt,
            type,
            evaluatedPermission,
            evaluation,
            sessionThreadId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsAgentCustomToolUseEvent{id=$id, input=$input, name=$name, processedAt=$processedAt, type=$type, evaluatedPermission=$evaluatedPermission, evaluation=$evaluation, sessionThreadId=$sessionThreadId, additionalProperties=$additionalProperties}"
}

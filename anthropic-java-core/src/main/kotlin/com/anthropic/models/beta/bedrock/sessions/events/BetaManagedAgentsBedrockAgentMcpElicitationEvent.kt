package com.anthropic.models.beta.bedrock.sessions.events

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

/**
 * An MCP server needs a person to act before it can finish a tool call, for example to sign in or
 * give consent at a link. MCP calls this an elicitation. The person is the one who signed in
 * through an identity provider and created the session: the `person_actor` in the session's
 * `created_by`. The service sends this event only on a session that a person created and whose
 * agent names a gateway that takes the person's token. On any other session, for example one whose
 * `created_by` is a `role_actor`, a tool call whose MCP server asks ends with an error result.
 *
 * Show the request to the person, then send a `user.mcp_elicitation_response` event. Until then, or
 * until a `user.interrupt` reaches the thread, the call waits. Such an interrupt ends the tool call
 * with an error result, and the service applies no answer after it. The wait has no default answer
 * and no time limit, but you can answer only while the session accepts events: a terminated or
 * archived session accepts none. If the person needs a new link, send `accept`. A new link comes
 * only if the MCP server asks again.
 *
 * Act on this event when it arrives. Do not wait for `session.status_idle`, which comes only when
 * every thread is idle. The `session.thread_status_idle` event of the waiting thread has
 * `stop_reason.type` `requires_action`, and its `stop_reason.event_ids` holds this event's id.
 */
class BetaManagedAgentsBedrockAgentMcpElicitationEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val mcpServerName: JsonField<String>,
    private val mcpToolUseId: JsonField<String>,
    private val processedAt: JsonField<OffsetDateTime>,
    private val request: JsonField<BetaManagedAgentsBedrockMcpElicitationRequest>,
    private val sessionThreadId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("mcp_server_name")
        @ExcludeMissing
        mcpServerName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("mcp_tool_use_id")
        @ExcludeMissing
        mcpToolUseId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("request")
        @ExcludeMissing
        request: JsonField<BetaManagedAgentsBedrockMcpElicitationRequest> = JsonMissing.of(),
        @JsonProperty("session_thread_id")
        @ExcludeMissing
        sessionThreadId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(
        id,
        mcpServerName,
        mcpToolUseId,
        processedAt,
        request,
        sessionThreadId,
        type,
        mutableMapOf(),
    )

    /**
     * Identifier for this event. A child thread's event has two copies, one in each stream, with
     * the same id. A `user.mcp_elicitation_response` names it in `mcp_elicitation_id`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Name of the MCP server that asks. It is the same name as on the `agent.mcp_tool_use` event of
     * the waiting call, and it names an entry of `mcp_servers` on the agent whose thread made the
     * call.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mcpServerName(): String = mcpServerName.getRequired("mcp_server_name")

    /**
     * The id of the `agent.mcp_tool_use` event of the waiting call. That event has the tool's name.
     * If a child thread made the call, that event may be in the child thread's stream and not in
     * the primary thread's stream. On the primary thread's copy of this event, `session_thread_id`
     * names that thread.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mcpToolUseId(): String = mcpToolUseId.getRequired("mcp_tool_use_id")

    /**
     * Timestamp when this event was processed.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun processedAt(): OffsetDateTime = processedAt.getRequired("processed_at")

    /**
     * What the MCP server asks the person to do.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun request(): BetaManagedAgentsBedrockMcpElicitationRequest = request.getRequired("request")

    /**
     * The id of the child thread that made the call. It has a value only on the copy of this event
     * in the primary thread's stream. Null on the child thread's own stream, and when the primary
     * thread made the call. Both copies have the same `id`, so answer once.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sessionThreadId(): Optional<String> = sessionThreadId.getOptional("session_thread_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("agent.mcp_elicitation")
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
     * Returns the raw JSON value of [mcpServerName].
     *
     * Unlike [mcpServerName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mcp_server_name")
    @ExcludeMissing
    fun _mcpServerName(): JsonField<String> = mcpServerName

    /**
     * Returns the raw JSON value of [mcpToolUseId].
     *
     * Unlike [mcpToolUseId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mcp_tool_use_id")
    @ExcludeMissing
    fun _mcpToolUseId(): JsonField<String> = mcpToolUseId

    /**
     * Returns the raw JSON value of [processedAt].
     *
     * Unlike [processedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("processed_at")
    @ExcludeMissing
    fun _processedAt(): JsonField<OffsetDateTime> = processedAt

    /**
     * Returns the raw JSON value of [request].
     *
     * Unlike [request], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("request")
    @ExcludeMissing
    fun _request(): JsonField<BetaManagedAgentsBedrockMcpElicitationRequest> = request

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
         * [BetaManagedAgentsBedrockAgentMcpElicitationEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .mcpServerName()
         * .mcpToolUseId()
         * .processedAt()
         * .request()
         * .sessionThreadId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockAgentMcpElicitationEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var mcpServerName: JsonField<String>? = null
        private var mcpToolUseId: JsonField<String>? = null
        private var processedAt: JsonField<OffsetDateTime>? = null
        private var request: JsonField<BetaManagedAgentsBedrockMcpElicitationRequest>? = null
        private var sessionThreadId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("agent.mcp_elicitation")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockAgentMcpElicitationEvent:
                BetaManagedAgentsBedrockAgentMcpElicitationEvent
        ) = apply {
            id = betaManagedAgentsBedrockAgentMcpElicitationEvent.id
            mcpServerName = betaManagedAgentsBedrockAgentMcpElicitationEvent.mcpServerName
            mcpToolUseId = betaManagedAgentsBedrockAgentMcpElicitationEvent.mcpToolUseId
            processedAt = betaManagedAgentsBedrockAgentMcpElicitationEvent.processedAt
            request = betaManagedAgentsBedrockAgentMcpElicitationEvent.request
            sessionThreadId = betaManagedAgentsBedrockAgentMcpElicitationEvent.sessionThreadId
            type = betaManagedAgentsBedrockAgentMcpElicitationEvent.type
            additionalProperties =
                betaManagedAgentsBedrockAgentMcpElicitationEvent.additionalProperties.toMutableMap()
        }

        /**
         * Identifier for this event. A child thread's event has two copies, one in each stream,
         * with the same id. A `user.mcp_elicitation_response` names it in `mcp_elicitation_id`.
         */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * Name of the MCP server that asks. It is the same name as on the `agent.mcp_tool_use`
         * event of the waiting call, and it names an entry of `mcp_servers` on the agent whose
         * thread made the call.
         */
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
         * The id of the `agent.mcp_tool_use` event of the waiting call. That event has the tool's
         * name. If a child thread made the call, that event may be in the child thread's stream and
         * not in the primary thread's stream. On the primary thread's copy of this event,
         * `session_thread_id` names that thread.
         */
        fun mcpToolUseId(mcpToolUseId: String) = mcpToolUseId(JsonField.of(mcpToolUseId))

        /**
         * Sets [Builder.mcpToolUseId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpToolUseId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun mcpToolUseId(mcpToolUseId: JsonField<String>) = apply {
            this.mcpToolUseId = mcpToolUseId
        }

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

        /** What the MCP server asks the person to do. */
        fun request(request: BetaManagedAgentsBedrockMcpElicitationRequest) =
            request(JsonField.of(request))

        /**
         * Sets [Builder.request] to an arbitrary JSON value.
         *
         * You should usually call [Builder.request] with a well-typed
         * [BetaManagedAgentsBedrockMcpElicitationRequest] value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun request(request: JsonField<BetaManagedAgentsBedrockMcpElicitationRequest>) = apply {
            this.request = request
        }

        /**
         * Alias for calling [request] with
         * `BetaManagedAgentsBedrockMcpElicitationRequest.ofUrl(url)`.
         */
        fun request(url: BetaManagedAgentsBedrockMcpElicitationUrlRequest) =
            request(BetaManagedAgentsBedrockMcpElicitationRequest.ofUrl(url))

        /**
         * The id of the child thread that made the call. It has a value only on the copy of this
         * event in the primary thread's stream. Null on the child thread's own stream, and when the
         * primary thread made the call. Both copies have the same `id`, so answer once.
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
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("agent.mcp_elicitation")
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockAgentMcpElicitationEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .mcpServerName()
         * .mcpToolUseId()
         * .processedAt()
         * .request()
         * .sessionThreadId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockAgentMcpElicitationEvent =
            BetaManagedAgentsBedrockAgentMcpElicitationEvent(
                checkRequired("id", id),
                checkRequired("mcpServerName", mcpServerName),
                checkRequired("mcpToolUseId", mcpToolUseId),
                checkRequired("processedAt", processedAt),
                checkRequired("request", request),
                checkRequired("sessionThreadId", sessionThreadId),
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
    fun validate(): BetaManagedAgentsBedrockAgentMcpElicitationEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        mcpServerName()
        mcpToolUseId()
        processedAt()
        request().validate()
        sessionThreadId()
        _type().let {
            if (it != JsonValue.from("agent.mcp_elicitation")) {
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
            (if (mcpServerName.asKnown().isPresent) 1 else 0) +
            (if (mcpToolUseId.asKnown().isPresent) 1 else 0) +
            (if (processedAt.asKnown().isPresent) 1 else 0) +
            (request.asKnown().getOrNull()?.validity() ?: 0) +
            (if (sessionThreadId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("agent.mcp_elicitation")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockAgentMcpElicitationEvent &&
            id == other.id &&
            mcpServerName == other.mcpServerName &&
            mcpToolUseId == other.mcpToolUseId &&
            processedAt == other.processedAt &&
            request == other.request &&
            sessionThreadId == other.sessionThreadId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            mcpServerName,
            mcpToolUseId,
            processedAt,
            request,
            sessionThreadId,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockAgentMcpElicitationEvent{id=$id, mcpServerName=$mcpServerName, mcpToolUseId=$mcpToolUseId, processedAt=$processedAt, request=$request, sessionThreadId=$sessionThreadId, type=$type, additionalProperties=$additionalProperties}"
}

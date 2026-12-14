package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsIamUserActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRootUserActor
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
 * An answer to an `agent.mcp_elicitation`, as the service returns it. The event list holds only the
 * answer that the service applied. The response to your send-events request holds this event for
 * every answer, even for an answer that the service did not apply.
 */
class BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val mcpElicitationId: JsonField<String>,
    private val processedAt: JsonField<OffsetDateTime>,
    private val response: JsonField<BetaManagedAgentsBedrockMcpElicitationResponse>,
    private val sentBy: JsonField<BetaManagedAgentsCallerIdentity>,
    private val sessionThreadId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("mcp_elicitation_id")
        @ExcludeMissing
        mcpElicitationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("response")
        @ExcludeMissing
        response: JsonField<BetaManagedAgentsBedrockMcpElicitationResponse> = JsonMissing.of(),
        @JsonProperty("sent_by")
        @ExcludeMissing
        sentBy: JsonField<BetaManagedAgentsCallerIdentity> = JsonMissing.of(),
        @JsonProperty("session_thread_id")
        @ExcludeMissing
        sessionThreadId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(
        id,
        mcpElicitationId,
        processedAt,
        response,
        sentBy,
        sessionThreadId,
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
     * The id of the `agent.mcp_elicitation` event that this answers.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mcpElicitationId(): String = mcpElicitationId.getRequired("mcp_elicitation_id")

    /**
     * Timestamp when the service applied the answer. Null until then, so it is always null in the
     * response to your send-events request.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun processedAt(): Optional<OffsetDateTime> = processedAt.getOptional("processed_at")

    /**
     * The answer. More types can be added: if you read a type that you do not recognize, treat the
     * elicitation as answered.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun response(): BetaManagedAgentsBedrockMcpElicitationResponse =
        response.getRequired("response")

    /**
     * The caller that sent this event. Null when no sender was recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sentBy(): Optional<BetaManagedAgentsCallerIdentity> = sentBy.getOptional("sent_by")

    /**
     * The id of the child thread that waited. Null if the primary thread made the call. It can also
     * be null in the response to your send-events request, for an answer that the service did not
     * apply. This event is in the primary thread's stream.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sessionThreadId(): Optional<String> = sessionThreadId.getOptional("session_thread_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("user.mcp_elicitation_response")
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
     * Returns the raw JSON value of [mcpElicitationId].
     *
     * Unlike [mcpElicitationId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("mcp_elicitation_id")
    @ExcludeMissing
    fun _mcpElicitationId(): JsonField<String> = mcpElicitationId

    /**
     * Returns the raw JSON value of [processedAt].
     *
     * Unlike [processedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("processed_at")
    @ExcludeMissing
    fun _processedAt(): JsonField<OffsetDateTime> = processedAt

    /**
     * Returns the raw JSON value of [response].
     *
     * Unlike [response], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("response")
    @ExcludeMissing
    fun _response(): JsonField<BetaManagedAgentsBedrockMcpElicitationResponse> = response

    /**
     * Returns the raw JSON value of [sentBy].
     *
     * Unlike [sentBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sent_by")
    @ExcludeMissing
    fun _sentBy(): JsonField<BetaManagedAgentsCallerIdentity> = sentBy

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
         * [BetaManagedAgentsBedrockUserMcpElicitationResponseEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .mcpElicitationId()
         * .processedAt()
         * .response()
         * .sentBy()
         * .sessionThreadId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockUserMcpElicitationResponseEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var mcpElicitationId: JsonField<String>? = null
        private var processedAt: JsonField<OffsetDateTime>? = null
        private var response: JsonField<BetaManagedAgentsBedrockMcpElicitationResponse>? = null
        private var sentBy: JsonField<BetaManagedAgentsCallerIdentity>? = null
        private var sessionThreadId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("user.mcp_elicitation_response")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockUserMcpElicitationResponseEvent:
                BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
        ) = apply {
            id = betaManagedAgentsBedrockUserMcpElicitationResponseEvent.id
            mcpElicitationId =
                betaManagedAgentsBedrockUserMcpElicitationResponseEvent.mcpElicitationId
            processedAt = betaManagedAgentsBedrockUserMcpElicitationResponseEvent.processedAt
            response = betaManagedAgentsBedrockUserMcpElicitationResponseEvent.response
            sentBy = betaManagedAgentsBedrockUserMcpElicitationResponseEvent.sentBy
            sessionThreadId =
                betaManagedAgentsBedrockUserMcpElicitationResponseEvent.sessionThreadId
            type = betaManagedAgentsBedrockUserMcpElicitationResponseEvent.type
            additionalProperties =
                betaManagedAgentsBedrockUserMcpElicitationResponseEvent.additionalProperties
                    .toMutableMap()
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

        /** The id of the `agent.mcp_elicitation` event that this answers. */
        fun mcpElicitationId(mcpElicitationId: String) =
            mcpElicitationId(JsonField.of(mcpElicitationId))

        /**
         * Sets [Builder.mcpElicitationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpElicitationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mcpElicitationId(mcpElicitationId: JsonField<String>) = apply {
            this.mcpElicitationId = mcpElicitationId
        }

        /**
         * Timestamp when the service applied the answer. Null until then, so it is always null in
         * the response to your send-events request.
         */
        fun processedAt(processedAt: OffsetDateTime?) =
            processedAt(JsonField.ofNullable(processedAt))

        /** Alias for calling [Builder.processedAt] with `processedAt.orElse(null)`. */
        fun processedAt(processedAt: Optional<OffsetDateTime>) =
            processedAt(processedAt.getOrNull())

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
         * The answer. More types can be added: if you read a type that you do not recognize, treat
         * the elicitation as answered.
         */
        fun response(response: BetaManagedAgentsBedrockMcpElicitationResponse) =
            response(JsonField.of(response))

        /**
         * Sets [Builder.response] to an arbitrary JSON value.
         *
         * You should usually call [Builder.response] with a well-typed
         * [BetaManagedAgentsBedrockMcpElicitationResponse] value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun response(response: JsonField<BetaManagedAgentsBedrockMcpElicitationResponse>) = apply {
            this.response = response
        }

        /**
         * Alias for calling [response] with
         * `BetaManagedAgentsBedrockMcpElicitationResponse.ofAccept(accept)`.
         */
        fun response(accept: BetaManagedAgentsBedrockMcpElicitationAccept) =
            response(BetaManagedAgentsBedrockMcpElicitationResponse.ofAccept(accept))

        /**
         * Alias for calling [response] with
         * `BetaManagedAgentsBedrockMcpElicitationResponse.ofDecline(decline)`.
         */
        fun response(decline: BetaManagedAgentsBedrockMcpElicitationDecline) =
            response(BetaManagedAgentsBedrockMcpElicitationResponse.ofDecline(decline))

        /**
         * Alias for calling [response] with
         * `BetaManagedAgentsBedrockMcpElicitationResponse.ofCancel(cancel)`.
         */
        fun response(cancel: BetaManagedAgentsBedrockMcpElicitationCancel) =
            response(BetaManagedAgentsBedrockMcpElicitationResponse.ofCancel(cancel))

        /** The caller that sent this event. Null when no sender was recorded. */
        fun sentBy(sentBy: BetaManagedAgentsCallerIdentity?) = sentBy(JsonField.ofNullable(sentBy))

        /** Alias for calling [Builder.sentBy] with `sentBy.orElse(null)`. */
        fun sentBy(sentBy: Optional<BetaManagedAgentsCallerIdentity>) = sentBy(sentBy.getOrNull())

        /**
         * Sets [Builder.sentBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sentBy] with a well-typed
         * [BetaManagedAgentsCallerIdentity] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun sentBy(sentBy: JsonField<BetaManagedAgentsCallerIdentity>) = apply {
            this.sentBy = sentBy
        }

        /**
         * Alias for calling [sentBy] with
         * `BetaManagedAgentsCallerIdentity.ofPersonActor(personActor)`.
         */
        fun sentBy(personActor: BetaManagedAgentsPersonActor) =
            sentBy(BetaManagedAgentsCallerIdentity.ofPersonActor(personActor))

        /**
         * Alias for calling [sentBy] with `BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor)`.
         */
        fun sentBy(roleActor: BetaManagedAgentsRoleActor) =
            sentBy(BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor))

        /**
         * Alias for calling [sentBy] with
         * `BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor)`.
         */
        fun sentBy(iamUserActor: BetaManagedAgentsIamUserActor) =
            sentBy(BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor))

        /**
         * Alias for calling [sentBy] with
         * `BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor)`.
         */
        fun sentBy(rootUserActor: BetaManagedAgentsRootUserActor) =
            sentBy(BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor))

        /**
         * Alias for calling [sentBy] with the following:
         * ```java
         * BetaManagedAgentsRootUserActor.builder()
         *     .arn(arn)
         *     .build()
         * ```
         */
        fun rootUserActorSentBy(arn: String) =
            sentBy(BetaManagedAgentsRootUserActor.builder().arn(arn).build())

        /**
         * The id of the child thread that waited. Null if the primary thread made the call. It can
         * also be null in the response to your send-events request, for an answer that the service
         * did not apply. This event is in the primary thread's stream.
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
         * JsonValue.from("user.mcp_elicitation_response")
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
         * Returns an immutable instance of
         * [BetaManagedAgentsBedrockUserMcpElicitationResponseEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .mcpElicitationId()
         * .processedAt()
         * .response()
         * .sentBy()
         * .sessionThreadId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockUserMcpElicitationResponseEvent =
            BetaManagedAgentsBedrockUserMcpElicitationResponseEvent(
                checkRequired("id", id),
                checkRequired("mcpElicitationId", mcpElicitationId),
                checkRequired("processedAt", processedAt),
                checkRequired("response", response),
                checkRequired("sentBy", sentBy),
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
    fun validate(): BetaManagedAgentsBedrockUserMcpElicitationResponseEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        mcpElicitationId()
        processedAt()
        response().validate()
        sentBy().ifPresent { it.validate() }
        sessionThreadId()
        _type().let {
            if (it != JsonValue.from("user.mcp_elicitation_response")) {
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
            (if (mcpElicitationId.asKnown().isPresent) 1 else 0) +
            (if (processedAt.asKnown().isPresent) 1 else 0) +
            (response.asKnown().getOrNull()?.validity() ?: 0) +
            (sentBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (sessionThreadId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("user.mcp_elicitation_response")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockUserMcpElicitationResponseEvent &&
            id == other.id &&
            mcpElicitationId == other.mcpElicitationId &&
            processedAt == other.processedAt &&
            response == other.response &&
            sentBy == other.sentBy &&
            sessionThreadId == other.sessionThreadId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            mcpElicitationId,
            processedAt,
            response,
            sentBy,
            sessionThreadId,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockUserMcpElicitationResponseEvent{id=$id, mcpElicitationId=$mcpElicitationId, processedAt=$processedAt, response=$response, sentBy=$sentBy, sessionThreadId=$sessionThreadId, type=$type, additionalProperties=$additionalProperties}"
}

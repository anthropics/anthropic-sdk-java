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
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/**
 * Parameters for answering an `agent.mcp_elicitation` event. Your application must send it while
 * signed in as the person who created the session. Signing in at the link does not complete a
 * consent: after it, the browser returns to your application, and your application reports that
 * return on a route that AWS defines, with the credentials of whoever is signed in to your
 * application in that browser.
 *
 * Send `accept` after that step, or in the other cases that `accept` lists. Amazon Bedrock can also
 * send `accept` after that step, as the person. A second answer has no effect, so your application
 * can always send its own. Send `decline` if the person says no, and `cancel` if the person leaves
 * without choosing. An answer, an interrupt, an archive or a delete does not disable the link or
 * take back a consent.
 *
 * The service applies only the first answer. A 200 response does not show that the service applied
 * your answer. On a session that accepts events, a repeated answer gets a 200 response, and so does
 * an answer after the call has ended. To find the applied answer, look in the session's event list,
 * not a child thread's, for an event with this `mcp_elicitation_id`. If there is none, the
 * elicitation still waits only if its id is in `stop_reason.event_ids` of the latest status event
 * of a thread that is not `terminated`.
 *
 * A send-events request that holds this event can also hold other `user.mcp_elicitation_response`
 * events and `user.interrupt` events, and fails with a 400 error if it holds any other type. Events
 * apply in the order sent, so an `accept` followed by a `user.interrupt` that reaches the thread
 * makes no tool call. If the service does not support MCP elicitation, a request that holds this
 * event fails with a 400 error.
 */
class BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val mcpElicitationId: JsonField<String>,
    private val response: JsonField<BetaManagedAgentsBedrockMcpElicitationResponse>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("mcp_elicitation_id")
        @ExcludeMissing
        mcpElicitationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("response")
        @ExcludeMissing
        response: JsonField<BetaManagedAgentsBedrockMcpElicitationResponse> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(mcpElicitationId, response, type, mutableMapOf())

    /**
     * The id of the `agent.mcp_elicitation` event to answer. 1-128 characters, starting with
     * `sevt_`. An id that matches no such event in the session fails with a 400 error. When the
     * error has details, `error.details.error_code` is `mcp_elicitation_not_found`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mcpElicitationId(): String = mcpElicitationId.getRequired("mcp_elicitation_id")

    /**
     * The answer, as an object with `type` set to `accept`, `decline` or `cancel`, for example
     * `{"type": "accept"}`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun response(): BetaManagedAgentsBedrockMcpElicitationResponse =
        response.getRequired("response")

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
     * Returns the raw JSON value of [mcpElicitationId].
     *
     * Unlike [mcpElicitationId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("mcp_elicitation_id")
    @ExcludeMissing
    fun _mcpElicitationId(): JsonField<String> = mcpElicitationId

    /**
     * Returns the raw JSON value of [response].
     *
     * Unlike [response], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("response")
    @ExcludeMissing
    fun _response(): JsonField<BetaManagedAgentsBedrockMcpElicitationResponse> = response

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
         * [BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams].
         *
         * The following fields are required:
         * ```java
         * .mcpElicitationId()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams]. */
    class Builder internal constructor() {

        private var mcpElicitationId: JsonField<String>? = null
        private var response: JsonField<BetaManagedAgentsBedrockMcpElicitationResponse>? = null
        private var type: JsonValue = JsonValue.from("user.mcp_elicitation_response")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockUserMcpElicitationResponseEventParams:
                BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams
        ) = apply {
            mcpElicitationId =
                betaManagedAgentsBedrockUserMcpElicitationResponseEventParams.mcpElicitationId
            response = betaManagedAgentsBedrockUserMcpElicitationResponseEventParams.response
            type = betaManagedAgentsBedrockUserMcpElicitationResponseEventParams.type
            additionalProperties =
                betaManagedAgentsBedrockUserMcpElicitationResponseEventParams.additionalProperties
                    .toMutableMap()
        }

        /**
         * The id of the `agent.mcp_elicitation` event to answer. 1-128 characters, starting with
         * `sevt_`. An id that matches no such event in the session fails with a 400 error. When the
         * error has details, `error.details.error_code` is `mcp_elicitation_not_found`.
         */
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
         * The answer, as an object with `type` set to `accept`, `decline` or `cancel`, for example
         * `{"type": "accept"}`.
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
         * [BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .mcpElicitationId()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams =
            BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams(
                checkRequired("mcpElicitationId", mcpElicitationId),
                checkRequired("response", response),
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
    fun validate(): BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams = apply {
        if (validated) {
            return@apply
        }

        mcpElicitationId()
        response().validate()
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
        (if (mcpElicitationId.asKnown().isPresent) 1 else 0) +
            (response.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("user.mcp_elicitation_response")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams &&
            mcpElicitationId == other.mcpElicitationId &&
            response == other.response &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(mcpElicitationId, response, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams{mcpElicitationId=$mcpElicitationId, response=$response, type=$type, additionalProperties=$additionalProperties}"
}

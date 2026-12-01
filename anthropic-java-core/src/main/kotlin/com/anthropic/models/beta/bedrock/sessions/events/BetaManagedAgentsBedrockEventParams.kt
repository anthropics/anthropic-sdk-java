package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemContentBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSystemMessageEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserCustomToolResultEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserInterruptEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserToolConfirmationEventParams
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Union type for event parameters that can be sent to a session on Amazon Bedrock. */
@JsonDeserialize(using = BetaManagedAgentsBedrockEventParams.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsBedrockEventParams.Serializer::class)
class BetaManagedAgentsBedrockEventParams
private constructor(
    private val userMessage: BetaManagedAgentsBedrockUserMessageEventParams? = null,
    private val userInterrupt: BetaManagedAgentsUserInterruptEventParams? = null,
    private val userToolConfirmation: BetaManagedAgentsUserToolConfirmationEventParams? = null,
    private val userCustomToolResult: BetaManagedAgentsUserCustomToolResultEventParams? = null,
    private val systemMessage: BetaManagedAgentsSystemMessageEventParams? = null,
    private val userMcpElicitationResponse:
        BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams? =
        null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            userMessage != null -> Type.USER_MESSAGE
            userInterrupt != null -> Type.USER_INTERRUPT
            userToolConfirmation != null -> Type.USER_TOOL_CONFIRMATION
            userCustomToolResult != null -> Type.USER_CUSTOM_TOOL_RESULT
            systemMessage != null -> Type.SYSTEM_MESSAGE
            userMcpElicitationResponse != null -> Type.USER_MCP_ELICITATION_RESPONSE
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** Parameters for sending a user message to the session. */
    fun userMessage(): Optional<BetaManagedAgentsBedrockUserMessageEventParams> =
        Optional.ofNullable(userMessage)

    /** Parameters for sending an interrupt to pause the agent. */
    fun userInterrupt(): Optional<BetaManagedAgentsUserInterruptEventParams> =
        Optional.ofNullable(userInterrupt)

    /** Parameters for confirming or denying a tool execution request. */
    fun userToolConfirmation(): Optional<BetaManagedAgentsUserToolConfirmationEventParams> =
        Optional.ofNullable(userToolConfirmation)

    /** Parameters for providing the result of a custom tool execution. */
    fun userCustomToolResult(): Optional<BetaManagedAgentsUserCustomToolResultEventParams> =
        Optional.ofNullable(userCustomToolResult)

    /**
     * Privileged context for the accompanying turn and all subsequent turns, appended to the
     * session's system context as a `role: "system"` turn rather than replacing the top-level
     * system prompt. At most one per request: it must be the final event and immediately follow the
     * `user.message`, `user.tool_result`, or `user.custom_tool_result` it accompanies. Only
     * supported on models that accept mid-conversation system messages.
     */
    fun systemMessage(): Optional<BetaManagedAgentsSystemMessageEventParams> =
        Optional.ofNullable(systemMessage)

    /**
     * Parameters for answering an `agent.mcp_elicitation` event. Your application must send it
     * while signed in as the person who created the session. Signing in at the link does not
     * complete a consent: after it, the browser returns to your application, and your application
     * reports that return on a route that AWS defines, with the credentials of whoever is signed in
     * to your application in that browser.
     *
     * Send `accept` after that step, or in the other cases that `accept` lists. Amazon Bedrock can
     * also send `accept` after that step, as the person. A second answer has no effect, so your
     * application can always send its own. Send `decline` if the person says no, and `cancel` if
     * the person leaves without choosing. An answer, an interrupt, an archive or a delete does not
     * disable the link or take back a consent.
     *
     * The service applies only the first answer. A 200 response does not show that the service
     * applied your answer. On a session that accepts events, a repeated answer gets a 200 response,
     * and so does an answer after the call has ended. To find the applied answer, look in the
     * session's event list, not a child thread's, for an event with this `mcp_elicitation_id`. If
     * there is none, the elicitation still waits only if its id is in `stop_reason.event_ids` of
     * the latest status event of a thread that is not `terminated`.
     *
     * A send-events request that holds this event can also hold other
     * `user.mcp_elicitation_response` events and `user.interrupt` events, and fails with a 400
     * error if it holds any other type. Events apply in the order sent, so an `accept` followed by
     * a `user.interrupt` that reaches the thread makes no tool call. If the service does not
     * support MCP elicitation, a request that holds this event fails with a 400 error.
     */
    fun userMcpElicitationResponse():
        Optional<BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams> =
        Optional.ofNullable(userMcpElicitationResponse)

    fun isUserMessage(): Boolean = userMessage != null

    fun isUserInterrupt(): Boolean = userInterrupt != null

    fun isUserToolConfirmation(): Boolean = userToolConfirmation != null

    fun isUserCustomToolResult(): Boolean = userCustomToolResult != null

    fun isSystemMessage(): Boolean = systemMessage != null

    fun isUserMcpElicitationResponse(): Boolean = userMcpElicitationResponse != null

    /** Parameters for sending a user message to the session. */
    fun asUserMessage(): BetaManagedAgentsBedrockUserMessageEventParams =
        userMessage.getOrThrow("userMessage")

    /** Parameters for sending an interrupt to pause the agent. */
    fun asUserInterrupt(): BetaManagedAgentsUserInterruptEventParams =
        userInterrupt.getOrThrow("userInterrupt")

    /** Parameters for confirming or denying a tool execution request. */
    fun asUserToolConfirmation(): BetaManagedAgentsUserToolConfirmationEventParams =
        userToolConfirmation.getOrThrow("userToolConfirmation")

    /** Parameters for providing the result of a custom tool execution. */
    fun asUserCustomToolResult(): BetaManagedAgentsUserCustomToolResultEventParams =
        userCustomToolResult.getOrThrow("userCustomToolResult")

    /**
     * Privileged context for the accompanying turn and all subsequent turns, appended to the
     * session's system context as a `role: "system"` turn rather than replacing the top-level
     * system prompt. At most one per request: it must be the final event and immediately follow the
     * `user.message`, `user.tool_result`, or `user.custom_tool_result` it accompanies. Only
     * supported on models that accept mid-conversation system messages.
     */
    fun asSystemMessage(): BetaManagedAgentsSystemMessageEventParams =
        systemMessage.getOrThrow("systemMessage")

    /**
     * Parameters for answering an `agent.mcp_elicitation` event. Your application must send it
     * while signed in as the person who created the session. Signing in at the link does not
     * complete a consent: after it, the browser returns to your application, and your application
     * reports that return on a route that AWS defines, with the credentials of whoever is signed in
     * to your application in that browser.
     *
     * Send `accept` after that step, or in the other cases that `accept` lists. Amazon Bedrock can
     * also send `accept` after that step, as the person. A second answer has no effect, so your
     * application can always send its own. Send `decline` if the person says no, and `cancel` if
     * the person leaves without choosing. An answer, an interrupt, an archive or a delete does not
     * disable the link or take back a consent.
     *
     * The service applies only the first answer. A 200 response does not show that the service
     * applied your answer. On a session that accepts events, a repeated answer gets a 200 response,
     * and so does an answer after the call has ended. To find the applied answer, look in the
     * session's event list, not a child thread's, for an event with this `mcp_elicitation_id`. If
     * there is none, the elicitation still waits only if its id is in `stop_reason.event_ids` of
     * the latest status event of a thread that is not `terminated`.
     *
     * A send-events request that holds this event can also hold other
     * `user.mcp_elicitation_response` events and `user.interrupt` events, and fails with a 400
     * error if it holds any other type. Events apply in the order sent, so an `accept` followed by
     * a `user.interrupt` that reaches the thread makes no tool call. If the service does not
     * support MCP elicitation, a request that holds this event fails with a 400 error.
     */
    fun asUserMcpElicitationResponse():
        BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams =
        userMcpElicitationResponse.getOrThrow("userMcpElicitationResponse")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.anthropic.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = betaManagedAgentsBedrockEventParams.accept(new BetaManagedAgentsBedrockEventParams.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitUserMessage(BetaManagedAgentsBedrockUserMessageEventParams userMessage) {
     *         return Optional.of(userMessage.toString());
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
     * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            userMessage != null -> visitor.visitUserMessage(userMessage)
            userInterrupt != null -> visitor.visitUserInterrupt(userInterrupt)
            userToolConfirmation != null -> visitor.visitUserToolConfirmation(userToolConfirmation)
            userCustomToolResult != null -> visitor.visitUserCustomToolResult(userCustomToolResult)
            systemMessage != null -> visitor.visitSystemMessage(systemMessage)
            userMcpElicitationResponse != null ->
                visitor.visitUserMcpElicitationResponse(userMcpElicitationResponse)
            else -> visitor.unknown(_json)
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
    fun validate(): BetaManagedAgentsBedrockEventParams = apply {
        if (validated) {
            return@apply
        }

        when {
            userMessage != null -> userMessage.validate()
            userInterrupt != null -> userInterrupt.validate()
            userToolConfirmation != null -> userToolConfirmation.validate()
            userCustomToolResult != null -> userCustomToolResult.validate()
            systemMessage != null -> systemMessage.validate()
            userMcpElicitationResponse != null -> userMcpElicitationResponse.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsBedrockEventParams: $_json"
                )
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
        when {
            userMessage != null -> userMessage.validity()
            userInterrupt != null -> userInterrupt.validity()
            userToolConfirmation != null -> userToolConfirmation.validity()
            userCustomToolResult != null -> userCustomToolResult.validity()
            systemMessage != null -> systemMessage.validity()
            userMcpElicitationResponse != null -> userMcpElicitationResponse.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockEventParams &&
            userMessage == other.userMessage &&
            userInterrupt == other.userInterrupt &&
            userToolConfirmation == other.userToolConfirmation &&
            userCustomToolResult == other.userCustomToolResult &&
            systemMessage == other.systemMessage &&
            userMcpElicitationResponse == other.userMcpElicitationResponse
    }

    override fun hashCode(): Int =
        Objects.hash(
            userMessage,
            userInterrupt,
            userToolConfirmation,
            userCustomToolResult,
            systemMessage,
            userMcpElicitationResponse,
        )

    override fun toString(): String =
        when {
            userMessage != null -> "BetaManagedAgentsBedrockEventParams{userMessage=$userMessage}"
            userInterrupt != null ->
                "BetaManagedAgentsBedrockEventParams{userInterrupt=$userInterrupt}"
            userToolConfirmation != null ->
                "BetaManagedAgentsBedrockEventParams{userToolConfirmation=$userToolConfirmation}"
            userCustomToolResult != null ->
                "BetaManagedAgentsBedrockEventParams{userCustomToolResult=$userCustomToolResult}"
            systemMessage != null ->
                "BetaManagedAgentsBedrockEventParams{systemMessage=$systemMessage}"
            userMcpElicitationResponse != null ->
                "BetaManagedAgentsBedrockEventParams{userMcpElicitationResponse=$userMcpElicitationResponse}"
            _json != null -> "BetaManagedAgentsBedrockEventParams{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsBedrockEventParams")
        }

    companion object {

        /** Parameters for sending a user message to the session. */
        @JvmStatic
        fun ofUserMessage(userMessage: BetaManagedAgentsBedrockUserMessageEventParams) =
            BetaManagedAgentsBedrockEventParams(userMessage = userMessage)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockEventParams] whose
         * [ofUserMessage] variant is built from the given required [content].
         */
        @JvmStatic
        fun ofUserMessage(content: List<BetaManagedAgentsBedrockUserContentBlock>) =
            ofUserMessage(BetaManagedAgentsBedrockUserMessageEventParams.of(content))

        /** Parameters for sending an interrupt to pause the agent. */
        @JvmStatic
        fun ofUserInterrupt(userInterrupt: BetaManagedAgentsUserInterruptEventParams) =
            BetaManagedAgentsBedrockEventParams(userInterrupt = userInterrupt)

        /** Parameters for confirming or denying a tool execution request. */
        @JvmStatic
        fun ofUserToolConfirmation(
            userToolConfirmation: BetaManagedAgentsUserToolConfirmationEventParams
        ) = BetaManagedAgentsBedrockEventParams(userToolConfirmation = userToolConfirmation)

        /** Parameters for providing the result of a custom tool execution. */
        @JvmStatic
        fun ofUserCustomToolResult(
            userCustomToolResult: BetaManagedAgentsUserCustomToolResultEventParams
        ) = BetaManagedAgentsBedrockEventParams(userCustomToolResult = userCustomToolResult)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockEventParams] whose
         * [ofUserCustomToolResult] variant is built from the given required [customToolUseId].
         */
        @JvmStatic
        fun ofUserCustomToolResult(customToolUseId: String) =
            ofUserCustomToolResult(
                BetaManagedAgentsUserCustomToolResultEventParams.of(customToolUseId)
            )

        /**
         * Privileged context for the accompanying turn and all subsequent turns, appended to the
         * session's system context as a `role: "system"` turn rather than replacing the top-level
         * system prompt. At most one per request: it must be the final event and immediately follow
         * the `user.message`, `user.tool_result`, or `user.custom_tool_result` it accompanies. Only
         * supported on models that accept mid-conversation system messages.
         */
        @JvmStatic
        fun ofSystemMessage(systemMessage: BetaManagedAgentsSystemMessageEventParams) =
            BetaManagedAgentsBedrockEventParams(systemMessage = systemMessage)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockEventParams] whose
         * [ofSystemMessage] variant is built from the given required [content].
         */
        @JvmStatic
        fun ofSystemMessage(content: List<BetaManagedAgentsSystemContentBlock>) =
            ofSystemMessage(BetaManagedAgentsSystemMessageEventParams.of(content))

        /**
         * Parameters for answering an `agent.mcp_elicitation` event. Your application must send it
         * while signed in as the person who created the session. Signing in at the link does not
         * complete a consent: after it, the browser returns to your application, and your
         * application reports that return on a route that AWS defines, with the credentials of
         * whoever is signed in to your application in that browser.
         *
         * Send `accept` after that step, or in the other cases that `accept` lists. Amazon Bedrock
         * can also send `accept` after that step, as the person. A second answer has no effect, so
         * your application can always send its own. Send `decline` if the person says no, and
         * `cancel` if the person leaves without choosing. An answer, an interrupt, an archive or a
         * delete does not disable the link or take back a consent.
         *
         * The service applies only the first answer. A 200 response does not show that the service
         * applied your answer. On a session that accepts events, a repeated answer gets a 200
         * response, and so does an answer after the call has ended. To find the applied answer,
         * look in the session's event list, not a child thread's, for an event with this
         * `mcp_elicitation_id`. If there is none, the elicitation still waits only if its id is in
         * `stop_reason.event_ids` of the latest status event of a thread that is not `terminated`.
         *
         * A send-events request that holds this event can also hold other
         * `user.mcp_elicitation_response` events and `user.interrupt` events, and fails with a 400
         * error if it holds any other type. Events apply in the order sent, so an `accept` followed
         * by a `user.interrupt` that reaches the thread makes no tool call. If the service does not
         * support MCP elicitation, a request that holds this event fails with a 400 error.
         */
        @JvmStatic
        fun ofUserMcpElicitationResponse(
            userMcpElicitationResponse:
                BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams
        ) =
            BetaManagedAgentsBedrockEventParams(
                userMcpElicitationResponse = userMcpElicitationResponse
            )
    }

    /**
     * An interface that defines how to map each variant of [BetaManagedAgentsBedrockEventParams] to
     * a value of type [T].
     */
    interface Visitor<out T> {

        /** Parameters for sending a user message to the session. */
        fun visitUserMessage(userMessage: BetaManagedAgentsBedrockUserMessageEventParams): T

        /** Parameters for sending an interrupt to pause the agent. */
        fun visitUserInterrupt(userInterrupt: BetaManagedAgentsUserInterruptEventParams): T

        /** Parameters for confirming or denying a tool execution request. */
        fun visitUserToolConfirmation(
            userToolConfirmation: BetaManagedAgentsUserToolConfirmationEventParams
        ): T

        /** Parameters for providing the result of a custom tool execution. */
        fun visitUserCustomToolResult(
            userCustomToolResult: BetaManagedAgentsUserCustomToolResultEventParams
        ): T

        /**
         * Privileged context for the accompanying turn and all subsequent turns, appended to the
         * session's system context as a `role: "system"` turn rather than replacing the top-level
         * system prompt. At most one per request: it must be the final event and immediately follow
         * the `user.message`, `user.tool_result`, or `user.custom_tool_result` it accompanies. Only
         * supported on models that accept mid-conversation system messages.
         */
        fun visitSystemMessage(systemMessage: BetaManagedAgentsSystemMessageEventParams): T

        /**
         * Parameters for answering an `agent.mcp_elicitation` event. Your application must send it
         * while signed in as the person who created the session. Signing in at the link does not
         * complete a consent: after it, the browser returns to your application, and your
         * application reports that return on a route that AWS defines, with the credentials of
         * whoever is signed in to your application in that browser.
         *
         * Send `accept` after that step, or in the other cases that `accept` lists. Amazon Bedrock
         * can also send `accept` after that step, as the person. A second answer has no effect, so
         * your application can always send its own. Send `decline` if the person says no, and
         * `cancel` if the person leaves without choosing. An answer, an interrupt, an archive or a
         * delete does not disable the link or take back a consent.
         *
         * The service applies only the first answer. A 200 response does not show that the service
         * applied your answer. On a session that accepts events, a repeated answer gets a 200
         * response, and so does an answer after the call has ended. To find the applied answer,
         * look in the session's event list, not a child thread's, for an event with this
         * `mcp_elicitation_id`. If there is none, the elicitation still waits only if its id is in
         * `stop_reason.event_ids` of the latest status event of a thread that is not `terminated`.
         *
         * A send-events request that holds this event can also hold other
         * `user.mcp_elicitation_response` events and `user.interrupt` events, and fails with a 400
         * error if it holds any other type. Events apply in the order sent, so an `accept` followed
         * by a `user.interrupt` that reaches the thread makes no tool call. If the service does not
         * support MCP elicitation, a request that holds this event fails with a 400 error.
         */
        fun visitUserMcpElicitationResponse(
            userMcpElicitationResponse:
                BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams
        ): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsBedrockEventParams] to a value of type [T].
         *
         * An instance of [BetaManagedAgentsBedrockEventParams] can contain an unknown variant if it
         * was deserialized from data that doesn't match any known variant. For example, if the SDK
         * is on an older version than the API, then the API may respond with new variants that the
         * SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsBedrockEventParams: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsBedrockEventParams>(
            BetaManagedAgentsBedrockEventParams::class
        ) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaManagedAgentsBedrockEventParams {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "user.message" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockUserMessageEventParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockEventParams(userMessage = it, _json = json)
                        } ?: BetaManagedAgentsBedrockEventParams(_json = json)
                }
                "user.interrupt" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsUserInterruptEventParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockEventParams(userInterrupt = it, _json = json)
                        } ?: BetaManagedAgentsBedrockEventParams(_json = json)
                }
                "user.tool_confirmation" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsUserToolConfirmationEventParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockEventParams(
                                userToolConfirmation = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockEventParams(_json = json)
                }
                "user.custom_tool_result" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsUserCustomToolResultEventParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockEventParams(
                                userCustomToolResult = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockEventParams(_json = json)
                }
                "system.message" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSystemMessageEventParams>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockEventParams(systemMessage = it, _json = json)
                        } ?: BetaManagedAgentsBedrockEventParams(_json = json)
                }
                "user.mcp_elicitation_response" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<
                                BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams
                            >(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockEventParams(
                                userMcpElicitationResponse = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockEventParams(_json = json)
                }
            }

            return BetaManagedAgentsBedrockEventParams(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsBedrockEventParams>(
            BetaManagedAgentsBedrockEventParams::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsBedrockEventParams,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.userMessage != null -> generator.writeObject(value.userMessage)
                value.userInterrupt != null -> generator.writeObject(value.userInterrupt)
                value.userToolConfirmation != null ->
                    generator.writeObject(value.userToolConfirmation)
                value.userCustomToolResult != null ->
                    generator.writeObject(value.userCustomToolResult)
                value.systemMessage != null -> generator.writeObject(value.systemMessage)
                value.userMcpElicitationResponse != null ->
                    generator.writeObject(value.userMcpElicitationResponse)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaManagedAgentsBedrockEventParams")
            }
        }
    }

    class Type private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val USER_MESSAGE = Type(JsonField.of("user.message"))

            @JvmField val USER_INTERRUPT = Type(JsonField.of("user.interrupt"))

            @JvmField val USER_TOOL_CONFIRMATION = Type(JsonField.of("user.tool_confirmation"))

            @JvmField val USER_CUSTOM_TOOL_RESULT = Type(JsonField.of("user.custom_tool_result"))

            @JvmField val SYSTEM_MESSAGE = Type(JsonField.of("system.message"))

            @JvmField
            val USER_MCP_ELICITATION_RESPONSE = Type(JsonField.of("user.mcp_elicitation_response"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "user.message" -> USER_MESSAGE
                    "user.interrupt" -> USER_INTERRUPT
                    "user.tool_confirmation" -> USER_TOOL_CONFIRMATION
                    "user.custom_tool_result" -> USER_CUSTOM_TOOL_RESULT
                    "system.message" -> SYSTEM_MESSAGE
                    "user.mcp_elicitation_response" -> USER_MCP_ELICITATION_RESPONSE
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            USER_MESSAGE,
            USER_INTERRUPT,
            USER_TOOL_CONFIRMATION,
            USER_CUSTOM_TOOL_RESULT,
            SYSTEM_MESSAGE,
            USER_MCP_ELICITATION_RESPONSE,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            USER_MESSAGE,
            USER_INTERRUPT,
            USER_TOOL_CONFIRMATION,
            USER_CUSTOM_TOOL_RESULT,
            SYSTEM_MESSAGE,
            USER_MCP_ELICITATION_RESPONSE,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                USER_MESSAGE -> Value.USER_MESSAGE
                USER_INTERRUPT -> Value.USER_INTERRUPT
                USER_TOOL_CONFIRMATION -> Value.USER_TOOL_CONFIRMATION
                USER_CUSTOM_TOOL_RESULT -> Value.USER_CUSTOM_TOOL_RESULT
                SYSTEM_MESSAGE -> Value.SYSTEM_MESSAGE
                USER_MCP_ELICITATION_RESPONSE -> Value.USER_MCP_ELICITATION_RESPONSE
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
                USER_MESSAGE -> Known.USER_MESSAGE
                USER_INTERRUPT -> Known.USER_INTERRUPT
                USER_TOOL_CONFIRMATION -> Known.USER_TOOL_CONFIRMATION
                USER_CUSTOM_TOOL_RESULT -> Known.USER_CUSTOM_TOOL_RESULT
                SYSTEM_MESSAGE -> Known.SYSTEM_MESSAGE
                USER_MCP_ELICITATION_RESPONSE -> Known.USER_MCP_ELICITATION_RESPONSE
                else -> throw AnthropicInvalidDataException("Unknown Type: $value")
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
        fun validate(): Type = apply {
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }
}

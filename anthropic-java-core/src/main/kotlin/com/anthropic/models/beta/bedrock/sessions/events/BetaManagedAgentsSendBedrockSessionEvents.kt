package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSystemMessageEvent
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/** Events that were successfully sent to the session. */
class BetaManagedAgentsSendBedrockSessionEvents
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<BetaManagedAgentsBedrockInputEvent>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data")
        @ExcludeMissing
        data: JsonField<List<BetaManagedAgentsBedrockInputEvent>> = JsonMissing.of()
    ) : this(data, mutableMapOf())

    /**
     * Sent events
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<BetaManagedAgentsBedrockInputEvent> = data.getRequired("data")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data")
    @ExcludeMissing
    fun _data(): JsonField<List<BetaManagedAgentsBedrockInputEvent>> = data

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
         * [BetaManagedAgentsSendBedrockSessionEvents].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaManagedAgentsSendBedrockSessionEvents] with the
         * required [data] set to the given value.
         */
        @JvmStatic
        fun of(data: List<BetaManagedAgentsBedrockInputEvent>) = builder().data(data).build()
    }

    /** A builder for [BetaManagedAgentsSendBedrockSessionEvents]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<BetaManagedAgentsBedrockInputEvent>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsSendBedrockSessionEvents: BetaManagedAgentsSendBedrockSessionEvents
        ) = apply {
            data =
                betaManagedAgentsSendBedrockSessionEvents.data
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            additionalProperties =
                betaManagedAgentsSendBedrockSessionEvents.additionalProperties.toMutableMap()
        }

        /** Sent events */
        fun data(data: List<BetaManagedAgentsBedrockInputEvent>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed
         * `List<BetaManagedAgentsBedrockInputEvent>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<BetaManagedAgentsBedrockInputEvent>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockInputEvent] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: BetaManagedAgentsBedrockInputEvent) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockInputEvent.ofUserMessage(userMessage)`.
         */
        fun addData(userMessage: BetaManagedAgentsBedrockUserMessageEvent) =
            addData(BetaManagedAgentsBedrockInputEvent.ofUserMessage(userMessage))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockInputEvent.ofUserInterrupt(userInterrupt)`.
         */
        fun addData(userInterrupt: BetaManagedAgentsBedrockUserInterruptEvent) =
            addData(BetaManagedAgentsBedrockInputEvent.ofUserInterrupt(userInterrupt))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockInputEvent.ofUserToolConfirmation(userToolConfirmation)`.
         */
        fun addData(userToolConfirmation: BetaManagedAgentsBedrockUserToolConfirmationEvent) =
            addData(BetaManagedAgentsBedrockInputEvent.ofUserToolConfirmation(userToolConfirmation))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockInputEvent.ofUserCustomToolResult(userCustomToolResult)`.
         */
        fun addData(userCustomToolResult: BetaManagedAgentsBedrockUserCustomToolResultEvent) =
            addData(BetaManagedAgentsBedrockInputEvent.ofUserCustomToolResult(userCustomToolResult))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockInputEvent.ofSystemMessage(systemMessage)`.
         */
        fun addData(systemMessage: BetaManagedAgentsBedrockSystemMessageEvent) =
            addData(BetaManagedAgentsBedrockInputEvent.ofSystemMessage(systemMessage))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockInputEvent.ofUserMcpElicitationResponse(userMcpElicitationResponse)`.
         */
        fun addData(
            userMcpElicitationResponse: BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
        ) =
            addData(
                BetaManagedAgentsBedrockInputEvent.ofUserMcpElicitationResponse(
                    userMcpElicitationResponse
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
         * Returns an immutable instance of [BetaManagedAgentsSendBedrockSessionEvents].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsSendBedrockSessionEvents =
            BetaManagedAgentsSendBedrockSessionEvents(
                checkRequired("data", data).map { it.toImmutable() },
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
    fun validate(): BetaManagedAgentsSendBedrockSessionEvents = apply {
        if (validated) {
            return@apply
        }

        data().forEach { it.validate() }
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsSendBedrockSessionEvents &&
            data == other.data &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsSendBedrockSessionEvents{data=$data, additionalProperties=$additionalProperties}"
}

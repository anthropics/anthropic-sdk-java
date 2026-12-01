package com.anthropic.models.beta.bedrock.agents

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

/** MCP server connection through an Amazon Bedrock AgentCore gateway. */
class BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val gatewayArn: JsonField<String>,
    private val name: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("gateway_arn")
        @ExcludeMissing
        gatewayArn: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(gatewayArn, name, type, mutableMapOf())

    /**
     * ARN of the gateway. Each server of an agent names a different gateway.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun gatewayArn(): String = gatewayArn.getRequired("gateway_arn")

    /**
     * Unique name for this server, referenced by mcp_toolset configurations. 1-255 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("aws_agentcore_gateway")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [gatewayArn].
     *
     * Unlike [gatewayArn], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("gateway_arn") @ExcludeMissing fun _gatewayArn(): JsonField<String> = gatewayArn

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
         * [BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams].
         *
         * The following fields are required:
         * ```java
         * .gatewayArn()
         * .name()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams]. */
    class Builder internal constructor() {

        private var gatewayArn: JsonField<String>? = null
        private var name: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("aws_agentcore_gateway")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsAwsAgentCoreGatewayMcpServerParams:
                BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
        ) = apply {
            gatewayArn = betaManagedAgentsAwsAgentCoreGatewayMcpServerParams.gatewayArn
            name = betaManagedAgentsAwsAgentCoreGatewayMcpServerParams.name
            type = betaManagedAgentsAwsAgentCoreGatewayMcpServerParams.type
            additionalProperties =
                betaManagedAgentsAwsAgentCoreGatewayMcpServerParams.additionalProperties
                    .toMutableMap()
        }

        /** ARN of the gateway. Each server of an agent names a different gateway. */
        fun gatewayArn(gatewayArn: String) = gatewayArn(JsonField.of(gatewayArn))

        /**
         * Sets [Builder.gatewayArn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.gatewayArn] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun gatewayArn(gatewayArn: JsonField<String>) = apply { this.gatewayArn = gatewayArn }

        /**
         * Unique name for this server, referenced by mcp_toolset configurations. 1-255 characters.
         */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("aws_agentcore_gateway")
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
         * Returns an immutable instance of [BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .gatewayArn()
         * .name()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams =
            BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams(
                checkRequired("gatewayArn", gatewayArn),
                checkRequired("name", name),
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
    fun validate(): BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams = apply {
        if (validated) {
            return@apply
        }

        gatewayArn()
        name()
        _type().let {
            if (it != JsonValue.from("aws_agentcore_gateway")) {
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
        (if (gatewayArn.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("aws_agentcore_gateway")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams &&
            gatewayArn == other.gatewayArn &&
            name == other.name &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(gatewayArn, name, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams{gatewayArn=$gatewayArn, name=$name, type=$type, additionalProperties=$additionalProperties}"
}

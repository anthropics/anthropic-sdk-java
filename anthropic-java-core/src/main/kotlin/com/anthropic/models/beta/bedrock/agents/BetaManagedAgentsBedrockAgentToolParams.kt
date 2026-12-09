package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomToolParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolsetParams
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

/**
 * Union type for tool configurations in the tools array of an agent on Amazon Bedrock.
 *
 * Amazon Bedrock does not support the `web_fetch` and `web_search` tools, so
 * `agent_toolset_20260401` holds only `bash`, `read`, `write`, `edit`, `glob` and `grep`. A request
 * fails with a 400 error if a `configs` entry of an `agent_toolset_20260401` tool names `web_fetch`
 * or `web_search`, even with `enabled: false`.
 */
@JsonDeserialize(using = BetaManagedAgentsBedrockAgentToolParams.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsBedrockAgentToolParams.Serializer::class)
class BetaManagedAgentsBedrockAgentToolParams
private constructor(
    private val agentToolset20260401: BetaManagedAgentsAgentToolset20260401Params? = null,
    private val mcpToolset: BetaManagedAgentsMcpToolsetParams? = null,
    private val custom: BetaManagedAgentsCustomToolParams? = null,
    private val memoryToolset20261030: BetaManagedAgentsMemoryToolset20261030Params? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            agentToolset20260401 != null -> Type.AGENT_TOOLSET_20260401
            mcpToolset != null -> Type.MCP_TOOLSET
            custom != null -> Type.CUSTOM
            memoryToolset20261030 != null -> Type.MEMORY_TOOLSET_20261030
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /**
     * Configuration for built-in agent tools. Use this to enable or disable groups of tools
     * available to the agent.
     */
    fun agentToolset20260401(): Optional<BetaManagedAgentsAgentToolset20260401Params> =
        Optional.ofNullable(agentToolset20260401)

    /** Configuration for tools from an MCP server defined in `mcp_servers`. */
    fun mcpToolset(): Optional<BetaManagedAgentsMcpToolsetParams> = Optional.ofNullable(mcpToolset)

    /**
     * A custom tool that the API client runs rather than the agent. Calls reach the client as
     * `agent.custom_tool_use` events, and each event says what the client does next. The tool's
     * `permission_policy` sets how the server decides each call: it allows the call
     * (`always_allow`), asks for a `user.tool_confirmation` first (`always_ask`), or judges each
     * call and can allow it, ask or refuse it (`auto`).
     */
    fun custom(): Optional<BetaManagedAgentsCustomToolParams> = Optional.ofNullable(custom)

    /**
     * Gives an agent the memory tools, through which it reads and writes the memory stores attached
     * to its session. An entry with `type` alone enables every memory tool with `always_allow`.
     *
     * A thread is offered a memory tool only if its own agent's entry enables it and the session
     * has a `memory_store` resource. A writing tool also needs a store attached `read_write`.
     */
    fun memoryToolset20261030(): Optional<BetaManagedAgentsMemoryToolset20261030Params> =
        Optional.ofNullable(memoryToolset20261030)

    fun isAgentToolset20260401(): Boolean = agentToolset20260401 != null

    fun isMcpToolset(): Boolean = mcpToolset != null

    fun isCustom(): Boolean = custom != null

    fun isMemoryToolset20261030(): Boolean = memoryToolset20261030 != null

    /**
     * Configuration for built-in agent tools. Use this to enable or disable groups of tools
     * available to the agent.
     */
    fun asAgentToolset20260401(): BetaManagedAgentsAgentToolset20260401Params =
        agentToolset20260401.getOrThrow("agentToolset20260401")

    /** Configuration for tools from an MCP server defined in `mcp_servers`. */
    fun asMcpToolset(): BetaManagedAgentsMcpToolsetParams = mcpToolset.getOrThrow("mcpToolset")

    /**
     * A custom tool that the API client runs rather than the agent. Calls reach the client as
     * `agent.custom_tool_use` events, and each event says what the client does next. The tool's
     * `permission_policy` sets how the server decides each call: it allows the call
     * (`always_allow`), asks for a `user.tool_confirmation` first (`always_ask`), or judges each
     * call and can allow it, ask or refuse it (`auto`).
     */
    fun asCustom(): BetaManagedAgentsCustomToolParams = custom.getOrThrow("custom")

    /**
     * Gives an agent the memory tools, through which it reads and writes the memory stores attached
     * to its session. An entry with `type` alone enables every memory tool with `always_allow`.
     *
     * A thread is offered a memory tool only if its own agent's entry enables it and the session
     * has a `memory_store` resource. A writing tool also needs a store attached `read_write`.
     */
    fun asMemoryToolset20261030(): BetaManagedAgentsMemoryToolset20261030Params =
        memoryToolset20261030.getOrThrow("memoryToolset20261030")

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
     * Optional<String> result = betaManagedAgentsBedrockAgentToolParams.accept(new BetaManagedAgentsBedrockAgentToolParams.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAgentToolset20260401(BetaManagedAgentsAgentToolset20260401Params agentToolset20260401) {
     *         return Optional.of(agentToolset20260401.toString());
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
            agentToolset20260401 != null -> visitor.visitAgentToolset20260401(agentToolset20260401)
            mcpToolset != null -> visitor.visitMcpToolset(mcpToolset)
            custom != null -> visitor.visitCustom(custom)
            memoryToolset20261030 != null ->
                visitor.visitMemoryToolset20261030(memoryToolset20261030)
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
    fun validate(): BetaManagedAgentsBedrockAgentToolParams = apply {
        if (validated) {
            return@apply
        }

        when {
            agentToolset20260401 != null -> agentToolset20260401.validate()
            mcpToolset != null -> mcpToolset.validate()
            custom != null -> custom.validate()
            memoryToolset20261030 != null -> memoryToolset20261030.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsBedrockAgentToolParams: $_json"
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
            agentToolset20260401 != null -> agentToolset20260401.validity()
            mcpToolset != null -> mcpToolset.validity()
            custom != null -> custom.validity()
            memoryToolset20261030 != null -> memoryToolset20261030.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockAgentToolParams &&
            agentToolset20260401 == other.agentToolset20260401 &&
            mcpToolset == other.mcpToolset &&
            custom == other.custom &&
            memoryToolset20261030 == other.memoryToolset20261030
    }

    override fun hashCode(): Int =
        Objects.hash(agentToolset20260401, mcpToolset, custom, memoryToolset20261030)

    override fun toString(): String =
        when {
            agentToolset20260401 != null ->
                "BetaManagedAgentsBedrockAgentToolParams{agentToolset20260401=$agentToolset20260401}"
            mcpToolset != null -> "BetaManagedAgentsBedrockAgentToolParams{mcpToolset=$mcpToolset}"
            custom != null -> "BetaManagedAgentsBedrockAgentToolParams{custom=$custom}"
            memoryToolset20261030 != null ->
                "BetaManagedAgentsBedrockAgentToolParams{memoryToolset20261030=$memoryToolset20261030}"
            _json != null -> "BetaManagedAgentsBedrockAgentToolParams{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaManagedAgentsBedrockAgentToolParams")
        }

    companion object {

        /**
         * Configuration for built-in agent tools. Use this to enable or disable groups of tools
         * available to the agent.
         */
        @JvmStatic
        fun ofAgentToolset20260401(
            agentToolset20260401: BetaManagedAgentsAgentToolset20260401Params
        ) = BetaManagedAgentsBedrockAgentToolParams(agentToolset20260401 = agentToolset20260401)

        /** Configuration for tools from an MCP server defined in `mcp_servers`. */
        @JvmStatic
        fun ofMcpToolset(mcpToolset: BetaManagedAgentsMcpToolsetParams) =
            BetaManagedAgentsBedrockAgentToolParams(mcpToolset = mcpToolset)

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockAgentToolParams] whose
         * [ofMcpToolset] variant is built from the given required [mcpServerName].
         */
        @JvmStatic
        fun ofMcpToolset(mcpServerName: String) =
            ofMcpToolset(BetaManagedAgentsMcpToolsetParams.of(mcpServerName))

        /**
         * A custom tool that the API client runs rather than the agent. Calls reach the client as
         * `agent.custom_tool_use` events, and each event says what the client does next. The tool's
         * `permission_policy` sets how the server decides each call: it allows the call
         * (`always_allow`), asks for a `user.tool_confirmation` first (`always_ask`), or judges
         * each call and can allow it, ask or refuse it (`auto`).
         */
        @JvmStatic
        fun ofCustom(custom: BetaManagedAgentsCustomToolParams) =
            BetaManagedAgentsBedrockAgentToolParams(custom = custom)

        /**
         * Gives an agent the memory tools, through which it reads and writes the memory stores
         * attached to its session. An entry with `type` alone enables every memory tool with
         * `always_allow`.
         *
         * A thread is offered a memory tool only if its own agent's entry enables it and the
         * session has a `memory_store` resource. A writing tool also needs a store attached
         * `read_write`.
         */
        @JvmStatic
        fun ofMemoryToolset20261030(
            memoryToolset20261030: BetaManagedAgentsMemoryToolset20261030Params
        ) = BetaManagedAgentsBedrockAgentToolParams(memoryToolset20261030 = memoryToolset20261030)
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaManagedAgentsBedrockAgentToolParams] to a value of type [T].
     */
    interface Visitor<out T> {

        /**
         * Configuration for built-in agent tools. Use this to enable or disable groups of tools
         * available to the agent.
         */
        fun visitAgentToolset20260401(
            agentToolset20260401: BetaManagedAgentsAgentToolset20260401Params
        ): T

        /** Configuration for tools from an MCP server defined in `mcp_servers`. */
        fun visitMcpToolset(mcpToolset: BetaManagedAgentsMcpToolsetParams): T

        /**
         * A custom tool that the API client runs rather than the agent. Calls reach the client as
         * `agent.custom_tool_use` events, and each event says what the client does next. The tool's
         * `permission_policy` sets how the server decides each call: it allows the call
         * (`always_allow`), asks for a `user.tool_confirmation` first (`always_ask`), or judges
         * each call and can allow it, ask or refuse it (`auto`).
         */
        fun visitCustom(custom: BetaManagedAgentsCustomToolParams): T

        /**
         * Gives an agent the memory tools, through which it reads and writes the memory stores
         * attached to its session. An entry with `type` alone enables every memory tool with
         * `always_allow`.
         *
         * A thread is offered a memory tool only if its own agent's entry enables it and the
         * session has a `memory_store` resource. A writing tool also needs a store attached
         * `read_write`.
         */
        fun visitMemoryToolset20261030(
            memoryToolset20261030: BetaManagedAgentsMemoryToolset20261030Params
        ): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsBedrockAgentToolParams] to a value of type
         * [T].
         *
         * An instance of [BetaManagedAgentsBedrockAgentToolParams] can contain an unknown variant
         * if it was deserialized from data that doesn't match any known variant. For example, if
         * the SDK is on an older version than the API, then the API may respond with new variants
         * that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsBedrockAgentToolParams: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsBedrockAgentToolParams>(
            BetaManagedAgentsBedrockAgentToolParams::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsBedrockAgentToolParams {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "agent_toolset_20260401" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentToolset20260401Params>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockAgentToolParams(
                                agentToolset20260401 = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockAgentToolParams(_json = json)
                }
                "mcp_toolset" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsMcpToolsetParams>())
                        ?.let {
                            BetaManagedAgentsBedrockAgentToolParams(mcpToolset = it, _json = json)
                        } ?: BetaManagedAgentsBedrockAgentToolParams(_json = json)
                }
                "custom" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsCustomToolParams>())
                        ?.let { BetaManagedAgentsBedrockAgentToolParams(custom = it, _json = json) }
                        ?: BetaManagedAgentsBedrockAgentToolParams(_json = json)
                }
                "memory_toolset_20261030" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsMemoryToolset20261030Params>(),
                        )
                        ?.let {
                            BetaManagedAgentsBedrockAgentToolParams(
                                memoryToolset20261030 = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsBedrockAgentToolParams(_json = json)
                }
            }

            return BetaManagedAgentsBedrockAgentToolParams(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsBedrockAgentToolParams>(
            BetaManagedAgentsBedrockAgentToolParams::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsBedrockAgentToolParams,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.agentToolset20260401 != null ->
                    generator.writeObject(value.agentToolset20260401)
                value.mcpToolset != null -> generator.writeObject(value.mcpToolset)
                value.custom != null -> generator.writeObject(value.custom)
                value.memoryToolset20261030 != null ->
                    generator.writeObject(value.memoryToolset20261030)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException("Invalid BetaManagedAgentsBedrockAgentToolParams")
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

            @JvmField val AGENT_TOOLSET_20260401 = Type(JsonField.of("agent_toolset_20260401"))

            @JvmField val MCP_TOOLSET = Type(JsonField.of("mcp_toolset"))

            @JvmField val CUSTOM = Type(JsonField.of("custom"))

            @JvmField val MEMORY_TOOLSET_20261030 = Type(JsonField.of("memory_toolset_20261030"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "agent_toolset_20260401" -> AGENT_TOOLSET_20260401
                    "mcp_toolset" -> MCP_TOOLSET
                    "custom" -> CUSTOM
                    "memory_toolset_20261030" -> MEMORY_TOOLSET_20261030
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            AGENT_TOOLSET_20260401,
            MCP_TOOLSET,
            CUSTOM,
            MEMORY_TOOLSET_20261030,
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
            AGENT_TOOLSET_20260401,
            MCP_TOOLSET,
            CUSTOM,
            MEMORY_TOOLSET_20261030,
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
                AGENT_TOOLSET_20260401 -> Value.AGENT_TOOLSET_20260401
                MCP_TOOLSET -> Value.MCP_TOOLSET
                CUSTOM -> Value.CUSTOM
                MEMORY_TOOLSET_20261030 -> Value.MEMORY_TOOLSET_20261030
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
                AGENT_TOOLSET_20260401 -> Known.AGENT_TOOLSET_20260401
                MCP_TOOLSET -> Known.MCP_TOOLSET
                CUSTOM -> Known.CUSTOM
                MEMORY_TOOLSET_20261030 -> Known.MEMORY_TOOLSET_20261030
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

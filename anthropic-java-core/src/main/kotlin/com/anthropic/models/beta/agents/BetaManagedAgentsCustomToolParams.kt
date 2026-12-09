package com.anthropic.models.beta.agents

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A custom tool that the API client runs rather than the agent. Calls reach the client as
 * `agent.custom_tool_use` events, and each event says what the client does next. The tool's
 * `permission_policy` sets how the server decides each call: it allows the call (`always_allow`),
 * asks for a `user.tool_confirmation` first (`always_ask`), or judges each call and can allow it,
 * ask or refuse it (`auto`).
 */
class BetaManagedAgentsCustomToolParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val description: JsonField<String>,
    private val inputSchema: JsonField<BetaManagedAgentsCustomToolInputSchema>,
    private val name: JsonField<String>,
    private val type: JsonValue,
    private val permissionPolicy: JsonField<PermissionPolicy>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("input_schema")
        @ExcludeMissing
        inputSchema: JsonField<BetaManagedAgentsCustomToolInputSchema> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("permission_policy")
        @ExcludeMissing
        permissionPolicy: JsonField<PermissionPolicy> = JsonMissing.of(),
    ) : this(description, inputSchema, name, type, permissionPolicy, mutableMapOf())

    /**
     * Description of what the tool does, shown to the agent to help it decide when to use the tool.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun description(): String = description.getRequired("description")

    /**
     * JSON Schema defining the expected input parameters for the tool.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun inputSchema(): BetaManagedAgentsCustomToolInputSchema =
        inputSchema.getRequired("input_schema")

    /**
     * Unique name for the tool. 1-128 characters; letters, digits, underscores, and hyphens.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("custom")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Permission policy for this tool, evaluated by the server for each call. The decision is in
     * `evaluated_permission` on the call's `agent.custom_tool_use` event. On allow the client runs
     * the tool and sends `user.custom_tool_result`. On ask the client first answers with
     * `user.tool_confirmation` naming the event id and, if it allowed the call, runs the tool and
     * sends `user.custom_tool_result` for the same id. On deny the client does not run the tool:
     * the server closes the call with an error result itself, any result the client sends for that
     * id has no effect, and the agent continues. Defaults to always_allow.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun permissionPolicy(): Optional<PermissionPolicy> =
        permissionPolicy.getOptional("permission_policy")

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [inputSchema].
     *
     * Unlike [inputSchema], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("input_schema")
    @ExcludeMissing
    fun _inputSchema(): JsonField<BetaManagedAgentsCustomToolInputSchema> = inputSchema

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [permissionPolicy].
     *
     * Unlike [permissionPolicy], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("permission_policy")
    @ExcludeMissing
    fun _permissionPolicy(): JsonField<PermissionPolicy> = permissionPolicy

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
         * [BetaManagedAgentsCustomToolParams].
         *
         * The following fields are required:
         * ```java
         * .description()
         * .inputSchema()
         * .name()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsCustomToolParams]. */
    class Builder internal constructor() {

        private var description: JsonField<String>? = null
        private var inputSchema: JsonField<BetaManagedAgentsCustomToolInputSchema>? = null
        private var name: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("custom")
        private var permissionPolicy: JsonField<PermissionPolicy> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaManagedAgentsCustomToolParams: BetaManagedAgentsCustomToolParams) =
            apply {
                description = betaManagedAgentsCustomToolParams.description
                inputSchema = betaManagedAgentsCustomToolParams.inputSchema
                name = betaManagedAgentsCustomToolParams.name
                type = betaManagedAgentsCustomToolParams.type
                permissionPolicy = betaManagedAgentsCustomToolParams.permissionPolicy
                additionalProperties =
                    betaManagedAgentsCustomToolParams.additionalProperties.toMutableMap()
            }

        /**
         * Description of what the tool does, shown to the agent to help it decide when to use the
         * tool.
         */
        fun description(description: String) = description(JsonField.of(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /** JSON Schema defining the expected input parameters for the tool. */
        fun inputSchema(inputSchema: BetaManagedAgentsCustomToolInputSchema) =
            inputSchema(JsonField.of(inputSchema))

        /**
         * Sets [Builder.inputSchema] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inputSchema] with a well-typed
         * [BetaManagedAgentsCustomToolInputSchema] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun inputSchema(inputSchema: JsonField<BetaManagedAgentsCustomToolInputSchema>) = apply {
            this.inputSchema = inputSchema
        }

        /**
         * Unique name for the tool. 1-128 characters; letters, digits, underscores, and hyphens.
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
         * JsonValue.from("custom")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * Permission policy for this tool, evaluated by the server for each call. The decision is
         * in `evaluated_permission` on the call's `agent.custom_tool_use` event. On allow the
         * client runs the tool and sends `user.custom_tool_result`. On ask the client first answers
         * with `user.tool_confirmation` naming the event id and, if it allowed the call, runs the
         * tool and sends `user.custom_tool_result` for the same id. On deny the client does not run
         * the tool: the server closes the call with an error result itself, any result the client
         * sends for that id has no effect, and the agent continues. Defaults to always_allow.
         */
        fun permissionPolicy(permissionPolicy: PermissionPolicy?) =
            permissionPolicy(JsonField.ofNullable(permissionPolicy))

        /** Alias for calling [Builder.permissionPolicy] with `permissionPolicy.orElse(null)`. */
        fun permissionPolicy(permissionPolicy: Optional<PermissionPolicy>) =
            permissionPolicy(permissionPolicy.getOrNull())

        /**
         * Sets [Builder.permissionPolicy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.permissionPolicy] with a well-typed [PermissionPolicy]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun permissionPolicy(permissionPolicy: JsonField<PermissionPolicy>) = apply {
            this.permissionPolicy = permissionPolicy
        }

        /**
         * Alias for calling [permissionPolicy] with `PermissionPolicy.ofAlwaysAllow(alwaysAllow)`.
         */
        fun permissionPolicy(alwaysAllow: BetaManagedAgentsAlwaysAllowPolicy) =
            permissionPolicy(PermissionPolicy.ofAlwaysAllow(alwaysAllow))

        /** Alias for calling [permissionPolicy] with `PermissionPolicy.ofAlwaysAsk(alwaysAsk)`. */
        fun permissionPolicy(alwaysAsk: BetaManagedAgentsAlwaysAskPolicy) =
            permissionPolicy(PermissionPolicy.ofAlwaysAsk(alwaysAsk))

        /** Alias for calling [permissionPolicy] with `PermissionPolicy.ofAuto(auto)`. */
        fun permissionPolicy(auto: BetaManagedAgentsAutoPolicy) =
            permissionPolicy(PermissionPolicy.ofAuto(auto))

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
         * Returns an immutable instance of [BetaManagedAgentsCustomToolParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .description()
         * .inputSchema()
         * .name()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsCustomToolParams =
            BetaManagedAgentsCustomToolParams(
                checkRequired("description", description),
                checkRequired("inputSchema", inputSchema),
                checkRequired("name", name),
                type,
                permissionPolicy,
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
    fun validate(): BetaManagedAgentsCustomToolParams = apply {
        if (validated) {
            return@apply
        }

        description()
        inputSchema().validate()
        name()
        _type().let {
            if (it != JsonValue.from("custom")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        permissionPolicy().ifPresent { it.validate() }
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
        (if (description.asKnown().isPresent) 1 else 0) +
            (inputSchema.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("custom")) 1 else 0 } +
            (permissionPolicy.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * Permission policy for this tool, evaluated by the server for each call. The decision is in
     * `evaluated_permission` on the call's `agent.custom_tool_use` event. On allow the client runs
     * the tool and sends `user.custom_tool_result`. On ask the client first answers with
     * `user.tool_confirmation` naming the event id and, if it allowed the call, runs the tool and
     * sends `user.custom_tool_result` for the same id. On deny the client does not run the tool:
     * the server closes the call with an error result itself, any result the client sends for that
     * id has no effect, and the agent continues. Defaults to always_allow.
     */
    @JsonDeserialize(using = PermissionPolicy.Deserializer::class)
    @JsonSerialize(using = PermissionPolicy.Serializer::class)
    class PermissionPolicy
    private constructor(
        private val alwaysAllow: BetaManagedAgentsAlwaysAllowPolicy? = null,
        private val alwaysAsk: BetaManagedAgentsAlwaysAskPolicy? = null,
        private val auto: BetaManagedAgentsAutoPolicy? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                alwaysAllow != null -> Type.ALWAYS_ALLOW
                alwaysAsk != null -> Type.ALWAYS_ASK
                auto != null -> Type.AUTO
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        /** Tool calls are automatically approved without user confirmation. */
        fun alwaysAllow(): Optional<BetaManagedAgentsAlwaysAllowPolicy> =
            Optional.ofNullable(alwaysAllow)

        /** Tool calls require user confirmation before execution. */
        fun alwaysAsk(): Optional<BetaManagedAgentsAlwaysAskPolicy> = Optional.ofNullable(alwaysAsk)

        /**
         * The server decides each tool call individually: it judges, from the tool, its input, and
         * the session content so far, whether the call is safe to execute or high-risk, and
         * evaluates it to allow when judged safe and to deny when judged high-risk. A call the
         * server cannot reach a judgement on evaluates to ask, or for some causes to deny, for
         * example when the organization is out of credits or has reached a spend limit.
         */
        fun auto(): Optional<BetaManagedAgentsAutoPolicy> = Optional.ofNullable(auto)

        fun isAlwaysAllow(): Boolean = alwaysAllow != null

        fun isAlwaysAsk(): Boolean = alwaysAsk != null

        fun isAuto(): Boolean = auto != null

        /** Tool calls are automatically approved without user confirmation. */
        fun asAlwaysAllow(): BetaManagedAgentsAlwaysAllowPolicy =
            alwaysAllow.getOrThrow("alwaysAllow")

        /** Tool calls require user confirmation before execution. */
        fun asAlwaysAsk(): BetaManagedAgentsAlwaysAskPolicy = alwaysAsk.getOrThrow("alwaysAsk")

        /**
         * The server decides each tool call individually: it judges, from the tool, its input, and
         * the session content so far, whether the call is safe to execute or high-risk, and
         * evaluates it to allow when judged safe and to deny when judged high-risk. A call the
         * server cannot reach a judgement on evaluates to ask, or for some causes to deny, for
         * example when the organization is out of credits or has reached a spend limit.
         */
        fun asAuto(): BetaManagedAgentsAutoPolicy = auto.getOrThrow("auto")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = permissionPolicy.accept(new PermissionPolicy.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitAlwaysAllow(BetaManagedAgentsAlwaysAllowPolicy alwaysAllow) {
         *         return Optional.of(alwaysAllow.toString());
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
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                alwaysAllow != null -> visitor.visitAlwaysAllow(alwaysAllow)
                alwaysAsk != null -> visitor.visitAlwaysAsk(alwaysAsk)
                auto != null -> visitor.visitAuto(auto)
                else -> visitor.unknown(_json)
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
        fun validate(): PermissionPolicy = apply {
            if (validated) {
                return@apply
            }

            when {
                alwaysAllow != null -> alwaysAllow.validate()
                alwaysAsk != null -> alwaysAsk.validate()
                auto != null -> auto.validate()
                else -> throw AnthropicInvalidDataException("Unknown PermissionPolicy: $_json")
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
            when {
                alwaysAllow != null -> alwaysAllow.validity()
                alwaysAsk != null -> alwaysAsk.validity()
                auto != null -> auto.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PermissionPolicy &&
                alwaysAllow == other.alwaysAllow &&
                alwaysAsk == other.alwaysAsk &&
                auto == other.auto
        }

        override fun hashCode(): Int = Objects.hash(alwaysAllow, alwaysAsk, auto)

        override fun toString(): String =
            when {
                alwaysAllow != null -> "PermissionPolicy{alwaysAllow=$alwaysAllow}"
                alwaysAsk != null -> "PermissionPolicy{alwaysAsk=$alwaysAsk}"
                auto != null -> "PermissionPolicy{auto=$auto}"
                _json != null -> "PermissionPolicy{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid PermissionPolicy")
            }

        companion object {

            /** Tool calls are automatically approved without user confirmation. */
            @JvmStatic
            fun ofAlwaysAllow(alwaysAllow: BetaManagedAgentsAlwaysAllowPolicy) =
                PermissionPolicy(alwaysAllow = alwaysAllow)

            /** Tool calls require user confirmation before execution. */
            @JvmStatic
            fun ofAlwaysAsk(alwaysAsk: BetaManagedAgentsAlwaysAskPolicy) =
                PermissionPolicy(alwaysAsk = alwaysAsk)

            /**
             * The server decides each tool call individually: it judges, from the tool, its input,
             * and the session content so far, whether the call is safe to execute or high-risk, and
             * evaluates it to allow when judged safe and to deny when judged high-risk. A call the
             * server cannot reach a judgement on evaluates to ask, or for some causes to deny, for
             * example when the organization is out of credits or has reached a spend limit.
             */
            @JvmStatic fun ofAuto(auto: BetaManagedAgentsAutoPolicy) = PermissionPolicy(auto = auto)
        }

        /**
         * An interface that defines how to map each variant of [PermissionPolicy] to a value of
         * type [T].
         */
        interface Visitor<out T> {

            /** Tool calls are automatically approved without user confirmation. */
            fun visitAlwaysAllow(alwaysAllow: BetaManagedAgentsAlwaysAllowPolicy): T

            /** Tool calls require user confirmation before execution. */
            fun visitAlwaysAsk(alwaysAsk: BetaManagedAgentsAlwaysAskPolicy): T

            /**
             * The server decides each tool call individually: it judges, from the tool, its input,
             * and the session content so far, whether the call is safe to execute or high-risk, and
             * evaluates it to allow when judged safe and to deny when judged high-risk. A call the
             * server cannot reach a judgement on evaluates to ask, or for some causes to deny, for
             * example when the organization is out of credits or has reached a spend limit.
             */
            fun visitAuto(auto: BetaManagedAgentsAutoPolicy): T

            /**
             * Maps an unknown variant of [PermissionPolicy] to a value of type [T].
             *
             * An instance of [PermissionPolicy] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown PermissionPolicy: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<PermissionPolicy>(PermissionPolicy::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): PermissionPolicy {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "always_allow" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsAlwaysAllowPolicy>(),
                            )
                            ?.let { PermissionPolicy(alwaysAllow = it, _json = json) }
                            ?: PermissionPolicy(_json = json)
                    }
                    "always_ask" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsAlwaysAskPolicy>(),
                            )
                            ?.let { PermissionPolicy(alwaysAsk = it, _json = json) }
                            ?: PermissionPolicy(_json = json)
                    }
                    "auto" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsAutoPolicy>())
                            ?.let { PermissionPolicy(auto = it, _json = json) }
                            ?: PermissionPolicy(_json = json)
                    }
                }

                return PermissionPolicy(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<PermissionPolicy>(PermissionPolicy::class) {

            override fun serialize(
                value: PermissionPolicy,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.alwaysAllow != null -> generator.writeObject(value.alwaysAllow)
                    value.alwaysAsk != null -> generator.writeObject(value.alwaysAsk)
                    value.auto != null -> generator.writeObject(value.auto)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid PermissionPolicy")
                }
            }
        }

        class Type private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ALWAYS_ALLOW = Type(JsonField.of("always_allow"))

                @JvmField val ALWAYS_ASK = Type(JsonField.of("always_ask"))

                @JvmField val AUTO = Type(JsonField.of("auto"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "always_allow" -> ALWAYS_ALLOW
                        "always_ask" -> ALWAYS_ASK
                        "auto" -> AUTO
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                ALWAYS_ALLOW,
                ALWAYS_ASK,
                AUTO,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ALWAYS_ALLOW,
                ALWAYS_ASK,
                AUTO,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ALWAYS_ALLOW -> Value.ALWAYS_ALLOW
                    ALWAYS_ASK -> Value.ALWAYS_ASK
                    AUTO -> Value.AUTO
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws AnthropicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ALWAYS_ALLOW -> Known.ALWAYS_ALLOW
                    ALWAYS_ASK -> Known.ALWAYS_ASK
                    AUTO -> Known.AUTO
                    else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws AnthropicInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsCustomToolParams &&
            description == other.description &&
            inputSchema == other.inputSchema &&
            name == other.name &&
            type == other.type &&
            permissionPolicy == other.permissionPolicy &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(description, inputSchema, name, type, permissionPolicy, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsCustomToolParams{description=$description, inputSchema=$inputSchema, name=$name, type=$type, permissionPolicy=$permissionPolicy, additionalProperties=$additionalProperties}"
}

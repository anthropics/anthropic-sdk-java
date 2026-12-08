package com.anthropic.models.beta.organization.connectors.rbacroles

import com.anthropic.core.Enum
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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * One of the organization's RBAC Roles paired with what it grants for the connector. RBAC Roles
 * limit only members whose organization role is `managed`, who can use the connector when any RBAC
 * Role they hold grants it, and the connector's `enabled` switch and `tool_policies` still apply.
 */
class BetaConnectorRbacRole
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val connectorId: JsonField<String>,
    private val grantedVia: JsonField<GrantedVia>,
    private val permission: JsonField<Permission>,
    private val rbacRoleId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("connector_id")
        @ExcludeMissing
        connectorId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("granted_via")
        @ExcludeMissing
        grantedVia: JsonField<GrantedVia> = JsonMissing.of(),
        @JsonProperty("permission")
        @ExcludeMissing
        permission: JsonField<Permission> = JsonMissing.of(),
        @JsonProperty("rbac_role_id")
        @ExcludeMissing
        rbacRoleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(connectorId, grantedVia, permission, rbacRoleId, type, mutableMapOf())

    /**
     * Tagged ID of the connector (`mcpsrv_` prefix).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun connectorId(): String = connectorId.getRequired("connector_id")

    /**
     * null when `permission` is `blocked` or `unknown`; otherwise `connector` when a tool-access
     * grant of the role is on this connector or one of its tools, and `all_connectors` when only
     * the role's grant on all connectors grants it. It says where a grant exists, not which grant
     * set the level.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun grantedVia(): Optional<GrantedVia> = grantedVia.getOptional("granted_via")

    /**
     * `allow` (members need not approve each tool call), `ask` (members approve tool calls),
     * `blocked` (the role does not grant the connector), `custom` (the role grants some of the
     * connector's tools individually) or `unknown` (this endpoint did not read the role's grants,
     * because the role holds more permissions than this endpoint reads or was no longer found when
     * its grants were read; list them with the List RBAC Role Permissions endpoint).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun permission(): Permission = permission.getRequired("permission")

    /**
     * Tagged ID of the RBAC Role (`rbac_role_` prefix), as the RBAC Roles endpoints list it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun rbacRoleId(): String = rbacRoleId.getRequired("rbac_role_id")

    /**
     * Object type. Always `connector_rbac_role`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("connector_rbac_role")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [connectorId].
     *
     * Unlike [connectorId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("connector_id")
    @ExcludeMissing
    fun _connectorId(): JsonField<String> = connectorId

    /**
     * Returns the raw JSON value of [grantedVia].
     *
     * Unlike [grantedVia], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("granted_via")
    @ExcludeMissing
    fun _grantedVia(): JsonField<GrantedVia> = grantedVia

    /**
     * Returns the raw JSON value of [permission].
     *
     * Unlike [permission], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("permission")
    @ExcludeMissing
    fun _permission(): JsonField<Permission> = permission

    /**
     * Returns the raw JSON value of [rbacRoleId].
     *
     * Unlike [rbacRoleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rbac_role_id") @ExcludeMissing fun _rbacRoleId(): JsonField<String> = rbacRoleId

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
         * Returns a mutable builder for constructing an instance of [BetaConnectorRbacRole].
         *
         * The following fields are required:
         * ```java
         * .connectorId()
         * .grantedVia()
         * .permission()
         * .rbacRoleId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaConnectorRbacRole]. */
    class Builder internal constructor() {

        private var connectorId: JsonField<String>? = null
        private var grantedVia: JsonField<GrantedVia>? = null
        private var permission: JsonField<Permission>? = null
        private var rbacRoleId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("connector_rbac_role")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaConnectorRbacRole: BetaConnectorRbacRole) = apply {
            connectorId = betaConnectorRbacRole.connectorId
            grantedVia = betaConnectorRbacRole.grantedVia
            permission = betaConnectorRbacRole.permission
            rbacRoleId = betaConnectorRbacRole.rbacRoleId
            type = betaConnectorRbacRole.type
            additionalProperties = betaConnectorRbacRole.additionalProperties.toMutableMap()
        }

        /** Tagged ID of the connector (`mcpsrv_` prefix). */
        fun connectorId(connectorId: String) = connectorId(JsonField.of(connectorId))

        /**
         * Sets [Builder.connectorId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectorId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun connectorId(connectorId: JsonField<String>) = apply { this.connectorId = connectorId }

        /**
         * null when `permission` is `blocked` or `unknown`; otherwise `connector` when a
         * tool-access grant of the role is on this connector or one of its tools, and
         * `all_connectors` when only the role's grant on all connectors grants it. It says where a
         * grant exists, not which grant set the level.
         */
        fun grantedVia(grantedVia: GrantedVia?) = grantedVia(JsonField.ofNullable(grantedVia))

        /** Alias for calling [Builder.grantedVia] with `grantedVia.orElse(null)`. */
        fun grantedVia(grantedVia: Optional<GrantedVia>) = grantedVia(grantedVia.getOrNull())

        /**
         * Sets [Builder.grantedVia] to an arbitrary JSON value.
         *
         * You should usually call [Builder.grantedVia] with a well-typed [GrantedVia] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun grantedVia(grantedVia: JsonField<GrantedVia>) = apply { this.grantedVia = grantedVia }

        /**
         * `allow` (members need not approve each tool call), `ask` (members approve tool calls),
         * `blocked` (the role does not grant the connector), `custom` (the role grants some of the
         * connector's tools individually) or `unknown` (this endpoint did not read the role's
         * grants, because the role holds more permissions than this endpoint reads or was no longer
         * found when its grants were read; list them with the List RBAC Role Permissions endpoint).
         */
        fun permission(permission: Permission) = permission(JsonField.of(permission))

        /**
         * Sets [Builder.permission] to an arbitrary JSON value.
         *
         * You should usually call [Builder.permission] with a well-typed [Permission] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun permission(permission: JsonField<Permission>) = apply { this.permission = permission }

        /**
         * Tagged ID of the RBAC Role (`rbac_role_` prefix), as the RBAC Roles endpoints list it.
         */
        fun rbacRoleId(rbacRoleId: String) = rbacRoleId(JsonField.of(rbacRoleId))

        /**
         * Sets [Builder.rbacRoleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rbacRoleId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun rbacRoleId(rbacRoleId: JsonField<String>) = apply { this.rbacRoleId = rbacRoleId }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("connector_rbac_role")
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
         * Returns an immutable instance of [BetaConnectorRbacRole].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .connectorId()
         * .grantedVia()
         * .permission()
         * .rbacRoleId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaConnectorRbacRole =
            BetaConnectorRbacRole(
                checkRequired("connectorId", connectorId),
                checkRequired("grantedVia", grantedVia),
                checkRequired("permission", permission),
                checkRequired("rbacRoleId", rbacRoleId),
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
    fun validate(): BetaConnectorRbacRole = apply {
        if (validated) {
            return@apply
        }

        connectorId()
        grantedVia().ifPresent { it.validate() }
        permission().validate()
        rbacRoleId()
        _type().let {
            if (it != JsonValue.from("connector_rbac_role")) {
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
        (if (connectorId.asKnown().isPresent) 1 else 0) +
            (grantedVia.asKnown().getOrNull()?.validity() ?: 0) +
            (permission.asKnown().getOrNull()?.validity() ?: 0) +
            (if (rbacRoleId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("connector_rbac_role")) 1 else 0 }

    /**
     * null when `permission` is `blocked` or `unknown`; otherwise `connector` when a tool-access
     * grant of the role is on this connector or one of its tools, and `all_connectors` when only
     * the role's grant on all connectors grants it. It says where a grant exists, not which grant
     * set the level.
     */
    class GrantedVia private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ALL_CONNECTORS = GrantedVia(JsonField.of("all_connectors"))

            @JvmField val CONNECTOR = GrantedVia(JsonField.of("connector"))

            @JvmStatic
            fun of(value: String): GrantedVia =
                // Intern known values so `==` works
                when (value) {
                    "all_connectors" -> ALL_CONNECTORS
                    "connector" -> CONNECTOR
                    else -> GrantedVia(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): GrantedVia =
                value.asString().getOrNull()?.let { of(it) } ?: GrantedVia(value)
        }

        /** An enum containing [GrantedVia]'s known values. */
        enum class Known {
            ALL_CONNECTORS,
            CONNECTOR,
        }

        /**
         * An enum containing [GrantedVia]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [GrantedVia] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ALL_CONNECTORS,
            CONNECTOR,
            /**
             * An enum member indicating that [GrantedVia] was instantiated with an unknown value.
             */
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
                ALL_CONNECTORS -> Value.ALL_CONNECTORS
                CONNECTOR -> Value.CONNECTOR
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
                ALL_CONNECTORS -> Known.ALL_CONNECTORS
                CONNECTOR -> Known.CONNECTOR
                else -> throw AnthropicInvalidDataException("Unknown GrantedVia: $value")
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
        fun validate(): GrantedVia = apply {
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

            return other is GrantedVia && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * `allow` (members need not approve each tool call), `ask` (members approve tool calls),
     * `blocked` (the role does not grant the connector), `custom` (the role grants some of the
     * connector's tools individually) or `unknown` (this endpoint did not read the role's grants,
     * because the role holds more permissions than this endpoint reads or was no longer found when
     * its grants were read; list them with the List RBAC Role Permissions endpoint).
     */
    class Permission private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ALLOW = Permission(JsonField.of("allow"))

            @JvmField val ASK = Permission(JsonField.of("ask"))

            @JvmField val BLOCKED = Permission(JsonField.of("blocked"))

            @JvmField val CUSTOM = Permission(JsonField.of("custom"))

            @JvmField val UNKNOWN = Permission(JsonField.of("unknown"))

            @JvmStatic
            fun of(value: String): Permission =
                // Intern known values so `==` works
                when (value) {
                    "allow" -> ALLOW
                    "ask" -> ASK
                    "blocked" -> BLOCKED
                    "custom" -> CUSTOM
                    "unknown" -> UNKNOWN
                    else -> Permission(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Permission =
                value.asString().getOrNull()?.let { of(it) } ?: Permission(value)
        }

        /** An enum containing [Permission]'s known values. */
        enum class Known {
            ALLOW,
            ASK,
            BLOCKED,
            CUSTOM,
            UNKNOWN,
        }

        /**
         * An enum containing [Permission]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Permission] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ALLOW,
            ASK,
            BLOCKED,
            CUSTOM,
            UNKNOWN,
            /**
             * An enum member indicating that [Permission] was instantiated with an unknown value.
             */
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
                ALLOW -> Value.ALLOW
                ASK -> Value.ASK
                BLOCKED -> Value.BLOCKED
                CUSTOM -> Value.CUSTOM
                UNKNOWN -> Value.UNKNOWN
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
                ALLOW -> Known.ALLOW
                ASK -> Known.ASK
                BLOCKED -> Known.BLOCKED
                CUSTOM -> Known.CUSTOM
                UNKNOWN -> Known.UNKNOWN
                else -> throw AnthropicInvalidDataException("Unknown Permission: $value")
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
        fun validate(): Permission = apply {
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

            return other is Permission && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnectorRbacRole &&
            connectorId == other.connectorId &&
            grantedVia == other.grantedVia &&
            permission == other.permission &&
            rbacRoleId == other.rbacRoleId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(connectorId, grantedVia, permission, rbacRoleId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaConnectorRbacRole{connectorId=$connectorId, grantedVia=$grantedVia, permission=$permission, rbacRoleId=$rbacRoleId, type=$type, additionalProperties=$additionalProperties}"
}

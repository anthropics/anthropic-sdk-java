package com.anthropic.models.beta.organization.ipallowlist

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

/** The organization's allowlist is enforced. */
class BetaIpAllowlistEnforcementEnabled
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val adminAccess: JsonField<BetaIpAllowlistAdminAccess>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("admin_access")
        @ExcludeMissing
        adminAccess: JsonField<BetaIpAllowlistAdminAccess> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(adminAccess, type, mutableMapOf())

    /**
     * Whether people who manage the list may open its settings page from an address outside it,
     * where that page is available. This does not exempt API keys.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun adminAccess(): BetaIpAllowlistAdminAccess = adminAccess.getRequired("admin_access")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("enabled")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [adminAccess].
     *
     * Unlike [adminAccess], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("admin_access")
    @ExcludeMissing
    fun _adminAccess(): JsonField<BetaIpAllowlistAdminAccess> = adminAccess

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
         * [BetaIpAllowlistEnforcementEnabled].
         *
         * The following fields are required:
         * ```java
         * .adminAccess()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaIpAllowlistEnforcementEnabled] with the required
         * [adminAccess] set to the given value.
         */
        @JvmStatic
        fun of(adminAccess: BetaIpAllowlistAdminAccess) = builder().adminAccess(adminAccess).build()

        /** Alias for calling [of] with `BetaIpAllowlistAdminAccess.ofAnyAddress(anyAddress)`. */
        @JvmStatic
        fun of(anyAddress: BetaIpAllowlistAdminAccessAnyAddress) =
            of(BetaIpAllowlistAdminAccess.ofAnyAddress(anyAddress))

        /**
         * Alias for calling [of] with
         * `BetaIpAllowlistAdminAccess.ofListedAddressesOnly(listedAddressesOnly)`.
         */
        @JvmStatic
        fun of(listedAddressesOnly: BetaIpAllowlistAdminAccessListedAddressesOnly) =
            of(BetaIpAllowlistAdminAccess.ofListedAddressesOnly(listedAddressesOnly))
    }

    /** A builder for [BetaIpAllowlistEnforcementEnabled]. */
    class Builder internal constructor() {

        private var adminAccess: JsonField<BetaIpAllowlistAdminAccess>? = null
        private var type: JsonValue = JsonValue.from("enabled")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaIpAllowlistEnforcementEnabled: BetaIpAllowlistEnforcementEnabled) =
            apply {
                adminAccess = betaIpAllowlistEnforcementEnabled.adminAccess
                type = betaIpAllowlistEnforcementEnabled.type
                additionalProperties =
                    betaIpAllowlistEnforcementEnabled.additionalProperties.toMutableMap()
            }

        /**
         * Whether people who manage the list may open its settings page from an address outside it,
         * where that page is available. This does not exempt API keys.
         */
        fun adminAccess(adminAccess: BetaIpAllowlistAdminAccess) =
            adminAccess(JsonField.of(adminAccess))

        /**
         * Sets [Builder.adminAccess] to an arbitrary JSON value.
         *
         * You should usually call [Builder.adminAccess] with a well-typed
         * [BetaIpAllowlistAdminAccess] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun adminAccess(adminAccess: JsonField<BetaIpAllowlistAdminAccess>) = apply {
            this.adminAccess = adminAccess
        }

        /**
         * Alias for calling [adminAccess] with
         * `BetaIpAllowlistAdminAccess.ofAnyAddress(anyAddress)`.
         */
        fun adminAccess(anyAddress: BetaIpAllowlistAdminAccessAnyAddress) =
            adminAccess(BetaIpAllowlistAdminAccess.ofAnyAddress(anyAddress))

        /**
         * Alias for calling [adminAccess] with
         * `BetaIpAllowlistAdminAccess.ofListedAddressesOnly(listedAddressesOnly)`.
         */
        fun adminAccess(listedAddressesOnly: BetaIpAllowlistAdminAccessListedAddressesOnly) =
            adminAccess(BetaIpAllowlistAdminAccess.ofListedAddressesOnly(listedAddressesOnly))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("enabled")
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
         * Returns an immutable instance of [BetaIpAllowlistEnforcementEnabled].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .adminAccess()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaIpAllowlistEnforcementEnabled =
            BetaIpAllowlistEnforcementEnabled(
                checkRequired("adminAccess", adminAccess),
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
    fun validate(): BetaIpAllowlistEnforcementEnabled = apply {
        if (validated) {
            return@apply
        }

        adminAccess().validate()
        _type().let {
            if (it != JsonValue.from("enabled")) {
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
        (adminAccess.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("enabled")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIpAllowlistEnforcementEnabled &&
            adminAccess == other.adminAccess &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(adminAccess, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaIpAllowlistEnforcementEnabled{adminAccess=$adminAccess, type=$type, additionalProperties=$additionalProperties}"
}

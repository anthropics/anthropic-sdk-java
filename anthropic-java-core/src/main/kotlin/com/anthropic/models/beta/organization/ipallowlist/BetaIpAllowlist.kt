package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/** The organization's IP allowlist. */
class BetaIpAllowlist
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val enforcement: JsonField<BetaIpAllowlistEnforcement>,
    private val ipRanges: JsonField<List<String>>,
    private val ipRangesVersion: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("enforcement")
        @ExcludeMissing
        enforcement: JsonField<BetaIpAllowlistEnforcement> = JsonMissing.of(),
        @JsonProperty("ip_ranges")
        @ExcludeMissing
        ipRanges: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("ip_ranges_version")
        @ExcludeMissing
        ipRangesVersion: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(enforcement, ipRanges, ipRangesVersion, type, mutableMapOf())

    /**
     * Whether the list is enforced. Read-only: turn enforcement on or off in the organization's
     * settings.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun enforcement(): BetaIpAllowlistEnforcement = enforcement.getRequired("enforcement")

    /**
     * The allowed ranges in CIDR notation, sorted by their text.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ipRanges(): List<String> = ipRanges.getRequired("ip_ranges")

    /**
     * An opaque version of `ip_ranges`. Send it with a replace, so that the replace cannot
     * overwrite a change made since this read.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ipRangesVersion(): String = ipRangesVersion.getRequired("ip_ranges_version")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("ip_allowlist")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [enforcement].
     *
     * Unlike [enforcement], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enforcement")
    @ExcludeMissing
    fun _enforcement(): JsonField<BetaIpAllowlistEnforcement> = enforcement

    /**
     * Returns the raw JSON value of [ipRanges].
     *
     * Unlike [ipRanges], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ip_ranges") @ExcludeMissing fun _ipRanges(): JsonField<List<String>> = ipRanges

    /**
     * Returns the raw JSON value of [ipRangesVersion].
     *
     * Unlike [ipRangesVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ip_ranges_version")
    @ExcludeMissing
    fun _ipRangesVersion(): JsonField<String> = ipRangesVersion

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
         * Returns a mutable builder for constructing an instance of [BetaIpAllowlist].
         *
         * The following fields are required:
         * ```java
         * .enforcement()
         * .ipRanges()
         * .ipRangesVersion()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaIpAllowlist]. */
    class Builder internal constructor() {

        private var enforcement: JsonField<BetaIpAllowlistEnforcement>? = null
        private var ipRanges: JsonField<MutableList<String>>? = null
        private var ipRangesVersion: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("ip_allowlist")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaIpAllowlist: BetaIpAllowlist) = apply {
            enforcement = betaIpAllowlist.enforcement
            ipRanges =
                betaIpAllowlist.ipRanges.map { it.toMutableList() }.takeUnless { it.isMissing() }
            ipRangesVersion = betaIpAllowlist.ipRangesVersion
            type = betaIpAllowlist.type
            additionalProperties = betaIpAllowlist.additionalProperties.toMutableMap()
        }

        /**
         * Whether the list is enforced. Read-only: turn enforcement on or off in the organization's
         * settings.
         */
        fun enforcement(enforcement: BetaIpAllowlistEnforcement) =
            enforcement(JsonField.of(enforcement))

        /**
         * Sets [Builder.enforcement] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enforcement] with a well-typed
         * [BetaIpAllowlistEnforcement] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun enforcement(enforcement: JsonField<BetaIpAllowlistEnforcement>) = apply {
            this.enforcement = enforcement
        }

        /** Alias for calling [enforcement] with `BetaIpAllowlistEnforcement.ofEnabled(enabled)`. */
        fun enforcement(enabled: BetaIpAllowlistEnforcementEnabled) =
            enforcement(BetaIpAllowlistEnforcement.ofEnabled(enabled))

        /**
         * Alias for calling [enforcement] with the following:
         * ```java
         * BetaIpAllowlistEnforcementEnabled.builder()
         *     .adminAccess(adminAccess)
         *     .build()
         * ```
         */
        fun enabledEnforcement(adminAccess: BetaIpAllowlistAdminAccess) =
            enforcement(
                BetaIpAllowlistEnforcementEnabled.builder().adminAccess(adminAccess).build()
            )

        /**
         * Alias for calling [enabledEnforcement] with
         * `BetaIpAllowlistAdminAccess.ofAnyAddress(anyAddress)`.
         */
        fun enabledEnforcement(anyAddress: BetaIpAllowlistAdminAccessAnyAddress) =
            enabledEnforcement(BetaIpAllowlistAdminAccess.ofAnyAddress(anyAddress))

        /**
         * Alias for calling [enabledEnforcement] with
         * `BetaIpAllowlistAdminAccess.ofListedAddressesOnly(listedAddressesOnly)`.
         */
        fun enabledEnforcement(listedAddressesOnly: BetaIpAllowlistAdminAccessListedAddressesOnly) =
            enabledEnforcement(
                BetaIpAllowlistAdminAccess.ofListedAddressesOnly(listedAddressesOnly)
            )

        /**
         * Alias for calling [enforcement] with `BetaIpAllowlistEnforcement.ofDisabled(disabled)`.
         */
        fun enforcement(disabled: BetaIpAllowlistEnforcementDisabled) =
            enforcement(BetaIpAllowlistEnforcement.ofDisabled(disabled))

        /** The allowed ranges in CIDR notation, sorted by their text. */
        fun ipRanges(ipRanges: List<String>) = ipRanges(JsonField.of(ipRanges))

        /**
         * Sets [Builder.ipRanges] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ipRanges] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun ipRanges(ipRanges: JsonField<List<String>>) = apply {
            this.ipRanges = ipRanges.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [ipRanges].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addIpRange(ipRange: String) = apply {
            ipRanges =
                (ipRanges ?: JsonField.of(mutableListOf())).also {
                    checkKnown("ipRanges", it).add(ipRange)
                }
        }

        /**
         * An opaque version of `ip_ranges`. Send it with a replace, so that the replace cannot
         * overwrite a change made since this read.
         */
        fun ipRangesVersion(ipRangesVersion: String) =
            ipRangesVersion(JsonField.of(ipRangesVersion))

        /**
         * Sets [Builder.ipRangesVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ipRangesVersion] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun ipRangesVersion(ipRangesVersion: JsonField<String>) = apply {
            this.ipRangesVersion = ipRangesVersion
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("ip_allowlist")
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
         * Returns an immutable instance of [BetaIpAllowlist].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .enforcement()
         * .ipRanges()
         * .ipRangesVersion()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaIpAllowlist =
            BetaIpAllowlist(
                checkRequired("enforcement", enforcement),
                checkRequired("ipRanges", ipRanges).map { it.toImmutable() },
                checkRequired("ipRangesVersion", ipRangesVersion),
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
    fun validate(): BetaIpAllowlist = apply {
        if (validated) {
            return@apply
        }

        enforcement().validate()
        ipRanges()
        ipRangesVersion()
        _type().let {
            if (it != JsonValue.from("ip_allowlist")) {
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
        (enforcement.asKnown().getOrNull()?.validity() ?: 0) +
            (ipRanges.asKnown().getOrNull()?.size ?: 0) +
            (if (ipRangesVersion.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("ip_allowlist")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaIpAllowlist &&
            enforcement == other.enforcement &&
            ipRanges == other.ipRanges &&
            ipRangesVersion == other.ipRangesVersion &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(enforcement, ipRanges, ipRangesVersion, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaIpAllowlist{enforcement=$enforcement, ipRanges=$ipRanges, ipRangesVersion=$ipRangesVersion, type=$type, additionalProperties=$additionalProperties}"
}

package com.anthropic.models.beta.userprofiles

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

/** The platform found the end customer in a version of the attestation key's eligibility list. */
class BetaUserProfilePolicyAttestationListMatch
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val eligibilityListId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("eligibility_list_id")
        @ExcludeMissing
        eligibilityListId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(eligibilityListId, type, mutableMapOf())

    /**
     * ID of the version of the attestation key's eligibility list in which the platform found the
     * end customer, prefixed `elst_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun eligibilityListId(): String = eligibilityListId.getRequired("eligibility_list_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("list")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [eligibilityListId].
     *
     * Unlike [eligibilityListId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("eligibility_list_id")
    @ExcludeMissing
    fun _eligibilityListId(): JsonField<String> = eligibilityListId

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
         * [BetaUserProfilePolicyAttestationListMatch].
         *
         * The following fields are required:
         * ```java
         * .eligibilityListId()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaUserProfilePolicyAttestationListMatch] with the
         * required [eligibilityListId] set to the given value.
         */
        @JvmStatic
        fun of(eligibilityListId: String) = builder().eligibilityListId(eligibilityListId).build()
    }

    /** A builder for [BetaUserProfilePolicyAttestationListMatch]. */
    class Builder internal constructor() {

        private var eligibilityListId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("list")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaUserProfilePolicyAttestationListMatch: BetaUserProfilePolicyAttestationListMatch
        ) = apply {
            eligibilityListId = betaUserProfilePolicyAttestationListMatch.eligibilityListId
            type = betaUserProfilePolicyAttestationListMatch.type
            additionalProperties =
                betaUserProfilePolicyAttestationListMatch.additionalProperties.toMutableMap()
        }

        /**
         * ID of the version of the attestation key's eligibility list in which the platform found
         * the end customer, prefixed `elst_`.
         */
        fun eligibilityListId(eligibilityListId: String) =
            eligibilityListId(JsonField.of(eligibilityListId))

        /**
         * Sets [Builder.eligibilityListId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eligibilityListId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eligibilityListId(eligibilityListId: JsonField<String>) = apply {
            this.eligibilityListId = eligibilityListId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("list")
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
         * Returns an immutable instance of [BetaUserProfilePolicyAttestationListMatch].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .eligibilityListId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaUserProfilePolicyAttestationListMatch =
            BetaUserProfilePolicyAttestationListMatch(
                checkRequired("eligibilityListId", eligibilityListId),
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
    fun validate(): BetaUserProfilePolicyAttestationListMatch = apply {
        if (validated) {
            return@apply
        }

        eligibilityListId()
        _type().let {
            if (it != JsonValue.from("list")) {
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
        (if (eligibilityListId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("list")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaUserProfilePolicyAttestationListMatch &&
            eligibilityListId == other.eligibilityListId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(eligibilityListId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaUserProfilePolicyAttestationListMatch{eligibilityListId=$eligibilityListId, type=$type, additionalProperties=$additionalProperties}"
}

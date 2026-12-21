package com.anthropic.models.beta.organization.claudetag.bundles.domains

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

/** Confirms that a Bundle Domain was deleted. */
class BetaClaudeTagDeletedBundleDomain
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val bundleDomainId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("bundle_domain_id")
        @ExcludeMissing
        bundleDomainId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(bundleDomainId, type, mutableMapOf())

    /**
     * The identifier the Bundle Domain had.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bundleDomainId(): String = bundleDomainId.getRequired("bundle_domain_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("bundle_domain_deleted")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [bundleDomainId].
     *
     * Unlike [bundleDomainId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bundle_domain_id")
    @ExcludeMissing
    fun _bundleDomainId(): JsonField<String> = bundleDomainId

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
         * [BetaClaudeTagDeletedBundleDomain].
         *
         * The following fields are required:
         * ```java
         * .bundleDomainId()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaClaudeTagDeletedBundleDomain] with the required
         * [bundleDomainId] set to the given value.
         */
        @JvmStatic fun of(bundleDomainId: String) = builder().bundleDomainId(bundleDomainId).build()
    }

    /** A builder for [BetaClaudeTagDeletedBundleDomain]. */
    class Builder internal constructor() {

        private var bundleDomainId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("bundle_domain_deleted")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaClaudeTagDeletedBundleDomain: BetaClaudeTagDeletedBundleDomain) =
            apply {
                bundleDomainId = betaClaudeTagDeletedBundleDomain.bundleDomainId
                type = betaClaudeTagDeletedBundleDomain.type
                additionalProperties =
                    betaClaudeTagDeletedBundleDomain.additionalProperties.toMutableMap()
            }

        /** The identifier the Bundle Domain had. */
        fun bundleDomainId(bundleDomainId: String) = bundleDomainId(JsonField.of(bundleDomainId))

        /**
         * Sets [Builder.bundleDomainId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bundleDomainId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun bundleDomainId(bundleDomainId: JsonField<String>) = apply {
            this.bundleDomainId = bundleDomainId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("bundle_domain_deleted")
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
         * Returns an immutable instance of [BetaClaudeTagDeletedBundleDomain].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .bundleDomainId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagDeletedBundleDomain =
            BetaClaudeTagDeletedBundleDomain(
                checkRequired("bundleDomainId", bundleDomainId),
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
    fun validate(): BetaClaudeTagDeletedBundleDomain = apply {
        if (validated) {
            return@apply
        }

        bundleDomainId()
        _type().let {
            if (it != JsonValue.from("bundle_domain_deleted")) {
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
        (if (bundleDomainId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("bundle_domain_deleted")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagDeletedBundleDomain &&
            bundleDomainId == other.bundleDomainId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(bundleDomainId, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagDeletedBundleDomain{bundleDomainId=$bundleDomainId, type=$type, additionalProperties=$additionalProperties}"
}

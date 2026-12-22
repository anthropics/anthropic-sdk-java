package com.anthropic.models.beta.organization.claudetag.bundles.credentials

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

/** Confirms that a credential was deleted. */
class BetaClaudeTagDeletedBundleCredential
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val bundleCredentialId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("bundle_credential_id")
        @ExcludeMissing
        bundleCredentialId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(bundleCredentialId, type, mutableMapOf())

    /**
     * The identifier the credential had.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bundleCredentialId(): String = bundleCredentialId.getRequired("bundle_credential_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("bundle_credential_deleted")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [bundleCredentialId].
     *
     * Unlike [bundleCredentialId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("bundle_credential_id")
    @ExcludeMissing
    fun _bundleCredentialId(): JsonField<String> = bundleCredentialId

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
         * [BetaClaudeTagDeletedBundleCredential].
         *
         * The following fields are required:
         * ```java
         * .bundleCredentialId()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaClaudeTagDeletedBundleCredential] with the required
         * [bundleCredentialId] set to the given value.
         */
        @JvmStatic
        fun of(bundleCredentialId: String) =
            builder().bundleCredentialId(bundleCredentialId).build()
    }

    /** A builder for [BetaClaudeTagDeletedBundleCredential]. */
    class Builder internal constructor() {

        private var bundleCredentialId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("bundle_credential_deleted")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaClaudeTagDeletedBundleCredential: BetaClaudeTagDeletedBundleCredential
        ) = apply {
            bundleCredentialId = betaClaudeTagDeletedBundleCredential.bundleCredentialId
            type = betaClaudeTagDeletedBundleCredential.type
            additionalProperties =
                betaClaudeTagDeletedBundleCredential.additionalProperties.toMutableMap()
        }

        /** The identifier the credential had. */
        fun bundleCredentialId(bundleCredentialId: String) =
            bundleCredentialId(JsonField.of(bundleCredentialId))

        /**
         * Sets [Builder.bundleCredentialId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bundleCredentialId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun bundleCredentialId(bundleCredentialId: JsonField<String>) = apply {
            this.bundleCredentialId = bundleCredentialId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("bundle_credential_deleted")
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
         * Returns an immutable instance of [BetaClaudeTagDeletedBundleCredential].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .bundleCredentialId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagDeletedBundleCredential =
            BetaClaudeTagDeletedBundleCredential(
                checkRequired("bundleCredentialId", bundleCredentialId),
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
    fun validate(): BetaClaudeTagDeletedBundleCredential = apply {
        if (validated) {
            return@apply
        }

        bundleCredentialId()
        _type().let {
            if (it != JsonValue.from("bundle_credential_deleted")) {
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
        (if (bundleCredentialId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("bundle_credential_deleted")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagDeletedBundleCredential &&
            bundleCredentialId == other.bundleCredentialId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(bundleCredentialId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagDeletedBundleCredential{bundleCredentialId=$bundleCredentialId, type=$type, additionalProperties=$additionalProperties}"
}

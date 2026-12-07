package com.anthropic.models.beta.userprofiles.eligibilitylists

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

/** The length and hash of a version's file: of the file itself, not of a compressed transfer. */
class BetaEligibilityListFile
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val sha256: JsonField<String>,
    private val sizeBytes: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("sha256") @ExcludeMissing sha256: JsonField<String> = JsonMissing.of(),
        @JsonProperty("size_bytes") @ExcludeMissing sizeBytes: JsonField<Int> = JsonMissing.of(),
    ) : this(sha256, sizeBytes, mutableMapOf())

    /**
     * The SHA-256 of the file's bytes, as 64 lowercase hexadecimal characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun sha256(): String = sha256.getRequired("sha256")

    /**
     * The file's length in bytes.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun sizeBytes(): Int = sizeBytes.getRequired("size_bytes")

    /**
     * Returns the raw JSON value of [sha256].
     *
     * Unlike [sha256], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sha256") @ExcludeMissing fun _sha256(): JsonField<String> = sha256

    /**
     * Returns the raw JSON value of [sizeBytes].
     *
     * Unlike [sizeBytes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("size_bytes") @ExcludeMissing fun _sizeBytes(): JsonField<Int> = sizeBytes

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
         * Returns a mutable builder for constructing an instance of [BetaEligibilityListFile].
         *
         * The following fields are required:
         * ```java
         * .sha256()
         * .sizeBytes()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaEligibilityListFile]. */
    class Builder internal constructor() {

        private var sha256: JsonField<String>? = null
        private var sizeBytes: JsonField<Int>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaEligibilityListFile: BetaEligibilityListFile) = apply {
            sha256 = betaEligibilityListFile.sha256
            sizeBytes = betaEligibilityListFile.sizeBytes
            additionalProperties = betaEligibilityListFile.additionalProperties.toMutableMap()
        }

        /** The SHA-256 of the file's bytes, as 64 lowercase hexadecimal characters. */
        fun sha256(sha256: String) = sha256(JsonField.of(sha256))

        /**
         * Sets [Builder.sha256] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sha256] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun sha256(sha256: JsonField<String>) = apply { this.sha256 = sha256 }

        /** The file's length in bytes. */
        fun sizeBytes(sizeBytes: Int) = sizeBytes(JsonField.of(sizeBytes))

        /**
         * Sets [Builder.sizeBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sizeBytes] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun sizeBytes(sizeBytes: JsonField<Int>) = apply { this.sizeBytes = sizeBytes }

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
         * Returns an immutable instance of [BetaEligibilityListFile].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .sha256()
         * .sizeBytes()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaEligibilityListFile =
            BetaEligibilityListFile(
                checkRequired("sha256", sha256),
                checkRequired("sizeBytes", sizeBytes),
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
    fun validate(): BetaEligibilityListFile = apply {
        if (validated) {
            return@apply
        }

        sha256()
        sizeBytes()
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
        (if (sha256.asKnown().isPresent) 1 else 0) + (if (sizeBytes.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaEligibilityListFile &&
            sha256 == other.sha256 &&
            sizeBytes == other.sizeBytes &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(sha256, sizeBytes, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaEligibilityListFile{sha256=$sha256, sizeBytes=$sizeBytes, additionalProperties=$additionalProperties}"
}

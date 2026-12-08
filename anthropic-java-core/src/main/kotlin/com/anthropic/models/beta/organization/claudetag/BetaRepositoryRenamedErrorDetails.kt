package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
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

/** An added entry is a former name of a repository that is available to the organization. */
class BetaRepositoryRenamedErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val currentNames: JsonField<CurrentNames>,
    private val errorCode: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("current_names")
        @ExcludeMissing
        currentNames: JsonField<CurrentNames> = JsonMissing.of(),
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
    ) : this(currentNames, errorCode, mutableMapOf())

    /**
     * Each such entry as sent, mapped to the repository's current entry.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun currentNames(): CurrentNames = currentNames.getRequired("current_names")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("repository_renamed")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * Returns the raw JSON value of [currentNames].
     *
     * Unlike [currentNames], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("current_names")
    @ExcludeMissing
    fun _currentNames(): JsonField<CurrentNames> = currentNames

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
         * [BetaRepositoryRenamedErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .currentNames()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaRepositoryRenamedErrorDetails] with the required
         * [currentNames] set to the given value.
         */
        @JvmStatic fun of(currentNames: CurrentNames) = builder().currentNames(currentNames).build()
    }

    /** A builder for [BetaRepositoryRenamedErrorDetails]. */
    class Builder internal constructor() {

        private var currentNames: JsonField<CurrentNames>? = null
        private var errorCode: JsonValue = JsonValue.from("repository_renamed")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaRepositoryRenamedErrorDetails: BetaRepositoryRenamedErrorDetails) =
            apply {
                currentNames = betaRepositoryRenamedErrorDetails.currentNames
                errorCode = betaRepositoryRenamedErrorDetails.errorCode
                additionalProperties =
                    betaRepositoryRenamedErrorDetails.additionalProperties.toMutableMap()
            }

        /** Each such entry as sent, mapped to the repository's current entry. */
        fun currentNames(currentNames: CurrentNames) = currentNames(JsonField.of(currentNames))

        /**
         * Sets [Builder.currentNames] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currentNames] with a well-typed [CurrentNames] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun currentNames(currentNames: JsonField<CurrentNames>) = apply {
            this.currentNames = currentNames
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("repository_renamed")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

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
         * Returns an immutable instance of [BetaRepositoryRenamedErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .currentNames()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaRepositoryRenamedErrorDetails =
            BetaRepositoryRenamedErrorDetails(
                checkRequired("currentNames", currentNames),
                errorCode,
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
    fun validate(): BetaRepositoryRenamedErrorDetails = apply {
        if (validated) {
            return@apply
        }

        currentNames().validate()
        _errorCode().let {
            if (it != JsonValue.from("repository_renamed")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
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
        (currentNames.asKnown().getOrNull()?.validity() ?: 0) +
            errorCode.let { if (it == JsonValue.from("repository_renamed")) 1 else 0 }

    /** Each such entry as sent, mapped to the repository's current entry. */
    class CurrentNames
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [CurrentNames]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CurrentNames]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(currentNames: CurrentNames) = apply {
                additionalProperties = currentNames.additionalProperties.toMutableMap()
            }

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
             * Returns an immutable instance of [CurrentNames].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): CurrentNames = CurrentNames(additionalProperties.toImmutable())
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
        fun validate(): CurrentNames = apply {
            if (validated) {
                return@apply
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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CurrentNames && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "CurrentNames{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaRepositoryRenamedErrorDetails &&
            currentNames == other.currentNames &&
            errorCode == other.errorCode &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(currentNames, errorCode, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaRepositoryRenamedErrorDetails{currentNames=$currentNames, errorCode=$errorCode, additionalProperties=$additionalProperties}"
}

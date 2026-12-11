package com.anthropic.models.beta.organization.claudetag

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

/**
 * An added entry of `read_only_repositories` names a repository that the Bundle grants write access
 * to, and the request leaves `repositories` out.
 */
class BetaRepositoryWritableErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val errorCode: JsonValue,
    private val repositories: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
        @JsonProperty("repositories")
        @ExcludeMissing
        repositories: JsonField<List<String>> = JsonMissing.of(),
    ) : this(errorCode, repositories, mutableMapOf())

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("repository_writable")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * Each such entry as sent, in the order sent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun repositories(): List<String> = repositories.getRequired("repositories")

    /**
     * Returns the raw JSON value of [repositories].
     *
     * Unlike [repositories], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("repositories")
    @ExcludeMissing
    fun _repositories(): JsonField<List<String>> = repositories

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
         * [BetaRepositoryWritableErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .repositories()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaRepositoryWritableErrorDetails] with the required
         * [repositories] set to the given value.
         */
        @JvmStatic fun of(repositories: List<String>) = builder().repositories(repositories).build()
    }

    /** A builder for [BetaRepositoryWritableErrorDetails]. */
    class Builder internal constructor() {

        private var errorCode: JsonValue = JsonValue.from("repository_writable")
        private var repositories: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaRepositoryWritableErrorDetails: BetaRepositoryWritableErrorDetails) =
            apply {
                errorCode = betaRepositoryWritableErrorDetails.errorCode
                repositories =
                    betaRepositoryWritableErrorDetails.repositories
                        .map { it.toMutableList() }
                        .takeUnless { it.isMissing() }
                additionalProperties =
                    betaRepositoryWritableErrorDetails.additionalProperties.toMutableMap()
            }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("repository_writable")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

        /** Each such entry as sent, in the order sent. */
        fun repositories(repositories: List<String>) = repositories(JsonField.of(repositories))

        /**
         * Sets [Builder.repositories] to an arbitrary JSON value.
         *
         * You should usually call [Builder.repositories] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun repositories(repositories: JsonField<List<String>>) = apply {
            this.repositories = repositories.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [repositories].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRepository(repository: String) = apply {
            repositories =
                (repositories ?: JsonField.of(mutableListOf())).also {
                    checkKnown("repositories", it).add(repository)
                }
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
         * Returns an immutable instance of [BetaRepositoryWritableErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .repositories()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaRepositoryWritableErrorDetails =
            BetaRepositoryWritableErrorDetails(
                errorCode,
                checkRequired("repositories", repositories).map { it.toImmutable() },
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
    fun validate(): BetaRepositoryWritableErrorDetails = apply {
        if (validated) {
            return@apply
        }

        _errorCode().let {
            if (it != JsonValue.from("repository_writable")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
            }
        }
        repositories()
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
        errorCode.let { if (it == JsonValue.from("repository_writable")) 1 else 0 } +
            (repositories.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaRepositoryWritableErrorDetails &&
            errorCode == other.errorCode &&
            repositories == other.repositories &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(errorCode, repositories, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaRepositoryWritableErrorDetails{errorCode=$errorCode, repositories=$repositories, additionalProperties=$additionalProperties}"
}

package com.anthropic.models.beta.organization.claudetag.bundles.repositories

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

/** The GitHub repositories a Bundle grants Claude write access or read-only access to. */
class BetaClaudeTagBundleRepositories
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val bundleId: JsonField<String>,
    private val readOnlyRepositories: JsonField<List<String>>,
    private val repositories: JsonField<List<String>>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("bundle_id") @ExcludeMissing bundleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("read_only_repositories")
        @ExcludeMissing
        readOnlyRepositories: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("repositories")
        @ExcludeMissing
        repositories: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(bundleId, readOnlyRepositories, repositories, type, mutableMapOf())

    /**
     * The Bundle's identifier, starting with `capp_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bundleId(): String = bundleId.getRequired("bundle_id")

    /**
     * The repositories with read-only access, spelled and sorted like `repositories`. A repository
     * with write access is only in `repositories`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun readOnlyRepositories(): List<String> =
        readOnlyRepositories.getRequired("read_only_repositories")

    /**
     * The repositories with write access. Entries of the form `owner/repo`, or `owner&#47;*` for
     * every repository Claude's GitHub App reaches in that GitHub organization, with `host/` in
     * front on a GitHub Enterprise host. Each is spelled as GitHub spells it now, and the list is
     * sorted by code point after lowercasing.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun repositories(): List<String> = repositories.getRequired("repositories")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("bundle_repositories")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [bundleId].
     *
     * Unlike [bundleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bundle_id") @ExcludeMissing fun _bundleId(): JsonField<String> = bundleId

    /**
     * Returns the raw JSON value of [readOnlyRepositories].
     *
     * Unlike [readOnlyRepositories], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("read_only_repositories")
    @ExcludeMissing
    fun _readOnlyRepositories(): JsonField<List<String>> = readOnlyRepositories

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
         * [BetaClaudeTagBundleRepositories].
         *
         * The following fields are required:
         * ```java
         * .bundleId()
         * .readOnlyRepositories()
         * .repositories()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaClaudeTagBundleRepositories]. */
    class Builder internal constructor() {

        private var bundleId: JsonField<String>? = null
        private var readOnlyRepositories: JsonField<MutableList<String>>? = null
        private var repositories: JsonField<MutableList<String>>? = null
        private var type: JsonValue = JsonValue.from("bundle_repositories")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaClaudeTagBundleRepositories: BetaClaudeTagBundleRepositories) =
            apply {
                bundleId = betaClaudeTagBundleRepositories.bundleId
                readOnlyRepositories =
                    betaClaudeTagBundleRepositories.readOnlyRepositories
                        .map { it.toMutableList() }
                        .takeUnless { it.isMissing() }
                repositories =
                    betaClaudeTagBundleRepositories.repositories
                        .map { it.toMutableList() }
                        .takeUnless { it.isMissing() }
                type = betaClaudeTagBundleRepositories.type
                additionalProperties =
                    betaClaudeTagBundleRepositories.additionalProperties.toMutableMap()
            }

        /** The Bundle's identifier, starting with `capp_`. */
        fun bundleId(bundleId: String) = bundleId(JsonField.of(bundleId))

        /**
         * Sets [Builder.bundleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bundleId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bundleId(bundleId: JsonField<String>) = apply { this.bundleId = bundleId }

        /**
         * The repositories with read-only access, spelled and sorted like `repositories`. A
         * repository with write access is only in `repositories`.
         */
        fun readOnlyRepositories(readOnlyRepositories: List<String>) =
            readOnlyRepositories(JsonField.of(readOnlyRepositories))

        /**
         * Sets [Builder.readOnlyRepositories] to an arbitrary JSON value.
         *
         * You should usually call [Builder.readOnlyRepositories] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun readOnlyRepositories(readOnlyRepositories: JsonField<List<String>>) = apply {
            this.readOnlyRepositories = readOnlyRepositories.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [readOnlyRepositories].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addReadOnlyRepository(readOnlyRepository: String) = apply {
            readOnlyRepositories =
                (readOnlyRepositories ?: JsonField.of(mutableListOf())).also {
                    checkKnown("readOnlyRepositories", it).add(readOnlyRepository)
                }
        }

        /**
         * The repositories with write access. Entries of the form `owner/repo`, or `owner&#47;*`
         * for every repository Claude's GitHub App reaches in that GitHub organization, with
         * `host/` in front on a GitHub Enterprise host. Each is spelled as GitHub spells it now,
         * and the list is sorted by code point after lowercasing.
         */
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

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("bundle_repositories")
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
         * Returns an immutable instance of [BetaClaudeTagBundleRepositories].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .bundleId()
         * .readOnlyRepositories()
         * .repositories()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagBundleRepositories =
            BetaClaudeTagBundleRepositories(
                checkRequired("bundleId", bundleId),
                checkRequired("readOnlyRepositories", readOnlyRepositories).map {
                    it.toImmutable()
                },
                checkRequired("repositories", repositories).map { it.toImmutable() },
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
    fun validate(): BetaClaudeTagBundleRepositories = apply {
        if (validated) {
            return@apply
        }

        bundleId()
        readOnlyRepositories()
        repositories()
        _type().let {
            if (it != JsonValue.from("bundle_repositories")) {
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
        (if (bundleId.asKnown().isPresent) 1 else 0) +
            (readOnlyRepositories.asKnown().getOrNull()?.size ?: 0) +
            (repositories.asKnown().getOrNull()?.size ?: 0) +
            type.let { if (it == JsonValue.from("bundle_repositories")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleRepositories &&
            bundleId == other.bundleId &&
            readOnlyRepositories == other.readOnlyRepositories &&
            repositories == other.repositories &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(bundleId, readOnlyRepositories, repositories, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagBundleRepositories{bundleId=$bundleId, readOnlyRepositories=$readOnlyRepositories, repositories=$repositories, type=$type, additionalProperties=$additionalProperties}"
}

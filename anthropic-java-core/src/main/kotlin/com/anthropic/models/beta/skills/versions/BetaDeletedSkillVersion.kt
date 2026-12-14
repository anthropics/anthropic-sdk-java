package com.anthropic.models.beta.skills.versions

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

class BetaDeletedSkillVersion
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val skillVersionId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skill_version_id")
        @ExcludeMissing
        skillVersionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(id, skillVersionId, type, mutableMapOf())

    /**
     * Unique identifier for this Skill Version. The id addresses the version in paths and pins it
     * in references.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("Use `skill_version_id` instead; `id` always has the same value.")
    fun id(): String = id.getRequired("id")

    /**
     * ID of the deleted Skill Version.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun skillVersionId(): String = skillVersionId.getRequired("skill_version_id")

    /**
     * Deleted object type.
     *
     * For Skill Versions, this is always `"skill_version_deleted"`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("skill_version_deleted")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("Use `skill_version_id` instead; `id` always has the same value.")
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [skillVersionId].
     *
     * Unlike [skillVersionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skill_version_id")
    @ExcludeMissing
    fun _skillVersionId(): JsonField<String> = skillVersionId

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
         * Returns a mutable builder for constructing an instance of [BetaDeletedSkillVersion].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .skillVersionId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaDeletedSkillVersion]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var skillVersionId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("skill_version_deleted")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaDeletedSkillVersion: BetaDeletedSkillVersion) = apply {
            id = betaDeletedSkillVersion.id
            skillVersionId = betaDeletedSkillVersion.skillVersionId
            type = betaDeletedSkillVersion.type
            additionalProperties = betaDeletedSkillVersion.additionalProperties.toMutableMap()
        }

        /**
         * Unique identifier for this Skill Version. The id addresses the version in paths and pins
         * it in references.
         */
        @Deprecated("Use `skill_version_id` instead; `id` always has the same value.")
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        @Deprecated("Use `skill_version_id` instead; `id` always has the same value.")
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** ID of the deleted Skill Version. */
        fun skillVersionId(skillVersionId: String) = skillVersionId(JsonField.of(skillVersionId))

        /**
         * Sets [Builder.skillVersionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skillVersionId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun skillVersionId(skillVersionId: JsonField<String>) = apply {
            this.skillVersionId = skillVersionId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("skill_version_deleted")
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
         * Returns an immutable instance of [BetaDeletedSkillVersion].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .skillVersionId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaDeletedSkillVersion =
            BetaDeletedSkillVersion(
                checkRequired("id", id),
                checkRequired("skillVersionId", skillVersionId),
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
    fun validate(): BetaDeletedSkillVersion = apply {
        if (validated) {
            return@apply
        }

        id()
        skillVersionId()
        _type().let {
            if (it != JsonValue.from("skill_version_deleted")) {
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (skillVersionId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("skill_version_deleted")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaDeletedSkillVersion &&
            id == other.id &&
            skillVersionId == other.skillVersionId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, skillVersionId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaDeletedSkillVersion{id=$id, skillVersionId=$skillVersionId, type=$type, additionalProperties=$additionalProperties}"
}

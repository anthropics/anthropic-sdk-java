package com.anthropic.models.beta.bedrock.agents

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

/** An IAM user. */
class BetaManagedAgentsIamUserActor
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val arn: JsonField<String>,
    private val iamUserId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("arn") @ExcludeMissing arn: JsonField<String> = JsonMissing.of(),
        @JsonProperty("iam_user_id")
        @ExcludeMissing
        iamUserId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(arn, iamUserId, type, mutableMapOf())

    /**
     * The IAM user's ARN at the time of the request. Renaming the user changes its ARN and not its
     * ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun arn(): String = arn.getRequired("arn")

    /**
     * The IAM user's unique ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun iamUserId(): String = iamUserId.getRequired("iam_user_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("iam_user_actor")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [arn].
     *
     * Unlike [arn], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("arn") @ExcludeMissing fun _arn(): JsonField<String> = arn

    /**
     * Returns the raw JSON value of [iamUserId].
     *
     * Unlike [iamUserId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("iam_user_id") @ExcludeMissing fun _iamUserId(): JsonField<String> = iamUserId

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
         * [BetaManagedAgentsIamUserActor].
         *
         * The following fields are required:
         * ```java
         * .arn()
         * .iamUserId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsIamUserActor]. */
    class Builder internal constructor() {

        private var arn: JsonField<String>? = null
        private var iamUserId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("iam_user_actor")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaManagedAgentsIamUserActor: BetaManagedAgentsIamUserActor) = apply {
            arn = betaManagedAgentsIamUserActor.arn
            iamUserId = betaManagedAgentsIamUserActor.iamUserId
            type = betaManagedAgentsIamUserActor.type
            additionalProperties = betaManagedAgentsIamUserActor.additionalProperties.toMutableMap()
        }

        /**
         * The IAM user's ARN at the time of the request. Renaming the user changes its ARN and not
         * its ID.
         */
        fun arn(arn: String) = arn(JsonField.of(arn))

        /**
         * Sets [Builder.arn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.arn] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun arn(arn: JsonField<String>) = apply { this.arn = arn }

        /** The IAM user's unique ID. */
        fun iamUserId(iamUserId: String) = iamUserId(JsonField.of(iamUserId))

        /**
         * Sets [Builder.iamUserId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.iamUserId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun iamUserId(iamUserId: JsonField<String>) = apply { this.iamUserId = iamUserId }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("iam_user_actor")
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
         * Returns an immutable instance of [BetaManagedAgentsIamUserActor].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .arn()
         * .iamUserId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsIamUserActor =
            BetaManagedAgentsIamUserActor(
                checkRequired("arn", arn),
                checkRequired("iamUserId", iamUserId),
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
    fun validate(): BetaManagedAgentsIamUserActor = apply {
        if (validated) {
            return@apply
        }

        arn()
        iamUserId()
        _type().let {
            if (it != JsonValue.from("iam_user_actor")) {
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
        (if (arn.asKnown().isPresent) 1 else 0) +
            (if (iamUserId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("iam_user_actor")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsIamUserActor &&
            arn == other.arn &&
            iamUserId == other.iamUserId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(arn, iamUserId, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsIamUserActor{arn=$arn, iamUserId=$iamUserId, type=$type, additionalProperties=$additionalProperties}"
}

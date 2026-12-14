package com.anthropic.models.beta.messages.batches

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

class BetaDeletedMessageBatch
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val messageBatchId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("message_batch_id")
        @ExcludeMissing
        messageBatchId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(id, messageBatchId, type, mutableMapOf())

    /**
     * ID of the Message Batch.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("Use `message_batch_id` instead; `id` always has the same value.")
    fun id(): String = id.getRequired("id")

    /**
     * ID of the Message Batch.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun messageBatchId(): String = messageBatchId.getRequired("message_batch_id")

    /**
     * Deleted object type.
     *
     * For Message Batches, this is always `"message_batch_deleted"`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("message_batch_deleted")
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
    @Deprecated("Use `message_batch_id` instead; `id` always has the same value.")
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [messageBatchId].
     *
     * Unlike [messageBatchId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message_batch_id")
    @ExcludeMissing
    fun _messageBatchId(): JsonField<String> = messageBatchId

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
         * Returns a mutable builder for constructing an instance of [BetaDeletedMessageBatch].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .messageBatchId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaDeletedMessageBatch]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var messageBatchId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("message_batch_deleted")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaDeletedMessageBatch: BetaDeletedMessageBatch) = apply {
            id = betaDeletedMessageBatch.id
            messageBatchId = betaDeletedMessageBatch.messageBatchId
            type = betaDeletedMessageBatch.type
            additionalProperties = betaDeletedMessageBatch.additionalProperties.toMutableMap()
        }

        /** ID of the Message Batch. */
        @Deprecated("Use `message_batch_id` instead; `id` always has the same value.")
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        @Deprecated("Use `message_batch_id` instead; `id` always has the same value.")
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** ID of the Message Batch. */
        fun messageBatchId(messageBatchId: String) = messageBatchId(JsonField.of(messageBatchId))

        /**
         * Sets [Builder.messageBatchId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messageBatchId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun messageBatchId(messageBatchId: JsonField<String>) = apply {
            this.messageBatchId = messageBatchId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("message_batch_deleted")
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
         * Returns an immutable instance of [BetaDeletedMessageBatch].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .messageBatchId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaDeletedMessageBatch =
            BetaDeletedMessageBatch(
                checkRequired("id", id),
                checkRequired("messageBatchId", messageBatchId),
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
    fun validate(): BetaDeletedMessageBatch = apply {
        if (validated) {
            return@apply
        }

        id()
        messageBatchId()
        _type().let {
            if (it != JsonValue.from("message_batch_deleted")) {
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
            (if (messageBatchId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("message_batch_deleted")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaDeletedMessageBatch &&
            id == other.id &&
            messageBatchId == other.messageBatchId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, messageBatchId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaDeletedMessageBatch{id=$id, messageBatchId=$messageBatchId, type=$type, additionalProperties=$additionalProperties}"
}

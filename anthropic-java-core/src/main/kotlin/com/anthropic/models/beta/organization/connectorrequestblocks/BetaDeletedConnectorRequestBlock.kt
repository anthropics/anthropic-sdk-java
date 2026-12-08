package com.anthropic.models.beta.organization.connectorrequestblocks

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

class BetaDeletedConnectorRequestBlock
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val directoryConnectorId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("directory_connector_id")
        @ExcludeMissing
        directoryConnectorId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(directoryConnectorId, type, mutableMapOf())

    /**
     * The directory connector whose block was removed (prefixed `mcpd_`).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun directoryConnectorId(): String = directoryConnectorId.getRequired("directory_connector_id")

    /**
     * Object type. Always `connector_request_block_deleted`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("connector_request_block_deleted")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [directoryConnectorId].
     *
     * Unlike [directoryConnectorId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("directory_connector_id")
    @ExcludeMissing
    fun _directoryConnectorId(): JsonField<String> = directoryConnectorId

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
         * [BetaDeletedConnectorRequestBlock].
         *
         * The following fields are required:
         * ```java
         * .directoryConnectorId()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaDeletedConnectorRequestBlock] with the required
         * [directoryConnectorId] set to the given value.
         */
        @JvmStatic
        fun of(directoryConnectorId: String) =
            builder().directoryConnectorId(directoryConnectorId).build()
    }

    /** A builder for [BetaDeletedConnectorRequestBlock]. */
    class Builder internal constructor() {

        private var directoryConnectorId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("connector_request_block_deleted")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaDeletedConnectorRequestBlock: BetaDeletedConnectorRequestBlock) =
            apply {
                directoryConnectorId = betaDeletedConnectorRequestBlock.directoryConnectorId
                type = betaDeletedConnectorRequestBlock.type
                additionalProperties =
                    betaDeletedConnectorRequestBlock.additionalProperties.toMutableMap()
            }

        /** The directory connector whose block was removed (prefixed `mcpd_`). */
        fun directoryConnectorId(directoryConnectorId: String) =
            directoryConnectorId(JsonField.of(directoryConnectorId))

        /**
         * Sets [Builder.directoryConnectorId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.directoryConnectorId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun directoryConnectorId(directoryConnectorId: JsonField<String>) = apply {
            this.directoryConnectorId = directoryConnectorId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("connector_request_block_deleted")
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
         * Returns an immutable instance of [BetaDeletedConnectorRequestBlock].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .directoryConnectorId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaDeletedConnectorRequestBlock =
            BetaDeletedConnectorRequestBlock(
                checkRequired("directoryConnectorId", directoryConnectorId),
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
    fun validate(): BetaDeletedConnectorRequestBlock = apply {
        if (validated) {
            return@apply
        }

        directoryConnectorId()
        _type().let {
            if (it != JsonValue.from("connector_request_block_deleted")) {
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
        (if (directoryConnectorId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("connector_request_block_deleted")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaDeletedConnectorRequestBlock &&
            directoryConnectorId == other.directoryConnectorId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(directoryConnectorId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaDeletedConnectorRequestBlock{directoryConnectorId=$directoryConnectorId, type=$type, additionalProperties=$additionalProperties}"
}

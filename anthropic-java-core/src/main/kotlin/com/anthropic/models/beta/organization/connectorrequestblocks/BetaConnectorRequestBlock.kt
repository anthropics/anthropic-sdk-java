package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.organization.connectors.BetaDirectoryConnector
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/**
 * Stops the organization's members from asking for one directory connector. It has no ID of its own
 * and is addressed by `directory_connector.id`.
 */
class BetaConnectorRequestBlock
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val createdAt: JsonField<OffsetDateTime>,
    private val directoryConnector: JsonField<BetaDirectoryConnector>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("directory_connector")
        @ExcludeMissing
        directoryConnector: JsonField<BetaDirectoryConnector> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(createdAt, directoryConnector, type, mutableMapOf())

    /**
     * RFC 3339 datetime string: when the block was last set. Setting a block through this API when
     * one is already present does not change it, and an owner who declines the connector with a
     * block again in claude.ai moves it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The blocked directory connector. When the connector directory does not show the listing to
     * the organization, only `id` is set.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun directoryConnector(): BetaDirectoryConnector =
        directoryConnector.getRequired("directory_connector")

    /**
     * Object type. Always `connector_request_block`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("connector_request_block")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [directoryConnector].
     *
     * Unlike [directoryConnector], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("directory_connector")
    @ExcludeMissing
    fun _directoryConnector(): JsonField<BetaDirectoryConnector> = directoryConnector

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
         * Returns a mutable builder for constructing an instance of [BetaConnectorRequestBlock].
         *
         * The following fields are required:
         * ```java
         * .createdAt()
         * .directoryConnector()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaConnectorRequestBlock]. */
    class Builder internal constructor() {

        private var createdAt: JsonField<OffsetDateTime>? = null
        private var directoryConnector: JsonField<BetaDirectoryConnector>? = null
        private var type: JsonValue = JsonValue.from("connector_request_block")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaConnectorRequestBlock: BetaConnectorRequestBlock) = apply {
            createdAt = betaConnectorRequestBlock.createdAt
            directoryConnector = betaConnectorRequestBlock.directoryConnector
            type = betaConnectorRequestBlock.type
            additionalProperties = betaConnectorRequestBlock.additionalProperties.toMutableMap()
        }

        /**
         * RFC 3339 datetime string: when the block was last set. Setting a block through this API
         * when one is already present does not change it, and an owner who declines the connector
         * with a block again in claude.ai moves it.
         */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * The blocked directory connector. When the connector directory does not show the listing
         * to the organization, only `id` is set.
         */
        fun directoryConnector(directoryConnector: BetaDirectoryConnector) =
            directoryConnector(JsonField.of(directoryConnector))

        /**
         * Sets [Builder.directoryConnector] to an arbitrary JSON value.
         *
         * You should usually call [Builder.directoryConnector] with a well-typed
         * [BetaDirectoryConnector] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun directoryConnector(directoryConnector: JsonField<BetaDirectoryConnector>) = apply {
            this.directoryConnector = directoryConnector
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("connector_request_block")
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
         * Returns an immutable instance of [BetaConnectorRequestBlock].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .createdAt()
         * .directoryConnector()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaConnectorRequestBlock =
            BetaConnectorRequestBlock(
                checkRequired("createdAt", createdAt),
                checkRequired("directoryConnector", directoryConnector),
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
    fun validate(): BetaConnectorRequestBlock = apply {
        if (validated) {
            return@apply
        }

        createdAt()
        directoryConnector().validate()
        _type().let {
            if (it != JsonValue.from("connector_request_block")) {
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
        (if (createdAt.asKnown().isPresent) 1 else 0) +
            (directoryConnector.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("connector_request_block")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnectorRequestBlock &&
            createdAt == other.createdAt &&
            directoryConnector == other.directoryConnector &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(createdAt, directoryConnector, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaConnectorRequestBlock{createdAt=$createdAt, directoryConnector=$directoryConnector, type=$type, additionalProperties=$additionalProperties}"
}

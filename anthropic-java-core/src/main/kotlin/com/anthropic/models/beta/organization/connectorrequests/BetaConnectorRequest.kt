package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.organization.connectors.BetaConnectorApiActor
import com.anthropic.models.beta.organization.connectors.BetaConnectorUserActor
import com.anthropic.models.beta.organization.connectors.BetaDirectoryConnector
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The requests the organization's current members made for one directory connector, gathered into
 * one object. It has no ID of its own and is addressed by `directory_connector.id`.
 */
class BetaConnectorRequest
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val blocked: JsonField<Boolean>,
    private val connectorId: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val directoryConnector: JsonField<BetaDirectoryConnector>,
    private val latestRequestedAt: JsonField<OffsetDateTime>,
    private val resolutionId: JsonField<String>,
    private val resolvedAt: JsonField<OffsetDateTime>,
    private val resolvedBy: JsonField<BetaConnectorRequestResolvedBy>,
    private val status: JsonField<BetaConnectorRequestStatus>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("blocked") @ExcludeMissing blocked: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("connector_id")
        @ExcludeMissing
        connectorId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("directory_connector")
        @ExcludeMissing
        directoryConnector: JsonField<BetaDirectoryConnector> = JsonMissing.of(),
        @JsonProperty("latest_requested_at")
        @ExcludeMissing
        latestRequestedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("resolution_id")
        @ExcludeMissing
        resolutionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("resolved_at")
        @ExcludeMissing
        resolvedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("resolved_by")
        @ExcludeMissing
        resolvedBy: JsonField<BetaConnectorRequestResolvedBy> = JsonMissing.of(),
        @JsonProperty("status")
        @ExcludeMissing
        status: JsonField<BetaConnectorRequestStatus> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(
        blocked,
        connectorId,
        createdAt,
        directoryConnector,
        latestRequestedAt,
        resolutionId,
        resolvedAt,
        resolvedBy,
        status,
        type,
        mutableMapOf(),
    )

    /**
     * Whether a Connector Request Block is set on the connector, so that members cannot ask for it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun blocked(): Boolean = blocked.getRequired("blocked")

    /**
     * ID of the organization's Connector for this listing (prefixed `mcpsrv_`), however it was
     * added. null while the organization has none, including after it removed one.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun connectorId(): Optional<String> = connectorId.getOptional("connector_id")

    /**
     * RFC 3339 datetime string: when the earliest of its current requesters asked.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The directory connector the members asked for.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun directoryConnector(): BetaDirectoryConnector =
        directoryConnector.getRequired("directory_connector")

    /**
     * RFC 3339 datetime string: when a member most recently asked.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun latestRequestedAt(): OffsetDateTime = latestRequestedAt.getRequired("latest_requested_at")

    /**
     * Identifies the decision that `status` reports (prefixed `rsln_`); the same on every requester
     * that decision answered. null while `pending`, or when that decision was made before decisions
     * had identifiers.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resolutionId(): Optional<String> = resolutionId.getOptional("resolution_id")

    /**
     * RFC 3339 datetime string: when the decision that `status` reports was made; null while
     * `pending`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resolvedAt(): Optional<OffsetDateTime> = resolvedAt.getOptional("resolved_at")

    /**
     * Who made the decision that `status` reports: an `api_actor` for an Admin API key, named even
     * after the key is deleted, or a `user_actor` for an owner in claude.ai. null while `pending`,
     * when the deciding owner has left the organization or deleted their account, or when Anthropic
     * enabled the connector.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resolvedBy(): Optional<BetaConnectorRequestResolvedBy> =
        resolvedBy.getOptional("resolved_by")

    /**
     * `pending` while any member is waiting for a decision; otherwise the most recent decision,
     * `approved` or `denied`, whether made through this API or in claude.ai. It reports the
     * requests, not whether the connector is enabled now.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): BetaConnectorRequestStatus = status.getRequired("status")

    /**
     * Object type. Always `connector_request`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("connector_request")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [blocked].
     *
     * Unlike [blocked], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("blocked") @ExcludeMissing fun _blocked(): JsonField<Boolean> = blocked

    /**
     * Returns the raw JSON value of [connectorId].
     *
     * Unlike [connectorId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("connector_id")
    @ExcludeMissing
    fun _connectorId(): JsonField<String> = connectorId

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

    /**
     * Returns the raw JSON value of [latestRequestedAt].
     *
     * Unlike [latestRequestedAt], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("latest_requested_at")
    @ExcludeMissing
    fun _latestRequestedAt(): JsonField<OffsetDateTime> = latestRequestedAt

    /**
     * Returns the raw JSON value of [resolutionId].
     *
     * Unlike [resolutionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resolution_id")
    @ExcludeMissing
    fun _resolutionId(): JsonField<String> = resolutionId

    /**
     * Returns the raw JSON value of [resolvedAt].
     *
     * Unlike [resolvedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resolved_at")
    @ExcludeMissing
    fun _resolvedAt(): JsonField<OffsetDateTime> = resolvedAt

    /**
     * Returns the raw JSON value of [resolvedBy].
     *
     * Unlike [resolvedBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resolved_by")
    @ExcludeMissing
    fun _resolvedBy(): JsonField<BetaConnectorRequestResolvedBy> = resolvedBy

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<BetaConnectorRequestStatus> = status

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
         * Returns a mutable builder for constructing an instance of [BetaConnectorRequest].
         *
         * The following fields are required:
         * ```java
         * .blocked()
         * .connectorId()
         * .createdAt()
         * .directoryConnector()
         * .latestRequestedAt()
         * .resolutionId()
         * .resolvedAt()
         * .resolvedBy()
         * .status()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaConnectorRequest]. */
    class Builder internal constructor() {

        private var blocked: JsonField<Boolean>? = null
        private var connectorId: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var directoryConnector: JsonField<BetaDirectoryConnector>? = null
        private var latestRequestedAt: JsonField<OffsetDateTime>? = null
        private var resolutionId: JsonField<String>? = null
        private var resolvedAt: JsonField<OffsetDateTime>? = null
        private var resolvedBy: JsonField<BetaConnectorRequestResolvedBy>? = null
        private var status: JsonField<BetaConnectorRequestStatus>? = null
        private var type: JsonValue = JsonValue.from("connector_request")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaConnectorRequest: BetaConnectorRequest) = apply {
            blocked = betaConnectorRequest.blocked
            connectorId = betaConnectorRequest.connectorId
            createdAt = betaConnectorRequest.createdAt
            directoryConnector = betaConnectorRequest.directoryConnector
            latestRequestedAt = betaConnectorRequest.latestRequestedAt
            resolutionId = betaConnectorRequest.resolutionId
            resolvedAt = betaConnectorRequest.resolvedAt
            resolvedBy = betaConnectorRequest.resolvedBy
            status = betaConnectorRequest.status
            type = betaConnectorRequest.type
            additionalProperties = betaConnectorRequest.additionalProperties.toMutableMap()
        }

        /**
         * Whether a Connector Request Block is set on the connector, so that members cannot ask for
         * it.
         */
        fun blocked(blocked: Boolean) = blocked(JsonField.of(blocked))

        /**
         * Sets [Builder.blocked] to an arbitrary JSON value.
         *
         * You should usually call [Builder.blocked] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun blocked(blocked: JsonField<Boolean>) = apply { this.blocked = blocked }

        /**
         * ID of the organization's Connector for this listing (prefixed `mcpsrv_`), however it was
         * added. null while the organization has none, including after it removed one.
         */
        fun connectorId(connectorId: String?) = connectorId(JsonField.ofNullable(connectorId))

        /** Alias for calling [Builder.connectorId] with `connectorId.orElse(null)`. */
        fun connectorId(connectorId: Optional<String>) = connectorId(connectorId.getOrNull())

        /**
         * Sets [Builder.connectorId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectorId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun connectorId(connectorId: JsonField<String>) = apply { this.connectorId = connectorId }

        /** RFC 3339 datetime string: when the earliest of its current requesters asked. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The directory connector the members asked for. */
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

        /** RFC 3339 datetime string: when a member most recently asked. */
        fun latestRequestedAt(latestRequestedAt: OffsetDateTime) =
            latestRequestedAt(JsonField.of(latestRequestedAt))

        /**
         * Sets [Builder.latestRequestedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.latestRequestedAt] with a well-typed [OffsetDateTime]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun latestRequestedAt(latestRequestedAt: JsonField<OffsetDateTime>) = apply {
            this.latestRequestedAt = latestRequestedAt
        }

        /**
         * Identifies the decision that `status` reports (prefixed `rsln_`); the same on every
         * requester that decision answered. null while `pending`, or when that decision was made
         * before decisions had identifiers.
         */
        fun resolutionId(resolutionId: String?) = resolutionId(JsonField.ofNullable(resolutionId))

        /** Alias for calling [Builder.resolutionId] with `resolutionId.orElse(null)`. */
        fun resolutionId(resolutionId: Optional<String>) = resolutionId(resolutionId.getOrNull())

        /**
         * Sets [Builder.resolutionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resolutionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun resolutionId(resolutionId: JsonField<String>) = apply {
            this.resolutionId = resolutionId
        }

        /**
         * RFC 3339 datetime string: when the decision that `status` reports was made; null while
         * `pending`.
         */
        fun resolvedAt(resolvedAt: OffsetDateTime?) = resolvedAt(JsonField.ofNullable(resolvedAt))

        /** Alias for calling [Builder.resolvedAt] with `resolvedAt.orElse(null)`. */
        fun resolvedAt(resolvedAt: Optional<OffsetDateTime>) = resolvedAt(resolvedAt.getOrNull())

        /**
         * Sets [Builder.resolvedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resolvedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun resolvedAt(resolvedAt: JsonField<OffsetDateTime>) = apply {
            this.resolvedAt = resolvedAt
        }

        /**
         * Who made the decision that `status` reports: an `api_actor` for an Admin API key, named
         * even after the key is deleted, or a `user_actor` for an owner in claude.ai. null while
         * `pending`, when the deciding owner has left the organization or deleted their account, or
         * when Anthropic enabled the connector.
         */
        fun resolvedBy(resolvedBy: BetaConnectorRequestResolvedBy?) =
            resolvedBy(JsonField.ofNullable(resolvedBy))

        /** Alias for calling [Builder.resolvedBy] with `resolvedBy.orElse(null)`. */
        fun resolvedBy(resolvedBy: Optional<BetaConnectorRequestResolvedBy>) =
            resolvedBy(resolvedBy.getOrNull())

        /**
         * Sets [Builder.resolvedBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resolvedBy] with a well-typed
         * [BetaConnectorRequestResolvedBy] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun resolvedBy(resolvedBy: JsonField<BetaConnectorRequestResolvedBy>) = apply {
            this.resolvedBy = resolvedBy
        }

        /**
         * Alias for calling [resolvedBy] with
         * `BetaConnectorRequestResolvedBy.ofUserActor(userActor)`.
         */
        fun resolvedBy(userActor: BetaConnectorUserActor) =
            resolvedBy(BetaConnectorRequestResolvedBy.ofUserActor(userActor))

        /**
         * Alias for calling [resolvedBy] with
         * `BetaConnectorRequestResolvedBy.ofApiActor(apiActor)`.
         */
        fun resolvedBy(apiActor: BetaConnectorApiActor) =
            resolvedBy(BetaConnectorRequestResolvedBy.ofApiActor(apiActor))

        /**
         * Alias for calling [resolvedBy] with the following:
         * ```java
         * BetaConnectorApiActor.builder()
         *     .apiKeyId(apiKeyId)
         *     .build()
         * ```
         */
        fun apiActorResolvedBy(apiKeyId: String) =
            resolvedBy(BetaConnectorApiActor.builder().apiKeyId(apiKeyId).build())

        /**
         * `pending` while any member is waiting for a decision; otherwise the most recent decision,
         * `approved` or `denied`, whether made through this API or in claude.ai. It reports the
         * requests, not whether the connector is enabled now.
         */
        fun status(status: BetaConnectorRequestStatus) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [BetaConnectorRequestStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun status(status: JsonField<BetaConnectorRequestStatus>) = apply { this.status = status }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("connector_request")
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
         * Returns an immutable instance of [BetaConnectorRequest].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .blocked()
         * .connectorId()
         * .createdAt()
         * .directoryConnector()
         * .latestRequestedAt()
         * .resolutionId()
         * .resolvedAt()
         * .resolvedBy()
         * .status()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaConnectorRequest =
            BetaConnectorRequest(
                checkRequired("blocked", blocked),
                checkRequired("connectorId", connectorId),
                checkRequired("createdAt", createdAt),
                checkRequired("directoryConnector", directoryConnector),
                checkRequired("latestRequestedAt", latestRequestedAt),
                checkRequired("resolutionId", resolutionId),
                checkRequired("resolvedAt", resolvedAt),
                checkRequired("resolvedBy", resolvedBy),
                checkRequired("status", status),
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
    fun validate(): BetaConnectorRequest = apply {
        if (validated) {
            return@apply
        }

        blocked()
        connectorId()
        createdAt()
        directoryConnector().validate()
        latestRequestedAt()
        resolutionId()
        resolvedAt()
        resolvedBy().ifPresent { it.validate() }
        status().validate()
        _type().let {
            if (it != JsonValue.from("connector_request")) {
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
        (if (blocked.asKnown().isPresent) 1 else 0) +
            (if (connectorId.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (directoryConnector.asKnown().getOrNull()?.validity() ?: 0) +
            (if (latestRequestedAt.asKnown().isPresent) 1 else 0) +
            (if (resolutionId.asKnown().isPresent) 1 else 0) +
            (if (resolvedAt.asKnown().isPresent) 1 else 0) +
            (resolvedBy.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("connector_request")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnectorRequest &&
            blocked == other.blocked &&
            connectorId == other.connectorId &&
            createdAt == other.createdAt &&
            directoryConnector == other.directoryConnector &&
            latestRequestedAt == other.latestRequestedAt &&
            resolutionId == other.resolutionId &&
            resolvedAt == other.resolvedAt &&
            resolvedBy == other.resolvedBy &&
            status == other.status &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            blocked,
            connectorId,
            createdAt,
            directoryConnector,
            latestRequestedAt,
            resolutionId,
            resolvedAt,
            resolvedBy,
            status,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaConnectorRequest{blocked=$blocked, connectorId=$connectorId, createdAt=$createdAt, directoryConnector=$directoryConnector, latestRequestedAt=$latestRequestedAt, resolutionId=$resolutionId, resolvedAt=$resolvedAt, resolvedBy=$resolvedBy, status=$status, type=$type, additionalProperties=$additionalProperties}"
}

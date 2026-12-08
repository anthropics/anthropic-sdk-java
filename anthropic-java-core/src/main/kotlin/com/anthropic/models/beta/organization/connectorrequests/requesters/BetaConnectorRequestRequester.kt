package com.anthropic.models.beta.organization.connectorrequests.requesters

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestResolvedBy
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestStatus
import com.anthropic.models.beta.organization.connectors.BetaConnectorApiActor
import com.anthropic.models.beta.organization.connectors.BetaConnectorUserActor
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * One member's request for the connector, listed under its Connector Request. A member who asked
 * again after a decision appears once per request. It has no ID.
 */
class BetaConnectorRequestRequester
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val actor: JsonField<Actor>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val directoryConnectorId: JsonField<String>,
    private val resolutionId: JsonField<String>,
    private val resolvedAt: JsonField<OffsetDateTime>,
    private val resolvedBy: JsonField<BetaConnectorRequestResolvedBy>,
    private val status: JsonField<BetaConnectorRequestStatus>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("actor") @ExcludeMissing actor: JsonField<Actor> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("directory_connector_id")
        @ExcludeMissing
        directoryConnectorId: JsonField<String> = JsonMissing.of(),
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
        actor,
        createdAt,
        directoryConnectorId,
        resolutionId,
        resolvedAt,
        resolvedBy,
        status,
        type,
        mutableMapOf(),
    )

    /**
     * The member who asked, as a `user_actor`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun actor(): Actor = actor.getRequired("actor")

    /**
     * RFC 3339 datetime string: when the member asked.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The Connector Request this entry belongs to: the directory connector's ID (prefixed `mcpd_`).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun directoryConnectorId(): String = directoryConnectorId.getRequired("directory_connector_id")

    /**
     * Identifies the decision that answered this request (prefixed `rsln_`), as on a Connector
     * Request's `resolution_id`, and null in the same cases.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resolutionId(): Optional<String> = resolutionId.getOptional("resolution_id")

    /**
     * RFC 3339 datetime string: when this request was decided; null while `pending`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resolvedAt(): Optional<OffsetDateTime> = resolvedAt.getOptional("resolved_at")

    /**
     * Who decided this request, as on a Connector Request's `resolved_by`, and null in the same
     * cases.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resolvedBy(): Optional<BetaConnectorRequestResolvedBy> =
        resolvedBy.getOptional("resolved_by")

    /**
     * `pending` until this request is decided, then `approved` or `denied`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): BetaConnectorRequestStatus = status.getRequired("status")

    /**
     * Object type. Always `connector_request_requester`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("connector_request_requester")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [actor].
     *
     * Unlike [actor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("actor") @ExcludeMissing fun _actor(): JsonField<Actor> = actor

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [directoryConnectorId].
     *
     * Unlike [directoryConnectorId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("directory_connector_id")
    @ExcludeMissing
    fun _directoryConnectorId(): JsonField<String> = directoryConnectorId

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
         * Returns a mutable builder for constructing an instance of
         * [BetaConnectorRequestRequester].
         *
         * The following fields are required:
         * ```java
         * .actor()
         * .createdAt()
         * .directoryConnectorId()
         * .resolutionId()
         * .resolvedAt()
         * .resolvedBy()
         * .status()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaConnectorRequestRequester]. */
    class Builder internal constructor() {

        private var actor: JsonField<Actor>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var directoryConnectorId: JsonField<String>? = null
        private var resolutionId: JsonField<String>? = null
        private var resolvedAt: JsonField<OffsetDateTime>? = null
        private var resolvedBy: JsonField<BetaConnectorRequestResolvedBy>? = null
        private var status: JsonField<BetaConnectorRequestStatus>? = null
        private var type: JsonValue = JsonValue.from("connector_request_requester")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaConnectorRequestRequester: BetaConnectorRequestRequester) = apply {
            actor = betaConnectorRequestRequester.actor
            createdAt = betaConnectorRequestRequester.createdAt
            directoryConnectorId = betaConnectorRequestRequester.directoryConnectorId
            resolutionId = betaConnectorRequestRequester.resolutionId
            resolvedAt = betaConnectorRequestRequester.resolvedAt
            resolvedBy = betaConnectorRequestRequester.resolvedBy
            status = betaConnectorRequestRequester.status
            type = betaConnectorRequestRequester.type
            additionalProperties = betaConnectorRequestRequester.additionalProperties.toMutableMap()
        }

        /** The member who asked, as a `user_actor`. */
        fun actor(actor: Actor) = actor(JsonField.of(actor))

        /**
         * Sets [Builder.actor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.actor] with a well-typed [Actor] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun actor(actor: JsonField<Actor>) = apply { this.actor = actor }

        /** Alias for calling [actor] with `Actor.ofUser(user)`. */
        fun actor(user: BetaConnectorUserActor) = actor(Actor.ofUser(user))

        /** Alias for calling [actor] with `Actor.ofApi(api)`. */
        fun actor(api: BetaConnectorApiActor) = actor(Actor.ofApi(api))

        /**
         * Alias for calling [actor] with the following:
         * ```java
         * BetaConnectorApiActor.builder()
         *     .apiKeyId(apiKeyId)
         *     .build()
         * ```
         */
        fun apiActor(apiKeyId: String) =
            actor(BetaConnectorApiActor.builder().apiKeyId(apiKeyId).build())

        /** RFC 3339 datetime string: when the member asked. */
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
         * The Connector Request this entry belongs to: the directory connector's ID (prefixed
         * `mcpd_`).
         */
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
         * Identifies the decision that answered this request (prefixed `rsln_`), as on a Connector
         * Request's `resolution_id`, and null in the same cases.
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

        /** RFC 3339 datetime string: when this request was decided; null while `pending`. */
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
         * Who decided this request, as on a Connector Request's `resolved_by`, and null in the same
         * cases.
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

        /** `pending` until this request is decided, then `approved` or `denied`. */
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
         * JsonValue.from("connector_request_requester")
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
         * Returns an immutable instance of [BetaConnectorRequestRequester].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .actor()
         * .createdAt()
         * .directoryConnectorId()
         * .resolutionId()
         * .resolvedAt()
         * .resolvedBy()
         * .status()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaConnectorRequestRequester =
            BetaConnectorRequestRequester(
                checkRequired("actor", actor),
                checkRequired("createdAt", createdAt),
                checkRequired("directoryConnectorId", directoryConnectorId),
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
    fun validate(): BetaConnectorRequestRequester = apply {
        if (validated) {
            return@apply
        }

        actor().validate()
        createdAt()
        directoryConnectorId()
        resolutionId()
        resolvedAt()
        resolvedBy().ifPresent { it.validate() }
        status().validate()
        _type().let {
            if (it != JsonValue.from("connector_request_requester")) {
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
        (actor.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (directoryConnectorId.asKnown().isPresent) 1 else 0) +
            (if (resolutionId.asKnown().isPresent) 1 else 0) +
            (if (resolvedAt.asKnown().isPresent) 1 else 0) +
            (resolvedBy.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("connector_request_requester")) 1 else 0 }

    /** The member who asked, as a `user_actor`. */
    @JsonDeserialize(using = Actor.Deserializer::class)
    @JsonSerialize(using = Actor.Serializer::class)
    class Actor
    private constructor(
        private val user: BetaConnectorUserActor? = null,
        private val api: BetaConnectorApiActor? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                user != null -> Type.USER_ACTOR
                api != null -> Type.API_ACTOR
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        /**
         * A member of the organization, by identity only: their user ID, name and email address.
         */
        fun user(): Optional<BetaConnectorUserActor> = Optional.ofNullable(user)

        /** The Admin API key that acted, identified by its ID. */
        fun api(): Optional<BetaConnectorApiActor> = Optional.ofNullable(api)

        fun isUser(): Boolean = user != null

        fun isApi(): Boolean = api != null

        /**
         * A member of the organization, by identity only: their user ID, name and email address.
         */
        fun asUser(): BetaConnectorUserActor = user.getOrThrow("user")

        /** The Admin API key that acted, identified by its ID. */
        fun asApi(): BetaConnectorApiActor = api.getOrThrow("api")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = actor.accept(new Actor.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitUser(BetaConnectorUserActor user) {
         *         return Optional.of(user.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                user != null -> visitor.visitUser(user)
                api != null -> visitor.visitApi(api)
                else -> visitor.unknown(_json)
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
        fun validate(): Actor = apply {
            if (validated) {
                return@apply
            }

            when {
                user != null -> user.validate()
                api != null -> api.validate()
                else -> throw AnthropicInvalidDataException("Unknown Actor: $_json")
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
            when {
                user != null -> user.validity()
                api != null -> api.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Actor && user == other.user && api == other.api
        }

        override fun hashCode(): Int = Objects.hash(user, api)

        override fun toString(): String =
            when {
                user != null -> "Actor{user=$user}"
                api != null -> "Actor{api=$api}"
                _json != null -> "Actor{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Actor")
            }

        companion object {

            /**
             * A member of the organization, by identity only: their user ID, name and email
             * address.
             */
            @JvmStatic fun ofUser(user: BetaConnectorUserActor) = Actor(user = user)

            /** The Admin API key that acted, identified by its ID. */
            @JvmStatic fun ofApi(api: BetaConnectorApiActor) = Actor(api = api)

            /**
             * Returns an immutable instance of [Actor] whose [ofApi] variant is built from the
             * given required [apiKeyId].
             */
            @JvmStatic fun ofApi(apiKeyId: String) = ofApi(BetaConnectorApiActor.of(apiKeyId))
        }

        /** An interface that defines how to map each variant of [Actor] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * A member of the organization, by identity only: their user ID, name and email
             * address.
             */
            fun visitUser(user: BetaConnectorUserActor): T

            /** The Admin API key that acted, identified by its ID. */
            fun visitApi(api: BetaConnectorApiActor): T

            /**
             * Maps an unknown variant of [Actor] to a value of type [T].
             *
             * An instance of [Actor] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Actor: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Actor>(Actor::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Actor {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "user_actor" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaConnectorUserActor>())?.let {
                            Actor(user = it, _json = json)
                        } ?: Actor(_json = json)
                    }
                    "api_actor" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaConnectorApiActor>())?.let {
                            Actor(api = it, _json = json)
                        } ?: Actor(_json = json)
                    }
                }

                return Actor(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Actor>(Actor::class) {

            override fun serialize(
                value: Actor,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.user != null -> generator.writeObject(value.user)
                    value.api != null -> generator.writeObject(value.api)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Actor")
                }
            }
        }

        class Type private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val USER_ACTOR = Type(JsonField.of("user_actor"))

                @JvmField val API_ACTOR = Type(JsonField.of("api_actor"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "user_actor" -> USER_ACTOR
                        "api_actor" -> API_ACTOR
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                USER_ACTOR,
                API_ACTOR,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                USER_ACTOR,
                API_ACTOR,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    USER_ACTOR -> Value.USER_ACTOR
                    API_ACTOR -> Value.API_ACTOR
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws AnthropicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    USER_ACTOR -> Known.USER_ACTOR
                    API_ACTOR -> Known.API_ACTOR
                    else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws AnthropicInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    AnthropicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnectorRequestRequester &&
            actor == other.actor &&
            createdAt == other.createdAt &&
            directoryConnectorId == other.directoryConnectorId &&
            resolutionId == other.resolutionId &&
            resolvedAt == other.resolvedAt &&
            resolvedBy == other.resolvedBy &&
            status == other.status &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            actor,
            createdAt,
            directoryConnectorId,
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
        "BetaConnectorRequestRequester{actor=$actor, createdAt=$createdAt, directoryConnectorId=$directoryConnectorId, resolutionId=$resolutionId, resolvedAt=$resolvedAt, resolvedBy=$resolvedBy, status=$status, type=$type, additionalProperties=$additionalProperties}"
}

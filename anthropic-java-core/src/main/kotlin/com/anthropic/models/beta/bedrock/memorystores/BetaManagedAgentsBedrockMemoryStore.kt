package com.anthropic.models.beta.bedrock.memorystores

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsIamUserActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRootUserActor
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
 * A `memory_store` on Amazon Bedrock: a named container for agent memories. Attach a store to a
 * session via `resources[]`.
 */
class BetaManagedAgentsBedrockMemoryStore
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val archivedAt: JsonField<OffsetDateTime>,
    private val backend: JsonField<BetaManagedAgentsMemoryStoreBackend>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdBy: JsonField<BetaManagedAgentsCallerIdentity>,
    private val description: JsonField<String>,
    private val metadata: JsonField<Metadata>,
    private val name: JsonField<String>,
    private val resourceArn: JsonField<String>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("archived_at")
        @ExcludeMissing
        archivedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("backend")
        @ExcludeMissing
        backend: JsonField<BetaManagedAgentsMemoryStoreBackend> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by")
        @ExcludeMissing
        createdBy: JsonField<BetaManagedAgentsCallerIdentity> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("resource_arn")
        @ExcludeMissing
        resourceArn: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(
        id,
        archivedAt,
        backend,
        createdAt,
        createdBy,
        description,
        metadata,
        name,
        resourceArn,
        type,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * The unique ID of the memory store (`memstore_...`). Use it to attach the store to a session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * When the memory store was archived. Null if it hasn't been.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun archivedAt(): Optional<OffsetDateTime> = archivedAt.getOptional("archived_at")

    /**
     * Where the store's memories are kept. It never changes.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun backend(): BetaManagedAgentsMemoryStoreBackend = backend.getRequired("backend")

    /**
     * When the memory store was created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The caller that created the memory store. Null when no creator was recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdBy(): Optional<BetaManagedAgentsCallerIdentity> = createdBy.getOptional("created_by")

    /**
     * Free-text description of what the store contains. Empty string when unset.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun description(): String = description.getRequired("description")

    /**
     * Key-value pairs for your own use.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun metadata(): Metadata = metadata.getRequired("metadata")

    /**
     * Human-readable name for the store.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * ARN of the memory store itself, not of an IAM role. It never changes. Null for a store that
     * was created without one.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resourceArn(): Optional<String> = resourceArn.getOptional("resource_arn")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("memory_store")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * When the memory store was last changed. Archiving the store sets it too, the first time only.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [archivedAt].
     *
     * Unlike [archivedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("archived_at")
    @ExcludeMissing
    fun _archivedAt(): JsonField<OffsetDateTime> = archivedAt

    /**
     * Returns the raw JSON value of [backend].
     *
     * Unlike [backend], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("backend")
    @ExcludeMissing
    fun _backend(): JsonField<BetaManagedAgentsMemoryStoreBackend> = backend

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [createdBy].
     *
     * Unlike [createdBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_by")
    @ExcludeMissing
    fun _createdBy(): JsonField<BetaManagedAgentsCallerIdentity> = createdBy

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [resourceArn].
     *
     * Unlike [resourceArn], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resource_arn")
    @ExcludeMissing
    fun _resourceArn(): JsonField<String> = resourceArn

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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
         * [BetaManagedAgentsBedrockMemoryStore].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .archivedAt()
         * .backend()
         * .createdAt()
         * .createdBy()
         * .description()
         * .metadata()
         * .name()
         * .resourceArn()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockMemoryStore]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var archivedAt: JsonField<OffsetDateTime>? = null
        private var backend: JsonField<BetaManagedAgentsMemoryStoreBackend>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdBy: JsonField<BetaManagedAgentsCallerIdentity>? = null
        private var description: JsonField<String>? = null
        private var metadata: JsonField<Metadata>? = null
        private var name: JsonField<String>? = null
        private var resourceArn: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("memory_store")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockMemoryStore: BetaManagedAgentsBedrockMemoryStore
        ) = apply {
            id = betaManagedAgentsBedrockMemoryStore.id
            archivedAt = betaManagedAgentsBedrockMemoryStore.archivedAt
            backend = betaManagedAgentsBedrockMemoryStore.backend
            createdAt = betaManagedAgentsBedrockMemoryStore.createdAt
            createdBy = betaManagedAgentsBedrockMemoryStore.createdBy
            description = betaManagedAgentsBedrockMemoryStore.description
            metadata = betaManagedAgentsBedrockMemoryStore.metadata
            name = betaManagedAgentsBedrockMemoryStore.name
            resourceArn = betaManagedAgentsBedrockMemoryStore.resourceArn
            type = betaManagedAgentsBedrockMemoryStore.type
            updatedAt = betaManagedAgentsBedrockMemoryStore.updatedAt
            additionalProperties =
                betaManagedAgentsBedrockMemoryStore.additionalProperties.toMutableMap()
        }

        /**
         * The unique ID of the memory store (`memstore_...`). Use it to attach the store to a
         * session.
         */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** When the memory store was archived. Null if it hasn't been. */
        fun archivedAt(archivedAt: OffsetDateTime?) = archivedAt(JsonField.ofNullable(archivedAt))

        /** Alias for calling [Builder.archivedAt] with `archivedAt.orElse(null)`. */
        fun archivedAt(archivedAt: Optional<OffsetDateTime>) = archivedAt(archivedAt.getOrNull())

        /**
         * Sets [Builder.archivedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.archivedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun archivedAt(archivedAt: JsonField<OffsetDateTime>) = apply {
            this.archivedAt = archivedAt
        }

        /** Where the store's memories are kept. It never changes. */
        fun backend(backend: BetaManagedAgentsMemoryStoreBackend) = backend(JsonField.of(backend))

        /**
         * Sets [Builder.backend] to an arbitrary JSON value.
         *
         * You should usually call [Builder.backend] with a well-typed
         * [BetaManagedAgentsMemoryStoreBackend] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun backend(backend: JsonField<BetaManagedAgentsMemoryStoreBackend>) = apply {
            this.backend = backend
        }

        /**
         * Alias for calling [backend] with
         * `BetaManagedAgentsMemoryStoreBackend.ofManaged(managed)`.
         */
        fun backend(managed: BetaManagedAgentsManagedMemoryStoreBackend) =
            backend(BetaManagedAgentsMemoryStoreBackend.ofManaged(managed))

        /** When the memory store was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The caller that created the memory store. Null when no creator was recorded. */
        fun createdBy(createdBy: BetaManagedAgentsCallerIdentity?) =
            createdBy(JsonField.ofNullable(createdBy))

        /** Alias for calling [Builder.createdBy] with `createdBy.orElse(null)`. */
        fun createdBy(createdBy: Optional<BetaManagedAgentsCallerIdentity>) =
            createdBy(createdBy.getOrNull())

        /**
         * Sets [Builder.createdBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdBy] with a well-typed
         * [BetaManagedAgentsCallerIdentity] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun createdBy(createdBy: JsonField<BetaManagedAgentsCallerIdentity>) = apply {
            this.createdBy = createdBy
        }

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsCallerIdentity.ofPersonActor(personActor)`.
         */
        fun createdBy(personActor: BetaManagedAgentsPersonActor) =
            createdBy(BetaManagedAgentsCallerIdentity.ofPersonActor(personActor))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor)`.
         */
        fun createdBy(roleActor: BetaManagedAgentsRoleActor) =
            createdBy(BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor)`.
         */
        fun createdBy(iamUserActor: BetaManagedAgentsIamUserActor) =
            createdBy(BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor))

        /**
         * Alias for calling [createdBy] with
         * `BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor)`.
         */
        fun createdBy(rootUserActor: BetaManagedAgentsRootUserActor) =
            createdBy(BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor))

        /**
         * Alias for calling [createdBy] with the following:
         * ```java
         * BetaManagedAgentsRootUserActor.builder()
         *     .arn(arn)
         *     .build()
         * ```
         */
        fun rootUserActorCreatedBy(arn: String) =
            createdBy(BetaManagedAgentsRootUserActor.builder().arn(arn).build())

        /** Free-text description of what the store contains. Empty string when unset. */
        fun description(description: String) = description(JsonField.of(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /** Key-value pairs for your own use. */
        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        /** Human-readable name for the store. */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * ARN of the memory store itself, not of an IAM role. It never changes. Null for a store
         * that was created without one.
         */
        fun resourceArn(resourceArn: String?) = resourceArn(JsonField.ofNullable(resourceArn))

        /** Alias for calling [Builder.resourceArn] with `resourceArn.orElse(null)`. */
        fun resourceArn(resourceArn: Optional<String>) = resourceArn(resourceArn.getOrNull())

        /**
         * Sets [Builder.resourceArn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resourceArn] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun resourceArn(resourceArn: JsonField<String>) = apply { this.resourceArn = resourceArn }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("memory_store")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * When the memory store was last changed. Archiving the store sets it too, the first time
         * only.
         */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [BetaManagedAgentsBedrockMemoryStore].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .archivedAt()
         * .backend()
         * .createdAt()
         * .createdBy()
         * .description()
         * .metadata()
         * .name()
         * .resourceArn()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockMemoryStore =
            BetaManagedAgentsBedrockMemoryStore(
                checkRequired("id", id),
                checkRequired("archivedAt", archivedAt),
                checkRequired("backend", backend),
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("description", description),
                checkRequired("metadata", metadata),
                checkRequired("name", name),
                checkRequired("resourceArn", resourceArn),
                type,
                checkRequired("updatedAt", updatedAt),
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
    fun validate(): BetaManagedAgentsBedrockMemoryStore = apply {
        if (validated) {
            return@apply
        }

        id()
        archivedAt()
        backend().validate()
        createdAt()
        createdBy().ifPresent { it.validate() }
        description()
        metadata().validate()
        name()
        resourceArn()
        _type().let {
            if (it != JsonValue.from("memory_store")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        updatedAt()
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
            (if (archivedAt.asKnown().isPresent) 1 else 0) +
            (backend.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (createdBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (resourceArn.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("memory_store")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    /** Key-value pairs for your own use. */
    class Metadata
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

            /** Returns a mutable builder for constructing an instance of [Metadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                additionalProperties = metadata.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Metadata = Metadata(additionalProperties.toImmutable())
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
        fun validate(): Metadata = apply {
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

            return other is Metadata && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockMemoryStore &&
            id == other.id &&
            archivedAt == other.archivedAt &&
            backend == other.backend &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            description == other.description &&
            metadata == other.metadata &&
            name == other.name &&
            resourceArn == other.resourceArn &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            archivedAt,
            backend,
            createdAt,
            createdBy,
            description,
            metadata,
            name,
            resourceArn,
            type,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockMemoryStore{id=$id, archivedAt=$archivedAt, backend=$backend, createdAt=$createdAt, createdBy=$createdBy, description=$description, metadata=$metadata, name=$name, resourceArn=$resourceArn, type=$type, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}

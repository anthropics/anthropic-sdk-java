package com.anthropic.models.beta.bedrock.sessions.threads

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionThreadAgent
import com.anthropic.models.beta.sessions.threads.BetaManagedAgentsSessionThreadStats
import com.anthropic.models.beta.sessions.threads.BetaManagedAgentsSessionThreadStatus
import com.anthropic.models.beta.sessions.threads.BetaManagedAgentsSessionThreadUsage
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
 * An execution thread within a `session` on Amazon Bedrock. Each session has one primary thread
 * plus zero or more child threads.
 */
class BetaManagedAgentsBedrockSessionThread
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val agent: JsonField<BetaManagedAgentsBedrockSessionThreadAgentEntry>,
    private val archivedAt: JsonField<OffsetDateTime>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val parentThreadId: JsonField<String>,
    private val sessionId: JsonField<String>,
    private val stats: JsonField<BetaManagedAgentsSessionThreadStats>,
    private val status: JsonField<BetaManagedAgentsSessionThreadStatus>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val usage: JsonField<BetaManagedAgentsSessionThreadUsage>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agent")
        @ExcludeMissing
        agent: JsonField<BetaManagedAgentsBedrockSessionThreadAgentEntry> = JsonMissing.of(),
        @JsonProperty("archived_at")
        @ExcludeMissing
        archivedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("parent_thread_id")
        @ExcludeMissing
        parentThreadId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("session_id") @ExcludeMissing sessionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("stats")
        @ExcludeMissing
        stats: JsonField<BetaManagedAgentsSessionThreadStats> = JsonMissing.of(),
        @JsonProperty("status")
        @ExcludeMissing
        status: JsonField<BetaManagedAgentsSessionThreadStatus> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("usage")
        @ExcludeMissing
        usage: JsonField<BetaManagedAgentsSessionThreadUsage> = JsonMissing.of(),
    ) : this(
        id,
        agent,
        archivedAt,
        createdAt,
        parentThreadId,
        sessionId,
        stats,
        status,
        type,
        updatedAt,
        usage,
        mutableMapOf(),
    )

    /**
     * Unique identifier for this thread.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Resolved agent definition for this thread. Snapshot of the agent at thread creation time.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun agent(): BetaManagedAgentsBedrockSessionThreadAgentEntry = agent.getRequired("agent")

    /**
     * When the thread was archived. Null if not archived.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun archivedAt(): Optional<OffsetDateTime> = archivedAt.getOptional("archived_at")

    /**
     * When the thread was created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Parent thread that spawned this thread. Null for the primary thread.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun parentThreadId(): Optional<String> = parentThreadId.getOptional("parent_thread_id")

    /**
     * The session this thread belongs to.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun sessionId(): String = sessionId.getRequired("session_id")

    /**
     * Timing statistics for this thread. Null until the thread first runs.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stats(): Optional<BetaManagedAgentsSessionThreadStats> = stats.getOptional("stats")

    /**
     * Current execution status of the thread.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): BetaManagedAgentsSessionThreadStatus = status.getRequired("status")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("session_thread")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * When the thread was last updated.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Cumulative token usage for this thread. Null until the thread first runs.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun usage(): Optional<BetaManagedAgentsSessionThreadUsage> = usage.getOptional("usage")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [agent].
     *
     * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent")
    @ExcludeMissing
    fun _agent(): JsonField<BetaManagedAgentsBedrockSessionThreadAgentEntry> = agent

    /**
     * Returns the raw JSON value of [archivedAt].
     *
     * Unlike [archivedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("archived_at")
    @ExcludeMissing
    fun _archivedAt(): JsonField<OffsetDateTime> = archivedAt

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [parentThreadId].
     *
     * Unlike [parentThreadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("parent_thread_id")
    @ExcludeMissing
    fun _parentThreadId(): JsonField<String> = parentThreadId

    /**
     * Returns the raw JSON value of [sessionId].
     *
     * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

    /**
     * Returns the raw JSON value of [stats].
     *
     * Unlike [stats], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stats")
    @ExcludeMissing
    fun _stats(): JsonField<BetaManagedAgentsSessionThreadStats> = stats

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<BetaManagedAgentsSessionThreadStatus> = status

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [usage].
     *
     * Unlike [usage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("usage")
    @ExcludeMissing
    fun _usage(): JsonField<BetaManagedAgentsSessionThreadUsage> = usage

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
         * [BetaManagedAgentsBedrockSessionThread].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .agent()
         * .archivedAt()
         * .createdAt()
         * .parentThreadId()
         * .sessionId()
         * .stats()
         * .status()
         * .updatedAt()
         * .usage()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockSessionThread]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var agent: JsonField<BetaManagedAgentsBedrockSessionThreadAgentEntry>? = null
        private var archivedAt: JsonField<OffsetDateTime>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var parentThreadId: JsonField<String>? = null
        private var sessionId: JsonField<String>? = null
        private var stats: JsonField<BetaManagedAgentsSessionThreadStats>? = null
        private var status: JsonField<BetaManagedAgentsSessionThreadStatus>? = null
        private var type: JsonValue = JsonValue.from("session_thread")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var usage: JsonField<BetaManagedAgentsSessionThreadUsage>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockSessionThread: BetaManagedAgentsBedrockSessionThread
        ) = apply {
            id = betaManagedAgentsBedrockSessionThread.id
            agent = betaManagedAgentsBedrockSessionThread.agent
            archivedAt = betaManagedAgentsBedrockSessionThread.archivedAt
            createdAt = betaManagedAgentsBedrockSessionThread.createdAt
            parentThreadId = betaManagedAgentsBedrockSessionThread.parentThreadId
            sessionId = betaManagedAgentsBedrockSessionThread.sessionId
            stats = betaManagedAgentsBedrockSessionThread.stats
            status = betaManagedAgentsBedrockSessionThread.status
            type = betaManagedAgentsBedrockSessionThread.type
            updatedAt = betaManagedAgentsBedrockSessionThread.updatedAt
            usage = betaManagedAgentsBedrockSessionThread.usage
            additionalProperties =
                betaManagedAgentsBedrockSessionThread.additionalProperties.toMutableMap()
        }

        /** Unique identifier for this thread. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * Resolved agent definition for this thread. Snapshot of the agent at thread creation time.
         */
        fun agent(agent: BetaManagedAgentsBedrockSessionThreadAgentEntry) =
            agent(JsonField.of(agent))

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed
         * [BetaManagedAgentsBedrockSessionThreadAgentEntry] value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<BetaManagedAgentsBedrockSessionThreadAgentEntry>) = apply {
            this.agent = agent
        }

        /**
         * Alias for calling [Builder.agent] with
         * `BetaManagedAgentsBedrockSessionThreadAgentEntry.ofAgent(agent)`.
         */
        fun agent(agent: BetaManagedAgentsBedrockSessionThreadAgent) =
            agent(BetaManagedAgentsBedrockSessionThreadAgentEntry.ofAgent(agent))

        /** When the thread was archived. Null if not archived. */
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

        /** When the thread was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Parent thread that spawned this thread. Null for the primary thread. */
        fun parentThreadId(parentThreadId: String?) =
            parentThreadId(JsonField.ofNullable(parentThreadId))

        /** Alias for calling [Builder.parentThreadId] with `parentThreadId.orElse(null)`. */
        fun parentThreadId(parentThreadId: Optional<String>) =
            parentThreadId(parentThreadId.getOrNull())

        /**
         * Sets [Builder.parentThreadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parentThreadId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun parentThreadId(parentThreadId: JsonField<String>) = apply {
            this.parentThreadId = parentThreadId
        }

        /** The session this thread belongs to. */
        fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

        /**
         * Sets [Builder.sessionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

        /** Timing statistics for this thread. Null until the thread first runs. */
        fun stats(stats: BetaManagedAgentsSessionThreadStats?) = stats(JsonField.ofNullable(stats))

        /** Alias for calling [Builder.stats] with `stats.orElse(null)`. */
        fun stats(stats: Optional<BetaManagedAgentsSessionThreadStats>) = stats(stats.getOrNull())

        /**
         * Sets [Builder.stats] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stats] with a well-typed
         * [BetaManagedAgentsSessionThreadStats] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun stats(stats: JsonField<BetaManagedAgentsSessionThreadStats>) = apply {
            this.stats = stats
        }

        /** Current execution status of the thread. */
        fun status(status: BetaManagedAgentsSessionThreadStatus) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed
         * [BetaManagedAgentsSessionThreadStatus] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<BetaManagedAgentsSessionThreadStatus>) = apply {
            this.status = status
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("session_thread")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** When the thread was last updated. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /** Cumulative token usage for this thread. Null until the thread first runs. */
        fun usage(usage: BetaManagedAgentsSessionThreadUsage?) = usage(JsonField.ofNullable(usage))

        /** Alias for calling [Builder.usage] with `usage.orElse(null)`. */
        fun usage(usage: Optional<BetaManagedAgentsSessionThreadUsage>) = usage(usage.getOrNull())

        /**
         * Sets [Builder.usage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.usage] with a well-typed
         * [BetaManagedAgentsSessionThreadUsage] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun usage(usage: JsonField<BetaManagedAgentsSessionThreadUsage>) = apply {
            this.usage = usage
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockSessionThread].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .agent()
         * .archivedAt()
         * .createdAt()
         * .parentThreadId()
         * .sessionId()
         * .stats()
         * .status()
         * .updatedAt()
         * .usage()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockSessionThread =
            BetaManagedAgentsBedrockSessionThread(
                checkRequired("id", id),
                checkRequired("agent", agent),
                checkRequired("archivedAt", archivedAt),
                checkRequired("createdAt", createdAt),
                checkRequired("parentThreadId", parentThreadId),
                checkRequired("sessionId", sessionId),
                checkRequired("stats", stats),
                checkRequired("status", status),
                type,
                checkRequired("updatedAt", updatedAt),
                checkRequired("usage", usage),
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
    fun validate(): BetaManagedAgentsBedrockSessionThread = apply {
        if (validated) {
            return@apply
        }

        id()
        agent().validate()
        archivedAt()
        createdAt()
        parentThreadId()
        sessionId()
        stats().ifPresent { it.validate() }
        status().validate()
        _type().let {
            if (it != JsonValue.from("session_thread")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        updatedAt()
        usage().ifPresent { it.validate() }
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
            (agent.asKnown().getOrNull()?.validity() ?: 0) +
            (if (archivedAt.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (parentThreadId.asKnown().isPresent) 1 else 0) +
            (if (sessionId.asKnown().isPresent) 1 else 0) +
            (stats.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("session_thread")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (usage.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockSessionThread &&
            id == other.id &&
            agent == other.agent &&
            archivedAt == other.archivedAt &&
            createdAt == other.createdAt &&
            parentThreadId == other.parentThreadId &&
            sessionId == other.sessionId &&
            stats == other.stats &&
            status == other.status &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            usage == other.usage &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            agent,
            archivedAt,
            createdAt,
            parentThreadId,
            sessionId,
            stats,
            status,
            type,
            updatedAt,
            usage,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockSessionThread{id=$id, agent=$agent, archivedAt=$archivedAt, createdAt=$createdAt, parentThreadId=$parentThreadId, sessionId=$sessionId, stats=$stats, status=$status, type=$type, updatedAt=$updatedAt, usage=$usage, additionalProperties=$additionalProperties}"
}

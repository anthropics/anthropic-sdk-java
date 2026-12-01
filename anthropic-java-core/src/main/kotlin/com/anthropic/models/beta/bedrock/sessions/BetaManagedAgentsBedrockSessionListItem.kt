package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.Enum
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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A Managed Agents `session` on Amazon Bedrock, as the list of sessions returns it. This type has
 * only these fields. Of a session's resources, a list shows only the memory stores, each as its
 * type tag and two IDs. To read the other fields, such as `metadata`, `stats`, the full `agent` and
 * every resource in full, retrieve the session by its `id`.
 */
class BetaManagedAgentsBedrockSessionListItem
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val agent: JsonField<BetaManagedAgentsBedrockSessionListItemAgent>,
    private val archivedAt: JsonField<OffsetDateTime>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdByMe: JsonField<Boolean>,
    private val resourceArn: JsonField<String>,
    private val resources: JsonField<List<BetaManagedAgentsBedrockSessionListItemResource>>,
    private val status: JsonField<Status>,
    private val title: JsonField<String>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val usage: JsonField<BetaManagedAgentsBedrockSessionListItemUsage>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agent")
        @ExcludeMissing
        agent: JsonField<BetaManagedAgentsBedrockSessionListItemAgent> = JsonMissing.of(),
        @JsonProperty("archived_at")
        @ExcludeMissing
        archivedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by_me")
        @ExcludeMissing
        createdByMe: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("resource_arn")
        @ExcludeMissing
        resourceArn: JsonField<String> = JsonMissing.of(),
        @JsonProperty("resources")
        @ExcludeMissing
        resources: JsonField<List<BetaManagedAgentsBedrockSessionListItemResource>> =
            JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("usage")
        @ExcludeMissing
        usage: JsonField<BetaManagedAgentsBedrockSessionListItemUsage> = JsonMissing.of(),
    ) : this(
        id,
        agent,
        archivedAt,
        createdAt,
        createdByMe,
        resourceArn,
        resources,
        status,
        title,
        type,
        updatedAt,
        usage,
        mutableMapOf(),
    )

    /**
     * Unique identifier of the session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The ID and the version of the agent that the session was created from. Retrieve the session
     * to read its copy of the agent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun agent(): BetaManagedAgentsBedrockSessionListItemAgent = agent.getRequired("agent")

    /**
     * When the session was archived. Null if not archived.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun archivedAt(): Optional<OffsetDateTime> = archivedAt.getOptional("archived_at")

    /**
     * When the session was created.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * True when the caller that made this list request created the session. Otherwise false.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdByMe(): Boolean = createdByMe.getRequired("created_by_me")

    /**
     * ARN of the session itself, not of an IAM role. It never changes. Null for a session that was
     * created without one.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resourceArn(): Optional<String> = resourceArn.getOptional("resource_arn")

    /**
     * The session's memory store resources, each as its type tag and two IDs. A list shows no other
     * kind of resource: a session whose resources are all of other kinds has an empty list here.
     * Retrieve the session to read every resource in full.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun resources(): List<BetaManagedAgentsBedrockSessionListItemResource> =
        resources.getRequired("resources")

    /**
     * Current status of the session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): Status = status.getRequired("status")

    /**
     * Human-readable session title. Null until set.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun title(): Optional<String> = title.getOptional("title")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("session")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * When the session was last updated.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Cumulative token usage for the session. A list returns only `input_tokens` and
     * `output_tokens`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun usage(): Optional<BetaManagedAgentsBedrockSessionListItemUsage> = usage.getOptional("usage")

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
    fun _agent(): JsonField<BetaManagedAgentsBedrockSessionListItemAgent> = agent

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
     * Returns the raw JSON value of [createdByMe].
     *
     * Unlike [createdByMe], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_by_me")
    @ExcludeMissing
    fun _createdByMe(): JsonField<Boolean> = createdByMe

    /**
     * Returns the raw JSON value of [resourceArn].
     *
     * Unlike [resourceArn], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resource_arn")
    @ExcludeMissing
    fun _resourceArn(): JsonField<String> = resourceArn

    /**
     * Returns the raw JSON value of [resources].
     *
     * Unlike [resources], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resources")
    @ExcludeMissing
    fun _resources(): JsonField<List<BetaManagedAgentsBedrockSessionListItemResource>> = resources

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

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
    fun _usage(): JsonField<BetaManagedAgentsBedrockSessionListItemUsage> = usage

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
         * [BetaManagedAgentsBedrockSessionListItem].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .agent()
         * .archivedAt()
         * .createdAt()
         * .createdByMe()
         * .resourceArn()
         * .resources()
         * .status()
         * .title()
         * .updatedAt()
         * .usage()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockSessionListItem]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var agent: JsonField<BetaManagedAgentsBedrockSessionListItemAgent>? = null
        private var archivedAt: JsonField<OffsetDateTime>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdByMe: JsonField<Boolean>? = null
        private var resourceArn: JsonField<String>? = null
        private var resources:
            JsonField<MutableList<BetaManagedAgentsBedrockSessionListItemResource>>? =
            null
        private var status: JsonField<Status>? = null
        private var title: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("session")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var usage: JsonField<BetaManagedAgentsBedrockSessionListItemUsage>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockSessionListItem: BetaManagedAgentsBedrockSessionListItem
        ) = apply {
            id = betaManagedAgentsBedrockSessionListItem.id
            agent = betaManagedAgentsBedrockSessionListItem.agent
            archivedAt = betaManagedAgentsBedrockSessionListItem.archivedAt
            createdAt = betaManagedAgentsBedrockSessionListItem.createdAt
            createdByMe = betaManagedAgentsBedrockSessionListItem.createdByMe
            resourceArn = betaManagedAgentsBedrockSessionListItem.resourceArn
            resources =
                betaManagedAgentsBedrockSessionListItem.resources
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            status = betaManagedAgentsBedrockSessionListItem.status
            title = betaManagedAgentsBedrockSessionListItem.title
            type = betaManagedAgentsBedrockSessionListItem.type
            updatedAt = betaManagedAgentsBedrockSessionListItem.updatedAt
            usage = betaManagedAgentsBedrockSessionListItem.usage
            additionalProperties =
                betaManagedAgentsBedrockSessionListItem.additionalProperties.toMutableMap()
        }

        /** Unique identifier of the session. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * The ID and the version of the agent that the session was created from. Retrieve the
         * session to read its copy of the agent.
         */
        fun agent(agent: BetaManagedAgentsBedrockSessionListItemAgent) = agent(JsonField.of(agent))

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed
         * [BetaManagedAgentsBedrockSessionListItemAgent] value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<BetaManagedAgentsBedrockSessionListItemAgent>) = apply {
            this.agent = agent
        }

        /** When the session was archived. Null if not archived. */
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

        /** When the session was created. */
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
         * True when the caller that made this list request created the session. Otherwise false.
         */
        fun createdByMe(createdByMe: Boolean) = createdByMe(JsonField.of(createdByMe))

        /**
         * Sets [Builder.createdByMe] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdByMe] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createdByMe(createdByMe: JsonField<Boolean>) = apply { this.createdByMe = createdByMe }

        /**
         * ARN of the session itself, not of an IAM role. It never changes. Null for a session that
         * was created without one.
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
         * The session's memory store resources, each as its type tag and two IDs. A list shows no
         * other kind of resource: a session whose resources are all of other kinds has an empty
         * list here. Retrieve the session to read every resource in full.
         */
        fun resources(resources: List<BetaManagedAgentsBedrockSessionListItemResource>) =
            resources(JsonField.of(resources))

        /**
         * Sets [Builder.resources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resources] with a well-typed
         * `List<BetaManagedAgentsBedrockSessionListItemResource>` value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun resources(resources: JsonField<List<BetaManagedAgentsBedrockSessionListItemResource>>) =
            apply {
                this.resources = resources.map { it.toMutableList() }
            }

        /**
         * Adds a single [BetaManagedAgentsBedrockSessionListItemResource] to [resources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addResource(resource: BetaManagedAgentsBedrockSessionListItemResource) = apply {
            resources =
                (resources ?: JsonField.of(mutableListOf())).also {
                    checkKnown("resources", it).add(resource)
                }
        }

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionListItemResource.ofMemoryStore(memoryStore)`.
         */
        fun addResource(memoryStore: BetaManagedAgentsBedrockSessionListItemMemoryStoreResource) =
            addResource(BetaManagedAgentsBedrockSessionListItemResource.ofMemoryStore(memoryStore))

        /** Current status of the session. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /** Human-readable session title. Null until set. */
        fun title(title: String?) = title(JsonField.ofNullable(title))

        /** Alias for calling [Builder.title] with `title.orElse(null)`. */
        fun title(title: Optional<String>) = title(title.getOrNull())

        /**
         * Sets [Builder.title] to an arbitrary JSON value.
         *
         * You should usually call [Builder.title] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun title(title: JsonField<String>) = apply { this.title = title }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("session")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** When the session was last updated. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /**
         * Cumulative token usage for the session. A list returns only `input_tokens` and
         * `output_tokens`.
         */
        fun usage(usage: BetaManagedAgentsBedrockSessionListItemUsage?) =
            usage(JsonField.ofNullable(usage))

        /** Alias for calling [Builder.usage] with `usage.orElse(null)`. */
        fun usage(usage: Optional<BetaManagedAgentsBedrockSessionListItemUsage>) =
            usage(usage.getOrNull())

        /**
         * Sets [Builder.usage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.usage] with a well-typed
         * [BetaManagedAgentsBedrockSessionListItemUsage] value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun usage(usage: JsonField<BetaManagedAgentsBedrockSessionListItemUsage>) = apply {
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockSessionListItem].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .agent()
         * .archivedAt()
         * .createdAt()
         * .createdByMe()
         * .resourceArn()
         * .resources()
         * .status()
         * .title()
         * .updatedAt()
         * .usage()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockSessionListItem =
            BetaManagedAgentsBedrockSessionListItem(
                checkRequired("id", id),
                checkRequired("agent", agent),
                checkRequired("archivedAt", archivedAt),
                checkRequired("createdAt", createdAt),
                checkRequired("createdByMe", createdByMe),
                checkRequired("resourceArn", resourceArn),
                checkRequired("resources", resources).map { it.toImmutable() },
                checkRequired("status", status),
                checkRequired("title", title),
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
    fun validate(): BetaManagedAgentsBedrockSessionListItem = apply {
        if (validated) {
            return@apply
        }

        id()
        agent().validate()
        archivedAt()
        createdAt()
        createdByMe()
        resourceArn()
        resources().forEach { it.validate() }
        status().validate()
        title()
        _type().let {
            if (it != JsonValue.from("session")) {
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
            (if (createdByMe.asKnown().isPresent) 1 else 0) +
            (if (resourceArn.asKnown().isPresent) 1 else 0) +
            (resources.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (title.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("session")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (usage.asKnown().getOrNull()?.validity() ?: 0)

    /** Current status of the session. */
    class Status private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            /** Transient error occurred, retrying automatically. */
            @JvmField val RESCHEDULING = Status(JsonField.of("rescheduling"))

            /** Agent is actively executing. */
            @JvmField val RUNNING = Status(JsonField.of("running"))

            /**
             * Agent is waiting for input, including user messages or tool confirmations. Sessions
             * start in idle.
             */
            @JvmField val IDLE = Status(JsonField.of("idle"))

            /** Session has ended, either due to an error or completion. */
            @JvmField val TERMINATED = Status(JsonField.of("terminated"))

            @JvmStatic
            fun of(value: String): Status =
                // Intern known values so `==` works
                when (value) {
                    "rescheduling" -> RESCHEDULING
                    "running" -> RUNNING
                    "idle" -> IDLE
                    "terminated" -> TERMINATED
                    else -> Status(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Status =
                value.asString().getOrNull()?.let { of(it) } ?: Status(value)
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            /** Transient error occurred, retrying automatically. */
            RESCHEDULING,
            /** Agent is actively executing. */
            RUNNING,
            /**
             * Agent is waiting for input, including user messages or tool confirmations. Sessions
             * start in idle.
             */
            IDLE,
            /** Session has ended, either due to an error or completion. */
            TERMINATED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            /** Transient error occurred, retrying automatically. */
            RESCHEDULING,
            /** Agent is actively executing. */
            RUNNING,
            /**
             * Agent is waiting for input, including user messages or tool confirmations. Sessions
             * start in idle.
             */
            IDLE,
            /** Session has ended, either due to an error or completion. */
            TERMINATED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                RESCHEDULING -> Value.RESCHEDULING
                RUNNING -> Value.RUNNING
                IDLE -> Value.IDLE
                TERMINATED -> Value.TERMINATED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                RESCHEDULING -> Known.RESCHEDULING
                RUNNING -> Known.RUNNING
                IDLE -> Known.IDLE
                TERMINATED -> Known.TERMINATED
                else -> throw AnthropicInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockSessionListItem &&
            id == other.id &&
            agent == other.agent &&
            archivedAt == other.archivedAt &&
            createdAt == other.createdAt &&
            createdByMe == other.createdByMe &&
            resourceArn == other.resourceArn &&
            resources == other.resources &&
            status == other.status &&
            title == other.title &&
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
            createdByMe,
            resourceArn,
            resources,
            status,
            title,
            type,
            updatedAt,
            usage,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockSessionListItem{id=$id, agent=$agent, archivedAt=$archivedAt, createdAt=$createdAt, createdByMe=$createdByMe, resourceArn=$resourceArn, resources=$resources, status=$status, title=$title, type=$type, updatedAt=$updatedAt, usage=$usage, additionalProperties=$additionalProperties}"
}

package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsCompactionLimitReachedError
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsMcpAuthenticationFailedError
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsMcpConnectionFailedError
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsModelOverloadedError
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsModelRateLimitedError
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsModelRequestFailedError
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsToolUseLimitReachedError
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUnknownError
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

/** An error event indicating a problem occurred during session execution. */
class BetaManagedAgentsBedrockSessionErrorEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val error: JsonField<Error>,
    private val processedAt: JsonField<OffsetDateTime>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("error") @ExcludeMissing error: JsonField<Error> = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(id, error, processedAt, type, mutableMapOf())

    /**
     * Unique identifier for this event.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun error(): Error = error.getRequired("error")

    /**
     * Timestamp when the error occurred.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun processedAt(): OffsetDateTime = processedAt.getRequired("processed_at")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("session.error")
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
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [error].
     *
     * Unlike [error], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("error") @ExcludeMissing fun _error(): JsonField<Error> = error

    /**
     * Returns the raw JSON value of [processedAt].
     *
     * Unlike [processedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("processed_at")
    @ExcludeMissing
    fun _processedAt(): JsonField<OffsetDateTime> = processedAt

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
         * [BetaManagedAgentsBedrockSessionErrorEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .error()
         * .processedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockSessionErrorEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var error: JsonField<Error>? = null
        private var processedAt: JsonField<OffsetDateTime>? = null
        private var type: JsonValue = JsonValue.from("session.error")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockSessionErrorEvent: BetaManagedAgentsBedrockSessionErrorEvent
        ) = apply {
            id = betaManagedAgentsBedrockSessionErrorEvent.id
            error = betaManagedAgentsBedrockSessionErrorEvent.error
            processedAt = betaManagedAgentsBedrockSessionErrorEvent.processedAt
            type = betaManagedAgentsBedrockSessionErrorEvent.type
            additionalProperties =
                betaManagedAgentsBedrockSessionErrorEvent.additionalProperties.toMutableMap()
        }

        /** Unique identifier for this event. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun error(error: Error) = error(JsonField.of(error))

        /**
         * Sets [Builder.error] to an arbitrary JSON value.
         *
         * You should usually call [Builder.error] with a well-typed [Error] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun error(error: JsonField<Error>) = apply { this.error = error }

        /** Alias for calling [error] with `Error.ofUnknown(unknown)`. */
        fun error(unknown: BetaManagedAgentsUnknownError) = error(Error.ofUnknown(unknown))

        /** Alias for calling [error] with `Error.ofModelOverloaded(modelOverloaded)`. */
        fun error(modelOverloaded: BetaManagedAgentsModelOverloadedError) =
            error(Error.ofModelOverloaded(modelOverloaded))

        /** Alias for calling [error] with `Error.ofModelRateLimited(modelRateLimited)`. */
        fun error(modelRateLimited: BetaManagedAgentsModelRateLimitedError) =
            error(Error.ofModelRateLimited(modelRateLimited))

        /** Alias for calling [error] with `Error.ofModelRequestFailed(modelRequestFailed)`. */
        fun error(modelRequestFailed: BetaManagedAgentsModelRequestFailedError) =
            error(Error.ofModelRequestFailed(modelRequestFailed))

        /** Alias for calling [error] with `Error.ofMcpConnectionFailed(mcpConnectionFailed)`. */
        fun error(mcpConnectionFailed: BetaManagedAgentsMcpConnectionFailedError) =
            error(Error.ofMcpConnectionFailed(mcpConnectionFailed))

        /**
         * Alias for calling [error] with
         * `Error.ofMcpAuthenticationFailed(mcpAuthenticationFailed)`.
         */
        fun error(mcpAuthenticationFailed: BetaManagedAgentsMcpAuthenticationFailedError) =
            error(Error.ofMcpAuthenticationFailed(mcpAuthenticationFailed))

        /** Alias for calling [error] with `Error.ofToolUseLimitReached(toolUseLimitReached)`. */
        fun error(toolUseLimitReached: BetaManagedAgentsToolUseLimitReachedError) =
            error(Error.ofToolUseLimitReached(toolUseLimitReached))

        /**
         * Alias for calling [error] with `Error.ofCompactionLimitReached(compactionLimitReached)`.
         */
        fun error(compactionLimitReached: BetaManagedAgentsCompactionLimitReachedError) =
            error(Error.ofCompactionLimitReached(compactionLimitReached))

        /** Alias for calling [error] with `Error.ofS3AccessDenied(s3AccessDenied)`. */
        fun error(s3AccessDenied: BetaManagedAgentsS3AccessDeniedErrorObject) =
            error(Error.ofS3AccessDenied(s3AccessDenied))

        /** Alias for calling [error] with `Error.ofS3NotFound(s3NotFound)`. */
        fun error(s3NotFound: BetaManagedAgentsS3NotFoundErrorObject) =
            error(Error.ofS3NotFound(s3NotFound))

        /** Alias for calling [error] with `Error.ofS3Mount(s3Mount)`. */
        fun error(s3Mount: BetaManagedAgentsS3MountErrorObject) = error(Error.ofS3Mount(s3Mount))

        /** Alias for calling [error] with `Error.ofS3Copy(s3Copy)`. */
        fun error(s3Copy: BetaManagedAgentsS3CopyErrorObject) = error(Error.ofS3Copy(s3Copy))

        /** Alias for calling [error] with `Error.ofMountPathConflict(mountPathConflict)`. */
        fun error(mountPathConflict: BetaManagedAgentsMountPathConflictErrorObject) =
            error(Error.ofMountPathConflict(mountPathConflict))

        /** Alias for calling [error] with `Error.ofWorkingDirectory(workingDirectory)`. */
        fun error(workingDirectory: BetaManagedAgentsWorkingDirectoryErrorObject) =
            error(Error.ofWorkingDirectory(workingDirectory))

        /** Timestamp when the error occurred. */
        fun processedAt(processedAt: OffsetDateTime) = processedAt(JsonField.of(processedAt))

        /**
         * Sets [Builder.processedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.processedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun processedAt(processedAt: JsonField<OffsetDateTime>) = apply {
            this.processedAt = processedAt
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("session.error")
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockSessionErrorEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .error()
         * .processedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockSessionErrorEvent =
            BetaManagedAgentsBedrockSessionErrorEvent(
                checkRequired("id", id),
                checkRequired("error", error),
                checkRequired("processedAt", processedAt),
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
    fun validate(): BetaManagedAgentsBedrockSessionErrorEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        error().validate()
        processedAt()
        _type().let {
            if (it != JsonValue.from("session.error")) {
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
            (error.asKnown().getOrNull()?.validity() ?: 0) +
            (if (processedAt.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("session.error")) 1 else 0 }

    @JsonDeserialize(using = Error.Deserializer::class)
    @JsonSerialize(using = Error.Serializer::class)
    class Error
    private constructor(
        private val unknown: BetaManagedAgentsUnknownError? = null,
        private val modelOverloaded: BetaManagedAgentsModelOverloadedError? = null,
        private val modelRateLimited: BetaManagedAgentsModelRateLimitedError? = null,
        private val modelRequestFailed: BetaManagedAgentsModelRequestFailedError? = null,
        private val mcpConnectionFailed: BetaManagedAgentsMcpConnectionFailedError? = null,
        private val mcpAuthenticationFailed: BetaManagedAgentsMcpAuthenticationFailedError? = null,
        private val toolUseLimitReached: BetaManagedAgentsToolUseLimitReachedError? = null,
        private val compactionLimitReached: BetaManagedAgentsCompactionLimitReachedError? = null,
        private val s3AccessDenied: BetaManagedAgentsS3AccessDeniedErrorObject? = null,
        private val s3NotFound: BetaManagedAgentsS3NotFoundErrorObject? = null,
        private val s3Mount: BetaManagedAgentsS3MountErrorObject? = null,
        private val s3Copy: BetaManagedAgentsS3CopyErrorObject? = null,
        private val mountPathConflict: BetaManagedAgentsMountPathConflictErrorObject? = null,
        private val workingDirectory: BetaManagedAgentsWorkingDirectoryErrorObject? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                unknown != null -> Type.UNKNOWN_ERROR
                modelOverloaded != null -> Type.MODEL_OVERLOADED_ERROR
                modelRateLimited != null -> Type.MODEL_RATE_LIMITED_ERROR
                modelRequestFailed != null -> Type.MODEL_REQUEST_FAILED_ERROR
                mcpConnectionFailed != null -> Type.MCP_CONNECTION_FAILED_ERROR
                mcpAuthenticationFailed != null -> Type.MCP_AUTHENTICATION_FAILED_ERROR
                toolUseLimitReached != null -> Type.TOOL_USE_LIMIT_REACHED_ERROR
                compactionLimitReached != null -> Type.COMPACTION_LIMIT_REACHED_ERROR
                s3AccessDenied != null -> Type.S3_ACCESS_DENIED_ERROR
                s3NotFound != null -> Type.S3_NOT_FOUND_ERROR
                s3Mount != null -> Type.S3_MOUNT_ERROR
                s3Copy != null -> Type.S3_COPY_ERROR
                mountPathConflict != null -> Type.MOUNT_PATH_CONFLICT_ERROR
                workingDirectory != null -> Type.WORKING_DIRECTORY_ERROR
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        fun message(): String =
            when {
                unknown != null -> unknown.message()
                modelOverloaded != null -> modelOverloaded.message()
                modelRateLimited != null -> modelRateLimited.message()
                modelRequestFailed != null -> modelRequestFailed.message()
                mcpConnectionFailed != null -> mcpConnectionFailed.message()
                mcpAuthenticationFailed != null -> mcpAuthenticationFailed.message()
                toolUseLimitReached != null -> toolUseLimitReached.message()
                compactionLimitReached != null -> compactionLimitReached.message()
                s3AccessDenied != null -> s3AccessDenied.message()
                s3NotFound != null -> s3NotFound.message()
                s3Mount != null -> s3Mount.message()
                s3Copy != null -> s3Copy.message()
                mountPathConflict != null -> mountPathConflict.message()
                workingDirectory != null -> workingDirectory.message()
                else -> _json.getProperty<String>("message").getRequired("message")
            }

        fun mcpServerName(): Optional<String> =
            when {
                unknown != null -> Optional.empty()
                modelOverloaded != null -> Optional.empty()
                modelRateLimited != null -> Optional.empty()
                modelRequestFailed != null -> Optional.empty()
                mcpConnectionFailed != null -> Optional.of(mcpConnectionFailed.mcpServerName())
                mcpAuthenticationFailed != null ->
                    Optional.of(mcpAuthenticationFailed.mcpServerName())
                toolUseLimitReached != null -> Optional.empty()
                compactionLimitReached != null -> Optional.empty()
                s3AccessDenied != null -> Optional.empty()
                s3NotFound != null -> Optional.empty()
                s3Mount != null -> Optional.empty()
                s3Copy != null -> Optional.empty()
                mountPathConflict != null -> Optional.empty()
                workingDirectory != null -> Optional.empty()
                else -> _json.getProperty<String>("mcp_server_name").asKnown()
            }

        fun path(): Optional<String> =
            when {
                unknown != null -> Optional.empty()
                modelOverloaded != null -> Optional.empty()
                modelRateLimited != null -> Optional.empty()
                modelRequestFailed != null -> Optional.empty()
                mcpConnectionFailed != null -> Optional.empty()
                mcpAuthenticationFailed != null -> Optional.empty()
                toolUseLimitReached != null -> Optional.empty()
                compactionLimitReached != null -> Optional.empty()
                s3AccessDenied != null -> s3AccessDenied.path()
                s3NotFound != null -> s3NotFound.path()
                s3Mount != null -> s3Mount.path()
                s3Copy != null -> s3Copy.path()
                mountPathConflict != null -> mountPathConflict.path()
                workingDirectory != null -> workingDirectory.path()
                else -> _json.getProperty<String>("path").asKnown()
            }

        /**
         * An unknown or unexpected error occurred during session execution. A fallback variant;
         * clients that don't recognize a new error code can match on `retry_status` and `message`
         * alone.
         */
        fun unknown(): Optional<BetaManagedAgentsUnknownError> = Optional.ofNullable(unknown)

        /** The model is currently overloaded. Emitted after automatic retries are exhausted. */
        fun modelOverloaded(): Optional<BetaManagedAgentsModelOverloadedError> =
            Optional.ofNullable(modelOverloaded)

        /** The model request was rate-limited. */
        fun modelRateLimited(): Optional<BetaManagedAgentsModelRateLimitedError> =
            Optional.ofNullable(modelRateLimited)

        /** A model request failed for a reason other than overload or rate-limiting. */
        fun modelRequestFailed(): Optional<BetaManagedAgentsModelRequestFailedError> =
            Optional.ofNullable(modelRequestFailed)

        /** Failed to connect to an MCP server. */
        fun mcpConnectionFailed(): Optional<BetaManagedAgentsMcpConnectionFailedError> =
            Optional.ofNullable(mcpConnectionFailed)

        /** Authentication to an MCP server failed. */
        fun mcpAuthenticationFailed(): Optional<BetaManagedAgentsMcpAuthenticationFailedError> =
            Optional.ofNullable(mcpAuthenticationFailed)

        /**
         * The turn stopped at one of two limits on tool use, not because a request failed. One
         * limit is on tool-use rounds (one model response that calls tools, plus running those
         * tools, is one round). The other is on model responses in a row that each request a single
         * tool call and are cut off by the model's output or context limit before the call is
         * complete. None of those calls runs. `message` states the limit that applied. The thread
         * goes idle with `stop_reason: retries_exhausted` (a child thread then terminates); the
         * next `user.message` starts a new turn. If the session has `async_tools` enabled, the
         * thread can stay `running` first. It can also go idle with `requires_action`, without
         * terminating, if a tool call still waits on the client.
         */
        fun toolUseLimitReached(): Optional<BetaManagedAgentsToolUseLimitReachedError> =
            Optional.ofNullable(toolUseLimitReached)

        /**
         * The turn stopped because the context was compacted the maximum number of times in a row
         * without the model producing a message or a tool call, not because a request failed. The
         * thread goes idle with `stop_reason: retries_exhausted` (a child thread then terminates);
         * the next `user.message` starts a new turn. If the session has `async_tools` enabled, the
         * thread can stay `running` first. It can also go idle with `requires_action`, without
         * terminating, if a tool call still waits on the client.
         */
        fun compactionLimitReached(): Optional<BetaManagedAgentsCompactionLimitReachedError> =
            Optional.ofNullable(compactionLimitReached)

        /**
         * S3 refused the sandbox's execution role, or the bucket does not belong to the account
         * that created the session. No tool runs in the sandbox until it starts successfully.
         */
        fun s3AccessDenied(): Optional<BetaManagedAgentsS3AccessDeniedErrorObject> =
            Optional.ofNullable(s3AccessDenied)

        /**
         * The bucket of a mount, or the object of a copy, does not exist. No tool runs in the
         * sandbox until it starts successfully.
         */
        fun s3NotFound(): Optional<BetaManagedAgentsS3NotFoundErrorObject> =
            Optional.ofNullable(s3NotFound)

        /**
         * A mount failed, and no more specific error type describes the cause. It can also be sent,
         * with a null `path`, when the sandbox is not ready in time. No tool runs in the sandbox
         * until it starts successfully.
         */
        fun s3Mount(): Optional<BetaManagedAgentsS3MountErrorObject> = Optional.ofNullable(s3Mount)

        /**
         * A copy failed, and no more specific error type describes the cause. An object over the
         * `s3_object` size limits is one such cause. No tool runs in the sandbox until it starts
         * successfully.
         */
        fun s3Copy(): Optional<BetaManagedAgentsS3CopyErrorObject> = Optional.ofNullable(s3Copy)

        /**
         * The `mount_path` of an `s3_mount` or `s3_object` is at, above, or under a mount the
         * sandbox already holds. An `s3_object` under storage kept for this session alone, such as
         * AgentCore session storage, is not a conflict. A retry cannot clear the conflict: create a
         * new session with another path, or change the sandbox.
         */
        fun mountPathConflict(): Optional<BetaManagedAgentsMountPathConflictErrorObject> =
            Optional.ofNullable(mountPathConflict)

        /**
         * `working_directory` does not exist, and the user the session's tools run as may not
         * create it. A retry cannot clear it: create a new session with another path, or change the
         * sandbox.
         */
        fun workingDirectory(): Optional<BetaManagedAgentsWorkingDirectoryErrorObject> =
            Optional.ofNullable(workingDirectory)

        fun isUnknown(): Boolean = unknown != null

        fun isModelOverloaded(): Boolean = modelOverloaded != null

        fun isModelRateLimited(): Boolean = modelRateLimited != null

        fun isModelRequestFailed(): Boolean = modelRequestFailed != null

        fun isMcpConnectionFailed(): Boolean = mcpConnectionFailed != null

        fun isMcpAuthenticationFailed(): Boolean = mcpAuthenticationFailed != null

        fun isToolUseLimitReached(): Boolean = toolUseLimitReached != null

        fun isCompactionLimitReached(): Boolean = compactionLimitReached != null

        fun isS3AccessDenied(): Boolean = s3AccessDenied != null

        fun isS3NotFound(): Boolean = s3NotFound != null

        fun isS3Mount(): Boolean = s3Mount != null

        fun isS3Copy(): Boolean = s3Copy != null

        fun isMountPathConflict(): Boolean = mountPathConflict != null

        fun isWorkingDirectory(): Boolean = workingDirectory != null

        /**
         * An unknown or unexpected error occurred during session execution. A fallback variant;
         * clients that don't recognize a new error code can match on `retry_status` and `message`
         * alone.
         */
        fun asUnknown(): BetaManagedAgentsUnknownError = unknown.getOrThrow("unknown")

        /** The model is currently overloaded. Emitted after automatic retries are exhausted. */
        fun asModelOverloaded(): BetaManagedAgentsModelOverloadedError =
            modelOverloaded.getOrThrow("modelOverloaded")

        /** The model request was rate-limited. */
        fun asModelRateLimited(): BetaManagedAgentsModelRateLimitedError =
            modelRateLimited.getOrThrow("modelRateLimited")

        /** A model request failed for a reason other than overload or rate-limiting. */
        fun asModelRequestFailed(): BetaManagedAgentsModelRequestFailedError =
            modelRequestFailed.getOrThrow("modelRequestFailed")

        /** Failed to connect to an MCP server. */
        fun asMcpConnectionFailed(): BetaManagedAgentsMcpConnectionFailedError =
            mcpConnectionFailed.getOrThrow("mcpConnectionFailed")

        /** Authentication to an MCP server failed. */
        fun asMcpAuthenticationFailed(): BetaManagedAgentsMcpAuthenticationFailedError =
            mcpAuthenticationFailed.getOrThrow("mcpAuthenticationFailed")

        /**
         * The turn stopped at one of two limits on tool use, not because a request failed. One
         * limit is on tool-use rounds (one model response that calls tools, plus running those
         * tools, is one round). The other is on model responses in a row that each request a single
         * tool call and are cut off by the model's output or context limit before the call is
         * complete. None of those calls runs. `message` states the limit that applied. The thread
         * goes idle with `stop_reason: retries_exhausted` (a child thread then terminates); the
         * next `user.message` starts a new turn. If the session has `async_tools` enabled, the
         * thread can stay `running` first. It can also go idle with `requires_action`, without
         * terminating, if a tool call still waits on the client.
         */
        fun asToolUseLimitReached(): BetaManagedAgentsToolUseLimitReachedError =
            toolUseLimitReached.getOrThrow("toolUseLimitReached")

        /**
         * The turn stopped because the context was compacted the maximum number of times in a row
         * without the model producing a message or a tool call, not because a request failed. The
         * thread goes idle with `stop_reason: retries_exhausted` (a child thread then terminates);
         * the next `user.message` starts a new turn. If the session has `async_tools` enabled, the
         * thread can stay `running` first. It can also go idle with `requires_action`, without
         * terminating, if a tool call still waits on the client.
         */
        fun asCompactionLimitReached(): BetaManagedAgentsCompactionLimitReachedError =
            compactionLimitReached.getOrThrow("compactionLimitReached")

        /**
         * S3 refused the sandbox's execution role, or the bucket does not belong to the account
         * that created the session. No tool runs in the sandbox until it starts successfully.
         */
        fun asS3AccessDenied(): BetaManagedAgentsS3AccessDeniedErrorObject =
            s3AccessDenied.getOrThrow("s3AccessDenied")

        /**
         * The bucket of a mount, or the object of a copy, does not exist. No tool runs in the
         * sandbox until it starts successfully.
         */
        fun asS3NotFound(): BetaManagedAgentsS3NotFoundErrorObject =
            s3NotFound.getOrThrow("s3NotFound")

        /**
         * A mount failed, and no more specific error type describes the cause. It can also be sent,
         * with a null `path`, when the sandbox is not ready in time. No tool runs in the sandbox
         * until it starts successfully.
         */
        fun asS3Mount(): BetaManagedAgentsS3MountErrorObject = s3Mount.getOrThrow("s3Mount")

        /**
         * A copy failed, and no more specific error type describes the cause. An object over the
         * `s3_object` size limits is one such cause. No tool runs in the sandbox until it starts
         * successfully.
         */
        fun asS3Copy(): BetaManagedAgentsS3CopyErrorObject = s3Copy.getOrThrow("s3Copy")

        /**
         * The `mount_path` of an `s3_mount` or `s3_object` is at, above, or under a mount the
         * sandbox already holds. An `s3_object` under storage kept for this session alone, such as
         * AgentCore session storage, is not a conflict. A retry cannot clear the conflict: create a
         * new session with another path, or change the sandbox.
         */
        fun asMountPathConflict(): BetaManagedAgentsMountPathConflictErrorObject =
            mountPathConflict.getOrThrow("mountPathConflict")

        /**
         * `working_directory` does not exist, and the user the session's tools run as may not
         * create it. A retry cannot clear it: create a new session with another path, or change the
         * sandbox.
         */
        fun asWorkingDirectory(): BetaManagedAgentsWorkingDirectoryErrorObject =
            workingDirectory.getOrThrow("workingDirectory")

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
         * Optional<String> result = error.accept(new Error.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitUnknown(BetaManagedAgentsUnknownError unknown) {
         *         return Optional.of(unknown.toString());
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
                unknown != null -> visitor.visitUnknown(unknown)
                modelOverloaded != null -> visitor.visitModelOverloaded(modelOverloaded)
                modelRateLimited != null -> visitor.visitModelRateLimited(modelRateLimited)
                modelRequestFailed != null -> visitor.visitModelRequestFailed(modelRequestFailed)
                mcpConnectionFailed != null -> visitor.visitMcpConnectionFailed(mcpConnectionFailed)
                mcpAuthenticationFailed != null ->
                    visitor.visitMcpAuthenticationFailed(mcpAuthenticationFailed)
                toolUseLimitReached != null -> visitor.visitToolUseLimitReached(toolUseLimitReached)
                compactionLimitReached != null ->
                    visitor.visitCompactionLimitReached(compactionLimitReached)
                s3AccessDenied != null -> visitor.visitS3AccessDenied(s3AccessDenied)
                s3NotFound != null -> visitor.visitS3NotFound(s3NotFound)
                s3Mount != null -> visitor.visitS3Mount(s3Mount)
                s3Copy != null -> visitor.visitS3Copy(s3Copy)
                mountPathConflict != null -> visitor.visitMountPathConflict(mountPathConflict)
                workingDirectory != null -> visitor.visitWorkingDirectory(workingDirectory)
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
        fun validate(): Error = apply {
            if (validated) {
                return@apply
            }

            when {
                unknown != null -> unknown.validate()
                modelOverloaded != null -> modelOverloaded.validate()
                modelRateLimited != null -> modelRateLimited.validate()
                modelRequestFailed != null -> modelRequestFailed.validate()
                mcpConnectionFailed != null -> mcpConnectionFailed.validate()
                mcpAuthenticationFailed != null -> mcpAuthenticationFailed.validate()
                toolUseLimitReached != null -> toolUseLimitReached.validate()
                compactionLimitReached != null -> compactionLimitReached.validate()
                s3AccessDenied != null -> s3AccessDenied.validate()
                s3NotFound != null -> s3NotFound.validate()
                s3Mount != null -> s3Mount.validate()
                s3Copy != null -> s3Copy.validate()
                mountPathConflict != null -> mountPathConflict.validate()
                workingDirectory != null -> workingDirectory.validate()
                else -> throw AnthropicInvalidDataException("Unknown Error: $_json")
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
                unknown != null -> unknown.validity()
                modelOverloaded != null -> modelOverloaded.validity()
                modelRateLimited != null -> modelRateLimited.validity()
                modelRequestFailed != null -> modelRequestFailed.validity()
                mcpConnectionFailed != null -> mcpConnectionFailed.validity()
                mcpAuthenticationFailed != null -> mcpAuthenticationFailed.validity()
                toolUseLimitReached != null -> toolUseLimitReached.validity()
                compactionLimitReached != null -> compactionLimitReached.validity()
                s3AccessDenied != null -> s3AccessDenied.validity()
                s3NotFound != null -> s3NotFound.validity()
                s3Mount != null -> s3Mount.validity()
                s3Copy != null -> s3Copy.validity()
                mountPathConflict != null -> mountPathConflict.validity()
                workingDirectory != null -> workingDirectory.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Error &&
                unknown == other.unknown &&
                modelOverloaded == other.modelOverloaded &&
                modelRateLimited == other.modelRateLimited &&
                modelRequestFailed == other.modelRequestFailed &&
                mcpConnectionFailed == other.mcpConnectionFailed &&
                mcpAuthenticationFailed == other.mcpAuthenticationFailed &&
                toolUseLimitReached == other.toolUseLimitReached &&
                compactionLimitReached == other.compactionLimitReached &&
                s3AccessDenied == other.s3AccessDenied &&
                s3NotFound == other.s3NotFound &&
                s3Mount == other.s3Mount &&
                s3Copy == other.s3Copy &&
                mountPathConflict == other.mountPathConflict &&
                workingDirectory == other.workingDirectory
        }

        override fun hashCode(): Int =
            Objects.hash(
                unknown,
                modelOverloaded,
                modelRateLimited,
                modelRequestFailed,
                mcpConnectionFailed,
                mcpAuthenticationFailed,
                toolUseLimitReached,
                compactionLimitReached,
                s3AccessDenied,
                s3NotFound,
                s3Mount,
                s3Copy,
                mountPathConflict,
                workingDirectory,
            )

        override fun toString(): String =
            when {
                unknown != null -> "Error{unknown=$unknown}"
                modelOverloaded != null -> "Error{modelOverloaded=$modelOverloaded}"
                modelRateLimited != null -> "Error{modelRateLimited=$modelRateLimited}"
                modelRequestFailed != null -> "Error{modelRequestFailed=$modelRequestFailed}"
                mcpConnectionFailed != null -> "Error{mcpConnectionFailed=$mcpConnectionFailed}"
                mcpAuthenticationFailed != null ->
                    "Error{mcpAuthenticationFailed=$mcpAuthenticationFailed}"
                toolUseLimitReached != null -> "Error{toolUseLimitReached=$toolUseLimitReached}"
                compactionLimitReached != null ->
                    "Error{compactionLimitReached=$compactionLimitReached}"
                s3AccessDenied != null -> "Error{s3AccessDenied=$s3AccessDenied}"
                s3NotFound != null -> "Error{s3NotFound=$s3NotFound}"
                s3Mount != null -> "Error{s3Mount=$s3Mount}"
                s3Copy != null -> "Error{s3Copy=$s3Copy}"
                mountPathConflict != null -> "Error{mountPathConflict=$mountPathConflict}"
                workingDirectory != null -> "Error{workingDirectory=$workingDirectory}"
                _json != null -> "Error{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Error")
            }

        companion object {

            /**
             * An unknown or unexpected error occurred during session execution. A fallback variant;
             * clients that don't recognize a new error code can match on `retry_status` and
             * `message` alone.
             */
            @JvmStatic
            fun ofUnknown(unknown: BetaManagedAgentsUnknownError) = Error(unknown = unknown)

            /** The model is currently overloaded. Emitted after automatic retries are exhausted. */
            @JvmStatic
            fun ofModelOverloaded(modelOverloaded: BetaManagedAgentsModelOverloadedError) =
                Error(modelOverloaded = modelOverloaded)

            /** The model request was rate-limited. */
            @JvmStatic
            fun ofModelRateLimited(modelRateLimited: BetaManagedAgentsModelRateLimitedError) =
                Error(modelRateLimited = modelRateLimited)

            /** A model request failed for a reason other than overload or rate-limiting. */
            @JvmStatic
            fun ofModelRequestFailed(modelRequestFailed: BetaManagedAgentsModelRequestFailedError) =
                Error(modelRequestFailed = modelRequestFailed)

            /** Failed to connect to an MCP server. */
            @JvmStatic
            fun ofMcpConnectionFailed(
                mcpConnectionFailed: BetaManagedAgentsMcpConnectionFailedError
            ) = Error(mcpConnectionFailed = mcpConnectionFailed)

            /** Authentication to an MCP server failed. */
            @JvmStatic
            fun ofMcpAuthenticationFailed(
                mcpAuthenticationFailed: BetaManagedAgentsMcpAuthenticationFailedError
            ) = Error(mcpAuthenticationFailed = mcpAuthenticationFailed)

            /**
             * The turn stopped at one of two limits on tool use, not because a request failed. One
             * limit is on tool-use rounds (one model response that calls tools, plus running those
             * tools, is one round). The other is on model responses in a row that each request a
             * single tool call and are cut off by the model's output or context limit before the
             * call is complete. None of those calls runs. `message` states the limit that applied.
             * The thread goes idle with `stop_reason: retries_exhausted` (a child thread then
             * terminates); the next `user.message` starts a new turn. If the session has
             * `async_tools` enabled, the thread can stay `running` first. It can also go idle with
             * `requires_action`, without terminating, if a tool call still waits on the client.
             */
            @JvmStatic
            fun ofToolUseLimitReached(
                toolUseLimitReached: BetaManagedAgentsToolUseLimitReachedError
            ) = Error(toolUseLimitReached = toolUseLimitReached)

            /**
             * The turn stopped because the context was compacted the maximum number of times in a
             * row without the model producing a message or a tool call, not because a request
             * failed. The thread goes idle with `stop_reason: retries_exhausted` (a child thread
             * then terminates); the next `user.message` starts a new turn. If the session has
             * `async_tools` enabled, the thread can stay `running` first. It can also go idle with
             * `requires_action`, without terminating, if a tool call still waits on the client.
             */
            @JvmStatic
            fun ofCompactionLimitReached(
                compactionLimitReached: BetaManagedAgentsCompactionLimitReachedError
            ) = Error(compactionLimitReached = compactionLimitReached)

            /**
             * S3 refused the sandbox's execution role, or the bucket does not belong to the account
             * that created the session. No tool runs in the sandbox until it starts successfully.
             */
            @JvmStatic
            fun ofS3AccessDenied(s3AccessDenied: BetaManagedAgentsS3AccessDeniedErrorObject) =
                Error(s3AccessDenied = s3AccessDenied)

            /**
             * The bucket of a mount, or the object of a copy, does not exist. No tool runs in the
             * sandbox until it starts successfully.
             */
            @JvmStatic
            fun ofS3NotFound(s3NotFound: BetaManagedAgentsS3NotFoundErrorObject) =
                Error(s3NotFound = s3NotFound)

            /**
             * A mount failed, and no more specific error type describes the cause. It can also be
             * sent, with a null `path`, when the sandbox is not ready in time. No tool runs in the
             * sandbox until it starts successfully.
             */
            @JvmStatic
            fun ofS3Mount(s3Mount: BetaManagedAgentsS3MountErrorObject) = Error(s3Mount = s3Mount)

            /**
             * A copy failed, and no more specific error type describes the cause. An object over
             * the `s3_object` size limits is one such cause. No tool runs in the sandbox until it
             * starts successfully.
             */
            @JvmStatic
            fun ofS3Copy(s3Copy: BetaManagedAgentsS3CopyErrorObject) = Error(s3Copy = s3Copy)

            /**
             * The `mount_path` of an `s3_mount` or `s3_object` is at, above, or under a mount the
             * sandbox already holds. An `s3_object` under storage kept for this session alone, such
             * as AgentCore session storage, is not a conflict. A retry cannot clear the conflict:
             * create a new session with another path, or change the sandbox.
             */
            @JvmStatic
            fun ofMountPathConflict(
                mountPathConflict: BetaManagedAgentsMountPathConflictErrorObject
            ) = Error(mountPathConflict = mountPathConflict)

            /**
             * `working_directory` does not exist, and the user the session's tools run as may not
             * create it. A retry cannot clear it: create a new session with another path, or change
             * the sandbox.
             */
            @JvmStatic
            fun ofWorkingDirectory(workingDirectory: BetaManagedAgentsWorkingDirectoryErrorObject) =
                Error(workingDirectory = workingDirectory)
        }

        /** An interface that defines how to map each variant of [Error] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * An unknown or unexpected error occurred during session execution. A fallback variant;
             * clients that don't recognize a new error code can match on `retry_status` and
             * `message` alone.
             */
            fun visitUnknown(unknown: BetaManagedAgentsUnknownError): T

            /** The model is currently overloaded. Emitted after automatic retries are exhausted. */
            fun visitModelOverloaded(modelOverloaded: BetaManagedAgentsModelOverloadedError): T

            /** The model request was rate-limited. */
            fun visitModelRateLimited(modelRateLimited: BetaManagedAgentsModelRateLimitedError): T

            /** A model request failed for a reason other than overload or rate-limiting. */
            fun visitModelRequestFailed(
                modelRequestFailed: BetaManagedAgentsModelRequestFailedError
            ): T

            /** Failed to connect to an MCP server. */
            fun visitMcpConnectionFailed(
                mcpConnectionFailed: BetaManagedAgentsMcpConnectionFailedError
            ): T

            /** Authentication to an MCP server failed. */
            fun visitMcpAuthenticationFailed(
                mcpAuthenticationFailed: BetaManagedAgentsMcpAuthenticationFailedError
            ): T

            /**
             * The turn stopped at one of two limits on tool use, not because a request failed. One
             * limit is on tool-use rounds (one model response that calls tools, plus running those
             * tools, is one round). The other is on model responses in a row that each request a
             * single tool call and are cut off by the model's output or context limit before the
             * call is complete. None of those calls runs. `message` states the limit that applied.
             * The thread goes idle with `stop_reason: retries_exhausted` (a child thread then
             * terminates); the next `user.message` starts a new turn. If the session has
             * `async_tools` enabled, the thread can stay `running` first. It can also go idle with
             * `requires_action`, without terminating, if a tool call still waits on the client.
             */
            fun visitToolUseLimitReached(
                toolUseLimitReached: BetaManagedAgentsToolUseLimitReachedError
            ): T

            /**
             * The turn stopped because the context was compacted the maximum number of times in a
             * row without the model producing a message or a tool call, not because a request
             * failed. The thread goes idle with `stop_reason: retries_exhausted` (a child thread
             * then terminates); the next `user.message` starts a new turn. If the session has
             * `async_tools` enabled, the thread can stay `running` first. It can also go idle with
             * `requires_action`, without terminating, if a tool call still waits on the client.
             */
            fun visitCompactionLimitReached(
                compactionLimitReached: BetaManagedAgentsCompactionLimitReachedError
            ): T

            /**
             * S3 refused the sandbox's execution role, or the bucket does not belong to the account
             * that created the session. No tool runs in the sandbox until it starts successfully.
             */
            fun visitS3AccessDenied(s3AccessDenied: BetaManagedAgentsS3AccessDeniedErrorObject): T

            /**
             * The bucket of a mount, or the object of a copy, does not exist. No tool runs in the
             * sandbox until it starts successfully.
             */
            fun visitS3NotFound(s3NotFound: BetaManagedAgentsS3NotFoundErrorObject): T

            /**
             * A mount failed, and no more specific error type describes the cause. It can also be
             * sent, with a null `path`, when the sandbox is not ready in time. No tool runs in the
             * sandbox until it starts successfully.
             */
            fun visitS3Mount(s3Mount: BetaManagedAgentsS3MountErrorObject): T

            /**
             * A copy failed, and no more specific error type describes the cause. An object over
             * the `s3_object` size limits is one such cause. No tool runs in the sandbox until it
             * starts successfully.
             */
            fun visitS3Copy(s3Copy: BetaManagedAgentsS3CopyErrorObject): T

            /**
             * The `mount_path` of an `s3_mount` or `s3_object` is at, above, or under a mount the
             * sandbox already holds. An `s3_object` under storage kept for this session alone, such
             * as AgentCore session storage, is not a conflict. A retry cannot clear the conflict:
             * create a new session with another path, or change the sandbox.
             */
            fun visitMountPathConflict(
                mountPathConflict: BetaManagedAgentsMountPathConflictErrorObject
            ): T

            /**
             * `working_directory` does not exist, and the user the session's tools run as may not
             * create it. A retry cannot clear it: create a new session with another path, or change
             * the sandbox.
             */
            fun visitWorkingDirectory(
                workingDirectory: BetaManagedAgentsWorkingDirectoryErrorObject
            ): T

            /**
             * Maps an unknown variant of [Error] to a value of type [T].
             *
             * An instance of [Error] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Error: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Error>(Error::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Error {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "unknown_error" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsUnknownError>())
                            ?.let { Error(unknown = it, _json = json) } ?: Error(_json = json)
                    }
                    "model_overloaded_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsModelOverloadedError>(),
                            )
                            ?.let { Error(modelOverloaded = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "model_rate_limited_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsModelRateLimitedError>(),
                            )
                            ?.let { Error(modelRateLimited = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "model_request_failed_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsModelRequestFailedError>(),
                            )
                            ?.let { Error(modelRequestFailed = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "mcp_connection_failed_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsMcpConnectionFailedError>(),
                            )
                            ?.let { Error(mcpConnectionFailed = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "mcp_authentication_failed_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsMcpAuthenticationFailedError>(),
                            )
                            ?.let { Error(mcpAuthenticationFailed = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "tool_use_limit_reached_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsToolUseLimitReachedError>(),
                            )
                            ?.let { Error(toolUseLimitReached = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "compaction_limit_reached_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsCompactionLimitReachedError>(),
                            )
                            ?.let { Error(compactionLimitReached = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "s3_access_denied_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsS3AccessDeniedErrorObject>(),
                            )
                            ?.let { Error(s3AccessDenied = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "s3_not_found_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsS3NotFoundErrorObject>(),
                            )
                            ?.let { Error(s3NotFound = it, _json = json) } ?: Error(_json = json)
                    }
                    "s3_mount_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsS3MountErrorObject>(),
                            )
                            ?.let { Error(s3Mount = it, _json = json) } ?: Error(_json = json)
                    }
                    "s3_copy_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsS3CopyErrorObject>(),
                            )
                            ?.let { Error(s3Copy = it, _json = json) } ?: Error(_json = json)
                    }
                    "mount_path_conflict_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsMountPathConflictErrorObject>(),
                            )
                            ?.let { Error(mountPathConflict = it, _json = json) }
                            ?: Error(_json = json)
                    }
                    "working_directory_error" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsWorkingDirectoryErrorObject>(),
                            )
                            ?.let { Error(workingDirectory = it, _json = json) }
                            ?: Error(_json = json)
                    }
                }

                return Error(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Error>(Error::class) {

            override fun serialize(
                value: Error,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.unknown != null -> generator.writeObject(value.unknown)
                    value.modelOverloaded != null -> generator.writeObject(value.modelOverloaded)
                    value.modelRateLimited != null -> generator.writeObject(value.modelRateLimited)
                    value.modelRequestFailed != null ->
                        generator.writeObject(value.modelRequestFailed)
                    value.mcpConnectionFailed != null ->
                        generator.writeObject(value.mcpConnectionFailed)
                    value.mcpAuthenticationFailed != null ->
                        generator.writeObject(value.mcpAuthenticationFailed)
                    value.toolUseLimitReached != null ->
                        generator.writeObject(value.toolUseLimitReached)
                    value.compactionLimitReached != null ->
                        generator.writeObject(value.compactionLimitReached)
                    value.s3AccessDenied != null -> generator.writeObject(value.s3AccessDenied)
                    value.s3NotFound != null -> generator.writeObject(value.s3NotFound)
                    value.s3Mount != null -> generator.writeObject(value.s3Mount)
                    value.s3Copy != null -> generator.writeObject(value.s3Copy)
                    value.mountPathConflict != null ->
                        generator.writeObject(value.mountPathConflict)
                    value.workingDirectory != null -> generator.writeObject(value.workingDirectory)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Error")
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

                @JvmField val UNKNOWN_ERROR = Type(JsonField.of("unknown_error"))

                @JvmField val MODEL_OVERLOADED_ERROR = Type(JsonField.of("model_overloaded_error"))

                @JvmField
                val MODEL_RATE_LIMITED_ERROR = Type(JsonField.of("model_rate_limited_error"))

                @JvmField
                val MODEL_REQUEST_FAILED_ERROR = Type(JsonField.of("model_request_failed_error"))

                @JvmField
                val MCP_CONNECTION_FAILED_ERROR = Type(JsonField.of("mcp_connection_failed_error"))

                @JvmField
                val MCP_AUTHENTICATION_FAILED_ERROR =
                    Type(JsonField.of("mcp_authentication_failed_error"))

                @JvmField
                val TOOL_USE_LIMIT_REACHED_ERROR =
                    Type(JsonField.of("tool_use_limit_reached_error"))

                @JvmField
                val COMPACTION_LIMIT_REACHED_ERROR =
                    Type(JsonField.of("compaction_limit_reached_error"))

                @JvmField val S3_ACCESS_DENIED_ERROR = Type(JsonField.of("s3_access_denied_error"))

                @JvmField val S3_NOT_FOUND_ERROR = Type(JsonField.of("s3_not_found_error"))

                @JvmField val S3_MOUNT_ERROR = Type(JsonField.of("s3_mount_error"))

                @JvmField val S3_COPY_ERROR = Type(JsonField.of("s3_copy_error"))

                @JvmField
                val MOUNT_PATH_CONFLICT_ERROR = Type(JsonField.of("mount_path_conflict_error"))

                @JvmField
                val WORKING_DIRECTORY_ERROR = Type(JsonField.of("working_directory_error"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "unknown_error" -> UNKNOWN_ERROR
                        "model_overloaded_error" -> MODEL_OVERLOADED_ERROR
                        "model_rate_limited_error" -> MODEL_RATE_LIMITED_ERROR
                        "model_request_failed_error" -> MODEL_REQUEST_FAILED_ERROR
                        "mcp_connection_failed_error" -> MCP_CONNECTION_FAILED_ERROR
                        "mcp_authentication_failed_error" -> MCP_AUTHENTICATION_FAILED_ERROR
                        "tool_use_limit_reached_error" -> TOOL_USE_LIMIT_REACHED_ERROR
                        "compaction_limit_reached_error" -> COMPACTION_LIMIT_REACHED_ERROR
                        "s3_access_denied_error" -> S3_ACCESS_DENIED_ERROR
                        "s3_not_found_error" -> S3_NOT_FOUND_ERROR
                        "s3_mount_error" -> S3_MOUNT_ERROR
                        "s3_copy_error" -> S3_COPY_ERROR
                        "mount_path_conflict_error" -> MOUNT_PATH_CONFLICT_ERROR
                        "working_directory_error" -> WORKING_DIRECTORY_ERROR
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                UNKNOWN_ERROR,
                MODEL_OVERLOADED_ERROR,
                MODEL_RATE_LIMITED_ERROR,
                MODEL_REQUEST_FAILED_ERROR,
                MCP_CONNECTION_FAILED_ERROR,
                MCP_AUTHENTICATION_FAILED_ERROR,
                TOOL_USE_LIMIT_REACHED_ERROR,
                COMPACTION_LIMIT_REACHED_ERROR,
                S3_ACCESS_DENIED_ERROR,
                S3_NOT_FOUND_ERROR,
                S3_MOUNT_ERROR,
                S3_COPY_ERROR,
                MOUNT_PATH_CONFLICT_ERROR,
                WORKING_DIRECTORY_ERROR,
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
                UNKNOWN_ERROR,
                MODEL_OVERLOADED_ERROR,
                MODEL_RATE_LIMITED_ERROR,
                MODEL_REQUEST_FAILED_ERROR,
                MCP_CONNECTION_FAILED_ERROR,
                MCP_AUTHENTICATION_FAILED_ERROR,
                TOOL_USE_LIMIT_REACHED_ERROR,
                COMPACTION_LIMIT_REACHED_ERROR,
                S3_ACCESS_DENIED_ERROR,
                S3_NOT_FOUND_ERROR,
                S3_MOUNT_ERROR,
                S3_COPY_ERROR,
                MOUNT_PATH_CONFLICT_ERROR,
                WORKING_DIRECTORY_ERROR,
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
                    UNKNOWN_ERROR -> Value.UNKNOWN_ERROR
                    MODEL_OVERLOADED_ERROR -> Value.MODEL_OVERLOADED_ERROR
                    MODEL_RATE_LIMITED_ERROR -> Value.MODEL_RATE_LIMITED_ERROR
                    MODEL_REQUEST_FAILED_ERROR -> Value.MODEL_REQUEST_FAILED_ERROR
                    MCP_CONNECTION_FAILED_ERROR -> Value.MCP_CONNECTION_FAILED_ERROR
                    MCP_AUTHENTICATION_FAILED_ERROR -> Value.MCP_AUTHENTICATION_FAILED_ERROR
                    TOOL_USE_LIMIT_REACHED_ERROR -> Value.TOOL_USE_LIMIT_REACHED_ERROR
                    COMPACTION_LIMIT_REACHED_ERROR -> Value.COMPACTION_LIMIT_REACHED_ERROR
                    S3_ACCESS_DENIED_ERROR -> Value.S3_ACCESS_DENIED_ERROR
                    S3_NOT_FOUND_ERROR -> Value.S3_NOT_FOUND_ERROR
                    S3_MOUNT_ERROR -> Value.S3_MOUNT_ERROR
                    S3_COPY_ERROR -> Value.S3_COPY_ERROR
                    MOUNT_PATH_CONFLICT_ERROR -> Value.MOUNT_PATH_CONFLICT_ERROR
                    WORKING_DIRECTORY_ERROR -> Value.WORKING_DIRECTORY_ERROR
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
                    UNKNOWN_ERROR -> Known.UNKNOWN_ERROR
                    MODEL_OVERLOADED_ERROR -> Known.MODEL_OVERLOADED_ERROR
                    MODEL_RATE_LIMITED_ERROR -> Known.MODEL_RATE_LIMITED_ERROR
                    MODEL_REQUEST_FAILED_ERROR -> Known.MODEL_REQUEST_FAILED_ERROR
                    MCP_CONNECTION_FAILED_ERROR -> Known.MCP_CONNECTION_FAILED_ERROR
                    MCP_AUTHENTICATION_FAILED_ERROR -> Known.MCP_AUTHENTICATION_FAILED_ERROR
                    TOOL_USE_LIMIT_REACHED_ERROR -> Known.TOOL_USE_LIMIT_REACHED_ERROR
                    COMPACTION_LIMIT_REACHED_ERROR -> Known.COMPACTION_LIMIT_REACHED_ERROR
                    S3_ACCESS_DENIED_ERROR -> Known.S3_ACCESS_DENIED_ERROR
                    S3_NOT_FOUND_ERROR -> Known.S3_NOT_FOUND_ERROR
                    S3_MOUNT_ERROR -> Known.S3_MOUNT_ERROR
                    S3_COPY_ERROR -> Known.S3_COPY_ERROR
                    MOUNT_PATH_CONFLICT_ERROR -> Known.MOUNT_PATH_CONFLICT_ERROR
                    WORKING_DIRECTORY_ERROR -> Known.WORKING_DIRECTORY_ERROR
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

        return other is BetaManagedAgentsBedrockSessionErrorEvent &&
            id == other.id &&
            error == other.error &&
            processedAt == other.processedAt &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, error, processedAt, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockSessionErrorEvent{id=$id, error=$error, processedAt=$processedAt, type=$type, additionalProperties=$additionalProperties}"
}

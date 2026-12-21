package com.anthropic.models.beta.organization.academy.enrollments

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** One member's record in one Claude Academy course. */
class BetaAcademyEnrollment
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val actor: JsonField<BetaAcademyEnrollmentActor>,
    private val badgeIssuedAt: JsonField<OffsetDateTime>,
    private val courseId: JsonField<String>,
    private val courseTitle: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val status: JsonField<BetaAcademyEnrollmentStatus>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("actor")
        @ExcludeMissing
        actor: JsonField<BetaAcademyEnrollmentActor> = JsonMissing.of(),
        @JsonProperty("badge_issued_at")
        @ExcludeMissing
        badgeIssuedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("course_id") @ExcludeMissing courseId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("course_title")
        @ExcludeMissing
        courseTitle: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("status")
        @ExcludeMissing
        status: JsonField<BetaAcademyEnrollmentStatus> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(
        id,
        actor,
        badgeIssuedAt,
        courseId,
        courseTitle,
        createdAt,
        status,
        type,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * Tagged ID of the enrollment (`acen_` prefix).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The member whose enrollment this is. Check `type` before reading the other fields, because
     * other types can be added.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun actor(): BetaAcademyEnrollmentActor = actor.getRequired("actor")

    /**
     * RFC 3339 timestamp of when the member's badge for the course was issued; null while the
     * member has no badge.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun badgeIssuedAt(): Optional<OffsetDateTime> = badgeIssuedAt.getOptional("badge_issued_at")

    /**
     * ID of the course (`acco_` prefix).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun courseId(): String = courseId.getRequired("course_id")

    /**
     * The course's current title, in English; null when the course is no longer offered to the
     * organization.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun courseTitle(): Optional<String> = courseTitle.getOptional("course_title")

    /**
     * RFC 3339 timestamp of when the member first enrolled.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * How far the member got. Treat a `type` that you do not recognize as not completed.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): BetaAcademyEnrollmentStatus = status.getRequired("status")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("academy_enrollment")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * RFC 3339 timestamp of the latest of: when Claude Academy recorded the enrollment, the last
     * change to `status` or `badge_issued_at`, and when the member moved the enrollment to this
     * organization.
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
     * Returns the raw JSON value of [actor].
     *
     * Unlike [actor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("actor")
    @ExcludeMissing
    fun _actor(): JsonField<BetaAcademyEnrollmentActor> = actor

    /**
     * Returns the raw JSON value of [badgeIssuedAt].
     *
     * Unlike [badgeIssuedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("badge_issued_at")
    @ExcludeMissing
    fun _badgeIssuedAt(): JsonField<OffsetDateTime> = badgeIssuedAt

    /**
     * Returns the raw JSON value of [courseId].
     *
     * Unlike [courseId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("course_id") @ExcludeMissing fun _courseId(): JsonField<String> = courseId

    /**
     * Returns the raw JSON value of [courseTitle].
     *
     * Unlike [courseTitle], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("course_title")
    @ExcludeMissing
    fun _courseTitle(): JsonField<String> = courseTitle

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<BetaAcademyEnrollmentStatus> = status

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
         * Returns a mutable builder for constructing an instance of [BetaAcademyEnrollment].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .actor()
         * .badgeIssuedAt()
         * .courseId()
         * .courseTitle()
         * .createdAt()
         * .status()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaAcademyEnrollment]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var actor: JsonField<BetaAcademyEnrollmentActor>? = null
        private var badgeIssuedAt: JsonField<OffsetDateTime>? = null
        private var courseId: JsonField<String>? = null
        private var courseTitle: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var status: JsonField<BetaAcademyEnrollmentStatus>? = null
        private var type: JsonValue = JsonValue.from("academy_enrollment")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaAcademyEnrollment: BetaAcademyEnrollment) = apply {
            id = betaAcademyEnrollment.id
            actor = betaAcademyEnrollment.actor
            badgeIssuedAt = betaAcademyEnrollment.badgeIssuedAt
            courseId = betaAcademyEnrollment.courseId
            courseTitle = betaAcademyEnrollment.courseTitle
            createdAt = betaAcademyEnrollment.createdAt
            status = betaAcademyEnrollment.status
            type = betaAcademyEnrollment.type
            updatedAt = betaAcademyEnrollment.updatedAt
            additionalProperties = betaAcademyEnrollment.additionalProperties.toMutableMap()
        }

        /** Tagged ID of the enrollment (`acen_` prefix). */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * The member whose enrollment this is. Check `type` before reading the other fields,
         * because other types can be added.
         */
        fun actor(actor: BetaAcademyEnrollmentActor) = actor(JsonField.of(actor))

        /**
         * Sets [Builder.actor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.actor] with a well-typed [BetaAcademyEnrollmentActor]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun actor(actor: JsonField<BetaAcademyEnrollmentActor>) = apply { this.actor = actor }

        /** Alias for calling [actor] with `BetaAcademyEnrollmentActor.ofUser(user)`. */
        fun actor(user: BetaAcademyEnrollmentUserActor) =
            actor(BetaAcademyEnrollmentActor.ofUser(user))

        /**
         * RFC 3339 timestamp of when the member's badge for the course was issued; null while the
         * member has no badge.
         */
        fun badgeIssuedAt(badgeIssuedAt: OffsetDateTime?) =
            badgeIssuedAt(JsonField.ofNullable(badgeIssuedAt))

        /** Alias for calling [Builder.badgeIssuedAt] with `badgeIssuedAt.orElse(null)`. */
        fun badgeIssuedAt(badgeIssuedAt: Optional<OffsetDateTime>) =
            badgeIssuedAt(badgeIssuedAt.getOrNull())

        /**
         * Sets [Builder.badgeIssuedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.badgeIssuedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun badgeIssuedAt(badgeIssuedAt: JsonField<OffsetDateTime>) = apply {
            this.badgeIssuedAt = badgeIssuedAt
        }

        /** ID of the course (`acco_` prefix). */
        fun courseId(courseId: String) = courseId(JsonField.of(courseId))

        /**
         * Sets [Builder.courseId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.courseId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun courseId(courseId: JsonField<String>) = apply { this.courseId = courseId }

        /**
         * The course's current title, in English; null when the course is no longer offered to the
         * organization.
         */
        fun courseTitle(courseTitle: String?) = courseTitle(JsonField.ofNullable(courseTitle))

        /** Alias for calling [Builder.courseTitle] with `courseTitle.orElse(null)`. */
        fun courseTitle(courseTitle: Optional<String>) = courseTitle(courseTitle.getOrNull())

        /**
         * Sets [Builder.courseTitle] to an arbitrary JSON value.
         *
         * You should usually call [Builder.courseTitle] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun courseTitle(courseTitle: JsonField<String>) = apply { this.courseTitle = courseTitle }

        /** RFC 3339 timestamp of when the member first enrolled. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** How far the member got. Treat a `type` that you do not recognize as not completed. */
        fun status(status: BetaAcademyEnrollmentStatus) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [BetaAcademyEnrollmentStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun status(status: JsonField<BetaAcademyEnrollmentStatus>) = apply { this.status = status }

        /** Alias for calling [status] with `BetaAcademyEnrollmentStatus.ofEnrolled(enrolled)`. */
        fun status(enrolled: BetaAcademyEnrollmentEnrolledStatus) =
            status(BetaAcademyEnrollmentStatus.ofEnrolled(enrolled))

        /**
         * Alias for calling [status] with `BetaAcademyEnrollmentStatus.ofInProgress(inProgress)`.
         */
        fun status(inProgress: BetaAcademyEnrollmentInProgressStatus) =
            status(BetaAcademyEnrollmentStatus.ofInProgress(inProgress))

        /** Alias for calling [status] with `BetaAcademyEnrollmentStatus.ofCompleted(completed)`. */
        fun status(completed: BetaAcademyEnrollmentCompletedStatus) =
            status(BetaAcademyEnrollmentStatus.ofCompleted(completed))

        /**
         * Alias for calling [status] with the following:
         * ```java
         * BetaAcademyEnrollmentCompletedStatus.builder()
         *     .completedAt(completedAt)
         *     .build()
         * ```
         */
        fun completedStatus(completedAt: OffsetDateTime?) =
            status(BetaAcademyEnrollmentCompletedStatus.builder().completedAt(completedAt).build())

        /** Alias for calling [completedStatus] with `completedAt.orElse(null)`. */
        fun completedStatus(completedAt: Optional<OffsetDateTime>) =
            completedStatus(completedAt.getOrNull())

        /** Alias for calling [status] with `BetaAcademyEnrollmentStatus.ofWithdrawn(withdrawn)`. */
        fun status(withdrawn: BetaAcademyEnrollmentWithdrawnStatus) =
            status(BetaAcademyEnrollmentStatus.ofWithdrawn(withdrawn))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("academy_enrollment")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * RFC 3339 timestamp of the latest of: when Claude Academy recorded the enrollment, the
         * last change to `status` or `badge_issued_at`, and when the member moved the enrollment to
         * this organization.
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
         * Returns an immutable instance of [BetaAcademyEnrollment].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .actor()
         * .badgeIssuedAt()
         * .courseId()
         * .courseTitle()
         * .createdAt()
         * .status()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaAcademyEnrollment =
            BetaAcademyEnrollment(
                checkRequired("id", id),
                checkRequired("actor", actor),
                checkRequired("badgeIssuedAt", badgeIssuedAt),
                checkRequired("courseId", courseId),
                checkRequired("courseTitle", courseTitle),
                checkRequired("createdAt", createdAt),
                checkRequired("status", status),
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
    fun validate(): BetaAcademyEnrollment = apply {
        if (validated) {
            return@apply
        }

        id()
        actor().validate()
        badgeIssuedAt()
        courseId()
        courseTitle()
        createdAt()
        status().validate()
        _type().let {
            if (it != JsonValue.from("academy_enrollment")) {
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
            (actor.asKnown().getOrNull()?.validity() ?: 0) +
            (if (badgeIssuedAt.asKnown().isPresent) 1 else 0) +
            (if (courseId.asKnown().isPresent) 1 else 0) +
            (if (courseTitle.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("academy_enrollment")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaAcademyEnrollment &&
            id == other.id &&
            actor == other.actor &&
            badgeIssuedAt == other.badgeIssuedAt &&
            courseId == other.courseId &&
            courseTitle == other.courseTitle &&
            createdAt == other.createdAt &&
            status == other.status &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            actor,
            badgeIssuedAt,
            courseId,
            courseTitle,
            createdAt,
            status,
            type,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaAcademyEnrollment{id=$id, actor=$actor, badgeIssuedAt=$badgeIssuedAt, courseId=$courseId, courseTitle=$courseTitle, createdAt=$createdAt, status=$status, type=$type, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}

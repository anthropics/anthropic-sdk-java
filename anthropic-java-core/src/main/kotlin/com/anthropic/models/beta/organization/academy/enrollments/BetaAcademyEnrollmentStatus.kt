package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

@JsonDeserialize(using = BetaAcademyEnrollmentStatus.Deserializer::class)
@JsonSerialize(using = BetaAcademyEnrollmentStatus.Serializer::class)
class BetaAcademyEnrollmentStatus
private constructor(
    private val enrolled: BetaAcademyEnrollmentEnrolledStatus? = null,
    private val inProgress: BetaAcademyEnrollmentInProgressStatus? = null,
    private val completed: BetaAcademyEnrollmentCompletedStatus? = null,
    private val withdrawn: BetaAcademyEnrollmentWithdrawnStatus? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            enrolled != null -> Type.ENROLLED
            inProgress != null -> Type.IN_PROGRESS
            completed != null -> Type.COMPLETED
            withdrawn != null -> Type.WITHDRAWN
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    /** The member has enrolled. */
    fun enrolled(): Optional<BetaAcademyEnrollmentEnrolledStatus> = Optional.ofNullable(enrolled)

    /** The member has started a lesson. */
    fun inProgress(): Optional<BetaAcademyEnrollmentInProgressStatus> =
        Optional.ofNullable(inProgress)

    /** The member has completed the course. */
    fun completed(): Optional<BetaAcademyEnrollmentCompletedStatus> = Optional.ofNullable(completed)

    /** The member has withdrawn from the course. */
    fun withdrawn(): Optional<BetaAcademyEnrollmentWithdrawnStatus> = Optional.ofNullable(withdrawn)

    fun isEnrolled(): Boolean = enrolled != null

    fun isInProgress(): Boolean = inProgress != null

    fun isCompleted(): Boolean = completed != null

    fun isWithdrawn(): Boolean = withdrawn != null

    /** The member has enrolled. */
    fun asEnrolled(): BetaAcademyEnrollmentEnrolledStatus = enrolled.getOrThrow("enrolled")

    /** The member has started a lesson. */
    fun asInProgress(): BetaAcademyEnrollmentInProgressStatus = inProgress.getOrThrow("inProgress")

    /** The member has completed the course. */
    fun asCompleted(): BetaAcademyEnrollmentCompletedStatus = completed.getOrThrow("completed")

    /** The member has withdrawn from the course. */
    fun asWithdrawn(): BetaAcademyEnrollmentWithdrawnStatus = withdrawn.getOrThrow("withdrawn")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.anthropic.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = betaAcademyEnrollmentStatus.accept(new BetaAcademyEnrollmentStatus.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitEnrolled(BetaAcademyEnrollmentEnrolledStatus enrolled) {
     *         return Optional.of(enrolled.toString());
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
     * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            enrolled != null -> visitor.visitEnrolled(enrolled)
            inProgress != null -> visitor.visitInProgress(inProgress)
            completed != null -> visitor.visitCompleted(completed)
            withdrawn != null -> visitor.visitWithdrawn(withdrawn)
            else -> visitor.unknown(_json)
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
    fun validate(): BetaAcademyEnrollmentStatus = apply {
        if (validated) {
            return@apply
        }

        when {
            enrolled != null -> enrolled.validate()
            inProgress != null -> inProgress.validate()
            completed != null -> completed.validate()
            withdrawn != null -> withdrawn.validate()
            else ->
                throw AnthropicInvalidDataException("Unknown BetaAcademyEnrollmentStatus: $_json")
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
        when {
            enrolled != null -> enrolled.validity()
            inProgress != null -> inProgress.validity()
            completed != null -> completed.validity()
            withdrawn != null -> withdrawn.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaAcademyEnrollmentStatus &&
            enrolled == other.enrolled &&
            inProgress == other.inProgress &&
            completed == other.completed &&
            withdrawn == other.withdrawn
    }

    override fun hashCode(): Int = Objects.hash(enrolled, inProgress, completed, withdrawn)

    override fun toString(): String =
        when {
            enrolled != null -> "BetaAcademyEnrollmentStatus{enrolled=$enrolled}"
            inProgress != null -> "BetaAcademyEnrollmentStatus{inProgress=$inProgress}"
            completed != null -> "BetaAcademyEnrollmentStatus{completed=$completed}"
            withdrawn != null -> "BetaAcademyEnrollmentStatus{withdrawn=$withdrawn}"
            _json != null -> "BetaAcademyEnrollmentStatus{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaAcademyEnrollmentStatus")
        }

    companion object {

        /** The member has enrolled. */
        @JvmStatic
        fun ofEnrolled(enrolled: BetaAcademyEnrollmentEnrolledStatus) =
            BetaAcademyEnrollmentStatus(enrolled = enrolled)

        /** The member has started a lesson. */
        @JvmStatic
        fun ofInProgress(inProgress: BetaAcademyEnrollmentInProgressStatus) =
            BetaAcademyEnrollmentStatus(inProgress = inProgress)

        /** The member has completed the course. */
        @JvmStatic
        fun ofCompleted(completed: BetaAcademyEnrollmentCompletedStatus) =
            BetaAcademyEnrollmentStatus(completed = completed)

        /**
         * Returns an immutable instance of [BetaAcademyEnrollmentStatus] whose [ofCompleted]
         * variant is built from the given required [completedAt].
         */
        @JvmStatic
        fun ofCompleted(completedAt: OffsetDateTime?) =
            ofCompleted(BetaAcademyEnrollmentCompletedStatus.of(completedAt))

        /** Alias for calling [ofCompleted] with `completedAt.orElse(null)`. */
        @JvmStatic
        fun ofCompleted(completedAt: Optional<OffsetDateTime>) =
            ofCompleted(completedAt.getOrNull())

        /** The member has withdrawn from the course. */
        @JvmStatic
        fun ofWithdrawn(withdrawn: BetaAcademyEnrollmentWithdrawnStatus) =
            BetaAcademyEnrollmentStatus(withdrawn = withdrawn)
    }

    /**
     * An interface that defines how to map each variant of [BetaAcademyEnrollmentStatus] to a value
     * of type [T].
     */
    interface Visitor<out T> {

        /** The member has enrolled. */
        fun visitEnrolled(enrolled: BetaAcademyEnrollmentEnrolledStatus): T

        /** The member has started a lesson. */
        fun visitInProgress(inProgress: BetaAcademyEnrollmentInProgressStatus): T

        /** The member has completed the course. */
        fun visitCompleted(completed: BetaAcademyEnrollmentCompletedStatus): T

        /** The member has withdrawn from the course. */
        fun visitWithdrawn(withdrawn: BetaAcademyEnrollmentWithdrawnStatus): T

        /**
         * Maps an unknown variant of [BetaAcademyEnrollmentStatus] to a value of type [T].
         *
         * An instance of [BetaAcademyEnrollmentStatus] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaAcademyEnrollmentStatus: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaAcademyEnrollmentStatus>(BetaAcademyEnrollmentStatus::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaAcademyEnrollmentStatus {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "enrolled" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaAcademyEnrollmentEnrolledStatus>(),
                        )
                        ?.let { BetaAcademyEnrollmentStatus(enrolled = it, _json = json) }
                        ?: BetaAcademyEnrollmentStatus(_json = json)
                }
                "in_progress" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaAcademyEnrollmentInProgressStatus>(),
                        )
                        ?.let { BetaAcademyEnrollmentStatus(inProgress = it, _json = json) }
                        ?: BetaAcademyEnrollmentStatus(_json = json)
                }
                "completed" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaAcademyEnrollmentCompletedStatus>(),
                        )
                        ?.let { BetaAcademyEnrollmentStatus(completed = it, _json = json) }
                        ?: BetaAcademyEnrollmentStatus(_json = json)
                }
                "withdrawn" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaAcademyEnrollmentWithdrawnStatus>(),
                        )
                        ?.let { BetaAcademyEnrollmentStatus(withdrawn = it, _json = json) }
                        ?: BetaAcademyEnrollmentStatus(_json = json)
                }
            }

            return BetaAcademyEnrollmentStatus(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaAcademyEnrollmentStatus>(BetaAcademyEnrollmentStatus::class) {

        override fun serialize(
            value: BetaAcademyEnrollmentStatus,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.enrolled != null -> generator.writeObject(value.enrolled)
                value.inProgress != null -> generator.writeObject(value.inProgress)
                value.completed != null -> generator.writeObject(value.completed)
                value.withdrawn != null -> generator.writeObject(value.withdrawn)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaAcademyEnrollmentStatus")
            }
        }
    }

    class Type private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ENROLLED = Type(JsonField.of("enrolled"))

            @JvmField val IN_PROGRESS = Type(JsonField.of("in_progress"))

            @JvmField val COMPLETED = Type(JsonField.of("completed"))

            @JvmField val WITHDRAWN = Type(JsonField.of("withdrawn"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "enrolled" -> ENROLLED
                    "in_progress" -> IN_PROGRESS
                    "completed" -> COMPLETED
                    "withdrawn" -> WITHDRAWN
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            ENROLLED,
            IN_PROGRESS,
            COMPLETED,
            WITHDRAWN,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ENROLLED,
            IN_PROGRESS,
            COMPLETED,
            WITHDRAWN,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                ENROLLED -> Value.ENROLLED
                IN_PROGRESS -> Value.IN_PROGRESS
                COMPLETED -> Value.COMPLETED
                WITHDRAWN -> Value.WITHDRAWN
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
                ENROLLED -> Known.ENROLLED
                IN_PROGRESS -> Known.IN_PROGRESS
                COMPLETED -> Known.COMPLETED
                WITHDRAWN -> Known.WITHDRAWN
                else -> throw AnthropicInvalidDataException("Unknown Type: $value")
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

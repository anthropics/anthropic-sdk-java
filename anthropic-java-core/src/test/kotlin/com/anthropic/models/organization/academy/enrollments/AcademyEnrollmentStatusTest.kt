package com.anthropic.models.organization.academy.enrollments

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class AcademyEnrollmentStatusTest {

    @Test
    fun ofEnrolled() {
        val enrolled = AcademyEnrollmentEnrolledStatus.builder().build()

        val academyEnrollmentStatus = AcademyEnrollmentStatus.ofEnrolled(enrolled)

        assertThat(presentVariants(academyEnrollmentStatus))
            .isEqualTo(mapOf("enrolled" to Optional.of(enrolled)))
    }

    @Test
    fun ofEnrolledRoundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentStatus =
            AcademyEnrollmentStatus.ofEnrolled(AcademyEnrollmentEnrolledStatus.builder().build())

        val roundtrippedAcademyEnrollmentStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentStatus),
                jacksonTypeRef<AcademyEnrollmentStatus>(),
            )

        assertThat(roundtrippedAcademyEnrollmentStatus).isEqualTo(academyEnrollmentStatus)
    }

    @Test
    fun ofInProgress() {
        val inProgress = AcademyEnrollmentInProgressStatus.builder().build()

        val academyEnrollmentStatus = AcademyEnrollmentStatus.ofInProgress(inProgress)

        assertThat(presentVariants(academyEnrollmentStatus))
            .isEqualTo(mapOf("inProgress" to Optional.of(inProgress)))
    }

    @Test
    fun ofInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentStatus =
            AcademyEnrollmentStatus.ofInProgress(
                AcademyEnrollmentInProgressStatus.builder().build()
            )

        val roundtrippedAcademyEnrollmentStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentStatus),
                jacksonTypeRef<AcademyEnrollmentStatus>(),
            )

        assertThat(roundtrippedAcademyEnrollmentStatus).isEqualTo(academyEnrollmentStatus)
    }

    @Test
    fun ofCompleted() {
        val completed =
            AcademyEnrollmentCompletedStatus.of(OffsetDateTime.parse("2026-12-08T18:04:00Z"))

        val academyEnrollmentStatus = AcademyEnrollmentStatus.ofCompleted(completed)

        assertThat(presentVariants(academyEnrollmentStatus))
            .isEqualTo(mapOf("completed" to Optional.of(completed)))
    }

    @Test
    fun ofCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentStatus =
            AcademyEnrollmentStatus.ofCompleted(
                AcademyEnrollmentCompletedStatus.of(OffsetDateTime.parse("2026-12-08T18:04:00Z"))
            )

        val roundtrippedAcademyEnrollmentStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentStatus),
                jacksonTypeRef<AcademyEnrollmentStatus>(),
            )

        assertThat(roundtrippedAcademyEnrollmentStatus).isEqualTo(academyEnrollmentStatus)
    }

    @Test
    fun ofWithdrawn() {
        val withdrawn = AcademyEnrollmentWithdrawnStatus.builder().build()

        val academyEnrollmentStatus = AcademyEnrollmentStatus.ofWithdrawn(withdrawn)

        assertThat(presentVariants(academyEnrollmentStatus))
            .isEqualTo(mapOf("withdrawn" to Optional.of(withdrawn)))
    }

    @Test
    fun ofWithdrawnRoundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentStatus =
            AcademyEnrollmentStatus.ofWithdrawn(AcademyEnrollmentWithdrawnStatus.builder().build())

        val roundtrippedAcademyEnrollmentStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentStatus),
                jacksonTypeRef<AcademyEnrollmentStatus>(),
            )

        assertThat(roundtrippedAcademyEnrollmentStatus).isEqualTo(academyEnrollmentStatus)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val academyEnrollmentStatus =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<AcademyEnrollmentStatus>())

        val e = assertThrows<AnthropicInvalidDataException> { academyEnrollmentStatus.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        academyEnrollmentStatus: AcademyEnrollmentStatus
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enrolled" to academyEnrollmentStatus.enrolled(),
                "inProgress" to academyEnrollmentStatus.inProgress(),
                "completed" to academyEnrollmentStatus.completed(),
                "withdrawn" to academyEnrollmentStatus.withdrawn(),
            )
            .filterValues { it.isPresent }
}

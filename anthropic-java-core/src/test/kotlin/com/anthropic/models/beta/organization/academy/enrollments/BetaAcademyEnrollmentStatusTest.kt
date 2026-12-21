package com.anthropic.models.beta.organization.academy.enrollments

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

internal class BetaAcademyEnrollmentStatusTest {

    @Test
    fun ofEnrolled() {
        val enrolled = BetaAcademyEnrollmentEnrolledStatus.builder().build()

        val betaAcademyEnrollmentStatus = BetaAcademyEnrollmentStatus.ofEnrolled(enrolled)

        assertThat(presentVariants(betaAcademyEnrollmentStatus))
            .isEqualTo(mapOf("enrolled" to Optional.of(enrolled)))
    }

    @Test
    fun ofEnrolledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentStatus =
            BetaAcademyEnrollmentStatus.ofEnrolled(
                BetaAcademyEnrollmentEnrolledStatus.builder().build()
            )

        val roundtrippedBetaAcademyEnrollmentStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentStatus),
                jacksonTypeRef<BetaAcademyEnrollmentStatus>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentStatus).isEqualTo(betaAcademyEnrollmentStatus)
    }

    @Test
    fun ofInProgress() {
        val inProgress = BetaAcademyEnrollmentInProgressStatus.builder().build()

        val betaAcademyEnrollmentStatus = BetaAcademyEnrollmentStatus.ofInProgress(inProgress)

        assertThat(presentVariants(betaAcademyEnrollmentStatus))
            .isEqualTo(mapOf("inProgress" to Optional.of(inProgress)))
    }

    @Test
    fun ofInProgressRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentStatus =
            BetaAcademyEnrollmentStatus.ofInProgress(
                BetaAcademyEnrollmentInProgressStatus.builder().build()
            )

        val roundtrippedBetaAcademyEnrollmentStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentStatus),
                jacksonTypeRef<BetaAcademyEnrollmentStatus>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentStatus).isEqualTo(betaAcademyEnrollmentStatus)
    }

    @Test
    fun ofCompleted() {
        val completed =
            BetaAcademyEnrollmentCompletedStatus.of(OffsetDateTime.parse("2026-12-08T18:04:00Z"))

        val betaAcademyEnrollmentStatus = BetaAcademyEnrollmentStatus.ofCompleted(completed)

        assertThat(presentVariants(betaAcademyEnrollmentStatus))
            .isEqualTo(mapOf("completed" to Optional.of(completed)))
    }

    @Test
    fun ofCompletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentStatus =
            BetaAcademyEnrollmentStatus.ofCompleted(
                BetaAcademyEnrollmentCompletedStatus.of(
                    OffsetDateTime.parse("2026-12-08T18:04:00Z")
                )
            )

        val roundtrippedBetaAcademyEnrollmentStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentStatus),
                jacksonTypeRef<BetaAcademyEnrollmentStatus>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentStatus).isEqualTo(betaAcademyEnrollmentStatus)
    }

    @Test
    fun ofWithdrawn() {
        val withdrawn = BetaAcademyEnrollmentWithdrawnStatus.builder().build()

        val betaAcademyEnrollmentStatus = BetaAcademyEnrollmentStatus.ofWithdrawn(withdrawn)

        assertThat(presentVariants(betaAcademyEnrollmentStatus))
            .isEqualTo(mapOf("withdrawn" to Optional.of(withdrawn)))
    }

    @Test
    fun ofWithdrawnRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentStatus =
            BetaAcademyEnrollmentStatus.ofWithdrawn(
                BetaAcademyEnrollmentWithdrawnStatus.builder().build()
            )

        val roundtrippedBetaAcademyEnrollmentStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentStatus),
                jacksonTypeRef<BetaAcademyEnrollmentStatus>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentStatus).isEqualTo(betaAcademyEnrollmentStatus)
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
        val betaAcademyEnrollmentStatus =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaAcademyEnrollmentStatus>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaAcademyEnrollmentStatus.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaAcademyEnrollmentStatus: BetaAcademyEnrollmentStatus
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enrolled" to betaAcademyEnrollmentStatus.enrolled(),
                "inProgress" to betaAcademyEnrollmentStatus.inProgress(),
                "completed" to betaAcademyEnrollmentStatus.completed(),
                "withdrawn" to betaAcademyEnrollmentStatus.withdrawn(),
            )
            .filterValues { it.isPresent }
}

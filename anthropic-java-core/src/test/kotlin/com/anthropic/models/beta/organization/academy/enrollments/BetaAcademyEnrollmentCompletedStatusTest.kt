package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAcademyEnrollmentCompletedStatusTest {

    @Test
    fun create() {
        val betaAcademyEnrollmentCompletedStatus =
            BetaAcademyEnrollmentCompletedStatus.of(OffsetDateTime.parse("2026-12-08T18:04:00Z"))

        assertThat(betaAcademyEnrollmentCompletedStatus.completedAt())
            .contains(OffsetDateTime.parse("2026-12-08T18:04:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentCompletedStatus =
            BetaAcademyEnrollmentCompletedStatus.of(OffsetDateTime.parse("2026-12-08T18:04:00Z"))

        val roundtrippedBetaAcademyEnrollmentCompletedStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentCompletedStatus),
                jacksonTypeRef<BetaAcademyEnrollmentCompletedStatus>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentCompletedStatus)
            .isEqualTo(betaAcademyEnrollmentCompletedStatus)
    }
}

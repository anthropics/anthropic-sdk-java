package com.anthropic.models.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AcademyEnrollmentCompletedStatusTest {

    @Test
    fun create() {
        val academyEnrollmentCompletedStatus =
            AcademyEnrollmentCompletedStatus.of(OffsetDateTime.parse("2026-12-08T18:04:00Z"))

        assertThat(academyEnrollmentCompletedStatus.completedAt())
            .contains(OffsetDateTime.parse("2026-12-08T18:04:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentCompletedStatus =
            AcademyEnrollmentCompletedStatus.of(OffsetDateTime.parse("2026-12-08T18:04:00Z"))

        val roundtrippedAcademyEnrollmentCompletedStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentCompletedStatus),
                jacksonTypeRef<AcademyEnrollmentCompletedStatus>(),
            )

        assertThat(roundtrippedAcademyEnrollmentCompletedStatus)
            .isEqualTo(academyEnrollmentCompletedStatus)
    }
}

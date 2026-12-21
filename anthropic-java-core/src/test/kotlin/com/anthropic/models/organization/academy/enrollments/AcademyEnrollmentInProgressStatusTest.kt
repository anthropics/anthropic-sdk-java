package com.anthropic.models.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AcademyEnrollmentInProgressStatusTest {

    @Test
    fun create() {
        val academyEnrollmentInProgressStatus = AcademyEnrollmentInProgressStatus.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentInProgressStatus = AcademyEnrollmentInProgressStatus.builder().build()

        val roundtrippedAcademyEnrollmentInProgressStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentInProgressStatus),
                jacksonTypeRef<AcademyEnrollmentInProgressStatus>(),
            )

        assertThat(roundtrippedAcademyEnrollmentInProgressStatus)
            .isEqualTo(academyEnrollmentInProgressStatus)
    }
}

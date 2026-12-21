package com.anthropic.models.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AcademyEnrollmentEnrolledStatusTest {

    @Test
    fun create() {
        val academyEnrollmentEnrolledStatus = AcademyEnrollmentEnrolledStatus.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentEnrolledStatus = AcademyEnrollmentEnrolledStatus.builder().build()

        val roundtrippedAcademyEnrollmentEnrolledStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentEnrolledStatus),
                jacksonTypeRef<AcademyEnrollmentEnrolledStatus>(),
            )

        assertThat(roundtrippedAcademyEnrollmentEnrolledStatus)
            .isEqualTo(academyEnrollmentEnrolledStatus)
    }
}

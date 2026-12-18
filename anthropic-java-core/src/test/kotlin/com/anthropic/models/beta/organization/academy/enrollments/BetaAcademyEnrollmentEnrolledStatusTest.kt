package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAcademyEnrollmentEnrolledStatusTest {

    @Test
    fun create() {
        val betaAcademyEnrollmentEnrolledStatus =
            BetaAcademyEnrollmentEnrolledStatus.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentEnrolledStatus =
            BetaAcademyEnrollmentEnrolledStatus.builder().build()

        val roundtrippedBetaAcademyEnrollmentEnrolledStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentEnrolledStatus),
                jacksonTypeRef<BetaAcademyEnrollmentEnrolledStatus>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentEnrolledStatus)
            .isEqualTo(betaAcademyEnrollmentEnrolledStatus)
    }
}

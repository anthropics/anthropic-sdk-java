package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAcademyEnrollmentInProgressStatusTest {

    @Test
    fun create() {
        val betaAcademyEnrollmentInProgressStatus =
            BetaAcademyEnrollmentInProgressStatus.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentInProgressStatus =
            BetaAcademyEnrollmentInProgressStatus.builder().build()

        val roundtrippedBetaAcademyEnrollmentInProgressStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentInProgressStatus),
                jacksonTypeRef<BetaAcademyEnrollmentInProgressStatus>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentInProgressStatus)
            .isEqualTo(betaAcademyEnrollmentInProgressStatus)
    }
}

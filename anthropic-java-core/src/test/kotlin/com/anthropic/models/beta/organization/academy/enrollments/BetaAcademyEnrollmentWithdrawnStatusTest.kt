package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAcademyEnrollmentWithdrawnStatusTest {

    @Test
    fun create() {
        val betaAcademyEnrollmentWithdrawnStatus =
            BetaAcademyEnrollmentWithdrawnStatus.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentWithdrawnStatus =
            BetaAcademyEnrollmentWithdrawnStatus.builder().build()

        val roundtrippedBetaAcademyEnrollmentWithdrawnStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentWithdrawnStatus),
                jacksonTypeRef<BetaAcademyEnrollmentWithdrawnStatus>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentWithdrawnStatus)
            .isEqualTo(betaAcademyEnrollmentWithdrawnStatus)
    }
}

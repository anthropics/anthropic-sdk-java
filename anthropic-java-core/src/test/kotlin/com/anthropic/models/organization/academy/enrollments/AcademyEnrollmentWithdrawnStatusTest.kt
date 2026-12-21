package com.anthropic.models.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AcademyEnrollmentWithdrawnStatusTest {

    @Test
    fun create() {
        val academyEnrollmentWithdrawnStatus = AcademyEnrollmentWithdrawnStatus.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentWithdrawnStatus = AcademyEnrollmentWithdrawnStatus.builder().build()

        val roundtrippedAcademyEnrollmentWithdrawnStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentWithdrawnStatus),
                jacksonTypeRef<AcademyEnrollmentWithdrawnStatus>(),
            )

        assertThat(roundtrippedAcademyEnrollmentWithdrawnStatus)
            .isEqualTo(academyEnrollmentWithdrawnStatus)
    }
}

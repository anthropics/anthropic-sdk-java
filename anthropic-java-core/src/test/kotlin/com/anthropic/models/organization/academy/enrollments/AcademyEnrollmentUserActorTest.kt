package com.anthropic.models.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AcademyEnrollmentUserActorTest {

    @Test
    fun create() {
        val academyEnrollmentUserActor =
            AcademyEnrollmentUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        assertThat(academyEnrollmentUserActor.emailAddress()).contains("user@example.com")
        assertThat(academyEnrollmentUserActor.userId()).isEqualTo("user_01WxYzAbCdEfGhJkMnPqRsTu")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentUserActor =
            AcademyEnrollmentUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        val roundtrippedAcademyEnrollmentUserActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentUserActor),
                jacksonTypeRef<AcademyEnrollmentUserActor>(),
            )

        assertThat(roundtrippedAcademyEnrollmentUserActor).isEqualTo(academyEnrollmentUserActor)
    }
}

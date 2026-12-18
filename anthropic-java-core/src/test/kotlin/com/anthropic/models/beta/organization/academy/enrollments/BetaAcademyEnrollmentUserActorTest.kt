package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAcademyEnrollmentUserActorTest {

    @Test
    fun create() {
        val betaAcademyEnrollmentUserActor =
            BetaAcademyEnrollmentUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        assertThat(betaAcademyEnrollmentUserActor.emailAddress()).contains("user@example.com")
        assertThat(betaAcademyEnrollmentUserActor.userId())
            .isEqualTo("user_01WxYzAbCdEfGhJkMnPqRsTu")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentUserActor =
            BetaAcademyEnrollmentUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        val roundtrippedBetaAcademyEnrollmentUserActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentUserActor),
                jacksonTypeRef<BetaAcademyEnrollmentUserActor>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentUserActor)
            .isEqualTo(betaAcademyEnrollmentUserActor)
    }
}

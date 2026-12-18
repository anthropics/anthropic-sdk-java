package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAcademyEnrollmentTest {

    @Test
    fun create() {
        val betaAcademyEnrollment =
            BetaAcademyEnrollment.builder()
                .id("acen_01HXYZABCDEFGH")
                .actor(
                    BetaAcademyEnrollmentUserActor.builder()
                        .emailAddress("user@example.com")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .badgeIssuedAt(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
                .courseId("acco_tk9do23ky8ac")
                .courseTitle("Claude Code 101")
                .createdAt(OffsetDateTime.parse("2026-12-03T16:20:00Z"))
                .status(BetaAcademyEnrollmentEnrolledStatus.builder().build())
                .updatedAt(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
                .build()

        assertThat(betaAcademyEnrollment.id()).isEqualTo("acen_01HXYZABCDEFGH")
        assertThat(betaAcademyEnrollment.actor())
            .isEqualTo(
                BetaAcademyEnrollmentActor.ofUser(
                    BetaAcademyEnrollmentUserActor.builder()
                        .emailAddress("user@example.com")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
            )
        assertThat(betaAcademyEnrollment.badgeIssuedAt())
            .contains(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
        assertThat(betaAcademyEnrollment.courseId()).isEqualTo("acco_tk9do23ky8ac")
        assertThat(betaAcademyEnrollment.courseTitle()).contains("Claude Code 101")
        assertThat(betaAcademyEnrollment.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-12-03T16:20:00Z"))
        assertThat(betaAcademyEnrollment.status())
            .isEqualTo(
                BetaAcademyEnrollmentStatus.ofEnrolled(
                    BetaAcademyEnrollmentEnrolledStatus.builder().build()
                )
            )
        assertThat(betaAcademyEnrollment.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollment =
            BetaAcademyEnrollment.builder()
                .id("acen_01HXYZABCDEFGH")
                .actor(
                    BetaAcademyEnrollmentUserActor.builder()
                        .emailAddress("user@example.com")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .badgeIssuedAt(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
                .courseId("acco_tk9do23ky8ac")
                .courseTitle("Claude Code 101")
                .createdAt(OffsetDateTime.parse("2026-12-03T16:20:00Z"))
                .status(BetaAcademyEnrollmentEnrolledStatus.builder().build())
                .updatedAt(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
                .build()

        val roundtrippedBetaAcademyEnrollment =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollment),
                jacksonTypeRef<BetaAcademyEnrollment>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollment).isEqualTo(betaAcademyEnrollment)
    }
}

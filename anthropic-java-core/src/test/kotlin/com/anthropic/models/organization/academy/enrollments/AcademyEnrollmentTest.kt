package com.anthropic.models.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AcademyEnrollmentTest {

    @Test
    fun create() {
        val academyEnrollment =
            AcademyEnrollment.builder()
                .id("acen_01HXYZABCDEFGH")
                .actor(
                    AcademyEnrollmentUserActor.builder()
                        .emailAddress("user@example.com")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .badgeIssuedAt(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
                .courseId("acco_tk9do23ky8ac")
                .courseTitle("Claude Code 101")
                .createdAt(OffsetDateTime.parse("2026-12-03T16:20:00Z"))
                .status(AcademyEnrollmentEnrolledStatus.builder().build())
                .updatedAt(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
                .build()

        assertThat(academyEnrollment.id()).isEqualTo("acen_01HXYZABCDEFGH")
        assertThat(academyEnrollment.actor())
            .isEqualTo(
                AcademyEnrollmentActor.ofUser(
                    AcademyEnrollmentUserActor.builder()
                        .emailAddress("user@example.com")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
            )
        assertThat(academyEnrollment.badgeIssuedAt())
            .contains(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
        assertThat(academyEnrollment.courseId()).isEqualTo("acco_tk9do23ky8ac")
        assertThat(academyEnrollment.courseTitle()).contains("Claude Code 101")
        assertThat(academyEnrollment.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-12-03T16:20:00Z"))
        assertThat(academyEnrollment.status())
            .isEqualTo(
                AcademyEnrollmentStatus.ofEnrolled(
                    AcademyEnrollmentEnrolledStatus.builder().build()
                )
            )
        assertThat(academyEnrollment.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollment =
            AcademyEnrollment.builder()
                .id("acen_01HXYZABCDEFGH")
                .actor(
                    AcademyEnrollmentUserActor.builder()
                        .emailAddress("user@example.com")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .badgeIssuedAt(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
                .courseId("acco_tk9do23ky8ac")
                .courseTitle("Claude Code 101")
                .createdAt(OffsetDateTime.parse("2026-12-03T16:20:00Z"))
                .status(AcademyEnrollmentEnrolledStatus.builder().build())
                .updatedAt(OffsetDateTime.parse("2026-12-08T18:04:10Z"))
                .build()

        val roundtrippedAcademyEnrollment =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollment),
                jacksonTypeRef<AcademyEnrollment>(),
            )

        assertThat(roundtrippedAcademyEnrollment).isEqualTo(academyEnrollment)
    }
}

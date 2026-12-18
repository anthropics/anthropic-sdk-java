package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EnrollmentListPageResponseTest {

    @Test
    fun create() {
        val enrollmentListPageResponse =
            EnrollmentListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        assertThat(enrollmentListPageResponse.data())
            .containsExactly(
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
            )
        assertThat(enrollmentListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val enrollmentListPageResponse =
            EnrollmentListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        val roundtrippedEnrollmentListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(enrollmentListPageResponse),
                jacksonTypeRef<EnrollmentListPageResponse>(),
            )

        assertThat(roundtrippedEnrollmentListPageResponse).isEqualTo(enrollmentListPageResponse)
    }
}

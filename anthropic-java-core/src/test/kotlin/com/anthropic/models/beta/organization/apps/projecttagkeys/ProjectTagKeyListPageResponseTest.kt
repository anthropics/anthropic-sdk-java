package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectTagKeyListPageResponseTest {

    @Test
    fun create() {
        val projectTagKeyListPageResponse =
            ProjectTagKeyListPageResponse.builder()
                .addData(
                    BetaProjectTagKey.builder()
                        .id("id")
                        .allowAnyValue(true)
                        .allowOnChatsAndSessions(true)
                        .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .key("key")
                        .build()
                )
                .nextPage("next_page")
                .build()

        assertThat(projectTagKeyListPageResponse.data())
            .containsExactly(
                BetaProjectTagKey.builder()
                    .id("id")
                    .allowAnyValue(true)
                    .allowOnChatsAndSessions(true)
                    .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .key("key")
                    .build()
            )
        assertThat(projectTagKeyListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val projectTagKeyListPageResponse =
            ProjectTagKeyListPageResponse.builder()
                .addData(
                    BetaProjectTagKey.builder()
                        .id("id")
                        .allowAnyValue(true)
                        .allowOnChatsAndSessions(true)
                        .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .key("key")
                        .build()
                )
                .nextPage("next_page")
                .build()

        val roundtrippedProjectTagKeyListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectTagKeyListPageResponse),
                jacksonTypeRef<ProjectTagKeyListPageResponse>(),
            )

        assertThat(roundtrippedProjectTagKeyListPageResponse)
            .isEqualTo(projectTagKeyListPageResponse)
    }
}

package com.anthropic.models.beta.organization.apps.projects.tags

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaProjectTagsTest {

    @Test
    fun create() {
        val betaProjectTags =
            BetaProjectTags.builder()
                .claudeProjectId("claude_project_id")
                .tags(
                    BetaProjectTags.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .build()

        assertThat(betaProjectTags.claudeProjectId()).isEqualTo("claude_project_id")
        assertThat(betaProjectTags.tags())
            .isEqualTo(
                BetaProjectTags.Tags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaProjectTags =
            BetaProjectTags.builder()
                .claudeProjectId("claude_project_id")
                .tags(
                    BetaProjectTags.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .build()

        val roundtrippedBetaProjectTags =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaProjectTags),
                jacksonTypeRef<BetaProjectTags>(),
            )

        assertThat(roundtrippedBetaProjectTags).isEqualTo(betaProjectTags)
    }
}

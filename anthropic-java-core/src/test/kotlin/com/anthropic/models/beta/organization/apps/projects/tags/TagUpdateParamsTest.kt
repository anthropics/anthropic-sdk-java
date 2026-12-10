package com.anthropic.models.beta.organization.apps.projects.tags

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TagUpdateParamsTest {

    @Test
    fun create() {
        TagUpdateParams.builder()
            .claudeProjectId("claude_project_id")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .tags(
                TagUpdateParams.Tags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("x"))
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            TagUpdateParams.builder()
                .claudeProjectId("claude_project_id")
                .tags(
                    TagUpdateParams.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("x"))
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("claude_project_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            TagUpdateParams.builder()
                .claudeProjectId("claude_project_id")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .tags(
                    TagUpdateParams.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("x"))
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "ce-project-tags-2026-10-09")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            TagUpdateParams.builder()
                .claudeProjectId("claude_project_id")
                .tags(
                    TagUpdateParams.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("x"))
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            TagUpdateParams.builder()
                .claudeProjectId("claude_project_id")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .tags(
                    TagUpdateParams.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("x"))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.tags())
            .isEqualTo(
                TagUpdateParams.Tags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("x"))
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TagUpdateParams.builder()
                .claudeProjectId("claude_project_id")
                .tags(
                    TagUpdateParams.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("x"))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.tags())
            .isEqualTo(
                TagUpdateParams.Tags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("x"))
                    .build()
            )
    }
}

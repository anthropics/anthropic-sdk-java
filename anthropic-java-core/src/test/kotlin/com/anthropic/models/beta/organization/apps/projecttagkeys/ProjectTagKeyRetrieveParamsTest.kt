package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectTagKeyRetrieveParamsTest {

    @Test
    fun create() {
        ProjectTagKeyRetrieveParams.builder()
            .projectTagKeyId("project_tag_key_id")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ProjectTagKeyRetrieveParams.builder().projectTagKeyId("project_tag_key_id").build()

        assertThat(params._pathParam(0)).isEqualTo("project_tag_key_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            ProjectTagKeyRetrieveParams.builder()
                .projectTagKeyId("project_tag_key_id")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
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
            ProjectTagKeyRetrieveParams.builder().projectTagKeyId("project_tag_key_id").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }
}

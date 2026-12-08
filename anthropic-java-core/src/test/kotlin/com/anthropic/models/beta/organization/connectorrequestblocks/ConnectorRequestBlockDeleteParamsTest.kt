package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConnectorRequestBlockDeleteParamsTest {

    @Test
    fun create() {
        ConnectorRequestBlockDeleteParams.builder()
            .directoryConnectorId("directory_connector_id")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ConnectorRequestBlockDeleteParams.builder()
                .directoryConnectorId("directory_connector_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("directory_connector_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            ConnectorRequestBlockDeleteParams.builder()
                .directoryConnectorId("directory_connector_id")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "ce-connectors-2026-09-16")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            ConnectorRequestBlockDeleteParams.builder()
                .directoryConnectorId("directory_connector_id")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }
}

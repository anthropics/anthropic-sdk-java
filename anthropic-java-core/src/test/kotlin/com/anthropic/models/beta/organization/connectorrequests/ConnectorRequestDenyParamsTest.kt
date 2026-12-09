package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConnectorRequestDenyParamsTest {

    @Test
    fun create() {
        ConnectorRequestDenyParams.builder()
            .directoryConnectorId("directory_connector_id")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .block(true)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ConnectorRequestDenyParams.builder()
                .directoryConnectorId("directory_connector_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("directory_connector_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            ConnectorRequestDenyParams.builder()
                .directoryConnectorId("directory_connector_id")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .block(true)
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
            ConnectorRequestDenyParams.builder()
                .directoryConnectorId("directory_connector_id")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            ConnectorRequestDenyParams.builder()
                .directoryConnectorId("directory_connector_id")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .block(true)
                .build()

        val body = params._body()

        assertThat(body.block()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ConnectorRequestDenyParams.builder()
                .directoryConnectorId("directory_connector_id")
                .build()

        val body = params._body()
    }
}

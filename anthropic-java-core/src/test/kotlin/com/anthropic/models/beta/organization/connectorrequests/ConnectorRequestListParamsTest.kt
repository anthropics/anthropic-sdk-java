package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConnectorRequestListParamsTest {

    @Test
    fun create() {
        ConnectorRequestListParams.builder()
            .addActorId("string")
            .addDirectoryConnectorId("string")
            .limit(1L)
            .organizationId("organization_id")
            .page("page")
            .addStatus(BetaConnectorRequestStatus.APPROVED)
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .build()
    }

    @Test
    fun headers() {
        val params =
            ConnectorRequestListParams.builder()
                .addActorId("string")
                .addDirectoryConnectorId("string")
                .limit(1L)
                .organizationId("organization_id")
                .page("page")
                .addStatus(BetaConnectorRequestStatus.APPROVED)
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
        val params = ConnectorRequestListParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            ConnectorRequestListParams.builder()
                .addActorId("string")
                .addDirectoryConnectorId("string")
                .limit(1L)
                .organizationId("organization_id")
                .page("page")
                .addStatus(BetaConnectorRequestStatus.APPROVED)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("actor_ids[]", "string")
                    .put("directory_connector_ids[]", "string")
                    .put("limit", "1")
                    .put("organization_id", "organization_id")
                    .put("page", "page")
                    .put("status[]", "approved")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ConnectorRequestListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

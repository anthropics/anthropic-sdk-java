package com.anthropic.models.beta.organization.connectorrequests.requesters

import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestStatus
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RequesterListParamsTest {

    @Test
    fun create() {
        RequesterListParams.builder()
            .directoryConnectorId("directory_connector_id")
            .addActorId("string")
            .limit(1L)
            .organizationId("organization_id")
            .page("page")
            .addResolutionId("string")
            .addStatus(BetaConnectorRequestStatus.APPROVED)
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            RequesterListParams.builder().directoryConnectorId("directory_connector_id").build()

        assertThat(params._pathParam(0)).isEqualTo("directory_connector_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            RequesterListParams.builder()
                .directoryConnectorId("directory_connector_id")
                .addActorId("string")
                .limit(1L)
                .organizationId("organization_id")
                .page("page")
                .addResolutionId("string")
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
        val params =
            RequesterListParams.builder().directoryConnectorId("directory_connector_id").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            RequesterListParams.builder()
                .directoryConnectorId("directory_connector_id")
                .addActorId("string")
                .limit(1L)
                .organizationId("organization_id")
                .page("page")
                .addResolutionId("string")
                .addStatus(BetaConnectorRequestStatus.APPROVED)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("actor_ids[]", "string")
                    .put("limit", "1")
                    .put("organization_id", "organization_id")
                    .put("page", "page")
                    .put("resolution_ids[]", "string")
                    .put("status[]", "approved")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            RequesterListParams.builder().directoryConnectorId("directory_connector_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

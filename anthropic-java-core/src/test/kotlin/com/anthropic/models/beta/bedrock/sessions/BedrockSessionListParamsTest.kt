package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.models.beta.AnthropicBeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockSessionListParamsTest {

    @Test
    fun create() {
        BedrockSessionListParams.builder()
            .agentId("agent_id")
            .agentVersion(0)
            .createdAtGt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdByMe(true)
            .includeArchived(true)
            .limit(0)
            .memoryStoreId("memory_store_id")
            .order(BedrockSessionListParams.Order.ASC)
            .page("page")
            .addStatus(BedrockSessionListParams.Status.RESCHEDULING)
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .build()
    }

    @Test
    fun headers() {
        val params =
            BedrockSessionListParams.builder()
                .agentId("agent_id")
                .agentVersion(0)
                .createdAtGt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdByMe(true)
                .includeArchived(true)
                .limit(0)
                .memoryStoreId("memory_store_id")
                .order(BedrockSessionListParams.Order.ASC)
                .page("page")
                .addStatus(BedrockSessionListParams.Status.RESCHEDULING)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "managed-agents-2026-04-01")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = BedrockSessionListParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            BedrockSessionListParams.builder()
                .agentId("agent_id")
                .agentVersion(0)
                .createdAtGt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdByMe(true)
                .includeArchived(true)
                .limit(0)
                .memoryStoreId("memory_store_id")
                .order(BedrockSessionListParams.Order.ASC)
                .page("page")
                .addStatus(BedrockSessionListParams.Status.RESCHEDULING)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("agent_id", "agent_id")
                    .put("agent_version", "0")
                    .put("created_at[gt]", "2019-12-27T18:11:19.117Z")
                    .put("created_at[gte]", "2019-12-27T18:11:19.117Z")
                    .put("created_at[lt]", "2019-12-27T18:11:19.117Z")
                    .put("created_at[lte]", "2019-12-27T18:11:19.117Z")
                    .put("created_by_me", "true")
                    .put("include_archived", "true")
                    .put("limit", "0")
                    .put("memory_store_id", "memory_store_id")
                    .put("order", "asc")
                    .put("page", "page")
                    .put("statuses[]", "rescheduling")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = BedrockSessionListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

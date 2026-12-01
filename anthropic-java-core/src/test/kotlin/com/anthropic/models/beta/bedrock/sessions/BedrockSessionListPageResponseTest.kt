package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockSessionListPageResponseTest {

    @Test
    fun create() {
        val bedrockSessionListPageResponse =
            BedrockSessionListPageResponse.builder()
                .addData(
                    BetaManagedAgentsBedrockSessionListItem.builder()
                        .id("sesn_011CZkZAtmR3yMPDzynEDxu7")
                        .agent(
                            BetaManagedAgentsBedrockSessionListItemAgent.builder()
                                .id("agent_011CZkYpogX7uDKUyvBTophP")
                                .version(1)
                                .build()
                        )
                        .archivedAt(null)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .createdByMe(true)
                        .resourceArn(null)
                        .addResource(
                            BetaManagedAgentsBedrockSessionListItemMemoryStoreResource.builder()
                                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                                .build()
                        )
                        .status(BetaManagedAgentsBedrockSessionListItem.Status.IDLE)
                        .title("Claim 2291")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .usage(
                            BetaManagedAgentsBedrockSessionListItemUsage.builder()
                                .inputTokens(0L)
                                .outputTokens(0L)
                                .build()
                        )
                        .build()
                )
                .nextPage("page_N")
                .prevPage("page_N")
                .build()

        assertThat(bedrockSessionListPageResponse.data())
            .containsExactly(
                BetaManagedAgentsBedrockSessionListItem.builder()
                    .id("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .agent(
                        BetaManagedAgentsBedrockSessionListItemAgent.builder()
                            .id("agent_011CZkYpogX7uDKUyvBTophP")
                            .version(1)
                            .build()
                    )
                    .archivedAt(null)
                    .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .createdByMe(true)
                    .resourceArn(null)
                    .addResource(
                        BetaManagedAgentsBedrockSessionListItemMemoryStoreResource.builder()
                            .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                            .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                            .build()
                    )
                    .status(BetaManagedAgentsBedrockSessionListItem.Status.IDLE)
                    .title("Claim 2291")
                    .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .usage(
                        BetaManagedAgentsBedrockSessionListItemUsage.builder()
                            .inputTokens(0L)
                            .outputTokens(0L)
                            .build()
                    )
                    .build()
            )
        assertThat(bedrockSessionListPageResponse.nextPage()).contains("page_N")
        assertThat(bedrockSessionListPageResponse.prevPage()).contains("page_N")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bedrockSessionListPageResponse =
            BedrockSessionListPageResponse.builder()
                .addData(
                    BetaManagedAgentsBedrockSessionListItem.builder()
                        .id("sesn_011CZkZAtmR3yMPDzynEDxu7")
                        .agent(
                            BetaManagedAgentsBedrockSessionListItemAgent.builder()
                                .id("agent_011CZkYpogX7uDKUyvBTophP")
                                .version(1)
                                .build()
                        )
                        .archivedAt(null)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .createdByMe(true)
                        .resourceArn(null)
                        .addResource(
                            BetaManagedAgentsBedrockSessionListItemMemoryStoreResource.builder()
                                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                                .build()
                        )
                        .status(BetaManagedAgentsBedrockSessionListItem.Status.IDLE)
                        .title("Claim 2291")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .usage(
                            BetaManagedAgentsBedrockSessionListItemUsage.builder()
                                .inputTokens(0L)
                                .outputTokens(0L)
                                .build()
                        )
                        .build()
                )
                .nextPage("page_N")
                .prevPage("page_N")
                .build()

        val roundtrippedBedrockSessionListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bedrockSessionListPageResponse),
                jacksonTypeRef<BedrockSessionListPageResponse>(),
            )

        assertThat(roundtrippedBedrockSessionListPageResponse)
            .isEqualTo(bedrockSessionListPageResponse)
    }
}

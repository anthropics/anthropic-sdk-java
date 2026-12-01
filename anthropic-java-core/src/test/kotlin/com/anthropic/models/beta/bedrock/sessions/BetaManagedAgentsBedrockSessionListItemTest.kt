package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionListItemTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionListItem =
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

        assertThat(betaManagedAgentsBedrockSessionListItem.id())
            .isEqualTo("sesn_011CZkZAtmR3yMPDzynEDxu7")
        assertThat(betaManagedAgentsBedrockSessionListItem.agent())
            .isEqualTo(
                BetaManagedAgentsBedrockSessionListItemAgent.builder()
                    .id("agent_011CZkYpogX7uDKUyvBTophP")
                    .version(1)
                    .build()
            )
        assertThat(betaManagedAgentsBedrockSessionListItem.archivedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionListItem.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSessionListItem.createdByMe()).isEqualTo(true)
        assertThat(betaManagedAgentsBedrockSessionListItem.resourceArn()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionListItem.resources())
            .containsExactly(
                BetaManagedAgentsBedrockSessionListItemResource.ofMemoryStore(
                    BetaManagedAgentsBedrockSessionListItemMemoryStoreResource.builder()
                        .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                        .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockSessionListItem.status())
            .isEqualTo(BetaManagedAgentsBedrockSessionListItem.Status.IDLE)
        assertThat(betaManagedAgentsBedrockSessionListItem.title()).contains("Claim 2291")
        assertThat(betaManagedAgentsBedrockSessionListItem.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSessionListItem.usage())
            .contains(
                BetaManagedAgentsBedrockSessionListItemUsage.builder()
                    .inputTokens(0L)
                    .outputTokens(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionListItem =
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

        val roundtrippedBetaManagedAgentsBedrockSessionListItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionListItem),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionListItem>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionListItem)
            .isEqualTo(betaManagedAgentsBedrockSessionListItem)
    }
}

package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.memorystores.memoryversions.BetaManagedAgentsMemoryVersionOperation
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMemoryVersionTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMemoryVersion =
            BetaManagedAgentsBedrockMemoryVersion.builder()
                .id("memver_011CZkZBJq5dWxk9fVLNcPht")
                .content(null)
                .contentSha256("ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024")
                .contentSizeBytes(28)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdBy(
                    BetaManagedAgentsBedrockSessionActor.builder()
                        .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                        .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                        .toolUseId("sevt_011CZkZHLu7fYzm1hXNPeRjv")
                        .build()
                )
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .operation(BetaManagedAgentsMemoryVersionOperation.CREATED)
                .path("/preferences/formatting.md")
                .redactedAt(null)
                .redactedBy(null)
                .build()

        assertThat(betaManagedAgentsBedrockMemoryVersion.id())
            .isEqualTo("memver_011CZkZBJq5dWxk9fVLNcPht")
        assertThat(betaManagedAgentsBedrockMemoryVersion.content()).isEmpty
        assertThat(betaManagedAgentsBedrockMemoryVersion.contentSha256())
            .contains("ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024")
        assertThat(betaManagedAgentsBedrockMemoryVersion.contentSizeBytes()).contains(28)
        assertThat(betaManagedAgentsBedrockMemoryVersion.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockMemoryVersion.createdBy())
            .isEqualTo(
                BetaManagedAgentsBedrockMemoryActor.ofSession(
                    BetaManagedAgentsBedrockSessionActor.builder()
                        .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                        .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                        .toolUseId("sevt_011CZkZHLu7fYzm1hXNPeRjv")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockMemoryVersion.memoryId())
            .isEqualTo("mem_011CZkZ9X2dpNyB6YbtxvB6e")
        assertThat(betaManagedAgentsBedrockMemoryVersion.memoryStoreId())
            .isEqualTo("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
        assertThat(betaManagedAgentsBedrockMemoryVersion.operation())
            .isEqualTo(BetaManagedAgentsMemoryVersionOperation.CREATED)
        assertThat(betaManagedAgentsBedrockMemoryVersion.path())
            .contains("/preferences/formatting.md")
        assertThat(betaManagedAgentsBedrockMemoryVersion.redactedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockMemoryVersion.redactedBy()).isEmpty
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMemoryVersion =
            BetaManagedAgentsBedrockMemoryVersion.builder()
                .id("memver_011CZkZBJq5dWxk9fVLNcPht")
                .content(null)
                .contentSha256("ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024")
                .contentSizeBytes(28)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdBy(
                    BetaManagedAgentsBedrockSessionActor.builder()
                        .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                        .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                        .toolUseId("sevt_011CZkZHLu7fYzm1hXNPeRjv")
                        .build()
                )
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .operation(BetaManagedAgentsMemoryVersionOperation.CREATED)
                .path("/preferences/formatting.md")
                .redactedAt(null)
                .redactedBy(null)
                .build()

        val roundtrippedBetaManagedAgentsBedrockMemoryVersion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMemoryVersion),
                jacksonTypeRef<BetaManagedAgentsBedrockMemoryVersion>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMemoryVersion)
            .isEqualTo(betaManagedAgentsBedrockMemoryVersion)
    }
}

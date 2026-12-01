package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.memorystores.memoryversions.BetaManagedAgentsMemoryVersionOperation
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockMemoryVersionListPageResponseTest {

    @Test
    fun create() {
        val bedrockMemoryVersionListPageResponse =
            BedrockMemoryVersionListPageResponse.builder()
                .addData(
                    BetaManagedAgentsBedrockMemoryVersion.builder()
                        .id("memver_011CZkZBJq5dWxk9fVLNcPht")
                        .content(null)
                        .contentSha256(
                            "ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024"
                        )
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
                )
                .nextPage("page_N")
                .build()

        assertThat(bedrockMemoryVersionListPageResponse.data())
            .containsExactly(
                BetaManagedAgentsBedrockMemoryVersion.builder()
                    .id("memver_011CZkZBJq5dWxk9fVLNcPht")
                    .content(null)
                    .contentSha256(
                        "ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024"
                    )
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
            )
        assertThat(bedrockMemoryVersionListPageResponse.nextPage()).contains("page_N")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bedrockMemoryVersionListPageResponse =
            BedrockMemoryVersionListPageResponse.builder()
                .addData(
                    BetaManagedAgentsBedrockMemoryVersion.builder()
                        .id("memver_011CZkZBJq5dWxk9fVLNcPht")
                        .content(null)
                        .contentSha256(
                            "ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024"
                        )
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
                )
                .nextPage("page_N")
                .build()

        val roundtrippedBedrockMemoryVersionListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bedrockMemoryVersionListPageResponse),
                jacksonTypeRef<BedrockMemoryVersionListPageResponse>(),
            )

        assertThat(roundtrippedBedrockMemoryVersionListPageResponse)
            .isEqualTo(bedrockMemoryVersionListPageResponse)
    }
}

package com.anthropic.models.beta.bedrock.memorystores.memories

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemory
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryListItem
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockMemoryListPageResponseTest {

    @Test
    fun create() {
        val bedrockMemoryListPageResponse =
            BedrockMemoryListPageResponse.builder()
                .addData(
                    BetaManagedAgentsMemory.builder()
                        .id("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                        .contentSha256(
                            "ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024"
                        )
                        .contentSizeBytes(28)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                        .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                        .path("/preferences/formatting.md")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .content(null)
                        .build()
                )
                .nextPage("page_MjAyNS0wNS0xNFQwMDowMDowMFo=")
                .build()

        assertThat(bedrockMemoryListPageResponse.data().getOrNull())
            .containsExactly(
                BetaManagedAgentsMemoryListItem.ofMemory(
                    BetaManagedAgentsMemory.builder()
                        .id("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                        .contentSha256(
                            "ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024"
                        )
                        .contentSizeBytes(28)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                        .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                        .path("/preferences/formatting.md")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .content(null)
                        .build()
                )
            )
        assertThat(bedrockMemoryListPageResponse.nextPage())
            .contains("page_MjAyNS0wNS0xNFQwMDowMDowMFo=")
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseBedrockMemoryListPageResponse = BedrockMemoryListPageResponse.builder().build()

        val bedrockMemoryListPageResponse =
            baseBedrockMemoryListPageResponse
                .toBuilder()
                .addData(
                    BetaManagedAgentsMemoryListItem.ofMemory(
                        BetaManagedAgentsMemory.builder()
                            .id("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                            .contentSha256(
                                "ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024"
                            )
                            .contentSizeBytes(28)
                            .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                            .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                            .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                            .path("/preferences/formatting.md")
                            .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                            .content(null)
                            .build()
                    )
                )
                .build()

        assertThat(bedrockMemoryListPageResponse.data().getOrNull())
            .containsExactly(
                BetaManagedAgentsMemoryListItem.ofMemory(
                    BetaManagedAgentsMemory.builder()
                        .id("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                        .contentSha256(
                            "ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024"
                        )
                        .contentSizeBytes(28)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                        .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                        .path("/preferences/formatting.md")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .content(null)
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bedrockMemoryListPageResponse =
            BedrockMemoryListPageResponse.builder()
                .addData(
                    BetaManagedAgentsMemory.builder()
                        .id("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                        .contentSha256(
                            "ba7936d94c84d948a2232088f78228f175df6a8353b2d5bc9228eee5794a0024"
                        )
                        .contentSizeBytes(28)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                        .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                        .path("/preferences/formatting.md")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .content(null)
                        .build()
                )
                .nextPage("page_MjAyNS0wNS0xNFQwMDowMDowMFo=")
                .build()

        val roundtrippedBedrockMemoryListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bedrockMemoryListPageResponse),
                jacksonTypeRef<BedrockMemoryListPageResponse>(),
            )

        assertThat(roundtrippedBedrockMemoryListPageResponse)
            .isEqualTo(bedrockMemoryListPageResponse)
    }
}

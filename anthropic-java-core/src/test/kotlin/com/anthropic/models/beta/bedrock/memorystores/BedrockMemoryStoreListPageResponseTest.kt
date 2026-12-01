package com.anthropic.models.beta.bedrock.memorystores

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockMemoryStoreListPageResponseTest {

    @Test
    fun create() {
        val bedrockMemoryStoreListPageResponse =
            BedrockMemoryStoreListPageResponse.builder()
                .addData(
                    BetaManagedAgentsBedrockMemoryStoreListItem.builder()
                        .id("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                        .archivedAt(null)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .createdByMe(true)
                        .name("User Preferences")
                        .resourceArn(null)
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .nextPage("page_N")
                .build()

        assertThat(bedrockMemoryStoreListPageResponse.data())
            .containsExactly(
                BetaManagedAgentsBedrockMemoryStoreListItem.builder()
                    .id("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .archivedAt(null)
                    .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .createdByMe(true)
                    .name("User Preferences")
                    .resourceArn(null)
                    .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )
        assertThat(bedrockMemoryStoreListPageResponse.nextPage()).contains("page_N")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bedrockMemoryStoreListPageResponse =
            BedrockMemoryStoreListPageResponse.builder()
                .addData(
                    BetaManagedAgentsBedrockMemoryStoreListItem.builder()
                        .id("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                        .archivedAt(null)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .createdByMe(true)
                        .name("User Preferences")
                        .resourceArn(null)
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .nextPage("page_N")
                .build()

        val roundtrippedBedrockMemoryStoreListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bedrockMemoryStoreListPageResponse),
                jacksonTypeRef<BedrockMemoryStoreListPageResponse>(),
            )

        assertThat(roundtrippedBedrockMemoryStoreListPageResponse)
            .isEqualTo(bedrockMemoryStoreListPageResponse)
    }
}

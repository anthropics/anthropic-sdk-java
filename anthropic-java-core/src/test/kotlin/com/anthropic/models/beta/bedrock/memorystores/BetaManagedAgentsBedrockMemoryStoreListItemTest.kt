package com.anthropic.models.beta.bedrock.memorystores

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMemoryStoreListItemTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMemoryStoreListItem =
            BetaManagedAgentsBedrockMemoryStoreListItem.builder()
                .id("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .archivedAt(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdByMe(true)
                .name("User Preferences")
                .resourceArn(null)
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        assertThat(betaManagedAgentsBedrockMemoryStoreListItem.id())
            .isEqualTo("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
        assertThat(betaManagedAgentsBedrockMemoryStoreListItem.archivedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockMemoryStoreListItem.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockMemoryStoreListItem.createdByMe()).isEqualTo(true)
        assertThat(betaManagedAgentsBedrockMemoryStoreListItem.name()).isEqualTo("User Preferences")
        assertThat(betaManagedAgentsBedrockMemoryStoreListItem.resourceArn()).isEmpty
        assertThat(betaManagedAgentsBedrockMemoryStoreListItem.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMemoryStoreListItem =
            BetaManagedAgentsBedrockMemoryStoreListItem.builder()
                .id("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .archivedAt(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdByMe(true)
                .name("User Preferences")
                .resourceArn(null)
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val roundtrippedBetaManagedAgentsBedrockMemoryStoreListItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMemoryStoreListItem),
                jacksonTypeRef<BetaManagedAgentsBedrockMemoryStoreListItem>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMemoryStoreListItem)
            .isEqualTo(betaManagedAgentsBedrockMemoryStoreListItem)
    }
}

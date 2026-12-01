package com.anthropic.models.beta.bedrock.memorystores

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMemoryStoreTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMemoryStore =
            BetaManagedAgentsBedrockMemoryStore.builder()
                .id("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .archivedAt(null)
                .backend(BetaManagedAgentsManagedMemoryStoreBackend.builder().build())
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .description("Per-user preferences and project context.")
                .metadata(BetaManagedAgentsBedrockMemoryStore.Metadata.builder().build())
                .name("User Preferences")
                .resourceArn(null)
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        assertThat(betaManagedAgentsBedrockMemoryStore.id())
            .isEqualTo("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
        assertThat(betaManagedAgentsBedrockMemoryStore.archivedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockMemoryStore.backend())
            .isEqualTo(
                BetaManagedAgentsMemoryStoreBackend.ofManaged(
                    BetaManagedAgentsManagedMemoryStoreBackend.builder().build()
                )
            )
        assertThat(betaManagedAgentsBedrockMemoryStore.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockMemoryStore.createdBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockMemoryStore.description())
            .isEqualTo("Per-user preferences and project context.")
        assertThat(betaManagedAgentsBedrockMemoryStore.metadata())
            .isEqualTo(BetaManagedAgentsBedrockMemoryStore.Metadata.builder().build())
        assertThat(betaManagedAgentsBedrockMemoryStore.name()).isEqualTo("User Preferences")
        assertThat(betaManagedAgentsBedrockMemoryStore.resourceArn()).isEmpty
        assertThat(betaManagedAgentsBedrockMemoryStore.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMemoryStore =
            BetaManagedAgentsBedrockMemoryStore.builder()
                .id("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .archivedAt(null)
                .backend(BetaManagedAgentsManagedMemoryStoreBackend.builder().build())
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .description("Per-user preferences and project context.")
                .metadata(BetaManagedAgentsBedrockMemoryStore.Metadata.builder().build())
                .name("User Preferences")
                .resourceArn(null)
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val roundtrippedBetaManagedAgentsBedrockMemoryStore =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMemoryStore),
                jacksonTypeRef<BetaManagedAgentsBedrockMemoryStore>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMemoryStore)
            .isEqualTo(betaManagedAgentsBedrockMemoryStore)
    }
}

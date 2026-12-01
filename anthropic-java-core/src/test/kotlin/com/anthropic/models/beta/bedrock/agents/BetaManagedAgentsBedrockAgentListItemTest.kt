package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockAgentListItemTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockAgentListItem =
            BetaManagedAgentsBedrockAgentListItem.builder()
                .id("agent_011CZkYpogX7uDKUyvBTophP")
                .archivedAt(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .model(
                    BetaManagedAgentsBedrockAgentListItemModel.of(
                        BetaManagedAgentsModel.CLAUDE_FABLE_5_2
                    )
                )
                .name("My First Agent")
                .resourceArn(null)
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .version(1)
                .build()

        assertThat(betaManagedAgentsBedrockAgentListItem.id())
            .isEqualTo("agent_011CZkYpogX7uDKUyvBTophP")
        assertThat(betaManagedAgentsBedrockAgentListItem.archivedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockAgentListItem.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockAgentListItem.model())
            .isEqualTo(
                BetaManagedAgentsBedrockAgentListItemModel.of(
                    BetaManagedAgentsModel.CLAUDE_FABLE_5_2
                )
            )
        assertThat(betaManagedAgentsBedrockAgentListItem.name()).isEqualTo("My First Agent")
        assertThat(betaManagedAgentsBedrockAgentListItem.resourceArn()).isEmpty
        assertThat(betaManagedAgentsBedrockAgentListItem.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockAgentListItem.version()).isEqualTo(1)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentListItem =
            BetaManagedAgentsBedrockAgentListItem.builder()
                .id("agent_011CZkYpogX7uDKUyvBTophP")
                .archivedAt(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .model(
                    BetaManagedAgentsBedrockAgentListItemModel.of(
                        BetaManagedAgentsModel.CLAUDE_FABLE_5_2
                    )
                )
                .name("My First Agent")
                .resourceArn(null)
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .version(1)
                .build()

        val roundtrippedBetaManagedAgentsBedrockAgentListItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentListItem),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentListItem>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentListItem)
            .isEqualTo(betaManagedAgentsBedrockAgentListItem)
    }
}

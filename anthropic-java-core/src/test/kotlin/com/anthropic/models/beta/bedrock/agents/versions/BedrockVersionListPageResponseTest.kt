package com.anthropic.models.beta.bedrock.agents.versions

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentListItem
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentListItemModel
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockVersionListPageResponseTest {

    @Test
    fun create() {
        val bedrockVersionListPageResponse =
            BedrockVersionListPageResponse.builder()
                .addData(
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
                )
                .nextPage("page_N")
                .build()

        assertThat(bedrockVersionListPageResponse.data())
            .containsExactly(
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
            )
        assertThat(bedrockVersionListPageResponse.nextPage()).contains("page_N")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bedrockVersionListPageResponse =
            BedrockVersionListPageResponse.builder()
                .addData(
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
                )
                .nextPage("page_N")
                .build()

        val roundtrippedBedrockVersionListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bedrockVersionListPageResponse),
                jacksonTypeRef<BedrockVersionListPageResponse>(),
            )

        assertThat(roundtrippedBedrockVersionListPageResponse)
            .isEqualTo(bedrockVersionListPageResponse)
    }
}

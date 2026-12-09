package com.anthropic.models.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ModelListPageResponseTest {

    @Test
    fun create() {
        val modelListPageResponse =
            ModelListPageResponse.builder()
                .addData(
                    ModelInfo.builder()
                        .id("claude-opus-5-5")
                        .capabilities(
                            ModelCapabilities.builder()
                                .asyncTools(CapabilitySupport.of(true))
                                .batch(CapabilitySupport.of(true))
                                .citations(CapabilitySupport.of(true))
                                .codeExecution(CapabilitySupport.of(true))
                                .contextManagement(
                                    ContextManagementCapability.builder()
                                        .clearThinking20251015(CapabilitySupport.of(true))
                                        .clearToolUses20250919(CapabilitySupport.of(true))
                                        .compact20260112(CapabilitySupport.of(true))
                                        .supported(true)
                                        .build()
                                )
                                .effort(
                                    EffortCapability.builder()
                                        .high(CapabilitySupport.of(true))
                                        .low(CapabilitySupport.of(true))
                                        .max(CapabilitySupport.of(true))
                                        .medium(CapabilitySupport.of(true))
                                        .supported(true)
                                        .xhigh(CapabilitySupport.of(true))
                                        .build()
                                )
                                .imageInput(CapabilitySupport.of(true))
                                .pdfInput(CapabilitySupport.of(true))
                                .serverTools(
                                    ServerToolsCapability.builder()
                                        .codeExecution(CapabilitySupport.of(true))
                                        .supported(true)
                                        .webSearch(CapabilitySupport.of(true))
                                        .build()
                                )
                                .structuredOutputs(CapabilitySupport.of(true))
                                .thinking(
                                    ThinkingCapability.builder()
                                        .supported(true)
                                        .types(
                                            ThinkingTypes.builder()
                                                .adaptive(CapabilitySupport.of(true))
                                                .betweenTools(CapabilitySupport.of(true))
                                                .disabled(CapabilitySupport.of(true))
                                                .enabled(CapabilitySupport.of(true))
                                                .build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2026-09-21T00:00:00Z"))
                        .deprecatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("Claude Opus 5.5")
                        .lifecycle(ModelInfo.Lifecycle.ACTIVE)
                        .line(ModelLine.OPUS)
                        .maxInputTokens(0L)
                        .maxTokens(0L)
                        .retiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .firstId("first_id")
                .hasMore(true)
                .lastId("last_id")
                .build()

        assertThat(modelListPageResponse.data())
            .containsExactly(
                ModelInfo.builder()
                    .id("claude-opus-5-5")
                    .capabilities(
                        ModelCapabilities.builder()
                            .asyncTools(CapabilitySupport.of(true))
                            .batch(CapabilitySupport.of(true))
                            .citations(CapabilitySupport.of(true))
                            .codeExecution(CapabilitySupport.of(true))
                            .contextManagement(
                                ContextManagementCapability.builder()
                                    .clearThinking20251015(CapabilitySupport.of(true))
                                    .clearToolUses20250919(CapabilitySupport.of(true))
                                    .compact20260112(CapabilitySupport.of(true))
                                    .supported(true)
                                    .build()
                            )
                            .effort(
                                EffortCapability.builder()
                                    .high(CapabilitySupport.of(true))
                                    .low(CapabilitySupport.of(true))
                                    .max(CapabilitySupport.of(true))
                                    .medium(CapabilitySupport.of(true))
                                    .supported(true)
                                    .xhigh(CapabilitySupport.of(true))
                                    .build()
                            )
                            .imageInput(CapabilitySupport.of(true))
                            .pdfInput(CapabilitySupport.of(true))
                            .serverTools(
                                ServerToolsCapability.builder()
                                    .codeExecution(CapabilitySupport.of(true))
                                    .supported(true)
                                    .webSearch(CapabilitySupport.of(true))
                                    .build()
                            )
                            .structuredOutputs(CapabilitySupport.of(true))
                            .thinking(
                                ThinkingCapability.builder()
                                    .supported(true)
                                    .types(
                                        ThinkingTypes.builder()
                                            .adaptive(CapabilitySupport.of(true))
                                            .betweenTools(CapabilitySupport.of(true))
                                            .disabled(CapabilitySupport.of(true))
                                            .enabled(CapabilitySupport.of(true))
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .createdAt(OffsetDateTime.parse("2026-09-21T00:00:00Z"))
                    .deprecatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .displayName("Claude Opus 5.5")
                    .lifecycle(ModelInfo.Lifecycle.ACTIVE)
                    .line(ModelLine.OPUS)
                    .maxInputTokens(0L)
                    .maxTokens(0L)
                    .retiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(modelListPageResponse.firstId()).contains("first_id")
        assertThat(modelListPageResponse.hasMore()).isEqualTo(true)
        assertThat(modelListPageResponse.lastId()).contains("last_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val modelListPageResponse =
            ModelListPageResponse.builder()
                .addData(
                    ModelInfo.builder()
                        .id("claude-opus-5-5")
                        .capabilities(
                            ModelCapabilities.builder()
                                .asyncTools(CapabilitySupport.of(true))
                                .batch(CapabilitySupport.of(true))
                                .citations(CapabilitySupport.of(true))
                                .codeExecution(CapabilitySupport.of(true))
                                .contextManagement(
                                    ContextManagementCapability.builder()
                                        .clearThinking20251015(CapabilitySupport.of(true))
                                        .clearToolUses20250919(CapabilitySupport.of(true))
                                        .compact20260112(CapabilitySupport.of(true))
                                        .supported(true)
                                        .build()
                                )
                                .effort(
                                    EffortCapability.builder()
                                        .high(CapabilitySupport.of(true))
                                        .low(CapabilitySupport.of(true))
                                        .max(CapabilitySupport.of(true))
                                        .medium(CapabilitySupport.of(true))
                                        .supported(true)
                                        .xhigh(CapabilitySupport.of(true))
                                        .build()
                                )
                                .imageInput(CapabilitySupport.of(true))
                                .pdfInput(CapabilitySupport.of(true))
                                .serverTools(
                                    ServerToolsCapability.builder()
                                        .codeExecution(CapabilitySupport.of(true))
                                        .supported(true)
                                        .webSearch(CapabilitySupport.of(true))
                                        .build()
                                )
                                .structuredOutputs(CapabilitySupport.of(true))
                                .thinking(
                                    ThinkingCapability.builder()
                                        .supported(true)
                                        .types(
                                            ThinkingTypes.builder()
                                                .adaptive(CapabilitySupport.of(true))
                                                .betweenTools(CapabilitySupport.of(true))
                                                .disabled(CapabilitySupport.of(true))
                                                .enabled(CapabilitySupport.of(true))
                                                .build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2026-09-21T00:00:00Z"))
                        .deprecatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("Claude Opus 5.5")
                        .lifecycle(ModelInfo.Lifecycle.ACTIVE)
                        .line(ModelLine.OPUS)
                        .maxInputTokens(0L)
                        .maxTokens(0L)
                        .retiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .firstId("first_id")
                .hasMore(true)
                .lastId("last_id")
                .build()

        val roundtrippedModelListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(modelListPageResponse),
                jacksonTypeRef<ModelListPageResponse>(),
            )

        assertThat(roundtrippedModelListPageResponse).isEqualTo(modelListPageResponse)
    }
}

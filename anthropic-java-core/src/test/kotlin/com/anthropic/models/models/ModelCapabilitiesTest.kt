package com.anthropic.models.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ModelCapabilitiesTest {

    @Test
    fun create() {
        val modelCapabilities =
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

        assertThat(modelCapabilities.asyncTools()).isEqualTo(CapabilitySupport.of(true))
        assertThat(modelCapabilities.batch()).isEqualTo(CapabilitySupport.of(true))
        assertThat(modelCapabilities.citations()).isEqualTo(CapabilitySupport.of(true))
        assertThat(modelCapabilities.codeExecution()).isEqualTo(CapabilitySupport.of(true))
        assertThat(modelCapabilities.contextManagement())
            .isEqualTo(
                ContextManagementCapability.builder()
                    .clearThinking20251015(CapabilitySupport.of(true))
                    .clearToolUses20250919(CapabilitySupport.of(true))
                    .compact20260112(CapabilitySupport.of(true))
                    .supported(true)
                    .build()
            )
        assertThat(modelCapabilities.effort())
            .isEqualTo(
                EffortCapability.builder()
                    .high(CapabilitySupport.of(true))
                    .low(CapabilitySupport.of(true))
                    .max(CapabilitySupport.of(true))
                    .medium(CapabilitySupport.of(true))
                    .supported(true)
                    .xhigh(CapabilitySupport.of(true))
                    .build()
            )
        assertThat(modelCapabilities.imageInput()).isEqualTo(CapabilitySupport.of(true))
        assertThat(modelCapabilities.pdfInput()).isEqualTo(CapabilitySupport.of(true))
        assertThat(modelCapabilities.serverTools())
            .isEqualTo(
                ServerToolsCapability.builder()
                    .codeExecution(CapabilitySupport.of(true))
                    .supported(true)
                    .webSearch(CapabilitySupport.of(true))
                    .build()
            )
        assertThat(modelCapabilities.structuredOutputs()).isEqualTo(CapabilitySupport.of(true))
        assertThat(modelCapabilities.thinking())
            .isEqualTo(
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
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val modelCapabilities =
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

        val roundtrippedModelCapabilities =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(modelCapabilities),
                jacksonTypeRef<ModelCapabilities>(),
            )

        assertThat(roundtrippedModelCapabilities).isEqualTo(modelCapabilities)
    }
}

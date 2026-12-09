package com.anthropic.models.beta.messages

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.messages.Model
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaResponseToolUnionTest {

    @Test
    fun ofBetaResponseTool() {
        val betaResponseTool =
            BetaResponseTool.builder()
                .inputSchema(
                    BetaResponseToolInputSchema.builder()
                        .properties(
                            BetaResponseToolInputSchema.Properties.builder()
                                .putAdditionalProperty(
                                    "location",
                                    JsonValue.from(
                                        mapOf(
                                            "description" to
                                                "The city and state, e.g. San Francisco, CA",
                                            "type" to "string",
                                        )
                                    ),
                                )
                                .putAdditionalProperty(
                                    "unit",
                                    JsonValue.from(
                                        mapOf(
                                            "description" to
                                                "Unit for the output - one of (celsius, fahrenheit)",
                                            "type" to "string",
                                        )
                                    ),
                                )
                                .build()
                        )
                        .addRequired("location")
                        .build()
                )
                .name("name")
                .addAllowedCaller(BetaResponseTool.AllowedCaller.DIRECT)
                .deferLoading(true)
                .description("Get the current weather in a given location")
                .eagerInputStreaming(true)
                .addInputExample(
                    BetaResponseTool.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .type(BetaResponseTool.Type.CUSTOM)
                .build()

        val betaResponseToolUnion = BetaResponseToolUnion.ofBetaResponseTool(betaResponseTool)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("betaResponseTool" to Optional.of(betaResponseTool)))
    }

    @Test
    fun ofBetaResponseToolRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofBetaResponseTool(
                BetaResponseTool.builder()
                    .inputSchema(
                        BetaResponseToolInputSchema.builder()
                            .properties(
                                BetaResponseToolInputSchema.Properties.builder()
                                    .putAdditionalProperty(
                                        "location",
                                        JsonValue.from(
                                            mapOf(
                                                "description" to
                                                    "The city and state, e.g. San Francisco, CA",
                                                "type" to "string",
                                            )
                                        ),
                                    )
                                    .putAdditionalProperty(
                                        "unit",
                                        JsonValue.from(
                                            mapOf(
                                                "description" to
                                                    "Unit for the output - one of (celsius, fahrenheit)",
                                                "type" to "string",
                                            )
                                        ),
                                    )
                                    .build()
                            )
                            .addRequired("location")
                            .build()
                    )
                    .name("name")
                    .addAllowedCaller(BetaResponseTool.AllowedCaller.DIRECT)
                    .deferLoading(true)
                    .description("Get the current weather in a given location")
                    .eagerInputStreaming(true)
                    .addInputExample(
                        BetaResponseTool.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .type(BetaResponseTool.Type.CUSTOM)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolBash20241022() {
        val toolBash20241022 =
            BetaToolBash20241022.builder()
                .addAllowedCaller(BetaToolBash20241022.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .addInputExample(
                    BetaToolBash20241022.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion = BetaResponseToolUnion.ofToolBash20241022(toolBash20241022)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolBash20241022" to Optional.of(toolBash20241022)))

        assertThat(betaResponseToolUnion.name()).contains("bash")
    }

    @Test
    fun ofToolBash20241022Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolBash20241022(
                BetaToolBash20241022.builder()
                    .addAllowedCaller(BetaToolBash20241022.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .addInputExample(
                        BetaToolBash20241022.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolBash20250124() {
        val toolBash20250124 =
            BetaToolBash20250124.builder()
                .addAllowedCaller(BetaToolBash20250124.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .addInputExample(
                    BetaToolBash20250124.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion = BetaResponseToolUnion.ofToolBash20250124(toolBash20250124)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolBash20250124" to Optional.of(toolBash20250124)))

        assertThat(betaResponseToolUnion.name()).contains("bash")
    }

    @Test
    fun ofToolBash20250124Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolBash20250124(
                BetaToolBash20250124.builder()
                    .addAllowedCaller(BetaToolBash20250124.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .addInputExample(
                        BetaToolBash20250124.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofCodeExecutionTool20250522() {
        val codeExecutionTool20250522 =
            BetaCodeExecutionTool20250522.builder()
                .addAllowedCaller(BetaCodeExecutionTool20250522.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofCodeExecutionTool20250522(codeExecutionTool20250522)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("codeExecutionTool20250522" to Optional.of(codeExecutionTool20250522)))

        assertThat(betaResponseToolUnion.name()).contains("code_execution")
    }

    @Test
    fun ofCodeExecutionTool20250522Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofCodeExecutionTool20250522(
                BetaCodeExecutionTool20250522.builder()
                    .addAllowedCaller(BetaCodeExecutionTool20250522.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofCodeExecutionTool20250825() {
        val codeExecutionTool20250825 =
            BetaCodeExecutionTool20250825.builder()
                .addAllowedCaller(BetaCodeExecutionTool20250825.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofCodeExecutionTool20250825(codeExecutionTool20250825)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("codeExecutionTool20250825" to Optional.of(codeExecutionTool20250825)))

        assertThat(betaResponseToolUnion.name()).contains("code_execution")
    }

    @Test
    fun ofCodeExecutionTool20250825Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofCodeExecutionTool20250825(
                BetaCodeExecutionTool20250825.builder()
                    .addAllowedCaller(BetaCodeExecutionTool20250825.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofCodeExecutionTool20260120() {
        val codeExecutionTool20260120 =
            BetaCodeExecutionTool20260120.builder()
                .addAllowedCaller(BetaCodeExecutionTool20260120.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofCodeExecutionTool20260120(codeExecutionTool20260120)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("codeExecutionTool20260120" to Optional.of(codeExecutionTool20260120)))

        assertThat(betaResponseToolUnion.name()).contains("code_execution")
    }

    @Test
    fun ofCodeExecutionTool20260120Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofCodeExecutionTool20260120(
                BetaCodeExecutionTool20260120.builder()
                    .addAllowedCaller(BetaCodeExecutionTool20260120.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofCodeExecutionTool20260521() {
        val codeExecutionTool20260521 =
            BetaCodeExecutionTool20260521.builder()
                .addAllowedCaller(BetaCodeExecutionTool20260521.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofCodeExecutionTool20260521(codeExecutionTool20260521)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("codeExecutionTool20260521" to Optional.of(codeExecutionTool20260521)))

        assertThat(betaResponseToolUnion.name()).contains("code_execution")
    }

    @Test
    fun ofCodeExecutionTool20260521Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofCodeExecutionTool20260521(
                BetaCodeExecutionTool20260521.builder()
                    .addAllowedCaller(BetaCodeExecutionTool20260521.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofBrowserToolset20260801() {
        val browserToolset20260801 =
            BetaBrowserToolset20260801.builder()
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .configs(
                    BetaBrowserToolsetConfigs.builder()
                        .closeTab(
                            BetaBrowserCloseTabConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .doubleClick(
                            BetaBrowserDoubleClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .fileUpload(
                            BetaBrowserFileUploadConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .find(
                            BetaBrowserFindConfig.builder().deferLoading(true).enabled(true).build()
                        )
                        .formInput(
                            BetaBrowserFormInputConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .getPageText(
                            BetaBrowserGetPageTextConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .holdKey(
                            BetaBrowserHoldKeyConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .hover(
                            BetaBrowserHoverConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .javascriptExec(
                            BetaBrowserJavascriptExecConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .key(
                            BetaBrowserKeyConfig.builder().deferLoading(true).enabled(true).build()
                        )
                        .leftClick(
                            BetaBrowserLeftClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .leftClickDrag(
                            BetaBrowserLeftClickDragConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .leftMouseDown(
                            BetaBrowserLeftMouseDownConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .leftMouseUp(
                            BetaBrowserLeftMouseUpConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .listTabs(
                            BetaBrowserListTabsConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .middleClick(
                            BetaBrowserMiddleClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .mouseMove(
                            BetaBrowserMouseMoveConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .navigate(
                            BetaBrowserNavigateConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .newTab(
                            BetaBrowserNewTabConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .readConsole(
                            BetaBrowserReadConsoleConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .readNetwork(
                            BetaBrowserReadNetworkConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .readPage(
                            BetaBrowserReadPageConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .rightClick(
                            BetaBrowserRightClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .screenshot(
                            BetaBrowserScreenshotConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .scroll(
                            BetaBrowserScrollConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .scrollTo(
                            BetaBrowserScrollToConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .switchTab(
                            BetaBrowserSwitchTabConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .tripleClick(
                            BetaBrowserTripleClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .type(
                            BetaBrowserTypeConfig.builder().deferLoading(true).enabled(true).build()
                        )
                        .wait(
                            BetaBrowserWaitConfig.builder().deferLoading(true).enabled(true).build()
                        )
                        .zoom(
                            BetaBrowserZoomConfig.builder().deferLoading(true).enabled(true).build()
                        )
                        .build()
                )
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofBrowserToolset20260801(browserToolset20260801)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("browserToolset20260801" to Optional.of(browserToolset20260801)))
    }

    @Test
    fun ofBrowserToolset20260801Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofBrowserToolset20260801(
                BetaBrowserToolset20260801.builder()
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .configs(
                        BetaBrowserToolsetConfigs.builder()
                            .closeTab(
                                BetaBrowserCloseTabConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .doubleClick(
                                BetaBrowserDoubleClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .fileUpload(
                                BetaBrowserFileUploadConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .find(
                                BetaBrowserFindConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .formInput(
                                BetaBrowserFormInputConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .getPageText(
                                BetaBrowserGetPageTextConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .holdKey(
                                BetaBrowserHoldKeyConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .hover(
                                BetaBrowserHoverConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .javascriptExec(
                                BetaBrowserJavascriptExecConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .key(
                                BetaBrowserKeyConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .leftClick(
                                BetaBrowserLeftClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .leftClickDrag(
                                BetaBrowserLeftClickDragConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .leftMouseDown(
                                BetaBrowserLeftMouseDownConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .leftMouseUp(
                                BetaBrowserLeftMouseUpConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .listTabs(
                                BetaBrowserListTabsConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .middleClick(
                                BetaBrowserMiddleClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .mouseMove(
                                BetaBrowserMouseMoveConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .navigate(
                                BetaBrowserNavigateConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .newTab(
                                BetaBrowserNewTabConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .readConsole(
                                BetaBrowserReadConsoleConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .readNetwork(
                                BetaBrowserReadNetworkConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .readPage(
                                BetaBrowserReadPageConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .rightClick(
                                BetaBrowserRightClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .screenshot(
                                BetaBrowserScreenshotConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .scroll(
                                BetaBrowserScrollConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .scrollTo(
                                BetaBrowserScrollToConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .switchTab(
                                BetaBrowserSwitchTabConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .tripleClick(
                                BetaBrowserTripleClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .type(
                                BetaBrowserTypeConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .wait(
                                BetaBrowserWaitConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .zoom(
                                BetaBrowserZoomConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolComputerUse20241022() {
        val toolComputerUse20241022 =
            BetaToolComputerUse20241022.builder()
                .displayHeightPx(1L)
                .displayWidthPx(1L)
                .addAllowedCaller(BetaToolComputerUse20241022.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .displayNumber(0L)
                .addInputExample(
                    BetaToolComputerUse20241022.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolComputerUse20241022(toolComputerUse20241022)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolComputerUse20241022" to Optional.of(toolComputerUse20241022)))

        assertThat(betaResponseToolUnion.name()).contains("computer")
    }

    @Test
    fun ofToolComputerUse20241022Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolComputerUse20241022(
                BetaToolComputerUse20241022.builder()
                    .displayHeightPx(1L)
                    .displayWidthPx(1L)
                    .addAllowedCaller(BetaToolComputerUse20241022.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .displayNumber(0L)
                    .addInputExample(
                        BetaToolComputerUse20241022.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofMemoryTool20250818() {
        val memoryTool20250818 =
            BetaMemoryTool20250818.builder()
                .addAllowedCaller(BetaMemoryTool20250818.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .addInputExample(
                    BetaMemoryTool20250818.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion = BetaResponseToolUnion.ofMemoryTool20250818(memoryTool20250818)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("memoryTool20250818" to Optional.of(memoryTool20250818)))

        assertThat(betaResponseToolUnion.name()).contains("memory")
    }

    @Test
    fun ofMemoryTool20250818Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofMemoryTool20250818(
                BetaMemoryTool20250818.builder()
                    .addAllowedCaller(BetaMemoryTool20250818.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .addInputExample(
                        BetaMemoryTool20250818.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolComputerUse20250124() {
        val toolComputerUse20250124 =
            BetaToolComputerUse20250124.builder()
                .displayHeightPx(1L)
                .displayWidthPx(1L)
                .addAllowedCaller(BetaToolComputerUse20250124.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .displayNumber(0L)
                .addInputExample(
                    BetaToolComputerUse20250124.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolComputerUse20250124(toolComputerUse20250124)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolComputerUse20250124" to Optional.of(toolComputerUse20250124)))

        assertThat(betaResponseToolUnion.name()).contains("computer")
    }

    @Test
    fun ofToolComputerUse20250124Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolComputerUse20250124(
                BetaToolComputerUse20250124.builder()
                    .displayHeightPx(1L)
                    .displayWidthPx(1L)
                    .addAllowedCaller(BetaToolComputerUse20250124.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .displayNumber(0L)
                    .addInputExample(
                        BetaToolComputerUse20250124.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolTextEditor20241022() {
        val toolTextEditor20241022 =
            BetaToolTextEditor20241022.builder()
                .addAllowedCaller(BetaToolTextEditor20241022.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .addInputExample(
                    BetaToolTextEditor20241022.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolTextEditor20241022(toolTextEditor20241022)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolTextEditor20241022" to Optional.of(toolTextEditor20241022)))

        assertThat(betaResponseToolUnion.name()).contains("str_replace_editor")
    }

    @Test
    fun ofToolTextEditor20241022Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolTextEditor20241022(
                BetaToolTextEditor20241022.builder()
                    .addAllowedCaller(BetaToolTextEditor20241022.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .addInputExample(
                        BetaToolTextEditor20241022.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolComputerUse20251124() {
        val toolComputerUse20251124 =
            BetaToolComputerUse20251124.builder()
                .displayHeightPx(1L)
                .displayWidthPx(1L)
                .addAllowedCaller(BetaToolComputerUse20251124.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .displayNumber(0L)
                .enableZoom(true)
                .addInputExample(
                    BetaToolComputerUse20251124.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolComputerUse20251124(toolComputerUse20251124)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolComputerUse20251124" to Optional.of(toolComputerUse20251124)))

        assertThat(betaResponseToolUnion.name()).contains("computer")
    }

    @Test
    fun ofToolComputerUse20251124Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolComputerUse20251124(
                BetaToolComputerUse20251124.builder()
                    .displayHeightPx(1L)
                    .displayWidthPx(1L)
                    .addAllowedCaller(BetaToolComputerUse20251124.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .displayNumber(0L)
                    .enableZoom(true)
                    .addInputExample(
                        BetaToolComputerUse20251124.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofComputerToolset20260801() {
        val computerToolset20260801 =
            BetaComputerToolset20260801.builder()
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .configs(
                    BetaComputerToolsetConfigs.builder()
                        .cursorPosition(
                            BetaComputerCursorPositionConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .doubleClick(
                            BetaComputerDoubleClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .holdKey(
                            BetaComputerHoldKeyConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .key(
                            BetaComputerKeyConfig.builder().deferLoading(true).enabled(true).build()
                        )
                        .leftClick(
                            BetaComputerLeftClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .leftClickDrag(
                            BetaComputerLeftClickDragConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .leftMouseDown(
                            BetaComputerLeftMouseDownConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .leftMouseUp(
                            BetaComputerLeftMouseUpConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .middleClick(
                            BetaComputerMiddleClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .mouseMove(
                            BetaComputerMouseMoveConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .rightClick(
                            BetaComputerRightClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .screenshot(
                            BetaComputerScreenshotConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .scroll(
                            BetaComputerScrollConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .tripleClick(
                            BetaComputerTripleClickConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .type(
                            BetaComputerTypeConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .wait(
                            BetaComputerWaitConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .zoom(
                            BetaComputerZoomConfig.builder()
                                .deferLoading(true)
                                .enabled(true)
                                .build()
                        )
                        .build()
                )
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofComputerToolset20260801(computerToolset20260801)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("computerToolset20260801" to Optional.of(computerToolset20260801)))
    }

    @Test
    fun ofComputerToolset20260801Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofComputerToolset20260801(
                BetaComputerToolset20260801.builder()
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .configs(
                        BetaComputerToolsetConfigs.builder()
                            .cursorPosition(
                                BetaComputerCursorPositionConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .doubleClick(
                                BetaComputerDoubleClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .holdKey(
                                BetaComputerHoldKeyConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .key(
                                BetaComputerKeyConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .leftClick(
                                BetaComputerLeftClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .leftClickDrag(
                                BetaComputerLeftClickDragConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .leftMouseDown(
                                BetaComputerLeftMouseDownConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .leftMouseUp(
                                BetaComputerLeftMouseUpConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .middleClick(
                                BetaComputerMiddleClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .mouseMove(
                                BetaComputerMouseMoveConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .rightClick(
                                BetaComputerRightClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .screenshot(
                                BetaComputerScreenshotConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .scroll(
                                BetaComputerScrollConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .tripleClick(
                                BetaComputerTripleClickConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .type(
                                BetaComputerTypeConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .wait(
                                BetaComputerWaitConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .zoom(
                                BetaComputerZoomConfig.builder()
                                    .deferLoading(true)
                                    .enabled(true)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolTextEditor20250124() {
        val toolTextEditor20250124 =
            BetaToolTextEditor20250124.builder()
                .addAllowedCaller(BetaToolTextEditor20250124.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .addInputExample(
                    BetaToolTextEditor20250124.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolTextEditor20250124(toolTextEditor20250124)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolTextEditor20250124" to Optional.of(toolTextEditor20250124)))

        assertThat(betaResponseToolUnion.name()).contains("str_replace_editor")
    }

    @Test
    fun ofToolTextEditor20250124Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolTextEditor20250124(
                BetaToolTextEditor20250124.builder()
                    .addAllowedCaller(BetaToolTextEditor20250124.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .addInputExample(
                        BetaToolTextEditor20250124.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolTextEditor20250429() {
        val toolTextEditor20250429 =
            BetaToolTextEditor20250429.builder()
                .addAllowedCaller(BetaToolTextEditor20250429.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .addInputExample(
                    BetaToolTextEditor20250429.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolTextEditor20250429(toolTextEditor20250429)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolTextEditor20250429" to Optional.of(toolTextEditor20250429)))

        assertThat(betaResponseToolUnion.name()).contains("str_replace_based_edit_tool")
    }

    @Test
    fun ofToolTextEditor20250429Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolTextEditor20250429(
                BetaToolTextEditor20250429.builder()
                    .addAllowedCaller(BetaToolTextEditor20250429.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .addInputExample(
                        BetaToolTextEditor20250429.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolTextEditor20250728() {
        val toolTextEditor20250728 =
            BetaToolTextEditor20250728.builder()
                .addAllowedCaller(BetaToolTextEditor20250728.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .addInputExample(
                    BetaToolTextEditor20250728.InputExample.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .maxCharacters(1L)
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolTextEditor20250728(toolTextEditor20250728)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("toolTextEditor20250728" to Optional.of(toolTextEditor20250728)))

        assertThat(betaResponseToolUnion.name()).contains("str_replace_based_edit_tool")
    }

    @Test
    fun ofToolTextEditor20250728Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolTextEditor20250728(
                BetaToolTextEditor20250728.builder()
                    .addAllowedCaller(BetaToolTextEditor20250728.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .addInputExample(
                        BetaToolTextEditor20250728.InputExample.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .maxCharacters(1L)
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofWebSearchTool20250305() {
        val webSearchTool20250305 =
            BetaWebSearchTool20250305.builder()
                .addAllowedCaller(BetaWebSearchTool20250305.AllowedCaller.DIRECT)
                .addAllowedDomain("string")
                .addBlockedDomain("string")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .maxUses(1L)
                .strict(true)
                .userLocation(
                    BetaUserLocation.builder()
                        .city("New York")
                        .country("US")
                        .region("California")
                        .timezone("America/New_York")
                        .build()
                )
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebSearchTool20250305(webSearchTool20250305)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("webSearchTool20250305" to Optional.of(webSearchTool20250305)))

        assertThat(betaResponseToolUnion.name()).contains("web_search")
    }

    @Test
    fun ofWebSearchTool20250305Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebSearchTool20250305(
                BetaWebSearchTool20250305.builder()
                    .addAllowedCaller(BetaWebSearchTool20250305.AllowedCaller.DIRECT)
                    .addAllowedDomain("string")
                    .addBlockedDomain("string")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .maxUses(1L)
                    .strict(true)
                    .userLocation(
                        BetaUserLocation.builder()
                            .city("New York")
                            .country("US")
                            .region("California")
                            .timezone("America/New_York")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofWebFetchTool20250910() {
        val webFetchTool20250910 =
            BetaWebFetchTool20250910.builder()
                .addAllowedCaller(BetaWebFetchTool20250910.AllowedCaller.DIRECT)
                .addAllowedDomain("string")
                .addBlockedDomain("string")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .citations(BetaCitationsConfigParam.builder().enabled(true).build())
                .deferLoading(true)
                .maxContentTokens(1L)
                .maxUses(1L)
                .strict(true)
                .urlSources(
                    BetaWebFetchUrlSources.builder()
                        .clientToolResults(BetaWebFetchUrlSourceAll.builder().build())
                        .serverToolResults(BetaWebFetchUrlSourceAll.builder().build())
                        .userInput(BetaWebFetchUrlSourceAll.builder().build())
                        .build()
                )
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebFetchTool20250910(webFetchTool20250910)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("webFetchTool20250910" to Optional.of(webFetchTool20250910)))

        assertThat(betaResponseToolUnion.name()).contains("web_fetch")
    }

    @Test
    fun ofWebFetchTool20250910Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebFetchTool20250910(
                BetaWebFetchTool20250910.builder()
                    .addAllowedCaller(BetaWebFetchTool20250910.AllowedCaller.DIRECT)
                    .addAllowedDomain("string")
                    .addBlockedDomain("string")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .citations(BetaCitationsConfigParam.builder().enabled(true).build())
                    .deferLoading(true)
                    .maxContentTokens(1L)
                    .maxUses(1L)
                    .strict(true)
                    .urlSources(
                        BetaWebFetchUrlSources.builder()
                            .clientToolResults(BetaWebFetchUrlSourceAll.builder().build())
                            .serverToolResults(BetaWebFetchUrlSourceAll.builder().build())
                            .userInput(BetaWebFetchUrlSourceAll.builder().build())
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofWebSearchTool20260209() {
        val webSearchTool20260209 =
            BetaWebSearchTool20260209.builder()
                .addAllowedCaller(BetaWebSearchTool20260209.AllowedCaller.DIRECT)
                .addAllowedDomain("string")
                .addBlockedDomain("string")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .maxUses(1L)
                .strict(true)
                .userLocation(
                    BetaUserLocation.builder()
                        .city("New York")
                        .country("US")
                        .region("California")
                        .timezone("America/New_York")
                        .build()
                )
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebSearchTool20260209(webSearchTool20260209)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("webSearchTool20260209" to Optional.of(webSearchTool20260209)))

        assertThat(betaResponseToolUnion.name()).contains("web_search")
    }

    @Test
    fun ofWebSearchTool20260209Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebSearchTool20260209(
                BetaWebSearchTool20260209.builder()
                    .addAllowedCaller(BetaWebSearchTool20260209.AllowedCaller.DIRECT)
                    .addAllowedDomain("string")
                    .addBlockedDomain("string")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .maxUses(1L)
                    .strict(true)
                    .userLocation(
                        BetaUserLocation.builder()
                            .city("New York")
                            .country("US")
                            .region("California")
                            .timezone("America/New_York")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofWebFetchTool20260209() {
        val webFetchTool20260209 =
            BetaWebFetchTool20260209.builder()
                .addAllowedCaller(BetaWebFetchTool20260209.AllowedCaller.DIRECT)
                .addAllowedDomain("string")
                .addBlockedDomain("string")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .citations(BetaCitationsConfigParam.builder().enabled(true).build())
                .deferLoading(true)
                .maxContentTokens(1L)
                .maxUses(1L)
                .strict(true)
                .urlSources(
                    BetaWebFetchUrlSources.builder()
                        .clientToolResults(BetaWebFetchUrlSourceAll.builder().build())
                        .serverToolResults(BetaWebFetchUrlSourceAll.builder().build())
                        .userInput(BetaWebFetchUrlSourceAll.builder().build())
                        .build()
                )
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebFetchTool20260209(webFetchTool20260209)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("webFetchTool20260209" to Optional.of(webFetchTool20260209)))

        assertThat(betaResponseToolUnion.name()).contains("web_fetch")
    }

    @Test
    fun ofWebFetchTool20260209Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebFetchTool20260209(
                BetaWebFetchTool20260209.builder()
                    .addAllowedCaller(BetaWebFetchTool20260209.AllowedCaller.DIRECT)
                    .addAllowedDomain("string")
                    .addBlockedDomain("string")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .citations(BetaCitationsConfigParam.builder().enabled(true).build())
                    .deferLoading(true)
                    .maxContentTokens(1L)
                    .maxUses(1L)
                    .strict(true)
                    .urlSources(
                        BetaWebFetchUrlSources.builder()
                            .clientToolResults(BetaWebFetchUrlSourceAll.builder().build())
                            .serverToolResults(BetaWebFetchUrlSourceAll.builder().build())
                            .userInput(BetaWebFetchUrlSourceAll.builder().build())
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofWebFetchTool20260309() {
        val webFetchTool20260309 =
            BetaWebFetchTool20260309.builder()
                .addAllowedCaller(BetaWebFetchTool20260309.AllowedCaller.DIRECT)
                .addAllowedDomain("string")
                .addBlockedDomain("string")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .citations(BetaCitationsConfigParam.builder().enabled(true).build())
                .deferLoading(true)
                .maxContentTokens(1L)
                .maxUses(1L)
                .strict(true)
                .urlSources(
                    BetaWebFetchUrlSources.builder()
                        .clientToolResults(BetaWebFetchUrlSourceAll.builder().build())
                        .serverToolResults(BetaWebFetchUrlSourceAll.builder().build())
                        .userInput(BetaWebFetchUrlSourceAll.builder().build())
                        .build()
                )
                .useCache(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebFetchTool20260309(webFetchTool20260309)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("webFetchTool20260309" to Optional.of(webFetchTool20260309)))

        assertThat(betaResponseToolUnion.name()).contains("web_fetch")
    }

    @Test
    fun ofWebFetchTool20260309Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebFetchTool20260309(
                BetaWebFetchTool20260309.builder()
                    .addAllowedCaller(BetaWebFetchTool20260309.AllowedCaller.DIRECT)
                    .addAllowedDomain("string")
                    .addBlockedDomain("string")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .citations(BetaCitationsConfigParam.builder().enabled(true).build())
                    .deferLoading(true)
                    .maxContentTokens(1L)
                    .maxUses(1L)
                    .strict(true)
                    .urlSources(
                        BetaWebFetchUrlSources.builder()
                            .clientToolResults(BetaWebFetchUrlSourceAll.builder().build())
                            .serverToolResults(BetaWebFetchUrlSourceAll.builder().build())
                            .userInput(BetaWebFetchUrlSourceAll.builder().build())
                            .build()
                    )
                    .useCache(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofWebSearchTool20260318() {
        val webSearchTool20260318 =
            BetaWebSearchTool20260318.builder()
                .addAllowedCaller(BetaWebSearchTool20260318.AllowedCaller.DIRECT)
                .addAllowedDomain("string")
                .addBlockedDomain("string")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .maxUses(1L)
                .responseInclusion(BetaWebSearchTool20260318.ResponseInclusion.FULL)
                .strict(true)
                .userLocation(
                    BetaUserLocation.builder()
                        .city("New York")
                        .country("US")
                        .region("California")
                        .timezone("America/New_York")
                        .build()
                )
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebSearchTool20260318(webSearchTool20260318)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("webSearchTool20260318" to Optional.of(webSearchTool20260318)))

        assertThat(betaResponseToolUnion.name()).contains("web_search")
    }

    @Test
    fun ofWebSearchTool20260318Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebSearchTool20260318(
                BetaWebSearchTool20260318.builder()
                    .addAllowedCaller(BetaWebSearchTool20260318.AllowedCaller.DIRECT)
                    .addAllowedDomain("string")
                    .addBlockedDomain("string")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .maxUses(1L)
                    .responseInclusion(BetaWebSearchTool20260318.ResponseInclusion.FULL)
                    .strict(true)
                    .userLocation(
                        BetaUserLocation.builder()
                            .city("New York")
                            .country("US")
                            .region("California")
                            .timezone("America/New_York")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofWebFetchTool20260318() {
        val webFetchTool20260318 =
            BetaWebFetchTool20260318.builder()
                .addAllowedCaller(BetaWebFetchTool20260318.AllowedCaller.DIRECT)
                .addAllowedDomain("string")
                .addBlockedDomain("string")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .citations(BetaCitationsConfigParam.builder().enabled(true).build())
                .deferLoading(true)
                .maxContentTokens(1L)
                .maxUses(1L)
                .responseInclusion(BetaWebFetchTool20260318.ResponseInclusion.FULL)
                .strict(true)
                .urlSources(
                    BetaWebFetchUrlSources.builder()
                        .clientToolResults(BetaWebFetchUrlSourceAll.builder().build())
                        .serverToolResults(BetaWebFetchUrlSourceAll.builder().build())
                        .userInput(BetaWebFetchUrlSourceAll.builder().build())
                        .build()
                )
                .useCache(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebFetchTool20260318(webFetchTool20260318)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("webFetchTool20260318" to Optional.of(webFetchTool20260318)))

        assertThat(betaResponseToolUnion.name()).contains("web_fetch")
    }

    @Test
    fun ofWebFetchTool20260318Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWebFetchTool20260318(
                BetaWebFetchTool20260318.builder()
                    .addAllowedCaller(BetaWebFetchTool20260318.AllowedCaller.DIRECT)
                    .addAllowedDomain("string")
                    .addBlockedDomain("string")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .citations(BetaCitationsConfigParam.builder().enabled(true).build())
                    .deferLoading(true)
                    .maxContentTokens(1L)
                    .maxUses(1L)
                    .responseInclusion(BetaWebFetchTool20260318.ResponseInclusion.FULL)
                    .strict(true)
                    .urlSources(
                        BetaWebFetchUrlSources.builder()
                            .clientToolResults(BetaWebFetchUrlSourceAll.builder().build())
                            .serverToolResults(BetaWebFetchUrlSourceAll.builder().build())
                            .userInput(BetaWebFetchUrlSourceAll.builder().build())
                            .build()
                    )
                    .useCache(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofAdvisorTool20260301() {
        val advisorTool20260301 =
            BetaAdvisorTool20260301.builder()
                .model(Model.CLAUDE_FABLE_5_2)
                .addAllowedCaller(BetaAdvisorTool20260301.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .caching(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .maxTokens(1024L)
                .maxUses(1L)
                .strict(true)
                .build()

        val betaResponseToolUnion = BetaResponseToolUnion.ofAdvisorTool20260301(advisorTool20260301)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("advisorTool20260301" to Optional.of(advisorTool20260301)))

        assertThat(betaResponseToolUnion.name()).contains("advisor")
    }

    @Test
    fun ofAdvisorTool20260301Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofAdvisorTool20260301(
                BetaAdvisorTool20260301.builder()
                    .model(Model.CLAUDE_FABLE_5_2)
                    .addAllowedCaller(BetaAdvisorTool20260301.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .caching(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .maxTokens(1024L)
                    .maxUses(1L)
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolSearchToolBm25_20251119() {
        val toolSearchToolBm25_20251119 =
            BetaToolSearchToolBm25_20251119.builder()
                .type(BetaToolSearchToolBm25_20251119.Type.TOOL_SEARCH_TOOL_BM25_20251119)
                .addAllowedCaller(BetaToolSearchToolBm25_20251119.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolSearchToolBm25_20251119(toolSearchToolBm25_20251119)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(
                mapOf("toolSearchToolBm25_20251119" to Optional.of(toolSearchToolBm25_20251119))
            )

        assertThat(betaResponseToolUnion.name()).contains("tool_search_tool_bm25")
    }

    @Test
    fun ofToolSearchToolBm25_20251119Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolSearchToolBm25_20251119(
                BetaToolSearchToolBm25_20251119.builder()
                    .type(BetaToolSearchToolBm25_20251119.Type.TOOL_SEARCH_TOOL_BM25_20251119)
                    .addAllowedCaller(BetaToolSearchToolBm25_20251119.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofToolSearchToolRegex20251119() {
        val toolSearchToolRegex20251119 =
            BetaToolSearchToolRegex20251119.builder()
                .type(BetaToolSearchToolRegex20251119.Type.TOOL_SEARCH_TOOL_REGEX_20251119)
                .addAllowedCaller(BetaToolSearchToolRegex20251119.AllowedCaller.DIRECT)
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .deferLoading(true)
                .strict(true)
                .build()

        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolSearchToolRegex20251119(toolSearchToolRegex20251119)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(
                mapOf("toolSearchToolRegex20251119" to Optional.of(toolSearchToolRegex20251119))
            )

        assertThat(betaResponseToolUnion.name()).contains("tool_search_tool_regex")
    }

    @Test
    fun ofToolSearchToolRegex20251119Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofToolSearchToolRegex20251119(
                BetaToolSearchToolRegex20251119.builder()
                    .type(BetaToolSearchToolRegex20251119.Type.TOOL_SEARCH_TOOL_REGEX_20251119)
                    .addAllowedCaller(BetaToolSearchToolRegex20251119.AllowedCaller.DIRECT)
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .deferLoading(true)
                    .strict(true)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofMcpToolset() {
        val mcpToolset =
            BetaMcpToolset.builder()
                .mcpServerName("x")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .configs(
                    BetaMcpToolset.Configs.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(mapOf("defer_loading" to true, "enabled" to true)),
                        )
                        .build()
                )
                .defaultConfig(
                    BetaMcpToolDefaultConfig.builder().deferLoading(true).enabled(true).build()
                )
                .addTool(
                    BetaMcpToolParam.builder()
                        .inputSchema(
                            BetaMcpToolParam.InputSchema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .name("x")
                        .description("description")
                        .build()
                )
                .build()

        val betaResponseToolUnion = BetaResponseToolUnion.ofMcpToolset(mcpToolset)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("mcpToolset" to Optional.of(mcpToolset)))
    }

    @Test
    fun ofMcpToolsetRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofMcpToolset(
                BetaMcpToolset.builder()
                    .mcpServerName("x")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .configs(
                        BetaMcpToolset.Configs.builder()
                            .putAdditionalProperty(
                                "foo",
                                JsonValue.from(mapOf("defer_loading" to true, "enabled" to true)),
                            )
                            .build()
                    )
                    .defaultConfig(
                        BetaMcpToolDefaultConfig.builder().deferLoading(true).enabled(true).build()
                    )
                    .addTool(
                        BetaMcpToolParam.builder()
                            .inputSchema(
                                BetaMcpToolParam.InputSchema.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .name("x")
                            .description("description")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    @Test
    fun ofWaitTool20261101() {
        val waitTool20261101 =
            BetaWaitTool20261101.builder()
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .maxWaitSeconds(1L)
                .build()

        val betaResponseToolUnion = BetaResponseToolUnion.ofWaitTool20261101(waitTool20261101)

        assertThat(presentVariants(betaResponseToolUnion))
            .isEqualTo(mapOf("waitTool20261101" to Optional.of(waitTool20261101)))

        assertThat(betaResponseToolUnion.name()).contains("wait")
    }

    @Test
    fun ofWaitTool20261101Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResponseToolUnion =
            BetaResponseToolUnion.ofWaitTool20261101(
                BetaWaitTool20261101.builder()
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .maxWaitSeconds(1L)
                    .build()
            )

        val roundtrippedBetaResponseToolUnion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResponseToolUnion),
                jacksonTypeRef<BetaResponseToolUnion>(),
            )

        assertThat(roundtrippedBetaResponseToolUnion).isEqualTo(betaResponseToolUnion)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaResponseToolUnion =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaResponseToolUnion>())

        val e = assertThrows<AnthropicInvalidDataException> { betaResponseToolUnion.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaResponseToolUnion.name()).isEmpty
        assertThat(betaResponseToolUnion.deferLoading()).isEmpty
        assertThat(betaResponseToolUnion.strict()).isEmpty
        assertThat(betaResponseToolUnion.cacheControl()).isEmpty
        assertThat(betaResponseToolUnion.displayHeightPx()).isEmpty
        assertThat(betaResponseToolUnion.displayWidthPx()).isEmpty
        assertThat(betaResponseToolUnion.displayNumber()).isEmpty
        assertThat(betaResponseToolUnion.allowedDomains()).isEmpty
        assertThat(betaResponseToolUnion.blockedDomains()).isEmpty
        assertThat(betaResponseToolUnion.maxUses()).isEmpty
        assertThat(betaResponseToolUnion.userLocation()).isEmpty
        assertThat(betaResponseToolUnion.citations()).isEmpty
        assertThat(betaResponseToolUnion.maxContentTokens()).isEmpty
        assertThat(betaResponseToolUnion.urlSources()).isEmpty
        assertThat(betaResponseToolUnion.useCache()).isEmpty
    }

    private fun presentVariants(
        betaResponseToolUnion: BetaResponseToolUnion
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "betaResponseTool" to betaResponseToolUnion.betaResponseTool(),
                "toolBash20241022" to betaResponseToolUnion.toolBash20241022(),
                "toolBash20250124" to betaResponseToolUnion.toolBash20250124(),
                "codeExecutionTool20250522" to betaResponseToolUnion.codeExecutionTool20250522(),
                "codeExecutionTool20250825" to betaResponseToolUnion.codeExecutionTool20250825(),
                "codeExecutionTool20260120" to betaResponseToolUnion.codeExecutionTool20260120(),
                "codeExecutionTool20260521" to betaResponseToolUnion.codeExecutionTool20260521(),
                "browserToolset20260801" to betaResponseToolUnion.browserToolset20260801(),
                "toolComputerUse20241022" to betaResponseToolUnion.toolComputerUse20241022(),
                "memoryTool20250818" to betaResponseToolUnion.memoryTool20250818(),
                "toolComputerUse20250124" to betaResponseToolUnion.toolComputerUse20250124(),
                "toolTextEditor20241022" to betaResponseToolUnion.toolTextEditor20241022(),
                "toolComputerUse20251124" to betaResponseToolUnion.toolComputerUse20251124(),
                "computerToolset20260801" to betaResponseToolUnion.computerToolset20260801(),
                "toolTextEditor20250124" to betaResponseToolUnion.toolTextEditor20250124(),
                "toolTextEditor20250429" to betaResponseToolUnion.toolTextEditor20250429(),
                "toolTextEditor20250728" to betaResponseToolUnion.toolTextEditor20250728(),
                "webSearchTool20250305" to betaResponseToolUnion.webSearchTool20250305(),
                "webFetchTool20250910" to betaResponseToolUnion.webFetchTool20250910(),
                "webSearchTool20260209" to betaResponseToolUnion.webSearchTool20260209(),
                "webFetchTool20260209" to betaResponseToolUnion.webFetchTool20260209(),
                "webFetchTool20260309" to betaResponseToolUnion.webFetchTool20260309(),
                "webSearchTool20260318" to betaResponseToolUnion.webSearchTool20260318(),
                "webFetchTool20260318" to betaResponseToolUnion.webFetchTool20260318(),
                "advisorTool20260301" to betaResponseToolUnion.advisorTool20260301(),
                "toolSearchToolBm25_20251119" to
                    betaResponseToolUnion.toolSearchToolBm25_20251119(),
                "toolSearchToolRegex20251119" to
                    betaResponseToolUnion.toolSearchToolRegex20251119(),
                "mcpToolset" to betaResponseToolUnion.mcpToolset(),
                "waitTool20261101" to betaResponseToolUnion.waitTool20261101(),
            )
            .filterValues { it.isPresent }
}

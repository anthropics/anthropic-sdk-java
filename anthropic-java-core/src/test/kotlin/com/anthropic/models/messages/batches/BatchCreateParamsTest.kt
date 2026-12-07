package com.anthropic.models.messages.batches

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.messages.CacheControlEphemeral
import com.anthropic.models.messages.CitationCharLocationParam
import com.anthropic.models.messages.ContainerParams
import com.anthropic.models.messages.DiagnosticsParam
import com.anthropic.models.messages.JsonOutputFormat
import com.anthropic.models.messages.Metadata
import com.anthropic.models.messages.Model
import com.anthropic.models.messages.OutputConfig
import com.anthropic.models.messages.SkillParams
import com.anthropic.models.messages.TextBlockParam
import com.anthropic.models.messages.ThinkingConfigAdaptive
import com.anthropic.models.messages.Tool
import com.anthropic.models.messages.ToolChoiceAuto
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BatchCreateParamsTest {

    @Test
    fun create() {
        BatchCreateParams.builder()
            .userProfileId("anthropic-user-profile-id")
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .addRequest(
                BatchCreateParams.Request.builder()
                    .customId("my-custom-id-1")
                    .params(
                        BatchCreateParams.Request.Params.builder()
                            .maxTokens(1024L)
                            .addUserMessage("Hello, world")
                            .model(Model.CLAUDE_OPUS_5_5)
                            .cacheControl(
                                CacheControlEphemeral.builder()
                                    .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                    .build()
                            )
                            .container(
                                ContainerParams.builder()
                                    .id("id")
                                    .addSkill(
                                        SkillParams.builder()
                                            .skillId("pdf")
                                            .type(SkillParams.Type.ANTHROPIC)
                                            .version("latest")
                                            .build()
                                    )
                                    .build()
                            )
                            .diagnostics(
                                DiagnosticsParam.builder()
                                    .previousMessageId("previous_message_id")
                                    .build()
                            )
                            .inferenceGeo("inference_geo")
                            .metadata(
                                Metadata.builder()
                                    .userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b")
                                    .build()
                            )
                            .outputConfig(
                                OutputConfig.builder()
                                    .effort(OutputConfig.Effort.LOW)
                                    .format(
                                        JsonOutputFormat.of(
                                            JsonOutputFormat.Schema.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                    )
                                    .build()
                            )
                            .serviceTier(BatchCreateParams.Request.Params.ServiceTier.AUTO)
                            .speed(BatchCreateParams.Request.Params.Speed.STANDARD)
                            .addStopSequence("string")
                            .stream(false)
                            .systemOfTextBlockParams(
                                listOf(
                                    TextBlockParam.builder()
                                        .text("Today's date is 2024-06-01.")
                                        .cacheControl(
                                            CacheControlEphemeral.builder()
                                                .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                                .build()
                                        )
                                        .addCitation(
                                            CitationCharLocationParam.builder()
                                                .citedText("The grass is green. The sky is blue.")
                                                .documentIndex(0L)
                                                .documentTitle("x")
                                                .endCharIndex(0L)
                                                .startCharIndex(0L)
                                                .build()
                                        )
                                        .build()
                                )
                            )
                            .thinking(
                                ThinkingConfigAdaptive.builder()
                                    .display(ThinkingConfigAdaptive.Display.SUMMARIZED)
                                    .build()
                            )
                            .toolChoice(
                                ToolChoiceAuto.builder().disableParallelToolUse(true).build()
                            )
                            .addTool(
                                Tool.builder()
                                    .inputSchema(
                                        Tool.InputSchema.builder()
                                            .properties(
                                                Tool.InputSchema.Properties.builder()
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
                                    .addAllowedCaller(Tool.AllowedCaller.DIRECT)
                                    .cacheControl(
                                        CacheControlEphemeral.builder()
                                            .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                            .build()
                                    )
                                    .deferLoading(true)
                                    .description("Get the current weather in a given location")
                                    .eagerInputStreaming(true)
                                    .addInputExample(
                                        Tool.InputExample.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .type(Tool.Type.CUSTOM)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun headers() {
        val params =
            BatchCreateParams.builder()
                .userProfileId("anthropic-user-profile-id")
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .addRequest(
                    BatchCreateParams.Request.builder()
                        .customId("my-custom-id-1")
                        .params(
                            BatchCreateParams.Request.Params.builder()
                                .maxTokens(1024L)
                                .addUserMessage("Hello, world")
                                .model(Model.CLAUDE_OPUS_5_5)
                                .cacheControl(
                                    CacheControlEphemeral.builder()
                                        .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                        .build()
                                )
                                .container(
                                    ContainerParams.builder()
                                        .id("id")
                                        .addSkill(
                                            SkillParams.builder()
                                                .skillId("pdf")
                                                .type(SkillParams.Type.ANTHROPIC)
                                                .version("latest")
                                                .build()
                                        )
                                        .build()
                                )
                                .diagnostics(
                                    DiagnosticsParam.builder()
                                        .previousMessageId("previous_message_id")
                                        .build()
                                )
                                .inferenceGeo("inference_geo")
                                .metadata(
                                    Metadata.builder()
                                        .userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b")
                                        .build()
                                )
                                .outputConfig(
                                    OutputConfig.builder()
                                        .effort(OutputConfig.Effort.LOW)
                                        .format(
                                            JsonOutputFormat.of(
                                                JsonOutputFormat.Schema.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                        )
                                        .build()
                                )
                                .serviceTier(BatchCreateParams.Request.Params.ServiceTier.AUTO)
                                .speed(BatchCreateParams.Request.Params.Speed.STANDARD)
                                .addStopSequence("string")
                                .stream(false)
                                .systemOfTextBlockParams(
                                    listOf(
                                        TextBlockParam.builder()
                                            .text("Today's date is 2024-06-01.")
                                            .cacheControl(
                                                CacheControlEphemeral.builder()
                                                    .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                                    .build()
                                            )
                                            .addCitation(
                                                CitationCharLocationParam.builder()
                                                    .citedText(
                                                        "The grass is green. The sky is blue."
                                                    )
                                                    .documentIndex(0L)
                                                    .documentTitle("x")
                                                    .endCharIndex(0L)
                                                    .startCharIndex(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                )
                                .thinking(
                                    ThinkingConfigAdaptive.builder()
                                        .display(ThinkingConfigAdaptive.Display.SUMMARIZED)
                                        .build()
                                )
                                .toolChoice(
                                    ToolChoiceAuto.builder().disableParallelToolUse(true).build()
                                )
                                .addTool(
                                    Tool.builder()
                                        .inputSchema(
                                            Tool.InputSchema.builder()
                                                .properties(
                                                    Tool.InputSchema.Properties.builder()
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
                                        .addAllowedCaller(Tool.AllowedCaller.DIRECT)
                                        .cacheControl(
                                            CacheControlEphemeral.builder()
                                                .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                                .build()
                                        )
                                        .deferLoading(true)
                                        .description("Get the current weather in a given location")
                                        .eagerInputStreaming(true)
                                        .addInputExample(
                                            Tool.InputExample.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .strict(true)
                                        .type(Tool.Type.CUSTOM)
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put("anthropic-user-profile-id", "anthropic-user-profile-id")
                    .put("anthropic-workspace-id", "wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            BatchCreateParams.builder()
                .addRequest(
                    BatchCreateParams.Request.builder()
                        .customId("my-custom-id-1")
                        .params(
                            BatchCreateParams.Request.Params.builder()
                                .maxTokens(1024L)
                                .addUserMessage("Hello, world")
                                .model(Model.CLAUDE_OPUS_5_5)
                                .build()
                        )
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            BatchCreateParams.builder()
                .userProfileId("anthropic-user-profile-id")
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .addRequest(
                    BatchCreateParams.Request.builder()
                        .customId("my-custom-id-1")
                        .params(
                            BatchCreateParams.Request.Params.builder()
                                .maxTokens(1024L)
                                .addUserMessage("Hello, world")
                                .model(Model.CLAUDE_OPUS_5_5)
                                .cacheControl(
                                    CacheControlEphemeral.builder()
                                        .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                        .build()
                                )
                                .container(
                                    ContainerParams.builder()
                                        .id("id")
                                        .addSkill(
                                            SkillParams.builder()
                                                .skillId("pdf")
                                                .type(SkillParams.Type.ANTHROPIC)
                                                .version("latest")
                                                .build()
                                        )
                                        .build()
                                )
                                .diagnostics(
                                    DiagnosticsParam.builder()
                                        .previousMessageId("previous_message_id")
                                        .build()
                                )
                                .inferenceGeo("inference_geo")
                                .metadata(
                                    Metadata.builder()
                                        .userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b")
                                        .build()
                                )
                                .outputConfig(
                                    OutputConfig.builder()
                                        .effort(OutputConfig.Effort.LOW)
                                        .format(
                                            JsonOutputFormat.of(
                                                JsonOutputFormat.Schema.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                        )
                                        .build()
                                )
                                .serviceTier(BatchCreateParams.Request.Params.ServiceTier.AUTO)
                                .speed(BatchCreateParams.Request.Params.Speed.STANDARD)
                                .addStopSequence("string")
                                .stream(false)
                                .systemOfTextBlockParams(
                                    listOf(
                                        TextBlockParam.builder()
                                            .text("Today's date is 2024-06-01.")
                                            .cacheControl(
                                                CacheControlEphemeral.builder()
                                                    .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                                    .build()
                                            )
                                            .addCitation(
                                                CitationCharLocationParam.builder()
                                                    .citedText(
                                                        "The grass is green. The sky is blue."
                                                    )
                                                    .documentIndex(0L)
                                                    .documentTitle("x")
                                                    .endCharIndex(0L)
                                                    .startCharIndex(0L)
                                                    .build()
                                            )
                                            .build()
                                    )
                                )
                                .thinking(
                                    ThinkingConfigAdaptive.builder()
                                        .display(ThinkingConfigAdaptive.Display.SUMMARIZED)
                                        .build()
                                )
                                .toolChoice(
                                    ToolChoiceAuto.builder().disableParallelToolUse(true).build()
                                )
                                .addTool(
                                    Tool.builder()
                                        .inputSchema(
                                            Tool.InputSchema.builder()
                                                .properties(
                                                    Tool.InputSchema.Properties.builder()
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
                                        .addAllowedCaller(Tool.AllowedCaller.DIRECT)
                                        .cacheControl(
                                            CacheControlEphemeral.builder()
                                                .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                                .build()
                                        )
                                        .deferLoading(true)
                                        .description("Get the current weather in a given location")
                                        .eagerInputStreaming(true)
                                        .addInputExample(
                                            Tool.InputExample.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .strict(true)
                                        .type(Tool.Type.CUSTOM)
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.requests())
            .containsExactly(
                BatchCreateParams.Request.builder()
                    .customId("my-custom-id-1")
                    .params(
                        BatchCreateParams.Request.Params.builder()
                            .maxTokens(1024L)
                            .addUserMessage("Hello, world")
                            .model(Model.CLAUDE_OPUS_5_5)
                            .cacheControl(
                                CacheControlEphemeral.builder()
                                    .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                    .build()
                            )
                            .container(
                                ContainerParams.builder()
                                    .id("id")
                                    .addSkill(
                                        SkillParams.builder()
                                            .skillId("pdf")
                                            .type(SkillParams.Type.ANTHROPIC)
                                            .version("latest")
                                            .build()
                                    )
                                    .build()
                            )
                            .diagnostics(
                                DiagnosticsParam.builder()
                                    .previousMessageId("previous_message_id")
                                    .build()
                            )
                            .inferenceGeo("inference_geo")
                            .metadata(
                                Metadata.builder()
                                    .userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b")
                                    .build()
                            )
                            .outputConfig(
                                OutputConfig.builder()
                                    .effort(OutputConfig.Effort.LOW)
                                    .format(
                                        JsonOutputFormat.of(
                                            JsonOutputFormat.Schema.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                    )
                                    .build()
                            )
                            .serviceTier(BatchCreateParams.Request.Params.ServiceTier.AUTO)
                            .speed(BatchCreateParams.Request.Params.Speed.STANDARD)
                            .addStopSequence("string")
                            .stream(false)
                            .systemOfTextBlockParams(
                                listOf(
                                    TextBlockParam.builder()
                                        .text("Today's date is 2024-06-01.")
                                        .cacheControl(
                                            CacheControlEphemeral.builder()
                                                .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                                .build()
                                        )
                                        .addCitation(
                                            CitationCharLocationParam.builder()
                                                .citedText("The grass is green. The sky is blue.")
                                                .documentIndex(0L)
                                                .documentTitle("x")
                                                .endCharIndex(0L)
                                                .startCharIndex(0L)
                                                .build()
                                        )
                                        .build()
                                )
                            )
                            .thinking(
                                ThinkingConfigAdaptive.builder()
                                    .display(ThinkingConfigAdaptive.Display.SUMMARIZED)
                                    .build()
                            )
                            .toolChoice(
                                ToolChoiceAuto.builder().disableParallelToolUse(true).build()
                            )
                            .addTool(
                                Tool.builder()
                                    .inputSchema(
                                        Tool.InputSchema.builder()
                                            .properties(
                                                Tool.InputSchema.Properties.builder()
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
                                    .addAllowedCaller(Tool.AllowedCaller.DIRECT)
                                    .cacheControl(
                                        CacheControlEphemeral.builder()
                                            .ttl(CacheControlEphemeral.Ttl.TTL_5M)
                                            .build()
                                    )
                                    .deferLoading(true)
                                    .description("Get the current weather in a given location")
                                    .eagerInputStreaming(true)
                                    .addInputExample(
                                        Tool.InputExample.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .type(Tool.Type.CUSTOM)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BatchCreateParams.builder()
                .addRequest(
                    BatchCreateParams.Request.builder()
                        .customId("my-custom-id-1")
                        .params(
                            BatchCreateParams.Request.Params.builder()
                                .maxTokens(1024L)
                                .addUserMessage("Hello, world")
                                .model(Model.CLAUDE_OPUS_5_5)
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.requests())
            .containsExactly(
                BatchCreateParams.Request.builder()
                    .customId("my-custom-id-1")
                    .params(
                        BatchCreateParams.Request.Params.builder()
                            .maxTokens(1024L)
                            .addUserMessage("Hello, world")
                            .model(Model.CLAUDE_OPUS_5_5)
                            .build()
                    )
                    .build()
            )
    }
}

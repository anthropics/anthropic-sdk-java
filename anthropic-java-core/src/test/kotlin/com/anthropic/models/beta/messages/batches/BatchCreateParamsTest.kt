package com.anthropic.models.beta.messages.batches

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.messages.BetaBillTo
import com.anthropic.models.beta.messages.BetaBillingPolicy
import com.anthropic.models.beta.messages.BetaCacheControlEphemeral
import com.anthropic.models.beta.messages.BetaCitationCharLocationParam
import com.anthropic.models.beta.messages.BetaClearToolUses20250919Edit
import com.anthropic.models.beta.messages.BetaCompactionConfig
import com.anthropic.models.beta.messages.BetaContainerParams
import com.anthropic.models.beta.messages.BetaContextManagementConfig
import com.anthropic.models.beta.messages.BetaDiagnosticsParam
import com.anthropic.models.beta.messages.BetaInputTokensClearAtLeast
import com.anthropic.models.beta.messages.BetaJsonOutputFormat
import com.anthropic.models.beta.messages.BetaMetadata
import com.anthropic.models.beta.messages.BetaOutputConfig
import com.anthropic.models.beta.messages.BetaRequestMcpServerToolConfiguration
import com.anthropic.models.beta.messages.BetaRequestMcpServerUrlDefinition
import com.anthropic.models.beta.messages.BetaResumptionEnabled
import com.anthropic.models.beta.messages.BetaSkillParams
import com.anthropic.models.beta.messages.BetaTextBlockParam
import com.anthropic.models.beta.messages.BetaThinkingBlockBinding
import com.anthropic.models.beta.messages.BetaThinkingConfigAdaptive
import com.anthropic.models.beta.messages.BetaThinkingPrefixMismatchBehavior
import com.anthropic.models.beta.messages.BetaThreadCreateParams
import com.anthropic.models.beta.messages.BetaTokenTaskBudget
import com.anthropic.models.beta.messages.BetaTool
import com.anthropic.models.beta.messages.BetaToolChoiceAuto
import com.anthropic.models.beta.messages.BetaToolUsesKeep
import com.anthropic.models.messages.Model
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BatchCreateParamsTest {

    @Test
    fun create() {
        BatchCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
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
                            .billingPolicy(
                                BetaBillingPolicy.builder().billTo(BetaBillTo.SELF).build()
                            )
                            .cacheControl(
                                BetaCacheControlEphemeral.builder()
                                    .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                    .build()
                            )
                            .compaction(
                                BetaCompactionConfig.builder().instructions("instructions").build()
                            )
                            .container(
                                BetaContainerParams.builder()
                                    .id("id")
                                    .addSkill(
                                        BetaSkillParams.builder()
                                            .skillId("pdf")
                                            .type(BetaSkillParams.Type.ANTHROPIC)
                                            .version("latest")
                                            .build()
                                    )
                                    .build()
                            )
                            .contextManagement(
                                BetaContextManagementConfig.builder()
                                    .addEdit(
                                        BetaClearToolUses20250919Edit.builder()
                                            .clearAtLeast(BetaInputTokensClearAtLeast.of(0L))
                                            .clearToolInputs(true)
                                            .addExcludeTool("string")
                                            .keep(BetaToolUsesKeep.of(0L))
                                            .inputTokensTrigger(1L)
                                            .build()
                                    )
                                    .build()
                            )
                            .diagnostics(
                                BetaDiagnosticsParam.builder()
                                    .previousMessageId("previous_message_id")
                                    .build()
                            )
                            .fallbackCreditToken("x")
                            .fallbacksDefault()
                            .inferenceGeo("inference_geo")
                            .addMcpServer(
                                BetaRequestMcpServerUrlDefinition.builder()
                                    .name("name")
                                    .url("url")
                                    .authorizationToken("authorization_token")
                                    .toolConfiguration(
                                        BetaRequestMcpServerToolConfiguration.builder()
                                            .addAllowedTool("string")
                                            .enabled(true)
                                            .build()
                                    )
                                    .build()
                            )
                            .metadata(
                                BetaMetadata.builder()
                                    .userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b")
                                    .build()
                            )
                            .outputConfig(
                                BetaOutputConfig.builder()
                                    .effort(BetaOutputConfig.Effort.LOW)
                                    .format(
                                        BetaJsonOutputFormat.of(
                                            BetaJsonOutputFormat.Schema.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                    )
                                    .taskBudget(
                                        BetaTokenTaskBudget.builder()
                                            .total(1024L)
                                            .remaining(0L)
                                            .build()
                                    )
                                    .build()
                            )
                            .outputFormat(
                                BetaJsonOutputFormat.of(
                                    BetaJsonOutputFormat.Schema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                            )
                            .resumption(BetaResumptionEnabled.builder().token("token").build())
                            .serverTimeoutMinutes(15L)
                            .serviceTier(BatchCreateParams.Request.Params.ServiceTier.AUTO)
                            .speed(BatchCreateParams.Request.Params.Speed.STANDARD)
                            .addStopSequence("string")
                            .stream(false)
                            .systemOfBetaTextBlockParams(
                                listOf(
                                    BetaTextBlockParam.builder()
                                        .text("Today's date is 2024-06-01.")
                                        .cacheControl(
                                            BetaCacheControlEphemeral.builder()
                                                .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                                .build()
                                        )
                                        .addCitation(
                                            BetaCitationCharLocationParam.builder()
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
                                BetaThinkingConfigAdaptive.builder()
                                    .blockBinding(
                                        BetaThinkingBlockBinding.builder()
                                            .prefixMismatchBehavior(
                                                BetaThinkingPrefixMismatchBehavior.ERROR
                                            )
                                            .build()
                                    )
                                    .display(BetaThinkingConfigAdaptive.Display.SUMMARIZED)
                                    .build()
                            )
                            .thread(BetaThreadCreateParams.builder().build())
                            .toolChoice(
                                BetaToolChoiceAuto.builder().disableParallelToolUse(true).build()
                            )
                            .addTool(
                                BetaTool.builder()
                                    .inputSchema(
                                        BetaTool.InputSchema.builder()
                                            .properties(
                                                BetaTool.InputSchema.Properties.builder()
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
                                    .addAllowedCaller(BetaTool.AllowedCaller.DIRECT)
                                    .cacheControl(
                                        BetaCacheControlEphemeral.builder()
                                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                            .build()
                                    )
                                    .deferLoading(true)
                                    .description("Get the current weather in a given location")
                                    .eagerInputStreaming(true)
                                    .addInputExample(
                                        BetaTool.InputExample.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .type(BetaTool.Type.CUSTOM)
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
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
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
                                .billingPolicy(
                                    BetaBillingPolicy.builder().billTo(BetaBillTo.SELF).build()
                                )
                                .cacheControl(
                                    BetaCacheControlEphemeral.builder()
                                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                        .build()
                                )
                                .compaction(
                                    BetaCompactionConfig.builder()
                                        .instructions("instructions")
                                        .build()
                                )
                                .container(
                                    BetaContainerParams.builder()
                                        .id("id")
                                        .addSkill(
                                            BetaSkillParams.builder()
                                                .skillId("pdf")
                                                .type(BetaSkillParams.Type.ANTHROPIC)
                                                .version("latest")
                                                .build()
                                        )
                                        .build()
                                )
                                .contextManagement(
                                    BetaContextManagementConfig.builder()
                                        .addEdit(
                                            BetaClearToolUses20250919Edit.builder()
                                                .clearAtLeast(BetaInputTokensClearAtLeast.of(0L))
                                                .clearToolInputs(true)
                                                .addExcludeTool("string")
                                                .keep(BetaToolUsesKeep.of(0L))
                                                .inputTokensTrigger(1L)
                                                .build()
                                        )
                                        .build()
                                )
                                .diagnostics(
                                    BetaDiagnosticsParam.builder()
                                        .previousMessageId("previous_message_id")
                                        .build()
                                )
                                .fallbackCreditToken("x")
                                .fallbacksDefault()
                                .inferenceGeo("inference_geo")
                                .addMcpServer(
                                    BetaRequestMcpServerUrlDefinition.builder()
                                        .name("name")
                                        .url("url")
                                        .authorizationToken("authorization_token")
                                        .toolConfiguration(
                                            BetaRequestMcpServerToolConfiguration.builder()
                                                .addAllowedTool("string")
                                                .enabled(true)
                                                .build()
                                        )
                                        .build()
                                )
                                .metadata(
                                    BetaMetadata.builder()
                                        .userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b")
                                        .build()
                                )
                                .outputConfig(
                                    BetaOutputConfig.builder()
                                        .effort(BetaOutputConfig.Effort.LOW)
                                        .format(
                                            BetaJsonOutputFormat.of(
                                                BetaJsonOutputFormat.Schema.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                        )
                                        .taskBudget(
                                            BetaTokenTaskBudget.builder()
                                                .total(1024L)
                                                .remaining(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .outputFormat(
                                    BetaJsonOutputFormat.of(
                                        BetaJsonOutputFormat.Schema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                )
                                .resumption(BetaResumptionEnabled.builder().token("token").build())
                                .serverTimeoutMinutes(15L)
                                .serviceTier(BatchCreateParams.Request.Params.ServiceTier.AUTO)
                                .speed(BatchCreateParams.Request.Params.Speed.STANDARD)
                                .addStopSequence("string")
                                .stream(false)
                                .systemOfBetaTextBlockParams(
                                    listOf(
                                        BetaTextBlockParam.builder()
                                            .text("Today's date is 2024-06-01.")
                                            .cacheControl(
                                                BetaCacheControlEphemeral.builder()
                                                    .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                                    .build()
                                            )
                                            .addCitation(
                                                BetaCitationCharLocationParam.builder()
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
                                    BetaThinkingConfigAdaptive.builder()
                                        .blockBinding(
                                            BetaThinkingBlockBinding.builder()
                                                .prefixMismatchBehavior(
                                                    BetaThinkingPrefixMismatchBehavior.ERROR
                                                )
                                                .build()
                                        )
                                        .display(BetaThinkingConfigAdaptive.Display.SUMMARIZED)
                                        .build()
                                )
                                .thread(BetaThreadCreateParams.builder().build())
                                .toolChoice(
                                    BetaToolChoiceAuto.builder()
                                        .disableParallelToolUse(true)
                                        .build()
                                )
                                .addTool(
                                    BetaTool.builder()
                                        .inputSchema(
                                            BetaTool.InputSchema.builder()
                                                .properties(
                                                    BetaTool.InputSchema.Properties.builder()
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
                                        .addAllowedCaller(BetaTool.AllowedCaller.DIRECT)
                                        .cacheControl(
                                            BetaCacheControlEphemeral.builder()
                                                .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                                .build()
                                        )
                                        .deferLoading(true)
                                        .description("Get the current weather in a given location")
                                        .eagerInputStreaming(true)
                                        .addInputExample(
                                            BetaTool.InputExample.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .strict(true)
                                        .type(BetaTool.Type.CUSTOM)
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
                    .put("anthropic-beta", listOf("computer-use-2024-10-22").joinToString(","))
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
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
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
                                .billingPolicy(
                                    BetaBillingPolicy.builder().billTo(BetaBillTo.SELF).build()
                                )
                                .cacheControl(
                                    BetaCacheControlEphemeral.builder()
                                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                        .build()
                                )
                                .compaction(
                                    BetaCompactionConfig.builder()
                                        .instructions("instructions")
                                        .build()
                                )
                                .container(
                                    BetaContainerParams.builder()
                                        .id("id")
                                        .addSkill(
                                            BetaSkillParams.builder()
                                                .skillId("pdf")
                                                .type(BetaSkillParams.Type.ANTHROPIC)
                                                .version("latest")
                                                .build()
                                        )
                                        .build()
                                )
                                .contextManagement(
                                    BetaContextManagementConfig.builder()
                                        .addEdit(
                                            BetaClearToolUses20250919Edit.builder()
                                                .clearAtLeast(BetaInputTokensClearAtLeast.of(0L))
                                                .clearToolInputs(true)
                                                .addExcludeTool("string")
                                                .keep(BetaToolUsesKeep.of(0L))
                                                .inputTokensTrigger(1L)
                                                .build()
                                        )
                                        .build()
                                )
                                .diagnostics(
                                    BetaDiagnosticsParam.builder()
                                        .previousMessageId("previous_message_id")
                                        .build()
                                )
                                .fallbackCreditToken("x")
                                .fallbacksDefault()
                                .inferenceGeo("inference_geo")
                                .addMcpServer(
                                    BetaRequestMcpServerUrlDefinition.builder()
                                        .name("name")
                                        .url("url")
                                        .authorizationToken("authorization_token")
                                        .toolConfiguration(
                                            BetaRequestMcpServerToolConfiguration.builder()
                                                .addAllowedTool("string")
                                                .enabled(true)
                                                .build()
                                        )
                                        .build()
                                )
                                .metadata(
                                    BetaMetadata.builder()
                                        .userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b")
                                        .build()
                                )
                                .outputConfig(
                                    BetaOutputConfig.builder()
                                        .effort(BetaOutputConfig.Effort.LOW)
                                        .format(
                                            BetaJsonOutputFormat.of(
                                                BetaJsonOutputFormat.Schema.builder()
                                                    .putAdditionalProperty(
                                                        "foo",
                                                        JsonValue.from("bar"),
                                                    )
                                                    .build()
                                            )
                                        )
                                        .taskBudget(
                                            BetaTokenTaskBudget.builder()
                                                .total(1024L)
                                                .remaining(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .outputFormat(
                                    BetaJsonOutputFormat.of(
                                        BetaJsonOutputFormat.Schema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                )
                                .resumption(BetaResumptionEnabled.builder().token("token").build())
                                .serverTimeoutMinutes(15L)
                                .serviceTier(BatchCreateParams.Request.Params.ServiceTier.AUTO)
                                .speed(BatchCreateParams.Request.Params.Speed.STANDARD)
                                .addStopSequence("string")
                                .stream(false)
                                .systemOfBetaTextBlockParams(
                                    listOf(
                                        BetaTextBlockParam.builder()
                                            .text("Today's date is 2024-06-01.")
                                            .cacheControl(
                                                BetaCacheControlEphemeral.builder()
                                                    .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                                    .build()
                                            )
                                            .addCitation(
                                                BetaCitationCharLocationParam.builder()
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
                                    BetaThinkingConfigAdaptive.builder()
                                        .blockBinding(
                                            BetaThinkingBlockBinding.builder()
                                                .prefixMismatchBehavior(
                                                    BetaThinkingPrefixMismatchBehavior.ERROR
                                                )
                                                .build()
                                        )
                                        .display(BetaThinkingConfigAdaptive.Display.SUMMARIZED)
                                        .build()
                                )
                                .thread(BetaThreadCreateParams.builder().build())
                                .toolChoice(
                                    BetaToolChoiceAuto.builder()
                                        .disableParallelToolUse(true)
                                        .build()
                                )
                                .addTool(
                                    BetaTool.builder()
                                        .inputSchema(
                                            BetaTool.InputSchema.builder()
                                                .properties(
                                                    BetaTool.InputSchema.Properties.builder()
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
                                        .addAllowedCaller(BetaTool.AllowedCaller.DIRECT)
                                        .cacheControl(
                                            BetaCacheControlEphemeral.builder()
                                                .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                                .build()
                                        )
                                        .deferLoading(true)
                                        .description("Get the current weather in a given location")
                                        .eagerInputStreaming(true)
                                        .addInputExample(
                                            BetaTool.InputExample.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                        .strict(true)
                                        .type(BetaTool.Type.CUSTOM)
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
                            .billingPolicy(
                                BetaBillingPolicy.builder().billTo(BetaBillTo.SELF).build()
                            )
                            .cacheControl(
                                BetaCacheControlEphemeral.builder()
                                    .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                    .build()
                            )
                            .compaction(
                                BetaCompactionConfig.builder().instructions("instructions").build()
                            )
                            .container(
                                BetaContainerParams.builder()
                                    .id("id")
                                    .addSkill(
                                        BetaSkillParams.builder()
                                            .skillId("pdf")
                                            .type(BetaSkillParams.Type.ANTHROPIC)
                                            .version("latest")
                                            .build()
                                    )
                                    .build()
                            )
                            .contextManagement(
                                BetaContextManagementConfig.builder()
                                    .addEdit(
                                        BetaClearToolUses20250919Edit.builder()
                                            .clearAtLeast(BetaInputTokensClearAtLeast.of(0L))
                                            .clearToolInputs(true)
                                            .addExcludeTool("string")
                                            .keep(BetaToolUsesKeep.of(0L))
                                            .inputTokensTrigger(1L)
                                            .build()
                                    )
                                    .build()
                            )
                            .diagnostics(
                                BetaDiagnosticsParam.builder()
                                    .previousMessageId("previous_message_id")
                                    .build()
                            )
                            .fallbackCreditToken("x")
                            .fallbacksDefault()
                            .inferenceGeo("inference_geo")
                            .addMcpServer(
                                BetaRequestMcpServerUrlDefinition.builder()
                                    .name("name")
                                    .url("url")
                                    .authorizationToken("authorization_token")
                                    .toolConfiguration(
                                        BetaRequestMcpServerToolConfiguration.builder()
                                            .addAllowedTool("string")
                                            .enabled(true)
                                            .build()
                                    )
                                    .build()
                            )
                            .metadata(
                                BetaMetadata.builder()
                                    .userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b")
                                    .build()
                            )
                            .outputConfig(
                                BetaOutputConfig.builder()
                                    .effort(BetaOutputConfig.Effort.LOW)
                                    .format(
                                        BetaJsonOutputFormat.of(
                                            BetaJsonOutputFormat.Schema.builder()
                                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                                .build()
                                        )
                                    )
                                    .taskBudget(
                                        BetaTokenTaskBudget.builder()
                                            .total(1024L)
                                            .remaining(0L)
                                            .build()
                                    )
                                    .build()
                            )
                            .outputFormat(
                                BetaJsonOutputFormat.of(
                                    BetaJsonOutputFormat.Schema.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                            )
                            .resumption(BetaResumptionEnabled.builder().token("token").build())
                            .serverTimeoutMinutes(15L)
                            .serviceTier(BatchCreateParams.Request.Params.ServiceTier.AUTO)
                            .speed(BatchCreateParams.Request.Params.Speed.STANDARD)
                            .addStopSequence("string")
                            .stream(false)
                            .systemOfBetaTextBlockParams(
                                listOf(
                                    BetaTextBlockParam.builder()
                                        .text("Today's date is 2024-06-01.")
                                        .cacheControl(
                                            BetaCacheControlEphemeral.builder()
                                                .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                                .build()
                                        )
                                        .addCitation(
                                            BetaCitationCharLocationParam.builder()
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
                                BetaThinkingConfigAdaptive.builder()
                                    .blockBinding(
                                        BetaThinkingBlockBinding.builder()
                                            .prefixMismatchBehavior(
                                                BetaThinkingPrefixMismatchBehavior.ERROR
                                            )
                                            .build()
                                    )
                                    .display(BetaThinkingConfigAdaptive.Display.SUMMARIZED)
                                    .build()
                            )
                            .thread(BetaThreadCreateParams.builder().build())
                            .toolChoice(
                                BetaToolChoiceAuto.builder().disableParallelToolUse(true).build()
                            )
                            .addTool(
                                BetaTool.builder()
                                    .inputSchema(
                                        BetaTool.InputSchema.builder()
                                            .properties(
                                                BetaTool.InputSchema.Properties.builder()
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
                                    .addAllowedCaller(BetaTool.AllowedCaller.DIRECT)
                                    .cacheControl(
                                        BetaCacheControlEphemeral.builder()
                                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                                            .build()
                                    )
                                    .deferLoading(true)
                                    .description("Get the current weather in a given location")
                                    .eagerInputStreaming(true)
                                    .addInputExample(
                                        BetaTool.InputExample.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .strict(true)
                                    .type(BetaTool.Type.CUSTOM)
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

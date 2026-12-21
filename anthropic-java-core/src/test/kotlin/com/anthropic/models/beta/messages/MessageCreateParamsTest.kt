package com.anthropic.models.beta.messages

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.messages.Model
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessageCreateParamsTest {

    @Test
    fun create() {
        MessageCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .userProfileId("anthropic-user-profile-id")
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .maxTokens(1024L)
            .addUserMessage("Hello, world")
            .model(Model.CLAUDE_OPUS_5_5)
            .billingPolicy(BetaBillingPolicy.builder().billTo(BetaBillTo.SELF).build())
            .cacheControl(
                BetaCacheControlEphemeral.builder()
                    .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                    .build()
            )
            .compaction(BetaCompactionConfig.builder().instructions("instructions").build())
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
                BetaDiagnosticsParam.builder().previousMessageId("previous_message_id").build()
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
            .metadata(BetaMetadata.builder().userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b").build())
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
                    .taskBudget(BetaTokenTaskBudget.builder().total(1024L).remaining(0L).build())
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
            .serviceTier(MessageCreateParams.ServiceTier.AUTO)
            .speed(MessageCreateParams.Speed.STANDARD)
            .addStopSequence("string")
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
                            .prefixMismatchBehavior(BetaThinkingPrefixMismatchBehavior.ERROR)
                            .build()
                    )
                    .display(BetaThinkingConfigAdaptive.Display.SUMMARIZED)
                    .build()
            )
            .thread(BetaThreadCreateParams.builder().build())
            .toolChoice(BetaToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
    }

    @Test
    fun headers() {
        val params =
            MessageCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .userProfileId("anthropic-user-profile-id")
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .maxTokens(1024L)
                .addUserMessage("Hello, world")
                .model(Model.CLAUDE_OPUS_5_5)
                .billingPolicy(BetaBillingPolicy.builder().billTo(BetaBillTo.SELF).build())
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .compaction(BetaCompactionConfig.builder().instructions("instructions").build())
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
                    BetaDiagnosticsParam.builder().previousMessageId("previous_message_id").build()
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
                    BetaMetadata.builder().userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b").build()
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
                            BetaTokenTaskBudget.builder().total(1024L).remaining(0L).build()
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
                .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                .speed(MessageCreateParams.Speed.STANDARD)
                .addStopSequence("string")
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
                                .prefixMismatchBehavior(BetaThinkingPrefixMismatchBehavior.ERROR)
                                .build()
                        )
                        .display(BetaThinkingConfigAdaptive.Display.SUMMARIZED)
                        .build()
                )
                .thread(BetaThreadCreateParams.builder().build())
                .toolChoice(BetaToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            MessageCreateParams.builder()
                .maxTokens(1024L)
                .addUserMessage("Hello, world")
                .model(Model.CLAUDE_OPUS_5_5)
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            MessageCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .userProfileId("anthropic-user-profile-id")
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .maxTokens(1024L)
                .addUserMessage("Hello, world")
                .model(Model.CLAUDE_OPUS_5_5)
                .billingPolicy(BetaBillingPolicy.builder().billTo(BetaBillTo.SELF).build())
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .compaction(BetaCompactionConfig.builder().instructions("instructions").build())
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
                    BetaDiagnosticsParam.builder().previousMessageId("previous_message_id").build()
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
                    BetaMetadata.builder().userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b").build()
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
                            BetaTokenTaskBudget.builder().total(1024L).remaining(0L).build()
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
                .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                .speed(MessageCreateParams.Speed.STANDARD)
                .addStopSequence("string")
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
                                .prefixMismatchBehavior(BetaThinkingPrefixMismatchBehavior.ERROR)
                                .build()
                        )
                        .display(BetaThinkingConfigAdaptive.Display.SUMMARIZED)
                        .build()
                )
                .thread(BetaThreadCreateParams.builder().build())
                .toolChoice(BetaToolChoiceAuto.builder().disableParallelToolUse(true).build())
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

        val body = params._body()

        assertThat(body.maxTokens()).isEqualTo(1024L)
        assertThat(body.messages())
            .containsExactly(
                BetaMessageParam.ofUser(
                    BetaUserMessageParam.builder().content("Hello, world").build()
                )
            )
        assertThat(body.model()).isEqualTo(Model.CLAUDE_OPUS_5_5)
        assertThat(body.billingPolicy())
            .contains(BetaBillingPolicy.builder().billTo(BetaBillTo.SELF).build())
        assertThat(body.cacheControl())
            .contains(
                BetaCacheControlEphemeral.builder()
                    .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                    .build()
            )
        assertThat(body.compaction())
            .contains(BetaCompactionConfig.builder().instructions("instructions").build())
        assertThat(body.container())
            .contains(
                MessageCreateParams.Container.ofBetaContainerParams(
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
            )
        assertThat(body.contextManagement())
            .contains(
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
        assertThat(body.diagnostics())
            .contains(
                BetaDiagnosticsParam.builder().previousMessageId("previous_message_id").build()
            )
        assertThat(body.fallbackCreditToken())
            .contains(MessageCreateParams.FallbackCreditToken.ofString("x"))
        assertThat(body.fallbacks()).contains(BetaFallbacksParam.ofDefault())
        assertThat(body.inferenceGeo()).contains("inference_geo")
        assertThat(body.mcpServers().getOrNull())
            .containsExactly(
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
        assertThat(body.metadata())
            .contains(BetaMetadata.builder().userId("13803d75-b4b5-4c3e-b2a2-6f21399b021b").build())
        assertThat(body.outputConfig())
            .contains(
                BetaOutputConfig.builder()
                    .effort(BetaOutputConfig.Effort.LOW)
                    .format(
                        BetaJsonOutputFormat.of(
                            BetaJsonOutputFormat.Schema.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                    )
                    .taskBudget(BetaTokenTaskBudget.builder().total(1024L).remaining(0L).build())
                    .build()
            )
        assertThat(body.outputFormat())
            .contains(
                BetaJsonOutputFormat.of(
                    BetaJsonOutputFormat.Schema.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
            )
        assertThat(body.resumption())
            .contains(
                BetaResumptionParam.ofEnabled(
                    BetaResumptionEnabled.builder().token("token").build()
                )
            )
        assertThat(body.serverTimeoutMinutes()).contains(15L)
        assertThat(body.serviceTier()).contains(MessageCreateParams.ServiceTier.AUTO)
        assertThat(body.speed()).contains(MessageCreateParams.Speed.STANDARD)
        assertThat(body.stopSequences().getOrNull()).containsExactly("string")
        assertThat(body.system())
            .contains(
                MessageCreateParams.System.ofBetaTextBlockParams(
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
            )
        assertThat(body.thinking())
            .contains(
                BetaThinkingConfigParam.ofAdaptive(
                    BetaThinkingConfigAdaptive.builder()
                        .blockBinding(
                            BetaThinkingBlockBinding.builder()
                                .prefixMismatchBehavior(BetaThinkingPrefixMismatchBehavior.ERROR)
                                .build()
                        )
                        .display(BetaThinkingConfigAdaptive.Display.SUMMARIZED)
                        .build()
                )
            )
        assertThat(body.thread())
            .contains(BetaMessageThreadParam.ofCreate(BetaThreadCreateParams.builder().build()))
        assertThat(body.toolChoice())
            .contains(
                BetaToolChoice.ofAuto(
                    BetaToolChoiceAuto.builder().disableParallelToolUse(true).build()
                )
            )
        assertThat(body.tools().getOrNull())
            .containsExactly(
                BetaToolUnion.ofBetaTool(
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
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            MessageCreateParams.builder()
                .maxTokens(1024L)
                .addUserMessage("Hello, world")
                .model(Model.CLAUDE_OPUS_5_5)
                .build()

        val body = params._body()

        assertThat(body.maxTokens()).isEqualTo(1024L)
        assertThat(body.messages())
            .containsExactly(
                BetaMessageParam.ofUser(
                    BetaUserMessageParam.builder().content("Hello, world").build()
                )
            )
        assertThat(body.model()).isEqualTo(Model.CLAUDE_OPUS_5_5)
    }
}

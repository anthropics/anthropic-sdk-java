package com.anthropic.services

import com.anthropic.client.AnthropicClient
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.LogLevel
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.Interceptor
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.BadRequestException
import com.anthropic.errors.ClientClosedRequestException
import com.anthropic.errors.ConflictException
import com.anthropic.errors.ContentTooLargeException
import com.anthropic.errors.GatewayTimeoutException
import com.anthropic.errors.InternalServerException
import com.anthropic.errors.NotFoundException
import com.anthropic.errors.NotImplementedException
import com.anthropic.errors.OverloadedException
import com.anthropic.errors.PaymentRequiredException
import com.anthropic.errors.PermissionDeniedException
import com.anthropic.errors.PreconditionFailedException
import com.anthropic.errors.RateLimitException
import com.anthropic.errors.RequestHeaderFieldsTooLargeException
import com.anthropic.errors.RequestTimeoutException
import com.anthropic.errors.ServiceUnavailableException
import com.anthropic.errors.SseException
import com.anthropic.errors.UnauthorizedException
import com.anthropic.errors.UnexpectedStatusCodeException
import com.anthropic.errors.UnprocessableEntityException
import com.anthropic.models.ErrorType
import com.anthropic.models.messages.CacheControlEphemeral
import com.anthropic.models.messages.CitationCharLocationParam
import com.anthropic.models.messages.ContainerParams
import com.anthropic.models.messages.DiagnosticsParam
import com.anthropic.models.messages.JsonOutputFormat
import com.anthropic.models.messages.MessageCreateParams
import com.anthropic.models.messages.Metadata
import com.anthropic.models.messages.Model
import com.anthropic.models.messages.OutputConfig
import com.anthropic.models.messages.SkillParams
import com.anthropic.models.messages.TextBlockParam
import com.anthropic.models.messages.ThinkingConfigAdaptive
import com.anthropic.models.messages.Tool
import com.anthropic.models.messages.ToolChoiceAuto
import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.post
import com.github.tomakehurst.wiremock.client.WireMock.status
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import java.util.concurrent.CompletionException
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.entry
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.api.parallel.Resources
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class ErrorHandlingTest {

    companion object {

        private val ERROR_JSON: JsonValue = JsonValue.from(mapOf("errorProperty" to "42"))

        private val ERROR_JSON_BYTES: ByteArray = jsonMapper().writeValueAsBytes(ERROR_JSON)

        private const val HEADER_NAME: String = "Error-Header"

        private const val HEADER_VALUE: String = "42"

        private const val NOT_JSON: String = "Not JSON"
    }

    private lateinit var client: AnthropicClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        client =
            AnthropicOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .maxRetries(0)
                .apiKey("my-anthropic-api-key")
                .build()
    }

    @Test
    fun messagesCreate400() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(400).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<BadRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(400)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate400WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(400).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<BadRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(400)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate401() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(401).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnauthorizedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(401)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate401WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(401).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnauthorizedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(401)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate402() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(402).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PaymentRequiredException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(402)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate402WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(402).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PaymentRequiredException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(402)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate403() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(403).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PermissionDeniedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(403)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate403WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(403).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PermissionDeniedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(403)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate404() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(404).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<NotFoundException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(404)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate404WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(404).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<NotFoundException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(404)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate408() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(408).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RequestTimeoutException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(408)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate408WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(408).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RequestTimeoutException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(408)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate409() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(409).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<ConflictException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(409)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate409WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(409).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<ConflictException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(409)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate412() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(412).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PreconditionFailedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(412)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate412WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(412).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PreconditionFailedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(412)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate413() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(413).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<ContentTooLargeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(413)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate413WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(413).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<ContentTooLargeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(413)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate422() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(422).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnprocessableEntityException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(422)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate422WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(422).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnprocessableEntityException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(422)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate429() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(429).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RateLimitException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(429)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate429WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(429).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RateLimitException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(429)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate431() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(431).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RequestHeaderFieldsTooLargeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(431)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate431WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(431).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RequestHeaderFieldsTooLargeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(431)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate499() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(499).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<ClientClosedRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(499)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate499WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(499).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<ClientClosedRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(499)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate501() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(501).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<NotImplementedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(501)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate501WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(501).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<NotImplementedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(501)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate503() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(503).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<ServiceUnavailableException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(503)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate503WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(503).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<ServiceUnavailableException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(503)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate504() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(504).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<GatewayTimeoutException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(504)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate504WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(504).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<GatewayTimeoutException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(504)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate529() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(529).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<OverloadedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(529)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate529WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(529).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<OverloadedException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(529)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate500() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(500).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<InternalServerException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(500)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate500WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(500).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<InternalServerException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(500)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate999() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(999).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnexpectedStatusCodeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(999)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun messagesCreate999WithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(999).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnexpectedStatusCodeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.statusCode()).isEqualTo(999)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    enum class ErrorMessageTestCase(
        val body: String,
        val headers: Map<String, String>,
        val message: String,
    ) {
        MESSAGE(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":{\"error_code\":\"example_error_code_in_body\",\"retry_after\":3},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"}",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 Something went wrong. (error_code: example_error_code_in_body, request_id: example_request_id_in_header, path: /v1/messages, type: example_type_in_body)\n\n{\n  \"error_code\": \"example_error_code_in_body\",\n  \"retry_after\": 3\n}",
        ),
        MESSAGE_ALONE(
            "{\"error\":{\"message\":\"Something went wrong.\"}}",
            mapOf(),
            "400 Something went wrong. (path: /v1/messages)",
        ),
        MESSAGE_WITH_VALUES_ONLY_IN_THE_BODY(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":{\"error_code\":\"example_error_code_in_body\"},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"}",
            mapOf(),
            "400 Something went wrong. (error_code: example_error_code_in_body, request_id: example_request_id_in_body, path: /v1/messages, type: example_type_in_body)",
        ),
        MESSAGE_WITH_VALUES_ONLY_IN_HEADERS(
            "{\"error\":{\"message\":\"Something went wrong.\"}}",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 Something went wrong. (request_id: example_request_id_in_header, path: /v1/messages)",
        ),
        MESSAGE_WITH_VALUES_THAT_ARE_NUMBERS(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":{\"error_code\":5},\"type\":5},\"request_id\":5}",
            mapOf(),
            "400 Something went wrong. (path: /v1/messages)",
        ),
        MESSAGE_WITH_EMPTY_VALUES(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":{\"error_code\":\"\"},\"type\":\"\"},\"request_id\":\"\"}",
            mapOf(),
            "400 Something went wrong. (path: /v1/messages)",
        ),
        MESSAGE_THAT_IS_A_NUMBER(
            "{\"error\":{\"message\":5,\"details\":{\"error_code\":\"example_error_code_in_body\",\"retry_after\":3},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"}",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 {\"error\":{\"message\":5,\"details\":{\"error_code\":\"example_error_code_in_body\",\"retry_after\":3},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"} (error_code: example_error_code_in_body, request_id: example_request_id_in_header, path: /v1/messages, type: example_type_in_body)",
        ),
        EMPTY_MESSAGE(
            "{\"error\":{\"message\":\"\",\"details\":{\"error_code\":\"example_error_code_in_body\"},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"}",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 {\"error\":{\"message\":\"\",\"details\":{\"error_code\":\"example_error_code_in_body\"},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"} (error_code: example_error_code_in_body, request_id: example_request_id_in_header, path: /v1/messages, type: example_type_in_body)",
        ),
        DETAILS_WITH_THE_CODE_LAST(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":{\"retry_after\":3,\"error_code\":\"example_error_code_in_body\"},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"}",
            mapOf(),
            "400 Something went wrong. (error_code: example_error_code_in_body, request_id: example_request_id_in_body, path: /v1/messages, type: example_type_in_body)\n\n{\n  \"retry_after\": 3,\n  \"error_code\": \"example_error_code_in_body\"\n}",
        ),
        DETAILS_WITH_NESTED_VALUES(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":{\"error_code\":\"example_error_code_in_body\",\"docs\":\"https://example.com/docs?a=1&b=2\",\"limits\":[{\"max\":3,\"strict\":true},null]},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"}",
            mapOf(),
            "400 Something went wrong. (error_code: example_error_code_in_body, request_id: example_request_id_in_body, path: /v1/messages, type: example_type_in_body)\n\n{\n  \"error_code\": \"example_error_code_in_body\",\n  \"docs\": \"https://example.com/docs?a=1&b=2\",\n  \"limits\": [\n    {\n      \"max\": 3,\n      \"strict\": true\n    },\n    null\n  ]\n}",
        ),
        DETAILS_WITHOUT_THE_CODE(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":{\"retry_after\":3}}}",
            mapOf(),
            "400 Something went wrong. (path: /v1/messages)\n\n{\n  \"retry_after\": 3\n}",
        ),
        EMPTY_DETAILS(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":{}}}",
            mapOf(),
            "400 Something went wrong. (path: /v1/messages)",
        ),
        DETAILS_THAT_ARE_NULL(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":null}}",
            mapOf(),
            "400 Something went wrong. (path: /v1/messages)",
        ),
        DETAILS_THAT_ARE_A_STRING(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":\"oops\"}}",
            mapOf(),
            "400 Something went wrong. (path: /v1/messages)\n\n\"oops\"",
        ),
        DETAILS_THAT_ARE_AN_ARRAY(
            "{\"error\":{\"message\":\"Something went wrong.\",\"details\":[{\"@type\":\"type.googleapis.com/google.rpc.ErrorInfo\",\"reason\":\"IAM_PERMISSION_DENIED\"}]}}",
            mapOf(),
            "400 Something went wrong. (path: /v1/messages)\n\n[\n  {\n    \"@type\": \"type.googleapis.com/google.rpc.ErrorInfo\",\n    \"reason\": \"IAM_PERMISSION_DENIED\"\n  }\n]",
        ),
        ARRAY_OF_ERRORS(
            "[{\"error\":{\"message\":\"Something went wrong.\"}}]",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 [{\"error\":{\"message\":\"Something went wrong.\"}}] (request_id: example_request_id_in_header, path: /v1/messages)",
        ),
        TOP_LEVEL_MESSAGE(
            "{\"message\":\"Something went wrong.\"}",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 {\"message\":\"Something went wrong.\"} (request_id: example_request_id_in_header, path: /v1/messages)",
        ),
        CAPITALIZED_MESSAGE(
            "{\"Message\":\"Something went wrong.\"}",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 {\"Message\":\"Something went wrong.\"} (request_id: example_request_id_in_header, path: /v1/messages)",
        ),
        PLAIN_TEXT(
            "Something went wrong.",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 Something went wrong. (request_id: example_request_id_in_header, path: /v1/messages)",
        ),
        JSON_NULL(
            "null",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 null (request_id: example_request_id_in_header, path: /v1/messages)",
        ),
        EMPTY_BODY(
            "",
            mapOf("request-id" to "example_request_id_in_header"),
            "400 status code (no body) (request_id: example_request_id_in_header, path: /v1/messages)",
        ),
    }

    @ParameterizedTest
    @EnumSource
    fun messagesCreateMessage(testCase: ErrorMessageTestCase) {
        val messageService = client.messages().withOptions { it.putQueryParam("query", "value") }
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(400).withBody(testCase.body).apply {
                        testCase.headers.forEach { (name, value) -> withHeader(name, value) }
                    }
                )
        )

        val e =
            assertThrows<BadRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e).hasMessage(testCase.message)
        assertThat(e.toBuilder().build()).hasMessage(testCase.message)
    }

    @Test
    fun messagesCreateMessageWithSpaceInBaseUrl(wmRuntimeInfo: WireMockRuntimeInfo) {
        val messageService =
            client.messages().withOptions { it.baseUrl(wmRuntimeInfo.httpBaseUrl + "/a b") }
        stubFor(post(anyUrl()).willReturn(status(400)))

        val e =
            assertThrows<BadRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e).hasMessage("400 status code (no body) (path: /a%20b/v1/messages)")
    }

    @Test
    fun messagesCreateMessageWithWrappedResponseAndSpaceInBaseUrl(
        wmRuntimeInfo: WireMockRuntimeInfo
    ) {
        val messageService =
            client.messages().withOptions {
                it.baseUrl(wmRuntimeInfo.httpBaseUrl + "/a b")
                    .addInterceptor(
                        Interceptor.syncOnly { client, request, options ->
                            object : HttpResponse by client.execute(request, options) {}
                        }
                    )
            }
        stubFor(post(anyUrl()).willReturn(status(400)))

        val e =
            assertThrows<BadRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e).hasMessage("400 status code (no body) (path: /a b/v1/messages)")
    }

    @Test
    fun messagesCreateMessageWithWrappedResponseAndUnparseableBaseUrl(
        wmRuntimeInfo: WireMockRuntimeInfo
    ) {
        val messageService =
            client.messages().withOptions {
                it.baseUrl("unix:///tmp/example.sock")
                    .addInterceptor(
                        Interceptor.syncOnly { client, request, options ->
                            val sent =
                                request.toBuilder().baseUrl(wmRuntimeInfo.httpBaseUrl).build()
                            object : HttpResponse by client.execute(sent, options) {}
                        }
                    )
            }
        stubFor(post(anyUrl()).willReturn(status(400)))

        val e =
            assertThrows<BadRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e).hasMessage("400 status code (no body)")
    }

    @Test
    fun messagesCreateMessageAsync() {
        val messageServiceAsync = client.async().messages()
        stubFor(post(anyUrl()).willReturn(status(400)))

        val e =
            assertThrows<CompletionException> {
                messageServiceAsync
                    .create(
                        MessageCreateParams.builder()
                            .userProfileId("anthropic-user-profile-id")
                            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                            .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                            .speed(MessageCreateParams.Speed.STANDARD)
                            .addStopSequence("string")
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
                    .join()
            }

        assertThat(e.cause).hasMessage("400 status code (no body) (path: /v1/messages)")
    }

    @Test
    fun messageWithoutRequest() {
        val built =
            BadRequestException.builder()
                .headers(Headers.builder().build())
                .body(JsonMissing.of())
                .build()
        val subclass = object : BadRequestException(built.headers(), built.body(), null) {}

        assertThat(built).hasMessage("400 status code (no body)")
        assertThat(subclass).hasMessage("400 status code (no body)")
    }

    @Test
    fun messagesCreateStreamingErrorEventMessage() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(200)
                        .withHeader("request-id", "example_request_id_in_header")
                        .withBody(
                            "event: error\ndata: {\"error\":{\"message\":\"Something went wrong.\",\"details\":{\"error_code\":\"example_error_code_in_body\",\"retry_after\":3},\"type\":\"example_type_in_body\"},\"request_id\":\"example_request_id_in_body\"}\n\n"
                        )
                )
        )

        val e =
            assertThrows<SseException> {
                messageService
                    .createStreaming(
                        MessageCreateParams.builder()
                            .userProfileId("anthropic-user-profile-id")
                            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                            .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                            .speed(MessageCreateParams.Speed.STANDARD)
                            .addStopSequence("string")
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
                    .use { it.stream().forEach {} }
            }

        assertThat(e)
            .hasMessage(
                "Something went wrong. (error_code: example_error_code_in_body, request_id: example_request_id_in_header, path: /v1/messages, type: example_type_in_body)\n\n{\n  \"error_code\": \"example_error_code_in_body\",\n  \"retry_after\": 3\n}"
            )
    }

    enum class ChangedPathTestCase(val logLevel: LogLevel) {
        OFF(LogLevel.OFF),
        DEBUG(LogLevel.DEBUG),
    }

    @ParameterizedTest
    @EnumSource
    @ResourceLock(Resources.SYSTEM_ERR)
    fun messagesCreateMessageWithChangedPath(testCase: ChangedPathTestCase) {
        val messageService =
            client.messages().withOptions {
                it.addInterceptor(
                        Interceptor.syncOnly { client, request, options ->
                            client.execute(
                                request.toBuilder().addPathSegment("sent").build(),
                                options,
                            )
                        }
                    )
                    .logLevel(testCase.logLevel)
            }
        stubFor(post(anyUrl()).willReturn(status(400)))

        val e =
            assertThrows<BadRequestException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e).hasMessage("400 status code (no body) (path: /v1/messages/sent)")
    }

    @Test
    fun messagesCreateMessageWithChangedPathAsync() {
        val messageServiceAsync =
            client.async().messages().withOptions {
                it.addInterceptor(
                    Interceptor.asyncOnly { client, request, options ->
                        client.executeAsync(
                            request.toBuilder().addPathSegment("sent").build(),
                            options,
                        )
                    }
                )
            }
        stubFor(post(anyUrl()).willReturn(status(400)))

        val e =
            assertThrows<CompletionException> {
                messageServiceAsync
                    .create(
                        MessageCreateParams.builder()
                            .userProfileId("anthropic-user-profile-id")
                            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                            .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                            .speed(MessageCreateParams.Speed.STANDARD)
                            .addStopSequence("string")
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
                    .join()
            }

        assertThat(e.cause).hasMessage("400 status code (no body) (path: /v1/messages/sent)")
    }

    @Test
    fun messagesCreateStreamingErrorEventMessageWithChangedPath() {
        val messageService =
            client.messages().withOptions {
                it.addInterceptor(
                    Interceptor.syncOnly { client, request, options ->
                        client.execute(request.toBuilder().addPathSegment("sent").build(), options)
                    }
                )
            }
        stubFor(post(anyUrl()).willReturn(ok("event: error\ndata: {}\n\n")))

        val e =
            assertThrows<SseException> {
                messageService
                    .createStreaming(
                        MessageCreateParams.builder()
                            .userProfileId("anthropic-user-profile-id")
                            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                            .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                            .speed(MessageCreateParams.Speed.STANDARD)
                            .addStopSequence("string")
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
                    .use { it.stream().forEach {} }
            }

        assertThat(e).hasMessage("{} (path: /v1/messages/sent)")
    }

    @Test
    fun messagesCreateStreamingErrorEventMessageWithChangedPathAsync() {
        val messageServiceAsync =
            client.async().messages().withOptions {
                it.addInterceptor(
                    Interceptor.asyncOnly { client, request, options ->
                        client.executeAsync(
                            request.toBuilder().addPathSegment("sent").build(),
                            options,
                        )
                    }
                )
            }
        stubFor(post(anyUrl()).willReturn(ok("event: error\ndata: {}\n\n")))

        val e =
            assertThrows<CompletionException> {
                messageServiceAsync
                    .createStreaming(
                        MessageCreateParams.builder()
                            .userProfileId("anthropic-user-profile-id")
                            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                            .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                            .speed(MessageCreateParams.Speed.STANDARD)
                            .addStopSequence("string")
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
                    .subscribe {}
                    .onCompleteFuture()
                    .join()
            }

        assertThat(e.cause).hasMessage("{} (path: /v1/messages/sent)")
    }

    @Test
    fun messagesCreateNonJsonBody() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(status(413).withHeader(HEADER_NAME, HEADER_VALUE).withBody(NOT_JSON))
        )

        val e =
            assertThrows<ContentTooLargeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.body()).isEqualTo(JsonValue.from(NOT_JSON))
        assertThat(e).hasMessage("413 $NOT_JSON (path: /v1/messages)")
    }

    @Test
    fun messagesCreateNonJsonBodyWithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(status(413).withHeader(HEADER_NAME, HEADER_VALUE).withBody(NOT_JSON))
        )

        val e =
            assertThrows<ContentTooLargeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.body()).isEqualTo(JsonValue.from(NOT_JSON))
        assertThat(e).hasMessage("413 $NOT_JSON (path: /v1/messages)")
    }

    @Test
    fun messagesCreateEmptyBody() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(status(413).withHeader(HEADER_NAME, HEADER_VALUE).withBody(""))
        )

        val e =
            assertThrows<ContentTooLargeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.body()).isEqualTo(JsonMissing.of())
        assertThat(e).hasMessage("413 status code (no body) (path: /v1/messages)")
    }

    @Test
    fun messagesCreateEmptyBodyWithRawResponse() {
        val messageService = client.messages().withRawResponse()
        stubFor(
            post(anyUrl())
                .willReturn(status(413).withHeader(HEADER_NAME, HEADER_VALUE).withBody(""))
        )

        val e =
            assertThrows<ContentTooLargeException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e.body()).isEqualTo(JsonMissing.of())
        assertThat(e).hasMessage("413 status code (no body) (path: /v1/messages)")
    }

    @Test
    fun messagesCreateInvalidJsonBody() {
        val messageService = client.messages()
        stubFor(
            post(anyUrl())
                .willReturn(status(200).withHeader(HEADER_NAME, HEADER_VALUE).withBody(NOT_JSON))
        )

        val e =
            assertThrows<AnthropicException> {
                messageService.create(
                    MessageCreateParams.builder()
                        .userProfileId("anthropic-user-profile-id")
                        .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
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
                        .serviceTier(MessageCreateParams.ServiceTier.AUTO)
                        .speed(MessageCreateParams.Speed.STANDARD)
                        .addStopSequence("string")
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
                        .toolChoice(ToolChoiceAuto.builder().disableParallelToolUse(true).build())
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
            }

        assertThat(e).hasMessage("Error reading response")
    }

    @Test
    fun messagesCreate400ErrorType() {
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody(
                            """{"type":"error","error":{"type":"invalid_request_error","message":"Bad request"}}"""
                        )
                )
        )

        val e =
            assertThrows<BadRequestException> {
                client
                    .messages()
                    .create(
                        MessageCreateParams.builder()
                            .maxTokens(1024L)
                            .addUserMessage("Hello")
                            .model(Model.CLAUDE_OPUS_4_6)
                            .build()
                    )
            }

        assertThat(e.statusCode()).isEqualTo(400)
        assertThat(e.errorType()).contains(ErrorType.INVALID_REQUEST_ERROR)
    }

    @Test
    fun messagesCreateStreamingMidStreamErrorHasErrorType() {
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(200)
                        .withHeader("Content-Type", "text/event-stream")
                        .withBody(
                            buildString {
                                append("event: error\n")
                                append(
                                    """data: {"type":"error","error":{"type":"overloaded_error","message":"Overloaded"}}"""
                                )
                                append("\n\n")
                            }
                        )
                )
        )

        val e =
            assertThrows<SseException> {
                client
                    .messages()
                    .createStreaming(
                        MessageCreateParams.builder()
                            .maxTokens(1024L)
                            .addUserMessage("Hello")
                            .model(Model.CLAUDE_OPUS_4_6)
                            .build()
                    )
                    .use { it.stream().forEach {} }
            }

        assertThat(e.statusCode()).isEqualTo(200)
        assertThat(e.errorType()).contains(ErrorType.OVERLOADED_ERROR)
    }

    @Test
    fun errorTypeEmptyWhenNoTypeField() {
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<BadRequestException> {
                client
                    .messages()
                    .create(
                        MessageCreateParams.builder()
                            .maxTokens(1024L)
                            .addUserMessage("Hello")
                            .model(Model.CLAUDE_OPUS_4_6)
                            .build()
                    )
            }

        assertThat(e.errorType()).isEmpty
    }

    @Test
    fun errorTypeEmptyWhenBodyIsNotJson() {
        stubFor(
            post(anyUrl())
                .willReturn(
                    status(400).withHeader("Content-Type", "text/plain").withBody("Not JSON")
                )
        )

        val e =
            assertThrows<BadRequestException> {
                client
                    .messages()
                    .create(
                        MessageCreateParams.builder()
                            .maxTokens(1024L)
                            .addUserMessage("Hello")
                            .model(Model.CLAUDE_OPUS_4_6)
                            .build()
                    )
            }

        assertThat(e.errorType()).isEmpty
    }

    private fun Headers.toMap(): Map<String, List<String>> =
        mutableMapOf<String, List<String>>().also { map ->
            names().forEach { map[it] = values(it) }
        }
}

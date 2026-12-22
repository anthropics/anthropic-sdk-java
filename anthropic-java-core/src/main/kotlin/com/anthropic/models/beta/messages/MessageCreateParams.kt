package com.anthropic.models.beta.messages

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonSchemaLocalValidation
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.allMaxBy
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.opentelemetry.putField
import com.anthropic.core.opentelemetry.putHeader
import com.anthropic.core.opentelemetry.putSums
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.helpers.BetaRunnableTool
import com.anthropic.helpers.McpBetaTool
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.messages.Model
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import io.opentelemetry.api.common.AttributeKey
import io.opentelemetry.api.common.Attributes
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Send a structured list of input messages with text and/or image content, and the model will
 * generate the next message in the conversation.
 *
 * The Messages API can be used for either single queries or stateless multi-turn conversations.
 *
 * Learn more about the Messages API in our
 * [user guide](https://platform.claude.com/docs/en/get-started)
 */
class MessageCreateParams
private constructor(
    private val runnableTools: List<BetaRunnableTool>,
    private val betas: List<AnthropicBeta>?,
    private val userProfileId: String?,
    private val workspaceId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    @JvmSynthetic internal fun runnableTools(): List<BetaRunnableTool> = runnableTools

    /** Optional header to specify the beta version(s) you want to use. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * The user profile ID to attribute this request to. Use when acting on behalf of a party other
     * than your organization.
     */
    fun userProfileId(): Optional<String> = Optional.ofNullable(userProfileId)

    /**
     * Optional header to select the Workspace for this request. The value is a Workspace ID (for
     * example, `wrkspc_011CZkZaBF1tNoB5wlCeusgy`).
     *
     * Only needed for credentials that can act on more than one Workspace. A credential that
     * belongs to a specific Workspace may omit it; if sent, it must match that Workspace.
     */
    fun workspaceId(): Optional<String> = Optional.ofNullable(workspaceId)

    /**
     * The maximum number of tokens to generate before stopping.
     *
     * Note that our models may stop _before_ reaching this maximum. The limit applies to each call
     * to the requested model. A request that uses server tools can call the model more than once,
     * so `usage.output_tokens` can exceed `max_tokens`.
     *
     * Set to `0` to populate the
     * [prompt cache](https://platform.claude.com/docs/en/build-with-claude/prompt-caching#pre-warming-the-cache)
     * without generating a response.
     *
     * Different models have different maximum values for this parameter. See
     * [models](https://platform.claude.com/docs/en/about-claude/models/overview) for details.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun maxTokens(): Long = body.maxTokens()

    /**
     * Input messages.
     *
     * Our models are trained to operate on alternating `user` and `assistant` conversational turns.
     * When creating a new `Message`, you specify the prior conversational turns with the `messages`
     * parameter, and the model then generates the next `Message` in the conversation. Consecutive
     * `user` or `assistant` turns in your request will be combined into a single turn.
     *
     * Each input message must be an object with a `role` and `content`. You can specify a single
     * `user`-role message, or you can include multiple `user` and `assistant` messages.
     *
     * If the final message uses the `assistant` role, the response content will continue
     * immediately from the content in that message. This can be used to constrain part of the
     * model's response. This is called prefill. On models that don't support prefill, creating a
     * message that ends with a partial `assistant` response returns a 400 error. See
     * [Prefill not supported](https://platform.claude.com/docs/en/api/errors#prefill-not-supported).
     *
     * Example with a single `user` message:
     * ```json
     * [{"role": "user", "content": "Hello, Claude"}]
     * ```
     *
     * Example with multiple conversational turns:
     * ```json
     * [
     *   {"role": "user", "content": "Hello there."},
     *   {"role": "assistant", "content": "Hi, I'm Claude. How can I help you?"},
     *   {"role": "user", "content": "Can you explain LLMs in plain English?"},
     * ]
     * ```
     *
     * Example with a partially-filled response from Claude, for models that support prefill:
     * ```json
     * [
     *   {"role": "user", "content": "What's the Greek name for Sun? (A) Sol (B) Helios (C) Sun"},
     *   {"role": "assistant", "content": "The best answer is ("},
     * ]
     * ```
     *
     * Each input message `content` may be either a single `string` or an array of content blocks,
     * where each block has a specific `type`. Using a `string` for `content` is shorthand for an
     * array of one content block of type `"text"`. The following input messages are equivalent:
     * ```json
     * {"role": "user", "content": "Hello, Claude"}
     * ```
     * ```json
     * {"role": "user", "content": [{"type": "text", "text": "Hello, Claude"}]}
     * ```
     *
     * See
     * [input examples](https://platform.claude.com/docs/en/build-with-claude/working-with-messages).
     *
     * Note that if you want to include a
     * [system prompt](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role),
     * you can use the top-level `system` parameter.
     *
     * There is a limit of 100,000 messages in a single request.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun messages(): List<BetaMessageParam> = body.messages()

    /**
     * The model that will complete your prompt.
     *
     * See [models](https://docs.anthropic.com/en/docs/models-overview) for additional details and
     * options.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun model(): Model = body.model()

    /**
     * Declares which organization is billed for this request. `{"type": "billing_policy",
     * "bill_to": "user_profile"}` bills the customer behind the user profile named in the
     * `anthropic-user-profile-id` header, instead of your organization. If that customer has not
     * linked an Anthropic organization to the profile, or has not allowed your organization to bill
     * it, the request is rejected rather than billed to you. Omit the field, or send `"bill_to":
     * "self"` (the default), to be billed as usual.
     *
     * Message Batches does not currently support billing the customer behind a user profile. In a
     * batch, omit the field or send `"bill_to": "self"`. A request in a batch that sets `"bill_to":
     * "user_profile"` gets an `errored` result with an `invalid_request_error`, nobody is billed
     * for it, and the batch's other requests run as usual.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun billingPolicy(): Optional<BetaBillingPolicy> = body.billingPolicy()

    /**
     * Top-level cache control automatically applies a cache_control marker to the last cacheable
     * block in the request.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cacheControl(): Optional<BetaCacheControlEphemeral> = body.cacheControl()

    /**
     * Compaction configuration.
     *
     * When set on `POST /v1/messages`, the request is a compaction request: the conversation in
     * `messages` is summarized and the response holds only the resulting `compaction` block
     * (`stop_reason` `"compaction"`), which later requests send first in `messages` in place of the
     * messages it summarizes. `POST /v1/messages/count_tokens` accepts this parameter and ignores
     * it: the count it returns is for the conversation in `messages` as sent. Cannot be combined
     * with `context_management`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun compaction(): Optional<BetaCompactionConfig> = body.compaction()

    /**
     * Container identifier for reuse across requests.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun container(): Optional<Container> = body.container()

    /**
     * Context management configuration.
     *
     * This allows you to control how Claude manages context across multiple requests, such as
     * whether to clear function results or not.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contextManagement(): Optional<BetaContextManagementConfig> = body.contextManagement()

    /**
     * Request-level diagnostics. Supply `previous_message_id` to have the response include
     * `diagnostics.cache_miss_reason` explaining any prompt-cache divergence from that prior
     * request.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun diagnostics(): Optional<BetaDiagnosticsParam> = body.diagnostics()

    /**
     * The `fallback_credit_token` from a prior refusal's `stop_details`.
     *
     * When a preceding request was refused and returned a `fallback_credit_token`, pass that code
     * here on the retry to have the retry's cache-creation tokens for the prefix that was warm on
     * the refused model billed at the cache-read rate. Must be redeemed by the same organization
     * and workspace, with the same request body (optionally extended by one appended `assistant`
     * message whose content is the partial text — with any trailing whitespace stripped from the
     * final text block — and paired server-tool blocks streamed before the refusal; the
     * appended-assistant form is not available for requests with `output_format` set or forced
     * `tool_choice`), on an eligible fallback model, on the same platform, and within 5 minutes of
     * the refusal; a mismatch is a 400. A token minted mid-server-tool-loop whose partial content
     * was continuable may only be redeemed with the appended-assistant form — if an exact-body
     * retry is rejected with a 400 saying the token must be redeemed by continuing the partial
     * response, retry with the appended-assistant form instead.
     *
     * When the appended-assistant form is used on a model that otherwise disallows assistant-turn
     * prefill, this token also authorizes that one prefill.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fallbackCreditToken(): Optional<FallbackCreditToken> = body.fallbackCreditToken()

    /**
     * Opt-in server-side retry on one or more substitute models when the requested model declines
     * for policy reasons. Tried in order: if the first entry also declines, the second is tried,
     * and so on. Some models don't support fallbacks; on those models, a list of fallback models
     * returns a 400 error. See
     * [Server-side fallback](https://platform.claude.com/docs/en/build-with-claude/refusals-and-fallback#server-side-fallback).
     * The string "default" requests the requested model's server-defined default fallback
     * configuration. On a model that doesn't support fallbacks, the request runs on the requested
     * model alone, so a declined request stays declined.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fallbacks(): Optional<BetaFallbacksParam> = body.fallbacks()

    /**
     * Specifies the geographic region for inference processing. If not specified, the workspace's
     * `default_inference_geo` is used.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun inferenceGeo(): Optional<String> = body.inferenceGeo()

    /**
     * MCP servers to be utilized in this request
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mcpServers(): Optional<List<BetaRequestMcpServerUrlDefinition>> = body.mcpServers()

    /**
     * An object describing metadata about the request.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<BetaMetadata> = body.metadata()

    /**
     * Configuration options for the model's output, such as the output format.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun outputConfig(): Optional<BetaOutputConfig> = body.outputConfig()

    /**
     * A schema to specify Claude's output format in responses. `output_config.format` replaces this
     * parameter. See
     * [structured outputs](https://platform.claude.com/docs/en/build-with-claude/structured-outputs)
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    @Deprecated(
        "Use `output_config.format` instead. This parameter will be removed in a future release."
    )
    fun outputFormat(): Optional<BetaJsonOutputFormat> = body.outputFormat()

    /**
     * With `{"type": "enabled"}`, a response that stops at `max_tokens`, the server timeout,
     * `pause_turn` or a refusal leaves any incomplete block out of `content`, and
     * `stop_details.resumption` says whether a token continues the turn. After a refusal, the token
     * is for another model. `{"type": "disabled"}`, the default, returns no token.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resumption(): Optional<BetaResumptionParam> = body.resumption()

    /**
     * How many minutes the server works on the request: an integer from 15 to 60. The default
     * is 60. The value is an upper bound and is not precise. A request that is still running at the
     * timeout ends in a `timeout_error`. With `resumption` enabled, it ends with `stop_reason:
     * "server_timeout"` instead, unless it has no new output or the server cannot stop it cleanly.
     * A client that enables `resumption` can set its own timeout to the same value.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun serverTimeoutMinutes(): Optional<Long> = body.serverTimeoutMinutes()

    /**
     * Determines whether to use priority capacity (if available) or standard capacity for this
     * request.
     *
     * Anthropic offers different levels of service for your API requests. See
     * [service-tiers](https://platform.claude.com/docs/en/api/service-tiers) for details.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun serviceTier(): Optional<ServiceTier> = body.serviceTier()

    /**
     * The inference speed mode for this request. `"fast"` enables high output-tokens-per-second
     * inference.
     *
     * Some models require the `fast-mode-2026-02-01` beta header when `speed` is `"fast"`. See
     * [fast mode](https://platform.claude.com/docs/en/build-with-claude/fast-mode) for which
     * models.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun speed(): Optional<Speed> = body.speed()

    /**
     * Custom text sequences that will cause the model to stop generating.
     *
     * Our models will normally stop when they have naturally completed their turn, which will
     * result in a response `stop_reason` of `"end_turn"`.
     *
     * If you want the model to stop generating when it encounters custom strings of text, you can
     * use the `stop_sequences` parameter. If the model encounters one of the custom sequences, the
     * response `stop_reason` value will be `"stop_sequence"` and the response `stop_sequence` value
     * will contain the matched stop sequence.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stopSequences(): Optional<List<String>> = body.stopSequences()

    /**
     * System prompt.
     *
     * A system prompt is a way of providing context and instructions to Claude, such as specifying
     * a particular goal or role. See our
     * [guide to system prompts](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun system(): Optional<System> = body.system()

    /**
     * Configuration for Claude's thinking.
     *
     * With `{"type": "adaptive"}`, Claude decides when and how much to think. With `{"type":
     * "enabled"}` (manual extended thinking), you set a `budget_tokens` of at least 1,024. Thinking
     * tokens count toward your `max_tokens` limit.
     *
     * Which `type` values are accepted, and what happens when you omit `thinking`, depend on the
     * model. See
     * [thinking](https://platform.claude.com/docs/en/build-with-claude/thinking#configuring-thinking)
     * for each model's behavior.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun thinking(): Optional<BetaThinkingConfigParam> = body.thinking()

    /**
     * Server-held conversation state (a Thread). `{"type": "create"}` asks the server to hold this
     * conversation's state under the response's `id`; `{"type": "continue", "previous_message_id":
     * ...}` resumes from a previous response so only the new turn's messages are sent. The response
     * shape is unchanged.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun thread(): Optional<BetaMessageThreadParam> = body.thread()

    /**
     * How the model should use the provided tools. The model can use a specific tool, any available
     * tool, decide by itself, or not use tools at all.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun toolChoice(): Optional<BetaToolChoice> = body.toolChoice()

    /**
     * Definitions of tools that the model may use.
     *
     * If you include `tools` in your API request, the model may return `tool_use` content blocks
     * that represent the model's use of those tools. You can then run those tools using the tool
     * input generated by the model and then optionally return results back to the model using
     * `tool_result` content blocks.
     *
     * There are two types of tools: **client tools** and **server tools**. The behavior described
     * below applies to client tools. For
     * [server tools](https://platform.claude.com/docs/en/agents-and-tools/tool-use/server-tools),
     * see their individual documentation as each has its own behavior (e.g., the
     * [web search tool](https://platform.claude.com/docs/en/agents-and-tools/tool-use/web-search-tool)).
     *
     * Each tool definition includes:
     * * `name`: Name of the tool.
     * * `description`: Optional, but strongly-recommended description of the tool.
     * * `input_schema`: [JSON schema](https://json-schema.org/draft/2020-12) for the tool `input`
     *   shape that the model will produce in `tool_use` output content blocks.
     *
     * For example, if you defined `tools` as:
     * ```json
     * [
     *   {
     *     "name": "get_stock_price",
     *     "description": "Get the current stock price for a given ticker symbol.",
     *     "input_schema": {
     *       "type": "object",
     *       "properties": {
     *         "ticker": {
     *           "type": "string",
     *           "description": "The stock ticker symbol, e.g. AAPL for Apple Inc."
     *         }
     *       },
     *       "required": ["ticker"]
     *     }
     *   }
     * ]
     * ```
     *
     * And then asked the model "What's the S&P 500 at today?", the model might produce `tool_use`
     * content blocks in the response like this:
     * ```json
     * [
     *   {
     *     "type": "tool_use",
     *     "id": "toolu_01D7FLrfh4GYq7yT1ULFeyMV",
     *     "name": "get_stock_price",
     *     "input": { "ticker": "^GSPC" }
     *   }
     * ]
     * ```
     *
     * You might then run your `get_stock_price` tool with `{"ticker": "^GSPC"}` as an input, and
     * return the following back to the model in a subsequent `user` message:
     * ```json
     * [
     *   {
     *     "type": "tool_result",
     *     "tool_use_id": "toolu_01D7FLrfh4GYq7yT1ULFeyMV",
     *     "content": "259.75 USD"
     *   }
     * ]
     * ```
     *
     * Tools can be used for workflows that include running client-side tools and functions, or more
     * generally whenever you want the model to produce a particular JSON structure of output.
     *
     * See our [guide](https://platform.claude.com/docs/en/agents-and-tools/tool-use/overview) for
     * more details.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tools(): Optional<List<BetaToolUnion>> = body.tools()

    /**
     * Returns the raw JSON value of [maxTokens].
     *
     * Unlike [maxTokens], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _maxTokens(): JsonField<Long> = body._maxTokens()

    /**
     * Returns the raw JSON value of [messages].
     *
     * Unlike [messages], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _messages(): JsonField<List<BetaMessageParam>> = body._messages()

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _model(): JsonField<Model> = body._model()

    /**
     * Returns the raw JSON value of [billingPolicy].
     *
     * Unlike [billingPolicy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _billingPolicy(): JsonField<BetaBillingPolicy> = body._billingPolicy()

    /**
     * Returns the raw JSON value of [cacheControl].
     *
     * Unlike [cacheControl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cacheControl(): JsonField<BetaCacheControlEphemeral> = body._cacheControl()

    /**
     * Returns the raw JSON value of [compaction].
     *
     * Unlike [compaction], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _compaction(): JsonField<BetaCompactionConfig> = body._compaction()

    /**
     * Returns the raw JSON value of [container].
     *
     * Unlike [container], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _container(): JsonField<Container> = body._container()

    /**
     * Returns the raw JSON value of [contextManagement].
     *
     * Unlike [contextManagement], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _contextManagement(): JsonField<BetaContextManagementConfig> = body._contextManagement()

    /**
     * Returns the raw JSON value of [diagnostics].
     *
     * Unlike [diagnostics], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _diagnostics(): JsonField<BetaDiagnosticsParam> = body._diagnostics()

    /**
     * Returns the raw JSON value of [fallbackCreditToken].
     *
     * Unlike [fallbackCreditToken], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _fallbackCreditToken(): JsonField<FallbackCreditToken> = body._fallbackCreditToken()

    /**
     * Returns the raw JSON value of [fallbacks].
     *
     * Unlike [fallbacks], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fallbacks(): JsonField<BetaFallbacksParam> = body._fallbacks()

    /**
     * Returns the raw JSON value of [inferenceGeo].
     *
     * Unlike [inferenceGeo], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _inferenceGeo(): JsonField<String> = body._inferenceGeo()

    /**
     * Returns the raw JSON value of [mcpServers].
     *
     * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _mcpServers(): JsonField<List<BetaRequestMcpServerUrlDefinition>> = body._mcpServers()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<BetaMetadata> = body._metadata()

    /**
     * Returns the raw JSON value of [outputConfig].
     *
     * Unlike [outputConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _outputConfig(): JsonField<BetaOutputConfig> = body._outputConfig()

    /**
     * Returns the raw JSON value of [outputFormat].
     *
     * Unlike [outputFormat], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated(
        "Use `output_config.format` instead. This parameter will be removed in a future release."
    )
    fun _outputFormat(): JsonField<BetaJsonOutputFormat> = body._outputFormat()

    /**
     * Returns the raw JSON value of [resumption].
     *
     * Unlike [resumption], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _resumption(): JsonField<BetaResumptionParam> = body._resumption()

    /**
     * Returns the raw JSON value of [serverTimeoutMinutes].
     *
     * Unlike [serverTimeoutMinutes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _serverTimeoutMinutes(): JsonField<Long> = body._serverTimeoutMinutes()

    /**
     * Returns the raw JSON value of [serviceTier].
     *
     * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _serviceTier(): JsonField<ServiceTier> = body._serviceTier()

    /**
     * Returns the raw JSON value of [speed].
     *
     * Unlike [speed], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _speed(): JsonField<Speed> = body._speed()

    /**
     * Returns the raw JSON value of [stopSequences].
     *
     * Unlike [stopSequences], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _stopSequences(): JsonField<List<String>> = body._stopSequences()

    /**
     * Returns the raw JSON value of [system].
     *
     * Unlike [system], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _system(): JsonField<System> = body._system()

    /**
     * Returns the raw JSON value of [thinking].
     *
     * Unlike [thinking], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _thinking(): JsonField<BetaThinkingConfigParam> = body._thinking()

    /**
     * Returns the raw JSON value of [thread].
     *
     * Unlike [thread], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _thread(): JsonField<BetaMessageThreadParam> = body._thread()

    /**
     * Returns the raw JSON value of [toolChoice].
     *
     * Unlike [toolChoice], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _toolChoice(): JsonField<BetaToolChoice> = body._toolChoice()

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tools(): JsonField<List<BetaToolUnion>> = body._tools()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MessageCreateParams].
         *
         * The following fields are required:
         * ```java
         * .maxTokens()
         * .messages()
         * .model()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MessageCreateParams]. */
    class Builder internal constructor() {

        private var runnableTools: MutableList<BetaRunnableTool> = mutableListOf()
        private var betas: MutableList<AnthropicBeta>? = null
        private var userProfileId: String? = null
        private var workspaceId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(messageCreateParams: MessageCreateParams) = apply {
            runnableTools = messageCreateParams.runnableTools.toMutableList()
            betas = messageCreateParams.betas?.toMutableList()
            userProfileId = messageCreateParams.userProfileId
            workspaceId = messageCreateParams.workspaceId
            body = messageCreateParams.body.toBuilder()
            additionalHeaders = messageCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = messageCreateParams.additionalQueryParams.toBuilder()
        }

        /** Optional header to specify the beta version(s) you want to use. */
        fun betas(betas: List<AnthropicBeta>?) = apply { this.betas = betas?.toMutableList() }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<AnthropicBeta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [AnthropicBeta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: AnthropicBeta) = apply {
            betas = (betas ?: mutableListOf()).apply { add(beta) }
        }

        /**
         * Sets [addBeta] to an arbitrary [String].
         *
         * You should usually call [addBeta] with a well-typed [AnthropicBeta] constant instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun addBeta(value: String) = addBeta(AnthropicBeta.of(value))

        /**
         * The user profile ID to attribute this request to. Use when acting on behalf of a party
         * other than your organization.
         */
        fun userProfileId(userProfileId: String?) = apply { this.userProfileId = userProfileId }

        /** Alias for calling [Builder.userProfileId] with `userProfileId.orElse(null)`. */
        fun userProfileId(userProfileId: Optional<String>) =
            userProfileId(userProfileId.getOrNull())

        /**
         * Optional header to select the Workspace for this request. The value is a Workspace ID
         * (for example, `wrkspc_011CZkZaBF1tNoB5wlCeusgy`).
         *
         * Only needed for credentials that can act on more than one Workspace. A credential that
         * belongs to a specific Workspace may omit it; if sent, it must match that Workspace.
         */
        fun workspaceId(workspaceId: String?) = apply { this.workspaceId = workspaceId }

        /** Alias for calling [Builder.workspaceId] with `workspaceId.orElse(null)`. */
        fun workspaceId(workspaceId: Optional<String>) = workspaceId(workspaceId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [maxTokens]
         * - [messages]
         * - [model]
         * - [billingPolicy]
         * - [cacheControl]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The maximum number of tokens to generate before stopping.
         *
         * Note that our models may stop _before_ reaching this maximum. The limit applies to each
         * call to the requested model. A request that uses server tools can call the model more
         * than once, so `usage.output_tokens` can exceed `max_tokens`.
         *
         * Set to `0` to populate the
         * [prompt cache](https://platform.claude.com/docs/en/build-with-claude/prompt-caching#pre-warming-the-cache)
         * without generating a response.
         *
         * Different models have different maximum values for this parameter. See
         * [models](https://platform.claude.com/docs/en/about-claude/models/overview) for details.
         */
        fun maxTokens(maxTokens: Long) = apply { body.maxTokens(maxTokens) }

        /**
         * Sets [Builder.maxTokens] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxTokens] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun maxTokens(maxTokens: JsonField<Long>) = apply { body.maxTokens(maxTokens) }

        /**
         * Input messages.
         *
         * Our models are trained to operate on alternating `user` and `assistant` conversational
         * turns. When creating a new `Message`, you specify the prior conversational turns with the
         * `messages` parameter, and the model then generates the next `Message` in the
         * conversation. Consecutive `user` or `assistant` turns in your request will be combined
         * into a single turn.
         *
         * Each input message must be an object with a `role` and `content`. You can specify a
         * single `user`-role message, or you can include multiple `user` and `assistant` messages.
         *
         * If the final message uses the `assistant` role, the response content will continue
         * immediately from the content in that message. This can be used to constrain part of the
         * model's response. This is called prefill. On models that don't support prefill, creating
         * a message that ends with a partial `assistant` response returns a 400 error. See
         * [Prefill not supported](https://platform.claude.com/docs/en/api/errors#prefill-not-supported).
         *
         * Example with a single `user` message:
         * ```json
         * [{"role": "user", "content": "Hello, Claude"}]
         * ```
         *
         * Example with multiple conversational turns:
         * ```json
         * [
         *   {"role": "user", "content": "Hello there."},
         *   {"role": "assistant", "content": "Hi, I'm Claude. How can I help you?"},
         *   {"role": "user", "content": "Can you explain LLMs in plain English?"},
         * ]
         * ```
         *
         * Example with a partially-filled response from Claude, for models that support prefill:
         * ```json
         * [
         *   {"role": "user", "content": "What's the Greek name for Sun? (A) Sol (B) Helios (C) Sun"},
         *   {"role": "assistant", "content": "The best answer is ("},
         * ]
         * ```
         *
         * Each input message `content` may be either a single `string` or an array of content
         * blocks, where each block has a specific `type`. Using a `string` for `content` is
         * shorthand for an array of one content block of type `"text"`. The following input
         * messages are equivalent:
         * ```json
         * {"role": "user", "content": "Hello, Claude"}
         * ```
         * ```json
         * {"role": "user", "content": [{"type": "text", "text": "Hello, Claude"}]}
         * ```
         *
         * See
         * [input examples](https://platform.claude.com/docs/en/build-with-claude/working-with-messages).
         *
         * Note that if you want to include a
         * [system prompt](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role),
         * you can use the top-level `system` parameter.
         *
         * There is a limit of 100,000 messages in a single request.
         */
        fun messages(messages: List<BetaMessageParam>) = apply { body.messages(messages) }

        /**
         * Sets [Builder.messages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messages] with a well-typed `List<BetaMessageParam>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun messages(messages: JsonField<List<BetaMessageParam>>) = apply {
            body.messages(messages)
        }

        /**
         * Adds a single [BetaMessageParam] to [messages].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMessage(message: BetaMessageParam) = apply { body.addMessage(message) }

        /** Alias for calling [addMessage] with `message.toParam()`. */
        fun addMessage(message: BetaMessage) = apply { body.addMessage(message) }

        /** Alias for calling [addMessage] with `BetaMessageParam.ofUser(user)`. */
        fun addMessage(user: BetaUserMessageParam) = apply { body.addMessage(user) }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * BetaUserMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addUserMessage(content: BetaMessageContentParam) = apply {
            body.addUserMessage(content)
        }

        /** Alias for calling [addUserMessage] with `BetaMessageContentParam.ofString(string)`. */
        fun addUserMessage(string: String) = apply { body.addUserMessage(string) }

        /**
         * Alias for calling [addUserMessage] with
         * `BetaMessageContentParam.ofContentBlockParams(contentBlockParams)`.
         */
        fun addUserMessageOfContentBlockParams(contentBlockParams: List<BetaContentBlockParam>) =
            apply {
                body.addUserMessageOfContentBlockParams(contentBlockParams)
            }

        /** Alias for calling [addMessage] with `BetaMessageParam.ofAssistant(assistant)`. */
        fun addMessage(assistant: BetaAssistantMessageParam) = apply { body.addMessage(assistant) }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * BetaAssistantMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addAssistantMessage(content: BetaMessageContentParam) = apply {
            body.addAssistantMessage(content)
        }

        /**
         * Alias for calling [addAssistantMessage] with `BetaMessageContentParam.ofString(string)`.
         */
        fun addAssistantMessage(string: String) = apply { body.addAssistantMessage(string) }

        /**
         * Alias for calling [addAssistantMessage] with
         * `BetaMessageContentParam.ofContentBlockParams(contentBlockParams)`.
         */
        fun addAssistantMessageOfContentBlockParams(
            contentBlockParams: List<BetaContentBlockParam>
        ) = apply { body.addAssistantMessageOfContentBlockParams(contentBlockParams) }

        /** Alias for calling [addMessage] with `BetaMessageParam.ofSystem(system)`. */
        fun addMessage(system: BetaSystemMessageParam) = apply { body.addMessage(system) }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * BetaSystemMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addSystemMessage(content: BetaSystemMessageParam.Content) = apply {
            body.addSystemMessage(content)
        }

        /**
         * Alias for calling [addSystemMessage] with
         * `BetaSystemMessageParam.Content.ofString(string)`.
         */
        fun addSystemMessage(string: String) = apply { body.addSystemMessage(string) }

        /**
         * Alias for calling [addSystemMessage] with
         * `BetaSystemMessageParam.Content.ofBlocks(blocks)`.
         */
        fun addSystemMessageOfBlocks(
            blocks: List<BetaSystemMessageParam.Content.SystemMessageContentBlock>
        ) = apply { body.addSystemMessageOfBlocks(blocks) }

        /**
         * The model that will complete your prompt.
         *
         * See [models](https://docs.anthropic.com/en/docs/models-overview) for additional details
         * and options.
         */
        fun model(model: Model) = apply { body.model(model) }

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { body.model(model) }

        /**
         * Sets [model] to an arbitrary [String].
         *
         * You should usually call [model] with a well-typed [Model] constant instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(value: String) = apply { body.model(value) }

        /**
         * Declares which organization is billed for this request. `{"type": "billing_policy",
         * "bill_to": "user_profile"}` bills the customer behind the user profile named in the
         * `anthropic-user-profile-id` header, instead of your organization. If that customer has
         * not linked an Anthropic organization to the profile, or has not allowed your organization
         * to bill it, the request is rejected rather than billed to you. Omit the field, or send
         * `"bill_to": "self"` (the default), to be billed as usual.
         *
         * Message Batches does not currently support billing the customer behind a user profile. In
         * a batch, omit the field or send `"bill_to": "self"`. A request in a batch that sets
         * `"bill_to": "user_profile"` gets an `errored` result with an `invalid_request_error`,
         * nobody is billed for it, and the batch's other requests run as usual.
         */
        fun billingPolicy(billingPolicy: BetaBillingPolicy?) = apply {
            body.billingPolicy(billingPolicy)
        }

        /** Alias for calling [Builder.billingPolicy] with `billingPolicy.orElse(null)`. */
        fun billingPolicy(billingPolicy: Optional<BetaBillingPolicy>) =
            billingPolicy(billingPolicy.getOrNull())

        /**
         * Sets [Builder.billingPolicy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingPolicy] with a well-typed [BetaBillingPolicy]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun billingPolicy(billingPolicy: JsonField<BetaBillingPolicy>) = apply {
            body.billingPolicy(billingPolicy)
        }

        /**
         * Top-level cache control automatically applies a cache_control marker to the last
         * cacheable block in the request.
         */
        fun cacheControl(cacheControl: BetaCacheControlEphemeral?) = apply {
            body.cacheControl(cacheControl)
        }

        /** Alias for calling [Builder.cacheControl] with `cacheControl.orElse(null)`. */
        fun cacheControl(cacheControl: Optional<BetaCacheControlEphemeral>) =
            cacheControl(cacheControl.getOrNull())

        /**
         * Sets [Builder.cacheControl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cacheControl] with a well-typed
         * [BetaCacheControlEphemeral] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun cacheControl(cacheControl: JsonField<BetaCacheControlEphemeral>) = apply {
            body.cacheControl(cacheControl)
        }

        /**
         * Compaction configuration.
         *
         * When set on `POST /v1/messages`, the request is a compaction request: the conversation in
         * `messages` is summarized and the response holds only the resulting `compaction` block
         * (`stop_reason` `"compaction"`), which later requests send first in `messages` in place of
         * the messages it summarizes. `POST /v1/messages/count_tokens` accepts this parameter and
         * ignores it: the count it returns is for the conversation in `messages` as sent. Cannot be
         * combined with `context_management`.
         */
        fun compaction(compaction: BetaCompactionConfig?) = apply { body.compaction(compaction) }

        /** Alias for calling [Builder.compaction] with `compaction.orElse(null)`. */
        fun compaction(compaction: Optional<BetaCompactionConfig>) =
            compaction(compaction.getOrNull())

        /**
         * Sets [Builder.compaction] to an arbitrary JSON value.
         *
         * You should usually call [Builder.compaction] with a well-typed [BetaCompactionConfig]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun compaction(compaction: JsonField<BetaCompactionConfig>) = apply {
            body.compaction(compaction)
        }

        /** Container identifier for reuse across requests. */
        fun container(container: Container?) = apply { body.container(container) }

        /** Alias for calling [Builder.container] with `container.orElse(null)`. */
        fun container(container: Optional<Container>) = container(container.getOrNull())

        /**
         * Sets [Builder.container] to an arbitrary JSON value.
         *
         * You should usually call [Builder.container] with a well-typed [Container] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun container(container: JsonField<Container>) = apply { body.container(container) }

        /**
         * Alias for calling [container] with
         * `Container.ofBetaContainerParams(betaContainerParams)`.
         */
        fun container(betaContainerParams: BetaContainerParams) = apply {
            body.container(betaContainerParams)
        }

        /** Alias for calling [container] with `Container.ofString(string)`. */
        fun container(string: String) = apply { body.container(string) }

        /**
         * Context management configuration.
         *
         * This allows you to control how Claude manages context across multiple requests, such as
         * whether to clear function results or not.
         */
        fun contextManagement(contextManagement: BetaContextManagementConfig?) = apply {
            body.contextManagement(contextManagement)
        }

        /** Alias for calling [Builder.contextManagement] with `contextManagement.orElse(null)`. */
        fun contextManagement(contextManagement: Optional<BetaContextManagementConfig>) =
            contextManagement(contextManagement.getOrNull())

        /**
         * Sets [Builder.contextManagement] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contextManagement] with a well-typed
         * [BetaContextManagementConfig] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun contextManagement(contextManagement: JsonField<BetaContextManagementConfig>) = apply {
            body.contextManagement(contextManagement)
        }

        /**
         * Request-level diagnostics. Supply `previous_message_id` to have the response include
         * `diagnostics.cache_miss_reason` explaining any prompt-cache divergence from that prior
         * request.
         */
        fun diagnostics(diagnostics: BetaDiagnosticsParam?) = apply {
            body.diagnostics(diagnostics)
        }

        /** Alias for calling [Builder.diagnostics] with `diagnostics.orElse(null)`. */
        fun diagnostics(diagnostics: Optional<BetaDiagnosticsParam>) =
            diagnostics(diagnostics.getOrNull())

        /**
         * Sets [Builder.diagnostics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.diagnostics] with a well-typed [BetaDiagnosticsParam]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun diagnostics(diagnostics: JsonField<BetaDiagnosticsParam>) = apply {
            body.diagnostics(diagnostics)
        }

        /**
         * The `fallback_credit_token` from a prior refusal's `stop_details`.
         *
         * When a preceding request was refused and returned a `fallback_credit_token`, pass that
         * code here on the retry to have the retry's cache-creation tokens for the prefix that was
         * warm on the refused model billed at the cache-read rate. Must be redeemed by the same
         * organization and workspace, with the same request body (optionally extended by one
         * appended `assistant` message whose content is the partial text — with any trailing
         * whitespace stripped from the final text block — and paired server-tool blocks streamed
         * before the refusal; the appended-assistant form is not available for requests with
         * `output_format` set or forced `tool_choice`), on an eligible fallback model, on the same
         * platform, and within 5 minutes of the refusal; a mismatch is a 400. A token minted
         * mid-server-tool-loop whose partial content was continuable may only be redeemed with the
         * appended-assistant form — if an exact-body retry is rejected with a 400 saying the token
         * must be redeemed by continuing the partial response, retry with the appended-assistant
         * form instead.
         *
         * When the appended-assistant form is used on a model that otherwise disallows
         * assistant-turn prefill, this token also authorizes that one prefill.
         */
        fun fallbackCreditToken(fallbackCreditToken: FallbackCreditToken?) = apply {
            body.fallbackCreditToken(fallbackCreditToken)
        }

        /**
         * Alias for calling [Builder.fallbackCreditToken] with `fallbackCreditToken.orElse(null)`.
         */
        fun fallbackCreditToken(fallbackCreditToken: Optional<FallbackCreditToken>) =
            fallbackCreditToken(fallbackCreditToken.getOrNull())

        /**
         * Sets [Builder.fallbackCreditToken] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallbackCreditToken] with a well-typed
         * [FallbackCreditToken] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun fallbackCreditToken(fallbackCreditToken: JsonField<FallbackCreditToken>) = apply {
            body.fallbackCreditToken(fallbackCreditToken)
        }

        /** Alias for calling [fallbackCreditToken] with `FallbackCreditToken.ofString(string)`. */
        fun fallbackCreditToken(string: String) = apply { body.fallbackCreditToken(string) }

        /**
         * Alias for calling [fallbackCreditToken] with
         * `FallbackCreditToken.ofBetaFallbackCreditTokenParam(betaFallbackCreditTokenParam)`.
         */
        fun fallbackCreditToken(betaFallbackCreditTokenParam: BetaFallbackCreditTokenParam) =
            apply {
                body.fallbackCreditToken(betaFallbackCreditTokenParam)
            }

        /**
         * Opt-in server-side retry on one or more substitute models when the requested model
         * declines for policy reasons. Tried in order: if the first entry also declines, the second
         * is tried, and so on. Some models don't support fallbacks; on those models, a list of
         * fallback models returns a 400 error. See
         * [Server-side fallback](https://platform.claude.com/docs/en/build-with-claude/refusals-and-fallback#server-side-fallback).
         * The string "default" requests the requested model's server-defined default fallback
         * configuration. On a model that doesn't support fallbacks, the request runs on the
         * requested model alone, so a declined request stays declined.
         */
        fun fallbacks(fallbacks: BetaFallbacksParam?) = apply { body.fallbacks(fallbacks) }

        /** Alias for calling [Builder.fallbacks] with `fallbacks.orElse(null)`. */
        fun fallbacks(fallbacks: Optional<BetaFallbacksParam>) = fallbacks(fallbacks.getOrNull())

        /**
         * Sets [Builder.fallbacks] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallbacks] with a well-typed [BetaFallbacksParam] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun fallbacks(fallbacks: JsonField<BetaFallbacksParam>) = apply {
            body.fallbacks(fallbacks)
        }

        /**
         * Alias for calling [fallbacks] with `BetaFallbacksParam.ofFallbackParams(fallbackParams)`.
         */
        fun fallbacksOfFallbackParams(fallbackParams: List<BetaFallbackParam>) = apply {
            body.fallbacksOfFallbackParams(fallbackParams)
        }

        /** Alias for calling [fallbacks] with `BetaFallbacksParam.ofDefault()`. */
        fun fallbacksDefault() = apply { body.fallbacksDefault() }

        /**
         * Specifies the geographic region for inference processing. If not specified, the
         * workspace's `default_inference_geo` is used.
         */
        fun inferenceGeo(inferenceGeo: String?) = apply { body.inferenceGeo(inferenceGeo) }

        /** Alias for calling [Builder.inferenceGeo] with `inferenceGeo.orElse(null)`. */
        fun inferenceGeo(inferenceGeo: Optional<String>) = inferenceGeo(inferenceGeo.getOrNull())

        /**
         * Sets [Builder.inferenceGeo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inferenceGeo] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun inferenceGeo(inferenceGeo: JsonField<String>) = apply {
            body.inferenceGeo(inferenceGeo)
        }

        /** MCP servers to be utilized in this request */
        fun mcpServers(mcpServers: List<BetaRequestMcpServerUrlDefinition>) = apply {
            body.mcpServers(mcpServers)
        }

        /**
         * Sets [Builder.mcpServers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpServers] with a well-typed
         * `List<BetaRequestMcpServerUrlDefinition>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun mcpServers(mcpServers: JsonField<List<BetaRequestMcpServerUrlDefinition>>) = apply {
            body.mcpServers(mcpServers)
        }

        /**
         * Adds a single [BetaRequestMcpServerUrlDefinition] to [mcpServers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMcpServer(mcpServer: BetaRequestMcpServerUrlDefinition) = apply {
            body.addMcpServer(mcpServer)
        }

        /** An object describing metadata about the request. */
        fun metadata(metadata: BetaMetadata) = apply { body.metadata(metadata) }

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [BetaMetadata] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun metadata(metadata: JsonField<BetaMetadata>) = apply { body.metadata(metadata) }

        /** Configuration options for the model's output, such as the output format. */
        fun outputConfig(outputConfig: BetaOutputConfig) = apply { body.outputConfig(outputConfig) }

        /**
         * Sets [Builder.outputConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outputConfig] with a well-typed [BetaOutputConfig] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outputConfig(outputConfig: JsonField<BetaOutputConfig>) = apply {
            body.outputConfig(outputConfig)
        }

        /**
         * A schema to specify Claude's output format in responses. `output_config.format` replaces
         * this parameter. See
         * [structured outputs](https://platform.claude.com/docs/en/build-with-claude/structured-outputs)
         */
        @Deprecated(
            "Use `output_config.format` instead. This parameter will be removed in a future release."
        )
        fun outputFormat(outputFormat: BetaJsonOutputFormat?) = apply {
            body.outputFormat(outputFormat)
        }

        /** Alias for calling [Builder.outputFormat] with `outputFormat.orElse(null)`. */
        @Deprecated(
            "Use `output_config.format` instead. This parameter will be removed in a future release."
        )
        fun outputFormat(outputFormat: Optional<BetaJsonOutputFormat>) =
            outputFormat(outputFormat.getOrNull())

        /**
         * Sets [Builder.outputFormat] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outputFormat] with a well-typed [BetaJsonOutputFormat]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        @Deprecated(
            "Use `output_config.format` instead. This parameter will be removed in a future release."
        )
        fun outputFormat(outputFormat: JsonField<BetaJsonOutputFormat>) = apply {
            body.outputFormat(outputFormat)
        }

        /** Returns the output configuration set so far, so a derived format can be merged in. */
        @JvmSynthetic
        internal fun currentOutputConfig(): BetaOutputConfig? = body.currentOutputConfig()

        /**
         * Sets the output format of the output configuration to a JSON schema derived from the
         * structure of the given class, preserving any other output configuration options already
         * set. This changes the builder to a type-safe [StructuredMessageCreateParams.Builder] that
         * will build a [StructuredMessageCreateParams] instance when `build()` is called.
         *
         * **Deprecated:** Use [outputConfig] instead. This method will be removed in a future
         * release.
         *
         * @param outputType A class from which a JSON schema will be derived to define the output
         *   format.
         * @param localValidation [JsonSchemaLocalValidation.YES] (the default) to validate the JSON
         *   schema locally when it is generated by this method to confirm that it adheres to the
         *   requirements and restrictions on JSON schemas imposed by the Anthropic specification;
         *   or [JsonSchemaLocalValidation.NO] to skip local validation and rely only on remote
         *   validation. See the SDK documentation for more details.
         * @throws IllegalArgumentException If local validation is enabled, but it fails because a
         *   valid JSON schema cannot be derived from the given class; or if the given class is a
         *   non-static inner class, a local class or an anonymous class. The kind of class is
         *   checked even when [localValidation] is [JsonSchemaLocalValidation.NO].
         */
        @JvmOverloads
        @Deprecated(
            message =
                "output_format is deprecated. Use outputConfig instead which sets output_config.format.",
            replaceWith = ReplaceWith("outputConfig(outputType, localValidation)"),
        )
        fun <T : Any> outputFormat(
            outputType: Class<T>,
            localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
        ) =
            StructuredMessageCreateParams.builder<T>()
                .wrap(this)
                .outputFormat(outputType, localValidation)

        /**
         * Sets the output format of the output configuration to a JSON schema derived from the
         * structure of the given class, preserving any other output configuration options already
         * set. This changes the builder to a type-safe [StructuredMessageCreateParams.Builder] that
         * will build a [StructuredMessageCreateParams] instance when `build()` is called.
         *
         * @param outputType A class from which a JSON schema will be derived to define the output
         *   format.
         * @param localValidation [JsonSchemaLocalValidation.YES] (the default) to validate the JSON
         *   schema locally when it is generated by this method to confirm that it adheres to the
         *   requirements and restrictions on JSON schemas imposed by the Anthropic specification;
         *   or [JsonSchemaLocalValidation.NO] to skip local validation and rely only on remote
         *   validation. See the SDK documentation for more details.
         * @throws IllegalArgumentException If local validation is enabled, but it fails because a
         *   valid JSON schema cannot be derived from the given class; or if the given class is a
         *   non-static inner class, a local class or an anonymous class. The kind of class is
         *   checked even when [localValidation] is [JsonSchemaLocalValidation.NO].
         */
        @JvmOverloads
        fun <T : Any> outputConfig(
            outputType: Class<T>,
            localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
        ): StructuredMessageCreateParams.Builder<T> =
            StructuredMessageCreateParams.builder<T>()
                .wrap(this)
                .outputConfig(outputType, localValidation)

        /**
         * Sets the output format of the output configuration to a JSON schema derived from the
         * structure of the given class and, if given, the effort level, preserving any other output
         * configuration options already set. This changes the builder to a type-safe
         * [StructuredMessageCreateParams.Builder] that will build a [StructuredMessageCreateParams]
         * instance when `build()` is called.
         *
         * **Deprecated:** Use [outputConfig] with a [StructuredOutputConfig] instead, which can set
         * the effort level (and other output configuration options) alongside the output type. This
         * method will be removed in a future release.
         *
         * @param outputType A class from which a JSON schema will be derived to define the output
         *   format.
         * @param effort Optional effort level for the model's output. Controls how much effort the
         *   model puts into its response.
         * @param localValidation [JsonSchemaLocalValidation.YES] (the default) to validate the JSON
         *   schema locally when it is generated by this method to confirm that it adheres to the
         *   requirements and restrictions on JSON schemas imposed by the Anthropic specification;
         *   or [JsonSchemaLocalValidation.NO] to skip local validation and rely only on remote
         *   validation. See the SDK documentation for more details.
         * @throws IllegalArgumentException If local validation is enabled, but it fails because a
         *   valid JSON schema cannot be derived from the given class; or if the given class is a
         *   non-static inner class, a local class or an anonymous class. The kind of class is
         *   checked even when [localValidation] is [JsonSchemaLocalValidation.NO].
         */
        @JvmOverloads
        @Deprecated(
            message =
                "Passing the effort positionally is deprecated. Use outputConfig(StructuredOutputConfig) instead and set the effort via StructuredOutputConfig.builder().",
            replaceWith =
                ReplaceWith(
                    "outputConfig(StructuredOutputConfig.builder<T>().format(outputType, localValidation).effort(effort).build())",
                    "com.anthropic.models.beta.messages.StructuredOutputConfig",
                ),
        )
        fun <T : Any> outputConfig(
            outputType: Class<T>,
            effort: BetaOutputConfig.Effort?,
            localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
        ): StructuredMessageCreateParams.Builder<T> =
            StructuredMessageCreateParams.builder<T>()
                .wrap(this)
                .outputConfig(outputType, effort, localValidation)

        /**
         * Sets the output configuration, including a JSON schema format derived from the structure
         * of the output type of the given structured output configuration. Use this instead of
         * passing only the output type to set other output configuration options (such as the
         * effort level or task budget) alongside the output type. This changes the builder to a
         * type-safe [StructuredMessageCreateParams.Builder] that will build a
         * [StructuredMessageCreateParams] instance when `build()` is called. See the SDK
         * documentation for more details on _Structured Outputs_.
         *
         * @param outputConfig The structured output configuration recording the class from which
         *   the JSON schema was derived and the other output configuration options.
         */
        fun <T : Any> outputConfig(outputConfig: StructuredOutputConfig<T>) =
            StructuredMessageCreateParams.builder<T>().wrap(this).outputConfig(outputConfig)

        /**
         * With `{"type": "enabled"}`, a response that stops at `max_tokens`, the server timeout,
         * `pause_turn` or a refusal leaves any incomplete block out of `content`, and
         * `stop_details.resumption` says whether a token continues the turn. After a refusal, the
         * token is for another model. `{"type": "disabled"}`, the default, returns no token.
         */
        fun resumption(resumption: BetaResumptionParam?) = apply { body.resumption(resumption) }

        /** Alias for calling [Builder.resumption] with `resumption.orElse(null)`. */
        fun resumption(resumption: Optional<BetaResumptionParam>) =
            resumption(resumption.getOrNull())

        /**
         * Sets [Builder.resumption] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resumption] with a well-typed [BetaResumptionParam]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun resumption(resumption: JsonField<BetaResumptionParam>) = apply {
            body.resumption(resumption)
        }

        /** Alias for calling [resumption] with `BetaResumptionParam.ofEnabled(enabled)`. */
        fun resumption(enabled: BetaResumptionEnabled) = apply { body.resumption(enabled) }

        /** Alias for calling [resumption] with `BetaResumptionParam.ofDisabled(disabled)`. */
        fun resumption(disabled: BetaResumptionDisabled) = apply { body.resumption(disabled) }

        /**
         * How many minutes the server works on the request: an integer from 15 to 60. The default
         * is 60. The value is an upper bound and is not precise. A request that is still running at
         * the timeout ends in a `timeout_error`. With `resumption` enabled, it ends with
         * `stop_reason: "server_timeout"` instead, unless it has no new output or the server cannot
         * stop it cleanly. A client that enables `resumption` can set its own timeout to the same
         * value.
         */
        fun serverTimeoutMinutes(serverTimeoutMinutes: Long?) = apply {
            body.serverTimeoutMinutes(serverTimeoutMinutes)
        }

        /**
         * Alias for [Builder.serverTimeoutMinutes].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun serverTimeoutMinutes(serverTimeoutMinutes: Long) =
            serverTimeoutMinutes(serverTimeoutMinutes as Long?)

        /**
         * Alias for calling [Builder.serverTimeoutMinutes] with
         * `serverTimeoutMinutes.orElse(null)`.
         */
        fun serverTimeoutMinutes(serverTimeoutMinutes: Optional<Long>) =
            serverTimeoutMinutes(serverTimeoutMinutes.getOrNull())

        /**
         * Sets [Builder.serverTimeoutMinutes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serverTimeoutMinutes] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun serverTimeoutMinutes(serverTimeoutMinutes: JsonField<Long>) = apply {
            body.serverTimeoutMinutes(serverTimeoutMinutes)
        }

        /**
         * Determines whether to use priority capacity (if available) or standard capacity for this
         * request.
         *
         * Anthropic offers different levels of service for your API requests. See
         * [service-tiers](https://platform.claude.com/docs/en/api/service-tiers) for details.
         */
        fun serviceTier(serviceTier: ServiceTier) = apply { body.serviceTier(serviceTier) }

        /**
         * Sets [Builder.serviceTier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serviceTier] with a well-typed [ServiceTier] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun serviceTier(serviceTier: JsonField<ServiceTier>) = apply {
            body.serviceTier(serviceTier)
        }

        /**
         * The inference speed mode for this request. `"fast"` enables high output-tokens-per-second
         * inference.
         *
         * Some models require the `fast-mode-2026-02-01` beta header when `speed` is `"fast"`. See
         * [fast mode](https://platform.claude.com/docs/en/build-with-claude/fast-mode) for which
         * models.
         */
        fun speed(speed: Speed?) = apply { body.speed(speed) }

        /** Alias for calling [Builder.speed] with `speed.orElse(null)`. */
        fun speed(speed: Optional<Speed>) = speed(speed.getOrNull())

        /**
         * Sets [Builder.speed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.speed] with a well-typed [Speed] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun speed(speed: JsonField<Speed>) = apply { body.speed(speed) }

        /**
         * Custom text sequences that will cause the model to stop generating.
         *
         * Our models will normally stop when they have naturally completed their turn, which will
         * result in a response `stop_reason` of `"end_turn"`.
         *
         * If you want the model to stop generating when it encounters custom strings of text, you
         * can use the `stop_sequences` parameter. If the model encounters one of the custom
         * sequences, the response `stop_reason` value will be `"stop_sequence"` and the response
         * `stop_sequence` value will contain the matched stop sequence.
         */
        fun stopSequences(stopSequences: List<String>) = apply { body.stopSequences(stopSequences) }

        /**
         * Sets [Builder.stopSequences] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stopSequences] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stopSequences(stopSequences: JsonField<List<String>>) = apply {
            body.stopSequences(stopSequences)
        }

        /**
         * Adds a single [String] to [stopSequences].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addStopSequence(stopSequence: String) = apply { body.addStopSequence(stopSequence) }

        /**
         * System prompt.
         *
         * A system prompt is a way of providing context and instructions to Claude, such as
         * specifying a particular goal or role. See our
         * [guide to system prompts](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role).
         */
        fun system(system: System) = apply { body.system(system) }

        /**
         * Sets [Builder.system] to an arbitrary JSON value.
         *
         * You should usually call [Builder.system] with a well-typed [System] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun system(system: JsonField<System>) = apply { body.system(system) }

        /** Alias for calling [system] with `System.ofString(string)`. */
        fun system(string: String) = apply { body.system(string) }

        /** Alias for calling [system] with `System.ofBetaTextBlockParams(betaTextBlockParams)`. */
        fun systemOfBetaTextBlockParams(betaTextBlockParams: List<BetaTextBlockParam>) = apply {
            body.systemOfBetaTextBlockParams(betaTextBlockParams)
        }

        /**
         * Configuration for Claude's thinking.
         *
         * With `{"type": "adaptive"}`, Claude decides when and how much to think. With `{"type":
         * "enabled"}` (manual extended thinking), you set a `budget_tokens` of at least 1,024.
         * Thinking tokens count toward your `max_tokens` limit.
         *
         * Which `type` values are accepted, and what happens when you omit `thinking`, depend on
         * the model. See
         * [thinking](https://platform.claude.com/docs/en/build-with-claude/thinking#configuring-thinking)
         * for each model's behavior.
         */
        fun thinking(thinking: BetaThinkingConfigParam) = apply { body.thinking(thinking) }

        /**
         * Sets [Builder.thinking] to an arbitrary JSON value.
         *
         * You should usually call [Builder.thinking] with a well-typed [BetaThinkingConfigParam]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun thinking(thinking: JsonField<BetaThinkingConfigParam>) = apply {
            body.thinking(thinking)
        }

        /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofEnabled(enabled)`. */
        fun thinking(enabled: BetaThinkingConfigEnabled) = apply { body.thinking(enabled) }

        /**
         * Alias for calling [thinking] with the following:
         * ```java
         * BetaThinkingConfigEnabled.builder()
         *     .budgetTokens(budgetTokens)
         *     .build()
         * ```
         */
        fun enabledThinking(budgetTokens: Long) = apply { body.enabledThinking(budgetTokens) }

        /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofDisabled(disabled)`. */
        fun thinking(disabled: BetaThinkingConfigDisabled) = apply { body.thinking(disabled) }

        /**
         * Alias for calling [thinking] with `BetaThinkingConfigParam.ofBetweenTools(betweenTools)`.
         */
        fun thinking(betweenTools: BetaThinkingConfigBetweenTools) = apply {
            body.thinking(betweenTools)
        }

        /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofAdaptive(adaptive)`. */
        fun thinking(adaptive: BetaThinkingConfigAdaptive) = apply { body.thinking(adaptive) }

        /**
         * Server-held conversation state (a Thread). `{"type": "create"}` asks the server to hold
         * this conversation's state under the response's `id`; `{"type": "continue",
         * "previous_message_id": ...}` resumes from a previous response so only the new turn's
         * messages are sent. The response shape is unchanged.
         */
        fun thread(thread: BetaMessageThreadParam?) = apply { body.thread(thread) }

        /** Alias for calling [Builder.thread] with `thread.orElse(null)`. */
        fun thread(thread: Optional<BetaMessageThreadParam>) = thread(thread.getOrNull())

        /**
         * Sets [Builder.thread] to an arbitrary JSON value.
         *
         * You should usually call [Builder.thread] with a well-typed [BetaMessageThreadParam] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun thread(thread: JsonField<BetaMessageThreadParam>) = apply { body.thread(thread) }

        /** Alias for calling [thread] with `BetaMessageThreadParam.ofCreate(create)`. */
        fun thread(create: BetaThreadCreateParams) = apply { body.thread(create) }

        /** Alias for calling [thread] with `BetaMessageThreadParam.ofContinue(continue_)`. */
        fun thread(continue_: BetaThreadContinueParams) = apply { body.thread(continue_) }

        /**
         * Alias for calling [thread] with the following:
         * ```java
         * BetaThreadContinueParams.builder()
         *     .previousMessageId(previousMessageId)
         *     .build()
         * ```
         */
        fun continueThread(previousMessageId: String) = apply {
            body.continueThread(previousMessageId)
        }

        /**
         * How the model should use the provided tools. The model can use a specific tool, any
         * available tool, decide by itself, or not use tools at all.
         */
        fun toolChoice(toolChoice: BetaToolChoice) = apply { body.toolChoice(toolChoice) }

        /**
         * Sets [Builder.toolChoice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolChoice] with a well-typed [BetaToolChoice] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun toolChoice(toolChoice: JsonField<BetaToolChoice>) = apply {
            body.toolChoice(toolChoice)
        }

        /** Alias for calling [toolChoice] with `BetaToolChoice.ofAuto(auto)`. */
        fun toolChoice(auto: BetaToolChoiceAuto) = apply { body.toolChoice(auto) }

        /** Alias for calling [toolChoice] with `BetaToolChoice.ofAny(any)`. */
        fun toolChoice(any: BetaToolChoiceAny) = apply { body.toolChoice(any) }

        /** Alias for calling [toolChoice] with `BetaToolChoice.ofTool(tool)`. */
        fun toolChoice(tool: BetaToolChoiceTool) = apply { body.toolChoice(tool) }

        /**
         * Alias for calling [toolChoice] with the following:
         * ```java
         * BetaToolChoiceTool.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun toolToolChoice(name: String) = apply { body.toolToolChoice(name) }

        /** Alias for calling [toolChoice] with `BetaToolChoice.ofNone(none)`. */
        fun toolChoice(none: BetaToolChoiceNone) = apply { body.toolChoice(none) }

        /**
         * Definitions of tools that the model may use.
         *
         * If you include `tools` in your API request, the model may return `tool_use` content
         * blocks that represent the model's use of those tools. You can then run those tools using
         * the tool input generated by the model and then optionally return results back to the
         * model using `tool_result` content blocks.
         *
         * There are two types of tools: **client tools** and **server tools**. The behavior
         * described below applies to client tools. For
         * [server tools](https://platform.claude.com/docs/en/agents-and-tools/tool-use/server-tools),
         * see their individual documentation as each has its own behavior (e.g., the
         * [web search tool](https://platform.claude.com/docs/en/agents-and-tools/tool-use/web-search-tool)).
         *
         * Each tool definition includes:
         * * `name`: Name of the tool.
         * * `description`: Optional, but strongly-recommended description of the tool.
         * * `input_schema`: [JSON schema](https://json-schema.org/draft/2020-12) for the tool
         *   `input` shape that the model will produce in `tool_use` output content blocks.
         *
         * For example, if you defined `tools` as:
         * ```json
         * [
         *   {
         *     "name": "get_stock_price",
         *     "description": "Get the current stock price for a given ticker symbol.",
         *     "input_schema": {
         *       "type": "object",
         *       "properties": {
         *         "ticker": {
         *           "type": "string",
         *           "description": "The stock ticker symbol, e.g. AAPL for Apple Inc."
         *         }
         *       },
         *       "required": ["ticker"]
         *     }
         *   }
         * ]
         * ```
         *
         * And then asked the model "What's the S&P 500 at today?", the model might produce
         * `tool_use` content blocks in the response like this:
         * ```json
         * [
         *   {
         *     "type": "tool_use",
         *     "id": "toolu_01D7FLrfh4GYq7yT1ULFeyMV",
         *     "name": "get_stock_price",
         *     "input": { "ticker": "^GSPC" }
         *   }
         * ]
         * ```
         *
         * You might then run your `get_stock_price` tool with `{"ticker": "^GSPC"}` as an input,
         * and return the following back to the model in a subsequent `user` message:
         * ```json
         * [
         *   {
         *     "type": "tool_result",
         *     "tool_use_id": "toolu_01D7FLrfh4GYq7yT1ULFeyMV",
         *     "content": "259.75 USD"
         *   }
         * ]
         * ```
         *
         * Tools can be used for workflows that include running client-side tools and functions, or
         * more generally whenever you want the model to produce a particular JSON structure of
         * output.
         *
         * See our [guide](https://platform.claude.com/docs/en/agents-and-tools/tool-use/overview)
         * for more details.
         */
        fun tools(tools: List<BetaToolUnion>) = apply { body.tools(tools) }

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed `List<BetaToolUnion>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun tools(tools: JsonField<List<BetaToolUnion>>) = apply { body.tools(tools) }

        /**
         * Adds a single [BetaToolUnion] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: BetaToolUnion) = apply { body.addTool(tool) }

        /** Alias for calling [addTool] with `tool.toParam()`. */
        fun addTool(tool: BetaResponseToolUnion) = apply { body.addTool(tool) }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofBetaResponseTool(betaResponseTool)`.
         */
        fun addTool(betaResponseTool: BetaResponseTool) = apply { body.addTool(betaResponseTool) }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolBash20241022(toolBash20241022)`.
         */
        fun addTool(toolBash20241022: BetaToolBash20241022) = apply {
            body.addTool(toolBash20241022)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolBash20250124(toolBash20250124)`.
         */
        fun addTool(toolBash20250124: BetaToolBash20250124) = apply {
            body.addTool(toolBash20250124)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofCodeExecutionTool20250522(codeExecutionTool20250522)`.
         */
        fun addTool(codeExecutionTool20250522: BetaCodeExecutionTool20250522) = apply {
            body.addTool(codeExecutionTool20250522)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofCodeExecutionTool20250825(codeExecutionTool20250825)`.
         */
        fun addTool(codeExecutionTool20250825: BetaCodeExecutionTool20250825) = apply {
            body.addTool(codeExecutionTool20250825)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofCodeExecutionTool20260120(codeExecutionTool20260120)`.
         */
        fun addTool(codeExecutionTool20260120: BetaCodeExecutionTool20260120) = apply {
            body.addTool(codeExecutionTool20260120)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofCodeExecutionTool20260521(codeExecutionTool20260521)`.
         */
        fun addTool(codeExecutionTool20260521: BetaCodeExecutionTool20260521) = apply {
            body.addTool(codeExecutionTool20260521)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofBrowserToolset20260801(browserToolset20260801)`.
         */
        fun addTool(browserToolset20260801: BetaBrowserToolset20260801) = apply {
            body.addTool(browserToolset20260801)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolComputerUse20241022(toolComputerUse20241022)`.
         */
        fun addTool(toolComputerUse20241022: BetaToolComputerUse20241022) = apply {
            body.addTool(toolComputerUse20241022)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofMemoryTool20250818(memoryTool20250818)`.
         */
        fun addTool(memoryTool20250818: BetaMemoryTool20250818) = apply {
            body.addTool(memoryTool20250818)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolComputerUse20250124(toolComputerUse20250124)`.
         */
        fun addTool(toolComputerUse20250124: BetaToolComputerUse20250124) = apply {
            body.addTool(toolComputerUse20250124)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolTextEditor20241022(toolTextEditor20241022)`.
         */
        fun addTool(toolTextEditor20241022: BetaToolTextEditor20241022) = apply {
            body.addTool(toolTextEditor20241022)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolComputerUse20251124(toolComputerUse20251124)`.
         */
        fun addTool(toolComputerUse20251124: BetaToolComputerUse20251124) = apply {
            body.addTool(toolComputerUse20251124)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofComputerToolset20260801(computerToolset20260801)`.
         */
        fun addTool(computerToolset20260801: BetaComputerToolset20260801) = apply {
            body.addTool(computerToolset20260801)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolTextEditor20250124(toolTextEditor20250124)`.
         */
        fun addTool(toolTextEditor20250124: BetaToolTextEditor20250124) = apply {
            body.addTool(toolTextEditor20250124)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolTextEditor20250429(toolTextEditor20250429)`.
         */
        fun addTool(toolTextEditor20250429: BetaToolTextEditor20250429) = apply {
            body.addTool(toolTextEditor20250429)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolTextEditor20250728(toolTextEditor20250728)`.
         */
        fun addTool(toolTextEditor20250728: BetaToolTextEditor20250728) = apply {
            body.addTool(toolTextEditor20250728)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebSearchTool20250305(webSearchTool20250305)`.
         */
        fun addTool(webSearchTool20250305: BetaWebSearchTool20250305) = apply {
            body.addTool(webSearchTool20250305)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebFetchTool20250910(webFetchTool20250910)`.
         */
        fun addTool(webFetchTool20250910: BetaWebFetchTool20250910) = apply {
            body.addTool(webFetchTool20250910)
        }

        /**
         * Adds a single [BetaTool] to [tools] where the JSON schema describing the tool's
         * parameters is derived from the fields of a given class. Local validation of that JSON
         * schema can be performed to check if the schema is likely to pass remote validation by the
         * AI model. By default, local validation is enabled; disable it by setting
         * [localValidation] to [JsonSchemaLocalValidation.NO].
         *
         * @throws IllegalArgumentException If local validation is enabled, but it fails because a
         *   valid JSON schema cannot be derived from the given class; or if the given class is a
         *   non-static inner class, a local class or an anonymous class. The kind of class is
         *   checked even when [localValidation] is [JsonSchemaLocalValidation.NO].
         * @see addTool
         */
        @JvmOverloads
        fun addTool(
            toolParametersType: Class<*>,
            localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
        ) = apply { addTool(BetaRunnableTool.ofSupplier(toolParametersType, localValidation)) }

        /**
         * Adds a runnable tool to [tools]. The tool definition is sent to the API; when the model
         * calls the tool, [com.anthropic.helpers.BetaToolRunner] invokes [tool]'s function with the
         * parsed tool input.
         */
        fun addTool(tool: BetaRunnableTool) = apply {
            runnableTools.add(tool)
            addTool(tool.definition())
        }

        /**
         * Adds an MCP tool to [tools]. The tool definition is sent to the API; when the model calls
         * the tool, [tool]'s runner is invoked with the tool input as a JSON-encoded string.
         *
         * Produced by `com.anthropic.mcp.BetaMcp.mcpTool` from the `anthropic-java-mcp` module.
         */
        fun addTool(tool: McpBetaTool) = apply { addTool(BetaRunnableTool.ofMcp(tool)) }

        /** Adds multiple MCP tools to [tools]. See [addTool] for details. */
        fun addTools(tools: List<McpBetaTool>) = apply { tools.forEach { addTool(it) } }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebSearchTool20260209(webSearchTool20260209)`.
         */
        fun addTool(webSearchTool20260209: BetaWebSearchTool20260209) = apply {
            body.addTool(webSearchTool20260209)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebFetchTool20260209(webFetchTool20260209)`.
         */
        fun addTool(webFetchTool20260209: BetaWebFetchTool20260209) = apply {
            body.addTool(webFetchTool20260209)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebFetchTool20260309(webFetchTool20260309)`.
         */
        fun addTool(webFetchTool20260309: BetaWebFetchTool20260309) = apply {
            body.addTool(webFetchTool20260309)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebSearchTool20260318(webSearchTool20260318)`.
         */
        fun addTool(webSearchTool20260318: BetaWebSearchTool20260318) = apply {
            body.addTool(webSearchTool20260318)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebFetchTool20260318(webFetchTool20260318)`.
         */
        fun addTool(webFetchTool20260318: BetaWebFetchTool20260318) = apply {
            body.addTool(webFetchTool20260318)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofAdvisorTool20260301(advisorTool20260301)`.
         */
        fun addTool(advisorTool20260301: BetaAdvisorTool20260301) = apply {
            body.addTool(advisorTool20260301)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolSearchToolBm25_20251119(toolSearchToolBm25_20251119)`.
         */
        fun addTool(toolSearchToolBm25_20251119: BetaToolSearchToolBm25_20251119) = apply {
            body.addTool(toolSearchToolBm25_20251119)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolSearchToolRegex20251119(toolSearchToolRegex20251119)`.
         */
        fun addTool(toolSearchToolRegex20251119: BetaToolSearchToolRegex20251119) = apply {
            body.addTool(toolSearchToolRegex20251119)
        }

        /** Alias for calling [addTool] with `BetaResponseToolUnion.ofMcpToolset(mcpToolset)`. */
        fun addTool(mcpToolset: BetaMcpToolset) = apply { body.addTool(mcpToolset) }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWaitTool20261101(waitTool20261101)`.
         */
        fun addTool(waitTool20261101: BetaWaitTool20261101) = apply {
            body.addTool(waitTool20261101)
        }

        /** Alias for calling [addTool] with `BetaToolUnion.ofBetaTool(betaTool)`. */
        fun addTool(betaTool: BetaTool) = apply { body.addTool(betaTool) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [MessageCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .maxTokens()
         * .messages()
         * .model()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MessageCreateParams =
            MessageCreateParams(
                runnableTools.toImmutable(),
                betas?.toImmutable(),
                userProfileId,
                workspaceId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put("anthropic-beta", it.joinToString(","))
                    }
                }
                userProfileId?.let { put("anthropic-user-profile-id", it) }
                workspaceId?.let { put("anthropic-workspace-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.messages.create",
            route = "/v1/messages",
            requestAttributes = { clientHeaders ->
                Attributes.builder()
                    .put("gen_ai.operation.name", "chat")
                    .putField(
                        AttributeKey.stringKey("gen_ai.request.model"),
                        _model().asKnown().getOrNull()?._value(),
                    )
                    .putField(AttributeKey.longKey("gen_ai.request.max_tokens"), _maxTokens())
                    .putField(
                        AttributeKey.stringKey("gen_ai.request.reasoning.level"),
                        _outputConfig()
                            .asKnown()
                            .getOrNull()
                            ?._effort()
                            ?.asKnown()
                            ?.getOrNull()
                            ?._value(),
                    )
                    .putField(
                        AttributeKey.stringKey("anthropic.request.service_tier"),
                        _serviceTier().asKnown().getOrNull()?._value(),
                    )
                    .putField(
                        AttributeKey.stringKey("anthropic.thinking.type"),
                        _thinking().asKnown().getOrNull()?.let { union ->
                            union.enabled().getOrNull()?._type()
                                ?: union.disabled().getOrNull()?._type()
                                ?: union.betweenTools().getOrNull()?._type()
                                ?: union.adaptive().getOrNull()?._type()
                        },
                    )
                    .putField(
                        AttributeKey.longKey("anthropic.thinking.budget_tokens"),
                        _thinking().asKnown().getOrNull()?.let { union ->
                            union.enabled().getOrNull()?._budgetTokens()
                        },
                    )
                    .putHeader(
                        AttributeKey.stringArrayKey("anthropic.beta"),
                        _headers().values("anthropic-beta").ifEmpty {
                            clientHeaders.values("anthropic-beta")
                        },
                    )
                    .build()
            },
            streamAttribute = "gen_ai.request.stream",
            responseAttributes = { response ->
                if (response is BetaMessage) {
                    Attributes.builder()
                        .putField(AttributeKey.stringKey("gen_ai.response.id"), response._id())
                        .putField(
                            AttributeKey.stringKey("gen_ai.response.model"),
                            response._model().asKnown().getOrNull()?._value(),
                        )
                        .putField(
                            AttributeKey.stringKey("anthropic.response.service_tier"),
                            response
                                ._usage()
                                .asKnown()
                                .getOrNull()
                                ?._serviceTier()
                                ?.asKnown()
                                ?.getOrNull()
                                ?._value(),
                        )
                        .putField(
                            AttributeKey.longKey("gen_ai.usage.reasoning.output_tokens"),
                            response
                                ._usage()
                                .asKnown()
                                .getOrNull()
                                ?._outputTokensDetails()
                                ?.asKnown()
                                ?.getOrNull()
                                ?._thinkingTokens(),
                        )
                        .putField(
                            AttributeKey.stringKey("anthropic.message.stop_reason"),
                            response._stopReason().asKnown().getOrNull()?._value(),
                        )
                        .putField(
                            AttributeKey.stringKey("anthropic.message.stop_details.category"),
                            response._stopDetails().asKnown().getOrNull()?.let { union ->
                                union
                                    .refusal()
                                    .getOrNull()
                                    ?._category()
                                    ?.asKnown()
                                    ?.getOrNull()
                                    ?._value()
                            },
                        )
                        .putSums(
                            fields = mapOf("usage" to response._usage()),
                            over = "usage.iterations",
                            types = setOf("message", "fallback_message"),
                            otherwise = "usage",
                            attributes =
                                mapOf(
                                    "gen_ai.usage.input_tokens" to
                                        listOf(
                                            "input_tokens",
                                            "cache_read_input_tokens",
                                            "cache_creation_input_tokens",
                                        ),
                                    "gen_ai.usage.output_tokens" to listOf("output_tokens"),
                                    "gen_ai.usage.cache_read.input_tokens" to
                                        listOf("cache_read_input_tokens"),
                                    "gen_ai.usage.cache_write.input_tokens" to
                                        listOf("cache_creation_input_tokens"),
                                    "anthropic.usage.cache_creation.ephemeral_5m_input_tokens" to
                                        listOf("cache_creation.ephemeral_5m_input_tokens"),
                                    "anthropic.usage.cache_creation.ephemeral_1h_input_tokens" to
                                        listOf("cache_creation.ephemeral_1h_input_tokens"),
                                ),
                        )
                        .build()
                } else {
                    Attributes.empty()
                }
            },
        )

    /**
     * The parameters of a request for the next message in a conversation.
     *
     * See the
     * [Messages API guide](https://platform.claude.com/docs/en/build-with-claude/working-with-messages#basic-request-and-response)
     * to learn more about requests and responses.
     */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val maxTokens: JsonField<Long>,
        private val messages: JsonField<List<BetaMessageParam>>,
        private val model: JsonField<Model>,
        private val billingPolicy: JsonField<BetaBillingPolicy>,
        private val cacheControl: JsonField<BetaCacheControlEphemeral>,
        private val compaction: JsonField<BetaCompactionConfig>,
        private val container: JsonField<Container>,
        private val contextManagement: JsonField<BetaContextManagementConfig>,
        private val diagnostics: JsonField<BetaDiagnosticsParam>,
        private val fallbackCreditToken: JsonField<FallbackCreditToken>,
        private val fallbacks: JsonField<BetaFallbacksParam>,
        private val inferenceGeo: JsonField<String>,
        private val mcpServers: JsonField<List<BetaRequestMcpServerUrlDefinition>>,
        private val metadata: JsonField<BetaMetadata>,
        private val outputConfig: JsonField<BetaOutputConfig>,
        private val outputFormat: JsonField<BetaJsonOutputFormat>,
        private val resumption: JsonField<BetaResumptionParam>,
        private val serverTimeoutMinutes: JsonField<Long>,
        private val serviceTier: JsonField<ServiceTier>,
        private val speed: JsonField<Speed>,
        private val stopSequences: JsonField<List<String>>,
        private val system: JsonField<System>,
        private val thinking: JsonField<BetaThinkingConfigParam>,
        private val thread: JsonField<BetaMessageThreadParam>,
        private val toolChoice: JsonField<BetaToolChoice>,
        private val tools: JsonField<List<BetaToolUnion>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("max_tokens")
            @ExcludeMissing
            maxTokens: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("messages")
            @ExcludeMissing
            messages: JsonField<List<BetaMessageParam>> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
            @JsonProperty("billing_policy")
            @ExcludeMissing
            billingPolicy: JsonField<BetaBillingPolicy> = JsonMissing.of(),
            @JsonProperty("cache_control")
            @ExcludeMissing
            cacheControl: JsonField<BetaCacheControlEphemeral> = JsonMissing.of(),
            @JsonProperty("compaction")
            @ExcludeMissing
            compaction: JsonField<BetaCompactionConfig> = JsonMissing.of(),
            @JsonProperty("container")
            @ExcludeMissing
            container: JsonField<Container> = JsonMissing.of(),
            @JsonProperty("context_management")
            @ExcludeMissing
            contextManagement: JsonField<BetaContextManagementConfig> = JsonMissing.of(),
            @JsonProperty("diagnostics")
            @ExcludeMissing
            diagnostics: JsonField<BetaDiagnosticsParam> = JsonMissing.of(),
            @JsonProperty("fallback_credit_token")
            @ExcludeMissing
            fallbackCreditToken: JsonField<FallbackCreditToken> = JsonMissing.of(),
            @JsonProperty("fallbacks")
            @ExcludeMissing
            fallbacks: JsonField<BetaFallbacksParam> = JsonMissing.of(),
            @JsonProperty("inference_geo")
            @ExcludeMissing
            inferenceGeo: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mcp_servers")
            @ExcludeMissing
            mcpServers: JsonField<List<BetaRequestMcpServerUrlDefinition>> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<BetaMetadata> = JsonMissing.of(),
            @JsonProperty("output_config")
            @ExcludeMissing
            outputConfig: JsonField<BetaOutputConfig> = JsonMissing.of(),
            @JsonProperty("output_format")
            @ExcludeMissing
            outputFormat: JsonField<BetaJsonOutputFormat> = JsonMissing.of(),
            @JsonProperty("resumption")
            @ExcludeMissing
            resumption: JsonField<BetaResumptionParam> = JsonMissing.of(),
            @JsonProperty("server_timeout_minutes")
            @ExcludeMissing
            serverTimeoutMinutes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("service_tier")
            @ExcludeMissing
            serviceTier: JsonField<ServiceTier> = JsonMissing.of(),
            @JsonProperty("speed") @ExcludeMissing speed: JsonField<Speed> = JsonMissing.of(),
            @JsonProperty("stop_sequences")
            @ExcludeMissing
            stopSequences: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("system") @ExcludeMissing system: JsonField<System> = JsonMissing.of(),
            @JsonProperty("thinking")
            @ExcludeMissing
            thinking: JsonField<BetaThinkingConfigParam> = JsonMissing.of(),
            @JsonProperty("thread")
            @ExcludeMissing
            thread: JsonField<BetaMessageThreadParam> = JsonMissing.of(),
            @JsonProperty("tool_choice")
            @ExcludeMissing
            toolChoice: JsonField<BetaToolChoice> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<BetaToolUnion>> = JsonMissing.of(),
        ) : this(
            maxTokens,
            messages,
            model,
            billingPolicy,
            cacheControl,
            compaction,
            container,
            contextManagement,
            diagnostics,
            fallbackCreditToken,
            fallbacks,
            inferenceGeo,
            mcpServers,
            metadata,
            outputConfig,
            outputFormat,
            resumption,
            serverTimeoutMinutes,
            serviceTier,
            speed,
            stopSequences,
            system,
            thinking,
            thread,
            toolChoice,
            tools,
            mutableMapOf(),
        )

        /**
         * The maximum number of tokens to generate before stopping.
         *
         * Note that our models may stop _before_ reaching this maximum. The limit applies to each
         * call to the requested model. A request that uses server tools can call the model more
         * than once, so `usage.output_tokens` can exceed `max_tokens`.
         *
         * Set to `0` to populate the
         * [prompt cache](https://platform.claude.com/docs/en/build-with-claude/prompt-caching#pre-warming-the-cache)
         * without generating a response.
         *
         * Different models have different maximum values for this parameter. See
         * [models](https://platform.claude.com/docs/en/about-claude/models/overview) for details.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun maxTokens(): Long = maxTokens.getRequired("max_tokens")

        /**
         * Input messages.
         *
         * Our models are trained to operate on alternating `user` and `assistant` conversational
         * turns. When creating a new `Message`, you specify the prior conversational turns with the
         * `messages` parameter, and the model then generates the next `Message` in the
         * conversation. Consecutive `user` or `assistant` turns in your request will be combined
         * into a single turn.
         *
         * Each input message must be an object with a `role` and `content`. You can specify a
         * single `user`-role message, or you can include multiple `user` and `assistant` messages.
         *
         * If the final message uses the `assistant` role, the response content will continue
         * immediately from the content in that message. This can be used to constrain part of the
         * model's response. This is called prefill. On models that don't support prefill, creating
         * a message that ends with a partial `assistant` response returns a 400 error. See
         * [Prefill not supported](https://platform.claude.com/docs/en/api/errors#prefill-not-supported).
         *
         * Example with a single `user` message:
         * ```json
         * [{"role": "user", "content": "Hello, Claude"}]
         * ```
         *
         * Example with multiple conversational turns:
         * ```json
         * [
         *   {"role": "user", "content": "Hello there."},
         *   {"role": "assistant", "content": "Hi, I'm Claude. How can I help you?"},
         *   {"role": "user", "content": "Can you explain LLMs in plain English?"},
         * ]
         * ```
         *
         * Example with a partially-filled response from Claude, for models that support prefill:
         * ```json
         * [
         *   {"role": "user", "content": "What's the Greek name for Sun? (A) Sol (B) Helios (C) Sun"},
         *   {"role": "assistant", "content": "The best answer is ("},
         * ]
         * ```
         *
         * Each input message `content` may be either a single `string` or an array of content
         * blocks, where each block has a specific `type`. Using a `string` for `content` is
         * shorthand for an array of one content block of type `"text"`. The following input
         * messages are equivalent:
         * ```json
         * {"role": "user", "content": "Hello, Claude"}
         * ```
         * ```json
         * {"role": "user", "content": [{"type": "text", "text": "Hello, Claude"}]}
         * ```
         *
         * See
         * [input examples](https://platform.claude.com/docs/en/build-with-claude/working-with-messages).
         *
         * Note that if you want to include a
         * [system prompt](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role),
         * you can use the top-level `system` parameter.
         *
         * There is a limit of 100,000 messages in a single request.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun messages(): List<BetaMessageParam> = messages.getRequired("messages")

        /**
         * The model that will complete your prompt.
         *
         * See [models](https://docs.anthropic.com/en/docs/models-overview) for additional details
         * and options.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun model(): Model = model.getRequired("model")

        /**
         * Declares which organization is billed for this request. `{"type": "billing_policy",
         * "bill_to": "user_profile"}` bills the customer behind the user profile named in the
         * `anthropic-user-profile-id` header, instead of your organization. If that customer has
         * not linked an Anthropic organization to the profile, or has not allowed your organization
         * to bill it, the request is rejected rather than billed to you. Omit the field, or send
         * `"bill_to": "self"` (the default), to be billed as usual.
         *
         * Message Batches does not currently support billing the customer behind a user profile. In
         * a batch, omit the field or send `"bill_to": "self"`. A request in a batch that sets
         * `"bill_to": "user_profile"` gets an `errored` result with an `invalid_request_error`,
         * nobody is billed for it, and the batch's other requests run as usual.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun billingPolicy(): Optional<BetaBillingPolicy> =
            billingPolicy.getOptional("billing_policy")

        /**
         * Top-level cache control automatically applies a cache_control marker to the last
         * cacheable block in the request.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun cacheControl(): Optional<BetaCacheControlEphemeral> =
            cacheControl.getOptional("cache_control")

        /**
         * Compaction configuration.
         *
         * When set on `POST /v1/messages`, the request is a compaction request: the conversation in
         * `messages` is summarized and the response holds only the resulting `compaction` block
         * (`stop_reason` `"compaction"`), which later requests send first in `messages` in place of
         * the messages it summarizes. `POST /v1/messages/count_tokens` accepts this parameter and
         * ignores it: the count it returns is for the conversation in `messages` as sent. Cannot be
         * combined with `context_management`.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun compaction(): Optional<BetaCompactionConfig> = compaction.getOptional("compaction")

        /**
         * Container identifier for reuse across requests.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun container(): Optional<Container> = container.getOptional("container")

        /**
         * Context management configuration.
         *
         * This allows you to control how Claude manages context across multiple requests, such as
         * whether to clear function results or not.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun contextManagement(): Optional<BetaContextManagementConfig> =
            contextManagement.getOptional("context_management")

        /**
         * Request-level diagnostics. Supply `previous_message_id` to have the response include
         * `diagnostics.cache_miss_reason` explaining any prompt-cache divergence from that prior
         * request.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun diagnostics(): Optional<BetaDiagnosticsParam> = diagnostics.getOptional("diagnostics")

        /**
         * The `fallback_credit_token` from a prior refusal's `stop_details`.
         *
         * When a preceding request was refused and returned a `fallback_credit_token`, pass that
         * code here on the retry to have the retry's cache-creation tokens for the prefix that was
         * warm on the refused model billed at the cache-read rate. Must be redeemed by the same
         * organization and workspace, with the same request body (optionally extended by one
         * appended `assistant` message whose content is the partial text — with any trailing
         * whitespace stripped from the final text block — and paired server-tool blocks streamed
         * before the refusal; the appended-assistant form is not available for requests with
         * `output_format` set or forced `tool_choice`), on an eligible fallback model, on the same
         * platform, and within 5 minutes of the refusal; a mismatch is a 400. A token minted
         * mid-server-tool-loop whose partial content was continuable may only be redeemed with the
         * appended-assistant form — if an exact-body retry is rejected with a 400 saying the token
         * must be redeemed by continuing the partial response, retry with the appended-assistant
         * form instead.
         *
         * When the appended-assistant form is used on a model that otherwise disallows
         * assistant-turn prefill, this token also authorizes that one prefill.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun fallbackCreditToken(): Optional<FallbackCreditToken> =
            fallbackCreditToken.getOptional("fallback_credit_token")

        /**
         * Opt-in server-side retry on one or more substitute models when the requested model
         * declines for policy reasons. Tried in order: if the first entry also declines, the second
         * is tried, and so on. Some models don't support fallbacks; on those models, a list of
         * fallback models returns a 400 error. See
         * [Server-side fallback](https://platform.claude.com/docs/en/build-with-claude/refusals-and-fallback#server-side-fallback).
         * The string "default" requests the requested model's server-defined default fallback
         * configuration. On a model that doesn't support fallbacks, the request runs on the
         * requested model alone, so a declined request stays declined.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun fallbacks(): Optional<BetaFallbacksParam> = fallbacks.getOptional("fallbacks")

        /**
         * Specifies the geographic region for inference processing. If not specified, the
         * workspace's `default_inference_geo` is used.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun inferenceGeo(): Optional<String> = inferenceGeo.getOptional("inference_geo")

        /**
         * MCP servers to be utilized in this request
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun mcpServers(): Optional<List<BetaRequestMcpServerUrlDefinition>> =
            mcpServers.getOptional("mcp_servers")

        /**
         * An object describing metadata about the request.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun metadata(): Optional<BetaMetadata> = metadata.getOptional("metadata")

        /**
         * Configuration options for the model's output, such as the output format.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun outputConfig(): Optional<BetaOutputConfig> = outputConfig.getOptional("output_config")

        /**
         * A schema to specify Claude's output format in responses. `output_config.format` replaces
         * this parameter. See
         * [structured outputs](https://platform.claude.com/docs/en/build-with-claude/structured-outputs)
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        @Deprecated(
            "Use `output_config.format` instead. This parameter will be removed in a future release."
        )
        fun outputFormat(): Optional<BetaJsonOutputFormat> =
            outputFormat.getOptional("output_format")

        /**
         * With `{"type": "enabled"}`, a response that stops at `max_tokens`, the server timeout,
         * `pause_turn` or a refusal leaves any incomplete block out of `content`, and
         * `stop_details.resumption` says whether a token continues the turn. After a refusal, the
         * token is for another model. `{"type": "disabled"}`, the default, returns no token.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun resumption(): Optional<BetaResumptionParam> = resumption.getOptional("resumption")

        /**
         * How many minutes the server works on the request: an integer from 15 to 60. The default
         * is 60. The value is an upper bound and is not precise. A request that is still running at
         * the timeout ends in a `timeout_error`. With `resumption` enabled, it ends with
         * `stop_reason: "server_timeout"` instead, unless it has no new output or the server cannot
         * stop it cleanly. A client that enables `resumption` can set its own timeout to the same
         * value.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun serverTimeoutMinutes(): Optional<Long> =
            serverTimeoutMinutes.getOptional("server_timeout_minutes")

        /**
         * Determines whether to use priority capacity (if available) or standard capacity for this
         * request.
         *
         * Anthropic offers different levels of service for your API requests. See
         * [service-tiers](https://platform.claude.com/docs/en/api/service-tiers) for details.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun serviceTier(): Optional<ServiceTier> = serviceTier.getOptional("service_tier")

        /**
         * The inference speed mode for this request. `"fast"` enables high output-tokens-per-second
         * inference.
         *
         * Some models require the `fast-mode-2026-02-01` beta header when `speed` is `"fast"`. See
         * [fast mode](https://platform.claude.com/docs/en/build-with-claude/fast-mode) for which
         * models.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun speed(): Optional<Speed> = speed.getOptional("speed")

        /**
         * Custom text sequences that will cause the model to stop generating.
         *
         * Our models will normally stop when they have naturally completed their turn, which will
         * result in a response `stop_reason` of `"end_turn"`.
         *
         * If you want the model to stop generating when it encounters custom strings of text, you
         * can use the `stop_sequences` parameter. If the model encounters one of the custom
         * sequences, the response `stop_reason` value will be `"stop_sequence"` and the response
         * `stop_sequence` value will contain the matched stop sequence.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun stopSequences(): Optional<List<String>> = stopSequences.getOptional("stop_sequences")

        /**
         * System prompt.
         *
         * A system prompt is a way of providing context and instructions to Claude, such as
         * specifying a particular goal or role. See our
         * [guide to system prompts](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role).
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun system(): Optional<System> = system.getOptional("system")

        /**
         * Configuration for Claude's thinking.
         *
         * With `{"type": "adaptive"}`, Claude decides when and how much to think. With `{"type":
         * "enabled"}` (manual extended thinking), you set a `budget_tokens` of at least 1,024.
         * Thinking tokens count toward your `max_tokens` limit.
         *
         * Which `type` values are accepted, and what happens when you omit `thinking`, depend on
         * the model. See
         * [thinking](https://platform.claude.com/docs/en/build-with-claude/thinking#configuring-thinking)
         * for each model's behavior.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun thinking(): Optional<BetaThinkingConfigParam> = thinking.getOptional("thinking")

        /**
         * Server-held conversation state (a Thread). `{"type": "create"}` asks the server to hold
         * this conversation's state under the response's `id`; `{"type": "continue",
         * "previous_message_id": ...}` resumes from a previous response so only the new turn's
         * messages are sent. The response shape is unchanged.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun thread(): Optional<BetaMessageThreadParam> = thread.getOptional("thread")

        /**
         * How the model should use the provided tools. The model can use a specific tool, any
         * available tool, decide by itself, or not use tools at all.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun toolChoice(): Optional<BetaToolChoice> = toolChoice.getOptional("tool_choice")

        /**
         * Definitions of tools that the model may use.
         *
         * If you include `tools` in your API request, the model may return `tool_use` content
         * blocks that represent the model's use of those tools. You can then run those tools using
         * the tool input generated by the model and then optionally return results back to the
         * model using `tool_result` content blocks.
         *
         * There are two types of tools: **client tools** and **server tools**. The behavior
         * described below applies to client tools. For
         * [server tools](https://platform.claude.com/docs/en/agents-and-tools/tool-use/server-tools),
         * see their individual documentation as each has its own behavior (e.g., the
         * [web search tool](https://platform.claude.com/docs/en/agents-and-tools/tool-use/web-search-tool)).
         *
         * Each tool definition includes:
         * * `name`: Name of the tool.
         * * `description`: Optional, but strongly-recommended description of the tool.
         * * `input_schema`: [JSON schema](https://json-schema.org/draft/2020-12) for the tool
         *   `input` shape that the model will produce in `tool_use` output content blocks.
         *
         * For example, if you defined `tools` as:
         * ```json
         * [
         *   {
         *     "name": "get_stock_price",
         *     "description": "Get the current stock price for a given ticker symbol.",
         *     "input_schema": {
         *       "type": "object",
         *       "properties": {
         *         "ticker": {
         *           "type": "string",
         *           "description": "The stock ticker symbol, e.g. AAPL for Apple Inc."
         *         }
         *       },
         *       "required": ["ticker"]
         *     }
         *   }
         * ]
         * ```
         *
         * And then asked the model "What's the S&P 500 at today?", the model might produce
         * `tool_use` content blocks in the response like this:
         * ```json
         * [
         *   {
         *     "type": "tool_use",
         *     "id": "toolu_01D7FLrfh4GYq7yT1ULFeyMV",
         *     "name": "get_stock_price",
         *     "input": { "ticker": "^GSPC" }
         *   }
         * ]
         * ```
         *
         * You might then run your `get_stock_price` tool with `{"ticker": "^GSPC"}` as an input,
         * and return the following back to the model in a subsequent `user` message:
         * ```json
         * [
         *   {
         *     "type": "tool_result",
         *     "tool_use_id": "toolu_01D7FLrfh4GYq7yT1ULFeyMV",
         *     "content": "259.75 USD"
         *   }
         * ]
         * ```
         *
         * Tools can be used for workflows that include running client-side tools and functions, or
         * more generally whenever you want the model to produce a particular JSON structure of
         * output.
         *
         * See our [guide](https://platform.claude.com/docs/en/agents-and-tools/tool-use/overview)
         * for more details.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tools(): Optional<List<BetaToolUnion>> = tools.getOptional("tools")

        /**
         * Returns the raw JSON value of [maxTokens].
         *
         * Unlike [maxTokens], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("max_tokens") @ExcludeMissing fun _maxTokens(): JsonField<Long> = maxTokens

        /**
         * Returns the raw JSON value of [messages].
         *
         * Unlike [messages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("messages")
        @ExcludeMissing
        fun _messages(): JsonField<List<BetaMessageParam>> = messages

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

        /**
         * Returns the raw JSON value of [billingPolicy].
         *
         * Unlike [billingPolicy], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("billing_policy")
        @ExcludeMissing
        fun _billingPolicy(): JsonField<BetaBillingPolicy> = billingPolicy

        /**
         * Returns the raw JSON value of [cacheControl].
         *
         * Unlike [cacheControl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("cache_control")
        @ExcludeMissing
        fun _cacheControl(): JsonField<BetaCacheControlEphemeral> = cacheControl

        /**
         * Returns the raw JSON value of [compaction].
         *
         * Unlike [compaction], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("compaction")
        @ExcludeMissing
        fun _compaction(): JsonField<BetaCompactionConfig> = compaction

        /**
         * Returns the raw JSON value of [container].
         *
         * Unlike [container], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("container")
        @ExcludeMissing
        fun _container(): JsonField<Container> = container

        /**
         * Returns the raw JSON value of [contextManagement].
         *
         * Unlike [contextManagement], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("context_management")
        @ExcludeMissing
        fun _contextManagement(): JsonField<BetaContextManagementConfig> = contextManagement

        /**
         * Returns the raw JSON value of [diagnostics].
         *
         * Unlike [diagnostics], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("diagnostics")
        @ExcludeMissing
        fun _diagnostics(): JsonField<BetaDiagnosticsParam> = diagnostics

        /**
         * Returns the raw JSON value of [fallbackCreditToken].
         *
         * Unlike [fallbackCreditToken], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("fallback_credit_token")
        @ExcludeMissing
        fun _fallbackCreditToken(): JsonField<FallbackCreditToken> = fallbackCreditToken

        /**
         * Returns the raw JSON value of [fallbacks].
         *
         * Unlike [fallbacks], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("fallbacks")
        @ExcludeMissing
        fun _fallbacks(): JsonField<BetaFallbacksParam> = fallbacks

        /**
         * Returns the raw JSON value of [inferenceGeo].
         *
         * Unlike [inferenceGeo], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("inference_geo")
        @ExcludeMissing
        fun _inferenceGeo(): JsonField<String> = inferenceGeo

        /**
         * Returns the raw JSON value of [mcpServers].
         *
         * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mcp_servers")
        @ExcludeMissing
        fun _mcpServers(): JsonField<List<BetaRequestMcpServerUrlDefinition>> = mcpServers

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata")
        @ExcludeMissing
        fun _metadata(): JsonField<BetaMetadata> = metadata

        /**
         * Returns the raw JSON value of [outputConfig].
         *
         * Unlike [outputConfig], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("output_config")
        @ExcludeMissing
        fun _outputConfig(): JsonField<BetaOutputConfig> = outputConfig

        /**
         * Returns the raw JSON value of [outputFormat].
         *
         * Unlike [outputFormat], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @Deprecated(
            "Use `output_config.format` instead. This parameter will be removed in a future release."
        )
        @JsonProperty("output_format")
        @ExcludeMissing
        fun _outputFormat(): JsonField<BetaJsonOutputFormat> = outputFormat

        /**
         * Returns the raw JSON value of [resumption].
         *
         * Unlike [resumption], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("resumption")
        @ExcludeMissing
        fun _resumption(): JsonField<BetaResumptionParam> = resumption

        /**
         * Returns the raw JSON value of [serverTimeoutMinutes].
         *
         * Unlike [serverTimeoutMinutes], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("server_timeout_minutes")
        @ExcludeMissing
        fun _serverTimeoutMinutes(): JsonField<Long> = serverTimeoutMinutes

        /**
         * Returns the raw JSON value of [serviceTier].
         *
         * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("service_tier")
        @ExcludeMissing
        fun _serviceTier(): JsonField<ServiceTier> = serviceTier

        /**
         * Returns the raw JSON value of [speed].
         *
         * Unlike [speed], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("speed") @ExcludeMissing fun _speed(): JsonField<Speed> = speed

        /**
         * Returns the raw JSON value of [stopSequences].
         *
         * Unlike [stopSequences], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("stop_sequences")
        @ExcludeMissing
        fun _stopSequences(): JsonField<List<String>> = stopSequences

        /**
         * Returns the raw JSON value of [system].
         *
         * Unlike [system], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("system") @ExcludeMissing fun _system(): JsonField<System> = system

        /**
         * Returns the raw JSON value of [thinking].
         *
         * Unlike [thinking], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("thinking")
        @ExcludeMissing
        fun _thinking(): JsonField<BetaThinkingConfigParam> = thinking

        /**
         * Returns the raw JSON value of [thread].
         *
         * Unlike [thread], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("thread")
        @ExcludeMissing
        fun _thread(): JsonField<BetaMessageThreadParam> = thread

        /**
         * Returns the raw JSON value of [toolChoice].
         *
         * Unlike [toolChoice], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tool_choice")
        @ExcludeMissing
        fun _toolChoice(): JsonField<BetaToolChoice> = toolChoice

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<BetaToolUnion>> = tools

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .maxTokens()
             * .messages()
             * .model()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var maxTokens: JsonField<Long>? = null
            private var messages: JsonField<MutableList<BetaMessageParam>>? = null
            private var model: JsonField<Model>? = null
            private var billingPolicy: JsonField<BetaBillingPolicy> = JsonMissing.of()
            private var cacheControl: JsonField<BetaCacheControlEphemeral> = JsonMissing.of()
            private var compaction: JsonField<BetaCompactionConfig> = JsonMissing.of()
            private var container: JsonField<Container> = JsonMissing.of()
            private var contextManagement: JsonField<BetaContextManagementConfig> = JsonMissing.of()
            private var diagnostics: JsonField<BetaDiagnosticsParam> = JsonMissing.of()
            private var fallbackCreditToken: JsonField<FallbackCreditToken> = JsonMissing.of()
            private var fallbacks: JsonField<BetaFallbacksParam> = JsonMissing.of()
            private var inferenceGeo: JsonField<String> = JsonMissing.of()
            private var mcpServers: JsonField<MutableList<BetaRequestMcpServerUrlDefinition>>? =
                null
            private var metadata: JsonField<BetaMetadata> = JsonMissing.of()
            private var outputConfig: JsonField<BetaOutputConfig> = JsonMissing.of()
            private var outputFormat: JsonField<BetaJsonOutputFormat> = JsonMissing.of()
            private var resumption: JsonField<BetaResumptionParam> = JsonMissing.of()
            private var serverTimeoutMinutes: JsonField<Long> = JsonMissing.of()
            private var serviceTier: JsonField<ServiceTier> = JsonMissing.of()
            private var speed: JsonField<Speed> = JsonMissing.of()
            private var stopSequences: JsonField<MutableList<String>>? = null
            private var system: JsonField<System> = JsonMissing.of()
            private var thinking: JsonField<BetaThinkingConfigParam> = JsonMissing.of()
            private var thread: JsonField<BetaMessageThreadParam> = JsonMissing.of()
            private var toolChoice: JsonField<BetaToolChoice> = JsonMissing.of()
            private var tools: JsonField<MutableList<BetaToolUnion>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                maxTokens = body.maxTokens
                messages = body.messages.map { it.toMutableList() }.takeUnless { it.isMissing() }
                model = body.model
                billingPolicy = body.billingPolicy
                cacheControl = body.cacheControl
                compaction = body.compaction
                container = body.container
                contextManagement = body.contextManagement
                diagnostics = body.diagnostics
                fallbackCreditToken = body.fallbackCreditToken
                fallbacks = body.fallbacks
                inferenceGeo = body.inferenceGeo
                mcpServers =
                    body.mcpServers.map { it.toMutableList() }.takeUnless { it.isMissing() }
                metadata = body.metadata
                outputConfig = body.outputConfig
                outputFormat = body.outputFormat
                resumption = body.resumption
                serverTimeoutMinutes = body.serverTimeoutMinutes
                serviceTier = body.serviceTier
                speed = body.speed
                stopSequences =
                    body.stopSequences.map { it.toMutableList() }.takeUnless { it.isMissing() }
                system = body.system
                thinking = body.thinking
                thread = body.thread
                toolChoice = body.toolChoice
                tools = body.tools.map { it.toMutableList() }.takeUnless { it.isMissing() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The maximum number of tokens to generate before stopping.
             *
             * Note that our models may stop _before_ reaching this maximum. The limit applies to
             * each call to the requested model. A request that uses server tools can call the model
             * more than once, so `usage.output_tokens` can exceed `max_tokens`.
             *
             * Set to `0` to populate the
             * [prompt cache](https://platform.claude.com/docs/en/build-with-claude/prompt-caching#pre-warming-the-cache)
             * without generating a response.
             *
             * Different models have different maximum values for this parameter. See
             * [models](https://platform.claude.com/docs/en/about-claude/models/overview) for
             * details.
             */
            fun maxTokens(maxTokens: Long) = maxTokens(JsonField.of(maxTokens))

            /**
             * Sets [Builder.maxTokens] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxTokens] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun maxTokens(maxTokens: JsonField<Long>) = apply { this.maxTokens = maxTokens }

            /**
             * Input messages.
             *
             * Our models are trained to operate on alternating `user` and `assistant`
             * conversational turns. When creating a new `Message`, you specify the prior
             * conversational turns with the `messages` parameter, and the model then generates the
             * next `Message` in the conversation. Consecutive `user` or `assistant` turns in your
             * request will be combined into a single turn.
             *
             * Each input message must be an object with a `role` and `content`. You can specify a
             * single `user`-role message, or you can include multiple `user` and `assistant`
             * messages.
             *
             * If the final message uses the `assistant` role, the response content will continue
             * immediately from the content in that message. This can be used to constrain part of
             * the model's response. This is called prefill. On models that don't support prefill,
             * creating a message that ends with a partial `assistant` response returns a 400 error.
             * See
             * [Prefill not supported](https://platform.claude.com/docs/en/api/errors#prefill-not-supported).
             *
             * Example with a single `user` message:
             * ```json
             * [{"role": "user", "content": "Hello, Claude"}]
             * ```
             *
             * Example with multiple conversational turns:
             * ```json
             * [
             *   {"role": "user", "content": "Hello there."},
             *   {"role": "assistant", "content": "Hi, I'm Claude. How can I help you?"},
             *   {"role": "user", "content": "Can you explain LLMs in plain English?"},
             * ]
             * ```
             *
             * Example with a partially-filled response from Claude, for models that support
             * prefill:
             * ```json
             * [
             *   {"role": "user", "content": "What's the Greek name for Sun? (A) Sol (B) Helios (C) Sun"},
             *   {"role": "assistant", "content": "The best answer is ("},
             * ]
             * ```
             *
             * Each input message `content` may be either a single `string` or an array of content
             * blocks, where each block has a specific `type`. Using a `string` for `content` is
             * shorthand for an array of one content block of type `"text"`. The following input
             * messages are equivalent:
             * ```json
             * {"role": "user", "content": "Hello, Claude"}
             * ```
             * ```json
             * {"role": "user", "content": [{"type": "text", "text": "Hello, Claude"}]}
             * ```
             *
             * See
             * [input examples](https://platform.claude.com/docs/en/build-with-claude/working-with-messages).
             *
             * Note that if you want to include a
             * [system prompt](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role),
             * you can use the top-level `system` parameter.
             *
             * There is a limit of 100,000 messages in a single request.
             */
            fun messages(messages: List<BetaMessageParam>) = messages(JsonField.of(messages))

            /**
             * Sets [Builder.messages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messages] with a well-typed `List<BetaMessageParam>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun messages(messages: JsonField<List<BetaMessageParam>>) = apply {
                this.messages = messages.map { it.toMutableList() }
            }

            /**
             * Adds a single [BetaMessageParam] to [messages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addMessage(message: BetaMessageParam) = apply {
                messages =
                    (messages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("messages", it).add(message)
                    }
            }

            /** Alias for calling [addMessage] with `message.toParam()`. */
            fun addMessage(message: BetaMessage) = addMessage(message.toParam())

            /** Alias for calling [addMessage] with `BetaMessageParam.ofUser(user)`. */
            fun addMessage(user: BetaUserMessageParam) = addMessage(BetaMessageParam.ofUser(user))

            /**
             * Alias for calling [addMessage] with the following:
             * ```java
             * BetaUserMessageParam.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addUserMessage(content: BetaMessageContentParam) =
                addMessage(BetaUserMessageParam.builder().content(content).build())

            /**
             * Alias for calling [addUserMessage] with `BetaMessageContentParam.ofString(string)`.
             */
            fun addUserMessage(string: String) =
                addUserMessage(BetaMessageContentParam.ofString(string))

            /**
             * Alias for calling [addUserMessage] with
             * `BetaMessageContentParam.ofContentBlockParams(contentBlockParams)`.
             */
            fun addUserMessageOfContentBlockParams(
                contentBlockParams: List<BetaContentBlockParam>
            ) = addUserMessage(BetaMessageContentParam.ofContentBlockParams(contentBlockParams))

            /** Alias for calling [addMessage] with `BetaMessageParam.ofAssistant(assistant)`. */
            fun addMessage(assistant: BetaAssistantMessageParam) =
                addMessage(BetaMessageParam.ofAssistant(assistant))

            /**
             * Alias for calling [addMessage] with the following:
             * ```java
             * BetaAssistantMessageParam.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addAssistantMessage(content: BetaMessageContentParam) =
                addMessage(BetaAssistantMessageParam.builder().content(content).build())

            /**
             * Alias for calling [addAssistantMessage] with
             * `BetaMessageContentParam.ofString(string)`.
             */
            fun addAssistantMessage(string: String) =
                addAssistantMessage(BetaMessageContentParam.ofString(string))

            /**
             * Alias for calling [addAssistantMessage] with
             * `BetaMessageContentParam.ofContentBlockParams(contentBlockParams)`.
             */
            fun addAssistantMessageOfContentBlockParams(
                contentBlockParams: List<BetaContentBlockParam>
            ) =
                addAssistantMessage(
                    BetaMessageContentParam.ofContentBlockParams(contentBlockParams)
                )

            /** Alias for calling [addMessage] with `BetaMessageParam.ofSystem(system)`. */
            fun addMessage(system: BetaSystemMessageParam) =
                addMessage(BetaMessageParam.ofSystem(system))

            /**
             * Alias for calling [addMessage] with the following:
             * ```java
             * BetaSystemMessageParam.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addSystemMessage(content: BetaSystemMessageParam.Content) =
                addMessage(BetaSystemMessageParam.builder().content(content).build())

            /**
             * Alias for calling [addSystemMessage] with
             * `BetaSystemMessageParam.Content.ofString(string)`.
             */
            fun addSystemMessage(string: String) =
                addSystemMessage(BetaSystemMessageParam.Content.ofString(string))

            /**
             * Alias for calling [addSystemMessage] with
             * `BetaSystemMessageParam.Content.ofBlocks(blocks)`.
             */
            fun addSystemMessageOfBlocks(
                blocks: List<BetaSystemMessageParam.Content.SystemMessageContentBlock>
            ) = addSystemMessage(BetaSystemMessageParam.Content.ofBlocks(blocks))

            /**
             * The model that will complete your prompt.
             *
             * See [models](https://docs.anthropic.com/en/docs/models-overview) for additional
             * details and options.
             */
            fun model(model: Model) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [Model] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun model(model: JsonField<Model>) = apply { this.model = model }

            /**
             * Sets [model] to an arbitrary [String].
             *
             * You should usually call [model] with a well-typed [Model] constant instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun model(value: String) = model(Model.of(value))

            /**
             * Declares which organization is billed for this request. `{"type": "billing_policy",
             * "bill_to": "user_profile"}` bills the customer behind the user profile named in the
             * `anthropic-user-profile-id` header, instead of your organization. If that customer
             * has not linked an Anthropic organization to the profile, or has not allowed your
             * organization to bill it, the request is rejected rather than billed to you. Omit the
             * field, or send `"bill_to": "self"` (the default), to be billed as usual.
             *
             * Message Batches does not currently support billing the customer behind a user
             * profile. In a batch, omit the field or send `"bill_to": "self"`. A request in a batch
             * that sets `"bill_to": "user_profile"` gets an `errored` result with an
             * `invalid_request_error`, nobody is billed for it, and the batch's other requests run
             * as usual.
             */
            fun billingPolicy(billingPolicy: BetaBillingPolicy?) =
                billingPolicy(JsonField.ofNullable(billingPolicy))

            /** Alias for calling [Builder.billingPolicy] with `billingPolicy.orElse(null)`. */
            fun billingPolicy(billingPolicy: Optional<BetaBillingPolicy>) =
                billingPolicy(billingPolicy.getOrNull())

            /**
             * Sets [Builder.billingPolicy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billingPolicy] with a well-typed [BetaBillingPolicy]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun billingPolicy(billingPolicy: JsonField<BetaBillingPolicy>) = apply {
                this.billingPolicy = billingPolicy
            }

            /**
             * Top-level cache control automatically applies a cache_control marker to the last
             * cacheable block in the request.
             */
            fun cacheControl(cacheControl: BetaCacheControlEphemeral?) =
                cacheControl(JsonField.ofNullable(cacheControl))

            /** Alias for calling [Builder.cacheControl] with `cacheControl.orElse(null)`. */
            fun cacheControl(cacheControl: Optional<BetaCacheControlEphemeral>) =
                cacheControl(cacheControl.getOrNull())

            /**
             * Sets [Builder.cacheControl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cacheControl] with a well-typed
             * [BetaCacheControlEphemeral] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun cacheControl(cacheControl: JsonField<BetaCacheControlEphemeral>) = apply {
                this.cacheControl = cacheControl
            }

            /**
             * Compaction configuration.
             *
             * When set on `POST /v1/messages`, the request is a compaction request: the
             * conversation in `messages` is summarized and the response holds only the resulting
             * `compaction` block (`stop_reason` `"compaction"`), which later requests send first in
             * `messages` in place of the messages it summarizes. `POST /v1/messages/count_tokens`
             * accepts this parameter and ignores it: the count it returns is for the conversation
             * in `messages` as sent. Cannot be combined with `context_management`.
             */
            fun compaction(compaction: BetaCompactionConfig?) =
                compaction(JsonField.ofNullable(compaction))

            /** Alias for calling [Builder.compaction] with `compaction.orElse(null)`. */
            fun compaction(compaction: Optional<BetaCompactionConfig>) =
                compaction(compaction.getOrNull())

            /**
             * Sets [Builder.compaction] to an arbitrary JSON value.
             *
             * You should usually call [Builder.compaction] with a well-typed [BetaCompactionConfig]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun compaction(compaction: JsonField<BetaCompactionConfig>) = apply {
                this.compaction = compaction
            }

            /** Container identifier for reuse across requests. */
            fun container(container: Container?) = container(JsonField.ofNullable(container))

            /** Alias for calling [Builder.container] with `container.orElse(null)`. */
            fun container(container: Optional<Container>) = container(container.getOrNull())

            /**
             * Sets [Builder.container] to an arbitrary JSON value.
             *
             * You should usually call [Builder.container] with a well-typed [Container] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun container(container: JsonField<Container>) = apply { this.container = container }

            /**
             * Alias for calling [container] with
             * `Container.ofBetaContainerParams(betaContainerParams)`.
             */
            fun container(betaContainerParams: BetaContainerParams) =
                container(Container.ofBetaContainerParams(betaContainerParams))

            /** Alias for calling [container] with `Container.ofString(string)`. */
            fun container(string: String) = container(Container.ofString(string))

            /**
             * Context management configuration.
             *
             * This allows you to control how Claude manages context across multiple requests, such
             * as whether to clear function results or not.
             */
            fun contextManagement(contextManagement: BetaContextManagementConfig?) =
                contextManagement(JsonField.ofNullable(contextManagement))

            /**
             * Alias for calling [Builder.contextManagement] with `contextManagement.orElse(null)`.
             */
            fun contextManagement(contextManagement: Optional<BetaContextManagementConfig>) =
                contextManagement(contextManagement.getOrNull())

            /**
             * Sets [Builder.contextManagement] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contextManagement] with a well-typed
             * [BetaContextManagementConfig] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun contextManagement(contextManagement: JsonField<BetaContextManagementConfig>) =
                apply {
                    this.contextManagement = contextManagement
                }

            /**
             * Request-level diagnostics. Supply `previous_message_id` to have the response include
             * `diagnostics.cache_miss_reason` explaining any prompt-cache divergence from that
             * prior request.
             */
            fun diagnostics(diagnostics: BetaDiagnosticsParam?) =
                diagnostics(JsonField.ofNullable(diagnostics))

            /** Alias for calling [Builder.diagnostics] with `diagnostics.orElse(null)`. */
            fun diagnostics(diagnostics: Optional<BetaDiagnosticsParam>) =
                diagnostics(diagnostics.getOrNull())

            /**
             * Sets [Builder.diagnostics] to an arbitrary JSON value.
             *
             * You should usually call [Builder.diagnostics] with a well-typed
             * [BetaDiagnosticsParam] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun diagnostics(diagnostics: JsonField<BetaDiagnosticsParam>) = apply {
                this.diagnostics = diagnostics
            }

            /**
             * The `fallback_credit_token` from a prior refusal's `stop_details`.
             *
             * When a preceding request was refused and returned a `fallback_credit_token`, pass
             * that code here on the retry to have the retry's cache-creation tokens for the prefix
             * that was warm on the refused model billed at the cache-read rate. Must be redeemed by
             * the same organization and workspace, with the same request body (optionally extended
             * by one appended `assistant` message whose content is the partial text — with any
             * trailing whitespace stripped from the final text block — and paired server-tool
             * blocks streamed before the refusal; the appended-assistant form is not available for
             * requests with `output_format` set or forced `tool_choice`), on an eligible fallback
             * model, on the same platform, and within 5 minutes of the refusal; a mismatch is
             * a 400. A token minted mid-server-tool-loop whose partial content was continuable may
             * only be redeemed with the appended-assistant form — if an exact-body retry is
             * rejected with a 400 saying the token must be redeemed by continuing the partial
             * response, retry with the appended-assistant form instead.
             *
             * When the appended-assistant form is used on a model that otherwise disallows
             * assistant-turn prefill, this token also authorizes that one prefill.
             */
            fun fallbackCreditToken(fallbackCreditToken: FallbackCreditToken?) =
                fallbackCreditToken(JsonField.ofNullable(fallbackCreditToken))

            /**
             * Alias for calling [Builder.fallbackCreditToken] with
             * `fallbackCreditToken.orElse(null)`.
             */
            fun fallbackCreditToken(fallbackCreditToken: Optional<FallbackCreditToken>) =
                fallbackCreditToken(fallbackCreditToken.getOrNull())

            /**
             * Sets [Builder.fallbackCreditToken] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fallbackCreditToken] with a well-typed
             * [FallbackCreditToken] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun fallbackCreditToken(fallbackCreditToken: JsonField<FallbackCreditToken>) = apply {
                this.fallbackCreditToken = fallbackCreditToken
            }

            /**
             * Alias for calling [fallbackCreditToken] with `FallbackCreditToken.ofString(string)`.
             */
            fun fallbackCreditToken(string: String) =
                fallbackCreditToken(FallbackCreditToken.ofString(string))

            /**
             * Alias for calling [fallbackCreditToken] with
             * `FallbackCreditToken.ofBetaFallbackCreditTokenParam(betaFallbackCreditTokenParam)`.
             */
            fun fallbackCreditToken(betaFallbackCreditTokenParam: BetaFallbackCreditTokenParam) =
                fallbackCreditToken(
                    FallbackCreditToken.ofBetaFallbackCreditTokenParam(betaFallbackCreditTokenParam)
                )

            /**
             * Opt-in server-side retry on one or more substitute models when the requested model
             * declines for policy reasons. Tried in order: if the first entry also declines, the
             * second is tried, and so on. Some models don't support fallbacks; on those models, a
             * list of fallback models returns a 400 error. See
             * [Server-side fallback](https://platform.claude.com/docs/en/build-with-claude/refusals-and-fallback#server-side-fallback).
             * The string "default" requests the requested model's server-defined default fallback
             * configuration. On a model that doesn't support fallbacks, the request runs on the
             * requested model alone, so a declined request stays declined.
             */
            fun fallbacks(fallbacks: BetaFallbacksParam?) =
                fallbacks(JsonField.ofNullable(fallbacks))

            /** Alias for calling [Builder.fallbacks] with `fallbacks.orElse(null)`. */
            fun fallbacks(fallbacks: Optional<BetaFallbacksParam>) =
                fallbacks(fallbacks.getOrNull())

            /**
             * Sets [Builder.fallbacks] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fallbacks] with a well-typed [BetaFallbacksParam]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun fallbacks(fallbacks: JsonField<BetaFallbacksParam>) = apply {
                this.fallbacks = fallbacks
            }

            /**
             * Alias for calling [fallbacks] with
             * `BetaFallbacksParam.ofFallbackParams(fallbackParams)`.
             */
            fun fallbacksOfFallbackParams(fallbackParams: List<BetaFallbackParam>) =
                fallbacks(BetaFallbacksParam.ofFallbackParams(fallbackParams))

            /** Alias for calling [fallbacks] with `BetaFallbacksParam.ofDefault()`. */
            fun fallbacksDefault() = fallbacks(BetaFallbacksParam.ofDefault())

            /**
             * Specifies the geographic region for inference processing. If not specified, the
             * workspace's `default_inference_geo` is used.
             */
            fun inferenceGeo(inferenceGeo: String?) =
                inferenceGeo(JsonField.ofNullable(inferenceGeo))

            /** Alias for calling [Builder.inferenceGeo] with `inferenceGeo.orElse(null)`. */
            fun inferenceGeo(inferenceGeo: Optional<String>) =
                inferenceGeo(inferenceGeo.getOrNull())

            /**
             * Sets [Builder.inferenceGeo] to an arbitrary JSON value.
             *
             * You should usually call [Builder.inferenceGeo] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun inferenceGeo(inferenceGeo: JsonField<String>) = apply {
                this.inferenceGeo = inferenceGeo
            }

            /** MCP servers to be utilized in this request */
            fun mcpServers(mcpServers: List<BetaRequestMcpServerUrlDefinition>) =
                mcpServers(JsonField.of(mcpServers))

            /**
             * Sets [Builder.mcpServers] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mcpServers] with a well-typed
             * `List<BetaRequestMcpServerUrlDefinition>` value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun mcpServers(mcpServers: JsonField<List<BetaRequestMcpServerUrlDefinition>>) = apply {
                this.mcpServers = mcpServers.map { it.toMutableList() }
            }

            /**
             * Adds a single [BetaRequestMcpServerUrlDefinition] to [mcpServers].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addMcpServer(mcpServer: BetaRequestMcpServerUrlDefinition) = apply {
                mcpServers =
                    (mcpServers ?: JsonField.of(mutableListOf())).also {
                        checkKnown("mcpServers", it).add(mcpServer)
                    }
            }

            /** An object describing metadata about the request. */
            fun metadata(metadata: BetaMetadata) = metadata(JsonField.of(metadata))

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [BetaMetadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<BetaMetadata>) = apply { this.metadata = metadata }

            /** Configuration options for the model's output, such as the output format. */
            fun outputConfig(outputConfig: BetaOutputConfig) =
                outputConfig(JsonField.of(outputConfig))

            /**
             * Sets [Builder.outputConfig] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outputConfig] with a well-typed [BetaOutputConfig]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun outputConfig(outputConfig: JsonField<BetaOutputConfig>) = apply {
                this.outputConfig = outputConfig
            }

            /**
             * Returns the output configuration set so far, so a derived format can be merged in.
             */
            @JvmSynthetic
            internal fun currentOutputConfig(): BetaOutputConfig? =
                outputConfig.asKnown().getOrNull()

            /**
             * A schema to specify Claude's output format in responses. `output_config.format`
             * replaces this parameter. See
             * [structured outputs](https://platform.claude.com/docs/en/build-with-claude/structured-outputs)
             */
            @Deprecated(
                "Use `output_config.format` instead. This parameter will be removed in a future release."
            )
            fun outputFormat(outputFormat: BetaJsonOutputFormat?) =
                outputFormat(JsonField.ofNullable(outputFormat))

            /** Alias for calling [Builder.outputFormat] with `outputFormat.orElse(null)`. */
            @Deprecated(
                "Use `output_config.format` instead. This parameter will be removed in a future release."
            )
            fun outputFormat(outputFormat: Optional<BetaJsonOutputFormat>) =
                outputFormat(outputFormat.getOrNull())

            /**
             * Sets [Builder.outputFormat] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outputFormat] with a well-typed
             * [BetaJsonOutputFormat] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            @Deprecated(
                "Use `output_config.format` instead. This parameter will be removed in a future release."
            )
            fun outputFormat(outputFormat: JsonField<BetaJsonOutputFormat>) = apply {
                this.outputFormat = outputFormat
            }

            /**
             * With `{"type": "enabled"}`, a response that stops at `max_tokens`, the server
             * timeout, `pause_turn` or a refusal leaves any incomplete block out of `content`, and
             * `stop_details.resumption` says whether a token continues the turn. After a refusal,
             * the token is for another model. `{"type": "disabled"}`, the default, returns no
             * token.
             */
            fun resumption(resumption: BetaResumptionParam?) =
                resumption(JsonField.ofNullable(resumption))

            /** Alias for calling [Builder.resumption] with `resumption.orElse(null)`. */
            fun resumption(resumption: Optional<BetaResumptionParam>) =
                resumption(resumption.getOrNull())

            /**
             * Sets [Builder.resumption] to an arbitrary JSON value.
             *
             * You should usually call [Builder.resumption] with a well-typed [BetaResumptionParam]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun resumption(resumption: JsonField<BetaResumptionParam>) = apply {
                this.resumption = resumption
            }

            /** Alias for calling [resumption] with `BetaResumptionParam.ofEnabled(enabled)`. */
            fun resumption(enabled: BetaResumptionEnabled) =
                resumption(BetaResumptionParam.ofEnabled(enabled))

            /** Alias for calling [resumption] with `BetaResumptionParam.ofDisabled(disabled)`. */
            fun resumption(disabled: BetaResumptionDisabled) =
                resumption(BetaResumptionParam.ofDisabled(disabled))

            /**
             * How many minutes the server works on the request: an integer from 15 to 60. The
             * default is 60. The value is an upper bound and is not precise. A request that is
             * still running at the timeout ends in a `timeout_error`. With `resumption` enabled, it
             * ends with `stop_reason: "server_timeout"` instead, unless it has no new output or the
             * server cannot stop it cleanly. A client that enables `resumption` can set its own
             * timeout to the same value.
             */
            fun serverTimeoutMinutes(serverTimeoutMinutes: Long?) =
                serverTimeoutMinutes(JsonField.ofNullable(serverTimeoutMinutes))

            /**
             * Alias for [Builder.serverTimeoutMinutes].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun serverTimeoutMinutes(serverTimeoutMinutes: Long) =
                serverTimeoutMinutes(serverTimeoutMinutes as Long?)

            /**
             * Alias for calling [Builder.serverTimeoutMinutes] with
             * `serverTimeoutMinutes.orElse(null)`.
             */
            fun serverTimeoutMinutes(serverTimeoutMinutes: Optional<Long>) =
                serverTimeoutMinutes(serverTimeoutMinutes.getOrNull())

            /**
             * Sets [Builder.serverTimeoutMinutes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serverTimeoutMinutes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun serverTimeoutMinutes(serverTimeoutMinutes: JsonField<Long>) = apply {
                this.serverTimeoutMinutes = serverTimeoutMinutes
            }

            /**
             * Determines whether to use priority capacity (if available) or standard capacity for
             * this request.
             *
             * Anthropic offers different levels of service for your API requests. See
             * [service-tiers](https://platform.claude.com/docs/en/api/service-tiers) for details.
             */
            fun serviceTier(serviceTier: ServiceTier) = serviceTier(JsonField.of(serviceTier))

            /**
             * Sets [Builder.serviceTier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serviceTier] with a well-typed [ServiceTier] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun serviceTier(serviceTier: JsonField<ServiceTier>) = apply {
                this.serviceTier = serviceTier
            }

            /**
             * The inference speed mode for this request. `"fast"` enables high
             * output-tokens-per-second inference.
             *
             * Some models require the `fast-mode-2026-02-01` beta header when `speed` is `"fast"`.
             * See [fast mode](https://platform.claude.com/docs/en/build-with-claude/fast-mode) for
             * which models.
             */
            fun speed(speed: Speed?) = speed(JsonField.ofNullable(speed))

            /** Alias for calling [Builder.speed] with `speed.orElse(null)`. */
            fun speed(speed: Optional<Speed>) = speed(speed.getOrNull())

            /**
             * Sets [Builder.speed] to an arbitrary JSON value.
             *
             * You should usually call [Builder.speed] with a well-typed [Speed] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun speed(speed: JsonField<Speed>) = apply { this.speed = speed }

            /**
             * Custom text sequences that will cause the model to stop generating.
             *
             * Our models will normally stop when they have naturally completed their turn, which
             * will result in a response `stop_reason` of `"end_turn"`.
             *
             * If you want the model to stop generating when it encounters custom strings of text,
             * you can use the `stop_sequences` parameter. If the model encounters one of the custom
             * sequences, the response `stop_reason` value will be `"stop_sequence"` and the
             * response `stop_sequence` value will contain the matched stop sequence.
             */
            fun stopSequences(stopSequences: List<String>) =
                stopSequences(JsonField.of(stopSequences))

            /**
             * Sets [Builder.stopSequences] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stopSequences] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun stopSequences(stopSequences: JsonField<List<String>>) = apply {
                this.stopSequences = stopSequences.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [stopSequences].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addStopSequence(stopSequence: String) = apply {
                stopSequences =
                    (stopSequences ?: JsonField.of(mutableListOf())).also {
                        checkKnown("stopSequences", it).add(stopSequence)
                    }
            }

            /**
             * System prompt.
             *
             * A system prompt is a way of providing context and instructions to Claude, such as
             * specifying a particular goal or role. See our
             * [guide to system prompts](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role).
             */
            fun system(system: System) = system(JsonField.of(system))

            /**
             * Sets [Builder.system] to an arbitrary JSON value.
             *
             * You should usually call [Builder.system] with a well-typed [System] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun system(system: JsonField<System>) = apply { this.system = system }

            /** Alias for calling [system] with `System.ofString(string)`. */
            fun system(string: String) = system(System.ofString(string))

            /**
             * Alias for calling [system] with `System.ofBetaTextBlockParams(betaTextBlockParams)`.
             */
            fun systemOfBetaTextBlockParams(betaTextBlockParams: List<BetaTextBlockParam>) =
                system(System.ofBetaTextBlockParams(betaTextBlockParams))

            /**
             * Configuration for Claude's thinking.
             *
             * With `{"type": "adaptive"}`, Claude decides when and how much to think. With
             * `{"type": "enabled"}` (manual extended thinking), you set a `budget_tokens` of at
             * least 1,024. Thinking tokens count toward your `max_tokens` limit.
             *
             * Which `type` values are accepted, and what happens when you omit `thinking`, depend
             * on the model. See
             * [thinking](https://platform.claude.com/docs/en/build-with-claude/thinking#configuring-thinking)
             * for each model's behavior.
             */
            fun thinking(thinking: BetaThinkingConfigParam) = thinking(JsonField.of(thinking))

            /**
             * Sets [Builder.thinking] to an arbitrary JSON value.
             *
             * You should usually call [Builder.thinking] with a well-typed
             * [BetaThinkingConfigParam] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun thinking(thinking: JsonField<BetaThinkingConfigParam>) = apply {
                this.thinking = thinking
            }

            /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofEnabled(enabled)`. */
            fun thinking(enabled: BetaThinkingConfigEnabled) =
                thinking(BetaThinkingConfigParam.ofEnabled(enabled))

            /**
             * Alias for calling [thinking] with the following:
             * ```java
             * BetaThinkingConfigEnabled.builder()
             *     .budgetTokens(budgetTokens)
             *     .build()
             * ```
             */
            fun enabledThinking(budgetTokens: Long) =
                thinking(BetaThinkingConfigEnabled.builder().budgetTokens(budgetTokens).build())

            /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofDisabled(disabled)`. */
            fun thinking(disabled: BetaThinkingConfigDisabled) =
                thinking(BetaThinkingConfigParam.ofDisabled(disabled))

            /**
             * Alias for calling [thinking] with
             * `BetaThinkingConfigParam.ofBetweenTools(betweenTools)`.
             */
            fun thinking(betweenTools: BetaThinkingConfigBetweenTools) =
                thinking(BetaThinkingConfigParam.ofBetweenTools(betweenTools))

            /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofAdaptive(adaptive)`. */
            fun thinking(adaptive: BetaThinkingConfigAdaptive) =
                thinking(BetaThinkingConfigParam.ofAdaptive(adaptive))

            /**
             * Server-held conversation state (a Thread). `{"type": "create"}` asks the server to
             * hold this conversation's state under the response's `id`; `{"type": "continue",
             * "previous_message_id": ...}` resumes from a previous response so only the new turn's
             * messages are sent. The response shape is unchanged.
             */
            fun thread(thread: BetaMessageThreadParam?) = thread(JsonField.ofNullable(thread))

            /** Alias for calling [Builder.thread] with `thread.orElse(null)`. */
            fun thread(thread: Optional<BetaMessageThreadParam>) = thread(thread.getOrNull())

            /**
             * Sets [Builder.thread] to an arbitrary JSON value.
             *
             * You should usually call [Builder.thread] with a well-typed [BetaMessageThreadParam]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun thread(thread: JsonField<BetaMessageThreadParam>) = apply { this.thread = thread }

            /** Alias for calling [thread] with `BetaMessageThreadParam.ofCreate(create)`. */
            fun thread(create: BetaThreadCreateParams) =
                thread(BetaMessageThreadParam.ofCreate(create))

            /** Alias for calling [thread] with `BetaMessageThreadParam.ofContinue(continue_)`. */
            fun thread(continue_: BetaThreadContinueParams) =
                thread(BetaMessageThreadParam.ofContinue(continue_))

            /**
             * Alias for calling [thread] with the following:
             * ```java
             * BetaThreadContinueParams.builder()
             *     .previousMessageId(previousMessageId)
             *     .build()
             * ```
             */
            fun continueThread(previousMessageId: String) =
                thread(
                    BetaThreadContinueParams.builder().previousMessageId(previousMessageId).build()
                )

            /**
             * How the model should use the provided tools. The model can use a specific tool, any
             * available tool, decide by itself, or not use tools at all.
             */
            fun toolChoice(toolChoice: BetaToolChoice) = toolChoice(JsonField.of(toolChoice))

            /**
             * Sets [Builder.toolChoice] to an arbitrary JSON value.
             *
             * You should usually call [Builder.toolChoice] with a well-typed [BetaToolChoice] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun toolChoice(toolChoice: JsonField<BetaToolChoice>) = apply {
                this.toolChoice = toolChoice
            }

            /** Alias for calling [toolChoice] with `BetaToolChoice.ofAuto(auto)`. */
            fun toolChoice(auto: BetaToolChoiceAuto) = toolChoice(BetaToolChoice.ofAuto(auto))

            /** Alias for calling [toolChoice] with `BetaToolChoice.ofAny(any)`. */
            fun toolChoice(any: BetaToolChoiceAny) = toolChoice(BetaToolChoice.ofAny(any))

            /** Alias for calling [toolChoice] with `BetaToolChoice.ofTool(tool)`. */
            fun toolChoice(tool: BetaToolChoiceTool) = toolChoice(BetaToolChoice.ofTool(tool))

            /**
             * Alias for calling [toolChoice] with the following:
             * ```java
             * BetaToolChoiceTool.builder()
             *     .name(name)
             *     .build()
             * ```
             */
            fun toolToolChoice(name: String) =
                toolChoice(BetaToolChoiceTool.builder().name(name).build())

            /** Alias for calling [toolChoice] with `BetaToolChoice.ofNone(none)`. */
            fun toolChoice(none: BetaToolChoiceNone) = toolChoice(BetaToolChoice.ofNone(none))

            /**
             * Definitions of tools that the model may use.
             *
             * If you include `tools` in your API request, the model may return `tool_use` content
             * blocks that represent the model's use of those tools. You can then run those tools
             * using the tool input generated by the model and then optionally return results back
             * to the model using `tool_result` content blocks.
             *
             * There are two types of tools: **client tools** and **server tools**. The behavior
             * described below applies to client tools. For
             * [server tools](https://platform.claude.com/docs/en/agents-and-tools/tool-use/server-tools),
             * see their individual documentation as each has its own behavior (e.g., the
             * [web search tool](https://platform.claude.com/docs/en/agents-and-tools/tool-use/web-search-tool)).
             *
             * Each tool definition includes:
             * * `name`: Name of the tool.
             * * `description`: Optional, but strongly-recommended description of the tool.
             * * `input_schema`: [JSON schema](https://json-schema.org/draft/2020-12) for the tool
             *   `input` shape that the model will produce in `tool_use` output content blocks.
             *
             * For example, if you defined `tools` as:
             * ```json
             * [
             *   {
             *     "name": "get_stock_price",
             *     "description": "Get the current stock price for a given ticker symbol.",
             *     "input_schema": {
             *       "type": "object",
             *       "properties": {
             *         "ticker": {
             *           "type": "string",
             *           "description": "The stock ticker symbol, e.g. AAPL for Apple Inc."
             *         }
             *       },
             *       "required": ["ticker"]
             *     }
             *   }
             * ]
             * ```
             *
             * And then asked the model "What's the S&P 500 at today?", the model might produce
             * `tool_use` content blocks in the response like this:
             * ```json
             * [
             *   {
             *     "type": "tool_use",
             *     "id": "toolu_01D7FLrfh4GYq7yT1ULFeyMV",
             *     "name": "get_stock_price",
             *     "input": { "ticker": "^GSPC" }
             *   }
             * ]
             * ```
             *
             * You might then run your `get_stock_price` tool with `{"ticker": "^GSPC"}` as an
             * input, and return the following back to the model in a subsequent `user` message:
             * ```json
             * [
             *   {
             *     "type": "tool_result",
             *     "tool_use_id": "toolu_01D7FLrfh4GYq7yT1ULFeyMV",
             *     "content": "259.75 USD"
             *   }
             * ]
             * ```
             *
             * Tools can be used for workflows that include running client-side tools and functions,
             * or more generally whenever you want the model to produce a particular JSON structure
             * of output.
             *
             * See our
             * [guide](https://platform.claude.com/docs/en/agents-and-tools/tool-use/overview) for
             * more details.
             */
            fun tools(tools: List<BetaToolUnion>) = tools(JsonField.of(tools))

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed `List<BetaToolUnion>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tools(tools: JsonField<List<BetaToolUnion>>) = apply {
                this.tools = tools.map { it.toMutableList() }
            }

            /**
             * Adds a single [BetaToolUnion] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: BetaToolUnion) = apply {
                tools =
                    (tools ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
            }

            /** Alias for calling [addTool] with `tool.toParam()`. */
            fun addTool(tool: BetaResponseToolUnion) = addTool(tool.toParam())

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofBetaResponseTool(betaResponseTool)`.
             */
            fun addTool(betaResponseTool: BetaResponseTool) =
                addTool(BetaResponseToolUnion.ofBetaResponseTool(betaResponseTool))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolBash20241022(toolBash20241022)`.
             */
            fun addTool(toolBash20241022: BetaToolBash20241022) =
                addTool(BetaResponseToolUnion.ofToolBash20241022(toolBash20241022))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolBash20250124(toolBash20250124)`.
             */
            fun addTool(toolBash20250124: BetaToolBash20250124) =
                addTool(BetaResponseToolUnion.ofToolBash20250124(toolBash20250124))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofCodeExecutionTool20250522(codeExecutionTool20250522)`.
             */
            fun addTool(codeExecutionTool20250522: BetaCodeExecutionTool20250522) =
                addTool(
                    BetaResponseToolUnion.ofCodeExecutionTool20250522(codeExecutionTool20250522)
                )

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofCodeExecutionTool20250825(codeExecutionTool20250825)`.
             */
            fun addTool(codeExecutionTool20250825: BetaCodeExecutionTool20250825) =
                addTool(
                    BetaResponseToolUnion.ofCodeExecutionTool20250825(codeExecutionTool20250825)
                )

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofCodeExecutionTool20260120(codeExecutionTool20260120)`.
             */
            fun addTool(codeExecutionTool20260120: BetaCodeExecutionTool20260120) =
                addTool(
                    BetaResponseToolUnion.ofCodeExecutionTool20260120(codeExecutionTool20260120)
                )

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofCodeExecutionTool20260521(codeExecutionTool20260521)`.
             */
            fun addTool(codeExecutionTool20260521: BetaCodeExecutionTool20260521) =
                addTool(
                    BetaResponseToolUnion.ofCodeExecutionTool20260521(codeExecutionTool20260521)
                )

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofBrowserToolset20260801(browserToolset20260801)`.
             */
            fun addTool(browserToolset20260801: BetaBrowserToolset20260801) =
                addTool(BetaResponseToolUnion.ofBrowserToolset20260801(browserToolset20260801))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolComputerUse20241022(toolComputerUse20241022)`.
             */
            fun addTool(toolComputerUse20241022: BetaToolComputerUse20241022) =
                addTool(BetaResponseToolUnion.ofToolComputerUse20241022(toolComputerUse20241022))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofMemoryTool20250818(memoryTool20250818)`.
             */
            fun addTool(memoryTool20250818: BetaMemoryTool20250818) =
                addTool(BetaResponseToolUnion.ofMemoryTool20250818(memoryTool20250818))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolComputerUse20250124(toolComputerUse20250124)`.
             */
            fun addTool(toolComputerUse20250124: BetaToolComputerUse20250124) =
                addTool(BetaResponseToolUnion.ofToolComputerUse20250124(toolComputerUse20250124))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolTextEditor20241022(toolTextEditor20241022)`.
             */
            fun addTool(toolTextEditor20241022: BetaToolTextEditor20241022) =
                addTool(BetaResponseToolUnion.ofToolTextEditor20241022(toolTextEditor20241022))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolComputerUse20251124(toolComputerUse20251124)`.
             */
            fun addTool(toolComputerUse20251124: BetaToolComputerUse20251124) =
                addTool(BetaResponseToolUnion.ofToolComputerUse20251124(toolComputerUse20251124))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofComputerToolset20260801(computerToolset20260801)`.
             */
            fun addTool(computerToolset20260801: BetaComputerToolset20260801) =
                addTool(BetaResponseToolUnion.ofComputerToolset20260801(computerToolset20260801))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolTextEditor20250124(toolTextEditor20250124)`.
             */
            fun addTool(toolTextEditor20250124: BetaToolTextEditor20250124) =
                addTool(BetaResponseToolUnion.ofToolTextEditor20250124(toolTextEditor20250124))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolTextEditor20250429(toolTextEditor20250429)`.
             */
            fun addTool(toolTextEditor20250429: BetaToolTextEditor20250429) =
                addTool(BetaResponseToolUnion.ofToolTextEditor20250429(toolTextEditor20250429))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolTextEditor20250728(toolTextEditor20250728)`.
             */
            fun addTool(toolTextEditor20250728: BetaToolTextEditor20250728) =
                addTool(BetaResponseToolUnion.ofToolTextEditor20250728(toolTextEditor20250728))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofWebSearchTool20250305(webSearchTool20250305)`.
             */
            fun addTool(webSearchTool20250305: BetaWebSearchTool20250305) =
                addTool(BetaResponseToolUnion.ofWebSearchTool20250305(webSearchTool20250305))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofWebFetchTool20250910(webFetchTool20250910)`.
             */
            fun addTool(webFetchTool20250910: BetaWebFetchTool20250910) =
                addTool(BetaResponseToolUnion.ofWebFetchTool20250910(webFetchTool20250910))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofWebSearchTool20260209(webSearchTool20260209)`.
             */
            fun addTool(webSearchTool20260209: BetaWebSearchTool20260209) =
                addTool(BetaResponseToolUnion.ofWebSearchTool20260209(webSearchTool20260209))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofWebFetchTool20260209(webFetchTool20260209)`.
             */
            fun addTool(webFetchTool20260209: BetaWebFetchTool20260209) =
                addTool(BetaResponseToolUnion.ofWebFetchTool20260209(webFetchTool20260209))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofWebFetchTool20260309(webFetchTool20260309)`.
             */
            fun addTool(webFetchTool20260309: BetaWebFetchTool20260309) =
                addTool(BetaResponseToolUnion.ofWebFetchTool20260309(webFetchTool20260309))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofWebSearchTool20260318(webSearchTool20260318)`.
             */
            fun addTool(webSearchTool20260318: BetaWebSearchTool20260318) =
                addTool(BetaResponseToolUnion.ofWebSearchTool20260318(webSearchTool20260318))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofWebFetchTool20260318(webFetchTool20260318)`.
             */
            fun addTool(webFetchTool20260318: BetaWebFetchTool20260318) =
                addTool(BetaResponseToolUnion.ofWebFetchTool20260318(webFetchTool20260318))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofAdvisorTool20260301(advisorTool20260301)`.
             */
            fun addTool(advisorTool20260301: BetaAdvisorTool20260301) =
                addTool(BetaResponseToolUnion.ofAdvisorTool20260301(advisorTool20260301))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolSearchToolBm25_20251119(toolSearchToolBm25_20251119)`.
             */
            fun addTool(toolSearchToolBm25_20251119: BetaToolSearchToolBm25_20251119) =
                addTool(
                    BetaResponseToolUnion.ofToolSearchToolBm25_20251119(toolSearchToolBm25_20251119)
                )

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofToolSearchToolRegex20251119(toolSearchToolRegex20251119)`.
             */
            fun addTool(toolSearchToolRegex20251119: BetaToolSearchToolRegex20251119) =
                addTool(
                    BetaResponseToolUnion.ofToolSearchToolRegex20251119(toolSearchToolRegex20251119)
                )

            /**
             * Alias for calling [addTool] with `BetaResponseToolUnion.ofMcpToolset(mcpToolset)`.
             */
            fun addTool(mcpToolset: BetaMcpToolset) =
                addTool(BetaResponseToolUnion.ofMcpToolset(mcpToolset))

            /**
             * Alias for calling [addTool] with
             * `BetaResponseToolUnion.ofWaitTool20261101(waitTool20261101)`.
             */
            fun addTool(waitTool20261101: BetaWaitTool20261101) =
                addTool(BetaResponseToolUnion.ofWaitTool20261101(waitTool20261101))

            /** Alias for calling [addTool] with `BetaToolUnion.ofBetaTool(betaTool)`. */
            fun addTool(betaTool: BetaTool) = addTool(BetaToolUnion.ofBetaTool(betaTool))

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .maxTokens()
             * .messages()
             * .model()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("maxTokens", maxTokens),
                    checkRequired("messages", messages).map { it.toImmutable() },
                    checkRequired("model", model),
                    billingPolicy,
                    cacheControl,
                    compaction,
                    container,
                    contextManagement,
                    diagnostics,
                    fallbackCreditToken,
                    fallbacks,
                    inferenceGeo,
                    (mcpServers ?: JsonMissing.of()).map { it.toImmutable() },
                    metadata,
                    outputConfig,
                    outputFormat,
                    resumption,
                    serverTimeoutMinutes,
                    serviceTier,
                    speed,
                    (stopSequences ?: JsonMissing.of()).map { it.toImmutable() },
                    system,
                    thinking,
                    thread,
                    toolChoice,
                    (tools ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            maxTokens()
            messages().forEach { it.validate() }
            model()
            billingPolicy().ifPresent { it.validate() }
            cacheControl().ifPresent { it.validate() }
            compaction().ifPresent { it.validate() }
            container().ifPresent { it.validate() }
            contextManagement().ifPresent { it.validate() }
            diagnostics().ifPresent { it.validate() }
            fallbackCreditToken().ifPresent { it.validate() }
            fallbacks().ifPresent { it.validate() }
            inferenceGeo()
            mcpServers().ifPresent { it.forEach { it.validate() } }
            metadata().ifPresent { it.validate() }
            outputConfig().ifPresent { it.validate() }
            outputFormat().ifPresent { it.validate() }
            resumption().ifPresent { it.validate() }
            serverTimeoutMinutes()
            serviceTier().ifPresent { it.validate() }
            speed().ifPresent { it.validate() }
            stopSequences()
            system().ifPresent { it.validate() }
            thinking().ifPresent { it.validate() }
            thread().ifPresent { it.validate() }
            toolChoice().ifPresent { it.validate() }
            tools().ifPresent { it.forEach { it.validate() } }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (maxTokens.asKnown().isPresent) 1 else 0) +
                (messages.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (model.asKnown().isPresent) 1 else 0) +
                (billingPolicy.asKnown().getOrNull()?.validity() ?: 0) +
                (cacheControl.asKnown().getOrNull()?.validity() ?: 0) +
                (compaction.asKnown().getOrNull()?.validity() ?: 0) +
                (container.asKnown().getOrNull()?.validity() ?: 0) +
                (contextManagement.asKnown().getOrNull()?.validity() ?: 0) +
                (diagnostics.asKnown().getOrNull()?.validity() ?: 0) +
                (fallbackCreditToken.asKnown().getOrNull()?.validity() ?: 0) +
                (fallbacks.asKnown().getOrNull()?.validity() ?: 0) +
                (if (inferenceGeo.asKnown().isPresent) 1 else 0) +
                (mcpServers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (outputConfig.asKnown().getOrNull()?.validity() ?: 0) +
                (outputFormat.asKnown().getOrNull()?.validity() ?: 0) +
                (resumption.asKnown().getOrNull()?.validity() ?: 0) +
                (if (serverTimeoutMinutes.asKnown().isPresent) 1 else 0) +
                (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
                (speed.asKnown().getOrNull()?.validity() ?: 0) +
                (stopSequences.asKnown().getOrNull()?.size ?: 0) +
                (system.asKnown().getOrNull()?.validity() ?: 0) +
                (thinking.asKnown().getOrNull()?.validity() ?: 0) +
                (thread.asKnown().getOrNull()?.validity() ?: 0) +
                (toolChoice.asKnown().getOrNull()?.validity() ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                maxTokens == other.maxTokens &&
                messages == other.messages &&
                model == other.model &&
                billingPolicy == other.billingPolicy &&
                cacheControl == other.cacheControl &&
                compaction == other.compaction &&
                container == other.container &&
                contextManagement == other.contextManagement &&
                diagnostics == other.diagnostics &&
                fallbackCreditToken == other.fallbackCreditToken &&
                fallbacks == other.fallbacks &&
                inferenceGeo == other.inferenceGeo &&
                mcpServers == other.mcpServers &&
                metadata == other.metadata &&
                outputConfig == other.outputConfig &&
                outputFormat == other.outputFormat &&
                resumption == other.resumption &&
                serverTimeoutMinutes == other.serverTimeoutMinutes &&
                serviceTier == other.serviceTier &&
                speed == other.speed &&
                stopSequences == other.stopSequences &&
                system == other.system &&
                thinking == other.thinking &&
                thread == other.thread &&
                toolChoice == other.toolChoice &&
                tools == other.tools &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                maxTokens,
                messages,
                model,
                billingPolicy,
                cacheControl,
                compaction,
                container,
                contextManagement,
                diagnostics,
                fallbackCreditToken,
                fallbacks,
                inferenceGeo,
                mcpServers,
                metadata,
                outputConfig,
                outputFormat,
                resumption,
                serverTimeoutMinutes,
                serviceTier,
                speed,
                stopSequences,
                system,
                thinking,
                thread,
                toolChoice,
                tools,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{maxTokens=$maxTokens, messages=$messages, model=$model, billingPolicy=$billingPolicy, cacheControl=$cacheControl, compaction=$compaction, container=$container, contextManagement=$contextManagement, diagnostics=$diagnostics, fallbackCreditToken=$fallbackCreditToken, fallbacks=$fallbacks, inferenceGeo=$inferenceGeo, mcpServers=$mcpServers, metadata=$metadata, outputConfig=$outputConfig, outputFormat=$outputFormat, resumption=$resumption, serverTimeoutMinutes=$serverTimeoutMinutes, serviceTier=$serviceTier, speed=$speed, stopSequences=$stopSequences, system=$system, thinking=$thinking, thread=$thread, toolChoice=$toolChoice, tools=$tools, additionalProperties=$additionalProperties}"
    }

    /** Container identifier for reuse across requests. */
    @JsonDeserialize(using = Container.Deserializer::class)
    @JsonSerialize(using = Container.Serializer::class)
    class Container
    private constructor(
        private val betaContainerParams: BetaContainerParams? = null,
        private val string: String? = null,
        private val _json: JsonValue? = null,
    ) {

        /** Container parameters with skills to be loaded. */
        fun betaContainerParams(): Optional<BetaContainerParams> =
            Optional.ofNullable(betaContainerParams)

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun isBetaContainerParams(): Boolean = betaContainerParams != null

        fun isString(): Boolean = string != null

        /** Container parameters with skills to be loaded. */
        fun asBetaContainerParams(): BetaContainerParams =
            betaContainerParams.getOrThrow("betaContainerParams")

        fun asString(): String = string.getOrThrow("string")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = container.accept(new Container.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitBetaContainerParams(BetaContainerParams betaContainerParams) {
         *         return Optional.of(betaContainerParams.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                betaContainerParams != null -> visitor.visitBetaContainerParams(betaContainerParams)
                string != null -> visitor.visitString(string)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Container = apply {
            if (validated) {
                return@apply
            }

            when {
                betaContainerParams != null -> betaContainerParams.validate()
                string != null -> {}
                else -> throw AnthropicInvalidDataException("Unknown Container: $_json")
            }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                betaContainerParams != null -> betaContainerParams.validity()
                string != null -> 1
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Container &&
                betaContainerParams == other.betaContainerParams &&
                string == other.string
        }

        override fun hashCode(): Int = Objects.hash(betaContainerParams, string)

        override fun toString(): String =
            when {
                betaContainerParams != null -> "Container{betaContainerParams=$betaContainerParams}"
                string != null -> "Container{string=$string}"
                _json != null -> "Container{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Container")
            }

        companion object {

            /** Container parameters with skills to be loaded. */
            @JvmStatic
            fun ofBetaContainerParams(betaContainerParams: BetaContainerParams) =
                Container(betaContainerParams = betaContainerParams)

            @JvmStatic fun ofString(string: String) = Container(string = string)
        }

        /**
         * An interface that defines how to map each variant of [Container] to a value of type [T].
         */
        interface Visitor<out T> {

            /** Container parameters with skills to be loaded. */
            fun visitBetaContainerParams(betaContainerParams: BetaContainerParams): T

            fun visitString(string: String): T

            /**
             * Maps an unknown variant of [Container] to a value of type [T].
             *
             * An instance of [Container] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Container: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Container>(Container::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Container {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<BetaContainerParams>())?.let {
                                Container(betaContainerParams = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                Container(string = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Container(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Container>(Container::class) {

            override fun serialize(
                value: Container,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.betaContainerParams != null ->
                        generator.writeObject(value.betaContainerParams)
                    value.string != null -> generator.writeObject(value.string)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Container")
                }
            }
        }
    }

    /**
     * The `fallback_credit_token` from a prior refusal's `stop_details`.
     *
     * When a preceding request was refused and returned a `fallback_credit_token`, pass that code
     * here on the retry to have the retry's cache-creation tokens for the prefix that was warm on
     * the refused model billed at the cache-read rate. Must be redeemed by the same organization
     * and workspace, with the same request body (optionally extended by one appended `assistant`
     * message whose content is the partial text — with any trailing whitespace stripped from the
     * final text block — and paired server-tool blocks streamed before the refusal; the
     * appended-assistant form is not available for requests with `output_format` set or forced
     * `tool_choice`), on an eligible fallback model, on the same platform, and within 5 minutes of
     * the refusal; a mismatch is a 400. A token minted mid-server-tool-loop whose partial content
     * was continuable may only be redeemed with the appended-assistant form — if an exact-body
     * retry is rejected with a 400 saying the token must be redeemed by continuing the partial
     * response, retry with the appended-assistant form instead.
     *
     * When the appended-assistant form is used on a model that otherwise disallows assistant-turn
     * prefill, this token also authorizes that one prefill.
     */
    @JsonDeserialize(using = FallbackCreditToken.Deserializer::class)
    @JsonSerialize(using = FallbackCreditToken.Serializer::class)
    class FallbackCreditToken
    private constructor(
        private val string: String? = null,
        private val betaFallbackCreditTokenParam: BetaFallbackCreditTokenParam? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        /**
         * Object form of ``fallback_credit_token``: the token plus a redemption mode.
         *
         * Requires ``anthropic-beta: fallback-credit-2026-07-01``; without that header the field
         * accepts the bare string only. The bare string and the mode-less object are equivalent
         * (both select ``strict``), so wrapping an existing token changes nothing by itself.
         */
        fun betaFallbackCreditTokenParam(): Optional<BetaFallbackCreditTokenParam> =
            Optional.ofNullable(betaFallbackCreditTokenParam)

        fun isString(): Boolean = string != null

        fun isBetaFallbackCreditTokenParam(): Boolean = betaFallbackCreditTokenParam != null

        fun asString(): String = string.getOrThrow("string")

        /**
         * Object form of ``fallback_credit_token``: the token plus a redemption mode.
         *
         * Requires ``anthropic-beta: fallback-credit-2026-07-01``; without that header the field
         * accepts the bare string only. The bare string and the mode-less object are equivalent
         * (both select ``strict``), so wrapping an existing token changes nothing by itself.
         */
        fun asBetaFallbackCreditTokenParam(): BetaFallbackCreditTokenParam =
            betaFallbackCreditTokenParam.getOrThrow("betaFallbackCreditTokenParam")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = fallbackCreditToken.accept(new FallbackCreditToken.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitString(String string) {
         *         return Optional.of(string.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                string != null -> visitor.visitString(string)
                betaFallbackCreditTokenParam != null ->
                    visitor.visitBetaFallbackCreditTokenParam(betaFallbackCreditTokenParam)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): FallbackCreditToken = apply {
            if (validated) {
                return@apply
            }

            when {
                string != null -> {}
                betaFallbackCreditTokenParam != null -> betaFallbackCreditTokenParam.validate()
                else -> throw AnthropicInvalidDataException("Unknown FallbackCreditToken: $_json")
            }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                string != null -> 1
                betaFallbackCreditTokenParam != null -> betaFallbackCreditTokenParam.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is FallbackCreditToken &&
                string == other.string &&
                betaFallbackCreditTokenParam == other.betaFallbackCreditTokenParam
        }

        override fun hashCode(): Int = Objects.hash(string, betaFallbackCreditTokenParam)

        override fun toString(): String =
            when {
                string != null -> "FallbackCreditToken{string=$string}"
                betaFallbackCreditTokenParam != null ->
                    "FallbackCreditToken{betaFallbackCreditTokenParam=$betaFallbackCreditTokenParam}"
                _json != null -> "FallbackCreditToken{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid FallbackCreditToken")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = FallbackCreditToken(string = string)

            /**
             * Object form of ``fallback_credit_token``: the token plus a redemption mode.
             *
             * Requires ``anthropic-beta: fallback-credit-2026-07-01``; without that header the
             * field accepts the bare string only. The bare string and the mode-less object are
             * equivalent (both select ``strict``), so wrapping an existing token changes nothing by
             * itself.
             */
            @JvmStatic
            fun ofBetaFallbackCreditTokenParam(
                betaFallbackCreditTokenParam: BetaFallbackCreditTokenParam
            ) = FallbackCreditToken(betaFallbackCreditTokenParam = betaFallbackCreditTokenParam)

            /**
             * Returns an immutable instance of [FallbackCreditToken] whose
             * [ofBetaFallbackCreditTokenParam] variant is built from the given required [token].
             */
            @JvmStatic
            fun ofBetaFallbackCreditTokenParam(token: String) =
                ofBetaFallbackCreditTokenParam(BetaFallbackCreditTokenParam.of(token))
        }

        /**
         * An interface that defines how to map each variant of [FallbackCreditToken] to a value of
         * type [T].
         */
        interface Visitor<out T> {

            fun visitString(string: String): T

            /**
             * Object form of ``fallback_credit_token``: the token plus a redemption mode.
             *
             * Requires ``anthropic-beta: fallback-credit-2026-07-01``; without that header the
             * field accepts the bare string only. The bare string and the mode-less object are
             * equivalent (both select ``strict``), so wrapping an existing token changes nothing by
             * itself.
             */
            fun visitBetaFallbackCreditTokenParam(
                betaFallbackCreditTokenParam: BetaFallbackCreditTokenParam
            ): T

            /**
             * Maps an unknown variant of [FallbackCreditToken] to a value of type [T].
             *
             * An instance of [FallbackCreditToken] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown FallbackCreditToken: $json")
            }
        }

        internal class Deserializer :
            BaseDeserializer<FallbackCreditToken>(FallbackCreditToken::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): FallbackCreditToken {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<BetaFallbackCreditTokenParam>())
                                ?.let {
                                    FallbackCreditToken(
                                        betaFallbackCreditTokenParam = it,
                                        _json = json,
                                    )
                                },
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                FallbackCreditToken(string = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> FallbackCreditToken(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer :
            BaseSerializer<FallbackCreditToken>(FallbackCreditToken::class) {

            override fun serialize(
                value: FallbackCreditToken,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.betaFallbackCreditTokenParam != null ->
                        generator.writeObject(value.betaFallbackCreditTokenParam)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid FallbackCreditToken")
                }
            }
        }
    }

    /**
     * Determines whether to use priority capacity (if available) or standard capacity for this
     * request.
     *
     * Anthropic offers different levels of service for your API requests. See
     * [service-tiers](https://platform.claude.com/docs/en/api/service-tiers) for details.
     */
    class ServiceTier private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val AUTO = ServiceTier(JsonField.of("auto"))

            @JvmField val STANDARD_ONLY = ServiceTier(JsonField.of("standard_only"))

            @JvmStatic
            fun of(value: String): ServiceTier =
                // Intern known values so `==` works
                when (value) {
                    "auto" -> AUTO
                    "standard_only" -> STANDARD_ONLY
                    else -> ServiceTier(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): ServiceTier =
                value.asString().getOrNull()?.let { of(it) } ?: ServiceTier(value)
        }

        /** An enum containing [ServiceTier]'s known values. */
        enum class Known {
            AUTO,
            STANDARD_ONLY,
        }

        /**
         * An enum containing [ServiceTier]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ServiceTier] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AUTO,
            STANDARD_ONLY,
            /**
             * An enum member indicating that [ServiceTier] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                AUTO -> Value.AUTO
                STANDARD_ONLY -> Value.STANDARD_ONLY
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                AUTO -> Known.AUTO
                STANDARD_ONLY -> Known.STANDARD_ONLY
                else -> throw AnthropicInvalidDataException("Unknown ServiceTier: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                AnthropicInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): ServiceTier = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ServiceTier && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The inference speed mode for this request. `"fast"` enables high output-tokens-per-second
     * inference.
     *
     * Some models require the `fast-mode-2026-02-01` beta header when `speed` is `"fast"`. See
     * [fast mode](https://platform.claude.com/docs/en/build-with-claude/fast-mode) for which
     * models.
     */
    class Speed private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val STANDARD = Speed(JsonField.of("standard"))

            @JvmField val FAST = Speed(JsonField.of("fast"))

            @JvmStatic
            fun of(value: String): Speed =
                // Intern known values so `==` works
                when (value) {
                    "standard" -> STANDARD
                    "fast" -> FAST
                    else -> Speed(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Speed =
                value.asString().getOrNull()?.let { of(it) } ?: Speed(value)
        }

        /** An enum containing [Speed]'s known values. */
        enum class Known {
            STANDARD,
            FAST,
        }

        /**
         * An enum containing [Speed]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Speed] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            STANDARD,
            FAST,
            /** An enum member indicating that [Speed] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                STANDARD -> Value.STANDARD
                FAST -> Value.FAST
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                STANDARD -> Known.STANDARD
                FAST -> Known.FAST
                else -> throw AnthropicInvalidDataException("Unknown Speed: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                AnthropicInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Speed = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Speed && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * System prompt.
     *
     * A system prompt is a way of providing context and instructions to Claude, such as specifying
     * a particular goal or role. See our
     * [guide to system prompts](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices#give-claude-a-role).
     */
    @JsonDeserialize(using = System.Deserializer::class)
    @JsonSerialize(using = System.Serializer::class)
    class System
    private constructor(
        private val string: String? = null,
        private val betaTextBlockParams: List<BetaTextBlockParam>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun betaTextBlockParams(): Optional<List<BetaTextBlockParam>> =
            Optional.ofNullable(betaTextBlockParams)

        fun isString(): Boolean = string != null

        fun isBetaTextBlockParams(): Boolean = betaTextBlockParams != null

        fun asString(): String = string.getOrThrow("string")

        fun asBetaTextBlockParams(): List<BetaTextBlockParam> =
            betaTextBlockParams.getOrThrow("betaTextBlockParams")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = system.accept(new System.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitString(String string) {
         *         return Optional.of(string.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                string != null -> visitor.visitString(string)
                betaTextBlockParams != null -> visitor.visitBetaTextBlockParams(betaTextBlockParams)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): System = apply {
            if (validated) {
                return@apply
            }

            when {
                string != null -> {}
                betaTextBlockParams != null -> betaTextBlockParams.forEach { it.validate() }
                else -> throw AnthropicInvalidDataException("Unknown System: $_json")
            }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                string != null -> 1
                betaTextBlockParams != null -> betaTextBlockParams.sumOf { it.validity().toInt() }
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is System &&
                string == other.string &&
                betaTextBlockParams == other.betaTextBlockParams
        }

        override fun hashCode(): Int = Objects.hash(string, betaTextBlockParams)

        override fun toString(): String =
            when {
                string != null -> "System{string=$string}"
                betaTextBlockParams != null -> "System{betaTextBlockParams=$betaTextBlockParams}"
                _json != null -> "System{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid System")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = System(string = string)

            @JvmStatic
            fun ofBetaTextBlockParams(betaTextBlockParams: List<BetaTextBlockParam>) =
                System(betaTextBlockParams = betaTextBlockParams.toImmutable())
        }

        /** An interface that defines how to map each variant of [System] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T

            fun visitBetaTextBlockParams(betaTextBlockParams: List<BetaTextBlockParam>): T

            /**
             * Maps an unknown variant of [System] to a value of type [T].
             *
             * An instance of [System] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown System: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<System>(System::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): System {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                System(string = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<List<BetaTextBlockParam>>())?.let {
                                System(betaTextBlockParams = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> System(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<System>(System::class) {

            override fun serialize(
                value: System,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.betaTextBlockParams != null ->
                        generator.writeObject(value.betaTextBlockParams)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid System")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MessageCreateParams &&
            betas == other.betas &&
            userProfileId == other.userProfileId &&
            workspaceId == other.workspaceId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            betas,
            userProfileId,
            workspaceId,
            body,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "MessageCreateParams{betas=$betas, userProfileId=$userProfileId, workspaceId=$workspaceId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

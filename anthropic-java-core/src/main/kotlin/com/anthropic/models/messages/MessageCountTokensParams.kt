package com.anthropic.models.messages

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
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
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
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
 * Count the number of tokens in a Message.
 *
 * The Token Count API can be used to count the number of tokens in a Message, including tools,
 * images, and documents, without creating it.
 *
 * Learn more about token counting in our
 * [user guide](https://platform.claude.com/docs/en/build-with-claude/token-counting)
 */
class MessageCountTokensParams
private constructor(
    private val userProfileId: String?,
    private val workspaceId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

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
    fun messages(): List<MessageParam> = body.messages()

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
     * Top-level cache control automatically applies a cache_control marker to the last cacheable
     * block in the request.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cacheControl(): Optional<CacheControlEphemeral> = body.cacheControl()

    /**
     * Configuration options for the model's output, such as the output format.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun outputConfig(): Optional<OutputConfig> = body.outputConfig()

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
    fun thinking(): Optional<ThinkingConfigParam> = body.thinking()

    /**
     * How the model should use the provided tools. The model can use a specific tool, any available
     * tool, decide by itself, or not use tools at all.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun toolChoice(): Optional<ToolChoice> = body.toolChoice()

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
    fun tools(): Optional<List<MessageCountTokensTool>> = body.tools()

    /**
     * Returns the raw JSON value of [messages].
     *
     * Unlike [messages], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _messages(): JsonField<List<MessageParam>> = body._messages()

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _model(): JsonField<Model> = body._model()

    /**
     * Returns the raw JSON value of [cacheControl].
     *
     * Unlike [cacheControl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cacheControl(): JsonField<CacheControlEphemeral> = body._cacheControl()

    /**
     * Returns the raw JSON value of [outputConfig].
     *
     * Unlike [outputConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _outputConfig(): JsonField<OutputConfig> = body._outputConfig()

    /**
     * Returns the raw JSON value of [speed].
     *
     * Unlike [speed], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _speed(): JsonField<Speed> = body._speed()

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
    fun _thinking(): JsonField<ThinkingConfigParam> = body._thinking()

    /**
     * Returns the raw JSON value of [toolChoice].
     *
     * Unlike [toolChoice], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _toolChoice(): JsonField<ToolChoice> = body._toolChoice()

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tools(): JsonField<List<MessageCountTokensTool>> = body._tools()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MessageCountTokensParams].
         *
         * The following fields are required:
         * ```java
         * .messages()
         * .model()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MessageCountTokensParams]. */
    class Builder internal constructor() {

        private var userProfileId: String? = null
        private var workspaceId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(messageCountTokensParams: MessageCountTokensParams) = apply {
            userProfileId = messageCountTokensParams.userProfileId
            workspaceId = messageCountTokensParams.workspaceId
            body = messageCountTokensParams.body.toBuilder()
            additionalHeaders = messageCountTokensParams.additionalHeaders.toBuilder()
            additionalQueryParams = messageCountTokensParams.additionalQueryParams.toBuilder()
        }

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
         * - [messages]
         * - [model]
         * - [cacheControl]
         * - [outputConfig]
         * - [speed]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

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
        fun messages(messages: List<MessageParam>) = apply { body.messages(messages) }

        /**
         * Sets [Builder.messages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messages] with a well-typed `List<MessageParam>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun messages(messages: JsonField<List<MessageParam>>) = apply { body.messages(messages) }

        /**
         * Adds a single [MessageParam] to [messages].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMessage(message: MessageParam) = apply { body.addMessage(message) }

        /** Alias for calling [addMessage] with `message.toParam()`. */
        fun addMessage(message: Message) = apply { body.addMessage(message) }

        /** Alias for calling [addMessage] with `MessageParam.ofUser(user)`. */
        fun addMessage(user: UserMessageParam) = apply { body.addMessage(user) }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * UserMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addUserMessage(content: MessageContentParam) = apply { body.addUserMessage(content) }

        /** Alias for calling [addUserMessage] with `MessageContentParam.ofString(string)`. */
        fun addUserMessage(string: String) = apply { body.addUserMessage(string) }

        /**
         * Alias for calling [addUserMessage] with
         * `MessageContentParam.ofContentBlockParams(contentBlockParams)`.
         */
        fun addUserMessageOfContentBlockParams(contentBlockParams: List<ContentBlockParam>) =
            apply {
                body.addUserMessageOfContentBlockParams(contentBlockParams)
            }

        /** Alias for calling [addMessage] with `MessageParam.ofAssistant(assistant)`. */
        fun addMessage(assistant: AssistantMessageParam) = apply { body.addMessage(assistant) }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * AssistantMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addAssistantMessage(content: MessageContentParam) = apply {
            body.addAssistantMessage(content)
        }

        /** Alias for calling [addAssistantMessage] with `MessageContentParam.ofString(string)`. */
        fun addAssistantMessage(string: String) = apply { body.addAssistantMessage(string) }

        /**
         * Alias for calling [addAssistantMessage] with
         * `MessageContentParam.ofContentBlockParams(contentBlockParams)`.
         */
        fun addAssistantMessageOfContentBlockParams(contentBlockParams: List<ContentBlockParam>) =
            apply {
                body.addAssistantMessageOfContentBlockParams(contentBlockParams)
            }

        /** Alias for calling [addMessage] with `MessageParam.ofSystem(system)`. */
        fun addMessage(system: SystemMessageParam) = apply { body.addMessage(system) }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * SystemMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addSystemMessage(content: SystemMessageParam.Content) = apply {
            body.addSystemMessage(content)
        }

        /**
         * Alias for calling [addSystemMessage] with `SystemMessageParam.Content.ofString(string)`.
         */
        fun addSystemMessage(string: String) = apply { body.addSystemMessage(string) }

        /**
         * Alias for calling [addSystemMessage] with `SystemMessageParam.Content.ofBlocks(blocks)`.
         */
        fun addSystemMessageOfBlocks(blocks: List<TextBlockParam>) = apply {
            body.addSystemMessageOfBlocks(blocks)
        }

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
         * Top-level cache control automatically applies a cache_control marker to the last
         * cacheable block in the request.
         */
        fun cacheControl(cacheControl: CacheControlEphemeral?) = apply {
            body.cacheControl(cacheControl)
        }

        /** Alias for calling [Builder.cacheControl] with `cacheControl.orElse(null)`. */
        fun cacheControl(cacheControl: Optional<CacheControlEphemeral>) =
            cacheControl(cacheControl.getOrNull())

        /**
         * Sets [Builder.cacheControl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cacheControl] with a well-typed [CacheControlEphemeral]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun cacheControl(cacheControl: JsonField<CacheControlEphemeral>) = apply {
            body.cacheControl(cacheControl)
        }

        /** Configuration options for the model's output, such as the output format. */
        fun outputConfig(outputConfig: OutputConfig) = apply { body.outputConfig(outputConfig) }

        /**
         * Sets [Builder.outputConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outputConfig] with a well-typed [OutputConfig] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outputConfig(outputConfig: JsonField<OutputConfig>) = apply {
            body.outputConfig(outputConfig)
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

        /** Alias for calling [system] with `System.ofTextBlockParams(textBlockParams)`. */
        fun systemOfTextBlockParams(textBlockParams: List<TextBlockParam>) = apply {
            body.systemOfTextBlockParams(textBlockParams)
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
        fun thinking(thinking: ThinkingConfigParam) = apply { body.thinking(thinking) }

        /**
         * Sets [Builder.thinking] to an arbitrary JSON value.
         *
         * You should usually call [Builder.thinking] with a well-typed [ThinkingConfigParam] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun thinking(thinking: JsonField<ThinkingConfigParam>) = apply { body.thinking(thinking) }

        /** Alias for calling [thinking] with `ThinkingConfigParam.ofEnabled(enabled)`. */
        fun thinking(enabled: ThinkingConfigEnabled) = apply { body.thinking(enabled) }

        /**
         * Alias for calling [thinking] with the following:
         * ```java
         * ThinkingConfigEnabled.builder()
         *     .budgetTokens(budgetTokens)
         *     .build()
         * ```
         */
        fun enabledThinking(budgetTokens: Long) = apply { body.enabledThinking(budgetTokens) }

        /** Alias for calling [thinking] with `ThinkingConfigParam.ofDisabled(disabled)`. */
        fun thinking(disabled: ThinkingConfigDisabled) = apply { body.thinking(disabled) }

        /** Alias for calling [thinking] with `ThinkingConfigParam.ofBetweenTools(betweenTools)`. */
        fun thinking(betweenTools: ThinkingConfigBetweenTools) = apply {
            body.thinking(betweenTools)
        }

        /** Alias for calling [thinking] with `ThinkingConfigParam.ofAdaptive(adaptive)`. */
        fun thinking(adaptive: ThinkingConfigAdaptive) = apply { body.thinking(adaptive) }

        /**
         * How the model should use the provided tools. The model can use a specific tool, any
         * available tool, decide by itself, or not use tools at all.
         */
        fun toolChoice(toolChoice: ToolChoice) = apply { body.toolChoice(toolChoice) }

        /**
         * Sets [Builder.toolChoice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolChoice] with a well-typed [ToolChoice] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun toolChoice(toolChoice: JsonField<ToolChoice>) = apply { body.toolChoice(toolChoice) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofAuto(auto)`. */
        fun toolChoice(auto: ToolChoiceAuto) = apply { body.toolChoice(auto) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofAny(any)`. */
        fun toolChoice(any: ToolChoiceAny) = apply { body.toolChoice(any) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofTool(tool)`. */
        fun toolChoice(tool: ToolChoiceTool) = apply { body.toolChoice(tool) }

        /**
         * Alias for calling [toolChoice] with the following:
         * ```java
         * ToolChoiceTool.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun toolToolChoice(name: String) = apply { body.toolToolChoice(name) }

        /** Alias for calling [toolChoice] with `ToolChoice.ofNone(none)`. */
        fun toolChoice(none: ToolChoiceNone) = apply { body.toolChoice(none) }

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
        fun tools(tools: List<MessageCountTokensTool>) = apply { body.tools(tools) }

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed `List<MessageCountTokensTool>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun tools(tools: JsonField<List<MessageCountTokensTool>>) = apply { body.tools(tools) }

        /**
         * Adds a single [MessageCountTokensTool] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: MessageCountTokensTool) = apply { body.addTool(tool) }

        /** Alias for calling [addTool] with `MessageCountTokensTool.ofTool(tool)`. */
        fun addTool(tool: Tool) = apply { body.addTool(tool) }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofToolBash20250124(toolBash20250124)`.
         */
        fun addTool(toolBash20250124: ToolBash20250124) = apply { body.addTool(toolBash20250124) }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofCodeExecutionTool20250522(codeExecutionTool20250522)`.
         */
        fun addTool(codeExecutionTool20250522: CodeExecutionTool20250522) = apply {
            body.addTool(codeExecutionTool20250522)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofCodeExecutionTool20250825(codeExecutionTool20250825)`.
         */
        fun addTool(codeExecutionTool20250825: CodeExecutionTool20250825) = apply {
            body.addTool(codeExecutionTool20250825)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofCodeExecutionTool20260120(codeExecutionTool20260120)`.
         */
        fun addTool(codeExecutionTool20260120: CodeExecutionTool20260120) = apply {
            body.addTool(codeExecutionTool20260120)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofCodeExecutionTool20260521(codeExecutionTool20260521)`.
         */
        fun addTool(codeExecutionTool20260521: CodeExecutionTool20260521) = apply {
            body.addTool(codeExecutionTool20260521)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofBrowserToolset20260801(browserToolset20260801)`.
         */
        fun addTool(browserToolset20260801: BrowserToolset20260801) = apply {
            body.addTool(browserToolset20260801)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofMemoryTool20250818(memoryTool20250818)`.
         */
        fun addTool(memoryTool20250818: MemoryTool20250818) = apply {
            body.addTool(memoryTool20250818)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofComputerToolset20260801(computerToolset20260801)`.
         */
        fun addTool(computerToolset20260801: ComputerToolset20260801) = apply {
            body.addTool(computerToolset20260801)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofToolTextEditor20250124(toolTextEditor20250124)`.
         */
        fun addTool(toolTextEditor20250124: ToolTextEditor20250124) = apply {
            body.addTool(toolTextEditor20250124)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofToolTextEditor20250429(toolTextEditor20250429)`.
         */
        fun addTool(toolTextEditor20250429: ToolTextEditor20250429) = apply {
            body.addTool(toolTextEditor20250429)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofToolTextEditor20250728(toolTextEditor20250728)`.
         */
        fun addTool(toolTextEditor20250728: ToolTextEditor20250728) = apply {
            body.addTool(toolTextEditor20250728)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofWebSearchTool20250305(webSearchTool20250305)`.
         */
        fun addTool(webSearchTool20250305: WebSearchTool20250305) = apply {
            body.addTool(webSearchTool20250305)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofWebFetchTool20250910(webFetchTool20250910)`.
         */
        fun addTool(webFetchTool20250910: WebFetchTool20250910) = apply {
            body.addTool(webFetchTool20250910)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofWebSearchTool20260209(webSearchTool20260209)`.
         */
        fun addTool(webSearchTool20260209: WebSearchTool20260209) = apply {
            body.addTool(webSearchTool20260209)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofWebFetchTool20260209(webFetchTool20260209)`.
         */
        fun addTool(webFetchTool20260209: WebFetchTool20260209) = apply {
            body.addTool(webFetchTool20260209)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofWebFetchTool20260309(webFetchTool20260309)`.
         */
        fun addTool(webFetchTool20260309: WebFetchTool20260309) = apply {
            body.addTool(webFetchTool20260309)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofWebSearchTool20260318(webSearchTool20260318)`.
         */
        fun addTool(webSearchTool20260318: WebSearchTool20260318) = apply {
            body.addTool(webSearchTool20260318)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofWebFetchTool20260318(webFetchTool20260318)`.
         */
        fun addTool(webFetchTool20260318: WebFetchTool20260318) = apply {
            body.addTool(webFetchTool20260318)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofToolSearchToolBm25_20251119(toolSearchToolBm25_20251119)`.
         */
        fun addTool(toolSearchToolBm25_20251119: ToolSearchToolBm25_20251119) = apply {
            body.addTool(toolSearchToolBm25_20251119)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofToolSearchToolRegex20251119(toolSearchToolRegex20251119)`.
         */
        fun addTool(toolSearchToolRegex20251119: ToolSearchToolRegex20251119) = apply {
            body.addTool(toolSearchToolRegex20251119)
        }

        /**
         * Alias for calling [addTool] with
         * `MessageCountTokensTool.ofWaitTool20261101(waitTool20261101)`.
         */
        fun addTool(waitTool20261101: WaitTool20261101) = apply { body.addTool(waitTool20261101) }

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
         * Returns an immutable instance of [MessageCountTokensParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .messages()
         * .model()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MessageCountTokensParams =
            MessageCountTokensParams(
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
                userProfileId?.let { put("anthropic-user-profile-id", it) }
                workspaceId?.let { put("anthropic-workspace-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.messages.count_tokens",
            route = "/v1/messages/count_tokens",
            requestAttributes = {
                Attributes.builder()
                    .putField(
                        AttributeKey.stringKey("gen_ai.request.model"),
                        _model().asKnown().getOrNull()?._value(),
                    )
                    .build()
            },
            responseAttributes = { response ->
                if (response is MessageTokensCount) {
                    Attributes.builder()
                        .putField(
                            AttributeKey.longKey("anthropic.message.count_tokens.input_tokens"),
                            response._inputTokens(),
                        )
                        .build()
                } else {
                    Attributes.empty()
                }
            },
        )

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val messages: JsonField<List<MessageParam>>,
        private val model: JsonField<Model>,
        private val cacheControl: JsonField<CacheControlEphemeral>,
        private val outputConfig: JsonField<OutputConfig>,
        private val speed: JsonField<Speed>,
        private val system: JsonField<System>,
        private val thinking: JsonField<ThinkingConfigParam>,
        private val toolChoice: JsonField<ToolChoice>,
        private val tools: JsonField<List<MessageCountTokensTool>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("messages")
            @ExcludeMissing
            messages: JsonField<List<MessageParam>> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
            @JsonProperty("cache_control")
            @ExcludeMissing
            cacheControl: JsonField<CacheControlEphemeral> = JsonMissing.of(),
            @JsonProperty("output_config")
            @ExcludeMissing
            outputConfig: JsonField<OutputConfig> = JsonMissing.of(),
            @JsonProperty("speed") @ExcludeMissing speed: JsonField<Speed> = JsonMissing.of(),
            @JsonProperty("system") @ExcludeMissing system: JsonField<System> = JsonMissing.of(),
            @JsonProperty("thinking")
            @ExcludeMissing
            thinking: JsonField<ThinkingConfigParam> = JsonMissing.of(),
            @JsonProperty("tool_choice")
            @ExcludeMissing
            toolChoice: JsonField<ToolChoice> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<MessageCountTokensTool>> = JsonMissing.of(),
        ) : this(
            messages,
            model,
            cacheControl,
            outputConfig,
            speed,
            system,
            thinking,
            toolChoice,
            tools,
            mutableMapOf(),
        )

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
        fun messages(): List<MessageParam> = messages.getRequired("messages")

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
         * Top-level cache control automatically applies a cache_control marker to the last
         * cacheable block in the request.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun cacheControl(): Optional<CacheControlEphemeral> =
            cacheControl.getOptional("cache_control")

        /**
         * Configuration options for the model's output, such as the output format.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun outputConfig(): Optional<OutputConfig> = outputConfig.getOptional("output_config")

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
        fun thinking(): Optional<ThinkingConfigParam> = thinking.getOptional("thinking")

        /**
         * How the model should use the provided tools. The model can use a specific tool, any
         * available tool, decide by itself, or not use tools at all.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun toolChoice(): Optional<ToolChoice> = toolChoice.getOptional("tool_choice")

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
        fun tools(): Optional<List<MessageCountTokensTool>> = tools.getOptional("tools")

        /**
         * Returns the raw JSON value of [messages].
         *
         * Unlike [messages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("messages")
        @ExcludeMissing
        fun _messages(): JsonField<List<MessageParam>> = messages

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

        /**
         * Returns the raw JSON value of [cacheControl].
         *
         * Unlike [cacheControl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("cache_control")
        @ExcludeMissing
        fun _cacheControl(): JsonField<CacheControlEphemeral> = cacheControl

        /**
         * Returns the raw JSON value of [outputConfig].
         *
         * Unlike [outputConfig], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("output_config")
        @ExcludeMissing
        fun _outputConfig(): JsonField<OutputConfig> = outputConfig

        /**
         * Returns the raw JSON value of [speed].
         *
         * Unlike [speed], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("speed") @ExcludeMissing fun _speed(): JsonField<Speed> = speed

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
        fun _thinking(): JsonField<ThinkingConfigParam> = thinking

        /**
         * Returns the raw JSON value of [toolChoice].
         *
         * Unlike [toolChoice], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tool_choice")
        @ExcludeMissing
        fun _toolChoice(): JsonField<ToolChoice> = toolChoice

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools")
        @ExcludeMissing
        fun _tools(): JsonField<List<MessageCountTokensTool>> = tools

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
             * .messages()
             * .model()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var messages: JsonField<MutableList<MessageParam>>? = null
            private var model: JsonField<Model>? = null
            private var cacheControl: JsonField<CacheControlEphemeral> = JsonMissing.of()
            private var outputConfig: JsonField<OutputConfig> = JsonMissing.of()
            private var speed: JsonField<Speed> = JsonMissing.of()
            private var system: JsonField<System> = JsonMissing.of()
            private var thinking: JsonField<ThinkingConfigParam> = JsonMissing.of()
            private var toolChoice: JsonField<ToolChoice> = JsonMissing.of()
            private var tools: JsonField<MutableList<MessageCountTokensTool>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                messages = body.messages.map { it.toMutableList() }.takeUnless { it.isMissing() }
                model = body.model
                cacheControl = body.cacheControl
                outputConfig = body.outputConfig
                speed = body.speed
                system = body.system
                thinking = body.thinking
                toolChoice = body.toolChoice
                tools = body.tools.map { it.toMutableList() }.takeUnless { it.isMissing() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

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
            fun messages(messages: List<MessageParam>) = messages(JsonField.of(messages))

            /**
             * Sets [Builder.messages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messages] with a well-typed `List<MessageParam>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun messages(messages: JsonField<List<MessageParam>>) = apply {
                this.messages = messages.map { it.toMutableList() }
            }

            /**
             * Adds a single [MessageParam] to [messages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addMessage(message: MessageParam) = apply {
                messages =
                    (messages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("messages", it).add(message)
                    }
            }

            /** Alias for calling [addMessage] with `message.toParam()`. */
            fun addMessage(message: Message) = addMessage(message.toParam())

            /** Alias for calling [addMessage] with `MessageParam.ofUser(user)`. */
            fun addMessage(user: UserMessageParam) = addMessage(MessageParam.ofUser(user))

            /**
             * Alias for calling [addMessage] with the following:
             * ```java
             * UserMessageParam.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addUserMessage(content: MessageContentParam) =
                addMessage(UserMessageParam.builder().content(content).build())

            /** Alias for calling [addUserMessage] with `MessageContentParam.ofString(string)`. */
            fun addUserMessage(string: String) =
                addUserMessage(MessageContentParam.ofString(string))

            /**
             * Alias for calling [addUserMessage] with
             * `MessageContentParam.ofContentBlockParams(contentBlockParams)`.
             */
            fun addUserMessageOfContentBlockParams(contentBlockParams: List<ContentBlockParam>) =
                addUserMessage(MessageContentParam.ofContentBlockParams(contentBlockParams))

            /** Alias for calling [addMessage] with `MessageParam.ofAssistant(assistant)`. */
            fun addMessage(assistant: AssistantMessageParam) =
                addMessage(MessageParam.ofAssistant(assistant))

            /**
             * Alias for calling [addMessage] with the following:
             * ```java
             * AssistantMessageParam.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addAssistantMessage(content: MessageContentParam) =
                addMessage(AssistantMessageParam.builder().content(content).build())

            /**
             * Alias for calling [addAssistantMessage] with `MessageContentParam.ofString(string)`.
             */
            fun addAssistantMessage(string: String) =
                addAssistantMessage(MessageContentParam.ofString(string))

            /**
             * Alias for calling [addAssistantMessage] with
             * `MessageContentParam.ofContentBlockParams(contentBlockParams)`.
             */
            fun addAssistantMessageOfContentBlockParams(
                contentBlockParams: List<ContentBlockParam>
            ) = addAssistantMessage(MessageContentParam.ofContentBlockParams(contentBlockParams))

            /** Alias for calling [addMessage] with `MessageParam.ofSystem(system)`. */
            fun addMessage(system: SystemMessageParam) = addMessage(MessageParam.ofSystem(system))

            /**
             * Alias for calling [addMessage] with the following:
             * ```java
             * SystemMessageParam.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addSystemMessage(content: SystemMessageParam.Content) =
                addMessage(SystemMessageParam.builder().content(content).build())

            /**
             * Alias for calling [addSystemMessage] with
             * `SystemMessageParam.Content.ofString(string)`.
             */
            fun addSystemMessage(string: String) =
                addSystemMessage(SystemMessageParam.Content.ofString(string))

            /**
             * Alias for calling [addSystemMessage] with
             * `SystemMessageParam.Content.ofBlocks(blocks)`.
             */
            fun addSystemMessageOfBlocks(blocks: List<TextBlockParam>) =
                addSystemMessage(SystemMessageParam.Content.ofBlocks(blocks))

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
             * Top-level cache control automatically applies a cache_control marker to the last
             * cacheable block in the request.
             */
            fun cacheControl(cacheControl: CacheControlEphemeral?) =
                cacheControl(JsonField.ofNullable(cacheControl))

            /** Alias for calling [Builder.cacheControl] with `cacheControl.orElse(null)`. */
            fun cacheControl(cacheControl: Optional<CacheControlEphemeral>) =
                cacheControl(cacheControl.getOrNull())

            /**
             * Sets [Builder.cacheControl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cacheControl] with a well-typed
             * [CacheControlEphemeral] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun cacheControl(cacheControl: JsonField<CacheControlEphemeral>) = apply {
                this.cacheControl = cacheControl
            }

            /** Configuration options for the model's output, such as the output format. */
            fun outputConfig(outputConfig: OutputConfig) = outputConfig(JsonField.of(outputConfig))

            /**
             * Sets [Builder.outputConfig] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outputConfig] with a well-typed [OutputConfig] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outputConfig(outputConfig: JsonField<OutputConfig>) = apply {
                this.outputConfig = outputConfig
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

            /** Alias for calling [system] with `System.ofTextBlockParams(textBlockParams)`. */
            fun systemOfTextBlockParams(textBlockParams: List<TextBlockParam>) =
                system(System.ofTextBlockParams(textBlockParams))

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
            fun thinking(thinking: ThinkingConfigParam) = thinking(JsonField.of(thinking))

            /**
             * Sets [Builder.thinking] to an arbitrary JSON value.
             *
             * You should usually call [Builder.thinking] with a well-typed [ThinkingConfigParam]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun thinking(thinking: JsonField<ThinkingConfigParam>) = apply {
                this.thinking = thinking
            }

            /** Alias for calling [thinking] with `ThinkingConfigParam.ofEnabled(enabled)`. */
            fun thinking(enabled: ThinkingConfigEnabled) =
                thinking(ThinkingConfigParam.ofEnabled(enabled))

            /**
             * Alias for calling [thinking] with the following:
             * ```java
             * ThinkingConfigEnabled.builder()
             *     .budgetTokens(budgetTokens)
             *     .build()
             * ```
             */
            fun enabledThinking(budgetTokens: Long) =
                thinking(ThinkingConfigEnabled.builder().budgetTokens(budgetTokens).build())

            /** Alias for calling [thinking] with `ThinkingConfigParam.ofDisabled(disabled)`. */
            fun thinking(disabled: ThinkingConfigDisabled) =
                thinking(ThinkingConfigParam.ofDisabled(disabled))

            /**
             * Alias for calling [thinking] with `ThinkingConfigParam.ofBetweenTools(betweenTools)`.
             */
            fun thinking(betweenTools: ThinkingConfigBetweenTools) =
                thinking(ThinkingConfigParam.ofBetweenTools(betweenTools))

            /** Alias for calling [thinking] with `ThinkingConfigParam.ofAdaptive(adaptive)`. */
            fun thinking(adaptive: ThinkingConfigAdaptive) =
                thinking(ThinkingConfigParam.ofAdaptive(adaptive))

            /**
             * How the model should use the provided tools. The model can use a specific tool, any
             * available tool, decide by itself, or not use tools at all.
             */
            fun toolChoice(toolChoice: ToolChoice) = toolChoice(JsonField.of(toolChoice))

            /**
             * Sets [Builder.toolChoice] to an arbitrary JSON value.
             *
             * You should usually call [Builder.toolChoice] with a well-typed [ToolChoice] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun toolChoice(toolChoice: JsonField<ToolChoice>) = apply {
                this.toolChoice = toolChoice
            }

            /** Alias for calling [toolChoice] with `ToolChoice.ofAuto(auto)`. */
            fun toolChoice(auto: ToolChoiceAuto) = toolChoice(ToolChoice.ofAuto(auto))

            /** Alias for calling [toolChoice] with `ToolChoice.ofAny(any)`. */
            fun toolChoice(any: ToolChoiceAny) = toolChoice(ToolChoice.ofAny(any))

            /** Alias for calling [toolChoice] with `ToolChoice.ofTool(tool)`. */
            fun toolChoice(tool: ToolChoiceTool) = toolChoice(ToolChoice.ofTool(tool))

            /**
             * Alias for calling [toolChoice] with the following:
             * ```java
             * ToolChoiceTool.builder()
             *     .name(name)
             *     .build()
             * ```
             */
            fun toolToolChoice(name: String) =
                toolChoice(ToolChoiceTool.builder().name(name).build())

            /** Alias for calling [toolChoice] with `ToolChoice.ofNone(none)`. */
            fun toolChoice(none: ToolChoiceNone) = toolChoice(ToolChoice.ofNone(none))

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
            fun tools(tools: List<MessageCountTokensTool>) = tools(JsonField.of(tools))

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed
             * `List<MessageCountTokensTool>` value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun tools(tools: JsonField<List<MessageCountTokensTool>>) = apply {
                this.tools = tools.map { it.toMutableList() }
            }

            /**
             * Adds a single [MessageCountTokensTool] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: MessageCountTokensTool) = apply {
                tools =
                    (tools ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
            }

            /** Alias for calling [addTool] with `MessageCountTokensTool.ofTool(tool)`. */
            fun addTool(tool: Tool) = addTool(MessageCountTokensTool.ofTool(tool))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofToolBash20250124(toolBash20250124)`.
             */
            fun addTool(toolBash20250124: ToolBash20250124) =
                addTool(MessageCountTokensTool.ofToolBash20250124(toolBash20250124))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofCodeExecutionTool20250522(codeExecutionTool20250522)`.
             */
            fun addTool(codeExecutionTool20250522: CodeExecutionTool20250522) =
                addTool(
                    MessageCountTokensTool.ofCodeExecutionTool20250522(codeExecutionTool20250522)
                )

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofCodeExecutionTool20250825(codeExecutionTool20250825)`.
             */
            fun addTool(codeExecutionTool20250825: CodeExecutionTool20250825) =
                addTool(
                    MessageCountTokensTool.ofCodeExecutionTool20250825(codeExecutionTool20250825)
                )

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofCodeExecutionTool20260120(codeExecutionTool20260120)`.
             */
            fun addTool(codeExecutionTool20260120: CodeExecutionTool20260120) =
                addTool(
                    MessageCountTokensTool.ofCodeExecutionTool20260120(codeExecutionTool20260120)
                )

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofCodeExecutionTool20260521(codeExecutionTool20260521)`.
             */
            fun addTool(codeExecutionTool20260521: CodeExecutionTool20260521) =
                addTool(
                    MessageCountTokensTool.ofCodeExecutionTool20260521(codeExecutionTool20260521)
                )

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofBrowserToolset20260801(browserToolset20260801)`.
             */
            fun addTool(browserToolset20260801: BrowserToolset20260801) =
                addTool(MessageCountTokensTool.ofBrowserToolset20260801(browserToolset20260801))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofMemoryTool20250818(memoryTool20250818)`.
             */
            fun addTool(memoryTool20250818: MemoryTool20250818) =
                addTool(MessageCountTokensTool.ofMemoryTool20250818(memoryTool20250818))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofComputerToolset20260801(computerToolset20260801)`.
             */
            fun addTool(computerToolset20260801: ComputerToolset20260801) =
                addTool(MessageCountTokensTool.ofComputerToolset20260801(computerToolset20260801))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofToolTextEditor20250124(toolTextEditor20250124)`.
             */
            fun addTool(toolTextEditor20250124: ToolTextEditor20250124) =
                addTool(MessageCountTokensTool.ofToolTextEditor20250124(toolTextEditor20250124))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofToolTextEditor20250429(toolTextEditor20250429)`.
             */
            fun addTool(toolTextEditor20250429: ToolTextEditor20250429) =
                addTool(MessageCountTokensTool.ofToolTextEditor20250429(toolTextEditor20250429))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofToolTextEditor20250728(toolTextEditor20250728)`.
             */
            fun addTool(toolTextEditor20250728: ToolTextEditor20250728) =
                addTool(MessageCountTokensTool.ofToolTextEditor20250728(toolTextEditor20250728))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofWebSearchTool20250305(webSearchTool20250305)`.
             */
            fun addTool(webSearchTool20250305: WebSearchTool20250305) =
                addTool(MessageCountTokensTool.ofWebSearchTool20250305(webSearchTool20250305))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofWebFetchTool20250910(webFetchTool20250910)`.
             */
            fun addTool(webFetchTool20250910: WebFetchTool20250910) =
                addTool(MessageCountTokensTool.ofWebFetchTool20250910(webFetchTool20250910))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofWebSearchTool20260209(webSearchTool20260209)`.
             */
            fun addTool(webSearchTool20260209: WebSearchTool20260209) =
                addTool(MessageCountTokensTool.ofWebSearchTool20260209(webSearchTool20260209))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofWebFetchTool20260209(webFetchTool20260209)`.
             */
            fun addTool(webFetchTool20260209: WebFetchTool20260209) =
                addTool(MessageCountTokensTool.ofWebFetchTool20260209(webFetchTool20260209))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofWebFetchTool20260309(webFetchTool20260309)`.
             */
            fun addTool(webFetchTool20260309: WebFetchTool20260309) =
                addTool(MessageCountTokensTool.ofWebFetchTool20260309(webFetchTool20260309))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofWebSearchTool20260318(webSearchTool20260318)`.
             */
            fun addTool(webSearchTool20260318: WebSearchTool20260318) =
                addTool(MessageCountTokensTool.ofWebSearchTool20260318(webSearchTool20260318))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofWebFetchTool20260318(webFetchTool20260318)`.
             */
            fun addTool(webFetchTool20260318: WebFetchTool20260318) =
                addTool(MessageCountTokensTool.ofWebFetchTool20260318(webFetchTool20260318))

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofToolSearchToolBm25_20251119(toolSearchToolBm25_20251119)`.
             */
            fun addTool(toolSearchToolBm25_20251119: ToolSearchToolBm25_20251119) =
                addTool(
                    MessageCountTokensTool.ofToolSearchToolBm25_20251119(
                        toolSearchToolBm25_20251119
                    )
                )

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofToolSearchToolRegex20251119(toolSearchToolRegex20251119)`.
             */
            fun addTool(toolSearchToolRegex20251119: ToolSearchToolRegex20251119) =
                addTool(
                    MessageCountTokensTool.ofToolSearchToolRegex20251119(
                        toolSearchToolRegex20251119
                    )
                )

            /**
             * Alias for calling [addTool] with
             * `MessageCountTokensTool.ofWaitTool20261101(waitTool20261101)`.
             */
            fun addTool(waitTool20261101: WaitTool20261101) =
                addTool(MessageCountTokensTool.ofWaitTool20261101(waitTool20261101))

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
             * .messages()
             * .model()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("messages", messages).map { it.toImmutable() },
                    checkRequired("model", model),
                    cacheControl,
                    outputConfig,
                    speed,
                    system,
                    thinking,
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

            messages().forEach { it.validate() }
            model()
            cacheControl().ifPresent { it.validate() }
            outputConfig().ifPresent { it.validate() }
            speed().ifPresent { it.validate() }
            system().ifPresent { it.validate() }
            thinking().ifPresent { it.validate() }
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
            (messages.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (model.asKnown().isPresent) 1 else 0) +
                (cacheControl.asKnown().getOrNull()?.validity() ?: 0) +
                (outputConfig.asKnown().getOrNull()?.validity() ?: 0) +
                (speed.asKnown().getOrNull()?.validity() ?: 0) +
                (system.asKnown().getOrNull()?.validity() ?: 0) +
                (thinking.asKnown().getOrNull()?.validity() ?: 0) +
                (toolChoice.asKnown().getOrNull()?.validity() ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                messages == other.messages &&
                model == other.model &&
                cacheControl == other.cacheControl &&
                outputConfig == other.outputConfig &&
                speed == other.speed &&
                system == other.system &&
                thinking == other.thinking &&
                toolChoice == other.toolChoice &&
                tools == other.tools &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                messages,
                model,
                cacheControl,
                outputConfig,
                speed,
                system,
                thinking,
                toolChoice,
                tools,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{messages=$messages, model=$model, cacheControl=$cacheControl, outputConfig=$outputConfig, speed=$speed, system=$system, thinking=$thinking, toolChoice=$toolChoice, tools=$tools, additionalProperties=$additionalProperties}"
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
        private val textBlockParams: List<TextBlockParam>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun textBlockParams(): Optional<List<TextBlockParam>> = Optional.ofNullable(textBlockParams)

        fun isString(): Boolean = string != null

        fun isTextBlockParams(): Boolean = textBlockParams != null

        fun asString(): String = string.getOrThrow("string")

        fun asTextBlockParams(): List<TextBlockParam> =
            textBlockParams.getOrThrow("textBlockParams")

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
                textBlockParams != null -> visitor.visitTextBlockParams(textBlockParams)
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
                textBlockParams != null -> textBlockParams.forEach { it.validate() }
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
                textBlockParams != null -> textBlockParams.sumOf { it.validity().toInt() }
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is System &&
                string == other.string &&
                textBlockParams == other.textBlockParams
        }

        override fun hashCode(): Int = Objects.hash(string, textBlockParams)

        override fun toString(): String =
            when {
                string != null -> "System{string=$string}"
                textBlockParams != null -> "System{textBlockParams=$textBlockParams}"
                _json != null -> "System{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid System")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = System(string = string)

            @JvmStatic
            fun ofTextBlockParams(textBlockParams: List<TextBlockParam>) =
                System(textBlockParams = textBlockParams.toImmutable())
        }

        /** An interface that defines how to map each variant of [System] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T

            fun visitTextBlockParams(textBlockParams: List<TextBlockParam>): T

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
                            tryDeserialize(node, jacksonTypeRef<List<TextBlockParam>>())?.let {
                                System(textBlockParams = it, _json = json)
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
                    value.textBlockParams != null -> generator.writeObject(value.textBlockParams)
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

        return other is MessageCountTokensParams &&
            userProfileId == other.userProfileId &&
            workspaceId == other.workspaceId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(userProfileId, workspaceId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "MessageCountTokensParams{userProfileId=$userProfileId, workspaceId=$workspaceId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

package com.anthropic.models.beta.messages

import com.anthropic.core.JsonField
import com.anthropic.core.JsonSchemaLocalValidation
import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.helpers.BetaRunnableTool
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.messages.Model
import com.anthropic.services.async.beta.MessageServiceAsync
import com.anthropic.services.blocking.beta.MessageService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The parameters of a message thread: the fields that every request of the thread sends, and the
 * messages that the thread starts with.
 *
 * The builder takes every field of [MessageCreateParams] except `thread`, which the message thread
 * sets on each request itself. Unlike [MessageCreateParams], the messages are optional: a thread
 * can start empty and get its first message from the first send.
 *
 * @see MessageService.thread
 * @see MessageServiceAsync.thread
 */
class ThreadCreateParams
private constructor(
    private val delegate: MessageCreateParams,
    private val unsupportedRequestBehavior: UnsupportedRequestBehavior,
) {

    /**
     * The fields that the thread sends on its requests, with the messages that the thread starts
     * with.
     */
    @get:JvmName("initialMessageParams")
    val initialMessageParams: MessageCreateParams
        get() = delegate

    /**
     * What the thread does when the API answers that a request cannot be served on a thread.
     * Defaults to [UnsupportedRequestBehavior.ERROR].
     */
    fun unsupportedRequestBehavior(): UnsupportedRequestBehavior = unsupportedRequestBehavior

    /** @see MessageCreateParams.betas */
    fun betas(): Optional<List<AnthropicBeta>> = delegate.betas()

    /** @see MessageCreateParams.userProfileId */
    fun userProfileId(): Optional<String> = delegate.userProfileId()

    /** @see MessageCreateParams.workspaceId */
    fun workspaceId(): Optional<String> = delegate.workspaceId()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     * @see MessageCreateParams.maxTokens
     */
    fun maxTokens(): Long = delegate.maxTokens()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     * @see MessageCreateParams.messages
     */
    fun messages(): List<BetaMessageParam> = delegate.messages()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     * @see MessageCreateParams.model
     */
    fun model(): Model = delegate.model()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.billingPolicy
     */
    fun billingPolicy(): Optional<BetaBillingPolicy> = delegate.billingPolicy()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.cacheControl
     */
    fun cacheControl(): Optional<BetaCacheControlEphemeral> = delegate.cacheControl()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.compaction
     */
    fun compaction(): Optional<BetaCompactionConfig> = delegate.compaction()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.container
     */
    fun container(): Optional<MessageCreateParams.Container> = delegate.container()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.contextManagement
     */
    fun contextManagement(): Optional<BetaContextManagementConfig> = delegate.contextManagement()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.diagnostics
     */
    fun diagnostics(): Optional<BetaDiagnosticsParam> = delegate.diagnostics()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.fallbackCreditToken
     */
    fun fallbackCreditToken(): Optional<MessageCreateParams.FallbackCreditToken> =
        delegate.fallbackCreditToken()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.fallbacks
     */
    fun fallbacks(): Optional<BetaFallbacksParam> = delegate.fallbacks()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.inferenceGeo
     */
    fun inferenceGeo(): Optional<String> = delegate.inferenceGeo()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.mcpServers
     */
    fun mcpServers(): Optional<List<BetaRequestMcpServerUrlDefinition>> = delegate.mcpServers()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.metadata
     */
    fun metadata(): Optional<BetaMetadata> = delegate.metadata()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.outputConfig
     */
    fun outputConfig(): Optional<BetaOutputConfig> = delegate.outputConfig()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.outputFormat
     */
    @Deprecated(
        "Use `output_config.format` instead. This parameter will be removed in a future release."
    )
    fun outputFormat(): Optional<BetaJsonOutputFormat> = delegate.outputFormat()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.resumption
     */
    fun resumption(): Optional<BetaResumptionParam> = delegate.resumption()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.serverTimeoutMinutes
     */
    fun serverTimeoutMinutes(): Optional<Long> = delegate.serverTimeoutMinutes()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.serviceTier
     */
    fun serviceTier(): Optional<MessageCreateParams.ServiceTier> = delegate.serviceTier()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.speed
     */
    fun speed(): Optional<MessageCreateParams.Speed> = delegate.speed()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.stopSequences
     */
    fun stopSequences(): Optional<List<String>> = delegate.stopSequences()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.system
     */
    fun system(): Optional<MessageCreateParams.System> = delegate.system()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.thinking
     */
    fun thinking(): Optional<BetaThinkingConfigParam> = delegate.thinking()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.toolChoice
     */
    fun toolChoice(): Optional<BetaToolChoice> = delegate.toolChoice()

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     * @see MessageCreateParams.tools
     */
    fun tools(): Optional<List<BetaToolUnion>> = delegate.tools()

    /**
     * Returns the raw JSON value of [maxTokens].
     *
     * Unlike [maxTokens], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _maxTokens(): JsonField<Long> = delegate._maxTokens()

    /**
     * Returns the raw JSON value of [messages].
     *
     * Unlike [messages], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _messages(): JsonField<List<BetaMessageParam>> = delegate._messages()

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _model(): JsonField<Model> = delegate._model()

    /**
     * Returns the raw JSON value of [billingPolicy].
     *
     * Unlike [billingPolicy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _billingPolicy(): JsonField<BetaBillingPolicy> = delegate._billingPolicy()

    /**
     * Returns the raw JSON value of [cacheControl].
     *
     * Unlike [cacheControl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cacheControl(): JsonField<BetaCacheControlEphemeral> = delegate._cacheControl()

    /**
     * Returns the raw JSON value of [compaction].
     *
     * Unlike [compaction], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _compaction(): JsonField<BetaCompactionConfig> = delegate._compaction()

    /**
     * Returns the raw JSON value of [container].
     *
     * Unlike [container], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _container(): JsonField<MessageCreateParams.Container> = delegate._container()

    /**
     * Returns the raw JSON value of [contextManagement].
     *
     * Unlike [contextManagement], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _contextManagement(): JsonField<BetaContextManagementConfig> = delegate._contextManagement()

    /**
     * Returns the raw JSON value of [diagnostics].
     *
     * Unlike [diagnostics], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _diagnostics(): JsonField<BetaDiagnosticsParam> = delegate._diagnostics()

    /**
     * Returns the raw JSON value of [fallbackCreditToken].
     *
     * Unlike [fallbackCreditToken], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _fallbackCreditToken(): JsonField<MessageCreateParams.FallbackCreditToken> =
        delegate._fallbackCreditToken()

    /**
     * Returns the raw JSON value of [fallbacks].
     *
     * Unlike [fallbacks], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fallbacks(): JsonField<BetaFallbacksParam> = delegate._fallbacks()

    /**
     * Returns the raw JSON value of [inferenceGeo].
     *
     * Unlike [inferenceGeo], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _inferenceGeo(): JsonField<String> = delegate._inferenceGeo()

    /**
     * Returns the raw JSON value of [mcpServers].
     *
     * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _mcpServers(): JsonField<List<BetaRequestMcpServerUrlDefinition>> = delegate._mcpServers()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<BetaMetadata> = delegate._metadata()

    /**
     * Returns the raw JSON value of [outputConfig].
     *
     * Unlike [outputConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _outputConfig(): JsonField<BetaOutputConfig> = delegate._outputConfig()

    /**
     * Returns the raw JSON value of [outputFormat].
     *
     * Unlike [outputFormat], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated(
        "Use `output_config.format` instead. This parameter will be removed in a future release."
    )
    fun _outputFormat(): JsonField<BetaJsonOutputFormat> = delegate._outputFormat()

    /**
     * Returns the raw JSON value of [resumption].
     *
     * Unlike [resumption], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _resumption(): JsonField<BetaResumptionParam> = delegate._resumption()

    /**
     * Returns the raw JSON value of [serverTimeoutMinutes].
     *
     * Unlike [serverTimeoutMinutes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _serverTimeoutMinutes(): JsonField<Long> = delegate._serverTimeoutMinutes()

    /**
     * Returns the raw JSON value of [serviceTier].
     *
     * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _serviceTier(): JsonField<MessageCreateParams.ServiceTier> = delegate._serviceTier()

    /**
     * Returns the raw JSON value of [speed].
     *
     * Unlike [speed], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _speed(): JsonField<MessageCreateParams.Speed> = delegate._speed()

    /**
     * Returns the raw JSON value of [stopSequences].
     *
     * Unlike [stopSequences], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _stopSequences(): JsonField<List<String>> = delegate._stopSequences()

    /**
     * Returns the raw JSON value of [system].
     *
     * Unlike [system], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _system(): JsonField<MessageCreateParams.System> = delegate._system()

    /**
     * Returns the raw JSON value of [thinking].
     *
     * Unlike [thinking], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _thinking(): JsonField<BetaThinkingConfigParam> = delegate._thinking()

    /**
     * Returns the raw JSON value of [toolChoice].
     *
     * Unlike [toolChoice], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _toolChoice(): JsonField<BetaToolChoice> = delegate._toolChoice()

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tools(): JsonField<List<BetaToolUnion>> = delegate._tools()

    /** @see MessageCreateParams._additionalBodyProperties */
    fun _additionalBodyProperties(): Map<String, JsonValue> = delegate._additionalBodyProperties()

    /** @see MessageCreateParams._additionalHeaders */
    fun _additionalHeaders(): Headers = delegate._additionalHeaders()

    /** @see MessageCreateParams._additionalQueryParams */
    fun _additionalQueryParams(): QueryParams = delegate._additionalQueryParams()

    fun toBuilder() = Builder().from(this)

    /**
     * What a message thread does when the API rejects a request with the error code
     * `thread_unsupported_request`, because the request uses something that a thread does not
     * support.
     */
    enum class UnsupportedRequestBehavior {
        /** The error is thrown to the caller, and the thread stays as it was. */
        ERROR,
        /**
         * The request is sent again with the whole conversation and without a thread, and so is
         * every later request of the thread.
         */
        CONTINUE_UNTHREADED,
    }

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ThreadCreateParams].
         *
         * The following fields are required:
         * ```java
         * .maxTokens()
         * .model()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ThreadCreateParams]. */
    class Builder internal constructor() {

        private var delegate: MessageCreateParams.Builder =
            MessageCreateParams.builder().messages(emptyList())
        private var unsupportedRequestBehavior = UnsupportedRequestBehavior.ERROR

        @JvmSynthetic
        internal fun from(threadCreateParams: ThreadCreateParams) = apply {
            delegate = threadCreateParams.delegate.toBuilder()
            unsupportedRequestBehavior = threadCreateParams.unsupportedRequestBehavior
        }

        @JvmSynthetic
        internal fun wrap(delegate: MessageCreateParams.Builder) = apply {
            this.delegate = delegate
        }

        /**
         * Sets what the thread does when the API answers that a request cannot be served on a
         * thread. Defaults to [UnsupportedRequestBehavior.ERROR].
         */
        fun unsupportedRequestBehavior(unsupportedRequestBehavior: UnsupportedRequestBehavior) =
            apply {
                this.unsupportedRequestBehavior = unsupportedRequestBehavior
            }

        /** @see MessageCreateParams.Builder.betas */
        fun betas(betas: List<AnthropicBeta>?) = apply { delegate.betas(betas) }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<AnthropicBeta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [AnthropicBeta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: AnthropicBeta) = apply { delegate.addBeta(beta) }

        /**
         * Sets [addBeta] to an arbitrary [String].
         *
         * You should usually call [addBeta] with a well-typed [AnthropicBeta] constant instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun addBeta(value: String) = apply { delegate.addBeta(value) }

        /** @see MessageCreateParams.Builder.userProfileId */
        fun userProfileId(userProfileId: String?) = apply { delegate.userProfileId(userProfileId) }

        /** Alias for calling [Builder.userProfileId] with `userProfileId.orElse(null)`. */
        fun userProfileId(userProfileId: Optional<String>) =
            userProfileId(userProfileId.getOrNull())

        /** @see MessageCreateParams.Builder.workspaceId */
        fun workspaceId(workspaceId: String?) = apply { delegate.workspaceId(workspaceId) }

        /** Alias for calling [Builder.workspaceId] with `workspaceId.orElse(null)`. */
        fun workspaceId(workspaceId: Optional<String>) = workspaceId(workspaceId.getOrNull())

        /** @see MessageCreateParams.Builder.maxTokens */
        fun maxTokens(maxTokens: Long) = apply { delegate.maxTokens(maxTokens) }

        /**
         * Sets [Builder.maxTokens] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxTokens] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun maxTokens(maxTokens: JsonField<Long>) = apply { delegate.maxTokens(maxTokens) }

        /** @see MessageCreateParams.Builder.messages */
        fun messages(messages: List<BetaMessageParam>) = apply { delegate.messages(messages) }

        /**
         * Sets [Builder.messages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messages] with a well-typed `List<BetaMessageParam>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun messages(messages: JsonField<List<BetaMessageParam>>) = apply {
            delegate.messages(messages)
        }

        /**
         * Adds a single [BetaMessageParam] to [messages].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMessage(message: BetaMessageParam) = apply { delegate.addMessage(message) }

        /** Alias for calling [addMessage] with `message.toParam()`. */
        fun addMessage(message: BetaMessage) = apply { delegate.addMessage(message) }

        /** Alias for calling [addMessage] with `BetaMessageParam.ofUser(user)`. */
        fun addMessage(user: BetaUserMessageParam) = apply { delegate.addMessage(user) }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * BetaUserMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addUserMessage(content: BetaMessageContentParam) = apply {
            delegate.addUserMessage(content)
        }

        /** Alias for calling [addUserMessage] with `BetaMessageContentParam.ofString(string)`. */
        fun addUserMessage(string: String) = apply { delegate.addUserMessage(string) }

        /**
         * Alias for calling [addUserMessage] with
         * `BetaMessageContentParam.ofContentBlockParams(contentBlockParams)`.
         */
        fun addUserMessageOfContentBlockParams(contentBlockParams: List<BetaContentBlockParam>) =
            apply {
                delegate.addUserMessageOfContentBlockParams(contentBlockParams)
            }

        /** Alias for calling [addMessage] with `BetaMessageParam.ofAssistant(assistant)`. */
        fun addMessage(assistant: BetaAssistantMessageParam) = apply {
            delegate.addMessage(assistant)
        }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * BetaAssistantMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addAssistantMessage(content: BetaMessageContentParam) = apply {
            delegate.addAssistantMessage(content)
        }

        /**
         * Alias for calling [addAssistantMessage] with `BetaMessageContentParam.ofString(string)`.
         */
        fun addAssistantMessage(string: String) = apply { delegate.addAssistantMessage(string) }

        /**
         * Alias for calling [addAssistantMessage] with
         * `BetaMessageContentParam.ofContentBlockParams(contentBlockParams)`.
         */
        fun addAssistantMessageOfContentBlockParams(
            contentBlockParams: List<BetaContentBlockParam>
        ) = apply { delegate.addAssistantMessageOfContentBlockParams(contentBlockParams) }

        /** Alias for calling [addMessage] with `BetaMessageParam.ofSystem(system)`. */
        fun addMessage(system: BetaSystemMessageParam) = apply { delegate.addMessage(system) }

        /**
         * Alias for calling [addMessage] with the following:
         * ```java
         * BetaSystemMessageParam.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addSystemMessage(content: BetaSystemMessageParam.Content) = apply {
            delegate.addSystemMessage(content)
        }

        /**
         * Alias for calling [addSystemMessage] with
         * `BetaSystemMessageParam.Content.ofString(string)`.
         */
        fun addSystemMessage(string: String) = apply { delegate.addSystemMessage(string) }

        /**
         * Alias for calling [addSystemMessage] with
         * `BetaSystemMessageParam.Content.ofBlocks(blocks)`.
         */
        fun addSystemMessageOfBlocks(
            blocks: List<BetaSystemMessageParam.Content.SystemMessageContentBlock>
        ) = apply { delegate.addSystemMessageOfBlocks(blocks) }

        /** @see MessageCreateParams.Builder.model */
        fun model(model: Model) = apply { delegate.model(model) }

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { delegate.model(model) }

        /**
         * Sets [model] to an arbitrary [String].
         *
         * You should usually call [model] with a well-typed [Model] constant instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(value: String) = apply { delegate.model(value) }

        /** @see MessageCreateParams.Builder.billingPolicy */
        fun billingPolicy(billingPolicy: BetaBillingPolicy?) = apply {
            delegate.billingPolicy(billingPolicy)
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
            delegate.billingPolicy(billingPolicy)
        }

        /** @see MessageCreateParams.Builder.cacheControl */
        fun cacheControl(cacheControl: BetaCacheControlEphemeral?) = apply {
            delegate.cacheControl(cacheControl)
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
            delegate.cacheControl(cacheControl)
        }

        /** @see MessageCreateParams.Builder.compaction */
        fun compaction(compaction: BetaCompactionConfig?) = apply {
            delegate.compaction(compaction)
        }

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
            delegate.compaction(compaction)
        }

        /** @see MessageCreateParams.Builder.container */
        fun container(container: MessageCreateParams.Container?) = apply {
            delegate.container(container)
        }

        /** Alias for calling [Builder.container] with `container.orElse(null)`. */
        fun container(container: Optional<MessageCreateParams.Container>) =
            container(container.getOrNull())

        /**
         * Sets [Builder.container] to an arbitrary JSON value.
         *
         * You should usually call [Builder.container] with a well-typed
         * [MessageCreateParams.Container] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun container(container: JsonField<MessageCreateParams.Container>) = apply {
            delegate.container(container)
        }

        /**
         * Alias for calling [container] with
         * `MessageCreateParams.Container.ofBetaContainerParams(betaContainerParams)`.
         */
        fun container(betaContainerParams: BetaContainerParams) = apply {
            delegate.container(betaContainerParams)
        }

        /** Alias for calling [container] with `MessageCreateParams.Container.ofString(string)`. */
        fun container(string: String) = apply { delegate.container(string) }

        /** @see MessageCreateParams.Builder.contextManagement */
        fun contextManagement(contextManagement: BetaContextManagementConfig?) = apply {
            delegate.contextManagement(contextManagement)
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
            delegate.contextManagement(contextManagement)
        }

        /** @see MessageCreateParams.Builder.diagnostics */
        fun diagnostics(diagnostics: BetaDiagnosticsParam?) = apply {
            delegate.diagnostics(diagnostics)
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
            delegate.diagnostics(diagnostics)
        }

        /** @see MessageCreateParams.Builder.fallbackCreditToken */
        fun fallbackCreditToken(fallbackCreditToken: MessageCreateParams.FallbackCreditToken?) =
            apply {
                delegate.fallbackCreditToken(fallbackCreditToken)
            }

        /**
         * Alias for calling [Builder.fallbackCreditToken] with `fallbackCreditToken.orElse(null)`.
         */
        fun fallbackCreditToken(
            fallbackCreditToken: Optional<MessageCreateParams.FallbackCreditToken>
        ) = fallbackCreditToken(fallbackCreditToken.getOrNull())

        /**
         * Sets [Builder.fallbackCreditToken] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallbackCreditToken] with a well-typed
         * [MessageCreateParams.FallbackCreditToken] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun fallbackCreditToken(
            fallbackCreditToken: JsonField<MessageCreateParams.FallbackCreditToken>
        ) = apply { delegate.fallbackCreditToken(fallbackCreditToken) }

        /**
         * Alias for calling [fallbackCreditToken] with
         * `MessageCreateParams.FallbackCreditToken.ofString(string)`.
         */
        fun fallbackCreditToken(string: String) = apply { delegate.fallbackCreditToken(string) }

        /**
         * Alias for calling [fallbackCreditToken] with
         * `MessageCreateParams.FallbackCreditToken.ofBetaFallbackCreditTokenParam(betaFallbackCreditTokenParam)`.
         */
        fun fallbackCreditToken(betaFallbackCreditTokenParam: BetaFallbackCreditTokenParam) =
            apply {
                delegate.fallbackCreditToken(betaFallbackCreditTokenParam)
            }

        /** @see MessageCreateParams.Builder.fallbacks */
        fun fallbacks(fallbacks: BetaFallbacksParam?) = apply { delegate.fallbacks(fallbacks) }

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
            delegate.fallbacks(fallbacks)
        }

        /**
         * Alias for calling [fallbacks] with `BetaFallbacksParam.ofFallbackParams(fallbackParams)`.
         */
        fun fallbacksOfFallbackParams(fallbackParams: List<BetaFallbackParam>) = apply {
            delegate.fallbacksOfFallbackParams(fallbackParams)
        }

        /** Alias for calling [fallbacks] with `BetaFallbacksParam.ofDefault()`. */
        fun fallbacksDefault() = apply { delegate.fallbacksDefault() }

        /** @see MessageCreateParams.Builder.inferenceGeo */
        fun inferenceGeo(inferenceGeo: String?) = apply { delegate.inferenceGeo(inferenceGeo) }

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
            delegate.inferenceGeo(inferenceGeo)
        }

        /** @see MessageCreateParams.Builder.mcpServers */
        fun mcpServers(mcpServers: List<BetaRequestMcpServerUrlDefinition>) = apply {
            delegate.mcpServers(mcpServers)
        }

        /**
         * Sets [Builder.mcpServers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpServers] with a well-typed
         * `List<BetaRequestMcpServerUrlDefinition>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun mcpServers(mcpServers: JsonField<List<BetaRequestMcpServerUrlDefinition>>) = apply {
            delegate.mcpServers(mcpServers)
        }

        /**
         * Adds a single [BetaRequestMcpServerUrlDefinition] to [mcpServers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMcpServer(mcpServer: BetaRequestMcpServerUrlDefinition) = apply {
            delegate.addMcpServer(mcpServer)
        }

        /** @see MessageCreateParams.Builder.metadata */
        fun metadata(metadata: BetaMetadata) = apply { delegate.metadata(metadata) }

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [BetaMetadata] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun metadata(metadata: JsonField<BetaMetadata>) = apply { delegate.metadata(metadata) }

        /** @see MessageCreateParams.Builder.outputConfig */
        fun outputConfig(outputConfig: BetaOutputConfig) = apply {
            delegate.outputConfig(outputConfig)
        }

        /**
         * Sets [Builder.outputConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outputConfig] with a well-typed [BetaOutputConfig] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outputConfig(outputConfig: JsonField<BetaOutputConfig>) = apply {
            delegate.outputConfig(outputConfig)
        }

        /** @see MessageCreateParams.Builder.outputFormat */
        @Deprecated(
            "Use `output_config.format` instead. This parameter will be removed in a future release."
        )
        fun outputFormat(outputFormat: BetaJsonOutputFormat?) = apply {
            delegate.outputFormat(outputFormat)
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
            delegate.outputFormat(outputFormat)
        }

        /** @see MessageCreateParams.Builder.resumption */
        fun resumption(resumption: BetaResumptionParam?) = apply { delegate.resumption(resumption) }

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
            delegate.resumption(resumption)
        }

        /** Alias for calling [resumption] with `BetaResumptionParam.ofEnabled(enabled)`. */
        fun resumption(enabled: BetaResumptionEnabled) = apply { delegate.resumption(enabled) }

        /** Alias for calling [resumption] with `BetaResumptionParam.ofDisabled(disabled)`. */
        fun resumption(disabled: BetaResumptionDisabled) = apply { delegate.resumption(disabled) }

        /** @see MessageCreateParams.Builder.serverTimeoutMinutes */
        fun serverTimeoutMinutes(serverTimeoutMinutes: Long?) = apply {
            delegate.serverTimeoutMinutes(serverTimeoutMinutes)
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
            delegate.serverTimeoutMinutes(serverTimeoutMinutes)
        }

        /** Returns the output configuration set so far, so a derived format can be merged in. */
        @JvmSynthetic
        internal fun currentOutputConfig(): BetaOutputConfig? = delegate.currentOutputConfig()

        /**
         * Sets the output format of the output configuration to a JSON schema derived from the
         * structure of the given class, preserving any other output configuration options already
         * set. This changes the builder to a type-safe [StructuredThreadCreateParams.Builder] that
         * will build a [StructuredThreadCreateParams] instance when `build()` is called.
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
        ): StructuredThreadCreateParams.Builder<T> =
            StructuredThreadCreateParams.builder<T>()
                .wrap(this)
                .outputConfig(outputType, localValidation)

        /**
         * Sets the output configuration, including a JSON schema format derived from the structure
         * of the output type of the given structured output configuration. Use this instead of
         * passing only the output type to set other output configuration options (such as the
         * effort level or task budget) alongside the output type. This changes the builder to a
         * type-safe [StructuredThreadCreateParams.Builder] that will build a
         * [StructuredThreadCreateParams] instance when `build()` is called.
         *
         * @param outputConfig The structured output configuration recording the class from which
         *   the JSON schema was derived and the other output configuration options.
         */
        fun <T : Any> outputConfig(outputConfig: StructuredOutputConfig<T>) =
            StructuredThreadCreateParams.builder<T>().wrap(this).outputConfig(outputConfig)

        /** @see MessageCreateParams.Builder.serviceTier */
        fun serviceTier(serviceTier: MessageCreateParams.ServiceTier) = apply {
            delegate.serviceTier(serviceTier)
        }

        /**
         * Sets [Builder.serviceTier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serviceTier] with a well-typed
         * [MessageCreateParams.ServiceTier] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun serviceTier(serviceTier: JsonField<MessageCreateParams.ServiceTier>) = apply {
            delegate.serviceTier(serviceTier)
        }

        /** @see MessageCreateParams.Builder.speed */
        fun speed(speed: MessageCreateParams.Speed?) = apply { delegate.speed(speed) }

        /** Alias for calling [Builder.speed] with `speed.orElse(null)`. */
        fun speed(speed: Optional<MessageCreateParams.Speed>) = speed(speed.getOrNull())

        /**
         * Sets [Builder.speed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.speed] with a well-typed [MessageCreateParams.Speed]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun speed(speed: JsonField<MessageCreateParams.Speed>) = apply { delegate.speed(speed) }

        /** @see MessageCreateParams.Builder.stopSequences */
        fun stopSequences(stopSequences: List<String>) = apply {
            delegate.stopSequences(stopSequences)
        }

        /**
         * Sets [Builder.stopSequences] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stopSequences] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stopSequences(stopSequences: JsonField<List<String>>) = apply {
            delegate.stopSequences(stopSequences)
        }

        /**
         * Adds a single [String] to [stopSequences].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addStopSequence(stopSequence: String) = apply { delegate.addStopSequence(stopSequence) }

        /** @see MessageCreateParams.Builder.system */
        fun system(system: MessageCreateParams.System) = apply { delegate.system(system) }

        /**
         * Sets [Builder.system] to an arbitrary JSON value.
         *
         * You should usually call [Builder.system] with a well-typed [MessageCreateParams.System]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun system(system: JsonField<MessageCreateParams.System>) = apply {
            delegate.system(system)
        }

        /** Alias for calling [system] with `MessageCreateParams.System.ofString(string)`. */
        fun system(string: String) = apply { delegate.system(string) }

        /**
         * Alias for calling [system] with
         * `MessageCreateParams.System.ofBetaTextBlockParams(betaTextBlockParams)`.
         */
        fun systemOfBetaTextBlockParams(betaTextBlockParams: List<BetaTextBlockParam>) = apply {
            delegate.systemOfBetaTextBlockParams(betaTextBlockParams)
        }

        /** @see MessageCreateParams.Builder.thinking */
        fun thinking(thinking: BetaThinkingConfigParam) = apply { delegate.thinking(thinking) }

        /**
         * Sets [Builder.thinking] to an arbitrary JSON value.
         *
         * You should usually call [Builder.thinking] with a well-typed [BetaThinkingConfigParam]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun thinking(thinking: JsonField<BetaThinkingConfigParam>) = apply {
            delegate.thinking(thinking)
        }

        /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofEnabled(enabled)`. */
        fun thinking(enabled: BetaThinkingConfigEnabled) = apply { delegate.thinking(enabled) }

        /**
         * Alias for calling [thinking] with the following:
         * ```java
         * BetaThinkingConfigEnabled.builder()
         *     .budgetTokens(budgetTokens)
         *     .build()
         * ```
         */
        fun enabledThinking(budgetTokens: Long) = apply { delegate.enabledThinking(budgetTokens) }

        /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofDisabled(disabled)`. */
        fun thinking(disabled: BetaThinkingConfigDisabled) = apply { delegate.thinking(disabled) }

        /**
         * Alias for calling [thinking] with `BetaThinkingConfigParam.ofBetweenTools(betweenTools)`.
         */
        fun thinking(betweenTools: BetaThinkingConfigBetweenTools) = apply {
            delegate.thinking(betweenTools)
        }

        /** Alias for calling [thinking] with `BetaThinkingConfigParam.ofAdaptive(adaptive)`. */
        fun thinking(adaptive: BetaThinkingConfigAdaptive) = apply { delegate.thinking(adaptive) }

        /** @see MessageCreateParams.Builder.toolChoice */
        fun toolChoice(toolChoice: BetaToolChoice) = apply { delegate.toolChoice(toolChoice) }

        /**
         * Sets [Builder.toolChoice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolChoice] with a well-typed [BetaToolChoice] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun toolChoice(toolChoice: JsonField<BetaToolChoice>) = apply {
            delegate.toolChoice(toolChoice)
        }

        /** Alias for calling [toolChoice] with `BetaToolChoice.ofAuto(auto)`. */
        fun toolChoice(auto: BetaToolChoiceAuto) = apply { delegate.toolChoice(auto) }

        /** Alias for calling [toolChoice] with `BetaToolChoice.ofAny(any)`. */
        fun toolChoice(any: BetaToolChoiceAny) = apply { delegate.toolChoice(any) }

        /** Alias for calling [toolChoice] with `BetaToolChoice.ofTool(tool)`. */
        fun toolChoice(tool: BetaToolChoiceTool) = apply { delegate.toolChoice(tool) }

        /**
         * Alias for calling [toolChoice] with the following:
         * ```java
         * BetaToolChoiceTool.builder()
         *     .name(name)
         *     .build()
         * ```
         */
        fun toolToolChoice(name: String) = apply { delegate.toolToolChoice(name) }

        /** Alias for calling [toolChoice] with `BetaToolChoice.ofNone(none)`. */
        fun toolChoice(none: BetaToolChoiceNone) = apply { delegate.toolChoice(none) }

        /** @see MessageCreateParams.Builder.tools */
        fun tools(tools: List<BetaToolUnion>) = apply { delegate.tools(tools) }

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed `List<BetaToolUnion>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun tools(tools: JsonField<List<BetaToolUnion>>) = apply { delegate.tools(tools) }

        /**
         * Adds a single [BetaToolUnion] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: BetaToolUnion) = apply { delegate.addTool(tool) }

        /** Alias for calling [addTool] with `tool.toParam()`. */
        fun addTool(tool: BetaResponseToolUnion) = apply { delegate.addTool(tool) }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofBetaResponseTool(betaResponseTool)`.
         */
        fun addTool(betaResponseTool: BetaResponseTool) = apply {
            delegate.addTool(betaResponseTool)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolBash20241022(toolBash20241022)`.
         */
        fun addTool(toolBash20241022: BetaToolBash20241022) = apply {
            delegate.addTool(toolBash20241022)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolBash20250124(toolBash20250124)`.
         */
        fun addTool(toolBash20250124: BetaToolBash20250124) = apply {
            delegate.addTool(toolBash20250124)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofCodeExecutionTool20250522(codeExecutionTool20250522)`.
         */
        fun addTool(codeExecutionTool20250522: BetaCodeExecutionTool20250522) = apply {
            delegate.addTool(codeExecutionTool20250522)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofCodeExecutionTool20250825(codeExecutionTool20250825)`.
         */
        fun addTool(codeExecutionTool20250825: BetaCodeExecutionTool20250825) = apply {
            delegate.addTool(codeExecutionTool20250825)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofCodeExecutionTool20260120(codeExecutionTool20260120)`.
         */
        fun addTool(codeExecutionTool20260120: BetaCodeExecutionTool20260120) = apply {
            delegate.addTool(codeExecutionTool20260120)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofCodeExecutionTool20260521(codeExecutionTool20260521)`.
         */
        fun addTool(codeExecutionTool20260521: BetaCodeExecutionTool20260521) = apply {
            delegate.addTool(codeExecutionTool20260521)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofBrowserToolset20260801(browserToolset20260801)`.
         */
        fun addTool(browserToolset20260801: BetaBrowserToolset20260801) = apply {
            delegate.addTool(browserToolset20260801)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolComputerUse20241022(toolComputerUse20241022)`.
         */
        fun addTool(toolComputerUse20241022: BetaToolComputerUse20241022) = apply {
            delegate.addTool(toolComputerUse20241022)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofMemoryTool20250818(memoryTool20250818)`.
         */
        fun addTool(memoryTool20250818: BetaMemoryTool20250818) = apply {
            delegate.addTool(memoryTool20250818)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolComputerUse20250124(toolComputerUse20250124)`.
         */
        fun addTool(toolComputerUse20250124: BetaToolComputerUse20250124) = apply {
            delegate.addTool(toolComputerUse20250124)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolTextEditor20241022(toolTextEditor20241022)`.
         */
        fun addTool(toolTextEditor20241022: BetaToolTextEditor20241022) = apply {
            delegate.addTool(toolTextEditor20241022)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolComputerUse20251124(toolComputerUse20251124)`.
         */
        fun addTool(toolComputerUse20251124: BetaToolComputerUse20251124) = apply {
            delegate.addTool(toolComputerUse20251124)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofComputerToolset20260801(computerToolset20260801)`.
         */
        fun addTool(computerToolset20260801: BetaComputerToolset20260801) = apply {
            delegate.addTool(computerToolset20260801)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolTextEditor20250124(toolTextEditor20250124)`.
         */
        fun addTool(toolTextEditor20250124: BetaToolTextEditor20250124) = apply {
            delegate.addTool(toolTextEditor20250124)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolTextEditor20250429(toolTextEditor20250429)`.
         */
        fun addTool(toolTextEditor20250429: BetaToolTextEditor20250429) = apply {
            delegate.addTool(toolTextEditor20250429)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolTextEditor20250728(toolTextEditor20250728)`.
         */
        fun addTool(toolTextEditor20250728: BetaToolTextEditor20250728) = apply {
            delegate.addTool(toolTextEditor20250728)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebSearchTool20250305(webSearchTool20250305)`.
         */
        fun addTool(webSearchTool20250305: BetaWebSearchTool20250305) = apply {
            delegate.addTool(webSearchTool20250305)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebFetchTool20250910(webFetchTool20250910)`.
         */
        fun addTool(webFetchTool20250910: BetaWebFetchTool20250910) = apply {
            delegate.addTool(webFetchTool20250910)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebSearchTool20260209(webSearchTool20260209)`.
         */
        fun addTool(webSearchTool20260209: BetaWebSearchTool20260209) = apply {
            delegate.addTool(webSearchTool20260209)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebFetchTool20260209(webFetchTool20260209)`.
         */
        fun addTool(webFetchTool20260209: BetaWebFetchTool20260209) = apply {
            delegate.addTool(webFetchTool20260209)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebFetchTool20260309(webFetchTool20260309)`.
         */
        fun addTool(webFetchTool20260309: BetaWebFetchTool20260309) = apply {
            delegate.addTool(webFetchTool20260309)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebSearchTool20260318(webSearchTool20260318)`.
         */
        fun addTool(webSearchTool20260318: BetaWebSearchTool20260318) = apply {
            delegate.addTool(webSearchTool20260318)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWebFetchTool20260318(webFetchTool20260318)`.
         */
        fun addTool(webFetchTool20260318: BetaWebFetchTool20260318) = apply {
            delegate.addTool(webFetchTool20260318)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofAdvisorTool20260301(advisorTool20260301)`.
         */
        fun addTool(advisorTool20260301: BetaAdvisorTool20260301) = apply {
            delegate.addTool(advisorTool20260301)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolSearchToolBm25_20251119(toolSearchToolBm25_20251119)`.
         */
        fun addTool(toolSearchToolBm25_20251119: BetaToolSearchToolBm25_20251119) = apply {
            delegate.addTool(toolSearchToolBm25_20251119)
        }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofToolSearchToolRegex20251119(toolSearchToolRegex20251119)`.
         */
        fun addTool(toolSearchToolRegex20251119: BetaToolSearchToolRegex20251119) = apply {
            delegate.addTool(toolSearchToolRegex20251119)
        }

        /** Alias for calling [addTool] with `BetaResponseToolUnion.ofMcpToolset(mcpToolset)`. */
        fun addTool(mcpToolset: BetaMcpToolset) = apply { delegate.addTool(mcpToolset) }

        /**
         * Alias for calling [addTool] with
         * `BetaResponseToolUnion.ofWaitTool20261101(waitTool20261101)`.
         */
        fun addTool(waitTool20261101: BetaWaitTool20261101) = apply {
            delegate.addTool(waitTool20261101)
        }

        /** Alias for calling [addTool] with `BetaToolUnion.ofBetaTool(betaTool)`. */
        fun addTool(betaTool: BetaTool) = apply { delegate.addTool(betaTool) }

        /** @see MessageCreateParams.Builder.addTool */
        @JvmOverloads
        fun addTool(
            toolParametersType: Class<*>,
            localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
        ) = apply { delegate.addTool(toolParametersType, localValidation) }

        /** @see MessageCreateParams.Builder.addTool */
        fun addTool(tool: BetaRunnableTool) = apply { delegate.addTool(tool) }

        /** @see MessageCreateParams.Builder.addTool */
        fun addTool(tool: com.anthropic.helpers.McpBetaTool) = apply { delegate.addTool(tool) }

        /** @see MessageCreateParams.Builder.addTools */
        fun addTools(tools: List<com.anthropic.helpers.McpBetaTool>) = apply {
            delegate.addTools(tools)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            delegate.additionalBodyProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            delegate.putAdditionalBodyProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                delegate.putAllAdditionalBodyProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply {
            delegate.removeAdditionalBodyProperty(key)
        }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            delegate.removeAllAdditionalBodyProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            delegate.additionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            delegate.additionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            delegate.putAdditionalHeader(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            delegate.putAdditionalHeaders(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            delegate.putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            delegate.putAllAdditionalHeaders(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            delegate.replaceAdditionalHeaders(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            delegate.replaceAdditionalHeaders(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            delegate.replaceAllAdditionalHeaders(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            delegate.replaceAllAdditionalHeaders(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { delegate.removeAdditionalHeaders(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            delegate.removeAllAdditionalHeaders(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            delegate.additionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            delegate.additionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            delegate.putAdditionalQueryParam(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            delegate.putAdditionalQueryParams(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            delegate.putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                delegate.putAllAdditionalQueryParams(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            delegate.replaceAdditionalQueryParams(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            delegate.replaceAdditionalQueryParams(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            delegate.replaceAllAdditionalQueryParams(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                delegate.replaceAllAdditionalQueryParams(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply {
            delegate.removeAdditionalQueryParams(key)
        }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            delegate.removeAllAdditionalQueryParams(keys)
        }

        /**
         * Returns an immutable instance of [ThreadCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .maxTokens()
         * .model()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ThreadCreateParams =
            ThreadCreateParams(delegate.build(), unsupportedRequestBehavior)
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ThreadCreateParams &&
            delegate == other.delegate &&
            unsupportedRequestBehavior == other.unsupportedRequestBehavior
    }

    override fun hashCode(): Int = Objects.hash(delegate, unsupportedRequestBehavior)

    override fun toString() =
        "ThreadCreateParams{initialMessageParams=$delegate, " +
            "unsupportedRequestBehavior=$unsupportedRequestBehavior}"
}

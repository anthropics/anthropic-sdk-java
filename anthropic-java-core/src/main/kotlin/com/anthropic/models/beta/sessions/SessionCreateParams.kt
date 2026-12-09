package com.anthropic.models.beta.sessions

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
import com.anthropic.core.getProperty
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.opentelemetry.putField
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserDefineOutcomeEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserMessageEventParams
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

/** Create Session */
class SessionCreateParams
private constructor(
    private val betas: List<AnthropicBeta>?,
    private val workspaceId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Optional header to select the Workspace for this request. The value is a Workspace ID (for
     * example, `wrkspc_011CZkZaBF1tNoB5wlCeusgy`).
     *
     * Only needed for credentials that can act on more than one Workspace. A credential that
     * belongs to a specific Workspace may omit it; if sent, it must match that Workspace.
     */
    fun workspaceId(): Optional<String> = Optional.ofNullable(workspaceId)

    /**
     * Agent identifier. Accepts the `agent` ID string, which pins the latest version for the
     * session, or an `agent` object with both id and version specified.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun agent(): Agent = body.agent()

    /**
     * ID of the `environment` defining the container configuration for this session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun environmentId(): String = body.environmentId()

    /**
     * Whether the agent can keep working and respond to messages while its tool calls run. Defaults
     * to disabled. Supported on select models; with `enabled`, session creation fails with an error
     * if the model does not support async tools.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun asyncTools(): Optional<BetaManagedAgentsSessionAsyncToolsParams> = body.asyncTools()

    /**
     * Enforced spend ceiling for the session. Omit to create an uncapped session. Every model the
     * session can run — the agent's model and each callable agent's model — must have a public list
     * price, or the request is rejected with reason `model_not_budgetable`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun budget(): Optional<BetaManagedAgentsBudgetLimit> = body.budget()

    /**
     * Initial events to send to the `session` at creation, processed in order. Supports
     * `user.message` and `user.define_outcome` events. Maximum 50 events.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun initialEvents(): Optional<List<InitialEvent>> = body.initialEvents()

    /**
     * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64 chars,
     * values up to 512 chars.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = body.metadata()

    /**
     * Resources (e.g. repositories, files) to mount into the session's container.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resources(): Optional<List<Resource>> = body.resources()

    /**
     * Human-readable session title.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun title(): Optional<String> = body.title()

    /**
     * Vault IDs for stored credentials the agent can use during the session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vaultIds(): Optional<List<String>> = body.vaultIds()

    /**
     * Returns the raw JSON value of [agent].
     *
     * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _agent(): JsonField<Agent> = body._agent()

    /**
     * Returns the raw JSON value of [environmentId].
     *
     * Unlike [environmentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _environmentId(): JsonField<String> = body._environmentId()

    /**
     * Returns the raw JSON value of [asyncTools].
     *
     * Unlike [asyncTools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _asyncTools(): JsonField<BetaManagedAgentsSessionAsyncToolsParams> = body._asyncTools()

    /**
     * Returns the raw JSON value of [budget].
     *
     * Unlike [budget], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _budget(): JsonField<BetaManagedAgentsBudgetLimit> = body._budget()

    /**
     * Returns the raw JSON value of [initialEvents].
     *
     * Unlike [initialEvents], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _initialEvents(): JsonField<List<InitialEvent>> = body._initialEvents()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<Metadata> = body._metadata()

    /**
     * Returns the raw JSON value of [resources].
     *
     * Unlike [resources], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _resources(): JsonField<List<Resource>> = body._resources()

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _title(): JsonField<String> = body._title()

    /**
     * Returns the raw JSON value of [vaultIds].
     *
     * Unlike [vaultIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _vaultIds(): JsonField<List<String>> = body._vaultIds()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SessionCreateParams].
         *
         * The following fields are required:
         * ```java
         * .agent()
         * .environmentId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SessionCreateParams]. */
    class Builder internal constructor() {

        private var betas: MutableList<AnthropicBeta>? = null
        private var workspaceId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sessionCreateParams: SessionCreateParams) = apply {
            betas = sessionCreateParams.betas?.toMutableList()
            workspaceId = sessionCreateParams.workspaceId
            body = sessionCreateParams.body.toBuilder()
            additionalHeaders = sessionCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = sessionCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header.
         */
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
         * - [agent]
         * - [environmentId]
         * - [asyncTools]
         * - [budget]
         * - [initialEvents]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Agent identifier. Accepts the `agent` ID string, which pins the latest version for the
         * session, or an `agent` object with both id and version specified.
         */
        fun agent(agent: Agent) = apply { body.agent(agent) }

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<Agent>) = apply { body.agent(agent) }

        /** Alias for calling [agent] with `Agent.ofString(string)`. */
        fun agent(string: String) = apply { body.agent(string) }

        /**
         * Alias for calling [agent] with
         * `Agent.ofBetaManagedAgentsAgentParams(betaManagedAgentsAgentParams)`.
         */
        fun agent(betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams) = apply {
            body.agent(betaManagedAgentsAgentParams)
        }

        /**
         * Alias for calling [agent] with
         * `Agent.ofBetaManagedAgentsAgentWithOverridesParams(betaManagedAgentsAgentWithOverridesParams)`.
         */
        fun agent(
            betaManagedAgentsAgentWithOverridesParams: BetaManagedAgentsAgentWithOverridesParams
        ) = apply { body.agent(betaManagedAgentsAgentWithOverridesParams) }

        /** ID of the `environment` defining the container configuration for this session. */
        fun environmentId(environmentId: String) = apply { body.environmentId(environmentId) }

        /**
         * Sets [Builder.environmentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.environmentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun environmentId(environmentId: JsonField<String>) = apply {
            body.environmentId(environmentId)
        }

        /**
         * Whether the agent can keep working and respond to messages while its tool calls run.
         * Defaults to disabled. Supported on select models; with `enabled`, session creation fails
         * with an error if the model does not support async tools.
         */
        fun asyncTools(asyncTools: BetaManagedAgentsSessionAsyncToolsParams) = apply {
            body.asyncTools(asyncTools)
        }

        /**
         * Sets [Builder.asyncTools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.asyncTools] with a well-typed
         * [BetaManagedAgentsSessionAsyncToolsParams] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun asyncTools(asyncTools: JsonField<BetaManagedAgentsSessionAsyncToolsParams>) = apply {
            body.asyncTools(asyncTools)
        }

        /**
         * Alias for calling [asyncTools] with
         * `BetaManagedAgentsSessionAsyncToolsParams.ofEnabled(enabled)`.
         */
        fun asyncTools(enabled: BetaManagedAgentsSessionAsyncToolsEnabledParams) = apply {
            body.asyncTools(enabled)
        }

        /**
         * Alias for calling [asyncTools] with
         * `BetaManagedAgentsSessionAsyncToolsParams.ofDisabled(disabled)`.
         */
        fun asyncTools(disabled: BetaManagedAgentsSessionAsyncToolsDisabledParams) = apply {
            body.asyncTools(disabled)
        }

        /**
         * Enforced spend ceiling for the session. Omit to create an uncapped session. Every model
         * the session can run — the agent's model and each callable agent's model — must have a
         * public list price, or the request is rejected with reason `model_not_budgetable`.
         */
        fun budget(budget: BetaManagedAgentsBudgetLimit) = apply { body.budget(budget) }

        /**
         * Sets [Builder.budget] to an arbitrary JSON value.
         *
         * You should usually call [Builder.budget] with a well-typed [BetaManagedAgentsBudgetLimit]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun budget(budget: JsonField<BetaManagedAgentsBudgetLimit>) = apply { body.budget(budget) }

        /**
         * Alias for calling [budget] with the following:
         * ```java
         * BetaManagedAgentsBudgetLimit.builder()
         *     .maxListCost(maxListCost)
         *     .build()
         * ```
         */
        fun limitBudget(maxListCost: BetaMonetaryAmount) = apply { body.limitBudget(maxListCost) }

        /**
         * Initial events to send to the `session` at creation, processed in order. Supports
         * `user.message` and `user.define_outcome` events. Maximum 50 events.
         */
        fun initialEvents(initialEvents: List<InitialEvent>) = apply {
            body.initialEvents(initialEvents)
        }

        /**
         * Sets [Builder.initialEvents] to an arbitrary JSON value.
         *
         * You should usually call [Builder.initialEvents] with a well-typed `List<InitialEvent>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun initialEvents(initialEvents: JsonField<List<InitialEvent>>) = apply {
            body.initialEvents(initialEvents)
        }

        /**
         * Adds a single [InitialEvent] to [initialEvents].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addInitialEvent(initialEvent: InitialEvent) = apply {
            body.addInitialEvent(initialEvent)
        }

        /** Alias for calling [addInitialEvent] with `InitialEvent.ofUserMessage(userMessage)`. */
        fun addInitialEvent(userMessage: BetaManagedAgentsUserMessageEventParams) = apply {
            body.addInitialEvent(userMessage)
        }

        /**
         * Alias for calling [addInitialEvent] with the following:
         * ```java
         * BetaManagedAgentsUserMessageEventParams.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addUserMessageInitialEvent(
            content: List<BetaManagedAgentsUserMessageEventParams.Content>
        ) = apply { body.addUserMessageInitialEvent(content) }

        /**
         * Alias for calling [addInitialEvent] with
         * `InitialEvent.ofUserDefineOutcome(userDefineOutcome)`.
         */
        fun addInitialEvent(userDefineOutcome: BetaManagedAgentsUserDefineOutcomeEventParams) =
            apply {
                body.addInitialEvent(userDefineOutcome)
            }

        /**
         * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64
         * chars, values up to 512 chars.
         */
        fun metadata(metadata: Metadata) = apply { body.metadata(metadata) }

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { body.metadata(metadata) }

        /** Resources (e.g. repositories, files) to mount into the session's container. */
        fun resources(resources: List<Resource>) = apply { body.resources(resources) }

        /**
         * Sets [Builder.resources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resources] with a well-typed `List<Resource>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun resources(resources: JsonField<List<Resource>>) = apply { body.resources(resources) }

        /**
         * Adds a single [Resource] to [resources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addResource(resource: Resource) = apply { body.addResource(resource) }

        /** Alias for calling [addResource] with `Resource.ofGitHubRepository(githubRepository)`. */
        fun addResource(githubRepository: BetaManagedAgentsGitHubRepositoryResourceParams) = apply {
            body.addResource(githubRepository)
        }

        /**
         * Alias for calling [addResource] with the following:
         * ```java
         * BetaManagedAgentsGitHubRepositoryResourceParams.builder()
         *     .url(url)
         *     .build()
         * ```
         */
        fun addGitHubRepositoryResource(url: String) = apply {
            body.addGitHubRepositoryResource(url)
        }

        /** Alias for calling [addResource] with `Resource.ofFile(file)`. */
        fun addResource(file: BetaManagedAgentsFileResourceParams) = apply {
            body.addResource(file)
        }

        /**
         * Alias for calling [addResource] with the following:
         * ```java
         * BetaManagedAgentsFileResourceParams.builder()
         *     .fileId(fileId)
         *     .build()
         * ```
         */
        fun addFileResource(fileId: String) = apply { body.addFileResource(fileId) }

        /** Alias for calling [addResource] with `Resource.ofMemoryStore(memoryStore)`. */
        fun addResource(memoryStore: BetaManagedAgentsMemoryStoreResourceParam) = apply {
            body.addResource(memoryStore)
        }

        /**
         * Alias for calling [addResource] with the following:
         * ```java
         * BetaManagedAgentsMemoryStoreResourceParam.builder()
         *     .memoryStoreId(memoryStoreId)
         *     .build()
         * ```
         */
        fun addMemoryStoreResource(memoryStoreId: String) = apply {
            body.addMemoryStoreResource(memoryStoreId)
        }

        /** Human-readable session title. */
        fun title(title: String?) = apply { body.title(title) }

        /** Alias for calling [Builder.title] with `title.orElse(null)`. */
        fun title(title: Optional<String>) = title(title.getOrNull())

        /**
         * Sets [Builder.title] to an arbitrary JSON value.
         *
         * You should usually call [Builder.title] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun title(title: JsonField<String>) = apply { body.title(title) }

        /** Vault IDs for stored credentials the agent can use during the session. */
        fun vaultIds(vaultIds: List<String>) = apply { body.vaultIds(vaultIds) }

        /**
         * Sets [Builder.vaultIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vaultIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun vaultIds(vaultIds: JsonField<List<String>>) = apply { body.vaultIds(vaultIds) }

        /**
         * Adds a single [String] to [vaultIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVaultId(vaultId: String) = apply { body.addVaultId(vaultId) }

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
         * Returns an immutable instance of [SessionCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .agent()
         * .environmentId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SessionCreateParams =
            SessionCreateParams(
                betas?.toImmutable(),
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
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("managed-agents-2026-04-01") - it) }
                                .joinToString(","),
                        )
                    }
                }
                workspaceId?.let { put("anthropic-workspace-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.sessions.create",
            route = "/v1/sessions",
            requestAttributes = {
                Attributes.builder()
                    .putField(
                        AttributeKey.stringKey("anthropic.session.environment.id"),
                        _environmentId(),
                    )
                    .build()
            },
            responseAttributes = { response ->
                if (response is BetaManagedAgentsSession) {
                    Attributes.builder()
                        .putField(
                            AttributeKey.stringKey("gen_ai.agent.name"),
                            response._agent().asKnown().getOrNull()?._name(),
                        )
                        .putField(
                            AttributeKey.stringKey("gen_ai.request.model"),
                            response
                                ._agent()
                                .asKnown()
                                .getOrNull()
                                ?._model()
                                ?.asKnown()
                                ?.getOrNull()
                                ?._id()
                                ?.asKnown()
                                ?.getOrNull()
                                ?._value(),
                        )
                        .build()
                } else {
                    Attributes.empty()
                }
            },
        )

    /** Request parameters for creating a `session`. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val agent: JsonField<Agent>,
        private val environmentId: JsonField<String>,
        private val asyncTools: JsonField<BetaManagedAgentsSessionAsyncToolsParams>,
        private val budget: JsonField<BetaManagedAgentsBudgetLimit>,
        private val initialEvents: JsonField<List<InitialEvent>>,
        private val metadata: JsonField<Metadata>,
        private val resources: JsonField<List<Resource>>,
        private val title: JsonField<String>,
        private val vaultIds: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
            @JsonProperty("environment_id")
            @ExcludeMissing
            environmentId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("async_tools")
            @ExcludeMissing
            asyncTools: JsonField<BetaManagedAgentsSessionAsyncToolsParams> = JsonMissing.of(),
            @JsonProperty("budget")
            @ExcludeMissing
            budget: JsonField<BetaManagedAgentsBudgetLimit> = JsonMissing.of(),
            @JsonProperty("initial_events")
            @ExcludeMissing
            initialEvents: JsonField<List<InitialEvent>> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("resources")
            @ExcludeMissing
            resources: JsonField<List<Resource>> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
            @JsonProperty("vault_ids")
            @ExcludeMissing
            vaultIds: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            agent,
            environmentId,
            asyncTools,
            budget,
            initialEvents,
            metadata,
            resources,
            title,
            vaultIds,
            mutableMapOf(),
        )

        /**
         * Agent identifier. Accepts the `agent` ID string, which pins the latest version for the
         * session, or an `agent` object with both id and version specified.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun agent(): Agent = agent.getRequired("agent")

        /**
         * ID of the `environment` defining the container configuration for this session.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun environmentId(): String = environmentId.getRequired("environment_id")

        /**
         * Whether the agent can keep working and respond to messages while its tool calls run.
         * Defaults to disabled. Supported on select models; with `enabled`, session creation fails
         * with an error if the model does not support async tools.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun asyncTools(): Optional<BetaManagedAgentsSessionAsyncToolsParams> =
            asyncTools.getOptional("async_tools")

        /**
         * Enforced spend ceiling for the session. Omit to create an uncapped session. Every model
         * the session can run — the agent's model and each callable agent's model — must have a
         * public list price, or the request is rejected with reason `model_not_budgetable`.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun budget(): Optional<BetaManagedAgentsBudgetLimit> = budget.getOptional("budget")

        /**
         * Initial events to send to the `session` at creation, processed in order. Supports
         * `user.message` and `user.define_outcome` events. Maximum 50 events.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun initialEvents(): Optional<List<InitialEvent>> =
            initialEvents.getOptional("initial_events")

        /**
         * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64
         * chars, values up to 512 chars.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * Resources (e.g. repositories, files) to mount into the session's container.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun resources(): Optional<List<Resource>> = resources.getOptional("resources")

        /**
         * Human-readable session title.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * Vault IDs for stored credentials the agent can use during the session.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun vaultIds(): Optional<List<String>> = vaultIds.getOptional("vault_ids")

        /**
         * Returns the raw JSON value of [agent].
         *
         * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent") @ExcludeMissing fun _agent(): JsonField<Agent> = agent

        /**
         * Returns the raw JSON value of [environmentId].
         *
         * Unlike [environmentId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("environment_id")
        @ExcludeMissing
        fun _environmentId(): JsonField<String> = environmentId

        /**
         * Returns the raw JSON value of [asyncTools].
         *
         * Unlike [asyncTools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("async_tools")
        @ExcludeMissing
        fun _asyncTools(): JsonField<BetaManagedAgentsSessionAsyncToolsParams> = asyncTools

        /**
         * Returns the raw JSON value of [budget].
         *
         * Unlike [budget], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("budget")
        @ExcludeMissing
        fun _budget(): JsonField<BetaManagedAgentsBudgetLimit> = budget

        /**
         * Returns the raw JSON value of [initialEvents].
         *
         * Unlike [initialEvents], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("initial_events")
        @ExcludeMissing
        fun _initialEvents(): JsonField<List<InitialEvent>> = initialEvents

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [resources].
         *
         * Unlike [resources], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("resources")
        @ExcludeMissing
        fun _resources(): JsonField<List<Resource>> = resources

        /**
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

        /**
         * Returns the raw JSON value of [vaultIds].
         *
         * Unlike [vaultIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("vault_ids")
        @ExcludeMissing
        fun _vaultIds(): JsonField<List<String>> = vaultIds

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
             * .agent()
             * .environmentId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var agent: JsonField<Agent>? = null
            private var environmentId: JsonField<String>? = null
            private var asyncTools: JsonField<BetaManagedAgentsSessionAsyncToolsParams> =
                JsonMissing.of()
            private var budget: JsonField<BetaManagedAgentsBudgetLimit> = JsonMissing.of()
            private var initialEvents: JsonField<MutableList<InitialEvent>>? = null
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var resources: JsonField<MutableList<Resource>>? = null
            private var title: JsonField<String> = JsonMissing.of()
            private var vaultIds: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                agent = body.agent
                environmentId = body.environmentId
                asyncTools = body.asyncTools
                budget = body.budget
                initialEvents =
                    body.initialEvents.map { it.toMutableList() }.takeUnless { it.isMissing() }
                metadata = body.metadata
                resources = body.resources.map { it.toMutableList() }.takeUnless { it.isMissing() }
                title = body.title
                vaultIds = body.vaultIds.map { it.toMutableList() }.takeUnless { it.isMissing() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Agent identifier. Accepts the `agent` ID string, which pins the latest version for
             * the session, or an `agent` object with both id and version specified.
             */
            fun agent(agent: Agent) = agent(JsonField.of(agent))

            /**
             * Sets [Builder.agent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun agent(agent: JsonField<Agent>) = apply { this.agent = agent }

            /** Alias for calling [agent] with `Agent.ofString(string)`. */
            fun agent(string: String) = agent(Agent.ofString(string))

            /**
             * Alias for calling [agent] with
             * `Agent.ofBetaManagedAgentsAgentParams(betaManagedAgentsAgentParams)`.
             */
            fun agent(betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams) =
                agent(Agent.ofBetaManagedAgentsAgentParams(betaManagedAgentsAgentParams))

            /**
             * Alias for calling [agent] with
             * `Agent.ofBetaManagedAgentsAgentWithOverridesParams(betaManagedAgentsAgentWithOverridesParams)`.
             */
            fun agent(
                betaManagedAgentsAgentWithOverridesParams: BetaManagedAgentsAgentWithOverridesParams
            ) =
                agent(
                    Agent.ofBetaManagedAgentsAgentWithOverridesParams(
                        betaManagedAgentsAgentWithOverridesParams
                    )
                )

            /** ID of the `environment` defining the container configuration for this session. */
            fun environmentId(environmentId: String) = environmentId(JsonField.of(environmentId))

            /**
             * Sets [Builder.environmentId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.environmentId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun environmentId(environmentId: JsonField<String>) = apply {
                this.environmentId = environmentId
            }

            /**
             * Whether the agent can keep working and respond to messages while its tool calls run.
             * Defaults to disabled. Supported on select models; with `enabled`, session creation
             * fails with an error if the model does not support async tools.
             */
            fun asyncTools(asyncTools: BetaManagedAgentsSessionAsyncToolsParams) =
                asyncTools(JsonField.of(asyncTools))

            /**
             * Sets [Builder.asyncTools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.asyncTools] with a well-typed
             * [BetaManagedAgentsSessionAsyncToolsParams] value instead. This method is primarily
             * for setting the field to an undocumented or not yet supported value.
             */
            fun asyncTools(asyncTools: JsonField<BetaManagedAgentsSessionAsyncToolsParams>) =
                apply {
                    this.asyncTools = asyncTools
                }

            /**
             * Alias for calling [asyncTools] with
             * `BetaManagedAgentsSessionAsyncToolsParams.ofEnabled(enabled)`.
             */
            fun asyncTools(enabled: BetaManagedAgentsSessionAsyncToolsEnabledParams) =
                asyncTools(BetaManagedAgentsSessionAsyncToolsParams.ofEnabled(enabled))

            /**
             * Alias for calling [asyncTools] with
             * `BetaManagedAgentsSessionAsyncToolsParams.ofDisabled(disabled)`.
             */
            fun asyncTools(disabled: BetaManagedAgentsSessionAsyncToolsDisabledParams) =
                asyncTools(BetaManagedAgentsSessionAsyncToolsParams.ofDisabled(disabled))

            /**
             * Enforced spend ceiling for the session. Omit to create an uncapped session. Every
             * model the session can run — the agent's model and each callable agent's model — must
             * have a public list price, or the request is rejected with reason
             * `model_not_budgetable`.
             */
            fun budget(budget: BetaManagedAgentsBudgetLimit) = budget(JsonField.of(budget))

            /**
             * Sets [Builder.budget] to an arbitrary JSON value.
             *
             * You should usually call [Builder.budget] with a well-typed
             * [BetaManagedAgentsBudgetLimit] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun budget(budget: JsonField<BetaManagedAgentsBudgetLimit>) = apply {
                this.budget = budget
            }

            /**
             * Alias for calling [budget] with the following:
             * ```java
             * BetaManagedAgentsBudgetLimit.builder()
             *     .maxListCost(maxListCost)
             *     .build()
             * ```
             */
            fun limitBudget(maxListCost: BetaMonetaryAmount) =
                budget(BetaManagedAgentsBudgetLimit.builder().maxListCost(maxListCost).build())

            /**
             * Initial events to send to the `session` at creation, processed in order. Supports
             * `user.message` and `user.define_outcome` events. Maximum 50 events.
             */
            fun initialEvents(initialEvents: List<InitialEvent>) =
                initialEvents(JsonField.of(initialEvents))

            /**
             * Sets [Builder.initialEvents] to an arbitrary JSON value.
             *
             * You should usually call [Builder.initialEvents] with a well-typed
             * `List<InitialEvent>` value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun initialEvents(initialEvents: JsonField<List<InitialEvent>>) = apply {
                this.initialEvents = initialEvents.map { it.toMutableList() }
            }

            /**
             * Adds a single [InitialEvent] to [initialEvents].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addInitialEvent(initialEvent: InitialEvent) = apply {
                initialEvents =
                    (initialEvents ?: JsonField.of(mutableListOf())).also {
                        checkKnown("initialEvents", it).add(initialEvent)
                    }
            }

            /**
             * Alias for calling [addInitialEvent] with `InitialEvent.ofUserMessage(userMessage)`.
             */
            fun addInitialEvent(userMessage: BetaManagedAgentsUserMessageEventParams) =
                addInitialEvent(InitialEvent.ofUserMessage(userMessage))

            /**
             * Alias for calling [addInitialEvent] with the following:
             * ```java
             * BetaManagedAgentsUserMessageEventParams.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addUserMessageInitialEvent(
                content: List<BetaManagedAgentsUserMessageEventParams.Content>
            ) =
                addInitialEvent(
                    BetaManagedAgentsUserMessageEventParams.builder().content(content).build()
                )

            /**
             * Alias for calling [addInitialEvent] with
             * `InitialEvent.ofUserDefineOutcome(userDefineOutcome)`.
             */
            fun addInitialEvent(userDefineOutcome: BetaManagedAgentsUserDefineOutcomeEventParams) =
                addInitialEvent(InitialEvent.ofUserDefineOutcome(userDefineOutcome))

            /**
             * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64
             * chars, values up to 512 chars.
             */
            fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /** Resources (e.g. repositories, files) to mount into the session's container. */
            fun resources(resources: List<Resource>) = resources(JsonField.of(resources))

            /**
             * Sets [Builder.resources] to an arbitrary JSON value.
             *
             * You should usually call [Builder.resources] with a well-typed `List<Resource>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun resources(resources: JsonField<List<Resource>>) = apply {
                this.resources = resources.map { it.toMutableList() }
            }

            /**
             * Adds a single [Resource] to [resources].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addResource(resource: Resource) = apply {
                resources =
                    (resources ?: JsonField.of(mutableListOf())).also {
                        checkKnown("resources", it).add(resource)
                    }
            }

            /**
             * Alias for calling [addResource] with `Resource.ofGitHubRepository(githubRepository)`.
             */
            fun addResource(githubRepository: BetaManagedAgentsGitHubRepositoryResourceParams) =
                addResource(Resource.ofGitHubRepository(githubRepository))

            /**
             * Alias for calling [addResource] with the following:
             * ```java
             * BetaManagedAgentsGitHubRepositoryResourceParams.builder()
             *     .url(url)
             *     .build()
             * ```
             */
            fun addGitHubRepositoryResource(url: String) =
                addResource(
                    BetaManagedAgentsGitHubRepositoryResourceParams.builder().url(url).build()
                )

            /** Alias for calling [addResource] with `Resource.ofFile(file)`. */
            fun addResource(file: BetaManagedAgentsFileResourceParams) =
                addResource(Resource.ofFile(file))

            /**
             * Alias for calling [addResource] with the following:
             * ```java
             * BetaManagedAgentsFileResourceParams.builder()
             *     .fileId(fileId)
             *     .build()
             * ```
             */
            fun addFileResource(fileId: String) =
                addResource(BetaManagedAgentsFileResourceParams.builder().fileId(fileId).build())

            /** Alias for calling [addResource] with `Resource.ofMemoryStore(memoryStore)`. */
            fun addResource(memoryStore: BetaManagedAgentsMemoryStoreResourceParam) =
                addResource(Resource.ofMemoryStore(memoryStore))

            /**
             * Alias for calling [addResource] with the following:
             * ```java
             * BetaManagedAgentsMemoryStoreResourceParam.builder()
             *     .memoryStoreId(memoryStoreId)
             *     .build()
             * ```
             */
            fun addMemoryStoreResource(memoryStoreId: String) =
                addResource(
                    BetaManagedAgentsMemoryStoreResourceParam.builder()
                        .memoryStoreId(memoryStoreId)
                        .build()
                )

            /** Human-readable session title. */
            fun title(title: String?) = title(JsonField.ofNullable(title))

            /** Alias for calling [Builder.title] with `title.orElse(null)`. */
            fun title(title: Optional<String>) = title(title.getOrNull())

            /**
             * Sets [Builder.title] to an arbitrary JSON value.
             *
             * You should usually call [Builder.title] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun title(title: JsonField<String>) = apply { this.title = title }

            /** Vault IDs for stored credentials the agent can use during the session. */
            fun vaultIds(vaultIds: List<String>) = vaultIds(JsonField.of(vaultIds))

            /**
             * Sets [Builder.vaultIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.vaultIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun vaultIds(vaultIds: JsonField<List<String>>) = apply {
                this.vaultIds = vaultIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [vaultIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addVaultId(vaultId: String) = apply {
                vaultIds =
                    (vaultIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("vaultIds", it).add(vaultId)
                    }
            }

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
             * .agent()
             * .environmentId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("agent", agent),
                    checkRequired("environmentId", environmentId),
                    asyncTools,
                    budget,
                    (initialEvents ?: JsonMissing.of()).map { it.toImmutable() },
                    metadata,
                    (resources ?: JsonMissing.of()).map { it.toImmutable() },
                    title,
                    (vaultIds ?: JsonMissing.of()).map { it.toImmutable() },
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

            agent().validate()
            environmentId()
            asyncTools().ifPresent { it.validate() }
            budget().ifPresent { it.validate() }
            initialEvents().ifPresent { it.forEach { it.validate() } }
            metadata().ifPresent { it.validate() }
            resources().ifPresent { it.forEach { it.validate() } }
            title()
            vaultIds()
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
            (agent.asKnown().getOrNull()?.validity() ?: 0) +
                (if (environmentId.asKnown().isPresent) 1 else 0) +
                (asyncTools.asKnown().getOrNull()?.validity() ?: 0) +
                (budget.asKnown().getOrNull()?.validity() ?: 0) +
                (initialEvents.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (resources.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (title.asKnown().isPresent) 1 else 0) +
                (vaultIds.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                agent == other.agent &&
                environmentId == other.environmentId &&
                asyncTools == other.asyncTools &&
                budget == other.budget &&
                initialEvents == other.initialEvents &&
                metadata == other.metadata &&
                resources == other.resources &&
                title == other.title &&
                vaultIds == other.vaultIds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                agent,
                environmentId,
                asyncTools,
                budget,
                initialEvents,
                metadata,
                resources,
                title,
                vaultIds,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{agent=$agent, environmentId=$environmentId, asyncTools=$asyncTools, budget=$budget, initialEvents=$initialEvents, metadata=$metadata, resources=$resources, title=$title, vaultIds=$vaultIds, additionalProperties=$additionalProperties}"
    }

    /**
     * Agent identifier. Accepts the `agent` ID string, which pins the latest version for the
     * session, or an `agent` object with both id and version specified.
     */
    @JsonDeserialize(using = Agent.Deserializer::class)
    @JsonSerialize(using = Agent.Serializer::class)
    class Agent
    private constructor(
        private val string: String? = null,
        private val betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams? = null,
        private val betaManagedAgentsAgentWithOverridesParams:
            BetaManagedAgentsAgentWithOverridesParams? =
            null,
        private val _json: JsonValue? = null,
    ) {

        fun id(): Optional<String> =
            when {
                string != null -> Optional.empty()
                betaManagedAgentsAgentParams != null ->
                    Optional.of(betaManagedAgentsAgentParams.id())
                betaManagedAgentsAgentWithOverridesParams != null ->
                    Optional.of(betaManagedAgentsAgentWithOverridesParams.id())
                else -> _json.getProperty<String>("id").asKnown()
            }

        fun version(): Optional<Int> =
            when {
                string != null -> Optional.empty()
                betaManagedAgentsAgentParams != null -> betaManagedAgentsAgentParams.version()
                betaManagedAgentsAgentWithOverridesParams != null ->
                    betaManagedAgentsAgentWithOverridesParams.version()
                else -> _json.getProperty<Int>("version").asKnown()
            }

        fun string(): Optional<String> = Optional.ofNullable(string)

        /**
         * Specification for an Agent. Provide a specific `version` or use the short-form
         * `agent="agent_id"` for the most recent version
         */
        fun betaManagedAgentsAgentParams(): Optional<BetaManagedAgentsAgentParams> =
            Optional.ofNullable(betaManagedAgentsAgentParams)

        /**
         * Reference to an `agent` plus optional configuration overrides. Each provided field
         * replaces the agent's value for the caller's use; the agent resource is unchanged.
         */
        fun betaManagedAgentsAgentWithOverridesParams():
            Optional<BetaManagedAgentsAgentWithOverridesParams> =
            Optional.ofNullable(betaManagedAgentsAgentWithOverridesParams)

        fun isString(): Boolean = string != null

        fun isBetaManagedAgentsAgentParams(): Boolean = betaManagedAgentsAgentParams != null

        fun isBetaManagedAgentsAgentWithOverridesParams(): Boolean =
            betaManagedAgentsAgentWithOverridesParams != null

        fun asString(): String = string.getOrThrow("string")

        /**
         * Specification for an Agent. Provide a specific `version` or use the short-form
         * `agent="agent_id"` for the most recent version
         */
        fun asBetaManagedAgentsAgentParams(): BetaManagedAgentsAgentParams =
            betaManagedAgentsAgentParams.getOrThrow("betaManagedAgentsAgentParams")

        /**
         * Reference to an `agent` plus optional configuration overrides. Each provided field
         * replaces the agent's value for the caller's use; the agent resource is unchanged.
         */
        fun asBetaManagedAgentsAgentWithOverridesParams():
            BetaManagedAgentsAgentWithOverridesParams =
            betaManagedAgentsAgentWithOverridesParams.getOrThrow(
                "betaManagedAgentsAgentWithOverridesParams"
            )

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
         * Optional<String> result = agent.accept(new Agent.Visitor<Optional<String>>() {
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
                betaManagedAgentsAgentParams != null ->
                    visitor.visitBetaManagedAgentsAgentParams(betaManagedAgentsAgentParams)
                betaManagedAgentsAgentWithOverridesParams != null ->
                    visitor.visitBetaManagedAgentsAgentWithOverridesParams(
                        betaManagedAgentsAgentWithOverridesParams
                    )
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
        fun validate(): Agent = apply {
            if (validated) {
                return@apply
            }

            when {
                string != null -> {}
                betaManagedAgentsAgentParams != null -> betaManagedAgentsAgentParams.validate()
                betaManagedAgentsAgentWithOverridesParams != null ->
                    betaManagedAgentsAgentWithOverridesParams.validate()
                else -> throw AnthropicInvalidDataException("Unknown Agent: $_json")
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
                betaManagedAgentsAgentParams != null -> betaManagedAgentsAgentParams.validity()
                betaManagedAgentsAgentWithOverridesParams != null ->
                    betaManagedAgentsAgentWithOverridesParams.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Agent &&
                string == other.string &&
                betaManagedAgentsAgentParams == other.betaManagedAgentsAgentParams &&
                betaManagedAgentsAgentWithOverridesParams ==
                    other.betaManagedAgentsAgentWithOverridesParams
        }

        override fun hashCode(): Int =
            Objects.hash(
                string,
                betaManagedAgentsAgentParams,
                betaManagedAgentsAgentWithOverridesParams,
            )

        override fun toString(): String =
            when {
                string != null -> "Agent{string=$string}"
                betaManagedAgentsAgentParams != null ->
                    "Agent{betaManagedAgentsAgentParams=$betaManagedAgentsAgentParams}"
                betaManagedAgentsAgentWithOverridesParams != null ->
                    "Agent{betaManagedAgentsAgentWithOverridesParams=$betaManagedAgentsAgentWithOverridesParams}"
                _json != null -> "Agent{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Agent")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Agent(string = string)

            /**
             * Specification for an Agent. Provide a specific `version` or use the short-form
             * `agent="agent_id"` for the most recent version
             */
            @JvmStatic
            fun ofBetaManagedAgentsAgentParams(
                betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams
            ) = Agent(betaManagedAgentsAgentParams = betaManagedAgentsAgentParams)

            /**
             * Returns an immutable instance of [Agent] whose [ofBetaManagedAgentsAgentParams]
             * variant is built from the given required [id].
             */
            @JvmStatic
            fun ofBetaManagedAgentsAgentParams(id: String) =
                ofBetaManagedAgentsAgentParams(BetaManagedAgentsAgentParams.of(id))

            /**
             * Reference to an `agent` plus optional configuration overrides. Each provided field
             * replaces the agent's value for the caller's use; the agent resource is unchanged.
             */
            @JvmStatic
            fun ofBetaManagedAgentsAgentWithOverridesParams(
                betaManagedAgentsAgentWithOverridesParams: BetaManagedAgentsAgentWithOverridesParams
            ) =
                Agent(
                    betaManagedAgentsAgentWithOverridesParams =
                        betaManagedAgentsAgentWithOverridesParams
                )

            /**
             * Returns an immutable instance of [Agent] whose
             * [ofBetaManagedAgentsAgentWithOverridesParams] variant is built from the given
             * required [id].
             */
            @JvmStatic
            fun ofBetaManagedAgentsAgentWithOverridesParams(id: String) =
                ofBetaManagedAgentsAgentWithOverridesParams(
                    BetaManagedAgentsAgentWithOverridesParams.of(id)
                )
        }

        /** An interface that defines how to map each variant of [Agent] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T

            /**
             * Specification for an Agent. Provide a specific `version` or use the short-form
             * `agent="agent_id"` for the most recent version
             */
            fun visitBetaManagedAgentsAgentParams(
                betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams
            ): T

            /**
             * Reference to an `agent` plus optional configuration overrides. Each provided field
             * replaces the agent's value for the caller's use; the agent resource is unchanged.
             */
            fun visitBetaManagedAgentsAgentWithOverridesParams(
                betaManagedAgentsAgentWithOverridesParams: BetaManagedAgentsAgentWithOverridesParams
            ): T

            /**
             * Maps an unknown variant of [Agent] to a value of type [T].
             *
             * An instance of [Agent] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Agent: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Agent>(Agent::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Agent {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsAgentParams>())
                                ?.let { Agent(betaManagedAgentsAgentParams = it, _json = json) },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<BetaManagedAgentsAgentWithOverridesParams>(),
                                )
                                ?.let {
                                    Agent(
                                        betaManagedAgentsAgentWithOverridesParams = it,
                                        _json = json,
                                    )
                                },
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                Agent(string = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Agent(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Agent>(Agent::class) {

            override fun serialize(
                value: Agent,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.betaManagedAgentsAgentParams != null ->
                        generator.writeObject(value.betaManagedAgentsAgentParams)
                    value.betaManagedAgentsAgentWithOverridesParams != null ->
                        generator.writeObject(value.betaManagedAgentsAgentWithOverridesParams)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Agent")
                }
            }
        }
    }

    /**
     * An event sent to the `session` immediately after it is created. Supports `user.message` and
     * `user.define_outcome`.
     */
    @JsonDeserialize(using = InitialEvent.Deserializer::class)
    @JsonSerialize(using = InitialEvent.Serializer::class)
    class InitialEvent
    private constructor(
        private val userMessage: BetaManagedAgentsUserMessageEventParams? = null,
        private val userDefineOutcome: BetaManagedAgentsUserDefineOutcomeEventParams? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                userMessage != null -> Type.USER_MESSAGE
                userDefineOutcome != null -> Type.USER_DEFINE_OUTCOME
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        /** Parameters for sending a user message to the session. */
        fun userMessage(): Optional<BetaManagedAgentsUserMessageEventParams> =
            Optional.ofNullable(userMessage)

        /**
         * Parameters for defining an outcome the agent should work toward. The agent begins work on
         * receipt.
         */
        fun userDefineOutcome(): Optional<BetaManagedAgentsUserDefineOutcomeEventParams> =
            Optional.ofNullable(userDefineOutcome)

        fun isUserMessage(): Boolean = userMessage != null

        fun isUserDefineOutcome(): Boolean = userDefineOutcome != null

        /** Parameters for sending a user message to the session. */
        fun asUserMessage(): BetaManagedAgentsUserMessageEventParams =
            userMessage.getOrThrow("userMessage")

        /**
         * Parameters for defining an outcome the agent should work toward. The agent begins work on
         * receipt.
         */
        fun asUserDefineOutcome(): BetaManagedAgentsUserDefineOutcomeEventParams =
            userDefineOutcome.getOrThrow("userDefineOutcome")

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
         * Optional<String> result = initialEvent.accept(new InitialEvent.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitUserMessage(BetaManagedAgentsUserMessageEventParams userMessage) {
         *         return Optional.of(userMessage.toString());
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
                userMessage != null -> visitor.visitUserMessage(userMessage)
                userDefineOutcome != null -> visitor.visitUserDefineOutcome(userDefineOutcome)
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
        fun validate(): InitialEvent = apply {
            if (validated) {
                return@apply
            }

            when {
                userMessage != null -> userMessage.validate()
                userDefineOutcome != null -> userDefineOutcome.validate()
                else -> throw AnthropicInvalidDataException("Unknown InitialEvent: $_json")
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
                userMessage != null -> userMessage.validity()
                userDefineOutcome != null -> userDefineOutcome.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is InitialEvent &&
                userMessage == other.userMessage &&
                userDefineOutcome == other.userDefineOutcome
        }

        override fun hashCode(): Int = Objects.hash(userMessage, userDefineOutcome)

        override fun toString(): String =
            when {
                userMessage != null -> "InitialEvent{userMessage=$userMessage}"
                userDefineOutcome != null -> "InitialEvent{userDefineOutcome=$userDefineOutcome}"
                _json != null -> "InitialEvent{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid InitialEvent")
            }

        companion object {

            /** Parameters for sending a user message to the session. */
            @JvmStatic
            fun ofUserMessage(userMessage: BetaManagedAgentsUserMessageEventParams) =
                InitialEvent(userMessage = userMessage)

            /**
             * Returns an immutable instance of [InitialEvent] whose [ofUserMessage] variant is
             * built from the given required [content].
             */
            @JvmStatic
            fun ofUserMessage(content: List<BetaManagedAgentsUserMessageEventParams.Content>) =
                ofUserMessage(BetaManagedAgentsUserMessageEventParams.of(content))

            /**
             * Parameters for defining an outcome the agent should work toward. The agent begins
             * work on receipt.
             */
            @JvmStatic
            fun ofUserDefineOutcome(
                userDefineOutcome: BetaManagedAgentsUserDefineOutcomeEventParams
            ) = InitialEvent(userDefineOutcome = userDefineOutcome)
        }

        /**
         * An interface that defines how to map each variant of [InitialEvent] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            /** Parameters for sending a user message to the session. */
            fun visitUserMessage(userMessage: BetaManagedAgentsUserMessageEventParams): T

            /**
             * Parameters for defining an outcome the agent should work toward. The agent begins
             * work on receipt.
             */
            fun visitUserDefineOutcome(
                userDefineOutcome: BetaManagedAgentsUserDefineOutcomeEventParams
            ): T

            /**
             * Maps an unknown variant of [InitialEvent] to a value of type [T].
             *
             * An instance of [InitialEvent] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown InitialEvent: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<InitialEvent>(InitialEvent::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): InitialEvent {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "user.message" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsUserMessageEventParams>(),
                            )
                            ?.let { InitialEvent(userMessage = it, _json = json) }
                            ?: InitialEvent(_json = json)
                    }
                    "user.define_outcome" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsUserDefineOutcomeEventParams>(),
                            )
                            ?.let { InitialEvent(userDefineOutcome = it, _json = json) }
                            ?: InitialEvent(_json = json)
                    }
                }

                return InitialEvent(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<InitialEvent>(InitialEvent::class) {

            override fun serialize(
                value: InitialEvent,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.userMessage != null -> generator.writeObject(value.userMessage)
                    value.userDefineOutcome != null ->
                        generator.writeObject(value.userDefineOutcome)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid InitialEvent")
                }
            }
        }

        class Type private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val USER_MESSAGE = Type(JsonField.of("user.message"))

                @JvmField val USER_DEFINE_OUTCOME = Type(JsonField.of("user.define_outcome"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "user.message" -> USER_MESSAGE
                        "user.define_outcome" -> USER_DEFINE_OUTCOME
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                USER_MESSAGE,
                USER_DEFINE_OUTCOME,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                USER_MESSAGE,
                USER_DEFINE_OUTCOME,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    USER_MESSAGE -> Value.USER_MESSAGE
                    USER_DEFINE_OUTCOME -> Value.USER_DEFINE_OUTCOME
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws AnthropicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    USER_MESSAGE -> Known.USER_MESSAGE
                    USER_DEFINE_OUTCOME -> Known.USER_DEFINE_OUTCOME
                    else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws AnthropicInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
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

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }
    }

    /**
     * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64 chars,
     * values up to 512 chars.
     */
    class Metadata
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Metadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                additionalProperties = metadata.additionalProperties.toMutableMap()
            }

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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Metadata = Metadata(additionalProperties.toImmutable())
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
    }

    /** Union of resources that can be mounted into a session. */
    @JsonDeserialize(using = Resource.Deserializer::class)
    @JsonSerialize(using = Resource.Serializer::class)
    class Resource
    private constructor(
        private val githubRepository: BetaManagedAgentsGitHubRepositoryResourceParams? = null,
        private val file: BetaManagedAgentsFileResourceParams? = null,
        private val memoryStore: BetaManagedAgentsMemoryStoreResourceParam? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                githubRepository != null -> Type.GITHUB_REPOSITORY
                file != null -> Type.FILE
                memoryStore != null -> Type.MEMORY_STORE
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        fun mountPath(): Optional<String> =
            when {
                githubRepository != null -> githubRepository.mountPath()
                file != null -> file.mountPath()
                memoryStore != null -> Optional.empty()
                else -> _json.getProperty<String>("mount_path").asKnown()
            }

        /** Mount a GitHub repository into the session's container. */
        fun githubRepository(): Optional<BetaManagedAgentsGitHubRepositoryResourceParams> =
            Optional.ofNullable(githubRepository)

        /** Mount a file uploaded via the Files API into the session. */
        fun file(): Optional<BetaManagedAgentsFileResourceParams> = Optional.ofNullable(file)

        /** Parameters for attaching a memory store to an agent session. */
        fun memoryStore(): Optional<BetaManagedAgentsMemoryStoreResourceParam> =
            Optional.ofNullable(memoryStore)

        fun isGitHubRepository(): Boolean = githubRepository != null

        fun isFile(): Boolean = file != null

        fun isMemoryStore(): Boolean = memoryStore != null

        /** Mount a GitHub repository into the session's container. */
        fun asGitHubRepository(): BetaManagedAgentsGitHubRepositoryResourceParams =
            githubRepository.getOrThrow("githubRepository")

        /** Mount a file uploaded via the Files API into the session. */
        fun asFile(): BetaManagedAgentsFileResourceParams = file.getOrThrow("file")

        /** Parameters for attaching a memory store to an agent session. */
        fun asMemoryStore(): BetaManagedAgentsMemoryStoreResourceParam =
            memoryStore.getOrThrow("memoryStore")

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
         * Optional<String> result = resource.accept(new Resource.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitGitHubRepository(BetaManagedAgentsGitHubRepositoryResourceParams githubRepository) {
         *         return Optional.of(githubRepository.toString());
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
                githubRepository != null -> visitor.visitGitHubRepository(githubRepository)
                file != null -> visitor.visitFile(file)
                memoryStore != null -> visitor.visitMemoryStore(memoryStore)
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
        fun validate(): Resource = apply {
            if (validated) {
                return@apply
            }

            when {
                githubRepository != null -> githubRepository.validate()
                file != null -> file.validate()
                memoryStore != null -> memoryStore.validate()
                else -> throw AnthropicInvalidDataException("Unknown Resource: $_json")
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
                githubRepository != null -> githubRepository.validity()
                file != null -> file.validity()
                memoryStore != null -> memoryStore.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Resource &&
                githubRepository == other.githubRepository &&
                file == other.file &&
                memoryStore == other.memoryStore
        }

        override fun hashCode(): Int = Objects.hash(githubRepository, file, memoryStore)

        override fun toString(): String =
            when {
                githubRepository != null -> "Resource{githubRepository=$githubRepository}"
                file != null -> "Resource{file=$file}"
                memoryStore != null -> "Resource{memoryStore=$memoryStore}"
                _json != null -> "Resource{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Resource")
            }

        companion object {

            /** Mount a GitHub repository into the session's container. */
            @JvmStatic
            fun ofGitHubRepository(
                githubRepository: BetaManagedAgentsGitHubRepositoryResourceParams
            ) = Resource(githubRepository = githubRepository)

            /**
             * Returns an immutable instance of [Resource] whose [ofGitHubRepository] variant is
             * built from the given required [url].
             */
            @JvmStatic
            fun ofGitHubRepository(url: String) =
                ofGitHubRepository(BetaManagedAgentsGitHubRepositoryResourceParams.of(url))

            /** Mount a file uploaded via the Files API into the session. */
            @JvmStatic fun ofFile(file: BetaManagedAgentsFileResourceParams) = Resource(file = file)

            /**
             * Returns an immutable instance of [Resource] whose [ofFile] variant is built from the
             * given required [fileId].
             */
            @JvmStatic
            fun ofFile(fileId: String) = ofFile(BetaManagedAgentsFileResourceParams.of(fileId))

            /** Parameters for attaching a memory store to an agent session. */
            @JvmStatic
            fun ofMemoryStore(memoryStore: BetaManagedAgentsMemoryStoreResourceParam) =
                Resource(memoryStore = memoryStore)

            /**
             * Returns an immutable instance of [Resource] whose [ofMemoryStore] variant is built
             * from the given required [memoryStoreId].
             */
            @JvmStatic
            fun ofMemoryStore(memoryStoreId: String) =
                ofMemoryStore(BetaManagedAgentsMemoryStoreResourceParam.of(memoryStoreId))
        }

        /**
         * An interface that defines how to map each variant of [Resource] to a value of type [T].
         */
        interface Visitor<out T> {

            /** Mount a GitHub repository into the session's container. */
            fun visitGitHubRepository(
                githubRepository: BetaManagedAgentsGitHubRepositoryResourceParams
            ): T

            /** Mount a file uploaded via the Files API into the session. */
            fun visitFile(file: BetaManagedAgentsFileResourceParams): T

            /** Parameters for attaching a memory store to an agent session. */
            fun visitMemoryStore(memoryStore: BetaManagedAgentsMemoryStoreResourceParam): T

            /**
             * Maps an unknown variant of [Resource] to a value of type [T].
             *
             * An instance of [Resource] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Resource: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Resource>(Resource::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Resource {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "github_repository" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsGitHubRepositoryResourceParams>(),
                            )
                            ?.let { Resource(githubRepository = it, _json = json) }
                            ?: Resource(_json = json)
                    }
                    "file" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsFileResourceParams>(),
                            )
                            ?.let { Resource(file = it, _json = json) } ?: Resource(_json = json)
                    }
                    "memory_store" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsMemoryStoreResourceParam>(),
                            )
                            ?.let { Resource(memoryStore = it, _json = json) }
                            ?: Resource(_json = json)
                    }
                }

                return Resource(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Resource>(Resource::class) {

            override fun serialize(
                value: Resource,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.githubRepository != null -> generator.writeObject(value.githubRepository)
                    value.file != null -> generator.writeObject(value.file)
                    value.memoryStore != null -> generator.writeObject(value.memoryStore)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Resource")
                }
            }
        }

        class Type private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val GITHUB_REPOSITORY = Type(JsonField.of("github_repository"))

                @JvmField val FILE = Type(JsonField.of("file"))

                @JvmField val MEMORY_STORE = Type(JsonField.of("memory_store"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "github_repository" -> GITHUB_REPOSITORY
                        "file" -> FILE
                        "memory_store" -> MEMORY_STORE
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                GITHUB_REPOSITORY,
                FILE,
                MEMORY_STORE,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                GITHUB_REPOSITORY,
                FILE,
                MEMORY_STORE,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    GITHUB_REPOSITORY -> Value.GITHUB_REPOSITORY
                    FILE -> Value.FILE
                    MEMORY_STORE -> Value.MEMORY_STORE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws AnthropicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    GITHUB_REPOSITORY -> Known.GITHUB_REPOSITORY
                    FILE -> Known.FILE
                    MEMORY_STORE -> Known.MEMORY_STORE
                    else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws AnthropicInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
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

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SessionCreateParams &&
            betas == other.betas &&
            workspaceId == other.workspaceId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(betas, workspaceId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SessionCreateParams{betas=$betas, workspaceId=$workspaceId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

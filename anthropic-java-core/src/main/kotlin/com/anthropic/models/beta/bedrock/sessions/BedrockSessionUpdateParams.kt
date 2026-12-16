package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Update Session */
class BedrockSessionUpdateParams
private constructor(
    private val sessionId: String?,
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Unique identifier of the session to update. */
    fun sessionId(): Optional<String> = Optional.ofNullable(sessionId)

    /** This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Agent configuration update. Only `tools` and `mcp_servers` are updatable mid-session. The
     * session must not be running. Null is treated as absent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun agent(): Optional<BetaManagedAgentsBedrockSessionAgentUpdate> = body.agent()

    /**
     * Enforced spend ceiling for the session. Set an object to replace the budget of a session that
     * was created with one, or `null` to remove it; omit this field to keep the budget. A budget
     * cannot be added to a session created without one, and a removed budget cannot be re-added.
     * You can change the budget until the session is terminated. An object fails with a 400 error
     * if its `max_list_cost` is at or below the session's consumed list cost, or if the session has
     * used a model that has no list price. `null` skips those two checks, and changes nothing on a
     * session that has no budget. A change restarts the work that the budget stopped, with no new
     * event from the client. In a session that has an `s3_mount` or `s3_object` resource,
     * restarting the work also starts the sandbox if none is running. If the sandbox does not
     * start, the update still succeeds. In such a session, `session.error` events report a failed
     * mount or copy, or a `working_directory` that cannot be created, and can report other causes.
     * If the service does not support this field, the request fails with a 400 error that names
     * `budget`, even with `null`, and nothing is saved. A retry does not help. To make the other
     * changes, send the request again without this field. The session's budget then stays as it
     * was.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun budget(): Optional<BetaManagedAgentsBudgetLimit> = body.budget()

    /**
     * Changes to the metadata. Set a key to a string to add or replace it, or to null to delete it.
     * Omit this field to keep the metadata as it is. Do not set the whole field to null. It does
     * not clear the metadata: the service either ignores the null or fails the request with a 400
     * error and saves nothing. To clear the metadata, set each key to null.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = body.metadata()

    /**
     * Human-readable session title. Null leaves the title unchanged.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun title(): Optional<String> = body.title()

    /**
     * Returns the raw JSON value of [agent].
     *
     * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _agent(): JsonField<BetaManagedAgentsBedrockSessionAgentUpdate> = body._agent()

    /**
     * Returns the raw JSON value of [budget].
     *
     * Unlike [budget], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _budget(): JsonField<BetaManagedAgentsBudgetLimit> = body._budget()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<Metadata> = body._metadata()

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _title(): JsonField<String> = body._title()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): BedrockSessionUpdateParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [BedrockSessionUpdateParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BedrockSessionUpdateParams]. */
    class Builder internal constructor() {

        private var sessionId: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(bedrockSessionUpdateParams: BedrockSessionUpdateParams) = apply {
            sessionId = bedrockSessionUpdateParams.sessionId
            betas = bedrockSessionUpdateParams.betas?.toMutableList()
            body = bedrockSessionUpdateParams.body.toBuilder()
            additionalHeaders = bedrockSessionUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = bedrockSessionUpdateParams.additionalQueryParams.toBuilder()
        }

        /** Unique identifier of the session to update. */
        fun sessionId(sessionId: String?) = apply { this.sessionId = sessionId }

        /** Alias for calling [Builder.sessionId] with `sessionId.orElse(null)`. */
        fun sessionId(sessionId: Optional<String>) = sessionId(sessionId.getOrNull())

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
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [agent]
         * - [budget]
         * - [metadata]
         * - [title]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Agent configuration update. Only `tools` and `mcp_servers` are updatable mid-session. The
         * session must not be running. Null is treated as absent.
         */
        fun agent(agent: BetaManagedAgentsBedrockSessionAgentUpdate?) = apply { body.agent(agent) }

        /** Alias for calling [Builder.agent] with `agent.orElse(null)`. */
        fun agent(agent: Optional<BetaManagedAgentsBedrockSessionAgentUpdate>) =
            agent(agent.getOrNull())

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed
         * [BetaManagedAgentsBedrockSessionAgentUpdate] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<BetaManagedAgentsBedrockSessionAgentUpdate>) = apply {
            body.agent(agent)
        }

        /**
         * Enforced spend ceiling for the session. Set an object to replace the budget of a session
         * that was created with one, or `null` to remove it; omit this field to keep the budget. A
         * budget cannot be added to a session created without one, and a removed budget cannot be
         * re-added. You can change the budget until the session is terminated. An object fails with
         * a 400 error if its `max_list_cost` is at or below the session's consumed list cost, or if
         * the session has used a model that has no list price. `null` skips those two checks, and
         * changes nothing on a session that has no budget. A change restarts the work that the
         * budget stopped, with no new event from the client. In a session that has an `s3_mount` or
         * `s3_object` resource, restarting the work also starts the sandbox if none is running. If
         * the sandbox does not start, the update still succeeds. In such a session, `session.error`
         * events report a failed mount or copy, or a `working_directory` that cannot be created,
         * and can report other causes. If the service does not support this field, the request
         * fails with a 400 error that names `budget`, even with `null`, and nothing is saved. A
         * retry does not help. To make the other changes, send the request again without this
         * field. The session's budget then stays as it was.
         */
        fun budget(budget: BetaManagedAgentsBudgetLimit?) = apply { body.budget(budget) }

        /** Alias for calling [Builder.budget] with `budget.orElse(null)`. */
        fun budget(budget: Optional<BetaManagedAgentsBudgetLimit>) = budget(budget.getOrNull())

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
         * Changes to the metadata. Set a key to a string to add or replace it, or to null to delete
         * it. Omit this field to keep the metadata as it is. Do not set the whole field to null. It
         * does not clear the metadata: the service either ignores the null or fails the request
         * with a 400 error and saves nothing. To clear the metadata, set each key to null.
         */
        fun metadata(metadata: Metadata?) = apply { body.metadata(metadata) }

        /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
        fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { body.metadata(metadata) }

        /** Human-readable session title. Null leaves the title unchanged. */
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
         * Returns an immutable instance of [BedrockSessionUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BedrockSessionUpdateParams =
            BedrockSessionUpdateParams(
                sessionId,
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sessionId ?: ""
            else -> ""
        }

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
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.sessions.update",
            route = "/v1/sessions/{session_id}",
            attributes = mapOf("anthropic.session.id" to _pathParam(0)),
        )

    /**
     * Request parameters for updating a `session` on Amazon Bedrock. Omit a field to preserve its
     * current value.
     */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val agent: JsonField<BetaManagedAgentsBedrockSessionAgentUpdate>,
        private val budget: JsonField<BetaManagedAgentsBudgetLimit>,
        private val metadata: JsonField<Metadata>,
        private val title: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("agent")
            @ExcludeMissing
            agent: JsonField<BetaManagedAgentsBedrockSessionAgentUpdate> = JsonMissing.of(),
            @JsonProperty("budget")
            @ExcludeMissing
            budget: JsonField<BetaManagedAgentsBudgetLimit> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
        ) : this(agent, budget, metadata, title, mutableMapOf())

        /**
         * Agent configuration update. Only `tools` and `mcp_servers` are updatable mid-session. The
         * session must not be running. Null is treated as absent.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun agent(): Optional<BetaManagedAgentsBedrockSessionAgentUpdate> =
            agent.getOptional("agent")

        /**
         * Enforced spend ceiling for the session. Set an object to replace the budget of a session
         * that was created with one, or `null` to remove it; omit this field to keep the budget. A
         * budget cannot be added to a session created without one, and a removed budget cannot be
         * re-added. You can change the budget until the session is terminated. An object fails with
         * a 400 error if its `max_list_cost` is at or below the session's consumed list cost, or if
         * the session has used a model that has no list price. `null` skips those two checks, and
         * changes nothing on a session that has no budget. A change restarts the work that the
         * budget stopped, with no new event from the client. In a session that has an `s3_mount` or
         * `s3_object` resource, restarting the work also starts the sandbox if none is running. If
         * the sandbox does not start, the update still succeeds. In such a session, `session.error`
         * events report a failed mount or copy, or a `working_directory` that cannot be created,
         * and can report other causes. If the service does not support this field, the request
         * fails with a 400 error that names `budget`, even with `null`, and nothing is saved. A
         * retry does not help. To make the other changes, send the request again without this
         * field. The session's budget then stays as it was.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun budget(): Optional<BetaManagedAgentsBudgetLimit> = budget.getOptional("budget")

        /**
         * Changes to the metadata. Set a key to a string to add or replace it, or to null to delete
         * it. Omit this field to keep the metadata as it is. Do not set the whole field to null. It
         * does not clear the metadata: the service either ignores the null or fails the request
         * with a 400 error and saves nothing. To clear the metadata, set each key to null.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * Human-readable session title. Null leaves the title unchanged.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * Returns the raw JSON value of [agent].
         *
         * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent")
        @ExcludeMissing
        fun _agent(): JsonField<BetaManagedAgentsBedrockSessionAgentUpdate> = agent

        /**
         * Returns the raw JSON value of [budget].
         *
         * Unlike [budget], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("budget")
        @ExcludeMissing
        fun _budget(): JsonField<BetaManagedAgentsBudgetLimit> = budget

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var agent: JsonField<BetaManagedAgentsBedrockSessionAgentUpdate> =
                JsonMissing.of()
            private var budget: JsonField<BetaManagedAgentsBudgetLimit> = JsonMissing.of()
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var title: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                agent = body.agent
                budget = body.budget
                metadata = body.metadata
                title = body.title
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Agent configuration update. Only `tools` and `mcp_servers` are updatable mid-session.
             * The session must not be running. Null is treated as absent.
             */
            fun agent(agent: BetaManagedAgentsBedrockSessionAgentUpdate?) =
                agent(JsonField.ofNullable(agent))

            /** Alias for calling [Builder.agent] with `agent.orElse(null)`. */
            fun agent(agent: Optional<BetaManagedAgentsBedrockSessionAgentUpdate>) =
                agent(agent.getOrNull())

            /**
             * Sets [Builder.agent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agent] with a well-typed
             * [BetaManagedAgentsBedrockSessionAgentUpdate] value instead. This method is primarily
             * for setting the field to an undocumented or not yet supported value.
             */
            fun agent(agent: JsonField<BetaManagedAgentsBedrockSessionAgentUpdate>) = apply {
                this.agent = agent
            }

            /**
             * Enforced spend ceiling for the session. Set an object to replace the budget of a
             * session that was created with one, or `null` to remove it; omit this field to keep
             * the budget. A budget cannot be added to a session created without one, and a removed
             * budget cannot be re-added. You can change the budget until the session is terminated.
             * An object fails with a 400 error if its `max_list_cost` is at or below the session's
             * consumed list cost, or if the session has used a model that has no list price. `null`
             * skips those two checks, and changes nothing on a session that has no budget. A change
             * restarts the work that the budget stopped, with no new event from the client. In a
             * session that has an `s3_mount` or `s3_object` resource, restarting the work also
             * starts the sandbox if none is running. If the sandbox does not start, the update
             * still succeeds. In such a session, `session.error` events report a failed mount or
             * copy, or a `working_directory` that cannot be created, and can report other causes.
             * If the service does not support this field, the request fails with a 400 error that
             * names `budget`, even with `null`, and nothing is saved. A retry does not help. To
             * make the other changes, send the request again without this field. The session's
             * budget then stays as it was.
             */
            fun budget(budget: BetaManagedAgentsBudgetLimit?) = budget(JsonField.ofNullable(budget))

            /** Alias for calling [Builder.budget] with `budget.orElse(null)`. */
            fun budget(budget: Optional<BetaManagedAgentsBudgetLimit>) = budget(budget.getOrNull())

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
             * Changes to the metadata. Set a key to a string to add or replace it, or to null to
             * delete it. Omit this field to keep the metadata as it is. Do not set the whole field
             * to null. It does not clear the metadata: the service either ignores the null or fails
             * the request with a 400 error and saves nothing. To clear the metadata, set each key
             * to null.
             */
            fun metadata(metadata: Metadata?) = metadata(JsonField.ofNullable(metadata))

            /** Alias for calling [Builder.metadata] with `metadata.orElse(null)`. */
            fun metadata(metadata: Optional<Metadata>) = metadata(metadata.getOrNull())

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /** Human-readable session title. Null leaves the title unchanged. */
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
             */
            fun build(): Body =
                Body(agent, budget, metadata, title, additionalProperties.toMutableMap())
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

            agent().ifPresent { it.validate() }
            budget().ifPresent { it.validate() }
            metadata().ifPresent { it.validate() }
            title()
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
                (budget.asKnown().getOrNull()?.validity() ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (if (title.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                agent == other.agent &&
                budget == other.budget &&
                metadata == other.metadata &&
                title == other.title &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(agent, budget, metadata, title, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{agent=$agent, budget=$budget, metadata=$metadata, title=$title, additionalProperties=$additionalProperties}"
    }

    /**
     * Changes to the metadata. Set a key to a string to add or replace it, or to null to delete it.
     * Omit this field to keep the metadata as it is. Do not set the whole field to null. It does
     * not clear the metadata: the service either ignores the null or fails the request with a 400
     * error and saves nothing. To clear the metadata, set each key to null.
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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockSessionUpdateParams &&
            sessionId == other.sessionId &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(sessionId, betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "BedrockSessionUpdateParams{sessionId=$sessionId, betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

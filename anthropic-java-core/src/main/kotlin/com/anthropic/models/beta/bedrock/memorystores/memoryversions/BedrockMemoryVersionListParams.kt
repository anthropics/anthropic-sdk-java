package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryView
import com.anthropic.models.beta.memorystores.memoryversions.BetaManagedAgentsMemoryVersionOperation
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** List Memory Versions */
class BedrockMemoryVersionListParams
private constructor(
    private val memoryStoreId: String?,
    private val createdAtGte: OffsetDateTime?,
    private val createdAtLte: OffsetDateTime?,
    private val createdByMe: Boolean?,
    private val limit: Int?,
    private val memoryId: String?,
    private val operation: BetaManagedAgentsMemoryVersionOperation?,
    private val page: String?,
    private val sessionId: String?,
    private val sessionThreadId: String?,
    private val toolUseId: String?,
    private val view: BetaManagedAgentsMemoryView?,
    private val betas: List<AnthropicBeta>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** The ID of the memory store whose version history to list (`memstore_...`). */
    fun memoryStoreId(): Optional<String> = Optional.ofNullable(memoryStoreId)

    /** Return versions created at or after this time (inclusive). */
    fun createdAtGte(): Optional<OffsetDateTime> = Optional.ofNullable(createdAtGte)

    /** Return versions created at or before this time (inclusive). */
    fun createdAtLte(): Optional<OffsetDateTime> = Optional.ofNullable(createdAtLte)

    /** When true, returns only versions that the caller wrote through the API. Default: false. */
    fun createdByMe(): Optional<Boolean> = Optional.ofNullable(createdByMe)

    /**
     * The maximum number of versions to return per page, from 1 to 100. Defaults to 20. With
     * `view=full`, a page holds at most 20 versions.
     */
    fun limit(): Optional<Int> = Optional.ofNullable(limit)

    /**
     * Return only versions of the memory with this ID (`mem_...`). The filter follows renames and
     * still works after the memory is deleted.
     */
    fun memoryId(): Optional<String> = Optional.ofNullable(memoryId)

    /** Return only versions that record this kind of change. */
    fun operation(): Optional<BetaManagedAgentsMemoryVersionOperation> =
        Optional.ofNullable(operation)

    /** Opaque pagination cursor from a previous response. */
    fun page(): Optional<String> = Optional.ofNullable(page)

    /** Return only versions that an agent of the session with this ID wrote. */
    fun sessionId(): Optional<String> = Optional.ofNullable(sessionId)

    /** Return only versions that the agent of the thread with this ID wrote. */
    fun sessionThreadId(): Optional<String> = Optional.ofNullable(sessionThreadId)

    /**
     * Return only the version that the tool call with this `agent.tool_use` event ID appended, if
     * it appended one.
     */
    fun toolUseId(): Optional<String> = Optional.ofNullable(toolUseId)

    /**
     * Whether a `memory` or `memory_version` in the response includes its `content`. Defaults to
     * `full` on retrieve operations and to `basic` on list, create, and update operations.
     *
     * With `full`, list operations return at most 20 items per page.
     */
    fun view(): Optional<BetaManagedAgentsMemoryView> = Optional.ofNullable(view)

    /** This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): BedrockMemoryVersionListParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of
         * [BedrockMemoryVersionListParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BedrockMemoryVersionListParams]. */
    class Builder internal constructor() {

        private var memoryStoreId: String? = null
        private var createdAtGte: OffsetDateTime? = null
        private var createdAtLte: OffsetDateTime? = null
        private var createdByMe: Boolean? = null
        private var limit: Int? = null
        private var memoryId: String? = null
        private var operation: BetaManagedAgentsMemoryVersionOperation? = null
        private var page: String? = null
        private var sessionId: String? = null
        private var sessionThreadId: String? = null
        private var toolUseId: String? = null
        private var view: BetaManagedAgentsMemoryView? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(bedrockMemoryVersionListParams: BedrockMemoryVersionListParams) = apply {
            memoryStoreId = bedrockMemoryVersionListParams.memoryStoreId
            createdAtGte = bedrockMemoryVersionListParams.createdAtGte
            createdAtLte = bedrockMemoryVersionListParams.createdAtLte
            createdByMe = bedrockMemoryVersionListParams.createdByMe
            limit = bedrockMemoryVersionListParams.limit
            memoryId = bedrockMemoryVersionListParams.memoryId
            operation = bedrockMemoryVersionListParams.operation
            page = bedrockMemoryVersionListParams.page
            sessionId = bedrockMemoryVersionListParams.sessionId
            sessionThreadId = bedrockMemoryVersionListParams.sessionThreadId
            toolUseId = bedrockMemoryVersionListParams.toolUseId
            view = bedrockMemoryVersionListParams.view
            betas = bedrockMemoryVersionListParams.betas?.toMutableList()
            additionalHeaders = bedrockMemoryVersionListParams.additionalHeaders.toBuilder()
            additionalQueryParams = bedrockMemoryVersionListParams.additionalQueryParams.toBuilder()
        }

        /** The ID of the memory store whose version history to list (`memstore_...`). */
        fun memoryStoreId(memoryStoreId: String?) = apply { this.memoryStoreId = memoryStoreId }

        /** Alias for calling [Builder.memoryStoreId] with `memoryStoreId.orElse(null)`. */
        fun memoryStoreId(memoryStoreId: Optional<String>) =
            memoryStoreId(memoryStoreId.getOrNull())

        /** Return versions created at or after this time (inclusive). */
        fun createdAtGte(createdAtGte: OffsetDateTime?) = apply { this.createdAtGte = createdAtGte }

        /** Alias for calling [Builder.createdAtGte] with `createdAtGte.orElse(null)`. */
        fun createdAtGte(createdAtGte: Optional<OffsetDateTime>) =
            createdAtGte(createdAtGte.getOrNull())

        /** Return versions created at or before this time (inclusive). */
        fun createdAtLte(createdAtLte: OffsetDateTime?) = apply { this.createdAtLte = createdAtLte }

        /** Alias for calling [Builder.createdAtLte] with `createdAtLte.orElse(null)`. */
        fun createdAtLte(createdAtLte: Optional<OffsetDateTime>) =
            createdAtLte(createdAtLte.getOrNull())

        /**
         * When true, returns only versions that the caller wrote through the API. Default: false.
         */
        fun createdByMe(createdByMe: Boolean?) = apply { this.createdByMe = createdByMe }

        /**
         * Alias for [Builder.createdByMe].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun createdByMe(createdByMe: Boolean) = createdByMe(createdByMe as Boolean?)

        /** Alias for calling [Builder.createdByMe] with `createdByMe.orElse(null)`. */
        fun createdByMe(createdByMe: Optional<Boolean>) = createdByMe(createdByMe.getOrNull())

        /**
         * The maximum number of versions to return per page, from 1 to 100. Defaults to 20. With
         * `view=full`, a page holds at most 20 versions.
         */
        fun limit(limit: Int?) = apply { this.limit = limit }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun limit(limit: Int) = limit(limit as Int?)

        /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
        fun limit(limit: Optional<Int>) = limit(limit.getOrNull())

        /**
         * Return only versions of the memory with this ID (`mem_...`). The filter follows renames
         * and still works after the memory is deleted.
         */
        fun memoryId(memoryId: String?) = apply { this.memoryId = memoryId }

        /** Alias for calling [Builder.memoryId] with `memoryId.orElse(null)`. */
        fun memoryId(memoryId: Optional<String>) = memoryId(memoryId.getOrNull())

        /** Return only versions that record this kind of change. */
        fun operation(operation: BetaManagedAgentsMemoryVersionOperation?) = apply {
            this.operation = operation
        }

        /** Alias for calling [Builder.operation] with `operation.orElse(null)`. */
        fun operation(operation: Optional<BetaManagedAgentsMemoryVersionOperation>) =
            operation(operation.getOrNull())

        /** Opaque pagination cursor from a previous response. */
        fun page(page: String?) = apply { this.page = page }

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<String>) = page(page.getOrNull())

        /** Return only versions that an agent of the session with this ID wrote. */
        fun sessionId(sessionId: String?) = apply { this.sessionId = sessionId }

        /** Alias for calling [Builder.sessionId] with `sessionId.orElse(null)`. */
        fun sessionId(sessionId: Optional<String>) = sessionId(sessionId.getOrNull())

        /** Return only versions that the agent of the thread with this ID wrote. */
        fun sessionThreadId(sessionThreadId: String?) = apply {
            this.sessionThreadId = sessionThreadId
        }

        /** Alias for calling [Builder.sessionThreadId] with `sessionThreadId.orElse(null)`. */
        fun sessionThreadId(sessionThreadId: Optional<String>) =
            sessionThreadId(sessionThreadId.getOrNull())

        /**
         * Return only the version that the tool call with this `agent.tool_use` event ID appended,
         * if it appended one.
         */
        fun toolUseId(toolUseId: String?) = apply { this.toolUseId = toolUseId }

        /** Alias for calling [Builder.toolUseId] with `toolUseId.orElse(null)`. */
        fun toolUseId(toolUseId: Optional<String>) = toolUseId(toolUseId.getOrNull())

        /**
         * Whether a `memory` or `memory_version` in the response includes its `content`. Defaults
         * to `full` on retrieve operations and to `basic` on list, create, and update operations.
         *
         * With `full`, list operations return at most 20 items per page.
         */
        fun view(view: BetaManagedAgentsMemoryView?) = apply { this.view = view }

        /** Alias for calling [Builder.view] with `view.orElse(null)`. */
        fun view(view: Optional<BetaManagedAgentsMemoryView>) = view(view.getOrNull())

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
         * Returns an immutable instance of [BedrockMemoryVersionListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BedrockMemoryVersionListParams =
            BedrockMemoryVersionListParams(
                memoryStoreId,
                createdAtGte,
                createdAtLte,
                createdByMe,
                limit,
                memoryId,
                operation,
                page,
                sessionId,
                sessionThreadId,
                toolUseId,
                view,
                betas?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> memoryStoreId ?: ""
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

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                createdAtGte?.let {
                    put("created_at[gte]", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                createdAtLte?.let {
                    put("created_at[lte]", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                createdByMe?.let { put("created_by_me", it.toString()) }
                limit?.let { put("limit", it.toString()) }
                memoryId?.let { put("memory_id", it) }
                operation?.let { put("operation", it.toString()) }
                page?.let { put("page", it) }
                sessionId?.let { put("session_id", it) }
                sessionThreadId?.let { put("session_thread_id", it) }
                toolUseId?.let { put("tool_use_id", it) }
                view?.let { put("view", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.memory_stores.memory_versions.list",
            route = "/v1/memory_stores/{memory_store_id}/memory_versions",
            attributes = mapOf("gen_ai.memory.store.id" to _pathParam(0)),
            queryParams =
                listOf(
                    "created_at[gte]",
                    "created_at[lte]",
                    "created_by_me",
                    "limit",
                    "memory_id",
                    "operation",
                    "page",
                    "session_id",
                    "session_thread_id",
                    "tool_use_id",
                    "view",
                ),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockMemoryVersionListParams &&
            memoryStoreId == other.memoryStoreId &&
            createdAtGte == other.createdAtGte &&
            createdAtLte == other.createdAtLte &&
            createdByMe == other.createdByMe &&
            limit == other.limit &&
            memoryId == other.memoryId &&
            operation == other.operation &&
            page == other.page &&
            sessionId == other.sessionId &&
            sessionThreadId == other.sessionThreadId &&
            toolUseId == other.toolUseId &&
            view == other.view &&
            betas == other.betas &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            memoryStoreId,
            createdAtGte,
            createdAtLte,
            createdByMe,
            limit,
            memoryId,
            operation,
            page,
            sessionId,
            sessionThreadId,
            toolUseId,
            view,
            betas,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "BedrockMemoryVersionListParams{memoryStoreId=$memoryStoreId, createdAtGte=$createdAtGte, createdAtLte=$createdAtLte, createdByMe=$createdByMe, limit=$limit, memoryId=$memoryId, operation=$operation, page=$page, sessionId=$sessionId, sessionThreadId=$sessionThreadId, toolUseId=$toolUseId, view=$view, betas=$betas, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

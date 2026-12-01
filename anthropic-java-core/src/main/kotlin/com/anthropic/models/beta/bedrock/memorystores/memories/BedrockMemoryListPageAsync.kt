package com.anthropic.models.beta.bedrock.memorystores.memories

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryListItem
import com.anthropic.services.async.beta.bedrock.memorystores.BedrockMemoryServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see BedrockMemoryServiceAsync.list */
class BedrockMemoryListPageAsync
private constructor(
    private val service: BedrockMemoryServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: BedrockMemoryListParams,
    private val response: BedrockMemoryListPageResponse,
) : PageAsync<BetaManagedAgentsMemoryListItem> {

    /**
     * Delegates to [BedrockMemoryListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsMemoryListItem> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockMemoryListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsMemoryListItem> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockMemoryListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<BedrockMemoryListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaManagedAgentsMemoryListItem> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): BedrockMemoryListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockMemoryListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockMemoryListPageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BedrockMemoryListPageAsync]. */
    class Builder internal constructor() {

        private var service: BedrockMemoryServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: BedrockMemoryListParams? = null
        private var response: BedrockMemoryListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockMemoryListPageAsync: BedrockMemoryListPageAsync) = apply {
            service = bedrockMemoryListPageAsync.service
            streamHandlerExecutor = bedrockMemoryListPageAsync.streamHandlerExecutor
            params = bedrockMemoryListPageAsync.params
            response = bedrockMemoryListPageAsync.response
        }

        fun service(service: BedrockMemoryServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockMemoryListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockMemoryListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockMemoryListPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BedrockMemoryListPageAsync =
            BedrockMemoryListPageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockMemoryListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "BedrockMemoryListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

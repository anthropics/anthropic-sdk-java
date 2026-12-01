package com.anthropic.models.beta.bedrock.memorystores

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.bedrock.BedrockMemoryStoreServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see BedrockMemoryStoreServiceAsync.list */
class BedrockMemoryStoreListPageAsync
private constructor(
    private val service: BedrockMemoryStoreServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: BedrockMemoryStoreListParams,
    private val response: BedrockMemoryStoreListPageResponse,
) : PageAsync<BetaManagedAgentsBedrockMemoryStoreListItem> {

    /**
     * Delegates to [BedrockMemoryStoreListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryStoreListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockMemoryStoreListItem> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockMemoryStoreListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryStoreListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsBedrockMemoryStoreListItem> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockMemoryStoreListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<BedrockMemoryStoreListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaManagedAgentsBedrockMemoryStoreListItem> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): BedrockMemoryStoreListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockMemoryStoreListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [BedrockMemoryStoreListPageAsync].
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

    /** A builder for [BedrockMemoryStoreListPageAsync]. */
    class Builder internal constructor() {

        private var service: BedrockMemoryStoreServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: BedrockMemoryStoreListParams? = null
        private var response: BedrockMemoryStoreListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockMemoryStoreListPageAsync: BedrockMemoryStoreListPageAsync) =
            apply {
                service = bedrockMemoryStoreListPageAsync.service
                streamHandlerExecutor = bedrockMemoryStoreListPageAsync.streamHandlerExecutor
                params = bedrockMemoryStoreListPageAsync.params
                response = bedrockMemoryStoreListPageAsync.response
            }

        fun service(service: BedrockMemoryStoreServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockMemoryStoreListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockMemoryStoreListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [BedrockMemoryStoreListPageAsync].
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
        fun build(): BedrockMemoryStoreListPageAsync =
            BedrockMemoryStoreListPageAsync(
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

        return other is BedrockMemoryStoreListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "BedrockMemoryStoreListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.bedrock.BedrockSessionServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see BedrockSessionServiceAsync.list */
class BedrockSessionListPageAsync
private constructor(
    private val service: BedrockSessionServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: BedrockSessionListParams,
    private val response: BedrockSessionListPageResponse,
) : PageAsync<BetaManagedAgentsBedrockSessionListItem> {

    /**
     * Delegates to [BedrockSessionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockSessionListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockSessionListItem> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockSessionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockSessionListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    /**
     * Delegates to [BedrockSessionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockSessionListPageResponse.prevPage
     */
    fun prevPage(): Optional<String> = response._prevPage().getOptional("prev_page")

    override fun items(): List<BetaManagedAgentsBedrockSessionListItem> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockSessionListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<BedrockSessionListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaManagedAgentsBedrockSessionListItem> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): BedrockSessionListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockSessionListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockSessionListPageAsync].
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

    /** A builder for [BedrockSessionListPageAsync]. */
    class Builder internal constructor() {

        private var service: BedrockSessionServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: BedrockSessionListParams? = null
        private var response: BedrockSessionListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockSessionListPageAsync: BedrockSessionListPageAsync) = apply {
            service = bedrockSessionListPageAsync.service
            streamHandlerExecutor = bedrockSessionListPageAsync.streamHandlerExecutor
            params = bedrockSessionListPageAsync.params
            response = bedrockSessionListPageAsync.response
        }

        fun service(service: BedrockSessionServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockSessionListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockSessionListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockSessionListPageAsync].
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
        fun build(): BedrockSessionListPageAsync =
            BedrockSessionListPageAsync(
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

        return other is BedrockSessionListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "BedrockSessionListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

package com.anthropic.models.beta.organization.connectorrequests.requesters

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.organization.connectorrequests.RequesterServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see RequesterServiceAsync.list */
class RequesterListPageAsync
private constructor(
    private val service: RequesterServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: RequesterListParams,
    private val response: RequesterListPageResponse,
) : PageAsync<BetaConnectorRequestRequester> {

    /**
     * Delegates to [RequesterListPageResponse], but gracefully handles missing data.
     *
     * @see RequesterListPageResponse.data
     */
    fun data(): List<BetaConnectorRequestRequester> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [RequesterListPageResponse], but gracefully handles missing data.
     *
     * @see RequesterListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaConnectorRequestRequester> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): RequesterListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<RequesterListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaConnectorRequestRequester> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): RequesterListParams = params

    /** The response that this page was parsed from. */
    fun response(): RequesterListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [RequesterListPageAsync].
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

    /** A builder for [RequesterListPageAsync]. */
    class Builder internal constructor() {

        private var service: RequesterServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: RequesterListParams? = null
        private var response: RequesterListPageResponse? = null

        @JvmSynthetic
        internal fun from(requesterListPageAsync: RequesterListPageAsync) = apply {
            service = requesterListPageAsync.service
            streamHandlerExecutor = requesterListPageAsync.streamHandlerExecutor
            params = requesterListPageAsync.params
            response = requesterListPageAsync.response
        }

        fun service(service: RequesterServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: RequesterListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: RequesterListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [RequesterListPageAsync].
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
        fun build(): RequesterListPageAsync =
            RequesterListPageAsync(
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

        return other is RequesterListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "RequesterListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.organization.ConnectorRequestServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see ConnectorRequestServiceAsync.list */
class ConnectorRequestListPageAsync
private constructor(
    private val service: ConnectorRequestServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: ConnectorRequestListParams,
    private val response: ConnectorRequestListPageResponse,
) : PageAsync<BetaConnectorRequest> {

    /**
     * Delegates to [ConnectorRequestListPageResponse], but gracefully handles missing data.
     *
     * @see ConnectorRequestListPageResponse.data
     */
    fun data(): List<BetaConnectorRequest> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [ConnectorRequestListPageResponse], but gracefully handles missing data.
     *
     * @see ConnectorRequestListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaConnectorRequest> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): ConnectorRequestListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<ConnectorRequestListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaConnectorRequest> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): ConnectorRequestListParams = params

    /** The response that this page was parsed from. */
    fun response(): ConnectorRequestListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [ConnectorRequestListPageAsync].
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

    /** A builder for [ConnectorRequestListPageAsync]. */
    class Builder internal constructor() {

        private var service: ConnectorRequestServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: ConnectorRequestListParams? = null
        private var response: ConnectorRequestListPageResponse? = null

        @JvmSynthetic
        internal fun from(connectorRequestListPageAsync: ConnectorRequestListPageAsync) = apply {
            service = connectorRequestListPageAsync.service
            streamHandlerExecutor = connectorRequestListPageAsync.streamHandlerExecutor
            params = connectorRequestListPageAsync.params
            response = connectorRequestListPageAsync.response
        }

        fun service(service: ConnectorRequestServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: ConnectorRequestListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ConnectorRequestListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [ConnectorRequestListPageAsync].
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
        fun build(): ConnectorRequestListPageAsync =
            ConnectorRequestListPageAsync(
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

        return other is ConnectorRequestListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "ConnectorRequestListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

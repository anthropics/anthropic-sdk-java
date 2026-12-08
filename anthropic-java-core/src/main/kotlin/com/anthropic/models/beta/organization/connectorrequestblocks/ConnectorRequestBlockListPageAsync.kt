package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.organization.ConnectorRequestBlockServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see ConnectorRequestBlockServiceAsync.list */
class ConnectorRequestBlockListPageAsync
private constructor(
    private val service: ConnectorRequestBlockServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: ConnectorRequestBlockListParams,
    private val response: ConnectorRequestBlockListPageResponse,
) : PageAsync<BetaConnectorRequestBlock> {

    /**
     * Delegates to [ConnectorRequestBlockListPageResponse], but gracefully handles missing data.
     *
     * @see ConnectorRequestBlockListPageResponse.data
     */
    fun data(): List<BetaConnectorRequestBlock> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [ConnectorRequestBlockListPageResponse], but gracefully handles missing data.
     *
     * @see ConnectorRequestBlockListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaConnectorRequestBlock> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): ConnectorRequestBlockListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<ConnectorRequestBlockListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaConnectorRequestBlock> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): ConnectorRequestBlockListParams = params

    /** The response that this page was parsed from. */
    fun response(): ConnectorRequestBlockListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [ConnectorRequestBlockListPageAsync].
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

    /** A builder for [ConnectorRequestBlockListPageAsync]. */
    class Builder internal constructor() {

        private var service: ConnectorRequestBlockServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: ConnectorRequestBlockListParams? = null
        private var response: ConnectorRequestBlockListPageResponse? = null

        @JvmSynthetic
        internal fun from(connectorRequestBlockListPageAsync: ConnectorRequestBlockListPageAsync) =
            apply {
                service = connectorRequestBlockListPageAsync.service
                streamHandlerExecutor = connectorRequestBlockListPageAsync.streamHandlerExecutor
                params = connectorRequestBlockListPageAsync.params
                response = connectorRequestBlockListPageAsync.response
            }

        fun service(service: ConnectorRequestBlockServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: ConnectorRequestBlockListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ConnectorRequestBlockListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [ConnectorRequestBlockListPageAsync].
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
        fun build(): ConnectorRequestBlockListPageAsync =
            ConnectorRequestBlockListPageAsync(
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

        return other is ConnectorRequestBlockListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "ConnectorRequestBlockListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

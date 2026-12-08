package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.organization.ConnectorRequestService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see ConnectorRequestService.list */
class ConnectorRequestListPage
private constructor(
    private val service: ConnectorRequestService,
    private val params: ConnectorRequestListParams,
    private val response: ConnectorRequestListPageResponse,
) : Page<BetaConnectorRequest> {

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

    override fun nextPage(): ConnectorRequestListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaConnectorRequest> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ConnectorRequestListParams = params

    /** The response that this page was parsed from. */
    fun response(): ConnectorRequestListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ConnectorRequestListPage].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ConnectorRequestListPage]. */
    class Builder internal constructor() {

        private var service: ConnectorRequestService? = null
        private var params: ConnectorRequestListParams? = null
        private var response: ConnectorRequestListPageResponse? = null

        @JvmSynthetic
        internal fun from(connectorRequestListPage: ConnectorRequestListPage) = apply {
            service = connectorRequestListPage.service
            params = connectorRequestListPage.params
            response = connectorRequestListPage.response
        }

        fun service(service: ConnectorRequestService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ConnectorRequestListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ConnectorRequestListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [ConnectorRequestListPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ConnectorRequestListPage =
            ConnectorRequestListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ConnectorRequestListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "ConnectorRequestListPage{service=$service, params=$params, response=$response}"
}

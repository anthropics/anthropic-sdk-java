package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.organization.ConnectorRequestBlockService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see ConnectorRequestBlockService.list */
class ConnectorRequestBlockListPage
private constructor(
    private val service: ConnectorRequestBlockService,
    private val params: ConnectorRequestBlockListParams,
    private val response: ConnectorRequestBlockListPageResponse,
) : Page<BetaConnectorRequestBlock> {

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

    override fun nextPage(): ConnectorRequestBlockListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaConnectorRequestBlock> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ConnectorRequestBlockListParams = params

    /** The response that this page was parsed from. */
    fun response(): ConnectorRequestBlockListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [ConnectorRequestBlockListPage].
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

    /** A builder for [ConnectorRequestBlockListPage]. */
    class Builder internal constructor() {

        private var service: ConnectorRequestBlockService? = null
        private var params: ConnectorRequestBlockListParams? = null
        private var response: ConnectorRequestBlockListPageResponse? = null

        @JvmSynthetic
        internal fun from(connectorRequestBlockListPage: ConnectorRequestBlockListPage) = apply {
            service = connectorRequestBlockListPage.service
            params = connectorRequestBlockListPage.params
            response = connectorRequestBlockListPage.response
        }

        fun service(service: ConnectorRequestBlockService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ConnectorRequestBlockListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ConnectorRequestBlockListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [ConnectorRequestBlockListPage].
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
        fun build(): ConnectorRequestBlockListPage =
            ConnectorRequestBlockListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ConnectorRequestBlockListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "ConnectorRequestBlockListPage{service=$service, params=$params, response=$response}"
}

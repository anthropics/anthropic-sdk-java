package com.anthropic.models.beta.organization.connectorrequests.requesters

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.organization.connectorrequests.RequesterService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see RequesterService.list */
class RequesterListPage
private constructor(
    private val service: RequesterService,
    private val params: RequesterListParams,
    private val response: RequesterListPageResponse,
) : Page<BetaConnectorRequestRequester> {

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

    override fun nextPage(): RequesterListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaConnectorRequestRequester> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): RequesterListParams = params

    /** The response that this page was parsed from. */
    fun response(): RequesterListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [RequesterListPage].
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

    /** A builder for [RequesterListPage]. */
    class Builder internal constructor() {

        private var service: RequesterService? = null
        private var params: RequesterListParams? = null
        private var response: RequesterListPageResponse? = null

        @JvmSynthetic
        internal fun from(requesterListPage: RequesterListPage) = apply {
            service = requesterListPage.service
            params = requesterListPage.params
            response = requesterListPage.response
        }

        fun service(service: RequesterService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: RequesterListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: RequesterListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [RequesterListPage].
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
        fun build(): RequesterListPage =
            RequesterListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RequesterListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "RequesterListPage{service=$service, params=$params, response=$response}"
}

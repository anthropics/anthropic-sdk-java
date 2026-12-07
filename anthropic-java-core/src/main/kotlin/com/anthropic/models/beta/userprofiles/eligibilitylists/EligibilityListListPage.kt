package com.anthropic.models.beta.userprofiles.eligibilitylists

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.userprofiles.EligibilityListService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see EligibilityListService.list */
class EligibilityListListPage
private constructor(
    private val service: EligibilityListService,
    private val params: EligibilityListListParams,
    private val response: EligibilityListListPageResponse,
) : Page<BetaEligibilityList> {

    /**
     * Delegates to [EligibilityListListPageResponse], but gracefully handles missing data.
     *
     * @see EligibilityListListPageResponse.data
     */
    fun data(): List<BetaEligibilityList> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [EligibilityListListPageResponse], but gracefully handles missing data.
     *
     * @see EligibilityListListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaEligibilityList> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): EligibilityListListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): EligibilityListListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaEligibilityList> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): EligibilityListListParams = params

    /** The response that this page was parsed from. */
    fun response(): EligibilityListListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [EligibilityListListPage].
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

    /** A builder for [EligibilityListListPage]. */
    class Builder internal constructor() {

        private var service: EligibilityListService? = null
        private var params: EligibilityListListParams? = null
        private var response: EligibilityListListPageResponse? = null

        @JvmSynthetic
        internal fun from(eligibilityListListPage: EligibilityListListPage) = apply {
            service = eligibilityListListPage.service
            params = eligibilityListListPage.params
            response = eligibilityListListPage.response
        }

        fun service(service: EligibilityListService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: EligibilityListListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: EligibilityListListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [EligibilityListListPage].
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
        fun build(): EligibilityListListPage =
            EligibilityListListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EligibilityListListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "EligibilityListListPage{service=$service, params=$params, response=$response}"
}

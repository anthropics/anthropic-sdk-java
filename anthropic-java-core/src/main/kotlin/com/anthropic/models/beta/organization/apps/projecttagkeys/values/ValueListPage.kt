package com.anthropic.models.beta.organization.apps.projecttagkeys.values

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.organization.apps.projecttagkeys.ValueService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see ValueService.list */
class ValueListPage
private constructor(
    private val service: ValueService,
    private val params: ValueListParams,
    private val response: ValueListPageResponse,
) : Page<BetaProjectTagValue> {

    /**
     * Delegates to [ValueListPageResponse], but gracefully handles missing data.
     *
     * @see ValueListPageResponse.data
     */
    fun data(): List<BetaProjectTagValue> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [ValueListPageResponse], but gracefully handles missing data.
     *
     * @see ValueListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaProjectTagValue> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): ValueListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): ValueListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaProjectTagValue> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ValueListParams = params

    /** The response that this page was parsed from. */
    fun response(): ValueListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ValueListPage].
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

    /** A builder for [ValueListPage]. */
    class Builder internal constructor() {

        private var service: ValueService? = null
        private var params: ValueListParams? = null
        private var response: ValueListPageResponse? = null

        @JvmSynthetic
        internal fun from(valueListPage: ValueListPage) = apply {
            service = valueListPage.service
            params = valueListPage.params
            response = valueListPage.response
        }

        fun service(service: ValueService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ValueListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ValueListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ValueListPage].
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
        fun build(): ValueListPage =
            ValueListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ValueListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() = "ValueListPage{service=$service, params=$params, response=$response}"
}

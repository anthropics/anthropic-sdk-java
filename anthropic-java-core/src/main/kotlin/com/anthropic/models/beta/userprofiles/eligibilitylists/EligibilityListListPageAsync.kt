package com.anthropic.models.beta.userprofiles.eligibilitylists

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.userprofiles.EligibilityListServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see EligibilityListServiceAsync.list */
class EligibilityListListPageAsync
private constructor(
    private val service: EligibilityListServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: EligibilityListListParams,
    private val response: EligibilityListListPageResponse,
) : PageAsync<BetaEligibilityList> {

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

    override fun nextPage(): CompletableFuture<EligibilityListListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaEligibilityList> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): EligibilityListListParams = params

    /** The response that this page was parsed from. */
    fun response(): EligibilityListListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [EligibilityListListPageAsync].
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

    /** A builder for [EligibilityListListPageAsync]. */
    class Builder internal constructor() {

        private var service: EligibilityListServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: EligibilityListListParams? = null
        private var response: EligibilityListListPageResponse? = null

        @JvmSynthetic
        internal fun from(eligibilityListListPageAsync: EligibilityListListPageAsync) = apply {
            service = eligibilityListListPageAsync.service
            streamHandlerExecutor = eligibilityListListPageAsync.streamHandlerExecutor
            params = eligibilityListListPageAsync.params
            response = eligibilityListListPageAsync.response
        }

        fun service(service: EligibilityListServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: EligibilityListListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: EligibilityListListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [EligibilityListListPageAsync].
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
        fun build(): EligibilityListListPageAsync =
            EligibilityListListPageAsync(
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

        return other is EligibilityListListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "EligibilityListListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

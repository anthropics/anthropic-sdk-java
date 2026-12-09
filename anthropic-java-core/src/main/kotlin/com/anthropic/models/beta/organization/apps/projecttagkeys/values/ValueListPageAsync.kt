package com.anthropic.models.beta.organization.apps.projecttagkeys.values

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.organization.apps.projecttagkeys.ValueServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see ValueServiceAsync.list */
class ValueListPageAsync
private constructor(
    private val service: ValueServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: ValueListParams,
    private val response: ValueListPageResponse,
) : PageAsync<BetaProjectTagValue> {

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

    override fun nextPage(): CompletableFuture<ValueListPageAsync> = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaProjectTagValue> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): ValueListParams = params

    /** The response that this page was parsed from. */
    fun response(): ValueListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ValueListPageAsync].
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

    /** A builder for [ValueListPageAsync]. */
    class Builder internal constructor() {

        private var service: ValueServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: ValueListParams? = null
        private var response: ValueListPageResponse? = null

        @JvmSynthetic
        internal fun from(valueListPageAsync: ValueListPageAsync) = apply {
            service = valueListPageAsync.service
            streamHandlerExecutor = valueListPageAsync.streamHandlerExecutor
            params = valueListPageAsync.params
            response = valueListPageAsync.response
        }

        fun service(service: ValueServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: ValueListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ValueListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ValueListPageAsync].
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
        fun build(): ValueListPageAsync =
            ValueListPageAsync(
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

        return other is ValueListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "ValueListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

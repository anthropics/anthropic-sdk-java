package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.organization.claudetag.bundles.DomainServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see DomainServiceAsync.list */
class DomainListPageAsync
private constructor(
    private val service: DomainServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: DomainListParams,
    private val response: DomainListPageResponse,
) : PageAsync<BetaClaudeTagBundleDomain> {

    /**
     * Delegates to [DomainListPageResponse], but gracefully handles missing data.
     *
     * @see DomainListPageResponse.data
     */
    fun data(): List<BetaClaudeTagBundleDomain> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [DomainListPageResponse], but gracefully handles missing data.
     *
     * @see DomainListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaClaudeTagBundleDomain> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): DomainListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<DomainListPageAsync> = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaClaudeTagBundleDomain> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): DomainListParams = params

    /** The response that this page was parsed from. */
    fun response(): DomainListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [DomainListPageAsync].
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

    /** A builder for [DomainListPageAsync]. */
    class Builder internal constructor() {

        private var service: DomainServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: DomainListParams? = null
        private var response: DomainListPageResponse? = null

        @JvmSynthetic
        internal fun from(domainListPageAsync: DomainListPageAsync) = apply {
            service = domainListPageAsync.service
            streamHandlerExecutor = domainListPageAsync.streamHandlerExecutor
            params = domainListPageAsync.params
            response = domainListPageAsync.response
        }

        fun service(service: DomainServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: DomainListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: DomainListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [DomainListPageAsync].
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
        fun build(): DomainListPageAsync =
            DomainListPageAsync(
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

        return other is DomainListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "DomainListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.organization.apps.ProjectTagKeyServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see ProjectTagKeyServiceAsync.list */
class ProjectTagKeyListPageAsync
private constructor(
    private val service: ProjectTagKeyServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: ProjectTagKeyListParams,
    private val response: ProjectTagKeyListPageResponse,
) : PageAsync<BetaProjectTagKey> {

    /**
     * Delegates to [ProjectTagKeyListPageResponse], but gracefully handles missing data.
     *
     * @see ProjectTagKeyListPageResponse.data
     */
    fun data(): List<BetaProjectTagKey> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [ProjectTagKeyListPageResponse], but gracefully handles missing data.
     *
     * @see ProjectTagKeyListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaProjectTagKey> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): ProjectTagKeyListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<ProjectTagKeyListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaProjectTagKey> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): ProjectTagKeyListParams = params

    /** The response that this page was parsed from. */
    fun response(): ProjectTagKeyListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ProjectTagKeyListPageAsync].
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

    /** A builder for [ProjectTagKeyListPageAsync]. */
    class Builder internal constructor() {

        private var service: ProjectTagKeyServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: ProjectTagKeyListParams? = null
        private var response: ProjectTagKeyListPageResponse? = null

        @JvmSynthetic
        internal fun from(projectTagKeyListPageAsync: ProjectTagKeyListPageAsync) = apply {
            service = projectTagKeyListPageAsync.service
            streamHandlerExecutor = projectTagKeyListPageAsync.streamHandlerExecutor
            params = projectTagKeyListPageAsync.params
            response = projectTagKeyListPageAsync.response
        }

        fun service(service: ProjectTagKeyServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: ProjectTagKeyListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ProjectTagKeyListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ProjectTagKeyListPageAsync].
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
        fun build(): ProjectTagKeyListPageAsync =
            ProjectTagKeyListPageAsync(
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

        return other is ProjectTagKeyListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "ProjectTagKeyListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

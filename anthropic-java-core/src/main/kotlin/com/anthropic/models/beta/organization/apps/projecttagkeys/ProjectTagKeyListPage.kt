package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.organization.apps.ProjectTagKeyService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see ProjectTagKeyService.list */
class ProjectTagKeyListPage
private constructor(
    private val service: ProjectTagKeyService,
    private val params: ProjectTagKeyListParams,
    private val response: ProjectTagKeyListPageResponse,
) : Page<BetaProjectTagKey> {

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

    override fun nextPage(): ProjectTagKeyListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaProjectTagKey> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ProjectTagKeyListParams = params

    /** The response that this page was parsed from. */
    fun response(): ProjectTagKeyListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ProjectTagKeyListPage].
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

    /** A builder for [ProjectTagKeyListPage]. */
    class Builder internal constructor() {

        private var service: ProjectTagKeyService? = null
        private var params: ProjectTagKeyListParams? = null
        private var response: ProjectTagKeyListPageResponse? = null

        @JvmSynthetic
        internal fun from(projectTagKeyListPage: ProjectTagKeyListPage) = apply {
            service = projectTagKeyListPage.service
            params = projectTagKeyListPage.params
            response = projectTagKeyListPage.response
        }

        fun service(service: ProjectTagKeyService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ProjectTagKeyListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ProjectTagKeyListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ProjectTagKeyListPage].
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
        fun build(): ProjectTagKeyListPage =
            ProjectTagKeyListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ProjectTagKeyListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "ProjectTagKeyListPage{service=$service, params=$params, response=$response}"
}

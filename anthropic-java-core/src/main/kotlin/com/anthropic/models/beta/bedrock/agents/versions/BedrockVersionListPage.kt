package com.anthropic.models.beta.bedrock.agents.versions

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentListItem
import com.anthropic.services.blocking.beta.bedrock.agents.BedrockVersionService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see BedrockVersionService.list */
class BedrockVersionListPage
private constructor(
    private val service: BedrockVersionService,
    private val params: BedrockVersionListParams,
    private val response: BedrockVersionListPageResponse,
) : Page<BetaManagedAgentsBedrockAgentListItem> {

    /**
     * Delegates to [BedrockVersionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockVersionListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockAgentListItem> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockVersionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockVersionListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsBedrockAgentListItem> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockVersionListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): BedrockVersionListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaManagedAgentsBedrockAgentListItem> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): BedrockVersionListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockVersionListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockVersionListPage].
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

    /** A builder for [BedrockVersionListPage]. */
    class Builder internal constructor() {

        private var service: BedrockVersionService? = null
        private var params: BedrockVersionListParams? = null
        private var response: BedrockVersionListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockVersionListPage: BedrockVersionListPage) = apply {
            service = bedrockVersionListPage.service
            params = bedrockVersionListPage.params
            response = bedrockVersionListPage.response
        }

        fun service(service: BedrockVersionService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockVersionListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockVersionListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockVersionListPage].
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
        fun build(): BedrockVersionListPage =
            BedrockVersionListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockVersionListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "BedrockVersionListPage{service=$service, params=$params, response=$response}"
}

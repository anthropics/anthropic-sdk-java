package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.bedrock.BedrockAgentService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see BedrockAgentService.list */
class BedrockAgentListPage
private constructor(
    private val service: BedrockAgentService,
    private val params: BedrockAgentListParams,
    private val response: BedrockAgentListPageResponse,
) : Page<BetaManagedAgentsBedrockAgentListItem> {

    /**
     * Delegates to [BedrockAgentListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockAgentListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockAgentListItem> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockAgentListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockAgentListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsBedrockAgentListItem> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockAgentListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): BedrockAgentListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaManagedAgentsBedrockAgentListItem> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): BedrockAgentListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockAgentListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockAgentListPage].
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

    /** A builder for [BedrockAgentListPage]. */
    class Builder internal constructor() {

        private var service: BedrockAgentService? = null
        private var params: BedrockAgentListParams? = null
        private var response: BedrockAgentListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockAgentListPage: BedrockAgentListPage) = apply {
            service = bedrockAgentListPage.service
            params = bedrockAgentListPage.params
            response = bedrockAgentListPage.response
        }

        fun service(service: BedrockAgentService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockAgentListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockAgentListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockAgentListPage].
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
        fun build(): BedrockAgentListPage =
            BedrockAgentListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockAgentListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "BedrockAgentListPage{service=$service, params=$params, response=$response}"
}

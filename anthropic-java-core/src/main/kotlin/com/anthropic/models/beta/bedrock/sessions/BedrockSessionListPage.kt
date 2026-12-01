package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.bedrock.BedrockSessionService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see BedrockSessionService.list */
class BedrockSessionListPage
private constructor(
    private val service: BedrockSessionService,
    private val params: BedrockSessionListParams,
    private val response: BedrockSessionListPageResponse,
) : Page<BetaManagedAgentsBedrockSessionListItem> {

    /**
     * Delegates to [BedrockSessionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockSessionListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockSessionListItem> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockSessionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockSessionListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    /**
     * Delegates to [BedrockSessionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockSessionListPageResponse.prevPage
     */
    fun prevPage(): Optional<String> = response._prevPage().getOptional("prev_page")

    override fun items(): List<BetaManagedAgentsBedrockSessionListItem> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockSessionListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): BedrockSessionListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaManagedAgentsBedrockSessionListItem> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): BedrockSessionListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockSessionListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockSessionListPage].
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

    /** A builder for [BedrockSessionListPage]. */
    class Builder internal constructor() {

        private var service: BedrockSessionService? = null
        private var params: BedrockSessionListParams? = null
        private var response: BedrockSessionListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockSessionListPage: BedrockSessionListPage) = apply {
            service = bedrockSessionListPage.service
            params = bedrockSessionListPage.params
            response = bedrockSessionListPage.response
        }

        fun service(service: BedrockSessionService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockSessionListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockSessionListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockSessionListPage].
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
        fun build(): BedrockSessionListPage =
            BedrockSessionListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockSessionListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "BedrockSessionListPage{service=$service, params=$params, response=$response}"
}

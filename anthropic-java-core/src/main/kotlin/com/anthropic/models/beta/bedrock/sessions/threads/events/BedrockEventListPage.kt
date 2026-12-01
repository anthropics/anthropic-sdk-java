package com.anthropic.models.beta.bedrock.sessions.threads.events

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockSessionEvent
import com.anthropic.services.blocking.beta.bedrock.sessions.threads.BedrockEventService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see BedrockEventService.list */
class BedrockEventListPage
private constructor(
    private val service: BedrockEventService,
    private val params: BedrockEventListParams,
    private val response: BedrockEventListPageResponse,
) : Page<BetaManagedAgentsBedrockSessionEvent> {

    /**
     * Delegates to [BedrockEventListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockEventListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockSessionEvent> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockEventListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockEventListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsBedrockSessionEvent> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockEventListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): BedrockEventListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaManagedAgentsBedrockSessionEvent> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): BedrockEventListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockEventListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockEventListPage].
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

    /** A builder for [BedrockEventListPage]. */
    class Builder internal constructor() {

        private var service: BedrockEventService? = null
        private var params: BedrockEventListParams? = null
        private var response: BedrockEventListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockEventListPage: BedrockEventListPage) = apply {
            service = bedrockEventListPage.service
            params = bedrockEventListPage.params
            response = bedrockEventListPage.response
        }

        fun service(service: BedrockEventService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockEventListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockEventListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockEventListPage].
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
        fun build(): BedrockEventListPage =
            BedrockEventListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockEventListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "BedrockEventListPage{service=$service, params=$params, response=$response}"
}

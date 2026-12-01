package com.anthropic.models.beta.bedrock.memorystores.memories

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryListItem
import com.anthropic.services.blocking.beta.bedrock.memorystores.BedrockMemoryService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see BedrockMemoryService.list */
class BedrockMemoryListPage
private constructor(
    private val service: BedrockMemoryService,
    private val params: BedrockMemoryListParams,
    private val response: BedrockMemoryListPageResponse,
) : Page<BetaManagedAgentsMemoryListItem> {

    /**
     * Delegates to [BedrockMemoryListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsMemoryListItem> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockMemoryListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsMemoryListItem> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockMemoryListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): BedrockMemoryListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaManagedAgentsMemoryListItem> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): BedrockMemoryListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockMemoryListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockMemoryListPage].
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

    /** A builder for [BedrockMemoryListPage]. */
    class Builder internal constructor() {

        private var service: BedrockMemoryService? = null
        private var params: BedrockMemoryListParams? = null
        private var response: BedrockMemoryListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockMemoryListPage: BedrockMemoryListPage) = apply {
            service = bedrockMemoryListPage.service
            params = bedrockMemoryListPage.params
            response = bedrockMemoryListPage.response
        }

        fun service(service: BedrockMemoryService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockMemoryListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockMemoryListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockMemoryListPage].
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
        fun build(): BedrockMemoryListPage =
            BedrockMemoryListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockMemoryListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "BedrockMemoryListPage{service=$service, params=$params, response=$response}"
}

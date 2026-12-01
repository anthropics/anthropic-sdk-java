package com.anthropic.models.beta.bedrock.memorystores

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.bedrock.BedrockMemoryStoreService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see BedrockMemoryStoreService.list */
class BedrockMemoryStoreListPage
private constructor(
    private val service: BedrockMemoryStoreService,
    private val params: BedrockMemoryStoreListParams,
    private val response: BedrockMemoryStoreListPageResponse,
) : Page<BetaManagedAgentsBedrockMemoryStoreListItem> {

    /**
     * Delegates to [BedrockMemoryStoreListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryStoreListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockMemoryStoreListItem> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockMemoryStoreListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryStoreListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsBedrockMemoryStoreListItem> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockMemoryStoreListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): BedrockMemoryStoreListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaManagedAgentsBedrockMemoryStoreListItem> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): BedrockMemoryStoreListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockMemoryStoreListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockMemoryStoreListPage].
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

    /** A builder for [BedrockMemoryStoreListPage]. */
    class Builder internal constructor() {

        private var service: BedrockMemoryStoreService? = null
        private var params: BedrockMemoryStoreListParams? = null
        private var response: BedrockMemoryStoreListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockMemoryStoreListPage: BedrockMemoryStoreListPage) = apply {
            service = bedrockMemoryStoreListPage.service
            params = bedrockMemoryStoreListPage.params
            response = bedrockMemoryStoreListPage.response
        }

        fun service(service: BedrockMemoryStoreService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockMemoryStoreListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockMemoryStoreListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [BedrockMemoryStoreListPage].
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
        fun build(): BedrockMemoryStoreListPage =
            BedrockMemoryStoreListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockMemoryStoreListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "BedrockMemoryStoreListPage{service=$service, params=$params, response=$response}"
}

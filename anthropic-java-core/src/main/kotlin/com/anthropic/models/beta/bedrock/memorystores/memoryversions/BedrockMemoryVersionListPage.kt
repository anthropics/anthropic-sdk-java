package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.bedrock.memorystores.BedrockMemoryVersionService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see BedrockMemoryVersionService.list */
class BedrockMemoryVersionListPage
private constructor(
    private val service: BedrockMemoryVersionService,
    private val params: BedrockMemoryVersionListParams,
    private val response: BedrockMemoryVersionListPageResponse,
) : Page<BetaManagedAgentsBedrockMemoryVersion> {

    /**
     * Delegates to [BedrockMemoryVersionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryVersionListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockMemoryVersion> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockMemoryVersionListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockMemoryVersionListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsBedrockMemoryVersion> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockMemoryVersionListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): BedrockMemoryVersionListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaManagedAgentsBedrockMemoryVersion> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): BedrockMemoryVersionListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockMemoryVersionListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockMemoryVersionListPage].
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

    /** A builder for [BedrockMemoryVersionListPage]. */
    class Builder internal constructor() {

        private var service: BedrockMemoryVersionService? = null
        private var params: BedrockMemoryVersionListParams? = null
        private var response: BedrockMemoryVersionListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockMemoryVersionListPage: BedrockMemoryVersionListPage) = apply {
            service = bedrockMemoryVersionListPage.service
            params = bedrockMemoryVersionListPage.params
            response = bedrockMemoryVersionListPage.response
        }

        fun service(service: BedrockMemoryVersionService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockMemoryVersionListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockMemoryVersionListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [BedrockMemoryVersionListPage].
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
        fun build(): BedrockMemoryVersionListPage =
            BedrockMemoryVersionListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockMemoryVersionListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "BedrockMemoryVersionListPage{service=$service, params=$params, response=$response}"
}

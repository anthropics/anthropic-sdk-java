package com.anthropic.models.beta.bedrock.agents.versions

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentListItem
import com.anthropic.services.async.beta.bedrock.agents.BedrockVersionServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see BedrockVersionServiceAsync.list */
class BedrockVersionListPageAsync
private constructor(
    private val service: BedrockVersionServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: BedrockVersionListParams,
    private val response: BedrockVersionListPageResponse,
) : PageAsync<BetaManagedAgentsBedrockAgentListItem> {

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

    override fun nextPage(): CompletableFuture<BedrockVersionListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaManagedAgentsBedrockAgentListItem> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): BedrockVersionListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockVersionListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockVersionListPageAsync].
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

    /** A builder for [BedrockVersionListPageAsync]. */
    class Builder internal constructor() {

        private var service: BedrockVersionServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: BedrockVersionListParams? = null
        private var response: BedrockVersionListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockVersionListPageAsync: BedrockVersionListPageAsync) = apply {
            service = bedrockVersionListPageAsync.service
            streamHandlerExecutor = bedrockVersionListPageAsync.streamHandlerExecutor
            params = bedrockVersionListPageAsync.params
            response = bedrockVersionListPageAsync.response
        }

        fun service(service: BedrockVersionServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockVersionListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockVersionListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockVersionListPageAsync].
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
        fun build(): BedrockVersionListPageAsync =
            BedrockVersionListPageAsync(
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

        return other is BedrockVersionListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "BedrockVersionListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

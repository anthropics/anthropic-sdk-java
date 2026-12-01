package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.bedrock.BedrockAgentServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see BedrockAgentServiceAsync.list */
class BedrockAgentListPageAsync
private constructor(
    private val service: BedrockAgentServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: BedrockAgentListParams,
    private val response: BedrockAgentListPageResponse,
) : PageAsync<BetaManagedAgentsBedrockAgentListItem> {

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

    override fun nextPage(): CompletableFuture<BedrockAgentListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaManagedAgentsBedrockAgentListItem> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): BedrockAgentListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockAgentListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockAgentListPageAsync].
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

    /** A builder for [BedrockAgentListPageAsync]. */
    class Builder internal constructor() {

        private var service: BedrockAgentServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: BedrockAgentListParams? = null
        private var response: BedrockAgentListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockAgentListPageAsync: BedrockAgentListPageAsync) = apply {
            service = bedrockAgentListPageAsync.service
            streamHandlerExecutor = bedrockAgentListPageAsync.streamHandlerExecutor
            params = bedrockAgentListPageAsync.params
            response = bedrockAgentListPageAsync.response
        }

        fun service(service: BedrockAgentServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockAgentListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockAgentListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockAgentListPageAsync].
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
        fun build(): BedrockAgentListPageAsync =
            BedrockAgentListPageAsync(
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

        return other is BedrockAgentListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "BedrockAgentListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

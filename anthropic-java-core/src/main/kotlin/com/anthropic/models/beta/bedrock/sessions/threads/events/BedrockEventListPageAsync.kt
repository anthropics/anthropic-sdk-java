package com.anthropic.models.beta.bedrock.sessions.threads.events

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockSessionEvent
import com.anthropic.services.async.beta.bedrock.sessions.threads.BedrockEventServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see BedrockEventServiceAsync.list */
class BedrockEventListPageAsync
private constructor(
    private val service: BedrockEventServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: BedrockEventListParams,
    private val response: BedrockEventListPageResponse,
) : PageAsync<BetaManagedAgentsBedrockSessionEvent> {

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

    override fun nextPage(): CompletableFuture<BedrockEventListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaManagedAgentsBedrockSessionEvent> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): BedrockEventListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockEventListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockEventListPageAsync].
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

    /** A builder for [BedrockEventListPageAsync]. */
    class Builder internal constructor() {

        private var service: BedrockEventServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: BedrockEventListParams? = null
        private var response: BedrockEventListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockEventListPageAsync: BedrockEventListPageAsync) = apply {
            service = bedrockEventListPageAsync.service
            streamHandlerExecutor = bedrockEventListPageAsync.streamHandlerExecutor
            params = bedrockEventListPageAsync.params
            response = bedrockEventListPageAsync.response
        }

        fun service(service: BedrockEventServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockEventListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockEventListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockEventListPageAsync].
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
        fun build(): BedrockEventListPageAsync =
            BedrockEventListPageAsync(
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

        return other is BedrockEventListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "BedrockEventListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

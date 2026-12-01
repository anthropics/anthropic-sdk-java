package com.anthropic.models.beta.bedrock.sessions.threads

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.bedrock.sessions.BedrockThreadServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see BedrockThreadServiceAsync.list */
class BedrockThreadListPageAsync
private constructor(
    private val service: BedrockThreadServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: BedrockThreadListParams,
    private val response: BedrockThreadListPageResponse,
) : PageAsync<BetaManagedAgentsBedrockSessionThread> {

    /**
     * Delegates to [BedrockThreadListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockThreadListPageResponse.data
     */
    fun data(): List<BetaManagedAgentsBedrockSessionThread> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [BedrockThreadListPageResponse], but gracefully handles missing data.
     *
     * @see BedrockThreadListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaManagedAgentsBedrockSessionThread> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): BedrockThreadListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<BedrockThreadListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaManagedAgentsBedrockSessionThread> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): BedrockThreadListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockThreadListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockThreadListPageAsync].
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

    /** A builder for [BedrockThreadListPageAsync]. */
    class Builder internal constructor() {

        private var service: BedrockThreadServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: BedrockThreadListParams? = null
        private var response: BedrockThreadListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockThreadListPageAsync: BedrockThreadListPageAsync) = apply {
            service = bedrockThreadListPageAsync.service
            streamHandlerExecutor = bedrockThreadListPageAsync.streamHandlerExecutor
            params = bedrockThreadListPageAsync.params
            response = bedrockThreadListPageAsync.response
        }

        fun service(service: BedrockThreadServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockThreadListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockThreadListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [BedrockThreadListPageAsync].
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
        fun build(): BedrockThreadListPageAsync =
            BedrockThreadListPageAsync(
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

        return other is BedrockThreadListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "BedrockThreadListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

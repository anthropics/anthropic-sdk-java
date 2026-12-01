package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.bedrock.memorystores.BedrockMemoryVersionServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see BedrockMemoryVersionServiceAsync.list */
class BedrockMemoryVersionListPageAsync
private constructor(
    private val service: BedrockMemoryVersionServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: BedrockMemoryVersionListParams,
    private val response: BedrockMemoryVersionListPageResponse,
) : PageAsync<BetaManagedAgentsBedrockMemoryVersion> {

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

    override fun nextPage(): CompletableFuture<BedrockMemoryVersionListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaManagedAgentsBedrockMemoryVersion> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): BedrockMemoryVersionListParams = params

    /** The response that this page was parsed from. */
    fun response(): BedrockMemoryVersionListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [BedrockMemoryVersionListPageAsync].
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

    /** A builder for [BedrockMemoryVersionListPageAsync]. */
    class Builder internal constructor() {

        private var service: BedrockMemoryVersionServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: BedrockMemoryVersionListParams? = null
        private var response: BedrockMemoryVersionListPageResponse? = null

        @JvmSynthetic
        internal fun from(bedrockMemoryVersionListPageAsync: BedrockMemoryVersionListPageAsync) =
            apply {
                service = bedrockMemoryVersionListPageAsync.service
                streamHandlerExecutor = bedrockMemoryVersionListPageAsync.streamHandlerExecutor
                params = bedrockMemoryVersionListPageAsync.params
                response = bedrockMemoryVersionListPageAsync.response
            }

        fun service(service: BedrockMemoryVersionServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: BedrockMemoryVersionListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: BedrockMemoryVersionListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [BedrockMemoryVersionListPageAsync].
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
        fun build(): BedrockMemoryVersionListPageAsync =
            BedrockMemoryVersionListPageAsync(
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

        return other is BedrockMemoryVersionListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "BedrockMemoryVersionListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

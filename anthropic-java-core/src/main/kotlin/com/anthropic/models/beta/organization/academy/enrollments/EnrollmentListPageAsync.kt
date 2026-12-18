package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.AutoPagerAsync
import com.anthropic.core.PageAsync
import com.anthropic.core.checkRequired
import com.anthropic.services.async.beta.organization.academy.EnrollmentServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see EnrollmentServiceAsync.list */
class EnrollmentListPageAsync
private constructor(
    private val service: EnrollmentServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: EnrollmentListParams,
    private val response: EnrollmentListPageResponse,
) : PageAsync<BetaAcademyEnrollment> {

    /**
     * Delegates to [EnrollmentListPageResponse], but gracefully handles missing data.
     *
     * @see EnrollmentListPageResponse.data
     */
    fun data(): List<BetaAcademyEnrollment> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [EnrollmentListPageResponse], but gracefully handles missing data.
     *
     * @see EnrollmentListPageResponse.nextPage
     */
    fun nextPageRaw(): Optional<String> = response._nextPage().getOptional("next_page")

    override fun items(): List<BetaAcademyEnrollment> = data()

    override fun hasNextPage(): Boolean = nextPageRaw().isPresent

    fun nextPageParams(): EnrollmentListParams {
        val nextCursor =
            nextPageRaw().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().page(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<EnrollmentListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<BetaAcademyEnrollment> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): EnrollmentListParams = params

    /** The response that this page was parsed from. */
    fun response(): EnrollmentListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [EnrollmentListPageAsync].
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

    /** A builder for [EnrollmentListPageAsync]. */
    class Builder internal constructor() {

        private var service: EnrollmentServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: EnrollmentListParams? = null
        private var response: EnrollmentListPageResponse? = null

        @JvmSynthetic
        internal fun from(enrollmentListPageAsync: EnrollmentListPageAsync) = apply {
            service = enrollmentListPageAsync.service
            streamHandlerExecutor = enrollmentListPageAsync.streamHandlerExecutor
            params = enrollmentListPageAsync.params
            response = enrollmentListPageAsync.response
        }

        fun service(service: EnrollmentServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: EnrollmentListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: EnrollmentListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [EnrollmentListPageAsync].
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
        fun build(): EnrollmentListPageAsync =
            EnrollmentListPageAsync(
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

        return other is EnrollmentListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "EnrollmentListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}

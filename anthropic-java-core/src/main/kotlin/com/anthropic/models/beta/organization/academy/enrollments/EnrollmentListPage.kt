package com.anthropic.models.beta.organization.academy.enrollments

import com.anthropic.core.AutoPager
import com.anthropic.core.Page
import com.anthropic.core.checkRequired
import com.anthropic.services.blocking.beta.organization.academy.EnrollmentService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see EnrollmentService.list */
class EnrollmentListPage
private constructor(
    private val service: EnrollmentService,
    private val params: EnrollmentListParams,
    private val response: EnrollmentListPageResponse,
) : Page<BetaAcademyEnrollment> {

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

    override fun nextPage(): EnrollmentListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<BetaAcademyEnrollment> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): EnrollmentListParams = params

    /** The response that this page was parsed from. */
    fun response(): EnrollmentListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [EnrollmentListPage].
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

    /** A builder for [EnrollmentListPage]. */
    class Builder internal constructor() {

        private var service: EnrollmentService? = null
        private var params: EnrollmentListParams? = null
        private var response: EnrollmentListPageResponse? = null

        @JvmSynthetic
        internal fun from(enrollmentListPage: EnrollmentListPage) = apply {
            service = enrollmentListPage.service
            params = enrollmentListPage.params
            response = enrollmentListPage.response
        }

        fun service(service: EnrollmentService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: EnrollmentListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: EnrollmentListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [EnrollmentListPage].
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
        fun build(): EnrollmentListPage =
            EnrollmentListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EnrollmentListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "EnrollmentListPage{service=$service, params=$params, response=$response}"
}

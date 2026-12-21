package com.anthropic.services.blocking.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.organization.academy.EnrollmentService
import com.anthropic.services.blocking.beta.organization.academy.EnrollmentServiceImpl
import java.util.function.Consumer

class AcademyServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    AcademyService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val enrollments: EnrollmentService by lazy { EnrollmentServiceImpl(clientOptions) }

    override fun withRawResponse(): AcademyService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AcademyService =
        AcademyServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun enrollments(): EnrollmentService = enrollments

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AcademyService.WithRawResponse {

        private val enrollments: EnrollmentService.WithRawResponse by lazy {
            EnrollmentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AcademyService.WithRawResponse =
            AcademyServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun enrollments(): EnrollmentService.WithRawResponse = enrollments
    }
}

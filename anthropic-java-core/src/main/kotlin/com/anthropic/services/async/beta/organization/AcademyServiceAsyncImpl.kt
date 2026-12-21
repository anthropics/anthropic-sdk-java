package com.anthropic.services.async.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.services.async.beta.organization.academy.EnrollmentServiceAsync
import com.anthropic.services.async.beta.organization.academy.EnrollmentServiceAsyncImpl
import java.util.function.Consumer

class AcademyServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    AcademyServiceAsync {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val enrollments: EnrollmentServiceAsync by lazy {
        EnrollmentServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): AcademyServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AcademyServiceAsync =
        AcademyServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun enrollments(): EnrollmentServiceAsync = enrollments

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AcademyServiceAsync.WithRawResponse {

        private val enrollments: EnrollmentServiceAsync.WithRawResponse by lazy {
            EnrollmentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AcademyServiceAsync.WithRawResponse =
            AcademyServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun enrollments(): EnrollmentServiceAsync.WithRawResponse = enrollments
    }
}

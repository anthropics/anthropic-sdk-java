package com.anthropic.services.async.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.services.async.beta.organization.apps.ProjectServiceAsync
import com.anthropic.services.async.beta.organization.apps.ProjectServiceAsyncImpl
import com.anthropic.services.async.beta.organization.apps.ProjectTagKeyServiceAsync
import com.anthropic.services.async.beta.organization.apps.ProjectTagKeyServiceAsyncImpl
import java.util.function.Consumer

class AppServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    AppServiceAsync {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val projectTagKeys: ProjectTagKeyServiceAsync by lazy {
        ProjectTagKeyServiceAsyncImpl(clientOptions)
    }

    private val projects: ProjectServiceAsync by lazy { ProjectServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): AppServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AppServiceAsync =
        AppServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun projectTagKeys(): ProjectTagKeyServiceAsync = projectTagKeys

    override fun projects(): ProjectServiceAsync = projects

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AppServiceAsync.WithRawResponse {

        private val projectTagKeys: ProjectTagKeyServiceAsync.WithRawResponse by lazy {
            ProjectTagKeyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val projects: ProjectServiceAsync.WithRawResponse by lazy {
            ProjectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AppServiceAsync.WithRawResponse =
            AppServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun projectTagKeys(): ProjectTagKeyServiceAsync.WithRawResponse = projectTagKeys

        override fun projects(): ProjectServiceAsync.WithRawResponse = projects
    }
}

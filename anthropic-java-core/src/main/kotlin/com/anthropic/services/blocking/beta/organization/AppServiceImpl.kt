package com.anthropic.services.blocking.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.organization.apps.ProjectService
import com.anthropic.services.blocking.beta.organization.apps.ProjectServiceImpl
import com.anthropic.services.blocking.beta.organization.apps.ProjectTagKeyService
import com.anthropic.services.blocking.beta.organization.apps.ProjectTagKeyServiceImpl
import java.util.function.Consumer

class AppServiceImpl internal constructor(private val clientOptions: ClientOptions) : AppService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val projectTagKeys: ProjectTagKeyService by lazy {
        ProjectTagKeyServiceImpl(clientOptions)
    }

    private val projects: ProjectService by lazy { ProjectServiceImpl(clientOptions) }

    override fun withRawResponse(): AppService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AppService =
        AppServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun projectTagKeys(): ProjectTagKeyService = projectTagKeys

    override fun projects(): ProjectService = projects

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AppService.WithRawResponse {

        private val projectTagKeys: ProjectTagKeyService.WithRawResponse by lazy {
            ProjectTagKeyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val projects: ProjectService.WithRawResponse by lazy {
            ProjectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AppService.WithRawResponse =
            AppServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun projectTagKeys(): ProjectTagKeyService.WithRawResponse = projectTagKeys

        override fun projects(): ProjectService.WithRawResponse = projects
    }
}

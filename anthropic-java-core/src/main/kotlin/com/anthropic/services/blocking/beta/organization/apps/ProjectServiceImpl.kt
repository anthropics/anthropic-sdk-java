package com.anthropic.services.blocking.beta.organization.apps

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.organization.apps.projects.TagService
import com.anthropic.services.blocking.beta.organization.apps.projects.TagServiceImpl
import java.util.function.Consumer

class ProjectServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ProjectService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val tags: TagService by lazy { TagServiceImpl(clientOptions) }

    override fun withRawResponse(): ProjectService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProjectService =
        ProjectServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun tags(): TagService = tags

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ProjectService.WithRawResponse {

        private val tags: TagService.WithRawResponse by lazy {
            TagServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ProjectService.WithRawResponse =
            ProjectServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun tags(): TagService.WithRawResponse = tags
    }
}

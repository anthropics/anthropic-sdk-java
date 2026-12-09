package com.anthropic.services.blocking.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.organization.apps.ProjectService
import com.anthropic.services.blocking.beta.organization.apps.ProjectTagKeyService
import java.util.function.Consumer

interface AppService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AppService

    fun projectTagKeys(): ProjectTagKeyService

    fun projects(): ProjectService

    /** A view of [AppService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AppService.WithRawResponse

        fun projectTagKeys(): ProjectTagKeyService.WithRawResponse

        fun projects(): ProjectService.WithRawResponse
    }
}

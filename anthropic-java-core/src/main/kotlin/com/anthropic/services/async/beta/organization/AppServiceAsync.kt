package com.anthropic.services.async.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.services.async.beta.organization.apps.ProjectServiceAsync
import com.anthropic.services.async.beta.organization.apps.ProjectTagKeyServiceAsync
import java.util.function.Consumer

interface AppServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AppServiceAsync

    fun projectTagKeys(): ProjectTagKeyServiceAsync

    fun projects(): ProjectServiceAsync

    /** A view of [AppServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AppServiceAsync.WithRawResponse

        fun projectTagKeys(): ProjectTagKeyServiceAsync.WithRawResponse

        fun projects(): ProjectServiceAsync.WithRawResponse
    }
}

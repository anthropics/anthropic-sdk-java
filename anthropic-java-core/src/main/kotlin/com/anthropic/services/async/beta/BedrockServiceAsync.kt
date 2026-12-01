package com.anthropic.services.async.beta

import com.anthropic.core.ClientOptions
import com.anthropic.services.async.beta.bedrock.BedrockAgentServiceAsync
import com.anthropic.services.async.beta.bedrock.BedrockMemoryStoreServiceAsync
import com.anthropic.services.async.beta.bedrock.BedrockSessionServiceAsync
import java.util.function.Consumer

interface BedrockServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockServiceAsync

    fun agents(): BedrockAgentServiceAsync

    fun sessions(): BedrockSessionServiceAsync

    fun memoryStores(): BedrockMemoryStoreServiceAsync

    /**
     * A view of [BedrockServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockServiceAsync.WithRawResponse

        fun agents(): BedrockAgentServiceAsync.WithRawResponse

        fun sessions(): BedrockSessionServiceAsync.WithRawResponse

        fun memoryStores(): BedrockMemoryStoreServiceAsync.WithRawResponse
    }
}

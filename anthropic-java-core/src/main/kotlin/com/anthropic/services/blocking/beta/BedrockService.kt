package com.anthropic.services.blocking.beta

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.bedrock.BedrockAgentService
import com.anthropic.services.blocking.beta.bedrock.BedrockMemoryStoreService
import com.anthropic.services.blocking.beta.bedrock.BedrockSessionService
import java.util.function.Consumer

interface BedrockService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockService

    fun agents(): BedrockAgentService

    fun sessions(): BedrockSessionService

    fun memoryStores(): BedrockMemoryStoreService

    /** A view of [BedrockService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockService.WithRawResponse

        fun agents(): BedrockAgentService.WithRawResponse

        fun sessions(): BedrockSessionService.WithRawResponse

        fun memoryStores(): BedrockMemoryStoreService.WithRawResponse
    }
}

package com.anthropic.services.blocking.beta

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.bedrock.BedrockAgentService
import com.anthropic.services.blocking.beta.bedrock.BedrockAgentServiceImpl
import com.anthropic.services.blocking.beta.bedrock.BedrockMemoryStoreService
import com.anthropic.services.blocking.beta.bedrock.BedrockMemoryStoreServiceImpl
import com.anthropic.services.blocking.beta.bedrock.BedrockSessionService
import com.anthropic.services.blocking.beta.bedrock.BedrockSessionServiceImpl
import java.util.function.Consumer

class BedrockServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockService {

    private val withRawResponse: BedrockService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val agents: BedrockAgentService by lazy { BedrockAgentServiceImpl(clientOptions) }

    private val sessions: BedrockSessionService by lazy { BedrockSessionServiceImpl(clientOptions) }

    private val memoryStores: BedrockMemoryStoreService by lazy {
        BedrockMemoryStoreServiceImpl(clientOptions)
    }

    override fun withRawResponse(): BedrockService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockService =
        BedrockServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun agents(): BedrockAgentService = agents

    override fun sessions(): BedrockSessionService = sessions

    override fun memoryStores(): BedrockMemoryStoreService = memoryStores

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockService.WithRawResponse {

        private val agents: BedrockAgentService.WithRawResponse by lazy {
            BedrockAgentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sessions: BedrockSessionService.WithRawResponse by lazy {
            BedrockSessionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val memoryStores: BedrockMemoryStoreService.WithRawResponse by lazy {
            BedrockMemoryStoreServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockService.WithRawResponse =
            BedrockServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun agents(): BedrockAgentService.WithRawResponse = agents

        override fun sessions(): BedrockSessionService.WithRawResponse = sessions

        override fun memoryStores(): BedrockMemoryStoreService.WithRawResponse = memoryStores
    }
}

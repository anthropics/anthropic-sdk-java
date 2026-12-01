package com.anthropic.services.async.beta

import com.anthropic.core.ClientOptions
import com.anthropic.services.async.beta.bedrock.BedrockAgentServiceAsync
import com.anthropic.services.async.beta.bedrock.BedrockAgentServiceAsyncImpl
import com.anthropic.services.async.beta.bedrock.BedrockMemoryStoreServiceAsync
import com.anthropic.services.async.beta.bedrock.BedrockMemoryStoreServiceAsyncImpl
import com.anthropic.services.async.beta.bedrock.BedrockSessionServiceAsync
import com.anthropic.services.async.beta.bedrock.BedrockSessionServiceAsyncImpl
import java.util.function.Consumer

class BedrockServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockServiceAsync {

    private val withRawResponse: BedrockServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val agents: BedrockAgentServiceAsync by lazy {
        BedrockAgentServiceAsyncImpl(clientOptions)
    }

    private val sessions: BedrockSessionServiceAsync by lazy {
        BedrockSessionServiceAsyncImpl(clientOptions)
    }

    private val memoryStores: BedrockMemoryStoreServiceAsync by lazy {
        BedrockMemoryStoreServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): BedrockServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockServiceAsync =
        BedrockServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun agents(): BedrockAgentServiceAsync = agents

    override fun sessions(): BedrockSessionServiceAsync = sessions

    override fun memoryStores(): BedrockMemoryStoreServiceAsync = memoryStores

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockServiceAsync.WithRawResponse {

        private val agents: BedrockAgentServiceAsync.WithRawResponse by lazy {
            BedrockAgentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sessions: BedrockSessionServiceAsync.WithRawResponse by lazy {
            BedrockSessionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val memoryStores: BedrockMemoryStoreServiceAsync.WithRawResponse by lazy {
            BedrockMemoryStoreServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockServiceAsync.WithRawResponse =
            BedrockServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun agents(): BedrockAgentServiceAsync.WithRawResponse = agents

        override fun sessions(): BedrockSessionServiceAsync.WithRawResponse = sessions

        override fun memoryStores(): BedrockMemoryStoreServiceAsync.WithRawResponse = memoryStores
    }
}

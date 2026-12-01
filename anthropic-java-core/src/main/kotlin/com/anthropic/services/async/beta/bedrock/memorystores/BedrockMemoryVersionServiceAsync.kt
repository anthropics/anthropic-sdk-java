package com.anthropic.services.async.beta.bedrock.memorystores

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionListPageAsync
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionListParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRedactParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BetaManagedAgentsBedrockMemoryVersion
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BedrockMemoryVersionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockMemoryVersionServiceAsync

    /** Retrieve a Memory Version */
    fun retrieve(
        memoryVersionId: String,
        params: BedrockMemoryVersionRetrieveParams,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryVersion> =
        retrieve(memoryVersionId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        memoryVersionId: String,
        params: BedrockMemoryVersionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryVersion> =
        retrieve(params.toBuilder().memoryVersionId(memoryVersionId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryVersionRetrieveParams
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryVersion> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryVersionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryVersion>

    /** List Memory Versions */
    fun list(memoryStoreId: String): CompletableFuture<BedrockMemoryVersionListPageAsync> =
        list(memoryStoreId, BedrockMemoryVersionListParams.none())

    /** @see list */
    fun list(
        memoryStoreId: String,
        params: BedrockMemoryVersionListParams = BedrockMemoryVersionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockMemoryVersionListPageAsync> =
        list(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see list */
    fun list(
        memoryStoreId: String,
        params: BedrockMemoryVersionListParams = BedrockMemoryVersionListParams.none(),
    ): CompletableFuture<BedrockMemoryVersionListPageAsync> =
        list(memoryStoreId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockMemoryVersionListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockMemoryVersionListPageAsync>

    /** @see list */
    fun list(
        params: BedrockMemoryVersionListParams
    ): CompletableFuture<BedrockMemoryVersionListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockMemoryVersionListPageAsync> =
        list(memoryStoreId, BedrockMemoryVersionListParams.none(), requestOptions)

    /** Redact a Memory Version */
    fun redact(
        memoryVersionId: String,
        params: BedrockMemoryVersionRedactParams,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryVersion> =
        redact(memoryVersionId, params, RequestOptions.none())

    /** @see redact */
    fun redact(
        memoryVersionId: String,
        params: BedrockMemoryVersionRedactParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryVersion> =
        redact(params.toBuilder().memoryVersionId(memoryVersionId).build(), requestOptions)

    /** @see redact */
    fun redact(
        params: BedrockMemoryVersionRedactParams
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryVersion> =
        redact(params, RequestOptions.none())

    /** @see redact */
    fun redact(
        params: BedrockMemoryVersionRedactParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryVersion>

    /**
     * A view of [BedrockMemoryVersionServiceAsync] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockMemoryVersionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/memory_stores/{memory_store_id}/memory_versions/{memory_version_id}`, but is
         * otherwise the same as [BedrockMemoryVersionServiceAsync.retrieve].
         */
        fun retrieve(
            memoryVersionId: String,
            params: BedrockMemoryVersionRetrieveParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>> =
            retrieve(memoryVersionId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            memoryVersionId: String,
            params: BedrockMemoryVersionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>> =
            retrieve(params.toBuilder().memoryVersionId(memoryVersionId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: BedrockMemoryVersionRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: BedrockMemoryVersionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/memory_stores/{memory_store_id}/memory_versions`, but is otherwise the same as
         * [BedrockMemoryVersionServiceAsync.list].
         */
        fun list(
            memoryStoreId: String
        ): CompletableFuture<HttpResponseFor<BedrockMemoryVersionListPageAsync>> =
            list(memoryStoreId, BedrockMemoryVersionListParams.none())

        /** @see list */
        fun list(
            memoryStoreId: String,
            params: BedrockMemoryVersionListParams = BedrockMemoryVersionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockMemoryVersionListPageAsync>> =
            list(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see list */
        fun list(
            memoryStoreId: String,
            params: BedrockMemoryVersionListParams = BedrockMemoryVersionListParams.none(),
        ): CompletableFuture<HttpResponseFor<BedrockMemoryVersionListPageAsync>> =
            list(memoryStoreId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: BedrockMemoryVersionListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockMemoryVersionListPageAsync>>

        /** @see list */
        fun list(
            params: BedrockMemoryVersionListParams
        ): CompletableFuture<HttpResponseFor<BedrockMemoryVersionListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockMemoryVersionListPageAsync>> =
            list(memoryStoreId, BedrockMemoryVersionListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/memory_stores/{memory_store_id}/memory_versions/{memory_version_id}/redact`, but is
         * otherwise the same as [BedrockMemoryVersionServiceAsync.redact].
         */
        fun redact(
            memoryVersionId: String,
            params: BedrockMemoryVersionRedactParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>> =
            redact(memoryVersionId, params, RequestOptions.none())

        /** @see redact */
        fun redact(
            memoryVersionId: String,
            params: BedrockMemoryVersionRedactParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>> =
            redact(params.toBuilder().memoryVersionId(memoryVersionId).build(), requestOptions)

        /** @see redact */
        fun redact(
            params: BedrockMemoryVersionRedactParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>> =
            redact(params, RequestOptions.none())

        /** @see redact */
        fun redact(
            params: BedrockMemoryVersionRedactParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>>
    }
}

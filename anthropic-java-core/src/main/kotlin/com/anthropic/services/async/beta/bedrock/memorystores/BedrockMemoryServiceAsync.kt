package com.anthropic.services.async.beta.bedrock.memorystores

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryCreateParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryListPageAsync
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryListParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryUpdateParams
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsDeletedMemory
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemory
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BedrockMemoryServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockMemoryServiceAsync

    /** Create a Memory */
    fun create(
        memoryStoreId: String,
        params: BedrockMemoryCreateParams,
    ): CompletableFuture<BetaManagedAgentsMemory> =
        create(memoryStoreId, params, RequestOptions.none())

    /** @see create */
    fun create(
        memoryStoreId: String,
        params: BedrockMemoryCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsMemory> =
        create(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see create */
    fun create(params: BedrockMemoryCreateParams): CompletableFuture<BetaManagedAgentsMemory> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BedrockMemoryCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsMemory>

    /** Retrieve a Memory */
    fun retrieve(
        memoryId: String,
        params: BedrockMemoryRetrieveParams,
    ): CompletableFuture<BetaManagedAgentsMemory> =
        retrieve(memoryId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        memoryId: String,
        params: BedrockMemoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsMemory> =
        retrieve(params.toBuilder().memoryId(memoryId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: BedrockMemoryRetrieveParams): CompletableFuture<BetaManagedAgentsMemory> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsMemory>

    /** Update a Memory */
    fun update(
        memoryId: String,
        params: BedrockMemoryUpdateParams,
    ): CompletableFuture<BetaManagedAgentsMemory> = update(memoryId, params, RequestOptions.none())

    /** @see update */
    fun update(
        memoryId: String,
        params: BedrockMemoryUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsMemory> =
        update(params.toBuilder().memoryId(memoryId).build(), requestOptions)

    /** @see update */
    fun update(params: BedrockMemoryUpdateParams): CompletableFuture<BetaManagedAgentsMemory> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BedrockMemoryUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsMemory>

    /** List Memories */
    fun list(memoryStoreId: String): CompletableFuture<BedrockMemoryListPageAsync> =
        list(memoryStoreId, BedrockMemoryListParams.none())

    /** @see list */
    fun list(
        memoryStoreId: String,
        params: BedrockMemoryListParams = BedrockMemoryListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockMemoryListPageAsync> =
        list(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see list */
    fun list(
        memoryStoreId: String,
        params: BedrockMemoryListParams = BedrockMemoryListParams.none(),
    ): CompletableFuture<BedrockMemoryListPageAsync> =
        list(memoryStoreId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockMemoryListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockMemoryListPageAsync>

    /** @see list */
    fun list(params: BedrockMemoryListParams): CompletableFuture<BedrockMemoryListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockMemoryListPageAsync> =
        list(memoryStoreId, BedrockMemoryListParams.none(), requestOptions)

    /** Delete a Memory */
    fun delete(
        memoryId: String,
        params: BedrockMemoryDeleteParams,
    ): CompletableFuture<BetaManagedAgentsDeletedMemory> =
        delete(memoryId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        memoryId: String,
        params: BedrockMemoryDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsDeletedMemory> =
        delete(params.toBuilder().memoryId(memoryId).build(), requestOptions)

    /** @see delete */
    fun delete(
        params: BedrockMemoryDeleteParams
    ): CompletableFuture<BetaManagedAgentsDeletedMemory> = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: BedrockMemoryDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsDeletedMemory>

    /**
     * A view of [BedrockMemoryServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockMemoryServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/memory_stores/{memory_store_id}/memories`, but
         * is otherwise the same as [BedrockMemoryServiceAsync.create].
         */
        fun create(
            memoryStoreId: String,
            params: BedrockMemoryCreateParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            create(memoryStoreId, params, RequestOptions.none())

        /** @see create */
        fun create(
            memoryStoreId: String,
            params: BedrockMemoryCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            create(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see create */
        fun create(
            params: BedrockMemoryCreateParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: BedrockMemoryCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/memory_stores/{memory_store_id}/memories/{memory_id}`, but is otherwise the same as
         * [BedrockMemoryServiceAsync.retrieve].
         */
        fun retrieve(
            memoryId: String,
            params: BedrockMemoryRetrieveParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            retrieve(memoryId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            memoryId: String,
            params: BedrockMemoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            retrieve(params.toBuilder().memoryId(memoryId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: BedrockMemoryRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: BedrockMemoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>>

        /**
         * Returns a raw HTTP response for `post
         * /v1/memory_stores/{memory_store_id}/memories/{memory_id}`, but is otherwise the same as
         * [BedrockMemoryServiceAsync.update].
         */
        fun update(
            memoryId: String,
            params: BedrockMemoryUpdateParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            update(memoryId, params, RequestOptions.none())

        /** @see update */
        fun update(
            memoryId: String,
            params: BedrockMemoryUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            update(params.toBuilder().memoryId(memoryId).build(), requestOptions)

        /** @see update */
        fun update(
            params: BedrockMemoryUpdateParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: BedrockMemoryUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemory>>

        /**
         * Returns a raw HTTP response for `get /v1/memory_stores/{memory_store_id}/memories`, but
         * is otherwise the same as [BedrockMemoryServiceAsync.list].
         */
        fun list(
            memoryStoreId: String
        ): CompletableFuture<HttpResponseFor<BedrockMemoryListPageAsync>> =
            list(memoryStoreId, BedrockMemoryListParams.none())

        /** @see list */
        fun list(
            memoryStoreId: String,
            params: BedrockMemoryListParams = BedrockMemoryListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockMemoryListPageAsync>> =
            list(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see list */
        fun list(
            memoryStoreId: String,
            params: BedrockMemoryListParams = BedrockMemoryListParams.none(),
        ): CompletableFuture<HttpResponseFor<BedrockMemoryListPageAsync>> =
            list(memoryStoreId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: BedrockMemoryListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockMemoryListPageAsync>>

        /** @see list */
        fun list(
            params: BedrockMemoryListParams
        ): CompletableFuture<HttpResponseFor<BedrockMemoryListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockMemoryListPageAsync>> =
            list(memoryStoreId, BedrockMemoryListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /v1/memory_stores/{memory_store_id}/memories/{memory_id}`, but is otherwise the same as
         * [BedrockMemoryServiceAsync.delete].
         */
        fun delete(
            memoryId: String,
            params: BedrockMemoryDeleteParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemory>> =
            delete(memoryId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            memoryId: String,
            params: BedrockMemoryDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemory>> =
            delete(params.toBuilder().memoryId(memoryId).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: BedrockMemoryDeleteParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemory>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: BedrockMemoryDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemory>>
    }
}

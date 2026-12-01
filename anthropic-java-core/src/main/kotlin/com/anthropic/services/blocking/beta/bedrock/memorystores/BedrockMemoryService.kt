package com.anthropic.services.blocking.beta.bedrock.memorystores

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryCreateParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryListPage
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryListParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryUpdateParams
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsDeletedMemory
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemory
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface BedrockMemoryService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockMemoryService

    /** Create a Memory */
    fun create(memoryStoreId: String, params: BedrockMemoryCreateParams): BetaManagedAgentsMemory =
        create(memoryStoreId, params, RequestOptions.none())

    /** @see create */
    fun create(
        memoryStoreId: String,
        params: BedrockMemoryCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsMemory =
        create(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see create */
    fun create(params: BedrockMemoryCreateParams): BetaManagedAgentsMemory =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BedrockMemoryCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsMemory

    /** Retrieve a Memory */
    fun retrieve(memoryId: String, params: BedrockMemoryRetrieveParams): BetaManagedAgentsMemory =
        retrieve(memoryId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        memoryId: String,
        params: BedrockMemoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsMemory =
        retrieve(params.toBuilder().memoryId(memoryId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: BedrockMemoryRetrieveParams): BetaManagedAgentsMemory =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsMemory

    /** Update a Memory */
    fun update(memoryId: String, params: BedrockMemoryUpdateParams): BetaManagedAgentsMemory =
        update(memoryId, params, RequestOptions.none())

    /** @see update */
    fun update(
        memoryId: String,
        params: BedrockMemoryUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsMemory =
        update(params.toBuilder().memoryId(memoryId).build(), requestOptions)

    /** @see update */
    fun update(params: BedrockMemoryUpdateParams): BetaManagedAgentsMemory =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BedrockMemoryUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsMemory

    /** List Memories */
    fun list(memoryStoreId: String): BedrockMemoryListPage =
        list(memoryStoreId, BedrockMemoryListParams.none())

    /** @see list */
    fun list(
        memoryStoreId: String,
        params: BedrockMemoryListParams = BedrockMemoryListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockMemoryListPage =
        list(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see list */
    fun list(
        memoryStoreId: String,
        params: BedrockMemoryListParams = BedrockMemoryListParams.none(),
    ): BedrockMemoryListPage = list(memoryStoreId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockMemoryListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockMemoryListPage

    /** @see list */
    fun list(params: BedrockMemoryListParams): BedrockMemoryListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(memoryStoreId: String, requestOptions: RequestOptions): BedrockMemoryListPage =
        list(memoryStoreId, BedrockMemoryListParams.none(), requestOptions)

    /** Delete a Memory */
    fun delete(
        memoryId: String,
        params: BedrockMemoryDeleteParams,
    ): BetaManagedAgentsDeletedMemory = delete(memoryId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        memoryId: String,
        params: BedrockMemoryDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsDeletedMemory =
        delete(params.toBuilder().memoryId(memoryId).build(), requestOptions)

    /** @see delete */
    fun delete(params: BedrockMemoryDeleteParams): BetaManagedAgentsDeletedMemory =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: BedrockMemoryDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsDeletedMemory

    /**
     * A view of [BedrockMemoryService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockMemoryService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/memory_stores/{memory_store_id}/memories`, but
         * is otherwise the same as [BedrockMemoryService.create].
         */
        @MustBeClosed
        fun create(
            memoryStoreId: String,
            params: BedrockMemoryCreateParams,
        ): HttpResponseFor<BetaManagedAgentsMemory> =
            create(memoryStoreId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            memoryStoreId: String,
            params: BedrockMemoryCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsMemory> =
            create(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: BedrockMemoryCreateParams): HttpResponseFor<BetaManagedAgentsMemory> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: BedrockMemoryCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsMemory>

        /**
         * Returns a raw HTTP response for `get
         * /v1/memory_stores/{memory_store_id}/memories/{memory_id}`, but is otherwise the same as
         * [BedrockMemoryService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            memoryId: String,
            params: BedrockMemoryRetrieveParams,
        ): HttpResponseFor<BetaManagedAgentsMemory> =
            retrieve(memoryId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            memoryId: String,
            params: BedrockMemoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsMemory> =
            retrieve(params.toBuilder().memoryId(memoryId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockMemoryRetrieveParams
        ): HttpResponseFor<BetaManagedAgentsMemory> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockMemoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsMemory>

        /**
         * Returns a raw HTTP response for `post
         * /v1/memory_stores/{memory_store_id}/memories/{memory_id}`, but is otherwise the same as
         * [BedrockMemoryService.update].
         */
        @MustBeClosed
        fun update(
            memoryId: String,
            params: BedrockMemoryUpdateParams,
        ): HttpResponseFor<BetaManagedAgentsMemory> =
            update(memoryId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            memoryId: String,
            params: BedrockMemoryUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsMemory> =
            update(params.toBuilder().memoryId(memoryId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: BedrockMemoryUpdateParams): HttpResponseFor<BetaManagedAgentsMemory> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: BedrockMemoryUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsMemory>

        /**
         * Returns a raw HTTP response for `get /v1/memory_stores/{memory_store_id}/memories`, but
         * is otherwise the same as [BedrockMemoryService.list].
         */
        @MustBeClosed
        fun list(memoryStoreId: String): HttpResponseFor<BedrockMemoryListPage> =
            list(memoryStoreId, BedrockMemoryListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            memoryStoreId: String,
            params: BedrockMemoryListParams = BedrockMemoryListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockMemoryListPage> =
            list(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            memoryStoreId: String,
            params: BedrockMemoryListParams = BedrockMemoryListParams.none(),
        ): HttpResponseFor<BedrockMemoryListPage> =
            list(memoryStoreId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockMemoryListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockMemoryListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: BedrockMemoryListParams): HttpResponseFor<BedrockMemoryListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockMemoryListPage> =
            list(memoryStoreId, BedrockMemoryListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /v1/memory_stores/{memory_store_id}/memories/{memory_id}`, but is otherwise the same as
         * [BedrockMemoryService.delete].
         */
        @MustBeClosed
        fun delete(
            memoryId: String,
            params: BedrockMemoryDeleteParams,
        ): HttpResponseFor<BetaManagedAgentsDeletedMemory> =
            delete(memoryId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            memoryId: String,
            params: BedrockMemoryDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsDeletedMemory> =
            delete(params.toBuilder().memoryId(memoryId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: BedrockMemoryDeleteParams
        ): HttpResponseFor<BetaManagedAgentsDeletedMemory> = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: BedrockMemoryDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsDeletedMemory>
    }
}

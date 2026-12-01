package com.anthropic.services.async.beta.bedrock

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreArchiveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreCreateParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListPageAsync
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreUpdateParams
import com.anthropic.models.beta.bedrock.memorystores.BetaManagedAgentsBedrockMemoryStore
import com.anthropic.models.beta.memorystores.BetaManagedAgentsDeletedMemoryStore
import com.anthropic.services.async.beta.bedrock.memorystores.BedrockMemoryServiceAsync
import com.anthropic.services.async.beta.bedrock.memorystores.BedrockMemoryVersionServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BedrockMemoryStoreServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockMemoryStoreServiceAsync

    fun memories(): BedrockMemoryServiceAsync

    fun memoryVersions(): BedrockMemoryVersionServiceAsync

    /** Create a Memory Store */
    fun create(
        params: BedrockMemoryStoreCreateParams
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BedrockMemoryStoreCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore>

    /** Retrieve a Memory Store */
    fun retrieve(memoryStoreId: String): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        retrieve(memoryStoreId, BedrockMemoryStoreRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        memoryStoreId: String,
        params: BedrockMemoryStoreRetrieveParams = BedrockMemoryStoreRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        retrieve(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        memoryStoreId: String,
        params: BedrockMemoryStoreRetrieveParams = BedrockMemoryStoreRetrieveParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        retrieve(memoryStoreId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryStoreRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore>

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryStoreRetrieveParams
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        retrieve(memoryStoreId, BedrockMemoryStoreRetrieveParams.none(), requestOptions)

    /** Update a Memory Store */
    fun update(memoryStoreId: String): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        update(memoryStoreId, BedrockMemoryStoreUpdateParams.none())

    /** @see update */
    fun update(
        memoryStoreId: String,
        params: BedrockMemoryStoreUpdateParams = BedrockMemoryStoreUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        update(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see update */
    fun update(
        memoryStoreId: String,
        params: BedrockMemoryStoreUpdateParams = BedrockMemoryStoreUpdateParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        update(memoryStoreId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BedrockMemoryStoreUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore>

    /** @see update */
    fun update(
        params: BedrockMemoryStoreUpdateParams
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        update(memoryStoreId, BedrockMemoryStoreUpdateParams.none(), requestOptions)

    /** List Memory Stores */
    fun list(): CompletableFuture<BedrockMemoryStoreListPageAsync> =
        list(BedrockMemoryStoreListParams.none())

    /** @see list */
    fun list(
        params: BedrockMemoryStoreListParams = BedrockMemoryStoreListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockMemoryStoreListPageAsync>

    /** @see list */
    fun list(
        params: BedrockMemoryStoreListParams = BedrockMemoryStoreListParams.none()
    ): CompletableFuture<BedrockMemoryStoreListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<BedrockMemoryStoreListPageAsync> =
        list(BedrockMemoryStoreListParams.none(), requestOptions)

    /** Delete a Memory Store */
    fun delete(memoryStoreId: String): CompletableFuture<BetaManagedAgentsDeletedMemoryStore> =
        delete(memoryStoreId, BedrockMemoryStoreDeleteParams.none())

    /** @see delete */
    fun delete(
        memoryStoreId: String,
        params: BedrockMemoryStoreDeleteParams = BedrockMemoryStoreDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsDeletedMemoryStore> =
        delete(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see delete */
    fun delete(
        memoryStoreId: String,
        params: BedrockMemoryStoreDeleteParams = BedrockMemoryStoreDeleteParams.none(),
    ): CompletableFuture<BetaManagedAgentsDeletedMemoryStore> =
        delete(memoryStoreId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: BedrockMemoryStoreDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsDeletedMemoryStore>

    /** @see delete */
    fun delete(
        params: BedrockMemoryStoreDeleteParams
    ): CompletableFuture<BetaManagedAgentsDeletedMemoryStore> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsDeletedMemoryStore> =
        delete(memoryStoreId, BedrockMemoryStoreDeleteParams.none(), requestOptions)

    /** Archive a Memory Store */
    fun archive(memoryStoreId: String): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        archive(memoryStoreId, BedrockMemoryStoreArchiveParams.none())

    /** @see archive */
    fun archive(
        memoryStoreId: String,
        params: BedrockMemoryStoreArchiveParams = BedrockMemoryStoreArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        archive(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see archive */
    fun archive(
        memoryStoreId: String,
        params: BedrockMemoryStoreArchiveParams = BedrockMemoryStoreArchiveParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        archive(memoryStoreId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: BedrockMemoryStoreArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore>

    /** @see archive */
    fun archive(
        params: BedrockMemoryStoreArchiveParams
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        archive(memoryStoreId, BedrockMemoryStoreArchiveParams.none(), requestOptions)

    /**
     * A view of [BedrockMemoryStoreServiceAsync] that provides access to raw HTTP responses for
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
        ): BedrockMemoryStoreServiceAsync.WithRawResponse

        fun memories(): BedrockMemoryServiceAsync.WithRawResponse

        fun memoryVersions(): BedrockMemoryVersionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/memory_stores`, but is otherwise the same as
         * [BedrockMemoryStoreServiceAsync.create].
         */
        fun create(
            params: BedrockMemoryStoreCreateParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: BedrockMemoryStoreCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>>

        /**
         * Returns a raw HTTP response for `get /v1/memory_stores/{memory_store_id}`, but is
         * otherwise the same as [BedrockMemoryStoreServiceAsync.retrieve].
         */
        fun retrieve(
            memoryStoreId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            retrieve(memoryStoreId, BedrockMemoryStoreRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            memoryStoreId: String,
            params: BedrockMemoryStoreRetrieveParams = BedrockMemoryStoreRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            retrieve(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            memoryStoreId: String,
            params: BedrockMemoryStoreRetrieveParams = BedrockMemoryStoreRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            retrieve(memoryStoreId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: BedrockMemoryStoreRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>>

        /** @see retrieve */
        fun retrieve(
            params: BedrockMemoryStoreRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            retrieve(memoryStoreId, BedrockMemoryStoreRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/memory_stores/{memory_store_id}`, but is
         * otherwise the same as [BedrockMemoryStoreServiceAsync.update].
         */
        fun update(
            memoryStoreId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            update(memoryStoreId, BedrockMemoryStoreUpdateParams.none())

        /** @see update */
        fun update(
            memoryStoreId: String,
            params: BedrockMemoryStoreUpdateParams = BedrockMemoryStoreUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            update(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see update */
        fun update(
            memoryStoreId: String,
            params: BedrockMemoryStoreUpdateParams = BedrockMemoryStoreUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            update(memoryStoreId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: BedrockMemoryStoreUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>>

        /** @see update */
        fun update(
            params: BedrockMemoryStoreUpdateParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            update(memoryStoreId, BedrockMemoryStoreUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/memory_stores`, but is otherwise the same as
         * [BedrockMemoryStoreServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<BedrockMemoryStoreListPageAsync>> =
            list(BedrockMemoryStoreListParams.none())

        /** @see list */
        fun list(
            params: BedrockMemoryStoreListParams = BedrockMemoryStoreListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockMemoryStoreListPageAsync>>

        /** @see list */
        fun list(
            params: BedrockMemoryStoreListParams = BedrockMemoryStoreListParams.none()
        ): CompletableFuture<HttpResponseFor<BedrockMemoryStoreListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<BedrockMemoryStoreListPageAsync>> =
            list(BedrockMemoryStoreListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /v1/memory_stores/{memory_store_id}`, but is
         * otherwise the same as [BedrockMemoryStoreServiceAsync.delete].
         */
        fun delete(
            memoryStoreId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>> =
            delete(memoryStoreId, BedrockMemoryStoreDeleteParams.none())

        /** @see delete */
        fun delete(
            memoryStoreId: String,
            params: BedrockMemoryStoreDeleteParams = BedrockMemoryStoreDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>> =
            delete(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see delete */
        fun delete(
            memoryStoreId: String,
            params: BedrockMemoryStoreDeleteParams = BedrockMemoryStoreDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>> =
            delete(memoryStoreId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: BedrockMemoryStoreDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>>

        /** @see delete */
        fun delete(
            params: BedrockMemoryStoreDeleteParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>> =
            delete(memoryStoreId, BedrockMemoryStoreDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/memory_stores/{memory_store_id}/archive`, but
         * is otherwise the same as [BedrockMemoryStoreServiceAsync.archive].
         */
        fun archive(
            memoryStoreId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            archive(memoryStoreId, BedrockMemoryStoreArchiveParams.none())

        /** @see archive */
        fun archive(
            memoryStoreId: String,
            params: BedrockMemoryStoreArchiveParams = BedrockMemoryStoreArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            archive(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see archive */
        fun archive(
            memoryStoreId: String,
            params: BedrockMemoryStoreArchiveParams = BedrockMemoryStoreArchiveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            archive(memoryStoreId, params, RequestOptions.none())

        /** @see archive */
        fun archive(
            params: BedrockMemoryStoreArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>>

        /** @see archive */
        fun archive(
            params: BedrockMemoryStoreArchiveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            archive(params, RequestOptions.none())

        /** @see archive */
        fun archive(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> =
            archive(memoryStoreId, BedrockMemoryStoreArchiveParams.none(), requestOptions)
    }
}

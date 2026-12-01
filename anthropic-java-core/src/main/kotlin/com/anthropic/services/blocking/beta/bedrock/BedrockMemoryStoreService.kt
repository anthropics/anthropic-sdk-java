package com.anthropic.services.blocking.beta.bedrock

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreArchiveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreCreateParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListPage
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreUpdateParams
import com.anthropic.models.beta.bedrock.memorystores.BetaManagedAgentsBedrockMemoryStore
import com.anthropic.models.beta.memorystores.BetaManagedAgentsDeletedMemoryStore
import com.anthropic.services.blocking.beta.bedrock.memorystores.BedrockMemoryService
import com.anthropic.services.blocking.beta.bedrock.memorystores.BedrockMemoryVersionService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface BedrockMemoryStoreService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockMemoryStoreService

    fun memories(): BedrockMemoryService

    fun memoryVersions(): BedrockMemoryVersionService

    /** Create a Memory Store */
    fun create(params: BedrockMemoryStoreCreateParams): BetaManagedAgentsBedrockMemoryStore =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BedrockMemoryStoreCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryStore

    /** Retrieve a Memory Store */
    fun retrieve(memoryStoreId: String): BetaManagedAgentsBedrockMemoryStore =
        retrieve(memoryStoreId, BedrockMemoryStoreRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        memoryStoreId: String,
        params: BedrockMemoryStoreRetrieveParams = BedrockMemoryStoreRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryStore =
        retrieve(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        memoryStoreId: String,
        params: BedrockMemoryStoreRetrieveParams = BedrockMemoryStoreRetrieveParams.none(),
    ): BetaManagedAgentsBedrockMemoryStore = retrieve(memoryStoreId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryStoreRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryStore

    /** @see retrieve */
    fun retrieve(params: BedrockMemoryStoreRetrieveParams): BetaManagedAgentsBedrockMemoryStore =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryStore =
        retrieve(memoryStoreId, BedrockMemoryStoreRetrieveParams.none(), requestOptions)

    /** Update a Memory Store */
    fun update(memoryStoreId: String): BetaManagedAgentsBedrockMemoryStore =
        update(memoryStoreId, BedrockMemoryStoreUpdateParams.none())

    /** @see update */
    fun update(
        memoryStoreId: String,
        params: BedrockMemoryStoreUpdateParams = BedrockMemoryStoreUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryStore =
        update(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see update */
    fun update(
        memoryStoreId: String,
        params: BedrockMemoryStoreUpdateParams = BedrockMemoryStoreUpdateParams.none(),
    ): BetaManagedAgentsBedrockMemoryStore = update(memoryStoreId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BedrockMemoryStoreUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryStore

    /** @see update */
    fun update(params: BedrockMemoryStoreUpdateParams): BetaManagedAgentsBedrockMemoryStore =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryStore =
        update(memoryStoreId, BedrockMemoryStoreUpdateParams.none(), requestOptions)

    /** List Memory Stores */
    fun list(): BedrockMemoryStoreListPage = list(BedrockMemoryStoreListParams.none())

    /** @see list */
    fun list(
        params: BedrockMemoryStoreListParams = BedrockMemoryStoreListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockMemoryStoreListPage

    /** @see list */
    fun list(
        params: BedrockMemoryStoreListParams = BedrockMemoryStoreListParams.none()
    ): BedrockMemoryStoreListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): BedrockMemoryStoreListPage =
        list(BedrockMemoryStoreListParams.none(), requestOptions)

    /** Delete a Memory Store */
    fun delete(memoryStoreId: String): BetaManagedAgentsDeletedMemoryStore =
        delete(memoryStoreId, BedrockMemoryStoreDeleteParams.none())

    /** @see delete */
    fun delete(
        memoryStoreId: String,
        params: BedrockMemoryStoreDeleteParams = BedrockMemoryStoreDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsDeletedMemoryStore =
        delete(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see delete */
    fun delete(
        memoryStoreId: String,
        params: BedrockMemoryStoreDeleteParams = BedrockMemoryStoreDeleteParams.none(),
    ): BetaManagedAgentsDeletedMemoryStore = delete(memoryStoreId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: BedrockMemoryStoreDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsDeletedMemoryStore

    /** @see delete */
    fun delete(params: BedrockMemoryStoreDeleteParams): BetaManagedAgentsDeletedMemoryStore =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeletedMemoryStore =
        delete(memoryStoreId, BedrockMemoryStoreDeleteParams.none(), requestOptions)

    /** Archive a Memory Store */
    fun archive(memoryStoreId: String): BetaManagedAgentsBedrockMemoryStore =
        archive(memoryStoreId, BedrockMemoryStoreArchiveParams.none())

    /** @see archive */
    fun archive(
        memoryStoreId: String,
        params: BedrockMemoryStoreArchiveParams = BedrockMemoryStoreArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryStore =
        archive(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see archive */
    fun archive(
        memoryStoreId: String,
        params: BedrockMemoryStoreArchiveParams = BedrockMemoryStoreArchiveParams.none(),
    ): BetaManagedAgentsBedrockMemoryStore = archive(memoryStoreId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: BedrockMemoryStoreArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryStore

    /** @see archive */
    fun archive(params: BedrockMemoryStoreArchiveParams): BetaManagedAgentsBedrockMemoryStore =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(
        memoryStoreId: String,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryStore =
        archive(memoryStoreId, BedrockMemoryStoreArchiveParams.none(), requestOptions)

    /**
     * A view of [BedrockMemoryStoreService] that provides access to raw HTTP responses for each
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
        ): BedrockMemoryStoreService.WithRawResponse

        fun memories(): BedrockMemoryService.WithRawResponse

        fun memoryVersions(): BedrockMemoryVersionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/memory_stores`, but is otherwise the same as
         * [BedrockMemoryStoreService.create].
         */
        @MustBeClosed
        fun create(
            params: BedrockMemoryStoreCreateParams
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: BedrockMemoryStoreCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>

        /**
         * Returns a raw HTTP response for `get /v1/memory_stores/{memory_store_id}`, but is
         * otherwise the same as [BedrockMemoryStoreService.retrieve].
         */
        @MustBeClosed
        fun retrieve(memoryStoreId: String): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            retrieve(memoryStoreId, BedrockMemoryStoreRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            memoryStoreId: String,
            params: BedrockMemoryStoreRetrieveParams = BedrockMemoryStoreRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            retrieve(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            memoryStoreId: String,
            params: BedrockMemoryStoreRetrieveParams = BedrockMemoryStoreRetrieveParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            retrieve(memoryStoreId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockMemoryStoreRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockMemoryStoreRetrieveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            retrieve(memoryStoreId, BedrockMemoryStoreRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/memory_stores/{memory_store_id}`, but is
         * otherwise the same as [BedrockMemoryStoreService.update].
         */
        @MustBeClosed
        fun update(memoryStoreId: String): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            update(memoryStoreId, BedrockMemoryStoreUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            memoryStoreId: String,
            params: BedrockMemoryStoreUpdateParams = BedrockMemoryStoreUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            update(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            memoryStoreId: String,
            params: BedrockMemoryStoreUpdateParams = BedrockMemoryStoreUpdateParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            update(memoryStoreId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: BedrockMemoryStoreUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>

        /** @see update */
        @MustBeClosed
        fun update(
            params: BedrockMemoryStoreUpdateParams
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            update(memoryStoreId, BedrockMemoryStoreUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/memory_stores`, but is otherwise the same as
         * [BedrockMemoryStoreService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<BedrockMemoryStoreListPage> =
            list(BedrockMemoryStoreListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockMemoryStoreListParams = BedrockMemoryStoreListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockMemoryStoreListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockMemoryStoreListParams = BedrockMemoryStoreListParams.none()
        ): HttpResponseFor<BedrockMemoryStoreListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<BedrockMemoryStoreListPage> =
            list(BedrockMemoryStoreListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /v1/memory_stores/{memory_store_id}`, but is
         * otherwise the same as [BedrockMemoryStoreService.delete].
         */
        @MustBeClosed
        fun delete(memoryStoreId: String): HttpResponseFor<BetaManagedAgentsDeletedMemoryStore> =
            delete(memoryStoreId, BedrockMemoryStoreDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            memoryStoreId: String,
            params: BedrockMemoryStoreDeleteParams = BedrockMemoryStoreDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsDeletedMemoryStore> =
            delete(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            memoryStoreId: String,
            params: BedrockMemoryStoreDeleteParams = BedrockMemoryStoreDeleteParams.none(),
        ): HttpResponseFor<BetaManagedAgentsDeletedMemoryStore> =
            delete(memoryStoreId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: BedrockMemoryStoreDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: BedrockMemoryStoreDeleteParams
        ): HttpResponseFor<BetaManagedAgentsDeletedMemoryStore> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeletedMemoryStore> =
            delete(memoryStoreId, BedrockMemoryStoreDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/memory_stores/{memory_store_id}/archive`, but
         * is otherwise the same as [BedrockMemoryStoreService.archive].
         */
        @MustBeClosed
        fun archive(memoryStoreId: String): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            archive(memoryStoreId, BedrockMemoryStoreArchiveParams.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            memoryStoreId: String,
            params: BedrockMemoryStoreArchiveParams = BedrockMemoryStoreArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            archive(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see archive */
        @MustBeClosed
        fun archive(
            memoryStoreId: String,
            params: BedrockMemoryStoreArchiveParams = BedrockMemoryStoreArchiveParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            archive(memoryStoreId, params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: BedrockMemoryStoreArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: BedrockMemoryStoreArchiveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            archive(params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            archive(memoryStoreId, BedrockMemoryStoreArchiveParams.none(), requestOptions)
    }
}

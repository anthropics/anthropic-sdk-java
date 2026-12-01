package com.anthropic.services.blocking.beta.bedrock.memorystores

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionListPage
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionListParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRedactParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BetaManagedAgentsBedrockMemoryVersion
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface BedrockMemoryVersionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockMemoryVersionService

    /** Retrieve a Memory Version */
    fun retrieve(
        memoryVersionId: String,
        params: BedrockMemoryVersionRetrieveParams,
    ): BetaManagedAgentsBedrockMemoryVersion =
        retrieve(memoryVersionId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        memoryVersionId: String,
        params: BedrockMemoryVersionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryVersion =
        retrieve(params.toBuilder().memoryVersionId(memoryVersionId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryVersionRetrieveParams
    ): BetaManagedAgentsBedrockMemoryVersion = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockMemoryVersionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryVersion

    /** List Memory Versions */
    fun list(memoryStoreId: String): BedrockMemoryVersionListPage =
        list(memoryStoreId, BedrockMemoryVersionListParams.none())

    /** @see list */
    fun list(
        memoryStoreId: String,
        params: BedrockMemoryVersionListParams = BedrockMemoryVersionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockMemoryVersionListPage =
        list(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

    /** @see list */
    fun list(
        memoryStoreId: String,
        params: BedrockMemoryVersionListParams = BedrockMemoryVersionListParams.none(),
    ): BedrockMemoryVersionListPage = list(memoryStoreId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockMemoryVersionListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockMemoryVersionListPage

    /** @see list */
    fun list(params: BedrockMemoryVersionListParams): BedrockMemoryVersionListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(memoryStoreId: String, requestOptions: RequestOptions): BedrockMemoryVersionListPage =
        list(memoryStoreId, BedrockMemoryVersionListParams.none(), requestOptions)

    /** Redact a Memory Version */
    fun redact(
        memoryVersionId: String,
        params: BedrockMemoryVersionRedactParams,
    ): BetaManagedAgentsBedrockMemoryVersion =
        redact(memoryVersionId, params, RequestOptions.none())

    /** @see redact */
    fun redact(
        memoryVersionId: String,
        params: BedrockMemoryVersionRedactParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryVersion =
        redact(params.toBuilder().memoryVersionId(memoryVersionId).build(), requestOptions)

    /** @see redact */
    fun redact(params: BedrockMemoryVersionRedactParams): BetaManagedAgentsBedrockMemoryVersion =
        redact(params, RequestOptions.none())

    /** @see redact */
    fun redact(
        params: BedrockMemoryVersionRedactParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockMemoryVersion

    /**
     * A view of [BedrockMemoryVersionService] that provides access to raw HTTP responses for each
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
        ): BedrockMemoryVersionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/memory_stores/{memory_store_id}/memory_versions/{memory_version_id}`, but is
         * otherwise the same as [BedrockMemoryVersionService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            memoryVersionId: String,
            params: BedrockMemoryVersionRetrieveParams,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion> =
            retrieve(memoryVersionId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            memoryVersionId: String,
            params: BedrockMemoryVersionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion> =
            retrieve(params.toBuilder().memoryVersionId(memoryVersionId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockMemoryVersionRetrieveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockMemoryVersionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>

        /**
         * Returns a raw HTTP response for `get
         * /v1/memory_stores/{memory_store_id}/memory_versions`, but is otherwise the same as
         * [BedrockMemoryVersionService.list].
         */
        @MustBeClosed
        fun list(memoryStoreId: String): HttpResponseFor<BedrockMemoryVersionListPage> =
            list(memoryStoreId, BedrockMemoryVersionListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            memoryStoreId: String,
            params: BedrockMemoryVersionListParams = BedrockMemoryVersionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockMemoryVersionListPage> =
            list(params.toBuilder().memoryStoreId(memoryStoreId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            memoryStoreId: String,
            params: BedrockMemoryVersionListParams = BedrockMemoryVersionListParams.none(),
        ): HttpResponseFor<BedrockMemoryVersionListPage> =
            list(memoryStoreId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockMemoryVersionListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockMemoryVersionListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockMemoryVersionListParams
        ): HttpResponseFor<BedrockMemoryVersionListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            memoryStoreId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockMemoryVersionListPage> =
            list(memoryStoreId, BedrockMemoryVersionListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/memory_stores/{memory_store_id}/memory_versions/{memory_version_id}/redact`, but is
         * otherwise the same as [BedrockMemoryVersionService.redact].
         */
        @MustBeClosed
        fun redact(
            memoryVersionId: String,
            params: BedrockMemoryVersionRedactParams,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion> =
            redact(memoryVersionId, params, RequestOptions.none())

        /** @see redact */
        @MustBeClosed
        fun redact(
            memoryVersionId: String,
            params: BedrockMemoryVersionRedactParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion> =
            redact(params.toBuilder().memoryVersionId(memoryVersionId).build(), requestOptions)

        /** @see redact */
        @MustBeClosed
        fun redact(
            params: BedrockMemoryVersionRedactParams
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion> =
            redact(params, RequestOptions.none())

        /** @see redact */
        @MustBeClosed
        fun redact(
            params: BedrockMemoryVersionRedactParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion>
    }
}

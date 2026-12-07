package com.anthropic.services.async

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.HttpCallAsync
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.json
import com.anthropic.core.http.multipartFormData
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.opentelemetry.traceRawApiCallAsync
import com.anthropic.core.prepareAsync
import com.anthropic.models.files.DeletedFile
import com.anthropic.models.files.FileDeleteParams
import com.anthropic.models.files.FileDownloadParams
import com.anthropic.models.files.FileListPageAsync
import com.anthropic.models.files.FileListPageResponse
import com.anthropic.models.files.FileListParams
import com.anthropic.models.files.FileMetadata
import com.anthropic.models.files.FileRetrieveMetadataParams
import com.anthropic.models.files.FileUploadParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class FileServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    FileServiceAsync {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): FileServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): FileServiceAsync =
        FileServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: FileListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<FileListPageAsync> =
        // get /v1/files
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: FileDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DeletedFile> =
        // delete /v1/files/{file_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun download(
        params: FileDownloadParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> =
        // get /v1/files/{file_id}/content
        withRawResponse().download(params, requestOptions)

    override fun retrieveMetadata(
        params: FileRetrieveMetadataParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<FileMetadata> =
        // get /v1/files/{file_id}
        withRawResponse.retrieveMetadataCall(params, requestOptions).read()

    override fun upload(
        params: FileUploadParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<FileMetadata> =
        // post /v1/files
        withRawResponse.uploadCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        FileServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): FileServiceAsync.WithRawResponse =
            FileServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<FileListPageResponse> =
            jsonHandler<FileListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: FileListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FileListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: FileListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<FileListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "files")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { listHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .let {
                            FileListPageAsync.builder()
                                .service(FileServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<DeletedFile> =
            jsonHandler<DeletedFile>(clientOptions.jsonMapper)

        override fun delete(
            params: FileDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DeletedFile>> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: FileDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<DeletedFile> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("fileId", params.fileId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "files")
                    .addPathParam("fileId", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { deleteHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        override fun download(
            params: FileDownloadParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("fileId", params.fileId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "files")
                    .addPathParam("fileId", params._pathParam(0))
                    .addPathSegments("content")
                    .putHeader("Accept", "application/binary")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return traceRawApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response -> errorHandler.handle(response) }
            }
        }

        private val retrieveMetadataHandler: Handler<FileMetadata> =
            jsonHandler<FileMetadata>(clientOptions.jsonMapper)

        override fun retrieveMetadata(
            params: FileRetrieveMetadataParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FileMetadata>> =
            retrieveMetadataCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveMetadataCall(
            params: FileRetrieveMetadataParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<FileMetadata> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("fileId", params.fileId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "files")
                    .addPathParam("fileId", params._pathParam(0))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { retrieveMetadataHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val uploadHandler: Handler<FileMetadata> =
            jsonHandler<FileMetadata>(clientOptions.jsonMapper)

        override fun upload(
            params: FileUploadParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FileMetadata>> =
            uploadCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun uploadCall(
            params: FileUploadParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<FileMetadata> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "files")
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { uploadHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also { client.recordCreatedId("anthropic.file.id", it._id()) }
                }
            }
        }
    }
}

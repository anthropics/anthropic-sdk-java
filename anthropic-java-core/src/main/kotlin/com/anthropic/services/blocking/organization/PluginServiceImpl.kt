package com.anthropic.services.blocking.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.HttpCall
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.json
import com.anthropic.core.http.multipartFormData
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepare
import com.anthropic.models.organization.plugins.DeletedPlugin
import com.anthropic.models.organization.plugins.Plugin
import com.anthropic.models.organization.plugins.PluginCreateParams
import com.anthropic.models.organization.plugins.PluginDeleteParams
import com.anthropic.models.organization.plugins.PluginListPage
import com.anthropic.models.organization.plugins.PluginListPageResponse
import com.anthropic.models.organization.plugins.PluginListParams
import com.anthropic.models.organization.plugins.PluginRetrieveParams
import com.anthropic.models.organization.plugins.PluginUpdateParams
import com.anthropic.services.blocking.organization.plugins.InstallationSettingService
import com.anthropic.services.blocking.organization.plugins.InstallationSettingServiceImpl
import com.anthropic.services.blocking.organization.plugins.ShareService
import com.anthropic.services.blocking.organization.plugins.ShareServiceImpl
import com.anthropic.services.blocking.organization.plugins.VersionService
import com.anthropic.services.blocking.organization.plugins.VersionServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class PluginServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    PluginService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val versions: VersionService by lazy { VersionServiceImpl(clientOptions) }

    private val installationSettings: InstallationSettingService by lazy {
        InstallationSettingServiceImpl(clientOptions)
    }

    private val shares: ShareService by lazy { ShareServiceImpl(clientOptions) }

    override fun withRawResponse(): PluginService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): PluginService =
        PluginServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun versions(): VersionService = versions

    override fun installationSettings(): InstallationSettingService = installationSettings

    override fun shares(): ShareService = shares

    override fun create(params: PluginCreateParams, requestOptions: RequestOptions): Plugin =
        // post /v1/organizations/plugins
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(params: PluginRetrieveParams, requestOptions: RequestOptions): Plugin =
        // get /v1/organizations/plugins/{plugin_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(params: PluginUpdateParams, requestOptions: RequestOptions): Plugin =
        // post /v1/organizations/plugins/{plugin_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(params: PluginListParams, requestOptions: RequestOptions): PluginListPage =
        // get /v1/organizations/plugins
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(params: PluginDeleteParams, requestOptions: RequestOptions): DeletedPlugin =
        // delete /v1/organizations/plugins/{plugin_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        PluginService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val versions: VersionService.WithRawResponse by lazy {
            VersionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val installationSettings: InstallationSettingService.WithRawResponse by lazy {
            InstallationSettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val shares: ShareService.WithRawResponse by lazy {
            ShareServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): PluginService.WithRawResponse =
            PluginServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun versions(): VersionService.WithRawResponse = versions

        override fun installationSettings(): InstallationSettingService.WithRawResponse =
            installationSettings

        override fun shares(): ShareService.WithRawResponse = shares

        private val createHandler: Handler<Plugin> = jsonHandler<Plugin>(clientOptions.jsonMapper)

        override fun create(
            params: PluginCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Plugin> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: PluginCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<Plugin> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugins")
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { createHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also {
                            client.recordCreatedId("anthropic.organization.plugin.id", it._id())
                        }
                }
            }
        }

        private val retrieveHandler: Handler<Plugin> = jsonHandler<Plugin>(clientOptions.jsonMapper)

        override fun retrieve(
            params: PluginRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Plugin> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: PluginRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<Plugin> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("pluginId", params.pluginId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugins")
                    .addPathParam("pluginId", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { retrieveHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val updateHandler: Handler<Plugin> = jsonHandler<Plugin>(clientOptions.jsonMapper)

        override fun update(
            params: PluginUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Plugin> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: PluginUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<Plugin> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("pluginId", params.pluginId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugins")
                    .addPathParam("pluginId", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { updateHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val listHandler: Handler<PluginListPageResponse> =
            jsonHandler<PluginListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: PluginListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PluginListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: PluginListParams,
            requestOptions: RequestOptions,
        ): HttpCall<PluginListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugins")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { listHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .let {
                            PluginListPage.builder()
                                .service(PluginServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<DeletedPlugin> =
            jsonHandler<DeletedPlugin>(clientOptions.jsonMapper)

        override fun delete(
            params: PluginDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DeletedPlugin> = deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: PluginDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCall<DeletedPlugin> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("pluginId", params.pluginId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugins")
                    .addPathParam("pluginId", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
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
    }
}

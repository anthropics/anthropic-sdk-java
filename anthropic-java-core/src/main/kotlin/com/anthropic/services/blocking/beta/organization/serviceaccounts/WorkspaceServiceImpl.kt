package com.anthropic.services.blocking.beta.organization.serviceaccounts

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
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepare
import com.anthropic.models.beta.organization.serviceaccounts.BetaServiceAccountWorkspaceMember
import com.anthropic.models.beta.organization.serviceaccounts.workspaces.WorkspaceAddParams
import com.anthropic.models.beta.organization.serviceaccounts.workspaces.WorkspaceListPage
import com.anthropic.models.beta.organization.serviceaccounts.workspaces.WorkspaceListPageResponse
import com.anthropic.models.beta.organization.serviceaccounts.workspaces.WorkspaceListParams
import com.anthropic.models.beta.organization.serviceaccounts.workspaces.WorkspaceRemoveParams
import com.anthropic.models.beta.organization.serviceaccounts.workspaces.WorkspaceRemoveResponse
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class WorkspaceServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    WorkspaceService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): WorkspaceService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): WorkspaceService =
        WorkspaceServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: WorkspaceListParams,
        requestOptions: RequestOptions,
    ): WorkspaceListPage =
        // get /v1/organizations/service_accounts/{service_account_id}/workspaces
        withRawResponse.listCall(params, requestOptions).read()

    override fun add(
        params: WorkspaceAddParams,
        requestOptions: RequestOptions,
    ): BetaServiceAccountWorkspaceMember =
        // post /v1/organizations/service_accounts/{service_account_id}/workspaces
        withRawResponse.addCall(params, requestOptions).read()

    override fun remove(
        params: WorkspaceRemoveParams,
        requestOptions: RequestOptions,
    ): WorkspaceRemoveResponse =
        // delete /v1/organizations/service_accounts/{service_account_id}/workspaces/{workspace_id}
        withRawResponse.removeCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        WorkspaceService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WorkspaceService.WithRawResponse =
            WorkspaceServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<WorkspaceListPageResponse> =
            jsonHandler<WorkspaceListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: WorkspaceListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<WorkspaceListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: WorkspaceListParams,
            requestOptions: RequestOptions,
        ): HttpCall<WorkspaceListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("serviceAccountId", params.serviceAccountId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "service_accounts")
                    .addPathParam("serviceAccountId", params._pathParam(0))
                    .addPathSegments("workspaces")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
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
                            WorkspaceListPage.builder()
                                .service(WorkspaceServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val addHandler: Handler<BetaServiceAccountWorkspaceMember> =
            jsonHandler<BetaServiceAccountWorkspaceMember>(clientOptions.jsonMapper)

        override fun add(
            params: WorkspaceAddParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaServiceAccountWorkspaceMember> =
            addCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun addCall(
            params: WorkspaceAddParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaServiceAccountWorkspaceMember> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("serviceAccountId", params.serviceAccountId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "service_accounts")
                    .addPathParam("serviceAccountId", params._pathParam(0))
                    .addPathSegments("workspaces")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { addHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also {
                            client.recordCreatedId(
                                "anthropic.organization.service_account.workspace.id",
                                it._workspaceId(),
                            )
                        }
                }
            }
        }

        private val removeHandler: Handler<WorkspaceRemoveResponse> =
            jsonHandler<WorkspaceRemoveResponse>(clientOptions.jsonMapper)

        override fun remove(
            params: WorkspaceRemoveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<WorkspaceRemoveResponse> = removeCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun removeCall(
            params: WorkspaceRemoveParams,
            requestOptions: RequestOptions,
        ): HttpCall<WorkspaceRemoveResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workspaceId", params.workspaceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "service_accounts")
                    .addPathParam("serviceAccountId", params._pathParam(0))
                    .addPathSegments("workspaces")
                    .addPathParam("workspaceId", params._pathParam(1))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { removeHandler.handle(it) }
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

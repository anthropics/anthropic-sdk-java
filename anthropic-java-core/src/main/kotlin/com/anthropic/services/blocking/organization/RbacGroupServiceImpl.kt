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
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepare
import com.anthropic.models.organization.rbacgroups.DeletedRbacGroup
import com.anthropic.models.organization.rbacgroups.RbacGroup
import com.anthropic.models.organization.rbacgroups.RbacGroupCreateParams
import com.anthropic.models.organization.rbacgroups.RbacGroupDeleteParams
import com.anthropic.models.organization.rbacgroups.RbacGroupListPage
import com.anthropic.models.organization.rbacgroups.RbacGroupListPageResponse
import com.anthropic.models.organization.rbacgroups.RbacGroupListParams
import com.anthropic.models.organization.rbacgroups.RbacGroupRetrieveParams
import com.anthropic.models.organization.rbacgroups.RbacGroupUpdateParams
import com.anthropic.services.blocking.organization.rbacgroups.MemberService
import com.anthropic.services.blocking.organization.rbacgroups.MemberServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class RbacGroupServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    RbacGroupService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val members: MemberService by lazy { MemberServiceImpl(clientOptions) }

    override fun withRawResponse(): RbacGroupService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): RbacGroupService =
        RbacGroupServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun members(): MemberService = members

    override fun create(params: RbacGroupCreateParams, requestOptions: RequestOptions): RbacGroup =
        // post /v1/organizations/rbac_groups
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: RbacGroupRetrieveParams,
        requestOptions: RequestOptions,
    ): RbacGroup =
        // get /v1/organizations/rbac_groups/{rbac_group_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(params: RbacGroupUpdateParams, requestOptions: RequestOptions): RbacGroup =
        // post /v1/organizations/rbac_groups/{rbac_group_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: RbacGroupListParams,
        requestOptions: RequestOptions,
    ): RbacGroupListPage =
        // get /v1/organizations/rbac_groups
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: RbacGroupDeleteParams,
        requestOptions: RequestOptions,
    ): DeletedRbacGroup =
        // delete /v1/organizations/rbac_groups/{rbac_group_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        RbacGroupService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val members: MemberService.WithRawResponse by lazy {
            MemberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RbacGroupService.WithRawResponse =
            RbacGroupServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun members(): MemberService.WithRawResponse = members

        private val createHandler: Handler<RbacGroup> =
            jsonHandler<RbacGroup>(clientOptions.jsonMapper)

        override fun create(
            params: RbacGroupCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RbacGroup> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: RbacGroupCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<RbacGroup> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "rbac_groups")
                    .body(json(clientOptions.jsonMapper, params._body()))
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
                            client.recordCreatedId("anthropic.organization.rbac_group.id", it._id())
                        }
                }
            }
        }

        private val retrieveHandler: Handler<RbacGroup> =
            jsonHandler<RbacGroup>(clientOptions.jsonMapper)

        override fun retrieve(
            params: RbacGroupRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RbacGroup> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: RbacGroupRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<RbacGroup> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("rbacGroupId", params.rbacGroupId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "rbac_groups")
                    .addPathParam("rbacGroupId", params._pathParam(0))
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

        private val updateHandler: Handler<RbacGroup> =
            jsonHandler<RbacGroup>(clientOptions.jsonMapper)

        override fun update(
            params: RbacGroupUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RbacGroup> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: RbacGroupUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<RbacGroup> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("rbacGroupId", params.rbacGroupId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "rbac_groups")
                    .addPathParam("rbacGroupId", params._pathParam(0))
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

        private val listHandler: Handler<RbacGroupListPageResponse> =
            jsonHandler<RbacGroupListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: RbacGroupListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RbacGroupListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: RbacGroupListParams,
            requestOptions: RequestOptions,
        ): HttpCall<RbacGroupListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "rbac_groups")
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
                            RbacGroupListPage.builder()
                                .service(RbacGroupServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<DeletedRbacGroup> =
            jsonHandler<DeletedRbacGroup>(clientOptions.jsonMapper)

        override fun delete(
            params: RbacGroupDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DeletedRbacGroup> = deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: RbacGroupDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCall<DeletedRbacGroup> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("rbacGroupId", params.rbacGroupId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "rbac_groups")
                    .addPathParam("rbacGroupId", params._pathParam(0))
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

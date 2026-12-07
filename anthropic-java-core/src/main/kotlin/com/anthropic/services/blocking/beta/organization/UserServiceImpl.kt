package com.anthropic.services.blocking.beta.organization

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
import com.anthropic.models.beta.organization.users.BetaOrganizationUser
import com.anthropic.models.beta.organization.users.UserListPage
import com.anthropic.models.beta.organization.users.UserListPageResponse
import com.anthropic.models.beta.organization.users.UserListParams
import com.anthropic.models.beta.organization.users.UserRemoveParams
import com.anthropic.models.beta.organization.users.UserRemoveResponse
import com.anthropic.models.beta.organization.users.UserRetrieveParams
import com.anthropic.models.beta.organization.users.UserSignOutParams
import com.anthropic.models.beta.organization.users.UserUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class UserServiceImpl internal constructor(private val clientOptions: ClientOptions) : UserService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): UserService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserService =
        UserServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: UserRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaOrganizationUser =
        // get /v1/organizations/users/{user_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: UserUpdateParams,
        requestOptions: RequestOptions,
    ): BetaOrganizationUser =
        // post /v1/organizations/users/{user_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(params: UserListParams, requestOptions: RequestOptions): UserListPage =
        // get /v1/organizations/users
        withRawResponse.listCall(params, requestOptions).read()

    override fun remove(
        params: UserRemoveParams,
        requestOptions: RequestOptions,
    ): UserRemoveResponse =
        // delete /v1/organizations/users/{user_id}
        withRawResponse.removeCall(params, requestOptions).read()

    override fun signOut(
        params: UserSignOutParams,
        requestOptions: RequestOptions,
    ): BetaOrganizationUser =
        // post /v1/organizations/users/{user_id}/sign_out
        withRawResponse.signOutCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        UserService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): UserService.WithRawResponse =
            UserServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaOrganizationUser> =
            jsonHandler<BetaOrganizationUser>(clientOptions.jsonMapper)

        override fun retrieve(
            params: UserRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaOrganizationUser> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: UserRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaOrganizationUser> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userId", params.userId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "users")
                    .addPathParam("userId", params._pathParam(0))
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
                        .use { retrieveHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val updateHandler: Handler<BetaOrganizationUser> =
            jsonHandler<BetaOrganizationUser>(clientOptions.jsonMapper)

        override fun update(
            params: UserUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaOrganizationUser> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: UserUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaOrganizationUser> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userId", params.userId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "users")
                    .addPathParam("userId", params._pathParam(0))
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
                        .use { updateHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val listHandler: Handler<UserListPageResponse> =
            jsonHandler<UserListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: UserListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: UserListParams,
            requestOptions: RequestOptions,
        ): HttpCall<UserListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "users")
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
                            UserListPage.builder()
                                .service(UserServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val removeHandler: Handler<UserRemoveResponse> =
            jsonHandler<UserRemoveResponse>(clientOptions.jsonMapper)

        override fun remove(
            params: UserRemoveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserRemoveResponse> = removeCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun removeCall(
            params: UserRemoveParams,
            requestOptions: RequestOptions,
        ): HttpCall<UserRemoveResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userId", params.userId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "users")
                    .addPathParam("userId", params._pathParam(0))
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

        private val signOutHandler: Handler<BetaOrganizationUser> =
            jsonHandler<BetaOrganizationUser>(clientOptions.jsonMapper)

        override fun signOut(
            params: UserSignOutParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaOrganizationUser> = signOutCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun signOutCall(
            params: UserSignOutParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaOrganizationUser> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userId", params.userId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "users")
                    .addPathParam("userId", params._pathParam(0))
                    .addPathSegments("sign_out")
                    .replaceHeaders("anthropic-beta", "admin-user-sign-out-2026-10-08")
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
                        .use { signOutHandler.handle(it) }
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

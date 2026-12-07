package com.anthropic.services.async.beta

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
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.beta.userprofiles.BetaDeletedUserProfile
import com.anthropic.models.beta.userprofiles.BetaUserProfile
import com.anthropic.models.beta.userprofiles.BetaUserProfileEnrollmentUrl
import com.anthropic.models.beta.userprofiles.UserProfileCreateEnrollmentUrlParams
import com.anthropic.models.beta.userprofiles.UserProfileCreateParams
import com.anthropic.models.beta.userprofiles.UserProfileDeleteParams
import com.anthropic.models.beta.userprofiles.UserProfileListPageAsync
import com.anthropic.models.beta.userprofiles.UserProfileListPageResponse
import com.anthropic.models.beta.userprofiles.UserProfileListParams
import com.anthropic.models.beta.userprofiles.UserProfileRetrieveParams
import com.anthropic.models.beta.userprofiles.UserProfileUpdateParams
import com.anthropic.services.async.beta.userprofiles.ActionUrlServiceAsync
import com.anthropic.services.async.beta.userprofiles.ActionUrlServiceAsyncImpl
import com.anthropic.services.async.beta.userprofiles.EligibilityListServiceAsync
import com.anthropic.services.async.beta.userprofiles.EligibilityListServiceAsyncImpl
import com.anthropic.services.async.beta.userprofiles.ProviderServiceAsync
import com.anthropic.services.async.beta.userprofiles.ProviderServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/**
 * Register the end customers that your platform serves, so each request can name who it's for. To
 * get started, see the
 * [User profiles guide](https://platform.claude.com/docs/en/manage-claude/user-profiles).
 */
class UserProfileServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    UserProfileServiceAsync {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val actionUrls: ActionUrlServiceAsync by lazy {
        ActionUrlServiceAsyncImpl(clientOptions)
    }

    private val eligibilityLists: EligibilityListServiceAsync by lazy {
        EligibilityListServiceAsyncImpl(clientOptions)
    }

    private val providers: ProviderServiceAsync by lazy { ProviderServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): UserProfileServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserProfileServiceAsync =
        UserProfileServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun actionUrls(): ActionUrlServiceAsync = actionUrls

    override fun eligibilityLists(): EligibilityListServiceAsync = eligibilityLists

    override fun providers(): ProviderServiceAsync = providers

    override fun create(
        params: UserProfileCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaUserProfile> =
        // post /v1/user_profiles
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: UserProfileRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaUserProfile> =
        // get /v1/user_profiles/{user_profile_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: UserProfileUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaUserProfile> =
        // post /v1/user_profiles/{user_profile_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: UserProfileListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UserProfileListPageAsync> =
        // get /v1/user_profiles
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: UserProfileDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaDeletedUserProfile> =
        // delete /v1/user_profiles/{user_profile_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun createEnrollmentUrl(
        params: UserProfileCreateEnrollmentUrlParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaUserProfileEnrollmentUrl> =
        // post /v1/user_profiles/{user_profile_id}/enrollment_url
        withRawResponse.createEnrollmentUrlCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        UserProfileServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val actionUrls: ActionUrlServiceAsync.WithRawResponse by lazy {
            ActionUrlServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val eligibilityLists: EligibilityListServiceAsync.WithRawResponse by lazy {
            EligibilityListServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val providers: ProviderServiceAsync.WithRawResponse by lazy {
            ProviderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): UserProfileServiceAsync.WithRawResponse =
            UserProfileServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun actionUrls(): ActionUrlServiceAsync.WithRawResponse = actionUrls

        override fun eligibilityLists(): EligibilityListServiceAsync.WithRawResponse =
            eligibilityLists

        override fun providers(): ProviderServiceAsync.WithRawResponse = providers

        private val createHandler: Handler<BetaUserProfile> =
            jsonHandler<BetaUserProfile>(clientOptions.jsonMapper)

        override fun create(
            params: UserProfileCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaUserProfile>> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: UserProfileCreateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaUserProfile> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { createHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also { client.recordCreatedId("anthropic.user_profile.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaUserProfile> =
            jsonHandler<BetaUserProfile>(clientOptions.jsonMapper)

        override fun retrieve(
            params: UserProfileRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaUserProfile>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: UserProfileRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaUserProfile> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userProfileId", params.userProfileId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles")
                    .addPathParam("userProfileId", params._pathParam(0))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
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

        private val updateHandler: Handler<BetaUserProfile> =
            jsonHandler<BetaUserProfile>(clientOptions.jsonMapper)

        override fun update(
            params: UserProfileUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaUserProfile>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: UserProfileUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaUserProfile> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userProfileId", params.userProfileId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles")
                    .addPathParam("userProfileId", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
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

        private val listHandler: Handler<UserProfileListPageResponse> =
            jsonHandler<UserProfileListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: UserProfileListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UserProfileListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: UserProfileListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<UserProfileListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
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
                            UserProfileListPageAsync.builder()
                                .service(UserProfileServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<BetaDeletedUserProfile> =
            jsonHandler<BetaDeletedUserProfile>(clientOptions.jsonMapper)

        override fun delete(
            params: UserProfileDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaDeletedUserProfile>> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: UserProfileDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaDeletedUserProfile> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userProfileId", params.userProfileId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles")
                    .addPathParam("userProfileId", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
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

        private val createEnrollmentUrlHandler: Handler<BetaUserProfileEnrollmentUrl> =
            jsonHandler<BetaUserProfileEnrollmentUrl>(clientOptions.jsonMapper)

        override fun createEnrollmentUrl(
            params: UserProfileCreateEnrollmentUrlParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaUserProfileEnrollmentUrl>> =
            createEnrollmentUrlCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createEnrollmentUrlCall(
            params: UserProfileCreateEnrollmentUrlParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaUserProfileEnrollmentUrl> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userProfileId", params.userProfileId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles")
                    .addPathParam("userProfileId", params._pathParam(0))
                    .addPathSegments("enrollment_url")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { createEnrollmentUrlHandler.handle(it) }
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

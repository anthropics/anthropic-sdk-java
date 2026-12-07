package com.anthropic.services.blocking.beta

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.json
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.traceApiCall
import com.anthropic.core.prepare
import com.anthropic.models.beta.userprofiles.BetaDeletedUserProfile
import com.anthropic.models.beta.userprofiles.BetaUserProfile
import com.anthropic.models.beta.userprofiles.BetaUserProfileEnrollmentUrl
import com.anthropic.models.beta.userprofiles.UserProfileCreateEnrollmentUrlParams
import com.anthropic.models.beta.userprofiles.UserProfileCreateParams
import com.anthropic.models.beta.userprofiles.UserProfileDeleteParams
import com.anthropic.models.beta.userprofiles.UserProfileListPage
import com.anthropic.models.beta.userprofiles.UserProfileListPageResponse
import com.anthropic.models.beta.userprofiles.UserProfileListParams
import com.anthropic.models.beta.userprofiles.UserProfileRetrieveParams
import com.anthropic.models.beta.userprofiles.UserProfileUpdateParams
import com.anthropic.services.blocking.beta.userprofiles.ActionUrlService
import com.anthropic.services.blocking.beta.userprofiles.ActionUrlServiceImpl
import com.anthropic.services.blocking.beta.userprofiles.EligibilityListService
import com.anthropic.services.blocking.beta.userprofiles.EligibilityListServiceImpl
import com.anthropic.services.blocking.beta.userprofiles.ProviderService
import com.anthropic.services.blocking.beta.userprofiles.ProviderServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/**
 * Register the end customers that your platform serves, so each request can name who it's for. To
 * get started, see the
 * [User profiles guide](https://platform.claude.com/docs/en/manage-claude/user-profiles).
 */
class UserProfileServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    UserProfileService {

    private val withRawResponse: UserProfileService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val actionUrls: ActionUrlService by lazy { ActionUrlServiceImpl(clientOptions) }

    private val eligibilityLists: EligibilityListService by lazy {
        EligibilityListServiceImpl(clientOptions)
    }

    private val providers: ProviderService by lazy { ProviderServiceImpl(clientOptions) }

    override fun withRawResponse(): UserProfileService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserProfileService =
        UserProfileServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun actionUrls(): ActionUrlService = actionUrls

    override fun eligibilityLists(): EligibilityListService = eligibilityLists

    override fun providers(): ProviderService = providers

    override fun create(
        params: UserProfileCreateParams,
        requestOptions: RequestOptions,
    ): BetaUserProfile =
        // post /v1/user_profiles
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: UserProfileRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaUserProfile =
        // get /v1/user_profiles/{user_profile_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: UserProfileUpdateParams,
        requestOptions: RequestOptions,
    ): BetaUserProfile =
        // post /v1/user_profiles/{user_profile_id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(
        params: UserProfileListParams,
        requestOptions: RequestOptions,
    ): UserProfileListPage =
        // get /v1/user_profiles
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(
        params: UserProfileDeleteParams,
        requestOptions: RequestOptions,
    ): BetaDeletedUserProfile =
        // delete /v1/user_profiles/{user_profile_id}
        withRawResponse().delete(params, requestOptions).parse()

    override fun createEnrollmentUrl(
        params: UserProfileCreateEnrollmentUrlParams,
        requestOptions: RequestOptions,
    ): BetaUserProfileEnrollmentUrl =
        // post /v1/user_profiles/{user_profile_id}/enrollment_url
        withRawResponse().createEnrollmentUrl(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        UserProfileService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val actionUrls: ActionUrlService.WithRawResponse by lazy {
            ActionUrlServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val eligibilityLists: EligibilityListService.WithRawResponse by lazy {
            EligibilityListServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val providers: ProviderService.WithRawResponse by lazy {
            ProviderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): UserProfileService.WithRawResponse =
            UserProfileServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun actionUrls(): ActionUrlService.WithRawResponse = actionUrls

        override fun eligibilityLists(): EligibilityListService.WithRawResponse = eligibilityLists

        override fun providers(): ProviderService.WithRawResponse = providers

        private val createHandler: Handler<BetaUserProfile> =
            jsonHandler<BetaUserProfile>(clientOptions.jsonMapper)

        override fun create(
            params: UserProfileCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaUserProfile> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceApiCall(clientOptions, params) { client ->
                val response = client.execute(request, requestOptions)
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
        ): HttpResponseFor<BetaUserProfile> {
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
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceApiCall(clientOptions, params) { client ->
                val response = client.execute(request, requestOptions)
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
        ): HttpResponseFor<BetaUserProfile> {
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
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceApiCall(clientOptions, params) { client ->
                val response = client.execute(request, requestOptions)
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
        ): HttpResponseFor<UserProfileListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceApiCall(clientOptions, params) { client ->
                val response = client.execute(request, requestOptions)
                errorHandler.handle(response).parseable {
                    response
                        .use { listHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .let {
                            UserProfileListPage.builder()
                                .service(UserProfileServiceImpl(clientOptions))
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
        ): HttpResponseFor<BetaDeletedUserProfile> {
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
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceApiCall(clientOptions, params) { client ->
                val response = client.execute(request, requestOptions)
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
        ): HttpResponseFor<BetaUserProfileEnrollmentUrl> {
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
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceApiCall(clientOptions, params) { client ->
                val response = client.execute(request, requestOptions)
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

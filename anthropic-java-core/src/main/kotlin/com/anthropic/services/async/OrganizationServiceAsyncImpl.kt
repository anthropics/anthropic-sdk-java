package com.anthropic.services.async

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.HttpCallAsync
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.organization.OrganizationInfo
import com.anthropic.models.organization.OrganizationRetrieveParams
import com.anthropic.services.async.organization.AcademyServiceAsync
import com.anthropic.services.async.organization.AcademyServiceAsyncImpl
import com.anthropic.services.async.organization.AnalyticsServiceAsync
import com.anthropic.services.async.organization.AnalyticsServiceAsyncImpl
import com.anthropic.services.async.organization.ApiKeyServiceAsync
import com.anthropic.services.async.organization.ApiKeyServiceAsyncImpl
import com.anthropic.services.async.organization.ComplianceSettingServiceAsync
import com.anthropic.services.async.organization.ComplianceSettingServiceAsyncImpl
import com.anthropic.services.async.organization.ExternalKeyServiceAsync
import com.anthropic.services.async.organization.ExternalKeyServiceAsyncImpl
import com.anthropic.services.async.organization.FederationServiceAsync
import com.anthropic.services.async.organization.FederationServiceAsyncImpl
import com.anthropic.services.async.organization.InviteServiceAsync
import com.anthropic.services.async.organization.InviteServiceAsyncImpl
import com.anthropic.services.async.organization.PluginMarketplaceServiceAsync
import com.anthropic.services.async.organization.PluginMarketplaceServiceAsyncImpl
import com.anthropic.services.async.organization.PluginServiceAsync
import com.anthropic.services.async.organization.PluginServiceAsyncImpl
import com.anthropic.services.async.organization.RateLimitServiceAsync
import com.anthropic.services.async.organization.RateLimitServiceAsyncImpl
import com.anthropic.services.async.organization.RbacGroupServiceAsync
import com.anthropic.services.async.organization.RbacGroupServiceAsyncImpl
import com.anthropic.services.async.organization.RbacRoleServiceAsync
import com.anthropic.services.async.organization.RbacRoleServiceAsyncImpl
import com.anthropic.services.async.organization.ServiceAccountServiceAsync
import com.anthropic.services.async.organization.ServiceAccountServiceAsyncImpl
import com.anthropic.services.async.organization.SpendLimitServiceAsync
import com.anthropic.services.async.organization.SpendLimitServiceAsyncImpl
import com.anthropic.services.async.organization.TelemetryDestinationServiceAsync
import com.anthropic.services.async.organization.TelemetryDestinationServiceAsyncImpl
import com.anthropic.services.async.organization.UserServiceAsync
import com.anthropic.services.async.organization.UserServiceAsyncImpl
import com.anthropic.services.async.organization.WorkspaceServiceAsync
import com.anthropic.services.async.organization.WorkspaceServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class OrganizationServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    OrganizationServiceAsync {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val apiKeys: ApiKeyServiceAsync by lazy { ApiKeyServiceAsyncImpl(clientOptions) }

    private val externalKeys: ExternalKeyServiceAsync by lazy {
        ExternalKeyServiceAsyncImpl(clientOptions)
    }

    private val federation: FederationServiceAsync by lazy {
        FederationServiceAsyncImpl(clientOptions)
    }

    private val invites: InviteServiceAsync by lazy { InviteServiceAsyncImpl(clientOptions) }

    private val serviceAccounts: ServiceAccountServiceAsync by lazy {
        ServiceAccountServiceAsyncImpl(clientOptions)
    }

    private val users: UserServiceAsync by lazy { UserServiceAsyncImpl(clientOptions) }

    private val workspaces: WorkspaceServiceAsync by lazy {
        WorkspaceServiceAsyncImpl(clientOptions)
    }

    private val rateLimits: RateLimitServiceAsync by lazy {
        RateLimitServiceAsyncImpl(clientOptions)
    }

    private val complianceSettings: ComplianceSettingServiceAsync by lazy {
        ComplianceSettingServiceAsyncImpl(clientOptions)
    }

    private val analytics: AnalyticsServiceAsync by lazy {
        AnalyticsServiceAsyncImpl(clientOptions)
    }

    private val spendLimits: SpendLimitServiceAsync by lazy {
        SpendLimitServiceAsyncImpl(clientOptions)
    }

    private val rbacGroups: RbacGroupServiceAsync by lazy {
        RbacGroupServiceAsyncImpl(clientOptions)
    }

    private val rbacRoles: RbacRoleServiceAsync by lazy { RbacRoleServiceAsyncImpl(clientOptions) }

    private val plugins: PluginServiceAsync by lazy { PluginServiceAsyncImpl(clientOptions) }

    private val pluginMarketplaces: PluginMarketplaceServiceAsync by lazy {
        PluginMarketplaceServiceAsyncImpl(clientOptions)
    }

    private val telemetryDestinations: TelemetryDestinationServiceAsync by lazy {
        TelemetryDestinationServiceAsyncImpl(clientOptions)
    }

    private val academy: AcademyServiceAsync by lazy { AcademyServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): OrganizationServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationServiceAsync =
        OrganizationServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun apiKeys(): ApiKeyServiceAsync = apiKeys

    override fun externalKeys(): ExternalKeyServiceAsync = externalKeys

    override fun federation(): FederationServiceAsync = federation

    override fun invites(): InviteServiceAsync = invites

    override fun serviceAccounts(): ServiceAccountServiceAsync = serviceAccounts

    override fun users(): UserServiceAsync = users

    override fun workspaces(): WorkspaceServiceAsync = workspaces

    override fun rateLimits(): RateLimitServiceAsync = rateLimits

    override fun complianceSettings(): ComplianceSettingServiceAsync = complianceSettings

    override fun analytics(): AnalyticsServiceAsync = analytics

    override fun spendLimits(): SpendLimitServiceAsync = spendLimits

    override fun rbacGroups(): RbacGroupServiceAsync = rbacGroups

    override fun rbacRoles(): RbacRoleServiceAsync = rbacRoles

    override fun plugins(): PluginServiceAsync = plugins

    override fun pluginMarketplaces(): PluginMarketplaceServiceAsync = pluginMarketplaces

    override fun telemetryDestinations(): TelemetryDestinationServiceAsync = telemetryDestinations

    override fun academy(): AcademyServiceAsync = academy

    override fun retrieve(
        params: OrganizationRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OrganizationInfo> =
        // get /v1/organizations/me
        withRawResponse.retrieveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OrganizationServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val apiKeys: ApiKeyServiceAsync.WithRawResponse by lazy {
            ApiKeyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalKeys: ExternalKeyServiceAsync.WithRawResponse by lazy {
            ExternalKeyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val federation: FederationServiceAsync.WithRawResponse by lazy {
            FederationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val invites: InviteServiceAsync.WithRawResponse by lazy {
            InviteServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val serviceAccounts: ServiceAccountServiceAsync.WithRawResponse by lazy {
            ServiceAccountServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val users: UserServiceAsync.WithRawResponse by lazy {
            UserServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaces: WorkspaceServiceAsync.WithRawResponse by lazy {
            WorkspaceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val rateLimits: RateLimitServiceAsync.WithRawResponse by lazy {
            RateLimitServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val complianceSettings: ComplianceSettingServiceAsync.WithRawResponse by lazy {
            ComplianceSettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val analytics: AnalyticsServiceAsync.WithRawResponse by lazy {
            AnalyticsServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val spendLimits: SpendLimitServiceAsync.WithRawResponse by lazy {
            SpendLimitServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val rbacGroups: RbacGroupServiceAsync.WithRawResponse by lazy {
            RbacGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val rbacRoles: RbacRoleServiceAsync.WithRawResponse by lazy {
            RbacRoleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val plugins: PluginServiceAsync.WithRawResponse by lazy {
            PluginServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val pluginMarketplaces: PluginMarketplaceServiceAsync.WithRawResponse by lazy {
            PluginMarketplaceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val telemetryDestinations:
            TelemetryDestinationServiceAsync.WithRawResponse by lazy {
            TelemetryDestinationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val academy: AcademyServiceAsync.WithRawResponse by lazy {
            AcademyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OrganizationServiceAsync.WithRawResponse =
            OrganizationServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun apiKeys(): ApiKeyServiceAsync.WithRawResponse = apiKeys

        override fun externalKeys(): ExternalKeyServiceAsync.WithRawResponse = externalKeys

        override fun federation(): FederationServiceAsync.WithRawResponse = federation

        override fun invites(): InviteServiceAsync.WithRawResponse = invites

        override fun serviceAccounts(): ServiceAccountServiceAsync.WithRawResponse = serviceAccounts

        override fun users(): UserServiceAsync.WithRawResponse = users

        override fun workspaces(): WorkspaceServiceAsync.WithRawResponse = workspaces

        override fun rateLimits(): RateLimitServiceAsync.WithRawResponse = rateLimits

        override fun complianceSettings(): ComplianceSettingServiceAsync.WithRawResponse =
            complianceSettings

        override fun analytics(): AnalyticsServiceAsync.WithRawResponse = analytics

        override fun spendLimits(): SpendLimitServiceAsync.WithRawResponse = spendLimits

        override fun rbacGroups(): RbacGroupServiceAsync.WithRawResponse = rbacGroups

        override fun rbacRoles(): RbacRoleServiceAsync.WithRawResponse = rbacRoles

        override fun plugins(): PluginServiceAsync.WithRawResponse = plugins

        override fun pluginMarketplaces(): PluginMarketplaceServiceAsync.WithRawResponse =
            pluginMarketplaces

        override fun telemetryDestinations(): TelemetryDestinationServiceAsync.WithRawResponse =
            telemetryDestinations

        override fun academy(): AcademyServiceAsync.WithRawResponse = academy

        private val retrieveHandler: Handler<OrganizationInfo> =
            jsonHandler<OrganizationInfo>(clientOptions.jsonMapper)

        override fun retrieve(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OrganizationInfo>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<OrganizationInfo> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "me")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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
    }
}

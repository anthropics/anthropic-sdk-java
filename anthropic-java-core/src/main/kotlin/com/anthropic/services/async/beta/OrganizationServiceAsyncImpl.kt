package com.anthropic.services.async.beta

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
import com.anthropic.models.beta.organization.BetaOrganization
import com.anthropic.models.beta.organization.OrganizationRetrieveParams
import com.anthropic.services.async.beta.organization.AcademyServiceAsync
import com.anthropic.services.async.beta.organization.AcademyServiceAsyncImpl
import com.anthropic.services.async.beta.organization.AnalyticsServiceAsync
import com.anthropic.services.async.beta.organization.AnalyticsServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ApiKeyServiceAsync
import com.anthropic.services.async.beta.organization.ApiKeyServiceAsyncImpl
import com.anthropic.services.async.beta.organization.AppServiceAsync
import com.anthropic.services.async.beta.organization.AppServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ClaudeCodeServiceAsync
import com.anthropic.services.async.beta.organization.ClaudeCodeServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ClaudeTagServiceAsync
import com.anthropic.services.async.beta.organization.ClaudeTagServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ComplianceSettingServiceAsync
import com.anthropic.services.async.beta.organization.ComplianceSettingServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ConnectorRequestBlockServiceAsync
import com.anthropic.services.async.beta.organization.ConnectorRequestBlockServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ConnectorRequestServiceAsync
import com.anthropic.services.async.beta.organization.ConnectorRequestServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ConnectorServiceAsync
import com.anthropic.services.async.beta.organization.ConnectorServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ExternalKeyServiceAsync
import com.anthropic.services.async.beta.organization.ExternalKeyServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ExternalStorageServiceAsync
import com.anthropic.services.async.beta.organization.ExternalStorageServiceAsyncImpl
import com.anthropic.services.async.beta.organization.FederationServiceAsync
import com.anthropic.services.async.beta.organization.FederationServiceAsyncImpl
import com.anthropic.services.async.beta.organization.InviteServiceAsync
import com.anthropic.services.async.beta.organization.InviteServiceAsyncImpl
import com.anthropic.services.async.beta.organization.IpAllowlistServiceAsync
import com.anthropic.services.async.beta.organization.IpAllowlistServiceAsyncImpl
import com.anthropic.services.async.beta.organization.PluginMarketplaceServiceAsync
import com.anthropic.services.async.beta.organization.PluginMarketplaceServiceAsyncImpl
import com.anthropic.services.async.beta.organization.PluginServiceAsync
import com.anthropic.services.async.beta.organization.PluginServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ProviderServiceAsync
import com.anthropic.services.async.beta.organization.ProviderServiceAsyncImpl
import com.anthropic.services.async.beta.organization.RateLimitServiceAsync
import com.anthropic.services.async.beta.organization.RateLimitServiceAsyncImpl
import com.anthropic.services.async.beta.organization.RbacGroupServiceAsync
import com.anthropic.services.async.beta.organization.RbacGroupServiceAsyncImpl
import com.anthropic.services.async.beta.organization.RbacRoleServiceAsync
import com.anthropic.services.async.beta.organization.RbacRoleServiceAsyncImpl
import com.anthropic.services.async.beta.organization.ServiceAccountServiceAsync
import com.anthropic.services.async.beta.organization.ServiceAccountServiceAsyncImpl
import com.anthropic.services.async.beta.organization.SpendLimitServiceAsync
import com.anthropic.services.async.beta.organization.SpendLimitServiceAsyncImpl
import com.anthropic.services.async.beta.organization.TelemetryDestinationServiceAsync
import com.anthropic.services.async.beta.organization.TelemetryDestinationServiceAsyncImpl
import com.anthropic.services.async.beta.organization.UserServiceAsync
import com.anthropic.services.async.beta.organization.UserServiceAsyncImpl
import com.anthropic.services.async.beta.organization.WebhookServiceAsync
import com.anthropic.services.async.beta.organization.WebhookServiceAsyncImpl
import com.anthropic.services.async.beta.organization.WorkspaceServiceAsync
import com.anthropic.services.async.beta.organization.WorkspaceServiceAsyncImpl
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

    private val externalStorage: ExternalStorageServiceAsync by lazy {
        ExternalStorageServiceAsyncImpl(clientOptions)
    }

    private val providers: ProviderServiceAsync by lazy { ProviderServiceAsyncImpl(clientOptions) }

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

    private val ipAllowlist: IpAllowlistServiceAsync by lazy {
        IpAllowlistServiceAsyncImpl(clientOptions)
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

    private val academy: AcademyServiceAsync by lazy { AcademyServiceAsyncImpl(clientOptions) }

    private val connectors: ConnectorServiceAsync by lazy {
        ConnectorServiceAsyncImpl(clientOptions)
    }

    private val connectorRequests: ConnectorRequestServiceAsync by lazy {
        ConnectorRequestServiceAsyncImpl(clientOptions)
    }

    private val connectorRequestBlocks: ConnectorRequestBlockServiceAsync by lazy {
        ConnectorRequestBlockServiceAsyncImpl(clientOptions)
    }

    private val telemetryDestinations: TelemetryDestinationServiceAsync by lazy {
        TelemetryDestinationServiceAsyncImpl(clientOptions)
    }

    private val webhooks: WebhookServiceAsync by lazy { WebhookServiceAsyncImpl(clientOptions) }

    private val apps: AppServiceAsync by lazy { AppServiceAsyncImpl(clientOptions) }

    private val claudeCode: ClaudeCodeServiceAsync by lazy {
        ClaudeCodeServiceAsyncImpl(clientOptions)
    }

    private val claudeTag: ClaudeTagServiceAsync by lazy {
        ClaudeTagServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): OrganizationServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationServiceAsync =
        OrganizationServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun apiKeys(): ApiKeyServiceAsync = apiKeys

    override fun externalKeys(): ExternalKeyServiceAsync = externalKeys

    override fun federation(): FederationServiceAsync = federation

    override fun invites(): InviteServiceAsync = invites

    override fun serviceAccounts(): ServiceAccountServiceAsync = serviceAccounts

    override fun externalStorage(): ExternalStorageServiceAsync = externalStorage

    override fun providers(): ProviderServiceAsync = providers

    override fun users(): UserServiceAsync = users

    override fun workspaces(): WorkspaceServiceAsync = workspaces

    override fun rateLimits(): RateLimitServiceAsync = rateLimits

    override fun complianceSettings(): ComplianceSettingServiceAsync = complianceSettings

    override fun ipAllowlist(): IpAllowlistServiceAsync = ipAllowlist

    override fun analytics(): AnalyticsServiceAsync = analytics

    override fun spendLimits(): SpendLimitServiceAsync = spendLimits

    override fun rbacGroups(): RbacGroupServiceAsync = rbacGroups

    override fun rbacRoles(): RbacRoleServiceAsync = rbacRoles

    override fun plugins(): PluginServiceAsync = plugins

    override fun pluginMarketplaces(): PluginMarketplaceServiceAsync = pluginMarketplaces

    override fun academy(): AcademyServiceAsync = academy

    override fun connectors(): ConnectorServiceAsync = connectors

    override fun connectorRequests(): ConnectorRequestServiceAsync = connectorRequests

    override fun connectorRequestBlocks(): ConnectorRequestBlockServiceAsync =
        connectorRequestBlocks

    override fun telemetryDestinations(): TelemetryDestinationServiceAsync = telemetryDestinations

    override fun webhooks(): WebhookServiceAsync = webhooks

    override fun apps(): AppServiceAsync = apps

    override fun claudeCode(): ClaudeCodeServiceAsync = claudeCode

    override fun claudeTag(): ClaudeTagServiceAsync = claudeTag

    override fun retrieve(
        params: OrganizationRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaOrganization> =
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

        private val externalStorage: ExternalStorageServiceAsync.WithRawResponse by lazy {
            ExternalStorageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val providers: ProviderServiceAsync.WithRawResponse by lazy {
            ProviderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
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

        private val ipAllowlist: IpAllowlistServiceAsync.WithRawResponse by lazy {
            IpAllowlistServiceAsyncImpl.WithRawResponseImpl(clientOptions)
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

        private val academy: AcademyServiceAsync.WithRawResponse by lazy {
            AcademyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val connectors: ConnectorServiceAsync.WithRawResponse by lazy {
            ConnectorServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val connectorRequests: ConnectorRequestServiceAsync.WithRawResponse by lazy {
            ConnectorRequestServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val connectorRequestBlocks:
            ConnectorRequestBlockServiceAsync.WithRawResponse by lazy {
            ConnectorRequestBlockServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val telemetryDestinations:
            TelemetryDestinationServiceAsync.WithRawResponse by lazy {
            TelemetryDestinationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhooks: WebhookServiceAsync.WithRawResponse by lazy {
            WebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val apps: AppServiceAsync.WithRawResponse by lazy {
            AppServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val claudeCode: ClaudeCodeServiceAsync.WithRawResponse by lazy {
            ClaudeCodeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val claudeTag: ClaudeTagServiceAsync.WithRawResponse by lazy {
            ClaudeTagServiceAsyncImpl.WithRawResponseImpl(clientOptions)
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

        override fun externalStorage(): ExternalStorageServiceAsync.WithRawResponse =
            externalStorage

        override fun providers(): ProviderServiceAsync.WithRawResponse = providers

        override fun users(): UserServiceAsync.WithRawResponse = users

        override fun workspaces(): WorkspaceServiceAsync.WithRawResponse = workspaces

        override fun rateLimits(): RateLimitServiceAsync.WithRawResponse = rateLimits

        override fun complianceSettings(): ComplianceSettingServiceAsync.WithRawResponse =
            complianceSettings

        override fun ipAllowlist(): IpAllowlistServiceAsync.WithRawResponse = ipAllowlist

        override fun analytics(): AnalyticsServiceAsync.WithRawResponse = analytics

        override fun spendLimits(): SpendLimitServiceAsync.WithRawResponse = spendLimits

        override fun rbacGroups(): RbacGroupServiceAsync.WithRawResponse = rbacGroups

        override fun rbacRoles(): RbacRoleServiceAsync.WithRawResponse = rbacRoles

        override fun plugins(): PluginServiceAsync.WithRawResponse = plugins

        override fun pluginMarketplaces(): PluginMarketplaceServiceAsync.WithRawResponse =
            pluginMarketplaces

        override fun academy(): AcademyServiceAsync.WithRawResponse = academy

        override fun connectors(): ConnectorServiceAsync.WithRawResponse = connectors

        override fun connectorRequests(): ConnectorRequestServiceAsync.WithRawResponse =
            connectorRequests

        override fun connectorRequestBlocks(): ConnectorRequestBlockServiceAsync.WithRawResponse =
            connectorRequestBlocks

        override fun telemetryDestinations(): TelemetryDestinationServiceAsync.WithRawResponse =
            telemetryDestinations

        override fun webhooks(): WebhookServiceAsync.WithRawResponse = webhooks

        override fun apps(): AppServiceAsync.WithRawResponse = apps

        override fun claudeCode(): ClaudeCodeServiceAsync.WithRawResponse = claudeCode

        override fun claudeTag(): ClaudeTagServiceAsync.WithRawResponse = claudeTag

        private val retrieveHandler: Handler<BetaOrganization> =
            jsonHandler<BetaOrganization>(clientOptions.jsonMapper)

        override fun retrieve(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaOrganization>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaOrganization> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "me")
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
    }
}

package com.anthropic.services.blocking.beta

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.HttpCall
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepare
import com.anthropic.models.beta.organization.BetaOrganization
import com.anthropic.models.beta.organization.OrganizationRetrieveParams
import com.anthropic.services.blocking.beta.organization.AcademyService
import com.anthropic.services.blocking.beta.organization.AcademyServiceImpl
import com.anthropic.services.blocking.beta.organization.AnalyticsService
import com.anthropic.services.blocking.beta.organization.AnalyticsServiceImpl
import com.anthropic.services.blocking.beta.organization.ApiKeyService
import com.anthropic.services.blocking.beta.organization.ApiKeyServiceImpl
import com.anthropic.services.blocking.beta.organization.AppService
import com.anthropic.services.blocking.beta.organization.AppServiceImpl
import com.anthropic.services.blocking.beta.organization.ClaudeCodeService
import com.anthropic.services.blocking.beta.organization.ClaudeCodeServiceImpl
import com.anthropic.services.blocking.beta.organization.ClaudeTagService
import com.anthropic.services.blocking.beta.organization.ClaudeTagServiceImpl
import com.anthropic.services.blocking.beta.organization.ComplianceSettingService
import com.anthropic.services.blocking.beta.organization.ComplianceSettingServiceImpl
import com.anthropic.services.blocking.beta.organization.ConnectorRequestBlockService
import com.anthropic.services.blocking.beta.organization.ConnectorRequestBlockServiceImpl
import com.anthropic.services.blocking.beta.organization.ConnectorRequestService
import com.anthropic.services.blocking.beta.organization.ConnectorRequestServiceImpl
import com.anthropic.services.blocking.beta.organization.ConnectorService
import com.anthropic.services.blocking.beta.organization.ConnectorServiceImpl
import com.anthropic.services.blocking.beta.organization.ExternalKeyService
import com.anthropic.services.blocking.beta.organization.ExternalKeyServiceImpl
import com.anthropic.services.blocking.beta.organization.ExternalStorageService
import com.anthropic.services.blocking.beta.organization.ExternalStorageServiceImpl
import com.anthropic.services.blocking.beta.organization.FederationService
import com.anthropic.services.blocking.beta.organization.FederationServiceImpl
import com.anthropic.services.blocking.beta.organization.InviteService
import com.anthropic.services.blocking.beta.organization.InviteServiceImpl
import com.anthropic.services.blocking.beta.organization.IpAllowlistService
import com.anthropic.services.blocking.beta.organization.IpAllowlistServiceImpl
import com.anthropic.services.blocking.beta.organization.PluginMarketplaceService
import com.anthropic.services.blocking.beta.organization.PluginMarketplaceServiceImpl
import com.anthropic.services.blocking.beta.organization.PluginService
import com.anthropic.services.blocking.beta.organization.PluginServiceImpl
import com.anthropic.services.blocking.beta.organization.ProviderService
import com.anthropic.services.blocking.beta.organization.ProviderServiceImpl
import com.anthropic.services.blocking.beta.organization.RateLimitService
import com.anthropic.services.blocking.beta.organization.RateLimitServiceImpl
import com.anthropic.services.blocking.beta.organization.RbacGroupService
import com.anthropic.services.blocking.beta.organization.RbacGroupServiceImpl
import com.anthropic.services.blocking.beta.organization.RbacRoleService
import com.anthropic.services.blocking.beta.organization.RbacRoleServiceImpl
import com.anthropic.services.blocking.beta.organization.ServiceAccountService
import com.anthropic.services.blocking.beta.organization.ServiceAccountServiceImpl
import com.anthropic.services.blocking.beta.organization.SpendLimitService
import com.anthropic.services.blocking.beta.organization.SpendLimitServiceImpl
import com.anthropic.services.blocking.beta.organization.TelemetryDestinationService
import com.anthropic.services.blocking.beta.organization.TelemetryDestinationServiceImpl
import com.anthropic.services.blocking.beta.organization.UserService
import com.anthropic.services.blocking.beta.organization.UserServiceImpl
import com.anthropic.services.blocking.beta.organization.WebhookService
import com.anthropic.services.blocking.beta.organization.WebhookServiceImpl
import com.anthropic.services.blocking.beta.organization.WorkspaceService
import com.anthropic.services.blocking.beta.organization.WorkspaceServiceImpl
import java.util.function.Consumer

class OrganizationServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    OrganizationService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val apiKeys: ApiKeyService by lazy { ApiKeyServiceImpl(clientOptions) }

    private val externalKeys: ExternalKeyService by lazy { ExternalKeyServiceImpl(clientOptions) }

    private val federation: FederationService by lazy { FederationServiceImpl(clientOptions) }

    private val invites: InviteService by lazy { InviteServiceImpl(clientOptions) }

    private val serviceAccounts: ServiceAccountService by lazy {
        ServiceAccountServiceImpl(clientOptions)
    }

    private val externalStorage: ExternalStorageService by lazy {
        ExternalStorageServiceImpl(clientOptions)
    }

    private val providers: ProviderService by lazy { ProviderServiceImpl(clientOptions) }

    private val users: UserService by lazy { UserServiceImpl(clientOptions) }

    private val workspaces: WorkspaceService by lazy { WorkspaceServiceImpl(clientOptions) }

    private val rateLimits: RateLimitService by lazy { RateLimitServiceImpl(clientOptions) }

    private val complianceSettings: ComplianceSettingService by lazy {
        ComplianceSettingServiceImpl(clientOptions)
    }

    private val ipAllowlist: IpAllowlistService by lazy { IpAllowlistServiceImpl(clientOptions) }

    private val analytics: AnalyticsService by lazy { AnalyticsServiceImpl(clientOptions) }

    private val spendLimits: SpendLimitService by lazy { SpendLimitServiceImpl(clientOptions) }

    private val rbacGroups: RbacGroupService by lazy { RbacGroupServiceImpl(clientOptions) }

    private val rbacRoles: RbacRoleService by lazy { RbacRoleServiceImpl(clientOptions) }

    private val plugins: PluginService by lazy { PluginServiceImpl(clientOptions) }

    private val pluginMarketplaces: PluginMarketplaceService by lazy {
        PluginMarketplaceServiceImpl(clientOptions)
    }

    private val academy: AcademyService by lazy { AcademyServiceImpl(clientOptions) }

    private val connectors: ConnectorService by lazy { ConnectorServiceImpl(clientOptions) }

    private val connectorRequests: ConnectorRequestService by lazy {
        ConnectorRequestServiceImpl(clientOptions)
    }

    private val connectorRequestBlocks: ConnectorRequestBlockService by lazy {
        ConnectorRequestBlockServiceImpl(clientOptions)
    }

    private val telemetryDestinations: TelemetryDestinationService by lazy {
        TelemetryDestinationServiceImpl(clientOptions)
    }

    private val webhooks: WebhookService by lazy { WebhookServiceImpl(clientOptions) }

    private val apps: AppService by lazy { AppServiceImpl(clientOptions) }

    private val claudeCode: ClaudeCodeService by lazy { ClaudeCodeServiceImpl(clientOptions) }

    private val claudeTag: ClaudeTagService by lazy { ClaudeTagServiceImpl(clientOptions) }

    override fun withRawResponse(): OrganizationService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationService =
        OrganizationServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun apiKeys(): ApiKeyService = apiKeys

    override fun externalKeys(): ExternalKeyService = externalKeys

    override fun federation(): FederationService = federation

    override fun invites(): InviteService = invites

    override fun serviceAccounts(): ServiceAccountService = serviceAccounts

    override fun externalStorage(): ExternalStorageService = externalStorage

    override fun providers(): ProviderService = providers

    override fun users(): UserService = users

    override fun workspaces(): WorkspaceService = workspaces

    override fun rateLimits(): RateLimitService = rateLimits

    override fun complianceSettings(): ComplianceSettingService = complianceSettings

    override fun ipAllowlist(): IpAllowlistService = ipAllowlist

    override fun analytics(): AnalyticsService = analytics

    override fun spendLimits(): SpendLimitService = spendLimits

    override fun rbacGroups(): RbacGroupService = rbacGroups

    override fun rbacRoles(): RbacRoleService = rbacRoles

    override fun plugins(): PluginService = plugins

    override fun pluginMarketplaces(): PluginMarketplaceService = pluginMarketplaces

    override fun academy(): AcademyService = academy

    override fun connectors(): ConnectorService = connectors

    override fun connectorRequests(): ConnectorRequestService = connectorRequests

    override fun connectorRequestBlocks(): ConnectorRequestBlockService = connectorRequestBlocks

    override fun telemetryDestinations(): TelemetryDestinationService = telemetryDestinations

    override fun webhooks(): WebhookService = webhooks

    override fun apps(): AppService = apps

    override fun claudeCode(): ClaudeCodeService = claudeCode

    override fun claudeTag(): ClaudeTagService = claudeTag

    override fun retrieve(
        params: OrganizationRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaOrganization =
        // get /v1/organizations/me
        withRawResponse.retrieveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OrganizationService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val apiKeys: ApiKeyService.WithRawResponse by lazy {
            ApiKeyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalKeys: ExternalKeyService.WithRawResponse by lazy {
            ExternalKeyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val federation: FederationService.WithRawResponse by lazy {
            FederationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val invites: InviteService.WithRawResponse by lazy {
            InviteServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val serviceAccounts: ServiceAccountService.WithRawResponse by lazy {
            ServiceAccountServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalStorage: ExternalStorageService.WithRawResponse by lazy {
            ExternalStorageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val providers: ProviderService.WithRawResponse by lazy {
            ProviderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val users: UserService.WithRawResponse by lazy {
            UserServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaces: WorkspaceService.WithRawResponse by lazy {
            WorkspaceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val rateLimits: RateLimitService.WithRawResponse by lazy {
            RateLimitServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val complianceSettings: ComplianceSettingService.WithRawResponse by lazy {
            ComplianceSettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ipAllowlist: IpAllowlistService.WithRawResponse by lazy {
            IpAllowlistServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val analytics: AnalyticsService.WithRawResponse by lazy {
            AnalyticsServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val spendLimits: SpendLimitService.WithRawResponse by lazy {
            SpendLimitServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val rbacGroups: RbacGroupService.WithRawResponse by lazy {
            RbacGroupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val rbacRoles: RbacRoleService.WithRawResponse by lazy {
            RbacRoleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val plugins: PluginService.WithRawResponse by lazy {
            PluginServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val pluginMarketplaces: PluginMarketplaceService.WithRawResponse by lazy {
            PluginMarketplaceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val academy: AcademyService.WithRawResponse by lazy {
            AcademyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val connectors: ConnectorService.WithRawResponse by lazy {
            ConnectorServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val connectorRequests: ConnectorRequestService.WithRawResponse by lazy {
            ConnectorRequestServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val connectorRequestBlocks: ConnectorRequestBlockService.WithRawResponse by lazy {
            ConnectorRequestBlockServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val telemetryDestinations: TelemetryDestinationService.WithRawResponse by lazy {
            TelemetryDestinationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhooks: WebhookService.WithRawResponse by lazy {
            WebhookServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val apps: AppService.WithRawResponse by lazy {
            AppServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val claudeCode: ClaudeCodeService.WithRawResponse by lazy {
            ClaudeCodeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val claudeTag: ClaudeTagService.WithRawResponse by lazy {
            ClaudeTagServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OrganizationService.WithRawResponse =
            OrganizationServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun apiKeys(): ApiKeyService.WithRawResponse = apiKeys

        override fun externalKeys(): ExternalKeyService.WithRawResponse = externalKeys

        override fun federation(): FederationService.WithRawResponse = federation

        override fun invites(): InviteService.WithRawResponse = invites

        override fun serviceAccounts(): ServiceAccountService.WithRawResponse = serviceAccounts

        override fun externalStorage(): ExternalStorageService.WithRawResponse = externalStorage

        override fun providers(): ProviderService.WithRawResponse = providers

        override fun users(): UserService.WithRawResponse = users

        override fun workspaces(): WorkspaceService.WithRawResponse = workspaces

        override fun rateLimits(): RateLimitService.WithRawResponse = rateLimits

        override fun complianceSettings(): ComplianceSettingService.WithRawResponse =
            complianceSettings

        override fun ipAllowlist(): IpAllowlistService.WithRawResponse = ipAllowlist

        override fun analytics(): AnalyticsService.WithRawResponse = analytics

        override fun spendLimits(): SpendLimitService.WithRawResponse = spendLimits

        override fun rbacGroups(): RbacGroupService.WithRawResponse = rbacGroups

        override fun rbacRoles(): RbacRoleService.WithRawResponse = rbacRoles

        override fun plugins(): PluginService.WithRawResponse = plugins

        override fun pluginMarketplaces(): PluginMarketplaceService.WithRawResponse =
            pluginMarketplaces

        override fun academy(): AcademyService.WithRawResponse = academy

        override fun connectors(): ConnectorService.WithRawResponse = connectors

        override fun connectorRequests(): ConnectorRequestService.WithRawResponse =
            connectorRequests

        override fun connectorRequestBlocks(): ConnectorRequestBlockService.WithRawResponse =
            connectorRequestBlocks

        override fun telemetryDestinations(): TelemetryDestinationService.WithRawResponse =
            telemetryDestinations

        override fun webhooks(): WebhookService.WithRawResponse = webhooks

        override fun apps(): AppService.WithRawResponse = apps

        override fun claudeCode(): ClaudeCodeService.WithRawResponse = claudeCode

        override fun claudeTag(): ClaudeTagService.WithRawResponse = claudeTag

        private val retrieveHandler: Handler<BetaOrganization> =
            jsonHandler<BetaOrganization>(clientOptions.jsonMapper)

        override fun retrieve(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaOrganization> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: OrganizationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaOrganization> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "me")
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
    }
}

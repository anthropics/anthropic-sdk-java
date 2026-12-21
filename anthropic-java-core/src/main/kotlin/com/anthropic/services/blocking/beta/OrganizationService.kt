package com.anthropic.services.blocking.beta

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.BetaOrganization
import com.anthropic.models.beta.organization.OrganizationRetrieveParams
import com.anthropic.services.blocking.beta.organization.AcademyService
import com.anthropic.services.blocking.beta.organization.AnalyticsService
import com.anthropic.services.blocking.beta.organization.ApiKeyService
import com.anthropic.services.blocking.beta.organization.AppService
import com.anthropic.services.blocking.beta.organization.ClaudeCodeService
import com.anthropic.services.blocking.beta.organization.ClaudeTagService
import com.anthropic.services.blocking.beta.organization.ComplianceSettingService
import com.anthropic.services.blocking.beta.organization.ConnectorRequestBlockService
import com.anthropic.services.blocking.beta.organization.ConnectorRequestService
import com.anthropic.services.blocking.beta.organization.ConnectorService
import com.anthropic.services.blocking.beta.organization.ExternalKeyService
import com.anthropic.services.blocking.beta.organization.ExternalStorageService
import com.anthropic.services.blocking.beta.organization.FederationService
import com.anthropic.services.blocking.beta.organization.InviteService
import com.anthropic.services.blocking.beta.organization.IpAllowlistService
import com.anthropic.services.blocking.beta.organization.PluginMarketplaceService
import com.anthropic.services.blocking.beta.organization.PluginService
import com.anthropic.services.blocking.beta.organization.ProviderService
import com.anthropic.services.blocking.beta.organization.RateLimitService
import com.anthropic.services.blocking.beta.organization.RbacGroupService
import com.anthropic.services.blocking.beta.organization.RbacRoleService
import com.anthropic.services.blocking.beta.organization.ServiceAccountService
import com.anthropic.services.blocking.beta.organization.SpendLimitService
import com.anthropic.services.blocking.beta.organization.TelemetryDestinationService
import com.anthropic.services.blocking.beta.organization.UserService
import com.anthropic.services.blocking.beta.organization.WebhookService
import com.anthropic.services.blocking.beta.organization.WorkspaceService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface OrganizationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationService

    fun apiKeys(): ApiKeyService

    fun externalKeys(): ExternalKeyService

    fun federation(): FederationService

    fun invites(): InviteService

    fun serviceAccounts(): ServiceAccountService

    fun externalStorage(): ExternalStorageService

    fun providers(): ProviderService

    fun users(): UserService

    fun workspaces(): WorkspaceService

    fun rateLimits(): RateLimitService

    fun complianceSettings(): ComplianceSettingService

    fun ipAllowlist(): IpAllowlistService

    fun analytics(): AnalyticsService

    fun spendLimits(): SpendLimitService

    fun rbacGroups(): RbacGroupService

    fun rbacRoles(): RbacRoleService

    fun plugins(): PluginService

    fun pluginMarketplaces(): PluginMarketplaceService

    fun academy(): AcademyService

    fun connectors(): ConnectorService

    fun connectorRequests(): ConnectorRequestService

    fun connectorRequestBlocks(): ConnectorRequestBlockService

    fun telemetryDestinations(): TelemetryDestinationService

    fun webhooks(): WebhookService

    fun apps(): AppService

    fun claudeCode(): ClaudeCodeService

    fun claudeTag(): ClaudeTagService

    /** Retrieve information about the organization associated with the authenticated API key. */
    fun retrieve(): BetaOrganization = retrieve(OrganizationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: OrganizationRetrieveParams = OrganizationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaOrganization

    /** @see retrieve */
    fun retrieve(
        params: OrganizationRetrieveParams = OrganizationRetrieveParams.none()
    ): BetaOrganization = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): BetaOrganization =
        retrieve(OrganizationRetrieveParams.none(), requestOptions)

    /**
     * A view of [OrganizationService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OrganizationService.WithRawResponse

        fun apiKeys(): ApiKeyService.WithRawResponse

        fun externalKeys(): ExternalKeyService.WithRawResponse

        fun federation(): FederationService.WithRawResponse

        fun invites(): InviteService.WithRawResponse

        fun serviceAccounts(): ServiceAccountService.WithRawResponse

        fun externalStorage(): ExternalStorageService.WithRawResponse

        fun providers(): ProviderService.WithRawResponse

        fun users(): UserService.WithRawResponse

        fun workspaces(): WorkspaceService.WithRawResponse

        fun rateLimits(): RateLimitService.WithRawResponse

        fun complianceSettings(): ComplianceSettingService.WithRawResponse

        fun ipAllowlist(): IpAllowlistService.WithRawResponse

        fun analytics(): AnalyticsService.WithRawResponse

        fun spendLimits(): SpendLimitService.WithRawResponse

        fun rbacGroups(): RbacGroupService.WithRawResponse

        fun rbacRoles(): RbacRoleService.WithRawResponse

        fun plugins(): PluginService.WithRawResponse

        fun pluginMarketplaces(): PluginMarketplaceService.WithRawResponse

        fun academy(): AcademyService.WithRawResponse

        fun connectors(): ConnectorService.WithRawResponse

        fun connectorRequests(): ConnectorRequestService.WithRawResponse

        fun connectorRequestBlocks(): ConnectorRequestBlockService.WithRawResponse

        fun telemetryDestinations(): TelemetryDestinationService.WithRawResponse

        fun webhooks(): WebhookService.WithRawResponse

        fun apps(): AppService.WithRawResponse

        fun claudeCode(): ClaudeCodeService.WithRawResponse

        fun claudeTag(): ClaudeTagService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/organizations/me`, but is otherwise the same as
         * [OrganizationService.retrieve].
         */
        @MustBeClosed
        fun retrieve(): HttpResponseFor<BetaOrganization> =
            retrieve(OrganizationRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: OrganizationRetrieveParams = OrganizationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaOrganization>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: OrganizationRetrieveParams = OrganizationRetrieveParams.none()
        ): HttpResponseFor<BetaOrganization> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(requestOptions: RequestOptions): HttpResponseFor<BetaOrganization> =
            retrieve(OrganizationRetrieveParams.none(), requestOptions)
    }
}

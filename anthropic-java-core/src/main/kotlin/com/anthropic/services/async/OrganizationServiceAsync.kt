package com.anthropic.services.async

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.organization.OrganizationInfo
import com.anthropic.models.organization.OrganizationRetrieveParams
import com.anthropic.services.async.organization.AcademyServiceAsync
import com.anthropic.services.async.organization.AnalyticsServiceAsync
import com.anthropic.services.async.organization.ApiKeyServiceAsync
import com.anthropic.services.async.organization.ComplianceSettingServiceAsync
import com.anthropic.services.async.organization.ExternalKeyServiceAsync
import com.anthropic.services.async.organization.FederationServiceAsync
import com.anthropic.services.async.organization.InviteServiceAsync
import com.anthropic.services.async.organization.PluginMarketplaceServiceAsync
import com.anthropic.services.async.organization.PluginServiceAsync
import com.anthropic.services.async.organization.RateLimitServiceAsync
import com.anthropic.services.async.organization.RbacGroupServiceAsync
import com.anthropic.services.async.organization.RbacRoleServiceAsync
import com.anthropic.services.async.organization.ServiceAccountServiceAsync
import com.anthropic.services.async.organization.SpendLimitServiceAsync
import com.anthropic.services.async.organization.TelemetryDestinationServiceAsync
import com.anthropic.services.async.organization.UserServiceAsync
import com.anthropic.services.async.organization.WorkspaceServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface OrganizationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrganizationServiceAsync

    fun apiKeys(): ApiKeyServiceAsync

    fun externalKeys(): ExternalKeyServiceAsync

    fun federation(): FederationServiceAsync

    fun invites(): InviteServiceAsync

    fun serviceAccounts(): ServiceAccountServiceAsync

    fun users(): UserServiceAsync

    fun workspaces(): WorkspaceServiceAsync

    fun rateLimits(): RateLimitServiceAsync

    fun complianceSettings(): ComplianceSettingServiceAsync

    fun analytics(): AnalyticsServiceAsync

    fun spendLimits(): SpendLimitServiceAsync

    fun rbacGroups(): RbacGroupServiceAsync

    fun rbacRoles(): RbacRoleServiceAsync

    fun plugins(): PluginServiceAsync

    fun pluginMarketplaces(): PluginMarketplaceServiceAsync

    fun telemetryDestinations(): TelemetryDestinationServiceAsync

    fun academy(): AcademyServiceAsync

    /** Retrieve information about the organization associated with the authenticated API key. */
    fun retrieve(): CompletableFuture<OrganizationInfo> =
        retrieve(OrganizationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: OrganizationRetrieveParams = OrganizationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrganizationInfo>

    /** @see retrieve */
    fun retrieve(
        params: OrganizationRetrieveParams = OrganizationRetrieveParams.none()
    ): CompletableFuture<OrganizationInfo> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): CompletableFuture<OrganizationInfo> =
        retrieve(OrganizationRetrieveParams.none(), requestOptions)

    /**
     * A view of [OrganizationServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OrganizationServiceAsync.WithRawResponse

        fun apiKeys(): ApiKeyServiceAsync.WithRawResponse

        fun externalKeys(): ExternalKeyServiceAsync.WithRawResponse

        fun federation(): FederationServiceAsync.WithRawResponse

        fun invites(): InviteServiceAsync.WithRawResponse

        fun serviceAccounts(): ServiceAccountServiceAsync.WithRawResponse

        fun users(): UserServiceAsync.WithRawResponse

        fun workspaces(): WorkspaceServiceAsync.WithRawResponse

        fun rateLimits(): RateLimitServiceAsync.WithRawResponse

        fun complianceSettings(): ComplianceSettingServiceAsync.WithRawResponse

        fun analytics(): AnalyticsServiceAsync.WithRawResponse

        fun spendLimits(): SpendLimitServiceAsync.WithRawResponse

        fun rbacGroups(): RbacGroupServiceAsync.WithRawResponse

        fun rbacRoles(): RbacRoleServiceAsync.WithRawResponse

        fun plugins(): PluginServiceAsync.WithRawResponse

        fun pluginMarketplaces(): PluginMarketplaceServiceAsync.WithRawResponse

        fun telemetryDestinations(): TelemetryDestinationServiceAsync.WithRawResponse

        fun academy(): AcademyServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/organizations/me`, but is otherwise the same as
         * [OrganizationServiceAsync.retrieve].
         */
        fun retrieve(): CompletableFuture<HttpResponseFor<OrganizationInfo>> =
            retrieve(OrganizationRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            params: OrganizationRetrieveParams = OrganizationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrganizationInfo>>

        /** @see retrieve */
        fun retrieve(
            params: OrganizationRetrieveParams = OrganizationRetrieveParams.none()
        ): CompletableFuture<HttpResponseFor<OrganizationInfo>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrganizationInfo>> =
            retrieve(OrganizationRetrieveParams.none(), requestOptions)
    }
}

package com.anthropic.services.async

import com.anthropic.core.ClientOptions
import com.anthropic.services.async.beta.AgentServiceAsync
import com.anthropic.services.async.beta.BedrockServiceAsync
import com.anthropic.services.async.beta.ComplianceServiceAsync
import com.anthropic.services.async.beta.DeploymentRunServiceAsync
import com.anthropic.services.async.beta.DeploymentServiceAsync
import com.anthropic.services.async.beta.DreamServiceAsync
import com.anthropic.services.async.beta.EnvironmentServiceAsync
import com.anthropic.services.async.beta.FileServiceAsync
import com.anthropic.services.async.beta.MemoryStoreServiceAsync
import com.anthropic.services.async.beta.MessageServiceAsync
import com.anthropic.services.async.beta.ModelServiceAsync
import com.anthropic.services.async.beta.OrganizationServiceAsync
import com.anthropic.services.async.beta.SessionServiceAsync
import com.anthropic.services.async.beta.SkillServiceAsync
import com.anthropic.services.async.beta.TunnelServiceAsync
import com.anthropic.services.async.beta.UserProfileServiceAsync
import com.anthropic.services.async.beta.VaultServiceAsync
import com.anthropic.services.async.beta.WebhookServiceAsync
import java.util.function.Consumer

interface BetaServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BetaServiceAsync

    fun models(): ModelServiceAsync

    fun messages(): MessageServiceAsync

    fun agents(): AgentServiceAsync

    fun environments(): EnvironmentServiceAsync

    fun sessions(): SessionServiceAsync

    fun deployments(): DeploymentServiceAsync

    fun deploymentRuns(): DeploymentRunServiceAsync

    fun vaults(): VaultServiceAsync

    fun memoryStores(): MemoryStoreServiceAsync

    fun files(): FileServiceAsync

    fun skills(): SkillServiceAsync

    fun webhooks(): WebhookServiceAsync

    /**
     * Register the end customers that your platform serves, so each request can name who it's for.
     * To get started, see the
     * [User profiles guide](https://platform.claude.com/docs/en/manage-claude/user-profiles).
     */
    fun userProfiles(): UserProfileServiceAsync

    fun dreams(): DreamServiceAsync

    fun tunnels(): TunnelServiceAsync

    fun compliance(): ComplianceServiceAsync

    fun organization(): OrganizationServiceAsync

    fun bedrock(): BedrockServiceAsync

    /** A view of [BetaServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): BetaServiceAsync.WithRawResponse

        fun models(): ModelServiceAsync.WithRawResponse

        fun messages(): MessageServiceAsync.WithRawResponse

        fun agents(): AgentServiceAsync.WithRawResponse

        fun environments(): EnvironmentServiceAsync.WithRawResponse

        fun sessions(): SessionServiceAsync.WithRawResponse

        fun deployments(): DeploymentServiceAsync.WithRawResponse

        fun deploymentRuns(): DeploymentRunServiceAsync.WithRawResponse

        fun vaults(): VaultServiceAsync.WithRawResponse

        fun memoryStores(): MemoryStoreServiceAsync.WithRawResponse

        fun files(): FileServiceAsync.WithRawResponse

        fun skills(): SkillServiceAsync.WithRawResponse

        fun webhooks(): WebhookServiceAsync.WithRawResponse

        /**
         * Register the end customers that your platform serves, so each request can name who it's
         * for. To get started, see the
         * [User profiles guide](https://platform.claude.com/docs/en/manage-claude/user-profiles).
         */
        fun userProfiles(): UserProfileServiceAsync.WithRawResponse

        fun dreams(): DreamServiceAsync.WithRawResponse

        fun tunnels(): TunnelServiceAsync.WithRawResponse

        fun compliance(): ComplianceServiceAsync.WithRawResponse

        fun organization(): OrganizationServiceAsync.WithRawResponse

        fun bedrock(): BedrockServiceAsync.WithRawResponse
    }
}

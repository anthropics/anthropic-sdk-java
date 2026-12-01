package com.anthropic.services.blocking

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.AgentService
import com.anthropic.services.blocking.beta.BedrockService
import com.anthropic.services.blocking.beta.ComplianceService
import com.anthropic.services.blocking.beta.DeploymentRunService
import com.anthropic.services.blocking.beta.DeploymentService
import com.anthropic.services.blocking.beta.DreamService
import com.anthropic.services.blocking.beta.EnvironmentService
import com.anthropic.services.blocking.beta.FileService
import com.anthropic.services.blocking.beta.MemoryStoreService
import com.anthropic.services.blocking.beta.MessageService
import com.anthropic.services.blocking.beta.ModelService
import com.anthropic.services.blocking.beta.OrganizationService
import com.anthropic.services.blocking.beta.SessionService
import com.anthropic.services.blocking.beta.SkillService
import com.anthropic.services.blocking.beta.TunnelService
import com.anthropic.services.blocking.beta.UserProfileService
import com.anthropic.services.blocking.beta.VaultService
import com.anthropic.services.blocking.beta.WebhookService
import java.util.function.Consumer

interface BetaService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BetaService

    fun models(): ModelService

    fun messages(): MessageService

    fun agents(): AgentService

    fun environments(): EnvironmentService

    fun sessions(): SessionService

    fun deployments(): DeploymentService

    fun deploymentRuns(): DeploymentRunService

    fun vaults(): VaultService

    fun memoryStores(): MemoryStoreService

    fun files(): FileService

    fun skills(): SkillService

    fun webhooks(): WebhookService

    /**
     * Register the end customers that your platform serves, so each request can name who it's for.
     * To get started, see the
     * [User profiles guide](https://platform.claude.com/docs/en/manage-claude/user-profiles).
     */
    fun userProfiles(): UserProfileService

    fun dreams(): DreamService

    fun tunnels(): TunnelService

    fun compliance(): ComplianceService

    fun organization(): OrganizationService

    fun bedrock(): BedrockService

    /** A view of [BetaService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): BetaService.WithRawResponse

        fun models(): ModelService.WithRawResponse

        fun messages(): MessageService.WithRawResponse

        fun agents(): AgentService.WithRawResponse

        fun environments(): EnvironmentService.WithRawResponse

        fun sessions(): SessionService.WithRawResponse

        fun deployments(): DeploymentService.WithRawResponse

        fun deploymentRuns(): DeploymentRunService.WithRawResponse

        fun vaults(): VaultService.WithRawResponse

        fun memoryStores(): MemoryStoreService.WithRawResponse

        fun files(): FileService.WithRawResponse

        fun skills(): SkillService.WithRawResponse

        fun webhooks(): WebhookService.WithRawResponse

        /**
         * Register the end customers that your platform serves, so each request can name who it's
         * for. To get started, see the
         * [User profiles guide](https://platform.claude.com/docs/en/manage-claude/user-profiles).
         */
        fun userProfiles(): UserProfileService.WithRawResponse

        fun dreams(): DreamService.WithRawResponse

        fun tunnels(): TunnelService.WithRawResponse

        fun compliance(): ComplianceService.WithRawResponse

        fun organization(): OrganizationService.WithRawResponse

        fun bedrock(): BedrockService.WithRawResponse
    }
}

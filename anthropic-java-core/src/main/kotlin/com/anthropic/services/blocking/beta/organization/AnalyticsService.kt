package com.anthropic.services.blocking.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.organization.analytics.AppService
import com.anthropic.services.blocking.beta.organization.analytics.ArtifactService
import com.anthropic.services.blocking.beta.organization.analytics.ConnectorService
import com.anthropic.services.blocking.beta.organization.analytics.CostReportService
import com.anthropic.services.blocking.beta.organization.analytics.CostService
import com.anthropic.services.blocking.beta.organization.analytics.PluginService
import com.anthropic.services.blocking.beta.organization.analytics.ProjectService
import com.anthropic.services.blocking.beta.organization.analytics.SkillService
import com.anthropic.services.blocking.beta.organization.analytics.SummaryService
import com.anthropic.services.blocking.beta.organization.analytics.UsageReportService
import com.anthropic.services.blocking.beta.organization.analytics.UsageService
import com.anthropic.services.blocking.beta.organization.analytics.UserCostReportService
import com.anthropic.services.blocking.beta.organization.analytics.UserService
import com.anthropic.services.blocking.beta.organization.analytics.UserUsageReportService
import java.util.function.Consumer

interface AnalyticsService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AnalyticsService

    fun summaries(): SummaryService

    fun users(): UserService

    fun apps(): AppService

    fun projects(): ProjectService

    fun connectors(): ConnectorService

    fun plugins(): PluginService

    fun skills(): SkillService

    fun artifacts(): ArtifactService

    fun usage(): UsageService

    fun cost(): CostService

    fun usageReport(): UsageReportService

    fun userUsageReport(): UserUsageReportService

    fun costReport(): CostReportService

    fun userCostReport(): UserCostReportService

    /** A view of [AnalyticsService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AnalyticsService.WithRawResponse

        fun summaries(): SummaryService.WithRawResponse

        fun users(): UserService.WithRawResponse

        fun apps(): AppService.WithRawResponse

        fun projects(): ProjectService.WithRawResponse

        fun connectors(): ConnectorService.WithRawResponse

        fun plugins(): PluginService.WithRawResponse

        fun skills(): SkillService.WithRawResponse

        fun artifacts(): ArtifactService.WithRawResponse

        fun usage(): UsageService.WithRawResponse

        fun cost(): CostService.WithRawResponse

        fun usageReport(): UsageReportService.WithRawResponse

        fun userUsageReport(): UserUsageReportService.WithRawResponse

        fun costReport(): CostReportService.WithRawResponse

        fun userCostReport(): UserCostReportService.WithRawResponse
    }
}

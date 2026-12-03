package com.anthropic.services.blocking.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.services.blocking.beta.organization.analytics.AppService
import com.anthropic.services.blocking.beta.organization.analytics.AppServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.ArtifactService
import com.anthropic.services.blocking.beta.organization.analytics.ArtifactServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.ConnectorService
import com.anthropic.services.blocking.beta.organization.analytics.ConnectorServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.CostReportService
import com.anthropic.services.blocking.beta.organization.analytics.CostReportServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.CostService
import com.anthropic.services.blocking.beta.organization.analytics.CostServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.PluginService
import com.anthropic.services.blocking.beta.organization.analytics.PluginServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.ProjectService
import com.anthropic.services.blocking.beta.organization.analytics.ProjectServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.SkillService
import com.anthropic.services.blocking.beta.organization.analytics.SkillServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.SummaryService
import com.anthropic.services.blocking.beta.organization.analytics.SummaryServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.UsageReportService
import com.anthropic.services.blocking.beta.organization.analytics.UsageReportServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.UsageService
import com.anthropic.services.blocking.beta.organization.analytics.UsageServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.UserCostReportService
import com.anthropic.services.blocking.beta.organization.analytics.UserCostReportServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.UserService
import com.anthropic.services.blocking.beta.organization.analytics.UserServiceImpl
import com.anthropic.services.blocking.beta.organization.analytics.UserUsageReportService
import com.anthropic.services.blocking.beta.organization.analytics.UserUsageReportServiceImpl
import java.util.function.Consumer

class AnalyticsServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    AnalyticsService {

    private val withRawResponse: AnalyticsService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val summaries: SummaryService by lazy { SummaryServiceImpl(clientOptions) }

    private val users: UserService by lazy { UserServiceImpl(clientOptions) }

    private val apps: AppService by lazy { AppServiceImpl(clientOptions) }

    private val projects: ProjectService by lazy { ProjectServiceImpl(clientOptions) }

    private val connectors: ConnectorService by lazy { ConnectorServiceImpl(clientOptions) }

    private val plugins: PluginService by lazy { PluginServiceImpl(clientOptions) }

    private val skills: SkillService by lazy { SkillServiceImpl(clientOptions) }

    private val artifacts: ArtifactService by lazy { ArtifactServiceImpl(clientOptions) }

    private val usage: UsageService by lazy { UsageServiceImpl(clientOptions) }

    private val cost: CostService by lazy { CostServiceImpl(clientOptions) }

    private val usageReport: UsageReportService by lazy { UsageReportServiceImpl(clientOptions) }

    private val userUsageReport: UserUsageReportService by lazy {
        UserUsageReportServiceImpl(clientOptions)
    }

    private val costReport: CostReportService by lazy { CostReportServiceImpl(clientOptions) }

    private val userCostReport: UserCostReportService by lazy {
        UserCostReportServiceImpl(clientOptions)
    }

    override fun withRawResponse(): AnalyticsService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AnalyticsService =
        AnalyticsServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun summaries(): SummaryService = summaries

    override fun users(): UserService = users

    override fun apps(): AppService = apps

    override fun projects(): ProjectService = projects

    override fun connectors(): ConnectorService = connectors

    override fun plugins(): PluginService = plugins

    override fun skills(): SkillService = skills

    override fun artifacts(): ArtifactService = artifacts

    override fun usage(): UsageService = usage

    override fun cost(): CostService = cost

    override fun usageReport(): UsageReportService = usageReport

    override fun userUsageReport(): UserUsageReportService = userUsageReport

    override fun costReport(): CostReportService = costReport

    override fun userCostReport(): UserCostReportService = userCostReport

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AnalyticsService.WithRawResponse {

        private val summaries: SummaryService.WithRawResponse by lazy {
            SummaryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val users: UserService.WithRawResponse by lazy {
            UserServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val apps: AppService.WithRawResponse by lazy {
            AppServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val projects: ProjectService.WithRawResponse by lazy {
            ProjectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val connectors: ConnectorService.WithRawResponse by lazy {
            ConnectorServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val plugins: PluginService.WithRawResponse by lazy {
            PluginServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val skills: SkillService.WithRawResponse by lazy {
            SkillServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val artifacts: ArtifactService.WithRawResponse by lazy {
            ArtifactServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val usage: UsageService.WithRawResponse by lazy {
            UsageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val cost: CostService.WithRawResponse by lazy {
            CostServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val usageReport: UsageReportService.WithRawResponse by lazy {
            UsageReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val userUsageReport: UserUsageReportService.WithRawResponse by lazy {
            UserUsageReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val costReport: CostReportService.WithRawResponse by lazy {
            CostReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val userCostReport: UserCostReportService.WithRawResponse by lazy {
            UserCostReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AnalyticsService.WithRawResponse =
            AnalyticsServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun summaries(): SummaryService.WithRawResponse = summaries

        override fun users(): UserService.WithRawResponse = users

        override fun apps(): AppService.WithRawResponse = apps

        override fun projects(): ProjectService.WithRawResponse = projects

        override fun connectors(): ConnectorService.WithRawResponse = connectors

        override fun plugins(): PluginService.WithRawResponse = plugins

        override fun skills(): SkillService.WithRawResponse = skills

        override fun artifacts(): ArtifactService.WithRawResponse = artifacts

        override fun usage(): UsageService.WithRawResponse = usage

        override fun cost(): CostService.WithRawResponse = cost

        override fun usageReport(): UsageReportService.WithRawResponse = usageReport

        override fun userUsageReport(): UserUsageReportService.WithRawResponse = userUsageReport

        override fun costReport(): CostReportService.WithRawResponse = costReport

        override fun userCostReport(): UserCostReportService.WithRawResponse = userCostReport
    }
}

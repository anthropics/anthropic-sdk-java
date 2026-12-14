package com.anthropic.services.blocking.beta.organization.plugins

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.plugins.BetaPluginInstallationPreference
import com.anthropic.models.beta.organization.plugins.installationsettings.InstallationSettingRemoveParams
import com.anthropic.models.beta.organization.plugins.installationsettings.InstallationSettingUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class InstallationSettingServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun update() {
        val installationSettingService =
            client.beta().organization().plugins().installationSettings().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaPluginInstallationSetting =
            installationSettingService.update(
                InstallationSettingUpdateParams.builder()
                    .pluginId("plugin_id")
                    .target("target")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .installationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                    .build()
            )

        betaPluginInstallationSetting.validate()
    }

    @Test
    fun list() {
        val installationSettingService =
            client.beta().organization().plugins().installationSettings().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = installationSettingService.list("plugin_id")

        page.response().validate()
    }

    @Test
    fun remove() {
        val installationSettingService =
            client.beta().organization().plugins().installationSettings().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaDeletedPluginInstallationSetting =
            installationSettingService.remove(
                InstallationSettingRemoveParams.builder()
                    .pluginId("plugin_id")
                    .target("target")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaDeletedPluginInstallationSetting.validate()
    }
}

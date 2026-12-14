package com.anthropic.services.blocking.organization.plugins

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.organization.plugins.PluginInstallationPreference
import com.anthropic.models.organization.plugins.installationsettings.InstallationSettingRemoveParams
import com.anthropic.models.organization.plugins.installationsettings.InstallationSettingUpdateParams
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
        val installationSettingService = client.organization().plugins().installationSettings()

        val pluginInstallationSetting =
            installationSettingService.update(
                InstallationSettingUpdateParams.builder()
                    .pluginId("plugin_id")
                    .target("target")
                    .installationPreference(PluginInstallationPreference.AUTO_INSTALL)
                    .build()
            )

        pluginInstallationSetting.validate()
    }

    @Test
    fun list() {
        val installationSettingService = client.organization().plugins().installationSettings()

        val page = installationSettingService.list("plugin_id")

        page.response().validate()
    }

    @Test
    fun remove() {
        val installationSettingService = client.organization().plugins().installationSettings()

        val deletedPluginInstallationSetting =
            installationSettingService.remove(
                InstallationSettingRemoveParams.builder()
                    .pluginId("plugin_id")
                    .target("target")
                    .build()
            )

        deletedPluginInstallationSetting.validate()
    }
}

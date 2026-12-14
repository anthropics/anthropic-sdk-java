package com.anthropic.services.async.organization.plugins

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.organization.plugins.PluginInstallationPreference
import com.anthropic.models.organization.plugins.installationsettings.InstallationSettingRemoveParams
import com.anthropic.models.organization.plugins.installationsettings.InstallationSettingUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class InstallationSettingServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun update() {
        val installationSettingServiceAsync = client.organization().plugins().installationSettings()

        val pluginInstallationSettingFuture =
            installationSettingServiceAsync.update(
                InstallationSettingUpdateParams.builder()
                    .pluginId("plugin_id")
                    .target("target")
                    .installationPreference(PluginInstallationPreference.AUTO_INSTALL)
                    .build()
            )

        val pluginInstallationSetting = pluginInstallationSettingFuture.get()
        pluginInstallationSetting.validate()
    }

    @Test
    fun list() {
        val installationSettingServiceAsync = client.organization().plugins().installationSettings()

        val pageFuture = installationSettingServiceAsync.list("plugin_id")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun remove() {
        val installationSettingServiceAsync = client.organization().plugins().installationSettings()

        val deletedPluginInstallationSettingFuture =
            installationSettingServiceAsync.remove(
                InstallationSettingRemoveParams.builder()
                    .pluginId("plugin_id")
                    .target("target")
                    .build()
            )

        val deletedPluginInstallationSetting = deletedPluginInstallationSettingFuture.get()
        deletedPluginInstallationSetting.validate()
    }
}

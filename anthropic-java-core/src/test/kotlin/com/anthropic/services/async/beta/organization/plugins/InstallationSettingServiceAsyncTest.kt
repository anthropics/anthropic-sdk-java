package com.anthropic.services.async.beta.organization.plugins

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.plugins.BetaPluginInstallationPreference
import com.anthropic.models.beta.organization.plugins.installationsettings.InstallationSettingRemoveParams
import com.anthropic.models.beta.organization.plugins.installationsettings.InstallationSettingUpdateParams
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
        val installationSettingServiceAsync =
            client.beta().organization().plugins().installationSettings().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaPluginInstallationSettingFuture =
            installationSettingServiceAsync.update(
                InstallationSettingUpdateParams.builder()
                    .pluginId("plugin_id")
                    .target("target")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .installationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                    .build()
            )

        val betaPluginInstallationSetting = betaPluginInstallationSettingFuture.get()
        betaPluginInstallationSetting.validate()
    }

    @Test
    fun list() {
        val installationSettingServiceAsync =
            client.beta().organization().plugins().installationSettings().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = installationSettingServiceAsync.list("plugin_id")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun remove() {
        val installationSettingServiceAsync =
            client.beta().organization().plugins().installationSettings().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaDeletedPluginInstallationSettingFuture =
            installationSettingServiceAsync.remove(
                InstallationSettingRemoveParams.builder()
                    .pluginId("plugin_id")
                    .target("target")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaDeletedPluginInstallationSetting = betaDeletedPluginInstallationSettingFuture.get()
        betaDeletedPluginInstallationSetting.validate()
    }
}

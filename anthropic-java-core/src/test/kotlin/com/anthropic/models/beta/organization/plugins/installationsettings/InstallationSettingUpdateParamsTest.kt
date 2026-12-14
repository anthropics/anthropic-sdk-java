package com.anthropic.models.beta.organization.plugins.installationsettings

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.plugins.BetaPluginInstallationPreference
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InstallationSettingUpdateParamsTest {

    @Test
    fun create() {
        InstallationSettingUpdateParams.builder()
            .pluginId("plugin_id")
            .target("target")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .installationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            InstallationSettingUpdateParams.builder()
                .pluginId("plugin_id")
                .target("target")
                .installationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("plugin_id")
        assertThat(params._pathParam(1)).isEqualTo("target")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            InstallationSettingUpdateParams.builder()
                .pluginId("plugin_id")
                .target("target")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .installationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put("anthropic-beta", listOf("computer-use-2024-10-22").joinToString(","))
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            InstallationSettingUpdateParams.builder()
                .pluginId("plugin_id")
                .target("target")
                .installationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            InstallationSettingUpdateParams.builder()
                .pluginId("plugin_id")
                .target("target")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .installationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        val body = params._body()

        assertThat(body.installationPreference())
            .isEqualTo(BetaPluginInstallationPreference.AUTO_INSTALL)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            InstallationSettingUpdateParams.builder()
                .pluginId("plugin_id")
                .target("target")
                .installationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        val body = params._body()

        assertThat(body.installationPreference())
            .isEqualTo(BetaPluginInstallationPreference.AUTO_INSTALL)
    }
}

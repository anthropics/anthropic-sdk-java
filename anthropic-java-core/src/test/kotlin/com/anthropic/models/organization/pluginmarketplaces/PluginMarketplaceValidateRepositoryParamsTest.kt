package com.anthropic.models.organization.pluginmarketplaces

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceValidateRepositoryParamsTest {

    @Test
    fun create() {
        PluginMarketplaceValidateRepositoryParams.builder()
            .repositoryUrl("https://github.com/example-org/example-marketplace")
            .ref("main")
            .build()
    }

    @Test
    fun body() {
        val params =
            PluginMarketplaceValidateRepositoryParams.builder()
                .repositoryUrl("https://github.com/example-org/example-marketplace")
                .ref("main")
                .build()

        val body = params._body()

        assertThat(body.repositoryUrl())
            .isEqualTo("https://github.com/example-org/example-marketplace")
        assertThat(body.ref()).contains("main")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            PluginMarketplaceValidateRepositoryParams.builder()
                .repositoryUrl("https://github.com/example-org/example-marketplace")
                .build()

        val body = params._body()

        assertThat(body.repositoryUrl())
            .isEqualTo("https://github.com/example-org/example-marketplace")
    }
}

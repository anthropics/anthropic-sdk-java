package com.anthropic.models.organization.plugins.versions

import com.anthropic.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VersionDownloadParamsTest {

    @Test
    fun create() {
        VersionDownloadParams.builder()
            .pluginId("plugin_id")
            .version("version")
            .organizationId("organization_id")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            VersionDownloadParams.builder().pluginId("plugin_id").version("version").build()

        assertThat(params._pathParam(0)).isEqualTo("plugin_id")
        assertThat(params._pathParam(1)).isEqualTo("version")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            VersionDownloadParams.builder()
                .pluginId("plugin_id")
                .version("version")
                .organizationId("organization_id")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("organization_id", "organization_id").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            VersionDownloadParams.builder().pluginId("plugin_id").version("version").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

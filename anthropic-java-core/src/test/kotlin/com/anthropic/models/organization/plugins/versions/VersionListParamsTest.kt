package com.anthropic.models.organization.plugins.versions

import com.anthropic.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VersionListParamsTest {

    @Test
    fun create() {
        VersionListParams.builder()
            .pluginId("plugin_id")
            .limit(1L)
            .organizationId("organization_id")
            .page("page")
            .build()
    }

    @Test
    fun pathParams() {
        val params = VersionListParams.builder().pluginId("plugin_id").build()

        assertThat(params._pathParam(0)).isEqualTo("plugin_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            VersionListParams.builder()
                .pluginId("plugin_id")
                .limit(1L)
                .organizationId("organization_id")
                .page("page")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("limit", "1")
                    .put("organization_id", "organization_id")
                    .put("page", "page")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = VersionListParams.builder().pluginId("plugin_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

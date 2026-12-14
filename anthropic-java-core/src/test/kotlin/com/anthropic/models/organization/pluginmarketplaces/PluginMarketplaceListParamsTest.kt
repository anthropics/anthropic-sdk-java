package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.http.QueryParams
import com.anthropic.models.organization.plugins.PluginOwnerType
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceListParamsTest {

    @Test
    fun create() {
        PluginMarketplaceListParams.builder()
            .limit(1L)
            .organizationId("organization_id")
            .ownerType(PluginOwnerType.ORGANIZATION)
            .page("page")
            .source(PluginMarketplaceSource.DIRECTORY)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            PluginMarketplaceListParams.builder()
                .limit(1L)
                .organizationId("organization_id")
                .ownerType(PluginOwnerType.ORGANIZATION)
                .page("page")
                .source(PluginMarketplaceSource.DIRECTORY)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("limit", "1")
                    .put("organization_id", "organization_id")
                    .put("owner_type", "organization")
                    .put("page", "page")
                    .put("source", "directory")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = PluginMarketplaceListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

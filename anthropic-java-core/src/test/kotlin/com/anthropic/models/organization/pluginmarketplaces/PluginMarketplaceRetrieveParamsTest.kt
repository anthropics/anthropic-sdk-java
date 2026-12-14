package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceRetrieveParamsTest {

    @Test
    fun create() {
        PluginMarketplaceRetrieveParams.builder()
            .marketplaceId("marketplace_id")
            .organizationId("organization_id")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            PluginMarketplaceRetrieveParams.builder().marketplaceId("marketplace_id").build()

        assertThat(params._pathParam(0)).isEqualTo("marketplace_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            PluginMarketplaceRetrieveParams.builder()
                .marketplaceId("marketplace_id")
                .organizationId("organization_id")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("organization_id", "organization_id").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            PluginMarketplaceRetrieveParams.builder().marketplaceId("marketplace_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

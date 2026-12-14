package com.anthropic.models.organization.plugins

import com.anthropic.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginListParamsTest {

    @Test
    fun create() {
        PluginListParams.builder()
            .createdAtGt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .limit(1L)
            .marketplaceId("marketplace_id")
            .organizationId("organization_id")
            .ownerType(PluginOwnerType.ORGANIZATION)
            .ownerUserId("owner_user_id")
            .page("page")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            PluginListParams.builder()
                .createdAtGt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .limit(1L)
                .marketplaceId("marketplace_id")
                .organizationId("organization_id")
                .ownerType(PluginOwnerType.ORGANIZATION)
                .ownerUserId("owner_user_id")
                .page("page")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("created_at[gt]", "2019-12-27T18:11:19.117Z")
                    .put("created_at[gte]", "2019-12-27T18:11:19.117Z")
                    .put("created_at[lt]", "2019-12-27T18:11:19.117Z")
                    .put("created_at[lte]", "2019-12-27T18:11:19.117Z")
                    .put("limit", "1")
                    .put("marketplace_id", "marketplace_id")
                    .put("organization_id", "organization_id")
                    .put("owner_type", "organization")
                    .put("owner_user_id", "owner_user_id")
                    .put("page", "page")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = PluginListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

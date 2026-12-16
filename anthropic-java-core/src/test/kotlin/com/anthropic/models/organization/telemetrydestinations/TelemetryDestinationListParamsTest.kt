package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationListParamsTest {

    @Test
    fun create() {
        TelemetryDestinationListParams.builder()
            .limit(0)
            .page("page")
            .addWorkspaceId("string")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            TelemetryDestinationListParams.builder()
                .limit(0)
                .page("page")
                .addWorkspaceId("string")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("limit", "0")
                    .put("page", "page")
                    .put("workspace_ids[]", "string")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = TelemetryDestinationListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

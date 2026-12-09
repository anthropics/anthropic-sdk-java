package com.anthropic.models.beta.organization.analytics.artifacts

import com.anthropic.core.http.QueryParams
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsArtifactGroupBy
import java.time.LocalDate
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ArtifactListParamsTest {

    @Test
    fun create() {
        ArtifactListParams.builder()
            .date(LocalDate.parse("2026-09-01"))
            .addFilter("string")
            .addGroupBy(BetaAnalyticsArtifactGroupBy.PRODUCT)
            .limit(1L)
            .page("page")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            ArtifactListParams.builder()
                .date(LocalDate.parse("2026-09-01"))
                .addFilter("string")
                .addGroupBy(BetaAnalyticsArtifactGroupBy.PRODUCT)
                .limit(1L)
                .page("page")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("date", "2026-09-01")
                    .put("filter[]", "string")
                    .put("group_by[]", "product")
                    .put("limit", "1")
                    .put("page", "page")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ArtifactListParams.builder().date(LocalDate.parse("2026-09-01")).build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("date", "2026-09-01").build())
    }
}

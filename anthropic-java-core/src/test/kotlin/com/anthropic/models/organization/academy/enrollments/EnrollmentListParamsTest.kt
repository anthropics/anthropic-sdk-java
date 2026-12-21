package com.anthropic.models.organization.academy.enrollments

import com.anthropic.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EnrollmentListParamsTest {

    @Test
    fun create() {
        EnrollmentListParams.builder()
            .limit(1L)
            .order(EnrollmentListParams.Order.ASC)
            .orderBy(EnrollmentListParams.OrderBy.CREATED_AT)
            .page("x")
            .updatedAtGt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .updatedAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .updatedAtLt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .updatedAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            EnrollmentListParams.builder()
                .limit(1L)
                .order(EnrollmentListParams.Order.ASC)
                .orderBy(EnrollmentListParams.OrderBy.CREATED_AT)
                .page("x")
                .updatedAtGt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .updatedAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .updatedAtLt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .updatedAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("limit", "1")
                    .put("order", "asc")
                    .put("order_by", "created_at")
                    .put("page", "x")
                    .put("updated_at[gt]", "2019-12-27T18:11:19.117Z")
                    .put("updated_at[gte]", "2019-12-27T18:11:19.117Z")
                    .put("updated_at[lt]", "2019-12-27T18:11:19.117Z")
                    .put("updated_at[lte]", "2019-12-27T18:11:19.117Z")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = EnrollmentListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

package com.anthropic.models.organization.workspaces

import com.anthropic.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WorkspaceListParamsTest {

    @Test
    fun create() {
        WorkspaceListParams.builder()
            .afterId("after_id")
            .beforeId("before_id")
            .addId("string")
            .includeArchived(true)
            .includeDefault(true)
            .limit(1L)
            .addUserProfileId("string")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            WorkspaceListParams.builder()
                .afterId("after_id")
                .beforeId("before_id")
                .addId("string")
                .includeArchived(true)
                .includeDefault(true)
                .limit(1L)
                .addUserProfileId("string")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("after_id", "after_id")
                    .put("before_id", "before_id")
                    .put("ids[]", "string")
                    .put("include_archived", "true")
                    .put("include_default", "true")
                    .put("limit", "1")
                    .put("user_profile_ids[]", "string")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = WorkspaceListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}

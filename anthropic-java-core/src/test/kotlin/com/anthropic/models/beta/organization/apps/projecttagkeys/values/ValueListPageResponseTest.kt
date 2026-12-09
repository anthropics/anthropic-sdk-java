package com.anthropic.models.beta.organization.apps.projecttagkeys.values

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ValueListPageResponseTest {

    @Test
    fun create() {
        val valueListPageResponse =
            ValueListPageResponse.builder()
                .addData(
                    BetaProjectTagValue.builder()
                        .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .projectTagKeyId("project_tag_key_id")
                        .value("value")
                        .build()
                )
                .nextPage("next_page")
                .build()

        assertThat(valueListPageResponse.data())
            .containsExactly(
                BetaProjectTagValue.builder()
                    .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .projectTagKeyId("project_tag_key_id")
                    .value("value")
                    .build()
            )
        assertThat(valueListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val valueListPageResponse =
            ValueListPageResponse.builder()
                .addData(
                    BetaProjectTagValue.builder()
                        .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .projectTagKeyId("project_tag_key_id")
                        .value("value")
                        .build()
                )
                .nextPage("next_page")
                .build()

        val roundtrippedValueListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(valueListPageResponse),
                jacksonTypeRef<ValueListPageResponse>(),
            )

        assertThat(roundtrippedValueListPageResponse).isEqualTo(valueListPageResponse)
    }
}

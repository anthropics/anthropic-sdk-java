package com.anthropic.models.beta.organization.apps.projecttagkeys.values

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaProjectTagValueTest {

    @Test
    fun create() {
        val betaProjectTagValue =
            BetaProjectTagValue.builder()
                .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .projectTagKeyId("project_tag_key_id")
                .value("value")
                .build()

        assertThat(betaProjectTagValue.archivedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaProjectTagValue.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaProjectTagValue.projectTagKeyId()).isEqualTo("project_tag_key_id")
        assertThat(betaProjectTagValue.value()).isEqualTo("value")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaProjectTagValue =
            BetaProjectTagValue.builder()
                .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .projectTagKeyId("project_tag_key_id")
                .value("value")
                .build()

        val roundtrippedBetaProjectTagValue =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaProjectTagValue),
                jacksonTypeRef<BetaProjectTagValue>(),
            )

        assertThat(roundtrippedBetaProjectTagValue).isEqualTo(betaProjectTagValue)
    }
}

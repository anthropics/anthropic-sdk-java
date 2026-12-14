package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaProjectTagKeyTest {

    @Test
    fun create() {
        val betaProjectTagKey =
            BetaProjectTagKey.builder()
                .id("id")
                .allowAnyValue(true)
                .allowOnChatsAndSessions(true)
                .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .key("key")
                .build()

        assertThat(betaProjectTagKey.id()).isEqualTo("id")
        assertThat(betaProjectTagKey.allowAnyValue()).isEqualTo(true)
        assertThat(betaProjectTagKey.allowOnChatsAndSessions()).isEqualTo(true)
        assertThat(betaProjectTagKey.archivedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaProjectTagKey.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaProjectTagKey.key()).isEqualTo("key")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaProjectTagKey =
            BetaProjectTagKey.builder()
                .id("id")
                .allowAnyValue(true)
                .allowOnChatsAndSessions(true)
                .archivedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .key("key")
                .build()

        val roundtrippedBetaProjectTagKey =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaProjectTagKey),
                jacksonTypeRef<BetaProjectTagKey>(),
            )

        assertThat(roundtrippedBetaProjectTagKey).isEqualTo(betaProjectTagKey)
    }
}

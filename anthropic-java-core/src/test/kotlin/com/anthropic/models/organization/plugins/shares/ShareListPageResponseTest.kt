package com.anthropic.models.organization.plugins.shares

import com.anthropic.core.jsonMapper
import com.anthropic.models.organization.plugins.PluginTargetOrganization
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ShareListPageResponseTest {

    @Test
    fun create() {
        val shareListPageResponse =
            ShareListPageResponse.builder()
                .addData(
                    PluginShare.builder()
                        .grantedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                        .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                        .target(PluginTargetOrganization.builder().build())
                        .build()
                )
                .nextPage("page_MjAyNi0wOS0xNlQxNDowNTowOVo")
                .build()

        assertThat(shareListPageResponse.data())
            .containsExactly(
                PluginShare.builder()
                    .grantedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                    .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                    .target(PluginTargetOrganization.builder().build())
                    .build()
            )
        assertThat(shareListPageResponse.nextPage()).contains("page_MjAyNi0wOS0xNlQxNDowNTowOVo")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val shareListPageResponse =
            ShareListPageResponse.builder()
                .addData(
                    PluginShare.builder()
                        .grantedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                        .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                        .target(PluginTargetOrganization.builder().build())
                        .build()
                )
                .nextPage("page_MjAyNi0wOS0xNlQxNDowNTowOVo")
                .build()

        val roundtrippedShareListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(shareListPageResponse),
                jacksonTypeRef<ShareListPageResponse>(),
            )

        assertThat(roundtrippedShareListPageResponse).isEqualTo(shareListPageResponse)
    }
}

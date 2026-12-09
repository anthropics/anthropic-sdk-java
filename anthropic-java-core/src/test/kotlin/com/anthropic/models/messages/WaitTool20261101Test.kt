package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WaitTool20261101Test {

    @Test
    fun create() {
        val waitTool20261101 =
            WaitTool20261101.builder()
                .cacheControl(
                    CacheControlEphemeral.builder().ttl(CacheControlEphemeral.Ttl.TTL_5M).build()
                )
                .maxWaitSeconds(1L)
                .build()

        assertThat(waitTool20261101.cacheControl())
            .contains(CacheControlEphemeral.builder().ttl(CacheControlEphemeral.Ttl.TTL_5M).build())
        assertThat(waitTool20261101.maxWaitSeconds()).contains(1L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val waitTool20261101 =
            WaitTool20261101.builder()
                .cacheControl(
                    CacheControlEphemeral.builder().ttl(CacheControlEphemeral.Ttl.TTL_5M).build()
                )
                .maxWaitSeconds(1L)
                .build()

        val roundtrippedWaitTool20261101 =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(waitTool20261101),
                jacksonTypeRef<WaitTool20261101>(),
            )

        assertThat(roundtrippedWaitTool20261101).isEqualTo(waitTool20261101)
    }
}

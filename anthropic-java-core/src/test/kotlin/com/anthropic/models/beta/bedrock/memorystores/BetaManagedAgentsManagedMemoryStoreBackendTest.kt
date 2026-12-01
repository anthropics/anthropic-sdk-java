package com.anthropic.models.beta.bedrock.memorystores

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsManagedMemoryStoreBackendTest {

    @Test
    fun create() {
        val betaManagedAgentsManagedMemoryStoreBackend =
            BetaManagedAgentsManagedMemoryStoreBackend.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsManagedMemoryStoreBackend =
            BetaManagedAgentsManagedMemoryStoreBackend.builder().build()

        val roundtrippedBetaManagedAgentsManagedMemoryStoreBackend =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsManagedMemoryStoreBackend),
                jacksonTypeRef<BetaManagedAgentsManagedMemoryStoreBackend>(),
            )

        assertThat(roundtrippedBetaManagedAgentsManagedMemoryStoreBackend)
            .isEqualTo(betaManagedAgentsManagedMemoryStoreBackend)
    }
}

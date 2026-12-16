package com.anthropic.models.beta.organization.workspaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaNoStorageTest {

    @Test
    fun create() {
        val betaNoStorage = BetaNoStorage.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaNoStorage = BetaNoStorage.builder().build()

        val roundtrippedBetaNoStorage =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaNoStorage),
                jacksonTypeRef<BetaNoStorage>(),
            )

        assertThat(roundtrippedBetaNoStorage).isEqualTo(betaNoStorage)
    }
}

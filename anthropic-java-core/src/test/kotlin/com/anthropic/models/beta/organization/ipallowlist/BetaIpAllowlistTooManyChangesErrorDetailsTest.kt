package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistTooManyChangesErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistTooManyChangesErrorDetails =
            BetaIpAllowlistTooManyChangesErrorDetails.builder()
                .added(0L)
                .maxChanges(0L)
                .removed(0L)
                .build()

        assertThat(betaIpAllowlistTooManyChangesErrorDetails.added()).isEqualTo(0L)
        assertThat(betaIpAllowlistTooManyChangesErrorDetails.maxChanges()).isEqualTo(0L)
        assertThat(betaIpAllowlistTooManyChangesErrorDetails.removed()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistTooManyChangesErrorDetails =
            BetaIpAllowlistTooManyChangesErrorDetails.builder()
                .added(0L)
                .maxChanges(0L)
                .removed(0L)
                .build()

        val roundtrippedBetaIpAllowlistTooManyChangesErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistTooManyChangesErrorDetails),
                jacksonTypeRef<BetaIpAllowlistTooManyChangesErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistTooManyChangesErrorDetails)
            .isEqualTo(betaIpAllowlistTooManyChangesErrorDetails)
    }
}

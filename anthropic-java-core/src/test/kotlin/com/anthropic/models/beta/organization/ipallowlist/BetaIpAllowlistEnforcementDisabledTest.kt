package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistEnforcementDisabledTest {

    @Test
    fun create() {
        val betaIpAllowlistEnforcementDisabled =
            BetaIpAllowlistEnforcementDisabled.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistEnforcementDisabled =
            BetaIpAllowlistEnforcementDisabled.builder().build()

        val roundtrippedBetaIpAllowlistEnforcementDisabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistEnforcementDisabled),
                jacksonTypeRef<BetaIpAllowlistEnforcementDisabled>(),
            )

        assertThat(roundtrippedBetaIpAllowlistEnforcementDisabled)
            .isEqualTo(betaIpAllowlistEnforcementDisabled)
    }
}

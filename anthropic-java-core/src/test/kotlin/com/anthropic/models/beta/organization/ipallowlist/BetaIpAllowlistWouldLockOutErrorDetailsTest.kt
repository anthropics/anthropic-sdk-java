package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistWouldLockOutErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistWouldLockOutErrorDetails =
            BetaIpAllowlistWouldLockOutErrorDetails.of("current_ip")

        assertThat(betaIpAllowlistWouldLockOutErrorDetails.currentIp()).isEqualTo("current_ip")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistWouldLockOutErrorDetails =
            BetaIpAllowlistWouldLockOutErrorDetails.of("current_ip")

        val roundtrippedBetaIpAllowlistWouldLockOutErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistWouldLockOutErrorDetails),
                jacksonTypeRef<BetaIpAllowlistWouldLockOutErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistWouldLockOutErrorDetails)
            .isEqualTo(betaIpAllowlistWouldLockOutErrorDetails)
    }
}

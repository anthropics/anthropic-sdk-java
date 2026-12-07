package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileCyberTierTest {

    @Test
    fun create() {
        val betaUserProfileCyberTier =
            BetaUserProfileCyberTier.of(BetaUserProfileCyberTier.Status.ACTIVE)

        assertThat(betaUserProfileCyberTier.status())
            .isEqualTo(BetaUserProfileCyberTier.Status.ACTIVE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileCyberTier =
            BetaUserProfileCyberTier.of(BetaUserProfileCyberTier.Status.ACTIVE)

        val roundtrippedBetaUserProfileCyberTier =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileCyberTier),
                jacksonTypeRef<BetaUserProfileCyberTier>(),
            )

        assertThat(roundtrippedBetaUserProfileCyberTier).isEqualTo(betaUserProfileCyberTier)
    }
}

package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileEfsFeatureTest {

    @Test
    fun create() {
        val betaUserProfileEfsFeature =
            BetaUserProfileEfsFeature.of(BetaUserProfileEfsFeature.Status.ACTIVE)

        assertThat(betaUserProfileEfsFeature.status())
            .isEqualTo(BetaUserProfileEfsFeature.Status.ACTIVE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileEfsFeature =
            BetaUserProfileEfsFeature.of(BetaUserProfileEfsFeature.Status.ACTIVE)

        val roundtrippedBetaUserProfileEfsFeature =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileEfsFeature),
                jacksonTypeRef<BetaUserProfileEfsFeature>(),
            )

        assertThat(roundtrippedBetaUserProfileEfsFeature).isEqualTo(betaUserProfileEfsFeature)
    }
}

package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileCyberRequirementsTest {

    @Test
    fun create() {
        val betaUserProfileCyberRequirements =
            BetaUserProfileCyberRequirements.builder().dataRetention(true).humanReview(true).build()

        assertThat(betaUserProfileCyberRequirements.dataRetention()).isEqualTo(true)
        assertThat(betaUserProfileCyberRequirements.humanReview()).isEqualTo(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileCyberRequirements =
            BetaUserProfileCyberRequirements.builder().dataRetention(true).humanReview(true).build()

        val roundtrippedBetaUserProfileCyberRequirements =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileCyberRequirements),
                jacksonTypeRef<BetaUserProfileCyberRequirements>(),
            )

        assertThat(roundtrippedBetaUserProfileCyberRequirements)
            .isEqualTo(betaUserProfileCyberRequirements)
    }
}

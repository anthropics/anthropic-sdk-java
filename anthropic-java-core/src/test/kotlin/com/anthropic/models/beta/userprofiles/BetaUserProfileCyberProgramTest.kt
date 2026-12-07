package com.anthropic.models.beta.userprofiles

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileCyberProgramTest {

    @Test
    fun create() {
        val betaUserProfileCyberProgram =
            BetaUserProfileCyberProgram.builder()
                .requirements(
                    BetaUserProfileCyberRequirements.builder()
                        .dataRetention(true)
                        .humanReview(true)
                        .build()
                )
                .status(BetaUserProfileProgramStatus.ACTIVE)
                .tiers(
                    BetaUserProfileCyberProgram.Tiers.builder()
                        .putAdditionalProperty("a", JsonValue.from(mapOf("status" to "inactive")))
                        .putAdditionalProperty("b", JsonValue.from(mapOf("status" to "active")))
                        .putAdditionalProperty("c", JsonValue.from(mapOf("status" to "inactive")))
                        .build()
                )
                .build()

        assertThat(betaUserProfileCyberProgram.requirements())
            .contains(
                BetaUserProfileCyberRequirements.builder()
                    .dataRetention(true)
                    .humanReview(true)
                    .build()
            )
        assertThat(betaUserProfileCyberProgram.status())
            .isEqualTo(BetaUserProfileProgramStatus.ACTIVE)
        assertThat(betaUserProfileCyberProgram.tiers())
            .isEqualTo(
                BetaUserProfileCyberProgram.Tiers.builder()
                    .putAdditionalProperty("a", JsonValue.from(mapOf("status" to "inactive")))
                    .putAdditionalProperty("b", JsonValue.from(mapOf("status" to "active")))
                    .putAdditionalProperty("c", JsonValue.from(mapOf("status" to "inactive")))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileCyberProgram =
            BetaUserProfileCyberProgram.builder()
                .requirements(
                    BetaUserProfileCyberRequirements.builder()
                        .dataRetention(true)
                        .humanReview(true)
                        .build()
                )
                .status(BetaUserProfileProgramStatus.ACTIVE)
                .tiers(
                    BetaUserProfileCyberProgram.Tiers.builder()
                        .putAdditionalProperty("a", JsonValue.from(mapOf("status" to "inactive")))
                        .putAdditionalProperty("b", JsonValue.from(mapOf("status" to "active")))
                        .putAdditionalProperty("c", JsonValue.from(mapOf("status" to "inactive")))
                        .build()
                )
                .build()

        val roundtrippedBetaUserProfileCyberProgram =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileCyberProgram),
                jacksonTypeRef<BetaUserProfileCyberProgram>(),
            )

        assertThat(roundtrippedBetaUserProfileCyberProgram).isEqualTo(betaUserProfileCyberProgram)
    }
}

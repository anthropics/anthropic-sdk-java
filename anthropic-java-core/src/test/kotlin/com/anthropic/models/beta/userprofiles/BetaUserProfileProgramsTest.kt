package com.anthropic.models.beta.userprofiles

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileProgramsTest {

    @Test
    fun create() {
        val betaUserProfilePrograms =
            BetaUserProfilePrograms.builder()
                .cyber(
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
                                .putAdditionalProperty(
                                    "a",
                                    JsonValue.from(mapOf("status" to "inactive")),
                                )
                                .putAdditionalProperty(
                                    "b",
                                    JsonValue.from(mapOf("status" to "active")),
                                )
                                .putAdditionalProperty(
                                    "c",
                                    JsonValue.from(mapOf("status" to "inactive")),
                                )
                                .build()
                        )
                        .build()
                )
                .efs(
                    BetaUserProfileEfsProgram.builder()
                        .features(
                            BetaUserProfileEfsProgram.Features.builder()
                                .putAdditionalProperty(
                                    "data_retention_exemption",
                                    JsonValue.from(mapOf("status" to "inactive")),
                                )
                                .putAdditionalProperty(
                                    "cmek",
                                    JsonValue.from(mapOf("status" to "active")),
                                )
                                .putAdditionalProperty(
                                    "storage",
                                    JsonValue.from(mapOf("status" to "inactive")),
                                )
                                .build()
                        )
                        .status(BetaUserProfileProgramStatus.ACTIVE)
                        .build()
                )
                .build()

        assertThat(betaUserProfilePrograms.cyber())
            .contains(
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
                            .putAdditionalProperty(
                                "a",
                                JsonValue.from(mapOf("status" to "inactive")),
                            )
                            .putAdditionalProperty("b", JsonValue.from(mapOf("status" to "active")))
                            .putAdditionalProperty(
                                "c",
                                JsonValue.from(mapOf("status" to "inactive")),
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(betaUserProfilePrograms.efs())
            .contains(
                BetaUserProfileEfsProgram.builder()
                    .features(
                        BetaUserProfileEfsProgram.Features.builder()
                            .putAdditionalProperty(
                                "data_retention_exemption",
                                JsonValue.from(mapOf("status" to "inactive")),
                            )
                            .putAdditionalProperty(
                                "cmek",
                                JsonValue.from(mapOf("status" to "active")),
                            )
                            .putAdditionalProperty(
                                "storage",
                                JsonValue.from(mapOf("status" to "inactive")),
                            )
                            .build()
                    )
                    .status(BetaUserProfileProgramStatus.ACTIVE)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePrograms =
            BetaUserProfilePrograms.builder()
                .cyber(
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
                                .putAdditionalProperty(
                                    "a",
                                    JsonValue.from(mapOf("status" to "inactive")),
                                )
                                .putAdditionalProperty(
                                    "b",
                                    JsonValue.from(mapOf("status" to "active")),
                                )
                                .putAdditionalProperty(
                                    "c",
                                    JsonValue.from(mapOf("status" to "inactive")),
                                )
                                .build()
                        )
                        .build()
                )
                .efs(
                    BetaUserProfileEfsProgram.builder()
                        .features(
                            BetaUserProfileEfsProgram.Features.builder()
                                .putAdditionalProperty(
                                    "data_retention_exemption",
                                    JsonValue.from(mapOf("status" to "inactive")),
                                )
                                .putAdditionalProperty(
                                    "cmek",
                                    JsonValue.from(mapOf("status" to "active")),
                                )
                                .putAdditionalProperty(
                                    "storage",
                                    JsonValue.from(mapOf("status" to "inactive")),
                                )
                                .build()
                        )
                        .status(BetaUserProfileProgramStatus.ACTIVE)
                        .build()
                )
                .build()

        val roundtrippedBetaUserProfilePrograms =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePrograms),
                jacksonTypeRef<BetaUserProfilePrograms>(),
            )

        assertThat(roundtrippedBetaUserProfilePrograms).isEqualTo(betaUserProfilePrograms)
    }
}

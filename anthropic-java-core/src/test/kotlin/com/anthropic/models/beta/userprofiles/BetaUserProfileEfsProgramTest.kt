package com.anthropic.models.beta.userprofiles

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileEfsProgramTest {

    @Test
    fun create() {
        val betaUserProfileEfsProgram =
            BetaUserProfileEfsProgram.builder()
                .features(
                    BetaUserProfileEfsProgram.Features.builder()
                        .putAdditionalProperty(
                            "data_retention_exemption",
                            JsonValue.from(mapOf("status" to "inactive")),
                        )
                        .putAdditionalProperty("cmek", JsonValue.from(mapOf("status" to "active")))
                        .putAdditionalProperty(
                            "storage",
                            JsonValue.from(mapOf("status" to "inactive")),
                        )
                        .build()
                )
                .status(BetaUserProfileProgramStatus.ACTIVE)
                .build()

        assertThat(betaUserProfileEfsProgram.features())
            .isEqualTo(
                BetaUserProfileEfsProgram.Features.builder()
                    .putAdditionalProperty(
                        "data_retention_exemption",
                        JsonValue.from(mapOf("status" to "inactive")),
                    )
                    .putAdditionalProperty("cmek", JsonValue.from(mapOf("status" to "active")))
                    .putAdditionalProperty("storage", JsonValue.from(mapOf("status" to "inactive")))
                    .build()
            )
        assertThat(betaUserProfileEfsProgram.status())
            .isEqualTo(BetaUserProfileProgramStatus.ACTIVE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileEfsProgram =
            BetaUserProfileEfsProgram.builder()
                .features(
                    BetaUserProfileEfsProgram.Features.builder()
                        .putAdditionalProperty(
                            "data_retention_exemption",
                            JsonValue.from(mapOf("status" to "inactive")),
                        )
                        .putAdditionalProperty("cmek", JsonValue.from(mapOf("status" to "active")))
                        .putAdditionalProperty(
                            "storage",
                            JsonValue.from(mapOf("status" to "inactive")),
                        )
                        .build()
                )
                .status(BetaUserProfileProgramStatus.ACTIVE)
                .build()

        val roundtrippedBetaUserProfileEfsProgram =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileEfsProgram),
                jacksonTypeRef<BetaUserProfileEfsProgram>(),
            )

        assertThat(roundtrippedBetaUserProfileEfsProgram).isEqualTo(betaUserProfileEfsProgram)
    }
}

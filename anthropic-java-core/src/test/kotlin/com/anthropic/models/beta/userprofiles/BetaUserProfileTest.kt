package com.anthropic.models.beta.userprofiles

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileTest {

    @Test
    fun create() {
        val betaUserProfile =
            BetaUserProfile.builder()
                .id("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                .accessType(BetaUserProfile.AccessType.APPLICATION)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .enforcementActions(listOf())
                .enforcementStatus(BetaUserProfileEnforcementStatus.UNRESTRICTED)
                .externalUserDetails(
                    BetaUserProfileExternalUserDetails.builder()
                        .accountStatus(BetaUserProfileExternalUserDetails.AccountStatus.ACTIVE)
                        .country("US")
                        .emailHash(null)
                        .entityType(BetaUserProfileExternalUserDetails.EntityType.BUSINESS)
                        .nameHash(null)
                        .onboardedAt(OffsetDateTime.parse("2024-11-02T08:15:00Z"))
                        .referenceId("user_12345")
                        .build()
                )
                .metadata(BetaUserProfile.Metadata.builder().build())
                .name("Example User")
                .policyAttestations(BetaUserProfile.PolicyAttestations.builder().build())
                .programs(
                    BetaUserProfilePrograms.builder()
                        .cyber(
                            BetaUserProfileCyberProgram.builder()
                                .requirements(null)
                                .status(BetaUserProfileProgramStatus.ACTIVE)
                                .tiers(
                                    BetaUserProfileCyberProgram.Tiers.builder()
                                        .putAdditionalProperty(
                                            "a",
                                            JsonValue.from(mapOf("status" to "inactive")),
                                        )
                                        .putAdditionalProperty(
                                            "b",
                                            JsonValue.from(mapOf("status" to "inactive")),
                                        )
                                        .putAdditionalProperty(
                                            "c",
                                            JsonValue.from(mapOf("status" to "inactive")),
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .efs(null)
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        assertThat(betaUserProfile.id()).isEqualTo("uprof_011CZkZCu8hGbp5mYRQgUmz9")
        assertThat(betaUserProfile.accessType()).isEqualTo(BetaUserProfile.AccessType.APPLICATION)
        assertThat(betaUserProfile.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaUserProfile.enforcementActions()).containsExactly()
        assertThat(betaUserProfile.enforcementStatus())
            .isEqualTo(BetaUserProfileEnforcementStatus.UNRESTRICTED)
        assertThat(betaUserProfile.externalUserDetails())
            .isEqualTo(
                BetaUserProfileExternalUserDetails.builder()
                    .accountStatus(BetaUserProfileExternalUserDetails.AccountStatus.ACTIVE)
                    .country("US")
                    .emailHash(null)
                    .entityType(BetaUserProfileExternalUserDetails.EntityType.BUSINESS)
                    .nameHash(null)
                    .onboardedAt(OffsetDateTime.parse("2024-11-02T08:15:00Z"))
                    .referenceId("user_12345")
                    .build()
            )
        assertThat(betaUserProfile.metadata()).isEqualTo(BetaUserProfile.Metadata.builder().build())
        assertThat(betaUserProfile.name()).contains("Example User")
        assertThat(betaUserProfile.policyAttestations())
            .isEqualTo(BetaUserProfile.PolicyAttestations.builder().build())
        assertThat(betaUserProfile.programs())
            .isEqualTo(
                BetaUserProfilePrograms.builder()
                    .cyber(
                        BetaUserProfileCyberProgram.builder()
                            .requirements(null)
                            .status(BetaUserProfileProgramStatus.ACTIVE)
                            .tiers(
                                BetaUserProfileCyberProgram.Tiers.builder()
                                    .putAdditionalProperty(
                                        "a",
                                        JsonValue.from(mapOf("status" to "inactive")),
                                    )
                                    .putAdditionalProperty(
                                        "b",
                                        JsonValue.from(mapOf("status" to "inactive")),
                                    )
                                    .putAdditionalProperty(
                                        "c",
                                        JsonValue.from(mapOf("status" to "inactive")),
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .efs(null)
                    .build()
            )
        assertThat(betaUserProfile.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfile =
            BetaUserProfile.builder()
                .id("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                .accessType(BetaUserProfile.AccessType.APPLICATION)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .enforcementActions(listOf())
                .enforcementStatus(BetaUserProfileEnforcementStatus.UNRESTRICTED)
                .externalUserDetails(
                    BetaUserProfileExternalUserDetails.builder()
                        .accountStatus(BetaUserProfileExternalUserDetails.AccountStatus.ACTIVE)
                        .country("US")
                        .emailHash(null)
                        .entityType(BetaUserProfileExternalUserDetails.EntityType.BUSINESS)
                        .nameHash(null)
                        .onboardedAt(OffsetDateTime.parse("2024-11-02T08:15:00Z"))
                        .referenceId("user_12345")
                        .build()
                )
                .metadata(BetaUserProfile.Metadata.builder().build())
                .name("Example User")
                .policyAttestations(BetaUserProfile.PolicyAttestations.builder().build())
                .programs(
                    BetaUserProfilePrograms.builder()
                        .cyber(
                            BetaUserProfileCyberProgram.builder()
                                .requirements(null)
                                .status(BetaUserProfileProgramStatus.ACTIVE)
                                .tiers(
                                    BetaUserProfileCyberProgram.Tiers.builder()
                                        .putAdditionalProperty(
                                            "a",
                                            JsonValue.from(mapOf("status" to "inactive")),
                                        )
                                        .putAdditionalProperty(
                                            "b",
                                            JsonValue.from(mapOf("status" to "inactive")),
                                        )
                                        .putAdditionalProperty(
                                            "c",
                                            JsonValue.from(mapOf("status" to "inactive")),
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .efs(null)
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val roundtrippedBetaUserProfile =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfile),
                jacksonTypeRef<BetaUserProfile>(),
            )

        assertThat(roundtrippedBetaUserProfile).isEqualTo(betaUserProfile)
    }
}

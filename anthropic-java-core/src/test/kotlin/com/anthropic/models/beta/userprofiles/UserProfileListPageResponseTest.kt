package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserProfileListPageResponseTest {

    @Test
    fun create() {
        val userProfileListPageResponse =
            UserProfileListPageResponse.builder()
                .addData(
                    BetaUserProfile.builder()
                        .id("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                        .accessType(BetaUserProfile.AccessType.APPLICATION)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .enforcementActions(listOf())
                        .enforcementStatus(BetaUserProfileEnforcementStatus.UNRESTRICTED)
                        .externalUserDetails(
                            BetaUserProfileExternalUserDetails.builder()
                                .accountStatus(
                                    BetaUserProfileExternalUserDetails.AccountStatus.ACTIVE
                                )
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
                                        .tiers(BetaUserProfileCyberProgram.Tiers.builder().build())
                                        .build()
                                )
                                .efs(null)
                                .build()
                        )
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .nextPage("page_MjAyNS0wNS0xNFQwMDowMDowMFo=")
                .build()

        assertThat(userProfileListPageResponse.data())
            .containsExactly(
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
                                    .tiers(BetaUserProfileCyberProgram.Tiers.builder().build())
                                    .build()
                            )
                            .efs(null)
                            .build()
                    )
                    .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )
        assertThat(userProfileListPageResponse.nextPage())
            .contains("page_MjAyNS0wNS0xNFQwMDowMDowMFo=")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userProfileListPageResponse =
            UserProfileListPageResponse.builder()
                .addData(
                    BetaUserProfile.builder()
                        .id("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                        .accessType(BetaUserProfile.AccessType.APPLICATION)
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .enforcementActions(listOf())
                        .enforcementStatus(BetaUserProfileEnforcementStatus.UNRESTRICTED)
                        .externalUserDetails(
                            BetaUserProfileExternalUserDetails.builder()
                                .accountStatus(
                                    BetaUserProfileExternalUserDetails.AccountStatus.ACTIVE
                                )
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
                                        .tiers(BetaUserProfileCyberProgram.Tiers.builder().build())
                                        .build()
                                )
                                .efs(null)
                                .build()
                        )
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .nextPage("page_MjAyNS0wNS0xNFQwMDowMDowMFo=")
                .build()

        val roundtrippedUserProfileListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userProfileListPageResponse),
                jacksonTypeRef<UserProfileListPageResponse>(),
            )

        assertThat(roundtrippedUserProfileListPageResponse).isEqualTo(userProfileListPageResponse)
    }
}

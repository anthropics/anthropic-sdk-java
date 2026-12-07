package com.anthropic.models.beta.userprofiles

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserProfileCreateParamsTest {

    @Test
    fun create() {
        UserProfileCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .accessType(UserProfileCreateParams.AccessType.APPLICATION)
            .externalUserDetails(
                BetaUserProfileExternalUserDetailsParams.builder()
                    .accountStatus(BetaUserProfileExternalUserDetailsParams.AccountStatus.ACTIVE)
                    .country("US")
                    .emailHash("x")
                    .entityType(BetaUserProfileExternalUserDetailsParams.EntityType.BUSINESS)
                    .nameHash("x")
                    .onboardedAt(OffsetDateTime.parse("2024-11-02T08:15:00Z"))
                    .referenceId("user_12345")
                    .build()
            )
            .metadata(UserProfileCreateParams.Metadata.builder().build())
            .name("Example User")
            .policyAttestations(
                UserProfileCreateParams.PolicyAttestations.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf("eligibility_list_id" to "eligibility_list_id", "type" to "list")
                        ),
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun headers() {
        val params =
            UserProfileCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .accessType(UserProfileCreateParams.AccessType.APPLICATION)
                .externalUserDetails(
                    BetaUserProfileExternalUserDetailsParams.builder()
                        .accountStatus(
                            BetaUserProfileExternalUserDetailsParams.AccountStatus.ACTIVE
                        )
                        .country("US")
                        .emailHash("x")
                        .entityType(BetaUserProfileExternalUserDetailsParams.EntityType.BUSINESS)
                        .nameHash("x")
                        .onboardedAt(OffsetDateTime.parse("2024-11-02T08:15:00Z"))
                        .referenceId("user_12345")
                        .build()
                )
                .metadata(UserProfileCreateParams.Metadata.builder().build())
                .name("Example User")
                .policyAttestations(
                    UserProfileCreateParams.PolicyAttestations.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "eligibility_list_id" to "eligibility_list_id",
                                    "type" to "list",
                                )
                            ),
                        )
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put("anthropic-beta", listOf("computer-use-2024-10-22").joinToString(","))
                    .put("anthropic-workspace-id", "wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = UserProfileCreateParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            UserProfileCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .accessType(UserProfileCreateParams.AccessType.APPLICATION)
                .externalUserDetails(
                    BetaUserProfileExternalUserDetailsParams.builder()
                        .accountStatus(
                            BetaUserProfileExternalUserDetailsParams.AccountStatus.ACTIVE
                        )
                        .country("US")
                        .emailHash("x")
                        .entityType(BetaUserProfileExternalUserDetailsParams.EntityType.BUSINESS)
                        .nameHash("x")
                        .onboardedAt(OffsetDateTime.parse("2024-11-02T08:15:00Z"))
                        .referenceId("user_12345")
                        .build()
                )
                .metadata(UserProfileCreateParams.Metadata.builder().build())
                .name("Example User")
                .policyAttestations(
                    UserProfileCreateParams.PolicyAttestations.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "eligibility_list_id" to "eligibility_list_id",
                                    "type" to "list",
                                )
                            ),
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.accessType()).contains(UserProfileCreateParams.AccessType.APPLICATION)
        assertThat(body.externalUserDetails())
            .contains(
                BetaUserProfileExternalUserDetailsParams.builder()
                    .accountStatus(BetaUserProfileExternalUserDetailsParams.AccountStatus.ACTIVE)
                    .country("US")
                    .emailHash("x")
                    .entityType(BetaUserProfileExternalUserDetailsParams.EntityType.BUSINESS)
                    .nameHash("x")
                    .onboardedAt(OffsetDateTime.parse("2024-11-02T08:15:00Z"))
                    .referenceId("user_12345")
                    .build()
            )
        assertThat(body.metadata()).contains(UserProfileCreateParams.Metadata.builder().build())
        assertThat(body.name()).contains("Example User")
        assertThat(body.policyAttestations())
            .contains(
                UserProfileCreateParams.PolicyAttestations.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf("eligibility_list_id" to "eligibility_list_id", "type" to "list")
                        ),
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = UserProfileCreateParams.builder().build()

        val body = params._body()
    }
}

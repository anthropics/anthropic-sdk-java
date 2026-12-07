package com.anthropic.models.beta.userprofiles

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserProfileUpdateParamsTest {

    @Test
    fun create() {
        UserProfileUpdateParams.builder()
            .userProfileId("uprof_011CZkZCu8hGbp5mYRQgUmz9")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .accessType(UserProfileUpdateParams.AccessType.APPLICATION)
            .externalUserDetails(
                BetaUserProfileExternalUserDetailsParams.builder()
                    .accountStatus(BetaUserProfileExternalUserDetailsParams.AccountStatus.SUSPENDED)
                    .country("SE")
                    .emailHash("x")
                    .entityType(BetaUserProfileExternalUserDetailsParams.EntityType.INDIVIDUAL)
                    .nameHash("x")
                    .onboardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .referenceId("x")
                    .build()
            )
            .metadata(
                UserProfileUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .name("x")
            .policyAttestations(
                UserProfileUpdateParams.PolicyAttestations.builder()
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
    fun pathParams() {
        val params =
            UserProfileUpdateParams.builder()
                .userProfileId("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("uprof_011CZkZCu8hGbp5mYRQgUmz9")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            UserProfileUpdateParams.builder()
                .userProfileId("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .accessType(UserProfileUpdateParams.AccessType.APPLICATION)
                .externalUserDetails(
                    BetaUserProfileExternalUserDetailsParams.builder()
                        .accountStatus(
                            BetaUserProfileExternalUserDetailsParams.AccountStatus.SUSPENDED
                        )
                        .country("SE")
                        .emailHash("x")
                        .entityType(BetaUserProfileExternalUserDetailsParams.EntityType.INDIVIDUAL)
                        .nameHash("x")
                        .onboardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .referenceId("x")
                        .build()
                )
                .metadata(
                    UserProfileUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .name("x")
                .policyAttestations(
                    UserProfileUpdateParams.PolicyAttestations.builder()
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
        val params =
            UserProfileUpdateParams.builder()
                .userProfileId("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            UserProfileUpdateParams.builder()
                .userProfileId("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .accessType(UserProfileUpdateParams.AccessType.APPLICATION)
                .externalUserDetails(
                    BetaUserProfileExternalUserDetailsParams.builder()
                        .accountStatus(
                            BetaUserProfileExternalUserDetailsParams.AccountStatus.SUSPENDED
                        )
                        .country("SE")
                        .emailHash("x")
                        .entityType(BetaUserProfileExternalUserDetailsParams.EntityType.INDIVIDUAL)
                        .nameHash("x")
                        .onboardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .referenceId("x")
                        .build()
                )
                .metadata(
                    UserProfileUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .name("x")
                .policyAttestations(
                    UserProfileUpdateParams.PolicyAttestations.builder()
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

        assertThat(body.accessType()).contains(UserProfileUpdateParams.AccessType.APPLICATION)
        assertThat(body.externalUserDetails())
            .contains(
                BetaUserProfileExternalUserDetailsParams.builder()
                    .accountStatus(BetaUserProfileExternalUserDetailsParams.AccountStatus.SUSPENDED)
                    .country("SE")
                    .emailHash("x")
                    .entityType(BetaUserProfileExternalUserDetailsParams.EntityType.INDIVIDUAL)
                    .nameHash("x")
                    .onboardedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .referenceId("x")
                    .build()
            )
        assertThat(body.metadata())
            .contains(
                UserProfileUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.name()).contains("x")
        assertThat(body.policyAttestations())
            .contains(
                UserProfileUpdateParams.PolicyAttestations.builder()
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
        val params =
            UserProfileUpdateParams.builder()
                .userProfileId("uprof_011CZkZCu8hGbp5mYRQgUmz9")
                .build()

        val body = params._body()
    }
}

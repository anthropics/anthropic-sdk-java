package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfilePolicyAttestationListMatchTest {

    @Test
    fun create() {
        val betaUserProfilePolicyAttestationListMatch =
            BetaUserProfilePolicyAttestationListMatch.of("eligibility_list_id")

        assertThat(betaUserProfilePolicyAttestationListMatch.eligibilityListId())
            .isEqualTo("eligibility_list_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePolicyAttestationListMatch =
            BetaUserProfilePolicyAttestationListMatch.of("eligibility_list_id")

        val roundtrippedBetaUserProfilePolicyAttestationListMatch =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePolicyAttestationListMatch),
                jacksonTypeRef<BetaUserProfilePolicyAttestationListMatch>(),
            )

        assertThat(roundtrippedBetaUserProfilePolicyAttestationListMatch)
            .isEqualTo(betaUserProfilePolicyAttestationListMatch)
    }
}

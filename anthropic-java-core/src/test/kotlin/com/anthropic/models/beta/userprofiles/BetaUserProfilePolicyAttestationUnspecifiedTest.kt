package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfilePolicyAttestationUnspecifiedTest {

    @Test
    fun create() {
        val betaUserProfilePolicyAttestationUnspecified =
            BetaUserProfilePolicyAttestationUnspecified.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePolicyAttestationUnspecified =
            BetaUserProfilePolicyAttestationUnspecified.builder().build()

        val roundtrippedBetaUserProfilePolicyAttestationUnspecified =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePolicyAttestationUnspecified),
                jacksonTypeRef<BetaUserProfilePolicyAttestationUnspecified>(),
            )

        assertThat(roundtrippedBetaUserProfilePolicyAttestationUnspecified)
            .isEqualTo(betaUserProfilePolicyAttestationUnspecified)
    }
}

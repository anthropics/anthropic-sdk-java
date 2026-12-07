package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfilePolicyAttestationDefinitionTest {

    @Test
    fun create() {
        val betaUserProfilePolicyAttestationDefinition =
            BetaUserProfilePolicyAttestationDefinition.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePolicyAttestationDefinition =
            BetaUserProfilePolicyAttestationDefinition.builder().build()

        val roundtrippedBetaUserProfilePolicyAttestationDefinition =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePolicyAttestationDefinition),
                jacksonTypeRef<BetaUserProfilePolicyAttestationDefinition>(),
            )

        assertThat(roundtrippedBetaUserProfilePolicyAttestationDefinition)
            .isEqualTo(betaUserProfilePolicyAttestationDefinition)
    }
}

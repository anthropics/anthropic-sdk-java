package com.anthropic.models.beta.userprofiles

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaUserProfilePolicyAttestationTest {

    @Test
    fun ofList() {
        val list = BetaUserProfilePolicyAttestationListMatch.of("eligibility_list_id")

        val betaUserProfilePolicyAttestation = BetaUserProfilePolicyAttestation.ofList(list)

        assertThat(presentVariants(betaUserProfilePolicyAttestation))
            .isEqualTo(mapOf("list" to Optional.of(list)))
    }

    @Test
    fun ofListRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePolicyAttestation =
            BetaUserProfilePolicyAttestation.ofList(
                BetaUserProfilePolicyAttestationListMatch.of("eligibility_list_id")
            )

        val roundtrippedBetaUserProfilePolicyAttestation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePolicyAttestation),
                jacksonTypeRef<BetaUserProfilePolicyAttestation>(),
            )

        assertThat(roundtrippedBetaUserProfilePolicyAttestation)
            .isEqualTo(betaUserProfilePolicyAttestation)
    }

    @Test
    fun ofPolicy() {
        val policy = BetaUserProfilePolicyAttestationDefinition.builder().build()

        val betaUserProfilePolicyAttestation = BetaUserProfilePolicyAttestation.ofPolicy(policy)

        assertThat(presentVariants(betaUserProfilePolicyAttestation))
            .isEqualTo(mapOf("policy" to Optional.of(policy)))
    }

    @Test
    fun ofPolicyRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePolicyAttestation =
            BetaUserProfilePolicyAttestation.ofPolicy(
                BetaUserProfilePolicyAttestationDefinition.builder().build()
            )

        val roundtrippedBetaUserProfilePolicyAttestation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePolicyAttestation),
                jacksonTypeRef<BetaUserProfilePolicyAttestation>(),
            )

        assertThat(roundtrippedBetaUserProfilePolicyAttestation)
            .isEqualTo(betaUserProfilePolicyAttestation)
    }

    @Test
    fun ofUnspecified() {
        val unspecified = BetaUserProfilePolicyAttestationUnspecified.builder().build()

        val betaUserProfilePolicyAttestation =
            BetaUserProfilePolicyAttestation.ofUnspecified(unspecified)

        assertThat(presentVariants(betaUserProfilePolicyAttestation))
            .isEqualTo(mapOf("unspecified" to Optional.of(unspecified)))
    }

    @Test
    fun ofUnspecifiedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePolicyAttestation =
            BetaUserProfilePolicyAttestation.ofUnspecified(
                BetaUserProfilePolicyAttestationUnspecified.builder().build()
            )

        val roundtrippedBetaUserProfilePolicyAttestation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePolicyAttestation),
                jacksonTypeRef<BetaUserProfilePolicyAttestation>(),
            )

        assertThat(roundtrippedBetaUserProfilePolicyAttestation)
            .isEqualTo(betaUserProfilePolicyAttestation)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaUserProfilePolicyAttestation =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaUserProfilePolicyAttestation>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaUserProfilePolicyAttestation.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaUserProfilePolicyAttestation: BetaUserProfilePolicyAttestation
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "list" to betaUserProfilePolicyAttestation.list(),
                "policy" to betaUserProfilePolicyAttestation.policy(),
                "unspecified" to betaUserProfilePolicyAttestation.unspecified(),
            )
            .filterValues { it.isPresent }
}

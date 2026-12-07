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

internal class BetaUserProfilePolicyAttestationParamsTest {

    @Test
    fun ofList() {
        val list = BetaUserProfilePolicyAttestationListMatch.of("eligibility_list_id")

        val betaUserProfilePolicyAttestationParams =
            BetaUserProfilePolicyAttestationParams.ofList(list)

        assertThat(presentVariants(betaUserProfilePolicyAttestationParams))
            .isEqualTo(mapOf("list" to Optional.of(list)))
    }

    @Test
    fun ofListRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePolicyAttestationParams =
            BetaUserProfilePolicyAttestationParams.ofList(
                BetaUserProfilePolicyAttestationListMatch.of("eligibility_list_id")
            )

        val roundtrippedBetaUserProfilePolicyAttestationParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePolicyAttestationParams),
                jacksonTypeRef<BetaUserProfilePolicyAttestationParams>(),
            )

        assertThat(roundtrippedBetaUserProfilePolicyAttestationParams)
            .isEqualTo(betaUserProfilePolicyAttestationParams)
    }

    @Test
    fun ofPolicy() {
        val policy = BetaUserProfilePolicyAttestationDefinition.builder().build()

        val betaUserProfilePolicyAttestationParams =
            BetaUserProfilePolicyAttestationParams.ofPolicy(policy)

        assertThat(presentVariants(betaUserProfilePolicyAttestationParams))
            .isEqualTo(mapOf("policy" to Optional.of(policy)))
    }

    @Test
    fun ofPolicyRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfilePolicyAttestationParams =
            BetaUserProfilePolicyAttestationParams.ofPolicy(
                BetaUserProfilePolicyAttestationDefinition.builder().build()
            )

        val roundtrippedBetaUserProfilePolicyAttestationParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfilePolicyAttestationParams),
                jacksonTypeRef<BetaUserProfilePolicyAttestationParams>(),
            )

        assertThat(roundtrippedBetaUserProfilePolicyAttestationParams)
            .isEqualTo(betaUserProfilePolicyAttestationParams)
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
        val betaUserProfilePolicyAttestationParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaUserProfilePolicyAttestationParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaUserProfilePolicyAttestationParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaUserProfilePolicyAttestationParams: BetaUserProfilePolicyAttestationParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "list" to betaUserProfilePolicyAttestationParams.list(),
                "policy" to betaUserProfilePolicyAttestationParams.policy(),
            )
            .filterValues { it.isPresent }
}

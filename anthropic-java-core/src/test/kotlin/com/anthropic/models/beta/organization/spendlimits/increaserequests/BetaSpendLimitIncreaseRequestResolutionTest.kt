package com.anthropic.models.beta.organization.spendlimits.increaserequests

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

internal class BetaSpendLimitIncreaseRequestResolutionTest {

    @Test
    fun ofDecision() {
        val decision = BetaSpendLimitIncreaseRequestDecisionResolution.builder().build()

        val betaSpendLimitIncreaseRequestResolution =
            BetaSpendLimitIncreaseRequestResolution.ofDecision(decision)

        assertThat(presentVariants(betaSpendLimitIncreaseRequestResolution))
            .isEqualTo(mapOf("decision" to Optional.of(decision)))
    }

    @Test
    fun ofDecisionRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitIncreaseRequestResolution =
            BetaSpendLimitIncreaseRequestResolution.ofDecision(
                BetaSpendLimitIncreaseRequestDecisionResolution.builder().build()
            )

        val roundtrippedBetaSpendLimitIncreaseRequestResolution =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitIncreaseRequestResolution),
                jacksonTypeRef<BetaSpendLimitIncreaseRequestResolution>(),
            )

        assertThat(roundtrippedBetaSpendLimitIncreaseRequestResolution)
            .isEqualTo(betaSpendLimitIncreaseRequestResolution)
    }

    @Test
    fun ofAutoApproval() {
        val autoApproval =
            BetaSpendLimitIncreaseRequestAutoApprovalResolution.builder()
                .amount("50000")
                .currency("USD")
                .increaseAmount("5000")
                .build()

        val betaSpendLimitIncreaseRequestResolution =
            BetaSpendLimitIncreaseRequestResolution.ofAutoApproval(autoApproval)

        assertThat(presentVariants(betaSpendLimitIncreaseRequestResolution))
            .isEqualTo(mapOf("autoApproval" to Optional.of(autoApproval)))
    }

    @Test
    fun ofAutoApprovalRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitIncreaseRequestResolution =
            BetaSpendLimitIncreaseRequestResolution.ofAutoApproval(
                BetaSpendLimitIncreaseRequestAutoApprovalResolution.builder()
                    .amount("50000")
                    .currency("USD")
                    .increaseAmount("5000")
                    .build()
            )

        val roundtrippedBetaSpendLimitIncreaseRequestResolution =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitIncreaseRequestResolution),
                jacksonTypeRef<BetaSpendLimitIncreaseRequestResolution>(),
            )

        assertThat(roundtrippedBetaSpendLimitIncreaseRequestResolution)
            .isEqualTo(betaSpendLimitIncreaseRequestResolution)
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
        val betaSpendLimitIncreaseRequestResolution =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaSpendLimitIncreaseRequestResolution>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaSpendLimitIncreaseRequestResolution.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaSpendLimitIncreaseRequestResolution: BetaSpendLimitIncreaseRequestResolution
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "decision" to betaSpendLimitIncreaseRequestResolution.decision(),
                "autoApproval" to betaSpendLimitIncreaseRequestResolution.autoApproval(),
            )
            .filterValues { it.isPresent }
}

package com.anthropic.models.organization.spendlimits.increaserequests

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

internal class SpendLimitIncreaseRequestResolutionTest {

    @Test
    fun ofDecision() {
        val decision = SpendLimitIncreaseRequestDecisionResolution.builder().build()

        val spendLimitIncreaseRequestResolution =
            SpendLimitIncreaseRequestResolution.ofDecision(decision)

        assertThat(presentVariants(spendLimitIncreaseRequestResolution))
            .isEqualTo(mapOf("decision" to Optional.of(decision)))
    }

    @Test
    fun ofDecisionRoundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitIncreaseRequestResolution =
            SpendLimitIncreaseRequestResolution.ofDecision(
                SpendLimitIncreaseRequestDecisionResolution.builder().build()
            )

        val roundtrippedSpendLimitIncreaseRequestResolution =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitIncreaseRequestResolution),
                jacksonTypeRef<SpendLimitIncreaseRequestResolution>(),
            )

        assertThat(roundtrippedSpendLimitIncreaseRequestResolution)
            .isEqualTo(spendLimitIncreaseRequestResolution)
    }

    @Test
    fun ofAutoApproval() {
        val autoApproval =
            SpendLimitIncreaseRequestAutoApprovalResolution.builder()
                .amount("50000")
                .currency("USD")
                .increaseAmount("5000")
                .build()

        val spendLimitIncreaseRequestResolution =
            SpendLimitIncreaseRequestResolution.ofAutoApproval(autoApproval)

        assertThat(presentVariants(spendLimitIncreaseRequestResolution))
            .isEqualTo(mapOf("autoApproval" to Optional.of(autoApproval)))
    }

    @Test
    fun ofAutoApprovalRoundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitIncreaseRequestResolution =
            SpendLimitIncreaseRequestResolution.ofAutoApproval(
                SpendLimitIncreaseRequestAutoApprovalResolution.builder()
                    .amount("50000")
                    .currency("USD")
                    .increaseAmount("5000")
                    .build()
            )

        val roundtrippedSpendLimitIncreaseRequestResolution =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitIncreaseRequestResolution),
                jacksonTypeRef<SpendLimitIncreaseRequestResolution>(),
            )

        assertThat(roundtrippedSpendLimitIncreaseRequestResolution)
            .isEqualTo(spendLimitIncreaseRequestResolution)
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
        val spendLimitIncreaseRequestResolution =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<SpendLimitIncreaseRequestResolution>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                spendLimitIncreaseRequestResolution.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        spendLimitIncreaseRequestResolution: SpendLimitIncreaseRequestResolution
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "decision" to spendLimitIncreaseRequestResolution.decision(),
                "autoApproval" to spendLimitIncreaseRequestResolution.autoApproval(),
            )
            .filterValues { it.isPresent }
}

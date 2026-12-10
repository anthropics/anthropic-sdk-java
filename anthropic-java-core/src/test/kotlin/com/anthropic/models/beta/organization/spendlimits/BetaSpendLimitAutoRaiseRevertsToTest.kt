package com.anthropic.models.beta.organization.spendlimits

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

internal class BetaSpendLimitAutoRaiseRevertsToTest {

    @Test
    fun ofAmount() {
        val amount = BetaSpendLimitAutoRaiseRevertsToAmount.of("50000")

        val betaSpendLimitAutoRaiseRevertsTo = BetaSpendLimitAutoRaiseRevertsTo.ofAmount(amount)

        assertThat(presentVariants(betaSpendLimitAutoRaiseRevertsTo))
            .isEqualTo(mapOf("amount" to Optional.of(amount)))
    }

    @Test
    fun ofAmountRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitAutoRaiseRevertsTo =
            BetaSpendLimitAutoRaiseRevertsTo.ofAmount(
                BetaSpendLimitAutoRaiseRevertsToAmount.of("50000")
            )

        val roundtrippedBetaSpendLimitAutoRaiseRevertsTo =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitAutoRaiseRevertsTo),
                jacksonTypeRef<BetaSpendLimitAutoRaiseRevertsTo>(),
            )

        assertThat(roundtrippedBetaSpendLimitAutoRaiseRevertsTo)
            .isEqualTo(betaSpendLimitAutoRaiseRevertsTo)
    }

    @Test
    fun ofInherited() {
        val inherited = BetaSpendLimitAutoRaiseRevertsToInherited.builder().build()

        val betaSpendLimitAutoRaiseRevertsTo =
            BetaSpendLimitAutoRaiseRevertsTo.ofInherited(inherited)

        assertThat(presentVariants(betaSpendLimitAutoRaiseRevertsTo))
            .isEqualTo(mapOf("inherited" to Optional.of(inherited)))
    }

    @Test
    fun ofInheritedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitAutoRaiseRevertsTo =
            BetaSpendLimitAutoRaiseRevertsTo.ofInherited(
                BetaSpendLimitAutoRaiseRevertsToInherited.builder().build()
            )

        val roundtrippedBetaSpendLimitAutoRaiseRevertsTo =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitAutoRaiseRevertsTo),
                jacksonTypeRef<BetaSpendLimitAutoRaiseRevertsTo>(),
            )

        assertThat(roundtrippedBetaSpendLimitAutoRaiseRevertsTo)
            .isEqualTo(betaSpendLimitAutoRaiseRevertsTo)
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
        val betaSpendLimitAutoRaiseRevertsTo =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaSpendLimitAutoRaiseRevertsTo>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaSpendLimitAutoRaiseRevertsTo.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaSpendLimitAutoRaiseRevertsTo: BetaSpendLimitAutoRaiseRevertsTo
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "amount" to betaSpendLimitAutoRaiseRevertsTo.amount(),
                "inherited" to betaSpendLimitAutoRaiseRevertsTo.inherited(),
            )
            .filterValues { it.isPresent }
}

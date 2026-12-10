package com.anthropic.models.organization.spendlimits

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

internal class SpendLimitAutoRaiseRevertsToTest {

    @Test
    fun ofAmount() {
        val amount = SpendLimitAutoRaiseRevertsToAmount.of("50000")

        val spendLimitAutoRaiseRevertsTo = SpendLimitAutoRaiseRevertsTo.ofAmount(amount)

        assertThat(presentVariants(spendLimitAutoRaiseRevertsTo))
            .isEqualTo(mapOf("amount" to Optional.of(amount)))
    }

    @Test
    fun ofAmountRoundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitAutoRaiseRevertsTo =
            SpendLimitAutoRaiseRevertsTo.ofAmount(SpendLimitAutoRaiseRevertsToAmount.of("50000"))

        val roundtrippedSpendLimitAutoRaiseRevertsTo =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitAutoRaiseRevertsTo),
                jacksonTypeRef<SpendLimitAutoRaiseRevertsTo>(),
            )

        assertThat(roundtrippedSpendLimitAutoRaiseRevertsTo).isEqualTo(spendLimitAutoRaiseRevertsTo)
    }

    @Test
    fun ofInherited() {
        val inherited = SpendLimitAutoRaiseRevertsToInherited.builder().build()

        val spendLimitAutoRaiseRevertsTo = SpendLimitAutoRaiseRevertsTo.ofInherited(inherited)

        assertThat(presentVariants(spendLimitAutoRaiseRevertsTo))
            .isEqualTo(mapOf("inherited" to Optional.of(inherited)))
    }

    @Test
    fun ofInheritedRoundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitAutoRaiseRevertsTo =
            SpendLimitAutoRaiseRevertsTo.ofInherited(
                SpendLimitAutoRaiseRevertsToInherited.builder().build()
            )

        val roundtrippedSpendLimitAutoRaiseRevertsTo =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitAutoRaiseRevertsTo),
                jacksonTypeRef<SpendLimitAutoRaiseRevertsTo>(),
            )

        assertThat(roundtrippedSpendLimitAutoRaiseRevertsTo).isEqualTo(spendLimitAutoRaiseRevertsTo)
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
        val spendLimitAutoRaiseRevertsTo =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<SpendLimitAutoRaiseRevertsTo>())

        val e =
            assertThrows<AnthropicInvalidDataException> { spendLimitAutoRaiseRevertsTo.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        spendLimitAutoRaiseRevertsTo: SpendLimitAutoRaiseRevertsTo
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "amount" to spendLimitAutoRaiseRevertsTo.amount(),
                "inherited" to spendLimitAutoRaiseRevertsTo.inherited(),
            )
            .filterValues { it.isPresent }
}

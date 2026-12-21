package com.anthropic.models.beta.messages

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

internal class BetaStopDetailsResumptionTest {

    @Test
    fun ofAvailable() {
        val available = BetaResumptionAvailable.of("token")

        val betaStopDetailsResumption = BetaStopDetailsResumption.ofAvailable(available)

        assertThat(presentVariants(betaStopDetailsResumption))
            .isEqualTo(mapOf("available" to Optional.of(available)))
    }

    @Test
    fun ofAvailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetailsResumption =
            BetaStopDetailsResumption.ofAvailable(BetaResumptionAvailable.of("token"))

        val roundtrippedBetaStopDetailsResumption =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetailsResumption),
                jacksonTypeRef<BetaStopDetailsResumption>(),
            )

        assertThat(roundtrippedBetaStopDetailsResumption).isEqualTo(betaStopDetailsResumption)
    }

    @Test
    fun ofUnavailable() {
        val unavailable = BetaResumptionUnavailable.builder().build()

        val betaStopDetailsResumption = BetaStopDetailsResumption.ofUnavailable(unavailable)

        assertThat(presentVariants(betaStopDetailsResumption))
            .isEqualTo(mapOf("unavailable" to Optional.of(unavailable)))
    }

    @Test
    fun ofUnavailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetailsResumption =
            BetaStopDetailsResumption.ofUnavailable(BetaResumptionUnavailable.builder().build())

        val roundtrippedBetaStopDetailsResumption =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetailsResumption),
                jacksonTypeRef<BetaStopDetailsResumption>(),
            )

        assertThat(roundtrippedBetaStopDetailsResumption).isEqualTo(betaStopDetailsResumption)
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
        val betaStopDetailsResumption =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaStopDetailsResumption>())

        val e = assertThrows<AnthropicInvalidDataException> { betaStopDetailsResumption.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaStopDetailsResumption: BetaStopDetailsResumption
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "available" to betaStopDetailsResumption.available(),
                "unavailable" to betaStopDetailsResumption.unavailable(),
            )
            .filterValues { it.isPresent }
}

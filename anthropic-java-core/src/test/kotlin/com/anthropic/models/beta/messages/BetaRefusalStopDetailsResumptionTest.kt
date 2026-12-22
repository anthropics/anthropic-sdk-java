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

internal class BetaRefusalStopDetailsResumptionTest {

    @Test
    fun ofAvailableOnOtherModel() {
        val availableOnOtherModel = BetaResumptionAvailableOnOtherModel.of("token")

        val betaRefusalStopDetailsResumption =
            BetaRefusalStopDetailsResumption.ofAvailableOnOtherModel(availableOnOtherModel)

        assertThat(presentVariants(betaRefusalStopDetailsResumption))
            .isEqualTo(mapOf("availableOnOtherModel" to Optional.of(availableOnOtherModel)))
    }

    @Test
    fun ofAvailableOnOtherModelRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaRefusalStopDetailsResumption =
            BetaRefusalStopDetailsResumption.ofAvailableOnOtherModel(
                BetaResumptionAvailableOnOtherModel.of("token")
            )

        val roundtrippedBetaRefusalStopDetailsResumption =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRefusalStopDetailsResumption),
                jacksonTypeRef<BetaRefusalStopDetailsResumption>(),
            )

        assertThat(roundtrippedBetaRefusalStopDetailsResumption)
            .isEqualTo(betaRefusalStopDetailsResumption)
    }

    @Test
    fun ofUnavailable() {
        val unavailable = BetaResumptionUnavailable.builder().build()

        val betaRefusalStopDetailsResumption =
            BetaRefusalStopDetailsResumption.ofUnavailable(unavailable)

        assertThat(presentVariants(betaRefusalStopDetailsResumption))
            .isEqualTo(mapOf("unavailable" to Optional.of(unavailable)))
    }

    @Test
    fun ofUnavailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaRefusalStopDetailsResumption =
            BetaRefusalStopDetailsResumption.ofUnavailable(
                BetaResumptionUnavailable.builder().build()
            )

        val roundtrippedBetaRefusalStopDetailsResumption =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRefusalStopDetailsResumption),
                jacksonTypeRef<BetaRefusalStopDetailsResumption>(),
            )

        assertThat(roundtrippedBetaRefusalStopDetailsResumption)
            .isEqualTo(betaRefusalStopDetailsResumption)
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
        val betaRefusalStopDetailsResumption =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaRefusalStopDetailsResumption>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaRefusalStopDetailsResumption.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaRefusalStopDetailsResumption: BetaRefusalStopDetailsResumption
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "availableOnOtherModel" to betaRefusalStopDetailsResumption.availableOnOtherModel(),
                "unavailable" to betaRefusalStopDetailsResumption.unavailable(),
            )
            .filterValues { it.isPresent }
}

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

internal class BetaResumptionParamTest {

    @Test
    fun ofEnabled() {
        val enabled = BetaResumptionEnabled.builder().token("token").build()

        val betaResumptionParam = BetaResumptionParam.ofEnabled(enabled)

        assertThat(presentVariants(betaResumptionParam))
            .isEqualTo(mapOf("enabled" to Optional.of(enabled)))
    }

    @Test
    fun ofEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionParam =
            BetaResumptionParam.ofEnabled(BetaResumptionEnabled.builder().token("token").build())

        val roundtrippedBetaResumptionParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionParam),
                jacksonTypeRef<BetaResumptionParam>(),
            )

        assertThat(roundtrippedBetaResumptionParam).isEqualTo(betaResumptionParam)
    }

    @Test
    fun ofDisabled() {
        val disabled = BetaResumptionDisabled.builder().build()

        val betaResumptionParam = BetaResumptionParam.ofDisabled(disabled)

        assertThat(presentVariants(betaResumptionParam))
            .isEqualTo(mapOf("disabled" to Optional.of(disabled)))
    }

    @Test
    fun ofDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionParam =
            BetaResumptionParam.ofDisabled(BetaResumptionDisabled.builder().build())

        val roundtrippedBetaResumptionParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionParam),
                jacksonTypeRef<BetaResumptionParam>(),
            )

        assertThat(roundtrippedBetaResumptionParam).isEqualTo(betaResumptionParam)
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
        val betaResumptionParam =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaResumptionParam>())

        val e = assertThrows<AnthropicInvalidDataException> { betaResumptionParam.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaResumptionParam: BetaResumptionParam
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enabled" to betaResumptionParam.enabled(),
                "disabled" to betaResumptionParam.disabled(),
            )
            .filterValues { it.isPresent }
}

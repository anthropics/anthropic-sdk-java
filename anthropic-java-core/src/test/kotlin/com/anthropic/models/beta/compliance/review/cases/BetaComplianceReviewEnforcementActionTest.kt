package com.anthropic.models.beta.compliance.review.cases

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

internal class BetaComplianceReviewEnforcementActionTest {

    @Test
    fun ofRefusal() {
        val refusal = BetaComplianceReviewRefusalAction.builder().build()

        val betaComplianceReviewEnforcementAction =
            BetaComplianceReviewEnforcementAction.ofRefusal(refusal)

        assertThat(presentVariants(betaComplianceReviewEnforcementAction))
            .isEqualTo(mapOf("refusal" to Optional.of(refusal)))
    }

    @Test
    fun ofRefusalRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaComplianceReviewEnforcementAction =
            BetaComplianceReviewEnforcementAction.ofRefusal(
                BetaComplianceReviewRefusalAction.builder().build()
            )

        val roundtrippedBetaComplianceReviewEnforcementAction =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaComplianceReviewEnforcementAction),
                jacksonTypeRef<BetaComplianceReviewEnforcementAction>(),
            )

        assertThat(roundtrippedBetaComplianceReviewEnforcementAction)
            .isEqualTo(betaComplianceReviewEnforcementAction)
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
        val betaComplianceReviewEnforcementAction =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaComplianceReviewEnforcementAction>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaComplianceReviewEnforcementAction.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaComplianceReviewEnforcementAction: BetaComplianceReviewEnforcementAction
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("refusal" to betaComplianceReviewEnforcementAction.refusal())
            .filterValues { it.isPresent }
}

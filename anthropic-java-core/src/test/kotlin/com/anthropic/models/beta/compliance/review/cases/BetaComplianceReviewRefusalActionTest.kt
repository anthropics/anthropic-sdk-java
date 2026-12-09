package com.anthropic.models.beta.compliance.review.cases

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaComplianceReviewRefusalActionTest {

    @Test
    fun create() {
        val betaComplianceReviewRefusalAction = BetaComplianceReviewRefusalAction.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaComplianceReviewRefusalAction = BetaComplianceReviewRefusalAction.builder().build()

        val roundtrippedBetaComplianceReviewRefusalAction =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaComplianceReviewRefusalAction),
                jacksonTypeRef<BetaComplianceReviewRefusalAction>(),
            )

        assertThat(roundtrippedBetaComplianceReviewRefusalAction)
            .isEqualTo(betaComplianceReviewRefusalAction)
    }
}

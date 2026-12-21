package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionAvailableOnOtherModelTest {

    @Test
    fun create() {
        val betaResumptionAvailableOnOtherModel = BetaResumptionAvailableOnOtherModel.of("token")

        assertThat(betaResumptionAvailableOnOtherModel.token()).isEqualTo("token")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionAvailableOnOtherModel = BetaResumptionAvailableOnOtherModel.of("token")

        val roundtrippedBetaResumptionAvailableOnOtherModel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionAvailableOnOtherModel),
                jacksonTypeRef<BetaResumptionAvailableOnOtherModel>(),
            )

        assertThat(roundtrippedBetaResumptionAvailableOnOtherModel)
            .isEqualTo(betaResumptionAvailableOnOtherModel)
    }
}

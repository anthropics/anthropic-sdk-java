package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaRefusalStopDetailsTest {

    @Test
    fun create() {
        val betaRefusalStopDetails =
            BetaRefusalStopDetails.builder()
                .category(BetaRefusalStopDetails.Category.CYBER)
                .explanation(
                    "This request was declined because it conflicts with Anthropic's Usage Policy."
                )
                .fallbackCreditToken("QW50aHJvcGljL0NsYXVkZQ==")
                .fallbackHasPrefillClaim(true)
                .recommendedModel("claude-opus-4-8")
                .availableOnOtherModelResumption("token")
                .build()

        assertThat(betaRefusalStopDetails.category())
            .contains(BetaRefusalStopDetails.Category.CYBER)
        assertThat(betaRefusalStopDetails.explanation())
            .contains(
                "This request was declined because it conflicts with Anthropic's Usage Policy."
            )
        assertThat(betaRefusalStopDetails.fallbackCreditToken())
            .contains("QW50aHJvcGljL0NsYXVkZQ==")
        assertThat(betaRefusalStopDetails.fallbackHasPrefillClaim()).contains(true)
        assertThat(betaRefusalStopDetails.recommendedModel()).contains("claude-opus-4-8")
        assertThat(betaRefusalStopDetails.resumption())
            .contains(BetaRefusalStopDetailsResumption.ofAvailableOnOtherModel("token"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaRefusalStopDetails =
            BetaRefusalStopDetails.builder()
                .category(BetaRefusalStopDetails.Category.CYBER)
                .explanation(
                    "This request was declined because it conflicts with Anthropic's Usage Policy."
                )
                .fallbackCreditToken("QW50aHJvcGljL0NsYXVkZQ==")
                .fallbackHasPrefillClaim(true)
                .recommendedModel("claude-opus-4-8")
                .availableOnOtherModelResumption("token")
                .build()

        val roundtrippedBetaRefusalStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRefusalStopDetails),
                jacksonTypeRef<BetaRefusalStopDetails>(),
            )

        assertThat(roundtrippedBetaRefusalStopDetails).isEqualTo(betaRefusalStopDetails)
    }
}

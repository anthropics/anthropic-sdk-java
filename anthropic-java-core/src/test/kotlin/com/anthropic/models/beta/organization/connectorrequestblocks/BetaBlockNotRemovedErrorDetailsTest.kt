package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaBlockNotRemovedErrorDetailsTest {

    @Test
    fun create() {
        val betaBlockNotRemovedErrorDetails = BetaBlockNotRemovedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaBlockNotRemovedErrorDetails = BetaBlockNotRemovedErrorDetails.builder().build()

        val roundtrippedBetaBlockNotRemovedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaBlockNotRemovedErrorDetails),
                jacksonTypeRef<BetaBlockNotRemovedErrorDetails>(),
            )

        assertThat(roundtrippedBetaBlockNotRemovedErrorDetails)
            .isEqualTo(betaBlockNotRemovedErrorDetails)
    }
}

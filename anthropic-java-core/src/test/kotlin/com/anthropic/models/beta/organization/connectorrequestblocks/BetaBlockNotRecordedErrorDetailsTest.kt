package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaBlockNotRecordedErrorDetailsTest {

    @Test
    fun create() {
        val betaBlockNotRecordedErrorDetails = BetaBlockNotRecordedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaBlockNotRecordedErrorDetails = BetaBlockNotRecordedErrorDetails.builder().build()

        val roundtrippedBetaBlockNotRecordedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaBlockNotRecordedErrorDetails),
                jacksonTypeRef<BetaBlockNotRecordedErrorDetails>(),
            )

        assertThat(roundtrippedBetaBlockNotRecordedErrorDetails)
            .isEqualTo(betaBlockNotRecordedErrorDetails)
    }
}

package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTooManyUnlistedTagValuesErrorDetailsTest {

    @Test
    fun create() {
        val betaTooManyUnlistedTagValuesErrorDetails =
            BetaTooManyUnlistedTagValuesErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTooManyUnlistedTagValuesErrorDetails =
            BetaTooManyUnlistedTagValuesErrorDetails.builder().build()

        val roundtrippedBetaTooManyUnlistedTagValuesErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTooManyUnlistedTagValuesErrorDetails),
                jacksonTypeRef<BetaTooManyUnlistedTagValuesErrorDetails>(),
            )

        assertThat(roundtrippedBetaTooManyUnlistedTagValuesErrorDetails)
            .isEqualTo(betaTooManyUnlistedTagValuesErrorDetails)
    }
}

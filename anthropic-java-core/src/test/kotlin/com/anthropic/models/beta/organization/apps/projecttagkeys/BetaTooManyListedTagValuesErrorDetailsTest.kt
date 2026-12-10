package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTooManyListedTagValuesErrorDetailsTest {

    @Test
    fun create() {
        val betaTooManyListedTagValuesErrorDetails =
            BetaTooManyListedTagValuesErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTooManyListedTagValuesErrorDetails =
            BetaTooManyListedTagValuesErrorDetails.builder().build()

        val roundtrippedBetaTooManyListedTagValuesErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTooManyListedTagValuesErrorDetails),
                jacksonTypeRef<BetaTooManyListedTagValuesErrorDetails>(),
            )

        assertThat(roundtrippedBetaTooManyListedTagValuesErrorDetails)
            .isEqualTo(betaTooManyListedTagValuesErrorDetails)
    }
}

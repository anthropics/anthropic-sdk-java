package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CmekNotApprovedErrorDetailsTest {

    @Test
    fun create() {
        val cmekNotApprovedErrorDetails = CmekNotApprovedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val cmekNotApprovedErrorDetails = CmekNotApprovedErrorDetails.builder().build()

        val roundtrippedCmekNotApprovedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(cmekNotApprovedErrorDetails),
                jacksonTypeRef<CmekNotApprovedErrorDetails>(),
            )

        assertThat(roundtrippedCmekNotApprovedErrorDetails).isEqualTo(cmekNotApprovedErrorDetails)
    }
}

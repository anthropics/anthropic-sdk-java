package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCmekNotRuledOutErrorDetailsTest {

    @Test
    fun create() {
        val betaCmekNotRuledOutErrorDetails = BetaCmekNotRuledOutErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCmekNotRuledOutErrorDetails = BetaCmekNotRuledOutErrorDetails.builder().build()

        val roundtrippedBetaCmekNotRuledOutErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCmekNotRuledOutErrorDetails),
                jacksonTypeRef<BetaCmekNotRuledOutErrorDetails>(),
            )

        assertThat(roundtrippedBetaCmekNotRuledOutErrorDetails)
            .isEqualTo(betaCmekNotRuledOutErrorDetails)
    }
}

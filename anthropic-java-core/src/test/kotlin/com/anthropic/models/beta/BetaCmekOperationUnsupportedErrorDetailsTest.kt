package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCmekOperationUnsupportedErrorDetailsTest {

    @Test
    fun create() {
        val betaCmekOperationUnsupportedErrorDetails =
            BetaCmekOperationUnsupportedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCmekOperationUnsupportedErrorDetails =
            BetaCmekOperationUnsupportedErrorDetails.builder().build()

        val roundtrippedBetaCmekOperationUnsupportedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCmekOperationUnsupportedErrorDetails),
                jacksonTypeRef<BetaCmekOperationUnsupportedErrorDetails>(),
            )

        assertThat(roundtrippedBetaCmekOperationUnsupportedErrorDetails)
            .isEqualTo(betaCmekOperationUnsupportedErrorDetails)
    }
}

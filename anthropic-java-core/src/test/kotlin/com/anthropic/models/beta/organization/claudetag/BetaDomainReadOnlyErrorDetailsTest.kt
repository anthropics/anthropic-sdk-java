package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDomainReadOnlyErrorDetailsTest {

    @Test
    fun create() {
        val betaDomainReadOnlyErrorDetails = BetaDomainReadOnlyErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDomainReadOnlyErrorDetails = BetaDomainReadOnlyErrorDetails.builder().build()

        val roundtrippedBetaDomainReadOnlyErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDomainReadOnlyErrorDetails),
                jacksonTypeRef<BetaDomainReadOnlyErrorDetails>(),
            )

        assertThat(roundtrippedBetaDomainReadOnlyErrorDetails)
            .isEqualTo(betaDomainReadOnlyErrorDetails)
    }
}

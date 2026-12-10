package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTagKeyArchivedErrorDetailsTest {

    @Test
    fun create() {
        val betaTagKeyArchivedErrorDetails = BetaTagKeyArchivedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTagKeyArchivedErrorDetails = BetaTagKeyArchivedErrorDetails.builder().build()

        val roundtrippedBetaTagKeyArchivedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTagKeyArchivedErrorDetails),
                jacksonTypeRef<BetaTagKeyArchivedErrorDetails>(),
            )

        assertThat(roundtrippedBetaTagKeyArchivedErrorDetails)
            .isEqualTo(betaTagKeyArchivedErrorDetails)
    }
}

package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTagValueArchivedErrorDetailsTest {

    @Test
    fun create() {
        val betaTagValueArchivedErrorDetails = BetaTagValueArchivedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTagValueArchivedErrorDetails = BetaTagValueArchivedErrorDetails.builder().build()

        val roundtrippedBetaTagValueArchivedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTagValueArchivedErrorDetails),
                jacksonTypeRef<BetaTagValueArchivedErrorDetails>(),
            )

        assertThat(roundtrippedBetaTagValueArchivedErrorDetails)
            .isEqualTo(betaTagValueArchivedErrorDetails)
    }
}

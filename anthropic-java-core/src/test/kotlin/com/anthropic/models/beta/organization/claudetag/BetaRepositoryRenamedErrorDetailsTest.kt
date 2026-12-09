package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaRepositoryRenamedErrorDetailsTest {

    @Test
    fun create() {
        val betaRepositoryRenamedErrorDetails =
            BetaRepositoryRenamedErrorDetails.of(
                BetaRepositoryRenamedErrorDetails.CurrentNames.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )

        assertThat(betaRepositoryRenamedErrorDetails.currentNames())
            .isEqualTo(
                BetaRepositoryRenamedErrorDetails.CurrentNames.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaRepositoryRenamedErrorDetails =
            BetaRepositoryRenamedErrorDetails.of(
                BetaRepositoryRenamedErrorDetails.CurrentNames.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )

        val roundtrippedBetaRepositoryRenamedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRepositoryRenamedErrorDetails),
                jacksonTypeRef<BetaRepositoryRenamedErrorDetails>(),
            )

        assertThat(roundtrippedBetaRepositoryRenamedErrorDetails)
            .isEqualTo(betaRepositoryRenamedErrorDetails)
    }
}

package com.anthropic.models.beta.organization.externalstorage

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaStorageCapacityReachedErrorDetailsTest {

    @Test
    fun create() {
        val betaStorageCapacityReachedErrorDetails =
            BetaStorageCapacityReachedErrorDetails.of("inference_data_privacy.safeguards_storage")

        assertThat(betaStorageCapacityReachedErrorDetails.field())
            .isEqualTo("inference_data_privacy.safeguards_storage")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaStorageCapacityReachedErrorDetails =
            BetaStorageCapacityReachedErrorDetails.of("inference_data_privacy.safeguards_storage")

        val roundtrippedBetaStorageCapacityReachedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStorageCapacityReachedErrorDetails),
                jacksonTypeRef<BetaStorageCapacityReachedErrorDetails>(),
            )

        assertThat(roundtrippedBetaStorageCapacityReachedErrorDetails)
            .isEqualTo(betaStorageCapacityReachedErrorDetails)
    }
}

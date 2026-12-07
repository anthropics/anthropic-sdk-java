package com.anthropic.models.beta.userprofiles.eligibilitylists

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaEligibilityListFileTest {

    @Test
    fun create() {
        val betaEligibilityListFile =
            BetaEligibilityListFile.builder().sha256("sha256").sizeBytes(0).build()

        assertThat(betaEligibilityListFile.sha256()).isEqualTo("sha256")
        assertThat(betaEligibilityListFile.sizeBytes()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaEligibilityListFile =
            BetaEligibilityListFile.builder().sha256("sha256").sizeBytes(0).build()

        val roundtrippedBetaEligibilityListFile =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaEligibilityListFile),
                jacksonTypeRef<BetaEligibilityListFile>(),
            )

        assertThat(roundtrippedBetaEligibilityListFile).isEqualTo(betaEligibilityListFile)
    }
}

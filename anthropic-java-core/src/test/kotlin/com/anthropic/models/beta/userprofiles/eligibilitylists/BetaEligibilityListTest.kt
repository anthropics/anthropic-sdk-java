package com.anthropic.models.beta.userprofiles.eligibilitylists

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaEligibilityListTest {

    @Test
    fun create() {
        val betaEligibilityList =
            BetaEligibilityList.builder()
                .id("elst_011CZkZEw1jJdr7oATSiWoB2")
                .createdAt(OffsetDateTime.parse("2026-11-20T17:00:00Z"))
                .file(
                    BetaEligibilityListFile.builder()
                        .sha256("9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08")
                        .sizeBytes(5641440)
                        .build()
                )
                .policy("efs_edc_20261119")
                .build()

        assertThat(betaEligibilityList.id()).isEqualTo("elst_011CZkZEw1jJdr7oATSiWoB2")
        assertThat(betaEligibilityList.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-11-20T17:00:00Z"))
        assertThat(betaEligibilityList.file())
            .isEqualTo(
                BetaEligibilityListFile.builder()
                    .sha256("9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08")
                    .sizeBytes(5641440)
                    .build()
            )
        assertThat(betaEligibilityList.policy()).isEqualTo("efs_edc_20261119")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaEligibilityList =
            BetaEligibilityList.builder()
                .id("elst_011CZkZEw1jJdr7oATSiWoB2")
                .createdAt(OffsetDateTime.parse("2026-11-20T17:00:00Z"))
                .file(
                    BetaEligibilityListFile.builder()
                        .sha256("9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08")
                        .sizeBytes(5641440)
                        .build()
                )
                .policy("efs_edc_20261119")
                .build()

        val roundtrippedBetaEligibilityList =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaEligibilityList),
                jacksonTypeRef<BetaEligibilityList>(),
            )

        assertThat(roundtrippedBetaEligibilityList).isEqualTo(betaEligibilityList)
    }
}

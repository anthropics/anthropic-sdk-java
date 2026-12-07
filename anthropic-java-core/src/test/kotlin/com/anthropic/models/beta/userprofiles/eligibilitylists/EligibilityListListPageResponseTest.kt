package com.anthropic.models.beta.userprofiles.eligibilitylists

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EligibilityListListPageResponseTest {

    @Test
    fun create() {
        val eligibilityListListPageResponse =
            EligibilityListListPageResponse.builder()
                .addData(
                    BetaEligibilityList.builder()
                        .id("elst_011CZkZEw1jJdr7oATSiWoB2")
                        .createdAt(OffsetDateTime.parse("2026-11-20T17:00:00Z"))
                        .file(
                            BetaEligibilityListFile.builder()
                                .sha256(
                                    "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08"
                                )
                                .sizeBytes(5641440)
                                .build()
                        )
                        .policy("efs_edc_20261119")
                        .build()
                )
                .nextPage("next_page")
                .build()

        assertThat(eligibilityListListPageResponse.data())
            .containsExactly(
                BetaEligibilityList.builder()
                    .id("elst_011CZkZEw1jJdr7oATSiWoB2")
                    .createdAt(OffsetDateTime.parse("2026-11-20T17:00:00Z"))
                    .file(
                        BetaEligibilityListFile.builder()
                            .sha256(
                                "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08"
                            )
                            .sizeBytes(5641440)
                            .build()
                    )
                    .policy("efs_edc_20261119")
                    .build()
            )
        assertThat(eligibilityListListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val eligibilityListListPageResponse =
            EligibilityListListPageResponse.builder()
                .addData(
                    BetaEligibilityList.builder()
                        .id("elst_011CZkZEw1jJdr7oATSiWoB2")
                        .createdAt(OffsetDateTime.parse("2026-11-20T17:00:00Z"))
                        .file(
                            BetaEligibilityListFile.builder()
                                .sha256(
                                    "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08"
                                )
                                .sizeBytes(5641440)
                                .build()
                        )
                        .policy("efs_edc_20261119")
                        .build()
                )
                .nextPage("next_page")
                .build()

        val roundtrippedEligibilityListListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(eligibilityListListPageResponse),
                jacksonTypeRef<EligibilityListListPageResponse>(),
            )

        assertThat(roundtrippedEligibilityListListPageResponse)
            .isEqualTo(eligibilityListListPageResponse)
    }
}

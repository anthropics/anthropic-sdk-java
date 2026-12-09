package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCitationSearchResultLocationTest {

    @Test
    fun create() {
        val betaCitationSearchResultLocation =
            BetaCitationSearchResultLocation.builder()
                .citedText("The grass is green. The sky is blue.")
                .endBlockIndex(1L)
                .searchResultIndex(0L)
                .source("https://example.com/colors-of-nature")
                .startBlockIndex(0L)
                .title("Colors of nature")
                .build()

        assertThat(betaCitationSearchResultLocation.citedText())
            .isEqualTo("The grass is green. The sky is blue.")
        assertThat(betaCitationSearchResultLocation.endBlockIndex()).isEqualTo(1L)
        assertThat(betaCitationSearchResultLocation.searchResultIndex()).isEqualTo(0L)
        assertThat(betaCitationSearchResultLocation.source())
            .isEqualTo("https://example.com/colors-of-nature")
        assertThat(betaCitationSearchResultLocation.startBlockIndex()).isEqualTo(0L)
        assertThat(betaCitationSearchResultLocation.title()).contains("Colors of nature")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCitationSearchResultLocation =
            BetaCitationSearchResultLocation.builder()
                .citedText("The grass is green. The sky is blue.")
                .endBlockIndex(1L)
                .searchResultIndex(0L)
                .source("https://example.com/colors-of-nature")
                .startBlockIndex(0L)
                .title("Colors of nature")
                .build()

        val roundtrippedBetaCitationSearchResultLocation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCitationSearchResultLocation),
                jacksonTypeRef<BetaCitationSearchResultLocation>(),
            )

        assertThat(roundtrippedBetaCitationSearchResultLocation)
            .isEqualTo(betaCitationSearchResultLocation)
    }
}

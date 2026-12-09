package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CitationsSearchResultLocationTest {

    @Test
    fun create() {
        val citationsSearchResultLocation =
            CitationsSearchResultLocation.builder()
                .citedText("The grass is green. The sky is blue.")
                .endBlockIndex(1L)
                .searchResultIndex(0L)
                .source("https://example.com/colors-of-nature")
                .startBlockIndex(0L)
                .title("Colors of nature")
                .build()

        assertThat(citationsSearchResultLocation.citedText())
            .isEqualTo("The grass is green. The sky is blue.")
        assertThat(citationsSearchResultLocation.endBlockIndex()).isEqualTo(1L)
        assertThat(citationsSearchResultLocation.searchResultIndex()).isEqualTo(0L)
        assertThat(citationsSearchResultLocation.source())
            .isEqualTo("https://example.com/colors-of-nature")
        assertThat(citationsSearchResultLocation.startBlockIndex()).isEqualTo(0L)
        assertThat(citationsSearchResultLocation.title()).contains("Colors of nature")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val citationsSearchResultLocation =
            CitationsSearchResultLocation.builder()
                .citedText("The grass is green. The sky is blue.")
                .endBlockIndex(1L)
                .searchResultIndex(0L)
                .source("https://example.com/colors-of-nature")
                .startBlockIndex(0L)
                .title("Colors of nature")
                .build()

        val roundtrippedCitationsSearchResultLocation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(citationsSearchResultLocation),
                jacksonTypeRef<CitationsSearchResultLocation>(),
            )

        assertThat(roundtrippedCitationsSearchResultLocation)
            .isEqualTo(citationsSearchResultLocation)
    }
}

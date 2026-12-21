package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIncompleteTextBlockTest {

    @Test
    fun create() {
        val betaIncompleteTextBlock =
            BetaIncompleteTextBlock.builder()
                .addCitation(
                    BetaCitationCharLocation.builder()
                        .citedText("The grass is green. The sky is blue.")
                        .documentIndex(0L)
                        .documentTitle("My Document")
                        .endCharIndex(36L)
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .startCharIndex(0L)
                        .build()
                )
                .text("text")
                .build()

        assertThat(betaIncompleteTextBlock.citations().getOrNull())
            .containsExactly(
                BetaTextCitation.ofCharLocation(
                    BetaCitationCharLocation.builder()
                        .citedText("The grass is green. The sky is blue.")
                        .documentIndex(0L)
                        .documentTitle("My Document")
                        .endCharIndex(36L)
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .startCharIndex(0L)
                        .build()
                )
            )
        assertThat(betaIncompleteTextBlock.text()).isEqualTo("text")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteTextBlock =
            BetaIncompleteTextBlock.builder()
                .addCitation(
                    BetaCitationCharLocation.builder()
                        .citedText("The grass is green. The sky is blue.")
                        .documentIndex(0L)
                        .documentTitle("My Document")
                        .endCharIndex(36L)
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .startCharIndex(0L)
                        .build()
                )
                .text("text")
                .build()

        val roundtrippedBetaIncompleteTextBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteTextBlock),
                jacksonTypeRef<BetaIncompleteTextBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteTextBlock).isEqualTo(betaIncompleteTextBlock)
    }
}

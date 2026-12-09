package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DocumentTextLimitExceededErrorDetailsTest {

    @Test
    fun create() {
        val documentTextLimitExceededErrorDetails =
            DocumentTextLimitExceededErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val documentTextLimitExceededErrorDetails =
            DocumentTextLimitExceededErrorDetails.builder().build()

        val roundtrippedDocumentTextLimitExceededErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(documentTextLimitExceededErrorDetails),
                jacksonTypeRef<DocumentTextLimitExceededErrorDetails>(),
            )

        assertThat(roundtrippedDocumentTextLimitExceededErrorDetails)
            .isEqualTo(documentTextLimitExceededErrorDetails)
    }
}

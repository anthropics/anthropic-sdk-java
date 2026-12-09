package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedBillingRequiredErrorDetailsTest {

    @Test
    fun create() {
        val linkedBillingRequiredErrorDetails = LinkedBillingRequiredErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val linkedBillingRequiredErrorDetails = LinkedBillingRequiredErrorDetails.builder().build()

        val roundtrippedLinkedBillingRequiredErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(linkedBillingRequiredErrorDetails),
                jacksonTypeRef<LinkedBillingRequiredErrorDetails>(),
            )

        assertThat(roundtrippedLinkedBillingRequiredErrorDetails)
            .isEqualTo(linkedBillingRequiredErrorDetails)
    }
}

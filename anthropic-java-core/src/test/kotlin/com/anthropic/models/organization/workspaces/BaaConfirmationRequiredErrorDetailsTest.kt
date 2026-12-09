package com.anthropic.models.organization.workspaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BaaConfirmationRequiredErrorDetailsTest {

    @Test
    fun create() {
        val baaConfirmationRequiredErrorDetails =
            BaaConfirmationRequiredErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val baaConfirmationRequiredErrorDetails =
            BaaConfirmationRequiredErrorDetails.builder().build()

        val roundtrippedBaaConfirmationRequiredErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(baaConfirmationRequiredErrorDetails),
                jacksonTypeRef<BaaConfirmationRequiredErrorDetails>(),
            )

        assertThat(roundtrippedBaaConfirmationRequiredErrorDetails)
            .isEqualTo(baaConfirmationRequiredErrorDetails)
    }
}

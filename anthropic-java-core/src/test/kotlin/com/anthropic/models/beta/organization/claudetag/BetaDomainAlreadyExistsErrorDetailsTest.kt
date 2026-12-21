package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDomainAlreadyExistsErrorDetailsTest {

    @Test
    fun create() {
        val betaDomainAlreadyExistsErrorDetails =
            BetaDomainAlreadyExistsErrorDetails.of("domain_id")

        assertThat(betaDomainAlreadyExistsErrorDetails.domainId()).isEqualTo("domain_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDomainAlreadyExistsErrorDetails =
            BetaDomainAlreadyExistsErrorDetails.of("domain_id")

        val roundtrippedBetaDomainAlreadyExistsErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDomainAlreadyExistsErrorDetails),
                jacksonTypeRef<BetaDomainAlreadyExistsErrorDetails>(),
            )

        assertThat(roundtrippedBetaDomainAlreadyExistsErrorDetails)
            .isEqualTo(betaDomainAlreadyExistsErrorDetails)
    }
}

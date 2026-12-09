package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDeletedConnectorRequestBlockTest {

    @Test
    fun create() {
        val betaDeletedConnectorRequestBlock =
            BetaDeletedConnectorRequestBlock.of("directory_connector_id")

        assertThat(betaDeletedConnectorRequestBlock.directoryConnectorId())
            .isEqualTo("directory_connector_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDeletedConnectorRequestBlock =
            BetaDeletedConnectorRequestBlock.of("directory_connector_id")

        val roundtrippedBetaDeletedConnectorRequestBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDeletedConnectorRequestBlock),
                jacksonTypeRef<BetaDeletedConnectorRequestBlock>(),
            )

        assertThat(roundtrippedBetaDeletedConnectorRequestBlock)
            .isEqualTo(betaDeletedConnectorRequestBlock)
    }
}

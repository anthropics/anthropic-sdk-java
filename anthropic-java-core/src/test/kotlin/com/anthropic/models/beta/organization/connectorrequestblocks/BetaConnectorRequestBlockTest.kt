package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.connectors.BetaDirectoryConnector
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorRequestBlockTest {

    @Test
    fun create() {
        val betaConnectorRequestBlock =
            BetaConnectorRequestBlock.builder()
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .directoryConnector(
                    BetaDirectoryConnector.builder()
                        .id("id")
                        .description("description")
                        .directoryUrl("directory_url")
                        .name("name")
                        .url("url")
                        .build()
                )
                .build()

        assertThat(betaConnectorRequestBlock.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaConnectorRequestBlock.directoryConnector())
            .isEqualTo(
                BetaDirectoryConnector.builder()
                    .id("id")
                    .description("description")
                    .directoryUrl("directory_url")
                    .name("name")
                    .url("url")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRequestBlock =
            BetaConnectorRequestBlock.builder()
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .directoryConnector(
                    BetaDirectoryConnector.builder()
                        .id("id")
                        .description("description")
                        .directoryUrl("directory_url")
                        .name("name")
                        .url("url")
                        .build()
                )
                .build()

        val roundtrippedBetaConnectorRequestBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRequestBlock),
                jacksonTypeRef<BetaConnectorRequestBlock>(),
            )

        assertThat(roundtrippedBetaConnectorRequestBlock).isEqualTo(betaConnectorRequestBlock)
    }
}

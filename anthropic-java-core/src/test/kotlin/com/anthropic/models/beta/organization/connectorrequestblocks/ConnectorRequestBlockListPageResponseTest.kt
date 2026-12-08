package com.anthropic.models.beta.organization.connectorrequestblocks

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.connectors.BetaDirectoryConnector
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConnectorRequestBlockListPageResponseTest {

    @Test
    fun create() {
        val connectorRequestBlockListPageResponse =
            ConnectorRequestBlockListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        assertThat(connectorRequestBlockListPageResponse.data())
            .containsExactly(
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
            )
        assertThat(connectorRequestBlockListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val connectorRequestBlockListPageResponse =
            ConnectorRequestBlockListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        val roundtrippedConnectorRequestBlockListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(connectorRequestBlockListPageResponse),
                jacksonTypeRef<ConnectorRequestBlockListPageResponse>(),
            )

        assertThat(roundtrippedConnectorRequestBlockListPageResponse)
            .isEqualTo(connectorRequestBlockListPageResponse)
    }
}

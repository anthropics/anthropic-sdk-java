package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.connectors.BetaConnectorUserActor
import com.anthropic.models.beta.organization.connectors.BetaDirectoryConnector
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConnectorRequestListPageResponseTest {

    @Test
    fun create() {
        val connectorRequestListPageResponse =
            ConnectorRequestListPageResponse.builder()
                .addData(
                    BetaConnectorRequest.builder()
                        .blocked(true)
                        .connectorId("connector_id")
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
                        .latestRequestedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .resolutionId("resolution_id")
                        .resolvedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .resolvedBy(
                            BetaConnectorUserActor.builder()
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_id")
                                .build()
                        )
                        .status(BetaConnectorRequestStatus.APPROVED)
                        .build()
                )
                .nextPage("next_page")
                .build()

        assertThat(connectorRequestListPageResponse.data())
            .containsExactly(
                BetaConnectorRequest.builder()
                    .blocked(true)
                    .connectorId("connector_id")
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
                    .latestRequestedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .resolutionId("resolution_id")
                    .resolvedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .resolvedBy(
                        BetaConnectorUserActor.builder()
                            .emailAddress("email_address")
                            .name("name")
                            .userId("user_id")
                            .build()
                    )
                    .status(BetaConnectorRequestStatus.APPROVED)
                    .build()
            )
        assertThat(connectorRequestListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val connectorRequestListPageResponse =
            ConnectorRequestListPageResponse.builder()
                .addData(
                    BetaConnectorRequest.builder()
                        .blocked(true)
                        .connectorId("connector_id")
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
                        .latestRequestedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .resolutionId("resolution_id")
                        .resolvedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .resolvedBy(
                            BetaConnectorUserActor.builder()
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_id")
                                .build()
                        )
                        .status(BetaConnectorRequestStatus.APPROVED)
                        .build()
                )
                .nextPage("next_page")
                .build()

        val roundtrippedConnectorRequestListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(connectorRequestListPageResponse),
                jacksonTypeRef<ConnectorRequestListPageResponse>(),
            )

        assertThat(roundtrippedConnectorRequestListPageResponse)
            .isEqualTo(connectorRequestListPageResponse)
    }
}

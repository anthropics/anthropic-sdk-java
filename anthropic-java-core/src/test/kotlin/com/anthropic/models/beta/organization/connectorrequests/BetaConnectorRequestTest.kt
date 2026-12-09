package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.connectors.BetaConnectorUserActor
import com.anthropic.models.beta.organization.connectors.BetaDirectoryConnector
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorRequestTest {

    @Test
    fun create() {
        val betaConnectorRequest =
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

        assertThat(betaConnectorRequest.blocked()).isEqualTo(true)
        assertThat(betaConnectorRequest.connectorId()).contains("connector_id")
        assertThat(betaConnectorRequest.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaConnectorRequest.directoryConnector())
            .isEqualTo(
                BetaDirectoryConnector.builder()
                    .id("id")
                    .description("description")
                    .directoryUrl("directory_url")
                    .name("name")
                    .url("url")
                    .build()
            )
        assertThat(betaConnectorRequest.latestRequestedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaConnectorRequest.resolutionId()).contains("resolution_id")
        assertThat(betaConnectorRequest.resolvedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaConnectorRequest.resolvedBy())
            .contains(
                BetaConnectorRequestResolvedBy.ofUserActor(
                    BetaConnectorUserActor.builder()
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_id")
                        .build()
                )
            )
        assertThat(betaConnectorRequest.status()).isEqualTo(BetaConnectorRequestStatus.APPROVED)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRequest =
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

        val roundtrippedBetaConnectorRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRequest),
                jacksonTypeRef<BetaConnectorRequest>(),
            )

        assertThat(roundtrippedBetaConnectorRequest).isEqualTo(betaConnectorRequest)
    }
}

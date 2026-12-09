package com.anthropic.models.beta.organization.connectorrequests.requesters

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestResolvedBy
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestStatus
import com.anthropic.models.beta.organization.connectors.BetaConnectorUserActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorRequestRequesterTest {

    @Test
    fun create() {
        val betaConnectorRequestRequester =
            BetaConnectorRequestRequester.builder()
                .actor(
                    BetaConnectorUserActor.builder()
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_id")
                        .build()
                )
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .directoryConnectorId("directory_connector_id")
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

        assertThat(betaConnectorRequestRequester.actor())
            .isEqualTo(
                BetaConnectorRequestRequester.Actor.ofUser(
                    BetaConnectorUserActor.builder()
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_id")
                        .build()
                )
            )
        assertThat(betaConnectorRequestRequester.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaConnectorRequestRequester.directoryConnectorId())
            .isEqualTo("directory_connector_id")
        assertThat(betaConnectorRequestRequester.resolutionId()).contains("resolution_id")
        assertThat(betaConnectorRequestRequester.resolvedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaConnectorRequestRequester.resolvedBy())
            .contains(
                BetaConnectorRequestResolvedBy.ofUserActor(
                    BetaConnectorUserActor.builder()
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_id")
                        .build()
                )
            )
        assertThat(betaConnectorRequestRequester.status())
            .isEqualTo(BetaConnectorRequestStatus.APPROVED)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRequestRequester =
            BetaConnectorRequestRequester.builder()
                .actor(
                    BetaConnectorUserActor.builder()
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_id")
                        .build()
                )
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .directoryConnectorId("directory_connector_id")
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

        val roundtrippedBetaConnectorRequestRequester =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRequestRequester),
                jacksonTypeRef<BetaConnectorRequestRequester>(),
            )

        assertThat(roundtrippedBetaConnectorRequestRequester)
            .isEqualTo(betaConnectorRequestRequester)
    }
}

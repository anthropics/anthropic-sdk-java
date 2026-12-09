package com.anthropic.models.beta.organization.connectorrequests.requesters

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestStatus
import com.anthropic.models.beta.organization.connectors.BetaConnectorUserActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RequesterListPageResponseTest {

    @Test
    fun create() {
        val requesterListPageResponse =
            RequesterListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        assertThat(requesterListPageResponse.data())
            .containsExactly(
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
            )
        assertThat(requesterListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val requesterListPageResponse =
            RequesterListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        val roundtrippedRequesterListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(requesterListPageResponse),
                jacksonTypeRef<RequesterListPageResponse>(),
            )

        assertThat(roundtrippedRequesterListPageResponse).isEqualTo(requesterListPageResponse)
    }
}

package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConnectorListPageResponseTest {

    @Test
    fun create() {
        val connectorListPageResponse =
            ConnectorListPageResponse.builder()
                .addData(
                    BetaConnector.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .createdBy(
                            BetaConnectorUserActor.builder()
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_id")
                                .build()
                        )
                        .directoryConnector(
                            BetaDirectoryConnector.builder()
                                .id("id")
                                .description("description")
                                .directoryUrl("directory_url")
                                .name("name")
                                .url("url")
                                .build()
                        )
                        .enabled(true)
                        .installationSource(BetaConnector.InstallationSource.CUSTOM)
                        .managedAuth(true)
                        .name("name")
                        .addToolPolicy(
                            BetaConnectorToolPolicy.builder()
                                .maxPermission(BetaConnectorToolPolicy.MaxPermission.ALLOW)
                                .toolName("tool_name")
                                .build()
                        )
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .updatedBy(
                            BetaConnectorUserActor.builder()
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_id")
                                .build()
                        )
                        .url("url")
                        .build()
                )
                .nextPage("next_page")
                .build()

        assertThat(connectorListPageResponse.data())
            .containsExactly(
                BetaConnector.builder()
                    .id("id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .createdBy(
                        BetaConnectorUserActor.builder()
                            .emailAddress("email_address")
                            .name("name")
                            .userId("user_id")
                            .build()
                    )
                    .directoryConnector(
                        BetaDirectoryConnector.builder()
                            .id("id")
                            .description("description")
                            .directoryUrl("directory_url")
                            .name("name")
                            .url("url")
                            .build()
                    )
                    .enabled(true)
                    .installationSource(BetaConnector.InstallationSource.CUSTOM)
                    .managedAuth(true)
                    .name("name")
                    .addToolPolicy(
                        BetaConnectorToolPolicy.builder()
                            .maxPermission(BetaConnectorToolPolicy.MaxPermission.ALLOW)
                            .toolName("tool_name")
                            .build()
                    )
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .updatedBy(
                        BetaConnectorUserActor.builder()
                            .emailAddress("email_address")
                            .name("name")
                            .userId("user_id")
                            .build()
                    )
                    .url("url")
                    .build()
            )
        assertThat(connectorListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val connectorListPageResponse =
            ConnectorListPageResponse.builder()
                .addData(
                    BetaConnector.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .createdBy(
                            BetaConnectorUserActor.builder()
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_id")
                                .build()
                        )
                        .directoryConnector(
                            BetaDirectoryConnector.builder()
                                .id("id")
                                .description("description")
                                .directoryUrl("directory_url")
                                .name("name")
                                .url("url")
                                .build()
                        )
                        .enabled(true)
                        .installationSource(BetaConnector.InstallationSource.CUSTOM)
                        .managedAuth(true)
                        .name("name")
                        .addToolPolicy(
                            BetaConnectorToolPolicy.builder()
                                .maxPermission(BetaConnectorToolPolicy.MaxPermission.ALLOW)
                                .toolName("tool_name")
                                .build()
                        )
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .updatedBy(
                            BetaConnectorUserActor.builder()
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_id")
                                .build()
                        )
                        .url("url")
                        .build()
                )
                .nextPage("next_page")
                .build()

        val roundtrippedConnectorListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(connectorListPageResponse),
                jacksonTypeRef<ConnectorListPageResponse>(),
            )

        assertThat(roundtrippedConnectorListPageResponse).isEqualTo(connectorListPageResponse)
    }
}

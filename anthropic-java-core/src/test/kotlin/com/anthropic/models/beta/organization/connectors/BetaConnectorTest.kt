package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorTest {

    @Test
    fun create() {
        val betaConnector =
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

        assertThat(betaConnector.id()).isEqualTo("id")
        assertThat(betaConnector.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaConnector.createdBy())
            .contains(
                BetaConnector.CreatedBy.ofUserActor(
                    BetaConnectorUserActor.builder()
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_id")
                        .build()
                )
            )
        assertThat(betaConnector.directoryConnector())
            .contains(
                BetaDirectoryConnector.builder()
                    .id("id")
                    .description("description")
                    .directoryUrl("directory_url")
                    .name("name")
                    .url("url")
                    .build()
            )
        assertThat(betaConnector.enabled()).isEqualTo(true)
        assertThat(betaConnector.installationSource())
            .isEqualTo(BetaConnector.InstallationSource.CUSTOM)
        assertThat(betaConnector.managedAuth()).isEqualTo(true)
        assertThat(betaConnector.name()).contains("name")
        assertThat(betaConnector.toolPolicies())
            .containsExactly(
                BetaConnectorToolPolicy.builder()
                    .maxPermission(BetaConnectorToolPolicy.MaxPermission.ALLOW)
                    .toolName("tool_name")
                    .build()
            )
        assertThat(betaConnector.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaConnector.updatedBy())
            .contains(
                BetaConnector.UpdatedBy.ofUserActor(
                    BetaConnectorUserActor.builder()
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_id")
                        .build()
                )
            )
        assertThat(betaConnector.url()).contains("url")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnector =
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

        val roundtrippedBetaConnector =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnector),
                jacksonTypeRef<BetaConnector>(),
            )

        assertThat(roundtrippedBetaConnector).isEqualTo(betaConnector)
    }
}

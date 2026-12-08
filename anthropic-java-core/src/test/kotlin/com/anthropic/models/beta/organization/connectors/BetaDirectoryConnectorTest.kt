package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDirectoryConnectorTest {

    @Test
    fun create() {
        val betaDirectoryConnector =
            BetaDirectoryConnector.builder()
                .id("id")
                .description("description")
                .directoryUrl("directory_url")
                .name("name")
                .url("url")
                .build()

        assertThat(betaDirectoryConnector.id()).isEqualTo("id")
        assertThat(betaDirectoryConnector.description()).contains("description")
        assertThat(betaDirectoryConnector.directoryUrl()).contains("directory_url")
        assertThat(betaDirectoryConnector.name()).contains("name")
        assertThat(betaDirectoryConnector.url()).contains("url")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDirectoryConnector =
            BetaDirectoryConnector.builder()
                .id("id")
                .description("description")
                .directoryUrl("directory_url")
                .name("name")
                .url("url")
                .build()

        val roundtrippedBetaDirectoryConnector =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDirectoryConnector),
                jacksonTypeRef<BetaDirectoryConnector>(),
            )

        assertThat(roundtrippedBetaDirectoryConnector).isEqualTo(betaDirectoryConnector)
    }
}

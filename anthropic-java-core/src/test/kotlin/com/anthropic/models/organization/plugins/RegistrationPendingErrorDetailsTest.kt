package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RegistrationPendingErrorDetailsTest {

    @Test
    fun create() {
        val registrationPendingErrorDetails =
            RegistrationPendingErrorDetails.builder()
                .pluginId("plugin_id")
                .pluginVersionId("plugin_version_id")
                .build()

        assertThat(registrationPendingErrorDetails.pluginId()).isEqualTo("plugin_id")
        assertThat(registrationPendingErrorDetails.pluginVersionId()).isEqualTo("plugin_version_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val registrationPendingErrorDetails =
            RegistrationPendingErrorDetails.builder()
                .pluginId("plugin_id")
                .pluginVersionId("plugin_version_id")
                .build()

        val roundtrippedRegistrationPendingErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(registrationPendingErrorDetails),
                jacksonTypeRef<RegistrationPendingErrorDetails>(),
            )

        assertThat(roundtrippedRegistrationPendingErrorDetails)
            .isEqualTo(registrationPendingErrorDetails)
    }
}

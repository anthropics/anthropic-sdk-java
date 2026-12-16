package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class TelemetryDestinationWorkspacesTest {

    @Test
    fun ofAll() {
        val all = TelemetryDestinationWorkspacesAll.builder().build()

        val telemetryDestinationWorkspaces = TelemetryDestinationWorkspaces.ofAll(all)

        assertThat(presentVariants(telemetryDestinationWorkspaces))
            .isEqualTo(mapOf("all" to Optional.of(all)))
    }

    @Test
    fun ofAllRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspaces =
            TelemetryDestinationWorkspaces.ofAll(
                TelemetryDestinationWorkspacesAll.builder().build()
            )

        val roundtrippedTelemetryDestinationWorkspaces =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspaces),
                jacksonTypeRef<TelemetryDestinationWorkspaces>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspaces)
            .isEqualTo(telemetryDestinationWorkspaces)
    }

    @Test
    fun ofInclude() {
        val include = TelemetryDestinationWorkspacesInclude.builder().build()

        val telemetryDestinationWorkspaces = TelemetryDestinationWorkspaces.ofInclude(include)

        assertThat(presentVariants(telemetryDestinationWorkspaces))
            .isEqualTo(mapOf("include" to Optional.of(include)))
    }

    @Test
    fun ofIncludeRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspaces =
            TelemetryDestinationWorkspaces.ofInclude(
                TelemetryDestinationWorkspacesInclude.builder().build()
            )

        val roundtrippedTelemetryDestinationWorkspaces =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspaces),
                jacksonTypeRef<TelemetryDestinationWorkspaces>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspaces)
            .isEqualTo(telemetryDestinationWorkspaces)
    }

    @Test
    fun ofExclude() {
        val exclude = TelemetryDestinationWorkspacesExclude.builder().build()

        val telemetryDestinationWorkspaces = TelemetryDestinationWorkspaces.ofExclude(exclude)

        assertThat(presentVariants(telemetryDestinationWorkspaces))
            .isEqualTo(mapOf("exclude" to Optional.of(exclude)))
    }

    @Test
    fun ofExcludeRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspaces =
            TelemetryDestinationWorkspaces.ofExclude(
                TelemetryDestinationWorkspacesExclude.builder().build()
            )

        val roundtrippedTelemetryDestinationWorkspaces =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspaces),
                jacksonTypeRef<TelemetryDestinationWorkspaces>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspaces)
            .isEqualTo(telemetryDestinationWorkspaces)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val telemetryDestinationWorkspaces =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<TelemetryDestinationWorkspaces>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                telemetryDestinationWorkspaces.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        telemetryDestinationWorkspaces: TelemetryDestinationWorkspaces
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "all" to telemetryDestinationWorkspaces.all(),
                "include" to telemetryDestinationWorkspaces.include(),
                "exclude" to telemetryDestinationWorkspaces.exclude(),
            )
            .filterValues { it.isPresent }
}

package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class TelemetryDestinationWorkspacesParamsTest {

    @Test
    fun ofAll() {
        val all = TelemetryDestinationWorkspacesAllParams.builder().build()

        val telemetryDestinationWorkspacesParams = TelemetryDestinationWorkspacesParams.ofAll(all)

        assertThat(presentVariants(telemetryDestinationWorkspacesParams))
            .isEqualTo(mapOf("all" to Optional.of(all)))
    }

    @Test
    fun ofAllRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesParams =
            TelemetryDestinationWorkspacesParams.ofAll(
                TelemetryDestinationWorkspacesAllParams.builder().build()
            )

        val roundtrippedTelemetryDestinationWorkspacesParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesParams),
                jacksonTypeRef<TelemetryDestinationWorkspacesParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesParams)
            .isEqualTo(telemetryDestinationWorkspacesParams)
    }

    @Test
    fun ofInclude() {
        val include =
            TelemetryDestinationWorkspacesIncludeParams.builder().addWorkspaceId("string").build()

        val telemetryDestinationWorkspacesParams =
            TelemetryDestinationWorkspacesParams.ofInclude(include)

        assertThat(presentVariants(telemetryDestinationWorkspacesParams))
            .isEqualTo(mapOf("include" to Optional.of(include)))
    }

    @Test
    fun ofIncludeRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesParams =
            TelemetryDestinationWorkspacesParams.ofInclude(
                TelemetryDestinationWorkspacesIncludeParams.builder()
                    .addWorkspaceId("string")
                    .build()
            )

        val roundtrippedTelemetryDestinationWorkspacesParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesParams),
                jacksonTypeRef<TelemetryDestinationWorkspacesParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesParams)
            .isEqualTo(telemetryDestinationWorkspacesParams)
    }

    @Test
    fun ofExclude() {
        val exclude =
            TelemetryDestinationWorkspacesExcludeParams.builder().addWorkspaceId("string").build()

        val telemetryDestinationWorkspacesParams =
            TelemetryDestinationWorkspacesParams.ofExclude(exclude)

        assertThat(presentVariants(telemetryDestinationWorkspacesParams))
            .isEqualTo(mapOf("exclude" to Optional.of(exclude)))
    }

    @Test
    fun ofExcludeRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesParams =
            TelemetryDestinationWorkspacesParams.ofExclude(
                TelemetryDestinationWorkspacesExcludeParams.builder()
                    .addWorkspaceId("string")
                    .build()
            )

        val roundtrippedTelemetryDestinationWorkspacesParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesParams),
                jacksonTypeRef<TelemetryDestinationWorkspacesParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesParams)
            .isEqualTo(telemetryDestinationWorkspacesParams)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val telemetryDestinationWorkspacesParams =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf("type" to "unknown_variant", "workspace_ids" to listOf("string"))
                    ),
                    jacksonTypeRef<TelemetryDestinationWorkspacesParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                telemetryDestinationWorkspacesParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(telemetryDestinationWorkspacesParams.workspaceIds().getOrNull())
            .containsExactly("string")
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
        val telemetryDestinationWorkspacesParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<TelemetryDestinationWorkspacesParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                telemetryDestinationWorkspacesParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(telemetryDestinationWorkspacesParams.workspaceIds()).isEmpty
    }

    private fun presentVariants(
        telemetryDestinationWorkspacesParams: TelemetryDestinationWorkspacesParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "all" to telemetryDestinationWorkspacesParams.all(),
                "include" to telemetryDestinationWorkspacesParams.include(),
                "exclude" to telemetryDestinationWorkspacesParams.exclude(),
            )
            .filterValues { it.isPresent }
}

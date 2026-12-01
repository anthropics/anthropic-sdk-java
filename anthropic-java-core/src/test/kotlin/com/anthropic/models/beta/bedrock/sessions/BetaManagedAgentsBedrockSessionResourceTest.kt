package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockSessionResourceTest {

    @Test
    fun ofMemoryStore() {
        val memoryStore =
            BetaManagedAgentsBedrockMemoryStoreResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .access(BetaManagedAgentsBedrockMemoryStoreResource.Access.READ_WRITE)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("Per-user preferences and project context.")
                .instructions("Check the formatting preferences before you write a report.")
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .name("User Preferences")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsBedrockSessionResource =
            BetaManagedAgentsBedrockSessionResource.ofMemoryStore(memoryStore)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionResource))
            .isEqualTo(mapOf("memoryStore" to Optional.of(memoryStore)))
    }

    @Test
    fun ofMemoryStoreRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionResource =
            BetaManagedAgentsBedrockSessionResource.ofMemoryStore(
                BetaManagedAgentsBedrockMemoryStoreResource.builder()
                    .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                    .access(BetaManagedAgentsBedrockMemoryStoreResource.Access.READ_WRITE)
                    .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .description("Per-user preferences and project context.")
                    .instructions("Check the formatting preferences before you write a report.")
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .name("User Preferences")
                    .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionResource),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionResource)
            .isEqualTo(betaManagedAgentsBedrockSessionResource)
    }

    @Test
    fun ofS3Mount() {
        val s3Mount =
            BetaManagedAgentsS3MountResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("The documents filed with claim 2291")
                .instructions("Cite the file and page for every fact you take from these.")
                .isOutput(false)
                .mountAs(BetaManagedAgentsS3MountResource.MountAs.READ_ONLY)
                .mountPath("/mnt/claim")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/claims/2291/")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsBedrockSessionResource =
            BetaManagedAgentsBedrockSessionResource.ofS3Mount(s3Mount)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionResource))
            .isEqualTo(mapOf("s3Mount" to Optional.of(s3Mount)))
    }

    @Test
    fun ofS3MountRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionResource =
            BetaManagedAgentsBedrockSessionResource.ofS3Mount(
                BetaManagedAgentsS3MountResource.builder()
                    .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                    .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .description("The documents filed with claim 2291")
                    .instructions("Cite the file and page for every fact you take from these.")
                    .isOutput(false)
                    .mountAs(BetaManagedAgentsS3MountResource.MountAs.READ_ONLY)
                    .mountPath("/mnt/claim")
                    .region("us-east-1")
                    .s3Uri("s3://acme-agents/claims/2291/")
                    .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionResource),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionResource)
            .isEqualTo(betaManagedAgentsBedrockSessionResource)
    }

    @Test
    fun ofS3Object() {
        val s3Object =
            BetaManagedAgentsS3ObjectResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1c")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description(null)
                .instructions(null)
                .mountPath("/mnt/workspace/report.xlsx")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/templates/report.xlsx")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsBedrockSessionResource =
            BetaManagedAgentsBedrockSessionResource.ofS3Object(s3Object)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionResource))
            .isEqualTo(mapOf("s3Object" to Optional.of(s3Object)))
    }

    @Test
    fun ofS3ObjectRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionResource =
            BetaManagedAgentsBedrockSessionResource.ofS3Object(
                BetaManagedAgentsS3ObjectResource.builder()
                    .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1c")
                    .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .description(null)
                    .instructions(null)
                    .mountPath("/mnt/workspace/report.xlsx")
                    .region("us-east-1")
                    .s3Uri("s3://acme-agents/templates/report.xlsx")
                    .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionResource),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionResource)
            .isEqualTo(betaManagedAgentsBedrockSessionResource)
    }

    @Test
    fun ofSandboxPath() {
        val sandboxPath =
            BetaManagedAgentsSandboxPathResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1d")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("Rate tables for 2026")
                .instructions(null)
                .isOutput(false)
                .path("/opt/reference-data")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsBedrockSessionResource =
            BetaManagedAgentsBedrockSessionResource.ofSandboxPath(sandboxPath)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionResource))
            .isEqualTo(mapOf("sandboxPath" to Optional.of(sandboxPath)))
    }

    @Test
    fun ofSandboxPathRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionResource =
            BetaManagedAgentsBedrockSessionResource.ofSandboxPath(
                BetaManagedAgentsSandboxPathResource.builder()
                    .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1d")
                    .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .description("Rate tables for 2026")
                    .instructions(null)
                    .isOutput(false)
                    .path("/opt/reference-data")
                    .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionResource),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionResource)
            .isEqualTo(betaManagedAgentsBedrockSessionResource)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaManagedAgentsBedrockSessionResource =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to "sesrsc_011CZkZB2nPq8yVxKdE4wQ1a",
                            "created_at" to "2026-03-15T10:00:00Z",
                            "description" to "Per-user preferences and project context.",
                            "instructions" to
                                "Check the formatting preferences before you write a report.",
                            "updated_at" to "2026-03-15T10:00:00Z",
                            "is_output" to false,
                            "mount_path" to "/mnt/claim",
                            "region" to "us-east-1",
                            "s3_uri" to "s3://acme-agents/claims/2291/",
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionResource>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionResource.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsBedrockSessionResource.id())
            .isEqualTo("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
        assertThat(betaManagedAgentsBedrockSessionResource.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSessionResource.description())
            .contains("Per-user preferences and project context.")
        assertThat(betaManagedAgentsBedrockSessionResource.instructions())
            .contains("Check the formatting preferences before you write a report.")
        assertThat(betaManagedAgentsBedrockSessionResource.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSessionResource.isOutput()).contains(false)
        assertThat(betaManagedAgentsBedrockSessionResource.mountPath()).contains("/mnt/claim")
        assertThat(betaManagedAgentsBedrockSessionResource.region()).contains("us-east-1")
        assertThat(betaManagedAgentsBedrockSessionResource.s3Uri())
            .contains("s3://acme-agents/claims/2291/")

        val mismatchedBetaManagedAgentsBedrockSessionResource =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to listOf("invalid"),
                            "created_at" to listOf("invalid"),
                            "description" to listOf("invalid"),
                            "instructions" to listOf("invalid"),
                            "updated_at" to listOf("invalid"),
                            "is_output" to listOf("invalid"),
                            "mount_path" to listOf("invalid"),
                            "region" to listOf("invalid"),
                            "s3_uri" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionResource>(),
                )

        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaManagedAgentsBedrockSessionResource.id()
        }
        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaManagedAgentsBedrockSessionResource.createdAt()
        }
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResource.description()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResource.instructions()).isEmpty
        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaManagedAgentsBedrockSessionResource.updatedAt()
        }
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResource.isOutput()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResource.mountPath()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResource.region()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResource.s3Uri()).isEmpty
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
        val betaManagedAgentsBedrockSessionResource =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionResource>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionResource.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThrows<AnthropicInvalidDataException> { betaManagedAgentsBedrockSessionResource.id() }
        assertThrows<AnthropicInvalidDataException> {
            betaManagedAgentsBedrockSessionResource.createdAt()
        }
        assertThat(betaManagedAgentsBedrockSessionResource.description()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResource.instructions()).isEmpty
        assertThrows<AnthropicInvalidDataException> {
            betaManagedAgentsBedrockSessionResource.updatedAt()
        }
        assertThat(betaManagedAgentsBedrockSessionResource.isOutput()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResource.mountPath()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResource.region()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResource.s3Uri()).isEmpty
    }

    private fun presentVariants(
        betaManagedAgentsBedrockSessionResource: BetaManagedAgentsBedrockSessionResource
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "memoryStore" to betaManagedAgentsBedrockSessionResource.memoryStore(),
                "s3Mount" to betaManagedAgentsBedrockSessionResource.s3Mount(),
                "s3Object" to betaManagedAgentsBedrockSessionResource.s3Object(),
                "sandboxPath" to betaManagedAgentsBedrockSessionResource.sandboxPath(),
            )
            .filterValues { it.isPresent }
}

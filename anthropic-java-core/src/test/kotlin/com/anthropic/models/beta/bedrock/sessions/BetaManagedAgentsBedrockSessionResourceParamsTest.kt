package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.BetaManagedAgentsMemoryStoreResourceParam
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockSessionResourceParamsTest {

    @Test
    fun ofMemoryStore() {
        val memoryStore =
            BetaManagedAgentsMemoryStoreResourceParam.builder()
                .memoryStoreId("memstore_c")
                .access(BetaManagedAgentsMemoryStoreResourceParam.Access.READ_WRITE)
                .instructions("instructions")
                .build()

        val betaManagedAgentsBedrockSessionResourceParams =
            BetaManagedAgentsBedrockSessionResourceParams.ofMemoryStore(memoryStore)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionResourceParams))
            .isEqualTo(mapOf("memoryStore" to Optional.of(memoryStore)))
    }

    @Test
    fun ofMemoryStoreRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionResourceParams =
            BetaManagedAgentsBedrockSessionResourceParams.ofMemoryStore(
                BetaManagedAgentsMemoryStoreResourceParam.builder()
                    .memoryStoreId("memstore_c")
                    .access(BetaManagedAgentsMemoryStoreResourceParam.Access.READ_WRITE)
                    .instructions("instructions")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionResourceParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionResourceParams),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionResourceParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionResourceParams)
            .isEqualTo(betaManagedAgentsBedrockSessionResourceParams)
    }

    @Test
    fun ofS3Mount() {
        val s3Mount =
            BetaManagedAgentsS3MountResourceParams.builder()
                .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_ONLY)
                .mountPath("/mnt/claim")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/claims/2291/")
                .description("The documents filed with claim 2291")
                .instructions("Cite the file and page for every fact you take from these.")
                .isOutput(true)
                .build()

        val betaManagedAgentsBedrockSessionResourceParams =
            BetaManagedAgentsBedrockSessionResourceParams.ofS3Mount(s3Mount)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionResourceParams))
            .isEqualTo(mapOf("s3Mount" to Optional.of(s3Mount)))
    }

    @Test
    fun ofS3MountRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionResourceParams =
            BetaManagedAgentsBedrockSessionResourceParams.ofS3Mount(
                BetaManagedAgentsS3MountResourceParams.builder()
                    .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_ONLY)
                    .mountPath("/mnt/claim")
                    .region("us-east-1")
                    .s3Uri("s3://acme-agents/claims/2291/")
                    .description("The documents filed with claim 2291")
                    .instructions("Cite the file and page for every fact you take from these.")
                    .isOutput(true)
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionResourceParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionResourceParams),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionResourceParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionResourceParams)
            .isEqualTo(betaManagedAgentsBedrockSessionResourceParams)
    }

    @Test
    fun ofS3Object() {
        val s3Object =
            BetaManagedAgentsS3ObjectResourceParams.builder()
                .mountPath("/mnt/workspace/report.xlsx")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/templates/report.xlsx")
                .description("description")
                .instructions("instructions")
                .build()

        val betaManagedAgentsBedrockSessionResourceParams =
            BetaManagedAgentsBedrockSessionResourceParams.ofS3Object(s3Object)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionResourceParams))
            .isEqualTo(mapOf("s3Object" to Optional.of(s3Object)))
    }

    @Test
    fun ofS3ObjectRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionResourceParams =
            BetaManagedAgentsBedrockSessionResourceParams.ofS3Object(
                BetaManagedAgentsS3ObjectResourceParams.builder()
                    .mountPath("/mnt/workspace/report.xlsx")
                    .region("us-east-1")
                    .s3Uri("s3://acme-agents/templates/report.xlsx")
                    .description("description")
                    .instructions("instructions")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionResourceParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionResourceParams),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionResourceParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionResourceParams)
            .isEqualTo(betaManagedAgentsBedrockSessionResourceParams)
    }

    @Test
    fun ofSandboxPath() {
        val sandboxPath =
            BetaManagedAgentsSandboxPathResourceParams.builder()
                .path("/opt/reference-data")
                .description("Rate tables for 2026")
                .instructions("instructions")
                .isOutput(true)
                .build()

        val betaManagedAgentsBedrockSessionResourceParams =
            BetaManagedAgentsBedrockSessionResourceParams.ofSandboxPath(sandboxPath)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionResourceParams))
            .isEqualTo(mapOf("sandboxPath" to Optional.of(sandboxPath)))
    }

    @Test
    fun ofSandboxPathRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionResourceParams =
            BetaManagedAgentsBedrockSessionResourceParams.ofSandboxPath(
                BetaManagedAgentsSandboxPathResourceParams.builder()
                    .path("/opt/reference-data")
                    .description("Rate tables for 2026")
                    .instructions("instructions")
                    .isOutput(true)
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionResourceParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionResourceParams),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionResourceParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionResourceParams)
            .isEqualTo(betaManagedAgentsBedrockSessionResourceParams)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaManagedAgentsBedrockSessionResourceParams =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "instructions" to "instructions",
                            "mount_path" to "/mnt/claim",
                            "region" to "us-east-1",
                            "s3_uri" to "s3://acme-agents/claims/2291/",
                            "description" to "The documents filed with claim 2291",
                            "is_output" to true,
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionResourceParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionResourceParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsBedrockSessionResourceParams.instructions())
            .contains("instructions")
        assertThat(betaManagedAgentsBedrockSessionResourceParams.mountPath()).contains("/mnt/claim")
        assertThat(betaManagedAgentsBedrockSessionResourceParams.region()).contains("us-east-1")
        assertThat(betaManagedAgentsBedrockSessionResourceParams.s3Uri())
            .contains("s3://acme-agents/claims/2291/")
        assertThat(betaManagedAgentsBedrockSessionResourceParams.description())
            .contains("The documents filed with claim 2291")
        assertThat(betaManagedAgentsBedrockSessionResourceParams.isOutput()).contains(true)

        val mismatchedBetaManagedAgentsBedrockSessionResourceParams =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "instructions" to listOf("invalid"),
                            "mount_path" to listOf("invalid"),
                            "region" to listOf("invalid"),
                            "s3_uri" to listOf("invalid"),
                            "description" to listOf("invalid"),
                            "is_output" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionResourceParams>(),
                )

        assertThat(mismatchedBetaManagedAgentsBedrockSessionResourceParams.instructions()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResourceParams.mountPath()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResourceParams.region()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResourceParams.s3Uri()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResourceParams.description()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionResourceParams.isOutput()).isEmpty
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
        val betaManagedAgentsBedrockSessionResourceParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionResourceParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionResourceParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsBedrockSessionResourceParams.instructions()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResourceParams.mountPath()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResourceParams.region()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResourceParams.s3Uri()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResourceParams.description()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionResourceParams.isOutput()).isEmpty
    }

    private fun presentVariants(
        betaManagedAgentsBedrockSessionResourceParams: BetaManagedAgentsBedrockSessionResourceParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "memoryStore" to betaManagedAgentsBedrockSessionResourceParams.memoryStore(),
                "s3Mount" to betaManagedAgentsBedrockSessionResourceParams.s3Mount(),
                "s3Object" to betaManagedAgentsBedrockSessionResourceParams.s3Object(),
                "sandboxPath" to betaManagedAgentsBedrockSessionResourceParams.sandboxPath(),
            )
            .filterValues { it.isPresent }
}

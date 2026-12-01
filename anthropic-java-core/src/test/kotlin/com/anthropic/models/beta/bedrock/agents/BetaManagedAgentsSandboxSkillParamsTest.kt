package com.anthropic.models.beta.bedrock.agents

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

internal class BetaManagedAgentsSandboxSkillParamsTest {

    @Test
    fun ofSandboxPath() {
        val sandboxPath = BetaManagedAgentsSandboxPathSkillParams.of("/workspace/skills")

        val betaManagedAgentsSandboxSkillParams =
            BetaManagedAgentsSandboxSkillParams.ofSandboxPath(sandboxPath)

        assertThat(presentVariants(betaManagedAgentsSandboxSkillParams))
            .isEqualTo(mapOf("sandboxPath" to Optional.of(sandboxPath)))
    }

    @Test
    fun ofSandboxPathRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSandboxSkillParams =
            BetaManagedAgentsSandboxSkillParams.ofSandboxPath(
                BetaManagedAgentsSandboxPathSkillParams.of("/workspace/skills")
            )

        val roundtrippedBetaManagedAgentsSandboxSkillParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSandboxSkillParams),
                jacksonTypeRef<BetaManagedAgentsSandboxSkillParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSandboxSkillParams)
            .isEqualTo(betaManagedAgentsSandboxSkillParams)
    }

    @Test
    fun ofS3Mount() {
        val s3Mount =
            BetaManagedAgentsS3MountSkillParams.builder()
                .mountPath("/mnt/team-skills")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/skills/claims/")
                .build()

        val betaManagedAgentsSandboxSkillParams =
            BetaManagedAgentsSandboxSkillParams.ofS3Mount(s3Mount)

        assertThat(presentVariants(betaManagedAgentsSandboxSkillParams))
            .isEqualTo(mapOf("s3Mount" to Optional.of(s3Mount)))
    }

    @Test
    fun ofS3MountRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSandboxSkillParams =
            BetaManagedAgentsSandboxSkillParams.ofS3Mount(
                BetaManagedAgentsS3MountSkillParams.builder()
                    .mountPath("/mnt/team-skills")
                    .region("us-east-1")
                    .s3Uri("s3://acme-agents/skills/claims/")
                    .build()
            )

        val roundtrippedBetaManagedAgentsSandboxSkillParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSandboxSkillParams),
                jacksonTypeRef<BetaManagedAgentsSandboxSkillParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSandboxSkillParams)
            .isEqualTo(betaManagedAgentsSandboxSkillParams)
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
        val betaManagedAgentsSandboxSkillParams =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsSandboxSkillParams>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsSandboxSkillParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsSandboxSkillParams: BetaManagedAgentsSandboxSkillParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "sandboxPath" to betaManagedAgentsSandboxSkillParams.sandboxPath(),
                "s3Mount" to betaManagedAgentsSandboxSkillParams.s3Mount(),
            )
            .filterValues { it.isPresent }
}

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

internal class BetaManagedAgentsSandboxSkillTest {

    @Test
    fun ofSandboxPath() {
        val sandboxPath = BetaManagedAgentsSandboxPathSkill.of("/workspace/skills")

        val betaManagedAgentsSandboxSkill = BetaManagedAgentsSandboxSkill.ofSandboxPath(sandboxPath)

        assertThat(presentVariants(betaManagedAgentsSandboxSkill))
            .isEqualTo(mapOf("sandboxPath" to Optional.of(sandboxPath)))
    }

    @Test
    fun ofSandboxPathRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSandboxSkill =
            BetaManagedAgentsSandboxSkill.ofSandboxPath(
                BetaManagedAgentsSandboxPathSkill.of("/workspace/skills")
            )

        val roundtrippedBetaManagedAgentsSandboxSkill =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSandboxSkill),
                jacksonTypeRef<BetaManagedAgentsSandboxSkill>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSandboxSkill)
            .isEqualTo(betaManagedAgentsSandboxSkill)
    }

    @Test
    fun ofS3Mount() {
        val s3Mount =
            BetaManagedAgentsS3MountSkill.builder()
                .mountPath("/mnt/team-skills")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/skills/claims/")
                .build()

        val betaManagedAgentsSandboxSkill = BetaManagedAgentsSandboxSkill.ofS3Mount(s3Mount)

        assertThat(presentVariants(betaManagedAgentsSandboxSkill))
            .isEqualTo(mapOf("s3Mount" to Optional.of(s3Mount)))
    }

    @Test
    fun ofS3MountRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSandboxSkill =
            BetaManagedAgentsSandboxSkill.ofS3Mount(
                BetaManagedAgentsS3MountSkill.builder()
                    .mountPath("/mnt/team-skills")
                    .region("us-east-1")
                    .s3Uri("s3://acme-agents/skills/claims/")
                    .build()
            )

        val roundtrippedBetaManagedAgentsSandboxSkill =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSandboxSkill),
                jacksonTypeRef<BetaManagedAgentsSandboxSkill>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSandboxSkill)
            .isEqualTo(betaManagedAgentsSandboxSkill)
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
        val betaManagedAgentsSandboxSkill =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsSandboxSkill>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaManagedAgentsSandboxSkill.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsSandboxSkill: BetaManagedAgentsSandboxSkill
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "sandboxPath" to betaManagedAgentsSandboxSkill.sandboxPath(),
                "s3Mount" to betaManagedAgentsSandboxSkill.s3Mount(),
            )
            .filterValues { it.isPresent }
}

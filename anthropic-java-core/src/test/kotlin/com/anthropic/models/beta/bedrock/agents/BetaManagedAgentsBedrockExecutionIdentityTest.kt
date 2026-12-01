package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentity
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockExecutionIdentityTest {

    @Test
    fun ofAwsRole() {
        val awsRole = BetaManagedAgentsAwsRoleExecutionIdentity.of("role_arn")

        val betaManagedAgentsBedrockExecutionIdentity =
            BetaManagedAgentsBedrockExecutionIdentity.ofAwsRole(awsRole)

        assertThat(presentVariants(betaManagedAgentsBedrockExecutionIdentity))
            .isEqualTo(mapOf("awsRole" to Optional.of(awsRole)))
    }

    @Test
    fun ofAwsRoleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockExecutionIdentity =
            BetaManagedAgentsBedrockExecutionIdentity.ofAwsRole(
                BetaManagedAgentsAwsRoleExecutionIdentity.of("role_arn")
            )

        val roundtrippedBetaManagedAgentsBedrockExecutionIdentity =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockExecutionIdentity),
                jacksonTypeRef<BetaManagedAgentsBedrockExecutionIdentity>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockExecutionIdentity)
            .isEqualTo(betaManagedAgentsBedrockExecutionIdentity)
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
        val betaManagedAgentsBedrockExecutionIdentity =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockExecutionIdentity>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockExecutionIdentity.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockExecutionIdentity: BetaManagedAgentsBedrockExecutionIdentity
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("awsRole" to betaManagedAgentsBedrockExecutionIdentity.awsRole())
            .filterValues { it.isPresent }
}

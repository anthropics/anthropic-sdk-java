package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentityParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockExecutionIdentityParamsTest {

    @Test
    fun ofAwsRole() {
        val awsRole =
            BetaManagedAgentsAwsRoleExecutionIdentityParams.of("arn:aws:iam::228601553692:role/T")

        val betaManagedAgentsBedrockExecutionIdentityParams =
            BetaManagedAgentsBedrockExecutionIdentityParams.ofAwsRole(awsRole)

        assertThat(presentVariants(betaManagedAgentsBedrockExecutionIdentityParams))
            .isEqualTo(mapOf("awsRole" to Optional.of(awsRole)))
    }

    @Test
    fun ofAwsRoleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockExecutionIdentityParams =
            BetaManagedAgentsBedrockExecutionIdentityParams.ofAwsRole(
                BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                    "arn:aws:iam::228601553692:role/T"
                )
            )

        val roundtrippedBetaManagedAgentsBedrockExecutionIdentityParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockExecutionIdentityParams),
                jacksonTypeRef<BetaManagedAgentsBedrockExecutionIdentityParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockExecutionIdentityParams)
            .isEqualTo(betaManagedAgentsBedrockExecutionIdentityParams)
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
        val betaManagedAgentsBedrockExecutionIdentityParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockExecutionIdentityParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockExecutionIdentityParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockExecutionIdentityParams:
            BetaManagedAgentsBedrockExecutionIdentityParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "awsRole" to betaManagedAgentsBedrockExecutionIdentityParams.awsRole()
            )
            .filterValues { it.isPresent }
}

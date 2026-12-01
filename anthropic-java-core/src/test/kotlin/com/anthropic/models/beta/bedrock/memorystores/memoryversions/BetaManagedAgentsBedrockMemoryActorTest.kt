package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockMemoryActorTest {

    @Test
    fun ofSession() {
        val session =
            BetaManagedAgentsBedrockSessionActor.builder()
                .sessionId("session_id")
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val betaManagedAgentsBedrockMemoryActor =
            BetaManagedAgentsBedrockMemoryActor.ofSession(session)

        assertThat(presentVariants(betaManagedAgentsBedrockMemoryActor))
            .isEqualTo(mapOf("session" to Optional.of(session)))
    }

    @Test
    fun ofSessionRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMemoryActor =
            BetaManagedAgentsBedrockMemoryActor.ofSession(
                BetaManagedAgentsBedrockSessionActor.builder()
                    .sessionId("session_id")
                    .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                    .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockMemoryActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMemoryActor),
                jacksonTypeRef<BetaManagedAgentsBedrockMemoryActor>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMemoryActor)
            .isEqualTo(betaManagedAgentsBedrockMemoryActor)
    }

    @Test
    fun ofPerson() {
        val person =
            BetaManagedAgentsPersonActor.builder().issuer("issuer").subject("subject").build()

        val betaManagedAgentsBedrockMemoryActor =
            BetaManagedAgentsBedrockMemoryActor.ofPerson(person)

        assertThat(presentVariants(betaManagedAgentsBedrockMemoryActor))
            .isEqualTo(mapOf("person" to Optional.of(person)))
    }

    @Test
    fun ofPersonRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMemoryActor =
            BetaManagedAgentsBedrockMemoryActor.ofPerson(
                BetaManagedAgentsPersonActor.builder().issuer("issuer").subject("subject").build()
            )

        val roundtrippedBetaManagedAgentsBedrockMemoryActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMemoryActor),
                jacksonTypeRef<BetaManagedAgentsBedrockMemoryActor>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMemoryActor)
            .isEqualTo(betaManagedAgentsBedrockMemoryActor)
    }

    @Test
    fun ofRole() {
        val role = BetaManagedAgentsRoleActor.builder().arn("arn").roleId("role_id").build()

        val betaManagedAgentsBedrockMemoryActor = BetaManagedAgentsBedrockMemoryActor.ofRole(role)

        assertThat(presentVariants(betaManagedAgentsBedrockMemoryActor))
            .isEqualTo(mapOf("role" to Optional.of(role)))
    }

    @Test
    fun ofRoleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMemoryActor =
            BetaManagedAgentsBedrockMemoryActor.ofRole(
                BetaManagedAgentsRoleActor.builder().arn("arn").roleId("role_id").build()
            )

        val roundtrippedBetaManagedAgentsBedrockMemoryActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMemoryActor),
                jacksonTypeRef<BetaManagedAgentsBedrockMemoryActor>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMemoryActor)
            .isEqualTo(betaManagedAgentsBedrockMemoryActor)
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
        val betaManagedAgentsBedrockMemoryActor =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsBedrockMemoryActor>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockMemoryActor.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockMemoryActor: BetaManagedAgentsBedrockMemoryActor
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "session" to betaManagedAgentsBedrockMemoryActor.session(),
                "person" to betaManagedAgentsBedrockMemoryActor.person(),
                "role" to betaManagedAgentsBedrockMemoryActor.role(),
            )
            .filterValues { it.isPresent }
}

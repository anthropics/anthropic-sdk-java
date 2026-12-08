package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.organization.connectors.BetaConnectorApiActor
import com.anthropic.models.beta.organization.connectors.BetaConnectorUserActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaConnectorRequestResolvedByTest {

    @Test
    fun ofUserActor() {
        val userActor =
            BetaConnectorUserActor.builder()
                .emailAddress("email_address")
                .name("name")
                .userId("user_id")
                .build()

        val betaConnectorRequestResolvedBy = BetaConnectorRequestResolvedBy.ofUserActor(userActor)

        assertThat(presentVariants(betaConnectorRequestResolvedBy))
            .isEqualTo(mapOf("userActor" to Optional.of(userActor)))
    }

    @Test
    fun ofUserActorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRequestResolvedBy =
            BetaConnectorRequestResolvedBy.ofUserActor(
                BetaConnectorUserActor.builder()
                    .emailAddress("email_address")
                    .name("name")
                    .userId("user_id")
                    .build()
            )

        val roundtrippedBetaConnectorRequestResolvedBy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRequestResolvedBy),
                jacksonTypeRef<BetaConnectorRequestResolvedBy>(),
            )

        assertThat(roundtrippedBetaConnectorRequestResolvedBy)
            .isEqualTo(betaConnectorRequestResolvedBy)
    }

    @Test
    fun ofApiActor() {
        val apiActor = BetaConnectorApiActor.of("api_key_id")

        val betaConnectorRequestResolvedBy = BetaConnectorRequestResolvedBy.ofApiActor(apiActor)

        assertThat(presentVariants(betaConnectorRequestResolvedBy))
            .isEqualTo(mapOf("apiActor" to Optional.of(apiActor)))
    }

    @Test
    fun ofApiActorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRequestResolvedBy =
            BetaConnectorRequestResolvedBy.ofApiActor(BetaConnectorApiActor.of("api_key_id"))

        val roundtrippedBetaConnectorRequestResolvedBy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRequestResolvedBy),
                jacksonTypeRef<BetaConnectorRequestResolvedBy>(),
            )

        assertThat(roundtrippedBetaConnectorRequestResolvedBy)
            .isEqualTo(betaConnectorRequestResolvedBy)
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
        val betaConnectorRequestResolvedBy =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaConnectorRequestResolvedBy>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaConnectorRequestResolvedBy.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaConnectorRequestResolvedBy: BetaConnectorRequestResolvedBy
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "userActor" to betaConnectorRequestResolvedBy.userActor(),
                "apiActor" to betaConnectorRequestResolvedBy.apiActor(),
            )
            .filterValues { it.isPresent }
}

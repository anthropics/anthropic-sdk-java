package com.anthropic.models.beta.organization.plugins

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

internal class BetaPluginActorTest {

    @Test
    fun ofUser() {
        val user =
            BetaPluginUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        val betaPluginActor = BetaPluginActor.ofUser(user)

        assertThat(presentVariants(betaPluginActor)).isEqualTo(mapOf("user" to Optional.of(user)))
    }

    @Test
    fun ofUserRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginActor =
            BetaPluginActor.ofUser(
                BetaPluginUserActor.builder()
                    .emailAddress("user@example.com")
                    .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                    .build()
            )

        val roundtrippedBetaPluginActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginActor),
                jacksonTypeRef<BetaPluginActor>(),
            )

        assertThat(roundtrippedBetaPluginActor).isEqualTo(betaPluginActor)
    }

    @Test
    fun ofApi() {
        val api = BetaPluginApiActor.of("apikey_01BcDeFgHjKmNpQrStUvWxYz")

        val betaPluginActor = BetaPluginActor.ofApi(api)

        assertThat(presentVariants(betaPluginActor)).isEqualTo(mapOf("api" to Optional.of(api)))
    }

    @Test
    fun ofApiRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginActor =
            BetaPluginActor.ofApi(BetaPluginApiActor.of("apikey_01BcDeFgHjKmNpQrStUvWxYz"))

        val roundtrippedBetaPluginActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginActor),
                jacksonTypeRef<BetaPluginActor>(),
            )

        assertThat(roundtrippedBetaPluginActor).isEqualTo(betaPluginActor)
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
        val betaPluginActor =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaPluginActor>())

        val e = assertThrows<AnthropicInvalidDataException> { betaPluginActor.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(betaPluginActor: BetaPluginActor): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("user" to betaPluginActor.user(), "api" to betaPluginActor.api())
            .filterValues { it.isPresent }
}

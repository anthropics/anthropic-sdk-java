package com.anthropic.models.organization.plugins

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

internal class PluginActorTest {

    @Test
    fun ofUser() {
        val user =
            PluginUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        val pluginActor = PluginActor.ofUser(user)

        assertThat(presentVariants(pluginActor)).isEqualTo(mapOf("user" to Optional.of(user)))
    }

    @Test
    fun ofUserRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginActor =
            PluginActor.ofUser(
                PluginUserActor.builder()
                    .emailAddress("user@example.com")
                    .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                    .build()
            )

        val roundtrippedPluginActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginActor),
                jacksonTypeRef<PluginActor>(),
            )

        assertThat(roundtrippedPluginActor).isEqualTo(pluginActor)
    }

    @Test
    fun ofApi() {
        val api = PluginApiActor.of("apikey_01BcDeFgHjKmNpQrStUvWxYz")

        val pluginActor = PluginActor.ofApi(api)

        assertThat(presentVariants(pluginActor)).isEqualTo(mapOf("api" to Optional.of(api)))
    }

    @Test
    fun ofApiRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginActor = PluginActor.ofApi(PluginApiActor.of("apikey_01BcDeFgHjKmNpQrStUvWxYz"))

        val roundtrippedPluginActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginActor),
                jacksonTypeRef<PluginActor>(),
            )

        assertThat(roundtrippedPluginActor).isEqualTo(pluginActor)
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
        val pluginActor = jsonMapper().convertValue(testCase.value, jacksonTypeRef<PluginActor>())

        val e = assertThrows<AnthropicInvalidDataException> { pluginActor.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(pluginActor: PluginActor): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("user" to pluginActor.user(), "api" to pluginActor.api())
            .filterValues { it.isPresent }
}

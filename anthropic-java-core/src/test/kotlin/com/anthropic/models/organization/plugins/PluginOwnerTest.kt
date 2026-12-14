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

internal class PluginOwnerTest {

    @Test
    fun ofOrganization() {
        val organization = PluginOwnerOrganization.builder().build()

        val pluginOwner = PluginOwner.ofOrganization(organization)

        assertThat(presentVariants(pluginOwner))
            .isEqualTo(mapOf("organization" to Optional.of(organization)))
    }

    @Test
    fun ofOrganizationRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginOwner = PluginOwner.ofOrganization(PluginOwnerOrganization.builder().build())

        val roundtrippedPluginOwner =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginOwner),
                jacksonTypeRef<PluginOwner>(),
            )

        assertThat(roundtrippedPluginOwner).isEqualTo(pluginOwner)
    }

    @Test
    fun ofUser() {
        val user = PluginOwnerUser.of("user_01WxYzAbCdEfGhJkMnPqRsTu")

        val pluginOwner = PluginOwner.ofUser(user)

        assertThat(presentVariants(pluginOwner)).isEqualTo(mapOf("user" to Optional.of(user)))
    }

    @Test
    fun ofUserRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginOwner = PluginOwner.ofUser(PluginOwnerUser.of("user_01WxYzAbCdEfGhJkMnPqRsTu"))

        val roundtrippedPluginOwner =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginOwner),
                jacksonTypeRef<PluginOwner>(),
            )

        assertThat(roundtrippedPluginOwner).isEqualTo(pluginOwner)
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
        val pluginOwner = jsonMapper().convertValue(testCase.value, jacksonTypeRef<PluginOwner>())

        val e = assertThrows<AnthropicInvalidDataException> { pluginOwner.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(pluginOwner: PluginOwner): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "organization" to pluginOwner.organization(),
                "user" to pluginOwner.user(),
            )
            .filterValues { it.isPresent }
}

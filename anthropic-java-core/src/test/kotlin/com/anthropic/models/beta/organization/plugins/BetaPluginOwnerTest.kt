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

internal class BetaPluginOwnerTest {

    @Test
    fun ofOrganization() {
        val organization = BetaPluginOwnerOrganization.builder().build()

        val betaPluginOwner = BetaPluginOwner.ofOrganization(organization)

        assertThat(presentVariants(betaPluginOwner))
            .isEqualTo(mapOf("organization" to Optional.of(organization)))
    }

    @Test
    fun ofOrganizationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginOwner =
            BetaPluginOwner.ofOrganization(BetaPluginOwnerOrganization.builder().build())

        val roundtrippedBetaPluginOwner =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginOwner),
                jacksonTypeRef<BetaPluginOwner>(),
            )

        assertThat(roundtrippedBetaPluginOwner).isEqualTo(betaPluginOwner)
    }

    @Test
    fun ofUser() {
        val user = BetaPluginOwnerUser.of("user_01WxYzAbCdEfGhJkMnPqRsTu")

        val betaPluginOwner = BetaPluginOwner.ofUser(user)

        assertThat(presentVariants(betaPluginOwner)).isEqualTo(mapOf("user" to Optional.of(user)))
    }

    @Test
    fun ofUserRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginOwner =
            BetaPluginOwner.ofUser(BetaPluginOwnerUser.of("user_01WxYzAbCdEfGhJkMnPqRsTu"))

        val roundtrippedBetaPluginOwner =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginOwner),
                jacksonTypeRef<BetaPluginOwner>(),
            )

        assertThat(roundtrippedBetaPluginOwner).isEqualTo(betaPluginOwner)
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
        val betaPluginOwner =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaPluginOwner>())

        val e = assertThrows<AnthropicInvalidDataException> { betaPluginOwner.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(betaPluginOwner: BetaPluginOwner): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "organization" to betaPluginOwner.organization(),
                "user" to betaPluginOwner.user(),
            )
            .filterValues { it.isPresent }
}

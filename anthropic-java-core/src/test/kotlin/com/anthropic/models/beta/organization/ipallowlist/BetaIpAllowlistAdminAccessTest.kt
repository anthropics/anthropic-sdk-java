package com.anthropic.models.beta.organization.ipallowlist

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

internal class BetaIpAllowlistAdminAccessTest {

    @Test
    fun ofAnyAddress() {
        val anyAddress = BetaIpAllowlistAdminAccessAnyAddress.builder().build()

        val betaIpAllowlistAdminAccess = BetaIpAllowlistAdminAccess.ofAnyAddress(anyAddress)

        assertThat(presentVariants(betaIpAllowlistAdminAccess))
            .isEqualTo(mapOf("anyAddress" to Optional.of(anyAddress)))
    }

    @Test
    fun ofAnyAddressRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistAdminAccess =
            BetaIpAllowlistAdminAccess.ofAnyAddress(
                BetaIpAllowlistAdminAccessAnyAddress.builder().build()
            )

        val roundtrippedBetaIpAllowlistAdminAccess =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistAdminAccess),
                jacksonTypeRef<BetaIpAllowlistAdminAccess>(),
            )

        assertThat(roundtrippedBetaIpAllowlistAdminAccess).isEqualTo(betaIpAllowlistAdminAccess)
    }

    @Test
    fun ofListedAddressesOnly() {
        val listedAddressesOnly = BetaIpAllowlistAdminAccessListedAddressesOnly.builder().build()

        val betaIpAllowlistAdminAccess =
            BetaIpAllowlistAdminAccess.ofListedAddressesOnly(listedAddressesOnly)

        assertThat(presentVariants(betaIpAllowlistAdminAccess))
            .isEqualTo(mapOf("listedAddressesOnly" to Optional.of(listedAddressesOnly)))
    }

    @Test
    fun ofListedAddressesOnlyRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistAdminAccess =
            BetaIpAllowlistAdminAccess.ofListedAddressesOnly(
                BetaIpAllowlistAdminAccessListedAddressesOnly.builder().build()
            )

        val roundtrippedBetaIpAllowlistAdminAccess =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistAdminAccess),
                jacksonTypeRef<BetaIpAllowlistAdminAccess>(),
            )

        assertThat(roundtrippedBetaIpAllowlistAdminAccess).isEqualTo(betaIpAllowlistAdminAccess)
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
        val betaIpAllowlistAdminAccess =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaIpAllowlistAdminAccess>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaIpAllowlistAdminAccess.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaIpAllowlistAdminAccess: BetaIpAllowlistAdminAccess
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "anyAddress" to betaIpAllowlistAdminAccess.anyAddress(),
                "listedAddressesOnly" to betaIpAllowlistAdminAccess.listedAddressesOnly(),
            )
            .filterValues { it.isPresent }
}

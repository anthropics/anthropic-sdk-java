package com.anthropic.models.beta.bedrock.memorystores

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

internal class BetaManagedAgentsMemoryStoreBackendTest {

    @Test
    fun ofManaged() {
        val managed = BetaManagedAgentsManagedMemoryStoreBackend.builder().build()

        val betaManagedAgentsMemoryStoreBackend =
            BetaManagedAgentsMemoryStoreBackend.ofManaged(managed)

        assertThat(presentVariants(betaManagedAgentsMemoryStoreBackend))
            .isEqualTo(mapOf("managed" to Optional.of(managed)))
    }

    @Test
    fun ofManagedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMemoryStoreBackend =
            BetaManagedAgentsMemoryStoreBackend.ofManaged(
                BetaManagedAgentsManagedMemoryStoreBackend.builder().build()
            )

        val roundtrippedBetaManagedAgentsMemoryStoreBackend =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMemoryStoreBackend),
                jacksonTypeRef<BetaManagedAgentsMemoryStoreBackend>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMemoryStoreBackend)
            .isEqualTo(betaManagedAgentsMemoryStoreBackend)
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
        val betaManagedAgentsMemoryStoreBackend =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsMemoryStoreBackend>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsMemoryStoreBackend.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsMemoryStoreBackend: BetaManagedAgentsMemoryStoreBackend
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("managed" to betaManagedAgentsMemoryStoreBackend.managed())
            .filterValues { it.isPresent }
}

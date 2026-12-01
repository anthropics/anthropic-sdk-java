package com.anthropic.models.beta.bedrock.sessions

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

internal class BetaManagedAgentsBedrockSessionListItemResourceTest {

    @Test
    fun ofMemoryStore() {
        val memoryStore =
            BetaManagedAgentsBedrockSessionListItemMemoryStoreResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .build()

        val betaManagedAgentsBedrockSessionListItemResource =
            BetaManagedAgentsBedrockSessionListItemResource.ofMemoryStore(memoryStore)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionListItemResource))
            .isEqualTo(mapOf("memoryStore" to Optional.of(memoryStore)))
    }

    @Test
    fun ofMemoryStoreRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionListItemResource =
            BetaManagedAgentsBedrockSessionListItemResource.ofMemoryStore(
                BetaManagedAgentsBedrockSessionListItemMemoryStoreResource.builder()
                    .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionListItemResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionListItemResource),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionListItemResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionListItemResource)
            .isEqualTo(betaManagedAgentsBedrockSessionListItemResource)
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
        val betaManagedAgentsBedrockSessionListItemResource =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionListItemResource>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionListItemResource.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockSessionListItemResource:
            BetaManagedAgentsBedrockSessionListItemResource
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "memoryStore" to betaManagedAgentsBedrockSessionListItemResource.memoryStore()
            )
            .filterValues { it.isPresent }
}

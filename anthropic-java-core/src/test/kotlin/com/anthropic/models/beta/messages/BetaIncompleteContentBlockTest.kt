package com.anthropic.models.beta.messages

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

internal class BetaIncompleteContentBlockTest {

    @Test
    fun ofIncompleteText() {
        val incompleteText =
            BetaIncompleteTextBlock.builder()
                .addCitation(
                    BetaCitationCharLocation.builder()
                        .citedText("The grass is green. The sky is blue.")
                        .documentIndex(0L)
                        .documentTitle("My Document")
                        .endCharIndex(36L)
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .startCharIndex(0L)
                        .build()
                )
                .text("text")
                .build()

        val betaIncompleteContentBlock = BetaIncompleteContentBlock.ofIncompleteText(incompleteText)

        assertThat(presentVariants(betaIncompleteContentBlock))
            .isEqualTo(mapOf("incompleteText" to Optional.of(incompleteText)))
    }

    @Test
    fun ofIncompleteTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteText(
                BetaIncompleteTextBlock.builder()
                    .addCitation(
                        BetaCitationCharLocation.builder()
                            .citedText("The grass is green. The sky is blue.")
                            .documentIndex(0L)
                            .documentTitle("My Document")
                            .endCharIndex(36L)
                            .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                            .startCharIndex(0L)
                            .build()
                    )
                    .text("text")
                    .build()
            )

        val roundtrippedBetaIncompleteContentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteContentBlock),
                jacksonTypeRef<BetaIncompleteContentBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteContentBlock).isEqualTo(betaIncompleteContentBlock)
    }

    @Test
    fun ofIncompleteThinking() {
        val incompleteThinking = BetaIncompleteThinkingBlock.of("thinking")

        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteThinking(incompleteThinking)

        assertThat(presentVariants(betaIncompleteContentBlock))
            .isEqualTo(mapOf("incompleteThinking" to Optional.of(incompleteThinking)))
    }

    @Test
    fun ofIncompleteThinkingRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteThinking(
                BetaIncompleteThinkingBlock.of("thinking")
            )

        val roundtrippedBetaIncompleteContentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteContentBlock),
                jacksonTypeRef<BetaIncompleteContentBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteContentBlock).isEqualTo(betaIncompleteContentBlock)
    }

    @Test
    fun ofIncompleteToolUse() {
        val incompleteToolUse =
            BetaIncompleteToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .toolUseId("tool_use_id")
                .toolsetName("toolset_name")
                .caller(BetaDirectCaller.builder().build())
                .build()

        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteToolUse(incompleteToolUse)

        assertThat(presentVariants(betaIncompleteContentBlock))
            .isEqualTo(mapOf("incompleteToolUse" to Optional.of(incompleteToolUse)))
    }

    @Test
    fun ofIncompleteToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteToolUse(
                BetaIncompleteToolUseBlock.builder()
                    .name("name")
                    .partialJson("partial_json")
                    .toolUseId("tool_use_id")
                    .toolsetName("toolset_name")
                    .caller(BetaDirectCaller.builder().build())
                    .build()
            )

        val roundtrippedBetaIncompleteContentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteContentBlock),
                jacksonTypeRef<BetaIncompleteContentBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteContentBlock).isEqualTo(betaIncompleteContentBlock)
    }

    @Test
    fun ofIncompleteServerToolUse() {
        val incompleteServerToolUse =
            BetaIncompleteServerToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .toolUseId("tool_use_id")
                .caller(BetaDirectCaller.builder().build())
                .build()

        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteServerToolUse(incompleteServerToolUse)

        assertThat(presentVariants(betaIncompleteContentBlock))
            .isEqualTo(mapOf("incompleteServerToolUse" to Optional.of(incompleteServerToolUse)))
    }

    @Test
    fun ofIncompleteServerToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteServerToolUse(
                BetaIncompleteServerToolUseBlock.builder()
                    .name("name")
                    .partialJson("partial_json")
                    .toolUseId("tool_use_id")
                    .caller(BetaDirectCaller.builder().build())
                    .build()
            )

        val roundtrippedBetaIncompleteContentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteContentBlock),
                jacksonTypeRef<BetaIncompleteContentBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteContentBlock).isEqualTo(betaIncompleteContentBlock)
    }

    @Test
    fun ofIncompleteMcpToolUse() {
        val incompleteMcpToolUse =
            BetaIncompleteMcpToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .serverName("server_name")
                .toolUseId("tool_use_id")
                .build()

        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteMcpToolUse(incompleteMcpToolUse)

        assertThat(presentVariants(betaIncompleteContentBlock))
            .isEqualTo(mapOf("incompleteMcpToolUse" to Optional.of(incompleteMcpToolUse)))
    }

    @Test
    fun ofIncompleteMcpToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteContentBlock =
            BetaIncompleteContentBlock.ofIncompleteMcpToolUse(
                BetaIncompleteMcpToolUseBlock.builder()
                    .name("name")
                    .partialJson("partial_json")
                    .serverName("server_name")
                    .toolUseId("tool_use_id")
                    .build()
            )

        val roundtrippedBetaIncompleteContentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteContentBlock),
                jacksonTypeRef<BetaIncompleteContentBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteContentBlock).isEqualTo(betaIncompleteContentBlock)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaIncompleteContentBlock =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "name" to "name",
                            "partial_json" to "partial_json",
                            "tool_use_id" to "tool_use_id",
                            "caller" to mapOf("type" to "direct"),
                        )
                    ),
                    jacksonTypeRef<BetaIncompleteContentBlock>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> { betaIncompleteContentBlock.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaIncompleteContentBlock.name()).contains("name")
        assertThat(betaIncompleteContentBlock.partialJson()).contains("partial_json")
        assertThat(betaIncompleteContentBlock.toolUseId()).contains("tool_use_id")
        assertThat(betaIncompleteContentBlock.caller())
            .contains(BetaToolUseCaller.ofDirect(BetaDirectCaller.builder().build()))

        val mismatchedBetaIncompleteContentBlock =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "name" to listOf("invalid"),
                            "partial_json" to listOf("invalid"),
                            "tool_use_id" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaIncompleteContentBlock>(),
                )

        assertThat(mismatchedBetaIncompleteContentBlock.name()).isEmpty
        assertThat(mismatchedBetaIncompleteContentBlock.partialJson()).isEmpty
        assertThat(mismatchedBetaIncompleteContentBlock.toolUseId()).isEmpty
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
        val betaIncompleteContentBlock =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaIncompleteContentBlock>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaIncompleteContentBlock.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaIncompleteContentBlock.name()).isEmpty
        assertThat(betaIncompleteContentBlock.partialJson()).isEmpty
        assertThat(betaIncompleteContentBlock.toolUseId()).isEmpty
        assertThat(betaIncompleteContentBlock.caller()).isEmpty
    }

    private fun presentVariants(
        betaIncompleteContentBlock: BetaIncompleteContentBlock
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "incompleteText" to betaIncompleteContentBlock.incompleteText(),
                "incompleteThinking" to betaIncompleteContentBlock.incompleteThinking(),
                "incompleteToolUse" to betaIncompleteContentBlock.incompleteToolUse(),
                "incompleteServerToolUse" to betaIncompleteContentBlock.incompleteServerToolUse(),
                "incompleteMcpToolUse" to betaIncompleteContentBlock.incompleteMcpToolUse(),
            )
            .filterValues { it.isPresent }
}

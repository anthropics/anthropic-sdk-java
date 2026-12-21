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

internal class BetaStopDetailsTest {

    @Test
    fun ofRefusal() {
        val refusal =
            BetaRefusalStopDetails.builder()
                .category(BetaRefusalStopDetails.Category.CYBER)
                .explanation(
                    "This request was declined because it conflicts with Anthropic's Usage Policy."
                )
                .fallbackCreditToken("QW50aHJvcGljL0NsYXVkZQ==")
                .fallbackHasPrefillClaim(true)
                .recommendedModel("claude-opus-4-8")
                .availableOnOtherModelResumption("token")
                .build()

        val betaStopDetails = BetaStopDetails.ofRefusal(refusal)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("refusal" to Optional.of(refusal)))
    }

    @Test
    fun ofRefusalRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails =
            BetaStopDetails.ofRefusal(
                BetaRefusalStopDetails.builder()
                    .category(BetaRefusalStopDetails.Category.CYBER)
                    .explanation(
                        "This request was declined because it conflicts with Anthropic's Usage Policy."
                    )
                    .fallbackCreditToken("QW50aHJvcGljL0NsYXVkZQ==")
                    .fallbackHasPrefillClaim(true)
                    .recommendedModel("claude-opus-4-8")
                    .availableOnOtherModelResumption("token")
                    .build()
            )

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofPauseTurn() {
        val pauseTurn = BetaPauseStopDetails.builder().availableResumption("token").build()

        val betaStopDetails = BetaStopDetails.ofPauseTurn(pauseTurn)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("pauseTurn" to Optional.of(pauseTurn)))
    }

    @Test
    fun ofPauseTurnRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails =
            BetaStopDetails.ofPauseTurn(
                BetaPauseStopDetails.builder().availableResumption("token").build()
            )

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofMaxTokens() {
        val maxTokens = BetaMaxTokensStopDetails.builder().availableResumption("token").build()

        val betaStopDetails = BetaStopDetails.ofMaxTokens(maxTokens)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("maxTokens" to Optional.of(maxTokens)))
    }

    @Test
    fun ofMaxTokensRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails =
            BetaStopDetails.ofMaxTokens(
                BetaMaxTokensStopDetails.builder().availableResumption("token").build()
            )

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofServerTimeout() {
        val serverTimeout =
            BetaServerTimeoutStopDetails.builder().availableResumption("token").build()

        val betaStopDetails = BetaStopDetails.ofServerTimeout(serverTimeout)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("serverTimeout" to Optional.of(serverTimeout)))
    }

    @Test
    fun ofServerTimeoutRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails =
            BetaStopDetails.ofServerTimeout(
                BetaServerTimeoutStopDetails.builder().availableResumption("token").build()
            )

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofEndTurn() {
        val endTurn = BetaEndTurnStopDetails.builder().build()

        val betaStopDetails = BetaStopDetails.ofEndTurn(endTurn)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("endTurn" to Optional.of(endTurn)))
    }

    @Test
    fun ofEndTurnRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails = BetaStopDetails.ofEndTurn(BetaEndTurnStopDetails.builder().build())

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofToolUse() {
        val toolUse = BetaToolUseStopDetails.builder().build()

        val betaStopDetails = BetaStopDetails.ofToolUse(toolUse)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("toolUse" to Optional.of(toolUse)))
    }

    @Test
    fun ofToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails = BetaStopDetails.ofToolUse(BetaToolUseStopDetails.builder().build())

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofStopSequence() {
        val stopSequence = BetaStopSequenceStopDetails.builder().build()

        val betaStopDetails = BetaStopDetails.ofStopSequence(stopSequence)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("stopSequence" to Optional.of(stopSequence)))
    }

    @Test
    fun ofStopSequenceRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails =
            BetaStopDetails.ofStopSequence(BetaStopSequenceStopDetails.builder().build())

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofCompaction() {
        val compaction = BetaCompactionStopDetails.builder().build()

        val betaStopDetails = BetaStopDetails.ofCompaction(compaction)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("compaction" to Optional.of(compaction)))
    }

    @Test
    fun ofCompactionRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails =
            BetaStopDetails.ofCompaction(BetaCompactionStopDetails.builder().build())

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofModelContextWindowExceeded() {
        val modelContextWindowExceeded = BetaModelContextWindowExceededStopDetails.builder().build()

        val betaStopDetails =
            BetaStopDetails.ofModelContextWindowExceeded(modelContextWindowExceeded)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(
                mapOf("modelContextWindowExceeded" to Optional.of(modelContextWindowExceeded))
            )
    }

    @Test
    fun ofModelContextWindowExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails =
            BetaStopDetails.ofModelContextWindowExceeded(
                BetaModelContextWindowExceededStopDetails.builder().build()
            )

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
    }

    @Test
    fun ofSchemaEnforcementFailed() {
        val schemaEnforcementFailed = BetaSchemaEnforcementFailedStopDetails.builder().build()

        val betaStopDetails = BetaStopDetails.ofSchemaEnforcementFailed(schemaEnforcementFailed)

        assertThat(presentVariants(betaStopDetails))
            .isEqualTo(mapOf("schemaEnforcementFailed" to Optional.of(schemaEnforcementFailed)))
    }

    @Test
    fun ofSchemaEnforcementFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopDetails =
            BetaStopDetails.ofSchemaEnforcementFailed(
                BetaSchemaEnforcementFailedStopDetails.builder().build()
            )

        val roundtrippedBetaStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopDetails),
                jacksonTypeRef<BetaStopDetails>(),
            )

        assertThat(roundtrippedBetaStopDetails).isEqualTo(betaStopDetails)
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
        val betaStopDetails =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaStopDetails>())

        val e = assertThrows<AnthropicInvalidDataException> { betaStopDetails.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(betaStopDetails: BetaStopDetails): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "refusal" to betaStopDetails.refusal(),
                "pauseTurn" to betaStopDetails.pauseTurn(),
                "maxTokens" to betaStopDetails.maxTokens(),
                "serverTimeout" to betaStopDetails.serverTimeout(),
                "endTurn" to betaStopDetails.endTurn(),
                "toolUse" to betaStopDetails.toolUse(),
                "stopSequence" to betaStopDetails.stopSequence(),
                "compaction" to betaStopDetails.compaction(),
                "modelContextWindowExceeded" to betaStopDetails.modelContextWindowExceeded(),
                "schemaEnforcementFailed" to betaStopDetails.schemaEnforcementFailed(),
            )
            .filterValues { it.isPresent }
}

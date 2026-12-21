package com.anthropic.models.beta.compliance.review.items

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.messages.BetaCacheCreation
import com.anthropic.models.beta.messages.BetaCitationCharLocation
import com.anthropic.models.beta.messages.BetaClearToolUses20250919EditResponse
import com.anthropic.models.beta.messages.BetaContainer
import com.anthropic.models.beta.messages.BetaContainerSkill
import com.anthropic.models.beta.messages.BetaContextManagementResponse
import com.anthropic.models.beta.messages.BetaFallbackCreditRedeemed
import com.anthropic.models.beta.messages.BetaFallbackCreditUsage
import com.anthropic.models.beta.messages.BetaIncompleteTextBlock
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaMessageIterationUsage
import com.anthropic.models.beta.messages.BetaOutputTokensDetails
import com.anthropic.models.beta.messages.BetaServerToolUsage
import com.anthropic.models.beta.messages.BetaStopReason
import com.anthropic.models.beta.messages.BetaTextBlock
import com.anthropic.models.beta.messages.BetaUsage
import com.anthropic.models.messages.Model
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaComplianceReviewMessageDetailsTest {

    @Test
    fun create() {
        val betaComplianceReviewMessageDetails =
            BetaComplianceReviewMessageDetails.builder()
                .content(
                    BetaComplianceReviewCreateMessageContent.builder()
                        .request(
                            BetaComplianceReviewCreateMessageContent.Request.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .response(
                            BetaMessage.builder()
                                .id("msg_013Zva2CMHLNnXjNJJKqJ2EF")
                                .container(
                                    BetaContainer.builder()
                                        .id("container_011CpZohnwH4vuy7gazohgSP")
                                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                        .addSkill(
                                            BetaContainerSkill.builder()
                                                .skillId("pdf")
                                                .type(BetaContainerSkill.Type.ANTHROPIC)
                                                .version("latest")
                                                .build()
                                        )
                                        .build()
                                )
                                .addContent(
                                    BetaTextBlock.builder()
                                        .citations(null)
                                        .text("Hi! My name is Claude.")
                                        .build()
                                )
                                .contextManagement(
                                    BetaContextManagementResponse.builder()
                                        .addAppliedEdit(
                                            BetaClearToolUses20250919EditResponse.builder()
                                                .clearedInputTokens(0L)
                                                .clearedToolUses(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .diagnostics(null)
                                .model(Model.CLAUDE_OPUS_5_5)
                                .stopDetails(null)
                                .stopReason(BetaStopReason.END_TURN)
                                .stopSequence(null)
                                .usage(
                                    BetaUsage.builder()
                                        .cacheCreation(
                                            BetaCacheCreation.builder()
                                                .ephemeral1hInputTokens(0L)
                                                .ephemeral5mInputTokens(0L)
                                                .build()
                                        )
                                        .cacheCreationInputTokens(2051L)
                                        .cacheReadInputTokens(2051L)
                                        .fallbackCredit(
                                            BetaFallbackCreditUsage.builder()
                                                .status(
                                                    BetaFallbackCreditRedeemed.builder().build()
                                                )
                                                .build()
                                        )
                                        .inferenceGeo("global")
                                        .inputTokens(2095L)
                                        .addIteration(
                                            BetaMessageIterationUsage.builder()
                                                .cacheCreation(
                                                    BetaCacheCreation.builder()
                                                        .ephemeral1hInputTokens(0L)
                                                        .ephemeral5mInputTokens(0L)
                                                        .build()
                                                )
                                                .cacheCreationInputTokens(0L)
                                                .cacheReadInputTokens(0L)
                                                .inputTokens(0L)
                                                .model(Model.CLAUDE_OPUS_5_6)
                                                .outputTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(503L)
                                        .outputTokensDetails(BetaOutputTokensDetails.of(0L))
                                        .serverToolUse(
                                            BetaServerToolUsage.builder()
                                                .webFetchRequests(2L)
                                                .webSearchRequests(0L)
                                                .build()
                                        )
                                        .serviceTier(BetaUsage.ServiceTier.STANDARD)
                                        .speed(BetaUsage.Speed.STANDARD)
                                        .build()
                                )
                                .addIncompleteContent(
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
                                .inputTransformations(listOf())
                                .build()
                        )
                        .build()
                )
                .contentUnavailableReason(BetaComplianceReviewContentNotCaptured.builder().build())
                .model("model")
                .build()

        assertThat(betaComplianceReviewMessageDetails.content())
            .contains(
                BetaComplianceReviewMessageContent.ofCreateMessage(
                    BetaComplianceReviewCreateMessageContent.builder()
                        .request(
                            BetaComplianceReviewCreateMessageContent.Request.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .response(
                            BetaMessage.builder()
                                .id("msg_013Zva2CMHLNnXjNJJKqJ2EF")
                                .container(
                                    BetaContainer.builder()
                                        .id("container_011CpZohnwH4vuy7gazohgSP")
                                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                        .addSkill(
                                            BetaContainerSkill.builder()
                                                .skillId("pdf")
                                                .type(BetaContainerSkill.Type.ANTHROPIC)
                                                .version("latest")
                                                .build()
                                        )
                                        .build()
                                )
                                .addContent(
                                    BetaTextBlock.builder()
                                        .citations(null)
                                        .text("Hi! My name is Claude.")
                                        .build()
                                )
                                .contextManagement(
                                    BetaContextManagementResponse.builder()
                                        .addAppliedEdit(
                                            BetaClearToolUses20250919EditResponse.builder()
                                                .clearedInputTokens(0L)
                                                .clearedToolUses(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .diagnostics(null)
                                .model(Model.CLAUDE_OPUS_5_5)
                                .stopDetails(null)
                                .stopReason(BetaStopReason.END_TURN)
                                .stopSequence(null)
                                .usage(
                                    BetaUsage.builder()
                                        .cacheCreation(
                                            BetaCacheCreation.builder()
                                                .ephemeral1hInputTokens(0L)
                                                .ephemeral5mInputTokens(0L)
                                                .build()
                                        )
                                        .cacheCreationInputTokens(2051L)
                                        .cacheReadInputTokens(2051L)
                                        .fallbackCredit(
                                            BetaFallbackCreditUsage.builder()
                                                .status(
                                                    BetaFallbackCreditRedeemed.builder().build()
                                                )
                                                .build()
                                        )
                                        .inferenceGeo("global")
                                        .inputTokens(2095L)
                                        .addIteration(
                                            BetaMessageIterationUsage.builder()
                                                .cacheCreation(
                                                    BetaCacheCreation.builder()
                                                        .ephemeral1hInputTokens(0L)
                                                        .ephemeral5mInputTokens(0L)
                                                        .build()
                                                )
                                                .cacheCreationInputTokens(0L)
                                                .cacheReadInputTokens(0L)
                                                .inputTokens(0L)
                                                .model(Model.CLAUDE_OPUS_5_6)
                                                .outputTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(503L)
                                        .outputTokensDetails(BetaOutputTokensDetails.of(0L))
                                        .serverToolUse(
                                            BetaServerToolUsage.builder()
                                                .webFetchRequests(2L)
                                                .webSearchRequests(0L)
                                                .build()
                                        )
                                        .serviceTier(BetaUsage.ServiceTier.STANDARD)
                                        .speed(BetaUsage.Speed.STANDARD)
                                        .build()
                                )
                                .addIncompleteContent(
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
                                .inputTransformations(listOf())
                                .build()
                        )
                        .build()
                )
            )
        assertThat(betaComplianceReviewMessageDetails.contentUnavailableReason())
            .contains(
                BetaComplianceReviewContentUnavailableReason.ofNotCaptured(
                    BetaComplianceReviewContentNotCaptured.builder().build()
                )
            )
        assertThat(betaComplianceReviewMessageDetails.model()).contains("model")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaComplianceReviewMessageDetails =
            BetaComplianceReviewMessageDetails.builder()
                .content(
                    BetaComplianceReviewCreateMessageContent.builder()
                        .request(
                            BetaComplianceReviewCreateMessageContent.Request.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .response(
                            BetaMessage.builder()
                                .id("msg_013Zva2CMHLNnXjNJJKqJ2EF")
                                .container(
                                    BetaContainer.builder()
                                        .id("container_011CpZohnwH4vuy7gazohgSP")
                                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                        .addSkill(
                                            BetaContainerSkill.builder()
                                                .skillId("pdf")
                                                .type(BetaContainerSkill.Type.ANTHROPIC)
                                                .version("latest")
                                                .build()
                                        )
                                        .build()
                                )
                                .addContent(
                                    BetaTextBlock.builder()
                                        .citations(null)
                                        .text("Hi! My name is Claude.")
                                        .build()
                                )
                                .contextManagement(
                                    BetaContextManagementResponse.builder()
                                        .addAppliedEdit(
                                            BetaClearToolUses20250919EditResponse.builder()
                                                .clearedInputTokens(0L)
                                                .clearedToolUses(0L)
                                                .build()
                                        )
                                        .build()
                                )
                                .diagnostics(null)
                                .model(Model.CLAUDE_OPUS_5_5)
                                .stopDetails(null)
                                .stopReason(BetaStopReason.END_TURN)
                                .stopSequence(null)
                                .usage(
                                    BetaUsage.builder()
                                        .cacheCreation(
                                            BetaCacheCreation.builder()
                                                .ephemeral1hInputTokens(0L)
                                                .ephemeral5mInputTokens(0L)
                                                .build()
                                        )
                                        .cacheCreationInputTokens(2051L)
                                        .cacheReadInputTokens(2051L)
                                        .fallbackCredit(
                                            BetaFallbackCreditUsage.builder()
                                                .status(
                                                    BetaFallbackCreditRedeemed.builder().build()
                                                )
                                                .build()
                                        )
                                        .inferenceGeo("global")
                                        .inputTokens(2095L)
                                        .addIteration(
                                            BetaMessageIterationUsage.builder()
                                                .cacheCreation(
                                                    BetaCacheCreation.builder()
                                                        .ephemeral1hInputTokens(0L)
                                                        .ephemeral5mInputTokens(0L)
                                                        .build()
                                                )
                                                .cacheCreationInputTokens(0L)
                                                .cacheReadInputTokens(0L)
                                                .inputTokens(0L)
                                                .model(Model.CLAUDE_OPUS_5_6)
                                                .outputTokens(0L)
                                                .build()
                                        )
                                        .outputTokens(503L)
                                        .outputTokensDetails(BetaOutputTokensDetails.of(0L))
                                        .serverToolUse(
                                            BetaServerToolUsage.builder()
                                                .webFetchRequests(2L)
                                                .webSearchRequests(0L)
                                                .build()
                                        )
                                        .serviceTier(BetaUsage.ServiceTier.STANDARD)
                                        .speed(BetaUsage.Speed.STANDARD)
                                        .build()
                                )
                                .addIncompleteContent(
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
                                .inputTransformations(listOf())
                                .build()
                        )
                        .build()
                )
                .contentUnavailableReason(BetaComplianceReviewContentNotCaptured.builder().build())
                .model("model")
                .build()

        val roundtrippedBetaComplianceReviewMessageDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaComplianceReviewMessageDetails),
                jacksonTypeRef<BetaComplianceReviewMessageDetails>(),
            )

        assertThat(roundtrippedBetaComplianceReviewMessageDetails)
            .isEqualTo(betaComplianceReviewMessageDetails)
    }
}

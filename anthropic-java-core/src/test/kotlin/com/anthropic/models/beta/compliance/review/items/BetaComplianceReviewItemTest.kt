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

internal class BetaComplianceReviewItemTest {

    @Test
    fun create() {
        val betaComplianceReviewItem =
            BetaComplianceReviewItem.builder()
                .id("id")
                .actor(
                    BetaComplianceReviewUserActor.builder()
                        .emailAddress("email_address")
                        .userId("user_id")
                        .build()
                )
                .contentExpiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .details(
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
                                                .expiresAt(
                                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                                )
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
                                                            BetaFallbackCreditRedeemed.builder()
                                                                .build()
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
                                                        .citedText(
                                                            "The grass is green. The sky is blue."
                                                        )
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
                        .contentUnavailableReason(
                            BetaComplianceReviewContentNotCaptured.builder().build()
                        )
                        .model("model")
                        .build()
                )
                .organizationId("organization_id")
                .readReason(BetaComplianceReviewSafeguardsReason.builder().build())
                .userProfileId("user_profile_id")
                .workspaceId("workspace_id")
                .build()

        assertThat(betaComplianceReviewItem.id()).isEqualTo("id")
        assertThat(betaComplianceReviewItem.actor())
            .contains(
                BetaComplianceReviewActor.ofUser(
                    BetaComplianceReviewUserActor.builder()
                        .emailAddress("email_address")
                        .userId("user_id")
                        .build()
                )
            )
        assertThat(betaComplianceReviewItem.contentExpiresAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaComplianceReviewItem.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaComplianceReviewItem.details())
            .isEqualTo(
                BetaComplianceReviewItemDetails.ofMessage(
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
                                                .expiresAt(
                                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                                )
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
                                                            BetaFallbackCreditRedeemed.builder()
                                                                .build()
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
                                                        .citedText(
                                                            "The grass is green. The sky is blue."
                                                        )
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
                        .contentUnavailableReason(
                            BetaComplianceReviewContentNotCaptured.builder().build()
                        )
                        .model("model")
                        .build()
                )
            )
        assertThat(betaComplianceReviewItem.organizationId()).isEqualTo("organization_id")
        assertThat(betaComplianceReviewItem.readReason())
            .isEqualTo(
                BetaComplianceReviewReadReason.ofSafeguardsReview(
                    BetaComplianceReviewSafeguardsReason.builder().build()
                )
            )
        assertThat(betaComplianceReviewItem.userProfileId()).contains("user_profile_id")
        assertThat(betaComplianceReviewItem.workspaceId()).contains("workspace_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaComplianceReviewItem =
            BetaComplianceReviewItem.builder()
                .id("id")
                .actor(
                    BetaComplianceReviewUserActor.builder()
                        .emailAddress("email_address")
                        .userId("user_id")
                        .build()
                )
                .contentExpiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .details(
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
                                                .expiresAt(
                                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                                )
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
                                                            BetaFallbackCreditRedeemed.builder()
                                                                .build()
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
                                                        .citedText(
                                                            "The grass is green. The sky is blue."
                                                        )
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
                        .contentUnavailableReason(
                            BetaComplianceReviewContentNotCaptured.builder().build()
                        )
                        .model("model")
                        .build()
                )
                .organizationId("organization_id")
                .readReason(BetaComplianceReviewSafeguardsReason.builder().build())
                .userProfileId("user_profile_id")
                .workspaceId("workspace_id")
                .build()

        val roundtrippedBetaComplianceReviewItem =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaComplianceReviewItem),
                jacksonTypeRef<BetaComplianceReviewItem>(),
            )

        assertThat(roundtrippedBetaComplianceReviewItem).isEqualTo(betaComplianceReviewItem)
    }
}

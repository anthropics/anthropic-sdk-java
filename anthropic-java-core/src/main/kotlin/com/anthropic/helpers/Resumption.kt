package com.anthropic.helpers

import com.anthropic.core.JsonMissing
import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.messages.BetaContentBlockParam
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaMessageContentParam
import com.anthropic.models.beta.messages.BetaMessageParam
import com.anthropic.models.beta.messages.BetaResumptionDisabled
import com.anthropic.models.beta.messages.BetaResumptionEnabled
import com.anthropic.models.beta.messages.BetaResumptionParam
import com.anthropic.models.beta.messages.BetaStopReason
import com.anthropic.models.beta.messages.MessageCreateParams
import com.fasterxml.jackson.databind.JsonNode
import kotlin.jvm.optionals.getOrNull
import kotlin.jvm.optionals.toList

@JvmSynthetic
internal fun BetaMessage.resumptionToken(): String? =
    stopDetails().getOrNull()?.let { resumptionToken(jsonMapper().valueToTree(it)) }

@JvmSynthetic
internal fun resumptionToken(stopDetails: JsonNode): String? {
    val resumption = stopDetails.path("resumption")
    val isAvailable = resumption.path("type").asText() == "available"
    return if (isAvailable) resumption.path("token").asText() else null
}

@JvmSynthetic
internal fun MessageCreateParams.sendsResumptionToken(): Boolean =
    _resumption().asKnown().getOrNull()?.enabled()?.getOrNull()?.token()?.isPresent == true

@JvmSynthetic
internal fun MessageCreateParams.withoutResumptionToken(): MessageCreateParams =
    _resumption()
        .asKnown()
        .flatMap { it.enabled() }
        .map { toBuilder().resumption(it.toBuilder().token(JsonMissing.of()).build()).build() }
        .orElse(this)

@JvmSynthetic
internal fun MessageCreateParams.canResume(reply: BetaMessage): Boolean =
    resumptionAfter(reply) != null

@JvmSynthetic
internal fun MessageCreateParams.continuing(
    reply: BetaMessage?,
    keepsContainerId: Boolean = true,
): MessageCreateParams {
    val resumption = reply?.let(::resumptionAfter) ?: return this
    return adoptContainer(reply, keepsContainerId).toBuilder().resumption(resumption).build()
}

private fun MessageCreateParams.resumptionAfter(reply: BetaMessage): BetaResumptionParam? {
    val enabled = BetaResumptionParam.ofEnabled(BetaResumptionEnabled.builder().build())
    val isEnabled = _resumption().asKnown().getOrNull() == enabled
    if (_compaction().asKnown().isPresent || !(isEnabled || _resumption().isMissing())) {
        return null
    }

    val token = reply.resumptionToken()
    if (token != null) {
        return BetaResumptionParam.ofEnabled(BetaResumptionEnabled.builder().token(token).build())
    }

    // With resumption enabled, the API continues a paused turn only from a token.
    val isPaused = reply.stopReason().getOrNull() == BetaStopReason.PAUSE_TURN
    return if (isPaused && (isEnabled || reply.stopDetails().isPresent))
        BetaResumptionParam.ofDisabled(BetaResumptionDisabled.builder().build())
    else null
}

@JvmSynthetic
internal fun MessageCreateParams.withResumedTurnJoined(): MessageCreateParams {
    if (!sendsResumptionToken()) {
        return this
    }
    val blocks = messages().unfinishedTurn()
    val earlier = messages().dropLastWhile { it.isAssistant() }
    return toBuilder()
        .messages(earlier)
        .apply { if (blocks.isNotEmpty()) addAssistantMessageOfContentBlockParams(blocks) }
        .build()
}

@JvmSynthetic
internal fun List<BetaMessageParam>.unfinishedTurn(): List<BetaContentBlockParam> =
    takeLastWhile { it.isAssistant() }.flatMap { it.asAssistant().content().toBlocks() }

private fun BetaMessageContentParam.toBlocks(): List<BetaContentBlockParam> =
    contentBlockParams().getOrNull()
        ?: string().filter { it.isNotEmpty() }.map(BetaContentBlockParam::ofText).toList()

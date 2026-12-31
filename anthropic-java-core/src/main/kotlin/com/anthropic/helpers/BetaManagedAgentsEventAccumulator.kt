package com.anthropic.helpers

import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsStreamBedrockSessionEvents
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsStreamBedrockSessionThreadEvents
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeltaEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsStartEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMessageEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsStreamSessionEvents
import com.anthropic.models.beta.sessions.threads.BetaManagedAgentsStreamSessionThreadEvents
import java.util.Collections
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Folds `event_start` / `event_delta` preview events from a session or thread stream into
 * per-event-id `agent.message` snapshots. Deltas are lossy previews; the buffered `agent.message`
 * event is canonical and replaces the preview. `span.model_request_end` discards open previews;
 * reconciled canonical messages survive. The stream can come from the Claude API or from Amazon
 * Bedrock.
 *
 * Not thread-safe, like the other helpers in this package.
 */
class BetaManagedAgentsEventAccumulator private constructor() {

    private val agentMessages: MutableMap<String, BetaManagedAgentsAgentMessageEvent> =
        linkedMapOf()

    // Until the live map escapes, we can append text without rebuilding an immutable
    // snapshot for every fragment. Each event may interleave several text blocks.
    private var bufferedText: MutableMap<String, MutableMap<Int, StringBuilder>>? = mutableMapOf()

    companion object {
        @JvmStatic fun create() = BetaManagedAgentsEventAccumulator()
    }

    /**
     * Accumulates one streamed session event and returns it unchanged. Deltas that cannot be
     * applied (unknown event id, out-of-range index, unknown fragment type, arriving after the
     * canonical event) are ignored, as is an `event_start` for an id that is already present.
     */
    fun accumulate(
        event: BetaManagedAgentsStreamSessionEvents
    ): BetaManagedAgentsStreamSessionEvents {
        event.eventStart().getOrNull()?.let(::openPreview)
        event.eventDelta().getOrNull()?.let(::applyDelta)
        event.agentMessage().getOrNull()?.let(::reconcile)
        if (event.isSpanModelRequestEnd()) {
            discardOpenPreviews()
        }
        return event
    }

    /**
     * Accumulates one event streamed from a session thread and returns it unchanged. The rules are
     * those of the overload for [BetaManagedAgentsStreamSessionEvents].
     */
    fun accumulate(
        event: BetaManagedAgentsStreamSessionThreadEvents
    ): BetaManagedAgentsStreamSessionThreadEvents {
        event.eventStart().getOrNull()?.let(::openPreview)
        event.eventDelta().getOrNull()?.let(::applyDelta)
        event.agentMessage().getOrNull()?.let(::reconcile)
        if (event.isSpanModelRequestEnd()) {
            discardOpenPreviews()
        }
        return event
    }

    /**
     * Accumulates one event streamed from a session on Amazon Bedrock and returns it unchanged. The
     * rules are those of the overload for [BetaManagedAgentsStreamSessionEvents].
     */
    fun accumulate(
        event: BetaManagedAgentsStreamBedrockSessionEvents
    ): BetaManagedAgentsStreamBedrockSessionEvents {
        event.eventStart().getOrNull()?.let(::openPreview)
        event.eventDelta().getOrNull()?.let(::applyDelta)
        event.agentMessage().getOrNull()?.let(::reconcile)
        if (event.isSpanModelRequestEnd()) {
            discardOpenPreviews()
        }
        return event
    }

    /**
     * Accumulates one event streamed from a session thread on Amazon Bedrock and returns it
     * unchanged. The rules are those of the overload for [BetaManagedAgentsStreamSessionEvents].
     */
    fun accumulate(
        event: BetaManagedAgentsStreamBedrockSessionThreadEvents
    ): BetaManagedAgentsStreamBedrockSessionThreadEvents {
        event.eventStart().getOrNull()?.let(::openPreview)
        event.eventDelta().getOrNull()?.let(::applyDelta)
        event.agentMessage().getOrNull()?.let(::reconcile)
        if (event.isSpanModelRequestEnd()) {
            discardOpenPreviews()
        }
        return event
    }

    /**
     * An unmodifiable live view of the current snapshots, keyed by event id in insertion order.
     * Preview snapshots have no `processed_at` until reconciled — check
     * [BetaManagedAgentsAgentMessageEvent._processedAt] before calling the typed accessor.
     */
    fun agentMessages(): Map<String, BetaManagedAgentsAgentMessageEvent> {
        bufferedText?.forEach { (id, blocks) ->
            val message = agentMessages.getValue(id)
            val content = message.content().toMutableList()
            blocks.forEach { (index, text) ->
                content[index] = withText(content[index], text.toString())
            }
            agentMessages[id] = message.toBuilder().content(content).build()
        }
        // A caller may keep this view and inspect it without calling us again.
        bufferedText = null
        return Collections.unmodifiableMap(agentMessages)
    }

    /** The joined text of the snapshot with the given event id, or empty if unknown. */
    fun agentMessageText(eventId: String): Optional<String> =
        Optional.ofNullable(agentMessages[eventId]).map { message ->
            val blocks = bufferedText?.get(eventId)
            val text =
                message.content().mapIndexedNotNull { index, block ->
                    blocks?.get(index) ?: block.text().getOrNull()?.text()
                }
            if (text.size == 1) text.single().toString() else text.joinToString("")
        }

    private fun openPreview(start: BetaManagedAgentsStartEvent) {
        // `agent.thinking` previews are start-only today; only `agent.message` accumulates.
        val preview = start.event().agentMessage().getOrNull() ?: return
        // Seed only when absent: a duplicate `event_start` must not clobber accumulated
        // preview content or a reconciled canonical message.
        if (agentMessages.containsKey(preview.id())) {
            return
        }
        agentMessages[preview.id()] =
            BetaManagedAgentsAgentMessageEvent.builder()
                .id(preview.id())
                .content(listOf())
                .processedAt(JsonMissing.of())
                .build()
    }

    private fun applyDelta(delta: BetaManagedAgentsDeltaEvent) {
        val message = agentMessages[delta.eventId()] ?: return
        // A present `processed_at` marks the canonical event: straggler deltas
        // must not append onto canonical content.
        if (!message._processedAt().isMissing()) {
            return
        }
        val fragment = delta.delta()
        if (fragment._type() != JsonValue.from("content_delta")) {
            return
        }
        val fragmentText = fragment.content()._text().asString().getOrNull() ?: return
        val content = message.content().toMutableList()
        val index = fragment.index().getOrNull() ?: 0L
        when {
            index < 0L || index > content.size -> return
            index == content.size.toLong() ->
                content.add(BetaManagedAgentsAgentMessageEvent.Content.ofText(fragment.content()))
            else -> {
                val i = index.toInt()
                // Only text entries grow by delta; a `redacted` one cannot be merged.
                val existing = content[i].text().getOrNull() ?: return
                val existingText = existing._text().asString().getOrNull() ?: return
                val pending = bufferedText
                if (pending != null) {
                    buffer(pending, delta.eventId(), i, existingText, fragmentText)
                    return
                }
                content[i] =
                    BetaManagedAgentsAgentMessageEvent.Content.ofText(
                        existing.toBuilder().text(existingText + fragmentText).build()
                    )
            }
        }
        agentMessages[delta.eventId()] = message.toBuilder().content(content).build()
    }

    private fun buffer(
        pending: MutableMap<String, MutableMap<Int, StringBuilder>>,
        id: String,
        index: Int,
        initial: String,
        fragment: String,
    ) {
        val blocks = pending.getOrPut(id) { mutableMapOf() }
        blocks.getOrPut(index) { StringBuilder(initial) }.append(fragment)
    }

    private fun withText(
        block: BetaManagedAgentsAgentMessageEvent.Content,
        text: String,
    ): BetaManagedAgentsAgentMessageEvent.Content =
        BetaManagedAgentsAgentMessageEvent.Content.ofText(
            block.asText().toBuilder().text(text).build()
        )

    private fun reconcile(message: BetaManagedAgentsAgentMessageEvent) {
        bufferedText?.remove(message.id())
        agentMessages[message.id()] = message
    }

    private fun discardOpenPreviews() {
        // No buffered events are coming for open previews; canonical messages
        // (present `processed_at`) were delivered and survive.
        bufferedText?.clear()
        agentMessages.values.removeIf { it._processedAt().isMissing() }
    }
}

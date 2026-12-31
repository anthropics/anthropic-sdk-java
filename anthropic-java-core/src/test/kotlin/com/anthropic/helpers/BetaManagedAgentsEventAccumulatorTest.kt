package com.anthropic.helpers

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsStreamBedrockSessionEvents
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsStreamBedrockSessionThreadEvents
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeltaContent
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeltaEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsStreamSessionEvents
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsTextBlock
import com.anthropic.models.beta.sessions.threads.BetaManagedAgentsStreamSessionThreadEvents
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsEventAccumulatorTest {

    enum class Stream(
        internal val accumulate: (BetaManagedAgentsEventAccumulator, String) -> Unit
    ) {
        SESSION(decoding<BetaManagedAgentsStreamSessionEvents> { accumulate(it) }),
        SESSION_THREAD(decoding<BetaManagedAgentsStreamSessionThreadEvents> { accumulate(it) }),
        BEDROCK_SESSION(decoding<BetaManagedAgentsStreamBedrockSessionEvents> { accumulate(it) }),
        BEDROCK_SESSION_THREAD(
            decoding<BetaManagedAgentsStreamBedrockSessionThreadEvents> { accumulate(it) }
        ),
    }

    private val jsonMapper = jsonMapper()

    private fun sseEvent(json: String): BetaManagedAgentsStreamSessionEvents =
        jsonMapper.readValue(json, jacksonTypeRef<BetaManagedAgentsStreamSessionEvents>())

    private fun eventStart(eventId: String): BetaManagedAgentsStreamSessionEvents =
        sseEvent("""{"type":"event_start","event":{"type":"agent.message","id":"$eventId"}}""")

    private fun eventDelta(
        eventId: String,
        text: String,
        index: Int,
    ): BetaManagedAgentsStreamSessionEvents =
        sseEvent(
            """
            {"type":"event_delta","event_id":"$eventId","delta":{"type":"content_delta","index":$index,"content":{"type":"text","text":"$text"}}}
            """
                .trimIndent()
        )

    private fun feed(
        accumulator: BetaManagedAgentsEventAccumulator,
        vararg events: BetaManagedAgentsStreamSessionEvents,
    ) = events.forEach(accumulator::accumulate)

    private fun feed(
        accumulator: BetaManagedAgentsEventAccumulator,
        stream: Stream,
        vararg events: String,
    ) = events.forEach { stream.accumulate(accumulator, it) }

    @Test
    fun startOpensEmptyPreview() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(accumulator, eventStart("evt_1"))

        val message = accumulator.agentMessages().getValue("evt_1")
        assertThat(message.id()).isEqualTo("evt_1")
        assertThat(message._type()).isEqualTo(JsonValue.from("agent.message"))
        assertThat(message.content()).isEmpty()
    }

    @Test
    fun previewProcessedAtThrowsUntilReconciled() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(accumulator, eventStart("evt_1"))

        // Previews carry no timestamp: `processedAt()` throws until the canonical event arrives.
        val preview = accumulator.agentMessages().getValue("evt_1")
        assertThat(preview._processedAt().isMissing()).isTrue()
        assertThatThrownBy { preview.processedAt() }
            .isInstanceOf(AnthropicInvalidDataException::class.java)

        feed(
            accumulator,
            sseEvent(
                """{"type":"agent.message","id":"evt_1","processed_at":"2024-01-01T00:00:00Z","content":[{"type":"text","text":"complete"}]}"""
            ),
        )

        assertThat(accumulator.agentMessages().getValue("evt_1").processedAt()).isNotNull()
    }

    @Test
    fun accumulateReturnsItsArgument() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        val event = eventStart("evt_1")
        assertThat(accumulator.accumulate(event)).isSameAs(event)
    }

    @Test
    fun startIgnoresNonAgentMessage() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            sseEvent("""{"type":"event_start","event":{"type":"agent.thinking","id":"evt_1"}}"""),
        )

        assertThat(accumulator.agentMessages()).doesNotContainKey("evt_1")
    }

    @Test
    fun deltaForIgnoredPreviewIsNoOp() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            sseEvent("""{"type":"event_start","event":{"type":"agent.thinking","id":"evt_1"}}"""),
            eventDelta("evt_1", "x", 0),
        )

        assertThat(accumulator.agentMessages()).doesNotContainKey("evt_1")
    }

    @Test
    fun deltaAppendsAndInserts() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            eventDelta("evt_1", "Hel", 0),
            eventDelta("evt_1", "lo", 0),
            eventDelta("evt_1", "World", 1),
        )

        val content = accumulator.agentMessages().getValue("evt_1").content()
        assertThat(content).hasSize(2)
        assertThat(content[0].text().getOrNull()?.text()).isEqualTo("Hello")
        assertThat(content[1].text().getOrNull()?.text()).isEqualTo("World")
        assertThat(accumulator.agentMessageText("evt_1")).contains("HelloWorld")
    }

    @Test
    fun deltaDefaultsIndexZero() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            sseEvent(
                """{"type":"event_delta","event_id":"evt_1","delta":{"type":"content_delta","content":{"type":"text","text":"a"}}}"""
            ),
            sseEvent(
                """{"type":"event_delta","event_id":"evt_1","delta":{"type":"content_delta","content":{"type":"text","text":"b"}}}"""
            ),
        )

        assertThat(accumulator.agentMessageText("evt_1")).contains("ab")
    }

    @Test
    fun deltaBeforeStartIsNoOp() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(accumulator, eventDelta("evt_1", "x", 0))

        assertThat(accumulator.agentMessages()).doesNotContainKey("evt_1")
    }

    @Test
    fun outOfRangeIndexIsNoOp() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            eventDelta("evt_1", "x", 2),
            eventDelta("evt_1", "y", -1),
            // An index that would truncate to 0 if narrowed to Int.
            sseEvent(
                """{"type":"event_delta","event_id":"evt_1","delta":{"type":"content_delta","index":4294967296,"content":{"type":"text","text":"z"}}}"""
            ),
        )

        assertThat(accumulator.agentMessages().getValue("evt_1").content()).isEmpty()
    }

    @Test
    fun fragmentWithoutTextIsNoOp() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        // A non-text payload deserializes to a text block with `text` unset.
        feed(
            accumulator,
            eventStart("evt_1"),
            sseEvent(
                """{"type":"event_delta","event_id":"evt_1","delta":{"type":"content_delta","index":0,"content":{"type":"redacted"}}}"""
            ),
        )

        assertThat(accumulator.agentMessages().getValue("evt_1").content()).isEmpty()
        assertThat(accumulator.agentMessageText("evt_1")).contains("")

        // Three at one index, so a merge reads back a builder-set value, not a deserialized one.
        feed(
            accumulator,
            eventDelta("evt_1", "af", 0),
            eventDelta("evt_1", "te", 0),
            eventDelta("evt_1", "r", 0),
        )

        assertThat(accumulator.agentMessageText("evt_1")).contains("after")
    }

    @Test
    fun unknownFragmentTypeIsNoOp() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            sseEvent(
                """{"type":"event_delta","event_id":"evt_1","delta":{"type":"other_delta","index":0,"content":{"type":"text","text":"a"}}}"""
            ),
        )

        assertThat(accumulator.agentMessages().getValue("evt_1").content()).isEmpty()
    }

    @Test
    fun builderMadeFragmentApplies() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        // The builder fills in the generated `type`, which must stay the one accumulate() matches.
        feed(
            accumulator,
            eventStart("evt_1"),
            BetaManagedAgentsStreamSessionEvents.ofEventDelta(
                BetaManagedAgentsDeltaEvent.builder()
                    .eventId("evt_1")
                    .delta(
                        BetaManagedAgentsDeltaContent.builder()
                            .content(BetaManagedAgentsTextBlock.of("a"))
                            .build()
                    )
                    .build()
            ),
        )

        assertThat(accumulator.agentMessageText("evt_1")).contains("a")
    }

    @Test
    fun emptyTextFragmentStillApplies() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        // An empty string is present, unlike an absent `text`, so it opens an entry as usual.
        feed(
            accumulator,
            eventStart("evt_1"),
            eventDelta("evt_1", "", 0),
            eventDelta("evt_1", "x", 0),
        )

        assertThat(accumulator.agentMessages().getValue("evt_1").content()).hasSize(1)
        assertThat(accumulator.agentMessageText("evt_1")).contains("x")
    }

    @Test
    fun bufferedEventReplacesPreview() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            eventDelta("evt_1", "partial", 0),
            sseEvent(
                """{"type":"agent.message","id":"evt_1","processed_at":"2024-01-01T00:00:00Z","content":[{"type":"text","text":"complete"}]}"""
            ),
        )

        assertThat(accumulator.agentMessageText("evt_1")).contains("complete")
    }

    @Test
    fun previewTextAndRetainedMapStayCurrentAcrossInterleavedBlocks() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()
        feed(
            accumulator,
            eventStart("a"),
            eventStart("b"),
            eventDelta("a", "x", 0),
            eventDelta("b", "x", 0),
            eventDelta("a", "z", 1),
            eventDelta("a", "y", 0),
            eventDelta("b", "b", 0),
            eventDelta("a", "!", 1),
        )

        assertThat(accumulator.agentMessageText("a")).contains("xyz!")
        val view = accumulator.agentMessages()
        val first = view.getValue("a")
        assertThat(first.content().map { it.asText().text() }).containsExactly("xy", "z!")
        assertThat(view.getValue("b").content().single().asText().text()).isEqualTo("xb")

        accumulator.accumulate(eventDelta("a", "2", 0))
        assertThat(view.getValue("a").content().first().asText().text()).isEqualTo("xy2")
        assertThat(first.content().first().asText().text()).isEqualTo("xy")
    }

    @Test
    fun modelRequestEndClearsPreviews() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            eventDelta("evt_1", "x", 0),
            eventDelta("evt_1", "y", 0),
            sseEvent(
                """{"type":"span.model_request_end","id":"sevt_2","model_request_start_id":"sevt_1","is_error":true,"processed_at":"2024-01-01T00:00:00Z"}"""
            ),
        )

        assertThat(accumulator.agentMessages()).isEmpty()
    }

    @Test
    fun stragglerDeltaAfterCanonicalEventIsDropped() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            eventDelta("evt_1", "partial", 0),
            eventDelta("evt_1", " text", 0),
            sseEvent(
                """{"type":"agent.message","id":"evt_1","processed_at":"2024-01-01T00:00:00Z","content":[{"type":"text","text":"complete"}]}"""
            ),
            eventDelta("evt_1", "straggler", 0),
        )

        assertThat(accumulator.agentMessageText("evt_1")).contains("complete")
        val snapshot = accumulator.agentMessages().getValue("evt_1")
        assertThat(snapshot.content().single().asText().text()).isEqualTo("complete")
    }

    @Test
    fun duplicateStartDoesNotClobberPreview() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            eventDelta("evt_1", "partial", 0),
            eventStart("evt_1"),
        )

        assertThat(accumulator.agentMessageText("evt_1")).contains("partial")
    }

    @Test
    fun duplicateStartDoesNotClobberCanonicalMessage() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            sseEvent(
                """{"type":"agent.message","id":"evt_1","processed_at":"2024-01-01T00:00:00Z","content":[{"type":"text","text":"complete"}]}"""
            ),
            eventStart("evt_1"),
        )

        assertThat(accumulator.agentMessageText("evt_1")).contains("complete")
        assertThat(accumulator.agentMessages().getValue("evt_1")._processedAt().isMissing())
            .isFalse()
    }

    @Test
    fun modelRequestEndKeepsCanonicalMessages() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_1"),
            eventDelta("evt_1", "partial", 0),
            sseEvent(
                """{"type":"agent.message","id":"evt_1","processed_at":"2024-01-01T00:00:00Z","content":[{"type":"text","text":"complete"}]}"""
            ),
            eventStart("evt_2"),
            eventDelta("evt_2", "open", 0),
            sseEvent(
                """{"type":"span.model_request_end","id":"sevt_2","model_request_start_id":"sevt_1","is_error":true,"processed_at":"2024-01-01T00:00:00Z"}"""
            ),
        )

        assertThat(accumulator.agentMessageText("evt_1")).contains("complete")
        assertThat(accumulator.agentMessages()).doesNotContainKey("evt_2")
    }

    @Test
    fun otherEventsAreNoOps() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            sseEvent(
                """{"type":"session.status_running","id":"sevt_1","processed_at":"2024-01-01T00:00:00Z"}"""
            ),
        )

        assertThat(accumulator.agentMessages()).isEmpty()
    }

    @ParameterizedTest
    @EnumSource
    fun everyStreamFoldsPreviewsAndIgnoresOtherEvents(stream: Stream) {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            stream,
            """{"type":"event_start","event":{"type":"agent.message","id":"evt_1"}}""",
            """{"type":"event_delta","event_id":"evt_1","delta":{"type":"content_delta","index":0,"content":{"type":"text","text":"Hel"}}}""",
            """{"type":"agent.tool_result","id":"evt_2","tool_use_id":"evt_0","content":[{"type":"text","text":"ok"}],"is_error":false,"processed_at":"2024-01-01T00:00:00Z"}""",
            """{"type":"future.event","id":"evt_3"}""",
            """{"type":"event_delta","event_id":"evt_1","delta":{"type":"content_delta","index":0,"content":{"type":"text","text":"lo"}}}""",
        )

        assertThat(accumulator.agentMessages().keys).containsExactly("evt_1")
        assertThat(accumulator.agentMessageText("evt_1")).contains("Hello")
    }

    @ParameterizedTest
    @EnumSource
    fun everyStreamReconcilesAndDiscardsPreviews(stream: Stream) {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            stream,
            """{"type":"event_start","event":{"type":"agent.message","id":"evt_1"}}""",
            """{"type":"event_delta","event_id":"evt_1","delta":{"type":"content_delta","index":0,"content":{"type":"text","text":"partial"}}}""",
            """{"type":"agent.message","id":"evt_1","processed_at":"2024-01-01T00:00:00Z","content":[{"type":"text","text":"complete"}]}""",
            """{"type":"event_start","event":{"type":"agent.message","id":"evt_2"}}""",
            """{"type":"span.model_request_end","id":"sevt_2","model_request_start_id":"sevt_1","is_error":true,"processed_at":"2024-01-01T00:00:00Z"}""",
        )

        assertThat(accumulator.agentMessages().keys).containsExactly("evt_1")
        assertThat(accumulator.agentMessageText("evt_1")).contains("complete")
    }

    @Test
    fun multiplePreviews() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        feed(
            accumulator,
            eventStart("evt_a"),
            eventDelta("evt_a", "alpha", 0),
            eventStart("evt_b"),
            eventDelta("evt_b", "beta", 0),
            sseEvent("""{"type":"event_start","event":{"type":"agent.thinking","id":"evt_c"}}"""),
        )

        assertThat(accumulator.agentMessages()).hasSize(2)
        assertThat(accumulator.agentMessageText("evt_a")).contains("alpha")
        assertThat(accumulator.agentMessageText("evt_b")).contains("beta")
    }

    @Test
    fun agentMessagesIterateInInsertionOrder() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()
        for (id in listOf("evt_c", "evt_a", "evt_b")) {
            accumulator.accumulate(eventStart(id))
        }
        // Replacing with the canonical event must not change the id's position.
        accumulator.accumulate(
            sseEvent(
                """{"type":"agent.message","id":"evt_a","processed_at":"2024-01-01T00:00:00Z","content":[{"type":"text","text":"alpha"}]}"""
            )
        )

        assertThat(accumulator.agentMessages().keys).containsExactly("evt_c", "evt_a", "evt_b")
    }

    @Test
    fun emptyAccumulator() {
        val accumulator = BetaManagedAgentsEventAccumulator.create()

        assertThat(accumulator.agentMessageText("evt_1")).isEmpty()
        assertThat(accumulator.agentMessages()).isEmpty()
    }
}

private inline fun <reified T : Any> decoding(
    crossinline call: BetaManagedAgentsEventAccumulator.(T) -> T
): (BetaManagedAgentsEventAccumulator, String) -> Unit = { accumulator, json ->
    val event = jsonMapper().readValue(json, jacksonTypeRef<T>())
    assertThat(accumulator.call(event)).isSameAs(event)
}

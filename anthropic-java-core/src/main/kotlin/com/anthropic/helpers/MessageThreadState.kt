package com.anthropic.helpers

import com.anthropic.core.JsonArray
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonObject
import com.anthropic.core.JsonValue
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.StreamResponse
import com.anthropic.errors.AnthropicException
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.messages.BetaContainerParams
import com.anthropic.models.beta.messages.BetaContentBlock
import com.anthropic.models.beta.messages.BetaContentBlockParam
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaMessageContentParam
import com.anthropic.models.beta.messages.BetaMessageParam
import com.anthropic.models.beta.messages.BetaRawMessageStreamEvent
import com.anthropic.models.beta.messages.BetaResumptionParam
import com.anthropic.models.beta.messages.BetaStopReason
import com.anthropic.models.beta.messages.BetaThreadContinueParams
import com.anthropic.models.beta.messages.BetaThreadCreateParams
import com.anthropic.models.beta.messages.BetaToolUnion
import com.anthropic.models.beta.messages.MessageCreateParams
import com.anthropic.models.beta.messages.ThreadCreateParams
import com.anthropic.models.beta.messages.ThreadCreateParams.UnsupportedRequestBehavior
import com.anthropic.models.beta.messages.ThreadSendParams
import java.util.function.Consumer
import java.util.function.Function
import java.util.stream.Stream
import kotlin.jvm.optionals.getOrNull
import kotlin.streams.asStream

/** What the next request of a thread says about the thread. */
internal sealed interface Link {

    /**
     * The request starts a new thread with the whole history. It comes [afterNotFound] when it
     * sends again a request whose thread the API did not find.
     */
    class Create(val afterNotFound: Boolean = false) : Link

    /**
     * The request continues the thread from the reply [previousMessageId]. The API holds the first
     * [held] messages of the history and the [system] and [tools] of the thread, so the request
     * leaves them out.
     */
    class Continue(
        val previousMessageId: String,
        val held: Int,
        private val system: JsonField<MessageCreateParams.System>,
        private val tools: JsonField<List<BetaToolUnion>>,
        /** The fields of the [Create] before it, if that one came [Create.afterNotFound]. */
        val fieldsAfterNotFound: MessageCreateParams?,
    ) : Link {

        /** The API cannot see a change of what the request leaves out, so it is refused here. */
        fun checkUnchanged(fields: MessageCreateParams) {
            val changed =
                listOfNotNull(
                    "`system`".takeIf { fields._system() != system },
                    "`tools`".takeIf { fields._tools() != tools },
                )
            check(changed.isEmpty()) {
                "Cannot change ${changed.joinToString(" and ")} on a message thread: the API " +
                    "keeps the `system` and `tools` that the thread was created with. To change " +
                    "them, start a new thread from `params()` or `fork()`." +
                    if ("`tools`" in changed)
                        " To add or remove tools on this thread, send `tool_addition` or " +
                            "`tool_removal` blocks in a `system` message."
                    else ""
            }
        }
    }

    /** The request names no thread and sends the whole history. */
    object Unthreaded : Link
}

/** One message of a thread's history. */
internal sealed class Entry(val param: BetaMessageParam) {

    class Given(param: BetaMessageParam) : Entry(param)

    class Reply(
        val message: BetaMessage,
        val inherited: MessageCreateParams,
        val sent: MessageCreateParams,
        val fields: MessageCreateParams = sent,
    ) : Entry(message.toParamKeepingUnknownBlocks())

    /** The part of a reply that arrived before its stream ended. */
    class PartialReply(val message: BetaMessage, val usedResumption: Boolean) :
        Entry(message.toParamKeepingUnknownBlocks())
}

/**
 * A turn in progress: the fields of its requests, the messages appended since it began, and the
 * first [kept] messages of the history, which are all that stay if it ends before a reply starts.
 */
internal class Turn(val state: MessageThreadState, var fields: MessageCreateParams, val kept: Int) {
    var inherited = state.params()
    var resumptionToRestore: JsonField<BetaResumptionParam>? = state.params()._resumption()
    var usesResumption = fields._resumption().asKnown().getOrNull()?.isEnabled() == true
    val appended = mutableListOf<BetaMessageParam>()
    val updates = mutableListOf<Consumer<ThreadSendParams.Builder>>()
    var replyStarted = false
    var stopRecorded = false
    /** The events of a resumed stream show only the ID of its first response. */
    var lastResponseId: String? = null
}

/**
 * A message thread as the client sees it: the history, the fields of the requests, and how the next
 * request links to the thread. It sends nothing: it plans each request and records each reply.
 */
internal class MessageThreadState(
    params: MessageCreateParams,
    private val unsupportedRequestBehavior: UnsupportedRequestBehavior,
) {

    private var fields = fieldsOf(params)
    private val history = mutableListOf<Entry>()
    private var link: Link = Link.Create()
    private var turn: Turn? = null
    private var cutShortResumption: JsonField<BetaResumptionParam>? = null

    init {
        stage(messagesOf(params))
    }

    @Synchronized
    fun messages(): List<BetaMessageParam> = history.map { it.param } + turn?.appended.orEmpty()

    @Synchronized
    fun messagesForNewRun(): List<BetaMessageParam> {
        val partial = history.lastOrNull() as? Entry.PartialReply
        return if (partial?.usedResumption == true) messages().dropLast(1) else messages()
    }

    @Synchronized fun previousMessageId(): String? = (link as? Link.Continue)?.previousMessageId

    @Synchronized
    fun lastMessage(): BetaMessage? =
        history.asReversed().firstNotNullOfOrNull {
            when (it) {
                is Entry.Given -> null
                is Entry.Reply -> it.message
                is Entry.PartialReply -> it.message
            }
        }

    @Synchronized
    fun replyToContinue(): BetaMessage? =
        (history.lastOrNull { it !is Entry.PartialReply } as? Entry.Reply)?.message

    /** The thread's fields, with the whole history as the messages. */
    @Synchronized
    fun params(): MessageCreateParams = fields.toBuilder().messages(messages()).build()

    /** What creates a thread with the same fields, history and unsupported request behavior. */
    @Synchronized
    fun threadParams(): ThreadCreateParams =
        ThreadCreateParams.builder()
            .wrap(withoutStaleToken(params()).toBuilder())
            .unsupportedRequestBehavior(unsupportedRequestBehavior)
            .build()

    /** Adds [messages] to the history, after the reply of the turn in progress if there is one. */
    @Synchronized
    fun append(messages: List<BetaMessageParam>) {
        turn?.appended?.addAll(messages) ?: stage(messages)
    }

    /**
     * Adds [results], the results of the tool calls of the last reply, right after that reply,
     * ahead of the messages appended since.
     */
    @Synchronized
    fun answerLastReply(results: BetaMessageParam) {
        history.add(history.indexOfLast { it is Entry.Reply } + 1, Entry.Given(results))
    }

    /** Takes the thread's fields from what [edit] makes of [params], and keeps the history. */
    @Synchronized
    fun update(edit: Consumer<ThreadSendParams.Builder>) {
        val resumption = fields._resumption()
        fields = fieldsOf(edited(edit))
        if (fields._resumption() !== resumption) {
            turn?.resumptionToRestore = null
        }
        turn?.updates?.add(edit)
        val last = history.take(turn?.kept ?: history.size).indexOfLast { it is Entry.Reply }
        (history.lastIndex downTo 0)
            .takeWhile { it > last || history[it] is Entry.Reply }
            .forEach { updateStop(it, edit) }
    }

    private fun updateStop(index: Int, edit: Consumer<ThreadSendParams.Builder>) {
        stopAt(index)?.let {
            val edited = editedStop(edit, it.fields, fields).keepingContainerOf(it.fields)
            history[index] = Entry.Reply(it.message, it.inherited, it.sent, fieldsOf(edited))
        }
    }

    /** A thread with the same fields and history, whose first request continues no thread. */
    @Synchronized
    fun fork(): MessageThreadState {
        val fork = MessageThreadState(fields, unsupportedRequestBehavior)
        fork.history.addAll(history)
        fork.cutShortResumption = cutShortResumption
        fork.stage(turn?.appended.orEmpty())
        if (link == Link.Unthreaded) {
            fork.link = Link.Unthreaded
        }
        return fork
    }

    /** Has the next request send the whole history instead of continuing the thread. */
    private fun startNewThread() {
        if (link != Link.Unthreaded) {
            link = Link.Create()
        }
    }

    /**
     * Puts the last reply of [fork], the reply to a compaction request, in place of the first
     * [compacted] messages of the history, and keeps the messages appended since. The next request
     * starts a new thread, or names none if [fork] had to give up threading.
     */
    @Synchronized
    fun compactTo(fork: MessageThreadState, compacted: Int) {
        val appended = history.drop(compacted).map { it.param }
        history.clear()
        history.add(fork.history.last())
        stage(appended)
        link = if (fork.link == Link.Unthreaded) Link.Unthreaded else Link.Create()
    }

    /**
     * Makes [messages] the history, and returns how many of them it started with already. A history
     * that does not start with the messages that the API holds starts a new thread.
     */
    @Synchronized
    fun replaceMessages(messages: List<BetaMessageParam>): Int {
        check(turn == null) {
            "Another turn is in progress on this message thread. Wait for it to end, or close " +
                "its stream."
        }

        val shared =
            history.zip(messages).takeWhile { (entry, message) -> entry.param == message }.size
        if (shared < ((link as? Link.Continue)?.held ?: 0)) {
            link = Link.Create()
        }
        history.subList(shared, history.size).clear()
        stage(messages.drop(shared))
        return shared
    }

    /**
     * Begins a turn that sends what [edit] makes of [params]: its fields, for this turn only, and
     * its messages, which become the history as in [replaceMessages].
     */
    @Synchronized
    fun begin(edit: Consumer<ThreadSendParams.Builder>): Turn {
        val given = fields
        val edited = edited(edit)
        val shared = replaceMessages(messagesOf(edited))
        // With nothing new to send, the turn whose stream ended early is sent again.
        dropPartialReply()
        val current = stoppedRequest(fields, before = fields, inherited = fields) ?: fields
        val fields = fieldsOf(if (current == given) edited else editedStop(edit, current, edited))
        return Turn(this, fields, minOf(shared, history.size)).also { turn = it }
    }

    @Synchronized
    fun dropPartialReply() {
        if (history.lastOrNull() is Entry.PartialReply) {
            history.removeAt(history.lastIndex)
        }
    }

    @Synchronized
    fun stoppedRequest(
        params: MessageCreateParams,
        before: MessageCreateParams,
        inherited: MessageCreateParams,
    ): MessageCreateParams? {
        val stop = stopAt(history.lastIndex) ?: return null
        val stopped = stop.fields
        fun <T> carried(
            earlier: List<MessageCreateParams> = listOf(before, fields),
            field: Function<MessageCreateParams, T>,
        ): T {
            val own = field.apply(params)
            return if (earlier.all { field.apply(it) == own }) field.apply(stopped) else own
        }
        fun <T> perCall(field: Function<MessageCreateParams, T>): T {
            val own = field.apply(params)
            val sent = field.apply(stop.sent)
            val wasInherited = sent == field.apply(stop.inherited)
            val isReplaced = listOf(before, inherited).any { field.apply(it) != own }
            val isUpdated = field.apply(stopped) != sent
            return if (wasInherited || isReplaced) own
            else if (isUpdated) field.apply(fields) else sent
        }
        val betas =
            betasOf(params).union(betasOf(stopped)).filter { b -> carried { b in betasOf(it) } }
        val builder = params.toBuilder()
        val both = listOf(params, stopped)
        for (name in both.flatMap { it._additionalHeaders().names() - STAINLESS_HELPER_HEADER }) {
            builder.replaceAdditionalHeaders(name, perCall { it._additionalHeaders().values(name) })
        }
        for (key in both.flatMap { it._additionalQueryParams().keys() }) {
            val values = perCall { it._additionalQueryParams().values(key) }
            builder.replaceAdditionalQueryParams(key, values)
        }
        for (key in both.flatMap { it._additionalBodyProperties().keys }) {
            val value = perCall { it._additionalBodyProperties()[key] }
            if (value == null) builder.removeAdditionalBodyProperty(key)
            else builder.putAdditionalBodyProperty(key, value)
        }
        val headerBetas =
            both.flatMap(::headerBetasOf).filter { b -> perCall { b in headerBetasOf(it) } }
        return builder
            .replaceAdditionalHeaders(BETA_HEADER, headerBetas.distinct())
            .betas(betas.ifEmpty { null })
            .container(carried(listOf(before)) { it._container() })
            .billingPolicy(perCall { it._billingPolicy() })
            .cacheControl(carried { it._cacheControl() })
            .compaction(carried { it._compaction() })
            .contextManagement(carried { it._contextManagement() })
            .diagnostics(carried { it._diagnostics() })
            .fallbacks(carried { it._fallbacks() })
            .inferenceGeo(carried { it._inferenceGeo() })
            .maxTokens(carried { it._maxTokens() })
            .mcpServers(perCall { it._mcpServers() })
            .metadata(carried { it._metadata() })
            .model(carried { it._model() })
            .outputConfig(carried { it._outputConfig() })
            .outputFormat(carried { it._outputFormat() })
            .resumption(carried { it._resumption() })
            .serverTimeoutMinutes(carried { it._serverTimeoutMinutes() })
            .serviceTier(carried { it._serviceTier() })
            .speed(carried { it._speed() })
            .stopSequences(carried { it._stopSequences() })
            .system(carried { it._system() })
            .thinking(carried { it._thinking() })
            .toolChoice(carried { it._toolChoice() })
            .tools(carried { it._tools() })
            .userProfileId(perCall { it.userProfileId() })
            .workspaceId(perCall { it.workspaceId() })
            .build()
            .keepingContainerOf(stopped)
    }

    private fun MessageCreateParams.keepingContainerOf(
        stopped: MessageCreateParams
    ): MessageCreateParams {
        val params = stopped._container().asKnown().flatMap { it.betaContainerParams() }
        val id = params.flatMap { it._id().asString() }.getOrNull()
        val own = _container().asKnown().getOrNull()
        val keeps = _container().isMissing() || (id != null && own?.namesOnly(id) == true)
        return if (keeps) toBuilder().container(stopped._container()).build() else this
    }

    private fun MessageCreateParams.Container.namesOnly(id: String): Boolean =
        string().getOrNull() == id ||
            betaContainerParams().getOrNull() == BetaContainerParams.builder().id(id).build()

    private fun stopAt(index: Int): Entry.Reply? =
        (history.getOrNull(index) as? Entry.Reply)?.takeIf { it.fields.canResume(it.message) }

    private fun edited(
        edit: Consumer<ThreadSendParams.Builder>,
        fields: MessageCreateParams = this.fields,
    ): MessageCreateParams =
        ThreadSendParams.builder()
            .wrap(fields.toBuilder().messages(messages()))
            .also(edit::accept)
            .build()
            .messageParams

    private fun editedStop(
        edit: Consumer<ThreadSendParams.Builder>,
        stopped: MessageCreateParams,
        editedThread: MessageCreateParams,
    ): MessageCreateParams {
        val edited = edited(edit, stopped)
        fun <T> replacedIfEdited(field: Function<MessageCreateParams, T>): T =
            field.apply(if (field.apply(edited) == field.apply(stopped)) stopped else editedThread)
        val builder = edited.toBuilder().mcpServers(replacedIfEdited { it._mcpServers() })
        for (name in stopped._additionalHeaders().names()) {
            val values = replacedIfEdited { it._additionalHeaders().values(name) }
            builder.replaceAdditionalHeaders(name, values)
        }
        builder.replaceAdditionalHeaders(BETA_HEADER, headerBetasOf(edited).distinct())
        for (key in stopped._additionalQueryParams().keys()) {
            val values = replacedIfEdited { it._additionalQueryParams().values(key) }
            builder.replaceAdditionalQueryParams(key, values)
        }
        val sequences = stopped._stopSequences()
        val isRepeat = edited._stopSequences().map { it.toSet() } == sequences.map { it.toSet() }
        return builder.apply { if (isRepeat) stopSequences(sequences) }.build()
    }

    /** Throws what [plan] throws for the fields of [params] while the thread can be continued. */
    @Synchronized
    fun checkUnchanged(params: MessageCreateParams) {
        (link as? Link.Continue)?.checkUnchanged(params)
    }

    /**
     * Ends [turn], however it went. A turn that leaves no reply takes back the messages that it
     * added to the history, so the same call sends it again.
     */
    @Synchronized
    fun end(turn: Turn) {
        if (this.turn !== turn) {
            return
        }
        this.turn = null
        if (turn.stopRecorded) {
            takeBackStop(turn)
            if (history.size == turn.kept) keepTokenForRetry(turn)
            if (link is Link.Continue) startNewThread()
        }
        if (!turn.replyStarted) {
            history.subList(turn.kept, history.size).clear()
        }
        stage(turn.appended)
    }

    /** A message that repeats the reply before it is left out, so a reply can be passed back. */
    private fun stage(messages: List<BetaMessageParam>) {
        for (message in messages) {
            val last = history.lastOrNull()
            if (last == null || last is Entry.Given || last.param != message) {
                history.add(Entry.Given(message))
                if (fields._resumption() == cutShortResumption) {
                    fields = fields.withoutResumptionToken()
                }
            }
        }
    }

    /**
     * The next request of [turn]. Planning changes nothing, so a request that fails leaves the
     * thread as it was.
     */
    @Synchronized
    fun plan(turn: Turn): MessageCreateParams {
        val link = link
        val fields = turn.fields.continuing((history.lastOrNull() as? Entry.Reply)?.message)
        val builder =
            fields
                .toBuilder()
                .messages(
                    if (link is Link.Continue) history.drop(link.held).map { it.param }
                    else wholeHistory(resumes = fields.sendsResumptionToken())
                )
                .replaceAdditionalHeaders(
                    STAINLESS_HELPER_HEADER,
                    mergedStainlessHelperValue(
                        turn.fields._additionalHeaders(),
                        StainlessHelperHeaderValue.MESSAGE_THREAD,
                    ),
                )
        when (link) {
            is Link.Create -> builder.thread(BetaThreadCreateParams.builder().build())
            is Link.Continue -> {
                link.checkUnchanged(turn.fields)
                builder
                    .thread(BetaThreadContinueParams.of(link.previousMessageId))
                    .system(JsonMissing.of())
                    .tools(JsonMissing.of())
            }
            Link.Unthreaded -> return builder.build().withResumedTurnJoined()
        }
        if (AnthropicBeta.MESSAGE_THREADS_2026_08_12 !in betasOf(turn.fields)) {
            builder.addBeta(AnthropicBeta.MESSAGE_THREADS_2026_08_12)
        }
        return builder.build().withResumedTurnJoined()
    }

    /**
     * The history as a request that continues no thread sends it. The messages up to the last reply
     * were sent before, and go without the cache breakpoints that were set for those requests. A
     * request that [resumes] a turn keeps that turn's breakpoints.
     */
    private fun wholeHistory(resumes: Boolean): List<BetaMessageParam> {
        val earlier = if (resumes) history.dropLastWhile { it is Entry.Reply } else history
        val recorded = earlier.indexOfLast { it !is Entry.Given } + 1
        return history.mapIndexed { index, entry ->
            if (index < recorded) entry.param.withoutCacheControl() else entry.param
        }
    }

    /**
     * Ends [turn] in the same step, so that whoever sees the reply can begin the next turn. A
     * refused turn is not recorded, but the API may hold it, so the next request continues no
     * thread.
     */
    @Synchronized
    fun recordReply(turn: Turn, reply: BetaMessage) {
        record(turn, reply)
        end(turn)
    }

    @Synchronized
    fun recordStop(turn: Turn, stop: BetaMessage) {
        if (this.turn !== turn) {
            return
        }
        record(turn, stop)
        turn.stopRecorded = true
    }

    private fun takeBackStop(turn: Turn) {
        if (turn.stopRecorded) {
            turn.stopRecorded = false
            turn.replyStarted = false
            history.removeAt(history.lastIndex)
        }
    }

    private fun keepTokenForRetry(turn: Turn) {
        cutShortResumption = turn.resumptionToRestore
        cutShortResumption?.let { fields = fields.toBuilder().resumption(it).build() }
    }

    @Synchronized
    fun withoutStaleToken(params: MessageCreateParams): MessageCreateParams {
        val hasNewMessage =
            !fields.sendsResumptionToken() || params.messages().size > messagesForNewRun().size
        val isStale = hasNewMessage && params._resumption() === cutShortResumption
        return if (isStale) params.withoutResumptionToken() else params
    }

    private fun record(turn: Turn, message: BetaMessage) {
        takeBackStop(turn)
        cutShortResumption = null
        fields = fields.withoutResumptionToken()
        turn.fields = turn.fields.withoutResumptionToken()
        if (message.isRefusal()) {
            startNewThread()
            return
        }

        val reply = turn.lastResponseId?.let { message.toBuilder().id(it).build() } ?: message
        turn.replyStarted = true
        val sent = turn.fields
        turn.fields = sent.adoptContainer(reply, keepsId = !sent.canResume(reply))
        history.add(Entry.Reply(reply, fieldsOf(turn.inherited), turn.fields))
        if (link != Link.Unthreaded) {
            val system = turn.fields._system()
            val tools = turn.fields._tools()
            val fieldsAfterNotFound = sent.takeIf { (link as? Link.Create)?.afterNotFound == true }
            // The API holds no turn that a fallback model wrote.
            link =
                if (reply.isFromFallbackModel()) Link.Create()
                else Link.Continue(reply.id(), history.size, system, tools, fieldsAfterNotFound)
            // The thread keeps what the turn that created it gave.
            fields = fields.toBuilder().system(system).tools(tools).build()
        }
        fields = fields.adoptContainer(reply)
        turn.updates.forEach { updateStop(history.lastIndex, it) }
    }

    /**
     * Records the part of a reply that arrived before its stream ended. The API holds either the
     * whole reply or none of it, so the next request continues no thread. A refusal is not
     * recorded, as in [recordReply].
     */
    @Synchronized
    fun recordPartialReply(turn: Turn, reply: BetaMessage) {
        takeBackStop(turn)
        keepTokenForRetry(turn)
        if (!reply.isRefusal()) {
            turn.replyStarted = true
            if (reply.content().isNotEmpty()) {
                history.add(Entry.PartialReply(reply, turn.usesResumption))
            }
        }
        startNewThread()
        end(turn)
    }

    /**
     * Whether the request of [turn] that failed with [errorBody] should be planned and sent again,
     * because the API rejected its thread in a way that the state has now adjusted for.
     */
    @Synchronized
    fun recoversFrom(turn: Turn, errorBody: JsonValue): Boolean {
        val code = errorBody.field("error")?.field("details")?.field("error_code")?.asString()
        val continued = link as? Link.Continue
        val continuesUnthreaded =
            unsupportedRequestBehavior == UnsupportedRequestBehavior.CONTINUE_UNTHREADED
        link =
            when (code?.getOrNull()) {
                "thread_not_found" ->
                    // The API may be unable to store a thread that is gone right after its start,
                    // unless the fields changed since, which can be why it is gone.
                    continued?.let {
                        if (it.fieldsAfterNotFound == turn.fields && continuesUnthreaded)
                            Link.Unthreaded
                        else Link.Create(afterNotFound = true)
                    }
                "thread_already_continued",
                "thread_continue_in_flight" -> continued?.let { Link.Create() }
                "thread_unsupported_request" ->
                    Link.Unthreaded.takeIf { link != Link.Unthreaded && continuesUnthreaded }
                else -> null
            } ?: return false
        return true
    }

    private companion object {

        private const val BETA_HEADER = "anthropic-beta"

        private fun JsonValue.field(name: String): JsonValue? = asObject().getOrNull()?.get(name)

        private fun BetaMessage.isRefusal(): Boolean =
            stopReason().getOrNull() == BetaStopReason.REFUSAL

        private fun BetaMessage.isFromFallbackModel(): Boolean =
            usage().iterations().getOrNull().orEmpty().any { it.isFallbackMessage() }

        private fun betasOf(params: MessageCreateParams): List<AnthropicBeta> =
            params.betas().getOrNull().orEmpty()

        private fun headerBetasOf(params: MessageCreateParams): List<String> =
            params._additionalHeaders().values(BETA_HEADER)

        private fun BetaMessageParam.withoutCacheControl(): BetaMessageParam {
            val json = JsonValue.from(this)
            val stripped = json.withoutCacheControl()
            return stripped.takeIf { it != json }?.convert(BetaMessageParam::class.java) ?: this
        }

        /** The keys that lead from a message to its blocks. Any other value is sent as given. */
        private val BLOCK_KEYS = setOf("content", "source", "tool", "definition", "tool_references")

        private fun JsonValue.withoutCacheControl(): JsonValue =
            if (this !is JsonObject) this
            else
                JsonObject.of(
                    (values - "cache_control").mapValues { (name, value) ->
                        when {
                            name !in BLOCK_KEYS -> value
                            value is JsonArray ->
                                JsonArray.of(value.values.map { it.withoutCacheControl() })
                            else -> value.withoutCacheControl()
                        }
                    }
                )

        private fun messagesOf(params: MessageCreateParams): List<BetaMessageParam> =
            params._messages().asKnown().getOrNull().orEmpty()

        /** [params] without the messages and the `thread`, which the state sets on each request. */
        private fun fieldsOf(params: MessageCreateParams): MessageCreateParams =
            params.toBuilder().messages(emptyList()).thread(JsonMissing.of()).build()
    }
}

/**
 * The stream of [turn]. It records the reply when the `message_stop` event is read, and the part of
 * the reply that arrived when it is closed before that. Either ends the turn.
 */
internal class StreamedTurn(
    private val state: MessageThreadState,
    private val turn: Turn,
    private val response: StreamResponse<BetaRawMessageStreamEvent>,
) : StreamResponse<BetaRawMessageStreamEvent> {

    private val accumulator = BetaMessageAccumulator.create()
    private var ended = false

    override fun stream(): Stream<BetaRawMessageStreamEvent> =
        sequence {
                try {
                    for (event in response.stream()) yield(event)
                } catch (e: Throwable) {
                    close()
                    throw e
                }
            }
            .asStream()
            .peek(::accumulate)
            .onClose(response::close)

    @Synchronized
    private fun accumulate(event: BetaRawMessageStreamEvent) {
        if (ended) {
            return
        }
        accumulator.accumulate(event)
        if (event.isMessageStop()) {
            ended = true
            try {
                state.recordReply(turn, accumulator.message())
            } finally {
                state.end(turn)
            }
        }
    }

    @Synchronized
    override fun close() {
        response.close()
        if (!ended) {
            ended = true
            try {
                accumulator.sendablePartialMessage()?.let { state.recordPartialReply(turn, it) }
            } finally {
                state.end(turn)
            }
        }
    }
}

/** Container-bound server tools reject a request without the container of the turn before it. */
@JvmSynthetic
internal fun MessageCreateParams.adoptContainer(
    reply: BetaMessage,
    keepsId: Boolean = true,
): MessageCreateParams {
    val id = reply.container().getOrNull()?.id() ?: return this
    val isUnset = _container().isMissing() || _container().isNull()
    val container = if (isUnset) null else _container().asKnown().getOrNull() ?: return this
    val params = container?.betaContainerParams()?.getOrNull()
    return when {
        keepsId && container != null && (params == null || params.id().isPresent) -> this
        params == null -> toBuilder().container(id).build()
        else -> toBuilder().container(params.toBuilder().id(id).build()).build()
    }
}

/**
 * These options, with those of [thread] where these set none. A timeout replaces the whole timeout
 * of [thread], where [RequestOptions.applyDefaults] keeps the phases that it leaves unset.
 */
@JvmSynthetic
internal fun RequestOptions.over(thread: RequestOptions): RequestOptions =
    applyDefaults(thread).toBuilder().also { timeout().getOrNull()?.let(it::timeout) }.build()

@JvmSynthetic
internal fun threadsNotSupported() =
    AnthropicException(
        "Message threads are not available on this client, because the service that its backend " +
            "sends to does not take them. Send the whole conversation with " +
            "`messages().create()` instead."
    )

/**
 * [BetaMessage.toParam], except that a block of a type newer than this SDK goes back as the raw
 * JSON it came as, where [BetaContentBlock.toParam] throws.
 */
@JvmSynthetic
internal fun BetaMessage.toParamKeepingUnknownBlocks(): BetaMessageParam =
    BetaMessageParam.ofAssistant(
        BetaMessageContentParam.ofContentBlockParams(
            content().map { block ->
                block
                    ._json()
                    .getOrNull()
                    ?.takeIf { block.type().value() == BetaContentBlock.Type.Value._UNKNOWN }
                    ?.convert(BetaContentBlockParam::class.java) ?: block.toParam()
            }
        )
    )

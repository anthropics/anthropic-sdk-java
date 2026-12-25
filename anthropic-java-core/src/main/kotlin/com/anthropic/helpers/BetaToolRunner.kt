package com.anthropic.helpers

import com.anthropic.core.*
import com.anthropic.core.http.StreamResponse
import com.anthropic.core.opentelemetry.setErrorStatus
import com.anthropic.core.outputTypeFromJson
import com.anthropic.core.toJsonString
import com.anthropic.internal.telemetry.ToolUseSpan
import com.anthropic.internal.telemetry.endToolUseSpan
import com.anthropic.internal.telemetry.logTelemetryFailure
import com.anthropic.internal.telemetry.startToolRunnerSpan
import com.anthropic.internal.telemetry.startToolUseSpan
import com.anthropic.internal.telemetry.toolRunOutcome
import com.anthropic.models.beta.messages.*
import com.anthropic.models.beta.messages.BetaSystemMessageParam.Content.SystemMessageContentBlock
import com.anthropic.services.blocking.beta.MessageService
import io.opentelemetry.api.trace.Span
import io.opentelemetry.api.trace.StatusCode
import io.opentelemetry.context.Context
import io.opentelemetry.context.Scope
import java.util.Optional
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference
import java.util.stream.Stream
import kotlin.jvm.optionals.asSequence
import kotlin.jvm.optionals.getOrNull

/**
 * Makes one request, on the thread if there is one, yields it in the form the caller iterates over,
 * and returns the assistant message once the caller has moved on.
 */
private typealias Send<T> =
    suspend SequenceScope<T>.(BetaMessageThread?, MessageCreateParams) -> BetaMessage

/** The open tool runner span. It does not refer to the runner, so it can outlive it. */
private class ToolRunnerSpanEnd(private val clientOptions: ClientOptions) : AutoCloseable {
    private val span = AtomicReference<Span?>()

    fun get(): Span? = span.get()

    fun set(span: Span) = this.span.set(span)

    /** Ends the span, unless it has ended. */
    override fun close() {
        val span = span.getAndSet(null) ?: return
        // Ending the span runs the application's span processors, whose failure is not the loop's.
        try {
            span.end()
        } catch (e: Exception) {
            logTelemetryFailure(clientOptions, "Could not end the span of the tool runner", e)
        }
    }
}

/**
 * A [BetaToolRunner] handles the automatic conversation loop between the assistant and tools.
 *
 * It's an [Iterable] that yields either [BetaMessage] objects by default or [StreamResponse]
 * objects when calling [streaming].
 *
 * The runner keeps its conversation in a message thread by default, so each request sends only the
 * new messages. To send the whole conversation on every request instead, set
 * [ToolRunnerCreateParams.Builder.thread] to `false`. Unless that is set, `system` and `tools`
 * cannot change during a run.
 *
 * Tools can be added and removed during a run, without missing the prompt cache, with [addTool] and
 * [removeTool].
 */
class BetaToolRunner
internal constructor(
    private val messageService: MessageService,
    private val clientOptions: ClientOptions,
    private val params: ToolRunnerCreateParams,
    private val requestOptions: RequestOptions,
    thread: BetaMessageThread? = null,
) : Iterable<BetaMessage> {

    init {
        rejectCompactionParam(params.initialMessageParams)
        rejectThreadParam(params.initialMessageParams)
        require(thread == null || params.thread()) {
            "`thread(false)` cannot be set on a tool runner that a message thread created. To run " +
                "without a message thread, create the runner with `messages().toolRunner()`."
        }
    }

    /** The thread the runner sends through, or `null` when it sends the conversation itself. */
    private val thread: BetaMessageThread? =
        thread
            ?: if (params.thread() && BetaMessageThread.isSupportedBy(messageService))
                BetaMessageThread(
                    messageService,
                    MessageThreadState(
                        params.initialMessageParams,
                        ThreadCreateParams.UnsupportedRequestBehavior.CONTINUE_UNTHREADED,
                    ),
                    requestOptions,
                )
            else null

    private var consumed = AtomicBoolean()
    private val toolRunnerSpan = ToolRunnerSpanEnd(clientOptions)
    private var currentParams = params.initialMessageParams
    private val inheritedParams = thread?.state?.params() ?: currentParams
    private var paramsBeforeChanges = inheritedParams
    private var nextParams: MessageCreateParams? = null
    private var lastToolResponse: BetaMessageParam? = null
    private var resumedBlocks: List<BetaContentBlockParam> = emptyList()

    private val pendingToolChanges = mutableListOf<SystemMessageContentBlock>()

    /** Applied on top of the params' runnable tools; `null` marks a name [removeTool] took away. */
    private val toolOverrides = mutableMapOf<String, BetaRunnableTool?>()

    // How compaction moves through the runner:
    //   1. `compactBeforeNextTurn()` sets `compaction` to `Scheduled`. Nothing is sent.
    //   2. Before each model request, `runLoop()` asks `compactionToSend()`. If one is scheduled
    //      and the last turn wasn't paused, `compact()` sends the compaction request instead: the
    //      current params `withoutCompactionIncompatibleParams()`, plus `compaction`.
    //   3. While that request is out, `compaction` is `InFlight`: `setNextParams()` refuses
    //      different messages, and further `compactBeforeNextTurn()` calls are ignored. A request
    //      that throws puts it back to `Idle`; nothing is retried.
    //   4. The response is yielded, then `compact()` puts it in place of the messages it summarizes
    //      (or keeps the history and warns if there was no summary), and the loop carries on.
    //   5. If the run is ending, `compactionToSendAfterFinalTurn()` decides whether 2-4 happen
    //      once more before stopping: not when the last turn ends where the API can't compact it.
    // From 1 to 4, `compactBeforeNextTurn()` and `setNextParams()` refuse a compaction edit.
    private var compaction: Compaction = Compaction.Idle

    private sealed interface Compaction {
        object Idle : Compaction

        class Scheduled(val config: BetaCompactionConfig) : Compaction

        object InFlight : Compaction
    }

    override fun iterator(): Iterator<BetaMessage> = runLoop { thread, requestParams ->
        (thread?.send(thread.beginTurn(requestParams), RequestOptions.none())
                ?: messageService.create(requestParams.withResumedTurnJoined(), requestOptions))
            .also { yield(it) }
    }

    /** Returns an [Iterable] that yields streamed assistant messages instead of buffered ones. */
    fun streaming(): Iterable<StreamResponse<BetaRawMessageStreamEvent>> =
        object : Iterable<StreamResponse<BetaRawMessageStreamEvent>> {

            override fun iterator(): Iterator<StreamResponse<BetaRawMessageStreamEvent>> =
                runLoop { thread, requestParams ->
                    val accumulator = BetaMessageAccumulator.create()
                    val streamResponse =
                        object : StreamResponse<BetaRawMessageStreamEvent> {

                            private val delegate =
                                thread?.stream(
                                    thread.beginTurn(requestParams),
                                    RequestOptions.none().withStreamAccumulator(accumulator),
                                )
                                    ?: messageService.createStreaming(
                                        requestParams.withResumedTurnJoined(),
                                        requestOptions.withStreamAccumulator(accumulator),
                                    )

                            override fun stream(): Stream<BetaRawMessageStreamEvent> =
                                delegate.stream().peek(accumulator::accumulate)

                            override fun close() = delegate.close()
                        }
                    streamResponse.use { yield(it) }

                    accumulator.message()
                }
        }

    /** The conversation loop, which [iterator] and [streaming] share, in the tool runner span. */
    private fun <T> runLoop(send: Send<T>): Iterator<T> {
        if (consumed.getAndSet(true)) {
            throw IllegalStateException("Cannot iterate the same `BetaToolRunner` twice")
        }

        return inToolRunnerSpan(
            iterator {
                var paramsBuilder = firstParams().toBuilderWithToolRunnerHeader()
                val maxIterations = params.maxIterations().orElse(Long.MAX_VALUE)
                var iteration = 0L
                var lastStopReason = Optional.empty<BetaStopReason>()
                val givenBeforeRun = nextParams
                var takesOver = false
                var lastMessage = thread?.state?.replyToContinue()

                try {
                    while (iteration < maxIterations) {
                        if (paramsBuilder.build().run { resumes(replyContinued(lastMessage)) }) {
                            lastStopReason = Optional.of(BetaStopReason.PAUSE_TURN)
                        }
                        currentParams = paramsBuilder.buildWithPendingToolChanges(lastStopReason)
                        val compactionConfig = compactionToSend(lastStopReason)
                        if (compactionConfig != null) {
                            paramsBuilder = compact(send, compactionConfig)
                            takesOver = false
                            continue
                        }
                        iteration++

                        // Messages that start a new thread would take the change with them.
                        if (takesOver) {
                            thread?.state?.checkUnchanged(currentParams)
                            takesOver = false
                        }
                        // The thread goes on from the run's messages when the request fails, too.
                        thread?.state?.replaceMessages(currentParams.messages())
                        val message = send(thread, startRequest(lastMessage))
                        paramsBuilder.resumption(currentParams._resumption())
                        // A retry continues the same reply as the request that it repeats.
                        if (nextParams?._messages() != currentParams._messages()) {
                            lastMessage = message
                        }
                        val nextStep = determineNextStepFromStopReason(message.stopReason())
                        lastStopReason = message.stopReason()

                        val nextParams = nextParams
                        if (nextParams != null) {
                            paramsBuilder = nextParams.toBuilderWithToolRunnerHeader()
                            takesOver = nextParams !== givenBeforeRun
                            this@BetaToolRunner.nextParams = null
                            continue
                        }

                        val toolResponse =
                            if (nextStep == NextStep.RUN_TOOLS) answerToolCalls(message) else null
                        if (nextStep == NextStep.RESUME && isResumeDeclined(message)) {
                            break
                        }
                        if (
                            nextStep == NextStep.STOP ||
                                (nextStep == NextStep.RUN_TOOLS && toolResponse == null)
                        ) {
                            val finalCompactionConfig = compactionToSendAfterFinalTurn(message)
                            if (finalCompactionConfig != null) {
                                currentParams =
                                    paramsBuilder
                                        .addMessage(message.toParamKeepingUnknownBlocks())
                                        // The thread also holds what was appended since the turn.
                                        .apply { thread?.let { messages(it.messages()) } }
                                        .adoptContainer(message)
                                        .build()
                                currentParams = compact(send, finalCompactionConfig).build()
                            }
                            break
                        }
                        if (thread == null) {
                            paramsBuilder.addMessage(message.toParamKeepingUnknownBlocks())
                            toolResponse?.let { paramsBuilder.addMessage(it) }
                        } else {
                            // The thread holds the conversation as it was sent, the message and the
                            // results.
                            paramsBuilder.messages(thread.messages())
                        }
                        paramsBeforeChanges = paramsBuilder.adoptContainer(message).build()
                    }
                    toolRunnerSpan.get()?.setStatus(StatusCode.OK)
                } catch (e: Throwable) {
                    toolRunnerSpan.get()?.let { setErrorStatus(it, e) }
                    throw e
                } finally {
                    toolRunnerSpan.close()
                }
            }
        )
    }

    /**
     * [steps], the loop, with the tool runner span current in every step. A step is all that the
     * runner does between two returns of control to the application: it sends a request, executes
     * tools, and keeps the conversation, and none of these is wrapped on its own. The span starts
     * with the first step, as a child of the span that is current then. Each step makes it current
     * anew, because the application may ask for the next message from any context. What the
     * application does between two steps runs outside the span.
     */
    private fun <T> inToolRunnerSpan(steps: Iterator<T>): Iterator<T> =
        object : Iterator<T> {
            private val started = AtomicBoolean()

            private fun <R> step(run: () -> R): R {
                if (!started.getAndSet(true)) {
                    startToolRunnerSpan(
                            clientOptions,
                            modelName(),
                            params.initialMessageParams,
                            requestOptions
                                .openTelemetry()
                                .flatMap { it.conversationId() }
                                .getOrNull(),
                        )
                        ?.let {
                            toolRunnerSpan.set(it)
                            // An application that stops iterating never reaches the loop's end, so
                            // the span ends, with no status, once the runner is reclaimed. Java 8
                            // has no `Cleaner`, and such a span never ends there.
                            closeWhenPhantomReachable(this@BetaToolRunner, toolRunnerSpan)
                        }
                }
                return withToolRunnerSpanCurrent(run)
            }

            override fun hasNext(): Boolean = step(steps::hasNext)

            override fun next(): T = step {
                if (!steps.hasNext()) {
                    throw NoSuchElementException()
                }
                steps.next()
            }
        }

    /**
     * Runs [run] with the tool runner span current, on top of the context that is current in the
     * caller. Without an open tool runner span, [run] runs in the caller's context as it is.
     */
    private fun <R> withToolRunnerSpanCurrent(run: () -> R): R {
        val openToolRunnerSpan = toolRunnerSpan.get() ?: return run()
        return Context.current().with(openToolRunnerSpan).makeCurrent().use { run() }
    }

    /** Returns the current params being used by [BetaToolRunner]. */
    fun params(): MessageCreateParams = currentParams

    /**
     * Sets the parameters for the next API call, invalidating any cached tool response.
     *
     * On a message thread, `system` and `tools` cannot change: use [addTool] and [removeTool], or
     * set [ToolRunnerCreateParams.Builder.thread] to `false` when you create the runner.
     *
     * @throws IllegalArgumentException if [nextParams] set a `thread`, which the runner sets
     *   itself.
     */
    fun setNextParams(nextParams: MessageCreateParams) {
        rejectCompactionParam(nextParams)
        rejectThreadParam(nextParams)
        if (compaction !is Compaction.Idle) {
            checkCanCompact(nextParams)
        }
        check(
            compaction !is Compaction.InFlight ||
                nextParams._messages() == currentParams._messages()
        ) {
            "The messages can't be changed while the conversation is being compacted, because " +
                "the compaction response replaces them. Make the change on the next iteration."
        }
        lastToolResponse = null
        this.nextParams = nextParams
    }

    /**
     * Compacts the conversation before the model's next turn.
     *
     * This only schedules the compaction. Once the current turn has finished, including any tool
     * calls, the runner requests a summary and replaces the message history with the compaction
     * response the API returns. That response is yielded like any other message, with a stop reason
     * of [BetaStopReason.COMPACTION], and the runner then carries on. If the current turn is the
     * last one, the runner compacts and then stops. It warns instead if that turn was cut off with
     * tool calls that were not run or, with `resumption`, right after thinking or a server tool.
     *
     * Takes the same [BetaCompactionConfig] as [MessageService.create] does in its params, e.g. to
     * give your own summarization instructions. Calling this again before the compaction runs
     * replaces the pending one. Requires the `compact-2026-09-04` beta.
     *
     * For example, to compact once the conversation grows past 100,000 input tokens:
     * ```java
     * for (BetaMessage message : toolRunner) {
     *   if (message.usage().inputTokens() > 100_000) {
     *     toolRunner.compactBeforeNextTurn();
     *   }
     * }
     * ```
     *
     * @throws IllegalStateException if the context management config has a compaction edit.
     */
    fun compactBeforeNextTurn() = compactBeforeNextTurn(BetaCompactionConfig.builder().build())

    /** @see compactBeforeNextTurn */
    fun compactBeforeNextTurn(compaction: BetaCompactionConfig) {
        checkCanCompact(nextParams ?: currentParams)
        when (this.compaction) {
            // There is nothing new to summarize while the compaction response is being handled.
            Compaction.InFlight -> return
            Compaction.Idle,
            is Compaction.Scheduled -> this.compaction = Compaction.Scheduled(compaction)
        }
    }

    /**
     * Gives the model another tool without changing [MessageCreateParams.tools], which would miss
     * the prompt cache.
     *
     * The next request carries the definition in a `tool_addition` block, and the runner runs the
     * tool straight away, in place of any tool of the same name, even for a call already in the
     * message being handled. Changes made while handling a message go out together, in call order,
     * as one `"system"` message after its tool results; a turn that stopped on `pause_turn` is
     * resent first. Changes still queued when the run ends are never sent. Requires the
     * `inline-tools-2026-09-15` beta, which the runner does not add.
     *
     * In the rare case where a compaction response comes back without `tool_changes` even though
     * the summarized messages added or removed tools, the model goes back to the tools in
     * [MessageCreateParams.tools] and the runner does not detect it. Call [addTool] or [removeTool]
     * again after that compaction if you need the change restored.
     */
    fun addTool(tool: BetaRunnableTool) {
        queueToolAddition(BetaToolUnion.ofBetaTool(tool.definition()), tool)
    }

    /**
     * Gives the model the tool defined by [toolParametersType], as
     * [MessageCreateParams.Builder.addTool] does up front. The tool's name is the class's
     * `@JsonTypeName` value if it has one, otherwise its simple name in snake case. See [addTool].
     *
     * @throws IllegalArgumentException If [localValidation] is on and a valid JSON schema cannot be
     *   derived from the class, or if the class is a non-static inner, local or anonymous class.
     */
    @JvmOverloads
    fun addTool(
        toolParametersType: Class<*>,
        localValidation: JsonSchemaLocalValidation = JsonSchemaLocalValidation.YES,
    ) {
        addTool(BetaRunnableTool.ofSupplier(toolParametersType, localValidation))
    }

    /**
     * Gives the model an MCP [tool], which the runner runs when the model calls it. See [addTool].
     */
    fun addTool(tool: McpBetaTool) {
        addTool(BetaRunnableTool.ofMcp(tool))
    }

    /**
     * Gives the model a tool the runner has nothing to run for, such as a server tool (web search):
     * [definition] is sent as given, and the runner stops running any tool of that name. See
     * [addTool].
     */
    fun addTool(definition: BetaToolUnion) {
        queueToolAddition(definition, null)
    }

    /**
     * Takes the tool named [name] away from the model without changing [MessageCreateParams.tools],
     * which would miss the prompt cache.
     *
     * The runner stops running the tool straight away: a call to it, even one in the message being
     * handled, gets the same error result as a call to an unknown tool. The model is told with the
     * next request, as for [addTool]. [addTool] brings the tool back. Requires the
     * `inline-tools-2026-09-15` beta, which the runner does not add.
     *
     * A conversation that starts from a compaction block made elsewhere, whose `tool_changes`
     * removes a tool that is also in [MessageCreateParams.tools], needs this call too: the API
     * applies that removal for the model, but the runner would still run the tool.
     */
    fun removeTool(name: String) {
        toolOverrides[name] = null
        pendingToolChanges.add(
            SystemMessageContentBlock.ofToolRemoval(
                BetaRequestToolRemovalBlock.builder().referenceTool(name).build()
            )
        )
    }

    /**
     * Takes [tool] away if it is the tool the runner has under its name. A different tool of the
     * same name is left alone. See [removeTool].
     */
    fun removeTool(tool: BetaRunnableTool) {
        removeToolThat { it === tool }
    }

    /**
     * Takes away the tool that was made from [toolParametersType], whether it was given to
     * [addTool] or to [MessageCreateParams.Builder.addTool]. A tool that another class gives the
     * same name is left alone, and nothing happens if no tool was made from the class. See
     * [removeTool].
     */
    fun removeTool(toolParametersType: Class<*>) {
        removeToolThat { it.parametersType() == toolParametersType }
    }

    /**
     * Takes away whatever tool the runner has under the MCP [tool]'s name: each [addTool] call
     * wraps an MCP tool anew, so there is no one object to look for. See [removeTool].
     */
    fun removeTool(tool: McpBetaTool) {
        removeTool(tool.definition.name())
    }

    /**
     * Get the tool response for the last message from the assistant.
     *
     * Avoids redundant tool executions by caching results.
     *
     * @returns A [BetaMessageParam] containing tool results, or an empty optional if no tools need
     *   to be executed.
     */
    fun lastToolResponse(): Optional<BetaMessageParam> {
        if (lastToolResponse != null) {
            return Optional.ofNullable(lastToolResponse)
        }

        if (resumedBlocks.isNotEmpty()) {
            return Optional.empty()
        }
        return Optional.ofNullable(
            generateToolResponse(currentParams.messages().takeLast(1).unfinishedTurn())
        )
    }

    /** Takes away the runnable tool that [matches], if the runner has one. */
    private fun removeToolThat(matches: (BetaRunnableTool) -> Boolean) {
        val tool = runnableToolsByName().values.firstOrNull(matches) ?: return
        removeTool(tool.name())
    }

    /** [tool] is `null` for a raw definition, which the runner has nothing to run for. */
    private fun queueToolAddition(definition: BetaToolUnion, tool: BetaRunnableTool?) {
        val addition = BetaRequestToolAdditionBlock.builder().definitionTool(definition).build()
        val name = tool?.name() ?: addition.tool().referencedToolName()
        if (
            tool == null &&
                definition.isMemoryTool20250818() &&
                params.betaMemoryToolHandler().isPresent
        ) {
            toolOverrides.remove(MEMORY_TOOL_NAME)
        } else {
            name?.let { toolOverrides[it] = tool }
        }
        pendingToolChanges.add(SystemMessageContentBlock.ofToolAddition(addition))
    }

    private fun MessageCreateParams.Builder.buildWithPendingToolChanges(
        lastStopReason: Optional<BetaStopReason>
    ): MessageCreateParams {
        // A paused turn is resent as it is, so it has to stay the last message.
        if (
            lastStopReason.getOrNull() != BetaStopReason.PAUSE_TURN &&
                pendingToolChanges.isNotEmpty()
        ) {
            addSystemMessageOfBlocks(pendingToolChanges.toList())
            pendingToolChanges.clear()
        }
        return build()
    }

    /**
     * The params of the first request, with the messages that [thread] was given since [params].
     */
    private fun firstParams(): MessageCreateParams {
        val thread = thread ?: return currentParams
        val given = currentParams.messages()
        if (thread.messages().take(given.size) != given) {
            return thread.state.withoutStaleToken(currentParams)
        }
        if (currentParams.resumes(thread.state.replyToContinue())) {
            thread.state.dropPartialReply()
        }
        val messages = thread.state.messagesForNewRun()
        return thread.state.withoutStaleToken(currentParams.toBuilder().messages(messages).build())
    }

    private fun MessageCreateParams.resumes(reply: BetaMessage?): Boolean =
        reply?.stopReason()?.getOrNull() == BetaStopReason.PAUSE_TURN ||
            continuing(reply).sendsResumptionToken()

    private fun MessageCreateParams.replyContinued(lastMessage: BetaMessage?): BetaMessage? =
        lastMessage?.takeIf { it.toParamKeepingUnknownBlocks() == messages().lastOrNull() }

    private fun startRequest(lastMessage: BetaMessage?): MessageCreateParams {
        val stoppedRequest =
            thread?.state?.stoppedRequest(currentParams, paramsBeforeChanges, inheritedParams)
        val given = stoppedRequest ?: currentParams
        val keepsContainerId = given._container() != paramsBeforeChanges._container()
        val request = given.continuing(given.replyContinued(lastMessage), keepsContainerId)
        resumedBlocks =
            if (request.sendsResumptionToken()) request.messages().unfinishedTurn() else emptyList()
        currentParams = currentParams.withoutResumptionToken()
        paramsBeforeChanges = currentParams
        return stoppedRequest ?: request
    }

    private fun BetaMessageThread.beginTurn(request: MessageCreateParams): Turn =
        state.begin { it.wrap(request.toBuilder()) }.apply { inherited = inheritedParams }

    /**
     * Runs the tools that the turn of [message] calls. The results go onto the thread at once,
     * because the run can end before another request, and the thread goes on from them.
     */
    private fun answerToolCalls(message: BetaMessage): BetaMessageParam? =
        generateToolResponse(
                resumedBlocks + listOf(message.toParamKeepingUnknownBlocks()).unfinishedTurn()
            )
            ?.also { thread?.state?.answerLastReply(it) }

    private fun isResumeDeclined(message: BetaMessage): Boolean =
        message.resumptionToken() != null &&
            clientOptions.interceptors.any { it is BetaAutoResumeInterceptor } &&
            (thread == null || thread.messages().last() == message.toParamKeepingUnknownBlocks())

    /** A runner like this one, which has not run, whose turns are turns of [thread]. */
    @JvmSynthetic
    internal fun onThread(thread: BetaMessageThread): BetaToolRunner =
        BetaToolRunner(messageService, clientOptions, params, requestOptions, thread)

    private fun rejectCompactionParam(params: MessageCreateParams) {
        val compaction = params._compaction()
        require(compaction.isMissing() || compaction.isNull()) {
            "`compaction` cannot be set on a tool runner: every request in the loop would " +
                "compact again. Call `compactBeforeNextTurn()` on the tool runner when the " +
                "conversation should be compacted instead."
        }
    }

    private fun rejectThreadParam(params: MessageCreateParams) {
        val thread = params._thread()
        require(thread.isMissing() || thread.isNull()) {
            "`thread` cannot be set in the params of a tool runner. The runner sets it for each " +
                "request itself. To run without a message thread, set `thread(false)` on the " +
                "`ToolRunnerCreateParams`."
        }
    }

    private fun checkCanCompact(params: MessageCreateParams) {
        // The compaction request is sent without `context_management`, so the API can't reject this
        // combination there: it would run and bill the compaction, then reject the next request,
        // where the compaction response and the compaction edit meet.
        val edits =
            params._contextManagement().asKnown().getOrNull()?._edits()?.asKnown()?.getOrNull()
        check(
            edits.orEmpty().none {
                it.type()._value().asString().getOrNull()?.startsWith("compact_") == true
            }
        ) {
            "`compactBeforeNextTurn()` can't be used while `contextManagement` has a compaction " +
                "edit, because the API doesn't accept a compaction block together with one. " +
                "Remove the edit first."
        }
    }

    // The API can't compact a conversation that ends mid-turn, so a paused turn is resumed first.
    private fun compactionToSend(lastStopReason: Optional<BetaStopReason>): BetaCompactionConfig? =
        (compaction as? Compaction.Scheduled)?.config?.takeUnless {
            determineNextStepFromStopReason(lastStopReason) == NextStep.RESUME
        }

    /**
     * Sends [config] as a compaction request of its own, yields the response like any other, and
     * returns the params to carry on with.
     */
    private suspend fun <T> SequenceScope<T>.compact(
        send: Send<T>,
        config: BetaCompactionConfig,
    ): MessageCreateParams.Builder {
        val request =
            currentParams
                .withoutCompactionIncompatibleParams()
                .toBuilder()
                .compaction(config)
                .build()

        compaction = Compaction.InFlight
        // On a fork, so that the thread changes only when there is a summary to go on from.
        val fork = thread?.fork()
        val compacted = fork?.messages().orEmpty().size
        val message =
            try {
                send(fork, request)
            } finally {
                compaction = Compaction.Idle
            }

        val paramsBuilder = (nextParams ?: currentParams).toBuilderWithToolRunnerHeader()
        nextParams = null
        val hasSummary =
            message.content().any {
                !it.compaction().getOrNull()?.content()?.getOrNull().isNullOrEmpty()
            }
        if (!hasSummary) {
            warn("Compaction produced no summary; keeping the conversation as it is.")
            val appended = thread?.messages().orEmpty().drop(compacted)
            return paramsBuilder.messages(currentParams.messages() + appended)
        }
        // The run can end here, and the thread goes on from the summary.
        fork?.let { thread?.state?.compactTo(it.state, compacted) }
        // The messages that recorded a removal are about to be replaced.
        (configuredToolNames() - availableToolNames()).forEach { toolOverrides[it] = null }
        lastToolResponse = null
        // The response has to be sent back as it came, first, replacing the messages it summarizes.
        return paramsBuilder.messages(
            thread?.messages() ?: listOf(message.toParamKeepingUnknownBlocks())
        )
    }

    /**
     * A compaction request returns only the compaction block, never a reply, so the API rejects the
     * params that only shape a reply. The runner's later requests keep them.
     */
    private fun MessageCreateParams.withoutCompactionIncompatibleParams(): MessageCreateParams {
        val toolChoice = _toolChoice()
        val forcesToolUse = toolChoice.asKnown().getOrNull()?.let { it.isAny() || it.isTool() }
        return toBuilder()
            .contextManagement(JsonMissing.of())
            .stopSequences(JsonMissing.of())
            .toolChoice(if (forcesToolUse == true) JsonMissing.of() else toolChoice)
            .outputFormat(JsonMissing.of())
            .outputConfig(_outputConfig().map { it.withoutFormat() })
            .fallbacks(_fallbacks().map { it.withoutOutputFormats() })
            .build()
    }

    private fun BetaOutputConfig.withoutFormat(): BetaOutputConfig =
        toBuilder().format(JsonMissing.of()).build()

    private fun BetaFallbacksParam.withoutOutputFormats(): BetaFallbacksParam =
        if (isFallbackParams())
            BetaFallbacksParam.ofFallbackParams(
                asFallbackParams().map { fallback ->
                    fallback
                        .toBuilder()
                        .outputConfig(fallback._outputConfig().map { it.withoutFormat() })
                        .build()
                }
            )
        else this

    private fun compactionToSendAfterFinalTurn(message: BetaMessage): BetaCompactionConfig? {
        val scheduled = compaction as? Compaction.Scheduled ?: return null
        // A turn that was cut short can end with tool calls that are never run, and the API can't
        // compact a conversation whose last turn has an unanswered tool call.
        val hasUnansweredCall =
            resumedBlocks.any { it.isToolUse() } || message.content().any { it.isToolUse() }
        if (hasUnansweredCall || isCutAfterThinkingOrServerTool(message)) {
            val stopReason = message.stopReason().map { " (stop_reason=$it)" }.orElse("")
            val cause =
                if (hasUnansweredCall) "ended with tool calls that were not run"
                else "was cut short"
            warn(
                "The pending compaction was skipped because the last turn$stopReason $cause. " +
                    "Call `compactBeforeNextTurn()` again if you continue the conversation."
            )
            compaction = Compaction.Idle
            return null
        }
        return scheduled.config
    }

    private fun isCutAfterThinkingOrServerTool(message: BetaMessage): Boolean {
        if (!message.incompleteContent().isPresent) {
            return false
        }
        val history =
            thread?.messages() ?: (currentParams.messages() + message.toParamKeepingUnknownBlocks())
        val type = history.unfinishedTurn().lastOrNull()?.type()?.asString() ?: return false
        return listOf("thinking", "_tool_use", "_tool_result").any(type::endsWith)
    }

    private fun warn(message: String) {
        System.err.println("WARNING: `BetaToolRunner`: $message")
    }

    private fun MessageCreateParams.toBuilderWithToolRunnerHeader(): MessageCreateParams.Builder =
        toBuilder()
            .replaceAdditionalHeaders(
                STAINLESS_HELPER_HEADER,
                mergedStainlessHelperValue(
                    _additionalHeaders(),
                    StainlessHelperHeaderValue.BETA_TOOL_RUNNER,
                ),
            )

    /** What the loop does with a turn once it has been yielded, decided by its stop reason. */
    private enum class NextStep {
        /**
         * Answer the turn's client tool calls and continue; with none to answer, the loop is done.
         */
        RUN_TOOLS,
        /**
         * The turn isn't finished: sending it back unchanged, without answering any tool calls,
         * lets the server continue it.
         */
        RESUME,
        /**
         * The turn is final. Its tool calls are not executed: they belong to a conversation that
         * has ended, so running them would fire side effects the caller never confirmed and produce
         * tool_results that cannot be coherently replayed.
         */
        STOP,
    }

    /**
     * Sorts every stop reason into a [NextStep]. The `when` has no `else`, so a newly generated
     * [BetaStopReason.Value] member fails to compile here until it is classified.
     */
    private fun determineNextStepFromStopReason(stopReason: Optional<BetaStopReason>): NextStep {
        val value = stopReason.getOrNull()?.value() ?: return NextStep.STOP
        return when (value) {
            BetaStopReason.Value.TOOL_USE -> NextStep.RUN_TOOLS
            BetaStopReason.Value.PAUSE_TURN,
            // pause_after_compaction hands the turn back before the model answers; sending it
            // back unchanged continues it.
            BetaStopReason.Value.COMPACTION -> NextStep.RESUME
            BetaStopReason.Value.END_TURN,
            BetaStopReason.Value.MAX_TOKENS,
            BetaStopReason.Value.SERVER_TIMEOUT,
            BetaStopReason.Value.STOP_SEQUENCE,
            BetaStopReason.Value.REFUSAL,
            BetaStopReason.Value.MODEL_CONTEXT_WINDOW_EXCEEDED,
            BetaStopReason.Value.SCHEMA_ENFORCEMENT_FAILED,
            // A stop reason newer than this SDK stops the loop rather than throwing.
            BetaStopReason.Value._UNKNOWN -> NextStep.STOP
        }
    }

    /**
     * Carries the container the last turn ran in onto the next request: container-bound server
     * tools reject a follow-up that omits it, so its id is forwarded unless the caller pinned a
     * container themselves (a pinned [BetaContainerParams] without an id has the id filled in).
     */
    private fun MessageCreateParams.Builder.adoptContainer(message: BetaMessage) = apply {
        val id = message._container().asKnown().getOrNull()?._id()?.asString()?.getOrNull()
        if (id.isNullOrEmpty()) {
            return@apply
        }
        // The builder has no accessors, but `currentParams` was built from it this iteration.
        val pinned = currentParams._container()
        if (pinned.isMissing() || pinned.isNull()) {
            container(id)
        } else {
            pinned
                .asKnown()
                .getOrNull()
                ?.betaContainerParams()
                ?.getOrNull()
                ?.takeIf { it._id().isMissing() || it._id().isNull() }
                ?.let { container(it.toBuilder().id(id).build()) }
        }
    }

    /** The model of the runner's first request, or `null` when the params don't name one. */
    private fun modelName(): String? {
        val model = params.initialMessageParams._model()
        return model.asKnown().getOrNull()?._value()?.asString()?.getOrNull()
            ?: model.asString().getOrNull()
    }

    /**
     * The tool executions are children of the span that is current: the tool runner span, or, when
     * the application runs the tools while no loop runs, the application's.
     */
    private fun generateToolResponse(
        contentBlockParams: List<BetaContentBlockParam>
    ): BetaMessageParam? {
        // Tool calls before the last fallback block belong to the attempt that refused; the
        // fallback interceptor strips them from replayed history, so answering them would orphan
        // the tool_result.
        val lastSeam = contentBlockParams.indexOfLast { it.isFallback() }
        val toolUseBlockParams =
            contentBlockParams.drop(lastSeam + 1).flatMap { it.toolUse().asSequence() }
        if (toolUseBlockParams.isEmpty()) {
            return null
        }

        val toolsByName = runnableToolsByName()
        val availableToolNames = availableToolNames()
        return BetaMessageParam.ofUser(
                BetaMessageContentParam.ofContentBlockParams(
                    toolUseBlockParams.map { toolUse ->
                        BetaContentBlockParam.ofToolResult(
                            generateToolUseResult(toolUse, toolsByName, availableToolNames)
                        )
                    }
                )
            )
            .also { lastToolResponse = it }
    }

    /**
     * Returns the names of the tools that are currently available to the assistant.
     *
     * Starts from every runnable tool's name and folds the `tool_removal`/`tool_addition` blocks of
     * the `"system"` messages, in request order, then the changes still queued. A removed tool can
     * still receive a `tool_use` from the model, so dispatch checks membership in this set and
     * routes a removed name down the same not-found path as a tool that was never declared.
     */
    private fun availableToolNames(): MutableSet<String> {
        val available = configuredToolNames().toMutableSet()
        // The assistant message being answered is either the last message in the history or hasn't
        // been added to it yet, so every `"system"` message here precedes it.
        for (message in currentParams.messages().mapNotNull { it.system().getOrNull() }) {
            // A `"system"` message whose content is a plain string or absent carries no blocks.
            val content =
                message._content().asKnown().getOrNull()?.blocks()?.getOrNull() ?: continue
            for (block in content) {
                applyToolChange(block, available)
            }
        }
        pendingToolChanges.forEach { applyToolChange(it, available) }
        return available
    }

    private fun configuredToolNames(): Set<String> {
        val names = runnableToolsByName().keys.toMutableSet()
        if (!toolOverrides.containsKey(MEMORY_TOOL_NAME)) {
            names.add(MEMORY_TOOL_NAME)
        }
        return names
    }

    /** The tools the runner can run: the params' runnable tools with [toolOverrides] applied. */
    private fun runnableToolsByName(): Map<String, BetaRunnableTool> {
        val toolsByName = currentParams.runnableTools().associateByTo(mutableMapOf()) { it.name() }
        for ((name, tool) in toolOverrides) {
            if (tool == null) toolsByName.remove(name) else toolsByName[name] = tool
        }
        return toolsByName
    }

    private fun applyToolChange(block: SystemMessageContentBlock, available: MutableSet<String>) {
        when {
            block.isToolRemoval() ->
                block.asToolRemoval().tool().referencedToolName()?.let(available::remove)
            block.isToolAddition() ->
                block.asToolAddition().tool().referencedToolName()?.let(available::add)
        }
    }

    private fun BetaRequestToolRemovalBlock.Tool.referencedToolName(): String? =
        when {
            isReference() -> asReference().name()
            // MCP references are executed server-side, so they don't affect runnable tools.
            else -> null // unknown reference types are ignored for forward compatibility
        }

    private fun BetaRequestToolAdditionBlock.Tool.referencedToolName(): String? =
        when {
            isReference() -> asReference().name()
            // Not every kind of tool definition has a name (e.g. an MCP toolset).
            isDefinition() -> asDefinition().definition().name().getOrNull()
            // MCP references are executed server-side, so they don't affect runnable tools.
            else -> null // unknown reference types are ignored for forward compatibility
        }

    private fun generateToolUseResult(
        toolUse: BetaToolUseBlockParam,
        toolsByName: Map<String, BetaRunnableTool>,
        availableToolNames: Set<String>,
    ): BetaToolResultBlockParam =
        when {
            // Memory tool commands have the same type (`"tool_use"`) as other tool use blocks,
            // with name `"memory"`, unless a runnable tool overrides it or it was removed.
            toolUse.name() == MEMORY_TOOL_NAME &&
                MEMORY_TOOL_NAME !in toolsByName &&
                MEMORY_TOOL_NAME in availableToolNames -> {
                val command =
                    outputTypeFromJson(
                        toJsonString(toolUse._input()),
                        BetaMemoryTool20250818Command::class.java,
                    )
                // Allow an exception if this is not set. `ToolRunnerCreateParams.Builder` should
                // ensure that it is present if the request declared a memory tool. Like a command
                // that does not parse, it fails the loop rather than becoming an error result.
                val handler = params.betaMemoryToolHandler().get()
                // The memory tool's definition has no description.
                runTool(ToolUseSpan.CUSTOM, toolUse, description = null) {
                    generateMemoryToolUseResult(toolUse, command, handler)
                }
            }
            else -> generateGenericToolUseResult(toolUse, toolsByName, availableToolNames)
        }

    private fun generateGenericToolUseResult(
        toolUse: BetaToolUseBlockParam,
        toolsByName: Map<String, BetaRunnableTool>,
        availableToolNames: Set<String>,
    ): BetaToolResultBlockParam {
        // A call to a tool the application did not supply executes nothing, so it has no span.
        val tool =
            toolsByName[toolUse.name()].takeIf { toolUse.name() in availableToolNames }
                ?: return BetaToolResultBlockParam.builder()
                    .toolUseId(toolUse.id())
                    .content("Error: Tool '${toolUse.name()}' not found")
                    .isError(true)
                    .build()
        val kind = if (tool.isFromMcp()) ToolUseSpan.MCP else ToolUseSpan.CUSTOM
        return runTool(kind, toolUse, tool.description()) {
            BetaToolResultBlockParam.builder()
                .toolUseId(toolUse.id())
                .content(tool.run(toolUse._input()))
                .build()
        }
    }

    /**
     * Runs [run], which executes the tool that [toolUse] calls and makes the result to send back,
     * inside the tool's span, of [kind] and a child of the span that is current, which has
     * [description], the description in the tool's definition. The tool's code runs with the tool's
     * span current. A run that throws sends back its error message as an error result.
     */
    private fun runTool(
        kind: ToolUseSpan,
        toolUse: BetaToolUseBlockParam,
        description: String?,
        run: () -> BetaToolResultBlockParam,
    ): BetaToolResultBlockParam {
        val parentOtelContext = Context.current()
        val toolSpan =
            startToolUseSpan(
                clientOptions,
                kind,
                toolUse,
                description,
                requestOptions.openTelemetry().flatMap { it.conversationId() }.getOrNull(),
                parentOtelContext,
            )
        // What the run threw. The result then reports it, and the span tells from it whether the
        // application canceled the run.
        var error: Throwable? = null
        var result: BetaToolResultBlockParam? = null
        try {
            result =
                (toolSpan?.let { parentOtelContext.with(it).makeCurrent() } ?: Scope.noop()).use {
                    try {
                        run()
                    } catch (e: Exception) {
                        error = e
                        BetaToolResultBlockParam.builder()
                            .toolUseId(toolUse.id())
                            .content("Error: ${e.message}")
                            .isError(true)
                            .build()
                    }
                }
            return result
        } catch (e: Throwable) {
            error = e
            throw e
        } finally {
            toolSpan?.let {
                val outcome = toolRunOutcome(result, error)
                endToolUseSpan(clientOptions, it, toolUse, outcome)
            }
        }
    }

    /**
     * Generates a tool use result for [command], the memory tool command that [toolUse] carries, by
     * running it against [handler]. There can be only one memory tool and its name must be
     * `"memory"`.
     */
    private fun generateMemoryToolUseResult(
        toolUse: BetaToolUseBlockParam,
        command: BetaMemoryTool20250818Command,
        handler: BetaMemoryToolHandler,
    ): BetaToolResultBlockParam {
        val memoryToolOutput =
            command.accept(
                object : BetaMemoryTool20250818Command.Visitor<String> {
                    override fun visitView(view: BetaMemoryTool20250818ViewCommand): String =
                        handler.view(view.path(), view.viewRange())

                    override fun visitCreate(create: BetaMemoryTool20250818CreateCommand): String =
                        handler.create(create.path(), create.fileText())

                    override fun visitStrReplace(
                        strReplace: BetaMemoryTool20250818StrReplaceCommand
                    ): String =
                        handler.strReplace(
                            strReplace.path(),
                            strReplace.oldStr(),
                            strReplace.newStr(),
                        )

                    override fun visitInsert(insert: BetaMemoryTool20250818InsertCommand): String =
                        handler.insert(insert.path(), insert.insertLine(), insert.insertText())

                    override fun visitDelete(delete: BetaMemoryTool20250818DeleteCommand): String =
                        handler.delete(delete.path())

                    override fun visitRename(rename: BetaMemoryTool20250818RenameCommand): String =
                        handler.rename(rename.oldPath(), rename.newPath())
                }
            )

        return BetaToolResultBlockParam.builder()
            .toolUseId(toolUse.id())
            .content(memoryToolOutput)
            .build()
    }

    private companion object {
        const val MEMORY_TOOL_NAME = "memory"
    }
}

package com.anthropic.helpers

import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpClient
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpRequestBody
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.Interceptor
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.messages.BetaResumptionDisabled
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ObjectNode
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.function.Predicate

/**
 * An [Interceptor] that resumes a turn that stops at `max_tokens`, the server timeout or
 * `pause_turn`, and returns the output of all its requests as one response.
 *
 * It applies to `create()` and `createStreaming()` on `client.beta().messages()`, unless the
 * request sets `thread`. To turn it off for one call, set `resumption` to a
 * [BetaResumptionDisabled].
 *
 * Other requests, such as `countTokens()` and batches, do not get the `resumption-2026-10-08` beta.
 * If they need it, add it with `addBeta()`.
 *
 * A thread from `client.beta().messages().thread()` resumes its turns within the same limits. A
 * tool runner stops at a turn that reaches them.
 *
 * `maxTokens` and the timeout apply to each request, not to the whole turn. `usage` is the total of
 * the turn. If more than one model served the turn, `usage` covers only the last one, and
 * `usage.iterations` covers them all.
 *
 * A request that reaches the client's timeout fails and is not resumed. For long turns, use
 * `createStreaming()`, which the default timeout does not cut off while events arrive, or raise the
 * timeout to `serverTimeoutMinutes` (60 by default).
 *
 * A turn that cannot be resumed, for example because `maxTokens` is small, is returned as it is,
 * with any block that was cut off in `incompleteContent`. The API also does not resume a cut block
 * if the request has a strict tool, and a tool made from a class is strict.
 *
 * With structured outputs, an answer that is still cut off is not parsed: its text is in the
 * `StructuredMessage`'s `incompleteContent()`, and `content()` has no block for it.
 *
 * Add this interceptor to the client directly. If another interceptor wraps it, a retry starts the
 * whole turn over. The client's other interceptors run for each request, whether you add them
 * before or after this one. An interceptor that edits the request body has to make the same edit
 * each time, or the API rejects the resume. If you add more than one [BetaAutoResumeInterceptor],
 * only the last one applies.
 *
 * Asynchronous streams can deadlock when they resume if you read them on the threads of the
 * client's `completionExecutor` or `dispatcherExecutorService`. Don't read one in a `thenAccept()`
 * callback, with a direct executor, or on a bounded pool that you also use for either of those.
 *
 * This interceptor cannot be combined with [BetaRefusalFallbackInterceptor]. To handle refusals,
 * use the `fallbacks` request param, where it is available. Fallbacks are not tried once a turn
 * resumes. With auto-resume on, a fallback model starts the text again instead of continuing it, so
 * text before a `fallback` block can be repeated after it. To avoid showing it twice, clear the
 * reply's displayed text since the last tool result when that block arrives, and send the history
 * back unchanged.
 *
 * Example:
 * ```java
 * AnthropicClient client = AnthropicOkHttpClient.builder()
 *     .fromEnv()
 *     .addInterceptor(BetaAutoResumeInterceptor.builder().maxResumes(3).build())
 *     .build();
 * ```
 */
class BetaAutoResumeInterceptor
private constructor(
    private val maxResumes: Int?,
    private val shouldResume: Predicate<BetaAutoResumeContext>?,
) : Interceptor {

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BetaAutoResumeInterceptor].
         *
         * At least one of the following fields is required:
         * ```java
         * .maxResumes()
         * .shouldResume()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaAutoResumeInterceptor]. */
    class Builder internal constructor() {

        private var maxResumes: Int? = null
        private var shouldResume: Predicate<BetaAutoResumeContext>? = null

        @JvmSynthetic
        internal fun from(interceptor: BetaAutoResumeInterceptor) = apply {
            maxResumes = interceptor.maxResumes
            shouldResume = interceptor.shouldResume
        }

        /** The most times to resume one turn. Required unless you set [shouldResume]. */
        fun maxResumes(maxResumes: Int) = apply { this.maxResumes = maxResumes }

        /**
         * Decides whether to resume a turn that stopped early. Return `true` to resume it, or
         * `false` to get it as it is. Required unless you set [maxResumes].
         */
        fun shouldResume(shouldResume: Predicate<BetaAutoResumeContext>) = apply {
            this.shouldResume = shouldResume
        }

        /**
         * Returns an immutable instance of [BetaAutoResumeInterceptor].
         *
         * @throws IllegalStateException if neither [maxResumes] nor [shouldResume] is set.
         */
        fun build(): BetaAutoResumeInterceptor {
            check(maxResumes != null || shouldResume != null) {
                "At least one of `maxResumes` and `shouldResume` is required, but neither was set"
            }
            return BetaAutoResumeInterceptor(maxResumes, shouldResume)
        }
    }

    override fun intercept(httpClient: HttpClient): HttpClient =
        object : HttpClient {

            override fun execute(request: HttpRequest, requestOptions: RequestOptions) =
                execute(request, requestOptions) { it }

            override fun <T> execute(
                request: HttpRequest,
                requestOptions: RequestOptions,
                read: (HttpResponse) -> T,
            ): T {
                val (firstRequest, turn) = prepare(request, requestOptions)
                if (turn == null) {
                    return httpClient.execute(firstRequest, requestOptions, read)
                }

                fun send(next: HttpRequest) =
                    httpClient.execute(next, requestOptions, turn::receive)
                fun resume(): HttpResponse = turn.accept(send(turn.nextRequest())) ?: resume()
                var response = send(firstRequest)
                while (true) {
                    turn.finish(response, ::resume)?.let {
                        return read(it)
                    }
                    response = resume()
                }
            }

            override fun executeAsync(request: HttpRequest, requestOptions: RequestOptions) =
                executeAsync(request, requestOptions) { it }

            override fun <T> executeAsync(
                request: HttpRequest,
                requestOptions: RequestOptions,
                read: (HttpResponse) -> T,
            ): CompletableFuture<T> {
                val (firstRequest, turn) = prepare(request, requestOptions)
                if (turn == null) {
                    return httpClient.executeAsync(firstRequest, requestOptions, read)
                }

                fun send(next: HttpRequest) =
                    httpClient.executeAsync(next, requestOptions, turn::receive)
                fun resume(): CompletableFuture<HttpResponse> =
                    send(turn.nextRequest())
                        .thenCompose {
                            turn.accept(it)?.let { CompletableFuture.completedFuture(it) }
                                ?: resume()
                        }
                        // A stream's `close()` waits for its reader, which waits for this future.
                        .also { request.cancellation.runAfterEither(it) { it.cancel(false) } }
                return send(firstRequest)
                    .thenCompose { finishAsync(turn, it, ::resume) }
                    .thenApply(read)
            }

            override fun close() = httpClient.close()
        }

    private fun finishAsync(
        turn: ResumedTurn,
        response: HttpResponse,
        resume: () -> CompletableFuture<HttpResponse>,
    ): CompletableFuture<HttpResponse> {
        val finished =
            turn.finish(response) {
                try {
                    resume().join()
                } catch (e: CompletionException) {
                    throw e.cause ?: e
                }
            } ?: return resume().thenCompose { finishAsync(turn, it, resume) }
        return CompletableFuture.completedFuture(finished)
    }

    private fun prepare(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): Pair<HttpRequest, ResumedTurn?> {
        if (
            request.pathSegments != listOf("v1", "messages") ||
                requestOptions.qualifiers?.get("beta") != "true"
        ) {
            return Pair(request, null)
        }

        val bufferedRequest = request.buffered()
        val body = bufferedRequest.body().get().json(ObjectNode::class.java)
        if (body.hasNonNull("thread") && requestOptions.threadTurn == null) {
            return Pair(bufferedRequest, null)
        }

        if (!body.has("resumption") && !continuesPausedTurn(body.path("messages"))) {
            body.putObject("resumption").put("type", "enabled")
        }
        val firstRequest =
            bufferedRequest
                .withInterceptorHeaders(
                    listOf(AnthropicBeta.RESUMPTION_2026_10_08),
                    StainlessHelperHeaderValue.AUTO_RESUME_MIDDLEWARE,
                )
                .toBuilder()
                .body(HttpRequestBody.ofJson(body))
                .build()
        if (body.path("resumption").path("type").asText() != "enabled") {
            return Pair(firstRequest, null)
        }
        val isStreaming = body.path("stream").asBoolean()
        return Pair(
            firstRequest,
            ResumedTurn(
                bufferedRequest,
                firstRequest,
                isStreaming,
                maxResumes,
                shouldResume,
                requestOptions.threadTurn,
            ),
        )
    }

    /** The API rejects a paused turn that is sent again with `resumption` enabled and no token. */
    private fun continuesPausedTurn(messages: JsonNode): Boolean {
        val lastBlock = messages.lastOrNull()?.path("content")?.lastOrNull()
        val type = lastBlock?.path("type")?.asText().orEmpty()
        val endsInServerTool = type.endsWith("_tool_use") || type.endsWith("_tool_result")
        return messages.isEmpty || endsInServerTool
    }
}

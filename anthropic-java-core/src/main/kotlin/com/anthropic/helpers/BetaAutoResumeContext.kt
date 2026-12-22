package com.anthropic.helpers

import com.anthropic.core.http.HttpRequest
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaStopReason
import java.util.Optional

/**
 * Describes a turn that stopped early, for [BetaAutoResumeInterceptor.Builder.shouldResume] to
 * decide whether to resume it.
 */
class BetaAutoResumeContext
internal constructor(
    /** The turn so far, with its `stopReason` and `usage`. */
    @get:JvmName("message") val message: BetaMessage,
    /** The request that started the turn. */
    @get:JvmName("request") val request: HttpRequest,
    private val requestId: String?,
    /**
     * How many times the turn was resumed after each stop reason. The current stop reason always
     * has a key.
     */
    @get:JvmName("resumesTaken") val resumesTaken: Map<BetaStopReason, Int>,
) {

    /** The `request-id` of the last response. */
    fun requestId(): Optional<String> = Optional.ofNullable(requestId)
}

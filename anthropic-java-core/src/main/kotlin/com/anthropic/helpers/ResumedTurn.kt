package com.anthropic.helpers

import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpRequestBody
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.requestPath
import com.anthropic.core.http.withRequestPath
import com.anthropic.core.jsonMapper
import com.anthropic.core.toImmutable
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaStopReason
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.NullNode
import com.fasterxml.jackson.databind.node.ObjectNode
import java.util.function.Predicate
import kotlin.jvm.optionals.getOrNull

internal class ResumedTurn(
    private val originalRequest: HttpRequest,
    private val firstRequest: HttpRequest,
    private val isStreaming: Boolean,
    private val maxResumes: Int?,
    private val shouldResume: Predicate<BetaAutoResumeContext>?,
    private val threadTurn: Turn?,
) {

    private val jsonMapper = jsonMapper()
    private val content = jsonMapper.createArrayNode()
    private val iterations = jsonMapper.createArrayNode()
    private val usageByModel = mutableMapOf<String, ObjectNode>()
    private val resumesTaken = mutableMapOf<BetaStopReason, Int>()
    private var container: JsonNode = NullNode.instance
    private var token: String? = null

    init {
        threadTurn?.usesResumption = true
    }

    val resumed: Boolean
        get() = token != null

    val completeBlocks: Int
        get() = content.size()

    fun receive(response: HttpResponse): HttpResponse =
        if (isStreaming || response.statusCode() !in 200..299) response
        else response.use { it.buffered().apply { body() } }

    /** Returns `null` if the API rejected the thread and the resume has to be sent again. */
    fun accept(response: HttpResponse): HttpResponse? {
        if (threadTurn == null || response.statusCode() in 200..299) {
            return response
        }

        val buffered = response.buffered()
        val errorBody = errorBodyHandler(jsonMapper).handle(buffered)
        if (!threadTurn.state.recoversFrom(threadTurn, errorBody)) {
            return response.requestPath()?.let(buffered::withRequestPath) ?: buffered
        }
        buffered.close()
        return null
    }

    /** Returns `null` if the turn needs another request. A stream calls [resume] as it is read. */
    fun finish(response: HttpResponse, resume: () -> HttpResponse): HttpResponse? {
        if (response.statusCode() !in 200..299) {
            return response
        }
        if (isStreaming) {
            val stream = ResumedStream(firstRequest, response, this, resume)
            return response.requestPath()?.let(stream::withRequestPath) ?: stream
        }

        val message = response.json(ObjectNode::class.java)
        join(message)
        if (startResume(message, response)) {
            return null
        }
        return if (resumed) response.withJsonBody(message) else response
    }

    /** Rewrites [message] in place as the turn so far. */
    fun join(message: ObjectNode) {
        content.addAll(message.path("content").toList())
        message.set<JsonNode>("content", content)
        threadTurn?.lastResponseId = message.path("id").asText()
        joinMetadata(message)
    }

    /** A final delta can carry usage even when its response never reached message_stop. */
    fun joinMetadata(message: ObjectNode) {
        message.get("container")?.takeUnless { it.isNull }?.let { container = it }

        val usage = message.get("usage") as? ObjectNode ?: jsonMapper.createObjectNode()
        val model = message.path("model").asText()
        val total = usageByModel.getOrPut(model) { jsonMapper.createObjectNode() }
        total.addCounts(usage)
        val added =
            usage.path("iterations").toList().ifEmpty {
                listOf(toMessageIterationUsage(model, usage))
            }
        var entryModel = model
        for (entry in added.asReversed()) {
            val type = entry.path("type").asText()
            when {
                type != "message" && type != "fallback_message" -> {}
                entry.hasNonNull("model") -> entryModel = entry.path("model").asText()
                type == "message" -> (entry as? ObjectNode)?.put("model", entryModel)
            }
        }
        iterations.addAll(added)

        message.set<JsonNode>("container", container)
        message.set<JsonNode>("usage", total.deepCopy().set("iterations", iterations))
    }

    fun startResume(joined: ObjectNode, response: HttpResponse): Boolean {
        val nextToken = resumptionToken(joined.path("stop_details")) ?: return false
        if (maxResumes != null && resumesTaken.values.sum() >= maxResumes) {
            return false
        }

        val message = jsonMapper.treeToValue(joined, BetaMessage::class.java)
        val stopReason = BetaStopReason.of(joined.path("stop_reason").asText())
        val taken = resumesTaken.getOrPut(stopReason) { 0 }
        val context =
            BetaAutoResumeContext(
                message,
                originalRequest,
                response.requestId().getOrNull(),
                resumesTaken.toImmutable(),
            )
        if (shouldResume?.test(context) == false) {
            return false
        }

        resumesTaken[stopReason] = taken + 1
        token = nextToken
        threadTurn?.state?.recordStop(threadTurn, message)
        return true
    }

    fun nextRequest(): HttpRequest {
        val body =
            if (threadTurn == null) resumedBody()
            else jsonMapper.valueToTree(threadTurn.state.plan(threadTurn)._body())
        (body.get("resumption") as? ObjectNode)?.put("token", token)
        if (isStreaming) {
            body.put("stream", true)
        }
        return firstRequest.toBuilder().body(HttpRequestBody.ofJson(body)).build()
    }

    private fun resumedBody(): ObjectNode {
        val body = firstRequest.body().get().json(ObjectNode::class.java)
        if (!content.isEmpty) {
            val messages = body.withArray("messages")
            val last =
                messages.lastOrNull()?.takeIf { it.path("role").asText() == "assistant" }
                    as ObjectNode? ?: messages.addObject().put("role", "assistant")
            last.set<JsonNode>("content", toBlocks(last.path("content")).addAll(content))
        }
        if (!container.isNull) {
            val id = container.get("id")
            (body.get("container") as? ObjectNode)?.set<JsonNode>("id", id)
                ?: body.set<JsonNode>("container", id)
        }
        return body
    }

    private fun toBlocks(content: JsonNode) =
        jsonMapper.createArrayNode().apply {
            if (!content.isTextual) addAll(content.toList())
            else if (content.asText().isNotEmpty())
                addObject().put("type", "text").put("text", content.asText())
        }

    private fun ObjectNode.addCounts(usage: ObjectNode) {
        usage.fields().forEach { (name, value) ->
            val total = get(name)
            when {
                value is ObjectNode -> (total as? ObjectNode ?: putObject(name)).addCounts(value)
                value.isIntegralNumber -> put(name, (total?.asLong() ?: 0L) + value.asLong())
                total == null || !value.isNull -> set<JsonNode>(name, value)
            }
        }
    }
}

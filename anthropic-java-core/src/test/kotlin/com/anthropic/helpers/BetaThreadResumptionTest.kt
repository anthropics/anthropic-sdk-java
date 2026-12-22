package com.anthropic.helpers

import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.core.http.Interceptor
import com.anthropic.core.http.StreamResponse
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.NotFoundException
import com.anthropic.helpers.BetaMessageThreadTest.Companion.json
import com.anthropic.helpers.BetaMessageThreadTest.Companion.marked
import com.anthropic.helpers.BetaMessageThreadTest.Companion.threadError
import com.anthropic.helpers.BetaMessageThreadTest.Companion.tool
import com.anthropic.helpers.BetaMessageThreadTest.Companion.user
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.messages.BetaBillTo
import com.anthropic.models.beta.messages.BetaBillingPolicy
import com.anthropic.models.beta.messages.BetaContainerParams
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaMessageParam
import com.anthropic.models.beta.messages.BetaRawMessageStreamEvent
import com.anthropic.models.beta.messages.BetaRequestMcpServerUrlDefinition
import com.anthropic.models.beta.messages.BetaResumptionEnabled
import com.anthropic.models.beta.messages.BetaSkillParams
import com.anthropic.models.beta.messages.BetaToolResultBlockParam
import com.anthropic.models.beta.messages.MessageCreateParams
import com.anthropic.models.beta.messages.ThreadCreateParams
import com.anthropic.models.beta.messages.ThreadSendParams
import com.anthropic.models.beta.messages.ToolRunnerCreateParams
import com.fasterxml.jackson.databind.node.ObjectNode
import java.util.Optional
import java.util.function.Consumer
import kotlin.reflect.full.primaryConstructor
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.api.parallel.Resources
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.EnumSource
import org.junit.jupiter.params.provider.NullSource
import org.junit.jupiter.params.provider.ValueSource

internal class BetaThreadResumptionTest {

    @Test
    fun `an empty send after a pause with no token keeps the betas`() {
        val http = FakeHttpClient(pause(null), done())
        val thread = thread(http)

        thread.send { it.addUserMessage("hi").addBeta(RESUMPTION_BETA).resumption(ENABLED) }
        thread.send()

        assertThat(http.header("anthropic-beta")).allMatch { RESUMPTION_BETA in it }
    }

    @Test
    fun `an empty send stays in the container of the turn`() {
        val http =
            FakeHttpClient(
                timeout("T1").copy(container = container("c1")),
                timeout("T2"),
                pause(null),
                done(),
            )
        val thread = thread(http, autoResume(0))

        thread.send("hi")
        repeat(3) { thread.send() }

        assertThat(http.jsonBodies.map { it["container"]?.asText() })
            .containsExactly(null, "c1", "c1", "c1")
    }

    @ParameterizedTest
    @EnumSource(LaterCall::class)
    fun `credentials last for one turn`(laterCall: LaterCall) {
        val http = FakeHttpClient(timeout("T1"), timeout("T2"), done(), done())
        val thread = thread(http, autoResume(1))
        thread.send { it.addUserMessage("hi").credentials("alice") }

        laterCall.resume(thread)
        thread.send("next")

        assertThat(http.credentials).containsOnly(listOf("alice", "alice", "alice", ""))
    }

    @ParameterizedTest
    @EnumSource(LaterCall::class)
    fun `a later call or update replaces the credentials of the stop`(laterCall: LaterCall) {
        val http = FakeHttpClient(timeout("T1"), timeout("T2"), done())
        val thread = thread(http)
        thread.send { it.addUserMessage("hi").credentials("alice") }

        thread.send { it.credentials("bob") }
        thread.update { it.credentials("carol") }
        laterCall.resume(thread)

        assertThat(http.credentials).containsOnly(listOf("alice", "bob", "carol"))
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun `an update during a run replaces the credentials of the stop`(retries: Boolean) {
        val http = FakeHttpClient(timeout("T1"), pause("P1"), done())
        val thread = thread(http)
        thread.send { it.addUserMessage("hi").credentials("alice") }
        val runner = thread.toolRunner()
        val replies = runner.iterator()
        replies.next()

        thread.update { it.credentials("bob") }
        if (retries) runner.setNextParams(runner.params())
        replies.next()

        assertThat(http.credentials).containsOnly(listOf("alice", "alice", "bob"))
    }

    @ParameterizedTest
    @EnumSource(LaterCall::class)
    fun `credentials updated during a run apply from the next call`(laterCall: LaterCall) {
        val http = FakeHttpClient(pause("P1"), Reply("tool_use", listOf(A)), timeout("T1"), done())
        val thread = thread(http) { addUserMessage("hi") }
        val replies = thread.toolRunner().iterator()
        replies.next()

        thread.update { it.credentials("alice").maxTokens(9) }
        replies.forEach {}
        laterCall.resume(thread)

        assertThat(http.credentials).containsOnly(listOf("", "", "", "alice"))
        assertThat(http.jsonBodies.map { it["max_tokens"].asInt() }).containsOnly(8000)
    }

    @Test
    fun `an update during a turn keeps the credentials that it read then`() {
        val http = FakeHttpClient(pause(null), done())
        val thread = thread(http)
        var user = "bob"

        thread
            .sendStreaming { it.addUserMessage("hi").credentials("alice") }
            .use { response ->
                thread.update { it.credentials(user) }
                user = "carol"
                response.stream().forEach {}
            }
        thread.send()

        assertThat(http.credentials).containsOnly(listOf("alice", "bob"))
    }

    @Test
    fun `a resume adds to the beta header of the stop`() {
        val http = FakeHttpClient(timeout("T1"), timeout("T2"), timeout("T3"), done())
        val thread = thread(http)
        thread.send { it.addUserMessage("hi").putAdditionalHeader("anthropic-beta", "a") }

        thread.toolRunnerWith { putAdditionalHeader("anthropic-beta", "b") }.forEach {}
        repeat(2) { thread.send { it.putAdditionalHeader("anthropic-beta", "c") } }

        assertThat(http.header("anthropic-beta").last().split(",")).containsOnlyOnce("a", "b", "c")
    }

    @Test
    fun `an empty send after a pause with no token leaves out the fallback credit token`() {
        val http = FakeHttpClient(pause(null), done())
        val thread = thread(http)
        thread.send { it.addUserMessage("hi").fallbackCreditToken("credit") }

        thread.send()

        assertThat(http.jsonBodies.map { it.has("fallback_credit_token") })
            .containsExactly(true, false)
    }

    @Test
    fun `a resume does not add the stop sequences of the stop again`() {
        val http = FakeHttpClient(pause("P1"), pause("P2"), pause(null), done())
        val thread = thread(http) { addUserMessage("hi") }

        repeat(2) { thread.send { it.addStopSequence("S") } }
        thread.update { it.addStopSequence("S") }
        thread.send()
        thread.send { it.addStopSequence("T") }

        assertThat(
                http.jsonBodies.map { body -> body["stop_sequences"].joinToString { it.asText() } }
            )
            .containsExactly("S", "S", "S", "S, T")
    }

    @Test
    fun `the fields that carry over to a resume are up to date`() {
        val known =
            """
            additionalHeaders additionalProperties additionalQueryParams betas billingPolicy body
            cacheControl compaction container contextManagement diagnostics fallbackCreditToken
            fallbacks inferenceGeo maxTokens mcpServers messages metadata model outputConfig
            outputFormat resumption runnableTools serverTimeoutMinutes serviceTier speed
            stopSequences system thinking thread toolChoice tools userProfileId workspaceId
            """

        val fields =
            listOf(MessageCreateParams::class, MessageCreateParams.Body::class)
                .flatMap { it.primaryConstructor!!.parameters }
                .map { it.name }

        assertThat(fields)
            .describedAs(
                "May a resume send the new field again? If so, add it to `stoppedRequest`, and " +
                    "to `editedStop` if it is a list that holds credentials"
            )
            .hasSameElementsAs(known.trim().split(Regex("\\s+")))
    }

    @Test
    fun `a new tool runner with its own credentials keeps the other fields of the stop`() {
        val http =
            FakeHttpClient(timeout("T1"), pause("P1").copy(container = container("c1")), done())
        val thread = thread(http)
        thread.send { it.addUserMessage("hi").model("other").userProfileId("alice") }

        thread.toolRunnerWith { userProfileId("bob") }.forEach {}

        assertThat(http.header("anthropic-user-profile-id")).containsExactly("alice", "bob", "bob")
        assertThat(http.jsonBodies.map { it["model"].asText() }).containsOnly("other")
    }

    @Test
    fun `a new tool runner replaces only the fields of the stop that it changes`() {
        val http = FakeHttpClient(timeout("T1"), done())
        val thread = thread(http) { addBeta("removed") }
        thread.send { it.addUserMessage("hi").model("other").maxTokens(7).addBeta(RESUMPTION_BETA) }

        thread.toolRunnerWith { maxTokens(9).betas(listOf(AnthropicBeta.of("added"))) }.forEach {}

        assertThat(http.header("anthropic-beta")[1])
            .isEqualTo("added,$RESUMPTION_BETA,${AnthropicBeta.MESSAGE_THREADS_2026_08_12}")
        assertThat(http.jsonBodies[1]["model"].asText()).isEqualTo("other")
        assertThat(http.jsonBodies[1]["max_tokens"].asInt()).isEqualTo(9)
    }

    @ParameterizedTest
    @EnumSource(LaterCall::class)
    fun `an update during a turn applies from the next call`(laterCall: LaterCall) {
        val http = FakeHttpClient(timeout("T1"), timeout("T2"), done())
        val thread = thread(http, autoResume(1))

        thread
            .sendStreaming { it.addUserMessage("hi").model("other").maxTokens(9) }
            .use { response ->
                thread.update { it.maxTokens(8000) }
                response.stream().forEach {}
            }
        laterCall.resume(thread)

        assertThat(http.jsonBodies.map { it["max_tokens"].asInt() }).containsExactly(9, 9, 8000)
        assertThat(http.jsonBodies[2]["model"].asText()).isEqualTo("other")
    }

    @ParameterizedTest
    @EnumSource(LaterCall::class)
    fun `an update applies after the stream of a resume was left`(laterCall: LaterCall) {
        val http = FakeHttpClient(timeout("T1"), done(), done())
        val thread = thread(http)
        thread.send { it.addUserMessage("hi").maxTokens(9) }
        thread.sendStreaming().leaveEarly()

        thread.update { it.maxTokens(8000) }
        laterCall.resume(thread)

        assertThat(http.jsonBodies.map { it["max_tokens"].asInt() }).containsExactly(9, 9, 8000)
    }

    @Test
    fun `next params that go back to the fields of the thread apply to a resume`() {
        val http = FakeHttpClient(pause("P1"), done())
        val runner = thread(http) { addUserMessage("hi") }.toolRunnerWith { maxTokens(9) }
        val replies = runner.iterator()
        val paused = replies.next()

        runner.setNextParams(runner.params().toBuilder().addMessage(paused).maxTokens(8000).build())
        replies.next()

        assertThat(http.jsonBodies.map { it["max_tokens"].asInt() }).containsExactly(9, 8000)
        assertThat(http.jsonBodies[1]["resumption"]["token"].asText()).isEqualTo("P1")
    }

    @ParameterizedTest
    @EnumSource(LaterCall::class)
    fun `a resume keeps only a container id that was named after the stop`(laterCall: LaterCall) {
        val stop = timeout("T").copy(container = container("c1"))
        val http = FakeHttpClient(stop, stop, stop, stop, done())
        val thread = thread(http) { container("earlier") }
        thread.send("hi")

        laterCall.resume(thread)
        thread.send { it.container("passed") }
        thread.update { it.container("updated") }
        laterCall.resume(thread)
        thread.send { it.container(Optional.empty()) }

        assertThat(http.jsonBodies.map { it["container"].asText() })
            .containsExactly("earlier", "c1", "passed", "updated", "c1")
    }

    @ParameterizedTest
    @EnumSource(LaterCall::class)
    fun `an update that only names the container keeps its skills`(laterCall: LaterCall) {
        val stop = timeout("T").copy(container = container("c1"))
        val http = FakeHttpClient(stop, stop, stop, done())
        val thread = thread(http)
        thread.send { it.addUserMessage("hi").container(withSkill("pdf").build()) }

        thread.update { it.container("c1") }
        laterCall.resume(thread)
        thread.update { it.container(BetaContainerParams.builder().id("c1").build()) }
        laterCall.resume(thread)
        thread.update { it.container(withSkill("xlsx").id("c1").build()) }
        laterCall.resume(thread)

        assertThat(http.jsonBodies.map { it.at("/container/skills/0/skill_id").asText() })
            .containsExactly("pdf", "pdf", "pdf", "xlsx")
    }

    @Test
    fun `a tool runner that names no container keeps the skills of the stop`() {
        val http = FakeHttpClient(timeout("T").copy(container = container("c1")), done())
        val thread = thread(http)
        thread.send { it.addUserMessage("hi").container(withSkill("pdf").build()) }

        thread.toolRunnerWith { container(JsonMissing.of()) }.forEach {}

        assertThat(http.jsonBodies[1].at("/container/skills/0/skill_id").asText()).isEqualTo("pdf")
        assertThat(http.jsonBodies[1].at("/container/id").asText()).isEqualTo("c1")
    }

    @Test
    fun `a tool runner with its own fields keeps them and an updated container on a repeat`() {
        val http = FakeHttpClient(timeout("T").copy(container = container("c1")), done(), done())
        val thread = thread(http)
        thread.send("hi")
        thread.update { it.container("updated") }
        val runner = thread.toolRunnerWith { maxTokens(9) }
        val replies = runner.iterator()
        replies.next()

        runner.setNextParams(runner.params())
        replies.next()

        assertThat(http.jsonBodies.map { it["max_tokens"].asInt() }).containsExactly(8000, 9, 9)
        assertThat(http.jsonBodies.drop(1).map { it["container"].asText() }).containsOnly("updated")
    }

    @ParameterizedTest
    @CsvSource("false,mine,mine", "true,mine,mine", "false,earlier,c1", "true,earlier,c1")
    fun `a resume keeps only a container id that the next params change`(
        threads: Boolean,
        next: String,
        expected: String,
    ) {
        val http = FakeHttpClient(pause("P1").copy(container = container("c1")), done())
        val runner = runner(http, threads) { container("earlier") }
        val replies = runner.iterator()
        val paused = replies.next()

        runner.setNextParams(
            runner.params().toBuilder().addMessage(paused).maxTokens(9).container(next).build()
        )
        replies.next()

        assertThat(http.jsonBodies[1]["container"].asText()).isEqualTo(expected)
    }

    @ParameterizedTest
    @EnumSource(Caller::class)
    fun `an empty send goes on after the limit`(caller: Caller) {
        val http =
            FakeHttpClient(
                timeout("T1"),
                timeout("T2", text("b")),
                timeout("T3", text("c")),
                done(),
            )
        val thread = caller.testThread(http, autoResume(1))

        val first = thread.send { it.addUserMessage("hi").maxTokens(9) }
        val second = thread.send {}

        assertThat(tokenOf(first)).isEqualTo("T2")
        assertThat(dump(second.content())).containsExactly(text("c"), text("end"))
        assertThat(http.jsonBodies.map { it["max_tokens"].asInt() }).containsOnly(9)
        assertThat(http.jsonBodies.map { it["thread"]["previous_message_id"]?.asText() })
            .containsExactly(null, "m1", "m2", "m3")
        assertThat(http.jsonBodies.drop(1)).allMatch { it["messages"].isEmpty }
    }

    @ParameterizedTest
    @EnumSource(Caller::class)
    fun `a call starts over after an automatic resume failed`(caller: Caller) {
        val stop = timeout("T1", A, B).copy(cut = 5, container = container("c1"))
        val http = FakeHttpClient(stop, 401 to "{}", done())
        val thread = caller.testThread(http, autoResume())

        val error =
            assertThrows<AnthropicException> {
                thread.send { it.addUserMessage("hi").system("other").addTool(tool("read")) }
            }
        assertThat(thread.messages()).hasSize(if (caller.isStreaming) 2 else 0)
        thread.send { if (!caller.isStreaming) it.addUserMessage("hi") }

        assertThat(error).hasMessageContaining("path: /v1/messages")
        assertThat(http.jsonBodies[2]).isEqualTo(http.jsonBodies[0].put("container", "c1"))
    }

    @Test
    fun `a call starts over after an automatic resume failed in a streaming tool runner`() {
        val http = FakeHttpClient(timeout("T1"), 400 to "{}", done())
        val thread = thread(http, autoResume()) { addUserMessage("hi") }

        assertThrows<AnthropicException> {
            thread.toolRunner().streaming().forEach { it.stream().forEach {} }
        }
        thread.sendStreaming().accumulated()

        assertThat(http.jsonBodies[2]).isEqualTo(http.jsonBodies[0])
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun `the thread's token goes only with the retry after a failed resume`(streams: Boolean) {
        val http =
            FakeHttpClient(timeout("T1"), 400 to "{}", done(), done(), done(), done(), done())
        val thread = thread(http, autoResume()) { addUserMessage("hi").resumption(WITH_TOKEN) }
        assertThrows<AnthropicException> {
            if (streams) thread.sendStreaming().accumulated() else thread.send()
        }

        thread.fork().toolRunner().forEach {}
        http.client().beta().messages().thread(thread.params()).send()
        thread.fork().send("next")
        thread.fork().toolRunnerWith { addUserMessage("next") }.forEach {}
        thread.toolRunner().also { thread.append(BetaMessageParam.ofUser("next")) }.forEach {}

        assertThat(http.jsonBodies.map { it["resumption"]["token"]?.asText() })
            .containsExactly("T", "T1", "T", "T".takeUnless { streams }, null, null, null)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun `a tool change goes without a partial reply if resumption was on`(autoResumes: Boolean) {
        val http = FakeHttpClient(done(), done())
        val thread =
            if (autoResumes) thread(http, autoResume()) else thread(http) { resumption(ENABLED) }
        thread.sendStreaming("hi").leaveEarly()

        thread.toolRunner().apply { removeTool("write") }.forEach {}

        assertThat(http.jsonBodies[1]["messages"].map { it["role"].asText() })
            .containsExactly("user", "system")
    }

    @Test
    fun `a thread lost in a failed resume and again after it continues unthreaded`() {
        val lost = 404 to threadError("thread_not_found")
        val http = FakeHttpClient(timeout("T1"), lost, 400 to "{}", done(), lost, done())
        val behavior = ThreadCreateParams.UnsupportedRequestBehavior.CONTINUE_UNTHREADED
        val thread = thread(http, autoResume()) { unsupportedRequestBehavior(behavior) }

        assertThrows<AnthropicException> { thread.send("hi") }
        repeat(2) { thread.send("hi") }

        assertThat(http.jsonBodies[5].has("thread")).isFalse()
    }

    @Test
    fun `an update during a resume that fails applies to the stop before the call`() {
        lateinit var thread: BetaMessageThread
        val failure = {
            thread.update { it.maxTokens(9) }
            400 to "{}"
        }
        val http = FakeHttpClient(timeout("T1"), timeout("T2"), timeout("T3"), failure, done())
        thread = thread(http, autoResume(1))
        thread.send("hi")

        assertThrows<AnthropicException> { thread.send("next") }
        thread.send()

        assertThat(http.jsonBodies[4]["resumption"]["token"].asText()).isEqualTo("T2")
        assertThat(http.jsonBodies[4]["max_tokens"].asInt()).isEqualTo(9)
    }

    @ParameterizedTest
    @EnumSource(Caller::class)
    fun `a resume whose thread is lost starts a new one`(caller: Caller) {
        val http = FakeHttpClient(timeout("T1"), 404 to threadError("thread_not_found"), done())

        caller.testThread(http, autoResume()).send { it.addUserMessage("hi") }

        assertThat(http.jsonBodies[2]["messages"]).containsExactly(HI, assistant(text("a")))
        assertThat(http.jsonBodies[2]["resumption"]["token"].asText()).isEqualTo("T1")
        assertThat(http.issued[1].closed.get()).isTrue()
    }

    @ParameterizedTest
    @EnumSource(Caller::class)
    fun `an exception from shouldResume ends the turn`(caller: Caller) {
        val http = FakeHttpClient(done(), timeout("T1"), done())
        val lost =
            NotFoundException.builder()
                .headers(Headers.builder().build())
                .body(JsonValue.fromJsonNode(json(threadError("thread_not_found"))))
                .build()
        val interceptor = BetaAutoResumeInterceptor.builder().shouldResume { throw lost }.build()
        val thread = caller.testThread(http, interceptor)
        thread.send { it.addUserMessage("a") }

        assertThrows<NotFoundException> { thread.send { it.addUserMessage("b") } }

        assertThat(http.requests).hasSize(2)
    }

    @Test
    fun `a resume that sends the whole history keeps the cache breakpoints of its turn`() {
        val http = FakeHttpClient(done(), timeout("T1"), done())
        val thread = thread(http, autoResume(0))

        repeat(2) { thread.send(marked("hi")) }
        thread.fork().send()

        assertThat(http.jsonBodies[2]["messages"].map { it["content"][0].has("cache_control") })
            .containsExactly(false, false, true, false)
    }

    @Test
    fun `leaving the stream of a resume keeps the text so far`() {
        val http = FakeHttpClient(timeout("T1"), done(text("b"), text("c")), done())
        val thread = thread(http, autoResume())

        thread.sendStreaming("hi").use { stream ->
            stream.stream().anyMatch { event ->
                event.contentBlockDelta().filter { it.delta().asText().text() == "b" }.isPresent
            }
        }
        thread.send("hi")

        assertThat(http.jsonBodies[2]["messages"])
            .containsExactly(HI, assistant(text("a"), text("b")), HI)
        assertThat(http.jsonBodies[2]["resumption"].has("token")).isFalse()
    }

    @Test
    fun `closing only the Stream of a turn closes its response`() {
        val http = FakeHttpClient(done())
        val response = thread(http).sendStreaming("hi")

        response.stream().use { it.findFirst() }

        assertThat(http.issued.single().closed.get()).isTrue()
    }

    @Test
    fun `a message after a stream that was left early goes without the token`() {
        val http = FakeHttpClient(done(), done(), done())
        val thread = thread(http) { addUserMessage("hi").resumption(WITH_TOKEN) }

        repeat(2) { thread.sendStreaming().leaveEarly() }
        thread.send("next")

        assertThat(http.jsonBodies.map { it["resumption"].has("token") })
            .containsExactly(true, true, false)
    }

    @Test
    fun `a stream that was left early does not drop the token of a later turn`() {
        val http = FakeHttpClient(done(), done(), done())
        val thread = thread(http)
        thread.sendStreaming("a").leaveEarly()
        thread.send("b")

        thread.update { it.resumption(WITH_TOKEN) }
        thread.send("c")

        assertThat(http.jsonBodies[2]["resumption"].has("token")).isTrue()
    }

    @Test
    fun `a stream that was left early does not drop a token that was set since it began`() {
        val http = FakeHttpClient(done(), done())
        val thread = thread(http)
        val stream = thread.sendStreaming("a")

        thread.update { it.resumption(WITH_TOKEN) }
        stream.leaveEarly()
        thread.send("b")

        assertThat(http.jsonBodies[1]["resumption"].has("token")).isTrue()
    }

    @Test
    fun `resumes a thread that enables resumption as raw JSON`() {
        val http = FakeHttpClient(timeout("T1"), done())

        thread(http, autoResume()) { resumption(JsonValue.from(mapOf("type" to "enabled"))) }
            .send("hi")

        assertThat(http.jsonBodies[1]["resumption"]["token"]?.asText()).isEqualTo("T1")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun `the tool runner resumes with a container given as raw JSON`(threads: Boolean) {
        val http = FakeHttpClient(pause("P1").copy(container = container("c1")), done())

        runner(http, threads) { container(JsonValue.from("c1")) }.forEach {}

        assertThat(http.jsonBodies[1]["container"].asText()).isEqualTo("c1")
        assertThat(http.jsonBodies[1]["resumption"]["token"].asText()).isEqualTo("P1")
    }

    @Test
    fun `a tool runner without a thread resends a pause with no token`() {
        val http = FakeHttpClient(pause(null), done())

        runner(http, threads = false) { resumption(ENABLED) }.forEach {}

        assertThat(http.jsonBodies.map { it["resumption"]["type"].asText() })
            .containsExactly("enabled", "disabled")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun `the tool runner answers the calls of a turn that was given a token`(threads: Boolean) {
        val http = FakeHttpClient(Reply("tool_use", listOf(B)), done())

        runner(http, threads) {
                addMessage(jsonMapper().treeToValue(assistant(A), BetaMessageParam::class.java))
                resumption(WITH_TOKEN)
            }
            .forEach {}

        assertThat(http.answeredCalls).containsExactly("a", "b")
        assertThat(http.jsonBodies[1]["resumption"].has("token")).isFalse()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun `the tool runner answers the calls from before and after a resume`(threads: Boolean) {
        val http =
            FakeHttpClient(
                timeout("T1", A, B).copy(cut = 5),
                Reply("tool_use", listOf(B), replayed = 5),
                done(),
            )

        runner(http, threads, autoResume()).forEach {}

        assertThat(http.answeredCalls).containsExactly("a", "b")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun `a retry of a resume sends the token and answers the earlier calls`(threads: Boolean) {
        val http =
            FakeHttpClient(timeout("T1", A), timeout("T2"), Reply("tool_use", listOf(B)), done())
        val runner = runner(http, threads)
        val replies = runner.iterator()
        val stopped = replies.next()
        runner.setNextParams(runner.params().toBuilder().addMessage(stopped).build())
        replies.next()

        runner.setNextParams(runner.params())
        replies.forEach {}

        assertThat(http.jsonBodies[2].at("/resumption/token").asText()).isEqualTo("T1")
        assertThat(http.answeredCalls).containsExactly("a", "b")
    }

    @Test
    fun `tool changes and compaction wait for the turn that the next params resume`() {
        val http = FakeHttpClient(timeout("T1"), done())
        val runner = runner(http, threads = true)
        val replies = runner.iterator()
        val stopped = replies.next()
        runner.removeTool("read")
        runner.compactBeforeNextTurn()

        runner.setNextParams(runner.params().toBuilder().addMessage(stopped).build())
        replies.next()

        assertThat(http.jsonBodies[1].at("/resumption/token").asText()).isEqualTo("T1")
        assertThat(http.jsonBodies[1]["messages"]).isEmpty()
    }

    @Test
    fun `a tool runner without a thread stops at a pause that was not resumed`() {
        val http = FakeHttpClient(pause("P1"), pause("P2"), done())

        runner(http, threads = false, autoResume(1)).forEach {}

        assertThat(http.requests).hasSize(2)
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = ["T1"])
    fun `tool changes wait for the turn that a new tool runner resumes`(token: String?) {
        val http = FakeHttpClient(pause(token), Reply("tool_use", listOf(A)), done())
        val thread = thread(http, autoResume(0))
        thread.send("hi")

        thread.toolRunner().apply { removeTool("write") }.forEach {}

        assertThat(http.jsonBodies[1]["messages"]).isEmpty()
        assertThat(http.jsonBodies[1]["resumption"]["token"]?.asText()).isEqualTo(token)
        assertThat(http.jsonBodies[2]["messages"].last()["role"].asText()).isEqualTo("system")
    }

    @Test
    fun `a new tool runner resumes with the fields of the stopped request`() {
        val http =
            FakeHttpClient(
                timeout("T1"),
                pause(null),
                pause(null),
                Reply("tool_use", listOf(A)),
                done(),
            )
        val thread = thread(http)
        thread.send {
            it.addUserMessage("hi").maxTokens(9).addBeta(RESUMPTION_BETA).resumption(ENABLED)
            it.credentials("alice")
        }

        thread.toolRunner().forEach {}

        assertThat(http.header("anthropic-beta").map { RESUMPTION_BETA in it })
            .containsExactly(true, true, true, true, false)
        assertThat(http.jsonBodies.map { it["max_tokens"].asInt() })
            .containsExactly(9, 9, 9, 9, 8000)
        assertThat(http.credentials).containsOnly(listOf("alice", "alice", "alice", "alice", ""))
    }

    @Test
    @ResourceLock(Resources.SYSTEM_ERR)
    fun `a new tool runner resumes before it compacts after a resume was left`() {
        val http = FakeHttpClient(timeout("T1"), done(), done(), done())
        val thread = thread(http, autoResume(0))
        thread.send("hi")
        thread.sendStreaming().leaveEarly()

        thread.toolRunner().apply { compactBeforeNextTurn() }.forEach {}

        assertThat(http.jsonBodies.map { it.path("resumption")["token"]?.asText() })
            .containsExactly(null, "T1", "T1", null)
    }

    @Test
    fun `a new tool runner that resumes no turn keeps a partial reply before a tool change`() {
        val http = FakeHttpClient(done(), done())
        val thread = thread(http)
        thread.sendStreaming("hi").leaveEarly()

        thread.toolRunner().apply { removeTool("write") }.forEach {}

        assertThat(http.jsonBodies[1]["messages"].map { it["role"].asText() })
            .containsExactly("user", "assistant", "system")
    }

    @Test
    @ResourceLock(Resources.SYSTEM_ERR)
    fun `a new tool runner compacts first after a compaction stop`() {
        val http = FakeHttpClient(done().copy(stop = "compaction"), done(), done())
        val thread = thread(http)
        thread.send("hi")

        thread.toolRunner().apply { compactBeforeNextTurn() }.forEach {}

        assertThat(http.jsonBodies.map { it.has("compaction") }).containsExactly(false, true, false)
    }

    @Test
    @ResourceLock(Resources.SYSTEM_ERR)
    fun `the compaction after the last turn does not send the token again`() {
        val http = FakeHttpClient(done(), done())
        val runner = thread(http) { addUserMessage("hi").resumption(WITH_TOKEN) }.toolRunner()

        runner.forEach { runner.compactBeforeNextTurn() }

        assertThat(http.jsonBodies.map { it["resumption"].has("token") })
            .containsExactly(true, false)
    }

    @Test
    @ResourceLock(Resources.SYSTEM_ERR)
    fun `a call from before a resume that was not run skips the compaction`() {
        val http = FakeHttpClient(timeout("T1", A), timeout("T2"), done())
        val thread = thread(http, autoResume(0))
        thread.send("hi")
        val runner = thread.toolRunner()

        runner.forEach { runner.compactBeforeNextTurn() }

        assertThat(http.requests).hasSize(2)
    }

    @ParameterizedTest
    @CsvSource(
        "false,thinking,1",
        "true,server_tool_use,1",
        "true,mcp_tool_result,1",
        "true,text,2",
    )
    @ResourceLock(Resources.SYSTEM_ERR)
    fun `a turn cut after thinking or a server tool skips the compaction`(
        threads: Boolean,
        type: String,
        requests: Int,
    ) {
        val block = node("""{"type": "$type", "name": "web_search", "input": {}, "content": ""}""")
        val http = FakeHttpClient(timeout("T1", block, text("cut")).copy(cut = 1), done())
        val runner = runner(http, threads)

        runner.forEach { runner.compactBeforeNextTurn() }

        assertThat(http.requests).hasSize(requests)
    }

    enum class LaterCall(val resume: (BetaMessageThread) -> Unit) {
        SEND({ it.send() }),
        FORK({ it.fork().send() }),
        TOOL_RUNNER({ it.toolRunner().forEach {} }),
    }

    private companion object {

        fun mcpServer(token: String): BetaRequestMcpServerUrlDefinition =
            BetaRequestMcpServerUrlDefinition.builder()
                .name("docs")
                .url("https://example.com/mcp")
                .authorizationToken(token)
                .build()

        fun withSkill(id: String): BetaContainerParams.Builder =
            BetaContainerParams.builder()
                .addSkill(
                    BetaSkillParams.builder()
                        .skillId(id)
                        .type(BetaSkillParams.Type.ANTHROPIC)
                        .build()
                )

        fun ThreadSendParams.Builder.credentials(user: String): ThreadSendParams.Builder =
            addMcpServer(mcpServer(user))
                .userProfileId(user)
                .billingPolicy(BetaBillingPolicy.builder().billTo(BetaBillTo.of(user)).build())
                .workspaceId(user)
                .putAdditionalHeader("x-user", user)
                .putAdditionalQueryParam("user", user)
                .putAdditionalBodyProperty("user", JsonValue.from(user))

        val FakeHttpClient.credentials: List<List<String>>
            get() =
                listOf(
                    jsonBodies.map { it.findValuesAsText("authorization_token").joinToString() },
                    header("anthropic-user-profile-id"),
                    jsonBodies.map { it.at("/billing_policy/bill_to").asText() },
                    header("anthropic-workspace-id"),
                    header("x-user"),
                    requests.map { it.queryParams.values("user").joinToString() },
                    jsonBodies.map { it.path("user").asText() },
                )

        fun BetaMessageThread.toolRunnerWith(
            params: MessageCreateParams.Builder.() -> Unit
        ): BetaToolRunner = toolRunner {
            it.initialMessageParams(
                it.build().initialMessageParams.toBuilder().apply(params).build()
            )
        }

        fun thread(
            http: FakeHttpClient,
            vararg interceptors: Interceptor,
            params: ThreadCreateParams.Builder.() -> Unit = {},
        ): BetaMessageThread =
            http.client(*interceptors).beta().messages().thread(threadParams(params))

        fun threadParams(params: ThreadCreateParams.Builder.() -> Unit = {}): ThreadCreateParams =
            ThreadCreateParams.builder().model("m").maxTokens(8000).apply(params).build()

        val ENABLED = BetaResumptionEnabled.builder().build()
        val WITH_TOKEN = BetaResumptionEnabled.builder().token("T").build()
        val HI = json(user("hi"))
        val A = call("a", "one")
        val B = call("b", "two-two")

        fun call(id: String, path: String): ObjectNode =
            node(
                """{"type": "tool_use", "id": "$id", "name": "read", "input": {"path": "$path"}}"""
            )

        fun assistant(vararg blocks: ObjectNode): ObjectNode =
            node("""{"role": "assistant"}""").apply { putArray("content").addAll(blocks.toList()) }

        val FakeHttpClient.answeredCalls: List<String>
            get() =
                jsonBodies.last()["messages"].last()["content"].map { it["tool_use_id"].asText() }

        fun StreamResponse<BetaRawMessageStreamEvent>.leaveEarly() = use {
            stream().anyMatch { it.isContentBlockDelta() }
        }

        fun Caller.testThread(http: FakeHttpClient, interceptor: Interceptor): TestThread {
            if (!isAsync) {
                val thread = thread(http, interceptor)
                return TestThread(thread::messages) {
                    if (isStreaming) thread.sendStreaming(it).accumulated() else thread.send(it)
                }
            }
            val thread = http.client(interceptor).async().beta().messages().thread(threadParams())
            return TestThread(thread::messages) {
                if (isStreaming) thread.sendStreaming(it).accumulated()
                else thread.send(it).unwrapped()
            }
        }

        fun runner(
            http: FakeHttpClient,
            threads: Boolean,
            vararg interceptors: Interceptor,
            params: MessageCreateParams.Builder.() -> Unit = {},
        ): BetaToolRunner {
            val read =
                BetaRunnableTool.of(tool("read")) {
                    BetaToolResultBlockParam.Content.ofString("ok")
                }
            val runnerParams =
                ToolRunnerCreateParams.builder()
                    .thread(threads)
                    .initialMessageParams(messageParams { addTool(read).params() })
                    .build()
            return http.client(*interceptors).beta().messages().toolRunner(runnerParams)
        }
    }

    private class TestThread(
        val messages: () -> List<BetaMessageParam>,
        val send: (Consumer<ThreadSendParams.Builder>) -> BetaMessage,
    )
}

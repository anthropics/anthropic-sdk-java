package com.anthropic.helpers

import com.anthropic.client.AnthropicClientImpl
import com.anthropic.core.ClientOptions
import com.anthropic.core.JsonValue
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpRequestBody
import com.anthropic.core.http.HttpResponse
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.AnthropicIoException
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.messages.BetaContentBlockParam
import com.anthropic.models.beta.messages.BetaFallbackBlockParam
import com.anthropic.models.beta.messages.BetaFallbackCreditTokenParam
import com.anthropic.models.beta.messages.BetaFallbackInfoParam
import com.anthropic.models.beta.messages.BetaFallbackParam
import com.anthropic.models.beta.messages.BetaJsonOutputFormat
import com.anthropic.models.beta.messages.BetaMessage
import com.anthropic.models.beta.messages.BetaMessageContentParam
import com.anthropic.models.beta.messages.BetaMessageParam
import com.anthropic.models.beta.messages.BetaOutputConfig
import com.anthropic.models.beta.messages.BetaResumptionEnabled
import com.anthropic.models.beta.messages.BetaTextBlockParam
import com.anthropic.models.beta.messages.BetaThinkingBlockParam
import com.anthropic.models.beta.messages.BetaToolUseBlockParam
import com.anthropic.models.beta.messages.MessageCreateParams
import com.fasterxml.jackson.databind.node.ObjectNode
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.api.parallel.Resources
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource

internal class BetaRefusalFallbackInterceptorTest {

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun retriesRefusalWithFallbackParamsAndCreditToken(async: Boolean) {
        val httpClient =
            FakeHttpClient(refusal("primary-model", "credit-token"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        // A fresh state, so falling back doesn't write the missing-state warning to the stderr of
        // concurrently running tests asserting on it.
        val requestOptions =
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build()
        val response = interceptedClient.execute(messagesRequest(), requestOptions, async)

        val message = response.json(BetaMessage::class.java)
        assertThat(message.model().asString()).isEqualTo("fallback-model")
        assertThat(message.stopReason().getOrNull()?.asString()).isEqualTo("end_turn")
        assertThat(httpClient.models()).containsExactly("primary-model", "fallback-model")
        val creditToken =
            httpClient.bodies[1].fallbackCreditToken().getOrNull()?.asBetaFallbackCreditTokenParam()
        assertThat(creditToken?.token()).isEqualTo("credit-token")
        assertThat(creditToken?.mode()?.getOrNull())
            .isEqualTo(BetaFallbackCreditTokenParam.Mode.BEST_EFFORT)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun ignoresStopDetailsThatAreNotARefusal(async: Boolean) {
        val httpClient =
            FakeHttpClient(
                refusal("primary-model", "credit-token", stopDetailsType = "other"),
                message("fallback-model"),
            )
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val requestOptions =
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build()
        interceptedClient.execute(messagesRequest(), requestOptions, async)

        assertThat(httpClient.models()).containsExactly("primary-model", "fallback-model")
        assertThat(httpClient.bodies[1].fallbackCreditToken()).isEmpty
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun prependsAFallbackSeamBlockToAServedRetry(async: Boolean) {
        val httpClient =
            FakeHttpClient(refusal("primary-model", "credit-token"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val requestOptions =
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build()
        val response = interceptedClient.execute(messagesRequest(), requestOptions, async)

        // The served message mirrors the server-side stitched envelope: a `fallback` seam block
        // prepended to (not replacing) the serving hop's content.
        val message = response.json(BetaMessage::class.java)
        assertThat(message.content()).hasSize(2)
        val seam = message.content()[0].asFallback()
        assertThat(seam.from().model().asString()).isEqualTo("primary-model")
        assertThat(seam.to().model().asString()).isEqualTo("fallback-model")
        assertThat(message.content()[1].asText().text()).isEqualTo("ok")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun prependsASeamBlockOnATokenlessRetryToo(async: Boolean) {
        // The seam is unconditional on every served fallback retry, tokenless ones included.
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val requestOptions =
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build()
        val response = interceptedClient.execute(messagesRequest(), requestOptions, async)

        val message = response.json(BetaMessage::class.java)
        assertThat(message.content()).hasSize(2)
        val seam = message.content()[0].asFallback()
        assertThat(seam.from().model().asString()).isEqualTo("primary-model")
        assertThat(seam.to().model().asString()).isEqualTo("fallback-model")
        assertThat(message.content()[1].asText().text()).isEqualTo("ok")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun prependsOneSeamBlockPerModelBoundaryOnAMultiHopChain(async: Boolean) {
        val httpClient =
            FakeHttpClient(refusal("primary-model"), refusal("mid-model"), message("last-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("mid-model"))
                .addFallback(fallback("last-model"))
                .build()
                .intercept(httpClient)

        val requestOptions =
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build()
        val response = interceptedClient.execute(messagesRequest(), requestOptions, async)

        // One seam per boundary, in order, then the serving hop's own content.
        val message = response.json(BetaMessage::class.java)
        assertThat(message.content()).hasSize(3)
        val first = message.content()[0].asFallback()
        assertThat(first.from().model().asString()).isEqualTo("primary-model")
        assertThat(first.to().model().asString()).isEqualTo("mid-model")
        val second = message.content()[1].asFallback()
        assertThat(second.from().model().asString()).isEqualTo("mid-model")
        assertThat(second.to().model().asString()).isEqualTo("last-model")
        assertThat(message.content()[2].asText().text()).isEqualTo("ok")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun pinsToAcceptedFallbackViaFallbackState(async: Boolean) {
        val httpClient =
            FakeHttpClient(
                refusal("primary-model"),
                message("fallback-model"),
                message("fallback-model"),
            )
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val fallbackState = BetaFallbackState.create()
        val requestOptions = RequestOptions.builder().fallbackState(fallbackState).build()
        interceptedClient.execute(messagesRequest(), requestOptions, async)
        assertThat(fallbackState.index()).isEqualTo(0)

        // The follow-up goes straight to the pinned fallback in a single request.
        interceptedClient.execute(messagesRequest(), requestOptions, async)
        assertThat(httpClient.models())
            .containsExactly("primary-model", "fallback-model", "fallback-model")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun throwsWhenStateIndexIsOutOfBounds(async: Boolean) {
        val httpClient = FakeHttpClient(message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val fallbackState = BetaFallbackState.create()
        fallbackState.index(1)
        val requestOptions = RequestOptions.builder().fallbackState(fallbackState).build()

        assertThatThrownBy { interceptedClient.execute(messagesRequest(), requestOptions, async) }
            .isInstanceOf(AnthropicException::class.java)
            .hasMessageContaining(
                "fallbackState.index 1 is out of bounds for a chain of 1 fallback(s)"
            )
        assertThat(httpClient.requests).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    @ResourceLock(Resources.SYSTEM_ERR)
    fun warnsOnceWhenFallingBackWithoutState(async: Boolean) {
        val httpClient =
            FakeHttpClient(
                refusal("primary-model"),
                message("fallback-model"),
                refusal("primary-model"),
                message("fallback-model"),
            )
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val stderr = captureStderr {
            interceptedClient.execute(messagesRequest(), RequestOptions.none(), async)
            interceptedClient.execute(messagesRequest(), RequestOptions.none(), async)
        }

        assertThat(httpClient.requests).hasSize(4)
        assertThat(stderr.lines().filter { it.contains("fallbackState") }).hasSize(1)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun aSeparateStateIsUnaffectedByAnotherState(async: Boolean) {
        val httpClient =
            FakeHttpClient(
                refusal("primary-model"),
                message("fallback-model"),
                message("primary-model"),
            )
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )
        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.models())
            .containsExactly("primary-model", "fallback-model", "primary-model")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun leavesAcceptedRequestsAndTheResponseUntouched(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val fallbackState = BetaFallbackState.create()
        val response =
            interceptedClient.execute(
                messagesRequest(),
                RequestOptions.builder().fallbackState(fallbackState).build(),
                async,
            )

        assertThat(response.json(BetaMessage::class.java).model().asString())
            .isEqualTo("primary-model")
        assertThat(httpClient.requests).hasSize(1)
        assertThat(httpClient.bodies[0].fallbackCreditToken()).isEmpty()
        assertThat(fallbackState.index()).isEqualTo(-1)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun tagsTheOriginalAndFallbackRequests(async: Boolean) {
        val httpClient =
            FakeHttpClient(refusal("primary-model", "credit-token"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.requests.map { it.headers.values(STAINLESS_HELPER_HEADER) })
            .containsExactly(
                listOf("fallback-refusal-middleware"),
                listOf("fallback-refusal-middleware"),
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun appendsToAHelperTagAlreadyOnTheRequest(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest().toBuilder().putHeader("X-Stainless-Helper", "BetaToolRunner").build(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.requests.single().headers.values(STAINLESS_HELPER_HEADER))
            .containsExactly("BetaToolRunner, fallback-refusal-middleware")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun doesNotTagRequestsItPassesThrough(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        // the GA surface (no `beta` qualifier) is not applicable to this interceptor
        val gaRequest =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.example.com")
                .addPathSegments("v1", "messages")
                .body(HttpRequestBody.ofJson(messagesBody()))
                .build()
        interceptedClient.execute(gaRequest, RequestOptions.none(), async, emptyMap())

        assertThat(httpClient.requests.single().headers.values(STAINLESS_HELPER_HEADER)).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun walksEachHopThroughTheChainUntilAModelAccepts(async: Boolean) {
        val httpClient =
            FakeHttpClient(refusal("primary-model"), refusal("mid-model"), message("last-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("mid-model"))
                .addFallback(fallback("last-model"))
                .build()
                .intercept(httpClient)

        val fallbackState = BetaFallbackState.create()
        val response =
            interceptedClient.execute(
                messagesRequest(),
                RequestOptions.builder().fallbackState(fallbackState).build(),
                async,
            )

        assertThat(response.json(BetaMessage::class.java).model().asString())
            .isEqualTo("last-model")
        assertThat(fallbackState.index()).isEqualTo(1)
        assertThat(httpClient.models()).containsExactly("primary-model", "mid-model", "last-model")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    @ResourceLock(Resources.SYSTEM_ERR)
    fun returnsTheFinalRefusalOnceTheChainIsExhausted(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), refusal("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        var response: HttpResponse? = null
        // Capture the missing-state warning to avoid polluting test output.
        captureStderr {
            response = interceptedClient.execute(messagesRequest(), RequestOptions.none(), async)
        }

        val message = response!!.json(BetaMessage::class.java)
        assertThat(message.model().asString()).isEqualTo("fallback-model")
        assertThat(message.stopReason().getOrNull()?.asString()).isEqualTo("refusal")
        // A terminal refusal is surfaced verbatim — no seam block prepended.
        assertThat(message.content()).isEmpty()
        assertThat(httpClient.requests).hasSize(2)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun returnsErrorResponsesAsIs(async: Boolean) {
        // Even a refusal-shaped body must not trigger a fallback when the status is an error.
        val httpClient = FakeHttpClient(429 to refusal("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val response = interceptedClient.execute(messagesRequest(), RequestOptions.none(), async)

        assertThat(response.statusCode()).isEqualTo(429)
        assertThat(httpClient.requests).hasSize(1)
    }

    @ParameterizedTest
    @CsvSource("false, false", "false, true", "true, false", "true, true")
    fun returnsAResponseWhoseConnectionDropsAsIs(afterFallback: Boolean, async: Boolean) {
        val droppedBody =
            object : InputStream() {
                override fun read(): Int = throw IOException("Connection reset")
            }
        val httpClient =
            FakeHttpClient(
                listOfNotNull(
                    refusal("primary-model", "credit-token").takeIf { afterFallback },
                    Streaming(droppedBody),
                )
            )
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val requestOptions =
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build()
        val response = interceptedClient.execute(messagesRequest(), requestOptions, async)

        assertThatThrownBy { response.body() }.isInstanceOf(AnthropicIoException::class.java)
        assertThat(httpClient.issued.last().closed).isFalse()
    }

    @ParameterizedTest
    @CsvSource("429, false", "429, true", "529, false", "529, true")
    fun resendsARejectedFastFallbackOnceWithoutSpeed(status: Int, async: Boolean) {
        val httpClient =
            FakeHttpClient(
                refusal("primary-model", "credit-token"),
                status to API_ERROR,
                message("fallback-model"),
            )
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val response =
            interceptedClient.execute(
                messagesRequest(bodyWithSpeed("fast")),
                RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
                async,
            )

        assertThat(httpClient.models())
            .containsExactly("primary-model", "fallback-model", "fallback-model")
        val rejected = httpClient.jsonBodies[1]
        val resent = httpClient.jsonBodies[2]
        assertThat(rejected.path("speed").asText()).isEqualTo("fast")
        assertThat(resent.has("speed")).isFalse()
        assertThat(resent.path("fallback_credit_token").path("token").asText())
            .isEqualTo("credit-token")
        assertThat(resent).isEqualTo(rejected.without<ObjectNode>("speed"))
        assertThat(httpClient.requests[2].headers).isEqualTo(httpClient.requests[1].headers)
        assertThat(httpClient.issued[1].closed.get()).isTrue()

        val message = response.json(BetaMessage::class.java)
        assertThat(message.content()[0].asFallback().to().model().asString())
            .isEqualTo("fallback-model")
        assertThat(message.content()[1].asText().text()).isEqualTo("ok")
    }

    @ParameterizedTest
    @CsvSource(
        // The entry asks for `fast` itself, or replaces it.
        "fast, fast, 429, false",
        "fast, fast, 429, true",
        "fast, standard, 429, false",
        "fast, standard, 429, true",
        // The request isn't fast.
        ", , 429, false",
        ", , 429, true",
        "standard, , 529, false",
        "standard, , 529, true",
        // The fallback fails for another reason.
        "fast, , 400, false",
        "fast, , 400, true",
        "fast, , 500, false",
        "fast, , 500, true",
    )
    fun doesNotResendAnyOtherFailedFallback(
        requestSpeed: String?,
        entrySpeed: String?,
        status: Int,
        async: Boolean,
    ) {
        // The last response is a spare: an unwanted resend would be served, not fail on its own.
        val httpClient =
            FakeHttpClient(
                refusal("primary-model", "credit-token"),
                status to API_ERROR,
                message("fallback-model"),
            )
        val entry = fallback("fallback-model").toBuilder()
        entrySpeed?.let { entry.speed(BetaFallbackParam.Speed.of(it)) }
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(entry.build())
                .build()
                .intercept(httpClient)

        val response =
            interceptedClient.execute(
                messagesRequest(bodyWithSpeed(requestSpeed)),
                RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
                async,
            )

        assertThat(response.statusCode()).isEqualTo(status)
        assertThat(httpClient.models()).containsExactly("primary-model", "fallback-model")
        assertThat(httpClient.jsonBodies[1].path("speed").asText(null))
            .isEqualTo(entrySpeed ?: requestSpeed)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun returnsTheErrorWhenTheResendWithoutSpeedIsRejectedToo(async: Boolean) {
        // The last response is a spare: a second resend would be served, not fail on its own.
        val httpClient =
            FakeHttpClient(
                refusal("primary-model", "credit-token"),
                429 to API_ERROR,
                429 to API_ERROR,
                message("fallback-model"),
            )
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val fallbackState = BetaFallbackState.create()
        val response =
            interceptedClient.execute(
                messagesRequest(bodyWithSpeed("fast")),
                RequestOptions.builder().fallbackState(fallbackState).build(),
                async,
            )

        assertThat(response.statusCode()).isEqualTo(429)
        assertThat(httpClient.jsonBodies.map { it.path("speed").asText(null) })
            .containsExactly("fast", "fast", null)
        assertThat(httpClient.issued[2].closed.get()).isFalse()
        assertThat(fallbackState.index()).isEqualTo(0)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun resendsARejectedFastRequestThatStartsOnThePinnedFallback(async: Boolean) {
        val httpClient = FakeHttpClient(429 to API_ERROR, message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val fallbackState = BetaFallbackState.create()
        fallbackState.index(0)
        val response =
            interceptedClient.execute(
                messagesRequest(bodyWithSpeed("fast")),
                RequestOptions.builder().fallbackState(fallbackState).build(),
                async,
            )

        assertThat(response.json(BetaMessage::class.java).content().single().asText().text())
            .isEqualTo("ok")
        assertThat(httpClient.models()).containsExactly("fallback-model", "fallback-model")
        assertThat(httpClient.jsonBodies[0].path("speed").asText()).isEqualTo("fast")
        assertThat(httpClient.jsonBodies[1])
            .isEqualTo(httpClient.jsonBodies[0].without<ObjectNode>("speed"))
        assertThat(httpClient.issued[0].closed.get()).isTrue()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun doesNotResendARejectedFastOriginalRequest(async: Boolean) {
        // The last response is a spare: an unwanted resend would be served, not fail on its own.
        val httpClient = FakeHttpClient(429 to API_ERROR, message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val response =
            interceptedClient.execute(
                messagesRequest(bodyWithSpeed("fast")),
                RequestOptions.none(),
                async,
            )

        assertThat(response.statusCode()).isEqualTo(429)
        assertThat(httpClient.requests).hasSize(1)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun appendsTheFallbackCreditBetaToEveryHandledRequest(async: Boolean) {
        val httpClient =
            FakeHttpClient(refusal("primary-model", "credit-token"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.requests).hasSize(2)
        httpClient.requests.forEach {
            assertThat(it.headers.values("anthropic-beta"))
                .containsExactly("fallback-credit-2026-07-01")
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun doesNotDuplicateAnAlreadyPresentBeta(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val request =
            messagesRequest()
                .toBuilder()
                .putHeader("anthropic-beta", "some-other-beta,fallback-credit-2026-07-01")
                .build()
        interceptedClient.execute(request, RequestOptions.none(), async)

        assertThat(httpClient.requests[0].headers.values("anthropic-beta"))
            .containsExactly("some-other-beta,fallback-credit-2026-07-01")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun sendsCustomBetasInsteadOfTheDefault(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .betas(listOf(AnthropicBeta.of("custom-beta")))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(messagesRequest(), RequestOptions.none(), async)

        assertThat(httpClient.requests[0].headers.values("anthropic-beta"))
            .containsExactly("custom-beta")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun sendsNoBetasWhenConfiguredWithAnEmptyList(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .betas(emptyList())
                .build()
                .intercept(httpClient)

        interceptedClient.execute(messagesRequest(), RequestOptions.none(), async)

        assertThat(httpClient.requests[0].headers.values("anthropic-beta")).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun anEmptyChainDisablesTheInterceptor(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder().build().intercept(httpClient)

        val response = interceptedClient.execute(messagesRequest(), RequestOptions.none(), async)

        assertThat(response.json(BetaMessage::class.java).stopReason().getOrNull()?.asString())
            .isEqualTo("refusal")
        assertThat(httpClient.requests).hasSize(1)
        assertThat(httpClient.requests[0].headers.values("anthropic-beta")).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun appliesFallbackAdditionalPropertiesToRetriedRequests(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("fallback-model")
                        .toBuilder()
                        .putAdditionalProperty("custom_field", JsonValue.from("custom-value"))
                        .build()
                )
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.bodies[1]._additionalProperties()["custom_field"])
            .isEqualTo(JsonValue.from("custom-value"))
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun aSetFallbackFieldOverridesTheOriginalField(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model").toBuilder().maxTokens(512).build())
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.jsonBodies[0].path("max_tokens").asLong()).isEqualTo(1024)
        assertThat(httpClient.jsonBodies[1].path("max_tokens").asLong()).isEqualTo(512)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun aNullFallbackFieldUnsetsTheOriginalField(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("fallback-model")
                        .toBuilder()
                        .maxTokens(null as Long?)
                        .putAdditionalProperty("temperature", JsonValue.from(null))
                        .build()
                )
                .build()
                .intercept(httpClient)

        val body =
            messagesBody()
                .toBuilder()
                .putAdditionalProperty("temperature", JsonValue.from(1.0))
                .build()
        interceptedClient.execute(
            messagesRequest(body),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        // An explicit null removes the field from the retried request — it is not sent as
        // `null`, and it does not keep its original value.
        assertThat(httpClient.jsonBodies[1].has("max_tokens")).isFalse()
        assertThat(httpClient.jsonBodies[1].has("temperature")).isFalse()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun anOmittedFallbackFieldKeepsTheOriginalField(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.jsonBodies[1].path("max_tokens").asLong()).isEqualTo(1024)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun betweenToolsThinkingDegradesToDisabledOnTheRetry(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(
                messagesBody()
                    .toBuilder()
                    .putAdditionalProperty("thinking", betweenToolsThinking())
                    .build()
            ),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.jsonBodies[0].path("thinking").toString())
            .isEqualTo("""{"type":"between_tools"}""")
        assertThat(httpClient.jsonBodies[1].path("thinking").toString())
            .isEqualTo("""{"type":"disabled"}""")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun aFallbackThatSetsThinkingOverridesBetweenTools(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("fallback-model")
                        .toBuilder()
                        .putAdditionalProperty("thinking", betweenToolsThinking())
                        .build()
                )
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(
                messagesBody()
                    .toBuilder()
                    .putAdditionalProperty("thinking", betweenToolsThinking())
                    .build()
            ),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.jsonBodies[1].path("thinking").toString())
            .isEqualTo("""{"type":"between_tools"}""")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun eachHopPatchesTheOriginalParamsNotThePreviousHops(async: Boolean) {
        val httpClient =
            FakeHttpClient(refusal("primary-model"), refusal("mid-model"), message("last-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("mid-model")
                        .toBuilder()
                        .maxTokens(512)
                        .putAdditionalProperty("temperature", JsonValue.from(0.5))
                        .build()
                )
                .addFallback(fallback("last-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        // Hop 1's overrides apply to its own attempt...
        assertThat(httpClient.jsonBodies[1].path("max_tokens").asLong()).isEqualTo(512)
        assertThat(httpClient.jsonBodies[1].path("temperature").asDouble()).isEqualTo(0.5)
        // ...but hop 2 patches the original params, so they don't leak into its attempt.
        assertThat(httpClient.jsonBodies[2].path("max_tokens").asLong()).isEqualTo(1024)
        assertThat(httpClient.jsonBodies[2].has("temperature")).isFalse()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun aSetOutputConfigSubfieldMergesWithTheExistingSubfields(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("fallback-model").toBuilder().outputConfig(highEffort()).build()
                )
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(bodyWithOutputConfig()),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        // Only `effort` is patched in; the original `format` subfield is kept.
        val outputConfig = httpClient.jsonBodies[1].path("output_config")
        assertThat(outputConfig.path("effort").asText()).isEqualTo("high")
        assertThat(outputConfig.path("format").path("type").asText()).isEqualTo("json_schema")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun aNullOutputConfigSubfieldUnsetsOnlyThatSubfield(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("fallback-model")
                        .toBuilder()
                        .outputConfig(
                            BetaOutputConfig.builder().effort(JsonValue.from(null)).build()
                        )
                        .build()
                )
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(bodyWithOutputConfig(effort = "medium")),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        val outputConfig = httpClient.jsonBodies[1].path("output_config")
        assertThat(outputConfig.has("effort")).isFalse()
        assertThat(outputConfig.path("format").path("type").asText()).isEqualTo("json_schema")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun anOutputConfigLeftWithNoSubfieldsIsDroppedNotSentEmpty(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        // The hop unsets the original's only subfield, `effort`, leaving no subfields.
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("fallback-model")
                        .toBuilder()
                        .outputConfig(
                            BetaOutputConfig.builder().effort(JsonValue.from(null)).build()
                        )
                        .build()
                )
                .build()
                .intercept(httpClient)

        val body =
            messagesBody()
                .toBuilder()
                .outputConfig(
                    BetaOutputConfig.builder().effort(BetaOutputConfig.Effort.LOW).build()
                )
                .build()
        interceptedClient.execute(
            messagesRequest(body),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        // The key is dropped entirely — never sent as `{}`.
        assertThat(httpClient.jsonBodies[1].has("output_config")).isFalse()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun anAllNullOutputConfigPatchAddsNothingWhenTheOriginalHasNone(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        // The original has no `output_config`; the hop's subfields are all null.
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("fallback-model")
                        .toBuilder()
                        .outputConfig(
                            BetaOutputConfig.builder().effort(JsonValue.from(null)).build()
                        )
                        .build()
                )
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        // No `output_config` is added — not even as `{}`.
        assertThat(httpClient.jsonBodies[1].has("output_config")).isFalse()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun anUntouchedEmptyOutputConfigIsLeftAsIs(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        // The hop carries no `output_config`, so the original `{}` passes through untouched.
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val body =
            messagesBody().toBuilder().outputConfig(BetaOutputConfig.builder().build()).build()
        interceptedClient.execute(
            messagesRequest(body),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        val outputConfig = httpClient.jsonBodies[1].get("output_config")
        assertThat(outputConfig).isNotNull()
        assertThat(outputConfig.isObject).isTrue()
        assertThat(outputConfig.size()).isZero()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun aNullOutputConfigUnsetsTheWholeField(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(
                    fallback("fallback-model")
                        .toBuilder()
                        .outputConfig(null as BetaOutputConfig?)
                        .build()
                )
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(bodyWithOutputConfig()),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.jsonBodies[1].has("output_config")).isFalse()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun anOmittedOutputConfigKeepsTheOriginalOutputConfig(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(bodyWithOutputConfig(effort = "medium")),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        val outputConfig = httpClient.jsonBodies[1].path("output_config")
        assertThat(outputConfig.path("effort").asText()).isEqualTo("medium")
        assertThat(outputConfig.path("format").path("type").asText()).isEqualTo("json_schema")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun eachHopPatchesTheOriginalOutputConfigNotThePreviousHops(async: Boolean) {
        val httpClient =
            FakeHttpClient(refusal("primary-model"), refusal("mid-model"), message("last-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("mid-model").toBuilder().outputConfig(highEffort()).build())
                .addFallback(fallback("last-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest(bodyWithOutputConfig()),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        // Hop 1 merges its `effort` into the original output_config...
        assertThat(httpClient.jsonBodies[1].path("output_config").path("effort").asText())
            .isEqualTo("high")
        // ...but hop 2 patches the original, so hop 1's `effort` doesn't leak into it.
        val hop2Config = httpClient.jsonBodies[2].path("output_config")
        assertThat(hop2Config.has("effort")).isFalse()
        assertThat(hop2Config.path("format").path("type").asText()).isEqualTo("json_schema")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun trimsReplayedFallbackTurnsFromOutgoingHistory(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        // A turn served by a fallback, replayed as the server streamed it: the refused
        // attempt's thinking + unresolved tool call, the fallback seam, then the serving
        // model's answer.
        val request =
            requestWithHistory(
                listOf(
                    userMessage("hi"),
                    assistantMessage(
                        BetaContentBlockParam.ofThinking(
                            BetaThinkingBlockParam.builder()
                                .thinking("refused attempt")
                                .signature("sig")
                                .build()
                        ),
                        BetaContentBlockParam.ofToolUse(
                            BetaToolUseBlockParam.builder()
                                .id("toolu_1")
                                .name("get_weather")
                                .input(BetaToolUseBlockParam.Input.builder().build())
                                .build()
                        ),
                        seamBlock(),
                        BetaContentBlockParam.ofText(
                            BetaTextBlockParam.builder().text("answer").build()
                        ),
                    ),
                    userMessage("continue"),
                )
            )
        interceptedClient.execute(
            request,
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        val sent = httpClient.jsonBodies[0].path("messages")
        assertThat(sent.size()).isEqualTo(3)
        val turn = sent.path(1)
        assertThat(turn.path("role").asText()).isEqualTo("assistant")
        assertThat(turn.path("content").map { it.path("type").asText() }).containsExactly("text")
        assertThat(turn.path("content").path(0).path("text").asText()).isEqualTo("answer")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun dropsAssistantTurnsLeftEmptyByTheTrim(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val request =
            requestWithHistory(
                listOf(userMessage("hi"), assistantMessage(seamBlock()), userMessage("continue"))
            )
        interceptedClient.execute(
            request,
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        val sent = httpClient.jsonBodies[0].path("messages")
        assertThat(sent.map { it.path("role").asText() }).containsExactly("user", "user")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun passesSeamFreeHistoryThroughByteForByte(async: Boolean) {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        // Deliberately a hand-formatted raw string, not typed builders: non-canonical key
        // order and whitespace a JSON round-trip would rewrite are the point of this test.
        val rawBody =
            """{"max_tokens": 1024,  "messages": [{"content": "hi", "role": "user"}], "model": "primary-model"}"""
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.example.com")
                .addPathSegments("v1", "messages")
                .putQueryParam("beta", "true")
                .body(rawJsonBody(rawBody))
                .build()
        interceptedClient.execute(
            request,
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(bodyBytes(httpClient.requests[0])).isEqualTo(rawBody.toByteArray())
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun throwsOnRequestsWithServerSideFallbacks(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val body =
            messagesBody()
                .toBuilder()
                .fallbacksOfFallbackParams(listOf(fallback("server-side-model")))
                .build()

        assertThatThrownBy {
                interceptedClient.execute(messagesRequest(body), RequestOptions.none(), async)
            }
            .isInstanceOf(AnthropicException::class.java)
            .hasMessage(
                "Sending the `fallbacks:` request param is not supported when using the `BetaRefusalFallbackInterceptor`. You should either remove the middleware and send `fallbacks:` with the `server-side-fallback-2026-07-01` beta header to let the API handle refusal fallbacks, or omit the `fallbacks:` param if you'd like `BetaRefusalFallbackInterceptor` to handle fallbacks on the client side."
            )
        assertThat(httpClient.requests).isEmpty()
    }

    @Test
    fun throwsOnRequestsThatEnableResumption() {
        val httpClient = FakeHttpClient(message("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)
        val body =
            messagesBody().toBuilder().resumption(BetaResumptionEnabled.builder().build()).build()

        assertThatThrownBy {
                interceptedClient.execute(messagesRequest(body), RequestOptions.none(), false)
            }
            .isInstanceOf(AnthropicException::class.java)
            .hasMessageContaining("does not support `resumption`")
        assertThat(httpClient.requests).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun skipsNonMessagesRequests(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.example.com")
                .addPathSegments("v1", "complete")
                .body(HttpRequestBody.ofJson(messagesBody()))
                .build()
        interceptedClient.execute(request, RequestOptions.none(), async)

        assertThat(httpClient.requests).hasSize(1)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun skipsNonBetaMessagesRequests(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        // The same request the beta service would make, minus its `beta` qualifier — what the
        // non-beta `client.messages()` service sends.
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.example.com")
                .addPathSegments("v1", "messages")
                .body(HttpRequestBody.ofJson(messagesBody()))
                .build()
        interceptedClient.execute(request, RequestOptions.none(), async, emptyMap())

        assertThat(httpClient.requests).hasSize(1)
        assertThat(httpClient.requests.single().headers.values("anthropic-beta")).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun skipsRequestsWithTheBetaQueryAndNoBetaQualifier(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(messagesRequest(), RequestOptions.none(), async, emptyMap())

        assertThat(httpClient.requests).hasSize(1)
        assertThat(httpClient.requests.single().headers.values(STAINLESS_HELPER_HEADER)).isEmpty()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun retriesRequestsWithOnlyTheBetaQualifier(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val interceptedClient =
            BetaRefusalFallbackInterceptor.builder()
                .addFallback(fallback("fallback-model"))
                .build()
                .intercept(httpClient)

        interceptedClient.execute(
            messagesRequest().toBuilder().removeQueryParams("beta").build(),
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build(),
            async,
        )

        assertThat(httpClient.models()).containsExactly("primary-model", "fallback-model")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun createGetsTheRefusalFallback(async: Boolean) {
        val httpClient = FakeHttpClient(refusal("primary-model"), message("fallback-model"))
        val client =
            AnthropicClientImpl(
                ClientOptions.builder()
                    .httpClient(httpClient)
                    .baseUrl("https://api.example.com")
                    .maxRetries(0)
                    .addInterceptor(
                        BetaRefusalFallbackInterceptor.builder()
                            .addFallback(fallback("fallback-model"))
                            .build()
                    )
                    .build()
            )
        val params = MessageCreateParams.builder().body(messagesBody()).build()
        val requestOptions =
            RequestOptions.builder().fallbackState(BetaFallbackState.create()).build()

        if (async) {
            client.async().beta().messages().create(params, requestOptions).get()
        } else {
            client.beta().messages().create(params, requestOptions)
        }

        assertThat(httpClient.models()).containsExactly("primary-model", "fallback-model")
    }

    private fun fallback(model: String): BetaFallbackParam =
        BetaFallbackParam.builder().model(model).build()

    private fun betweenToolsThinking(): JsonValue = JsonValue.from(mapOf("type" to "between_tools"))

    private val API_ERROR = """{"type":"error","error":{"type":"api_error","message":"no"}}"""

    /** The original request body, carrying the given `speed` (`null` omits it). */
    private fun bodyWithSpeed(speed: String?): MessageCreateParams.Body {
        val body = messagesBody().toBuilder()
        speed?.let { body.speed(MessageCreateParams.Speed.of(it)) }
        return body.build()
    }

    /** An `output_config` patch setting only `effort`. */
    private fun highEffort(): BetaOutputConfig =
        BetaOutputConfig.builder().effort(BetaOutputConfig.Effort.HIGH).build()

    /** The original request body, carrying an `output_config` with a `format` (and effort). */
    private fun bodyWithOutputConfig(effort: String? = null): MessageCreateParams.Body {
        val outputConfig =
            BetaOutputConfig.builder()
                .format(
                    BetaJsonOutputFormat.builder()
                        .schema(BetaJsonOutputFormat.Schema.builder().build())
                        .build()
                )
        effort?.let { outputConfig.effort(BetaOutputConfig.Effort.of(it)) }
        return messagesBody().toBuilder().outputConfig(outputConfig.build()).build()
    }

    private fun requestWithHistory(messages: List<BetaMessageParam>): HttpRequest =
        messagesRequest(
            MessageCreateParams.Body.builder()
                .model("primary-model")
                .maxTokens(1024)
                .messages(messages)
                .build()
        )

    private fun userMessage(text: String): BetaMessageParam =
        BetaMessageParam.ofUser(BetaMessageContentParam.ofString(text))

    private fun assistantMessage(vararg blocks: BetaContentBlockParam): BetaMessageParam =
        BetaMessageParam.ofAssistant(BetaMessageContentParam.ofContentBlockParams(blocks.toList()))

    /** A replayed `fallback` seam, as a prior fallback-served response echoes back. */
    private fun seamBlock(): BetaContentBlockParam =
        BetaContentBlockParam.ofFallback(
            BetaFallbackBlockParam.builder()
                .from(BetaFallbackInfoParam.builder().model("primary-model").build())
                .to(BetaFallbackInfoParam.builder().model("fallback-model").build())
                .build()
        )

    /** A repeatable raw-bytes JSON body, so byte-identity through the interceptor is testable. */
    private fun rawJsonBody(json: String): HttpRequestBody =
        object : HttpRequestBody {
            private val bytes = json.toByteArray()

            override fun writeTo(outputStream: OutputStream) = outputStream.write(bytes)

            override fun contentType(): String = "application/json"

            override fun contentLength(): Long = bytes.size.toLong()

            override fun repeatable(): Boolean = true

            override fun close() {}
        }

    private fun bodyBytes(request: HttpRequest): ByteArray =
        ByteArrayOutputStream().also { request.body().get().writeTo(it) }.toByteArray()

    private fun messagesBody(): MessageCreateParams.Body =
        MessageCreateParams.Body.builder()
            .model("primary-model")
            .maxTokens(1024)
            .addUserMessage("hi")
            .build()

    private fun messagesRequest(body: MessageCreateParams.Body = messagesBody()): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.POST)
            .baseUrl("https://api.example.com")
            .addPathSegments("v1", "messages")
            .putQueryParam("beta", "true")
            .body(HttpRequestBody.ofJson(body))
            .build()

    private fun message(model: String): String =
        """
        {
          "id": "msg_1",
          "type": "message",
          "role": "assistant",
          "model": "$model",
          "content": [{"type": "text", "text": "ok"}],
          "stop_reason": "end_turn",
          "stop_sequence": null,
          "usage": {"input_tokens": 1, "output_tokens": 1}
        }
        """
            .trimIndent()

    private fun refusal(
        model: String,
        fallbackCreditToken: String? = null,
        stopDetailsType: String = "refusal",
    ): String =
        """
        {
          "id": "msg_1",
          "type": "message",
          "role": "assistant",
          "model": "$model",
          "content": [],
          "stop_reason": "refusal",
          "stop_details": {
            "type": "$stopDetailsType",
            "reason": "other",
            "explanation": null,
            "fallback_credit_token": ${fallbackCreditToken?.let { "\"$it\"" }}
          },
          "stop_sequence": null,
          "usage": {"input_tokens": 1, "output_tokens": 1}
        }
        """
            .trimIndent()
}

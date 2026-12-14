package com.anthropic.core.http

import com.anthropic.core.jsonMapper
import java.io.OutputStream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.EnumSource
import org.junit.jupiter.params.provider.ValueSource

internal class HttpRequestTest {

    @Test
    fun replaceAllPathSegmentsNoneWithNone() {
        val request1 = createRequest()

        assertThat(request1.pathSegments.size).isEqualTo(0)

        val request2 = request1.toBuilder().replaceAllPathSegments().build()

        assertThat(request2.pathSegments.size).isEqualTo(0)
    }

    @Test
    fun replaceAllPathSegmentsSomeWithNone() {
        val request1 = createRequest("s1", "s2")

        // The correct construction of the request test fixture is checked once
        // here for sanity. Elsewhere, these checks are not repeated.
        assertThat(request1.pathSegments.size).isEqualTo(2)
        assertThat(request1.pathSegments[0]).isEqualTo("s1")
        assertThat(request1.pathSegments[1]).isEqualTo("s2")

        val request2 = request1.toBuilder().replaceAllPathSegments().build()

        assertThat(request2.pathSegments.size).isEqualTo(0)
    }

    @Test
    fun replaceAllPathSegmentsSomeWithSome() {
        val request =
            createRequest("s1", "s2").toBuilder().replaceAllPathSegments("s3", "s4").build()

        assertThat(request.pathSegments.size).isEqualTo(2)
        assertThat(request.pathSegments[0]).isEqualTo("s3")
        assertThat(request.pathSegments[1]).isEqualTo("s4")
    }

    @Test
    fun replaceAllPathSegmentsWhileBuilding() {
        val request =
            createRequest()
                .toBuilder()
                .addPathSegments("s1", "s2")
                .replaceAllPathSegments("s3", "s4")
                .addPathSegments("s5", "s6")
                .build()

        assertThat(request.pathSegments.size).isEqualTo(4)
        assertThat(request.pathSegments[0]).isEqualTo("s3")
        assertThat(request.pathSegments[1]).isEqualTo("s4")
        assertThat(request.pathSegments[2]).isEqualTo("s5")
        assertThat(request.pathSegments[3]).isEqualTo("s6")
    }

    @ParameterizedTest
    @ValueSource(strings = [".", "..", "..;x", ".;x", "..;", ".;a=b"])
    fun replaceAllPathSegments_dotSegment_throws(segment: String) {
        val builder = createRequest().toBuilder()

        assertThat(
                runCatching { builder.replaceAllPathSegments("model", segment) }.exceptionOrNull()
            )
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageStartingWith("Path segment \"$segment\" is a dot-segment")
    }

    @ParameterizedTest
    @ValueSource(strings = ["", ";x", ";", ";a=b"])
    fun replaceAllPathSegments_empty_throws(segment: String) {
        val builder = createRequest().toBuilder()

        assertThat(
                runCatching { builder.replaceAllPathSegments("model", segment) }.exceptionOrNull()
            )
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("`pathSegment` must be non-empty")
    }

    @ParameterizedTest
    @ValueSource(strings = ["a;b", "...;x", "..x;y", "x;..", "x;"])
    fun replaceAllPathSegments_otherSemicolon_keepsSegment(segment: String) {
        val request = createRequest().toBuilder().replaceAllPathSegments("model", segment).build()

        assertThat(request.pathSegments).containsExactly("model", segment)
    }

    @Test
    fun buffered_withoutBody_returnsSameRequest() {
        val request = createRequest()

        assertThat(request.buffered()).isSameAs(request)
    }

    @Test
    fun buffered_withRepeatableBody_returnsSameRequest() {
        val request = createRequest().toBuilder().body(createBody(repeatable = true)).build()

        assertThat(request.buffered()).isSameAs(request)
    }

    @Test
    fun buffered_withUnrepeatableBody_buffersBody() {
        val request = createRequest().toBuilder().body(createBody(repeatable = false)).build()

        val bufferedRequest = request.buffered()

        assertThat(bufferedRequest).isNotSameAs(request)
        assertThat(bufferedRequest.body().get().repeatable()).isTrue()
    }

    private fun createRequest(vararg pathSegments: String): HttpRequest {
        return HttpRequest.builder()
            .method(HttpMethod.POST) // A method is required.
            .baseUrl("https://api.example.com")
            .addPathSegments(*pathSegments)
            .build()
    }

    private fun createBody(repeatable: Boolean): HttpRequestBody =
        object : HttpRequestBody {
            override fun writeTo(outputStream: OutputStream) {}

            override fun contentType(): String? = null

            override fun contentLength(): Long = 0

            override fun repeatable(): Boolean = repeatable

            override fun close() {}
        }

    enum class UrlTestCase(val request: HttpRequest, val expectedUrl: String) {
        BASE_URL_ONLY(
            HttpRequest.builder().method(HttpMethod.GET).baseUrl("https://api.example.com").build(),
            expectedUrl = "https://api.example.com",
        ),
        BASE_URL_WITH_TRAILING_SLASH(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com/")
                .build(),
            expectedUrl = "https://api.example.com/",
        ),
        BASE_URL_WITH_USER_INFO(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://user:fake-pass@api.example.com")
                .addPathSegment("users")
                .build(),
            expectedUrl = "https://user:fake-pass@api.example.com/users",
        ),
        SINGLE_PATH_SEGMENT(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegment("users")
                .build(),
            expectedUrl = "https://api.example.com/users",
        ),
        MULTIPLE_PATH_SEGMENTS(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegments("users", "123", "profile")
                .build(),
            expectedUrl = "https://api.example.com/users/123/profile",
        ),
        PATH_PARAM(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegments("v1", "cards")
                .addPathParam("cardId", "card_1")
                .addPathSegment("transactions")
                .build(),
            expectedUrl = "https://api.example.com/v1/cards/card_1/transactions",
        ),
        PATH_SEGMENT_WITH_SPECIAL_CHARS(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegment("user name")
                .build(),
            expectedUrl = "https://api.example.com/user%20name",
        ),
        PATH_SEGMENT_WITH_CHARS_TO_KEEP(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegment("-._~!$&'()*+,;=:@")
                .build(),
            expectedUrl = "https://api.example.com/-._~!$&'()*+,;=:@",
        ),
        SINGLE_QUERY_PARAM(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegment("users")
                .putQueryParam("limit", "10")
                .build(),
            expectedUrl = "https://api.example.com/users?limit=10",
        ),
        MULTIPLE_QUERY_PARAMS(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegment("users")
                .putQueryParam("limit", "10")
                .putQueryParam("offset", "20")
                .build(),
            expectedUrl = "https://api.example.com/users?limit=10&offset=20",
        ),
        QUERY_PARAM_WITH_SPECIAL_CHARS(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegment("search")
                .putQueryParam("q", "hello world")
                .build(),
            expectedUrl = "https://api.example.com/search?q=hello+world",
        ),
        MULTIPLE_VALUES_SAME_PARAM(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathSegment("users")
                .putQueryParams("tags", listOf("admin", "user"))
                .build(),
            expectedUrl = "https://api.example.com/users?tags=admin&tags=user",
        ),
        BASE_URL_WITH_TRAILING_SLASH_AND_PATH(
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com/")
                .addPathSegment("users")
                .build(),
            expectedUrl = "https://api.example.com/users",
        ),
        COMPLEX_URL(
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.example.com")
                .addPathSegments("v1", "users", "123")
                .putQueryParams("include", listOf("profile", "settings"))
                .putQueryParam("format", "json")
                .build(),
            expectedUrl =
                "https://api.example.com/v1/users/123?include=profile&include=settings&format=json",
        ),
    }

    @ParameterizedTest
    @EnumSource
    fun url(testCase: UrlTestCase) {
        val actualUrl = testCase.request.url()

        assertThat(actualUrl).isEqualTo(testCase.expectedUrl)
    }

    @ParameterizedTest
    @CsvSource(
        "http://user:fake-pass@127.0.0.1:8080/proxy, http://127.0.0.1:8080/proxy",
        "https://api.example.com/@proxy, https://api.example.com/@proxy",
        "http://my_host:8080, http://my_host:8080",
        "https://user:fake@pass@api.example.com, REDACTED",
        "https://user:fake^pass@api.example.com, REDACTED",
        "https:/user:fake-pass@api.example.com, REDACTED",
        "https:user:fake-pass@api.example.com, REDACTED",
        "https:///user:fake-pass@api.example.com, REDACTED",
        "https:\\\\user:fake-pass@api.example.com, REDACTED",
    )
    fun toString_omitsBaseUrlUserInfo(baseUrl: String, printedBaseUrl: String) {
        val request = HttpRequest.builder().method(HttpMethod.GET).baseUrl(baseUrl).build()

        val string = request.toString()

        assertThat(string).contains("baseUrl=$printedBaseUrl,")
    }

    @ParameterizedTest
    @ValueSource(strings = [".", "..", ".;x", "..;x", "..;", "..;x;y"])
    fun addPathSegment_dotSegment_throws(segment: String) {
        val builder = HttpRequest.builder()

        assertThat(runCatching { builder.addPathSegment(segment) }.exceptionOrNull())
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("dot-segment")
        assertThat(runCatching { builder.addPathSegments("cards", segment) }.exceptionOrNull())
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("dot-segment")
        assertThat(runCatching { builder.addPathParam("cardId", segment) }.exceptionOrNull())
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("dot-segment")
    }

    @ParameterizedTest
    @ValueSource(strings = ["a;b", "a;", "...;x", "a..;x", "x;.."])
    fun addPathParam_noDotSegmentBeforeSemicolon_isKept(value: String) {
        val request =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.example.com")
                .addPathParam("cardId", value)
                .build()

        assertThat(request.pathSegments).containsExactly(value)
    }

    @ParameterizedTest
    @ValueSource(strings = ["", ";", ";x", ";a=b"])
    fun addPathParam_empty_throws(value: String) {
        assertThat(
                runCatching { HttpRequest.builder().addPathParam("cardId", value) }
                    .exceptionOrNull()
            )
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("`cardId` must be non-empty")
    }

    @Test
    fun body_unset_returnsEmpty() {
        val request =
            HttpRequest.builder().method(HttpMethod.GET).baseUrl("https://api.example.com").build()

        val body = request.body()

        assertThat(body).isEmpty
    }

    @Test
    fun body_set_returnsBody() {
        val expectedBody = json(jsonMapper(), mapOf("name" to "value"))
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.example.com")
                .body(expectedBody)
                .build()

        val body = request.body()

        assertThat(body).containsSame(expectedBody)
    }

    @Test
    fun build_withoutBaseUrl_throws() {
        assertThat(
                runCatching { HttpRequest.builder().method(HttpMethod.GET).build() }
                    .exceptionOrNull()
            )
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("`baseUrl` is required, but was not set")
    }
}

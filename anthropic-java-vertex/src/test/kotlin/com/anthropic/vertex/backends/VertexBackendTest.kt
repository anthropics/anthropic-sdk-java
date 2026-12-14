package com.anthropic.vertex.backends

import com.anthropic.client.AnthropicClient
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.bodyToJson
import com.anthropic.core.http.json
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.AnthropicIoException
import com.anthropic.errors.AnthropicServiceException
import com.anthropic.models.messages.MessageCreateParams
import com.fasterxml.jackson.databind.node.ObjectNode
import com.google.auth.oauth2.AccessToken
import com.google.auth.oauth2.GoogleCredentials
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import java.net.SocketException
import java.nio.file.Files
import java.nio.file.Paths
import java.security.KeyPairGenerator
import java.util.Base64
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource

@ResourceLock("environment")
internal class VertexBackendTest {
    companion object {
        // This is *not* a real token.
        private const val ACCESS_TOKEN = "bXad1rxDyYfoRm8adi66C6dgX6x8eIp2Yx9y2VK3"
        // This is *not* a real ID.
        private const val GC_PROJECT = "vertex-project-12345-b6"
        private const val MODEL_ID = "claude-3-sonnet"
        private const val GC_REGION = "us-central1"
        private const val CUSTOM_BASE_URL = "https://vertex.example.com"
        private const val ANTHROPIC_VERSION = "2024-01-01"
        private const val MODEL_PATH =
            "/v1/projects/$GC_PROJECT/locations/$GC_REGION/publishers/anthropic/models/$MODEL_ID"
        private const val OVERLOADED =
            """{"type":"error","error":{"type":"overloaded_error","message":"Overloaded"}}"""
    }

    @Test
    fun builderMissingEverything() {
        assertThatThrownBy { VertexBackend.builder().build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
    }

    @Test
    fun builderMissingCredentials() {
        assertThatThrownBy { VertexBackend.builder().region(GC_REGION).project(GC_PROJECT).build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("googleCredentials")
    }

    @Test
    fun builderMissingRegion() {
        assertThatThrownBy {
                VertexBackend.builder()
                    .googleCredentials(createCredentials())
                    .project(GC_PROJECT)
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("region")
    }

    @Test
    fun builderMissingProject() {
        assertThatThrownBy {
                VertexBackend.builder()
                    .googleCredentials(createCredentials())
                    .region(GC_REGION)
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("project")
    }

    @Test
    fun fromEnvRequestsCloudPlatformScope() {
        val tokenRequests = CopyOnWriteArrayList<String>()
        val tokenServer = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        tokenServer.createContext("/token") { exchange ->
            tokenRequests += exchange.requestBody.reader().readText()
            val response = """{"access_token":"$ACCESS_TOKEN","expires_in":3600}""".toByteArray()
            exchange.sendResponseHeaders(200, response.size.toLong())
            exchange.responseBody.use { it.write(response) }
        }
        val keyPairGenerator = KeyPairGenerator.getInstance("RSA").apply { initialize(2048) }
        val privateKey = keyPairGenerator.generateKeyPair().private
        val serviceAccountKey =
            mapOf(
                "type" to "service_account",
                "client_id" to "fake",
                "client_email" to "fake@fake-project.example.invalid",
                "private_key_id" to "fake",
                "private_key" to
                    "-----BEGIN PRIVATE KEY-----\n" +
                        Base64.getEncoder().encodeToString(privateKey.encoded) +
                        "\n-----END PRIVATE KEY-----\n",
                "token_uri" to "http://127.0.0.1:${tokenServer.address.port}/token",
            )
        // The build script sets the variables that `fromEnv()` reads. Only one test can do this:
        // the Google library keeps the first default credentials it resolves.
        val keyFile = Paths.get(System.getenv("GOOGLE_APPLICATION_CREDENTIALS"))

        tokenServer.start()
        try {
            Files.write(keyFile, jsonMapper().writeValueAsBytes(serviceAccountKey))
            VertexBackend.fromEnv().authorizeRequest(createRequest(null))
        } finally {
            Files.deleteIfExists(keyFile)
            tokenServer.stop(0)
        }

        val assertion = tokenRequests.single().substringAfter("assertion=").substringBefore('&')
        val claims = jsonMapper().readTree(Base64.getUrlDecoder().decode(assertion.split('.')[1]))
        assertThat(claims["scope"].asText())
            .isEqualTo("https://www.googleapis.com/auth/cloud-platform")
    }

    @Test
    fun doesNotSupportMessageThreads() {
        assertThat(createBackend().supportsMessageThreads()).isFalse()
    }

    @Test
    fun baseUrl() {
        val backend = createBackend()

        assertThat(backend.baseUrl()).isEqualTo("https://$GC_REGION-aiplatform.googleapis.com")
    }

    @Test
    fun baseUrlGlobalRegion() {
        val backend1 = createBackend()
        val globalBackend = createBackend(backend1.googleCredentials, "global", backend1.project)

        assertThat(globalBackend.baseUrl()).isEqualTo("https://aiplatform.googleapis.com")
    }

    @Test
    fun baseUrlUsRegion() {
        val backend1 = createBackend()
        val usBackend = createBackend(backend1.googleCredentials, "us", backend1.project)

        assertThat(usBackend.baseUrl()).isEqualTo("https://aiplatform.us.rep.googleapis.com")
    }

    @Test
    fun baseUrlEuRegion() {
        val backend1 = createBackend()
        val euBackend = createBackend(backend1.googleCredentials, "eu", backend1.project)

        assertThat(euBackend.baseUrl()).isEqualTo("https://aiplatform.eu.rep.googleapis.com")
    }

    @Test
    fun baseUrlOtherRegion() {
        // Try with a *different* region to confirm that it is not hard-coded.
        val backend1 = createBackend()
        val otherRegion = "europe-west1"
        val backend2 = createBackend(backend1.googleCredentials, otherRegion, backend1.project)

        assertThat(GC_REGION).isNotEqualTo(otherRegion)
        assertThat(backend2.baseUrl()).isEqualTo("https://$otherRegion-aiplatform.googleapis.com")
    }

    @Test
    fun baseUrlOverride() {
        val backend =
            VertexBackend.builder()
                .googleCredentials(createCredentials())
                .region(GC_REGION)
                .project(GC_PROJECT)
                .baseUrl(CUSTOM_BASE_URL)
                .build()

        assertThat(backend.baseUrl()).isEqualTo(CUSTOM_BASE_URL)
    }

    @Test
    fun prepareRequestMissingJSON() {
        val backend = createBackend()
        val request = createRequest(null, "v1", "messages")

        assertThat(request.body()).isEmpty
        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Request has no body")
    }

    @Test
    fun prepareRequestEmptyJSON() {
        val backend = createBackend()
        val request = createRequest("{}", "v1", "messages")

        assertThat(request.body()).isPresent
        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("No model found in body")
    }

    @Test
    fun prepareRequestNoPathSegments() {
        val backend = createBackend()
        // Request does not contain any path segments.
        val request = createRequest("""{"model":"$MODEL_ID"}""")

        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Expected first 'v1'")
    }

    @Test
    fun prepareRequestMissingV1() {
        val backend = createBackend()
        // Request does not contain a "v1" path segment.
        val request1 = createRequest("""{"model":"$MODEL_ID"}""", "d1", "messages")

        assertThatThrownBy { backend.prepareRequest(request1) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Expected first 'v1'")

        // Request contains a "v1" path segment, but not in first place.
        val request2 = createRequest("""{"model":"$MODEL_ID"}""", "messages", "v1")

        assertThatThrownBy { backend.prepareRequest(request2) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Expected first 'v1'")
    }

    @Test
    fun prepareRequestMissingServiceName() {
        val backend = createBackend()
        // Request does not contain a "messages" path segment.
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1")

        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Missing service name")
    }

    @Test
    fun prepareRequestUnsupportedServiceName() {
        val backend = createBackend()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "not-messages")

        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Service is not supported for Vertex: not-messages")
    }

    @Test
    fun prepareRequestCompletionsAPIUnsupported() {
        val backend = createBackend()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "complete")

        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Service is not supported for Vertex: complete")
    }

    @Test
    fun prepareRequestMessagesBatchesNotSupported() {
        val backend = createBackend()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages", "batches")

        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Batch API is not supported")
    }

    @Test
    fun prepareRequestAlreadyPrepared() {
        val backend = createBackend()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request)

        assertThatThrownBy { backend.prepareRequest(preparedRequest) }
            .isExactlyInstanceOf(IllegalArgumentException::class.java)
            .hasMessageStartingWith("Request already prepared for Vertex")
    }

    @Test
    fun prepareRequestMessagesCountTokens() {
        val backend = createBackend()
        // Streaming option should be ignored (i.e., later we should see
        // "rawPredict", not "streamRawPredict" in the path segments).
        val request =
            createRequest(
                """{"model":"$MODEL_ID", "stream":true}""",
                "v1",
                "messages",
                "count_tokens",
            )
        val preparedRequest = backend.prepareRequest(request)
        val pathSegments = preparedRequest.pathSegments

        assertThat(pathSegments.size).isEqualTo(9)
        assertThat(pathSegments[0]).isEqualTo("v1")
        assertThat(pathSegments[1]).isEqualTo("projects")
        assertThat(pathSegments[2]).isEqualTo(GC_PROJECT)
        assertThat(pathSegments[3]).isEqualTo("locations")
        assertThat(pathSegments[4]).isEqualTo(GC_REGION)
        assertThat(pathSegments[5]).isEqualTo("publishers")
        assertThat(pathSegments[6]).isEqualTo("anthropic")
        assertThat(pathSegments[7]).isEqualTo("models")
        assertThat(pathSegments[8]).isEqualTo("count-tokens:rawPredict")

        // The implementation (like the Python SDK) does not remove the "model"
        // or "stream" properties from the JSON body if "count_tokens" is
        // requested, but it still adds the "anthropic_version" property.
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()
        assertThat(json!!.get("model").asText()).isEqualTo(MODEL_ID)
        assertThat(json.get("stream").asBoolean()).isEqualTo(true)
        assertThat(json.get("anthropic_version").asText()).isEqualTo(ANTHROPIC_VERSION)
    }

    @Test
    fun prepareRequestMovesVersionHeaderIntoBody() {
        val backend = createBackend()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request)
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(preparedRequest.headers.values("anthropic-version")).isEmpty()
        assertThat(json!!.get("anthropic_version").asText()).isEqualTo(ANTHROPIC_VERSION)
    }

    @Test
    fun prepareRequestWithoutVersionHeaderAddsNoBodyVersion() {
        val backend = createBackend()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .removeHeaders("anthropic-version")
                .build()
        val preparedRequest = backend.prepareRequest(request)
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json!!.has("anthropic_version")).isFalse()
    }

    @Test
    fun prepareRequestMovesLastVersionHeaderValueIntoBody() {
        val backend = createBackend()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .putHeader("anthropic-version", "2024-01-02")
                .build()
        val preparedRequest = backend.prepareRequest(request)
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(preparedRequest.headers.values("anthropic-version")).isEmpty()
        assertThat(json!!.get("anthropic_version").asText()).isEqualTo("2024-01-02")
    }

    @Test
    fun prepareRequestMessages() {
        val backend = createBackend()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request)
        val pathSegments = preparedRequest.pathSegments
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(pathSegments.size).isEqualTo(9)
        assertThat(pathSegments[0]).isEqualTo("v1")
        assertThat(pathSegments[1]).isEqualTo("projects")
        assertThat(pathSegments[2]).isEqualTo(GC_PROJECT)
        assertThat(pathSegments[3]).isEqualTo("locations")
        assertThat(pathSegments[4]).isEqualTo(GC_REGION)
        assertThat(pathSegments[5]).isEqualTo("publishers")
        assertThat(pathSegments[6]).isEqualTo("anthropic")
        assertThat(pathSegments[7]).isEqualTo("models")
        assertThat(pathSegments[8]).isEqualTo("$MODEL_ID:rawPredict")

        // "model" should be removed from JSON body and "anthropic_version"
        // should be added. "stream" was never there.
        assertThat(json).isNotNull()
        assertThat(json!!.get("model")).isNull()
        assertThat(json.get("stream")).isNull()
        assertThat(json.get("anthropic_version").asText()).isEqualTo(ANTHROPIC_VERSION)
    }

    @Test
    fun prepareRequestMessagesStreaming() {
        val backend = createBackend()
        val request = createRequest("""{"model":"$MODEL_ID", "stream":true}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request)
        val pathSegments = preparedRequest.pathSegments
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(pathSegments.size).isEqualTo(9)
        assertThat(pathSegments[0]).isEqualTo("v1")
        assertThat(pathSegments[1]).isEqualTo("projects")
        assertThat(pathSegments[2]).isEqualTo(GC_PROJECT)
        assertThat(pathSegments[3]).isEqualTo("locations")
        assertThat(pathSegments[4]).isEqualTo(GC_REGION)
        assertThat(pathSegments[5]).isEqualTo("publishers")
        assertThat(pathSegments[6]).isEqualTo("anthropic")
        assertThat(pathSegments[7]).isEqualTo("models")
        assertThat(pathSegments[8]).isEqualTo("$MODEL_ID:streamRawPredict")

        // In the JSON body, "model" should be removed, "stream" should be
        // retained and "anthropic_version" should be added.
        assertThat(json).isNotNull()
        assertThat(json!!.get("model")).isNull()
        assertThat(json.get("stream").asBoolean()).isEqualTo(true)
        assertThat(json.get("anthropic_version").asText()).isEqualTo(ANTHROPIC_VERSION)
    }

    @Test
    fun prepareRequestMessagesStreamingExplicitlyDisabled() {
        val backend = createBackend()
        val request = createRequest("""{"model":"$MODEL_ID","stream":false}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request)
        val pathSegments = preparedRequest.pathSegments
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(pathSegments.size).isEqualTo(9)
        assertThat(pathSegments[0]).isEqualTo("v1")
        assertThat(pathSegments[1]).isEqualTo("projects")
        assertThat(pathSegments[2]).isEqualTo(GC_PROJECT)
        assertThat(pathSegments[3]).isEqualTo("locations")
        assertThat(pathSegments[4]).isEqualTo(GC_REGION)
        assertThat(pathSegments[5]).isEqualTo("publishers")
        assertThat(pathSegments[6]).isEqualTo("anthropic")
        assertThat(pathSegments[7]).isEqualTo("models")
        assertThat(pathSegments[8]).isEqualTo("$MODEL_ID:rawPredict")

        // In the JSON body, "model" should be removed, "stream" should be
        // retained and "anthropic_version" should be added.
        assertThat(json).isNotNull()
        assertThat(json!!.get("model")).isNull()
        assertThat(json.get("stream").asBoolean()).isEqualTo(false)
        assertThat(json.get("anthropic_version").asText()).isEqualTo(ANTHROPIC_VERSION)
    }

    @ParameterizedTest
    @ValueSource(strings = ["claude-sonnet-4-5@20250929", "../../x", ".."])
    fun prepareRequestMessagesModelStaysInOnePathSegment(model: String) {
        val backend = createBackend()
        val request = createRequest("""{"model":"$model"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request)
        val pathSegments = preparedRequest.pathSegments

        assertThat(pathSegments.size).isEqualTo(9)
        assertThat(pathSegments[8]).isEqualTo("$model:rawPredict")
    }

    @ParameterizedTest
    @ValueSource(strings = ["a;b", "...;x", "x;.."])
    fun prepareRequestMessagesOtherSemicolonStaysInPathSegment(value: String) {
        val backend = createBackend(createCredentials(), value, value)
        val request = createRequest("""{"model":"$value"}""", "v1", "messages")

        assertThat(backend.prepareRequest(request).pathSegments)
            .containsExactly(
                "v1",
                "projects",
                value,
                "locations",
                value,
                "publishers",
                "anthropic",
                "models",
                "$value:rawPredict",
            )
    }

    @ParameterizedTest
    @CsvSource(
        "., is a dot-segment",
        ".., is a dot-segment",
        "..;x, is a dot-segment",
        ".;x, is a dot-segment",
        "..;, is a dot-segment",
        "'', must be non-empty",
        ";x, must be non-empty",
        ";, must be non-empty",
        ";a=b, must be non-empty",
    )
    fun prepareRequestMessagesProjectOrRegionBadSegmentThrows(segment: String, message: String) {
        val backends =
            listOf(
                createBackend(createCredentials(), GC_REGION, segment),
                createBackend(createCredentials(), segment, GC_PROJECT),
            )
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")

        assertThat(backends).allSatisfy {
            assertThatThrownBy { it.prepareRequest(request) }
                .isExactlyInstanceOf(IllegalStateException::class.java)
                .hasMessageContaining(message)
        }
    }

    @ParameterizedTest
    @CsvSource(
        "..;x, is a dot-segment",
        ".;x, is a dot-segment",
        "..;, is a dot-segment",
        ";x, must be non-empty",
        ";, must be non-empty",
        ";a=b, must be non-empty",
    )
    fun prepareRequestMessagesModelBadBeforeSemicolonThrows(model: String, message: String) {
        val backend = createBackend()
        val request = createRequest("""{"model":"$model"}""", "v1", "messages")

        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining(message)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun prepareRequestMessagesModelEmptyThrows(stream: Boolean) {
        val backend = createBackend()
        val request = createRequest("""{"model":"","stream":$stream}""", "v1", "messages")

        assertThatThrownBy { backend.prepareRequest(request) }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("`model` must be non-empty, but was empty")
    }

    @Test
    fun prepareRequestMessagesCountTokensModelEmptyStaysInBody() {
        val backend = createBackend()
        val request = createRequest("""{"model":""}""", "v1", "messages", "count_tokens")
        val preparedRequest = backend.prepareRequest(request)
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(preparedRequest.pathSegments.last()).isEqualTo("count-tokens:rawPredict")
        assertThat(json!!.get("model").asText()).isEmpty()
    }

    @Test
    fun throwsIoExceptionWhenConnectionDropsFetchingCredentials() {
        val error = SocketException("Connection reset")
        val credentials =
            object : GoogleCredentials() {
                override fun refreshAccessToken(): AccessToken = throw error
            }
        val client =
            AnthropicOkHttpClient.builder()
                .backend(createBackend(credentials, GC_REGION, GC_PROJECT))
                .maxRetries(0)
                .build()

        assertThatThrownBy { client.messages().create(messageParams()) }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(error)
        assertThatThrownBy { client.async().messages().create(messageParams()).join() }
            .cause()
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(error)
        client.close()
    }

    @Test
    fun authorizeRequestAlreadyAuthorized() {
        val backend = createBackend()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://$GC_REGION-aiplatform.googleapis.com/path1/path2")
                .addPathSegment("path-1")
                .putQueryParam("param-1", "param-value-1")
                .putHeader("content-type", "on/request")
                .putHeader("X-Test", "header-value")
                .build()
        val authorizedRequest = backend.authorizeRequest(request)

        // A request that already carries an authorization header (e.g. added by an interceptor)
        // is passed through unchanged instead of being authorized again.
        assertThat(backend.authorizeRequest(authorizedRequest)).isSameAs(authorizedRequest)
    }

    @Test
    fun authorizeRequest() {
        val backend = createBackend()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://$GC_REGION-aiplatform.googleapis.com/path1/path2")
                .addPathSegment("path-1")
                .addPathSegment("path-2")
                .putQueryParam("param-1", "param-value-1a")
                .putQueryParam("param-1", "param-value-1b")
                .putQueryParam("param-2", "param-value-2")
                .putHeader("content-type", "on/request")
                .putHeader("X-Test", "header-value-a")
                .putHeader("X-Test", "header-value-b")
                .build()
        val authorizedRequest = backend.authorizeRequest(request)
        val headers = authorizedRequest.headers

        // Check that the authorized request contains all the same elements that
        // were in the original request plus the new authorization header.
        assertThat(authorizedRequest.method).isEqualTo(request.method)
        assertThat(authorizedRequest.baseUrl).isEqualTo(request.baseUrl)
        assertThat(authorizedRequest.body()).isEqualTo(request.body())

        assertThat(authorizedRequest.pathSegments.size).isEqualTo(2)
        assertThat(authorizedRequest.pathSegments[0]).isEqualTo("path-1")
        assertThat(authorizedRequest.pathSegments[1]).isEqualTo("path-2")

        // There is an assumption here that query parameters with multiple
        // values store those values in order of insertion. That assumption
        // holds for the current implementation.
        assertThat(authorizedRequest.queryParams.keys().size).isEqualTo(2)
        assertThat(authorizedRequest.queryParams.values("param-1").size).isEqualTo(2)
        assertThat(authorizedRequest.queryParams.values("param-1")[0]).isEqualTo("param-value-1a")
        assertThat(authorizedRequest.queryParams.values("param-1")[1]).isEqualTo("param-value-1b")
        assertThat(authorizedRequest.queryParams.values("param-2").size).isEqualTo(1)
        assertThat(authorizedRequest.queryParams.values("param-2")[0]).isEqualTo("param-value-2")

        assertThat(headers.names()).contains("content-type")
        assertThat(headers.values("content-type").size).isEqualTo(1)
        assertThat(headers.values("content-type")[0]).isEqualTo("on/request")

        // Check that headers with more than one value were properly preserved.
        // There is an assumption here that headers with multiple values store
        // those values in order of insertion. That assumption holds for the
        // current implementation.
        assertThat(headers.names()).contains("X-Test")
        assertThat(headers.values("X-Test").size).isEqualTo(2)
        assertThat(headers.values("X-Test")[0]).isEqualTo("header-value-a")
        assertThat(headers.values("X-Test")[1]).isEqualTo("header-value-b")

        // Check that the critical "Authorization" header was added and that its
        // "Bearer" value is the "accessToken" value captured in the backend's
        // Google credentials.
        assertThat(headers.names()).contains("Authorization")
        assertThat(headers.values("Authorization").size).isEqualTo(1)
        assertThat(headers.values("Authorization")[0]).isEqualTo("Bearer $ACCESS_TOKEN")
    }

    @Test
    fun errorOfFailedResponseShowsThePathThatWasSent() {
        withResponse("$MODEL_PATH:rawPredict", 529, "application/json", OVERLOADED) { client ->
            assertThatThrownBy { client.messages().create(messageParams()) }
                .isInstanceOf(AnthropicServiceException::class.java)
                .hasMessageContaining("path: $MODEL_PATH:rawPredict")
        }
    }

    @Test
    fun errorOfStreamErrorEventShowsThePathThatWasSent() {
        withResponse(
            "$MODEL_PATH:streamRawPredict",
            200,
            "text/event-stream",
            "event: error\ndata: $OVERLOADED\n\n",
        ) { client ->
            assertThatThrownBy {
                    client.messages().createStreaming(messageParams()).use {
                        it.stream().forEach {}
                    }
                }
                .isInstanceOf(AnthropicServiceException::class.java)
                .hasMessageContaining("path: $MODEL_PATH:streamRawPredict")
        }
    }

    private fun messageParams(): MessageCreateParams =
        MessageCreateParams.builder().model(MODEL_ID).maxTokens(1).addUserMessage("hello").build()

    /** Runs [block] with a client whose backend sends to a local server that answers [path]. */
    private fun withResponse(
        path: String,
        status: Int,
        contentType: String,
        body: String,
        block: (AnthropicClient) -> Unit,
    ) {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext(path) { exchange ->
            exchange.responseHeaders.add("Content-Type", contentType)
            exchange.sendResponseHeaders(status, 0)
            exchange.responseBody.use { it.write(body.toByteArray()) }
        }
        server.start()
        val client =
            AnthropicOkHttpClient.builder()
                .backend(
                    VertexBackend.builder()
                        .googleCredentials(createCredentials())
                        .project(GC_PROJECT)
                        .region(GC_REGION)
                        .baseUrl("http://127.0.0.1:${server.address.port}")
                        .build()
                )
                .maxRetries(0)
                .build()

        try {
            block(client)
        } finally {
            client.close()
            server.stop(0)
        }
    }

    private fun parseJson(jsonData: String): ObjectNode =
        jsonMapper().readValue(jsonData, ObjectNode::class.java)

    /**
     * @param jsonData The JSON data to add to the body of request. If `null` a body will not be
     *   added to the request. If not `null`, the data must represent a valid JSON model, even a
     *   minimal `{}`, or an error will occur.
     */
    private fun createRequest(jsonData: String?, vararg pathSegments: String): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.POST) // A method is required.
            .baseUrl("https://$GC_REGION-aiplatform.googleapis.com")
            .putHeader("anthropic-version", ANTHROPIC_VERSION)
            .addPathSegments(*pathSegments)
            .apply { jsonData?.let { body(json(jsonMapper(), parseJson(it))) } }
            .build()

    private fun createBackend(): VertexBackend =
        createBackend(createCredentials(), GC_REGION, GC_PROJECT)

    private fun createBackend(
        googleCredentials: GoogleCredentials,
        region: String,
        project: String,
    ): VertexBackend =
        VertexBackend.builder()
            .googleCredentials(googleCredentials)
            .region(region)
            .project(project)
            .build()

    private fun createCredentials(): GoogleCredentials =
        GoogleCredentials.create(AccessToken.newBuilder().setTokenValue(ACCESS_TOKEN).build())

    @ParameterizedTest
    @ValueSource(
        strings =
            [
                "",
                "-leading",
                "trailing-",
                "other.example.com#",
                "other.example.com?",
                "other.example.com/path",
                "user@other.example.com",
                "host:8443",
                "us central1",
            ]
    )
    fun baseUrlRejectsInvalidRegionHostLabel(invalidRegion: String) {
        val backend =
            VertexBackend.builder()
                .googleCredentials(createCredentials())
                .region(invalidRegion)
                .project(GC_PROJECT)
                .build()
        assertThatThrownBy { backend.baseUrl() }
            .isExactlyInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("`region` must be a valid single hostname label")
        assertThatThrownBy { AnthropicOkHttpClient.builder().backend(backend).build() }
            .isExactlyInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("`region` must be a valid single hostname label")
    }
}

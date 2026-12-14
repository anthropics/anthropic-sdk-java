package com.anthropic.foundry.backends

import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.json
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.databind.node.ObjectNode
import java.util.function.Supplier
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.Mockito

@ResourceLock("environment")
internal class FoundryBackendTest {
    companion object {
        // This is *not* a real API key.
        private const val MODEL_ID = "claude-45-sonnet"
        private const val API_KEY = "AKIAIOSFODNN7EXAMPLE"
        private const val TOKEN = "my-token"
        private const val RESOURCE = "my-resource"
        private const val CUSTOM_BASE_URL = "https://resource.example.com"

        private const val ENV_API_KEY = "ANTHROPIC_FOUNDRY_API_KEY"
        private const val ENV_RESOURCE = "ANTHROPIC_FOUNDRY_RESOURCE"
        private const val ENV_BASE_URL = "ANTHROPIC_FOUNDRY_BASE_URL"

        private val TOKEN_SUPPLIER: Supplier<String> = Supplier { TOKEN }

        @JvmStatic
        fun userProfilesPaths(): List<List<String>> =
            listOf(
                listOf("v1", "user_profiles"),
                listOf("v1", "user_profiles", "uprof_123"),
                listOf("v1", "user_profiles", "uprof_123", "enrollment_url"),
                listOf("v1", "user_profiles", "uprof_123", "action_urls"),
            )
    }

    @Test
    fun builderMissingEverything() {
        assertThatThrownBy { FoundryBackend.builder().build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
    }

    @Test
    fun builderMissingApiKeyAndBearerTokenSupplier() {
        assertThatThrownBy { FoundryBackend.builder().resource(RESOURCE).build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("`apiKey` or `bearerTokenSupplier` must be set.")
    }

    @Test
    fun builderMissingResourceAndBaseUrl() {
        assertThatThrownBy { FoundryBackend.builder().apiKey(API_KEY).build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("`resource` or `baseUrl` must be set.")
    }

    @Test
    fun builderApiKeyAndTokenSupplierMutuallyExclusive() {
        assertThatThrownBy {
                FoundryBackend.builder()
                    .apiKey(API_KEY)
                    .bearerTokenSupplier(TOKEN_SUPPLIER)
                    .resource(RESOURCE)
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("`apiKey` and `bearerTokenSupplier` cannot both be set.")
    }

    @Test
    fun builderResourceAndBaseUrlMutuallyExclusive() {
        assertThatThrownBy {
                FoundryBackend.builder()
                    .apiKey(API_KEY)
                    .resource(RESOURCE)
                    .baseUrl(CUSTOM_BASE_URL)
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("`resource` and `baseUrl` cannot both be set.")
    }

    @Test
    fun apiKeyExplicit() {
        val backend = createBackendWithApiKeyAndResource()

        assertThat(backend.apiKey).isEqualTo(API_KEY)
    }

    @Test
    fun bearerTokenSupplierExplicit() {
        val backend = createBackendWithTokenSupplierAndBaseUrl()

        assertThat(backend.bearerTokenSupplier).isNotNull
        assertThat(backend.bearerTokenSupplier!!.get()).isEqualTo(TOKEN)
    }

    @Test
    fun resourceInBaseUrl() {
        val backend = createBackendWithTokenSupplierAndResource()

        assertThat(backend.baseUrl()).isEqualTo("https://$RESOURCE.services.ai.azure.com/anthropic")
    }

    @Test
    fun baseUrlCustomHostOnly() {
        // Host-only base URLs (the form Java callers used before this contract was aligned with
        // the other SDKs) get the `/anthropic` prefix appended.
        val backend = createBackendWithApiKeyAndBaseUrl()

        assertThat(backend.baseUrl()).isEqualTo("$CUSTOM_BASE_URL/anthropic")
    }

    @Test
    fun baseUrlCustomWithAnthropicSuffix() {
        // The cross-SDK ANTHROPIC_FOUNDRY_BASE_URL form already carries `/anthropic` and is used
        // verbatim (no doubling).
        val backend =
            FoundryBackend.builder().apiKey(API_KEY).baseUrl("$CUSTOM_BASE_URL/anthropic").build()

        assertThat(backend.baseUrl()).isEqualTo("$CUSTOM_BASE_URL/anthropic")
    }

    @Test
    fun baseUrlCustomWithAnthropicSuffixAndTrailingSlash() {
        val backend =
            FoundryBackend.builder().apiKey(API_KEY).baseUrl("$CUSTOM_BASE_URL/anthropic/").build()

        assertThat(backend.baseUrl()).isEqualTo("$CUSTOM_BASE_URL/anthropic")
    }

    @Test
    fun fromEnvMissingApiKey() {
        assertThatThrownBy { mockBackendBuilder().withResourceEnvVar().fromEnv() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining(ENV_API_KEY)
    }

    @Test
    fun fromEnvWithApiKey() {
        val backend = mockBackendBuilder().withApiKeyEnvVar().withResourceEnvVar().fromEnv().build()

        assertThat(backend.apiKey).isEqualTo(API_KEY)
    }

    @Test
    fun fromEnvMissingResourceAndBaseUrl() {
        assertThatThrownBy { mockBackendBuilder().withApiKeyEnvVar().fromEnv() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("$ENV_RESOURCE and $ENV_BASE_URL")
    }

    @Test
    fun fromEnvWithBothResourceAndBaseUrl() {
        assertThatThrownBy {
                mockBackendBuilder()
                    .withApiKeyEnvVar()
                    .withResourceEnvVar()
                    .withBaseUrlEnvVar()
                    .fromEnv()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("$ENV_RESOURCE and $ENV_BASE_URL")
    }

    @Test
    fun fromEnvWithResource() {
        val backend = mockBackendBuilder().withApiKeyEnvVar().withResourceEnvVar().fromEnv().build()

        assertThat(backend.resource()).hasValue(RESOURCE)
    }

    @Test
    fun fromEnvWithBaseUrl() {
        val backend = mockBackendBuilder().withApiKeyEnvVar().withBaseUrlEnvVar().fromEnv().build()

        assertThat(backend.baseUrl()).isEqualTo("$CUSTOM_BASE_URL/anthropic")
        assertThat(backend.resource()).isEmpty
    }

    @Test
    fun prepareRequestNoPathSegments() {
        val backend = createBackendWithApiKeyAndResource()
        // Request does not contain any path segments.
        val request = createRequest("""{"model":"$MODEL_ID"}""")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Request missing all path segments")
    }

    @Test
    fun prepareRequestMissingV1() {
        val backend = createBackendWithApiKeyAndResource()
        // Request does not contain a "v1" path segment.
        val request1 = createRequest("""{"model":"$MODEL_ID"}""", "d1", "messages")

        assertThatThrownBy { backend.prepareRequest(request1, emptyMap()) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Expected first 'v1'")

        // Request contains a "v1" path segment, but not in first place.
        val request2 = createRequest("""{"model":"$MODEL_ID"}""", "messages", "v1")

        assertThatThrownBy { backend.prepareRequest(request2, emptyMap()) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Expected first 'v1'")
    }

    @Test
    fun prepareRequestMissingServiceName() {
        val backend = createBackendWithApiKeyAndResource()
        // Request does not contain a "messages" or other service path segment.
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Missing service name")
    }

    @Test
    fun prepareRequestUnsupportedServiceName() {
        val backend = createBackendWithApiKeyAndResource()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "not-messages")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Service is not supported for Foundry: not-messages")
    }

    @Test
    fun prepareRequestCompletionsAPIUnsupported() {
        val backend = createBackendWithApiKeyAndResource()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "complete")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Service is not supported for Foundry: complete")
    }

    @Test
    fun prepareRequestMessagesBatchesNotSupported() {
        val backend = createBackendWithApiKeyAndResource()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages", "batches")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Batch API is not supported")
    }

    @Test
    fun prepareRequestIsIdempotent() {
        // `prepareRequest` only validates the request, so a second call leaves it unchanged.
        val backend = createBackendWithApiKeyAndResource()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val once = backend.prepareRequest(request, emptyMap())
        val twice = backend.prepareRequest(once, emptyMap())

        assertThat(twice.pathSegments).isEqualTo(once.pathSegments)
        assertThat(twice.headers).isEqualTo(once.headers)
    }

    @Test
    fun prepareRequestKeepsVersionHeader() {
        // The client sets "anthropic-version" on every request; the backend must not touch it.
        val backend = createBackendWithApiKeyAndResource()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .putHeader("anthropic-version", "2024-01-01")
                .build()

        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(preparedRequest.headers.values("anthropic-version"))
            .containsExactly("2024-01-01")
    }

    @Test
    fun prepareRequestMessagesCountTokens() {
        val backend = createBackendWithApiKeyAndResource()
        // Model and streaming option should be ignored.
        val request =
            createRequest(
                """{"model":"$MODEL_ID", "stream":true}""",
                "v1",
                "messages",
                "count_tokens",
            )
        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(preparedRequest.pathSegments).containsExactly("v1", "messages", "count_tokens")
    }

    @Test
    fun prepareRequestMessages() {
        val backend = createBackendWithApiKeyAndResource()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(preparedRequest.pathSegments).containsExactly("v1", "messages")
    }

    @Test
    fun prepareRequestSkills() {
        val backend = createBackendWithApiKeyAndResource()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "skills")
        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(preparedRequest.pathSegments).containsExactly("v1", "skills")
    }

    @Test
    fun prepareRequestFiles() {
        val backend = createBackendWithApiKeyAndResource()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "files")
        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(preparedRequest.pathSegments).containsExactly("v1", "files")
    }

    @ParameterizedTest
    @MethodSource("userProfilesPaths")
    fun prepareRequestUserProfiles(pathSegments: List<String>) {
        val backend = createBackendWithApiKeyAndResource()
        val request = createRequest(null, *pathSegments.toTypedArray())

        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(preparedRequest.pathSegments).containsExactlyElementsOf(pathSegments)
    }

    @Test
    fun authorizeRequestAlreadyAuthorizedWithApiKey() {
        val backend = createBackendWithApiKeyAndResource()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("$CUSTOM_BASE_URL/path1/path2")
                .addPathSegment("path-1")
                .putQueryParam("param-1", "param-value-1")
                .putHeader("content-type", "on/request")
                .putHeader("X-Test", "header-value")
                .build()
        val authorizedRequest = backend.authorizeRequest(request)

        // A request that already carries an auth header (e.g. added by an interceptor) is passed
        // through unchanged instead of being authorized again.
        assertThat(backend.authorizeRequest(authorizedRequest)).isSameAs(authorizedRequest)
    }

    @Test
    fun authorizeRequestAlreadyAuthorizedWithBearerToken() {
        val backend = createBackendWithTokenSupplierAndResource()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("$CUSTOM_BASE_URL/path1/path2")
                .addPathSegment("path-1")
                .putQueryParam("param-1", "param-value-1")
                .putHeader("content-type", "on/request")
                .putHeader("X-Test", "header-value")
                .build()
        val authorizedRequest = backend.authorizeRequest(request)

        // A request that already carries an auth header (e.g. added by an interceptor) is passed
        // through unchanged instead of being authorized again.
        assertThat(backend.authorizeRequest(authorizedRequest)).isSameAs(authorizedRequest)
    }

    @Test
    fun authorizeRequestApiKey() {
        val backend = createBackendWithApiKeyAndResource()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("$CUSTOM_BASE_URL/path1/path2")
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

        // Check that the authorized request contains all the same elements that were in the
        // original request plus the new authorization header.
        assertThat(authorizedRequest.method).isEqualTo(request.method)
        assertThat(authorizedRequest.baseUrl).isEqualTo(request.baseUrl)
        assertThat(authorizedRequest.body()).isEqualTo(request.body())

        assertThat(authorizedRequest.pathSegments.size).isEqualTo(2)
        assertThat(authorizedRequest.pathSegments[0]).isEqualTo("path-1")
        assertThat(authorizedRequest.pathSegments[1]).isEqualTo("path-2")

        // There is an assumption here that query parameters with multiple values store those values
        // in order of insertion. That assumption holds for the current implementation.
        assertThat(authorizedRequest.queryParams.keys().size).isEqualTo(2)
        assertThat(authorizedRequest.queryParams.values("param-1").size).isEqualTo(2)
        assertThat(authorizedRequest.queryParams.values("param-1")[0]).isEqualTo("param-value-1a")
        assertThat(authorizedRequest.queryParams.values("param-1")[1]).isEqualTo("param-value-1b")
        assertThat(authorizedRequest.queryParams.values("param-2").size).isEqualTo(1)
        assertThat(authorizedRequest.queryParams.values("param-2")[0]).isEqualTo("param-value-2")

        assertThat(headers.names()).contains("content-type")
        assertThat(headers.values("content-type").size).isEqualTo(1)
        assertThat(headers.values("content-type")[0]).isEqualTo("on/request")

        // Check that headers with more than one value were properly preserved. There is an
        // assumption here that headers with multiple values store those values in order of
        // insertion. That assumption holds for the current implementation.
        assertThat(headers.names()).contains("X-Test")
        assertThat(headers.values("X-Test").size).isEqualTo(2)
        assertThat(headers.values("X-Test")[0]).isEqualTo("header-value-a")
        assertThat(headers.values("X-Test")[1]).isEqualTo("header-value-b")

        // Check that the critical "x-api-key" header was added and that its value is the API key.
        assertThat(headers.names()).contains("x-api-key")
        assertThat(headers.values("x-api-key").size).isEqualTo(1)
        assertThat(headers.values("x-api-key")[0]).isEqualTo(API_KEY)
    }

    @Test
    fun authorizeRequestBearerTokenSupplier() {
        val backend = createBackendWithTokenSupplierAndResource()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("$CUSTOM_BASE_URL/path1/path2")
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

        // Check that the authorized request contains all the same elements that were in the
        // original request plus the new authorization header.
        assertThat(authorizedRequest.method).isEqualTo(request.method)
        assertThat(authorizedRequest.baseUrl).isEqualTo(request.baseUrl)
        assertThat(authorizedRequest.body()).isEqualTo(request.body())

        assertThat(authorizedRequest.pathSegments.size).isEqualTo(2)
        assertThat(authorizedRequest.pathSegments[0]).isEqualTo("path-1")
        assertThat(authorizedRequest.pathSegments[1]).isEqualTo("path-2")

        // There is an assumption here that query parameters with multiple values store those values
        // in order of insertion. That assumption holds for the current implementation.
        assertThat(authorizedRequest.queryParams.keys().size).isEqualTo(2)
        assertThat(authorizedRequest.queryParams.values("param-1").size).isEqualTo(2)
        assertThat(authorizedRequest.queryParams.values("param-1")[0]).isEqualTo("param-value-1a")
        assertThat(authorizedRequest.queryParams.values("param-1")[1]).isEqualTo("param-value-1b")
        assertThat(authorizedRequest.queryParams.values("param-2").size).isEqualTo(1)
        assertThat(authorizedRequest.queryParams.values("param-2")[0]).isEqualTo("param-value-2")

        assertThat(headers.names()).contains("content-type")
        assertThat(headers.values("content-type").size).isEqualTo(1)
        assertThat(headers.values("content-type")[0]).isEqualTo("on/request")

        // Check that headers with more than one value were properly preserved. There is an
        // assumption here that headers with multiple values store those values in order of
        // insertion. That assumption holds for the current implementation.
        assertThat(headers.names()).contains("X-Test")
        assertThat(headers.values("X-Test").size).isEqualTo(2)
        assertThat(headers.values("X-Test")[0]).isEqualTo("header-value-a")
        assertThat(headers.values("X-Test")[1]).isEqualTo("header-value-b")

        // Check that the critical "Authorization" header was added and that its "Bearer" value is
        // the value from the bearer token supplier.
        assertThat(headers.names()).contains("Authorization")
        assertThat(headers.values("Authorization").size).isEqualTo(1)
        assertThat(headers.values("Authorization")[0]).isEqualTo("Bearer $TOKEN")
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
            .baseUrl("https://$RESOURCE.services.ai.azure.com/anthropic")
            .addPathSegments(*pathSegments)
            .apply { jsonData?.let { body(json(jsonMapper(), parseJson(it))) } }
            .build()

    private fun createBackendWithApiKeyAndResource(): FoundryBackend =
        createBackend(apiKey = API_KEY, resource = RESOURCE)

    private fun createBackendWithApiKeyAndBaseUrl(): FoundryBackend =
        createBackend(apiKey = API_KEY, baseUrl = CUSTOM_BASE_URL)

    private fun createBackendWithTokenSupplierAndResource(): FoundryBackend =
        createBackend(bearerTokenSupplier = TOKEN_SUPPLIER, resource = RESOURCE)

    private fun createBackendWithTokenSupplierAndBaseUrl(): FoundryBackend =
        createBackend(bearerTokenSupplier = TOKEN_SUPPLIER, baseUrl = CUSTOM_BASE_URL)

    private inline fun <T, R> R.applyIfNotNull(value: T?, block: R.(T) -> R): R =
        if (value != null) block(value) else this

    private fun createBackend(
        apiKey: String? = null,
        bearerTokenSupplier: Supplier<String>? = null,
        resource: String? = null,
        baseUrl: String? = null,
    ): FoundryBackend =
        FoundryBackend.builder()
            .applyIfNotNull(apiKey) { apiKey(it) }
            .applyIfNotNull(bearerTokenSupplier) { bearerTokenSupplier(it) }
            .applyIfNotNull(resource) { resource(it) }
            .applyIfNotNull(baseUrl) { baseUrl(it) }
            .build()

    private fun mockBackendBuilder(): FoundryBackend.Builder = Mockito.spy(FoundryBackend.builder())

    private fun FoundryBackend.Builder.withApiKeyEnvVar(apiKey: String = API_KEY) = apply {
        Mockito.doReturn(apiKey).`when`(this).getEnv(ENV_API_KEY)
    }

    private fun FoundryBackend.Builder.withResourceEnvVar(resource: String = RESOURCE) = apply {
        Mockito.doReturn(resource).`when`(this).getEnv(ENV_RESOURCE)
    }

    private fun FoundryBackend.Builder.withBaseUrlEnvVar(baseUrl: String = CUSTOM_BASE_URL) =
        apply {
            Mockito.doReturn(baseUrl).`when`(this).getEnv(ENV_BASE_URL)
        }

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
                "my resource",
            ]
    )
    fun baseUrlRejectsInvalidResourceHostLabel(invalidResource: String) {
        val backend = FoundryBackend.builder().apiKey(API_KEY).resource(invalidResource).build()
        assertThatThrownBy { backend.baseUrl() }
            .isExactlyInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("`resource` must be a valid single hostname label")
    }
}

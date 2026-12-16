package com.anthropic.credentials

import com.anthropic.config.writeSecret
import com.anthropic.core.JsonMissing
import com.anthropic.core.RequestOptions
import com.anthropic.core.auth.AccessToken
import com.anthropic.core.http.HttpClient
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.AnthropicIoException
import com.anthropic.errors.UnexpectedStatusCodeException
import com.anthropic.internal.config.CachedTokenData
import com.anthropic.internal.config.CredentialsCache
import com.anthropic.internal.credentials.UserOAuthCredentials
import com.fasterxml.jackson.core.JsonProcessingException
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import java.nio.file.Path
import java.time.Instant
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.ExecutionException
import java.util.concurrent.Executors
import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.TimeUnit
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

internal class UserOAuthCredentialsTest {

    // ------- Externally-rotated mode (clientId == null) -------

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun externallyRotated_returnsTokenVerbatim(async: Boolean, @TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        val expiresAt = Instant.now().plusSeconds(3600).epochSecond
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "sidecar-token",
                expiresAt = expiresAt,
                refreshToken = null,
            )
        )

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = null,
                httpClient = null,
                jsonMapper = jsonMapper(),
            )

        val token = creds.get("https://api.anthropic.com", null, async)

        assertThat(token.token).isEqualTo("sidecar-token")
        assertThat(token.expiresAt).isEqualTo(Instant.ofEpochSecond(expiresAt))
    }

    @Test
    fun externallyRotated_returnsExpiredTokenVerbatim(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        val expiresAt = Instant.now().minusSeconds(60).epochSecond
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired-sidecar-token",
                expiresAt = expiresAt,
                refreshToken = null,
            )
        )

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = null,
                httpClient = null,
                jsonMapper = jsonMapper(),
            )

        // Sidecar owns rotation; the SDK must not second-guess an expired value.
        val token = creds.get("https://api.anthropic.com", null)

        assertThat(token.token).isEqualTo("expired-sidecar-token")
    }

    @Test
    fun externallyRotated_neverCallsHttpClient(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "t",
                expiresAt = Instant.now().plusSeconds(60).epochSecond,
                refreshToken = null,
            )
        )
        var called = false
        val nonCallingClient = MockHttpClient { _ ->
            called = true
            error("HTTP client must not be used in externally-rotated mode")
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = null,
                httpClient = nonCallingClient,
                jsonMapper = jsonMapper(),
            )

        creds.get("https://api.anthropic.com", null)

        assertThat(called).isFalse()
    }

    @Test
    fun missingFile_throws(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("missing.json")
        val cache = CredentialsCache(credFile, jsonMapper())

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = null,
                httpClient = null,
                jsonMapper = jsonMapper(),
            )

        assertThatThrownBy { creds.get("https://api.anthropic.com", null) }
            .isInstanceOf(AnthropicException::class.java)
            .hasMessageContaining("missing or unreadable")
    }

    @Test
    fun missingAccessTokenField_throws(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("partial.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(CachedTokenData(type = "access_token"))

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = null,
                httpClient = null,
                jsonMapper = jsonMapper(),
            )

        assertThatThrownBy { creds.get("https://api.anthropic.com", null) }
            .isInstanceOf(AnthropicException::class.java)
            .hasMessageContaining("missing 'access_token'")
    }

    @Test
    fun clientIdWithoutHttpClient_failsInit(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())

        assertThatThrownBy {
                UserOAuthCredentials(
                    credentialsCache = cache,
                    profileName = "default",
                    clientId = "client_abc",
                    httpClient = null,
                    jsonMapper = jsonMapper(),
                )
            }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessageContaining("client_id configured but no HttpClient")
    }

    // ------- SDK-refresh mode (clientId set) -------

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_freshTokenReturnsCached_noHttp(async: Boolean, @TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        val expiresAt = Instant.now().plusSeconds(3600).epochSecond
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "fresh",
                expiresAt = expiresAt,
                refreshToken = "rt",
            )
        )
        var called = false
        val client = MockHttpClient { _ ->
            called = true
            error("should not be called")
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        val token = creds.get("https://api.anthropic.com", null, async)

        assertThat(token.token).isEqualTo("fresh")
        assertThat(called).isFalse()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_expiredTokenTriggersRefresh(async: Boolean, @TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt-old",
            )
        )
        val client = MockHttpClient { _ ->
            createResponse(
                200,
                """{"access_token": "refreshed", "expires_in": 3600, "refresh_token": "rt-new"}""",
            )
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        val token = creds.get("https://api.anthropic.com", null, async)

        assertThat(token.token).isEqualTo("refreshed")
        assertThat(token.expiresAt).isNotNull
        val roundTrip = cache.readRecord()
        assertThat(roundTrip!!.accessToken).isEqualTo("refreshed")
        assertThat(roundTrip.refreshToken).isEqualTo("rt-new")
        assertThat(roundTrip.type).isEqualTo("oauth_token")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_rejectedTokenTriggersRefresh(async: Boolean, @TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "still-fresh",
                expiresAt = Instant.now().plusSeconds(3600).epochSecond,
                refreshToken = "rt",
            )
        )
        val client = MockHttpClient { _ ->
            createResponse(200, """{"access_token": "force-refreshed", "expires_in": 3600}""")
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        val token = creds.get("https://api.anthropic.com", AccessToken("still-fresh"), async)

        assertThat(token.token).isEqualTo("force-refreshed")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_rejectedTokenReplacedInFile_noHttp(async: Boolean, @TempDir tempDir: Path) {
        val cache = CredentialsCache(tempDir.resolve("creds.json"), jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "oauth_token",
                accessToken = "newer",
                expiresAt = Instant.now().plusSeconds(3600).epochSecond,
                refreshToken = "rt-newer",
            )
        )
        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = MockHttpClient { _ -> error("must not refresh") },
                jsonMapper = jsonMapper(),
            )

        val token = creds.get("https://api.anthropic.com", AccessToken("rejected"), async)

        assertThat(token.token).isEqualTo("newer")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_rejectedTokenReplacedByExpiredTokenTriggersRefresh(
        async: Boolean,
        @TempDir tempDir: Path,
    ) {
        val cache = CredentialsCache(tempDir.resolve("creds.json"), jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "oauth_token",
                accessToken = "newer-but-expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt-newer",
            )
        )
        val requestBodies = mutableListOf<String>()
        val client = MockHttpClient { request ->
            requestBodies.add(extractBody(request))
            createResponse(200, """{"access_token": "refreshed", "expires_in": 3600}""")
        }
        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        val token = creds.get("https://api.anthropic.com", AccessToken("rejected"), async)

        assertThat(token.token).isEqualTo("refreshed")
        assertThat(requestBodies.single()).contains(""""refresh_token":"rt-newer"""")
    }

    @Test
    fun refreshMode_missingRefreshTokenThrows(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "at",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = null,
            )
        )
        var called = false
        val client = MockHttpClient { _ ->
            called = true
            error("should not be called")
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        assertThatThrownBy { creds.get("https://api.anthropic.com", null) }
            .isInstanceOf(AnthropicException::class.java)
            .hasMessageContaining("missing 'refresh_token'")
        assertThat(called).isFalse()
    }

    @Test
    fun refreshMode_serverOmitsRefreshToken_preservesOld(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt-kept",
            )
        )
        val client = MockHttpClient { _ ->
            createResponse(200, """{"access_token": "refreshed", "expires_in": 3600}""")
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        creds.get("https://api.anthropic.com", null)

        val roundTrip = cache.readRecord()
        assertThat(roundTrip!!.refreshToken).isEqualTo("rt-kept")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_keepsOtherFields(async: Boolean, @TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val saved =
            mapOf(
                "version" to "1.0",
                "type" to "oauth_token",
                "access_token" to "expired",
                "expires_at" to 1000,
                "refresh_token" to "rt-old",
                "scope" to "user:inference org:admin",
                "organization_uuid" to "org-uuid",
                "organization_name" to "Org Name",
                "account_email" to "user@example.com",
                "workspace_id" to "wrkspc_1",
                "workspace_name" to "Workspace Name",
                "unknown" to mapOf("list" to listOf(1, null, 1.5)),
            )
        credFile.writeSecret(jsonMapper().writeValueAsString(saved))
        val client = MockHttpClient { _ ->
            createResponse(
                200,
                """{"access_token": "refreshed", "expires_in": 3600, "refresh_token": "rt-new"}""",
            )
        }
        val creds =
            UserOAuthCredentials(
                credentialsCache = CredentialsCache(credFile, jsonMapper()),
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        val token = creds.get("https://api.anthropic.com", null, async)

        assertThat(jsonMapper().readValue(credFile.toFile(), Map::class.java))
            .isEqualTo(
                saved +
                    mapOf(
                        "access_token" to "refreshed",
                        "expires_at" to token.expiresAt!!.epochSecond.toInt(),
                        "refresh_token" to "rt-new",
                    )
            )
    }

    @Test
    fun refreshMode_serverOmitsExpiresIn_usesDefault(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt",
            )
        )
        val before = Instant.now()
        val client = MockHttpClient { _ ->
            createResponse(200, """{"access_token": "refreshed"}""")
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        val token = creds.get("https://api.anthropic.com", null)

        assertThat(token.expiresAt).isNotNull
        assertThat(token.expiresAt!!.epochSecond)
            .isBetween(
                before.plusSeconds(3600).epochSecond,
                Instant.now().plusSeconds(3600).epochSecond,
            )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_non2xxThrowsUnexpectedStatusCodeException(
        async: Boolean,
        @TempDir tempDir: Path,
    ) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt",
            )
        )
        val client = MockHttpClient { _ -> createResponse(401, """{"error": "invalid_grant"}""") }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        if (async) {
            assertThatThrownBy {
                    creds.getAsync("https://api.anthropic.com", null) { it.run() }.get()
                }
                .hasCauseInstanceOf(com.anthropic.errors.UnexpectedStatusCodeException::class.java)
        } else {
            assertThatThrownBy { creds.get("https://api.anthropic.com", null) }
                .isInstanceOf(com.anthropic.errors.UnexpectedStatusCodeException::class.java)
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_connectionDropsThrowsIoException(async: Boolean, @TempDir tempDir: Path) {
        val response = DroppedResponse(200)

        assertThatThrownBy { refresh(response, async, tempDir) }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(response.error)
        assertThat(response.closed).isTrue()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_bodyIsNotJsonThrowsJacksonException(async: Boolean, @TempDir tempDir: Path) {
        assertThatThrownBy { refresh(createResponse(200, "not json"), async, tempDir) }
            .isInstanceOf(JsonProcessingException::class.java)
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun refreshMode_connectionDropsDuringErrorBodyThrowsStatus(
        async: Boolean,
        @TempDir tempDir: Path,
    ) {
        val response = DroppedResponse(400)

        assertThatThrownBy { refresh(response, async, tempDir) }
            .isInstanceOfSatisfying(UnexpectedStatusCodeException::class.java) { e ->
                assertThat(e.statusCode()).isEqualTo(400)
                assertThat(e.body()).isEqualTo(JsonMissing.of())
            }
        assertThat(response.closed).isTrue()
    }

    @Test
    fun refreshMode_2xxMissingAccessTokenThrows(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt",
            )
        )
        val client = MockHttpClient { _ -> createResponse(200, """{"expires_in": 3600}""") }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        assertThatThrownBy { creds.get("https://api.anthropic.com", null) }
            .isInstanceOf(com.anthropic.errors.UnexpectedStatusCodeException::class.java)
    }

    @Test
    fun refreshMode_2xxWhitespaceAccessTokenThrows(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt",
            )
        )
        val client = MockHttpClient { _ ->
            createResponse(200, """{"access_token": "   ", "expires_in": 3600}""")
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        assertThatThrownBy { creds.get("https://api.anthropic.com", null) }
            .isInstanceOf(com.anthropic.errors.UnexpectedStatusCodeException::class.java)
    }

    @Test
    fun refreshMode_httpRequestShape(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt-abc",
            )
        )
        var captured: HttpRequest? = null
        val client = MockHttpClient { req ->
            captured = req
            createResponse(200, """{"access_token": "x", "expires_in": 3600}""")
        }

        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        creds.get("https://api.anthropic.com", null)

        assertThat(captured).isNotNull
        assertThat(captured!!.method).isEqualTo(com.anthropic.core.http.HttpMethod.POST)
        assertThat(captured!!.pathSegments).containsExactly("v1", "oauth", "token")
        assertThat(captured!!.headers.values("Content-Type")).contains("application/json")
        val beta = captured!!.headers.values("anthropic-beta").joinToString(",")
        assertThat(beta).isEqualTo("oauth-2025-04-20")
        assertThat(beta).doesNotContain("oidc-federation-2026-04-01")

        val body = extractBody(captured!!)
        val parsed = jsonMapper().readValue(body, Map::class.java)
        assertThat(parsed["grant_type"]).isEqualTo("refresh_token")
        assertThat(parsed["refresh_token"]).isEqualTo("rt-abc")
        assertThat(parsed["client_id"]).isEqualTo("client_abc")
    }

    @Test
    fun refreshMode_writeBackFailurePropagates(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("creds.json")
        val realCache = CredentialsCache(credFile, jsonMapper())
        realCache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt",
            )
        )
        val failingCache =
            object : CredentialsCache(credFile, jsonMapper()) {
                override fun writeRecord(record: CachedTokenData) {
                    throw AnthropicException("simulated disk failure")
                }
            }

        val client = MockHttpClient { _ ->
            createResponse(200, """{"access_token": "x", "expires_in": 3600}""")
        }
        val creds =
            UserOAuthCredentials(
                credentialsCache = failingCache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        assertThatThrownBy { creds.get("https://api.anthropic.com", null) }
            .isInstanceOf(AnthropicException::class.java)
            .hasMessageContaining("simulated disk failure")
    }

    @Test
    fun refreshMode_readsResponseAndWritesCacheInExecutorAsync(@TempDir tempDir: Path) {
        val executor = Executors.newSingleThreadExecutor { Thread(it, "executor") }
        val continuationChained = CompletableFuture<Void?>()
        val stepThreadNames = CopyOnWriteArrayList<Pair<String, String>>()
        val credFile = tempDir.resolve("creds.json")
        CredentialsCache(credFile, jsonMapper())
            .writeRecord(
                CachedTokenData(
                    type = "access_token",
                    accessToken = "expired",
                    expiresAt = Instant.now().minusSeconds(60).epochSecond,
                    refreshToken = "rt",
                )
            )
        val cache =
            object : CredentialsCache(credFile, jsonMapper()) {
                override fun writeRecord(record: CachedTokenData) {
                    stepThreadNames += "write" to Thread.currentThread().name
                }
            }
        val response =
            createResponse(200, """{"access_token": "x", "expires_in": 3600}""") {
                stepThreadNames += "response body" to Thread.currentThread().name
            }
        val client =
            object : HttpClient {
                override fun execute(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse = throw UnsupportedOperationException()

                override fun executeAsync(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): CompletableFuture<HttpResponse> {
                    val future = CompletableFuture<HttpResponse>()
                    Thread(
                            {
                                continuationChained.join()
                                future.complete(response)
                            },
                            "http-client",
                        )
                        .start()
                    return future
                }

                override fun close() {}
            }
        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = client,
                jsonMapper = jsonMapper(),
            )

        val token = creds.getAsync("https://api.anthropic.com", null, executor)
        continuationChained.complete(null)

        assertThat(token.get(1, TimeUnit.MINUTES).token).isEqualTo("x")
        assertThat(stepThreadNames)
            .containsExactly("response body" to "executor", "write" to "executor")
        executor.shutdown()
    }

    @Test
    fun refreshMode_closesResponseWhenExecutorRejectsAsync(@TempDir tempDir: Path) {
        val cache = CredentialsCache(tempDir.resolve("creds.json"), jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt",
            )
        )
        val response = mock<HttpResponse>()
        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = MockHttpClient { response },
                jsonMapper = jsonMapper(),
            )

        val token =
            creds.getAsync("https://api.anthropic.com", null) { throw RejectedExecutionException() }

        assertThatThrownBy { token.get() }
            .hasCauseInstanceOf(RejectedExecutionException::class.java)
        verify(response).close()
    }

    // ------- Test helpers -------

    private fun UserOAuthCredentials.get(baseUrl: String, rejected: AccessToken?, async: Boolean) =
        if (async) getAsync(baseUrl, rejected) { it.run() }.get() else get(baseUrl, rejected)

    private fun extractBody(request: HttpRequest): String {
        val body = request.body().getOrNull() ?: return ""
        val outputStream = java.io.ByteArrayOutputStream()
        body.writeTo(outputStream)
        return outputStream.toString("UTF-8")
    }

    private fun createResponse(
        statusCode: Int,
        body: String,
        onBody: () -> Unit = {},
    ): HttpResponse {
        return object : HttpResponse {
            override fun statusCode() = statusCode

            override fun headers() = com.anthropic.core.http.Headers.builder().build()

            override fun body(): InputStream {
                onBody()
                return ByteArrayInputStream(body.toByteArray())
            }

            override fun close() {}
        }
    }

    private fun refresh(response: HttpResponse, async: Boolean, tempDir: Path): AccessToken {
        val cache = CredentialsCache(tempDir.resolve("creds.json"), jsonMapper())
        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "expired",
                expiresAt = Instant.now().minusSeconds(60).epochSecond,
                refreshToken = "rt",
            )
        )
        val creds =
            UserOAuthCredentials(
                credentialsCache = cache,
                profileName = "default",
                clientId = "client_abc",
                httpClient = MockHttpClient { _ -> response },
                jsonMapper = jsonMapper(),
            )
        try {
            return creds.get("https://api.anthropic.com", null, async)
        } catch (e: ExecutionException) {
            throw checkNotNull(e.cause)
        }
    }

    private class DroppedResponse(private val statusCode: Int) : HttpResponse {
        val error = IOException("Connection reset")
        var closed = false

        override fun statusCode() = statusCode

        override fun headers() = com.anthropic.core.http.Headers.builder().build()

        override fun body(): InputStream =
            object : InputStream() {
                override fun read(): Int = throw error
            }

        override fun close() {
            closed = true
        }
    }

    private class MockHttpClient(private val syncHandler: (HttpRequest) -> HttpResponse) :
        HttpClient {
        override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse {
            assertThat(requestOptions.followRedirects()).hasValue(false)
            return syncHandler(request)
        }

        override fun executeAsync(
            request: HttpRequest,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            CompletableFuture.completedFuture(execute(request, requestOptions))

        override fun close() {}
    }
}

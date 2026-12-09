package com.anthropic.googlecloud.backends

import com.anthropic.backends.Backend
import com.anthropic.client.AnthropicClient
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.errors.AnthropicIoException
import com.anthropic.models.messages.MessageCreateParams
import com.google.auth.oauth2.AccessToken
import com.google.auth.oauth2.GoogleCredentials
import com.google.auth.oauth2.ServiceAccountCredentials
import java.net.SocketException
import java.nio.file.Files
import java.nio.file.Paths
import java.util.concurrent.CompletionException
import java.util.concurrent.CopyOnWriteArrayList
import java.util.function.Supplier
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatNoException
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.assertj.core.api.Assertions.catchThrowable
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.MethodSource
import org.mockito.Mockito

@ResourceLock("environment")
internal class GoogleCloudBackendTest {
    companion object {
        private const val TOKEN = "test-google-token"
        private const val PROJECT = "test-project"
        private const val LOCATION = "us-central1"
        private const val WORKSPACE_ID = "ws-12345"
        private const val CUSTOM_BASE_URL = "https://gateway.example.com/v1"

        private const val GATEWAY_URL = "https://claude.googleapis.com/v1"
        private const val WORKSPACE_BASE_URL =
            "$GATEWAY_URL/projects/$PROJECT/locations/$LOCATION/workspaces/$WORKSPACE_ID/invoke"
        private const val ORGANIZATION_BASE_URL =
            "$GATEWAY_URL/projects/$PROJECT/locations/$LOCATION/claudeOrganization/invoke"
        private const val ORGANIZATION_PATH = "/v1/organizations/workspaces"
        private const val USER_PROFILES_PATH = "/v1/user_profiles"
        private const val USER_PROFILE_ID = "uprof_123"

        private val ORGANIZATION_ROUTE_FAMILIES =
            setOf("compliance", "organizations", "user_profiles")
        private val WORKSPACE_ROUTE_FAMILIES =
            setOf(
                "agents",
                "deployment_runs",
                "deployments",
                "dreams",
                "environments",
                "files",
                "memory_stores",
                "messages",
                "models",
                "sessions",
                "skills",
                "tunnels",
                "vaults",
            )
        private val ROUTE_FAMILY = Regex("""\.addPathSegments\(\s*"v1",\s*"([^"]+)"""")

        private const val ENV_PROJECT = "ANTHROPIC_GOOGLE_CLOUD_PROJECT"
        private const val ENV_PROJECT_FALLBACK = "GOOGLE_CLOUD_PROJECT"
        private const val ENV_LOCATION = "ANTHROPIC_GOOGLE_CLOUD_LOCATION"
        private const val ENV_WORKSPACE_ID = "ANTHROPIC_GOOGLE_CLOUD_WORKSPACE_ID"
        private const val ENV_BASE_URL = "ANTHROPIC_GOOGLE_CLOUD_BASE_URL"

        private val TOKEN_SUPPLIER: Supplier<String> = Supplier { TOKEN }

        private val MESSAGE_PARAMS =
            MessageCreateParams.builder()
                .model("claude-haiku-4-5")
                .maxTokens(16)
                .addUserMessage("hi")
                .build()

        @JvmStatic fun organizationRouteFamilies() = ORGANIZATION_ROUTE_FAMILIES

        @JvmStatic fun workspaceRouteFamilies() = WORKSPACE_ROUTE_FAMILIES
    }

    // ---------------------------------------------------------------------------------------------
    // Builder validation
    // ---------------------------------------------------------------------------------------------

    @Test
    fun builderMissingEverything() {
        assertThatThrownBy { GoogleCloudBackend.builder().build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("No Google credentials found")
    }

    @Test
    fun builderMissingWorkspaceIdBuilds() {
        val backend = createBackendWithoutWorkspaceId()

        assertThat(backend.workspaceId()).isEmpty
    }

    @Test
    fun builderMissingProject() {
        assertThatThrownBy {
                GoogleCloudBackend.builder()
                    .bearerTokenSupplier(TOKEN_SUPPLIER)
                    .workspaceId(WORKSPACE_ID)
                    .location(LOCATION)
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("No project found")
            .hasMessageContaining(ENV_PROJECT)
    }

    @Test
    fun builderMissingLocationDefaultsToGlobal() {
        val backend =
            GoogleCloudBackend.builder()
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .workspaceId(WORKSPACE_ID)
                .project(PROJECT)
                .build()

        assertThat(backend.location()).hasValue("global")
        assertThat(backend.baseUrl()).contains("/locations/global/")
    }

    @Test
    fun bearerTokenSupplierWinsOverGoogleCredentials() {
        val googleCredentials = Mockito.spy(credentials("creds-token"))
        val backend =
            GoogleCloudBackend.builder()
                .googleCredentials(googleCredentials)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .workspaceId(WORKSPACE_ID)
                .project(PROJECT)
                .location(LOCATION)
                .build()

        val authorized = backend.authorizeRequest(createRequest())

        assertThat(authorized.headers.values("Authorization")).containsExactly("Bearer $TOKEN")
        Mockito.verify(googleCredentials, Mockito.never()).refreshIfExpired()
        Mockito.verify(googleCredentials, Mockito.never()).accessToken
    }

    @Test
    fun builderSkipAuthAndCredentialsMutuallyExclusive() {
        assertThatThrownBy {
                GoogleCloudBackend.builder()
                    .skipAuth(true)
                    .googleCredentials(credentials())
                    .baseUrl(CUSTOM_BASE_URL)
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("`skipAuth` cannot be set together with")
    }

    // ---------------------------------------------------------------------------------------------
    // Precedence: arg > env > auto
    // ---------------------------------------------------------------------------------------------

    @Test
    fun projectArgBeatsEnv() {
        val builder = mockBuilder(project = "env-project", projectFallback = "fallback-project")
        val backend =
            builder
                .project(PROJECT)
                .location(LOCATION)
                .workspaceId(WORKSPACE_ID)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.project()).hasValue(PROJECT)
        // Lower tiers verifiably not consulted.
        Mockito.verify(builder, Mockito.never()).getEnv(ENV_PROJECT)
        Mockito.verify(builder, Mockito.never()).getEnv(ENV_PROJECT_FALLBACK)
    }

    @Test
    fun projectEnvBeatsFallbackEnv() {
        val backend =
            mockBuilder(project = "env-project", projectFallback = "fallback-project")
                .location(LOCATION)
                .workspaceId(WORKSPACE_ID)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.project()).hasValue("env-project")
    }

    @Test
    fun projectFallbackEnvUsedWhenPrimaryAbsent() {
        val backend =
            mockBuilder(projectFallback = "fallback-project")
                .location(LOCATION)
                .workspaceId(WORKSPACE_ID)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.project()).hasValue("fallback-project")
    }

    @Test
    fun projectFromServiceAccountCredentials() {
        val saCredentials = Mockito.mock(ServiceAccountCredentials::class.java)
        Mockito.`when`(saCredentials.projectId).thenReturn("sa-project")

        val backend =
            mockBuilder(adc = saCredentials)
                .location(LOCATION)
                .workspaceId(WORKSPACE_ID)
                .fromEnv()
                .build()

        assertThat(backend.project()).hasValue("sa-project")
    }

    @Test
    fun projectEnvBeatsServiceAccountCredentials() {
        val saCredentials = Mockito.mock(ServiceAccountCredentials::class.java)
        Mockito.`when`(saCredentials.projectId).thenReturn("sa-project")

        val backend =
            mockBuilder(project = "env-project", adc = saCredentials)
                .location(LOCATION)
                .workspaceId(WORKSPACE_ID)
                .fromEnv()
                .build()

        assertThat(backend.project()).hasValue("env-project")
    }

    @Test
    fun locationArgBeatsEnv() {
        val builder = mockBuilder(location = "env-location")
        val backend =
            builder
                .location(LOCATION)
                .project(PROJECT)
                .workspaceId(WORKSPACE_ID)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.location()).hasValue(LOCATION)
        Mockito.verify(builder, Mockito.never()).getEnv(ENV_LOCATION)
    }

    @Test
    fun locationFromEnv() {
        val backend =
            mockBuilder(location = "env-location")
                .project(PROJECT)
                .workspaceId(WORKSPACE_ID)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.location()).hasValue("env-location")
    }

    @Test
    fun workspaceIdArgBeatsEnv() {
        val backend =
            mockBuilder(workspaceId = "env-ws")
                .workspaceId(WORKSPACE_ID)
                .project(PROJECT)
                .location(LOCATION)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.workspaceId()).hasValue(WORKSPACE_ID)
    }

    @Test
    fun workspaceIdFromEnv() {
        val backend =
            mockBuilder(workspaceId = "env-ws")
                .project(PROJECT)
                .location(LOCATION)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.workspaceId()).hasValue("env-ws")
    }

    @Test
    fun baseUrlArgBeatsEnv() {
        val backend =
            mockBuilder(baseUrl = "https://env.example.com")
                .baseUrl(CUSTOM_BASE_URL)
                .workspaceId(WORKSPACE_ID)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.baseUrl()).isEqualTo(CUSTOM_BASE_URL)
    }

    @Test
    fun baseUrlFromEnv() {
        val backend =
            mockBuilder(baseUrl = "https://env.example.com")
                .workspaceId(WORKSPACE_ID)
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()

        assertThat(backend.baseUrl()).isEqualTo("https://env.example.com")
    }

    // ---------------------------------------------------------------------------------------------
    // Credentials precedence: token supplier > explicit creds > ADC
    // ---------------------------------------------------------------------------------------------

    @Test
    fun explicitCredentialsSuppressAdc() {
        val builder =
            mockBuilder(
                project = PROJECT,
                location = LOCATION,
                workspaceId = WORKSPACE_ID,
                adc = credentials("adc-token"),
            )
        val explicit = credentials("explicit-token")
        val backend = builder.googleCredentials(explicit).fromEnv().build()

        assertThat(backend.googleCredentials()).hasValue(explicit)
        Mockito.verify(builder, Mockito.never()).resolveApplicationDefault()
    }

    @Test
    fun bearerTokenSupplierSuppressesAdc() {
        val builder =
            mockBuilder(
                project = PROJECT,
                location = LOCATION,
                workspaceId = WORKSPACE_ID,
                adc = credentials("adc-token"),
            )
        val backend = builder.bearerTokenSupplier(TOKEN_SUPPLIER).fromEnv().build()

        assertThat(backend.bearerTokenSupplier()).isPresent
        assertThat(backend.googleCredentials()).isEmpty
        Mockito.verify(builder, Mockito.never()).resolveApplicationDefault()
    }

    @Test
    fun adcUsedWhenNoExplicitCredentials() {
        val adc = credentials("adc-token")
        val backend =
            mockBuilder(
                    project = PROJECT,
                    location = LOCATION,
                    workspaceId = WORKSPACE_ID,
                    adc = adc,
                )
                .fromEnv()
                .build()

        assertThat(backend.googleCredentials()).hasValue(adc)
    }

    @Test
    fun adcFailureWrapsAsIllegalStateException() {
        val builder =
            mockBuilder(project = PROJECT, location = LOCATION, workspaceId = WORKSPACE_ID)
        Mockito.doThrow(RuntimeException("no adc")).`when`(builder).resolveApplicationDefault()

        assertThatThrownBy { builder.fromEnv() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("Google OAuth2 credentials could not be resolved")
    }

    @Test
    fun bearerTokenSupplierWinsAtAuthorize() {
        val backend = createBackendWithTokenSupplier()
        val authorized = backend.authorizeRequest(createRequest())

        assertThat(authorized.headers.values("Authorization")).containsExactly("Bearer $TOKEN")
    }

    @Test
    fun throwsIoExceptionWhenConnectionDropsFetchingCredentials() {
        val error = SocketException("Connection reset")
        val credentials =
            object : GoogleCredentials() {
                override fun refreshAccessToken(): AccessToken = throw error
            }
        val client =
            createClient(
                GoogleCloudBackend.builder()
                    .googleCredentials(credentials)
                    .project(PROJECT)
                    .location(LOCATION)
                    .workspaceId(WORKSPACE_ID)
                    .build()
            )

        assertThatThrownBy { client.messages().create(MESSAGE_PARAMS) }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(error)
        assertThatThrownBy { client.async().messages().create(MESSAGE_PARAMS).join() }
            .cause()
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(error)
        client.close()
    }

    @Test
    fun googleCredentialsAtAuthorize() {
        val backend = createBackendWithCredentials()
        val authorized = backend.authorizeRequest(createRequest())

        assertThat(authorized.headers.values("Authorization")).containsExactly("Bearer $TOKEN")
    }

    // ---------------------------------------------------------------------------------------------
    // Credential isolation from the base Anthropic backend
    // ---------------------------------------------------------------------------------------------

    @Test
    fun isolationFromBaseClientEnv() {
        // Set the env vars the base client honours; they must NOT influence this backend at all.
        val builder =
            Mockito.spy(GoogleCloudBackend.builder()).also {
                Mockito.doReturn(null).`when`(it).getEnv(Mockito.anyString())
                Mockito.doReturn("sk-ant-ignored").`when`(it).getEnv("ANTHROPIC_API_KEY")
                Mockito.doReturn("ignored-auth").`when`(it).getEnv("ANTHROPIC_AUTH_TOKEN")
                Mockito.doReturn("https://ignored.example.com")
                    .`when`(it)
                    .getEnv("ANTHROPIC_BASE_URL")
                Mockito.doReturn(PROJECT).`when`(it).getEnv(ENV_PROJECT)
                Mockito.doReturn(LOCATION).`when`(it).getEnv(ENV_LOCATION)
                Mockito.doReturn(WORKSPACE_ID).`when`(it).getEnv(ENV_WORKSPACE_ID)
                Mockito.doReturn(credentials()).`when`(it).resolveApplicationDefault()
            }
        val backend = builder.fromEnv().build()

        val request = backend.authorizeRequest(backend.prepareRequest(createRequest(), emptyMap()))

        assertThat(request.headers.names()).doesNotContain("X-Api-Key")
        assertThat(request.headers.names()).doesNotContain("x-api-key")
        assertThat(request.headers.values("Authorization")).containsExactly("Bearer $TOKEN")
        assertThat(backend.baseUrl()).doesNotContain("ignored.example.com")
        Mockito.verify(builder, Mockito.never()).getEnv("ANTHROPIC_API_KEY")
        Mockito.verify(builder, Mockito.never()).getEnv("ANTHROPIC_AUTH_TOKEN")
        Mockito.verify(builder, Mockito.never()).getEnv("ANTHROPIC_BASE_URL")
    }

    // ---------------------------------------------------------------------------------------------
    // Base URL derivation
    // ---------------------------------------------------------------------------------------------

    @Test
    fun baseUrlDerivedFromProjectLocationAndWorkspaceId() {
        val backend = createBackendWithTokenSupplier()

        assertThat(backend.baseUrl())
            .isEqualTo(
                "https://claude.googleapis.com/v1" +
                    "/projects/$PROJECT/locations/$LOCATION/workspaces/$WORKSPACE_ID/invoke"
            )
    }

    @ParameterizedTest
    @CsvSource(
        "my-project, global, wrkspc_01AbCdEf",
        "example.com:my-project, us-central1, wrkspc_01AbCdEf",
        "a;b, c;d, e;f",
    )
    fun baseUrlDerivedKeepsRealValues(project: String, location: String, workspaceId: String) {
        val backend =
            RecordingBackend(createBackendWithTokenSupplier(project, location, workspaceId))
        val client = createClient(backend)
        val locationUrl = "$GATEWAY_URL/projects/$project/locations/$location"

        send { client.messages().create(MESSAGE_PARAMS) }
        send { client.beta().organization().workspaces().list() }

        assertThat(backend.urls())
            .containsExactly(
                "$locationUrl/workspaces/$workspaceId/invoke/v1/messages",
                "$locationUrl/claudeOrganization/invoke$ORGANIZATION_PATH",
            )
    }

    @ParameterizedTest
    @CsvSource(
        "a/b, a%2Fb",
        "w/../../x, w%2F..%2F..%2Fx",
        "w?x=1, w%3Fx%3D1",
        "w#x, w%23x",
        "a b, a%20b",
        "a+b, a%2Bb",
        "a%3Ab, a%253Ab",
        "a%3Bb, a%253Bb",
        "a;b, a;b",
        "...;x, ...;x",
        "x;.., x;..",
    )
    fun baseUrlDerivedPercentEncodesEachValue(value: String, encoded: String) {
        val backend = RecordingBackend(createBackendWithTokenSupplier(value, value, value))

        send { createClient(backend).messages().create(MESSAGE_PARAMS) }

        assertThat(backend.urls())
            .containsExactly(
                "$GATEWAY_URL/projects/$encoded/locations/$encoded/workspaces/$encoded" +
                    "/invoke/v1/messages"
            )
    }

    @ParameterizedTest
    @CsvSource(
        "., dot-segment",
        ".., dot-segment",
        "..;x, dot-segment",
        ".;x, dot-segment",
        "..;, dot-segment",
        "'', must be non-empty",
        ";x, must be non-empty",
        ";, must be non-empty",
        ";a=b, must be non-empty",
    )
    fun baseUrlDerivedBadSegmentThrows(segment: String, message: String) {
        val backends =
            listOf(
                createBackendWithTokenSupplier(project = segment),
                createBackendWithTokenSupplier(location = segment),
                createBackendWithTokenSupplier(workspaceId = segment),
                GoogleCloudBackend.builder()
                    .bearerTokenSupplier(TOKEN_SUPPLIER)
                    .project(segment)
                    .build(),
            )

        assertThat(backends).allSatisfy {
            assertThatThrownBy { createClient(it) }
                .isExactlyInstanceOf(IllegalStateException::class.java)
                .hasMessageContaining(message)
        }
    }

    @Test
    fun baseUrlDerivedWithDefaultLocation() {
        val backend =
            GoogleCloudBackend.builder()
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .project(PROJECT)
                .workspaceId(WORKSPACE_ID)
                .build()

        assertThat(backend.baseUrl())
            .isEqualTo(
                "https://claude.googleapis.com/v1" +
                    "/projects/$PROJECT/locations/global/workspaces/$WORKSPACE_ID/invoke"
            )
    }

    @Test
    fun baseUrlOverrideBeatsDerived() {
        val backend =
            GoogleCloudBackend.builder()
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .workspaceId(WORKSPACE_ID)
                .project(PROJECT)
                .location(LOCATION)
                .baseUrl(CUSTOM_BASE_URL)
                .build()

        assertThat(backend.baseUrl()).isEqualTo(CUSTOM_BASE_URL)
    }

    @Test
    fun baseUrlOverrideMakesProjectAndLocationOptional() {
        val backend =
            GoogleCloudBackend.builder()
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .workspaceId(WORKSPACE_ID)
                .baseUrl(CUSTOM_BASE_URL)
                .build()

        assertThat(backend.baseUrl()).isEqualTo(CUSTOM_BASE_URL)
        assertThat(backend.project()).isEmpty
        // The location default still applies; it is simply unused with an override in place.
        assertThat(backend.location()).hasValue("global")
    }

    // ---------------------------------------------------------------------------------------------
    // prepareRequest / authorizeRequest
    // ---------------------------------------------------------------------------------------------

    @Test
    fun prepareRequestAddsNoWorkspaceIdHeader() {
        val backend = createBackendWithTokenSupplier()
        val prepared = backend.prepareRequest(createRequest(), emptyMap())

        // The workspace ID travels in the derived base URL path, never as a header.
        assertThat(prepared.headers.names()).doesNotContain("anthropic-workspace-id")
    }

    @Test
    fun prepareRequestKeepsUserSuppliedHeaders() {
        val backend = createBackendWithTokenSupplier()
        val request =
            createRequest()
                .toBuilder()
                .putHeader("anthropic-version", "2024-01-01")
                .putHeader("anthropic-workspace-id", "user-ws")
                .build()

        val prepared = backend.prepareRequest(request, emptyMap())

        assertThat(prepared.headers.values("anthropic-version")).containsExactly("2024-01-01")
        assertThat(prepared.headers.values("anthropic-workspace-id")).containsExactly("user-ws")
    }

    @Test
    fun authorizeRequestAlreadyAuthorized() {
        val backend = createBackendWithTokenSupplier()
        val request =
            createRequest().toBuilder().putHeader("Authorization", "Bearer already").build()

        // A request that already carries an authorization header (e.g. added by an interceptor) is
        // passed through unchanged instead of being authorized again.
        assertThat(backend.authorizeRequest(request)).isSameAs(request)
    }

    @Test
    fun authorizeRequestNoApiKeyHeader() {
        val backend = createBackendWithTokenSupplier()
        val authorized = backend.authorizeRequest(createRequest())

        assertThat(authorized.headers.names()).doesNotContain("x-api-key")
        assertThat(authorized.headers.names()).doesNotContain("X-Api-Key")
    }

    // ---------------------------------------------------------------------------------------------
    // Organization-level routes
    // ---------------------------------------------------------------------------------------------

    @Test
    fun organizationRouteUsesOrganizationBaseUrl() {
        val backend = createBackendWithTokenSupplier()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url()).isEqualTo(ORGANIZATION_BASE_URL + ORGANIZATION_PATH)
        assertThat(backend.authorizeRequest(prepared).headers.values("Authorization"))
            .containsExactly("Bearer $TOKEN")
    }

    @Test
    fun organizationRouteUsesOrganizationBaseUrlWithDefaultLocation() {
        val backend =
            GoogleCloudBackend.builder()
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .project(PROJECT)
                .workspaceId(WORKSPACE_ID)
                .build()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url())
            .isEqualTo(
                "$GATEWAY_URL/projects/$PROJECT/locations/global/claudeOrganization/invoke" +
                    ORGANIZATION_PATH
            )
    }

    @Test
    fun userProfilesRouteUsesOrganizationBaseUrl() {
        val backend = createBackendWithTokenSupplier()
        val request = createOrganizationRequest(backend.baseUrl()).toBuilder()
        val collection = request.replaceAllPathSegments("v1", "user_profiles").build()
        val item = request.replaceAllPathSegments("v1", "user_profiles", USER_PROFILE_ID).build()

        assertThat(backend.prepareRequest(collection, emptyMap()).url())
            .isEqualTo(ORGANIZATION_BASE_URL + USER_PROFILES_PATH)
        assertThat(backend.prepareRequest(item, emptyMap()).url())
            .isEqualTo("$ORGANIZATION_BASE_URL$USER_PROFILES_PATH/$USER_PROFILE_ID")
    }

    @Test
    fun complianceReviewRouteUsesOrganizationBaseUrl() {
        val backend = createBackendWithTokenSupplier()
        val request = createOrganizationRequest(backend.baseUrl()).toBuilder()
        val collection =
            request.replaceAllPathSegments("v1", "compliance", "review", "cases").build()
        val item =
            request.replaceAllPathSegments("v1", "compliance", "review", "cases", "rvc_123").build()

        assertThat(backend.prepareRequest(collection, emptyMap()).url())
            .isEqualTo("$ORGANIZATION_BASE_URL/v1/compliance/review/cases")
        assertThat(backend.prepareRequest(item, emptyMap()).url())
            .isEqualTo("$ORGANIZATION_BASE_URL/v1/compliance/review/cases/rvc_123")
    }

    @Test
    fun complianceRouteOutsideReviewUsesOrganizationBaseUrl() {
        val backend = createBackendWithTokenSupplier()
        val request = createOrganizationRequest(backend.baseUrl()).toBuilder()
        val sibling = request.replaceAllPathSegments("v1", "compliance", "activities").build()
        val bareReview = request.replaceAllPathSegments("v1", "compliance", "review").build()

        assertThat(backend.prepareRequest(sibling, emptyMap()).url())
            .isEqualTo("$ORGANIZATION_BASE_URL/v1/compliance/activities")
        assertThat(backend.prepareRequest(bareReview, emptyMap()).url())
            .isEqualTo("$ORGANIZATION_BASE_URL/v1/compliance/review")
    }

    @Test
    fun workspaceRouteKeepsWorkspaceBaseUrl() {
        val backend = createBackendWithTokenSupplier()
        val prepared = backend.prepareRequest(createRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url()).isEqualTo("$WORKSPACE_BASE_URL/v1/messages")
    }

    @Test
    fun routeOutsideOrganizationPathPrefixKeepsWorkspaceBaseUrl() {
        val backend = createBackendWithTokenSupplier()
        val request = createRequest(backend.baseUrl()).toBuilder()
        val bare = request.replaceAllPathSegments("v1", "organizations").build()
        val sibling = request.replaceAllPathSegments("v1", "organizations_other", "x").build()

        assertThat(backend.prepareRequest(bare, emptyMap()).url())
            .isEqualTo("$WORKSPACE_BASE_URL/v1/organizations")
        assertThat(backend.prepareRequest(sibling, emptyMap()).url())
            .isEqualTo("$WORKSPACE_BASE_URL/v1/organizations_other/x")
    }

    @Test
    fun routeOutsideUserProfilesPathKeepsWorkspaceBaseUrl() {
        val backend = createBackendWithTokenSupplier()
        val request = createRequest(backend.baseUrl()).toBuilder()
        val sibling = request.replaceAllPathSegments("v1", "user_profiles_other").build()
        val nested = request.replaceAllPathSegments("v1", "user_profiles_other", "x").build()

        assertThat(backend.prepareRequest(sibling, emptyMap()).url())
            .isEqualTo("$WORKSPACE_BASE_URL/v1/user_profiles_other")
        assertThat(backend.prepareRequest(nested, emptyMap()).url())
            .isEqualTo("$WORKSPACE_BASE_URL/v1/user_profiles_other/x")
    }

    @Test
    fun routeOutsideCompliancePathPrefixKeepsWorkspaceBaseUrl() {
        val backend = createBackendWithTokenSupplier()
        val request = createRequest(backend.baseUrl()).toBuilder()
        val bare = request.replaceAllPathSegments("v1", "compliance").build()
        val sibling = request.replaceAllPathSegments("v1", "compliances", "x").build()

        assertThat(backend.prepareRequest(bare, emptyMap()).url())
            .isEqualTo("$WORKSPACE_BASE_URL/v1/compliance")
        assertThat(backend.prepareRequest(sibling, emptyMap()).url())
            .isEqualTo("$WORKSPACE_BASE_URL/v1/compliances/x")
    }

    @Test
    fun generatedRouteFamiliesAreAllClassified() {
        val families = generatedRouteFamilies()

        assertThat(families)
            .describedAs(
                "The route family of each request that the generated services build, null where " +
                    "ROUTE_FAMILY in this test does not match the path"
            )
            .doesNotContainNull()
            .contains("messages", "compliance")
            .hasSizeGreaterThanOrEqualTo(10)
        assertThat(families - ORGANIZATION_ROUTE_FAMILIES - WORKSPACE_ROUTE_FAMILIES)
            .describedAs(
                "Route families of the generated services that are not classified. Decide " +
                    "whether Google Cloud serves each at the organization endpoint or at the " +
                    "workspace endpoint. Add an organization one to isOrganizationRoute in " +
                    "GoogleCloudBackend.kt and to ORGANIZATION_ROUTE_FAMILIES in this test, and " +
                    "a workspace one to WORKSPACE_ROUTE_FAMILIES in this test"
            )
            .isEmpty()
    }

    @ParameterizedTest
    @MethodSource("organizationRouteFamilies")
    fun organizationRouteFamilyUsesOrganizationBaseUrl(family: String) {
        val backend = createBackendWithTokenSupplier()
        val request =
            createRequest(backend.baseUrl())
                .toBuilder()
                .replaceAllPathSegments("v1", family, "x")
                .build()

        val prepared = backend.prepareRequest(request, emptyMap())

        assertThat(prepared.url()).isEqualTo("$ORGANIZATION_BASE_URL/v1/$family/x")
    }

    @ParameterizedTest
    @MethodSource("workspaceRouteFamilies")
    fun workspaceRouteFamilyKeepsWorkspaceBaseUrl(family: String) {
        val backend = createBackendWithTokenSupplier()
        val request =
            createRequest(backend.baseUrl())
                .toBuilder()
                .replaceAllPathSegments("v1", family, "x")
                .build()

        val prepared = backend.prepareRequest(request, emptyMap())

        assertThat(prepared.url()).isEqualTo("$WORKSPACE_BASE_URL/v1/$family/x")
    }

    @Test
    fun organizationRouteWithoutWorkspaceId() {
        val backend = createBackendWithoutWorkspaceId()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url()).isEqualTo(ORGANIZATION_BASE_URL + ORGANIZATION_PATH)
    }

    @Test
    fun userProfilesRouteWithoutWorkspaceId() {
        val backend = createBackendWithoutWorkspaceId()
        val request =
            createOrganizationRequest(backend.baseUrl())
                .toBuilder()
                .replaceAllPathSegments("v1", "user_profiles")
                .build()

        assertThat(backend.prepareRequest(request, emptyMap()).url())
            .isEqualTo(ORGANIZATION_BASE_URL + USER_PROFILES_PATH)
    }

    @Test
    fun complianceReviewRouteWithoutWorkspaceId() {
        val backend = createBackendWithoutWorkspaceId()
        val request =
            createOrganizationRequest(backend.baseUrl())
                .toBuilder()
                .replaceAllPathSegments("v1", "compliance", "review", "cases")
                .build()

        assertThat(backend.prepareRequest(request, emptyMap()).url())
            .isEqualTo("$ORGANIZATION_BASE_URL/v1/compliance/review/cases")
    }

    @Test
    fun workspaceRouteWithoutWorkspaceIdThrows() {
        val backend = createBackendWithoutWorkspaceId()

        assertThatThrownBy { backend.prepareRequest(createRequest(backend.baseUrl()), emptyMap()) }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("workspaceId")
            .hasMessageContaining(ENV_WORKSPACE_ID)
    }

    @Test
    fun organizationRouteWithProjectFromServiceAccountCredentials() {
        val saCredentials = Mockito.mock(ServiceAccountCredentials::class.java)
        Mockito.`when`(saCredentials.projectId).thenReturn("sa-project")

        val backend = mockBuilder(adc = saCredentials).location(LOCATION).fromEnv().build()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url())
            .isEqualTo(
                "$GATEWAY_URL/projects/sa-project/locations/$LOCATION/claudeOrganization/invoke" +
                    ORGANIZATION_PATH
            )
    }

    @Test
    fun baseUrlOverrideTakesEveryRoute() {
        val backend = createBackendWithTokenSupplier().toBuilder().baseUrl(CUSTOM_BASE_URL).build()

        assertThat(
                backend
                    .prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())
                    .url()
            )
            .isEqualTo(CUSTOM_BASE_URL + ORGANIZATION_PATH)
        assertThat(backend.prepareRequest(createRequest(backend.baseUrl()), emptyMap()).url())
            .isEqualTo("$CUSTOM_BASE_URL/v1/messages")
    }

    @Test
    fun baseUrlOverrideEqualToDerivedTakesEveryRoute() {
        val backend =
            createBackendWithTokenSupplier().toBuilder().baseUrl(WORKSPACE_BASE_URL).build()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url()).isEqualTo(WORKSPACE_BASE_URL + ORGANIZATION_PATH)
    }

    @Test
    fun baseUrlFromEnvTakesEveryRoute() {
        val backend =
            mockBuilder(
                    project = PROJECT,
                    location = LOCATION,
                    workspaceId = WORKSPACE_ID,
                    baseUrl = "https://env.example.com",
                )
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .fromEnv()
                .build()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url()).isEqualTo("https://env.example.com$ORGANIZATION_PATH")
    }

    @Test
    fun baseUrlOverrideWithoutWorkspaceIdTakesEveryRoute() {
        val backend =
            GoogleCloudBackend.builder()
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .baseUrl(CUSTOM_BASE_URL)
                .build()

        assertThat(
                backend
                    .prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())
                    .url()
            )
            .isEqualTo(CUSTOM_BASE_URL + ORGANIZATION_PATH)
        assertThat(backend.prepareRequest(createRequest(backend.baseUrl()), emptyMap()).url())
            .isEqualTo("$CUSTOM_BASE_URL/v1/messages")
    }

    @Test
    fun requestBaseUrlTakesEveryRoute() {
        val backend = createBackendWithTokenSupplier()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(CUSTOM_BASE_URL), emptyMap())

        assertThat(prepared.url()).isEqualTo(CUSTOM_BASE_URL + ORGANIZATION_PATH)
    }

    @Test
    fun toBuilderKeepsRouting() {
        val backend = createBackendWithTokenSupplier().toBuilder().location("europe-west4").build()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url())
            .isEqualTo(
                "$GATEWAY_URL/projects/$PROJECT/locations/europe-west4/claudeOrganization/invoke" +
                    ORGANIZATION_PATH
            )
    }

    @Test
    fun toBuilderKeepsBaseUrlOverride() {
        val backend =
            GoogleCloudBackend.builder()
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .project(PROJECT)
                .workspaceId(WORKSPACE_ID)
                .baseUrl(CUSTOM_BASE_URL)
                .build()
                .toBuilder()
                .build()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url()).isEqualTo(CUSTOM_BASE_URL + ORGANIZATION_PATH)
    }

    @Test
    fun toBuilderKeepsBaseUrlOverrideWithoutWorkspaceId() {
        val backend =
            GoogleCloudBackend.builder()
                .bearerTokenSupplier(TOKEN_SUPPLIER)
                .baseUrl(CUSTOM_BASE_URL)
                .build()
                .toBuilder()
                .build()
        val prepared =
            backend.prepareRequest(createOrganizationRequest(backend.baseUrl()), emptyMap())

        assertThat(prepared.url()).isEqualTo(CUSTOM_BASE_URL + ORGANIZATION_PATH)
    }

    @Test
    fun clientOrganizationRoute() {
        val backend = RecordingBackend(createBackendWithTokenSupplier())
        val client = createClient(backend)

        send { client.beta().organization().workspaces().list() }
        send { client.async().beta().organization().workspaces().list().join() }

        assertThat(backend.urls())
            .containsExactly(
                ORGANIZATION_BASE_URL + ORGANIZATION_PATH,
                ORGANIZATION_BASE_URL + ORGANIZATION_PATH,
            )
        assertThat(backend.requests).allSatisfy {
            assertThat(it.headers.values("Authorization")).containsExactly("Bearer $TOKEN")
        }
    }

    @Test
    fun clientUserProfilesRoute() {
        val backend = RecordingBackend(createBackendWithTokenSupplier())
        val client = createClient(backend)

        send { client.userProfiles().create() }
        send { client.userProfiles().retrieve(USER_PROFILE_ID) }
        send { client.beta().userProfiles().list() }
        send { client.async().beta().userProfiles().retrieve(USER_PROFILE_ID).join() }
        send { client.messages().create(MESSAGE_PARAMS) }

        assertThat(backend.urls())
            .containsExactly(
                ORGANIZATION_BASE_URL + USER_PROFILES_PATH,
                "$ORGANIZATION_BASE_URL$USER_PROFILES_PATH/$USER_PROFILE_ID",
                ORGANIZATION_BASE_URL + USER_PROFILES_PATH,
                "$ORGANIZATION_BASE_URL$USER_PROFILES_PATH/$USER_PROFILE_ID",
                "$WORKSPACE_BASE_URL/v1/messages",
            )
        assertThat(backend.requests).allSatisfy {
            assertThat(it.headers.values("Authorization")).containsExactly("Bearer $TOKEN")
        }
    }

    @Test
    fun clientComplianceReviewRoute() {
        val backend = RecordingBackend(createBackendWithTokenSupplier())
        val client = createClient(backend)

        send { client.beta().compliance().review().cases().list() }
        send { client.beta().compliance().review().cases().retrieve("rvc_123") }
        send { client.beta().compliance().review().notices().list() }
        send { client.async().beta().compliance().review().items().retrieve("item_123").join() }

        assertThat(backend.urls())
            .containsExactly(
                "$ORGANIZATION_BASE_URL/v1/compliance/review/cases",
                "$ORGANIZATION_BASE_URL/v1/compliance/review/cases/rvc_123",
                "$ORGANIZATION_BASE_URL/v1/compliance/review/notices",
                "$ORGANIZATION_BASE_URL/v1/compliance/review/items/item_123",
            )
        assertThat(backend.requests).allSatisfy {
            assertThat(it.headers.values("Authorization")).containsExactly("Bearer $TOKEN")
        }
    }

    @Test
    fun clientWorkspaceRoute() {
        val backend = RecordingBackend(createBackendWithTokenSupplier())
        val client = createClient(backend)

        send { client.messages().create(MESSAGE_PARAMS) }
        send { client.async().messages().create(MESSAGE_PARAMS).join() }

        assertThat(backend.urls())
            .containsExactly("$WORKSPACE_BASE_URL/v1/messages", "$WORKSPACE_BASE_URL/v1/messages")
    }

    @Test
    fun clientOrganizationRouteWithoutWorkspaceId() {
        val backend = RecordingBackend(createBackendWithoutWorkspaceId())
        val client = createClient(backend)

        send { client.beta().organization().workspaces().list() }
        send { client.async().beta().organization().workspaces().list().join() }

        assertThat(backend.urls())
            .containsExactly(
                ORGANIZATION_BASE_URL + ORGANIZATION_PATH,
                ORGANIZATION_BASE_URL + ORGANIZATION_PATH,
            )
    }

    @Test
    fun clientUserProfilesRouteWithoutWorkspaceId() {
        val backend = RecordingBackend(createBackendWithoutWorkspaceId())
        val client = createClient(backend)

        send { client.userProfiles().list() }
        send { client.async().userProfiles().retrieve(USER_PROFILE_ID).join() }

        assertThat(backend.urls())
            .containsExactly(
                ORGANIZATION_BASE_URL + USER_PROFILES_PATH,
                "$ORGANIZATION_BASE_URL$USER_PROFILES_PATH/$USER_PROFILE_ID",
            )
    }

    @Test
    fun clientComplianceReviewRouteWithoutWorkspaceId() {
        val backend = RecordingBackend(createBackendWithoutWorkspaceId())
        val client = createClient(backend)

        send { client.beta().compliance().review().cases().list() }
        send { client.async().beta().compliance().review().cases().list().join() }

        assertThat(backend.urls())
            .containsExactly(
                "$ORGANIZATION_BASE_URL/v1/compliance/review/cases",
                "$ORGANIZATION_BASE_URL/v1/compliance/review/cases",
            )
    }

    @Test
    fun clientWorkspaceRouteWithoutWorkspaceIdThrowsBeforeSending() {
        val backend = RecordingBackend(createBackendWithoutWorkspaceId())
        val client = createClient(backend)

        assertThatThrownBy { client.messages().create(MESSAGE_PARAMS) }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("workspaceId")
            .hasMessageContaining(ENV_WORKSPACE_ID)
        assertThatThrownBy { client.async().messages().create(MESSAGE_PARAMS).join() }
            .isExactlyInstanceOf(CompletionException::class.java)
            .cause()
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("workspaceId")
            .hasMessageContaining(ENV_WORKSPACE_ID)
        assertThat(backend.requests).isEmpty()
    }

    @Test
    fun clientBaseUrlOverrideTakesEveryRoute() {
        val backend =
            RecordingBackend(
                createBackendWithTokenSupplier().toBuilder().baseUrl(CUSTOM_BASE_URL).build()
            )
        val client = createClient(backend)

        send { client.beta().organization().workspaces().list() }
        send { client.async().beta().organization().workspaces().list().join() }
        send { client.userProfiles().list() }

        assertThat(backend.urls())
            .containsExactly(
                CUSTOM_BASE_URL + ORGANIZATION_PATH,
                CUSTOM_BASE_URL + ORGANIZATION_PATH,
                CUSTOM_BASE_URL + USER_PROFILES_PATH,
            )
    }

    @Test
    fun clientWithOptionsKeepsRouting() {
        val backend = RecordingBackend(createBackendWithTokenSupplier())
        val client = createClient(backend).withOptions { it.maxRetries(1) }

        send { client.beta().organization().workspaces().list() }
        send { client.async().beta().organization().workspaces().list().join() }
        send { client.messages().create(MESSAGE_PARAMS) }

        assertThat(backend.urls())
            .containsExactly(
                ORGANIZATION_BASE_URL + ORGANIZATION_PATH,
                ORGANIZATION_BASE_URL + ORGANIZATION_PATH,
                "$WORKSPACE_BASE_URL/v1/messages",
            )
    }

    @Test
    fun clientWithOptionsBaseUrlTakesEveryRoute() {
        val backend = RecordingBackend(createBackendWithTokenSupplier())
        val client = createClient(backend).withOptions { it.baseUrl(CUSTOM_BASE_URL) }

        send { client.beta().organization().workspaces().list() }
        send { client.async().beta().organization().workspaces().list().join() }
        send { client.withOptions { it.maxRetries(1) }.beta().organization().workspaces().list() }
        send { client.messages().create(MESSAGE_PARAMS) }

        assertThat(backend.urls())
            .containsExactly(
                CUSTOM_BASE_URL + ORGANIZATION_PATH,
                CUSTOM_BASE_URL + ORGANIZATION_PATH,
                CUSTOM_BASE_URL + ORGANIZATION_PATH,
                "$CUSTOM_BASE_URL/v1/messages",
            )
    }

    @Test
    fun clientWithOptionsBaseUrlWithoutWorkspaceIdTakesEveryRoute() {
        val backend = RecordingBackend(createBackendWithoutWorkspaceId())
        val client =
            createClient(backend)
                .withOptions { it.baseUrl(CUSTOM_BASE_URL) }
                .withOptions { it.maxRetries(1) }

        send { client.beta().organization().workspaces().list() }
        send { client.async().messages().create(MESSAGE_PARAMS).join() }

        assertThat(backend.urls())
            .containsExactly(CUSTOM_BASE_URL + ORGANIZATION_PATH, "$CUSTOM_BASE_URL/v1/messages")
    }

    // ---------------------------------------------------------------------------------------------
    // skipAuth
    // ---------------------------------------------------------------------------------------------

    @Test
    fun skipAuthWithBaseUrlBuildWithoutCredentialsOrWorkspaceId() {
        val backend = GoogleCloudBackend.builder().skipAuth(true).baseUrl(CUSTOM_BASE_URL).build()

        assertThat(backend.skipAuth()).isTrue()
        assertThat(backend.googleCredentials()).isEmpty
        assertThat(backend.bearerTokenSupplier()).isEmpty
        assertThat(backend.workspaceId()).isEmpty
    }

    @Test
    fun skipAuthWithoutBaseUrlBuildWithoutWorkspaceId() {
        val backend = GoogleCloudBackend.builder().skipAuth(true).project(PROJECT).build()

        assertThat(backend.workspaceId()).isEmpty
    }

    @Test
    fun skipAuthWithoutBaseUrlDerivesUrlFromWorkspaceId() {
        val backend =
            GoogleCloudBackend.builder()
                .skipAuth(true)
                .project(PROJECT)
                .workspaceId(WORKSPACE_ID)
                .build()

        assertThat(backend.baseUrl())
            .isEqualTo(
                "https://claude.googleapis.com/v1" +
                    "/projects/$PROJECT/locations/global/workspaces/$WORKSPACE_ID/invoke"
            )
    }

    @Test
    fun skipAuthNoAuthHeaders() {
        val backend = GoogleCloudBackend.builder().skipAuth(true).baseUrl(CUSTOM_BASE_URL).build()
        val authorized = backend.authorizeRequest(createRequest())

        assertThat(authorized.headers.names()).doesNotContain("Authorization")
    }

    @Test
    fun skipAuthNoWorkspaceIdHeader() {
        val backend = GoogleCloudBackend.builder().skipAuth(true).baseUrl(CUSTOM_BASE_URL).build()
        val prepared = backend.prepareRequest(createRequest(), emptyMap())

        assertThat(prepared.headers.names()).doesNotContain("anthropic-workspace-id")
    }

    @Test
    fun skipAuthSuppressesAdc() {
        val builder = mockBuilder(baseUrl = CUSTOM_BASE_URL)
        builder.skipAuth(true).fromEnv().build()

        Mockito.verify(builder, Mockito.never()).resolveApplicationDefault()
    }

    @Test
    fun closeIsNoOp() {
        assertThatNoException().isThrownBy { createBackendWithTokenSupplier().close() }
    }

    // ---------------------------------------------------------------------------------------------
    // Helpers
    // ---------------------------------------------------------------------------------------------

    private fun credentials(token: String = TOKEN): GoogleCredentials =
        GoogleCredentials.create(AccessToken.newBuilder().setTokenValue(token).build())

    private fun createBackendWithTokenSupplier(
        project: String = PROJECT,
        location: String = LOCATION,
        workspaceId: String = WORKSPACE_ID,
    ): GoogleCloudBackend =
        GoogleCloudBackend.builder()
            .bearerTokenSupplier(TOKEN_SUPPLIER)
            .project(project)
            .location(location)
            .workspaceId(workspaceId)
            .build()

    private fun createBackendWithCredentials(): GoogleCloudBackend =
        GoogleCloudBackend.builder()
            .googleCredentials(credentials())
            .project(PROJECT)
            .location(LOCATION)
            .workspaceId(WORKSPACE_ID)
            .build()

    private fun createBackendWithoutWorkspaceId(): GoogleCloudBackend =
        GoogleCloudBackend.builder()
            .bearerTokenSupplier(TOKEN_SUPPLIER)
            .project(PROJECT)
            .location(LOCATION)
            .build()

    private fun createRequest(baseUrl: String = CUSTOM_BASE_URL): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.POST)
            .baseUrl(baseUrl)
            .addPathSegment("v1")
            .addPathSegment("messages")
            .build()

    private fun createOrganizationRequest(baseUrl: String): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.GET)
            .baseUrl(baseUrl)
            .addPathSegments("v1", "organizations", "workspaces")
            .build()

    private fun generatedRouteFamilies(): Set<String?> {
        val services =
            generateSequence(Paths.get("").toAbsolutePath()) { it.parent }
                .map { it.resolve("anthropic-java-core/src/main/kotlin/com/anthropic/services") }
                .first { Files.isDirectory(it) }

        return services
            .toFile()
            .walkTopDown()
            .filter { it.extension == "kt" }
            .flatMap { it.readText().split("HttpRequest.builder()").drop(1) }
            .map { request -> ROUTE_FAMILY.find(request)?.groupValues?.get(1) }
            .toSet()
    }

    private fun createClient(backend: Backend): AnthropicClient =
        AnthropicOkHttpClient.builder().backend(backend).maxRetries(0).build()

    /** Runs [call], which [RecordingBackend] fails before anything is sent. */
    private fun send(call: () -> Unit) {
        val thrown = catchThrowable { call() }

        assertThat(generateSequence(thrown) { it.cause }.lastOrNull())
            .isInstanceOf(RequestNotSentException::class.java)
    }

    private class RequestNotSentException : RuntimeException()

    /**
     * Records each request as the transport resolved and authorized it, then fails it so that
     * nothing is sent.
     */
    private class RecordingBackend(private val backend: Backend) : Backend by backend {
        val requests = CopyOnWriteArrayList<HttpRequest>()

        /** The transport resolves the whole URL into the base URL before it authorizes. */
        fun urls(): List<String?> = requests.map { it.baseUrl }

        override fun authorizeRequest(request: HttpRequest): HttpRequest {
            requests.add(backend.authorizeRequest(request))
            throw RequestNotSentException()
        }
    }

    /**
     * Returns a spied builder whose [GoogleCloudBackend.Builder.getEnv] returns the given values
     * (and `null` for everything else, isolating tests from the host environment).
     */
    private fun mockBuilder(
        project: String? = null,
        projectFallback: String? = null,
        location: String? = null,
        workspaceId: String? = null,
        baseUrl: String? = null,
        adc: GoogleCredentials? = null,
    ): GoogleCloudBackend.Builder =
        Mockito.spy(GoogleCloudBackend.builder()).also {
            Mockito.doReturn(null).`when`(it).getEnv(Mockito.anyString())
            Mockito.doReturn(project).`when`(it).getEnv(ENV_PROJECT)
            Mockito.doReturn(projectFallback).`when`(it).getEnv(ENV_PROJECT_FALLBACK)
            Mockito.doReturn(location).`when`(it).getEnv(ENV_LOCATION)
            Mockito.doReturn(workspaceId).`when`(it).getEnv(ENV_WORKSPACE_ID)
            Mockito.doReturn(baseUrl).`when`(it).getEnv(ENV_BASE_URL)
            if (adc != null) {
                Mockito.doReturn(adc).`when`(it).resolveApplicationDefault()
            }
        }
}

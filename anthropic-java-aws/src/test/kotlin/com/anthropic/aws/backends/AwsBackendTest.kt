package com.anthropic.aws.backends

import com.anthropic.aws.auth.AwsAuthUtil
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpRequestBody
import com.anthropic.core.http.json
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicIoException
import com.anthropic.models.messages.MessageCreateParams
import com.fasterxml.jackson.databind.node.ObjectNode
import java.io.ByteArrayOutputStream
import java.io.OutputStream
import java.lang.System.clearProperty
import java.lang.System.setProperty
import java.net.SocketException
import java.nio.file.Path
import kotlin.io.path.writeText
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatNoException
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.condition.DisabledIf
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.api.parallel.ResourceLock
import org.mockito.Mockito
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
import software.amazon.awssdk.auth.credentials.AwsSessionCredentials
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
import software.amazon.awssdk.core.exception.SdkClientException
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.regions.providers.DefaultAwsRegionProviderChain

@ResourceLock("environment")
internal class AwsBackendTest {
    companion object {
        private const val API_KEY = "test-api-key"
        private const val AWS_ACCESS_KEY_ID = "AKIAIOSFODNN7EXAMPLE"
        private const val AWS_SECRET_ACCESS_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY"
        private const val AWS_SESSION_TOKEN = "FwoGZXIvYXdzEJr..."
        private const val AWS_REGION = "us-east-1"
        private const val WORKSPACE_ID = "ws-12345"

        private const val PROP_AWS_ACCESS_KEY_ID = "aws.accessKeyId"
        private const val PROP_AWS_SECRET_ACCESS_KEY = "aws.secretAccessKey"
        private const val PROP_AWS_SESSION_TOKEN = "aws.sessionToken"
        private const val PROP_AWS_REGION = "aws.region"
        private const val PROP_AWS_CONFIG_FILE = "aws.configFile"

        private const val ENV_API_KEY = "ANTHROPIC_AWS_API_KEY"
        private const val ENV_WORKSPACE_ID = "ANTHROPIC_AWS_WORKSPACE_ID"
        private const val ENV_BASE_URL = "ANTHROPIC_AWS_BASE_URL"

        private val hasRegionInEnvironment by lazy {
            try {
                DefaultAwsRegionProviderChain.builder().build().region
                true
            } catch (_: Exception) {
                false
            }
        }

        private val hasCredentialsInEnvironment by lazy {
            try {
                DefaultCredentialsProvider.builder().build().resolveCredentials()
                true
            } catch (_: Exception) {
                false
            }
        }
    }

    @BeforeEach
    fun setUp() {
        clearEnv()
    }

    @AfterEach
    fun tearDown() {
        clearEnv()
    }

    @Test
    fun awsSessionCredentialsFromEnv() {
        initEnv()
        val backend = AwsBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        assertThat(backend.awsCredentials()).isExactlyInstanceOf(AwsSessionCredentials::class.java)
        assertThat(backend.awsCredentials().accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.awsCredentials().secretAccessKey()).isEqualTo(AWS_SECRET_ACCESS_KEY)
        assertThat((backend.awsCredentials() as AwsSessionCredentials).sessionToken())
            .isEqualTo(AWS_SESSION_TOKEN)
    }

    @Test
    fun awsCredentialsExplicitWithoutRegionOrBaseUrl() {
        assertThatThrownBy {
                AwsBackend.builder()
                    .awsCredentials(
                        AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                    )
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("region or base URL")
    }

    @Test
    fun throwsIoExceptionWhenConnectionDropsFetchingCredentials() {
        val error = SdkClientException.create("Failed to load", SocketException("Connection reset"))
        val backend =
            AwsBackend.builder()
                .awsCredentialsProvider { throw error }
                .region(Region.EU_WEST_1)
                .workspaceId(WORKSPACE_ID)
                .build()
        val client = AnthropicOkHttpClient.builder().backend(backend).maxRetries(0).build()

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
    fun fromEnvThrowsIoExceptionWhenConnectionDrops() {
        val error = SdkClientException.create("Failed to load", SocketException("Connection reset"))

        assertThatThrownBy { AwsBackend.builder().fromEnv { throw error } }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(error)
    }

    @Test
    fun awsCredentialsExplicitWithRegion() {
        val backend =
            AwsBackend.builder()
                .awsCredentials(
                    AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                )
                .region(Region.EU_WEST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        assertThat(backend.awsCredentials().accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.awsCredentials().secretAccessKey()).isEqualTo(AWS_SECRET_ACCESS_KEY)
        assertThat(backend.region()).hasValue(Region.EU_WEST_1)
    }

    @Test
    fun awsCredentialsProviderExplicitToFromEnvWithRegion() {
        initEnv()
        val backend =
            AwsBackend.builder()
                .withApiKeyEnvVar()
                .fromEnv(
                    AwsAuthUtil.providerOf(
                        AwsBasicCredentials.create(
                            "Alt:$AWS_ACCESS_KEY_ID",
                            "Alt:$AWS_SECRET_ACCESS_KEY",
                        )
                    )
                )
                .build()

        assertThat(backend.awsCredentials()).isExactlyInstanceOf(AwsBasicCredentials::class.java)
        assertThat(backend.awsCredentials().accessKeyId()).isEqualTo("Alt:$AWS_ACCESS_KEY_ID")
        assertThat(backend.awsCredentials().secretAccessKey())
            .isEqualTo("Alt:$AWS_SECRET_ACCESS_KEY")
        assertThat(backend.region().get().toString()).isEqualTo(AWS_REGION)
    }

    @Test
    @DisabledIf("hasCredentialsInEnvironment")
    fun awsCredentialsProviderExplicitToFromEnvButNotResolvedWithRegion() {
        initEnv(
            isSetAccessKeyID = false,
            isSetSecretAccessKey = false,
            isSetSessionToken = false,
            isSetRegion = true,
        )
        assertThatThrownBy {
                AwsBackend.builder().fromEnv(DefaultCredentialsProvider.builder().build()).build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("No AWS access key ID or AWS secret access key found.")
    }

    @Test
    @DisabledIf("hasRegionInEnvironment")
    fun awsCredentialsProviderViaFromEnvWithNoRegion() {
        initEnv(
            isSetAccessKeyID = true,
            isSetSecretAccessKey = true,
            isSetSessionToken = true,
            isSetRegion = false,
        )
        assertThatThrownBy { AwsBackend.builder().fromEnv().build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("No AWS region found.")
    }

    @Test
    fun awsCredentialsProviderClashWithApiKey() {
        initEnv()
        assertThatThrownBy {
                AwsBackend.builder()
                    .apiKey(API_KEY)
                    .awsCredentialsProvider(DefaultCredentialsProvider.builder().build())
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("An AWS credentials provider or an API key must be set, but not both.")
    }

    @Test
    fun apiKeySetBeforeFromEnvIsRespected() {
        initEnv()
        val backend = AwsBackend.builder().withoutApiKeyEnvVar().apiKey(API_KEY).fromEnv().build()

        assertThat(backend.apiKey()).hasValue(API_KEY)
        assertThat(backend.awsCredentialsProvider()).isEmpty
        assertThat(backend.region().get().toString()).isEqualTo(AWS_REGION)
    }

    @Test
    fun apiKeyClashWithAwsCredentialsProvider() {
        initEnv()
        assertThatThrownBy {
                AwsBackend.builder()
                    .awsCredentialsProvider(DefaultCredentialsProvider.builder().build())
                    .apiKey(API_KEY)
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("An AWS credentials provider or an API key must be set, but not both.")
    }

    @Test
    fun credentialsProviderSetBeforeFromEnvIgnoresApiKeyEnvVar() {
        initEnv()
        val backend =
            AwsBackend.builder()
                .withApiKeyEnvVar()
                .awsCredentialsProvider(
                    AwsAuthUtil.providerOf(
                        AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                    )
                )
                .fromEnv()
                .build()

        assertThat(backend.awsCredentials().accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.apiKey()).isEmpty
        assertThat(backend.region().get().toString()).isEqualTo(AWS_REGION)
    }

    @Test
    fun apiKeySetSoNoCredentialsProviderToAccessCredentials() {
        val backend =
            AwsBackend.builder()
                .apiKey(API_KEY)
                .region(Region.EU_WEST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        assertThat(backend.apiKey()).hasValue(API_KEY)
        assertThat(backend.awsCredentialsProvider()).isEmpty

        assertThatThrownBy { backend.awsCredentials() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("AWS credentials provider was not set.")
    }

    @Test
    fun awsCredentialsProviderExplicitWithRegion() {
        val backend =
            AwsBackend.builder()
                .awsCredentialsProvider(
                    AwsAuthUtil.providerOf(
                        AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                    )
                )
                .region(Region.EU_WEST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        assertThat(backend.awsCredentials()).isExactlyInstanceOf(AwsBasicCredentials::class.java)
        assertThat(backend.awsCredentials().accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.awsCredentials().secretAccessKey()).isEqualTo(AWS_SECRET_ACCESS_KEY)
        assertThat(backend.region()).hasValue(Region.EU_WEST_1)
    }

    @Test
    fun apiKeyFromEnv() {
        initEnv()
        val backend = AwsBackend.builder().withApiKeyEnvVar().fromEnv().build()

        assertThat(backend.apiKey()).hasValue(API_KEY)
        assertThat(backend.region().get().toString()).isEqualTo(AWS_REGION)
    }

    @Test
    fun regionPresent() {
        initEnv()
        val backend = AwsBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        assertThat(backend.awsCredentials()).isExactlyInstanceOf(AwsSessionCredentials::class.java)
        assertThat(backend.region().get().toString()).isEqualTo(AWS_REGION)
    }

    @Test
    fun builderMissingCredentials() {
        initEnv()
        assertThatThrownBy { AwsBackend.builder().build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageStartingWith("No AWS credentials provider or API key was set.")
    }

    @Test
    fun regionExplicitWithoutAwsCredentials() {
        assertThatThrownBy { AwsBackend.builder().region(Region.US_EAST_1).build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("No AWS credentials provider or API key was set.")
    }

    @Test
    fun baseUrl() {
        initEnv()
        val backend = AwsBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        assertThat(backend.awsCredentials()).isExactlyInstanceOf(AwsSessionCredentials::class.java)
        assertThat(backend.baseUrl())
            .isEqualTo("https://aws-external-anthropic.$AWS_REGION.api.aws")
    }

    @Test
    fun baseUrlOtherRegion() {
        initEnv()
        val otherRegion = "eu-west-1"
        setProperty(PROP_AWS_REGION, otherRegion)
        val backend = AwsBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        assertThat(AWS_REGION).isNotEqualTo(otherRegion)
        assertThat(backend.baseUrl())
            .isEqualTo("https://aws-external-anthropic.$otherRegion.api.aws")
    }

    @Test
    fun baseUrlOverride() {
        val backend =
            AwsBackend.builder()
                .apiKey(API_KEY)
                .workspaceId(WORKSPACE_ID)
                .baseUrl("https://custom.example.com")
                .build()

        assertThat(backend.baseUrl()).isEqualTo("https://custom.example.com")
    }

    @Test
    @DisabledIf("hasRegionInEnvironment")
    fun baseUrlFromEnvWithNoRegion() {
        val builder = AwsBackend.builder().withApiKeyEnvVar()
        Mockito.doReturn("https://custom.example.com").`when`(builder).getEnv(ENV_BASE_URL)
        val backend = builder.fromEnv().build()

        assertThat(backend.baseUrl()).isEqualTo("https://custom.example.com")
    }

    @Test
    fun workspaceIdSetOnPrepareRequest() {
        val backend =
            AwsBackend.builder()
                .apiKey(API_KEY)
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        val request = createRequest()
        val prepared = backend.prepareRequest(request, emptyMap())

        assertThat(prepared.headers.values("anthropic-workspace-id")).containsExactly(WORKSPACE_ID)
    }

    @Test
    fun workspaceIdRequiredWhenNotSet() {
        assertThatThrownBy { AwsBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("workspace ID")
    }

    @Test
    fun workspaceIdFromEnv() {
        initEnv()
        val builder = Mockito.spy(AwsBackend.builder())
        Mockito.doReturn(API_KEY).`when`(builder).getEnv(ENV_API_KEY)
        Mockito.doReturn(WORKSPACE_ID).`when`(builder).getEnv("ANTHROPIC_AWS_WORKSPACE_ID")
        val backend = builder.fromEnv().build()

        assertThat(backend.workspaceId()).hasValue(WORKSPACE_ID)
    }

    @Test
    fun authorizeRequestAlreadyAuthorized() {
        initEnv()
        val backend = AwsBackend.builder().withoutApiKeyEnvVar().fromEnv().build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://aws-external-anthropic.us-east-1.api.aws")
                .putHeader("content-type", "application/json")
                .putHeader("authorization", "Bearer already")
                .build()

        // A request that already carries an authorization header (e.g. added by an interceptor)
        // is passed through unchanged instead of being signed again.
        assertThat(backend.authorizeRequest(request)).isSameAs(request)
    }

    @Test
    fun authorizeRequestWithApiKey() {
        val backend =
            AwsBackend.builder()
                .apiKey(API_KEY)
                .region(Region.EU_WEST_1)
                .workspaceId(WORKSPACE_ID)
                .build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://aws-external-anthropic.eu-west-1.api.aws")
                .addPathSegment("v1")
                .addPathSegment("messages")
                .putHeader("X-Test", "header-value")
                .build()
        val authorizedRequest = backend.authorizeRequest(request)

        assertThat(authorizedRequest.headers.names().contains("X-Test")).isTrue
        assertThat(authorizedRequest.headers.names().contains("authorization")).isTrue
        assertThat(authorizedRequest.headers.values("authorization")[0])
            .isEqualTo("Bearer $API_KEY")
    }

    @Test
    fun authorizeRequestWithCredentials() {
        val backend =
            AwsBackend.builder()
                .awsAccessKey(AWS_ACCESS_KEY_ID)
                .awsSecretAccessKey(AWS_SECRET_ACCESS_KEY)
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        val request = createRequest()
        val authorized = backend.authorizeRequest(request)

        assertThat(authorized.headers.values("authorization")[0]).startsWith("AWS4-HMAC-SHA256")
        assertThat(authorized.headers.values("x-amz-date")).isNotEmpty()
    }

    @Test
    fun authorizeRequestWithCredentialsPreservesStreamedBody() {
        val backend =
            AwsBackend.builder()
                .awsAccessKey(AWS_ACCESS_KEY_ID)
                .awsSecretAccessKey(AWS_SECRET_ACCESS_KEY)
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()
        // A one-shot body, like a multipart file upload streamed from an `InputStream` or `Path`.
        val bytes = byteArrayOf(0x89.toByte(), 'P'.code.toByte(), 'N'.code.toByte(), 0x0D, 0x00)
        val inputStream = bytes.inputStream()
        val request =
            createRequest()
                .toBuilder()
                .body(
                    object : HttpRequestBody {
                        override fun writeTo(outputStream: OutputStream) {
                            inputStream.copyTo(outputStream)
                        }

                        override fun contentType(): String = "multipart/form-data; boundary=abc"

                        override fun contentLength(): Long = -1L

                        override fun repeatable(): Boolean = false

                        override fun close() = inputStream.close()
                    }
                )
                .build()

        val authorized = backend.authorizeRequest(request)

        assertThat(authorized.headers.values("authorization")[0]).startsWith("AWS4-HMAC-SHA256")
        val sentBody =
            ByteArrayOutputStream().also { authorized.body().get().writeTo(it) }.toByteArray()
        assertThat(sentBody).isEqualTo(bytes)
        assertThat(authorized.body().get().contentLength()).isEqualTo(bytes.size.toLong())
    }

    @Test
    fun authorizeRequestWithCredentialsBodylessRequest() {
        val backend =
            AwsBackend.builder()
                .awsAccessKey(AWS_ACCESS_KEY_ID)
                .awsSecretAccessKey(AWS_SECRET_ACCESS_KEY)
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        // Body-less requests (e.g. GET, DELETE) have no body to derive a content type from, and
        // SigV4 does not require one.
        val request =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://aws-external-anthropic.us-east-1.api.aws/v1/agents")
                .build()

        val authorized = backend.authorizeRequest(request)

        assertThat(authorized.headers.values("authorization")[0]).startsWith("AWS4-HMAC-SHA256")
        assertThat(authorized.headers.values("x-amz-date")).isNotEmpty()
        assertThat(authorized.headers.names()).doesNotContain("content-type")
    }

    @Test
    fun authorizeRequestWithCredentialsIncludesQueryParams() {
        val backend =
            AwsBackend.builder()
                .awsAccessKey(AWS_ACCESS_KEY_ID)
                .awsSecretAccessKey(AWS_SECRET_ACCESS_KEY)
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        val requestWithoutParams = createRequest()
        // In the real OkHttp flow, resolveUrl() folds query params into baseUrl before
        // authorizeRequest is called. Simulate that by putting them directly in the URL.
        val requestWithParams =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://aws-external-anthropic.us-east-1.api.aws/v1/messages?foo=bar")
                .body(json(jsonMapper(), jsonMapper().readValue("{}", ObjectNode::class.java)))
                .build()

        val authWithoutParams = backend.authorizeRequest(requestWithoutParams)
        val authWithParams = backend.authorizeRequest(requestWithParams)

        // Both should produce valid SigV4 signatures.
        assertThat(authWithoutParams.headers.values("authorization")[0])
            .startsWith("AWS4-HMAC-SHA256")
        assertThat(authWithParams.headers.values("authorization")[0]).startsWith("AWS4-HMAC-SHA256")

        // The signatures must differ because query params are included in signing.
        assertThat(authWithParams.headers.values("authorization")[0])
            .isNotEqualTo(authWithoutParams.headers.values("authorization")[0])
    }

    @Test
    fun closeIsNoOp() {
        initEnv()
        val backend = AwsBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        assertThatNoException().isThrownBy { backend.close() }
    }

    @Test
    fun prepareRequestKeepsUserSuppliedHeaders() {
        val backend =
            AwsBackend.builder()
                .apiKey(API_KEY)
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()
        val request =
            createRequest()
                .toBuilder()
                .putHeader("anthropic-version", "2024-01-01")
                .putHeader("anthropic-workspace-id", "user-workspace")
                .build()

        // The client's "anthropic-version" passes through, and a user-supplied workspace ID (e.g.
        // set by an interceptor) wins over the backend's default.
        val prepared = backend.prepareRequest(request, emptyMap())

        assertThat(prepared.headers.values("anthropic-version")).containsExactly("2024-01-01")
        assertThat(prepared.headers.values("anthropic-workspace-id"))
            .containsExactly("user-workspace")
    }

    @Test
    fun awsAccessKeyAndSecretKeyExplicit() {
        val backend =
            AwsBackend.builder()
                .awsAccessKey(AWS_ACCESS_KEY_ID)
                .awsSecretAccessKey(AWS_SECRET_ACCESS_KEY)
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        assertThat(backend.awsCredentials()).isExactlyInstanceOf(AwsBasicCredentials::class.java)
        assertThat(backend.awsCredentials().accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.awsCredentials().secretAccessKey()).isEqualTo(AWS_SECRET_ACCESS_KEY)
        assertThat(backend.apiKey()).isEmpty
    }

    @Test
    fun awsAccessKeyAndSecretKeyWithSessionTokenExplicit() {
        val backend =
            AwsBackend.builder()
                .awsAccessKey(AWS_ACCESS_KEY_ID)
                .awsSecretAccessKey(AWS_SECRET_ACCESS_KEY)
                .awsSessionToken(AWS_SESSION_TOKEN)
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        assertThat(backend.awsCredentials()).isExactlyInstanceOf(AwsSessionCredentials::class.java)
        assertThat(backend.awsCredentials().accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat((backend.awsCredentials() as AwsSessionCredentials).sessionToken())
            .isEqualTo(AWS_SESSION_TOKEN)
    }

    @Test
    fun awsProfileExplicit() {
        val backend =
            AwsBackend.builder()
                .awsProfile("default")
                .region(Region.US_EAST_1)
                .workspaceId(WORKSPACE_ID)
                .build()

        assertThat(backend.awsCredentialsProvider()).isPresent
        assertThat(backend.apiKey()).isEmpty
    }

    @Test
    fun fromEnvWithExplicitAccessKeysSuppressesApiKeyEnvVar() {
        initEnv()
        val backend =
            AwsBackend.builder()
                .awsAccessKey(AWS_ACCESS_KEY_ID)
                .awsSecretAccessKey(AWS_SECRET_ACCESS_KEY)
                .withApiKeyEnvVar()
                .fromEnv()
                .build()

        assertThat(backend.awsCredentials().accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.apiKey()).isEmpty
    }

    @Test
    fun fromEnvWithExplicitProfileSuppressesApiKeyEnvVar() {
        initEnv()
        val backend =
            AwsBackend.builder().awsProfile("default").withApiKeyEnvVar().fromEnv().build()

        assertThat(backend.awsCredentialsProvider()).isPresent
        assertThat(backend.apiKey()).isEmpty
    }

    @Test
    @DisabledIf("hasRegionInEnvironment")
    fun fromEnvUsesRegionOfProfile(@TempDir directory: Path) {
        val configFile = directory.resolve("config")
        configFile.writeText(
            """
            [default]
            region = us-east-1
            [profile dev]
            region = eu-west-1
            [profile without-region]
            output = json
            """
                .trimIndent()
        )
        setProperty(PROP_AWS_CONFIG_FILE, configFile.toString())

        fun regionOf(profile: String) =
            AwsBackend.builder()
                .awsProfile(profile)
                .withoutApiKeyEnvVar()
                .fromEnv()
                .build()
                .region()

        assertThat(regionOf("dev")).hasValue(Region.EU_WEST_1)
        assertThat(regionOf("without-region")).hasValue(Region.US_EAST_1)

        setProperty(PROP_AWS_REGION, "us-west-2")
        assertThat(regionOf("dev")).hasValue(Region.US_WEST_2)
    }

    @Test
    fun skipAuthBuildWithoutCredentialsOrWorkspaceId() {
        val backend =
            AwsBackend.builder()
                .skipAuth(true)
                .baseUrl("https://aws-external-anthropic.us-east-1.api.aws")
                .build()

        assertThat(backend.skipAuth()).isTrue()
        assertThat(backend.awsCredentialsProvider()).isEmpty
        assertThat(backend.apiKey()).isEmpty
        assertThat(backend.workspaceId()).isEmpty
    }

    @Test
    fun skipAuthNoAuthHeaders() {
        val backend =
            AwsBackend.builder()
                .skipAuth(true)
                .baseUrl("https://aws-external-anthropic.us-east-1.api.aws")
                .build()

        val request = createRequest()
        val authorized = backend.authorizeRequest(request)

        assertThat(authorized.headers.names()).doesNotContain("authorization")
    }

    @Test
    fun skipAuthNoWorkspaceIdHeader() {
        val backend =
            AwsBackend.builder()
                .skipAuth(true)
                .baseUrl("https://aws-external-anthropic.us-east-1.api.aws")
                .build()

        val request = createRequest()
        val prepared = backend.prepareRequest(request, emptyMap())

        assertThat(prepared.headers.names()).doesNotContain("anthropic-workspace-id")
    }

    private fun initEnv() {
        initEnv(
            isSetAccessKeyID = true,
            isSetSecretAccessKey = true,
            isSetSessionToken = true,
            isSetRegion = true,
        )
    }

    private fun initEnv(
        isSetAccessKeyID: Boolean,
        isSetSecretAccessKey: Boolean,
        isSetSessionToken: Boolean,
        isSetRegion: Boolean,
    ) {
        if (isSetAccessKeyID) setProperty(PROP_AWS_ACCESS_KEY_ID, AWS_ACCESS_KEY_ID)
        else clearProperty(PROP_AWS_ACCESS_KEY_ID)

        if (isSetSecretAccessKey) setProperty(PROP_AWS_SECRET_ACCESS_KEY, AWS_SECRET_ACCESS_KEY)
        else clearProperty(PROP_AWS_SECRET_ACCESS_KEY)

        if (isSetSessionToken) setProperty(PROP_AWS_SESSION_TOKEN, AWS_SESSION_TOKEN)
        else clearProperty(PROP_AWS_SESSION_TOKEN)

        if (isSetRegion) setProperty(PROP_AWS_REGION, AWS_REGION)
        else clearProperty(PROP_AWS_REGION)
    }

    private fun clearEnv() {
        clearProperty(PROP_AWS_CONFIG_FILE)
        initEnv(
            isSetAccessKeyID = false,
            isSetSecretAccessKey = false,
            isSetSessionToken = false,
            isSetRegion = false,
        )
    }

    private fun AwsBackend.Builder.withApiKeyEnvVar(): AwsBackend.Builder {
        val builder = Mockito.spy(this)
        Mockito.doReturn(API_KEY).`when`(builder).getEnv(ENV_API_KEY)
        Mockito.doReturn(WORKSPACE_ID).`when`(builder).getEnv(ENV_WORKSPACE_ID)
        return builder
    }

    private fun AwsBackend.Builder.withoutApiKeyEnvVar(): AwsBackend.Builder {
        val builder = Mockito.spy(this)
        Mockito.doReturn(null).`when`(builder).getEnv(ENV_API_KEY)
        Mockito.doReturn(WORKSPACE_ID).`when`(builder).getEnv(ENV_WORKSPACE_ID)
        return builder
    }

    @Suppress("unused") private fun hasRegionInEnvironment() = hasRegionInEnvironment

    @Suppress("unused") private fun hasCredentialsInEnvironment() = hasCredentialsInEnvironment

    private fun messageParams(): MessageCreateParams =
        MessageCreateParams.builder().model("model").maxTokens(1).addUserMessage("hello").build()

    private fun createRequest(): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.POST)
            .baseUrl("https://aws-external-anthropic.us-east-1.api.aws/v1/messages")
            .body(json(jsonMapper(), jsonMapper().readValue("{}", ObjectNode::class.java)))
            .build()
}

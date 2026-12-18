package com.anthropic.bedrock.backends

import com.anthropic.aws.auth.AwsAuthUtil
import com.anthropic.backends.Backend
import com.anthropic.client.AnthropicClient
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.client.okhttp.OkHttpClient
import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpRequestBody
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.bodyToJson
import com.anthropic.core.http.json
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.AnthropicIoException
import com.anthropic.errors.AnthropicServiceException
import com.anthropic.models.beta.messages.MessageCountTokensParams as BetaMessageCountTokensParams
import com.anthropic.models.beta.messages.MessageCreateParams as BetaMessageCreateParams
import com.anthropic.models.messages.MessageCountTokensParams
import com.anthropic.models.messages.MessageCreateParams
import com.fasterxml.jackson.databind.node.ObjectNode
import com.sun.net.httpserver.HttpServer
import java.io.BufferedReader
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.FilterInputStream
import java.io.IOException
import java.io.InputStream
import java.io.InputStreamReader
import java.io.OutputStream
import java.io.SequenceInputStream
import java.lang.System.clearProperty
import java.lang.System.setProperty
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException
import java.net.URI
import java.security.MessageDigest
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Base64
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import kotlin.concurrent.thread
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatNoException
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.condition.DisabledIf
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.EnumSource
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.Mockito
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
import software.amazon.awssdk.auth.credentials.AwsSessionCredentials
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
import software.amazon.awssdk.core.exception.SdkClientException
import software.amazon.awssdk.http.ContentStreamProvider
import software.amazon.awssdk.http.SdkHttpMethod
import software.amazon.awssdk.http.SdkHttpRequest
import software.amazon.awssdk.http.auth.aws.signer.AwsV4HttpSigner
import software.amazon.awssdk.http.auth.spi.signer.HttpSigner
import software.amazon.awssdk.http.auth.spi.signer.SignRequest
import software.amazon.awssdk.identity.spi.AwsCredentialsIdentity
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.regions.providers.DefaultAwsRegionProviderChain
import software.amazon.eventstream.HeaderValue
import software.amazon.eventstream.Message

@ResourceLock("environment")
internal class BedrockBackendTest {
    companion object {
        private const val API_KEY = "AKIAIOSFODNN7EXAMPLE"
        private const val AWS_ACCESS_KEY_ID = "AKIAIOSFODNN7EXAMPLE"
        private const val AWS_SECRET_ACCESS_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY"
        private const val AWS_SESSION_TOKEN = "FwoGZXIvYXdzEJr..."
        private const val AWS_REGION = "us-east-1"
        private const val MODEL_ID = "anthropic.claude-3-5-sonnet-20240620-v1:0"
        private const val MODEL_ARN =
            "arn:aws:bedrock:$AWS_REGION:123456789012:inference-profile/us.$MODEL_ID"
        private const val ANTHROPIC_VERSION = "2024-01-01"
        private const val CUSTOM_HOST =
            "vpce-0123456789abcdef0.bedrock-runtime.$AWS_REGION.vpce.amazonaws.com"
        private const val CUSTOM_BASE_URL = "https://$CUSTOM_HOST"
        private const val TEXT_DELTA =
            """{"type":"content_block_delta","index":0,"delta":{"type":"text_delta","text":"Hello"}}"""
        private const val MESSAGE_STOP = """{"type":"message_stop"}"""
        private const val THROTTLED = """{"message":"Too many requests"}"""
        private const val SYSTEM = "Réponds en français."
        private const val USER_MESSAGE = "こんにちは 👋"
        private const val TOOL_NAME = "get_weather"

        /** The fields of the JSON that [CountTokensCall] asks to count, but for the model. */
        private const val COUNTED_JSON =
            """
            "system":"$SYSTEM",
            "messages":[{"role":"user","content":"$USER_MESSAGE"}],
            "tools":[{"name":"$TOOL_NAME","input_schema":{"type":"object"}}]
            """

        // The names of the system properties recognised by AWS when resolving
        // credentials. The AWS SDK does not provide public constants for these
        // property names (see "software.amazon.awssdk.core.SdkSystemSetting").
        private const val PROP_AWS_ACCESS_KEY_ID = "aws.accessKeyId"
        private const val PROP_AWS_SECRET_ACCESS_KEY = "aws.secretAccessKey"
        private const val PROP_AWS_SESSION_TOKEN = "aws.sessionToken"
        private const val PROP_AWS_REGION = "aws.region"

        private const val ENV_API_KEY = "AWS_BEARER_TOKEN_BEDROCK"
        private const val ENV_BASE_URL = "ANTHROPIC_BEDROCK_BASE_URL"

        private val COUNT_TOKENS_PARAMS =
            MessageCountTokensParams.builder()
                .model(MODEL_ID)
                .system(SYSTEM)
                .messages(
                    JsonValue.from(listOf(mapOf("role" to "user", "content" to USER_MESSAGE)))
                )
                .tools(
                    JsonValue.from(
                        listOf(
                            mapOf("name" to TOOL_NAME, "input_schema" to mapOf("type" to "object"))
                        )
                    )
                )
                .putAdditionalHeader("anthropic-version", ANTHROPIC_VERSION)
                .build()

        private val BETA_COUNT_TOKENS_PARAMS =
            BetaMessageCountTokensParams.builder()
                .model(MODEL_ID)
                .system(SYSTEM)
                .messages(
                    JsonValue.from(listOf(mapOf("role" to "user", "content" to USER_MESSAGE)))
                )
                .tools(
                    JsonValue.from(
                        listOf(
                            mapOf("name" to TOOL_NAME, "input_schema" to mapOf("type" to "object"))
                        )
                    )
                )
                .addBeta("b1")
                .addBeta("b2")
                .putAdditionalHeader("anthropic-version", ANTHROPIC_VERSION)
                .build()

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

    /** A way to count the same tokens, and the InvokeModel body that it asks Bedrock to count. */
    enum class CountTokensCall(val countedJson: String, val count: (AnthropicClient) -> Long) {
        SYNC(
            """{"anthropic_version":"$ANTHROPIC_VERSION","max_tokens":1024,$COUNTED_JSON}""",
            { it.messages().countTokens(COUNT_TOKENS_PARAMS).inputTokens() },
        ),
        ASYNC(
            SYNC.countedJson,
            { it.async().messages().countTokens(COUNT_TOKENS_PARAMS).get().inputTokens() },
        ),
        BETA_SYNC(
            """
            {
              "anthropic_version":"$ANTHROPIC_VERSION",
              "anthropic_beta":["b1","b2"],
              "max_tokens":1024,
              $COUNTED_JSON
            }
            """,
            { it.beta().messages().countTokens(BETA_COUNT_TOKENS_PARAMS).inputTokens() },
        ),
        BETA_ASYNC(
            BETA_SYNC.countedJson,
            {
                it.async()
                    .beta()
                    .messages()
                    .countTokens(BETA_COUNT_TOKENS_PARAMS)
                    .get()
                    .inputTokens()
            },
        ),
    }

    @BeforeEach
    fun setUp() {
        clearEnv()
    }

    @AfterEach
    fun tearDown() {
        // Ensure a clean state before any `@DisabledIf` annotation is processed for the _next_
        // test, as that annotation is processed before `@BeforeEach fun setUp()` is invoked.
        clearEnv()
    }

    @Test
    fun doesNotSupportMessageThreads() {
        initEnv()
        val backend = BedrockBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        assertThat(backend.supportsMessageThreads()).isFalse()
    }

    @Test
    fun awsSessionCredentialsFromEnv() {
        initEnv()
        val backend = BedrockBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        // When the session token is present, the provided credentials should
        // have a different type to the type when it is absent.
        assertThat(backend.awsCredentials).isExactlyInstanceOf(AwsSessionCredentials::class.java)

        assertThat(backend.awsCredentials.accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.awsCredentials.secretAccessKey()).isEqualTo(AWS_SECRET_ACCESS_KEY)
        assertThat((backend.awsCredentials as AwsSessionCredentials).sessionToken())
            .isEqualTo(AWS_SESSION_TOKEN)
    }

    @Test
    fun awsCredentialsExplicitWithoutRegion() {
        assertThatThrownBy {
                BedrockBackend.builder()
                    .awsCredentials(
                        AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                    )
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("region")
    }

    @Test
    fun throwsIoExceptionWhenConnectionDropsFetchingCredentials() {
        val error = SdkClientException.create("Failed to load", SocketException("Connection reset"))
        val backend =
            BedrockBackend.builder()
                .awsCredentialsProvider { throw error }
                .region(Region.EU_WEST_1)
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

        assertThatThrownBy { BedrockBackend.builder().fromEnv { throw error } }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(error)
    }

    @Test
    fun awsCredentialsExplicitWithRegion() {
        val backend =
            BedrockBackend.builder()
                .awsCredentials(
                    AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                )
                .region(Region.EU_WEST_1)
                .build()

        assertThat(backend.awsCredentials.accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.awsCredentials.secretAccessKey()).isEqualTo(AWS_SECRET_ACCESS_KEY)
        assertThat(backend.region).isEqualTo(Region.EU_WEST_1)
    }

    @Test
    fun awsCredentialsProviderExplicitToFromEnvWithRegion() {
        initEnv()
        // Set the API key (mock) environment variable. It should be ignored when the explicit
        // credentials provider is given.
        val backend =
            BedrockBackend.builder()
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

        assertThat(backend.awsCredentials).isExactlyInstanceOf(AwsBasicCredentials::class.java)
        assertThat(backend.awsCredentials.accessKeyId()).isEqualTo("Alt:$AWS_ACCESS_KEY_ID")
        assertThat(backend.awsCredentials.secretAccessKey()).isEqualTo("Alt:$AWS_SECRET_ACCESS_KEY")
        assertThat(backend.region.toString()).isEqualTo(AWS_REGION)
    }

    @Test
    // Skip test if AWS credentials are defined in the environment (either in environment variables
    // or an AWS configuration), otherwise the test will fail as it expects nothing to be set.
    @DisabledIf("hasCredentialsInEnvironment")
    fun awsCredentialsProviderExplicitToFromEnvButNotResolvedWithRegion() {
        initEnv(
            isSetAccessKeyID = false,
            isSetSecretAccessKey = false,
            isSetSessionToken = false,
            isSetRegion = true,
        )
        assertThatThrownBy {
                BedrockBackend.builder()
                    .fromEnv(DefaultCredentialsProvider.builder().build())
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("No AWS access key ID or AWS secret access key found.")
    }

    @Test
    // Skip test if AWS region is defined in the environment (either in an environment variable or
    // an AWS configuration), otherwise the test will fail as it expects nothing to be set.
    @DisabledIf("hasRegionInEnvironment")
    fun awsCredentialsProviderViaFromEnvWithNoRegion() {
        initEnv(
            isSetAccessKeyID = true,
            isSetSecretAccessKey = true,
            isSetSessionToken = true,
            isSetRegion = false,
        )
        assertThatThrownBy { BedrockBackend.builder().fromEnv().build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("No AWS region found.")
    }

    @Test
    fun awsCredentialsProviderClashWithApiKey() {
        initEnv()
        assertThatThrownBy {
                BedrockBackend.builder()
                    .apiKey(API_KEY)
                    .awsCredentialsProvider(DefaultCredentialsProvider.builder().build())
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("An AWS credentials provider or an API key must be set, but not both.")
    }

    @Test
    fun awsCredentialsProviderClashWithApiKeyViaFromEnv() {
        initEnv()
        assertThatThrownBy {
                BedrockBackend.builder().withoutApiKeyEnvVar().apiKey(API_KEY).fromEnv().build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("An AWS credentials provider or an API key must be set, but not both.")
    }

    @Test
    fun apiKeyClashWithAwsCredentialsProvider() {
        initEnv()
        assertThatThrownBy {
                BedrockBackend.builder()
                    .awsCredentialsProvider(DefaultCredentialsProvider.builder().build())
                    .apiKey(API_KEY)
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("Credentials provider already set.")
    }

    @Test
    fun apiKeyClashWithAwsCredentialsProviderViaFromEnv() {
        initEnv()
        val builder = BedrockBackend.builder().withApiKeyEnvVar()

        assertThatThrownBy {
                builder
                    .awsCredentialsProvider(DefaultCredentialsProvider.builder().build())
                    .fromEnv()
                    .build()
            }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("Credentials provider already set.")
    }

    @Test
    fun apiKeySetSoNoCredentialsProviderToAccessCredentials() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.EU_WEST_1).build()

        assertThat(backend.apiKey()).hasValue(API_KEY)
        assertThat(backend.awsCredentialsProvider()).isEmpty

        assertThatThrownBy { backend.awsCredentials }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("AWS credentials provider was not set.")
    }

    @Test
    fun awsCredentialsProviderExplicitWithRegion() {
        val awsCredentialsProvider =
            AwsAuthUtil.providerOf(
                AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
            )
        val backend =
            BedrockBackend.builder()
                .awsCredentialsProvider(awsCredentialsProvider)
                .region(Region.EU_WEST_1)
                .build()

        assertThat(backend.awsCredentialsProvider()).hasValue(awsCredentialsProvider)
        assertThat(backend.apiKey()).isEmpty
        assertThat(backend.awsCredentials).isExactlyInstanceOf(AwsBasicCredentials::class.java)
        assertThat(backend.awsCredentials.accessKeyId()).isEqualTo(AWS_ACCESS_KEY_ID)
        assertThat(backend.awsCredentials.secretAccessKey()).isEqualTo(AWS_SECRET_ACCESS_KEY)
        assertThat(backend.region).isEqualTo(Region.EU_WEST_1)
    }

    @Test
    fun apiKeyFromEnv() {
        // The AWS credentials are set, but they should be ignored because the API key environment
        // variable is set and `fromEnv()` is not explicitly passed an AWS credentials provider.
        initEnv()
        val backend = BedrockBackend.builder().withApiKeyEnvVar().fromEnv().build()

        assertThat(backend.apiKey()).hasValue(API_KEY)
        assertThat(backend.region.toString()).isEqualTo(AWS_REGION)
    }

    @Test
    fun regionPresent() {
        initEnv()
        val backend = BedrockBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        assertThat(backend.awsCredentials).isExactlyInstanceOf(AwsSessionCredentials::class.java)
        assertThat(backend.region.toString()).isEqualTo(AWS_REGION)
    }

    @Test
    fun builderMissingCredentials() {
        // Make credentials available from the environment, but do not use them when building the
        // backend.
        initEnv()

        assertThatThrownBy { BedrockBackend.builder().build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageStartingWith("No AWS credentials provider or API key was set.")
    }

    @Test
    fun builderMissingEverything() {
        // Make credentials available from the environment, but do not use them
        // when building the backend.
        initEnv()

        assertThatThrownBy { BedrockBackend.builder().build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
    }

    @Test
    fun regionExplicitWithoutAwsCredentials() {
        assertThatThrownBy { BedrockBackend.builder().region(Region.US_EAST_1).build() }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessage("No AWS credentials provider or API key was set.")
    }

    @Test
    fun baseUrl() {
        initEnv()
        val backend = BedrockBackend.builder().withoutApiKeyEnvVar().fromEnv().build()

        assertThat(backend.awsCredentials).isExactlyInstanceOf(AwsSessionCredentials::class.java)
        assertThat(backend.baseUrl()).isEqualTo("https://bedrock-runtime.$AWS_REGION.amazonaws.com")
    }

    @Test
    fun baseUrlOtherRegion() {
        initEnv()
        // Try with a *different* region to confirm that it is not hard-coded.
        val otherRegion = "eu-west-1"
        setProperty(PROP_AWS_REGION, otherRegion)
        val backend = BedrockBackend.fromEnv()

        assertThat(AWS_REGION).isNotEqualTo(otherRegion)
        assertThat(backend.baseUrl())
            .isEqualTo("https://bedrock-runtime.$otherRegion.amazonaws.com")
    }

    @Test
    fun baseUrlOverride() {
        val backend =
            BedrockBackend.builder()
                .apiKey(API_KEY)
                .region(Region.US_EAST_1)
                .baseUrl(CUSTOM_BASE_URL)
                .build()

        assertThat(backend.baseUrl()).isEqualTo(CUSTOM_BASE_URL)
    }

    @Test
    fun baseUrlFromEnv() {
        initEnv()
        val builder = BedrockBackend.builder().withoutApiKeyEnvVar()
        Mockito.doReturn(CUSTOM_BASE_URL).`when`(builder).getEnv(ENV_BASE_URL)

        val backend = builder.fromEnv().build()

        assertThat(backend.baseUrl()).isEqualTo(CUSTOM_BASE_URL)
    }

    @Test
    fun prepareRequestMissingJSON() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest(null, "v1", "messages")

        assertThat(request.body()).isEmpty
        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Request has no body")
    }

    @Test
    fun prepareRequestEmptyJSON() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("{}", "v1", "messages")

        assertThat(request.body()).isPresent
        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("No model found in body")
    }

    @Test
    fun prepareRequestNoPathSegments() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        // Request does not contain any path segments.
        val request = createRequest("""{"model":"$MODEL_ID"}""")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Request missing all path segments")
    }

    @Test
    fun prepareRequestAlreadyPrepared() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        // Request contains "model" as first path segment, which strongly
        // suggests it has already been through the "prepareRequest" function.
        val request = createRequest("""{}""", "model", MODEL_ID)

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(IllegalArgumentException::class.java)
            .hasMessageStartingWith("Request already prepared")
    }

    @Test
    fun prepareRequestMissingV1() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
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
        initEnv()
        val backend = BedrockBackend.fromEnv()
        // Request does not contain a "messages" path segment.
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageStartingWith("Missing service name")
    }

    @Test
    fun prepareRequestUnsupportedServiceName() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "not-messages")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Service is not supported for Bedrock: not-messages")
    }

    @Test
    fun prepareRequestCompletionsAPIUnsupported() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "complete")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Service is not supported for Bedrock: complete")
    }

    @Test
    fun prepareRequestMessagesBatchesNotSupported() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages", "batches")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageStartingWith("Batch API is not supported")
    }

    @Test
    fun prepareRequestMessagesCountTokens() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest(
                """{"model":"$MODEL_ID","stream":false,$COUNTED_JSON}""",
                "v1",
                "messages",
                "count_tokens",
            )
        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(preparedRequest.pathSegments).containsExactly("model", MODEL_ID, "count-tokens")
        assertThat(preparedRequest.headers.values("anthropic-version")).isEmpty()
        assertThat(preparedRequest.body().get().contentType()).isEqualTo("application/json")
        assertThat(countedBody(preparedRequest))
            .isEqualTo(parseJson(CountTokensCall.SYNC.countedJson))
    }

    @ParameterizedTest
    @CsvSource(
        delimiter = '|',
        value =
            [
                """{"max_tokens":1} | 1""",
                """{"max_tokens":1,"thinking":{"type":"enabled","budget_tokens":2048}} | 1""",
                """{"max_tokens":null} | 1024""",
                """{"thinking":{"type":"enabled","budget_tokens":2048}} | 2049""",
                """{"thinking":{"type":"enabled","budget_tokens":1024}} | 1025""",
                """{"thinking":{"type":"enabled","budget_tokens":1023}} | 1024""",
                """{"thinking":{"type":"adaptive"}} | 1024""",
                """{"thinking":{"type":"disabled"}} | 1024""",
            ],
    )
    fun prepareRequestMessagesCountTokensMaxTokens(body: String, maxTokens: Int) {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest(
                parseJson(body).put("model", MODEL_ID).toString(),
                "v1",
                "messages",
                "count_tokens",
            )
        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(countedBody(preparedRequest).get("max_tokens").asInt()).isEqualTo(maxTokens)
    }

    @ParameterizedTest
    @ValueSource(strings = [MODEL_ARN, "a;b"])
    fun prepareRequestMessagesCountTokensModelStaysOnePathSegment(model: String) {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$model"}""", "v1", "messages", "count_tokens")
        val preparedRequest = backend.prepareRequest(request, emptyMap())

        assertThat(preparedRequest.pathSegments).containsExactly("model", model, "count-tokens")
    }

    @ParameterizedTest
    @ValueSource(strings = ["", ";x", ".", "..", "..;x"])
    fun prepareRequestMessagesCountTokensModelEmptyOrDotSegmentThrows(model: String) {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$model"}""", "v1", "messages", "count_tokens")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(IllegalStateException::class.java)
    }

    @Test
    fun prepareRequestMessagesOtherEndpointsNotSupported() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages", "new_endpoint")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessageContaining("messages/new_endpoint")
    }

    @Test
    fun prepareRequestMessages() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val pathSegments = preparedRequest.pathSegments

        // Path segments: "/model/<MODEL_ID>/invoke"
        assertThat(pathSegments.size).isEqualTo(3)
        assertThat(pathSegments[0]).isEqualTo("model")
        assertThat(pathSegments[1]).isEqualTo(MODEL_ID)
        assertThat(pathSegments[2]).isEqualTo("invoke")

        // "model" should be removed from JSON body and "anthropic_version"
        // should be added.
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()
        assertThat(json!!.get("model")).isNull()
        assertThat(json.get("anthropic_version").asText()).isEqualTo(ANTHROPIC_VERSION)
    }

    @Test
    fun prepareRequestMessagesStreaming() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID", "stream":true}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val pathSegments = preparedRequest.pathSegments

        // Path segments: "/model/<MODEL_ID>/invoke-with-response-stream"
        assertThat(pathSegments.size).isEqualTo(3)
        assertThat(pathSegments[0]).isEqualTo("model")
        assertThat(pathSegments[1]).isEqualTo(MODEL_ID)
        assertThat(pathSegments[2]).isEqualTo("invoke-with-response-stream")

        // "model" and "stream" should be removed from JSON body and
        // "anthropic_version" should be added.
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()
        assertThat(json!!.get("model")).isNull()
        assertThat(json.get("stream")).isNull()
        assertThat(json.get("anthropic_version").asText()).isEqualTo(ANTHROPIC_VERSION)
    }

    @Test
    fun prepareRequestMessagesStreamingExplicitlyDisabled() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID", "stream":false}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val pathSegments = preparedRequest.pathSegments
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        // Check that it is the value of the "stream" property, not its mere
        // presence that causes a streaming request to be prepared. Similar
        // request details are tested more completely elsewhere.
        assertThat(pathSegments.size).isEqualTo(3)
        assertThat(pathSegments[2]).isEqualTo("invoke")

        // "stream" should be removed from JSON body.
        assertThat(json).isNotNull()
        assertThat(json!!.get("stream")).isNull()
    }

    @ParameterizedTest
    @ValueSource(strings = [MODEL_ARN, "a;b", "...;x", "x;.."])
    fun prepareRequestMessagesModelStaysOnePathSegment(model: String) {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$model"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val pathSegments = preparedRequest.pathSegments

        assertThat(pathSegments.size).isEqualTo(3)
        assertThat(pathSegments[0]).isEqualTo("model")
        assertThat(pathSegments[1]).isEqualTo(model)
        assertThat(pathSegments[2]).isEqualTo("invoke")
    }

    @ParameterizedTest
    @ValueSource(strings = [".", "..", "..;x", ".;x", "..;"])
    fun prepareRequestMessagesModelDotSegmentThrows(model: String) {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$model"}""", "v1", "messages")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageStartingWith("Path segment \"$model\" is a dot-segment")
    }

    @ParameterizedTest
    @ValueSource(strings = ["", ";x", ";", ";a=b"])
    fun prepareRequestMessagesModelEmptyThrows(model: String) {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$model"}""", "v1", "messages")

        assertThatThrownBy { backend.prepareRequest(request, emptyMap()) }
            .isExactlyInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("must be non-empty")
    }

    @Test
    fun prepareRequestMovesVersionHeaderIntoBody() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(preparedRequest.headers.values("anthropic-version")).isEmpty()
        assertThat(json!!.get("anthropic_version").asText()).isEqualTo(ANTHROPIC_VERSION)
    }

    @Test
    fun prepareRequestMovesLastVersionHeaderValueIntoBody() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .putHeader("anthropic-version", "2024-01-02")
                .build()
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(preparedRequest.headers.values("anthropic-version")).isEmpty()
        assertThat(json!!.get("anthropic_version").asText()).isEqualTo("2024-01-02")
    }

    @Test
    fun prepareRequestWithoutVersionHeaderAddsNoBodyVersion() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .removeHeaders("anthropic-version")
                .build()
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json!!.has("anthropic_version")).isFalse()
    }

    @Test
    fun managedAgentsRequestIsSignedForTheManagedAgentsHost() {
        val request = authorizedRequest(sigV4Backend()) { it.beta().bedrock().agents().list() }

        assertThat(request.baseUrl)
            .isEqualTo("https://bedrock.us-east-1.amazonaws.com/anthropic/v1/agents")
        assertThat(request.headers.values("Host"))
            .containsExactly("bedrock.us-east-1.amazonaws.com")
        assertThat(request.headers.values("Authorization").single())
            .startsWith("AWS4-HMAC-SHA256")
            .contains("/us-east-1/bedrock/aws4_request")
    }

    @Test
    fun managedAgentsRequestSignatureCoversThePrefixedPath() {
        val request = authorizedRequest(sigV4Backend()) { it.beta().bedrock().agents().list() }

        assertThat(request.headers.values("Authorization").single())
            .isEqualTo(
                sigV4Authorization(
                    request,
                    "https://bedrock.us-east-1.amazonaws.com/anthropic/v1/agents",
                )
            )
    }

    @Test
    fun managedAgentsRequestCarriesAnApiKeyAsABearerToken() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()

        val request = authorizedRequest(backend) { it.beta().bedrock().agents().list() }

        assertThat(request.baseUrl)
            .isEqualTo("https://bedrock.us-east-1.amazonaws.com/anthropic/v1/agents")
        assertThat(request.headers.values("Authorization")).containsExactly("Bearer $API_KEY")
    }

    @Test
    fun managedAgentsRequestKeepsABaseUrlSetWithOptions() {
        val request =
            authorizedRequest(sigV4Backend()) { client ->
                val proxied = client.withOptions { it.baseUrl("https://bedrock.example.com") }
                proxied.beta().bedrock().agents().list()
            }

        assertThat(request.baseUrl).isEqualTo("https://bedrock.example.com/v1/agents")
    }

    @Test
    fun managedAgentsRequestKeepsABaseUrlSetOnTheBackend() {
        val backend =
            BedrockBackend.builder()
                .apiKey(API_KEY)
                .region(Region.US_EAST_1)
                .baseUrl("https://bedrock.example.com")
                .build()

        val request = authorizedRequest(backend) { it.beta().bedrock().agents().list() }

        assertThat(request.baseUrl).isEqualTo("https://bedrock.example.com/v1/agents")
    }

    @Test
    fun managedAgentsRequestDoesNotDoubleAPrefixInABaseUrlSetWithOptions() {
        val request =
            authorizedRequest(sigV4Backend()) { client ->
                val proxied =
                    client.withOptions {
                        it.baseUrl("https://bedrock.us-east-1.amazonaws.com/anthropic")
                    }
                proxied.beta().bedrock().agents().list()
            }

        assertThat(request.baseUrl)
            .isEqualTo("https://bedrock.us-east-1.amazonaws.com/anthropic/v1/agents")
    }

    @Test
    fun managedAgentsRequestIsRoutedByItsQualifiersAlone() {
        val request = createRequest(null, "v1", "agents")

        val preparedRequest =
            sigV4Backend().prepareRequest(request, mapOf("beta" to "true", "bedrock" to "true"))

        assertThat(preparedRequest.baseUrl)
            .isEqualTo("https://bedrock.us-east-1.amazonaws.com/anthropic")
    }

    @Test
    fun prepareRequestWithOneArgumentPreparesAsWithNoQualifiers() {
        val backend = sigV4Backend()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")

        val preparedRequest = backend.prepareRequest(request)

        val expectedRequest = backend.prepareRequest(request, emptyMap())
        assertThat(preparedRequest.pathSegments).containsExactly("model", MODEL_ID, "invoke")
        assertThat(preparedRequest.pathSegments).isEqualTo(expectedRequest.pathSegments)
        assertThat(preparedRequest.headers).isEqualTo(expectedRequest.headers)
        assertThat(bodyToJson(jsonMapper(), preparedRequest.body().getOrNull()))
            .isEqualTo(bodyToJson(jsonMapper(), expectedRequest.body().getOrNull()))
    }

    @Test
    fun betaMessagesRequestKeepsTheRuntimeHost() {
        val params =
            BetaMessageCreateParams.builder()
                .model(MODEL_ID)
                .maxTokens(1)
                .addUserMessage("hello")
                .build()

        val request = authorizedRequest(sigV4Backend()) { it.beta().messages().create(params) }

        assertThat(request.baseUrl)
            .isEqualTo("https://bedrock-runtime.us-east-1.amazonaws.com/model/$MODEL_ID/invoke")
    }

    @Test
    fun firstPartyAgentsRequestIsNotSupported() {
        assertThatThrownBy { authorizedRequest(sigV4Backend()) { it.beta().agents().list() } }
            .isExactlyInstanceOf(AnthropicException::class.java)
            .hasMessage("Service is not supported for Bedrock: agents.")
    }

    @Test
    fun prepareRequestNotBeta() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        // Only check that there is no header and no property in the body
        // specifying a beta version. The rest is tested elsewhere.
        assertThat(preparedRequest.headers.values("anthropic-beta").size).isEqualTo(0)

        // "model" and "stream" should be removed from JSON body and
        // "anthropic_version" should be added.
        assertThat(json).isNotNull()
        assertThat(json!!.get("anthropic_beta")).isNull()
    }

    @Test
    fun prepareRequestBetaOneHeaderOneVersion() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .putHeader("anthropic-beta", "b1")
                .build()
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()

        val betaJson = json!!.get("anthropic_beta")

        // The beta versions from headers should be listed in a JSON array in the body, and the
        // header should be removed so that it is neither signed nor sent.
        assertThat(preparedRequest.headers.values("anthropic-beta")).isEmpty()
        assertThat(betaJson).isNotNull()
        assertThat(betaJson.size()).isEqualTo(1)
        assertThat(betaJson[0].asText()).isEqualTo("b1")
    }

    @Test
    fun prepareRequestBetaThreeHeadersTwoVersions() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .putHeader("anthropic-beta", "b1")
                .putHeader("anthropic-beta", "b2")
                .putHeader("anthropic-beta", "b2") // Deliberate duplicate
                .build()
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()

        val betaJson = json!!.get("anthropic_beta")

        assertThat(preparedRequest.headers.values("anthropic-beta")).isEmpty()
        assertThat(betaJson).isNotNull()

        // The order of the versions is indeterminate, so convert to a list (not
        // a set, as we want to see if duplicates were removed) and check that
        // the expected values are contained.
        val betaVersions = betaJson.map { it.asText() }.toList()

        assertThat(betaVersions.size).isEqualTo(2) // Duplicate removed
        assertThat(betaVersions).contains("b1")
        assertThat(betaVersions).contains("b2")
    }

    @Test
    fun prepareRequestBetaFourHeadersSixVersions() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .putHeader("anthropic-beta", "b1,b5,b6")
                .putHeader("anthropic-beta", "b3,b4,b2,b2")
                .putHeader("anthropic-beta", "b2")
                .putHeader("anthropic-beta", "b5")
                .build()
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()

        val betaJson = json!!.get("anthropic_beta")

        assertThat(preparedRequest.headers.values("anthropic-beta")).isEmpty()
        assertThat(betaJson).isNotNull()

        val betaVersions = betaJson.map { it.asText() }.toList()

        assertThat(betaVersions.size).isEqualTo(6)
        assertThat(betaVersions).contains("b1")
        assertThat(betaVersions).contains("b2")
        assertThat(betaVersions).contains("b3")
        assertThat(betaVersions).contains("b4")
        assertThat(betaVersions).contains("b5")
        assertThat(betaVersions).contains("b6")
    }

    @Test
    fun prepareRequestBetaHeaderMergedWithBodyBetas() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest(
                    """{"model":"$MODEL_ID", "anthropic_beta":["b0","b2"]}""",
                    "v1",
                    "messages",
                )
                .toBuilder()
                .putHeader("anthropic-beta", "b1,b2")
                .putHeader("anthropic-beta", "b3")
                .build()
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()

        // The body's beta versions are retained first, in their original order; header versions
        // are appended after; duplicates are removed (first occurrence wins); nothing is dropped.
        val betaVersions = json!!.get("anthropic_beta").map { it.asText() }.toList()

        assertThat(betaVersions).containsExactly("b0", "b2", "b1", "b3")
        assertThat(preparedRequest.headers.values("anthropic-beta")).isEmpty()
    }

    @Test
    fun prepareRequestBetaBodyOnlyNoHeader() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest(
                """{"model":"$MODEL_ID", "anthropic_beta":["b2","b1"]}""",
                "v1",
                "messages",
            )
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()

        // With no header betas, the body's beta versions are left exactly as the caller set them.
        val betaVersions = json!!.get("anthropic_beta").map { it.asText() }.toList()

        assertThat(betaVersions).containsExactly("b2", "b1")
    }

    @Test
    fun prepareRequestBetaWhitespaceAndEmptyTokens() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .putHeader("anthropic-beta", " b1 , b2 ,, ")
                .putHeader("anthropic-beta", "b3 ")
                .build()
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json).isNotNull()

        // Comma-joined header values are split, whitespace is trimmed and empty tokens dropped.
        val betaVersions = json!!.get("anthropic_beta").map { it.asText() }.toList()

        assertThat(betaVersions).containsExactly("b1", "b2", "b3")
        assertThat(preparedRequest.headers.values("anthropic-beta")).isEmpty()
    }

    @Test
    fun prepareRequestMovesUserProfileIdHeaderIntoBody() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .putHeader("anthropic-user-profile-id", "uprof_1")
                .build()
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(preparedRequest.headers.values("anthropic-user-profile-id")).isEmpty()
        assertThat(json!!.get("user_profile_id").asText()).isEqualTo("uprof_1")
    }

    @Test
    fun prepareRequestWithoutUserProfileIdAddsNoBodyField() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
        val preparedRequest = backend.prepareRequest(request, emptyMap())
        val json = bodyToJson(jsonMapper(), preparedRequest.body().getOrNull())

        assertThat(json!!.has("user_profile_id")).isFalse()
    }

    @Test
    fun authorizeRequestAlreadyAuthorized() {
        initEnv()
        val backend = BedrockBackend.fromEnv()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://bedrock-runtime.us-east-1.amazonaws.com/path1/path2")
                .addPathSegment("path-1")
                .putQueryParam("param-1", "param-value-1")
                .putHeader("content-type", "on/request")
                .putHeader("X-Test", "header-value")
                .build()
        val authorizedRequest = backend.authorizeRequest(request)

        // A request that already carries an authorization header (e.g. added by an interceptor)
        // is passed through unchanged instead of being signed again.
        assertThat(backend.authorizeRequest(authorizedRequest)).isSameAs(authorizedRequest)
    }

    @Test
    fun authorizeRequestContentTypeFromHeaders() {
        initEnv()
        val backend = BedrockBackend.builder().withoutApiKeyEnvVar().fromEnv().build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://bedrock-runtime.us-east-1.amazonaws.com/path1/path2")
                .addPathSegment("path-1")
                .addPathSegment("path-2")
                .putQueryParam("param-1", "param-value-1a")
                .putQueryParam("param-1", "param-value-1b")
                .putQueryParam("param-2", "param-value-2")
                // Content type in a header will be used in the signed request.
                .putHeader("content-type", "on/request")
                .putHeader("X-Test", "header-value-a")
                .putHeader("X-Test", "header-value-b")
                .build()
        val signedRequest = backend.authorizeRequest(request)
        val headers = signedRequest.headers

        // Check that the signed request contains all the same elements that
        // were in the original request plus the new signature-related headers.
        assertThat(signedRequest.method).isEqualTo(request.method)
        assertThat(signedRequest.baseUrl).isEqualTo(request.baseUrl)
        assertThat(signedRequest.body()).isEqualTo(request.body())

        assertThat(signedRequest.pathSegments.size).isEqualTo(2)
        assertThat(signedRequest.pathSegments[0]).isEqualTo("path-1")
        assertThat(signedRequest.pathSegments[1]).isEqualTo("path-2")

        // There is an assumption here that query parameters with multiple
        // values store those values in order of insertion. That assumption
        // holds for the current implementation.
        assertThat(signedRequest.queryParams.keys().size).isEqualTo(2)
        assertThat(signedRequest.queryParams.values("param-1").size).isEqualTo(2)
        assertThat(signedRequest.queryParams.values("param-1")[0]).isEqualTo("param-value-1a")
        assertThat(signedRequest.queryParams.values("param-1")[1]).isEqualTo("param-value-1b")
        assertThat(signedRequest.queryParams.values("param-2").size).isEqualTo(1)
        assertThat(signedRequest.queryParams.values("param-2")[0]).isEqualTo("param-value-2")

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

        // Check that the AWS signature-related headers were added to the
        // request. Their values are not of particular interest. The
        // inconsistent capitalization is unfortunately real.
        assertThat(headers.names()).contains("Authorization")
        assertThat(headers.names()).contains("Host")
        assertThat(headers.names()).contains("x-amz-content-sha256")
        assertThat(headers.names()).contains("X-Amz-Date")
    }

    @Test
    fun authorizeRequestContentTypeFromBody() {
        initEnv()
        val backend = BedrockBackend.builder().withoutApiKeyEnvVar().fromEnv().build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://bedrock-runtime.us-east-1.amazonaws.com/path1/path2")
                .addPathSegment("path-1")
                .addPathSegment("path-2")
                .putQueryParam("param-1", "param-value-1a")
                .putQueryParam("param-1", "param-value-1b")
                .putQueryParam("param-2", "param-value-2")
                .putHeader("X-Test", "header-value-a")
                .putHeader("X-Test", "header-value-b")
                // Should create a new body holding the "content-type" of
                // "application/json"
                .body(json(jsonMapper(), parseJson("{}")))
                .build()
        val signedRequest = backend.authorizeRequest(request)
        val headers = signedRequest.headers

        // Only test the content type; the rest should be the same as the main
        // test of signing.
        assertThat(headers.names()).contains("content-type")
        assertThat(headers.values("content-type").size).isEqualTo(1)
        assertThat(headers.values("content-type")[0]).isEqualTo("application/json")
    }

    @Test
    fun authorizeRequestSignsHostOfBaseUrlOverride() {
        val backend =
            BedrockBackend.builder()
                .awsCredentials(
                    AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                )
                .region(Region.US_EAST_1)
                .baseUrl(CUSTOM_BASE_URL)
                .build()
        val request =
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages")
                .toBuilder()
                .baseUrl(backend.baseUrl())
                .build()

        val headers = backend.authorizeRequest(request).headers

        assertThat(headers.values("Host")).containsExactly(CUSTOM_HOST)
        assertThat(headers.values("Authorization").single())
            .contains("/$AWS_REGION/bedrock/aws4_request")
    }

    @Test
    fun authorizeRequestPreservesStreamedBody() {
        initEnv()
        val backend = BedrockBackend.builder().withoutApiKeyEnvVar().fromEnv().build()
        // A one-shot body, like a file upload streamed from an `InputStream` or `Path`.
        val bytes = byteArrayOf(0x89.toByte(), 'P'.code.toByte(), 'N'.code.toByte(), 0x0D, 0x00)
        val inputStream = bytes.inputStream()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://bedrock-runtime.us-east-1.amazonaws.com/path1/path2")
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

        val signedRequest = backend.authorizeRequest(request)

        assertThat(signedRequest.headers.values("authorization")[0]).startsWith("AWS4-HMAC-SHA256")
        val sentBody =
            ByteArrayOutputStream().also { signedRequest.body().get().writeTo(it) }.toByteArray()
        assertThat(sentBody).isEqualTo(bytes)
        assertThat(signedRequest.body().get().contentLength()).isEqualTo(bytes.size.toLong())
    }

    @Test
    fun authorizeRequestBodyWithoutContentType() {
        initEnv()
        val backend = BedrockBackend.builder().withoutApiKeyEnvVar().fromEnv().build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://bedrock-runtime.us-east-1.amazonaws.com/path1/path2")
                .addPathSegment("path-1")
                .putQueryParam("param-1", "param-value-1")
                .putHeader("X-Test", "header-value-a")
                .body(Mockito.mock(HttpRequestBody::class.java))
                .build()

        // Only test the content type; the rest should be the same as the main
        // test of signing. If the request has a body and neither of them has a
        // content type, then no content type can be inferred. This should be a
        // fatal condition.
        assertThatThrownBy { backend.authorizeRequest(request) }
            .isExactlyInstanceOf(AnthropicInvalidDataException::class.java)
            .hasMessageContaining("no content type")
    }

    @Test
    fun authorizeRequestWithApiKey() {
        initEnv()
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.EU_WEST_1).build()
        // Include a header in the request to ensure that the authorization procedure does not
        // replace all (delete) existing headers. This request is not signed, so not much else is
        // required to be set.
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://bedrock-runtime.us-east-1.amazonaws.com/path1/path2")
                .addPathSegment("path-1")
                .putQueryParam("param-1", "param-value-1")
                .putHeader("X-Test", "header-value-a")
                .build()
        val authorizedRequest = backend.authorizeRequest(request)

        assertThat(authorizedRequest.headers.names().contains("X-Test")).isTrue
        assertThat(authorizedRequest.headers.names().contains("Authorization")).isTrue
        assertThat(authorizedRequest.headers.values("Authorization").size).isEqualTo(1)
        assertThat(authorizedRequest.headers.values("Authorization")[0])
            .isEqualTo("Bearer $API_KEY")
    }

    @Test
    fun prepareResponseReturnsServerSentEventsAsTheyAre() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val response =
            object : HttpResponse {
                override fun statusCode(): Int = 200

                override fun headers(): Headers =
                    Headers.builder().put("content-type", "text/event-stream").build()

                override fun body(): InputStream = ByteArrayInputStream(ByteArray(0))

                override fun close() {}
            }

        assertThat(backend.prepareResponse(response)).isSameAs(response)
        backend.close()
    }

    @Test
    fun prepareResponseTranslatesFramesSplitAcrossReads() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()

        val sse =
            backend
                .prepareResponse(
                    eventStreamResponse(
                        OneByteAtATimeInputStream(encode(chunk(TEXT_DELTA), chunk(MESSAGE_STOP)))
                    )
                )
                .readSse()

        assertThat(sse).isEqualTo(sseEvent(TEXT_DELTA) + sseEvent(MESSAGE_STOP))
        backend.close()
    }

    @Test
    fun prepareResponseMalformedFrameFailsStream() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val malformedChunk =
            Message(
                mapOf(":message-type" to HeaderValue.fromString("event")),
                """{"bytes":"not base64!"}""".toByteArray(),
            )

        val body =
            backend.prepareResponse(eventStreamResponse(chunk(TEXT_DELTA), malformedChunk)).body()

        assertThat(readEvent(body, TEXT_DELTA)).isEqualTo(sseEvent(TEXT_DELTA))
        assertThatThrownBy { body.readBytes() }
            .isInstanceOf(IOException::class.java)
            .hasRootCauseInstanceOf(IllegalArgumentException::class.java)
        backend.close()
    }

    @Test
    fun prepareResponseTruncatedFrameFailsStream() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val truncatedChunk = encode(chunk(MESSAGE_STOP)).let { it.copyOf(it.size - 3) }

        val body =
            backend
                .prepareResponse(
                    eventStreamResponse(
                        ByteArrayInputStream(encode(chunk(TEXT_DELTA)) + truncatedChunk)
                    )
                )
                .body()

        assertThat(readEvent(body, TEXT_DELTA)).isEqualTo(sseEvent(TEXT_DELTA))
        assertThatThrownBy { body.readBytes() }
            .isInstanceOf(IOException::class.java)
            .hasRootCauseMessage("Bedrock event stream ended mid-frame")
        backend.close()
    }

    @Test
    fun prepareResponseReadFailureFailsStream() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val failingInput =
            object : InputStream() {
                override fun read(): Int = throw IOException("Connection reset")
            }

        val body =
            backend
                .prepareResponse(
                    eventStreamResponse(
                        SequenceInputStream(
                            ByteArrayInputStream(encode(chunk(TEXT_DELTA))),
                            failingInput,
                        )
                    )
                )
                .body()

        assertThat(readEvent(body, TEXT_DELTA)).isEqualTo(sseEvent(TEXT_DELTA))
        assertThatThrownBy { body.readBytes() }
            .isInstanceOf(IOException::class.java)
            .hasRootCauseMessage("Connection reset")
        backend.close()
    }

    @Test
    fun closeWithoutUsingThreads() {
        initEnv()
        val backend = BedrockBackend.fromEnv()

        assertThatNoException().isThrownBy { backend.close() }
    }

    @Test
    fun prepareResponseCloseEndsPipelineBlockedOnNetwork() {
        withHangingEventStreamResponse { server, response ->
            assertThat(readEvent(response.body(), TEXT_DELTA)).isEqualTo(sseEvent(TEXT_DELTA))
            val pipelineThread = awaitPipelineBlockedInSocketRead()

            CompletableFuture.runAsync(response::close).get(10, TimeUnit.SECONDS)

            awaitPipelineEnded(pipelineThread)
            assertThat(server.awaitClientDisconnect()).isTrue()
        }
    }

    @Test
    fun prepareResponseCloseUnblocksReadWithoutDecodeError() {
        withHangingEventStreamResponse { _, response ->
            val body = response.body()
            assertThat(readEvent(body, TEXT_DELTA)).isEqualTo(sseEvent(TEXT_DELTA))
            val pipelineThread = awaitPipelineBlockedInSocketRead()
            val readResult = AtomicReference<Any?>()
            val reader =
                thread(isDaemon = true) {
                    readResult.set(
                        try {
                            body.read()
                        } catch (e: Throwable) {
                            e
                        }
                    )
                }
            awaitBlockedReadingThePipe(reader)

            CompletableFuture.runAsync(response::close).get(10, TimeUnit.SECONDS)

            reader.join(TimeUnit.SECONDS.toMillis(10))
            assertThat(reader.isAlive).isFalse()
            // The read fails like a read of a closed stream, not with the pipeline's failure to
            // read the canceled connection.
            assertThat(readResult.get()).isInstanceOfSatisfying(IOException::class.java) {
                assertThat(it).hasMessageMatching("Stream closed|Pipe closed")
            }
            awaitPipelineEnded(pipelineThread)
        }
    }

    @Test
    fun prepareResponseTranslatesChunksToSseEvents() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.EU_WEST_1).build()

        val sse =
            backend
                .prepareResponse(eventStreamResponse(chunk(TEXT_DELTA), chunk(MESSAGE_STOP)))
                .readSse()

        assertThat(sse)
            .isEqualTo(
                "event: content_block_delta\ndata: $TEXT_DELTA\n\n" +
                    "event: message_stop\ndata: $MESSAGE_STOP\n\n"
            )
    }

    @Test
    fun prepareResponseSkipsChunksWithoutTypeAndUnknownFrames() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.EU_WEST_1).build()
        val unknownFrame =
            Message(mapOf(":message-type" to HeaderValue.fromString("unknown")), ByteArray(0))

        val sse =
            backend
                .prepareResponse(
                    eventStreamResponse(
                        chunk(TEXT_DELTA),
                        chunk("""{"amazon-bedrock-invocationMetrics":{"inputTokenCount":10}}"""),
                        chunk("""{"type":1}"""),
                        unknownFrame,
                        chunk(MESSAGE_STOP),
                    )
                )
                .readSse()

        assertThat(sse)
            .isEqualTo(
                "event: content_block_delta\ndata: $TEXT_DELTA\n\n" +
                    "event: message_stop\ndata: $MESSAGE_STOP\n\n"
            )
    }

    @Test
    fun prepareResponseTranslatesExceptionFrameToErrorEvent() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.EU_WEST_1).build()
        val exception =
            Message(
                mapOf(
                    ":message-type" to HeaderValue.fromString("exception"),
                    ":exception-type" to HeaderValue.fromString("throttlingException"),
                    ":content-type" to HeaderValue.fromString("application/json"),
                ),
                """{"message":"Too many \"requests\""}""".toByteArray(),
            )

        val sse =
            backend.prepareResponse(eventStreamResponse(chunk(TEXT_DELTA), exception)).readSse()

        assertThat(sse)
            .isEqualTo(
                "event: content_block_delta\ndata: $TEXT_DELTA\n\n" +
                    "event: error\ndata: " +
                    """{"type":"error","error":{"type":"throttlingException","message":"Too many \"requests\""}}""" +
                    "\n\n"
            )
    }

    @Test
    fun prepareResponseTranslatesErrorFrameToErrorEvent() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.EU_WEST_1).build()
        val error =
            Message(
                mapOf(
                    ":message-type" to HeaderValue.fromString("error"),
                    ":error-code" to HeaderValue.fromString("InternalFailure"),
                    ":error-message" to HeaderValue.fromString("Something went wrong"),
                ),
                ByteArray(0),
            )

        val sse = backend.prepareResponse(eventStreamResponse(chunk(TEXT_DELTA), error)).readSse()

        assertThat(sse)
            .isEqualTo(
                "event: content_block_delta\ndata: $TEXT_DELTA\n\n" +
                    "event: error\ndata: " +
                    """{"type":"error","error":{"type":"InternalFailure","message":"Something went wrong"}}""" +
                    "\n\n"
            )
    }

    @Test
    fun errorOfFailedResponseShowsThePathThatWasSent() {
        withResponse(
            "/model/$MODEL_ID/invoke",
            429,
            mapOf("Content-Type" to "application/json"),
            THROTTLED.toByteArray(),
        ) { client ->
            assertThatThrownBy { client.messages().create(messageParams()) }
                .isInstanceOf(AnthropicServiceException::class.java)
                .hasMessageContaining("path: /model/$MODEL_ID/invoke")
        }
    }

    @Test
    fun errorOfStreamErrorEventShowsThePathThatWasSent() {
        val exception =
            Message(
                mapOf(
                    ":message-type" to HeaderValue.fromString("exception"),
                    ":exception-type" to HeaderValue.fromString("throttlingException"),
                    ":content-type" to HeaderValue.fromString("application/json"),
                ),
                THROTTLED.toByteArray(),
            )

        withResponse(
            "/model/$MODEL_ID/invoke-with-response-stream",
            200,
            mapOf(
                "Content-Type" to "application/vnd.amazon.eventstream",
                "X-Amzn-Bedrock-Content-Type" to "application/json",
            ),
            encode(exception),
        ) { client ->
            assertThatThrownBy {
                    client.messages().createStreaming(messageParams()).use {
                        it.stream().forEach {}
                    }
                }
                .isInstanceOf(AnthropicServiceException::class.java)
                .hasMessageContaining("path: /model/$MODEL_ID/invoke-with-response-stream")
        }
    }

    @Test
    fun prepareResponseCountTokensRenamesInputTokens() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val response = JsonResponse(200, """{"inputTokens":42,"other":"kept"}""")

        val preparedResponse = backend.prepareResponse(countTokensRequest(backend), response)

        assertThat(preparedResponse.statusCode()).isEqualTo(200)
        assertThat(preparedResponse.headers().values("content-type"))
            .containsExactly("application/json")
        assertThat(preparedResponse.headers().values("content-length")).isEmpty()
        assertThat(parseJson(String(preparedResponse.body().readBytes())))
            .isEqualTo(parseJson("""{"input_tokens":42,"other":"kept"}"""))
        preparedResponse.close()
        assertThat(response.isClosed).isTrue()
    }

    @ParameterizedTest
    @ValueSource(strings = ["""{"input_tokens":42}""", "[42]", "not JSON", ""])
    fun prepareResponseCountTokensLeavesOtherBodiesUnchanged(body: String) {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val response = JsonResponse(200, body)

        val preparedResponse = backend.prepareResponse(countTokensRequest(backend), response)

        assertThat(String(preparedResponse.body().readBytes())).isEqualTo(body)
    }

    @Test
    fun prepareResponseCountTokensReadFailureFailsTheReadOfTheBody() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val failure = IOException("Connection reset")
        val response =
            object : HttpResponse by JsonResponse(200, "") {
                override fun body(): InputStream =
                    object : InputStream() {
                        override fun read(): Int = throw failure
                    }
            }

        val preparedResponse = backend.prepareResponse(countTokensRequest(backend), response)

        assertThatThrownBy { preparedResponse.body() }.isSameAs(failure)
    }

    @Test
    fun prepareResponseCountTokensLeavesErrorsUnchanged() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val response = JsonResponse(400, """{"inputTokens":42}""")

        assertThat(backend.prepareResponse(countTokensRequest(backend), response))
            .isSameAs(response)
    }

    @Test
    fun prepareResponseLeavesResponsesToOtherRequestsUnchanged() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val request =
            backend.prepareRequest(
                createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages"),
                emptyMap(),
            )
        val response = JsonResponse(200, """{"inputTokens":42}""")

        assertThat(backend.prepareResponse(request, response)).isSameAs(response)
    }

    @Test
    fun requestWithTheBedrockQualifierIsNotACountTokensRequest() {
        val backend = BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build()
        val request = createRequest("""{"model":"$MODEL_ID"}""", "v1", "things", "count-tokens")
        val response = JsonResponse(200, """{"inputTokens":42}""")

        val preparedRequest = backend.prepareRequest(request, mapOf("bedrock" to "true"))

        assertThat(preparedRequest.pathSegments).isEqualTo(request.pathSegments)
        assertThat(preparedRequest.body()).isEqualTo(request.body())
        assertThat(backend.prepareResponse(preparedRequest, response)).isSameAs(response)
    }

    @ParameterizedTest
    @EnumSource
    fun countTokens(call: CountTokensCall) {
        withBedrockServer(200 to """{"inputTokens":42}""") { client, requests ->
            assertThat(call.count(client)).isEqualTo(42)

            val request = requests.single()
            assertThat(request.method).isEqualTo("POST")
            assertThat(request.url).isEqualTo("/model/$MODEL_ID/count-tokens")
            assertThat(request.headers.values("content-type")).containsExactly("application/json")
            assertThat(request.headers.values("authorization")).containsExactly("Bearer $API_KEY")
            assertThat(request.headers.names().map { it.lowercase() })
                .doesNotContain(
                    "anthropic-beta",
                    "anthropic-version",
                    "x-amz-date",
                    "x-amz-content-sha256",
                )
            assertThat(countedBody(request.body)).isEqualTo(parseJson(call.countedJson))
        }
    }

    @Test
    fun countTokensLeavesOutTheUserProfileId() {
        val params = COUNT_TOKENS_PARAMS.toBuilder().userProfileId("uprof_header").build()

        withBedrockServer(200 to """{"inputTokens":42}""") { client, requests ->
            assertThat(client.messages().countTokens(params).inputTokens()).isEqualTo(42)

            val request = requests.single()
            assertThat(request.headers.names().map { it.lowercase() })
                .doesNotContain("anthropic-user-profile-id")
            assertThat(countedBody(request.body))
                .isEqualTo(parseJson(CountTokensCall.SYNC.countedJson))
        }
    }

    @Test
    fun countTokensKeepsAUserProfileIdSetInTheBody() {
        val params =
            COUNT_TOKENS_PARAMS.toBuilder()
                .userProfileId("uprof_header")
                .putAdditionalBodyProperty("user_profile_id", JsonValue.from("uprof_body"))
                .build()

        withBedrockServer(200 to """{"inputTokens":42}""") { client, requests ->
            assertThat(client.messages().countTokens(params).inputTokens()).isEqualTo(42)

            val request = requests.single()
            assertThat(request.headers.names().map { it.lowercase() })
                .doesNotContain("anthropic-user-profile-id")
            assertThat(countedBody(request.body))
                .isEqualTo(
                    parseJson(CountTokensCall.SYNC.countedJson).put("user_profile_id", "uprof_body")
                )
        }
    }

    @Test
    fun countTokensSignsTheBodyThatItSends() {
        val backend =
            BedrockBackend.builder()
                .awsCredentials(
                    AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                )
                .region(Region.US_EAST_1)

        withBedrockServer(200 to """{"inputTokens":42}""", backend = backend) { client, requests ->
            assertThat(CountTokensCall.SYNC.count(client)).isEqualTo(42)

            val request = requests.single()
            val bodyHash =
                MessageDigest.getInstance("SHA-256").digest(request.body).joinToString("") {
                    "%02x".format(it)
                }
            assertThat(countedBody(request.body))
                .isEqualTo(parseJson(CountTokensCall.SYNC.countedJson))
            assertThat(request.headers.values("x-amz-content-sha256")).containsExactly(bodyHash)
            val authorization = request.headers.values("authorization").single()
            val signedHeaders =
                authorization.substringAfter("SignedHeaders=").substringBefore(",").split(";")
            assertThat(authorization)
                .startsWith("AWS4-HMAC-SHA256 Credential=$AWS_ACCESS_KEY_ID/")
                .contains("/$AWS_REGION/bedrock/aws4_request")
            assertThat(signedHeaders).contains("host", "content-type", "x-amz-content-sha256")
        }
    }

    @Test
    fun countTokensThrowsTheErrorOfBedrock() {
        val message = "The provided model doesn't support counting tokens."
        val body = """{"message":"$message"}"""

        withBedrockServer(400 to body) { client, _ ->
            assertThatThrownBy { CountTokensCall.SYNC.count(client) }
                .isInstanceOfSatisfying(AnthropicServiceException::class.java) {
                    assertThat(it.statusCode()).isEqualTo(400)
                    assertThat(it.body()).isEqualTo(JsonValue.from(mapOf("message" to message)))
                }
        }
    }

    @Test
    fun countTokensRetriesWithTheSameBody() {
        withBedrockServer(503 to "{}", 200 to """{"inputTokens":42}""") { client, requests ->
            assertThat(CountTokensCall.SYNC.count(client)).isEqualTo(42)

            val countedBody = parseJson(CountTokensCall.SYNC.countedJson)
            assertThat(requests.map { countedBody(it.body) })
                .containsExactly(countedBody, countedBody)
        }
    }

    /**
     * Initializes the environment to simulate the presence of AWS authentication and region values
     * that can be resolved into the credentials of the backend.
     *
     * For the simulation, system properties are set. This tests that the AWS credentials provider
     * is being used, as it will resolve credentials from system properties as part of its chain of
     * potential sources. System properties are the first source to be resolved by the default
     * provider chain. System properties are also easier to set and get when testing than
     * environment variables.
     *
     * This method sets all the properties to non-empty values. To set properties more selectively,
     * see the other [initEnv] method.
     */
    private fun initEnv() {
        initEnv(
            isSetAccessKeyID = true,
            isSetSecretAccessKey = true,
            isSetSessionToken = true,
            isSetRegion = true,
        )
    }

    /**
     * Initializes the environment selectively to simulate the presence of AWS authentication and
     * region values that can be resolved into the credentials of the backend. See [initEnv] for
     * more details, or to set all properties together.
     */
    private fun initEnv(
        isSetAccessKeyID: Boolean,
        isSetSecretAccessKey: Boolean,
        isSetSessionToken: Boolean,
        isSetRegion: Boolean,
    ) {
        if (isSetAccessKeyID) {
            setProperty(PROP_AWS_ACCESS_KEY_ID, AWS_ACCESS_KEY_ID)
        } else {
            clearProperty(PROP_AWS_ACCESS_KEY_ID)
        }

        if (isSetSecretAccessKey) {
            setProperty(PROP_AWS_SECRET_ACCESS_KEY, AWS_SECRET_ACCESS_KEY)
        } else {
            clearProperty(PROP_AWS_SECRET_ACCESS_KEY)
        }

        if (isSetSessionToken) {
            setProperty(PROP_AWS_SESSION_TOKEN, AWS_SESSION_TOKEN)
        } else {
            clearProperty(PROP_AWS_SESSION_TOKEN)
        }

        if (isSetRegion) {
            setProperty(PROP_AWS_REGION, AWS_REGION)
        } else {
            clearProperty(PROP_AWS_REGION)
        }
    }

    /** Clears all system properties set by [initEnv]. */
    private fun clearEnv() {
        initEnv(
            isSetAccessKeyID = false,
            isSetSecretAccessKey = false,
            isSetSessionToken = false,
            isSetRegion = false,
        )
    }

    /**
     * Creates a new backend builder wrapping this builder with a mock non-`null`value set for the
     * API key environment variable. This overrides any variable set in the actual system
     * environment.
     */
    private fun BedrockBackend.Builder.withApiKeyEnvVar(): BedrockBackend.Builder {
        val builder = Mockito.spy(this)

        Mockito.doReturn(API_KEY).`when`(builder).getEnv(ENV_API_KEY)

        return builder
    }

    /**
     * Creates a new backend builder wrapping this builder with a mock `null` value set for the API
     * key environment variable. This overrides any variable set in the actual system environment.
     */
    private fun BedrockBackend.Builder.withoutApiKeyEnvVar(): BedrockBackend.Builder {
        val builder = Mockito.spy(this)

        Mockito.doReturn(null).`when`(builder).getEnv(ENV_API_KEY)

        return builder
    }

    private fun sigV4Backend(): BedrockBackend =
        BedrockBackend.builder()
            .awsCredentials(AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY))
            .region(Region.US_EAST_1)
            .build()

    private class Captured : RuntimeException()

    /** Keeps the request that [backend] authorized, and fails the call before it is sent. */
    private class CapturingBackend(private val backend: Backend) : Backend by backend {
        var authorized: HttpRequest? = null

        override fun authorizeRequest(request: HttpRequest): HttpRequest {
            authorized = backend.authorizeRequest(request)
            throw Captured()
        }
    }

    /** The request that a client of [backend] authorizes for [call]. */
    private fun authorizedRequest(backend: Backend, call: (AnthropicClient) -> Unit): HttpRequest {
        val capturing = CapturingBackend(backend)
        val client = AnthropicOkHttpClient.builder().backend(capturing).maxRetries(0).build()

        try {
            call(client)
        } catch (_: Captured) {} finally {
            client.close()
        }

        return capturing.authorized!!
    }

    private fun messageParams(): MessageCreateParams =
        MessageCreateParams.builder().model(MODEL_ID).maxTokens(1).addUserMessage("hello").build()

    /** Runs [block] with a client whose backend sends to a local server that answers [path]. */
    private fun withResponse(
        path: String,
        status: Int,
        headers: Map<String, String>,
        body: ByteArray,
        block: (AnthropicClient) -> Unit,
    ) {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext(path) { exchange ->
            headers.forEach(exchange.responseHeaders::add)
            exchange.sendResponseHeaders(status, 0)
            exchange.responseBody.use { it.write(body) }
        }
        server.start()
        val client =
            AnthropicOkHttpClient.builder()
                .backend(
                    BedrockBackend.builder()
                        .awsCredentials(
                            AwsBasicCredentials.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY)
                        )
                        .region(Region.US_EAST_1)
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

    /** The `Authorization` header of bodyless [request] when signed for [url] at its own time. */
    private fun sigV4Authorization(request: HttpRequest, url: String): String {
        val signedAt =
            DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'")
                .withZone(ZoneOffset.UTC)
                .parse(request.headers.values("X-Amz-Date").single(), Instant::from)
        val headersAddedBySigning =
            setOf("authorization", "host", "x-amz-content-sha256", "x-amz-date")
        val unsignedRequest =
            SdkHttpRequest.builder()
                .uri(URI.create(url))
                .method(SdkHttpMethod.fromValue(request.method.toString()))
                .apply {
                    request.headers.names().forEach { name ->
                        if (name.lowercase() !in headersAddedBySigning) {
                            request.headers.values(name).forEach { appendHeader(name, it) }
                        }
                    }
                }
                .build()

        return AwsV4HttpSigner.create()
            .sign { r: SignRequest.Builder<AwsCredentialsIdentity?> ->
                r.identity(AwsCredentialsIdentity.create(AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY))
                    .request(unsignedRequest)
                    .payload(ContentStreamProvider.fromByteArray(ByteArray(0)))
                    .putProperty(AwsV4HttpSigner.SERVICE_SIGNING_NAME, "bedrock")
                    .putProperty(AwsV4HttpSigner.REGION_NAME, AWS_REGION)
                    .putProperty(HttpSigner.SIGNING_CLOCK, Clock.fixed(signedAt, ZoneOffset.UTC))
            }
            .request()
            .firstMatchingHeader("Authorization")
            .get()
    }

    @Suppress("unused") private fun hasRegionInEnvironment() = hasRegionInEnvironment

    @Suppress("unused") private fun hasCredentialsInEnvironment() = hasCredentialsInEnvironment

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
            .baseUrl("https://bedrock-runtime.$AWS_REGION.amazonaws.com")
            .putHeader("anthropic-version", ANTHROPIC_VERSION)
            .addPathSegments(*pathSegments)
            .apply { jsonData?.let { body(json(jsonMapper(), parseJson(it))) } }
            .build()

    private fun countTokensRequest(backend: BedrockBackend): HttpRequest =
        backend.prepareRequest(
            createRequest("""{"model":"$MODEL_ID"}""", "v1", "messages", "count_tokens"),
            emptyMap(),
        )

    private fun countedBody(countTokensRequest: HttpRequest): ObjectNode =
        countedBody(
            ByteArrayOutputStream()
                .also { countTokensRequest.body().get().writeTo(it) }
                .toByteArray()
        )

    /**
     * Returns the InvokeModel body that [countTokensBody], the body of a CountTokens request, asks
     * Bedrock to count, after checking that it holds nothing else.
     */
    private fun countedBody(countTokensBody: ByteArray): ObjectNode {
        val json = parseJson(String(countTokensBody))
        val base64 = json.path("input").path("invokeModel").path("body").textValue()
        val countedBody = Base64.getDecoder().decode(base64)

        assertThat(json).isEqualTo(parseJson("""{"input":{"invokeModel":{"body":"$base64"}}}"""))
        assertThat(base64).isEqualTo(Base64.getEncoder().encodeToString(countedBody))
        return parseJson(String(countedBody))
    }

    private class JsonResponse(private val statusCode: Int, private val json: String) :
        HttpResponse {
        var isClosed = false
            private set

        override fun statusCode(): Int = statusCode

        override fun headers(): Headers =
            Headers.builder()
                .put("content-type", "application/json")
                .put("content-length", json.toByteArray().size.toString())
                .build()

        override fun body(): InputStream = ByteArrayInputStream(json.toByteArray())

        override fun close() {
            isClosed = true
        }
    }

    private class ReceivedRequest(
        val method: String,
        val url: String,
        val headers: Headers,
        val body: ByteArray,
    )

    /**
     * Runs [block] with a client of [backend] that sends its requests to a local server, and with
     * the requests that the server has received. The server answers them with [responses], each a
     * status code and a JSON body, in turn.
     */
    private fun withBedrockServer(
        vararg responses: Pair<Int, String>,
        backend: BedrockBackend.Builder =
            BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1),
        block: (client: AnthropicClient, requests: List<ReceivedRequest>) -> Unit,
    ) {
        val remainingResponses = ConcurrentLinkedQueue(responses.asList())
        val requests = CopyOnWriteArrayList<ReceivedRequest>()
        val address = InetAddress.getLoopbackAddress()
        val server = HttpServer.create(InetSocketAddress(address, 0), 0)
        server.createContext("/") { exchange ->
            requests +=
                ReceivedRequest(
                    exchange.requestMethod,
                    exchange.requestURI.toString(),
                    Headers.builder().putAll(exchange.requestHeaders).build(),
                    exchange.requestBody.readBytes(),
                )
            val (statusCode, json) = remainingResponses.remove()
            val body = json.toByteArray()
            exchange.responseHeaders.add("Content-Type", "application/json")
            exchange.responseHeaders.add("Retry-After-Ms", "1")
            exchange.sendResponseHeaders(statusCode, body.size.toLong())
            exchange.responseBody.use { it.write(body) }
        }
        server.start()
        val baseUrl =
            URI("http", null, address.hostAddress, server.address.port, null, null, null).toString()
        val client =
            AnthropicOkHttpClient.builder().backend(backend.baseUrl(baseUrl).build()).build()
        try {
            block(client, requests)
        } finally {
            client.close()
            server.stop(0)
        }
    }

    private fun chunk(json: String): Message =
        Message(
            mapOf(
                ":message-type" to HeaderValue.fromString("event"),
                ":event-type" to HeaderValue.fromString("chunk"),
                ":content-type" to HeaderValue.fromString("application/json"),
            ),
            jsonMapper()
                .writeValueAsBytes(
                    mapOf("bytes" to Base64.getEncoder().encodeToString(json.toByteArray()))
                ),
        )

    private fun encode(vararg messages: Message): ByteArray {
        val output = ByteArrayOutputStream()
        messages.forEach { it.encode(output) }
        return output.toByteArray()
    }

    private fun eventStreamResponse(vararg messages: Message): HttpResponse =
        eventStreamResponse(ByteArrayInputStream(encode(*messages)))

    private fun eventStreamResponse(body: InputStream): HttpResponse =
        object : HttpResponse {
            override fun statusCode(): Int = 200

            override fun headers(): Headers =
                Headers.builder()
                    .put("content-type", "application/vnd.amazon.eventstream")
                    .put("x-amzn-bedrock-content-type", "application/json")
                    .build()

            override fun body(): InputStream = body

            override fun close() = body.close()
        }

    private fun HttpResponse.readSse(): String = body().use { String(it.readBytes()) }

    private class OneByteAtATimeInputStream(bytes: ByteArray) :
        FilterInputStream(ByteArrayInputStream(bytes)) {
        override fun read(b: ByteArray, off: Int, len: Int): Int = super.read(b, off, minOf(len, 1))
    }

    private fun sseEvent(eventJson: String): String =
        "event: ${parseJson(eventJson).get("type").asText()}\ndata: $eventJson\n\n"

    private fun readEvent(body: InputStream, eventJson: String): String =
        ByteArray(sseEvent(eventJson).toByteArray().size)
            .also { DataInputStream(body).readFully(it) }
            .let(::String)

    /**
     * Runs [block] with a streamed response of a fresh [HangingEventStreamServer]. It's received
     * over a real HTTP/1.1 connection, where the pipeline thread blocks on the network until the
     * connection is canceled, which a fake body can't reproduce.
     */
    private fun withHangingEventStreamResponse(
        block: (server: HangingEventStreamServer, response: HttpResponse) -> Unit
    ) {
        HangingEventStreamServer(encode(chunk(TEXT_DELTA))).use { server ->
            OkHttpClient.builder()
                .backend(BedrockBackend.builder().apiKey(API_KEY).region(Region.US_EAST_1).build())
                .build()
                .use { httpClient ->
                    val response =
                        httpClient.execute(
                            HttpRequest.builder()
                                .method(HttpMethod.POST)
                                .baseUrl(server.baseUrl)
                                .addPathSegments("v1", "messages")
                                .body(
                                    json(
                                        jsonMapper(),
                                        parseJson("""{"model":"model","stream":true}"""),
                                    )
                                )
                                .build()
                        )
                    block(server, response)
                }
        }
    }

    /**
     * Every backend names its pipeline threads the same way, so this relies on the class's
     * `@ResourceLock` running its tests one at a time.
     */
    private fun awaitPipelineBlockedInSocketRead(): Thread =
        awaitState("Pipeline never blocked in a socket read") {
            Thread.getAllStackTraces()
                .entries
                .firstOrNull { (thread, stackTrace) ->
                    thread.name.startsWith("bedrock-sse-pipeline-") &&
                        stackTrace.any { it.className == "okio.InputStreamSource" }
                }
                ?.key
        }

    /** The pipeline's pool keeps its thread, so an ended pipeline leaves it idle in the pool. */
    private fun awaitPipelineEnded(pipelineThread: Thread) {
        awaitState("Pipeline never ended") {
            pipelineThread.stackTrace
                .none { it.className.startsWith(BedrockBackend::class.java.name) }
                .takeIf { it }
        }
    }

    private fun awaitBlockedReadingThePipe(thread: Thread) {
        awaitState("Reader never blocked reading the pipe") {
            (thread.state == Thread.State.TIMED_WAITING &&
                    thread.stackTrace.any { it.className == "java.io.PipedInputStream" })
                .takeIf { it }
        }
    }

    private fun <T : Any> awaitState(failureMessage: String, poll: () -> T?): T {
        val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(10)
        while (true) {
            poll()?.let {
                return it
            }
            check(System.nanoTime() < deadline) { failureMessage }
            Thread.sleep(5)
        }
    }

    /** Serves [frame] over chunked HTTP/1.1 and then nothing, until the client disconnects. */
    private class HangingEventStreamServer(frame: ByteArray) : AutoCloseable {
        private val address = InetAddress.getLoopbackAddress()
        private val serverSocket = ServerSocket(0, 50, address)
        private val socket = AtomicReference<Socket>()
        private val clientDisconnected = CountDownLatch(1)

        val baseUrl: String =
            URI("http", null, address.hostAddress, serverSocket.localPort, null, null, null)
                .toString()

        init {
            thread(isDaemon = true) {
                try {
                    serverSocket.accept().use { socket ->
                        this.socket.set(socket)
                        val input = socket.getInputStream()
                        val reader = BufferedReader(InputStreamReader(input, Charsets.ISO_8859_1))
                        generateSequence(reader::readLine).takeWhile { it.isNotEmpty() }.count()
                        socket
                            .getOutputStream()
                            .apply {
                                write(
                                    ("HTTP/1.1 200 OK\r\n" +
                                            "Content-Type: application/vnd.amazon.eventstream\r\n" +
                                            "x-amzn-bedrock-content-type: application/json\r\n" +
                                            "Transfer-Encoding: chunked\r\n\r\n" +
                                            "${Integer.toHexString(frame.size)}\r\n")
                                        .toByteArray(Charsets.ISO_8859_1)
                                )
                                write(frame)
                                write("\r\n".toByteArray(Charsets.ISO_8859_1))
                            }
                            .flush()
                        // The client sends nothing more while it reads this response, so the read
                        // only ends once the client closes the connection.
                        input.readBytes()
                    }
                } catch (_: IOException) {} finally {
                    clientDisconnected.countDown()
                }
            }
        }

        fun awaitClientDisconnect(): Boolean = clientDisconnected.await(10, TimeUnit.SECONDS)

        override fun close() {
            serverSocket.close()
            socket.get()?.close()
        }
    }
}

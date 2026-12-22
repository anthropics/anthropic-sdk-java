package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaClaudeTagBundleCredentialAuthTest {

    @Test
    fun ofBearer() {
        val bearer =
            BetaClaudeTagBundleCredentialBearerAuth.builder()
                .addHeader(BetaClaudeTagBundleCredentialHeader.of("name"))
                .build()

        val betaClaudeTagBundleCredentialAuth = BetaClaudeTagBundleCredentialAuth.ofBearer(bearer)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("bearer" to Optional.of(bearer)))
    }

    @Test
    fun ofBearerRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofBearer(
                BetaClaudeTagBundleCredentialBearerAuth.builder()
                    .addHeader(BetaClaudeTagBundleCredentialHeader.of("name"))
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofBasic() {
        val basic = BetaClaudeTagBundleCredentialBasicAuth.builder().build()

        val betaClaudeTagBundleCredentialAuth = BetaClaudeTagBundleCredentialAuth.ofBasic(basic)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("basic" to Optional.of(basic)))
    }

    @Test
    fun ofBasicRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofBasic(
                BetaClaudeTagBundleCredentialBasicAuth.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofAnthropicOidc() {
        val anthropicOidc = BetaClaudeTagBundleCredentialAnthropicOidcAuth.builder().build()

        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofAnthropicOidc(anthropicOidc)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("anthropicOidc" to Optional.of(anthropicOidc)))
    }

    @Test
    fun ofAnthropicOidcRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofAnthropicOidc(
                BetaClaudeTagBundleCredentialAnthropicOidcAuth.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofAwsSigV4() {
        val awsSigV4 = BetaClaudeTagBundleCredentialAwsSigV4Auth.builder().build()

        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofAwsSigV4(awsSigV4)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("awsSigV4" to Optional.of(awsSigV4)))
    }

    @Test
    fun ofAwsSigV4Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofAwsSigV4(
                BetaClaudeTagBundleCredentialAwsSigV4Auth.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofBodyParam() {
        val bodyParam = BetaClaudeTagBundleCredentialBodyParamAuth.builder().build()

        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofBodyParam(bodyParam)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("bodyParam" to Optional.of(bodyParam)))
    }

    @Test
    fun ofBodyParamRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofBodyParam(
                BetaClaudeTagBundleCredentialBodyParamAuth.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofGcpServiceAccountKey() {
        val gcpServiceAccountKey =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth.builder()
                .scope("scope")
                .subject("subject")
                .build()

        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofGcpServiceAccountKey(gcpServiceAccountKey)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("gcpServiceAccountKey" to Optional.of(gcpServiceAccountKey)))
    }

    @Test
    fun ofGcpServiceAccountKeyRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofGcpServiceAccountKey(
                BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth.builder()
                    .scope("scope")
                    .subject("subject")
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofMcpOAuth() {
        val mcpOAuth = BetaClaudeTagBundleCredentialMcpOAuthAuth.builder().build()

        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofMcpOAuth(mcpOAuth)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("mcpOAuth" to Optional.of(mcpOAuth)))
    }

    @Test
    fun ofMcpOAuthRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofMcpOAuth(
                BetaClaudeTagBundleCredentialMcpOAuthAuth.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofOAuth2AuthorizationCode() {
        val oauth2AuthorizationCode =
            BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth.builder().build()

        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofOAuth2AuthorizationCode(oauth2AuthorizationCode)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("oauth2AuthorizationCode" to Optional.of(oauth2AuthorizationCode)))
    }

    @Test
    fun ofOAuth2AuthorizationCodeRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofOAuth2AuthorizationCode(
                BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofOAuth2ClientCredentials() {
        val oauth2ClientCredentials =
            BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth.builder().build()

        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofOAuth2ClientCredentials(oauth2ClientCredentials)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("oauth2ClientCredentials" to Optional.of(oauth2ClientCredentials)))
    }

    @Test
    fun ofOAuth2ClientCredentialsRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofOAuth2ClientCredentials(
                BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofOAuth2JwtBearer() {
        val oauth2JwtBearer =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth.builder()
                .audience("audience")
                .issuer("issuer")
                .jwtLifetimeSeconds(0)
                .scope("scope")
                .subject("subject")
                .tokenEndpoint("token_endpoint")
                .build()

        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofOAuth2JwtBearer(oauth2JwtBearer)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("oauth2JwtBearer" to Optional.of(oauth2JwtBearer)))
    }

    @Test
    fun ofOAuth2JwtBearerRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofOAuth2JwtBearer(
                BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth.builder()
                    .audience("audience")
                    .issuer("issuer")
                    .jwtLifetimeSeconds(0)
                    .scope("scope")
                    .subject("subject")
                    .tokenEndpoint("token_endpoint")
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun ofGcpIap() {
        val gcpIap = BetaClaudeTagBundleCredentialGcpIapAuth.builder().build()

        val betaClaudeTagBundleCredentialAuth = BetaClaudeTagBundleCredentialAuth.ofGcpIap(gcpIap)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuth))
            .isEqualTo(mapOf("gcpIap" to Optional.of(gcpIap)))
    }

    @Test
    fun ofGcpIapRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuth =
            BetaClaudeTagBundleCredentialAuth.ofGcpIap(
                BetaClaudeTagBundleCredentialGcpIapAuth.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAuth)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaClaudeTagBundleCredentialAuth =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "scope" to "scope",
                            "subject" to "subject",
                        )
                    ),
                    jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaClaudeTagBundleCredentialAuth.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaClaudeTagBundleCredentialAuth.scope()).contains("scope")
        assertThat(betaClaudeTagBundleCredentialAuth.subject()).contains("subject")

        val mismatchedBetaClaudeTagBundleCredentialAuth =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "scope" to listOf("invalid"),
                            "subject" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>(),
                )

        assertThat(mismatchedBetaClaudeTagBundleCredentialAuth.scope()).isEmpty
        assertThat(mismatchedBetaClaudeTagBundleCredentialAuth.subject()).isEmpty
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaClaudeTagBundleCredentialAuth =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaClaudeTagBundleCredentialAuth>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaClaudeTagBundleCredentialAuth.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaClaudeTagBundleCredentialAuth.scope()).isEmpty
        assertThat(betaClaudeTagBundleCredentialAuth.subject()).isEmpty
    }

    private fun presentVariants(
        betaClaudeTagBundleCredentialAuth: BetaClaudeTagBundleCredentialAuth
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "bearer" to betaClaudeTagBundleCredentialAuth.bearer(),
                "basic" to betaClaudeTagBundleCredentialAuth.basic(),
                "anthropicOidc" to betaClaudeTagBundleCredentialAuth.anthropicOidc(),
                "awsSigV4" to betaClaudeTagBundleCredentialAuth.awsSigV4(),
                "bodyParam" to betaClaudeTagBundleCredentialAuth.bodyParam(),
                "gcpServiceAccountKey" to betaClaudeTagBundleCredentialAuth.gcpServiceAccountKey(),
                "mcpOAuth" to betaClaudeTagBundleCredentialAuth.mcpOAuth(),
                "oauth2AuthorizationCode" to
                    betaClaudeTagBundleCredentialAuth.oauth2AuthorizationCode(),
                "oauth2ClientCredentials" to
                    betaClaudeTagBundleCredentialAuth.oauth2ClientCredentials(),
                "oauth2JwtBearer" to betaClaudeTagBundleCredentialAuth.oauth2JwtBearer(),
                "gcpIap" to betaClaudeTagBundleCredentialAuth.gcpIap(),
            )
            .filterValues { it.isPresent }
}

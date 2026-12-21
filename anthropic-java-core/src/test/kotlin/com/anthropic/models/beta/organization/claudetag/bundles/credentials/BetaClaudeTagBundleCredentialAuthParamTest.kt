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

internal class BetaClaudeTagBundleCredentialAuthParamTest {

    @Test
    fun ofBearer() {
        val bearer =
            BetaClaudeTagBundleCredentialBearerAuthParam.builder()
                .addHeader(
                    BetaClaudeTagBundleCredentialHeaderParam.builder()
                        .name("name")
                        .value("value")
                        .build()
                )
                .build()

        val betaClaudeTagBundleCredentialAuthParam =
            BetaClaudeTagBundleCredentialAuthParam.ofBearer(bearer)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuthParam))
            .isEqualTo(mapOf("bearer" to Optional.of(bearer)))
    }

    @Test
    fun ofBearerRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuthParam =
            BetaClaudeTagBundleCredentialAuthParam.ofBearer(
                BetaClaudeTagBundleCredentialBearerAuthParam.builder()
                    .addHeader(
                        BetaClaudeTagBundleCredentialHeaderParam.builder()
                            .name("name")
                            .value("value")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuthParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuthParam),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuthParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuthParam)
            .isEqualTo(betaClaudeTagBundleCredentialAuthParam)
    }

    @Test
    fun ofBasic() {
        val basic =
            BetaClaudeTagBundleCredentialBasicAuthParam.builder()
                .password("password")
                .username("username")
                .build()

        val betaClaudeTagBundleCredentialAuthParam =
            BetaClaudeTagBundleCredentialAuthParam.ofBasic(basic)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuthParam))
            .isEqualTo(mapOf("basic" to Optional.of(basic)))
    }

    @Test
    fun ofBasicRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuthParam =
            BetaClaudeTagBundleCredentialAuthParam.ofBasic(
                BetaClaudeTagBundleCredentialBasicAuthParam.builder()
                    .password("password")
                    .username("username")
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuthParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuthParam),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuthParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuthParam)
            .isEqualTo(betaClaudeTagBundleCredentialAuthParam)
    }

    @Test
    fun ofGcpServiceAccountKey() {
        val gcpServiceAccountKey =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam.builder()
                .key("key")
                .scope("scope")
                .subject("subject")
                .build()

        val betaClaudeTagBundleCredentialAuthParam =
            BetaClaudeTagBundleCredentialAuthParam.ofGcpServiceAccountKey(gcpServiceAccountKey)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuthParam))
            .isEqualTo(mapOf("gcpServiceAccountKey" to Optional.of(gcpServiceAccountKey)))
    }

    @Test
    fun ofGcpServiceAccountKeyRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuthParam =
            BetaClaudeTagBundleCredentialAuthParam.ofGcpServiceAccountKey(
                BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam.builder()
                    .key("key")
                    .scope("scope")
                    .subject("subject")
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuthParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuthParam),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuthParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuthParam)
            .isEqualTo(betaClaudeTagBundleCredentialAuthParam)
    }

    @Test
    fun ofOAuth2JwtBearer() {
        val oauth2JwtBearer =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.builder()
                .audience("audience")
                .issuer("issuer")
                .privateKey("private_key")
                .tokenEndpoint("token_endpoint")
                .jwtLifetimeSeconds(0)
                .scope("scope")
                .subject("subject")
                .build()

        val betaClaudeTagBundleCredentialAuthParam =
            BetaClaudeTagBundleCredentialAuthParam.ofOAuth2JwtBearer(oauth2JwtBearer)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuthParam))
            .isEqualTo(mapOf("oauth2JwtBearer" to Optional.of(oauth2JwtBearer)))
    }

    @Test
    fun ofOAuth2JwtBearerRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuthParam =
            BetaClaudeTagBundleCredentialAuthParam.ofOAuth2JwtBearer(
                BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.builder()
                    .audience("audience")
                    .issuer("issuer")
                    .privateKey("private_key")
                    .tokenEndpoint("token_endpoint")
                    .jwtLifetimeSeconds(0)
                    .scope("scope")
                    .subject("subject")
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuthParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuthParam),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuthParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuthParam)
            .isEqualTo(betaClaudeTagBundleCredentialAuthParam)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaClaudeTagBundleCredentialAuthParam =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "scope" to "scope",
                            "subject" to "subject",
                        )
                    ),
                    jacksonTypeRef<BetaClaudeTagBundleCredentialAuthParam>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaClaudeTagBundleCredentialAuthParam.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaClaudeTagBundleCredentialAuthParam.scope()).contains("scope")
        assertThat(betaClaudeTagBundleCredentialAuthParam.subject()).contains("subject")

        val mismatchedBetaClaudeTagBundleCredentialAuthParam =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "scope" to listOf("invalid"),
                            "subject" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaClaudeTagBundleCredentialAuthParam>(),
                )

        assertThat(mismatchedBetaClaudeTagBundleCredentialAuthParam.scope()).isEmpty
        assertThat(mismatchedBetaClaudeTagBundleCredentialAuthParam.subject()).isEmpty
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
        val betaClaudeTagBundleCredentialAuthParam =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaClaudeTagBundleCredentialAuthParam>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaClaudeTagBundleCredentialAuthParam.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaClaudeTagBundleCredentialAuthParam.scope()).isEmpty
        assertThat(betaClaudeTagBundleCredentialAuthParam.subject()).isEmpty
    }

    private fun presentVariants(
        betaClaudeTagBundleCredentialAuthParam: BetaClaudeTagBundleCredentialAuthParam
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "bearer" to betaClaudeTagBundleCredentialAuthParam.bearer(),
                "basic" to betaClaudeTagBundleCredentialAuthParam.basic(),
                "gcpServiceAccountKey" to
                    betaClaudeTagBundleCredentialAuthParam.gcpServiceAccountKey(),
                "oauth2JwtBearer" to betaClaudeTagBundleCredentialAuthParam.oauth2JwtBearer(),
            )
            .filterValues { it.isPresent }
}

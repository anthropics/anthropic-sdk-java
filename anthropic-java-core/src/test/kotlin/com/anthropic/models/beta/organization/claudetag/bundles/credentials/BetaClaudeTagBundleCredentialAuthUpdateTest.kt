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

internal class BetaClaudeTagBundleCredentialAuthUpdateTest {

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

        val betaClaudeTagBundleCredentialAuthUpdate =
            BetaClaudeTagBundleCredentialAuthUpdate.ofBearer(bearer)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuthUpdate))
            .isEqualTo(mapOf("bearer" to Optional.of(bearer)))
    }

    @Test
    fun ofBearerRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuthUpdate =
            BetaClaudeTagBundleCredentialAuthUpdate.ofBearer(
                BetaClaudeTagBundleCredentialBearerAuthParam.builder()
                    .addHeader(
                        BetaClaudeTagBundleCredentialHeaderParam.builder()
                            .name("name")
                            .value("value")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuthUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuthUpdate),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuthUpdate>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuthUpdate)
            .isEqualTo(betaClaudeTagBundleCredentialAuthUpdate)
    }

    @Test
    fun ofBasic() {
        val basic =
            BetaClaudeTagBundleCredentialBasicAuthParam.builder()
                .password("password")
                .username("username")
                .build()

        val betaClaudeTagBundleCredentialAuthUpdate =
            BetaClaudeTagBundleCredentialAuthUpdate.ofBasic(basic)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuthUpdate))
            .isEqualTo(mapOf("basic" to Optional.of(basic)))
    }

    @Test
    fun ofBasicRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuthUpdate =
            BetaClaudeTagBundleCredentialAuthUpdate.ofBasic(
                BetaClaudeTagBundleCredentialBasicAuthParam.builder()
                    .password("password")
                    .username("username")
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuthUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuthUpdate),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuthUpdate>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuthUpdate)
            .isEqualTo(betaClaudeTagBundleCredentialAuthUpdate)
    }

    @Test
    fun ofGcpServiceAccountKey() {
        val gcpServiceAccountKey =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate.builder()
                .key("key")
                .scope("scope")
                .subject("subject")
                .build()

        val betaClaudeTagBundleCredentialAuthUpdate =
            BetaClaudeTagBundleCredentialAuthUpdate.ofGcpServiceAccountKey(gcpServiceAccountKey)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuthUpdate))
            .isEqualTo(mapOf("gcpServiceAccountKey" to Optional.of(gcpServiceAccountKey)))
    }

    @Test
    fun ofGcpServiceAccountKeyRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuthUpdate =
            BetaClaudeTagBundleCredentialAuthUpdate.ofGcpServiceAccountKey(
                BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate.builder()
                    .key("key")
                    .scope("scope")
                    .subject("subject")
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuthUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuthUpdate),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuthUpdate>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuthUpdate)
            .isEqualTo(betaClaudeTagBundleCredentialAuthUpdate)
    }

    @Test
    fun ofOAuth2JwtBearer() {
        val oauth2JwtBearer =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.builder()
                .audience("audience")
                .issuer("issuer")
                .jwtLifetimeSeconds(0)
                .privateKey("private_key")
                .scope("scope")
                .subject("subject")
                .tokenEndpoint("token_endpoint")
                .build()

        val betaClaudeTagBundleCredentialAuthUpdate =
            BetaClaudeTagBundleCredentialAuthUpdate.ofOAuth2JwtBearer(oauth2JwtBearer)

        assertThat(presentVariants(betaClaudeTagBundleCredentialAuthUpdate))
            .isEqualTo(mapOf("oauth2JwtBearer" to Optional.of(oauth2JwtBearer)))
    }

    @Test
    fun ofOAuth2JwtBearerRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAuthUpdate =
            BetaClaudeTagBundleCredentialAuthUpdate.ofOAuth2JwtBearer(
                BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.builder()
                    .audience("audience")
                    .issuer("issuer")
                    .jwtLifetimeSeconds(0)
                    .privateKey("private_key")
                    .scope("scope")
                    .subject("subject")
                    .tokenEndpoint("token_endpoint")
                    .build()
            )

        val roundtrippedBetaClaudeTagBundleCredentialAuthUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAuthUpdate),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAuthUpdate>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAuthUpdate)
            .isEqualTo(betaClaudeTagBundleCredentialAuthUpdate)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaClaudeTagBundleCredentialAuthUpdate =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "scope" to "scope",
                            "subject" to "subject",
                        )
                    ),
                    jacksonTypeRef<BetaClaudeTagBundleCredentialAuthUpdate>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaClaudeTagBundleCredentialAuthUpdate.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaClaudeTagBundleCredentialAuthUpdate.scope()).contains("scope")
        assertThat(betaClaudeTagBundleCredentialAuthUpdate.subject()).contains("subject")

        val mismatchedBetaClaudeTagBundleCredentialAuthUpdate =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "scope" to listOf("invalid"),
                            "subject" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaClaudeTagBundleCredentialAuthUpdate>(),
                )

        assertThat(mismatchedBetaClaudeTagBundleCredentialAuthUpdate.scope()).isEmpty
        assertThat(mismatchedBetaClaudeTagBundleCredentialAuthUpdate.subject()).isEmpty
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
        val betaClaudeTagBundleCredentialAuthUpdate =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaClaudeTagBundleCredentialAuthUpdate>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaClaudeTagBundleCredentialAuthUpdate.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaClaudeTagBundleCredentialAuthUpdate.scope()).isEmpty
        assertThat(betaClaudeTagBundleCredentialAuthUpdate.subject()).isEmpty
    }

    private fun presentVariants(
        betaClaudeTagBundleCredentialAuthUpdate: BetaClaudeTagBundleCredentialAuthUpdate
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "bearer" to betaClaudeTagBundleCredentialAuthUpdate.bearer(),
                "basic" to betaClaudeTagBundleCredentialAuthUpdate.basic(),
                "gcpServiceAccountKey" to
                    betaClaudeTagBundleCredentialAuthUpdate.gcpServiceAccountKey(),
                "oauth2JwtBearer" to betaClaudeTagBundleCredentialAuthUpdate.oauth2JwtBearer(),
            )
            .filterValues { it.isPresent }
}

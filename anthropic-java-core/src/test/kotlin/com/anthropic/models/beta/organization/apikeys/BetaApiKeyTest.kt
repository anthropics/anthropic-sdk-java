package com.anthropic.models.beta.organization.apikeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaApiKeyTest {

    @Test
    fun create() {
        val betaApiKey =
            BetaApiKey.builder()
                .id("apikey_01BcDeFgHjKmNpQrStUvWxYz")
                .createdAt(OffsetDateTime.parse("2024-10-30T23:58:27.427722Z"))
                .createdBy(
                    BetaApiKeyCreatedBy.builder()
                        .id("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .type(BetaApiKeyCreatedBy.Type.USER)
                        .build()
                )
                .expiresAt(OffsetDateTime.parse("2024-10-30T23:58:27.427722Z"))
                .keyType(BetaApiKeyType.USER)
                .name("Developer Key")
                .partialKeyHint("sk-ant-api03-R2D...igAA")
                .userActorPrincipal("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .workspaceScope("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
                .status(BetaApiKey.Status.ACTIVE)
                .build()

        assertThat(betaApiKey.id()).isEqualTo("apikey_01BcDeFgHjKmNpQrStUvWxYz")
        assertThat(betaApiKey.createdAt())
            .isEqualTo(OffsetDateTime.parse("2024-10-30T23:58:27.427722Z"))
        assertThat(betaApiKey.createdBy())
            .contains(
                BetaApiKeyCreatedBy.builder()
                    .id("user_01WxYzAbCdEfGhJkMnPqRsTu")
                    .type(BetaApiKeyCreatedBy.Type.USER)
                    .build()
            )
        assertThat(betaApiKey.expiresAt())
            .contains(OffsetDateTime.parse("2024-10-30T23:58:27.427722Z"))
        assertThat(betaApiKey.keyType()).isEqualTo(BetaApiKeyType.USER)
        assertThat(betaApiKey.name()).isEqualTo("Developer Key")
        assertThat(betaApiKey.partialKeyHint()).contains("sk-ant-api03-R2D...igAA")
        assertThat(betaApiKey.principal())
            .contains(BetaApiKey.Principal.ofUserActor("user_01WxYzAbCdEfGhJkMnPqRsTu"))
        assertThat(betaApiKey.scope())
            .isEqualTo(BetaApiKey.Scope.ofWorkspace("wrkspc_01AbCdEfGhJkLmNpQrStUvWx"))
        assertThat(betaApiKey.status()).isEqualTo(BetaApiKey.Status.ACTIVE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaApiKey =
            BetaApiKey.builder()
                .id("apikey_01BcDeFgHjKmNpQrStUvWxYz")
                .createdAt(OffsetDateTime.parse("2024-10-30T23:58:27.427722Z"))
                .createdBy(
                    BetaApiKeyCreatedBy.builder()
                        .id("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .type(BetaApiKeyCreatedBy.Type.USER)
                        .build()
                )
                .expiresAt(OffsetDateTime.parse("2024-10-30T23:58:27.427722Z"))
                .keyType(BetaApiKeyType.USER)
                .name("Developer Key")
                .partialKeyHint("sk-ant-api03-R2D...igAA")
                .userActorPrincipal("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .workspaceScope("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
                .status(BetaApiKey.Status.ACTIVE)
                .build()

        val roundtrippedBetaApiKey =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaApiKey),
                jacksonTypeRef<BetaApiKey>(),
            )

        assertThat(roundtrippedBetaApiKey).isEqualTo(betaApiKey)
    }
}

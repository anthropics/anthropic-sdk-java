package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileEnforcementActionBanTest {

    @Test
    fun create() {
        val betaUserProfileEnforcementActionBan =
            BetaUserProfileEnforcementActionBan.builder()
                .id("enac_011CZkZCu8hGbp5mYRQgUmz9")
                .action(null)
                .expiresAt(null)
                .openedAt(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
                .reason(BetaUserProfileEnforcementActionReason.USAGE_POLICY_VIOLATION)
                .build()

        assertThat(betaUserProfileEnforcementActionBan.id())
            .isEqualTo("enac_011CZkZCu8hGbp5mYRQgUmz9")
        assertThat(betaUserProfileEnforcementActionBan.action()).isEmpty
        assertThat(betaUserProfileEnforcementActionBan.expiresAt()).isEmpty
        assertThat(betaUserProfileEnforcementActionBan.openedAt())
            .isEqualTo(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
        assertThat(betaUserProfileEnforcementActionBan.reason())
            .isEqualTo(BetaUserProfileEnforcementActionReason.USAGE_POLICY_VIOLATION)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileEnforcementActionBan =
            BetaUserProfileEnforcementActionBan.builder()
                .id("enac_011CZkZCu8hGbp5mYRQgUmz9")
                .action(null)
                .expiresAt(null)
                .openedAt(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
                .reason(BetaUserProfileEnforcementActionReason.USAGE_POLICY_VIOLATION)
                .build()

        val roundtrippedBetaUserProfileEnforcementActionBan =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileEnforcementActionBan),
                jacksonTypeRef<BetaUserProfileEnforcementActionBan>(),
            )

        assertThat(roundtrippedBetaUserProfileEnforcementActionBan)
            .isEqualTo(betaUserProfileEnforcementActionBan)
    }
}

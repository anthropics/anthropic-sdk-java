package com.anthropic.models.beta.userprofiles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUserProfileEnforcementActionRestrictionTest {

    @Test
    fun create() {
        val betaUserProfileEnforcementActionRestriction =
            BetaUserProfileEnforcementActionRestriction.builder()
                .id("enac_011CZkZCu8hGbp5mYRQgUmz9")
                .action(BetaUserProfileEnforcementActionNextStep.VERIFY)
                .expiresAt(null)
                .openedAt(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
                .reason(BetaUserProfileEnforcementActionReason.FRAUD_OR_ABUSE)
                .build()

        assertThat(betaUserProfileEnforcementActionRestriction.id())
            .isEqualTo("enac_011CZkZCu8hGbp5mYRQgUmz9")
        assertThat(betaUserProfileEnforcementActionRestriction.action())
            .contains(BetaUserProfileEnforcementActionNextStep.VERIFY)
        assertThat(betaUserProfileEnforcementActionRestriction.expiresAt()).isEmpty
        assertThat(betaUserProfileEnforcementActionRestriction.openedAt())
            .isEqualTo(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
        assertThat(betaUserProfileEnforcementActionRestriction.reason())
            .isEqualTo(BetaUserProfileEnforcementActionReason.FRAUD_OR_ABUSE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileEnforcementActionRestriction =
            BetaUserProfileEnforcementActionRestriction.builder()
                .id("enac_011CZkZCu8hGbp5mYRQgUmz9")
                .action(BetaUserProfileEnforcementActionNextStep.VERIFY)
                .expiresAt(null)
                .openedAt(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
                .reason(BetaUserProfileEnforcementActionReason.FRAUD_OR_ABUSE)
                .build()

        val roundtrippedBetaUserProfileEnforcementActionRestriction =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileEnforcementActionRestriction),
                jacksonTypeRef<BetaUserProfileEnforcementActionRestriction>(),
            )

        assertThat(roundtrippedBetaUserProfileEnforcementActionRestriction)
            .isEqualTo(betaUserProfileEnforcementActionRestriction)
    }
}

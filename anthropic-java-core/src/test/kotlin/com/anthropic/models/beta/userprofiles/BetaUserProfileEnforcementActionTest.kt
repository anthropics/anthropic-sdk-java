package com.anthropic.models.beta.userprofiles

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaUserProfileEnforcementActionTest {

    @Test
    fun ofRestriction() {
        val restriction =
            BetaUserProfileEnforcementActionRestriction.builder()
                .id("enac_011CZkZCu8hGbp5mYRQgUmz9")
                .action(BetaUserProfileEnforcementActionNextStep.VERIFY)
                .expiresAt(null)
                .openedAt(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
                .reason(BetaUserProfileEnforcementActionReason.FRAUD_OR_ABUSE)
                .build()

        val betaUserProfileEnforcementAction =
            BetaUserProfileEnforcementAction.ofRestriction(restriction)

        assertThat(presentVariants(betaUserProfileEnforcementAction))
            .isEqualTo(mapOf("restriction" to Optional.of(restriction)))
    }

    @Test
    fun ofRestrictionRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileEnforcementAction =
            BetaUserProfileEnforcementAction.ofRestriction(
                BetaUserProfileEnforcementActionRestriction.builder()
                    .id("enac_011CZkZCu8hGbp5mYRQgUmz9")
                    .action(BetaUserProfileEnforcementActionNextStep.VERIFY)
                    .expiresAt(null)
                    .openedAt(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
                    .reason(BetaUserProfileEnforcementActionReason.FRAUD_OR_ABUSE)
                    .build()
            )

        val roundtrippedBetaUserProfileEnforcementAction =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileEnforcementAction),
                jacksonTypeRef<BetaUserProfileEnforcementAction>(),
            )

        assertThat(roundtrippedBetaUserProfileEnforcementAction)
            .isEqualTo(betaUserProfileEnforcementAction)
    }

    @Test
    fun ofBan() {
        val ban =
            BetaUserProfileEnforcementActionBan.builder()
                .id("enac_011CZkZCu8hGbp5mYRQgUmz9")
                .action(null)
                .expiresAt(null)
                .openedAt(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
                .reason(BetaUserProfileEnforcementActionReason.USAGE_POLICY_VIOLATION)
                .build()

        val betaUserProfileEnforcementAction = BetaUserProfileEnforcementAction.ofBan(ban)

        assertThat(presentVariants(betaUserProfileEnforcementAction))
            .isEqualTo(mapOf("ban" to Optional.of(ban)))
    }

    @Test
    fun ofBanRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaUserProfileEnforcementAction =
            BetaUserProfileEnforcementAction.ofBan(
                BetaUserProfileEnforcementActionBan.builder()
                    .id("enac_011CZkZCu8hGbp5mYRQgUmz9")
                    .action(null)
                    .expiresAt(null)
                    .openedAt(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
                    .reason(BetaUserProfileEnforcementActionReason.USAGE_POLICY_VIOLATION)
                    .build()
            )

        val roundtrippedBetaUserProfileEnforcementAction =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUserProfileEnforcementAction),
                jacksonTypeRef<BetaUserProfileEnforcementAction>(),
            )

        assertThat(roundtrippedBetaUserProfileEnforcementAction)
            .isEqualTo(betaUserProfileEnforcementAction)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaUserProfileEnforcementAction =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to "enac_011CZkZCu8hGbp5mYRQgUmz9",
                            "action" to "verify",
                            "expires_at" to null,
                            "opened_at" to "2026-10-02T19:30:00Z",
                            "reason" to "fraud_or_abuse",
                        )
                    ),
                    jacksonTypeRef<BetaUserProfileEnforcementAction>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaUserProfileEnforcementAction.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaUserProfileEnforcementAction.id()).isEqualTo("enac_011CZkZCu8hGbp5mYRQgUmz9")
        assertThat(betaUserProfileEnforcementAction.action())
            .contains(BetaUserProfileEnforcementActionNextStep.VERIFY)
        assertThat(betaUserProfileEnforcementAction.expiresAt()).isEmpty
        assertThat(betaUserProfileEnforcementAction.openedAt())
            .isEqualTo(OffsetDateTime.parse("2026-10-02T19:30:00Z"))
        assertThat(betaUserProfileEnforcementAction.reason())
            .isEqualTo(BetaUserProfileEnforcementActionReason.FRAUD_OR_ABUSE)

        val mismatchedBetaUserProfileEnforcementAction =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to listOf("invalid"),
                            "expires_at" to listOf("invalid"),
                            "opened_at" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaUserProfileEnforcementAction>(),
                )

        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaUserProfileEnforcementAction.id()
        }
        assertThat(mismatchedBetaUserProfileEnforcementAction.expiresAt()).isEmpty
        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaUserProfileEnforcementAction.openedAt()
        }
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
        val betaUserProfileEnforcementAction =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaUserProfileEnforcementAction>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaUserProfileEnforcementAction.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThrows<AnthropicInvalidDataException> { betaUserProfileEnforcementAction.id() }
        assertThat(betaUserProfileEnforcementAction.action()).isEmpty
        assertThat(betaUserProfileEnforcementAction.expiresAt()).isEmpty
        assertThrows<AnthropicInvalidDataException> { betaUserProfileEnforcementAction.openedAt() }
        assertThrows<AnthropicInvalidDataException> { betaUserProfileEnforcementAction.reason() }
    }

    private fun presentVariants(
        betaUserProfileEnforcementAction: BetaUserProfileEnforcementAction
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "restriction" to betaUserProfileEnforcementAction.restriction(),
                "ban" to betaUserProfileEnforcementAction.ban(),
            )
            .filterValues { it.isPresent }
}

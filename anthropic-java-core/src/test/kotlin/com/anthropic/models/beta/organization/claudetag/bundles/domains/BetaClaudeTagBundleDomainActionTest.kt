package com.anthropic.models.beta.organization.claudetag.bundles.domains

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

internal class BetaClaudeTagBundleDomainActionTest {

    @Test
    fun ofAllow() {
        val allow = BetaClaudeTagBundleDomainAllow.builder().build()

        val betaClaudeTagBundleDomainAction = BetaClaudeTagBundleDomainAction.ofAllow(allow)

        assertThat(presentVariants(betaClaudeTagBundleDomainAction))
            .isEqualTo(mapOf("allow" to Optional.of(allow)))
    }

    @Test
    fun ofAllowRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleDomainAction =
            BetaClaudeTagBundleDomainAction.ofAllow(
                BetaClaudeTagBundleDomainAllow.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleDomainAction =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleDomainAction),
                jacksonTypeRef<BetaClaudeTagBundleDomainAction>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleDomainAction)
            .isEqualTo(betaClaudeTagBundleDomainAction)
    }

    @Test
    fun ofBlock() {
        val block = BetaClaudeTagBundleDomainBlock.builder().build()

        val betaClaudeTagBundleDomainAction = BetaClaudeTagBundleDomainAction.ofBlock(block)

        assertThat(presentVariants(betaClaudeTagBundleDomainAction))
            .isEqualTo(mapOf("block" to Optional.of(block)))
    }

    @Test
    fun ofBlockRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleDomainAction =
            BetaClaudeTagBundleDomainAction.ofBlock(
                BetaClaudeTagBundleDomainBlock.builder().build()
            )

        val roundtrippedBetaClaudeTagBundleDomainAction =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleDomainAction),
                jacksonTypeRef<BetaClaudeTagBundleDomainAction>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleDomainAction)
            .isEqualTo(betaClaudeTagBundleDomainAction)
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
        val betaClaudeTagBundleDomainAction =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaClaudeTagBundleDomainAction>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaClaudeTagBundleDomainAction.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaClaudeTagBundleDomainAction: BetaClaudeTagBundleDomainAction
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "allow" to betaClaudeTagBundleDomainAction.allow(),
                "block" to betaClaudeTagBundleDomainAction.block(),
            )
            .filterValues { it.isPresent }
}

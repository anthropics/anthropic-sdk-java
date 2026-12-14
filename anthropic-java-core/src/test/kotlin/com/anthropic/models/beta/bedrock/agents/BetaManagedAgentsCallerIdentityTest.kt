package com.anthropic.models.beta.bedrock.agents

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

internal class BetaManagedAgentsCallerIdentityTest {

    @Test
    fun ofPersonActor() {
        val personActor =
            BetaManagedAgentsPersonActor.builder().issuer("issuer").subject("subject").build()

        val betaManagedAgentsCallerIdentity =
            BetaManagedAgentsCallerIdentity.ofPersonActor(personActor)

        assertThat(presentVariants(betaManagedAgentsCallerIdentity))
            .isEqualTo(mapOf("personActor" to Optional.of(personActor)))
    }

    @Test
    fun ofPersonActorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsCallerIdentity =
            BetaManagedAgentsCallerIdentity.ofPersonActor(
                BetaManagedAgentsPersonActor.builder().issuer("issuer").subject("subject").build()
            )

        val roundtrippedBetaManagedAgentsCallerIdentity =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsCallerIdentity),
                jacksonTypeRef<BetaManagedAgentsCallerIdentity>(),
            )

        assertThat(roundtrippedBetaManagedAgentsCallerIdentity)
            .isEqualTo(betaManagedAgentsCallerIdentity)
    }

    @Test
    fun ofRoleActor() {
        val roleActor = BetaManagedAgentsRoleActor.builder().arn("arn").roleId("role_id").build()

        val betaManagedAgentsCallerIdentity = BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor)

        assertThat(presentVariants(betaManagedAgentsCallerIdentity))
            .isEqualTo(mapOf("roleActor" to Optional.of(roleActor)))
    }

    @Test
    fun ofRoleActorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsCallerIdentity =
            BetaManagedAgentsCallerIdentity.ofRoleActor(
                BetaManagedAgentsRoleActor.builder().arn("arn").roleId("role_id").build()
            )

        val roundtrippedBetaManagedAgentsCallerIdentity =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsCallerIdentity),
                jacksonTypeRef<BetaManagedAgentsCallerIdentity>(),
            )

        assertThat(roundtrippedBetaManagedAgentsCallerIdentity)
            .isEqualTo(betaManagedAgentsCallerIdentity)
    }

    @Test
    fun ofIamUserActor() {
        val iamUserActor =
            BetaManagedAgentsIamUserActor.builder().arn("arn").iamUserId("iam_user_id").build()

        val betaManagedAgentsCallerIdentity =
            BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor)

        assertThat(presentVariants(betaManagedAgentsCallerIdentity))
            .isEqualTo(mapOf("iamUserActor" to Optional.of(iamUserActor)))
    }

    @Test
    fun ofIamUserActorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsCallerIdentity =
            BetaManagedAgentsCallerIdentity.ofIamUserActor(
                BetaManagedAgentsIamUserActor.builder().arn("arn").iamUserId("iam_user_id").build()
            )

        val roundtrippedBetaManagedAgentsCallerIdentity =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsCallerIdentity),
                jacksonTypeRef<BetaManagedAgentsCallerIdentity>(),
            )

        assertThat(roundtrippedBetaManagedAgentsCallerIdentity)
            .isEqualTo(betaManagedAgentsCallerIdentity)
    }

    @Test
    fun ofRootUserActor() {
        val rootUserActor = BetaManagedAgentsRootUserActor.of("arn")

        val betaManagedAgentsCallerIdentity =
            BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor)

        assertThat(presentVariants(betaManagedAgentsCallerIdentity))
            .isEqualTo(mapOf("rootUserActor" to Optional.of(rootUserActor)))
    }

    @Test
    fun ofRootUserActorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsCallerIdentity =
            BetaManagedAgentsCallerIdentity.ofRootUserActor(
                BetaManagedAgentsRootUserActor.of("arn")
            )

        val roundtrippedBetaManagedAgentsCallerIdentity =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsCallerIdentity),
                jacksonTypeRef<BetaManagedAgentsCallerIdentity>(),
            )

        assertThat(roundtrippedBetaManagedAgentsCallerIdentity)
            .isEqualTo(betaManagedAgentsCallerIdentity)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaManagedAgentsCallerIdentity =
            jsonMapper()
                .convertValue(
                    JsonValue.from(mapOf("type" to "unknown_variant", "arn" to "arn")),
                    jacksonTypeRef<BetaManagedAgentsCallerIdentity>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsCallerIdentity.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsCallerIdentity.arn()).contains("arn")

        val mismatchedBetaManagedAgentsCallerIdentity =
            jsonMapper()
                .convertValue(
                    JsonValue.from(mapOf("type" to "unknown_variant", "arn" to listOf("invalid"))),
                    jacksonTypeRef<BetaManagedAgentsCallerIdentity>(),
                )

        assertThat(mismatchedBetaManagedAgentsCallerIdentity.arn()).isEmpty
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
        val betaManagedAgentsCallerIdentity =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsCallerIdentity>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsCallerIdentity.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsCallerIdentity.arn()).isEmpty
    }

    private fun presentVariants(
        betaManagedAgentsCallerIdentity: BetaManagedAgentsCallerIdentity
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "personActor" to betaManagedAgentsCallerIdentity.personActor(),
                "roleActor" to betaManagedAgentsCallerIdentity.roleActor(),
                "iamUserActor" to betaManagedAgentsCallerIdentity.iamUserActor(),
                "rootUserActor" to betaManagedAgentsCallerIdentity.rootUserActor(),
            )
            .filterValues { it.isPresent }
}

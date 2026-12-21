package com.anthropic.models.beta.organization.academy.enrollments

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

internal class BetaAcademyEnrollmentActorTest {

    @Test
    fun ofUser() {
        val user =
            BetaAcademyEnrollmentUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        val betaAcademyEnrollmentActor = BetaAcademyEnrollmentActor.ofUser(user)

        assertThat(presentVariants(betaAcademyEnrollmentActor))
            .isEqualTo(mapOf("user" to Optional.of(user)))
    }

    @Test
    fun ofUserRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaAcademyEnrollmentActor =
            BetaAcademyEnrollmentActor.ofUser(
                BetaAcademyEnrollmentUserActor.builder()
                    .emailAddress("user@example.com")
                    .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                    .build()
            )

        val roundtrippedBetaAcademyEnrollmentActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAcademyEnrollmentActor),
                jacksonTypeRef<BetaAcademyEnrollmentActor>(),
            )

        assertThat(roundtrippedBetaAcademyEnrollmentActor).isEqualTo(betaAcademyEnrollmentActor)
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
        val betaAcademyEnrollmentActor =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaAcademyEnrollmentActor>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaAcademyEnrollmentActor.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaAcademyEnrollmentActor: BetaAcademyEnrollmentActor
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("user" to betaAcademyEnrollmentActor.user()).filterValues {
            it.isPresent
        }
}

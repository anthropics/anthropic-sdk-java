package com.anthropic.models.organization.academy.enrollments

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

internal class AcademyEnrollmentActorTest {

    @Test
    fun ofUser() {
        val user =
            AcademyEnrollmentUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        val academyEnrollmentActor = AcademyEnrollmentActor.ofUser(user)

        assertThat(presentVariants(academyEnrollmentActor))
            .isEqualTo(mapOf("user" to Optional.of(user)))
    }

    @Test
    fun ofUserRoundtrip() {
        val jsonMapper = jsonMapper()
        val academyEnrollmentActor =
            AcademyEnrollmentActor.ofUser(
                AcademyEnrollmentUserActor.builder()
                    .emailAddress("user@example.com")
                    .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                    .build()
            )

        val roundtrippedAcademyEnrollmentActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(academyEnrollmentActor),
                jacksonTypeRef<AcademyEnrollmentActor>(),
            )

        assertThat(roundtrippedAcademyEnrollmentActor).isEqualTo(academyEnrollmentActor)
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
        val academyEnrollmentActor =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<AcademyEnrollmentActor>())

        val e = assertThrows<AnthropicInvalidDataException> { academyEnrollmentActor.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        academyEnrollmentActor: AcademyEnrollmentActor
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("user" to academyEnrollmentActor.user()).filterValues {
            it.isPresent
        }
}

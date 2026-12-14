package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SkillNameTakenErrorDetailsTest {

    @Test
    fun create() {
        val skillNameTakenErrorDetails = SkillNameTakenErrorDetails.of("skill_name")

        assertThat(skillNameTakenErrorDetails.skillName()).isEqualTo("skill_name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val skillNameTakenErrorDetails = SkillNameTakenErrorDetails.of("skill_name")

        val roundtrippedSkillNameTakenErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(skillNameTakenErrorDetails),
                jacksonTypeRef<SkillNameTakenErrorDetails>(),
            )

        assertThat(roundtrippedSkillNameTakenErrorDetails).isEqualTo(skillNameTakenErrorDetails)
    }
}

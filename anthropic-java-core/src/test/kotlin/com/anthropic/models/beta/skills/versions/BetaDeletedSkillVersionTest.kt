package com.anthropic.models.beta.skills.versions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDeletedSkillVersionTest {

    @Test
    fun create() {
        val betaDeletedSkillVersion =
            BetaDeletedSkillVersion.builder().id("id").skillVersionId("skill_version_id").build()

        assertThat(betaDeletedSkillVersion.id()).isEqualTo("id")
        assertThat(betaDeletedSkillVersion.skillVersionId()).isEqualTo("skill_version_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDeletedSkillVersion =
            BetaDeletedSkillVersion.builder().id("id").skillVersionId("skill_version_id").build()

        val roundtrippedBetaDeletedSkillVersion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDeletedSkillVersion),
                jacksonTypeRef<BetaDeletedSkillVersion>(),
            )

        assertThat(roundtrippedBetaDeletedSkillVersion).isEqualTo(betaDeletedSkillVersion)
    }
}

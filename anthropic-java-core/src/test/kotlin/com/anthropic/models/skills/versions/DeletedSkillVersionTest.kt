package com.anthropic.models.skills.versions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeletedSkillVersionTest {

    @Test
    fun create() {
        val deletedSkillVersion =
            DeletedSkillVersion.builder().id("id").skillVersionId("skill_version_id").build()

        assertThat(deletedSkillVersion.id()).isEqualTo("id")
        assertThat(deletedSkillVersion.skillVersionId()).isEqualTo("skill_version_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deletedSkillVersion =
            DeletedSkillVersion.builder().id("id").skillVersionId("skill_version_id").build()

        val roundtrippedDeletedSkillVersion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deletedSkillVersion),
                jacksonTypeRef<DeletedSkillVersion>(),
            )

        assertThat(roundtrippedDeletedSkillVersion).isEqualTo(deletedSkillVersion)
    }
}

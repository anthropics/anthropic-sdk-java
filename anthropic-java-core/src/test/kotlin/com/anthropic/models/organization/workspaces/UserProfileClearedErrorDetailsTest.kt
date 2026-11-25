package com.anthropic.models.organization.workspaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserProfileClearedErrorDetailsTest {

    @Test
    fun create() {
        val userProfileClearedErrorDetails = UserProfileClearedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userProfileClearedErrorDetails = UserProfileClearedErrorDetails.builder().build()

        val roundtrippedUserProfileClearedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userProfileClearedErrorDetails),
                jacksonTypeRef<UserProfileClearedErrorDetails>(),
            )

        assertThat(roundtrippedUserProfileClearedErrorDetails)
            .isEqualTo(userProfileClearedErrorDetails)
    }
}

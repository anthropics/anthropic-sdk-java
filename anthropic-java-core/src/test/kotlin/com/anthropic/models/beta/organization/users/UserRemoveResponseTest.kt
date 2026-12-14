package com.anthropic.models.beta.organization.users

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserRemoveResponseTest {

    @Test
    fun create() {
        val userRemoveResponse =
            UserRemoveResponse.builder()
                .id("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        assertThat(userRemoveResponse.id()).isEqualTo("user_01WxYzAbCdEfGhJkMnPqRsTu")
        assertThat(userRemoveResponse.userId()).isEqualTo("user_01WxYzAbCdEfGhJkMnPqRsTu")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userRemoveResponse =
            UserRemoveResponse.builder()
                .id("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        val roundtrippedUserRemoveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userRemoveResponse),
                jacksonTypeRef<UserRemoveResponse>(),
            )

        assertThat(roundtrippedUserRemoveResponse).isEqualTo(userRemoveResponse)
    }
}

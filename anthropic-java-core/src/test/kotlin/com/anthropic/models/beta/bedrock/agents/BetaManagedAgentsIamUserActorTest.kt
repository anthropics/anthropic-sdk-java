package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsIamUserActorTest {

    @Test
    fun create() {
        val betaManagedAgentsIamUserActor =
            BetaManagedAgentsIamUserActor.builder().arn("arn").iamUserId("iam_user_id").build()

        assertThat(betaManagedAgentsIamUserActor.arn()).isEqualTo("arn")
        assertThat(betaManagedAgentsIamUserActor.iamUserId()).isEqualTo("iam_user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsIamUserActor =
            BetaManagedAgentsIamUserActor.builder().arn("arn").iamUserId("iam_user_id").build()

        val roundtrippedBetaManagedAgentsIamUserActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsIamUserActor),
                jacksonTypeRef<BetaManagedAgentsIamUserActor>(),
            )

        assertThat(roundtrippedBetaManagedAgentsIamUserActor)
            .isEqualTo(betaManagedAgentsIamUserActor)
    }
}

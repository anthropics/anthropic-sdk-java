package com.anthropic.models.beta.organization.analytics

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAnalyticsProjectCreatorActorTest {

    @Test
    fun create() {
        val betaAnalyticsProjectCreatorActor =
            BetaAnalyticsProjectCreatorActor.builder()
                .emailAddress("email_address")
                .userId("user_id")
                .build()

        assertThat(betaAnalyticsProjectCreatorActor.emailAddress()).isEqualTo("email_address")
        assertThat(betaAnalyticsProjectCreatorActor.userId()).isEqualTo("user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAnalyticsProjectCreatorActor =
            BetaAnalyticsProjectCreatorActor.builder()
                .emailAddress("email_address")
                .userId("user_id")
                .build()

        val roundtrippedBetaAnalyticsProjectCreatorActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAnalyticsProjectCreatorActor),
                jacksonTypeRef<BetaAnalyticsProjectCreatorActor>(),
            )

        assertThat(roundtrippedBetaAnalyticsProjectCreatorActor)
            .isEqualTo(betaAnalyticsProjectCreatorActor)
    }
}

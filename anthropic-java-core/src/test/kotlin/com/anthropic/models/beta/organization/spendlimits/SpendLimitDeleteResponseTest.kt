package com.anthropic.models.beta.organization.spendlimits

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendLimitDeleteResponseTest {

    @Test
    fun create() {
        val spendLimitDeleteResponse =
            SpendLimitDeleteResponse.builder().id("id").spendLimitId("spend_limit_id").build()

        assertThat(spendLimitDeleteResponse.id()).isEqualTo("id")
        assertThat(spendLimitDeleteResponse.spendLimitId()).isEqualTo("spend_limit_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitDeleteResponse =
            SpendLimitDeleteResponse.builder().id("id").spendLimitId("spend_limit_id").build()

        val roundtrippedSpendLimitDeleteResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitDeleteResponse),
                jacksonTypeRef<SpendLimitDeleteResponse>(),
            )

        assertThat(roundtrippedSpendLimitDeleteResponse).isEqualTo(spendLimitDeleteResponse)
    }
}

package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationUrlFetchDisabledErrorDetailsTest {

    @Test
    fun create() {
        val organizationUrlFetchDisabledErrorDetails =
            OrganizationUrlFetchDisabledErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val organizationUrlFetchDisabledErrorDetails =
            OrganizationUrlFetchDisabledErrorDetails.builder().build()

        val roundtrippedOrganizationUrlFetchDisabledErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationUrlFetchDisabledErrorDetails),
                jacksonTypeRef<OrganizationUrlFetchDisabledErrorDetails>(),
            )

        assertThat(roundtrippedOrganizationUrlFetchDisabledErrorDetails)
            .isEqualTo(organizationUrlFetchDisabledErrorDetails)
    }
}

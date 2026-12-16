package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrganizationMediaUrlsDisabledErrorDetailsTest {

    @Test
    fun create() {
        val organizationMediaUrlsDisabledErrorDetails =
            OrganizationMediaUrlsDisabledErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val organizationMediaUrlsDisabledErrorDetails =
            OrganizationMediaUrlsDisabledErrorDetails.builder().build()

        val roundtrippedOrganizationMediaUrlsDisabledErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(organizationMediaUrlsDisabledErrorDetails),
                jacksonTypeRef<OrganizationMediaUrlsDisabledErrorDetails>(),
            )

        assertThat(roundtrippedOrganizationMediaUrlsDisabledErrorDetails)
            .isEqualTo(organizationMediaUrlsDisabledErrorDetails)
    }
}

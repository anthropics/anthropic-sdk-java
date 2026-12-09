package com.anthropic.models.organization.compliancesettings

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ComplianceApiInUseErrorDetailsTest {

    @Test
    fun create() {
        val complianceApiInUseErrorDetails = ComplianceApiInUseErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val complianceApiInUseErrorDetails = ComplianceApiInUseErrorDetails.builder().build()

        val roundtrippedComplianceApiInUseErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(complianceApiInUseErrorDetails),
                jacksonTypeRef<ComplianceApiInUseErrorDetails>(),
            )

        assertThat(roundtrippedComplianceApiInUseErrorDetails)
            .isEqualTo(complianceApiInUseErrorDetails)
    }
}

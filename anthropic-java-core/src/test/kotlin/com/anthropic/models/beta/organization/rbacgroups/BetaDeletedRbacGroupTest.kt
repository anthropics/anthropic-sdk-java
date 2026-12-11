package com.anthropic.models.beta.organization.rbacgroups

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDeletedRbacGroupTest {

    @Test
    fun create() {
        val betaDeletedRbacGroup =
            BetaDeletedRbacGroup.builder()
                .id("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                .rbacGroupId("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                .build()

        assertThat(betaDeletedRbacGroup.id()).isEqualTo("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
        assertThat(betaDeletedRbacGroup.rbacGroupId())
            .isEqualTo("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDeletedRbacGroup =
            BetaDeletedRbacGroup.builder()
                .id("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                .rbacGroupId("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                .build()

        val roundtrippedBetaDeletedRbacGroup =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDeletedRbacGroup),
                jacksonTypeRef<BetaDeletedRbacGroup>(),
            )

        assertThat(roundtrippedBetaDeletedRbacGroup).isEqualTo(betaDeletedRbacGroup)
    }
}

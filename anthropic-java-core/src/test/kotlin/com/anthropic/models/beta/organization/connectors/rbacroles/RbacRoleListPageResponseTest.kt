package com.anthropic.models.beta.organization.connectors.rbacroles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RbacRoleListPageResponseTest {

    @Test
    fun create() {
        val rbacRoleListPageResponse =
            RbacRoleListPageResponse.builder()
                .addData(
                    BetaConnectorRbacRole.builder()
                        .connectorId("connector_id")
                        .grantedVia(BetaConnectorRbacRole.GrantedVia.ALL_CONNECTORS)
                        .permission(BetaConnectorRbacRole.Permission.ALLOW)
                        .rbacRoleId("rbac_role_id")
                        .build()
                )
                .nextPage("next_page")
                .build()

        assertThat(rbacRoleListPageResponse.data())
            .containsExactly(
                BetaConnectorRbacRole.builder()
                    .connectorId("connector_id")
                    .grantedVia(BetaConnectorRbacRole.GrantedVia.ALL_CONNECTORS)
                    .permission(BetaConnectorRbacRole.Permission.ALLOW)
                    .rbacRoleId("rbac_role_id")
                    .build()
            )
        assertThat(rbacRoleListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val rbacRoleListPageResponse =
            RbacRoleListPageResponse.builder()
                .addData(
                    BetaConnectorRbacRole.builder()
                        .connectorId("connector_id")
                        .grantedVia(BetaConnectorRbacRole.GrantedVia.ALL_CONNECTORS)
                        .permission(BetaConnectorRbacRole.Permission.ALLOW)
                        .rbacRoleId("rbac_role_id")
                        .build()
                )
                .nextPage("next_page")
                .build()

        val roundtrippedRbacRoleListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(rbacRoleListPageResponse),
                jacksonTypeRef<RbacRoleListPageResponse>(),
            )

        assertThat(roundtrippedRbacRoleListPageResponse).isEqualTo(rbacRoleListPageResponse)
    }
}

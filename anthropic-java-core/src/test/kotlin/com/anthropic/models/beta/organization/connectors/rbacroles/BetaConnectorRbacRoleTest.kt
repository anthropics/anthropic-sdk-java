package com.anthropic.models.beta.organization.connectors.rbacroles

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorRbacRoleTest {

    @Test
    fun create() {
        val betaConnectorRbacRole =
            BetaConnectorRbacRole.builder()
                .connectorId("connector_id")
                .grantedVia(BetaConnectorRbacRole.GrantedVia.ALL_CONNECTORS)
                .permission(BetaConnectorRbacRole.Permission.ALLOW)
                .rbacRoleId("rbac_role_id")
                .build()

        assertThat(betaConnectorRbacRole.connectorId()).isEqualTo("connector_id")
        assertThat(betaConnectorRbacRole.grantedVia())
            .contains(BetaConnectorRbacRole.GrantedVia.ALL_CONNECTORS)
        assertThat(betaConnectorRbacRole.permission())
            .isEqualTo(BetaConnectorRbacRole.Permission.ALLOW)
        assertThat(betaConnectorRbacRole.rbacRoleId()).isEqualTo("rbac_role_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRbacRole =
            BetaConnectorRbacRole.builder()
                .connectorId("connector_id")
                .grantedVia(BetaConnectorRbacRole.GrantedVia.ALL_CONNECTORS)
                .permission(BetaConnectorRbacRole.Permission.ALLOW)
                .rbacRoleId("rbac_role_id")
                .build()

        val roundtrippedBetaConnectorRbacRole =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRbacRole),
                jacksonTypeRef<BetaConnectorRbacRole>(),
            )

        assertThat(roundtrippedBetaConnectorRbacRole).isEqualTo(betaConnectorRbacRole)
    }
}

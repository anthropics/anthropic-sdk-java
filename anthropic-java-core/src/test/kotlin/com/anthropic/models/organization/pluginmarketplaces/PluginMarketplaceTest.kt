package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.jsonMapper
import com.anthropic.models.organization.plugins.PluginInstallationPreference
import com.anthropic.models.organization.plugins.PluginOwner
import com.anthropic.models.organization.plugins.PluginOwnerOrganization
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceTest {

    @Test
    fun create() {
        val pluginMarketplace =
            PluginMarketplace.builder()
                .id("marketplace_01HxQ3v9KpZ2mTn8RwLc4Ys7")
                .createdAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .defaultInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .lastSyncEndedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .lastSyncReadSha("9fceb02d0ae598e95dc970b74767f19372d61af8")
                .name("engineering-tools")
                .owner(PluginOwnerOrganization.builder().build())
                .source(PluginMarketplaceSource.DIRECTORY)
                .syncStatus(PluginMarketplace.SyncStatus.SUCCESS)
                .build()

        assertThat(pluginMarketplace.id()).isEqualTo("marketplace_01HxQ3v9KpZ2mTn8RwLc4Ys7")
        assertThat(pluginMarketplace.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
        assertThat(pluginMarketplace.defaultInstallationPreference())
            .contains(PluginInstallationPreference.AUTO_INSTALL)
        assertThat(pluginMarketplace.lastSyncEndedAt())
            .contains(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
        assertThat(pluginMarketplace.lastSyncReadSha())
            .contains("9fceb02d0ae598e95dc970b74767f19372d61af8")
        assertThat(pluginMarketplace.name()).isEqualTo("engineering-tools")
        assertThat(pluginMarketplace.owner())
            .isEqualTo(PluginOwner.ofOrganization(PluginOwnerOrganization.builder().build()))
        assertThat(pluginMarketplace.source()).isEqualTo(PluginMarketplaceSource.DIRECTORY)
        assertThat(pluginMarketplace.syncStatus()).contains(PluginMarketplace.SyncStatus.SUCCESS)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginMarketplace =
            PluginMarketplace.builder()
                .id("marketplace_01HxQ3v9KpZ2mTn8RwLc4Ys7")
                .createdAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .defaultInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .lastSyncEndedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .lastSyncReadSha("9fceb02d0ae598e95dc970b74767f19372d61af8")
                .name("engineering-tools")
                .owner(PluginOwnerOrganization.builder().build())
                .source(PluginMarketplaceSource.DIRECTORY)
                .syncStatus(PluginMarketplace.SyncStatus.SUCCESS)
                .build()

        val roundtrippedPluginMarketplace =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginMarketplace),
                jacksonTypeRef<PluginMarketplace>(),
            )

        assertThat(roundtrippedPluginMarketplace).isEqualTo(pluginMarketplace)
    }
}

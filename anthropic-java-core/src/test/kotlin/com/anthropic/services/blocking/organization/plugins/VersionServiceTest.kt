package com.anthropic.services.blocking.organization.plugins

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.MultipartField
import com.anthropic.models.organization.plugins.versions.VersionCreateParams
import com.anthropic.models.organization.plugins.versions.VersionDownloadParams
import com.anthropic.models.organization.plugins.versions.VersionRetrieveParams
import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.api.parallel.ResourceLock

@ExtendWith(TestServerExtension::class)
@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class VersionServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val versionService = client.organization().plugins().versions()

        val pluginVersion =
            versionService.create(
                VersionCreateParams.builder()
                    .pluginId("plugin_id")
                    .addFile(MultipartField.of("Example data".byteInputStream()))
                    .releaseNotes("release_notes")
                    .build()
            )

        pluginVersion.validate()
    }

    @Test
    fun retrieve() {
        val versionService = client.organization().plugins().versions()

        val pluginVersion =
            versionService.retrieve(
                VersionRetrieveParams.builder()
                    .pluginId("plugin_id")
                    .version("version")
                    .organizationId("organization_id")
                    .build()
            )

        pluginVersion.validate()
    }

    @Test
    fun list() {
        val versionService = client.organization().plugins().versions()

        val page = versionService.list("plugin_id")

        page.response().validate()
    }

    @Test
    fun download(wmRuntimeInfo: WireMockRuntimeInfo) {
        val versionService =
            client.organization().plugins().versions().withOptions {
                it.baseUrl(wmRuntimeInfo.httpBaseUrl)
            }
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val response =
            versionService.download(
                VersionDownloadParams.builder()
                    .pluginId("plugin_id")
                    .version("version")
                    .organizationId("organization_id")
                    .build()
            )

        assertThat(response.body()).hasContent("abc")
    }
}

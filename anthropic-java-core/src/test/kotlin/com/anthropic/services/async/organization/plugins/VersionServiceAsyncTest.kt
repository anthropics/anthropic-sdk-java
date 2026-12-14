package com.anthropic.services.async.organization.plugins

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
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
internal class VersionServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val versionServiceAsync = client.organization().plugins().versions()

        val pluginVersionFuture =
            versionServiceAsync.create(
                VersionCreateParams.builder()
                    .pluginId("plugin_id")
                    .addFile(MultipartField.of("Example data".byteInputStream()))
                    .releaseNotes("release_notes")
                    .build()
            )

        val pluginVersion = pluginVersionFuture.get()
        pluginVersion.validate()
    }

    @Test
    fun retrieve() {
        val versionServiceAsync = client.organization().plugins().versions()

        val pluginVersionFuture =
            versionServiceAsync.retrieve(
                VersionRetrieveParams.builder()
                    .pluginId("plugin_id")
                    .version("version")
                    .organizationId("organization_id")
                    .build()
            )

        val pluginVersion = pluginVersionFuture.get()
        pluginVersion.validate()
    }

    @Test
    fun list() {
        val versionServiceAsync = client.organization().plugins().versions()

        val pageFuture = versionServiceAsync.list("plugin_id")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun download(wmRuntimeInfo: WireMockRuntimeInfo) {
        val versionServiceAsync =
            client.organization().plugins().versions().withOptions {
                it.baseUrl(wmRuntimeInfo.httpBaseUrl)
            }
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val responseFuture =
            versionServiceAsync.download(
                VersionDownloadParams.builder()
                    .pluginId("plugin_id")
                    .version("version")
                    .organizationId("organization_id")
                    .build()
            )

        val response = responseFuture.get()
        assertThat(response.body()).hasContent("abc")
    }
}

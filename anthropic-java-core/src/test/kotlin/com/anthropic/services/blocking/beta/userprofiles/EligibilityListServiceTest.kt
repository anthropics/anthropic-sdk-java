package com.anthropic.services.blocking.beta.userprofiles

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListDownloadParams
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListParams
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListRetrieveParams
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
internal class EligibilityListServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val eligibilityListService =
            client.beta().userProfiles().eligibilityLists().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaEligibilityList =
            eligibilityListService.retrieve(
                EligibilityListRetrieveParams.builder()
                    .eligibilityListId("elst_011CZkZEw1jJdr7oATSiWoB2")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        betaEligibilityList.validate()
    }

    @Test
    fun list() {
        val eligibilityListService =
            client.beta().userProfiles().eligibilityLists().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page =
            eligibilityListService.list(
                EligibilityListListParams.builder().policy("policy").build()
            )

        page.response().validate()
    }

    @Test
    fun download(wmRuntimeInfo: WireMockRuntimeInfo) {
        val eligibilityListService =
            client
                .beta()
                .userProfiles()
                .eligibilityLists()
                .withOptions { it.baseUrl(wmRuntimeInfo.httpBaseUrl) }
                .withOptions { it.putQueryParam("beta", "true") }
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val response =
            eligibilityListService.download(
                EligibilityListDownloadParams.builder()
                    .eligibilityListId("elst_011CZkZEw1jJdr7oATSiWoB2")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        assertThat(response.body()).hasContent("abc")
    }
}

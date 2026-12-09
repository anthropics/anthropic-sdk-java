package com.anthropic.core.http

import java.net.Proxy
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock

internal class ProxyAuthenticatorTest {

    @Test
    fun basic_whenTheProxyRefusesTheCredentials_doesNotSendThemAgain() {
        val authenticator = ProxyAuthenticator.basic("user", "pass")
        val request =
            HttpRequest.builder().method(HttpMethod.GET).baseUrl("https://api.example.com").build()

        val withCredentials = authenticator.authenticate(Proxy.NO_PROXY, request, mock()).get()
        val afterRefusal = authenticator.authenticate(Proxy.NO_PROXY, withCredentials, mock())

        assertThat(withCredentials.headers.values("Proxy-Authorization"))
            .containsExactly("Basic dXNlcjpwYXNz")
        assertThat(afterRefusal).isEmpty()
    }
}

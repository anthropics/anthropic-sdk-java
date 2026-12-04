package com.anthropic.credentials

import com.anthropic.errors.AnthropicIoException
import com.anthropic.internal.credentials.fetchCredentials
import java.io.FileNotFoundException
import java.io.IOException
import java.net.ConnectException
import java.net.SocketException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLHandshakeException
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource

internal class FetchCredentialsTest {

    companion object {
        @JvmStatic
        fun connectionFailures() =
            listOf(
                SocketException("Connection reset"),
                ConnectException("Connection refused"),
                SocketTimeoutException("Read timed out"),
                UnknownHostException("example.invalid"),
                SSLHandshakeException("Remote host terminated the handshake"),
            )
    }

    @ParameterizedTest
    @MethodSource("connectionFailures")
    fun throwsIoExceptionWhenConnectionFails(failure: IOException) {
        assertThatThrownBy { fetchCredentials { throw failure } }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(failure)
    }

    @ParameterizedTest
    @MethodSource("connectionFailures")
    fun throwsIoExceptionWhenCauseIsConnectionFailure(failure: IOException) {
        val error = IllegalStateException("Failed to load credentials", failure)

        assertThatThrownBy { fetchCredentials { throw error } }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(error)
    }

    @Test
    fun rethrowsOtherFailures() {
        for (error in
            listOf(
                IOException("403 Forbidden"),
                IllegalStateException("No profile", FileNotFoundException("credentials")),
            )) {
            assertThatThrownBy { fetchCredentials { throw error } }.isSameAs(error)
        }
    }
}

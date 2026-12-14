package com.anthropic.core.handlers

import com.anthropic.core.JsonMissing
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.jsonMapper
import com.anthropic.errors.InternalServerException
import java.io.InputStream
import java.util.concurrent.atomic.AtomicLong
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test

internal class ErrorHandlerTest {

    @Test
    fun errorBodyHandler_parsesJsonWithinLimit() {
        val json = """{"error":{"type":"api_error","message":"Upstream failure"}}"""
        val response = httpResponse(500, json.byteInputStream())

        assertThatThrownBy {
                errorHandler(errorBodyHandler(jsonMapper(), maxBodyBytes = 1024)).handle(response)
            }
            .isInstanceOf(InternalServerException::class.java)
            .hasMessageContaining("500 Upstream failure")
    }

    @Test
    fun errorBodyHandler_capsReadOnOversizedResponseWithoutDrainingStream() {
        val bytesRead = AtomicLong()
        val endlessBody =
            object : InputStream() {
                override fun read(): Int {
                    bytesRead.incrementAndGet()
                    return 'x'.code
                }

                override fun read(b: ByteArray, off: Int, len: Int): Int {
                    for (i in off until off + len) {
                        b[i] = 'x'.code.toByte()
                    }
                    bytesRead.addAndGet(len.toLong())
                    return len
                }
            }
        val response = httpResponse(502, endlessBody)

        assertThatThrownBy {
                errorHandler(errorBodyHandler(jsonMapper(), maxBodyBytes = 256)).handle(response)
            }
            .isInstanceOf(InternalServerException::class.java)
            .hasMessageContaining("502 ${"x".repeat(256)}... (truncated)")

        assertThat(bytesRead.get()).isEqualTo(257L)
    }

    @Test
    fun errorBodyHandler_returnsJsonMissingOnEmptyBody() {
        val response = httpResponse(500, ByteArray(0).inputStream())

        val body = errorBodyHandler(jsonMapper(), maxBodyBytes = 256).handle(response)

        assertThat(body).isEqualTo(JsonMissing.of())
    }

    private fun httpResponse(statusCode: Int, body: InputStream): HttpResponse =
        object : HttpResponse {
            override fun statusCode(): Int = statusCode

            override fun headers(): Headers = Headers.builder().build()

            override fun body(): InputStream = body

            override fun close() {}
        }
}

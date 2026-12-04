package com.anthropic.core.http

import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.AnthropicIoException
import com.fasterxml.jackson.databind.JsonNode
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import java.io.SequenceInputStream
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

internal class HttpResponseTest {

    @Test
    fun json_parsesBody() {
        val response = FakeHttpResponse("""{"hello":"world"}""")

        val json = response.json(JsonNode::class.java)

        assertThat(json.path("hello").asText()).isEqualTo("world")
    }

    @Test
    fun json_whenBodyIsNotJson_throws() {
        val response = FakeHttpResponse("not json")

        assertThatThrownBy { response.json(JsonNode::class.java) }
            .isInstanceOf(AnthropicInvalidDataException::class.java)
    }

    @ParameterizedTest
    // Jackson rethrows the stream's exception while it reads a tree, and wraps it in an array.
    @ValueSource(classes = [JsonNode::class, Array<String>::class])
    fun json_whenConnectionDrops_throwsIoException(clazz: Class<*>) {
        val response = DroppedHttpResponse()

        assertThatThrownBy { response.json(clazz) }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(response.error)
    }

    @Test
    fun buffered_whenConnectionDrops_throwsIoException() {
        val response = DroppedHttpResponse()
        val buffered = response.buffered()

        assertThatThrownBy { buffered.body() }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(response.error)
        assertThatThrownBy { buffered.json(JsonNode::class.java) }
            .isInstanceOf(AnthropicIoException::class.java)
            .cause()
            .isSameAs(response.error)
    }

    @Test
    fun buffered_bodyIsReadRepeatedly() {
        val response = FakeHttpResponse("hello")

        val buffered = response.buffered()

        assertThat(buffered.statusCode()).isEqualTo(200)
        assertThat(buffered.body().readBytes().decodeToString()).isEqualTo("hello")
        assertThat(buffered.body().readBytes().decodeToString()).isEqualTo("hello")
    }

    @Test
    fun buffered_readsBodyLazilyAndOnce() {
        val response = FakeHttpResponse("hello")

        val buffered = response.buffered()

        assertThat(response.bodyCalls).isEqualTo(0)
        buffered.body()
        buffered.body()
        assertThat(response.bodyCalls).isEqualTo(1)
    }

    @Test
    fun buffered_ofBufferedResponse_returnsSameResponse() {
        val buffered = FakeHttpResponse("hello").buffered()

        assertThat(buffered.buffered()).isSameAs(buffered)
    }

    @Test
    fun buffered_closeClosesOriginalResponse() {
        val response = FakeHttpResponse("hello")

        response.buffered().close()

        assertThat(response.closed).isTrue()
    }

    private class DroppedHttpResponse : HttpResponse {
        val error = IOException("Connection reset")

        override fun statusCode(): Int = 200

        override fun headers(): Headers = Headers.builder().build()

        override fun body(): InputStream =
            SequenceInputStream(
                ByteArrayInputStream("""["hello","wor""".toByteArray()),
                object : InputStream() {
                    override fun read(): Int = throw error
                },
            )

        override fun close() {}
    }

    private class FakeHttpResponse(private val bodyText: String) : HttpResponse {
        var bodyCalls = 0
        var closed = false

        override fun statusCode(): Int = 200

        override fun headers(): Headers = Headers.builder().build()

        override fun body(): InputStream {
            bodyCalls++
            return ByteArrayInputStream(bodyText.toByteArray())
        }

        override fun close() {
            closed = true
        }
    }
}

package com.anthropic.core.http

import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.AnthropicIoException
import com.fasterxml.jackson.core.JsonProcessingException
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import java.util.Optional

interface HttpResponse : AutoCloseable {

    fun statusCode(): Int

    fun headers(): Headers

    /**
     * Returns the value of the `request-id` header, or an empty [Optional] if there's no such
     * header in the response.
     */
    fun requestId(): Optional<String> =
        Optional.ofNullable(headers().values("request-id").firstOrNull())

    /**
     * Returns the value of the `anthropic-workspace-id` header, or an empty [Optional] if there's
     * no such header in the response.
     */
    fun workspaceId(): Optional<String> =
        Optional.ofNullable(headers().values("anthropic-workspace-id").firstOrNull())

    fun body(): InputStream

    /**
     * Returns the response [body] parsed as JSON into an instance of the given class.
     *
     * This method consumes the [body] stream. To also read the body in other ways, call [buffered]
     * first and call this method on the returned response.
     *
     * @throws AnthropicInvalidDataException if the body cannot be parsed into the given class.
     * @throws AnthropicIoException if the connection drops while the body is read.
     */
    fun <T> json(clazz: Class<T>): T =
        try {
            jsonMapper().readValue(body(), clazz)
        } catch (e: Exception) {
            // Jackson reports malformed JSON as an `IOException` of its own, and can wrap any
            // other.
            val readError =
                generateSequence<Throwable>(e) { it.cause }
                    .firstOrNull { it is IOException && it !is JsonProcessingException }
            throw if (readError == null) AnthropicInvalidDataException("Error reading response", e)
            else AnthropicIoException("Error reading response", readError)
        }

    /**
     * Returns a response equivalent to this response, but whose [body] returns a new [InputStream]
     * on each call, so it can be read repeatedly.
     *
     * The first call to the returned response's [body] fully reads this response's [body] into
     * memory, so this response should no longer be used directly. Closing the returned response
     * closes this response. Calling [buffered] on the returned response returns it unchanged.
     *
     * If the connection drops during that first call, it throws an [AnthropicIoException].
     */
    fun buffered(): HttpResponse =
        object : HttpResponse {
            private val bufferedBody: ByteArray by lazy {
                try {
                    this@HttpResponse.body().use { it.readBytes() }
                } catch (e: IOException) {
                    throw AnthropicIoException("Error reading response", e)
                }
            }

            override fun statusCode(): Int = this@HttpResponse.statusCode()

            override fun headers(): Headers = this@HttpResponse.headers()

            override fun body(): InputStream = ByteArrayInputStream(bufferedBody)

            override fun buffered(): HttpResponse = this

            override fun close() = this@HttpResponse.close()
        }

    /** Overridden from [AutoCloseable] to not have a checked exception in its signature. */
    override fun close()

    interface Handler<T> {

        fun handle(response: HttpResponse): T
    }
}

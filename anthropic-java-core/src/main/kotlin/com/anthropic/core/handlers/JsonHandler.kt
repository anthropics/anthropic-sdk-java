@file:JvmName("JsonHandler")

package com.anthropic.core.handlers

import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.AnthropicIoException
import com.fasterxml.jackson.core.JsonProcessingException
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.io.IOException

@JvmSynthetic
internal inline fun <reified T> jsonHandler(jsonMapper: JsonMapper): Handler<T> =
    object : Handler<T> {
        override fun handle(response: HttpResponse): T =
            try {
                jsonMapper.readValue(response.body(), jacksonTypeRef())
            } catch (e: Exception) {
                throw readFailure(e)
            }
    }

@JvmSynthetic
internal fun readFailure(e: Exception): AnthropicException {
    // Jackson reports malformed JSON as an `IOException` of its own, and can wrap any other.
    val readError =
        generateSequence<Throwable>(e) { it.cause }
            .firstOrNull { it is IOException && it !is JsonProcessingException }
    return if (readError == null) AnthropicInvalidDataException("Error reading response", e)
    else AnthropicIoException("Error reading response", readError)
}

@file:JvmName("FetchCredentials")

package com.anthropic.internal.credentials

import com.anthropic.errors.AnthropicIoException
import java.io.InterruptedIOException
import java.net.SocketException
import java.net.UnknownHostException
import java.util.concurrent.Callable
import javax.net.ssl.SSLException

/**
 * Returns the result of [fetch], which gets credentials through another vendor's library, and
 * throws an [AnthropicIoException] if the connection fails meanwhile.
 *
 * **This is an internal function.** It is public only because the SDK's other modules call it; its
 * API is not stable and may change without notice.
 */
fun <T> fetchCredentials(fetch: Callable<T>): T =
    try {
        fetch.call()
    } catch (e: Exception) {
        // Not every `IOException`: the libraries also throw it for refusals and missing files.
        // A timeout is an `InterruptedIOException`.
        val connectionFailed =
            generateSequence<Throwable>(e) { it.cause }
                .any {
                    it is SocketException ||
                        it is InterruptedIOException ||
                        it is UnknownHostException ||
                        it is SSLException
                }
        throw if (connectionFailed)
            AnthropicIoException("Connection failed while fetching credentials", e)
        else e
    }

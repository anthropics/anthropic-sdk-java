package com.anthropic.core.auth

import com.anthropic.errors.AnthropicIoException
import com.anthropic.internal.securefs.SecureFsException
import com.anthropic.internal.securefs.TrustedPath
import com.anthropic.internal.securefs.readUncheckedFile
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor

internal class FileIdentityTokenProvider(private val path: String) : IdentityTokenProvider {
    override fun get(): String {
        val token =
            try {
                readUncheckedFile(TrustedPath.trust(path))
            } catch (e: SecureFsException) {
                throw AnthropicIoException(
                    "Failed to read identity token file: ${e.message.orEmpty()}",
                    e,
                )
            } ?: throw AnthropicIoException("Identity token file not found at $path")
        return String(token).trim()
    }

    override fun getAsync(executor: Executor): CompletableFuture<String> =
        CompletableFuture.supplyAsync({ get() }, executor)
}

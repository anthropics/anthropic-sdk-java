package com.anthropic.core.auth

import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor

internal interface AccessTokenProvider {
    /**
     * @param rejected the token that got a 401, which is returned again only if there's no other.
     */
    fun get(baseUrl: String, rejected: AccessToken? = null): AccessToken

    fun getAsync(
        baseUrl: String,
        rejected: AccessToken? = null,
        executor: Executor,
    ): CompletableFuture<AccessToken>
}

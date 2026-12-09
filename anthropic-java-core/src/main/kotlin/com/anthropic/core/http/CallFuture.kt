package com.anthropic.core.http

import java.util.concurrent.CompletableFuture

/**
 * A future of an API call. Canceling it, or a future derived from it, completes [cancellation],
 * which aborts the HTTP request.
 */
internal class CallFuture<T>(val cancellation: CompletableFuture<Void?>) : CompletableFuture<T>() {

    override fun cancel(mayInterruptIfRunning: Boolean): Boolean =
        super.cancel(mayInterruptIfRunning).also { if (it) cancellation.complete(null) }

    /** Overrides the Java 9+ method that creates every derived future. Java 8 never calls it. */
    fun <U> newIncompleteFuture(): CompletableFuture<U> = CallFuture(cancellation)
}

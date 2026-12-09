fix(client): abort a refusal fallback request when its async stream is closed

Closing an `AsyncStreamResponse` while `BetaRefusalFallbackInterceptor` waits for a fallback model's response now aborts that request. Before, the request stayed open, and `close()` blocked until its response arrived.

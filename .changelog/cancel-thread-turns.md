feat(client): end a message thread's turn when its future is canceled

Canceling the future that `send` returns on a `BetaMessageThreadAsync` or `StructuredBetaMessageThreadAsync` now ends the turn. So does closing the stream of `sendStreaming` before its response arrives. The messages that the turn added are dropped from the thread's `messages()`, and the next turn can be sent right away, unless the reply arrives at the same moment. Before, the turn stayed in progress until the response arrived, and the thread recorded the reply. This needs Java 9 or later.

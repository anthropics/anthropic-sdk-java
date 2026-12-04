fix(client): throw AnthropicIoException when the connection drops while fetching AWS or Google credentials

A connection that failed while the AWS or Google library fetched credentials threw that library's exception, or an `IllegalStateException` from `fromEnv()`. It now throws `AnthropicIoException` with the original exception as its cause, and the request is retried like after any other connection failure.

A refusal, such as bad credentials or a missing profile, throws what it did before.

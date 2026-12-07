fix(client): throw AnthropicIoException when the connection drops while reading a token response

Token requests for Workload Identity Federation and OAuth profiles threw an `IOException`. They now throw `AnthropicIoException` with the original exception as its cause.

A token response that is cut off after an error status now throws the exception for that status and isn't retried.

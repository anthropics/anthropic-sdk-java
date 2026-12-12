package com.anthropic.example;

import com.anthropic.client.AnthropicClientAsync;
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync;
import com.anthropic.core.http.AsyncStreamResponse;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Model;
import com.anthropic.models.messages.RawMessageStreamEvent;
import com.anthropic.models.messages.TextDelta;

public final class MessagesStreamingCancellationAsyncExample {
    private MessagesStreamingCancellationAsyncExample() {}

    public static void main(String[] args) {
        // Configures using the `ANTHROPIC_API_KEY` environment variable
        AnthropicClientAsync client = AnthropicOkHttpClientAsync.fromEnv();

        MessageCreateParams createParams = MessageCreateParams.builder()
                .model(Model.CLAUDE_SONNET_5_5)
                .maxTokens(2048)
                .addUserMessage("Tell me a story about building the best SDK!")
                .build();

        // A match can start in one text delta and finish in another.
        String stopText = "API";
        StringBuilder tail = new StringBuilder();

        AsyncStreamResponse<RawMessageStreamEvent> streamResponse =
                client.messages().createStreaming(createParams);
        streamResponse
                .subscribe(event -> event.contentBlockDelta().stream()
                        .flatMap(deltaEvent -> deltaEvent.delta().text().stream())
                        .map(TextDelta::text)
                        .forEach(text -> {
                            System.out.print(text);
                            tail.append(text);
                            if (tail.indexOf(stopText) >= 0) {
                                streamResponse.close();
                            } else {
                                tail.delete(0, Math.max(0, tail.length() - (stopText.length() - 1)));
                            }
                        }))
                .onCompleteFuture()
                .join();
    }
}

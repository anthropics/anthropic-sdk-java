package com.anthropic.example;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.core.http.StreamResponse;
import com.anthropic.helpers.BetaAutoResumeInterceptor;
import com.anthropic.models.beta.messages.BetaRawMessageStreamEvent;
import com.anthropic.models.beta.messages.MessageCreateParams;
import com.anthropic.models.messages.Model;
import java.time.Duration;

public final class BetaAutoResumeExample {
    private BetaAutoResumeExample() {}

    public static void main(String[] args) {
        // Configures using the `ANTHROPIC_API_KEY` environment variable
        AnthropicClient client = AnthropicOkHttpClient.builder()
                .fromEnv()
                .timeout(Duration.ofMinutes(60))
                .addInterceptor(BetaAutoResumeInterceptor.builder()
                        .maxResumes(5)
                        .shouldResume(context -> context.message().usage().outputTokens() < 200_000)
                        .build())
                .build();

        MessageCreateParams createParams = MessageCreateParams.builder()
                .model(Model.CLAUDE_SONNET_5_5)
                .maxTokens(64_000)
                .addUserMessage("Write a long story about building the best SDK!")
                .build();

        try (StreamResponse<BetaRawMessageStreamEvent> streamResponse =
                client.beta().messages().createStreaming(createParams)) {
            streamResponse.stream()
                    .flatMap(event -> event.contentBlockDelta().stream())
                    .flatMap(deltaEvent -> deltaEvent.delta().text().stream())
                    .forEach(textDelta -> System.out.print(textDelta.text()));
        }
    }
}

package com.anthropic.example;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Model;

/**
 * Simple example demonstrating zero-config credential resolution via fromEnv().
 *
 * <p>The SDK will resolve credentials in this order:
 * <ol>
 *   <li>ANTHROPIC_API_KEY env var
 *   <li>ANTHROPIC_AUTH_TOKEN env var
 *   <li>ANTHROPIC_PROFILE env var (loads from ~/.config/anthropic/configs/{profile}.json)
 *   <li>ANTHROPIC_FEDERATION_RULE_ID + ANTHROPIC_ORGANIZATION_ID + identity token (WIF)
 *   <li>Default profile from ~/.config/anthropic/active_config or "default"
 * </ol>
 *
 * <p>Run with: ./gradlew :anthropic-java-example:run -Pexample=FromEnv
 */
public class FromEnvExample {

    public static void main(String[] args) {
        System.out.println("Creating Anthropic client with fromEnv()...");

        AnthropicClient client = AnthropicOkHttpClient.fromEnv();

        System.out.println("Client created successfully. Sending test message...");

        Message message = client.messages()
                .create(MessageCreateParams.builder()
                        .model(Model.CLAUDE_SONNET_5_6)
                        .maxTokens(1024)
                        .addUserMessage("Say hello in one sentence.")
                        .build());

        String responseText = message.content().stream()
                .flatMap(contentBlock -> contentBlock.text().stream())
                .findFirst()
                .map(textBlock -> textBlock.text())
                .orElse("(no text content)");
        System.out.println("Response: " + responseText);
    }
}

package com.anthropic.ecosystem.maven;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.mcp.BetaMcp;
import com.anthropic.models.beta.messages.BetaMessage;
import com.anthropic.models.beta.messages.MessageCreateParams;
import com.sun.net.httpserver.HttpServer;
import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.ServerParameters;
import io.modelcontextprotocol.client.transport.StdioClientTransport;
import io.modelcontextprotocol.json.McpJsonDefaults;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.server.McpServer;
import io.modelcontextprotocol.server.McpServerFeatures.SyncToolSpecification;
import io.modelcontextprotocol.server.transport.StdioServerTransportProvider;
import io.modelcontextprotocol.spec.McpSchema;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

// Runs a tool of a real MCP server through the SDK's tool runner, with the dependency versions that
// a Maven application gets. The MCP server is this class in a second JVM, and the API is a stub.
public final class MavenUsageMain {
    public static void main(String[] args) throws Exception {
        if (args.length > 0) {
            serveMcp();
            return;
        }

        ServerParameters server = ServerParameters.builder(System.getProperty("java.home") + "/bin/java")
                .args("-cp", System.getProperty("java.class.path"), MavenUsageMain.class.getName(), "server")
                .build();
        List<String> requests = new ArrayList<>();
        HttpServer api = serveApi(requests);
        try (McpSyncClient mcp = McpClient.sync(new StdioClientTransport(server, McpJsonDefaults.getMapper()))
                .build()) {
            mcp.initialize();

            AnthropicClient client = AnthropicOkHttpClient.builder()
                    .apiKey("my-anthropic-api-key")
                    .baseUrl("http://localhost:" + api.getAddress().getPort())
                    .build();
            MessageCreateParams params = MessageCreateParams.builder()
                    .model("claude-sonnet-4-5")
                    .maxTokens(1024L)
                    .addUserMessage("Greet Ada")
                    .addTools(BetaMcp.mcpTools(mcp.listTools().tools(), mcp))
                    .build();
            for (BetaMessage message : client.beta().messages().toolRunner(params)) {
                System.out.println(message.stopReason().get());
            }
        } finally {
            api.stop(0);
        }
        require(requests.size() == 2, "the tool runner sends two requests");
        require(requests.get(0).contains("\"greet\""), "the request has the MCP server's tool");
        require(requests.get(1).contains("Hello, Ada"), "the second request has the tool's result");

        System.out.println("Maven usage check passed.");
    }

    private static HttpServer serveApi(List<String> requests) throws Exception {
        HttpServer api = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        api.createContext("/", exchange -> {
            requests.add(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            boolean first = requests.size() == 1;
            String content = first
                    ? "{\"type\":\"tool_use\",\"id\":\"toolu_1\",\"name\":\"greet\",\"input\":{\"name\":\"Ada\"}}"
                    : "{\"type\":\"text\",\"text\":\"Done\"}";
            byte[] response = ("{\"id\":\"msg_1\",\"type\":\"message\",\"role\":\"assistant\","
                            + "\"model\":\"claude-sonnet-4-5\",\"content\":[" + content + "],\"stop_reason\":\""
                            + (first ? "tool_use" : "end_turn")
                            + "\",\"stop_sequence\":null,\"usage\":{\"input_tokens\":1,\"output_tokens\":1}}")
                    .getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });
        api.start();
        return api;
    }

    private static void serveMcp() {
        McpJsonMapper json = McpJsonDefaults.getMapper();
        McpServer.sync(new StdioServerTransportProvider(json))
                .capabilities(
                        McpSchema.ServerCapabilities.builder().tools(false).build())
                .tools(SyncToolSpecification.builder()
                        .tool(McpSchema.Tool.builder()
                                .name("greet")
                                .inputSchema(
                                        json, "{\"type\":\"object\",\"properties\":{\"name\":{\"type\":\"string\"}}}")
                                .build())
                        .callHandler((exchange, request) -> McpSchema.CallToolResult.builder()
                                .addTextContent("Hello, " + request.arguments().get("name"))
                                .build())
                        .build())
                .build();
    }

    private static void require(boolean condition, String what) {
        if (!condition) {
            throw new AssertionError("Maven usage check failed: " + what);
        }
    }
}

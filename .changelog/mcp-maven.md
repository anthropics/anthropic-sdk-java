fix(mcp): fix MCP clients failing to start in Maven apps

`anthropic-java-mcp` now depends on `jackson-annotations` 2.21. If your `pom.xml` lists `anthropic-java-core` before `anthropic-java-mcp`, add `jackson-annotations` 2.21 to it as well.

package com.anthropic.models.messages

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.JsonValue
import com.anthropic.core.allMaxBy
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.core.toField
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Objects
import java.util.Optional

@JsonDeserialize(using = ToolUnion.Deserializer::class)
@JsonSerialize(using = ToolUnion.Serializer::class)
class ToolUnion
private constructor(
    private val tool: Tool? = null,
    private val bash20250124: ToolBash20250124? = null,
    private val codeExecutionTool20250522: CodeExecutionTool20250522? = null,
    private val codeExecutionTool20250825: CodeExecutionTool20250825? = null,
    private val codeExecutionTool20260120: CodeExecutionTool20260120? = null,
    private val codeExecutionTool20260521: CodeExecutionTool20260521? = null,
    private val browserToolset20260801: BrowserToolset20260801? = null,
    private val memoryTool20250818: MemoryTool20250818? = null,
    private val computerToolset20260801: ComputerToolset20260801? = null,
    private val textEditor20250124: ToolTextEditor20250124? = null,
    private val textEditor20250429: ToolTextEditor20250429? = null,
    private val textEditor20250728: ToolTextEditor20250728? = null,
    private val webSearchTool20250305: WebSearchTool20250305? = null,
    private val webFetchTool20250910: WebFetchTool20250910? = null,
    private val webSearchTool20260209: WebSearchTool20260209? = null,
    private val webFetchTool20260209: WebFetchTool20260209? = null,
    private val webFetchTool20260309: WebFetchTool20260309? = null,
    private val webSearchTool20260318: WebSearchTool20260318? = null,
    private val webFetchTool20260318: WebFetchTool20260318? = null,
    private val searchToolBm25_20251119: ToolSearchToolBm25_20251119? = null,
    private val searchToolRegex20251119: ToolSearchToolRegex20251119? = null,
    private val waitTool20261101: WaitTool20261101? = null,
    private val _json: JsonValue? = null,
) {

    fun name(): Optional<String> =
        when {
            tool != null -> Optional.of(tool.name())
            bash20250124 != null -> bash20250124._name().toField<String>().asKnown()
            codeExecutionTool20250522 != null ->
                codeExecutionTool20250522._name().toField<String>().asKnown()
            codeExecutionTool20250825 != null ->
                codeExecutionTool20250825._name().toField<String>().asKnown()
            codeExecutionTool20260120 != null ->
                codeExecutionTool20260120._name().toField<String>().asKnown()
            codeExecutionTool20260521 != null ->
                codeExecutionTool20260521._name().toField<String>().asKnown()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> memoryTool20250818._name().toField<String>().asKnown()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> textEditor20250124._name().toField<String>().asKnown()
            textEditor20250429 != null -> textEditor20250429._name().toField<String>().asKnown()
            textEditor20250728 != null -> textEditor20250728._name().toField<String>().asKnown()
            webSearchTool20250305 != null ->
                webSearchTool20250305._name().toField<String>().asKnown()
            webFetchTool20250910 != null -> webFetchTool20250910._name().toField<String>().asKnown()
            webSearchTool20260209 != null ->
                webSearchTool20260209._name().toField<String>().asKnown()
            webFetchTool20260209 != null -> webFetchTool20260209._name().toField<String>().asKnown()
            webFetchTool20260309 != null -> webFetchTool20260309._name().toField<String>().asKnown()
            webSearchTool20260318 != null ->
                webSearchTool20260318._name().toField<String>().asKnown()
            webFetchTool20260318 != null -> webFetchTool20260318._name().toField<String>().asKnown()
            searchToolBm25_20251119 != null ->
                searchToolBm25_20251119._name().toField<String>().asKnown()
            searchToolRegex20251119 != null ->
                searchToolRegex20251119._name().toField<String>().asKnown()
            waitTool20261101 != null -> waitTool20261101._name().toField<String>().asKnown()
            else -> _json.getProperty<String>("name").asKnown()
        }

    fun cacheControl(): Optional<CacheControlEphemeral> =
        when {
            tool != null -> tool.cacheControl()
            bash20250124 != null -> bash20250124.cacheControl()
            codeExecutionTool20250522 != null -> codeExecutionTool20250522.cacheControl()
            codeExecutionTool20250825 != null -> codeExecutionTool20250825.cacheControl()
            codeExecutionTool20260120 != null -> codeExecutionTool20260120.cacheControl()
            codeExecutionTool20260521 != null -> codeExecutionTool20260521.cacheControl()
            browserToolset20260801 != null -> browserToolset20260801.cacheControl()
            memoryTool20250818 != null -> memoryTool20250818.cacheControl()
            computerToolset20260801 != null -> computerToolset20260801.cacheControl()
            textEditor20250124 != null -> textEditor20250124.cacheControl()
            textEditor20250429 != null -> textEditor20250429.cacheControl()
            textEditor20250728 != null -> textEditor20250728.cacheControl()
            webSearchTool20250305 != null -> webSearchTool20250305.cacheControl()
            webFetchTool20250910 != null -> webFetchTool20250910.cacheControl()
            webSearchTool20260209 != null -> webSearchTool20260209.cacheControl()
            webFetchTool20260209 != null -> webFetchTool20260209.cacheControl()
            webFetchTool20260309 != null -> webFetchTool20260309.cacheControl()
            webSearchTool20260318 != null -> webSearchTool20260318.cacheControl()
            webFetchTool20260318 != null -> webFetchTool20260318.cacheControl()
            searchToolBm25_20251119 != null -> searchToolBm25_20251119.cacheControl()
            searchToolRegex20251119 != null -> searchToolRegex20251119.cacheControl()
            waitTool20261101 != null -> waitTool20261101.cacheControl()
            else -> _json.getProperty<CacheControlEphemeral>("cache_control").asKnown()
        }

    fun deferLoading(): Optional<Boolean> =
        when {
            tool != null -> tool.deferLoading()
            bash20250124 != null -> bash20250124.deferLoading()
            codeExecutionTool20250522 != null -> codeExecutionTool20250522.deferLoading()
            codeExecutionTool20250825 != null -> codeExecutionTool20250825.deferLoading()
            codeExecutionTool20260120 != null -> codeExecutionTool20260120.deferLoading()
            codeExecutionTool20260521 != null -> codeExecutionTool20260521.deferLoading()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> memoryTool20250818.deferLoading()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> textEditor20250124.deferLoading()
            textEditor20250429 != null -> textEditor20250429.deferLoading()
            textEditor20250728 != null -> textEditor20250728.deferLoading()
            webSearchTool20250305 != null -> webSearchTool20250305.deferLoading()
            webFetchTool20250910 != null -> webFetchTool20250910.deferLoading()
            webSearchTool20260209 != null -> webSearchTool20260209.deferLoading()
            webFetchTool20260209 != null -> webFetchTool20260209.deferLoading()
            webFetchTool20260309 != null -> webFetchTool20260309.deferLoading()
            webSearchTool20260318 != null -> webSearchTool20260318.deferLoading()
            webFetchTool20260318 != null -> webFetchTool20260318.deferLoading()
            searchToolBm25_20251119 != null -> searchToolBm25_20251119.deferLoading()
            searchToolRegex20251119 != null -> searchToolRegex20251119.deferLoading()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<Boolean>("defer_loading").asKnown()
        }

    fun strict(): Optional<Boolean> =
        when {
            tool != null -> tool.strict()
            bash20250124 != null -> bash20250124.strict()
            codeExecutionTool20250522 != null -> codeExecutionTool20250522.strict()
            codeExecutionTool20250825 != null -> codeExecutionTool20250825.strict()
            codeExecutionTool20260120 != null -> codeExecutionTool20260120.strict()
            codeExecutionTool20260521 != null -> codeExecutionTool20260521.strict()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> memoryTool20250818.strict()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> textEditor20250124.strict()
            textEditor20250429 != null -> textEditor20250429.strict()
            textEditor20250728 != null -> textEditor20250728.strict()
            webSearchTool20250305 != null -> webSearchTool20250305.strict()
            webFetchTool20250910 != null -> webFetchTool20250910.strict()
            webSearchTool20260209 != null -> webSearchTool20260209.strict()
            webFetchTool20260209 != null -> webFetchTool20260209.strict()
            webFetchTool20260309 != null -> webFetchTool20260309.strict()
            webSearchTool20260318 != null -> webSearchTool20260318.strict()
            webFetchTool20260318 != null -> webFetchTool20260318.strict()
            searchToolBm25_20251119 != null -> searchToolBm25_20251119.strict()
            searchToolRegex20251119 != null -> searchToolRegex20251119.strict()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<Boolean>("strict").asKnown()
        }

    fun allowedDomains(): Optional<List<String>> =
        when {
            tool != null -> Optional.empty()
            bash20250124 != null -> Optional.empty()
            codeExecutionTool20250522 != null -> Optional.empty()
            codeExecutionTool20250825 != null -> Optional.empty()
            codeExecutionTool20260120 != null -> Optional.empty()
            codeExecutionTool20260521 != null -> Optional.empty()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> Optional.empty()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> Optional.empty()
            textEditor20250429 != null -> Optional.empty()
            textEditor20250728 != null -> Optional.empty()
            webSearchTool20250305 != null -> webSearchTool20250305.allowedDomains()
            webFetchTool20250910 != null -> webFetchTool20250910.allowedDomains()
            webSearchTool20260209 != null -> webSearchTool20260209.allowedDomains()
            webFetchTool20260209 != null -> webFetchTool20260209.allowedDomains()
            webFetchTool20260309 != null -> webFetchTool20260309.allowedDomains()
            webSearchTool20260318 != null -> webSearchTool20260318.allowedDomains()
            webFetchTool20260318 != null -> webFetchTool20260318.allowedDomains()
            searchToolBm25_20251119 != null -> Optional.empty()
            searchToolRegex20251119 != null -> Optional.empty()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<List<String>>("allowed_domains").asKnown()
        }

    fun blockedDomains(): Optional<List<String>> =
        when {
            tool != null -> Optional.empty()
            bash20250124 != null -> Optional.empty()
            codeExecutionTool20250522 != null -> Optional.empty()
            codeExecutionTool20250825 != null -> Optional.empty()
            codeExecutionTool20260120 != null -> Optional.empty()
            codeExecutionTool20260521 != null -> Optional.empty()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> Optional.empty()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> Optional.empty()
            textEditor20250429 != null -> Optional.empty()
            textEditor20250728 != null -> Optional.empty()
            webSearchTool20250305 != null -> webSearchTool20250305.blockedDomains()
            webFetchTool20250910 != null -> webFetchTool20250910.blockedDomains()
            webSearchTool20260209 != null -> webSearchTool20260209.blockedDomains()
            webFetchTool20260209 != null -> webFetchTool20260209.blockedDomains()
            webFetchTool20260309 != null -> webFetchTool20260309.blockedDomains()
            webSearchTool20260318 != null -> webSearchTool20260318.blockedDomains()
            webFetchTool20260318 != null -> webFetchTool20260318.blockedDomains()
            searchToolBm25_20251119 != null -> Optional.empty()
            searchToolRegex20251119 != null -> Optional.empty()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<List<String>>("blocked_domains").asKnown()
        }

    fun maxUses(): Optional<Long> =
        when {
            tool != null -> Optional.empty()
            bash20250124 != null -> Optional.empty()
            codeExecutionTool20250522 != null -> Optional.empty()
            codeExecutionTool20250825 != null -> Optional.empty()
            codeExecutionTool20260120 != null -> Optional.empty()
            codeExecutionTool20260521 != null -> Optional.empty()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> Optional.empty()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> Optional.empty()
            textEditor20250429 != null -> Optional.empty()
            textEditor20250728 != null -> Optional.empty()
            webSearchTool20250305 != null -> webSearchTool20250305.maxUses()
            webFetchTool20250910 != null -> webFetchTool20250910.maxUses()
            webSearchTool20260209 != null -> webSearchTool20260209.maxUses()
            webFetchTool20260209 != null -> webFetchTool20260209.maxUses()
            webFetchTool20260309 != null -> webFetchTool20260309.maxUses()
            webSearchTool20260318 != null -> webSearchTool20260318.maxUses()
            webFetchTool20260318 != null -> webFetchTool20260318.maxUses()
            searchToolBm25_20251119 != null -> Optional.empty()
            searchToolRegex20251119 != null -> Optional.empty()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<Long>("max_uses").asKnown()
        }

    fun userLocation(): Optional<UserLocation> =
        when {
            tool != null -> Optional.empty()
            bash20250124 != null -> Optional.empty()
            codeExecutionTool20250522 != null -> Optional.empty()
            codeExecutionTool20250825 != null -> Optional.empty()
            codeExecutionTool20260120 != null -> Optional.empty()
            codeExecutionTool20260521 != null -> Optional.empty()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> Optional.empty()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> Optional.empty()
            textEditor20250429 != null -> Optional.empty()
            textEditor20250728 != null -> Optional.empty()
            webSearchTool20250305 != null -> webSearchTool20250305.userLocation()
            webFetchTool20250910 != null -> Optional.empty()
            webSearchTool20260209 != null -> webSearchTool20260209.userLocation()
            webFetchTool20260209 != null -> Optional.empty()
            webFetchTool20260309 != null -> Optional.empty()
            webSearchTool20260318 != null -> webSearchTool20260318.userLocation()
            webFetchTool20260318 != null -> Optional.empty()
            searchToolBm25_20251119 != null -> Optional.empty()
            searchToolRegex20251119 != null -> Optional.empty()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<UserLocation>("user_location").asKnown()
        }

    fun citations(): Optional<CitationsConfigParam> =
        when {
            tool != null -> Optional.empty()
            bash20250124 != null -> Optional.empty()
            codeExecutionTool20250522 != null -> Optional.empty()
            codeExecutionTool20250825 != null -> Optional.empty()
            codeExecutionTool20260120 != null -> Optional.empty()
            codeExecutionTool20260521 != null -> Optional.empty()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> Optional.empty()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> Optional.empty()
            textEditor20250429 != null -> Optional.empty()
            textEditor20250728 != null -> Optional.empty()
            webSearchTool20250305 != null -> Optional.empty()
            webFetchTool20250910 != null -> webFetchTool20250910.citations()
            webSearchTool20260209 != null -> Optional.empty()
            webFetchTool20260209 != null -> webFetchTool20260209.citations()
            webFetchTool20260309 != null -> webFetchTool20260309.citations()
            webSearchTool20260318 != null -> Optional.empty()
            webFetchTool20260318 != null -> webFetchTool20260318.citations()
            searchToolBm25_20251119 != null -> Optional.empty()
            searchToolRegex20251119 != null -> Optional.empty()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<CitationsConfigParam>("citations").asKnown()
        }

    fun maxContentTokens(): Optional<Long> =
        when {
            tool != null -> Optional.empty()
            bash20250124 != null -> Optional.empty()
            codeExecutionTool20250522 != null -> Optional.empty()
            codeExecutionTool20250825 != null -> Optional.empty()
            codeExecutionTool20260120 != null -> Optional.empty()
            codeExecutionTool20260521 != null -> Optional.empty()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> Optional.empty()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> Optional.empty()
            textEditor20250429 != null -> Optional.empty()
            textEditor20250728 != null -> Optional.empty()
            webSearchTool20250305 != null -> Optional.empty()
            webFetchTool20250910 != null -> webFetchTool20250910.maxContentTokens()
            webSearchTool20260209 != null -> Optional.empty()
            webFetchTool20260209 != null -> webFetchTool20260209.maxContentTokens()
            webFetchTool20260309 != null -> webFetchTool20260309.maxContentTokens()
            webSearchTool20260318 != null -> Optional.empty()
            webFetchTool20260318 != null -> webFetchTool20260318.maxContentTokens()
            searchToolBm25_20251119 != null -> Optional.empty()
            searchToolRegex20251119 != null -> Optional.empty()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<Long>("max_content_tokens").asKnown()
        }

    fun urlSources(): Optional<WebFetchUrlSources> =
        when {
            tool != null -> Optional.empty()
            bash20250124 != null -> Optional.empty()
            codeExecutionTool20250522 != null -> Optional.empty()
            codeExecutionTool20250825 != null -> Optional.empty()
            codeExecutionTool20260120 != null -> Optional.empty()
            codeExecutionTool20260521 != null -> Optional.empty()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> Optional.empty()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> Optional.empty()
            textEditor20250429 != null -> Optional.empty()
            textEditor20250728 != null -> Optional.empty()
            webSearchTool20250305 != null -> Optional.empty()
            webFetchTool20250910 != null -> webFetchTool20250910.urlSources()
            webSearchTool20260209 != null -> Optional.empty()
            webFetchTool20260209 != null -> webFetchTool20260209.urlSources()
            webFetchTool20260309 != null -> webFetchTool20260309.urlSources()
            webSearchTool20260318 != null -> Optional.empty()
            webFetchTool20260318 != null -> webFetchTool20260318.urlSources()
            searchToolBm25_20251119 != null -> Optional.empty()
            searchToolRegex20251119 != null -> Optional.empty()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<WebFetchUrlSources>("url_sources").asKnown()
        }

    fun useCache(): Optional<Boolean> =
        when {
            tool != null -> Optional.empty()
            bash20250124 != null -> Optional.empty()
            codeExecutionTool20250522 != null -> Optional.empty()
            codeExecutionTool20250825 != null -> Optional.empty()
            codeExecutionTool20260120 != null -> Optional.empty()
            codeExecutionTool20260521 != null -> Optional.empty()
            browserToolset20260801 != null -> Optional.empty()
            memoryTool20250818 != null -> Optional.empty()
            computerToolset20260801 != null -> Optional.empty()
            textEditor20250124 != null -> Optional.empty()
            textEditor20250429 != null -> Optional.empty()
            textEditor20250728 != null -> Optional.empty()
            webSearchTool20250305 != null -> Optional.empty()
            webFetchTool20250910 != null -> Optional.empty()
            webSearchTool20260209 != null -> Optional.empty()
            webFetchTool20260209 != null -> Optional.empty()
            webFetchTool20260309 != null -> webFetchTool20260309.useCache()
            webSearchTool20260318 != null -> Optional.empty()
            webFetchTool20260318 != null -> webFetchTool20260318.useCache()
            searchToolBm25_20251119 != null -> Optional.empty()
            searchToolRegex20251119 != null -> Optional.empty()
            waitTool20261101 != null -> Optional.empty()
            else -> _json.getProperty<Boolean>("use_cache").asKnown()
        }

    fun tool(): Optional<Tool> = Optional.ofNullable(tool)

    fun bash20250124(): Optional<ToolBash20250124> = Optional.ofNullable(bash20250124)

    fun codeExecutionTool20250522(): Optional<CodeExecutionTool20250522> =
        Optional.ofNullable(codeExecutionTool20250522)

    fun codeExecutionTool20250825(): Optional<CodeExecutionTool20250825> =
        Optional.ofNullable(codeExecutionTool20250825)

    /**
     * A `tools` entry for the code execution tool, version `code_execution_20260120`. It adds REPL
     * state persistence to version `code_execution_20250825`.
     *
     * REPL state persistence applies with programmatic tool calling. With it, the Python
     * interpreter state, such as variable bindings, persists across requests that reuse the
     * container.
     *
     * See the
     * [code execution tool guide](https://platform.claude.com/docs/en/agents-and-tools/tool-use/code-execution-tool#tool-versions)
     * to learn what each tool version adds.
     */
    fun codeExecutionTool20260120(): Optional<CodeExecutionTool20260120> =
        Optional.ofNullable(codeExecutionTool20260120)

    /** Code execution tool with REPL state persistence. */
    fun codeExecutionTool20260521(): Optional<CodeExecutionTool20260521> =
        Optional.ofNullable(codeExecutionTool20260521)

    /**
     * The browser toolset: a single ``tools[]`` entry (carrying no ``name``) that declares the
     * browser tool family. The model is served the family's tool with any members disabled via
     * ``configs`` removed from its schema.
     */
    fun browserToolset20260801(): Optional<BrowserToolset20260801> =
        Optional.ofNullable(browserToolset20260801)

    fun memoryTool20250818(): Optional<MemoryTool20250818> = Optional.ofNullable(memoryTool20250818)

    /**
     * The computer toolset: a single ``tools[]`` entry (carrying no ``name``) that declares the
     * computer tool family. The model is served the family's tool with any members disabled via
     * ``configs`` removed from its schema. Every member is enabled by default, zoom included. The
     * single-tool options ``display_number`` and ``enable_zoom`` are not fields of a toolset entry
     * — it carries only ``type``, ``configs``, and ``cache_control``; zoom is controlled via
     * ``configs.zoom.enabled``.
     */
    fun computerToolset20260801(): Optional<ComputerToolset20260801> =
        Optional.ofNullable(computerToolset20260801)

    fun textEditor20250124(): Optional<ToolTextEditor20250124> =
        Optional.ofNullable(textEditor20250124)

    fun textEditor20250429(): Optional<ToolTextEditor20250429> =
        Optional.ofNullable(textEditor20250429)

    fun textEditor20250728(): Optional<ToolTextEditor20250728> =
        Optional.ofNullable(textEditor20250728)

    fun webSearchTool20250305(): Optional<WebSearchTool20250305> =
        Optional.ofNullable(webSearchTool20250305)

    fun webFetchTool20250910(): Optional<WebFetchTool20250910> =
        Optional.ofNullable(webFetchTool20250910)

    fun webSearchTool20260209(): Optional<WebSearchTool20260209> =
        Optional.ofNullable(webSearchTool20260209)

    fun webFetchTool20260209(): Optional<WebFetchTool20260209> =
        Optional.ofNullable(webFetchTool20260209)

    /** Web fetch tool with use_cache parameter for bypassing cached content. */
    fun webFetchTool20260309(): Optional<WebFetchTool20260309> =
        Optional.ofNullable(webFetchTool20260309)

    fun webSearchTool20260318(): Optional<WebSearchTool20260318> =
        Optional.ofNullable(webSearchTool20260318)

    fun webFetchTool20260318(): Optional<WebFetchTool20260318> =
        Optional.ofNullable(webFetchTool20260318)

    fun searchToolBm25_20251119(): Optional<ToolSearchToolBm25_20251119> =
        Optional.ofNullable(searchToolBm25_20251119)

    fun searchToolRegex20251119(): Optional<ToolSearchToolRegex20251119> =
        Optional.ofNullable(searchToolRegex20251119)

    /**
     * The tool that the model calls when it has nothing to do until a running tool call has a
     * result.
     *
     * Declare it from the first request of a conversation, so that `tools` does not change midway.
     * A request must declare it once `messages` holds a `tool_result` whose `status` is `running`,
     * or a later result for the same call.
     *
     * The API does not wait. After a `wait` call, send your next request when a result is ready, or
     * when any `timeout_seconds` in the `wait` call's input or your `max_wait_seconds` has passed.
     * In that request, answer the `wait` call with a `tool_result` of its own, and send each ready
     * result as a `tool_result` with the `tool_use_id` of the call that it belongs to.
     */
    fun waitTool20261101(): Optional<WaitTool20261101> = Optional.ofNullable(waitTool20261101)

    fun isTool(): Boolean = tool != null

    fun isBash20250124(): Boolean = bash20250124 != null

    fun isCodeExecutionTool20250522(): Boolean = codeExecutionTool20250522 != null

    fun isCodeExecutionTool20250825(): Boolean = codeExecutionTool20250825 != null

    fun isCodeExecutionTool20260120(): Boolean = codeExecutionTool20260120 != null

    fun isCodeExecutionTool20260521(): Boolean = codeExecutionTool20260521 != null

    fun isBrowserToolset20260801(): Boolean = browserToolset20260801 != null

    fun isMemoryTool20250818(): Boolean = memoryTool20250818 != null

    fun isComputerToolset20260801(): Boolean = computerToolset20260801 != null

    fun isTextEditor20250124(): Boolean = textEditor20250124 != null

    fun isTextEditor20250429(): Boolean = textEditor20250429 != null

    fun isTextEditor20250728(): Boolean = textEditor20250728 != null

    fun isWebSearchTool20250305(): Boolean = webSearchTool20250305 != null

    fun isWebFetchTool20250910(): Boolean = webFetchTool20250910 != null

    fun isWebSearchTool20260209(): Boolean = webSearchTool20260209 != null

    fun isWebFetchTool20260209(): Boolean = webFetchTool20260209 != null

    fun isWebFetchTool20260309(): Boolean = webFetchTool20260309 != null

    fun isWebSearchTool20260318(): Boolean = webSearchTool20260318 != null

    fun isWebFetchTool20260318(): Boolean = webFetchTool20260318 != null

    fun isSearchToolBm25_20251119(): Boolean = searchToolBm25_20251119 != null

    fun isSearchToolRegex20251119(): Boolean = searchToolRegex20251119 != null

    fun isWaitTool20261101(): Boolean = waitTool20261101 != null

    fun asTool(): Tool = tool.getOrThrow("tool")

    fun asBash20250124(): ToolBash20250124 = bash20250124.getOrThrow("bash20250124")

    fun asCodeExecutionTool20250522(): CodeExecutionTool20250522 =
        codeExecutionTool20250522.getOrThrow("codeExecutionTool20250522")

    fun asCodeExecutionTool20250825(): CodeExecutionTool20250825 =
        codeExecutionTool20250825.getOrThrow("codeExecutionTool20250825")

    /**
     * A `tools` entry for the code execution tool, version `code_execution_20260120`. It adds REPL
     * state persistence to version `code_execution_20250825`.
     *
     * REPL state persistence applies with programmatic tool calling. With it, the Python
     * interpreter state, such as variable bindings, persists across requests that reuse the
     * container.
     *
     * See the
     * [code execution tool guide](https://platform.claude.com/docs/en/agents-and-tools/tool-use/code-execution-tool#tool-versions)
     * to learn what each tool version adds.
     */
    fun asCodeExecutionTool20260120(): CodeExecutionTool20260120 =
        codeExecutionTool20260120.getOrThrow("codeExecutionTool20260120")

    /** Code execution tool with REPL state persistence. */
    fun asCodeExecutionTool20260521(): CodeExecutionTool20260521 =
        codeExecutionTool20260521.getOrThrow("codeExecutionTool20260521")

    /**
     * The browser toolset: a single ``tools[]`` entry (carrying no ``name``) that declares the
     * browser tool family. The model is served the family's tool with any members disabled via
     * ``configs`` removed from its schema.
     */
    fun asBrowserToolset20260801(): BrowserToolset20260801 =
        browserToolset20260801.getOrThrow("browserToolset20260801")

    fun asMemoryTool20250818(): MemoryTool20250818 =
        memoryTool20250818.getOrThrow("memoryTool20250818")

    /**
     * The computer toolset: a single ``tools[]`` entry (carrying no ``name``) that declares the
     * computer tool family. The model is served the family's tool with any members disabled via
     * ``configs`` removed from its schema. Every member is enabled by default, zoom included. The
     * single-tool options ``display_number`` and ``enable_zoom`` are not fields of a toolset entry
     * — it carries only ``type``, ``configs``, and ``cache_control``; zoom is controlled via
     * ``configs.zoom.enabled``.
     */
    fun asComputerToolset20260801(): ComputerToolset20260801 =
        computerToolset20260801.getOrThrow("computerToolset20260801")

    fun asTextEditor20250124(): ToolTextEditor20250124 =
        textEditor20250124.getOrThrow("textEditor20250124")

    fun asTextEditor20250429(): ToolTextEditor20250429 =
        textEditor20250429.getOrThrow("textEditor20250429")

    fun asTextEditor20250728(): ToolTextEditor20250728 =
        textEditor20250728.getOrThrow("textEditor20250728")

    fun asWebSearchTool20250305(): WebSearchTool20250305 =
        webSearchTool20250305.getOrThrow("webSearchTool20250305")

    fun asWebFetchTool20250910(): WebFetchTool20250910 =
        webFetchTool20250910.getOrThrow("webFetchTool20250910")

    fun asWebSearchTool20260209(): WebSearchTool20260209 =
        webSearchTool20260209.getOrThrow("webSearchTool20260209")

    fun asWebFetchTool20260209(): WebFetchTool20260209 =
        webFetchTool20260209.getOrThrow("webFetchTool20260209")

    /** Web fetch tool with use_cache parameter for bypassing cached content. */
    fun asWebFetchTool20260309(): WebFetchTool20260309 =
        webFetchTool20260309.getOrThrow("webFetchTool20260309")

    fun asWebSearchTool20260318(): WebSearchTool20260318 =
        webSearchTool20260318.getOrThrow("webSearchTool20260318")

    fun asWebFetchTool20260318(): WebFetchTool20260318 =
        webFetchTool20260318.getOrThrow("webFetchTool20260318")

    fun asSearchToolBm25_20251119(): ToolSearchToolBm25_20251119 =
        searchToolBm25_20251119.getOrThrow("searchToolBm25_20251119")

    fun asSearchToolRegex20251119(): ToolSearchToolRegex20251119 =
        searchToolRegex20251119.getOrThrow("searchToolRegex20251119")

    /**
     * The tool that the model calls when it has nothing to do until a running tool call has a
     * result.
     *
     * Declare it from the first request of a conversation, so that `tools` does not change midway.
     * A request must declare it once `messages` holds a `tool_result` whose `status` is `running`,
     * or a later result for the same call.
     *
     * The API does not wait. After a `wait` call, send your next request when a result is ready, or
     * when any `timeout_seconds` in the `wait` call's input or your `max_wait_seconds` has passed.
     * In that request, answer the `wait` call with a `tool_result` of its own, and send each ready
     * result as a `tool_result` with the `tool_use_id` of the call that it belongs to.
     */
    fun asWaitTool20261101(): WaitTool20261101 = waitTool20261101.getOrThrow("waitTool20261101")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.anthropic.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = toolUnion.accept(new ToolUnion.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitTool(Tool tool) {
     *         return Optional.of(tool.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            tool != null -> visitor.visitTool(tool)
            bash20250124 != null -> visitor.visitBash20250124(bash20250124)
            codeExecutionTool20250522 != null ->
                visitor.visitCodeExecutionTool20250522(codeExecutionTool20250522)
            codeExecutionTool20250825 != null ->
                visitor.visitCodeExecutionTool20250825(codeExecutionTool20250825)
            codeExecutionTool20260120 != null ->
                visitor.visitCodeExecutionTool20260120(codeExecutionTool20260120)
            codeExecutionTool20260521 != null ->
                visitor.visitCodeExecutionTool20260521(codeExecutionTool20260521)
            browserToolset20260801 != null ->
                visitor.visitBrowserToolset20260801(browserToolset20260801)
            memoryTool20250818 != null -> visitor.visitMemoryTool20250818(memoryTool20250818)
            computerToolset20260801 != null ->
                visitor.visitComputerToolset20260801(computerToolset20260801)
            textEditor20250124 != null -> visitor.visitTextEditor20250124(textEditor20250124)
            textEditor20250429 != null -> visitor.visitTextEditor20250429(textEditor20250429)
            textEditor20250728 != null -> visitor.visitTextEditor20250728(textEditor20250728)
            webSearchTool20250305 != null ->
                visitor.visitWebSearchTool20250305(webSearchTool20250305)
            webFetchTool20250910 != null -> visitor.visitWebFetchTool20250910(webFetchTool20250910)
            webSearchTool20260209 != null ->
                visitor.visitWebSearchTool20260209(webSearchTool20260209)
            webFetchTool20260209 != null -> visitor.visitWebFetchTool20260209(webFetchTool20260209)
            webFetchTool20260309 != null -> visitor.visitWebFetchTool20260309(webFetchTool20260309)
            webSearchTool20260318 != null ->
                visitor.visitWebSearchTool20260318(webSearchTool20260318)
            webFetchTool20260318 != null -> visitor.visitWebFetchTool20260318(webFetchTool20260318)
            searchToolBm25_20251119 != null ->
                visitor.visitSearchToolBm25_20251119(searchToolBm25_20251119)
            searchToolRegex20251119 != null ->
                visitor.visitSearchToolRegex20251119(searchToolRegex20251119)
            waitTool20261101 != null -> visitor.visitWaitTool20261101(waitTool20261101)
            else -> visitor.unknown(_json)
        }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): ToolUnion = apply {
        if (validated) {
            return@apply
        }

        when {
            tool != null -> tool.validate()
            bash20250124 != null -> bash20250124.validate()
            codeExecutionTool20250522 != null -> codeExecutionTool20250522.validate()
            codeExecutionTool20250825 != null -> codeExecutionTool20250825.validate()
            codeExecutionTool20260120 != null -> codeExecutionTool20260120.validate()
            codeExecutionTool20260521 != null -> codeExecutionTool20260521.validate()
            browserToolset20260801 != null -> browserToolset20260801.validate()
            memoryTool20250818 != null -> memoryTool20250818.validate()
            computerToolset20260801 != null -> computerToolset20260801.validate()
            textEditor20250124 != null -> textEditor20250124.validate()
            textEditor20250429 != null -> textEditor20250429.validate()
            textEditor20250728 != null -> textEditor20250728.validate()
            webSearchTool20250305 != null -> webSearchTool20250305.validate()
            webFetchTool20250910 != null -> webFetchTool20250910.validate()
            webSearchTool20260209 != null -> webSearchTool20260209.validate()
            webFetchTool20260209 != null -> webFetchTool20260209.validate()
            webFetchTool20260309 != null -> webFetchTool20260309.validate()
            webSearchTool20260318 != null -> webSearchTool20260318.validate()
            webFetchTool20260318 != null -> webFetchTool20260318.validate()
            searchToolBm25_20251119 != null -> searchToolBm25_20251119.validate()
            searchToolRegex20251119 != null -> searchToolRegex20251119.validate()
            waitTool20261101 != null -> waitTool20261101.validate()
            else -> throw AnthropicInvalidDataException("Unknown ToolUnion: $_json")
        }
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: AnthropicInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        when {
            tool != null -> tool.validity()
            bash20250124 != null -> bash20250124.validity()
            codeExecutionTool20250522 != null -> codeExecutionTool20250522.validity()
            codeExecutionTool20250825 != null -> codeExecutionTool20250825.validity()
            codeExecutionTool20260120 != null -> codeExecutionTool20260120.validity()
            codeExecutionTool20260521 != null -> codeExecutionTool20260521.validity()
            browserToolset20260801 != null -> browserToolset20260801.validity()
            memoryTool20250818 != null -> memoryTool20250818.validity()
            computerToolset20260801 != null -> computerToolset20260801.validity()
            textEditor20250124 != null -> textEditor20250124.validity()
            textEditor20250429 != null -> textEditor20250429.validity()
            textEditor20250728 != null -> textEditor20250728.validity()
            webSearchTool20250305 != null -> webSearchTool20250305.validity()
            webFetchTool20250910 != null -> webFetchTool20250910.validity()
            webSearchTool20260209 != null -> webSearchTool20260209.validity()
            webFetchTool20260209 != null -> webFetchTool20260209.validity()
            webFetchTool20260309 != null -> webFetchTool20260309.validity()
            webSearchTool20260318 != null -> webSearchTool20260318.validity()
            webFetchTool20260318 != null -> webFetchTool20260318.validity()
            searchToolBm25_20251119 != null -> searchToolBm25_20251119.validity()
            searchToolRegex20251119 != null -> searchToolRegex20251119.validity()
            waitTool20261101 != null -> waitTool20261101.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ToolUnion &&
            tool == other.tool &&
            bash20250124 == other.bash20250124 &&
            codeExecutionTool20250522 == other.codeExecutionTool20250522 &&
            codeExecutionTool20250825 == other.codeExecutionTool20250825 &&
            codeExecutionTool20260120 == other.codeExecutionTool20260120 &&
            codeExecutionTool20260521 == other.codeExecutionTool20260521 &&
            browserToolset20260801 == other.browserToolset20260801 &&
            memoryTool20250818 == other.memoryTool20250818 &&
            computerToolset20260801 == other.computerToolset20260801 &&
            textEditor20250124 == other.textEditor20250124 &&
            textEditor20250429 == other.textEditor20250429 &&
            textEditor20250728 == other.textEditor20250728 &&
            webSearchTool20250305 == other.webSearchTool20250305 &&
            webFetchTool20250910 == other.webFetchTool20250910 &&
            webSearchTool20260209 == other.webSearchTool20260209 &&
            webFetchTool20260209 == other.webFetchTool20260209 &&
            webFetchTool20260309 == other.webFetchTool20260309 &&
            webSearchTool20260318 == other.webSearchTool20260318 &&
            webFetchTool20260318 == other.webFetchTool20260318 &&
            searchToolBm25_20251119 == other.searchToolBm25_20251119 &&
            searchToolRegex20251119 == other.searchToolRegex20251119 &&
            waitTool20261101 == other.waitTool20261101
    }

    override fun hashCode(): Int =
        Objects.hash(
            tool,
            bash20250124,
            codeExecutionTool20250522,
            codeExecutionTool20250825,
            codeExecutionTool20260120,
            codeExecutionTool20260521,
            browserToolset20260801,
            memoryTool20250818,
            computerToolset20260801,
            textEditor20250124,
            textEditor20250429,
            textEditor20250728,
            webSearchTool20250305,
            webFetchTool20250910,
            webSearchTool20260209,
            webFetchTool20260209,
            webFetchTool20260309,
            webSearchTool20260318,
            webFetchTool20260318,
            searchToolBm25_20251119,
            searchToolRegex20251119,
            waitTool20261101,
        )

    override fun toString(): String =
        when {
            tool != null -> "ToolUnion{tool=$tool}"
            bash20250124 != null -> "ToolUnion{bash20250124=$bash20250124}"
            codeExecutionTool20250522 != null ->
                "ToolUnion{codeExecutionTool20250522=$codeExecutionTool20250522}"
            codeExecutionTool20250825 != null ->
                "ToolUnion{codeExecutionTool20250825=$codeExecutionTool20250825}"
            codeExecutionTool20260120 != null ->
                "ToolUnion{codeExecutionTool20260120=$codeExecutionTool20260120}"
            codeExecutionTool20260521 != null ->
                "ToolUnion{codeExecutionTool20260521=$codeExecutionTool20260521}"
            browserToolset20260801 != null ->
                "ToolUnion{browserToolset20260801=$browserToolset20260801}"
            memoryTool20250818 != null -> "ToolUnion{memoryTool20250818=$memoryTool20250818}"
            computerToolset20260801 != null ->
                "ToolUnion{computerToolset20260801=$computerToolset20260801}"
            textEditor20250124 != null -> "ToolUnion{textEditor20250124=$textEditor20250124}"
            textEditor20250429 != null -> "ToolUnion{textEditor20250429=$textEditor20250429}"
            textEditor20250728 != null -> "ToolUnion{textEditor20250728=$textEditor20250728}"
            webSearchTool20250305 != null ->
                "ToolUnion{webSearchTool20250305=$webSearchTool20250305}"
            webFetchTool20250910 != null -> "ToolUnion{webFetchTool20250910=$webFetchTool20250910}"
            webSearchTool20260209 != null ->
                "ToolUnion{webSearchTool20260209=$webSearchTool20260209}"
            webFetchTool20260209 != null -> "ToolUnion{webFetchTool20260209=$webFetchTool20260209}"
            webFetchTool20260309 != null -> "ToolUnion{webFetchTool20260309=$webFetchTool20260309}"
            webSearchTool20260318 != null ->
                "ToolUnion{webSearchTool20260318=$webSearchTool20260318}"
            webFetchTool20260318 != null -> "ToolUnion{webFetchTool20260318=$webFetchTool20260318}"
            searchToolBm25_20251119 != null ->
                "ToolUnion{searchToolBm25_20251119=$searchToolBm25_20251119}"
            searchToolRegex20251119 != null ->
                "ToolUnion{searchToolRegex20251119=$searchToolRegex20251119}"
            waitTool20261101 != null -> "ToolUnion{waitTool20261101=$waitTool20261101}"
            _json != null -> "ToolUnion{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ToolUnion")
        }

    companion object {

        @JvmStatic fun ofTool(tool: Tool) = ToolUnion(tool = tool)

        @JvmStatic
        fun ofBash20250124(bash20250124: ToolBash20250124) = ToolUnion(bash20250124 = bash20250124)

        @JvmStatic
        fun ofCodeExecutionTool20250522(codeExecutionTool20250522: CodeExecutionTool20250522) =
            ToolUnion(codeExecutionTool20250522 = codeExecutionTool20250522)

        @JvmStatic
        fun ofCodeExecutionTool20250825(codeExecutionTool20250825: CodeExecutionTool20250825) =
            ToolUnion(codeExecutionTool20250825 = codeExecutionTool20250825)

        /**
         * A `tools` entry for the code execution tool, version `code_execution_20260120`. It adds
         * REPL state persistence to version `code_execution_20250825`.
         *
         * REPL state persistence applies with programmatic tool calling. With it, the Python
         * interpreter state, such as variable bindings, persists across requests that reuse the
         * container.
         *
         * See the
         * [code execution tool guide](https://platform.claude.com/docs/en/agents-and-tools/tool-use/code-execution-tool#tool-versions)
         * to learn what each tool version adds.
         */
        @JvmStatic
        fun ofCodeExecutionTool20260120(codeExecutionTool20260120: CodeExecutionTool20260120) =
            ToolUnion(codeExecutionTool20260120 = codeExecutionTool20260120)

        /** Code execution tool with REPL state persistence. */
        @JvmStatic
        fun ofCodeExecutionTool20260521(codeExecutionTool20260521: CodeExecutionTool20260521) =
            ToolUnion(codeExecutionTool20260521 = codeExecutionTool20260521)

        /**
         * The browser toolset: a single ``tools[]`` entry (carrying no ``name``) that declares the
         * browser tool family. The model is served the family's tool with any members disabled via
         * ``configs`` removed from its schema.
         */
        @JvmStatic
        fun ofBrowserToolset20260801(browserToolset20260801: BrowserToolset20260801) =
            ToolUnion(browserToolset20260801 = browserToolset20260801)

        @JvmStatic
        fun ofMemoryTool20250818(memoryTool20250818: MemoryTool20250818) =
            ToolUnion(memoryTool20250818 = memoryTool20250818)

        /**
         * The computer toolset: a single ``tools[]`` entry (carrying no ``name``) that declares the
         * computer tool family. The model is served the family's tool with any members disabled via
         * ``configs`` removed from its schema. Every member is enabled by default, zoom included.
         * The single-tool options ``display_number`` and ``enable_zoom`` are not fields of a
         * toolset entry — it carries only ``type``, ``configs``, and ``cache_control``; zoom is
         * controlled via ``configs.zoom.enabled``.
         */
        @JvmStatic
        fun ofComputerToolset20260801(computerToolset20260801: ComputerToolset20260801) =
            ToolUnion(computerToolset20260801 = computerToolset20260801)

        @JvmStatic
        fun ofTextEditor20250124(textEditor20250124: ToolTextEditor20250124) =
            ToolUnion(textEditor20250124 = textEditor20250124)

        @JvmStatic
        fun ofTextEditor20250429(textEditor20250429: ToolTextEditor20250429) =
            ToolUnion(textEditor20250429 = textEditor20250429)

        @JvmStatic
        fun ofTextEditor20250728(textEditor20250728: ToolTextEditor20250728) =
            ToolUnion(textEditor20250728 = textEditor20250728)

        @JvmStatic
        fun ofWebSearchTool20250305(webSearchTool20250305: WebSearchTool20250305) =
            ToolUnion(webSearchTool20250305 = webSearchTool20250305)

        @JvmStatic
        fun ofWebFetchTool20250910(webFetchTool20250910: WebFetchTool20250910) =
            ToolUnion(webFetchTool20250910 = webFetchTool20250910)

        @JvmStatic
        fun ofWebSearchTool20260209(webSearchTool20260209: WebSearchTool20260209) =
            ToolUnion(webSearchTool20260209 = webSearchTool20260209)

        @JvmStatic
        fun ofWebFetchTool20260209(webFetchTool20260209: WebFetchTool20260209) =
            ToolUnion(webFetchTool20260209 = webFetchTool20260209)

        /** Web fetch tool with use_cache parameter for bypassing cached content. */
        @JvmStatic
        fun ofWebFetchTool20260309(webFetchTool20260309: WebFetchTool20260309) =
            ToolUnion(webFetchTool20260309 = webFetchTool20260309)

        @JvmStatic
        fun ofWebSearchTool20260318(webSearchTool20260318: WebSearchTool20260318) =
            ToolUnion(webSearchTool20260318 = webSearchTool20260318)

        @JvmStatic
        fun ofWebFetchTool20260318(webFetchTool20260318: WebFetchTool20260318) =
            ToolUnion(webFetchTool20260318 = webFetchTool20260318)

        @JvmStatic
        fun ofSearchToolBm25_20251119(searchToolBm25_20251119: ToolSearchToolBm25_20251119) =
            ToolUnion(searchToolBm25_20251119 = searchToolBm25_20251119)

        /**
         * Returns an immutable instance of [ToolUnion] whose [ofSearchToolBm25_20251119] variant is
         * built from the given required [type].
         */
        @JvmStatic
        fun ofSearchToolBm25_20251119(type: ToolSearchToolBm25_20251119.Type) =
            ofSearchToolBm25_20251119(ToolSearchToolBm25_20251119.of(type))

        @JvmStatic
        fun ofSearchToolRegex20251119(searchToolRegex20251119: ToolSearchToolRegex20251119) =
            ToolUnion(searchToolRegex20251119 = searchToolRegex20251119)

        /**
         * Returns an immutable instance of [ToolUnion] whose [ofSearchToolRegex20251119] variant is
         * built from the given required [type].
         */
        @JvmStatic
        fun ofSearchToolRegex20251119(type: ToolSearchToolRegex20251119.Type) =
            ofSearchToolRegex20251119(ToolSearchToolRegex20251119.of(type))

        /**
         * The tool that the model calls when it has nothing to do until a running tool call has a
         * result.
         *
         * Declare it from the first request of a conversation, so that `tools` does not change
         * midway. A request must declare it once `messages` holds a `tool_result` whose `status` is
         * `running`, or a later result for the same call.
         *
         * The API does not wait. After a `wait` call, send your next request when a result is
         * ready, or when any `timeout_seconds` in the `wait` call's input or your
         * `max_wait_seconds` has passed. In that request, answer the `wait` call with a
         * `tool_result` of its own, and send each ready result as a `tool_result` with the
         * `tool_use_id` of the call that it belongs to.
         */
        @JvmStatic
        fun ofWaitTool20261101(waitTool20261101: WaitTool20261101) =
            ToolUnion(waitTool20261101 = waitTool20261101)
    }

    /** An interface that defines how to map each variant of [ToolUnion] to a value of type [T]. */
    interface Visitor<out T> {

        fun visitTool(tool: Tool): T

        fun visitBash20250124(bash20250124: ToolBash20250124): T

        fun visitCodeExecutionTool20250522(codeExecutionTool20250522: CodeExecutionTool20250522): T

        fun visitCodeExecutionTool20250825(codeExecutionTool20250825: CodeExecutionTool20250825): T

        /**
         * A `tools` entry for the code execution tool, version `code_execution_20260120`. It adds
         * REPL state persistence to version `code_execution_20250825`.
         *
         * REPL state persistence applies with programmatic tool calling. With it, the Python
         * interpreter state, such as variable bindings, persists across requests that reuse the
         * container.
         *
         * See the
         * [code execution tool guide](https://platform.claude.com/docs/en/agents-and-tools/tool-use/code-execution-tool#tool-versions)
         * to learn what each tool version adds.
         */
        fun visitCodeExecutionTool20260120(codeExecutionTool20260120: CodeExecutionTool20260120): T

        /** Code execution tool with REPL state persistence. */
        fun visitCodeExecutionTool20260521(codeExecutionTool20260521: CodeExecutionTool20260521): T

        /**
         * The browser toolset: a single ``tools[]`` entry (carrying no ``name``) that declares the
         * browser tool family. The model is served the family's tool with any members disabled via
         * ``configs`` removed from its schema.
         */
        fun visitBrowserToolset20260801(browserToolset20260801: BrowserToolset20260801): T

        fun visitMemoryTool20250818(memoryTool20250818: MemoryTool20250818): T

        /**
         * The computer toolset: a single ``tools[]`` entry (carrying no ``name``) that declares the
         * computer tool family. The model is served the family's tool with any members disabled via
         * ``configs`` removed from its schema. Every member is enabled by default, zoom included.
         * The single-tool options ``display_number`` and ``enable_zoom`` are not fields of a
         * toolset entry — it carries only ``type``, ``configs``, and ``cache_control``; zoom is
         * controlled via ``configs.zoom.enabled``.
         */
        fun visitComputerToolset20260801(computerToolset20260801: ComputerToolset20260801): T

        fun visitTextEditor20250124(textEditor20250124: ToolTextEditor20250124): T

        fun visitTextEditor20250429(textEditor20250429: ToolTextEditor20250429): T

        fun visitTextEditor20250728(textEditor20250728: ToolTextEditor20250728): T

        fun visitWebSearchTool20250305(webSearchTool20250305: WebSearchTool20250305): T

        fun visitWebFetchTool20250910(webFetchTool20250910: WebFetchTool20250910): T

        fun visitWebSearchTool20260209(webSearchTool20260209: WebSearchTool20260209): T

        fun visitWebFetchTool20260209(webFetchTool20260209: WebFetchTool20260209): T

        /** Web fetch tool with use_cache parameter for bypassing cached content. */
        fun visitWebFetchTool20260309(webFetchTool20260309: WebFetchTool20260309): T

        fun visitWebSearchTool20260318(webSearchTool20260318: WebSearchTool20260318): T

        fun visitWebFetchTool20260318(webFetchTool20260318: WebFetchTool20260318): T

        fun visitSearchToolBm25_20251119(searchToolBm25_20251119: ToolSearchToolBm25_20251119): T

        fun visitSearchToolRegex20251119(searchToolRegex20251119: ToolSearchToolRegex20251119): T

        /**
         * The tool that the model calls when it has nothing to do until a running tool call has a
         * result.
         *
         * Declare it from the first request of a conversation, so that `tools` does not change
         * midway. A request must declare it once `messages` holds a `tool_result` whose `status` is
         * `running`, or a later result for the same call.
         *
         * The API does not wait. After a `wait` call, send your next request when a result is
         * ready, or when any `timeout_seconds` in the `wait` call's input or your
         * `max_wait_seconds` has passed. In that request, answer the `wait` call with a
         * `tool_result` of its own, and send each ready result as a `tool_result` with the
         * `tool_use_id` of the call that it belongs to.
         */
        fun visitWaitTool20261101(waitTool20261101: WaitTool20261101): T

        /**
         * Maps an unknown variant of [ToolUnion] to a value of type [T].
         *
         * An instance of [ToolUnion] can contain an unknown variant if it was deserialized from
         * data that doesn't match any known variant. For example, if the SDK is on an older version
         * than the API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown ToolUnion: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<ToolUnion>(ToolUnion::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ToolUnion {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<Tool>())?.let {
                            ToolUnion(tool = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ToolBash20250124>())?.let {
                            ToolUnion(bash20250124 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<CodeExecutionTool20250522>())?.let {
                            ToolUnion(codeExecutionTool20250522 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<CodeExecutionTool20250825>())?.let {
                            ToolUnion(codeExecutionTool20250825 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<CodeExecutionTool20260120>())?.let {
                            ToolUnion(codeExecutionTool20260120 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<CodeExecutionTool20260521>())?.let {
                            ToolUnion(codeExecutionTool20260521 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<BrowserToolset20260801>())?.let {
                            ToolUnion(browserToolset20260801 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<MemoryTool20250818>())?.let {
                            ToolUnion(memoryTool20250818 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ComputerToolset20260801>())?.let {
                            ToolUnion(computerToolset20260801 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ToolTextEditor20250124>())?.let {
                            ToolUnion(textEditor20250124 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ToolTextEditor20250429>())?.let {
                            ToolUnion(textEditor20250429 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ToolTextEditor20250728>())?.let {
                            ToolUnion(textEditor20250728 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<WebSearchTool20250305>())?.let {
                            ToolUnion(webSearchTool20250305 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<WebFetchTool20250910>())?.let {
                            ToolUnion(webFetchTool20250910 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<WebSearchTool20260209>())?.let {
                            ToolUnion(webSearchTool20260209 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<WebFetchTool20260209>())?.let {
                            ToolUnion(webFetchTool20260209 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<WebFetchTool20260309>())?.let {
                            ToolUnion(webFetchTool20260309 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<WebSearchTool20260318>())?.let {
                            ToolUnion(webSearchTool20260318 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<WebFetchTool20260318>())?.let {
                            ToolUnion(webFetchTool20260318 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ToolSearchToolBm25_20251119>())?.let {
                            ToolUnion(searchToolBm25_20251119 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ToolSearchToolRegex20251119>())?.let {
                            ToolUnion(searchToolRegex20251119 = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<WaitTool20261101>())?.let {
                            ToolUnion(waitTool20261101 = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> ToolUnion(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer : BaseSerializer<ToolUnion>(ToolUnion::class) {

        override fun serialize(
            value: ToolUnion,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.tool != null -> generator.writeObject(value.tool)
                value.bash20250124 != null -> generator.writeObject(value.bash20250124)
                value.codeExecutionTool20250522 != null ->
                    generator.writeObject(value.codeExecutionTool20250522)
                value.codeExecutionTool20250825 != null ->
                    generator.writeObject(value.codeExecutionTool20250825)
                value.codeExecutionTool20260120 != null ->
                    generator.writeObject(value.codeExecutionTool20260120)
                value.codeExecutionTool20260521 != null ->
                    generator.writeObject(value.codeExecutionTool20260521)
                value.browserToolset20260801 != null ->
                    generator.writeObject(value.browserToolset20260801)
                value.memoryTool20250818 != null -> generator.writeObject(value.memoryTool20250818)
                value.computerToolset20260801 != null ->
                    generator.writeObject(value.computerToolset20260801)
                value.textEditor20250124 != null -> generator.writeObject(value.textEditor20250124)
                value.textEditor20250429 != null -> generator.writeObject(value.textEditor20250429)
                value.textEditor20250728 != null -> generator.writeObject(value.textEditor20250728)
                value.webSearchTool20250305 != null ->
                    generator.writeObject(value.webSearchTool20250305)
                value.webFetchTool20250910 != null ->
                    generator.writeObject(value.webFetchTool20250910)
                value.webSearchTool20260209 != null ->
                    generator.writeObject(value.webSearchTool20260209)
                value.webFetchTool20260209 != null ->
                    generator.writeObject(value.webFetchTool20260209)
                value.webFetchTool20260309 != null ->
                    generator.writeObject(value.webFetchTool20260309)
                value.webSearchTool20260318 != null ->
                    generator.writeObject(value.webSearchTool20260318)
                value.webFetchTool20260318 != null ->
                    generator.writeObject(value.webFetchTool20260318)
                value.searchToolBm25_20251119 != null ->
                    generator.writeObject(value.searchToolBm25_20251119)
                value.searchToolRegex20251119 != null ->
                    generator.writeObject(value.searchToolRegex20251119)
                value.waitTool20261101 != null -> generator.writeObject(value.waitTool20261101)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ToolUnion")
            }
        }
    }
}

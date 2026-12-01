package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A link that the MCP server asks the person to open. The MCP server writes both the link and the
 * message, and the service checks the form of the link and its host, not the page that it leads to.
 * Every AWS account shares that host, so the host does not show who made the link or where it
 * leads. Treat the link and the message as untrusted content from the MCP server. Show the person
 * the whole link and which MCP server asks (`mcp_server_name` on the `agent.mcp_elicitation`
 * event). Do not fetch or open the link until the person chooses to. Open it in a browser view that
 * neither your application nor a model can read.
 */
class BetaManagedAgentsBedrockMcpElicitationUrlRequest
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val message: JsonField<String>,
    private val type: JsonValue,
    private val url: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
    ) : this(message, type, url, mutableMapOf())

    /**
     * Plain text from the MCP server, at most 10,000 characters. Empty when the MCP server gave
     * none. The service takes the link out of this text: a word that holds the link's host reads
     * `[link removed]`, and the whole text reads `[link removed]` when another word holds a part of
     * the link that can be secret. Show it as plain text. Do not turn any address in it into a
     * clickable link.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun message(): String = message.getRequired("message")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("url")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * The link, an `https` address of at most 8,192 bytes on the host
     * `bedrock-agentcore.{region}.amazonaws.com`, where `{region}` is the AWS Region in the
     * gateway's `gateway_arn`, with no port, user name or password. Only the person who created the
     * session can read it. Every other caller gets null: to get the link, your application must
     * read this event while signed in as that person.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun url(): Optional<String> = url.getOptional("url")

    /**
     * Returns the raw JSON value of [message].
     *
     * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [BetaManagedAgentsBedrockMcpElicitationUrlRequest].
         *
         * The following fields are required:
         * ```java
         * .message()
         * .url()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockMcpElicitationUrlRequest]. */
    class Builder internal constructor() {

        private var message: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("url")
        private var url: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockMcpElicitationUrlRequest:
                BetaManagedAgentsBedrockMcpElicitationUrlRequest
        ) = apply {
            message = betaManagedAgentsBedrockMcpElicitationUrlRequest.message
            type = betaManagedAgentsBedrockMcpElicitationUrlRequest.type
            url = betaManagedAgentsBedrockMcpElicitationUrlRequest.url
            additionalProperties =
                betaManagedAgentsBedrockMcpElicitationUrlRequest.additionalProperties.toMutableMap()
        }

        /**
         * Plain text from the MCP server, at most 10,000 characters. Empty when the MCP server gave
         * none. The service takes the link out of this text: a word that holds the link's host
         * reads `[link removed]`, and the whole text reads `[link removed]` when another word holds
         * a part of the link that can be secret. Show it as plain text. Do not turn any address in
         * it into a clickable link.
         */
        fun message(message: String) = message(JsonField.of(message))

        /**
         * Sets [Builder.message] to an arbitrary JSON value.
         *
         * You should usually call [Builder.message] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun message(message: JsonField<String>) = apply { this.message = message }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("url")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * The link, an `https` address of at most 8,192 bytes on the host
         * `bedrock-agentcore.{region}.amazonaws.com`, where `{region}` is the AWS Region in the
         * gateway's `gateway_arn`, with no port, user name or password. Only the person who created
         * the session can read it. Every other caller gets null: to get the link, your application
         * must read this event while signed in as that person.
         */
        fun url(url: String?) = url(JsonField.ofNullable(url))

        /** Alias for calling [Builder.url] with `url.orElse(null)`. */
        fun url(url: Optional<String>) = url(url.getOrNull())

        /**
         * Sets [Builder.url] to an arbitrary JSON value.
         *
         * You should usually call [Builder.url] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun url(url: JsonField<String>) = apply { this.url = url }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockMcpElicitationUrlRequest].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .message()
         * .url()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockMcpElicitationUrlRequest =
            BetaManagedAgentsBedrockMcpElicitationUrlRequest(
                checkRequired("message", message),
                type,
                checkRequired("url", url),
                additionalProperties.toMutableMap(),
            )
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
    fun validate(): BetaManagedAgentsBedrockMcpElicitationUrlRequest = apply {
        if (validated) {
            return@apply
        }

        message()
        _type().let {
            if (it != JsonValue.from("url")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        url()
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
        (if (message.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("url")) 1 else 0 } +
            (if (url.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockMcpElicitationUrlRequest &&
            message == other.message &&
            type == other.type &&
            url == other.url &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(message, type, url, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockMcpElicitationUrlRequest{message=$message, type=$type, url=$url, additionalProperties=$additionalProperties}"
}

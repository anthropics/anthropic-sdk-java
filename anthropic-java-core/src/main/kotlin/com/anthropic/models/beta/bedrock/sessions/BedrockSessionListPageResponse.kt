package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Paginated list of sessions. */
class BedrockSessionListPageResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<BetaManagedAgentsBedrockSessionListItem>>,
    private val nextPage: JsonField<String>,
    private val prevPage: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data")
        @ExcludeMissing
        data: JsonField<List<BetaManagedAgentsBedrockSessionListItem>> = JsonMissing.of(),
        @JsonProperty("next_page") @ExcludeMissing nextPage: JsonField<String> = JsonMissing.of(),
        @JsonProperty("prev_page") @ExcludeMissing prevPage: JsonField<String> = JsonMissing.of(),
    ) : this(data, nextPage, prevPage, mutableMapOf())

    /**
     * List of sessions.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<BetaManagedAgentsBedrockSessionListItem> = data.getRequired("data")

    /**
     * Opaque cursor for the next page. Null or omitted when there are no more results.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nextPage(): Optional<String> = nextPage.getOptional("next_page")

    /**
     * Opaque cursor for the previous page. Null or omitted on the first page. Pass as the `page`
     * parameter to navigate backward.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun prevPage(): Optional<String> = prevPage.getOptional("prev_page")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data")
    @ExcludeMissing
    fun _data(): JsonField<List<BetaManagedAgentsBedrockSessionListItem>> = data

    /**
     * Returns the raw JSON value of [nextPage].
     *
     * Unlike [nextPage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_page") @ExcludeMissing fun _nextPage(): JsonField<String> = nextPage

    /**
     * Returns the raw JSON value of [prevPage].
     *
     * Unlike [prevPage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("prev_page") @ExcludeMissing fun _prevPage(): JsonField<String> = prevPage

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
         * [BedrockSessionListPageResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BedrockSessionListPageResponse] with the required
         * [data] set to the given value.
         */
        @JvmStatic
        fun of(data: List<BetaManagedAgentsBedrockSessionListItem>) = builder().data(data).build()
    }

    /** A builder for [BedrockSessionListPageResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<BetaManagedAgentsBedrockSessionListItem>>? = null
        private var nextPage: JsonField<String> = JsonMissing.of()
        private var prevPage: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(bedrockSessionListPageResponse: BedrockSessionListPageResponse) = apply {
            data =
                bedrockSessionListPageResponse.data
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            nextPage = bedrockSessionListPageResponse.nextPage
            prevPage = bedrockSessionListPageResponse.prevPage
            additionalProperties =
                bedrockSessionListPageResponse.additionalProperties.toMutableMap()
        }

        /** List of sessions. */
        fun data(data: List<BetaManagedAgentsBedrockSessionListItem>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed
         * `List<BetaManagedAgentsBedrockSessionListItem>` value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<BetaManagedAgentsBedrockSessionListItem>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockSessionListItem] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: BetaManagedAgentsBedrockSessionListItem) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        /** Opaque cursor for the next page. Null or omitted when there are no more results. */
        fun nextPage(nextPage: String?) = nextPage(JsonField.ofNullable(nextPage))

        /** Alias for calling [Builder.nextPage] with `nextPage.orElse(null)`. */
        fun nextPage(nextPage: Optional<String>) = nextPage(nextPage.getOrNull())

        /**
         * Sets [Builder.nextPage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nextPage] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun nextPage(nextPage: JsonField<String>) = apply { this.nextPage = nextPage }

        /**
         * Opaque cursor for the previous page. Null or omitted on the first page. Pass as the
         * `page` parameter to navigate backward.
         */
        fun prevPage(prevPage: String?) = prevPage(JsonField.ofNullable(prevPage))

        /** Alias for calling [Builder.prevPage] with `prevPage.orElse(null)`. */
        fun prevPage(prevPage: Optional<String>) = prevPage(prevPage.getOrNull())

        /**
         * Sets [Builder.prevPage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prevPage] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun prevPage(prevPage: JsonField<String>) = apply { this.prevPage = prevPage }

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
         * Returns an immutable instance of [BedrockSessionListPageResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BedrockSessionListPageResponse =
            BedrockSessionListPageResponse(
                checkRequired("data", data).map { it.toImmutable() },
                nextPage,
                prevPage,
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
    fun validate(): BedrockSessionListPageResponse = apply {
        if (validated) {
            return@apply
        }

        data().forEach { it.validate() }
        nextPage()
        prevPage()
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (nextPage.asKnown().isPresent) 1 else 0) +
            (if (prevPage.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockSessionListPageResponse &&
            data == other.data &&
            nextPage == other.nextPage &&
            prevPage == other.prevPage &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(data, nextPage, prevPage, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BedrockSessionListPageResponse{data=$data, nextPage=$nextPage, prevPage=$prevPage, additionalProperties=$additionalProperties}"
}

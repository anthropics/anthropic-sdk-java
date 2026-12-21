package com.anthropic.models.beta.organization.claudetag.bundles.credentials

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
import kotlin.jvm.optionals.getOrNull

/** Send fixed headers. Each replaces a header of the same name that the session sent. */
class BetaClaudeTagBundleCredentialBearerAuthParam
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val headers: JsonField<List<BetaClaudeTagBundleCredentialHeaderParam>>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("headers")
        @ExcludeMissing
        headers: JsonField<List<BetaClaudeTagBundleCredentialHeaderParam>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(headers, type, mutableMapOf())

    /**
     * The headers to send, 1 to 16.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun headers(): List<BetaClaudeTagBundleCredentialHeaderParam> = headers.getRequired("headers")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("bearer")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [headers].
     *
     * Unlike [headers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("headers")
    @ExcludeMissing
    fun _headers(): JsonField<List<BetaClaudeTagBundleCredentialHeaderParam>> = headers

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
         * [BetaClaudeTagBundleCredentialBearerAuthParam].
         *
         * The following fields are required:
         * ```java
         * .headers()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaClaudeTagBundleCredentialBearerAuthParam] with the
         * required [headers] set to the given value.
         */
        @JvmStatic
        fun of(headers: List<BetaClaudeTagBundleCredentialHeaderParam>) =
            builder().headers(headers).build()
    }

    /** A builder for [BetaClaudeTagBundleCredentialBearerAuthParam]. */
    class Builder internal constructor() {

        private var headers: JsonField<MutableList<BetaClaudeTagBundleCredentialHeaderParam>>? =
            null
        private var type: JsonValue = JsonValue.from("bearer")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaClaudeTagBundleCredentialBearerAuthParam:
                BetaClaudeTagBundleCredentialBearerAuthParam
        ) = apply {
            headers =
                betaClaudeTagBundleCredentialBearerAuthParam.headers
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            type = betaClaudeTagBundleCredentialBearerAuthParam.type
            additionalProperties =
                betaClaudeTagBundleCredentialBearerAuthParam.additionalProperties.toMutableMap()
        }

        /** The headers to send, 1 to 16. */
        fun headers(headers: List<BetaClaudeTagBundleCredentialHeaderParam>) =
            headers(JsonField.of(headers))

        /**
         * Sets [Builder.headers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.headers] with a well-typed
         * `List<BetaClaudeTagBundleCredentialHeaderParam>` value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun headers(headers: JsonField<List<BetaClaudeTagBundleCredentialHeaderParam>>) = apply {
            this.headers = headers.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaClaudeTagBundleCredentialHeaderParam] to [headers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addHeader(header: BetaClaudeTagBundleCredentialHeaderParam) = apply {
            headers =
                (headers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("headers", it).add(header)
                }
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("bearer")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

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
         * Returns an immutable instance of [BetaClaudeTagBundleCredentialBearerAuthParam].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .headers()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagBundleCredentialBearerAuthParam =
            BetaClaudeTagBundleCredentialBearerAuthParam(
                checkRequired("headers", headers).map { it.toImmutable() },
                type,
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
    fun validate(): BetaClaudeTagBundleCredentialBearerAuthParam = apply {
        if (validated) {
            return@apply
        }

        headers().forEach { it.validate() }
        _type().let {
            if (it != JsonValue.from("bearer")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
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
        (headers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            type.let { if (it == JsonValue.from("bearer")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleCredentialBearerAuthParam &&
            headers == other.headers &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(headers, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagBundleCredentialBearerAuthParam{headers=$headers, type=$type, additionalProperties=$additionalProperties}"
}

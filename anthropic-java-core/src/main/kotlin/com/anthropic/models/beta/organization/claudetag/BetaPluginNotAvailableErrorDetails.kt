package com.anthropic.models.beta.organization.claudetag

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

/** The update adds a Plugin that is not available to the organization. */
class BetaPluginNotAvailableErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val errorCode: JsonValue,
    private val pluginIds: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
        @JsonProperty("plugin_ids")
        @ExcludeMissing
        pluginIds: JsonField<List<String>> = JsonMissing.of(),
    ) : this(errorCode, pluginIds, mutableMapOf())

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("plugin_not_available")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * Each identifier of the request that names no Plugin available to the organization, in the
     * order sent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun pluginIds(): List<String> = pluginIds.getRequired("plugin_ids")

    /**
     * Returns the raw JSON value of [pluginIds].
     *
     * Unlike [pluginIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("plugin_ids")
    @ExcludeMissing
    fun _pluginIds(): JsonField<List<String>> = pluginIds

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
         * [BetaPluginNotAvailableErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .pluginIds()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaPluginNotAvailableErrorDetails] with the required
         * [pluginIds] set to the given value.
         */
        @JvmStatic fun of(pluginIds: List<String>) = builder().pluginIds(pluginIds).build()
    }

    /** A builder for [BetaPluginNotAvailableErrorDetails]. */
    class Builder internal constructor() {

        private var errorCode: JsonValue = JsonValue.from("plugin_not_available")
        private var pluginIds: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaPluginNotAvailableErrorDetails: BetaPluginNotAvailableErrorDetails) =
            apply {
                errorCode = betaPluginNotAvailableErrorDetails.errorCode
                pluginIds =
                    betaPluginNotAvailableErrorDetails.pluginIds
                        .map { it.toMutableList() }
                        .takeUnless { it.isMissing() }
                additionalProperties =
                    betaPluginNotAvailableErrorDetails.additionalProperties.toMutableMap()
            }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("plugin_not_available")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

        /**
         * Each identifier of the request that names no Plugin available to the organization, in the
         * order sent.
         */
        fun pluginIds(pluginIds: List<String>) = pluginIds(JsonField.of(pluginIds))

        /**
         * Sets [Builder.pluginIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pluginIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun pluginIds(pluginIds: JsonField<List<String>>) = apply {
            this.pluginIds = pluginIds.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [pluginIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPluginId(pluginId: String) = apply {
            pluginIds =
                (pluginIds ?: JsonField.of(mutableListOf())).also {
                    checkKnown("pluginIds", it).add(pluginId)
                }
        }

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
         * Returns an immutable instance of [BetaPluginNotAvailableErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .pluginIds()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaPluginNotAvailableErrorDetails =
            BetaPluginNotAvailableErrorDetails(
                errorCode,
                checkRequired("pluginIds", pluginIds).map { it.toImmutable() },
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
    fun validate(): BetaPluginNotAvailableErrorDetails = apply {
        if (validated) {
            return@apply
        }

        _errorCode().let {
            if (it != JsonValue.from("plugin_not_available")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
            }
        }
        pluginIds()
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
        errorCode.let { if (it == JsonValue.from("plugin_not_available")) 1 else 0 } +
            (pluginIds.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaPluginNotAvailableErrorDetails &&
            errorCode == other.errorCode &&
            pluginIds == other.pluginIds &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(errorCode, pluginIds, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaPluginNotAvailableErrorDetails{errorCode=$errorCode, pluginIds=$pluginIds, additionalProperties=$additionalProperties}"
}

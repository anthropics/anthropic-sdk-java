package com.anthropic.models.beta.organization.claudetag.bundles.plugins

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

/** The Plugins a Bundle holds, which load in the sessions that can use the Bundle. */
class BetaClaudeTagBundlePlugins
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val bundleId: JsonField<String>,
    private val pluginIds: JsonField<List<String>>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("bundle_id") @ExcludeMissing bundleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("plugin_ids")
        @ExcludeMissing
        pluginIds: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(bundleId, pluginIds, type, mutableMapOf())

    /**
     * The Bundle's identifier. Starts with `capp_`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bundleId(): String = bundleId.getRequired("bundle_id")

    /**
     * The Plugins' identifiers, in the order the Bundle holds them. Each starts with `plugin_`,
     * except that an entry added in claude.ai can have another form. Empty when it holds none.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun pluginIds(): List<String> = pluginIds.getRequired("plugin_ids")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("bundle_plugins")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [bundleId].
     *
     * Unlike [bundleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bundle_id") @ExcludeMissing fun _bundleId(): JsonField<String> = bundleId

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
         * Returns a mutable builder for constructing an instance of [BetaClaudeTagBundlePlugins].
         *
         * The following fields are required:
         * ```java
         * .bundleId()
         * .pluginIds()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaClaudeTagBundlePlugins]. */
    class Builder internal constructor() {

        private var bundleId: JsonField<String>? = null
        private var pluginIds: JsonField<MutableList<String>>? = null
        private var type: JsonValue = JsonValue.from("bundle_plugins")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaClaudeTagBundlePlugins: BetaClaudeTagBundlePlugins) = apply {
            bundleId = betaClaudeTagBundlePlugins.bundleId
            pluginIds =
                betaClaudeTagBundlePlugins.pluginIds
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            type = betaClaudeTagBundlePlugins.type
            additionalProperties = betaClaudeTagBundlePlugins.additionalProperties.toMutableMap()
        }

        /** The Bundle's identifier. Starts with `capp_`. */
        fun bundleId(bundleId: String) = bundleId(JsonField.of(bundleId))

        /**
         * Sets [Builder.bundleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bundleId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bundleId(bundleId: JsonField<String>) = apply { this.bundleId = bundleId }

        /**
         * The Plugins' identifiers, in the order the Bundle holds them. Each starts with `plugin_`,
         * except that an entry added in claude.ai can have another form. Empty when it holds none.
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

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("bundle_plugins")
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
         * Returns an immutable instance of [BetaClaudeTagBundlePlugins].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .bundleId()
         * .pluginIds()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagBundlePlugins =
            BetaClaudeTagBundlePlugins(
                checkRequired("bundleId", bundleId),
                checkRequired("pluginIds", pluginIds).map { it.toImmutable() },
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
    fun validate(): BetaClaudeTagBundlePlugins = apply {
        if (validated) {
            return@apply
        }

        bundleId()
        pluginIds()
        _type().let {
            if (it != JsonValue.from("bundle_plugins")) {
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
        (if (bundleId.asKnown().isPresent) 1 else 0) +
            (pluginIds.asKnown().getOrNull()?.size ?: 0) +
            type.let { if (it == JsonValue.from("bundle_plugins")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundlePlugins &&
            bundleId == other.bundleId &&
            pluginIds == other.pluginIds &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(bundleId, pluginIds, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagBundlePlugins{bundleId=$bundleId, pluginIds=$pluginIds, type=$type, additionalProperties=$additionalProperties}"
}

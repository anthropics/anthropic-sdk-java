package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.organization.plugins.PluginInstallationPreference
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Set the default installation setting of one of the organization's own plugin marketplaces. Every
 * Plugin in it without a setting of its own gets this default as its organization-wide setting,
 * including Plugins added later.
 *
 * Pass it as `default_installation_preference`. A member's personal marketplace cannot be updated
 * here (403).
 *
 * **Accepted credentials:** an Admin API key with the `write:plugins` scope.
 *
 * **Rate limit:** 60 requests per minute per organization, shared by all Plugins API requests that
 * create, change, or delete something.
 *
 * The `anthropic-beta: ce-plugins-2026-09-01` header is accepted but not required. A request
 * without it must send `anthropic-version`. The Plugins API is available to Claude Enterprise
 * organizations only. It is not available to Claude Platform (Claude Console) organizations, or to
 * organizations with HIPAA readiness enabled.
 */
class PluginMarketplaceUpdateParams
private constructor(
    private val marketplaceId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** ID of the plugin marketplace (prefixed `marketplace_`). */
    fun marketplaceId(): Optional<String> = Optional.ofNullable(marketplaceId)

    /**
     * The organization-wide installation setting every Plugin in the marketplace without one of its
     * own gets: one of `required`, `auto_install`, `available`, `not_available`. Once set it can be
     * changed but not removed.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun defaultInstallationPreference(): PluginInstallationPreference =
        body.defaultInstallationPreference()

    /**
     * Returns the raw JSON value of [defaultInstallationPreference].
     *
     * Unlike [defaultInstallationPreference], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _defaultInstallationPreference(): JsonField<PluginInstallationPreference> =
        body._defaultInstallationPreference()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [PluginMarketplaceUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .defaultInstallationPreference()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [PluginMarketplaceUpdateParams]. */
    class Builder internal constructor() {

        private var marketplaceId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(pluginMarketplaceUpdateParams: PluginMarketplaceUpdateParams) = apply {
            marketplaceId = pluginMarketplaceUpdateParams.marketplaceId
            body = pluginMarketplaceUpdateParams.body.toBuilder()
            additionalHeaders = pluginMarketplaceUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = pluginMarketplaceUpdateParams.additionalQueryParams.toBuilder()
        }

        /** ID of the plugin marketplace (prefixed `marketplace_`). */
        fun marketplaceId(marketplaceId: String?) = apply { this.marketplaceId = marketplaceId }

        /** Alias for calling [Builder.marketplaceId] with `marketplaceId.orElse(null)`. */
        fun marketplaceId(marketplaceId: Optional<String>) =
            marketplaceId(marketplaceId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [defaultInstallationPreference]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The organization-wide installation setting every Plugin in the marketplace without one of
         * its own gets: one of `required`, `auto_install`, `available`, `not_available`. Once set
         * it can be changed but not removed.
         */
        fun defaultInstallationPreference(
            defaultInstallationPreference: PluginInstallationPreference
        ) = apply { body.defaultInstallationPreference(defaultInstallationPreference) }

        /**
         * Sets [Builder.defaultInstallationPreference] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultInstallationPreference] with a well-typed
         * [PluginInstallationPreference] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun defaultInstallationPreference(
            defaultInstallationPreference: JsonField<PluginInstallationPreference>
        ) = apply { body.defaultInstallationPreference(defaultInstallationPreference) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [PluginMarketplaceUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .defaultInstallationPreference()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): PluginMarketplaceUpdateParams =
            PluginMarketplaceUpdateParams(
                marketplaceId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> marketplaceId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.plugin_marketplaces.update",
            route = "/v1/organizations/plugin_marketplaces/{marketplace_id}",
            attributes = mapOf("anthropic.organization.plugin_marketplace.id" to _pathParam(0)),
        )

    /**
     * The plugin marketplace's default installation setting: its one settable field. Once a
     * marketplace has a default it keeps one, so `null` is refused.
     */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val defaultInstallationPreference: JsonField<PluginInstallationPreference>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("default_installation_preference")
            @ExcludeMissing
            defaultInstallationPreference: JsonField<PluginInstallationPreference> =
                JsonMissing.of()
        ) : this(defaultInstallationPreference, mutableMapOf())

        /**
         * The organization-wide installation setting every Plugin in the marketplace without one of
         * its own gets: one of `required`, `auto_install`, `available`, `not_available`. Once set
         * it can be changed but not removed.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun defaultInstallationPreference(): PluginInstallationPreference =
            defaultInstallationPreference.getRequired("default_installation_preference")

        /**
         * Returns the raw JSON value of [defaultInstallationPreference].
         *
         * Unlike [defaultInstallationPreference], this method doesn't throw if the JSON field has
         * an unexpected type.
         */
        @JsonProperty("default_installation_preference")
        @ExcludeMissing
        fun _defaultInstallationPreference(): JsonField<PluginInstallationPreference> =
            defaultInstallationPreference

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .defaultInstallationPreference()
             * ```
             */
            @JvmStatic fun builder() = Builder()

            /**
             * Returns an immutable instance of [Body] with the required
             * [defaultInstallationPreference] set to the given value.
             */
            @JvmStatic
            fun of(defaultInstallationPreference: PluginInstallationPreference) =
                builder().defaultInstallationPreference(defaultInstallationPreference).build()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var defaultInstallationPreference: JsonField<PluginInstallationPreference>? =
                null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                defaultInstallationPreference = body.defaultInstallationPreference
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The organization-wide installation setting every Plugin in the marketplace without
             * one of its own gets: one of `required`, `auto_install`, `available`, `not_available`.
             * Once set it can be changed but not removed.
             */
            fun defaultInstallationPreference(
                defaultInstallationPreference: PluginInstallationPreference
            ) = defaultInstallationPreference(JsonField.of(defaultInstallationPreference))

            /**
             * Sets [Builder.defaultInstallationPreference] to an arbitrary JSON value.
             *
             * You should usually call [Builder.defaultInstallationPreference] with a well-typed
             * [PluginInstallationPreference] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun defaultInstallationPreference(
                defaultInstallationPreference: JsonField<PluginInstallationPreference>
            ) = apply { this.defaultInstallationPreference = defaultInstallationPreference }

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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .defaultInstallationPreference()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("defaultInstallationPreference", defaultInstallationPreference),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            defaultInstallationPreference().validate()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (defaultInstallationPreference.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                defaultInstallationPreference == other.defaultInstallationPreference &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(defaultInstallationPreference, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{defaultInstallationPreference=$defaultInstallationPreference, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PluginMarketplaceUpdateParams &&
            marketplaceId == other.marketplaceId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(marketplaceId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "PluginMarketplaceUpdateParams{marketplaceId=$marketplaceId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

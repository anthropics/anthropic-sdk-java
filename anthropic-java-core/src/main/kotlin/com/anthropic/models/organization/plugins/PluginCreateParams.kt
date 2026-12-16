package com.anthropic.models.organization.plugins

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.MultipartField
import com.anthropic.core.Params
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonProperty
import java.io.InputStream
import java.util.Collections
import java.util.Objects
import java.util.Optional

/**
 * Create an organization-owned Plugin and its first version by uploading the version's files.
 *
 * The upload is `multipart/form-data`: the version's files (`files`, each part sent as `files[]`),
 * with an optional `marketplace_id` and `release_notes`. The manifest's `name` becomes the Plugin's
 * `name`, and `display_name`, `description` and `manifest_version` come from the manifest too.
 *
 * `name` may contain lowercase letters (from any alphabet), digits, and hyphens, up to 64
 * characters. Uppercase letters, spaces, underscores, and other punctuation are rejected.
 *
 * The `name` must be unique within the marketplace: a name already taken returns a 409 with
 * `error_code` `plugin_name_taken` and, when a Plugin holds it, that Plugin's ID in
 * `details.plugin_id`. A Plugin going into the organization's library marketplace is also refused
 * with a 409 when one of its skills has the name of an organization skill that this API does not
 * list: `error_code` `skill_name_taken`, with that name in `details.skill_name`; rename the skill,
 * or remove the organization skill in claude.ai. A 503 with `error_code` `registration_pending`
 * means the Plugin and its version were stored (their IDs are in `details`) but are not yet usable
 * in claude.ai: do not retry the create (the retry would return `plugin_name_taken`); create a
 * version on the stored Plugin instead, which completes it.
 *
 * For a worked example, see [Create a plugin](/docs/en/manage-claude/plugins-api#create-a-plugin)
 * in the Plugins API guide.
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
class PluginCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * The version's files: one part per file, the part's filename being the file's path within the
     * Plugin (for example `skills/review-pr/SKILL.md`), or a single `.zip` or `.plugin` archive
     * holding them all. On the wire each part is named `files[]`, and a part named plain `files` is
     * not read; with cURL, `-F 'files[]=@SKILL.md;filename=skills/review-pr/SKILL.md'`. The files
     * must include the manifest, `.claude-plugin/plugin.json`.
     */
    fun files(): List<MultipartField<InputStream>> = body.files()

    /**
     * ID of the organization-owned plugin marketplace to create the Plugin in (prefixed
     * `marketplace_`). It must be a `manual` marketplace, one whose Plugins are uploaded rather
     * than synchronized from a repository. When omitted, the Plugin is created in the
     * organization's library marketplace, an organization-owned `manual` marketplace created on
     * first use.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun marketplaceId(): Optional<String> = body.marketplaceId()

    /**
     * Release notes stored with the version and shown in its version history in claude.ai; up to
     * 5,000 characters.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun releaseNotes(): Optional<String> = body.releaseNotes()

    /**
     * Returns the raw multipart value of [marketplaceId].
     *
     * Unlike [marketplaceId], this method doesn't throw if the multipart field has an unexpected
     * type.
     */
    fun _marketplaceId(): MultipartField<String> = body._marketplaceId()

    /**
     * Returns the raw multipart value of [releaseNotes].
     *
     * Unlike [releaseNotes], this method doesn't throw if the multipart field has an unexpected
     * type.
     */
    fun _releaseNotes(): MultipartField<String> = body._releaseNotes()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [PluginCreateParams].
         *
         * The following fields are required:
         * ```java
         * .files()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [PluginCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(pluginCreateParams: PluginCreateParams) = apply {
            body = pluginCreateParams.body.toBuilder()
            additionalHeaders = pluginCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = pluginCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [files]
         * - [marketplaceId]
         * - [releaseNotes]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The version's files: one part per file, the part's filename being the file's path within
         * the Plugin (for example `skills/review-pr/SKILL.md`), or a single `.zip` or `.plugin`
         * archive holding them all. On the wire each part is named `files[]`, and a part named
         * plain `files` is not read; with cURL, `-F
         * 'files[]=@SKILL.md;filename=skills/review-pr/SKILL.md'`. The files must include the
         * manifest, `.claude-plugin/plugin.json`.
         */
        fun files(files: List<MultipartField<InputStream>>) = apply { body.files(files) }

        /** Adds a single [MultipartField] to [files]. */
        fun addFile(file: MultipartField<InputStream>) = apply { body.addFile(file) }

        /**
         * ID of the organization-owned plugin marketplace to create the Plugin in (prefixed
         * `marketplace_`). It must be a `manual` marketplace, one whose Plugins are uploaded rather
         * than synchronized from a repository. When omitted, the Plugin is created in the
         * organization's library marketplace, an organization-owned `manual` marketplace created on
         * first use.
         */
        fun marketplaceId(marketplaceId: String) = apply { body.marketplaceId(marketplaceId) }

        /**
         * Sets [Builder.marketplaceId] to an arbitrary multipart value.
         *
         * You should usually call [Builder.marketplaceId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun marketplaceId(marketplaceId: MultipartField<String>) = apply {
            body.marketplaceId(marketplaceId)
        }

        /**
         * Release notes stored with the version and shown in its version history in claude.ai; up
         * to 5,000 characters.
         */
        fun releaseNotes(releaseNotes: String) = apply { body.releaseNotes(releaseNotes) }

        /**
         * Sets [Builder.releaseNotes] to an arbitrary multipart value.
         *
         * You should usually call [Builder.releaseNotes] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun releaseNotes(releaseNotes: MultipartField<String>) = apply {
            body.releaseNotes(releaseNotes)
        }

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
         * Returns an immutable instance of [PluginCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .files()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): PluginCreateParams =
            PluginCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Map<String, MultipartField<*>> =
        (mapOf(
                "files" to MultipartField.of(files()),
                "marketplace_id" to _marketplaceId(),
                "release_notes" to _releaseNotes(),
            ) + _additionalBodyProperties().mapValues { (_, value) -> MultipartField.of(value) })
            .toImmutable()

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.plugins.create",
            route = "/v1/organizations/plugins",
        )

    class Body
    private constructor(
        private val files: List<MultipartField<InputStream>>,
        private val marketplaceId: MultipartField<String>,
        private val releaseNotes: MultipartField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        /**
         * The version's files: one part per file, the part's filename being the file's path within
         * the Plugin (for example `skills/review-pr/SKILL.md`), or a single `.zip` or `.plugin`
         * archive holding them all. On the wire each part is named `files[]`, and a part named
         * plain `files` is not read; with cURL, `-F
         * 'files[]=@SKILL.md;filename=skills/review-pr/SKILL.md'`. The files must include the
         * manifest, `.claude-plugin/plugin.json`.
         */
        fun files(): List<MultipartField<InputStream>> = files

        /**
         * ID of the organization-owned plugin marketplace to create the Plugin in (prefixed
         * `marketplace_`). It must be a `manual` marketplace, one whose Plugins are uploaded rather
         * than synchronized from a repository. When omitted, the Plugin is created in the
         * organization's library marketplace, an organization-owned `manual` marketplace created on
         * first use.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun marketplaceId(): Optional<String> = marketplaceId.value.getOptional("marketplace_id")

        /**
         * Release notes stored with the version and shown in its version history in claude.ai; up
         * to 5,000 characters.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun releaseNotes(): Optional<String> = releaseNotes.value.getOptional("release_notes")

        /**
         * Returns the raw multipart value of [marketplaceId].
         *
         * Unlike [marketplaceId], this method doesn't throw if the multipart field has an
         * unexpected type.
         */
        @JsonProperty("marketplace_id")
        @ExcludeMissing
        fun _marketplaceId(): MultipartField<String> = marketplaceId

        /**
         * Returns the raw multipart value of [releaseNotes].
         *
         * Unlike [releaseNotes], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("release_notes")
        @ExcludeMissing
        fun _releaseNotes(): MultipartField<String> = releaseNotes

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
             * .files()
             * ```
             */
            @JvmStatic fun builder() = Builder()

            /**
             * Returns an immutable instance of [Body] with the required [files] set to the given
             * value.
             */
            @JvmStatic
            fun of(files: List<MultipartField<InputStream>>) = builder().files(files).build()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var files: MutableList<MultipartField<InputStream>>? = null
            private var marketplaceId: MultipartField<String> = MultipartField.of(null)
            private var releaseNotes: MultipartField<String> = MultipartField.of(null)
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                files = body.files.toMutableList()
                marketplaceId = body.marketplaceId
                releaseNotes = body.releaseNotes
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The version's files: one part per file, the part's filename being the file's path
             * within the Plugin (for example `skills/review-pr/SKILL.md`), or a single `.zip` or
             * `.plugin` archive holding them all. On the wire each part is named `files[]`, and a
             * part named plain `files` is not read; with cURL, `-F
             * 'files[]=@SKILL.md;filename=skills/review-pr/SKILL.md'`. The files must include the
             * manifest, `.claude-plugin/plugin.json`.
             */
            fun files(files: List<MultipartField<InputStream>>) = apply {
                this.files = files.toMutableList()
            }

            /** Adds a single [MultipartField] to [files]. */
            fun addFile(file: MultipartField<InputStream>) = apply {
                files = (files ?: mutableListOf()).apply { add(file) }
            }

            /**
             * ID of the organization-owned plugin marketplace to create the Plugin in (prefixed
             * `marketplace_`). It must be a `manual` marketplace, one whose Plugins are uploaded
             * rather than synchronized from a repository. When omitted, the Plugin is created in
             * the organization's library marketplace, an organization-owned `manual` marketplace
             * created on first use.
             */
            fun marketplaceId(marketplaceId: String) =
                marketplaceId(MultipartField.of(marketplaceId))

            /**
             * Sets [Builder.marketplaceId] to an arbitrary multipart value.
             *
             * You should usually call [Builder.marketplaceId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun marketplaceId(marketplaceId: MultipartField<String>) = apply {
                this.marketplaceId = marketplaceId
            }

            /**
             * Release notes stored with the version and shown in its version history in claude.ai;
             * up to 5,000 characters.
             */
            fun releaseNotes(releaseNotes: String) = releaseNotes(MultipartField.of(releaseNotes))

            /**
             * Sets [Builder.releaseNotes] to an arbitrary multipart value.
             *
             * You should usually call [Builder.releaseNotes] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun releaseNotes(releaseNotes: MultipartField<String>) = apply {
                this.releaseNotes = releaseNotes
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .files()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("files", files).toImmutable(),
                    marketplaceId,
                    releaseNotes,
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

            files()
            marketplaceId()
            releaseNotes()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                files == other.files &&
                marketplaceId == other.marketplaceId &&
                releaseNotes == other.releaseNotes &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(files, marketplaceId, releaseNotes, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{files=$files, marketplaceId=$marketplaceId, releaseNotes=$releaseNotes, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PluginCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "PluginCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

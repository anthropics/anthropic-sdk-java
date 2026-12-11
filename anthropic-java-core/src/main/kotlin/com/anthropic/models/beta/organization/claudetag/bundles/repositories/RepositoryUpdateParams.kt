package com.anthropic.models.beta.organization.claudetag.bundles.repositories

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.checkKnown
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Replace the GitHub repositories a Bundle grants Claude write access or read-only access to. A
 * list left out is unchanged, and null or an empty list clears it. To move a repository from one
 * list to the other, send both lists. An entry the list does not hold must be available to the
 * organization. Access that a read does not return is left as it is, except that adding
 * `owner&#47;*` removes access to a repository that Claude's GitHub App no longer reaches in that
 * GitHub organization. The later of two updates wins. Some Bundles are managed in claude.ai, and an
 * update of one returns 400.
 */
class RepositoryUpdateParams
private constructor(
    private val bundleId: String?,
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** The Bundle's identifier, starting with `capp_`. */
    fun bundleId(): Optional<String> = Optional.ofNullable(bundleId)

    /**
     * This endpoint is in beta: requests must send `experimental-claude-tag-2026-10-21` in this
     * header.
     */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * The whole list of repositories with read-only access. Each entry the update adds has the form
     * `owner/repo`. Order and letter case are ignored. At most 1,000 distinct entries when the
     * update adds one. Null or an empty list clears it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun readOnlyRepositories(): Optional<List<String>> = body.readOnlyRepositories()

    /**
     * The whole list, in the forms a read returns. Order and letter case are ignored. At most 1,000
     * distinct entries when the update adds one. Null or an empty list clears it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun repositories(): Optional<List<String>> = body.repositories()

    /**
     * Returns the raw JSON value of [readOnlyRepositories].
     *
     * Unlike [readOnlyRepositories], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _readOnlyRepositories(): JsonField<List<String>> = body._readOnlyRepositories()

    /**
     * Returns the raw JSON value of [repositories].
     *
     * Unlike [repositories], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _repositories(): JsonField<List<String>> = body._repositories()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): RepositoryUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [RepositoryUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RepositoryUpdateParams]. */
    class Builder internal constructor() {

        private var bundleId: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(repositoryUpdateParams: RepositoryUpdateParams) = apply {
            bundleId = repositoryUpdateParams.bundleId
            betas = repositoryUpdateParams.betas?.toMutableList()
            body = repositoryUpdateParams.body.toBuilder()
            additionalHeaders = repositoryUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = repositoryUpdateParams.additionalQueryParams.toBuilder()
        }

        /** The Bundle's identifier, starting with `capp_`. */
        fun bundleId(bundleId: String?) = apply { this.bundleId = bundleId }

        /** Alias for calling [Builder.bundleId] with `bundleId.orElse(null)`. */
        fun bundleId(bundleId: Optional<String>) = bundleId(bundleId.getOrNull())

        /**
         * This endpoint is in beta: requests must send `experimental-claude-tag-2026-10-21` in this
         * header.
         */
        fun betas(betas: List<AnthropicBeta>?) = apply { this.betas = betas?.toMutableList() }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<AnthropicBeta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [AnthropicBeta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: AnthropicBeta) = apply {
            betas = (betas ?: mutableListOf()).apply { add(beta) }
        }

        /**
         * Sets [addBeta] to an arbitrary [String].
         *
         * You should usually call [addBeta] with a well-typed [AnthropicBeta] constant instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun addBeta(value: String) = addBeta(AnthropicBeta.of(value))

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [readOnlyRepositories]
         * - [repositories]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The whole list of repositories with read-only access. Each entry the update adds has the
         * form `owner/repo`. Order and letter case are ignored. At most 1,000 distinct entries when
         * the update adds one. Null or an empty list clears it.
         */
        fun readOnlyRepositories(readOnlyRepositories: List<String>?) = apply {
            body.readOnlyRepositories(readOnlyRepositories)
        }

        /**
         * Alias for calling [Builder.readOnlyRepositories] with
         * `readOnlyRepositories.orElse(null)`.
         */
        fun readOnlyRepositories(readOnlyRepositories: Optional<List<String>>) =
            readOnlyRepositories(readOnlyRepositories.getOrNull())

        /**
         * Sets [Builder.readOnlyRepositories] to an arbitrary JSON value.
         *
         * You should usually call [Builder.readOnlyRepositories] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun readOnlyRepositories(readOnlyRepositories: JsonField<List<String>>) = apply {
            body.readOnlyRepositories(readOnlyRepositories)
        }

        /**
         * Adds a single [String] to [readOnlyRepositories].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addReadOnlyRepository(readOnlyRepository: String) = apply {
            body.addReadOnlyRepository(readOnlyRepository)
        }

        /**
         * The whole list, in the forms a read returns. Order and letter case are ignored. At most
         * 1,000 distinct entries when the update adds one. Null or an empty list clears it.
         */
        fun repositories(repositories: List<String>?) = apply { body.repositories(repositories) }

        /** Alias for calling [Builder.repositories] with `repositories.orElse(null)`. */
        fun repositories(repositories: Optional<List<String>>) =
            repositories(repositories.getOrNull())

        /**
         * Sets [Builder.repositories] to an arbitrary JSON value.
         *
         * You should usually call [Builder.repositories] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun repositories(repositories: JsonField<List<String>>) = apply {
            body.repositories(repositories)
        }

        /**
         * Adds a single [String] to [repositories].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRepository(repository: String) = apply { body.addRepository(repository) }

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
         * Returns an immutable instance of [RepositoryUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): RepositoryUpdateParams =
            RepositoryUpdateParams(
                bundleId,
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> bundleId ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("experimental-claude-tag-2026-10-21") - it) }
                                .joinToString(","),
                        )
                    }
                }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.claude_tag.bundles.repositories.update",
            route = "/v1/organizations/claude_tag/bundles/{bundle_id}/repositories",
            attributes = mapOf("anthropic.organization.claude_tag.bundle.id" to _pathParam(0)),
        )

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val readOnlyRepositories: JsonField<List<String>>,
        private val repositories: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("read_only_repositories")
            @ExcludeMissing
            readOnlyRepositories: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("repositories")
            @ExcludeMissing
            repositories: JsonField<List<String>> = JsonMissing.of(),
        ) : this(readOnlyRepositories, repositories, mutableMapOf())

        /**
         * The whole list of repositories with read-only access. Each entry the update adds has the
         * form `owner/repo`. Order and letter case are ignored. At most 1,000 distinct entries when
         * the update adds one. Null or an empty list clears it.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun readOnlyRepositories(): Optional<List<String>> =
            readOnlyRepositories.getOptional("read_only_repositories")

        /**
         * The whole list, in the forms a read returns. Order and letter case are ignored. At most
         * 1,000 distinct entries when the update adds one. Null or an empty list clears it.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun repositories(): Optional<List<String>> = repositories.getOptional("repositories")

        /**
         * Returns the raw JSON value of [readOnlyRepositories].
         *
         * Unlike [readOnlyRepositories], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("read_only_repositories")
        @ExcludeMissing
        fun _readOnlyRepositories(): JsonField<List<String>> = readOnlyRepositories

        /**
         * Returns the raw JSON value of [repositories].
         *
         * Unlike [repositories], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("repositories")
        @ExcludeMissing
        fun _repositories(): JsonField<List<String>> = repositories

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var readOnlyRepositories: JsonField<MutableList<String>>? = null
            private var repositories: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                readOnlyRepositories =
                    body.readOnlyRepositories
                        .map { it.toMutableList() }
                        .takeUnless { it.isMissing() }
                repositories =
                    body.repositories.map { it.toMutableList() }.takeUnless { it.isMissing() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The whole list of repositories with read-only access. Each entry the update adds has
             * the form `owner/repo`. Order and letter case are ignored. At most 1,000 distinct
             * entries when the update adds one. Null or an empty list clears it.
             */
            fun readOnlyRepositories(readOnlyRepositories: List<String>?) =
                readOnlyRepositories(JsonField.ofNullable(readOnlyRepositories))

            /**
             * Alias for calling [Builder.readOnlyRepositories] with
             * `readOnlyRepositories.orElse(null)`.
             */
            fun readOnlyRepositories(readOnlyRepositories: Optional<List<String>>) =
                readOnlyRepositories(readOnlyRepositories.getOrNull())

            /**
             * Sets [Builder.readOnlyRepositories] to an arbitrary JSON value.
             *
             * You should usually call [Builder.readOnlyRepositories] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun readOnlyRepositories(readOnlyRepositories: JsonField<List<String>>) = apply {
                this.readOnlyRepositories = readOnlyRepositories.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [readOnlyRepositories].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addReadOnlyRepository(readOnlyRepository: String) = apply {
                readOnlyRepositories =
                    (readOnlyRepositories ?: JsonField.of(mutableListOf())).also {
                        checkKnown("readOnlyRepositories", it).add(readOnlyRepository)
                    }
            }

            /**
             * The whole list, in the forms a read returns. Order and letter case are ignored. At
             * most 1,000 distinct entries when the update adds one. Null or an empty list clears
             * it.
             */
            fun repositories(repositories: List<String>?) =
                repositories(JsonField.ofNullable(repositories))

            /** Alias for calling [Builder.repositories] with `repositories.orElse(null)`. */
            fun repositories(repositories: Optional<List<String>>) =
                repositories(repositories.getOrNull())

            /**
             * Sets [Builder.repositories] to an arbitrary JSON value.
             *
             * You should usually call [Builder.repositories] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun repositories(repositories: JsonField<List<String>>) = apply {
                this.repositories = repositories.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [repositories].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRepository(repository: String) = apply {
                repositories =
                    (repositories ?: JsonField.of(mutableListOf())).also {
                        checkKnown("repositories", it).add(repository)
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    (readOnlyRepositories ?: JsonMissing.of()).map { it.toImmutable() },
                    (repositories ?: JsonMissing.of()).map { it.toImmutable() },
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

            readOnlyRepositories()
            repositories()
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
            (readOnlyRepositories.asKnown().getOrNull()?.size ?: 0) +
                (repositories.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                readOnlyRepositories == other.readOnlyRepositories &&
                repositories == other.repositories &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(readOnlyRepositories, repositories, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{readOnlyRepositories=$readOnlyRepositories, repositories=$repositories, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RepositoryUpdateParams &&
            bundleId == other.bundleId &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(bundleId, betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "RepositoryUpdateParams{bundleId=$bundleId, betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

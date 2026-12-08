package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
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
 * Deny the organization's Connector Request for one directory connector: every member waiting on it
 * is denied, and with `block` the connector is also blocked, so that members can no longer ask for
 * it.
 *
 * The denial uses this key as `resolved_by` and one new `resolution_id`. Members are not emailed,
 * and claude.ai shows them the outcome. The call is also accepted as a retry while the Connector
 * Request is `denied`, and then sets the block if `block` is true and no block is set yet. While
 * the Connector Request is `approved`, the call returns a `400` with error code
 * `connector_request_approved`. Set a Connector Request Block instead if members should not be able
 * to ask for the connector again.
 *
 * Denying is done in steps that each take effect on their own. A `503` means the call may have
 * stopped part of the way: members it denied stay denied, and repeating the call finishes it. A
 * `503` with error code `block_not_recorded` means that the members were denied but the block was
 * not recorded. Repeat the call to finish.
 *
 * **Accepted credentials:** an Admin API key with the `write:connector_requests` scope.
 *
 * Every request must include the beta header `anthropic-beta: ce-connectors-2026-09-16`. A request
 * without it returns `404`, exactly as if the endpoint did not exist. The Connectors API is in beta
 * and is available to Claude Enterprise organizations only. It is not available to Claude Platform
 * (Claude Console) organizations, or to organizations with HIPAA readiness enabled.
 */
class ConnectorRequestDenyParams
private constructor(
    private val directoryConnectorId: String?,
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * ID of the connector's listing in the connector directory (prefixed `mcpd_`), the same ID as
     * `directory_connector.id` on Connector Requests and Connector Request Blocks.
     */
    fun directoryConnectorId(): Optional<String> = Optional.ofNullable(directoryConnectorId)

    /** This endpoint is in beta: requests must send `ce-connectors-2026-09-16` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Also set a Connector Request Block on the connector, so that members can no longer ask for
     * it. Defaults to `false`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun block(): Optional<Boolean> = body.block()

    /**
     * Returns the raw JSON value of [block].
     *
     * Unlike [block], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _block(): JsonField<Boolean> = body._block()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ConnectorRequestDenyParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [ConnectorRequestDenyParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ConnectorRequestDenyParams]. */
    class Builder internal constructor() {

        private var directoryConnectorId: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(connectorRequestDenyParams: ConnectorRequestDenyParams) = apply {
            directoryConnectorId = connectorRequestDenyParams.directoryConnectorId
            betas = connectorRequestDenyParams.betas?.toMutableList()
            body = connectorRequestDenyParams.body.toBuilder()
            additionalHeaders = connectorRequestDenyParams.additionalHeaders.toBuilder()
            additionalQueryParams = connectorRequestDenyParams.additionalQueryParams.toBuilder()
        }

        /**
         * ID of the connector's listing in the connector directory (prefixed `mcpd_`), the same ID
         * as `directory_connector.id` on Connector Requests and Connector Request Blocks.
         */
        fun directoryConnectorId(directoryConnectorId: String?) = apply {
            this.directoryConnectorId = directoryConnectorId
        }

        /**
         * Alias for calling [Builder.directoryConnectorId] with
         * `directoryConnectorId.orElse(null)`.
         */
        fun directoryConnectorId(directoryConnectorId: Optional<String>) =
            directoryConnectorId(directoryConnectorId.getOrNull())

        /**
         * This endpoint is in beta: requests must send `ce-connectors-2026-09-16` in this header.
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
         * - [block]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Also set a Connector Request Block on the connector, so that members can no longer ask
         * for it. Defaults to `false`.
         */
        fun block(block: Boolean) = apply { body.block(block) }

        /**
         * Sets [Builder.block] to an arbitrary JSON value.
         *
         * You should usually call [Builder.block] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun block(block: JsonField<Boolean>) = apply { body.block(block) }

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
         * Returns an immutable instance of [ConnectorRequestDenyParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ConnectorRequestDenyParams =
            ConnectorRequestDenyParams(
                directoryConnectorId,
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> directoryConnectorId ?: ""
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
                                .let { it + (listOf("ce-connectors-2026-09-16") - it) }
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
            name = "anthropic.organization.connector_requests.deny",
            route = "/v1/organizations/connector_requests/{directory_connector_id}/deny",
            attributes = mapOf("anthropic.organization.connector_request.id" to _pathParam(0)),
        )

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val block: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("block") @ExcludeMissing block: JsonField<Boolean> = JsonMissing.of()
        ) : this(block, mutableMapOf())

        /**
         * Also set a Connector Request Block on the connector, so that members can no longer ask
         * for it. Defaults to `false`.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun block(): Optional<Boolean> = block.getOptional("block")

        /**
         * Returns the raw JSON value of [block].
         *
         * Unlike [block], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("block") @ExcludeMissing fun _block(): JsonField<Boolean> = block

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

            private var block: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                block = body.block
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Also set a Connector Request Block on the connector, so that members can no longer
             * ask for it. Defaults to `false`.
             */
            fun block(block: Boolean) = block(JsonField.of(block))

            /**
             * Sets [Builder.block] to an arbitrary JSON value.
             *
             * You should usually call [Builder.block] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun block(block: JsonField<Boolean>) = apply { this.block = block }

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
            fun build(): Body = Body(block, additionalProperties.toMutableMap())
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

            block()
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
        @JvmSynthetic internal fun validity(): Int = (if (block.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                block == other.block &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(block, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{block=$block, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ConnectorRequestDenyParams &&
            directoryConnectorId == other.directoryConnectorId &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(directoryConnectorId, betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ConnectorRequestDenyParams{directoryConnectorId=$directoryConnectorId, betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

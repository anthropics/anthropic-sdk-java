package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.models.beta.AnthropicBeta
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Approve the organization's Connector Request for one directory connector: enable the connector
 * for the organization and approve every member waiting on it.
 *
 * The connector is enabled exactly as when an owner enables it in claude.ai with no options: under
 * the listing's name and URL, without managed sign-in, and with no RBAC Role assignment, so members
 * whose role grants all connectors can use it at once. Every waiting member is approved, with this
 * key as `resolved_by` and one new `resolution_id`, any Connector Request Block on the connector is
 * removed, and the returned Connector Request's `connector_id` is the enabled Connector's ID. If
 * the organization already has a Connector for the listing, nothing is created and the members are
 * approved against it.
 *
 * The call is accepted while the Connector Request is `pending` or `approved`. While it is
 * `approved` and the organization still has the Connector, the call enables nothing and only
 * removes any block. While it is `denied`, the call returns a `400` with error code
 * `connector_request_denied`, because enabling a connector with nobody waiting would leave the
 * status `denied`. Enable the connector in claude.ai's settings instead, or remove any Connector
 * Request Block and approve after a member asks again.
 *
 * Some connectors cannot be enabled through this API while the organization has no Connector for
 * the listing, and return a `400`: one that needs input at enable time that only claude.ai's
 * settings can take (`connector_requires_setup`, whose `details.setup` says which input), one the
 * organization enabled earlier and has since removed (`connector_previously_removed`), any
 * connector while the organization must accept legal terms each time it enables one
 * (`legal_attestation_required`), and one that cannot be enabled in claude.ai either
 * (`connector_unavailable`). In the first three cases an owner can enable the connector in
 * claude.ai, which approves this request; in the last, deny the request so that the members waiting
 * on it are answered. Approvals that enable a connector are also rate limited for each
 * organization, beyond the Admin API's request limits, and a `429` means nothing changed.
 *
 * Approving is done in steps that each take effect on their own. A `503` means the call may have
 * stopped part of the way: a Connector it enabled stays enabled, members it approved stay approved,
 * and repeating the call finishes it. A `503` with error code `block_not_removed` means that
 * everything but removing the block was done. Repeat the call, or delete the Connector Request
 * Block, to finish.
 *
 * **Accepted credentials:** an Admin API key with the `write:connector_requests` scope.
 *
 * Every request must include the beta header `anthropic-beta: ce-connectors-2026-09-16`. A request
 * without it returns `404`, exactly as if the endpoint did not exist. The Connectors API is in beta
 * and is available to Claude Enterprise organizations only. It is not available to Claude Platform
 * (Claude Console) organizations, or to organizations with HIPAA readiness enabled.
 */
class ConnectorRequestApproveParams
private constructor(
    private val directoryConnectorId: String?,
    private val betas: List<AnthropicBeta>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
    private val additionalBodyProperties: Map<String, JsonValue>,
) : Params {

    /**
     * ID of the connector's listing in the connector directory (prefixed `mcpd_`), the same ID as
     * `directory_connector.id` on Connector Requests and Connector Request Blocks.
     */
    fun directoryConnectorId(): Optional<String> = Optional.ofNullable(directoryConnectorId)

    /** This endpoint is in beta: requests must send `ce-connectors-2026-09-16` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /** Additional body properties to send with the request. */
    fun _additionalBodyProperties(): Map<String, JsonValue> = additionalBodyProperties

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ConnectorRequestApproveParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of
         * [ConnectorRequestApproveParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ConnectorRequestApproveParams]. */
    class Builder internal constructor() {

        private var directoryConnectorId: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()
        private var additionalBodyProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(connectorRequestApproveParams: ConnectorRequestApproveParams) = apply {
            directoryConnectorId = connectorRequestApproveParams.directoryConnectorId
            betas = connectorRequestApproveParams.betas?.toMutableList()
            additionalHeaders = connectorRequestApproveParams.additionalHeaders.toBuilder()
            additionalQueryParams = connectorRequestApproveParams.additionalQueryParams.toBuilder()
            additionalBodyProperties =
                connectorRequestApproveParams.additionalBodyProperties.toMutableMap()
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

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            this.additionalBodyProperties.clear()
            putAllAdditionalBodyProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            additionalBodyProperties.put(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                this.additionalBodyProperties.putAll(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply {
            additionalBodyProperties.remove(key)
        }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalBodyProperty)
        }

        /**
         * Returns an immutable instance of [ConnectorRequestApproveParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ConnectorRequestApproveParams =
            ConnectorRequestApproveParams(
                directoryConnectorId,
                betas?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
                additionalBodyProperties.toImmutable(),
            )
    }

    fun _body(): Optional<Map<String, JsonValue>> =
        Optional.ofNullable(additionalBodyProperties.ifEmpty { null })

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
            name = "anthropic.organization.connector_requests.approve",
            route = "/v1/organizations/connector_requests/{directory_connector_id}/approve",
            attributes = mapOf("anthropic.organization.connector_request.id" to _pathParam(0)),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ConnectorRequestApproveParams &&
            directoryConnectorId == other.directoryConnectorId &&
            betas == other.betas &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams &&
            additionalBodyProperties == other.additionalBodyProperties
    }

    override fun hashCode(): Int =
        Objects.hash(
            directoryConnectorId,
            betas,
            additionalHeaders,
            additionalQueryParams,
            additionalBodyProperties,
        )

    override fun toString() =
        "ConnectorRequestApproveParams{directoryConnectorId=$directoryConnectorId, betas=$betas, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams, additionalBodyProperties=$additionalBodyProperties}"
}

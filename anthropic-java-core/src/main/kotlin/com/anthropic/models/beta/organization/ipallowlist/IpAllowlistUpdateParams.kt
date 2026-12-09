package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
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
 * Replace the organization's IP allowlist with a new list, in one atomic write. Ranges the request
 * leaves out are removed. This does not turn enforcement on or off.
 *
 * Send the `ip_ranges_version` from the read the change is based on. If the list has changed since
 * then and the request would change it, the request returns `409` with the error code
 * `ip_allowlist_version_mismatch`: read the list again, reapply your change to it, and send the new
 * version.
 *
 * While the list is enforced, it cannot be empty and must include the address the request comes
 * from. Only that address is checked, so a replace can shut out your other systems. A change
 * normally applies within about 15 minutes and can take longer. Until then, a removed range can
 * still be accepted and an added one refused, so wait before you move traffic to a new range.
 *
 * A request cannot grow the list past 1,000 ranges, and a new range can be no broader than `/8` in
 * IPv4 or `/32` in IPv6. One request can add and remove up to 450 ranges in total, so make a larger
 * change over several requests.
 *
 * An SDK can retry a request by itself, so an error can follow an attempt that applied. Wait a few
 * seconds and read the list before you retry.
 *
 * **Accepted credentials:** in a Claude Enterprise organization, an organization-level Admin API
 * key with the `write:ip_allowlist` scope. In a Claude Console organization, an Admin API key, an
 * OAuth access token with the `org:admin` scope, or a personal key or service account key that
 * isn't scoped to a workspace and whose linked account has the admin role.
 *
 * While the list is enforced and holds a range, a request from an address outside it returns `403`.
 *
 * Every request must include the beta header `anthropic-beta: admin-ip-allowlist-2026-10-22`. A
 * request without it, or from an organization not enabled for this beta, returns `404`. The IP
 * Allowlist API is in beta and is available to Claude Enterprise and Claude Console organizations.
 * It is not available to organizations managed through a cloud provider.
 */
class IpAllowlistUpdateParams
private constructor(
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * This endpoint is in beta: requests must send `admin-ip-allowlist-2026-10-22` in this header.
     */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Every range the list should hold, each an IPv4 or IPv6 range in CIDR notation or a single
     * address. The response returns each range in a normalized form, so `10.0.0.5/24` becomes
     * `10.0.0.0/24`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ipRanges(): List<String> = body.ipRanges()

    /**
     * The `ip_ranges_version` from the read or replace this change is based on.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ipRangesVersion(): String = body.ipRangesVersion()

    /**
     * Returns the raw JSON value of [ipRanges].
     *
     * Unlike [ipRanges], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _ipRanges(): JsonField<List<String>> = body._ipRanges()

    /**
     * Returns the raw JSON value of [ipRangesVersion].
     *
     * Unlike [ipRangesVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _ipRangesVersion(): JsonField<String> = body._ipRangesVersion()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [IpAllowlistUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .ipRanges()
         * .ipRangesVersion()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IpAllowlistUpdateParams]. */
    class Builder internal constructor() {

        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(ipAllowlistUpdateParams: IpAllowlistUpdateParams) = apply {
            betas = ipAllowlistUpdateParams.betas?.toMutableList()
            body = ipAllowlistUpdateParams.body.toBuilder()
            additionalHeaders = ipAllowlistUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = ipAllowlistUpdateParams.additionalQueryParams.toBuilder()
        }

        /**
         * This endpoint is in beta: requests must send `admin-ip-allowlist-2026-10-22` in this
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
         * - [ipRanges]
         * - [ipRangesVersion]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Every range the list should hold, each an IPv4 or IPv6 range in CIDR notation or a single
         * address. The response returns each range in a normalized form, so `10.0.0.5/24` becomes
         * `10.0.0.0/24`.
         */
        fun ipRanges(ipRanges: List<String>) = apply { body.ipRanges(ipRanges) }

        /**
         * Sets [Builder.ipRanges] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ipRanges] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun ipRanges(ipRanges: JsonField<List<String>>) = apply { body.ipRanges(ipRanges) }

        /**
         * Adds a single [String] to [ipRanges].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addIpRange(ipRange: String) = apply { body.addIpRange(ipRange) }

        /** The `ip_ranges_version` from the read or replace this change is based on. */
        fun ipRangesVersion(ipRangesVersion: String) = apply {
            body.ipRangesVersion(ipRangesVersion)
        }

        /**
         * Sets [Builder.ipRangesVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ipRangesVersion] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun ipRangesVersion(ipRangesVersion: JsonField<String>) = apply {
            body.ipRangesVersion(ipRangesVersion)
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
         * Returns an immutable instance of [IpAllowlistUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .ipRanges()
         * .ipRangesVersion()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): IpAllowlistUpdateParams =
            IpAllowlistUpdateParams(
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("admin-ip-allowlist-2026-10-22") - it) }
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
            name = "anthropic.organization.ip_allowlist.update",
            route = "/v1/organizations/ip_allowlist",
        )

    /** The whole new list. Ranges it leaves out are removed. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val ipRanges: JsonField<List<String>>,
        private val ipRangesVersion: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("ip_ranges")
            @ExcludeMissing
            ipRanges: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("ip_ranges_version")
            @ExcludeMissing
            ipRangesVersion: JsonField<String> = JsonMissing.of(),
        ) : this(ipRanges, ipRangesVersion, mutableMapOf())

        /**
         * Every range the list should hold, each an IPv4 or IPv6 range in CIDR notation or a single
         * address. The response returns each range in a normalized form, so `10.0.0.5/24` becomes
         * `10.0.0.0/24`.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ipRanges(): List<String> = ipRanges.getRequired("ip_ranges")

        /**
         * The `ip_ranges_version` from the read or replace this change is based on.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun ipRangesVersion(): String = ipRangesVersion.getRequired("ip_ranges_version")

        /**
         * Returns the raw JSON value of [ipRanges].
         *
         * Unlike [ipRanges], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ip_ranges")
        @ExcludeMissing
        fun _ipRanges(): JsonField<List<String>> = ipRanges

        /**
         * Returns the raw JSON value of [ipRangesVersion].
         *
         * Unlike [ipRangesVersion], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("ip_ranges_version")
        @ExcludeMissing
        fun _ipRangesVersion(): JsonField<String> = ipRangesVersion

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
             * .ipRanges()
             * .ipRangesVersion()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var ipRanges: JsonField<MutableList<String>>? = null
            private var ipRangesVersion: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                ipRanges = body.ipRanges.map { it.toMutableList() }.takeUnless { it.isMissing() }
                ipRangesVersion = body.ipRangesVersion
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Every range the list should hold, each an IPv4 or IPv6 range in CIDR notation or a
             * single address. The response returns each range in a normalized form, so
             * `10.0.0.5/24` becomes `10.0.0.0/24`.
             */
            fun ipRanges(ipRanges: List<String>) = ipRanges(JsonField.of(ipRanges))

            /**
             * Sets [Builder.ipRanges] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ipRanges] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ipRanges(ipRanges: JsonField<List<String>>) = apply {
                this.ipRanges = ipRanges.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [ipRanges].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addIpRange(ipRange: String) = apply {
                ipRanges =
                    (ipRanges ?: JsonField.of(mutableListOf())).also {
                        checkKnown("ipRanges", it).add(ipRange)
                    }
            }

            /** The `ip_ranges_version` from the read or replace this change is based on. */
            fun ipRangesVersion(ipRangesVersion: String) =
                ipRangesVersion(JsonField.of(ipRangesVersion))

            /**
             * Sets [Builder.ipRangesVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ipRangesVersion] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ipRangesVersion(ipRangesVersion: JsonField<String>) = apply {
                this.ipRangesVersion = ipRangesVersion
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
             * .ipRanges()
             * .ipRangesVersion()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("ipRanges", ipRanges).map { it.toImmutable() },
                    checkRequired("ipRangesVersion", ipRangesVersion),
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

            ipRanges()
            ipRangesVersion()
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
            (ipRanges.asKnown().getOrNull()?.size ?: 0) +
                (if (ipRangesVersion.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                ipRanges == other.ipRanges &&
                ipRangesVersion == other.ipRangesVersion &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(ipRanges, ipRangesVersion, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{ipRanges=$ipRanges, ipRangesVersion=$ipRangesVersion, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IpAllowlistUpdateParams &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "IpAllowlistUpdateParams{betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

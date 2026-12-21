package com.anthropic.models.beta.organization.claudetag.bundles.domains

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

/** The requests to cover. */
class BetaClaudeTagBundleDomainMatchParam
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val hosts: JsonField<List<String>>,
    private val methods: JsonField<List<BetaClaudeTagBundleDomainMethod>>,
    private val pathPatterns: JsonField<List<String>>,
    private val ports: JsonField<List<Int>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("hosts") @ExcludeMissing hosts: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("methods")
        @ExcludeMissing
        methods: JsonField<List<BetaClaudeTagBundleDomainMethod>> = JsonMissing.of(),
        @JsonProperty("path_patterns")
        @ExcludeMissing
        pathPatterns: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("ports") @ExcludeMissing ports: JsonField<List<Int>> = JsonMissing.of(),
    ) : this(hosts, methods, pathPatterns, ports, mutableMapOf())

    /**
     * The hosts. An entry is a hostname, or `*.` followed by a domain. `*.example.com` does not
     * cover `example.com` itself. To allow every host, send `["*"]`. You cannot use `*` in a block
     * or with other hosts.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun hosts(): List<String> = hosts.getRequired("hosts")

    /**
     * The HTTP methods. Null covers every method, including `POST` and `DELETE`. Defaults to `GET`,
     * `HEAD`, and `OPTIONS` for an allow and to every method for a block.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun methods(): Optional<List<BetaClaudeTagBundleDomainMethod>> = methods.getOptional("methods")

    /**
     * RE2 regular expressions for the paths. A pattern can match anywhere in the path. Null, the
     * default, covers every path.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun pathPatterns(): Optional<List<String>> = pathPatterns.getOptional("path_patterns")

    /**
     * The port numbers. Defaults to `[443]` for an allow, and to null, which covers every port, for
     * a block. It cannot be null for an allow.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ports(): Optional<List<Int>> = ports.getOptional("ports")

    /**
     * Returns the raw JSON value of [hosts].
     *
     * Unlike [hosts], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("hosts") @ExcludeMissing fun _hosts(): JsonField<List<String>> = hosts

    /**
     * Returns the raw JSON value of [methods].
     *
     * Unlike [methods], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("methods")
    @ExcludeMissing
    fun _methods(): JsonField<List<BetaClaudeTagBundleDomainMethod>> = methods

    /**
     * Returns the raw JSON value of [pathPatterns].
     *
     * Unlike [pathPatterns], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("path_patterns")
    @ExcludeMissing
    fun _pathPatterns(): JsonField<List<String>> = pathPatterns

    /**
     * Returns the raw JSON value of [ports].
     *
     * Unlike [ports], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ports") @ExcludeMissing fun _ports(): JsonField<List<Int>> = ports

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
         * [BetaClaudeTagBundleDomainMatchParam].
         *
         * The following fields are required:
         * ```java
         * .hosts()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaClaudeTagBundleDomainMatchParam] with the required
         * [hosts] set to the given value.
         */
        @JvmStatic fun of(hosts: List<String>) = builder().hosts(hosts).build()
    }

    /** A builder for [BetaClaudeTagBundleDomainMatchParam]. */
    class Builder internal constructor() {

        private var hosts: JsonField<MutableList<String>>? = null
        private var methods: JsonField<MutableList<BetaClaudeTagBundleDomainMethod>>? = null
        private var pathPatterns: JsonField<MutableList<String>>? = null
        private var ports: JsonField<MutableList<Int>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaClaudeTagBundleDomainMatchParam: BetaClaudeTagBundleDomainMatchParam
        ) = apply {
            hosts =
                betaClaudeTagBundleDomainMatchParam.hosts
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            methods =
                betaClaudeTagBundleDomainMatchParam.methods
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            pathPatterns =
                betaClaudeTagBundleDomainMatchParam.pathPatterns
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            ports =
                betaClaudeTagBundleDomainMatchParam.ports
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            additionalProperties =
                betaClaudeTagBundleDomainMatchParam.additionalProperties.toMutableMap()
        }

        /**
         * The hosts. An entry is a hostname, or `*.` followed by a domain. `*.example.com` does not
         * cover `example.com` itself. To allow every host, send `["*"]`. You cannot use `*` in a
         * block or with other hosts.
         */
        fun hosts(hosts: List<String>) = hosts(JsonField.of(hosts))

        /**
         * Sets [Builder.hosts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hosts] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun hosts(hosts: JsonField<List<String>>) = apply {
            this.hosts = hosts.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [hosts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addHost(host: String) = apply {
            hosts =
                (hosts ?: JsonField.of(mutableListOf())).also { checkKnown("hosts", it).add(host) }
        }

        /**
         * The HTTP methods. Null covers every method, including `POST` and `DELETE`. Defaults to
         * `GET`, `HEAD`, and `OPTIONS` for an allow and to every method for a block.
         */
        fun methods(methods: List<BetaClaudeTagBundleDomainMethod>?) =
            methods(JsonField.ofNullable(methods))

        /** Alias for calling [Builder.methods] with `methods.orElse(null)`. */
        fun methods(methods: Optional<List<BetaClaudeTagBundleDomainMethod>>) =
            methods(methods.getOrNull())

        /**
         * Sets [Builder.methods] to an arbitrary JSON value.
         *
         * You should usually call [Builder.methods] with a well-typed
         * `List<BetaClaudeTagBundleDomainMethod>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun methods(methods: JsonField<List<BetaClaudeTagBundleDomainMethod>>) = apply {
            this.methods = methods.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaClaudeTagBundleDomainMethod] to [methods].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMethod(method: BetaClaudeTagBundleDomainMethod) = apply {
            methods =
                (methods ?: JsonField.of(mutableListOf())).also {
                    checkKnown("methods", it).add(method)
                }
        }

        /**
         * RE2 regular expressions for the paths. A pattern can match anywhere in the path. Null,
         * the default, covers every path.
         */
        fun pathPatterns(pathPatterns: List<String>?) =
            pathPatterns(JsonField.ofNullable(pathPatterns))

        /** Alias for calling [Builder.pathPatterns] with `pathPatterns.orElse(null)`. */
        fun pathPatterns(pathPatterns: Optional<List<String>>) =
            pathPatterns(pathPatterns.getOrNull())

        /**
         * Sets [Builder.pathPatterns] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pathPatterns] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun pathPatterns(pathPatterns: JsonField<List<String>>) = apply {
            this.pathPatterns = pathPatterns.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [pathPatterns].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPathPattern(pathPattern: String) = apply {
            pathPatterns =
                (pathPatterns ?: JsonField.of(mutableListOf())).also {
                    checkKnown("pathPatterns", it).add(pathPattern)
                }
        }

        /**
         * The port numbers. Defaults to `[443]` for an allow, and to null, which covers every port,
         * for a block. It cannot be null for an allow.
         */
        fun ports(ports: List<Int>?) = ports(JsonField.ofNullable(ports))

        /** Alias for calling [Builder.ports] with `ports.orElse(null)`. */
        fun ports(ports: Optional<List<Int>>) = ports(ports.getOrNull())

        /**
         * Sets [Builder.ports] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ports] with a well-typed `List<Int>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ports(ports: JsonField<List<Int>>) = apply {
            this.ports = ports.map { it.toMutableList() }
        }

        /**
         * Adds a single [Int] to [ports].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPort(port: Int) = apply {
            ports =
                (ports ?: JsonField.of(mutableListOf())).also { checkKnown("ports", it).add(port) }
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
         * Returns an immutable instance of [BetaClaudeTagBundleDomainMatchParam].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .hosts()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaClaudeTagBundleDomainMatchParam =
            BetaClaudeTagBundleDomainMatchParam(
                checkRequired("hosts", hosts).map { it.toImmutable() },
                (methods ?: JsonMissing.of()).map { it.toImmutable() },
                (pathPatterns ?: JsonMissing.of()).map { it.toImmutable() },
                (ports ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): BetaClaudeTagBundleDomainMatchParam = apply {
        if (validated) {
            return@apply
        }

        hosts()
        methods().ifPresent { it.forEach { it.validate() } }
        pathPatterns()
        ports()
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
        (hosts.asKnown().getOrNull()?.size ?: 0) +
            (methods.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (pathPatterns.asKnown().getOrNull()?.size ?: 0) +
            (ports.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleDomainMatchParam &&
            hosts == other.hosts &&
            methods == other.methods &&
            pathPatterns == other.pathPatterns &&
            ports == other.ports &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(hosts, methods, pathPatterns, ports, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaClaudeTagBundleDomainMatchParam{hosts=$hosts, methods=$methods, pathPatterns=$pathPatterns, ports=$ports, additionalProperties=$additionalProperties}"
}

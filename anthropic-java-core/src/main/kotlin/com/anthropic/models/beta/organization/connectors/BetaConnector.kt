package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A remote MCP server the organization has added. `enabled` is false exactly when `tool_policies`
 * has a `*` entry of `blocked`, and `installation_source` is `directory` exactly when
 * `directory_connector` is set.
 */
class BetaConnector
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdBy: JsonField<CreatedBy>,
    private val directoryConnector: JsonField<BetaDirectoryConnector>,
    private val enabled: JsonField<Boolean>,
    private val installationSource: JsonField<InstallationSource>,
    private val managedAuth: JsonField<Boolean>,
    private val name: JsonField<String>,
    private val toolPolicies: JsonField<List<BetaConnectorToolPolicy>>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val updatedBy: JsonField<UpdatedBy>,
    private val url: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by")
        @ExcludeMissing
        createdBy: JsonField<CreatedBy> = JsonMissing.of(),
        @JsonProperty("directory_connector")
        @ExcludeMissing
        directoryConnector: JsonField<BetaDirectoryConnector> = JsonMissing.of(),
        @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("installation_source")
        @ExcludeMissing
        installationSource: JsonField<InstallationSource> = JsonMissing.of(),
        @JsonProperty("managed_auth")
        @ExcludeMissing
        managedAuth: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tool_policies")
        @ExcludeMissing
        toolPolicies: JsonField<List<BetaConnectorToolPolicy>> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("updated_by")
        @ExcludeMissing
        updatedBy: JsonField<UpdatedBy> = JsonMissing.of(),
        @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        createdBy,
        directoryConnector,
        enabled,
        installationSource,
        managedAuth,
        name,
        toolPolicies,
        type,
        updatedAt,
        updatedBy,
        url,
        mutableMapOf(),
    )

    /**
     * Tagged ID of the connector (`mcpsrv_` prefix).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * RFC 3339 datetime string: when the organization added the connector.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Who added the connector: a `user_actor` for a member, an `api_actor` for an Admin API key, or
     * a `system_actor` for an automated Anthropic process (see its `service`). null when this is
     * not known: a connector at the URL of one of the default connectors Anthropic adds to
     * organizations, added before 2026-07-01 UTC, when either Anthropic or a member may have added
     * it; or, rarely, one added by an account that no longer exists. A `user_actor`'s `name` and
     * `email_address` are null once the person has left the organization or deleted their account.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdBy(): Optional<CreatedBy> = createdBy.getOptional("created_by")

    /**
     * The directory listing the connector was added from; null for a custom connector.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun directoryConnector(): Optional<BetaDirectoryConnector> =
        directoryConnector.getOptional("directory_connector")

    /**
     * The owner's on/off switch: false exactly when `tool_policies` has a `*` entry of `blocked`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun enabled(): Boolean = enabled.getRequired("enabled")

    /**
     * `directory` when added from a directory listing, otherwise `custom`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun installationSource(): InstallationSource =
        installationSource.getRequired("installation_source")

    /**
     * Whether managed sign-in through the organization's identity provider is on.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun managedAuth(): Boolean = managedAuth.getRequired("managed_auth")

    /**
     * Display name; null when it cannot currently be read.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * The most the owner lets members allow for each tool. A tool without an entry is unrestricted;
     * `*` comes first, then entries by `tool_name`, each name once.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun toolPolicies(): List<BetaConnectorToolPolicy> = toolPolicies.getRequired("tool_policies")

    /**
     * Object type. Always `connector`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("connector")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * RFC 3339 datetime string: when the connector's name, URL or other settings last changed.
     * Setting a tool restriction alone does not change it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Who last changed the connector's own settings; null until someone has, or when the last
     * change was Anthropic's. A `user_actor`'s `name` and `email_address` follow the same rule as
     * on `created_by`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedBy(): Optional<UpdatedBy> = updatedBy.getOptional("updated_by")

    /**
     * The origin (scheme://host[:port]) of the connector's URL, never its path or query; null when
     * the stored URL has no publishable origin.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun url(): Optional<String> = url.getOptional("url")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [createdBy].
     *
     * Unlike [createdBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_by") @ExcludeMissing fun _createdBy(): JsonField<CreatedBy> = createdBy

    /**
     * Returns the raw JSON value of [directoryConnector].
     *
     * Unlike [directoryConnector], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("directory_connector")
    @ExcludeMissing
    fun _directoryConnector(): JsonField<BetaDirectoryConnector> = directoryConnector

    /**
     * Returns the raw JSON value of [enabled].
     *
     * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

    /**
     * Returns the raw JSON value of [installationSource].
     *
     * Unlike [installationSource], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("installation_source")
    @ExcludeMissing
    fun _installationSource(): JsonField<InstallationSource> = installationSource

    /**
     * Returns the raw JSON value of [managedAuth].
     *
     * Unlike [managedAuth], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("managed_auth")
    @ExcludeMissing
    fun _managedAuth(): JsonField<Boolean> = managedAuth

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [toolPolicies].
     *
     * Unlike [toolPolicies], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tool_policies")
    @ExcludeMissing
    fun _toolPolicies(): JsonField<List<BetaConnectorToolPolicy>> = toolPolicies

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [updatedBy].
     *
     * Unlike [updatedBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_by") @ExcludeMissing fun _updatedBy(): JsonField<UpdatedBy> = updatedBy

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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
         * Returns a mutable builder for constructing an instance of [BetaConnector].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .createdBy()
         * .directoryConnector()
         * .enabled()
         * .installationSource()
         * .managedAuth()
         * .name()
         * .toolPolicies()
         * .updatedAt()
         * .updatedBy()
         * .url()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaConnector]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdBy: JsonField<CreatedBy>? = null
        private var directoryConnector: JsonField<BetaDirectoryConnector>? = null
        private var enabled: JsonField<Boolean>? = null
        private var installationSource: JsonField<InstallationSource>? = null
        private var managedAuth: JsonField<Boolean>? = null
        private var name: JsonField<String>? = null
        private var toolPolicies: JsonField<MutableList<BetaConnectorToolPolicy>>? = null
        private var type: JsonValue = JsonValue.from("connector")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var updatedBy: JsonField<UpdatedBy>? = null
        private var url: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaConnector: BetaConnector) = apply {
            id = betaConnector.id
            createdAt = betaConnector.createdAt
            createdBy = betaConnector.createdBy
            directoryConnector = betaConnector.directoryConnector
            enabled = betaConnector.enabled
            installationSource = betaConnector.installationSource
            managedAuth = betaConnector.managedAuth
            name = betaConnector.name
            toolPolicies =
                betaConnector.toolPolicies.map { it.toMutableList() }.takeUnless { it.isMissing() }
            type = betaConnector.type
            updatedAt = betaConnector.updatedAt
            updatedBy = betaConnector.updatedBy
            url = betaConnector.url
            additionalProperties = betaConnector.additionalProperties.toMutableMap()
        }

        /** Tagged ID of the connector (`mcpsrv_` prefix). */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** RFC 3339 datetime string: when the organization added the connector. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * Who added the connector: a `user_actor` for a member, an `api_actor` for an Admin API
         * key, or a `system_actor` for an automated Anthropic process (see its `service`). null
         * when this is not known: a connector at the URL of one of the default connectors Anthropic
         * adds to organizations, added before 2026-07-01 UTC, when either Anthropic or a member may
         * have added it; or, rarely, one added by an account that no longer exists. A
         * `user_actor`'s `name` and `email_address` are null once the person has left the
         * organization or deleted their account.
         */
        fun createdBy(createdBy: CreatedBy?) = createdBy(JsonField.ofNullable(createdBy))

        /** Alias for calling [Builder.createdBy] with `createdBy.orElse(null)`. */
        fun createdBy(createdBy: Optional<CreatedBy>) = createdBy(createdBy.getOrNull())

        /**
         * Sets [Builder.createdBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdBy] with a well-typed [CreatedBy] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createdBy(createdBy: JsonField<CreatedBy>) = apply { this.createdBy = createdBy }

        /** Alias for calling [createdBy] with `CreatedBy.ofUserActor(userActor)`. */
        fun createdBy(userActor: BetaConnectorUserActor) =
            createdBy(CreatedBy.ofUserActor(userActor))

        /** Alias for calling [createdBy] with `CreatedBy.ofApiActor(apiActor)`. */
        fun createdBy(apiActor: BetaConnectorApiActor) = createdBy(CreatedBy.ofApiActor(apiActor))

        /**
         * Alias for calling [createdBy] with the following:
         * ```java
         * BetaConnectorApiActor.builder()
         *     .apiKeyId(apiKeyId)
         *     .build()
         * ```
         */
        fun apiActorCreatedBy(apiKeyId: String) =
            createdBy(BetaConnectorApiActor.builder().apiKeyId(apiKeyId).build())

        /** Alias for calling [createdBy] with `CreatedBy.ofSystemActor(systemActor)`. */
        fun createdBy(systemActor: BetaConnectorSystemActor) =
            createdBy(CreatedBy.ofSystemActor(systemActor))

        /**
         * Alias for calling [createdBy] with the following:
         * ```java
         * BetaConnectorSystemActor.builder()
         *     .service(service)
         *     .build()
         * ```
         */
        fun systemActorCreatedBy(service: String?) =
            createdBy(BetaConnectorSystemActor.builder().service(service).build())

        /** Alias for calling [systemActorCreatedBy] with `service.orElse(null)`. */
        fun systemActorCreatedBy(service: Optional<String>) =
            systemActorCreatedBy(service.getOrNull())

        /** The directory listing the connector was added from; null for a custom connector. */
        fun directoryConnector(directoryConnector: BetaDirectoryConnector?) =
            directoryConnector(JsonField.ofNullable(directoryConnector))

        /**
         * Alias for calling [Builder.directoryConnector] with `directoryConnector.orElse(null)`.
         */
        fun directoryConnector(directoryConnector: Optional<BetaDirectoryConnector>) =
            directoryConnector(directoryConnector.getOrNull())

        /**
         * Sets [Builder.directoryConnector] to an arbitrary JSON value.
         *
         * You should usually call [Builder.directoryConnector] with a well-typed
         * [BetaDirectoryConnector] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun directoryConnector(directoryConnector: JsonField<BetaDirectoryConnector>) = apply {
            this.directoryConnector = directoryConnector
        }

        /**
         * The owner's on/off switch: false exactly when `tool_policies` has a `*` entry of
         * `blocked`.
         */
        fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

        /**
         * Sets [Builder.enabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

        /** `directory` when added from a directory listing, otherwise `custom`. */
        fun installationSource(installationSource: InstallationSource) =
            installationSource(JsonField.of(installationSource))

        /**
         * Sets [Builder.installationSource] to an arbitrary JSON value.
         *
         * You should usually call [Builder.installationSource] with a well-typed
         * [InstallationSource] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun installationSource(installationSource: JsonField<InstallationSource>) = apply {
            this.installationSource = installationSource
        }

        /** Whether managed sign-in through the organization's identity provider is on. */
        fun managedAuth(managedAuth: Boolean) = managedAuth(JsonField.of(managedAuth))

        /**
         * Sets [Builder.managedAuth] to an arbitrary JSON value.
         *
         * You should usually call [Builder.managedAuth] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun managedAuth(managedAuth: JsonField<Boolean>) = apply { this.managedAuth = managedAuth }

        /** Display name; null when it cannot currently be read. */
        fun name(name: String?) = name(JsonField.ofNullable(name))

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * The most the owner lets members allow for each tool. A tool without an entry is
         * unrestricted; `*` comes first, then entries by `tool_name`, each name once.
         */
        fun toolPolicies(toolPolicies: List<BetaConnectorToolPolicy>) =
            toolPolicies(JsonField.of(toolPolicies))

        /**
         * Sets [Builder.toolPolicies] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolPolicies] with a well-typed
         * `List<BetaConnectorToolPolicy>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun toolPolicies(toolPolicies: JsonField<List<BetaConnectorToolPolicy>>) = apply {
            this.toolPolicies = toolPolicies.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaConnectorToolPolicy] to [toolPolicies].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addToolPolicy(toolPolicy: BetaConnectorToolPolicy) = apply {
            toolPolicies =
                (toolPolicies ?: JsonField.of(mutableListOf())).also {
                    checkKnown("toolPolicies", it).add(toolPolicy)
                }
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("connector")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * RFC 3339 datetime string: when the connector's name, URL or other settings last changed.
         * Setting a tool restriction alone does not change it.
         */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /**
         * Who last changed the connector's own settings; null until someone has, or when the last
         * change was Anthropic's. A `user_actor`'s `name` and `email_address` follow the same rule
         * as on `created_by`.
         */
        fun updatedBy(updatedBy: UpdatedBy?) = updatedBy(JsonField.ofNullable(updatedBy))

        /** Alias for calling [Builder.updatedBy] with `updatedBy.orElse(null)`. */
        fun updatedBy(updatedBy: Optional<UpdatedBy>) = updatedBy(updatedBy.getOrNull())

        /**
         * Sets [Builder.updatedBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedBy] with a well-typed [UpdatedBy] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun updatedBy(updatedBy: JsonField<UpdatedBy>) = apply { this.updatedBy = updatedBy }

        /** Alias for calling [updatedBy] with `UpdatedBy.ofUserActor(userActor)`. */
        fun updatedBy(userActor: BetaConnectorUserActor) =
            updatedBy(UpdatedBy.ofUserActor(userActor))

        /** Alias for calling [updatedBy] with `UpdatedBy.ofApiActor(apiActor)`. */
        fun updatedBy(apiActor: BetaConnectorApiActor) = updatedBy(UpdatedBy.ofApiActor(apiActor))

        /**
         * Alias for calling [updatedBy] with the following:
         * ```java
         * BetaConnectorApiActor.builder()
         *     .apiKeyId(apiKeyId)
         *     .build()
         * ```
         */
        fun apiActorUpdatedBy(apiKeyId: String) =
            updatedBy(BetaConnectorApiActor.builder().apiKeyId(apiKeyId).build())

        /**
         * The origin (scheme://host[:port]) of the connector's URL, never its path or query; null
         * when the stored URL has no publishable origin.
         */
        fun url(url: String?) = url(JsonField.ofNullable(url))

        /** Alias for calling [Builder.url] with `url.orElse(null)`. */
        fun url(url: Optional<String>) = url(url.getOrNull())

        /**
         * Sets [Builder.url] to an arbitrary JSON value.
         *
         * You should usually call [Builder.url] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun url(url: JsonField<String>) = apply { this.url = url }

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
         * Returns an immutable instance of [BetaConnector].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .createdBy()
         * .directoryConnector()
         * .enabled()
         * .installationSource()
         * .managedAuth()
         * .name()
         * .toolPolicies()
         * .updatedAt()
         * .updatedBy()
         * .url()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaConnector =
            BetaConnector(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("directoryConnector", directoryConnector),
                checkRequired("enabled", enabled),
                checkRequired("installationSource", installationSource),
                checkRequired("managedAuth", managedAuth),
                checkRequired("name", name),
                checkRequired("toolPolicies", toolPolicies).map { it.toImmutable() },
                type,
                checkRequired("updatedAt", updatedAt),
                checkRequired("updatedBy", updatedBy),
                checkRequired("url", url),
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
    fun validate(): BetaConnector = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        createdBy().ifPresent { it.validate() }
        directoryConnector().ifPresent { it.validate() }
        enabled()
        installationSource().validate()
        managedAuth()
        name()
        toolPolicies().forEach { it.validate() }
        _type().let {
            if (it != JsonValue.from("connector")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        updatedAt()
        updatedBy().ifPresent { it.validate() }
        url()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (createdBy.asKnown().getOrNull()?.validity() ?: 0) +
            (directoryConnector.asKnown().getOrNull()?.validity() ?: 0) +
            (if (enabled.asKnown().isPresent) 1 else 0) +
            (installationSource.asKnown().getOrNull()?.validity() ?: 0) +
            (if (managedAuth.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (toolPolicies.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            type.let { if (it == JsonValue.from("connector")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (updatedBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (url.asKnown().isPresent) 1 else 0)

    /**
     * Who added the connector: a `user_actor` for a member, an `api_actor` for an Admin API key, or
     * a `system_actor` for an automated Anthropic process (see its `service`). null when this is
     * not known: a connector at the URL of one of the default connectors Anthropic adds to
     * organizations, added before 2026-07-01 UTC, when either Anthropic or a member may have added
     * it; or, rarely, one added by an account that no longer exists. A `user_actor`'s `name` and
     * `email_address` are null once the person has left the organization or deleted their account.
     */
    @JsonDeserialize(using = CreatedBy.Deserializer::class)
    @JsonSerialize(using = CreatedBy.Serializer::class)
    class CreatedBy
    private constructor(
        private val userActor: BetaConnectorUserActor? = null,
        private val apiActor: BetaConnectorApiActor? = null,
        private val systemActor: BetaConnectorSystemActor? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                userActor != null -> Type.USER_ACTOR
                apiActor != null -> Type.API_ACTOR
                systemActor != null -> Type.SYSTEM_ACTOR
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        /**
         * A member of the organization, by identity only: their user ID, name and email address.
         */
        fun userActor(): Optional<BetaConnectorUserActor> = Optional.ofNullable(userActor)

        /** The Admin API key that acted, identified by its ID. */
        fun apiActor(): Optional<BetaConnectorApiActor> = Optional.ofNullable(apiActor)

        /** An automated Anthropic process, acting without a member or an API key. */
        fun systemActor(): Optional<BetaConnectorSystemActor> = Optional.ofNullable(systemActor)

        fun isUserActor(): Boolean = userActor != null

        fun isApiActor(): Boolean = apiActor != null

        fun isSystemActor(): Boolean = systemActor != null

        /**
         * A member of the organization, by identity only: their user ID, name and email address.
         */
        fun asUserActor(): BetaConnectorUserActor = userActor.getOrThrow("userActor")

        /** The Admin API key that acted, identified by its ID. */
        fun asApiActor(): BetaConnectorApiActor = apiActor.getOrThrow("apiActor")

        /** An automated Anthropic process, acting without a member or an API key. */
        fun asSystemActor(): BetaConnectorSystemActor = systemActor.getOrThrow("systemActor")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = createdBy.accept(new CreatedBy.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitUserActor(BetaConnectorUserActor userActor) {
         *         return Optional.of(userActor.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                userActor != null -> visitor.visitUserActor(userActor)
                apiActor != null -> visitor.visitApiActor(apiActor)
                systemActor != null -> visitor.visitSystemActor(systemActor)
                else -> visitor.unknown(_json)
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
        fun validate(): CreatedBy = apply {
            if (validated) {
                return@apply
            }

            when {
                userActor != null -> userActor.validate()
                apiActor != null -> apiActor.validate()
                systemActor != null -> systemActor.validate()
                else -> throw AnthropicInvalidDataException("Unknown CreatedBy: $_json")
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                userActor != null -> userActor.validity()
                apiActor != null -> apiActor.validity()
                systemActor != null -> systemActor.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CreatedBy &&
                userActor == other.userActor &&
                apiActor == other.apiActor &&
                systemActor == other.systemActor
        }

        override fun hashCode(): Int = Objects.hash(userActor, apiActor, systemActor)

        override fun toString(): String =
            when {
                userActor != null -> "CreatedBy{userActor=$userActor}"
                apiActor != null -> "CreatedBy{apiActor=$apiActor}"
                systemActor != null -> "CreatedBy{systemActor=$systemActor}"
                _json != null -> "CreatedBy{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid CreatedBy")
            }

        companion object {

            /**
             * A member of the organization, by identity only: their user ID, name and email
             * address.
             */
            @JvmStatic
            fun ofUserActor(userActor: BetaConnectorUserActor) = CreatedBy(userActor = userActor)

            /** The Admin API key that acted, identified by its ID. */
            @JvmStatic
            fun ofApiActor(apiActor: BetaConnectorApiActor) = CreatedBy(apiActor = apiActor)

            /**
             * Returns an immutable instance of [CreatedBy] whose [ofApiActor] variant is built from
             * the given required [apiKeyId].
             */
            @JvmStatic
            fun ofApiActor(apiKeyId: String) = ofApiActor(BetaConnectorApiActor.of(apiKeyId))

            /** An automated Anthropic process, acting without a member or an API key. */
            @JvmStatic
            fun ofSystemActor(systemActor: BetaConnectorSystemActor) =
                CreatedBy(systemActor = systemActor)

            /**
             * Returns an immutable instance of [CreatedBy] whose [ofSystemActor] variant is built
             * from the given required [service].
             */
            @JvmStatic
            fun ofSystemActor(service: String?) =
                ofSystemActor(BetaConnectorSystemActor.of(service))

            /** Alias for calling [ofSystemActor] with `service.orElse(null)`. */
            @JvmStatic
            fun ofSystemActor(service: Optional<String>) = ofSystemActor(service.getOrNull())
        }

        /**
         * An interface that defines how to map each variant of [CreatedBy] to a value of type [T].
         */
        interface Visitor<out T> {

            /**
             * A member of the organization, by identity only: their user ID, name and email
             * address.
             */
            fun visitUserActor(userActor: BetaConnectorUserActor): T

            /** The Admin API key that acted, identified by its ID. */
            fun visitApiActor(apiActor: BetaConnectorApiActor): T

            /** An automated Anthropic process, acting without a member or an API key. */
            fun visitSystemActor(systemActor: BetaConnectorSystemActor): T

            /**
             * Maps an unknown variant of [CreatedBy] to a value of type [T].
             *
             * An instance of [CreatedBy] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown CreatedBy: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<CreatedBy>(CreatedBy::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): CreatedBy {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "user_actor" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaConnectorUserActor>())?.let {
                            CreatedBy(userActor = it, _json = json)
                        } ?: CreatedBy(_json = json)
                    }
                    "api_actor" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaConnectorApiActor>())?.let {
                            CreatedBy(apiActor = it, _json = json)
                        } ?: CreatedBy(_json = json)
                    }
                    "system_actor" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaConnectorSystemActor>())
                            ?.let { CreatedBy(systemActor = it, _json = json) }
                            ?: CreatedBy(_json = json)
                    }
                }

                return CreatedBy(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<CreatedBy>(CreatedBy::class) {

            override fun serialize(
                value: CreatedBy,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.userActor != null -> generator.writeObject(value.userActor)
                    value.apiActor != null -> generator.writeObject(value.apiActor)
                    value.systemActor != null -> generator.writeObject(value.systemActor)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid CreatedBy")
                }
            }
        }

        class Type private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val USER_ACTOR = Type(JsonField.of("user_actor"))

                @JvmField val API_ACTOR = Type(JsonField.of("api_actor"))

                @JvmField val SYSTEM_ACTOR = Type(JsonField.of("system_actor"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "user_actor" -> USER_ACTOR
                        "api_actor" -> API_ACTOR
                        "system_actor" -> SYSTEM_ACTOR
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                USER_ACTOR,
                API_ACTOR,
                SYSTEM_ACTOR,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                USER_ACTOR,
                API_ACTOR,
                SYSTEM_ACTOR,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    USER_ACTOR -> Value.USER_ACTOR
                    API_ACTOR -> Value.API_ACTOR
                    SYSTEM_ACTOR -> Value.SYSTEM_ACTOR
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws AnthropicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    USER_ACTOR -> Known.USER_ACTOR
                    API_ACTOR -> Known.API_ACTOR
                    SYSTEM_ACTOR -> Known.SYSTEM_ACTOR
                    else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws AnthropicInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    AnthropicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }
    }

    /** `directory` when added from a directory listing, otherwise `custom`. */
    class InstallationSource private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val CUSTOM = InstallationSource(JsonField.of("custom"))

            @JvmField val DIRECTORY = InstallationSource(JsonField.of("directory"))

            @JvmStatic
            fun of(value: String): InstallationSource =
                // Intern known values so `==` works
                when (value) {
                    "custom" -> CUSTOM
                    "directory" -> DIRECTORY
                    else -> InstallationSource(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): InstallationSource =
                value.asString().getOrNull()?.let { of(it) } ?: InstallationSource(value)
        }

        /** An enum containing [InstallationSource]'s known values. */
        enum class Known {
            CUSTOM,
            DIRECTORY,
        }

        /**
         * An enum containing [InstallationSource]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [InstallationSource] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CUSTOM,
            DIRECTORY,
            /**
             * An enum member indicating that [InstallationSource] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                CUSTOM -> Value.CUSTOM
                DIRECTORY -> Value.DIRECTORY
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                CUSTOM -> Known.CUSTOM
                DIRECTORY -> Known.DIRECTORY
                else -> throw AnthropicInvalidDataException("Unknown InstallationSource: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                AnthropicInvalidDataException("Value is not a String")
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
        fun validate(): InstallationSource = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is InstallationSource && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Who last changed the connector's own settings; null until someone has, or when the last
     * change was Anthropic's. A `user_actor`'s `name` and `email_address` follow the same rule as
     * on `created_by`.
     */
    @JsonDeserialize(using = UpdatedBy.Deserializer::class)
    @JsonSerialize(using = UpdatedBy.Serializer::class)
    class UpdatedBy
    private constructor(
        private val userActor: BetaConnectorUserActor? = null,
        private val apiActor: BetaConnectorApiActor? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                userActor != null -> Type.USER_ACTOR
                apiActor != null -> Type.API_ACTOR
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        /**
         * A member of the organization, by identity only: their user ID, name and email address.
         */
        fun userActor(): Optional<BetaConnectorUserActor> = Optional.ofNullable(userActor)

        /** The Admin API key that acted, identified by its ID. */
        fun apiActor(): Optional<BetaConnectorApiActor> = Optional.ofNullable(apiActor)

        fun isUserActor(): Boolean = userActor != null

        fun isApiActor(): Boolean = apiActor != null

        /**
         * A member of the organization, by identity only: their user ID, name and email address.
         */
        fun asUserActor(): BetaConnectorUserActor = userActor.getOrThrow("userActor")

        /** The Admin API key that acted, identified by its ID. */
        fun asApiActor(): BetaConnectorApiActor = apiActor.getOrThrow("apiActor")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = updatedBy.accept(new UpdatedBy.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitUserActor(BetaConnectorUserActor userActor) {
         *         return Optional.of(userActor.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                userActor != null -> visitor.visitUserActor(userActor)
                apiActor != null -> visitor.visitApiActor(apiActor)
                else -> visitor.unknown(_json)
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
        fun validate(): UpdatedBy = apply {
            if (validated) {
                return@apply
            }

            when {
                userActor != null -> userActor.validate()
                apiActor != null -> apiActor.validate()
                else -> throw AnthropicInvalidDataException("Unknown UpdatedBy: $_json")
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                userActor != null -> userActor.validity()
                apiActor != null -> apiActor.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is UpdatedBy && userActor == other.userActor && apiActor == other.apiActor
        }

        override fun hashCode(): Int = Objects.hash(userActor, apiActor)

        override fun toString(): String =
            when {
                userActor != null -> "UpdatedBy{userActor=$userActor}"
                apiActor != null -> "UpdatedBy{apiActor=$apiActor}"
                _json != null -> "UpdatedBy{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid UpdatedBy")
            }

        companion object {

            /**
             * A member of the organization, by identity only: their user ID, name and email
             * address.
             */
            @JvmStatic
            fun ofUserActor(userActor: BetaConnectorUserActor) = UpdatedBy(userActor = userActor)

            /** The Admin API key that acted, identified by its ID. */
            @JvmStatic
            fun ofApiActor(apiActor: BetaConnectorApiActor) = UpdatedBy(apiActor = apiActor)

            /**
             * Returns an immutable instance of [UpdatedBy] whose [ofApiActor] variant is built from
             * the given required [apiKeyId].
             */
            @JvmStatic
            fun ofApiActor(apiKeyId: String) = ofApiActor(BetaConnectorApiActor.of(apiKeyId))
        }

        /**
         * An interface that defines how to map each variant of [UpdatedBy] to a value of type [T].
         */
        interface Visitor<out T> {

            /**
             * A member of the organization, by identity only: their user ID, name and email
             * address.
             */
            fun visitUserActor(userActor: BetaConnectorUserActor): T

            /** The Admin API key that acted, identified by its ID. */
            fun visitApiActor(apiActor: BetaConnectorApiActor): T

            /**
             * Maps an unknown variant of [UpdatedBy] to a value of type [T].
             *
             * An instance of [UpdatedBy] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown UpdatedBy: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<UpdatedBy>(UpdatedBy::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): UpdatedBy {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "user_actor" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaConnectorUserActor>())?.let {
                            UpdatedBy(userActor = it, _json = json)
                        } ?: UpdatedBy(_json = json)
                    }
                    "api_actor" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaConnectorApiActor>())?.let {
                            UpdatedBy(apiActor = it, _json = json)
                        } ?: UpdatedBy(_json = json)
                    }
                }

                return UpdatedBy(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<UpdatedBy>(UpdatedBy::class) {

            override fun serialize(
                value: UpdatedBy,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.userActor != null -> generator.writeObject(value.userActor)
                    value.apiActor != null -> generator.writeObject(value.apiActor)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid UpdatedBy")
                }
            }
        }

        class Type private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val USER_ACTOR = Type(JsonField.of("user_actor"))

                @JvmField val API_ACTOR = Type(JsonField.of("api_actor"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "user_actor" -> USER_ACTOR
                        "api_actor" -> API_ACTOR
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                USER_ACTOR,
                API_ACTOR,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                USER_ACTOR,
                API_ACTOR,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    USER_ACTOR -> Value.USER_ACTOR
                    API_ACTOR -> Value.API_ACTOR
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws AnthropicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    USER_ACTOR -> Known.USER_ACTOR
                    API_ACTOR -> Known.API_ACTOR
                    else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws AnthropicInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    AnthropicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnector &&
            id == other.id &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            directoryConnector == other.directoryConnector &&
            enabled == other.enabled &&
            installationSource == other.installationSource &&
            managedAuth == other.managedAuth &&
            name == other.name &&
            toolPolicies == other.toolPolicies &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            updatedBy == other.updatedBy &&
            url == other.url &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            createdBy,
            directoryConnector,
            enabled,
            installationSource,
            managedAuth,
            name,
            toolPolicies,
            type,
            updatedAt,
            updatedBy,
            url,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaConnector{id=$id, createdAt=$createdAt, createdBy=$createdBy, directoryConnector=$directoryConnector, enabled=$enabled, installationSource=$installationSource, managedAuth=$managedAuth, name=$name, toolPolicies=$toolPolicies, type=$type, updatedAt=$updatedAt, updatedBy=$updatedBy, url=$url, additionalProperties=$additionalProperties}"
}

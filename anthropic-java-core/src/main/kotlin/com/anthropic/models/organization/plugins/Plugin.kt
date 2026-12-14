package com.anthropic.models.organization.plugins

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class Plugin
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val components: JsonField<List<PluginComponent>>,
    private val contentScan: JsonField<PluginContentScan>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdBy: JsonField<PluginActor>,
    private val description: JsonField<String>,
    private val displayName: JsonField<String>,
    private val latestVersionId: JsonField<String>,
    private val manifestVersion: JsonField<String>,
    private val marketplaceId: JsonField<String>,
    private val name: JsonField<String>,
    private val organizationInstallationPreference: JsonField<PluginInstallationPreference>,
    private val organizationInstallationPreferenceInherited: JsonField<Boolean>,
    private val owner: JsonField<PluginOwner>,
    private val reach: JsonField<PluginReach>,
    private val servedVersionId: JsonField<String>,
    private val servedVersionPinned: JsonField<Boolean>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("components")
        @ExcludeMissing
        components: JsonField<List<PluginComponent>> = JsonMissing.of(),
        @JsonProperty("content_scan")
        @ExcludeMissing
        contentScan: JsonField<PluginContentScan> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by")
        @ExcludeMissing
        createdBy: JsonField<PluginActor> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("display_name")
        @ExcludeMissing
        displayName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("latest_version_id")
        @ExcludeMissing
        latestVersionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("manifest_version")
        @ExcludeMissing
        manifestVersion: JsonField<String> = JsonMissing.of(),
        @JsonProperty("marketplace_id")
        @ExcludeMissing
        marketplaceId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_installation_preference")
        @ExcludeMissing
        organizationInstallationPreference: JsonField<PluginInstallationPreference> =
            JsonMissing.of(),
        @JsonProperty("organization_installation_preference_inherited")
        @ExcludeMissing
        organizationInstallationPreferenceInherited: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("owner") @ExcludeMissing owner: JsonField<PluginOwner> = JsonMissing.of(),
        @JsonProperty("reach") @ExcludeMissing reach: JsonField<PluginReach> = JsonMissing.of(),
        @JsonProperty("served_version_id")
        @ExcludeMissing
        servedVersionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("served_version_pinned")
        @ExcludeMissing
        servedVersionPinned: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(
        id,
        components,
        contentScan,
        createdAt,
        createdBy,
        description,
        displayName,
        latestVersionId,
        manifestVersion,
        marketplaceId,
        name,
        organizationInstallationPreference,
        organizationInstallationPreferenceInherited,
        owner,
        reach,
        servedVersionId,
        servedVersionPinned,
        type,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * The Plugin's ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * What the served version contains; null when not enumerated.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun components(): Optional<List<PluginComponent>> = components.getOptional("components")

    /**
     * The served version's content scan; null when it has not been scanned.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contentScan(): Optional<PluginContentScan> = contentScan.getOptional("content_scan")

    /**
     * RFC 3339.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Who created the Plugin; null when no creator is recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdBy(): Optional<PluginActor> = createdBy.getOptional("created_by")

    /**
     * The served version's description.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * The served version's display name.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun displayName(): Optional<String> = displayName.getOptional("display_name")

    /**
     * The newest version.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun latestVersionId(): String = latestVersionId.getRequired("latest_version_id")

    /**
     * The served version's manifest `version`, normalized for display, or `null` (the Plugin
     * Version's `manifest_version` says how and when).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun manifestVersion(): Optional<String> = manifestVersion.getOptional("manifest_version")

    /**
     * The ID of the plugin marketplace the Plugin lives in.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun marketplaceId(): String = marketplaceId.getRequired("marketplace_id")

    /**
     * Lowercase identifier, unique within its plugin marketplace. Fixed for an organization-owned
     * Plugin's lifetime; a member-owned Plugin's changes when its owner renames it in claude.ai,
     * while its `id` stays the same.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Organization-owned Plugin: the organization-wide installation setting every member gets
     * unless an RBAC Group they belong to holds its own — the Plugin's own setting, or its plugin
     * marketplace's default. Null for a member-owned Plugin, which has shares instead. One of
     * `required`, `auto_install`, `available`, `not_available`; a value this API does not yet name
     * is returned as stored.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun organizationInstallationPreference(): Optional<PluginInstallationPreference> =
        organizationInstallationPreference.getOptional("organization_installation_preference")

    /**
     * Organization-owned Plugin: true while it has no organization-wide setting of its own and
     * `organization_installation_preference` is its plugin marketplace's default. Null for a
     * member-owned Plugin.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun organizationInstallationPreferenceInherited(): Optional<Boolean> =
        organizationInstallationPreferenceInherited.getOptional(
            "organization_installation_preference_inherited"
        )

    /**
     * Who owns the Plugin: the organization, or the member whose personal plugin marketplace it
     * lives in.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun owner(): PluginOwner = owner.getRequired("owner")

    /**
     * How far the served version reaches, or `null` if it is not classified.
     *
     * `remote` means it declares an MCP server or a CLI, or something that counts as one.
     * `privileged` means it is not `remote`, but declares a hook (of any type, even one that posts
     * to a URL), monitor, language server, Claude Code workflow (any file in a `workflows/` folder
     * at its root counts as one), or settings, or has a skill, command, or other Markdown file
     * whose frontmatter pre-approves tools (`allowed-tools` with any value other than an empty one
     * or one that names only `AskUserQuestion`, `TodoWrite`, and `ToolSearch`). It is also
     * `privileged` if it is not `remote` and the text of any of its skills or commands contains a
     * shell command marked with `!`, because Claude Code can run such a command when it loads that
     * text. The same is true of text that could become such a command when an argument or a plugin
     * option is filled in. Text in other Markdown files can count too, for example in any file
     * named `SKILL.md`, or in every Markdown file if the server cannot tell which ones Claude Code
     * would load. Otherwise it is `contained`.
     *
     * If the frontmatter or text of a skill, command, or other Markdown file that could change the
     * value could not be read, or was past a size limit, the version is `null` or `privileged` (or
     * `remote`, if something else it declares makes it `remote`), not `contained`. The value is
     * normally worked out when a version is stored, under the rules of that time, so an older
     * version can be `null`, `contained` where the same files stored today would be `privileged`,
     * `remote`, or `null`, or `privileged` where they would be `contained` or `remote`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun reach(): Optional<PluginReach> = reach.getOptional("reach")

    /**
     * The version claude.ai serves to members.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun servedVersionId(): String = servedVersionId.getRequired("served_version_id")

    /**
     * True once the served version has been pinned, through Update Plugin or in claude.ai. While
     * false, a new version normally becomes the served version when it is stored. While the newest
     * version is not the served version, as when a version saved in claude.ai is waiting for its
     * content scan, `served_version_id` differs from `latest_version_id`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun servedVersionPinned(): Boolean = servedVersionPinned.getRequired("served_version_pinned")

    /**
     * Always `plugin`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("plugin")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * RFC 3339. Moves on a served-version change (including pinning an unpinned Plugin to the
     * version it already serves) and, normally, on a new version. A version saved in claude.ai that
     * waits for its content scan moves it when it becomes the served version, and not necessarily
     * when it is stored. A change to the Plugin's installation settings or shares does not move it.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [components].
     *
     * Unlike [components], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("components")
    @ExcludeMissing
    fun _components(): JsonField<List<PluginComponent>> = components

    /**
     * Returns the raw JSON value of [contentScan].
     *
     * Unlike [contentScan], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content_scan")
    @ExcludeMissing
    fun _contentScan(): JsonField<PluginContentScan> = contentScan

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
    @JsonProperty("created_by") @ExcludeMissing fun _createdBy(): JsonField<PluginActor> = createdBy

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [displayName].
     *
     * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("display_name")
    @ExcludeMissing
    fun _displayName(): JsonField<String> = displayName

    /**
     * Returns the raw JSON value of [latestVersionId].
     *
     * Unlike [latestVersionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("latest_version_id")
    @ExcludeMissing
    fun _latestVersionId(): JsonField<String> = latestVersionId

    /**
     * Returns the raw JSON value of [manifestVersion].
     *
     * Unlike [manifestVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("manifest_version")
    @ExcludeMissing
    fun _manifestVersion(): JsonField<String> = manifestVersion

    /**
     * Returns the raw JSON value of [marketplaceId].
     *
     * Unlike [marketplaceId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("marketplace_id")
    @ExcludeMissing
    fun _marketplaceId(): JsonField<String> = marketplaceId

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [organizationInstallationPreference].
     *
     * Unlike [organizationInstallationPreference], this method doesn't throw if the JSON field has
     * an unexpected type.
     */
    @JsonProperty("organization_installation_preference")
    @ExcludeMissing
    fun _organizationInstallationPreference(): JsonField<PluginInstallationPreference> =
        organizationInstallationPreference

    /**
     * Returns the raw JSON value of [organizationInstallationPreferenceInherited].
     *
     * Unlike [organizationInstallationPreferenceInherited], this method doesn't throw if the JSON
     * field has an unexpected type.
     */
    @JsonProperty("organization_installation_preference_inherited")
    @ExcludeMissing
    fun _organizationInstallationPreferenceInherited(): JsonField<Boolean> =
        organizationInstallationPreferenceInherited

    /**
     * Returns the raw JSON value of [owner].
     *
     * Unlike [owner], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("owner") @ExcludeMissing fun _owner(): JsonField<PluginOwner> = owner

    /**
     * Returns the raw JSON value of [reach].
     *
     * Unlike [reach], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reach") @ExcludeMissing fun _reach(): JsonField<PluginReach> = reach

    /**
     * Returns the raw JSON value of [servedVersionId].
     *
     * Unlike [servedVersionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("served_version_id")
    @ExcludeMissing
    fun _servedVersionId(): JsonField<String> = servedVersionId

    /**
     * Returns the raw JSON value of [servedVersionPinned].
     *
     * Unlike [servedVersionPinned], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("served_version_pinned")
    @ExcludeMissing
    fun _servedVersionPinned(): JsonField<Boolean> = servedVersionPinned

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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
         * Returns a mutable builder for constructing an instance of [Plugin].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .components()
         * .contentScan()
         * .createdAt()
         * .createdBy()
         * .description()
         * .displayName()
         * .latestVersionId()
         * .manifestVersion()
         * .marketplaceId()
         * .name()
         * .organizationInstallationPreference()
         * .organizationInstallationPreferenceInherited()
         * .owner()
         * .reach()
         * .servedVersionId()
         * .servedVersionPinned()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Plugin]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var components: JsonField<MutableList<PluginComponent>>? = null
        private var contentScan: JsonField<PluginContentScan>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdBy: JsonField<PluginActor>? = null
        private var description: JsonField<String>? = null
        private var displayName: JsonField<String>? = null
        private var latestVersionId: JsonField<String>? = null
        private var manifestVersion: JsonField<String>? = null
        private var marketplaceId: JsonField<String>? = null
        private var name: JsonField<String>? = null
        private var organizationInstallationPreference: JsonField<PluginInstallationPreference>? =
            null
        private var organizationInstallationPreferenceInherited: JsonField<Boolean>? = null
        private var owner: JsonField<PluginOwner>? = null
        private var reach: JsonField<PluginReach>? = null
        private var servedVersionId: JsonField<String>? = null
        private var servedVersionPinned: JsonField<Boolean>? = null
        private var type: JsonValue = JsonValue.from("plugin")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(plugin: Plugin) = apply {
            id = plugin.id
            components = plugin.components.map { it.toMutableList() }.takeUnless { it.isMissing() }
            contentScan = plugin.contentScan
            createdAt = plugin.createdAt
            createdBy = plugin.createdBy
            description = plugin.description
            displayName = plugin.displayName
            latestVersionId = plugin.latestVersionId
            manifestVersion = plugin.manifestVersion
            marketplaceId = plugin.marketplaceId
            name = plugin.name
            organizationInstallationPreference = plugin.organizationInstallationPreference
            organizationInstallationPreferenceInherited =
                plugin.organizationInstallationPreferenceInherited
            owner = plugin.owner
            reach = plugin.reach
            servedVersionId = plugin.servedVersionId
            servedVersionPinned = plugin.servedVersionPinned
            type = plugin.type
            updatedAt = plugin.updatedAt
            additionalProperties = plugin.additionalProperties.toMutableMap()
        }

        /** The Plugin's ID. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** What the served version contains; null when not enumerated. */
        fun components(components: List<PluginComponent>?) =
            components(JsonField.ofNullable(components))

        /** Alias for calling [Builder.components] with `components.orElse(null)`. */
        fun components(components: Optional<List<PluginComponent>>) =
            components(components.getOrNull())

        /**
         * Sets [Builder.components] to an arbitrary JSON value.
         *
         * You should usually call [Builder.components] with a well-typed `List<PluginComponent>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun components(components: JsonField<List<PluginComponent>>) = apply {
            this.components = components.map { it.toMutableList() }
        }

        /**
         * Adds a single [PluginComponent] to [components].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addComponent(component: PluginComponent) = apply {
            components =
                (components ?: JsonField.of(mutableListOf())).also {
                    checkKnown("components", it).add(component)
                }
        }

        /** The served version's content scan; null when it has not been scanned. */
        fun contentScan(contentScan: PluginContentScan?) =
            contentScan(JsonField.ofNullable(contentScan))

        /** Alias for calling [Builder.contentScan] with `contentScan.orElse(null)`. */
        fun contentScan(contentScan: Optional<PluginContentScan>) =
            contentScan(contentScan.getOrNull())

        /**
         * Sets [Builder.contentScan] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contentScan] with a well-typed [PluginContentScan] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun contentScan(contentScan: JsonField<PluginContentScan>) = apply {
            this.contentScan = contentScan
        }

        /** RFC 3339. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Who created the Plugin; null when no creator is recorded. */
        fun createdBy(createdBy: PluginActor?) = createdBy(JsonField.ofNullable(createdBy))

        /** Alias for calling [Builder.createdBy] with `createdBy.orElse(null)`. */
        fun createdBy(createdBy: Optional<PluginActor>) = createdBy(createdBy.getOrNull())

        /**
         * Sets [Builder.createdBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdBy] with a well-typed [PluginActor] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdBy(createdBy: JsonField<PluginActor>) = apply { this.createdBy = createdBy }

        /** Alias for calling [createdBy] with `PluginActor.ofUser(user)`. */
        fun createdBy(user: PluginUserActor) = createdBy(PluginActor.ofUser(user))

        /** Alias for calling [createdBy] with `PluginActor.ofApi(api)`. */
        fun createdBy(api: PluginApiActor) = createdBy(PluginActor.ofApi(api))

        /**
         * Alias for calling [createdBy] with the following:
         * ```java
         * PluginApiActor.builder()
         *     .apiKeyId(apiKeyId)
         *     .build()
         * ```
         */
        fun apiCreatedBy(apiKeyId: String) =
            createdBy(PluginApiActor.builder().apiKeyId(apiKeyId).build())

        /** The served version's description. */
        fun description(description: String?) = description(JsonField.ofNullable(description))

        /** Alias for calling [Builder.description] with `description.orElse(null)`. */
        fun description(description: Optional<String>) = description(description.getOrNull())

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /** The served version's display name. */
        fun displayName(displayName: String?) = displayName(JsonField.ofNullable(displayName))

        /** Alias for calling [Builder.displayName] with `displayName.orElse(null)`. */
        fun displayName(displayName: Optional<String>) = displayName(displayName.getOrNull())

        /**
         * Sets [Builder.displayName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.displayName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun displayName(displayName: JsonField<String>) = apply { this.displayName = displayName }

        /** The newest version. */
        fun latestVersionId(latestVersionId: String) =
            latestVersionId(JsonField.of(latestVersionId))

        /**
         * Sets [Builder.latestVersionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.latestVersionId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun latestVersionId(latestVersionId: JsonField<String>) = apply {
            this.latestVersionId = latestVersionId
        }

        /**
         * The served version's manifest `version`, normalized for display, or `null` (the Plugin
         * Version's `manifest_version` says how and when).
         */
        fun manifestVersion(manifestVersion: String?) =
            manifestVersion(JsonField.ofNullable(manifestVersion))

        /** Alias for calling [Builder.manifestVersion] with `manifestVersion.orElse(null)`. */
        fun manifestVersion(manifestVersion: Optional<String>) =
            manifestVersion(manifestVersion.getOrNull())

        /**
         * Sets [Builder.manifestVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.manifestVersion] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun manifestVersion(manifestVersion: JsonField<String>) = apply {
            this.manifestVersion = manifestVersion
        }

        /** The ID of the plugin marketplace the Plugin lives in. */
        fun marketplaceId(marketplaceId: String) = marketplaceId(JsonField.of(marketplaceId))

        /**
         * Sets [Builder.marketplaceId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.marketplaceId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun marketplaceId(marketplaceId: JsonField<String>) = apply {
            this.marketplaceId = marketplaceId
        }

        /**
         * Lowercase identifier, unique within its plugin marketplace. Fixed for an
         * organization-owned Plugin's lifetime; a member-owned Plugin's changes when its owner
         * renames it in claude.ai, while its `id` stays the same.
         */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * Organization-owned Plugin: the organization-wide installation setting every member gets
         * unless an RBAC Group they belong to holds its own — the Plugin's own setting, or its
         * plugin marketplace's default. Null for a member-owned Plugin, which has shares instead.
         * One of `required`, `auto_install`, `available`, `not_available`; a value this API does
         * not yet name is returned as stored.
         */
        fun organizationInstallationPreference(
            organizationInstallationPreference: PluginInstallationPreference?
        ) =
            organizationInstallationPreference(
                JsonField.ofNullable(organizationInstallationPreference)
            )

        /**
         * Alias for calling [Builder.organizationInstallationPreference] with
         * `organizationInstallationPreference.orElse(null)`.
         */
        fun organizationInstallationPreference(
            organizationInstallationPreference: Optional<PluginInstallationPreference>
        ) = organizationInstallationPreference(organizationInstallationPreference.getOrNull())

        /**
         * Sets [Builder.organizationInstallationPreference] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationInstallationPreference] with a well-typed
         * [PluginInstallationPreference] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun organizationInstallationPreference(
            organizationInstallationPreference: JsonField<PluginInstallationPreference>
        ) = apply { this.organizationInstallationPreference = organizationInstallationPreference }

        /**
         * Organization-owned Plugin: true while it has no organization-wide setting of its own and
         * `organization_installation_preference` is its plugin marketplace's default. Null for a
         * member-owned Plugin.
         */
        fun organizationInstallationPreferenceInherited(
            organizationInstallationPreferenceInherited: Boolean?
        ) =
            organizationInstallationPreferenceInherited(
                JsonField.ofNullable(organizationInstallationPreferenceInherited)
            )

        /**
         * Alias for [Builder.organizationInstallationPreferenceInherited].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun organizationInstallationPreferenceInherited(
            organizationInstallationPreferenceInherited: Boolean
        ) =
            organizationInstallationPreferenceInherited(
                organizationInstallationPreferenceInherited as Boolean?
            )

        /**
         * Alias for calling [Builder.organizationInstallationPreferenceInherited] with
         * `organizationInstallationPreferenceInherited.orElse(null)`.
         */
        fun organizationInstallationPreferenceInherited(
            organizationInstallationPreferenceInherited: Optional<Boolean>
        ) =
            organizationInstallationPreferenceInherited(
                organizationInstallationPreferenceInherited.getOrNull()
            )

        /**
         * Sets [Builder.organizationInstallationPreferenceInherited] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationInstallationPreferenceInherited] with a
         * well-typed [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun organizationInstallationPreferenceInherited(
            organizationInstallationPreferenceInherited: JsonField<Boolean>
        ) = apply {
            this.organizationInstallationPreferenceInherited =
                organizationInstallationPreferenceInherited
        }

        /**
         * Who owns the Plugin: the organization, or the member whose personal plugin marketplace it
         * lives in.
         */
        fun owner(owner: PluginOwner) = owner(JsonField.of(owner))

        /**
         * Sets [Builder.owner] to an arbitrary JSON value.
         *
         * You should usually call [Builder.owner] with a well-typed [PluginOwner] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun owner(owner: JsonField<PluginOwner>) = apply { this.owner = owner }

        /** Alias for calling [owner] with `PluginOwner.ofOrganization(organization)`. */
        fun owner(organization: PluginOwnerOrganization) =
            owner(PluginOwner.ofOrganization(organization))

        /** Alias for calling [owner] with `PluginOwner.ofUser(user)`. */
        fun owner(user: PluginOwnerUser) = owner(PluginOwner.ofUser(user))

        /**
         * Alias for calling [owner] with the following:
         * ```java
         * PluginOwnerUser.builder()
         *     .userId(userId)
         *     .build()
         * ```
         */
        fun userOwner(userId: String) = owner(PluginOwnerUser.builder().userId(userId).build())

        /**
         * How far the served version reaches, or `null` if it is not classified.
         *
         * `remote` means it declares an MCP server or a CLI, or something that counts as one.
         * `privileged` means it is not `remote`, but declares a hook (of any type, even one that
         * posts to a URL), monitor, language server, Claude Code workflow (any file in a
         * `workflows/` folder at its root counts as one), or settings, or has a skill, command, or
         * other Markdown file whose frontmatter pre-approves tools (`allowed-tools` with any value
         * other than an empty one or one that names only `AskUserQuestion`, `TodoWrite`, and
         * `ToolSearch`). It is also `privileged` if it is not `remote` and the text of any of its
         * skills or commands contains a shell command marked with `!`, because Claude Code can run
         * such a command when it loads that text. The same is true of text that could become such a
         * command when an argument or a plugin option is filled in. Text in other Markdown files
         * can count too, for example in any file named `SKILL.md`, or in every Markdown file if the
         * server cannot tell which ones Claude Code would load. Otherwise it is `contained`.
         *
         * If the frontmatter or text of a skill, command, or other Markdown file that could change
         * the value could not be read, or was past a size limit, the version is `null` or
         * `privileged` (or `remote`, if something else it declares makes it `remote`), not
         * `contained`. The value is normally worked out when a version is stored, under the rules
         * of that time, so an older version can be `null`, `contained` where the same files stored
         * today would be `privileged`, `remote`, or `null`, or `privileged` where they would be
         * `contained` or `remote`.
         */
        fun reach(reach: PluginReach?) = reach(JsonField.ofNullable(reach))

        /** Alias for calling [Builder.reach] with `reach.orElse(null)`. */
        fun reach(reach: Optional<PluginReach>) = reach(reach.getOrNull())

        /**
         * Sets [Builder.reach] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reach] with a well-typed [PluginReach] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun reach(reach: JsonField<PluginReach>) = apply { this.reach = reach }

        /** The version claude.ai serves to members. */
        fun servedVersionId(servedVersionId: String) =
            servedVersionId(JsonField.of(servedVersionId))

        /**
         * Sets [Builder.servedVersionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.servedVersionId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun servedVersionId(servedVersionId: JsonField<String>) = apply {
            this.servedVersionId = servedVersionId
        }

        /**
         * True once the served version has been pinned, through Update Plugin or in claude.ai.
         * While false, a new version normally becomes the served version when it is stored. While
         * the newest version is not the served version, as when a version saved in claude.ai is
         * waiting for its content scan, `served_version_id` differs from `latest_version_id`.
         */
        fun servedVersionPinned(servedVersionPinned: Boolean) =
            servedVersionPinned(JsonField.of(servedVersionPinned))

        /**
         * Sets [Builder.servedVersionPinned] to an arbitrary JSON value.
         *
         * You should usually call [Builder.servedVersionPinned] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun servedVersionPinned(servedVersionPinned: JsonField<Boolean>) = apply {
            this.servedVersionPinned = servedVersionPinned
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("plugin")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /**
         * RFC 3339. Moves on a served-version change (including pinning an unpinned Plugin to the
         * version it already serves) and, normally, on a new version. A version saved in claude.ai
         * that waits for its content scan moves it when it becomes the served version, and not
         * necessarily when it is stored. A change to the Plugin's installation settings or shares
         * does not move it.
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
         * Returns an immutable instance of [Plugin].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .components()
         * .contentScan()
         * .createdAt()
         * .createdBy()
         * .description()
         * .displayName()
         * .latestVersionId()
         * .manifestVersion()
         * .marketplaceId()
         * .name()
         * .organizationInstallationPreference()
         * .organizationInstallationPreferenceInherited()
         * .owner()
         * .reach()
         * .servedVersionId()
         * .servedVersionPinned()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Plugin =
            Plugin(
                checkRequired("id", id),
                checkRequired("components", components).map { it.toImmutable() },
                checkRequired("contentScan", contentScan),
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("description", description),
                checkRequired("displayName", displayName),
                checkRequired("latestVersionId", latestVersionId),
                checkRequired("manifestVersion", manifestVersion),
                checkRequired("marketplaceId", marketplaceId),
                checkRequired("name", name),
                checkRequired(
                    "organizationInstallationPreference",
                    organizationInstallationPreference,
                ),
                checkRequired(
                    "organizationInstallationPreferenceInherited",
                    organizationInstallationPreferenceInherited,
                ),
                checkRequired("owner", owner),
                checkRequired("reach", reach),
                checkRequired("servedVersionId", servedVersionId),
                checkRequired("servedVersionPinned", servedVersionPinned),
                type,
                checkRequired("updatedAt", updatedAt),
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
    fun validate(): Plugin = apply {
        if (validated) {
            return@apply
        }

        id()
        components().ifPresent { it.forEach { it.validate() } }
        contentScan().ifPresent { it.validate() }
        createdAt()
        createdBy().ifPresent { it.validate() }
        description()
        displayName()
        latestVersionId()
        manifestVersion()
        marketplaceId()
        name()
        organizationInstallationPreference().ifPresent { it.validate() }
        organizationInstallationPreferenceInherited()
        owner().validate()
        reach().ifPresent { it.validate() }
        servedVersionId()
        servedVersionPinned()
        _type().let {
            if (it != JsonValue.from("plugin")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        updatedAt()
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
            (components.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (contentScan.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (createdBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (displayName.asKnown().isPresent) 1 else 0) +
            (if (latestVersionId.asKnown().isPresent) 1 else 0) +
            (if (manifestVersion.asKnown().isPresent) 1 else 0) +
            (if (marketplaceId.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (organizationInstallationPreference.asKnown().getOrNull()?.validity() ?: 0) +
            (if (organizationInstallationPreferenceInherited.asKnown().isPresent) 1 else 0) +
            (owner.asKnown().getOrNull()?.validity() ?: 0) +
            (reach.asKnown().getOrNull()?.validity() ?: 0) +
            (if (servedVersionId.asKnown().isPresent) 1 else 0) +
            (if (servedVersionPinned.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("plugin")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Plugin &&
            id == other.id &&
            components == other.components &&
            contentScan == other.contentScan &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            description == other.description &&
            displayName == other.displayName &&
            latestVersionId == other.latestVersionId &&
            manifestVersion == other.manifestVersion &&
            marketplaceId == other.marketplaceId &&
            name == other.name &&
            organizationInstallationPreference == other.organizationInstallationPreference &&
            organizationInstallationPreferenceInherited ==
                other.organizationInstallationPreferenceInherited &&
            owner == other.owner &&
            reach == other.reach &&
            servedVersionId == other.servedVersionId &&
            servedVersionPinned == other.servedVersionPinned &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            components,
            contentScan,
            createdAt,
            createdBy,
            description,
            displayName,
            latestVersionId,
            manifestVersion,
            marketplaceId,
            name,
            organizationInstallationPreference,
            organizationInstallationPreferenceInherited,
            owner,
            reach,
            servedVersionId,
            servedVersionPinned,
            type,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Plugin{id=$id, components=$components, contentScan=$contentScan, createdAt=$createdAt, createdBy=$createdBy, description=$description, displayName=$displayName, latestVersionId=$latestVersionId, manifestVersion=$manifestVersion, marketplaceId=$marketplaceId, name=$name, organizationInstallationPreference=$organizationInstallationPreference, organizationInstallationPreferenceInherited=$organizationInstallationPreferenceInherited, owner=$owner, reach=$reach, servedVersionId=$servedVersionId, servedVersionPinned=$servedVersionPinned, type=$type, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}

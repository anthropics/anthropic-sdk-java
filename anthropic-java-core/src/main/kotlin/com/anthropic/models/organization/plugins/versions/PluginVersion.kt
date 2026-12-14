package com.anthropic.models.organization.plugins.versions

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.organization.plugins.PluginActor
import com.anthropic.models.organization.plugins.PluginApiActor
import com.anthropic.models.organization.plugins.PluginComponent
import com.anthropic.models.organization.plugins.PluginContentScan
import com.anthropic.models.organization.plugins.PluginReach
import com.anthropic.models.organization.plugins.PluginUserActor
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class PluginVersion
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val components: JsonField<List<PluginComponent>>,
    private val contentScan: JsonField<PluginContentScan>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdBy: JsonField<PluginActor>,
    private val description: JsonField<String>,
    private val displayName: JsonField<String>,
    private val manifestVersion: JsonField<String>,
    private val pluginId: JsonField<String>,
    private val reach: JsonField<PluginReach>,
    private val releaseNotes: JsonField<String>,
    private val type: JsonValue,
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
        @JsonProperty("manifest_version")
        @ExcludeMissing
        manifestVersion: JsonField<String> = JsonMissing.of(),
        @JsonProperty("plugin_id") @ExcludeMissing pluginId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reach") @ExcludeMissing reach: JsonField<PluginReach> = JsonMissing.of(),
        @JsonProperty("release_notes")
        @ExcludeMissing
        releaseNotes: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(
        id,
        components,
        contentScan,
        createdAt,
        createdBy,
        description,
        displayName,
        manifestVersion,
        pluginId,
        reach,
        releaseNotes,
        type,
        mutableMapOf(),
    )

    /**
     * The version's ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * What the version contains; null when not enumerated.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun components(): Optional<List<PluginComponent>> = components.getOptional("components")

    /**
     * This version's content scan; null when it has not been scanned.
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
     * Who uploaded this version; null when not recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdBy(): Optional<PluginActor> = createdBy.getOptional("created_by")

    /**
     * The manifest's description; null when it declares none. The value can be longer than 500
     * characters, the limit on `description` in an uploaded manifest. A description that the
     * manifest takes from a `SKILL.md` is cut to its first 500 characters. So if the manifest's
     * description is the first 500 characters of exactly one distinct skill `description` in
     * `components`, that skill `description` is returned instead.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * The manifest's display name; null when it declares none.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun displayName(): Optional<String> = displayName.getOptional("display_name")

    /**
     * The manifest's `version`, normalized for display: one leading `v` or `V` is dropped, and the
     * result is returned only if it is 1 to 64 characters, starts with a digit, and uses only ASCII
     * letters, digits, `.`, `+`, and `-`; otherwise `null`. For example, `"v1.4.0"` is returned as
     * `"1.4.0"`, and `"latest"` as `null`. For a synchronized plugin, the `version` of its
     * `marketplace.json` entry can take the place of the manifest's `version`. It is also `null`
     * for a version stored before claude.ai began recording this field (August 2026).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun manifestVersion(): Optional<String> = manifestVersion.getOptional("manifest_version")

    /**
     * The Plugin's ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun pluginId(): String = pluginId.getRequired("plugin_id")

    /**
     * How far the version reaches: `remote`, `privileged`, `contained`, or `null`, as defined on
     * the Plugin's `reach`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun reach(): Optional<PluginReach> = reach.getOptional("reach")

    /**
     * As supplied with the upload; null when none were supplied.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun releaseNotes(): Optional<String> = releaseNotes.getOptional("release_notes")

    /**
     * Always `plugin_version`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("plugin_version")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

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
     * Returns the raw JSON value of [manifestVersion].
     *
     * Unlike [manifestVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("manifest_version")
    @ExcludeMissing
    fun _manifestVersion(): JsonField<String> = manifestVersion

    /**
     * Returns the raw JSON value of [pluginId].
     *
     * Unlike [pluginId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("plugin_id") @ExcludeMissing fun _pluginId(): JsonField<String> = pluginId

    /**
     * Returns the raw JSON value of [reach].
     *
     * Unlike [reach], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reach") @ExcludeMissing fun _reach(): JsonField<PluginReach> = reach

    /**
     * Returns the raw JSON value of [releaseNotes].
     *
     * Unlike [releaseNotes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("release_notes")
    @ExcludeMissing
    fun _releaseNotes(): JsonField<String> = releaseNotes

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
         * Returns a mutable builder for constructing an instance of [PluginVersion].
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
         * .manifestVersion()
         * .pluginId()
         * .reach()
         * .releaseNotes()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [PluginVersion]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var components: JsonField<MutableList<PluginComponent>>? = null
        private var contentScan: JsonField<PluginContentScan>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdBy: JsonField<PluginActor>? = null
        private var description: JsonField<String>? = null
        private var displayName: JsonField<String>? = null
        private var manifestVersion: JsonField<String>? = null
        private var pluginId: JsonField<String>? = null
        private var reach: JsonField<PluginReach>? = null
        private var releaseNotes: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("plugin_version")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(pluginVersion: PluginVersion) = apply {
            id = pluginVersion.id
            components =
                pluginVersion.components.map { it.toMutableList() }.takeUnless { it.isMissing() }
            contentScan = pluginVersion.contentScan
            createdAt = pluginVersion.createdAt
            createdBy = pluginVersion.createdBy
            description = pluginVersion.description
            displayName = pluginVersion.displayName
            manifestVersion = pluginVersion.manifestVersion
            pluginId = pluginVersion.pluginId
            reach = pluginVersion.reach
            releaseNotes = pluginVersion.releaseNotes
            type = pluginVersion.type
            additionalProperties = pluginVersion.additionalProperties.toMutableMap()
        }

        /** The version's ID. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** What the version contains; null when not enumerated. */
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

        /** This version's content scan; null when it has not been scanned. */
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

        /** Who uploaded this version; null when not recorded. */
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

        /**
         * The manifest's description; null when it declares none. The value can be longer than 500
         * characters, the limit on `description` in an uploaded manifest. A description that the
         * manifest takes from a `SKILL.md` is cut to its first 500 characters. So if the manifest's
         * description is the first 500 characters of exactly one distinct skill `description` in
         * `components`, that skill `description` is returned instead.
         */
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

        /** The manifest's display name; null when it declares none. */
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

        /**
         * The manifest's `version`, normalized for display: one leading `v` or `V` is dropped, and
         * the result is returned only if it is 1 to 64 characters, starts with a digit, and uses
         * only ASCII letters, digits, `.`, `+`, and `-`; otherwise `null`. For example, `"v1.4.0"`
         * is returned as `"1.4.0"`, and `"latest"` as `null`. For a synchronized plugin, the
         * `version` of its `marketplace.json` entry can take the place of the manifest's `version`.
         * It is also `null` for a version stored before claude.ai began recording this field
         * (August 2026).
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

        /** The Plugin's ID. */
        fun pluginId(pluginId: String) = pluginId(JsonField.of(pluginId))

        /**
         * Sets [Builder.pluginId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pluginId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun pluginId(pluginId: JsonField<String>) = apply { this.pluginId = pluginId }

        /**
         * How far the version reaches: `remote`, `privileged`, `contained`, or `null`, as defined
         * on the Plugin's `reach`.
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

        /** As supplied with the upload; null when none were supplied. */
        fun releaseNotes(releaseNotes: String?) = releaseNotes(JsonField.ofNullable(releaseNotes))

        /** Alias for calling [Builder.releaseNotes] with `releaseNotes.orElse(null)`. */
        fun releaseNotes(releaseNotes: Optional<String>) = releaseNotes(releaseNotes.getOrNull())

        /**
         * Sets [Builder.releaseNotes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.releaseNotes] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun releaseNotes(releaseNotes: JsonField<String>) = apply {
            this.releaseNotes = releaseNotes
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("plugin_version")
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
         * Returns an immutable instance of [PluginVersion].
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
         * .manifestVersion()
         * .pluginId()
         * .reach()
         * .releaseNotes()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): PluginVersion =
            PluginVersion(
                checkRequired("id", id),
                checkRequired("components", components).map { it.toImmutable() },
                checkRequired("contentScan", contentScan),
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("description", description),
                checkRequired("displayName", displayName),
                checkRequired("manifestVersion", manifestVersion),
                checkRequired("pluginId", pluginId),
                checkRequired("reach", reach),
                checkRequired("releaseNotes", releaseNotes),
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
    fun validate(): PluginVersion = apply {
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
        manifestVersion()
        pluginId()
        reach().ifPresent { it.validate() }
        releaseNotes()
        _type().let {
            if (it != JsonValue.from("plugin_version")) {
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (components.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (contentScan.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (createdBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (displayName.asKnown().isPresent) 1 else 0) +
            (if (manifestVersion.asKnown().isPresent) 1 else 0) +
            (if (pluginId.asKnown().isPresent) 1 else 0) +
            (reach.asKnown().getOrNull()?.validity() ?: 0) +
            (if (releaseNotes.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("plugin_version")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PluginVersion &&
            id == other.id &&
            components == other.components &&
            contentScan == other.contentScan &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            description == other.description &&
            displayName == other.displayName &&
            manifestVersion == other.manifestVersion &&
            pluginId == other.pluginId &&
            reach == other.reach &&
            releaseNotes == other.releaseNotes &&
            type == other.type &&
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
            manifestVersion,
            pluginId,
            reach,
            releaseNotes,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "PluginVersion{id=$id, components=$components, contentScan=$contentScan, createdAt=$createdAt, createdBy=$createdBy, description=$description, displayName=$displayName, manifestVersion=$manifestVersion, pluginId=$pluginId, reach=$reach, releaseNotes=$releaseNotes, type=$type, additionalProperties=$additionalProperties}"
}

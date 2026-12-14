package com.anthropic.models.beta.organization.plugins.installationsettings

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.organization.plugins.BetaPluginInstallationPreference
import com.anthropic.models.beta.organization.plugins.BetaPluginInstallationTarget
import com.anthropic.models.beta.organization.plugins.BetaPluginTargetOrganization
import com.anthropic.models.beta.organization.plugins.BetaPluginTargetRbacGroup
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/**
 * The installation setting an organization-owned Plugin holds for one target. It has no ID of its
 * own: it is addressed by the Plugin's ID and the target.
 */
class BetaPluginInstallationSetting
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val createdAt: JsonField<OffsetDateTime>,
    private val installationPreference: JsonField<BetaPluginInstallationPreference>,
    private val pluginId: JsonField<String>,
    private val target: JsonField<BetaPluginInstallationTarget>,
    private val type: JsonValue,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("installation_preference")
        @ExcludeMissing
        installationPreference: JsonField<BetaPluginInstallationPreference> = JsonMissing.of(),
        @JsonProperty("plugin_id") @ExcludeMissing pluginId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("target")
        @ExcludeMissing
        target: JsonField<BetaPluginInstallationTarget> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(createdAt, installationPreference, pluginId, target, type, updatedAt, mutableMapOf())

    /**
     * When the target was first given a setting for this Plugin.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The setting the target holds for this Plugin. One of `required`, `auto_install`, `available`,
     * `not_available`; a value this API does not yet name is returned as stored.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun installationPreference(): BetaPluginInstallationPreference =
        installationPreference.getRequired("installation_preference")

    /**
     * The Plugin's ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun pluginId(): String = pluginId.getRequired("plugin_id")

    /**
     * Whose setting this is: `organization` (the Plugin's own organization-wide setting) or
     * `rbac_group` (one RBAC Group's own setting).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun target(): BetaPluginInstallationTarget = target.getRequired("target")

    /**
     * Always `plugin_installation_setting`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("plugin_installation_setting")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * When its setting last changed.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [installationPreference].
     *
     * Unlike [installationPreference], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("installation_preference")
    @ExcludeMissing
    fun _installationPreference(): JsonField<BetaPluginInstallationPreference> =
        installationPreference

    /**
     * Returns the raw JSON value of [pluginId].
     *
     * Unlike [pluginId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("plugin_id") @ExcludeMissing fun _pluginId(): JsonField<String> = pluginId

    /**
     * Returns the raw JSON value of [target].
     *
     * Unlike [target], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("target")
    @ExcludeMissing
    fun _target(): JsonField<BetaPluginInstallationTarget> = target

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
         * Returns a mutable builder for constructing an instance of
         * [BetaPluginInstallationSetting].
         *
         * The following fields are required:
         * ```java
         * .createdAt()
         * .installationPreference()
         * .pluginId()
         * .target()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaPluginInstallationSetting]. */
    class Builder internal constructor() {

        private var createdAt: JsonField<OffsetDateTime>? = null
        private var installationPreference: JsonField<BetaPluginInstallationPreference>? = null
        private var pluginId: JsonField<String>? = null
        private var target: JsonField<BetaPluginInstallationTarget>? = null
        private var type: JsonValue = JsonValue.from("plugin_installation_setting")
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaPluginInstallationSetting: BetaPluginInstallationSetting) = apply {
            createdAt = betaPluginInstallationSetting.createdAt
            installationPreference = betaPluginInstallationSetting.installationPreference
            pluginId = betaPluginInstallationSetting.pluginId
            target = betaPluginInstallationSetting.target
            type = betaPluginInstallationSetting.type
            updatedAt = betaPluginInstallationSetting.updatedAt
            additionalProperties = betaPluginInstallationSetting.additionalProperties.toMutableMap()
        }

        /** When the target was first given a setting for this Plugin. */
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
         * The setting the target holds for this Plugin. One of `required`, `auto_install`,
         * `available`, `not_available`; a value this API does not yet name is returned as stored.
         */
        fun installationPreference(installationPreference: BetaPluginInstallationPreference) =
            installationPreference(JsonField.of(installationPreference))

        /**
         * Sets [Builder.installationPreference] to an arbitrary JSON value.
         *
         * You should usually call [Builder.installationPreference] with a well-typed
         * [BetaPluginInstallationPreference] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun installationPreference(
            installationPreference: JsonField<BetaPluginInstallationPreference>
        ) = apply { this.installationPreference = installationPreference }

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
         * Whose setting this is: `organization` (the Plugin's own organization-wide setting) or
         * `rbac_group` (one RBAC Group's own setting).
         */
        fun target(target: BetaPluginInstallationTarget) = target(JsonField.of(target))

        /**
         * Sets [Builder.target] to an arbitrary JSON value.
         *
         * You should usually call [Builder.target] with a well-typed [BetaPluginInstallationTarget]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun target(target: JsonField<BetaPluginInstallationTarget>) = apply { this.target = target }

        /**
         * Alias for calling [target] with
         * `BetaPluginInstallationTarget.ofOrganization(organization)`.
         */
        fun target(organization: BetaPluginTargetOrganization) =
            target(BetaPluginInstallationTarget.ofOrganization(organization))

        /**
         * Alias for calling [target] with `BetaPluginInstallationTarget.ofRbacGroup(rbacGroup)`.
         */
        fun target(rbacGroup: BetaPluginTargetRbacGroup) =
            target(BetaPluginInstallationTarget.ofRbacGroup(rbacGroup))

        /**
         * Alias for calling [target] with the following:
         * ```java
         * BetaPluginTargetRbacGroup.builder()
         *     .rbacGroupId(rbacGroupId)
         *     .build()
         * ```
         */
        fun rbacGroupTarget(rbacGroupId: String) =
            target(BetaPluginTargetRbacGroup.builder().rbacGroupId(rbacGroupId).build())

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("plugin_installation_setting")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** When its setting last changed. */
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
         * Returns an immutable instance of [BetaPluginInstallationSetting].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .createdAt()
         * .installationPreference()
         * .pluginId()
         * .target()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaPluginInstallationSetting =
            BetaPluginInstallationSetting(
                checkRequired("createdAt", createdAt),
                checkRequired("installationPreference", installationPreference),
                checkRequired("pluginId", pluginId),
                checkRequired("target", target),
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
    fun validate(): BetaPluginInstallationSetting = apply {
        if (validated) {
            return@apply
        }

        createdAt()
        installationPreference().validate()
        pluginId()
        target().validate()
        _type().let {
            if (it != JsonValue.from("plugin_installation_setting")) {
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
        (if (createdAt.asKnown().isPresent) 1 else 0) +
            (installationPreference.asKnown().getOrNull()?.validity() ?: 0) +
            (if (pluginId.asKnown().isPresent) 1 else 0) +
            (target.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("plugin_installation_setting")) 1 else 0 } +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaPluginInstallationSetting &&
            createdAt == other.createdAt &&
            installationPreference == other.installationPreference &&
            pluginId == other.pluginId &&
            target == other.target &&
            type == other.type &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            createdAt,
            installationPreference,
            pluginId,
            target,
            type,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaPluginInstallationSetting{createdAt=$createdAt, installationPreference=$installationPreference, pluginId=$pluginId, target=$target, type=$type, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}

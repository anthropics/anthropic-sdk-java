package com.anthropic.models.organization.plugins.installationsettings

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.organization.plugins.PluginInstallationTarget
import com.anthropic.models.organization.plugins.PluginTargetOrganization
import com.anthropic.models.organization.plugins.PluginTargetRbacGroup
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/**
 * Confirmation that one target's installation setting was removed, naming the Plugin and the target
 * in place of an ID.
 */
class DeletedPluginInstallationSetting
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val pluginId: JsonField<String>,
    private val target: JsonField<PluginInstallationTarget>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("plugin_id") @ExcludeMissing pluginId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("target")
        @ExcludeMissing
        target: JsonField<PluginInstallationTarget> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(pluginId, target, type, mutableMapOf())

    /**
     * The Plugin's ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun pluginId(): String = pluginId.getRequired("plugin_id")

    /**
     * Whose setting was removed.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun target(): PluginInstallationTarget = target.getRequired("target")

    /**
     * Always `plugin_installation_setting_deleted`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("plugin_installation_setting_deleted")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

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
    fun _target(): JsonField<PluginInstallationTarget> = target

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
         * [DeletedPluginInstallationSetting].
         *
         * The following fields are required:
         * ```java
         * .pluginId()
         * .target()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DeletedPluginInstallationSetting]. */
    class Builder internal constructor() {

        private var pluginId: JsonField<String>? = null
        private var target: JsonField<PluginInstallationTarget>? = null
        private var type: JsonValue = JsonValue.from("plugin_installation_setting_deleted")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(deletedPluginInstallationSetting: DeletedPluginInstallationSetting) =
            apply {
                pluginId = deletedPluginInstallationSetting.pluginId
                target = deletedPluginInstallationSetting.target
                type = deletedPluginInstallationSetting.type
                additionalProperties =
                    deletedPluginInstallationSetting.additionalProperties.toMutableMap()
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

        /** Whose setting was removed. */
        fun target(target: PluginInstallationTarget) = target(JsonField.of(target))

        /**
         * Sets [Builder.target] to an arbitrary JSON value.
         *
         * You should usually call [Builder.target] with a well-typed [PluginInstallationTarget]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun target(target: JsonField<PluginInstallationTarget>) = apply { this.target = target }

        /**
         * Alias for calling [target] with `PluginInstallationTarget.ofOrganization(organization)`.
         */
        fun target(organization: PluginTargetOrganization) =
            target(PluginInstallationTarget.ofOrganization(organization))

        /** Alias for calling [target] with `PluginInstallationTarget.ofRbacGroup(rbacGroup)`. */
        fun target(rbacGroup: PluginTargetRbacGroup) =
            target(PluginInstallationTarget.ofRbacGroup(rbacGroup))

        /**
         * Alias for calling [target] with the following:
         * ```java
         * PluginTargetRbacGroup.builder()
         *     .rbacGroupId(rbacGroupId)
         *     .build()
         * ```
         */
        fun rbacGroupTarget(rbacGroupId: String) =
            target(PluginTargetRbacGroup.builder().rbacGroupId(rbacGroupId).build())

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("plugin_installation_setting_deleted")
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
         * Returns an immutable instance of [DeletedPluginInstallationSetting].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .pluginId()
         * .target()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): DeletedPluginInstallationSetting =
            DeletedPluginInstallationSetting(
                checkRequired("pluginId", pluginId),
                checkRequired("target", target),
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
    fun validate(): DeletedPluginInstallationSetting = apply {
        if (validated) {
            return@apply
        }

        pluginId()
        target().validate()
        _type().let {
            if (it != JsonValue.from("plugin_installation_setting_deleted")) {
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
        (if (pluginId.asKnown().isPresent) 1 else 0) +
            (target.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("plugin_installation_setting_deleted")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DeletedPluginInstallationSetting &&
            pluginId == other.pluginId &&
            target == other.target &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(pluginId, target, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "DeletedPluginInstallationSetting{pluginId=$pluginId, target=$target, type=$type, additionalProperties=$additionalProperties}"
}

package com.anthropic.models.beta.organization.plugins.shares

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.organization.plugins.BetaPluginShareTarget
import com.anthropic.models.beta.organization.plugins.BetaPluginTargetOrganization
import com.anthropic.models.beta.organization.plugins.BetaPluginTargetOrganizationMember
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
 * One share the owner of a member-owned Plugin has given. Shares are read-only in this API and have
 * no ID of their own. The Plugin's `owner` is the member who gave the share.
 */
class BetaPluginShare
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val grantedAt: JsonField<OffsetDateTime>,
    private val pluginId: JsonField<String>,
    private val target: JsonField<BetaPluginShareTarget>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("granted_at")
        @ExcludeMissing
        grantedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("plugin_id") @ExcludeMissing pluginId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("target")
        @ExcludeMissing
        target: JsonField<BetaPluginShareTarget> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(grantedAt, pluginId, target, type, mutableMapOf())

    /**
     * When the share was given; a share whose role is later changed in claude.ai is re-granted and
     * carries the time of that change.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun grantedAt(): OffsetDateTime = grantedAt.getRequired("granted_at")

    /**
     * The Plugin's ID.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun pluginId(): String = pluginId.getRequired("plugin_id")

    /**
     * Who the Plugin is shared with: `organization` (every member), `rbac_group` (one RBAC Group),
     * or `organization_member` (one member).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun target(): BetaPluginShareTarget = target.getRequired("target")

    /**
     * Always `plugin_share`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("plugin_share")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [grantedAt].
     *
     * Unlike [grantedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("granted_at")
    @ExcludeMissing
    fun _grantedAt(): JsonField<OffsetDateTime> = grantedAt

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
    @JsonProperty("target") @ExcludeMissing fun _target(): JsonField<BetaPluginShareTarget> = target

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
         * Returns a mutable builder for constructing an instance of [BetaPluginShare].
         *
         * The following fields are required:
         * ```java
         * .grantedAt()
         * .pluginId()
         * .target()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaPluginShare]. */
    class Builder internal constructor() {

        private var grantedAt: JsonField<OffsetDateTime>? = null
        private var pluginId: JsonField<String>? = null
        private var target: JsonField<BetaPluginShareTarget>? = null
        private var type: JsonValue = JsonValue.from("plugin_share")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaPluginShare: BetaPluginShare) = apply {
            grantedAt = betaPluginShare.grantedAt
            pluginId = betaPluginShare.pluginId
            target = betaPluginShare.target
            type = betaPluginShare.type
            additionalProperties = betaPluginShare.additionalProperties.toMutableMap()
        }

        /**
         * When the share was given; a share whose role is later changed in claude.ai is re-granted
         * and carries the time of that change.
         */
        fun grantedAt(grantedAt: OffsetDateTime) = grantedAt(JsonField.of(grantedAt))

        /**
         * Sets [Builder.grantedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.grantedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun grantedAt(grantedAt: JsonField<OffsetDateTime>) = apply { this.grantedAt = grantedAt }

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
         * Who the Plugin is shared with: `organization` (every member), `rbac_group` (one RBAC
         * Group), or `organization_member` (one member).
         */
        fun target(target: BetaPluginShareTarget) = target(JsonField.of(target))

        /**
         * Sets [Builder.target] to an arbitrary JSON value.
         *
         * You should usually call [Builder.target] with a well-typed [BetaPluginShareTarget] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun target(target: JsonField<BetaPluginShareTarget>) = apply { this.target = target }

        /** Alias for calling [target] with `BetaPluginShareTarget.ofOrganization(organization)`. */
        fun target(organization: BetaPluginTargetOrganization) =
            target(BetaPluginShareTarget.ofOrganization(organization))

        /** Alias for calling [target] with `BetaPluginShareTarget.ofRbacGroup(rbacGroup)`. */
        fun target(rbacGroup: BetaPluginTargetRbacGroup) =
            target(BetaPluginShareTarget.ofRbacGroup(rbacGroup))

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
         * Alias for calling [target] with
         * `BetaPluginShareTarget.ofOrganizationMember(organizationMember)`.
         */
        fun target(organizationMember: BetaPluginTargetOrganizationMember) =
            target(BetaPluginShareTarget.ofOrganizationMember(organizationMember))

        /**
         * Alias for calling [target] with the following:
         * ```java
         * BetaPluginTargetOrganizationMember.builder()
         *     .userId(userId)
         *     .build()
         * ```
         */
        fun organizationMemberTarget(userId: String) =
            target(BetaPluginTargetOrganizationMember.builder().userId(userId).build())

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("plugin_share")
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
         * Returns an immutable instance of [BetaPluginShare].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .grantedAt()
         * .pluginId()
         * .target()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaPluginShare =
            BetaPluginShare(
                checkRequired("grantedAt", grantedAt),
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
    fun validate(): BetaPluginShare = apply {
        if (validated) {
            return@apply
        }

        grantedAt()
        pluginId()
        target().validate()
        _type().let {
            if (it != JsonValue.from("plugin_share")) {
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
        (if (grantedAt.asKnown().isPresent) 1 else 0) +
            (if (pluginId.asKnown().isPresent) 1 else 0) +
            (target.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("plugin_share")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaPluginShare &&
            grantedAt == other.grantedAt &&
            pluginId == other.pluginId &&
            target == other.target &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(grantedAt, pluginId, target, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaPluginShare{grantedAt=$grantedAt, pluginId=$pluginId, target=$target, type=$type, additionalProperties=$additionalProperties}"
}

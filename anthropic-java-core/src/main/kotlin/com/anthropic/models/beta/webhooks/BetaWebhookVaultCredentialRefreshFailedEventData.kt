package com.anthropic.models.beta.webhooks

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects

class BetaWebhookVaultCredentialRefreshFailedEventData
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val type: JsonValue,
    private val vaultCredentialId: JsonField<String>,
    private val vaultId: JsonField<String>,
    private val workspaceId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("vault_credential_id")
        @ExcludeMissing
        vaultCredentialId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("vault_id") @ExcludeMissing vaultId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("workspace_id")
        @ExcludeMissing
        workspaceId: JsonField<String> = JsonMissing.of(),
    ) : this(id, organizationId, type, vaultCredentialId, vaultId, workspaceId, mutableMapOf())

    /**
     * ID of the resource named by the prefix of `type`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    @Deprecated(
        "Use the field named for the event's resource instead, such as `session_id` on a session event."
    )
    fun id(): String = id.getRequired("id")

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun organizationId(): String = organizationId.getRequired("organization_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("vault_credential.refresh_failed")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * ID of the vault credential that triggered the event.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun vaultCredentialId(): String = vaultCredentialId.getRequired("vault_credential_id")

    /**
     * ID of the vault that owns this credential.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun vaultId(): String = vaultId.getRequired("vault_id")

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun workspaceId(): String = workspaceId.getRequired("workspace_id")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated(
        "Use the field named for the event's resource instead, such as `session_id` on a session event."
    )
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [vaultCredentialId].
     *
     * Unlike [vaultCredentialId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("vault_credential_id")
    @ExcludeMissing
    fun _vaultCredentialId(): JsonField<String> = vaultCredentialId

    /**
     * Returns the raw JSON value of [vaultId].
     *
     * Unlike [vaultId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vault_id") @ExcludeMissing fun _vaultId(): JsonField<String> = vaultId

    /**
     * Returns the raw JSON value of [workspaceId].
     *
     * Unlike [workspaceId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("workspace_id")
    @ExcludeMissing
    fun _workspaceId(): JsonField<String> = workspaceId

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
         * [BetaWebhookVaultCredentialRefreshFailedEventData].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .organizationId()
         * .vaultCredentialId()
         * .vaultId()
         * .workspaceId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaWebhookVaultCredentialRefreshFailedEventData]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var organizationId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("vault_credential.refresh_failed")
        private var vaultCredentialId: JsonField<String>? = null
        private var vaultId: JsonField<String>? = null
        private var workspaceId: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaWebhookVaultCredentialRefreshFailedEventData:
                BetaWebhookVaultCredentialRefreshFailedEventData
        ) = apply {
            id = betaWebhookVaultCredentialRefreshFailedEventData.id
            organizationId = betaWebhookVaultCredentialRefreshFailedEventData.organizationId
            type = betaWebhookVaultCredentialRefreshFailedEventData.type
            vaultCredentialId = betaWebhookVaultCredentialRefreshFailedEventData.vaultCredentialId
            vaultId = betaWebhookVaultCredentialRefreshFailedEventData.vaultId
            workspaceId = betaWebhookVaultCredentialRefreshFailedEventData.workspaceId
            additionalProperties =
                betaWebhookVaultCredentialRefreshFailedEventData.additionalProperties.toMutableMap()
        }

        /** ID of the resource named by the prefix of `type`. */
        @Deprecated(
            "Use the field named for the event's resource instead, such as `session_id` on a session event."
        )
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        @Deprecated(
            "Use the field named for the event's resource instead, such as `session_id` on a session event."
        )
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun organizationId(organizationId: String) = organizationId(JsonField.of(organizationId))

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) = apply {
            this.organizationId = organizationId
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("vault_credential.refresh_failed")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** ID of the vault credential that triggered the event. */
        fun vaultCredentialId(vaultCredentialId: String) =
            vaultCredentialId(JsonField.of(vaultCredentialId))

        /**
         * Sets [Builder.vaultCredentialId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vaultCredentialId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun vaultCredentialId(vaultCredentialId: JsonField<String>) = apply {
            this.vaultCredentialId = vaultCredentialId
        }

        /** ID of the vault that owns this credential. */
        fun vaultId(vaultId: String) = vaultId(JsonField.of(vaultId))

        /**
         * Sets [Builder.vaultId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vaultId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun vaultId(vaultId: JsonField<String>) = apply { this.vaultId = vaultId }

        fun workspaceId(workspaceId: String) = workspaceId(JsonField.of(workspaceId))

        /**
         * Sets [Builder.workspaceId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workspaceId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun workspaceId(workspaceId: JsonField<String>) = apply { this.workspaceId = workspaceId }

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
         * Returns an immutable instance of [BetaWebhookVaultCredentialRefreshFailedEventData].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .organizationId()
         * .vaultCredentialId()
         * .vaultId()
         * .workspaceId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaWebhookVaultCredentialRefreshFailedEventData =
            BetaWebhookVaultCredentialRefreshFailedEventData(
                checkRequired("id", id),
                checkRequired("organizationId", organizationId),
                type,
                checkRequired("vaultCredentialId", vaultCredentialId),
                checkRequired("vaultId", vaultId),
                checkRequired("workspaceId", workspaceId),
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
    fun validate(): BetaWebhookVaultCredentialRefreshFailedEventData = apply {
        if (validated) {
            return@apply
        }

        id()
        organizationId()
        _type().let {
            if (it != JsonValue.from("vault_credential.refresh_failed")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        vaultCredentialId()
        vaultId()
        workspaceId()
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
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("vault_credential.refresh_failed")) 1 else 0 } +
            (if (vaultCredentialId.asKnown().isPresent) 1 else 0) +
            (if (vaultId.asKnown().isPresent) 1 else 0) +
            (if (workspaceId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaWebhookVaultCredentialRefreshFailedEventData &&
            id == other.id &&
            organizationId == other.organizationId &&
            type == other.type &&
            vaultCredentialId == other.vaultCredentialId &&
            vaultId == other.vaultId &&
            workspaceId == other.workspaceId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            organizationId,
            type,
            vaultCredentialId,
            vaultId,
            workspaceId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaWebhookVaultCredentialRefreshFailedEventData{id=$id, organizationId=$organizationId, type=$type, vaultCredentialId=$vaultCredentialId, vaultId=$vaultId, workspaceId=$workspaceId, additionalProperties=$additionalProperties}"
}

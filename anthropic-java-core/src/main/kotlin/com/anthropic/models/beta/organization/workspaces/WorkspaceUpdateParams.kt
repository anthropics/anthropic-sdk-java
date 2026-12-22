package com.anthropic.models.beta.organization.workspaces

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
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

/** Update Workspace */
class WorkspaceUpdateParams
private constructor(
    private val workspaceId: String?,
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun workspaceId(): Optional<String> = Optional.ofNullable(workspaceId)

    /**
     * Optional. Send `efs-2026-10-01` in this header to use this endpoint's beta features:
     * additional parameters, accepted values and response fields.
     */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Data residency configuration for the workspace.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dataResidency(): Optional<BetaDataResidencyUpdateConfig> = body.dataResidency()

    /**
     * Hex color code representing the Workspace in the Anthropic Console.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun displayColor(): Optional<String> = body.displayColor()

    /**
     * ID of the customer-managed encryption key (CMEK) configuration to use for this Workspace.
     * Setting this field requires CMEK to be enabled for your organization. When set, data stored
     * for this Workspace is encrypted with the referenced key. Create key configurations with the
     * External Keys API. On Claude Platform on AWS the value for an AWS KMS key is the key's ARN,
     * and your organization's own key must be a single-Region key in the same Region as the
     * Workspace. If that key is outside the Workspace's AWS account, it can be attached only by
     * updating an active Workspace. On that platform the key is validated against this Workspace
     * when it is attached, so a key-policy problem is reported as an error on this request. This
     * field is write-once: once a key is attached to a Workspace it cannot be detached or replaced.
     * To rotate key material, rotate the underlying key on your cloud KMS; the `external_key_id`
     * stays the same.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun externalKeyId(): Optional<String> = body.externalKeyId()

    /**
     * Changes to where the Workspace's retained inference data and transcript copies go, and to
     * whether Anthropic's human review applies. Requires the `efs-2026-10-01` `anthropic-beta`
     * value. An omitted member is unchanged. Cannot be null. To set this field, use an OAuth token
     * or an API key that belongs to a user or a service account. An Admin API key can only set
     * `safeguards_storage` to `none`, and only if the organization is on zero data retention and
     * the change doesn't detach storage.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun inferenceDataPrivacy(): Optional<BetaInferenceDataPrivacyUpdateParam> =
        body.inferenceDataPrivacy()

    /**
     * Name of the Workspace.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * User-defined tags as string key-value pairs. Keys may not begin with `anthropic`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tags(): Optional<Tags> = body.tags()

    /**
     * ID of a user profile to attach to the Workspace. Every inference request through the
     * Workspace must then name this user profile; the API rejects a request that names none or a
     * different one. Once set, it can't be replaced or removed (sending the same ID again changes
     * nothing), and the user profile can't be deleted until every Workspace that has it is
     * archived. It can't be set on a Workspace whose External Key isn't bound to this user profile.
     * The default Workspace can't have a user profile.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun userProfileId(): Optional<String> = body.userProfileId()

    /**
     * Returns the raw JSON value of [dataResidency].
     *
     * Unlike [dataResidency], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _dataResidency(): JsonField<BetaDataResidencyUpdateConfig> = body._dataResidency()

    /**
     * Returns the raw JSON value of [displayColor].
     *
     * Unlike [displayColor], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _displayColor(): JsonField<String> = body._displayColor()

    /**
     * Returns the raw JSON value of [externalKeyId].
     *
     * Unlike [externalKeyId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _externalKeyId(): JsonField<String> = body._externalKeyId()

    /**
     * Returns the raw JSON value of [inferenceDataPrivacy].
     *
     * Unlike [inferenceDataPrivacy], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _inferenceDataPrivacy(): JsonField<BetaInferenceDataPrivacyUpdateParam> =
        body._inferenceDataPrivacy()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tags(): JsonField<Tags> = body._tags()

    /**
     * Returns the raw JSON value of [userProfileId].
     *
     * Unlike [userProfileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _userProfileId(): JsonField<String> = body._userProfileId()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): WorkspaceUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [WorkspaceUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [WorkspaceUpdateParams]. */
    class Builder internal constructor() {

        private var workspaceId: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(workspaceUpdateParams: WorkspaceUpdateParams) = apply {
            workspaceId = workspaceUpdateParams.workspaceId
            betas = workspaceUpdateParams.betas?.toMutableList()
            body = workspaceUpdateParams.body.toBuilder()
            additionalHeaders = workspaceUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = workspaceUpdateParams.additionalQueryParams.toBuilder()
        }

        fun workspaceId(workspaceId: String?) = apply { this.workspaceId = workspaceId }

        /** Alias for calling [Builder.workspaceId] with `workspaceId.orElse(null)`. */
        fun workspaceId(workspaceId: Optional<String>) = workspaceId(workspaceId.getOrNull())

        /**
         * Optional. Send `efs-2026-10-01` in this header to use this endpoint's beta features:
         * additional parameters, accepted values and response fields.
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
         * - [dataResidency]
         * - [displayColor]
         * - [externalKeyId]
         * - [inferenceDataPrivacy]
         * - [name]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Data residency configuration for the workspace. */
        fun dataResidency(dataResidency: BetaDataResidencyUpdateConfig?) = apply {
            body.dataResidency(dataResidency)
        }

        /** Alias for calling [Builder.dataResidency] with `dataResidency.orElse(null)`. */
        fun dataResidency(dataResidency: Optional<BetaDataResidencyUpdateConfig>) =
            dataResidency(dataResidency.getOrNull())

        /**
         * Sets [Builder.dataResidency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dataResidency] with a well-typed
         * [BetaDataResidencyUpdateConfig] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun dataResidency(dataResidency: JsonField<BetaDataResidencyUpdateConfig>) = apply {
            body.dataResidency(dataResidency)
        }

        /** Hex color code representing the Workspace in the Anthropic Console. */
        fun displayColor(displayColor: String) = apply { body.displayColor(displayColor) }

        /**
         * Sets [Builder.displayColor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.displayColor] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun displayColor(displayColor: JsonField<String>) = apply {
            body.displayColor(displayColor)
        }

        /**
         * ID of the customer-managed encryption key (CMEK) configuration to use for this Workspace.
         * Setting this field requires CMEK to be enabled for your organization. When set, data
         * stored for this Workspace is encrypted with the referenced key. Create key configurations
         * with the External Keys API. On Claude Platform on AWS the value for an AWS KMS key is the
         * key's ARN, and your organization's own key must be a single-Region key in the same Region
         * as the Workspace. If that key is outside the Workspace's AWS account, it can be attached
         * only by updating an active Workspace. On that platform the key is validated against this
         * Workspace when it is attached, so a key-policy problem is reported as an error on this
         * request. This field is write-once: once a key is attached to a Workspace it cannot be
         * detached or replaced. To rotate key material, rotate the underlying key on your cloud
         * KMS; the `external_key_id` stays the same.
         */
        fun externalKeyId(externalKeyId: String) = apply { body.externalKeyId(externalKeyId) }

        /**
         * Sets [Builder.externalKeyId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalKeyId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun externalKeyId(externalKeyId: JsonField<String>) = apply {
            body.externalKeyId(externalKeyId)
        }

        /**
         * Changes to where the Workspace's retained inference data and transcript copies go, and to
         * whether Anthropic's human review applies. Requires the `efs-2026-10-01` `anthropic-beta`
         * value. An omitted member is unchanged. Cannot be null. To set this field, use an OAuth
         * token or an API key that belongs to a user or a service account. An Admin API key can
         * only set `safeguards_storage` to `none`, and only if the organization is on zero data
         * retention and the change doesn't detach storage.
         */
        fun inferenceDataPrivacy(inferenceDataPrivacy: BetaInferenceDataPrivacyUpdateParam?) =
            apply {
                body.inferenceDataPrivacy(inferenceDataPrivacy)
            }

        /**
         * Alias for calling [Builder.inferenceDataPrivacy] with
         * `inferenceDataPrivacy.orElse(null)`.
         */
        fun inferenceDataPrivacy(
            inferenceDataPrivacy: Optional<BetaInferenceDataPrivacyUpdateParam>
        ) = inferenceDataPrivacy(inferenceDataPrivacy.getOrNull())

        /**
         * Sets [Builder.inferenceDataPrivacy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inferenceDataPrivacy] with a well-typed
         * [BetaInferenceDataPrivacyUpdateParam] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun inferenceDataPrivacy(
            inferenceDataPrivacy: JsonField<BetaInferenceDataPrivacyUpdateParam>
        ) = apply { body.inferenceDataPrivacy(inferenceDataPrivacy) }

        /** Name of the Workspace. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /** User-defined tags as string key-value pairs. Keys may not begin with `anthropic`. */
        fun tags(tags: Tags?) = apply { body.tags(tags) }

        /** Alias for calling [Builder.tags] with `tags.orElse(null)`. */
        fun tags(tags: Optional<Tags>) = tags(tags.getOrNull())

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed [Tags] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tags(tags: JsonField<Tags>) = apply { body.tags(tags) }

        /**
         * ID of a user profile to attach to the Workspace. Every inference request through the
         * Workspace must then name this user profile; the API rejects a request that names none or
         * a different one. Once set, it can't be replaced or removed (sending the same ID again
         * changes nothing), and the user profile can't be deleted until every Workspace that has it
         * is archived. It can't be set on a Workspace whose External Key isn't bound to this user
         * profile. The default Workspace can't have a user profile.
         */
        fun userProfileId(userProfileId: String) = apply { body.userProfileId(userProfileId) }

        /**
         * Sets [Builder.userProfileId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userProfileId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun userProfileId(userProfileId: JsonField<String>) = apply {
            body.userProfileId(userProfileId)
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
         * Returns an immutable instance of [WorkspaceUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): WorkspaceUpdateParams =
            WorkspaceUpdateParams(
                workspaceId,
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> workspaceId ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put("anthropic-beta", it.joinToString(","))
                    }
                }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.workspaces.update",
            route = "/v1/organizations/workspaces/{workspace_id}",
            attributes = mapOf("anthropic.organization.workspace.id" to _pathParam(0)),
        )

    /** Partial update — omitted fields are unchanged. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val dataResidency: JsonField<BetaDataResidencyUpdateConfig>,
        private val displayColor: JsonField<String>,
        private val externalKeyId: JsonField<String>,
        private val inferenceDataPrivacy: JsonField<BetaInferenceDataPrivacyUpdateParam>,
        private val name: JsonField<String>,
        private val tags: JsonField<Tags>,
        private val userProfileId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("data_residency")
            @ExcludeMissing
            dataResidency: JsonField<BetaDataResidencyUpdateConfig> = JsonMissing.of(),
            @JsonProperty("display_color")
            @ExcludeMissing
            displayColor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("external_key_id")
            @ExcludeMissing
            externalKeyId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("inference_data_privacy")
            @ExcludeMissing
            inferenceDataPrivacy: JsonField<BetaInferenceDataPrivacyUpdateParam> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tags") @ExcludeMissing tags: JsonField<Tags> = JsonMissing.of(),
            @JsonProperty("user_profile_id")
            @ExcludeMissing
            userProfileId: JsonField<String> = JsonMissing.of(),
        ) : this(
            dataResidency,
            displayColor,
            externalKeyId,
            inferenceDataPrivacy,
            name,
            tags,
            userProfileId,
            mutableMapOf(),
        )

        /**
         * Data residency configuration for the workspace.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun dataResidency(): Optional<BetaDataResidencyUpdateConfig> =
            dataResidency.getOptional("data_residency")

        /**
         * Hex color code representing the Workspace in the Anthropic Console.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun displayColor(): Optional<String> = displayColor.getOptional("display_color")

        /**
         * ID of the customer-managed encryption key (CMEK) configuration to use for this Workspace.
         * Setting this field requires CMEK to be enabled for your organization. When set, data
         * stored for this Workspace is encrypted with the referenced key. Create key configurations
         * with the External Keys API. On Claude Platform on AWS the value for an AWS KMS key is the
         * key's ARN, and your organization's own key must be a single-Region key in the same Region
         * as the Workspace. If that key is outside the Workspace's AWS account, it can be attached
         * only by updating an active Workspace. On that platform the key is validated against this
         * Workspace when it is attached, so a key-policy problem is reported as an error on this
         * request. This field is write-once: once a key is attached to a Workspace it cannot be
         * detached or replaced. To rotate key material, rotate the underlying key on your cloud
         * KMS; the `external_key_id` stays the same.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun externalKeyId(): Optional<String> = externalKeyId.getOptional("external_key_id")

        /**
         * Changes to where the Workspace's retained inference data and transcript copies go, and to
         * whether Anthropic's human review applies. Requires the `efs-2026-10-01` `anthropic-beta`
         * value. An omitted member is unchanged. Cannot be null. To set this field, use an OAuth
         * token or an API key that belongs to a user or a service account. An Admin API key can
         * only set `safeguards_storage` to `none`, and only if the organization is on zero data
         * retention and the change doesn't detach storage.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun inferenceDataPrivacy(): Optional<BetaInferenceDataPrivacyUpdateParam> =
            inferenceDataPrivacy.getOptional("inference_data_privacy")

        /**
         * Name of the Workspace.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * User-defined tags as string key-value pairs. Keys may not begin with `anthropic`.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tags(): Optional<Tags> = tags.getOptional("tags")

        /**
         * ID of a user profile to attach to the Workspace. Every inference request through the
         * Workspace must then name this user profile; the API rejects a request that names none or
         * a different one. Once set, it can't be replaced or removed (sending the same ID again
         * changes nothing), and the user profile can't be deleted until every Workspace that has it
         * is archived. It can't be set on a Workspace whose External Key isn't bound to this user
         * profile. The default Workspace can't have a user profile.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun userProfileId(): Optional<String> = userProfileId.getOptional("user_profile_id")

        /**
         * Returns the raw JSON value of [dataResidency].
         *
         * Unlike [dataResidency], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("data_residency")
        @ExcludeMissing
        fun _dataResidency(): JsonField<BetaDataResidencyUpdateConfig> = dataResidency

        /**
         * Returns the raw JSON value of [displayColor].
         *
         * Unlike [displayColor], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("display_color")
        @ExcludeMissing
        fun _displayColor(): JsonField<String> = displayColor

        /**
         * Returns the raw JSON value of [externalKeyId].
         *
         * Unlike [externalKeyId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("external_key_id")
        @ExcludeMissing
        fun _externalKeyId(): JsonField<String> = externalKeyId

        /**
         * Returns the raw JSON value of [inferenceDataPrivacy].
         *
         * Unlike [inferenceDataPrivacy], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("inference_data_privacy")
        @ExcludeMissing
        fun _inferenceDataPrivacy(): JsonField<BetaInferenceDataPrivacyUpdateParam> =
            inferenceDataPrivacy

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [tags].
         *
         * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<Tags> = tags

        /**
         * Returns the raw JSON value of [userProfileId].
         *
         * Unlike [userProfileId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("user_profile_id")
        @ExcludeMissing
        fun _userProfileId(): JsonField<String> = userProfileId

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var dataResidency: JsonField<BetaDataResidencyUpdateConfig> = JsonMissing.of()
            private var displayColor: JsonField<String> = JsonMissing.of()
            private var externalKeyId: JsonField<String> = JsonMissing.of()
            private var inferenceDataPrivacy: JsonField<BetaInferenceDataPrivacyUpdateParam> =
                JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var tags: JsonField<Tags> = JsonMissing.of()
            private var userProfileId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                dataResidency = body.dataResidency
                displayColor = body.displayColor
                externalKeyId = body.externalKeyId
                inferenceDataPrivacy = body.inferenceDataPrivacy
                name = body.name
                tags = body.tags
                userProfileId = body.userProfileId
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Data residency configuration for the workspace. */
            fun dataResidency(dataResidency: BetaDataResidencyUpdateConfig?) =
                dataResidency(JsonField.ofNullable(dataResidency))

            /** Alias for calling [Builder.dataResidency] with `dataResidency.orElse(null)`. */
            fun dataResidency(dataResidency: Optional<BetaDataResidencyUpdateConfig>) =
                dataResidency(dataResidency.getOrNull())

            /**
             * Sets [Builder.dataResidency] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dataResidency] with a well-typed
             * [BetaDataResidencyUpdateConfig] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun dataResidency(dataResidency: JsonField<BetaDataResidencyUpdateConfig>) = apply {
                this.dataResidency = dataResidency
            }

            /** Hex color code representing the Workspace in the Anthropic Console. */
            fun displayColor(displayColor: String) = displayColor(JsonField.of(displayColor))

            /**
             * Sets [Builder.displayColor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.displayColor] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun displayColor(displayColor: JsonField<String>) = apply {
                this.displayColor = displayColor
            }

            /**
             * ID of the customer-managed encryption key (CMEK) configuration to use for this
             * Workspace. Setting this field requires CMEK to be enabled for your organization. When
             * set, data stored for this Workspace is encrypted with the referenced key. Create key
             * configurations with the External Keys API. On Claude Platform on AWS the value for an
             * AWS KMS key is the key's ARN, and your organization's own key must be a single-Region
             * key in the same Region as the Workspace. If that key is outside the Workspace's AWS
             * account, it can be attached only by updating an active Workspace. On that platform
             * the key is validated against this Workspace when it is attached, so a key-policy
             * problem is reported as an error on this request. This field is write-once: once a key
             * is attached to a Workspace it cannot be detached or replaced. To rotate key material,
             * rotate the underlying key on your cloud KMS; the `external_key_id` stays the same.
             */
            fun externalKeyId(externalKeyId: String) = externalKeyId(JsonField.of(externalKeyId))

            /**
             * Sets [Builder.externalKeyId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.externalKeyId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun externalKeyId(externalKeyId: JsonField<String>) = apply {
                this.externalKeyId = externalKeyId
            }

            /**
             * Changes to where the Workspace's retained inference data and transcript copies go,
             * and to whether Anthropic's human review applies. Requires the `efs-2026-10-01`
             * `anthropic-beta` value. An omitted member is unchanged. Cannot be null. To set this
             * field, use an OAuth token or an API key that belongs to a user or a service account.
             * An Admin API key can only set `safeguards_storage` to `none`, and only if the
             * organization is on zero data retention and the change doesn't detach storage.
             */
            fun inferenceDataPrivacy(inferenceDataPrivacy: BetaInferenceDataPrivacyUpdateParam?) =
                inferenceDataPrivacy(JsonField.ofNullable(inferenceDataPrivacy))

            /**
             * Alias for calling [Builder.inferenceDataPrivacy] with
             * `inferenceDataPrivacy.orElse(null)`.
             */
            fun inferenceDataPrivacy(
                inferenceDataPrivacy: Optional<BetaInferenceDataPrivacyUpdateParam>
            ) = inferenceDataPrivacy(inferenceDataPrivacy.getOrNull())

            /**
             * Sets [Builder.inferenceDataPrivacy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.inferenceDataPrivacy] with a well-typed
             * [BetaInferenceDataPrivacyUpdateParam] value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun inferenceDataPrivacy(
                inferenceDataPrivacy: JsonField<BetaInferenceDataPrivacyUpdateParam>
            ) = apply { this.inferenceDataPrivacy = inferenceDataPrivacy }

            /** Name of the Workspace. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** User-defined tags as string key-value pairs. Keys may not begin with `anthropic`. */
            fun tags(tags: Tags?) = tags(JsonField.ofNullable(tags))

            /** Alias for calling [Builder.tags] with `tags.orElse(null)`. */
            fun tags(tags: Optional<Tags>) = tags(tags.getOrNull())

            /**
             * Sets [Builder.tags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tags] with a well-typed [Tags] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun tags(tags: JsonField<Tags>) = apply { this.tags = tags }

            /**
             * ID of a user profile to attach to the Workspace. Every inference request through the
             * Workspace must then name this user profile; the API rejects a request that names none
             * or a different one. Once set, it can't be replaced or removed (sending the same ID
             * again changes nothing), and the user profile can't be deleted until every Workspace
             * that has it is archived. It can't be set on a Workspace whose External Key isn't
             * bound to this user profile. The default Workspace can't have a user profile.
             */
            fun userProfileId(userProfileId: String) = userProfileId(JsonField.of(userProfileId))

            /**
             * Sets [Builder.userProfileId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userProfileId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun userProfileId(userProfileId: JsonField<String>) = apply {
                this.userProfileId = userProfileId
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
             */
            fun build(): Body =
                Body(
                    dataResidency,
                    displayColor,
                    externalKeyId,
                    inferenceDataPrivacy,
                    name,
                    tags,
                    userProfileId,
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

            dataResidency().ifPresent { it.validate() }
            displayColor()
            externalKeyId()
            inferenceDataPrivacy().ifPresent { it.validate() }
            name()
            tags().ifPresent { it.validate() }
            userProfileId()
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
            (dataResidency.asKnown().getOrNull()?.validity() ?: 0) +
                (if (displayColor.asKnown().isPresent) 1 else 0) +
                (if (externalKeyId.asKnown().isPresent) 1 else 0) +
                (inferenceDataPrivacy.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (tags.asKnown().getOrNull()?.validity() ?: 0) +
                (if (userProfileId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                dataResidency == other.dataResidency &&
                displayColor == other.displayColor &&
                externalKeyId == other.externalKeyId &&
                inferenceDataPrivacy == other.inferenceDataPrivacy &&
                name == other.name &&
                tags == other.tags &&
                userProfileId == other.userProfileId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                dataResidency,
                displayColor,
                externalKeyId,
                inferenceDataPrivacy,
                name,
                tags,
                userProfileId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{dataResidency=$dataResidency, displayColor=$displayColor, externalKeyId=$externalKeyId, inferenceDataPrivacy=$inferenceDataPrivacy, name=$name, tags=$tags, userProfileId=$userProfileId, additionalProperties=$additionalProperties}"
    }

    /** User-defined tags as string key-value pairs. Keys may not begin with `anthropic`. */
    class Tags
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Tags]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Tags]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(tags: Tags) = apply {
                additionalProperties = tags.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Tags].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Tags = Tags(additionalProperties.toImmutable())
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
        fun validate(): Tags = apply {
            if (validated) {
                return@apply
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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Tags && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Tags{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WorkspaceUpdateParams &&
            workspaceId == other.workspaceId &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(workspaceId, betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "WorkspaceUpdateParams{workspaceId=$workspaceId, betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

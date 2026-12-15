package com.anthropic.models.organization.plugins.installationsettings

import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Remove an organization-owned Plugin's own installation setting for the whole organization or for
 * one RBAC Group.
 *
 * Removing the `organization` target returns the Plugin to its marketplace's default installation
 * setting and leaves the groups' settings in place. Removing a group's setting makes the group's
 * members fall back to the Plugin's organization-wide setting or to the settings of their other
 * groups.
 *
 * A target that holds no setting of its own returns 404 (a Plugin that already inherits its
 * marketplace's default holds no `organization` setting), and so does a member-owned Plugin.
 *
 * A removal counts as one of the Plugin's installation-setting writes: send all of those writes one
 * at a time. If several arrive for the same Plugin at the same time, the server handles them one
 * after another and can answer some of them with `503` and `x-should-retry: true` instead of
 * applying them; wait a second or two and send the removal again. A `404` on the repeat means the
 * setting is already gone.
 *
 * **Accepted credentials:** an Admin API key with the `write:plugins` scope.
 *
 * **Rate limit:** 60 requests per minute per organization, shared by all Plugins API requests that
 * create, change, or delete something.
 *
 * The `anthropic-beta: ce-plugins-2026-09-01` header is accepted but not required. A request
 * without it must send `anthropic-version`. The Plugins API is available to Claude Enterprise
 * organizations only. It is not available to Claude Platform (Claude Console) organizations, or to
 * organizations with HIPAA readiness enabled.
 */
class InstallationSettingRemoveParams
private constructor(
    private val pluginId: String,
    private val target: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
    private val additionalBodyProperties: Map<String, JsonValue>,
) : Params {

    /** ID of the Plugin (prefixed `plugin_`). */
    fun pluginId(): String = pluginId

    /**
     * The target whose own setting is removed: the literal `organization` for the Plugin's
     * organization-wide setting, or an RBAC Group's ID (prefixed `rbac_group_`) for that group's
     * own setting. Removing the `organization` setting returns the Plugin to its marketplace's
     * default.
     */
    fun target(): Optional<String> = Optional.ofNullable(target)

    /** Additional body properties to send with the request. */
    fun _additionalBodyProperties(): Map<String, JsonValue> = additionalBodyProperties

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [InstallationSettingRemoveParams].
         *
         * The following fields are required:
         * ```java
         * .pluginId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [InstallationSettingRemoveParams]. */
    class Builder internal constructor() {

        private var pluginId: String? = null
        private var target: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()
        private var additionalBodyProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(installationSettingRemoveParams: InstallationSettingRemoveParams) =
            apply {
                pluginId = installationSettingRemoveParams.pluginId
                target = installationSettingRemoveParams.target
                additionalHeaders = installationSettingRemoveParams.additionalHeaders.toBuilder()
                additionalQueryParams =
                    installationSettingRemoveParams.additionalQueryParams.toBuilder()
                additionalBodyProperties =
                    installationSettingRemoveParams.additionalBodyProperties.toMutableMap()
            }

        /** ID of the Plugin (prefixed `plugin_`). */
        fun pluginId(pluginId: String) = apply { this.pluginId = pluginId }

        /**
         * The target whose own setting is removed: the literal `organization` for the Plugin's
         * organization-wide setting, or an RBAC Group's ID (prefixed `rbac_group_`) for that
         * group's own setting. Removing the `organization` setting returns the Plugin to its
         * marketplace's default.
         */
        fun target(target: String?) = apply { this.target = target }

        /** Alias for calling [Builder.target] with `target.orElse(null)`. */
        fun target(target: Optional<String>) = target(target.getOrNull())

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

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            this.additionalBodyProperties.clear()
            putAllAdditionalBodyProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            additionalBodyProperties.put(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                this.additionalBodyProperties.putAll(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply {
            additionalBodyProperties.remove(key)
        }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalBodyProperty)
        }

        /**
         * Returns an immutable instance of [InstallationSettingRemoveParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .pluginId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): InstallationSettingRemoveParams =
            InstallationSettingRemoveParams(
                checkRequired("pluginId", pluginId),
                target,
                additionalHeaders.build(),
                additionalQueryParams.build(),
                additionalBodyProperties.toImmutable(),
            )
    }

    fun _body(): Optional<Map<String, JsonValue>> =
        Optional.ofNullable(additionalBodyProperties.ifEmpty { null })

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> pluginId
            1 -> target ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.plugins.installation_settings.remove",
            route = "/v1/organizations/plugins/{plugin_id}/installation_settings/{target}",
            attributes =
                mapOf(
                    "anthropic.organization.plugin.id" to _pathParam(0),
                    "anthropic.organization.plugin.installation_setting.id" to _pathParam(1),
                ),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is InstallationSettingRemoveParams &&
            pluginId == other.pluginId &&
            target == other.target &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams &&
            additionalBodyProperties == other.additionalBodyProperties
    }

    override fun hashCode(): Int =
        Objects.hash(
            pluginId,
            target,
            additionalHeaders,
            additionalQueryParams,
            additionalBodyProperties,
        )

    override fun toString() =
        "InstallationSettingRemoveParams{pluginId=$pluginId, target=$target, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams, additionalBodyProperties=$additionalBodyProperties}"
}

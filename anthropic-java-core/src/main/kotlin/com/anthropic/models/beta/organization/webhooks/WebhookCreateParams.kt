package com.anthropic.models.beta.organization.webhooks

import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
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

/**
 * Create an organization webhook endpoint.
 *
 * An organization webhook endpoint belongs to the organization rather than to one of its
 * workspaces. An organization can have at most 32 organization webhook endpoints, enabled or
 * disabled.
 *
 * The response includes the endpoint's signing secret. No read returns it, so store it when you
 * receive it.
 *
 * Every request must include the beta header `anthropic-beta: webhooks-2026-10-07`. A request
 * without it returns `404`, exactly as if this API did not exist. Anthropic turns organization
 * webhook endpoints on for each organization; until yours is on, requests also return `404`.
 * Organization webhook endpoints are in beta and are not available to organizations with HIPAA
 * readiness enabled.
 */
class WebhookCreateParams
private constructor(
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** This endpoint is in beta: requests must send `webhooks-2026-10-07` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * The event types to deliver to the endpoint. Must list at least one.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun enabledEvents(): List<EnabledEvent> = body.enabledEvents()

    /**
     * The HTTPS URL that deliveries are sent to.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun url(): String = body.url()

    /**
     * Notes about the endpoint.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * A short label for the endpoint.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * Returns the raw JSON value of [enabledEvents].
     *
     * Unlike [enabledEvents], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enabledEvents(): JsonField<List<EnabledEvent>> = body._enabledEvents()

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _url(): JsonField<String> = body._url()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [WebhookCreateParams].
         *
         * The following fields are required:
         * ```java
         * .enabledEvents()
         * .url()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [WebhookCreateParams]. */
    class Builder internal constructor() {

        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(webhookCreateParams: WebhookCreateParams) = apply {
            betas = webhookCreateParams.betas?.toMutableList()
            body = webhookCreateParams.body.toBuilder()
            additionalHeaders = webhookCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = webhookCreateParams.additionalQueryParams.toBuilder()
        }

        /** This endpoint is in beta: requests must send `webhooks-2026-10-07` in this header. */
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
         * - [enabledEvents]
         * - [url]
         * - [description]
         * - [name]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** The event types to deliver to the endpoint. Must list at least one. */
        fun enabledEvents(enabledEvents: List<EnabledEvent>) = apply {
            body.enabledEvents(enabledEvents)
        }

        /**
         * Sets [Builder.enabledEvents] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabledEvents] with a well-typed `List<EnabledEvent>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun enabledEvents(enabledEvents: JsonField<List<EnabledEvent>>) = apply {
            body.enabledEvents(enabledEvents)
        }

        /**
         * Adds a single [EnabledEvent] to [enabledEvents].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEnabledEvent(enabledEvent: EnabledEvent) = apply {
            body.addEnabledEvent(enabledEvent)
        }

        /** The HTTPS URL that deliveries are sent to. */
        fun url(url: String) = apply { body.url(url) }

        /**
         * Sets [Builder.url] to an arbitrary JSON value.
         *
         * You should usually call [Builder.url] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun url(url: JsonField<String>) = apply { body.url(url) }

        /** Notes about the endpoint. */
        fun description(description: String) = apply { body.description(description) }

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        /** A short label for the endpoint. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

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
         * Returns an immutable instance of [WebhookCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .enabledEvents()
         * .url()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): WebhookCreateParams =
            WebhookCreateParams(
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("webhooks-2026-10-07") - it) }
                                .joinToString(","),
                        )
                    }
                }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.webhooks.create",
            route = "/v1/organizations/webhooks",
        )

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val enabledEvents: JsonField<List<EnabledEvent>>,
        private val url: JsonField<String>,
        private val description: JsonField<String>,
        private val name: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("enabled_events")
            @ExcludeMissing
            enabledEvents: JsonField<List<EnabledEvent>> = JsonMissing.of(),
            @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        ) : this(enabledEvents, url, description, name, mutableMapOf())

        /**
         * The event types to deliver to the endpoint. Must list at least one.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun enabledEvents(): List<EnabledEvent> = enabledEvents.getRequired("enabled_events")

        /**
         * The HTTPS URL that deliveries are sent to.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun url(): String = url.getRequired("url")

        /**
         * Notes about the endpoint.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * A short label for the endpoint.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Returns the raw JSON value of [enabledEvents].
         *
         * Unlike [enabledEvents], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("enabled_events")
        @ExcludeMissing
        fun _enabledEvents(): JsonField<List<EnabledEvent>> = enabledEvents

        /**
         * Returns the raw JSON value of [url].
         *
         * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .enabledEvents()
             * .url()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var enabledEvents: JsonField<MutableList<EnabledEvent>>? = null
            private var url: JsonField<String>? = null
            private var description: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                enabledEvents =
                    body.enabledEvents.map { it.toMutableList() }.takeUnless { it.isMissing() }
                url = body.url
                description = body.description
                name = body.name
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** The event types to deliver to the endpoint. Must list at least one. */
            fun enabledEvents(enabledEvents: List<EnabledEvent>) =
                enabledEvents(JsonField.of(enabledEvents))

            /**
             * Sets [Builder.enabledEvents] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabledEvents] with a well-typed
             * `List<EnabledEvent>` value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun enabledEvents(enabledEvents: JsonField<List<EnabledEvent>>) = apply {
                this.enabledEvents = enabledEvents.map { it.toMutableList() }
            }

            /**
             * Adds a single [EnabledEvent] to [enabledEvents].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEnabledEvent(enabledEvent: EnabledEvent) = apply {
                enabledEvents =
                    (enabledEvents ?: JsonField.of(mutableListOf())).also {
                        checkKnown("enabledEvents", it).add(enabledEvent)
                    }
            }

            /** The HTTPS URL that deliveries are sent to. */
            fun url(url: String) = url(JsonField.of(url))

            /**
             * Sets [Builder.url] to an arbitrary JSON value.
             *
             * You should usually call [Builder.url] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun url(url: JsonField<String>) = apply { this.url = url }

            /** Notes about the endpoint. */
            fun description(description: String) = description(JsonField.of(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            /** A short label for the endpoint. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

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
             *
             * The following fields are required:
             * ```java
             * .enabledEvents()
             * .url()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("enabledEvents", enabledEvents).map { it.toImmutable() },
                    checkRequired("url", url),
                    description,
                    name,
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

            enabledEvents().forEach { it.validate() }
            url()
            description()
            name()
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
            (enabledEvents.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (url.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                enabledEvents == other.enabledEvents &&
                url == other.url &&
                description == other.description &&
                name == other.name &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(enabledEvents, url, description, name, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{enabledEvents=$enabledEvents, url=REDACTED, description=$description, name=$name, additionalProperties=$additionalProperties}"
    }

    class EnabledEvent private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val EXTERNAL_KEY_FAILED = EnabledEvent(JsonField.of("external_key.failed"))

            @JvmField
            val EXTERNAL_KEY_RECOVERED = EnabledEvent(JsonField.of("external_key.recovered"))

            @JvmField
            val EXTERNAL_STORAGE_FAILED = EnabledEvent(JsonField.of("external_storage.failed"))

            @JvmField
            val EXTERNAL_STORAGE_RECOVERED =
                EnabledEvent(JsonField.of("external_storage.recovered"))

            @JvmField
            val USER_PROFILE_ENFORCEMENT_ACTION_OPENED =
                EnabledEvent(JsonField.of("user_profile.enforcement_action_opened"))

            @JvmField
            val USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED =
                EnabledEvent(JsonField.of("user_profile.enforcement_action_resolved"))

            @JvmField
            val USER_PROFILE_PROGRAM_STATUS_UPDATED =
                EnabledEvent(JsonField.of("user_profile.program_status_updated"))

            @JvmStatic
            fun of(value: String): EnabledEvent =
                // Intern known values so `==` works
                when (value) {
                    "external_key.failed" -> EXTERNAL_KEY_FAILED
                    "external_key.recovered" -> EXTERNAL_KEY_RECOVERED
                    "external_storage.failed" -> EXTERNAL_STORAGE_FAILED
                    "external_storage.recovered" -> EXTERNAL_STORAGE_RECOVERED
                    "user_profile.enforcement_action_opened" ->
                        USER_PROFILE_ENFORCEMENT_ACTION_OPENED
                    "user_profile.enforcement_action_resolved" ->
                        USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED
                    "user_profile.program_status_updated" -> USER_PROFILE_PROGRAM_STATUS_UPDATED
                    else -> EnabledEvent(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): EnabledEvent =
                value.asString().getOrNull()?.let { of(it) } ?: EnabledEvent(value)
        }

        /** An enum containing [EnabledEvent]'s known values. */
        enum class Known {
            EXTERNAL_KEY_FAILED,
            EXTERNAL_KEY_RECOVERED,
            EXTERNAL_STORAGE_FAILED,
            EXTERNAL_STORAGE_RECOVERED,
            USER_PROFILE_ENFORCEMENT_ACTION_OPENED,
            USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED,
            USER_PROFILE_PROGRAM_STATUS_UPDATED,
        }

        /**
         * An enum containing [EnabledEvent]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EnabledEvent] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            EXTERNAL_KEY_FAILED,
            EXTERNAL_KEY_RECOVERED,
            EXTERNAL_STORAGE_FAILED,
            EXTERNAL_STORAGE_RECOVERED,
            USER_PROFILE_ENFORCEMENT_ACTION_OPENED,
            USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED,
            USER_PROFILE_PROGRAM_STATUS_UPDATED,
            /**
             * An enum member indicating that [EnabledEvent] was instantiated with an unknown value.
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
                EXTERNAL_KEY_FAILED -> Value.EXTERNAL_KEY_FAILED
                EXTERNAL_KEY_RECOVERED -> Value.EXTERNAL_KEY_RECOVERED
                EXTERNAL_STORAGE_FAILED -> Value.EXTERNAL_STORAGE_FAILED
                EXTERNAL_STORAGE_RECOVERED -> Value.EXTERNAL_STORAGE_RECOVERED
                USER_PROFILE_ENFORCEMENT_ACTION_OPENED ->
                    Value.USER_PROFILE_ENFORCEMENT_ACTION_OPENED
                USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED ->
                    Value.USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED
                USER_PROFILE_PROGRAM_STATUS_UPDATED -> Value.USER_PROFILE_PROGRAM_STATUS_UPDATED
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
                EXTERNAL_KEY_FAILED -> Known.EXTERNAL_KEY_FAILED
                EXTERNAL_KEY_RECOVERED -> Known.EXTERNAL_KEY_RECOVERED
                EXTERNAL_STORAGE_FAILED -> Known.EXTERNAL_STORAGE_FAILED
                EXTERNAL_STORAGE_RECOVERED -> Known.EXTERNAL_STORAGE_RECOVERED
                USER_PROFILE_ENFORCEMENT_ACTION_OPENED ->
                    Known.USER_PROFILE_ENFORCEMENT_ACTION_OPENED
                USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED ->
                    Known.USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED
                USER_PROFILE_PROGRAM_STATUS_UPDATED -> Known.USER_PROFILE_PROGRAM_STATUS_UPDATED
                else -> throw AnthropicInvalidDataException("Unknown EnabledEvent: $value")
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
        fun validate(): EnabledEvent = apply {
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

            return other is EnabledEvent && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WebhookCreateParams &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "WebhookCreateParams{betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

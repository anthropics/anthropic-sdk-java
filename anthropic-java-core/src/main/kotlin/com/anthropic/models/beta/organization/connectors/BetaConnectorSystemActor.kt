package com.anthropic.models.beta.organization.connectors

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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** An automated Anthropic process, acting without a member or an API key. */
class BetaConnectorSystemActor
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val service: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("service") @ExcludeMissing service: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(service, type, mutableMapOf())

    /**
     * Which Anthropic process acted: `default-connectors`, which adds an organization's default
     * connectors, or `connector-migration`, which turned the organization's earlier Google
     * integrations (Gmail, Google Calendar, Google Drive) into connectors. Always set on a
     * Connector.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun service(): Optional<String> = service.getOptional("service")

    /**
     * Actor type. Always `system_actor`.
     *
     * Expected to always return the following:
     * ```java
     * JsonValue.from("system_actor")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [service].
     *
     * Unlike [service], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("service") @ExcludeMissing fun _service(): JsonField<String> = service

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
         * Returns a mutable builder for constructing an instance of [BetaConnectorSystemActor].
         *
         * The following fields are required:
         * ```java
         * .service()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaConnectorSystemActor] with the required [service]
         * set to the given value.
         */
        @JvmStatic fun of(service: String?) = builder().service(service).build()

        /** Alias for calling [of] with `service.orElse(null)`. */
        @JvmStatic fun of(service: Optional<String>) = of(service.getOrNull())
    }

    /** A builder for [BetaConnectorSystemActor]. */
    class Builder internal constructor() {

        private var service: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("system_actor")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaConnectorSystemActor: BetaConnectorSystemActor) = apply {
            service = betaConnectorSystemActor.service
            type = betaConnectorSystemActor.type
            additionalProperties = betaConnectorSystemActor.additionalProperties.toMutableMap()
        }

        /**
         * Which Anthropic process acted: `default-connectors`, which adds an organization's default
         * connectors, or `connector-migration`, which turned the organization's earlier Google
         * integrations (Gmail, Google Calendar, Google Drive) into connectors. Always set on a
         * Connector.
         */
        fun service(service: String?) = service(JsonField.ofNullable(service))

        /** Alias for calling [Builder.service] with `service.orElse(null)`. */
        fun service(service: Optional<String>) = service(service.getOrNull())

        /**
         * Sets [Builder.service] to an arbitrary JSON value.
         *
         * You should usually call [Builder.service] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun service(service: JsonField<String>) = apply { this.service = service }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("system_actor")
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
         * Returns an immutable instance of [BetaConnectorSystemActor].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaConnectorSystemActor =
            BetaConnectorSystemActor(
                checkRequired("service", service),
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
    fun validate(): BetaConnectorSystemActor = apply {
        if (validated) {
            return@apply
        }

        service()
        _type().let {
            if (it != JsonValue.from("system_actor")) {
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
        (if (service.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("system_actor")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnectorSystemActor &&
            service == other.service &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(service, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaConnectorSystemActor{service=$service, type=$type, additionalProperties=$additionalProperties}"
}

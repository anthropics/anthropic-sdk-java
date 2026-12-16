package com.anthropic.models.organization.telemetrydestinations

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
import kotlin.jvm.optionals.getOrNull

/**
 * The API doesn't deliver anything to the telemetry destination.
 *
 * Spans produced while it is disabled aren't delivered later.
 */
class TelemetryDestinationStateDisabled
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val reason: JsonField<TelemetryDestinationDisabledReason>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("reason")
        @ExcludeMissing
        reason: JsonField<TelemetryDestinationDisabledReason> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(reason, type, mutableMapOf())

    /**
     * Whether a caller or the API disabled the destination and, when the API did, why. Read-only.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun reason(): TelemetryDestinationDisabledReason = reason.getRequired("reason")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("disabled")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason")
    @ExcludeMissing
    fun _reason(): JsonField<TelemetryDestinationDisabledReason> = reason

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
         * [TelemetryDestinationStateDisabled].
         *
         * The following fields are required:
         * ```java
         * .reason()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [TelemetryDestinationStateDisabled] with the required
         * [reason] set to the given value.
         */
        @JvmStatic
        fun of(reason: TelemetryDestinationDisabledReason) = builder().reason(reason).build()

        /** Alias for calling [of] with `TelemetryDestinationDisabledReason.ofCaller(caller)`. */
        @JvmStatic
        fun of(caller: TelemetryDestinationDisabledReasonCaller) =
            of(TelemetryDestinationDisabledReason.ofCaller(caller))

        /**
         * Alias for calling [of] with
         * `TelemetryDestinationDisabledReason.ofSustainedFailure(sustainedFailure)`.
         */
        @JvmStatic
        fun of(sustainedFailure: TelemetryDestinationDisabledReasonSustainedFailure) =
            of(TelemetryDestinationDisabledReason.ofSustainedFailure(sustainedFailure))

        /**
         * Alias for calling [of] with
         * `TelemetryDestinationDisabledReason.ofInvalidAddress(invalidAddress)`.
         */
        @JvmStatic
        fun of(invalidAddress: TelemetryDestinationDisabledReasonInvalidAddress) =
            of(TelemetryDestinationDisabledReason.ofInvalidAddress(invalidAddress))

        /**
         * Alias for calling [of] with `TelemetryDestinationDisabledReason.ofRedirect(redirect)`.
         */
        @JvmStatic
        fun of(redirect: TelemetryDestinationDisabledReasonRedirect) =
            of(TelemetryDestinationDisabledReason.ofRedirect(redirect))
    }

    /** A builder for [TelemetryDestinationStateDisabled]. */
    class Builder internal constructor() {

        private var reason: JsonField<TelemetryDestinationDisabledReason>? = null
        private var type: JsonValue = JsonValue.from("disabled")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(telemetryDestinationStateDisabled: TelemetryDestinationStateDisabled) =
            apply {
                reason = telemetryDestinationStateDisabled.reason
                type = telemetryDestinationStateDisabled.type
                additionalProperties =
                    telemetryDestinationStateDisabled.additionalProperties.toMutableMap()
            }

        /**
         * Whether a caller or the API disabled the destination and, when the API did, why.
         * Read-only.
         */
        fun reason(reason: TelemetryDestinationDisabledReason) = reason(JsonField.of(reason))

        /**
         * Sets [Builder.reason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reason] with a well-typed
         * [TelemetryDestinationDisabledReason] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun reason(reason: JsonField<TelemetryDestinationDisabledReason>) = apply {
            this.reason = reason
        }

        /**
         * Alias for calling [reason] with `TelemetryDestinationDisabledReason.ofCaller(caller)`.
         */
        fun reason(caller: TelemetryDestinationDisabledReasonCaller) =
            reason(TelemetryDestinationDisabledReason.ofCaller(caller))

        /**
         * Alias for calling [reason] with
         * `TelemetryDestinationDisabledReason.ofSustainedFailure(sustainedFailure)`.
         */
        fun reason(sustainedFailure: TelemetryDestinationDisabledReasonSustainedFailure) =
            reason(TelemetryDestinationDisabledReason.ofSustainedFailure(sustainedFailure))

        /**
         * Alias for calling [reason] with
         * `TelemetryDestinationDisabledReason.ofInvalidAddress(invalidAddress)`.
         */
        fun reason(invalidAddress: TelemetryDestinationDisabledReasonInvalidAddress) =
            reason(TelemetryDestinationDisabledReason.ofInvalidAddress(invalidAddress))

        /**
         * Alias for calling [reason] with
         * `TelemetryDestinationDisabledReason.ofRedirect(redirect)`.
         */
        fun reason(redirect: TelemetryDestinationDisabledReasonRedirect) =
            reason(TelemetryDestinationDisabledReason.ofRedirect(redirect))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("disabled")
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
         * Returns an immutable instance of [TelemetryDestinationStateDisabled].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .reason()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TelemetryDestinationStateDisabled =
            TelemetryDestinationStateDisabled(
                checkRequired("reason", reason),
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
    fun validate(): TelemetryDestinationStateDisabled = apply {
        if (validated) {
            return@apply
        }

        reason().validate()
        _type().let {
            if (it != JsonValue.from("disabled")) {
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
        (reason.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("disabled")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TelemetryDestinationStateDisabled &&
            reason == other.reason &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(reason, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TelemetryDestinationStateDisabled{reason=$reason, type=$type, additionalProperties=$additionalProperties}"
}

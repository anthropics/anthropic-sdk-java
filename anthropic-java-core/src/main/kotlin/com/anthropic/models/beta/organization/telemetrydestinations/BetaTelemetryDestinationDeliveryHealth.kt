package com.anthropic.models.beta.organization.telemetrydestinations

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
 * The most recent delivery results that the API records for a telemetry destination.
 *
 * Changes to the destination's configuration or state don't reset these fields. Changes to these
 * fields don't change `updated_at`. The values can lag behind the latest deliveries.
 *
 * See the
 * [OpenTelemetry export guide](https://platform.claude.com/docs/en/manage-claude/opentelemetry/api#delivery-and-health)
 * to learn how the API delivers spans and when it disables a destination.
 */
class BetaTelemetryDestinationDeliveryHealth
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val traces: JsonField<BetaTelemetryDestinationSignalDeliveryHealth>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("traces")
        @ExcludeMissing
        traces: JsonField<BetaTelemetryDestinationSignalDeliveryHealth> = JsonMissing.of()
    ) : this(traces, mutableMapOf())

    /**
     * The most recent results of the deliveries of spans to this destination.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun traces(): BetaTelemetryDestinationSignalDeliveryHealth = traces.getRequired("traces")

    /**
     * Returns the raw JSON value of [traces].
     *
     * Unlike [traces], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("traces")
    @ExcludeMissing
    fun _traces(): JsonField<BetaTelemetryDestinationSignalDeliveryHealth> = traces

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
         * [BetaTelemetryDestinationDeliveryHealth].
         *
         * The following fields are required:
         * ```java
         * .traces()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaTelemetryDestinationDeliveryHealth] with the
         * required [traces] set to the given value.
         */
        @JvmStatic
        fun of(traces: BetaTelemetryDestinationSignalDeliveryHealth) =
            builder().traces(traces).build()
    }

    /** A builder for [BetaTelemetryDestinationDeliveryHealth]. */
    class Builder internal constructor() {

        private var traces: JsonField<BetaTelemetryDestinationSignalDeliveryHealth>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaTelemetryDestinationDeliveryHealth: BetaTelemetryDestinationDeliveryHealth
        ) = apply {
            traces = betaTelemetryDestinationDeliveryHealth.traces
            additionalProperties =
                betaTelemetryDestinationDeliveryHealth.additionalProperties.toMutableMap()
        }

        /** The most recent results of the deliveries of spans to this destination. */
        fun traces(traces: BetaTelemetryDestinationSignalDeliveryHealth) =
            traces(JsonField.of(traces))

        /**
         * Sets [Builder.traces] to an arbitrary JSON value.
         *
         * You should usually call [Builder.traces] with a well-typed
         * [BetaTelemetryDestinationSignalDeliveryHealth] value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun traces(traces: JsonField<BetaTelemetryDestinationSignalDeliveryHealth>) = apply {
            this.traces = traces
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
         * Returns an immutable instance of [BetaTelemetryDestinationDeliveryHealth].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .traces()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaTelemetryDestinationDeliveryHealth =
            BetaTelemetryDestinationDeliveryHealth(
                checkRequired("traces", traces),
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
    fun validate(): BetaTelemetryDestinationDeliveryHealth = apply {
        if (validated) {
            return@apply
        }

        traces().validate()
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
    @JvmSynthetic internal fun validity(): Int = (traces.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaTelemetryDestinationDeliveryHealth &&
            traces == other.traces &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(traces, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaTelemetryDestinationDeliveryHealth{traces=$traces, additionalProperties=$additionalProperties}"
}

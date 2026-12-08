package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.Enum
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
 * Enabling the connector needs input that only claude.ai's settings can take, so it cannot be
 * enabled through this API. An owner who enables it in claude.ai approves the Connector Request.
 */
class BetaConnectorRequiresSetupErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val errorCode: JsonValue,
    private val setup: JsonField<Setup>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
        @JsonProperty("setup") @ExcludeMissing setup: JsonField<Setup> = JsonMissing.of(),
    ) : this(errorCode, setup, mutableMapOf())

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("connector_requires_setup")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * The input the connector needs: `url_choice`, a choice of URL; `organization_url`, an
     * organization-specific URL; `oauth_client`, the organization's own OAuth client;
     * `install_settings`, a choice of sign-in method or other install settings;
     * `publisher_confirmation`, an owner's confirmation of its unverified publisher;
     * `owner_account`, a signed-in owner's account. Values may be added, and any value means that
     * an owner must enable the connector in claude.ai.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun setup(): Setup = setup.getRequired("setup")

    /**
     * Returns the raw JSON value of [setup].
     *
     * Unlike [setup], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("setup") @ExcludeMissing fun _setup(): JsonField<Setup> = setup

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
         * [BetaConnectorRequiresSetupErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .setup()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaConnectorRequiresSetupErrorDetails] with the
         * required [setup] set to the given value.
         */
        @JvmStatic fun of(setup: Setup) = builder().setup(setup).build()
    }

    /** A builder for [BetaConnectorRequiresSetupErrorDetails]. */
    class Builder internal constructor() {

        private var errorCode: JsonValue = JsonValue.from("connector_requires_setup")
        private var setup: JsonField<Setup>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaConnectorRequiresSetupErrorDetails: BetaConnectorRequiresSetupErrorDetails
        ) = apply {
            errorCode = betaConnectorRequiresSetupErrorDetails.errorCode
            setup = betaConnectorRequiresSetupErrorDetails.setup
            additionalProperties =
                betaConnectorRequiresSetupErrorDetails.additionalProperties.toMutableMap()
        }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("connector_requires_setup")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

        /**
         * The input the connector needs: `url_choice`, a choice of URL; `organization_url`, an
         * organization-specific URL; `oauth_client`, the organization's own OAuth client;
         * `install_settings`, a choice of sign-in method or other install settings;
         * `publisher_confirmation`, an owner's confirmation of its unverified publisher;
         * `owner_account`, a signed-in owner's account. Values may be added, and any value means
         * that an owner must enable the connector in claude.ai.
         */
        fun setup(setup: Setup) = setup(JsonField.of(setup))

        /**
         * Sets [Builder.setup] to an arbitrary JSON value.
         *
         * You should usually call [Builder.setup] with a well-typed [Setup] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun setup(setup: JsonField<Setup>) = apply { this.setup = setup }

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
         * Returns an immutable instance of [BetaConnectorRequiresSetupErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .setup()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaConnectorRequiresSetupErrorDetails =
            BetaConnectorRequiresSetupErrorDetails(
                errorCode,
                checkRequired("setup", setup),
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
    fun validate(): BetaConnectorRequiresSetupErrorDetails = apply {
        if (validated) {
            return@apply
        }

        _errorCode().let {
            if (it != JsonValue.from("connector_requires_setup")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
            }
        }
        setup().validate()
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
        errorCode.let { if (it == JsonValue.from("connector_requires_setup")) 1 else 0 } +
            (setup.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * The input the connector needs: `url_choice`, a choice of URL; `organization_url`, an
     * organization-specific URL; `oauth_client`, the organization's own OAuth client;
     * `install_settings`, a choice of sign-in method or other install settings;
     * `publisher_confirmation`, an owner's confirmation of its unverified publisher;
     * `owner_account`, a signed-in owner's account. Values may be added, and any value means that
     * an owner must enable the connector in claude.ai.
     */
    class Setup private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val INSTALL_SETTINGS = Setup(JsonField.of("install_settings"))

            @JvmField val OAUTH_CLIENT = Setup(JsonField.of("oauth_client"))

            @JvmField val ORGANIZATION_URL = Setup(JsonField.of("organization_url"))

            @JvmField val OWNER_ACCOUNT = Setup(JsonField.of("owner_account"))

            @JvmField val PUBLISHER_CONFIRMATION = Setup(JsonField.of("publisher_confirmation"))

            @JvmField val URL_CHOICE = Setup(JsonField.of("url_choice"))

            @JvmStatic
            fun of(value: String): Setup =
                // Intern known values so `==` works
                when (value) {
                    "install_settings" -> INSTALL_SETTINGS
                    "oauth_client" -> OAUTH_CLIENT
                    "organization_url" -> ORGANIZATION_URL
                    "owner_account" -> OWNER_ACCOUNT
                    "publisher_confirmation" -> PUBLISHER_CONFIRMATION
                    "url_choice" -> URL_CHOICE
                    else -> Setup(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Setup =
                value.asString().getOrNull()?.let { of(it) } ?: Setup(value)
        }

        /** An enum containing [Setup]'s known values. */
        enum class Known {
            INSTALL_SETTINGS,
            OAUTH_CLIENT,
            ORGANIZATION_URL,
            OWNER_ACCOUNT,
            PUBLISHER_CONFIRMATION,
            URL_CHOICE,
        }

        /**
         * An enum containing [Setup]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Setup] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            INSTALL_SETTINGS,
            OAUTH_CLIENT,
            ORGANIZATION_URL,
            OWNER_ACCOUNT,
            PUBLISHER_CONFIRMATION,
            URL_CHOICE,
            /** An enum member indicating that [Setup] was instantiated with an unknown value. */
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
                INSTALL_SETTINGS -> Value.INSTALL_SETTINGS
                OAUTH_CLIENT -> Value.OAUTH_CLIENT
                ORGANIZATION_URL -> Value.ORGANIZATION_URL
                OWNER_ACCOUNT -> Value.OWNER_ACCOUNT
                PUBLISHER_CONFIRMATION -> Value.PUBLISHER_CONFIRMATION
                URL_CHOICE -> Value.URL_CHOICE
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
                INSTALL_SETTINGS -> Known.INSTALL_SETTINGS
                OAUTH_CLIENT -> Known.OAUTH_CLIENT
                ORGANIZATION_URL -> Known.ORGANIZATION_URL
                OWNER_ACCOUNT -> Known.OWNER_ACCOUNT
                PUBLISHER_CONFIRMATION -> Known.PUBLISHER_CONFIRMATION
                URL_CHOICE -> Known.URL_CHOICE
                else -> throw AnthropicInvalidDataException("Unknown Setup: $value")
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
        fun validate(): Setup = apply {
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

            return other is Setup && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnectorRequiresSetupErrorDetails &&
            errorCode == other.errorCode &&
            setup == other.setup &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(errorCode, setup, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaConnectorRequiresSetupErrorDetails{errorCode=$errorCode, setup=$setup, additionalProperties=$additionalProperties}"
}

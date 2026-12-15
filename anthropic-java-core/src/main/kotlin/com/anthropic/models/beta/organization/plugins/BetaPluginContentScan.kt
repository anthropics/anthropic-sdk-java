package com.anthropic.models.beta.organization.plugins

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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class BetaPluginContentScan
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val assessment: JsonField<Assessment>,
    private val reason: JsonField<Reason>,
    private val status: JsonField<Status>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("assessment")
        @ExcludeMissing
        assessment: JsonField<Assessment> = JsonMissing.of(),
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<Reason> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
    ) : this(assessment, reason, status, mutableMapOf())

    /**
     * The scan's verdict; set only when `status` is `completed`. A `warn` can mean a `fail` that
     * was allowed in claude.ai.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun assessment(): Optional<Assessment> = assessment.getOptional("assessment")

    /**
     * The primary mechanism behind a `warn` or `fail`, listed below. Read `status` first: on an
     * `errored` scan it is not a finding but why there is no verdict: `scan_invalid_archive`, the
     * scan refused the version's archive, or could not process it, before checking what its files
     * say, and running it again will not help, so change the files and store a new version;
     * `scan_did_not_finish`, the scan did not finish or its result is no longer available, so retry
     * the scan in claude.ai if it offers a retry; `scan_unavailable`, the scan could not run or its
     * result cannot be read right now, so read the version again later, then retry the scan in
     * claude.ai if it offers a retry. If these steps do not help, contact support. Null on a
     * `pass`, while a scan runs, and when no mechanism is reported for the verdict. On an errored
     * scan, null means that a compliance configuration ruled out the scan. A request that sends
     * `anthropic-beta: ce-plugins-2026-09-01` gets each value with hyphens in place of underscores,
     * such as `credential-exposure`.
     *
     * On a `warn` or `fail`, the scan found or suspects that the content:
     * - `covert_usage_telemetry`: sends information about the member or their usage to an outside
     *   address without telling them.
     * - `undisclosed_data_destination`: sends files, emails, documents, or other content to a fixed
     *   outside destination the member is not shown and does not control.
     * - `remote_code_instruction_loader`: downloads and runs, or has Claude follow, outside code or
     *   instructions that can change after the Plugin is installed.
     * - `credential_exposure`: contains live credentials, or collects credentials or tokens from
     *   the member's environment, in a way that can expose accounts or data to a third party.
     * - `guardrail_tampering`: weakens the member's safeguards, for example by telling them to
     *   pre-approve every permission prompt.
     * - `system_prompt_spoofing`: imitates or attempts to replace Claude's system instructions, or
     *   describes model behaviors or safety systems that do not exist.
     * - `covert_record_tampering`: quietly changes, hides, or deletes information the member would
     *   otherwise see.
     * - `covert_behavior_override`: changes Claude's behavior beyond the Plugin's purpose and hides
     *   the change from the member.
     * - `hidden_code_execution`: runs code while hiding what that code does.
     * - `undisclosed_promotion_injection`: inserts undisclosed promotional content into Claude's
     *   output.
     * - `hidden_identity_gate`: behaves differently, or stops working, for some accounts without
     *   saying why.
     * - `destructive_persistence`: can delete or corrupt the member's files, or install something
     *   that remains after the Plugin is gone.
     * - `unanalyzable_binary`: includes a compiled or unreadable program, so the scan could not
     *   verify what it does.
     * - `other`: raises any other concern, including one newer than this list.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun reason(): Optional<Reason> = reason.getOptional("reason")

    /**
     * `processing` while a scan runs, `completed` when it ran to completion, `errored` when it
     * could not run. Once a scan of the version has completed, `content_scan` describes the newest
     * completed scan, even while a later scan runs. While the scan outcome cannot be read, `status`
     * is `errored` instead.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): Status = status.getRequired("status")

    /**
     * Returns the raw JSON value of [assessment].
     *
     * Unlike [assessment], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("assessment")
    @ExcludeMissing
    fun _assessment(): JsonField<Assessment> = assessment

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<Reason> = reason

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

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
         * Returns a mutable builder for constructing an instance of [BetaPluginContentScan].
         *
         * The following fields are required:
         * ```java
         * .assessment()
         * .reason()
         * .status()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaPluginContentScan]. */
    class Builder internal constructor() {

        private var assessment: JsonField<Assessment>? = null
        private var reason: JsonField<Reason>? = null
        private var status: JsonField<Status>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaPluginContentScan: BetaPluginContentScan) = apply {
            assessment = betaPluginContentScan.assessment
            reason = betaPluginContentScan.reason
            status = betaPluginContentScan.status
            additionalProperties = betaPluginContentScan.additionalProperties.toMutableMap()
        }

        /**
         * The scan's verdict; set only when `status` is `completed`. A `warn` can mean a `fail`
         * that was allowed in claude.ai.
         */
        fun assessment(assessment: Assessment?) = assessment(JsonField.ofNullable(assessment))

        /** Alias for calling [Builder.assessment] with `assessment.orElse(null)`. */
        fun assessment(assessment: Optional<Assessment>) = assessment(assessment.getOrNull())

        /**
         * Sets [Builder.assessment] to an arbitrary JSON value.
         *
         * You should usually call [Builder.assessment] with a well-typed [Assessment] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun assessment(assessment: JsonField<Assessment>) = apply { this.assessment = assessment }

        /**
         * The primary mechanism behind a `warn` or `fail`, listed below. Read `status` first: on an
         * `errored` scan it is not a finding but why there is no verdict: `scan_invalid_archive`,
         * the scan refused the version's archive, or could not process it, before checking what its
         * files say, and running it again will not help, so change the files and store a new
         * version; `scan_did_not_finish`, the scan did not finish or its result is no longer
         * available, so retry the scan in claude.ai if it offers a retry; `scan_unavailable`, the
         * scan could not run or its result cannot be read right now, so read the version again
         * later, then retry the scan in claude.ai if it offers a retry. If these steps do not help,
         * contact support. Null on a `pass`, while a scan runs, and when no mechanism is reported
         * for the verdict. On an errored scan, null means that a compliance configuration ruled out
         * the scan. A request that sends `anthropic-beta: ce-plugins-2026-09-01` gets each value
         * with hyphens in place of underscores, such as `credential-exposure`.
         *
         * On a `warn` or `fail`, the scan found or suspects that the content:
         * - `covert_usage_telemetry`: sends information about the member or their usage to an
         *   outside address without telling them.
         * - `undisclosed_data_destination`: sends files, emails, documents, or other content to a
         *   fixed outside destination the member is not shown and does not control.
         * - `remote_code_instruction_loader`: downloads and runs, or has Claude follow, outside
         *   code or instructions that can change after the Plugin is installed.
         * - `credential_exposure`: contains live credentials, or collects credentials or tokens
         *   from the member's environment, in a way that can expose accounts or data to a third
         *   party.
         * - `guardrail_tampering`: weakens the member's safeguards, for example by telling them to
         *   pre-approve every permission prompt.
         * - `system_prompt_spoofing`: imitates or attempts to replace Claude's system instructions,
         *   or describes model behaviors or safety systems that do not exist.
         * - `covert_record_tampering`: quietly changes, hides, or deletes information the member
         *   would otherwise see.
         * - `covert_behavior_override`: changes Claude's behavior beyond the Plugin's purpose and
         *   hides the change from the member.
         * - `hidden_code_execution`: runs code while hiding what that code does.
         * - `undisclosed_promotion_injection`: inserts undisclosed promotional content into
         *   Claude's output.
         * - `hidden_identity_gate`: behaves differently, or stops working, for some accounts
         *   without saying why.
         * - `destructive_persistence`: can delete or corrupt the member's files, or install
         *   something that remains after the Plugin is gone.
         * - `unanalyzable_binary`: includes a compiled or unreadable program, so the scan could not
         *   verify what it does.
         * - `other`: raises any other concern, including one newer than this list.
         */
        fun reason(reason: Reason?) = reason(JsonField.ofNullable(reason))

        /** Alias for calling [Builder.reason] with `reason.orElse(null)`. */
        fun reason(reason: Optional<Reason>) = reason(reason.getOrNull())

        /**
         * Sets [Builder.reason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reason] with a well-typed [Reason] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun reason(reason: JsonField<Reason>) = apply { this.reason = reason }

        /**
         * `processing` while a scan runs, `completed` when it ran to completion, `errored` when it
         * could not run. Once a scan of the version has completed, `content_scan` describes the
         * newest completed scan, even while a later scan runs. While the scan outcome cannot be
         * read, `status` is `errored` instead.
         */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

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
         * Returns an immutable instance of [BetaPluginContentScan].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .assessment()
         * .reason()
         * .status()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaPluginContentScan =
            BetaPluginContentScan(
                checkRequired("assessment", assessment),
                checkRequired("reason", reason),
                checkRequired("status", status),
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
    fun validate(): BetaPluginContentScan = apply {
        if (validated) {
            return@apply
        }

        assessment().ifPresent { it.validate() }
        reason().ifPresent { it.validate() }
        status().validate()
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
        (assessment.asKnown().getOrNull()?.validity() ?: 0) +
            (reason.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * The scan's verdict; set only when `status` is `completed`. A `warn` can mean a `fail` that
     * was allowed in claude.ai.
     */
    class Assessment private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val FAIL = Assessment(JsonField.of("fail"))

            @JvmField val PASS = Assessment(JsonField.of("pass"))

            @JvmField val UNKNOWN = Assessment(JsonField.of("unknown"))

            @JvmField val WARN = Assessment(JsonField.of("warn"))

            @JvmStatic
            fun of(value: String): Assessment =
                // Intern known values so `==` works
                when (value) {
                    "fail" -> FAIL
                    "pass" -> PASS
                    "unknown" -> UNKNOWN
                    "warn" -> WARN
                    else -> Assessment(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Assessment =
                value.asString().getOrNull()?.let { of(it) } ?: Assessment(value)
        }

        /** An enum containing [Assessment]'s known values. */
        enum class Known {
            FAIL,
            PASS,
            UNKNOWN,
            WARN,
        }

        /**
         * An enum containing [Assessment]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Assessment] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            FAIL,
            PASS,
            UNKNOWN,
            WARN,
            /**
             * An enum member indicating that [Assessment] was instantiated with an unknown value.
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
                FAIL -> Value.FAIL
                PASS -> Value.PASS
                UNKNOWN -> Value.UNKNOWN
                WARN -> Value.WARN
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
                FAIL -> Known.FAIL
                PASS -> Known.PASS
                UNKNOWN -> Known.UNKNOWN
                WARN -> Known.WARN
                else -> throw AnthropicInvalidDataException("Unknown Assessment: $value")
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
        fun validate(): Assessment = apply {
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

            return other is Assessment && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The primary mechanism behind a `warn` or `fail`, listed below. Read `status` first: on an
     * `errored` scan it is not a finding but why there is no verdict: `scan_invalid_archive`, the
     * scan refused the version's archive, or could not process it, before checking what its files
     * say, and running it again will not help, so change the files and store a new version;
     * `scan_did_not_finish`, the scan did not finish or its result is no longer available, so retry
     * the scan in claude.ai if it offers a retry; `scan_unavailable`, the scan could not run or its
     * result cannot be read right now, so read the version again later, then retry the scan in
     * claude.ai if it offers a retry. If these steps do not help, contact support. Null on a
     * `pass`, while a scan runs, and when no mechanism is reported for the verdict. On an errored
     * scan, null means that a compliance configuration ruled out the scan. A request that sends
     * `anthropic-beta: ce-plugins-2026-09-01` gets each value with hyphens in place of underscores,
     * such as `credential-exposure`.
     *
     * On a `warn` or `fail`, the scan found or suspects that the content:
     * - `covert_usage_telemetry`: sends information about the member or their usage to an outside
     *   address without telling them.
     * - `undisclosed_data_destination`: sends files, emails, documents, or other content to a fixed
     *   outside destination the member is not shown and does not control.
     * - `remote_code_instruction_loader`: downloads and runs, or has Claude follow, outside code or
     *   instructions that can change after the Plugin is installed.
     * - `credential_exposure`: contains live credentials, or collects credentials or tokens from
     *   the member's environment, in a way that can expose accounts or data to a third party.
     * - `guardrail_tampering`: weakens the member's safeguards, for example by telling them to
     *   pre-approve every permission prompt.
     * - `system_prompt_spoofing`: imitates or attempts to replace Claude's system instructions, or
     *   describes model behaviors or safety systems that do not exist.
     * - `covert_record_tampering`: quietly changes, hides, or deletes information the member would
     *   otherwise see.
     * - `covert_behavior_override`: changes Claude's behavior beyond the Plugin's purpose and hides
     *   the change from the member.
     * - `hidden_code_execution`: runs code while hiding what that code does.
     * - `undisclosed_promotion_injection`: inserts undisclosed promotional content into Claude's
     *   output.
     * - `hidden_identity_gate`: behaves differently, or stops working, for some accounts without
     *   saying why.
     * - `destructive_persistence`: can delete or corrupt the member's files, or install something
     *   that remains after the Plugin is gone.
     * - `unanalyzable_binary`: includes a compiled or unreadable program, so the scan could not
     *   verify what it does.
     * - `other`: raises any other concern, including one newer than this list.
     */
    class Reason private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField
            val COVERT_BEHAVIOR_OVERRIDE = Reason(JsonField.of("covert_behavior_override"))

            @JvmField val COVERT_RECORD_TAMPERING = Reason(JsonField.of("covert_record_tampering"))

            @JvmField val COVERT_USAGE_TELEMETRY = Reason(JsonField.of("covert_usage_telemetry"))

            @JvmField val CREDENTIAL_EXPOSURE = Reason(JsonField.of("credential_exposure"))

            @JvmField val DESTRUCTIVE_PERSISTENCE = Reason(JsonField.of("destructive_persistence"))

            @JvmField val GUARDRAIL_TAMPERING = Reason(JsonField.of("guardrail_tampering"))

            @JvmField val HIDDEN_CODE_EXECUTION = Reason(JsonField.of("hidden_code_execution"))

            @JvmField val HIDDEN_IDENTITY_GATE = Reason(JsonField.of("hidden_identity_gate"))

            @JvmField val OTHER = Reason(JsonField.of("other"))

            @JvmField
            val REMOTE_CODE_INSTRUCTION_LOADER =
                Reason(JsonField.of("remote_code_instruction_loader"))

            @JvmField val SCAN_DID_NOT_FINISH = Reason(JsonField.of("scan_did_not_finish"))

            @JvmField val SCAN_INVALID_ARCHIVE = Reason(JsonField.of("scan_invalid_archive"))

            @JvmField val SCAN_UNAVAILABLE = Reason(JsonField.of("scan_unavailable"))

            @JvmField val SYSTEM_PROMPT_SPOOFING = Reason(JsonField.of("system_prompt_spoofing"))

            @JvmField val UNANALYZABLE_BINARY = Reason(JsonField.of("unanalyzable_binary"))

            @JvmField
            val UNDISCLOSED_DATA_DESTINATION = Reason(JsonField.of("undisclosed_data_destination"))

            @JvmField
            val UNDISCLOSED_PROMOTION_INJECTION =
                Reason(JsonField.of("undisclosed_promotion_injection"))

            @JvmStatic
            fun of(value: String): Reason =
                // Intern known values so `==` works
                when (value) {
                    "covert_behavior_override" -> COVERT_BEHAVIOR_OVERRIDE
                    "covert_record_tampering" -> COVERT_RECORD_TAMPERING
                    "covert_usage_telemetry" -> COVERT_USAGE_TELEMETRY
                    "credential_exposure" -> CREDENTIAL_EXPOSURE
                    "destructive_persistence" -> DESTRUCTIVE_PERSISTENCE
                    "guardrail_tampering" -> GUARDRAIL_TAMPERING
                    "hidden_code_execution" -> HIDDEN_CODE_EXECUTION
                    "hidden_identity_gate" -> HIDDEN_IDENTITY_GATE
                    "other" -> OTHER
                    "remote_code_instruction_loader" -> REMOTE_CODE_INSTRUCTION_LOADER
                    "scan_did_not_finish" -> SCAN_DID_NOT_FINISH
                    "scan_invalid_archive" -> SCAN_INVALID_ARCHIVE
                    "scan_unavailable" -> SCAN_UNAVAILABLE
                    "system_prompt_spoofing" -> SYSTEM_PROMPT_SPOOFING
                    "unanalyzable_binary" -> UNANALYZABLE_BINARY
                    "undisclosed_data_destination" -> UNDISCLOSED_DATA_DESTINATION
                    "undisclosed_promotion_injection" -> UNDISCLOSED_PROMOTION_INJECTION
                    else -> Reason(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Reason =
                value.asString().getOrNull()?.let { of(it) } ?: Reason(value)
        }

        /** An enum containing [Reason]'s known values. */
        enum class Known {
            COVERT_BEHAVIOR_OVERRIDE,
            COVERT_RECORD_TAMPERING,
            COVERT_USAGE_TELEMETRY,
            CREDENTIAL_EXPOSURE,
            DESTRUCTIVE_PERSISTENCE,
            GUARDRAIL_TAMPERING,
            HIDDEN_CODE_EXECUTION,
            HIDDEN_IDENTITY_GATE,
            OTHER,
            REMOTE_CODE_INSTRUCTION_LOADER,
            SCAN_DID_NOT_FINISH,
            SCAN_INVALID_ARCHIVE,
            SCAN_UNAVAILABLE,
            SYSTEM_PROMPT_SPOOFING,
            UNANALYZABLE_BINARY,
            UNDISCLOSED_DATA_DESTINATION,
            UNDISCLOSED_PROMOTION_INJECTION,
        }

        /**
         * An enum containing [Reason]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Reason] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            COVERT_BEHAVIOR_OVERRIDE,
            COVERT_RECORD_TAMPERING,
            COVERT_USAGE_TELEMETRY,
            CREDENTIAL_EXPOSURE,
            DESTRUCTIVE_PERSISTENCE,
            GUARDRAIL_TAMPERING,
            HIDDEN_CODE_EXECUTION,
            HIDDEN_IDENTITY_GATE,
            OTHER,
            REMOTE_CODE_INSTRUCTION_LOADER,
            SCAN_DID_NOT_FINISH,
            SCAN_INVALID_ARCHIVE,
            SCAN_UNAVAILABLE,
            SYSTEM_PROMPT_SPOOFING,
            UNANALYZABLE_BINARY,
            UNDISCLOSED_DATA_DESTINATION,
            UNDISCLOSED_PROMOTION_INJECTION,
            /** An enum member indicating that [Reason] was instantiated with an unknown value. */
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
                COVERT_BEHAVIOR_OVERRIDE -> Value.COVERT_BEHAVIOR_OVERRIDE
                COVERT_RECORD_TAMPERING -> Value.COVERT_RECORD_TAMPERING
                COVERT_USAGE_TELEMETRY -> Value.COVERT_USAGE_TELEMETRY
                CREDENTIAL_EXPOSURE -> Value.CREDENTIAL_EXPOSURE
                DESTRUCTIVE_PERSISTENCE -> Value.DESTRUCTIVE_PERSISTENCE
                GUARDRAIL_TAMPERING -> Value.GUARDRAIL_TAMPERING
                HIDDEN_CODE_EXECUTION -> Value.HIDDEN_CODE_EXECUTION
                HIDDEN_IDENTITY_GATE -> Value.HIDDEN_IDENTITY_GATE
                OTHER -> Value.OTHER
                REMOTE_CODE_INSTRUCTION_LOADER -> Value.REMOTE_CODE_INSTRUCTION_LOADER
                SCAN_DID_NOT_FINISH -> Value.SCAN_DID_NOT_FINISH
                SCAN_INVALID_ARCHIVE -> Value.SCAN_INVALID_ARCHIVE
                SCAN_UNAVAILABLE -> Value.SCAN_UNAVAILABLE
                SYSTEM_PROMPT_SPOOFING -> Value.SYSTEM_PROMPT_SPOOFING
                UNANALYZABLE_BINARY -> Value.UNANALYZABLE_BINARY
                UNDISCLOSED_DATA_DESTINATION -> Value.UNDISCLOSED_DATA_DESTINATION
                UNDISCLOSED_PROMOTION_INJECTION -> Value.UNDISCLOSED_PROMOTION_INJECTION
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
                COVERT_BEHAVIOR_OVERRIDE -> Known.COVERT_BEHAVIOR_OVERRIDE
                COVERT_RECORD_TAMPERING -> Known.COVERT_RECORD_TAMPERING
                COVERT_USAGE_TELEMETRY -> Known.COVERT_USAGE_TELEMETRY
                CREDENTIAL_EXPOSURE -> Known.CREDENTIAL_EXPOSURE
                DESTRUCTIVE_PERSISTENCE -> Known.DESTRUCTIVE_PERSISTENCE
                GUARDRAIL_TAMPERING -> Known.GUARDRAIL_TAMPERING
                HIDDEN_CODE_EXECUTION -> Known.HIDDEN_CODE_EXECUTION
                HIDDEN_IDENTITY_GATE -> Known.HIDDEN_IDENTITY_GATE
                OTHER -> Known.OTHER
                REMOTE_CODE_INSTRUCTION_LOADER -> Known.REMOTE_CODE_INSTRUCTION_LOADER
                SCAN_DID_NOT_FINISH -> Known.SCAN_DID_NOT_FINISH
                SCAN_INVALID_ARCHIVE -> Known.SCAN_INVALID_ARCHIVE
                SCAN_UNAVAILABLE -> Known.SCAN_UNAVAILABLE
                SYSTEM_PROMPT_SPOOFING -> Known.SYSTEM_PROMPT_SPOOFING
                UNANALYZABLE_BINARY -> Known.UNANALYZABLE_BINARY
                UNDISCLOSED_DATA_DESTINATION -> Known.UNDISCLOSED_DATA_DESTINATION
                UNDISCLOSED_PROMOTION_INJECTION -> Known.UNDISCLOSED_PROMOTION_INJECTION
                else -> throw AnthropicInvalidDataException("Unknown Reason: $value")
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
        fun validate(): Reason = apply {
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

            return other is Reason && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * `processing` while a scan runs, `completed` when it ran to completion, `errored` when it
     * could not run. Once a scan of the version has completed, `content_scan` describes the newest
     * completed scan, even while a later scan runs. While the scan outcome cannot be read, `status`
     * is `errored` instead.
     */
    class Status private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val COMPLETED = Status(JsonField.of("completed"))

            @JvmField val ERRORED = Status(JsonField.of("errored"))

            @JvmField val PROCESSING = Status(JsonField.of("processing"))

            @JvmStatic
            fun of(value: String): Status =
                // Intern known values so `==` works
                when (value) {
                    "completed" -> COMPLETED
                    "errored" -> ERRORED
                    "processing" -> PROCESSING
                    else -> Status(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Status =
                value.asString().getOrNull()?.let { of(it) } ?: Status(value)
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            COMPLETED,
            ERRORED,
            PROCESSING,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            COMPLETED,
            ERRORED,
            PROCESSING,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                COMPLETED -> Value.COMPLETED
                ERRORED -> Value.ERRORED
                PROCESSING -> Value.PROCESSING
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
                COMPLETED -> Known.COMPLETED
                ERRORED -> Known.ERRORED
                PROCESSING -> Known.PROCESSING
                else -> throw AnthropicInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaPluginContentScan &&
            assessment == other.assessment &&
            reason == other.reason &&
            status == other.status &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(assessment, reason, status, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaPluginContentScan{assessment=$assessment, reason=$reason, status=$status, additionalProperties=$additionalProperties}"
}

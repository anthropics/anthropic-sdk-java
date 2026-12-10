package com.anthropic.models.beta

import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import kotlin.jvm.optionals.getOrNull

/**
 * Beta names you can send in the `anthropic-beta` header.
 *
 * See [Beta headers](https://platform.claude.com/docs/en/api/beta-headers) for how to send them and
 * where to find the name a feature needs.
 */
class AnthropicBeta private constructor(private val value: JsonField<String>) : Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        @JvmField
        val COMPUTER_USE_2024_10_22 = AnthropicBeta(JsonField.of("computer-use-2024-10-22"))

        @JvmField
        val COMPUTER_USE_2025_01_24 = AnthropicBeta(JsonField.of("computer-use-2025-01-24"))

        @JvmField val OUTPUT_128K_2025_02_19 = AnthropicBeta(JsonField.of("output-128k-2025-02-19"))

        @JvmField val MCP_CLIENT_2025_04_04 = AnthropicBeta(JsonField.of("mcp-client-2025-04-04"))

        @JvmField val MCP_CLIENT_2025_11_20 = AnthropicBeta(JsonField.of("mcp-client-2025-11-20"))

        @JvmField
        val DEV_FULL_THINKING_2025_05_14 =
            AnthropicBeta(JsonField.of("dev-full-thinking-2025-05-14"))

        @JvmField
        val INTERLEAVED_THINKING_2025_05_14 =
            AnthropicBeta(JsonField.of("interleaved-thinking-2025-05-14"))

        @JvmField
        val CODE_EXECUTION_2025_05_22 = AnthropicBeta(JsonField.of("code-execution-2025-05-22"))

        @JvmField val CONTEXT_1M_2025_08_07 = AnthropicBeta(JsonField.of("context-1m-2025-08-07"))

        @JvmField
        val CONTEXT_MANAGEMENT_2025_06_27 =
            AnthropicBeta(JsonField.of("context-management-2025-06-27"))

        @JvmField
        val MODEL_CONTEXT_WINDOW_EXCEEDED_2025_08_26 =
            AnthropicBeta(JsonField.of("model-context-window-exceeded-2025-08-26"))

        @JvmField val FAST_MODE_2026_02_01 = AnthropicBeta(JsonField.of("fast-mode-2026-02-01"))

        @JvmField val OUTPUT_300K_2026_03_24 = AnthropicBeta(JsonField.of("output-300k-2026-03-24"))

        @JvmField
        val USER_PROFILES_2026_03_24 = AnthropicBeta(JsonField.of("user-profiles-2026-03-24"))

        @JvmField
        val USER_PROFILES_2026_08_18 = AnthropicBeta(JsonField.of("user-profiles-2026-08-18"))

        @JvmField
        val USER_PROFILES_2026_09_04 = AnthropicBeta(JsonField.of("user-profiles-2026-09-04"))

        @JvmField
        val ADVISOR_TOOL_2026_03_01 = AnthropicBeta(JsonField.of("advisor-tool-2026-03-01"))

        @JvmField
        val MANAGED_AGENTS_2026_04_01 = AnthropicBeta(JsonField.of("managed-agents-2026-04-01"))

        @JvmField val DREAMING_2026_04_21 = AnthropicBeta(JsonField.of("dreaming-2026-04-21"))

        @JvmField
        val THINKING_TOKEN_COUNT_2026_05_13 =
            AnthropicBeta(JsonField.of("thinking-token-count-2026-05-13"))

        @JvmField
        val SERVER_SIDE_FALLBACK_2026_06_01 =
            AnthropicBeta(JsonField.of("server-side-fallback-2026-06-01"))

        @JvmField
        val SERVER_SIDE_FALLBACK_2026_07_01 =
            AnthropicBeta(JsonField.of("server-side-fallback-2026-07-01"))

        @JvmField
        val FALLBACK_CREDIT_2026_06_01 = AnthropicBeta(JsonField.of("fallback-credit-2026-06-01"))

        @JvmField
        val FALLBACK_CREDIT_2026_07_01 = AnthropicBeta(JsonField.of("fallback-credit-2026-07-01"))

        @JvmField
        val AGENT_MEMORY_2026_07_22 = AnthropicBeta(JsonField.of("agent-memory-2026-07-22"))

        @JvmField
        val MID_CONVERSATION_TOOL_CHANGES_2026_07_01 =
            AnthropicBeta(JsonField.of("mid-conversation-tool-changes-2026-07-01"))

        @JvmField val COMPACT_2026_01_12 = AnthropicBeta(JsonField.of("compact-2026-01-12"))

        @JvmField
        val COMPUTER_USE_2025_11_24 = AnthropicBeta(JsonField.of("computer-use-2025-11-24"))

        @JvmField val MCP_TUNNELS_2026_06_22 = AnthropicBeta(JsonField.of("mcp-tunnels-2026-06-22"))

        @JvmField
        val STRUCTURED_OUTPUTS_2025_11_13 =
            AnthropicBeta(JsonField.of("structured-outputs-2025-11-13"))

        @JvmField
        val TASK_BUDGETS_2026_03_13 = AnthropicBeta(JsonField.of("task-budgets-2026-03-13"))

        @JvmField
        val THINKING_DISPLAY_UPDATES_2026_08_18 =
            AnthropicBeta(JsonField.of("thinking-display-updates-2026-08-18"))

        @JvmField
        val MID_CONVERSATION_OUTPUT_CONFIG_2026_07_01 =
            AnthropicBeta(JsonField.of("mid-conversation-output-config-2026-07-01"))

        @JvmField
        val THINKING_BINDING_CONTROLS_2026_08_01 =
            AnthropicBeta(JsonField.of("thinking-binding-controls-2026-08-01"))

        @JvmField
        val MID_CONVERSATION_SYSTEM_CLEAR_AT_2026_08_21 =
            AnthropicBeta(JsonField.of("mid-conversation-system-clear-at-2026-08-21"))

        @JvmField val COMPACT_2026_09_04 = AnthropicBeta(JsonField.of("compact-2026-09-04"))

        @JvmField
        val INLINE_TOOLS_2026_09_15 = AnthropicBeta(JsonField.of("inline-tools-2026-09-15"))

        @JvmField val MCP_CLIENT_2026_09_15 = AnthropicBeta(JsonField.of("mcp-client-2026-09-15"))

        @JvmField val CE_PLUGINS_2026_09_01 = AnthropicBeta(JsonField.of("ce-plugins-2026-09-01"))

        @JvmField
        val SPEND_LIMIT_READS_2026_09_26 =
            AnthropicBeta(JsonField.of("spend-limit-reads-2026-09-26"))

        @JvmField
        val TELEMETRY_DESTINATIONS_2026_08_11 =
            AnthropicBeta(JsonField.of("telemetry-destinations-2026-08-11"))

        @JvmField val WEBHOOKS_2026_10_07 = AnthropicBeta(JsonField.of("webhooks-2026-10-07"))

        @JvmField
        val ADMIN_USER_SIGN_OUT_2026_10_08 =
            AnthropicBeta(JsonField.of("admin-user-sign-out-2026-10-08"))

        @JvmField
        val MESSAGE_THREADS_2026_08_12 = AnthropicBeta(JsonField.of("message-threads-2026-08-12"))

        @JvmField
        val ANALYTICS_USAGE_COST_2026_08_24 =
            AnthropicBeta(JsonField.of("analytics-usage-cost-2026-08-24"))

        @JvmField
        val EXPERIMENTAL_CLAUDE_TAG_2026_10_21 =
            AnthropicBeta(JsonField.of("experimental-claude-tag-2026-10-21"))

        @Deprecated("This value is no longer needed. Remove it from your requests.")
        @JvmField
        val MESSAGE_BATCHES_2024_09_24 = AnthropicBeta(JsonField.of("message-batches-2024-09-24"))

        @Deprecated("This value is no longer needed. Remove it from your requests.")
        @JvmField
        val PROMPT_CACHING_2024_07_31 = AnthropicBeta(JsonField.of("prompt-caching-2024-07-31"))

        @Deprecated("This value is no longer needed. Remove it from your requests.")
        @JvmField
        val PDFS_2024_09_25 = AnthropicBeta(JsonField.of("pdfs-2024-09-25"))

        @Deprecated("This value is no longer needed. Remove it from your requests.")
        @JvmField
        val TOKEN_COUNTING_2024_11_01 = AnthropicBeta(JsonField.of("token-counting-2024-11-01"))

        @Deprecated("This value is no longer needed. Remove it from your requests.")
        @JvmField
        val TOKEN_EFFICIENT_TOOLS_2025_02_19 =
            AnthropicBeta(JsonField.of("token-efficient-tools-2025-02-19"))

        @Deprecated(
            "Sending this value selects the beta response shapes. Removing it moves you to the current shapes, so follow the migration steps: https://platform.claude.com/docs/en/build-with-claude/files#migrate-from-files-api-2025-04-14"
        )
        @JvmField
        val FILES_API_2025_04_14 = AnthropicBeta(JsonField.of("files-api-2025-04-14"))

        @Deprecated("This value is no longer needed. Remove it from your requests.")
        @JvmField
        val EXTENDED_CACHE_TTL_2025_04_11 =
            AnthropicBeta(JsonField.of("extended-cache-ttl-2025-04-11"))

        @Deprecated(
            "Sending this value selects the beta response shapes. Removing it moves you to the current shapes, so follow the migration steps: https://platform.claude.com/docs/en/build-with-claude/skills-guide#migrate-from-skills-2025-10-02"
        )
        @JvmField
        val SKILLS_2025_10_02 = AnthropicBeta(JsonField.of("skills-2025-10-02"))

        @Deprecated("This value is no longer needed. Remove it from your requests.")
        @JvmField
        val CACHE_DIAGNOSIS_2026_04_07 = AnthropicBeta(JsonField.of("cache-diagnosis-2026-04-07"))

        @Deprecated("This value is no longer needed. Remove it from your requests.")
        @JvmField
        val CE_USER_MANAGEMENT_2026_07_13 =
            AnthropicBeta(JsonField.of("ce-user-management-2026-07-13"))

        @JvmField
        val ADMIN_IP_ALLOWLIST_2026_10_22 =
            AnthropicBeta(JsonField.of("admin-ip-allowlist-2026-10-22"))

        @JvmField
        val CE_CLAUDE_CODE_MANAGED_SETTINGS_2026_10_06 =
            AnthropicBeta(JsonField.of("ce-claude-code-managed-settings-2026-10-06"))

        @JvmField
        val CE_CONNECTORS_2026_09_16 = AnthropicBeta(JsonField.of("ce-connectors-2026-09-16"))

        @JvmField
        val CE_PROJECT_TAGS_2026_10_09 = AnthropicBeta(JsonField.of("ce-project-tags-2026-10-09"))

        @JvmField val EFS_2026_10_01 = AnthropicBeta(JsonField.of("efs-2026-10-01"))

        @JvmField
        val GOOGLE_MANAGED_DATA_CONTROLS_2026_09_01 =
            AnthropicBeta(JsonField.of("google-managed-data-controls-2026-09-01"))

        @JvmField
        val PLATFORM_EFS_ATTESTATION_2026_11_05 =
            AnthropicBeta(JsonField.of("platform-efs-attestation-2026-11-05"))

        @JvmField
        val USER_PROFILES_BILLING_2026_10_01 =
            AnthropicBeta(JsonField.of("user-profiles-billing-2026-10-01"))

        @JvmStatic
        fun of(value: String): AnthropicBeta =
            // Intern known values so `==` works
            when (value) {
                "computer-use-2024-10-22" -> COMPUTER_USE_2024_10_22
                "computer-use-2025-01-24" -> COMPUTER_USE_2025_01_24
                "output-128k-2025-02-19" -> OUTPUT_128K_2025_02_19
                "mcp-client-2025-04-04" -> MCP_CLIENT_2025_04_04
                "mcp-client-2025-11-20" -> MCP_CLIENT_2025_11_20
                "dev-full-thinking-2025-05-14" -> DEV_FULL_THINKING_2025_05_14
                "interleaved-thinking-2025-05-14" -> INTERLEAVED_THINKING_2025_05_14
                "code-execution-2025-05-22" -> CODE_EXECUTION_2025_05_22
                "context-1m-2025-08-07" -> CONTEXT_1M_2025_08_07
                "context-management-2025-06-27" -> CONTEXT_MANAGEMENT_2025_06_27
                "model-context-window-exceeded-2025-08-26" ->
                    MODEL_CONTEXT_WINDOW_EXCEEDED_2025_08_26
                "fast-mode-2026-02-01" -> FAST_MODE_2026_02_01
                "output-300k-2026-03-24" -> OUTPUT_300K_2026_03_24
                "user-profiles-2026-03-24" -> USER_PROFILES_2026_03_24
                "user-profiles-2026-08-18" -> USER_PROFILES_2026_08_18
                "user-profiles-2026-09-04" -> USER_PROFILES_2026_09_04
                "advisor-tool-2026-03-01" -> ADVISOR_TOOL_2026_03_01
                "managed-agents-2026-04-01" -> MANAGED_AGENTS_2026_04_01
                "dreaming-2026-04-21" -> DREAMING_2026_04_21
                "thinking-token-count-2026-05-13" -> THINKING_TOKEN_COUNT_2026_05_13
                "server-side-fallback-2026-06-01" -> SERVER_SIDE_FALLBACK_2026_06_01
                "server-side-fallback-2026-07-01" -> SERVER_SIDE_FALLBACK_2026_07_01
                "fallback-credit-2026-06-01" -> FALLBACK_CREDIT_2026_06_01
                "fallback-credit-2026-07-01" -> FALLBACK_CREDIT_2026_07_01
                "agent-memory-2026-07-22" -> AGENT_MEMORY_2026_07_22
                "mid-conversation-tool-changes-2026-07-01" ->
                    MID_CONVERSATION_TOOL_CHANGES_2026_07_01
                "compact-2026-01-12" -> COMPACT_2026_01_12
                "computer-use-2025-11-24" -> COMPUTER_USE_2025_11_24
                "mcp-tunnels-2026-06-22" -> MCP_TUNNELS_2026_06_22
                "structured-outputs-2025-11-13" -> STRUCTURED_OUTPUTS_2025_11_13
                "task-budgets-2026-03-13" -> TASK_BUDGETS_2026_03_13
                "thinking-display-updates-2026-08-18" -> THINKING_DISPLAY_UPDATES_2026_08_18
                "mid-conversation-output-config-2026-07-01" ->
                    MID_CONVERSATION_OUTPUT_CONFIG_2026_07_01
                "thinking-binding-controls-2026-08-01" -> THINKING_BINDING_CONTROLS_2026_08_01
                "mid-conversation-system-clear-at-2026-08-21" ->
                    MID_CONVERSATION_SYSTEM_CLEAR_AT_2026_08_21
                "compact-2026-09-04" -> COMPACT_2026_09_04
                "inline-tools-2026-09-15" -> INLINE_TOOLS_2026_09_15
                "mcp-client-2026-09-15" -> MCP_CLIENT_2026_09_15
                "ce-plugins-2026-09-01" -> CE_PLUGINS_2026_09_01
                "spend-limit-reads-2026-09-26" -> SPEND_LIMIT_READS_2026_09_26
                "telemetry-destinations-2026-08-11" -> TELEMETRY_DESTINATIONS_2026_08_11
                "webhooks-2026-10-07" -> WEBHOOKS_2026_10_07
                "admin-user-sign-out-2026-10-08" -> ADMIN_USER_SIGN_OUT_2026_10_08
                "message-threads-2026-08-12" -> MESSAGE_THREADS_2026_08_12
                "analytics-usage-cost-2026-08-24" -> ANALYTICS_USAGE_COST_2026_08_24
                "experimental-claude-tag-2026-10-21" -> EXPERIMENTAL_CLAUDE_TAG_2026_10_21
                "message-batches-2024-09-24" -> MESSAGE_BATCHES_2024_09_24
                "prompt-caching-2024-07-31" -> PROMPT_CACHING_2024_07_31
                "pdfs-2024-09-25" -> PDFS_2024_09_25
                "token-counting-2024-11-01" -> TOKEN_COUNTING_2024_11_01
                "token-efficient-tools-2025-02-19" -> TOKEN_EFFICIENT_TOOLS_2025_02_19
                "files-api-2025-04-14" -> FILES_API_2025_04_14
                "extended-cache-ttl-2025-04-11" -> EXTENDED_CACHE_TTL_2025_04_11
                "skills-2025-10-02" -> SKILLS_2025_10_02
                "cache-diagnosis-2026-04-07" -> CACHE_DIAGNOSIS_2026_04_07
                "ce-user-management-2026-07-13" -> CE_USER_MANAGEMENT_2026_07_13
                "admin-ip-allowlist-2026-10-22" -> ADMIN_IP_ALLOWLIST_2026_10_22
                "ce-claude-code-managed-settings-2026-10-06" ->
                    CE_CLAUDE_CODE_MANAGED_SETTINGS_2026_10_06
                "ce-connectors-2026-09-16" -> CE_CONNECTORS_2026_09_16
                "ce-project-tags-2026-10-09" -> CE_PROJECT_TAGS_2026_10_09
                "efs-2026-10-01" -> EFS_2026_10_01
                "google-managed-data-controls-2026-09-01" -> GOOGLE_MANAGED_DATA_CONTROLS_2026_09_01
                "platform-efs-attestation-2026-11-05" -> PLATFORM_EFS_ATTESTATION_2026_11_05
                "user-profiles-billing-2026-10-01" -> USER_PROFILES_BILLING_2026_10_01
                else -> AnthropicBeta(JsonField.of(value))
            }

        @JsonCreator
        @JvmStatic
        fun of(value: JsonField<String>): AnthropicBeta =
            value.asString().getOrNull()?.let { of(it) } ?: AnthropicBeta(value)
    }

    /** An enum containing [AnthropicBeta]'s known values. */
    enum class Known {
        COMPUTER_USE_2024_10_22,
        COMPUTER_USE_2025_01_24,
        OUTPUT_128K_2025_02_19,
        MCP_CLIENT_2025_04_04,
        MCP_CLIENT_2025_11_20,
        DEV_FULL_THINKING_2025_05_14,
        INTERLEAVED_THINKING_2025_05_14,
        CODE_EXECUTION_2025_05_22,
        CONTEXT_1M_2025_08_07,
        CONTEXT_MANAGEMENT_2025_06_27,
        MODEL_CONTEXT_WINDOW_EXCEEDED_2025_08_26,
        FAST_MODE_2026_02_01,
        OUTPUT_300K_2026_03_24,
        USER_PROFILES_2026_03_24,
        USER_PROFILES_2026_08_18,
        USER_PROFILES_2026_09_04,
        ADVISOR_TOOL_2026_03_01,
        MANAGED_AGENTS_2026_04_01,
        DREAMING_2026_04_21,
        THINKING_TOKEN_COUNT_2026_05_13,
        SERVER_SIDE_FALLBACK_2026_06_01,
        SERVER_SIDE_FALLBACK_2026_07_01,
        FALLBACK_CREDIT_2026_06_01,
        FALLBACK_CREDIT_2026_07_01,
        AGENT_MEMORY_2026_07_22,
        MID_CONVERSATION_TOOL_CHANGES_2026_07_01,
        COMPACT_2026_01_12,
        COMPUTER_USE_2025_11_24,
        MCP_TUNNELS_2026_06_22,
        STRUCTURED_OUTPUTS_2025_11_13,
        TASK_BUDGETS_2026_03_13,
        THINKING_DISPLAY_UPDATES_2026_08_18,
        MID_CONVERSATION_OUTPUT_CONFIG_2026_07_01,
        THINKING_BINDING_CONTROLS_2026_08_01,
        MID_CONVERSATION_SYSTEM_CLEAR_AT_2026_08_21,
        COMPACT_2026_09_04,
        INLINE_TOOLS_2026_09_15,
        MCP_CLIENT_2026_09_15,
        CE_PLUGINS_2026_09_01,
        SPEND_LIMIT_READS_2026_09_26,
        TELEMETRY_DESTINATIONS_2026_08_11,
        WEBHOOKS_2026_10_07,
        ADMIN_USER_SIGN_OUT_2026_10_08,
        MESSAGE_THREADS_2026_08_12,
        ANALYTICS_USAGE_COST_2026_08_24,
        EXPERIMENTAL_CLAUDE_TAG_2026_10_21,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        MESSAGE_BATCHES_2024_09_24,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        PROMPT_CACHING_2024_07_31,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        PDFS_2024_09_25,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        TOKEN_COUNTING_2024_11_01,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        TOKEN_EFFICIENT_TOOLS_2025_02_19,
        @Deprecated(
            "Sending this value selects the beta response shapes. Removing it moves you to the current shapes, so follow the migration steps: https://platform.claude.com/docs/en/build-with-claude/files#migrate-from-files-api-2025-04-14"
        )
        FILES_API_2025_04_14,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        EXTENDED_CACHE_TTL_2025_04_11,
        @Deprecated(
            "Sending this value selects the beta response shapes. Removing it moves you to the current shapes, so follow the migration steps: https://platform.claude.com/docs/en/build-with-claude/skills-guide#migrate-from-skills-2025-10-02"
        )
        SKILLS_2025_10_02,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        CACHE_DIAGNOSIS_2026_04_07,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        CE_USER_MANAGEMENT_2026_07_13,
        ADMIN_IP_ALLOWLIST_2026_10_22,
        CE_CLAUDE_CODE_MANAGED_SETTINGS_2026_10_06,
        CE_CONNECTORS_2026_09_16,
        CE_PROJECT_TAGS_2026_10_09,
        EFS_2026_10_01,
        GOOGLE_MANAGED_DATA_CONTROLS_2026_09_01,
        PLATFORM_EFS_ATTESTATION_2026_11_05,
        USER_PROFILES_BILLING_2026_10_01,
    }

    /**
     * An enum containing [AnthropicBeta]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [AnthropicBeta] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        COMPUTER_USE_2024_10_22,
        COMPUTER_USE_2025_01_24,
        OUTPUT_128K_2025_02_19,
        MCP_CLIENT_2025_04_04,
        MCP_CLIENT_2025_11_20,
        DEV_FULL_THINKING_2025_05_14,
        INTERLEAVED_THINKING_2025_05_14,
        CODE_EXECUTION_2025_05_22,
        CONTEXT_1M_2025_08_07,
        CONTEXT_MANAGEMENT_2025_06_27,
        MODEL_CONTEXT_WINDOW_EXCEEDED_2025_08_26,
        FAST_MODE_2026_02_01,
        OUTPUT_300K_2026_03_24,
        USER_PROFILES_2026_03_24,
        USER_PROFILES_2026_08_18,
        USER_PROFILES_2026_09_04,
        ADVISOR_TOOL_2026_03_01,
        MANAGED_AGENTS_2026_04_01,
        DREAMING_2026_04_21,
        THINKING_TOKEN_COUNT_2026_05_13,
        SERVER_SIDE_FALLBACK_2026_06_01,
        SERVER_SIDE_FALLBACK_2026_07_01,
        FALLBACK_CREDIT_2026_06_01,
        FALLBACK_CREDIT_2026_07_01,
        AGENT_MEMORY_2026_07_22,
        MID_CONVERSATION_TOOL_CHANGES_2026_07_01,
        COMPACT_2026_01_12,
        COMPUTER_USE_2025_11_24,
        MCP_TUNNELS_2026_06_22,
        STRUCTURED_OUTPUTS_2025_11_13,
        TASK_BUDGETS_2026_03_13,
        THINKING_DISPLAY_UPDATES_2026_08_18,
        MID_CONVERSATION_OUTPUT_CONFIG_2026_07_01,
        THINKING_BINDING_CONTROLS_2026_08_01,
        MID_CONVERSATION_SYSTEM_CLEAR_AT_2026_08_21,
        COMPACT_2026_09_04,
        INLINE_TOOLS_2026_09_15,
        MCP_CLIENT_2026_09_15,
        CE_PLUGINS_2026_09_01,
        SPEND_LIMIT_READS_2026_09_26,
        TELEMETRY_DESTINATIONS_2026_08_11,
        WEBHOOKS_2026_10_07,
        ADMIN_USER_SIGN_OUT_2026_10_08,
        MESSAGE_THREADS_2026_08_12,
        ANALYTICS_USAGE_COST_2026_08_24,
        EXPERIMENTAL_CLAUDE_TAG_2026_10_21,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        MESSAGE_BATCHES_2024_09_24,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        PROMPT_CACHING_2024_07_31,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        PDFS_2024_09_25,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        TOKEN_COUNTING_2024_11_01,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        TOKEN_EFFICIENT_TOOLS_2025_02_19,
        @Deprecated(
            "Sending this value selects the beta response shapes. Removing it moves you to the current shapes, so follow the migration steps: https://platform.claude.com/docs/en/build-with-claude/files#migrate-from-files-api-2025-04-14"
        )
        FILES_API_2025_04_14,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        EXTENDED_CACHE_TTL_2025_04_11,
        @Deprecated(
            "Sending this value selects the beta response shapes. Removing it moves you to the current shapes, so follow the migration steps: https://platform.claude.com/docs/en/build-with-claude/skills-guide#migrate-from-skills-2025-10-02"
        )
        SKILLS_2025_10_02,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        CACHE_DIAGNOSIS_2026_04_07,
        @Deprecated("This value is no longer needed. Remove it from your requests.")
        CE_USER_MANAGEMENT_2026_07_13,
        ADMIN_IP_ALLOWLIST_2026_10_22,
        CE_CLAUDE_CODE_MANAGED_SETTINGS_2026_10_06,
        CE_CONNECTORS_2026_09_16,
        CE_PROJECT_TAGS_2026_10_09,
        EFS_2026_10_01,
        GOOGLE_MANAGED_DATA_CONTROLS_2026_09_01,
        PLATFORM_EFS_ATTESTATION_2026_11_05,
        USER_PROFILES_BILLING_2026_10_01,
        /**
         * An enum member indicating that [AnthropicBeta] was instantiated with an unknown value.
         */
        _UNKNOWN,
    }

    /**
     * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if
     * the class was instantiated with an unknown value.
     *
     * Use the [known] method instead if you're certain the value is always known or if you want to
     * throw for the unknown case.
     */
    fun value(): Value =
        when (this) {
            COMPUTER_USE_2024_10_22 -> Value.COMPUTER_USE_2024_10_22
            COMPUTER_USE_2025_01_24 -> Value.COMPUTER_USE_2025_01_24
            OUTPUT_128K_2025_02_19 -> Value.OUTPUT_128K_2025_02_19
            MCP_CLIENT_2025_04_04 -> Value.MCP_CLIENT_2025_04_04
            MCP_CLIENT_2025_11_20 -> Value.MCP_CLIENT_2025_11_20
            DEV_FULL_THINKING_2025_05_14 -> Value.DEV_FULL_THINKING_2025_05_14
            INTERLEAVED_THINKING_2025_05_14 -> Value.INTERLEAVED_THINKING_2025_05_14
            CODE_EXECUTION_2025_05_22 -> Value.CODE_EXECUTION_2025_05_22
            CONTEXT_1M_2025_08_07 -> Value.CONTEXT_1M_2025_08_07
            CONTEXT_MANAGEMENT_2025_06_27 -> Value.CONTEXT_MANAGEMENT_2025_06_27
            MODEL_CONTEXT_WINDOW_EXCEEDED_2025_08_26 ->
                Value.MODEL_CONTEXT_WINDOW_EXCEEDED_2025_08_26
            FAST_MODE_2026_02_01 -> Value.FAST_MODE_2026_02_01
            OUTPUT_300K_2026_03_24 -> Value.OUTPUT_300K_2026_03_24
            USER_PROFILES_2026_03_24 -> Value.USER_PROFILES_2026_03_24
            USER_PROFILES_2026_08_18 -> Value.USER_PROFILES_2026_08_18
            USER_PROFILES_2026_09_04 -> Value.USER_PROFILES_2026_09_04
            ADVISOR_TOOL_2026_03_01 -> Value.ADVISOR_TOOL_2026_03_01
            MANAGED_AGENTS_2026_04_01 -> Value.MANAGED_AGENTS_2026_04_01
            DREAMING_2026_04_21 -> Value.DREAMING_2026_04_21
            THINKING_TOKEN_COUNT_2026_05_13 -> Value.THINKING_TOKEN_COUNT_2026_05_13
            SERVER_SIDE_FALLBACK_2026_06_01 -> Value.SERVER_SIDE_FALLBACK_2026_06_01
            SERVER_SIDE_FALLBACK_2026_07_01 -> Value.SERVER_SIDE_FALLBACK_2026_07_01
            FALLBACK_CREDIT_2026_06_01 -> Value.FALLBACK_CREDIT_2026_06_01
            FALLBACK_CREDIT_2026_07_01 -> Value.FALLBACK_CREDIT_2026_07_01
            AGENT_MEMORY_2026_07_22 -> Value.AGENT_MEMORY_2026_07_22
            MID_CONVERSATION_TOOL_CHANGES_2026_07_01 ->
                Value.MID_CONVERSATION_TOOL_CHANGES_2026_07_01
            COMPACT_2026_01_12 -> Value.COMPACT_2026_01_12
            COMPUTER_USE_2025_11_24 -> Value.COMPUTER_USE_2025_11_24
            MCP_TUNNELS_2026_06_22 -> Value.MCP_TUNNELS_2026_06_22
            STRUCTURED_OUTPUTS_2025_11_13 -> Value.STRUCTURED_OUTPUTS_2025_11_13
            TASK_BUDGETS_2026_03_13 -> Value.TASK_BUDGETS_2026_03_13
            THINKING_DISPLAY_UPDATES_2026_08_18 -> Value.THINKING_DISPLAY_UPDATES_2026_08_18
            MID_CONVERSATION_OUTPUT_CONFIG_2026_07_01 ->
                Value.MID_CONVERSATION_OUTPUT_CONFIG_2026_07_01
            THINKING_BINDING_CONTROLS_2026_08_01 -> Value.THINKING_BINDING_CONTROLS_2026_08_01
            MID_CONVERSATION_SYSTEM_CLEAR_AT_2026_08_21 ->
                Value.MID_CONVERSATION_SYSTEM_CLEAR_AT_2026_08_21
            COMPACT_2026_09_04 -> Value.COMPACT_2026_09_04
            INLINE_TOOLS_2026_09_15 -> Value.INLINE_TOOLS_2026_09_15
            MCP_CLIENT_2026_09_15 -> Value.MCP_CLIENT_2026_09_15
            CE_PLUGINS_2026_09_01 -> Value.CE_PLUGINS_2026_09_01
            SPEND_LIMIT_READS_2026_09_26 -> Value.SPEND_LIMIT_READS_2026_09_26
            TELEMETRY_DESTINATIONS_2026_08_11 -> Value.TELEMETRY_DESTINATIONS_2026_08_11
            WEBHOOKS_2026_10_07 -> Value.WEBHOOKS_2026_10_07
            ADMIN_USER_SIGN_OUT_2026_10_08 -> Value.ADMIN_USER_SIGN_OUT_2026_10_08
            MESSAGE_THREADS_2026_08_12 -> Value.MESSAGE_THREADS_2026_08_12
            ANALYTICS_USAGE_COST_2026_08_24 -> Value.ANALYTICS_USAGE_COST_2026_08_24
            EXPERIMENTAL_CLAUDE_TAG_2026_10_21 -> Value.EXPERIMENTAL_CLAUDE_TAG_2026_10_21
            MESSAGE_BATCHES_2024_09_24 -> Value.MESSAGE_BATCHES_2024_09_24
            PROMPT_CACHING_2024_07_31 -> Value.PROMPT_CACHING_2024_07_31
            PDFS_2024_09_25 -> Value.PDFS_2024_09_25
            TOKEN_COUNTING_2024_11_01 -> Value.TOKEN_COUNTING_2024_11_01
            TOKEN_EFFICIENT_TOOLS_2025_02_19 -> Value.TOKEN_EFFICIENT_TOOLS_2025_02_19
            FILES_API_2025_04_14 -> Value.FILES_API_2025_04_14
            EXTENDED_CACHE_TTL_2025_04_11 -> Value.EXTENDED_CACHE_TTL_2025_04_11
            SKILLS_2025_10_02 -> Value.SKILLS_2025_10_02
            CACHE_DIAGNOSIS_2026_04_07 -> Value.CACHE_DIAGNOSIS_2026_04_07
            CE_USER_MANAGEMENT_2026_07_13 -> Value.CE_USER_MANAGEMENT_2026_07_13
            ADMIN_IP_ALLOWLIST_2026_10_22 -> Value.ADMIN_IP_ALLOWLIST_2026_10_22
            CE_CLAUDE_CODE_MANAGED_SETTINGS_2026_10_06 ->
                Value.CE_CLAUDE_CODE_MANAGED_SETTINGS_2026_10_06
            CE_CONNECTORS_2026_09_16 -> Value.CE_CONNECTORS_2026_09_16
            CE_PROJECT_TAGS_2026_10_09 -> Value.CE_PROJECT_TAGS_2026_10_09
            EFS_2026_10_01 -> Value.EFS_2026_10_01
            GOOGLE_MANAGED_DATA_CONTROLS_2026_09_01 -> Value.GOOGLE_MANAGED_DATA_CONTROLS_2026_09_01
            PLATFORM_EFS_ATTESTATION_2026_11_05 -> Value.PLATFORM_EFS_ATTESTATION_2026_11_05
            USER_PROFILES_BILLING_2026_10_01 -> Value.USER_PROFILES_BILLING_2026_10_01
            else -> Value._UNKNOWN
        }

    /**
     * Returns an enum member corresponding to this class instance's value.
     *
     * Use the [value] method instead if you're uncertain the value is always known and don't want
     * to throw for the unknown case.
     *
     * @throws AnthropicInvalidDataException if this class instance's value is a not a known member.
     */
    fun known(): Known =
        when (this) {
            COMPUTER_USE_2024_10_22 -> Known.COMPUTER_USE_2024_10_22
            COMPUTER_USE_2025_01_24 -> Known.COMPUTER_USE_2025_01_24
            OUTPUT_128K_2025_02_19 -> Known.OUTPUT_128K_2025_02_19
            MCP_CLIENT_2025_04_04 -> Known.MCP_CLIENT_2025_04_04
            MCP_CLIENT_2025_11_20 -> Known.MCP_CLIENT_2025_11_20
            DEV_FULL_THINKING_2025_05_14 -> Known.DEV_FULL_THINKING_2025_05_14
            INTERLEAVED_THINKING_2025_05_14 -> Known.INTERLEAVED_THINKING_2025_05_14
            CODE_EXECUTION_2025_05_22 -> Known.CODE_EXECUTION_2025_05_22
            CONTEXT_1M_2025_08_07 -> Known.CONTEXT_1M_2025_08_07
            CONTEXT_MANAGEMENT_2025_06_27 -> Known.CONTEXT_MANAGEMENT_2025_06_27
            MODEL_CONTEXT_WINDOW_EXCEEDED_2025_08_26 ->
                Known.MODEL_CONTEXT_WINDOW_EXCEEDED_2025_08_26
            FAST_MODE_2026_02_01 -> Known.FAST_MODE_2026_02_01
            OUTPUT_300K_2026_03_24 -> Known.OUTPUT_300K_2026_03_24
            USER_PROFILES_2026_03_24 -> Known.USER_PROFILES_2026_03_24
            USER_PROFILES_2026_08_18 -> Known.USER_PROFILES_2026_08_18
            USER_PROFILES_2026_09_04 -> Known.USER_PROFILES_2026_09_04
            ADVISOR_TOOL_2026_03_01 -> Known.ADVISOR_TOOL_2026_03_01
            MANAGED_AGENTS_2026_04_01 -> Known.MANAGED_AGENTS_2026_04_01
            DREAMING_2026_04_21 -> Known.DREAMING_2026_04_21
            THINKING_TOKEN_COUNT_2026_05_13 -> Known.THINKING_TOKEN_COUNT_2026_05_13
            SERVER_SIDE_FALLBACK_2026_06_01 -> Known.SERVER_SIDE_FALLBACK_2026_06_01
            SERVER_SIDE_FALLBACK_2026_07_01 -> Known.SERVER_SIDE_FALLBACK_2026_07_01
            FALLBACK_CREDIT_2026_06_01 -> Known.FALLBACK_CREDIT_2026_06_01
            FALLBACK_CREDIT_2026_07_01 -> Known.FALLBACK_CREDIT_2026_07_01
            AGENT_MEMORY_2026_07_22 -> Known.AGENT_MEMORY_2026_07_22
            MID_CONVERSATION_TOOL_CHANGES_2026_07_01 ->
                Known.MID_CONVERSATION_TOOL_CHANGES_2026_07_01
            COMPACT_2026_01_12 -> Known.COMPACT_2026_01_12
            COMPUTER_USE_2025_11_24 -> Known.COMPUTER_USE_2025_11_24
            MCP_TUNNELS_2026_06_22 -> Known.MCP_TUNNELS_2026_06_22
            STRUCTURED_OUTPUTS_2025_11_13 -> Known.STRUCTURED_OUTPUTS_2025_11_13
            TASK_BUDGETS_2026_03_13 -> Known.TASK_BUDGETS_2026_03_13
            THINKING_DISPLAY_UPDATES_2026_08_18 -> Known.THINKING_DISPLAY_UPDATES_2026_08_18
            MID_CONVERSATION_OUTPUT_CONFIG_2026_07_01 ->
                Known.MID_CONVERSATION_OUTPUT_CONFIG_2026_07_01
            THINKING_BINDING_CONTROLS_2026_08_01 -> Known.THINKING_BINDING_CONTROLS_2026_08_01
            MID_CONVERSATION_SYSTEM_CLEAR_AT_2026_08_21 ->
                Known.MID_CONVERSATION_SYSTEM_CLEAR_AT_2026_08_21
            COMPACT_2026_09_04 -> Known.COMPACT_2026_09_04
            INLINE_TOOLS_2026_09_15 -> Known.INLINE_TOOLS_2026_09_15
            MCP_CLIENT_2026_09_15 -> Known.MCP_CLIENT_2026_09_15
            CE_PLUGINS_2026_09_01 -> Known.CE_PLUGINS_2026_09_01
            SPEND_LIMIT_READS_2026_09_26 -> Known.SPEND_LIMIT_READS_2026_09_26
            TELEMETRY_DESTINATIONS_2026_08_11 -> Known.TELEMETRY_DESTINATIONS_2026_08_11
            WEBHOOKS_2026_10_07 -> Known.WEBHOOKS_2026_10_07
            ADMIN_USER_SIGN_OUT_2026_10_08 -> Known.ADMIN_USER_SIGN_OUT_2026_10_08
            MESSAGE_THREADS_2026_08_12 -> Known.MESSAGE_THREADS_2026_08_12
            ANALYTICS_USAGE_COST_2026_08_24 -> Known.ANALYTICS_USAGE_COST_2026_08_24
            EXPERIMENTAL_CLAUDE_TAG_2026_10_21 -> Known.EXPERIMENTAL_CLAUDE_TAG_2026_10_21
            MESSAGE_BATCHES_2024_09_24 -> Known.MESSAGE_BATCHES_2024_09_24
            PROMPT_CACHING_2024_07_31 -> Known.PROMPT_CACHING_2024_07_31
            PDFS_2024_09_25 -> Known.PDFS_2024_09_25
            TOKEN_COUNTING_2024_11_01 -> Known.TOKEN_COUNTING_2024_11_01
            TOKEN_EFFICIENT_TOOLS_2025_02_19 -> Known.TOKEN_EFFICIENT_TOOLS_2025_02_19
            FILES_API_2025_04_14 -> Known.FILES_API_2025_04_14
            EXTENDED_CACHE_TTL_2025_04_11 -> Known.EXTENDED_CACHE_TTL_2025_04_11
            SKILLS_2025_10_02 -> Known.SKILLS_2025_10_02
            CACHE_DIAGNOSIS_2026_04_07 -> Known.CACHE_DIAGNOSIS_2026_04_07
            CE_USER_MANAGEMENT_2026_07_13 -> Known.CE_USER_MANAGEMENT_2026_07_13
            ADMIN_IP_ALLOWLIST_2026_10_22 -> Known.ADMIN_IP_ALLOWLIST_2026_10_22
            CE_CLAUDE_CODE_MANAGED_SETTINGS_2026_10_06 ->
                Known.CE_CLAUDE_CODE_MANAGED_SETTINGS_2026_10_06
            CE_CONNECTORS_2026_09_16 -> Known.CE_CONNECTORS_2026_09_16
            CE_PROJECT_TAGS_2026_10_09 -> Known.CE_PROJECT_TAGS_2026_10_09
            EFS_2026_10_01 -> Known.EFS_2026_10_01
            GOOGLE_MANAGED_DATA_CONTROLS_2026_09_01 -> Known.GOOGLE_MANAGED_DATA_CONTROLS_2026_09_01
            PLATFORM_EFS_ATTESTATION_2026_11_05 -> Known.PLATFORM_EFS_ATTESTATION_2026_11_05
            USER_PROFILES_BILLING_2026_10_01 -> Known.USER_PROFILES_BILLING_2026_10_01
            else -> throw AnthropicInvalidDataException("Unknown AnthropicBeta: $value")
        }

    /**
     * Returns this class instance's primitive wire representation.
     *
     * This differs from the [toString] method because that method is primarily for debugging and
     * generally doesn't throw.
     *
     * @throws AnthropicInvalidDataException if this class instance's value does not have the
     *   expected primitive type.
     */
    fun asString(): String =
        _value().asString().orElseThrow { AnthropicInvalidDataException("Value is not a String") }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): AnthropicBeta = apply {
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AnthropicBeta && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}

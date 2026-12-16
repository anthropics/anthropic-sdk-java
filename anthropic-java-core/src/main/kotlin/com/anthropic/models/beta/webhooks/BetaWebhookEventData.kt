package com.anthropic.models.beta.webhooks

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

@JsonDeserialize(using = BetaWebhookEventData.Deserializer::class)
@JsonSerialize(using = BetaWebhookEventData.Serializer::class)
class BetaWebhookEventData
private constructor(
    private val sessionCreated: BetaWebhookSessionCreatedEventData? = null,
    private val sessionPending: BetaWebhookSessionPendingEventData? = null,
    private val sessionRunning: BetaWebhookSessionRunningEventData? = null,
    private val sessionIdled: BetaWebhookSessionIdledEventData? = null,
    private val sessionRequiresAction: BetaWebhookSessionRequiresActionEventData? = null,
    private val sessionArchived: BetaWebhookSessionArchivedEventData? = null,
    private val sessionDeleted: BetaWebhookSessionDeletedEventData? = null,
    private val sessionStatusRescheduled: BetaWebhookSessionStatusRescheduledEventData? = null,
    private val sessionStatusRunStarted: BetaWebhookSessionStatusRunStartedEventData? = null,
    private val sessionStatusIdled: BetaWebhookSessionStatusIdledEventData? = null,
    private val sessionStatusTerminated: BetaWebhookSessionStatusTerminatedEventData? = null,
    private val sessionThreadCreated: BetaWebhookSessionThreadCreatedEventData? = null,
    private val sessionThreadIdled: BetaWebhookSessionThreadIdledEventData? = null,
    private val sessionThreadTerminated: BetaWebhookSessionThreadTerminatedEventData? = null,
    private val sessionOutcomeEvaluationEnded: BetaWebhookSessionOutcomeEvaluationEndedEventData? =
        null,
    private val vaultCreated: BetaWebhookVaultCreatedEventData? = null,
    private val vaultArchived: BetaWebhookVaultArchivedEventData? = null,
    private val vaultDeleted: BetaWebhookVaultDeletedEventData? = null,
    private val vaultCredentialCreated: BetaWebhookVaultCredentialCreatedEventData? = null,
    private val vaultCredentialArchived: BetaWebhookVaultCredentialArchivedEventData? = null,
    private val vaultCredentialDeleted: BetaWebhookVaultCredentialDeletedEventData? = null,
    private val vaultCredentialRefreshFailed: BetaWebhookVaultCredentialRefreshFailedEventData? =
        null,
    private val sessionUpdated: BetaWebhookSessionUpdatedEventData? = null,
    private val agentCreated: BetaWebhookAgentCreatedEventData? = null,
    private val agentArchived: BetaWebhookAgentArchivedEventData? = null,
    private val agentDeleted: BetaWebhookAgentDeletedEventData? = null,
    private val deploymentPaused: BetaWebhookDeploymentPausedEventData? = null,
    private val deploymentRunFailed: BetaWebhookDeploymentRunFailedEventData? = null,
    private val deploymentCreated: BetaWebhookDeploymentCreatedEventData? = null,
    private val deploymentUpdated: BetaWebhookDeploymentUpdatedEventData? = null,
    private val deploymentUnpaused: BetaWebhookDeploymentUnpausedEventData? = null,
    private val agentUpdated: BetaWebhookAgentUpdatedEventData? = null,
    private val deploymentArchived: BetaWebhookDeploymentArchivedEventData? = null,
    private val deploymentRunStarted: BetaWebhookDeploymentRunStartedEventData? = null,
    private val deploymentDeleted: BetaWebhookDeploymentDeletedEventData? = null,
    private val deploymentRunSucceeded: BetaWebhookDeploymentRunSucceededEventData? = null,
    private val environmentCreated: BetaWebhookEnvironmentCreatedEventData? = null,
    private val environmentUpdated: BetaWebhookEnvironmentUpdatedEventData? = null,
    private val environmentArchived: BetaWebhookEnvironmentArchivedEventData? = null,
    private val environmentDeleted: BetaWebhookEnvironmentDeletedEventData? = null,
    private val memoryStoreCreated: BetaWebhookMemoryStoreCreatedEventData? = null,
    private val memoryStoreArchived: BetaWebhookMemoryStoreArchivedEventData? = null,
    private val memoryStoreDeleted: BetaWebhookMemoryStoreDeletedEventData? = null,
    private val sessionBudgetReached: BetaWebhookSessionBudgetReachedEventData? = null,
    private val userProfileEnforcementActionOpened:
        BetaWebhookUserProfileEnforcementActionOpenedEventData? =
        null,
    private val userProfileEnforcementActionResolved:
        BetaWebhookUserProfileEnforcementActionResolvedEventData? =
        null,
    private val userProfileProgramStatusUpdated:
        BetaWebhookUserProfileProgramStatusUpdatedEventData? =
        null,
    private val externalKeyFailed: BetaWebhookExternalKeyFailedEventData? = null,
    private val externalKeyRecovered: BetaWebhookExternalKeyRecoveredEventData? = null,
    private val externalStorageFailed: BetaWebhookExternalStorageFailedEventData? = null,
    private val externalStorageRecovered: BetaWebhookExternalStorageRecoveredEventData? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            sessionCreated != null -> Type.SESSION_CREATED
            sessionPending != null -> Type.SESSION_PENDING
            sessionRunning != null -> Type.SESSION_RUNNING
            sessionIdled != null -> Type.SESSION_IDLED
            sessionRequiresAction != null -> Type.SESSION_REQUIRES_ACTION
            sessionArchived != null -> Type.SESSION_ARCHIVED
            sessionDeleted != null -> Type.SESSION_DELETED
            sessionStatusRescheduled != null -> Type.SESSION_STATUS_RESCHEDULED
            sessionStatusRunStarted != null -> Type.SESSION_STATUS_RUN_STARTED
            sessionStatusIdled != null -> Type.SESSION_STATUS_IDLED
            sessionStatusTerminated != null -> Type.SESSION_STATUS_TERMINATED
            sessionThreadCreated != null -> Type.SESSION_THREAD_CREATED
            sessionThreadIdled != null -> Type.SESSION_THREAD_IDLED
            sessionThreadTerminated != null -> Type.SESSION_THREAD_TERMINATED
            sessionOutcomeEvaluationEnded != null -> Type.SESSION_OUTCOME_EVALUATION_ENDED
            vaultCreated != null -> Type.VAULT_CREATED
            vaultArchived != null -> Type.VAULT_ARCHIVED
            vaultDeleted != null -> Type.VAULT_DELETED
            vaultCredentialCreated != null -> Type.VAULT_CREDENTIAL_CREATED
            vaultCredentialArchived != null -> Type.VAULT_CREDENTIAL_ARCHIVED
            vaultCredentialDeleted != null -> Type.VAULT_CREDENTIAL_DELETED
            vaultCredentialRefreshFailed != null -> Type.VAULT_CREDENTIAL_REFRESH_FAILED
            sessionUpdated != null -> Type.SESSION_UPDATED
            agentCreated != null -> Type.AGENT_CREATED
            agentArchived != null -> Type.AGENT_ARCHIVED
            agentDeleted != null -> Type.AGENT_DELETED
            deploymentPaused != null -> Type.DEPLOYMENT_PAUSED
            deploymentRunFailed != null -> Type.DEPLOYMENT_RUN_FAILED
            deploymentCreated != null -> Type.DEPLOYMENT_CREATED
            deploymentUpdated != null -> Type.DEPLOYMENT_UPDATED
            deploymentUnpaused != null -> Type.DEPLOYMENT_UNPAUSED
            agentUpdated != null -> Type.AGENT_UPDATED
            deploymentArchived != null -> Type.DEPLOYMENT_ARCHIVED
            deploymentRunStarted != null -> Type.DEPLOYMENT_RUN_STARTED
            deploymentDeleted != null -> Type.DEPLOYMENT_DELETED
            deploymentRunSucceeded != null -> Type.DEPLOYMENT_RUN_SUCCEEDED
            environmentCreated != null -> Type.ENVIRONMENT_CREATED
            environmentUpdated != null -> Type.ENVIRONMENT_UPDATED
            environmentArchived != null -> Type.ENVIRONMENT_ARCHIVED
            environmentDeleted != null -> Type.ENVIRONMENT_DELETED
            memoryStoreCreated != null -> Type.MEMORY_STORE_CREATED
            memoryStoreArchived != null -> Type.MEMORY_STORE_ARCHIVED
            memoryStoreDeleted != null -> Type.MEMORY_STORE_DELETED
            sessionBudgetReached != null -> Type.SESSION_BUDGET_REACHED
            userProfileEnforcementActionOpened != null ->
                Type.USER_PROFILE_ENFORCEMENT_ACTION_OPENED
            userProfileEnforcementActionResolved != null ->
                Type.USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED
            userProfileProgramStatusUpdated != null -> Type.USER_PROFILE_PROGRAM_STATUS_UPDATED
            externalKeyFailed != null -> Type.EXTERNAL_KEY_FAILED
            externalKeyRecovered != null -> Type.EXTERNAL_KEY_RECOVERED
            externalStorageFailed != null -> Type.EXTERNAL_STORAGE_FAILED
            externalStorageRecovered != null -> Type.EXTERNAL_STORAGE_RECOVERED
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun id(): String =
        when {
            sessionCreated != null -> sessionCreated.id()
            sessionPending != null -> sessionPending.id()
            sessionRunning != null -> sessionRunning.id()
            sessionIdled != null -> sessionIdled.id()
            sessionRequiresAction != null -> sessionRequiresAction.id()
            sessionArchived != null -> sessionArchived.id()
            sessionDeleted != null -> sessionDeleted.id()
            sessionStatusRescheduled != null -> sessionStatusRescheduled.id()
            sessionStatusRunStarted != null -> sessionStatusRunStarted.id()
            sessionStatusIdled != null -> sessionStatusIdled.id()
            sessionStatusTerminated != null -> sessionStatusTerminated.id()
            sessionThreadCreated != null -> sessionThreadCreated.id()
            sessionThreadIdled != null -> sessionThreadIdled.id()
            sessionThreadTerminated != null -> sessionThreadTerminated.id()
            sessionOutcomeEvaluationEnded != null -> sessionOutcomeEvaluationEnded.id()
            vaultCreated != null -> vaultCreated.id()
            vaultArchived != null -> vaultArchived.id()
            vaultDeleted != null -> vaultDeleted.id()
            vaultCredentialCreated != null -> vaultCredentialCreated.id()
            vaultCredentialArchived != null -> vaultCredentialArchived.id()
            vaultCredentialDeleted != null -> vaultCredentialDeleted.id()
            vaultCredentialRefreshFailed != null -> vaultCredentialRefreshFailed.id()
            sessionUpdated != null -> sessionUpdated.id()
            agentCreated != null -> agentCreated.id()
            agentArchived != null -> agentArchived.id()
            agentDeleted != null -> agentDeleted.id()
            deploymentPaused != null -> deploymentPaused.id()
            deploymentRunFailed != null -> deploymentRunFailed.id()
            deploymentCreated != null -> deploymentCreated.id()
            deploymentUpdated != null -> deploymentUpdated.id()
            deploymentUnpaused != null -> deploymentUnpaused.id()
            agentUpdated != null -> agentUpdated.id()
            deploymentArchived != null -> deploymentArchived.id()
            deploymentRunStarted != null -> deploymentRunStarted.id()
            deploymentDeleted != null -> deploymentDeleted.id()
            deploymentRunSucceeded != null -> deploymentRunSucceeded.id()
            environmentCreated != null -> environmentCreated.id()
            environmentUpdated != null -> environmentUpdated.id()
            environmentArchived != null -> environmentArchived.id()
            environmentDeleted != null -> environmentDeleted.id()
            memoryStoreCreated != null -> memoryStoreCreated.id()
            memoryStoreArchived != null -> memoryStoreArchived.id()
            memoryStoreDeleted != null -> memoryStoreDeleted.id()
            sessionBudgetReached != null -> sessionBudgetReached.id()
            userProfileEnforcementActionOpened != null -> userProfileEnforcementActionOpened.id()
            userProfileEnforcementActionResolved != null ->
                userProfileEnforcementActionResolved.id()
            userProfileProgramStatusUpdated != null -> userProfileProgramStatusUpdated.id()
            externalKeyFailed != null -> externalKeyFailed.id()
            externalKeyRecovered != null -> externalKeyRecovered.id()
            externalStorageFailed != null -> externalStorageFailed.id()
            externalStorageRecovered != null -> externalStorageRecovered.id()
            else -> _json.getProperty<String>("id").getRequired("id")
        }

    fun organizationId(): String =
        when {
            sessionCreated != null -> sessionCreated.organizationId()
            sessionPending != null -> sessionPending.organizationId()
            sessionRunning != null -> sessionRunning.organizationId()
            sessionIdled != null -> sessionIdled.organizationId()
            sessionRequiresAction != null -> sessionRequiresAction.organizationId()
            sessionArchived != null -> sessionArchived.organizationId()
            sessionDeleted != null -> sessionDeleted.organizationId()
            sessionStatusRescheduled != null -> sessionStatusRescheduled.organizationId()
            sessionStatusRunStarted != null -> sessionStatusRunStarted.organizationId()
            sessionStatusIdled != null -> sessionStatusIdled.organizationId()
            sessionStatusTerminated != null -> sessionStatusTerminated.organizationId()
            sessionThreadCreated != null -> sessionThreadCreated.organizationId()
            sessionThreadIdled != null -> sessionThreadIdled.organizationId()
            sessionThreadTerminated != null -> sessionThreadTerminated.organizationId()
            sessionOutcomeEvaluationEnded != null -> sessionOutcomeEvaluationEnded.organizationId()
            vaultCreated != null -> vaultCreated.organizationId()
            vaultArchived != null -> vaultArchived.organizationId()
            vaultDeleted != null -> vaultDeleted.organizationId()
            vaultCredentialCreated != null -> vaultCredentialCreated.organizationId()
            vaultCredentialArchived != null -> vaultCredentialArchived.organizationId()
            vaultCredentialDeleted != null -> vaultCredentialDeleted.organizationId()
            vaultCredentialRefreshFailed != null -> vaultCredentialRefreshFailed.organizationId()
            sessionUpdated != null -> sessionUpdated.organizationId()
            agentCreated != null -> agentCreated.organizationId()
            agentArchived != null -> agentArchived.organizationId()
            agentDeleted != null -> agentDeleted.organizationId()
            deploymentPaused != null -> deploymentPaused.organizationId()
            deploymentRunFailed != null -> deploymentRunFailed.organizationId()
            deploymentCreated != null -> deploymentCreated.organizationId()
            deploymentUpdated != null -> deploymentUpdated.organizationId()
            deploymentUnpaused != null -> deploymentUnpaused.organizationId()
            agentUpdated != null -> agentUpdated.organizationId()
            deploymentArchived != null -> deploymentArchived.organizationId()
            deploymentRunStarted != null -> deploymentRunStarted.organizationId()
            deploymentDeleted != null -> deploymentDeleted.organizationId()
            deploymentRunSucceeded != null -> deploymentRunSucceeded.organizationId()
            environmentCreated != null -> environmentCreated.organizationId()
            environmentUpdated != null -> environmentUpdated.organizationId()
            environmentArchived != null -> environmentArchived.organizationId()
            environmentDeleted != null -> environmentDeleted.organizationId()
            memoryStoreCreated != null -> memoryStoreCreated.organizationId()
            memoryStoreArchived != null -> memoryStoreArchived.organizationId()
            memoryStoreDeleted != null -> memoryStoreDeleted.organizationId()
            sessionBudgetReached != null -> sessionBudgetReached.organizationId()
            userProfileEnforcementActionOpened != null ->
                userProfileEnforcementActionOpened.organizationId()
            userProfileEnforcementActionResolved != null ->
                userProfileEnforcementActionResolved.organizationId()
            userProfileProgramStatusUpdated != null ->
                userProfileProgramStatusUpdated.organizationId()
            externalKeyFailed != null -> externalKeyFailed.organizationId()
            externalKeyRecovered != null -> externalKeyRecovered.organizationId()
            externalStorageFailed != null -> externalStorageFailed.organizationId()
            externalStorageRecovered != null -> externalStorageRecovered.organizationId()
            else -> _json.getProperty<String>("organization_id").getRequired("organization_id")
        }

    fun sessionId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.of(sessionCreated.sessionId())
            sessionPending != null -> Optional.of(sessionPending.sessionId())
            sessionRunning != null -> Optional.of(sessionRunning.sessionId())
            sessionIdled != null -> Optional.of(sessionIdled.sessionId())
            sessionRequiresAction != null -> Optional.of(sessionRequiresAction.sessionId())
            sessionArchived != null -> Optional.of(sessionArchived.sessionId())
            sessionDeleted != null -> Optional.of(sessionDeleted.sessionId())
            sessionStatusRescheduled != null -> Optional.of(sessionStatusRescheduled.sessionId())
            sessionStatusRunStarted != null -> Optional.of(sessionStatusRunStarted.sessionId())
            sessionStatusIdled != null -> Optional.of(sessionStatusIdled.sessionId())
            sessionStatusTerminated != null -> Optional.of(sessionStatusTerminated.sessionId())
            sessionThreadCreated != null -> Optional.of(sessionThreadCreated.sessionId())
            sessionThreadIdled != null -> Optional.of(sessionThreadIdled.sessionId())
            sessionThreadTerminated != null -> Optional.of(sessionThreadTerminated.sessionId())
            sessionOutcomeEvaluationEnded != null ->
                Optional.of(sessionOutcomeEvaluationEnded.sessionId())
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.of(sessionUpdated.sessionId())
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.of(sessionBudgetReached.sessionId())
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("session_id").asKnown()
        }

    fun workspaceId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.of(sessionCreated.workspaceId())
            sessionPending != null -> Optional.of(sessionPending.workspaceId())
            sessionRunning != null -> Optional.of(sessionRunning.workspaceId())
            sessionIdled != null -> Optional.of(sessionIdled.workspaceId())
            sessionRequiresAction != null -> Optional.of(sessionRequiresAction.workspaceId())
            sessionArchived != null -> Optional.of(sessionArchived.workspaceId())
            sessionDeleted != null -> Optional.of(sessionDeleted.workspaceId())
            sessionStatusRescheduled != null -> Optional.of(sessionStatusRescheduled.workspaceId())
            sessionStatusRunStarted != null -> Optional.of(sessionStatusRunStarted.workspaceId())
            sessionStatusIdled != null -> Optional.of(sessionStatusIdled.workspaceId())
            sessionStatusTerminated != null -> Optional.of(sessionStatusTerminated.workspaceId())
            sessionThreadCreated != null -> Optional.of(sessionThreadCreated.workspaceId())
            sessionThreadIdled != null -> Optional.of(sessionThreadIdled.workspaceId())
            sessionThreadTerminated != null -> Optional.of(sessionThreadTerminated.workspaceId())
            sessionOutcomeEvaluationEnded != null ->
                Optional.of(sessionOutcomeEvaluationEnded.workspaceId())
            vaultCreated != null -> Optional.of(vaultCreated.workspaceId())
            vaultArchived != null -> Optional.of(vaultArchived.workspaceId())
            vaultDeleted != null -> Optional.of(vaultDeleted.workspaceId())
            vaultCredentialCreated != null -> Optional.of(vaultCredentialCreated.workspaceId())
            vaultCredentialArchived != null -> Optional.of(vaultCredentialArchived.workspaceId())
            vaultCredentialDeleted != null -> Optional.of(vaultCredentialDeleted.workspaceId())
            vaultCredentialRefreshFailed != null ->
                Optional.of(vaultCredentialRefreshFailed.workspaceId())
            sessionUpdated != null -> Optional.of(sessionUpdated.workspaceId())
            agentCreated != null -> Optional.of(agentCreated.workspaceId())
            agentArchived != null -> Optional.of(agentArchived.workspaceId())
            agentDeleted != null -> Optional.of(agentDeleted.workspaceId())
            deploymentPaused != null -> Optional.of(deploymentPaused.workspaceId())
            deploymentRunFailed != null -> Optional.of(deploymentRunFailed.workspaceId())
            deploymentCreated != null -> Optional.of(deploymentCreated.workspaceId())
            deploymentUpdated != null -> Optional.of(deploymentUpdated.workspaceId())
            deploymentUnpaused != null -> Optional.of(deploymentUnpaused.workspaceId())
            agentUpdated != null -> Optional.of(agentUpdated.workspaceId())
            deploymentArchived != null -> Optional.of(deploymentArchived.workspaceId())
            deploymentRunStarted != null -> Optional.of(deploymentRunStarted.workspaceId())
            deploymentDeleted != null -> Optional.of(deploymentDeleted.workspaceId())
            deploymentRunSucceeded != null -> Optional.of(deploymentRunSucceeded.workspaceId())
            environmentCreated != null -> Optional.of(environmentCreated.workspaceId())
            environmentUpdated != null -> Optional.of(environmentUpdated.workspaceId())
            environmentArchived != null -> Optional.of(environmentArchived.workspaceId())
            environmentDeleted != null -> Optional.of(environmentDeleted.workspaceId())
            memoryStoreCreated != null -> Optional.of(memoryStoreCreated.workspaceId())
            memoryStoreArchived != null -> Optional.of(memoryStoreArchived.workspaceId())
            memoryStoreDeleted != null -> Optional.of(memoryStoreDeleted.workspaceId())
            sessionBudgetReached != null -> Optional.of(sessionBudgetReached.workspaceId())
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("workspace_id").asKnown()
        }

    fun sessionThreadId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.of(sessionThreadCreated.sessionThreadId())
            sessionThreadIdled != null -> Optional.of(sessionThreadIdled.sessionThreadId())
            sessionThreadTerminated != null ->
                Optional.of(sessionThreadTerminated.sessionThreadId())
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("session_thread_id").asKnown()
        }

    fun vaultId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.of(vaultCreated.vaultId())
            vaultArchived != null -> Optional.of(vaultArchived.vaultId())
            vaultDeleted != null -> Optional.of(vaultDeleted.vaultId())
            vaultCredentialCreated != null -> Optional.of(vaultCredentialCreated.vaultId())
            vaultCredentialArchived != null -> Optional.of(vaultCredentialArchived.vaultId())
            vaultCredentialDeleted != null -> Optional.of(vaultCredentialDeleted.vaultId())
            vaultCredentialRefreshFailed != null ->
                Optional.of(vaultCredentialRefreshFailed.vaultId())
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("vault_id").asKnown()
        }

    fun vaultCredentialId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null ->
                Optional.of(vaultCredentialCreated.vaultCredentialId())
            vaultCredentialArchived != null ->
                Optional.of(vaultCredentialArchived.vaultCredentialId())
            vaultCredentialDeleted != null ->
                Optional.of(vaultCredentialDeleted.vaultCredentialId())
            vaultCredentialRefreshFailed != null ->
                Optional.of(vaultCredentialRefreshFailed.vaultCredentialId())
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("vault_credential_id").asKnown()
        }

    fun agentId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.of(agentCreated.agentId())
            agentArchived != null -> Optional.of(agentArchived.agentId())
            agentDeleted != null -> Optional.of(agentDeleted.agentId())
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.of(agentUpdated.agentId())
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("agent_id").asKnown()
        }

    fun deploymentId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.of(deploymentPaused.deploymentId())
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.of(deploymentCreated.deploymentId())
            deploymentUpdated != null -> Optional.of(deploymentUpdated.deploymentId())
            deploymentUnpaused != null -> Optional.of(deploymentUnpaused.deploymentId())
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.of(deploymentArchived.deploymentId())
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.of(deploymentDeleted.deploymentId())
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("deployment_id").asKnown()
        }

    fun deploymentRunId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.of(deploymentRunFailed.deploymentRunId())
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.of(deploymentRunStarted.deploymentRunId())
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.of(deploymentRunSucceeded.deploymentRunId())
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("deployment_run_id").asKnown()
        }

    fun environmentId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.of(environmentCreated.environmentId())
            environmentUpdated != null -> Optional.of(environmentUpdated.environmentId())
            environmentArchived != null -> Optional.of(environmentArchived.environmentId())
            environmentDeleted != null -> Optional.of(environmentDeleted.environmentId())
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("environment_id").asKnown()
        }

    fun memoryStoreId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.of(memoryStoreCreated.memoryStoreId())
            memoryStoreArchived != null -> Optional.of(memoryStoreArchived.memoryStoreId())
            memoryStoreDeleted != null -> Optional.of(memoryStoreDeleted.memoryStoreId())
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("memory_store_id").asKnown()
        }

    fun enforcementActionId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null ->
                Optional.of(userProfileEnforcementActionOpened.enforcementActionId())
            userProfileEnforcementActionResolved != null ->
                Optional.of(userProfileEnforcementActionResolved.enforcementActionId())
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("enforcement_action_id").asKnown()
        }

    fun userProfileId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null ->
                Optional.of(userProfileEnforcementActionOpened.userProfileId())
            userProfileEnforcementActionResolved != null ->
                Optional.of(userProfileEnforcementActionResolved.userProfileId())
            userProfileProgramStatusUpdated != null ->
                Optional.of(userProfileProgramStatusUpdated.userProfileId())
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("user_profile_id").asKnown()
        }

    fun externalKeyId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.of(externalKeyFailed.externalKeyId())
            externalKeyRecovered != null -> Optional.of(externalKeyRecovered.externalKeyId())
            externalStorageFailed != null -> Optional.empty()
            externalStorageRecovered != null -> Optional.empty()
            else -> _json.getProperty<String>("external_key_id").asKnown()
        }

    fun externalStorageId(): Optional<String> =
        when {
            sessionCreated != null -> Optional.empty()
            sessionPending != null -> Optional.empty()
            sessionRunning != null -> Optional.empty()
            sessionIdled != null -> Optional.empty()
            sessionRequiresAction != null -> Optional.empty()
            sessionArchived != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunStarted != null -> Optional.empty()
            sessionStatusIdled != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadIdled != null -> Optional.empty()
            sessionThreadTerminated != null -> Optional.empty()
            sessionOutcomeEvaluationEnded != null -> Optional.empty()
            vaultCreated != null -> Optional.empty()
            vaultArchived != null -> Optional.empty()
            vaultDeleted != null -> Optional.empty()
            vaultCredentialCreated != null -> Optional.empty()
            vaultCredentialArchived != null -> Optional.empty()
            vaultCredentialDeleted != null -> Optional.empty()
            vaultCredentialRefreshFailed != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            agentCreated != null -> Optional.empty()
            agentArchived != null -> Optional.empty()
            agentDeleted != null -> Optional.empty()
            deploymentPaused != null -> Optional.empty()
            deploymentRunFailed != null -> Optional.empty()
            deploymentCreated != null -> Optional.empty()
            deploymentUpdated != null -> Optional.empty()
            deploymentUnpaused != null -> Optional.empty()
            agentUpdated != null -> Optional.empty()
            deploymentArchived != null -> Optional.empty()
            deploymentRunStarted != null -> Optional.empty()
            deploymentDeleted != null -> Optional.empty()
            deploymentRunSucceeded != null -> Optional.empty()
            environmentCreated != null -> Optional.empty()
            environmentUpdated != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            environmentDeleted != null -> Optional.empty()
            memoryStoreCreated != null -> Optional.empty()
            memoryStoreArchived != null -> Optional.empty()
            memoryStoreDeleted != null -> Optional.empty()
            sessionBudgetReached != null -> Optional.empty()
            userProfileEnforcementActionOpened != null -> Optional.empty()
            userProfileEnforcementActionResolved != null -> Optional.empty()
            userProfileProgramStatusUpdated != null -> Optional.empty()
            externalKeyFailed != null -> Optional.empty()
            externalKeyRecovered != null -> Optional.empty()
            externalStorageFailed != null -> Optional.of(externalStorageFailed.externalStorageId())
            externalStorageRecovered != null ->
                Optional.of(externalStorageRecovered.externalStorageId())
            else -> _json.getProperty<String>("external_storage_id").asKnown()
        }

    @Deprecated("This event is never sent, and nothing replaces it.")
    fun sessionCreated(): Optional<BetaWebhookSessionCreatedEventData> =
        Optional.ofNullable(sessionCreated)

    @Deprecated("This event is never sent, and nothing replaces it.")
    fun sessionPending(): Optional<BetaWebhookSessionPendingEventData> =
        Optional.ofNullable(sessionPending)

    @Deprecated("This event is never sent. Use `session.status_run_started` instead.")
    fun sessionRunning(): Optional<BetaWebhookSessionRunningEventData> =
        Optional.ofNullable(sessionRunning)

    @Deprecated("This event is never sent. Use `session.status_idled` instead.")
    fun sessionIdled(): Optional<BetaWebhookSessionIdledEventData> =
        Optional.ofNullable(sessionIdled)

    fun sessionRequiresAction(): Optional<BetaWebhookSessionRequiresActionEventData> =
        Optional.ofNullable(sessionRequiresAction)

    @Deprecated("This event is never sent. Use `session.status_terminated` instead.")
    fun sessionArchived(): Optional<BetaWebhookSessionArchivedEventData> =
        Optional.ofNullable(sessionArchived)

    fun sessionDeleted(): Optional<BetaWebhookSessionDeletedEventData> =
        Optional.ofNullable(sessionDeleted)

    fun sessionStatusRescheduled(): Optional<BetaWebhookSessionStatusRescheduledEventData> =
        Optional.ofNullable(sessionStatusRescheduled)

    fun sessionStatusRunStarted(): Optional<BetaWebhookSessionStatusRunStartedEventData> =
        Optional.ofNullable(sessionStatusRunStarted)

    fun sessionStatusIdled(): Optional<BetaWebhookSessionStatusIdledEventData> =
        Optional.ofNullable(sessionStatusIdled)

    fun sessionStatusTerminated(): Optional<BetaWebhookSessionStatusTerminatedEventData> =
        Optional.ofNullable(sessionStatusTerminated)

    fun sessionThreadCreated(): Optional<BetaWebhookSessionThreadCreatedEventData> =
        Optional.ofNullable(sessionThreadCreated)

    fun sessionThreadIdled(): Optional<BetaWebhookSessionThreadIdledEventData> =
        Optional.ofNullable(sessionThreadIdled)

    fun sessionThreadTerminated(): Optional<BetaWebhookSessionThreadTerminatedEventData> =
        Optional.ofNullable(sessionThreadTerminated)

    fun sessionOutcomeEvaluationEnded():
        Optional<BetaWebhookSessionOutcomeEvaluationEndedEventData> =
        Optional.ofNullable(sessionOutcomeEvaluationEnded)

    fun vaultCreated(): Optional<BetaWebhookVaultCreatedEventData> =
        Optional.ofNullable(vaultCreated)

    fun vaultArchived(): Optional<BetaWebhookVaultArchivedEventData> =
        Optional.ofNullable(vaultArchived)

    fun vaultDeleted(): Optional<BetaWebhookVaultDeletedEventData> =
        Optional.ofNullable(vaultDeleted)

    fun vaultCredentialCreated(): Optional<BetaWebhookVaultCredentialCreatedEventData> =
        Optional.ofNullable(vaultCredentialCreated)

    fun vaultCredentialArchived(): Optional<BetaWebhookVaultCredentialArchivedEventData> =
        Optional.ofNullable(vaultCredentialArchived)

    fun vaultCredentialDeleted(): Optional<BetaWebhookVaultCredentialDeletedEventData> =
        Optional.ofNullable(vaultCredentialDeleted)

    fun vaultCredentialRefreshFailed(): Optional<BetaWebhookVaultCredentialRefreshFailedEventData> =
        Optional.ofNullable(vaultCredentialRefreshFailed)

    fun sessionUpdated(): Optional<BetaWebhookSessionUpdatedEventData> =
        Optional.ofNullable(sessionUpdated)

    fun agentCreated(): Optional<BetaWebhookAgentCreatedEventData> =
        Optional.ofNullable(agentCreated)

    fun agentArchived(): Optional<BetaWebhookAgentArchivedEventData> =
        Optional.ofNullable(agentArchived)

    fun agentDeleted(): Optional<BetaWebhookAgentDeletedEventData> =
        Optional.ofNullable(agentDeleted)

    fun deploymentPaused(): Optional<BetaWebhookDeploymentPausedEventData> =
        Optional.ofNullable(deploymentPaused)

    fun deploymentRunFailed(): Optional<BetaWebhookDeploymentRunFailedEventData> =
        Optional.ofNullable(deploymentRunFailed)

    fun deploymentCreated(): Optional<BetaWebhookDeploymentCreatedEventData> =
        Optional.ofNullable(deploymentCreated)

    fun deploymentUpdated(): Optional<BetaWebhookDeploymentUpdatedEventData> =
        Optional.ofNullable(deploymentUpdated)

    fun deploymentUnpaused(): Optional<BetaWebhookDeploymentUnpausedEventData> =
        Optional.ofNullable(deploymentUnpaused)

    fun agentUpdated(): Optional<BetaWebhookAgentUpdatedEventData> =
        Optional.ofNullable(agentUpdated)

    fun deploymentArchived(): Optional<BetaWebhookDeploymentArchivedEventData> =
        Optional.ofNullable(deploymentArchived)

    fun deploymentRunStarted(): Optional<BetaWebhookDeploymentRunStartedEventData> =
        Optional.ofNullable(deploymentRunStarted)

    fun deploymentDeleted(): Optional<BetaWebhookDeploymentDeletedEventData> =
        Optional.ofNullable(deploymentDeleted)

    fun deploymentRunSucceeded(): Optional<BetaWebhookDeploymentRunSucceededEventData> =
        Optional.ofNullable(deploymentRunSucceeded)

    fun environmentCreated(): Optional<BetaWebhookEnvironmentCreatedEventData> =
        Optional.ofNullable(environmentCreated)

    fun environmentUpdated(): Optional<BetaWebhookEnvironmentUpdatedEventData> =
        Optional.ofNullable(environmentUpdated)

    fun environmentArchived(): Optional<BetaWebhookEnvironmentArchivedEventData> =
        Optional.ofNullable(environmentArchived)

    fun environmentDeleted(): Optional<BetaWebhookEnvironmentDeletedEventData> =
        Optional.ofNullable(environmentDeleted)

    fun memoryStoreCreated(): Optional<BetaWebhookMemoryStoreCreatedEventData> =
        Optional.ofNullable(memoryStoreCreated)

    fun memoryStoreArchived(): Optional<BetaWebhookMemoryStoreArchivedEventData> =
        Optional.ofNullable(memoryStoreArchived)

    fun memoryStoreDeleted(): Optional<BetaWebhookMemoryStoreDeletedEventData> =
        Optional.ofNullable(memoryStoreDeleted)

    fun sessionBudgetReached(): Optional<BetaWebhookSessionBudgetReachedEventData> =
        Optional.ofNullable(sessionBudgetReached)

    fun userProfileEnforcementActionOpened():
        Optional<BetaWebhookUserProfileEnforcementActionOpenedEventData> =
        Optional.ofNullable(userProfileEnforcementActionOpened)

    fun userProfileEnforcementActionResolved():
        Optional<BetaWebhookUserProfileEnforcementActionResolvedEventData> =
        Optional.ofNullable(userProfileEnforcementActionResolved)

    fun userProfileProgramStatusUpdated():
        Optional<BetaWebhookUserProfileProgramStatusUpdatedEventData> =
        Optional.ofNullable(userProfileProgramStatusUpdated)

    fun externalKeyFailed(): Optional<BetaWebhookExternalKeyFailedEventData> =
        Optional.ofNullable(externalKeyFailed)

    fun externalKeyRecovered(): Optional<BetaWebhookExternalKeyRecoveredEventData> =
        Optional.ofNullable(externalKeyRecovered)

    fun externalStorageFailed(): Optional<BetaWebhookExternalStorageFailedEventData> =
        Optional.ofNullable(externalStorageFailed)

    fun externalStorageRecovered(): Optional<BetaWebhookExternalStorageRecoveredEventData> =
        Optional.ofNullable(externalStorageRecovered)

    @Deprecated("This event is never sent, and nothing replaces it.")
    fun isSessionCreated(): Boolean = sessionCreated != null

    @Deprecated("This event is never sent, and nothing replaces it.")
    fun isSessionPending(): Boolean = sessionPending != null

    @Deprecated("This event is never sent. Use `session.status_run_started` instead.")
    fun isSessionRunning(): Boolean = sessionRunning != null

    @Deprecated("This event is never sent. Use `session.status_idled` instead.")
    fun isSessionIdled(): Boolean = sessionIdled != null

    fun isSessionRequiresAction(): Boolean = sessionRequiresAction != null

    @Deprecated("This event is never sent. Use `session.status_terminated` instead.")
    fun isSessionArchived(): Boolean = sessionArchived != null

    fun isSessionDeleted(): Boolean = sessionDeleted != null

    fun isSessionStatusRescheduled(): Boolean = sessionStatusRescheduled != null

    fun isSessionStatusRunStarted(): Boolean = sessionStatusRunStarted != null

    fun isSessionStatusIdled(): Boolean = sessionStatusIdled != null

    fun isSessionStatusTerminated(): Boolean = sessionStatusTerminated != null

    fun isSessionThreadCreated(): Boolean = sessionThreadCreated != null

    fun isSessionThreadIdled(): Boolean = sessionThreadIdled != null

    fun isSessionThreadTerminated(): Boolean = sessionThreadTerminated != null

    fun isSessionOutcomeEvaluationEnded(): Boolean = sessionOutcomeEvaluationEnded != null

    fun isVaultCreated(): Boolean = vaultCreated != null

    fun isVaultArchived(): Boolean = vaultArchived != null

    fun isVaultDeleted(): Boolean = vaultDeleted != null

    fun isVaultCredentialCreated(): Boolean = vaultCredentialCreated != null

    fun isVaultCredentialArchived(): Boolean = vaultCredentialArchived != null

    fun isVaultCredentialDeleted(): Boolean = vaultCredentialDeleted != null

    fun isVaultCredentialRefreshFailed(): Boolean = vaultCredentialRefreshFailed != null

    fun isSessionUpdated(): Boolean = sessionUpdated != null

    fun isAgentCreated(): Boolean = agentCreated != null

    fun isAgentArchived(): Boolean = agentArchived != null

    fun isAgentDeleted(): Boolean = agentDeleted != null

    fun isDeploymentPaused(): Boolean = deploymentPaused != null

    fun isDeploymentRunFailed(): Boolean = deploymentRunFailed != null

    fun isDeploymentCreated(): Boolean = deploymentCreated != null

    fun isDeploymentUpdated(): Boolean = deploymentUpdated != null

    fun isDeploymentUnpaused(): Boolean = deploymentUnpaused != null

    fun isAgentUpdated(): Boolean = agentUpdated != null

    fun isDeploymentArchived(): Boolean = deploymentArchived != null

    fun isDeploymentRunStarted(): Boolean = deploymentRunStarted != null

    fun isDeploymentDeleted(): Boolean = deploymentDeleted != null

    fun isDeploymentRunSucceeded(): Boolean = deploymentRunSucceeded != null

    fun isEnvironmentCreated(): Boolean = environmentCreated != null

    fun isEnvironmentUpdated(): Boolean = environmentUpdated != null

    fun isEnvironmentArchived(): Boolean = environmentArchived != null

    fun isEnvironmentDeleted(): Boolean = environmentDeleted != null

    fun isMemoryStoreCreated(): Boolean = memoryStoreCreated != null

    fun isMemoryStoreArchived(): Boolean = memoryStoreArchived != null

    fun isMemoryStoreDeleted(): Boolean = memoryStoreDeleted != null

    fun isSessionBudgetReached(): Boolean = sessionBudgetReached != null

    fun isUserProfileEnforcementActionOpened(): Boolean = userProfileEnforcementActionOpened != null

    fun isUserProfileEnforcementActionResolved(): Boolean =
        userProfileEnforcementActionResolved != null

    fun isUserProfileProgramStatusUpdated(): Boolean = userProfileProgramStatusUpdated != null

    fun isExternalKeyFailed(): Boolean = externalKeyFailed != null

    fun isExternalKeyRecovered(): Boolean = externalKeyRecovered != null

    fun isExternalStorageFailed(): Boolean = externalStorageFailed != null

    fun isExternalStorageRecovered(): Boolean = externalStorageRecovered != null

    @Deprecated("This event is never sent, and nothing replaces it.")
    fun asSessionCreated(): BetaWebhookSessionCreatedEventData =
        sessionCreated.getOrThrow("sessionCreated")

    @Deprecated("This event is never sent, and nothing replaces it.")
    fun asSessionPending(): BetaWebhookSessionPendingEventData =
        sessionPending.getOrThrow("sessionPending")

    @Deprecated("This event is never sent. Use `session.status_run_started` instead.")
    fun asSessionRunning(): BetaWebhookSessionRunningEventData =
        sessionRunning.getOrThrow("sessionRunning")

    @Deprecated("This event is never sent. Use `session.status_idled` instead.")
    fun asSessionIdled(): BetaWebhookSessionIdledEventData = sessionIdled.getOrThrow("sessionIdled")

    fun asSessionRequiresAction(): BetaWebhookSessionRequiresActionEventData =
        sessionRequiresAction.getOrThrow("sessionRequiresAction")

    @Deprecated("This event is never sent. Use `session.status_terminated` instead.")
    fun asSessionArchived(): BetaWebhookSessionArchivedEventData =
        sessionArchived.getOrThrow("sessionArchived")

    fun asSessionDeleted(): BetaWebhookSessionDeletedEventData =
        sessionDeleted.getOrThrow("sessionDeleted")

    fun asSessionStatusRescheduled(): BetaWebhookSessionStatusRescheduledEventData =
        sessionStatusRescheduled.getOrThrow("sessionStatusRescheduled")

    fun asSessionStatusRunStarted(): BetaWebhookSessionStatusRunStartedEventData =
        sessionStatusRunStarted.getOrThrow("sessionStatusRunStarted")

    fun asSessionStatusIdled(): BetaWebhookSessionStatusIdledEventData =
        sessionStatusIdled.getOrThrow("sessionStatusIdled")

    fun asSessionStatusTerminated(): BetaWebhookSessionStatusTerminatedEventData =
        sessionStatusTerminated.getOrThrow("sessionStatusTerminated")

    fun asSessionThreadCreated(): BetaWebhookSessionThreadCreatedEventData =
        sessionThreadCreated.getOrThrow("sessionThreadCreated")

    fun asSessionThreadIdled(): BetaWebhookSessionThreadIdledEventData =
        sessionThreadIdled.getOrThrow("sessionThreadIdled")

    fun asSessionThreadTerminated(): BetaWebhookSessionThreadTerminatedEventData =
        sessionThreadTerminated.getOrThrow("sessionThreadTerminated")

    fun asSessionOutcomeEvaluationEnded(): BetaWebhookSessionOutcomeEvaluationEndedEventData =
        sessionOutcomeEvaluationEnded.getOrThrow("sessionOutcomeEvaluationEnded")

    fun asVaultCreated(): BetaWebhookVaultCreatedEventData = vaultCreated.getOrThrow("vaultCreated")

    fun asVaultArchived(): BetaWebhookVaultArchivedEventData =
        vaultArchived.getOrThrow("vaultArchived")

    fun asVaultDeleted(): BetaWebhookVaultDeletedEventData = vaultDeleted.getOrThrow("vaultDeleted")

    fun asVaultCredentialCreated(): BetaWebhookVaultCredentialCreatedEventData =
        vaultCredentialCreated.getOrThrow("vaultCredentialCreated")

    fun asVaultCredentialArchived(): BetaWebhookVaultCredentialArchivedEventData =
        vaultCredentialArchived.getOrThrow("vaultCredentialArchived")

    fun asVaultCredentialDeleted(): BetaWebhookVaultCredentialDeletedEventData =
        vaultCredentialDeleted.getOrThrow("vaultCredentialDeleted")

    fun asVaultCredentialRefreshFailed(): BetaWebhookVaultCredentialRefreshFailedEventData =
        vaultCredentialRefreshFailed.getOrThrow("vaultCredentialRefreshFailed")

    fun asSessionUpdated(): BetaWebhookSessionUpdatedEventData =
        sessionUpdated.getOrThrow("sessionUpdated")

    fun asAgentCreated(): BetaWebhookAgentCreatedEventData = agentCreated.getOrThrow("agentCreated")

    fun asAgentArchived(): BetaWebhookAgentArchivedEventData =
        agentArchived.getOrThrow("agentArchived")

    fun asAgentDeleted(): BetaWebhookAgentDeletedEventData = agentDeleted.getOrThrow("agentDeleted")

    fun asDeploymentPaused(): BetaWebhookDeploymentPausedEventData =
        deploymentPaused.getOrThrow("deploymentPaused")

    fun asDeploymentRunFailed(): BetaWebhookDeploymentRunFailedEventData =
        deploymentRunFailed.getOrThrow("deploymentRunFailed")

    fun asDeploymentCreated(): BetaWebhookDeploymentCreatedEventData =
        deploymentCreated.getOrThrow("deploymentCreated")

    fun asDeploymentUpdated(): BetaWebhookDeploymentUpdatedEventData =
        deploymentUpdated.getOrThrow("deploymentUpdated")

    fun asDeploymentUnpaused(): BetaWebhookDeploymentUnpausedEventData =
        deploymentUnpaused.getOrThrow("deploymentUnpaused")

    fun asAgentUpdated(): BetaWebhookAgentUpdatedEventData = agentUpdated.getOrThrow("agentUpdated")

    fun asDeploymentArchived(): BetaWebhookDeploymentArchivedEventData =
        deploymentArchived.getOrThrow("deploymentArchived")

    fun asDeploymentRunStarted(): BetaWebhookDeploymentRunStartedEventData =
        deploymentRunStarted.getOrThrow("deploymentRunStarted")

    fun asDeploymentDeleted(): BetaWebhookDeploymentDeletedEventData =
        deploymentDeleted.getOrThrow("deploymentDeleted")

    fun asDeploymentRunSucceeded(): BetaWebhookDeploymentRunSucceededEventData =
        deploymentRunSucceeded.getOrThrow("deploymentRunSucceeded")

    fun asEnvironmentCreated(): BetaWebhookEnvironmentCreatedEventData =
        environmentCreated.getOrThrow("environmentCreated")

    fun asEnvironmentUpdated(): BetaWebhookEnvironmentUpdatedEventData =
        environmentUpdated.getOrThrow("environmentUpdated")

    fun asEnvironmentArchived(): BetaWebhookEnvironmentArchivedEventData =
        environmentArchived.getOrThrow("environmentArchived")

    fun asEnvironmentDeleted(): BetaWebhookEnvironmentDeletedEventData =
        environmentDeleted.getOrThrow("environmentDeleted")

    fun asMemoryStoreCreated(): BetaWebhookMemoryStoreCreatedEventData =
        memoryStoreCreated.getOrThrow("memoryStoreCreated")

    fun asMemoryStoreArchived(): BetaWebhookMemoryStoreArchivedEventData =
        memoryStoreArchived.getOrThrow("memoryStoreArchived")

    fun asMemoryStoreDeleted(): BetaWebhookMemoryStoreDeletedEventData =
        memoryStoreDeleted.getOrThrow("memoryStoreDeleted")

    fun asSessionBudgetReached(): BetaWebhookSessionBudgetReachedEventData =
        sessionBudgetReached.getOrThrow("sessionBudgetReached")

    fun asUserProfileEnforcementActionOpened():
        BetaWebhookUserProfileEnforcementActionOpenedEventData =
        userProfileEnforcementActionOpened.getOrThrow("userProfileEnforcementActionOpened")

    fun asUserProfileEnforcementActionResolved():
        BetaWebhookUserProfileEnforcementActionResolvedEventData =
        userProfileEnforcementActionResolved.getOrThrow("userProfileEnforcementActionResolved")

    fun asUserProfileProgramStatusUpdated(): BetaWebhookUserProfileProgramStatusUpdatedEventData =
        userProfileProgramStatusUpdated.getOrThrow("userProfileProgramStatusUpdated")

    fun asExternalKeyFailed(): BetaWebhookExternalKeyFailedEventData =
        externalKeyFailed.getOrThrow("externalKeyFailed")

    fun asExternalKeyRecovered(): BetaWebhookExternalKeyRecoveredEventData =
        externalKeyRecovered.getOrThrow("externalKeyRecovered")

    fun asExternalStorageFailed(): BetaWebhookExternalStorageFailedEventData =
        externalStorageFailed.getOrThrow("externalStorageFailed")

    fun asExternalStorageRecovered(): BetaWebhookExternalStorageRecoveredEventData =
        externalStorageRecovered.getOrThrow("externalStorageRecovered")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.anthropic.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = betaWebhookEventData.accept(new BetaWebhookEventData.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitSessionCreated(BetaWebhookSessionCreatedEventData sessionCreated) {
     *         return Optional.of(sessionCreated.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            sessionCreated != null -> visitor.visitSessionCreated(sessionCreated)
            sessionPending != null -> visitor.visitSessionPending(sessionPending)
            sessionRunning != null -> visitor.visitSessionRunning(sessionRunning)
            sessionIdled != null -> visitor.visitSessionIdled(sessionIdled)
            sessionRequiresAction != null ->
                visitor.visitSessionRequiresAction(sessionRequiresAction)
            sessionArchived != null -> visitor.visitSessionArchived(sessionArchived)
            sessionDeleted != null -> visitor.visitSessionDeleted(sessionDeleted)
            sessionStatusRescheduled != null ->
                visitor.visitSessionStatusRescheduled(sessionStatusRescheduled)
            sessionStatusRunStarted != null ->
                visitor.visitSessionStatusRunStarted(sessionStatusRunStarted)
            sessionStatusIdled != null -> visitor.visitSessionStatusIdled(sessionStatusIdled)
            sessionStatusTerminated != null ->
                visitor.visitSessionStatusTerminated(sessionStatusTerminated)
            sessionThreadCreated != null -> visitor.visitSessionThreadCreated(sessionThreadCreated)
            sessionThreadIdled != null -> visitor.visitSessionThreadIdled(sessionThreadIdled)
            sessionThreadTerminated != null ->
                visitor.visitSessionThreadTerminated(sessionThreadTerminated)
            sessionOutcomeEvaluationEnded != null ->
                visitor.visitSessionOutcomeEvaluationEnded(sessionOutcomeEvaluationEnded)
            vaultCreated != null -> visitor.visitVaultCreated(vaultCreated)
            vaultArchived != null -> visitor.visitVaultArchived(vaultArchived)
            vaultDeleted != null -> visitor.visitVaultDeleted(vaultDeleted)
            vaultCredentialCreated != null ->
                visitor.visitVaultCredentialCreated(vaultCredentialCreated)
            vaultCredentialArchived != null ->
                visitor.visitVaultCredentialArchived(vaultCredentialArchived)
            vaultCredentialDeleted != null ->
                visitor.visitVaultCredentialDeleted(vaultCredentialDeleted)
            vaultCredentialRefreshFailed != null ->
                visitor.visitVaultCredentialRefreshFailed(vaultCredentialRefreshFailed)
            sessionUpdated != null -> visitor.visitSessionUpdated(sessionUpdated)
            agentCreated != null -> visitor.visitAgentCreated(agentCreated)
            agentArchived != null -> visitor.visitAgentArchived(agentArchived)
            agentDeleted != null -> visitor.visitAgentDeleted(agentDeleted)
            deploymentPaused != null -> visitor.visitDeploymentPaused(deploymentPaused)
            deploymentRunFailed != null -> visitor.visitDeploymentRunFailed(deploymentRunFailed)
            deploymentCreated != null -> visitor.visitDeploymentCreated(deploymentCreated)
            deploymentUpdated != null -> visitor.visitDeploymentUpdated(deploymentUpdated)
            deploymentUnpaused != null -> visitor.visitDeploymentUnpaused(deploymentUnpaused)
            agentUpdated != null -> visitor.visitAgentUpdated(agentUpdated)
            deploymentArchived != null -> visitor.visitDeploymentArchived(deploymentArchived)
            deploymentRunStarted != null -> visitor.visitDeploymentRunStarted(deploymentRunStarted)
            deploymentDeleted != null -> visitor.visitDeploymentDeleted(deploymentDeleted)
            deploymentRunSucceeded != null ->
                visitor.visitDeploymentRunSucceeded(deploymentRunSucceeded)
            environmentCreated != null -> visitor.visitEnvironmentCreated(environmentCreated)
            environmentUpdated != null -> visitor.visitEnvironmentUpdated(environmentUpdated)
            environmentArchived != null -> visitor.visitEnvironmentArchived(environmentArchived)
            environmentDeleted != null -> visitor.visitEnvironmentDeleted(environmentDeleted)
            memoryStoreCreated != null -> visitor.visitMemoryStoreCreated(memoryStoreCreated)
            memoryStoreArchived != null -> visitor.visitMemoryStoreArchived(memoryStoreArchived)
            memoryStoreDeleted != null -> visitor.visitMemoryStoreDeleted(memoryStoreDeleted)
            sessionBudgetReached != null -> visitor.visitSessionBudgetReached(sessionBudgetReached)
            userProfileEnforcementActionOpened != null ->
                visitor.visitUserProfileEnforcementActionOpened(userProfileEnforcementActionOpened)
            userProfileEnforcementActionResolved != null ->
                visitor.visitUserProfileEnforcementActionResolved(
                    userProfileEnforcementActionResolved
                )
            userProfileProgramStatusUpdated != null ->
                visitor.visitUserProfileProgramStatusUpdated(userProfileProgramStatusUpdated)
            externalKeyFailed != null -> visitor.visitExternalKeyFailed(externalKeyFailed)
            externalKeyRecovered != null -> visitor.visitExternalKeyRecovered(externalKeyRecovered)
            externalStorageFailed != null ->
                visitor.visitExternalStorageFailed(externalStorageFailed)
            externalStorageRecovered != null ->
                visitor.visitExternalStorageRecovered(externalStorageRecovered)
            else -> visitor.unknown(_json)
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
    fun validate(): BetaWebhookEventData = apply {
        if (validated) {
            return@apply
        }

        when {
            sessionCreated != null -> sessionCreated.validate()
            sessionPending != null -> sessionPending.validate()
            sessionRunning != null -> sessionRunning.validate()
            sessionIdled != null -> sessionIdled.validate()
            sessionRequiresAction != null -> sessionRequiresAction.validate()
            sessionArchived != null -> sessionArchived.validate()
            sessionDeleted != null -> sessionDeleted.validate()
            sessionStatusRescheduled != null -> sessionStatusRescheduled.validate()
            sessionStatusRunStarted != null -> sessionStatusRunStarted.validate()
            sessionStatusIdled != null -> sessionStatusIdled.validate()
            sessionStatusTerminated != null -> sessionStatusTerminated.validate()
            sessionThreadCreated != null -> sessionThreadCreated.validate()
            sessionThreadIdled != null -> sessionThreadIdled.validate()
            sessionThreadTerminated != null -> sessionThreadTerminated.validate()
            sessionOutcomeEvaluationEnded != null -> sessionOutcomeEvaluationEnded.validate()
            vaultCreated != null -> vaultCreated.validate()
            vaultArchived != null -> vaultArchived.validate()
            vaultDeleted != null -> vaultDeleted.validate()
            vaultCredentialCreated != null -> vaultCredentialCreated.validate()
            vaultCredentialArchived != null -> vaultCredentialArchived.validate()
            vaultCredentialDeleted != null -> vaultCredentialDeleted.validate()
            vaultCredentialRefreshFailed != null -> vaultCredentialRefreshFailed.validate()
            sessionUpdated != null -> sessionUpdated.validate()
            agentCreated != null -> agentCreated.validate()
            agentArchived != null -> agentArchived.validate()
            agentDeleted != null -> agentDeleted.validate()
            deploymentPaused != null -> deploymentPaused.validate()
            deploymentRunFailed != null -> deploymentRunFailed.validate()
            deploymentCreated != null -> deploymentCreated.validate()
            deploymentUpdated != null -> deploymentUpdated.validate()
            deploymentUnpaused != null -> deploymentUnpaused.validate()
            agentUpdated != null -> agentUpdated.validate()
            deploymentArchived != null -> deploymentArchived.validate()
            deploymentRunStarted != null -> deploymentRunStarted.validate()
            deploymentDeleted != null -> deploymentDeleted.validate()
            deploymentRunSucceeded != null -> deploymentRunSucceeded.validate()
            environmentCreated != null -> environmentCreated.validate()
            environmentUpdated != null -> environmentUpdated.validate()
            environmentArchived != null -> environmentArchived.validate()
            environmentDeleted != null -> environmentDeleted.validate()
            memoryStoreCreated != null -> memoryStoreCreated.validate()
            memoryStoreArchived != null -> memoryStoreArchived.validate()
            memoryStoreDeleted != null -> memoryStoreDeleted.validate()
            sessionBudgetReached != null -> sessionBudgetReached.validate()
            userProfileEnforcementActionOpened != null ->
                userProfileEnforcementActionOpened.validate()
            userProfileEnforcementActionResolved != null ->
                userProfileEnforcementActionResolved.validate()
            userProfileProgramStatusUpdated != null -> userProfileProgramStatusUpdated.validate()
            externalKeyFailed != null -> externalKeyFailed.validate()
            externalKeyRecovered != null -> externalKeyRecovered.validate()
            externalStorageFailed != null -> externalStorageFailed.validate()
            externalStorageRecovered != null -> externalStorageRecovered.validate()
            else -> throw AnthropicInvalidDataException("Unknown BetaWebhookEventData: $_json")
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
        when {
            sessionCreated != null -> sessionCreated.validity()
            sessionPending != null -> sessionPending.validity()
            sessionRunning != null -> sessionRunning.validity()
            sessionIdled != null -> sessionIdled.validity()
            sessionRequiresAction != null -> sessionRequiresAction.validity()
            sessionArchived != null -> sessionArchived.validity()
            sessionDeleted != null -> sessionDeleted.validity()
            sessionStatusRescheduled != null -> sessionStatusRescheduled.validity()
            sessionStatusRunStarted != null -> sessionStatusRunStarted.validity()
            sessionStatusIdled != null -> sessionStatusIdled.validity()
            sessionStatusTerminated != null -> sessionStatusTerminated.validity()
            sessionThreadCreated != null -> sessionThreadCreated.validity()
            sessionThreadIdled != null -> sessionThreadIdled.validity()
            sessionThreadTerminated != null -> sessionThreadTerminated.validity()
            sessionOutcomeEvaluationEnded != null -> sessionOutcomeEvaluationEnded.validity()
            vaultCreated != null -> vaultCreated.validity()
            vaultArchived != null -> vaultArchived.validity()
            vaultDeleted != null -> vaultDeleted.validity()
            vaultCredentialCreated != null -> vaultCredentialCreated.validity()
            vaultCredentialArchived != null -> vaultCredentialArchived.validity()
            vaultCredentialDeleted != null -> vaultCredentialDeleted.validity()
            vaultCredentialRefreshFailed != null -> vaultCredentialRefreshFailed.validity()
            sessionUpdated != null -> sessionUpdated.validity()
            agentCreated != null -> agentCreated.validity()
            agentArchived != null -> agentArchived.validity()
            agentDeleted != null -> agentDeleted.validity()
            deploymentPaused != null -> deploymentPaused.validity()
            deploymentRunFailed != null -> deploymentRunFailed.validity()
            deploymentCreated != null -> deploymentCreated.validity()
            deploymentUpdated != null -> deploymentUpdated.validity()
            deploymentUnpaused != null -> deploymentUnpaused.validity()
            agentUpdated != null -> agentUpdated.validity()
            deploymentArchived != null -> deploymentArchived.validity()
            deploymentRunStarted != null -> deploymentRunStarted.validity()
            deploymentDeleted != null -> deploymentDeleted.validity()
            deploymentRunSucceeded != null -> deploymentRunSucceeded.validity()
            environmentCreated != null -> environmentCreated.validity()
            environmentUpdated != null -> environmentUpdated.validity()
            environmentArchived != null -> environmentArchived.validity()
            environmentDeleted != null -> environmentDeleted.validity()
            memoryStoreCreated != null -> memoryStoreCreated.validity()
            memoryStoreArchived != null -> memoryStoreArchived.validity()
            memoryStoreDeleted != null -> memoryStoreDeleted.validity()
            sessionBudgetReached != null -> sessionBudgetReached.validity()
            userProfileEnforcementActionOpened != null ->
                userProfileEnforcementActionOpened.validity()
            userProfileEnforcementActionResolved != null ->
                userProfileEnforcementActionResolved.validity()
            userProfileProgramStatusUpdated != null -> userProfileProgramStatusUpdated.validity()
            externalKeyFailed != null -> externalKeyFailed.validity()
            externalKeyRecovered != null -> externalKeyRecovered.validity()
            externalStorageFailed != null -> externalStorageFailed.validity()
            externalStorageRecovered != null -> externalStorageRecovered.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaWebhookEventData &&
            sessionCreated == other.sessionCreated &&
            sessionPending == other.sessionPending &&
            sessionRunning == other.sessionRunning &&
            sessionIdled == other.sessionIdled &&
            sessionRequiresAction == other.sessionRequiresAction &&
            sessionArchived == other.sessionArchived &&
            sessionDeleted == other.sessionDeleted &&
            sessionStatusRescheduled == other.sessionStatusRescheduled &&
            sessionStatusRunStarted == other.sessionStatusRunStarted &&
            sessionStatusIdled == other.sessionStatusIdled &&
            sessionStatusTerminated == other.sessionStatusTerminated &&
            sessionThreadCreated == other.sessionThreadCreated &&
            sessionThreadIdled == other.sessionThreadIdled &&
            sessionThreadTerminated == other.sessionThreadTerminated &&
            sessionOutcomeEvaluationEnded == other.sessionOutcomeEvaluationEnded &&
            vaultCreated == other.vaultCreated &&
            vaultArchived == other.vaultArchived &&
            vaultDeleted == other.vaultDeleted &&
            vaultCredentialCreated == other.vaultCredentialCreated &&
            vaultCredentialArchived == other.vaultCredentialArchived &&
            vaultCredentialDeleted == other.vaultCredentialDeleted &&
            vaultCredentialRefreshFailed == other.vaultCredentialRefreshFailed &&
            sessionUpdated == other.sessionUpdated &&
            agentCreated == other.agentCreated &&
            agentArchived == other.agentArchived &&
            agentDeleted == other.agentDeleted &&
            deploymentPaused == other.deploymentPaused &&
            deploymentRunFailed == other.deploymentRunFailed &&
            deploymentCreated == other.deploymentCreated &&
            deploymentUpdated == other.deploymentUpdated &&
            deploymentUnpaused == other.deploymentUnpaused &&
            agentUpdated == other.agentUpdated &&
            deploymentArchived == other.deploymentArchived &&
            deploymentRunStarted == other.deploymentRunStarted &&
            deploymentDeleted == other.deploymentDeleted &&
            deploymentRunSucceeded == other.deploymentRunSucceeded &&
            environmentCreated == other.environmentCreated &&
            environmentUpdated == other.environmentUpdated &&
            environmentArchived == other.environmentArchived &&
            environmentDeleted == other.environmentDeleted &&
            memoryStoreCreated == other.memoryStoreCreated &&
            memoryStoreArchived == other.memoryStoreArchived &&
            memoryStoreDeleted == other.memoryStoreDeleted &&
            sessionBudgetReached == other.sessionBudgetReached &&
            userProfileEnforcementActionOpened == other.userProfileEnforcementActionOpened &&
            userProfileEnforcementActionResolved == other.userProfileEnforcementActionResolved &&
            userProfileProgramStatusUpdated == other.userProfileProgramStatusUpdated &&
            externalKeyFailed == other.externalKeyFailed &&
            externalKeyRecovered == other.externalKeyRecovered &&
            externalStorageFailed == other.externalStorageFailed &&
            externalStorageRecovered == other.externalStorageRecovered
    }

    override fun hashCode(): Int =
        Objects.hash(
            sessionCreated,
            sessionPending,
            sessionRunning,
            sessionIdled,
            sessionRequiresAction,
            sessionArchived,
            sessionDeleted,
            sessionStatusRescheduled,
            sessionStatusRunStarted,
            sessionStatusIdled,
            sessionStatusTerminated,
            sessionThreadCreated,
            sessionThreadIdled,
            sessionThreadTerminated,
            sessionOutcomeEvaluationEnded,
            vaultCreated,
            vaultArchived,
            vaultDeleted,
            vaultCredentialCreated,
            vaultCredentialArchived,
            vaultCredentialDeleted,
            vaultCredentialRefreshFailed,
            sessionUpdated,
            agentCreated,
            agentArchived,
            agentDeleted,
            deploymentPaused,
            deploymentRunFailed,
            deploymentCreated,
            deploymentUpdated,
            deploymentUnpaused,
            agentUpdated,
            deploymentArchived,
            deploymentRunStarted,
            deploymentDeleted,
            deploymentRunSucceeded,
            environmentCreated,
            environmentUpdated,
            environmentArchived,
            environmentDeleted,
            memoryStoreCreated,
            memoryStoreArchived,
            memoryStoreDeleted,
            sessionBudgetReached,
            userProfileEnforcementActionOpened,
            userProfileEnforcementActionResolved,
            userProfileProgramStatusUpdated,
            externalKeyFailed,
            externalKeyRecovered,
            externalStorageFailed,
            externalStorageRecovered,
        )

    override fun toString(): String =
        when {
            sessionCreated != null -> "BetaWebhookEventData{sessionCreated=$sessionCreated}"
            sessionPending != null -> "BetaWebhookEventData{sessionPending=$sessionPending}"
            sessionRunning != null -> "BetaWebhookEventData{sessionRunning=$sessionRunning}"
            sessionIdled != null -> "BetaWebhookEventData{sessionIdled=$sessionIdled}"
            sessionRequiresAction != null ->
                "BetaWebhookEventData{sessionRequiresAction=$sessionRequiresAction}"
            sessionArchived != null -> "BetaWebhookEventData{sessionArchived=$sessionArchived}"
            sessionDeleted != null -> "BetaWebhookEventData{sessionDeleted=$sessionDeleted}"
            sessionStatusRescheduled != null ->
                "BetaWebhookEventData{sessionStatusRescheduled=$sessionStatusRescheduled}"
            sessionStatusRunStarted != null ->
                "BetaWebhookEventData{sessionStatusRunStarted=$sessionStatusRunStarted}"
            sessionStatusIdled != null ->
                "BetaWebhookEventData{sessionStatusIdled=$sessionStatusIdled}"
            sessionStatusTerminated != null ->
                "BetaWebhookEventData{sessionStatusTerminated=$sessionStatusTerminated}"
            sessionThreadCreated != null ->
                "BetaWebhookEventData{sessionThreadCreated=$sessionThreadCreated}"
            sessionThreadIdled != null ->
                "BetaWebhookEventData{sessionThreadIdled=$sessionThreadIdled}"
            sessionThreadTerminated != null ->
                "BetaWebhookEventData{sessionThreadTerminated=$sessionThreadTerminated}"
            sessionOutcomeEvaluationEnded != null ->
                "BetaWebhookEventData{sessionOutcomeEvaluationEnded=$sessionOutcomeEvaluationEnded}"
            vaultCreated != null -> "BetaWebhookEventData{vaultCreated=$vaultCreated}"
            vaultArchived != null -> "BetaWebhookEventData{vaultArchived=$vaultArchived}"
            vaultDeleted != null -> "BetaWebhookEventData{vaultDeleted=$vaultDeleted}"
            vaultCredentialCreated != null ->
                "BetaWebhookEventData{vaultCredentialCreated=$vaultCredentialCreated}"
            vaultCredentialArchived != null ->
                "BetaWebhookEventData{vaultCredentialArchived=$vaultCredentialArchived}"
            vaultCredentialDeleted != null ->
                "BetaWebhookEventData{vaultCredentialDeleted=$vaultCredentialDeleted}"
            vaultCredentialRefreshFailed != null ->
                "BetaWebhookEventData{vaultCredentialRefreshFailed=$vaultCredentialRefreshFailed}"
            sessionUpdated != null -> "BetaWebhookEventData{sessionUpdated=$sessionUpdated}"
            agentCreated != null -> "BetaWebhookEventData{agentCreated=$agentCreated}"
            agentArchived != null -> "BetaWebhookEventData{agentArchived=$agentArchived}"
            agentDeleted != null -> "BetaWebhookEventData{agentDeleted=$agentDeleted}"
            deploymentPaused != null -> "BetaWebhookEventData{deploymentPaused=$deploymentPaused}"
            deploymentRunFailed != null ->
                "BetaWebhookEventData{deploymentRunFailed=$deploymentRunFailed}"
            deploymentCreated != null ->
                "BetaWebhookEventData{deploymentCreated=$deploymentCreated}"
            deploymentUpdated != null ->
                "BetaWebhookEventData{deploymentUpdated=$deploymentUpdated}"
            deploymentUnpaused != null ->
                "BetaWebhookEventData{deploymentUnpaused=$deploymentUnpaused}"
            agentUpdated != null -> "BetaWebhookEventData{agentUpdated=$agentUpdated}"
            deploymentArchived != null ->
                "BetaWebhookEventData{deploymentArchived=$deploymentArchived}"
            deploymentRunStarted != null ->
                "BetaWebhookEventData{deploymentRunStarted=$deploymentRunStarted}"
            deploymentDeleted != null ->
                "BetaWebhookEventData{deploymentDeleted=$deploymentDeleted}"
            deploymentRunSucceeded != null ->
                "BetaWebhookEventData{deploymentRunSucceeded=$deploymentRunSucceeded}"
            environmentCreated != null ->
                "BetaWebhookEventData{environmentCreated=$environmentCreated}"
            environmentUpdated != null ->
                "BetaWebhookEventData{environmentUpdated=$environmentUpdated}"
            environmentArchived != null ->
                "BetaWebhookEventData{environmentArchived=$environmentArchived}"
            environmentDeleted != null ->
                "BetaWebhookEventData{environmentDeleted=$environmentDeleted}"
            memoryStoreCreated != null ->
                "BetaWebhookEventData{memoryStoreCreated=$memoryStoreCreated}"
            memoryStoreArchived != null ->
                "BetaWebhookEventData{memoryStoreArchived=$memoryStoreArchived}"
            memoryStoreDeleted != null ->
                "BetaWebhookEventData{memoryStoreDeleted=$memoryStoreDeleted}"
            sessionBudgetReached != null ->
                "BetaWebhookEventData{sessionBudgetReached=$sessionBudgetReached}"
            userProfileEnforcementActionOpened != null ->
                "BetaWebhookEventData{userProfileEnforcementActionOpened=$userProfileEnforcementActionOpened}"
            userProfileEnforcementActionResolved != null ->
                "BetaWebhookEventData{userProfileEnforcementActionResolved=$userProfileEnforcementActionResolved}"
            userProfileProgramStatusUpdated != null ->
                "BetaWebhookEventData{userProfileProgramStatusUpdated=$userProfileProgramStatusUpdated}"
            externalKeyFailed != null ->
                "BetaWebhookEventData{externalKeyFailed=$externalKeyFailed}"
            externalKeyRecovered != null ->
                "BetaWebhookEventData{externalKeyRecovered=$externalKeyRecovered}"
            externalStorageFailed != null ->
                "BetaWebhookEventData{externalStorageFailed=$externalStorageFailed}"
            externalStorageRecovered != null ->
                "BetaWebhookEventData{externalStorageRecovered=$externalStorageRecovered}"
            _json != null -> "BetaWebhookEventData{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaWebhookEventData")
        }

    companion object {

        @Deprecated("This event is never sent, and nothing replaces it.")
        @JvmStatic
        fun ofSessionCreated(sessionCreated: BetaWebhookSessionCreatedEventData) =
            BetaWebhookEventData(sessionCreated = sessionCreated)

        @Deprecated("This event is never sent, and nothing replaces it.")
        @JvmStatic
        fun ofSessionPending(sessionPending: BetaWebhookSessionPendingEventData) =
            BetaWebhookEventData(sessionPending = sessionPending)

        @Deprecated("This event is never sent. Use `session.status_run_started` instead.")
        @JvmStatic
        fun ofSessionRunning(sessionRunning: BetaWebhookSessionRunningEventData) =
            BetaWebhookEventData(sessionRunning = sessionRunning)

        @Deprecated("This event is never sent. Use `session.status_idled` instead.")
        @JvmStatic
        fun ofSessionIdled(sessionIdled: BetaWebhookSessionIdledEventData) =
            BetaWebhookEventData(sessionIdled = sessionIdled)

        @JvmStatic
        fun ofSessionRequiresAction(
            sessionRequiresAction: BetaWebhookSessionRequiresActionEventData
        ) = BetaWebhookEventData(sessionRequiresAction = sessionRequiresAction)

        @Deprecated("This event is never sent. Use `session.status_terminated` instead.")
        @JvmStatic
        fun ofSessionArchived(sessionArchived: BetaWebhookSessionArchivedEventData) =
            BetaWebhookEventData(sessionArchived = sessionArchived)

        @JvmStatic
        fun ofSessionDeleted(sessionDeleted: BetaWebhookSessionDeletedEventData) =
            BetaWebhookEventData(sessionDeleted = sessionDeleted)

        @JvmStatic
        fun ofSessionStatusRescheduled(
            sessionStatusRescheduled: BetaWebhookSessionStatusRescheduledEventData
        ) = BetaWebhookEventData(sessionStatusRescheduled = sessionStatusRescheduled)

        @JvmStatic
        fun ofSessionStatusRunStarted(
            sessionStatusRunStarted: BetaWebhookSessionStatusRunStartedEventData
        ) = BetaWebhookEventData(sessionStatusRunStarted = sessionStatusRunStarted)

        @JvmStatic
        fun ofSessionStatusIdled(sessionStatusIdled: BetaWebhookSessionStatusIdledEventData) =
            BetaWebhookEventData(sessionStatusIdled = sessionStatusIdled)

        @JvmStatic
        fun ofSessionStatusTerminated(
            sessionStatusTerminated: BetaWebhookSessionStatusTerminatedEventData
        ) = BetaWebhookEventData(sessionStatusTerminated = sessionStatusTerminated)

        @JvmStatic
        fun ofSessionThreadCreated(sessionThreadCreated: BetaWebhookSessionThreadCreatedEventData) =
            BetaWebhookEventData(sessionThreadCreated = sessionThreadCreated)

        @JvmStatic
        fun ofSessionThreadIdled(sessionThreadIdled: BetaWebhookSessionThreadIdledEventData) =
            BetaWebhookEventData(sessionThreadIdled = sessionThreadIdled)

        @JvmStatic
        fun ofSessionThreadTerminated(
            sessionThreadTerminated: BetaWebhookSessionThreadTerminatedEventData
        ) = BetaWebhookEventData(sessionThreadTerminated = sessionThreadTerminated)

        @JvmStatic
        fun ofSessionOutcomeEvaluationEnded(
            sessionOutcomeEvaluationEnded: BetaWebhookSessionOutcomeEvaluationEndedEventData
        ) = BetaWebhookEventData(sessionOutcomeEvaluationEnded = sessionOutcomeEvaluationEnded)

        @JvmStatic
        fun ofVaultCreated(vaultCreated: BetaWebhookVaultCreatedEventData) =
            BetaWebhookEventData(vaultCreated = vaultCreated)

        @JvmStatic
        fun ofVaultArchived(vaultArchived: BetaWebhookVaultArchivedEventData) =
            BetaWebhookEventData(vaultArchived = vaultArchived)

        @JvmStatic
        fun ofVaultDeleted(vaultDeleted: BetaWebhookVaultDeletedEventData) =
            BetaWebhookEventData(vaultDeleted = vaultDeleted)

        @JvmStatic
        fun ofVaultCredentialCreated(
            vaultCredentialCreated: BetaWebhookVaultCredentialCreatedEventData
        ) = BetaWebhookEventData(vaultCredentialCreated = vaultCredentialCreated)

        @JvmStatic
        fun ofVaultCredentialArchived(
            vaultCredentialArchived: BetaWebhookVaultCredentialArchivedEventData
        ) = BetaWebhookEventData(vaultCredentialArchived = vaultCredentialArchived)

        @JvmStatic
        fun ofVaultCredentialDeleted(
            vaultCredentialDeleted: BetaWebhookVaultCredentialDeletedEventData
        ) = BetaWebhookEventData(vaultCredentialDeleted = vaultCredentialDeleted)

        @JvmStatic
        fun ofVaultCredentialRefreshFailed(
            vaultCredentialRefreshFailed: BetaWebhookVaultCredentialRefreshFailedEventData
        ) = BetaWebhookEventData(vaultCredentialRefreshFailed = vaultCredentialRefreshFailed)

        @JvmStatic
        fun ofSessionUpdated(sessionUpdated: BetaWebhookSessionUpdatedEventData) =
            BetaWebhookEventData(sessionUpdated = sessionUpdated)

        @JvmStatic
        fun ofAgentCreated(agentCreated: BetaWebhookAgentCreatedEventData) =
            BetaWebhookEventData(agentCreated = agentCreated)

        @JvmStatic
        fun ofAgentArchived(agentArchived: BetaWebhookAgentArchivedEventData) =
            BetaWebhookEventData(agentArchived = agentArchived)

        @JvmStatic
        fun ofAgentDeleted(agentDeleted: BetaWebhookAgentDeletedEventData) =
            BetaWebhookEventData(agentDeleted = agentDeleted)

        @JvmStatic
        fun ofDeploymentPaused(deploymentPaused: BetaWebhookDeploymentPausedEventData) =
            BetaWebhookEventData(deploymentPaused = deploymentPaused)

        @JvmStatic
        fun ofDeploymentRunFailed(deploymentRunFailed: BetaWebhookDeploymentRunFailedEventData) =
            BetaWebhookEventData(deploymentRunFailed = deploymentRunFailed)

        @JvmStatic
        fun ofDeploymentCreated(deploymentCreated: BetaWebhookDeploymentCreatedEventData) =
            BetaWebhookEventData(deploymentCreated = deploymentCreated)

        @JvmStatic
        fun ofDeploymentUpdated(deploymentUpdated: BetaWebhookDeploymentUpdatedEventData) =
            BetaWebhookEventData(deploymentUpdated = deploymentUpdated)

        @JvmStatic
        fun ofDeploymentUnpaused(deploymentUnpaused: BetaWebhookDeploymentUnpausedEventData) =
            BetaWebhookEventData(deploymentUnpaused = deploymentUnpaused)

        @JvmStatic
        fun ofAgentUpdated(agentUpdated: BetaWebhookAgentUpdatedEventData) =
            BetaWebhookEventData(agentUpdated = agentUpdated)

        @JvmStatic
        fun ofDeploymentArchived(deploymentArchived: BetaWebhookDeploymentArchivedEventData) =
            BetaWebhookEventData(deploymentArchived = deploymentArchived)

        @JvmStatic
        fun ofDeploymentRunStarted(deploymentRunStarted: BetaWebhookDeploymentRunStartedEventData) =
            BetaWebhookEventData(deploymentRunStarted = deploymentRunStarted)

        @JvmStatic
        fun ofDeploymentDeleted(deploymentDeleted: BetaWebhookDeploymentDeletedEventData) =
            BetaWebhookEventData(deploymentDeleted = deploymentDeleted)

        @JvmStatic
        fun ofDeploymentRunSucceeded(
            deploymentRunSucceeded: BetaWebhookDeploymentRunSucceededEventData
        ) = BetaWebhookEventData(deploymentRunSucceeded = deploymentRunSucceeded)

        @JvmStatic
        fun ofEnvironmentCreated(environmentCreated: BetaWebhookEnvironmentCreatedEventData) =
            BetaWebhookEventData(environmentCreated = environmentCreated)

        @JvmStatic
        fun ofEnvironmentUpdated(environmentUpdated: BetaWebhookEnvironmentUpdatedEventData) =
            BetaWebhookEventData(environmentUpdated = environmentUpdated)

        @JvmStatic
        fun ofEnvironmentArchived(environmentArchived: BetaWebhookEnvironmentArchivedEventData) =
            BetaWebhookEventData(environmentArchived = environmentArchived)

        @JvmStatic
        fun ofEnvironmentDeleted(environmentDeleted: BetaWebhookEnvironmentDeletedEventData) =
            BetaWebhookEventData(environmentDeleted = environmentDeleted)

        @JvmStatic
        fun ofMemoryStoreCreated(memoryStoreCreated: BetaWebhookMemoryStoreCreatedEventData) =
            BetaWebhookEventData(memoryStoreCreated = memoryStoreCreated)

        @JvmStatic
        fun ofMemoryStoreArchived(memoryStoreArchived: BetaWebhookMemoryStoreArchivedEventData) =
            BetaWebhookEventData(memoryStoreArchived = memoryStoreArchived)

        @JvmStatic
        fun ofMemoryStoreDeleted(memoryStoreDeleted: BetaWebhookMemoryStoreDeletedEventData) =
            BetaWebhookEventData(memoryStoreDeleted = memoryStoreDeleted)

        @JvmStatic
        fun ofSessionBudgetReached(sessionBudgetReached: BetaWebhookSessionBudgetReachedEventData) =
            BetaWebhookEventData(sessionBudgetReached = sessionBudgetReached)

        @JvmStatic
        fun ofUserProfileEnforcementActionOpened(
            userProfileEnforcementActionOpened:
                BetaWebhookUserProfileEnforcementActionOpenedEventData
        ) =
            BetaWebhookEventData(
                userProfileEnforcementActionOpened = userProfileEnforcementActionOpened
            )

        @JvmStatic
        fun ofUserProfileEnforcementActionResolved(
            userProfileEnforcementActionResolved:
                BetaWebhookUserProfileEnforcementActionResolvedEventData
        ) =
            BetaWebhookEventData(
                userProfileEnforcementActionResolved = userProfileEnforcementActionResolved
            )

        @JvmStatic
        fun ofUserProfileProgramStatusUpdated(
            userProfileProgramStatusUpdated: BetaWebhookUserProfileProgramStatusUpdatedEventData
        ) = BetaWebhookEventData(userProfileProgramStatusUpdated = userProfileProgramStatusUpdated)

        @JvmStatic
        fun ofExternalKeyFailed(externalKeyFailed: BetaWebhookExternalKeyFailedEventData) =
            BetaWebhookEventData(externalKeyFailed = externalKeyFailed)

        @JvmStatic
        fun ofExternalKeyRecovered(externalKeyRecovered: BetaWebhookExternalKeyRecoveredEventData) =
            BetaWebhookEventData(externalKeyRecovered = externalKeyRecovered)

        @JvmStatic
        fun ofExternalStorageFailed(
            externalStorageFailed: BetaWebhookExternalStorageFailedEventData
        ) = BetaWebhookEventData(externalStorageFailed = externalStorageFailed)

        @JvmStatic
        fun ofExternalStorageRecovered(
            externalStorageRecovered: BetaWebhookExternalStorageRecoveredEventData
        ) = BetaWebhookEventData(externalStorageRecovered = externalStorageRecovered)
    }

    /**
     * An interface that defines how to map each variant of [BetaWebhookEventData] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        @Deprecated("This event is never sent, and nothing replaces it.")
        fun visitSessionCreated(sessionCreated: BetaWebhookSessionCreatedEventData): T

        @Deprecated("This event is never sent, and nothing replaces it.")
        fun visitSessionPending(sessionPending: BetaWebhookSessionPendingEventData): T

        @Deprecated("This event is never sent. Use `session.status_run_started` instead.")
        fun visitSessionRunning(sessionRunning: BetaWebhookSessionRunningEventData): T

        @Deprecated("This event is never sent. Use `session.status_idled` instead.")
        fun visitSessionIdled(sessionIdled: BetaWebhookSessionIdledEventData): T

        fun visitSessionRequiresAction(
            sessionRequiresAction: BetaWebhookSessionRequiresActionEventData
        ): T

        @Deprecated("This event is never sent. Use `session.status_terminated` instead.")
        fun visitSessionArchived(sessionArchived: BetaWebhookSessionArchivedEventData): T

        fun visitSessionDeleted(sessionDeleted: BetaWebhookSessionDeletedEventData): T

        fun visitSessionStatusRescheduled(
            sessionStatusRescheduled: BetaWebhookSessionStatusRescheduledEventData
        ): T

        fun visitSessionStatusRunStarted(
            sessionStatusRunStarted: BetaWebhookSessionStatusRunStartedEventData
        ): T

        fun visitSessionStatusIdled(sessionStatusIdled: BetaWebhookSessionStatusIdledEventData): T

        fun visitSessionStatusTerminated(
            sessionStatusTerminated: BetaWebhookSessionStatusTerminatedEventData
        ): T

        fun visitSessionThreadCreated(
            sessionThreadCreated: BetaWebhookSessionThreadCreatedEventData
        ): T

        fun visitSessionThreadIdled(sessionThreadIdled: BetaWebhookSessionThreadIdledEventData): T

        fun visitSessionThreadTerminated(
            sessionThreadTerminated: BetaWebhookSessionThreadTerminatedEventData
        ): T

        fun visitSessionOutcomeEvaluationEnded(
            sessionOutcomeEvaluationEnded: BetaWebhookSessionOutcomeEvaluationEndedEventData
        ): T

        fun visitVaultCreated(vaultCreated: BetaWebhookVaultCreatedEventData): T

        fun visitVaultArchived(vaultArchived: BetaWebhookVaultArchivedEventData): T

        fun visitVaultDeleted(vaultDeleted: BetaWebhookVaultDeletedEventData): T

        fun visitVaultCredentialCreated(
            vaultCredentialCreated: BetaWebhookVaultCredentialCreatedEventData
        ): T

        fun visitVaultCredentialArchived(
            vaultCredentialArchived: BetaWebhookVaultCredentialArchivedEventData
        ): T

        fun visitVaultCredentialDeleted(
            vaultCredentialDeleted: BetaWebhookVaultCredentialDeletedEventData
        ): T

        fun visitVaultCredentialRefreshFailed(
            vaultCredentialRefreshFailed: BetaWebhookVaultCredentialRefreshFailedEventData
        ): T

        fun visitSessionUpdated(sessionUpdated: BetaWebhookSessionUpdatedEventData): T

        fun visitAgentCreated(agentCreated: BetaWebhookAgentCreatedEventData): T

        fun visitAgentArchived(agentArchived: BetaWebhookAgentArchivedEventData): T

        fun visitAgentDeleted(agentDeleted: BetaWebhookAgentDeletedEventData): T

        fun visitDeploymentPaused(deploymentPaused: BetaWebhookDeploymentPausedEventData): T

        fun visitDeploymentRunFailed(
            deploymentRunFailed: BetaWebhookDeploymentRunFailedEventData
        ): T

        fun visitDeploymentCreated(deploymentCreated: BetaWebhookDeploymentCreatedEventData): T

        fun visitDeploymentUpdated(deploymentUpdated: BetaWebhookDeploymentUpdatedEventData): T

        fun visitDeploymentUnpaused(deploymentUnpaused: BetaWebhookDeploymentUnpausedEventData): T

        fun visitAgentUpdated(agentUpdated: BetaWebhookAgentUpdatedEventData): T

        fun visitDeploymentArchived(deploymentArchived: BetaWebhookDeploymentArchivedEventData): T

        fun visitDeploymentRunStarted(
            deploymentRunStarted: BetaWebhookDeploymentRunStartedEventData
        ): T

        fun visitDeploymentDeleted(deploymentDeleted: BetaWebhookDeploymentDeletedEventData): T

        fun visitDeploymentRunSucceeded(
            deploymentRunSucceeded: BetaWebhookDeploymentRunSucceededEventData
        ): T

        fun visitEnvironmentCreated(environmentCreated: BetaWebhookEnvironmentCreatedEventData): T

        fun visitEnvironmentUpdated(environmentUpdated: BetaWebhookEnvironmentUpdatedEventData): T

        fun visitEnvironmentArchived(
            environmentArchived: BetaWebhookEnvironmentArchivedEventData
        ): T

        fun visitEnvironmentDeleted(environmentDeleted: BetaWebhookEnvironmentDeletedEventData): T

        fun visitMemoryStoreCreated(memoryStoreCreated: BetaWebhookMemoryStoreCreatedEventData): T

        fun visitMemoryStoreArchived(
            memoryStoreArchived: BetaWebhookMemoryStoreArchivedEventData
        ): T

        fun visitMemoryStoreDeleted(memoryStoreDeleted: BetaWebhookMemoryStoreDeletedEventData): T

        fun visitSessionBudgetReached(
            sessionBudgetReached: BetaWebhookSessionBudgetReachedEventData
        ): T

        fun visitUserProfileEnforcementActionOpened(
            userProfileEnforcementActionOpened:
                BetaWebhookUserProfileEnforcementActionOpenedEventData
        ): T

        fun visitUserProfileEnforcementActionResolved(
            userProfileEnforcementActionResolved:
                BetaWebhookUserProfileEnforcementActionResolvedEventData
        ): T

        fun visitUserProfileProgramStatusUpdated(
            userProfileProgramStatusUpdated: BetaWebhookUserProfileProgramStatusUpdatedEventData
        ): T

        fun visitExternalKeyFailed(externalKeyFailed: BetaWebhookExternalKeyFailedEventData): T

        fun visitExternalKeyRecovered(
            externalKeyRecovered: BetaWebhookExternalKeyRecoveredEventData
        ): T

        fun visitExternalStorageFailed(
            externalStorageFailed: BetaWebhookExternalStorageFailedEventData
        ): T

        fun visitExternalStorageRecovered(
            externalStorageRecovered: BetaWebhookExternalStorageRecoveredEventData
        ): T

        /**
         * Maps an unknown variant of [BetaWebhookEventData] to a value of type [T].
         *
         * An instance of [BetaWebhookEventData] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaWebhookEventData: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaWebhookEventData>(BetaWebhookEventData::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaWebhookEventData {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "session.created" -> {
                    return deserializeSessionCreated(node, json)
                }
                "session.pending" -> {
                    return deserializeSessionPending(node, json)
                }
                "session.running" -> {
                    return deserializeSessionRunning(node, json)
                }
                "session.idled" -> {
                    return deserializeSessionIdled(node, json)
                }
                "session.requires_action" -> {
                    return deserializeSessionRequiresAction(node, json)
                }
                "session.archived" -> {
                    return deserializeSessionArchived(node, json)
                }
                "session.deleted" -> {
                    return deserializeSessionDeleted(node, json)
                }
                "session.status_rescheduled" -> {
                    return deserializeSessionStatusRescheduled(node, json)
                }
                "session.status_run_started" -> {
                    return deserializeSessionStatusRunStarted(node, json)
                }
                "session.status_idled" -> {
                    return deserializeSessionStatusIdled(node, json)
                }
                "session.status_terminated" -> {
                    return deserializeSessionStatusTerminated(node, json)
                }
                "session.thread_created" -> {
                    return deserializeSessionThreadCreated(node, json)
                }
                "session.thread_idled" -> {
                    return deserializeSessionThreadIdled(node, json)
                }
                "session.thread_terminated" -> {
                    return deserializeSessionThreadTerminated(node, json)
                }
                "session.outcome_evaluation_ended" -> {
                    return deserializeSessionOutcomeEvaluationEnded(node, json)
                }
                "vault.created" -> {
                    return deserializeVaultCreated(node, json)
                }
                "vault.archived" -> {
                    return deserializeVaultArchived(node, json)
                }
                "vault.deleted" -> {
                    return deserializeVaultDeleted(node, json)
                }
                "vault_credential.created" -> {
                    return deserializeVaultCredentialCreated(node, json)
                }
                "vault_credential.archived" -> {
                    return deserializeVaultCredentialArchived(node, json)
                }
                "vault_credential.deleted" -> {
                    return deserializeVaultCredentialDeleted(node, json)
                }
                "vault_credential.refresh_failed" -> {
                    return deserializeVaultCredentialRefreshFailed(node, json)
                }
                "session.updated" -> {
                    return deserializeSessionUpdated(node, json)
                }
                "agent.created" -> {
                    return deserializeAgentCreated(node, json)
                }
                "agent.archived" -> {
                    return deserializeAgentArchived(node, json)
                }
                "agent.deleted" -> {
                    return deserializeAgentDeleted(node, json)
                }
                "deployment.paused" -> {
                    return deserializeDeploymentPaused(node, json)
                }
                "deployment_run.failed" -> {
                    return deserializeDeploymentRunFailed(node, json)
                }
                "deployment.created" -> {
                    return deserializeDeploymentCreated(node, json)
                }
                "deployment.updated" -> {
                    return deserializeDeploymentUpdated(node, json)
                }
                "deployment.unpaused" -> {
                    return deserializeDeploymentUnpaused(node, json)
                }
                "agent.updated" -> {
                    return deserializeAgentUpdated(node, json)
                }
                "deployment.archived" -> {
                    return deserializeDeploymentArchived(node, json)
                }
                "deployment_run.started" -> {
                    return deserializeDeploymentRunStarted(node, json)
                }
                "deployment.deleted" -> {
                    return deserializeDeploymentDeleted(node, json)
                }
                "deployment_run.succeeded" -> {
                    return deserializeDeploymentRunSucceeded(node, json)
                }
                "environment.created" -> {
                    return deserializeEnvironmentCreated(node, json)
                }
                "environment.updated" -> {
                    return deserializeEnvironmentUpdated(node, json)
                }
                "environment.archived" -> {
                    return deserializeEnvironmentArchived(node, json)
                }
                "environment.deleted" -> {
                    return deserializeEnvironmentDeleted(node, json)
                }
                "memory_store.created" -> {
                    return deserializeMemoryStoreCreated(node, json)
                }
                "memory_store.archived" -> {
                    return deserializeMemoryStoreArchived(node, json)
                }
                "memory_store.deleted" -> {
                    return deserializeMemoryStoreDeleted(node, json)
                }
                "session.budget_reached" -> {
                    return deserializeSessionBudgetReached(node, json)
                }
                "user_profile.enforcement_action_opened" -> {
                    return deserializeUserProfileEnforcementActionOpened(node, json)
                }
                "user_profile.enforcement_action_resolved" -> {
                    return deserializeUserProfileEnforcementActionResolved(node, json)
                }
                "user_profile.program_status_updated" -> {
                    return deserializeUserProfileProgramStatusUpdated(node, json)
                }
                "external_key.failed" -> {
                    return deserializeExternalKeyFailed(node, json)
                }
                "external_key.recovered" -> {
                    return deserializeExternalKeyRecovered(node, json)
                }
                "external_storage.failed" -> {
                    return deserializeExternalStorageFailed(node, json)
                }
                "external_storage.recovered" -> {
                    return deserializeExternalStorageRecovered(node, json)
                }
            }

            return BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionCreated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionCreatedEventData>())?.let {
                BetaWebhookEventData(sessionCreated = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionPending(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionPendingEventData>())?.let {
                BetaWebhookEventData(sessionPending = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionRunning(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionRunningEventData>())?.let {
                BetaWebhookEventData(sessionRunning = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionIdled(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionIdledEventData>())?.let {
                BetaWebhookEventData(sessionIdled = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionRequiresAction(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionRequiresActionEventData>())
                ?.let { BetaWebhookEventData(sessionRequiresAction = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionArchived(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionArchivedEventData>())
                ?.let { BetaWebhookEventData(sessionArchived = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionDeleted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionDeletedEventData>())?.let {
                BetaWebhookEventData(sessionDeleted = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionStatusRescheduled(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookSessionStatusRescheduledEventData>(),
                )
                ?.let { BetaWebhookEventData(sessionStatusRescheduled = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionStatusRunStarted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookSessionStatusRunStartedEventData>(),
                )
                ?.let { BetaWebhookEventData(sessionStatusRunStarted = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionStatusIdled(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionStatusIdledEventData>())
                ?.let { BetaWebhookEventData(sessionStatusIdled = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionStatusTerminated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookSessionStatusTerminatedEventData>(),
                )
                ?.let { BetaWebhookEventData(sessionStatusTerminated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionThreadCreated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionThreadCreatedEventData>())
                ?.let { BetaWebhookEventData(sessionThreadCreated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionThreadIdled(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionThreadIdledEventData>())
                ?.let { BetaWebhookEventData(sessionThreadIdled = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionThreadTerminated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookSessionThreadTerminatedEventData>(),
                )
                ?.let { BetaWebhookEventData(sessionThreadTerminated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionOutcomeEvaluationEnded(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookSessionOutcomeEvaluationEndedEventData>(),
                )
                ?.let { BetaWebhookEventData(sessionOutcomeEvaluationEnded = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeVaultCreated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookVaultCreatedEventData>())?.let {
                BetaWebhookEventData(vaultCreated = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeVaultArchived(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookVaultArchivedEventData>())?.let {
                BetaWebhookEventData(vaultArchived = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeVaultDeleted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookVaultDeletedEventData>())?.let {
                BetaWebhookEventData(vaultDeleted = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeVaultCredentialCreated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookVaultCredentialCreatedEventData>(),
                )
                ?.let { BetaWebhookEventData(vaultCredentialCreated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeVaultCredentialArchived(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookVaultCredentialArchivedEventData>(),
                )
                ?.let { BetaWebhookEventData(vaultCredentialArchived = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeVaultCredentialDeleted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookVaultCredentialDeletedEventData>(),
                )
                ?.let { BetaWebhookEventData(vaultCredentialDeleted = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeVaultCredentialRefreshFailed(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookVaultCredentialRefreshFailedEventData>(),
                )
                ?.let { BetaWebhookEventData(vaultCredentialRefreshFailed = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionUpdated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionUpdatedEventData>())?.let {
                BetaWebhookEventData(sessionUpdated = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeAgentCreated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookAgentCreatedEventData>())?.let {
                BetaWebhookEventData(agentCreated = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeAgentArchived(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookAgentArchivedEventData>())?.let {
                BetaWebhookEventData(agentArchived = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeAgentDeleted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookAgentDeletedEventData>())?.let {
                BetaWebhookEventData(agentDeleted = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentPaused(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookDeploymentPausedEventData>())
                ?.let { BetaWebhookEventData(deploymentPaused = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentRunFailed(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookDeploymentRunFailedEventData>())
                ?.let { BetaWebhookEventData(deploymentRunFailed = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentCreated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookDeploymentCreatedEventData>())
                ?.let { BetaWebhookEventData(deploymentCreated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentUpdated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookDeploymentUpdatedEventData>())
                ?.let { BetaWebhookEventData(deploymentUpdated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentUnpaused(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookDeploymentUnpausedEventData>())
                ?.let { BetaWebhookEventData(deploymentUnpaused = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeAgentUpdated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookAgentUpdatedEventData>())?.let {
                BetaWebhookEventData(agentUpdated = it, _json = json)
            } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentArchived(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookDeploymentArchivedEventData>())
                ?.let { BetaWebhookEventData(deploymentArchived = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentRunStarted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookDeploymentRunStartedEventData>())
                ?.let { BetaWebhookEventData(deploymentRunStarted = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentDeleted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookDeploymentDeletedEventData>())
                ?.let { BetaWebhookEventData(deploymentDeleted = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeDeploymentRunSucceeded(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookDeploymentRunSucceededEventData>(),
                )
                ?.let { BetaWebhookEventData(deploymentRunSucceeded = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeEnvironmentCreated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookEnvironmentCreatedEventData>())
                ?.let { BetaWebhookEventData(environmentCreated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeEnvironmentUpdated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookEnvironmentUpdatedEventData>())
                ?.let { BetaWebhookEventData(environmentUpdated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeEnvironmentArchived(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookEnvironmentArchivedEventData>())
                ?.let { BetaWebhookEventData(environmentArchived = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeEnvironmentDeleted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookEnvironmentDeletedEventData>())
                ?.let { BetaWebhookEventData(environmentDeleted = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeMemoryStoreCreated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookMemoryStoreCreatedEventData>())
                ?.let { BetaWebhookEventData(memoryStoreCreated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeMemoryStoreArchived(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookMemoryStoreArchivedEventData>())
                ?.let { BetaWebhookEventData(memoryStoreArchived = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeMemoryStoreDeleted(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookMemoryStoreDeletedEventData>())
                ?.let { BetaWebhookEventData(memoryStoreDeleted = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeSessionBudgetReached(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookSessionBudgetReachedEventData>())
                ?.let { BetaWebhookEventData(sessionBudgetReached = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeUserProfileEnforcementActionOpened(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookUserProfileEnforcementActionOpenedEventData>(),
                )
                ?.let {
                    BetaWebhookEventData(userProfileEnforcementActionOpened = it, _json = json)
                } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeUserProfileEnforcementActionResolved(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookUserProfileEnforcementActionResolvedEventData>(),
                )
                ?.let {
                    BetaWebhookEventData(userProfileEnforcementActionResolved = it, _json = json)
                } ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeUserProfileProgramStatusUpdated(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookUserProfileProgramStatusUpdatedEventData>(),
                )
                ?.let { BetaWebhookEventData(userProfileProgramStatusUpdated = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeExternalKeyFailed(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookExternalKeyFailedEventData>())
                ?.let { BetaWebhookEventData(externalKeyFailed = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeExternalKeyRecovered(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookExternalKeyRecoveredEventData>())
                ?.let { BetaWebhookEventData(externalKeyRecovered = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeExternalStorageFailed(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(node, jacksonTypeRef<BetaWebhookExternalStorageFailedEventData>())
                ?.let { BetaWebhookEventData(externalStorageFailed = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }

        private fun ObjectCodec.deserializeExternalStorageRecovered(
            node: JsonNode,
            json: JsonValue,
        ): BetaWebhookEventData {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWebhookExternalStorageRecoveredEventData>(),
                )
                ?.let { BetaWebhookEventData(externalStorageRecovered = it, _json = json) }
                ?: BetaWebhookEventData(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<BetaWebhookEventData>(BetaWebhookEventData::class) {

        override fun serialize(
            value: BetaWebhookEventData,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.sessionCreated != null -> generator.writeObject(value.sessionCreated)
                value.sessionPending != null -> generator.writeObject(value.sessionPending)
                value.sessionRunning != null -> generator.writeObject(value.sessionRunning)
                value.sessionIdled != null -> generator.writeObject(value.sessionIdled)
                value.sessionRequiresAction != null ->
                    generator.writeObject(value.sessionRequiresAction)
                value.sessionArchived != null -> generator.writeObject(value.sessionArchived)
                value.sessionDeleted != null -> generator.writeObject(value.sessionDeleted)
                value.sessionStatusRescheduled != null ->
                    generator.writeObject(value.sessionStatusRescheduled)
                value.sessionStatusRunStarted != null ->
                    generator.writeObject(value.sessionStatusRunStarted)
                value.sessionStatusIdled != null -> generator.writeObject(value.sessionStatusIdled)
                value.sessionStatusTerminated != null ->
                    generator.writeObject(value.sessionStatusTerminated)
                value.sessionThreadCreated != null ->
                    generator.writeObject(value.sessionThreadCreated)
                value.sessionThreadIdled != null -> generator.writeObject(value.sessionThreadIdled)
                value.sessionThreadTerminated != null ->
                    generator.writeObject(value.sessionThreadTerminated)
                value.sessionOutcomeEvaluationEnded != null ->
                    generator.writeObject(value.sessionOutcomeEvaluationEnded)
                value.vaultCreated != null -> generator.writeObject(value.vaultCreated)
                value.vaultArchived != null -> generator.writeObject(value.vaultArchived)
                value.vaultDeleted != null -> generator.writeObject(value.vaultDeleted)
                value.vaultCredentialCreated != null ->
                    generator.writeObject(value.vaultCredentialCreated)
                value.vaultCredentialArchived != null ->
                    generator.writeObject(value.vaultCredentialArchived)
                value.vaultCredentialDeleted != null ->
                    generator.writeObject(value.vaultCredentialDeleted)
                value.vaultCredentialRefreshFailed != null ->
                    generator.writeObject(value.vaultCredentialRefreshFailed)
                value.sessionUpdated != null -> generator.writeObject(value.sessionUpdated)
                value.agentCreated != null -> generator.writeObject(value.agentCreated)
                value.agentArchived != null -> generator.writeObject(value.agentArchived)
                value.agentDeleted != null -> generator.writeObject(value.agentDeleted)
                value.deploymentPaused != null -> generator.writeObject(value.deploymentPaused)
                value.deploymentRunFailed != null ->
                    generator.writeObject(value.deploymentRunFailed)
                value.deploymentCreated != null -> generator.writeObject(value.deploymentCreated)
                value.deploymentUpdated != null -> generator.writeObject(value.deploymentUpdated)
                value.deploymentUnpaused != null -> generator.writeObject(value.deploymentUnpaused)
                value.agentUpdated != null -> generator.writeObject(value.agentUpdated)
                value.deploymentArchived != null -> generator.writeObject(value.deploymentArchived)
                value.deploymentRunStarted != null ->
                    generator.writeObject(value.deploymentRunStarted)
                value.deploymentDeleted != null -> generator.writeObject(value.deploymentDeleted)
                value.deploymentRunSucceeded != null ->
                    generator.writeObject(value.deploymentRunSucceeded)
                value.environmentCreated != null -> generator.writeObject(value.environmentCreated)
                value.environmentUpdated != null -> generator.writeObject(value.environmentUpdated)
                value.environmentArchived != null ->
                    generator.writeObject(value.environmentArchived)
                value.environmentDeleted != null -> generator.writeObject(value.environmentDeleted)
                value.memoryStoreCreated != null -> generator.writeObject(value.memoryStoreCreated)
                value.memoryStoreArchived != null ->
                    generator.writeObject(value.memoryStoreArchived)
                value.memoryStoreDeleted != null -> generator.writeObject(value.memoryStoreDeleted)
                value.sessionBudgetReached != null ->
                    generator.writeObject(value.sessionBudgetReached)
                value.userProfileEnforcementActionOpened != null ->
                    generator.writeObject(value.userProfileEnforcementActionOpened)
                value.userProfileEnforcementActionResolved != null ->
                    generator.writeObject(value.userProfileEnforcementActionResolved)
                value.userProfileProgramStatusUpdated != null ->
                    generator.writeObject(value.userProfileProgramStatusUpdated)
                value.externalKeyFailed != null -> generator.writeObject(value.externalKeyFailed)
                value.externalKeyRecovered != null ->
                    generator.writeObject(value.externalKeyRecovered)
                value.externalStorageFailed != null ->
                    generator.writeObject(value.externalStorageFailed)
                value.externalStorageRecovered != null ->
                    generator.writeObject(value.externalStorageRecovered)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaWebhookEventData")
            }
        }
    }

    class Type private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val SESSION_CREATED = Type(JsonField.of("session.created"))

            @JvmField val SESSION_PENDING = Type(JsonField.of("session.pending"))

            @JvmField val SESSION_RUNNING = Type(JsonField.of("session.running"))

            @JvmField val SESSION_IDLED = Type(JsonField.of("session.idled"))

            @JvmField val SESSION_REQUIRES_ACTION = Type(JsonField.of("session.requires_action"))

            @JvmField val SESSION_ARCHIVED = Type(JsonField.of("session.archived"))

            @JvmField val SESSION_DELETED = Type(JsonField.of("session.deleted"))

            @JvmField
            val SESSION_STATUS_RESCHEDULED = Type(JsonField.of("session.status_rescheduled"))

            @JvmField
            val SESSION_STATUS_RUN_STARTED = Type(JsonField.of("session.status_run_started"))

            @JvmField val SESSION_STATUS_IDLED = Type(JsonField.of("session.status_idled"))

            @JvmField
            val SESSION_STATUS_TERMINATED = Type(JsonField.of("session.status_terminated"))

            @JvmField val SESSION_THREAD_CREATED = Type(JsonField.of("session.thread_created"))

            @JvmField val SESSION_THREAD_IDLED = Type(JsonField.of("session.thread_idled"))

            @JvmField
            val SESSION_THREAD_TERMINATED = Type(JsonField.of("session.thread_terminated"))

            @JvmField
            val SESSION_OUTCOME_EVALUATION_ENDED =
                Type(JsonField.of("session.outcome_evaluation_ended"))

            @JvmField val VAULT_CREATED = Type(JsonField.of("vault.created"))

            @JvmField val VAULT_ARCHIVED = Type(JsonField.of("vault.archived"))

            @JvmField val VAULT_DELETED = Type(JsonField.of("vault.deleted"))

            @JvmField val VAULT_CREDENTIAL_CREATED = Type(JsonField.of("vault_credential.created"))

            @JvmField
            val VAULT_CREDENTIAL_ARCHIVED = Type(JsonField.of("vault_credential.archived"))

            @JvmField val VAULT_CREDENTIAL_DELETED = Type(JsonField.of("vault_credential.deleted"))

            @JvmField
            val VAULT_CREDENTIAL_REFRESH_FAILED =
                Type(JsonField.of("vault_credential.refresh_failed"))

            @JvmField val SESSION_UPDATED = Type(JsonField.of("session.updated"))

            @JvmField val AGENT_CREATED = Type(JsonField.of("agent.created"))

            @JvmField val AGENT_ARCHIVED = Type(JsonField.of("agent.archived"))

            @JvmField val AGENT_DELETED = Type(JsonField.of("agent.deleted"))

            @JvmField val DEPLOYMENT_PAUSED = Type(JsonField.of("deployment.paused"))

            @JvmField val DEPLOYMENT_RUN_FAILED = Type(JsonField.of("deployment_run.failed"))

            @JvmField val DEPLOYMENT_CREATED = Type(JsonField.of("deployment.created"))

            @JvmField val DEPLOYMENT_UPDATED = Type(JsonField.of("deployment.updated"))

            @JvmField val DEPLOYMENT_UNPAUSED = Type(JsonField.of("deployment.unpaused"))

            @JvmField val AGENT_UPDATED = Type(JsonField.of("agent.updated"))

            @JvmField val DEPLOYMENT_ARCHIVED = Type(JsonField.of("deployment.archived"))

            @JvmField val DEPLOYMENT_RUN_STARTED = Type(JsonField.of("deployment_run.started"))

            @JvmField val DEPLOYMENT_DELETED = Type(JsonField.of("deployment.deleted"))

            @JvmField val DEPLOYMENT_RUN_SUCCEEDED = Type(JsonField.of("deployment_run.succeeded"))

            @JvmField val ENVIRONMENT_CREATED = Type(JsonField.of("environment.created"))

            @JvmField val ENVIRONMENT_UPDATED = Type(JsonField.of("environment.updated"))

            @JvmField val ENVIRONMENT_ARCHIVED = Type(JsonField.of("environment.archived"))

            @JvmField val ENVIRONMENT_DELETED = Type(JsonField.of("environment.deleted"))

            @JvmField val MEMORY_STORE_CREATED = Type(JsonField.of("memory_store.created"))

            @JvmField val MEMORY_STORE_ARCHIVED = Type(JsonField.of("memory_store.archived"))

            @JvmField val MEMORY_STORE_DELETED = Type(JsonField.of("memory_store.deleted"))

            @JvmField val SESSION_BUDGET_REACHED = Type(JsonField.of("session.budget_reached"))

            @JvmField
            val USER_PROFILE_ENFORCEMENT_ACTION_OPENED =
                Type(JsonField.of("user_profile.enforcement_action_opened"))

            @JvmField
            val USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED =
                Type(JsonField.of("user_profile.enforcement_action_resolved"))

            @JvmField
            val USER_PROFILE_PROGRAM_STATUS_UPDATED =
                Type(JsonField.of("user_profile.program_status_updated"))

            @JvmField val EXTERNAL_KEY_FAILED = Type(JsonField.of("external_key.failed"))

            @JvmField val EXTERNAL_KEY_RECOVERED = Type(JsonField.of("external_key.recovered"))

            @JvmField val EXTERNAL_STORAGE_FAILED = Type(JsonField.of("external_storage.failed"))

            @JvmField
            val EXTERNAL_STORAGE_RECOVERED = Type(JsonField.of("external_storage.recovered"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "session.created" -> SESSION_CREATED
                    "session.pending" -> SESSION_PENDING
                    "session.running" -> SESSION_RUNNING
                    "session.idled" -> SESSION_IDLED
                    "session.requires_action" -> SESSION_REQUIRES_ACTION
                    "session.archived" -> SESSION_ARCHIVED
                    "session.deleted" -> SESSION_DELETED
                    "session.status_rescheduled" -> SESSION_STATUS_RESCHEDULED
                    "session.status_run_started" -> SESSION_STATUS_RUN_STARTED
                    "session.status_idled" -> SESSION_STATUS_IDLED
                    "session.status_terminated" -> SESSION_STATUS_TERMINATED
                    "session.thread_created" -> SESSION_THREAD_CREATED
                    "session.thread_idled" -> SESSION_THREAD_IDLED
                    "session.thread_terminated" -> SESSION_THREAD_TERMINATED
                    "session.outcome_evaluation_ended" -> SESSION_OUTCOME_EVALUATION_ENDED
                    "vault.created" -> VAULT_CREATED
                    "vault.archived" -> VAULT_ARCHIVED
                    "vault.deleted" -> VAULT_DELETED
                    "vault_credential.created" -> VAULT_CREDENTIAL_CREATED
                    "vault_credential.archived" -> VAULT_CREDENTIAL_ARCHIVED
                    "vault_credential.deleted" -> VAULT_CREDENTIAL_DELETED
                    "vault_credential.refresh_failed" -> VAULT_CREDENTIAL_REFRESH_FAILED
                    "session.updated" -> SESSION_UPDATED
                    "agent.created" -> AGENT_CREATED
                    "agent.archived" -> AGENT_ARCHIVED
                    "agent.deleted" -> AGENT_DELETED
                    "deployment.paused" -> DEPLOYMENT_PAUSED
                    "deployment_run.failed" -> DEPLOYMENT_RUN_FAILED
                    "deployment.created" -> DEPLOYMENT_CREATED
                    "deployment.updated" -> DEPLOYMENT_UPDATED
                    "deployment.unpaused" -> DEPLOYMENT_UNPAUSED
                    "agent.updated" -> AGENT_UPDATED
                    "deployment.archived" -> DEPLOYMENT_ARCHIVED
                    "deployment_run.started" -> DEPLOYMENT_RUN_STARTED
                    "deployment.deleted" -> DEPLOYMENT_DELETED
                    "deployment_run.succeeded" -> DEPLOYMENT_RUN_SUCCEEDED
                    "environment.created" -> ENVIRONMENT_CREATED
                    "environment.updated" -> ENVIRONMENT_UPDATED
                    "environment.archived" -> ENVIRONMENT_ARCHIVED
                    "environment.deleted" -> ENVIRONMENT_DELETED
                    "memory_store.created" -> MEMORY_STORE_CREATED
                    "memory_store.archived" -> MEMORY_STORE_ARCHIVED
                    "memory_store.deleted" -> MEMORY_STORE_DELETED
                    "session.budget_reached" -> SESSION_BUDGET_REACHED
                    "user_profile.enforcement_action_opened" ->
                        USER_PROFILE_ENFORCEMENT_ACTION_OPENED
                    "user_profile.enforcement_action_resolved" ->
                        USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED
                    "user_profile.program_status_updated" -> USER_PROFILE_PROGRAM_STATUS_UPDATED
                    "external_key.failed" -> EXTERNAL_KEY_FAILED
                    "external_key.recovered" -> EXTERNAL_KEY_RECOVERED
                    "external_storage.failed" -> EXTERNAL_STORAGE_FAILED
                    "external_storage.recovered" -> EXTERNAL_STORAGE_RECOVERED
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            SESSION_CREATED,
            SESSION_PENDING,
            SESSION_RUNNING,
            SESSION_IDLED,
            SESSION_REQUIRES_ACTION,
            SESSION_ARCHIVED,
            SESSION_DELETED,
            SESSION_STATUS_RESCHEDULED,
            SESSION_STATUS_RUN_STARTED,
            SESSION_STATUS_IDLED,
            SESSION_STATUS_TERMINATED,
            SESSION_THREAD_CREATED,
            SESSION_THREAD_IDLED,
            SESSION_THREAD_TERMINATED,
            SESSION_OUTCOME_EVALUATION_ENDED,
            VAULT_CREATED,
            VAULT_ARCHIVED,
            VAULT_DELETED,
            VAULT_CREDENTIAL_CREATED,
            VAULT_CREDENTIAL_ARCHIVED,
            VAULT_CREDENTIAL_DELETED,
            VAULT_CREDENTIAL_REFRESH_FAILED,
            SESSION_UPDATED,
            AGENT_CREATED,
            AGENT_ARCHIVED,
            AGENT_DELETED,
            DEPLOYMENT_PAUSED,
            DEPLOYMENT_RUN_FAILED,
            DEPLOYMENT_CREATED,
            DEPLOYMENT_UPDATED,
            DEPLOYMENT_UNPAUSED,
            AGENT_UPDATED,
            DEPLOYMENT_ARCHIVED,
            DEPLOYMENT_RUN_STARTED,
            DEPLOYMENT_DELETED,
            DEPLOYMENT_RUN_SUCCEEDED,
            ENVIRONMENT_CREATED,
            ENVIRONMENT_UPDATED,
            ENVIRONMENT_ARCHIVED,
            ENVIRONMENT_DELETED,
            MEMORY_STORE_CREATED,
            MEMORY_STORE_ARCHIVED,
            MEMORY_STORE_DELETED,
            SESSION_BUDGET_REACHED,
            USER_PROFILE_ENFORCEMENT_ACTION_OPENED,
            USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED,
            USER_PROFILE_PROGRAM_STATUS_UPDATED,
            EXTERNAL_KEY_FAILED,
            EXTERNAL_KEY_RECOVERED,
            EXTERNAL_STORAGE_FAILED,
            EXTERNAL_STORAGE_RECOVERED,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            SESSION_CREATED,
            SESSION_PENDING,
            SESSION_RUNNING,
            SESSION_IDLED,
            SESSION_REQUIRES_ACTION,
            SESSION_ARCHIVED,
            SESSION_DELETED,
            SESSION_STATUS_RESCHEDULED,
            SESSION_STATUS_RUN_STARTED,
            SESSION_STATUS_IDLED,
            SESSION_STATUS_TERMINATED,
            SESSION_THREAD_CREATED,
            SESSION_THREAD_IDLED,
            SESSION_THREAD_TERMINATED,
            SESSION_OUTCOME_EVALUATION_ENDED,
            VAULT_CREATED,
            VAULT_ARCHIVED,
            VAULT_DELETED,
            VAULT_CREDENTIAL_CREATED,
            VAULT_CREDENTIAL_ARCHIVED,
            VAULT_CREDENTIAL_DELETED,
            VAULT_CREDENTIAL_REFRESH_FAILED,
            SESSION_UPDATED,
            AGENT_CREATED,
            AGENT_ARCHIVED,
            AGENT_DELETED,
            DEPLOYMENT_PAUSED,
            DEPLOYMENT_RUN_FAILED,
            DEPLOYMENT_CREATED,
            DEPLOYMENT_UPDATED,
            DEPLOYMENT_UNPAUSED,
            AGENT_UPDATED,
            DEPLOYMENT_ARCHIVED,
            DEPLOYMENT_RUN_STARTED,
            DEPLOYMENT_DELETED,
            DEPLOYMENT_RUN_SUCCEEDED,
            ENVIRONMENT_CREATED,
            ENVIRONMENT_UPDATED,
            ENVIRONMENT_ARCHIVED,
            ENVIRONMENT_DELETED,
            MEMORY_STORE_CREATED,
            MEMORY_STORE_ARCHIVED,
            MEMORY_STORE_DELETED,
            SESSION_BUDGET_REACHED,
            USER_PROFILE_ENFORCEMENT_ACTION_OPENED,
            USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED,
            USER_PROFILE_PROGRAM_STATUS_UPDATED,
            EXTERNAL_KEY_FAILED,
            EXTERNAL_KEY_RECOVERED,
            EXTERNAL_STORAGE_FAILED,
            EXTERNAL_STORAGE_RECOVERED,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                SESSION_CREATED -> Value.SESSION_CREATED
                SESSION_PENDING -> Value.SESSION_PENDING
                SESSION_RUNNING -> Value.SESSION_RUNNING
                SESSION_IDLED -> Value.SESSION_IDLED
                SESSION_REQUIRES_ACTION -> Value.SESSION_REQUIRES_ACTION
                SESSION_ARCHIVED -> Value.SESSION_ARCHIVED
                SESSION_DELETED -> Value.SESSION_DELETED
                SESSION_STATUS_RESCHEDULED -> Value.SESSION_STATUS_RESCHEDULED
                SESSION_STATUS_RUN_STARTED -> Value.SESSION_STATUS_RUN_STARTED
                SESSION_STATUS_IDLED -> Value.SESSION_STATUS_IDLED
                SESSION_STATUS_TERMINATED -> Value.SESSION_STATUS_TERMINATED
                SESSION_THREAD_CREATED -> Value.SESSION_THREAD_CREATED
                SESSION_THREAD_IDLED -> Value.SESSION_THREAD_IDLED
                SESSION_THREAD_TERMINATED -> Value.SESSION_THREAD_TERMINATED
                SESSION_OUTCOME_EVALUATION_ENDED -> Value.SESSION_OUTCOME_EVALUATION_ENDED
                VAULT_CREATED -> Value.VAULT_CREATED
                VAULT_ARCHIVED -> Value.VAULT_ARCHIVED
                VAULT_DELETED -> Value.VAULT_DELETED
                VAULT_CREDENTIAL_CREATED -> Value.VAULT_CREDENTIAL_CREATED
                VAULT_CREDENTIAL_ARCHIVED -> Value.VAULT_CREDENTIAL_ARCHIVED
                VAULT_CREDENTIAL_DELETED -> Value.VAULT_CREDENTIAL_DELETED
                VAULT_CREDENTIAL_REFRESH_FAILED -> Value.VAULT_CREDENTIAL_REFRESH_FAILED
                SESSION_UPDATED -> Value.SESSION_UPDATED
                AGENT_CREATED -> Value.AGENT_CREATED
                AGENT_ARCHIVED -> Value.AGENT_ARCHIVED
                AGENT_DELETED -> Value.AGENT_DELETED
                DEPLOYMENT_PAUSED -> Value.DEPLOYMENT_PAUSED
                DEPLOYMENT_RUN_FAILED -> Value.DEPLOYMENT_RUN_FAILED
                DEPLOYMENT_CREATED -> Value.DEPLOYMENT_CREATED
                DEPLOYMENT_UPDATED -> Value.DEPLOYMENT_UPDATED
                DEPLOYMENT_UNPAUSED -> Value.DEPLOYMENT_UNPAUSED
                AGENT_UPDATED -> Value.AGENT_UPDATED
                DEPLOYMENT_ARCHIVED -> Value.DEPLOYMENT_ARCHIVED
                DEPLOYMENT_RUN_STARTED -> Value.DEPLOYMENT_RUN_STARTED
                DEPLOYMENT_DELETED -> Value.DEPLOYMENT_DELETED
                DEPLOYMENT_RUN_SUCCEEDED -> Value.DEPLOYMENT_RUN_SUCCEEDED
                ENVIRONMENT_CREATED -> Value.ENVIRONMENT_CREATED
                ENVIRONMENT_UPDATED -> Value.ENVIRONMENT_UPDATED
                ENVIRONMENT_ARCHIVED -> Value.ENVIRONMENT_ARCHIVED
                ENVIRONMENT_DELETED -> Value.ENVIRONMENT_DELETED
                MEMORY_STORE_CREATED -> Value.MEMORY_STORE_CREATED
                MEMORY_STORE_ARCHIVED -> Value.MEMORY_STORE_ARCHIVED
                MEMORY_STORE_DELETED -> Value.MEMORY_STORE_DELETED
                SESSION_BUDGET_REACHED -> Value.SESSION_BUDGET_REACHED
                USER_PROFILE_ENFORCEMENT_ACTION_OPENED ->
                    Value.USER_PROFILE_ENFORCEMENT_ACTION_OPENED
                USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED ->
                    Value.USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED
                USER_PROFILE_PROGRAM_STATUS_UPDATED -> Value.USER_PROFILE_PROGRAM_STATUS_UPDATED
                EXTERNAL_KEY_FAILED -> Value.EXTERNAL_KEY_FAILED
                EXTERNAL_KEY_RECOVERED -> Value.EXTERNAL_KEY_RECOVERED
                EXTERNAL_STORAGE_FAILED -> Value.EXTERNAL_STORAGE_FAILED
                EXTERNAL_STORAGE_RECOVERED -> Value.EXTERNAL_STORAGE_RECOVERED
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
                SESSION_CREATED -> Known.SESSION_CREATED
                SESSION_PENDING -> Known.SESSION_PENDING
                SESSION_RUNNING -> Known.SESSION_RUNNING
                SESSION_IDLED -> Known.SESSION_IDLED
                SESSION_REQUIRES_ACTION -> Known.SESSION_REQUIRES_ACTION
                SESSION_ARCHIVED -> Known.SESSION_ARCHIVED
                SESSION_DELETED -> Known.SESSION_DELETED
                SESSION_STATUS_RESCHEDULED -> Known.SESSION_STATUS_RESCHEDULED
                SESSION_STATUS_RUN_STARTED -> Known.SESSION_STATUS_RUN_STARTED
                SESSION_STATUS_IDLED -> Known.SESSION_STATUS_IDLED
                SESSION_STATUS_TERMINATED -> Known.SESSION_STATUS_TERMINATED
                SESSION_THREAD_CREATED -> Known.SESSION_THREAD_CREATED
                SESSION_THREAD_IDLED -> Known.SESSION_THREAD_IDLED
                SESSION_THREAD_TERMINATED -> Known.SESSION_THREAD_TERMINATED
                SESSION_OUTCOME_EVALUATION_ENDED -> Known.SESSION_OUTCOME_EVALUATION_ENDED
                VAULT_CREATED -> Known.VAULT_CREATED
                VAULT_ARCHIVED -> Known.VAULT_ARCHIVED
                VAULT_DELETED -> Known.VAULT_DELETED
                VAULT_CREDENTIAL_CREATED -> Known.VAULT_CREDENTIAL_CREATED
                VAULT_CREDENTIAL_ARCHIVED -> Known.VAULT_CREDENTIAL_ARCHIVED
                VAULT_CREDENTIAL_DELETED -> Known.VAULT_CREDENTIAL_DELETED
                VAULT_CREDENTIAL_REFRESH_FAILED -> Known.VAULT_CREDENTIAL_REFRESH_FAILED
                SESSION_UPDATED -> Known.SESSION_UPDATED
                AGENT_CREATED -> Known.AGENT_CREATED
                AGENT_ARCHIVED -> Known.AGENT_ARCHIVED
                AGENT_DELETED -> Known.AGENT_DELETED
                DEPLOYMENT_PAUSED -> Known.DEPLOYMENT_PAUSED
                DEPLOYMENT_RUN_FAILED -> Known.DEPLOYMENT_RUN_FAILED
                DEPLOYMENT_CREATED -> Known.DEPLOYMENT_CREATED
                DEPLOYMENT_UPDATED -> Known.DEPLOYMENT_UPDATED
                DEPLOYMENT_UNPAUSED -> Known.DEPLOYMENT_UNPAUSED
                AGENT_UPDATED -> Known.AGENT_UPDATED
                DEPLOYMENT_ARCHIVED -> Known.DEPLOYMENT_ARCHIVED
                DEPLOYMENT_RUN_STARTED -> Known.DEPLOYMENT_RUN_STARTED
                DEPLOYMENT_DELETED -> Known.DEPLOYMENT_DELETED
                DEPLOYMENT_RUN_SUCCEEDED -> Known.DEPLOYMENT_RUN_SUCCEEDED
                ENVIRONMENT_CREATED -> Known.ENVIRONMENT_CREATED
                ENVIRONMENT_UPDATED -> Known.ENVIRONMENT_UPDATED
                ENVIRONMENT_ARCHIVED -> Known.ENVIRONMENT_ARCHIVED
                ENVIRONMENT_DELETED -> Known.ENVIRONMENT_DELETED
                MEMORY_STORE_CREATED -> Known.MEMORY_STORE_CREATED
                MEMORY_STORE_ARCHIVED -> Known.MEMORY_STORE_ARCHIVED
                MEMORY_STORE_DELETED -> Known.MEMORY_STORE_DELETED
                SESSION_BUDGET_REACHED -> Known.SESSION_BUDGET_REACHED
                USER_PROFILE_ENFORCEMENT_ACTION_OPENED ->
                    Known.USER_PROFILE_ENFORCEMENT_ACTION_OPENED
                USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED ->
                    Known.USER_PROFILE_ENFORCEMENT_ACTION_RESOLVED
                USER_PROFILE_PROGRAM_STATUS_UPDATED -> Known.USER_PROFILE_PROGRAM_STATUS_UPDATED
                EXTERNAL_KEY_FAILED -> Known.EXTERNAL_KEY_FAILED
                EXTERNAL_KEY_RECOVERED -> Known.EXTERNAL_KEY_RECOVERED
                EXTERNAL_STORAGE_FAILED -> Known.EXTERNAL_STORAGE_FAILED
                EXTERNAL_STORAGE_RECOVERED -> Known.EXTERNAL_STORAGE_RECOVERED
                else -> throw AnthropicInvalidDataException("Unknown Type: $value")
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
        fun validate(): Type = apply {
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }
}

package com.anthropic.models

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.BetaCmekNotRuledOutErrorDetails
import com.anthropic.models.beta.BetaCmekOperationUnsupportedErrorDetails
import com.anthropic.models.beta.BetaCredentialAlreadyExistsErrorDetails
import com.anthropic.models.beta.BetaCredentialAuthRequiredErrorDetails
import com.anthropic.models.beta.BetaCredentialHostInUseErrorDetails
import com.anthropic.models.beta.BetaCredentialHostNotAllowedErrorDetails
import com.anthropic.models.beta.BetaCredentialHostRestrictedErrorDetails
import com.anthropic.models.beta.BetaCredentialLimitExceededErrorDetails
import com.anthropic.models.beta.BetaCredentialReadOnlyErrorDetails
import com.anthropic.models.beta.BetaExternalKeyNotFoundErrorDetails
import com.anthropic.models.beta.BetaExternalKeyProviderMismatchErrorDetails
import com.anthropic.models.beta.BetaGcpProjectControlledByAnotherOrganizationErrorDetails
import com.anthropic.models.beta.BetaGcpProjectNotVerifiedErrorDetails
import com.anthropic.models.beta.BetaIpNotInAllowedRangeErrorDetails
import com.anthropic.models.beta.BetaMcpServerNameInvalidErrorDetails
import com.anthropic.models.beta.BetaOrganizationMcpServersDisabledErrorDetails
import com.anthropic.models.beta.BetaOrganizationNotEnrolledInBetaErrorDetails
import com.anthropic.models.beta.BetaRegionNotSupportedErrorDetails
import com.anthropic.models.beta.BetaRemoteSessionsNotEnabledErrorDetails
import com.anthropic.models.beta.BetaRequestBodyTimeoutErrorDetails
import com.anthropic.models.beta.BetaStorageInUseErrorDetails
import com.anthropic.models.beta.BetaStorageNotApprovedErrorDetails
import com.anthropic.models.beta.environments.BetaEnvironmentArchivedErrorDetails
import com.anthropic.models.beta.environments.BetaEnvironmentCreateDisabledErrorDetails
import com.anthropic.models.beta.environments.BetaEnvironmentNotFoundErrorDetails
import com.anthropic.models.beta.environments.BetaEnvironmentUpdateDisabledErrorDetails
import com.anthropic.models.beta.environments.BetaInvalidConfigTypeChangeErrorDetails
import com.anthropic.models.beta.environments.BetaInvalidMetadataErrorDetails
import com.anthropic.models.beta.environments.work.BetaHeartbeatPreconditionFailedErrorDetails
import com.anthropic.models.beta.environments.work.BetaWorkLeaseState
import com.anthropic.models.beta.messages.BetaResumptionRequestChangedErrorDetails
import com.anthropic.models.beta.messages.BetaResumptionTokenCheckUnavailableErrorDetails
import com.anthropic.models.beta.messages.BetaResumptionTokenInvalidErrorDetails
import com.anthropic.models.beta.messages.BetaResumptionTokenRequiredErrorDetails
import com.anthropic.models.beta.messages.BetaResumptionTokenUnusableErrorDetails
import com.anthropic.models.beta.organization.BetaApprovalRequiredErrorDetails
import com.anthropic.models.beta.organization.BetaAuthorizationCheckUnavailableErrorDetails
import com.anthropic.models.beta.organization.BetaHumanReviewNotAvailableErrorDetails
import com.anthropic.models.beta.organization.BetaInvalidTagValueErrorDetails
import com.anthropic.models.beta.organization.BetaLegalAttestationRequiredErrorDetails
import com.anthropic.models.beta.organization.BetaOrganizationNotEligibleErrorDetails
import com.anthropic.models.beta.organization.BetaReportPageTooLargeErrorDetails
import com.anthropic.models.beta.organization.BetaTooManyReportGroupsErrorDetails
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagKeyArchivedErrorDetails
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagKeyNotListErrorDetails
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagValueArchivedErrorDetails
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagValueNotOnListErrorDetails
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTooManyListedTagValuesErrorDetails
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTooManyUnlistedTagValuesErrorDetails
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaUnknownTagKeyErrorDetails
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaCmekFeatureUnsupportedErrorDetails
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaRbacGroupManagedSettingsNotFoundErrorDetails
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaRbacGroupOrderLimitExceededErrorDetails
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaSettingsDocumentLimitExceededErrorDetails
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaSettingsHistoryLimitExceededErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaBundleLimitExceededErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagCredentialsNotEnabledErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaDomainAlreadyExistsErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaDomainLimitExceededErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaDomainReadOnlyErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaPluginLimitExceededErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaPluginNotAvailableErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryLimitExceededErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryNotAvailableErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryReadOnlyErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryRenamedErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryWritableErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsConflictErrorDetails
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsRefusedErrorDetails
import com.anthropic.models.beta.organization.connectorrequestblocks.BetaBlockNotRecordedErrorDetails
import com.anthropic.models.beta.organization.connectorrequestblocks.BetaBlockNotRemovedErrorDetails
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestApprovedErrorDetails
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestDeniedErrorDetails
import com.anthropic.models.beta.organization.connectorrequests.BetaTooManyConnectorRequestsErrorDetails
import com.anthropic.models.beta.organization.connectors.BetaConnectorPreviouslyRemovedErrorDetails
import com.anthropic.models.beta.organization.connectors.BetaConnectorRequiresSetupErrorDetails
import com.anthropic.models.beta.organization.connectors.BetaConnectorUnavailableErrorDetails
import com.anthropic.models.beta.organization.connectors.BetaTooManyConnectorsErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageFailedCheck
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageInUseErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageInWorkspacePolicyErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageNotAvailableErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaGrantRequiredErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaInvalidStorageArnErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaProviderNotAllowedErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaStorageAlreadyRegisteredErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaStorageAttachLimitReachedErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaStorageCapacityReachedErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaStorageChangedConcurrentlyErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaStorageNotAttachableErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaStorageProfileStillRequiredErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaStorageVerificationFailedErrorDetails
import com.anthropic.models.beta.organization.externalstorage.BetaUnsupportedRegionErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistBusyErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistCannotRemoveLastRangeErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistChangesDisabledErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistDuplicateRangeErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistRangeTooBroadErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistTooManyChangesErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistTooManyRangesErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistVersionMismatchErrorDetails
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistWouldLockOutErrorDetails
import com.anthropic.models.beta.organization.rbacgroups.BetaRbacGroupNotFoundErrorDetails
import com.anthropic.models.beta.organization.spendlimits.BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails
import com.anthropic.models.beta.organization.users.BetaCannotSignOutManagedMemberErrorDetails
import com.anthropic.models.beta.organization.users.BetaCannotSignOutMembershipAdminErrorDetails
import com.anthropic.models.beta.organization.users.BetaCannotSignOutOwnerErrorDetails
import com.anthropic.models.beta.organization.users.BetaCannotSignOutPrimaryOwnerErrorDetails
import com.anthropic.models.beta.organization.users.BetaCannotSignOutPrivilegedMemberErrorDetails
import com.anthropic.models.beta.organization.users.BetaCannotSignOutSelfErrorDetails
import com.anthropic.models.beta.organization.workspaces.BetaHumanReviewOnWithExternalStorageErrorDetails
import com.anthropic.models.beta.organization.workspaces.BetaTranscriptsStorageRequiredErrorDetails
import com.anthropic.models.beta.organization.workspaces.BetaWorkspaceChangedConcurrentlyErrorDetails
import com.anthropic.models.beta.organization.workspaces.BetaWorkspaceChangedConcurrentlyField
import com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityListFileRetiredErrorDetails
import com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityListNotFoundErrorDetails
import com.anthropic.models.files.FileExpiredErrorDetails
import com.anthropic.models.files.FileNotDownloadableErrorDetails
import com.anthropic.models.files.StorageQuotaExceededErrorDetails
import com.anthropic.models.messages.AvailableToolsLimitExceededErrorDetails
import com.anthropic.models.messages.CompactionBlockAmbiguousErrorDetails
import com.anthropic.models.messages.CompactionBlockMisplacedErrorDetails
import com.anthropic.models.messages.CompactionContentMismatchErrorDetails
import com.anthropic.models.messages.CompactionIncompleteTurnErrorDetails
import com.anthropic.models.messages.CompactionNothingToSummarizeErrorDetails
import com.anthropic.models.messages.CompactionSignatureInvalidErrorDetails
import com.anthropic.models.messages.CompactionTooManyToolReferencesErrorDetails
import com.anthropic.models.messages.CompactionToolChangesMismatchErrorDetails
import com.anthropic.models.messages.CompactionUnavailableErrorDetails
import com.anthropic.models.messages.DocumentTextLimitExceededErrorDetails
import com.anthropic.models.messages.ImageDimensionsTooLargeErrorDetails
import com.anthropic.models.messages.MediaDownloadFailedErrorDetails
import com.anthropic.models.messages.MediaProcessingFailedErrorDetails
import com.anthropic.models.messages.SchemaCompilationRateLimitExceededErrorDetails
import com.anthropic.models.messages.ThreadAlreadyContinuedErrorDetails
import com.anthropic.models.messages.ThreadContinueInFlightErrorDetails
import com.anthropic.models.messages.ThreadFingerprintMismatchErrorDetails
import com.anthropic.models.messages.ThreadNotFoundErrorDetails
import com.anthropic.models.messages.ThreadUnsupportedFeatureName
import com.anthropic.models.messages.ThreadUnsupportedRequestErrorDetails
import com.anthropic.models.messages.ToolNameConflictErrorDetails
import com.anthropic.models.messages.ToolReferenceUnresolvedErrorDetails
import com.anthropic.models.organization.ApiKeyRequesterUnconfirmedErrorDetails
import com.anthropic.models.organization.ChangeOutcomeUnknownErrorDetails
import com.anthropic.models.organization.ConcurrentMembershipChangeErrorDetails
import com.anthropic.models.organization.OrgMemberLimitExceededErrorDetails
import com.anthropic.models.organization.RbacRoleNotFoundErrorDetails
import com.anthropic.models.organization.apikeys.OrgApiKeyLimitExceededErrorDetails
import com.anthropic.models.organization.apikeys.WorkspaceApiKeyLimitExceededErrorDetails
import com.anthropic.models.organization.compliancesettings.ComplianceApiInUseErrorDetails
import com.anthropic.models.organization.externalkeys.ExternalKeyChangedErrorDetails
import com.anthropic.models.organization.externalkeys.ExternalKeyInWorkspacePolicyErrorDetails
import com.anthropic.models.organization.externalkeys.ExternalKeyValidationFailedErrorDetails
import com.anthropic.models.organization.externalkeys.ExternalKeyValidationTimedOutErrorDetails
import com.anthropic.models.organization.invites.AlreadyMemberErrorDetails
import com.anthropic.models.organization.invites.CannotInviteEmailsWithUnverifiedDomainsErrorDetails
import com.anthropic.models.organization.invites.EmailDomainNotAllowedErrorDetails
import com.anthropic.models.organization.invites.InviteAlreadyExistsErrorDetails
import com.anthropic.models.organization.plugins.PluginNameTakenErrorDetails
import com.anthropic.models.organization.plugins.RegistrationPendingErrorDetails
import com.anthropic.models.organization.plugins.ScanFailedErrorDetails
import com.anthropic.models.organization.plugins.ScanPendingErrorDetails
import com.anthropic.models.organization.rbacgroups.RbacGroupGrantsOwnerAccessErrorDetails
import com.anthropic.models.organization.rbacgroups.RbacGroupOwnerAccessUnconfirmedErrorDetails
import com.anthropic.models.organization.users.CannotRemoveLastMemberErrorDetails
import com.anthropic.models.organization.workspaces.BaaConfirmationRequiredErrorDetails
import com.anthropic.models.organization.workspaces.KeyProfileMismatchErrorDetails
import com.anthropic.models.organization.workspaces.StorageAttachedDuringArchiveErrorDetails
import com.anthropic.models.organization.workspaces.StorageProfileMismatchErrorDetails
import com.anthropic.models.organization.workspaces.UserProfileClearedErrorDetails
import com.anthropic.models.organization.workspaces.WorkspaceCreatedIncompleteErrorDetails
import com.anthropic.models.organization.workspaces.WorkspaceMemberLimitExceededErrorDetails
import com.anthropic.models.organization.workspaces.WorkspacePolicyField
import com.anthropic.models.organization.workspaces.WorkspacePolicyViolationErrorDetails
import com.anthropic.models.skills.SkillReadBlockedUndecryptableErrorDetails
import com.anthropic.models.userprofiles.UserProfileBillingNotAuthorizedErrorDetails
import com.anthropic.models.userprofiles.UserProfileNotBillableErrorDetails
import com.anthropic.models.userprofiles.UserProfileNotFoundErrorDetails
import com.anthropic.models.userprofiles.UserProfileRequiredErrorDetails
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ErrorDetailsTest {

    @Test
    fun ofAvailableToolsLimitExceeded() {
        val availableToolsLimitExceeded = AvailableToolsLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofAvailableToolsLimitExceeded(availableToolsLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("availableToolsLimitExceeded" to Optional.of(availableToolsLimitExceeded))
            )
    }

    @Test
    fun ofAvailableToolsLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofAvailableToolsLimitExceeded(
                AvailableToolsLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofClaudeCodeKeyCreatorNotMember() {
        val claudeCodeKeyCreatorNotMember =
            ClaudeCodeKeyCreatorNotMemberErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofClaudeCodeKeyCreatorNotMember(claudeCodeKeyCreatorNotMember)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("claudeCodeKeyCreatorNotMember" to Optional.of(claudeCodeKeyCreatorNotMember))
            )
    }

    @Test
    fun ofClaudeCodeKeyCreatorNotMemberRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofClaudeCodeKeyCreatorNotMember(
                ClaudeCodeKeyCreatorNotMemberErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofClaudeCodeVersionTooOld() {
        val claudeCodeVersionTooOld = ClaudeCodeVersionTooOldErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofClaudeCodeVersionTooOld(claudeCodeVersionTooOld)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("claudeCodeVersionTooOld" to Optional.of(claudeCodeVersionTooOld)))
    }

    @Test
    fun ofClaudeCodeVersionTooOldRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofClaudeCodeVersionTooOld(
                ClaudeCodeVersionTooOldErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCmekKeyDisabled() {
        val cmekKeyDisabled = CmekKeyDisabledErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCmekKeyDisabled(cmekKeyDisabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cmekKeyDisabled" to Optional.of(cmekKeyDisabled)))
    }

    @Test
    fun ofCmekKeyDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCmekKeyDisabled(CmekKeyDisabledErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCmekKeyNetworkBlocked() {
        val cmekKeyNetworkBlocked = CmekKeyNetworkBlockedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCmekKeyNetworkBlocked(cmekKeyNetworkBlocked)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cmekKeyNetworkBlocked" to Optional.of(cmekKeyNetworkBlocked)))
    }

    @Test
    fun ofCmekKeyNetworkBlockedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCmekKeyNetworkBlocked(
                CmekKeyNetworkBlockedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCmekNotApproved() {
        val cmekNotApproved = CmekNotApprovedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCmekNotApproved(cmekNotApproved)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cmekNotApproved" to Optional.of(cmekNotApproved)))
    }

    @Test
    fun ofCmekNotApprovedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCmekNotApproved(CmekNotApprovedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionBlockAmbiguous() {
        val compactionBlockAmbiguous = CompactionBlockAmbiguousErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCompactionBlockAmbiguous(compactionBlockAmbiguous)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("compactionBlockAmbiguous" to Optional.of(compactionBlockAmbiguous)))
    }

    @Test
    fun ofCompactionBlockAmbiguousRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionBlockAmbiguous(
                CompactionBlockAmbiguousErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionBlockMisplaced() {
        val compactionBlockMisplaced = CompactionBlockMisplacedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCompactionBlockMisplaced(compactionBlockMisplaced)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("compactionBlockMisplaced" to Optional.of(compactionBlockMisplaced)))
    }

    @Test
    fun ofCompactionBlockMisplacedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionBlockMisplaced(
                CompactionBlockMisplacedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionContentMismatch() {
        val compactionContentMismatch = CompactionContentMismatchErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCompactionContentMismatch(compactionContentMismatch)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("compactionContentMismatch" to Optional.of(compactionContentMismatch)))
    }

    @Test
    fun ofCompactionContentMismatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionContentMismatch(
                CompactionContentMismatchErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionIncompleteTurn() {
        val compactionIncompleteTurn = CompactionIncompleteTurnErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCompactionIncompleteTurn(compactionIncompleteTurn)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("compactionIncompleteTurn" to Optional.of(compactionIncompleteTurn)))
    }

    @Test
    fun ofCompactionIncompleteTurnRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionIncompleteTurn(
                CompactionIncompleteTurnErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionNothingToSummarize() {
        val compactionNothingToSummarize =
            CompactionNothingToSummarizeErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCompactionNothingToSummarize(compactionNothingToSummarize)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("compactionNothingToSummarize" to Optional.of(compactionNothingToSummarize))
            )
    }

    @Test
    fun ofCompactionNothingToSummarizeRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionNothingToSummarize(
                CompactionNothingToSummarizeErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionSignatureInvalid() {
        val compactionSignatureInvalid = CompactionSignatureInvalidErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCompactionSignatureInvalid(compactionSignatureInvalid)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("compactionSignatureInvalid" to Optional.of(compactionSignatureInvalid))
            )
    }

    @Test
    fun ofCompactionSignatureInvalidRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionSignatureInvalid(
                CompactionSignatureInvalidErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionTooManyToolReferences() {
        val compactionTooManyToolReferences =
            CompactionTooManyToolReferencesErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofCompactionTooManyToolReferences(compactionTooManyToolReferences)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "compactionTooManyToolReferences" to
                        Optional.of(compactionTooManyToolReferences)
                )
            )
    }

    @Test
    fun ofCompactionTooManyToolReferencesRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionTooManyToolReferences(
                CompactionTooManyToolReferencesErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionToolChangesMismatch() {
        val compactionToolChangesMismatch =
            CompactionToolChangesMismatchErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofCompactionToolChangesMismatch(compactionToolChangesMismatch)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("compactionToolChangesMismatch" to Optional.of(compactionToolChangesMismatch))
            )
    }

    @Test
    fun ofCompactionToolChangesMismatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionToolChangesMismatch(
                CompactionToolChangesMismatchErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofImageDimensionsTooLarge() {
        val imageDimensionsTooLarge =
            ImageDimensionsTooLargeErrorDetails.builder()
                .maxSideLengthPixels(0L)
                .addPath("string")
                .build()

        val errorDetails = ErrorDetails.ofImageDimensionsTooLarge(imageDimensionsTooLarge)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("imageDimensionsTooLarge" to Optional.of(imageDimensionsTooLarge)))
    }

    @Test
    fun ofImageDimensionsTooLargeRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofImageDimensionsTooLarge(
                ImageDimensionsTooLargeErrorDetails.builder()
                    .maxSideLengthPixels(0L)
                    .addPath("string")
                    .build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofInferenceGeoRequired() {
        val inferenceGeoRequired = InferenceGeoRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofInferenceGeoRequired(inferenceGeoRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("inferenceGeoRequired" to Optional.of(inferenceGeoRequired)))
    }

    @Test
    fun ofInferenceGeoRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofInferenceGeoRequired(InferenceGeoRequiredErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofMediaDownloadFailed() {
        val mediaDownloadFailed =
            MediaDownloadFailedErrorDetails.builder().addPath("string").build()

        val errorDetails = ErrorDetails.ofMediaDownloadFailed(mediaDownloadFailed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("mediaDownloadFailed" to Optional.of(mediaDownloadFailed)))
    }

    @Test
    fun ofMediaDownloadFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofMediaDownloadFailed(
                MediaDownloadFailedErrorDetails.builder().addPath("string").build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofMediaProcessingFailed() {
        val mediaProcessingFailed =
            MediaProcessingFailedErrorDetails.builder().addPath("string").build()

        val errorDetails = ErrorDetails.ofMediaProcessingFailed(mediaProcessingFailed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("mediaProcessingFailed" to Optional.of(mediaProcessingFailed)))
    }

    @Test
    fun ofMediaProcessingFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofMediaProcessingFailed(
                MediaProcessingFailedErrorDetails.builder().addPath("string").build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrganizationOnHold() {
        val organizationOnHold =
            OrganizationOnHoldErrorDetails.builder().appealUrl("appeal_url").build()

        val errorDetails = ErrorDetails.ofOrganizationOnHold(organizationOnHold)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("organizationOnHold" to Optional.of(organizationOnHold)))
    }

    @Test
    fun ofOrganizationOnHoldRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrganizationOnHold(
                OrganizationOnHoldErrorDetails.builder().appealUrl("appeal_url").build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrganizationUrlFetchDisabled() {
        val organizationUrlFetchDisabled =
            OrganizationUrlFetchDisabledErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofOrganizationUrlFetchDisabled(organizationUrlFetchDisabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("organizationUrlFetchDisabled" to Optional.of(organizationUrlFetchDisabled))
            )
    }

    @Test
    fun ofOrganizationUrlFetchDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrganizationUrlFetchDisabled(
                OrganizationUrlFetchDisabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRequestBodyEncodingInvalid() {
        val requestBodyEncodingInvalid = RequestBodyEncodingInvalidErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRequestBodyEncodingInvalid(requestBodyEncodingInvalid)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("requestBodyEncodingInvalid" to Optional.of(requestBodyEncodingInvalid))
            )
    }

    @Test
    fun ofRequestBodyEncodingInvalidRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRequestBodyEncodingInvalid(
                RequestBodyEncodingInvalidErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRequestBodyEncodingUnsupported() {
        val requestBodyEncodingUnsupported =
            RequestBodyEncodingUnsupportedErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofRequestBodyEncodingUnsupported(requestBodyEncodingUnsupported)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "requestBodyEncodingUnsupported" to Optional.of(requestBodyEncodingUnsupported)
                )
            )
    }

    @Test
    fun ofRequestBodyEncodingUnsupportedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRequestBodyEncodingUnsupported(
                RequestBodyEncodingUnsupportedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRequestJsonValuesLimitExceeded() {
        val requestJsonValuesLimitExceeded =
            RequestJsonValuesLimitExceededErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofRequestJsonValuesLimitExceeded(requestJsonValuesLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "requestJsonValuesLimitExceeded" to Optional.of(requestJsonValuesLimitExceeded)
                )
            )
    }

    @Test
    fun ofRequestJsonValuesLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRequestJsonValuesLimitExceeded(
                RequestJsonValuesLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofThreadAlreadyContinued() {
        val threadAlreadyContinued = ThreadAlreadyContinuedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofThreadAlreadyContinued(threadAlreadyContinued)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("threadAlreadyContinued" to Optional.of(threadAlreadyContinued)))
    }

    @Test
    fun ofThreadAlreadyContinuedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofThreadAlreadyContinued(
                ThreadAlreadyContinuedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofThreadContinueInFlight() {
        val threadContinueInFlight = ThreadContinueInFlightErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofThreadContinueInFlight(threadContinueInFlight)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("threadContinueInFlight" to Optional.of(threadContinueInFlight)))
    }

    @Test
    fun ofThreadContinueInFlightRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofThreadContinueInFlight(
                ThreadContinueInFlightErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofThreadFingerprintMismatch() {
        val threadFingerprintMismatch = ThreadFingerprintMismatchErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofThreadFingerprintMismatch(threadFingerprintMismatch)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("threadFingerprintMismatch" to Optional.of(threadFingerprintMismatch)))
    }

    @Test
    fun ofThreadFingerprintMismatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofThreadFingerprintMismatch(
                ThreadFingerprintMismatchErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofThreadUnsupportedRequest() {
        val threadUnsupportedRequest =
            ThreadUnsupportedRequestErrorDetails.builder()
                .addUnsupported(ThreadUnsupportedFeatureName.CACHE_CONTROL)
                .build()

        val errorDetails = ErrorDetails.ofThreadUnsupportedRequest(threadUnsupportedRequest)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("threadUnsupportedRequest" to Optional.of(threadUnsupportedRequest)))
    }

    @Test
    fun ofThreadUnsupportedRequestRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofThreadUnsupportedRequest(
                ThreadUnsupportedRequestErrorDetails.builder()
                    .addUnsupported(ThreadUnsupportedFeatureName.CACHE_CONTROL)
                    .build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofToolNameConflict() {
        val toolNameConflict = ToolNameConflictErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofToolNameConflict(toolNameConflict)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("toolNameConflict" to Optional.of(toolNameConflict)))
    }

    @Test
    fun ofToolNameConflictRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofToolNameConflict(ToolNameConflictErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofToolReferenceUnresolved() {
        val toolReferenceUnresolved = ToolReferenceUnresolvedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofToolReferenceUnresolved(toolReferenceUnresolved)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("toolReferenceUnresolved" to Optional.of(toolReferenceUnresolved)))
    }

    @Test
    fun ofToolReferenceUnresolvedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofToolReferenceUnresolved(
                ToolReferenceUnresolvedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofUserProfileRequired() {
        val userProfileRequired = UserProfileRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofUserProfileRequired(userProfileRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("userProfileRequired" to Optional.of(userProfileRequired)))
    }

    @Test
    fun ofUserProfileRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofUserProfileRequired(UserProfileRequiredErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofLinkedOrganizationBillingUnavailable() {
        val linkedOrganizationBillingUnavailable =
            LinkedOrganizationBillingUnavailableErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofLinkedOrganizationBillingUnavailable(
                linkedOrganizationBillingUnavailable
            )

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "linkedOrganizationBillingUnavailable" to
                        Optional.of(linkedOrganizationBillingUnavailable)
                )
            )
    }

    @Test
    fun ofLinkedOrganizationBillingUnavailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofLinkedOrganizationBillingUnavailable(
                LinkedOrganizationBillingUnavailableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofLinkedOrganizationSpendLimitReached() {
        val linkedOrganizationSpendLimitReached =
            LinkedOrganizationSpendLimitReachedErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofLinkedOrganizationSpendLimitReached(linkedOrganizationSpendLimitReached)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "linkedOrganizationSpendLimitReached" to
                        Optional.of(linkedOrganizationSpendLimitReached)
                )
            )
    }

    @Test
    fun ofLinkedOrganizationSpendLimitReachedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofLinkedOrganizationSpendLimitReached(
                LinkedOrganizationSpendLimitReachedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofLinkedBillingRequired() {
        val linkedBillingRequired = LinkedBillingRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofLinkedBillingRequired(linkedBillingRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("linkedBillingRequired" to Optional.of(linkedBillingRequired)))
    }

    @Test
    fun ofLinkedBillingRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofLinkedBillingRequired(
                LinkedBillingRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrganizationMediaUrlsDisabled() {
        val organizationMediaUrlsDisabled =
            OrganizationMediaUrlsDisabledErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofOrganizationMediaUrlsDisabled(organizationMediaUrlsDisabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("organizationMediaUrlsDisabled" to Optional.of(organizationMediaUrlsDisabled))
            )
    }

    @Test
    fun ofOrganizationMediaUrlsDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrganizationMediaUrlsDisabled(
                OrganizationMediaUrlsDisabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofUserProfileBillingNotAuthorized() {
        val userProfileBillingNotAuthorized =
            UserProfileBillingNotAuthorizedErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofUserProfileBillingNotAuthorized(userProfileBillingNotAuthorized)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "userProfileBillingNotAuthorized" to
                        Optional.of(userProfileBillingNotAuthorized)
                )
            )
    }

    @Test
    fun ofUserProfileBillingNotAuthorizedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofUserProfileBillingNotAuthorized(
                UserProfileBillingNotAuthorizedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofUserProfileNotBillable() {
        val userProfileNotBillable = UserProfileNotBillableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofUserProfileNotBillable(userProfileNotBillable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("userProfileNotBillable" to Optional.of(userProfileNotBillable)))
    }

    @Test
    fun ofUserProfileNotBillableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofUserProfileNotBillable(
                UserProfileNotBillableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofThreadNotFound() {
        val threadNotFound = ThreadNotFoundErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofThreadNotFound(threadNotFound)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("threadNotFound" to Optional.of(threadNotFound)))
    }

    @Test
    fun ofThreadNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofThreadNotFound(ThreadNotFoundErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSkillReadBlockedUndecryptable() {
        val skillReadBlockedUndecryptable =
            SkillReadBlockedUndecryptableErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofSkillReadBlockedUndecryptable(skillReadBlockedUndecryptable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("skillReadBlockedUndecryptable" to Optional.of(skillReadBlockedUndecryptable))
            )
    }

    @Test
    fun ofSkillReadBlockedUndecryptableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSkillReadBlockedUndecryptable(
                SkillReadBlockedUndecryptableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRequestBodyTooLargeAfterDecoding() {
        val requestBodyTooLargeAfterDecoding =
            RequestBodyTooLargeAfterDecodingErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofRequestBodyTooLargeAfterDecoding(requestBodyTooLargeAfterDecoding)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "requestBodyTooLargeAfterDecoding" to
                        Optional.of(requestBodyTooLargeAfterDecoding)
                )
            )
    }

    @Test
    fun ofRequestBodyTooLargeAfterDecodingRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRequestBodyTooLargeAfterDecoding(
                RequestBodyTooLargeAfterDecodingErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofContractSpendLimitReached() {
        val contractSpendLimitReached = ContractSpendLimitReachedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofContractSpendLimitReached(contractSpendLimitReached)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("contractSpendLimitReached" to Optional.of(contractSpendLimitReached)))
    }

    @Test
    fun ofContractSpendLimitReachedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofContractSpendLimitReached(
                ContractSpendLimitReachedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofEnforcedSpendLimitReached() {
        val enforcedSpendLimitReached = EnforcedSpendLimitReachedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofEnforcedSpendLimitReached(enforcedSpendLimitReached)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("enforcedSpendLimitReached" to Optional.of(enforcedSpendLimitReached)))
    }

    @Test
    fun ofEnforcedSpendLimitReachedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofEnforcedSpendLimitReached(
                EnforcedSpendLimitReachedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRampLimitExceeded() {
        val rampLimitExceeded = RampLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRampLimitExceeded(rampLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("rampLimitExceeded" to Optional.of(rampLimitExceeded)))
    }

    @Test
    fun ofRampLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRampLimitExceeded(RampLimitExceededErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSchemaCompilationRateLimitExceeded() {
        val schemaCompilationRateLimitExceeded =
            SchemaCompilationRateLimitExceededErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofSchemaCompilationRateLimitExceeded(schemaCompilationRateLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "schemaCompilationRateLimitExceeded" to
                        Optional.of(schemaCompilationRateLimitExceeded)
                )
            )
    }

    @Test
    fun ofSchemaCompilationRateLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSchemaCompilationRateLimitExceeded(
                SchemaCompilationRateLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCmekKeyUnreachable() {
        val cmekKeyUnreachable = CmekKeyUnreachableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCmekKeyUnreachable(cmekKeyUnreachable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cmekKeyUnreachable" to Optional.of(cmekKeyUnreachable)))
    }

    @Test
    fun ofCmekKeyUnreachableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCmekKeyUnreachable(CmekKeyUnreachableErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageNotReady() {
        val storageNotReady = StorageNotReadyErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofStorageNotReady(storageNotReady)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageNotReady" to Optional.of(storageNotReady)))
    }

    @Test
    fun ofStorageNotReadyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageNotReady(StorageNotReadyErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCompactionUnavailable() {
        val compactionUnavailable = CompactionUnavailableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCompactionUnavailable(compactionUnavailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("compactionUnavailable" to Optional.of(compactionUnavailable)))
    }

    @Test
    fun ofCompactionUnavailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCompactionUnavailable(
                CompactionUnavailableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofDocumentTextLimitExceeded() {
        val documentTextLimitExceeded = DocumentTextLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofDocumentTextLimitExceeded(documentTextLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("documentTextLimitExceeded" to Optional.of(documentTextLimitExceeded)))
    }

    @Test
    fun ofDocumentTextLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofDocumentTextLimitExceeded(
                DocumentTextLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofWorkspaceHumanReviewDisabled() {
        val workspaceHumanReviewDisabled =
            WorkspaceHumanReviewDisabledErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofWorkspaceHumanReviewDisabled(workspaceHumanReviewDisabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("workspaceHumanReviewDisabled" to Optional.of(workspaceHumanReviewDisabled))
            )
    }

    @Test
    fun ofWorkspaceHumanReviewDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofWorkspaceHumanReviewDisabled(
                WorkspaceHumanReviewDisabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageQuotaExceeded() {
        val storageQuotaExceeded = StorageQuotaExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofStorageQuotaExceeded(storageQuotaExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageQuotaExceeded" to Optional.of(storageQuotaExceeded)))
    }

    @Test
    fun ofStorageQuotaExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageQuotaExceeded(StorageQuotaExceededErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofFileNotDownloadable() {
        val fileNotDownloadable = FileNotDownloadableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofFileNotDownloadable(fileNotDownloadable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("fileNotDownloadable" to Optional.of(fileNotDownloadable)))
    }

    @Test
    fun ofFileNotDownloadableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofFileNotDownloadable(FileNotDownloadableErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofFileExpired() {
        val fileExpired = FileExpiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofFileExpired(fileExpired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("fileExpired" to Optional.of(fileExpired)))
    }

    @Test
    fun ofFileExpiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails = ErrorDetails.ofFileExpired(FileExpiredErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCmekContextUnavailable() {
        val cmekContextUnavailable = CmekContextUnavailableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCmekContextUnavailable(cmekContextUnavailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cmekContextUnavailable" to Optional.of(cmekContextUnavailable)))
    }

    @Test
    fun ofCmekContextUnavailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCmekContextUnavailable(
                CmekContextUnavailableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrgApiKeyLimitExceeded() {
        val orgApiKeyLimitExceeded = OrgApiKeyLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofOrgApiKeyLimitExceeded(orgApiKeyLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("orgApiKeyLimitExceeded" to Optional.of(orgApiKeyLimitExceeded)))
    }

    @Test
    fun ofOrgApiKeyLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrgApiKeyLimitExceeded(
                OrgApiKeyLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofWorkspaceApiKeyLimitExceeded() {
        val workspaceApiKeyLimitExceeded =
            WorkspaceApiKeyLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofWorkspaceApiKeyLimitExceeded(workspaceApiKeyLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("workspaceApiKeyLimitExceeded" to Optional.of(workspaceApiKeyLimitExceeded))
            )
    }

    @Test
    fun ofWorkspaceApiKeyLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofWorkspaceApiKeyLimitExceeded(
                WorkspaceApiKeyLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofApiKeyRequesterUnconfirmed() {
        val apiKeyRequesterUnconfirmed = ApiKeyRequesterUnconfirmedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofApiKeyRequesterUnconfirmed(apiKeyRequesterUnconfirmed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("apiKeyRequesterUnconfirmed" to Optional.of(apiKeyRequesterUnconfirmed))
            )
    }

    @Test
    fun ofApiKeyRequesterUnconfirmedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofApiKeyRequesterUnconfirmed(
                ApiKeyRequesterUnconfirmedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSandboxEgressRestricted() {
        val sandboxEgressRestricted = SandboxEgressRestrictedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofSandboxEgressRestricted(sandboxEgressRestricted)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("sandboxEgressRestricted" to Optional.of(sandboxEgressRestricted)))
    }

    @Test
    fun ofSandboxEgressRestrictedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSandboxEgressRestricted(
                SandboxEgressRestrictedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofUserProfileNotFound() {
        val userProfileNotFound = UserProfileNotFoundErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofUserProfileNotFound(userProfileNotFound)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("userProfileNotFound" to Optional.of(userProfileNotFound)))
    }

    @Test
    fun ofUserProfileNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofUserProfileNotFound(UserProfileNotFoundErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalKeyInWorkspacePolicy() {
        val externalKeyInWorkspacePolicy =
            ExternalKeyInWorkspacePolicyErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofExternalKeyInWorkspacePolicy(externalKeyInWorkspacePolicy)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("externalKeyInWorkspacePolicy" to Optional.of(externalKeyInWorkspacePolicy))
            )
    }

    @Test
    fun ofExternalKeyInWorkspacePolicyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalKeyInWorkspacePolicy(
                ExternalKeyInWorkspacePolicyErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofAlreadyMember() {
        val alreadyMember = AlreadyMemberErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofAlreadyMember(alreadyMember)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("alreadyMember" to Optional.of(alreadyMember)))
    }

    @Test
    fun ofAlreadyMemberRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails = ErrorDetails.ofAlreadyMember(AlreadyMemberErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCannotInviteEmailsWithUnverifiedDomains() {
        val cannotInviteEmailsWithUnverifiedDomains =
            CannotInviteEmailsWithUnverifiedDomainsErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofCannotInviteEmailsWithUnverifiedDomains(
                cannotInviteEmailsWithUnverifiedDomains
            )

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "cannotInviteEmailsWithUnverifiedDomains" to
                        Optional.of(cannotInviteEmailsWithUnverifiedDomains)
                )
            )
    }

    @Test
    fun ofCannotInviteEmailsWithUnverifiedDomainsRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCannotInviteEmailsWithUnverifiedDomains(
                CannotInviteEmailsWithUnverifiedDomainsErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofEmailDomainNotAllowed() {
        val emailDomainNotAllowed = EmailDomainNotAllowedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofEmailDomainNotAllowed(emailDomainNotAllowed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("emailDomainNotAllowed" to Optional.of(emailDomainNotAllowed)))
    }

    @Test
    fun ofEmailDomainNotAllowedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofEmailDomainNotAllowed(
                EmailDomainNotAllowedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofInviteAlreadyExists() {
        val inviteAlreadyExists = InviteAlreadyExistsErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofInviteAlreadyExists(inviteAlreadyExists)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("inviteAlreadyExists" to Optional.of(inviteAlreadyExists)))
    }

    @Test
    fun ofInviteAlreadyExistsRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofInviteAlreadyExists(InviteAlreadyExistsErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrgMemberLimitExceeded() {
        val orgMemberLimitExceeded = OrgMemberLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofOrgMemberLimitExceeded(orgMemberLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("orgMemberLimitExceeded" to Optional.of(orgMemberLimitExceeded)))
    }

    @Test
    fun ofOrgMemberLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrgMemberLimitExceeded(
                OrgMemberLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRbacGroupGrantsOwnerAccess() {
        val rbacGroupGrantsOwnerAccess = RbacGroupGrantsOwnerAccessErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRbacGroupGrantsOwnerAccess(rbacGroupGrantsOwnerAccess)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("rbacGroupGrantsOwnerAccess" to Optional.of(rbacGroupGrantsOwnerAccess))
            )
    }

    @Test
    fun ofRbacGroupGrantsOwnerAccessRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRbacGroupGrantsOwnerAccess(
                RbacGroupGrantsOwnerAccessErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRbacGroupOwnerAccessUnconfirmed() {
        val rbacGroupOwnerAccessUnconfirmed =
            RbacGroupOwnerAccessUnconfirmedErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofRbacGroupOwnerAccessUnconfirmed(rbacGroupOwnerAccessUnconfirmed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "rbacGroupOwnerAccessUnconfirmed" to
                        Optional.of(rbacGroupOwnerAccessUnconfirmed)
                )
            )
    }

    @Test
    fun ofRbacGroupOwnerAccessUnconfirmedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRbacGroupOwnerAccessUnconfirmed(
                RbacGroupOwnerAccessUnconfirmedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCannotRemoveLastMember() {
        val cannotRemoveLastMember = CannotRemoveLastMemberErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCannotRemoveLastMember(cannotRemoveLastMember)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cannotRemoveLastMember" to Optional.of(cannotRemoveLastMember)))
    }

    @Test
    fun ofCannotRemoveLastMemberRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCannotRemoveLastMember(
                CannotRemoveLastMemberErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofConcurrentMembershipChange() {
        val concurrentMembershipChange = ConcurrentMembershipChangeErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofConcurrentMembershipChange(concurrentMembershipChange)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("concurrentMembershipChange" to Optional.of(concurrentMembershipChange))
            )
    }

    @Test
    fun ofConcurrentMembershipChangeRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofConcurrentMembershipChange(
                ConcurrentMembershipChangeErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalKeyValidationFailed() {
        val externalKeyValidationFailed = ExternalKeyValidationFailedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofExternalKeyValidationFailed(externalKeyValidationFailed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("externalKeyValidationFailed" to Optional.of(externalKeyValidationFailed))
            )
    }

    @Test
    fun ofExternalKeyValidationFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalKeyValidationFailed(
                ExternalKeyValidationFailedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalKeyValidationTimedOut() {
        val externalKeyValidationTimedOut =
            ExternalKeyValidationTimedOutErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofExternalKeyValidationTimedOut(externalKeyValidationTimedOut)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("externalKeyValidationTimedOut" to Optional.of(externalKeyValidationTimedOut))
            )
    }

    @Test
    fun ofExternalKeyValidationTimedOutRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalKeyValidationTimedOut(
                ExternalKeyValidationTimedOutErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofKeyProfileMismatch() {
        val keyProfileMismatch = KeyProfileMismatchErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofKeyProfileMismatch(keyProfileMismatch)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("keyProfileMismatch" to Optional.of(keyProfileMismatch)))
    }

    @Test
    fun ofKeyProfileMismatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofKeyProfileMismatch(KeyProfileMismatchErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofWorkspacePolicyViolation() {
        val workspacePolicyViolation =
            WorkspacePolicyViolationErrorDetails.of(WorkspacePolicyField.EXTERNAL_KEY_ID)

        val errorDetails = ErrorDetails.ofWorkspacePolicyViolation(workspacePolicyViolation)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("workspacePolicyViolation" to Optional.of(workspacePolicyViolation)))
    }

    @Test
    fun ofWorkspacePolicyViolationRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofWorkspacePolicyViolation(
                WorkspacePolicyViolationErrorDetails.of(WorkspacePolicyField.EXTERNAL_KEY_ID)
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalKeyChanged() {
        val externalKeyChanged = ExternalKeyChangedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofExternalKeyChanged(externalKeyChanged)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("externalKeyChanged" to Optional.of(externalKeyChanged)))
    }

    @Test
    fun ofExternalKeyChangedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalKeyChanged(ExternalKeyChangedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofWorkspaceCreatedIncomplete() {
        val workspaceCreatedIncomplete =
            WorkspaceCreatedIncompleteErrorDetails.of("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")

        val errorDetails = ErrorDetails.ofWorkspaceCreatedIncomplete(workspaceCreatedIncomplete)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("workspaceCreatedIncomplete" to Optional.of(workspaceCreatedIncomplete))
            )
    }

    @Test
    fun ofWorkspaceCreatedIncompleteRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofWorkspaceCreatedIncomplete(
                WorkspaceCreatedIncompleteErrorDetails.of("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofBaaConfirmationRequired() {
        val baaConfirmationRequired = BaaConfirmationRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofBaaConfirmationRequired(baaConfirmationRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("baaConfirmationRequired" to Optional.of(baaConfirmationRequired)))
    }

    @Test
    fun ofBaaConfirmationRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofBaaConfirmationRequired(
                BaaConfirmationRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageProfileMismatch() {
        val storageProfileMismatch = StorageProfileMismatchErrorDetails.of("field")

        val errorDetails = ErrorDetails.ofStorageProfileMismatch(storageProfileMismatch)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageProfileMismatch" to Optional.of(storageProfileMismatch)))
    }

    @Test
    fun ofStorageProfileMismatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageProfileMismatch(StorageProfileMismatchErrorDetails.of("field"))

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofUserProfileCleared() {
        val userProfileCleared = UserProfileClearedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofUserProfileCleared(userProfileCleared)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("userProfileCleared" to Optional.of(userProfileCleared)))
    }

    @Test
    fun ofUserProfileClearedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofUserProfileCleared(UserProfileClearedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofChangeOutcomeUnknown() {
        val changeOutcomeUnknown = ChangeOutcomeUnknownErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofChangeOutcomeUnknown(changeOutcomeUnknown)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("changeOutcomeUnknown" to Optional.of(changeOutcomeUnknown)))
    }

    @Test
    fun ofChangeOutcomeUnknownRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofChangeOutcomeUnknown(ChangeOutcomeUnknownErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageAttachedDuringArchive() {
        val storageAttachedDuringArchive =
            StorageAttachedDuringArchiveErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofStorageAttachedDuringArchive(storageAttachedDuringArchive)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("storageAttachedDuringArchive" to Optional.of(storageAttachedDuringArchive))
            )
    }

    @Test
    fun ofStorageAttachedDuringArchiveRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageAttachedDuringArchive(
                StorageAttachedDuringArchiveErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofWorkspaceMemberLimitExceeded() {
        val workspaceMemberLimitExceeded =
            WorkspaceMemberLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofWorkspaceMemberLimitExceeded(workspaceMemberLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("workspaceMemberLimitExceeded" to Optional.of(workspaceMemberLimitExceeded))
            )
    }

    @Test
    fun ofWorkspaceMemberLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofWorkspaceMemberLimitExceeded(
                WorkspaceMemberLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofComplianceApiInUse() {
        val complianceApiInUse = ComplianceApiInUseErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofComplianceApiInUse(complianceApiInUse)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("complianceApiInUse" to Optional.of(complianceApiInUse)))
    }

    @Test
    fun ofComplianceApiInUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofComplianceApiInUse(ComplianceApiInUseErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrganizationTypeNotSupported() {
        val organizationTypeNotSupported =
            OrganizationTypeNotSupportedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofOrganizationTypeNotSupported(organizationTypeNotSupported)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("organizationTypeNotSupported" to Optional.of(organizationTypeNotSupported))
            )
    }

    @Test
    fun ofOrganizationTypeNotSupportedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrganizationTypeNotSupported(
                OrganizationTypeNotSupportedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofParentOrganizationRequired() {
        val parentOrganizationRequired = ParentOrganizationRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofParentOrganizationRequired(parentOrganizationRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("parentOrganizationRequired" to Optional.of(parentOrganizationRequired))
            )
    }

    @Test
    fun ofParentOrganizationRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofParentOrganizationRequired(
                ParentOrganizationRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRbacRoleNotFound() {
        val rbacRoleNotFound = RbacRoleNotFoundErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRbacRoleNotFound(rbacRoleNotFound)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("rbacRoleNotFound" to Optional.of(rbacRoleNotFound)))
    }

    @Test
    fun ofRbacRoleNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRbacRoleNotFound(RbacRoleNotFoundErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofUnsupportedCharset() {
        val unsupportedCharset = UnsupportedCharsetErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofUnsupportedCharset(unsupportedCharset)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("unsupportedCharset" to Optional.of(unsupportedCharset)))
    }

    @Test
    fun ofUnsupportedCharsetRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofUnsupportedCharset(UnsupportedCharsetErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofPluginNameTaken() {
        val pluginNameTaken = PluginNameTakenErrorDetails.builder().pluginId("plugin_id").build()

        val errorDetails = ErrorDetails.ofPluginNameTaken(pluginNameTaken)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("pluginNameTaken" to Optional.of(pluginNameTaken)))
    }

    @Test
    fun ofPluginNameTakenRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofPluginNameTaken(
                PluginNameTakenErrorDetails.builder().pluginId("plugin_id").build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSkillNameTaken() {
        val skillNameTaken = SkillNameTakenErrorDetails.of("skill_name")

        val errorDetails = ErrorDetails.ofSkillNameTaken(skillNameTaken)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("skillNameTaken" to Optional.of(skillNameTaken)))
    }

    @Test
    fun ofSkillNameTakenRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSkillNameTaken(SkillNameTakenErrorDetails.of("skill_name"))

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRegistrationPending() {
        val registrationPending =
            RegistrationPendingErrorDetails.builder()
                .pluginId("plugin_id")
                .pluginVersionId("plugin_version_id")
                .build()

        val errorDetails = ErrorDetails.ofRegistrationPending(registrationPending)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("registrationPending" to Optional.of(registrationPending)))
    }

    @Test
    fun ofRegistrationPendingRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRegistrationPending(
                RegistrationPendingErrorDetails.builder()
                    .pluginId("plugin_id")
                    .pluginVersionId("plugin_version_id")
                    .build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofScanFailed() {
        val scanFailed = ScanFailedErrorDetails.of("plugin_version_id")

        val errorDetails = ErrorDetails.ofScanFailed(scanFailed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("scanFailed" to Optional.of(scanFailed)))
    }

    @Test
    fun ofScanFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails = ErrorDetails.ofScanFailed(ScanFailedErrorDetails.of("plugin_version_id"))

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofScanPending() {
        val scanPending = ScanPendingErrorDetails.of("plugin_version_id")

        val errorDetails = ErrorDetails.ofScanPending(scanPending)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("scanPending" to Optional.of(scanPending)))
    }

    @Test
    fun ofScanPendingRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofScanPending(ScanPendingErrorDetails.of("plugin_version_id"))

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofMcpServerNameInvalid() {
        val mcpServerNameInvalid = BetaMcpServerNameInvalidErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofMcpServerNameInvalid(mcpServerNameInvalid)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("mcpServerNameInvalid" to Optional.of(mcpServerNameInvalid)))
    }

    @Test
    fun ofMcpServerNameInvalidRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofMcpServerNameInvalid(
                BetaMcpServerNameInvalidErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofResumptionRequestChanged() {
        val resumptionRequestChanged = BetaResumptionRequestChangedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofResumptionRequestChanged(resumptionRequestChanged)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("resumptionRequestChanged" to Optional.of(resumptionRequestChanged)))
    }

    @Test
    fun ofResumptionRequestChangedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofResumptionRequestChanged(
                BetaResumptionRequestChangedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofResumptionTokenInvalid() {
        val resumptionTokenInvalid = BetaResumptionTokenInvalidErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofResumptionTokenInvalid(resumptionTokenInvalid)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("resumptionTokenInvalid" to Optional.of(resumptionTokenInvalid)))
    }

    @Test
    fun ofResumptionTokenInvalidRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofResumptionTokenInvalid(
                BetaResumptionTokenInvalidErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofResumptionTokenRequired() {
        val resumptionTokenRequired = BetaResumptionTokenRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofResumptionTokenRequired(resumptionTokenRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("resumptionTokenRequired" to Optional.of(resumptionTokenRequired)))
    }

    @Test
    fun ofResumptionTokenRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofResumptionTokenRequired(
                BetaResumptionTokenRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofResumptionTokenUnusable() {
        val resumptionTokenUnusable = BetaResumptionTokenUnusableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofResumptionTokenUnusable(resumptionTokenUnusable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("resumptionTokenUnusable" to Optional.of(resumptionTokenUnusable)))
    }

    @Test
    fun ofResumptionTokenUnusableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofResumptionTokenUnusable(
                BetaResumptionTokenUnusableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrganizationMcpServersDisabled() {
        val organizationMcpServersDisabled =
            BetaOrganizationMcpServersDisabledErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofOrganizationMcpServersDisabled(organizationMcpServersDisabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "organizationMcpServersDisabled" to Optional.of(organizationMcpServersDisabled)
                )
            )
    }

    @Test
    fun ofOrganizationMcpServersDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrganizationMcpServersDisabled(
                BetaOrganizationMcpServersDisabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofResumptionTokenCheckUnavailable() {
        val resumptionTokenCheckUnavailable =
            BetaResumptionTokenCheckUnavailableErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofResumptionTokenCheckUnavailable(resumptionTokenCheckUnavailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "resumptionTokenCheckUnavailable" to
                        Optional.of(resumptionTokenCheckUnavailable)
                )
            )
    }

    @Test
    fun ofResumptionTokenCheckUnavailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofResumptionTokenCheckUnavailable(
                BetaResumptionTokenCheckUnavailableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofEnvironmentCreateDisabled() {
        val environmentCreateDisabled = BetaEnvironmentCreateDisabledErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofEnvironmentCreateDisabled(environmentCreateDisabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("environmentCreateDisabled" to Optional.of(environmentCreateDisabled)))
    }

    @Test
    fun ofEnvironmentCreateDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofEnvironmentCreateDisabled(
                BetaEnvironmentCreateDisabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofEnvironmentArchived() {
        val environmentArchived = BetaEnvironmentArchivedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofEnvironmentArchived(environmentArchived)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("environmentArchived" to Optional.of(environmentArchived)))
    }

    @Test
    fun ofEnvironmentArchivedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofEnvironmentArchived(
                BetaEnvironmentArchivedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofInvalidConfigTypeChange() {
        val invalidConfigTypeChange = BetaInvalidConfigTypeChangeErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofInvalidConfigTypeChange(invalidConfigTypeChange)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("invalidConfigTypeChange" to Optional.of(invalidConfigTypeChange)))
    }

    @Test
    fun ofInvalidConfigTypeChangeRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofInvalidConfigTypeChange(
                BetaInvalidConfigTypeChangeErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofEnvironmentUpdateDisabled() {
        val environmentUpdateDisabled = BetaEnvironmentUpdateDisabledErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofEnvironmentUpdateDisabled(environmentUpdateDisabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("environmentUpdateDisabled" to Optional.of(environmentUpdateDisabled)))
    }

    @Test
    fun ofEnvironmentUpdateDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofEnvironmentUpdateDisabled(
                BetaEnvironmentUpdateDisabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofHeartbeatPreconditionFailed() {
        val heartbeatPreconditionFailed =
            BetaHeartbeatPreconditionFailedErrorDetails.of(
                BetaWorkLeaseState.builder()
                    .lastHeartbeat("last_heartbeat")
                    .leaseExtended(true)
                    .state(BetaWorkLeaseState.State.QUEUED)
                    .ttlSeconds(0L)
                    .build()
            )

        val errorDetails = ErrorDetails.ofHeartbeatPreconditionFailed(heartbeatPreconditionFailed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("heartbeatPreconditionFailed" to Optional.of(heartbeatPreconditionFailed))
            )
    }

    @Test
    fun ofHeartbeatPreconditionFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofHeartbeatPreconditionFailed(
                BetaHeartbeatPreconditionFailedErrorDetails.of(
                    BetaWorkLeaseState.builder()
                        .lastHeartbeat("last_heartbeat")
                        .leaseExtended(true)
                        .state(BetaWorkLeaseState.State.QUEUED)
                        .ttlSeconds(0L)
                        .build()
                )
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofInvalidMetadata() {
        val invalidMetadata = BetaInvalidMetadataErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofInvalidMetadata(invalidMetadata)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("invalidMetadata" to Optional.of(invalidMetadata)))
    }

    @Test
    fun ofInvalidMetadataRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofInvalidMetadata(BetaInvalidMetadataErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofAuthorizationCheckUnavailable() {
        val authorizationCheckUnavailable =
            BetaAuthorizationCheckUnavailableErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofAuthorizationCheckUnavailable(authorizationCheckUnavailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("authorizationCheckUnavailable" to Optional.of(authorizationCheckUnavailable))
            )
    }

    @Test
    fun ofAuthorizationCheckUnavailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofAuthorizationCheckUnavailable(
                BetaAuthorizationCheckUnavailableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofEligibilityListNotFound() {
        val eligibilityListNotFound = BetaEligibilityListNotFoundErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofEligibilityListNotFound(eligibilityListNotFound)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("eligibilityListNotFound" to Optional.of(eligibilityListNotFound)))
    }

    @Test
    fun ofEligibilityListNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofEligibilityListNotFound(
                BetaEligibilityListNotFoundErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofEligibilityListFileRetired() {
        val eligibilityListFileRetired =
            BetaEligibilityListFileRetiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofEligibilityListFileRetired(eligibilityListFileRetired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("eligibilityListFileRetired" to Optional.of(eligibilityListFileRetired))
            )
    }

    @Test
    fun ofEligibilityListFileRetiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofEligibilityListFileRetired(
                BetaEligibilityListFileRetiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofGrantRequired() {
        val grantRequired = BetaGrantRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofGrantRequired(grantRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("grantRequired" to Optional.of(grantRequired)))
    }

    @Test
    fun ofGrantRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofGrantRequired(BetaGrantRequiredErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrganizationNotEligible() {
        val organizationNotEligible = BetaOrganizationNotEligibleErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofOrganizationNotEligible(organizationNotEligible)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("organizationNotEligible" to Optional.of(organizationNotEligible)))
    }

    @Test
    fun ofOrganizationNotEligibleRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrganizationNotEligible(
                BetaOrganizationNotEligibleErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofProviderNotAllowed() {
        val providerNotAllowed = BetaProviderNotAllowedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofProviderNotAllowed(providerNotAllowed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("providerNotAllowed" to Optional.of(providerNotAllowed)))
    }

    @Test
    fun ofProviderNotAllowedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofProviderNotAllowed(BetaProviderNotAllowedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofUnsupportedRegion() {
        val unsupportedRegion = BetaUnsupportedRegionErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofUnsupportedRegion(unsupportedRegion)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("unsupportedRegion" to Optional.of(unsupportedRegion)))
    }

    @Test
    fun ofUnsupportedRegionRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofUnsupportedRegion(BetaUnsupportedRegionErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageAlreadyRegistered() {
        val storageAlreadyRegistered = BetaStorageAlreadyRegisteredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofStorageAlreadyRegistered(storageAlreadyRegistered)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageAlreadyRegistered" to Optional.of(storageAlreadyRegistered)))
    }

    @Test
    fun ofStorageAlreadyRegisteredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageAlreadyRegistered(
                BetaStorageAlreadyRegisteredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofInvalidStorageArn() {
        val invalidStorageArn = BetaInvalidStorageArnErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofInvalidStorageArn(invalidStorageArn)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("invalidStorageArn" to Optional.of(invalidStorageArn)))
    }

    @Test
    fun ofInvalidStorageArnRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofInvalidStorageArn(BetaInvalidStorageArnErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalStorageInUse() {
        val externalStorageInUse = BetaExternalStorageInUseErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofExternalStorageInUse(externalStorageInUse)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("externalStorageInUse" to Optional.of(externalStorageInUse)))
    }

    @Test
    fun ofExternalStorageInUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalStorageInUse(
                BetaExternalStorageInUseErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalStorageInWorkspacePolicy() {
        val externalStorageInWorkspacePolicy =
            BetaExternalStorageInWorkspacePolicyErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofExternalStorageInWorkspacePolicy(externalStorageInWorkspacePolicy)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "externalStorageInWorkspacePolicy" to
                        Optional.of(externalStorageInWorkspacePolicy)
                )
            )
    }

    @Test
    fun ofExternalStorageInWorkspacePolicyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalStorageInWorkspacePolicy(
                BetaExternalStorageInWorkspacePolicyErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageVerificationFailed() {
        val storageVerificationFailed =
            BetaStorageVerificationFailedErrorDetails.builder()
                .addFailedCheck(
                    BetaExternalStorageFailedCheck.builder()
                        .check(BetaExternalStorageFailedCheck.Check.ALREADY_REGISTERED)
                        .message("message")
                        .role(BetaExternalStorageFailedCheck.Role.INGEST)
                        .build()
                )
                .field("inference_data_privacy.safeguards_storage")
                .build()

        val errorDetails = ErrorDetails.ofStorageVerificationFailed(storageVerificationFailed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageVerificationFailed" to Optional.of(storageVerificationFailed)))
    }

    @Test
    fun ofStorageVerificationFailedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageVerificationFailed(
                BetaStorageVerificationFailedErrorDetails.builder()
                    .addFailedCheck(
                        BetaExternalStorageFailedCheck.builder()
                            .check(BetaExternalStorageFailedCheck.Check.ALREADY_REGISTERED)
                            .message("message")
                            .role(BetaExternalStorageFailedCheck.Role.INGEST)
                            .build()
                    )
                    .field("inference_data_privacy.safeguards_storage")
                    .build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalKeyNotFound() {
        val externalKeyNotFound = BetaExternalKeyNotFoundErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofExternalKeyNotFound(externalKeyNotFound)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("externalKeyNotFound" to Optional.of(externalKeyNotFound)))
    }

    @Test
    fun ofExternalKeyNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalKeyNotFound(
                BetaExternalKeyNotFoundErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalKeyProviderMismatch() {
        val externalKeyProviderMismatch =
            BetaExternalKeyProviderMismatchErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofExternalKeyProviderMismatch(externalKeyProviderMismatch)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("externalKeyProviderMismatch" to Optional.of(externalKeyProviderMismatch))
            )
    }

    @Test
    fun ofExternalKeyProviderMismatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalKeyProviderMismatch(
                BetaExternalKeyProviderMismatchErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofGcpProjectNotVerified() {
        val gcpProjectNotVerified = BetaGcpProjectNotVerifiedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofGcpProjectNotVerified(gcpProjectNotVerified)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("gcpProjectNotVerified" to Optional.of(gcpProjectNotVerified)))
    }

    @Test
    fun ofGcpProjectNotVerifiedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofGcpProjectNotVerified(
                BetaGcpProjectNotVerifiedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRegionNotSupported() {
        val regionNotSupported = BetaRegionNotSupportedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRegionNotSupported(regionNotSupported)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("regionNotSupported" to Optional.of(regionNotSupported)))
    }

    @Test
    fun ofRegionNotSupportedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRegionNotSupported(BetaRegionNotSupportedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageNotApproved() {
        val storageNotApproved = BetaStorageNotApprovedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofStorageNotApproved(storageNotApproved)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageNotApproved" to Optional.of(storageNotApproved)))
    }

    @Test
    fun ofStorageNotApprovedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageNotApproved(BetaStorageNotApprovedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofGcpProjectControlledByAnotherOrganization() {
        val gcpProjectControlledByAnotherOrganization =
            BetaGcpProjectControlledByAnotherOrganizationErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofGcpProjectControlledByAnotherOrganization(
                gcpProjectControlledByAnotherOrganization
            )

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "gcpProjectControlledByAnotherOrganization" to
                        Optional.of(gcpProjectControlledByAnotherOrganization)
                )
            )
    }

    @Test
    fun ofGcpProjectControlledByAnotherOrganizationRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofGcpProjectControlledByAnotherOrganization(
                BetaGcpProjectControlledByAnotherOrganizationErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageInUse() {
        val storageInUse = BetaStorageInUseErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofStorageInUse(storageInUse)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageInUse" to Optional.of(storageInUse)))
    }

    @Test
    fun ofStorageInUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageInUse(BetaStorageInUseErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCannotSignOutPrimaryOwner() {
        val cannotSignOutPrimaryOwner = BetaCannotSignOutPrimaryOwnerErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCannotSignOutPrimaryOwner(cannotSignOutPrimaryOwner)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cannotSignOutPrimaryOwner" to Optional.of(cannotSignOutPrimaryOwner)))
    }

    @Test
    fun ofCannotSignOutPrimaryOwnerRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCannotSignOutPrimaryOwner(
                BetaCannotSignOutPrimaryOwnerErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCannotSignOutSelf() {
        val cannotSignOutSelf = BetaCannotSignOutSelfErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCannotSignOutSelf(cannotSignOutSelf)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cannotSignOutSelf" to Optional.of(cannotSignOutSelf)))
    }

    @Test
    fun ofCannotSignOutSelfRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCannotSignOutSelf(BetaCannotSignOutSelfErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrganizationNotEnrolledInBeta() {
        val organizationNotEnrolledInBeta =
            BetaOrganizationNotEnrolledInBetaErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofOrganizationNotEnrolledInBeta(organizationNotEnrolledInBeta)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("organizationNotEnrolledInBeta" to Optional.of(organizationNotEnrolledInBeta))
            )
    }

    @Test
    fun ofOrganizationNotEnrolledInBetaRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrganizationNotEnrolledInBeta(
                BetaOrganizationNotEnrolledInBetaErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCannotSignOutManagedMember() {
        val cannotSignOutManagedMember =
            BetaCannotSignOutManagedMemberErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCannotSignOutManagedMember(cannotSignOutManagedMember)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("cannotSignOutManagedMember" to Optional.of(cannotSignOutManagedMember))
            )
    }

    @Test
    fun ofCannotSignOutManagedMemberRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCannotSignOutManagedMember(
                BetaCannotSignOutManagedMemberErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCannotSignOutMembershipAdmin() {
        val cannotSignOutMembershipAdmin =
            BetaCannotSignOutMembershipAdminErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCannotSignOutMembershipAdmin(cannotSignOutMembershipAdmin)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("cannotSignOutMembershipAdmin" to Optional.of(cannotSignOutMembershipAdmin))
            )
    }

    @Test
    fun ofCannotSignOutMembershipAdminRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCannotSignOutMembershipAdmin(
                BetaCannotSignOutMembershipAdminErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCannotSignOutOwner() {
        val cannotSignOutOwner = BetaCannotSignOutOwnerErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCannotSignOutOwner(cannotSignOutOwner)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cannotSignOutOwner" to Optional.of(cannotSignOutOwner)))
    }

    @Test
    fun ofCannotSignOutOwnerRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCannotSignOutOwner(BetaCannotSignOutOwnerErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCannotSignOutPrivilegedMember() {
        val cannotSignOutPrivilegedMember =
            BetaCannotSignOutPrivilegedMemberErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofCannotSignOutPrivilegedMember(cannotSignOutPrivilegedMember)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("cannotSignOutPrivilegedMember" to Optional.of(cannotSignOutPrivilegedMember))
            )
    }

    @Test
    fun ofCannotSignOutPrivilegedMemberRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCannotSignOutPrivilegedMember(
                BetaCannotSignOutPrivilegedMemberErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofApprovalRequired() {
        val approvalRequired =
            BetaApprovalRequiredErrorDetails.of("inference_data_privacy.human_review")

        val errorDetails = ErrorDetails.ofApprovalRequired(approvalRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("approvalRequired" to Optional.of(approvalRequired)))
    }

    @Test
    fun ofApprovalRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofApprovalRequired(
                BetaApprovalRequiredErrorDetails.of("inference_data_privacy.human_review")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofExternalStorageNotAvailable() {
        val externalStorageNotAvailable =
            BetaExternalStorageNotAvailableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofExternalStorageNotAvailable(externalStorageNotAvailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("externalStorageNotAvailable" to Optional.of(externalStorageNotAvailable))
            )
    }

    @Test
    fun ofExternalStorageNotAvailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofExternalStorageNotAvailable(
                BetaExternalStorageNotAvailableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofHumanReviewNotAvailable() {
        val humanReviewNotAvailable = BetaHumanReviewNotAvailableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofHumanReviewNotAvailable(humanReviewNotAvailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("humanReviewNotAvailable" to Optional.of(humanReviewNotAvailable)))
    }

    @Test
    fun ofHumanReviewNotAvailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofHumanReviewNotAvailable(
                BetaHumanReviewNotAvailableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofHumanReviewOnWithExternalStorage() {
        val humanReviewOnWithExternalStorage =
            BetaHumanReviewOnWithExternalStorageErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofHumanReviewOnWithExternalStorage(humanReviewOnWithExternalStorage)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "humanReviewOnWithExternalStorage" to
                        Optional.of(humanReviewOnWithExternalStorage)
                )
            )
    }

    @Test
    fun ofHumanReviewOnWithExternalStorageRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofHumanReviewOnWithExternalStorage(
                BetaHumanReviewOnWithExternalStorageErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageCapacityReached() {
        val storageCapacityReached =
            BetaStorageCapacityReachedErrorDetails.of("inference_data_privacy.safeguards_storage")

        val errorDetails = ErrorDetails.ofStorageCapacityReached(storageCapacityReached)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageCapacityReached" to Optional.of(storageCapacityReached)))
    }

    @Test
    fun ofStorageCapacityReachedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageCapacityReached(
                BetaStorageCapacityReachedErrorDetails.of(
                    "inference_data_privacy.safeguards_storage"
                )
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageNotAttachable() {
        val storageNotAttachable =
            BetaStorageNotAttachableErrorDetails.of("inference_data_privacy.safeguards_storage")

        val errorDetails = ErrorDetails.ofStorageNotAttachable(storageNotAttachable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageNotAttachable" to Optional.of(storageNotAttachable)))
    }

    @Test
    fun ofStorageNotAttachableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageNotAttachable(
                BetaStorageNotAttachableErrorDetails.of("inference_data_privacy.safeguards_storage")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTranscriptsStorageRequired() {
        val transcriptsStorageRequired =
            BetaTranscriptsStorageRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTranscriptsStorageRequired(transcriptsStorageRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("transcriptsStorageRequired" to Optional.of(transcriptsStorageRequired))
            )
    }

    @Test
    fun ofTranscriptsStorageRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTranscriptsStorageRequired(
                BetaTranscriptsStorageRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageAttachLimitReached() {
        val storageAttachLimitReached = BetaStorageAttachLimitReachedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofStorageAttachLimitReached(storageAttachLimitReached)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("storageAttachLimitReached" to Optional.of(storageAttachLimitReached)))
    }

    @Test
    fun ofStorageAttachLimitReachedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageAttachLimitReached(
                BetaStorageAttachLimitReachedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageProfileStillRequired() {
        val storageProfileStillRequired =
            BetaStorageProfileStillRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofStorageProfileStillRequired(storageProfileStillRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("storageProfileStillRequired" to Optional.of(storageProfileStillRequired))
            )
    }

    @Test
    fun ofStorageProfileStillRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageProfileStillRequired(
                BetaStorageProfileStillRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofStorageChangedConcurrently() {
        val storageChangedConcurrently =
            BetaStorageChangedConcurrentlyErrorDetails.of(
                "inference_data_privacy.safeguards_storage"
            )

        val errorDetails = ErrorDetails.ofStorageChangedConcurrently(storageChangedConcurrently)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("storageChangedConcurrently" to Optional.of(storageChangedConcurrently))
            )
    }

    @Test
    fun ofStorageChangedConcurrentlyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofStorageChangedConcurrently(
                BetaStorageChangedConcurrentlyErrorDetails.of(
                    "inference_data_privacy.safeguards_storage"
                )
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofWorkspaceChangedConcurrently() {
        val workspaceChangedConcurrently =
            BetaWorkspaceChangedConcurrentlyErrorDetails.of(
                BetaWorkspaceChangedConcurrentlyField.INFERENCE_DATA_PRIVACY_HUMAN_REVIEW
            )

        val errorDetails = ErrorDetails.ofWorkspaceChangedConcurrently(workspaceChangedConcurrently)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("workspaceChangedConcurrently" to Optional.of(workspaceChangedConcurrently))
            )
    }

    @Test
    fun ofWorkspaceChangedConcurrentlyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofWorkspaceChangedConcurrently(
                BetaWorkspaceChangedConcurrentlyErrorDetails.of(
                    BetaWorkspaceChangedConcurrentlyField.INFERENCE_DATA_PRIVACY_HUMAN_REVIEW
                )
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpNotInAllowedRange() {
        val ipNotInAllowedRange = BetaIpNotInAllowedRangeErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofIpNotInAllowedRange(ipNotInAllowedRange)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("ipNotInAllowedRange" to Optional.of(ipNotInAllowedRange)))
    }

    @Test
    fun ofIpNotInAllowedRangeRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpNotInAllowedRange(
                BetaIpNotInAllowedRangeErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistCannotRemoveLastRange() {
        val ipAllowlistCannotRemoveLastRange =
            BetaIpAllowlistCannotRemoveLastRangeErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofIpAllowlistCannotRemoveLastRange(ipAllowlistCannotRemoveLastRange)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "ipAllowlistCannotRemoveLastRange" to
                        Optional.of(ipAllowlistCannotRemoveLastRange)
                )
            )
    }

    @Test
    fun ofIpAllowlistCannotRemoveLastRangeRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistCannotRemoveLastRange(
                BetaIpAllowlistCannotRemoveLastRangeErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistDuplicateRange() {
        val ipAllowlistDuplicateRange = BetaIpAllowlistDuplicateRangeErrorDetails.of("ip_range")

        val errorDetails = ErrorDetails.ofIpAllowlistDuplicateRange(ipAllowlistDuplicateRange)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("ipAllowlistDuplicateRange" to Optional.of(ipAllowlistDuplicateRange)))
    }

    @Test
    fun ofIpAllowlistDuplicateRangeRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistDuplicateRange(
                BetaIpAllowlistDuplicateRangeErrorDetails.of("ip_range")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistRangeTooBroad() {
        val ipAllowlistRangeTooBroad =
            BetaIpAllowlistRangeTooBroadErrorDetails.builder()
                .ipRange("ip_range")
                .minPrefixLength(0L)
                .build()

        val errorDetails = ErrorDetails.ofIpAllowlistRangeTooBroad(ipAllowlistRangeTooBroad)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("ipAllowlistRangeTooBroad" to Optional.of(ipAllowlistRangeTooBroad)))
    }

    @Test
    fun ofIpAllowlistRangeTooBroadRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistRangeTooBroad(
                BetaIpAllowlistRangeTooBroadErrorDetails.builder()
                    .ipRange("ip_range")
                    .minPrefixLength(0L)
                    .build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistTooManyChanges() {
        val ipAllowlistTooManyChanges =
            BetaIpAllowlistTooManyChangesErrorDetails.builder()
                .added(0L)
                .maxChanges(0L)
                .removed(0L)
                .build()

        val errorDetails = ErrorDetails.ofIpAllowlistTooManyChanges(ipAllowlistTooManyChanges)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("ipAllowlistTooManyChanges" to Optional.of(ipAllowlistTooManyChanges)))
    }

    @Test
    fun ofIpAllowlistTooManyChangesRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistTooManyChanges(
                BetaIpAllowlistTooManyChangesErrorDetails.builder()
                    .added(0L)
                    .maxChanges(0L)
                    .removed(0L)
                    .build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistTooManyRanges() {
        val ipAllowlistTooManyRanges = BetaIpAllowlistTooManyRangesErrorDetails.of(0L)

        val errorDetails = ErrorDetails.ofIpAllowlistTooManyRanges(ipAllowlistTooManyRanges)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("ipAllowlistTooManyRanges" to Optional.of(ipAllowlistTooManyRanges)))
    }

    @Test
    fun ofIpAllowlistTooManyRangesRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistTooManyRanges(BetaIpAllowlistTooManyRangesErrorDetails.of(0L))

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistWouldLockOut() {
        val ipAllowlistWouldLockOut = BetaIpAllowlistWouldLockOutErrorDetails.of("current_ip")

        val errorDetails = ErrorDetails.ofIpAllowlistWouldLockOut(ipAllowlistWouldLockOut)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("ipAllowlistWouldLockOut" to Optional.of(ipAllowlistWouldLockOut)))
    }

    @Test
    fun ofIpAllowlistWouldLockOutRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistWouldLockOut(
                BetaIpAllowlistWouldLockOutErrorDetails.of("current_ip")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistChangesDisabled() {
        val ipAllowlistChangesDisabled =
            BetaIpAllowlistChangesDisabledErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofIpAllowlistChangesDisabled(ipAllowlistChangesDisabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("ipAllowlistChangesDisabled" to Optional.of(ipAllowlistChangesDisabled))
            )
    }

    @Test
    fun ofIpAllowlistChangesDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistChangesDisabled(
                BetaIpAllowlistChangesDisabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistBusy() {
        val ipAllowlistBusy = BetaIpAllowlistBusyErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofIpAllowlistBusy(ipAllowlistBusy)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("ipAllowlistBusy" to Optional.of(ipAllowlistBusy)))
    }

    @Test
    fun ofIpAllowlistBusyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistBusy(BetaIpAllowlistBusyErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofIpAllowlistVersionMismatch() {
        val ipAllowlistVersionMismatch =
            BetaIpAllowlistVersionMismatchErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofIpAllowlistVersionMismatch(ipAllowlistVersionMismatch)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("ipAllowlistVersionMismatch" to Optional.of(ipAllowlistVersionMismatch))
            )
    }

    @Test
    fun ofIpAllowlistVersionMismatchRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofIpAllowlistVersionMismatch(
                BetaIpAllowlistVersionMismatchErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofReportPageTooLarge() {
        val reportPageTooLarge = BetaReportPageTooLargeErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofReportPageTooLarge(reportPageTooLarge)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("reportPageTooLarge" to Optional.of(reportPageTooLarge)))
    }

    @Test
    fun ofReportPageTooLargeRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofReportPageTooLarge(BetaReportPageTooLargeErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTooManyReportGroups() {
        val tooManyReportGroups = BetaTooManyReportGroupsErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTooManyReportGroups(tooManyReportGroups)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tooManyReportGroups" to Optional.of(tooManyReportGroups)))
    }

    @Test
    fun ofTooManyReportGroupsRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTooManyReportGroups(
                BetaTooManyReportGroupsErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSpendLimitsAdminApiWritesNotEnabled() {
        val spendLimitsAdminApiWritesNotEnabled =
            BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofSpendLimitsAdminApiWritesNotEnabled(spendLimitsAdminApiWritesNotEnabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "spendLimitsAdminApiWritesNotEnabled" to
                        Optional.of(spendLimitsAdminApiWritesNotEnabled)
                )
            )
    }

    @Test
    fun ofSpendLimitsAdminApiWritesNotEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSpendLimitsAdminApiWritesNotEnabled(
                BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTooManyConnectors() {
        val tooManyConnectors = BetaTooManyConnectorsErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTooManyConnectors(tooManyConnectors)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tooManyConnectors" to Optional.of(tooManyConnectors)))
    }

    @Test
    fun ofTooManyConnectorsRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTooManyConnectors(BetaTooManyConnectorsErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTooManyConnectorRequests() {
        val tooManyConnectorRequests = BetaTooManyConnectorRequestsErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTooManyConnectorRequests(tooManyConnectorRequests)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tooManyConnectorRequests" to Optional.of(tooManyConnectorRequests)))
    }

    @Test
    fun ofTooManyConnectorRequestsRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTooManyConnectorRequests(
                BetaTooManyConnectorRequestsErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofConnectorPreviouslyRemoved() {
        val connectorPreviouslyRemoved =
            BetaConnectorPreviouslyRemovedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofConnectorPreviouslyRemoved(connectorPreviouslyRemoved)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("connectorPreviouslyRemoved" to Optional.of(connectorPreviouslyRemoved))
            )
    }

    @Test
    fun ofConnectorPreviouslyRemovedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofConnectorPreviouslyRemoved(
                BetaConnectorPreviouslyRemovedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofConnectorRequestDenied() {
        val connectorRequestDenied = BetaConnectorRequestDeniedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofConnectorRequestDenied(connectorRequestDenied)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("connectorRequestDenied" to Optional.of(connectorRequestDenied)))
    }

    @Test
    fun ofConnectorRequestDeniedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofConnectorRequestDenied(
                BetaConnectorRequestDeniedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofConnectorRequiresSetup() {
        val connectorRequiresSetup =
            BetaConnectorRequiresSetupErrorDetails.of(
                BetaConnectorRequiresSetupErrorDetails.Setup.OAUTH_CLIENT
            )

        val errorDetails = ErrorDetails.ofConnectorRequiresSetup(connectorRequiresSetup)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("connectorRequiresSetup" to Optional.of(connectorRequiresSetup)))
    }

    @Test
    fun ofConnectorRequiresSetupRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofConnectorRequiresSetup(
                BetaConnectorRequiresSetupErrorDetails.of(
                    BetaConnectorRequiresSetupErrorDetails.Setup.OAUTH_CLIENT
                )
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofConnectorUnavailable() {
        val connectorUnavailable = BetaConnectorUnavailableErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofConnectorUnavailable(connectorUnavailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("connectorUnavailable" to Optional.of(connectorUnavailable)))
    }

    @Test
    fun ofConnectorUnavailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofConnectorUnavailable(
                BetaConnectorUnavailableErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofLegalAttestationRequired() {
        val legalAttestationRequired = BetaLegalAttestationRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofLegalAttestationRequired(legalAttestationRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("legalAttestationRequired" to Optional.of(legalAttestationRequired)))
    }

    @Test
    fun ofLegalAttestationRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofLegalAttestationRequired(
                BetaLegalAttestationRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofBlockNotRemoved() {
        val blockNotRemoved = BetaBlockNotRemovedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofBlockNotRemoved(blockNotRemoved)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("blockNotRemoved" to Optional.of(blockNotRemoved)))
    }

    @Test
    fun ofBlockNotRemovedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofBlockNotRemoved(BetaBlockNotRemovedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofConnectorRequestApproved() {
        val connectorRequestApproved = BetaConnectorRequestApprovedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofConnectorRequestApproved(connectorRequestApproved)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("connectorRequestApproved" to Optional.of(connectorRequestApproved)))
    }

    @Test
    fun ofConnectorRequestApprovedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofConnectorRequestApproved(
                BetaConnectorRequestApprovedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofBlockNotRecorded() {
        val blockNotRecorded = BetaBlockNotRecordedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofBlockNotRecorded(blockNotRecorded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("blockNotRecorded" to Optional.of(blockNotRecorded)))
    }

    @Test
    fun ofBlockNotRecordedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofBlockNotRecorded(BetaBlockNotRecordedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTagKeyNotList() {
        val tagKeyNotList = BetaTagKeyNotListErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTagKeyNotList(tagKeyNotList)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tagKeyNotList" to Optional.of(tagKeyNotList)))
    }

    @Test
    fun ofTagKeyNotListRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTagKeyNotList(BetaTagKeyNotListErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofInvalidTagValue() {
        val invalidTagValue = BetaInvalidTagValueErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofInvalidTagValue(invalidTagValue)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("invalidTagValue" to Optional.of(invalidTagValue)))
    }

    @Test
    fun ofInvalidTagValueRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofInvalidTagValue(BetaInvalidTagValueErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTagKeyArchived() {
        val tagKeyArchived = BetaTagKeyArchivedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTagKeyArchived(tagKeyArchived)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tagKeyArchived" to Optional.of(tagKeyArchived)))
    }

    @Test
    fun ofTagKeyArchivedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTagKeyArchived(BetaTagKeyArchivedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTooManyListedTagValues() {
        val tooManyListedTagValues = BetaTooManyListedTagValuesErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTooManyListedTagValues(tooManyListedTagValues)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tooManyListedTagValues" to Optional.of(tooManyListedTagValues)))
    }

    @Test
    fun ofTooManyListedTagValuesRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTooManyListedTagValues(
                BetaTooManyListedTagValuesErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTagValueArchived() {
        val tagValueArchived = BetaTagValueArchivedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTagValueArchived(tagValueArchived)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tagValueArchived" to Optional.of(tagValueArchived)))
    }

    @Test
    fun ofTagValueArchivedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTagValueArchived(BetaTagValueArchivedErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTagValueNotOnList() {
        val tagValueNotOnList = BetaTagValueNotOnListErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTagValueNotOnList(tagValueNotOnList)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tagValueNotOnList" to Optional.of(tagValueNotOnList)))
    }

    @Test
    fun ofTagValueNotOnListRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTagValueNotOnList(BetaTagValueNotOnListErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofTooManyUnlistedTagValues() {
        val tooManyUnlistedTagValues = BetaTooManyUnlistedTagValuesErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofTooManyUnlistedTagValues(tooManyUnlistedTagValues)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("tooManyUnlistedTagValues" to Optional.of(tooManyUnlistedTagValues)))
    }

    @Test
    fun ofTooManyUnlistedTagValuesRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofTooManyUnlistedTagValues(
                BetaTooManyUnlistedTagValuesErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofUnknownTagKey() {
        val unknownTagKey = BetaUnknownTagKeyErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofUnknownTagKey(unknownTagKey)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("unknownTagKey" to Optional.of(unknownTagKey)))
    }

    @Test
    fun ofUnknownTagKeyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofUnknownTagKey(BetaUnknownTagKeyErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRequestBodyTimeout() {
        val requestBodyTimeout = BetaRequestBodyTimeoutErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRequestBodyTimeout(requestBodyTimeout)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("requestBodyTimeout" to Optional.of(requestBodyTimeout)))
    }

    @Test
    fun ofRequestBodyTimeoutRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRequestBodyTimeout(BetaRequestBodyTimeoutErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSettingsDocumentLimitExceeded() {
        val settingsDocumentLimitExceeded =
            BetaSettingsDocumentLimitExceededErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofSettingsDocumentLimitExceeded(settingsDocumentLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("settingsDocumentLimitExceeded" to Optional.of(settingsDocumentLimitExceeded))
            )
    }

    @Test
    fun ofSettingsDocumentLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSettingsDocumentLimitExceeded(
                BetaSettingsDocumentLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSettingsHistoryLimitExceeded() {
        val settingsHistoryLimitExceeded =
            BetaSettingsHistoryLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofSettingsHistoryLimitExceeded(settingsHistoryLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("settingsHistoryLimitExceeded" to Optional.of(settingsHistoryLimitExceeded))
            )
    }

    @Test
    fun ofSettingsHistoryLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSettingsHistoryLimitExceeded(
                BetaSettingsHistoryLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCmekFeatureUnsupported() {
        val cmekFeatureUnsupported = BetaCmekFeatureUnsupportedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCmekFeatureUnsupported(cmekFeatureUnsupported)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cmekFeatureUnsupported" to Optional.of(cmekFeatureUnsupported)))
    }

    @Test
    fun ofCmekFeatureUnsupportedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCmekFeatureUnsupported(
                BetaCmekFeatureUnsupportedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRbacGroupManagedSettingsNotFound() {
        val rbacGroupManagedSettingsNotFound =
            BetaRbacGroupManagedSettingsNotFoundErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofRbacGroupManagedSettingsNotFound(rbacGroupManagedSettingsNotFound)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "rbacGroupManagedSettingsNotFound" to
                        Optional.of(rbacGroupManagedSettingsNotFound)
                )
            )
    }

    @Test
    fun ofRbacGroupManagedSettingsNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRbacGroupManagedSettingsNotFound(
                BetaRbacGroupManagedSettingsNotFoundErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRbacGroupOrderLimitExceeded() {
        val rbacGroupOrderLimitExceeded =
            BetaRbacGroupOrderLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRbacGroupOrderLimitExceeded(rbacGroupOrderLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("rbacGroupOrderLimitExceeded" to Optional.of(rbacGroupOrderLimitExceeded))
            )
    }

    @Test
    fun ofRbacGroupOrderLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRbacGroupOrderLimitExceeded(
                BetaRbacGroupOrderLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRbacGroupNotFound() {
        val rbacGroupNotFound = BetaRbacGroupNotFoundErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRbacGroupNotFound(rbacGroupNotFound)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("rbacGroupNotFound" to Optional.of(rbacGroupNotFound)))
    }

    @Test
    fun ofRbacGroupNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRbacGroupNotFound(BetaRbacGroupNotFoundErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSlackChannelSetUpSettingsRefused() {
        val slackChannelSetUpSettingsRefused =
            BetaSlackChannelSetUpSettingsRefusedErrorDetails.of("slack_channel_id")

        val errorDetails =
            ErrorDetails.ofSlackChannelSetUpSettingsRefused(slackChannelSetUpSettingsRefused)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "slackChannelSetUpSettingsRefused" to
                        Optional.of(slackChannelSetUpSettingsRefused)
                )
            )
    }

    @Test
    fun ofSlackChannelSetUpSettingsRefusedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSlackChannelSetUpSettingsRefused(
                BetaSlackChannelSetUpSettingsRefusedErrorDetails.of("slack_channel_id")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofApiKeyScopeMissing() {
        val apiKeyScopeMissing = BetaApiKeyScopeMissingErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofApiKeyScopeMissing(apiKeyScopeMissing)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("apiKeyScopeMissing" to Optional.of(apiKeyScopeMissing)))
    }

    @Test
    fun ofApiKeyScopeMissingRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofApiKeyScopeMissing(BetaApiKeyScopeMissingErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofClaudeTagWritesNotEnabled() {
        val claudeTagWritesNotEnabled = BetaClaudeTagWritesNotEnabledErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofClaudeTagWritesNotEnabled(claudeTagWritesNotEnabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("claudeTagWritesNotEnabled" to Optional.of(claudeTagWritesNotEnabled)))
    }

    @Test
    fun ofClaudeTagWritesNotEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofClaudeTagWritesNotEnabled(
                BetaClaudeTagWritesNotEnabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofComplianceConfigurationRestricted() {
        val complianceConfigurationRestricted =
            BetaComplianceConfigurationRestrictedErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofComplianceConfigurationRestricted(complianceConfigurationRestricted)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "complianceConfigurationRestricted" to
                        Optional.of(complianceConfigurationRestricted)
                )
            )
    }

    @Test
    fun ofComplianceConfigurationRestrictedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofComplianceConfigurationRestricted(
                BetaComplianceConfigurationRestrictedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofOrganizationLevelScopedApiKeyRequired() {
        val organizationLevelScopedApiKeyRequired =
            BetaOrganizationLevelScopedApiKeyRequiredErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofOrganizationLevelScopedApiKeyRequired(
                organizationLevelScopedApiKeyRequired
            )

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "organizationLevelScopedApiKeyRequired" to
                        Optional.of(organizationLevelScopedApiKeyRequired)
                )
            )
    }

    @Test
    fun ofOrganizationLevelScopedApiKeyRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofOrganizationLevelScopedApiKeyRequired(
                BetaOrganizationLevelScopedApiKeyRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofEnvironmentNotFound() {
        val environmentNotFound = BetaEnvironmentNotFoundErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofEnvironmentNotFound(environmentNotFound)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("environmentNotFound" to Optional.of(environmentNotFound)))
    }

    @Test
    fun ofEnvironmentNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofEnvironmentNotFound(
                BetaEnvironmentNotFoundErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSlackChannelSetUpEnvironmentNotFound() {
        val slackChannelSetUpEnvironmentNotFound =
            BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails.of("slack_channel_id")

        val errorDetails =
            ErrorDetails.ofSlackChannelSetUpEnvironmentNotFound(
                slackChannelSetUpEnvironmentNotFound
            )

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "slackChannelSetUpEnvironmentNotFound" to
                        Optional.of(slackChannelSetUpEnvironmentNotFound)
                )
            )
    }

    @Test
    fun ofSlackChannelSetUpEnvironmentNotFoundRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSlackChannelSetUpEnvironmentNotFound(
                BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails.of("slack_channel_id")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofSlackChannelSetUpSettingsConflict() {
        val slackChannelSetUpSettingsConflict =
            BetaSlackChannelSetUpSettingsConflictErrorDetails.of("slack_channel_id")

        val errorDetails =
            ErrorDetails.ofSlackChannelSetUpSettingsConflict(slackChannelSetUpSettingsConflict)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "slackChannelSetUpSettingsConflict" to
                        Optional.of(slackChannelSetUpSettingsConflict)
                )
            )
    }

    @Test
    fun ofSlackChannelSetUpSettingsConflictRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofSlackChannelSetUpSettingsConflict(
                BetaSlackChannelSetUpSettingsConflictErrorDetails.of("slack_channel_id")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofBundleLimitExceeded() {
        val bundleLimitExceeded = BetaBundleLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofBundleLimitExceeded(bundleLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("bundleLimitExceeded" to Optional.of(bundleLimitExceeded)))
    }

    @Test
    fun ofBundleLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofBundleLimitExceeded(
                BetaBundleLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCmekNotRuledOut() {
        val cmekNotRuledOut = BetaCmekNotRuledOutErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCmekNotRuledOut(cmekNotRuledOut)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cmekNotRuledOut" to Optional.of(cmekNotRuledOut)))
    }

    @Test
    fun ofCmekNotRuledOutRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCmekNotRuledOut(BetaCmekNotRuledOutErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCmekOperationUnsupported() {
        val cmekOperationUnsupported = BetaCmekOperationUnsupportedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCmekOperationUnsupported(cmekOperationUnsupported)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("cmekOperationUnsupported" to Optional.of(cmekOperationUnsupported)))
    }

    @Test
    fun ofCmekOperationUnsupportedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCmekOperationUnsupported(
                BetaCmekOperationUnsupportedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRemoteSessionsNotEnabled() {
        val remoteSessionsNotEnabled = BetaRemoteSessionsNotEnabledErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRemoteSessionsNotEnabled(remoteSessionsNotEnabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("remoteSessionsNotEnabled" to Optional.of(remoteSessionsNotEnabled)))
    }

    @Test
    fun ofRemoteSessionsNotEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRemoteSessionsNotEnabled(
                BetaRemoteSessionsNotEnabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofBundleAttachmentNotSupported() {
        val bundleAttachmentNotSupported =
            BetaBundleAttachmentNotSupportedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofBundleAttachmentNotSupported(bundleAttachmentNotSupported)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf("bundleAttachmentNotSupported" to Optional.of(bundleAttachmentNotSupported))
            )
    }

    @Test
    fun ofBundleAttachmentNotSupportedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofBundleAttachmentNotSupported(
                BetaBundleAttachmentNotSupportedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofBundleOnCall() {
        val bundleOnCall = BetaBundleOnCallErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofBundleOnCall(bundleOnCall)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("bundleOnCall" to Optional.of(bundleOnCall)))
    }

    @Test
    fun ofBundleOnCallRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofBundleOnCall(BetaBundleOnCallErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofPluginLimitExceeded() {
        val pluginLimitExceeded = BetaPluginLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofPluginLimitExceeded(pluginLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("pluginLimitExceeded" to Optional.of(pluginLimitExceeded)))
    }

    @Test
    fun ofPluginLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofPluginLimitExceeded(
                BetaPluginLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofPluginNotAvailable() {
        val pluginNotAvailable =
            BetaPluginNotAvailableErrorDetails.builder().addPluginId("string").build()

        val errorDetails = ErrorDetails.ofPluginNotAvailable(pluginNotAvailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("pluginNotAvailable" to Optional.of(pluginNotAvailable)))
    }

    @Test
    fun ofPluginNotAvailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofPluginNotAvailable(
                BetaPluginNotAvailableErrorDetails.builder().addPluginId("string").build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRepositoryLimitExceeded() {
        val repositoryLimitExceeded = BetaRepositoryLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofRepositoryLimitExceeded(repositoryLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("repositoryLimitExceeded" to Optional.of(repositoryLimitExceeded)))
    }

    @Test
    fun ofRepositoryLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRepositoryLimitExceeded(
                BetaRepositoryLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRepositoryNotAvailable() {
        val repositoryNotAvailable =
            BetaRepositoryNotAvailableErrorDetails.builder().addRepository("string").build()

        val errorDetails = ErrorDetails.ofRepositoryNotAvailable(repositoryNotAvailable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("repositoryNotAvailable" to Optional.of(repositoryNotAvailable)))
    }

    @Test
    fun ofRepositoryNotAvailableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRepositoryNotAvailable(
                BetaRepositoryNotAvailableErrorDetails.builder().addRepository("string").build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRepositoryReadOnly() {
        val repositoryReadOnly =
            BetaRepositoryReadOnlyErrorDetails.builder().addRepository("string").build()

        val errorDetails = ErrorDetails.ofRepositoryReadOnly(repositoryReadOnly)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("repositoryReadOnly" to Optional.of(repositoryReadOnly)))
    }

    @Test
    fun ofRepositoryReadOnlyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRepositoryReadOnly(
                BetaRepositoryReadOnlyErrorDetails.builder().addRepository("string").build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRepositoryRenamed() {
        val repositoryRenamed =
            BetaRepositoryRenamedErrorDetails.of(
                BetaRepositoryRenamedErrorDetails.CurrentNames.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )

        val errorDetails = ErrorDetails.ofRepositoryRenamed(repositoryRenamed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("repositoryRenamed" to Optional.of(repositoryRenamed)))
    }

    @Test
    fun ofRepositoryRenamedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRepositoryRenamed(
                BetaRepositoryRenamedErrorDetails.of(
                    BetaRepositoryRenamedErrorDetails.CurrentNames.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofRepositoryWritable() {
        val repositoryWritable =
            BetaRepositoryWritableErrorDetails.builder().addRepository("string").build()

        val errorDetails = ErrorDetails.ofRepositoryWritable(repositoryWritable)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("repositoryWritable" to Optional.of(repositoryWritable)))
    }

    @Test
    fun ofRepositoryWritableRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofRepositoryWritable(
                BetaRepositoryWritableErrorDetails.builder().addRepository("string").build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCredentialAuthRequired() {
        val credentialAuthRequired = BetaCredentialAuthRequiredErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCredentialAuthRequired(credentialAuthRequired)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("credentialAuthRequired" to Optional.of(credentialAuthRequired)))
    }

    @Test
    fun ofCredentialAuthRequiredRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCredentialAuthRequired(
                BetaCredentialAuthRequiredErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCredentialHostNotAllowed() {
        val credentialHostNotAllowed = BetaCredentialHostNotAllowedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCredentialHostNotAllowed(credentialHostNotAllowed)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("credentialHostNotAllowed" to Optional.of(credentialHostNotAllowed)))
    }

    @Test
    fun ofCredentialHostNotAllowedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCredentialHostNotAllowed(
                BetaCredentialHostNotAllowedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCredentialHostRestricted() {
        val credentialHostRestricted = BetaCredentialHostRestrictedErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCredentialHostRestricted(credentialHostRestricted)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("credentialHostRestricted" to Optional.of(credentialHostRestricted)))
    }

    @Test
    fun ofCredentialHostRestrictedRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCredentialHostRestricted(
                BetaCredentialHostRestrictedErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCredentialLimitExceeded() {
        val credentialLimitExceeded = BetaCredentialLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCredentialLimitExceeded(credentialLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("credentialLimitExceeded" to Optional.of(credentialLimitExceeded)))
    }

    @Test
    fun ofCredentialLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCredentialLimitExceeded(
                BetaCredentialLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCredentialAlreadyExists() {
        val credentialAlreadyExists = BetaCredentialAlreadyExistsErrorDetails.of("credential_id")

        val errorDetails = ErrorDetails.ofCredentialAlreadyExists(credentialAlreadyExists)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("credentialAlreadyExists" to Optional.of(credentialAlreadyExists)))
    }

    @Test
    fun ofCredentialAlreadyExistsRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCredentialAlreadyExists(
                BetaCredentialAlreadyExistsErrorDetails.of("credential_id")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCredentialHostInUse() {
        val credentialHostInUse = BetaCredentialHostInUseErrorDetails.of("credential_id")

        val errorDetails = ErrorDetails.ofCredentialHostInUse(credentialHostInUse)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("credentialHostInUse" to Optional.of(credentialHostInUse)))
    }

    @Test
    fun ofCredentialHostInUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCredentialHostInUse(
                BetaCredentialHostInUseErrorDetails.of("credential_id")
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofCredentialReadOnly() {
        val credentialReadOnly = BetaCredentialReadOnlyErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofCredentialReadOnly(credentialReadOnly)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("credentialReadOnly" to Optional.of(credentialReadOnly)))
    }

    @Test
    fun ofCredentialReadOnlyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofCredentialReadOnly(BetaCredentialReadOnlyErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofClaudeTagCredentialsNotEnabled() {
        val claudeTagCredentialsNotEnabled =
            BetaClaudeTagCredentialsNotEnabledErrorDetails.builder().build()

        val errorDetails =
            ErrorDetails.ofClaudeTagCredentialsNotEnabled(claudeTagCredentialsNotEnabled)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(
                mapOf(
                    "claudeTagCredentialsNotEnabled" to Optional.of(claudeTagCredentialsNotEnabled)
                )
            )
    }

    @Test
    fun ofClaudeTagCredentialsNotEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofClaudeTagCredentialsNotEnabled(
                BetaClaudeTagCredentialsNotEnabledErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofDomainLimitExceeded() {
        val domainLimitExceeded = BetaDomainLimitExceededErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofDomainLimitExceeded(domainLimitExceeded)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("domainLimitExceeded" to Optional.of(domainLimitExceeded)))
    }

    @Test
    fun ofDomainLimitExceededRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofDomainLimitExceeded(
                BetaDomainLimitExceededErrorDetails.builder().build()
            )

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofDomainAlreadyExists() {
        val domainAlreadyExists = BetaDomainAlreadyExistsErrorDetails.of("domain_id")

        val errorDetails = ErrorDetails.ofDomainAlreadyExists(domainAlreadyExists)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("domainAlreadyExists" to Optional.of(domainAlreadyExists)))
    }

    @Test
    fun ofDomainAlreadyExistsRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofDomainAlreadyExists(BetaDomainAlreadyExistsErrorDetails.of("domain_id"))

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun ofDomainReadOnly() {
        val domainReadOnly = BetaDomainReadOnlyErrorDetails.builder().build()

        val errorDetails = ErrorDetails.ofDomainReadOnly(domainReadOnly)

        assertThat(presentVariants(errorDetails))
            .isEqualTo(mapOf("domainReadOnly" to Optional.of(domainReadOnly)))
    }

    @Test
    fun ofDomainReadOnlyRoundtrip() {
        val jsonMapper = jsonMapper()
        val errorDetails =
            ErrorDetails.ofDomainReadOnly(BetaDomainReadOnlyErrorDetails.builder().build())

        val roundtrippedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(errorDetails),
                jacksonTypeRef<ErrorDetails>(),
            )

        assertThat(roundtrippedErrorDetails).isEqualTo(errorDetails)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val errorDetails =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "error_code" to "unknown_variant",
                            "paths" to listOf("string"),
                            "plugin_id" to "plugin_id",
                            "plugin_version_id" to "plugin_version_id",
                            "ip_range" to "ip_range",
                            "slack_channel_id" to "slack_channel_id",
                            "repositories" to listOf("string"),
                            "credential_id" to "credential_id",
                        )
                    ),
                    jacksonTypeRef<ErrorDetails>(),
                )

        val e = assertThrows<AnthropicInvalidDataException> { errorDetails.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(errorDetails.paths().getOrNull()).containsExactly("string")
        assertThat(errorDetails.pluginId()).contains("plugin_id")
        assertThat(errorDetails.pluginVersionId()).contains("plugin_version_id")
        assertThat(errorDetails.ipRange()).contains("ip_range")
        assertThat(errorDetails.slackChannelId()).contains("slack_channel_id")
        assertThat(errorDetails.repositories().getOrNull()).containsExactly("string")
        assertThat(errorDetails.credentialId()).contains("credential_id")

        val mismatchedErrorDetails =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "error_code" to "unknown_variant",
                            "plugin_id" to listOf("invalid"),
                            "plugin_version_id" to listOf("invalid"),
                            "ip_range" to listOf("invalid"),
                            "slack_channel_id" to listOf("invalid"),
                            "credential_id" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<ErrorDetails>(),
                )

        assertThat(mismatchedErrorDetails.pluginId()).isEmpty
        assertThat(mismatchedErrorDetails.pluginVersionId()).isEmpty
        assertThat(mismatchedErrorDetails.ipRange()).isEmpty
        assertThat(mismatchedErrorDetails.slackChannelId()).isEmpty
        assertThat(mismatchedErrorDetails.credentialId()).isEmpty
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val errorDetails = jsonMapper().convertValue(testCase.value, jacksonTypeRef<ErrorDetails>())

        val e = assertThrows<AnthropicInvalidDataException> { errorDetails.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(errorDetails.paths()).isEmpty
        assertThat(errorDetails.pluginId()).isEmpty
        assertThat(errorDetails.pluginVersionId()).isEmpty
        assertThat(errorDetails.ipRange()).isEmpty
        assertThat(errorDetails.slackChannelId()).isEmpty
        assertThat(errorDetails.repositories()).isEmpty
        assertThat(errorDetails.credentialId()).isEmpty
    }

    private fun presentVariants(errorDetails: ErrorDetails): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "availableToolsLimitExceeded" to errorDetails.availableToolsLimitExceeded(),
                "claudeCodeKeyCreatorNotMember" to errorDetails.claudeCodeKeyCreatorNotMember(),
                "claudeCodeVersionTooOld" to errorDetails.claudeCodeVersionTooOld(),
                "cmekKeyDisabled" to errorDetails.cmekKeyDisabled(),
                "cmekKeyNetworkBlocked" to errorDetails.cmekKeyNetworkBlocked(),
                "cmekNotApproved" to errorDetails.cmekNotApproved(),
                "compactionBlockAmbiguous" to errorDetails.compactionBlockAmbiguous(),
                "compactionBlockMisplaced" to errorDetails.compactionBlockMisplaced(),
                "compactionContentMismatch" to errorDetails.compactionContentMismatch(),
                "compactionIncompleteTurn" to errorDetails.compactionIncompleteTurn(),
                "compactionNothingToSummarize" to errorDetails.compactionNothingToSummarize(),
                "compactionSignatureInvalid" to errorDetails.compactionSignatureInvalid(),
                "compactionTooManyToolReferences" to errorDetails.compactionTooManyToolReferences(),
                "compactionToolChangesMismatch" to errorDetails.compactionToolChangesMismatch(),
                "imageDimensionsTooLarge" to errorDetails.imageDimensionsTooLarge(),
                "inferenceGeoRequired" to errorDetails.inferenceGeoRequired(),
                "mediaDownloadFailed" to errorDetails.mediaDownloadFailed(),
                "mediaProcessingFailed" to errorDetails.mediaProcessingFailed(),
                "organizationOnHold" to errorDetails.organizationOnHold(),
                "organizationUrlFetchDisabled" to errorDetails.organizationUrlFetchDisabled(),
                "requestBodyEncodingInvalid" to errorDetails.requestBodyEncodingInvalid(),
                "requestBodyEncodingUnsupported" to errorDetails.requestBodyEncodingUnsupported(),
                "requestJsonValuesLimitExceeded" to errorDetails.requestJsonValuesLimitExceeded(),
                "threadAlreadyContinued" to errorDetails.threadAlreadyContinued(),
                "threadContinueInFlight" to errorDetails.threadContinueInFlight(),
                "threadFingerprintMismatch" to errorDetails.threadFingerprintMismatch(),
                "threadUnsupportedRequest" to errorDetails.threadUnsupportedRequest(),
                "toolNameConflict" to errorDetails.toolNameConflict(),
                "toolReferenceUnresolved" to errorDetails.toolReferenceUnresolved(),
                "userProfileRequired" to errorDetails.userProfileRequired(),
                "linkedOrganizationBillingUnavailable" to
                    errorDetails.linkedOrganizationBillingUnavailable(),
                "linkedOrganizationSpendLimitReached" to
                    errorDetails.linkedOrganizationSpendLimitReached(),
                "linkedBillingRequired" to errorDetails.linkedBillingRequired(),
                "organizationMediaUrlsDisabled" to errorDetails.organizationMediaUrlsDisabled(),
                "userProfileBillingNotAuthorized" to errorDetails.userProfileBillingNotAuthorized(),
                "userProfileNotBillable" to errorDetails.userProfileNotBillable(),
                "threadNotFound" to errorDetails.threadNotFound(),
                "skillReadBlockedUndecryptable" to errorDetails.skillReadBlockedUndecryptable(),
                "requestBodyTooLargeAfterDecoding" to
                    errorDetails.requestBodyTooLargeAfterDecoding(),
                "contractSpendLimitReached" to errorDetails.contractSpendLimitReached(),
                "enforcedSpendLimitReached" to errorDetails.enforcedSpendLimitReached(),
                "rampLimitExceeded" to errorDetails.rampLimitExceeded(),
                "schemaCompilationRateLimitExceeded" to
                    errorDetails.schemaCompilationRateLimitExceeded(),
                "cmekKeyUnreachable" to errorDetails.cmekKeyUnreachable(),
                "storageNotReady" to errorDetails.storageNotReady(),
                "compactionUnavailable" to errorDetails.compactionUnavailable(),
                "documentTextLimitExceeded" to errorDetails.documentTextLimitExceeded(),
                "workspaceHumanReviewDisabled" to errorDetails.workspaceHumanReviewDisabled(),
                "storageQuotaExceeded" to errorDetails.storageQuotaExceeded(),
                "fileNotDownloadable" to errorDetails.fileNotDownloadable(),
                "fileExpired" to errorDetails.fileExpired(),
                "cmekContextUnavailable" to errorDetails.cmekContextUnavailable(),
                "orgApiKeyLimitExceeded" to errorDetails.orgApiKeyLimitExceeded(),
                "workspaceApiKeyLimitExceeded" to errorDetails.workspaceApiKeyLimitExceeded(),
                "apiKeyRequesterUnconfirmed" to errorDetails.apiKeyRequesterUnconfirmed(),
                "sandboxEgressRestricted" to errorDetails.sandboxEgressRestricted(),
                "userProfileNotFound" to errorDetails.userProfileNotFound(),
                "externalKeyInWorkspacePolicy" to errorDetails.externalKeyInWorkspacePolicy(),
                "alreadyMember" to errorDetails.alreadyMember(),
                "cannotInviteEmailsWithUnverifiedDomains" to
                    errorDetails.cannotInviteEmailsWithUnverifiedDomains(),
                "emailDomainNotAllowed" to errorDetails.emailDomainNotAllowed(),
                "inviteAlreadyExists" to errorDetails.inviteAlreadyExists(),
                "orgMemberLimitExceeded" to errorDetails.orgMemberLimitExceeded(),
                "rbacGroupGrantsOwnerAccess" to errorDetails.rbacGroupGrantsOwnerAccess(),
                "rbacGroupOwnerAccessUnconfirmed" to errorDetails.rbacGroupOwnerAccessUnconfirmed(),
                "cannotRemoveLastMember" to errorDetails.cannotRemoveLastMember(),
                "concurrentMembershipChange" to errorDetails.concurrentMembershipChange(),
                "externalKeyValidationFailed" to errorDetails.externalKeyValidationFailed(),
                "externalKeyValidationTimedOut" to errorDetails.externalKeyValidationTimedOut(),
                "keyProfileMismatch" to errorDetails.keyProfileMismatch(),
                "workspacePolicyViolation" to errorDetails.workspacePolicyViolation(),
                "externalKeyChanged" to errorDetails.externalKeyChanged(),
                "workspaceCreatedIncomplete" to errorDetails.workspaceCreatedIncomplete(),
                "baaConfirmationRequired" to errorDetails.baaConfirmationRequired(),
                "storageProfileMismatch" to errorDetails.storageProfileMismatch(),
                "userProfileCleared" to errorDetails.userProfileCleared(),
                "changeOutcomeUnknown" to errorDetails.changeOutcomeUnknown(),
                "storageAttachedDuringArchive" to errorDetails.storageAttachedDuringArchive(),
                "workspaceMemberLimitExceeded" to errorDetails.workspaceMemberLimitExceeded(),
                "complianceApiInUse" to errorDetails.complianceApiInUse(),
                "organizationTypeNotSupported" to errorDetails.organizationTypeNotSupported(),
                "parentOrganizationRequired" to errorDetails.parentOrganizationRequired(),
                "rbacRoleNotFound" to errorDetails.rbacRoleNotFound(),
                "unsupportedCharset" to errorDetails.unsupportedCharset(),
                "pluginNameTaken" to errorDetails.pluginNameTaken(),
                "skillNameTaken" to errorDetails.skillNameTaken(),
                "registrationPending" to errorDetails.registrationPending(),
                "scanFailed" to errorDetails.scanFailed(),
                "scanPending" to errorDetails.scanPending(),
                "mcpServerNameInvalid" to errorDetails.mcpServerNameInvalid(),
                "resumptionRequestChanged" to errorDetails.resumptionRequestChanged(),
                "resumptionTokenInvalid" to errorDetails.resumptionTokenInvalid(),
                "resumptionTokenRequired" to errorDetails.resumptionTokenRequired(),
                "resumptionTokenUnusable" to errorDetails.resumptionTokenUnusable(),
                "organizationMcpServersDisabled" to errorDetails.organizationMcpServersDisabled(),
                "resumptionTokenCheckUnavailable" to errorDetails.resumptionTokenCheckUnavailable(),
                "environmentCreateDisabled" to errorDetails.environmentCreateDisabled(),
                "environmentArchived" to errorDetails.environmentArchived(),
                "invalidConfigTypeChange" to errorDetails.invalidConfigTypeChange(),
                "environmentUpdateDisabled" to errorDetails.environmentUpdateDisabled(),
                "heartbeatPreconditionFailed" to errorDetails.heartbeatPreconditionFailed(),
                "invalidMetadata" to errorDetails.invalidMetadata(),
                "authorizationCheckUnavailable" to errorDetails.authorizationCheckUnavailable(),
                "eligibilityListNotFound" to errorDetails.eligibilityListNotFound(),
                "eligibilityListFileRetired" to errorDetails.eligibilityListFileRetired(),
                "grantRequired" to errorDetails.grantRequired(),
                "organizationNotEligible" to errorDetails.organizationNotEligible(),
                "providerNotAllowed" to errorDetails.providerNotAllowed(),
                "unsupportedRegion" to errorDetails.unsupportedRegion(),
                "storageAlreadyRegistered" to errorDetails.storageAlreadyRegistered(),
                "invalidStorageArn" to errorDetails.invalidStorageArn(),
                "externalStorageInUse" to errorDetails.externalStorageInUse(),
                "externalStorageInWorkspacePolicy" to
                    errorDetails.externalStorageInWorkspacePolicy(),
                "storageVerificationFailed" to errorDetails.storageVerificationFailed(),
                "externalKeyNotFound" to errorDetails.externalKeyNotFound(),
                "externalKeyProviderMismatch" to errorDetails.externalKeyProviderMismatch(),
                "gcpProjectNotVerified" to errorDetails.gcpProjectNotVerified(),
                "regionNotSupported" to errorDetails.regionNotSupported(),
                "storageNotApproved" to errorDetails.storageNotApproved(),
                "gcpProjectControlledByAnotherOrganization" to
                    errorDetails.gcpProjectControlledByAnotherOrganization(),
                "storageInUse" to errorDetails.storageInUse(),
                "cannotSignOutPrimaryOwner" to errorDetails.cannotSignOutPrimaryOwner(),
                "cannotSignOutSelf" to errorDetails.cannotSignOutSelf(),
                "organizationNotEnrolledInBeta" to errorDetails.organizationNotEnrolledInBeta(),
                "cannotSignOutManagedMember" to errorDetails.cannotSignOutManagedMember(),
                "cannotSignOutMembershipAdmin" to errorDetails.cannotSignOutMembershipAdmin(),
                "cannotSignOutOwner" to errorDetails.cannotSignOutOwner(),
                "cannotSignOutPrivilegedMember" to errorDetails.cannotSignOutPrivilegedMember(),
                "approvalRequired" to errorDetails.approvalRequired(),
                "externalStorageNotAvailable" to errorDetails.externalStorageNotAvailable(),
                "humanReviewNotAvailable" to errorDetails.humanReviewNotAvailable(),
                "humanReviewOnWithExternalStorage" to
                    errorDetails.humanReviewOnWithExternalStorage(),
                "storageCapacityReached" to errorDetails.storageCapacityReached(),
                "storageNotAttachable" to errorDetails.storageNotAttachable(),
                "transcriptsStorageRequired" to errorDetails.transcriptsStorageRequired(),
                "storageAttachLimitReached" to errorDetails.storageAttachLimitReached(),
                "storageProfileStillRequired" to errorDetails.storageProfileStillRequired(),
                "storageChangedConcurrently" to errorDetails.storageChangedConcurrently(),
                "workspaceChangedConcurrently" to errorDetails.workspaceChangedConcurrently(),
                "ipNotInAllowedRange" to errorDetails.ipNotInAllowedRange(),
                "ipAllowlistCannotRemoveLastRange" to
                    errorDetails.ipAllowlistCannotRemoveLastRange(),
                "ipAllowlistDuplicateRange" to errorDetails.ipAllowlistDuplicateRange(),
                "ipAllowlistRangeTooBroad" to errorDetails.ipAllowlistRangeTooBroad(),
                "ipAllowlistTooManyChanges" to errorDetails.ipAllowlistTooManyChanges(),
                "ipAllowlistTooManyRanges" to errorDetails.ipAllowlistTooManyRanges(),
                "ipAllowlistWouldLockOut" to errorDetails.ipAllowlistWouldLockOut(),
                "ipAllowlistChangesDisabled" to errorDetails.ipAllowlistChangesDisabled(),
                "ipAllowlistBusy" to errorDetails.ipAllowlistBusy(),
                "ipAllowlistVersionMismatch" to errorDetails.ipAllowlistVersionMismatch(),
                "reportPageTooLarge" to errorDetails.reportPageTooLarge(),
                "tooManyReportGroups" to errorDetails.tooManyReportGroups(),
                "spendLimitsAdminApiWritesNotEnabled" to
                    errorDetails.spendLimitsAdminApiWritesNotEnabled(),
                "tooManyConnectors" to errorDetails.tooManyConnectors(),
                "tooManyConnectorRequests" to errorDetails.tooManyConnectorRequests(),
                "connectorPreviouslyRemoved" to errorDetails.connectorPreviouslyRemoved(),
                "connectorRequestDenied" to errorDetails.connectorRequestDenied(),
                "connectorRequiresSetup" to errorDetails.connectorRequiresSetup(),
                "connectorUnavailable" to errorDetails.connectorUnavailable(),
                "legalAttestationRequired" to errorDetails.legalAttestationRequired(),
                "blockNotRemoved" to errorDetails.blockNotRemoved(),
                "connectorRequestApproved" to errorDetails.connectorRequestApproved(),
                "blockNotRecorded" to errorDetails.blockNotRecorded(),
                "tagKeyNotList" to errorDetails.tagKeyNotList(),
                "invalidTagValue" to errorDetails.invalidTagValue(),
                "tagKeyArchived" to errorDetails.tagKeyArchived(),
                "tooManyListedTagValues" to errorDetails.tooManyListedTagValues(),
                "tagValueArchived" to errorDetails.tagValueArchived(),
                "tagValueNotOnList" to errorDetails.tagValueNotOnList(),
                "tooManyUnlistedTagValues" to errorDetails.tooManyUnlistedTagValues(),
                "unknownTagKey" to errorDetails.unknownTagKey(),
                "requestBodyTimeout" to errorDetails.requestBodyTimeout(),
                "settingsDocumentLimitExceeded" to errorDetails.settingsDocumentLimitExceeded(),
                "settingsHistoryLimitExceeded" to errorDetails.settingsHistoryLimitExceeded(),
                "cmekFeatureUnsupported" to errorDetails.cmekFeatureUnsupported(),
                "rbacGroupManagedSettingsNotFound" to
                    errorDetails.rbacGroupManagedSettingsNotFound(),
                "rbacGroupOrderLimitExceeded" to errorDetails.rbacGroupOrderLimitExceeded(),
                "rbacGroupNotFound" to errorDetails.rbacGroupNotFound(),
                "slackChannelSetUpSettingsRefused" to
                    errorDetails.slackChannelSetUpSettingsRefused(),
                "apiKeyScopeMissing" to errorDetails.apiKeyScopeMissing(),
                "claudeTagWritesNotEnabled" to errorDetails.claudeTagWritesNotEnabled(),
                "complianceConfigurationRestricted" to
                    errorDetails.complianceConfigurationRestricted(),
                "organizationLevelScopedApiKeyRequired" to
                    errorDetails.organizationLevelScopedApiKeyRequired(),
                "environmentNotFound" to errorDetails.environmentNotFound(),
                "slackChannelSetUpEnvironmentNotFound" to
                    errorDetails.slackChannelSetUpEnvironmentNotFound(),
                "slackChannelSetUpSettingsConflict" to
                    errorDetails.slackChannelSetUpSettingsConflict(),
                "bundleLimitExceeded" to errorDetails.bundleLimitExceeded(),
                "cmekNotRuledOut" to errorDetails.cmekNotRuledOut(),
                "cmekOperationUnsupported" to errorDetails.cmekOperationUnsupported(),
                "remoteSessionsNotEnabled" to errorDetails.remoteSessionsNotEnabled(),
                "bundleAttachmentNotSupported" to errorDetails.bundleAttachmentNotSupported(),
                "bundleOnCall" to errorDetails.bundleOnCall(),
                "pluginLimitExceeded" to errorDetails.pluginLimitExceeded(),
                "pluginNotAvailable" to errorDetails.pluginNotAvailable(),
                "repositoryLimitExceeded" to errorDetails.repositoryLimitExceeded(),
                "repositoryNotAvailable" to errorDetails.repositoryNotAvailable(),
                "repositoryReadOnly" to errorDetails.repositoryReadOnly(),
                "repositoryRenamed" to errorDetails.repositoryRenamed(),
                "repositoryWritable" to errorDetails.repositoryWritable(),
                "credentialAuthRequired" to errorDetails.credentialAuthRequired(),
                "credentialHostNotAllowed" to errorDetails.credentialHostNotAllowed(),
                "credentialHostRestricted" to errorDetails.credentialHostRestricted(),
                "credentialLimitExceeded" to errorDetails.credentialLimitExceeded(),
                "credentialAlreadyExists" to errorDetails.credentialAlreadyExists(),
                "credentialHostInUse" to errorDetails.credentialHostInUse(),
                "credentialReadOnly" to errorDetails.credentialReadOnly(),
                "claudeTagCredentialsNotEnabled" to errorDetails.claudeTagCredentialsNotEnabled(),
                "domainLimitExceeded" to errorDetails.domainLimitExceeded(),
                "domainAlreadyExists" to errorDetails.domainAlreadyExists(),
                "domainReadOnly" to errorDetails.domainReadOnly(),
            )
            .filterValues { it.isPresent }
}

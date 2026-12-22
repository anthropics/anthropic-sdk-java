package com.anthropic.models

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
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

@JsonDeserialize(using = ErrorDetails.Deserializer::class)
@JsonSerialize(using = ErrorDetails.Serializer::class)
class ErrorDetails
private constructor(
    private val availableToolsLimitExceeded: AvailableToolsLimitExceededErrorDetails? = null,
    private val claudeCodeKeyCreatorNotMember: ClaudeCodeKeyCreatorNotMemberErrorDetails? = null,
    private val claudeCodeVersionTooOld: ClaudeCodeVersionTooOldErrorDetails? = null,
    private val cmekKeyDisabled: CmekKeyDisabledErrorDetails? = null,
    private val cmekKeyNetworkBlocked: CmekKeyNetworkBlockedErrorDetails? = null,
    private val cmekNotApproved: CmekNotApprovedErrorDetails? = null,
    private val compactionBlockAmbiguous: CompactionBlockAmbiguousErrorDetails? = null,
    private val compactionBlockMisplaced: CompactionBlockMisplacedErrorDetails? = null,
    private val compactionContentMismatch: CompactionContentMismatchErrorDetails? = null,
    private val compactionIncompleteTurn: CompactionIncompleteTurnErrorDetails? = null,
    private val compactionNothingToSummarize: CompactionNothingToSummarizeErrorDetails? = null,
    private val compactionSignatureInvalid: CompactionSignatureInvalidErrorDetails? = null,
    private val compactionTooManyToolReferences: CompactionTooManyToolReferencesErrorDetails? =
        null,
    private val compactionToolChangesMismatch: CompactionToolChangesMismatchErrorDetails? = null,
    private val imageDimensionsTooLarge: ImageDimensionsTooLargeErrorDetails? = null,
    private val inferenceGeoRequired: InferenceGeoRequiredErrorDetails? = null,
    private val mediaDownloadFailed: MediaDownloadFailedErrorDetails? = null,
    private val mediaProcessingFailed: MediaProcessingFailedErrorDetails? = null,
    private val organizationOnHold: OrganizationOnHoldErrorDetails? = null,
    private val organizationUrlFetchDisabled: OrganizationUrlFetchDisabledErrorDetails? = null,
    private val requestBodyEncodingInvalid: RequestBodyEncodingInvalidErrorDetails? = null,
    private val requestBodyEncodingUnsupported: RequestBodyEncodingUnsupportedErrorDetails? = null,
    private val requestJsonValuesLimitExceeded: RequestJsonValuesLimitExceededErrorDetails? = null,
    private val threadAlreadyContinued: ThreadAlreadyContinuedErrorDetails? = null,
    private val threadContinueInFlight: ThreadContinueInFlightErrorDetails? = null,
    private val threadFingerprintMismatch: ThreadFingerprintMismatchErrorDetails? = null,
    private val threadUnsupportedRequest: ThreadUnsupportedRequestErrorDetails? = null,
    private val toolNameConflict: ToolNameConflictErrorDetails? = null,
    private val toolReferenceUnresolved: ToolReferenceUnresolvedErrorDetails? = null,
    private val userProfileRequired: UserProfileRequiredErrorDetails? = null,
    private val linkedOrganizationBillingUnavailable:
        LinkedOrganizationBillingUnavailableErrorDetails? =
        null,
    private val linkedOrganizationSpendLimitReached:
        LinkedOrganizationSpendLimitReachedErrorDetails? =
        null,
    private val linkedBillingRequired: LinkedBillingRequiredErrorDetails? = null,
    private val organizationMediaUrlsDisabled: OrganizationMediaUrlsDisabledErrorDetails? = null,
    private val userProfileBillingNotAuthorized: UserProfileBillingNotAuthorizedErrorDetails? =
        null,
    private val userProfileNotBillable: UserProfileNotBillableErrorDetails? = null,
    private val threadNotFound: ThreadNotFoundErrorDetails? = null,
    private val skillReadBlockedUndecryptable: SkillReadBlockedUndecryptableErrorDetails? = null,
    private val requestBodyTooLargeAfterDecoding: RequestBodyTooLargeAfterDecodingErrorDetails? =
        null,
    private val contractSpendLimitReached: ContractSpendLimitReachedErrorDetails? = null,
    private val enforcedSpendLimitReached: EnforcedSpendLimitReachedErrorDetails? = null,
    private val rampLimitExceeded: RampLimitExceededErrorDetails? = null,
    private val schemaCompilationRateLimitExceeded:
        SchemaCompilationRateLimitExceededErrorDetails? =
        null,
    private val cmekKeyUnreachable: CmekKeyUnreachableErrorDetails? = null,
    private val storageNotReady: StorageNotReadyErrorDetails? = null,
    private val compactionUnavailable: CompactionUnavailableErrorDetails? = null,
    private val documentTextLimitExceeded: DocumentTextLimitExceededErrorDetails? = null,
    private val workspaceHumanReviewDisabled: WorkspaceHumanReviewDisabledErrorDetails? = null,
    private val storageQuotaExceeded: StorageQuotaExceededErrorDetails? = null,
    private val fileNotDownloadable: FileNotDownloadableErrorDetails? = null,
    private val fileExpired: FileExpiredErrorDetails? = null,
    private val cmekContextUnavailable: CmekContextUnavailableErrorDetails? = null,
    private val orgApiKeyLimitExceeded: OrgApiKeyLimitExceededErrorDetails? = null,
    private val workspaceApiKeyLimitExceeded: WorkspaceApiKeyLimitExceededErrorDetails? = null,
    private val apiKeyRequesterUnconfirmed: ApiKeyRequesterUnconfirmedErrorDetails? = null,
    private val sandboxEgressRestricted: SandboxEgressRestrictedErrorDetails? = null,
    private val userProfileNotFound: UserProfileNotFoundErrorDetails? = null,
    private val externalKeyInWorkspacePolicy: ExternalKeyInWorkspacePolicyErrorDetails? = null,
    private val alreadyMember: AlreadyMemberErrorDetails? = null,
    private val cannotInviteEmailsWithUnverifiedDomains:
        CannotInviteEmailsWithUnverifiedDomainsErrorDetails? =
        null,
    private val emailDomainNotAllowed: EmailDomainNotAllowedErrorDetails? = null,
    private val inviteAlreadyExists: InviteAlreadyExistsErrorDetails? = null,
    private val orgMemberLimitExceeded: OrgMemberLimitExceededErrorDetails? = null,
    private val rbacGroupGrantsOwnerAccess: RbacGroupGrantsOwnerAccessErrorDetails? = null,
    private val rbacGroupOwnerAccessUnconfirmed: RbacGroupOwnerAccessUnconfirmedErrorDetails? =
        null,
    private val cannotRemoveLastMember: CannotRemoveLastMemberErrorDetails? = null,
    private val concurrentMembershipChange: ConcurrentMembershipChangeErrorDetails? = null,
    private val externalKeyValidationFailed: ExternalKeyValidationFailedErrorDetails? = null,
    private val externalKeyValidationTimedOut: ExternalKeyValidationTimedOutErrorDetails? = null,
    private val keyProfileMismatch: KeyProfileMismatchErrorDetails? = null,
    private val workspacePolicyViolation: WorkspacePolicyViolationErrorDetails? = null,
    private val externalKeyChanged: ExternalKeyChangedErrorDetails? = null,
    private val workspaceCreatedIncomplete: WorkspaceCreatedIncompleteErrorDetails? = null,
    private val baaConfirmationRequired: BaaConfirmationRequiredErrorDetails? = null,
    private val storageProfileMismatch: StorageProfileMismatchErrorDetails? = null,
    private val userProfileCleared: UserProfileClearedErrorDetails? = null,
    private val changeOutcomeUnknown: ChangeOutcomeUnknownErrorDetails? = null,
    private val storageAttachedDuringArchive: StorageAttachedDuringArchiveErrorDetails? = null,
    private val workspaceMemberLimitExceeded: WorkspaceMemberLimitExceededErrorDetails? = null,
    private val complianceApiInUse: ComplianceApiInUseErrorDetails? = null,
    private val organizationTypeNotSupported: OrganizationTypeNotSupportedErrorDetails? = null,
    private val parentOrganizationRequired: ParentOrganizationRequiredErrorDetails? = null,
    private val rbacRoleNotFound: RbacRoleNotFoundErrorDetails? = null,
    private val unsupportedCharset: UnsupportedCharsetErrorDetails? = null,
    private val pluginNameTaken: PluginNameTakenErrorDetails? = null,
    private val skillNameTaken: SkillNameTakenErrorDetails? = null,
    private val registrationPending: RegistrationPendingErrorDetails? = null,
    private val scanFailed: ScanFailedErrorDetails? = null,
    private val scanPending: ScanPendingErrorDetails? = null,
    private val mcpServerNameInvalid: BetaMcpServerNameInvalidErrorDetails? = null,
    private val resumptionRequestChanged: BetaResumptionRequestChangedErrorDetails? = null,
    private val resumptionTokenInvalid: BetaResumptionTokenInvalidErrorDetails? = null,
    private val resumptionTokenRequired: BetaResumptionTokenRequiredErrorDetails? = null,
    private val resumptionTokenUnusable: BetaResumptionTokenUnusableErrorDetails? = null,
    private val organizationMcpServersDisabled: BetaOrganizationMcpServersDisabledErrorDetails? =
        null,
    private val resumptionTokenCheckUnavailable: BetaResumptionTokenCheckUnavailableErrorDetails? =
        null,
    private val environmentCreateDisabled: BetaEnvironmentCreateDisabledErrorDetails? = null,
    private val environmentArchived: BetaEnvironmentArchivedErrorDetails? = null,
    private val invalidConfigTypeChange: BetaInvalidConfigTypeChangeErrorDetails? = null,
    private val environmentUpdateDisabled: BetaEnvironmentUpdateDisabledErrorDetails? = null,
    private val heartbeatPreconditionFailed: BetaHeartbeatPreconditionFailedErrorDetails? = null,
    private val invalidMetadata: BetaInvalidMetadataErrorDetails? = null,
    private val authorizationCheckUnavailable: BetaAuthorizationCheckUnavailableErrorDetails? =
        null,
    private val eligibilityListNotFound: BetaEligibilityListNotFoundErrorDetails? = null,
    private val eligibilityListFileRetired: BetaEligibilityListFileRetiredErrorDetails? = null,
    private val grantRequired: BetaGrantRequiredErrorDetails? = null,
    private val organizationNotEligible: BetaOrganizationNotEligibleErrorDetails? = null,
    private val providerNotAllowed: BetaProviderNotAllowedErrorDetails? = null,
    private val unsupportedRegion: BetaUnsupportedRegionErrorDetails? = null,
    private val storageAlreadyRegistered: BetaStorageAlreadyRegisteredErrorDetails? = null,
    private val invalidStorageArn: BetaInvalidStorageArnErrorDetails? = null,
    private val externalStorageInUse: BetaExternalStorageInUseErrorDetails? = null,
    private val externalStorageInWorkspacePolicy:
        BetaExternalStorageInWorkspacePolicyErrorDetails? =
        null,
    private val storageVerificationFailed: BetaStorageVerificationFailedErrorDetails? = null,
    private val externalKeyNotFound: BetaExternalKeyNotFoundErrorDetails? = null,
    private val externalKeyProviderMismatch: BetaExternalKeyProviderMismatchErrorDetails? = null,
    private val gcpProjectNotVerified: BetaGcpProjectNotVerifiedErrorDetails? = null,
    private val regionNotSupported: BetaRegionNotSupportedErrorDetails? = null,
    private val storageNotApproved: BetaStorageNotApprovedErrorDetails? = null,
    private val gcpProjectControlledByAnotherOrganization:
        BetaGcpProjectControlledByAnotherOrganizationErrorDetails? =
        null,
    private val storageInUse: BetaStorageInUseErrorDetails? = null,
    private val cannotSignOutPrimaryOwner: BetaCannotSignOutPrimaryOwnerErrorDetails? = null,
    private val cannotSignOutSelf: BetaCannotSignOutSelfErrorDetails? = null,
    private val organizationNotEnrolledInBeta: BetaOrganizationNotEnrolledInBetaErrorDetails? =
        null,
    private val cannotSignOutManagedMember: BetaCannotSignOutManagedMemberErrorDetails? = null,
    private val cannotSignOutMembershipAdmin: BetaCannotSignOutMembershipAdminErrorDetails? = null,
    private val cannotSignOutOwner: BetaCannotSignOutOwnerErrorDetails? = null,
    private val cannotSignOutPrivilegedMember: BetaCannotSignOutPrivilegedMemberErrorDetails? =
        null,
    private val approvalRequired: BetaApprovalRequiredErrorDetails? = null,
    private val externalStorageNotAvailable: BetaExternalStorageNotAvailableErrorDetails? = null,
    private val humanReviewNotAvailable: BetaHumanReviewNotAvailableErrorDetails? = null,
    private val humanReviewOnWithExternalStorage:
        BetaHumanReviewOnWithExternalStorageErrorDetails? =
        null,
    private val storageCapacityReached: BetaStorageCapacityReachedErrorDetails? = null,
    private val storageNotAttachable: BetaStorageNotAttachableErrorDetails? = null,
    private val transcriptsStorageRequired: BetaTranscriptsStorageRequiredErrorDetails? = null,
    private val storageAttachLimitReached: BetaStorageAttachLimitReachedErrorDetails? = null,
    private val storageProfileStillRequired: BetaStorageProfileStillRequiredErrorDetails? = null,
    private val storageChangedConcurrently: BetaStorageChangedConcurrentlyErrorDetails? = null,
    private val workspaceChangedConcurrently: BetaWorkspaceChangedConcurrentlyErrorDetails? = null,
    private val ipNotInAllowedRange: BetaIpNotInAllowedRangeErrorDetails? = null,
    private val ipAllowlistCannotRemoveLastRange:
        BetaIpAllowlistCannotRemoveLastRangeErrorDetails? =
        null,
    private val ipAllowlistDuplicateRange: BetaIpAllowlistDuplicateRangeErrorDetails? = null,
    private val ipAllowlistRangeTooBroad: BetaIpAllowlistRangeTooBroadErrorDetails? = null,
    private val ipAllowlistTooManyChanges: BetaIpAllowlistTooManyChangesErrorDetails? = null,
    private val ipAllowlistTooManyRanges: BetaIpAllowlistTooManyRangesErrorDetails? = null,
    private val ipAllowlistWouldLockOut: BetaIpAllowlistWouldLockOutErrorDetails? = null,
    private val ipAllowlistChangesDisabled: BetaIpAllowlistChangesDisabledErrorDetails? = null,
    private val ipAllowlistBusy: BetaIpAllowlistBusyErrorDetails? = null,
    private val ipAllowlistVersionMismatch: BetaIpAllowlistVersionMismatchErrorDetails? = null,
    private val reportPageTooLarge: BetaReportPageTooLargeErrorDetails? = null,
    private val tooManyReportGroups: BetaTooManyReportGroupsErrorDetails? = null,
    private val spendLimitsAdminApiWritesNotEnabled:
        BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails? =
        null,
    private val tooManyConnectors: BetaTooManyConnectorsErrorDetails? = null,
    private val tooManyConnectorRequests: BetaTooManyConnectorRequestsErrorDetails? = null,
    private val connectorPreviouslyRemoved: BetaConnectorPreviouslyRemovedErrorDetails? = null,
    private val connectorRequestDenied: BetaConnectorRequestDeniedErrorDetails? = null,
    private val connectorRequiresSetup: BetaConnectorRequiresSetupErrorDetails? = null,
    private val connectorUnavailable: BetaConnectorUnavailableErrorDetails? = null,
    private val legalAttestationRequired: BetaLegalAttestationRequiredErrorDetails? = null,
    private val blockNotRemoved: BetaBlockNotRemovedErrorDetails? = null,
    private val connectorRequestApproved: BetaConnectorRequestApprovedErrorDetails? = null,
    private val blockNotRecorded: BetaBlockNotRecordedErrorDetails? = null,
    private val tagKeyNotList: BetaTagKeyNotListErrorDetails? = null,
    private val invalidTagValue: BetaInvalidTagValueErrorDetails? = null,
    private val tagKeyArchived: BetaTagKeyArchivedErrorDetails? = null,
    private val tooManyListedTagValues: BetaTooManyListedTagValuesErrorDetails? = null,
    private val tagValueArchived: BetaTagValueArchivedErrorDetails? = null,
    private val tagValueNotOnList: BetaTagValueNotOnListErrorDetails? = null,
    private val tooManyUnlistedTagValues: BetaTooManyUnlistedTagValuesErrorDetails? = null,
    private val unknownTagKey: BetaUnknownTagKeyErrorDetails? = null,
    private val requestBodyTimeout: BetaRequestBodyTimeoutErrorDetails? = null,
    private val settingsDocumentLimitExceeded: BetaSettingsDocumentLimitExceededErrorDetails? =
        null,
    private val settingsHistoryLimitExceeded: BetaSettingsHistoryLimitExceededErrorDetails? = null,
    private val cmekFeatureUnsupported: BetaCmekFeatureUnsupportedErrorDetails? = null,
    private val rbacGroupManagedSettingsNotFound:
        BetaRbacGroupManagedSettingsNotFoundErrorDetails? =
        null,
    private val rbacGroupOrderLimitExceeded: BetaRbacGroupOrderLimitExceededErrorDetails? = null,
    private val rbacGroupNotFound: BetaRbacGroupNotFoundErrorDetails? = null,
    private val slackChannelSetUpSettingsRefused:
        BetaSlackChannelSetUpSettingsRefusedErrorDetails? =
        null,
    private val apiKeyScopeMissing: BetaApiKeyScopeMissingErrorDetails? = null,
    private val claudeTagWritesNotEnabled: BetaClaudeTagWritesNotEnabledErrorDetails? = null,
    private val complianceConfigurationRestricted:
        BetaComplianceConfigurationRestrictedErrorDetails? =
        null,
    private val organizationLevelScopedApiKeyRequired:
        BetaOrganizationLevelScopedApiKeyRequiredErrorDetails? =
        null,
    private val environmentNotFound: BetaEnvironmentNotFoundErrorDetails? = null,
    private val slackChannelSetUpEnvironmentNotFound:
        BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails? =
        null,
    private val slackChannelSetUpSettingsConflict:
        BetaSlackChannelSetUpSettingsConflictErrorDetails? =
        null,
    private val bundleLimitExceeded: BetaBundleLimitExceededErrorDetails? = null,
    private val cmekNotRuledOut: BetaCmekNotRuledOutErrorDetails? = null,
    private val cmekOperationUnsupported: BetaCmekOperationUnsupportedErrorDetails? = null,
    private val remoteSessionsNotEnabled: BetaRemoteSessionsNotEnabledErrorDetails? = null,
    private val bundleAttachmentNotSupported: BetaBundleAttachmentNotSupportedErrorDetails? = null,
    private val bundleOnCall: BetaBundleOnCallErrorDetails? = null,
    private val pluginLimitExceeded: BetaPluginLimitExceededErrorDetails? = null,
    private val pluginNotAvailable: BetaPluginNotAvailableErrorDetails? = null,
    private val repositoryLimitExceeded: BetaRepositoryLimitExceededErrorDetails? = null,
    private val repositoryNotAvailable: BetaRepositoryNotAvailableErrorDetails? = null,
    private val repositoryReadOnly: BetaRepositoryReadOnlyErrorDetails? = null,
    private val repositoryRenamed: BetaRepositoryRenamedErrorDetails? = null,
    private val repositoryWritable: BetaRepositoryWritableErrorDetails? = null,
    private val credentialAuthRequired: BetaCredentialAuthRequiredErrorDetails? = null,
    private val credentialHostNotAllowed: BetaCredentialHostNotAllowedErrorDetails? = null,
    private val credentialHostRestricted: BetaCredentialHostRestrictedErrorDetails? = null,
    private val credentialLimitExceeded: BetaCredentialLimitExceededErrorDetails? = null,
    private val credentialAlreadyExists: BetaCredentialAlreadyExistsErrorDetails? = null,
    private val credentialHostInUse: BetaCredentialHostInUseErrorDetails? = null,
    private val credentialReadOnly: BetaCredentialReadOnlyErrorDetails? = null,
    private val claudeTagCredentialsNotEnabled: BetaClaudeTagCredentialsNotEnabledErrorDetails? =
        null,
    private val domainLimitExceeded: BetaDomainLimitExceededErrorDetails? = null,
    private val domainAlreadyExists: BetaDomainAlreadyExistsErrorDetails? = null,
    private val domainReadOnly: BetaDomainReadOnlyErrorDetails? = null,
    private val _json: JsonValue? = null,
) {

    fun errorCode(): ErrorCode =
        when {
            availableToolsLimitExceeded != null -> ErrorCode.AVAILABLE_TOOLS_LIMIT_EXCEEDED
            claudeCodeKeyCreatorNotMember != null -> ErrorCode.CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER
            claudeCodeVersionTooOld != null -> ErrorCode.CLAUDE_CODE_VERSION_TOO_OLD
            cmekKeyDisabled != null -> ErrorCode.CMEK_KEY_DISABLED
            cmekKeyNetworkBlocked != null -> ErrorCode.CMEK_KEY_NETWORK_BLOCKED
            cmekNotApproved != null -> ErrorCode.CMEK_NOT_APPROVED
            compactionBlockAmbiguous != null -> ErrorCode.COMPACTION_BLOCK_AMBIGUOUS
            compactionBlockMisplaced != null -> ErrorCode.COMPACTION_BLOCK_MISPLACED
            compactionContentMismatch != null -> ErrorCode.COMPACTION_CONTENT_MISMATCH
            compactionIncompleteTurn != null -> ErrorCode.COMPACTION_INCOMPLETE_TURN
            compactionNothingToSummarize != null -> ErrorCode.COMPACTION_NOTHING_TO_SUMMARIZE
            compactionSignatureInvalid != null -> ErrorCode.COMPACTION_SIGNATURE_INVALID
            compactionTooManyToolReferences != null -> ErrorCode.COMPACTION_TOO_MANY_TOOL_REFERENCES
            compactionToolChangesMismatch != null -> ErrorCode.COMPACTION_TOOL_CHANGES_MISMATCH
            imageDimensionsTooLarge != null -> ErrorCode.IMAGE_DIMENSIONS_TOO_LARGE
            inferenceGeoRequired != null -> ErrorCode.INFERENCE_GEO_REQUIRED
            mediaDownloadFailed != null -> ErrorCode.MEDIA_DOWNLOAD_FAILED
            mediaProcessingFailed != null -> ErrorCode.MEDIA_PROCESSING_FAILED
            organizationOnHold != null -> ErrorCode.ORGANIZATION_ON_HOLD
            organizationUrlFetchDisabled != null -> ErrorCode.ORGANIZATION_URL_FETCH_DISABLED
            requestBodyEncodingInvalid != null -> ErrorCode.REQUEST_BODY_ENCODING_INVALID
            requestBodyEncodingUnsupported != null -> ErrorCode.REQUEST_BODY_ENCODING_UNSUPPORTED
            requestJsonValuesLimitExceeded != null -> ErrorCode.REQUEST_JSON_VALUES_LIMIT_EXCEEDED
            threadAlreadyContinued != null -> ErrorCode.THREAD_ALREADY_CONTINUED
            threadContinueInFlight != null -> ErrorCode.THREAD_CONTINUE_IN_FLIGHT
            threadFingerprintMismatch != null -> ErrorCode.THREAD_FINGERPRINT_MISMATCH
            threadUnsupportedRequest != null -> ErrorCode.THREAD_UNSUPPORTED_REQUEST
            toolNameConflict != null -> ErrorCode.TOOL_NAME_CONFLICT
            toolReferenceUnresolved != null -> ErrorCode.TOOL_REFERENCE_UNRESOLVED
            userProfileRequired != null -> ErrorCode.USER_PROFILE_REQUIRED
            linkedOrganizationBillingUnavailable != null ->
                ErrorCode.LINKED_ORGANIZATION_BILLING_UNAVAILABLE
            linkedOrganizationSpendLimitReached != null ->
                ErrorCode.LINKED_ORGANIZATION_SPEND_LIMIT_REACHED
            linkedBillingRequired != null -> ErrorCode.LINKED_BILLING_REQUIRED
            organizationMediaUrlsDisabled != null -> ErrorCode.ORGANIZATION_MEDIA_URLS_DISABLED
            userProfileBillingNotAuthorized != null -> ErrorCode.USER_PROFILE_BILLING_NOT_AUTHORIZED
            userProfileNotBillable != null -> ErrorCode.USER_PROFILE_NOT_BILLABLE
            threadNotFound != null -> ErrorCode.THREAD_NOT_FOUND
            skillReadBlockedUndecryptable != null -> ErrorCode.SKILL_READ_BLOCKED_UNDECRYPTABLE
            requestBodyTooLargeAfterDecoding != null ->
                ErrorCode.REQUEST_BODY_TOO_LARGE_AFTER_DECODING
            contractSpendLimitReached != null -> ErrorCode.CONTRACT_SPEND_LIMIT_REACHED
            enforcedSpendLimitReached != null -> ErrorCode.ENFORCED_SPEND_LIMIT_REACHED
            rampLimitExceeded != null -> ErrorCode.RAMP_LIMIT_EXCEEDED
            schemaCompilationRateLimitExceeded != null ->
                ErrorCode.SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED
            cmekKeyUnreachable != null -> ErrorCode.CMEK_KEY_UNREACHABLE
            storageNotReady != null -> ErrorCode.STORAGE_NOT_READY
            compactionUnavailable != null -> ErrorCode.COMPACTION_UNAVAILABLE
            documentTextLimitExceeded != null -> ErrorCode.DOCUMENT_TEXT_LIMIT_EXCEEDED
            workspaceHumanReviewDisabled != null -> ErrorCode.WORKSPACE_HUMAN_REVIEW_DISABLED
            storageQuotaExceeded != null -> ErrorCode.STORAGE_QUOTA_EXCEEDED
            fileNotDownloadable != null -> ErrorCode.FILE_NOT_DOWNLOADABLE
            fileExpired != null -> ErrorCode.FILE_EXPIRED
            cmekContextUnavailable != null -> ErrorCode.CMEK_CONTEXT_UNAVAILABLE
            orgApiKeyLimitExceeded != null -> ErrorCode.ORG_API_KEY_LIMIT_EXCEEDED
            workspaceApiKeyLimitExceeded != null -> ErrorCode.WORKSPACE_API_KEY_LIMIT_EXCEEDED
            apiKeyRequesterUnconfirmed != null -> ErrorCode.API_KEY_REQUESTER_UNCONFIRMED
            sandboxEgressRestricted != null -> ErrorCode.SANDBOX_EGRESS_RESTRICTED
            userProfileNotFound != null -> ErrorCode.USER_PROFILE_NOT_FOUND
            externalKeyInWorkspacePolicy != null -> ErrorCode.EXTERNAL_KEY_IN_WORKSPACE_POLICY
            alreadyMember != null -> ErrorCode.ALREADY_MEMBER
            cannotInviteEmailsWithUnverifiedDomains != null ->
                ErrorCode.CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS
            emailDomainNotAllowed != null -> ErrorCode.EMAIL_DOMAIN_NOT_ALLOWED
            inviteAlreadyExists != null -> ErrorCode.INVITE_ALREADY_EXISTS
            orgMemberLimitExceeded != null -> ErrorCode.ORG_MEMBER_LIMIT_EXCEEDED
            rbacGroupGrantsOwnerAccess != null -> ErrorCode.RBAC_GROUP_GRANTS_OWNER_ACCESS
            rbacGroupOwnerAccessUnconfirmed != null -> ErrorCode.RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED
            cannotRemoveLastMember != null -> ErrorCode.CANNOT_REMOVE_LAST_MEMBER
            concurrentMembershipChange != null -> ErrorCode.CONCURRENT_MEMBERSHIP_CHANGE
            externalKeyValidationFailed != null -> ErrorCode.EXTERNAL_KEY_VALIDATION_FAILED
            externalKeyValidationTimedOut != null -> ErrorCode.EXTERNAL_KEY_VALIDATION_TIMED_OUT
            keyProfileMismatch != null -> ErrorCode.KEY_PROFILE_MISMATCH
            workspacePolicyViolation != null -> ErrorCode.WORKSPACE_POLICY_VIOLATION
            externalKeyChanged != null -> ErrorCode.EXTERNAL_KEY_CHANGED
            workspaceCreatedIncomplete != null -> ErrorCode.WORKSPACE_CREATED_INCOMPLETE
            baaConfirmationRequired != null -> ErrorCode.BAA_CONFIRMATION_REQUIRED
            storageProfileMismatch != null -> ErrorCode.STORAGE_PROFILE_MISMATCH
            userProfileCleared != null -> ErrorCode.USER_PROFILE_CLEARED
            changeOutcomeUnknown != null -> ErrorCode.CHANGE_OUTCOME_UNKNOWN
            storageAttachedDuringArchive != null -> ErrorCode.STORAGE_ATTACHED_DURING_ARCHIVE
            workspaceMemberLimitExceeded != null -> ErrorCode.WORKSPACE_MEMBER_LIMIT_EXCEEDED
            complianceApiInUse != null -> ErrorCode.COMPLIANCE_API_IN_USE
            organizationTypeNotSupported != null -> ErrorCode.ORGANIZATION_TYPE_NOT_SUPPORTED
            parentOrganizationRequired != null -> ErrorCode.PARENT_ORGANIZATION_REQUIRED
            rbacRoleNotFound != null -> ErrorCode.RBAC_ROLE_NOT_FOUND
            unsupportedCharset != null -> ErrorCode.UNSUPPORTED_CHARSET
            pluginNameTaken != null -> ErrorCode.PLUGIN_NAME_TAKEN
            skillNameTaken != null -> ErrorCode.SKILL_NAME_TAKEN
            registrationPending != null -> ErrorCode.REGISTRATION_PENDING
            scanFailed != null -> ErrorCode.SCAN_FAILED
            scanPending != null -> ErrorCode.SCAN_PENDING
            mcpServerNameInvalid != null -> ErrorCode.MCP_SERVER_NAME_INVALID
            resumptionRequestChanged != null -> ErrorCode.RESUMPTION_REQUEST_CHANGED
            resumptionTokenInvalid != null -> ErrorCode.RESUMPTION_TOKEN_INVALID
            resumptionTokenRequired != null -> ErrorCode.RESUMPTION_TOKEN_REQUIRED
            resumptionTokenUnusable != null -> ErrorCode.RESUMPTION_TOKEN_UNUSABLE
            organizationMcpServersDisabled != null -> ErrorCode.ORGANIZATION_MCP_SERVERS_DISABLED
            resumptionTokenCheckUnavailable != null -> ErrorCode.RESUMPTION_TOKEN_CHECK_UNAVAILABLE
            environmentCreateDisabled != null -> ErrorCode.ENVIRONMENT_CREATE_DISABLED
            environmentArchived != null -> ErrorCode.ENVIRONMENT_ARCHIVED
            invalidConfigTypeChange != null -> ErrorCode.INVALID_CONFIG_TYPE_CHANGE
            environmentUpdateDisabled != null -> ErrorCode.ENVIRONMENT_UPDATE_DISABLED
            heartbeatPreconditionFailed != null -> ErrorCode.HEARTBEAT_PRECONDITION_FAILED
            invalidMetadata != null -> ErrorCode.INVALID_METADATA
            authorizationCheckUnavailable != null -> ErrorCode.AUTHORIZATION_CHECK_UNAVAILABLE
            eligibilityListNotFound != null -> ErrorCode.ELIGIBILITY_LIST_NOT_FOUND
            eligibilityListFileRetired != null -> ErrorCode.ELIGIBILITY_LIST_FILE_RETIRED
            grantRequired != null -> ErrorCode.GRANT_REQUIRED
            organizationNotEligible != null -> ErrorCode.ORGANIZATION_NOT_ELIGIBLE
            providerNotAllowed != null -> ErrorCode.PROVIDER_NOT_ALLOWED
            unsupportedRegion != null -> ErrorCode.UNSUPPORTED_REGION
            storageAlreadyRegistered != null -> ErrorCode.STORAGE_ALREADY_REGISTERED
            invalidStorageArn != null -> ErrorCode.INVALID_STORAGE_ARN
            externalStorageInUse != null -> ErrorCode.EXTERNAL_STORAGE_IN_USE
            externalStorageInWorkspacePolicy != null ->
                ErrorCode.EXTERNAL_STORAGE_IN_WORKSPACE_POLICY
            storageVerificationFailed != null -> ErrorCode.STORAGE_VERIFICATION_FAILED
            externalKeyNotFound != null -> ErrorCode.EXTERNAL_KEY_NOT_FOUND
            externalKeyProviderMismatch != null -> ErrorCode.EXTERNAL_KEY_PROVIDER_MISMATCH
            gcpProjectNotVerified != null -> ErrorCode.GCP_PROJECT_NOT_VERIFIED
            regionNotSupported != null -> ErrorCode.REGION_NOT_SUPPORTED
            storageNotApproved != null -> ErrorCode.STORAGE_NOT_APPROVED
            gcpProjectControlledByAnotherOrganization != null ->
                ErrorCode.GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION
            storageInUse != null -> ErrorCode.STORAGE_IN_USE
            cannotSignOutPrimaryOwner != null -> ErrorCode.CANNOT_SIGN_OUT_PRIMARY_OWNER
            cannotSignOutSelf != null -> ErrorCode.CANNOT_SIGN_OUT_SELF
            organizationNotEnrolledInBeta != null -> ErrorCode.ORGANIZATION_NOT_ENROLLED_IN_BETA
            cannotSignOutManagedMember != null -> ErrorCode.CANNOT_SIGN_OUT_MANAGED_MEMBER
            cannotSignOutMembershipAdmin != null -> ErrorCode.CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN
            cannotSignOutOwner != null -> ErrorCode.CANNOT_SIGN_OUT_OWNER
            cannotSignOutPrivilegedMember != null -> ErrorCode.CANNOT_SIGN_OUT_PRIVILEGED_MEMBER
            approvalRequired != null -> ErrorCode.APPROVAL_REQUIRED
            externalStorageNotAvailable != null -> ErrorCode.EXTERNAL_STORAGE_NOT_AVAILABLE
            humanReviewNotAvailable != null -> ErrorCode.HUMAN_REVIEW_NOT_AVAILABLE
            humanReviewOnWithExternalStorage != null ->
                ErrorCode.HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE
            storageCapacityReached != null -> ErrorCode.STORAGE_CAPACITY_REACHED
            storageNotAttachable != null -> ErrorCode.STORAGE_NOT_ATTACHABLE
            transcriptsStorageRequired != null -> ErrorCode.TRANSCRIPTS_STORAGE_REQUIRED
            storageAttachLimitReached != null -> ErrorCode.STORAGE_ATTACH_LIMIT_REACHED
            storageProfileStillRequired != null -> ErrorCode.STORAGE_PROFILE_STILL_REQUIRED
            storageChangedConcurrently != null -> ErrorCode.STORAGE_CHANGED_CONCURRENTLY
            workspaceChangedConcurrently != null -> ErrorCode.WORKSPACE_CHANGED_CONCURRENTLY
            ipNotInAllowedRange != null -> ErrorCode.IP_NOT_IN_ALLOWED_RANGE
            ipAllowlistCannotRemoveLastRange != null ->
                ErrorCode.IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE
            ipAllowlistDuplicateRange != null -> ErrorCode.IP_ALLOWLIST_DUPLICATE_RANGE
            ipAllowlistRangeTooBroad != null -> ErrorCode.IP_ALLOWLIST_RANGE_TOO_BROAD
            ipAllowlistTooManyChanges != null -> ErrorCode.IP_ALLOWLIST_TOO_MANY_CHANGES
            ipAllowlistTooManyRanges != null -> ErrorCode.IP_ALLOWLIST_TOO_MANY_RANGES
            ipAllowlistWouldLockOut != null -> ErrorCode.IP_ALLOWLIST_WOULD_LOCK_OUT
            ipAllowlistChangesDisabled != null -> ErrorCode.IP_ALLOWLIST_CHANGES_DISABLED
            ipAllowlistBusy != null -> ErrorCode.IP_ALLOWLIST_BUSY
            ipAllowlistVersionMismatch != null -> ErrorCode.IP_ALLOWLIST_VERSION_MISMATCH
            reportPageTooLarge != null -> ErrorCode.REPORT_PAGE_TOO_LARGE
            tooManyReportGroups != null -> ErrorCode.TOO_MANY_REPORT_GROUPS
            spendLimitsAdminApiWritesNotEnabled != null ->
                ErrorCode.SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED
            tooManyConnectors != null -> ErrorCode.TOO_MANY_CONNECTORS
            tooManyConnectorRequests != null -> ErrorCode.TOO_MANY_CONNECTOR_REQUESTS
            connectorPreviouslyRemoved != null -> ErrorCode.CONNECTOR_PREVIOUSLY_REMOVED
            connectorRequestDenied != null -> ErrorCode.CONNECTOR_REQUEST_DENIED
            connectorRequiresSetup != null -> ErrorCode.CONNECTOR_REQUIRES_SETUP
            connectorUnavailable != null -> ErrorCode.CONNECTOR_UNAVAILABLE
            legalAttestationRequired != null -> ErrorCode.LEGAL_ATTESTATION_REQUIRED
            blockNotRemoved != null -> ErrorCode.BLOCK_NOT_REMOVED
            connectorRequestApproved != null -> ErrorCode.CONNECTOR_REQUEST_APPROVED
            blockNotRecorded != null -> ErrorCode.BLOCK_NOT_RECORDED
            tagKeyNotList != null -> ErrorCode.TAG_KEY_NOT_LIST
            invalidTagValue != null -> ErrorCode.INVALID_TAG_VALUE
            tagKeyArchived != null -> ErrorCode.TAG_KEY_ARCHIVED
            tooManyListedTagValues != null -> ErrorCode.TOO_MANY_LISTED_TAG_VALUES
            tagValueArchived != null -> ErrorCode.TAG_VALUE_ARCHIVED
            tagValueNotOnList != null -> ErrorCode.TAG_VALUE_NOT_ON_LIST
            tooManyUnlistedTagValues != null -> ErrorCode.TOO_MANY_UNLISTED_TAG_VALUES
            unknownTagKey != null -> ErrorCode.UNKNOWN_TAG_KEY
            requestBodyTimeout != null -> ErrorCode.REQUEST_BODY_TIMEOUT
            settingsDocumentLimitExceeded != null -> ErrorCode.SETTINGS_DOCUMENT_LIMIT_EXCEEDED
            settingsHistoryLimitExceeded != null -> ErrorCode.SETTINGS_HISTORY_LIMIT_EXCEEDED
            cmekFeatureUnsupported != null -> ErrorCode.CMEK_FEATURE_UNSUPPORTED
            rbacGroupManagedSettingsNotFound != null ->
                ErrorCode.RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND
            rbacGroupOrderLimitExceeded != null -> ErrorCode.RBAC_GROUP_ORDER_LIMIT_EXCEEDED
            rbacGroupNotFound != null -> ErrorCode.RBAC_GROUP_NOT_FOUND
            slackChannelSetUpSettingsRefused != null ->
                ErrorCode.SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED
            apiKeyScopeMissing != null -> ErrorCode.API_KEY_SCOPE_MISSING
            claudeTagWritesNotEnabled != null -> ErrorCode.CLAUDE_TAG_WRITES_NOT_ENABLED
            complianceConfigurationRestricted != null ->
                ErrorCode.COMPLIANCE_CONFIGURATION_RESTRICTED
            organizationLevelScopedApiKeyRequired != null ->
                ErrorCode.ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED
            environmentNotFound != null -> ErrorCode.ENVIRONMENT_NOT_FOUND
            slackChannelSetUpEnvironmentNotFound != null ->
                ErrorCode.SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND
            slackChannelSetUpSettingsConflict != null ->
                ErrorCode.SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT
            bundleLimitExceeded != null -> ErrorCode.BUNDLE_LIMIT_EXCEEDED
            cmekNotRuledOut != null -> ErrorCode.CMEK_NOT_RULED_OUT
            cmekOperationUnsupported != null -> ErrorCode.CMEK_OPERATION_UNSUPPORTED
            remoteSessionsNotEnabled != null -> ErrorCode.REMOTE_SESSIONS_NOT_ENABLED
            bundleAttachmentNotSupported != null -> ErrorCode.BUNDLE_ATTACHMENT_NOT_SUPPORTED
            bundleOnCall != null -> ErrorCode.BUNDLE_ON_CALL
            pluginLimitExceeded != null -> ErrorCode.PLUGIN_LIMIT_EXCEEDED
            pluginNotAvailable != null -> ErrorCode.PLUGIN_NOT_AVAILABLE
            repositoryLimitExceeded != null -> ErrorCode.REPOSITORY_LIMIT_EXCEEDED
            repositoryNotAvailable != null -> ErrorCode.REPOSITORY_NOT_AVAILABLE
            repositoryReadOnly != null -> ErrorCode.REPOSITORY_READ_ONLY
            repositoryRenamed != null -> ErrorCode.REPOSITORY_RENAMED
            repositoryWritable != null -> ErrorCode.REPOSITORY_WRITABLE
            credentialAuthRequired != null -> ErrorCode.CREDENTIAL_AUTH_REQUIRED
            credentialHostNotAllowed != null -> ErrorCode.CREDENTIAL_HOST_NOT_ALLOWED
            credentialHostRestricted != null -> ErrorCode.CREDENTIAL_HOST_RESTRICTED
            credentialLimitExceeded != null -> ErrorCode.CREDENTIAL_LIMIT_EXCEEDED
            credentialAlreadyExists != null -> ErrorCode.CREDENTIAL_ALREADY_EXISTS
            credentialHostInUse != null -> ErrorCode.CREDENTIAL_HOST_IN_USE
            credentialReadOnly != null -> ErrorCode.CREDENTIAL_READ_ONLY
            claudeTagCredentialsNotEnabled != null -> ErrorCode.CLAUDE_TAG_CREDENTIALS_NOT_ENABLED
            domainLimitExceeded != null -> ErrorCode.DOMAIN_LIMIT_EXCEEDED
            domainAlreadyExists != null -> ErrorCode.DOMAIN_ALREADY_EXISTS
            domainReadOnly != null -> ErrorCode.DOMAIN_READ_ONLY
            else ->
                ErrorCode.of(_json?.asObject()?.getOrNull()?.get("error_code") ?: JsonMissing.of())
        }

    fun paths(): Optional<List<String>> =
        when {
            availableToolsLimitExceeded != null -> Optional.empty()
            claudeCodeKeyCreatorNotMember != null -> Optional.empty()
            claudeCodeVersionTooOld != null -> Optional.empty()
            cmekKeyDisabled != null -> Optional.empty()
            cmekKeyNetworkBlocked != null -> Optional.empty()
            cmekNotApproved != null -> Optional.empty()
            compactionBlockAmbiguous != null -> Optional.empty()
            compactionBlockMisplaced != null -> Optional.empty()
            compactionContentMismatch != null -> Optional.empty()
            compactionIncompleteTurn != null -> Optional.empty()
            compactionNothingToSummarize != null -> Optional.empty()
            compactionSignatureInvalid != null -> Optional.empty()
            compactionTooManyToolReferences != null -> Optional.empty()
            compactionToolChangesMismatch != null -> Optional.empty()
            imageDimensionsTooLarge != null -> Optional.of(imageDimensionsTooLarge.paths())
            inferenceGeoRequired != null -> Optional.empty()
            mediaDownloadFailed != null -> Optional.of(mediaDownloadFailed.paths())
            mediaProcessingFailed != null -> Optional.of(mediaProcessingFailed.paths())
            organizationOnHold != null -> Optional.empty()
            organizationUrlFetchDisabled != null -> Optional.empty()
            requestBodyEncodingInvalid != null -> Optional.empty()
            requestBodyEncodingUnsupported != null -> Optional.empty()
            requestJsonValuesLimitExceeded != null -> Optional.empty()
            threadAlreadyContinued != null -> Optional.empty()
            threadContinueInFlight != null -> Optional.empty()
            threadFingerprintMismatch != null -> Optional.empty()
            threadUnsupportedRequest != null -> Optional.empty()
            toolNameConflict != null -> Optional.empty()
            toolReferenceUnresolved != null -> Optional.empty()
            userProfileRequired != null -> Optional.empty()
            linkedOrganizationBillingUnavailable != null -> Optional.empty()
            linkedOrganizationSpendLimitReached != null -> Optional.empty()
            linkedBillingRequired != null -> Optional.empty()
            organizationMediaUrlsDisabled != null -> Optional.empty()
            userProfileBillingNotAuthorized != null -> Optional.empty()
            userProfileNotBillable != null -> Optional.empty()
            threadNotFound != null -> Optional.empty()
            skillReadBlockedUndecryptable != null -> Optional.empty()
            requestBodyTooLargeAfterDecoding != null -> Optional.empty()
            contractSpendLimitReached != null -> Optional.empty()
            enforcedSpendLimitReached != null -> Optional.empty()
            rampLimitExceeded != null -> Optional.empty()
            schemaCompilationRateLimitExceeded != null -> Optional.empty()
            cmekKeyUnreachable != null -> Optional.empty()
            storageNotReady != null -> Optional.empty()
            compactionUnavailable != null -> Optional.empty()
            documentTextLimitExceeded != null -> Optional.empty()
            workspaceHumanReviewDisabled != null -> Optional.empty()
            storageQuotaExceeded != null -> Optional.empty()
            fileNotDownloadable != null -> Optional.empty()
            fileExpired != null -> Optional.empty()
            cmekContextUnavailable != null -> Optional.empty()
            orgApiKeyLimitExceeded != null -> Optional.empty()
            workspaceApiKeyLimitExceeded != null -> Optional.empty()
            apiKeyRequesterUnconfirmed != null -> Optional.empty()
            sandboxEgressRestricted != null -> Optional.empty()
            userProfileNotFound != null -> Optional.empty()
            externalKeyInWorkspacePolicy != null -> Optional.empty()
            alreadyMember != null -> Optional.empty()
            cannotInviteEmailsWithUnverifiedDomains != null -> Optional.empty()
            emailDomainNotAllowed != null -> Optional.empty()
            inviteAlreadyExists != null -> Optional.empty()
            orgMemberLimitExceeded != null -> Optional.empty()
            rbacGroupGrantsOwnerAccess != null -> Optional.empty()
            rbacGroupOwnerAccessUnconfirmed != null -> Optional.empty()
            cannotRemoveLastMember != null -> Optional.empty()
            concurrentMembershipChange != null -> Optional.empty()
            externalKeyValidationFailed != null -> Optional.empty()
            externalKeyValidationTimedOut != null -> Optional.empty()
            keyProfileMismatch != null -> Optional.empty()
            workspacePolicyViolation != null -> Optional.empty()
            externalKeyChanged != null -> Optional.empty()
            workspaceCreatedIncomplete != null -> Optional.empty()
            baaConfirmationRequired != null -> Optional.empty()
            storageProfileMismatch != null -> Optional.empty()
            userProfileCleared != null -> Optional.empty()
            changeOutcomeUnknown != null -> Optional.empty()
            storageAttachedDuringArchive != null -> Optional.empty()
            workspaceMemberLimitExceeded != null -> Optional.empty()
            complianceApiInUse != null -> Optional.empty()
            organizationTypeNotSupported != null -> Optional.empty()
            parentOrganizationRequired != null -> Optional.empty()
            rbacRoleNotFound != null -> Optional.empty()
            unsupportedCharset != null -> Optional.empty()
            pluginNameTaken != null -> Optional.empty()
            skillNameTaken != null -> Optional.empty()
            registrationPending != null -> Optional.empty()
            scanFailed != null -> Optional.empty()
            scanPending != null -> Optional.empty()
            mcpServerNameInvalid != null -> Optional.empty()
            resumptionRequestChanged != null -> Optional.empty()
            resumptionTokenInvalid != null -> Optional.empty()
            resumptionTokenRequired != null -> Optional.empty()
            resumptionTokenUnusable != null -> Optional.empty()
            organizationMcpServersDisabled != null -> Optional.empty()
            resumptionTokenCheckUnavailable != null -> Optional.empty()
            environmentCreateDisabled != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            invalidConfigTypeChange != null -> Optional.empty()
            environmentUpdateDisabled != null -> Optional.empty()
            heartbeatPreconditionFailed != null -> Optional.empty()
            invalidMetadata != null -> Optional.empty()
            authorizationCheckUnavailable != null -> Optional.empty()
            eligibilityListNotFound != null -> Optional.empty()
            eligibilityListFileRetired != null -> Optional.empty()
            grantRequired != null -> Optional.empty()
            organizationNotEligible != null -> Optional.empty()
            providerNotAllowed != null -> Optional.empty()
            unsupportedRegion != null -> Optional.empty()
            storageAlreadyRegistered != null -> Optional.empty()
            invalidStorageArn != null -> Optional.empty()
            externalStorageInUse != null -> Optional.empty()
            externalStorageInWorkspacePolicy != null -> Optional.empty()
            storageVerificationFailed != null -> Optional.empty()
            externalKeyNotFound != null -> Optional.empty()
            externalKeyProviderMismatch != null -> Optional.empty()
            gcpProjectNotVerified != null -> Optional.empty()
            regionNotSupported != null -> Optional.empty()
            storageNotApproved != null -> Optional.empty()
            gcpProjectControlledByAnotherOrganization != null -> Optional.empty()
            storageInUse != null -> Optional.empty()
            cannotSignOutPrimaryOwner != null -> Optional.empty()
            cannotSignOutSelf != null -> Optional.empty()
            organizationNotEnrolledInBeta != null -> Optional.empty()
            cannotSignOutManagedMember != null -> Optional.empty()
            cannotSignOutMembershipAdmin != null -> Optional.empty()
            cannotSignOutOwner != null -> Optional.empty()
            cannotSignOutPrivilegedMember != null -> Optional.empty()
            approvalRequired != null -> Optional.empty()
            externalStorageNotAvailable != null -> Optional.empty()
            humanReviewNotAvailable != null -> Optional.empty()
            humanReviewOnWithExternalStorage != null -> Optional.empty()
            storageCapacityReached != null -> Optional.empty()
            storageNotAttachable != null -> Optional.empty()
            transcriptsStorageRequired != null -> Optional.empty()
            storageAttachLimitReached != null -> Optional.empty()
            storageProfileStillRequired != null -> Optional.empty()
            storageChangedConcurrently != null -> Optional.empty()
            workspaceChangedConcurrently != null -> Optional.empty()
            ipNotInAllowedRange != null -> Optional.empty()
            ipAllowlistCannotRemoveLastRange != null -> Optional.empty()
            ipAllowlistDuplicateRange != null -> Optional.empty()
            ipAllowlistRangeTooBroad != null -> Optional.empty()
            ipAllowlistTooManyChanges != null -> Optional.empty()
            ipAllowlistTooManyRanges != null -> Optional.empty()
            ipAllowlistWouldLockOut != null -> Optional.empty()
            ipAllowlistChangesDisabled != null -> Optional.empty()
            ipAllowlistBusy != null -> Optional.empty()
            ipAllowlistVersionMismatch != null -> Optional.empty()
            reportPageTooLarge != null -> Optional.empty()
            tooManyReportGroups != null -> Optional.empty()
            spendLimitsAdminApiWritesNotEnabled != null -> Optional.empty()
            tooManyConnectors != null -> Optional.empty()
            tooManyConnectorRequests != null -> Optional.empty()
            connectorPreviouslyRemoved != null -> Optional.empty()
            connectorRequestDenied != null -> Optional.empty()
            connectorRequiresSetup != null -> Optional.empty()
            connectorUnavailable != null -> Optional.empty()
            legalAttestationRequired != null -> Optional.empty()
            blockNotRemoved != null -> Optional.empty()
            connectorRequestApproved != null -> Optional.empty()
            blockNotRecorded != null -> Optional.empty()
            tagKeyNotList != null -> Optional.empty()
            invalidTagValue != null -> Optional.empty()
            tagKeyArchived != null -> Optional.empty()
            tooManyListedTagValues != null -> Optional.empty()
            tagValueArchived != null -> Optional.empty()
            tagValueNotOnList != null -> Optional.empty()
            tooManyUnlistedTagValues != null -> Optional.empty()
            unknownTagKey != null -> Optional.empty()
            requestBodyTimeout != null -> Optional.empty()
            settingsDocumentLimitExceeded != null -> Optional.empty()
            settingsHistoryLimitExceeded != null -> Optional.empty()
            cmekFeatureUnsupported != null -> Optional.empty()
            rbacGroupManagedSettingsNotFound != null -> Optional.empty()
            rbacGroupOrderLimitExceeded != null -> Optional.empty()
            rbacGroupNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsRefused != null -> Optional.empty()
            apiKeyScopeMissing != null -> Optional.empty()
            claudeTagWritesNotEnabled != null -> Optional.empty()
            complianceConfigurationRestricted != null -> Optional.empty()
            organizationLevelScopedApiKeyRequired != null -> Optional.empty()
            environmentNotFound != null -> Optional.empty()
            slackChannelSetUpEnvironmentNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsConflict != null -> Optional.empty()
            bundleLimitExceeded != null -> Optional.empty()
            cmekNotRuledOut != null -> Optional.empty()
            cmekOperationUnsupported != null -> Optional.empty()
            remoteSessionsNotEnabled != null -> Optional.empty()
            bundleAttachmentNotSupported != null -> Optional.empty()
            bundleOnCall != null -> Optional.empty()
            pluginLimitExceeded != null -> Optional.empty()
            pluginNotAvailable != null -> Optional.empty()
            repositoryLimitExceeded != null -> Optional.empty()
            repositoryNotAvailable != null -> Optional.empty()
            repositoryReadOnly != null -> Optional.empty()
            repositoryRenamed != null -> Optional.empty()
            repositoryWritable != null -> Optional.empty()
            credentialAuthRequired != null -> Optional.empty()
            credentialHostNotAllowed != null -> Optional.empty()
            credentialHostRestricted != null -> Optional.empty()
            credentialLimitExceeded != null -> Optional.empty()
            credentialAlreadyExists != null -> Optional.empty()
            credentialHostInUse != null -> Optional.empty()
            credentialReadOnly != null -> Optional.empty()
            claudeTagCredentialsNotEnabled != null -> Optional.empty()
            domainLimitExceeded != null -> Optional.empty()
            domainAlreadyExists != null -> Optional.empty()
            domainReadOnly != null -> Optional.empty()
            else -> _json.getProperty<List<String>>("paths").asKnown()
        }

    fun pluginId(): Optional<String> =
        when {
            availableToolsLimitExceeded != null -> Optional.empty()
            claudeCodeKeyCreatorNotMember != null -> Optional.empty()
            claudeCodeVersionTooOld != null -> Optional.empty()
            cmekKeyDisabled != null -> Optional.empty()
            cmekKeyNetworkBlocked != null -> Optional.empty()
            cmekNotApproved != null -> Optional.empty()
            compactionBlockAmbiguous != null -> Optional.empty()
            compactionBlockMisplaced != null -> Optional.empty()
            compactionContentMismatch != null -> Optional.empty()
            compactionIncompleteTurn != null -> Optional.empty()
            compactionNothingToSummarize != null -> Optional.empty()
            compactionSignatureInvalid != null -> Optional.empty()
            compactionTooManyToolReferences != null -> Optional.empty()
            compactionToolChangesMismatch != null -> Optional.empty()
            imageDimensionsTooLarge != null -> Optional.empty()
            inferenceGeoRequired != null -> Optional.empty()
            mediaDownloadFailed != null -> Optional.empty()
            mediaProcessingFailed != null -> Optional.empty()
            organizationOnHold != null -> Optional.empty()
            organizationUrlFetchDisabled != null -> Optional.empty()
            requestBodyEncodingInvalid != null -> Optional.empty()
            requestBodyEncodingUnsupported != null -> Optional.empty()
            requestJsonValuesLimitExceeded != null -> Optional.empty()
            threadAlreadyContinued != null -> Optional.empty()
            threadContinueInFlight != null -> Optional.empty()
            threadFingerprintMismatch != null -> Optional.empty()
            threadUnsupportedRequest != null -> Optional.empty()
            toolNameConflict != null -> Optional.empty()
            toolReferenceUnresolved != null -> Optional.empty()
            userProfileRequired != null -> Optional.empty()
            linkedOrganizationBillingUnavailable != null -> Optional.empty()
            linkedOrganizationSpendLimitReached != null -> Optional.empty()
            linkedBillingRequired != null -> Optional.empty()
            organizationMediaUrlsDisabled != null -> Optional.empty()
            userProfileBillingNotAuthorized != null -> Optional.empty()
            userProfileNotBillable != null -> Optional.empty()
            threadNotFound != null -> Optional.empty()
            skillReadBlockedUndecryptable != null -> Optional.empty()
            requestBodyTooLargeAfterDecoding != null -> Optional.empty()
            contractSpendLimitReached != null -> Optional.empty()
            enforcedSpendLimitReached != null -> Optional.empty()
            rampLimitExceeded != null -> Optional.empty()
            schemaCompilationRateLimitExceeded != null -> Optional.empty()
            cmekKeyUnreachable != null -> Optional.empty()
            storageNotReady != null -> Optional.empty()
            compactionUnavailable != null -> Optional.empty()
            documentTextLimitExceeded != null -> Optional.empty()
            workspaceHumanReviewDisabled != null -> Optional.empty()
            storageQuotaExceeded != null -> Optional.empty()
            fileNotDownloadable != null -> Optional.empty()
            fileExpired != null -> Optional.empty()
            cmekContextUnavailable != null -> Optional.empty()
            orgApiKeyLimitExceeded != null -> Optional.empty()
            workspaceApiKeyLimitExceeded != null -> Optional.empty()
            apiKeyRequesterUnconfirmed != null -> Optional.empty()
            sandboxEgressRestricted != null -> Optional.empty()
            userProfileNotFound != null -> Optional.empty()
            externalKeyInWorkspacePolicy != null -> Optional.empty()
            alreadyMember != null -> Optional.empty()
            cannotInviteEmailsWithUnverifiedDomains != null -> Optional.empty()
            emailDomainNotAllowed != null -> Optional.empty()
            inviteAlreadyExists != null -> Optional.empty()
            orgMemberLimitExceeded != null -> Optional.empty()
            rbacGroupGrantsOwnerAccess != null -> Optional.empty()
            rbacGroupOwnerAccessUnconfirmed != null -> Optional.empty()
            cannotRemoveLastMember != null -> Optional.empty()
            concurrentMembershipChange != null -> Optional.empty()
            externalKeyValidationFailed != null -> Optional.empty()
            externalKeyValidationTimedOut != null -> Optional.empty()
            keyProfileMismatch != null -> Optional.empty()
            workspacePolicyViolation != null -> Optional.empty()
            externalKeyChanged != null -> Optional.empty()
            workspaceCreatedIncomplete != null -> Optional.empty()
            baaConfirmationRequired != null -> Optional.empty()
            storageProfileMismatch != null -> Optional.empty()
            userProfileCleared != null -> Optional.empty()
            changeOutcomeUnknown != null -> Optional.empty()
            storageAttachedDuringArchive != null -> Optional.empty()
            workspaceMemberLimitExceeded != null -> Optional.empty()
            complianceApiInUse != null -> Optional.empty()
            organizationTypeNotSupported != null -> Optional.empty()
            parentOrganizationRequired != null -> Optional.empty()
            rbacRoleNotFound != null -> Optional.empty()
            unsupportedCharset != null -> Optional.empty()
            pluginNameTaken != null -> pluginNameTaken.pluginId()
            skillNameTaken != null -> Optional.empty()
            registrationPending != null -> Optional.of(registrationPending.pluginId())
            scanFailed != null -> Optional.empty()
            scanPending != null -> Optional.empty()
            mcpServerNameInvalid != null -> Optional.empty()
            resumptionRequestChanged != null -> Optional.empty()
            resumptionTokenInvalid != null -> Optional.empty()
            resumptionTokenRequired != null -> Optional.empty()
            resumptionTokenUnusable != null -> Optional.empty()
            organizationMcpServersDisabled != null -> Optional.empty()
            resumptionTokenCheckUnavailable != null -> Optional.empty()
            environmentCreateDisabled != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            invalidConfigTypeChange != null -> Optional.empty()
            environmentUpdateDisabled != null -> Optional.empty()
            heartbeatPreconditionFailed != null -> Optional.empty()
            invalidMetadata != null -> Optional.empty()
            authorizationCheckUnavailable != null -> Optional.empty()
            eligibilityListNotFound != null -> Optional.empty()
            eligibilityListFileRetired != null -> Optional.empty()
            grantRequired != null -> Optional.empty()
            organizationNotEligible != null -> Optional.empty()
            providerNotAllowed != null -> Optional.empty()
            unsupportedRegion != null -> Optional.empty()
            storageAlreadyRegistered != null -> Optional.empty()
            invalidStorageArn != null -> Optional.empty()
            externalStorageInUse != null -> Optional.empty()
            externalStorageInWorkspacePolicy != null -> Optional.empty()
            storageVerificationFailed != null -> Optional.empty()
            externalKeyNotFound != null -> Optional.empty()
            externalKeyProviderMismatch != null -> Optional.empty()
            gcpProjectNotVerified != null -> Optional.empty()
            regionNotSupported != null -> Optional.empty()
            storageNotApproved != null -> Optional.empty()
            gcpProjectControlledByAnotherOrganization != null -> Optional.empty()
            storageInUse != null -> Optional.empty()
            cannotSignOutPrimaryOwner != null -> Optional.empty()
            cannotSignOutSelf != null -> Optional.empty()
            organizationNotEnrolledInBeta != null -> Optional.empty()
            cannotSignOutManagedMember != null -> Optional.empty()
            cannotSignOutMembershipAdmin != null -> Optional.empty()
            cannotSignOutOwner != null -> Optional.empty()
            cannotSignOutPrivilegedMember != null -> Optional.empty()
            approvalRequired != null -> Optional.empty()
            externalStorageNotAvailable != null -> Optional.empty()
            humanReviewNotAvailable != null -> Optional.empty()
            humanReviewOnWithExternalStorage != null -> Optional.empty()
            storageCapacityReached != null -> Optional.empty()
            storageNotAttachable != null -> Optional.empty()
            transcriptsStorageRequired != null -> Optional.empty()
            storageAttachLimitReached != null -> Optional.empty()
            storageProfileStillRequired != null -> Optional.empty()
            storageChangedConcurrently != null -> Optional.empty()
            workspaceChangedConcurrently != null -> Optional.empty()
            ipNotInAllowedRange != null -> Optional.empty()
            ipAllowlistCannotRemoveLastRange != null -> Optional.empty()
            ipAllowlistDuplicateRange != null -> Optional.empty()
            ipAllowlistRangeTooBroad != null -> Optional.empty()
            ipAllowlistTooManyChanges != null -> Optional.empty()
            ipAllowlistTooManyRanges != null -> Optional.empty()
            ipAllowlistWouldLockOut != null -> Optional.empty()
            ipAllowlistChangesDisabled != null -> Optional.empty()
            ipAllowlistBusy != null -> Optional.empty()
            ipAllowlistVersionMismatch != null -> Optional.empty()
            reportPageTooLarge != null -> Optional.empty()
            tooManyReportGroups != null -> Optional.empty()
            spendLimitsAdminApiWritesNotEnabled != null -> Optional.empty()
            tooManyConnectors != null -> Optional.empty()
            tooManyConnectorRequests != null -> Optional.empty()
            connectorPreviouslyRemoved != null -> Optional.empty()
            connectorRequestDenied != null -> Optional.empty()
            connectorRequiresSetup != null -> Optional.empty()
            connectorUnavailable != null -> Optional.empty()
            legalAttestationRequired != null -> Optional.empty()
            blockNotRemoved != null -> Optional.empty()
            connectorRequestApproved != null -> Optional.empty()
            blockNotRecorded != null -> Optional.empty()
            tagKeyNotList != null -> Optional.empty()
            invalidTagValue != null -> Optional.empty()
            tagKeyArchived != null -> Optional.empty()
            tooManyListedTagValues != null -> Optional.empty()
            tagValueArchived != null -> Optional.empty()
            tagValueNotOnList != null -> Optional.empty()
            tooManyUnlistedTagValues != null -> Optional.empty()
            unknownTagKey != null -> Optional.empty()
            requestBodyTimeout != null -> Optional.empty()
            settingsDocumentLimitExceeded != null -> Optional.empty()
            settingsHistoryLimitExceeded != null -> Optional.empty()
            cmekFeatureUnsupported != null -> Optional.empty()
            rbacGroupManagedSettingsNotFound != null -> Optional.empty()
            rbacGroupOrderLimitExceeded != null -> Optional.empty()
            rbacGroupNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsRefused != null -> Optional.empty()
            apiKeyScopeMissing != null -> Optional.empty()
            claudeTagWritesNotEnabled != null -> Optional.empty()
            complianceConfigurationRestricted != null -> Optional.empty()
            organizationLevelScopedApiKeyRequired != null -> Optional.empty()
            environmentNotFound != null -> Optional.empty()
            slackChannelSetUpEnvironmentNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsConflict != null -> Optional.empty()
            bundleLimitExceeded != null -> Optional.empty()
            cmekNotRuledOut != null -> Optional.empty()
            cmekOperationUnsupported != null -> Optional.empty()
            remoteSessionsNotEnabled != null -> Optional.empty()
            bundleAttachmentNotSupported != null -> Optional.empty()
            bundleOnCall != null -> Optional.empty()
            pluginLimitExceeded != null -> Optional.empty()
            pluginNotAvailable != null -> Optional.empty()
            repositoryLimitExceeded != null -> Optional.empty()
            repositoryNotAvailable != null -> Optional.empty()
            repositoryReadOnly != null -> Optional.empty()
            repositoryRenamed != null -> Optional.empty()
            repositoryWritable != null -> Optional.empty()
            credentialAuthRequired != null -> Optional.empty()
            credentialHostNotAllowed != null -> Optional.empty()
            credentialHostRestricted != null -> Optional.empty()
            credentialLimitExceeded != null -> Optional.empty()
            credentialAlreadyExists != null -> Optional.empty()
            credentialHostInUse != null -> Optional.empty()
            credentialReadOnly != null -> Optional.empty()
            claudeTagCredentialsNotEnabled != null -> Optional.empty()
            domainLimitExceeded != null -> Optional.empty()
            domainAlreadyExists != null -> Optional.empty()
            domainReadOnly != null -> Optional.empty()
            else -> _json.getProperty<String>("plugin_id").asKnown()
        }

    fun pluginVersionId(): Optional<String> =
        when {
            availableToolsLimitExceeded != null -> Optional.empty()
            claudeCodeKeyCreatorNotMember != null -> Optional.empty()
            claudeCodeVersionTooOld != null -> Optional.empty()
            cmekKeyDisabled != null -> Optional.empty()
            cmekKeyNetworkBlocked != null -> Optional.empty()
            cmekNotApproved != null -> Optional.empty()
            compactionBlockAmbiguous != null -> Optional.empty()
            compactionBlockMisplaced != null -> Optional.empty()
            compactionContentMismatch != null -> Optional.empty()
            compactionIncompleteTurn != null -> Optional.empty()
            compactionNothingToSummarize != null -> Optional.empty()
            compactionSignatureInvalid != null -> Optional.empty()
            compactionTooManyToolReferences != null -> Optional.empty()
            compactionToolChangesMismatch != null -> Optional.empty()
            imageDimensionsTooLarge != null -> Optional.empty()
            inferenceGeoRequired != null -> Optional.empty()
            mediaDownloadFailed != null -> Optional.empty()
            mediaProcessingFailed != null -> Optional.empty()
            organizationOnHold != null -> Optional.empty()
            organizationUrlFetchDisabled != null -> Optional.empty()
            requestBodyEncodingInvalid != null -> Optional.empty()
            requestBodyEncodingUnsupported != null -> Optional.empty()
            requestJsonValuesLimitExceeded != null -> Optional.empty()
            threadAlreadyContinued != null -> Optional.empty()
            threadContinueInFlight != null -> Optional.empty()
            threadFingerprintMismatch != null -> Optional.empty()
            threadUnsupportedRequest != null -> Optional.empty()
            toolNameConflict != null -> Optional.empty()
            toolReferenceUnresolved != null -> Optional.empty()
            userProfileRequired != null -> Optional.empty()
            linkedOrganizationBillingUnavailable != null -> Optional.empty()
            linkedOrganizationSpendLimitReached != null -> Optional.empty()
            linkedBillingRequired != null -> Optional.empty()
            organizationMediaUrlsDisabled != null -> Optional.empty()
            userProfileBillingNotAuthorized != null -> Optional.empty()
            userProfileNotBillable != null -> Optional.empty()
            threadNotFound != null -> Optional.empty()
            skillReadBlockedUndecryptable != null -> Optional.empty()
            requestBodyTooLargeAfterDecoding != null -> Optional.empty()
            contractSpendLimitReached != null -> Optional.empty()
            enforcedSpendLimitReached != null -> Optional.empty()
            rampLimitExceeded != null -> Optional.empty()
            schemaCompilationRateLimitExceeded != null -> Optional.empty()
            cmekKeyUnreachable != null -> Optional.empty()
            storageNotReady != null -> Optional.empty()
            compactionUnavailable != null -> Optional.empty()
            documentTextLimitExceeded != null -> Optional.empty()
            workspaceHumanReviewDisabled != null -> Optional.empty()
            storageQuotaExceeded != null -> Optional.empty()
            fileNotDownloadable != null -> Optional.empty()
            fileExpired != null -> Optional.empty()
            cmekContextUnavailable != null -> Optional.empty()
            orgApiKeyLimitExceeded != null -> Optional.empty()
            workspaceApiKeyLimitExceeded != null -> Optional.empty()
            apiKeyRequesterUnconfirmed != null -> Optional.empty()
            sandboxEgressRestricted != null -> Optional.empty()
            userProfileNotFound != null -> Optional.empty()
            externalKeyInWorkspacePolicy != null -> Optional.empty()
            alreadyMember != null -> Optional.empty()
            cannotInviteEmailsWithUnverifiedDomains != null -> Optional.empty()
            emailDomainNotAllowed != null -> Optional.empty()
            inviteAlreadyExists != null -> Optional.empty()
            orgMemberLimitExceeded != null -> Optional.empty()
            rbacGroupGrantsOwnerAccess != null -> Optional.empty()
            rbacGroupOwnerAccessUnconfirmed != null -> Optional.empty()
            cannotRemoveLastMember != null -> Optional.empty()
            concurrentMembershipChange != null -> Optional.empty()
            externalKeyValidationFailed != null -> Optional.empty()
            externalKeyValidationTimedOut != null -> Optional.empty()
            keyProfileMismatch != null -> Optional.empty()
            workspacePolicyViolation != null -> Optional.empty()
            externalKeyChanged != null -> Optional.empty()
            workspaceCreatedIncomplete != null -> Optional.empty()
            baaConfirmationRequired != null -> Optional.empty()
            storageProfileMismatch != null -> Optional.empty()
            userProfileCleared != null -> Optional.empty()
            changeOutcomeUnknown != null -> Optional.empty()
            storageAttachedDuringArchive != null -> Optional.empty()
            workspaceMemberLimitExceeded != null -> Optional.empty()
            complianceApiInUse != null -> Optional.empty()
            organizationTypeNotSupported != null -> Optional.empty()
            parentOrganizationRequired != null -> Optional.empty()
            rbacRoleNotFound != null -> Optional.empty()
            unsupportedCharset != null -> Optional.empty()
            pluginNameTaken != null -> Optional.empty()
            skillNameTaken != null -> Optional.empty()
            registrationPending != null -> Optional.of(registrationPending.pluginVersionId())
            scanFailed != null -> Optional.of(scanFailed.pluginVersionId())
            scanPending != null -> Optional.of(scanPending.pluginVersionId())
            mcpServerNameInvalid != null -> Optional.empty()
            resumptionRequestChanged != null -> Optional.empty()
            resumptionTokenInvalid != null -> Optional.empty()
            resumptionTokenRequired != null -> Optional.empty()
            resumptionTokenUnusable != null -> Optional.empty()
            organizationMcpServersDisabled != null -> Optional.empty()
            resumptionTokenCheckUnavailable != null -> Optional.empty()
            environmentCreateDisabled != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            invalidConfigTypeChange != null -> Optional.empty()
            environmentUpdateDisabled != null -> Optional.empty()
            heartbeatPreconditionFailed != null -> Optional.empty()
            invalidMetadata != null -> Optional.empty()
            authorizationCheckUnavailable != null -> Optional.empty()
            eligibilityListNotFound != null -> Optional.empty()
            eligibilityListFileRetired != null -> Optional.empty()
            grantRequired != null -> Optional.empty()
            organizationNotEligible != null -> Optional.empty()
            providerNotAllowed != null -> Optional.empty()
            unsupportedRegion != null -> Optional.empty()
            storageAlreadyRegistered != null -> Optional.empty()
            invalidStorageArn != null -> Optional.empty()
            externalStorageInUse != null -> Optional.empty()
            externalStorageInWorkspacePolicy != null -> Optional.empty()
            storageVerificationFailed != null -> Optional.empty()
            externalKeyNotFound != null -> Optional.empty()
            externalKeyProviderMismatch != null -> Optional.empty()
            gcpProjectNotVerified != null -> Optional.empty()
            regionNotSupported != null -> Optional.empty()
            storageNotApproved != null -> Optional.empty()
            gcpProjectControlledByAnotherOrganization != null -> Optional.empty()
            storageInUse != null -> Optional.empty()
            cannotSignOutPrimaryOwner != null -> Optional.empty()
            cannotSignOutSelf != null -> Optional.empty()
            organizationNotEnrolledInBeta != null -> Optional.empty()
            cannotSignOutManagedMember != null -> Optional.empty()
            cannotSignOutMembershipAdmin != null -> Optional.empty()
            cannotSignOutOwner != null -> Optional.empty()
            cannotSignOutPrivilegedMember != null -> Optional.empty()
            approvalRequired != null -> Optional.empty()
            externalStorageNotAvailable != null -> Optional.empty()
            humanReviewNotAvailable != null -> Optional.empty()
            humanReviewOnWithExternalStorage != null -> Optional.empty()
            storageCapacityReached != null -> Optional.empty()
            storageNotAttachable != null -> Optional.empty()
            transcriptsStorageRequired != null -> Optional.empty()
            storageAttachLimitReached != null -> Optional.empty()
            storageProfileStillRequired != null -> Optional.empty()
            storageChangedConcurrently != null -> Optional.empty()
            workspaceChangedConcurrently != null -> Optional.empty()
            ipNotInAllowedRange != null -> Optional.empty()
            ipAllowlistCannotRemoveLastRange != null -> Optional.empty()
            ipAllowlistDuplicateRange != null -> Optional.empty()
            ipAllowlistRangeTooBroad != null -> Optional.empty()
            ipAllowlistTooManyChanges != null -> Optional.empty()
            ipAllowlistTooManyRanges != null -> Optional.empty()
            ipAllowlistWouldLockOut != null -> Optional.empty()
            ipAllowlistChangesDisabled != null -> Optional.empty()
            ipAllowlistBusy != null -> Optional.empty()
            ipAllowlistVersionMismatch != null -> Optional.empty()
            reportPageTooLarge != null -> Optional.empty()
            tooManyReportGroups != null -> Optional.empty()
            spendLimitsAdminApiWritesNotEnabled != null -> Optional.empty()
            tooManyConnectors != null -> Optional.empty()
            tooManyConnectorRequests != null -> Optional.empty()
            connectorPreviouslyRemoved != null -> Optional.empty()
            connectorRequestDenied != null -> Optional.empty()
            connectorRequiresSetup != null -> Optional.empty()
            connectorUnavailable != null -> Optional.empty()
            legalAttestationRequired != null -> Optional.empty()
            blockNotRemoved != null -> Optional.empty()
            connectorRequestApproved != null -> Optional.empty()
            blockNotRecorded != null -> Optional.empty()
            tagKeyNotList != null -> Optional.empty()
            invalidTagValue != null -> Optional.empty()
            tagKeyArchived != null -> Optional.empty()
            tooManyListedTagValues != null -> Optional.empty()
            tagValueArchived != null -> Optional.empty()
            tagValueNotOnList != null -> Optional.empty()
            tooManyUnlistedTagValues != null -> Optional.empty()
            unknownTagKey != null -> Optional.empty()
            requestBodyTimeout != null -> Optional.empty()
            settingsDocumentLimitExceeded != null -> Optional.empty()
            settingsHistoryLimitExceeded != null -> Optional.empty()
            cmekFeatureUnsupported != null -> Optional.empty()
            rbacGroupManagedSettingsNotFound != null -> Optional.empty()
            rbacGroupOrderLimitExceeded != null -> Optional.empty()
            rbacGroupNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsRefused != null -> Optional.empty()
            apiKeyScopeMissing != null -> Optional.empty()
            claudeTagWritesNotEnabled != null -> Optional.empty()
            complianceConfigurationRestricted != null -> Optional.empty()
            organizationLevelScopedApiKeyRequired != null -> Optional.empty()
            environmentNotFound != null -> Optional.empty()
            slackChannelSetUpEnvironmentNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsConflict != null -> Optional.empty()
            bundleLimitExceeded != null -> Optional.empty()
            cmekNotRuledOut != null -> Optional.empty()
            cmekOperationUnsupported != null -> Optional.empty()
            remoteSessionsNotEnabled != null -> Optional.empty()
            bundleAttachmentNotSupported != null -> Optional.empty()
            bundleOnCall != null -> Optional.empty()
            pluginLimitExceeded != null -> Optional.empty()
            pluginNotAvailable != null -> Optional.empty()
            repositoryLimitExceeded != null -> Optional.empty()
            repositoryNotAvailable != null -> Optional.empty()
            repositoryReadOnly != null -> Optional.empty()
            repositoryRenamed != null -> Optional.empty()
            repositoryWritable != null -> Optional.empty()
            credentialAuthRequired != null -> Optional.empty()
            credentialHostNotAllowed != null -> Optional.empty()
            credentialHostRestricted != null -> Optional.empty()
            credentialLimitExceeded != null -> Optional.empty()
            credentialAlreadyExists != null -> Optional.empty()
            credentialHostInUse != null -> Optional.empty()
            credentialReadOnly != null -> Optional.empty()
            claudeTagCredentialsNotEnabled != null -> Optional.empty()
            domainLimitExceeded != null -> Optional.empty()
            domainAlreadyExists != null -> Optional.empty()
            domainReadOnly != null -> Optional.empty()
            else -> _json.getProperty<String>("plugin_version_id").asKnown()
        }

    fun ipRange(): Optional<String> =
        when {
            availableToolsLimitExceeded != null -> Optional.empty()
            claudeCodeKeyCreatorNotMember != null -> Optional.empty()
            claudeCodeVersionTooOld != null -> Optional.empty()
            cmekKeyDisabled != null -> Optional.empty()
            cmekKeyNetworkBlocked != null -> Optional.empty()
            cmekNotApproved != null -> Optional.empty()
            compactionBlockAmbiguous != null -> Optional.empty()
            compactionBlockMisplaced != null -> Optional.empty()
            compactionContentMismatch != null -> Optional.empty()
            compactionIncompleteTurn != null -> Optional.empty()
            compactionNothingToSummarize != null -> Optional.empty()
            compactionSignatureInvalid != null -> Optional.empty()
            compactionTooManyToolReferences != null -> Optional.empty()
            compactionToolChangesMismatch != null -> Optional.empty()
            imageDimensionsTooLarge != null -> Optional.empty()
            inferenceGeoRequired != null -> Optional.empty()
            mediaDownloadFailed != null -> Optional.empty()
            mediaProcessingFailed != null -> Optional.empty()
            organizationOnHold != null -> Optional.empty()
            organizationUrlFetchDisabled != null -> Optional.empty()
            requestBodyEncodingInvalid != null -> Optional.empty()
            requestBodyEncodingUnsupported != null -> Optional.empty()
            requestJsonValuesLimitExceeded != null -> Optional.empty()
            threadAlreadyContinued != null -> Optional.empty()
            threadContinueInFlight != null -> Optional.empty()
            threadFingerprintMismatch != null -> Optional.empty()
            threadUnsupportedRequest != null -> Optional.empty()
            toolNameConflict != null -> Optional.empty()
            toolReferenceUnresolved != null -> Optional.empty()
            userProfileRequired != null -> Optional.empty()
            linkedOrganizationBillingUnavailable != null -> Optional.empty()
            linkedOrganizationSpendLimitReached != null -> Optional.empty()
            linkedBillingRequired != null -> Optional.empty()
            organizationMediaUrlsDisabled != null -> Optional.empty()
            userProfileBillingNotAuthorized != null -> Optional.empty()
            userProfileNotBillable != null -> Optional.empty()
            threadNotFound != null -> Optional.empty()
            skillReadBlockedUndecryptable != null -> Optional.empty()
            requestBodyTooLargeAfterDecoding != null -> Optional.empty()
            contractSpendLimitReached != null -> Optional.empty()
            enforcedSpendLimitReached != null -> Optional.empty()
            rampLimitExceeded != null -> Optional.empty()
            schemaCompilationRateLimitExceeded != null -> Optional.empty()
            cmekKeyUnreachable != null -> Optional.empty()
            storageNotReady != null -> Optional.empty()
            compactionUnavailable != null -> Optional.empty()
            documentTextLimitExceeded != null -> Optional.empty()
            workspaceHumanReviewDisabled != null -> Optional.empty()
            storageQuotaExceeded != null -> Optional.empty()
            fileNotDownloadable != null -> Optional.empty()
            fileExpired != null -> Optional.empty()
            cmekContextUnavailable != null -> Optional.empty()
            orgApiKeyLimitExceeded != null -> Optional.empty()
            workspaceApiKeyLimitExceeded != null -> Optional.empty()
            apiKeyRequesterUnconfirmed != null -> Optional.empty()
            sandboxEgressRestricted != null -> Optional.empty()
            userProfileNotFound != null -> Optional.empty()
            externalKeyInWorkspacePolicy != null -> Optional.empty()
            alreadyMember != null -> Optional.empty()
            cannotInviteEmailsWithUnverifiedDomains != null -> Optional.empty()
            emailDomainNotAllowed != null -> Optional.empty()
            inviteAlreadyExists != null -> Optional.empty()
            orgMemberLimitExceeded != null -> Optional.empty()
            rbacGroupGrantsOwnerAccess != null -> Optional.empty()
            rbacGroupOwnerAccessUnconfirmed != null -> Optional.empty()
            cannotRemoveLastMember != null -> Optional.empty()
            concurrentMembershipChange != null -> Optional.empty()
            externalKeyValidationFailed != null -> Optional.empty()
            externalKeyValidationTimedOut != null -> Optional.empty()
            keyProfileMismatch != null -> Optional.empty()
            workspacePolicyViolation != null -> Optional.empty()
            externalKeyChanged != null -> Optional.empty()
            workspaceCreatedIncomplete != null -> Optional.empty()
            baaConfirmationRequired != null -> Optional.empty()
            storageProfileMismatch != null -> Optional.empty()
            userProfileCleared != null -> Optional.empty()
            changeOutcomeUnknown != null -> Optional.empty()
            storageAttachedDuringArchive != null -> Optional.empty()
            workspaceMemberLimitExceeded != null -> Optional.empty()
            complianceApiInUse != null -> Optional.empty()
            organizationTypeNotSupported != null -> Optional.empty()
            parentOrganizationRequired != null -> Optional.empty()
            rbacRoleNotFound != null -> Optional.empty()
            unsupportedCharset != null -> Optional.empty()
            pluginNameTaken != null -> Optional.empty()
            skillNameTaken != null -> Optional.empty()
            registrationPending != null -> Optional.empty()
            scanFailed != null -> Optional.empty()
            scanPending != null -> Optional.empty()
            mcpServerNameInvalid != null -> Optional.empty()
            resumptionRequestChanged != null -> Optional.empty()
            resumptionTokenInvalid != null -> Optional.empty()
            resumptionTokenRequired != null -> Optional.empty()
            resumptionTokenUnusable != null -> Optional.empty()
            organizationMcpServersDisabled != null -> Optional.empty()
            resumptionTokenCheckUnavailable != null -> Optional.empty()
            environmentCreateDisabled != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            invalidConfigTypeChange != null -> Optional.empty()
            environmentUpdateDisabled != null -> Optional.empty()
            heartbeatPreconditionFailed != null -> Optional.empty()
            invalidMetadata != null -> Optional.empty()
            authorizationCheckUnavailable != null -> Optional.empty()
            eligibilityListNotFound != null -> Optional.empty()
            eligibilityListFileRetired != null -> Optional.empty()
            grantRequired != null -> Optional.empty()
            organizationNotEligible != null -> Optional.empty()
            providerNotAllowed != null -> Optional.empty()
            unsupportedRegion != null -> Optional.empty()
            storageAlreadyRegistered != null -> Optional.empty()
            invalidStorageArn != null -> Optional.empty()
            externalStorageInUse != null -> Optional.empty()
            externalStorageInWorkspacePolicy != null -> Optional.empty()
            storageVerificationFailed != null -> Optional.empty()
            externalKeyNotFound != null -> Optional.empty()
            externalKeyProviderMismatch != null -> Optional.empty()
            gcpProjectNotVerified != null -> Optional.empty()
            regionNotSupported != null -> Optional.empty()
            storageNotApproved != null -> Optional.empty()
            gcpProjectControlledByAnotherOrganization != null -> Optional.empty()
            storageInUse != null -> Optional.empty()
            cannotSignOutPrimaryOwner != null -> Optional.empty()
            cannotSignOutSelf != null -> Optional.empty()
            organizationNotEnrolledInBeta != null -> Optional.empty()
            cannotSignOutManagedMember != null -> Optional.empty()
            cannotSignOutMembershipAdmin != null -> Optional.empty()
            cannotSignOutOwner != null -> Optional.empty()
            cannotSignOutPrivilegedMember != null -> Optional.empty()
            approvalRequired != null -> Optional.empty()
            externalStorageNotAvailable != null -> Optional.empty()
            humanReviewNotAvailable != null -> Optional.empty()
            humanReviewOnWithExternalStorage != null -> Optional.empty()
            storageCapacityReached != null -> Optional.empty()
            storageNotAttachable != null -> Optional.empty()
            transcriptsStorageRequired != null -> Optional.empty()
            storageAttachLimitReached != null -> Optional.empty()
            storageProfileStillRequired != null -> Optional.empty()
            storageChangedConcurrently != null -> Optional.empty()
            workspaceChangedConcurrently != null -> Optional.empty()
            ipNotInAllowedRange != null -> Optional.empty()
            ipAllowlistCannotRemoveLastRange != null -> Optional.empty()
            ipAllowlistDuplicateRange != null -> Optional.of(ipAllowlistDuplicateRange.ipRange())
            ipAllowlistRangeTooBroad != null -> Optional.of(ipAllowlistRangeTooBroad.ipRange())
            ipAllowlistTooManyChanges != null -> Optional.empty()
            ipAllowlistTooManyRanges != null -> Optional.empty()
            ipAllowlistWouldLockOut != null -> Optional.empty()
            ipAllowlistChangesDisabled != null -> Optional.empty()
            ipAllowlistBusy != null -> Optional.empty()
            ipAllowlistVersionMismatch != null -> Optional.empty()
            reportPageTooLarge != null -> Optional.empty()
            tooManyReportGroups != null -> Optional.empty()
            spendLimitsAdminApiWritesNotEnabled != null -> Optional.empty()
            tooManyConnectors != null -> Optional.empty()
            tooManyConnectorRequests != null -> Optional.empty()
            connectorPreviouslyRemoved != null -> Optional.empty()
            connectorRequestDenied != null -> Optional.empty()
            connectorRequiresSetup != null -> Optional.empty()
            connectorUnavailable != null -> Optional.empty()
            legalAttestationRequired != null -> Optional.empty()
            blockNotRemoved != null -> Optional.empty()
            connectorRequestApproved != null -> Optional.empty()
            blockNotRecorded != null -> Optional.empty()
            tagKeyNotList != null -> Optional.empty()
            invalidTagValue != null -> Optional.empty()
            tagKeyArchived != null -> Optional.empty()
            tooManyListedTagValues != null -> Optional.empty()
            tagValueArchived != null -> Optional.empty()
            tagValueNotOnList != null -> Optional.empty()
            tooManyUnlistedTagValues != null -> Optional.empty()
            unknownTagKey != null -> Optional.empty()
            requestBodyTimeout != null -> Optional.empty()
            settingsDocumentLimitExceeded != null -> Optional.empty()
            settingsHistoryLimitExceeded != null -> Optional.empty()
            cmekFeatureUnsupported != null -> Optional.empty()
            rbacGroupManagedSettingsNotFound != null -> Optional.empty()
            rbacGroupOrderLimitExceeded != null -> Optional.empty()
            rbacGroupNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsRefused != null -> Optional.empty()
            apiKeyScopeMissing != null -> Optional.empty()
            claudeTagWritesNotEnabled != null -> Optional.empty()
            complianceConfigurationRestricted != null -> Optional.empty()
            organizationLevelScopedApiKeyRequired != null -> Optional.empty()
            environmentNotFound != null -> Optional.empty()
            slackChannelSetUpEnvironmentNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsConflict != null -> Optional.empty()
            bundleLimitExceeded != null -> Optional.empty()
            cmekNotRuledOut != null -> Optional.empty()
            cmekOperationUnsupported != null -> Optional.empty()
            remoteSessionsNotEnabled != null -> Optional.empty()
            bundleAttachmentNotSupported != null -> Optional.empty()
            bundleOnCall != null -> Optional.empty()
            pluginLimitExceeded != null -> Optional.empty()
            pluginNotAvailable != null -> Optional.empty()
            repositoryLimitExceeded != null -> Optional.empty()
            repositoryNotAvailable != null -> Optional.empty()
            repositoryReadOnly != null -> Optional.empty()
            repositoryRenamed != null -> Optional.empty()
            repositoryWritable != null -> Optional.empty()
            credentialAuthRequired != null -> Optional.empty()
            credentialHostNotAllowed != null -> Optional.empty()
            credentialHostRestricted != null -> Optional.empty()
            credentialLimitExceeded != null -> Optional.empty()
            credentialAlreadyExists != null -> Optional.empty()
            credentialHostInUse != null -> Optional.empty()
            credentialReadOnly != null -> Optional.empty()
            claudeTagCredentialsNotEnabled != null -> Optional.empty()
            domainLimitExceeded != null -> Optional.empty()
            domainAlreadyExists != null -> Optional.empty()
            domainReadOnly != null -> Optional.empty()
            else -> _json.getProperty<String>("ip_range").asKnown()
        }

    fun slackChannelId(): Optional<String> =
        when {
            availableToolsLimitExceeded != null -> Optional.empty()
            claudeCodeKeyCreatorNotMember != null -> Optional.empty()
            claudeCodeVersionTooOld != null -> Optional.empty()
            cmekKeyDisabled != null -> Optional.empty()
            cmekKeyNetworkBlocked != null -> Optional.empty()
            cmekNotApproved != null -> Optional.empty()
            compactionBlockAmbiguous != null -> Optional.empty()
            compactionBlockMisplaced != null -> Optional.empty()
            compactionContentMismatch != null -> Optional.empty()
            compactionIncompleteTurn != null -> Optional.empty()
            compactionNothingToSummarize != null -> Optional.empty()
            compactionSignatureInvalid != null -> Optional.empty()
            compactionTooManyToolReferences != null -> Optional.empty()
            compactionToolChangesMismatch != null -> Optional.empty()
            imageDimensionsTooLarge != null -> Optional.empty()
            inferenceGeoRequired != null -> Optional.empty()
            mediaDownloadFailed != null -> Optional.empty()
            mediaProcessingFailed != null -> Optional.empty()
            organizationOnHold != null -> Optional.empty()
            organizationUrlFetchDisabled != null -> Optional.empty()
            requestBodyEncodingInvalid != null -> Optional.empty()
            requestBodyEncodingUnsupported != null -> Optional.empty()
            requestJsonValuesLimitExceeded != null -> Optional.empty()
            threadAlreadyContinued != null -> Optional.empty()
            threadContinueInFlight != null -> Optional.empty()
            threadFingerprintMismatch != null -> Optional.empty()
            threadUnsupportedRequest != null -> Optional.empty()
            toolNameConflict != null -> Optional.empty()
            toolReferenceUnresolved != null -> Optional.empty()
            userProfileRequired != null -> Optional.empty()
            linkedOrganizationBillingUnavailable != null -> Optional.empty()
            linkedOrganizationSpendLimitReached != null -> Optional.empty()
            linkedBillingRequired != null -> Optional.empty()
            organizationMediaUrlsDisabled != null -> Optional.empty()
            userProfileBillingNotAuthorized != null -> Optional.empty()
            userProfileNotBillable != null -> Optional.empty()
            threadNotFound != null -> Optional.empty()
            skillReadBlockedUndecryptable != null -> Optional.empty()
            requestBodyTooLargeAfterDecoding != null -> Optional.empty()
            contractSpendLimitReached != null -> Optional.empty()
            enforcedSpendLimitReached != null -> Optional.empty()
            rampLimitExceeded != null -> Optional.empty()
            schemaCompilationRateLimitExceeded != null -> Optional.empty()
            cmekKeyUnreachable != null -> Optional.empty()
            storageNotReady != null -> Optional.empty()
            compactionUnavailable != null -> Optional.empty()
            documentTextLimitExceeded != null -> Optional.empty()
            workspaceHumanReviewDisabled != null -> Optional.empty()
            storageQuotaExceeded != null -> Optional.empty()
            fileNotDownloadable != null -> Optional.empty()
            fileExpired != null -> Optional.empty()
            cmekContextUnavailable != null -> Optional.empty()
            orgApiKeyLimitExceeded != null -> Optional.empty()
            workspaceApiKeyLimitExceeded != null -> Optional.empty()
            apiKeyRequesterUnconfirmed != null -> Optional.empty()
            sandboxEgressRestricted != null -> Optional.empty()
            userProfileNotFound != null -> Optional.empty()
            externalKeyInWorkspacePolicy != null -> Optional.empty()
            alreadyMember != null -> Optional.empty()
            cannotInviteEmailsWithUnverifiedDomains != null -> Optional.empty()
            emailDomainNotAllowed != null -> Optional.empty()
            inviteAlreadyExists != null -> Optional.empty()
            orgMemberLimitExceeded != null -> Optional.empty()
            rbacGroupGrantsOwnerAccess != null -> Optional.empty()
            rbacGroupOwnerAccessUnconfirmed != null -> Optional.empty()
            cannotRemoveLastMember != null -> Optional.empty()
            concurrentMembershipChange != null -> Optional.empty()
            externalKeyValidationFailed != null -> Optional.empty()
            externalKeyValidationTimedOut != null -> Optional.empty()
            keyProfileMismatch != null -> Optional.empty()
            workspacePolicyViolation != null -> Optional.empty()
            externalKeyChanged != null -> Optional.empty()
            workspaceCreatedIncomplete != null -> Optional.empty()
            baaConfirmationRequired != null -> Optional.empty()
            storageProfileMismatch != null -> Optional.empty()
            userProfileCleared != null -> Optional.empty()
            changeOutcomeUnknown != null -> Optional.empty()
            storageAttachedDuringArchive != null -> Optional.empty()
            workspaceMemberLimitExceeded != null -> Optional.empty()
            complianceApiInUse != null -> Optional.empty()
            organizationTypeNotSupported != null -> Optional.empty()
            parentOrganizationRequired != null -> Optional.empty()
            rbacRoleNotFound != null -> Optional.empty()
            unsupportedCharset != null -> Optional.empty()
            pluginNameTaken != null -> Optional.empty()
            skillNameTaken != null -> Optional.empty()
            registrationPending != null -> Optional.empty()
            scanFailed != null -> Optional.empty()
            scanPending != null -> Optional.empty()
            mcpServerNameInvalid != null -> Optional.empty()
            resumptionRequestChanged != null -> Optional.empty()
            resumptionTokenInvalid != null -> Optional.empty()
            resumptionTokenRequired != null -> Optional.empty()
            resumptionTokenUnusable != null -> Optional.empty()
            organizationMcpServersDisabled != null -> Optional.empty()
            resumptionTokenCheckUnavailable != null -> Optional.empty()
            environmentCreateDisabled != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            invalidConfigTypeChange != null -> Optional.empty()
            environmentUpdateDisabled != null -> Optional.empty()
            heartbeatPreconditionFailed != null -> Optional.empty()
            invalidMetadata != null -> Optional.empty()
            authorizationCheckUnavailable != null -> Optional.empty()
            eligibilityListNotFound != null -> Optional.empty()
            eligibilityListFileRetired != null -> Optional.empty()
            grantRequired != null -> Optional.empty()
            organizationNotEligible != null -> Optional.empty()
            providerNotAllowed != null -> Optional.empty()
            unsupportedRegion != null -> Optional.empty()
            storageAlreadyRegistered != null -> Optional.empty()
            invalidStorageArn != null -> Optional.empty()
            externalStorageInUse != null -> Optional.empty()
            externalStorageInWorkspacePolicy != null -> Optional.empty()
            storageVerificationFailed != null -> Optional.empty()
            externalKeyNotFound != null -> Optional.empty()
            externalKeyProviderMismatch != null -> Optional.empty()
            gcpProjectNotVerified != null -> Optional.empty()
            regionNotSupported != null -> Optional.empty()
            storageNotApproved != null -> Optional.empty()
            gcpProjectControlledByAnotherOrganization != null -> Optional.empty()
            storageInUse != null -> Optional.empty()
            cannotSignOutPrimaryOwner != null -> Optional.empty()
            cannotSignOutSelf != null -> Optional.empty()
            organizationNotEnrolledInBeta != null -> Optional.empty()
            cannotSignOutManagedMember != null -> Optional.empty()
            cannotSignOutMembershipAdmin != null -> Optional.empty()
            cannotSignOutOwner != null -> Optional.empty()
            cannotSignOutPrivilegedMember != null -> Optional.empty()
            approvalRequired != null -> Optional.empty()
            externalStorageNotAvailable != null -> Optional.empty()
            humanReviewNotAvailable != null -> Optional.empty()
            humanReviewOnWithExternalStorage != null -> Optional.empty()
            storageCapacityReached != null -> Optional.empty()
            storageNotAttachable != null -> Optional.empty()
            transcriptsStorageRequired != null -> Optional.empty()
            storageAttachLimitReached != null -> Optional.empty()
            storageProfileStillRequired != null -> Optional.empty()
            storageChangedConcurrently != null -> Optional.empty()
            workspaceChangedConcurrently != null -> Optional.empty()
            ipNotInAllowedRange != null -> Optional.empty()
            ipAllowlistCannotRemoveLastRange != null -> Optional.empty()
            ipAllowlistDuplicateRange != null -> Optional.empty()
            ipAllowlistRangeTooBroad != null -> Optional.empty()
            ipAllowlistTooManyChanges != null -> Optional.empty()
            ipAllowlistTooManyRanges != null -> Optional.empty()
            ipAllowlistWouldLockOut != null -> Optional.empty()
            ipAllowlistChangesDisabled != null -> Optional.empty()
            ipAllowlistBusy != null -> Optional.empty()
            ipAllowlistVersionMismatch != null -> Optional.empty()
            reportPageTooLarge != null -> Optional.empty()
            tooManyReportGroups != null -> Optional.empty()
            spendLimitsAdminApiWritesNotEnabled != null -> Optional.empty()
            tooManyConnectors != null -> Optional.empty()
            tooManyConnectorRequests != null -> Optional.empty()
            connectorPreviouslyRemoved != null -> Optional.empty()
            connectorRequestDenied != null -> Optional.empty()
            connectorRequiresSetup != null -> Optional.empty()
            connectorUnavailable != null -> Optional.empty()
            legalAttestationRequired != null -> Optional.empty()
            blockNotRemoved != null -> Optional.empty()
            connectorRequestApproved != null -> Optional.empty()
            blockNotRecorded != null -> Optional.empty()
            tagKeyNotList != null -> Optional.empty()
            invalidTagValue != null -> Optional.empty()
            tagKeyArchived != null -> Optional.empty()
            tooManyListedTagValues != null -> Optional.empty()
            tagValueArchived != null -> Optional.empty()
            tagValueNotOnList != null -> Optional.empty()
            tooManyUnlistedTagValues != null -> Optional.empty()
            unknownTagKey != null -> Optional.empty()
            requestBodyTimeout != null -> Optional.empty()
            settingsDocumentLimitExceeded != null -> Optional.empty()
            settingsHistoryLimitExceeded != null -> Optional.empty()
            cmekFeatureUnsupported != null -> Optional.empty()
            rbacGroupManagedSettingsNotFound != null -> Optional.empty()
            rbacGroupOrderLimitExceeded != null -> Optional.empty()
            rbacGroupNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsRefused != null ->
                Optional.of(slackChannelSetUpSettingsRefused.slackChannelId())
            apiKeyScopeMissing != null -> Optional.empty()
            claudeTagWritesNotEnabled != null -> Optional.empty()
            complianceConfigurationRestricted != null -> Optional.empty()
            organizationLevelScopedApiKeyRequired != null -> Optional.empty()
            environmentNotFound != null -> Optional.empty()
            slackChannelSetUpEnvironmentNotFound != null ->
                Optional.of(slackChannelSetUpEnvironmentNotFound.slackChannelId())
            slackChannelSetUpSettingsConflict != null ->
                Optional.of(slackChannelSetUpSettingsConflict.slackChannelId())
            bundleLimitExceeded != null -> Optional.empty()
            cmekNotRuledOut != null -> Optional.empty()
            cmekOperationUnsupported != null -> Optional.empty()
            remoteSessionsNotEnabled != null -> Optional.empty()
            bundleAttachmentNotSupported != null -> Optional.empty()
            bundleOnCall != null -> Optional.empty()
            pluginLimitExceeded != null -> Optional.empty()
            pluginNotAvailable != null -> Optional.empty()
            repositoryLimitExceeded != null -> Optional.empty()
            repositoryNotAvailable != null -> Optional.empty()
            repositoryReadOnly != null -> Optional.empty()
            repositoryRenamed != null -> Optional.empty()
            repositoryWritable != null -> Optional.empty()
            credentialAuthRequired != null -> Optional.empty()
            credentialHostNotAllowed != null -> Optional.empty()
            credentialHostRestricted != null -> Optional.empty()
            credentialLimitExceeded != null -> Optional.empty()
            credentialAlreadyExists != null -> Optional.empty()
            credentialHostInUse != null -> Optional.empty()
            credentialReadOnly != null -> Optional.empty()
            claudeTagCredentialsNotEnabled != null -> Optional.empty()
            domainLimitExceeded != null -> Optional.empty()
            domainAlreadyExists != null -> Optional.empty()
            domainReadOnly != null -> Optional.empty()
            else -> _json.getProperty<String>("slack_channel_id").asKnown()
        }

    fun repositories(): Optional<List<String>> =
        when {
            availableToolsLimitExceeded != null -> Optional.empty()
            claudeCodeKeyCreatorNotMember != null -> Optional.empty()
            claudeCodeVersionTooOld != null -> Optional.empty()
            cmekKeyDisabled != null -> Optional.empty()
            cmekKeyNetworkBlocked != null -> Optional.empty()
            cmekNotApproved != null -> Optional.empty()
            compactionBlockAmbiguous != null -> Optional.empty()
            compactionBlockMisplaced != null -> Optional.empty()
            compactionContentMismatch != null -> Optional.empty()
            compactionIncompleteTurn != null -> Optional.empty()
            compactionNothingToSummarize != null -> Optional.empty()
            compactionSignatureInvalid != null -> Optional.empty()
            compactionTooManyToolReferences != null -> Optional.empty()
            compactionToolChangesMismatch != null -> Optional.empty()
            imageDimensionsTooLarge != null -> Optional.empty()
            inferenceGeoRequired != null -> Optional.empty()
            mediaDownloadFailed != null -> Optional.empty()
            mediaProcessingFailed != null -> Optional.empty()
            organizationOnHold != null -> Optional.empty()
            organizationUrlFetchDisabled != null -> Optional.empty()
            requestBodyEncodingInvalid != null -> Optional.empty()
            requestBodyEncodingUnsupported != null -> Optional.empty()
            requestJsonValuesLimitExceeded != null -> Optional.empty()
            threadAlreadyContinued != null -> Optional.empty()
            threadContinueInFlight != null -> Optional.empty()
            threadFingerprintMismatch != null -> Optional.empty()
            threadUnsupportedRequest != null -> Optional.empty()
            toolNameConflict != null -> Optional.empty()
            toolReferenceUnresolved != null -> Optional.empty()
            userProfileRequired != null -> Optional.empty()
            linkedOrganizationBillingUnavailable != null -> Optional.empty()
            linkedOrganizationSpendLimitReached != null -> Optional.empty()
            linkedBillingRequired != null -> Optional.empty()
            organizationMediaUrlsDisabled != null -> Optional.empty()
            userProfileBillingNotAuthorized != null -> Optional.empty()
            userProfileNotBillable != null -> Optional.empty()
            threadNotFound != null -> Optional.empty()
            skillReadBlockedUndecryptable != null -> Optional.empty()
            requestBodyTooLargeAfterDecoding != null -> Optional.empty()
            contractSpendLimitReached != null -> Optional.empty()
            enforcedSpendLimitReached != null -> Optional.empty()
            rampLimitExceeded != null -> Optional.empty()
            schemaCompilationRateLimitExceeded != null -> Optional.empty()
            cmekKeyUnreachable != null -> Optional.empty()
            storageNotReady != null -> Optional.empty()
            compactionUnavailable != null -> Optional.empty()
            documentTextLimitExceeded != null -> Optional.empty()
            workspaceHumanReviewDisabled != null -> Optional.empty()
            storageQuotaExceeded != null -> Optional.empty()
            fileNotDownloadable != null -> Optional.empty()
            fileExpired != null -> Optional.empty()
            cmekContextUnavailable != null -> Optional.empty()
            orgApiKeyLimitExceeded != null -> Optional.empty()
            workspaceApiKeyLimitExceeded != null -> Optional.empty()
            apiKeyRequesterUnconfirmed != null -> Optional.empty()
            sandboxEgressRestricted != null -> Optional.empty()
            userProfileNotFound != null -> Optional.empty()
            externalKeyInWorkspacePolicy != null -> Optional.empty()
            alreadyMember != null -> Optional.empty()
            cannotInviteEmailsWithUnverifiedDomains != null -> Optional.empty()
            emailDomainNotAllowed != null -> Optional.empty()
            inviteAlreadyExists != null -> Optional.empty()
            orgMemberLimitExceeded != null -> Optional.empty()
            rbacGroupGrantsOwnerAccess != null -> Optional.empty()
            rbacGroupOwnerAccessUnconfirmed != null -> Optional.empty()
            cannotRemoveLastMember != null -> Optional.empty()
            concurrentMembershipChange != null -> Optional.empty()
            externalKeyValidationFailed != null -> Optional.empty()
            externalKeyValidationTimedOut != null -> Optional.empty()
            keyProfileMismatch != null -> Optional.empty()
            workspacePolicyViolation != null -> Optional.empty()
            externalKeyChanged != null -> Optional.empty()
            workspaceCreatedIncomplete != null -> Optional.empty()
            baaConfirmationRequired != null -> Optional.empty()
            storageProfileMismatch != null -> Optional.empty()
            userProfileCleared != null -> Optional.empty()
            changeOutcomeUnknown != null -> Optional.empty()
            storageAttachedDuringArchive != null -> Optional.empty()
            workspaceMemberLimitExceeded != null -> Optional.empty()
            complianceApiInUse != null -> Optional.empty()
            organizationTypeNotSupported != null -> Optional.empty()
            parentOrganizationRequired != null -> Optional.empty()
            rbacRoleNotFound != null -> Optional.empty()
            unsupportedCharset != null -> Optional.empty()
            pluginNameTaken != null -> Optional.empty()
            skillNameTaken != null -> Optional.empty()
            registrationPending != null -> Optional.empty()
            scanFailed != null -> Optional.empty()
            scanPending != null -> Optional.empty()
            mcpServerNameInvalid != null -> Optional.empty()
            resumptionRequestChanged != null -> Optional.empty()
            resumptionTokenInvalid != null -> Optional.empty()
            resumptionTokenRequired != null -> Optional.empty()
            resumptionTokenUnusable != null -> Optional.empty()
            organizationMcpServersDisabled != null -> Optional.empty()
            resumptionTokenCheckUnavailable != null -> Optional.empty()
            environmentCreateDisabled != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            invalidConfigTypeChange != null -> Optional.empty()
            environmentUpdateDisabled != null -> Optional.empty()
            heartbeatPreconditionFailed != null -> Optional.empty()
            invalidMetadata != null -> Optional.empty()
            authorizationCheckUnavailable != null -> Optional.empty()
            eligibilityListNotFound != null -> Optional.empty()
            eligibilityListFileRetired != null -> Optional.empty()
            grantRequired != null -> Optional.empty()
            organizationNotEligible != null -> Optional.empty()
            providerNotAllowed != null -> Optional.empty()
            unsupportedRegion != null -> Optional.empty()
            storageAlreadyRegistered != null -> Optional.empty()
            invalidStorageArn != null -> Optional.empty()
            externalStorageInUse != null -> Optional.empty()
            externalStorageInWorkspacePolicy != null -> Optional.empty()
            storageVerificationFailed != null -> Optional.empty()
            externalKeyNotFound != null -> Optional.empty()
            externalKeyProviderMismatch != null -> Optional.empty()
            gcpProjectNotVerified != null -> Optional.empty()
            regionNotSupported != null -> Optional.empty()
            storageNotApproved != null -> Optional.empty()
            gcpProjectControlledByAnotherOrganization != null -> Optional.empty()
            storageInUse != null -> Optional.empty()
            cannotSignOutPrimaryOwner != null -> Optional.empty()
            cannotSignOutSelf != null -> Optional.empty()
            organizationNotEnrolledInBeta != null -> Optional.empty()
            cannotSignOutManagedMember != null -> Optional.empty()
            cannotSignOutMembershipAdmin != null -> Optional.empty()
            cannotSignOutOwner != null -> Optional.empty()
            cannotSignOutPrivilegedMember != null -> Optional.empty()
            approvalRequired != null -> Optional.empty()
            externalStorageNotAvailable != null -> Optional.empty()
            humanReviewNotAvailable != null -> Optional.empty()
            humanReviewOnWithExternalStorage != null -> Optional.empty()
            storageCapacityReached != null -> Optional.empty()
            storageNotAttachable != null -> Optional.empty()
            transcriptsStorageRequired != null -> Optional.empty()
            storageAttachLimitReached != null -> Optional.empty()
            storageProfileStillRequired != null -> Optional.empty()
            storageChangedConcurrently != null -> Optional.empty()
            workspaceChangedConcurrently != null -> Optional.empty()
            ipNotInAllowedRange != null -> Optional.empty()
            ipAllowlistCannotRemoveLastRange != null -> Optional.empty()
            ipAllowlistDuplicateRange != null -> Optional.empty()
            ipAllowlistRangeTooBroad != null -> Optional.empty()
            ipAllowlistTooManyChanges != null -> Optional.empty()
            ipAllowlistTooManyRanges != null -> Optional.empty()
            ipAllowlistWouldLockOut != null -> Optional.empty()
            ipAllowlistChangesDisabled != null -> Optional.empty()
            ipAllowlistBusy != null -> Optional.empty()
            ipAllowlistVersionMismatch != null -> Optional.empty()
            reportPageTooLarge != null -> Optional.empty()
            tooManyReportGroups != null -> Optional.empty()
            spendLimitsAdminApiWritesNotEnabled != null -> Optional.empty()
            tooManyConnectors != null -> Optional.empty()
            tooManyConnectorRequests != null -> Optional.empty()
            connectorPreviouslyRemoved != null -> Optional.empty()
            connectorRequestDenied != null -> Optional.empty()
            connectorRequiresSetup != null -> Optional.empty()
            connectorUnavailable != null -> Optional.empty()
            legalAttestationRequired != null -> Optional.empty()
            blockNotRemoved != null -> Optional.empty()
            connectorRequestApproved != null -> Optional.empty()
            blockNotRecorded != null -> Optional.empty()
            tagKeyNotList != null -> Optional.empty()
            invalidTagValue != null -> Optional.empty()
            tagKeyArchived != null -> Optional.empty()
            tooManyListedTagValues != null -> Optional.empty()
            tagValueArchived != null -> Optional.empty()
            tagValueNotOnList != null -> Optional.empty()
            tooManyUnlistedTagValues != null -> Optional.empty()
            unknownTagKey != null -> Optional.empty()
            requestBodyTimeout != null -> Optional.empty()
            settingsDocumentLimitExceeded != null -> Optional.empty()
            settingsHistoryLimitExceeded != null -> Optional.empty()
            cmekFeatureUnsupported != null -> Optional.empty()
            rbacGroupManagedSettingsNotFound != null -> Optional.empty()
            rbacGroupOrderLimitExceeded != null -> Optional.empty()
            rbacGroupNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsRefused != null -> Optional.empty()
            apiKeyScopeMissing != null -> Optional.empty()
            claudeTagWritesNotEnabled != null -> Optional.empty()
            complianceConfigurationRestricted != null -> Optional.empty()
            organizationLevelScopedApiKeyRequired != null -> Optional.empty()
            environmentNotFound != null -> Optional.empty()
            slackChannelSetUpEnvironmentNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsConflict != null -> Optional.empty()
            bundleLimitExceeded != null -> Optional.empty()
            cmekNotRuledOut != null -> Optional.empty()
            cmekOperationUnsupported != null -> Optional.empty()
            remoteSessionsNotEnabled != null -> Optional.empty()
            bundleAttachmentNotSupported != null -> Optional.empty()
            bundleOnCall != null -> Optional.empty()
            pluginLimitExceeded != null -> Optional.empty()
            pluginNotAvailable != null -> Optional.empty()
            repositoryLimitExceeded != null -> Optional.empty()
            repositoryNotAvailable != null -> Optional.of(repositoryNotAvailable.repositories())
            repositoryReadOnly != null -> Optional.of(repositoryReadOnly.repositories())
            repositoryRenamed != null -> Optional.empty()
            repositoryWritable != null -> Optional.of(repositoryWritable.repositories())
            credentialAuthRequired != null -> Optional.empty()
            credentialHostNotAllowed != null -> Optional.empty()
            credentialHostRestricted != null -> Optional.empty()
            credentialLimitExceeded != null -> Optional.empty()
            credentialAlreadyExists != null -> Optional.empty()
            credentialHostInUse != null -> Optional.empty()
            credentialReadOnly != null -> Optional.empty()
            claudeTagCredentialsNotEnabled != null -> Optional.empty()
            domainLimitExceeded != null -> Optional.empty()
            domainAlreadyExists != null -> Optional.empty()
            domainReadOnly != null -> Optional.empty()
            else -> _json.getProperty<List<String>>("repositories").asKnown()
        }

    fun credentialId(): Optional<String> =
        when {
            availableToolsLimitExceeded != null -> Optional.empty()
            claudeCodeKeyCreatorNotMember != null -> Optional.empty()
            claudeCodeVersionTooOld != null -> Optional.empty()
            cmekKeyDisabled != null -> Optional.empty()
            cmekKeyNetworkBlocked != null -> Optional.empty()
            cmekNotApproved != null -> Optional.empty()
            compactionBlockAmbiguous != null -> Optional.empty()
            compactionBlockMisplaced != null -> Optional.empty()
            compactionContentMismatch != null -> Optional.empty()
            compactionIncompleteTurn != null -> Optional.empty()
            compactionNothingToSummarize != null -> Optional.empty()
            compactionSignatureInvalid != null -> Optional.empty()
            compactionTooManyToolReferences != null -> Optional.empty()
            compactionToolChangesMismatch != null -> Optional.empty()
            imageDimensionsTooLarge != null -> Optional.empty()
            inferenceGeoRequired != null -> Optional.empty()
            mediaDownloadFailed != null -> Optional.empty()
            mediaProcessingFailed != null -> Optional.empty()
            organizationOnHold != null -> Optional.empty()
            organizationUrlFetchDisabled != null -> Optional.empty()
            requestBodyEncodingInvalid != null -> Optional.empty()
            requestBodyEncodingUnsupported != null -> Optional.empty()
            requestJsonValuesLimitExceeded != null -> Optional.empty()
            threadAlreadyContinued != null -> Optional.empty()
            threadContinueInFlight != null -> Optional.empty()
            threadFingerprintMismatch != null -> Optional.empty()
            threadUnsupportedRequest != null -> Optional.empty()
            toolNameConflict != null -> Optional.empty()
            toolReferenceUnresolved != null -> Optional.empty()
            userProfileRequired != null -> Optional.empty()
            linkedOrganizationBillingUnavailable != null -> Optional.empty()
            linkedOrganizationSpendLimitReached != null -> Optional.empty()
            linkedBillingRequired != null -> Optional.empty()
            organizationMediaUrlsDisabled != null -> Optional.empty()
            userProfileBillingNotAuthorized != null -> Optional.empty()
            userProfileNotBillable != null -> Optional.empty()
            threadNotFound != null -> Optional.empty()
            skillReadBlockedUndecryptable != null -> Optional.empty()
            requestBodyTooLargeAfterDecoding != null -> Optional.empty()
            contractSpendLimitReached != null -> Optional.empty()
            enforcedSpendLimitReached != null -> Optional.empty()
            rampLimitExceeded != null -> Optional.empty()
            schemaCompilationRateLimitExceeded != null -> Optional.empty()
            cmekKeyUnreachable != null -> Optional.empty()
            storageNotReady != null -> Optional.empty()
            compactionUnavailable != null -> Optional.empty()
            documentTextLimitExceeded != null -> Optional.empty()
            workspaceHumanReviewDisabled != null -> Optional.empty()
            storageQuotaExceeded != null -> Optional.empty()
            fileNotDownloadable != null -> Optional.empty()
            fileExpired != null -> Optional.empty()
            cmekContextUnavailable != null -> Optional.empty()
            orgApiKeyLimitExceeded != null -> Optional.empty()
            workspaceApiKeyLimitExceeded != null -> Optional.empty()
            apiKeyRequesterUnconfirmed != null -> Optional.empty()
            sandboxEgressRestricted != null -> Optional.empty()
            userProfileNotFound != null -> Optional.empty()
            externalKeyInWorkspacePolicy != null -> Optional.empty()
            alreadyMember != null -> Optional.empty()
            cannotInviteEmailsWithUnverifiedDomains != null -> Optional.empty()
            emailDomainNotAllowed != null -> Optional.empty()
            inviteAlreadyExists != null -> Optional.empty()
            orgMemberLimitExceeded != null -> Optional.empty()
            rbacGroupGrantsOwnerAccess != null -> Optional.empty()
            rbacGroupOwnerAccessUnconfirmed != null -> Optional.empty()
            cannotRemoveLastMember != null -> Optional.empty()
            concurrentMembershipChange != null -> Optional.empty()
            externalKeyValidationFailed != null -> Optional.empty()
            externalKeyValidationTimedOut != null -> Optional.empty()
            keyProfileMismatch != null -> Optional.empty()
            workspacePolicyViolation != null -> Optional.empty()
            externalKeyChanged != null -> Optional.empty()
            workspaceCreatedIncomplete != null -> Optional.empty()
            baaConfirmationRequired != null -> Optional.empty()
            storageProfileMismatch != null -> Optional.empty()
            userProfileCleared != null -> Optional.empty()
            changeOutcomeUnknown != null -> Optional.empty()
            storageAttachedDuringArchive != null -> Optional.empty()
            workspaceMemberLimitExceeded != null -> Optional.empty()
            complianceApiInUse != null -> Optional.empty()
            organizationTypeNotSupported != null -> Optional.empty()
            parentOrganizationRequired != null -> Optional.empty()
            rbacRoleNotFound != null -> Optional.empty()
            unsupportedCharset != null -> Optional.empty()
            pluginNameTaken != null -> Optional.empty()
            skillNameTaken != null -> Optional.empty()
            registrationPending != null -> Optional.empty()
            scanFailed != null -> Optional.empty()
            scanPending != null -> Optional.empty()
            mcpServerNameInvalid != null -> Optional.empty()
            resumptionRequestChanged != null -> Optional.empty()
            resumptionTokenInvalid != null -> Optional.empty()
            resumptionTokenRequired != null -> Optional.empty()
            resumptionTokenUnusable != null -> Optional.empty()
            organizationMcpServersDisabled != null -> Optional.empty()
            resumptionTokenCheckUnavailable != null -> Optional.empty()
            environmentCreateDisabled != null -> Optional.empty()
            environmentArchived != null -> Optional.empty()
            invalidConfigTypeChange != null -> Optional.empty()
            environmentUpdateDisabled != null -> Optional.empty()
            heartbeatPreconditionFailed != null -> Optional.empty()
            invalidMetadata != null -> Optional.empty()
            authorizationCheckUnavailable != null -> Optional.empty()
            eligibilityListNotFound != null -> Optional.empty()
            eligibilityListFileRetired != null -> Optional.empty()
            grantRequired != null -> Optional.empty()
            organizationNotEligible != null -> Optional.empty()
            providerNotAllowed != null -> Optional.empty()
            unsupportedRegion != null -> Optional.empty()
            storageAlreadyRegistered != null -> Optional.empty()
            invalidStorageArn != null -> Optional.empty()
            externalStorageInUse != null -> Optional.empty()
            externalStorageInWorkspacePolicy != null -> Optional.empty()
            storageVerificationFailed != null -> Optional.empty()
            externalKeyNotFound != null -> Optional.empty()
            externalKeyProviderMismatch != null -> Optional.empty()
            gcpProjectNotVerified != null -> Optional.empty()
            regionNotSupported != null -> Optional.empty()
            storageNotApproved != null -> Optional.empty()
            gcpProjectControlledByAnotherOrganization != null -> Optional.empty()
            storageInUse != null -> Optional.empty()
            cannotSignOutPrimaryOwner != null -> Optional.empty()
            cannotSignOutSelf != null -> Optional.empty()
            organizationNotEnrolledInBeta != null -> Optional.empty()
            cannotSignOutManagedMember != null -> Optional.empty()
            cannotSignOutMembershipAdmin != null -> Optional.empty()
            cannotSignOutOwner != null -> Optional.empty()
            cannotSignOutPrivilegedMember != null -> Optional.empty()
            approvalRequired != null -> Optional.empty()
            externalStorageNotAvailable != null -> Optional.empty()
            humanReviewNotAvailable != null -> Optional.empty()
            humanReviewOnWithExternalStorage != null -> Optional.empty()
            storageCapacityReached != null -> Optional.empty()
            storageNotAttachable != null -> Optional.empty()
            transcriptsStorageRequired != null -> Optional.empty()
            storageAttachLimitReached != null -> Optional.empty()
            storageProfileStillRequired != null -> Optional.empty()
            storageChangedConcurrently != null -> Optional.empty()
            workspaceChangedConcurrently != null -> Optional.empty()
            ipNotInAllowedRange != null -> Optional.empty()
            ipAllowlistCannotRemoveLastRange != null -> Optional.empty()
            ipAllowlistDuplicateRange != null -> Optional.empty()
            ipAllowlistRangeTooBroad != null -> Optional.empty()
            ipAllowlistTooManyChanges != null -> Optional.empty()
            ipAllowlistTooManyRanges != null -> Optional.empty()
            ipAllowlistWouldLockOut != null -> Optional.empty()
            ipAllowlistChangesDisabled != null -> Optional.empty()
            ipAllowlistBusy != null -> Optional.empty()
            ipAllowlistVersionMismatch != null -> Optional.empty()
            reportPageTooLarge != null -> Optional.empty()
            tooManyReportGroups != null -> Optional.empty()
            spendLimitsAdminApiWritesNotEnabled != null -> Optional.empty()
            tooManyConnectors != null -> Optional.empty()
            tooManyConnectorRequests != null -> Optional.empty()
            connectorPreviouslyRemoved != null -> Optional.empty()
            connectorRequestDenied != null -> Optional.empty()
            connectorRequiresSetup != null -> Optional.empty()
            connectorUnavailable != null -> Optional.empty()
            legalAttestationRequired != null -> Optional.empty()
            blockNotRemoved != null -> Optional.empty()
            connectorRequestApproved != null -> Optional.empty()
            blockNotRecorded != null -> Optional.empty()
            tagKeyNotList != null -> Optional.empty()
            invalidTagValue != null -> Optional.empty()
            tagKeyArchived != null -> Optional.empty()
            tooManyListedTagValues != null -> Optional.empty()
            tagValueArchived != null -> Optional.empty()
            tagValueNotOnList != null -> Optional.empty()
            tooManyUnlistedTagValues != null -> Optional.empty()
            unknownTagKey != null -> Optional.empty()
            requestBodyTimeout != null -> Optional.empty()
            settingsDocumentLimitExceeded != null -> Optional.empty()
            settingsHistoryLimitExceeded != null -> Optional.empty()
            cmekFeatureUnsupported != null -> Optional.empty()
            rbacGroupManagedSettingsNotFound != null -> Optional.empty()
            rbacGroupOrderLimitExceeded != null -> Optional.empty()
            rbacGroupNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsRefused != null -> Optional.empty()
            apiKeyScopeMissing != null -> Optional.empty()
            claudeTagWritesNotEnabled != null -> Optional.empty()
            complianceConfigurationRestricted != null -> Optional.empty()
            organizationLevelScopedApiKeyRequired != null -> Optional.empty()
            environmentNotFound != null -> Optional.empty()
            slackChannelSetUpEnvironmentNotFound != null -> Optional.empty()
            slackChannelSetUpSettingsConflict != null -> Optional.empty()
            bundleLimitExceeded != null -> Optional.empty()
            cmekNotRuledOut != null -> Optional.empty()
            cmekOperationUnsupported != null -> Optional.empty()
            remoteSessionsNotEnabled != null -> Optional.empty()
            bundleAttachmentNotSupported != null -> Optional.empty()
            bundleOnCall != null -> Optional.empty()
            pluginLimitExceeded != null -> Optional.empty()
            pluginNotAvailable != null -> Optional.empty()
            repositoryLimitExceeded != null -> Optional.empty()
            repositoryNotAvailable != null -> Optional.empty()
            repositoryReadOnly != null -> Optional.empty()
            repositoryRenamed != null -> Optional.empty()
            repositoryWritable != null -> Optional.empty()
            credentialAuthRequired != null -> Optional.empty()
            credentialHostNotAllowed != null -> Optional.empty()
            credentialHostRestricted != null -> Optional.empty()
            credentialLimitExceeded != null -> Optional.empty()
            credentialAlreadyExists != null -> Optional.of(credentialAlreadyExists.credentialId())
            credentialHostInUse != null -> Optional.of(credentialHostInUse.credentialId())
            credentialReadOnly != null -> Optional.empty()
            claudeTagCredentialsNotEnabled != null -> Optional.empty()
            domainLimitExceeded != null -> Optional.empty()
            domainAlreadyExists != null -> Optional.empty()
            domainReadOnly != null -> Optional.empty()
            else -> _json.getProperty<String>("credential_id").asKnown()
        }

    /** The tools available after a message exceed a limit on their number or their size. */
    fun availableToolsLimitExceeded(): Optional<AvailableToolsLimitExceededErrorDetails> =
        Optional.ofNullable(availableToolsLimitExceeded)

    /**
     * The API key belongs to the Claude Code workspace, and the user who created it is no longer a
     * member of the organization or of that workspace.
     */
    fun claudeCodeKeyCreatorNotMember(): Optional<ClaudeCodeKeyCreatorNotMemberErrorDetails> =
        Optional.ofNullable(claudeCodeKeyCreatorNotMember)

    /**
     * The request comes from a Claude Code version older than the minimum that the requested model
     * or the organization requires. Update Claude Code, then retry.
     */
    fun claudeCodeVersionTooOld(): Optional<ClaudeCodeVersionTooOldErrorDetails> =
        Optional.ofNullable(claudeCodeVersionTooOld)

    /**
     * The workspace's customer-managed encryption key is disabled or revoked. Re-enable the key,
     * then retry.
     */
    fun cmekKeyDisabled(): Optional<CmekKeyDisabledErrorDetails> =
        Optional.ofNullable(cmekKeyDisabled)

    /**
     * The key management service's network access controls blocked the request to the workspace's
     * customer-managed encryption key. The key itself may be healthy.
     */
    fun cmekKeyNetworkBlocked(): Optional<CmekKeyNetworkBlockedErrorDetails> =
        Optional.ofNullable(cmekKeyNetworkBlocked)

    /**
     * Anthropic has not approved customer-managed encryption keys for the organization, project or
     * user profile this request applies to, or has paused or withdrawn its approval. If you did not
     * expect this, contact Anthropic.
     */
    fun cmekNotApproved(): Optional<CmekNotApprovedErrorDetails> =
        Optional.ofNullable(cmekNotApproved)

    /**
     * `messages` holds more than one `compaction` block with content. Send only the block the
     * conversation returned last.
     */
    fun compactionBlockAmbiguous(): Optional<CompactionBlockAmbiguousErrorDetails> =
        Optional.ofNullable(compactionBlockAmbiguous)

    /**
     * The `compaction` block is not the first block of the conversation, or is in a `system`
     * message.
     */
    fun compactionBlockMisplaced(): Optional<CompactionBlockMisplacedErrorDetails> =
        Optional.ofNullable(compactionBlockMisplaced)

    /** The `compaction` block's `content` differs from the text its `signature` recorded. */
    fun compactionContentMismatch(): Optional<CompactionContentMismatchErrorDetails> =
        Optional.ofNullable(compactionContentMismatch)

    /** The compaction request ends on an `assistant` turn that is not finished. */
    fun compactionIncompleteTurn(): Optional<CompactionIncompleteTurnErrorDetails> =
        Optional.ofNullable(compactionIncompleteTurn)

    /** `messages` holds no `user` or `assistant` content to summarize or adopt. */
    fun compactionNothingToSummarize(): Optional<CompactionNothingToSummarizeErrorDetails> =
        Optional.ofNullable(compactionNothingToSummarize)

    /** The `compaction` block's `signature` does not verify. */
    fun compactionSignatureInvalid(): Optional<CompactionSignatureInvalidErrorDetails> =
        Optional.ofNullable(compactionSignatureInvalid)

    /** The conversation references more distinct tools than a `compaction` block can record. */
    fun compactionTooManyToolReferences(): Optional<CompactionTooManyToolReferencesErrorDetails> =
        Optional.ofNullable(compactionTooManyToolReferences)

    /** The `compaction` block's `tool_changes` differs from what was returned with the block. */
    fun compactionToolChangesMismatch(): Optional<CompactionToolChangesMismatchErrorDetails> =
        Optional.ofNullable(compactionToolChangesMismatch)

    /**
     * The longest side of one or more images in the request exceeds the image size limit. Scale
     * each image in `paths` so that neither side exceeds `max_side_length_pixels`, or remove it,
     * then retry.
     */
    fun imageDimensionsTooLarge(): Optional<ImageDimensionsTooLargeErrorDetails> =
        Optional.ofNullable(imageDimensionsTooLarge)

    /**
     * The request sets no `inference_geo`, and its workspace has no default inference geo that the
     * request can use. Set `inference_geo` on the request, or set the workspace's default.
     */
    fun inferenceGeoRequired(): Optional<InferenceGeoRequiredErrorDetails> =
        Optional.ofNullable(inferenceGeoRequired)

    /**
     * One or more images or documents in the request could not be downloaded from their URLs, and
     * trying again is not expected to help. Fix the URL of each block in `paths`, send its content
     * another way, or remove it, then retry.
     */
    fun mediaDownloadFailed(): Optional<MediaDownloadFailedErrorDetails> =
        Optional.ofNullable(mediaDownloadFailed)

    /**
     * The content of one or more images or documents in the request is corrupt, is not the kind of
     * file that the block takes, or cannot be rendered. Replace or remove each block in `paths`,
     * then retry. Token counting stops at the first PDF that fails, and then lists only that block.
     */
    fun mediaProcessingFailed(): Optional<MediaProcessingFailedErrorDetails> =
        Optional.ofNullable(mediaProcessingFailed)

    /**
     * Anthropic has disabled the organization for trust and safety reasons. An organization
     * disabled for any other reason, such as billing, does not get this code. `appeal_url`, when
     * present, is where the organization can appeal.
     */
    fun organizationOnHold(): Optional<OrganizationOnHoldErrorDetails> =
        Optional.ofNullable(organizationOnHold)

    /**
     * Anthropic has turned off URL image and document sources, the `web_fetch` tool and
     * `mcp_servers` for the organization, so the request cannot use them.
     */
    fun organizationUrlFetchDisabled(): Optional<OrganizationUrlFetchDisabledErrorDetails> =
        Optional.ofNullable(organizationUrlFetchDisabled)

    /** The request body is not valid for its `Content-Encoding`. */
    fun requestBodyEncodingInvalid(): Optional<RequestBodyEncodingInvalidErrorDetails> =
        Optional.ofNullable(requestBodyEncodingInvalid)

    /** The request's `Content-Encoding` is not supported. */
    fun requestBodyEncodingUnsupported(): Optional<RequestBodyEncodingUnsupportedErrorDetails> =
        Optional.ofNullable(requestBodyEncodingUnsupported)

    /**
     * The request body holds more JSON values than the limit. Each string, number, boolean, null,
     * array and object counts, at any depth; object keys do not. Send a request with fewer values.
     */
    fun requestJsonValuesLimitExceeded(): Optional<RequestJsonValuesLimitExceededErrorDetails> =
        Optional.ofNullable(requestJsonValuesLimitExceeded)

    /**
     * The response that `previous_message_id` names has already been continued, and each response
     * can be continued only once. Continue from the Thread's most recent response `id`.
     */
    fun threadAlreadyContinued(): Optional<ThreadAlreadyContinuedErrorDetails> =
        Optional.ofNullable(threadAlreadyContinued)

    /**
     * Another request is still continuing from the same `previous_message_id`. Wait for it to
     * complete and continue from its response `id`, or replay the full conversation with `thread:
     * {"type": "create"}`.
     */
    fun threadContinueInFlight(): Optional<ThreadContinueInFlightErrorDetails> =
        Optional.ofNullable(threadContinueInFlight)

    /**
     * A field that must stay the same across a Thread's turns differs from the value stored with
     * the Thread; the message names each such field. Send the stored values, or replay the full
     * conversation with `thread: {"type": "create"}` to change them.
     */
    fun threadFingerprintMismatch(): Optional<ThreadFingerprintMismatchErrorDetails> =
        Optional.ofNullable(threadFingerprintMismatch)

    /**
     * The request combines `thread` with a request field or an organization setting that Threads do
     * not support; `unsupported`, when present, names it. Send the full conversation without
     * `thread`, or change that field.
     */
    fun threadUnsupportedRequest(): Optional<ThreadUnsupportedRequestErrorDetails> =
        Optional.ofNullable(threadUnsupportedRequest)

    /**
     * A tool made available in `messages` takes a name that an available tool of another kind, or
     * of another MCP server, already holds.
     */
    fun toolNameConflict(): Optional<ToolNameConflictErrorDetails> =
        Optional.ofNullable(toolNameConflict)

    /**
     * A tool change or MCP tool listing references a tool or MCP server that is not defined at that
     * position in the conversation.
     */
    fun toolReferenceUnresolved(): Optional<ToolReferenceUnresolvedErrorDetails> =
        Optional.ofNullable(toolReferenceUnresolved)

    /**
     * The request sets `billing_policy.bill_to` to `"user_profile"` but names no user profile. Name
     * the profile to bill in the `anthropic-user-profile-id` header.
     */
    fun userProfileRequired(): Optional<UserProfileRequiredErrorDetails> =
        Optional.ofNullable(userProfileRequired)

    /**
     * Anthropic cannot currently bill the organization linked to the request's user profile, for a
     * reason that lies with that organization's own account. The response does not say what the
     * reason is.
     */
    fun linkedOrganizationBillingUnavailable():
        Optional<LinkedOrganizationBillingUnavailableErrorDetails> =
        Optional.ofNullable(linkedOrganizationBillingUnavailable)

    /**
     * The organization linked to the request's user profile has reached a spend limit that it set,
     * or lacks credit for the request. The response does not say which applies.
     */
    fun linkedOrganizationSpendLimitReached():
        Optional<LinkedOrganizationSpendLimitReachedErrorDetails> =
        Optional.ofNullable(linkedOrganizationSpendLimitReached)

    /**
     * The organization can only send requests that are billed to a customer through Linked billing.
     * This request doesn't bill a user profile, or it bills one that's linked to the organization
     * itself. Set `billing_policy.bill_to` to `"user_profile"` and name the customer's user profile
     * in the `anthropic-user-profile-id` header.
     */
    fun linkedBillingRequired(): Optional<LinkedBillingRequiredErrorDetails> =
        Optional.ofNullable(linkedBillingRequired)

    /**
     * An admin of the organization has turned off URL sources in the Console, so the request cannot
     * give an image or document by URL.
     */
    fun organizationMediaUrlsDisabled(): Optional<OrganizationMediaUrlsDisabledErrorDetails> =
        Optional.ofNullable(organizationMediaUrlsDisabled)

    /**
     * The customer that the request's user profile represents has not authorized the caller to bill
     * them, or the authorization that the request's credential uses has ended. The response does
     * not say which applies.
     */
    fun userProfileBillingNotAuthorized(): Optional<UserProfileBillingNotAuthorizedErrorDetails> =
        Optional.ofNullable(userProfileBillingNotAuthorized)

    /**
     * The request's user profile cannot be billed. The response gives no more specific error code
     * and does not say what the reason is.
     */
    fun userProfileNotBillable(): Optional<UserProfileNotBillableErrorDetails> =
        Optional.ofNullable(userProfileNotBillable)

    /**
     * No usable Thread state was found for `previous_message_id`. Replay the full conversation with
     * `thread: {"type": "create"}` to start a new Thread.
     */
    fun threadNotFound(): Optional<ThreadNotFoundErrorDetails> = Optional.ofNullable(threadNotFound)

    /**
     * A custom skill the request names is stored under an encryption key state the workspace cannot
     * currently decrypt.
     */
    fun skillReadBlockedUndecryptable(): Optional<SkillReadBlockedUndecryptableErrorDetails> =
        Optional.ofNullable(skillReadBlockedUndecryptable)

    /** The compressed request body exceeds the request size limit once decoded. */
    fun requestBodyTooLargeAfterDecoding(): Optional<RequestBodyTooLargeAfterDecodingErrorDetails> =
        Optional.ofNullable(requestBodyTooLargeAfterDecoding)

    /** The organization has reached the spend limit of its contract. */
    fun contractSpendLimitReached(): Optional<ContractSpendLimitReachedErrorDetails> =
        Optional.ofNullable(contractSpendLimitReached)

    /** The organization has crossed the monthly API usage threshold of its API tier. */
    fun enforcedSpendLimitReached(): Optional<EnforcedSpendLimitReachedErrorDetails> =
        Optional.ofNullable(enforcedSpendLimitReached)

    /**
     * The request would exceed a ramp limit, which caps how fast usage can grow. Retry after the
     * time in the `retry-after` header.
     */
    fun rampLimitExceeded(): Optional<RampLimitExceededErrorDetails> =
        Optional.ofNullable(rampLimitExceeded)

    /**
     * The request's JSON schemas can't be compiled now, usually because the organization reached
     * its schema compilation limit. Retry after the time in the `retry-after` header.
     */
    fun schemaCompilationRateLimitExceeded():
        Optional<SchemaCompilationRateLimitExceededErrorDetails> =
        Optional.ofNullable(schemaCompilationRateLimitExceeded)

    /**
     * The workspace's customer-managed encryption key could not be reached. Retry the request; if
     * this continues, check that the key is available in your key management service, or contact
     * Anthropic support.
     */
    fun cmekKeyUnreachable(): Optional<CmekKeyUnreachableErrorDetails> =
        Optional.ofNullable(cmekKeyUnreachable)

    /**
     * This workspace's storage isn't ready. Try again in a minute. If it still isn't ready after 10
     * minutes, check its status under Storage destinations in the Claude Console, then contact your
     * Anthropic account team.
     */
    fun storageNotReady(): Optional<StorageNotReadyErrorDetails> =
        Optional.ofNullable(storageNotReady)

    /** The compaction could not be completed for a transient server reason. Retry the request. */
    fun compactionUnavailable(): Optional<CompactionUnavailableErrorDetails> =
        Optional.ofNullable(compactionUnavailable)

    /**
     * The request's PDFs hold too much text, or its cited documents and web search results could be
     * split into too many sentences. Send less text.
     */
    fun documentTextLimitExceeded(): Optional<DocumentTextLimitExceededErrorDetails> =
        Optional.ofNullable(documentTextLimitExceeded)

    /**
     * The request's Workspace has Human Review turned off, and this operation is not available
     * there. Use a Workspace with Human Review on.
     */
    fun workspaceHumanReviewDisabled(): Optional<WorkspaceHumanReviewDisabledErrorDetails> =
        Optional.ofNullable(workspaceHumanReviewDisabled)

    /**
     * The organization's file storage quota is exhausted. Delete files to free up space, then retry
     * the upload.
     */
    fun storageQuotaExceeded(): Optional<StorageQuotaExceededErrorDetails> =
        Optional.ofNullable(storageQuotaExceeded)

    /**
     * The file has `downloadable: false`. Only files generated by a tool, such as the code
     * execution tool, can be downloaded.
     */
    fun fileNotDownloadable(): Optional<FileNotDownloadableErrorDetails> =
        Optional.ofNullable(fileNotDownloadable)

    /** The file's `expires_at` has passed, so its content is no longer available. */
    fun fileExpired(): Optional<FileExpiredErrorDetails> = Optional.ofNullable(fileExpired)

    /**
     * The workspace's encryption settings could not be read, so the request was refused. Retry in a
     * few minutes.
     */
    fun cmekContextUnavailable(): Optional<CmekContextUnavailableErrorDetails> =
        Optional.ofNullable(cmekContextUnavailable)

    /** The organization has reached its limit of active API keys. */
    fun orgApiKeyLimitExceeded(): Optional<OrgApiKeyLimitExceededErrorDetails> =
        Optional.ofNullable(orgApiKeyLimitExceeded)

    /** The workspace has reached its limit of active API keys. */
    fun workspaceApiKeyLimitExceeded(): Optional<WorkspaceApiKeyLimitExceededErrorDetails> =
        Optional.ofNullable(workspaceApiKeyLimitExceeded)

    /**
     * The API could not confirm that this request came from your organization, so it refused a
     * change to an API key. If you were updating an API key, the key did not change. If you were
     * archiving a service account, it is archived, but some of its API keys are not. If you were
     * removing a user, they are still a member, but they may be signed out and some of their API
     * keys may be turned off. It is safe to send the same request again. If the error continues,
     * contact Anthropic support and give them the `request_id` from this response.
     */
    fun apiKeyRequesterUnconfirmed(): Optional<ApiKeyRequesterUnconfirmedErrorDetails> =
        Optional.ofNullable(apiKeyRequesterUnconfirmed)

    /**
     * The request came from a Claude sandbox with restricted network access, which is not allowed
     * to make this request. Send it from outside the sandbox, or from a sandbox with unrestricted
     * network access.
     */
    fun sandboxEgressRestricted(): Optional<SandboxEgressRestrictedErrorDetails> =
        Optional.ofNullable(sandboxEgressRestricted)

    /**
     * The request depends on a user profile that does not exist in the organization or is no longer
     * active. The request either names this user profile by ID, or names a resource, such as an
     * External Key, that is bound to it.
     */
    fun userProfileNotFound(): Optional<UserProfileNotFoundErrorDetails> =
        Optional.ofNullable(userProfileNotFound)

    /**
     * The External Key can't be deleted or reconfigured while the organization's Workspace Policy
     * lists it as an allowed key.
     */
    fun externalKeyInWorkspacePolicy(): Optional<ExternalKeyInWorkspacePolicyErrorDetails> =
        Optional.ofNullable(externalKeyInWorkspacePolicy)

    /**
     * The email address already belongs to a user in the organization. The message names the user.
     */
    fun alreadyMember(): Optional<AlreadyMemberErrorDetails> = Optional.ofNullable(alreadyMember)

    /**
     * The email address's domain is not one of the verified domains of the organization's parent
     * organization.
     */
    fun cannotInviteEmailsWithUnverifiedDomains():
        Optional<CannotInviteEmailsWithUnverifiedDomainsErrorDetails> =
        Optional.ofNullable(cannotInviteEmailsWithUnverifiedDomains)

    /**
     * The organization restricts invites to an allowed list of email domains, and the list is empty
     * or does not include the email address's domain.
     */
    fun emailDomainNotAllowed(): Optional<EmailDomainNotAllowedErrorDetails> =
        Optional.ofNullable(emailDomainNotAllowed)

    /** A pending invite already exists for the email address. The message names the invite. */
    fun inviteAlreadyExists(): Optional<InviteAlreadyExistsErrorDetails> =
        Optional.ofNullable(inviteAlreadyExists)

    /**
     * The organization has reached the member limit that Anthropic set for it. Pending invites
     * count toward the limit.
     */
    fun orgMemberLimitExceeded(): Optional<OrgMemberLimitExceededErrorDetails> =
        Optional.ofNullable(orgMemberLimitExceeded)

    /**
     * A role attached to an RBAC Group in the request grants owner access, so this API does not add
     * members to that group (directly or through an invite), remove its members, or delete it. Make
     * the change in the organization's admin settings in Claude.
     */
    fun rbacGroupGrantsOwnerAccess(): Optional<RbacGroupGrantsOwnerAccessErrorDetails> =
        Optional.ofNullable(rbacGroupGrantsOwnerAccess)

    /**
     * The API could not finish checking whether an RBAC Group in the request grants owner access,
     * so it made no change. Retrying the same request will not help. Make the change in the
     * organization's admin settings in Claude.
     */
    fun rbacGroupOwnerAccessUnconfirmed(): Optional<RbacGroupOwnerAccessUnconfirmedErrorDetails> =
        Optional.ofNullable(rbacGroupOwnerAccessUnconfirmed)

    /** The user is the organization's only member. Add another member before removing this one. */
    fun cannotRemoveLastMember(): Optional<CannotRemoveLastMemberErrorDetails> =
        Optional.ofNullable(cannotRemoveLastMember)

    /**
     * Another change to the organization's members is in progress. Retry the request once it
     * completes.
     */
    fun concurrentMembershipChange(): Optional<ConcurrentMembershipChangeErrorDetails> =
        Optional.ofNullable(concurrentMembershipChange)

    /**
     * The External Key failed Anthropic's validation, so the request was refused. The message gives
     * the reason, if there is one.
     */
    fun externalKeyValidationFailed(): Optional<ExternalKeyValidationFailedErrorDetails> =
        Optional.ofNullable(externalKeyValidationFailed)

    /**
     * Anthropic's validation of the External Key did not finish in time, so the request was
     * refused. Wait a moment, then send the request again.
     */
    fun externalKeyValidationTimedOut(): Optional<ExternalKeyValidationTimedOutErrorDetails> =
        Optional.ofNullable(externalKeyValidationTimedOut)

    /**
     * After this request, the External Key and the Workspace would not have the same user profile.
     * A key and its Workspace must have the same user profile, or both have none.
     */
    fun keyProfileMismatch(): Optional<KeyProfileMismatchErrorDetails> =
        Optional.ofNullable(keyProfileMismatch)

    /**
     * The request breaks the organization's Workspace Policy. The message says which rule it broke;
     * an organization admin can see and change the policy in the Console.
     */
    fun workspacePolicyViolation(): Optional<WorkspacePolicyViolationErrorDetails> =
        Optional.ofNullable(workspacePolicyViolation)

    /** The external key changed while the request was validating it. Send the request again. */
    fun externalKeyChanged(): Optional<ExternalKeyChangedErrorDetails> =
        Optional.ofNullable(externalKeyChanged)

    /**
     * The Workspace was created, but some of what the request asked for did not take effect, or may
     * not have. Don't send the create again. The error's `message` says what to do with the
     * Workspace at `workspace_id`.
     */
    fun workspaceCreatedIncomplete(): Optional<WorkspaceCreatedIncompleteErrorDetails> =
        Optional.ofNullable(workspaceCreatedIncomplete)

    /**
     * The organization has a Business Associate Agreement (BAA), which does not cover Enterprise
     * Frontier Safeguards, so the request changed nothing. Make the change in the Claude Console
     * and confirm that no protected health information (PHI) will be sent to the Workspace.
     */
    fun baaConfirmationRequired(): Optional<BaaConfirmationRequiredErrorDetails> =
        Optional.ofNullable(baaConfirmationRequired)

    /**
     * The Workspace's storage and its user profile don't match: the Workspace and its storage must
     * have the same user profile, or both have none.
     */
    fun storageProfileMismatch(): Optional<StorageProfileMismatchErrorDetails> =
        Optional.ofNullable(storageProfileMismatch)

    /**
     * An earlier delete of a user profile removed it from the Workspace, and a user profile can't
     * be attached to that Workspace again. Create a new Workspace for the user profile.
     */
    fun userProfileCleared(): Optional<UserProfileClearedErrorDetails> =
        Optional.ofNullable(userProfileCleared)

    /**
     * Some of the request's changes may have been saved and others not. Send the same request again
     * to finish it; changes already saved aren't repeated.
     */
    fun changeOutcomeUnknown(): Optional<ChangeOutcomeUnknownErrorDetails> =
        Optional.ofNullable(changeOutcomeUnknown)

    /**
     * The Workspace was archived, but External Storage was attached to it during the archive and is
     * still attached. To detach it, archive the Workspace again as a caller with the
     * `data-controls:external-storage:attach` permission.
     */
    fun storageAttachedDuringArchive(): Optional<StorageAttachedDuringArchiveErrorDetails> =
        Optional.ofNullable(storageAttachedDuringArchive)

    /** The workspace has reached the member limit that Anthropic set for it. */
    fun workspaceMemberLimitExceeded(): Optional<WorkspaceMemberLimitExceededErrorDetails> =
        Optional.ofNullable(workspaceMemberLimitExceeded)

    /**
     * The Compliance API can't be disabled because the organization has a feature that requires it.
     * The error message says which feature. For help, contact Anthropic support.
     */
    fun complianceApiInUse(): Optional<ComplianceApiInUseErrorDetails> =
        Optional.ofNullable(complianceApiInUse)

    /**
     * The endpoint does not support the organization's type. Each endpoint's description says which
     * organization types it supports.
     */
    fun organizationTypeNotSupported(): Optional<OrganizationTypeNotSupportedErrorDetails> =
        Optional.ofNullable(organizationTypeNotSupported)

    /**
     * The endpoint serves only organizations that belong to a parent organization, and this
     * organization belongs to none.
     */
    fun parentOrganizationRequired(): Optional<ParentOrganizationRequiredErrorDetails> =
        Optional.ofNullable(parentOrganizationRequired)

    /** No RBAC Role with this ID was found. */
    fun rbacRoleNotFound(): Optional<RbacRoleNotFoundErrorDetails> =
        Optional.ofNullable(rbacRoleNotFound)

    /**
     * The request's `Content-Type` header names a charset other than UTF-8, ISO-8859-1 or US-ASCII.
     * Send the request with no charset, or with one of these.
     */
    fun unsupportedCharset(): Optional<UnsupportedCharsetErrorDetails> =
        Optional.ofNullable(unsupportedCharset)

    /**
     * The marketplace already holds this name. `plugin_id` is the Plugin that holds it, and can be
     * absent.
     */
    fun pluginNameTaken(): Optional<PluginNameTakenErrorDetails> =
        Optional.ofNullable(pluginNameTaken)

    /**
     * One of the Plugin's skills has the name of an organization skill that this API does not list.
     * `skill_name` is that name.
     */
    fun skillNameTaken(): Optional<SkillNameTakenErrorDetails> = Optional.ofNullable(skillNameTaken)

    /**
     * The Plugin version was stored but is not yet usable in claude.ai. `plugin_id` and
     * `plugin_version_id` identify what was stored.
     */
    fun registrationPending(): Optional<RegistrationPendingErrorDetails> =
        Optional.ofNullable(registrationPending)

    /** The version in `plugin_version_id` did not pass its content scan, so it cannot be served. */
    fun scanFailed(): Optional<ScanFailedErrorDetails> = Optional.ofNullable(scanFailed)

    /**
     * The content scan of the version in `plugin_version_id` is still running. Retry once the scan
     * finishes.
     */
    fun scanPending(): Optional<ScanPendingErrorDetails> = Optional.ofNullable(scanPending)

    /**
     * The model does not accept the name of an MCP server that the request names, in `mcp_servers`
     * or in an `mcp_tool_use` block. Rename the server everywhere the request names it, then retry.
     */
    fun mcpServerNameInvalid(): Optional<BetaMcpServerNameInvalidErrorDetails> =
        Optional.ofNullable(mcpServerNameInvalid)

    /**
     * The request differs from the paused request in a field that it must keep, or the blocks you
     * appended are not the complete blocks returned before the pause. The message names the first
     * field that differs. Send the same value, or the complete blocks.
     */
    fun resumptionRequestChanged(): Optional<BetaResumptionRequestChangedErrorDetails> =
        Optional.ofNullable(resumptionRequestChanged)

    /**
     * `resumption.token` is malformed or was not issued by Anthropic. Send the token from the
     * paused response, unchanged.
     */
    fun resumptionTokenInvalid(): Optional<BetaResumptionTokenInvalidErrorDetails> =
        Optional.ofNullable(resumptionTokenInvalid)

    /**
     * With `resumption` enabled, only a token can continue this response. Send the token from the
     * paused response. If it has no token, start a new turn or disable `resumption`.
     */
    fun resumptionTokenRequired(): Optional<BetaResumptionTokenRequiredErrorDetails> =
        Optional.ofNullable(resumptionTokenRequired)

    /**
     * The request could not continue from `resumption.token`. To start a new turn, remove the token
     * and the blocks you appended, or on a Thread, create a new Thread.
     */
    fun resumptionTokenUnusable(): Optional<BetaResumptionTokenUnusableErrorDetails> =
        Optional.ofNullable(resumptionTokenUnusable)

    /**
     * An admin of the organization has turned off MCP servers in the Console, so the request cannot
     * use `mcp_servers`.
     */
    fun organizationMcpServersDisabled(): Optional<BetaOrganizationMcpServersDisabledErrorDetails> =
        Optional.ofNullable(organizationMcpServersDisabled)

    /**
     * The server cannot check `resumption.token`, for a temporary reason. The token stays usable.
     * Send the same request again.
     */
    fun resumptionTokenCheckUnavailable():
        Optional<BetaResumptionTokenCheckUnavailableErrorDetails> =
        Optional.ofNullable(resumptionTokenCheckUnavailable)

    /**
     * Anthropic has turned off creating environments for this organization. Existing environments
     * still work.
     */
    fun environmentCreateDisabled(): Optional<BetaEnvironmentCreateDisabledErrorDetails> =
        Optional.ofNullable(environmentCreateDisabled)

    /** The environment is archived, so it cannot be updated. */
    fun environmentArchived(): Optional<BetaEnvironmentArchivedErrorDetails> =
        Optional.ofNullable(environmentArchived)

    /**
     * `config.type` differs from the environment's stored type, which cannot change after creation.
     */
    fun invalidConfigTypeChange(): Optional<BetaInvalidConfigTypeChangeErrorDetails> =
        Optional.ofNullable(invalidConfigTypeChange)

    /**
     * Anthropic has turned off updating environments for this organization. Existing environments
     * still work as they are.
     */
    fun environmentUpdateDisabled(): Optional<BetaEnvironmentUpdateDisabledErrorDetails> =
        Optional.ofNullable(environmentUpdateDisabled)

    /**
     * `expected_last_heartbeat` does not match the stored heartbeat, so another worker may hold the
     * lease.
     */
    fun heartbeatPreconditionFailed(): Optional<BetaHeartbeatPreconditionFailedErrorDetails> =
        Optional.ofNullable(heartbeatPreconditionFailed)

    /**
     * `metadata` has too many keys, a key or value that is too long, or a reserved key. The message
     * names each problem.
     */
    fun invalidMetadata(): Optional<BetaInvalidMetadataErrorDetails> =
        Optional.ofNullable(invalidMetadata)

    /**
     * One of the organization's approvals from Anthropic could not be read right now, so nothing
     * was done. Retry, after the `Retry-After` delay if the response gives one.
     */
    fun authorizationCheckUnavailable(): Optional<BetaAuthorizationCheckUnavailableErrorDetails> =
        Optional.ofNullable(authorizationCheckUnavailable)

    /** No version of an eligibility list that the organization can read has this ID. */
    fun eligibilityListNotFound(): Optional<BetaEligibilityListNotFoundErrorDetails> =
        Optional.ofNullable(eligibilityListNotFound)

    /** The version's file has been retired. List the versions again and download the newest. */
    fun eligibilityListFileRetired(): Optional<BetaEligibilityListFileRetiredErrorDetails> =
        Optional.ofNullable(eligibilityListFileRetired)

    /**
     * Anthropic has not approved External Storage for the organization, for the Workspace or, for
     * storage bound to a user profile, for that user profile. Contact your Anthropic account team.
     */
    fun grantRequired(): Optional<BetaGrantRequiredErrorDetails> =
        Optional.ofNullable(grantRequired)

    /**
     * The feature isn't offered to this organization. The error's `message` names the kind of
     * organization or, when it names none, says to contact your Anthropic account team.
     */
    fun organizationNotEligible(): Optional<BetaOrganizationNotEligibleErrorDetails> =
        Optional.ofNullable(organizationNotEligible)

    /**
     * The request can't use External Storage on this cloud provider. The error's message says why.
     */
    fun providerNotAllowed(): Optional<BetaProviderNotAllowedErrorDetails> =
        Optional.ofNullable(providerNotAllowed)

    /** `provider_config.region` is not a region where External Storage is available. */
    fun unsupportedRegion(): Optional<BetaUnsupportedRegionErrorDetails> =
        Optional.ofNullable(unsupportedRegion)

    /**
     * The organization already has External Storage for this bucket that it has not deleted. List
     * the organization's External Storage to find it.
     */
    fun storageAlreadyRegistered(): Optional<BetaStorageAlreadyRegisteredErrorDetails> =
        Optional.ofNullable(storageAlreadyRegistered)

    /**
     * On Claude Platform on AWS, the External Storage ID in the request is neither a bucket ARN nor
     * an `estrg_` ID, or is the `estrg_` ID of AWS storage. Name AWS storage by its bucket ARN,
     * `arn:<partition>:s3:::<bucket_name>`, which responses return as its `id`.
     */
    fun invalidStorageArn(): Optional<BetaInvalidStorageArnErrorDetails> =
        Optional.ofNullable(invalidStorageArn)

    /**
     * The External Storage is `active` or `draining`, so this delete didn't erase it. The message
     * says what to do next. On `draining` storage this delete may have started a removal that can't
     * be undone: get the storage and read `status.removal_started`.
     */
    fun externalStorageInUse(): Optional<BetaExternalStorageInUseErrorDetails> =
        Optional.ofNullable(externalStorageInUse)

    /**
     * The External Storage can't be deleted while an Enterprise Frontier Safeguards workspace
     * policy lists it as allowed storage.
     */
    fun externalStorageInWorkspacePolicy():
        Optional<BetaExternalStorageInWorkspacePolicyErrorDetails> =
        Optional.ofNullable(externalStorageInWorkspacePolicy)

    /**
     * The External Storage failed verification, so the request changed nothing. `failed_checks`
     * lists what to fix.
     */
    fun storageVerificationFailed(): Optional<BetaStorageVerificationFailedErrorDetails> =
        Optional.ofNullable(storageVerificationFailed)

    /** The organization has no active External Key with this ID. The message names the field. */
    fun externalKeyNotFound(): Optional<BetaExternalKeyNotFoundErrorDetails> =
        Optional.ofNullable(externalKeyNotFound)

    /**
     * The External Key is held by a key management service that this endpoint does not take. The
     * message names the field and the service it takes.
     */
    fun externalKeyProviderMismatch(): Optional<BetaExternalKeyProviderMismatchErrorDetails> =
        Optional.ofNullable(externalKeyProviderMismatch)

    /**
     * The organization has not proved that it owns the Google Cloud project that holds the key or
     * bucket. The message names the field.
     */
    fun gcpProjectNotVerified(): Optional<BetaGcpProjectNotVerifiedErrorDetails> =
        Optional.ofNullable(gcpProjectNotVerified)

    /**
     * The request names a region code that the control does not take from this organization. The
     * message names the field.
     */
    fun regionNotSupported(): Optional<BetaRegionNotSupportedErrorDetails> =
        Optional.ofNullable(regionNotSupported)

    /**
     * Anthropic has not approved keeping data in a customer-owned storage bucket for the
     * organization, project or user profile this request applies to, or has paused or withdrawn its
     * approval. If you did not expect this, contact Anthropic.
     */
    fun storageNotApproved(): Optional<BetaStorageNotApprovedErrorDetails> =
        Optional.ofNullable(storageNotApproved)

    /**
     * Another organization has data controls turned on for this Google Cloud project, or turned
     * them off recently. The message says how long to wait.
     */
    fun gcpProjectControlledByAnotherOrganization():
        Optional<BetaGcpProjectControlledByAnotherOrganizationErrorDetails> =
        Optional.ofNullable(gcpProjectControlledByAnotherOrganization)

    /** The bucket is already in use, or was in use recently. Name a different bucket. */
    fun storageInUse(): Optional<BetaStorageInUseErrorDetails> = Optional.ofNullable(storageInUse)

    /** The member is the organization's primary owner, whom no API key or token can sign out. */
    fun cannotSignOutPrimaryOwner(): Optional<BetaCannotSignOutPrimaryOwnerErrorDetails> =
        Optional.ofNullable(cannotSignOutPrimaryOwner)

    /** The member is the user the API key or token belongs to. */
    fun cannotSignOutSelf(): Optional<BetaCannotSignOutSelfErrorDetails> =
        Optional.ofNullable(cannotSignOutSelf)

    /**
     * The beta that the endpoint requires is not enabled for the organization. The message names
     * the beta value.
     */
    fun organizationNotEnrolledInBeta(): Optional<BetaOrganizationNotEnrolledInBetaErrorDetails> =
        Optional.ofNullable(organizationNotEnrolledInBeta)

    /**
     * The member has the `managed` role, and this API key or token cannot sign them out. The error
     * message says which keys and tokens can.
     */
    fun cannotSignOutManagedMember(): Optional<BetaCannotSignOutManagedMemberErrorDetails> =
        Optional.ofNullable(cannotSignOutManagedMember)

    /**
     * The member is a membership admin, and the person the API key or token belongs to is not
     * allowed to sign out membership admins.
     */
    fun cannotSignOutMembershipAdmin(): Optional<BetaCannotSignOutMembershipAdminErrorDetails> =
        Optional.ofNullable(cannotSignOutMembershipAdmin)

    /**
     * The member is an owner or has owner permissions, and this API key or token cannot sign them
     * out. In a Claude Enterprise organization, an API key with the `write:members` scope can.
     */
    fun cannotSignOutOwner(): Optional<BetaCannotSignOutOwnerErrorDetails> =
        Optional.ofNullable(cannotSignOutOwner)

    /**
     * This OAuth token cannot sign out a membership admin or a member whose roles grant owner, user
     * management, or identity and access management.
     */
    fun cannotSignOutPrivilegedMember(): Optional<BetaCannotSignOutPrivilegedMemberErrorDetails> =
        Optional.ofNullable(cannotSignOutPrivilegedMember)

    /**
     * Turning human review off needs Anthropic's approval for the organization, and the
     * organization doesn't have it. Contact Anthropic support to request approval.
     */
    fun approvalRequired(): Optional<BetaApprovalRequiredErrorDetails> =
        Optional.ofNullable(approvalRequired)

    /**
     * External Storage isn't available for this Workspace, so only `internal` storage is accepted.
     * The error's `message` says why.
     */
    fun externalStorageNotAvailable(): Optional<BetaExternalStorageNotAvailableErrorDetails> =
        Optional.ofNullable(externalStorageNotAvailable)

    /**
     * Human review can't be set as requested on this Workspace, so the request changed nothing. The
     * error's `message` says what to do instead.
     */
    fun humanReviewNotAvailable(): Optional<BetaHumanReviewNotAvailableErrorDetails> =
        Optional.ofNullable(humanReviewNotAvailable)

    /**
     * The request would leave the Workspace with `inference_data_privacy.safeguards_storage` set to
     * External Storage and `inference_data_privacy.human_review` enabled. Anthropic doesn't offer
     * human review of data in a customer's own storage. Set `human_review` to `disabled`, or
     * `safeguards_storage` to `internal`.
     */
    fun humanReviewOnWithExternalStorage():
        Optional<BetaHumanReviewOnWithExternalStorageErrorDetails> =
        Optional.ofNullable(humanReviewOnWithExternalStorage)

    /**
     * Anthropic has no room for this External Storage at the moment. Contact your Anthropic account
     * team.
     */
    fun storageCapacityReached(): Optional<BetaStorageCapacityReachedErrorDetails> =
        Optional.ofNullable(storageCapacityReached)

    /**
     * This External Storage can't be attached to the setting named in `field`. The error's
     * `message` says why.
     */
    fun storageNotAttachable(): Optional<BetaStorageNotAttachableErrorDetails> =
        Optional.ofNullable(storageNotAttachable)

    /**
     * The request would leave the Workspace with `inference_data_privacy.human_review` disabled and
     * `inference_data_privacy.transcripts_storage` not set to External Storage. With human review
     * disabled, the organization reviews its own flagged requests, and for this Workspace it can
     * receive them only in that storage.
     */
    fun transcriptsStorageRequired(): Optional<BetaTranscriptsStorageRequiredErrorDetails> =
        Optional.ofNullable(transcriptsStorageRequired)

    /**
     * The Workspace has reached its limit of 100 different External Storage resources attached over
     * its lifetime. Detached storage counts toward the limit until it is deleted.
     */
    fun storageAttachLimitReached(): Optional<BetaStorageAttachLimitReachedErrorDetails> =
        Optional.ofNullable(storageAttachLimitReached)

    /**
     * This storage is bound to a different user profile from storage the Workspace has attached, or
     * from active or draining storage it once had for safeguards data. Detaching storage the
     * Workspace uses only for transcripts clears this. Detaching safeguards storage doesn't, so use
     * a new Workspace instead.
     */
    fun storageProfileStillRequired(): Optional<BetaStorageProfileStillRequiredErrorDetails> =
        Optional.ofNullable(storageProfileStillRequired)

    /**
     * Another request changed this storage setting while this one was running, so this request left
     * it as it is. Read the Workspace and send the request again if you still want the change.
     */
    fun storageChangedConcurrently(): Optional<BetaStorageChangedConcurrentlyErrorDetails> =
        Optional.ofNullable(storageChangedConcurrently)

    /**
     * Another request changed the Workspace, so this request left the setting named in `field` as
     * it is. The error's `message` says which of this request's other changes are in place. Read
     * the Workspace and send the request again if you still want the change.
     */
    fun workspaceChangedConcurrently(): Optional<BetaWorkspaceChangedConcurrentlyErrorDetails> =
        Optional.ofNullable(workspaceChangedConcurrently)

    /**
     * The organization's IP allowlist is enforced, and the request came from an address outside it
     * or from an unknown address.
     */
    fun ipNotInAllowedRange(): Optional<BetaIpNotInAllowedRangeErrorDetails> =
        Optional.ofNullable(ipNotInAllowedRange)

    /**
     * The list cannot be empty while it is enforced. Add a range, or turn enforcement off first.
     */
    fun ipAllowlistCannotRemoveLastRange():
        Optional<BetaIpAllowlistCannotRemoveLastRangeErrorDetails> =
        Optional.ofNullable(ipAllowlistCannotRemoveLastRange)

    /** Two elements of `ip_ranges` are the same network. */
    fun ipAllowlistDuplicateRange(): Optional<BetaIpAllowlistDuplicateRangeErrorDetails> =
        Optional.ofNullable(ipAllowlistDuplicateRange)

    /** A range the request adds is broader than the API accepts. */
    fun ipAllowlistRangeTooBroad(): Optional<BetaIpAllowlistRangeTooBroadErrorDetails> =
        Optional.ofNullable(ipAllowlistRangeTooBroad)

    /**
     * The request adds and removes more ranges than one request can. Make the change over several
     * requests.
     */
    fun ipAllowlistTooManyChanges(): Optional<BetaIpAllowlistTooManyChangesErrorDetails> =
        Optional.ofNullable(ipAllowlistTooManyChanges)

    /** The list would grow past the most ranges it can hold. */
    fun ipAllowlistTooManyRanges(): Optional<BetaIpAllowlistTooManyRangesErrorDetails> =
        Optional.ofNullable(ipAllowlistTooManyRanges)

    /** The list is enforced, and the new list leaves out the address the request came from. */
    fun ipAllowlistWouldLockOut(): Optional<BetaIpAllowlistWouldLockOutErrorDetails> =
        Optional.ofNullable(ipAllowlistWouldLockOut)

    /** Anthropic sets this organization's IP allowlist, so only Anthropic support can change it. */
    fun ipAllowlistChangesDisabled(): Optional<BetaIpAllowlistChangesDisabledErrorDetails> =
        Optional.ofNullable(ipAllowlistChangesDisabled)

    /**
     * Other changes to the organization were in progress, so nothing was saved. Repeat the request.
     */
    fun ipAllowlistBusy(): Optional<BetaIpAllowlistBusyErrorDetails> =
        Optional.ofNullable(ipAllowlistBusy)

    /**
     * The list has changed since `ip_ranges_version` was read, so nothing was saved. Read the list
     * again.
     */
    fun ipAllowlistVersionMismatch(): Optional<BetaIpAllowlistVersionMismatchErrorDetails> =
        Optional.ofNullable(ipAllowlistVersionMismatch)

    /**
     * The requested page of the report has more usage than one page can hold. Send a lower `limit`
     * and page through the rest.
     */
    fun reportPageTooLarge(): Optional<BetaReportPageTooLargeErrorDetails> =
        Optional.ofNullable(reportPageTooLarge)

    /**
     * A day in the report has usage in more groups than the report can return. The error message
     * names the endpoint to use instead.
     */
    fun tooManyReportGroups(): Optional<BetaTooManyReportGroupsErrorDetails> =
        Optional.ofNullable(tooManyReportGroups)

    /**
     * The organization cannot retrieve, set or delete spend limits with an Admin API credential.
     */
    fun spendLimitsAdminApiWritesNotEnabled():
        Optional<BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails> =
        Optional.ofNullable(spendLimitsAdminApiWritesNotEnabled)

    /**
     * The organization has more connectors than this endpoint can list or, with the `enabled`
     * filter, more connector tool restrictions than it can filter by, and retrying will not help.
     * The message says whether listing without `enabled` will.
     */
    fun tooManyConnectors(): Optional<BetaTooManyConnectorsErrorDetails> =
        Optional.ofNullable(tooManyConnectors)

    /**
     * There are more connector requests than this endpoint can read in one call, and retrying will
     * not help. The message says which filter, if any, narrows the call.
     */
    fun tooManyConnectorRequests(): Optional<BetaTooManyConnectorRequestsErrorDetails> =
        Optional.ofNullable(tooManyConnectorRequests)

    /**
     * The organization enabled this connector earlier and has since removed it, and only an owner
     * in claude.ai can enable it again, which approves the Connector Request.
     */
    fun connectorPreviouslyRemoved(): Optional<BetaConnectorPreviouslyRemovedErrorDetails> =
        Optional.ofNullable(connectorPreviouslyRemoved)

    /**
     * The Connector Request was denied and no member is waiting on it, so it cannot be approved.
     * Enable the connector in claude.ai's settings, or remove any Connector Request Block and
     * approve after a member asks again.
     */
    fun connectorRequestDenied(): Optional<BetaConnectorRequestDeniedErrorDetails> =
        Optional.ofNullable(connectorRequestDenied)

    /**
     * Enabling the connector needs input that only claude.ai's settings can take, so it cannot be
     * enabled through this API. An owner who enables it in claude.ai approves the Connector
     * Request.
     */
    fun connectorRequiresSetup(): Optional<BetaConnectorRequiresSetupErrorDetails> =
        Optional.ofNullable(connectorRequiresSetup)

    /**
     * The connector cannot be enabled for the organization, through this API or in claude.ai: for
     * example, the connector directory no longer lists it or does not offer it to the organization.
     * Deny the Connector Request so that the members waiting on it are answered.
     */
    fun connectorUnavailable(): Optional<BetaConnectorUnavailableErrorDetails> =
        Optional.ofNullable(connectorUnavailable)

    /**
     * The organization must accept legal terms each time it enables a connector, which only a
     * signed-in owner can do, so the connector cannot be enabled through this API. An owner who
     * enables it in claude.ai approves the Connector Request.
     */
    fun legalAttestationRequired(): Optional<BetaLegalAttestationRequiredErrorDetails> =
        Optional.ofNullable(legalAttestationRequired)

    /**
     * The connector was enabled and the Connector Request approved, but its Connector Request Block
     * could not be removed. Repeat the request, or delete the block, to finish.
     */
    fun blockNotRemoved(): Optional<BetaBlockNotRemovedErrorDetails> =
        Optional.ofNullable(blockNotRemoved)

    /**
     * The Connector Request is already approved and no member is waiting on it, so it cannot be
     * denied. Set a Connector Request Block if members should not be able to ask for the connector
     * again.
     */
    fun connectorRequestApproved(): Optional<BetaConnectorRequestApprovedErrorDetails> =
        Optional.ofNullable(connectorRequestApproved)

    /**
     * The members waiting on the connector were denied, but the Connector Request Block could not
     * be recorded. Repeat the request to finish.
     */
    fun blockNotRecorded(): Optional<BetaBlockNotRecordedErrorDetails> =
        Optional.ofNullable(blockNotRecorded)

    /**
     * The tag key accepts any value, so this API does not list its values or add values to it. An
     * owner can switch it to a list in claude.ai's settings.
     */
    fun tagKeyNotList(): Optional<BetaTagKeyNotListErrorDetails> =
        Optional.ofNullable(tagKeyNotList)

    /**
     * A tag value is not a string of 1 to 256 characters with no leading or trailing whitespace, no
     * `anthropic:` prefix in any letter case, and no control, line-break, invisible or
     * blank-looking characters. A project's tags also take `null`, which removes a key's value.
     */
    fun invalidTagValue(): Optional<BetaInvalidTagValueErrorDetails> =
        Optional.ofNullable(invalidTagValue)

    /**
     * The tag key is archived. Values cannot be added to it, and a project's value for it can only
     * be removed or sent back unchanged.
     */
    fun tagKeyArchived(): Optional<BetaTagKeyArchivedErrorDetails> =
        Optional.ofNullable(tagKeyArchived)

    /**
     * The tag key already has the maximum number of active values on its list. Archive values in
     * claude.ai's settings first.
     */
    fun tooManyListedTagValues(): Optional<BetaTooManyListedTagValuesErrorDetails> =
        Optional.ofNullable(tooManyListedTagValues)

    /**
     * The tag key accepts any value except the archived values on its list, and this is one of
     * them, so only a project that already has it can keep it. Use another value.
     */
    fun tagValueArchived(): Optional<BetaTagValueArchivedErrorDetails> =
        Optional.ofNullable(tagValueArchived)

    /**
     * The tag key accepts only its active listed values, or the value the project already has. Add
     * the value to the list first; an archived value must be made active again in claude.ai's
     * settings.
     */
    fun tagValueNotOnList(): Optional<BetaTagValueNotOnListErrorDetails> =
        Optional.ofNullable(tagValueNotOnList)

    /**
     * The tag key accepts any value and has reached its limit of different values that are not on
     * its list. Use a value it has had before, use another tag key, or have an owner switch it to a
     * list in claude.ai's settings and add the value to the list.
     */
    fun tooManyUnlistedTagValues(): Optional<BetaTooManyUnlistedTagValuesErrorDetails> =
        Optional.ofNullable(tooManyUnlistedTagValues)

    /**
     * A key in `tags` does not exactly match the name of one of the organization's tag keys
     * (case-sensitive).
     */
    fun unknownTagKey(): Optional<BetaUnknownTagKeyErrorDetails> =
        Optional.ofNullable(unknownTagKey)

    /**
     * The request body did not finish arriving in time, so nothing was done. Send a smaller body,
     * or send it over a faster connection.
     */
    fun requestBodyTimeout(): Optional<BetaRequestBodyTimeoutErrorDetails> =
        Optional.ofNullable(requestBodyTimeout)

    /**
     * The organization has reached its limit of settings documents, counting unused ones. An owner
     * can remove unused documents in claude.ai. Deleting a group's settings or clearing the default
     * settings also frees a document, if nothing else uses it. None of these works once the
     * organization has also reached its settings history limit.
     */
    fun settingsDocumentLimitExceeded(): Optional<BetaSettingsDocumentLimitExceededErrorDetails> =
        Optional.ofNullable(settingsDocumentLimitExceeded)

    /**
     * The organization has reached its settings history limit, a cap on stored versions of its
     * settings documents. Nothing in the API or claude.ai lowers the count, so contact support.
     * Creating or deleting group settings, creating or clearing the default settings, and
     * reordering are refused. Changing the mode still works, unless it would copy the organization
     * settings into a new default.
     */
    fun settingsHistoryLimitExceeded(): Optional<BetaSettingsHistoryLimitExceededErrorDetails> =
        Optional.ofNullable(settingsHistoryLimitExceeded)

    /**
     * This stored settings document currently cannot be read or replaced. Contact support, or, if
     * you no longer need these settings, delete the group's settings or clear the default.
     */
    fun cmekFeatureUnsupported(): Optional<BetaCmekFeatureUnsupportedErrorDetails> =
        Optional.ofNullable(cmekFeatureUnsupported)

    /** This RBAC Group has no Claude Code managed settings. */
    fun rbacGroupManagedSettingsNotFound():
        Optional<BetaRbacGroupManagedSettingsNotFoundErrorDetails> =
        Optional.ofNullable(rbacGroupManagedSettingsNotFound)

    /**
     * The RBAC Group order already has the most groups allowed. Delete another group's settings
     * first.
     */
    fun rbacGroupOrderLimitExceeded(): Optional<BetaRbacGroupOrderLimitExceededErrorDetails> =
        Optional.ofNullable(rbacGroupOrderLimitExceeded)

    /** The RBAC Group is not one of the organization's groups. */
    fun rbacGroupNotFound(): Optional<BetaRbacGroupNotFoundErrorDetails> =
        Optional.ofNullable(rbacGroupNotFound)

    /**
     * The request set the channel up, and `settings` was then refused. The channel stays set up
     * with every setting unset.
     */
    fun slackChannelSetUpSettingsRefused():
        Optional<BetaSlackChannelSetUpSettingsRefusedErrorDetails> =
        Optional.ofNullable(slackChannelSetUpSettingsRefused)

    /**
     * The API key lacks the scope the request needs: `read:claude_tag` for a read,
     * `write:claude_tag` for a change.
     */
    fun apiKeyScopeMissing(): Optional<BetaApiKeyScopeMissingErrorDetails> =
        Optional.ofNullable(apiKeyScopeMissing)

    /** Changes through the Claude Tag API are not enabled for the organization. */
    fun claudeTagWritesNotEnabled(): Optional<BetaClaudeTagWritesNotEnabledErrorDetails> =
        Optional.ofNullable(claudeTagWritesNotEnabled)

    /** The organization's compliance configuration does not let Claude Tag store anything new. */
    fun complianceConfigurationRestricted():
        Optional<BetaComplianceConfigurationRestrictedErrorDetails> =
        Optional.ofNullable(complianceConfigurationRestricted)

    /** The credential is not a scoped API key that is bound at the organization level. */
    fun organizationLevelScopedApiKeyRequired():
        Optional<BetaOrganizationLevelScopedApiKeyRequiredErrorDetails> =
        Optional.ofNullable(organizationLevelScopedApiKeyRequired)

    /** `settings.environment_id` names no Environment within the organization's reach. */
    fun environmentNotFound(): Optional<BetaEnvironmentNotFoundErrorDetails> =
        Optional.ofNullable(environmentNotFound)

    /**
     * `settings.environment_id` names no Environment within the organization's reach, and the
     * request had set the channel up by then. The channel stays set up with every setting unset.
     */
    fun slackChannelSetUpEnvironmentNotFound():
        Optional<BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails> =
        Optional.ofNullable(slackChannelSetUpEnvironmentNotFound)

    /**
     * The request set the channel up, and something else then changed the channel or removed it.
     * Nothing of `settings` was stored.
     */
    fun slackChannelSetUpSettingsConflict():
        Optional<BetaSlackChannelSetUpSettingsConflictErrorDetails> =
        Optional.ofNullable(slackChannelSetUpSettingsConflict)

    /** The organization has reached the limit on Bundles. */
    fun bundleLimitExceeded(): Optional<BetaBundleLimitExceededErrorDetails> =
        Optional.ofNullable(bundleLimitExceeded)

    /**
     * The request is not supported for an organization that may use customer-managed encryption
     * keys.
     */
    fun cmekNotRuledOut(): Optional<BetaCmekNotRuledOutErrorDetails> =
        Optional.ofNullable(cmekNotRuledOut)

    /**
     * The request is not supported for an organization that uses customer-managed encryption keys.
     */
    fun cmekOperationUnsupported(): Optional<BetaCmekOperationUnsupportedErrorDetails> =
        Optional.ofNullable(cmekOperationUnsupported)

    /** Remote sessions are not enabled for the organization. */
    fun remoteSessionsNotEnabled(): Optional<BetaRemoteSessionsNotEnabledErrorDetails> =
        Optional.ofNullable(remoteSessionsNotEnabled)

    /**
     * The Bundle has an attachment this API does not support editing, so the Bundle can be changed
     * only in claude.ai.
     */
    fun bundleAttachmentNotSupported(): Optional<BetaBundleAttachmentNotSupportedErrorDetails> =
        Optional.ofNullable(bundleAttachmentNotSupported)

    /** This Bundle is managed in claude.ai and can't be changed through the API. */
    fun bundleOnCall(): Optional<BetaBundleOnCallErrorDetails> = Optional.ofNullable(bundleOnCall)

    /** The update adds an entry, and the list would hold more distinct entries than the limit. */
    fun pluginLimitExceeded(): Optional<BetaPluginLimitExceededErrorDetails> =
        Optional.ofNullable(pluginLimitExceeded)

    /** The update adds a Plugin that is not available to the organization. */
    fun pluginNotAvailable(): Optional<BetaPluginNotAvailableErrorDetails> =
        Optional.ofNullable(pluginNotAvailable)

    /** The update adds an entry, and the request or the Bundle would hold more than the limit. */
    fun repositoryLimitExceeded(): Optional<BetaRepositoryLimitExceededErrorDetails> =
        Optional.ofNullable(repositoryLimitExceeded)

    /** An added entry names nothing available to the organization. */
    fun repositoryNotAvailable(): Optional<BetaRepositoryNotAvailableErrorDetails> =
        Optional.ofNullable(repositoryNotAvailable)

    /**
     * An added entry of `repositories` would raise read-only access that the Bundle grants, and the
     * request leaves `read_only_repositories` out.
     */
    fun repositoryReadOnly(): Optional<BetaRepositoryReadOnlyErrorDetails> =
        Optional.ofNullable(repositoryReadOnly)

    /** An added entry is a former name of a repository that is available to the organization. */
    fun repositoryRenamed(): Optional<BetaRepositoryRenamedErrorDetails> =
        Optional.ofNullable(repositoryRenamed)

    /**
     * An added entry of `read_only_repositories` names a repository that the Bundle grants write
     * access to, and the request leaves `repositories` out.
     */
    fun repositoryWritable(): Optional<BetaRepositoryWritableErrorDetails> =
        Optional.ofNullable(repositoryWritable)

    /**
     * The update lets the credential match a request that it did not match before, or changes a
     * setting in `auth`, and leaves the secret out.
     */
    fun credentialAuthRequired(): Optional<BetaCredentialAuthRequiredErrorDetails> =
        Optional.ofNullable(credentialAuthRequired)

    /** The request includes a host that no credential may reach. */
    fun credentialHostNotAllowed(): Optional<BetaCredentialHostNotAllowedErrorDetails> =
        Optional.ofNullable(credentialHostNotAllowed)

    /**
     * The organization has a network rule that blocks requests to a host in the request or requires
     * approval for them.
     */
    fun credentialHostRestricted(): Optional<BetaCredentialHostRestrictedErrorDetails> =
        Optional.ofNullable(credentialHostRestricted)

    /** The Bundle holds as many credentials as it can. Only a create returns this. */
    fun credentialLimitExceeded(): Optional<BetaCredentialLimitExceededErrorDetails> =
        Optional.ofNullable(credentialLimitExceeded)

    /** Another credential of the Bundle has the same `allowed_hosts` and `path_prefixes`. */
    fun credentialAlreadyExists(): Optional<BetaCredentialAlreadyExistsErrorDetails> =
        Optional.ofNullable(credentialAlreadyExists)

    /** `allowed_hosts` covers a host that a read-only credential of the Bundle also covers. */
    fun credentialHostInUse(): Optional<BetaCredentialHostInUseErrorDetails> =
        Optional.ofNullable(credentialHostInUse)

    /** The credential is read-only: it is changed in claude.ai. */
    fun credentialReadOnly(): Optional<BetaCredentialReadOnlyErrorDetails> =
        Optional.ofNullable(credentialReadOnly)

    /**
     * Bundle Credentials are not enabled for the organization. An organization owner can delete the
     * credential in claude.ai.
     */
    fun claudeTagCredentialsNotEnabled(): Optional<BetaClaudeTagCredentialsNotEnabledErrorDetails> =
        Optional.ofNullable(claudeTagCredentialsNotEnabled)

    /** The Bundle holds as many Bundle Domains as it can. Only a create returns this. */
    fun domainLimitExceeded(): Optional<BetaDomainLimitExceededErrorDetails> =
        Optional.ofNullable(domainLimitExceeded)

    /** Another Bundle Domain of the Bundle has the same `match` and `action`. */
    fun domainAlreadyExists(): Optional<BetaDomainAlreadyExistsErrorDetails> =
        Optional.ofNullable(domainAlreadyExists)

    /** The Bundle Domain is read-only. */
    fun domainReadOnly(): Optional<BetaDomainReadOnlyErrorDetails> =
        Optional.ofNullable(domainReadOnly)

    fun isAvailableToolsLimitExceeded(): Boolean = availableToolsLimitExceeded != null

    fun isClaudeCodeKeyCreatorNotMember(): Boolean = claudeCodeKeyCreatorNotMember != null

    fun isClaudeCodeVersionTooOld(): Boolean = claudeCodeVersionTooOld != null

    fun isCmekKeyDisabled(): Boolean = cmekKeyDisabled != null

    fun isCmekKeyNetworkBlocked(): Boolean = cmekKeyNetworkBlocked != null

    fun isCmekNotApproved(): Boolean = cmekNotApproved != null

    fun isCompactionBlockAmbiguous(): Boolean = compactionBlockAmbiguous != null

    fun isCompactionBlockMisplaced(): Boolean = compactionBlockMisplaced != null

    fun isCompactionContentMismatch(): Boolean = compactionContentMismatch != null

    fun isCompactionIncompleteTurn(): Boolean = compactionIncompleteTurn != null

    fun isCompactionNothingToSummarize(): Boolean = compactionNothingToSummarize != null

    fun isCompactionSignatureInvalid(): Boolean = compactionSignatureInvalid != null

    fun isCompactionTooManyToolReferences(): Boolean = compactionTooManyToolReferences != null

    fun isCompactionToolChangesMismatch(): Boolean = compactionToolChangesMismatch != null

    fun isImageDimensionsTooLarge(): Boolean = imageDimensionsTooLarge != null

    fun isInferenceGeoRequired(): Boolean = inferenceGeoRequired != null

    fun isMediaDownloadFailed(): Boolean = mediaDownloadFailed != null

    fun isMediaProcessingFailed(): Boolean = mediaProcessingFailed != null

    fun isOrganizationOnHold(): Boolean = organizationOnHold != null

    fun isOrganizationUrlFetchDisabled(): Boolean = organizationUrlFetchDisabled != null

    fun isRequestBodyEncodingInvalid(): Boolean = requestBodyEncodingInvalid != null

    fun isRequestBodyEncodingUnsupported(): Boolean = requestBodyEncodingUnsupported != null

    fun isRequestJsonValuesLimitExceeded(): Boolean = requestJsonValuesLimitExceeded != null

    fun isThreadAlreadyContinued(): Boolean = threadAlreadyContinued != null

    fun isThreadContinueInFlight(): Boolean = threadContinueInFlight != null

    fun isThreadFingerprintMismatch(): Boolean = threadFingerprintMismatch != null

    fun isThreadUnsupportedRequest(): Boolean = threadUnsupportedRequest != null

    fun isToolNameConflict(): Boolean = toolNameConflict != null

    fun isToolReferenceUnresolved(): Boolean = toolReferenceUnresolved != null

    fun isUserProfileRequired(): Boolean = userProfileRequired != null

    fun isLinkedOrganizationBillingUnavailable(): Boolean =
        linkedOrganizationBillingUnavailable != null

    fun isLinkedOrganizationSpendLimitReached(): Boolean =
        linkedOrganizationSpendLimitReached != null

    fun isLinkedBillingRequired(): Boolean = linkedBillingRequired != null

    fun isOrganizationMediaUrlsDisabled(): Boolean = organizationMediaUrlsDisabled != null

    fun isUserProfileBillingNotAuthorized(): Boolean = userProfileBillingNotAuthorized != null

    fun isUserProfileNotBillable(): Boolean = userProfileNotBillable != null

    fun isThreadNotFound(): Boolean = threadNotFound != null

    fun isSkillReadBlockedUndecryptable(): Boolean = skillReadBlockedUndecryptable != null

    fun isRequestBodyTooLargeAfterDecoding(): Boolean = requestBodyTooLargeAfterDecoding != null

    fun isContractSpendLimitReached(): Boolean = contractSpendLimitReached != null

    fun isEnforcedSpendLimitReached(): Boolean = enforcedSpendLimitReached != null

    fun isRampLimitExceeded(): Boolean = rampLimitExceeded != null

    fun isSchemaCompilationRateLimitExceeded(): Boolean = schemaCompilationRateLimitExceeded != null

    fun isCmekKeyUnreachable(): Boolean = cmekKeyUnreachable != null

    fun isStorageNotReady(): Boolean = storageNotReady != null

    fun isCompactionUnavailable(): Boolean = compactionUnavailable != null

    fun isDocumentTextLimitExceeded(): Boolean = documentTextLimitExceeded != null

    fun isWorkspaceHumanReviewDisabled(): Boolean = workspaceHumanReviewDisabled != null

    fun isStorageQuotaExceeded(): Boolean = storageQuotaExceeded != null

    fun isFileNotDownloadable(): Boolean = fileNotDownloadable != null

    fun isFileExpired(): Boolean = fileExpired != null

    fun isCmekContextUnavailable(): Boolean = cmekContextUnavailable != null

    fun isOrgApiKeyLimitExceeded(): Boolean = orgApiKeyLimitExceeded != null

    fun isWorkspaceApiKeyLimitExceeded(): Boolean = workspaceApiKeyLimitExceeded != null

    fun isApiKeyRequesterUnconfirmed(): Boolean = apiKeyRequesterUnconfirmed != null

    fun isSandboxEgressRestricted(): Boolean = sandboxEgressRestricted != null

    fun isUserProfileNotFound(): Boolean = userProfileNotFound != null

    fun isExternalKeyInWorkspacePolicy(): Boolean = externalKeyInWorkspacePolicy != null

    fun isAlreadyMember(): Boolean = alreadyMember != null

    fun isCannotInviteEmailsWithUnverifiedDomains(): Boolean =
        cannotInviteEmailsWithUnverifiedDomains != null

    fun isEmailDomainNotAllowed(): Boolean = emailDomainNotAllowed != null

    fun isInviteAlreadyExists(): Boolean = inviteAlreadyExists != null

    fun isOrgMemberLimitExceeded(): Boolean = orgMemberLimitExceeded != null

    fun isRbacGroupGrantsOwnerAccess(): Boolean = rbacGroupGrantsOwnerAccess != null

    fun isRbacGroupOwnerAccessUnconfirmed(): Boolean = rbacGroupOwnerAccessUnconfirmed != null

    fun isCannotRemoveLastMember(): Boolean = cannotRemoveLastMember != null

    fun isConcurrentMembershipChange(): Boolean = concurrentMembershipChange != null

    fun isExternalKeyValidationFailed(): Boolean = externalKeyValidationFailed != null

    fun isExternalKeyValidationTimedOut(): Boolean = externalKeyValidationTimedOut != null

    fun isKeyProfileMismatch(): Boolean = keyProfileMismatch != null

    fun isWorkspacePolicyViolation(): Boolean = workspacePolicyViolation != null

    fun isExternalKeyChanged(): Boolean = externalKeyChanged != null

    fun isWorkspaceCreatedIncomplete(): Boolean = workspaceCreatedIncomplete != null

    fun isBaaConfirmationRequired(): Boolean = baaConfirmationRequired != null

    fun isStorageProfileMismatch(): Boolean = storageProfileMismatch != null

    fun isUserProfileCleared(): Boolean = userProfileCleared != null

    fun isChangeOutcomeUnknown(): Boolean = changeOutcomeUnknown != null

    fun isStorageAttachedDuringArchive(): Boolean = storageAttachedDuringArchive != null

    fun isWorkspaceMemberLimitExceeded(): Boolean = workspaceMemberLimitExceeded != null

    fun isComplianceApiInUse(): Boolean = complianceApiInUse != null

    fun isOrganizationTypeNotSupported(): Boolean = organizationTypeNotSupported != null

    fun isParentOrganizationRequired(): Boolean = parentOrganizationRequired != null

    fun isRbacRoleNotFound(): Boolean = rbacRoleNotFound != null

    fun isUnsupportedCharset(): Boolean = unsupportedCharset != null

    fun isPluginNameTaken(): Boolean = pluginNameTaken != null

    fun isSkillNameTaken(): Boolean = skillNameTaken != null

    fun isRegistrationPending(): Boolean = registrationPending != null

    fun isScanFailed(): Boolean = scanFailed != null

    fun isScanPending(): Boolean = scanPending != null

    fun isMcpServerNameInvalid(): Boolean = mcpServerNameInvalid != null

    fun isResumptionRequestChanged(): Boolean = resumptionRequestChanged != null

    fun isResumptionTokenInvalid(): Boolean = resumptionTokenInvalid != null

    fun isResumptionTokenRequired(): Boolean = resumptionTokenRequired != null

    fun isResumptionTokenUnusable(): Boolean = resumptionTokenUnusable != null

    fun isOrganizationMcpServersDisabled(): Boolean = organizationMcpServersDisabled != null

    fun isResumptionTokenCheckUnavailable(): Boolean = resumptionTokenCheckUnavailable != null

    fun isEnvironmentCreateDisabled(): Boolean = environmentCreateDisabled != null

    fun isEnvironmentArchived(): Boolean = environmentArchived != null

    fun isInvalidConfigTypeChange(): Boolean = invalidConfigTypeChange != null

    fun isEnvironmentUpdateDisabled(): Boolean = environmentUpdateDisabled != null

    fun isHeartbeatPreconditionFailed(): Boolean = heartbeatPreconditionFailed != null

    fun isInvalidMetadata(): Boolean = invalidMetadata != null

    fun isAuthorizationCheckUnavailable(): Boolean = authorizationCheckUnavailable != null

    fun isEligibilityListNotFound(): Boolean = eligibilityListNotFound != null

    fun isEligibilityListFileRetired(): Boolean = eligibilityListFileRetired != null

    fun isGrantRequired(): Boolean = grantRequired != null

    fun isOrganizationNotEligible(): Boolean = organizationNotEligible != null

    fun isProviderNotAllowed(): Boolean = providerNotAllowed != null

    fun isUnsupportedRegion(): Boolean = unsupportedRegion != null

    fun isStorageAlreadyRegistered(): Boolean = storageAlreadyRegistered != null

    fun isInvalidStorageArn(): Boolean = invalidStorageArn != null

    fun isExternalStorageInUse(): Boolean = externalStorageInUse != null

    fun isExternalStorageInWorkspacePolicy(): Boolean = externalStorageInWorkspacePolicy != null

    fun isStorageVerificationFailed(): Boolean = storageVerificationFailed != null

    fun isExternalKeyNotFound(): Boolean = externalKeyNotFound != null

    fun isExternalKeyProviderMismatch(): Boolean = externalKeyProviderMismatch != null

    fun isGcpProjectNotVerified(): Boolean = gcpProjectNotVerified != null

    fun isRegionNotSupported(): Boolean = regionNotSupported != null

    fun isStorageNotApproved(): Boolean = storageNotApproved != null

    fun isGcpProjectControlledByAnotherOrganization(): Boolean =
        gcpProjectControlledByAnotherOrganization != null

    fun isStorageInUse(): Boolean = storageInUse != null

    fun isCannotSignOutPrimaryOwner(): Boolean = cannotSignOutPrimaryOwner != null

    fun isCannotSignOutSelf(): Boolean = cannotSignOutSelf != null

    fun isOrganizationNotEnrolledInBeta(): Boolean = organizationNotEnrolledInBeta != null

    fun isCannotSignOutManagedMember(): Boolean = cannotSignOutManagedMember != null

    fun isCannotSignOutMembershipAdmin(): Boolean = cannotSignOutMembershipAdmin != null

    fun isCannotSignOutOwner(): Boolean = cannotSignOutOwner != null

    fun isCannotSignOutPrivilegedMember(): Boolean = cannotSignOutPrivilegedMember != null

    fun isApprovalRequired(): Boolean = approvalRequired != null

    fun isExternalStorageNotAvailable(): Boolean = externalStorageNotAvailable != null

    fun isHumanReviewNotAvailable(): Boolean = humanReviewNotAvailable != null

    fun isHumanReviewOnWithExternalStorage(): Boolean = humanReviewOnWithExternalStorage != null

    fun isStorageCapacityReached(): Boolean = storageCapacityReached != null

    fun isStorageNotAttachable(): Boolean = storageNotAttachable != null

    fun isTranscriptsStorageRequired(): Boolean = transcriptsStorageRequired != null

    fun isStorageAttachLimitReached(): Boolean = storageAttachLimitReached != null

    fun isStorageProfileStillRequired(): Boolean = storageProfileStillRequired != null

    fun isStorageChangedConcurrently(): Boolean = storageChangedConcurrently != null

    fun isWorkspaceChangedConcurrently(): Boolean = workspaceChangedConcurrently != null

    fun isIpNotInAllowedRange(): Boolean = ipNotInAllowedRange != null

    fun isIpAllowlistCannotRemoveLastRange(): Boolean = ipAllowlistCannotRemoveLastRange != null

    fun isIpAllowlistDuplicateRange(): Boolean = ipAllowlistDuplicateRange != null

    fun isIpAllowlistRangeTooBroad(): Boolean = ipAllowlistRangeTooBroad != null

    fun isIpAllowlistTooManyChanges(): Boolean = ipAllowlistTooManyChanges != null

    fun isIpAllowlistTooManyRanges(): Boolean = ipAllowlistTooManyRanges != null

    fun isIpAllowlistWouldLockOut(): Boolean = ipAllowlistWouldLockOut != null

    fun isIpAllowlistChangesDisabled(): Boolean = ipAllowlistChangesDisabled != null

    fun isIpAllowlistBusy(): Boolean = ipAllowlistBusy != null

    fun isIpAllowlistVersionMismatch(): Boolean = ipAllowlistVersionMismatch != null

    fun isReportPageTooLarge(): Boolean = reportPageTooLarge != null

    fun isTooManyReportGroups(): Boolean = tooManyReportGroups != null

    fun isSpendLimitsAdminApiWritesNotEnabled(): Boolean =
        spendLimitsAdminApiWritesNotEnabled != null

    fun isTooManyConnectors(): Boolean = tooManyConnectors != null

    fun isTooManyConnectorRequests(): Boolean = tooManyConnectorRequests != null

    fun isConnectorPreviouslyRemoved(): Boolean = connectorPreviouslyRemoved != null

    fun isConnectorRequestDenied(): Boolean = connectorRequestDenied != null

    fun isConnectorRequiresSetup(): Boolean = connectorRequiresSetup != null

    fun isConnectorUnavailable(): Boolean = connectorUnavailable != null

    fun isLegalAttestationRequired(): Boolean = legalAttestationRequired != null

    fun isBlockNotRemoved(): Boolean = blockNotRemoved != null

    fun isConnectorRequestApproved(): Boolean = connectorRequestApproved != null

    fun isBlockNotRecorded(): Boolean = blockNotRecorded != null

    fun isTagKeyNotList(): Boolean = tagKeyNotList != null

    fun isInvalidTagValue(): Boolean = invalidTagValue != null

    fun isTagKeyArchived(): Boolean = tagKeyArchived != null

    fun isTooManyListedTagValues(): Boolean = tooManyListedTagValues != null

    fun isTagValueArchived(): Boolean = tagValueArchived != null

    fun isTagValueNotOnList(): Boolean = tagValueNotOnList != null

    fun isTooManyUnlistedTagValues(): Boolean = tooManyUnlistedTagValues != null

    fun isUnknownTagKey(): Boolean = unknownTagKey != null

    fun isRequestBodyTimeout(): Boolean = requestBodyTimeout != null

    fun isSettingsDocumentLimitExceeded(): Boolean = settingsDocumentLimitExceeded != null

    fun isSettingsHistoryLimitExceeded(): Boolean = settingsHistoryLimitExceeded != null

    fun isCmekFeatureUnsupported(): Boolean = cmekFeatureUnsupported != null

    fun isRbacGroupManagedSettingsNotFound(): Boolean = rbacGroupManagedSettingsNotFound != null

    fun isRbacGroupOrderLimitExceeded(): Boolean = rbacGroupOrderLimitExceeded != null

    fun isRbacGroupNotFound(): Boolean = rbacGroupNotFound != null

    fun isSlackChannelSetUpSettingsRefused(): Boolean = slackChannelSetUpSettingsRefused != null

    fun isApiKeyScopeMissing(): Boolean = apiKeyScopeMissing != null

    fun isClaudeTagWritesNotEnabled(): Boolean = claudeTagWritesNotEnabled != null

    fun isComplianceConfigurationRestricted(): Boolean = complianceConfigurationRestricted != null

    fun isOrganizationLevelScopedApiKeyRequired(): Boolean =
        organizationLevelScopedApiKeyRequired != null

    fun isEnvironmentNotFound(): Boolean = environmentNotFound != null

    fun isSlackChannelSetUpEnvironmentNotFound(): Boolean =
        slackChannelSetUpEnvironmentNotFound != null

    fun isSlackChannelSetUpSettingsConflict(): Boolean = slackChannelSetUpSettingsConflict != null

    fun isBundleLimitExceeded(): Boolean = bundleLimitExceeded != null

    fun isCmekNotRuledOut(): Boolean = cmekNotRuledOut != null

    fun isCmekOperationUnsupported(): Boolean = cmekOperationUnsupported != null

    fun isRemoteSessionsNotEnabled(): Boolean = remoteSessionsNotEnabled != null

    fun isBundleAttachmentNotSupported(): Boolean = bundleAttachmentNotSupported != null

    fun isBundleOnCall(): Boolean = bundleOnCall != null

    fun isPluginLimitExceeded(): Boolean = pluginLimitExceeded != null

    fun isPluginNotAvailable(): Boolean = pluginNotAvailable != null

    fun isRepositoryLimitExceeded(): Boolean = repositoryLimitExceeded != null

    fun isRepositoryNotAvailable(): Boolean = repositoryNotAvailable != null

    fun isRepositoryReadOnly(): Boolean = repositoryReadOnly != null

    fun isRepositoryRenamed(): Boolean = repositoryRenamed != null

    fun isRepositoryWritable(): Boolean = repositoryWritable != null

    fun isCredentialAuthRequired(): Boolean = credentialAuthRequired != null

    fun isCredentialHostNotAllowed(): Boolean = credentialHostNotAllowed != null

    fun isCredentialHostRestricted(): Boolean = credentialHostRestricted != null

    fun isCredentialLimitExceeded(): Boolean = credentialLimitExceeded != null

    fun isCredentialAlreadyExists(): Boolean = credentialAlreadyExists != null

    fun isCredentialHostInUse(): Boolean = credentialHostInUse != null

    fun isCredentialReadOnly(): Boolean = credentialReadOnly != null

    fun isClaudeTagCredentialsNotEnabled(): Boolean = claudeTagCredentialsNotEnabled != null

    fun isDomainLimitExceeded(): Boolean = domainLimitExceeded != null

    fun isDomainAlreadyExists(): Boolean = domainAlreadyExists != null

    fun isDomainReadOnly(): Boolean = domainReadOnly != null

    /** The tools available after a message exceed a limit on their number or their size. */
    fun asAvailableToolsLimitExceeded(): AvailableToolsLimitExceededErrorDetails =
        availableToolsLimitExceeded.getOrThrow("availableToolsLimitExceeded")

    /**
     * The API key belongs to the Claude Code workspace, and the user who created it is no longer a
     * member of the organization or of that workspace.
     */
    fun asClaudeCodeKeyCreatorNotMember(): ClaudeCodeKeyCreatorNotMemberErrorDetails =
        claudeCodeKeyCreatorNotMember.getOrThrow("claudeCodeKeyCreatorNotMember")

    /**
     * The request comes from a Claude Code version older than the minimum that the requested model
     * or the organization requires. Update Claude Code, then retry.
     */
    fun asClaudeCodeVersionTooOld(): ClaudeCodeVersionTooOldErrorDetails =
        claudeCodeVersionTooOld.getOrThrow("claudeCodeVersionTooOld")

    /**
     * The workspace's customer-managed encryption key is disabled or revoked. Re-enable the key,
     * then retry.
     */
    fun asCmekKeyDisabled(): CmekKeyDisabledErrorDetails =
        cmekKeyDisabled.getOrThrow("cmekKeyDisabled")

    /**
     * The key management service's network access controls blocked the request to the workspace's
     * customer-managed encryption key. The key itself may be healthy.
     */
    fun asCmekKeyNetworkBlocked(): CmekKeyNetworkBlockedErrorDetails =
        cmekKeyNetworkBlocked.getOrThrow("cmekKeyNetworkBlocked")

    /**
     * Anthropic has not approved customer-managed encryption keys for the organization, project or
     * user profile this request applies to, or has paused or withdrawn its approval. If you did not
     * expect this, contact Anthropic.
     */
    fun asCmekNotApproved(): CmekNotApprovedErrorDetails =
        cmekNotApproved.getOrThrow("cmekNotApproved")

    /**
     * `messages` holds more than one `compaction` block with content. Send only the block the
     * conversation returned last.
     */
    fun asCompactionBlockAmbiguous(): CompactionBlockAmbiguousErrorDetails =
        compactionBlockAmbiguous.getOrThrow("compactionBlockAmbiguous")

    /**
     * The `compaction` block is not the first block of the conversation, or is in a `system`
     * message.
     */
    fun asCompactionBlockMisplaced(): CompactionBlockMisplacedErrorDetails =
        compactionBlockMisplaced.getOrThrow("compactionBlockMisplaced")

    /** The `compaction` block's `content` differs from the text its `signature` recorded. */
    fun asCompactionContentMismatch(): CompactionContentMismatchErrorDetails =
        compactionContentMismatch.getOrThrow("compactionContentMismatch")

    /** The compaction request ends on an `assistant` turn that is not finished. */
    fun asCompactionIncompleteTurn(): CompactionIncompleteTurnErrorDetails =
        compactionIncompleteTurn.getOrThrow("compactionIncompleteTurn")

    /** `messages` holds no `user` or `assistant` content to summarize or adopt. */
    fun asCompactionNothingToSummarize(): CompactionNothingToSummarizeErrorDetails =
        compactionNothingToSummarize.getOrThrow("compactionNothingToSummarize")

    /** The `compaction` block's `signature` does not verify. */
    fun asCompactionSignatureInvalid(): CompactionSignatureInvalidErrorDetails =
        compactionSignatureInvalid.getOrThrow("compactionSignatureInvalid")

    /** The conversation references more distinct tools than a `compaction` block can record. */
    fun asCompactionTooManyToolReferences(): CompactionTooManyToolReferencesErrorDetails =
        compactionTooManyToolReferences.getOrThrow("compactionTooManyToolReferences")

    /** The `compaction` block's `tool_changes` differs from what was returned with the block. */
    fun asCompactionToolChangesMismatch(): CompactionToolChangesMismatchErrorDetails =
        compactionToolChangesMismatch.getOrThrow("compactionToolChangesMismatch")

    /**
     * The longest side of one or more images in the request exceeds the image size limit. Scale
     * each image in `paths` so that neither side exceeds `max_side_length_pixels`, or remove it,
     * then retry.
     */
    fun asImageDimensionsTooLarge(): ImageDimensionsTooLargeErrorDetails =
        imageDimensionsTooLarge.getOrThrow("imageDimensionsTooLarge")

    /**
     * The request sets no `inference_geo`, and its workspace has no default inference geo that the
     * request can use. Set `inference_geo` on the request, or set the workspace's default.
     */
    fun asInferenceGeoRequired(): InferenceGeoRequiredErrorDetails =
        inferenceGeoRequired.getOrThrow("inferenceGeoRequired")

    /**
     * One or more images or documents in the request could not be downloaded from their URLs, and
     * trying again is not expected to help. Fix the URL of each block in `paths`, send its content
     * another way, or remove it, then retry.
     */
    fun asMediaDownloadFailed(): MediaDownloadFailedErrorDetails =
        mediaDownloadFailed.getOrThrow("mediaDownloadFailed")

    /**
     * The content of one or more images or documents in the request is corrupt, is not the kind of
     * file that the block takes, or cannot be rendered. Replace or remove each block in `paths`,
     * then retry. Token counting stops at the first PDF that fails, and then lists only that block.
     */
    fun asMediaProcessingFailed(): MediaProcessingFailedErrorDetails =
        mediaProcessingFailed.getOrThrow("mediaProcessingFailed")

    /**
     * Anthropic has disabled the organization for trust and safety reasons. An organization
     * disabled for any other reason, such as billing, does not get this code. `appeal_url`, when
     * present, is where the organization can appeal.
     */
    fun asOrganizationOnHold(): OrganizationOnHoldErrorDetails =
        organizationOnHold.getOrThrow("organizationOnHold")

    /**
     * Anthropic has turned off URL image and document sources, the `web_fetch` tool and
     * `mcp_servers` for the organization, so the request cannot use them.
     */
    fun asOrganizationUrlFetchDisabled(): OrganizationUrlFetchDisabledErrorDetails =
        organizationUrlFetchDisabled.getOrThrow("organizationUrlFetchDisabled")

    /** The request body is not valid for its `Content-Encoding`. */
    fun asRequestBodyEncodingInvalid(): RequestBodyEncodingInvalidErrorDetails =
        requestBodyEncodingInvalid.getOrThrow("requestBodyEncodingInvalid")

    /** The request's `Content-Encoding` is not supported. */
    fun asRequestBodyEncodingUnsupported(): RequestBodyEncodingUnsupportedErrorDetails =
        requestBodyEncodingUnsupported.getOrThrow("requestBodyEncodingUnsupported")

    /**
     * The request body holds more JSON values than the limit. Each string, number, boolean, null,
     * array and object counts, at any depth; object keys do not. Send a request with fewer values.
     */
    fun asRequestJsonValuesLimitExceeded(): RequestJsonValuesLimitExceededErrorDetails =
        requestJsonValuesLimitExceeded.getOrThrow("requestJsonValuesLimitExceeded")

    /**
     * The response that `previous_message_id` names has already been continued, and each response
     * can be continued only once. Continue from the Thread's most recent response `id`.
     */
    fun asThreadAlreadyContinued(): ThreadAlreadyContinuedErrorDetails =
        threadAlreadyContinued.getOrThrow("threadAlreadyContinued")

    /**
     * Another request is still continuing from the same `previous_message_id`. Wait for it to
     * complete and continue from its response `id`, or replay the full conversation with `thread:
     * {"type": "create"}`.
     */
    fun asThreadContinueInFlight(): ThreadContinueInFlightErrorDetails =
        threadContinueInFlight.getOrThrow("threadContinueInFlight")

    /**
     * A field that must stay the same across a Thread's turns differs from the value stored with
     * the Thread; the message names each such field. Send the stored values, or replay the full
     * conversation with `thread: {"type": "create"}` to change them.
     */
    fun asThreadFingerprintMismatch(): ThreadFingerprintMismatchErrorDetails =
        threadFingerprintMismatch.getOrThrow("threadFingerprintMismatch")

    /**
     * The request combines `thread` with a request field or an organization setting that Threads do
     * not support; `unsupported`, when present, names it. Send the full conversation without
     * `thread`, or change that field.
     */
    fun asThreadUnsupportedRequest(): ThreadUnsupportedRequestErrorDetails =
        threadUnsupportedRequest.getOrThrow("threadUnsupportedRequest")

    /**
     * A tool made available in `messages` takes a name that an available tool of another kind, or
     * of another MCP server, already holds.
     */
    fun asToolNameConflict(): ToolNameConflictErrorDetails =
        toolNameConflict.getOrThrow("toolNameConflict")

    /**
     * A tool change or MCP tool listing references a tool or MCP server that is not defined at that
     * position in the conversation.
     */
    fun asToolReferenceUnresolved(): ToolReferenceUnresolvedErrorDetails =
        toolReferenceUnresolved.getOrThrow("toolReferenceUnresolved")

    /**
     * The request sets `billing_policy.bill_to` to `"user_profile"` but names no user profile. Name
     * the profile to bill in the `anthropic-user-profile-id` header.
     */
    fun asUserProfileRequired(): UserProfileRequiredErrorDetails =
        userProfileRequired.getOrThrow("userProfileRequired")

    /**
     * Anthropic cannot currently bill the organization linked to the request's user profile, for a
     * reason that lies with that organization's own account. The response does not say what the
     * reason is.
     */
    fun asLinkedOrganizationBillingUnavailable(): LinkedOrganizationBillingUnavailableErrorDetails =
        linkedOrganizationBillingUnavailable.getOrThrow("linkedOrganizationBillingUnavailable")

    /**
     * The organization linked to the request's user profile has reached a spend limit that it set,
     * or lacks credit for the request. The response does not say which applies.
     */
    fun asLinkedOrganizationSpendLimitReached(): LinkedOrganizationSpendLimitReachedErrorDetails =
        linkedOrganizationSpendLimitReached.getOrThrow("linkedOrganizationSpendLimitReached")

    /**
     * The organization can only send requests that are billed to a customer through Linked billing.
     * This request doesn't bill a user profile, or it bills one that's linked to the organization
     * itself. Set `billing_policy.bill_to` to `"user_profile"` and name the customer's user profile
     * in the `anthropic-user-profile-id` header.
     */
    fun asLinkedBillingRequired(): LinkedBillingRequiredErrorDetails =
        linkedBillingRequired.getOrThrow("linkedBillingRequired")

    /**
     * An admin of the organization has turned off URL sources in the Console, so the request cannot
     * give an image or document by URL.
     */
    fun asOrganizationMediaUrlsDisabled(): OrganizationMediaUrlsDisabledErrorDetails =
        organizationMediaUrlsDisabled.getOrThrow("organizationMediaUrlsDisabled")

    /**
     * The customer that the request's user profile represents has not authorized the caller to bill
     * them, or the authorization that the request's credential uses has ended. The response does
     * not say which applies.
     */
    fun asUserProfileBillingNotAuthorized(): UserProfileBillingNotAuthorizedErrorDetails =
        userProfileBillingNotAuthorized.getOrThrow("userProfileBillingNotAuthorized")

    /**
     * The request's user profile cannot be billed. The response gives no more specific error code
     * and does not say what the reason is.
     */
    fun asUserProfileNotBillable(): UserProfileNotBillableErrorDetails =
        userProfileNotBillable.getOrThrow("userProfileNotBillable")

    /**
     * No usable Thread state was found for `previous_message_id`. Replay the full conversation with
     * `thread: {"type": "create"}` to start a new Thread.
     */
    fun asThreadNotFound(): ThreadNotFoundErrorDetails = threadNotFound.getOrThrow("threadNotFound")

    /**
     * A custom skill the request names is stored under an encryption key state the workspace cannot
     * currently decrypt.
     */
    fun asSkillReadBlockedUndecryptable(): SkillReadBlockedUndecryptableErrorDetails =
        skillReadBlockedUndecryptable.getOrThrow("skillReadBlockedUndecryptable")

    /** The compressed request body exceeds the request size limit once decoded. */
    fun asRequestBodyTooLargeAfterDecoding(): RequestBodyTooLargeAfterDecodingErrorDetails =
        requestBodyTooLargeAfterDecoding.getOrThrow("requestBodyTooLargeAfterDecoding")

    /** The organization has reached the spend limit of its contract. */
    fun asContractSpendLimitReached(): ContractSpendLimitReachedErrorDetails =
        contractSpendLimitReached.getOrThrow("contractSpendLimitReached")

    /** The organization has crossed the monthly API usage threshold of its API tier. */
    fun asEnforcedSpendLimitReached(): EnforcedSpendLimitReachedErrorDetails =
        enforcedSpendLimitReached.getOrThrow("enforcedSpendLimitReached")

    /**
     * The request would exceed a ramp limit, which caps how fast usage can grow. Retry after the
     * time in the `retry-after` header.
     */
    fun asRampLimitExceeded(): RampLimitExceededErrorDetails =
        rampLimitExceeded.getOrThrow("rampLimitExceeded")

    /**
     * The request's JSON schemas can't be compiled now, usually because the organization reached
     * its schema compilation limit. Retry after the time in the `retry-after` header.
     */
    fun asSchemaCompilationRateLimitExceeded(): SchemaCompilationRateLimitExceededErrorDetails =
        schemaCompilationRateLimitExceeded.getOrThrow("schemaCompilationRateLimitExceeded")

    /**
     * The workspace's customer-managed encryption key could not be reached. Retry the request; if
     * this continues, check that the key is available in your key management service, or contact
     * Anthropic support.
     */
    fun asCmekKeyUnreachable(): CmekKeyUnreachableErrorDetails =
        cmekKeyUnreachable.getOrThrow("cmekKeyUnreachable")

    /**
     * This workspace's storage isn't ready. Try again in a minute. If it still isn't ready after 10
     * minutes, check its status under Storage destinations in the Claude Console, then contact your
     * Anthropic account team.
     */
    fun asStorageNotReady(): StorageNotReadyErrorDetails =
        storageNotReady.getOrThrow("storageNotReady")

    /** The compaction could not be completed for a transient server reason. Retry the request. */
    fun asCompactionUnavailable(): CompactionUnavailableErrorDetails =
        compactionUnavailable.getOrThrow("compactionUnavailable")

    /**
     * The request's PDFs hold too much text, or its cited documents and web search results could be
     * split into too many sentences. Send less text.
     */
    fun asDocumentTextLimitExceeded(): DocumentTextLimitExceededErrorDetails =
        documentTextLimitExceeded.getOrThrow("documentTextLimitExceeded")

    /**
     * The request's Workspace has Human Review turned off, and this operation is not available
     * there. Use a Workspace with Human Review on.
     */
    fun asWorkspaceHumanReviewDisabled(): WorkspaceHumanReviewDisabledErrorDetails =
        workspaceHumanReviewDisabled.getOrThrow("workspaceHumanReviewDisabled")

    /**
     * The organization's file storage quota is exhausted. Delete files to free up space, then retry
     * the upload.
     */
    fun asStorageQuotaExceeded(): StorageQuotaExceededErrorDetails =
        storageQuotaExceeded.getOrThrow("storageQuotaExceeded")

    /**
     * The file has `downloadable: false`. Only files generated by a tool, such as the code
     * execution tool, can be downloaded.
     */
    fun asFileNotDownloadable(): FileNotDownloadableErrorDetails =
        fileNotDownloadable.getOrThrow("fileNotDownloadable")

    /** The file's `expires_at` has passed, so its content is no longer available. */
    fun asFileExpired(): FileExpiredErrorDetails = fileExpired.getOrThrow("fileExpired")

    /**
     * The workspace's encryption settings could not be read, so the request was refused. Retry in a
     * few minutes.
     */
    fun asCmekContextUnavailable(): CmekContextUnavailableErrorDetails =
        cmekContextUnavailable.getOrThrow("cmekContextUnavailable")

    /** The organization has reached its limit of active API keys. */
    fun asOrgApiKeyLimitExceeded(): OrgApiKeyLimitExceededErrorDetails =
        orgApiKeyLimitExceeded.getOrThrow("orgApiKeyLimitExceeded")

    /** The workspace has reached its limit of active API keys. */
    fun asWorkspaceApiKeyLimitExceeded(): WorkspaceApiKeyLimitExceededErrorDetails =
        workspaceApiKeyLimitExceeded.getOrThrow("workspaceApiKeyLimitExceeded")

    /**
     * The API could not confirm that this request came from your organization, so it refused a
     * change to an API key. If you were updating an API key, the key did not change. If you were
     * archiving a service account, it is archived, but some of its API keys are not. If you were
     * removing a user, they are still a member, but they may be signed out and some of their API
     * keys may be turned off. It is safe to send the same request again. If the error continues,
     * contact Anthropic support and give them the `request_id` from this response.
     */
    fun asApiKeyRequesterUnconfirmed(): ApiKeyRequesterUnconfirmedErrorDetails =
        apiKeyRequesterUnconfirmed.getOrThrow("apiKeyRequesterUnconfirmed")

    /**
     * The request came from a Claude sandbox with restricted network access, which is not allowed
     * to make this request. Send it from outside the sandbox, or from a sandbox with unrestricted
     * network access.
     */
    fun asSandboxEgressRestricted(): SandboxEgressRestrictedErrorDetails =
        sandboxEgressRestricted.getOrThrow("sandboxEgressRestricted")

    /**
     * The request depends on a user profile that does not exist in the organization or is no longer
     * active. The request either names this user profile by ID, or names a resource, such as an
     * External Key, that is bound to it.
     */
    fun asUserProfileNotFound(): UserProfileNotFoundErrorDetails =
        userProfileNotFound.getOrThrow("userProfileNotFound")

    /**
     * The External Key can't be deleted or reconfigured while the organization's Workspace Policy
     * lists it as an allowed key.
     */
    fun asExternalKeyInWorkspacePolicy(): ExternalKeyInWorkspacePolicyErrorDetails =
        externalKeyInWorkspacePolicy.getOrThrow("externalKeyInWorkspacePolicy")

    /**
     * The email address already belongs to a user in the organization. The message names the user.
     */
    fun asAlreadyMember(): AlreadyMemberErrorDetails = alreadyMember.getOrThrow("alreadyMember")

    /**
     * The email address's domain is not one of the verified domains of the organization's parent
     * organization.
     */
    fun asCannotInviteEmailsWithUnverifiedDomains():
        CannotInviteEmailsWithUnverifiedDomainsErrorDetails =
        cannotInviteEmailsWithUnverifiedDomains.getOrThrow(
            "cannotInviteEmailsWithUnverifiedDomains"
        )

    /**
     * The organization restricts invites to an allowed list of email domains, and the list is empty
     * or does not include the email address's domain.
     */
    fun asEmailDomainNotAllowed(): EmailDomainNotAllowedErrorDetails =
        emailDomainNotAllowed.getOrThrow("emailDomainNotAllowed")

    /** A pending invite already exists for the email address. The message names the invite. */
    fun asInviteAlreadyExists(): InviteAlreadyExistsErrorDetails =
        inviteAlreadyExists.getOrThrow("inviteAlreadyExists")

    /**
     * The organization has reached the member limit that Anthropic set for it. Pending invites
     * count toward the limit.
     */
    fun asOrgMemberLimitExceeded(): OrgMemberLimitExceededErrorDetails =
        orgMemberLimitExceeded.getOrThrow("orgMemberLimitExceeded")

    /**
     * A role attached to an RBAC Group in the request grants owner access, so this API does not add
     * members to that group (directly or through an invite), remove its members, or delete it. Make
     * the change in the organization's admin settings in Claude.
     */
    fun asRbacGroupGrantsOwnerAccess(): RbacGroupGrantsOwnerAccessErrorDetails =
        rbacGroupGrantsOwnerAccess.getOrThrow("rbacGroupGrantsOwnerAccess")

    /**
     * The API could not finish checking whether an RBAC Group in the request grants owner access,
     * so it made no change. Retrying the same request will not help. Make the change in the
     * organization's admin settings in Claude.
     */
    fun asRbacGroupOwnerAccessUnconfirmed(): RbacGroupOwnerAccessUnconfirmedErrorDetails =
        rbacGroupOwnerAccessUnconfirmed.getOrThrow("rbacGroupOwnerAccessUnconfirmed")

    /** The user is the organization's only member. Add another member before removing this one. */
    fun asCannotRemoveLastMember(): CannotRemoveLastMemberErrorDetails =
        cannotRemoveLastMember.getOrThrow("cannotRemoveLastMember")

    /**
     * Another change to the organization's members is in progress. Retry the request once it
     * completes.
     */
    fun asConcurrentMembershipChange(): ConcurrentMembershipChangeErrorDetails =
        concurrentMembershipChange.getOrThrow("concurrentMembershipChange")

    /**
     * The External Key failed Anthropic's validation, so the request was refused. The message gives
     * the reason, if there is one.
     */
    fun asExternalKeyValidationFailed(): ExternalKeyValidationFailedErrorDetails =
        externalKeyValidationFailed.getOrThrow("externalKeyValidationFailed")

    /**
     * Anthropic's validation of the External Key did not finish in time, so the request was
     * refused. Wait a moment, then send the request again.
     */
    fun asExternalKeyValidationTimedOut(): ExternalKeyValidationTimedOutErrorDetails =
        externalKeyValidationTimedOut.getOrThrow("externalKeyValidationTimedOut")

    /**
     * After this request, the External Key and the Workspace would not have the same user profile.
     * A key and its Workspace must have the same user profile, or both have none.
     */
    fun asKeyProfileMismatch(): KeyProfileMismatchErrorDetails =
        keyProfileMismatch.getOrThrow("keyProfileMismatch")

    /**
     * The request breaks the organization's Workspace Policy. The message says which rule it broke;
     * an organization admin can see and change the policy in the Console.
     */
    fun asWorkspacePolicyViolation(): WorkspacePolicyViolationErrorDetails =
        workspacePolicyViolation.getOrThrow("workspacePolicyViolation")

    /** The external key changed while the request was validating it. Send the request again. */
    fun asExternalKeyChanged(): ExternalKeyChangedErrorDetails =
        externalKeyChanged.getOrThrow("externalKeyChanged")

    /**
     * The Workspace was created, but some of what the request asked for did not take effect, or may
     * not have. Don't send the create again. The error's `message` says what to do with the
     * Workspace at `workspace_id`.
     */
    fun asWorkspaceCreatedIncomplete(): WorkspaceCreatedIncompleteErrorDetails =
        workspaceCreatedIncomplete.getOrThrow("workspaceCreatedIncomplete")

    /**
     * The organization has a Business Associate Agreement (BAA), which does not cover Enterprise
     * Frontier Safeguards, so the request changed nothing. Make the change in the Claude Console
     * and confirm that no protected health information (PHI) will be sent to the Workspace.
     */
    fun asBaaConfirmationRequired(): BaaConfirmationRequiredErrorDetails =
        baaConfirmationRequired.getOrThrow("baaConfirmationRequired")

    /**
     * The Workspace's storage and its user profile don't match: the Workspace and its storage must
     * have the same user profile, or both have none.
     */
    fun asStorageProfileMismatch(): StorageProfileMismatchErrorDetails =
        storageProfileMismatch.getOrThrow("storageProfileMismatch")

    /**
     * An earlier delete of a user profile removed it from the Workspace, and a user profile can't
     * be attached to that Workspace again. Create a new Workspace for the user profile.
     */
    fun asUserProfileCleared(): UserProfileClearedErrorDetails =
        userProfileCleared.getOrThrow("userProfileCleared")

    /**
     * Some of the request's changes may have been saved and others not. Send the same request again
     * to finish it; changes already saved aren't repeated.
     */
    fun asChangeOutcomeUnknown(): ChangeOutcomeUnknownErrorDetails =
        changeOutcomeUnknown.getOrThrow("changeOutcomeUnknown")

    /**
     * The Workspace was archived, but External Storage was attached to it during the archive and is
     * still attached. To detach it, archive the Workspace again as a caller with the
     * `data-controls:external-storage:attach` permission.
     */
    fun asStorageAttachedDuringArchive(): StorageAttachedDuringArchiveErrorDetails =
        storageAttachedDuringArchive.getOrThrow("storageAttachedDuringArchive")

    /** The workspace has reached the member limit that Anthropic set for it. */
    fun asWorkspaceMemberLimitExceeded(): WorkspaceMemberLimitExceededErrorDetails =
        workspaceMemberLimitExceeded.getOrThrow("workspaceMemberLimitExceeded")

    /**
     * The Compliance API can't be disabled because the organization has a feature that requires it.
     * The error message says which feature. For help, contact Anthropic support.
     */
    fun asComplianceApiInUse(): ComplianceApiInUseErrorDetails =
        complianceApiInUse.getOrThrow("complianceApiInUse")

    /**
     * The endpoint does not support the organization's type. Each endpoint's description says which
     * organization types it supports.
     */
    fun asOrganizationTypeNotSupported(): OrganizationTypeNotSupportedErrorDetails =
        organizationTypeNotSupported.getOrThrow("organizationTypeNotSupported")

    /**
     * The endpoint serves only organizations that belong to a parent organization, and this
     * organization belongs to none.
     */
    fun asParentOrganizationRequired(): ParentOrganizationRequiredErrorDetails =
        parentOrganizationRequired.getOrThrow("parentOrganizationRequired")

    /** No RBAC Role with this ID was found. */
    fun asRbacRoleNotFound(): RbacRoleNotFoundErrorDetails =
        rbacRoleNotFound.getOrThrow("rbacRoleNotFound")

    /**
     * The request's `Content-Type` header names a charset other than UTF-8, ISO-8859-1 or US-ASCII.
     * Send the request with no charset, or with one of these.
     */
    fun asUnsupportedCharset(): UnsupportedCharsetErrorDetails =
        unsupportedCharset.getOrThrow("unsupportedCharset")

    /**
     * The marketplace already holds this name. `plugin_id` is the Plugin that holds it, and can be
     * absent.
     */
    fun asPluginNameTaken(): PluginNameTakenErrorDetails =
        pluginNameTaken.getOrThrow("pluginNameTaken")

    /**
     * One of the Plugin's skills has the name of an organization skill that this API does not list.
     * `skill_name` is that name.
     */
    fun asSkillNameTaken(): SkillNameTakenErrorDetails = skillNameTaken.getOrThrow("skillNameTaken")

    /**
     * The Plugin version was stored but is not yet usable in claude.ai. `plugin_id` and
     * `plugin_version_id` identify what was stored.
     */
    fun asRegistrationPending(): RegistrationPendingErrorDetails =
        registrationPending.getOrThrow("registrationPending")

    /** The version in `plugin_version_id` did not pass its content scan, so it cannot be served. */
    fun asScanFailed(): ScanFailedErrorDetails = scanFailed.getOrThrow("scanFailed")

    /**
     * The content scan of the version in `plugin_version_id` is still running. Retry once the scan
     * finishes.
     */
    fun asScanPending(): ScanPendingErrorDetails = scanPending.getOrThrow("scanPending")

    /**
     * The model does not accept the name of an MCP server that the request names, in `mcp_servers`
     * or in an `mcp_tool_use` block. Rename the server everywhere the request names it, then retry.
     */
    fun asMcpServerNameInvalid(): BetaMcpServerNameInvalidErrorDetails =
        mcpServerNameInvalid.getOrThrow("mcpServerNameInvalid")

    /**
     * The request differs from the paused request in a field that it must keep, or the blocks you
     * appended are not the complete blocks returned before the pause. The message names the first
     * field that differs. Send the same value, or the complete blocks.
     */
    fun asResumptionRequestChanged(): BetaResumptionRequestChangedErrorDetails =
        resumptionRequestChanged.getOrThrow("resumptionRequestChanged")

    /**
     * `resumption.token` is malformed or was not issued by Anthropic. Send the token from the
     * paused response, unchanged.
     */
    fun asResumptionTokenInvalid(): BetaResumptionTokenInvalidErrorDetails =
        resumptionTokenInvalid.getOrThrow("resumptionTokenInvalid")

    /**
     * With `resumption` enabled, only a token can continue this response. Send the token from the
     * paused response. If it has no token, start a new turn or disable `resumption`.
     */
    fun asResumptionTokenRequired(): BetaResumptionTokenRequiredErrorDetails =
        resumptionTokenRequired.getOrThrow("resumptionTokenRequired")

    /**
     * The request could not continue from `resumption.token`. To start a new turn, remove the token
     * and the blocks you appended, or on a Thread, create a new Thread.
     */
    fun asResumptionTokenUnusable(): BetaResumptionTokenUnusableErrorDetails =
        resumptionTokenUnusable.getOrThrow("resumptionTokenUnusable")

    /**
     * An admin of the organization has turned off MCP servers in the Console, so the request cannot
     * use `mcp_servers`.
     */
    fun asOrganizationMcpServersDisabled(): BetaOrganizationMcpServersDisabledErrorDetails =
        organizationMcpServersDisabled.getOrThrow("organizationMcpServersDisabled")

    /**
     * The server cannot check `resumption.token`, for a temporary reason. The token stays usable.
     * Send the same request again.
     */
    fun asResumptionTokenCheckUnavailable(): BetaResumptionTokenCheckUnavailableErrorDetails =
        resumptionTokenCheckUnavailable.getOrThrow("resumptionTokenCheckUnavailable")

    /**
     * Anthropic has turned off creating environments for this organization. Existing environments
     * still work.
     */
    fun asEnvironmentCreateDisabled(): BetaEnvironmentCreateDisabledErrorDetails =
        environmentCreateDisabled.getOrThrow("environmentCreateDisabled")

    /** The environment is archived, so it cannot be updated. */
    fun asEnvironmentArchived(): BetaEnvironmentArchivedErrorDetails =
        environmentArchived.getOrThrow("environmentArchived")

    /**
     * `config.type` differs from the environment's stored type, which cannot change after creation.
     */
    fun asInvalidConfigTypeChange(): BetaInvalidConfigTypeChangeErrorDetails =
        invalidConfigTypeChange.getOrThrow("invalidConfigTypeChange")

    /**
     * Anthropic has turned off updating environments for this organization. Existing environments
     * still work as they are.
     */
    fun asEnvironmentUpdateDisabled(): BetaEnvironmentUpdateDisabledErrorDetails =
        environmentUpdateDisabled.getOrThrow("environmentUpdateDisabled")

    /**
     * `expected_last_heartbeat` does not match the stored heartbeat, so another worker may hold the
     * lease.
     */
    fun asHeartbeatPreconditionFailed(): BetaHeartbeatPreconditionFailedErrorDetails =
        heartbeatPreconditionFailed.getOrThrow("heartbeatPreconditionFailed")

    /**
     * `metadata` has too many keys, a key or value that is too long, or a reserved key. The message
     * names each problem.
     */
    fun asInvalidMetadata(): BetaInvalidMetadataErrorDetails =
        invalidMetadata.getOrThrow("invalidMetadata")

    /**
     * One of the organization's approvals from Anthropic could not be read right now, so nothing
     * was done. Retry, after the `Retry-After` delay if the response gives one.
     */
    fun asAuthorizationCheckUnavailable(): BetaAuthorizationCheckUnavailableErrorDetails =
        authorizationCheckUnavailable.getOrThrow("authorizationCheckUnavailable")

    /** No version of an eligibility list that the organization can read has this ID. */
    fun asEligibilityListNotFound(): BetaEligibilityListNotFoundErrorDetails =
        eligibilityListNotFound.getOrThrow("eligibilityListNotFound")

    /** The version's file has been retired. List the versions again and download the newest. */
    fun asEligibilityListFileRetired(): BetaEligibilityListFileRetiredErrorDetails =
        eligibilityListFileRetired.getOrThrow("eligibilityListFileRetired")

    /**
     * Anthropic has not approved External Storage for the organization, for the Workspace or, for
     * storage bound to a user profile, for that user profile. Contact your Anthropic account team.
     */
    fun asGrantRequired(): BetaGrantRequiredErrorDetails = grantRequired.getOrThrow("grantRequired")

    /**
     * The feature isn't offered to this organization. The error's `message` names the kind of
     * organization or, when it names none, says to contact your Anthropic account team.
     */
    fun asOrganizationNotEligible(): BetaOrganizationNotEligibleErrorDetails =
        organizationNotEligible.getOrThrow("organizationNotEligible")

    /**
     * The request can't use External Storage on this cloud provider. The error's message says why.
     */
    fun asProviderNotAllowed(): BetaProviderNotAllowedErrorDetails =
        providerNotAllowed.getOrThrow("providerNotAllowed")

    /** `provider_config.region` is not a region where External Storage is available. */
    fun asUnsupportedRegion(): BetaUnsupportedRegionErrorDetails =
        unsupportedRegion.getOrThrow("unsupportedRegion")

    /**
     * The organization already has External Storage for this bucket that it has not deleted. List
     * the organization's External Storage to find it.
     */
    fun asStorageAlreadyRegistered(): BetaStorageAlreadyRegisteredErrorDetails =
        storageAlreadyRegistered.getOrThrow("storageAlreadyRegistered")

    /**
     * On Claude Platform on AWS, the External Storage ID in the request is neither a bucket ARN nor
     * an `estrg_` ID, or is the `estrg_` ID of AWS storage. Name AWS storage by its bucket ARN,
     * `arn:<partition>:s3:::<bucket_name>`, which responses return as its `id`.
     */
    fun asInvalidStorageArn(): BetaInvalidStorageArnErrorDetails =
        invalidStorageArn.getOrThrow("invalidStorageArn")

    /**
     * The External Storage is `active` or `draining`, so this delete didn't erase it. The message
     * says what to do next. On `draining` storage this delete may have started a removal that can't
     * be undone: get the storage and read `status.removal_started`.
     */
    fun asExternalStorageInUse(): BetaExternalStorageInUseErrorDetails =
        externalStorageInUse.getOrThrow("externalStorageInUse")

    /**
     * The External Storage can't be deleted while an Enterprise Frontier Safeguards workspace
     * policy lists it as allowed storage.
     */
    fun asExternalStorageInWorkspacePolicy(): BetaExternalStorageInWorkspacePolicyErrorDetails =
        externalStorageInWorkspacePolicy.getOrThrow("externalStorageInWorkspacePolicy")

    /**
     * The External Storage failed verification, so the request changed nothing. `failed_checks`
     * lists what to fix.
     */
    fun asStorageVerificationFailed(): BetaStorageVerificationFailedErrorDetails =
        storageVerificationFailed.getOrThrow("storageVerificationFailed")

    /** The organization has no active External Key with this ID. The message names the field. */
    fun asExternalKeyNotFound(): BetaExternalKeyNotFoundErrorDetails =
        externalKeyNotFound.getOrThrow("externalKeyNotFound")

    /**
     * The External Key is held by a key management service that this endpoint does not take. The
     * message names the field and the service it takes.
     */
    fun asExternalKeyProviderMismatch(): BetaExternalKeyProviderMismatchErrorDetails =
        externalKeyProviderMismatch.getOrThrow("externalKeyProviderMismatch")

    /**
     * The organization has not proved that it owns the Google Cloud project that holds the key or
     * bucket. The message names the field.
     */
    fun asGcpProjectNotVerified(): BetaGcpProjectNotVerifiedErrorDetails =
        gcpProjectNotVerified.getOrThrow("gcpProjectNotVerified")

    /**
     * The request names a region code that the control does not take from this organization. The
     * message names the field.
     */
    fun asRegionNotSupported(): BetaRegionNotSupportedErrorDetails =
        regionNotSupported.getOrThrow("regionNotSupported")

    /**
     * Anthropic has not approved keeping data in a customer-owned storage bucket for the
     * organization, project or user profile this request applies to, or has paused or withdrawn its
     * approval. If you did not expect this, contact Anthropic.
     */
    fun asStorageNotApproved(): BetaStorageNotApprovedErrorDetails =
        storageNotApproved.getOrThrow("storageNotApproved")

    /**
     * Another organization has data controls turned on for this Google Cloud project, or turned
     * them off recently. The message says how long to wait.
     */
    fun asGcpProjectControlledByAnotherOrganization():
        BetaGcpProjectControlledByAnotherOrganizationErrorDetails =
        gcpProjectControlledByAnotherOrganization.getOrThrow(
            "gcpProjectControlledByAnotherOrganization"
        )

    /** The bucket is already in use, or was in use recently. Name a different bucket. */
    fun asStorageInUse(): BetaStorageInUseErrorDetails = storageInUse.getOrThrow("storageInUse")

    /** The member is the organization's primary owner, whom no API key or token can sign out. */
    fun asCannotSignOutPrimaryOwner(): BetaCannotSignOutPrimaryOwnerErrorDetails =
        cannotSignOutPrimaryOwner.getOrThrow("cannotSignOutPrimaryOwner")

    /** The member is the user the API key or token belongs to. */
    fun asCannotSignOutSelf(): BetaCannotSignOutSelfErrorDetails =
        cannotSignOutSelf.getOrThrow("cannotSignOutSelf")

    /**
     * The beta that the endpoint requires is not enabled for the organization. The message names
     * the beta value.
     */
    fun asOrganizationNotEnrolledInBeta(): BetaOrganizationNotEnrolledInBetaErrorDetails =
        organizationNotEnrolledInBeta.getOrThrow("organizationNotEnrolledInBeta")

    /**
     * The member has the `managed` role, and this API key or token cannot sign them out. The error
     * message says which keys and tokens can.
     */
    fun asCannotSignOutManagedMember(): BetaCannotSignOutManagedMemberErrorDetails =
        cannotSignOutManagedMember.getOrThrow("cannotSignOutManagedMember")

    /**
     * The member is a membership admin, and the person the API key or token belongs to is not
     * allowed to sign out membership admins.
     */
    fun asCannotSignOutMembershipAdmin(): BetaCannotSignOutMembershipAdminErrorDetails =
        cannotSignOutMembershipAdmin.getOrThrow("cannotSignOutMembershipAdmin")

    /**
     * The member is an owner or has owner permissions, and this API key or token cannot sign them
     * out. In a Claude Enterprise organization, an API key with the `write:members` scope can.
     */
    fun asCannotSignOutOwner(): BetaCannotSignOutOwnerErrorDetails =
        cannotSignOutOwner.getOrThrow("cannotSignOutOwner")

    /**
     * This OAuth token cannot sign out a membership admin or a member whose roles grant owner, user
     * management, or identity and access management.
     */
    fun asCannotSignOutPrivilegedMember(): BetaCannotSignOutPrivilegedMemberErrorDetails =
        cannotSignOutPrivilegedMember.getOrThrow("cannotSignOutPrivilegedMember")

    /**
     * Turning human review off needs Anthropic's approval for the organization, and the
     * organization doesn't have it. Contact Anthropic support to request approval.
     */
    fun asApprovalRequired(): BetaApprovalRequiredErrorDetails =
        approvalRequired.getOrThrow("approvalRequired")

    /**
     * External Storage isn't available for this Workspace, so only `internal` storage is accepted.
     * The error's `message` says why.
     */
    fun asExternalStorageNotAvailable(): BetaExternalStorageNotAvailableErrorDetails =
        externalStorageNotAvailable.getOrThrow("externalStorageNotAvailable")

    /**
     * Human review can't be set as requested on this Workspace, so the request changed nothing. The
     * error's `message` says what to do instead.
     */
    fun asHumanReviewNotAvailable(): BetaHumanReviewNotAvailableErrorDetails =
        humanReviewNotAvailable.getOrThrow("humanReviewNotAvailable")

    /**
     * The request would leave the Workspace with `inference_data_privacy.safeguards_storage` set to
     * External Storage and `inference_data_privacy.human_review` enabled. Anthropic doesn't offer
     * human review of data in a customer's own storage. Set `human_review` to `disabled`, or
     * `safeguards_storage` to `internal`.
     */
    fun asHumanReviewOnWithExternalStorage(): BetaHumanReviewOnWithExternalStorageErrorDetails =
        humanReviewOnWithExternalStorage.getOrThrow("humanReviewOnWithExternalStorage")

    /**
     * Anthropic has no room for this External Storage at the moment. Contact your Anthropic account
     * team.
     */
    fun asStorageCapacityReached(): BetaStorageCapacityReachedErrorDetails =
        storageCapacityReached.getOrThrow("storageCapacityReached")

    /**
     * This External Storage can't be attached to the setting named in `field`. The error's
     * `message` says why.
     */
    fun asStorageNotAttachable(): BetaStorageNotAttachableErrorDetails =
        storageNotAttachable.getOrThrow("storageNotAttachable")

    /**
     * The request would leave the Workspace with `inference_data_privacy.human_review` disabled and
     * `inference_data_privacy.transcripts_storage` not set to External Storage. With human review
     * disabled, the organization reviews its own flagged requests, and for this Workspace it can
     * receive them only in that storage.
     */
    fun asTranscriptsStorageRequired(): BetaTranscriptsStorageRequiredErrorDetails =
        transcriptsStorageRequired.getOrThrow("transcriptsStorageRequired")

    /**
     * The Workspace has reached its limit of 100 different External Storage resources attached over
     * its lifetime. Detached storage counts toward the limit until it is deleted.
     */
    fun asStorageAttachLimitReached(): BetaStorageAttachLimitReachedErrorDetails =
        storageAttachLimitReached.getOrThrow("storageAttachLimitReached")

    /**
     * This storage is bound to a different user profile from storage the Workspace has attached, or
     * from active or draining storage it once had for safeguards data. Detaching storage the
     * Workspace uses only for transcripts clears this. Detaching safeguards storage doesn't, so use
     * a new Workspace instead.
     */
    fun asStorageProfileStillRequired(): BetaStorageProfileStillRequiredErrorDetails =
        storageProfileStillRequired.getOrThrow("storageProfileStillRequired")

    /**
     * Another request changed this storage setting while this one was running, so this request left
     * it as it is. Read the Workspace and send the request again if you still want the change.
     */
    fun asStorageChangedConcurrently(): BetaStorageChangedConcurrentlyErrorDetails =
        storageChangedConcurrently.getOrThrow("storageChangedConcurrently")

    /**
     * Another request changed the Workspace, so this request left the setting named in `field` as
     * it is. The error's `message` says which of this request's other changes are in place. Read
     * the Workspace and send the request again if you still want the change.
     */
    fun asWorkspaceChangedConcurrently(): BetaWorkspaceChangedConcurrentlyErrorDetails =
        workspaceChangedConcurrently.getOrThrow("workspaceChangedConcurrently")

    /**
     * The organization's IP allowlist is enforced, and the request came from an address outside it
     * or from an unknown address.
     */
    fun asIpNotInAllowedRange(): BetaIpNotInAllowedRangeErrorDetails =
        ipNotInAllowedRange.getOrThrow("ipNotInAllowedRange")

    /**
     * The list cannot be empty while it is enforced. Add a range, or turn enforcement off first.
     */
    fun asIpAllowlistCannotRemoveLastRange(): BetaIpAllowlistCannotRemoveLastRangeErrorDetails =
        ipAllowlistCannotRemoveLastRange.getOrThrow("ipAllowlistCannotRemoveLastRange")

    /** Two elements of `ip_ranges` are the same network. */
    fun asIpAllowlistDuplicateRange(): BetaIpAllowlistDuplicateRangeErrorDetails =
        ipAllowlistDuplicateRange.getOrThrow("ipAllowlistDuplicateRange")

    /** A range the request adds is broader than the API accepts. */
    fun asIpAllowlistRangeTooBroad(): BetaIpAllowlistRangeTooBroadErrorDetails =
        ipAllowlistRangeTooBroad.getOrThrow("ipAllowlistRangeTooBroad")

    /**
     * The request adds and removes more ranges than one request can. Make the change over several
     * requests.
     */
    fun asIpAllowlistTooManyChanges(): BetaIpAllowlistTooManyChangesErrorDetails =
        ipAllowlistTooManyChanges.getOrThrow("ipAllowlistTooManyChanges")

    /** The list would grow past the most ranges it can hold. */
    fun asIpAllowlistTooManyRanges(): BetaIpAllowlistTooManyRangesErrorDetails =
        ipAllowlistTooManyRanges.getOrThrow("ipAllowlistTooManyRanges")

    /** The list is enforced, and the new list leaves out the address the request came from. */
    fun asIpAllowlistWouldLockOut(): BetaIpAllowlistWouldLockOutErrorDetails =
        ipAllowlistWouldLockOut.getOrThrow("ipAllowlistWouldLockOut")

    /** Anthropic sets this organization's IP allowlist, so only Anthropic support can change it. */
    fun asIpAllowlistChangesDisabled(): BetaIpAllowlistChangesDisabledErrorDetails =
        ipAllowlistChangesDisabled.getOrThrow("ipAllowlistChangesDisabled")

    /**
     * Other changes to the organization were in progress, so nothing was saved. Repeat the request.
     */
    fun asIpAllowlistBusy(): BetaIpAllowlistBusyErrorDetails =
        ipAllowlistBusy.getOrThrow("ipAllowlistBusy")

    /**
     * The list has changed since `ip_ranges_version` was read, so nothing was saved. Read the list
     * again.
     */
    fun asIpAllowlistVersionMismatch(): BetaIpAllowlistVersionMismatchErrorDetails =
        ipAllowlistVersionMismatch.getOrThrow("ipAllowlistVersionMismatch")

    /**
     * The requested page of the report has more usage than one page can hold. Send a lower `limit`
     * and page through the rest.
     */
    fun asReportPageTooLarge(): BetaReportPageTooLargeErrorDetails =
        reportPageTooLarge.getOrThrow("reportPageTooLarge")

    /**
     * A day in the report has usage in more groups than the report can return. The error message
     * names the endpoint to use instead.
     */
    fun asTooManyReportGroups(): BetaTooManyReportGroupsErrorDetails =
        tooManyReportGroups.getOrThrow("tooManyReportGroups")

    /**
     * The organization cannot retrieve, set or delete spend limits with an Admin API credential.
     */
    fun asSpendLimitsAdminApiWritesNotEnabled():
        BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails =
        spendLimitsAdminApiWritesNotEnabled.getOrThrow("spendLimitsAdminApiWritesNotEnabled")

    /**
     * The organization has more connectors than this endpoint can list or, with the `enabled`
     * filter, more connector tool restrictions than it can filter by, and retrying will not help.
     * The message says whether listing without `enabled` will.
     */
    fun asTooManyConnectors(): BetaTooManyConnectorsErrorDetails =
        tooManyConnectors.getOrThrow("tooManyConnectors")

    /**
     * There are more connector requests than this endpoint can read in one call, and retrying will
     * not help. The message says which filter, if any, narrows the call.
     */
    fun asTooManyConnectorRequests(): BetaTooManyConnectorRequestsErrorDetails =
        tooManyConnectorRequests.getOrThrow("tooManyConnectorRequests")

    /**
     * The organization enabled this connector earlier and has since removed it, and only an owner
     * in claude.ai can enable it again, which approves the Connector Request.
     */
    fun asConnectorPreviouslyRemoved(): BetaConnectorPreviouslyRemovedErrorDetails =
        connectorPreviouslyRemoved.getOrThrow("connectorPreviouslyRemoved")

    /**
     * The Connector Request was denied and no member is waiting on it, so it cannot be approved.
     * Enable the connector in claude.ai's settings, or remove any Connector Request Block and
     * approve after a member asks again.
     */
    fun asConnectorRequestDenied(): BetaConnectorRequestDeniedErrorDetails =
        connectorRequestDenied.getOrThrow("connectorRequestDenied")

    /**
     * Enabling the connector needs input that only claude.ai's settings can take, so it cannot be
     * enabled through this API. An owner who enables it in claude.ai approves the Connector
     * Request.
     */
    fun asConnectorRequiresSetup(): BetaConnectorRequiresSetupErrorDetails =
        connectorRequiresSetup.getOrThrow("connectorRequiresSetup")

    /**
     * The connector cannot be enabled for the organization, through this API or in claude.ai: for
     * example, the connector directory no longer lists it or does not offer it to the organization.
     * Deny the Connector Request so that the members waiting on it are answered.
     */
    fun asConnectorUnavailable(): BetaConnectorUnavailableErrorDetails =
        connectorUnavailable.getOrThrow("connectorUnavailable")

    /**
     * The organization must accept legal terms each time it enables a connector, which only a
     * signed-in owner can do, so the connector cannot be enabled through this API. An owner who
     * enables it in claude.ai approves the Connector Request.
     */
    fun asLegalAttestationRequired(): BetaLegalAttestationRequiredErrorDetails =
        legalAttestationRequired.getOrThrow("legalAttestationRequired")

    /**
     * The connector was enabled and the Connector Request approved, but its Connector Request Block
     * could not be removed. Repeat the request, or delete the block, to finish.
     */
    fun asBlockNotRemoved(): BetaBlockNotRemovedErrorDetails =
        blockNotRemoved.getOrThrow("blockNotRemoved")

    /**
     * The Connector Request is already approved and no member is waiting on it, so it cannot be
     * denied. Set a Connector Request Block if members should not be able to ask for the connector
     * again.
     */
    fun asConnectorRequestApproved(): BetaConnectorRequestApprovedErrorDetails =
        connectorRequestApproved.getOrThrow("connectorRequestApproved")

    /**
     * The members waiting on the connector were denied, but the Connector Request Block could not
     * be recorded. Repeat the request to finish.
     */
    fun asBlockNotRecorded(): BetaBlockNotRecordedErrorDetails =
        blockNotRecorded.getOrThrow("blockNotRecorded")

    /**
     * The tag key accepts any value, so this API does not list its values or add values to it. An
     * owner can switch it to a list in claude.ai's settings.
     */
    fun asTagKeyNotList(): BetaTagKeyNotListErrorDetails = tagKeyNotList.getOrThrow("tagKeyNotList")

    /**
     * A tag value is not a string of 1 to 256 characters with no leading or trailing whitespace, no
     * `anthropic:` prefix in any letter case, and no control, line-break, invisible or
     * blank-looking characters. A project's tags also take `null`, which removes a key's value.
     */
    fun asInvalidTagValue(): BetaInvalidTagValueErrorDetails =
        invalidTagValue.getOrThrow("invalidTagValue")

    /**
     * The tag key is archived. Values cannot be added to it, and a project's value for it can only
     * be removed or sent back unchanged.
     */
    fun asTagKeyArchived(): BetaTagKeyArchivedErrorDetails =
        tagKeyArchived.getOrThrow("tagKeyArchived")

    /**
     * The tag key already has the maximum number of active values on its list. Archive values in
     * claude.ai's settings first.
     */
    fun asTooManyListedTagValues(): BetaTooManyListedTagValuesErrorDetails =
        tooManyListedTagValues.getOrThrow("tooManyListedTagValues")

    /**
     * The tag key accepts any value except the archived values on its list, and this is one of
     * them, so only a project that already has it can keep it. Use another value.
     */
    fun asTagValueArchived(): BetaTagValueArchivedErrorDetails =
        tagValueArchived.getOrThrow("tagValueArchived")

    /**
     * The tag key accepts only its active listed values, or the value the project already has. Add
     * the value to the list first; an archived value must be made active again in claude.ai's
     * settings.
     */
    fun asTagValueNotOnList(): BetaTagValueNotOnListErrorDetails =
        tagValueNotOnList.getOrThrow("tagValueNotOnList")

    /**
     * The tag key accepts any value and has reached its limit of different values that are not on
     * its list. Use a value it has had before, use another tag key, or have an owner switch it to a
     * list in claude.ai's settings and add the value to the list.
     */
    fun asTooManyUnlistedTagValues(): BetaTooManyUnlistedTagValuesErrorDetails =
        tooManyUnlistedTagValues.getOrThrow("tooManyUnlistedTagValues")

    /**
     * A key in `tags` does not exactly match the name of one of the organization's tag keys
     * (case-sensitive).
     */
    fun asUnknownTagKey(): BetaUnknownTagKeyErrorDetails = unknownTagKey.getOrThrow("unknownTagKey")

    /**
     * The request body did not finish arriving in time, so nothing was done. Send a smaller body,
     * or send it over a faster connection.
     */
    fun asRequestBodyTimeout(): BetaRequestBodyTimeoutErrorDetails =
        requestBodyTimeout.getOrThrow("requestBodyTimeout")

    /**
     * The organization has reached its limit of settings documents, counting unused ones. An owner
     * can remove unused documents in claude.ai. Deleting a group's settings or clearing the default
     * settings also frees a document, if nothing else uses it. None of these works once the
     * organization has also reached its settings history limit.
     */
    fun asSettingsDocumentLimitExceeded(): BetaSettingsDocumentLimitExceededErrorDetails =
        settingsDocumentLimitExceeded.getOrThrow("settingsDocumentLimitExceeded")

    /**
     * The organization has reached its settings history limit, a cap on stored versions of its
     * settings documents. Nothing in the API or claude.ai lowers the count, so contact support.
     * Creating or deleting group settings, creating or clearing the default settings, and
     * reordering are refused. Changing the mode still works, unless it would copy the organization
     * settings into a new default.
     */
    fun asSettingsHistoryLimitExceeded(): BetaSettingsHistoryLimitExceededErrorDetails =
        settingsHistoryLimitExceeded.getOrThrow("settingsHistoryLimitExceeded")

    /**
     * This stored settings document currently cannot be read or replaced. Contact support, or, if
     * you no longer need these settings, delete the group's settings or clear the default.
     */
    fun asCmekFeatureUnsupported(): BetaCmekFeatureUnsupportedErrorDetails =
        cmekFeatureUnsupported.getOrThrow("cmekFeatureUnsupported")

    /** This RBAC Group has no Claude Code managed settings. */
    fun asRbacGroupManagedSettingsNotFound(): BetaRbacGroupManagedSettingsNotFoundErrorDetails =
        rbacGroupManagedSettingsNotFound.getOrThrow("rbacGroupManagedSettingsNotFound")

    /**
     * The RBAC Group order already has the most groups allowed. Delete another group's settings
     * first.
     */
    fun asRbacGroupOrderLimitExceeded(): BetaRbacGroupOrderLimitExceededErrorDetails =
        rbacGroupOrderLimitExceeded.getOrThrow("rbacGroupOrderLimitExceeded")

    /** The RBAC Group is not one of the organization's groups. */
    fun asRbacGroupNotFound(): BetaRbacGroupNotFoundErrorDetails =
        rbacGroupNotFound.getOrThrow("rbacGroupNotFound")

    /**
     * The request set the channel up, and `settings` was then refused. The channel stays set up
     * with every setting unset.
     */
    fun asSlackChannelSetUpSettingsRefused(): BetaSlackChannelSetUpSettingsRefusedErrorDetails =
        slackChannelSetUpSettingsRefused.getOrThrow("slackChannelSetUpSettingsRefused")

    /**
     * The API key lacks the scope the request needs: `read:claude_tag` for a read,
     * `write:claude_tag` for a change.
     */
    fun asApiKeyScopeMissing(): BetaApiKeyScopeMissingErrorDetails =
        apiKeyScopeMissing.getOrThrow("apiKeyScopeMissing")

    /** Changes through the Claude Tag API are not enabled for the organization. */
    fun asClaudeTagWritesNotEnabled(): BetaClaudeTagWritesNotEnabledErrorDetails =
        claudeTagWritesNotEnabled.getOrThrow("claudeTagWritesNotEnabled")

    /** The organization's compliance configuration does not let Claude Tag store anything new. */
    fun asComplianceConfigurationRestricted(): BetaComplianceConfigurationRestrictedErrorDetails =
        complianceConfigurationRestricted.getOrThrow("complianceConfigurationRestricted")

    /** The credential is not a scoped API key that is bound at the organization level. */
    fun asOrganizationLevelScopedApiKeyRequired():
        BetaOrganizationLevelScopedApiKeyRequiredErrorDetails =
        organizationLevelScopedApiKeyRequired.getOrThrow("organizationLevelScopedApiKeyRequired")

    /** `settings.environment_id` names no Environment within the organization's reach. */
    fun asEnvironmentNotFound(): BetaEnvironmentNotFoundErrorDetails =
        environmentNotFound.getOrThrow("environmentNotFound")

    /**
     * `settings.environment_id` names no Environment within the organization's reach, and the
     * request had set the channel up by then. The channel stays set up with every setting unset.
     */
    fun asSlackChannelSetUpEnvironmentNotFound():
        BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails =
        slackChannelSetUpEnvironmentNotFound.getOrThrow("slackChannelSetUpEnvironmentNotFound")

    /**
     * The request set the channel up, and something else then changed the channel or removed it.
     * Nothing of `settings` was stored.
     */
    fun asSlackChannelSetUpSettingsConflict(): BetaSlackChannelSetUpSettingsConflictErrorDetails =
        slackChannelSetUpSettingsConflict.getOrThrow("slackChannelSetUpSettingsConflict")

    /** The organization has reached the limit on Bundles. */
    fun asBundleLimitExceeded(): BetaBundleLimitExceededErrorDetails =
        bundleLimitExceeded.getOrThrow("bundleLimitExceeded")

    /**
     * The request is not supported for an organization that may use customer-managed encryption
     * keys.
     */
    fun asCmekNotRuledOut(): BetaCmekNotRuledOutErrorDetails =
        cmekNotRuledOut.getOrThrow("cmekNotRuledOut")

    /**
     * The request is not supported for an organization that uses customer-managed encryption keys.
     */
    fun asCmekOperationUnsupported(): BetaCmekOperationUnsupportedErrorDetails =
        cmekOperationUnsupported.getOrThrow("cmekOperationUnsupported")

    /** Remote sessions are not enabled for the organization. */
    fun asRemoteSessionsNotEnabled(): BetaRemoteSessionsNotEnabledErrorDetails =
        remoteSessionsNotEnabled.getOrThrow("remoteSessionsNotEnabled")

    /**
     * The Bundle has an attachment this API does not support editing, so the Bundle can be changed
     * only in claude.ai.
     */
    fun asBundleAttachmentNotSupported(): BetaBundleAttachmentNotSupportedErrorDetails =
        bundleAttachmentNotSupported.getOrThrow("bundleAttachmentNotSupported")

    /** This Bundle is managed in claude.ai and can't be changed through the API. */
    fun asBundleOnCall(): BetaBundleOnCallErrorDetails = bundleOnCall.getOrThrow("bundleOnCall")

    /** The update adds an entry, and the list would hold more distinct entries than the limit. */
    fun asPluginLimitExceeded(): BetaPluginLimitExceededErrorDetails =
        pluginLimitExceeded.getOrThrow("pluginLimitExceeded")

    /** The update adds a Plugin that is not available to the organization. */
    fun asPluginNotAvailable(): BetaPluginNotAvailableErrorDetails =
        pluginNotAvailable.getOrThrow("pluginNotAvailable")

    /** The update adds an entry, and the request or the Bundle would hold more than the limit. */
    fun asRepositoryLimitExceeded(): BetaRepositoryLimitExceededErrorDetails =
        repositoryLimitExceeded.getOrThrow("repositoryLimitExceeded")

    /** An added entry names nothing available to the organization. */
    fun asRepositoryNotAvailable(): BetaRepositoryNotAvailableErrorDetails =
        repositoryNotAvailable.getOrThrow("repositoryNotAvailable")

    /**
     * An added entry of `repositories` would raise read-only access that the Bundle grants, and the
     * request leaves `read_only_repositories` out.
     */
    fun asRepositoryReadOnly(): BetaRepositoryReadOnlyErrorDetails =
        repositoryReadOnly.getOrThrow("repositoryReadOnly")

    /** An added entry is a former name of a repository that is available to the organization. */
    fun asRepositoryRenamed(): BetaRepositoryRenamedErrorDetails =
        repositoryRenamed.getOrThrow("repositoryRenamed")

    /**
     * An added entry of `read_only_repositories` names a repository that the Bundle grants write
     * access to, and the request leaves `repositories` out.
     */
    fun asRepositoryWritable(): BetaRepositoryWritableErrorDetails =
        repositoryWritable.getOrThrow("repositoryWritable")

    /**
     * The update lets the credential match a request that it did not match before, or changes a
     * setting in `auth`, and leaves the secret out.
     */
    fun asCredentialAuthRequired(): BetaCredentialAuthRequiredErrorDetails =
        credentialAuthRequired.getOrThrow("credentialAuthRequired")

    /** The request includes a host that no credential may reach. */
    fun asCredentialHostNotAllowed(): BetaCredentialHostNotAllowedErrorDetails =
        credentialHostNotAllowed.getOrThrow("credentialHostNotAllowed")

    /**
     * The organization has a network rule that blocks requests to a host in the request or requires
     * approval for them.
     */
    fun asCredentialHostRestricted(): BetaCredentialHostRestrictedErrorDetails =
        credentialHostRestricted.getOrThrow("credentialHostRestricted")

    /** The Bundle holds as many credentials as it can. Only a create returns this. */
    fun asCredentialLimitExceeded(): BetaCredentialLimitExceededErrorDetails =
        credentialLimitExceeded.getOrThrow("credentialLimitExceeded")

    /** Another credential of the Bundle has the same `allowed_hosts` and `path_prefixes`. */
    fun asCredentialAlreadyExists(): BetaCredentialAlreadyExistsErrorDetails =
        credentialAlreadyExists.getOrThrow("credentialAlreadyExists")

    /** `allowed_hosts` covers a host that a read-only credential of the Bundle also covers. */
    fun asCredentialHostInUse(): BetaCredentialHostInUseErrorDetails =
        credentialHostInUse.getOrThrow("credentialHostInUse")

    /** The credential is read-only: it is changed in claude.ai. */
    fun asCredentialReadOnly(): BetaCredentialReadOnlyErrorDetails =
        credentialReadOnly.getOrThrow("credentialReadOnly")

    /**
     * Bundle Credentials are not enabled for the organization. An organization owner can delete the
     * credential in claude.ai.
     */
    fun asClaudeTagCredentialsNotEnabled(): BetaClaudeTagCredentialsNotEnabledErrorDetails =
        claudeTagCredentialsNotEnabled.getOrThrow("claudeTagCredentialsNotEnabled")

    /** The Bundle holds as many Bundle Domains as it can. Only a create returns this. */
    fun asDomainLimitExceeded(): BetaDomainLimitExceededErrorDetails =
        domainLimitExceeded.getOrThrow("domainLimitExceeded")

    /** Another Bundle Domain of the Bundle has the same `match` and `action`. */
    fun asDomainAlreadyExists(): BetaDomainAlreadyExistsErrorDetails =
        domainAlreadyExists.getOrThrow("domainAlreadyExists")

    /** The Bundle Domain is read-only. */
    fun asDomainReadOnly(): BetaDomainReadOnlyErrorDetails =
        domainReadOnly.getOrThrow("domainReadOnly")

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
     * Optional<String> result = errorDetails.accept(new ErrorDetails.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitAvailableToolsLimitExceeded(AvailableToolsLimitExceededErrorDetails availableToolsLimitExceeded) {
     *         return Optional.of(availableToolsLimitExceeded.toString());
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
            availableToolsLimitExceeded != null ->
                visitor.visitAvailableToolsLimitExceeded(availableToolsLimitExceeded)
            claudeCodeKeyCreatorNotMember != null ->
                visitor.visitClaudeCodeKeyCreatorNotMember(claudeCodeKeyCreatorNotMember)
            claudeCodeVersionTooOld != null ->
                visitor.visitClaudeCodeVersionTooOld(claudeCodeVersionTooOld)
            cmekKeyDisabled != null -> visitor.visitCmekKeyDisabled(cmekKeyDisabled)
            cmekKeyNetworkBlocked != null ->
                visitor.visitCmekKeyNetworkBlocked(cmekKeyNetworkBlocked)
            cmekNotApproved != null -> visitor.visitCmekNotApproved(cmekNotApproved)
            compactionBlockAmbiguous != null ->
                visitor.visitCompactionBlockAmbiguous(compactionBlockAmbiguous)
            compactionBlockMisplaced != null ->
                visitor.visitCompactionBlockMisplaced(compactionBlockMisplaced)
            compactionContentMismatch != null ->
                visitor.visitCompactionContentMismatch(compactionContentMismatch)
            compactionIncompleteTurn != null ->
                visitor.visitCompactionIncompleteTurn(compactionIncompleteTurn)
            compactionNothingToSummarize != null ->
                visitor.visitCompactionNothingToSummarize(compactionNothingToSummarize)
            compactionSignatureInvalid != null ->
                visitor.visitCompactionSignatureInvalid(compactionSignatureInvalid)
            compactionTooManyToolReferences != null ->
                visitor.visitCompactionTooManyToolReferences(compactionTooManyToolReferences)
            compactionToolChangesMismatch != null ->
                visitor.visitCompactionToolChangesMismatch(compactionToolChangesMismatch)
            imageDimensionsTooLarge != null ->
                visitor.visitImageDimensionsTooLarge(imageDimensionsTooLarge)
            inferenceGeoRequired != null -> visitor.visitInferenceGeoRequired(inferenceGeoRequired)
            mediaDownloadFailed != null -> visitor.visitMediaDownloadFailed(mediaDownloadFailed)
            mediaProcessingFailed != null ->
                visitor.visitMediaProcessingFailed(mediaProcessingFailed)
            organizationOnHold != null -> visitor.visitOrganizationOnHold(organizationOnHold)
            organizationUrlFetchDisabled != null ->
                visitor.visitOrganizationUrlFetchDisabled(organizationUrlFetchDisabled)
            requestBodyEncodingInvalid != null ->
                visitor.visitRequestBodyEncodingInvalid(requestBodyEncodingInvalid)
            requestBodyEncodingUnsupported != null ->
                visitor.visitRequestBodyEncodingUnsupported(requestBodyEncodingUnsupported)
            requestJsonValuesLimitExceeded != null ->
                visitor.visitRequestJsonValuesLimitExceeded(requestJsonValuesLimitExceeded)
            threadAlreadyContinued != null ->
                visitor.visitThreadAlreadyContinued(threadAlreadyContinued)
            threadContinueInFlight != null ->
                visitor.visitThreadContinueInFlight(threadContinueInFlight)
            threadFingerprintMismatch != null ->
                visitor.visitThreadFingerprintMismatch(threadFingerprintMismatch)
            threadUnsupportedRequest != null ->
                visitor.visitThreadUnsupportedRequest(threadUnsupportedRequest)
            toolNameConflict != null -> visitor.visitToolNameConflict(toolNameConflict)
            toolReferenceUnresolved != null ->
                visitor.visitToolReferenceUnresolved(toolReferenceUnresolved)
            userProfileRequired != null -> visitor.visitUserProfileRequired(userProfileRequired)
            linkedOrganizationBillingUnavailable != null ->
                visitor.visitLinkedOrganizationBillingUnavailable(
                    linkedOrganizationBillingUnavailable
                )
            linkedOrganizationSpendLimitReached != null ->
                visitor.visitLinkedOrganizationSpendLimitReached(
                    linkedOrganizationSpendLimitReached
                )
            linkedBillingRequired != null ->
                visitor.visitLinkedBillingRequired(linkedBillingRequired)
            organizationMediaUrlsDisabled != null ->
                visitor.visitOrganizationMediaUrlsDisabled(organizationMediaUrlsDisabled)
            userProfileBillingNotAuthorized != null ->
                visitor.visitUserProfileBillingNotAuthorized(userProfileBillingNotAuthorized)
            userProfileNotBillable != null ->
                visitor.visitUserProfileNotBillable(userProfileNotBillable)
            threadNotFound != null -> visitor.visitThreadNotFound(threadNotFound)
            skillReadBlockedUndecryptable != null ->
                visitor.visitSkillReadBlockedUndecryptable(skillReadBlockedUndecryptable)
            requestBodyTooLargeAfterDecoding != null ->
                visitor.visitRequestBodyTooLargeAfterDecoding(requestBodyTooLargeAfterDecoding)
            contractSpendLimitReached != null ->
                visitor.visitContractSpendLimitReached(contractSpendLimitReached)
            enforcedSpendLimitReached != null ->
                visitor.visitEnforcedSpendLimitReached(enforcedSpendLimitReached)
            rampLimitExceeded != null -> visitor.visitRampLimitExceeded(rampLimitExceeded)
            schemaCompilationRateLimitExceeded != null ->
                visitor.visitSchemaCompilationRateLimitExceeded(schemaCompilationRateLimitExceeded)
            cmekKeyUnreachable != null -> visitor.visitCmekKeyUnreachable(cmekKeyUnreachable)
            storageNotReady != null -> visitor.visitStorageNotReady(storageNotReady)
            compactionUnavailable != null ->
                visitor.visitCompactionUnavailable(compactionUnavailable)
            documentTextLimitExceeded != null ->
                visitor.visitDocumentTextLimitExceeded(documentTextLimitExceeded)
            workspaceHumanReviewDisabled != null ->
                visitor.visitWorkspaceHumanReviewDisabled(workspaceHumanReviewDisabled)
            storageQuotaExceeded != null -> visitor.visitStorageQuotaExceeded(storageQuotaExceeded)
            fileNotDownloadable != null -> visitor.visitFileNotDownloadable(fileNotDownloadable)
            fileExpired != null -> visitor.visitFileExpired(fileExpired)
            cmekContextUnavailable != null ->
                visitor.visitCmekContextUnavailable(cmekContextUnavailable)
            orgApiKeyLimitExceeded != null ->
                visitor.visitOrgApiKeyLimitExceeded(orgApiKeyLimitExceeded)
            workspaceApiKeyLimitExceeded != null ->
                visitor.visitWorkspaceApiKeyLimitExceeded(workspaceApiKeyLimitExceeded)
            apiKeyRequesterUnconfirmed != null ->
                visitor.visitApiKeyRequesterUnconfirmed(apiKeyRequesterUnconfirmed)
            sandboxEgressRestricted != null ->
                visitor.visitSandboxEgressRestricted(sandboxEgressRestricted)
            userProfileNotFound != null -> visitor.visitUserProfileNotFound(userProfileNotFound)
            externalKeyInWorkspacePolicy != null ->
                visitor.visitExternalKeyInWorkspacePolicy(externalKeyInWorkspacePolicy)
            alreadyMember != null -> visitor.visitAlreadyMember(alreadyMember)
            cannotInviteEmailsWithUnverifiedDomains != null ->
                visitor.visitCannotInviteEmailsWithUnverifiedDomains(
                    cannotInviteEmailsWithUnverifiedDomains
                )
            emailDomainNotAllowed != null ->
                visitor.visitEmailDomainNotAllowed(emailDomainNotAllowed)
            inviteAlreadyExists != null -> visitor.visitInviteAlreadyExists(inviteAlreadyExists)
            orgMemberLimitExceeded != null ->
                visitor.visitOrgMemberLimitExceeded(orgMemberLimitExceeded)
            rbacGroupGrantsOwnerAccess != null ->
                visitor.visitRbacGroupGrantsOwnerAccess(rbacGroupGrantsOwnerAccess)
            rbacGroupOwnerAccessUnconfirmed != null ->
                visitor.visitRbacGroupOwnerAccessUnconfirmed(rbacGroupOwnerAccessUnconfirmed)
            cannotRemoveLastMember != null ->
                visitor.visitCannotRemoveLastMember(cannotRemoveLastMember)
            concurrentMembershipChange != null ->
                visitor.visitConcurrentMembershipChange(concurrentMembershipChange)
            externalKeyValidationFailed != null ->
                visitor.visitExternalKeyValidationFailed(externalKeyValidationFailed)
            externalKeyValidationTimedOut != null ->
                visitor.visitExternalKeyValidationTimedOut(externalKeyValidationTimedOut)
            keyProfileMismatch != null -> visitor.visitKeyProfileMismatch(keyProfileMismatch)
            workspacePolicyViolation != null ->
                visitor.visitWorkspacePolicyViolation(workspacePolicyViolation)
            externalKeyChanged != null -> visitor.visitExternalKeyChanged(externalKeyChanged)
            workspaceCreatedIncomplete != null ->
                visitor.visitWorkspaceCreatedIncomplete(workspaceCreatedIncomplete)
            baaConfirmationRequired != null ->
                visitor.visitBaaConfirmationRequired(baaConfirmationRequired)
            storageProfileMismatch != null ->
                visitor.visitStorageProfileMismatch(storageProfileMismatch)
            userProfileCleared != null -> visitor.visitUserProfileCleared(userProfileCleared)
            changeOutcomeUnknown != null -> visitor.visitChangeOutcomeUnknown(changeOutcomeUnknown)
            storageAttachedDuringArchive != null ->
                visitor.visitStorageAttachedDuringArchive(storageAttachedDuringArchive)
            workspaceMemberLimitExceeded != null ->
                visitor.visitWorkspaceMemberLimitExceeded(workspaceMemberLimitExceeded)
            complianceApiInUse != null -> visitor.visitComplianceApiInUse(complianceApiInUse)
            organizationTypeNotSupported != null ->
                visitor.visitOrganizationTypeNotSupported(organizationTypeNotSupported)
            parentOrganizationRequired != null ->
                visitor.visitParentOrganizationRequired(parentOrganizationRequired)
            rbacRoleNotFound != null -> visitor.visitRbacRoleNotFound(rbacRoleNotFound)
            unsupportedCharset != null -> visitor.visitUnsupportedCharset(unsupportedCharset)
            pluginNameTaken != null -> visitor.visitPluginNameTaken(pluginNameTaken)
            skillNameTaken != null -> visitor.visitSkillNameTaken(skillNameTaken)
            registrationPending != null -> visitor.visitRegistrationPending(registrationPending)
            scanFailed != null -> visitor.visitScanFailed(scanFailed)
            scanPending != null -> visitor.visitScanPending(scanPending)
            mcpServerNameInvalid != null -> visitor.visitMcpServerNameInvalid(mcpServerNameInvalid)
            resumptionRequestChanged != null ->
                visitor.visitResumptionRequestChanged(resumptionRequestChanged)
            resumptionTokenInvalid != null ->
                visitor.visitResumptionTokenInvalid(resumptionTokenInvalid)
            resumptionTokenRequired != null ->
                visitor.visitResumptionTokenRequired(resumptionTokenRequired)
            resumptionTokenUnusable != null ->
                visitor.visitResumptionTokenUnusable(resumptionTokenUnusable)
            organizationMcpServersDisabled != null ->
                visitor.visitOrganizationMcpServersDisabled(organizationMcpServersDisabled)
            resumptionTokenCheckUnavailable != null ->
                visitor.visitResumptionTokenCheckUnavailable(resumptionTokenCheckUnavailable)
            environmentCreateDisabled != null ->
                visitor.visitEnvironmentCreateDisabled(environmentCreateDisabled)
            environmentArchived != null -> visitor.visitEnvironmentArchived(environmentArchived)
            invalidConfigTypeChange != null ->
                visitor.visitInvalidConfigTypeChange(invalidConfigTypeChange)
            environmentUpdateDisabled != null ->
                visitor.visitEnvironmentUpdateDisabled(environmentUpdateDisabled)
            heartbeatPreconditionFailed != null ->
                visitor.visitHeartbeatPreconditionFailed(heartbeatPreconditionFailed)
            invalidMetadata != null -> visitor.visitInvalidMetadata(invalidMetadata)
            authorizationCheckUnavailable != null ->
                visitor.visitAuthorizationCheckUnavailable(authorizationCheckUnavailable)
            eligibilityListNotFound != null ->
                visitor.visitEligibilityListNotFound(eligibilityListNotFound)
            eligibilityListFileRetired != null ->
                visitor.visitEligibilityListFileRetired(eligibilityListFileRetired)
            grantRequired != null -> visitor.visitGrantRequired(grantRequired)
            organizationNotEligible != null ->
                visitor.visitOrganizationNotEligible(organizationNotEligible)
            providerNotAllowed != null -> visitor.visitProviderNotAllowed(providerNotAllowed)
            unsupportedRegion != null -> visitor.visitUnsupportedRegion(unsupportedRegion)
            storageAlreadyRegistered != null ->
                visitor.visitStorageAlreadyRegistered(storageAlreadyRegistered)
            invalidStorageArn != null -> visitor.visitInvalidStorageArn(invalidStorageArn)
            externalStorageInUse != null -> visitor.visitExternalStorageInUse(externalStorageInUse)
            externalStorageInWorkspacePolicy != null ->
                visitor.visitExternalStorageInWorkspacePolicy(externalStorageInWorkspacePolicy)
            storageVerificationFailed != null ->
                visitor.visitStorageVerificationFailed(storageVerificationFailed)
            externalKeyNotFound != null -> visitor.visitExternalKeyNotFound(externalKeyNotFound)
            externalKeyProviderMismatch != null ->
                visitor.visitExternalKeyProviderMismatch(externalKeyProviderMismatch)
            gcpProjectNotVerified != null ->
                visitor.visitGcpProjectNotVerified(gcpProjectNotVerified)
            regionNotSupported != null -> visitor.visitRegionNotSupported(regionNotSupported)
            storageNotApproved != null -> visitor.visitStorageNotApproved(storageNotApproved)
            gcpProjectControlledByAnotherOrganization != null ->
                visitor.visitGcpProjectControlledByAnotherOrganization(
                    gcpProjectControlledByAnotherOrganization
                )
            storageInUse != null -> visitor.visitStorageInUse(storageInUse)
            cannotSignOutPrimaryOwner != null ->
                visitor.visitCannotSignOutPrimaryOwner(cannotSignOutPrimaryOwner)
            cannotSignOutSelf != null -> visitor.visitCannotSignOutSelf(cannotSignOutSelf)
            organizationNotEnrolledInBeta != null ->
                visitor.visitOrganizationNotEnrolledInBeta(organizationNotEnrolledInBeta)
            cannotSignOutManagedMember != null ->
                visitor.visitCannotSignOutManagedMember(cannotSignOutManagedMember)
            cannotSignOutMembershipAdmin != null ->
                visitor.visitCannotSignOutMembershipAdmin(cannotSignOutMembershipAdmin)
            cannotSignOutOwner != null -> visitor.visitCannotSignOutOwner(cannotSignOutOwner)
            cannotSignOutPrivilegedMember != null ->
                visitor.visitCannotSignOutPrivilegedMember(cannotSignOutPrivilegedMember)
            approvalRequired != null -> visitor.visitApprovalRequired(approvalRequired)
            externalStorageNotAvailable != null ->
                visitor.visitExternalStorageNotAvailable(externalStorageNotAvailable)
            humanReviewNotAvailable != null ->
                visitor.visitHumanReviewNotAvailable(humanReviewNotAvailable)
            humanReviewOnWithExternalStorage != null ->
                visitor.visitHumanReviewOnWithExternalStorage(humanReviewOnWithExternalStorage)
            storageCapacityReached != null ->
                visitor.visitStorageCapacityReached(storageCapacityReached)
            storageNotAttachable != null -> visitor.visitStorageNotAttachable(storageNotAttachable)
            transcriptsStorageRequired != null ->
                visitor.visitTranscriptsStorageRequired(transcriptsStorageRequired)
            storageAttachLimitReached != null ->
                visitor.visitStorageAttachLimitReached(storageAttachLimitReached)
            storageProfileStillRequired != null ->
                visitor.visitStorageProfileStillRequired(storageProfileStillRequired)
            storageChangedConcurrently != null ->
                visitor.visitStorageChangedConcurrently(storageChangedConcurrently)
            workspaceChangedConcurrently != null ->
                visitor.visitWorkspaceChangedConcurrently(workspaceChangedConcurrently)
            ipNotInAllowedRange != null -> visitor.visitIpNotInAllowedRange(ipNotInAllowedRange)
            ipAllowlistCannotRemoveLastRange != null ->
                visitor.visitIpAllowlistCannotRemoveLastRange(ipAllowlistCannotRemoveLastRange)
            ipAllowlistDuplicateRange != null ->
                visitor.visitIpAllowlistDuplicateRange(ipAllowlistDuplicateRange)
            ipAllowlistRangeTooBroad != null ->
                visitor.visitIpAllowlistRangeTooBroad(ipAllowlistRangeTooBroad)
            ipAllowlistTooManyChanges != null ->
                visitor.visitIpAllowlistTooManyChanges(ipAllowlistTooManyChanges)
            ipAllowlistTooManyRanges != null ->
                visitor.visitIpAllowlistTooManyRanges(ipAllowlistTooManyRanges)
            ipAllowlistWouldLockOut != null ->
                visitor.visitIpAllowlistWouldLockOut(ipAllowlistWouldLockOut)
            ipAllowlistChangesDisabled != null ->
                visitor.visitIpAllowlistChangesDisabled(ipAllowlistChangesDisabled)
            ipAllowlistBusy != null -> visitor.visitIpAllowlistBusy(ipAllowlistBusy)
            ipAllowlistVersionMismatch != null ->
                visitor.visitIpAllowlistVersionMismatch(ipAllowlistVersionMismatch)
            reportPageTooLarge != null -> visitor.visitReportPageTooLarge(reportPageTooLarge)
            tooManyReportGroups != null -> visitor.visitTooManyReportGroups(tooManyReportGroups)
            spendLimitsAdminApiWritesNotEnabled != null ->
                visitor.visitSpendLimitsAdminApiWritesNotEnabled(
                    spendLimitsAdminApiWritesNotEnabled
                )
            tooManyConnectors != null -> visitor.visitTooManyConnectors(tooManyConnectors)
            tooManyConnectorRequests != null ->
                visitor.visitTooManyConnectorRequests(tooManyConnectorRequests)
            connectorPreviouslyRemoved != null ->
                visitor.visitConnectorPreviouslyRemoved(connectorPreviouslyRemoved)
            connectorRequestDenied != null ->
                visitor.visitConnectorRequestDenied(connectorRequestDenied)
            connectorRequiresSetup != null ->
                visitor.visitConnectorRequiresSetup(connectorRequiresSetup)
            connectorUnavailable != null -> visitor.visitConnectorUnavailable(connectorUnavailable)
            legalAttestationRequired != null ->
                visitor.visitLegalAttestationRequired(legalAttestationRequired)
            blockNotRemoved != null -> visitor.visitBlockNotRemoved(blockNotRemoved)
            connectorRequestApproved != null ->
                visitor.visitConnectorRequestApproved(connectorRequestApproved)
            blockNotRecorded != null -> visitor.visitBlockNotRecorded(blockNotRecorded)
            tagKeyNotList != null -> visitor.visitTagKeyNotList(tagKeyNotList)
            invalidTagValue != null -> visitor.visitInvalidTagValue(invalidTagValue)
            tagKeyArchived != null -> visitor.visitTagKeyArchived(tagKeyArchived)
            tooManyListedTagValues != null ->
                visitor.visitTooManyListedTagValues(tooManyListedTagValues)
            tagValueArchived != null -> visitor.visitTagValueArchived(tagValueArchived)
            tagValueNotOnList != null -> visitor.visitTagValueNotOnList(tagValueNotOnList)
            tooManyUnlistedTagValues != null ->
                visitor.visitTooManyUnlistedTagValues(tooManyUnlistedTagValues)
            unknownTagKey != null -> visitor.visitUnknownTagKey(unknownTagKey)
            requestBodyTimeout != null -> visitor.visitRequestBodyTimeout(requestBodyTimeout)
            settingsDocumentLimitExceeded != null ->
                visitor.visitSettingsDocumentLimitExceeded(settingsDocumentLimitExceeded)
            settingsHistoryLimitExceeded != null ->
                visitor.visitSettingsHistoryLimitExceeded(settingsHistoryLimitExceeded)
            cmekFeatureUnsupported != null ->
                visitor.visitCmekFeatureUnsupported(cmekFeatureUnsupported)
            rbacGroupManagedSettingsNotFound != null ->
                visitor.visitRbacGroupManagedSettingsNotFound(rbacGroupManagedSettingsNotFound)
            rbacGroupOrderLimitExceeded != null ->
                visitor.visitRbacGroupOrderLimitExceeded(rbacGroupOrderLimitExceeded)
            rbacGroupNotFound != null -> visitor.visitRbacGroupNotFound(rbacGroupNotFound)
            slackChannelSetUpSettingsRefused != null ->
                visitor.visitSlackChannelSetUpSettingsRefused(slackChannelSetUpSettingsRefused)
            apiKeyScopeMissing != null -> visitor.visitApiKeyScopeMissing(apiKeyScopeMissing)
            claudeTagWritesNotEnabled != null ->
                visitor.visitClaudeTagWritesNotEnabled(claudeTagWritesNotEnabled)
            complianceConfigurationRestricted != null ->
                visitor.visitComplianceConfigurationRestricted(complianceConfigurationRestricted)
            organizationLevelScopedApiKeyRequired != null ->
                visitor.visitOrganizationLevelScopedApiKeyRequired(
                    organizationLevelScopedApiKeyRequired
                )
            environmentNotFound != null -> visitor.visitEnvironmentNotFound(environmentNotFound)
            slackChannelSetUpEnvironmentNotFound != null ->
                visitor.visitSlackChannelSetUpEnvironmentNotFound(
                    slackChannelSetUpEnvironmentNotFound
                )
            slackChannelSetUpSettingsConflict != null ->
                visitor.visitSlackChannelSetUpSettingsConflict(slackChannelSetUpSettingsConflict)
            bundleLimitExceeded != null -> visitor.visitBundleLimitExceeded(bundleLimitExceeded)
            cmekNotRuledOut != null -> visitor.visitCmekNotRuledOut(cmekNotRuledOut)
            cmekOperationUnsupported != null ->
                visitor.visitCmekOperationUnsupported(cmekOperationUnsupported)
            remoteSessionsNotEnabled != null ->
                visitor.visitRemoteSessionsNotEnabled(remoteSessionsNotEnabled)
            bundleAttachmentNotSupported != null ->
                visitor.visitBundleAttachmentNotSupported(bundleAttachmentNotSupported)
            bundleOnCall != null -> visitor.visitBundleOnCall(bundleOnCall)
            pluginLimitExceeded != null -> visitor.visitPluginLimitExceeded(pluginLimitExceeded)
            pluginNotAvailable != null -> visitor.visitPluginNotAvailable(pluginNotAvailable)
            repositoryLimitExceeded != null ->
                visitor.visitRepositoryLimitExceeded(repositoryLimitExceeded)
            repositoryNotAvailable != null ->
                visitor.visitRepositoryNotAvailable(repositoryNotAvailable)
            repositoryReadOnly != null -> visitor.visitRepositoryReadOnly(repositoryReadOnly)
            repositoryRenamed != null -> visitor.visitRepositoryRenamed(repositoryRenamed)
            repositoryWritable != null -> visitor.visitRepositoryWritable(repositoryWritable)
            credentialAuthRequired != null ->
                visitor.visitCredentialAuthRequired(credentialAuthRequired)
            credentialHostNotAllowed != null ->
                visitor.visitCredentialHostNotAllowed(credentialHostNotAllowed)
            credentialHostRestricted != null ->
                visitor.visitCredentialHostRestricted(credentialHostRestricted)
            credentialLimitExceeded != null ->
                visitor.visitCredentialLimitExceeded(credentialLimitExceeded)
            credentialAlreadyExists != null ->
                visitor.visitCredentialAlreadyExists(credentialAlreadyExists)
            credentialHostInUse != null -> visitor.visitCredentialHostInUse(credentialHostInUse)
            credentialReadOnly != null -> visitor.visitCredentialReadOnly(credentialReadOnly)
            claudeTagCredentialsNotEnabled != null ->
                visitor.visitClaudeTagCredentialsNotEnabled(claudeTagCredentialsNotEnabled)
            domainLimitExceeded != null -> visitor.visitDomainLimitExceeded(domainLimitExceeded)
            domainAlreadyExists != null -> visitor.visitDomainAlreadyExists(domainAlreadyExists)
            domainReadOnly != null -> visitor.visitDomainReadOnly(domainReadOnly)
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
    fun validate(): ErrorDetails = apply {
        if (validated) {
            return@apply
        }

        when {
            availableToolsLimitExceeded != null -> availableToolsLimitExceeded.validate()
            claudeCodeKeyCreatorNotMember != null -> claudeCodeKeyCreatorNotMember.validate()
            claudeCodeVersionTooOld != null -> claudeCodeVersionTooOld.validate()
            cmekKeyDisabled != null -> cmekKeyDisabled.validate()
            cmekKeyNetworkBlocked != null -> cmekKeyNetworkBlocked.validate()
            cmekNotApproved != null -> cmekNotApproved.validate()
            compactionBlockAmbiguous != null -> compactionBlockAmbiguous.validate()
            compactionBlockMisplaced != null -> compactionBlockMisplaced.validate()
            compactionContentMismatch != null -> compactionContentMismatch.validate()
            compactionIncompleteTurn != null -> compactionIncompleteTurn.validate()
            compactionNothingToSummarize != null -> compactionNothingToSummarize.validate()
            compactionSignatureInvalid != null -> compactionSignatureInvalid.validate()
            compactionTooManyToolReferences != null -> compactionTooManyToolReferences.validate()
            compactionToolChangesMismatch != null -> compactionToolChangesMismatch.validate()
            imageDimensionsTooLarge != null -> imageDimensionsTooLarge.validate()
            inferenceGeoRequired != null -> inferenceGeoRequired.validate()
            mediaDownloadFailed != null -> mediaDownloadFailed.validate()
            mediaProcessingFailed != null -> mediaProcessingFailed.validate()
            organizationOnHold != null -> organizationOnHold.validate()
            organizationUrlFetchDisabled != null -> organizationUrlFetchDisabled.validate()
            requestBodyEncodingInvalid != null -> requestBodyEncodingInvalid.validate()
            requestBodyEncodingUnsupported != null -> requestBodyEncodingUnsupported.validate()
            requestJsonValuesLimitExceeded != null -> requestJsonValuesLimitExceeded.validate()
            threadAlreadyContinued != null -> threadAlreadyContinued.validate()
            threadContinueInFlight != null -> threadContinueInFlight.validate()
            threadFingerprintMismatch != null -> threadFingerprintMismatch.validate()
            threadUnsupportedRequest != null -> threadUnsupportedRequest.validate()
            toolNameConflict != null -> toolNameConflict.validate()
            toolReferenceUnresolved != null -> toolReferenceUnresolved.validate()
            userProfileRequired != null -> userProfileRequired.validate()
            linkedOrganizationBillingUnavailable != null ->
                linkedOrganizationBillingUnavailable.validate()
            linkedOrganizationSpendLimitReached != null ->
                linkedOrganizationSpendLimitReached.validate()
            linkedBillingRequired != null -> linkedBillingRequired.validate()
            organizationMediaUrlsDisabled != null -> organizationMediaUrlsDisabled.validate()
            userProfileBillingNotAuthorized != null -> userProfileBillingNotAuthorized.validate()
            userProfileNotBillable != null -> userProfileNotBillable.validate()
            threadNotFound != null -> threadNotFound.validate()
            skillReadBlockedUndecryptable != null -> skillReadBlockedUndecryptable.validate()
            requestBodyTooLargeAfterDecoding != null -> requestBodyTooLargeAfterDecoding.validate()
            contractSpendLimitReached != null -> contractSpendLimitReached.validate()
            enforcedSpendLimitReached != null -> enforcedSpendLimitReached.validate()
            rampLimitExceeded != null -> rampLimitExceeded.validate()
            schemaCompilationRateLimitExceeded != null ->
                schemaCompilationRateLimitExceeded.validate()
            cmekKeyUnreachable != null -> cmekKeyUnreachable.validate()
            storageNotReady != null -> storageNotReady.validate()
            compactionUnavailable != null -> compactionUnavailable.validate()
            documentTextLimitExceeded != null -> documentTextLimitExceeded.validate()
            workspaceHumanReviewDisabled != null -> workspaceHumanReviewDisabled.validate()
            storageQuotaExceeded != null -> storageQuotaExceeded.validate()
            fileNotDownloadable != null -> fileNotDownloadable.validate()
            fileExpired != null -> fileExpired.validate()
            cmekContextUnavailable != null -> cmekContextUnavailable.validate()
            orgApiKeyLimitExceeded != null -> orgApiKeyLimitExceeded.validate()
            workspaceApiKeyLimitExceeded != null -> workspaceApiKeyLimitExceeded.validate()
            apiKeyRequesterUnconfirmed != null -> apiKeyRequesterUnconfirmed.validate()
            sandboxEgressRestricted != null -> sandboxEgressRestricted.validate()
            userProfileNotFound != null -> userProfileNotFound.validate()
            externalKeyInWorkspacePolicy != null -> externalKeyInWorkspacePolicy.validate()
            alreadyMember != null -> alreadyMember.validate()
            cannotInviteEmailsWithUnverifiedDomains != null ->
                cannotInviteEmailsWithUnverifiedDomains.validate()
            emailDomainNotAllowed != null -> emailDomainNotAllowed.validate()
            inviteAlreadyExists != null -> inviteAlreadyExists.validate()
            orgMemberLimitExceeded != null -> orgMemberLimitExceeded.validate()
            rbacGroupGrantsOwnerAccess != null -> rbacGroupGrantsOwnerAccess.validate()
            rbacGroupOwnerAccessUnconfirmed != null -> rbacGroupOwnerAccessUnconfirmed.validate()
            cannotRemoveLastMember != null -> cannotRemoveLastMember.validate()
            concurrentMembershipChange != null -> concurrentMembershipChange.validate()
            externalKeyValidationFailed != null -> externalKeyValidationFailed.validate()
            externalKeyValidationTimedOut != null -> externalKeyValidationTimedOut.validate()
            keyProfileMismatch != null -> keyProfileMismatch.validate()
            workspacePolicyViolation != null -> workspacePolicyViolation.validate()
            externalKeyChanged != null -> externalKeyChanged.validate()
            workspaceCreatedIncomplete != null -> workspaceCreatedIncomplete.validate()
            baaConfirmationRequired != null -> baaConfirmationRequired.validate()
            storageProfileMismatch != null -> storageProfileMismatch.validate()
            userProfileCleared != null -> userProfileCleared.validate()
            changeOutcomeUnknown != null -> changeOutcomeUnknown.validate()
            storageAttachedDuringArchive != null -> storageAttachedDuringArchive.validate()
            workspaceMemberLimitExceeded != null -> workspaceMemberLimitExceeded.validate()
            complianceApiInUse != null -> complianceApiInUse.validate()
            organizationTypeNotSupported != null -> organizationTypeNotSupported.validate()
            parentOrganizationRequired != null -> parentOrganizationRequired.validate()
            rbacRoleNotFound != null -> rbacRoleNotFound.validate()
            unsupportedCharset != null -> unsupportedCharset.validate()
            pluginNameTaken != null -> pluginNameTaken.validate()
            skillNameTaken != null -> skillNameTaken.validate()
            registrationPending != null -> registrationPending.validate()
            scanFailed != null -> scanFailed.validate()
            scanPending != null -> scanPending.validate()
            mcpServerNameInvalid != null -> mcpServerNameInvalid.validate()
            resumptionRequestChanged != null -> resumptionRequestChanged.validate()
            resumptionTokenInvalid != null -> resumptionTokenInvalid.validate()
            resumptionTokenRequired != null -> resumptionTokenRequired.validate()
            resumptionTokenUnusable != null -> resumptionTokenUnusable.validate()
            organizationMcpServersDisabled != null -> organizationMcpServersDisabled.validate()
            resumptionTokenCheckUnavailable != null -> resumptionTokenCheckUnavailable.validate()
            environmentCreateDisabled != null -> environmentCreateDisabled.validate()
            environmentArchived != null -> environmentArchived.validate()
            invalidConfigTypeChange != null -> invalidConfigTypeChange.validate()
            environmentUpdateDisabled != null -> environmentUpdateDisabled.validate()
            heartbeatPreconditionFailed != null -> heartbeatPreconditionFailed.validate()
            invalidMetadata != null -> invalidMetadata.validate()
            authorizationCheckUnavailable != null -> authorizationCheckUnavailable.validate()
            eligibilityListNotFound != null -> eligibilityListNotFound.validate()
            eligibilityListFileRetired != null -> eligibilityListFileRetired.validate()
            grantRequired != null -> grantRequired.validate()
            organizationNotEligible != null -> organizationNotEligible.validate()
            providerNotAllowed != null -> providerNotAllowed.validate()
            unsupportedRegion != null -> unsupportedRegion.validate()
            storageAlreadyRegistered != null -> storageAlreadyRegistered.validate()
            invalidStorageArn != null -> invalidStorageArn.validate()
            externalStorageInUse != null -> externalStorageInUse.validate()
            externalStorageInWorkspacePolicy != null -> externalStorageInWorkspacePolicy.validate()
            storageVerificationFailed != null -> storageVerificationFailed.validate()
            externalKeyNotFound != null -> externalKeyNotFound.validate()
            externalKeyProviderMismatch != null -> externalKeyProviderMismatch.validate()
            gcpProjectNotVerified != null -> gcpProjectNotVerified.validate()
            regionNotSupported != null -> regionNotSupported.validate()
            storageNotApproved != null -> storageNotApproved.validate()
            gcpProjectControlledByAnotherOrganization != null ->
                gcpProjectControlledByAnotherOrganization.validate()
            storageInUse != null -> storageInUse.validate()
            cannotSignOutPrimaryOwner != null -> cannotSignOutPrimaryOwner.validate()
            cannotSignOutSelf != null -> cannotSignOutSelf.validate()
            organizationNotEnrolledInBeta != null -> organizationNotEnrolledInBeta.validate()
            cannotSignOutManagedMember != null -> cannotSignOutManagedMember.validate()
            cannotSignOutMembershipAdmin != null -> cannotSignOutMembershipAdmin.validate()
            cannotSignOutOwner != null -> cannotSignOutOwner.validate()
            cannotSignOutPrivilegedMember != null -> cannotSignOutPrivilegedMember.validate()
            approvalRequired != null -> approvalRequired.validate()
            externalStorageNotAvailable != null -> externalStorageNotAvailable.validate()
            humanReviewNotAvailable != null -> humanReviewNotAvailable.validate()
            humanReviewOnWithExternalStorage != null -> humanReviewOnWithExternalStorage.validate()
            storageCapacityReached != null -> storageCapacityReached.validate()
            storageNotAttachable != null -> storageNotAttachable.validate()
            transcriptsStorageRequired != null -> transcriptsStorageRequired.validate()
            storageAttachLimitReached != null -> storageAttachLimitReached.validate()
            storageProfileStillRequired != null -> storageProfileStillRequired.validate()
            storageChangedConcurrently != null -> storageChangedConcurrently.validate()
            workspaceChangedConcurrently != null -> workspaceChangedConcurrently.validate()
            ipNotInAllowedRange != null -> ipNotInAllowedRange.validate()
            ipAllowlistCannotRemoveLastRange != null -> ipAllowlistCannotRemoveLastRange.validate()
            ipAllowlistDuplicateRange != null -> ipAllowlistDuplicateRange.validate()
            ipAllowlistRangeTooBroad != null -> ipAllowlistRangeTooBroad.validate()
            ipAllowlistTooManyChanges != null -> ipAllowlistTooManyChanges.validate()
            ipAllowlistTooManyRanges != null -> ipAllowlistTooManyRanges.validate()
            ipAllowlistWouldLockOut != null -> ipAllowlistWouldLockOut.validate()
            ipAllowlistChangesDisabled != null -> ipAllowlistChangesDisabled.validate()
            ipAllowlistBusy != null -> ipAllowlistBusy.validate()
            ipAllowlistVersionMismatch != null -> ipAllowlistVersionMismatch.validate()
            reportPageTooLarge != null -> reportPageTooLarge.validate()
            tooManyReportGroups != null -> tooManyReportGroups.validate()
            spendLimitsAdminApiWritesNotEnabled != null ->
                spendLimitsAdminApiWritesNotEnabled.validate()
            tooManyConnectors != null -> tooManyConnectors.validate()
            tooManyConnectorRequests != null -> tooManyConnectorRequests.validate()
            connectorPreviouslyRemoved != null -> connectorPreviouslyRemoved.validate()
            connectorRequestDenied != null -> connectorRequestDenied.validate()
            connectorRequiresSetup != null -> connectorRequiresSetup.validate()
            connectorUnavailable != null -> connectorUnavailable.validate()
            legalAttestationRequired != null -> legalAttestationRequired.validate()
            blockNotRemoved != null -> blockNotRemoved.validate()
            connectorRequestApproved != null -> connectorRequestApproved.validate()
            blockNotRecorded != null -> blockNotRecorded.validate()
            tagKeyNotList != null -> tagKeyNotList.validate()
            invalidTagValue != null -> invalidTagValue.validate()
            tagKeyArchived != null -> tagKeyArchived.validate()
            tooManyListedTagValues != null -> tooManyListedTagValues.validate()
            tagValueArchived != null -> tagValueArchived.validate()
            tagValueNotOnList != null -> tagValueNotOnList.validate()
            tooManyUnlistedTagValues != null -> tooManyUnlistedTagValues.validate()
            unknownTagKey != null -> unknownTagKey.validate()
            requestBodyTimeout != null -> requestBodyTimeout.validate()
            settingsDocumentLimitExceeded != null -> settingsDocumentLimitExceeded.validate()
            settingsHistoryLimitExceeded != null -> settingsHistoryLimitExceeded.validate()
            cmekFeatureUnsupported != null -> cmekFeatureUnsupported.validate()
            rbacGroupManagedSettingsNotFound != null -> rbacGroupManagedSettingsNotFound.validate()
            rbacGroupOrderLimitExceeded != null -> rbacGroupOrderLimitExceeded.validate()
            rbacGroupNotFound != null -> rbacGroupNotFound.validate()
            slackChannelSetUpSettingsRefused != null -> slackChannelSetUpSettingsRefused.validate()
            apiKeyScopeMissing != null -> apiKeyScopeMissing.validate()
            claudeTagWritesNotEnabled != null -> claudeTagWritesNotEnabled.validate()
            complianceConfigurationRestricted != null ->
                complianceConfigurationRestricted.validate()
            organizationLevelScopedApiKeyRequired != null ->
                organizationLevelScopedApiKeyRequired.validate()
            environmentNotFound != null -> environmentNotFound.validate()
            slackChannelSetUpEnvironmentNotFound != null ->
                slackChannelSetUpEnvironmentNotFound.validate()
            slackChannelSetUpSettingsConflict != null ->
                slackChannelSetUpSettingsConflict.validate()
            bundleLimitExceeded != null -> bundleLimitExceeded.validate()
            cmekNotRuledOut != null -> cmekNotRuledOut.validate()
            cmekOperationUnsupported != null -> cmekOperationUnsupported.validate()
            remoteSessionsNotEnabled != null -> remoteSessionsNotEnabled.validate()
            bundleAttachmentNotSupported != null -> bundleAttachmentNotSupported.validate()
            bundleOnCall != null -> bundleOnCall.validate()
            pluginLimitExceeded != null -> pluginLimitExceeded.validate()
            pluginNotAvailable != null -> pluginNotAvailable.validate()
            repositoryLimitExceeded != null -> repositoryLimitExceeded.validate()
            repositoryNotAvailable != null -> repositoryNotAvailable.validate()
            repositoryReadOnly != null -> repositoryReadOnly.validate()
            repositoryRenamed != null -> repositoryRenamed.validate()
            repositoryWritable != null -> repositoryWritable.validate()
            credentialAuthRequired != null -> credentialAuthRequired.validate()
            credentialHostNotAllowed != null -> credentialHostNotAllowed.validate()
            credentialHostRestricted != null -> credentialHostRestricted.validate()
            credentialLimitExceeded != null -> credentialLimitExceeded.validate()
            credentialAlreadyExists != null -> credentialAlreadyExists.validate()
            credentialHostInUse != null -> credentialHostInUse.validate()
            credentialReadOnly != null -> credentialReadOnly.validate()
            claudeTagCredentialsNotEnabled != null -> claudeTagCredentialsNotEnabled.validate()
            domainLimitExceeded != null -> domainLimitExceeded.validate()
            domainAlreadyExists != null -> domainAlreadyExists.validate()
            domainReadOnly != null -> domainReadOnly.validate()
            else -> throw AnthropicInvalidDataException("Unknown ErrorDetails: $_json")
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
            availableToolsLimitExceeded != null -> availableToolsLimitExceeded.validity()
            claudeCodeKeyCreatorNotMember != null -> claudeCodeKeyCreatorNotMember.validity()
            claudeCodeVersionTooOld != null -> claudeCodeVersionTooOld.validity()
            cmekKeyDisabled != null -> cmekKeyDisabled.validity()
            cmekKeyNetworkBlocked != null -> cmekKeyNetworkBlocked.validity()
            cmekNotApproved != null -> cmekNotApproved.validity()
            compactionBlockAmbiguous != null -> compactionBlockAmbiguous.validity()
            compactionBlockMisplaced != null -> compactionBlockMisplaced.validity()
            compactionContentMismatch != null -> compactionContentMismatch.validity()
            compactionIncompleteTurn != null -> compactionIncompleteTurn.validity()
            compactionNothingToSummarize != null -> compactionNothingToSummarize.validity()
            compactionSignatureInvalid != null -> compactionSignatureInvalid.validity()
            compactionTooManyToolReferences != null -> compactionTooManyToolReferences.validity()
            compactionToolChangesMismatch != null -> compactionToolChangesMismatch.validity()
            imageDimensionsTooLarge != null -> imageDimensionsTooLarge.validity()
            inferenceGeoRequired != null -> inferenceGeoRequired.validity()
            mediaDownloadFailed != null -> mediaDownloadFailed.validity()
            mediaProcessingFailed != null -> mediaProcessingFailed.validity()
            organizationOnHold != null -> organizationOnHold.validity()
            organizationUrlFetchDisabled != null -> organizationUrlFetchDisabled.validity()
            requestBodyEncodingInvalid != null -> requestBodyEncodingInvalid.validity()
            requestBodyEncodingUnsupported != null -> requestBodyEncodingUnsupported.validity()
            requestJsonValuesLimitExceeded != null -> requestJsonValuesLimitExceeded.validity()
            threadAlreadyContinued != null -> threadAlreadyContinued.validity()
            threadContinueInFlight != null -> threadContinueInFlight.validity()
            threadFingerprintMismatch != null -> threadFingerprintMismatch.validity()
            threadUnsupportedRequest != null -> threadUnsupportedRequest.validity()
            toolNameConflict != null -> toolNameConflict.validity()
            toolReferenceUnresolved != null -> toolReferenceUnresolved.validity()
            userProfileRequired != null -> userProfileRequired.validity()
            linkedOrganizationBillingUnavailable != null ->
                linkedOrganizationBillingUnavailable.validity()
            linkedOrganizationSpendLimitReached != null ->
                linkedOrganizationSpendLimitReached.validity()
            linkedBillingRequired != null -> linkedBillingRequired.validity()
            organizationMediaUrlsDisabled != null -> organizationMediaUrlsDisabled.validity()
            userProfileBillingNotAuthorized != null -> userProfileBillingNotAuthorized.validity()
            userProfileNotBillable != null -> userProfileNotBillable.validity()
            threadNotFound != null -> threadNotFound.validity()
            skillReadBlockedUndecryptable != null -> skillReadBlockedUndecryptable.validity()
            requestBodyTooLargeAfterDecoding != null -> requestBodyTooLargeAfterDecoding.validity()
            contractSpendLimitReached != null -> contractSpendLimitReached.validity()
            enforcedSpendLimitReached != null -> enforcedSpendLimitReached.validity()
            rampLimitExceeded != null -> rampLimitExceeded.validity()
            schemaCompilationRateLimitExceeded != null ->
                schemaCompilationRateLimitExceeded.validity()
            cmekKeyUnreachable != null -> cmekKeyUnreachable.validity()
            storageNotReady != null -> storageNotReady.validity()
            compactionUnavailable != null -> compactionUnavailable.validity()
            documentTextLimitExceeded != null -> documentTextLimitExceeded.validity()
            workspaceHumanReviewDisabled != null -> workspaceHumanReviewDisabled.validity()
            storageQuotaExceeded != null -> storageQuotaExceeded.validity()
            fileNotDownloadable != null -> fileNotDownloadable.validity()
            fileExpired != null -> fileExpired.validity()
            cmekContextUnavailable != null -> cmekContextUnavailable.validity()
            orgApiKeyLimitExceeded != null -> orgApiKeyLimitExceeded.validity()
            workspaceApiKeyLimitExceeded != null -> workspaceApiKeyLimitExceeded.validity()
            apiKeyRequesterUnconfirmed != null -> apiKeyRequesterUnconfirmed.validity()
            sandboxEgressRestricted != null -> sandboxEgressRestricted.validity()
            userProfileNotFound != null -> userProfileNotFound.validity()
            externalKeyInWorkspacePolicy != null -> externalKeyInWorkspacePolicy.validity()
            alreadyMember != null -> alreadyMember.validity()
            cannotInviteEmailsWithUnverifiedDomains != null ->
                cannotInviteEmailsWithUnverifiedDomains.validity()
            emailDomainNotAllowed != null -> emailDomainNotAllowed.validity()
            inviteAlreadyExists != null -> inviteAlreadyExists.validity()
            orgMemberLimitExceeded != null -> orgMemberLimitExceeded.validity()
            rbacGroupGrantsOwnerAccess != null -> rbacGroupGrantsOwnerAccess.validity()
            rbacGroupOwnerAccessUnconfirmed != null -> rbacGroupOwnerAccessUnconfirmed.validity()
            cannotRemoveLastMember != null -> cannotRemoveLastMember.validity()
            concurrentMembershipChange != null -> concurrentMembershipChange.validity()
            externalKeyValidationFailed != null -> externalKeyValidationFailed.validity()
            externalKeyValidationTimedOut != null -> externalKeyValidationTimedOut.validity()
            keyProfileMismatch != null -> keyProfileMismatch.validity()
            workspacePolicyViolation != null -> workspacePolicyViolation.validity()
            externalKeyChanged != null -> externalKeyChanged.validity()
            workspaceCreatedIncomplete != null -> workspaceCreatedIncomplete.validity()
            baaConfirmationRequired != null -> baaConfirmationRequired.validity()
            storageProfileMismatch != null -> storageProfileMismatch.validity()
            userProfileCleared != null -> userProfileCleared.validity()
            changeOutcomeUnknown != null -> changeOutcomeUnknown.validity()
            storageAttachedDuringArchive != null -> storageAttachedDuringArchive.validity()
            workspaceMemberLimitExceeded != null -> workspaceMemberLimitExceeded.validity()
            complianceApiInUse != null -> complianceApiInUse.validity()
            organizationTypeNotSupported != null -> organizationTypeNotSupported.validity()
            parentOrganizationRequired != null -> parentOrganizationRequired.validity()
            rbacRoleNotFound != null -> rbacRoleNotFound.validity()
            unsupportedCharset != null -> unsupportedCharset.validity()
            pluginNameTaken != null -> pluginNameTaken.validity()
            skillNameTaken != null -> skillNameTaken.validity()
            registrationPending != null -> registrationPending.validity()
            scanFailed != null -> scanFailed.validity()
            scanPending != null -> scanPending.validity()
            mcpServerNameInvalid != null -> mcpServerNameInvalid.validity()
            resumptionRequestChanged != null -> resumptionRequestChanged.validity()
            resumptionTokenInvalid != null -> resumptionTokenInvalid.validity()
            resumptionTokenRequired != null -> resumptionTokenRequired.validity()
            resumptionTokenUnusable != null -> resumptionTokenUnusable.validity()
            organizationMcpServersDisabled != null -> organizationMcpServersDisabled.validity()
            resumptionTokenCheckUnavailable != null -> resumptionTokenCheckUnavailable.validity()
            environmentCreateDisabled != null -> environmentCreateDisabled.validity()
            environmentArchived != null -> environmentArchived.validity()
            invalidConfigTypeChange != null -> invalidConfigTypeChange.validity()
            environmentUpdateDisabled != null -> environmentUpdateDisabled.validity()
            heartbeatPreconditionFailed != null -> heartbeatPreconditionFailed.validity()
            invalidMetadata != null -> invalidMetadata.validity()
            authorizationCheckUnavailable != null -> authorizationCheckUnavailable.validity()
            eligibilityListNotFound != null -> eligibilityListNotFound.validity()
            eligibilityListFileRetired != null -> eligibilityListFileRetired.validity()
            grantRequired != null -> grantRequired.validity()
            organizationNotEligible != null -> organizationNotEligible.validity()
            providerNotAllowed != null -> providerNotAllowed.validity()
            unsupportedRegion != null -> unsupportedRegion.validity()
            storageAlreadyRegistered != null -> storageAlreadyRegistered.validity()
            invalidStorageArn != null -> invalidStorageArn.validity()
            externalStorageInUse != null -> externalStorageInUse.validity()
            externalStorageInWorkspacePolicy != null -> externalStorageInWorkspacePolicy.validity()
            storageVerificationFailed != null -> storageVerificationFailed.validity()
            externalKeyNotFound != null -> externalKeyNotFound.validity()
            externalKeyProviderMismatch != null -> externalKeyProviderMismatch.validity()
            gcpProjectNotVerified != null -> gcpProjectNotVerified.validity()
            regionNotSupported != null -> regionNotSupported.validity()
            storageNotApproved != null -> storageNotApproved.validity()
            gcpProjectControlledByAnotherOrganization != null ->
                gcpProjectControlledByAnotherOrganization.validity()
            storageInUse != null -> storageInUse.validity()
            cannotSignOutPrimaryOwner != null -> cannotSignOutPrimaryOwner.validity()
            cannotSignOutSelf != null -> cannotSignOutSelf.validity()
            organizationNotEnrolledInBeta != null -> organizationNotEnrolledInBeta.validity()
            cannotSignOutManagedMember != null -> cannotSignOutManagedMember.validity()
            cannotSignOutMembershipAdmin != null -> cannotSignOutMembershipAdmin.validity()
            cannotSignOutOwner != null -> cannotSignOutOwner.validity()
            cannotSignOutPrivilegedMember != null -> cannotSignOutPrivilegedMember.validity()
            approvalRequired != null -> approvalRequired.validity()
            externalStorageNotAvailable != null -> externalStorageNotAvailable.validity()
            humanReviewNotAvailable != null -> humanReviewNotAvailable.validity()
            humanReviewOnWithExternalStorage != null -> humanReviewOnWithExternalStorage.validity()
            storageCapacityReached != null -> storageCapacityReached.validity()
            storageNotAttachable != null -> storageNotAttachable.validity()
            transcriptsStorageRequired != null -> transcriptsStorageRequired.validity()
            storageAttachLimitReached != null -> storageAttachLimitReached.validity()
            storageProfileStillRequired != null -> storageProfileStillRequired.validity()
            storageChangedConcurrently != null -> storageChangedConcurrently.validity()
            workspaceChangedConcurrently != null -> workspaceChangedConcurrently.validity()
            ipNotInAllowedRange != null -> ipNotInAllowedRange.validity()
            ipAllowlistCannotRemoveLastRange != null -> ipAllowlistCannotRemoveLastRange.validity()
            ipAllowlistDuplicateRange != null -> ipAllowlistDuplicateRange.validity()
            ipAllowlistRangeTooBroad != null -> ipAllowlistRangeTooBroad.validity()
            ipAllowlistTooManyChanges != null -> ipAllowlistTooManyChanges.validity()
            ipAllowlistTooManyRanges != null -> ipAllowlistTooManyRanges.validity()
            ipAllowlistWouldLockOut != null -> ipAllowlistWouldLockOut.validity()
            ipAllowlistChangesDisabled != null -> ipAllowlistChangesDisabled.validity()
            ipAllowlistBusy != null -> ipAllowlistBusy.validity()
            ipAllowlistVersionMismatch != null -> ipAllowlistVersionMismatch.validity()
            reportPageTooLarge != null -> reportPageTooLarge.validity()
            tooManyReportGroups != null -> tooManyReportGroups.validity()
            spendLimitsAdminApiWritesNotEnabled != null ->
                spendLimitsAdminApiWritesNotEnabled.validity()
            tooManyConnectors != null -> tooManyConnectors.validity()
            tooManyConnectorRequests != null -> tooManyConnectorRequests.validity()
            connectorPreviouslyRemoved != null -> connectorPreviouslyRemoved.validity()
            connectorRequestDenied != null -> connectorRequestDenied.validity()
            connectorRequiresSetup != null -> connectorRequiresSetup.validity()
            connectorUnavailable != null -> connectorUnavailable.validity()
            legalAttestationRequired != null -> legalAttestationRequired.validity()
            blockNotRemoved != null -> blockNotRemoved.validity()
            connectorRequestApproved != null -> connectorRequestApproved.validity()
            blockNotRecorded != null -> blockNotRecorded.validity()
            tagKeyNotList != null -> tagKeyNotList.validity()
            invalidTagValue != null -> invalidTagValue.validity()
            tagKeyArchived != null -> tagKeyArchived.validity()
            tooManyListedTagValues != null -> tooManyListedTagValues.validity()
            tagValueArchived != null -> tagValueArchived.validity()
            tagValueNotOnList != null -> tagValueNotOnList.validity()
            tooManyUnlistedTagValues != null -> tooManyUnlistedTagValues.validity()
            unknownTagKey != null -> unknownTagKey.validity()
            requestBodyTimeout != null -> requestBodyTimeout.validity()
            settingsDocumentLimitExceeded != null -> settingsDocumentLimitExceeded.validity()
            settingsHistoryLimitExceeded != null -> settingsHistoryLimitExceeded.validity()
            cmekFeatureUnsupported != null -> cmekFeatureUnsupported.validity()
            rbacGroupManagedSettingsNotFound != null -> rbacGroupManagedSettingsNotFound.validity()
            rbacGroupOrderLimitExceeded != null -> rbacGroupOrderLimitExceeded.validity()
            rbacGroupNotFound != null -> rbacGroupNotFound.validity()
            slackChannelSetUpSettingsRefused != null -> slackChannelSetUpSettingsRefused.validity()
            apiKeyScopeMissing != null -> apiKeyScopeMissing.validity()
            claudeTagWritesNotEnabled != null -> claudeTagWritesNotEnabled.validity()
            complianceConfigurationRestricted != null ->
                complianceConfigurationRestricted.validity()
            organizationLevelScopedApiKeyRequired != null ->
                organizationLevelScopedApiKeyRequired.validity()
            environmentNotFound != null -> environmentNotFound.validity()
            slackChannelSetUpEnvironmentNotFound != null ->
                slackChannelSetUpEnvironmentNotFound.validity()
            slackChannelSetUpSettingsConflict != null ->
                slackChannelSetUpSettingsConflict.validity()
            bundleLimitExceeded != null -> bundleLimitExceeded.validity()
            cmekNotRuledOut != null -> cmekNotRuledOut.validity()
            cmekOperationUnsupported != null -> cmekOperationUnsupported.validity()
            remoteSessionsNotEnabled != null -> remoteSessionsNotEnabled.validity()
            bundleAttachmentNotSupported != null -> bundleAttachmentNotSupported.validity()
            bundleOnCall != null -> bundleOnCall.validity()
            pluginLimitExceeded != null -> pluginLimitExceeded.validity()
            pluginNotAvailable != null -> pluginNotAvailable.validity()
            repositoryLimitExceeded != null -> repositoryLimitExceeded.validity()
            repositoryNotAvailable != null -> repositoryNotAvailable.validity()
            repositoryReadOnly != null -> repositoryReadOnly.validity()
            repositoryRenamed != null -> repositoryRenamed.validity()
            repositoryWritable != null -> repositoryWritable.validity()
            credentialAuthRequired != null -> credentialAuthRequired.validity()
            credentialHostNotAllowed != null -> credentialHostNotAllowed.validity()
            credentialHostRestricted != null -> credentialHostRestricted.validity()
            credentialLimitExceeded != null -> credentialLimitExceeded.validity()
            credentialAlreadyExists != null -> credentialAlreadyExists.validity()
            credentialHostInUse != null -> credentialHostInUse.validity()
            credentialReadOnly != null -> credentialReadOnly.validity()
            claudeTagCredentialsNotEnabled != null -> claudeTagCredentialsNotEnabled.validity()
            domainLimitExceeded != null -> domainLimitExceeded.validity()
            domainAlreadyExists != null -> domainAlreadyExists.validity()
            domainReadOnly != null -> domainReadOnly.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ErrorDetails &&
            availableToolsLimitExceeded == other.availableToolsLimitExceeded &&
            claudeCodeKeyCreatorNotMember == other.claudeCodeKeyCreatorNotMember &&
            claudeCodeVersionTooOld == other.claudeCodeVersionTooOld &&
            cmekKeyDisabled == other.cmekKeyDisabled &&
            cmekKeyNetworkBlocked == other.cmekKeyNetworkBlocked &&
            cmekNotApproved == other.cmekNotApproved &&
            compactionBlockAmbiguous == other.compactionBlockAmbiguous &&
            compactionBlockMisplaced == other.compactionBlockMisplaced &&
            compactionContentMismatch == other.compactionContentMismatch &&
            compactionIncompleteTurn == other.compactionIncompleteTurn &&
            compactionNothingToSummarize == other.compactionNothingToSummarize &&
            compactionSignatureInvalid == other.compactionSignatureInvalid &&
            compactionTooManyToolReferences == other.compactionTooManyToolReferences &&
            compactionToolChangesMismatch == other.compactionToolChangesMismatch &&
            imageDimensionsTooLarge == other.imageDimensionsTooLarge &&
            inferenceGeoRequired == other.inferenceGeoRequired &&
            mediaDownloadFailed == other.mediaDownloadFailed &&
            mediaProcessingFailed == other.mediaProcessingFailed &&
            organizationOnHold == other.organizationOnHold &&
            organizationUrlFetchDisabled == other.organizationUrlFetchDisabled &&
            requestBodyEncodingInvalid == other.requestBodyEncodingInvalid &&
            requestBodyEncodingUnsupported == other.requestBodyEncodingUnsupported &&
            requestJsonValuesLimitExceeded == other.requestJsonValuesLimitExceeded &&
            threadAlreadyContinued == other.threadAlreadyContinued &&
            threadContinueInFlight == other.threadContinueInFlight &&
            threadFingerprintMismatch == other.threadFingerprintMismatch &&
            threadUnsupportedRequest == other.threadUnsupportedRequest &&
            toolNameConflict == other.toolNameConflict &&
            toolReferenceUnresolved == other.toolReferenceUnresolved &&
            userProfileRequired == other.userProfileRequired &&
            linkedOrganizationBillingUnavailable == other.linkedOrganizationBillingUnavailable &&
            linkedOrganizationSpendLimitReached == other.linkedOrganizationSpendLimitReached &&
            linkedBillingRequired == other.linkedBillingRequired &&
            organizationMediaUrlsDisabled == other.organizationMediaUrlsDisabled &&
            userProfileBillingNotAuthorized == other.userProfileBillingNotAuthorized &&
            userProfileNotBillable == other.userProfileNotBillable &&
            threadNotFound == other.threadNotFound &&
            skillReadBlockedUndecryptable == other.skillReadBlockedUndecryptable &&
            requestBodyTooLargeAfterDecoding == other.requestBodyTooLargeAfterDecoding &&
            contractSpendLimitReached == other.contractSpendLimitReached &&
            enforcedSpendLimitReached == other.enforcedSpendLimitReached &&
            rampLimitExceeded == other.rampLimitExceeded &&
            schemaCompilationRateLimitExceeded == other.schemaCompilationRateLimitExceeded &&
            cmekKeyUnreachable == other.cmekKeyUnreachable &&
            storageNotReady == other.storageNotReady &&
            compactionUnavailable == other.compactionUnavailable &&
            documentTextLimitExceeded == other.documentTextLimitExceeded &&
            workspaceHumanReviewDisabled == other.workspaceHumanReviewDisabled &&
            storageQuotaExceeded == other.storageQuotaExceeded &&
            fileNotDownloadable == other.fileNotDownloadable &&
            fileExpired == other.fileExpired &&
            cmekContextUnavailable == other.cmekContextUnavailable &&
            orgApiKeyLimitExceeded == other.orgApiKeyLimitExceeded &&
            workspaceApiKeyLimitExceeded == other.workspaceApiKeyLimitExceeded &&
            apiKeyRequesterUnconfirmed == other.apiKeyRequesterUnconfirmed &&
            sandboxEgressRestricted == other.sandboxEgressRestricted &&
            userProfileNotFound == other.userProfileNotFound &&
            externalKeyInWorkspacePolicy == other.externalKeyInWorkspacePolicy &&
            alreadyMember == other.alreadyMember &&
            cannotInviteEmailsWithUnverifiedDomains ==
                other.cannotInviteEmailsWithUnverifiedDomains &&
            emailDomainNotAllowed == other.emailDomainNotAllowed &&
            inviteAlreadyExists == other.inviteAlreadyExists &&
            orgMemberLimitExceeded == other.orgMemberLimitExceeded &&
            rbacGroupGrantsOwnerAccess == other.rbacGroupGrantsOwnerAccess &&
            rbacGroupOwnerAccessUnconfirmed == other.rbacGroupOwnerAccessUnconfirmed &&
            cannotRemoveLastMember == other.cannotRemoveLastMember &&
            concurrentMembershipChange == other.concurrentMembershipChange &&
            externalKeyValidationFailed == other.externalKeyValidationFailed &&
            externalKeyValidationTimedOut == other.externalKeyValidationTimedOut &&
            keyProfileMismatch == other.keyProfileMismatch &&
            workspacePolicyViolation == other.workspacePolicyViolation &&
            externalKeyChanged == other.externalKeyChanged &&
            workspaceCreatedIncomplete == other.workspaceCreatedIncomplete &&
            baaConfirmationRequired == other.baaConfirmationRequired &&
            storageProfileMismatch == other.storageProfileMismatch &&
            userProfileCleared == other.userProfileCleared &&
            changeOutcomeUnknown == other.changeOutcomeUnknown &&
            storageAttachedDuringArchive == other.storageAttachedDuringArchive &&
            workspaceMemberLimitExceeded == other.workspaceMemberLimitExceeded &&
            complianceApiInUse == other.complianceApiInUse &&
            organizationTypeNotSupported == other.organizationTypeNotSupported &&
            parentOrganizationRequired == other.parentOrganizationRequired &&
            rbacRoleNotFound == other.rbacRoleNotFound &&
            unsupportedCharset == other.unsupportedCharset &&
            pluginNameTaken == other.pluginNameTaken &&
            skillNameTaken == other.skillNameTaken &&
            registrationPending == other.registrationPending &&
            scanFailed == other.scanFailed &&
            scanPending == other.scanPending &&
            mcpServerNameInvalid == other.mcpServerNameInvalid &&
            resumptionRequestChanged == other.resumptionRequestChanged &&
            resumptionTokenInvalid == other.resumptionTokenInvalid &&
            resumptionTokenRequired == other.resumptionTokenRequired &&
            resumptionTokenUnusable == other.resumptionTokenUnusable &&
            organizationMcpServersDisabled == other.organizationMcpServersDisabled &&
            resumptionTokenCheckUnavailable == other.resumptionTokenCheckUnavailable &&
            environmentCreateDisabled == other.environmentCreateDisabled &&
            environmentArchived == other.environmentArchived &&
            invalidConfigTypeChange == other.invalidConfigTypeChange &&
            environmentUpdateDisabled == other.environmentUpdateDisabled &&
            heartbeatPreconditionFailed == other.heartbeatPreconditionFailed &&
            invalidMetadata == other.invalidMetadata &&
            authorizationCheckUnavailable == other.authorizationCheckUnavailable &&
            eligibilityListNotFound == other.eligibilityListNotFound &&
            eligibilityListFileRetired == other.eligibilityListFileRetired &&
            grantRequired == other.grantRequired &&
            organizationNotEligible == other.organizationNotEligible &&
            providerNotAllowed == other.providerNotAllowed &&
            unsupportedRegion == other.unsupportedRegion &&
            storageAlreadyRegistered == other.storageAlreadyRegistered &&
            invalidStorageArn == other.invalidStorageArn &&
            externalStorageInUse == other.externalStorageInUse &&
            externalStorageInWorkspacePolicy == other.externalStorageInWorkspacePolicy &&
            storageVerificationFailed == other.storageVerificationFailed &&
            externalKeyNotFound == other.externalKeyNotFound &&
            externalKeyProviderMismatch == other.externalKeyProviderMismatch &&
            gcpProjectNotVerified == other.gcpProjectNotVerified &&
            regionNotSupported == other.regionNotSupported &&
            storageNotApproved == other.storageNotApproved &&
            gcpProjectControlledByAnotherOrganization ==
                other.gcpProjectControlledByAnotherOrganization &&
            storageInUse == other.storageInUse &&
            cannotSignOutPrimaryOwner == other.cannotSignOutPrimaryOwner &&
            cannotSignOutSelf == other.cannotSignOutSelf &&
            organizationNotEnrolledInBeta == other.organizationNotEnrolledInBeta &&
            cannotSignOutManagedMember == other.cannotSignOutManagedMember &&
            cannotSignOutMembershipAdmin == other.cannotSignOutMembershipAdmin &&
            cannotSignOutOwner == other.cannotSignOutOwner &&
            cannotSignOutPrivilegedMember == other.cannotSignOutPrivilegedMember &&
            approvalRequired == other.approvalRequired &&
            externalStorageNotAvailable == other.externalStorageNotAvailable &&
            humanReviewNotAvailable == other.humanReviewNotAvailable &&
            humanReviewOnWithExternalStorage == other.humanReviewOnWithExternalStorage &&
            storageCapacityReached == other.storageCapacityReached &&
            storageNotAttachable == other.storageNotAttachable &&
            transcriptsStorageRequired == other.transcriptsStorageRequired &&
            storageAttachLimitReached == other.storageAttachLimitReached &&
            storageProfileStillRequired == other.storageProfileStillRequired &&
            storageChangedConcurrently == other.storageChangedConcurrently &&
            workspaceChangedConcurrently == other.workspaceChangedConcurrently &&
            ipNotInAllowedRange == other.ipNotInAllowedRange &&
            ipAllowlistCannotRemoveLastRange == other.ipAllowlistCannotRemoveLastRange &&
            ipAllowlistDuplicateRange == other.ipAllowlistDuplicateRange &&
            ipAllowlistRangeTooBroad == other.ipAllowlistRangeTooBroad &&
            ipAllowlistTooManyChanges == other.ipAllowlistTooManyChanges &&
            ipAllowlistTooManyRanges == other.ipAllowlistTooManyRanges &&
            ipAllowlistWouldLockOut == other.ipAllowlistWouldLockOut &&
            ipAllowlistChangesDisabled == other.ipAllowlistChangesDisabled &&
            ipAllowlistBusy == other.ipAllowlistBusy &&
            ipAllowlistVersionMismatch == other.ipAllowlistVersionMismatch &&
            reportPageTooLarge == other.reportPageTooLarge &&
            tooManyReportGroups == other.tooManyReportGroups &&
            spendLimitsAdminApiWritesNotEnabled == other.spendLimitsAdminApiWritesNotEnabled &&
            tooManyConnectors == other.tooManyConnectors &&
            tooManyConnectorRequests == other.tooManyConnectorRequests &&
            connectorPreviouslyRemoved == other.connectorPreviouslyRemoved &&
            connectorRequestDenied == other.connectorRequestDenied &&
            connectorRequiresSetup == other.connectorRequiresSetup &&
            connectorUnavailable == other.connectorUnavailable &&
            legalAttestationRequired == other.legalAttestationRequired &&
            blockNotRemoved == other.blockNotRemoved &&
            connectorRequestApproved == other.connectorRequestApproved &&
            blockNotRecorded == other.blockNotRecorded &&
            tagKeyNotList == other.tagKeyNotList &&
            invalidTagValue == other.invalidTagValue &&
            tagKeyArchived == other.tagKeyArchived &&
            tooManyListedTagValues == other.tooManyListedTagValues &&
            tagValueArchived == other.tagValueArchived &&
            tagValueNotOnList == other.tagValueNotOnList &&
            tooManyUnlistedTagValues == other.tooManyUnlistedTagValues &&
            unknownTagKey == other.unknownTagKey &&
            requestBodyTimeout == other.requestBodyTimeout &&
            settingsDocumentLimitExceeded == other.settingsDocumentLimitExceeded &&
            settingsHistoryLimitExceeded == other.settingsHistoryLimitExceeded &&
            cmekFeatureUnsupported == other.cmekFeatureUnsupported &&
            rbacGroupManagedSettingsNotFound == other.rbacGroupManagedSettingsNotFound &&
            rbacGroupOrderLimitExceeded == other.rbacGroupOrderLimitExceeded &&
            rbacGroupNotFound == other.rbacGroupNotFound &&
            slackChannelSetUpSettingsRefused == other.slackChannelSetUpSettingsRefused &&
            apiKeyScopeMissing == other.apiKeyScopeMissing &&
            claudeTagWritesNotEnabled == other.claudeTagWritesNotEnabled &&
            complianceConfigurationRestricted == other.complianceConfigurationRestricted &&
            organizationLevelScopedApiKeyRequired == other.organizationLevelScopedApiKeyRequired &&
            environmentNotFound == other.environmentNotFound &&
            slackChannelSetUpEnvironmentNotFound == other.slackChannelSetUpEnvironmentNotFound &&
            slackChannelSetUpSettingsConflict == other.slackChannelSetUpSettingsConflict &&
            bundleLimitExceeded == other.bundleLimitExceeded &&
            cmekNotRuledOut == other.cmekNotRuledOut &&
            cmekOperationUnsupported == other.cmekOperationUnsupported &&
            remoteSessionsNotEnabled == other.remoteSessionsNotEnabled &&
            bundleAttachmentNotSupported == other.bundleAttachmentNotSupported &&
            bundleOnCall == other.bundleOnCall &&
            pluginLimitExceeded == other.pluginLimitExceeded &&
            pluginNotAvailable == other.pluginNotAvailable &&
            repositoryLimitExceeded == other.repositoryLimitExceeded &&
            repositoryNotAvailable == other.repositoryNotAvailable &&
            repositoryReadOnly == other.repositoryReadOnly &&
            repositoryRenamed == other.repositoryRenamed &&
            repositoryWritable == other.repositoryWritable &&
            credentialAuthRequired == other.credentialAuthRequired &&
            credentialHostNotAllowed == other.credentialHostNotAllowed &&
            credentialHostRestricted == other.credentialHostRestricted &&
            credentialLimitExceeded == other.credentialLimitExceeded &&
            credentialAlreadyExists == other.credentialAlreadyExists &&
            credentialHostInUse == other.credentialHostInUse &&
            credentialReadOnly == other.credentialReadOnly &&
            claudeTagCredentialsNotEnabled == other.claudeTagCredentialsNotEnabled &&
            domainLimitExceeded == other.domainLimitExceeded &&
            domainAlreadyExists == other.domainAlreadyExists &&
            domainReadOnly == other.domainReadOnly
    }

    override fun hashCode(): Int =
        Objects.hash(
            availableToolsLimitExceeded,
            claudeCodeKeyCreatorNotMember,
            claudeCodeVersionTooOld,
            cmekKeyDisabled,
            cmekKeyNetworkBlocked,
            cmekNotApproved,
            compactionBlockAmbiguous,
            compactionBlockMisplaced,
            compactionContentMismatch,
            compactionIncompleteTurn,
            compactionNothingToSummarize,
            compactionSignatureInvalid,
            compactionTooManyToolReferences,
            compactionToolChangesMismatch,
            imageDimensionsTooLarge,
            inferenceGeoRequired,
            mediaDownloadFailed,
            mediaProcessingFailed,
            organizationOnHold,
            organizationUrlFetchDisabled,
            requestBodyEncodingInvalid,
            requestBodyEncodingUnsupported,
            requestJsonValuesLimitExceeded,
            threadAlreadyContinued,
            threadContinueInFlight,
            threadFingerprintMismatch,
            threadUnsupportedRequest,
            toolNameConflict,
            toolReferenceUnresolved,
            userProfileRequired,
            linkedOrganizationBillingUnavailable,
            linkedOrganizationSpendLimitReached,
            linkedBillingRequired,
            organizationMediaUrlsDisabled,
            userProfileBillingNotAuthorized,
            userProfileNotBillable,
            threadNotFound,
            skillReadBlockedUndecryptable,
            requestBodyTooLargeAfterDecoding,
            contractSpendLimitReached,
            enforcedSpendLimitReached,
            rampLimitExceeded,
            schemaCompilationRateLimitExceeded,
            cmekKeyUnreachable,
            storageNotReady,
            compactionUnavailable,
            documentTextLimitExceeded,
            workspaceHumanReviewDisabled,
            storageQuotaExceeded,
            fileNotDownloadable,
            fileExpired,
            cmekContextUnavailable,
            orgApiKeyLimitExceeded,
            workspaceApiKeyLimitExceeded,
            apiKeyRequesterUnconfirmed,
            sandboxEgressRestricted,
            userProfileNotFound,
            externalKeyInWorkspacePolicy,
            alreadyMember,
            cannotInviteEmailsWithUnverifiedDomains,
            emailDomainNotAllowed,
            inviteAlreadyExists,
            orgMemberLimitExceeded,
            rbacGroupGrantsOwnerAccess,
            rbacGroupOwnerAccessUnconfirmed,
            cannotRemoveLastMember,
            concurrentMembershipChange,
            externalKeyValidationFailed,
            externalKeyValidationTimedOut,
            keyProfileMismatch,
            workspacePolicyViolation,
            externalKeyChanged,
            workspaceCreatedIncomplete,
            baaConfirmationRequired,
            storageProfileMismatch,
            userProfileCleared,
            changeOutcomeUnknown,
            storageAttachedDuringArchive,
            workspaceMemberLimitExceeded,
            complianceApiInUse,
            organizationTypeNotSupported,
            parentOrganizationRequired,
            rbacRoleNotFound,
            unsupportedCharset,
            pluginNameTaken,
            skillNameTaken,
            registrationPending,
            scanFailed,
            scanPending,
            mcpServerNameInvalid,
            resumptionRequestChanged,
            resumptionTokenInvalid,
            resumptionTokenRequired,
            resumptionTokenUnusable,
            organizationMcpServersDisabled,
            resumptionTokenCheckUnavailable,
            environmentCreateDisabled,
            environmentArchived,
            invalidConfigTypeChange,
            environmentUpdateDisabled,
            heartbeatPreconditionFailed,
            invalidMetadata,
            authorizationCheckUnavailable,
            eligibilityListNotFound,
            eligibilityListFileRetired,
            grantRequired,
            organizationNotEligible,
            providerNotAllowed,
            unsupportedRegion,
            storageAlreadyRegistered,
            invalidStorageArn,
            externalStorageInUse,
            externalStorageInWorkspacePolicy,
            storageVerificationFailed,
            externalKeyNotFound,
            externalKeyProviderMismatch,
            gcpProjectNotVerified,
            regionNotSupported,
            storageNotApproved,
            gcpProjectControlledByAnotherOrganization,
            storageInUse,
            cannotSignOutPrimaryOwner,
            cannotSignOutSelf,
            organizationNotEnrolledInBeta,
            cannotSignOutManagedMember,
            cannotSignOutMembershipAdmin,
            cannotSignOutOwner,
            cannotSignOutPrivilegedMember,
            approvalRequired,
            externalStorageNotAvailable,
            humanReviewNotAvailable,
            humanReviewOnWithExternalStorage,
            storageCapacityReached,
            storageNotAttachable,
            transcriptsStorageRequired,
            storageAttachLimitReached,
            storageProfileStillRequired,
            storageChangedConcurrently,
            workspaceChangedConcurrently,
            ipNotInAllowedRange,
            ipAllowlistCannotRemoveLastRange,
            ipAllowlistDuplicateRange,
            ipAllowlistRangeTooBroad,
            ipAllowlistTooManyChanges,
            ipAllowlistTooManyRanges,
            ipAllowlistWouldLockOut,
            ipAllowlistChangesDisabled,
            ipAllowlistBusy,
            ipAllowlistVersionMismatch,
            reportPageTooLarge,
            tooManyReportGroups,
            spendLimitsAdminApiWritesNotEnabled,
            tooManyConnectors,
            tooManyConnectorRequests,
            connectorPreviouslyRemoved,
            connectorRequestDenied,
            connectorRequiresSetup,
            connectorUnavailable,
            legalAttestationRequired,
            blockNotRemoved,
            connectorRequestApproved,
            blockNotRecorded,
            tagKeyNotList,
            invalidTagValue,
            tagKeyArchived,
            tooManyListedTagValues,
            tagValueArchived,
            tagValueNotOnList,
            tooManyUnlistedTagValues,
            unknownTagKey,
            requestBodyTimeout,
            settingsDocumentLimitExceeded,
            settingsHistoryLimitExceeded,
            cmekFeatureUnsupported,
            rbacGroupManagedSettingsNotFound,
            rbacGroupOrderLimitExceeded,
            rbacGroupNotFound,
            slackChannelSetUpSettingsRefused,
            apiKeyScopeMissing,
            claudeTagWritesNotEnabled,
            complianceConfigurationRestricted,
            organizationLevelScopedApiKeyRequired,
            environmentNotFound,
            slackChannelSetUpEnvironmentNotFound,
            slackChannelSetUpSettingsConflict,
            bundleLimitExceeded,
            cmekNotRuledOut,
            cmekOperationUnsupported,
            remoteSessionsNotEnabled,
            bundleAttachmentNotSupported,
            bundleOnCall,
            pluginLimitExceeded,
            pluginNotAvailable,
            repositoryLimitExceeded,
            repositoryNotAvailable,
            repositoryReadOnly,
            repositoryRenamed,
            repositoryWritable,
            credentialAuthRequired,
            credentialHostNotAllowed,
            credentialHostRestricted,
            credentialLimitExceeded,
            credentialAlreadyExists,
            credentialHostInUse,
            credentialReadOnly,
            claudeTagCredentialsNotEnabled,
            domainLimitExceeded,
            domainAlreadyExists,
            domainReadOnly,
        )

    override fun toString(): String =
        when {
            availableToolsLimitExceeded != null ->
                "ErrorDetails{availableToolsLimitExceeded=$availableToolsLimitExceeded}"
            claudeCodeKeyCreatorNotMember != null ->
                "ErrorDetails{claudeCodeKeyCreatorNotMember=$claudeCodeKeyCreatorNotMember}"
            claudeCodeVersionTooOld != null ->
                "ErrorDetails{claudeCodeVersionTooOld=$claudeCodeVersionTooOld}"
            cmekKeyDisabled != null -> "ErrorDetails{cmekKeyDisabled=$cmekKeyDisabled}"
            cmekKeyNetworkBlocked != null ->
                "ErrorDetails{cmekKeyNetworkBlocked=$cmekKeyNetworkBlocked}"
            cmekNotApproved != null -> "ErrorDetails{cmekNotApproved=$cmekNotApproved}"
            compactionBlockAmbiguous != null ->
                "ErrorDetails{compactionBlockAmbiguous=$compactionBlockAmbiguous}"
            compactionBlockMisplaced != null ->
                "ErrorDetails{compactionBlockMisplaced=$compactionBlockMisplaced}"
            compactionContentMismatch != null ->
                "ErrorDetails{compactionContentMismatch=$compactionContentMismatch}"
            compactionIncompleteTurn != null ->
                "ErrorDetails{compactionIncompleteTurn=$compactionIncompleteTurn}"
            compactionNothingToSummarize != null ->
                "ErrorDetails{compactionNothingToSummarize=$compactionNothingToSummarize}"
            compactionSignatureInvalid != null ->
                "ErrorDetails{compactionSignatureInvalid=$compactionSignatureInvalid}"
            compactionTooManyToolReferences != null ->
                "ErrorDetails{compactionTooManyToolReferences=$compactionTooManyToolReferences}"
            compactionToolChangesMismatch != null ->
                "ErrorDetails{compactionToolChangesMismatch=$compactionToolChangesMismatch}"
            imageDimensionsTooLarge != null ->
                "ErrorDetails{imageDimensionsTooLarge=$imageDimensionsTooLarge}"
            inferenceGeoRequired != null ->
                "ErrorDetails{inferenceGeoRequired=$inferenceGeoRequired}"
            mediaDownloadFailed != null -> "ErrorDetails{mediaDownloadFailed=$mediaDownloadFailed}"
            mediaProcessingFailed != null ->
                "ErrorDetails{mediaProcessingFailed=$mediaProcessingFailed}"
            organizationOnHold != null -> "ErrorDetails{organizationOnHold=$organizationOnHold}"
            organizationUrlFetchDisabled != null ->
                "ErrorDetails{organizationUrlFetchDisabled=$organizationUrlFetchDisabled}"
            requestBodyEncodingInvalid != null ->
                "ErrorDetails{requestBodyEncodingInvalid=$requestBodyEncodingInvalid}"
            requestBodyEncodingUnsupported != null ->
                "ErrorDetails{requestBodyEncodingUnsupported=$requestBodyEncodingUnsupported}"
            requestJsonValuesLimitExceeded != null ->
                "ErrorDetails{requestJsonValuesLimitExceeded=$requestJsonValuesLimitExceeded}"
            threadAlreadyContinued != null ->
                "ErrorDetails{threadAlreadyContinued=$threadAlreadyContinued}"
            threadContinueInFlight != null ->
                "ErrorDetails{threadContinueInFlight=$threadContinueInFlight}"
            threadFingerprintMismatch != null ->
                "ErrorDetails{threadFingerprintMismatch=$threadFingerprintMismatch}"
            threadUnsupportedRequest != null ->
                "ErrorDetails{threadUnsupportedRequest=$threadUnsupportedRequest}"
            toolNameConflict != null -> "ErrorDetails{toolNameConflict=$toolNameConflict}"
            toolReferenceUnresolved != null ->
                "ErrorDetails{toolReferenceUnresolved=$toolReferenceUnresolved}"
            userProfileRequired != null -> "ErrorDetails{userProfileRequired=$userProfileRequired}"
            linkedOrganizationBillingUnavailable != null ->
                "ErrorDetails{linkedOrganizationBillingUnavailable=$linkedOrganizationBillingUnavailable}"
            linkedOrganizationSpendLimitReached != null ->
                "ErrorDetails{linkedOrganizationSpendLimitReached=$linkedOrganizationSpendLimitReached}"
            linkedBillingRequired != null ->
                "ErrorDetails{linkedBillingRequired=$linkedBillingRequired}"
            organizationMediaUrlsDisabled != null ->
                "ErrorDetails{organizationMediaUrlsDisabled=$organizationMediaUrlsDisabled}"
            userProfileBillingNotAuthorized != null ->
                "ErrorDetails{userProfileBillingNotAuthorized=$userProfileBillingNotAuthorized}"
            userProfileNotBillable != null ->
                "ErrorDetails{userProfileNotBillable=$userProfileNotBillable}"
            threadNotFound != null -> "ErrorDetails{threadNotFound=$threadNotFound}"
            skillReadBlockedUndecryptable != null ->
                "ErrorDetails{skillReadBlockedUndecryptable=$skillReadBlockedUndecryptable}"
            requestBodyTooLargeAfterDecoding != null ->
                "ErrorDetails{requestBodyTooLargeAfterDecoding=$requestBodyTooLargeAfterDecoding}"
            contractSpendLimitReached != null ->
                "ErrorDetails{contractSpendLimitReached=$contractSpendLimitReached}"
            enforcedSpendLimitReached != null ->
                "ErrorDetails{enforcedSpendLimitReached=$enforcedSpendLimitReached}"
            rampLimitExceeded != null -> "ErrorDetails{rampLimitExceeded=$rampLimitExceeded}"
            schemaCompilationRateLimitExceeded != null ->
                "ErrorDetails{schemaCompilationRateLimitExceeded=$schemaCompilationRateLimitExceeded}"
            cmekKeyUnreachable != null -> "ErrorDetails{cmekKeyUnreachable=$cmekKeyUnreachable}"
            storageNotReady != null -> "ErrorDetails{storageNotReady=$storageNotReady}"
            compactionUnavailable != null ->
                "ErrorDetails{compactionUnavailable=$compactionUnavailable}"
            documentTextLimitExceeded != null ->
                "ErrorDetails{documentTextLimitExceeded=$documentTextLimitExceeded}"
            workspaceHumanReviewDisabled != null ->
                "ErrorDetails{workspaceHumanReviewDisabled=$workspaceHumanReviewDisabled}"
            storageQuotaExceeded != null ->
                "ErrorDetails{storageQuotaExceeded=$storageQuotaExceeded}"
            fileNotDownloadable != null -> "ErrorDetails{fileNotDownloadable=$fileNotDownloadable}"
            fileExpired != null -> "ErrorDetails{fileExpired=$fileExpired}"
            cmekContextUnavailable != null ->
                "ErrorDetails{cmekContextUnavailable=$cmekContextUnavailable}"
            orgApiKeyLimitExceeded != null ->
                "ErrorDetails{orgApiKeyLimitExceeded=$orgApiKeyLimitExceeded}"
            workspaceApiKeyLimitExceeded != null ->
                "ErrorDetails{workspaceApiKeyLimitExceeded=$workspaceApiKeyLimitExceeded}"
            apiKeyRequesterUnconfirmed != null ->
                "ErrorDetails{apiKeyRequesterUnconfirmed=$apiKeyRequesterUnconfirmed}"
            sandboxEgressRestricted != null ->
                "ErrorDetails{sandboxEgressRestricted=$sandboxEgressRestricted}"
            userProfileNotFound != null -> "ErrorDetails{userProfileNotFound=$userProfileNotFound}"
            externalKeyInWorkspacePolicy != null ->
                "ErrorDetails{externalKeyInWorkspacePolicy=$externalKeyInWorkspacePolicy}"
            alreadyMember != null -> "ErrorDetails{alreadyMember=$alreadyMember}"
            cannotInviteEmailsWithUnverifiedDomains != null ->
                "ErrorDetails{cannotInviteEmailsWithUnverifiedDomains=$cannotInviteEmailsWithUnverifiedDomains}"
            emailDomainNotAllowed != null ->
                "ErrorDetails{emailDomainNotAllowed=$emailDomainNotAllowed}"
            inviteAlreadyExists != null -> "ErrorDetails{inviteAlreadyExists=$inviteAlreadyExists}"
            orgMemberLimitExceeded != null ->
                "ErrorDetails{orgMemberLimitExceeded=$orgMemberLimitExceeded}"
            rbacGroupGrantsOwnerAccess != null ->
                "ErrorDetails{rbacGroupGrantsOwnerAccess=$rbacGroupGrantsOwnerAccess}"
            rbacGroupOwnerAccessUnconfirmed != null ->
                "ErrorDetails{rbacGroupOwnerAccessUnconfirmed=$rbacGroupOwnerAccessUnconfirmed}"
            cannotRemoveLastMember != null ->
                "ErrorDetails{cannotRemoveLastMember=$cannotRemoveLastMember}"
            concurrentMembershipChange != null ->
                "ErrorDetails{concurrentMembershipChange=$concurrentMembershipChange}"
            externalKeyValidationFailed != null ->
                "ErrorDetails{externalKeyValidationFailed=$externalKeyValidationFailed}"
            externalKeyValidationTimedOut != null ->
                "ErrorDetails{externalKeyValidationTimedOut=$externalKeyValidationTimedOut}"
            keyProfileMismatch != null -> "ErrorDetails{keyProfileMismatch=$keyProfileMismatch}"
            workspacePolicyViolation != null ->
                "ErrorDetails{workspacePolicyViolation=$workspacePolicyViolation}"
            externalKeyChanged != null -> "ErrorDetails{externalKeyChanged=$externalKeyChanged}"
            workspaceCreatedIncomplete != null ->
                "ErrorDetails{workspaceCreatedIncomplete=$workspaceCreatedIncomplete}"
            baaConfirmationRequired != null ->
                "ErrorDetails{baaConfirmationRequired=$baaConfirmationRequired}"
            storageProfileMismatch != null ->
                "ErrorDetails{storageProfileMismatch=$storageProfileMismatch}"
            userProfileCleared != null -> "ErrorDetails{userProfileCleared=$userProfileCleared}"
            changeOutcomeUnknown != null ->
                "ErrorDetails{changeOutcomeUnknown=$changeOutcomeUnknown}"
            storageAttachedDuringArchive != null ->
                "ErrorDetails{storageAttachedDuringArchive=$storageAttachedDuringArchive}"
            workspaceMemberLimitExceeded != null ->
                "ErrorDetails{workspaceMemberLimitExceeded=$workspaceMemberLimitExceeded}"
            complianceApiInUse != null -> "ErrorDetails{complianceApiInUse=$complianceApiInUse}"
            organizationTypeNotSupported != null ->
                "ErrorDetails{organizationTypeNotSupported=$organizationTypeNotSupported}"
            parentOrganizationRequired != null ->
                "ErrorDetails{parentOrganizationRequired=$parentOrganizationRequired}"
            rbacRoleNotFound != null -> "ErrorDetails{rbacRoleNotFound=$rbacRoleNotFound}"
            unsupportedCharset != null -> "ErrorDetails{unsupportedCharset=$unsupportedCharset}"
            pluginNameTaken != null -> "ErrorDetails{pluginNameTaken=$pluginNameTaken}"
            skillNameTaken != null -> "ErrorDetails{skillNameTaken=$skillNameTaken}"
            registrationPending != null -> "ErrorDetails{registrationPending=$registrationPending}"
            scanFailed != null -> "ErrorDetails{scanFailed=$scanFailed}"
            scanPending != null -> "ErrorDetails{scanPending=$scanPending}"
            mcpServerNameInvalid != null ->
                "ErrorDetails{mcpServerNameInvalid=$mcpServerNameInvalid}"
            resumptionRequestChanged != null ->
                "ErrorDetails{resumptionRequestChanged=$resumptionRequestChanged}"
            resumptionTokenInvalid != null ->
                "ErrorDetails{resumptionTokenInvalid=$resumptionTokenInvalid}"
            resumptionTokenRequired != null ->
                "ErrorDetails{resumptionTokenRequired=$resumptionTokenRequired}"
            resumptionTokenUnusable != null ->
                "ErrorDetails{resumptionTokenUnusable=$resumptionTokenUnusable}"
            organizationMcpServersDisabled != null ->
                "ErrorDetails{organizationMcpServersDisabled=$organizationMcpServersDisabled}"
            resumptionTokenCheckUnavailable != null ->
                "ErrorDetails{resumptionTokenCheckUnavailable=$resumptionTokenCheckUnavailable}"
            environmentCreateDisabled != null ->
                "ErrorDetails{environmentCreateDisabled=$environmentCreateDisabled}"
            environmentArchived != null -> "ErrorDetails{environmentArchived=$environmentArchived}"
            invalidConfigTypeChange != null ->
                "ErrorDetails{invalidConfigTypeChange=$invalidConfigTypeChange}"
            environmentUpdateDisabled != null ->
                "ErrorDetails{environmentUpdateDisabled=$environmentUpdateDisabled}"
            heartbeatPreconditionFailed != null ->
                "ErrorDetails{heartbeatPreconditionFailed=$heartbeatPreconditionFailed}"
            invalidMetadata != null -> "ErrorDetails{invalidMetadata=$invalidMetadata}"
            authorizationCheckUnavailable != null ->
                "ErrorDetails{authorizationCheckUnavailable=$authorizationCheckUnavailable}"
            eligibilityListNotFound != null ->
                "ErrorDetails{eligibilityListNotFound=$eligibilityListNotFound}"
            eligibilityListFileRetired != null ->
                "ErrorDetails{eligibilityListFileRetired=$eligibilityListFileRetired}"
            grantRequired != null -> "ErrorDetails{grantRequired=$grantRequired}"
            organizationNotEligible != null ->
                "ErrorDetails{organizationNotEligible=$organizationNotEligible}"
            providerNotAllowed != null -> "ErrorDetails{providerNotAllowed=$providerNotAllowed}"
            unsupportedRegion != null -> "ErrorDetails{unsupportedRegion=$unsupportedRegion}"
            storageAlreadyRegistered != null ->
                "ErrorDetails{storageAlreadyRegistered=$storageAlreadyRegistered}"
            invalidStorageArn != null -> "ErrorDetails{invalidStorageArn=$invalidStorageArn}"
            externalStorageInUse != null ->
                "ErrorDetails{externalStorageInUse=$externalStorageInUse}"
            externalStorageInWorkspacePolicy != null ->
                "ErrorDetails{externalStorageInWorkspacePolicy=$externalStorageInWorkspacePolicy}"
            storageVerificationFailed != null ->
                "ErrorDetails{storageVerificationFailed=$storageVerificationFailed}"
            externalKeyNotFound != null -> "ErrorDetails{externalKeyNotFound=$externalKeyNotFound}"
            externalKeyProviderMismatch != null ->
                "ErrorDetails{externalKeyProviderMismatch=$externalKeyProviderMismatch}"
            gcpProjectNotVerified != null ->
                "ErrorDetails{gcpProjectNotVerified=$gcpProjectNotVerified}"
            regionNotSupported != null -> "ErrorDetails{regionNotSupported=$regionNotSupported}"
            storageNotApproved != null -> "ErrorDetails{storageNotApproved=$storageNotApproved}"
            gcpProjectControlledByAnotherOrganization != null ->
                "ErrorDetails{gcpProjectControlledByAnotherOrganization=$gcpProjectControlledByAnotherOrganization}"
            storageInUse != null -> "ErrorDetails{storageInUse=$storageInUse}"
            cannotSignOutPrimaryOwner != null ->
                "ErrorDetails{cannotSignOutPrimaryOwner=$cannotSignOutPrimaryOwner}"
            cannotSignOutSelf != null -> "ErrorDetails{cannotSignOutSelf=$cannotSignOutSelf}"
            organizationNotEnrolledInBeta != null ->
                "ErrorDetails{organizationNotEnrolledInBeta=$organizationNotEnrolledInBeta}"
            cannotSignOutManagedMember != null ->
                "ErrorDetails{cannotSignOutManagedMember=$cannotSignOutManagedMember}"
            cannotSignOutMembershipAdmin != null ->
                "ErrorDetails{cannotSignOutMembershipAdmin=$cannotSignOutMembershipAdmin}"
            cannotSignOutOwner != null -> "ErrorDetails{cannotSignOutOwner=$cannotSignOutOwner}"
            cannotSignOutPrivilegedMember != null ->
                "ErrorDetails{cannotSignOutPrivilegedMember=$cannotSignOutPrivilegedMember}"
            approvalRequired != null -> "ErrorDetails{approvalRequired=$approvalRequired}"
            externalStorageNotAvailable != null ->
                "ErrorDetails{externalStorageNotAvailable=$externalStorageNotAvailable}"
            humanReviewNotAvailable != null ->
                "ErrorDetails{humanReviewNotAvailable=$humanReviewNotAvailable}"
            humanReviewOnWithExternalStorage != null ->
                "ErrorDetails{humanReviewOnWithExternalStorage=$humanReviewOnWithExternalStorage}"
            storageCapacityReached != null ->
                "ErrorDetails{storageCapacityReached=$storageCapacityReached}"
            storageNotAttachable != null ->
                "ErrorDetails{storageNotAttachable=$storageNotAttachable}"
            transcriptsStorageRequired != null ->
                "ErrorDetails{transcriptsStorageRequired=$transcriptsStorageRequired}"
            storageAttachLimitReached != null ->
                "ErrorDetails{storageAttachLimitReached=$storageAttachLimitReached}"
            storageProfileStillRequired != null ->
                "ErrorDetails{storageProfileStillRequired=$storageProfileStillRequired}"
            storageChangedConcurrently != null ->
                "ErrorDetails{storageChangedConcurrently=$storageChangedConcurrently}"
            workspaceChangedConcurrently != null ->
                "ErrorDetails{workspaceChangedConcurrently=$workspaceChangedConcurrently}"
            ipNotInAllowedRange != null -> "ErrorDetails{ipNotInAllowedRange=$ipNotInAllowedRange}"
            ipAllowlistCannotRemoveLastRange != null ->
                "ErrorDetails{ipAllowlistCannotRemoveLastRange=$ipAllowlistCannotRemoveLastRange}"
            ipAllowlistDuplicateRange != null ->
                "ErrorDetails{ipAllowlistDuplicateRange=$ipAllowlistDuplicateRange}"
            ipAllowlistRangeTooBroad != null ->
                "ErrorDetails{ipAllowlistRangeTooBroad=$ipAllowlistRangeTooBroad}"
            ipAllowlistTooManyChanges != null ->
                "ErrorDetails{ipAllowlistTooManyChanges=$ipAllowlistTooManyChanges}"
            ipAllowlistTooManyRanges != null ->
                "ErrorDetails{ipAllowlistTooManyRanges=$ipAllowlistTooManyRanges}"
            ipAllowlistWouldLockOut != null ->
                "ErrorDetails{ipAllowlistWouldLockOut=$ipAllowlistWouldLockOut}"
            ipAllowlistChangesDisabled != null ->
                "ErrorDetails{ipAllowlistChangesDisabled=$ipAllowlistChangesDisabled}"
            ipAllowlistBusy != null -> "ErrorDetails{ipAllowlistBusy=$ipAllowlistBusy}"
            ipAllowlistVersionMismatch != null ->
                "ErrorDetails{ipAllowlistVersionMismatch=$ipAllowlistVersionMismatch}"
            reportPageTooLarge != null -> "ErrorDetails{reportPageTooLarge=$reportPageTooLarge}"
            tooManyReportGroups != null -> "ErrorDetails{tooManyReportGroups=$tooManyReportGroups}"
            spendLimitsAdminApiWritesNotEnabled != null ->
                "ErrorDetails{spendLimitsAdminApiWritesNotEnabled=$spendLimitsAdminApiWritesNotEnabled}"
            tooManyConnectors != null -> "ErrorDetails{tooManyConnectors=$tooManyConnectors}"
            tooManyConnectorRequests != null ->
                "ErrorDetails{tooManyConnectorRequests=$tooManyConnectorRequests}"
            connectorPreviouslyRemoved != null ->
                "ErrorDetails{connectorPreviouslyRemoved=$connectorPreviouslyRemoved}"
            connectorRequestDenied != null ->
                "ErrorDetails{connectorRequestDenied=$connectorRequestDenied}"
            connectorRequiresSetup != null ->
                "ErrorDetails{connectorRequiresSetup=$connectorRequiresSetup}"
            connectorUnavailable != null ->
                "ErrorDetails{connectorUnavailable=$connectorUnavailable}"
            legalAttestationRequired != null ->
                "ErrorDetails{legalAttestationRequired=$legalAttestationRequired}"
            blockNotRemoved != null -> "ErrorDetails{blockNotRemoved=$blockNotRemoved}"
            connectorRequestApproved != null ->
                "ErrorDetails{connectorRequestApproved=$connectorRequestApproved}"
            blockNotRecorded != null -> "ErrorDetails{blockNotRecorded=$blockNotRecorded}"
            tagKeyNotList != null -> "ErrorDetails{tagKeyNotList=$tagKeyNotList}"
            invalidTagValue != null -> "ErrorDetails{invalidTagValue=$invalidTagValue}"
            tagKeyArchived != null -> "ErrorDetails{tagKeyArchived=$tagKeyArchived}"
            tooManyListedTagValues != null ->
                "ErrorDetails{tooManyListedTagValues=$tooManyListedTagValues}"
            tagValueArchived != null -> "ErrorDetails{tagValueArchived=$tagValueArchived}"
            tagValueNotOnList != null -> "ErrorDetails{tagValueNotOnList=$tagValueNotOnList}"
            tooManyUnlistedTagValues != null ->
                "ErrorDetails{tooManyUnlistedTagValues=$tooManyUnlistedTagValues}"
            unknownTagKey != null -> "ErrorDetails{unknownTagKey=$unknownTagKey}"
            requestBodyTimeout != null -> "ErrorDetails{requestBodyTimeout=$requestBodyTimeout}"
            settingsDocumentLimitExceeded != null ->
                "ErrorDetails{settingsDocumentLimitExceeded=$settingsDocumentLimitExceeded}"
            settingsHistoryLimitExceeded != null ->
                "ErrorDetails{settingsHistoryLimitExceeded=$settingsHistoryLimitExceeded}"
            cmekFeatureUnsupported != null ->
                "ErrorDetails{cmekFeatureUnsupported=$cmekFeatureUnsupported}"
            rbacGroupManagedSettingsNotFound != null ->
                "ErrorDetails{rbacGroupManagedSettingsNotFound=$rbacGroupManagedSettingsNotFound}"
            rbacGroupOrderLimitExceeded != null ->
                "ErrorDetails{rbacGroupOrderLimitExceeded=$rbacGroupOrderLimitExceeded}"
            rbacGroupNotFound != null -> "ErrorDetails{rbacGroupNotFound=$rbacGroupNotFound}"
            slackChannelSetUpSettingsRefused != null ->
                "ErrorDetails{slackChannelSetUpSettingsRefused=$slackChannelSetUpSettingsRefused}"
            apiKeyScopeMissing != null -> "ErrorDetails{apiKeyScopeMissing=$apiKeyScopeMissing}"
            claudeTagWritesNotEnabled != null ->
                "ErrorDetails{claudeTagWritesNotEnabled=$claudeTagWritesNotEnabled}"
            complianceConfigurationRestricted != null ->
                "ErrorDetails{complianceConfigurationRestricted=$complianceConfigurationRestricted}"
            organizationLevelScopedApiKeyRequired != null ->
                "ErrorDetails{organizationLevelScopedApiKeyRequired=$organizationLevelScopedApiKeyRequired}"
            environmentNotFound != null -> "ErrorDetails{environmentNotFound=$environmentNotFound}"
            slackChannelSetUpEnvironmentNotFound != null ->
                "ErrorDetails{slackChannelSetUpEnvironmentNotFound=$slackChannelSetUpEnvironmentNotFound}"
            slackChannelSetUpSettingsConflict != null ->
                "ErrorDetails{slackChannelSetUpSettingsConflict=$slackChannelSetUpSettingsConflict}"
            bundleLimitExceeded != null -> "ErrorDetails{bundleLimitExceeded=$bundleLimitExceeded}"
            cmekNotRuledOut != null -> "ErrorDetails{cmekNotRuledOut=$cmekNotRuledOut}"
            cmekOperationUnsupported != null ->
                "ErrorDetails{cmekOperationUnsupported=$cmekOperationUnsupported}"
            remoteSessionsNotEnabled != null ->
                "ErrorDetails{remoteSessionsNotEnabled=$remoteSessionsNotEnabled}"
            bundleAttachmentNotSupported != null ->
                "ErrorDetails{bundleAttachmentNotSupported=$bundleAttachmentNotSupported}"
            bundleOnCall != null -> "ErrorDetails{bundleOnCall=$bundleOnCall}"
            pluginLimitExceeded != null -> "ErrorDetails{pluginLimitExceeded=$pluginLimitExceeded}"
            pluginNotAvailable != null -> "ErrorDetails{pluginNotAvailable=$pluginNotAvailable}"
            repositoryLimitExceeded != null ->
                "ErrorDetails{repositoryLimitExceeded=$repositoryLimitExceeded}"
            repositoryNotAvailable != null ->
                "ErrorDetails{repositoryNotAvailable=$repositoryNotAvailable}"
            repositoryReadOnly != null -> "ErrorDetails{repositoryReadOnly=$repositoryReadOnly}"
            repositoryRenamed != null -> "ErrorDetails{repositoryRenamed=$repositoryRenamed}"
            repositoryWritable != null -> "ErrorDetails{repositoryWritable=$repositoryWritable}"
            credentialAuthRequired != null ->
                "ErrorDetails{credentialAuthRequired=$credentialAuthRequired}"
            credentialHostNotAllowed != null ->
                "ErrorDetails{credentialHostNotAllowed=$credentialHostNotAllowed}"
            credentialHostRestricted != null ->
                "ErrorDetails{credentialHostRestricted=$credentialHostRestricted}"
            credentialLimitExceeded != null ->
                "ErrorDetails{credentialLimitExceeded=$credentialLimitExceeded}"
            credentialAlreadyExists != null ->
                "ErrorDetails{credentialAlreadyExists=$credentialAlreadyExists}"
            credentialHostInUse != null -> "ErrorDetails{credentialHostInUse=$credentialHostInUse}"
            credentialReadOnly != null -> "ErrorDetails{credentialReadOnly=$credentialReadOnly}"
            claudeTagCredentialsNotEnabled != null ->
                "ErrorDetails{claudeTagCredentialsNotEnabled=$claudeTagCredentialsNotEnabled}"
            domainLimitExceeded != null -> "ErrorDetails{domainLimitExceeded=$domainLimitExceeded}"
            domainAlreadyExists != null -> "ErrorDetails{domainAlreadyExists=$domainAlreadyExists}"
            domainReadOnly != null -> "ErrorDetails{domainReadOnly=$domainReadOnly}"
            _json != null -> "ErrorDetails{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ErrorDetails")
        }

    companion object {

        /** The tools available after a message exceed a limit on their number or their size. */
        @JvmStatic
        fun ofAvailableToolsLimitExceeded(
            availableToolsLimitExceeded: AvailableToolsLimitExceededErrorDetails
        ) = ErrorDetails(availableToolsLimitExceeded = availableToolsLimitExceeded)

        /**
         * The API key belongs to the Claude Code workspace, and the user who created it is no
         * longer a member of the organization or of that workspace.
         */
        @JvmStatic
        fun ofClaudeCodeKeyCreatorNotMember(
            claudeCodeKeyCreatorNotMember: ClaudeCodeKeyCreatorNotMemberErrorDetails
        ) = ErrorDetails(claudeCodeKeyCreatorNotMember = claudeCodeKeyCreatorNotMember)

        /**
         * The request comes from a Claude Code version older than the minimum that the requested
         * model or the organization requires. Update Claude Code, then retry.
         */
        @JvmStatic
        fun ofClaudeCodeVersionTooOld(
            claudeCodeVersionTooOld: ClaudeCodeVersionTooOldErrorDetails
        ) = ErrorDetails(claudeCodeVersionTooOld = claudeCodeVersionTooOld)

        /**
         * The workspace's customer-managed encryption key is disabled or revoked. Re-enable the
         * key, then retry.
         */
        @JvmStatic
        fun ofCmekKeyDisabled(cmekKeyDisabled: CmekKeyDisabledErrorDetails) =
            ErrorDetails(cmekKeyDisabled = cmekKeyDisabled)

        /**
         * The key management service's network access controls blocked the request to the
         * workspace's customer-managed encryption key. The key itself may be healthy.
         */
        @JvmStatic
        fun ofCmekKeyNetworkBlocked(cmekKeyNetworkBlocked: CmekKeyNetworkBlockedErrorDetails) =
            ErrorDetails(cmekKeyNetworkBlocked = cmekKeyNetworkBlocked)

        /**
         * Anthropic has not approved customer-managed encryption keys for the organization, project
         * or user profile this request applies to, or has paused or withdrawn its approval. If you
         * did not expect this, contact Anthropic.
         */
        @JvmStatic
        fun ofCmekNotApproved(cmekNotApproved: CmekNotApprovedErrorDetails) =
            ErrorDetails(cmekNotApproved = cmekNotApproved)

        /**
         * `messages` holds more than one `compaction` block with content. Send only the block the
         * conversation returned last.
         */
        @JvmStatic
        fun ofCompactionBlockAmbiguous(
            compactionBlockAmbiguous: CompactionBlockAmbiguousErrorDetails
        ) = ErrorDetails(compactionBlockAmbiguous = compactionBlockAmbiguous)

        /**
         * The `compaction` block is not the first block of the conversation, or is in a `system`
         * message.
         */
        @JvmStatic
        fun ofCompactionBlockMisplaced(
            compactionBlockMisplaced: CompactionBlockMisplacedErrorDetails
        ) = ErrorDetails(compactionBlockMisplaced = compactionBlockMisplaced)

        /** The `compaction` block's `content` differs from the text its `signature` recorded. */
        @JvmStatic
        fun ofCompactionContentMismatch(
            compactionContentMismatch: CompactionContentMismatchErrorDetails
        ) = ErrorDetails(compactionContentMismatch = compactionContentMismatch)

        /** The compaction request ends on an `assistant` turn that is not finished. */
        @JvmStatic
        fun ofCompactionIncompleteTurn(
            compactionIncompleteTurn: CompactionIncompleteTurnErrorDetails
        ) = ErrorDetails(compactionIncompleteTurn = compactionIncompleteTurn)

        /** `messages` holds no `user` or `assistant` content to summarize or adopt. */
        @JvmStatic
        fun ofCompactionNothingToSummarize(
            compactionNothingToSummarize: CompactionNothingToSummarizeErrorDetails
        ) = ErrorDetails(compactionNothingToSummarize = compactionNothingToSummarize)

        /** The `compaction` block's `signature` does not verify. */
        @JvmStatic
        fun ofCompactionSignatureInvalid(
            compactionSignatureInvalid: CompactionSignatureInvalidErrorDetails
        ) = ErrorDetails(compactionSignatureInvalid = compactionSignatureInvalid)

        /** The conversation references more distinct tools than a `compaction` block can record. */
        @JvmStatic
        fun ofCompactionTooManyToolReferences(
            compactionTooManyToolReferences: CompactionTooManyToolReferencesErrorDetails
        ) = ErrorDetails(compactionTooManyToolReferences = compactionTooManyToolReferences)

        /**
         * The `compaction` block's `tool_changes` differs from what was returned with the block.
         */
        @JvmStatic
        fun ofCompactionToolChangesMismatch(
            compactionToolChangesMismatch: CompactionToolChangesMismatchErrorDetails
        ) = ErrorDetails(compactionToolChangesMismatch = compactionToolChangesMismatch)

        /**
         * The longest side of one or more images in the request exceeds the image size limit. Scale
         * each image in `paths` so that neither side exceeds `max_side_length_pixels`, or remove
         * it, then retry.
         */
        @JvmStatic
        fun ofImageDimensionsTooLarge(
            imageDimensionsTooLarge: ImageDimensionsTooLargeErrorDetails
        ) = ErrorDetails(imageDimensionsTooLarge = imageDimensionsTooLarge)

        /**
         * The request sets no `inference_geo`, and its workspace has no default inference geo that
         * the request can use. Set `inference_geo` on the request, or set the workspace's default.
         */
        @JvmStatic
        fun ofInferenceGeoRequired(inferenceGeoRequired: InferenceGeoRequiredErrorDetails) =
            ErrorDetails(inferenceGeoRequired = inferenceGeoRequired)

        /**
         * One or more images or documents in the request could not be downloaded from their URLs,
         * and trying again is not expected to help. Fix the URL of each block in `paths`, send its
         * content another way, or remove it, then retry.
         */
        @JvmStatic
        fun ofMediaDownloadFailed(mediaDownloadFailed: MediaDownloadFailedErrorDetails) =
            ErrorDetails(mediaDownloadFailed = mediaDownloadFailed)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofMediaDownloadFailed] variant is
         * built from the given required [paths].
         */
        @JvmStatic
        fun ofMediaDownloadFailed(paths: List<String>) =
            ofMediaDownloadFailed(MediaDownloadFailedErrorDetails.of(paths))

        /**
         * The content of one or more images or documents in the request is corrupt, is not the kind
         * of file that the block takes, or cannot be rendered. Replace or remove each block in
         * `paths`, then retry. Token counting stops at the first PDF that fails, and then lists
         * only that block.
         */
        @JvmStatic
        fun ofMediaProcessingFailed(mediaProcessingFailed: MediaProcessingFailedErrorDetails) =
            ErrorDetails(mediaProcessingFailed = mediaProcessingFailed)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofMediaProcessingFailed] variant
         * is built from the given required [paths].
         */
        @JvmStatic
        fun ofMediaProcessingFailed(paths: List<String>) =
            ofMediaProcessingFailed(MediaProcessingFailedErrorDetails.of(paths))

        /**
         * Anthropic has disabled the organization for trust and safety reasons. An organization
         * disabled for any other reason, such as billing, does not get this code. `appeal_url`,
         * when present, is where the organization can appeal.
         */
        @JvmStatic
        fun ofOrganizationOnHold(organizationOnHold: OrganizationOnHoldErrorDetails) =
            ErrorDetails(organizationOnHold = organizationOnHold)

        /**
         * Anthropic has turned off URL image and document sources, the `web_fetch` tool and
         * `mcp_servers` for the organization, so the request cannot use them.
         */
        @JvmStatic
        fun ofOrganizationUrlFetchDisabled(
            organizationUrlFetchDisabled: OrganizationUrlFetchDisabledErrorDetails
        ) = ErrorDetails(organizationUrlFetchDisabled = organizationUrlFetchDisabled)

        /** The request body is not valid for its `Content-Encoding`. */
        @JvmStatic
        fun ofRequestBodyEncodingInvalid(
            requestBodyEncodingInvalid: RequestBodyEncodingInvalidErrorDetails
        ) = ErrorDetails(requestBodyEncodingInvalid = requestBodyEncodingInvalid)

        /** The request's `Content-Encoding` is not supported. */
        @JvmStatic
        fun ofRequestBodyEncodingUnsupported(
            requestBodyEncodingUnsupported: RequestBodyEncodingUnsupportedErrorDetails
        ) = ErrorDetails(requestBodyEncodingUnsupported = requestBodyEncodingUnsupported)

        /**
         * The request body holds more JSON values than the limit. Each string, number, boolean,
         * null, array and object counts, at any depth; object keys do not. Send a request with
         * fewer values.
         */
        @JvmStatic
        fun ofRequestJsonValuesLimitExceeded(
            requestJsonValuesLimitExceeded: RequestJsonValuesLimitExceededErrorDetails
        ) = ErrorDetails(requestJsonValuesLimitExceeded = requestJsonValuesLimitExceeded)

        /**
         * The response that `previous_message_id` names has already been continued, and each
         * response can be continued only once. Continue from the Thread's most recent response
         * `id`.
         */
        @JvmStatic
        fun ofThreadAlreadyContinued(threadAlreadyContinued: ThreadAlreadyContinuedErrorDetails) =
            ErrorDetails(threadAlreadyContinued = threadAlreadyContinued)

        /**
         * Another request is still continuing from the same `previous_message_id`. Wait for it to
         * complete and continue from its response `id`, or replay the full conversation with
         * `thread: {"type": "create"}`.
         */
        @JvmStatic
        fun ofThreadContinueInFlight(threadContinueInFlight: ThreadContinueInFlightErrorDetails) =
            ErrorDetails(threadContinueInFlight = threadContinueInFlight)

        /**
         * A field that must stay the same across a Thread's turns differs from the value stored
         * with the Thread; the message names each such field. Send the stored values, or replay the
         * full conversation with `thread: {"type": "create"}` to change them.
         */
        @JvmStatic
        fun ofThreadFingerprintMismatch(
            threadFingerprintMismatch: ThreadFingerprintMismatchErrorDetails
        ) = ErrorDetails(threadFingerprintMismatch = threadFingerprintMismatch)

        /**
         * The request combines `thread` with a request field or an organization setting that
         * Threads do not support; `unsupported`, when present, names it. Send the full conversation
         * without `thread`, or change that field.
         */
        @JvmStatic
        fun ofThreadUnsupportedRequest(
            threadUnsupportedRequest: ThreadUnsupportedRequestErrorDetails
        ) = ErrorDetails(threadUnsupportedRequest = threadUnsupportedRequest)

        /**
         * A tool made available in `messages` takes a name that an available tool of another kind,
         * or of another MCP server, already holds.
         */
        @JvmStatic
        fun ofToolNameConflict(toolNameConflict: ToolNameConflictErrorDetails) =
            ErrorDetails(toolNameConflict = toolNameConflict)

        /**
         * A tool change or MCP tool listing references a tool or MCP server that is not defined at
         * that position in the conversation.
         */
        @JvmStatic
        fun ofToolReferenceUnresolved(
            toolReferenceUnresolved: ToolReferenceUnresolvedErrorDetails
        ) = ErrorDetails(toolReferenceUnresolved = toolReferenceUnresolved)

        /**
         * The request sets `billing_policy.bill_to` to `"user_profile"` but names no user profile.
         * Name the profile to bill in the `anthropic-user-profile-id` header.
         */
        @JvmStatic
        fun ofUserProfileRequired(userProfileRequired: UserProfileRequiredErrorDetails) =
            ErrorDetails(userProfileRequired = userProfileRequired)

        /**
         * Anthropic cannot currently bill the organization linked to the request's user profile,
         * for a reason that lies with that organization's own account. The response does not say
         * what the reason is.
         */
        @JvmStatic
        fun ofLinkedOrganizationBillingUnavailable(
            linkedOrganizationBillingUnavailable: LinkedOrganizationBillingUnavailableErrorDetails
        ) =
            ErrorDetails(
                linkedOrganizationBillingUnavailable = linkedOrganizationBillingUnavailable
            )

        /**
         * The organization linked to the request's user profile has reached a spend limit that it
         * set, or lacks credit for the request. The response does not say which applies.
         */
        @JvmStatic
        fun ofLinkedOrganizationSpendLimitReached(
            linkedOrganizationSpendLimitReached: LinkedOrganizationSpendLimitReachedErrorDetails
        ) = ErrorDetails(linkedOrganizationSpendLimitReached = linkedOrganizationSpendLimitReached)

        /**
         * The organization can only send requests that are billed to a customer through Linked
         * billing. This request doesn't bill a user profile, or it bills one that's linked to the
         * organization itself. Set `billing_policy.bill_to` to `"user_profile"` and name the
         * customer's user profile in the `anthropic-user-profile-id` header.
         */
        @JvmStatic
        fun ofLinkedBillingRequired(linkedBillingRequired: LinkedBillingRequiredErrorDetails) =
            ErrorDetails(linkedBillingRequired = linkedBillingRequired)

        /**
         * An admin of the organization has turned off URL sources in the Console, so the request
         * cannot give an image or document by URL.
         */
        @JvmStatic
        fun ofOrganizationMediaUrlsDisabled(
            organizationMediaUrlsDisabled: OrganizationMediaUrlsDisabledErrorDetails
        ) = ErrorDetails(organizationMediaUrlsDisabled = organizationMediaUrlsDisabled)

        /**
         * The customer that the request's user profile represents has not authorized the caller to
         * bill them, or the authorization that the request's credential uses has ended. The
         * response does not say which applies.
         */
        @JvmStatic
        fun ofUserProfileBillingNotAuthorized(
            userProfileBillingNotAuthorized: UserProfileBillingNotAuthorizedErrorDetails
        ) = ErrorDetails(userProfileBillingNotAuthorized = userProfileBillingNotAuthorized)

        /**
         * The request's user profile cannot be billed. The response gives no more specific error
         * code and does not say what the reason is.
         */
        @JvmStatic
        fun ofUserProfileNotBillable(userProfileNotBillable: UserProfileNotBillableErrorDetails) =
            ErrorDetails(userProfileNotBillable = userProfileNotBillable)

        /**
         * No usable Thread state was found for `previous_message_id`. Replay the full conversation
         * with `thread: {"type": "create"}` to start a new Thread.
         */
        @JvmStatic
        fun ofThreadNotFound(threadNotFound: ThreadNotFoundErrorDetails) =
            ErrorDetails(threadNotFound = threadNotFound)

        /**
         * A custom skill the request names is stored under an encryption key state the workspace
         * cannot currently decrypt.
         */
        @JvmStatic
        fun ofSkillReadBlockedUndecryptable(
            skillReadBlockedUndecryptable: SkillReadBlockedUndecryptableErrorDetails
        ) = ErrorDetails(skillReadBlockedUndecryptable = skillReadBlockedUndecryptable)

        /** The compressed request body exceeds the request size limit once decoded. */
        @JvmStatic
        fun ofRequestBodyTooLargeAfterDecoding(
            requestBodyTooLargeAfterDecoding: RequestBodyTooLargeAfterDecodingErrorDetails
        ) = ErrorDetails(requestBodyTooLargeAfterDecoding = requestBodyTooLargeAfterDecoding)

        /** The organization has reached the spend limit of its contract. */
        @JvmStatic
        fun ofContractSpendLimitReached(
            contractSpendLimitReached: ContractSpendLimitReachedErrorDetails
        ) = ErrorDetails(contractSpendLimitReached = contractSpendLimitReached)

        /** The organization has crossed the monthly API usage threshold of its API tier. */
        @JvmStatic
        fun ofEnforcedSpendLimitReached(
            enforcedSpendLimitReached: EnforcedSpendLimitReachedErrorDetails
        ) = ErrorDetails(enforcedSpendLimitReached = enforcedSpendLimitReached)

        /**
         * The request would exceed a ramp limit, which caps how fast usage can grow. Retry after
         * the time in the `retry-after` header.
         */
        @JvmStatic
        fun ofRampLimitExceeded(rampLimitExceeded: RampLimitExceededErrorDetails) =
            ErrorDetails(rampLimitExceeded = rampLimitExceeded)

        /**
         * The request's JSON schemas can't be compiled now, usually because the organization
         * reached its schema compilation limit. Retry after the time in the `retry-after` header.
         */
        @JvmStatic
        fun ofSchemaCompilationRateLimitExceeded(
            schemaCompilationRateLimitExceeded: SchemaCompilationRateLimitExceededErrorDetails
        ) = ErrorDetails(schemaCompilationRateLimitExceeded = schemaCompilationRateLimitExceeded)

        /**
         * The workspace's customer-managed encryption key could not be reached. Retry the request;
         * if this continues, check that the key is available in your key management service, or
         * contact Anthropic support.
         */
        @JvmStatic
        fun ofCmekKeyUnreachable(cmekKeyUnreachable: CmekKeyUnreachableErrorDetails) =
            ErrorDetails(cmekKeyUnreachable = cmekKeyUnreachable)

        /**
         * This workspace's storage isn't ready. Try again in a minute. If it still isn't ready
         * after 10 minutes, check its status under Storage destinations in the Claude Console, then
         * contact your Anthropic account team.
         */
        @JvmStatic
        fun ofStorageNotReady(storageNotReady: StorageNotReadyErrorDetails) =
            ErrorDetails(storageNotReady = storageNotReady)

        /**
         * The compaction could not be completed for a transient server reason. Retry the request.
         */
        @JvmStatic
        fun ofCompactionUnavailable(compactionUnavailable: CompactionUnavailableErrorDetails) =
            ErrorDetails(compactionUnavailable = compactionUnavailable)

        /**
         * The request's PDFs hold too much text, or its cited documents and web search results
         * could be split into too many sentences. Send less text.
         */
        @JvmStatic
        fun ofDocumentTextLimitExceeded(
            documentTextLimitExceeded: DocumentTextLimitExceededErrorDetails
        ) = ErrorDetails(documentTextLimitExceeded = documentTextLimitExceeded)

        /**
         * The request's Workspace has Human Review turned off, and this operation is not available
         * there. Use a Workspace with Human Review on.
         */
        @JvmStatic
        fun ofWorkspaceHumanReviewDisabled(
            workspaceHumanReviewDisabled: WorkspaceHumanReviewDisabledErrorDetails
        ) = ErrorDetails(workspaceHumanReviewDisabled = workspaceHumanReviewDisabled)

        /**
         * The organization's file storage quota is exhausted. Delete files to free up space, then
         * retry the upload.
         */
        @JvmStatic
        fun ofStorageQuotaExceeded(storageQuotaExceeded: StorageQuotaExceededErrorDetails) =
            ErrorDetails(storageQuotaExceeded = storageQuotaExceeded)

        /**
         * The file has `downloadable: false`. Only files generated by a tool, such as the code
         * execution tool, can be downloaded.
         */
        @JvmStatic
        fun ofFileNotDownloadable(fileNotDownloadable: FileNotDownloadableErrorDetails) =
            ErrorDetails(fileNotDownloadable = fileNotDownloadable)

        /** The file's `expires_at` has passed, so its content is no longer available. */
        @JvmStatic
        fun ofFileExpired(fileExpired: FileExpiredErrorDetails) =
            ErrorDetails(fileExpired = fileExpired)

        /**
         * The workspace's encryption settings could not be read, so the request was refused. Retry
         * in a few minutes.
         */
        @JvmStatic
        fun ofCmekContextUnavailable(cmekContextUnavailable: CmekContextUnavailableErrorDetails) =
            ErrorDetails(cmekContextUnavailable = cmekContextUnavailable)

        /** The organization has reached its limit of active API keys. */
        @JvmStatic
        fun ofOrgApiKeyLimitExceeded(orgApiKeyLimitExceeded: OrgApiKeyLimitExceededErrorDetails) =
            ErrorDetails(orgApiKeyLimitExceeded = orgApiKeyLimitExceeded)

        /** The workspace has reached its limit of active API keys. */
        @JvmStatic
        fun ofWorkspaceApiKeyLimitExceeded(
            workspaceApiKeyLimitExceeded: WorkspaceApiKeyLimitExceededErrorDetails
        ) = ErrorDetails(workspaceApiKeyLimitExceeded = workspaceApiKeyLimitExceeded)

        /**
         * The API could not confirm that this request came from your organization, so it refused a
         * change to an API key. If you were updating an API key, the key did not change. If you
         * were archiving a service account, it is archived, but some of its API keys are not. If
         * you were removing a user, they are still a member, but they may be signed out and some of
         * their API keys may be turned off. It is safe to send the same request again. If the error
         * continues, contact Anthropic support and give them the `request_id` from this response.
         */
        @JvmStatic
        fun ofApiKeyRequesterUnconfirmed(
            apiKeyRequesterUnconfirmed: ApiKeyRequesterUnconfirmedErrorDetails
        ) = ErrorDetails(apiKeyRequesterUnconfirmed = apiKeyRequesterUnconfirmed)

        /**
         * The request came from a Claude sandbox with restricted network access, which is not
         * allowed to make this request. Send it from outside the sandbox, or from a sandbox with
         * unrestricted network access.
         */
        @JvmStatic
        fun ofSandboxEgressRestricted(
            sandboxEgressRestricted: SandboxEgressRestrictedErrorDetails
        ) = ErrorDetails(sandboxEgressRestricted = sandboxEgressRestricted)

        /**
         * The request depends on a user profile that does not exist in the organization or is no
         * longer active. The request either names this user profile by ID, or names a resource,
         * such as an External Key, that is bound to it.
         */
        @JvmStatic
        fun ofUserProfileNotFound(userProfileNotFound: UserProfileNotFoundErrorDetails) =
            ErrorDetails(userProfileNotFound = userProfileNotFound)

        /**
         * The External Key can't be deleted or reconfigured while the organization's Workspace
         * Policy lists it as an allowed key.
         */
        @JvmStatic
        fun ofExternalKeyInWorkspacePolicy(
            externalKeyInWorkspacePolicy: ExternalKeyInWorkspacePolicyErrorDetails
        ) = ErrorDetails(externalKeyInWorkspacePolicy = externalKeyInWorkspacePolicy)

        /**
         * The email address already belongs to a user in the organization. The message names the
         * user.
         */
        @JvmStatic
        fun ofAlreadyMember(alreadyMember: AlreadyMemberErrorDetails) =
            ErrorDetails(alreadyMember = alreadyMember)

        /**
         * The email address's domain is not one of the verified domains of the organization's
         * parent organization.
         */
        @JvmStatic
        fun ofCannotInviteEmailsWithUnverifiedDomains(
            cannotInviteEmailsWithUnverifiedDomains:
                CannotInviteEmailsWithUnverifiedDomainsErrorDetails
        ) =
            ErrorDetails(
                cannotInviteEmailsWithUnverifiedDomains = cannotInviteEmailsWithUnverifiedDomains
            )

        /**
         * The organization restricts invites to an allowed list of email domains, and the list is
         * empty or does not include the email address's domain.
         */
        @JvmStatic
        fun ofEmailDomainNotAllowed(emailDomainNotAllowed: EmailDomainNotAllowedErrorDetails) =
            ErrorDetails(emailDomainNotAllowed = emailDomainNotAllowed)

        /** A pending invite already exists for the email address. The message names the invite. */
        @JvmStatic
        fun ofInviteAlreadyExists(inviteAlreadyExists: InviteAlreadyExistsErrorDetails) =
            ErrorDetails(inviteAlreadyExists = inviteAlreadyExists)

        /**
         * The organization has reached the member limit that Anthropic set for it. Pending invites
         * count toward the limit.
         */
        @JvmStatic
        fun ofOrgMemberLimitExceeded(orgMemberLimitExceeded: OrgMemberLimitExceededErrorDetails) =
            ErrorDetails(orgMemberLimitExceeded = orgMemberLimitExceeded)

        /**
         * A role attached to an RBAC Group in the request grants owner access, so this API does not
         * add members to that group (directly or through an invite), remove its members, or delete
         * it. Make the change in the organization's admin settings in Claude.
         */
        @JvmStatic
        fun ofRbacGroupGrantsOwnerAccess(
            rbacGroupGrantsOwnerAccess: RbacGroupGrantsOwnerAccessErrorDetails
        ) = ErrorDetails(rbacGroupGrantsOwnerAccess = rbacGroupGrantsOwnerAccess)

        /**
         * The API could not finish checking whether an RBAC Group in the request grants owner
         * access, so it made no change. Retrying the same request will not help. Make the change in
         * the organization's admin settings in Claude.
         */
        @JvmStatic
        fun ofRbacGroupOwnerAccessUnconfirmed(
            rbacGroupOwnerAccessUnconfirmed: RbacGroupOwnerAccessUnconfirmedErrorDetails
        ) = ErrorDetails(rbacGroupOwnerAccessUnconfirmed = rbacGroupOwnerAccessUnconfirmed)

        /**
         * The user is the organization's only member. Add another member before removing this one.
         */
        @JvmStatic
        fun ofCannotRemoveLastMember(cannotRemoveLastMember: CannotRemoveLastMemberErrorDetails) =
            ErrorDetails(cannotRemoveLastMember = cannotRemoveLastMember)

        /**
         * Another change to the organization's members is in progress. Retry the request once it
         * completes.
         */
        @JvmStatic
        fun ofConcurrentMembershipChange(
            concurrentMembershipChange: ConcurrentMembershipChangeErrorDetails
        ) = ErrorDetails(concurrentMembershipChange = concurrentMembershipChange)

        /**
         * The External Key failed Anthropic's validation, so the request was refused. The message
         * gives the reason, if there is one.
         */
        @JvmStatic
        fun ofExternalKeyValidationFailed(
            externalKeyValidationFailed: ExternalKeyValidationFailedErrorDetails
        ) = ErrorDetails(externalKeyValidationFailed = externalKeyValidationFailed)

        /**
         * Anthropic's validation of the External Key did not finish in time, so the request was
         * refused. Wait a moment, then send the request again.
         */
        @JvmStatic
        fun ofExternalKeyValidationTimedOut(
            externalKeyValidationTimedOut: ExternalKeyValidationTimedOutErrorDetails
        ) = ErrorDetails(externalKeyValidationTimedOut = externalKeyValidationTimedOut)

        /**
         * After this request, the External Key and the Workspace would not have the same user
         * profile. A key and its Workspace must have the same user profile, or both have none.
         */
        @JvmStatic
        fun ofKeyProfileMismatch(keyProfileMismatch: KeyProfileMismatchErrorDetails) =
            ErrorDetails(keyProfileMismatch = keyProfileMismatch)

        /**
         * The request breaks the organization's Workspace Policy. The message says which rule it
         * broke; an organization admin can see and change the policy in the Console.
         */
        @JvmStatic
        fun ofWorkspacePolicyViolation(
            workspacePolicyViolation: WorkspacePolicyViolationErrorDetails
        ) = ErrorDetails(workspacePolicyViolation = workspacePolicyViolation)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofWorkspacePolicyViolation]
         * variant is built from the given required [field].
         */
        @JvmStatic
        fun ofWorkspacePolicyViolation(field: WorkspacePolicyField) =
            ofWorkspacePolicyViolation(WorkspacePolicyViolationErrorDetails.of(field))

        /** The external key changed while the request was validating it. Send the request again. */
        @JvmStatic
        fun ofExternalKeyChanged(externalKeyChanged: ExternalKeyChangedErrorDetails) =
            ErrorDetails(externalKeyChanged = externalKeyChanged)

        /**
         * The Workspace was created, but some of what the request asked for did not take effect, or
         * may not have. Don't send the create again. The error's `message` says what to do with the
         * Workspace at `workspace_id`.
         */
        @JvmStatic
        fun ofWorkspaceCreatedIncomplete(
            workspaceCreatedIncomplete: WorkspaceCreatedIncompleteErrorDetails
        ) = ErrorDetails(workspaceCreatedIncomplete = workspaceCreatedIncomplete)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofWorkspaceCreatedIncomplete]
         * variant is built from the given required [workspaceId].
         */
        @JvmStatic
        fun ofWorkspaceCreatedIncomplete(workspaceId: String) =
            ofWorkspaceCreatedIncomplete(WorkspaceCreatedIncompleteErrorDetails.of(workspaceId))

        /**
         * The organization has a Business Associate Agreement (BAA), which does not cover
         * Enterprise Frontier Safeguards, so the request changed nothing. Make the change in the
         * Claude Console and confirm that no protected health information (PHI) will be sent to the
         * Workspace.
         */
        @JvmStatic
        fun ofBaaConfirmationRequired(
            baaConfirmationRequired: BaaConfirmationRequiredErrorDetails
        ) = ErrorDetails(baaConfirmationRequired = baaConfirmationRequired)

        /**
         * The Workspace's storage and its user profile don't match: the Workspace and its storage
         * must have the same user profile, or both have none.
         */
        @JvmStatic
        fun ofStorageProfileMismatch(storageProfileMismatch: StorageProfileMismatchErrorDetails) =
            ErrorDetails(storageProfileMismatch = storageProfileMismatch)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofStorageProfileMismatch] variant
         * is built from the given required [field].
         */
        @JvmStatic
        fun ofStorageProfileMismatch(field: String) =
            ofStorageProfileMismatch(StorageProfileMismatchErrorDetails.of(field))

        /**
         * An earlier delete of a user profile removed it from the Workspace, and a user profile
         * can't be attached to that Workspace again. Create a new Workspace for the user profile.
         */
        @JvmStatic
        fun ofUserProfileCleared(userProfileCleared: UserProfileClearedErrorDetails) =
            ErrorDetails(userProfileCleared = userProfileCleared)

        /**
         * Some of the request's changes may have been saved and others not. Send the same request
         * again to finish it; changes already saved aren't repeated.
         */
        @JvmStatic
        fun ofChangeOutcomeUnknown(changeOutcomeUnknown: ChangeOutcomeUnknownErrorDetails) =
            ErrorDetails(changeOutcomeUnknown = changeOutcomeUnknown)

        /**
         * The Workspace was archived, but External Storage was attached to it during the archive
         * and is still attached. To detach it, archive the Workspace again as a caller with the
         * `data-controls:external-storage:attach` permission.
         */
        @JvmStatic
        fun ofStorageAttachedDuringArchive(
            storageAttachedDuringArchive: StorageAttachedDuringArchiveErrorDetails
        ) = ErrorDetails(storageAttachedDuringArchive = storageAttachedDuringArchive)

        /** The workspace has reached the member limit that Anthropic set for it. */
        @JvmStatic
        fun ofWorkspaceMemberLimitExceeded(
            workspaceMemberLimitExceeded: WorkspaceMemberLimitExceededErrorDetails
        ) = ErrorDetails(workspaceMemberLimitExceeded = workspaceMemberLimitExceeded)

        /**
         * The Compliance API can't be disabled because the organization has a feature that requires
         * it. The error message says which feature. For help, contact Anthropic support.
         */
        @JvmStatic
        fun ofComplianceApiInUse(complianceApiInUse: ComplianceApiInUseErrorDetails) =
            ErrorDetails(complianceApiInUse = complianceApiInUse)

        /**
         * The endpoint does not support the organization's type. Each endpoint's description says
         * which organization types it supports.
         */
        @JvmStatic
        fun ofOrganizationTypeNotSupported(
            organizationTypeNotSupported: OrganizationTypeNotSupportedErrorDetails
        ) = ErrorDetails(organizationTypeNotSupported = organizationTypeNotSupported)

        /**
         * The endpoint serves only organizations that belong to a parent organization, and this
         * organization belongs to none.
         */
        @JvmStatic
        fun ofParentOrganizationRequired(
            parentOrganizationRequired: ParentOrganizationRequiredErrorDetails
        ) = ErrorDetails(parentOrganizationRequired = parentOrganizationRequired)

        /** No RBAC Role with this ID was found. */
        @JvmStatic
        fun ofRbacRoleNotFound(rbacRoleNotFound: RbacRoleNotFoundErrorDetails) =
            ErrorDetails(rbacRoleNotFound = rbacRoleNotFound)

        /**
         * The request's `Content-Type` header names a charset other than UTF-8, ISO-8859-1 or
         * US-ASCII. Send the request with no charset, or with one of these.
         */
        @JvmStatic
        fun ofUnsupportedCharset(unsupportedCharset: UnsupportedCharsetErrorDetails) =
            ErrorDetails(unsupportedCharset = unsupportedCharset)

        /**
         * The marketplace already holds this name. `plugin_id` is the Plugin that holds it, and can
         * be absent.
         */
        @JvmStatic
        fun ofPluginNameTaken(pluginNameTaken: PluginNameTakenErrorDetails) =
            ErrorDetails(pluginNameTaken = pluginNameTaken)

        /**
         * One of the Plugin's skills has the name of an organization skill that this API does not
         * list. `skill_name` is that name.
         */
        @JvmStatic
        fun ofSkillNameTaken(skillNameTaken: SkillNameTakenErrorDetails) =
            ErrorDetails(skillNameTaken = skillNameTaken)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofSkillNameTaken] variant is built
         * from the given required [skillName].
         */
        @JvmStatic
        fun ofSkillNameTaken(skillName: String) =
            ofSkillNameTaken(SkillNameTakenErrorDetails.of(skillName))

        /**
         * The Plugin version was stored but is not yet usable in claude.ai. `plugin_id` and
         * `plugin_version_id` identify what was stored.
         */
        @JvmStatic
        fun ofRegistrationPending(registrationPending: RegistrationPendingErrorDetails) =
            ErrorDetails(registrationPending = registrationPending)

        /**
         * The version in `plugin_version_id` did not pass its content scan, so it cannot be served.
         */
        @JvmStatic
        fun ofScanFailed(scanFailed: ScanFailedErrorDetails) = ErrorDetails(scanFailed = scanFailed)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofScanFailed] variant is built
         * from the given required [pluginVersionId].
         */
        @JvmStatic
        fun ofScanFailed(pluginVersionId: String) =
            ofScanFailed(ScanFailedErrorDetails.of(pluginVersionId))

        /**
         * The content scan of the version in `plugin_version_id` is still running. Retry once the
         * scan finishes.
         */
        @JvmStatic
        fun ofScanPending(scanPending: ScanPendingErrorDetails) =
            ErrorDetails(scanPending = scanPending)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofScanPending] variant is built
         * from the given required [pluginVersionId].
         */
        @JvmStatic
        fun ofScanPending(pluginVersionId: String) =
            ofScanPending(ScanPendingErrorDetails.of(pluginVersionId))

        /**
         * The model does not accept the name of an MCP server that the request names, in
         * `mcp_servers` or in an `mcp_tool_use` block. Rename the server everywhere the request
         * names it, then retry.
         */
        @JvmStatic
        fun ofMcpServerNameInvalid(mcpServerNameInvalid: BetaMcpServerNameInvalidErrorDetails) =
            ErrorDetails(mcpServerNameInvalid = mcpServerNameInvalid)

        /**
         * The request differs from the paused request in a field that it must keep, or the blocks
         * you appended are not the complete blocks returned before the pause. The message names the
         * first field that differs. Send the same value, or the complete blocks.
         */
        @JvmStatic
        fun ofResumptionRequestChanged(
            resumptionRequestChanged: BetaResumptionRequestChangedErrorDetails
        ) = ErrorDetails(resumptionRequestChanged = resumptionRequestChanged)

        /**
         * `resumption.token` is malformed or was not issued by Anthropic. Send the token from the
         * paused response, unchanged.
         */
        @JvmStatic
        fun ofResumptionTokenInvalid(
            resumptionTokenInvalid: BetaResumptionTokenInvalidErrorDetails
        ) = ErrorDetails(resumptionTokenInvalid = resumptionTokenInvalid)

        /**
         * With `resumption` enabled, only a token can continue this response. Send the token from
         * the paused response. If it has no token, start a new turn or disable `resumption`.
         */
        @JvmStatic
        fun ofResumptionTokenRequired(
            resumptionTokenRequired: BetaResumptionTokenRequiredErrorDetails
        ) = ErrorDetails(resumptionTokenRequired = resumptionTokenRequired)

        /**
         * The request could not continue from `resumption.token`. To start a new turn, remove the
         * token and the blocks you appended, or on a Thread, create a new Thread.
         */
        @JvmStatic
        fun ofResumptionTokenUnusable(
            resumptionTokenUnusable: BetaResumptionTokenUnusableErrorDetails
        ) = ErrorDetails(resumptionTokenUnusable = resumptionTokenUnusable)

        /**
         * An admin of the organization has turned off MCP servers in the Console, so the request
         * cannot use `mcp_servers`.
         */
        @JvmStatic
        fun ofOrganizationMcpServersDisabled(
            organizationMcpServersDisabled: BetaOrganizationMcpServersDisabledErrorDetails
        ) = ErrorDetails(organizationMcpServersDisabled = organizationMcpServersDisabled)

        /**
         * The server cannot check `resumption.token`, for a temporary reason. The token stays
         * usable. Send the same request again.
         */
        @JvmStatic
        fun ofResumptionTokenCheckUnavailable(
            resumptionTokenCheckUnavailable: BetaResumptionTokenCheckUnavailableErrorDetails
        ) = ErrorDetails(resumptionTokenCheckUnavailable = resumptionTokenCheckUnavailable)

        /**
         * Anthropic has turned off creating environments for this organization. Existing
         * environments still work.
         */
        @JvmStatic
        fun ofEnvironmentCreateDisabled(
            environmentCreateDisabled: BetaEnvironmentCreateDisabledErrorDetails
        ) = ErrorDetails(environmentCreateDisabled = environmentCreateDisabled)

        /** The environment is archived, so it cannot be updated. */
        @JvmStatic
        fun ofEnvironmentArchived(environmentArchived: BetaEnvironmentArchivedErrorDetails) =
            ErrorDetails(environmentArchived = environmentArchived)

        /**
         * `config.type` differs from the environment's stored type, which cannot change after
         * creation.
         */
        @JvmStatic
        fun ofInvalidConfigTypeChange(
            invalidConfigTypeChange: BetaInvalidConfigTypeChangeErrorDetails
        ) = ErrorDetails(invalidConfigTypeChange = invalidConfigTypeChange)

        /**
         * Anthropic has turned off updating environments for this organization. Existing
         * environments still work as they are.
         */
        @JvmStatic
        fun ofEnvironmentUpdateDisabled(
            environmentUpdateDisabled: BetaEnvironmentUpdateDisabledErrorDetails
        ) = ErrorDetails(environmentUpdateDisabled = environmentUpdateDisabled)

        /**
         * `expected_last_heartbeat` does not match the stored heartbeat, so another worker may hold
         * the lease.
         */
        @JvmStatic
        fun ofHeartbeatPreconditionFailed(
            heartbeatPreconditionFailed: BetaHeartbeatPreconditionFailedErrorDetails
        ) = ErrorDetails(heartbeatPreconditionFailed = heartbeatPreconditionFailed)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofHeartbeatPreconditionFailed]
         * variant is built from the given required [currentState].
         */
        @JvmStatic
        fun ofHeartbeatPreconditionFailed(currentState: BetaWorkLeaseState) =
            ofHeartbeatPreconditionFailed(
                BetaHeartbeatPreconditionFailedErrorDetails.of(currentState)
            )

        /**
         * `metadata` has too many keys, a key or value that is too long, or a reserved key. The
         * message names each problem.
         */
        @JvmStatic
        fun ofInvalidMetadata(invalidMetadata: BetaInvalidMetadataErrorDetails) =
            ErrorDetails(invalidMetadata = invalidMetadata)

        /**
         * One of the organization's approvals from Anthropic could not be read right now, so
         * nothing was done. Retry, after the `Retry-After` delay if the response gives one.
         */
        @JvmStatic
        fun ofAuthorizationCheckUnavailable(
            authorizationCheckUnavailable: BetaAuthorizationCheckUnavailableErrorDetails
        ) = ErrorDetails(authorizationCheckUnavailable = authorizationCheckUnavailable)

        /** No version of an eligibility list that the organization can read has this ID. */
        @JvmStatic
        fun ofEligibilityListNotFound(
            eligibilityListNotFound: BetaEligibilityListNotFoundErrorDetails
        ) = ErrorDetails(eligibilityListNotFound = eligibilityListNotFound)

        /** The version's file has been retired. List the versions again and download the newest. */
        @JvmStatic
        fun ofEligibilityListFileRetired(
            eligibilityListFileRetired: BetaEligibilityListFileRetiredErrorDetails
        ) = ErrorDetails(eligibilityListFileRetired = eligibilityListFileRetired)

        /**
         * Anthropic has not approved External Storage for the organization, for the Workspace or,
         * for storage bound to a user profile, for that user profile. Contact your Anthropic
         * account team.
         */
        @JvmStatic
        fun ofGrantRequired(grantRequired: BetaGrantRequiredErrorDetails) =
            ErrorDetails(grantRequired = grantRequired)

        /**
         * The feature isn't offered to this organization. The error's `message` names the kind of
         * organization or, when it names none, says to contact your Anthropic account team.
         */
        @JvmStatic
        fun ofOrganizationNotEligible(
            organizationNotEligible: BetaOrganizationNotEligibleErrorDetails
        ) = ErrorDetails(organizationNotEligible = organizationNotEligible)

        /**
         * The request can't use External Storage on this cloud provider. The error's message says
         * why.
         */
        @JvmStatic
        fun ofProviderNotAllowed(providerNotAllowed: BetaProviderNotAllowedErrorDetails) =
            ErrorDetails(providerNotAllowed = providerNotAllowed)

        /** `provider_config.region` is not a region where External Storage is available. */
        @JvmStatic
        fun ofUnsupportedRegion(unsupportedRegion: BetaUnsupportedRegionErrorDetails) =
            ErrorDetails(unsupportedRegion = unsupportedRegion)

        /**
         * The organization already has External Storage for this bucket that it has not deleted.
         * List the organization's External Storage to find it.
         */
        @JvmStatic
        fun ofStorageAlreadyRegistered(
            storageAlreadyRegistered: BetaStorageAlreadyRegisteredErrorDetails
        ) = ErrorDetails(storageAlreadyRegistered = storageAlreadyRegistered)

        /**
         * On Claude Platform on AWS, the External Storage ID in the request is neither a bucket ARN
         * nor an `estrg_` ID, or is the `estrg_` ID of AWS storage. Name AWS storage by its bucket
         * ARN, `arn:<partition>:s3:::<bucket_name>`, which responses return as its `id`.
         */
        @JvmStatic
        fun ofInvalidStorageArn(invalidStorageArn: BetaInvalidStorageArnErrorDetails) =
            ErrorDetails(invalidStorageArn = invalidStorageArn)

        /**
         * The External Storage is `active` or `draining`, so this delete didn't erase it. The
         * message says what to do next. On `draining` storage this delete may have started a
         * removal that can't be undone: get the storage and read `status.removal_started`.
         */
        @JvmStatic
        fun ofExternalStorageInUse(externalStorageInUse: BetaExternalStorageInUseErrorDetails) =
            ErrorDetails(externalStorageInUse = externalStorageInUse)

        /**
         * The External Storage can't be deleted while an Enterprise Frontier Safeguards workspace
         * policy lists it as allowed storage.
         */
        @JvmStatic
        fun ofExternalStorageInWorkspacePolicy(
            externalStorageInWorkspacePolicy: BetaExternalStorageInWorkspacePolicyErrorDetails
        ) = ErrorDetails(externalStorageInWorkspacePolicy = externalStorageInWorkspacePolicy)

        /**
         * The External Storage failed verification, so the request changed nothing. `failed_checks`
         * lists what to fix.
         */
        @JvmStatic
        fun ofStorageVerificationFailed(
            storageVerificationFailed: BetaStorageVerificationFailedErrorDetails
        ) = ErrorDetails(storageVerificationFailed = storageVerificationFailed)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofStorageVerificationFailed]
         * variant is built from the given required [failedChecks].
         */
        @JvmStatic
        fun ofStorageVerificationFailed(failedChecks: List<BetaExternalStorageFailedCheck>) =
            ofStorageVerificationFailed(BetaStorageVerificationFailedErrorDetails.of(failedChecks))

        /**
         * The organization has no active External Key with this ID. The message names the field.
         */
        @JvmStatic
        fun ofExternalKeyNotFound(externalKeyNotFound: BetaExternalKeyNotFoundErrorDetails) =
            ErrorDetails(externalKeyNotFound = externalKeyNotFound)

        /**
         * The External Key is held by a key management service that this endpoint does not take.
         * The message names the field and the service it takes.
         */
        @JvmStatic
        fun ofExternalKeyProviderMismatch(
            externalKeyProviderMismatch: BetaExternalKeyProviderMismatchErrorDetails
        ) = ErrorDetails(externalKeyProviderMismatch = externalKeyProviderMismatch)

        /**
         * The organization has not proved that it owns the Google Cloud project that holds the key
         * or bucket. The message names the field.
         */
        @JvmStatic
        fun ofGcpProjectNotVerified(gcpProjectNotVerified: BetaGcpProjectNotVerifiedErrorDetails) =
            ErrorDetails(gcpProjectNotVerified = gcpProjectNotVerified)

        /**
         * The request names a region code that the control does not take from this organization.
         * The message names the field.
         */
        @JvmStatic
        fun ofRegionNotSupported(regionNotSupported: BetaRegionNotSupportedErrorDetails) =
            ErrorDetails(regionNotSupported = regionNotSupported)

        /**
         * Anthropic has not approved keeping data in a customer-owned storage bucket for the
         * organization, project or user profile this request applies to, or has paused or withdrawn
         * its approval. If you did not expect this, contact Anthropic.
         */
        @JvmStatic
        fun ofStorageNotApproved(storageNotApproved: BetaStorageNotApprovedErrorDetails) =
            ErrorDetails(storageNotApproved = storageNotApproved)

        /**
         * Another organization has data controls turned on for this Google Cloud project, or turned
         * them off recently. The message says how long to wait.
         */
        @JvmStatic
        fun ofGcpProjectControlledByAnotherOrganization(
            gcpProjectControlledByAnotherOrganization:
                BetaGcpProjectControlledByAnotherOrganizationErrorDetails
        ) =
            ErrorDetails(
                gcpProjectControlledByAnotherOrganization =
                    gcpProjectControlledByAnotherOrganization
            )

        /** The bucket is already in use, or was in use recently. Name a different bucket. */
        @JvmStatic
        fun ofStorageInUse(storageInUse: BetaStorageInUseErrorDetails) =
            ErrorDetails(storageInUse = storageInUse)

        /**
         * The member is the organization's primary owner, whom no API key or token can sign out.
         */
        @JvmStatic
        fun ofCannotSignOutPrimaryOwner(
            cannotSignOutPrimaryOwner: BetaCannotSignOutPrimaryOwnerErrorDetails
        ) = ErrorDetails(cannotSignOutPrimaryOwner = cannotSignOutPrimaryOwner)

        /** The member is the user the API key or token belongs to. */
        @JvmStatic
        fun ofCannotSignOutSelf(cannotSignOutSelf: BetaCannotSignOutSelfErrorDetails) =
            ErrorDetails(cannotSignOutSelf = cannotSignOutSelf)

        /**
         * The beta that the endpoint requires is not enabled for the organization. The message
         * names the beta value.
         */
        @JvmStatic
        fun ofOrganizationNotEnrolledInBeta(
            organizationNotEnrolledInBeta: BetaOrganizationNotEnrolledInBetaErrorDetails
        ) = ErrorDetails(organizationNotEnrolledInBeta = organizationNotEnrolledInBeta)

        /**
         * The member has the `managed` role, and this API key or token cannot sign them out. The
         * error message says which keys and tokens can.
         */
        @JvmStatic
        fun ofCannotSignOutManagedMember(
            cannotSignOutManagedMember: BetaCannotSignOutManagedMemberErrorDetails
        ) = ErrorDetails(cannotSignOutManagedMember = cannotSignOutManagedMember)

        /**
         * The member is a membership admin, and the person the API key or token belongs to is not
         * allowed to sign out membership admins.
         */
        @JvmStatic
        fun ofCannotSignOutMembershipAdmin(
            cannotSignOutMembershipAdmin: BetaCannotSignOutMembershipAdminErrorDetails
        ) = ErrorDetails(cannotSignOutMembershipAdmin = cannotSignOutMembershipAdmin)

        /**
         * The member is an owner or has owner permissions, and this API key or token cannot sign
         * them out. In a Claude Enterprise organization, an API key with the `write:members` scope
         * can.
         */
        @JvmStatic
        fun ofCannotSignOutOwner(cannotSignOutOwner: BetaCannotSignOutOwnerErrorDetails) =
            ErrorDetails(cannotSignOutOwner = cannotSignOutOwner)

        /**
         * This OAuth token cannot sign out a membership admin or a member whose roles grant owner,
         * user management, or identity and access management.
         */
        @JvmStatic
        fun ofCannotSignOutPrivilegedMember(
            cannotSignOutPrivilegedMember: BetaCannotSignOutPrivilegedMemberErrorDetails
        ) = ErrorDetails(cannotSignOutPrivilegedMember = cannotSignOutPrivilegedMember)

        /**
         * Turning human review off needs Anthropic's approval for the organization, and the
         * organization doesn't have it. Contact Anthropic support to request approval.
         */
        @JvmStatic
        fun ofApprovalRequired(approvalRequired: BetaApprovalRequiredErrorDetails) =
            ErrorDetails(approvalRequired = approvalRequired)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofApprovalRequired] variant is
         * built from the given required [field].
         */
        @JvmStatic
        fun ofApprovalRequired(field: String) =
            ofApprovalRequired(BetaApprovalRequiredErrorDetails.of(field))

        /**
         * External Storage isn't available for this Workspace, so only `internal` storage is
         * accepted. The error's `message` says why.
         */
        @JvmStatic
        fun ofExternalStorageNotAvailable(
            externalStorageNotAvailable: BetaExternalStorageNotAvailableErrorDetails
        ) = ErrorDetails(externalStorageNotAvailable = externalStorageNotAvailable)

        /**
         * Human review can't be set as requested on this Workspace, so the request changed nothing.
         * The error's `message` says what to do instead.
         */
        @JvmStatic
        fun ofHumanReviewNotAvailable(
            humanReviewNotAvailable: BetaHumanReviewNotAvailableErrorDetails
        ) = ErrorDetails(humanReviewNotAvailable = humanReviewNotAvailable)

        /**
         * The request would leave the Workspace with `inference_data_privacy.safeguards_storage`
         * set to External Storage and `inference_data_privacy.human_review` enabled. Anthropic
         * doesn't offer human review of data in a customer's own storage. Set `human_review` to
         * `disabled`, or `safeguards_storage` to `internal`.
         */
        @JvmStatic
        fun ofHumanReviewOnWithExternalStorage(
            humanReviewOnWithExternalStorage: BetaHumanReviewOnWithExternalStorageErrorDetails
        ) = ErrorDetails(humanReviewOnWithExternalStorage = humanReviewOnWithExternalStorage)

        /**
         * Anthropic has no room for this External Storage at the moment. Contact your Anthropic
         * account team.
         */
        @JvmStatic
        fun ofStorageCapacityReached(
            storageCapacityReached: BetaStorageCapacityReachedErrorDetails
        ) = ErrorDetails(storageCapacityReached = storageCapacityReached)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofStorageCapacityReached] variant
         * is built from the given required [field].
         */
        @JvmStatic
        fun ofStorageCapacityReached(field: String) =
            ofStorageCapacityReached(BetaStorageCapacityReachedErrorDetails.of(field))

        /**
         * This External Storage can't be attached to the setting named in `field`. The error's
         * `message` says why.
         */
        @JvmStatic
        fun ofStorageNotAttachable(storageNotAttachable: BetaStorageNotAttachableErrorDetails) =
            ErrorDetails(storageNotAttachable = storageNotAttachable)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofStorageNotAttachable] variant is
         * built from the given required [field].
         */
        @JvmStatic
        fun ofStorageNotAttachable(field: String) =
            ofStorageNotAttachable(BetaStorageNotAttachableErrorDetails.of(field))

        /**
         * The request would leave the Workspace with `inference_data_privacy.human_review` disabled
         * and `inference_data_privacy.transcripts_storage` not set to External Storage. With human
         * review disabled, the organization reviews its own flagged requests, and for this
         * Workspace it can receive them only in that storage.
         */
        @JvmStatic
        fun ofTranscriptsStorageRequired(
            transcriptsStorageRequired: BetaTranscriptsStorageRequiredErrorDetails
        ) = ErrorDetails(transcriptsStorageRequired = transcriptsStorageRequired)

        /**
         * The Workspace has reached its limit of 100 different External Storage resources attached
         * over its lifetime. Detached storage counts toward the limit until it is deleted.
         */
        @JvmStatic
        fun ofStorageAttachLimitReached(
            storageAttachLimitReached: BetaStorageAttachLimitReachedErrorDetails
        ) = ErrorDetails(storageAttachLimitReached = storageAttachLimitReached)

        /**
         * This storage is bound to a different user profile from storage the Workspace has
         * attached, or from active or draining storage it once had for safeguards data. Detaching
         * storage the Workspace uses only for transcripts clears this. Detaching safeguards storage
         * doesn't, so use a new Workspace instead.
         */
        @JvmStatic
        fun ofStorageProfileStillRequired(
            storageProfileStillRequired: BetaStorageProfileStillRequiredErrorDetails
        ) = ErrorDetails(storageProfileStillRequired = storageProfileStillRequired)

        /**
         * Another request changed this storage setting while this one was running, so this request
         * left it as it is. Read the Workspace and send the request again if you still want the
         * change.
         */
        @JvmStatic
        fun ofStorageChangedConcurrently(
            storageChangedConcurrently: BetaStorageChangedConcurrentlyErrorDetails
        ) = ErrorDetails(storageChangedConcurrently = storageChangedConcurrently)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofStorageChangedConcurrently]
         * variant is built from the given required [field].
         */
        @JvmStatic
        fun ofStorageChangedConcurrently(field: String) =
            ofStorageChangedConcurrently(BetaStorageChangedConcurrentlyErrorDetails.of(field))

        /**
         * Another request changed the Workspace, so this request left the setting named in `field`
         * as it is. The error's `message` says which of this request's other changes are in place.
         * Read the Workspace and send the request again if you still want the change.
         */
        @JvmStatic
        fun ofWorkspaceChangedConcurrently(
            workspaceChangedConcurrently: BetaWorkspaceChangedConcurrentlyErrorDetails
        ) = ErrorDetails(workspaceChangedConcurrently = workspaceChangedConcurrently)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofWorkspaceChangedConcurrently]
         * variant is built from the given required [field].
         */
        @JvmStatic
        fun ofWorkspaceChangedConcurrently(field: BetaWorkspaceChangedConcurrentlyField) =
            ofWorkspaceChangedConcurrently(BetaWorkspaceChangedConcurrentlyErrorDetails.of(field))

        /**
         * The organization's IP allowlist is enforced, and the request came from an address outside
         * it or from an unknown address.
         */
        @JvmStatic
        fun ofIpNotInAllowedRange(ipNotInAllowedRange: BetaIpNotInAllowedRangeErrorDetails) =
            ErrorDetails(ipNotInAllowedRange = ipNotInAllowedRange)

        /**
         * The list cannot be empty while it is enforced. Add a range, or turn enforcement off
         * first.
         */
        @JvmStatic
        fun ofIpAllowlistCannotRemoveLastRange(
            ipAllowlistCannotRemoveLastRange: BetaIpAllowlistCannotRemoveLastRangeErrorDetails
        ) = ErrorDetails(ipAllowlistCannotRemoveLastRange = ipAllowlistCannotRemoveLastRange)

        /** Two elements of `ip_ranges` are the same network. */
        @JvmStatic
        fun ofIpAllowlistDuplicateRange(
            ipAllowlistDuplicateRange: BetaIpAllowlistDuplicateRangeErrorDetails
        ) = ErrorDetails(ipAllowlistDuplicateRange = ipAllowlistDuplicateRange)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofIpAllowlistDuplicateRange]
         * variant is built from the given required [ipRange].
         */
        @JvmStatic
        fun ofIpAllowlistDuplicateRange(ipRange: String) =
            ofIpAllowlistDuplicateRange(BetaIpAllowlistDuplicateRangeErrorDetails.of(ipRange))

        /** A range the request adds is broader than the API accepts. */
        @JvmStatic
        fun ofIpAllowlistRangeTooBroad(
            ipAllowlistRangeTooBroad: BetaIpAllowlistRangeTooBroadErrorDetails
        ) = ErrorDetails(ipAllowlistRangeTooBroad = ipAllowlistRangeTooBroad)

        /**
         * The request adds and removes more ranges than one request can. Make the change over
         * several requests.
         */
        @JvmStatic
        fun ofIpAllowlistTooManyChanges(
            ipAllowlistTooManyChanges: BetaIpAllowlistTooManyChangesErrorDetails
        ) = ErrorDetails(ipAllowlistTooManyChanges = ipAllowlistTooManyChanges)

        /** The list would grow past the most ranges it can hold. */
        @JvmStatic
        fun ofIpAllowlistTooManyRanges(
            ipAllowlistTooManyRanges: BetaIpAllowlistTooManyRangesErrorDetails
        ) = ErrorDetails(ipAllowlistTooManyRanges = ipAllowlistTooManyRanges)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofIpAllowlistTooManyRanges]
         * variant is built from the given required [maxRanges].
         */
        @JvmStatic
        fun ofIpAllowlistTooManyRanges(maxRanges: Long) =
            ofIpAllowlistTooManyRanges(BetaIpAllowlistTooManyRangesErrorDetails.of(maxRanges))

        /** The list is enforced, and the new list leaves out the address the request came from. */
        @JvmStatic
        fun ofIpAllowlistWouldLockOut(
            ipAllowlistWouldLockOut: BetaIpAllowlistWouldLockOutErrorDetails
        ) = ErrorDetails(ipAllowlistWouldLockOut = ipAllowlistWouldLockOut)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofIpAllowlistWouldLockOut] variant
         * is built from the given required [currentIp].
         */
        @JvmStatic
        fun ofIpAllowlistWouldLockOut(currentIp: String) =
            ofIpAllowlistWouldLockOut(BetaIpAllowlistWouldLockOutErrorDetails.of(currentIp))

        /**
         * Anthropic sets this organization's IP allowlist, so only Anthropic support can change it.
         */
        @JvmStatic
        fun ofIpAllowlistChangesDisabled(
            ipAllowlistChangesDisabled: BetaIpAllowlistChangesDisabledErrorDetails
        ) = ErrorDetails(ipAllowlistChangesDisabled = ipAllowlistChangesDisabled)

        /**
         * Other changes to the organization were in progress, so nothing was saved. Repeat the
         * request.
         */
        @JvmStatic
        fun ofIpAllowlistBusy(ipAllowlistBusy: BetaIpAllowlistBusyErrorDetails) =
            ErrorDetails(ipAllowlistBusy = ipAllowlistBusy)

        /**
         * The list has changed since `ip_ranges_version` was read, so nothing was saved. Read the
         * list again.
         */
        @JvmStatic
        fun ofIpAllowlistVersionMismatch(
            ipAllowlistVersionMismatch: BetaIpAllowlistVersionMismatchErrorDetails
        ) = ErrorDetails(ipAllowlistVersionMismatch = ipAllowlistVersionMismatch)

        /**
         * The requested page of the report has more usage than one page can hold. Send a lower
         * `limit` and page through the rest.
         */
        @JvmStatic
        fun ofReportPageTooLarge(reportPageTooLarge: BetaReportPageTooLargeErrorDetails) =
            ErrorDetails(reportPageTooLarge = reportPageTooLarge)

        /**
         * A day in the report has usage in more groups than the report can return. The error
         * message names the endpoint to use instead.
         */
        @JvmStatic
        fun ofTooManyReportGroups(tooManyReportGroups: BetaTooManyReportGroupsErrorDetails) =
            ErrorDetails(tooManyReportGroups = tooManyReportGroups)

        /**
         * The organization cannot retrieve, set or delete spend limits with an Admin API
         * credential.
         */
        @JvmStatic
        fun ofSpendLimitsAdminApiWritesNotEnabled(
            spendLimitsAdminApiWritesNotEnabled: BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails
        ) = ErrorDetails(spendLimitsAdminApiWritesNotEnabled = spendLimitsAdminApiWritesNotEnabled)

        /**
         * The organization has more connectors than this endpoint can list or, with the `enabled`
         * filter, more connector tool restrictions than it can filter by, and retrying will not
         * help. The message says whether listing without `enabled` will.
         */
        @JvmStatic
        fun ofTooManyConnectors(tooManyConnectors: BetaTooManyConnectorsErrorDetails) =
            ErrorDetails(tooManyConnectors = tooManyConnectors)

        /**
         * There are more connector requests than this endpoint can read in one call, and retrying
         * will not help. The message says which filter, if any, narrows the call.
         */
        @JvmStatic
        fun ofTooManyConnectorRequests(
            tooManyConnectorRequests: BetaTooManyConnectorRequestsErrorDetails
        ) = ErrorDetails(tooManyConnectorRequests = tooManyConnectorRequests)

        /**
         * The organization enabled this connector earlier and has since removed it, and only an
         * owner in claude.ai can enable it again, which approves the Connector Request.
         */
        @JvmStatic
        fun ofConnectorPreviouslyRemoved(
            connectorPreviouslyRemoved: BetaConnectorPreviouslyRemovedErrorDetails
        ) = ErrorDetails(connectorPreviouslyRemoved = connectorPreviouslyRemoved)

        /**
         * The Connector Request was denied and no member is waiting on it, so it cannot be
         * approved. Enable the connector in claude.ai's settings, or remove any Connector Request
         * Block and approve after a member asks again.
         */
        @JvmStatic
        fun ofConnectorRequestDenied(
            connectorRequestDenied: BetaConnectorRequestDeniedErrorDetails
        ) = ErrorDetails(connectorRequestDenied = connectorRequestDenied)

        /**
         * Enabling the connector needs input that only claude.ai's settings can take, so it cannot
         * be enabled through this API. An owner who enables it in claude.ai approves the Connector
         * Request.
         */
        @JvmStatic
        fun ofConnectorRequiresSetup(
            connectorRequiresSetup: BetaConnectorRequiresSetupErrorDetails
        ) = ErrorDetails(connectorRequiresSetup = connectorRequiresSetup)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofConnectorRequiresSetup] variant
         * is built from the given required [setup].
         */
        @JvmStatic
        fun ofConnectorRequiresSetup(setup: BetaConnectorRequiresSetupErrorDetails.Setup) =
            ofConnectorRequiresSetup(BetaConnectorRequiresSetupErrorDetails.of(setup))

        /**
         * The connector cannot be enabled for the organization, through this API or in claude.ai:
         * for example, the connector directory no longer lists it or does not offer it to the
         * organization. Deny the Connector Request so that the members waiting on it are answered.
         */
        @JvmStatic
        fun ofConnectorUnavailable(connectorUnavailable: BetaConnectorUnavailableErrorDetails) =
            ErrorDetails(connectorUnavailable = connectorUnavailable)

        /**
         * The organization must accept legal terms each time it enables a connector, which only a
         * signed-in owner can do, so the connector cannot be enabled through this API. An owner who
         * enables it in claude.ai approves the Connector Request.
         */
        @JvmStatic
        fun ofLegalAttestationRequired(
            legalAttestationRequired: BetaLegalAttestationRequiredErrorDetails
        ) = ErrorDetails(legalAttestationRequired = legalAttestationRequired)

        /**
         * The connector was enabled and the Connector Request approved, but its Connector Request
         * Block could not be removed. Repeat the request, or delete the block, to finish.
         */
        @JvmStatic
        fun ofBlockNotRemoved(blockNotRemoved: BetaBlockNotRemovedErrorDetails) =
            ErrorDetails(blockNotRemoved = blockNotRemoved)

        /**
         * The Connector Request is already approved and no member is waiting on it, so it cannot be
         * denied. Set a Connector Request Block if members should not be able to ask for the
         * connector again.
         */
        @JvmStatic
        fun ofConnectorRequestApproved(
            connectorRequestApproved: BetaConnectorRequestApprovedErrorDetails
        ) = ErrorDetails(connectorRequestApproved = connectorRequestApproved)

        /**
         * The members waiting on the connector were denied, but the Connector Request Block could
         * not be recorded. Repeat the request to finish.
         */
        @JvmStatic
        fun ofBlockNotRecorded(blockNotRecorded: BetaBlockNotRecordedErrorDetails) =
            ErrorDetails(blockNotRecorded = blockNotRecorded)

        /**
         * The tag key accepts any value, so this API does not list its values or add values to it.
         * An owner can switch it to a list in claude.ai's settings.
         */
        @JvmStatic
        fun ofTagKeyNotList(tagKeyNotList: BetaTagKeyNotListErrorDetails) =
            ErrorDetails(tagKeyNotList = tagKeyNotList)

        /**
         * A tag value is not a string of 1 to 256 characters with no leading or trailing
         * whitespace, no `anthropic:` prefix in any letter case, and no control, line-break,
         * invisible or blank-looking characters. A project's tags also take `null`, which removes a
         * key's value.
         */
        @JvmStatic
        fun ofInvalidTagValue(invalidTagValue: BetaInvalidTagValueErrorDetails) =
            ErrorDetails(invalidTagValue = invalidTagValue)

        /**
         * The tag key is archived. Values cannot be added to it, and a project's value for it can
         * only be removed or sent back unchanged.
         */
        @JvmStatic
        fun ofTagKeyArchived(tagKeyArchived: BetaTagKeyArchivedErrorDetails) =
            ErrorDetails(tagKeyArchived = tagKeyArchived)

        /**
         * The tag key already has the maximum number of active values on its list. Archive values
         * in claude.ai's settings first.
         */
        @JvmStatic
        fun ofTooManyListedTagValues(
            tooManyListedTagValues: BetaTooManyListedTagValuesErrorDetails
        ) = ErrorDetails(tooManyListedTagValues = tooManyListedTagValues)

        /**
         * The tag key accepts any value except the archived values on its list, and this is one of
         * them, so only a project that already has it can keep it. Use another value.
         */
        @JvmStatic
        fun ofTagValueArchived(tagValueArchived: BetaTagValueArchivedErrorDetails) =
            ErrorDetails(tagValueArchived = tagValueArchived)

        /**
         * The tag key accepts only its active listed values, or the value the project already has.
         * Add the value to the list first; an archived value must be made active again in
         * claude.ai's settings.
         */
        @JvmStatic
        fun ofTagValueNotOnList(tagValueNotOnList: BetaTagValueNotOnListErrorDetails) =
            ErrorDetails(tagValueNotOnList = tagValueNotOnList)

        /**
         * The tag key accepts any value and has reached its limit of different values that are not
         * on its list. Use a value it has had before, use another tag key, or have an owner switch
         * it to a list in claude.ai's settings and add the value to the list.
         */
        @JvmStatic
        fun ofTooManyUnlistedTagValues(
            tooManyUnlistedTagValues: BetaTooManyUnlistedTagValuesErrorDetails
        ) = ErrorDetails(tooManyUnlistedTagValues = tooManyUnlistedTagValues)

        /**
         * A key in `tags` does not exactly match the name of one of the organization's tag keys
         * (case-sensitive).
         */
        @JvmStatic
        fun ofUnknownTagKey(unknownTagKey: BetaUnknownTagKeyErrorDetails) =
            ErrorDetails(unknownTagKey = unknownTagKey)

        /**
         * The request body did not finish arriving in time, so nothing was done. Send a smaller
         * body, or send it over a faster connection.
         */
        @JvmStatic
        fun ofRequestBodyTimeout(requestBodyTimeout: BetaRequestBodyTimeoutErrorDetails) =
            ErrorDetails(requestBodyTimeout = requestBodyTimeout)

        /**
         * The organization has reached its limit of settings documents, counting unused ones. An
         * owner can remove unused documents in claude.ai. Deleting a group's settings or clearing
         * the default settings also frees a document, if nothing else uses it. None of these works
         * once the organization has also reached its settings history limit.
         */
        @JvmStatic
        fun ofSettingsDocumentLimitExceeded(
            settingsDocumentLimitExceeded: BetaSettingsDocumentLimitExceededErrorDetails
        ) = ErrorDetails(settingsDocumentLimitExceeded = settingsDocumentLimitExceeded)

        /**
         * The organization has reached its settings history limit, a cap on stored versions of its
         * settings documents. Nothing in the API or claude.ai lowers the count, so contact support.
         * Creating or deleting group settings, creating or clearing the default settings, and
         * reordering are refused. Changing the mode still works, unless it would copy the
         * organization settings into a new default.
         */
        @JvmStatic
        fun ofSettingsHistoryLimitExceeded(
            settingsHistoryLimitExceeded: BetaSettingsHistoryLimitExceededErrorDetails
        ) = ErrorDetails(settingsHistoryLimitExceeded = settingsHistoryLimitExceeded)

        /**
         * This stored settings document currently cannot be read or replaced. Contact support, or,
         * if you no longer need these settings, delete the group's settings or clear the default.
         */
        @JvmStatic
        fun ofCmekFeatureUnsupported(
            cmekFeatureUnsupported: BetaCmekFeatureUnsupportedErrorDetails
        ) = ErrorDetails(cmekFeatureUnsupported = cmekFeatureUnsupported)

        /** This RBAC Group has no Claude Code managed settings. */
        @JvmStatic
        fun ofRbacGroupManagedSettingsNotFound(
            rbacGroupManagedSettingsNotFound: BetaRbacGroupManagedSettingsNotFoundErrorDetails
        ) = ErrorDetails(rbacGroupManagedSettingsNotFound = rbacGroupManagedSettingsNotFound)

        /**
         * The RBAC Group order already has the most groups allowed. Delete another group's settings
         * first.
         */
        @JvmStatic
        fun ofRbacGroupOrderLimitExceeded(
            rbacGroupOrderLimitExceeded: BetaRbacGroupOrderLimitExceededErrorDetails
        ) = ErrorDetails(rbacGroupOrderLimitExceeded = rbacGroupOrderLimitExceeded)

        /** The RBAC Group is not one of the organization's groups. */
        @JvmStatic
        fun ofRbacGroupNotFound(rbacGroupNotFound: BetaRbacGroupNotFoundErrorDetails) =
            ErrorDetails(rbacGroupNotFound = rbacGroupNotFound)

        /**
         * The request set the channel up, and `settings` was then refused. The channel stays set up
         * with every setting unset.
         */
        @JvmStatic
        fun ofSlackChannelSetUpSettingsRefused(
            slackChannelSetUpSettingsRefused: BetaSlackChannelSetUpSettingsRefusedErrorDetails
        ) = ErrorDetails(slackChannelSetUpSettingsRefused = slackChannelSetUpSettingsRefused)

        /**
         * Returns an immutable instance of [ErrorDetails] whose
         * [ofSlackChannelSetUpSettingsRefused] variant is built from the given required
         * [slackChannelId].
         */
        @JvmStatic
        fun ofSlackChannelSetUpSettingsRefused(slackChannelId: String) =
            ofSlackChannelSetUpSettingsRefused(
                BetaSlackChannelSetUpSettingsRefusedErrorDetails.of(slackChannelId)
            )

        /**
         * The API key lacks the scope the request needs: `read:claude_tag` for a read,
         * `write:claude_tag` for a change.
         */
        @JvmStatic
        fun ofApiKeyScopeMissing(apiKeyScopeMissing: BetaApiKeyScopeMissingErrorDetails) =
            ErrorDetails(apiKeyScopeMissing = apiKeyScopeMissing)

        /** Changes through the Claude Tag API are not enabled for the organization. */
        @JvmStatic
        fun ofClaudeTagWritesNotEnabled(
            claudeTagWritesNotEnabled: BetaClaudeTagWritesNotEnabledErrorDetails
        ) = ErrorDetails(claudeTagWritesNotEnabled = claudeTagWritesNotEnabled)

        /**
         * The organization's compliance configuration does not let Claude Tag store anything new.
         */
        @JvmStatic
        fun ofComplianceConfigurationRestricted(
            complianceConfigurationRestricted: BetaComplianceConfigurationRestrictedErrorDetails
        ) = ErrorDetails(complianceConfigurationRestricted = complianceConfigurationRestricted)

        /** The credential is not a scoped API key that is bound at the organization level. */
        @JvmStatic
        fun ofOrganizationLevelScopedApiKeyRequired(
            organizationLevelScopedApiKeyRequired:
                BetaOrganizationLevelScopedApiKeyRequiredErrorDetails
        ) =
            ErrorDetails(
                organizationLevelScopedApiKeyRequired = organizationLevelScopedApiKeyRequired
            )

        /** `settings.environment_id` names no Environment within the organization's reach. */
        @JvmStatic
        fun ofEnvironmentNotFound(environmentNotFound: BetaEnvironmentNotFoundErrorDetails) =
            ErrorDetails(environmentNotFound = environmentNotFound)

        /**
         * `settings.environment_id` names no Environment within the organization's reach, and the
         * request had set the channel up by then. The channel stays set up with every setting
         * unset.
         */
        @JvmStatic
        fun ofSlackChannelSetUpEnvironmentNotFound(
            slackChannelSetUpEnvironmentNotFound:
                BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails
        ) =
            ErrorDetails(
                slackChannelSetUpEnvironmentNotFound = slackChannelSetUpEnvironmentNotFound
            )

        /**
         * Returns an immutable instance of [ErrorDetails] whose
         * [ofSlackChannelSetUpEnvironmentNotFound] variant is built from the given required
         * [slackChannelId].
         */
        @JvmStatic
        fun ofSlackChannelSetUpEnvironmentNotFound(slackChannelId: String) =
            ofSlackChannelSetUpEnvironmentNotFound(
                BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails.of(slackChannelId)
            )

        /**
         * The request set the channel up, and something else then changed the channel or removed
         * it. Nothing of `settings` was stored.
         */
        @JvmStatic
        fun ofSlackChannelSetUpSettingsConflict(
            slackChannelSetUpSettingsConflict: BetaSlackChannelSetUpSettingsConflictErrorDetails
        ) = ErrorDetails(slackChannelSetUpSettingsConflict = slackChannelSetUpSettingsConflict)

        /**
         * Returns an immutable instance of [ErrorDetails] whose
         * [ofSlackChannelSetUpSettingsConflict] variant is built from the given required
         * [slackChannelId].
         */
        @JvmStatic
        fun ofSlackChannelSetUpSettingsConflict(slackChannelId: String) =
            ofSlackChannelSetUpSettingsConflict(
                BetaSlackChannelSetUpSettingsConflictErrorDetails.of(slackChannelId)
            )

        /** The organization has reached the limit on Bundles. */
        @JvmStatic
        fun ofBundleLimitExceeded(bundleLimitExceeded: BetaBundleLimitExceededErrorDetails) =
            ErrorDetails(bundleLimitExceeded = bundleLimitExceeded)

        /**
         * The request is not supported for an organization that may use customer-managed encryption
         * keys.
         */
        @JvmStatic
        fun ofCmekNotRuledOut(cmekNotRuledOut: BetaCmekNotRuledOutErrorDetails) =
            ErrorDetails(cmekNotRuledOut = cmekNotRuledOut)

        /**
         * The request is not supported for an organization that uses customer-managed encryption
         * keys.
         */
        @JvmStatic
        fun ofCmekOperationUnsupported(
            cmekOperationUnsupported: BetaCmekOperationUnsupportedErrorDetails
        ) = ErrorDetails(cmekOperationUnsupported = cmekOperationUnsupported)

        /** Remote sessions are not enabled for the organization. */
        @JvmStatic
        fun ofRemoteSessionsNotEnabled(
            remoteSessionsNotEnabled: BetaRemoteSessionsNotEnabledErrorDetails
        ) = ErrorDetails(remoteSessionsNotEnabled = remoteSessionsNotEnabled)

        /**
         * The Bundle has an attachment this API does not support editing, so the Bundle can be
         * changed only in claude.ai.
         */
        @JvmStatic
        fun ofBundleAttachmentNotSupported(
            bundleAttachmentNotSupported: BetaBundleAttachmentNotSupportedErrorDetails
        ) = ErrorDetails(bundleAttachmentNotSupported = bundleAttachmentNotSupported)

        /** This Bundle is managed in claude.ai and can't be changed through the API. */
        @JvmStatic
        fun ofBundleOnCall(bundleOnCall: BetaBundleOnCallErrorDetails) =
            ErrorDetails(bundleOnCall = bundleOnCall)

        /**
         * The update adds an entry, and the list would hold more distinct entries than the limit.
         */
        @JvmStatic
        fun ofPluginLimitExceeded(pluginLimitExceeded: BetaPluginLimitExceededErrorDetails) =
            ErrorDetails(pluginLimitExceeded = pluginLimitExceeded)

        /** The update adds a Plugin that is not available to the organization. */
        @JvmStatic
        fun ofPluginNotAvailable(pluginNotAvailable: BetaPluginNotAvailableErrorDetails) =
            ErrorDetails(pluginNotAvailable = pluginNotAvailable)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofPluginNotAvailable] variant is
         * built from the given required [pluginIds].
         */
        @JvmStatic
        fun ofPluginNotAvailable(pluginIds: List<String>) =
            ofPluginNotAvailable(BetaPluginNotAvailableErrorDetails.of(pluginIds))

        /**
         * The update adds an entry, and the request or the Bundle would hold more than the limit.
         */
        @JvmStatic
        fun ofRepositoryLimitExceeded(
            repositoryLimitExceeded: BetaRepositoryLimitExceededErrorDetails
        ) = ErrorDetails(repositoryLimitExceeded = repositoryLimitExceeded)

        /** An added entry names nothing available to the organization. */
        @JvmStatic
        fun ofRepositoryNotAvailable(
            repositoryNotAvailable: BetaRepositoryNotAvailableErrorDetails
        ) = ErrorDetails(repositoryNotAvailable = repositoryNotAvailable)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofRepositoryNotAvailable] variant
         * is built from the given required [repositories].
         */
        @JvmStatic
        fun ofRepositoryNotAvailable(repositories: List<String>) =
            ofRepositoryNotAvailable(BetaRepositoryNotAvailableErrorDetails.of(repositories))

        /**
         * An added entry of `repositories` would raise read-only access that the Bundle grants, and
         * the request leaves `read_only_repositories` out.
         */
        @JvmStatic
        fun ofRepositoryReadOnly(repositoryReadOnly: BetaRepositoryReadOnlyErrorDetails) =
            ErrorDetails(repositoryReadOnly = repositoryReadOnly)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofRepositoryReadOnly] variant is
         * built from the given required [repositories].
         */
        @JvmStatic
        fun ofRepositoryReadOnly(repositories: List<String>) =
            ofRepositoryReadOnly(BetaRepositoryReadOnlyErrorDetails.of(repositories))

        /**
         * An added entry is a former name of a repository that is available to the organization.
         */
        @JvmStatic
        fun ofRepositoryRenamed(repositoryRenamed: BetaRepositoryRenamedErrorDetails) =
            ErrorDetails(repositoryRenamed = repositoryRenamed)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofRepositoryRenamed] variant is
         * built from the given required [currentNames].
         */
        @JvmStatic
        fun ofRepositoryRenamed(currentNames: BetaRepositoryRenamedErrorDetails.CurrentNames) =
            ofRepositoryRenamed(BetaRepositoryRenamedErrorDetails.of(currentNames))

        /**
         * An added entry of `read_only_repositories` names a repository that the Bundle grants
         * write access to, and the request leaves `repositories` out.
         */
        @JvmStatic
        fun ofRepositoryWritable(repositoryWritable: BetaRepositoryWritableErrorDetails) =
            ErrorDetails(repositoryWritable = repositoryWritable)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofRepositoryWritable] variant is
         * built from the given required [repositories].
         */
        @JvmStatic
        fun ofRepositoryWritable(repositories: List<String>) =
            ofRepositoryWritable(BetaRepositoryWritableErrorDetails.of(repositories))

        /**
         * The update lets the credential match a request that it did not match before, or changes a
         * setting in `auth`, and leaves the secret out.
         */
        @JvmStatic
        fun ofCredentialAuthRequired(
            credentialAuthRequired: BetaCredentialAuthRequiredErrorDetails
        ) = ErrorDetails(credentialAuthRequired = credentialAuthRequired)

        /** The request includes a host that no credential may reach. */
        @JvmStatic
        fun ofCredentialHostNotAllowed(
            credentialHostNotAllowed: BetaCredentialHostNotAllowedErrorDetails
        ) = ErrorDetails(credentialHostNotAllowed = credentialHostNotAllowed)

        /**
         * The organization has a network rule that blocks requests to a host in the request or
         * requires approval for them.
         */
        @JvmStatic
        fun ofCredentialHostRestricted(
            credentialHostRestricted: BetaCredentialHostRestrictedErrorDetails
        ) = ErrorDetails(credentialHostRestricted = credentialHostRestricted)

        /** The Bundle holds as many credentials as it can. Only a create returns this. */
        @JvmStatic
        fun ofCredentialLimitExceeded(
            credentialLimitExceeded: BetaCredentialLimitExceededErrorDetails
        ) = ErrorDetails(credentialLimitExceeded = credentialLimitExceeded)

        /** Another credential of the Bundle has the same `allowed_hosts` and `path_prefixes`. */
        @JvmStatic
        fun ofCredentialAlreadyExists(
            credentialAlreadyExists: BetaCredentialAlreadyExistsErrorDetails
        ) = ErrorDetails(credentialAlreadyExists = credentialAlreadyExists)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofCredentialAlreadyExists] variant
         * is built from the given required [credentialId].
         */
        @JvmStatic
        fun ofCredentialAlreadyExists(credentialId: String) =
            ofCredentialAlreadyExists(BetaCredentialAlreadyExistsErrorDetails.of(credentialId))

        /** `allowed_hosts` covers a host that a read-only credential of the Bundle also covers. */
        @JvmStatic
        fun ofCredentialHostInUse(credentialHostInUse: BetaCredentialHostInUseErrorDetails) =
            ErrorDetails(credentialHostInUse = credentialHostInUse)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofCredentialHostInUse] variant is
         * built from the given required [credentialId].
         */
        @JvmStatic
        fun ofCredentialHostInUse(credentialId: String) =
            ofCredentialHostInUse(BetaCredentialHostInUseErrorDetails.of(credentialId))

        /** The credential is read-only: it is changed in claude.ai. */
        @JvmStatic
        fun ofCredentialReadOnly(credentialReadOnly: BetaCredentialReadOnlyErrorDetails) =
            ErrorDetails(credentialReadOnly = credentialReadOnly)

        /**
         * Bundle Credentials are not enabled for the organization. An organization owner can delete
         * the credential in claude.ai.
         */
        @JvmStatic
        fun ofClaudeTagCredentialsNotEnabled(
            claudeTagCredentialsNotEnabled: BetaClaudeTagCredentialsNotEnabledErrorDetails
        ) = ErrorDetails(claudeTagCredentialsNotEnabled = claudeTagCredentialsNotEnabled)

        /** The Bundle holds as many Bundle Domains as it can. Only a create returns this. */
        @JvmStatic
        fun ofDomainLimitExceeded(domainLimitExceeded: BetaDomainLimitExceededErrorDetails) =
            ErrorDetails(domainLimitExceeded = domainLimitExceeded)

        /** Another Bundle Domain of the Bundle has the same `match` and `action`. */
        @JvmStatic
        fun ofDomainAlreadyExists(domainAlreadyExists: BetaDomainAlreadyExistsErrorDetails) =
            ErrorDetails(domainAlreadyExists = domainAlreadyExists)

        /**
         * Returns an immutable instance of [ErrorDetails] whose [ofDomainAlreadyExists] variant is
         * built from the given required [domainId].
         */
        @JvmStatic
        fun ofDomainAlreadyExists(domainId: String) =
            ofDomainAlreadyExists(BetaDomainAlreadyExistsErrorDetails.of(domainId))

        /** The Bundle Domain is read-only. */
        @JvmStatic
        fun ofDomainReadOnly(domainReadOnly: BetaDomainReadOnlyErrorDetails) =
            ErrorDetails(domainReadOnly = domainReadOnly)
    }

    /**
     * An interface that defines how to map each variant of [ErrorDetails] to a value of type [T].
     */
    interface Visitor<out T> {

        /** The tools available after a message exceed a limit on their number or their size. */
        fun visitAvailableToolsLimitExceeded(
            availableToolsLimitExceeded: AvailableToolsLimitExceededErrorDetails
        ): T

        /**
         * The API key belongs to the Claude Code workspace, and the user who created it is no
         * longer a member of the organization or of that workspace.
         */
        fun visitClaudeCodeKeyCreatorNotMember(
            claudeCodeKeyCreatorNotMember: ClaudeCodeKeyCreatorNotMemberErrorDetails
        ): T

        /**
         * The request comes from a Claude Code version older than the minimum that the requested
         * model or the organization requires. Update Claude Code, then retry.
         */
        fun visitClaudeCodeVersionTooOld(
            claudeCodeVersionTooOld: ClaudeCodeVersionTooOldErrorDetails
        ): T

        /**
         * The workspace's customer-managed encryption key is disabled or revoked. Re-enable the
         * key, then retry.
         */
        fun visitCmekKeyDisabled(cmekKeyDisabled: CmekKeyDisabledErrorDetails): T

        /**
         * The key management service's network access controls blocked the request to the
         * workspace's customer-managed encryption key. The key itself may be healthy.
         */
        fun visitCmekKeyNetworkBlocked(cmekKeyNetworkBlocked: CmekKeyNetworkBlockedErrorDetails): T

        /**
         * Anthropic has not approved customer-managed encryption keys for the organization, project
         * or user profile this request applies to, or has paused or withdrawn its approval. If you
         * did not expect this, contact Anthropic.
         */
        fun visitCmekNotApproved(cmekNotApproved: CmekNotApprovedErrorDetails): T

        /**
         * `messages` holds more than one `compaction` block with content. Send only the block the
         * conversation returned last.
         */
        fun visitCompactionBlockAmbiguous(
            compactionBlockAmbiguous: CompactionBlockAmbiguousErrorDetails
        ): T

        /**
         * The `compaction` block is not the first block of the conversation, or is in a `system`
         * message.
         */
        fun visitCompactionBlockMisplaced(
            compactionBlockMisplaced: CompactionBlockMisplacedErrorDetails
        ): T

        /** The `compaction` block's `content` differs from the text its `signature` recorded. */
        fun visitCompactionContentMismatch(
            compactionContentMismatch: CompactionContentMismatchErrorDetails
        ): T

        /** The compaction request ends on an `assistant` turn that is not finished. */
        fun visitCompactionIncompleteTurn(
            compactionIncompleteTurn: CompactionIncompleteTurnErrorDetails
        ): T

        /** `messages` holds no `user` or `assistant` content to summarize or adopt. */
        fun visitCompactionNothingToSummarize(
            compactionNothingToSummarize: CompactionNothingToSummarizeErrorDetails
        ): T

        /** The `compaction` block's `signature` does not verify. */
        fun visitCompactionSignatureInvalid(
            compactionSignatureInvalid: CompactionSignatureInvalidErrorDetails
        ): T

        /** The conversation references more distinct tools than a `compaction` block can record. */
        fun visitCompactionTooManyToolReferences(
            compactionTooManyToolReferences: CompactionTooManyToolReferencesErrorDetails
        ): T

        /**
         * The `compaction` block's `tool_changes` differs from what was returned with the block.
         */
        fun visitCompactionToolChangesMismatch(
            compactionToolChangesMismatch: CompactionToolChangesMismatchErrorDetails
        ): T

        /**
         * The longest side of one or more images in the request exceeds the image size limit. Scale
         * each image in `paths` so that neither side exceeds `max_side_length_pixels`, or remove
         * it, then retry.
         */
        fun visitImageDimensionsTooLarge(
            imageDimensionsTooLarge: ImageDimensionsTooLargeErrorDetails
        ): T

        /**
         * The request sets no `inference_geo`, and its workspace has no default inference geo that
         * the request can use. Set `inference_geo` on the request, or set the workspace's default.
         */
        fun visitInferenceGeoRequired(inferenceGeoRequired: InferenceGeoRequiredErrorDetails): T

        /**
         * One or more images or documents in the request could not be downloaded from their URLs,
         * and trying again is not expected to help. Fix the URL of each block in `paths`, send its
         * content another way, or remove it, then retry.
         */
        fun visitMediaDownloadFailed(mediaDownloadFailed: MediaDownloadFailedErrorDetails): T

        /**
         * The content of one or more images or documents in the request is corrupt, is not the kind
         * of file that the block takes, or cannot be rendered. Replace or remove each block in
         * `paths`, then retry. Token counting stops at the first PDF that fails, and then lists
         * only that block.
         */
        fun visitMediaProcessingFailed(mediaProcessingFailed: MediaProcessingFailedErrorDetails): T

        /**
         * Anthropic has disabled the organization for trust and safety reasons. An organization
         * disabled for any other reason, such as billing, does not get this code. `appeal_url`,
         * when present, is where the organization can appeal.
         */
        fun visitOrganizationOnHold(organizationOnHold: OrganizationOnHoldErrorDetails): T

        /**
         * Anthropic has turned off URL image and document sources, the `web_fetch` tool and
         * `mcp_servers` for the organization, so the request cannot use them.
         */
        fun visitOrganizationUrlFetchDisabled(
            organizationUrlFetchDisabled: OrganizationUrlFetchDisabledErrorDetails
        ): T

        /** The request body is not valid for its `Content-Encoding`. */
        fun visitRequestBodyEncodingInvalid(
            requestBodyEncodingInvalid: RequestBodyEncodingInvalidErrorDetails
        ): T

        /** The request's `Content-Encoding` is not supported. */
        fun visitRequestBodyEncodingUnsupported(
            requestBodyEncodingUnsupported: RequestBodyEncodingUnsupportedErrorDetails
        ): T

        /**
         * The request body holds more JSON values than the limit. Each string, number, boolean,
         * null, array and object counts, at any depth; object keys do not. Send a request with
         * fewer values.
         */
        fun visitRequestJsonValuesLimitExceeded(
            requestJsonValuesLimitExceeded: RequestJsonValuesLimitExceededErrorDetails
        ): T

        /**
         * The response that `previous_message_id` names has already been continued, and each
         * response can be continued only once. Continue from the Thread's most recent response
         * `id`.
         */
        fun visitThreadAlreadyContinued(
            threadAlreadyContinued: ThreadAlreadyContinuedErrorDetails
        ): T

        /**
         * Another request is still continuing from the same `previous_message_id`. Wait for it to
         * complete and continue from its response `id`, or replay the full conversation with
         * `thread: {"type": "create"}`.
         */
        fun visitThreadContinueInFlight(
            threadContinueInFlight: ThreadContinueInFlightErrorDetails
        ): T

        /**
         * A field that must stay the same across a Thread's turns differs from the value stored
         * with the Thread; the message names each such field. Send the stored values, or replay the
         * full conversation with `thread: {"type": "create"}` to change them.
         */
        fun visitThreadFingerprintMismatch(
            threadFingerprintMismatch: ThreadFingerprintMismatchErrorDetails
        ): T

        /**
         * The request combines `thread` with a request field or an organization setting that
         * Threads do not support; `unsupported`, when present, names it. Send the full conversation
         * without `thread`, or change that field.
         */
        fun visitThreadUnsupportedRequest(
            threadUnsupportedRequest: ThreadUnsupportedRequestErrorDetails
        ): T

        /**
         * A tool made available in `messages` takes a name that an available tool of another kind,
         * or of another MCP server, already holds.
         */
        fun visitToolNameConflict(toolNameConflict: ToolNameConflictErrorDetails): T

        /**
         * A tool change or MCP tool listing references a tool or MCP server that is not defined at
         * that position in the conversation.
         */
        fun visitToolReferenceUnresolved(
            toolReferenceUnresolved: ToolReferenceUnresolvedErrorDetails
        ): T

        /**
         * The request sets `billing_policy.bill_to` to `"user_profile"` but names no user profile.
         * Name the profile to bill in the `anthropic-user-profile-id` header.
         */
        fun visitUserProfileRequired(userProfileRequired: UserProfileRequiredErrorDetails): T

        /**
         * Anthropic cannot currently bill the organization linked to the request's user profile,
         * for a reason that lies with that organization's own account. The response does not say
         * what the reason is.
         */
        fun visitLinkedOrganizationBillingUnavailable(
            linkedOrganizationBillingUnavailable: LinkedOrganizationBillingUnavailableErrorDetails
        ): T

        /**
         * The organization linked to the request's user profile has reached a spend limit that it
         * set, or lacks credit for the request. The response does not say which applies.
         */
        fun visitLinkedOrganizationSpendLimitReached(
            linkedOrganizationSpendLimitReached: LinkedOrganizationSpendLimitReachedErrorDetails
        ): T

        /**
         * The organization can only send requests that are billed to a customer through Linked
         * billing. This request doesn't bill a user profile, or it bills one that's linked to the
         * organization itself. Set `billing_policy.bill_to` to `"user_profile"` and name the
         * customer's user profile in the `anthropic-user-profile-id` header.
         */
        fun visitLinkedBillingRequired(linkedBillingRequired: LinkedBillingRequiredErrorDetails): T

        /**
         * An admin of the organization has turned off URL sources in the Console, so the request
         * cannot give an image or document by URL.
         */
        fun visitOrganizationMediaUrlsDisabled(
            organizationMediaUrlsDisabled: OrganizationMediaUrlsDisabledErrorDetails
        ): T

        /**
         * The customer that the request's user profile represents has not authorized the caller to
         * bill them, or the authorization that the request's credential uses has ended. The
         * response does not say which applies.
         */
        fun visitUserProfileBillingNotAuthorized(
            userProfileBillingNotAuthorized: UserProfileBillingNotAuthorizedErrorDetails
        ): T

        /**
         * The request's user profile cannot be billed. The response gives no more specific error
         * code and does not say what the reason is.
         */
        fun visitUserProfileNotBillable(
            userProfileNotBillable: UserProfileNotBillableErrorDetails
        ): T

        /**
         * No usable Thread state was found for `previous_message_id`. Replay the full conversation
         * with `thread: {"type": "create"}` to start a new Thread.
         */
        fun visitThreadNotFound(threadNotFound: ThreadNotFoundErrorDetails): T

        /**
         * A custom skill the request names is stored under an encryption key state the workspace
         * cannot currently decrypt.
         */
        fun visitSkillReadBlockedUndecryptable(
            skillReadBlockedUndecryptable: SkillReadBlockedUndecryptableErrorDetails
        ): T

        /** The compressed request body exceeds the request size limit once decoded. */
        fun visitRequestBodyTooLargeAfterDecoding(
            requestBodyTooLargeAfterDecoding: RequestBodyTooLargeAfterDecodingErrorDetails
        ): T

        /** The organization has reached the spend limit of its contract. */
        fun visitContractSpendLimitReached(
            contractSpendLimitReached: ContractSpendLimitReachedErrorDetails
        ): T

        /** The organization has crossed the monthly API usage threshold of its API tier. */
        fun visitEnforcedSpendLimitReached(
            enforcedSpendLimitReached: EnforcedSpendLimitReachedErrorDetails
        ): T

        /**
         * The request would exceed a ramp limit, which caps how fast usage can grow. Retry after
         * the time in the `retry-after` header.
         */
        fun visitRampLimitExceeded(rampLimitExceeded: RampLimitExceededErrorDetails): T

        /**
         * The request's JSON schemas can't be compiled now, usually because the organization
         * reached its schema compilation limit. Retry after the time in the `retry-after` header.
         */
        fun visitSchemaCompilationRateLimitExceeded(
            schemaCompilationRateLimitExceeded: SchemaCompilationRateLimitExceededErrorDetails
        ): T

        /**
         * The workspace's customer-managed encryption key could not be reached. Retry the request;
         * if this continues, check that the key is available in your key management service, or
         * contact Anthropic support.
         */
        fun visitCmekKeyUnreachable(cmekKeyUnreachable: CmekKeyUnreachableErrorDetails): T

        /**
         * This workspace's storage isn't ready. Try again in a minute. If it still isn't ready
         * after 10 minutes, check its status under Storage destinations in the Claude Console, then
         * contact your Anthropic account team.
         */
        fun visitStorageNotReady(storageNotReady: StorageNotReadyErrorDetails): T

        /**
         * The compaction could not be completed for a transient server reason. Retry the request.
         */
        fun visitCompactionUnavailable(compactionUnavailable: CompactionUnavailableErrorDetails): T

        /**
         * The request's PDFs hold too much text, or its cited documents and web search results
         * could be split into too many sentences. Send less text.
         */
        fun visitDocumentTextLimitExceeded(
            documentTextLimitExceeded: DocumentTextLimitExceededErrorDetails
        ): T

        /**
         * The request's Workspace has Human Review turned off, and this operation is not available
         * there. Use a Workspace with Human Review on.
         */
        fun visitWorkspaceHumanReviewDisabled(
            workspaceHumanReviewDisabled: WorkspaceHumanReviewDisabledErrorDetails
        ): T

        /**
         * The organization's file storage quota is exhausted. Delete files to free up space, then
         * retry the upload.
         */
        fun visitStorageQuotaExceeded(storageQuotaExceeded: StorageQuotaExceededErrorDetails): T

        /**
         * The file has `downloadable: false`. Only files generated by a tool, such as the code
         * execution tool, can be downloaded.
         */
        fun visitFileNotDownloadable(fileNotDownloadable: FileNotDownloadableErrorDetails): T

        /** The file's `expires_at` has passed, so its content is no longer available. */
        fun visitFileExpired(fileExpired: FileExpiredErrorDetails): T

        /**
         * The workspace's encryption settings could not be read, so the request was refused. Retry
         * in a few minutes.
         */
        fun visitCmekContextUnavailable(
            cmekContextUnavailable: CmekContextUnavailableErrorDetails
        ): T

        /** The organization has reached its limit of active API keys. */
        fun visitOrgApiKeyLimitExceeded(
            orgApiKeyLimitExceeded: OrgApiKeyLimitExceededErrorDetails
        ): T

        /** The workspace has reached its limit of active API keys. */
        fun visitWorkspaceApiKeyLimitExceeded(
            workspaceApiKeyLimitExceeded: WorkspaceApiKeyLimitExceededErrorDetails
        ): T

        /**
         * The API could not confirm that this request came from your organization, so it refused a
         * change to an API key. If you were updating an API key, the key did not change. If you
         * were archiving a service account, it is archived, but some of its API keys are not. If
         * you were removing a user, they are still a member, but they may be signed out and some of
         * their API keys may be turned off. It is safe to send the same request again. If the error
         * continues, contact Anthropic support and give them the `request_id` from this response.
         */
        fun visitApiKeyRequesterUnconfirmed(
            apiKeyRequesterUnconfirmed: ApiKeyRequesterUnconfirmedErrorDetails
        ): T

        /**
         * The request came from a Claude sandbox with restricted network access, which is not
         * allowed to make this request. Send it from outside the sandbox, or from a sandbox with
         * unrestricted network access.
         */
        fun visitSandboxEgressRestricted(
            sandboxEgressRestricted: SandboxEgressRestrictedErrorDetails
        ): T

        /**
         * The request depends on a user profile that does not exist in the organization or is no
         * longer active. The request either names this user profile by ID, or names a resource,
         * such as an External Key, that is bound to it.
         */
        fun visitUserProfileNotFound(userProfileNotFound: UserProfileNotFoundErrorDetails): T

        /**
         * The External Key can't be deleted or reconfigured while the organization's Workspace
         * Policy lists it as an allowed key.
         */
        fun visitExternalKeyInWorkspacePolicy(
            externalKeyInWorkspacePolicy: ExternalKeyInWorkspacePolicyErrorDetails
        ): T

        /**
         * The email address already belongs to a user in the organization. The message names the
         * user.
         */
        fun visitAlreadyMember(alreadyMember: AlreadyMemberErrorDetails): T

        /**
         * The email address's domain is not one of the verified domains of the organization's
         * parent organization.
         */
        fun visitCannotInviteEmailsWithUnverifiedDomains(
            cannotInviteEmailsWithUnverifiedDomains:
                CannotInviteEmailsWithUnverifiedDomainsErrorDetails
        ): T

        /**
         * The organization restricts invites to an allowed list of email domains, and the list is
         * empty or does not include the email address's domain.
         */
        fun visitEmailDomainNotAllowed(emailDomainNotAllowed: EmailDomainNotAllowedErrorDetails): T

        /** A pending invite already exists for the email address. The message names the invite. */
        fun visitInviteAlreadyExists(inviteAlreadyExists: InviteAlreadyExistsErrorDetails): T

        /**
         * The organization has reached the member limit that Anthropic set for it. Pending invites
         * count toward the limit.
         */
        fun visitOrgMemberLimitExceeded(
            orgMemberLimitExceeded: OrgMemberLimitExceededErrorDetails
        ): T

        /**
         * A role attached to an RBAC Group in the request grants owner access, so this API does not
         * add members to that group (directly or through an invite), remove its members, or delete
         * it. Make the change in the organization's admin settings in Claude.
         */
        fun visitRbacGroupGrantsOwnerAccess(
            rbacGroupGrantsOwnerAccess: RbacGroupGrantsOwnerAccessErrorDetails
        ): T

        /**
         * The API could not finish checking whether an RBAC Group in the request grants owner
         * access, so it made no change. Retrying the same request will not help. Make the change in
         * the organization's admin settings in Claude.
         */
        fun visitRbacGroupOwnerAccessUnconfirmed(
            rbacGroupOwnerAccessUnconfirmed: RbacGroupOwnerAccessUnconfirmedErrorDetails
        ): T

        /**
         * The user is the organization's only member. Add another member before removing this one.
         */
        fun visitCannotRemoveLastMember(
            cannotRemoveLastMember: CannotRemoveLastMemberErrorDetails
        ): T

        /**
         * Another change to the organization's members is in progress. Retry the request once it
         * completes.
         */
        fun visitConcurrentMembershipChange(
            concurrentMembershipChange: ConcurrentMembershipChangeErrorDetails
        ): T

        /**
         * The External Key failed Anthropic's validation, so the request was refused. The message
         * gives the reason, if there is one.
         */
        fun visitExternalKeyValidationFailed(
            externalKeyValidationFailed: ExternalKeyValidationFailedErrorDetails
        ): T

        /**
         * Anthropic's validation of the External Key did not finish in time, so the request was
         * refused. Wait a moment, then send the request again.
         */
        fun visitExternalKeyValidationTimedOut(
            externalKeyValidationTimedOut: ExternalKeyValidationTimedOutErrorDetails
        ): T

        /**
         * After this request, the External Key and the Workspace would not have the same user
         * profile. A key and its Workspace must have the same user profile, or both have none.
         */
        fun visitKeyProfileMismatch(keyProfileMismatch: KeyProfileMismatchErrorDetails): T

        /**
         * The request breaks the organization's Workspace Policy. The message says which rule it
         * broke; an organization admin can see and change the policy in the Console.
         */
        fun visitWorkspacePolicyViolation(
            workspacePolicyViolation: WorkspacePolicyViolationErrorDetails
        ): T

        /** The external key changed while the request was validating it. Send the request again. */
        fun visitExternalKeyChanged(externalKeyChanged: ExternalKeyChangedErrorDetails): T

        /**
         * The Workspace was created, but some of what the request asked for did not take effect, or
         * may not have. Don't send the create again. The error's `message` says what to do with the
         * Workspace at `workspace_id`.
         */
        fun visitWorkspaceCreatedIncomplete(
            workspaceCreatedIncomplete: WorkspaceCreatedIncompleteErrorDetails
        ): T

        /**
         * The organization has a Business Associate Agreement (BAA), which does not cover
         * Enterprise Frontier Safeguards, so the request changed nothing. Make the change in the
         * Claude Console and confirm that no protected health information (PHI) will be sent to the
         * Workspace.
         */
        fun visitBaaConfirmationRequired(
            baaConfirmationRequired: BaaConfirmationRequiredErrorDetails
        ): T

        /**
         * The Workspace's storage and its user profile don't match: the Workspace and its storage
         * must have the same user profile, or both have none.
         */
        fun visitStorageProfileMismatch(
            storageProfileMismatch: StorageProfileMismatchErrorDetails
        ): T

        /**
         * An earlier delete of a user profile removed it from the Workspace, and a user profile
         * can't be attached to that Workspace again. Create a new Workspace for the user profile.
         */
        fun visitUserProfileCleared(userProfileCleared: UserProfileClearedErrorDetails): T

        /**
         * Some of the request's changes may have been saved and others not. Send the same request
         * again to finish it; changes already saved aren't repeated.
         */
        fun visitChangeOutcomeUnknown(changeOutcomeUnknown: ChangeOutcomeUnknownErrorDetails): T

        /**
         * The Workspace was archived, but External Storage was attached to it during the archive
         * and is still attached. To detach it, archive the Workspace again as a caller with the
         * `data-controls:external-storage:attach` permission.
         */
        fun visitStorageAttachedDuringArchive(
            storageAttachedDuringArchive: StorageAttachedDuringArchiveErrorDetails
        ): T

        /** The workspace has reached the member limit that Anthropic set for it. */
        fun visitWorkspaceMemberLimitExceeded(
            workspaceMemberLimitExceeded: WorkspaceMemberLimitExceededErrorDetails
        ): T

        /**
         * The Compliance API can't be disabled because the organization has a feature that requires
         * it. The error message says which feature. For help, contact Anthropic support.
         */
        fun visitComplianceApiInUse(complianceApiInUse: ComplianceApiInUseErrorDetails): T

        /**
         * The endpoint does not support the organization's type. Each endpoint's description says
         * which organization types it supports.
         */
        fun visitOrganizationTypeNotSupported(
            organizationTypeNotSupported: OrganizationTypeNotSupportedErrorDetails
        ): T

        /**
         * The endpoint serves only organizations that belong to a parent organization, and this
         * organization belongs to none.
         */
        fun visitParentOrganizationRequired(
            parentOrganizationRequired: ParentOrganizationRequiredErrorDetails
        ): T

        /** No RBAC Role with this ID was found. */
        fun visitRbacRoleNotFound(rbacRoleNotFound: RbacRoleNotFoundErrorDetails): T

        /**
         * The request's `Content-Type` header names a charset other than UTF-8, ISO-8859-1 or
         * US-ASCII. Send the request with no charset, or with one of these.
         */
        fun visitUnsupportedCharset(unsupportedCharset: UnsupportedCharsetErrorDetails): T

        /**
         * The marketplace already holds this name. `plugin_id` is the Plugin that holds it, and can
         * be absent.
         */
        fun visitPluginNameTaken(pluginNameTaken: PluginNameTakenErrorDetails): T

        /**
         * One of the Plugin's skills has the name of an organization skill that this API does not
         * list. `skill_name` is that name.
         */
        fun visitSkillNameTaken(skillNameTaken: SkillNameTakenErrorDetails): T

        /**
         * The Plugin version was stored but is not yet usable in claude.ai. `plugin_id` and
         * `plugin_version_id` identify what was stored.
         */
        fun visitRegistrationPending(registrationPending: RegistrationPendingErrorDetails): T

        /**
         * The version in `plugin_version_id` did not pass its content scan, so it cannot be served.
         */
        fun visitScanFailed(scanFailed: ScanFailedErrorDetails): T

        /**
         * The content scan of the version in `plugin_version_id` is still running. Retry once the
         * scan finishes.
         */
        fun visitScanPending(scanPending: ScanPendingErrorDetails): T

        /**
         * The model does not accept the name of an MCP server that the request names, in
         * `mcp_servers` or in an `mcp_tool_use` block. Rename the server everywhere the request
         * names it, then retry.
         */
        fun visitMcpServerNameInvalid(mcpServerNameInvalid: BetaMcpServerNameInvalidErrorDetails): T

        /**
         * The request differs from the paused request in a field that it must keep, or the blocks
         * you appended are not the complete blocks returned before the pause. The message names the
         * first field that differs. Send the same value, or the complete blocks.
         */
        fun visitResumptionRequestChanged(
            resumptionRequestChanged: BetaResumptionRequestChangedErrorDetails
        ): T

        /**
         * `resumption.token` is malformed or was not issued by Anthropic. Send the token from the
         * paused response, unchanged.
         */
        fun visitResumptionTokenInvalid(
            resumptionTokenInvalid: BetaResumptionTokenInvalidErrorDetails
        ): T

        /**
         * With `resumption` enabled, only a token can continue this response. Send the token from
         * the paused response. If it has no token, start a new turn or disable `resumption`.
         */
        fun visitResumptionTokenRequired(
            resumptionTokenRequired: BetaResumptionTokenRequiredErrorDetails
        ): T

        /**
         * The request could not continue from `resumption.token`. To start a new turn, remove the
         * token and the blocks you appended, or on a Thread, create a new Thread.
         */
        fun visitResumptionTokenUnusable(
            resumptionTokenUnusable: BetaResumptionTokenUnusableErrorDetails
        ): T

        /**
         * An admin of the organization has turned off MCP servers in the Console, so the request
         * cannot use `mcp_servers`.
         */
        fun visitOrganizationMcpServersDisabled(
            organizationMcpServersDisabled: BetaOrganizationMcpServersDisabledErrorDetails
        ): T

        /**
         * The server cannot check `resumption.token`, for a temporary reason. The token stays
         * usable. Send the same request again.
         */
        fun visitResumptionTokenCheckUnavailable(
            resumptionTokenCheckUnavailable: BetaResumptionTokenCheckUnavailableErrorDetails
        ): T

        /**
         * Anthropic has turned off creating environments for this organization. Existing
         * environments still work.
         */
        fun visitEnvironmentCreateDisabled(
            environmentCreateDisabled: BetaEnvironmentCreateDisabledErrorDetails
        ): T

        /** The environment is archived, so it cannot be updated. */
        fun visitEnvironmentArchived(environmentArchived: BetaEnvironmentArchivedErrorDetails): T

        /**
         * `config.type` differs from the environment's stored type, which cannot change after
         * creation.
         */
        fun visitInvalidConfigTypeChange(
            invalidConfigTypeChange: BetaInvalidConfigTypeChangeErrorDetails
        ): T

        /**
         * Anthropic has turned off updating environments for this organization. Existing
         * environments still work as they are.
         */
        fun visitEnvironmentUpdateDisabled(
            environmentUpdateDisabled: BetaEnvironmentUpdateDisabledErrorDetails
        ): T

        /**
         * `expected_last_heartbeat` does not match the stored heartbeat, so another worker may hold
         * the lease.
         */
        fun visitHeartbeatPreconditionFailed(
            heartbeatPreconditionFailed: BetaHeartbeatPreconditionFailedErrorDetails
        ): T

        /**
         * `metadata` has too many keys, a key or value that is too long, or a reserved key. The
         * message names each problem.
         */
        fun visitInvalidMetadata(invalidMetadata: BetaInvalidMetadataErrorDetails): T

        /**
         * One of the organization's approvals from Anthropic could not be read right now, so
         * nothing was done. Retry, after the `Retry-After` delay if the response gives one.
         */
        fun visitAuthorizationCheckUnavailable(
            authorizationCheckUnavailable: BetaAuthorizationCheckUnavailableErrorDetails
        ): T

        /** No version of an eligibility list that the organization can read has this ID. */
        fun visitEligibilityListNotFound(
            eligibilityListNotFound: BetaEligibilityListNotFoundErrorDetails
        ): T

        /** The version's file has been retired. List the versions again and download the newest. */
        fun visitEligibilityListFileRetired(
            eligibilityListFileRetired: BetaEligibilityListFileRetiredErrorDetails
        ): T

        /**
         * Anthropic has not approved External Storage for the organization, for the Workspace or,
         * for storage bound to a user profile, for that user profile. Contact your Anthropic
         * account team.
         */
        fun visitGrantRequired(grantRequired: BetaGrantRequiredErrorDetails): T

        /**
         * The feature isn't offered to this organization. The error's `message` names the kind of
         * organization or, when it names none, says to contact your Anthropic account team.
         */
        fun visitOrganizationNotEligible(
            organizationNotEligible: BetaOrganizationNotEligibleErrorDetails
        ): T

        /**
         * The request can't use External Storage on this cloud provider. The error's message says
         * why.
         */
        fun visitProviderNotAllowed(providerNotAllowed: BetaProviderNotAllowedErrorDetails): T

        /** `provider_config.region` is not a region where External Storage is available. */
        fun visitUnsupportedRegion(unsupportedRegion: BetaUnsupportedRegionErrorDetails): T

        /**
         * The organization already has External Storage for this bucket that it has not deleted.
         * List the organization's External Storage to find it.
         */
        fun visitStorageAlreadyRegistered(
            storageAlreadyRegistered: BetaStorageAlreadyRegisteredErrorDetails
        ): T

        /**
         * On Claude Platform on AWS, the External Storage ID in the request is neither a bucket ARN
         * nor an `estrg_` ID, or is the `estrg_` ID of AWS storage. Name AWS storage by its bucket
         * ARN, `arn:<partition>:s3:::<bucket_name>`, which responses return as its `id`.
         */
        fun visitInvalidStorageArn(invalidStorageArn: BetaInvalidStorageArnErrorDetails): T

        /**
         * The External Storage is `active` or `draining`, so this delete didn't erase it. The
         * message says what to do next. On `draining` storage this delete may have started a
         * removal that can't be undone: get the storage and read `status.removal_started`.
         */
        fun visitExternalStorageInUse(externalStorageInUse: BetaExternalStorageInUseErrorDetails): T

        /**
         * The External Storage can't be deleted while an Enterprise Frontier Safeguards workspace
         * policy lists it as allowed storage.
         */
        fun visitExternalStorageInWorkspacePolicy(
            externalStorageInWorkspacePolicy: BetaExternalStorageInWorkspacePolicyErrorDetails
        ): T

        /**
         * The External Storage failed verification, so the request changed nothing. `failed_checks`
         * lists what to fix.
         */
        fun visitStorageVerificationFailed(
            storageVerificationFailed: BetaStorageVerificationFailedErrorDetails
        ): T

        /**
         * The organization has no active External Key with this ID. The message names the field.
         */
        fun visitExternalKeyNotFound(externalKeyNotFound: BetaExternalKeyNotFoundErrorDetails): T

        /**
         * The External Key is held by a key management service that this endpoint does not take.
         * The message names the field and the service it takes.
         */
        fun visitExternalKeyProviderMismatch(
            externalKeyProviderMismatch: BetaExternalKeyProviderMismatchErrorDetails
        ): T

        /**
         * The organization has not proved that it owns the Google Cloud project that holds the key
         * or bucket. The message names the field.
         */
        fun visitGcpProjectNotVerified(
            gcpProjectNotVerified: BetaGcpProjectNotVerifiedErrorDetails
        ): T

        /**
         * The request names a region code that the control does not take from this organization.
         * The message names the field.
         */
        fun visitRegionNotSupported(regionNotSupported: BetaRegionNotSupportedErrorDetails): T

        /**
         * Anthropic has not approved keeping data in a customer-owned storage bucket for the
         * organization, project or user profile this request applies to, or has paused or withdrawn
         * its approval. If you did not expect this, contact Anthropic.
         */
        fun visitStorageNotApproved(storageNotApproved: BetaStorageNotApprovedErrorDetails): T

        /**
         * Another organization has data controls turned on for this Google Cloud project, or turned
         * them off recently. The message says how long to wait.
         */
        fun visitGcpProjectControlledByAnotherOrganization(
            gcpProjectControlledByAnotherOrganization:
                BetaGcpProjectControlledByAnotherOrganizationErrorDetails
        ): T

        /** The bucket is already in use, or was in use recently. Name a different bucket. */
        fun visitStorageInUse(storageInUse: BetaStorageInUseErrorDetails): T

        /**
         * The member is the organization's primary owner, whom no API key or token can sign out.
         */
        fun visitCannotSignOutPrimaryOwner(
            cannotSignOutPrimaryOwner: BetaCannotSignOutPrimaryOwnerErrorDetails
        ): T

        /** The member is the user the API key or token belongs to. */
        fun visitCannotSignOutSelf(cannotSignOutSelf: BetaCannotSignOutSelfErrorDetails): T

        /**
         * The beta that the endpoint requires is not enabled for the organization. The message
         * names the beta value.
         */
        fun visitOrganizationNotEnrolledInBeta(
            organizationNotEnrolledInBeta: BetaOrganizationNotEnrolledInBetaErrorDetails
        ): T

        /**
         * The member has the `managed` role, and this API key or token cannot sign them out. The
         * error message says which keys and tokens can.
         */
        fun visitCannotSignOutManagedMember(
            cannotSignOutManagedMember: BetaCannotSignOutManagedMemberErrorDetails
        ): T

        /**
         * The member is a membership admin, and the person the API key or token belongs to is not
         * allowed to sign out membership admins.
         */
        fun visitCannotSignOutMembershipAdmin(
            cannotSignOutMembershipAdmin: BetaCannotSignOutMembershipAdminErrorDetails
        ): T

        /**
         * The member is an owner or has owner permissions, and this API key or token cannot sign
         * them out. In a Claude Enterprise organization, an API key with the `write:members` scope
         * can.
         */
        fun visitCannotSignOutOwner(cannotSignOutOwner: BetaCannotSignOutOwnerErrorDetails): T

        /**
         * This OAuth token cannot sign out a membership admin or a member whose roles grant owner,
         * user management, or identity and access management.
         */
        fun visitCannotSignOutPrivilegedMember(
            cannotSignOutPrivilegedMember: BetaCannotSignOutPrivilegedMemberErrorDetails
        ): T

        /**
         * Turning human review off needs Anthropic's approval for the organization, and the
         * organization doesn't have it. Contact Anthropic support to request approval.
         */
        fun visitApprovalRequired(approvalRequired: BetaApprovalRequiredErrorDetails): T

        /**
         * External Storage isn't available for this Workspace, so only `internal` storage is
         * accepted. The error's `message` says why.
         */
        fun visitExternalStorageNotAvailable(
            externalStorageNotAvailable: BetaExternalStorageNotAvailableErrorDetails
        ): T

        /**
         * Human review can't be set as requested on this Workspace, so the request changed nothing.
         * The error's `message` says what to do instead.
         */
        fun visitHumanReviewNotAvailable(
            humanReviewNotAvailable: BetaHumanReviewNotAvailableErrorDetails
        ): T

        /**
         * The request would leave the Workspace with `inference_data_privacy.safeguards_storage`
         * set to External Storage and `inference_data_privacy.human_review` enabled. Anthropic
         * doesn't offer human review of data in a customer's own storage. Set `human_review` to
         * `disabled`, or `safeguards_storage` to `internal`.
         */
        fun visitHumanReviewOnWithExternalStorage(
            humanReviewOnWithExternalStorage: BetaHumanReviewOnWithExternalStorageErrorDetails
        ): T

        /**
         * Anthropic has no room for this External Storage at the moment. Contact your Anthropic
         * account team.
         */
        fun visitStorageCapacityReached(
            storageCapacityReached: BetaStorageCapacityReachedErrorDetails
        ): T

        /**
         * This External Storage can't be attached to the setting named in `field`. The error's
         * `message` says why.
         */
        fun visitStorageNotAttachable(storageNotAttachable: BetaStorageNotAttachableErrorDetails): T

        /**
         * The request would leave the Workspace with `inference_data_privacy.human_review` disabled
         * and `inference_data_privacy.transcripts_storage` not set to External Storage. With human
         * review disabled, the organization reviews its own flagged requests, and for this
         * Workspace it can receive them only in that storage.
         */
        fun visitTranscriptsStorageRequired(
            transcriptsStorageRequired: BetaTranscriptsStorageRequiredErrorDetails
        ): T

        /**
         * The Workspace has reached its limit of 100 different External Storage resources attached
         * over its lifetime. Detached storage counts toward the limit until it is deleted.
         */
        fun visitStorageAttachLimitReached(
            storageAttachLimitReached: BetaStorageAttachLimitReachedErrorDetails
        ): T

        /**
         * This storage is bound to a different user profile from storage the Workspace has
         * attached, or from active or draining storage it once had for safeguards data. Detaching
         * storage the Workspace uses only for transcripts clears this. Detaching safeguards storage
         * doesn't, so use a new Workspace instead.
         */
        fun visitStorageProfileStillRequired(
            storageProfileStillRequired: BetaStorageProfileStillRequiredErrorDetails
        ): T

        /**
         * Another request changed this storage setting while this one was running, so this request
         * left it as it is. Read the Workspace and send the request again if you still want the
         * change.
         */
        fun visitStorageChangedConcurrently(
            storageChangedConcurrently: BetaStorageChangedConcurrentlyErrorDetails
        ): T

        /**
         * Another request changed the Workspace, so this request left the setting named in `field`
         * as it is. The error's `message` says which of this request's other changes are in place.
         * Read the Workspace and send the request again if you still want the change.
         */
        fun visitWorkspaceChangedConcurrently(
            workspaceChangedConcurrently: BetaWorkspaceChangedConcurrentlyErrorDetails
        ): T

        /**
         * The organization's IP allowlist is enforced, and the request came from an address outside
         * it or from an unknown address.
         */
        fun visitIpNotInAllowedRange(ipNotInAllowedRange: BetaIpNotInAllowedRangeErrorDetails): T

        /**
         * The list cannot be empty while it is enforced. Add a range, or turn enforcement off
         * first.
         */
        fun visitIpAllowlistCannotRemoveLastRange(
            ipAllowlistCannotRemoveLastRange: BetaIpAllowlistCannotRemoveLastRangeErrorDetails
        ): T

        /** Two elements of `ip_ranges` are the same network. */
        fun visitIpAllowlistDuplicateRange(
            ipAllowlistDuplicateRange: BetaIpAllowlistDuplicateRangeErrorDetails
        ): T

        /** A range the request adds is broader than the API accepts. */
        fun visitIpAllowlistRangeTooBroad(
            ipAllowlistRangeTooBroad: BetaIpAllowlistRangeTooBroadErrorDetails
        ): T

        /**
         * The request adds and removes more ranges than one request can. Make the change over
         * several requests.
         */
        fun visitIpAllowlistTooManyChanges(
            ipAllowlistTooManyChanges: BetaIpAllowlistTooManyChangesErrorDetails
        ): T

        /** The list would grow past the most ranges it can hold. */
        fun visitIpAllowlistTooManyRanges(
            ipAllowlistTooManyRanges: BetaIpAllowlistTooManyRangesErrorDetails
        ): T

        /** The list is enforced, and the new list leaves out the address the request came from. */
        fun visitIpAllowlistWouldLockOut(
            ipAllowlistWouldLockOut: BetaIpAllowlistWouldLockOutErrorDetails
        ): T

        /**
         * Anthropic sets this organization's IP allowlist, so only Anthropic support can change it.
         */
        fun visitIpAllowlistChangesDisabled(
            ipAllowlistChangesDisabled: BetaIpAllowlistChangesDisabledErrorDetails
        ): T

        /**
         * Other changes to the organization were in progress, so nothing was saved. Repeat the
         * request.
         */
        fun visitIpAllowlistBusy(ipAllowlistBusy: BetaIpAllowlistBusyErrorDetails): T

        /**
         * The list has changed since `ip_ranges_version` was read, so nothing was saved. Read the
         * list again.
         */
        fun visitIpAllowlistVersionMismatch(
            ipAllowlistVersionMismatch: BetaIpAllowlistVersionMismatchErrorDetails
        ): T

        /**
         * The requested page of the report has more usage than one page can hold. Send a lower
         * `limit` and page through the rest.
         */
        fun visitReportPageTooLarge(reportPageTooLarge: BetaReportPageTooLargeErrorDetails): T

        /**
         * A day in the report has usage in more groups than the report can return. The error
         * message names the endpoint to use instead.
         */
        fun visitTooManyReportGroups(tooManyReportGroups: BetaTooManyReportGroupsErrorDetails): T

        /**
         * The organization cannot retrieve, set or delete spend limits with an Admin API
         * credential.
         */
        fun visitSpendLimitsAdminApiWritesNotEnabled(
            spendLimitsAdminApiWritesNotEnabled: BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails
        ): T

        /**
         * The organization has more connectors than this endpoint can list or, with the `enabled`
         * filter, more connector tool restrictions than it can filter by, and retrying will not
         * help. The message says whether listing without `enabled` will.
         */
        fun visitTooManyConnectors(tooManyConnectors: BetaTooManyConnectorsErrorDetails): T

        /**
         * There are more connector requests than this endpoint can read in one call, and retrying
         * will not help. The message says which filter, if any, narrows the call.
         */
        fun visitTooManyConnectorRequests(
            tooManyConnectorRequests: BetaTooManyConnectorRequestsErrorDetails
        ): T

        /**
         * The organization enabled this connector earlier and has since removed it, and only an
         * owner in claude.ai can enable it again, which approves the Connector Request.
         */
        fun visitConnectorPreviouslyRemoved(
            connectorPreviouslyRemoved: BetaConnectorPreviouslyRemovedErrorDetails
        ): T

        /**
         * The Connector Request was denied and no member is waiting on it, so it cannot be
         * approved. Enable the connector in claude.ai's settings, or remove any Connector Request
         * Block and approve after a member asks again.
         */
        fun visitConnectorRequestDenied(
            connectorRequestDenied: BetaConnectorRequestDeniedErrorDetails
        ): T

        /**
         * Enabling the connector needs input that only claude.ai's settings can take, so it cannot
         * be enabled through this API. An owner who enables it in claude.ai approves the Connector
         * Request.
         */
        fun visitConnectorRequiresSetup(
            connectorRequiresSetup: BetaConnectorRequiresSetupErrorDetails
        ): T

        /**
         * The connector cannot be enabled for the organization, through this API or in claude.ai:
         * for example, the connector directory no longer lists it or does not offer it to the
         * organization. Deny the Connector Request so that the members waiting on it are answered.
         */
        fun visitConnectorUnavailable(connectorUnavailable: BetaConnectorUnavailableErrorDetails): T

        /**
         * The organization must accept legal terms each time it enables a connector, which only a
         * signed-in owner can do, so the connector cannot be enabled through this API. An owner who
         * enables it in claude.ai approves the Connector Request.
         */
        fun visitLegalAttestationRequired(
            legalAttestationRequired: BetaLegalAttestationRequiredErrorDetails
        ): T

        /**
         * The connector was enabled and the Connector Request approved, but its Connector Request
         * Block could not be removed. Repeat the request, or delete the block, to finish.
         */
        fun visitBlockNotRemoved(blockNotRemoved: BetaBlockNotRemovedErrorDetails): T

        /**
         * The Connector Request is already approved and no member is waiting on it, so it cannot be
         * denied. Set a Connector Request Block if members should not be able to ask for the
         * connector again.
         */
        fun visitConnectorRequestApproved(
            connectorRequestApproved: BetaConnectorRequestApprovedErrorDetails
        ): T

        /**
         * The members waiting on the connector were denied, but the Connector Request Block could
         * not be recorded. Repeat the request to finish.
         */
        fun visitBlockNotRecorded(blockNotRecorded: BetaBlockNotRecordedErrorDetails): T

        /**
         * The tag key accepts any value, so this API does not list its values or add values to it.
         * An owner can switch it to a list in claude.ai's settings.
         */
        fun visitTagKeyNotList(tagKeyNotList: BetaTagKeyNotListErrorDetails): T

        /**
         * A tag value is not a string of 1 to 256 characters with no leading or trailing
         * whitespace, no `anthropic:` prefix in any letter case, and no control, line-break,
         * invisible or blank-looking characters. A project's tags also take `null`, which removes a
         * key's value.
         */
        fun visitInvalidTagValue(invalidTagValue: BetaInvalidTagValueErrorDetails): T

        /**
         * The tag key is archived. Values cannot be added to it, and a project's value for it can
         * only be removed or sent back unchanged.
         */
        fun visitTagKeyArchived(tagKeyArchived: BetaTagKeyArchivedErrorDetails): T

        /**
         * The tag key already has the maximum number of active values on its list. Archive values
         * in claude.ai's settings first.
         */
        fun visitTooManyListedTagValues(
            tooManyListedTagValues: BetaTooManyListedTagValuesErrorDetails
        ): T

        /**
         * The tag key accepts any value except the archived values on its list, and this is one of
         * them, so only a project that already has it can keep it. Use another value.
         */
        fun visitTagValueArchived(tagValueArchived: BetaTagValueArchivedErrorDetails): T

        /**
         * The tag key accepts only its active listed values, or the value the project already has.
         * Add the value to the list first; an archived value must be made active again in
         * claude.ai's settings.
         */
        fun visitTagValueNotOnList(tagValueNotOnList: BetaTagValueNotOnListErrorDetails): T

        /**
         * The tag key accepts any value and has reached its limit of different values that are not
         * on its list. Use a value it has had before, use another tag key, or have an owner switch
         * it to a list in claude.ai's settings and add the value to the list.
         */
        fun visitTooManyUnlistedTagValues(
            tooManyUnlistedTagValues: BetaTooManyUnlistedTagValuesErrorDetails
        ): T

        /**
         * A key in `tags` does not exactly match the name of one of the organization's tag keys
         * (case-sensitive).
         */
        fun visitUnknownTagKey(unknownTagKey: BetaUnknownTagKeyErrorDetails): T

        /**
         * The request body did not finish arriving in time, so nothing was done. Send a smaller
         * body, or send it over a faster connection.
         */
        fun visitRequestBodyTimeout(requestBodyTimeout: BetaRequestBodyTimeoutErrorDetails): T

        /**
         * The organization has reached its limit of settings documents, counting unused ones. An
         * owner can remove unused documents in claude.ai. Deleting a group's settings or clearing
         * the default settings also frees a document, if nothing else uses it. None of these works
         * once the organization has also reached its settings history limit.
         */
        fun visitSettingsDocumentLimitExceeded(
            settingsDocumentLimitExceeded: BetaSettingsDocumentLimitExceededErrorDetails
        ): T

        /**
         * The organization has reached its settings history limit, a cap on stored versions of its
         * settings documents. Nothing in the API or claude.ai lowers the count, so contact support.
         * Creating or deleting group settings, creating or clearing the default settings, and
         * reordering are refused. Changing the mode still works, unless it would copy the
         * organization settings into a new default.
         */
        fun visitSettingsHistoryLimitExceeded(
            settingsHistoryLimitExceeded: BetaSettingsHistoryLimitExceededErrorDetails
        ): T

        /**
         * This stored settings document currently cannot be read or replaced. Contact support, or,
         * if you no longer need these settings, delete the group's settings or clear the default.
         */
        fun visitCmekFeatureUnsupported(
            cmekFeatureUnsupported: BetaCmekFeatureUnsupportedErrorDetails
        ): T

        /** This RBAC Group has no Claude Code managed settings. */
        fun visitRbacGroupManagedSettingsNotFound(
            rbacGroupManagedSettingsNotFound: BetaRbacGroupManagedSettingsNotFoundErrorDetails
        ): T

        /**
         * The RBAC Group order already has the most groups allowed. Delete another group's settings
         * first.
         */
        fun visitRbacGroupOrderLimitExceeded(
            rbacGroupOrderLimitExceeded: BetaRbacGroupOrderLimitExceededErrorDetails
        ): T

        /** The RBAC Group is not one of the organization's groups. */
        fun visitRbacGroupNotFound(rbacGroupNotFound: BetaRbacGroupNotFoundErrorDetails): T

        /**
         * The request set the channel up, and `settings` was then refused. The channel stays set up
         * with every setting unset.
         */
        fun visitSlackChannelSetUpSettingsRefused(
            slackChannelSetUpSettingsRefused: BetaSlackChannelSetUpSettingsRefusedErrorDetails
        ): T

        /**
         * The API key lacks the scope the request needs: `read:claude_tag` for a read,
         * `write:claude_tag` for a change.
         */
        fun visitApiKeyScopeMissing(apiKeyScopeMissing: BetaApiKeyScopeMissingErrorDetails): T

        /** Changes through the Claude Tag API are not enabled for the organization. */
        fun visitClaudeTagWritesNotEnabled(
            claudeTagWritesNotEnabled: BetaClaudeTagWritesNotEnabledErrorDetails
        ): T

        /**
         * The organization's compliance configuration does not let Claude Tag store anything new.
         */
        fun visitComplianceConfigurationRestricted(
            complianceConfigurationRestricted: BetaComplianceConfigurationRestrictedErrorDetails
        ): T

        /** The credential is not a scoped API key that is bound at the organization level. */
        fun visitOrganizationLevelScopedApiKeyRequired(
            organizationLevelScopedApiKeyRequired:
                BetaOrganizationLevelScopedApiKeyRequiredErrorDetails
        ): T

        /** `settings.environment_id` names no Environment within the organization's reach. */
        fun visitEnvironmentNotFound(environmentNotFound: BetaEnvironmentNotFoundErrorDetails): T

        /**
         * `settings.environment_id` names no Environment within the organization's reach, and the
         * request had set the channel up by then. The channel stays set up with every setting
         * unset.
         */
        fun visitSlackChannelSetUpEnvironmentNotFound(
            slackChannelSetUpEnvironmentNotFound:
                BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails
        ): T

        /**
         * The request set the channel up, and something else then changed the channel or removed
         * it. Nothing of `settings` was stored.
         */
        fun visitSlackChannelSetUpSettingsConflict(
            slackChannelSetUpSettingsConflict: BetaSlackChannelSetUpSettingsConflictErrorDetails
        ): T

        /** The organization has reached the limit on Bundles. */
        fun visitBundleLimitExceeded(bundleLimitExceeded: BetaBundleLimitExceededErrorDetails): T

        /**
         * The request is not supported for an organization that may use customer-managed encryption
         * keys.
         */
        fun visitCmekNotRuledOut(cmekNotRuledOut: BetaCmekNotRuledOutErrorDetails): T

        /**
         * The request is not supported for an organization that uses customer-managed encryption
         * keys.
         */
        fun visitCmekOperationUnsupported(
            cmekOperationUnsupported: BetaCmekOperationUnsupportedErrorDetails
        ): T

        /** Remote sessions are not enabled for the organization. */
        fun visitRemoteSessionsNotEnabled(
            remoteSessionsNotEnabled: BetaRemoteSessionsNotEnabledErrorDetails
        ): T

        /**
         * The Bundle has an attachment this API does not support editing, so the Bundle can be
         * changed only in claude.ai.
         */
        fun visitBundleAttachmentNotSupported(
            bundleAttachmentNotSupported: BetaBundleAttachmentNotSupportedErrorDetails
        ): T

        /** This Bundle is managed in claude.ai and can't be changed through the API. */
        fun visitBundleOnCall(bundleOnCall: BetaBundleOnCallErrorDetails): T

        /**
         * The update adds an entry, and the list would hold more distinct entries than the limit.
         */
        fun visitPluginLimitExceeded(pluginLimitExceeded: BetaPluginLimitExceededErrorDetails): T

        /** The update adds a Plugin that is not available to the organization. */
        fun visitPluginNotAvailable(pluginNotAvailable: BetaPluginNotAvailableErrorDetails): T

        /**
         * The update adds an entry, and the request or the Bundle would hold more than the limit.
         */
        fun visitRepositoryLimitExceeded(
            repositoryLimitExceeded: BetaRepositoryLimitExceededErrorDetails
        ): T

        /** An added entry names nothing available to the organization. */
        fun visitRepositoryNotAvailable(
            repositoryNotAvailable: BetaRepositoryNotAvailableErrorDetails
        ): T

        /**
         * An added entry of `repositories` would raise read-only access that the Bundle grants, and
         * the request leaves `read_only_repositories` out.
         */
        fun visitRepositoryReadOnly(repositoryReadOnly: BetaRepositoryReadOnlyErrorDetails): T

        /**
         * An added entry is a former name of a repository that is available to the organization.
         */
        fun visitRepositoryRenamed(repositoryRenamed: BetaRepositoryRenamedErrorDetails): T

        /**
         * An added entry of `read_only_repositories` names a repository that the Bundle grants
         * write access to, and the request leaves `repositories` out.
         */
        fun visitRepositoryWritable(repositoryWritable: BetaRepositoryWritableErrorDetails): T

        /**
         * The update lets the credential match a request that it did not match before, or changes a
         * setting in `auth`, and leaves the secret out.
         */
        fun visitCredentialAuthRequired(
            credentialAuthRequired: BetaCredentialAuthRequiredErrorDetails
        ): T

        /** The request includes a host that no credential may reach. */
        fun visitCredentialHostNotAllowed(
            credentialHostNotAllowed: BetaCredentialHostNotAllowedErrorDetails
        ): T

        /**
         * The organization has a network rule that blocks requests to a host in the request or
         * requires approval for them.
         */
        fun visitCredentialHostRestricted(
            credentialHostRestricted: BetaCredentialHostRestrictedErrorDetails
        ): T

        /** The Bundle holds as many credentials as it can. Only a create returns this. */
        fun visitCredentialLimitExceeded(
            credentialLimitExceeded: BetaCredentialLimitExceededErrorDetails
        ): T

        /** Another credential of the Bundle has the same `allowed_hosts` and `path_prefixes`. */
        fun visitCredentialAlreadyExists(
            credentialAlreadyExists: BetaCredentialAlreadyExistsErrorDetails
        ): T

        /** `allowed_hosts` covers a host that a read-only credential of the Bundle also covers. */
        fun visitCredentialHostInUse(credentialHostInUse: BetaCredentialHostInUseErrorDetails): T

        /** The credential is read-only: it is changed in claude.ai. */
        fun visitCredentialReadOnly(credentialReadOnly: BetaCredentialReadOnlyErrorDetails): T

        /**
         * Bundle Credentials are not enabled for the organization. An organization owner can delete
         * the credential in claude.ai.
         */
        fun visitClaudeTagCredentialsNotEnabled(
            claudeTagCredentialsNotEnabled: BetaClaudeTagCredentialsNotEnabledErrorDetails
        ): T

        /** The Bundle holds as many Bundle Domains as it can. Only a create returns this. */
        fun visitDomainLimitExceeded(domainLimitExceeded: BetaDomainLimitExceededErrorDetails): T

        /** Another Bundle Domain of the Bundle has the same `match` and `action`. */
        fun visitDomainAlreadyExists(domainAlreadyExists: BetaDomainAlreadyExistsErrorDetails): T

        /** The Bundle Domain is read-only. */
        fun visitDomainReadOnly(domainReadOnly: BetaDomainReadOnlyErrorDetails): T

        /**
         * Maps an unknown variant of [ErrorDetails] to a value of type [T].
         *
         * An instance of [ErrorDetails] can contain an unknown variant if it was deserialized from
         * data that doesn't match any known variant. For example, if the SDK is on an older version
         * than the API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown ErrorDetails: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<ErrorDetails>(ErrorDetails::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ErrorDetails {
            val json = JsonValue.fromJsonNode(node)
            val errorCode = json.asObject().getOrNull()?.get("error_code")?.asString()?.getOrNull()

            when (errorCode) {
                "available_tools_limit_exceeded" -> {
                    return deserializeAvailableToolsLimitExceeded(node, json)
                }
                "claude_code_key_creator_not_member" -> {
                    return deserializeClaudeCodeKeyCreatorNotMember(node, json)
                }
                "claude_code_version_too_old" -> {
                    return deserializeClaudeCodeVersionTooOld(node, json)
                }
                "cmek_key_disabled" -> {
                    return deserializeCmekKeyDisabled(node, json)
                }
                "cmek_key_network_blocked" -> {
                    return deserializeCmekKeyNetworkBlocked(node, json)
                }
                "cmek_not_approved" -> {
                    return deserializeCmekNotApproved(node, json)
                }
                "compaction_block_ambiguous" -> {
                    return deserializeCompactionBlockAmbiguous(node, json)
                }
                "compaction_block_misplaced" -> {
                    return deserializeCompactionBlockMisplaced(node, json)
                }
                "compaction_content_mismatch" -> {
                    return deserializeCompactionContentMismatch(node, json)
                }
                "compaction_incomplete_turn" -> {
                    return deserializeCompactionIncompleteTurn(node, json)
                }
                "compaction_nothing_to_summarize" -> {
                    return deserializeCompactionNothingToSummarize(node, json)
                }
                "compaction_signature_invalid" -> {
                    return deserializeCompactionSignatureInvalid(node, json)
                }
                "compaction_too_many_tool_references" -> {
                    return deserializeCompactionTooManyToolReferences(node, json)
                }
                "compaction_tool_changes_mismatch" -> {
                    return deserializeCompactionToolChangesMismatch(node, json)
                }
                "image_dimensions_too_large" -> {
                    return deserializeImageDimensionsTooLarge(node, json)
                }
                "inference_geo_required" -> {
                    return deserializeInferenceGeoRequired(node, json)
                }
                "media_download_failed" -> {
                    return deserializeMediaDownloadFailed(node, json)
                }
                "media_processing_failed" -> {
                    return deserializeMediaProcessingFailed(node, json)
                }
                "organization_on_hold" -> {
                    return deserializeOrganizationOnHold(node, json)
                }
                "organization_url_fetch_disabled" -> {
                    return deserializeOrganizationUrlFetchDisabled(node, json)
                }
                "request_body_encoding_invalid" -> {
                    return deserializeRequestBodyEncodingInvalid(node, json)
                }
                "request_body_encoding_unsupported" -> {
                    return deserializeRequestBodyEncodingUnsupported(node, json)
                }
                "request_json_values_limit_exceeded" -> {
                    return deserializeRequestJsonValuesLimitExceeded(node, json)
                }
                "thread_already_continued" -> {
                    return deserializeThreadAlreadyContinued(node, json)
                }
                "thread_continue_in_flight" -> {
                    return deserializeThreadContinueInFlight(node, json)
                }
                "thread_fingerprint_mismatch" -> {
                    return deserializeThreadFingerprintMismatch(node, json)
                }
                "thread_unsupported_request" -> {
                    return deserializeThreadUnsupportedRequest(node, json)
                }
                "tool_name_conflict" -> {
                    return deserializeToolNameConflict(node, json)
                }
                "tool_reference_unresolved" -> {
                    return deserializeToolReferenceUnresolved(node, json)
                }
                "user_profile_required" -> {
                    return deserializeUserProfileRequired(node, json)
                }
                "linked_organization_billing_unavailable" -> {
                    return deserializeLinkedOrganizationBillingUnavailable(node, json)
                }
                "linked_organization_spend_limit_reached" -> {
                    return deserializeLinkedOrganizationSpendLimitReached(node, json)
                }
                "linked_billing_required" -> {
                    return deserializeLinkedBillingRequired(node, json)
                }
                "organization_media_urls_disabled" -> {
                    return deserializeOrganizationMediaUrlsDisabled(node, json)
                }
                "user_profile_billing_not_authorized" -> {
                    return deserializeUserProfileBillingNotAuthorized(node, json)
                }
                "user_profile_not_billable" -> {
                    return deserializeUserProfileNotBillable(node, json)
                }
                "thread_not_found" -> {
                    return deserializeThreadNotFound(node, json)
                }
                "skill_read_blocked_undecryptable" -> {
                    return deserializeSkillReadBlockedUndecryptable(node, json)
                }
                "request_body_too_large_after_decoding" -> {
                    return deserializeRequestBodyTooLargeAfterDecoding(node, json)
                }
                "contract_spend_limit_reached" -> {
                    return deserializeContractSpendLimitReached(node, json)
                }
                "enforced_spend_limit_reached" -> {
                    return deserializeEnforcedSpendLimitReached(node, json)
                }
                "ramp_limit_exceeded" -> {
                    return deserializeRampLimitExceeded(node, json)
                }
                "schema_compilation_rate_limit_exceeded" -> {
                    return deserializeSchemaCompilationRateLimitExceeded(node, json)
                }
                "cmek_key_unreachable" -> {
                    return deserializeCmekKeyUnreachable(node, json)
                }
                "storage_not_ready" -> {
                    return deserializeStorageNotReady(node, json)
                }
                "compaction_unavailable" -> {
                    return deserializeCompactionUnavailable(node, json)
                }
                "document_text_limit_exceeded" -> {
                    return deserializeDocumentTextLimitExceeded(node, json)
                }
                "workspace_human_review_disabled" -> {
                    return deserializeWorkspaceHumanReviewDisabled(node, json)
                }
                "storage_quota_exceeded" -> {
                    return deserializeStorageQuotaExceeded(node, json)
                }
                "file_not_downloadable" -> {
                    return deserializeFileNotDownloadable(node, json)
                }
                "file_expired" -> {
                    return deserializeFileExpired(node, json)
                }
                "cmek_context_unavailable" -> {
                    return deserializeCmekContextUnavailable(node, json)
                }
                "org_api_key_limit_exceeded" -> {
                    return deserializeOrgApiKeyLimitExceeded(node, json)
                }
                "workspace_api_key_limit_exceeded" -> {
                    return deserializeWorkspaceApiKeyLimitExceeded(node, json)
                }
                "api_key_requester_unconfirmed" -> {
                    return deserializeApiKeyRequesterUnconfirmed(node, json)
                }
                "sandbox_egress_restricted" -> {
                    return deserializeSandboxEgressRestricted(node, json)
                }
                "user_profile_not_found" -> {
                    return deserializeUserProfileNotFound(node, json)
                }
                "external_key_in_workspace_policy" -> {
                    return deserializeExternalKeyInWorkspacePolicy(node, json)
                }
                "already_member" -> {
                    return deserializeAlreadyMember(node, json)
                }
                "cannot_invite_emails_with_unverified_domains" -> {
                    return deserializeCannotInviteEmailsWithUnverifiedDomains(node, json)
                }
                "email_domain_not_allowed" -> {
                    return deserializeEmailDomainNotAllowed(node, json)
                }
                "invite_already_exists" -> {
                    return deserializeInviteAlreadyExists(node, json)
                }
                "org_member_limit_exceeded" -> {
                    return deserializeOrgMemberLimitExceeded(node, json)
                }
                "rbac_group_grants_owner_access" -> {
                    return deserializeRbacGroupGrantsOwnerAccess(node, json)
                }
                "rbac_group_owner_access_unconfirmed" -> {
                    return deserializeRbacGroupOwnerAccessUnconfirmed(node, json)
                }
                "cannot_remove_last_member" -> {
                    return deserializeCannotRemoveLastMember(node, json)
                }
                "concurrent_membership_change" -> {
                    return deserializeConcurrentMembershipChange(node, json)
                }
                "external_key_validation_failed" -> {
                    return deserializeExternalKeyValidationFailed(node, json)
                }
                "external_key_validation_timed_out" -> {
                    return deserializeExternalKeyValidationTimedOut(node, json)
                }
                "key_profile_mismatch" -> {
                    return deserializeKeyProfileMismatch(node, json)
                }
                "workspace_policy_violation" -> {
                    return deserializeWorkspacePolicyViolation(node, json)
                }
                "external_key_changed" -> {
                    return deserializeExternalKeyChanged(node, json)
                }
                "workspace_created_incomplete" -> {
                    return deserializeWorkspaceCreatedIncomplete(node, json)
                }
                "baa_confirmation_required" -> {
                    return deserializeBaaConfirmationRequired(node, json)
                }
                "storage_profile_mismatch" -> {
                    return deserializeStorageProfileMismatch(node, json)
                }
                "user_profile_cleared" -> {
                    return deserializeUserProfileCleared(node, json)
                }
                "change_outcome_unknown" -> {
                    return deserializeChangeOutcomeUnknown(node, json)
                }
                "storage_attached_during_archive" -> {
                    return deserializeStorageAttachedDuringArchive(node, json)
                }
                "workspace_member_limit_exceeded" -> {
                    return deserializeWorkspaceMemberLimitExceeded(node, json)
                }
                "compliance_api_in_use" -> {
                    return deserializeComplianceApiInUse(node, json)
                }
                "organization_type_not_supported" -> {
                    return deserializeOrganizationTypeNotSupported(node, json)
                }
                "parent_organization_required" -> {
                    return deserializeParentOrganizationRequired(node, json)
                }
                "rbac_role_not_found" -> {
                    return deserializeRbacRoleNotFound(node, json)
                }
                "unsupported_charset" -> {
                    return deserializeUnsupportedCharset(node, json)
                }
                "plugin_name_taken" -> {
                    return deserializePluginNameTaken(node, json)
                }
                "skill_name_taken" -> {
                    return deserializeSkillNameTaken(node, json)
                }
                "registration_pending" -> {
                    return deserializeRegistrationPending(node, json)
                }
                "scan_failed" -> {
                    return deserializeScanFailed(node, json)
                }
                "scan_pending" -> {
                    return deserializeScanPending(node, json)
                }
                "mcp_server_name_invalid" -> {
                    return deserializeMcpServerNameInvalid(node, json)
                }
                "resumption_request_changed" -> {
                    return deserializeResumptionRequestChanged(node, json)
                }
                "resumption_token_invalid" -> {
                    return deserializeResumptionTokenInvalid(node, json)
                }
                "resumption_token_required" -> {
                    return deserializeResumptionTokenRequired(node, json)
                }
                "resumption_token_unusable" -> {
                    return deserializeResumptionTokenUnusable(node, json)
                }
                "organization_mcp_servers_disabled" -> {
                    return deserializeOrganizationMcpServersDisabled(node, json)
                }
                "resumption_token_check_unavailable" -> {
                    return deserializeResumptionTokenCheckUnavailable(node, json)
                }
                "environment_create_disabled" -> {
                    return deserializeEnvironmentCreateDisabled(node, json)
                }
                "environment_archived" -> {
                    return deserializeEnvironmentArchived(node, json)
                }
                "invalid_config_type_change" -> {
                    return deserializeInvalidConfigTypeChange(node, json)
                }
                "environment_update_disabled" -> {
                    return deserializeEnvironmentUpdateDisabled(node, json)
                }
                "heartbeat_precondition_failed" -> {
                    return deserializeHeartbeatPreconditionFailed(node, json)
                }
                "invalid_metadata" -> {
                    return deserializeInvalidMetadata(node, json)
                }
                "authorization_check_unavailable" -> {
                    return deserializeAuthorizationCheckUnavailable(node, json)
                }
                "eligibility_list_not_found" -> {
                    return deserializeEligibilityListNotFound(node, json)
                }
                "eligibility_list_file_retired" -> {
                    return deserializeEligibilityListFileRetired(node, json)
                }
                "grant_required" -> {
                    return deserializeGrantRequired(node, json)
                }
                "organization_not_eligible" -> {
                    return deserializeOrganizationNotEligible(node, json)
                }
                "provider_not_allowed" -> {
                    return deserializeProviderNotAllowed(node, json)
                }
                "unsupported_region" -> {
                    return deserializeUnsupportedRegion(node, json)
                }
                "storage_already_registered" -> {
                    return deserializeStorageAlreadyRegistered(node, json)
                }
                "invalid_storage_arn" -> {
                    return deserializeInvalidStorageArn(node, json)
                }
                "external_storage_in_use" -> {
                    return deserializeExternalStorageInUse(node, json)
                }
                "external_storage_in_workspace_policy" -> {
                    return deserializeExternalStorageInWorkspacePolicy(node, json)
                }
                "storage_verification_failed" -> {
                    return deserializeStorageVerificationFailed(node, json)
                }
                "external_key_not_found" -> {
                    return deserializeExternalKeyNotFound(node, json)
                }
                "external_key_provider_mismatch" -> {
                    return deserializeExternalKeyProviderMismatch(node, json)
                }
                "gcp_project_not_verified" -> {
                    return deserializeGcpProjectNotVerified(node, json)
                }
                "region_not_supported" -> {
                    return deserializeRegionNotSupported(node, json)
                }
                "storage_not_approved" -> {
                    return deserializeStorageNotApproved(node, json)
                }
                "gcp_project_controlled_by_another_organization" -> {
                    return deserializeGcpProjectControlledByAnotherOrganization(node, json)
                }
                "storage_in_use" -> {
                    return deserializeStorageInUse(node, json)
                }
                "cannot_sign_out_primary_owner" -> {
                    return deserializeCannotSignOutPrimaryOwner(node, json)
                }
                "cannot_sign_out_self" -> {
                    return deserializeCannotSignOutSelf(node, json)
                }
                "organization_not_enrolled_in_beta" -> {
                    return deserializeOrganizationNotEnrolledInBeta(node, json)
                }
                "cannot_sign_out_managed_member" -> {
                    return deserializeCannotSignOutManagedMember(node, json)
                }
                "cannot_sign_out_membership_admin" -> {
                    return deserializeCannotSignOutMembershipAdmin(node, json)
                }
                "cannot_sign_out_owner" -> {
                    return deserializeCannotSignOutOwner(node, json)
                }
                "cannot_sign_out_privileged_member" -> {
                    return deserializeCannotSignOutPrivilegedMember(node, json)
                }
                "approval_required" -> {
                    return deserializeApprovalRequired(node, json)
                }
                "external_storage_not_available" -> {
                    return deserializeExternalStorageNotAvailable(node, json)
                }
                "human_review_not_available" -> {
                    return deserializeHumanReviewNotAvailable(node, json)
                }
                "human_review_on_with_external_storage" -> {
                    return deserializeHumanReviewOnWithExternalStorage(node, json)
                }
                "storage_capacity_reached" -> {
                    return deserializeStorageCapacityReached(node, json)
                }
                "storage_not_attachable" -> {
                    return deserializeStorageNotAttachable(node, json)
                }
                "transcripts_storage_required" -> {
                    return deserializeTranscriptsStorageRequired(node, json)
                }
                "storage_attach_limit_reached" -> {
                    return deserializeStorageAttachLimitReached(node, json)
                }
                "storage_profile_still_required" -> {
                    return deserializeStorageProfileStillRequired(node, json)
                }
                "storage_changed_concurrently" -> {
                    return deserializeStorageChangedConcurrently(node, json)
                }
                "workspace_changed_concurrently" -> {
                    return deserializeWorkspaceChangedConcurrently(node, json)
                }
                "ip_not_in_allowed_range" -> {
                    return deserializeIpNotInAllowedRange(node, json)
                }
                "ip_allowlist_cannot_remove_last_range" -> {
                    return deserializeIpAllowlistCannotRemoveLastRange(node, json)
                }
                "ip_allowlist_duplicate_range" -> {
                    return deserializeIpAllowlistDuplicateRange(node, json)
                }
                "ip_allowlist_range_too_broad" -> {
                    return deserializeIpAllowlistRangeTooBroad(node, json)
                }
                "ip_allowlist_too_many_changes" -> {
                    return deserializeIpAllowlistTooManyChanges(node, json)
                }
                "ip_allowlist_too_many_ranges" -> {
                    return deserializeIpAllowlistTooManyRanges(node, json)
                }
                "ip_allowlist_would_lock_out" -> {
                    return deserializeIpAllowlistWouldLockOut(node, json)
                }
                "ip_allowlist_changes_disabled" -> {
                    return deserializeIpAllowlistChangesDisabled(node, json)
                }
                "ip_allowlist_busy" -> {
                    return deserializeIpAllowlistBusy(node, json)
                }
                "ip_allowlist_version_mismatch" -> {
                    return deserializeIpAllowlistVersionMismatch(node, json)
                }
                "report_page_too_large" -> {
                    return deserializeReportPageTooLarge(node, json)
                }
                "too_many_report_groups" -> {
                    return deserializeTooManyReportGroups(node, json)
                }
                "spend_limits_admin_api_writes_not_enabled" -> {
                    return deserializeSpendLimitsAdminApiWritesNotEnabled(node, json)
                }
                "too_many_connectors" -> {
                    return deserializeTooManyConnectors(node, json)
                }
                "too_many_connector_requests" -> {
                    return deserializeTooManyConnectorRequests(node, json)
                }
                "connector_previously_removed" -> {
                    return deserializeConnectorPreviouslyRemoved(node, json)
                }
                "connector_request_denied" -> {
                    return deserializeConnectorRequestDenied(node, json)
                }
                "connector_requires_setup" -> {
                    return deserializeConnectorRequiresSetup(node, json)
                }
                "connector_unavailable" -> {
                    return deserializeConnectorUnavailable(node, json)
                }
                "legal_attestation_required" -> {
                    return deserializeLegalAttestationRequired(node, json)
                }
                "block_not_removed" -> {
                    return deserializeBlockNotRemoved(node, json)
                }
                "connector_request_approved" -> {
                    return deserializeConnectorRequestApproved(node, json)
                }
                "block_not_recorded" -> {
                    return deserializeBlockNotRecorded(node, json)
                }
                "tag_key_not_list" -> {
                    return deserializeTagKeyNotList(node, json)
                }
                "invalid_tag_value" -> {
                    return deserializeInvalidTagValue(node, json)
                }
                "tag_key_archived" -> {
                    return deserializeTagKeyArchived(node, json)
                }
                "too_many_listed_tag_values" -> {
                    return deserializeTooManyListedTagValues(node, json)
                }
                "tag_value_archived" -> {
                    return deserializeTagValueArchived(node, json)
                }
                "tag_value_not_on_list" -> {
                    return deserializeTagValueNotOnList(node, json)
                }
                "too_many_unlisted_tag_values" -> {
                    return deserializeTooManyUnlistedTagValues(node, json)
                }
                "unknown_tag_key" -> {
                    return deserializeUnknownTagKey(node, json)
                }
                "request_body_timeout" -> {
                    return deserializeRequestBodyTimeout(node, json)
                }
                "settings_document_limit_exceeded" -> {
                    return deserializeSettingsDocumentLimitExceeded(node, json)
                }
                "settings_history_limit_exceeded" -> {
                    return deserializeSettingsHistoryLimitExceeded(node, json)
                }
                "cmek_feature_unsupported" -> {
                    return deserializeCmekFeatureUnsupported(node, json)
                }
                "rbac_group_managed_settings_not_found" -> {
                    return deserializeRbacGroupManagedSettingsNotFound(node, json)
                }
                "rbac_group_order_limit_exceeded" -> {
                    return deserializeRbacGroupOrderLimitExceeded(node, json)
                }
                "rbac_group_not_found" -> {
                    return deserializeRbacGroupNotFound(node, json)
                }
                "slack_channel_set_up_settings_refused" -> {
                    return deserializeSlackChannelSetUpSettingsRefused(node, json)
                }
                "api_key_scope_missing" -> {
                    return deserializeApiKeyScopeMissing(node, json)
                }
                "claude_tag_writes_not_enabled" -> {
                    return deserializeClaudeTagWritesNotEnabled(node, json)
                }
                "compliance_configuration_restricted" -> {
                    return deserializeComplianceConfigurationRestricted(node, json)
                }
                "organization_level_scoped_api_key_required" -> {
                    return deserializeOrganizationLevelScopedApiKeyRequired(node, json)
                }
                "environment_not_found" -> {
                    return deserializeEnvironmentNotFound(node, json)
                }
                "slack_channel_set_up_environment_not_found" -> {
                    return deserializeSlackChannelSetUpEnvironmentNotFound(node, json)
                }
                "slack_channel_set_up_settings_conflict" -> {
                    return deserializeSlackChannelSetUpSettingsConflict(node, json)
                }
                "bundle_limit_exceeded" -> {
                    return deserializeBundleLimitExceeded(node, json)
                }
                "cmek_not_ruled_out" -> {
                    return deserializeCmekNotRuledOut(node, json)
                }
                "cmek_operation_unsupported" -> {
                    return deserializeCmekOperationUnsupported(node, json)
                }
                "remote_sessions_not_enabled" -> {
                    return deserializeRemoteSessionsNotEnabled(node, json)
                }
                "bundle_attachment_not_supported" -> {
                    return deserializeBundleAttachmentNotSupported(node, json)
                }
                "bundle_on_call" -> {
                    return deserializeBundleOnCall(node, json)
                }
                "plugin_limit_exceeded" -> {
                    return deserializePluginLimitExceeded(node, json)
                }
                "plugin_not_available" -> {
                    return deserializePluginNotAvailable(node, json)
                }
                "repository_limit_exceeded" -> {
                    return deserializeRepositoryLimitExceeded(node, json)
                }
                "repository_not_available" -> {
                    return deserializeRepositoryNotAvailable(node, json)
                }
                "repository_read_only" -> {
                    return deserializeRepositoryReadOnly(node, json)
                }
                "repository_renamed" -> {
                    return deserializeRepositoryRenamed(node, json)
                }
                "repository_writable" -> {
                    return deserializeRepositoryWritable(node, json)
                }
                "credential_auth_required" -> {
                    return deserializeCredentialAuthRequired(node, json)
                }
                "credential_host_not_allowed" -> {
                    return deserializeCredentialHostNotAllowed(node, json)
                }
                "credential_host_restricted" -> {
                    return deserializeCredentialHostRestricted(node, json)
                }
                "credential_limit_exceeded" -> {
                    return deserializeCredentialLimitExceeded(node, json)
                }
                "credential_already_exists" -> {
                    return deserializeCredentialAlreadyExists(node, json)
                }
                "credential_host_in_use" -> {
                    return deserializeCredentialHostInUse(node, json)
                }
                "credential_read_only" -> {
                    return deserializeCredentialReadOnly(node, json)
                }
                "claude_tag_credentials_not_enabled" -> {
                    return deserializeClaudeTagCredentialsNotEnabled(node, json)
                }
                "domain_limit_exceeded" -> {
                    return deserializeDomainLimitExceeded(node, json)
                }
                "domain_already_exists" -> {
                    return deserializeDomainAlreadyExists(node, json)
                }
                "domain_read_only" -> {
                    return deserializeDomainReadOnly(node, json)
                }
            }

            return ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeAvailableToolsLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<AvailableToolsLimitExceededErrorDetails>())
                ?.let { ErrorDetails(availableToolsLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeClaudeCodeKeyCreatorNotMember(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ClaudeCodeKeyCreatorNotMemberErrorDetails>())
                ?.let { ErrorDetails(claudeCodeKeyCreatorNotMember = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeClaudeCodeVersionTooOld(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ClaudeCodeVersionTooOldErrorDetails>())
                ?.let { ErrorDetails(claudeCodeVersionTooOld = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCmekKeyDisabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CmekKeyDisabledErrorDetails>())?.let {
                ErrorDetails(cmekKeyDisabled = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCmekKeyNetworkBlocked(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CmekKeyNetworkBlockedErrorDetails>())?.let {
                ErrorDetails(cmekKeyNetworkBlocked = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCmekNotApproved(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CmekNotApprovedErrorDetails>())?.let {
                ErrorDetails(cmekNotApproved = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionBlockAmbiguous(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CompactionBlockAmbiguousErrorDetails>())
                ?.let { ErrorDetails(compactionBlockAmbiguous = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionBlockMisplaced(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CompactionBlockMisplacedErrorDetails>())
                ?.let { ErrorDetails(compactionBlockMisplaced = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionContentMismatch(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CompactionContentMismatchErrorDetails>())
                ?.let { ErrorDetails(compactionContentMismatch = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionIncompleteTurn(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CompactionIncompleteTurnErrorDetails>())
                ?.let { ErrorDetails(compactionIncompleteTurn = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionNothingToSummarize(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CompactionNothingToSummarizeErrorDetails>())
                ?.let { ErrorDetails(compactionNothingToSummarize = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionSignatureInvalid(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CompactionSignatureInvalidErrorDetails>())
                ?.let { ErrorDetails(compactionSignatureInvalid = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionTooManyToolReferences(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<CompactionTooManyToolReferencesErrorDetails>(),
                )
                ?.let { ErrorDetails(compactionTooManyToolReferences = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionToolChangesMismatch(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CompactionToolChangesMismatchErrorDetails>())
                ?.let { ErrorDetails(compactionToolChangesMismatch = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeImageDimensionsTooLarge(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ImageDimensionsTooLargeErrorDetails>())
                ?.let { ErrorDetails(imageDimensionsTooLarge = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeInferenceGeoRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<InferenceGeoRequiredErrorDetails>())?.let {
                ErrorDetails(inferenceGeoRequired = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeMediaDownloadFailed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<MediaDownloadFailedErrorDetails>())?.let {
                ErrorDetails(mediaDownloadFailed = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeMediaProcessingFailed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<MediaProcessingFailedErrorDetails>())?.let {
                ErrorDetails(mediaProcessingFailed = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrganizationOnHold(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<OrganizationOnHoldErrorDetails>())?.let {
                ErrorDetails(organizationOnHold = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrganizationUrlFetchDisabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<OrganizationUrlFetchDisabledErrorDetails>())
                ?.let { ErrorDetails(organizationUrlFetchDisabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRequestBodyEncodingInvalid(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<RequestBodyEncodingInvalidErrorDetails>())
                ?.let { ErrorDetails(requestBodyEncodingInvalid = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRequestBodyEncodingUnsupported(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<RequestBodyEncodingUnsupportedErrorDetails>(),
                )
                ?.let { ErrorDetails(requestBodyEncodingUnsupported = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRequestJsonValuesLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<RequestJsonValuesLimitExceededErrorDetails>(),
                )
                ?.let { ErrorDetails(requestJsonValuesLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeThreadAlreadyContinued(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ThreadAlreadyContinuedErrorDetails>())?.let {
                ErrorDetails(threadAlreadyContinued = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeThreadContinueInFlight(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ThreadContinueInFlightErrorDetails>())?.let {
                ErrorDetails(threadContinueInFlight = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeThreadFingerprintMismatch(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ThreadFingerprintMismatchErrorDetails>())
                ?.let { ErrorDetails(threadFingerprintMismatch = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeThreadUnsupportedRequest(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ThreadUnsupportedRequestErrorDetails>())
                ?.let { ErrorDetails(threadUnsupportedRequest = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeToolNameConflict(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ToolNameConflictErrorDetails>())?.let {
                ErrorDetails(toolNameConflict = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeToolReferenceUnresolved(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ToolReferenceUnresolvedErrorDetails>())
                ?.let { ErrorDetails(toolReferenceUnresolved = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeUserProfileRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<UserProfileRequiredErrorDetails>())?.let {
                ErrorDetails(userProfileRequired = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeLinkedOrganizationBillingUnavailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<LinkedOrganizationBillingUnavailableErrorDetails>(),
                )
                ?.let { ErrorDetails(linkedOrganizationBillingUnavailable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeLinkedOrganizationSpendLimitReached(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<LinkedOrganizationSpendLimitReachedErrorDetails>(),
                )
                ?.let { ErrorDetails(linkedOrganizationSpendLimitReached = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeLinkedBillingRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<LinkedBillingRequiredErrorDetails>())?.let {
                ErrorDetails(linkedBillingRequired = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrganizationMediaUrlsDisabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<OrganizationMediaUrlsDisabledErrorDetails>())
                ?.let { ErrorDetails(organizationMediaUrlsDisabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeUserProfileBillingNotAuthorized(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<UserProfileBillingNotAuthorizedErrorDetails>(),
                )
                ?.let { ErrorDetails(userProfileBillingNotAuthorized = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeUserProfileNotBillable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<UserProfileNotBillableErrorDetails>())?.let {
                ErrorDetails(userProfileNotBillable = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeThreadNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ThreadNotFoundErrorDetails>())?.let {
                ErrorDetails(threadNotFound = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSkillReadBlockedUndecryptable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<SkillReadBlockedUndecryptableErrorDetails>())
                ?.let { ErrorDetails(skillReadBlockedUndecryptable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRequestBodyTooLargeAfterDecoding(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<RequestBodyTooLargeAfterDecodingErrorDetails>(),
                )
                ?.let { ErrorDetails(requestBodyTooLargeAfterDecoding = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeContractSpendLimitReached(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ContractSpendLimitReachedErrorDetails>())
                ?.let { ErrorDetails(contractSpendLimitReached = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeEnforcedSpendLimitReached(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<EnforcedSpendLimitReachedErrorDetails>())
                ?.let { ErrorDetails(enforcedSpendLimitReached = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRampLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<RampLimitExceededErrorDetails>())?.let {
                ErrorDetails(rampLimitExceeded = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSchemaCompilationRateLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<SchemaCompilationRateLimitExceededErrorDetails>(),
                )
                ?.let { ErrorDetails(schemaCompilationRateLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCmekKeyUnreachable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CmekKeyUnreachableErrorDetails>())?.let {
                ErrorDetails(cmekKeyUnreachable = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageNotReady(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<StorageNotReadyErrorDetails>())?.let {
                ErrorDetails(storageNotReady = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCompactionUnavailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CompactionUnavailableErrorDetails>())?.let {
                ErrorDetails(compactionUnavailable = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeDocumentTextLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<DocumentTextLimitExceededErrorDetails>())
                ?.let { ErrorDetails(documentTextLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeWorkspaceHumanReviewDisabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<WorkspaceHumanReviewDisabledErrorDetails>())
                ?.let { ErrorDetails(workspaceHumanReviewDisabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageQuotaExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<StorageQuotaExceededErrorDetails>())?.let {
                ErrorDetails(storageQuotaExceeded = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeFileNotDownloadable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<FileNotDownloadableErrorDetails>())?.let {
                ErrorDetails(fileNotDownloadable = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeFileExpired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<FileExpiredErrorDetails>())?.let {
                ErrorDetails(fileExpired = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCmekContextUnavailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CmekContextUnavailableErrorDetails>())?.let {
                ErrorDetails(cmekContextUnavailable = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrgApiKeyLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<OrgApiKeyLimitExceededErrorDetails>())?.let {
                ErrorDetails(orgApiKeyLimitExceeded = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeWorkspaceApiKeyLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<WorkspaceApiKeyLimitExceededErrorDetails>())
                ?.let { ErrorDetails(workspaceApiKeyLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeApiKeyRequesterUnconfirmed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ApiKeyRequesterUnconfirmedErrorDetails>())
                ?.let { ErrorDetails(apiKeyRequesterUnconfirmed = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSandboxEgressRestricted(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<SandboxEgressRestrictedErrorDetails>())
                ?.let { ErrorDetails(sandboxEgressRestricted = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeUserProfileNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<UserProfileNotFoundErrorDetails>())?.let {
                ErrorDetails(userProfileNotFound = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalKeyInWorkspacePolicy(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ExternalKeyInWorkspacePolicyErrorDetails>())
                ?.let { ErrorDetails(externalKeyInWorkspacePolicy = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeAlreadyMember(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<AlreadyMemberErrorDetails>())?.let {
                ErrorDetails(alreadyMember = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCannotInviteEmailsWithUnverifiedDomains(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<CannotInviteEmailsWithUnverifiedDomainsErrorDetails>(),
                )
                ?.let { ErrorDetails(cannotInviteEmailsWithUnverifiedDomains = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeEmailDomainNotAllowed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<EmailDomainNotAllowedErrorDetails>())?.let {
                ErrorDetails(emailDomainNotAllowed = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeInviteAlreadyExists(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<InviteAlreadyExistsErrorDetails>())?.let {
                ErrorDetails(inviteAlreadyExists = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrgMemberLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<OrgMemberLimitExceededErrorDetails>())?.let {
                ErrorDetails(orgMemberLimitExceeded = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRbacGroupGrantsOwnerAccess(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<RbacGroupGrantsOwnerAccessErrorDetails>())
                ?.let { ErrorDetails(rbacGroupGrantsOwnerAccess = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRbacGroupOwnerAccessUnconfirmed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<RbacGroupOwnerAccessUnconfirmedErrorDetails>(),
                )
                ?.let { ErrorDetails(rbacGroupOwnerAccessUnconfirmed = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCannotRemoveLastMember(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<CannotRemoveLastMemberErrorDetails>())?.let {
                ErrorDetails(cannotRemoveLastMember = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeConcurrentMembershipChange(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ConcurrentMembershipChangeErrorDetails>())
                ?.let { ErrorDetails(concurrentMembershipChange = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalKeyValidationFailed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ExternalKeyValidationFailedErrorDetails>())
                ?.let { ErrorDetails(externalKeyValidationFailed = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalKeyValidationTimedOut(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ExternalKeyValidationTimedOutErrorDetails>())
                ?.let { ErrorDetails(externalKeyValidationTimedOut = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeKeyProfileMismatch(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<KeyProfileMismatchErrorDetails>())?.let {
                ErrorDetails(keyProfileMismatch = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeWorkspacePolicyViolation(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<WorkspacePolicyViolationErrorDetails>())
                ?.let { ErrorDetails(workspacePolicyViolation = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalKeyChanged(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ExternalKeyChangedErrorDetails>())?.let {
                ErrorDetails(externalKeyChanged = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeWorkspaceCreatedIncomplete(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<WorkspaceCreatedIncompleteErrorDetails>())
                ?.let { ErrorDetails(workspaceCreatedIncomplete = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeBaaConfirmationRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BaaConfirmationRequiredErrorDetails>())
                ?.let { ErrorDetails(baaConfirmationRequired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageProfileMismatch(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<StorageProfileMismatchErrorDetails>())?.let {
                ErrorDetails(storageProfileMismatch = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeUserProfileCleared(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<UserProfileClearedErrorDetails>())?.let {
                ErrorDetails(userProfileCleared = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeChangeOutcomeUnknown(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ChangeOutcomeUnknownErrorDetails>())?.let {
                ErrorDetails(changeOutcomeUnknown = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageAttachedDuringArchive(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<StorageAttachedDuringArchiveErrorDetails>())
                ?.let { ErrorDetails(storageAttachedDuringArchive = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeWorkspaceMemberLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<WorkspaceMemberLimitExceededErrorDetails>())
                ?.let { ErrorDetails(workspaceMemberLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeComplianceApiInUse(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ComplianceApiInUseErrorDetails>())?.let {
                ErrorDetails(complianceApiInUse = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrganizationTypeNotSupported(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<OrganizationTypeNotSupportedErrorDetails>())
                ?.let { ErrorDetails(organizationTypeNotSupported = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeParentOrganizationRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ParentOrganizationRequiredErrorDetails>())
                ?.let { ErrorDetails(parentOrganizationRequired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRbacRoleNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<RbacRoleNotFoundErrorDetails>())?.let {
                ErrorDetails(rbacRoleNotFound = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeUnsupportedCharset(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<UnsupportedCharsetErrorDetails>())?.let {
                ErrorDetails(unsupportedCharset = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializePluginNameTaken(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<PluginNameTakenErrorDetails>())?.let {
                ErrorDetails(pluginNameTaken = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSkillNameTaken(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<SkillNameTakenErrorDetails>())?.let {
                ErrorDetails(skillNameTaken = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRegistrationPending(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<RegistrationPendingErrorDetails>())?.let {
                ErrorDetails(registrationPending = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeScanFailed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ScanFailedErrorDetails>())?.let {
                ErrorDetails(scanFailed = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeScanPending(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<ScanPendingErrorDetails>())?.let {
                ErrorDetails(scanPending = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeMcpServerNameInvalid(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaMcpServerNameInvalidErrorDetails>())
                ?.let { ErrorDetails(mcpServerNameInvalid = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeResumptionRequestChanged(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaResumptionRequestChangedErrorDetails>())
                ?.let { ErrorDetails(resumptionRequestChanged = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeResumptionTokenInvalid(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaResumptionTokenInvalidErrorDetails>())
                ?.let { ErrorDetails(resumptionTokenInvalid = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeResumptionTokenRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaResumptionTokenRequiredErrorDetails>())
                ?.let { ErrorDetails(resumptionTokenRequired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeResumptionTokenUnusable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaResumptionTokenUnusableErrorDetails>())
                ?.let { ErrorDetails(resumptionTokenUnusable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrganizationMcpServersDisabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaOrganizationMcpServersDisabledErrorDetails>(),
                )
                ?.let { ErrorDetails(organizationMcpServersDisabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeResumptionTokenCheckUnavailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaResumptionTokenCheckUnavailableErrorDetails>(),
                )
                ?.let { ErrorDetails(resumptionTokenCheckUnavailable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeEnvironmentCreateDisabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaEnvironmentCreateDisabledErrorDetails>())
                ?.let { ErrorDetails(environmentCreateDisabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeEnvironmentArchived(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaEnvironmentArchivedErrorDetails>())
                ?.let { ErrorDetails(environmentArchived = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeInvalidConfigTypeChange(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaInvalidConfigTypeChangeErrorDetails>())
                ?.let { ErrorDetails(invalidConfigTypeChange = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeEnvironmentUpdateDisabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaEnvironmentUpdateDisabledErrorDetails>())
                ?.let { ErrorDetails(environmentUpdateDisabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeHeartbeatPreconditionFailed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaHeartbeatPreconditionFailedErrorDetails>(),
                )
                ?.let { ErrorDetails(heartbeatPreconditionFailed = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeInvalidMetadata(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaInvalidMetadataErrorDetails>())?.let {
                ErrorDetails(invalidMetadata = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeAuthorizationCheckUnavailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaAuthorizationCheckUnavailableErrorDetails>(),
                )
                ?.let { ErrorDetails(authorizationCheckUnavailable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeEligibilityListNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaEligibilityListNotFoundErrorDetails>())
                ?.let { ErrorDetails(eligibilityListNotFound = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeEligibilityListFileRetired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaEligibilityListFileRetiredErrorDetails>(),
                )
                ?.let { ErrorDetails(eligibilityListFileRetired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeGrantRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaGrantRequiredErrorDetails>())?.let {
                ErrorDetails(grantRequired = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrganizationNotEligible(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaOrganizationNotEligibleErrorDetails>())
                ?.let { ErrorDetails(organizationNotEligible = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeProviderNotAllowed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaProviderNotAllowedErrorDetails>())?.let {
                ErrorDetails(providerNotAllowed = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeUnsupportedRegion(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaUnsupportedRegionErrorDetails>())?.let {
                ErrorDetails(unsupportedRegion = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageAlreadyRegistered(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaStorageAlreadyRegisteredErrorDetails>())
                ?.let { ErrorDetails(storageAlreadyRegistered = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeInvalidStorageArn(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaInvalidStorageArnErrorDetails>())?.let {
                ErrorDetails(invalidStorageArn = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalStorageInUse(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaExternalStorageInUseErrorDetails>())
                ?.let { ErrorDetails(externalStorageInUse = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalStorageInWorkspacePolicy(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaExternalStorageInWorkspacePolicyErrorDetails>(),
                )
                ?.let { ErrorDetails(externalStorageInWorkspacePolicy = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageVerificationFailed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaStorageVerificationFailedErrorDetails>())
                ?.let { ErrorDetails(storageVerificationFailed = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalKeyNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaExternalKeyNotFoundErrorDetails>())
                ?.let { ErrorDetails(externalKeyNotFound = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalKeyProviderMismatch(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaExternalKeyProviderMismatchErrorDetails>(),
                )
                ?.let { ErrorDetails(externalKeyProviderMismatch = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeGcpProjectNotVerified(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaGcpProjectNotVerifiedErrorDetails>())
                ?.let { ErrorDetails(gcpProjectNotVerified = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRegionNotSupported(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRegionNotSupportedErrorDetails>())?.let {
                ErrorDetails(regionNotSupported = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageNotApproved(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaStorageNotApprovedErrorDetails>())?.let {
                ErrorDetails(storageNotApproved = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeGcpProjectControlledByAnotherOrganization(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaGcpProjectControlledByAnotherOrganizationErrorDetails>(),
                )
                ?.let { ErrorDetails(gcpProjectControlledByAnotherOrganization = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageInUse(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaStorageInUseErrorDetails>())?.let {
                ErrorDetails(storageInUse = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCannotSignOutPrimaryOwner(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCannotSignOutPrimaryOwnerErrorDetails>())
                ?.let { ErrorDetails(cannotSignOutPrimaryOwner = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCannotSignOutSelf(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCannotSignOutSelfErrorDetails>())?.let {
                ErrorDetails(cannotSignOutSelf = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrganizationNotEnrolledInBeta(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaOrganizationNotEnrolledInBetaErrorDetails>(),
                )
                ?.let { ErrorDetails(organizationNotEnrolledInBeta = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCannotSignOutManagedMember(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaCannotSignOutManagedMemberErrorDetails>(),
                )
                ?.let { ErrorDetails(cannotSignOutManagedMember = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCannotSignOutMembershipAdmin(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaCannotSignOutMembershipAdminErrorDetails>(),
                )
                ?.let { ErrorDetails(cannotSignOutMembershipAdmin = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCannotSignOutOwner(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCannotSignOutOwnerErrorDetails>())?.let {
                ErrorDetails(cannotSignOutOwner = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCannotSignOutPrivilegedMember(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaCannotSignOutPrivilegedMemberErrorDetails>(),
                )
                ?.let { ErrorDetails(cannotSignOutPrivilegedMember = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeApprovalRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaApprovalRequiredErrorDetails>())?.let {
                ErrorDetails(approvalRequired = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeExternalStorageNotAvailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaExternalStorageNotAvailableErrorDetails>(),
                )
                ?.let { ErrorDetails(externalStorageNotAvailable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeHumanReviewNotAvailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaHumanReviewNotAvailableErrorDetails>())
                ?.let { ErrorDetails(humanReviewNotAvailable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeHumanReviewOnWithExternalStorage(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaHumanReviewOnWithExternalStorageErrorDetails>(),
                )
                ?.let { ErrorDetails(humanReviewOnWithExternalStorage = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageCapacityReached(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaStorageCapacityReachedErrorDetails>())
                ?.let { ErrorDetails(storageCapacityReached = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageNotAttachable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaStorageNotAttachableErrorDetails>())
                ?.let { ErrorDetails(storageNotAttachable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTranscriptsStorageRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaTranscriptsStorageRequiredErrorDetails>(),
                )
                ?.let { ErrorDetails(transcriptsStorageRequired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageAttachLimitReached(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaStorageAttachLimitReachedErrorDetails>())
                ?.let { ErrorDetails(storageAttachLimitReached = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageProfileStillRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaStorageProfileStillRequiredErrorDetails>(),
                )
                ?.let { ErrorDetails(storageProfileStillRequired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeStorageChangedConcurrently(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaStorageChangedConcurrentlyErrorDetails>(),
                )
                ?.let { ErrorDetails(storageChangedConcurrently = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeWorkspaceChangedConcurrently(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaWorkspaceChangedConcurrentlyErrorDetails>(),
                )
                ?.let { ErrorDetails(workspaceChangedConcurrently = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpNotInAllowedRange(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaIpNotInAllowedRangeErrorDetails>())
                ?.let { ErrorDetails(ipNotInAllowedRange = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistCannotRemoveLastRange(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaIpAllowlistCannotRemoveLastRangeErrorDetails>(),
                )
                ?.let { ErrorDetails(ipAllowlistCannotRemoveLastRange = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistDuplicateRange(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaIpAllowlistDuplicateRangeErrorDetails>())
                ?.let { ErrorDetails(ipAllowlistDuplicateRange = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistRangeTooBroad(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaIpAllowlistRangeTooBroadErrorDetails>())
                ?.let { ErrorDetails(ipAllowlistRangeTooBroad = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistTooManyChanges(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaIpAllowlistTooManyChangesErrorDetails>())
                ?.let { ErrorDetails(ipAllowlistTooManyChanges = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistTooManyRanges(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaIpAllowlistTooManyRangesErrorDetails>())
                ?.let { ErrorDetails(ipAllowlistTooManyRanges = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistWouldLockOut(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaIpAllowlistWouldLockOutErrorDetails>())
                ?.let { ErrorDetails(ipAllowlistWouldLockOut = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistChangesDisabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaIpAllowlistChangesDisabledErrorDetails>(),
                )
                ?.let { ErrorDetails(ipAllowlistChangesDisabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistBusy(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaIpAllowlistBusyErrorDetails>())?.let {
                ErrorDetails(ipAllowlistBusy = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeIpAllowlistVersionMismatch(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaIpAllowlistVersionMismatchErrorDetails>(),
                )
                ?.let { ErrorDetails(ipAllowlistVersionMismatch = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeReportPageTooLarge(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaReportPageTooLargeErrorDetails>())?.let {
                ErrorDetails(reportPageTooLarge = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTooManyReportGroups(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTooManyReportGroupsErrorDetails>())
                ?.let { ErrorDetails(tooManyReportGroups = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSpendLimitsAdminApiWritesNotEnabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaSpendLimitsAdminApiWritesNotEnabledErrorDetails>(),
                )
                ?.let { ErrorDetails(spendLimitsAdminApiWritesNotEnabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTooManyConnectors(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTooManyConnectorsErrorDetails>())?.let {
                ErrorDetails(tooManyConnectors = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTooManyConnectorRequests(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTooManyConnectorRequestsErrorDetails>())
                ?.let { ErrorDetails(tooManyConnectorRequests = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeConnectorPreviouslyRemoved(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaConnectorPreviouslyRemovedErrorDetails>(),
                )
                ?.let { ErrorDetails(connectorPreviouslyRemoved = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeConnectorRequestDenied(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaConnectorRequestDeniedErrorDetails>())
                ?.let { ErrorDetails(connectorRequestDenied = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeConnectorRequiresSetup(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaConnectorRequiresSetupErrorDetails>())
                ?.let { ErrorDetails(connectorRequiresSetup = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeConnectorUnavailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaConnectorUnavailableErrorDetails>())
                ?.let { ErrorDetails(connectorUnavailable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeLegalAttestationRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaLegalAttestationRequiredErrorDetails>())
                ?.let { ErrorDetails(legalAttestationRequired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeBlockNotRemoved(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaBlockNotRemovedErrorDetails>())?.let {
                ErrorDetails(blockNotRemoved = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeConnectorRequestApproved(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaConnectorRequestApprovedErrorDetails>())
                ?.let { ErrorDetails(connectorRequestApproved = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeBlockNotRecorded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaBlockNotRecordedErrorDetails>())?.let {
                ErrorDetails(blockNotRecorded = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTagKeyNotList(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTagKeyNotListErrorDetails>())?.let {
                ErrorDetails(tagKeyNotList = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeInvalidTagValue(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaInvalidTagValueErrorDetails>())?.let {
                ErrorDetails(invalidTagValue = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTagKeyArchived(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTagKeyArchivedErrorDetails>())?.let {
                ErrorDetails(tagKeyArchived = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTooManyListedTagValues(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTooManyListedTagValuesErrorDetails>())
                ?.let { ErrorDetails(tooManyListedTagValues = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTagValueArchived(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTagValueArchivedErrorDetails>())?.let {
                ErrorDetails(tagValueArchived = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTagValueNotOnList(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTagValueNotOnListErrorDetails>())?.let {
                ErrorDetails(tagValueNotOnList = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeTooManyUnlistedTagValues(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaTooManyUnlistedTagValuesErrorDetails>())
                ?.let { ErrorDetails(tooManyUnlistedTagValues = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeUnknownTagKey(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaUnknownTagKeyErrorDetails>())?.let {
                ErrorDetails(unknownTagKey = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRequestBodyTimeout(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRequestBodyTimeoutErrorDetails>())?.let {
                ErrorDetails(requestBodyTimeout = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSettingsDocumentLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaSettingsDocumentLimitExceededErrorDetails>(),
                )
                ?.let { ErrorDetails(settingsDocumentLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSettingsHistoryLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaSettingsHistoryLimitExceededErrorDetails>(),
                )
                ?.let { ErrorDetails(settingsHistoryLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCmekFeatureUnsupported(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCmekFeatureUnsupportedErrorDetails>())
                ?.let { ErrorDetails(cmekFeatureUnsupported = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRbacGroupManagedSettingsNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaRbacGroupManagedSettingsNotFoundErrorDetails>(),
                )
                ?.let { ErrorDetails(rbacGroupManagedSettingsNotFound = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRbacGroupOrderLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaRbacGroupOrderLimitExceededErrorDetails>(),
                )
                ?.let { ErrorDetails(rbacGroupOrderLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRbacGroupNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRbacGroupNotFoundErrorDetails>())?.let {
                ErrorDetails(rbacGroupNotFound = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSlackChannelSetUpSettingsRefused(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaSlackChannelSetUpSettingsRefusedErrorDetails>(),
                )
                ?.let { ErrorDetails(slackChannelSetUpSettingsRefused = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeApiKeyScopeMissing(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaApiKeyScopeMissingErrorDetails>())?.let {
                ErrorDetails(apiKeyScopeMissing = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeClaudeTagWritesNotEnabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaClaudeTagWritesNotEnabledErrorDetails>())
                ?.let { ErrorDetails(claudeTagWritesNotEnabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeComplianceConfigurationRestricted(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaComplianceConfigurationRestrictedErrorDetails>(),
                )
                ?.let { ErrorDetails(complianceConfigurationRestricted = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeOrganizationLevelScopedApiKeyRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaOrganizationLevelScopedApiKeyRequiredErrorDetails>(),
                )
                ?.let { ErrorDetails(organizationLevelScopedApiKeyRequired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeEnvironmentNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaEnvironmentNotFoundErrorDetails>())
                ?.let { ErrorDetails(environmentNotFound = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSlackChannelSetUpEnvironmentNotFound(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaSlackChannelSetUpEnvironmentNotFoundErrorDetails>(),
                )
                ?.let { ErrorDetails(slackChannelSetUpEnvironmentNotFound = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeSlackChannelSetUpSettingsConflict(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaSlackChannelSetUpSettingsConflictErrorDetails>(),
                )
                ?.let { ErrorDetails(slackChannelSetUpSettingsConflict = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeBundleLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaBundleLimitExceededErrorDetails>())
                ?.let { ErrorDetails(bundleLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCmekNotRuledOut(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCmekNotRuledOutErrorDetails>())?.let {
                ErrorDetails(cmekNotRuledOut = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCmekOperationUnsupported(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCmekOperationUnsupportedErrorDetails>())
                ?.let { ErrorDetails(cmekOperationUnsupported = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRemoteSessionsNotEnabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRemoteSessionsNotEnabledErrorDetails>())
                ?.let { ErrorDetails(remoteSessionsNotEnabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeBundleAttachmentNotSupported(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaBundleAttachmentNotSupportedErrorDetails>(),
                )
                ?.let { ErrorDetails(bundleAttachmentNotSupported = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeBundleOnCall(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaBundleOnCallErrorDetails>())?.let {
                ErrorDetails(bundleOnCall = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializePluginLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaPluginLimitExceededErrorDetails>())
                ?.let { ErrorDetails(pluginLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializePluginNotAvailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaPluginNotAvailableErrorDetails>())?.let {
                ErrorDetails(pluginNotAvailable = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRepositoryLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRepositoryLimitExceededErrorDetails>())
                ?.let { ErrorDetails(repositoryLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRepositoryNotAvailable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRepositoryNotAvailableErrorDetails>())
                ?.let { ErrorDetails(repositoryNotAvailable = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRepositoryReadOnly(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRepositoryReadOnlyErrorDetails>())?.let {
                ErrorDetails(repositoryReadOnly = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRepositoryRenamed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRepositoryRenamedErrorDetails>())?.let {
                ErrorDetails(repositoryRenamed = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeRepositoryWritable(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaRepositoryWritableErrorDetails>())?.let {
                ErrorDetails(repositoryWritable = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCredentialAuthRequired(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCredentialAuthRequiredErrorDetails>())
                ?.let { ErrorDetails(credentialAuthRequired = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCredentialHostNotAllowed(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCredentialHostNotAllowedErrorDetails>())
                ?.let { ErrorDetails(credentialHostNotAllowed = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCredentialHostRestricted(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCredentialHostRestrictedErrorDetails>())
                ?.let { ErrorDetails(credentialHostRestricted = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCredentialLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCredentialLimitExceededErrorDetails>())
                ?.let { ErrorDetails(credentialLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCredentialAlreadyExists(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCredentialAlreadyExistsErrorDetails>())
                ?.let { ErrorDetails(credentialAlreadyExists = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCredentialHostInUse(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCredentialHostInUseErrorDetails>())
                ?.let { ErrorDetails(credentialHostInUse = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeCredentialReadOnly(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaCredentialReadOnlyErrorDetails>())?.let {
                ErrorDetails(credentialReadOnly = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeClaudeTagCredentialsNotEnabled(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(
                    node,
                    jacksonTypeRef<BetaClaudeTagCredentialsNotEnabledErrorDetails>(),
                )
                ?.let { ErrorDetails(claudeTagCredentialsNotEnabled = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeDomainLimitExceeded(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaDomainLimitExceededErrorDetails>())
                ?.let { ErrorDetails(domainLimitExceeded = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeDomainAlreadyExists(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaDomainAlreadyExistsErrorDetails>())
                ?.let { ErrorDetails(domainAlreadyExists = it, _json = json) }
                ?: ErrorDetails(_json = json)
        }

        private fun ObjectCodec.deserializeDomainReadOnly(
            node: JsonNode,
            json: JsonValue,
        ): ErrorDetails {
            return tryDeserialize(node, jacksonTypeRef<BetaDomainReadOnlyErrorDetails>())?.let {
                ErrorDetails(domainReadOnly = it, _json = json)
            } ?: ErrorDetails(_json = json)
        }
    }

    internal class Serializer : BaseSerializer<ErrorDetails>(ErrorDetails::class) {

        override fun serialize(
            value: ErrorDetails,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.availableToolsLimitExceeded != null ->
                    generator.writeObject(value.availableToolsLimitExceeded)
                value.claudeCodeKeyCreatorNotMember != null ->
                    generator.writeObject(value.claudeCodeKeyCreatorNotMember)
                value.claudeCodeVersionTooOld != null ->
                    generator.writeObject(value.claudeCodeVersionTooOld)
                value.cmekKeyDisabled != null -> generator.writeObject(value.cmekKeyDisabled)
                value.cmekKeyNetworkBlocked != null ->
                    generator.writeObject(value.cmekKeyNetworkBlocked)
                value.cmekNotApproved != null -> generator.writeObject(value.cmekNotApproved)
                value.compactionBlockAmbiguous != null ->
                    generator.writeObject(value.compactionBlockAmbiguous)
                value.compactionBlockMisplaced != null ->
                    generator.writeObject(value.compactionBlockMisplaced)
                value.compactionContentMismatch != null ->
                    generator.writeObject(value.compactionContentMismatch)
                value.compactionIncompleteTurn != null ->
                    generator.writeObject(value.compactionIncompleteTurn)
                value.compactionNothingToSummarize != null ->
                    generator.writeObject(value.compactionNothingToSummarize)
                value.compactionSignatureInvalid != null ->
                    generator.writeObject(value.compactionSignatureInvalid)
                value.compactionTooManyToolReferences != null ->
                    generator.writeObject(value.compactionTooManyToolReferences)
                value.compactionToolChangesMismatch != null ->
                    generator.writeObject(value.compactionToolChangesMismatch)
                value.imageDimensionsTooLarge != null ->
                    generator.writeObject(value.imageDimensionsTooLarge)
                value.inferenceGeoRequired != null ->
                    generator.writeObject(value.inferenceGeoRequired)
                value.mediaDownloadFailed != null ->
                    generator.writeObject(value.mediaDownloadFailed)
                value.mediaProcessingFailed != null ->
                    generator.writeObject(value.mediaProcessingFailed)
                value.organizationOnHold != null -> generator.writeObject(value.organizationOnHold)
                value.organizationUrlFetchDisabled != null ->
                    generator.writeObject(value.organizationUrlFetchDisabled)
                value.requestBodyEncodingInvalid != null ->
                    generator.writeObject(value.requestBodyEncodingInvalid)
                value.requestBodyEncodingUnsupported != null ->
                    generator.writeObject(value.requestBodyEncodingUnsupported)
                value.requestJsonValuesLimitExceeded != null ->
                    generator.writeObject(value.requestJsonValuesLimitExceeded)
                value.threadAlreadyContinued != null ->
                    generator.writeObject(value.threadAlreadyContinued)
                value.threadContinueInFlight != null ->
                    generator.writeObject(value.threadContinueInFlight)
                value.threadFingerprintMismatch != null ->
                    generator.writeObject(value.threadFingerprintMismatch)
                value.threadUnsupportedRequest != null ->
                    generator.writeObject(value.threadUnsupportedRequest)
                value.toolNameConflict != null -> generator.writeObject(value.toolNameConflict)
                value.toolReferenceUnresolved != null ->
                    generator.writeObject(value.toolReferenceUnresolved)
                value.userProfileRequired != null ->
                    generator.writeObject(value.userProfileRequired)
                value.linkedOrganizationBillingUnavailable != null ->
                    generator.writeObject(value.linkedOrganizationBillingUnavailable)
                value.linkedOrganizationSpendLimitReached != null ->
                    generator.writeObject(value.linkedOrganizationSpendLimitReached)
                value.linkedBillingRequired != null ->
                    generator.writeObject(value.linkedBillingRequired)
                value.organizationMediaUrlsDisabled != null ->
                    generator.writeObject(value.organizationMediaUrlsDisabled)
                value.userProfileBillingNotAuthorized != null ->
                    generator.writeObject(value.userProfileBillingNotAuthorized)
                value.userProfileNotBillable != null ->
                    generator.writeObject(value.userProfileNotBillable)
                value.threadNotFound != null -> generator.writeObject(value.threadNotFound)
                value.skillReadBlockedUndecryptable != null ->
                    generator.writeObject(value.skillReadBlockedUndecryptable)
                value.requestBodyTooLargeAfterDecoding != null ->
                    generator.writeObject(value.requestBodyTooLargeAfterDecoding)
                value.contractSpendLimitReached != null ->
                    generator.writeObject(value.contractSpendLimitReached)
                value.enforcedSpendLimitReached != null ->
                    generator.writeObject(value.enforcedSpendLimitReached)
                value.rampLimitExceeded != null -> generator.writeObject(value.rampLimitExceeded)
                value.schemaCompilationRateLimitExceeded != null ->
                    generator.writeObject(value.schemaCompilationRateLimitExceeded)
                value.cmekKeyUnreachable != null -> generator.writeObject(value.cmekKeyUnreachable)
                value.storageNotReady != null -> generator.writeObject(value.storageNotReady)
                value.compactionUnavailable != null ->
                    generator.writeObject(value.compactionUnavailable)
                value.documentTextLimitExceeded != null ->
                    generator.writeObject(value.documentTextLimitExceeded)
                value.workspaceHumanReviewDisabled != null ->
                    generator.writeObject(value.workspaceHumanReviewDisabled)
                value.storageQuotaExceeded != null ->
                    generator.writeObject(value.storageQuotaExceeded)
                value.fileNotDownloadable != null ->
                    generator.writeObject(value.fileNotDownloadable)
                value.fileExpired != null -> generator.writeObject(value.fileExpired)
                value.cmekContextUnavailable != null ->
                    generator.writeObject(value.cmekContextUnavailable)
                value.orgApiKeyLimitExceeded != null ->
                    generator.writeObject(value.orgApiKeyLimitExceeded)
                value.workspaceApiKeyLimitExceeded != null ->
                    generator.writeObject(value.workspaceApiKeyLimitExceeded)
                value.apiKeyRequesterUnconfirmed != null ->
                    generator.writeObject(value.apiKeyRequesterUnconfirmed)
                value.sandboxEgressRestricted != null ->
                    generator.writeObject(value.sandboxEgressRestricted)
                value.userProfileNotFound != null ->
                    generator.writeObject(value.userProfileNotFound)
                value.externalKeyInWorkspacePolicy != null ->
                    generator.writeObject(value.externalKeyInWorkspacePolicy)
                value.alreadyMember != null -> generator.writeObject(value.alreadyMember)
                value.cannotInviteEmailsWithUnverifiedDomains != null ->
                    generator.writeObject(value.cannotInviteEmailsWithUnverifiedDomains)
                value.emailDomainNotAllowed != null ->
                    generator.writeObject(value.emailDomainNotAllowed)
                value.inviteAlreadyExists != null ->
                    generator.writeObject(value.inviteAlreadyExists)
                value.orgMemberLimitExceeded != null ->
                    generator.writeObject(value.orgMemberLimitExceeded)
                value.rbacGroupGrantsOwnerAccess != null ->
                    generator.writeObject(value.rbacGroupGrantsOwnerAccess)
                value.rbacGroupOwnerAccessUnconfirmed != null ->
                    generator.writeObject(value.rbacGroupOwnerAccessUnconfirmed)
                value.cannotRemoveLastMember != null ->
                    generator.writeObject(value.cannotRemoveLastMember)
                value.concurrentMembershipChange != null ->
                    generator.writeObject(value.concurrentMembershipChange)
                value.externalKeyValidationFailed != null ->
                    generator.writeObject(value.externalKeyValidationFailed)
                value.externalKeyValidationTimedOut != null ->
                    generator.writeObject(value.externalKeyValidationTimedOut)
                value.keyProfileMismatch != null -> generator.writeObject(value.keyProfileMismatch)
                value.workspacePolicyViolation != null ->
                    generator.writeObject(value.workspacePolicyViolation)
                value.externalKeyChanged != null -> generator.writeObject(value.externalKeyChanged)
                value.workspaceCreatedIncomplete != null ->
                    generator.writeObject(value.workspaceCreatedIncomplete)
                value.baaConfirmationRequired != null ->
                    generator.writeObject(value.baaConfirmationRequired)
                value.storageProfileMismatch != null ->
                    generator.writeObject(value.storageProfileMismatch)
                value.userProfileCleared != null -> generator.writeObject(value.userProfileCleared)
                value.changeOutcomeUnknown != null ->
                    generator.writeObject(value.changeOutcomeUnknown)
                value.storageAttachedDuringArchive != null ->
                    generator.writeObject(value.storageAttachedDuringArchive)
                value.workspaceMemberLimitExceeded != null ->
                    generator.writeObject(value.workspaceMemberLimitExceeded)
                value.complianceApiInUse != null -> generator.writeObject(value.complianceApiInUse)
                value.organizationTypeNotSupported != null ->
                    generator.writeObject(value.organizationTypeNotSupported)
                value.parentOrganizationRequired != null ->
                    generator.writeObject(value.parentOrganizationRequired)
                value.rbacRoleNotFound != null -> generator.writeObject(value.rbacRoleNotFound)
                value.unsupportedCharset != null -> generator.writeObject(value.unsupportedCharset)
                value.pluginNameTaken != null -> generator.writeObject(value.pluginNameTaken)
                value.skillNameTaken != null -> generator.writeObject(value.skillNameTaken)
                value.registrationPending != null ->
                    generator.writeObject(value.registrationPending)
                value.scanFailed != null -> generator.writeObject(value.scanFailed)
                value.scanPending != null -> generator.writeObject(value.scanPending)
                value.mcpServerNameInvalid != null ->
                    generator.writeObject(value.mcpServerNameInvalid)
                value.resumptionRequestChanged != null ->
                    generator.writeObject(value.resumptionRequestChanged)
                value.resumptionTokenInvalid != null ->
                    generator.writeObject(value.resumptionTokenInvalid)
                value.resumptionTokenRequired != null ->
                    generator.writeObject(value.resumptionTokenRequired)
                value.resumptionTokenUnusable != null ->
                    generator.writeObject(value.resumptionTokenUnusable)
                value.organizationMcpServersDisabled != null ->
                    generator.writeObject(value.organizationMcpServersDisabled)
                value.resumptionTokenCheckUnavailable != null ->
                    generator.writeObject(value.resumptionTokenCheckUnavailable)
                value.environmentCreateDisabled != null ->
                    generator.writeObject(value.environmentCreateDisabled)
                value.environmentArchived != null ->
                    generator.writeObject(value.environmentArchived)
                value.invalidConfigTypeChange != null ->
                    generator.writeObject(value.invalidConfigTypeChange)
                value.environmentUpdateDisabled != null ->
                    generator.writeObject(value.environmentUpdateDisabled)
                value.heartbeatPreconditionFailed != null ->
                    generator.writeObject(value.heartbeatPreconditionFailed)
                value.invalidMetadata != null -> generator.writeObject(value.invalidMetadata)
                value.authorizationCheckUnavailable != null ->
                    generator.writeObject(value.authorizationCheckUnavailable)
                value.eligibilityListNotFound != null ->
                    generator.writeObject(value.eligibilityListNotFound)
                value.eligibilityListFileRetired != null ->
                    generator.writeObject(value.eligibilityListFileRetired)
                value.grantRequired != null -> generator.writeObject(value.grantRequired)
                value.organizationNotEligible != null ->
                    generator.writeObject(value.organizationNotEligible)
                value.providerNotAllowed != null -> generator.writeObject(value.providerNotAllowed)
                value.unsupportedRegion != null -> generator.writeObject(value.unsupportedRegion)
                value.storageAlreadyRegistered != null ->
                    generator.writeObject(value.storageAlreadyRegistered)
                value.invalidStorageArn != null -> generator.writeObject(value.invalidStorageArn)
                value.externalStorageInUse != null ->
                    generator.writeObject(value.externalStorageInUse)
                value.externalStorageInWorkspacePolicy != null ->
                    generator.writeObject(value.externalStorageInWorkspacePolicy)
                value.storageVerificationFailed != null ->
                    generator.writeObject(value.storageVerificationFailed)
                value.externalKeyNotFound != null ->
                    generator.writeObject(value.externalKeyNotFound)
                value.externalKeyProviderMismatch != null ->
                    generator.writeObject(value.externalKeyProviderMismatch)
                value.gcpProjectNotVerified != null ->
                    generator.writeObject(value.gcpProjectNotVerified)
                value.regionNotSupported != null -> generator.writeObject(value.regionNotSupported)
                value.storageNotApproved != null -> generator.writeObject(value.storageNotApproved)
                value.gcpProjectControlledByAnotherOrganization != null ->
                    generator.writeObject(value.gcpProjectControlledByAnotherOrganization)
                value.storageInUse != null -> generator.writeObject(value.storageInUse)
                value.cannotSignOutPrimaryOwner != null ->
                    generator.writeObject(value.cannotSignOutPrimaryOwner)
                value.cannotSignOutSelf != null -> generator.writeObject(value.cannotSignOutSelf)
                value.organizationNotEnrolledInBeta != null ->
                    generator.writeObject(value.organizationNotEnrolledInBeta)
                value.cannotSignOutManagedMember != null ->
                    generator.writeObject(value.cannotSignOutManagedMember)
                value.cannotSignOutMembershipAdmin != null ->
                    generator.writeObject(value.cannotSignOutMembershipAdmin)
                value.cannotSignOutOwner != null -> generator.writeObject(value.cannotSignOutOwner)
                value.cannotSignOutPrivilegedMember != null ->
                    generator.writeObject(value.cannotSignOutPrivilegedMember)
                value.approvalRequired != null -> generator.writeObject(value.approvalRequired)
                value.externalStorageNotAvailable != null ->
                    generator.writeObject(value.externalStorageNotAvailable)
                value.humanReviewNotAvailable != null ->
                    generator.writeObject(value.humanReviewNotAvailable)
                value.humanReviewOnWithExternalStorage != null ->
                    generator.writeObject(value.humanReviewOnWithExternalStorage)
                value.storageCapacityReached != null ->
                    generator.writeObject(value.storageCapacityReached)
                value.storageNotAttachable != null ->
                    generator.writeObject(value.storageNotAttachable)
                value.transcriptsStorageRequired != null ->
                    generator.writeObject(value.transcriptsStorageRequired)
                value.storageAttachLimitReached != null ->
                    generator.writeObject(value.storageAttachLimitReached)
                value.storageProfileStillRequired != null ->
                    generator.writeObject(value.storageProfileStillRequired)
                value.storageChangedConcurrently != null ->
                    generator.writeObject(value.storageChangedConcurrently)
                value.workspaceChangedConcurrently != null ->
                    generator.writeObject(value.workspaceChangedConcurrently)
                value.ipNotInAllowedRange != null ->
                    generator.writeObject(value.ipNotInAllowedRange)
                value.ipAllowlistCannotRemoveLastRange != null ->
                    generator.writeObject(value.ipAllowlistCannotRemoveLastRange)
                value.ipAllowlistDuplicateRange != null ->
                    generator.writeObject(value.ipAllowlistDuplicateRange)
                value.ipAllowlistRangeTooBroad != null ->
                    generator.writeObject(value.ipAllowlistRangeTooBroad)
                value.ipAllowlistTooManyChanges != null ->
                    generator.writeObject(value.ipAllowlistTooManyChanges)
                value.ipAllowlistTooManyRanges != null ->
                    generator.writeObject(value.ipAllowlistTooManyRanges)
                value.ipAllowlistWouldLockOut != null ->
                    generator.writeObject(value.ipAllowlistWouldLockOut)
                value.ipAllowlistChangesDisabled != null ->
                    generator.writeObject(value.ipAllowlistChangesDisabled)
                value.ipAllowlistBusy != null -> generator.writeObject(value.ipAllowlistBusy)
                value.ipAllowlistVersionMismatch != null ->
                    generator.writeObject(value.ipAllowlistVersionMismatch)
                value.reportPageTooLarge != null -> generator.writeObject(value.reportPageTooLarge)
                value.tooManyReportGroups != null ->
                    generator.writeObject(value.tooManyReportGroups)
                value.spendLimitsAdminApiWritesNotEnabled != null ->
                    generator.writeObject(value.spendLimitsAdminApiWritesNotEnabled)
                value.tooManyConnectors != null -> generator.writeObject(value.tooManyConnectors)
                value.tooManyConnectorRequests != null ->
                    generator.writeObject(value.tooManyConnectorRequests)
                value.connectorPreviouslyRemoved != null ->
                    generator.writeObject(value.connectorPreviouslyRemoved)
                value.connectorRequestDenied != null ->
                    generator.writeObject(value.connectorRequestDenied)
                value.connectorRequiresSetup != null ->
                    generator.writeObject(value.connectorRequiresSetup)
                value.connectorUnavailable != null ->
                    generator.writeObject(value.connectorUnavailable)
                value.legalAttestationRequired != null ->
                    generator.writeObject(value.legalAttestationRequired)
                value.blockNotRemoved != null -> generator.writeObject(value.blockNotRemoved)
                value.connectorRequestApproved != null ->
                    generator.writeObject(value.connectorRequestApproved)
                value.blockNotRecorded != null -> generator.writeObject(value.blockNotRecorded)
                value.tagKeyNotList != null -> generator.writeObject(value.tagKeyNotList)
                value.invalidTagValue != null -> generator.writeObject(value.invalidTagValue)
                value.tagKeyArchived != null -> generator.writeObject(value.tagKeyArchived)
                value.tooManyListedTagValues != null ->
                    generator.writeObject(value.tooManyListedTagValues)
                value.tagValueArchived != null -> generator.writeObject(value.tagValueArchived)
                value.tagValueNotOnList != null -> generator.writeObject(value.tagValueNotOnList)
                value.tooManyUnlistedTagValues != null ->
                    generator.writeObject(value.tooManyUnlistedTagValues)
                value.unknownTagKey != null -> generator.writeObject(value.unknownTagKey)
                value.requestBodyTimeout != null -> generator.writeObject(value.requestBodyTimeout)
                value.settingsDocumentLimitExceeded != null ->
                    generator.writeObject(value.settingsDocumentLimitExceeded)
                value.settingsHistoryLimitExceeded != null ->
                    generator.writeObject(value.settingsHistoryLimitExceeded)
                value.cmekFeatureUnsupported != null ->
                    generator.writeObject(value.cmekFeatureUnsupported)
                value.rbacGroupManagedSettingsNotFound != null ->
                    generator.writeObject(value.rbacGroupManagedSettingsNotFound)
                value.rbacGroupOrderLimitExceeded != null ->
                    generator.writeObject(value.rbacGroupOrderLimitExceeded)
                value.rbacGroupNotFound != null -> generator.writeObject(value.rbacGroupNotFound)
                value.slackChannelSetUpSettingsRefused != null ->
                    generator.writeObject(value.slackChannelSetUpSettingsRefused)
                value.apiKeyScopeMissing != null -> generator.writeObject(value.apiKeyScopeMissing)
                value.claudeTagWritesNotEnabled != null ->
                    generator.writeObject(value.claudeTagWritesNotEnabled)
                value.complianceConfigurationRestricted != null ->
                    generator.writeObject(value.complianceConfigurationRestricted)
                value.organizationLevelScopedApiKeyRequired != null ->
                    generator.writeObject(value.organizationLevelScopedApiKeyRequired)
                value.environmentNotFound != null ->
                    generator.writeObject(value.environmentNotFound)
                value.slackChannelSetUpEnvironmentNotFound != null ->
                    generator.writeObject(value.slackChannelSetUpEnvironmentNotFound)
                value.slackChannelSetUpSettingsConflict != null ->
                    generator.writeObject(value.slackChannelSetUpSettingsConflict)
                value.bundleLimitExceeded != null ->
                    generator.writeObject(value.bundleLimitExceeded)
                value.cmekNotRuledOut != null -> generator.writeObject(value.cmekNotRuledOut)
                value.cmekOperationUnsupported != null ->
                    generator.writeObject(value.cmekOperationUnsupported)
                value.remoteSessionsNotEnabled != null ->
                    generator.writeObject(value.remoteSessionsNotEnabled)
                value.bundleAttachmentNotSupported != null ->
                    generator.writeObject(value.bundleAttachmentNotSupported)
                value.bundleOnCall != null -> generator.writeObject(value.bundleOnCall)
                value.pluginLimitExceeded != null ->
                    generator.writeObject(value.pluginLimitExceeded)
                value.pluginNotAvailable != null -> generator.writeObject(value.pluginNotAvailable)
                value.repositoryLimitExceeded != null ->
                    generator.writeObject(value.repositoryLimitExceeded)
                value.repositoryNotAvailable != null ->
                    generator.writeObject(value.repositoryNotAvailable)
                value.repositoryReadOnly != null -> generator.writeObject(value.repositoryReadOnly)
                value.repositoryRenamed != null -> generator.writeObject(value.repositoryRenamed)
                value.repositoryWritable != null -> generator.writeObject(value.repositoryWritable)
                value.credentialAuthRequired != null ->
                    generator.writeObject(value.credentialAuthRequired)
                value.credentialHostNotAllowed != null ->
                    generator.writeObject(value.credentialHostNotAllowed)
                value.credentialHostRestricted != null ->
                    generator.writeObject(value.credentialHostRestricted)
                value.credentialLimitExceeded != null ->
                    generator.writeObject(value.credentialLimitExceeded)
                value.credentialAlreadyExists != null ->
                    generator.writeObject(value.credentialAlreadyExists)
                value.credentialHostInUse != null ->
                    generator.writeObject(value.credentialHostInUse)
                value.credentialReadOnly != null -> generator.writeObject(value.credentialReadOnly)
                value.claudeTagCredentialsNotEnabled != null ->
                    generator.writeObject(value.claudeTagCredentialsNotEnabled)
                value.domainLimitExceeded != null ->
                    generator.writeObject(value.domainLimitExceeded)
                value.domainAlreadyExists != null ->
                    generator.writeObject(value.domainAlreadyExists)
                value.domainReadOnly != null -> generator.writeObject(value.domainReadOnly)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ErrorDetails")
            }
        }
    }

    class ErrorCode private constructor(private val value: JsonField<String>) : Enum {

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
            val AVAILABLE_TOOLS_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("available_tools_limit_exceeded"))

            @JvmField
            val CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER =
                ErrorCode(JsonField.of("claude_code_key_creator_not_member"))

            @JvmField
            val CLAUDE_CODE_VERSION_TOO_OLD = ErrorCode(JsonField.of("claude_code_version_too_old"))

            @JvmField val CMEK_KEY_DISABLED = ErrorCode(JsonField.of("cmek_key_disabled"))

            @JvmField
            val CMEK_KEY_NETWORK_BLOCKED = ErrorCode(JsonField.of("cmek_key_network_blocked"))

            @JvmField val CMEK_NOT_APPROVED = ErrorCode(JsonField.of("cmek_not_approved"))

            @JvmField
            val COMPACTION_BLOCK_AMBIGUOUS = ErrorCode(JsonField.of("compaction_block_ambiguous"))

            @JvmField
            val COMPACTION_BLOCK_MISPLACED = ErrorCode(JsonField.of("compaction_block_misplaced"))

            @JvmField
            val COMPACTION_CONTENT_MISMATCH = ErrorCode(JsonField.of("compaction_content_mismatch"))

            @JvmField
            val COMPACTION_INCOMPLETE_TURN = ErrorCode(JsonField.of("compaction_incomplete_turn"))

            @JvmField
            val COMPACTION_NOTHING_TO_SUMMARIZE =
                ErrorCode(JsonField.of("compaction_nothing_to_summarize"))

            @JvmField
            val COMPACTION_SIGNATURE_INVALID =
                ErrorCode(JsonField.of("compaction_signature_invalid"))

            @JvmField
            val COMPACTION_TOO_MANY_TOOL_REFERENCES =
                ErrorCode(JsonField.of("compaction_too_many_tool_references"))

            @JvmField
            val COMPACTION_TOOL_CHANGES_MISMATCH =
                ErrorCode(JsonField.of("compaction_tool_changes_mismatch"))

            @JvmField
            val IMAGE_DIMENSIONS_TOO_LARGE = ErrorCode(JsonField.of("image_dimensions_too_large"))

            @JvmField val INFERENCE_GEO_REQUIRED = ErrorCode(JsonField.of("inference_geo_required"))

            @JvmField val MEDIA_DOWNLOAD_FAILED = ErrorCode(JsonField.of("media_download_failed"))

            @JvmField
            val MEDIA_PROCESSING_FAILED = ErrorCode(JsonField.of("media_processing_failed"))

            @JvmField val ORGANIZATION_ON_HOLD = ErrorCode(JsonField.of("organization_on_hold"))

            @JvmField
            val ORGANIZATION_URL_FETCH_DISABLED =
                ErrorCode(JsonField.of("organization_url_fetch_disabled"))

            @JvmField
            val REQUEST_BODY_ENCODING_INVALID =
                ErrorCode(JsonField.of("request_body_encoding_invalid"))

            @JvmField
            val REQUEST_BODY_ENCODING_UNSUPPORTED =
                ErrorCode(JsonField.of("request_body_encoding_unsupported"))

            @JvmField
            val REQUEST_JSON_VALUES_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("request_json_values_limit_exceeded"))

            @JvmField
            val THREAD_ALREADY_CONTINUED = ErrorCode(JsonField.of("thread_already_continued"))

            @JvmField
            val THREAD_CONTINUE_IN_FLIGHT = ErrorCode(JsonField.of("thread_continue_in_flight"))

            @JvmField
            val THREAD_FINGERPRINT_MISMATCH = ErrorCode(JsonField.of("thread_fingerprint_mismatch"))

            @JvmField
            val THREAD_UNSUPPORTED_REQUEST = ErrorCode(JsonField.of("thread_unsupported_request"))

            @JvmField val TOOL_NAME_CONFLICT = ErrorCode(JsonField.of("tool_name_conflict"))

            @JvmField
            val TOOL_REFERENCE_UNRESOLVED = ErrorCode(JsonField.of("tool_reference_unresolved"))

            @JvmField val USER_PROFILE_REQUIRED = ErrorCode(JsonField.of("user_profile_required"))

            @JvmField
            val LINKED_ORGANIZATION_BILLING_UNAVAILABLE =
                ErrorCode(JsonField.of("linked_organization_billing_unavailable"))

            @JvmField
            val LINKED_ORGANIZATION_SPEND_LIMIT_REACHED =
                ErrorCode(JsonField.of("linked_organization_spend_limit_reached"))

            @JvmField
            val LINKED_BILLING_REQUIRED = ErrorCode(JsonField.of("linked_billing_required"))

            @JvmField
            val ORGANIZATION_MEDIA_URLS_DISABLED =
                ErrorCode(JsonField.of("organization_media_urls_disabled"))

            @JvmField
            val USER_PROFILE_BILLING_NOT_AUTHORIZED =
                ErrorCode(JsonField.of("user_profile_billing_not_authorized"))

            @JvmField
            val USER_PROFILE_NOT_BILLABLE = ErrorCode(JsonField.of("user_profile_not_billable"))

            @JvmField val THREAD_NOT_FOUND = ErrorCode(JsonField.of("thread_not_found"))

            @JvmField
            val SKILL_READ_BLOCKED_UNDECRYPTABLE =
                ErrorCode(JsonField.of("skill_read_blocked_undecryptable"))

            @JvmField
            val REQUEST_BODY_TOO_LARGE_AFTER_DECODING =
                ErrorCode(JsonField.of("request_body_too_large_after_decoding"))

            @JvmField
            val CONTRACT_SPEND_LIMIT_REACHED =
                ErrorCode(JsonField.of("contract_spend_limit_reached"))

            @JvmField
            val ENFORCED_SPEND_LIMIT_REACHED =
                ErrorCode(JsonField.of("enforced_spend_limit_reached"))

            @JvmField val RAMP_LIMIT_EXCEEDED = ErrorCode(JsonField.of("ramp_limit_exceeded"))

            @JvmField
            val SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("schema_compilation_rate_limit_exceeded"))

            @JvmField val CMEK_KEY_UNREACHABLE = ErrorCode(JsonField.of("cmek_key_unreachable"))

            @JvmField val STORAGE_NOT_READY = ErrorCode(JsonField.of("storage_not_ready"))

            @JvmField val COMPACTION_UNAVAILABLE = ErrorCode(JsonField.of("compaction_unavailable"))

            @JvmField
            val DOCUMENT_TEXT_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("document_text_limit_exceeded"))

            @JvmField
            val WORKSPACE_HUMAN_REVIEW_DISABLED =
                ErrorCode(JsonField.of("workspace_human_review_disabled"))

            @JvmField val STORAGE_QUOTA_EXCEEDED = ErrorCode(JsonField.of("storage_quota_exceeded"))

            @JvmField val FILE_NOT_DOWNLOADABLE = ErrorCode(JsonField.of("file_not_downloadable"))

            @JvmField val FILE_EXPIRED = ErrorCode(JsonField.of("file_expired"))

            @JvmField
            val CMEK_CONTEXT_UNAVAILABLE = ErrorCode(JsonField.of("cmek_context_unavailable"))

            @JvmField
            val ORG_API_KEY_LIMIT_EXCEEDED = ErrorCode(JsonField.of("org_api_key_limit_exceeded"))

            @JvmField
            val WORKSPACE_API_KEY_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("workspace_api_key_limit_exceeded"))

            @JvmField
            val API_KEY_REQUESTER_UNCONFIRMED =
                ErrorCode(JsonField.of("api_key_requester_unconfirmed"))

            @JvmField
            val SANDBOX_EGRESS_RESTRICTED = ErrorCode(JsonField.of("sandbox_egress_restricted"))

            @JvmField val USER_PROFILE_NOT_FOUND = ErrorCode(JsonField.of("user_profile_not_found"))

            @JvmField
            val EXTERNAL_KEY_IN_WORKSPACE_POLICY =
                ErrorCode(JsonField.of("external_key_in_workspace_policy"))

            @JvmField val ALREADY_MEMBER = ErrorCode(JsonField.of("already_member"))

            @JvmField
            val CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS =
                ErrorCode(JsonField.of("cannot_invite_emails_with_unverified_domains"))

            @JvmField
            val EMAIL_DOMAIN_NOT_ALLOWED = ErrorCode(JsonField.of("email_domain_not_allowed"))

            @JvmField val INVITE_ALREADY_EXISTS = ErrorCode(JsonField.of("invite_already_exists"))

            @JvmField
            val ORG_MEMBER_LIMIT_EXCEEDED = ErrorCode(JsonField.of("org_member_limit_exceeded"))

            @JvmField
            val RBAC_GROUP_GRANTS_OWNER_ACCESS =
                ErrorCode(JsonField.of("rbac_group_grants_owner_access"))

            @JvmField
            val RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED =
                ErrorCode(JsonField.of("rbac_group_owner_access_unconfirmed"))

            @JvmField
            val CANNOT_REMOVE_LAST_MEMBER = ErrorCode(JsonField.of("cannot_remove_last_member"))

            @JvmField
            val CONCURRENT_MEMBERSHIP_CHANGE =
                ErrorCode(JsonField.of("concurrent_membership_change"))

            @JvmField
            val EXTERNAL_KEY_VALIDATION_FAILED =
                ErrorCode(JsonField.of("external_key_validation_failed"))

            @JvmField
            val EXTERNAL_KEY_VALIDATION_TIMED_OUT =
                ErrorCode(JsonField.of("external_key_validation_timed_out"))

            @JvmField val KEY_PROFILE_MISMATCH = ErrorCode(JsonField.of("key_profile_mismatch"))

            @JvmField
            val WORKSPACE_POLICY_VIOLATION = ErrorCode(JsonField.of("workspace_policy_violation"))

            @JvmField val EXTERNAL_KEY_CHANGED = ErrorCode(JsonField.of("external_key_changed"))

            @JvmField
            val WORKSPACE_CREATED_INCOMPLETE =
                ErrorCode(JsonField.of("workspace_created_incomplete"))

            @JvmField
            val BAA_CONFIRMATION_REQUIRED = ErrorCode(JsonField.of("baa_confirmation_required"))

            @JvmField
            val STORAGE_PROFILE_MISMATCH = ErrorCode(JsonField.of("storage_profile_mismatch"))

            @JvmField val USER_PROFILE_CLEARED = ErrorCode(JsonField.of("user_profile_cleared"))

            @JvmField val CHANGE_OUTCOME_UNKNOWN = ErrorCode(JsonField.of("change_outcome_unknown"))

            @JvmField
            val STORAGE_ATTACHED_DURING_ARCHIVE =
                ErrorCode(JsonField.of("storage_attached_during_archive"))

            @JvmField
            val WORKSPACE_MEMBER_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("workspace_member_limit_exceeded"))

            @JvmField val COMPLIANCE_API_IN_USE = ErrorCode(JsonField.of("compliance_api_in_use"))

            @JvmField
            val ORGANIZATION_TYPE_NOT_SUPPORTED =
                ErrorCode(JsonField.of("organization_type_not_supported"))

            @JvmField
            val PARENT_ORGANIZATION_REQUIRED =
                ErrorCode(JsonField.of("parent_organization_required"))

            @JvmField val RBAC_ROLE_NOT_FOUND = ErrorCode(JsonField.of("rbac_role_not_found"))

            @JvmField val UNSUPPORTED_CHARSET = ErrorCode(JsonField.of("unsupported_charset"))

            @JvmField val PLUGIN_NAME_TAKEN = ErrorCode(JsonField.of("plugin_name_taken"))

            @JvmField val SKILL_NAME_TAKEN = ErrorCode(JsonField.of("skill_name_taken"))

            @JvmField val REGISTRATION_PENDING = ErrorCode(JsonField.of("registration_pending"))

            @JvmField val SCAN_FAILED = ErrorCode(JsonField.of("scan_failed"))

            @JvmField val SCAN_PENDING = ErrorCode(JsonField.of("scan_pending"))

            @JvmField
            val MCP_SERVER_NAME_INVALID = ErrorCode(JsonField.of("mcp_server_name_invalid"))

            @JvmField
            val RESUMPTION_REQUEST_CHANGED = ErrorCode(JsonField.of("resumption_request_changed"))

            @JvmField
            val RESUMPTION_TOKEN_INVALID = ErrorCode(JsonField.of("resumption_token_invalid"))

            @JvmField
            val RESUMPTION_TOKEN_REQUIRED = ErrorCode(JsonField.of("resumption_token_required"))

            @JvmField
            val RESUMPTION_TOKEN_UNUSABLE = ErrorCode(JsonField.of("resumption_token_unusable"))

            @JvmField
            val ORGANIZATION_MCP_SERVERS_DISABLED =
                ErrorCode(JsonField.of("organization_mcp_servers_disabled"))

            @JvmField
            val RESUMPTION_TOKEN_CHECK_UNAVAILABLE =
                ErrorCode(JsonField.of("resumption_token_check_unavailable"))

            @JvmField
            val ENVIRONMENT_CREATE_DISABLED = ErrorCode(JsonField.of("environment_create_disabled"))

            @JvmField val ENVIRONMENT_ARCHIVED = ErrorCode(JsonField.of("environment_archived"))

            @JvmField
            val INVALID_CONFIG_TYPE_CHANGE = ErrorCode(JsonField.of("invalid_config_type_change"))

            @JvmField
            val ENVIRONMENT_UPDATE_DISABLED = ErrorCode(JsonField.of("environment_update_disabled"))

            @JvmField
            val HEARTBEAT_PRECONDITION_FAILED =
                ErrorCode(JsonField.of("heartbeat_precondition_failed"))

            @JvmField val INVALID_METADATA = ErrorCode(JsonField.of("invalid_metadata"))

            @JvmField
            val AUTHORIZATION_CHECK_UNAVAILABLE =
                ErrorCode(JsonField.of("authorization_check_unavailable"))

            @JvmField
            val ELIGIBILITY_LIST_NOT_FOUND = ErrorCode(JsonField.of("eligibility_list_not_found"))

            @JvmField
            val ELIGIBILITY_LIST_FILE_RETIRED =
                ErrorCode(JsonField.of("eligibility_list_file_retired"))

            @JvmField val GRANT_REQUIRED = ErrorCode(JsonField.of("grant_required"))

            @JvmField
            val ORGANIZATION_NOT_ELIGIBLE = ErrorCode(JsonField.of("organization_not_eligible"))

            @JvmField val PROVIDER_NOT_ALLOWED = ErrorCode(JsonField.of("provider_not_allowed"))

            @JvmField val UNSUPPORTED_REGION = ErrorCode(JsonField.of("unsupported_region"))

            @JvmField
            val STORAGE_ALREADY_REGISTERED = ErrorCode(JsonField.of("storage_already_registered"))

            @JvmField val INVALID_STORAGE_ARN = ErrorCode(JsonField.of("invalid_storage_arn"))

            @JvmField
            val EXTERNAL_STORAGE_IN_USE = ErrorCode(JsonField.of("external_storage_in_use"))

            @JvmField
            val EXTERNAL_STORAGE_IN_WORKSPACE_POLICY =
                ErrorCode(JsonField.of("external_storage_in_workspace_policy"))

            @JvmField
            val STORAGE_VERIFICATION_FAILED = ErrorCode(JsonField.of("storage_verification_failed"))

            @JvmField val EXTERNAL_KEY_NOT_FOUND = ErrorCode(JsonField.of("external_key_not_found"))

            @JvmField
            val EXTERNAL_KEY_PROVIDER_MISMATCH =
                ErrorCode(JsonField.of("external_key_provider_mismatch"))

            @JvmField
            val GCP_PROJECT_NOT_VERIFIED = ErrorCode(JsonField.of("gcp_project_not_verified"))

            @JvmField val REGION_NOT_SUPPORTED = ErrorCode(JsonField.of("region_not_supported"))

            @JvmField val STORAGE_NOT_APPROVED = ErrorCode(JsonField.of("storage_not_approved"))

            @JvmField
            val GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION =
                ErrorCode(JsonField.of("gcp_project_controlled_by_another_organization"))

            @JvmField val STORAGE_IN_USE = ErrorCode(JsonField.of("storage_in_use"))

            @JvmField
            val CANNOT_SIGN_OUT_PRIMARY_OWNER =
                ErrorCode(JsonField.of("cannot_sign_out_primary_owner"))

            @JvmField val CANNOT_SIGN_OUT_SELF = ErrorCode(JsonField.of("cannot_sign_out_self"))

            @JvmField
            val ORGANIZATION_NOT_ENROLLED_IN_BETA =
                ErrorCode(JsonField.of("organization_not_enrolled_in_beta"))

            @JvmField
            val CANNOT_SIGN_OUT_MANAGED_MEMBER =
                ErrorCode(JsonField.of("cannot_sign_out_managed_member"))

            @JvmField
            val CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN =
                ErrorCode(JsonField.of("cannot_sign_out_membership_admin"))

            @JvmField val CANNOT_SIGN_OUT_OWNER = ErrorCode(JsonField.of("cannot_sign_out_owner"))

            @JvmField
            val CANNOT_SIGN_OUT_PRIVILEGED_MEMBER =
                ErrorCode(JsonField.of("cannot_sign_out_privileged_member"))

            @JvmField val APPROVAL_REQUIRED = ErrorCode(JsonField.of("approval_required"))

            @JvmField
            val EXTERNAL_STORAGE_NOT_AVAILABLE =
                ErrorCode(JsonField.of("external_storage_not_available"))

            @JvmField
            val HUMAN_REVIEW_NOT_AVAILABLE = ErrorCode(JsonField.of("human_review_not_available"))

            @JvmField
            val HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE =
                ErrorCode(JsonField.of("human_review_on_with_external_storage"))

            @JvmField
            val STORAGE_CAPACITY_REACHED = ErrorCode(JsonField.of("storage_capacity_reached"))

            @JvmField val STORAGE_NOT_ATTACHABLE = ErrorCode(JsonField.of("storage_not_attachable"))

            @JvmField
            val TRANSCRIPTS_STORAGE_REQUIRED =
                ErrorCode(JsonField.of("transcripts_storage_required"))

            @JvmField
            val STORAGE_ATTACH_LIMIT_REACHED =
                ErrorCode(JsonField.of("storage_attach_limit_reached"))

            @JvmField
            val STORAGE_PROFILE_STILL_REQUIRED =
                ErrorCode(JsonField.of("storage_profile_still_required"))

            @JvmField
            val STORAGE_CHANGED_CONCURRENTLY =
                ErrorCode(JsonField.of("storage_changed_concurrently"))

            @JvmField
            val WORKSPACE_CHANGED_CONCURRENTLY =
                ErrorCode(JsonField.of("workspace_changed_concurrently"))

            @JvmField
            val IP_NOT_IN_ALLOWED_RANGE = ErrorCode(JsonField.of("ip_not_in_allowed_range"))

            @JvmField
            val IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE =
                ErrorCode(JsonField.of("ip_allowlist_cannot_remove_last_range"))

            @JvmField
            val IP_ALLOWLIST_DUPLICATE_RANGE =
                ErrorCode(JsonField.of("ip_allowlist_duplicate_range"))

            @JvmField
            val IP_ALLOWLIST_RANGE_TOO_BROAD =
                ErrorCode(JsonField.of("ip_allowlist_range_too_broad"))

            @JvmField
            val IP_ALLOWLIST_TOO_MANY_CHANGES =
                ErrorCode(JsonField.of("ip_allowlist_too_many_changes"))

            @JvmField
            val IP_ALLOWLIST_TOO_MANY_RANGES =
                ErrorCode(JsonField.of("ip_allowlist_too_many_ranges"))

            @JvmField
            val IP_ALLOWLIST_WOULD_LOCK_OUT = ErrorCode(JsonField.of("ip_allowlist_would_lock_out"))

            @JvmField
            val IP_ALLOWLIST_CHANGES_DISABLED =
                ErrorCode(JsonField.of("ip_allowlist_changes_disabled"))

            @JvmField val IP_ALLOWLIST_BUSY = ErrorCode(JsonField.of("ip_allowlist_busy"))

            @JvmField
            val IP_ALLOWLIST_VERSION_MISMATCH =
                ErrorCode(JsonField.of("ip_allowlist_version_mismatch"))

            @JvmField val REPORT_PAGE_TOO_LARGE = ErrorCode(JsonField.of("report_page_too_large"))

            @JvmField val TOO_MANY_REPORT_GROUPS = ErrorCode(JsonField.of("too_many_report_groups"))

            @JvmField
            val SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED =
                ErrorCode(JsonField.of("spend_limits_admin_api_writes_not_enabled"))

            @JvmField val TOO_MANY_CONNECTORS = ErrorCode(JsonField.of("too_many_connectors"))

            @JvmField
            val TOO_MANY_CONNECTOR_REQUESTS = ErrorCode(JsonField.of("too_many_connector_requests"))

            @JvmField
            val CONNECTOR_PREVIOUSLY_REMOVED =
                ErrorCode(JsonField.of("connector_previously_removed"))

            @JvmField
            val CONNECTOR_REQUEST_DENIED = ErrorCode(JsonField.of("connector_request_denied"))

            @JvmField
            val CONNECTOR_REQUIRES_SETUP = ErrorCode(JsonField.of("connector_requires_setup"))

            @JvmField val CONNECTOR_UNAVAILABLE = ErrorCode(JsonField.of("connector_unavailable"))

            @JvmField
            val LEGAL_ATTESTATION_REQUIRED = ErrorCode(JsonField.of("legal_attestation_required"))

            @JvmField val BLOCK_NOT_REMOVED = ErrorCode(JsonField.of("block_not_removed"))

            @JvmField
            val CONNECTOR_REQUEST_APPROVED = ErrorCode(JsonField.of("connector_request_approved"))

            @JvmField val BLOCK_NOT_RECORDED = ErrorCode(JsonField.of("block_not_recorded"))

            @JvmField val TAG_KEY_NOT_LIST = ErrorCode(JsonField.of("tag_key_not_list"))

            @JvmField val INVALID_TAG_VALUE = ErrorCode(JsonField.of("invalid_tag_value"))

            @JvmField val TAG_KEY_ARCHIVED = ErrorCode(JsonField.of("tag_key_archived"))

            @JvmField
            val TOO_MANY_LISTED_TAG_VALUES = ErrorCode(JsonField.of("too_many_listed_tag_values"))

            @JvmField val TAG_VALUE_ARCHIVED = ErrorCode(JsonField.of("tag_value_archived"))

            @JvmField val TAG_VALUE_NOT_ON_LIST = ErrorCode(JsonField.of("tag_value_not_on_list"))

            @JvmField
            val TOO_MANY_UNLISTED_TAG_VALUES =
                ErrorCode(JsonField.of("too_many_unlisted_tag_values"))

            @JvmField val UNKNOWN_TAG_KEY = ErrorCode(JsonField.of("unknown_tag_key"))

            @JvmField val REQUEST_BODY_TIMEOUT = ErrorCode(JsonField.of("request_body_timeout"))

            @JvmField
            val SETTINGS_DOCUMENT_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("settings_document_limit_exceeded"))

            @JvmField
            val SETTINGS_HISTORY_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("settings_history_limit_exceeded"))

            @JvmField
            val CMEK_FEATURE_UNSUPPORTED = ErrorCode(JsonField.of("cmek_feature_unsupported"))

            @JvmField
            val RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND =
                ErrorCode(JsonField.of("rbac_group_managed_settings_not_found"))

            @JvmField
            val RBAC_GROUP_ORDER_LIMIT_EXCEEDED =
                ErrorCode(JsonField.of("rbac_group_order_limit_exceeded"))

            @JvmField val RBAC_GROUP_NOT_FOUND = ErrorCode(JsonField.of("rbac_group_not_found"))

            @JvmField
            val SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED =
                ErrorCode(JsonField.of("slack_channel_set_up_settings_refused"))

            @JvmField val API_KEY_SCOPE_MISSING = ErrorCode(JsonField.of("api_key_scope_missing"))

            @JvmField
            val CLAUDE_TAG_WRITES_NOT_ENABLED =
                ErrorCode(JsonField.of("claude_tag_writes_not_enabled"))

            @JvmField
            val COMPLIANCE_CONFIGURATION_RESTRICTED =
                ErrorCode(JsonField.of("compliance_configuration_restricted"))

            @JvmField
            val ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED =
                ErrorCode(JsonField.of("organization_level_scoped_api_key_required"))

            @JvmField val ENVIRONMENT_NOT_FOUND = ErrorCode(JsonField.of("environment_not_found"))

            @JvmField
            val SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND =
                ErrorCode(JsonField.of("slack_channel_set_up_environment_not_found"))

            @JvmField
            val SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT =
                ErrorCode(JsonField.of("slack_channel_set_up_settings_conflict"))

            @JvmField val BUNDLE_LIMIT_EXCEEDED = ErrorCode(JsonField.of("bundle_limit_exceeded"))

            @JvmField val CMEK_NOT_RULED_OUT = ErrorCode(JsonField.of("cmek_not_ruled_out"))

            @JvmField
            val CMEK_OPERATION_UNSUPPORTED = ErrorCode(JsonField.of("cmek_operation_unsupported"))

            @JvmField
            val REMOTE_SESSIONS_NOT_ENABLED = ErrorCode(JsonField.of("remote_sessions_not_enabled"))

            @JvmField
            val BUNDLE_ATTACHMENT_NOT_SUPPORTED =
                ErrorCode(JsonField.of("bundle_attachment_not_supported"))

            @JvmField val BUNDLE_ON_CALL = ErrorCode(JsonField.of("bundle_on_call"))

            @JvmField val PLUGIN_LIMIT_EXCEEDED = ErrorCode(JsonField.of("plugin_limit_exceeded"))

            @JvmField val PLUGIN_NOT_AVAILABLE = ErrorCode(JsonField.of("plugin_not_available"))

            @JvmField
            val REPOSITORY_LIMIT_EXCEEDED = ErrorCode(JsonField.of("repository_limit_exceeded"))

            @JvmField
            val REPOSITORY_NOT_AVAILABLE = ErrorCode(JsonField.of("repository_not_available"))

            @JvmField val REPOSITORY_READ_ONLY = ErrorCode(JsonField.of("repository_read_only"))

            @JvmField val REPOSITORY_RENAMED = ErrorCode(JsonField.of("repository_renamed"))

            @JvmField val REPOSITORY_WRITABLE = ErrorCode(JsonField.of("repository_writable"))

            @JvmField
            val CREDENTIAL_AUTH_REQUIRED = ErrorCode(JsonField.of("credential_auth_required"))

            @JvmField
            val CREDENTIAL_HOST_NOT_ALLOWED = ErrorCode(JsonField.of("credential_host_not_allowed"))

            @JvmField
            val CREDENTIAL_HOST_RESTRICTED = ErrorCode(JsonField.of("credential_host_restricted"))

            @JvmField
            val CREDENTIAL_LIMIT_EXCEEDED = ErrorCode(JsonField.of("credential_limit_exceeded"))

            @JvmField
            val CREDENTIAL_ALREADY_EXISTS = ErrorCode(JsonField.of("credential_already_exists"))

            @JvmField val CREDENTIAL_HOST_IN_USE = ErrorCode(JsonField.of("credential_host_in_use"))

            @JvmField val CREDENTIAL_READ_ONLY = ErrorCode(JsonField.of("credential_read_only"))

            @JvmField
            val CLAUDE_TAG_CREDENTIALS_NOT_ENABLED =
                ErrorCode(JsonField.of("claude_tag_credentials_not_enabled"))

            @JvmField val DOMAIN_LIMIT_EXCEEDED = ErrorCode(JsonField.of("domain_limit_exceeded"))

            @JvmField val DOMAIN_ALREADY_EXISTS = ErrorCode(JsonField.of("domain_already_exists"))

            @JvmField val DOMAIN_READ_ONLY = ErrorCode(JsonField.of("domain_read_only"))

            @JvmStatic
            fun of(value: String): ErrorCode =
                // Intern known values so `==` works
                when (value) {
                    "available_tools_limit_exceeded" -> AVAILABLE_TOOLS_LIMIT_EXCEEDED
                    "claude_code_key_creator_not_member" -> CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER
                    "claude_code_version_too_old" -> CLAUDE_CODE_VERSION_TOO_OLD
                    "cmek_key_disabled" -> CMEK_KEY_DISABLED
                    "cmek_key_network_blocked" -> CMEK_KEY_NETWORK_BLOCKED
                    "cmek_not_approved" -> CMEK_NOT_APPROVED
                    "compaction_block_ambiguous" -> COMPACTION_BLOCK_AMBIGUOUS
                    "compaction_block_misplaced" -> COMPACTION_BLOCK_MISPLACED
                    "compaction_content_mismatch" -> COMPACTION_CONTENT_MISMATCH
                    "compaction_incomplete_turn" -> COMPACTION_INCOMPLETE_TURN
                    "compaction_nothing_to_summarize" -> COMPACTION_NOTHING_TO_SUMMARIZE
                    "compaction_signature_invalid" -> COMPACTION_SIGNATURE_INVALID
                    "compaction_too_many_tool_references" -> COMPACTION_TOO_MANY_TOOL_REFERENCES
                    "compaction_tool_changes_mismatch" -> COMPACTION_TOOL_CHANGES_MISMATCH
                    "image_dimensions_too_large" -> IMAGE_DIMENSIONS_TOO_LARGE
                    "inference_geo_required" -> INFERENCE_GEO_REQUIRED
                    "media_download_failed" -> MEDIA_DOWNLOAD_FAILED
                    "media_processing_failed" -> MEDIA_PROCESSING_FAILED
                    "organization_on_hold" -> ORGANIZATION_ON_HOLD
                    "organization_url_fetch_disabled" -> ORGANIZATION_URL_FETCH_DISABLED
                    "request_body_encoding_invalid" -> REQUEST_BODY_ENCODING_INVALID
                    "request_body_encoding_unsupported" -> REQUEST_BODY_ENCODING_UNSUPPORTED
                    "request_json_values_limit_exceeded" -> REQUEST_JSON_VALUES_LIMIT_EXCEEDED
                    "thread_already_continued" -> THREAD_ALREADY_CONTINUED
                    "thread_continue_in_flight" -> THREAD_CONTINUE_IN_FLIGHT
                    "thread_fingerprint_mismatch" -> THREAD_FINGERPRINT_MISMATCH
                    "thread_unsupported_request" -> THREAD_UNSUPPORTED_REQUEST
                    "tool_name_conflict" -> TOOL_NAME_CONFLICT
                    "tool_reference_unresolved" -> TOOL_REFERENCE_UNRESOLVED
                    "user_profile_required" -> USER_PROFILE_REQUIRED
                    "linked_organization_billing_unavailable" ->
                        LINKED_ORGANIZATION_BILLING_UNAVAILABLE
                    "linked_organization_spend_limit_reached" ->
                        LINKED_ORGANIZATION_SPEND_LIMIT_REACHED
                    "linked_billing_required" -> LINKED_BILLING_REQUIRED
                    "organization_media_urls_disabled" -> ORGANIZATION_MEDIA_URLS_DISABLED
                    "user_profile_billing_not_authorized" -> USER_PROFILE_BILLING_NOT_AUTHORIZED
                    "user_profile_not_billable" -> USER_PROFILE_NOT_BILLABLE
                    "thread_not_found" -> THREAD_NOT_FOUND
                    "skill_read_blocked_undecryptable" -> SKILL_READ_BLOCKED_UNDECRYPTABLE
                    "request_body_too_large_after_decoding" -> REQUEST_BODY_TOO_LARGE_AFTER_DECODING
                    "contract_spend_limit_reached" -> CONTRACT_SPEND_LIMIT_REACHED
                    "enforced_spend_limit_reached" -> ENFORCED_SPEND_LIMIT_REACHED
                    "ramp_limit_exceeded" -> RAMP_LIMIT_EXCEEDED
                    "schema_compilation_rate_limit_exceeded" ->
                        SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED
                    "cmek_key_unreachable" -> CMEK_KEY_UNREACHABLE
                    "storage_not_ready" -> STORAGE_NOT_READY
                    "compaction_unavailable" -> COMPACTION_UNAVAILABLE
                    "document_text_limit_exceeded" -> DOCUMENT_TEXT_LIMIT_EXCEEDED
                    "workspace_human_review_disabled" -> WORKSPACE_HUMAN_REVIEW_DISABLED
                    "storage_quota_exceeded" -> STORAGE_QUOTA_EXCEEDED
                    "file_not_downloadable" -> FILE_NOT_DOWNLOADABLE
                    "file_expired" -> FILE_EXPIRED
                    "cmek_context_unavailable" -> CMEK_CONTEXT_UNAVAILABLE
                    "org_api_key_limit_exceeded" -> ORG_API_KEY_LIMIT_EXCEEDED
                    "workspace_api_key_limit_exceeded" -> WORKSPACE_API_KEY_LIMIT_EXCEEDED
                    "api_key_requester_unconfirmed" -> API_KEY_REQUESTER_UNCONFIRMED
                    "sandbox_egress_restricted" -> SANDBOX_EGRESS_RESTRICTED
                    "user_profile_not_found" -> USER_PROFILE_NOT_FOUND
                    "external_key_in_workspace_policy" -> EXTERNAL_KEY_IN_WORKSPACE_POLICY
                    "already_member" -> ALREADY_MEMBER
                    "cannot_invite_emails_with_unverified_domains" ->
                        CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS
                    "email_domain_not_allowed" -> EMAIL_DOMAIN_NOT_ALLOWED
                    "invite_already_exists" -> INVITE_ALREADY_EXISTS
                    "org_member_limit_exceeded" -> ORG_MEMBER_LIMIT_EXCEEDED
                    "rbac_group_grants_owner_access" -> RBAC_GROUP_GRANTS_OWNER_ACCESS
                    "rbac_group_owner_access_unconfirmed" -> RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED
                    "cannot_remove_last_member" -> CANNOT_REMOVE_LAST_MEMBER
                    "concurrent_membership_change" -> CONCURRENT_MEMBERSHIP_CHANGE
                    "external_key_validation_failed" -> EXTERNAL_KEY_VALIDATION_FAILED
                    "external_key_validation_timed_out" -> EXTERNAL_KEY_VALIDATION_TIMED_OUT
                    "key_profile_mismatch" -> KEY_PROFILE_MISMATCH
                    "workspace_policy_violation" -> WORKSPACE_POLICY_VIOLATION
                    "external_key_changed" -> EXTERNAL_KEY_CHANGED
                    "workspace_created_incomplete" -> WORKSPACE_CREATED_INCOMPLETE
                    "baa_confirmation_required" -> BAA_CONFIRMATION_REQUIRED
                    "storage_profile_mismatch" -> STORAGE_PROFILE_MISMATCH
                    "user_profile_cleared" -> USER_PROFILE_CLEARED
                    "change_outcome_unknown" -> CHANGE_OUTCOME_UNKNOWN
                    "storage_attached_during_archive" -> STORAGE_ATTACHED_DURING_ARCHIVE
                    "workspace_member_limit_exceeded" -> WORKSPACE_MEMBER_LIMIT_EXCEEDED
                    "compliance_api_in_use" -> COMPLIANCE_API_IN_USE
                    "organization_type_not_supported" -> ORGANIZATION_TYPE_NOT_SUPPORTED
                    "parent_organization_required" -> PARENT_ORGANIZATION_REQUIRED
                    "rbac_role_not_found" -> RBAC_ROLE_NOT_FOUND
                    "unsupported_charset" -> UNSUPPORTED_CHARSET
                    "plugin_name_taken" -> PLUGIN_NAME_TAKEN
                    "skill_name_taken" -> SKILL_NAME_TAKEN
                    "registration_pending" -> REGISTRATION_PENDING
                    "scan_failed" -> SCAN_FAILED
                    "scan_pending" -> SCAN_PENDING
                    "mcp_server_name_invalid" -> MCP_SERVER_NAME_INVALID
                    "resumption_request_changed" -> RESUMPTION_REQUEST_CHANGED
                    "resumption_token_invalid" -> RESUMPTION_TOKEN_INVALID
                    "resumption_token_required" -> RESUMPTION_TOKEN_REQUIRED
                    "resumption_token_unusable" -> RESUMPTION_TOKEN_UNUSABLE
                    "organization_mcp_servers_disabled" -> ORGANIZATION_MCP_SERVERS_DISABLED
                    "resumption_token_check_unavailable" -> RESUMPTION_TOKEN_CHECK_UNAVAILABLE
                    "environment_create_disabled" -> ENVIRONMENT_CREATE_DISABLED
                    "environment_archived" -> ENVIRONMENT_ARCHIVED
                    "invalid_config_type_change" -> INVALID_CONFIG_TYPE_CHANGE
                    "environment_update_disabled" -> ENVIRONMENT_UPDATE_DISABLED
                    "heartbeat_precondition_failed" -> HEARTBEAT_PRECONDITION_FAILED
                    "invalid_metadata" -> INVALID_METADATA
                    "authorization_check_unavailable" -> AUTHORIZATION_CHECK_UNAVAILABLE
                    "eligibility_list_not_found" -> ELIGIBILITY_LIST_NOT_FOUND
                    "eligibility_list_file_retired" -> ELIGIBILITY_LIST_FILE_RETIRED
                    "grant_required" -> GRANT_REQUIRED
                    "organization_not_eligible" -> ORGANIZATION_NOT_ELIGIBLE
                    "provider_not_allowed" -> PROVIDER_NOT_ALLOWED
                    "unsupported_region" -> UNSUPPORTED_REGION
                    "storage_already_registered" -> STORAGE_ALREADY_REGISTERED
                    "invalid_storage_arn" -> INVALID_STORAGE_ARN
                    "external_storage_in_use" -> EXTERNAL_STORAGE_IN_USE
                    "external_storage_in_workspace_policy" -> EXTERNAL_STORAGE_IN_WORKSPACE_POLICY
                    "storage_verification_failed" -> STORAGE_VERIFICATION_FAILED
                    "external_key_not_found" -> EXTERNAL_KEY_NOT_FOUND
                    "external_key_provider_mismatch" -> EXTERNAL_KEY_PROVIDER_MISMATCH
                    "gcp_project_not_verified" -> GCP_PROJECT_NOT_VERIFIED
                    "region_not_supported" -> REGION_NOT_SUPPORTED
                    "storage_not_approved" -> STORAGE_NOT_APPROVED
                    "gcp_project_controlled_by_another_organization" ->
                        GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION
                    "storage_in_use" -> STORAGE_IN_USE
                    "cannot_sign_out_primary_owner" -> CANNOT_SIGN_OUT_PRIMARY_OWNER
                    "cannot_sign_out_self" -> CANNOT_SIGN_OUT_SELF
                    "organization_not_enrolled_in_beta" -> ORGANIZATION_NOT_ENROLLED_IN_BETA
                    "cannot_sign_out_managed_member" -> CANNOT_SIGN_OUT_MANAGED_MEMBER
                    "cannot_sign_out_membership_admin" -> CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN
                    "cannot_sign_out_owner" -> CANNOT_SIGN_OUT_OWNER
                    "cannot_sign_out_privileged_member" -> CANNOT_SIGN_OUT_PRIVILEGED_MEMBER
                    "approval_required" -> APPROVAL_REQUIRED
                    "external_storage_not_available" -> EXTERNAL_STORAGE_NOT_AVAILABLE
                    "human_review_not_available" -> HUMAN_REVIEW_NOT_AVAILABLE
                    "human_review_on_with_external_storage" -> HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE
                    "storage_capacity_reached" -> STORAGE_CAPACITY_REACHED
                    "storage_not_attachable" -> STORAGE_NOT_ATTACHABLE
                    "transcripts_storage_required" -> TRANSCRIPTS_STORAGE_REQUIRED
                    "storage_attach_limit_reached" -> STORAGE_ATTACH_LIMIT_REACHED
                    "storage_profile_still_required" -> STORAGE_PROFILE_STILL_REQUIRED
                    "storage_changed_concurrently" -> STORAGE_CHANGED_CONCURRENTLY
                    "workspace_changed_concurrently" -> WORKSPACE_CHANGED_CONCURRENTLY
                    "ip_not_in_allowed_range" -> IP_NOT_IN_ALLOWED_RANGE
                    "ip_allowlist_cannot_remove_last_range" -> IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE
                    "ip_allowlist_duplicate_range" -> IP_ALLOWLIST_DUPLICATE_RANGE
                    "ip_allowlist_range_too_broad" -> IP_ALLOWLIST_RANGE_TOO_BROAD
                    "ip_allowlist_too_many_changes" -> IP_ALLOWLIST_TOO_MANY_CHANGES
                    "ip_allowlist_too_many_ranges" -> IP_ALLOWLIST_TOO_MANY_RANGES
                    "ip_allowlist_would_lock_out" -> IP_ALLOWLIST_WOULD_LOCK_OUT
                    "ip_allowlist_changes_disabled" -> IP_ALLOWLIST_CHANGES_DISABLED
                    "ip_allowlist_busy" -> IP_ALLOWLIST_BUSY
                    "ip_allowlist_version_mismatch" -> IP_ALLOWLIST_VERSION_MISMATCH
                    "report_page_too_large" -> REPORT_PAGE_TOO_LARGE
                    "too_many_report_groups" -> TOO_MANY_REPORT_GROUPS
                    "spend_limits_admin_api_writes_not_enabled" ->
                        SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED
                    "too_many_connectors" -> TOO_MANY_CONNECTORS
                    "too_many_connector_requests" -> TOO_MANY_CONNECTOR_REQUESTS
                    "connector_previously_removed" -> CONNECTOR_PREVIOUSLY_REMOVED
                    "connector_request_denied" -> CONNECTOR_REQUEST_DENIED
                    "connector_requires_setup" -> CONNECTOR_REQUIRES_SETUP
                    "connector_unavailable" -> CONNECTOR_UNAVAILABLE
                    "legal_attestation_required" -> LEGAL_ATTESTATION_REQUIRED
                    "block_not_removed" -> BLOCK_NOT_REMOVED
                    "connector_request_approved" -> CONNECTOR_REQUEST_APPROVED
                    "block_not_recorded" -> BLOCK_NOT_RECORDED
                    "tag_key_not_list" -> TAG_KEY_NOT_LIST
                    "invalid_tag_value" -> INVALID_TAG_VALUE
                    "tag_key_archived" -> TAG_KEY_ARCHIVED
                    "too_many_listed_tag_values" -> TOO_MANY_LISTED_TAG_VALUES
                    "tag_value_archived" -> TAG_VALUE_ARCHIVED
                    "tag_value_not_on_list" -> TAG_VALUE_NOT_ON_LIST
                    "too_many_unlisted_tag_values" -> TOO_MANY_UNLISTED_TAG_VALUES
                    "unknown_tag_key" -> UNKNOWN_TAG_KEY
                    "request_body_timeout" -> REQUEST_BODY_TIMEOUT
                    "settings_document_limit_exceeded" -> SETTINGS_DOCUMENT_LIMIT_EXCEEDED
                    "settings_history_limit_exceeded" -> SETTINGS_HISTORY_LIMIT_EXCEEDED
                    "cmek_feature_unsupported" -> CMEK_FEATURE_UNSUPPORTED
                    "rbac_group_managed_settings_not_found" -> RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND
                    "rbac_group_order_limit_exceeded" -> RBAC_GROUP_ORDER_LIMIT_EXCEEDED
                    "rbac_group_not_found" -> RBAC_GROUP_NOT_FOUND
                    "slack_channel_set_up_settings_refused" -> SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED
                    "api_key_scope_missing" -> API_KEY_SCOPE_MISSING
                    "claude_tag_writes_not_enabled" -> CLAUDE_TAG_WRITES_NOT_ENABLED
                    "compliance_configuration_restricted" -> COMPLIANCE_CONFIGURATION_RESTRICTED
                    "organization_level_scoped_api_key_required" ->
                        ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED
                    "environment_not_found" -> ENVIRONMENT_NOT_FOUND
                    "slack_channel_set_up_environment_not_found" ->
                        SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND
                    "slack_channel_set_up_settings_conflict" ->
                        SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT
                    "bundle_limit_exceeded" -> BUNDLE_LIMIT_EXCEEDED
                    "cmek_not_ruled_out" -> CMEK_NOT_RULED_OUT
                    "cmek_operation_unsupported" -> CMEK_OPERATION_UNSUPPORTED
                    "remote_sessions_not_enabled" -> REMOTE_SESSIONS_NOT_ENABLED
                    "bundle_attachment_not_supported" -> BUNDLE_ATTACHMENT_NOT_SUPPORTED
                    "bundle_on_call" -> BUNDLE_ON_CALL
                    "plugin_limit_exceeded" -> PLUGIN_LIMIT_EXCEEDED
                    "plugin_not_available" -> PLUGIN_NOT_AVAILABLE
                    "repository_limit_exceeded" -> REPOSITORY_LIMIT_EXCEEDED
                    "repository_not_available" -> REPOSITORY_NOT_AVAILABLE
                    "repository_read_only" -> REPOSITORY_READ_ONLY
                    "repository_renamed" -> REPOSITORY_RENAMED
                    "repository_writable" -> REPOSITORY_WRITABLE
                    "credential_auth_required" -> CREDENTIAL_AUTH_REQUIRED
                    "credential_host_not_allowed" -> CREDENTIAL_HOST_NOT_ALLOWED
                    "credential_host_restricted" -> CREDENTIAL_HOST_RESTRICTED
                    "credential_limit_exceeded" -> CREDENTIAL_LIMIT_EXCEEDED
                    "credential_already_exists" -> CREDENTIAL_ALREADY_EXISTS
                    "credential_host_in_use" -> CREDENTIAL_HOST_IN_USE
                    "credential_read_only" -> CREDENTIAL_READ_ONLY
                    "claude_tag_credentials_not_enabled" -> CLAUDE_TAG_CREDENTIALS_NOT_ENABLED
                    "domain_limit_exceeded" -> DOMAIN_LIMIT_EXCEEDED
                    "domain_already_exists" -> DOMAIN_ALREADY_EXISTS
                    "domain_read_only" -> DOMAIN_READ_ONLY
                    else -> ErrorCode(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): ErrorCode =
                value.asString().getOrNull()?.let { of(it) } ?: ErrorCode(value)
        }

        /** An enum containing [ErrorCode]'s known values. */
        enum class Known {
            AVAILABLE_TOOLS_LIMIT_EXCEEDED,
            CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER,
            CLAUDE_CODE_VERSION_TOO_OLD,
            CMEK_KEY_DISABLED,
            CMEK_KEY_NETWORK_BLOCKED,
            CMEK_NOT_APPROVED,
            COMPACTION_BLOCK_AMBIGUOUS,
            COMPACTION_BLOCK_MISPLACED,
            COMPACTION_CONTENT_MISMATCH,
            COMPACTION_INCOMPLETE_TURN,
            COMPACTION_NOTHING_TO_SUMMARIZE,
            COMPACTION_SIGNATURE_INVALID,
            COMPACTION_TOO_MANY_TOOL_REFERENCES,
            COMPACTION_TOOL_CHANGES_MISMATCH,
            IMAGE_DIMENSIONS_TOO_LARGE,
            INFERENCE_GEO_REQUIRED,
            MEDIA_DOWNLOAD_FAILED,
            MEDIA_PROCESSING_FAILED,
            ORGANIZATION_ON_HOLD,
            ORGANIZATION_URL_FETCH_DISABLED,
            REQUEST_BODY_ENCODING_INVALID,
            REQUEST_BODY_ENCODING_UNSUPPORTED,
            REQUEST_JSON_VALUES_LIMIT_EXCEEDED,
            THREAD_ALREADY_CONTINUED,
            THREAD_CONTINUE_IN_FLIGHT,
            THREAD_FINGERPRINT_MISMATCH,
            THREAD_UNSUPPORTED_REQUEST,
            TOOL_NAME_CONFLICT,
            TOOL_REFERENCE_UNRESOLVED,
            USER_PROFILE_REQUIRED,
            LINKED_ORGANIZATION_BILLING_UNAVAILABLE,
            LINKED_ORGANIZATION_SPEND_LIMIT_REACHED,
            LINKED_BILLING_REQUIRED,
            ORGANIZATION_MEDIA_URLS_DISABLED,
            USER_PROFILE_BILLING_NOT_AUTHORIZED,
            USER_PROFILE_NOT_BILLABLE,
            THREAD_NOT_FOUND,
            SKILL_READ_BLOCKED_UNDECRYPTABLE,
            REQUEST_BODY_TOO_LARGE_AFTER_DECODING,
            CONTRACT_SPEND_LIMIT_REACHED,
            ENFORCED_SPEND_LIMIT_REACHED,
            RAMP_LIMIT_EXCEEDED,
            SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED,
            CMEK_KEY_UNREACHABLE,
            STORAGE_NOT_READY,
            COMPACTION_UNAVAILABLE,
            DOCUMENT_TEXT_LIMIT_EXCEEDED,
            WORKSPACE_HUMAN_REVIEW_DISABLED,
            STORAGE_QUOTA_EXCEEDED,
            FILE_NOT_DOWNLOADABLE,
            FILE_EXPIRED,
            CMEK_CONTEXT_UNAVAILABLE,
            ORG_API_KEY_LIMIT_EXCEEDED,
            WORKSPACE_API_KEY_LIMIT_EXCEEDED,
            API_KEY_REQUESTER_UNCONFIRMED,
            SANDBOX_EGRESS_RESTRICTED,
            USER_PROFILE_NOT_FOUND,
            EXTERNAL_KEY_IN_WORKSPACE_POLICY,
            ALREADY_MEMBER,
            CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS,
            EMAIL_DOMAIN_NOT_ALLOWED,
            INVITE_ALREADY_EXISTS,
            ORG_MEMBER_LIMIT_EXCEEDED,
            RBAC_GROUP_GRANTS_OWNER_ACCESS,
            RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED,
            CANNOT_REMOVE_LAST_MEMBER,
            CONCURRENT_MEMBERSHIP_CHANGE,
            EXTERNAL_KEY_VALIDATION_FAILED,
            EXTERNAL_KEY_VALIDATION_TIMED_OUT,
            KEY_PROFILE_MISMATCH,
            WORKSPACE_POLICY_VIOLATION,
            EXTERNAL_KEY_CHANGED,
            WORKSPACE_CREATED_INCOMPLETE,
            BAA_CONFIRMATION_REQUIRED,
            STORAGE_PROFILE_MISMATCH,
            USER_PROFILE_CLEARED,
            CHANGE_OUTCOME_UNKNOWN,
            STORAGE_ATTACHED_DURING_ARCHIVE,
            WORKSPACE_MEMBER_LIMIT_EXCEEDED,
            COMPLIANCE_API_IN_USE,
            ORGANIZATION_TYPE_NOT_SUPPORTED,
            PARENT_ORGANIZATION_REQUIRED,
            RBAC_ROLE_NOT_FOUND,
            UNSUPPORTED_CHARSET,
            PLUGIN_NAME_TAKEN,
            SKILL_NAME_TAKEN,
            REGISTRATION_PENDING,
            SCAN_FAILED,
            SCAN_PENDING,
            MCP_SERVER_NAME_INVALID,
            RESUMPTION_REQUEST_CHANGED,
            RESUMPTION_TOKEN_INVALID,
            RESUMPTION_TOKEN_REQUIRED,
            RESUMPTION_TOKEN_UNUSABLE,
            ORGANIZATION_MCP_SERVERS_DISABLED,
            RESUMPTION_TOKEN_CHECK_UNAVAILABLE,
            ENVIRONMENT_CREATE_DISABLED,
            ENVIRONMENT_ARCHIVED,
            INVALID_CONFIG_TYPE_CHANGE,
            ENVIRONMENT_UPDATE_DISABLED,
            HEARTBEAT_PRECONDITION_FAILED,
            INVALID_METADATA,
            AUTHORIZATION_CHECK_UNAVAILABLE,
            ELIGIBILITY_LIST_NOT_FOUND,
            ELIGIBILITY_LIST_FILE_RETIRED,
            GRANT_REQUIRED,
            ORGANIZATION_NOT_ELIGIBLE,
            PROVIDER_NOT_ALLOWED,
            UNSUPPORTED_REGION,
            STORAGE_ALREADY_REGISTERED,
            INVALID_STORAGE_ARN,
            EXTERNAL_STORAGE_IN_USE,
            EXTERNAL_STORAGE_IN_WORKSPACE_POLICY,
            STORAGE_VERIFICATION_FAILED,
            EXTERNAL_KEY_NOT_FOUND,
            EXTERNAL_KEY_PROVIDER_MISMATCH,
            GCP_PROJECT_NOT_VERIFIED,
            REGION_NOT_SUPPORTED,
            STORAGE_NOT_APPROVED,
            GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION,
            STORAGE_IN_USE,
            CANNOT_SIGN_OUT_PRIMARY_OWNER,
            CANNOT_SIGN_OUT_SELF,
            ORGANIZATION_NOT_ENROLLED_IN_BETA,
            CANNOT_SIGN_OUT_MANAGED_MEMBER,
            CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN,
            CANNOT_SIGN_OUT_OWNER,
            CANNOT_SIGN_OUT_PRIVILEGED_MEMBER,
            APPROVAL_REQUIRED,
            EXTERNAL_STORAGE_NOT_AVAILABLE,
            HUMAN_REVIEW_NOT_AVAILABLE,
            HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE,
            STORAGE_CAPACITY_REACHED,
            STORAGE_NOT_ATTACHABLE,
            TRANSCRIPTS_STORAGE_REQUIRED,
            STORAGE_ATTACH_LIMIT_REACHED,
            STORAGE_PROFILE_STILL_REQUIRED,
            STORAGE_CHANGED_CONCURRENTLY,
            WORKSPACE_CHANGED_CONCURRENTLY,
            IP_NOT_IN_ALLOWED_RANGE,
            IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE,
            IP_ALLOWLIST_DUPLICATE_RANGE,
            IP_ALLOWLIST_RANGE_TOO_BROAD,
            IP_ALLOWLIST_TOO_MANY_CHANGES,
            IP_ALLOWLIST_TOO_MANY_RANGES,
            IP_ALLOWLIST_WOULD_LOCK_OUT,
            IP_ALLOWLIST_CHANGES_DISABLED,
            IP_ALLOWLIST_BUSY,
            IP_ALLOWLIST_VERSION_MISMATCH,
            REPORT_PAGE_TOO_LARGE,
            TOO_MANY_REPORT_GROUPS,
            SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED,
            TOO_MANY_CONNECTORS,
            TOO_MANY_CONNECTOR_REQUESTS,
            CONNECTOR_PREVIOUSLY_REMOVED,
            CONNECTOR_REQUEST_DENIED,
            CONNECTOR_REQUIRES_SETUP,
            CONNECTOR_UNAVAILABLE,
            LEGAL_ATTESTATION_REQUIRED,
            BLOCK_NOT_REMOVED,
            CONNECTOR_REQUEST_APPROVED,
            BLOCK_NOT_RECORDED,
            TAG_KEY_NOT_LIST,
            INVALID_TAG_VALUE,
            TAG_KEY_ARCHIVED,
            TOO_MANY_LISTED_TAG_VALUES,
            TAG_VALUE_ARCHIVED,
            TAG_VALUE_NOT_ON_LIST,
            TOO_MANY_UNLISTED_TAG_VALUES,
            UNKNOWN_TAG_KEY,
            REQUEST_BODY_TIMEOUT,
            SETTINGS_DOCUMENT_LIMIT_EXCEEDED,
            SETTINGS_HISTORY_LIMIT_EXCEEDED,
            CMEK_FEATURE_UNSUPPORTED,
            RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND,
            RBAC_GROUP_ORDER_LIMIT_EXCEEDED,
            RBAC_GROUP_NOT_FOUND,
            SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED,
            API_KEY_SCOPE_MISSING,
            CLAUDE_TAG_WRITES_NOT_ENABLED,
            COMPLIANCE_CONFIGURATION_RESTRICTED,
            ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED,
            ENVIRONMENT_NOT_FOUND,
            SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND,
            SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT,
            BUNDLE_LIMIT_EXCEEDED,
            CMEK_NOT_RULED_OUT,
            CMEK_OPERATION_UNSUPPORTED,
            REMOTE_SESSIONS_NOT_ENABLED,
            BUNDLE_ATTACHMENT_NOT_SUPPORTED,
            BUNDLE_ON_CALL,
            PLUGIN_LIMIT_EXCEEDED,
            PLUGIN_NOT_AVAILABLE,
            REPOSITORY_LIMIT_EXCEEDED,
            REPOSITORY_NOT_AVAILABLE,
            REPOSITORY_READ_ONLY,
            REPOSITORY_RENAMED,
            REPOSITORY_WRITABLE,
            CREDENTIAL_AUTH_REQUIRED,
            CREDENTIAL_HOST_NOT_ALLOWED,
            CREDENTIAL_HOST_RESTRICTED,
            CREDENTIAL_LIMIT_EXCEEDED,
            CREDENTIAL_ALREADY_EXISTS,
            CREDENTIAL_HOST_IN_USE,
            CREDENTIAL_READ_ONLY,
            CLAUDE_TAG_CREDENTIALS_NOT_ENABLED,
            DOMAIN_LIMIT_EXCEEDED,
            DOMAIN_ALREADY_EXISTS,
            DOMAIN_READ_ONLY,
        }

        /**
         * An enum containing [ErrorCode]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ErrorCode] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AVAILABLE_TOOLS_LIMIT_EXCEEDED,
            CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER,
            CLAUDE_CODE_VERSION_TOO_OLD,
            CMEK_KEY_DISABLED,
            CMEK_KEY_NETWORK_BLOCKED,
            CMEK_NOT_APPROVED,
            COMPACTION_BLOCK_AMBIGUOUS,
            COMPACTION_BLOCK_MISPLACED,
            COMPACTION_CONTENT_MISMATCH,
            COMPACTION_INCOMPLETE_TURN,
            COMPACTION_NOTHING_TO_SUMMARIZE,
            COMPACTION_SIGNATURE_INVALID,
            COMPACTION_TOO_MANY_TOOL_REFERENCES,
            COMPACTION_TOOL_CHANGES_MISMATCH,
            IMAGE_DIMENSIONS_TOO_LARGE,
            INFERENCE_GEO_REQUIRED,
            MEDIA_DOWNLOAD_FAILED,
            MEDIA_PROCESSING_FAILED,
            ORGANIZATION_ON_HOLD,
            ORGANIZATION_URL_FETCH_DISABLED,
            REQUEST_BODY_ENCODING_INVALID,
            REQUEST_BODY_ENCODING_UNSUPPORTED,
            REQUEST_JSON_VALUES_LIMIT_EXCEEDED,
            THREAD_ALREADY_CONTINUED,
            THREAD_CONTINUE_IN_FLIGHT,
            THREAD_FINGERPRINT_MISMATCH,
            THREAD_UNSUPPORTED_REQUEST,
            TOOL_NAME_CONFLICT,
            TOOL_REFERENCE_UNRESOLVED,
            USER_PROFILE_REQUIRED,
            LINKED_ORGANIZATION_BILLING_UNAVAILABLE,
            LINKED_ORGANIZATION_SPEND_LIMIT_REACHED,
            LINKED_BILLING_REQUIRED,
            ORGANIZATION_MEDIA_URLS_DISABLED,
            USER_PROFILE_BILLING_NOT_AUTHORIZED,
            USER_PROFILE_NOT_BILLABLE,
            THREAD_NOT_FOUND,
            SKILL_READ_BLOCKED_UNDECRYPTABLE,
            REQUEST_BODY_TOO_LARGE_AFTER_DECODING,
            CONTRACT_SPEND_LIMIT_REACHED,
            ENFORCED_SPEND_LIMIT_REACHED,
            RAMP_LIMIT_EXCEEDED,
            SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED,
            CMEK_KEY_UNREACHABLE,
            STORAGE_NOT_READY,
            COMPACTION_UNAVAILABLE,
            DOCUMENT_TEXT_LIMIT_EXCEEDED,
            WORKSPACE_HUMAN_REVIEW_DISABLED,
            STORAGE_QUOTA_EXCEEDED,
            FILE_NOT_DOWNLOADABLE,
            FILE_EXPIRED,
            CMEK_CONTEXT_UNAVAILABLE,
            ORG_API_KEY_LIMIT_EXCEEDED,
            WORKSPACE_API_KEY_LIMIT_EXCEEDED,
            API_KEY_REQUESTER_UNCONFIRMED,
            SANDBOX_EGRESS_RESTRICTED,
            USER_PROFILE_NOT_FOUND,
            EXTERNAL_KEY_IN_WORKSPACE_POLICY,
            ALREADY_MEMBER,
            CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS,
            EMAIL_DOMAIN_NOT_ALLOWED,
            INVITE_ALREADY_EXISTS,
            ORG_MEMBER_LIMIT_EXCEEDED,
            RBAC_GROUP_GRANTS_OWNER_ACCESS,
            RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED,
            CANNOT_REMOVE_LAST_MEMBER,
            CONCURRENT_MEMBERSHIP_CHANGE,
            EXTERNAL_KEY_VALIDATION_FAILED,
            EXTERNAL_KEY_VALIDATION_TIMED_OUT,
            KEY_PROFILE_MISMATCH,
            WORKSPACE_POLICY_VIOLATION,
            EXTERNAL_KEY_CHANGED,
            WORKSPACE_CREATED_INCOMPLETE,
            BAA_CONFIRMATION_REQUIRED,
            STORAGE_PROFILE_MISMATCH,
            USER_PROFILE_CLEARED,
            CHANGE_OUTCOME_UNKNOWN,
            STORAGE_ATTACHED_DURING_ARCHIVE,
            WORKSPACE_MEMBER_LIMIT_EXCEEDED,
            COMPLIANCE_API_IN_USE,
            ORGANIZATION_TYPE_NOT_SUPPORTED,
            PARENT_ORGANIZATION_REQUIRED,
            RBAC_ROLE_NOT_FOUND,
            UNSUPPORTED_CHARSET,
            PLUGIN_NAME_TAKEN,
            SKILL_NAME_TAKEN,
            REGISTRATION_PENDING,
            SCAN_FAILED,
            SCAN_PENDING,
            MCP_SERVER_NAME_INVALID,
            RESUMPTION_REQUEST_CHANGED,
            RESUMPTION_TOKEN_INVALID,
            RESUMPTION_TOKEN_REQUIRED,
            RESUMPTION_TOKEN_UNUSABLE,
            ORGANIZATION_MCP_SERVERS_DISABLED,
            RESUMPTION_TOKEN_CHECK_UNAVAILABLE,
            ENVIRONMENT_CREATE_DISABLED,
            ENVIRONMENT_ARCHIVED,
            INVALID_CONFIG_TYPE_CHANGE,
            ENVIRONMENT_UPDATE_DISABLED,
            HEARTBEAT_PRECONDITION_FAILED,
            INVALID_METADATA,
            AUTHORIZATION_CHECK_UNAVAILABLE,
            ELIGIBILITY_LIST_NOT_FOUND,
            ELIGIBILITY_LIST_FILE_RETIRED,
            GRANT_REQUIRED,
            ORGANIZATION_NOT_ELIGIBLE,
            PROVIDER_NOT_ALLOWED,
            UNSUPPORTED_REGION,
            STORAGE_ALREADY_REGISTERED,
            INVALID_STORAGE_ARN,
            EXTERNAL_STORAGE_IN_USE,
            EXTERNAL_STORAGE_IN_WORKSPACE_POLICY,
            STORAGE_VERIFICATION_FAILED,
            EXTERNAL_KEY_NOT_FOUND,
            EXTERNAL_KEY_PROVIDER_MISMATCH,
            GCP_PROJECT_NOT_VERIFIED,
            REGION_NOT_SUPPORTED,
            STORAGE_NOT_APPROVED,
            GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION,
            STORAGE_IN_USE,
            CANNOT_SIGN_OUT_PRIMARY_OWNER,
            CANNOT_SIGN_OUT_SELF,
            ORGANIZATION_NOT_ENROLLED_IN_BETA,
            CANNOT_SIGN_OUT_MANAGED_MEMBER,
            CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN,
            CANNOT_SIGN_OUT_OWNER,
            CANNOT_SIGN_OUT_PRIVILEGED_MEMBER,
            APPROVAL_REQUIRED,
            EXTERNAL_STORAGE_NOT_AVAILABLE,
            HUMAN_REVIEW_NOT_AVAILABLE,
            HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE,
            STORAGE_CAPACITY_REACHED,
            STORAGE_NOT_ATTACHABLE,
            TRANSCRIPTS_STORAGE_REQUIRED,
            STORAGE_ATTACH_LIMIT_REACHED,
            STORAGE_PROFILE_STILL_REQUIRED,
            STORAGE_CHANGED_CONCURRENTLY,
            WORKSPACE_CHANGED_CONCURRENTLY,
            IP_NOT_IN_ALLOWED_RANGE,
            IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE,
            IP_ALLOWLIST_DUPLICATE_RANGE,
            IP_ALLOWLIST_RANGE_TOO_BROAD,
            IP_ALLOWLIST_TOO_MANY_CHANGES,
            IP_ALLOWLIST_TOO_MANY_RANGES,
            IP_ALLOWLIST_WOULD_LOCK_OUT,
            IP_ALLOWLIST_CHANGES_DISABLED,
            IP_ALLOWLIST_BUSY,
            IP_ALLOWLIST_VERSION_MISMATCH,
            REPORT_PAGE_TOO_LARGE,
            TOO_MANY_REPORT_GROUPS,
            SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED,
            TOO_MANY_CONNECTORS,
            TOO_MANY_CONNECTOR_REQUESTS,
            CONNECTOR_PREVIOUSLY_REMOVED,
            CONNECTOR_REQUEST_DENIED,
            CONNECTOR_REQUIRES_SETUP,
            CONNECTOR_UNAVAILABLE,
            LEGAL_ATTESTATION_REQUIRED,
            BLOCK_NOT_REMOVED,
            CONNECTOR_REQUEST_APPROVED,
            BLOCK_NOT_RECORDED,
            TAG_KEY_NOT_LIST,
            INVALID_TAG_VALUE,
            TAG_KEY_ARCHIVED,
            TOO_MANY_LISTED_TAG_VALUES,
            TAG_VALUE_ARCHIVED,
            TAG_VALUE_NOT_ON_LIST,
            TOO_MANY_UNLISTED_TAG_VALUES,
            UNKNOWN_TAG_KEY,
            REQUEST_BODY_TIMEOUT,
            SETTINGS_DOCUMENT_LIMIT_EXCEEDED,
            SETTINGS_HISTORY_LIMIT_EXCEEDED,
            CMEK_FEATURE_UNSUPPORTED,
            RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND,
            RBAC_GROUP_ORDER_LIMIT_EXCEEDED,
            RBAC_GROUP_NOT_FOUND,
            SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED,
            API_KEY_SCOPE_MISSING,
            CLAUDE_TAG_WRITES_NOT_ENABLED,
            COMPLIANCE_CONFIGURATION_RESTRICTED,
            ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED,
            ENVIRONMENT_NOT_FOUND,
            SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND,
            SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT,
            BUNDLE_LIMIT_EXCEEDED,
            CMEK_NOT_RULED_OUT,
            CMEK_OPERATION_UNSUPPORTED,
            REMOTE_SESSIONS_NOT_ENABLED,
            BUNDLE_ATTACHMENT_NOT_SUPPORTED,
            BUNDLE_ON_CALL,
            PLUGIN_LIMIT_EXCEEDED,
            PLUGIN_NOT_AVAILABLE,
            REPOSITORY_LIMIT_EXCEEDED,
            REPOSITORY_NOT_AVAILABLE,
            REPOSITORY_READ_ONLY,
            REPOSITORY_RENAMED,
            REPOSITORY_WRITABLE,
            CREDENTIAL_AUTH_REQUIRED,
            CREDENTIAL_HOST_NOT_ALLOWED,
            CREDENTIAL_HOST_RESTRICTED,
            CREDENTIAL_LIMIT_EXCEEDED,
            CREDENTIAL_ALREADY_EXISTS,
            CREDENTIAL_HOST_IN_USE,
            CREDENTIAL_READ_ONLY,
            CLAUDE_TAG_CREDENTIALS_NOT_ENABLED,
            DOMAIN_LIMIT_EXCEEDED,
            DOMAIN_ALREADY_EXISTS,
            DOMAIN_READ_ONLY,
            /**
             * An enum member indicating that [ErrorCode] was instantiated with an unknown value.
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
                AVAILABLE_TOOLS_LIMIT_EXCEEDED -> Value.AVAILABLE_TOOLS_LIMIT_EXCEEDED
                CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER -> Value.CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER
                CLAUDE_CODE_VERSION_TOO_OLD -> Value.CLAUDE_CODE_VERSION_TOO_OLD
                CMEK_KEY_DISABLED -> Value.CMEK_KEY_DISABLED
                CMEK_KEY_NETWORK_BLOCKED -> Value.CMEK_KEY_NETWORK_BLOCKED
                CMEK_NOT_APPROVED -> Value.CMEK_NOT_APPROVED
                COMPACTION_BLOCK_AMBIGUOUS -> Value.COMPACTION_BLOCK_AMBIGUOUS
                COMPACTION_BLOCK_MISPLACED -> Value.COMPACTION_BLOCK_MISPLACED
                COMPACTION_CONTENT_MISMATCH -> Value.COMPACTION_CONTENT_MISMATCH
                COMPACTION_INCOMPLETE_TURN -> Value.COMPACTION_INCOMPLETE_TURN
                COMPACTION_NOTHING_TO_SUMMARIZE -> Value.COMPACTION_NOTHING_TO_SUMMARIZE
                COMPACTION_SIGNATURE_INVALID -> Value.COMPACTION_SIGNATURE_INVALID
                COMPACTION_TOO_MANY_TOOL_REFERENCES -> Value.COMPACTION_TOO_MANY_TOOL_REFERENCES
                COMPACTION_TOOL_CHANGES_MISMATCH -> Value.COMPACTION_TOOL_CHANGES_MISMATCH
                IMAGE_DIMENSIONS_TOO_LARGE -> Value.IMAGE_DIMENSIONS_TOO_LARGE
                INFERENCE_GEO_REQUIRED -> Value.INFERENCE_GEO_REQUIRED
                MEDIA_DOWNLOAD_FAILED -> Value.MEDIA_DOWNLOAD_FAILED
                MEDIA_PROCESSING_FAILED -> Value.MEDIA_PROCESSING_FAILED
                ORGANIZATION_ON_HOLD -> Value.ORGANIZATION_ON_HOLD
                ORGANIZATION_URL_FETCH_DISABLED -> Value.ORGANIZATION_URL_FETCH_DISABLED
                REQUEST_BODY_ENCODING_INVALID -> Value.REQUEST_BODY_ENCODING_INVALID
                REQUEST_BODY_ENCODING_UNSUPPORTED -> Value.REQUEST_BODY_ENCODING_UNSUPPORTED
                REQUEST_JSON_VALUES_LIMIT_EXCEEDED -> Value.REQUEST_JSON_VALUES_LIMIT_EXCEEDED
                THREAD_ALREADY_CONTINUED -> Value.THREAD_ALREADY_CONTINUED
                THREAD_CONTINUE_IN_FLIGHT -> Value.THREAD_CONTINUE_IN_FLIGHT
                THREAD_FINGERPRINT_MISMATCH -> Value.THREAD_FINGERPRINT_MISMATCH
                THREAD_UNSUPPORTED_REQUEST -> Value.THREAD_UNSUPPORTED_REQUEST
                TOOL_NAME_CONFLICT -> Value.TOOL_NAME_CONFLICT
                TOOL_REFERENCE_UNRESOLVED -> Value.TOOL_REFERENCE_UNRESOLVED
                USER_PROFILE_REQUIRED -> Value.USER_PROFILE_REQUIRED
                LINKED_ORGANIZATION_BILLING_UNAVAILABLE ->
                    Value.LINKED_ORGANIZATION_BILLING_UNAVAILABLE
                LINKED_ORGANIZATION_SPEND_LIMIT_REACHED ->
                    Value.LINKED_ORGANIZATION_SPEND_LIMIT_REACHED
                LINKED_BILLING_REQUIRED -> Value.LINKED_BILLING_REQUIRED
                ORGANIZATION_MEDIA_URLS_DISABLED -> Value.ORGANIZATION_MEDIA_URLS_DISABLED
                USER_PROFILE_BILLING_NOT_AUTHORIZED -> Value.USER_PROFILE_BILLING_NOT_AUTHORIZED
                USER_PROFILE_NOT_BILLABLE -> Value.USER_PROFILE_NOT_BILLABLE
                THREAD_NOT_FOUND -> Value.THREAD_NOT_FOUND
                SKILL_READ_BLOCKED_UNDECRYPTABLE -> Value.SKILL_READ_BLOCKED_UNDECRYPTABLE
                REQUEST_BODY_TOO_LARGE_AFTER_DECODING -> Value.REQUEST_BODY_TOO_LARGE_AFTER_DECODING
                CONTRACT_SPEND_LIMIT_REACHED -> Value.CONTRACT_SPEND_LIMIT_REACHED
                ENFORCED_SPEND_LIMIT_REACHED -> Value.ENFORCED_SPEND_LIMIT_REACHED
                RAMP_LIMIT_EXCEEDED -> Value.RAMP_LIMIT_EXCEEDED
                SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED ->
                    Value.SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED
                CMEK_KEY_UNREACHABLE -> Value.CMEK_KEY_UNREACHABLE
                STORAGE_NOT_READY -> Value.STORAGE_NOT_READY
                COMPACTION_UNAVAILABLE -> Value.COMPACTION_UNAVAILABLE
                DOCUMENT_TEXT_LIMIT_EXCEEDED -> Value.DOCUMENT_TEXT_LIMIT_EXCEEDED
                WORKSPACE_HUMAN_REVIEW_DISABLED -> Value.WORKSPACE_HUMAN_REVIEW_DISABLED
                STORAGE_QUOTA_EXCEEDED -> Value.STORAGE_QUOTA_EXCEEDED
                FILE_NOT_DOWNLOADABLE -> Value.FILE_NOT_DOWNLOADABLE
                FILE_EXPIRED -> Value.FILE_EXPIRED
                CMEK_CONTEXT_UNAVAILABLE -> Value.CMEK_CONTEXT_UNAVAILABLE
                ORG_API_KEY_LIMIT_EXCEEDED -> Value.ORG_API_KEY_LIMIT_EXCEEDED
                WORKSPACE_API_KEY_LIMIT_EXCEEDED -> Value.WORKSPACE_API_KEY_LIMIT_EXCEEDED
                API_KEY_REQUESTER_UNCONFIRMED -> Value.API_KEY_REQUESTER_UNCONFIRMED
                SANDBOX_EGRESS_RESTRICTED -> Value.SANDBOX_EGRESS_RESTRICTED
                USER_PROFILE_NOT_FOUND -> Value.USER_PROFILE_NOT_FOUND
                EXTERNAL_KEY_IN_WORKSPACE_POLICY -> Value.EXTERNAL_KEY_IN_WORKSPACE_POLICY
                ALREADY_MEMBER -> Value.ALREADY_MEMBER
                CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS ->
                    Value.CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS
                EMAIL_DOMAIN_NOT_ALLOWED -> Value.EMAIL_DOMAIN_NOT_ALLOWED
                INVITE_ALREADY_EXISTS -> Value.INVITE_ALREADY_EXISTS
                ORG_MEMBER_LIMIT_EXCEEDED -> Value.ORG_MEMBER_LIMIT_EXCEEDED
                RBAC_GROUP_GRANTS_OWNER_ACCESS -> Value.RBAC_GROUP_GRANTS_OWNER_ACCESS
                RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED -> Value.RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED
                CANNOT_REMOVE_LAST_MEMBER -> Value.CANNOT_REMOVE_LAST_MEMBER
                CONCURRENT_MEMBERSHIP_CHANGE -> Value.CONCURRENT_MEMBERSHIP_CHANGE
                EXTERNAL_KEY_VALIDATION_FAILED -> Value.EXTERNAL_KEY_VALIDATION_FAILED
                EXTERNAL_KEY_VALIDATION_TIMED_OUT -> Value.EXTERNAL_KEY_VALIDATION_TIMED_OUT
                KEY_PROFILE_MISMATCH -> Value.KEY_PROFILE_MISMATCH
                WORKSPACE_POLICY_VIOLATION -> Value.WORKSPACE_POLICY_VIOLATION
                EXTERNAL_KEY_CHANGED -> Value.EXTERNAL_KEY_CHANGED
                WORKSPACE_CREATED_INCOMPLETE -> Value.WORKSPACE_CREATED_INCOMPLETE
                BAA_CONFIRMATION_REQUIRED -> Value.BAA_CONFIRMATION_REQUIRED
                STORAGE_PROFILE_MISMATCH -> Value.STORAGE_PROFILE_MISMATCH
                USER_PROFILE_CLEARED -> Value.USER_PROFILE_CLEARED
                CHANGE_OUTCOME_UNKNOWN -> Value.CHANGE_OUTCOME_UNKNOWN
                STORAGE_ATTACHED_DURING_ARCHIVE -> Value.STORAGE_ATTACHED_DURING_ARCHIVE
                WORKSPACE_MEMBER_LIMIT_EXCEEDED -> Value.WORKSPACE_MEMBER_LIMIT_EXCEEDED
                COMPLIANCE_API_IN_USE -> Value.COMPLIANCE_API_IN_USE
                ORGANIZATION_TYPE_NOT_SUPPORTED -> Value.ORGANIZATION_TYPE_NOT_SUPPORTED
                PARENT_ORGANIZATION_REQUIRED -> Value.PARENT_ORGANIZATION_REQUIRED
                RBAC_ROLE_NOT_FOUND -> Value.RBAC_ROLE_NOT_FOUND
                UNSUPPORTED_CHARSET -> Value.UNSUPPORTED_CHARSET
                PLUGIN_NAME_TAKEN -> Value.PLUGIN_NAME_TAKEN
                SKILL_NAME_TAKEN -> Value.SKILL_NAME_TAKEN
                REGISTRATION_PENDING -> Value.REGISTRATION_PENDING
                SCAN_FAILED -> Value.SCAN_FAILED
                SCAN_PENDING -> Value.SCAN_PENDING
                MCP_SERVER_NAME_INVALID -> Value.MCP_SERVER_NAME_INVALID
                RESUMPTION_REQUEST_CHANGED -> Value.RESUMPTION_REQUEST_CHANGED
                RESUMPTION_TOKEN_INVALID -> Value.RESUMPTION_TOKEN_INVALID
                RESUMPTION_TOKEN_REQUIRED -> Value.RESUMPTION_TOKEN_REQUIRED
                RESUMPTION_TOKEN_UNUSABLE -> Value.RESUMPTION_TOKEN_UNUSABLE
                ORGANIZATION_MCP_SERVERS_DISABLED -> Value.ORGANIZATION_MCP_SERVERS_DISABLED
                RESUMPTION_TOKEN_CHECK_UNAVAILABLE -> Value.RESUMPTION_TOKEN_CHECK_UNAVAILABLE
                ENVIRONMENT_CREATE_DISABLED -> Value.ENVIRONMENT_CREATE_DISABLED
                ENVIRONMENT_ARCHIVED -> Value.ENVIRONMENT_ARCHIVED
                INVALID_CONFIG_TYPE_CHANGE -> Value.INVALID_CONFIG_TYPE_CHANGE
                ENVIRONMENT_UPDATE_DISABLED -> Value.ENVIRONMENT_UPDATE_DISABLED
                HEARTBEAT_PRECONDITION_FAILED -> Value.HEARTBEAT_PRECONDITION_FAILED
                INVALID_METADATA -> Value.INVALID_METADATA
                AUTHORIZATION_CHECK_UNAVAILABLE -> Value.AUTHORIZATION_CHECK_UNAVAILABLE
                ELIGIBILITY_LIST_NOT_FOUND -> Value.ELIGIBILITY_LIST_NOT_FOUND
                ELIGIBILITY_LIST_FILE_RETIRED -> Value.ELIGIBILITY_LIST_FILE_RETIRED
                GRANT_REQUIRED -> Value.GRANT_REQUIRED
                ORGANIZATION_NOT_ELIGIBLE -> Value.ORGANIZATION_NOT_ELIGIBLE
                PROVIDER_NOT_ALLOWED -> Value.PROVIDER_NOT_ALLOWED
                UNSUPPORTED_REGION -> Value.UNSUPPORTED_REGION
                STORAGE_ALREADY_REGISTERED -> Value.STORAGE_ALREADY_REGISTERED
                INVALID_STORAGE_ARN -> Value.INVALID_STORAGE_ARN
                EXTERNAL_STORAGE_IN_USE -> Value.EXTERNAL_STORAGE_IN_USE
                EXTERNAL_STORAGE_IN_WORKSPACE_POLICY -> Value.EXTERNAL_STORAGE_IN_WORKSPACE_POLICY
                STORAGE_VERIFICATION_FAILED -> Value.STORAGE_VERIFICATION_FAILED
                EXTERNAL_KEY_NOT_FOUND -> Value.EXTERNAL_KEY_NOT_FOUND
                EXTERNAL_KEY_PROVIDER_MISMATCH -> Value.EXTERNAL_KEY_PROVIDER_MISMATCH
                GCP_PROJECT_NOT_VERIFIED -> Value.GCP_PROJECT_NOT_VERIFIED
                REGION_NOT_SUPPORTED -> Value.REGION_NOT_SUPPORTED
                STORAGE_NOT_APPROVED -> Value.STORAGE_NOT_APPROVED
                GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION ->
                    Value.GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION
                STORAGE_IN_USE -> Value.STORAGE_IN_USE
                CANNOT_SIGN_OUT_PRIMARY_OWNER -> Value.CANNOT_SIGN_OUT_PRIMARY_OWNER
                CANNOT_SIGN_OUT_SELF -> Value.CANNOT_SIGN_OUT_SELF
                ORGANIZATION_NOT_ENROLLED_IN_BETA -> Value.ORGANIZATION_NOT_ENROLLED_IN_BETA
                CANNOT_SIGN_OUT_MANAGED_MEMBER -> Value.CANNOT_SIGN_OUT_MANAGED_MEMBER
                CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN -> Value.CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN
                CANNOT_SIGN_OUT_OWNER -> Value.CANNOT_SIGN_OUT_OWNER
                CANNOT_SIGN_OUT_PRIVILEGED_MEMBER -> Value.CANNOT_SIGN_OUT_PRIVILEGED_MEMBER
                APPROVAL_REQUIRED -> Value.APPROVAL_REQUIRED
                EXTERNAL_STORAGE_NOT_AVAILABLE -> Value.EXTERNAL_STORAGE_NOT_AVAILABLE
                HUMAN_REVIEW_NOT_AVAILABLE -> Value.HUMAN_REVIEW_NOT_AVAILABLE
                HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE -> Value.HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE
                STORAGE_CAPACITY_REACHED -> Value.STORAGE_CAPACITY_REACHED
                STORAGE_NOT_ATTACHABLE -> Value.STORAGE_NOT_ATTACHABLE
                TRANSCRIPTS_STORAGE_REQUIRED -> Value.TRANSCRIPTS_STORAGE_REQUIRED
                STORAGE_ATTACH_LIMIT_REACHED -> Value.STORAGE_ATTACH_LIMIT_REACHED
                STORAGE_PROFILE_STILL_REQUIRED -> Value.STORAGE_PROFILE_STILL_REQUIRED
                STORAGE_CHANGED_CONCURRENTLY -> Value.STORAGE_CHANGED_CONCURRENTLY
                WORKSPACE_CHANGED_CONCURRENTLY -> Value.WORKSPACE_CHANGED_CONCURRENTLY
                IP_NOT_IN_ALLOWED_RANGE -> Value.IP_NOT_IN_ALLOWED_RANGE
                IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE -> Value.IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE
                IP_ALLOWLIST_DUPLICATE_RANGE -> Value.IP_ALLOWLIST_DUPLICATE_RANGE
                IP_ALLOWLIST_RANGE_TOO_BROAD -> Value.IP_ALLOWLIST_RANGE_TOO_BROAD
                IP_ALLOWLIST_TOO_MANY_CHANGES -> Value.IP_ALLOWLIST_TOO_MANY_CHANGES
                IP_ALLOWLIST_TOO_MANY_RANGES -> Value.IP_ALLOWLIST_TOO_MANY_RANGES
                IP_ALLOWLIST_WOULD_LOCK_OUT -> Value.IP_ALLOWLIST_WOULD_LOCK_OUT
                IP_ALLOWLIST_CHANGES_DISABLED -> Value.IP_ALLOWLIST_CHANGES_DISABLED
                IP_ALLOWLIST_BUSY -> Value.IP_ALLOWLIST_BUSY
                IP_ALLOWLIST_VERSION_MISMATCH -> Value.IP_ALLOWLIST_VERSION_MISMATCH
                REPORT_PAGE_TOO_LARGE -> Value.REPORT_PAGE_TOO_LARGE
                TOO_MANY_REPORT_GROUPS -> Value.TOO_MANY_REPORT_GROUPS
                SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED ->
                    Value.SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED
                TOO_MANY_CONNECTORS -> Value.TOO_MANY_CONNECTORS
                TOO_MANY_CONNECTOR_REQUESTS -> Value.TOO_MANY_CONNECTOR_REQUESTS
                CONNECTOR_PREVIOUSLY_REMOVED -> Value.CONNECTOR_PREVIOUSLY_REMOVED
                CONNECTOR_REQUEST_DENIED -> Value.CONNECTOR_REQUEST_DENIED
                CONNECTOR_REQUIRES_SETUP -> Value.CONNECTOR_REQUIRES_SETUP
                CONNECTOR_UNAVAILABLE -> Value.CONNECTOR_UNAVAILABLE
                LEGAL_ATTESTATION_REQUIRED -> Value.LEGAL_ATTESTATION_REQUIRED
                BLOCK_NOT_REMOVED -> Value.BLOCK_NOT_REMOVED
                CONNECTOR_REQUEST_APPROVED -> Value.CONNECTOR_REQUEST_APPROVED
                BLOCK_NOT_RECORDED -> Value.BLOCK_NOT_RECORDED
                TAG_KEY_NOT_LIST -> Value.TAG_KEY_NOT_LIST
                INVALID_TAG_VALUE -> Value.INVALID_TAG_VALUE
                TAG_KEY_ARCHIVED -> Value.TAG_KEY_ARCHIVED
                TOO_MANY_LISTED_TAG_VALUES -> Value.TOO_MANY_LISTED_TAG_VALUES
                TAG_VALUE_ARCHIVED -> Value.TAG_VALUE_ARCHIVED
                TAG_VALUE_NOT_ON_LIST -> Value.TAG_VALUE_NOT_ON_LIST
                TOO_MANY_UNLISTED_TAG_VALUES -> Value.TOO_MANY_UNLISTED_TAG_VALUES
                UNKNOWN_TAG_KEY -> Value.UNKNOWN_TAG_KEY
                REQUEST_BODY_TIMEOUT -> Value.REQUEST_BODY_TIMEOUT
                SETTINGS_DOCUMENT_LIMIT_EXCEEDED -> Value.SETTINGS_DOCUMENT_LIMIT_EXCEEDED
                SETTINGS_HISTORY_LIMIT_EXCEEDED -> Value.SETTINGS_HISTORY_LIMIT_EXCEEDED
                CMEK_FEATURE_UNSUPPORTED -> Value.CMEK_FEATURE_UNSUPPORTED
                RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND -> Value.RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND
                RBAC_GROUP_ORDER_LIMIT_EXCEEDED -> Value.RBAC_GROUP_ORDER_LIMIT_EXCEEDED
                RBAC_GROUP_NOT_FOUND -> Value.RBAC_GROUP_NOT_FOUND
                SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED -> Value.SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED
                API_KEY_SCOPE_MISSING -> Value.API_KEY_SCOPE_MISSING
                CLAUDE_TAG_WRITES_NOT_ENABLED -> Value.CLAUDE_TAG_WRITES_NOT_ENABLED
                COMPLIANCE_CONFIGURATION_RESTRICTED -> Value.COMPLIANCE_CONFIGURATION_RESTRICTED
                ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED ->
                    Value.ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED
                ENVIRONMENT_NOT_FOUND -> Value.ENVIRONMENT_NOT_FOUND
                SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND ->
                    Value.SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND
                SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT ->
                    Value.SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT
                BUNDLE_LIMIT_EXCEEDED -> Value.BUNDLE_LIMIT_EXCEEDED
                CMEK_NOT_RULED_OUT -> Value.CMEK_NOT_RULED_OUT
                CMEK_OPERATION_UNSUPPORTED -> Value.CMEK_OPERATION_UNSUPPORTED
                REMOTE_SESSIONS_NOT_ENABLED -> Value.REMOTE_SESSIONS_NOT_ENABLED
                BUNDLE_ATTACHMENT_NOT_SUPPORTED -> Value.BUNDLE_ATTACHMENT_NOT_SUPPORTED
                BUNDLE_ON_CALL -> Value.BUNDLE_ON_CALL
                PLUGIN_LIMIT_EXCEEDED -> Value.PLUGIN_LIMIT_EXCEEDED
                PLUGIN_NOT_AVAILABLE -> Value.PLUGIN_NOT_AVAILABLE
                REPOSITORY_LIMIT_EXCEEDED -> Value.REPOSITORY_LIMIT_EXCEEDED
                REPOSITORY_NOT_AVAILABLE -> Value.REPOSITORY_NOT_AVAILABLE
                REPOSITORY_READ_ONLY -> Value.REPOSITORY_READ_ONLY
                REPOSITORY_RENAMED -> Value.REPOSITORY_RENAMED
                REPOSITORY_WRITABLE -> Value.REPOSITORY_WRITABLE
                CREDENTIAL_AUTH_REQUIRED -> Value.CREDENTIAL_AUTH_REQUIRED
                CREDENTIAL_HOST_NOT_ALLOWED -> Value.CREDENTIAL_HOST_NOT_ALLOWED
                CREDENTIAL_HOST_RESTRICTED -> Value.CREDENTIAL_HOST_RESTRICTED
                CREDENTIAL_LIMIT_EXCEEDED -> Value.CREDENTIAL_LIMIT_EXCEEDED
                CREDENTIAL_ALREADY_EXISTS -> Value.CREDENTIAL_ALREADY_EXISTS
                CREDENTIAL_HOST_IN_USE -> Value.CREDENTIAL_HOST_IN_USE
                CREDENTIAL_READ_ONLY -> Value.CREDENTIAL_READ_ONLY
                CLAUDE_TAG_CREDENTIALS_NOT_ENABLED -> Value.CLAUDE_TAG_CREDENTIALS_NOT_ENABLED
                DOMAIN_LIMIT_EXCEEDED -> Value.DOMAIN_LIMIT_EXCEEDED
                DOMAIN_ALREADY_EXISTS -> Value.DOMAIN_ALREADY_EXISTS
                DOMAIN_READ_ONLY -> Value.DOMAIN_READ_ONLY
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
                AVAILABLE_TOOLS_LIMIT_EXCEEDED -> Known.AVAILABLE_TOOLS_LIMIT_EXCEEDED
                CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER -> Known.CLAUDE_CODE_KEY_CREATOR_NOT_MEMBER
                CLAUDE_CODE_VERSION_TOO_OLD -> Known.CLAUDE_CODE_VERSION_TOO_OLD
                CMEK_KEY_DISABLED -> Known.CMEK_KEY_DISABLED
                CMEK_KEY_NETWORK_BLOCKED -> Known.CMEK_KEY_NETWORK_BLOCKED
                CMEK_NOT_APPROVED -> Known.CMEK_NOT_APPROVED
                COMPACTION_BLOCK_AMBIGUOUS -> Known.COMPACTION_BLOCK_AMBIGUOUS
                COMPACTION_BLOCK_MISPLACED -> Known.COMPACTION_BLOCK_MISPLACED
                COMPACTION_CONTENT_MISMATCH -> Known.COMPACTION_CONTENT_MISMATCH
                COMPACTION_INCOMPLETE_TURN -> Known.COMPACTION_INCOMPLETE_TURN
                COMPACTION_NOTHING_TO_SUMMARIZE -> Known.COMPACTION_NOTHING_TO_SUMMARIZE
                COMPACTION_SIGNATURE_INVALID -> Known.COMPACTION_SIGNATURE_INVALID
                COMPACTION_TOO_MANY_TOOL_REFERENCES -> Known.COMPACTION_TOO_MANY_TOOL_REFERENCES
                COMPACTION_TOOL_CHANGES_MISMATCH -> Known.COMPACTION_TOOL_CHANGES_MISMATCH
                IMAGE_DIMENSIONS_TOO_LARGE -> Known.IMAGE_DIMENSIONS_TOO_LARGE
                INFERENCE_GEO_REQUIRED -> Known.INFERENCE_GEO_REQUIRED
                MEDIA_DOWNLOAD_FAILED -> Known.MEDIA_DOWNLOAD_FAILED
                MEDIA_PROCESSING_FAILED -> Known.MEDIA_PROCESSING_FAILED
                ORGANIZATION_ON_HOLD -> Known.ORGANIZATION_ON_HOLD
                ORGANIZATION_URL_FETCH_DISABLED -> Known.ORGANIZATION_URL_FETCH_DISABLED
                REQUEST_BODY_ENCODING_INVALID -> Known.REQUEST_BODY_ENCODING_INVALID
                REQUEST_BODY_ENCODING_UNSUPPORTED -> Known.REQUEST_BODY_ENCODING_UNSUPPORTED
                REQUEST_JSON_VALUES_LIMIT_EXCEEDED -> Known.REQUEST_JSON_VALUES_LIMIT_EXCEEDED
                THREAD_ALREADY_CONTINUED -> Known.THREAD_ALREADY_CONTINUED
                THREAD_CONTINUE_IN_FLIGHT -> Known.THREAD_CONTINUE_IN_FLIGHT
                THREAD_FINGERPRINT_MISMATCH -> Known.THREAD_FINGERPRINT_MISMATCH
                THREAD_UNSUPPORTED_REQUEST -> Known.THREAD_UNSUPPORTED_REQUEST
                TOOL_NAME_CONFLICT -> Known.TOOL_NAME_CONFLICT
                TOOL_REFERENCE_UNRESOLVED -> Known.TOOL_REFERENCE_UNRESOLVED
                USER_PROFILE_REQUIRED -> Known.USER_PROFILE_REQUIRED
                LINKED_ORGANIZATION_BILLING_UNAVAILABLE ->
                    Known.LINKED_ORGANIZATION_BILLING_UNAVAILABLE
                LINKED_ORGANIZATION_SPEND_LIMIT_REACHED ->
                    Known.LINKED_ORGANIZATION_SPEND_LIMIT_REACHED
                LINKED_BILLING_REQUIRED -> Known.LINKED_BILLING_REQUIRED
                ORGANIZATION_MEDIA_URLS_DISABLED -> Known.ORGANIZATION_MEDIA_URLS_DISABLED
                USER_PROFILE_BILLING_NOT_AUTHORIZED -> Known.USER_PROFILE_BILLING_NOT_AUTHORIZED
                USER_PROFILE_NOT_BILLABLE -> Known.USER_PROFILE_NOT_BILLABLE
                THREAD_NOT_FOUND -> Known.THREAD_NOT_FOUND
                SKILL_READ_BLOCKED_UNDECRYPTABLE -> Known.SKILL_READ_BLOCKED_UNDECRYPTABLE
                REQUEST_BODY_TOO_LARGE_AFTER_DECODING -> Known.REQUEST_BODY_TOO_LARGE_AFTER_DECODING
                CONTRACT_SPEND_LIMIT_REACHED -> Known.CONTRACT_SPEND_LIMIT_REACHED
                ENFORCED_SPEND_LIMIT_REACHED -> Known.ENFORCED_SPEND_LIMIT_REACHED
                RAMP_LIMIT_EXCEEDED -> Known.RAMP_LIMIT_EXCEEDED
                SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED ->
                    Known.SCHEMA_COMPILATION_RATE_LIMIT_EXCEEDED
                CMEK_KEY_UNREACHABLE -> Known.CMEK_KEY_UNREACHABLE
                STORAGE_NOT_READY -> Known.STORAGE_NOT_READY
                COMPACTION_UNAVAILABLE -> Known.COMPACTION_UNAVAILABLE
                DOCUMENT_TEXT_LIMIT_EXCEEDED -> Known.DOCUMENT_TEXT_LIMIT_EXCEEDED
                WORKSPACE_HUMAN_REVIEW_DISABLED -> Known.WORKSPACE_HUMAN_REVIEW_DISABLED
                STORAGE_QUOTA_EXCEEDED -> Known.STORAGE_QUOTA_EXCEEDED
                FILE_NOT_DOWNLOADABLE -> Known.FILE_NOT_DOWNLOADABLE
                FILE_EXPIRED -> Known.FILE_EXPIRED
                CMEK_CONTEXT_UNAVAILABLE -> Known.CMEK_CONTEXT_UNAVAILABLE
                ORG_API_KEY_LIMIT_EXCEEDED -> Known.ORG_API_KEY_LIMIT_EXCEEDED
                WORKSPACE_API_KEY_LIMIT_EXCEEDED -> Known.WORKSPACE_API_KEY_LIMIT_EXCEEDED
                API_KEY_REQUESTER_UNCONFIRMED -> Known.API_KEY_REQUESTER_UNCONFIRMED
                SANDBOX_EGRESS_RESTRICTED -> Known.SANDBOX_EGRESS_RESTRICTED
                USER_PROFILE_NOT_FOUND -> Known.USER_PROFILE_NOT_FOUND
                EXTERNAL_KEY_IN_WORKSPACE_POLICY -> Known.EXTERNAL_KEY_IN_WORKSPACE_POLICY
                ALREADY_MEMBER -> Known.ALREADY_MEMBER
                CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS ->
                    Known.CANNOT_INVITE_EMAILS_WITH_UNVERIFIED_DOMAINS
                EMAIL_DOMAIN_NOT_ALLOWED -> Known.EMAIL_DOMAIN_NOT_ALLOWED
                INVITE_ALREADY_EXISTS -> Known.INVITE_ALREADY_EXISTS
                ORG_MEMBER_LIMIT_EXCEEDED -> Known.ORG_MEMBER_LIMIT_EXCEEDED
                RBAC_GROUP_GRANTS_OWNER_ACCESS -> Known.RBAC_GROUP_GRANTS_OWNER_ACCESS
                RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED -> Known.RBAC_GROUP_OWNER_ACCESS_UNCONFIRMED
                CANNOT_REMOVE_LAST_MEMBER -> Known.CANNOT_REMOVE_LAST_MEMBER
                CONCURRENT_MEMBERSHIP_CHANGE -> Known.CONCURRENT_MEMBERSHIP_CHANGE
                EXTERNAL_KEY_VALIDATION_FAILED -> Known.EXTERNAL_KEY_VALIDATION_FAILED
                EXTERNAL_KEY_VALIDATION_TIMED_OUT -> Known.EXTERNAL_KEY_VALIDATION_TIMED_OUT
                KEY_PROFILE_MISMATCH -> Known.KEY_PROFILE_MISMATCH
                WORKSPACE_POLICY_VIOLATION -> Known.WORKSPACE_POLICY_VIOLATION
                EXTERNAL_KEY_CHANGED -> Known.EXTERNAL_KEY_CHANGED
                WORKSPACE_CREATED_INCOMPLETE -> Known.WORKSPACE_CREATED_INCOMPLETE
                BAA_CONFIRMATION_REQUIRED -> Known.BAA_CONFIRMATION_REQUIRED
                STORAGE_PROFILE_MISMATCH -> Known.STORAGE_PROFILE_MISMATCH
                USER_PROFILE_CLEARED -> Known.USER_PROFILE_CLEARED
                CHANGE_OUTCOME_UNKNOWN -> Known.CHANGE_OUTCOME_UNKNOWN
                STORAGE_ATTACHED_DURING_ARCHIVE -> Known.STORAGE_ATTACHED_DURING_ARCHIVE
                WORKSPACE_MEMBER_LIMIT_EXCEEDED -> Known.WORKSPACE_MEMBER_LIMIT_EXCEEDED
                COMPLIANCE_API_IN_USE -> Known.COMPLIANCE_API_IN_USE
                ORGANIZATION_TYPE_NOT_SUPPORTED -> Known.ORGANIZATION_TYPE_NOT_SUPPORTED
                PARENT_ORGANIZATION_REQUIRED -> Known.PARENT_ORGANIZATION_REQUIRED
                RBAC_ROLE_NOT_FOUND -> Known.RBAC_ROLE_NOT_FOUND
                UNSUPPORTED_CHARSET -> Known.UNSUPPORTED_CHARSET
                PLUGIN_NAME_TAKEN -> Known.PLUGIN_NAME_TAKEN
                SKILL_NAME_TAKEN -> Known.SKILL_NAME_TAKEN
                REGISTRATION_PENDING -> Known.REGISTRATION_PENDING
                SCAN_FAILED -> Known.SCAN_FAILED
                SCAN_PENDING -> Known.SCAN_PENDING
                MCP_SERVER_NAME_INVALID -> Known.MCP_SERVER_NAME_INVALID
                RESUMPTION_REQUEST_CHANGED -> Known.RESUMPTION_REQUEST_CHANGED
                RESUMPTION_TOKEN_INVALID -> Known.RESUMPTION_TOKEN_INVALID
                RESUMPTION_TOKEN_REQUIRED -> Known.RESUMPTION_TOKEN_REQUIRED
                RESUMPTION_TOKEN_UNUSABLE -> Known.RESUMPTION_TOKEN_UNUSABLE
                ORGANIZATION_MCP_SERVERS_DISABLED -> Known.ORGANIZATION_MCP_SERVERS_DISABLED
                RESUMPTION_TOKEN_CHECK_UNAVAILABLE -> Known.RESUMPTION_TOKEN_CHECK_UNAVAILABLE
                ENVIRONMENT_CREATE_DISABLED -> Known.ENVIRONMENT_CREATE_DISABLED
                ENVIRONMENT_ARCHIVED -> Known.ENVIRONMENT_ARCHIVED
                INVALID_CONFIG_TYPE_CHANGE -> Known.INVALID_CONFIG_TYPE_CHANGE
                ENVIRONMENT_UPDATE_DISABLED -> Known.ENVIRONMENT_UPDATE_DISABLED
                HEARTBEAT_PRECONDITION_FAILED -> Known.HEARTBEAT_PRECONDITION_FAILED
                INVALID_METADATA -> Known.INVALID_METADATA
                AUTHORIZATION_CHECK_UNAVAILABLE -> Known.AUTHORIZATION_CHECK_UNAVAILABLE
                ELIGIBILITY_LIST_NOT_FOUND -> Known.ELIGIBILITY_LIST_NOT_FOUND
                ELIGIBILITY_LIST_FILE_RETIRED -> Known.ELIGIBILITY_LIST_FILE_RETIRED
                GRANT_REQUIRED -> Known.GRANT_REQUIRED
                ORGANIZATION_NOT_ELIGIBLE -> Known.ORGANIZATION_NOT_ELIGIBLE
                PROVIDER_NOT_ALLOWED -> Known.PROVIDER_NOT_ALLOWED
                UNSUPPORTED_REGION -> Known.UNSUPPORTED_REGION
                STORAGE_ALREADY_REGISTERED -> Known.STORAGE_ALREADY_REGISTERED
                INVALID_STORAGE_ARN -> Known.INVALID_STORAGE_ARN
                EXTERNAL_STORAGE_IN_USE -> Known.EXTERNAL_STORAGE_IN_USE
                EXTERNAL_STORAGE_IN_WORKSPACE_POLICY -> Known.EXTERNAL_STORAGE_IN_WORKSPACE_POLICY
                STORAGE_VERIFICATION_FAILED -> Known.STORAGE_VERIFICATION_FAILED
                EXTERNAL_KEY_NOT_FOUND -> Known.EXTERNAL_KEY_NOT_FOUND
                EXTERNAL_KEY_PROVIDER_MISMATCH -> Known.EXTERNAL_KEY_PROVIDER_MISMATCH
                GCP_PROJECT_NOT_VERIFIED -> Known.GCP_PROJECT_NOT_VERIFIED
                REGION_NOT_SUPPORTED -> Known.REGION_NOT_SUPPORTED
                STORAGE_NOT_APPROVED -> Known.STORAGE_NOT_APPROVED
                GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION ->
                    Known.GCP_PROJECT_CONTROLLED_BY_ANOTHER_ORGANIZATION
                STORAGE_IN_USE -> Known.STORAGE_IN_USE
                CANNOT_SIGN_OUT_PRIMARY_OWNER -> Known.CANNOT_SIGN_OUT_PRIMARY_OWNER
                CANNOT_SIGN_OUT_SELF -> Known.CANNOT_SIGN_OUT_SELF
                ORGANIZATION_NOT_ENROLLED_IN_BETA -> Known.ORGANIZATION_NOT_ENROLLED_IN_BETA
                CANNOT_SIGN_OUT_MANAGED_MEMBER -> Known.CANNOT_SIGN_OUT_MANAGED_MEMBER
                CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN -> Known.CANNOT_SIGN_OUT_MEMBERSHIP_ADMIN
                CANNOT_SIGN_OUT_OWNER -> Known.CANNOT_SIGN_OUT_OWNER
                CANNOT_SIGN_OUT_PRIVILEGED_MEMBER -> Known.CANNOT_SIGN_OUT_PRIVILEGED_MEMBER
                APPROVAL_REQUIRED -> Known.APPROVAL_REQUIRED
                EXTERNAL_STORAGE_NOT_AVAILABLE -> Known.EXTERNAL_STORAGE_NOT_AVAILABLE
                HUMAN_REVIEW_NOT_AVAILABLE -> Known.HUMAN_REVIEW_NOT_AVAILABLE
                HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE -> Known.HUMAN_REVIEW_ON_WITH_EXTERNAL_STORAGE
                STORAGE_CAPACITY_REACHED -> Known.STORAGE_CAPACITY_REACHED
                STORAGE_NOT_ATTACHABLE -> Known.STORAGE_NOT_ATTACHABLE
                TRANSCRIPTS_STORAGE_REQUIRED -> Known.TRANSCRIPTS_STORAGE_REQUIRED
                STORAGE_ATTACH_LIMIT_REACHED -> Known.STORAGE_ATTACH_LIMIT_REACHED
                STORAGE_PROFILE_STILL_REQUIRED -> Known.STORAGE_PROFILE_STILL_REQUIRED
                STORAGE_CHANGED_CONCURRENTLY -> Known.STORAGE_CHANGED_CONCURRENTLY
                WORKSPACE_CHANGED_CONCURRENTLY -> Known.WORKSPACE_CHANGED_CONCURRENTLY
                IP_NOT_IN_ALLOWED_RANGE -> Known.IP_NOT_IN_ALLOWED_RANGE
                IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE -> Known.IP_ALLOWLIST_CANNOT_REMOVE_LAST_RANGE
                IP_ALLOWLIST_DUPLICATE_RANGE -> Known.IP_ALLOWLIST_DUPLICATE_RANGE
                IP_ALLOWLIST_RANGE_TOO_BROAD -> Known.IP_ALLOWLIST_RANGE_TOO_BROAD
                IP_ALLOWLIST_TOO_MANY_CHANGES -> Known.IP_ALLOWLIST_TOO_MANY_CHANGES
                IP_ALLOWLIST_TOO_MANY_RANGES -> Known.IP_ALLOWLIST_TOO_MANY_RANGES
                IP_ALLOWLIST_WOULD_LOCK_OUT -> Known.IP_ALLOWLIST_WOULD_LOCK_OUT
                IP_ALLOWLIST_CHANGES_DISABLED -> Known.IP_ALLOWLIST_CHANGES_DISABLED
                IP_ALLOWLIST_BUSY -> Known.IP_ALLOWLIST_BUSY
                IP_ALLOWLIST_VERSION_MISMATCH -> Known.IP_ALLOWLIST_VERSION_MISMATCH
                REPORT_PAGE_TOO_LARGE -> Known.REPORT_PAGE_TOO_LARGE
                TOO_MANY_REPORT_GROUPS -> Known.TOO_MANY_REPORT_GROUPS
                SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED ->
                    Known.SPEND_LIMITS_ADMIN_API_WRITES_NOT_ENABLED
                TOO_MANY_CONNECTORS -> Known.TOO_MANY_CONNECTORS
                TOO_MANY_CONNECTOR_REQUESTS -> Known.TOO_MANY_CONNECTOR_REQUESTS
                CONNECTOR_PREVIOUSLY_REMOVED -> Known.CONNECTOR_PREVIOUSLY_REMOVED
                CONNECTOR_REQUEST_DENIED -> Known.CONNECTOR_REQUEST_DENIED
                CONNECTOR_REQUIRES_SETUP -> Known.CONNECTOR_REQUIRES_SETUP
                CONNECTOR_UNAVAILABLE -> Known.CONNECTOR_UNAVAILABLE
                LEGAL_ATTESTATION_REQUIRED -> Known.LEGAL_ATTESTATION_REQUIRED
                BLOCK_NOT_REMOVED -> Known.BLOCK_NOT_REMOVED
                CONNECTOR_REQUEST_APPROVED -> Known.CONNECTOR_REQUEST_APPROVED
                BLOCK_NOT_RECORDED -> Known.BLOCK_NOT_RECORDED
                TAG_KEY_NOT_LIST -> Known.TAG_KEY_NOT_LIST
                INVALID_TAG_VALUE -> Known.INVALID_TAG_VALUE
                TAG_KEY_ARCHIVED -> Known.TAG_KEY_ARCHIVED
                TOO_MANY_LISTED_TAG_VALUES -> Known.TOO_MANY_LISTED_TAG_VALUES
                TAG_VALUE_ARCHIVED -> Known.TAG_VALUE_ARCHIVED
                TAG_VALUE_NOT_ON_LIST -> Known.TAG_VALUE_NOT_ON_LIST
                TOO_MANY_UNLISTED_TAG_VALUES -> Known.TOO_MANY_UNLISTED_TAG_VALUES
                UNKNOWN_TAG_KEY -> Known.UNKNOWN_TAG_KEY
                REQUEST_BODY_TIMEOUT -> Known.REQUEST_BODY_TIMEOUT
                SETTINGS_DOCUMENT_LIMIT_EXCEEDED -> Known.SETTINGS_DOCUMENT_LIMIT_EXCEEDED
                SETTINGS_HISTORY_LIMIT_EXCEEDED -> Known.SETTINGS_HISTORY_LIMIT_EXCEEDED
                CMEK_FEATURE_UNSUPPORTED -> Known.CMEK_FEATURE_UNSUPPORTED
                RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND -> Known.RBAC_GROUP_MANAGED_SETTINGS_NOT_FOUND
                RBAC_GROUP_ORDER_LIMIT_EXCEEDED -> Known.RBAC_GROUP_ORDER_LIMIT_EXCEEDED
                RBAC_GROUP_NOT_FOUND -> Known.RBAC_GROUP_NOT_FOUND
                SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED -> Known.SLACK_CHANNEL_SET_UP_SETTINGS_REFUSED
                API_KEY_SCOPE_MISSING -> Known.API_KEY_SCOPE_MISSING
                CLAUDE_TAG_WRITES_NOT_ENABLED -> Known.CLAUDE_TAG_WRITES_NOT_ENABLED
                COMPLIANCE_CONFIGURATION_RESTRICTED -> Known.COMPLIANCE_CONFIGURATION_RESTRICTED
                ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED ->
                    Known.ORGANIZATION_LEVEL_SCOPED_API_KEY_REQUIRED
                ENVIRONMENT_NOT_FOUND -> Known.ENVIRONMENT_NOT_FOUND
                SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND ->
                    Known.SLACK_CHANNEL_SET_UP_ENVIRONMENT_NOT_FOUND
                SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT ->
                    Known.SLACK_CHANNEL_SET_UP_SETTINGS_CONFLICT
                BUNDLE_LIMIT_EXCEEDED -> Known.BUNDLE_LIMIT_EXCEEDED
                CMEK_NOT_RULED_OUT -> Known.CMEK_NOT_RULED_OUT
                CMEK_OPERATION_UNSUPPORTED -> Known.CMEK_OPERATION_UNSUPPORTED
                REMOTE_SESSIONS_NOT_ENABLED -> Known.REMOTE_SESSIONS_NOT_ENABLED
                BUNDLE_ATTACHMENT_NOT_SUPPORTED -> Known.BUNDLE_ATTACHMENT_NOT_SUPPORTED
                BUNDLE_ON_CALL -> Known.BUNDLE_ON_CALL
                PLUGIN_LIMIT_EXCEEDED -> Known.PLUGIN_LIMIT_EXCEEDED
                PLUGIN_NOT_AVAILABLE -> Known.PLUGIN_NOT_AVAILABLE
                REPOSITORY_LIMIT_EXCEEDED -> Known.REPOSITORY_LIMIT_EXCEEDED
                REPOSITORY_NOT_AVAILABLE -> Known.REPOSITORY_NOT_AVAILABLE
                REPOSITORY_READ_ONLY -> Known.REPOSITORY_READ_ONLY
                REPOSITORY_RENAMED -> Known.REPOSITORY_RENAMED
                REPOSITORY_WRITABLE -> Known.REPOSITORY_WRITABLE
                CREDENTIAL_AUTH_REQUIRED -> Known.CREDENTIAL_AUTH_REQUIRED
                CREDENTIAL_HOST_NOT_ALLOWED -> Known.CREDENTIAL_HOST_NOT_ALLOWED
                CREDENTIAL_HOST_RESTRICTED -> Known.CREDENTIAL_HOST_RESTRICTED
                CREDENTIAL_LIMIT_EXCEEDED -> Known.CREDENTIAL_LIMIT_EXCEEDED
                CREDENTIAL_ALREADY_EXISTS -> Known.CREDENTIAL_ALREADY_EXISTS
                CREDENTIAL_HOST_IN_USE -> Known.CREDENTIAL_HOST_IN_USE
                CREDENTIAL_READ_ONLY -> Known.CREDENTIAL_READ_ONLY
                CLAUDE_TAG_CREDENTIALS_NOT_ENABLED -> Known.CLAUDE_TAG_CREDENTIALS_NOT_ENABLED
                DOMAIN_LIMIT_EXCEEDED -> Known.DOMAIN_LIMIT_EXCEEDED
                DOMAIN_ALREADY_EXISTS -> Known.DOMAIN_ALREADY_EXISTS
                DOMAIN_READ_ONLY -> Known.DOMAIN_READ_ONLY
                else -> throw AnthropicInvalidDataException("Unknown ErrorCode: $value")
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
        fun validate(): ErrorCode = apply {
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

            return other is ErrorCode && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }
}

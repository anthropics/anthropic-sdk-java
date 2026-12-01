@file:JvmName("ErrorHandler")

package com.anthropic.core.handlers

import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonString
import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.valueAt
import com.anthropic.errors.AnthropicServiceException
import com.anthropic.errors.BadRequestException
import com.anthropic.errors.ClientClosedRequestException
import com.anthropic.errors.ConflictException
import com.anthropic.errors.ContentTooLargeException
import com.anthropic.errors.GatewayTimeoutException
import com.anthropic.errors.InternalServerException
import com.anthropic.errors.NotFoundException
import com.anthropic.errors.NotImplementedException
import com.anthropic.errors.OverloadedException
import com.anthropic.errors.PaymentRequiredException
import com.anthropic.errors.PermissionDeniedException
import com.anthropic.errors.PreconditionFailedException
import com.anthropic.errors.RateLimitException
import com.anthropic.errors.RequestHeaderFieldsTooLargeException
import com.anthropic.errors.RequestTimeoutException
import com.anthropic.errors.ServiceUnavailableException
import com.anthropic.errors.UnauthorizedException
import com.anthropic.errors.UnexpectedStatusCodeException
import com.anthropic.errors.UnprocessableEntityException
import com.anthropic.models.ClaudeCodeKeyCreatorNotMemberException
import com.anthropic.models.ClaudeCodeVersionTooOldException
import com.anthropic.models.CmekContextUnavailableException
import com.anthropic.models.CmekKeyDisabledException
import com.anthropic.models.CmekKeyNetworkBlockedException
import com.anthropic.models.CmekKeyUnreachableException
import com.anthropic.models.ContractSpendLimitReachedException
import com.anthropic.models.EnforcedSpendLimitReachedException
import com.anthropic.models.LinkedOrganizationBillingUnavailableException
import com.anthropic.models.LinkedOrganizationSpendLimitReachedException
import com.anthropic.models.OrganizationOnHoldException
import com.anthropic.models.OrganizationTypeNotSupportedException
import com.anthropic.models.ParentOrganizationRequiredException
import com.anthropic.models.RampLimitExceededException
import com.anthropic.models.RequestBodyEncodingInvalidException
import com.anthropic.models.RequestBodyEncodingUnsupportedException
import com.anthropic.models.RequestBodyTooLargeAfterDecodingException
import com.anthropic.models.SandboxEgressRestrictedException
import com.anthropic.models.StorageNotReadyException
import com.anthropic.models.WorkspaceHumanReviewDisabledException
import com.anthropic.models.beta.BetaCmekNotApprovedException
import com.anthropic.models.beta.BetaExternalKeyNotFoundException
import com.anthropic.models.beta.BetaExternalKeyProviderMismatchException
import com.anthropic.models.beta.BetaGcpProjectControlledByAnotherOrganizationException
import com.anthropic.models.beta.BetaGcpProjectNotVerifiedException
import com.anthropic.models.beta.BetaOrganizationNotEnrolledInBetaException
import com.anthropic.models.beta.BetaRegionNotSupportedException
import com.anthropic.models.beta.BetaRequestBodyTimeoutException
import com.anthropic.models.beta.BetaStorageInUseException
import com.anthropic.models.beta.BetaStorageNotApprovedException
import com.anthropic.models.beta.BetaUnsupportedCharsetException
import com.anthropic.models.beta.environments.BetaEnvironmentArchivedException
import com.anthropic.models.beta.environments.BetaEnvironmentCreateDisabledException
import com.anthropic.models.beta.environments.BetaEnvironmentNotFoundException
import com.anthropic.models.beta.environments.BetaEnvironmentUpdateDisabledException
import com.anthropic.models.beta.environments.BetaInvalidConfigTypeChangeException
import com.anthropic.models.beta.environments.BetaInvalidMetadataException
import com.anthropic.models.beta.environments.work.BetaHeartbeatPreconditionFailedException
import com.anthropic.models.beta.organization.BetaApprovalRequiredException
import com.anthropic.models.beta.organization.BetaAuthorizationCheckUnavailableException
import com.anthropic.models.beta.organization.BetaHumanReviewNotAvailableException
import com.anthropic.models.beta.organization.BetaOrganizationNotEligibleException
import com.anthropic.models.beta.organization.BetaReportPageTooLargeException
import com.anthropic.models.beta.organization.BetaTooManyReportGroupsException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaCmekFeatureUnsupportedException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaRbacGroupManagedSettingsNotFoundException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaRbacGroupOrderLimitExceededException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaSettingsDocumentLimitExceededException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaSettingsHistoryLimitExceededException
import com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
import com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
import com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
import com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
import com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpEnvironmentNotFoundException
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsConflictException
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsRefusedException
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageInUseException
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageInWorkspacePolicyException
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageNotAvailableException
import com.anthropic.models.beta.organization.externalstorage.BetaGrantRequiredException
import com.anthropic.models.beta.organization.externalstorage.BetaInvalidStorageArnException
import com.anthropic.models.beta.organization.externalstorage.BetaProviderNotAllowedException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageAlreadyRegisteredException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageAttachLimitReachedException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageChangedConcurrentlyException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageNotAttachableException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageProfileStillRequiredException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageVerificationFailedException
import com.anthropic.models.beta.organization.externalstorage.BetaUnsupportedRegionException
import com.anthropic.models.beta.organization.plugins.BetaPluginNameTakenException
import com.anthropic.models.beta.organization.plugins.BetaRegistrationPendingException
import com.anthropic.models.beta.organization.plugins.BetaScanFailedException
import com.anthropic.models.beta.organization.plugins.BetaScanPendingException
import com.anthropic.models.beta.organization.plugins.BetaSkillNameTakenException
import com.anthropic.models.beta.organization.rbacgroups.BetaRbacGroupNotFoundException
import com.anthropic.models.beta.organization.spendlimits.BetaSpendLimitsAdminApiWritesNotEnabledException
import com.anthropic.models.beta.organization.users.BetaCannotSignOutManagedMemberException
import com.anthropic.models.beta.organization.users.BetaCannotSignOutMembershipAdminException
import com.anthropic.models.beta.organization.users.BetaCannotSignOutOwnerException
import com.anthropic.models.beta.organization.users.BetaCannotSignOutPrimaryOwnerException
import com.anthropic.models.beta.organization.users.BetaCannotSignOutPrivilegedMemberException
import com.anthropic.models.beta.organization.users.BetaCannotSignOutSelfException
import com.anthropic.models.beta.organization.workspaces.BetaHumanReviewOnWithExternalStorageException
import com.anthropic.models.beta.organization.workspaces.BetaTranscriptsStorageRequiredException
import com.anthropic.models.beta.organization.workspaces.BetaWorkspaceChangedConcurrentlyException
import com.anthropic.models.files.FileExpiredException
import com.anthropic.models.files.FileNotDownloadableException
import com.anthropic.models.files.StorageQuotaExceededException
import com.anthropic.models.messages.AvailableToolsLimitExceededException
import com.anthropic.models.messages.CompactionBlockAmbiguousException
import com.anthropic.models.messages.CompactionBlockMisplacedException
import com.anthropic.models.messages.CompactionContentMismatchException
import com.anthropic.models.messages.CompactionIncompleteTurnException
import com.anthropic.models.messages.CompactionNothingToSummarizeException
import com.anthropic.models.messages.CompactionSignatureInvalidException
import com.anthropic.models.messages.CompactionTooManyToolReferencesException
import com.anthropic.models.messages.CompactionToolChangesMismatchException
import com.anthropic.models.messages.CompactionUnavailableException
import com.anthropic.models.messages.ImageDimensionsTooLargeException
import com.anthropic.models.messages.ThreadAlreadyContinuedException
import com.anthropic.models.messages.ThreadContinueInFlightException
import com.anthropic.models.messages.ThreadFingerprintMismatchException
import com.anthropic.models.messages.ThreadNotFoundException
import com.anthropic.models.messages.ThreadUnsupportedRequestException
import com.anthropic.models.messages.ToolNameConflictException
import com.anthropic.models.messages.ToolReferenceUnresolvedException
import com.anthropic.models.organization.ApiKeyRequesterUnconfirmedException
import com.anthropic.models.organization.ChangeOutcomeUnknownException
import com.anthropic.models.organization.ConcurrentMembershipChangeException
import com.anthropic.models.organization.OrgMemberLimitExceededException
import com.anthropic.models.organization.RbacRoleNotFoundException
import com.anthropic.models.organization.apikeys.OrgApiKeyLimitExceededException
import com.anthropic.models.organization.apikeys.WorkspaceApiKeyLimitExceededException
import com.anthropic.models.organization.externalkeys.ExternalKeyChangedException
import com.anthropic.models.organization.externalkeys.ExternalKeyInWorkspacePolicyException
import com.anthropic.models.organization.externalkeys.ExternalKeyValidationFailedException
import com.anthropic.models.organization.externalkeys.ExternalKeyValidationTimedOutException
import com.anthropic.models.organization.invites.AlreadyMemberException
import com.anthropic.models.organization.invites.CannotInviteEmailsWithUnverifiedDomainsException
import com.anthropic.models.organization.invites.EmailDomainNotAllowedException
import com.anthropic.models.organization.invites.InviteAlreadyExistsException
import com.anthropic.models.organization.rbacgroups.RbacGroupGrantsOwnerAccessException
import com.anthropic.models.organization.rbacgroups.RbacGroupOwnerAccessUnconfirmedException
import com.anthropic.models.organization.users.CannotRemoveLastMemberException
import com.anthropic.models.organization.workspaces.KeyProfileMismatchException
import com.anthropic.models.organization.workspaces.StorageAttachedDuringArchiveException
import com.anthropic.models.organization.workspaces.StorageProfileMismatchException
import com.anthropic.models.organization.workspaces.UserProfileClearedException
import com.anthropic.models.organization.workspaces.WorkspaceCreatedIncompleteException
import com.anthropic.models.organization.workspaces.WorkspaceMemberLimitExceededException
import com.anthropic.models.organization.workspaces.WorkspacePolicyViolationException
import com.anthropic.models.skills.SkillReadBlockedUndecryptableException
import com.anthropic.models.userprofiles.UserProfileBillingNotAuthorizedException
import com.anthropic.models.userprofiles.UserProfileNotBillableException
import com.anthropic.models.userprofiles.UserProfileNotFoundException
import com.anthropic.models.userprofiles.UserProfileRequiredException
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull

@JvmSynthetic
internal fun errorBodyHandler(jsonMapper: JsonMapper): Handler<JsonValue> {
    val reader =
        jsonMapper
            .readerFor(jacksonTypeRef<JsonValue>())
            .with(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)

    return object : Handler<JsonValue> {
        override fun handle(response: HttpResponse): JsonValue {
            val body =
                try {
                    response.body().readBytes()
                } catch (e: Exception) {
                    return JsonMissing.of()
                }
            return try {
                reader.readValue<JsonValue>(body)
            } catch (e: Exception) {
                // Not JSON (e.g. a plain-text gateway error), so keep the raw text.
                if (body.isEmpty()) JsonMissing.of()
                else JsonString.of(body.toString(Charsets.UTF_8))
            }
        }
    }
}

@JvmSynthetic
internal fun errorHandler(errorBodyHandler: Handler<JsonValue>): Handler<HttpResponse> =
    object : Handler<HttpResponse> {
        override fun handle(response: HttpResponse): HttpResponse =
            when (val statusCode = response.statusCode()) {
                in 200..299 -> response
                else -> {
                    val body = errorBodyHandler.handle(response)
                    val errorCode =
                        body.valueAt<String>("error", "details", "error_code").getOrNull()
                    errorCodeExceptions[statusCode to errorCode]?.let {
                        throw it(response.headers(), body)
                    }
                    when (statusCode) {
                        400 ->
                            throw BadRequestException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        401 ->
                            throw UnauthorizedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        402 ->
                            throw PaymentRequiredException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        403 ->
                            throw PermissionDeniedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        404 ->
                            throw NotFoundException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        408 ->
                            throw RequestTimeoutException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        409 ->
                            throw ConflictException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        412 ->
                            throw PreconditionFailedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        413 ->
                            throw ContentTooLargeException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        422 ->
                            throw UnprocessableEntityException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        429 ->
                            throw RateLimitException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        431 ->
                            throw RequestHeaderFieldsTooLargeException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        499 ->
                            throw ClientClosedRequestException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        501 ->
                            throw NotImplementedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        503 ->
                            throw ServiceUnavailableException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        504 ->
                            throw GatewayTimeoutException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        529 ->
                            throw OverloadedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .build()
                        in 500..599 ->
                            throw InternalServerException.builder()
                                .statusCode(statusCode)
                                .headers(response.headers())
                                .body(body)
                                .build()
                        else ->
                            throw UnexpectedStatusCodeException.builder()
                                .statusCode(statusCode)
                                .headers(response.headers())
                                .body(body)
                                .build()
                    }
                }
            }
    }

private val errorCodeExceptions:
    Map<Pair<Int, String?>, (Headers, JsonValue) -> AnthropicServiceException> =
    mapOf(
        (400 to "already_member") to
            { headers, body ->
                AlreadyMemberException.builder().headers(headers).body(body).build()
            },
        (400 to "approval_required") to
            { headers, body ->
                BetaApprovalRequiredException.builder().headers(headers).body(body).build()
            },
        (400 to "available_tools_limit_exceeded") to
            { headers, body ->
                AvailableToolsLimitExceededException.builder().headers(headers).body(body).build()
            },
        (400 to "bundle_attachment_not_supported") to
            { headers, body ->
                BetaBundleAttachmentNotSupportedException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "bundle_on_call") to
            { headers, body ->
                BetaBundleOnCallException.builder().headers(headers).body(body).build()
            },
        (400 to "cannot_invite_emails_with_unverified_domains") to
            { headers, body ->
                CannotInviteEmailsWithUnverifiedDomainsException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "cannot_remove_last_member") to
            { headers, body ->
                CannotRemoveLastMemberException.builder().headers(headers).body(body).build()
            },
        (400 to "cannot_sign_out_primary_owner") to
            { headers, body ->
                BetaCannotSignOutPrimaryOwnerException.builder().headers(headers).body(body).build()
            },
        (400 to "cannot_sign_out_self") to
            { headers, body ->
                BetaCannotSignOutSelfException.builder().headers(headers).body(body).build()
            },
        (400 to "claude_code_key_creator_not_member") to
            { headers, body ->
                ClaudeCodeKeyCreatorNotMemberException.builder().headers(headers).body(body).build()
            },
        (400 to "claude_code_version_too_old") to
            { headers, body ->
                ClaudeCodeVersionTooOldException.builder().headers(headers).body(body).build()
            },
        (400 to "cmek_feature_unsupported") to
            { headers, body ->
                BetaCmekFeatureUnsupportedException.builder().headers(headers).body(body).build()
            },
        (400 to "cmek_key_disabled") to
            { headers, body ->
                CmekKeyDisabledException.builder().headers(headers).body(body).build()
            },
        (400 to "cmek_key_network_blocked") to
            { headers, body ->
                CmekKeyNetworkBlockedException.builder().headers(headers).body(body).build()
            },
        (400 to "cmek_not_approved") to
            { headers, body ->
                BetaCmekNotApprovedException.builder().headers(headers).body(body).build()
            },
        (400 to "compaction_block_ambiguous") to
            { headers, body ->
                CompactionBlockAmbiguousException.builder().headers(headers).body(body).build()
            },
        (400 to "compaction_block_misplaced") to
            { headers, body ->
                CompactionBlockMisplacedException.builder().headers(headers).body(body).build()
            },
        (400 to "compaction_content_mismatch") to
            { headers, body ->
                CompactionContentMismatchException.builder().headers(headers).body(body).build()
            },
        (400 to "compaction_incomplete_turn") to
            { headers, body ->
                CompactionIncompleteTurnException.builder().headers(headers).body(body).build()
            },
        (400 to "compaction_nothing_to_summarize") to
            { headers, body ->
                CompactionNothingToSummarizeException.builder().headers(headers).body(body).build()
            },
        (400 to "compaction_signature_invalid") to
            { headers, body ->
                CompactionSignatureInvalidException.builder().headers(headers).body(body).build()
            },
        (400 to "compaction_too_many_tool_references") to
            { headers, body ->
                CompactionTooManyToolReferencesException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "compaction_tool_changes_mismatch") to
            { headers, body ->
                CompactionToolChangesMismatchException.builder().headers(headers).body(body).build()
            },
        (400 to "email_domain_not_allowed") to
            { headers, body ->
                EmailDomainNotAllowedException.builder().headers(headers).body(body).build()
            },
        (400 to "environment_archived") to
            { headers, body ->
                BetaEnvironmentArchivedException.builder().headers(headers).body(body).build()
            },
        (400 to "external_key_in_workspace_policy") to
            { headers, body ->
                ExternalKeyInWorkspacePolicyException.builder().headers(headers).body(body).build()
            },
        (400 to "external_key_not_found") to
            { headers, body ->
                BetaExternalKeyNotFoundException.builder().headers(headers).body(body).build()
            },
        (400 to "external_key_provider_mismatch") to
            { headers, body ->
                BetaExternalKeyProviderMismatchException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "external_key_validation_failed") to
            { headers, body ->
                ExternalKeyValidationFailedException.builder().headers(headers).body(body).build()
            },
        (400 to "external_key_validation_timed_out") to
            { headers, body ->
                ExternalKeyValidationTimedOutException.builder().headers(headers).body(body).build()
            },
        (400 to "external_storage_in_use") to
            { headers, body ->
                BetaExternalStorageInUseException.builder().headers(headers).body(body).build()
            },
        (400 to "external_storage_in_workspace_policy") to
            { headers, body ->
                BetaExternalStorageInWorkspacePolicyException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "external_storage_not_available") to
            { headers, body ->
                BetaExternalStorageNotAvailableException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "file_not_downloadable") to
            { headers, body ->
                FileNotDownloadableException.builder().headers(headers).body(body).build()
            },
        (400 to "gcp_project_not_verified") to
            { headers, body ->
                BetaGcpProjectNotVerifiedException.builder().headers(headers).body(body).build()
            },
        (400 to "grant_required") to
            { headers, body ->
                BetaGrantRequiredException.builder().headers(headers).body(body).build()
            },
        (400 to "human_review_not_available") to
            { headers, body ->
                BetaHumanReviewNotAvailableException.builder().headers(headers).body(body).build()
            },
        (400 to "human_review_on_with_external_storage") to
            { headers, body ->
                BetaHumanReviewOnWithExternalStorageException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "image_dimensions_too_large") to
            { headers, body ->
                ImageDimensionsTooLargeException.builder().headers(headers).body(body).build()
            },
        (400 to "invalid_config_type_change") to
            { headers, body ->
                BetaInvalidConfigTypeChangeException.builder().headers(headers).body(body).build()
            },
        (400 to "invalid_metadata") to
            { headers, body ->
                BetaInvalidMetadataException.builder().headers(headers).body(body).build()
            },
        (400 to "invalid_storage_arn") to
            { headers, body ->
                BetaInvalidStorageArnException.builder().headers(headers).body(body).build()
            },
        (400 to "invite_already_exists") to
            { headers, body ->
                InviteAlreadyExistsException.builder().headers(headers).body(body).build()
            },
        (400 to "key_profile_mismatch") to
            { headers, body ->
                KeyProfileMismatchException.builder().headers(headers).body(body).build()
            },
        (400 to "org_api_key_limit_exceeded") to
            { headers, body ->
                OrgApiKeyLimitExceededException.builder().headers(headers).body(body).build()
            },
        (400 to "org_member_limit_exceeded") to
            { headers, body ->
                OrgMemberLimitExceededException.builder().headers(headers).body(body).build()
            },
        (400 to "organization_not_eligible") to
            { headers, body ->
                BetaOrganizationNotEligibleException.builder().headers(headers).body(body).build()
            },
        (400 to "organization_not_enrolled_in_beta") to
            { headers, body ->
                BetaOrganizationNotEnrolledInBetaException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "organization_on_hold") to
            { headers, body ->
                OrganizationOnHoldException.builder().headers(headers).body(body).build()
            },
        (400 to "organization_type_not_supported") to
            { headers, body ->
                OrganizationTypeNotSupportedException.builder().headers(headers).body(body).build()
            },
        (400 to "parent_organization_required") to
            { headers, body ->
                ParentOrganizationRequiredException.builder().headers(headers).body(body).build()
            },
        (400 to "provider_not_allowed") to
            { headers, body ->
                BetaProviderNotAllowedException.builder().headers(headers).body(body).build()
            },
        (400 to "rbac_group_grants_owner_access") to
            { headers, body ->
                RbacGroupGrantsOwnerAccessException.builder().headers(headers).body(body).build()
            },
        (400 to "rbac_group_order_limit_exceeded") to
            { headers, body ->
                BetaRbacGroupOrderLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "rbac_group_owner_access_unconfirmed") to
            { headers, body ->
                RbacGroupOwnerAccessUnconfirmedException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "region_not_supported") to
            { headers, body ->
                BetaRegionNotSupportedException.builder().headers(headers).body(body).build()
            },
        (400 to "report_page_too_large") to
            { headers, body ->
                BetaReportPageTooLargeException.builder().headers(headers).body(body).build()
            },
        (400 to "request_body_encoding_invalid") to
            { headers, body ->
                RequestBodyEncodingInvalidException.builder().headers(headers).body(body).build()
            },
        (400 to "request_body_encoding_unsupported") to
            { headers, body ->
                RequestBodyEncodingUnsupportedException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "request_body_timeout") to
            { headers, body ->
                BetaRequestBodyTimeoutException.builder().headers(headers).body(body).build()
            },
        (400 to "scan_failed") to
            { headers, body ->
                BetaScanFailedException.builder().headers(headers).body(body).build()
            },
        (400 to "settings_document_limit_exceeded") to
            { headers, body ->
                BetaSettingsDocumentLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "settings_history_limit_exceeded") to
            { headers, body ->
                BetaSettingsHistoryLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "slack_channel_set_up_settings_refused") to
            { headers, body ->
                BetaSlackChannelSetUpSettingsRefusedException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "storage_attach_limit_reached") to
            { headers, body ->
                BetaStorageAttachLimitReachedException.builder().headers(headers).body(body).build()
            },
        (400 to "storage_not_approved") to
            { headers, body ->
                BetaStorageNotApprovedException.builder().headers(headers).body(body).build()
            },
        (400 to "storage_not_attachable") to
            { headers, body ->
                BetaStorageNotAttachableException.builder().headers(headers).body(body).build()
            },
        (400 to "storage_profile_mismatch") to
            { headers, body ->
                StorageProfileMismatchException.builder().headers(headers).body(body).build()
            },
        (400 to "storage_profile_still_required") to
            { headers, body ->
                BetaStorageProfileStillRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "storage_quota_exceeded") to
            { headers, body ->
                StorageQuotaExceededException.builder().headers(headers).body(body).build()
            },
        (400 to "storage_verification_failed") to
            { headers, body ->
                BetaStorageVerificationFailedException.builder().headers(headers).body(body).build()
            },
        (400 to "thread_already_continued") to
            { headers, body ->
                ThreadAlreadyContinuedException.builder().headers(headers).body(body).build()
            },
        (400 to "thread_continue_in_flight") to
            { headers, body ->
                ThreadContinueInFlightException.builder().headers(headers).body(body).build()
            },
        (400 to "thread_fingerprint_mismatch") to
            { headers, body ->
                ThreadFingerprintMismatchException.builder().headers(headers).body(body).build()
            },
        (400 to "thread_unsupported_request") to
            { headers, body ->
                ThreadUnsupportedRequestException.builder().headers(headers).body(body).build()
            },
        (400 to "too_many_report_groups") to
            { headers, body ->
                BetaTooManyReportGroupsException.builder().headers(headers).body(body).build()
            },
        (400 to "tool_name_conflict") to
            { headers, body ->
                ToolNameConflictException.builder().headers(headers).body(body).build()
            },
        (400 to "tool_reference_unresolved") to
            { headers, body ->
                ToolReferenceUnresolvedException.builder().headers(headers).body(body).build()
            },
        (400 to "transcripts_storage_required") to
            { headers, body ->
                BetaTranscriptsStorageRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (400 to "unsupported_charset") to
            { headers, body ->
                BetaUnsupportedCharsetException.builder().headers(headers).body(body).build()
            },
        (400 to "unsupported_region") to
            { headers, body ->
                BetaUnsupportedRegionException.builder().headers(headers).body(body).build()
            },
        (400 to "user_profile_cleared") to
            { headers, body ->
                UserProfileClearedException.builder().headers(headers).body(body).build()
            },
        (400 to "user_profile_not_found") to
            { headers, body ->
                UserProfileNotFoundException.builder().headers(headers).body(body).build()
            },
        (400 to "user_profile_required") to
            { headers, body ->
                UserProfileRequiredException.builder().headers(headers).body(body).build()
            },
        (400 to "workspace_api_key_limit_exceeded") to
            { headers, body ->
                WorkspaceApiKeyLimitExceededException.builder().headers(headers).body(body).build()
            },
        (400 to "workspace_human_review_disabled") to
            { headers, body ->
                WorkspaceHumanReviewDisabledException.builder().headers(headers).body(body).build()
            },
        (400 to "workspace_member_limit_exceeded") to
            { headers, body ->
                WorkspaceMemberLimitExceededException.builder().headers(headers).body(body).build()
            },
        (400 to "workspace_policy_violation") to
            { headers, body ->
                WorkspacePolicyViolationException.builder().headers(headers).body(body).build()
            },
        (402 to "linked_organization_billing_unavailable") to
            { headers, body ->
                LinkedOrganizationBillingUnavailableException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (402 to "linked_organization_spend_limit_reached") to
            { headers, body ->
                LinkedOrganizationSpendLimitReachedException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (403 to "api_key_requester_unconfirmed") to
            { headers, body ->
                ApiKeyRequesterUnconfirmedException.builder().headers(headers).body(body).build()
            },
        (403 to "api_key_scope_missing") to
            { headers, body ->
                BetaApiKeyScopeMissingException.builder().headers(headers).body(body).build()
            },
        (403 to "cannot_sign_out_managed_member") to
            { headers, body ->
                BetaCannotSignOutManagedMemberException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (403 to "cannot_sign_out_membership_admin") to
            { headers, body ->
                BetaCannotSignOutMembershipAdminException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (403 to "cannot_sign_out_owner") to
            { headers, body ->
                BetaCannotSignOutOwnerException.builder().headers(headers).body(body).build()
            },
        (403 to "cannot_sign_out_privileged_member") to
            { headers, body ->
                BetaCannotSignOutPrivilegedMemberException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (403 to "claude_tag_writes_not_enabled") to
            { headers, body ->
                BetaClaudeTagWritesNotEnabledException.builder().headers(headers).body(body).build()
            },
        (403 to "compliance_configuration_restricted") to
            { headers, body ->
                BetaComplianceConfigurationRestrictedException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (403 to "environment_create_disabled") to
            { headers, body ->
                BetaEnvironmentCreateDisabledException.builder().headers(headers).body(body).build()
            },
        (403 to "environment_update_disabled") to
            { headers, body ->
                BetaEnvironmentUpdateDisabledException.builder().headers(headers).body(body).build()
            },
        (403 to "organization_level_scoped_api_key_required") to
            { headers, body ->
                BetaOrganizationLevelScopedApiKeyRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (403 to "sandbox_egress_restricted") to
            { headers, body ->
                SandboxEgressRestrictedException.builder().headers(headers).body(body).build()
            },
        (403 to "spend_limits_admin_api_writes_not_enabled") to
            { headers, body ->
                BetaSpendLimitsAdminApiWritesNotEnabledException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (403 to "user_profile_billing_not_authorized") to
            { headers, body ->
                UserProfileBillingNotAuthorizedException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (403 to "user_profile_not_billable") to
            { headers, body ->
                UserProfileNotBillableException.builder().headers(headers).body(body).build()
            },
        (404 to "environment_not_found") to
            { headers, body ->
                BetaEnvironmentNotFoundException.builder().headers(headers).body(body).build()
            },
        (404 to "file_expired") to
            { headers, body ->
                FileExpiredException.builder().headers(headers).body(body).build()
            },
        (404 to "rbac_group_managed_settings_not_found") to
            { headers, body ->
                BetaRbacGroupManagedSettingsNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (404 to "rbac_group_not_found") to
            { headers, body ->
                BetaRbacGroupNotFoundException.builder().headers(headers).body(body).build()
            },
        (404 to "rbac_role_not_found") to
            { headers, body ->
                RbacRoleNotFoundException.builder().headers(headers).body(body).build()
            },
        (404 to "slack_channel_set_up_environment_not_found") to
            { headers, body ->
                BetaSlackChannelSetUpEnvironmentNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (404 to "thread_not_found") to
            { headers, body ->
                ThreadNotFoundException.builder().headers(headers).body(body).build()
            },
        (409 to "concurrent_membership_change") to
            { headers, body ->
                ConcurrentMembershipChangeException.builder().headers(headers).body(body).build()
            },
        (409 to "external_key_changed") to
            { headers, body ->
                ExternalKeyChangedException.builder().headers(headers).body(body).build()
            },
        (409 to "gcp_project_controlled_by_another_organization") to
            { headers, body ->
                BetaGcpProjectControlledByAnotherOrganizationException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (409 to "plugin_name_taken") to
            { headers, body ->
                BetaPluginNameTakenException.builder().headers(headers).body(body).build()
            },
        (409 to "scan_pending") to
            { headers, body ->
                BetaScanPendingException.builder().headers(headers).body(body).build()
            },
        (409 to "skill_name_taken") to
            { headers, body ->
                BetaSkillNameTakenException.builder().headers(headers).body(body).build()
            },
        (409 to "skill_read_blocked_undecryptable") to
            { headers, body ->
                SkillReadBlockedUndecryptableException.builder().headers(headers).body(body).build()
            },
        (409 to "slack_channel_set_up_settings_conflict") to
            { headers, body ->
                BetaSlackChannelSetUpSettingsConflictException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (409 to "storage_already_registered") to
            { headers, body ->
                BetaStorageAlreadyRegisteredException.builder().headers(headers).body(body).build()
            },
        (409 to "storage_attached_during_archive") to
            { headers, body ->
                StorageAttachedDuringArchiveException.builder().headers(headers).body(body).build()
            },
        (409 to "storage_changed_concurrently") to
            { headers, body ->
                BetaStorageChangedConcurrentlyException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (409 to "storage_in_use") to
            { headers, body ->
                BetaStorageInUseException.builder().headers(headers).body(body).build()
            },
        (409 to "workspace_changed_concurrently") to
            { headers, body ->
                BetaWorkspaceChangedConcurrentlyException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (412 to "heartbeat_precondition_failed") to
            { headers, body ->
                BetaHeartbeatPreconditionFailedException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (413 to "request_body_too_large_after_decoding") to
            { headers, body ->
                RequestBodyTooLargeAfterDecodingException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (429 to "contract_spend_limit_reached") to
            { headers, body ->
                ContractSpendLimitReachedException.builder().headers(headers).body(body).build()
            },
        (429 to "enforced_spend_limit_reached") to
            { headers, body ->
                EnforcedSpendLimitReachedException.builder().headers(headers).body(body).build()
            },
        (429 to "ramp_limit_exceeded") to
            { headers, body ->
                RampLimitExceededException.builder().headers(headers).body(body).build()
            },
        (503 to "authorization_check_unavailable") to
            { headers, body ->
                BetaAuthorizationCheckUnavailableException.builder()
                    .headers(headers)
                    .body(body)
                    .build()
            },
        (503 to "change_outcome_unknown") to
            { headers, body ->
                ChangeOutcomeUnknownException.builder().headers(headers).body(body).build()
            },
        (503 to "cmek_context_unavailable") to
            { headers, body ->
                CmekContextUnavailableException.builder().headers(headers).body(body).build()
            },
        (503 to "cmek_key_unreachable") to
            { headers, body ->
                CmekKeyUnreachableException.builder().headers(headers).body(body).build()
            },
        (503 to "registration_pending") to
            { headers, body ->
                BetaRegistrationPendingException.builder().headers(headers).body(body).build()
            },
        (503 to "storage_not_ready") to
            { headers, body ->
                StorageNotReadyException.builder().headers(headers).body(body).build()
            },
        (503 to "workspace_created_incomplete") to
            { headers, body ->
                WorkspaceCreatedIncompleteException.builder().headers(headers).body(body).build()
            },
        (529 to "compaction_unavailable") to
            { headers, body ->
                CompactionUnavailableException.builder().headers(headers).body(body).build()
            },
    )

@file:JvmName("ErrorHandler")

package com.anthropic.core.handlers

import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonString
import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.requestPath
import com.anthropic.core.jsonMapper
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
import com.anthropic.models.CmekNotApprovedException
import com.anthropic.models.ContractSpendLimitReachedException
import com.anthropic.models.EnforcedSpendLimitReachedException
import com.anthropic.models.InferenceGeoRequiredException
import com.anthropic.models.LinkedBillingRequiredException
import com.anthropic.models.LinkedOrganizationBillingUnavailableException
import com.anthropic.models.LinkedOrganizationSpendLimitReachedException
import com.anthropic.models.OrganizationMediaUrlsDisabledException
import com.anthropic.models.OrganizationOnHoldException
import com.anthropic.models.OrganizationTypeNotSupportedException
import com.anthropic.models.OrganizationUrlFetchDisabledException
import com.anthropic.models.ParentOrganizationRequiredException
import com.anthropic.models.RampLimitExceededException
import com.anthropic.models.RequestBodyEncodingInvalidException
import com.anthropic.models.RequestBodyEncodingUnsupportedException
import com.anthropic.models.RequestBodyTooLargeAfterDecodingException
import com.anthropic.models.RequestJsonValuesLimitExceededException
import com.anthropic.models.SandboxEgressRestrictedException
import com.anthropic.models.SkillNameTakenException
import com.anthropic.models.StorageNotReadyException
import com.anthropic.models.UnsupportedCharsetException
import com.anthropic.models.WorkspaceHumanReviewDisabledException
import com.anthropic.models.beta.BetaCmekNotRuledOutException
import com.anthropic.models.beta.BetaCmekOperationUnsupportedException
import com.anthropic.models.beta.BetaCredentialAlreadyExistsException
import com.anthropic.models.beta.BetaCredentialAuthRequiredException
import com.anthropic.models.beta.BetaCredentialHostInUseException
import com.anthropic.models.beta.BetaCredentialHostNotAllowedException
import com.anthropic.models.beta.BetaCredentialHostRestrictedException
import com.anthropic.models.beta.BetaCredentialLimitExceededException
import com.anthropic.models.beta.BetaCredentialReadOnlyException
import com.anthropic.models.beta.BetaExternalKeyNotFoundException
import com.anthropic.models.beta.BetaExternalKeyProviderMismatchException
import com.anthropic.models.beta.BetaGcpProjectControlledByAnotherOrganizationException
import com.anthropic.models.beta.BetaGcpProjectNotVerifiedException
import com.anthropic.models.beta.BetaIpNotInAllowedRangeException
import com.anthropic.models.beta.BetaMcpServerNameInvalidException
import com.anthropic.models.beta.BetaOrganizationMcpServersDisabledException
import com.anthropic.models.beta.BetaOrganizationNotEnrolledInBetaException
import com.anthropic.models.beta.BetaRegionNotSupportedException
import com.anthropic.models.beta.BetaRemoteSessionsNotEnabledException
import com.anthropic.models.beta.BetaRequestBodyTimeoutException
import com.anthropic.models.beta.BetaStorageInUseException
import com.anthropic.models.beta.BetaStorageNotApprovedException
import com.anthropic.models.beta.environments.BetaEnvironmentArchivedException
import com.anthropic.models.beta.environments.BetaEnvironmentCreateDisabledException
import com.anthropic.models.beta.environments.BetaEnvironmentNotFoundException
import com.anthropic.models.beta.environments.BetaEnvironmentUpdateDisabledException
import com.anthropic.models.beta.environments.BetaInvalidConfigTypeChangeException
import com.anthropic.models.beta.environments.BetaInvalidMetadataException
import com.anthropic.models.beta.environments.work.BetaHeartbeatPreconditionFailedException
import com.anthropic.models.beta.messages.BetaResumptionRequestChangedException
import com.anthropic.models.beta.messages.BetaResumptionTokenCheckUnavailableException
import com.anthropic.models.beta.messages.BetaResumptionTokenInvalidException
import com.anthropic.models.beta.messages.BetaResumptionTokenRequiredException
import com.anthropic.models.beta.messages.BetaResumptionTokenUnusableException
import com.anthropic.models.beta.organization.BetaApprovalRequiredException
import com.anthropic.models.beta.organization.BetaAuthorizationCheckUnavailableException
import com.anthropic.models.beta.organization.BetaHumanReviewNotAvailableException
import com.anthropic.models.beta.organization.BetaInvalidTagValueException
import com.anthropic.models.beta.organization.BetaLegalAttestationRequiredException
import com.anthropic.models.beta.organization.BetaOrganizationNotEligibleException
import com.anthropic.models.beta.organization.BetaReportPageTooLargeException
import com.anthropic.models.beta.organization.BetaTooManyReportGroupsException
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagKeyArchivedException
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagKeyNotListException
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagValueArchivedException
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagValueNotOnListException
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTooManyListedTagValuesException
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTooManyUnlistedTagValuesException
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaUnknownTagKeyException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaCmekFeatureUnsupportedException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaRbacGroupManagedSettingsNotFoundException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaRbacGroupOrderLimitExceededException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaSettingsDocumentLimitExceededException
import com.anthropic.models.beta.organization.claudecode.managedsettings.BetaSettingsHistoryLimitExceededException
import com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
import com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
import com.anthropic.models.beta.organization.claudetag.BetaBundleLimitExceededException
import com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagCredentialsNotEnabledException
import com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
import com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
import com.anthropic.models.beta.organization.claudetag.BetaDomainAlreadyExistsException
import com.anthropic.models.beta.organization.claudetag.BetaDomainLimitExceededException
import com.anthropic.models.beta.organization.claudetag.BetaDomainReadOnlyException
import com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
import com.anthropic.models.beta.organization.claudetag.BetaPluginLimitExceededException
import com.anthropic.models.beta.organization.claudetag.BetaPluginNotAvailableException
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryLimitExceededException
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryNotAvailableException
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryReadOnlyException
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryRenamedException
import com.anthropic.models.beta.organization.claudetag.BetaRepositoryWritableException
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpEnvironmentNotFoundException
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsConflictException
import com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsRefusedException
import com.anthropic.models.beta.organization.connectorrequestblocks.BetaBlockNotRecordedException
import com.anthropic.models.beta.organization.connectorrequestblocks.BetaBlockNotRemovedException
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestApprovedException
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestDeniedException
import com.anthropic.models.beta.organization.connectorrequests.BetaTooManyConnectorRequestsException
import com.anthropic.models.beta.organization.connectors.BetaConnectorPreviouslyRemovedException
import com.anthropic.models.beta.organization.connectors.BetaConnectorRequiresSetupException
import com.anthropic.models.beta.organization.connectors.BetaConnectorUnavailableException
import com.anthropic.models.beta.organization.connectors.BetaTooManyConnectorsException
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageInUseException
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageInWorkspacePolicyException
import com.anthropic.models.beta.organization.externalstorage.BetaExternalStorageNotAvailableException
import com.anthropic.models.beta.organization.externalstorage.BetaGrantRequiredException
import com.anthropic.models.beta.organization.externalstorage.BetaInvalidStorageArnException
import com.anthropic.models.beta.organization.externalstorage.BetaProviderNotAllowedException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageAlreadyRegisteredException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageAttachLimitReachedException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageCapacityReachedException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageChangedConcurrentlyException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageNotAttachableException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageProfileStillRequiredException
import com.anthropic.models.beta.organization.externalstorage.BetaStorageVerificationFailedException
import com.anthropic.models.beta.organization.externalstorage.BetaUnsupportedRegionException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistBusyException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistCannotRemoveLastRangeException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistChangesDisabledException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistDuplicateRangeException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistRangeTooBroadException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistTooManyChangesException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistTooManyRangesException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistVersionMismatchException
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistWouldLockOutException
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
import com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityListFileRetiredException
import com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityListNotFoundException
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
import com.anthropic.models.messages.DocumentTextLimitExceededException
import com.anthropic.models.messages.ImageDimensionsTooLargeException
import com.anthropic.models.messages.MediaDownloadFailedException
import com.anthropic.models.messages.MediaProcessingFailedException
import com.anthropic.models.messages.SchemaCompilationRateLimitExceededException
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
import com.anthropic.models.organization.compliancesettings.ComplianceApiInUseException
import com.anthropic.models.organization.externalkeys.ExternalKeyChangedException
import com.anthropic.models.organization.externalkeys.ExternalKeyInWorkspacePolicyException
import com.anthropic.models.organization.externalkeys.ExternalKeyValidationFailedException
import com.anthropic.models.organization.externalkeys.ExternalKeyValidationTimedOutException
import com.anthropic.models.organization.invites.AlreadyMemberException
import com.anthropic.models.organization.invites.CannotInviteEmailsWithUnverifiedDomainsException
import com.anthropic.models.organization.invites.EmailDomainNotAllowedException
import com.anthropic.models.organization.invites.InviteAlreadyExistsException
import com.anthropic.models.organization.plugins.PluginNameTakenException
import com.anthropic.models.organization.plugins.RegistrationPendingException
import com.anthropic.models.organization.plugins.ScanFailedException
import com.anthropic.models.organization.plugins.ScanPendingException
import com.anthropic.models.organization.rbacgroups.RbacGroupGrantsOwnerAccessException
import com.anthropic.models.organization.rbacgroups.RbacGroupOwnerAccessUnconfirmedException
import com.anthropic.models.organization.users.CannotRemoveLastMemberException
import com.anthropic.models.organization.workspaces.BaaConfirmationRequiredException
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
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.util.DefaultIndenter
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter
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
                        throw it(response.headers(), body, response.requestPath())
                    }
                    when (statusCode) {
                        400 ->
                            throw BadRequestException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        401 ->
                            throw UnauthorizedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        402 ->
                            throw PaymentRequiredException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        403 ->
                            throw PermissionDeniedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        404 ->
                            throw NotFoundException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        408 ->
                            throw RequestTimeoutException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        409 ->
                            throw ConflictException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        412 ->
                            throw PreconditionFailedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        413 ->
                            throw ContentTooLargeException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        422 ->
                            throw UnprocessableEntityException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        429 ->
                            throw RateLimitException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        431 ->
                            throw RequestHeaderFieldsTooLargeException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        499 ->
                            throw ClientClosedRequestException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        501 ->
                            throw NotImplementedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        503 ->
                            throw ServiceUnavailableException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        504 ->
                            throw GatewayTimeoutException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        529 ->
                            throw OverloadedException.builder()
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        in 500..599 ->
                            throw InternalServerException.builder()
                                .statusCode(statusCode)
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                        else ->
                            throw UnexpectedStatusCodeException.builder()
                                .statusCode(statusCode)
                                .headers(response.headers())
                                .body(body)
                                .path(response.requestPath())
                                .build()
                    }
                }
            }
    }

@JvmSynthetic
internal fun errorMessage(
    statusCode: Int,
    headers: Headers,
    body: JsonValue,
    path: String?,
): String {
    val plainText =
        firstNotEmpty(
            body.valueAt<String>("error", "message").getOrNull(),
            body.asString().getOrNull(),
        )
    val text = plainText ?: if (body.isMissing()) null else jsonMapper().writeValueAsString(body)
    val message =
        when {
            text == null -> "$statusCode status code (no body)"
            statusCode >= 400 -> "$statusCode $text"
            else -> text
        }
    val items =
        listOfNotNull(
            firstNotEmpty(body.valueAt<String>("error", "details", "error_code").getOrNull())?.let {
                "error_code: $it"
            },
            firstNotEmpty(
                    headers.values("request-id").firstOrNull(),
                    body.valueAt<String>("request_id").getOrNull(),
                )
                ?.let { "request_id: $it" },
            path?.let { "path: $it" },
            firstNotEmpty(body.valueAt<String>("error", "type").getOrNull())?.let { "type: $it" },
        )
    val brackets = if (items.isEmpty()) "" else " (${items.joinToString()})"
    val details =
        body
            .valueAt<JsonValue>("error", "details")
            .getOrNull()
            ?.takeIf {
                plainText != null &&
                    it.asObject()
                        .map { properties -> properties.keys.any { name -> name != "error_code" } }
                        .orElse(!it.isNull())
            }
            ?.let { "\n\n" + jsonMapper().writer(DetailsPrettyPrinter()).writeValueAsString(it) }
            .orEmpty()
    return "$message$brackets$details"
}

private fun firstNotEmpty(vararg values: String?): String? =
    values.firstOrNull { !it.isNullOrEmpty() }

private val errorCodeExceptions:
    Map<Pair<Int, String?>, (Headers, JsonValue, String?) -> AnthropicServiceException> =
    mapOf(
        (400 to "already_member") to
            { headers, body, path ->
                AlreadyMemberException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "approval_required") to
            { headers, body, path ->
                BetaApprovalRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "available_tools_limit_exceeded") to
            { headers, body, path ->
                AvailableToolsLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "baa_confirmation_required") to
            { headers, body, path ->
                BaaConfirmationRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "bundle_attachment_not_supported") to
            { headers, body, path ->
                BetaBundleAttachmentNotSupportedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "bundle_limit_exceeded") to
            { headers, body, path ->
                BetaBundleLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "bundle_on_call") to
            { headers, body, path ->
                BetaBundleOnCallException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "cannot_invite_emails_with_unverified_domains") to
            { headers, body, path ->
                CannotInviteEmailsWithUnverifiedDomainsException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "cannot_remove_last_member") to
            { headers, body, path ->
                CannotRemoveLastMemberException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "cannot_sign_out_primary_owner") to
            { headers, body, path ->
                BetaCannotSignOutPrimaryOwnerException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "cannot_sign_out_self") to
            { headers, body, path ->
                BetaCannotSignOutSelfException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "claude_code_key_creator_not_member") to
            { headers, body, path ->
                ClaudeCodeKeyCreatorNotMemberException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "claude_code_version_too_old") to
            { headers, body, path ->
                ClaudeCodeVersionTooOldException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "cmek_feature_unsupported") to
            { headers, body, path ->
                BetaCmekFeatureUnsupportedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "cmek_key_disabled") to
            { headers, body, path ->
                CmekKeyDisabledException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "cmek_key_network_blocked") to
            { headers, body, path ->
                CmekKeyNetworkBlockedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "cmek_not_approved") to
            { headers, body, path ->
                CmekNotApprovedException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "cmek_not_ruled_out") to
            { headers, body, path ->
                BetaCmekNotRuledOutException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "cmek_operation_unsupported") to
            { headers, body, path ->
                BetaCmekOperationUnsupportedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compaction_block_ambiguous") to
            { headers, body, path ->
                CompactionBlockAmbiguousException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compaction_block_misplaced") to
            { headers, body, path ->
                CompactionBlockMisplacedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compaction_content_mismatch") to
            { headers, body, path ->
                CompactionContentMismatchException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compaction_incomplete_turn") to
            { headers, body, path ->
                CompactionIncompleteTurnException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compaction_nothing_to_summarize") to
            { headers, body, path ->
                CompactionNothingToSummarizeException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compaction_signature_invalid") to
            { headers, body, path ->
                CompactionSignatureInvalidException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compaction_too_many_tool_references") to
            { headers, body, path ->
                CompactionTooManyToolReferencesException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compaction_tool_changes_mismatch") to
            { headers, body, path ->
                CompactionToolChangesMismatchException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "compliance_api_in_use") to
            { headers, body, path ->
                ComplianceApiInUseException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "connector_previously_removed") to
            { headers, body, path ->
                BetaConnectorPreviouslyRemovedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "connector_request_approved") to
            { headers, body, path ->
                BetaConnectorRequestApprovedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "connector_request_denied") to
            { headers, body, path ->
                BetaConnectorRequestDeniedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "connector_requires_setup") to
            { headers, body, path ->
                BetaConnectorRequiresSetupException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "connector_unavailable") to
            { headers, body, path ->
                BetaConnectorUnavailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "credential_auth_required") to
            { headers, body, path ->
                BetaCredentialAuthRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "credential_host_not_allowed") to
            { headers, body, path ->
                BetaCredentialHostNotAllowedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "credential_host_restricted") to
            { headers, body, path ->
                BetaCredentialHostRestrictedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "credential_limit_exceeded") to
            { headers, body, path ->
                BetaCredentialLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "credential_read_only") to
            { headers, body, path ->
                BetaCredentialReadOnlyException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "document_text_limit_exceeded") to
            { headers, body, path ->
                DocumentTextLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "domain_limit_exceeded") to
            { headers, body, path ->
                BetaDomainLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "domain_read_only") to
            { headers, body, path ->
                BetaDomainReadOnlyException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "email_domain_not_allowed") to
            { headers, body, path ->
                EmailDomainNotAllowedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "environment_archived") to
            { headers, body, path ->
                BetaEnvironmentArchivedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "external_key_in_workspace_policy") to
            { headers, body, path ->
                ExternalKeyInWorkspacePolicyException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "external_key_not_found") to
            { headers, body, path ->
                BetaExternalKeyNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "external_key_provider_mismatch") to
            { headers, body, path ->
                BetaExternalKeyProviderMismatchException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "external_key_validation_failed") to
            { headers, body, path ->
                ExternalKeyValidationFailedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "external_key_validation_timed_out") to
            { headers, body, path ->
                ExternalKeyValidationTimedOutException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "external_storage_in_use") to
            { headers, body, path ->
                BetaExternalStorageInUseException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "external_storage_in_workspace_policy") to
            { headers, body, path ->
                BetaExternalStorageInWorkspacePolicyException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "external_storage_not_available") to
            { headers, body, path ->
                BetaExternalStorageNotAvailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "file_not_downloadable") to
            { headers, body, path ->
                FileNotDownloadableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "gcp_project_not_verified") to
            { headers, body, path ->
                BetaGcpProjectNotVerifiedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "grant_required") to
            { headers, body, path ->
                BetaGrantRequiredException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "human_review_not_available") to
            { headers, body, path ->
                BetaHumanReviewNotAvailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "human_review_on_with_external_storage") to
            { headers, body, path ->
                BetaHumanReviewOnWithExternalStorageException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "image_dimensions_too_large") to
            { headers, body, path ->
                ImageDimensionsTooLargeException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "inference_geo_required") to
            { headers, body, path ->
                InferenceGeoRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "invalid_config_type_change") to
            { headers, body, path ->
                BetaInvalidConfigTypeChangeException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "invalid_metadata") to
            { headers, body, path ->
                BetaInvalidMetadataException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "invalid_storage_arn") to
            { headers, body, path ->
                BetaInvalidStorageArnException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "invalid_tag_value") to
            { headers, body, path ->
                BetaInvalidTagValueException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "invite_already_exists") to
            { headers, body, path ->
                InviteAlreadyExistsException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "ip_allowlist_cannot_remove_last_range") to
            { headers, body, path ->
                BetaIpAllowlistCannotRemoveLastRangeException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "ip_allowlist_duplicate_range") to
            { headers, body, path ->
                BetaIpAllowlistDuplicateRangeException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "ip_allowlist_range_too_broad") to
            { headers, body, path ->
                BetaIpAllowlistRangeTooBroadException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "ip_allowlist_too_many_changes") to
            { headers, body, path ->
                BetaIpAllowlistTooManyChangesException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "ip_allowlist_too_many_ranges") to
            { headers, body, path ->
                BetaIpAllowlistTooManyRangesException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "ip_allowlist_would_lock_out") to
            { headers, body, path ->
                BetaIpAllowlistWouldLockOutException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "key_profile_mismatch") to
            { headers, body, path ->
                KeyProfileMismatchException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "legal_attestation_required") to
            { headers, body, path ->
                BetaLegalAttestationRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "mcp_server_name_invalid") to
            { headers, body, path ->
                BetaMcpServerNameInvalidException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "media_download_failed") to
            { headers, body, path ->
                MediaDownloadFailedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "media_processing_failed") to
            { headers, body, path ->
                MediaProcessingFailedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "org_api_key_limit_exceeded") to
            { headers, body, path ->
                OrgApiKeyLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "org_member_limit_exceeded") to
            { headers, body, path ->
                OrgMemberLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "organization_not_eligible") to
            { headers, body, path ->
                BetaOrganizationNotEligibleException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "organization_not_enrolled_in_beta") to
            { headers, body, path ->
                BetaOrganizationNotEnrolledInBetaException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "organization_on_hold") to
            { headers, body, path ->
                OrganizationOnHoldException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "organization_type_not_supported") to
            { headers, body, path ->
                OrganizationTypeNotSupportedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "organization_url_fetch_disabled") to
            { headers, body, path ->
                OrganizationUrlFetchDisabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "parent_organization_required") to
            { headers, body, path ->
                ParentOrganizationRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "plugin_limit_exceeded") to
            { headers, body, path ->
                BetaPluginLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "plugin_not_available") to
            { headers, body, path ->
                BetaPluginNotAvailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "provider_not_allowed") to
            { headers, body, path ->
                BetaProviderNotAllowedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "rbac_group_grants_owner_access") to
            { headers, body, path ->
                RbacGroupGrantsOwnerAccessException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "rbac_group_order_limit_exceeded") to
            { headers, body, path ->
                BetaRbacGroupOrderLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "rbac_group_owner_access_unconfirmed") to
            { headers, body, path ->
                RbacGroupOwnerAccessUnconfirmedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "region_not_supported") to
            { headers, body, path ->
                BetaRegionNotSupportedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "report_page_too_large") to
            { headers, body, path ->
                BetaReportPageTooLargeException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "repository_limit_exceeded") to
            { headers, body, path ->
                BetaRepositoryLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "repository_not_available") to
            { headers, body, path ->
                BetaRepositoryNotAvailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "repository_read_only") to
            { headers, body, path ->
                BetaRepositoryReadOnlyException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "repository_renamed") to
            { headers, body, path ->
                BetaRepositoryRenamedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "repository_writable") to
            { headers, body, path ->
                BetaRepositoryWritableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "request_body_encoding_invalid") to
            { headers, body, path ->
                RequestBodyEncodingInvalidException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "request_body_encoding_unsupported") to
            { headers, body, path ->
                RequestBodyEncodingUnsupportedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "request_body_timeout") to
            { headers, body, path ->
                BetaRequestBodyTimeoutException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "request_json_values_limit_exceeded") to
            { headers, body, path ->
                RequestJsonValuesLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "resumption_request_changed") to
            { headers, body, path ->
                BetaResumptionRequestChangedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "resumption_token_invalid") to
            { headers, body, path ->
                BetaResumptionTokenInvalidException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "resumption_token_required") to
            { headers, body, path ->
                BetaResumptionTokenRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "resumption_token_unusable") to
            { headers, body, path ->
                BetaResumptionTokenUnusableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "scan_failed") to
            { headers, body, path ->
                ScanFailedException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "settings_document_limit_exceeded") to
            { headers, body, path ->
                BetaSettingsDocumentLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "settings_history_limit_exceeded") to
            { headers, body, path ->
                BetaSettingsHistoryLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "slack_channel_set_up_settings_refused") to
            { headers, body, path ->
                BetaSlackChannelSetUpSettingsRefusedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "storage_attach_limit_reached") to
            { headers, body, path ->
                BetaStorageAttachLimitReachedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "storage_capacity_reached") to
            { headers, body, path ->
                BetaStorageCapacityReachedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "storage_not_approved") to
            { headers, body, path ->
                BetaStorageNotApprovedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "storage_not_attachable") to
            { headers, body, path ->
                BetaStorageNotAttachableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "storage_profile_mismatch") to
            { headers, body, path ->
                StorageProfileMismatchException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "storage_profile_still_required") to
            { headers, body, path ->
                BetaStorageProfileStillRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "storage_quota_exceeded") to
            { headers, body, path ->
                StorageQuotaExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "storage_verification_failed") to
            { headers, body, path ->
                BetaStorageVerificationFailedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "tag_key_archived") to
            { headers, body, path ->
                BetaTagKeyArchivedException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "tag_key_not_list") to
            { headers, body, path ->
                BetaTagKeyNotListException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "tag_value_archived") to
            { headers, body, path ->
                BetaTagValueArchivedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "tag_value_not_on_list") to
            { headers, body, path ->
                BetaTagValueNotOnListException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "thread_already_continued") to
            { headers, body, path ->
                ThreadAlreadyContinuedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "thread_continue_in_flight") to
            { headers, body, path ->
                ThreadContinueInFlightException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "thread_fingerprint_mismatch") to
            { headers, body, path ->
                ThreadFingerprintMismatchException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "thread_unsupported_request") to
            { headers, body, path ->
                ThreadUnsupportedRequestException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "too_many_connector_requests") to
            { headers, body, path ->
                BetaTooManyConnectorRequestsException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "too_many_connectors") to
            { headers, body, path ->
                BetaTooManyConnectorsException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "too_many_listed_tag_values") to
            { headers, body, path ->
                BetaTooManyListedTagValuesException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "too_many_report_groups") to
            { headers, body, path ->
                BetaTooManyReportGroupsException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "too_many_unlisted_tag_values") to
            { headers, body, path ->
                BetaTooManyUnlistedTagValuesException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "tool_name_conflict") to
            { headers, body, path ->
                ToolNameConflictException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "tool_reference_unresolved") to
            { headers, body, path ->
                ToolReferenceUnresolvedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "transcripts_storage_required") to
            { headers, body, path ->
                BetaTranscriptsStorageRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "unknown_tag_key") to
            { headers, body, path ->
                BetaUnknownTagKeyException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "unsupported_charset") to
            { headers, body, path ->
                UnsupportedCharsetException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "unsupported_region") to
            { headers, body, path ->
                BetaUnsupportedRegionException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "user_profile_cleared") to
            { headers, body, path ->
                UserProfileClearedException.builder().headers(headers).body(body).path(path).build()
            },
        (400 to "user_profile_not_found") to
            { headers, body, path ->
                UserProfileNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "user_profile_required") to
            { headers, body, path ->
                UserProfileRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "workspace_api_key_limit_exceeded") to
            { headers, body, path ->
                WorkspaceApiKeyLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "workspace_human_review_disabled") to
            { headers, body, path ->
                WorkspaceHumanReviewDisabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "workspace_member_limit_exceeded") to
            { headers, body, path ->
                WorkspaceMemberLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (400 to "workspace_policy_violation") to
            { headers, body, path ->
                WorkspacePolicyViolationException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (402 to "linked_organization_billing_unavailable") to
            { headers, body, path ->
                LinkedOrganizationBillingUnavailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (402 to "linked_organization_spend_limit_reached") to
            { headers, body, path ->
                LinkedOrganizationSpendLimitReachedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "api_key_requester_unconfirmed") to
            { headers, body, path ->
                ApiKeyRequesterUnconfirmedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "api_key_scope_missing") to
            { headers, body, path ->
                BetaApiKeyScopeMissingException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "cannot_sign_out_managed_member") to
            { headers, body, path ->
                BetaCannotSignOutManagedMemberException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "cannot_sign_out_membership_admin") to
            { headers, body, path ->
                BetaCannotSignOutMembershipAdminException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "cannot_sign_out_owner") to
            { headers, body, path ->
                BetaCannotSignOutOwnerException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "cannot_sign_out_privileged_member") to
            { headers, body, path ->
                BetaCannotSignOutPrivilegedMemberException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "claude_tag_credentials_not_enabled") to
            { headers, body, path ->
                BetaClaudeTagCredentialsNotEnabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "claude_tag_writes_not_enabled") to
            { headers, body, path ->
                BetaClaudeTagWritesNotEnabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "compliance_configuration_restricted") to
            { headers, body, path ->
                BetaComplianceConfigurationRestrictedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "environment_create_disabled") to
            { headers, body, path ->
                BetaEnvironmentCreateDisabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "environment_update_disabled") to
            { headers, body, path ->
                BetaEnvironmentUpdateDisabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "ip_allowlist_changes_disabled") to
            { headers, body, path ->
                BetaIpAllowlistChangesDisabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "ip_not_in_allowed_range") to
            { headers, body, path ->
                BetaIpNotInAllowedRangeException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "linked_billing_required") to
            { headers, body, path ->
                LinkedBillingRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "organization_level_scoped_api_key_required") to
            { headers, body, path ->
                BetaOrganizationLevelScopedApiKeyRequiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "organization_mcp_servers_disabled") to
            { headers, body, path ->
                BetaOrganizationMcpServersDisabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "organization_media_urls_disabled") to
            { headers, body, path ->
                OrganizationMediaUrlsDisabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "remote_sessions_not_enabled") to
            { headers, body, path ->
                BetaRemoteSessionsNotEnabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "sandbox_egress_restricted") to
            { headers, body, path ->
                SandboxEgressRestrictedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "spend_limits_admin_api_writes_not_enabled") to
            { headers, body, path ->
                BetaSpendLimitsAdminApiWritesNotEnabledException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "user_profile_billing_not_authorized") to
            { headers, body, path ->
                UserProfileBillingNotAuthorizedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (403 to "user_profile_not_billable") to
            { headers, body, path ->
                UserProfileNotBillableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (404 to "eligibility_list_file_retired") to
            { headers, body, path ->
                BetaEligibilityListFileRetiredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (404 to "eligibility_list_not_found") to
            { headers, body, path ->
                BetaEligibilityListNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (404 to "environment_not_found") to
            { headers, body, path ->
                BetaEnvironmentNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (404 to "file_expired") to
            { headers, body, path ->
                FileExpiredException.builder().headers(headers).body(body).path(path).build()
            },
        (404 to "rbac_group_managed_settings_not_found") to
            { headers, body, path ->
                BetaRbacGroupManagedSettingsNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (404 to "rbac_group_not_found") to
            { headers, body, path ->
                BetaRbacGroupNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (404 to "rbac_role_not_found") to
            { headers, body, path ->
                RbacRoleNotFoundException.builder().headers(headers).body(body).path(path).build()
            },
        (404 to "slack_channel_set_up_environment_not_found") to
            { headers, body, path ->
                BetaSlackChannelSetUpEnvironmentNotFoundException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (404 to "thread_not_found") to
            { headers, body, path ->
                ThreadNotFoundException.builder().headers(headers).body(body).path(path).build()
            },
        (409 to "concurrent_membership_change") to
            { headers, body, path ->
                ConcurrentMembershipChangeException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "credential_already_exists") to
            { headers, body, path ->
                BetaCredentialAlreadyExistsException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "credential_host_in_use") to
            { headers, body, path ->
                BetaCredentialHostInUseException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "domain_already_exists") to
            { headers, body, path ->
                BetaDomainAlreadyExistsException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "external_key_changed") to
            { headers, body, path ->
                ExternalKeyChangedException.builder().headers(headers).body(body).path(path).build()
            },
        (409 to "gcp_project_controlled_by_another_organization") to
            { headers, body, path ->
                BetaGcpProjectControlledByAnotherOrganizationException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "ip_allowlist_busy") to
            { headers, body, path ->
                BetaIpAllowlistBusyException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "ip_allowlist_version_mismatch") to
            { headers, body, path ->
                BetaIpAllowlistVersionMismatchException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "plugin_name_taken") to
            { headers, body, path ->
                PluginNameTakenException.builder().headers(headers).body(body).path(path).build()
            },
        (409 to "scan_pending") to
            { headers, body, path ->
                ScanPendingException.builder().headers(headers).body(body).path(path).build()
            },
        (409 to "skill_name_taken") to
            { headers, body, path ->
                SkillNameTakenException.builder().headers(headers).body(body).path(path).build()
            },
        (409 to "skill_read_blocked_undecryptable") to
            { headers, body, path ->
                SkillReadBlockedUndecryptableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "slack_channel_set_up_settings_conflict") to
            { headers, body, path ->
                BetaSlackChannelSetUpSettingsConflictException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "storage_already_registered") to
            { headers, body, path ->
                BetaStorageAlreadyRegisteredException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "storage_attached_during_archive") to
            { headers, body, path ->
                StorageAttachedDuringArchiveException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "storage_changed_concurrently") to
            { headers, body, path ->
                BetaStorageChangedConcurrentlyException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (409 to "storage_in_use") to
            { headers, body, path ->
                BetaStorageInUseException.builder().headers(headers).body(body).path(path).build()
            },
        (409 to "workspace_changed_concurrently") to
            { headers, body, path ->
                BetaWorkspaceChangedConcurrentlyException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (412 to "heartbeat_precondition_failed") to
            { headers, body, path ->
                BetaHeartbeatPreconditionFailedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (413 to "request_body_too_large_after_decoding") to
            { headers, body, path ->
                RequestBodyTooLargeAfterDecodingException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (429 to "contract_spend_limit_reached") to
            { headers, body, path ->
                ContractSpendLimitReachedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (429 to "enforced_spend_limit_reached") to
            { headers, body, path ->
                EnforcedSpendLimitReachedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (429 to "ramp_limit_exceeded") to
            { headers, body, path ->
                RampLimitExceededException.builder().headers(headers).body(body).path(path).build()
            },
        (429 to "schema_compilation_rate_limit_exceeded") to
            { headers, body, path ->
                SchemaCompilationRateLimitExceededException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (503 to "authorization_check_unavailable") to
            { headers, body, path ->
                BetaAuthorizationCheckUnavailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (503 to "block_not_recorded") to
            { headers, body, path ->
                BetaBlockNotRecordedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (503 to "block_not_removed") to
            { headers, body, path ->
                BetaBlockNotRemovedException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (503 to "change_outcome_unknown") to
            { headers, body, path ->
                ChangeOutcomeUnknownException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (503 to "cmek_context_unavailable") to
            { headers, body, path ->
                CmekContextUnavailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (503 to "cmek_key_unreachable") to
            { headers, body, path ->
                CmekKeyUnreachableException.builder().headers(headers).body(body).path(path).build()
            },
        (503 to "registration_pending") to
            { headers, body, path ->
                RegistrationPendingException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (503 to "storage_not_ready") to
            { headers, body, path ->
                StorageNotReadyException.builder().headers(headers).body(body).path(path).build()
            },
        (503 to "workspace_created_incomplete") to
            { headers, body, path ->
                WorkspaceCreatedIncompleteException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (529 to "compaction_unavailable") to
            { headers, body, path ->
                CompactionUnavailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
        (529 to "resumption_token_check_unavailable") to
            { headers, body, path ->
                BetaResumptionTokenCheckUnavailableException.builder()
                    .headers(headers)
                    .body(body)
                    .path(path)
                    .build()
            },
    )

private class DetailsPrettyPrinter : DefaultPrettyPrinter() {

    init {
        val indenter = DefaultIndenter("  ", "\n")
        indentObjectsWith(indenter)
        indentArraysWith(indenter)
    }

    override fun createInstance() = DetailsPrettyPrinter()

    override fun writeObjectFieldValueSeparator(g: JsonGenerator) = g.writeRaw(": ")
}

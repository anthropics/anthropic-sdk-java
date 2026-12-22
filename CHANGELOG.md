# Changelog

## [3.27.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.26.0...v3.27.0) (2026-12-22)

### Features

* **api:** add schema_enforcement_failed to the beta stop_details types
* **api:** add support for Claude Tag Bundle credentials and domains
* **api:** add support for creating and renaming Claude Tag Bundles
* **api:** add support for resumption and server timeouts

  Send the `resumption-2026-10-08` beta and enable `resumption` to continue a response that stopped at a limit. `server_timeout_minutes` sets how long the server works on a request. In the beta types, `stop_details` is now a union, so check its type before reading a refusal's fields.

* **api:** return the `BetaStopDetails` union from `stopDetails()` on beta messages

  Rebuild any library that was built against an earlier version and reads `stopDetails()` on a beta message, or it can throw `ClassCastException`. To read a refusal's category:

  ```java
  message.stopDetails().flatMap(BetaStopDetails::refusal).flatMap(BetaRefusalStopDetails::category)
  ```

* **client:** add BetaAutoResumeInterceptor, which resumes a turn that stops early
* **threads:** resume a turn from its token


### Bug Fixes

* **client:** keep the request's betas on Vertex with BetaRefusalFallbackInterceptor
* **threads:** end a turn as soon as its stream fails with a network or API error
* **threads:** send a `container` set as raw JSON instead of throwing
* **tools:** continue a paused turn before a new tool runner sends tool changes or a compaction


### Chores

* **docs:** describe how analytics reports round date ranges
* **internal:** derive the services of the Foundry client from the config


### Documentation

* **api:** describe who can set Workspace safeguards_storage to none
* **api:** say when analytics reports withhold a former member's email address
* use Claude Opus 5.6 and Sonnet 5.6 in examples

## [3.26.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.25.0...v3.26.0) (2026-12-21)

### Features

* **api:** add claude-opus-5-6, claude-sonnet-5-6, the schema_enforcement_failed stop reason, and thinking titles (beta)
* **api:** add resource-named ID fields to more delete responses and deprecate `id`
* **api:** add support for Academy enrollments
* **api:** add the cmek_not_approved error code to message creation
* **api:** remove the endpoint that deletes Admin API keys


### Bug Fixes

* **aws:** resolve the region from the chosen profile, and let Bedrock Mantle start from a base URL without a region


### Documentation

* **api:** note that adjacent AI research can trigger frontier_llm refusals
* **api:** say which credentials can read a compliance review item
* **api:** update the frontier_llm refusal category description

## [3.25.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.24.0...v3.25.0) (2026-12-18)

### Features

* **api:** add Claude Science to the product filter of the usage and cost reports
* **api:** add connector file upload and download counts to user analytics
* **api:** add images in MCP tool results

  Send `mcp-client-2026-11-21` in place of earlier MCP beta headers. In the beta types, the items of `mcp_tool_result` content are now text or image blocks, so code that assumes text needs to check each item's type.

* **api:** add none to Workspace safeguards_storage for zero data retention
* **api:** add resource-named ID fields to Claude Tag delete responses and deprecate `id`
* **api:** add the schema_compilation_rate_limit_exceeded error code


### Bug Fixes

* **api:** declare organization_mcp_servers_disabled and organization_media_urls_disabled as 403 errors
* **client:** load profile credentials on interrupted threads on Java 11+


### Chores

* **internal:** remove unreleased code
* **internal:** use newer TLS and SSH settings in the dev container
* **internal:** use newer TLS settings in the dev container


### Documentation

* **api:** attaching safeguards storage turns retention on with zero data retention

## [3.24.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.23.0...v3.24.0) (2026-12-16)

### Features

* **api:** add each user's tagged request count to the analytics users report
* **api:** add organization_mcp_servers_disabled and organization_media_urls_disabled error codes
* **bedrock:** support token counting on the Bedrock client


### Bug Fixes

* **client:** shut down default executors of garbage collected clients
* **client:** support JSON strings longer than 20 million characters
* **mcp:** fix MCP clients failing to start in Maven apps

  `anthropic-java-mcp` now depends on `jackson-annotations` 2.21. If your `pom.xml` lists `anthropic-java-core` before `anthropic-java-mcp`, add `jackson-annotations` 2.21 to it as well.


### Chores

* **api:** deprecate five webhook event types that are never sent
* **api:** remove deprecated beta header values

  Delete `message-batches-2024-09-24`, `prompt-caching-2024-07-31`, `pdfs-2024-09-25`, `token-counting-2024-11-01`, `token-efficient-tools-2025-02-19`, `extended-cache-ttl-2025-04-11`, `cache-diagnosis-2026-04-07` and `ce-user-management-2026-07-13` from your requests. `files-api-2025-04-14` and `skills-2025-10-02` select the beta response shapes, so pass them as strings until you have followed the [Files API](https://platform.claude.com/docs/en/build-with-claude/files#migrate-from-files-api-2025-04-14) and [Skills](https://platform.claude.com/docs/en/build-with-claude/skills-guide#migrate-from-skills-2025-10-02) migration guides.

* **deps:** keep jackson-annotations at 2.18.13 in the core module
* **docs:** clarify sandbox, skill and S3 descriptions on Amazon Bedrock
* **docs:** reword the transcripts_storage_required error description
* **internal:** add file system and process modules
* **internal:** refuse unknown message endpoints on cloud platform clients


### Refactors

* **credentials:** read credential and config files through the internal file system module

  A credentials file is now refused if its group or other users can access it. A config file is refused if they can write it, and the group can by default (mode 0664) where the umask is 002. Either one is refused if it belongs to another user who is not root. A refused file throws an `AnthropicException`, except that a refused cache of federation tokens is replaced. An identity token file that cannot be read, or a credentials file that cannot be written, now throws an `AnthropicIoException` instead of an `IOException`. A profile name may now contain two dots in a row, and a name in `active_config` that cannot be a file name now throws.

## [3.23.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.22.0...v3.23.0) (2026-12-16)

### Features

* **api:** add IAM user and root user caller types for Amazon Bedrock
* **api:** add plugin IDs to organization plugin analytics
* **api:** add support for telemetry destinations outside beta
* **api:** remove deprecated fields from beta telemetry destinations

  The beta telemetry destinations resource no longer sends a beta value by default and has the same fields as the generally available API.

  Read `last_error`, `last_error_at` and `last_success_at` under `delivery_health.traces` instead of directly under `delivery_health`. The API's response to a delete has `telemetry_destination_id` instead of `id`.


### Bug Fixes

* **api:** hide a webhook's new URL in debug output
* **client:** correct the token usage reported for server-side and streamed fallbacks, including on OpenTelemetry spans
* **client:** make equal JSON numbers of different types compare equal
* **client:** reach hosts over IPv6 when connecting over IPv4 fails
* **client:** stop processes sharing one login from refreshing each other's tokens in a loop
* **deps:** depend on Jackson 2.18.12 for its security fixes

  Jackson 2.19 no longer gets security fixes. If your app needs a newer Jackson, depend on it directly.

* **deps:** depend on Jackson 2.18.13 for its security fixes


### Chores

* **docs:** clarify when Compliance Access Keys are accepted
* **docs:** describe plugin retry codes, scan findings and rate limits
* **docs:** name flat fees as a case where the Analytics API model field is null
* **docs:** update field descriptions for Amazon Bedrock
* **docs:** use us-east-1 in the External Storage region examples
* **internal:** generate the platform clients
* **internal:** move comments to their own lines
* **internal:** update code owners


### Documentation

* **api:** clarify compaction block descriptions

## [3.22.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.21.0...v3.22.0) (2026-12-14)

### Features

* **api:** add `skill_id`, `message_batch_id` and similar fields to delete responses and deprecate their `id`
* **api:** add allow_on_chats_and_sessions to Project tag keys
* **api:** add chat and session tags to the usage and cost reports
* **api:** add Claude Meetings to the product filter of the usage and cost reports
* **api:** add named resource IDs such as session_id to webhook event data and deprecate data.id
* **api:** add read-only repositories to Claude Tag Bundles
* **api:** add support for plugins and plugin marketplaces outside beta

  The beta plugins methods and commands no longer send the
  ce-plugins-2026-09-01 beta header, which the API no longer needs.

  In the SDK libraries, for beta callers: the errors and details types for
  plugin_name_taken, registration_pending, scan_failed, scan_pending,
  skill_name_taken and unsupported_charset lose their Beta prefix and move out of
  the beta namespace. Plugin types that were nested under each use are now shared
  named types. An installation setting's target no longer has an
  organization_member variant. Names for the gitlab
  marketplace source and the cli component type now follow each language's
  spelling of GitLab and CLI.

  content_scan.reason is now an enum, and its values change from kebab-case to
  snake_case: credential-exposure becomes credential_exposure. Code that
  compares the old strings stops matching, with no error.

  In the SDK libraries and the CLI, the beta method and command that write a
  plugin's installation setting are renamed from set to update, the name they
  have outside beta.

  Names with the word sha now follow each language's spelling of SHA: commit_sha
  and last_sync_read_sha on plugin marketplaces, and sha on the beta Managed
  Agents commit checkout.

* **api:** add telemetry_destination_id to the telemetry destination delete response and deprecate id
* **api:** filter the API key list by type and principal, list Admin API keys, and add `key_type`
* **api:** read, update and delete Admin API keys
* **client:** add the refusal category to OpenTelemetry spans


### Bug Fixes

* **api:** accept null traces when creating telemetry destinations
* **api:** document the storage_quota_exceeded error on Skills uploads
* **client:** encode path segments in `HttpRequest.url()` as they are sent
* **client:** keep header values such as API keys out of header errors


### Performance Improvements

* **client:** build JSON string values without a mapper round trip


### Chores

* **docs:** clarify when thinking deltas include estimated_tokens
* **internal:** use newer TLS settings in the dev container

## [3.21.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.20.0...v3.21.0) (2026-12-10)

### Features

* **api:** add the mcp_server_name_invalid error code
* **api:** report automatic approvals of spend-limit increases


### Chores

* **api:** deprecate three delivery_health fields on telemetry destinations

## [3.20.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.19.0...v3.20.0) (2026-12-10)

### Features

* **api:** add claude.ai Project filtering and grouping to the usage and cost reports
* **api:** add delivery_health.traces to beta telemetry destinations
* **api:** add Project tag filtering and grouping to the usage and cost reports
* **api:** add support for Project tags in the Admin API


### Bug Fixes

* **client:** record the created resource's ID on spans for union responses
* **client:** stop resending a proxy password that the proxy refused
* **streaming:** don't throw on content blocks and citations of a type newer than the SDK


### Chores

* **docs:** clarify plugin usage and unified chat counts in analytics
* **docs:** correct the descriptions of plugin warnings and `reach`

  A warning in a marketplace validation report can be a note that leaves nothing out of the plugin. The descriptions no longer say that every warning is something left out.

  A shell command marked with `!` in the text of a plugin's skills or commands can make the plugin's `reach` `privileged`. The description of `reach` now says so.

* **docs:** simplify descriptions of analytics counts
* **docs:** state the 456-day limit on how far back usage reports can start
* **docs:** update the example message response
* **internal:** check dependency hashes in releases and scripts/lock
* **internal:** support per-branch baselines in breaking change detection
* **internal:** tell reviewers how public names are cased


### Documentation

* **api:** clarify when linked_billing_required is returned


### Refactors

* **client:** simplify the OkHttp client builders

## [3.19.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.18.0...v3.19.0) (2026-12-09)

### Features

* **api:** add async tools and Managed Agents custom tool policies

  Adds `status` on tool results, the `wait_20261101` tool and `capabilities.async_tools`. Managed Agents gains `async_tools` on sessions and deployments, and `permission_policy` on custom tools.

* **api:** add Claude Tag Bundle repositories and plugins endpoints
* **api:** add compliance_api_in_use error for compliance settings updates
* **api:** add Connectors, Connector Requests and Connector Request Blocks to the Admin API
* **api:** add cryptanalysis refusal category
* **api:** add error codes for JSON value and document text limits
* **api:** add session error types for images and documents that an agent went on without
* **api:** add support for reading and replacing the IP allowlist
* **api:** add the baa_confirmation_required error to workspace create and update
* **api:** add the inference_geo_required error code to messages
* **api:** add the linked_billing_required error code
* **api:** add the media_download_failed and media_processing_failed error codes
* **api:** name the compliance review case action refusal
* **client:** abort the HTTP request when its future is canceled

  Canceling the `CompletableFuture` of an asynchronous API method now aborts the request in flight, sends no further retry, and closes a response that still arrives. Before, the request ran to completion in the background. Canceling a future derived from it does the same, and so does closing an `AsyncStreamResponse` or `AutoPagerAsync` that still waits for its response. This needs Java 9 or later. `orTimeout` and `completeExceptionally` still leave the request running.

* **client:** call onComplete when an async stream is closed early

  A handler's `onComplete` is now also called when the `AsyncStreamResponse` is closed before its response arrives. Canceling the future of `onCompleteFuture()` now closes the `AsyncStreamResponse` or `AutoPagerAsync`. Before, it ran on to its end.

* **client:** end a message thread's turn when its future is canceled

  Canceling the future that `send` returns on a `BetaMessageThreadAsync` or `StructuredBetaMessageThreadAsync` now ends the turn. So does closing the stream of `sendStreaming` before its response arrives. The messages that the turn added are dropped from the thread's `messages()`, and the next turn can be sent right away, unless the reply arrives at the same moment. Before, the turn stayed in progress until the response arrived, and the thread recorded the reply. This needs Java 9 or later.


### Bug Fixes

* **client:** abort a refusal fallback request when its async stream is closed

  Closing an `AsyncStreamResponse` while `BetaRefusalFallbackInterceptor` waits for a fallback model's response now aborts that request. Before, the request stayed open, and `close()` blocked until its response arrived.

* **client:** fail async calls that are waiting to retry when the client is closed
* **client:** keep going when the federation token cache can't be written

  With a workload identity federation profile, every request failed when the SDK couldn't save the exchanged token under the config folder, as in a read-only or non-root container. The client now uses the token it holds in memory, and each process makes its own exchange.

* **client:** keep the login's scope and account details on token refresh
* **client:** keep the received type of content blocks in toParam()
* **client:** keep unknown content block fields when calling toParam()
* **client:** report an incompatible Jackson version instead of crashing
* **client:** stop cutting off healthy streams after 10 minutes
* **google-cloud:** send compliance routes to the organization endpoint
* **threads:** keep threading when `thread_not_found` follows a change to the request


### Chores

* **api:** remove retired Claude Mythos Preview model
* **docs:** add deprecation messages to deprecated fields
* **docs:** clarify what the Analytics file count includes
* **docs:** clarify when a plugin's skill name is already taken
* **docs:** drop workspace removal advice from telemetry destinations
* **docs:** say that Managed Agents keeps queued messages after an error
* **docs:** show successful tool results and valid citations in samples
* **docs:** use valid dates in Analytics API examples
* **internal:** derive the future of a traced call from its request
* **internal:** reuse one helper for failed response reads
* **tests:** remove a test of canceling a message thread's future


### Documentation

* **api:** list the supported order_by values for the analytics endpoints
* **api:** name the action that a compliance review case records
* **api:** say what to check when storage_not_ready lasts
* name the current permission for detaching External Storage

## [3.18.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.17.0...v3.18.0) (2026-12-07)

### Features

* **api:** add plugin_id to organization skills analytics
* **api:** add policy attestations and eligibility lists to beta user profiles

  The beta user profiles resource no longer sends a beta value by default and has the same fields as the generally available resource, plus policy_attestations. It keeps the enrollment URL method.

  Added: policy_attestations, eligibility list methods (list, retrieve, download), programs, enforcement_status, enforcement_actions and a filter on enforcement status when listing.

  Removed: trust_grants and its type, external_id and external_user_onboarded_at. Use programs, external_user_details.reference_id and external_user_details.onboarded_at.

  To read or write policy_attestations, pass the beta value platform-efs-attestation-2026-11-05. Each value is an object, or null to withdraw it. The eligibility list methods send that beta value themselves. Passing user-profiles-2026-08-18 or user-profiles-2026-09-04 returns that older format, which these types do not describe.

* **api:** add storage_capacity_reached error code on workspaces
* **api:** add typed errors for the eligibility list methods
* **api:** add user_profile_ids filter to list workspaces


### Bug Fixes

* **api:** mark more credentials and credential-bearing URLs as sensitive

  Covers webhook endpoint URLs and signing secrets, the organization tunnel token, the self-hosted work secret, the Messages MCP server URL and token, and user profile URLs.

* **client:** accept every known server tool name when validating a server tool use block
* **client:** keep base URL passwords out of logs and HttpRequest.toString
* **client:** retry when the connection drops part-way through a response

  A connection that drops while a call reads the response body used to throw `AnthropicInvalidDataException` at once.
  The request is now sent again, as after other connection errors and within `maxRetries`, and once retries run out the call throws `AnthropicIoException` with the original `IOException` as its cause, so catch that instead.
  This can repeat a POST that already succeeded, because the response that was cut may have been a 2xx; set `maxRetries(0)` on the client builder to turn it off.
  The request is not sent again when the response has `X-Should-Retry: false`, or for a response read through `withRawResponse()`, a stream or a binary response.
  For a response from `withRawResponse()`, `parse()` throws `AnthropicIoException` too when the body drops.

* **client:** send unknown union variants back from toParam()
* **client:** throw AnthropicIoException when a response body read drops

  When the connection dropped while the body was read, `HttpResponse.json()` threw `AnthropicInvalidDataException` and `HttpResponse.buffered()` threw an `IOException`. Both now throw `AnthropicIoException` with the original exception as its cause.

* **client:** throw AnthropicIoException when the connection drops while fetching AWS or Google credentials

  A connection that failed while the AWS or Google library fetched credentials threw that library's exception, or an `IllegalStateException` from `fromEnv()`. It now throws `AnthropicIoException` with the original exception as its cause, and the request is retried like after any other connection failure.

  A refusal, such as bad credentials or a missing profile, throws what it did before.

* **client:** throw AnthropicIoException when the connection drops while reading a token response

  Token requests for Workload Identity Federation and OAuth profiles threw an `IOException`. They now throw `AnthropicIoException` with the original exception as its cause.

  A token response that is cut off after an error status now throws the exception for that status and isn't retried.

* **helpers:** fold compaction_delta into the replayed compaction block
* **pagination:** auto-paging continues past an empty page while last_id is set


### Chores

* **docs:** clarify that a service account's roles limit its org:admin token
* **docs:** clarify when a user profile can be deleted
* **docs:** correct the availability note on the project usage endpoint
* **docs:** reword Claude Code managed settings descriptions
* **docs:** update telemetry destination descriptions
* **internal:** build each request before sending it
* **internal:** use Debian 13 and Java 21 in the dev container
* **tests:** use the API examples' values for maps of any values in generated tests


### Documentation

* **api:** say which user a compliance review item's actor names

## [3.17.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.16.0...v3.17.0) (2026-12-03)

### Features

* **api:** add the beta analytics list of projects in the new projects experience
* **api:** add the organization_url_fetch_disabled error code


### Bug Fixes

* **client:** hide secret values in toString()

  A property that the API marks as sensitive now prints `REDACTED` in `toString()`. Read its value with the getter.

* **client:** name the host, cause and timeout in connection error messages
* **client:** use the API's error message, not the whole response body, as the error message

  The message also shows the path of the request that was sent. On a client that changes the path after the SDK builds the request, such as a client for Amazon Bedrock or Vertex AI, that is the path that was called.


### Performance Improvements

* **client:** parse timestamps without throwing exceptions first
* **client:** speed up decoding of streamed events and other unions
* **client:** speed up decoding of unions with many variants


### Chores

* **docs:** clarify what a federation rule's match must contain
* **docs:** update example request bodies
* **docs:** use example.com in example email addresses
* **internal:** add this repository's review rules
* **tests:** check the path in the errors of the Bedrock and Vertex backends


### Documentation

* **api:** clarify that max_tokens applies to each model call
* **api:** clarify when SCIM-provisioned RBAC groups can be changed
* **api:** say to retry storage_not_ready in a minute

## [3.16.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.15.0...v3.16.0) (2026-12-01)

### Features

* **api:** add support for Claude Managed Agents on Amazon Bedrock
* **api:** add the storage_not_ready error code


### Performance Improvements

* **client:** derive the JSON schema of an output or tool class only once

## [3.15.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.14.0...v3.15.0) (2026-11-30)

### Features

* **api:** add api_key_requester_unconfirmed error code to the Admin API
* **api:** add error codes for cost report size limits
* **api:** add the user_profile_cleared error code to workspace updates


### Bug Fixes

* **internal:** keep large union deserializers within the JVM method size limit


### Chores

* **api:** remove retired Claude Sonnet 4.5 models
* **docs:** clarify which speed needs the fast mode beta header
* **docs:** explain the compliance review policy category values

## [3.14.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.13.0...v3.14.0) (2026-11-24)

### Features

* **api:** add a shorthand for a federation rule's service account target
* **api:** add Google-managed data controls for Google Cloud projects
* **api:** add Google-managed data controls for user profiles
* **api:** add support for compliance review cases, notices, and items


### Chores

* **docs:** name both causes of the tool use limit error
* **docs:** update example workspace and API key IDs

## [3.13.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.12.0...v3.13.0) (2026-11-23)

### Features

* **api:** add an error code to Message Batches creation
* **api:** add External Storage to the Admin API beta
* **api:** add webhook events for external storage failure and recovery
* **bedrock:** support a custom base URL

  `BedrockBackend` always sent requests to `https://bedrock-runtime.<region>.amazonaws.com`. Set `BedrockBackend.builder().baseUrl(...)`, or the `ANTHROPIC_BEDROCK_BASE_URL` environment variable with `fromEnv()`, to send them elsewhere, such as to a VPC interface endpoint. Requests are still signed for the configured region.


### Bug Fixes

* **api:** use 64-bit integers for Managed Agents usage token counts
* **client:** keep a tool block's input when it streams without deltas
* **client:** keep fields that accept any JSON when calling toParam()


### Chores

* **api:** mark Claude Opus 4.5 as deprecated (end-of-life January 22, 2027)
* **docs:** clarify when plugin archive downloads are recorded and who gave a share
* **docs:** correct organization-type notes in usage and cost reports
* **docs:** describe the user profile endpoints and link to the guide
* **docs:** use realistic example values in more request bodies
* **internal:** remove lint suppressions that are no longer needed
* **tests:** cancel the traced future directly in the spans test
* **tests:** cover a response that arrives after its future is done


### Documentation

* **api:** shorten the human_review description

## [3.12.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.11.0...v3.12.0) (2026-11-20)

### Features

* **api:** add the image_dimensions_too_large error code
* **client:** add completionExecutor option and run async work on it

  Async requests, and callbacks chained onto the futures they return, now run on a dedicated pool of up to 64 threads instead of the HTTP client's threads or the common pool. If your callbacks block, pass your own executor with `completionExecutor`. When all 64 threads are busy, work runs in the thread that submits it, which can be the thread that made the call. An async call still in flight when the client is closed now fails with `RejectedExecutionException`.


### Bug Fixes

* **bedrock:** send the user profile ID in the request body

  Amazon Bedrock reads `user_profile_id` from the request body and ignores the `anthropic-user-profile-id` header, so a profile ID given to `BedrockBackend` was not applied. `BedrockBackend` now moves it into the body of Messages requests and no longer sends the header. A `user_profile_id` already in the body takes priority over the header.

  Some models on Bedrock do not support user profiles. A request to one of them with a profile ID now fails with a 400 error; before, the ID was ignored. Leave the ID off requests to those models.

* **client:** run credential work on the completion executor


### Chores

* **api:** change the POM name from Anthropic API to Claude API

  The group and artifact IDs don't change.

* **docs:** clarify billing_policy in batches and two billing errors
* **internal:** lint against async stages that run on the common pool

## [3.11.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.10.0...v3.11.0) (2026-11-19)

### Features

* **api:** add Claude Code managed settings to the Admin API
* **api:** add the sandbox_egress_restricted error to Admin API plugin methods


### Chores

* **docs:** explain how the input-token rate limit types differ
* **docs:** name Claude Security in the usage and cost report descriptions
* **docs:** note that a Google Cloud external key's provider and key_name can't be changed


### Build System

* pack license files into jars in a fixed order

## [3.10.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.9.0...v3.10.0) (2026-11-17)

### Features

* **api:** add beta support for the billing_policy request parameter
* **api:** add contract_spend_limit_reached error code to messages
* **api:** add error codes for linked billing refusals
* **api:** add the user_profile_billing_not_authorized error code
* **api:** add webhook events for external key failure and recovery


### Bug Fixes

* **client:** keep a map's nulls in JsonValue.from

  `JsonValue.from` left out every `null` inside a `Map`, at any depth, and now keeps it, so the `null` is sent. If your map holds a `null` that means "not given", leave that key out instead.


### Chores

* **docs:** clarify which AWS KMS keys a workspace can use on Claude Platform on AWS
* **docs:** clarify which credential work get, update and list accept
* **docs:** clarify which uploads a plugin pin holds back
* **docs:** note that a plugin scan's reason also covers errored scans

  `content_scan.reason` on an errored scan now says why there is no verdict. It is not a security finding, so code that treats any `reason` as a concern should also check `status`.

* **internal:** give Gradle and the Kotlin compiler daemon more heap

## [3.9.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.8.0...v3.9.0) (2026-11-16)

### Features

* **api:** add source and error codes to the RBAC Role read endpoints
* **api:** add Update Bundle, which sets a Claude Tag Bundle's instructions, and return instructions on Bundle


### Bug Fixes

* **vertex:** request the cloud-platform scope for default credentials


### Chores

* **api:** deprecate old beta header values

  The API still accepts these values, but a later release removes them from the SDKs. Delete `prompt-caching-2024-07-31`, `pdfs-2024-09-25`, `token-counting-2024-11-01`, `token-efficient-tools-2025-02-19`, `extended-cache-ttl-2025-04-11`, `cache-diagnosis-2026-04-07` and `ce-user-management-2026-07-13` from your requests. `files-api-2025-04-14` and `skills-2025-10-02` select the beta response shapes, so follow the Files API and Skills migration guides before you delete them.

  In C#, the `AnthropicBeta` enum's members have new numbers, so code compiled against an earlier SDK version sends a different beta value, with no error, until you rebuild it.

* **api:** stop sending an old beta header on batch requests

  `beta.messages.batches` no longer sends `message-batches-2024-09-24`, which the API doesn't need. If your client sets a default `anthropic-beta` header, these requests now send it, where in some SDKs the old value replaced it. The API still accepts the old value. If you set it yourself, delete it: a later release removes it from the SDKs.

* **docs:** add an example value for the workspace name
* **docs:** clarify data_refreshed_at on usage and cost reports
* **docs:** clarify when the auto permission policy denies a tool call
* **docs:** clarify which workspaces an external key can be attached to
* **docs:** recommend multiagent_20261001 over the coordinator type
* **docs:** remove note that a page of plugin shares may be short
* **docs:** say when organization_id is required on plugin reads
* **internal:** format all Kotlin files in one ktfmt process


### Build System

* keep docs links to JDK and Kotlin types when built offline

## [3.8.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.7.0...v3.8.0) (2026-11-10)

### Features

* **api:** add Claude Tag metrics to the analytics summaries and users reports
* **api:** add reply_mode to Claude Tag Slack channel settings


### Bug Fixes

* **client:** quote the whole Bedrock, Vertex or Google Cloud path value in the dot-segment error, so "..;x" is no longer reported as ".."
* **vertex:** send ";" in the model as "%3B", so a server that drops ";" and what follows it keeps the method name


### Chores

* **docs:** clarify display_name for RBAC Roles created by Anthropic
* **docs:** clarify plugin delete and skill name conflict descriptions
* **docs:** clarify when to omit user_profile_id on external keys
* **docs:** note that a page of plugin shares may be short or empty
* **docs:** note that Claude Tag settings accept self-hosted runner pools
* **docs:** update model descriptions
* **tests:** keep empty arrays and nulls from API examples in generated tests


### Documentation

* **examples:** show multiagent when creating a Managed Agents agent

## [3.7.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.6.0...v3.7.0) (2026-11-09)

### Features

* **api:** accept user_profile.program_status_updated on organization webhook endpoints
* **api:** add claude-fable-5-2 and claude-mythos-5-2
* **api:** add parent organization filtering and grouping to the usage and cost reports
* **api:** add the sandbox_egress_restricted error to Admin API write methods
* **api:** add the user_profile.program_status_updated webhook event


### Bug Fixes

* **api:** type the per-user analytics report actor as a union


### Chores

* **api:** remove some error detail types and update descriptions
* **ci:** add one ci check that passes when the other CI jobs pass
* **docs:** say when a work heartbeat does not compare its value
* **docs:** update model descriptions


### Documentation

* name the right class in the JsonNull.of() doc comment

## [3.6.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.5.0...v3.6.0) (2026-11-05)

### Features

* **api:** add error code for ramp limit errors
* **api:** add error codes for External Key validation failures
* **api:** add support for signing organization members out everywhere


### Chores

* **docs:** describe the type and message of API errors
* **internal:** generate OpenTelemetry span attribute reads from config
* **internal:** tell contributors when a runtime type check belongs


### Documentation

* **client:** describe the type, message, code and details of API errors
* **client:** list each method's errors without their descriptions

## [3.5.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.4.0...v3.5.0) (2026-11-04)

### Features

* **api:** add error details types and new error type values
* **api:** add ids filter to list workspaces
* **client:** add exception classes for HTTP statuses and API error codes, and errorCode(), errorDetails(), type() and apiMessage() on AnthropicServiceException; 408, 409, 412, 413, 431 and 499 now throw their own classes, no longer UnexpectedStatusCodeException
* **client:** add requestId() and workspaceId() to AnthropicServiceException


### Bug Fixes

* **api:** move some error details types to the resource they describe
* **aws:** accept `ANTHROPIC_AWS_BASE_URL` without a region in `fromEnv()`
* **bedrock,vertex:** throw when the Bedrock model ID or the Vertex project or region is empty, "." or ".." instead of sending the request to a different URL
* **client:** percent-encode [ and ] in path parameters
* **client:** reject ..;x, .;x and ;x in path parameters
* **client:** throw when a Bedrock, Vertex or Google Cloud path value is empty, "." or ".." before its first ";", and send ";" unescaped in the Google Cloud base URL
* **google-cloud:** percent-encode the project, location and workspace ID in the base URL, and throw when one of them is empty, "." or ".."
* **vertex:** throw when the model is empty instead of sending the request to "/models/:rawPredict"


### Chores

* **api:** update example values for pattern-constrained string fields
* **docs:** clarify plugin reach values
* **docs:** clarify plugin version description and plugin reach
* **docs:** clarify plugin version description length
* **docs:** clarify some API field descriptions
* **docs:** clarify three error descriptions
* **docs:** clarify which blocks to send back around a fallback block
* **docs:** correct Claude Tag direct message notes in usage reports
* **docs:** reword Dream and RBAC role permission descriptions
* **docs:** update the telemetry destination headers description
* **docs:** use the Claude Platform name in analytics filter docs
* **internal:** accept changelog entry files in the changelog check
* **internal:** move an error body helper into the core utilities


### Documentation

* **api:** show each field's own description for `speed`

## [3.4.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.3.0...v3.4.0) (2026-11-02)

### Features

* **api:** add GA methods for analytics, spend limits and RBAC
* **api:** add named beta types for unified metrics and RBAC delete responses
* **api:** add shared analytics order and increase request actor types
* **api:** add tool_use_limit_reached_error and compaction_limit_reached_error session error types
* **api:** add types for analytics group_by and spend limit period filters
* **api:** add user_profile_id to External Keys and Workspaces


### Bug Fixes

* **api:** make spend_limit nullable in the spend limit increase request approve response
* **api:** require always-sent analytics fields and drop the unused project product field


### Chores

* **ci:** remove unused build upload steps
* **docs:** clarify the Slack channel id description
* **docs:** clarify what disabling the Compliance API stops
* **docs:** clarify what the capability_access_all role action grants
* **docs:** link Dreams model fields to the supported models section
* **docs:** update example user ID in Admin API examples
* **internal:** add a section for each repository's own review rules
* **internal:** cover an async call canceled before its span starts
* **internal:** wait for the request of the canceled call test to reach the server

### Documentation

* add a description to the AnthropicBeta type
* **examples:** use current model IDs
* link to the SDK documentation instead of removed README sections

## [3.3.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.2.0...v3.3.0) (2026-10-23)

### Features

* **api:** add Claude Tag endpoints for Claude Enterprise organizations
* **client:** make StreamResponse iterable


### Bug Fixes

* **client:** hide the webhook secret in UnwrapWebhookParams.toString()
* **client:** link error messages and doc comments to the SDK documentation
* **google-cloud:** send user profiles requests to the organization endpoint


### Chores

* **client:** stop sending query params hardcoded in endpoint paths
* **docs:** fix the usage and cost report examples' token total and data_refreshed_at
* **docs:** improve the descriptions of the code execution tool and its encrypted results
* **docs:** reword work queue, skill and external key descriptions
* **docs:** update descriptions of the per-user usage and cost reports
* **internal:** carry endpoint path query params to the request layer
* **internal:** check the repository by owner and public name in workflows
* **internal:** give the compiler daemon more heap
* **internal:** let other modules read the route qualifiers
* **internal:** lint environment variable reads outside fromEnv()
* **internal:** read the beta route qualifier instead of the beta=true query
* **internal:** remove preview build upload from CI
* **internal:** stop expecting the beta query param in tests


### Documentation

* **google-cloud:** update the product name
* update the README and the example request

## [3.2.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.1.0...v3.2.0) (2026-10-23)

### Features

* **api:** add support for message threads
* **api:** add usage and cost reports by dimension, mark older reports legacy


### Bug Fixes

* **client:** write oauth_token as the credentials file type
* **tools:** leave the message being handled out of the tool runner's params()
* **tools:** send the params given to the tool runner's setNextParams() unchanged, without running tools


### Chores

* **ci:** update the runner label for internal CI jobs
* **docs:** clarify plugin content scan and validation descriptions
* **docs:** clarify plugin served_version_pinned and updated_at
* **docs:** fix usage and cost report examples and ending_at docs
* **docs:** rate limit model lists vary by organization and workspace
* **docs:** update model line example
* **tests:** use shorter example values for strings that match a pattern

## [3.1.0](https://github.com/anthropics/anthropic-sdk-java/compare/v3.0.0...v3.1.0) (2026-10-21)

### Features

* **api:** add enforcement status, actions and filter to user profiles
* **client:** add GraalVM native image support

## [3.0.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.75.0...v3.0.0) (2026-10-21)

### ⚠ BREAKING CHANGES

* **api:** add support for new API version 2026-10-21

### Features

* **api:** add a workspace_id filter and the usage_tier scope type to list spend limits
* **api:** add support for new API version 2026-10-21


### Documentation

* **api:** remove outdated system role note from messages description

## [2.75.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.74.0...v2.75.0) (2026-10-20)

### Features

* **api:** add org webhook endpoints and user profile enforcement events


### Chores

* **ci:** run the changelog check on a standard runner
* **internal:** remove an unused entry from the detekt baseline

## [2.74.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.73.0...v2.74.0) (2026-10-20)

### Features

* **api:** add data_refreshed_at and has_more to analytics report pages
* **api:** add workspace rate-limit updates to the Admin API
* **api:** make User Profiles generally available
* **client:** yield server-sent events with unrecognized event names
* **google-cloud:** use the v1 endpoints and add the organization endpoint


### Bug Fixes

* **client:** treat x-amz-security-token as a sensitive header


### Chores

* **ci:** skip the changelog check on draft pull requests
* **docs:** add credential expiry descriptions to the Managed Agents API reference
* **docs:** add Messages API request descriptions
* **docs:** correct plugin manifest_version and reach descriptions
* **docs:** improve Managed Agents memory store descriptions
* **docs:** improve Managed Agents vault and credential descriptions
* **internal:** check constructor properties in the custom lint rules
* **tests:** declare the client once per service test class

## [2.73.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.72.0...v2.73.0) (2026-10-15)

### Features

* **api:** add between_tools to thinking types in model capabilities
* **api:** add the speed parameter and usage.speed to Messages
* **api:** return a Console organization's usage-tier spend cap as a read-only spend limit


### Chores

* **ci:** speed up breaking change detection
* **docs:** describe headers on Managed Agents and telemetry endpoints
* **internal:** baseline lint findings on constructor properties
* **internal:** give lint more memory in CI
* **tests:** cover the OpenTelemetry propagation option


### Documentation

* **api:** note that some models need a beta header to use speed

## [2.72.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.71.0...v2.72.0) (2026-10-14)

### Features

* **api:** add execution_identity to Managed Agents agents
* **api:** add organization_type_not_supported error to spend limit lists
* **api:** add telemetry destination test endpoint
* **api:** add telemetry destinations to the Admin API
* **client:** add a followRedirects request option
* **client:** add native support for OpenTelemetry tracing

  If your app registers a global tracer provider, the SDK will create spans with it after upgrading, and they'll be exported with the rest of your traces. Requests will also get trace context headers from the global propagator. To disable, call `.openTelemetry(false)` on the client builder, or set `ANTHROPIC_OPEN_TELEMETRY=false` for a client built with `fromEnv()`. Learn more in the [documentation](https://platform.claude.com/docs/en/manage-claude/opentelemetry/sdk).


### Bug Fixes

* **api:** rename telemetry destination test response model
* **client:** don't follow redirects on token requests
* **client:** treat proxy-authorization as a sensitive header


### Bug Fixes

* **client:** ignore events of an unknown type in the message accumulators


### Chores

* **docs:** correct prefill, thinking, fallback and model descriptions
* **docs:** document the scope required to assign the managed role
* **docs:** update model examples
* include the license files in the published packages
* **internal:** keep the default request headers in one map
* **internal:** narrow the tripwire test rule in the contributor guides
* **tests:** keep the requests of tests that run at the same time out of the OpenTelemetry propagation tests


### Documentation

* **api:** clarify when custom tool results can be sent
* **api:** say is_enabled is always true for user spend limits

## [2.71.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.70.0...v2.71.0) (2026-10-09)

### Features

* **api:** add types for the Chat and Cowork unified analytics metrics
* **api:** add workflows, multiagent configuration and thread status filtering to Managed Agents
* **client:** accept nested union values in single-argument factories
* **client:** add options() to read a client's configured options


### Chores

* **internal:** generate the combined javadoc alongside compilation
* **internal:** remove unused structured output test helpers

## [2.70.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.69.0...v2.70.0) (2026-10-08)

### Features

* **client:** add getters and builders to the structured output classes


### Bug Fixes

* **client:** throw before sending a request with an empty path parameter


### Chores

* **ci:** check that pull requests update the changelog
* **docs:** note that listing Claude Console spend limits is in early access
* **tests:** remove the structured output delegation mirror tests (#350)

## 2.69.0 (2026-10-07)

Full Changelog: [v2.68.0...v2.69.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.68.0...v2.69.0)

### Features

* **api:** add claude-haiku-5-5 and typed computer and browser toolset tool calls ([8c207f2](https://github.com/anthropics/anthropic-sdk-java/commit/8c207f2e239dedd88f7d3bb5c15d49ed44446892))
* **api:** add disabled to thinking types in model capabilities ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **api:** add display_name to RBAC roles and deprecate name ([20b61fc](https://github.com/anthropics/anthropic-sdk-java/commit/20b61fc8fadb5ad4f75c0fe162e865bec3e7edcc))
* **api:** add include_default parameter to list workspaces ([c1450d5](https://github.com/anthropics/anthropic-sdk-java/commit/c1450d5e7eee91d777365f300677f3a1f84100e7))
* **api:** add lifecycle stage fields and filter to /v1/models ([476c9df](https://github.com/anthropics/anthropic-sdk-java/commit/476c9df6b02d2c1d5d41e118b739a8c73c19ae9c))
* **api:** add line to model objects ([df57dee](https://github.com/anthropics/anthropic-sdk-java/commit/df57deef84fb1f68e7761adba5024bd7ad1a41c9))
* **api:** add url_sources to the Managed Agents web_fetch tool config ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **api:** add web search and code execution support to model capabilities ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))


### Bug Fixes

* **api:** send the beta header by default when listing spend limits ([bbd9598](https://github.com/anthropics/anthropic-sdk-java/commit/bbd95986796f7b02dbbff9840f2b11bb843265f5))
* **client:** don't send a default header value again when the caller passes it too ([6560b24](https://github.com/anthropics/anthropic-sdk-java/commit/6560b247049c02f2e79d5a7cda12244c8cf5602d))
* **client:** fix profile config parsing under ProGuard with older Jackson versions ([#338](https://github.com/anthropics/anthropic-sdk-java/issues/338)) ([a5c7977](https://github.com/anthropics/anthropic-sdk-java/commit/a5c7977fcd7190b8bd3ed39838d11be0bdd9981a))
* **client:** fix requests failing under ProGuard and R8, and keep much less code ([8dd88f3](https://github.com/anthropics/anthropic-sdk-java/commit/8dd88f3e7ff7fd6fee74e2f7a526ffc3d4adc9c1))
* **client:** handle mcp tool listing blocks in structured content blocks ([#340](https://github.com/anthropics/anthropic-sdk-java/issues/340)) ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **client:** send array header params as a single comma-separated header ([a012009](https://github.com/anthropics/anthropic-sdk-java/commit/a012009076aa31993bedbf591d61f846e20c2e00))
* **client:** send default and caller-provided array header values in a single header ([83c1432](https://github.com/anthropics/anthropic-sdk-java/commit/83c1432eac855a114ca7b8e797cc78a623f2b899))
* **client:** throw an error when a path parameter is "." or ".." ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **docs:** omit empty doc comments for blank descriptions ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))


### Chores

* **api:** mark the Text Completions API as deprecated ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **ci:** generate the Javadoc in the same Gradle run as the compile ([d1f3a63](https://github.com/anthropics/anthropic-sdk-java/commit/d1f3a6329c42ae06d486291c2194f3b0cbb09a59))
* **docs:** correct example groups in rate limit list description ([ddb499a](https://github.com/anthropics/anthropic-sdk-java/commit/ddb499a6fa826ea874114243b990d77ad47889a2))
* **docs:** correct when usage and cost report data becomes final ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **docs:** describe a federation rule's target by its type ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **docs:** fix example IDs in sessions, agents and vault credentials ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **docs:** update Managed Agents multiagent and thread descriptions ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **docs:** update the activity summaries endpoint description ([00de508](https://github.com/anthropics/anthropic-sdk-java/commit/00de508f05be834859c73b646c4c7e697206352c))
* **docs:** update the description of the Model line field ([1c424bf](https://github.com/anthropics/anthropic-sdk-java/commit/1c424bff639f9ed48adf4294e8b204217e62bd49))
* **internal:** add REVIEW.md with review instructions ([9de8343](https://github.com/anthropics/anthropic-sdk-java/commit/9de83439a4f684c5231f3596f4d0cdb8606550aa))
* **internal:** run detekt on the core module in eight parallel tasks ([c355f1a](https://github.com/anthropics/anthropic-sdk-java/commit/c355f1ad3c3d66b0fc55e46507f317a605938f06))
* **tests:** run tests skipped for a query param bug that is now fixed ([9231cff](https://github.com/anthropics/anthropic-sdk-java/commit/9231cffafe40bdae1b7d42759d2ee632656c417a))
* **tests:** run tests that an older mock server could not serve ([d50ce89](https://github.com/anthropics/anthropic-sdk-java/commit/d50ce890160b0289b4cd572dfb83f7a2bbf15684))
* **tests:** run the tests skipped for incomplete example responses ([d21d76f](https://github.com/anthropics/anthropic-sdk-java/commit/d21d76f11274bbeb3b23949eadc9cf922d2143a1))


### Documentation

* **api:** state the agent tools limit as 256 ([537fae7](https://github.com/anthropics/anthropic-sdk-java/commit/537fae7f7e37537a5bf8ba0599544c8d5aff8bae))

## 2.68.0 (2026-09-30)

Full Changelog: [v2.67.0...v2.68.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.67.0...v2.68.0)

### Features

* **api:** add list spend limits endpoint ([b6c353e](https://github.com/anthropics/anthropic-sdk-java/commit/b6c353e92106831ca7270d63f5d64dd7d7c904da))


### Chores

* **api:** mark Claude Sonnet 4.5 as deprecated (end-of-life November 30, 2026) ([4869fca](https://github.com/anthropics/anthropic-sdk-java/commit/4869fcadb49f48f5b92c0579024598896041ae96))

## 2.67.0 (2026-09-30)

Full Changelog: [v2.66.0...v2.67.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.66.0...v2.67.0)

### Features

* **api:** add a refusal stop reason and stop_details to Managed Agents session idle events ([cfd54e5](https://github.com/anthropics/anthropic-sdk-java/commit/cfd54e55e0e48f6811b8dcdd8d368ccc6bfbffa2))
* **api:** add Claude Enterprise analytics, spend limits, and RBAC groups and roles to the Admin API ([89a9f23](https://github.com/anthropics/anthropic-sdk-java/commit/89a9f23c946eeb4ae96dc186e140da7d7906b4fa))
* **api:** add per-user usage and cost reports to the Admin API analytics ([f384e99](https://github.com/anthropics/anthropic-sdk-java/commit/f384e9928ea38fd81fcb38e730dc291ac9e1f50f))
* **api:** add Plugins and Plugin Marketplaces to the Admin API ([483cd89](https://github.com/anthropics/anthropic-sdk-java/commit/483cd89fed3c05f5ec14fabc275213b359ab3ef9))
* **api:** add repository error types to Managed Agents session errors ([ee72c30](https://github.com/anthropics/anthropic-sdk-java/commit/ee72c30ca773c4169bbd8af6187a89486956cccd))
* **api:** allow removing a plugin's org-wide installation setting ([241704c](https://github.com/anthropics/anthropic-sdk-java/commit/241704c0a46f41bbc53da1fd623071ba9512229c))
* **api:** MCP tunnels beta: add read-only `transport` object to Tunnel and return the one-time relay `token` in the create response ([b18808c](https://github.com/anthropics/anthropic-sdk-java/commit/b18808cb4d5e27de97cabb591d35addae86d134b))
* **api:** Organization API endpoints are now GA ([b10e701](https://github.com/anthropics/anthropic-sdk-java/commit/b10e701528016b8c2d786c3b399aa6c63e8db6bb))


### Bug Fixes

* **api:** make memory store description, metadata, archived_at required ([546b86f](https://github.com/anthropics/anthropic-sdk-java/commit/546b86f701f756a7df47cb223350b1cae25a6fb5))
* **api:** type admin plugin preference and marketplace fields as enums ([02b1346](https://github.com/anthropics/anthropic-sdk-java/commit/02b13469e03c9c54b4739b474e7e521a6c9705b2))
* **pagination:** auto-paging continues past an empty page while next_page is set ([099fe4d](https://github.com/anthropics/anthropic-sdk-java/commit/099fe4d34357213c5a7c98cfe7cfcf9c76343711))


### Chores

* **api:** update MCP Tunnels types and descriptions ([d664a0c](https://github.com/anthropics/anthropic-sdk-java/commit/d664a0c26f9033790917761c376f7d0c81bedab3))
* **docs:** remove placeholder enum descriptions ([5c88370](https://github.com/anthropics/anthropic-sdk-java/commit/5c88370802dd31f480dc8eb38372b019d3db5833))
* **internal:** run test JVMs with the C1 compiler only ([009ac80](https://github.com/anthropics/anthropic-sdk-java/commit/009ac802412547c664e2cc74e870038592bbe305))
* **internal:** skip incremental compilation bookkeeping in CI ([da40aab](https://github.com/anthropics/anthropic-sdk-java/commit/da40aabcdd1da44eed124e1b063c06f4c6453154))
* **internal:** use when expressions in generated union methods ([c0de878](https://github.com/anthropics/anthropic-sdk-java/commit/c0de8786cdb30c3ec3c809b0024edfbaee462217))


### Documentation

* **examples:** stop reading session events on any idle that needs no action ([#333](https://github.com/anthropics/anthropic-sdk-java/issues/333)) ([b72a483](https://github.com/anthropics/anthropic-sdk-java/commit/b72a48369e3f7c37346eeb54c95c909da55fa116))

## 2.66.0 (2026-09-28)

Full Changelog: [v2.65.0...v2.66.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.65.0...v2.66.0)

### Features

* **api:** add between_tools thinking type ([2ed42c1](https://github.com/anthropics/anthropic-sdk-java/commit/2ed42c1440ff3410b4d32b3772141b30991421e6))
* **api:** add claude-sonnet-5-5 ([e40d197](https://github.com/anthropics/anthropic-sdk-java/commit/e40d197aa2c5a63d7089a273ab8ab16922e4463f))
* **api:** add include_inherited and source to workspace rate limits ([df1c06a](https://github.com/anthropics/anthropic-sdk-java/commit/df1c06ae5ae519ed365b93f2493bc04c815b231e))
* **api:** add typed event type values to the Managed Agents events list filter ([10ecefe](https://github.com/anthropics/anthropic-sdk-java/commit/10ecefe225da0a9953d78c2b0ca1d6bacf452ec1))
* **api:** cache diagnostics GA — diagnostics on Message / MessageCreateParams ([d74559f](https://github.com/anthropics/anthropic-sdk-java/commit/d74559fab8fded22fa287e0369935df41d54fbbf))
* **client:** include constant properties in common union accessors ([3c38213](https://github.com/anthropics/anthropic-sdk-java/commit/3c3821320cc29f7023401f825383955f9e17518f))


### Bug Fixes

* **client:** intern known enum values so `==` works from Java ([0e31570](https://github.com/anthropics/anthropic-sdk-java/commit/0e31570e816c7852768fb32a08b0a7212bd2ebe2))
* **helpers:** degrade between_tools thinking to disabled on fallback hops ([#330](https://github.com/anthropics/anthropic-sdk-java/issues/330)) ([e51da39](https://github.com/anthropics/anthropic-sdk-java/commit/e51da39c63e82adb64c1a88e126574a005aa0976))
* **helpers:** update fields to match Messages in helpers and tests ([7404bc3](https://github.com/anthropics/anthropic-sdk-java/commit/7404bc3a6835c4a4b7e58faddfe4613d60ab4535))


### Chores

* **api:** deprecate the betas param on GA models and completions methods ([baa6561](https://github.com/anthropics/anthropic-sdk-java/commit/baa65619e1a1da76bd84843594486ebe533eebb9))
* **client:** read tool names through the union accessor in the tool runner ([#325](https://github.com/anthropics/anthropic-sdk-java/issues/325))w ([85c943d](https://github.com/anthropics/anthropic-sdk-java/commit/85c943d50391d87a9e5b7edcb8c746c40383cf8d))
* **docs:** clarify that stream: true returns the raw event stream ([a69064a](https://github.com/anthropics/anthropic-sdk-java/commit/a69064a52cc1d63c1586f5a5eac08ebe38e90a6c))
* **docs:** make Managed Agents actor descriptions resource-neutral ([1a02100](https://github.com/anthropics/anthropic-sdk-java/commit/1a021004e995de8654a7fab98b24148bdc353d17))
* **docs:** restore the research-preview notice on the Dream type ([b4a9b77](https://github.com/anthropics/anthropic-sdk-java/commit/b4a9b77a30d7616f7b5b0b94b5aa5a870d5ed82b))
* **internal:** always check formatting through Gradle in scripts/lint ([8f95fe8](https://github.com/anthropics/anthropic-sdk-java/commit/8f95fe8fba1351e6db6752459320801aa0d99cd0))
* **internal:** run detekt only on changed files in local lint runs ([a3b199d](https://github.com/anthropics/anthropic-sdk-java/commit/a3b199ded44203cc2c67ca71866161277fcb77a8))
* **internal:** turn on detekt's parallel option ([81c01a9](https://github.com/anthropics/anthropic-sdk-java/commit/81c01a9ed564461f336dc40964e653104367fee4))


### Documentation

* **api:** prefer each field's own description over its shared type's ([3bd2a79](https://github.com/anthropics/anthropic-sdk-java/commit/3bd2a79a05bff7c0909210e9bff1f34dfa1c5331))

## 2.65.0 (2026-09-22)

Full Changelog: [v2.64.0...v2.65.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.64.0...v2.65.0)

### Features

* **api:** add support for claude-opus-5-5, inline tool definitions and MCP tool-list pinning (beta) ([bf0bc98](https://github.com/anthropics/anthropic-sdk-java/commit/bf0bc98e7a19066884bcb3884d676be1682bb159))


### Bug Fixes

* **api:** share one evaluated_permission enum across Managed Agents events ([f94963b](https://github.com/anthropics/anthropic-sdk-java/commit/f94963b062e5d389482c0877d452dac0a833b336))
* **client:** close the response when prepareResponse throws, and end Bedrock streams on close ([#308](https://github.com/anthropics/anthropic-sdk-java/issues/308)) ([0e6082f](https://github.com/anthropics/anthropic-sdk-java/commit/0e6082f9005ad65ea0b67a23b85668b346fe45e8))
* **tools:** addTool() takes effect straight away ([#321](https://github.com/anthropics/anthropic-sdk-java/issues/321)) ([afd7cf0](https://github.com/anthropics/anthropic-sdk-java/commit/afd7cf03376bcb4d18ea3e61a4d749a30e7dbfe0))
* **tools:** leave reply-only params off the tool runner's compaction request ([#320](https://github.com/anthropics/anthropic-sdk-java/issues/320)) ([175d0b4](https://github.com/anthropics/anthropic-sdk-java/commit/175d0b495e95c8ce9b047754283d044ba038d8e1))


### Chores

* **docs:** add descriptions to the Dreams API reference ([35c9453](https://github.com/anthropics/anthropic-sdk-java/commit/35c94531f5442bffe88b7456d7f018494dd91d96))
* **docs:** add descriptions to the User Profiles API reference ([35c9453](https://github.com/anthropics/anthropic-sdk-java/commit/35c94531f5442bffe88b7456d7f018494dd91d96))
* **docs:** add memory store descriptions to the Managed Agents API reference ([35c9453](https://github.com/anthropics/anthropic-sdk-java/commit/35c94531f5442bffe88b7456d7f018494dd91d96))
* **docs:** improve descriptions in the Dreams API reference ([9d6fcf8](https://github.com/anthropics/anthropic-sdk-java/commit/9d6fcf834e6f892e9d1edebf524650b2f4bdca84))
* **docs:** remove placeholder parameter descriptions ([029f187](https://github.com/anthropics/anthropic-sdk-java/commit/029f187e8256c251c38f05ced83a6db811a25abc))
* **docs:** simplify the session thread agent type description ([f512a7f](https://github.com/anthropics/anthropic-sdk-java/commit/f512a7f78bc4ea789d3403511725ed396263e09b))
* **docs:** update diagnostics field descriptions on beta messages ([ed28797](https://github.com/anthropics/anthropic-sdk-java/commit/ed287970cdd9e3773b0ffaea9f2a1e7a942938c0))


### Documentation

* add path and header parameter descriptions ([7573f78](https://github.com/anthropics/anthropic-sdk-java/commit/7573f78c8b08d14ee6fbba7f615956b2bb42c001))

## 2.64.0 (2026-09-18)

Full Changelog: [v2.63.0...v2.64.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.63.0...v2.64.0)

### Features

* **api:** add group with display_name to rate limits, deprecate group_type ([135fe49](https://github.com/anthropics/anthropic-sdk-java/commit/135fe49252fa16742ab53800c0b83b5ebe99ddab))
* **client:** add BetaRunnableTool and reject uninstantiable tool and output classes ([#306](https://github.com/anthropics/anthropic-sdk-java/issues/306)) ([0542b5b](https://github.com/anthropics/anthropic-sdk-java/commit/0542b5b8d620ad29f779a4fc0030c3cd4819de15))
* **tools:** add compactBeforeNextTurn() to the tool runner ([#310](https://github.com/anthropics/anthropic-sdk-java/issues/310)) ([1849b3f](https://github.com/anthropics/anthropic-sdk-java/commit/1849b3faa9e6a635335790851c844c0e66d19726))


### Bug Fixes

* **bedrock:** surface stream decoding failures instead of truncating ([#304](https://github.com/anthropics/anthropic-sdk-java/issues/304)) ([df4db87](https://github.com/anthropics/anthropic-sdk-java/commit/df4db87ead35e57071b54458a1473fcb0c46dadf))
* **bedrock:** surface stream exception frames as errors and skip typeless frames ([#305](https://github.com/anthropics/anthropic-sdk-java/issues/305)) ([d0cf922](https://github.com/anthropics/anthropic-sdk-java/commit/d0cf922b2977a872f95af15890eacc343632221d))
* **client:** dispatch fallback and advisor tool result blocks in StructuredContentBlock ([#312](https://github.com/anthropics/anthropic-sdk-java/issues/312)) ([0556b75](https://github.com/anthropics/anthropic-sdk-java/commit/0556b759c60c3c8747678ece2d38f010baeb326f))
* **client:** fix cross-thread stream close and GC ending streams early ([05dd9db](https://github.com/anthropics/anthropic-sdk-java/commit/05dd9db01686380153e5be9f7a74710b406c6d21))
* **client:** retry file uploads given as a path or an open file instead of sending them once ([0c34d3a](https://github.com/anthropics/anthropic-sdk-java/commit/0c34d3a3a471e928dc10c62c4730db1f528a7775))


### Chores

* **docs:** add descriptions for enum values and path parameters ([dc83ca8](https://github.com/anthropics/anthropic-sdk-java/commit/dc83ca87f2132f85f2900d9005e02b60f2826950))
* **docs:** clarify the compaction tool_changes and tool change descriptions ([f8e3f2c](https://github.com/anthropics/anthropic-sdk-java/commit/f8e3f2c0fdb4666cb3c2acf3fd9bab7eb97aadd1))

## 2.63.0 (2026-09-15)

Full Changelog: [v2.62.0...v2.63.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.62.0...v2.63.0)

### ⚠ BREAKING CHANGES

* **client:** **Migration:** Nothing changes if you use the SDK on the classpath, including on Java 8.

### Features

* **api:** add auto mode tool permissions for Managed Agents ([3ba10c1](https://github.com/anthropics/anthropic-sdk-java/commit/3ba10c1dd61730a6193e7c73e8d6d5f32ffca7b3))
* **api:** add compaction parameter and signed compaction blocks (beta) ([28ba202](https://github.com/anthropics/anthropic-sdk-java/commit/28ba202c95fc472dbefcc6343e5c78db3f6b4b02))
* **api:** add enum types for workspace data-residency geo fields ([9e14259](https://github.com/anthropics/anthropic-sdk-java/commit/9e14259a84e320e1715a516717868ac1bd0bcd3c))
* **api:** add thinking_mismatch_allowed entries to input_transformations (beta) ([87814d4](https://github.com/anthropics/anthropic-sdk-java/commit/87814d40a6650b1d9902abcbdaff8effe1226ba2))
* **api:** add url_sources to the web fetch tool ([74d5f1c](https://github.com/anthropics/anthropic-sdk-java/commit/74d5f1c02d04470f5bb88339d16c513d5ce6a24d))
* **api:** add workspace_id parameter to user profiles methods ([fe6bea8](https://github.com/anthropics/anthropic-sdk-java/commit/fe6bea8f1a9609e8ee96f42df157fd9e6718461f))
* **api:** model the compaction parameter as a CompactionConfig union ([eb22445](https://github.com/anthropics/anthropic-sdk-java/commit/eb22445d11d77fa97dde25020d78d8e74ede124d))
* **client:** add missing toBuilder() and Optional builder overloads ([03fe2f1](https://github.com/anthropics/anthropic-sdk-java/commit/03fe2f16a169c6265208acab3785dcb581dcca75))
* **client:** add module descriptors to the platform backend modules ([#284](https://github.com/anthropics/anthropic-sdk-java/issues/284)) ([5ca0aeb](https://github.com/anthropics/anthropic-sdk-java/commit/5ca0aebcf81e0426ac17f7eb4e3a2a43f2c6543d))
* **client:** publish jars as JPMS modules (multi-release module-info) ([6f72aa9](https://github.com/anthropics/anthropic-sdk-java/commit/6f72aa9597b8dd6df39d595670dd3817b0ba5f5a))


### Bug Fixes

* **api:** mark usage iteration model as nullable ([5a7015b](https://github.com/anthropics/anthropic-sdk-java/commit/5a7015be63d9ddd3af4dd7c3fa7361378e80a33d))
* **api:** use one input transformation type for message and delta event ([fa17026](https://github.com/anthropics/anthropic-sdk-java/commit/fa1702669eab39820270781e9c8f631321312a01))
* **client:** ignore invalid Retry-After values and validate maxRetries ([3ba10c1](https://github.com/anthropics/anthropic-sdk-java/commit/3ba10c1dd61730a6193e7c73e8d6d5f32ffca7b3))
* **client:** ignore Retry-After values that aren't a positive delay instead of throwing ([8c22e9a](https://github.com/anthropics/anthropic-sdk-java/commit/8c22e9a920cd34dd5aa7f6c0dda4c91b05bdfdfe))
* **client:** keep the matching variant type when converting response unions to request params ([eeba317](https://github.com/anthropics/anthropic-sdk-java/commit/eeba317f5b366e6bc2b0fb14ea9a6a3032353ed7))
* **client:** make other packages usable on the module path ([#283](https://github.com/anthropics/anthropic-sdk-java/issues/283)) ([6426d6e](https://github.com/anthropics/anthropic-sdk-java/commit/6426d6ec7bf8bdc99fafe23792068c3f89c1e157))
* **client:** retry connection errors in the async client and stop blocking in the coroutine retry loop ([3ba10c1](https://github.com/anthropics/anthropic-sdk-java/commit/3ba10c1dd61730a6193e7c73e8d6d5f32ffca7b3))
* **client:** use the default backoff when Retry-After is out of range ([1b41823](https://github.com/anthropics/anthropic-sdk-java/commit/1b4182306bb837c9222478654d542fe29c3b7a11))
* **streaming:** use the input transformation union in the structured message and accumulator tests ([c3a6796](https://github.com/anthropics/anthropic-sdk-java/commit/c3a67963d209b3f3c963e45393b4abad3e52c1bb))


### Chores

* **client:** record the SDK version in module descriptors ([03fe2f1](https://github.com/anthropics/anthropic-sdk-java/commit/03fe2f16a169c6265208acab3785dcb581dcca75))
* **docs:** clarify that session_thread_id on tool use events is informational ([12364fe](https://github.com/anthropics/anthropic-sdk-java/commit/12364fe7eeeeae3897002cfa4b9ce64ffda905f9))
* **docs:** correct the compaction beta's parameter descriptions ([a35eb4f](https://github.com/anthropics/anthropic-sdk-java/commit/a35eb4f6b8ab23323cc20bf30fd0ce9f799a24a9))
* **internal:** compile module descriptors against the inferred module path ([6ea5fb1](https://github.com/anthropics/anthropic-sdk-java/commit/6ea5fb1d1634b15df45fa214e0b33ea5d457c096))
* **tests:** lock the standard stderr resource in the logging client test ([03fe2f1](https://github.com/anthropics/anthropic-sdk-java/commit/03fe2f16a169c6265208acab3785dcb581dcca75))
* **tests:** stop the mock server without failing a passing test run ([7162f34](https://github.com/anthropics/anthropic-sdk-java/commit/7162f346c882b42b131e7add55c5298b15300b87))


### Documentation

* **api:** clarify usage.iterations entry typing under server-side fallback ([190208a](https://github.com/anthropics/anthropic-sdk-java/commit/190208af568b930fa01288b8da5a7a6a284156eb))
* **api:** fix typo in temperature deprecation message ([03fe2f1](https://github.com/anthropics/anthropic-sdk-java/commit/03fe2f16a169c6265208acab3785dcb581dcca75))
* stop documenting unions with their first variant's description ([9ab57a5](https://github.com/anthropics/anthropic-sdk-java/commit/9ab57a5734767e10c5c731040049448ee9ce0fa9))

## 2.62.0 (2026-09-10)

Full Changelog: [v2.61.0...v2.62.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.61.0...v2.62.0)

### Features

* **api:** add auto mode tool permissions for Managed Agents ([e373fea](https://github.com/anthropics/anthropic-sdk-java/commit/e373feae158c0d8cd018ff9ae73eb0c7fb0881eb))
* **api:** add content_too_large web_fetch tool error code ([96451de](https://github.com/anthropics/anthropic-sdk-java/commit/96451dee568546e3898bcf42dba6af09440bcd43))
* **api:** add the user-profiles-2026-09-04 beta value and external_user_details to user profiles ([eb8c5b8](https://github.com/anthropics/anthropic-sdk-java/commit/eb8c5b8900e953459315a7a15fc9ac310836c3cf))
* **api:** support mounting public GitHub repositories without an authorization_token in Managed Agents sessions ([2e1c9ed](https://github.com/anthropics/anthropic-sdk-java/commit/2e1c9edbd4b9bc78e09048d8f9b69d812aa3a5bf))


### Performance Improvements

* **streaming:** append tool input JSON in place ([d330f8b](https://github.com/anthropics/anthropic-sdk-java/commit/d330f8bc51f5bd84529eefd829dcf5c5e4efde65))
* **streaming:** buffer text deltas instead of rebuilding blocks per delta ([2bf8f70](https://github.com/anthropics/anthropic-sdk-java/commit/2bf8f70acd505c8cf96922dfc8209d8aa9359ca2))


### Chores

* **docs:** correct the environment scope field description ([7888770](https://github.com/anthropics/anthropic-sdk-java/commit/788877064ea20867be642e9f85c11ac3e83b2a73))
* **internal:** cap formatter JVM heap at 1 GiB ([9b7b5a8](https://github.com/anthropics/anthropic-sdk-java/commit/9b7b5a8b9a8e549cedd97608d358765b3abbe4ed))
* **internal:** restore package version ([28151f2](https://github.com/anthropics/anthropic-sdk-java/commit/28151f2eab903d7344b1dc0849dc1c6f905bfd62))
* **internal:** restore package version ([6044d63](https://github.com/anthropics/anthropic-sdk-java/commit/6044d632e628a57d2a2425bb2a336e2741bae3ae))
* **internal:** stop stamping the package version into generated files ([ee275ad](https://github.com/anthropics/anthropic-sdk-java/commit/ee275adad39ca82607443a80e3e0f5254abf1a70))
* **tests:** restore empty test package marker files ([3e2284c](https://github.com/anthropics/anthropic-sdk-java/commit/3e2284c0b362a81a0cdeec06decbc2beb4a60bb3))

## 2.61.0 (2026-09-04)

Full Changelog: [v2.60.0...v2.61.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.60.0...v2.61.0)

### Features

* **api:** add Claude Tag category and user breakdowns to usage reports ([7caaeb9](https://github.com/anthropics/anthropic-sdk-java/commit/7caaeb9fde92fa516f9b699d31522392c88fbd96))
* **api:** add named types for organization compliance settings state ([9576c86](https://github.com/anthropics/anthropic-sdk-java/commit/9576c86dced649ba360eecae4e061336cfa0d7ba))
* **api:** add workspace_id request option for multi-workspace credentials ([cf7f13c](https://github.com/anthropics/anthropic-sdk-java/commit/cf7f13ccc1d8655d9035ac2ed49b600fe906441d))
* **api:** raise Managed Agents vault refresh token limit to 8192 chars ([d0c2286](https://github.com/anthropics/anthropic-sdk-java/commit/d0c2286edaa20a84e18d631a736493059fe0a1a4))
* **client:** keep vault credential secrets out of Terraform state with write-only arguments ([7556952](https://github.com/anthropics/anthropic-sdk-java/commit/755695219118fcbfde2e2b379a83ade270daaab7))


### Bug Fixes

* **api:** remove response text block maxLength constraint ([b6225ce](https://github.com/anthropics/anthropic-sdk-java/commit/b6225ce28067b84b3934fdd0188174572549daa0))
* **client:** raise a clear error when an httpx object is passed instead of an httpx2 one ([130d7af](https://github.com/anthropics/anthropic-sdk-java/commit/130d7af1c6502ad7dee04938d3a137d2af30e3ca))
* **client:** read union common properties from raw JSON for unknown variants ([3d2f38f](https://github.com/anthropics/anthropic-sdk-java/commit/3d2f38fe74eeec004bfd12915a4f9859d76744f9))


### Chores

* **api:** accept anthropic-version on Claude Enterprise admin endpoints ([165fa6b](https://github.com/anthropics/anthropic-sdk-java/commit/165fa6b5aa17fd4b85e2364f0eec9772c2fede84))
* **api:** declare specific error statuses instead of a generic 4XX response ([e0dc35b](https://github.com/anthropics/anthropic-sdk-java/commit/e0dc35b2c5941d07e02ea55aa07534c946c94cc9))
* **api:** update authentication parameters on spend limit create and delete ([d054f6c](https://github.com/anthropics/anthropic-sdk-java/commit/d054f6cfe4b2b2e63545740a2d2a1eddd8e306ba))
* **ci:** compare breaking-change detection against a baseline tag when present ([309bc84](https://github.com/anthropics/anthropic-sdk-java/commit/309bc84dc8506a495abf8259e20368d853070e99))
* **docs:** fix broken session link in memory version descriptions ([ef6f4fd](https://github.com/anthropics/anthropic-sdk-java/commit/ef6f4fdad9a441d8b8befb1124ab4b8c16ff0aea))
* **examples:** refresh platform model IDs ([#263](https://github.com/anthropics/anthropic-sdk-java/issues/263)) ([47425be](https://github.com/anthropics/anthropic-sdk-java/commit/47425be0a66a9e871b6834c1bff605e001e506a3))
* **internal:** fix spec repo README link and drop its mock script ([7556952](https://github.com/anthropics/anthropic-sdk-java/commit/755695219118fcbfde2e2b379a83ade270daaab7))
* **internal:** read formatter versions from one place ([cf7f13c](https://github.com/anthropics/anthropic-sdk-java/commit/cf7f13ccc1d8655d9035ac2ed49b600fe906441d))
* **internal:** update CODEOWNERS ([8276e5c](https://github.com/anthropics/anthropic-sdk-java/commit/8276e5c4884cd4391fa0f960be6f877a6852bccc))
* **internal:** update CODEOWNERS ([7556952](https://github.com/anthropics/anthropic-sdk-java/commit/755695219118fcbfde2e2b379a83ade270daaab7))
* **tests:** reword the skip reason on the path-level query param tests ([d89a5f2](https://github.com/anthropics/anthropic-sdk-java/commit/d89a5f269a63216741ea60e8516783e355e1e222))


### Documentation

* **api:** add HTTP reference for the remaining Admin API endpoints ([130d7af](https://github.com/anthropics/anthropic-sdk-java/commit/130d7af1c6502ad7dee04938d3a137d2af30e3ca))

## 2.60.0 (2026-09-01)

Full Changelog: [v2.59.0...v2.60.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.59.0...v2.60.0)

### Features

* **api:** add external_user_onboarded_at to user profiles ([2aa81c0](https://github.com/anthropics/anthropic-sdk-java/commit/2aa81c05e554472d0f72e5b73de986b33e2266f0))
* **api:** add support for claude-fable-5-1 and claude-mythos-5-1 ([f41a324](https://github.com/anthropics/anthropic-sdk-java/commit/f41a32456443d5b9f2288199e34d70860b0bae55))
* **api:** add support for organization compliance settings in the Admin API ([4b64a84](https://github.com/anthropics/anthropic-sdk-java/commit/4b64a841b66de4d0197bbd7ccc1e272464f5143b))
* **api:** support pagination on organization rate limit list endpoints ([2aa81c0](https://github.com/anthropics/anthropic-sdk-java/commit/2aa81c05e554472d0f72e5b73de986b33e2266f0))
* **user_profiles:** sort the user profile list by name with order_by=name ([931543e](https://github.com/anthropics/anthropic-sdk-java/commit/931543ef60e398cbc28ca8d8e810cdd182ff210f))


### Bug Fixes

* **api:** mark the beta header required on Admin API Tunnel operations ([898dabf](https://github.com/anthropics/anthropic-sdk-java/commit/898dabf8acb13bac695777da3f78571f0a5e9846))
* **api:** remove unsupported allowed_callers from the toolset entries ([53bd597](https://github.com/anthropics/anthropic-sdk-java/commit/53bd597bcd99d4ae861af5b8e375647d0b3725fc))
* **client:** include non-JSON error response bodies in API errors ([04045b5](https://github.com/anthropics/anthropic-sdk-java/commit/04045b50ac0e83f7481e7e319d3a1a944d0c9a77))


### Chores

* **api:** remove unreleased thinking prefix_mismatched_behavior param ([e01193a](https://github.com/anthropics/anthropic-sdk-java/commit/e01193ad4efa86141eb115787c6e87c9a69db97a))
* **api:** remove user profile relationship in favor of access_type ([e01193a](https://github.com/anthropics/anthropic-sdk-java/commit/e01193ad4efa86141eb115787c6e87c9a69db97a))
* **ci:** keep the Maven artifact upload steps under stlc ([7437d73](https://github.com/anthropics/anthropic-sdk-java/commit/7437d737025533130c661ad131ba4a5183029afa))
* **docs:** clarify disallowed characters in memory paths ([20582c1](https://github.com/anthropics/anthropic-sdk-java/commit/20582c1f6eba79094ee9faa87b936e7658924797))
* **internal:** add browser-stubbed internal/node module and lint rule for Node built-in imports ([2aa81c0](https://github.com/anthropics/anthropic-sdk-java/commit/2aa81c05e554472d0f72e5b73de986b33e2266f0))
* **internal:** pin JAVA_HOME for detekt-rules tests and relax UnusedPrivateProperty for tests/examples ([2aa81c0](https://github.com/anthropics/anthropic-sdk-java/commit/2aa81c05e554472d0f72e5b73de986b33e2266f0))
* **internal:** read the request id shown in Terraform error diagnostics from the response header ([2aa81c0](https://github.com/anthropics/anthropic-sdk-java/commit/2aa81c05e554472d0f72e5b73de986b33e2266f0))
* **internal:** remove discriminator support from PropertyInfo ([4b64a84](https://github.com/anthropics/anthropic-sdk-java/commit/4b64a841b66de4d0197bbd7ccc1e272464f5143b))


### Documentation

* **api:** backtick identifiers in managed-agents API descriptions ([db40558](https://github.com/anthropics/anthropic-sdk-java/commit/db40558f3b6a6f8e12ea5642bfa4566d24addfc3))
* **api:** describe external_key_id and compartment_id behavior on Claude Platform on AWS ([5eefbe1](https://github.com/anthropics/anthropic-sdk-java/commit/5eefbe1b52029ae82bedffebb7d7151afe6b8445))
* **changelog:** detail the beta files/skills GA-shape change ([#398](https://github.com/anthropics/anthropic-sdk-java/issues/398)) ([0105936](https://github.com/anthropics/anthropic-sdk-java/commit/010593670e712311e0d5e657206c0fb71c2c0fa1))

## 2.59.0 (2026-08-27)

Full Changelog: [v2.58.0...v2.59.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.58.0...v2.59.0)

### Features

* **api:** beta files/skills namespaces use GA shapes; drop dated beta header pins ([e4e0e25](https://github.com/anthropics/anthropic-sdk-java/commit/e4e0e25fec796e85210995c8f69b4ed69015e0ef))

  The beta Files and Skills services (`client.beta().files()`, `client.beta().skills()`) no longer send the `files-api-2025-04-14` / `skills-2025-10-02` headers and return the same shapes as `client.files()` / `client.skills()` (with `Beta`-prefixed model class names). Requests that still send those headers on raw HTTP keep receiving the beta shapes.

  Changes in the beta services:
  - `client.beta().skills().delete(...)` now deletes a Skill together with all of its versions (previously refused while any version existed). It returns `BetaDeletedSkill` (was `SkillDeleteResponse`).
  - Beta Messages class `com.anthropic.models.beta.messages.BetaSkill` (container skill reference with `skillId()`, `type()`, `version()`) is renamed `BetaContainerSkill`. `BetaSkill` now names the Skill object `com.anthropic.models.beta.skills.BetaSkill` returned by `create` / `retrieve` / `list` (replacing `SkillCreateResponse` / `SkillRetrieveResponse` / `SkillListResponse`), and skill versions are `BetaSkillVersion` / `BetaDeletedSkillVersion` (replacing `Version*Response`).
  - `client.beta().files().list()` returns a `FileListPage` over a `FileListPageResponse` with `data()` and `nextPage()`, and `FileListParams` paginates with `page()` / `ids()` (was `hasMore()`, `firstId()`, `lastId()` on both the page and the response, with `beforeId()` / `afterId()`); `autoPager()` is unchanged, and `SkillListPageResponse` / `VersionListPageResponse` drop `hasMore()`. `BetaSkill` uses `displayName()` (was `displayTitle()`, also on `SkillCreateParams`) and `latestVersionId()` (was `latestVersion()`), and `BetaSkillVersion` is addressed by its `skver_…` `id()` (the Unix-timestamp `version()` field is gone).

  Migration guides: [Migrate from `files-api-2025-04-14`](https://platform.claude.com/docs/en/build-with-claude/files#migrate-from-files-api-2025-04-14) · [Migrate from `skills-2025-10-02`](https://platform.claude.com/docs/en/build-with-claude/skills-guide#migrate-from-skills-2025-10-02)


### Bug Fixes

* **aws,bedrock:** don't consume the request body while SigV4 signing ([#257](https://github.com/anthropics/anthropic-sdk-java/issues/257)) ([95238b1](https://github.com/anthropics/anthropic-sdk-java/commit/95238b1cdcf8c0684e54ee7660f34f20dc9c0de1))
* **client:** page backward via before_id and stop on has_more=false ([81f16e7](https://github.com/anthropics/anthropic-sdk-java/commit/81f16e718b5915ae676f4e393dac1b5827e3b26b))
* **webhooks:** require headers to be passed to `unwrap()` ([4b43e22](https://github.com/anthropics/anthropic-sdk-java/commit/4b43e22ce0a8c44fc5437f7daf7509f2ce6c2c05))


### Documentation

* **api:** clarify pagination on the organization rate-limit list endpoints ([1d0e987](https://github.com/anthropics/anthropic-sdk-java/commit/1d0e9877c2a9d4c8b7126436d23774f6e66f6e71))

## 2.58.0 (2026-08-26)

Full Changelog: [v2.57.0...v2.58.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.57.0...v2.58.0)

### Features

* **api:** add `updates` thinking display mode (beta) ([792b318](https://github.com/anthropics/anthropic-sdk-java/commit/792b318a9bfbe4c36c8e0a3187edfcea788c27ea))
* **api:** add missing anthropic-beta values ([60cc62a](https://github.com/anthropics/anthropic-sdk-java/commit/60cc62afc68b13b415aba5918dc3e206630b8499))
* **api:** add support for Organization API endpoints ([3adde69](https://github.com/anthropics/anthropic-sdk-java/commit/3adde69133073e91066efacfbd510cb43e8c6304))


### Bug Fixes

* **bedrock:** stop clobbering body anthropic_beta with header betas ([#58](https://github.com/anthropics/anthropic-sdk-java/issues/58)) ([e2609a9](https://github.com/anthropics/anthropic-sdk-java/commit/e2609a93461620f87111b97429b2b86ccb011172))
* **client:** let explicit and ANTHROPIC_BASE_URL base URLs override profile base_url ([#241](https://github.com/anthropics/anthropic-sdk-java/issues/241)) ([7486e65](https://github.com/anthropics/anthropic-sdk-java/commit/7486e65be4708bb0faba4c190fd7ecefcf750f0e))
* **client:** resolve base URL in ClientOptions instead of the transport ([#242](https://github.com/anthropics/anthropic-sdk-java/issues/242)) ([a3e988a](https://github.com/anthropics/anthropic-sdk-java/commit/a3e988ac8555b14a74c710d447238538bef1f17a))
* **tools:** keep the tool runner going on pause_turn ([#196](https://github.com/anthropics/anthropic-sdk-java/issues/196)) ([557c72d](https://github.com/anthropics/anthropic-sdk-java/commit/557c72df30a9fba137c7a4dc3b46263bd6a9bd62))


### Chores

* **docs:** clarify skill version `latest` support and memory version retention ([cc7fc00](https://github.com/anthropics/anthropic-sdk-java/commit/cc7fc00777dc10957728fb5f735176de00ab30fd))
* **internal:** cancel superseded CI runs ([ae7cc8f](https://github.com/anthropics/anthropic-sdk-java/commit/ae7cc8f98e769002a705753aaf3c19af0c61caa5))
* **internal:** minor workflow reformat ([36b5b98](https://github.com/anthropics/anthropic-sdk-java/commit/36b5b98a15ac50aead3f8f6e6890a28cd74363f2))


### Documentation

* **api:** clarify session thread agent and usage.iterations compaction descriptions (beta) ([2283253](https://github.com/anthropics/anthropic-sdk-java/commit/2283253bf62a4a639d67cb5f6ccbb52a7b016cb3))
* **examples:** use adaptive thinking in thinking examples ([da9aaba](https://github.com/anthropics/anthropic-sdk-java/commit/da9aabae5101e150b1c8e0bf6bf7bb8685312d03))

## 2.57.0 (2026-08-19)

Full Changelog: [v2.56.0...v2.57.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.56.0...v2.57.0)

### Features

* **api:** managed agents web search config and self hosted sandbox memory ([83b03c0](https://github.com/anthropics/anthropic-sdk-java/commit/83b03c0423617d79366fb9b9557b036f6ea88c43))

## 2.56.0 (2026-08-19)

Full Changelog: [v2.55.0...v2.56.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.55.0...v2.56.0)

### Features

* **api:** Files and Skills APIs are now GA; add computer use and browser use toolsets ([762f342](https://github.com/anthropics/anthropic-sdk-java/commit/762f3423d18f6194a5eab8e25b9207679aa392d0))

## 2.55.0 (2026-08-18)

Full Changelog: [v2.54.0...v2.55.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.54.0...v2.55.0)

### Features

* **api:** additions to files and memory stores ([1f89b9b](https://github.com/anthropics/anthropic-sdk-java/commit/1f89b9b41e239c832fe9608bcf5e68bc3dc4968d))
* **api:** updates to skill, files, and user profiles ([a5febda](https://github.com/anthropics/anthropic-sdk-java/commit/a5febdadd6dea6d922774afce1522a4b3ff61071))
* **client:** add helpers for accessing the workspace ID in response headers ([718d5c1](https://github.com/anthropics/anthropic-sdk-java/commit/718d5c180edad19737654827fc0f4758cb9512ba))
* **internal:** upgrade to Gradle 9 and Kotlin 2.3 with a shared version catalog ([596395e](https://github.com/anthropics/anthropic-sdk-java/commit/596395e1bd5ba9589772490da63d2344f254f11d))


### Bug Fixes

* **api:** remove unsupported mid_conv_system content block ([89bf901](https://github.com/anthropics/anthropic-sdk-java/commit/89bf90137d5fc003f74684f90d5e8dfe8a23e875))
* **client:** don't let null usage fields in message_delta overwrite accumulated usage ([#226](https://github.com/anthropics/anthropic-sdk-java/issues/226)) ([603d2f5](https://github.com/anthropics/anthropic-sdk-java/commit/603d2f5474850d5c40ce047b1080eecdec9e6a87))
* **client:** keep unknown content block and delta types when accumulating a message stream ([#225](https://github.com/anthropics/anthropic-sdk-java/issues/225)) ([9bf944d](https://github.com/anthropics/anthropic-sdk-java/commit/9bf944db2663f465db0590adbed23744f3c31009))
* **tool-runner:** forward the server-assigned container on follow-up requests ([#216](https://github.com/anthropics/anthropic-sdk-java/issues/216)) ([b754c45](https://github.com/anthropics/anthropic-sdk-java/commit/b754c459b55192947787a46db07cf4e97e07cc31))
* **tool-runner:** send the BetaToolRunner helper header ([#220](https://github.com/anthropics/anthropic-sdk-java/issues/220)) ([95b359c](https://github.com/anthropics/anthropic-sdk-java/commit/95b359c5f9495f86ba8cafa417b5856aacb9cf54))


### Chores

* **internal:** lint and format build logic sources with ktfmt ([9b52a2a](https://github.com/anthropics/anthropic-sdk-java/commit/9b52a2afc079ae8fb067e661584fecdb5aed682e))
* **internal:** remove leftover prism references ([7624523](https://github.com/anthropics/anthropic-sdk-java/commit/76245235cbc8d0ba8d0736329778115f14ceb6e2))

## 2.54.0 (2026-08-13)

Full Changelog: [v2.53.0...v2.54.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.53.0...v2.54.0)

### Features

* **api:** add output_behavior to dream creation (create a new memory store or update the input store in place) ([a49ea9a](https://github.com/anthropics/anthropic-sdk-java/commit/a49ea9a1e98227e41e10055359608f419c18c86f))
* **client:** add StructuredOutputConfig for combining Class&lt;T&gt; structured outputs with other output options ([#192](https://github.com/anthropics/anthropic-sdk-java/issues/192)) ([8caead3](https://github.com/anthropics/anthropic-sdk-java/commit/8caead30a1223b6fd83e8d8a87eb96593c3ef340))
* **client:** typed discriminator enum accessor on discriminated unions ([3333df7](https://github.com/anthropics/anthropic-sdk-java/commit/3333df749ce9100c2cc4e917f384f31e5e080d36))
* **vertex:** allow overriding the base URL ([#343](https://github.com/anthropics/anthropic-sdk-java/issues/343)) ([2663a25](https://github.com/anthropics/anthropic-sdk-java/commit/2663a2529dd4c3b79234efb3c0acd7d9b73c5811))


### Bug Fixes

* **client:** add models ([1c84fd2](https://github.com/anthropics/anthropic-sdk-java/commit/1c84fd2087cf14553c5a414880d96f9d878ae8cd))
* **client:** align skills Body.of() with custom multipart files type ([#189](https://github.com/anthropics/anthropic-sdk-java/issues/189)) ([fd17ff7](https://github.com/anthropics/anthropic-sdk-java/commit/fd17ff7e00e9201116f828b2786e613cd37b621b))
* **client:** convert enum values to the param enum class in toParam() ([31ca943](https://github.com/anthropics/anthropic-sdk-java/commit/31ca943ae2298c0030a225abb6b309437094bf22))
* **client:** delegate type() in StructuredContentBlock wrappers ([#191](https://github.com/anthropics/anthropic-sdk-java/issues/191)) ([1194dae](https://github.com/anthropics/anthropic-sdk-java/commit/1194dae9b49ddb6874995bd59b223149744ffe94))
* **client:** don't throw when accumulating a tool call truncated by max_tokens ([#200](https://github.com/anthropics/anthropic-sdk-java/issues/200)) ([711d1d8](https://github.com/anthropics/anthropic-sdk-java/commit/711d1d8ae64a64540c976f119290826cefef8970))
* **messages:** accumulate an empty tool_use input as {} rather than missing ([#382](https://github.com/anthropics/anthropic-sdk-java/issues/382)) ([68c8ae1](https://github.com/anthropics/anthropic-sdk-java/commit/68c8ae16fa7f8fdc1473129e66942584f09c0967))
* **streaming:** apply all message_delta fields when accumulating streamed messages ([#197](https://github.com/anthropics/anthropic-sdk-java/issues/197)) ([4530957](https://github.com/anthropics/anthropic-sdk-java/commit/4530957b94df8506cce2334e017d2ce71ee80878))


### Chores

* **ci:** run breaking-change detection as a ci.yml job on every push ([db3a17b](https://github.com/anthropics/anthropic-sdk-java/commit/db3a17bbe81575625036f82e6f0d3e3d7dd03061))
* **internal:** codegen related update ([0f36423](https://github.com/anthropics/anthropic-sdk-java/commit/0f36423f144bb63574d4eec1344716ecf6206f3c))


### Documentation

* **api:** clarify that user profile name is optional for resold profiles ([ab0287e](https://github.com/anthropics/anthropic-sdk-java/commit/ab0287ee203189c59a0dc5906f01cf8efd9ee029))
* **contributing:** describe the mock server the scripts actually run ([#384](https://github.com/anthropics/anthropic-sdk-java/issues/384)) ([0a17d61](https://github.com/anthropics/anthropic-sdk-java/commit/0a17d61a054621b4edad76011027bceceeb20843))

## 2.53.0 (2026-08-07)

Full Changelog: [v2.52.0...v2.53.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.52.0...v2.53.0)

### Features

* **api:** add `mid-conversation-tool-changes-2026-07-01` beta ([02bf73e](https://github.com/anthropics/anthropic-sdk-java/commit/02bf73e535e123386690b1b2b37b3b8a2474cd41))
* **api:** add support for session budgets, advisor tool, pinned inference location and skills auto-loading from GitHub ([ae84c87](https://github.com/anthropics/anthropic-sdk-java/commit/ae84c87e4ff52b1440b1fe3e05bfcaab771a98b6))
* **client:** add accessors for properties shared across union variants ([c61dd17](https://github.com/anthropics/anthropic-sdk-java/commit/c61dd17606f41fec474d7783a57014c9093ec79e))


### Bug Fixes

* **client:** add id()/toolUseId() delegating accessors to StructuredContentBlock wrappers ([#183](https://github.com/anthropics/anthropic-sdk-java/issues/183)) ([c69c3a3](https://github.com/anthropics/anthropic-sdk-java/commit/c69c3a3d2df125418974b91bc9a6858fc4387f79))


### Chores

* **api:** remove retired Claude Opus 4.1 models ([003af97](https://github.com/anthropics/anthropic-sdk-java/commit/003af97ca585fef2f1d858480e7e694ef098bfd5))
* **docs:** small updates to descriptions ([7faf29c](https://github.com/anthropics/anthropic-sdk-java/commit/7faf29c865a0c6025d54dcb9b94509128a8d5add))
* **docs:** updates to a few documentation strings ([1e66bdc](https://github.com/anthropics/anthropic-sdk-java/commit/1e66bdc615b61eb05ecab20a281b5cafe00836fd))

## 2.52.0 (2026-07-24)

Full Changelog: [v2.51.0...v2.52.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.51.0...v2.52.0)

### Features

* **api:** add claude-opus-5 model ([fb245bd](https://github.com/anthropics/anthropic-sdk-java/commit/fb245bd1b9721ba8e642f1a1cc48b9893b4bbd78))
* **api:** add tool addition/removal blocks and tool_change events ([fb245bd](https://github.com/anthropics/anthropic-sdk-java/commit/fb245bd1b9721ba8e642f1a1cc48b9893b4bbd78))
* **api:** expand client-side fallback credit token types and add server-side fallbacks default option ([fb245bd](https://github.com/anthropics/anthropic-sdk-java/commit/fb245bd1b9721ba8e642f1a1cc48b9893b4bbd78))

## 2.51.0 (2026-07-23)

Full Changelog: [v2.50.0...v2.51.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.50.0...v2.51.0)

### Features

* **api:** add new stop reason 'model_context_window_exceeded' ([f4b644e](https://github.com/anthropics/anthropic-sdk-java/commit/f4b644ef3ba1cd6726bb3aed879eb5a36101ca3f))


### Bug Fixes

* refer to the CLI as `ant` in NoCredentialsException ([#170](https://github.com/anthropics/anthropic-sdk-java/issues/170)) ([1bc2be9](https://github.com/anthropics/anthropic-sdk-java/commit/1bc2be998422fc17267268b7742fbaaa2ccff890))

## 2.50.0 (2026-07-22)

Full Changelog: [v2.49.1...v2.50.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.49.1...v2.50.0)

### Features

* **api:** add support for Managed Agents model effort, initial session events, and threads delta streaming ([e312432](https://github.com/anthropics/anthropic-sdk-java/commit/e31243247e54acbea9df93f541124d1062e7ef55))

## 2.49.1 (2026-07-21)

Full Changelog: [v2.49.0...v2.49.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.49.0...v2.49.1)

### Chores

* **api:** add support for new refusal category ([40db9c7](https://github.com/anthropics/anthropic-sdk-java/commit/40db9c7d5d847ec22d1aaf968421db73701e21cc))
* **client:** docs updates ([5b25c27](https://github.com/anthropics/anthropic-sdk-java/commit/5b25c27b593c2aeead62df707238236b9cde0dac))
* **docs:** small updates ([99a2a8c](https://github.com/anthropics/anthropic-sdk-java/commit/99a2a8c368f112a435bfb2977e3ab1bbe00166bc))
* **docs:** small updates ([adc11f5](https://github.com/anthropics/anthropic-sdk-java/commit/adc11f5dd1ac1bef357553b3baf11a503164a58e))
* **internal:** codegen related update ([9d85f79](https://github.com/anthropics/anthropic-sdk-java/commit/9d85f79e551952907923d528a3fea27cb08d5720))

## 2.49.0 (2026-07-16)

Full Changelog: [v2.48.0...v2.49.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.48.0...v2.49.0)

### Features

* **api:** add support for dreaming ([836ee60](https://github.com/anthropics/anthropic-sdk-java/commit/836ee60391f5188d27dbc97903f40377df4f240a))
* **api:** add support for MCP Tunnels ([a05c5cf](https://github.com/anthropics/anthropic-sdk-java/commit/a05c5cfd632dc6f5a59ef84b34e14160bdc483bf))
* **helpers:** add session delta accumulator for agent.message previews ([#123](https://github.com/anthropics/anthropic-sdk-java/issues/123)) ([fc902ed](https://github.com/anthropics/anthropic-sdk-java/commit/fc902ed1b0be11f84751da83e748acd16428bcd5))


### Chores

* **docs:** small updates to field descriptions ([6405877](https://github.com/anthropics/anthropic-sdk-java/commit/6405877c46bcfe8a276d4ff1d85e15ab1cf5f35d))
* **docs:** update model example ([f940d27](https://github.com/anthropics/anthropic-sdk-java/commit/f940d27dee46ac7ab2b2bd5651b40375ce4b01bf))
* **docs:** updates to descriptions and examples ([cd1d008](https://github.com/anthropics/anthropic-sdk-java/commit/cd1d008c321afe579a19e4591a27b97f9adfd5b7))

## 2.48.0 (2026-07-02)

Full Changelog: [v2.47.1...v2.48.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.47.1...v2.48.0)

### Features

* **api:** add agent-memory-2026-07-22 beta header ([6603879](https://github.com/anthropics/anthropic-sdk-java/commit/66038797a7e1e4a57f41a1d6662e859e7e604116))

## 2.47.1 (2026-07-01)

Full Changelog: [v2.47.0...v2.47.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.47.0...v2.47.1)

### Chores

* **api:** remove some nonfunctional types from the SDKs ([2f92a48](https://github.com/anthropics/anthropic-sdk-java/commit/2f92a48d5e6b7dde8efebc493c96def5ddcbe523))

## 2.47.0 (2026-06-30)

Full Changelog: [v2.46.0...v2.47.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.46.0...v2.47.0)

### Features

* **api:** add support for Managed Agents event delta streaming, agent overrides, reverse pagination, vault credential injection scoping, and agent and deployment webhook events ([5eed04b](https://github.com/anthropics/anthropic-sdk-java/commit/5eed04b793a44b9d3dabbafe079d88ba0ac6651f))

## 2.46.0 (2026-06-30)

Full Changelog: [v2.45.0...v2.46.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.45.0...v2.46.0)

### Features

* **api:** add support for claude-sonnet-5 ([444f054](https://github.com/anthropics/anthropic-sdk-java/commit/444f0543f992b03e551a10796f78256dcce21bee))

## 2.45.0 (2026-06-29)

Full Changelog: [v2.44.1...v2.45.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.44.1...v2.45.0)

### Features

* **api:** add support for 20260318 web fetch and support tools ([f38d0e6](https://github.com/anthropics/anthropic-sdk-java/commit/f38d0e64a16157f7e1b0be5f2c8229c2b54bf206))


### Bug Fixes

* add web tools 20260318 delegate overloads to StructuredMessageCreateParams ([#120](https://github.com/anthropics/anthropic-sdk-java/issues/120)) ([a66f7a3](https://github.com/anthropics/anthropic-sdk-java/commit/a66f7a38e1c486489bca87d0d61ecb2ee3f925b2))

## 2.44.1 (2026-06-26)

Full Changelog: [v2.44.0...v2.44.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.44.0...v2.44.1)

### Bug Fixes

* **bedrock:** use daemon threads for the SSE transcoding pool ([#97](https://github.com/anthropics/anthropic-sdk-java/issues/97)) ([0678c4d](https://github.com/anthropics/anthropic-sdk-java/commit/0678c4d7bb52d2376cce2155bbcbf52894449fab))
* skill creation ([#119](https://github.com/anthropics/anthropic-sdk-java/issues/119)) ([5dadc03](https://github.com/anthropics/anthropic-sdk-java/commit/5dadc03465a357f2dd06163bb35cde072c246a20))


### Chores

* **api:** accept user profile ID's when counting tokens ([ee8b72d](https://github.com/anthropics/anthropic-sdk-java/commit/ee8b72dd7f05975bdfa881b2248d8298a4277ad9))
* delete unnecessary dir ([#108](https://github.com/anthropics/anthropic-sdk-java/issues/108)) ([35a9662](https://github.com/anthropics/anthropic-sdk-java/commit/35a9662f79a623404e3fd2caa88d5a7a2a66cf72))
* **docs:** updates to descriptions and example values ([6686e6b](https://github.com/anthropics/anthropic-sdk-java/commit/6686e6baac7004081cd2f28b23561f276b8b3db8))


### Build System

* add detekt rules ([#109](https://github.com/anthropics/anthropic-sdk-java/issues/109)) ([86b8f8d](https://github.com/anthropics/anthropic-sdk-java/commit/86b8f8d0aa66cbde14e762c19f7fee90cd74e811))
* derive umbrella Dokka aggregation from re-exported modules ([#110](https://github.com/anthropics/anthropic-sdk-java/issues/110)) ([82c00c7](https://github.com/anthropics/anthropic-sdk-java/commit/82c00c7c8f5b341326f05a63ffe8ff16bf60d1bf))

## 2.44.0 (2026-06-24)

Full Changelog: [v2.43.0...v2.44.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.43.0...v2.44.0)

### Features

* **client:** add support for system.message streaming events ([e27e961](https://github.com/anthropics/anthropic-sdk-java/commit/e27e9613a570ddd4981a175fa96617635cb353ca))


### Chores

* **api:** add support for new refusal category ([8c1bd29](https://github.com/anthropics/anthropic-sdk-java/commit/8c1bd29b53721182ec114f214c22eebc3475e2dc))
* **api:** add support for sending User Profile ID in request headers ([8d69cbe](https://github.com/anthropics/anthropic-sdk-java/commit/8d69cbe7a7a5c733e80e0385a971a8f77d98a566))


### Build System

* enable warnings as errors ([#106](https://github.com/anthropics/anthropic-sdk-java/issues/106)) ([43f1430](https://github.com/anthropics/anthropic-sdk-java/commit/43f1430e3077d038a457127e303d7008806e1985))
* fix lock file enforcement for IDEs ([#107](https://github.com/anthropics/anthropic-sdk-java/issues/107)) ([48940e3](https://github.com/anthropics/anthropic-sdk-java/commit/48940e34f71a711efec12bd5f1891129217999ed))

## 2.43.0 (2026-06-18)

Full Changelog: [v2.42.0...v2.43.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.42.0...v2.43.0)

### Features

* **helpers:** introduce x-stainless-helper telemetry + tag the refusal-fallback interceptor ([#91](https://github.com/anthropics/anthropic-sdk-java/issues/91)) ([a14925b](https://github.com/anthropics/anthropic-sdk-java/commit/a14925bb5b3f1495a553e310e57705a597581b62))

## 2.42.0 (2026-06-18)

Full Changelog: [v2.41.1...v2.42.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.41.1...v2.42.0)

### Features

* **api:** add support for new code_execution_20260120 tool ([1a1a6b9](https://github.com/anthropics/anthropic-sdk-java/commit/1a1a6b95c8f742d7bd2197700deec7cc31748e75))

## 2.41.1 (2026-06-18)

Full Changelog: [v2.41.0...v2.41.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.41.0...v2.41.1)

### Chores

* fix release runs-on ([#354](https://github.com/anthropics/anthropic-sdk-java/issues/354)) ([78e23a5](https://github.com/anthropics/anthropic-sdk-java/commit/78e23a5e6e039f9c9efaf92ba60ade54c1e1bea4))


### Build System

* fix signing for publishing ([#90](https://github.com/anthropics/anthropic-sdk-java/issues/90)) ([700f81d](https://github.com/anthropics/anthropic-sdk-java/commit/700f81db9769907966d1c36a1e4469a0ac428f4b))

## 2.41.0 (2026-06-17)

Full Changelog: [v2.40.1...v2.41.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.40.1...v2.41.0)

### Bug Fixes

* **client:** bad model definitions ([96787c6](https://github.com/anthropics/anthropic-sdk-java/commit/96787c65df5a3c5525eb03deded6f2b6de073ae9))
* **foundry:** align baseUrl contract with the other SDKs (/anthropic in baseUrl, no path rewrite) ([#84](https://github.com/anthropics/anthropic-sdk-java/issues/84)) ([e651d93](https://github.com/anthropics/anthropic-sdk-java/commit/e651d930be6c768c509bda3346c32d3cc99ee099))


### Chores

* **api:** remove retired models from API and SDKs ([da1c93d](https://github.com/anthropics/anthropic-sdk-java/commit/da1c93df63141c15199797685008f03e11486d34))
* upgrade all deps ([#73](https://github.com/anthropics/anthropic-sdk-java/issues/73)) ([e57f1b5](https://github.com/anthropics/anthropic-sdk-java/commit/e57f1b5c8e65dc6ca35a597e8480b6f522617b96))


### Styles

* apply formatting ([#88](https://github.com/anthropics/anthropic-sdk-java/issues/88)) ([9c929f7](https://github.com/anthropics/anthropic-sdk-java/commit/9c929f752b43ca54ae2af650a5ea6f7f2c2a5abd))


### Build System

* enabling dependency locking ([#83](https://github.com/anthropics/anthropic-sdk-java/issues/83)) ([7d87ed6](https://github.com/anthropics/anthropic-sdk-java/commit/7d87ed6c9742a63b87f5a2df2b92ff72e79fc341))
* fix runners ([#66](https://github.com/anthropics/anthropic-sdk-java/issues/66)) ([19882bb](https://github.com/anthropics/anthropic-sdk-java/commit/19882bbada3e1ccbd1cb4fc10b011801cd0865fa))
* further cleanups + reorganization ([#78](https://github.com/anthropics/anthropic-sdk-java/issues/78)) ([568600d](https://github.com/anthropics/anthropic-sdk-java/commit/568600df595429c5e40eaf133128ea1b5a2e2ea1))
* make JavaExec tasks build-cacheable + speed up scripts ([#80](https://github.com/anthropics/anthropic-sdk-java/issues/80)) ([218bd30](https://github.com/anthropics/anthropic-sdk-java/commit/218bd301a654825f82fbdd3247627665cfca2117))
* migrate to Kotlin 2.0 metadata and Gradle 9 ([#65](https://github.com/anthropics/anthropic-sdk-java/issues/65)) ([32cc293](https://github.com/anthropics/anthropic-sdk-java/commit/32cc293c8d8950af0bc70126013eae3e546a2401))
* modernize proguard setup ([#71](https://github.com/anthropics/anthropic-sdk-java/issues/71)) ([177b637](https://github.com/anthropics/anthropic-sdk-java/commit/177b6376770a2846c8752584a5b8df4c870a4e15))
* parallelize jackson test passes + trim shrinker input ([#81](https://github.com/anthropics/anthropic-sdk-java/issues/81)) ([d4209ce](https://github.com/anthropics/anthropic-sdk-java/commit/d4209ce850742f4da9d944d6359e6d250a945ac0))
* restructure gradle configs ([#69](https://github.com/anthropics/anthropic-sdk-java/issues/69)) ([c34733e](https://github.com/anthropics/anthropic-sdk-java/commit/c34733e5976b7940356a7fafd3b995530c634322))
* speed up local and CI builds ([#62](https://github.com/anthropics/anthropic-sdk-java/issues/62)) ([78de617](https://github.com/anthropics/anthropic-sdk-java/commit/78de617c06dc8fb31327ec4682649a613860b348))
* update runners ([6481804](https://github.com/anthropics/anthropic-sdk-java/commit/648180482eb5ba489068b157e7d019d1a9c3387d))
* update runners ([#67](https://github.com/anthropics/anthropic-sdk-java/issues/67)) ([59ff3b9](https://github.com/anthropics/anthropic-sdk-java/commit/59ff3b9ba3c9f943d4c32a1e797bfdc1cedcfe82))
* upgrade dokka ([#68](https://github.com/anthropics/anthropic-sdk-java/issues/68)) ([39ae660](https://github.com/anthropics/anthropic-sdk-java/commit/39ae6603ae94179cda46199decc9d88c69c49734))
* use config cache for publishing ([#70](https://github.com/anthropics/anthropic-sdk-java/issues/70)) ([4545c27](https://github.com/anthropics/anthropic-sdk-java/commit/4545c27f1bc25188db227a944583a6941468f966))

## 2.40.1 (2026-06-09)

Full Changelog: [v2.40.0...v2.40.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.40.0...v2.40.1)

### Bug Fixes

* **api:** add `frontier_llm` refusal category ([1627fd3](https://github.com/anthropics/anthropic-sdk-java/commit/1627fd3561cb8594d81e9e384e1191faf27d53d3))

## 2.40.0 (2026-06-09)

Full Changelog: [v2.39.0...v2.40.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.39.0...v2.40.0)

### Features

* **api:** add support for Managed Agents deployments and environment variable credentials ([628720b](https://github.com/anthropics/anthropic-sdk-java/commit/628720bcd5dcc0b34ecf0cbf334cae528e8f0fb3))

## 2.39.0 (2026-06-09)

Full Changelog: [v2.38.0...v2.39.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.38.0...v2.39.0)

### Features

* **api:** add support for claude-mythos-5 and claude-fable-5, with support for server-side fallbacks on refusal ([835fb42](https://github.com/anthropics/anthropic-sdk-java/commit/835fb424738130b382ea12adf8927c2f861eff35))
* **client:** adds client-side fallbacks middleware for API providers that do not support server-side fallbacks ([835fb42](https://github.com/anthropics/anthropic-sdk-java/commit/835fb424738130b382ea12adf8927c2f861eff35))


### Bug Fixes

* 3p middleware ordering ([#34](https://github.com/anthropics/anthropic-sdk-java/issues/34)) ([d01da3a](https://github.com/anthropics/anthropic-sdk-java/commit/d01da3a680148d2531b01e5197642fa87648ef7f))
* **streaming:** merge message_delta usage without dropping or rejecting iterations ([#39](https://github.com/anthropics/anthropic-sdk-java/issues/39)) ([e3af118](https://github.com/anthropics/anthropic-sdk-java/commit/e3af1188f3c0da69b107e312a0c1700167e835dc))

## 2.38.0 (2026-06-06)

Full Changelog: [v2.37.0...v2.38.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.37.0...v2.38.0)

### Features

* **api:** small updates to Managed Agents types ([c7b08d8](https://github.com/anthropics/anthropic-sdk-java/commit/c7b08d808e9edc7a9aa6867b3e7e785c5907c05e))

## 2.37.0 (2026-06-05)

Full Changelog: [v2.36.0...v2.37.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.36.0...v2.37.0)

### Features

* **api:** mark Claude Opus 4.1 as deprecated ([693cbb4](https://github.com/anthropics/anthropic-sdk-java/commit/693cbb4cf1fc7649799cf7181dec8ecbf70c8cb8))

## 2.36.0 (2026-06-04)

Full Changelog: [v2.35.0...v2.36.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.35.0...v2.36.0)

### Features

* **client:** add interceptors support ([565ab77](https://github.com/anthropics/anthropic-sdk-java/commit/565ab77c6feaddfcbe3979bca733e40cbede66ca))


### Bug Fixes

* **client:** allow `.addX` methods on `.toBuilder()` ([5255700](https://github.com/anthropics/anthropic-sdk-java/commit/5255700755c2f1c92ef43141f0279952ac944ebd))
* **streaming:** accumulate citations_delta without crashing on absent citations ([#8](https://github.com/anthropics/anthropic-sdk-java/issues/8)) ([ea1647e](https://github.com/anthropics/anthropic-sdk-java/commit/ea1647e6836a1a587fadf1d2c1dab13844431d4e))
* **streaming:** carry encrypted_content through beta compaction accumulator ([#1248](https://github.com/anthropics/anthropic-sdk-java/issues/1248)) ([ec42069](https://github.com/anthropics/anthropic-sdk-java/commit/ec4206959b107ecd791a74b28132f48384bf2676))
* **streaming:** keep missing citations when accumulating text deltas ([#20](https://github.com/anthropics/anthropic-sdk-java/issues/20)) ([e912eba](https://github.com/anthropics/anthropic-sdk-java/commit/e912ebafac7295e84bc9b6d696287320f291792c))


### Chores

* fix build error in test ([#23](https://github.com/anthropics/anthropic-sdk-java/issues/23)) ([fa53392](https://github.com/anthropics/anthropic-sdk-java/commit/fa53392796f6b0ec930a21a672c90425c2583c72))
* **internal:** build local repo before minting jwt in workflow ([226c529](https://github.com/anthropics/anthropic-sdk-java/commit/226c529668fceb97c8da12fc218659150a312838))
* **internal:** fix branch names ([b66a5d2](https://github.com/anthropics/anthropic-sdk-java/commit/b66a5d2327723cc14b7249359ad3e9aa141f841c))
* **internal:** fix printed pkg url ([c738596](https://github.com/anthropics/anthropic-sdk-java/commit/c738596a58d0d1e2d1154bff3569bcf9794d4b80))
* **internal:** update private repo name ([fc11324](https://github.com/anthropics/anthropic-sdk-java/commit/fc11324b945e5668b4a6a41923c3354bede4f8a0))


### Documentation

* point security reports to Anthropic's HackerOne program ([#10](https://github.com/anthropics/anthropic-sdk-java/issues/10)) ([57040fd](https://github.com/anthropics/anthropic-sdk-java/commit/57040fd103ead1afc3e653ff997138898f0e6b0b))

## 2.35.0 (2026-05-28)

Full Changelog: [v2.34.1...v2.35.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.34.1...v2.35.0)

### Features

* **api:** Add support for claude-opus-4-8, mid-conversation system blocks, and usage.output_tokens_details ([3e4621e](https://github.com/anthropics/anthropic-sdk-java/commit/3e4621e6766fc5f78eaa33f6789f0f801c9a32e8))

## 2.34.1 (2026-05-27)

Full Changelog: [v2.34.0...v2.34.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.34.0...v2.34.1)

### Bug Fixes

* **structured-outputs:** support all nullability annotations ([#1254](https://github.com/anthropics/anthropic-sdk-java/issues/1254)) ([95e4391](https://github.com/anthropics/anthropic-sdk-java/commit/95e439144341b1668b52773f46ce664f25f20ab5))


### Documentation

* replace literal newlines ([c5573d9](https://github.com/anthropics/anthropic-sdk-java/commit/c5573d98efba6a0c36890b6675cfecdc8fe8d808))

## 2.34.0 (2026-05-21)

Full Changelog: [v2.33.0...v2.34.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.33.0...v2.34.0)

### Features

* **api:** Add support for thinking-token-count beta for estimated tokens in thinking block deltas when streaming ([c814c7a](https://github.com/anthropics/anthropic-sdk-java/commit/c814c7a24808d8f82875e02d3cde914fae334321))


### Bug Fixes

* **test:** set required estimatedTokens on BetaThinkingDelta in BetaMessageAccumulatorTest ([04aedf3](https://github.com/anthropics/anthropic-sdk-java/commit/04aedf3c0b19b7c838c04f8fec09e82e4700c48a))

## 2.33.0 (2026-05-19)

Full Changelog: [v2.32.0...v2.33.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.32.0...v2.33.0)

### Features

* **client:** Add support for self-hosted sandboxes in CMA with sandbox helpers ([d519362](https://github.com/anthropics/anthropic-sdk-java/commit/d5193622daa045073af0244a1fec4ae78131c205))

## 2.32.0 (2026-05-13)

Full Changelog: [v2.31.0...v2.32.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.31.0...v2.32.0)

### Features

* **api:** Add BetaManagedAgentsSearchResultBlock types ([253feaa](https://github.com/anthropics/anthropic-sdk-java/commit/253feaad3ecbf3693985ffa205baa1b51e8972e7))
* **api:** Add support for cache diagnostics beta ([7a32231](https://github.com/anthropics/anthropic-sdk-java/commit/7a3223122c72898bcfbbd1385f2aaba1daa1824b))
* **mcp:** add mcp tool helpers ([#1161](https://github.com/anthropics/anthropic-sdk-java/issues/1161)) ([5d58812](https://github.com/anthropics/anthropic-sdk-java/commit/5d58812cba85153534f9eabba9bc256d289295c7))


### Chores

* **api:** spec updates ([3cd6b5b](https://github.com/anthropics/anthropic-sdk-java/commit/3cd6b5b9b4948d7f80cc236a8ed360eac24b818c))

## 2.31.0 (2026-05-11)

Full Changelog: [v2.30.0...v2.31.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.30.0...v2.31.0)

### Features

* **client:** improve logging ([bbd371e](https://github.com/anthropics/anthropic-sdk-java/commit/bbd371ef81059aca81f2ec6b62ae279e80b5ab3d))


### Chores

* fix concurrent tests with log output pollution ([80cf0cf](https://github.com/anthropics/anthropic-sdk-java/commit/80cf0cf05d6ee2cdae74406d475ce252880cf219))
* re-applying logging change ([68e5c07](https://github.com/anthropics/anthropic-sdk-java/commit/68e5c071ca978743e9d45f28f3e564711c33165e))
* redact api-key headers in debug logs ([3bca768](https://github.com/anthropics/anthropic-sdk-java/commit/3bca768637738a646ab1f06d44306ae23391fdd6))

## 2.30.0 (2026-05-06)

Full Changelog: [v2.29.0...v2.30.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.29.0...v2.30.0)

### Features

* **api:** add support for Managed Agents multiagents and outcomes, webhooks, vault validation ([e641d5f](https://github.com/anthropics/anthropic-sdk-java/commit/e641d5fef03fb832064d933326be8b0294e4ab0c))
* **api:** add support for Managed Agents multiagents and outcomes, webhooks, vault validation ([6067599](https://github.com/anthropics/anthropic-sdk-java/commit/60675993a7c520e7fb74d02dc797d64e854d58e8))
* **client:** support proxy authentication ([d91fea2](https://github.com/anthropics/anthropic-sdk-java/commit/d91fea2762368d5b52296dddd36e1b9b67ff1bf5))


### Bug Fixes

* **api:** Adjust webhook configuration ([34ea5b4](https://github.com/anthropics/anthropic-sdk-java/commit/34ea5b41cb152df7abdc9d5e43949817c74d4375))


### Chores

* fix merge errors ([c390c20](https://github.com/anthropics/anthropic-sdk-java/commit/c390c200d0fb228caaebb7c14ae22fa72bec22b9))

## 2.29.0 (2026-05-05)

Full Changelog: [v2.28.0...v2.29.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.28.0...v2.29.0)

### Features

* **client:** allow targeting a workspace for OIDC federation token exchange ([578003a](https://github.com/anthropics/anthropic-sdk-java/commit/578003afed53205ed23789845fc7ed0153ed1100))


### Performance Improvements

* **client:** create one json mapper ([556ef49](https://github.com/anthropics/anthropic-sdk-java/commit/556ef492e5a668f1964147b41808ca47a26bb906))


### Chores

* remove duplicated dokka setup ([d6b94f4](https://github.com/anthropics/anthropic-sdk-java/commit/d6b94f49fd06f0ceaf6293880e03e7ba95d95d41))


### Documentation

* remove bad semicolon ([ffb078b](https://github.com/anthropics/anthropic-sdk-java/commit/ffb078b8285c3a52c45502dabac5ed1890460db8))

## 2.28.0 (2026-05-04)

Full Changelog: [v2.27.0...v2.28.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.27.0...v2.28.0)

### Features

* **api:** improve Managed Agents APIs ([8453f3e](https://github.com/anthropics/anthropic-sdk-java/commit/8453f3e714d45d55c2077156abc680048c8e4aaa))
* **client:** add Workload Identity Federation, interactive OAuth, and auth profiles ([b5f1d02](https://github.com/anthropics/anthropic-sdk-java/commit/b5f1d0237d7bf952a6de2289c8ae38dc67d9fff6))
* **client:** more robust error parsing ([d523547](https://github.com/anthropics/anthropic-sdk-java/commit/d523547299cc4a9c7c1030bfda9868b904fff2c7))
* support setting headers via env ([03bb766](https://github.com/anthropics/anthropic-sdk-java/commit/03bb766528d32ed59ee4a3b238d206403d9c1ccf))


### Chores

* fix lint error ([59f5446](https://github.com/anthropics/anthropic-sdk-java/commit/59f5446133346425d2bd190089c6d25534b7bace))


### Documentation

* clarify forwards compat behavior ([f48cfb4](https://github.com/anthropics/anthropic-sdk-java/commit/f48cfb4ec51d224936ef96e367517d86236cd465))

## 2.27.0 (2026-04-23)

Full Changelog: [v2.26.0...v2.27.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.26.0...v2.27.0)

### Features

* **api:** CMA Memory public beta ([d95526a](https://github.com/anthropics/anthropic-sdk-java/commit/d95526a079a3aa875e73ae3b2da15f29d69addc6))


### Bug Fixes

* **api:** fix errors in api spec ([9d5a18a](https://github.com/anthropics/anthropic-sdk-java/commit/9d5a18a1e2bc9f579f30dc3abd7d4cc3458999a7))
* **api:** restore missing features ([e737fbf](https://github.com/anthropics/anthropic-sdk-java/commit/e737fbf367c0470ffd3aa816e813ce20514bf291))


### Chores

* add missing methods ([5984a2f](https://github.com/anthropics/anthropic-sdk-java/commit/5984a2f0181aa44157b5fd57bdc3ecd0f20d37c9))
* **client:** stable title ([4c4f2ce](https://github.com/anthropics/anthropic-sdk-java/commit/4c4f2cefffae98c1f97cdc966c539e5f8b0c9e0e))
* **tests:** bump steady to v0.22.1 ([ef1bbca](https://github.com/anthropics/anthropic-sdk-java/commit/ef1bbcafbc83b79cf95a6b235a79a0b0c7ec775f))

## 2.26.0 (2026-04-16)

Full Changelog: [v2.25.0...v2.26.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.25.0...v2.26.0)

### Features

* **api:** add claude-opus-4-7, token budgets and user_profiles ([a240f4f](https://github.com/anthropics/anthropic-sdk-java/commit/a240f4f01f60c1eeb73c17c3261f2de559642258))


### Chores

* **ci:** remove release-doctor workflow ([5d22f5b](https://github.com/anthropics/anthropic-sdk-java/commit/5d22f5b0bd8efd88b8b477b133a6e45225c4ac2c))

## 2.25.0 (2026-04-14)

Full Changelog: [v2.24.0...v2.25.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.24.0...v2.25.0)

### Features

* **api:** mark Sonnet and Opus 4 as deprecated ([81c750e](https://github.com/anthropics/anthropic-sdk-java/commit/81c750e06acffb87f317c80360af6c6b420d70b8))


### Bug Fixes

* **streaming:** add missing events ([4ac1b6a](https://github.com/anthropics/anthropic-sdk-java/commit/4ac1b6a507e2fd770a424bbe0d3e9e6f5f15d98c))


### Chores

* **client:** reset .stats.yml ([1d409ea](https://github.com/anthropics/anthropic-sdk-java/commit/1d409eaa60d7e5622bc3aac2403dddd77d5213ef))


### Documentation

* improve examples ([64896b8](https://github.com/anthropics/anthropic-sdk-java/commit/64896b84b4b05054ffa24c7f7666050a04f34ed7))

## 2.24.0 (2026-04-09)

Full Changelog: [v2.23.0...v2.24.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.23.0...v2.24.0)

### Features

* **api:** add beta advisor tool ([346aba2](https://github.com/anthropics/anthropic-sdk-java/commit/346aba2c456202421eab6e31b25d864d8e30473d))
* vertex eu region ([#1127](https://github.com/anthropics/anthropic-sdk-java/issues/1127)) ([f8bd149](https://github.com/anthropics/anthropic-sdk-java/commit/f8bd149bcfcaa404b1e8e96a8cab09d253ca8b10))

## 2.23.0 (2026-04-09)

Full Changelog: [v2.22.0...v2.23.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.22.0...v2.23.0)

### Features

* **api:** Add beta advisor tool ([17d360c](https://github.com/anthropics/anthropic-sdk-java/commit/17d360c1a8c39135a6b50a34c03f13ef2eeabb83))


### Chores

* **client:** add Models enum as option in Managed Agents ([ebd7983](https://github.com/anthropics/anthropic-sdk-java/commit/ebd7983d17cd4335cd384613b7b210f786e69886))

## 2.22.0 (2026-04-08)

Full Changelog: [v2.21.0...v2.22.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.21.0...v2.22.0)

### Features

* **api:** add support for Claude Managed Agents ([f410797](https://github.com/anthropics/anthropic-sdk-java/commit/f4107977660dc8ed894166d79b27ed0c0a291729))
* **bedrock:** Create Bedrock Mantle client ([#1066](https://github.com/anthropics/anthropic-sdk-java/issues/1066)) ([100dfb5](https://github.com/anthropics/anthropic-sdk-java/commit/100dfb577cf0ad2d9a2e15dc9f497ab8701bff56))


### Bug Fixes

* **client:** fix examples for agents ([7c11a93](https://github.com/anthropics/anthropic-sdk-java/commit/7c11a93028f65c5471a3a48bbb45d15bc2ad95d2))
* **internal:** run formatter ([a2aa0c8](https://github.com/anthropics/anthropic-sdk-java/commit/a2aa0c8645b67de892dbfac2bd0f4c9fdec4f299))

## 2.21.0 (2026-04-07)

Full Changelog: [v2.20.0...v2.21.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.20.0...v2.21.0)

### Features

* **api:** Add support for claude-mythos-preview ([b9ea13c](https://github.com/anthropics/anthropic-sdk-java/commit/b9ea13c123baa3c65aaf7ae480fd8c1f59526b58))
* **vertex:** add support for US multi-region endpoint ([8e32b5f](https://github.com/anthropics/anthropic-sdk-java/commit/8e32b5fe85d552c20219624f40514b7f1af2cd42))

## 2.20.0 (2026-04-01)

Full Changelog: [v2.19.0...v2.20.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.19.0...v2.20.0)

### Features

* **api:** add structured stop_details to message responses ([771898a](https://github.com/anthropics/anthropic-sdk-java/commit/771898a6af81dfbf178dc197e3b0d679be1f48ef))


### Chores

* **internal:** client updates ([3300daa](https://github.com/anthropics/anthropic-sdk-java/commit/3300daab031d759976e15a7a2f5fe16be4b8c02f))


### Documentation

* simplify example ([7c36696](https://github.com/anthropics/anthropic-sdk-java/commit/7c366968258f142cf77a023a1131e22ec82c7169))

## 2.19.0 (2026-03-31)

Full Changelog: [v2.18.0...v2.19.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.18.0...v2.19.0)

### Features

* add errorType() method to AnthropicServiceException ([#1031](https://github.com/anthropics/anthropic-sdk-java/issues/1031)) ([c5be332](https://github.com/anthropics/anthropic-sdk-java/commit/c5be332dcc3300609888ada60e137c9ae8bc3091))


### Bug Fixes

* **format:** re-format files after ktfmt upgrade ([fa338cd](https://github.com/anthropics/anthropic-sdk-java/commit/fa338cd5c842ca7c5045460233301206e94735a4))


### Chores

* **ci:** run builds on CI even if only spec metadata changed ([2030200](https://github.com/anthropics/anthropic-sdk-java/commit/20302008c7418e9255ad4941d9fa4a93e1dcf9a9))
* **ci:** skip lint on metadata-only changes ([608b05a](https://github.com/anthropics/anthropic-sdk-java/commit/608b05a3a6390e0ee448ffc6cec60e125b183ee4))
* **internal:** update gitignore ([35e8874](https://github.com/anthropics/anthropic-sdk-java/commit/35e88748f5eb39bb836cd7fb8f1e7b01f7eb9ec5))
* **internal:** update multipart form array serialization ([0d3f304](https://github.com/anthropics/anthropic-sdk-java/commit/0d3f3048c2c70067230c7a7cdc7b1df5f58c6371))
* **tests:** bump steady to v0.19.4 ([b277312](https://github.com/anthropics/anthropic-sdk-java/commit/b277312d3cfc3e1a5ca77e04e1fbe8326aab6d82))
* **tests:** bump steady to v0.19.5 ([04ae00a](https://github.com/anthropics/anthropic-sdk-java/commit/04ae00aa08a1c1e693174d48203cef541747bd1d))
* **tests:** bump steady to v0.19.6 ([4871d3a](https://github.com/anthropics/anthropic-sdk-java/commit/4871d3af0aece43a4aebd6b63051f6bc35a8812e))
* **tests:** bump steady to v0.19.7 ([c2b26b9](https://github.com/anthropics/anthropic-sdk-java/commit/c2b26b9d4ecfa43418f85eb62f90921715ef24f3))
* **tests:** bump steady to v0.20.1 ([372a97f](https://github.com/anthropics/anthropic-sdk-java/commit/372a97fc334fd54693bcef45281f7abb06cd408a))
* **tests:** bump steady to v0.20.2 ([4118af2](https://github.com/anthropics/anthropic-sdk-java/commit/4118af279be76957fb8aedbbbdc3e45ebd3b81d3))

## 2.18.0 (2026-03-18)

Full Changelog: [v2.17.0...v2.18.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.17.0...v2.18.0)

### Features

* **api:** manual updates ([c938f65](https://github.com/anthropics/anthropic-sdk-java/commit/c938f65781df9576a991d73218ac0f30c3c5601f))
* **api:** manual updates ([ea3c82f](https://github.com/anthropics/anthropic-sdk-java/commit/ea3c82fb0162e734a909fdac3cebcaeb836cac71))


### Bug Fixes

* **client:** allow updating header/query affecting fields in `toBuilder()` ([81c22ee](https://github.com/anthropics/anthropic-sdk-java/commit/81c22eea986a18ecbb3b0ee75b858ab073c6bcdc))


### Chores

* **internal:** tweak CI branches ([34b9875](https://github.com/anthropics/anthropic-sdk-java/commit/34b9875680a181f9c0b6adcff062e58ea83ab378))
* **internal:** update retry delay tests ([704bc83](https://github.com/anthropics/anthropic-sdk-java/commit/704bc83fb4adf2648f43a6e09a569eec7fae78ba))

## 2.17.0 (2026-03-16)

Full Changelog: [v2.16.1...v2.17.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.16.1...v2.17.0)

### Features

* **api:** GA thinking-display-setting ([422b461](https://github.com/anthropics/anthropic-sdk-java/commit/422b461b862c4260a426fb31e3f3db34479ddbf4))

## 2.16.1 (2026-03-11)

Full Changelog: [v2.16.0...v2.16.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.16.0...v2.16.1)

### Bug Fixes

* **client:** correct "exactly one" check in JSON schema validator ([#309](https://github.com/anthropics/anthropic-sdk-java/issues/309)) ([6e58ba9](https://github.com/anthropics/anthropic-sdk-java/commit/6e58ba95500b8eaf5b8810c3c7d407ec1bc24375))
* **tests:** declare baseUrl field in RetryingHttpClientTest ([#1003](https://github.com/anthropics/anthropic-sdk-java/issues/1003)) ([4546f83](https://github.com/anthropics/anthropic-sdk-java/commit/4546f832613b67f80990c2f85ff2b62e7187f872))


### Chores

* **internal:** codegen related update ([7a3a942](https://github.com/anthropics/anthropic-sdk-java/commit/7a3a942c81733e896c380a84e0419db1890bf112))
* **internal:** codegen related update ([a293049](https://github.com/anthropics/anthropic-sdk-java/commit/a293049d665ddc9fc6ab9b92f752d72d128ed981))

## 2.16.0 (2026-03-06)

Full Changelog: [v2.15.0...v2.16.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.15.0...v2.16.0)

### Features

* **api:** change array_format to brackets ([f9eef6e](https://github.com/anthropics/anthropic-sdk-java/commit/f9eef6ecfdfc0e4ab88a089814412ff0cbf2b04c))
* **api:** chore(config): clean up model enum list ([#31](https://github.com/anthropics/anthropic-sdk-java/issues/31)) ([b19aa51](https://github.com/anthropics/anthropic-sdk-java/commit/b19aa51b22b53448ad11252b5f546d6fb7dc711e))
* **api:** remove publishing section from cli target ([f802cb0](https://github.com/anthropics/anthropic-sdk-java/commit/f802cb0b4cffaaf618c51c630b61275c888d742f))
* **client:** support memory tools ([#853](https://github.com/anthropics/anthropic-sdk-java/issues/853)) ([f824954](https://github.com/anthropics/anthropic-sdk-java/commit/f8249549dadd9761bf844b5f95f9a497624c894a))
* **tests:** update mock server ([1ec509c](https://github.com/anthropics/anthropic-sdk-java/commit/1ec509c7fa541309bd5c21226e5a8c1737410fe4))


### Bug Fixes

* clear last tool response when user sets next params ([#895](https://github.com/anthropics/anthropic-sdk-java/issues/895)) ([5b082a0](https://github.com/anthropics/anthropic-sdk-java/commit/5b082a0121726ea1699d84b202e91203293120f1))
* **client:** update model references from claude-4-sonnet-20250514 to claude-sonnet-4-5 ([746d5da](https://github.com/anthropics/anthropic-sdk-java/commit/746d5da19056a51be7ff5944ae02f13c75ff9859))
* set Accept header in more places ([bc159c8](https://github.com/anthropics/anthropic-sdk-java/commit/bc159c81f3d8db19547743b6245334ba865db73d))


### Chores

* drop apache dependency ([ee7f3d4](https://github.com/anthropics/anthropic-sdk-java/commit/ee7f3d492c91958fa7fe5ca73195dd2fa96284d4))
* **internal:** codegen related update ([159c037](https://github.com/anthropics/anthropic-sdk-java/commit/159c0376d6ad217e6f6eb675b5e56b94259be553))
* **internal:** expand imports ([6a3adca](https://github.com/anthropics/anthropic-sdk-java/commit/6a3adca5f3ba072dbf10e3d95c3dd6116f64b353))
* make `Properties` more resilient to `null` ([5c7ad57](https://github.com/anthropics/anthropic-sdk-java/commit/5c7ad57d2a9c6ee69fe1c96a6cd8e5e2ada67f87))
* rename method to avoid conflict ([b9b400d](https://github.com/anthropics/anthropic-sdk-java/commit/b9b400dbd836080a1a4f5cf9eca2a2895e56430c))
* **tests:** unskip tests that are now supported in steady ([8cad6ac](https://github.com/anthropics/anthropic-sdk-java/commit/8cad6ac00c3e7cf25666c22bee7b823bd561ba07))


### Documentation

* additional structured outputs documentation ([#302](https://github.com/anthropics/anthropic-sdk-java/issues/302)) ([3b1f131](https://github.com/anthropics/anthropic-sdk-java/commit/3b1f131312954856ecdaa66f06741e1e5f86d81d))
* streamline README and rebrand to Claude SDK ([#815](https://github.com/anthropics/anthropic-sdk-java/issues/815)) ([6b550bf](https://github.com/anthropics/anthropic-sdk-java/commit/6b550bf8e9a3106a521eeabbda9b12240ab3bb3f))

## 2.15.0 (2026-02-19)

Full Changelog: [v2.14.0...v2.15.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.14.0...v2.15.0)

### Features

* **api:** Add top-level cache control (automatic caching) ([836d140](https://github.com/anthropics/anthropic-sdk-java/commit/836d1404cc10991d4a2924f419ed30c4dbf45bd6))
* **api:** Deprecate haiku-3 ([a04dca8](https://github.com/anthropics/anthropic-sdk-java/commit/a04dca8b80e54b8452f17c325bae0cd56e238346))
* **api:** fix shared UserLocation and error code types ([8b2a797](https://github.com/anthropics/anthropic-sdk-java/commit/8b2a797e1188dbebaa9993f827ab403475e301ab))
* **api:** manual updates ([148cd98](https://github.com/anthropics/anthropic-sdk-java/commit/148cd98279808a746f7912f5df53600963d1b595))
* **api:** Releasing claude-sonnet-4-6 ([b32f5d2](https://github.com/anthropics/anthropic-sdk-java/commit/b32f5d2f33ccc2770713316b5b8c6c025d4e6b3a))
* **client:** add connection pooling option ([5064a08](https://github.com/anthropics/anthropic-sdk-java/commit/5064a0881e55871091f30b9a59e3760cb36e50f2))


### Bug Fixes

* **api:** fix spec errors ([5f7a7e6](https://github.com/anthropics/anthropic-sdk-java/commit/5f7a7e685adc648be1ad90f6f43e512c4bbb31a0))
* resolve build issues ([#829](https://github.com/anthropics/anthropic-sdk-java/issues/829)) ([f72bfa9](https://github.com/anthropics/anthropic-sdk-java/commit/f72bfa9812e91516d4f7ac7d14c204736a60455c))
* resolve changed ref ([#833](https://github.com/anthropics/anthropic-sdk-java/issues/833)) ([29ecece](https://github.com/anthropics/anthropic-sdk-java/commit/29ececed9a903c34de6e41034134aedd0350755b))


### Chores

* **internal:** make `OkHttp` constructor internal ([eadeb1b](https://github.com/anthropics/anthropic-sdk-java/commit/eadeb1bc26897d54812cf3f341be66fe4bd061e3))
* **internal:** update `TestServerExtension` comment ([01ee3fb](https://github.com/anthropics/anthropic-sdk-java/commit/01ee3fb2cc094e7670f7089da393e067df18488b))
* update mock server docs ([034370b](https://github.com/anthropics/anthropic-sdk-java/commit/034370b91452dc00c2ccda426abede5e2c9e27ba))

## 2.14.0 (2026-02-07)

Full Changelog: [v2.13.0...v2.14.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.13.0...v2.14.0)

### Features

* **api:** add support for speed mode ([82451ae](https://github.com/anthropics/anthropic-sdk-java/commit/82451aecd28a96012c91607a38450cbb37196b91))


### Chores

* **internal:** make BedrockBackendTest resilient to ambient AWS config ([1d32ff0](https://github.com/anthropics/anthropic-sdk-java/commit/1d32ff0f47f9602459aec8742769ee149edf126f))
* **internal:** upgrade AssertJ ([497621a](https://github.com/anthropics/anthropic-sdk-java/commit/497621a1b0a7974660b3ecd7b2b32ff4e7361dd1))

## 2.13.0 (2026-02-05)

Full Changelog: [v2.12.0...v2.13.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.12.0...v2.13.0)

### Features

* add warning for thinking enabled usage on new model ([#801](https://github.com/anthropics/anthropic-sdk-java/issues/801)) ([ad68dfc](https://github.com/anthropics/anthropic-sdk-java/commit/ad68dfc0e7a79959a55c02fa1a21a1e219146c45))
* **api:** Release Claude Opus 4.6, adaptive thinking, and other features ([9014e16](https://github.com/anthropics/anthropic-sdk-java/commit/9014e165f2ebbc9849734e46efdf62d18640ae1b))


### Chores

* **ci:** remove claude-code-review workflow ([c623793](https://github.com/anthropics/anthropic-sdk-java/commit/c6237933265dc2055a94c2ee593d929b2a134fbe))
* **internal:** allow passing args to `./scripts/test` ([509badc](https://github.com/anthropics/anthropic-sdk-java/commit/509badcffb650ca89cf7c840612660c9f0707b65))
* remove claude-code-review workflow ([c623793](https://github.com/anthropics/anthropic-sdk-java/commit/c6237933265dc2055a94c2ee593d929b2a134fbe))
* remove claude-code-review workflow ([d578437](https://github.com/anthropics/anthropic-sdk-java/commit/d5784375d96776692817087672e2915063d7f79d))

## 2.12.0 (2026-01-29)

Full Changelog: [v2.11.1...v2.12.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.11.1...v2.12.0)

### Features

* add output_config to message create params ([4c4bb5d](https://github.com/anthropics/anthropic-sdk-java/commit/4c4bb5ddfe4d31c28c15f2ed2528825512bf2216))
* **api:** Add new methods to tests ([#748](https://github.com/anthropics/anthropic-sdk-java/issues/748)) ([2c2ebdc](https://github.com/anthropics/anthropic-sdk-java/commit/2c2ebdc6a732b4adf595dbe1b422da1b02fc000f))
* **api:** add support for Structured Outputs in the Messages API ([50fb232](https://github.com/anthropics/anthropic-sdk-java/commit/50fb232ce00498c664a28f53bbee09539665aba5))
* **api:** adds support for Claude Opus 4.5, Effort, Advance Tool Use Features, Autocompaction, and Computer Use v5 ([4689271](https://github.com/anthropics/anthropic-sdk-java/commit/4689271c4dba2de056356d314429af36b7ad7205))
* **api:** migrate sending message format in output_config rather than output_format ([c0103c6](https://github.com/anthropics/anthropic-sdk-java/commit/c0103c6f83ce4df65bab9aaa7def6d628c644a64))
* **api:** migrate sending message format in output_config rather than output_format ([a6ea665](https://github.com/anthropics/anthropic-sdk-java/commit/a6ea6657640fcd0ec4c9645503d0d87843ec094b))
* **client:** add `HttpRequest#url()` method ([49afe52](https://github.com/anthropics/anthropic-sdk-java/commit/49afe52d1f478b167d343a94e703d75abc5e09ba))
* **client:** allow configuring dispatcher executor service ([60554ea](https://github.com/anthropics/anthropic-sdk-java/commit/60554eafb104057399672deefe0bbdb9b82c64bb))
* **client:** send `X-Stainless-Kotlin-Version` header ([d7bffd2](https://github.com/anthropics/anthropic-sdk-java/commit/d7bffd2117fb4602e13feb18f1dbd36178077e26))
* **client:** support Anthropic models on Microsoft Foundry ([#698](https://github.com/anthropics/anthropic-sdk-java/issues/698)) ([8077051](https://github.com/anthropics/anthropic-sdk-java/commit/80770511530e0a897d55aeebcaa307d679147f1d))


### Bug Fixes

* **client:** BetaMessageAccumulator crash on empty tool input ([e0fe678](https://github.com/anthropics/anthropic-sdk-java/commit/e0fe6788bd8a5529fdc493e73cbc532497622bc3))
* **client:** cancel okhttp call when future cancelled ([b52f783](https://github.com/anthropics/anthropic-sdk-java/commit/b52f7831db730af1e398df4362b84002f82d025e))
* **client:** disallow coercion from float to int ([492286b](https://github.com/anthropics/anthropic-sdk-java/commit/492286bc3dfe1848cfa4b3002f0578124a68b00f))
* **client:** fully respect max retries ([e593174](https://github.com/anthropics/anthropic-sdk-java/commit/e593174c6fd274c420329614bcffae64dfd80b00))
* **client:** implement visitToolSearchToolResult for Beta Accumulator ([41191ed](https://github.com/anthropics/anthropic-sdk-java/commit/41191edae162caaf9572c5d1d786160413bdc39c))
* **client:** preserve time zone in lenient date-time parsing ([8e7204c](https://github.com/anthropics/anthropic-sdk-java/commit/8e7204cedd05e2362f816d1ce5318073914b268f))
* **client:** remove duplicate outputConfig parameters ([b1c37b8](https://github.com/anthropics/anthropic-sdk-java/commit/b1c37b8f3219b4014a2bea2e35eb91a3df4208d1))
* **client:** run linter ([73e141d](https://github.com/anthropics/anthropic-sdk-java/commit/73e141d1df0cd094f6544b2bd51d5fccf989f28a))
* **client:** send retry count header for max retries 0 ([e593174](https://github.com/anthropics/anthropic-sdk-java/commit/e593174c6fd274c420329614bcffae64dfd80b00))
* date time deserialization leniency ([f6f7ad1](https://github.com/anthropics/anthropic-sdk-java/commit/f6f7ad13a7774c92079dbed38944369f519ebcf8))
* remove duplicate code ([937b34f](https://github.com/anthropics/anthropic-sdk-java/commit/937b34fbf088b9c13fa12b0bf57f47c291313d1c))
* resolve lint error ([db08d1c](https://github.com/anthropics/anthropic-sdk-java/commit/db08d1c5b636cea5587194659931de60a4b88683))
* update failing test ([4a7c7a9](https://github.com/anthropics/anthropic-sdk-java/commit/4a7c7a99456b8c4dd99e1fb0127848858cc21897))


### Chores

* **ci:** add Claude Code GitHub Workflow ([4eec6e8](https://github.com/anthropics/anthropic-sdk-java/commit/4eec6e844e9914150462ccbe017be1f2acfcd34a))
* **ci:** upgrade `actions/github-script` ([18fbb1d](https://github.com/anthropics/anthropic-sdk-java/commit/18fbb1d0728a7ebde9b11837221a8c22c2e56d7a))
* **ci:** upgrade `actions/setup-java` ([de57407](https://github.com/anthropics/anthropic-sdk-java/commit/de574074e5343cc7fcc959db5d5c37fc0f70f467))
* **client:** improve example values ([d579c45](https://github.com/anthropics/anthropic-sdk-java/commit/d579c456548eedab8e5349b494d850bd3d4f2e84))
* **client:** mark claude-3-5-haiku as deprecated ([46bf679](https://github.com/anthropics/anthropic-sdk-java/commit/46bf679190664f37269dabcefcff82c4bad7f899))
* fix merge conflict ([e307fa0](https://github.com/anthropics/anthropic-sdk-java/commit/e307fa0b01207b77210cfc1c6957ca8f4ffbfb5b))
* fix test ([b612010](https://github.com/anthropics/anthropic-sdk-java/commit/b612010dd341f8f7ebcdf2cd719db9f45ef36841))
* format code ([3765903](https://github.com/anthropics/anthropic-sdk-java/commit/37659036c5b84d613ef8757fdf66aac80ce3c766))
* **internal:** clean up maven repo artifact script and add html documentation to repo root ([d319dd7](https://github.com/anthropics/anthropic-sdk-java/commit/d319dd7ac5f06a1a575f5cb9ad8508a4b5d365d3))
* **internal:** correct cache invalidation for `SKIP_MOCK_TESTS` ([7d40d45](https://github.com/anthropics/anthropic-sdk-java/commit/7d40d45c2a2c9b79362150d0a2b939e0224b345c))
* **internal:** depend on packages directly in example ([e593174](https://github.com/anthropics/anthropic-sdk-java/commit/e593174c6fd274c420329614bcffae64dfd80b00))
* **internal:** improve maven repo docs ([852f6dc](https://github.com/anthropics/anthropic-sdk-java/commit/852f6dcc104540ef4871e94de2ed1b9f714f341a))
* **internal:** support uploading Maven repo artifacts to stainless package server ([17e663a](https://github.com/anthropics/anthropic-sdk-java/commit/17e663afa3096c8869bcce18aa2753f23b3320c0))
* **internal:** update `actions/checkout` version ([7fd4f0a](https://github.com/anthropics/anthropic-sdk-java/commit/7fd4f0aeed9b6dee1d94361b0c654339f3cfb5ba))
* **internal:** update maven repo doc to include authentication ([23d5c76](https://github.com/anthropics/anthropic-sdk-java/commit/23d5c762fd608220a520562c66a040a2b642c505))
* **internal:** use different example values for some enums ([5d45a2f](https://github.com/anthropics/anthropic-sdk-java/commit/5d45a2fbd45aa2fb6561063f80bc2ca984a76150))
* test on Jackson 2.14.0 to avoid encountering FasterXML/jackson-databind[#3240](https://github.com/anthropics/anthropic-sdk-java/issues/3240) in tests ([f6f7ad1](https://github.com/anthropics/anthropic-sdk-java/commit/f6f7ad13a7774c92079dbed38944369f519ebcf8))


### Documentation

* remove `$` for better copy-pasteabality ([b2315f9](https://github.com/anthropics/anthropic-sdk-java/commit/b2315f9d756ad473cd52c4daf52590341e9d3bce))

## 2.11.1 (2025-11-19)

Full Changelog: [v2.11.0...v2.11.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.11.0...v2.11.1)

### Bug Fixes

* **structured outputs:** use correct beta header ([ec6d404](https://github.com/anthropics/anthropic-sdk-java/commit/ec6d4047c3ae58496ec32dc5853afd1fcb9fb9e8))

## 2.11.0 (2025-11-14)

Full Changelog: [v2.10.1...v2.11.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.10.1...v2.11.0)

### Features

* **api:** add support for structured outputs beta ([4459de9](https://github.com/anthropics/anthropic-sdk-java/commit/4459de954a86de84cdca9352eaa7d777e8f7e40d))

## 2.10.1 (2025-11-13)

Full Changelog: [v2.10.0...v2.10.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.10.0...v2.10.1)

### Bug Fixes

* **client:** multi-value header serialization ([e5726af](https://github.com/anthropics/anthropic-sdk-java/commit/e5726af6a67a9fe46373873a3eff9bdccc784f6b))

## 2.10.0 (2025-10-29)

Full Changelog: [v2.9.0...v2.10.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.9.0...v2.10.0)

### Features

* **api:** add ability to clear thinking in context management ([bfe013e](https://github.com/anthropics/anthropic-sdk-java/commit/bfe013e6809c708aef7acefcf0a98837fa2db225))
* **api:** adding support for agent skills ([2d74866](https://github.com/anthropics/anthropic-sdk-java/commit/2d748660c0a77ea19952598d662a56bc7f30a278))


### Bug Fixes

* **tests:** provide skills in accumulation tests ([dd2d919](https://github.com/anthropics/anthropic-sdk-java/commit/dd2d91994e6f23d53fa6797ac486e68c26b68369))


### Chores

* **api:** mark older sonnet models as deprecated ([9327c98](https://github.com/anthropics/anthropic-sdk-java/commit/9327c98c44a99ecd8db8c19fef3302fa3680157b))

## 2.9.0 (2025-10-15)

Full Changelog: [v2.8.1...v2.9.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.8.1...v2.9.0)

### Features

* add more helper methods to instantiate union objects ([3e3a4bb](https://github.com/anthropics/anthropic-sdk-java/commit/3e3a4bbab308c457c03e6291c766d499287c0c0b))
* **api:** manual updates ([d2170e9](https://github.com/anthropics/anthropic-sdk-java/commit/d2170e9bf101ee3db876edf62792fba2697748c3))

## 2.8.1 (2025-09-29)

Full Changelog: [v2.8.0...v2.8.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.8.0...v2.8.1)

### Chores

* **client:** add context-management-2025-06-27 beta header ([b6c5683](https://github.com/anthropics/anthropic-sdk-java/commit/b6c56838bc69ba3fe57b683d9c6e168304db9d96))
* **client:** add model-context-window-exceeded-2025-08-26 beta header ([d9d0493](https://github.com/anthropics/anthropic-sdk-java/commit/d9d0493fc7d01cbe03b9805306739c1ab1ebc7c8))

## 2.8.0 (2025-09-29)

Full Changelog: [v2.7.0...v2.8.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.7.0...v2.8.0)

### Features

* **api:** adds support for Claude Sonnet 4.5 and context management features ([c286ab8](https://github.com/anthropics/anthropic-sdk-java/commit/c286ab85ad924205987641240792f1734a0686b8))
* **client:** expose sleeper option ([ca9ce4f](https://github.com/anthropics/anthropic-sdk-java/commit/ca9ce4f05f004acf4118e1621cd8897c2a4be8a0))


### Bug Fixes

* **client:** deserialization of empty objects ([af93581](https://github.com/anthropics/anthropic-sdk-java/commit/af93581b6a56804cbccff3318706716c0b926ddb))
* **client:** ensure single timer is created per client ([ca9ce4f](https://github.com/anthropics/anthropic-sdk-java/commit/ca9ce4f05f004acf4118e1621cd8897c2a4be8a0))
* **client:** incorrect `getPackageVersion` impl ([a8b170b](https://github.com/anthropics/anthropic-sdk-java/commit/a8b170b391da21f2fe4a43d9ba82207c2ff5a2ae))


### Chores

* improve formatter performance ([c57630b](https://github.com/anthropics/anthropic-sdk-java/commit/c57630b565faa7d87192c3cbd3af682868a514f3))
* improve formatter performance ([100e6ad](https://github.com/anthropics/anthropic-sdk-java/commit/100e6adc25f2c09366be2bc85101615e85393817))
* **internal:** change some comment formatting ([f725d58](https://github.com/anthropics/anthropic-sdk-java/commit/f725d582e11284786a10a3813080a335ce283a36))
* **internal:** codegen related update ([14a3c9c](https://github.com/anthropics/anthropic-sdk-java/commit/14a3c9cc526f9a51b80a082496ce50f28bb2b814))
* **internal:** codegen related update ([e6fddb4](https://github.com/anthropics/anthropic-sdk-java/commit/e6fddb403cebdab86243be8ae3c3ec0c3fd6ac74))
* **internal:** fix tests ([cc05673](https://github.com/anthropics/anthropic-sdk-java/commit/cc0567395827e0f7ff289b724a5112da9210f290))

## 2.7.0 (2025-09-10)

Full Changelog: [v2.6.0...v2.7.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.6.0...v2.7.0)

### Features

* **api:** adds support for Documents in tool results ([a299cfd](https://github.com/anthropics/anthropic-sdk-java/commit/a299cfdd8537938f463acab2dc2580b1b19fea84))
* **api:** adds support for web_fetch_20250910 tool ([dec0520](https://github.com/anthropics/anthropic-sdk-java/commit/dec0520beb804087a35f2c898ee739e6abdfaadc))
* **client:** support for Bedrock authorization using API keys ([#279](https://github.com/anthropics/anthropic-sdk-java/issues/279)) ([787d77b](https://github.com/anthropics/anthropic-sdk-java/commit/787d77b8beaa032d6b294b200af44b78e75637b0))


### Bug Fixes

* **accumulator:** add web fetch block handling ([a731cdd](https://github.com/anthropics/anthropic-sdk-java/commit/a731cdde36d8d7b09aa9e1a56d2bac433281dd30))
* **ci:** use java-version 21 for publish step ([165cefb](https://github.com/anthropics/anthropic-sdk-java/commit/165cefbcdc3342253086bd3599997dcd33eed4d4))
* **tests:** add missing web fetch requests usage ([aec8f06](https://github.com/anthropics/anthropic-sdk-java/commit/aec8f060b66669aca94a52c78d3188476c6f3784))

## 2.6.0 (2025-09-02)

Full Changelog: [v2.5.1...v2.6.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.5.1...v2.6.0)

### Features

* **client:** adds support for code-execution-2025-08-26 tool ([da4c57b](https://github.com/anthropics/anthropic-sdk-java/commit/da4c57b12dafe5243a5e06288c946830746622e5))


### Bug Fixes

* **client:** ensure correct binary content type ([197fdd5](https://github.com/anthropics/anthropic-sdk-java/commit/197fdd5433ad9d39b488bb232797084b08bade7f))
* fix casing issue ([c2c5009](https://github.com/anthropics/anthropic-sdk-java/commit/c2c50097e4ea22fbac005fc4083142315384c51b))
* update singularization rules ([afec494](https://github.com/anthropics/anthropic-sdk-java/commit/afec494c858f4231191f8ff80e3a5dfd37f62e82))


### Performance Improvements

* **internal:** make formatting faster ([7c36322](https://github.com/anthropics/anthropic-sdk-java/commit/7c36322f9f664d32a4649f07d0bfc02a3116129b))


### Chores

* **api:** remove unsupported endpoints ([d9b7be3](https://github.com/anthropics/anthropic-sdk-java/commit/d9b7be334b6d949045be9f9ee22f8b80b20c8cda))
* **ci:** add build job ([061df8e](https://github.com/anthropics/anthropic-sdk-java/commit/061df8e7024fc4db78f703510e6e80ff20221974))
* **ci:** reduce log noise ([b91d777](https://github.com/anthropics/anthropic-sdk-java/commit/b91d7779f1263e3f33a6297fab9016e2dc52a74b))
* **client:** refactor closing / shutdown ([f0c796d](https://github.com/anthropics/anthropic-sdk-java/commit/f0c796d723913df6b9465cbb4d0a84d00df21cdd))
* **client:** rename parameter ([197fdd5](https://github.com/anthropics/anthropic-sdk-java/commit/197fdd5433ad9d39b488bb232797084b08bade7f))
* **internal:** dynamically determine included projects ([93db169](https://github.com/anthropics/anthropic-sdk-java/commit/93db169c6cf328e9a7ffca28555264686853001a))
* **internal:** run formatter ([06cd69f](https://github.com/anthropics/anthropic-sdk-java/commit/06cd69ff9dc45bf6ae427c87818b31bee60fd35d))
* **internal:** support passing arguments to test script ([8528c63](https://github.com/anthropics/anthropic-sdk-java/commit/8528c63f15574ecf0def1ad937324e83d324675f))
* **internal:** support running formatters directly ([e0de72e](https://github.com/anthropics/anthropic-sdk-java/commit/e0de72e934963d0dddf749d678e6293d123cb79e))
* remove memory upper bound from publishing step ([cb2ac3b](https://github.com/anthropics/anthropic-sdk-java/commit/cb2ac3b70f37f9d65bbeaff429f684b66911b3b1))
* **tests:** setup cache creation in MessageAccumulator test ([d5de443](https://github.com/anthropics/anthropic-sdk-java/commit/d5de4438df3ee755bac3d4c66021e653c9f07acb))

## 2.5.1 (2025-08-13)

Full Changelog: [v2.5.0...v2.5.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.5.0...v2.5.1)

### Chores

* deprecate older claude-3-5 sonnet models ([#591](https://github.com/anthropics/anthropic-sdk-java/issues/591)) ([c7c4cc1](https://github.com/anthropics/anthropic-sdk-java/commit/c7c4cc1a0862f3121f9e1eb7703407efe9198b0c))
* **internal:** format identity methods ([483576a](https://github.com/anthropics/anthropic-sdk-java/commit/483576abc49b0932bade9ad667747d1eedbea8a4))

## 2.5.0 (2025-08-12)

Full Changelog: [v2.4.0...v2.5.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.4.0...v2.5.0)

### Features

* **betas:** add context-1m-2025-08-07 ([9207405](https://github.com/anthropics/anthropic-sdk-java/commit/92074054d4afc94af62689ce060decf186d8dca1))


### Chores

* **internal:** detect breaking changes when removing endpoints ([f9f20ea](https://github.com/anthropics/anthropic-sdk-java/commit/f9f20ea6fcfacd5fa948046a87b7b48456bba91a))
* **internal:** update comment in script ([628d8a0](https://github.com/anthropics/anthropic-sdk-java/commit/628d8a0c5450e86cfe87faa168a733ec604a624d))
* **internal:** update test skipping reason ([86f2cd4](https://github.com/anthropics/anthropic-sdk-java/commit/86f2cd41cd7e4d7402672f964370bc9086d05214))
* update @stainless-api/prism-cli to v5.15.0 ([5da9253](https://github.com/anthropics/anthropic-sdk-java/commit/5da9253e014708a5fa9eadd534feff329247af04))

## 2.4.0 (2025-08-08)

Full Changelog: [v2.3.1...v2.4.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.3.1...v2.4.0)

### Features

* **api:** search result content blocks ([7ff0d0b](https://github.com/anthropics/anthropic-sdk-java/commit/7ff0d0b3cbd7a163546b1b5f5dbaf77e92b3a14e))


### Chores

* **example:** fix run example comment ([c209490](https://github.com/anthropics/anthropic-sdk-java/commit/c209490d814f6990798af21e3006cf436e361f7e))
* increase max gradle JVM heap to 8GB ([63801cd](https://github.com/anthropics/anthropic-sdk-java/commit/63801cd8b3b4434c24162c3b67c1fcefdc9ebfe7))

## 2.3.1 (2025-08-05)

Full Changelog: [v2.3.0...v2.3.1](https://github.com/anthropics/anthropic-sdk-java/compare/v2.3.0...v2.3.1)

### Bug Fixes

* bug in fromEnv ([74e0888](https://github.com/anthropics/anthropic-sdk-java/commit/74e08885720acf56d39ea42e2fadca23c3761865))

## 2.3.0 (2025-08-05)

Full Changelog: [v2.2.0...v2.3.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.2.0...v2.3.0)

### Features

* add retryable exception ([1def48d](https://github.com/anthropics/anthropic-sdk-java/commit/1def48d631625edea5373b2599d99db8f1d5d87b))
* **api:** add claude-opus-4-1-20250805 ([2293c85](https://github.com/anthropics/anthropic-sdk-java/commit/2293c857fb471605b43b1dfde6e3888b7bac3157))
* **api:** adds support for text_editor_20250728 tool ([8dc3158](https://github.com/anthropics/anthropic-sdk-java/commit/8dc3158cc014147e04f1027ccac0f69e879fc03c))
* **api:** removed older deprecated models ([1cb9517](https://github.com/anthropics/anthropic-sdk-java/commit/1cb9517bd755765f9c44e756692b7c2924d7b416))
* **client:** add `{QueryParams,Headers}#put(String, JsonValue)` methods ([76d9732](https://github.com/anthropics/anthropic-sdk-java/commit/76d973260ef82fc200718239e893bfd2a825db6a))
* **client:** add https config options ([cd752b3](https://github.com/anthropics/anthropic-sdk-java/commit/cd752b354d82453ffdf60476bece661c699bc21e))
* **client:** allow configuring env via system properties ([427a38d](https://github.com/anthropics/anthropic-sdk-java/commit/427a38dbd7c6fe584ff91f88ee38dcb4b8e3eae8))
* **client:** allow setting additional multipart body props ([eb4bfdf](https://github.com/anthropics/anthropic-sdk-java/commit/eb4bfdf0d819a4668673d7121f98906102fcffd4))
* **client:** ensure compat with proguard ([ee2a29e](https://github.com/anthropics/anthropic-sdk-java/commit/ee2a29e3868d07b7ee76a086b0a5080e71d6bef8))


### Bug Fixes

* **client:** accidental mutability of some classes ([528db15](https://github.com/anthropics/anthropic-sdk-java/commit/528db15e8674c65fff8dbe4d3374173b3331134f))
* **client:** r8 support ([16605d7](https://github.com/anthropics/anthropic-sdk-java/commit/16605d7933f0c10b06dd637a6f6018983d242aff))
* **client:** some bad `_additionalBodyProperties` serialization ([e9d67d1](https://github.com/anthropics/anthropic-sdk-java/commit/e9d67d14508ff3db329f08a14f2269012b6caaee))
* **client:** support system properties properly ([85a9afa](https://github.com/anthropics/anthropic-sdk-java/commit/85a9afa4a15ba2a5d5769f4b21f4acfbdf04e18e))
* **docs:** fix FileUpload example in README ([054c721](https://github.com/anthropics/anthropic-sdk-java/commit/054c7212ec65130574ae0084c965500dd98dbd36))
* **docs:** fix FileUpload example in README ([b36b104](https://github.com/anthropics/anthropic-sdk-java/commit/b36b104c0da3e3174980aa9e9d7b0280e440298a))
* **internal:** fix duplication across Client ([87f50c1](https://github.com/anthropics/anthropic-sdk-java/commit/87f50c1794f51538b7b7240b86d1f7240adc88e3))
* **internal:** fix formatting ([7a900b1](https://github.com/anthropics/anthropic-sdk-java/commit/7a900b110b18b385e922ecf2169b712a841abaae))
* **internal:** run formatter ([42f6987](https://github.com/anthropics/anthropic-sdk-java/commit/42f698767a9944236b409b69ebd7974842746bf8))


### Chores

* **client:** add TextEditor_20250429 tool ([63eebb9](https://github.com/anthropics/anthropic-sdk-java/commit/63eebb9975b52ec7c7ce452cbe528173ee5d7516))
* fix BetaMessageAccumulatorTest ([cd016a9](https://github.com/anthropics/anthropic-sdk-java/commit/cd016a9c3eaf437d04a8ca587bb2ab0ddc521e4d))
* fix MessageAccumulatorTest ([e63d274](https://github.com/anthropics/anthropic-sdk-java/commit/e63d274f5378f6da5bfd5d12b568eda64571bcbc))
* **internal:** add async lock helper ([09a22a0](https://github.com/anthropics/anthropic-sdk-java/commit/09a22a0c3a052b8819dba4c5d652b0403381ef44))
* **internal:** bump ci test timeout ([c5daf2c](https://github.com/anthropics/anthropic-sdk-java/commit/c5daf2cd47d233567391320772d4897a093907bd))
* **internal:** reduce proguard ci logging ([f32ca8c](https://github.com/anthropics/anthropic-sdk-java/commit/f32ca8c17595898f9cd36bdc35ae3446b69bd40e))
* **internal:** refactor delegating from client to options ([9cdfee3](https://github.com/anthropics/anthropic-sdk-java/commit/9cdfee34a0f62affe9691afbbe1ba5beccfff926))
* **internal:** remove unnecessary `[...]` in `[@see](https://github.com/see)` ([1e74b4b](https://github.com/anthropics/anthropic-sdk-java/commit/1e74b4b24efc00e9f2a33c25d29bda3b75198c15))
* remove unnecessary setter ([0bc854c](https://github.com/anthropics/anthropic-sdk-java/commit/0bc854cc5465061be7197ad45b1dfcee39a9bc0e))


### Documentation

* fix missing readme comment ([e26c877](https://github.com/anthropics/anthropic-sdk-java/commit/e26c877a1d9250b2d6fcfdd9c076b563dee2e490))
* more code comments ([dd6f433](https://github.com/anthropics/anthropic-sdk-java/commit/dd6f4332010e00e2e44eac9f60bc456dc3b4f882))


### Refactors

* **client:** reduce unnecessary diff by reordering methods ([a1d3b0c](https://github.com/anthropics/anthropic-sdk-java/commit/a1d3b0c8e837ba12178467556f724a9d62c5e1b5))
* **client:** reduce unnecessary diff by reordering methods ([71dbdec](https://github.com/anthropics/anthropic-sdk-java/commit/71dbdec8cbcd0d8de7aa5c91fe5158120bd51111))

## 2.2.0 (2025-07-18)

Full Changelog: [v2.1.0...v2.2.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.1.0...v2.2.0)

### Features

* **api:** add support for Search Result Content Blocks ([c36527b](https://github.com/anthropics/anthropic-sdk-java/commit/c36527b940b14dcf0e7b54d5dd042725a7e467e1))
* **client:** add a `withOptions` method ([27a82a5](https://github.com/anthropics/anthropic-sdk-java/commit/27a82a51cd4841ddfeed831649fb9266ad2dafbc))
* **client:** implement per-endpoint base URL support ([4e8302c](https://github.com/anthropics/anthropic-sdk-java/commit/4e8302c8362e02c4e50508fba63870a9c38e520a))
* **vertex:** support global region endpoint ([44119cb](https://github.com/anthropics/anthropic-sdk-java/commit/44119cbbf8047ef0f4c450592cfd329a6d2fc9ba))


### Bug Fixes

* **ci:** release-doctor — report correct token name ([6c97d93](https://github.com/anthropics/anthropic-sdk-java/commit/6c97d93df2dd7b9d0616e727fdcd704b134e34ff))
* **client:** bump max requests per host to max requests (5 -&gt; 64) ([f2abb48](https://github.com/anthropics/anthropic-sdk-java/commit/f2abb48aee3ce30911e9311ea7fdaea56d6adf44))
* **client:** don't close client on `withOptions` usage when original is gc'd ([76af310](https://github.com/anthropics/anthropic-sdk-java/commit/76af310809c0fff30be805241a08fc6443c46148))
* **client:** ensure error handling always occurs ([9a56f4f](https://github.com/anthropics/anthropic-sdk-java/commit/9a56f4f2cf3944d945e0d7e4e52e1576d5dda148))
* compilation errors ([8ad3163](https://github.com/anthropics/anthropic-sdk-java/commit/8ad31632d2f9f07c70edf6232a6c03d17d0265f5))


### Chores

* **api:** mark claude-3-opus-20240229 as deprecated ([cfa37e8](https://github.com/anthropics/anthropic-sdk-java/commit/cfa37e82a3ddc24890efe835c44b55a0aeccbfa4))
* **api:** update BetaCitationSearchResultLocation ([3bdbf82](https://github.com/anthropics/anthropic-sdk-java/commit/3bdbf821f3bae852952cc96dfd80585a5c97818d))
* **ci:** bump `actions/setup-java` to v4 ([ab43021](https://github.com/anthropics/anthropic-sdk-java/commit/ab43021a2b1e306f90d687f5ffe25e23d352b045))
* **ci:** enable for pull requests ([9e47921](https://github.com/anthropics/anthropic-sdk-java/commit/9e479210fa6d69829e431134f3e35c86bc2130f9))
* **ci:** ensure docs generation always succeeds ([8dbfb13](https://github.com/anthropics/anthropic-sdk-java/commit/8dbfb13bb82998e7801c761d79f058e18752a702))
* **ci:** only run for pushes and fork pull requests ([82647dd](https://github.com/anthropics/anthropic-sdk-java/commit/82647dda97b2ee03ca22ceb74ba88972e0bdcdf1))
* delete bin/ ([7f2f39b](https://github.com/anthropics/anthropic-sdk-java/commit/7f2f39b856fcf7a372e8fe842c83353d477b83b6))
* **internal:** add breaking change detection ([cc6c869](https://github.com/anthropics/anthropic-sdk-java/commit/cc6c8693ae8186cdf59876f98291006a862d4bbe))
* **internal:** allow running specific example from cli ([4b19506](https://github.com/anthropics/anthropic-sdk-java/commit/4b1950630184cf95fd2266b0a9ff5e0802e8aa0a))


### Documentation

* model in examples ([24d79a1](https://github.com/anthropics/anthropic-sdk-java/commit/24d79a1bb92a46929c1924b96f479f4052b5bca2))
* update models and non-beta ([cb49393](https://github.com/anthropics/anthropic-sdk-java/commit/cb49393985980e849bae611f08f149f75908631f))


### Refactors

* **internal:** minor `ClientOptionsTest` change ([b28dade](https://github.com/anthropics/anthropic-sdk-java/commit/b28dade407979c521a10ed35f1335be500e6740c))

## 2.1.0 (2025-06-11)

Full Changelog: [v2.0.0...v2.1.0](https://github.com/anthropics/anthropic-sdk-java/compare/v2.0.0...v2.1.0)

### Features

* **api:** api update ([823032b](https://github.com/anthropics/anthropic-sdk-java/commit/823032be6cb8d06ad6a106b78672f7df0f0fdb37))
* **api:** manual updates ([6156bcb](https://github.com/anthropics/anthropic-sdk-java/commit/6156bcb1d6d21041b6e34d8bab9f5e75e7a085fa))
* **client:** add support for fine-grained-tool-streaming-2025-05-14 ([37aa2a1](https://github.com/anthropics/anthropic-sdk-java/commit/37aa2a1d82cddde6ff7f1b3e38085bf658971e1d))
* **client:** add support for new text_editor_20250429 tool ([f85d1a2](https://github.com/anthropics/anthropic-sdk-java/commit/f85d1a233b58b7c926dddb64131de7122716d169))
* **client:** more `toParam()` methods ([151e181](https://github.com/anthropics/anthropic-sdk-java/commit/151e181c1521dab983e9fb03a9bfb2430dca88f9))


### Bug Fixes

* **client:** `toParam` methods ([2632693](https://github.com/anthropics/anthropic-sdk-java/commit/26326938e574f4265c3c940fa5a85a143ee75f7f))
* **client:** deprecate BetaBase64PDFBlock in favor of BetaRequestDocumentBlock ([e83424b](https://github.com/anthropics/anthropic-sdk-java/commit/e83424bb384c33f677cccd2174d779d344cfe916))
* **client:** handle server tool use delta and extract to better type ([3d2f428](https://github.com/anthropics/anthropic-sdk-java/commit/3d2f4289a8195a9c9faf97ef48904aa769383157))
* **client:** remove `@MustBeClosed` for future returning methods ([b9b63ca](https://github.com/anthropics/anthropic-sdk-java/commit/b9b63ca942178bc390a1c8a95deea4817edb9b60))


### Chores

* **docs:** adjust MCP example to show use of beta header ([7d1758a](https://github.com/anthropics/anthropic-sdk-java/commit/7d1758a00b49c9fbe7ccbf2cc1bc294e1257a58a))
* **internal:** fix release workflows ([a5287dc](https://github.com/anthropics/anthropic-sdk-java/commit/a5287dc4ffaad0e02fed166b63e4635448666247))
* **tests:** add test for fine-grained-tool-streaming-2025-05-14 logic ([2b39131](https://github.com/anthropics/anthropic-sdk-java/commit/2b391311176cc7fbdc4325ee5777818014d10ca1))

## 2.0.0 (2025-05-22)

Full Changelog: [v1.4.0...v2.0.0](https://github.com/anthropics/anthropic-sdk-java/compare/v1.4.0...v2.0.0)

### ⚠ BREAKING CHANGES

* **client:** improve some class names
* **client:** extract auto pagination to shared classes
* **client:** **Migration:** - If you were referencing the `AutoPager` class on a specific `*Page` or `*PageAsync` type, then you should instead reference the shared `AutoPager` and `AutoPagerAsync` types, under the `core` package
    - `AutoPagerAsync` now has different usage. You can call `.subscribe(...)` on the returned object instead to get called back each page item. You can also call `onCompleteFuture()` to get a future that completes when all items have been processed. Finally, you can call `.close()` on the returned object to stop auto-paginating early
    - If you were referencing `getNextPage` or `getNextPageParams`:
       - Swap to `nextPage()` and `nextPageParams()`
       - Note that these both now return non-optional types (use `hasNextPage()` before calling these, since they will throw if it's impossible to get another page)

### Features

* **api:** add claude 4 models, files API, code execution tool, MCP connector and more ([6deae45](https://github.com/anthropics/anthropic-sdk-java/commit/6deae4569ee39707aea8750305cbc5962d90998c))
* **client:** allow providing some params positionally ([f05e741](https://github.com/anthropics/anthropic-sdk-java/commit/f05e74180f6b8ebb5e2aeaf6f4834753df3359e2))
* **client:** extract auto pagination to shared classes ([b7d354b](https://github.com/anthropics/anthropic-sdk-java/commit/b7d354b75a9f3a15918dab2df570eac8880cf84c))


### Bug Fixes

* **internal:** fix message usage accumulation ([7427fdb](https://github.com/anthropics/anthropic-sdk-java/commit/7427fdb8bb715a4471b8a8b4534dc8c6cf9e368f))
* **tests:** update MessageAccumulator tests to match implementation ([ed8ff39](https://github.com/anthropics/anthropic-sdk-java/commit/ed8ff39d2290526486a52c52852c7f346a28f925))


### Chores

* **internal:** codegen related update ([8d45948](https://github.com/anthropics/anthropic-sdk-java/commit/8d459486743063641b2413fd013cfac8e4e92449))
* **internal:** fix custom code ([88c1572](https://github.com/anthropics/anthropic-sdk-java/commit/88c1572fc92d95b60bd2e5083d79d9ab9d0644f5))
* **internal:** fix custom code ([b0985c6](https://github.com/anthropics/anthropic-sdk-java/commit/b0985c6076b602a83a496c6cef416cc019ddde14))


### Documentation

* add security warning for overriding parameters ([#504](https://github.com/anthropics/anthropic-sdk-java/issues/504)) ([0100532](https://github.com/anthropics/anthropic-sdk-java/commit/0100532f23e2630085a03c76f47db93a2f30c65e))


### Refactors

* **client:** improve some class names ([aa1f7b7](https://github.com/anthropics/anthropic-sdk-java/commit/aa1f7b795ede291665ca81600ac819a25a003843))

## 1.4.0 (2025-05-07)

Full Changelog: [v1.3.1...v1.4.0](https://github.com/anthropics/anthropic-sdk-java/compare/v1.3.1...v1.4.0)

### Features

* **api:** adds web search capabilities to the Claude API ([6a873d4](https://github.com/anthropics/anthropic-sdk-java/commit/6a873d402f513166712df7dec070649bb66c3987))


### Chores

* disable configuration cache for releases ([c12dfb7](https://github.com/anthropics/anthropic-sdk-java/commit/c12dfb7026ca022d462dc759c22f8e98fa1e280d))
* **internal:** remove flaky `-Xbackend-threads=0` option ([af5fd05](https://github.com/anthropics/anthropic-sdk-java/commit/af5fd05f87a476591db299359d9c1c16916435f2))

## 1.3.1 (2025-05-02)

Full Changelog: [v1.3.0...v1.3.1](https://github.com/anthropics/anthropic-sdk-java/compare/v1.3.0...v1.3.1)

### Chores

* **internal:** update java toolchain ([dda0371](https://github.com/anthropics/anthropic-sdk-java/commit/dda037179a0e0badd639b035a92ea97398a50d40))

## 1.3.0 (2025-04-30)

Full Changelog: [v1.2.0...v1.3.0](https://github.com/anthropics/anthropic-sdk-java/compare/v1.2.0...v1.3.0)

### Features

* **api:** manual updates ([12bfce7](https://github.com/anthropics/anthropic-sdk-java/commit/12bfce7441bf947232c4fca91f7cdc160b238dbf))
* **client:** make pagination robust to missing data ([fafa963](https://github.com/anthropics/anthropic-sdk-java/commit/fafa96367750b83c4568de88827a1e015bb991f3))
* **client:** support setting base URL via env var ([#244](https://github.com/anthropics/anthropic-sdk-java/issues/244)) ([b0a125a](https://github.com/anthropics/anthropic-sdk-java/commit/b0a125a1e6e089b42f280a321e1176b53490b6e7))


### Bug Fixes

* **client:** bump to better jackson version ([#246](https://github.com/anthropics/anthropic-sdk-java/issues/246)) ([6d17012](https://github.com/anthropics/anthropic-sdk-java/commit/6d1701215b19d365a9f96711a4215bd99f9a1c61))


### Performance Improvements

* **internal:** improve compilation+test speed ([6c86a79](https://github.com/anthropics/anthropic-sdk-java/commit/6c86a79fe843282d3330877ce61586c03de1f24a))


### Chores

* **ci:** only use depot for staging repos ([199e191](https://github.com/anthropics/anthropic-sdk-java/commit/199e191d7ddcc9e3c7cfd63ab008d610d11799a6))
* **ci:** run on more branches and use depot runners ([316271f](https://github.com/anthropics/anthropic-sdk-java/commit/316271f64cd84d222df5567ba4d0a80580b91c06))
* **internal:** codegen related update ([ed9783e](https://github.com/anthropics/anthropic-sdk-java/commit/ed9783e2d1ee40cf62df320099180eda92b959cf))
* **internal:** codegen related update ([13676d4](https://github.com/anthropics/anthropic-sdk-java/commit/13676d417fa40bd587f64761555035c23a64a03e))
* **internal:** delete flaky/unnecessary tests ([5e3d901](https://github.com/anthropics/anthropic-sdk-java/commit/5e3d9019562cdca84ecb73e1673d7894d2ffa5e6))
* **internal:** expand CI branch coverage ([#245](https://github.com/anthropics/anthropic-sdk-java/issues/245)) ([be51e0c](https://github.com/anthropics/anthropic-sdk-java/commit/be51e0c5d5b577b10387e8147bc55a56f40d7173))
* **internal:** isolate backend tests that use env ([189eebd](https://github.com/anthropics/anthropic-sdk-java/commit/189eebd9905dced1cb0e34b8322faa2d7d91785a))
* **internal:** java 17 -&gt; 21 on ci ([adbb816](https://github.com/anthropics/anthropic-sdk-java/commit/adbb81659b976b4c27fc2d96f6b789d547e7da67))
* **internal:** reduce CI branch coverage ([90e1fe1](https://github.com/anthropics/anthropic-sdk-java/commit/90e1fe1568a2a505178f01a7f7c1b6bd999df695))


### Documentation

* add comments for page methods ([fafa963](https://github.com/anthropics/anthropic-sdk-java/commit/fafa96367750b83c4568de88827a1e015bb991f3))
* **client:** update jackson compat error message ([9c4f68f](https://github.com/anthropics/anthropic-sdk-java/commit/9c4f68f2638b8a159258dcc8449ee72adb32d23e))
* explain http client customization ([c97180b](https://github.com/anthropics/anthropic-sdk-java/commit/c97180be2571a82cb4a138348258a1c8cb404857))
* explain jackson compat in readme ([21448fa](https://github.com/anthropics/anthropic-sdk-java/commit/21448fa491540a9d0ef9322032f16322ca7c5e32))
* update documentation links to be more uniform ([0022d67](https://github.com/anthropics/anthropic-sdk-java/commit/0022d67018004b631e6797934c986cabf75b7ca1))


### Refactors

* **client:** deduplicate page response classes ([#247](https://github.com/anthropics/anthropic-sdk-java/issues/247)) ([fafa963](https://github.com/anthropics/anthropic-sdk-java/commit/fafa96367750b83c4568de88827a1e015bb991f3))
* **client:** migrate pages to builder pattern ([#248](https://github.com/anthropics/anthropic-sdk-java/issues/248)) ([162fe98](https://github.com/anthropics/anthropic-sdk-java/commit/162fe9873d8274739d3c315ff2a564e99bb6cc04))

## 1.2.0 (2025-04-15)

Full Changelog: [v1.1.0...v1.2.0](https://github.com/anthropics/anthropic-sdk-java/compare/v1.1.0...v1.2.0)

### Features

* **api:** manual updates ([c787a06](https://github.com/anthropics/anthropic-sdk-java/commit/c787a06a14d941aa9ed9ed49a3ebdd8dbe4cb985))


### Bug Fixes

* **client:** handle empty tool arg JSON in accumulator [#249](https://github.com/anthropics/anthropic-sdk-java/issues/249) ([#252](https://github.com/anthropics/anthropic-sdk-java/issues/252)) ([dbb87e2](https://github.com/anthropics/anthropic-sdk-java/commit/dbb87e2f4d392c3aa455cd3a4aba2eb01c869c9e))
* **client:** return `Optional&lt;T&gt;` instead of `Optional<? extends T>` ([#237](https://github.com/anthropics/anthropic-sdk-java/issues/237)) ([a73ed0c](https://github.com/anthropics/anthropic-sdk-java/commit/a73ed0c031454b60e205120fc03c9012942c9103))
* **client:** translate streaming `IOException` into custom exception ([#233](https://github.com/anthropics/anthropic-sdk-java/issues/233)) ([8b925b9](https://github.com/anthropics/anthropic-sdk-java/commit/8b925b935b69136d717d009a37bacc94757feb43))


### Chores

* **internal:** codegen related update ([#235](https://github.com/anthropics/anthropic-sdk-java/issues/235)) ([3816ae3](https://github.com/anthropics/anthropic-sdk-java/commit/3816ae3055497217e4dccdfe5513895d30c47395))
* **internal:** swap from `getNullable` to `getOptional` ([#236](https://github.com/anthropics/anthropic-sdk-java/issues/236)) ([0b97285](https://github.com/anthropics/anthropic-sdk-java/commit/0b97285e45995a768a2188a8e6e893aa6d8d7997))


### Documentation

* add comments to `JsonField` classes ([a73ed0c](https://github.com/anthropics/anthropic-sdk-java/commit/a73ed0c031454b60e205120fc03c9012942c9103))
* document how to forcibly omit required field ([6da7748](https://github.com/anthropics/anthropic-sdk-java/commit/6da77484058c3e38ad83bef023ef7c9724fc5e30))
* swap examples used in readme ([#238](https://github.com/anthropics/anthropic-sdk-java/issues/238)) ([6da7748](https://github.com/anthropics/anthropic-sdk-java/commit/6da77484058c3e38ad83bef023ef7c9724fc5e30))

## 1.1.0 (2025-04-03)

Full Changelog: [v1.0.0...v1.1.0](https://github.com/anthropics/anthropic-sdk-java/compare/v1.0.0...v1.1.0)

### Features

* **api:** extract ContentBlockDelta events into their own schemas ([#226](https://github.com/anthropics/anthropic-sdk-java/issues/226)) ([49a83cf](https://github.com/anthropics/anthropic-sdk-java/commit/49a83cfdf734c0ea731aac552239220e2e924708))
* **api:** manual updates ([d5afb44](https://github.com/anthropics/anthropic-sdk-java/commit/d5afb441237efd1e745df09812f251221d58a240))
* **api:** manual updates ([93d6364](https://github.com/anthropics/anthropic-sdk-java/commit/93d636449c2bfcdcd3988ced2be7706a6f2da30f))
* **client:** add enum validation method ([1ce5a58](https://github.com/anthropics/anthropic-sdk-java/commit/1ce5a587331d6cc7adfb8c3f8c2935cdf17c8bd7))
* **client:** expose request body setter and getter ([#229](https://github.com/anthropics/anthropic-sdk-java/issues/229)) ([fb26c1f](https://github.com/anthropics/anthropic-sdk-java/commit/fb26c1ff8addd08277727c6047f88144fb00f2ed))
* **client:** make datetime deserialization more lenient ([#228](https://github.com/anthropics/anthropic-sdk-java/issues/228)) ([52b871d](https://github.com/anthropics/anthropic-sdk-java/commit/52b871d8c9e1240610236514e52a81c6cac69846))
* **client:** make union deserialization more robust ([#227](https://github.com/anthropics/anthropic-sdk-java/issues/227)) ([1ce5a58](https://github.com/anthropics/anthropic-sdk-java/commit/1ce5a587331d6cc7adfb8c3f8c2935cdf17c8bd7))


### Bug Fixes

* **client:** compilation errors ([c8e47fd](https://github.com/anthropics/anthropic-sdk-java/commit/c8e47fd24f0680de1ded21c6a45ac7f48c31b479))
* **client:** limit json deserialization coercion ([#223](https://github.com/anthropics/anthropic-sdk-java/issues/223)) ([a5987f6](https://github.com/anthropics/anthropic-sdk-java/commit/a5987f6de5776dec0b68a740aa4baac692a21c45))


### Performance Improvements

* **client:** cached parsed type in `HttpResponseFor` ([#230](https://github.com/anthropics/anthropic-sdk-java/issues/230)) ([377c532](https://github.com/anthropics/anthropic-sdk-java/commit/377c5323439d3ff086e15b5b29734c5c9eeb233b))


### Chores

* **client:** remove unnecessary json state from some query param classes ([1ce5a58](https://github.com/anthropics/anthropic-sdk-java/commit/1ce5a587331d6cc7adfb8c3f8c2935cdf17c8bd7))
* **internal:** add invalid json deserialization tests ([1ce5a58](https://github.com/anthropics/anthropic-sdk-java/commit/1ce5a587331d6cc7adfb8c3f8c2935cdf17c8bd7))
* **internal:** add json roundtripping tests ([1ce5a58](https://github.com/anthropics/anthropic-sdk-java/commit/1ce5a587331d6cc7adfb8c3f8c2935cdf17c8bd7))


### Documentation

* fix examples ([a4c0a53](https://github.com/anthropics/anthropic-sdk-java/commit/a4c0a53ed2b596741565f39187c0db4eb435a9c3))

## 1.0.0 (2025-03-31)

Full Changelog: [v0.9.2...v1.0.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.9.2...v1.0.0)

### Bug Fixes

* **client:** don't call `validate()` during deserialization if we don't have to ([#219](https://github.com/anthropics/anthropic-sdk-java/issues/219)) ([061bd9b](https://github.com/anthropics/anthropic-sdk-java/commit/061bd9b2d503ef32cf180c6bbaea2b9b0427c604))


### Chores

* **internal:** add back release workflow ([be2b431](https://github.com/anthropics/anthropic-sdk-java/commit/be2b431d0fcab85feb9573a163e2582c0365f9ea))
* **internal:** remove CI condition ([#218](https://github.com/anthropics/anthropic-sdk-java/issues/218)) ([e73c68c](https://github.com/anthropics/anthropic-sdk-java/commit/e73c68c8cb9261f872736903d15c38ed027cd8c7))
* **internal:** update config ([#215](https://github.com/anthropics/anthropic-sdk-java/issues/215)) ([f12e3fe](https://github.com/anthropics/anthropic-sdk-java/commit/f12e3fefd6dde0bc9e0520ebf42532b14dcd46ff))


### Documentation

* add comment on response header methods ([#220](https://github.com/anthropics/anthropic-sdk-java/issues/220)) ([9bc3401](https://github.com/anthropics/anthropic-sdk-java/commit/9bc34018f2a88fa7ba06bc2aea5b6aaeb0d26a94))
* document request IDs ([d083d5c](https://github.com/anthropics/anthropic-sdk-java/commit/d083d5c0e11aefccf850b3a278c50e6aef5199e1))
* remove beta readme note ([9d00d0f](https://github.com/anthropics/anthropic-sdk-java/commit/9d00d0f1eeec1132968f61e6d00b9d4ea69a9d99))

## 0.9.2 (2025-03-27)

Full Changelog: [v0.9.1...v0.9.2](https://github.com/anthropics/anthropic-sdk-java/compare/v0.9.1...v0.9.2)

### Bug Fixes

* **client:** deduplicate stop reason type ([d0c9ef4](https://github.com/anthropics/anthropic-sdk-java/commit/d0c9ef4d8978272bdc49b85c50a4f393168157ff))
* **client:** deduplicate stop reason type ([#212](https://github.com/anthropics/anthropic-sdk-java/issues/212)) ([19ed57d](https://github.com/anthropics/anthropic-sdk-java/commit/19ed57da116f6818f21bc8a979ccb3a7d4ac5f7e))
* **client:** map deserialization bug ([658fd88](https://github.com/anthropics/anthropic-sdk-java/commit/658fd888485427e0de1d03a3c24ba6336dc1d18b))


### Chores

* add hash of OpenAPI spec/config inputs to .stats.yml ([#210](https://github.com/anthropics/anthropic-sdk-java/issues/210)) ([8d3cbd4](https://github.com/anthropics/anthropic-sdk-java/commit/8d3cbd4bc4e34375cb020553a3ec3c051cd8ad6f))
* **internal:** delete unused methods and annotations ([#213](https://github.com/anthropics/anthropic-sdk-java/issues/213)) ([658fd88](https://github.com/anthropics/anthropic-sdk-java/commit/658fd888485427e0de1d03a3c24ba6336dc1d18b))

## 0.9.1 (2025-03-25)

Full Changelog: [v0.9.0...v0.9.1](https://github.com/anthropics/anthropic-sdk-java/compare/v0.9.0...v0.9.1)

### Bug Fixes

* **client:** incorrect property value in helper method ([#209](https://github.com/anthropics/anthropic-sdk-java/issues/209)) ([f670f18](https://github.com/anthropics/anthropic-sdk-java/commit/f670f186d055fc58c88f98f7f3b9d35b2a1cd639))


### Documentation

* add image example ([1a33058](https://github.com/anthropics/anthropic-sdk-java/commit/1a33058e3f840477d35052351f9f2b981b2aff65))

## 0.9.0 (2025-03-25)

Full Changelog: [v0.8.0...v0.9.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.8.0...v0.9.0)

### Features

* **client:** add convenience methods for some response headers ([#196](https://github.com/anthropics/anthropic-sdk-java/issues/196)) ([a6bad98](https://github.com/anthropics/anthropic-sdk-java/commit/a6bad98ad22e4078e2a790b042275481b0664c20))
* **client:** add message accumulator helper ([6031ac3](https://github.com/anthropics/anthropic-sdk-java/commit/6031ac3de776a7b83818a13a983c4155dfa81bff))
* **client:** add sse exception type ([#197](https://github.com/anthropics/anthropic-sdk-java/issues/197)) ([ecb7c02](https://github.com/anthropics/anthropic-sdk-java/commit/ecb7c029af66c01dcd3e5929ed651ccf4b123348))
* **client:** support a lower jackson version ([#201](https://github.com/anthropics/anthropic-sdk-java/issues/201)) ([cd51a6d](https://github.com/anthropics/anthropic-sdk-java/commit/cd51a6d6b3ba354e512b473ec77b4a49176b542b))
* **client:** throw on incompatible jackson version ([cd51a6d](https://github.com/anthropics/anthropic-sdk-java/commit/cd51a6d6b3ba354e512b473ec77b4a49176b542b))


### Chores

* **client:** delete unused enums ([#190](https://github.com/anthropics/anthropic-sdk-java/issues/190)) ([8385e32](https://github.com/anthropics/anthropic-sdk-java/commit/8385e32d00d6f49ecb1e7396c216aa91e84a392c))
* **internal:** add generated comment ([#181](https://github.com/anthropics/anthropic-sdk-java/issues/181)) ([ba94b91](https://github.com/anthropics/anthropic-sdk-java/commit/ba94b91162eddc432b37683872ebdfa8f357e553))
* **internal:** add some tests for union classes ([#188](https://github.com/anthropics/anthropic-sdk-java/issues/188)) ([ba17044](https://github.com/anthropics/anthropic-sdk-java/commit/ba1704417557f069cb18e55bc4d4b372d7d55427))
* **internal:** add tests for `_headers()` ([#186](https://github.com/anthropics/anthropic-sdk-java/issues/186)) ([4d7c8b0](https://github.com/anthropics/anthropic-sdk-java/commit/4d7c8b04bee7e43b8e0352d1ba66190dbcbed41e))
* **internal:** delete duplicate tests ([03c696c](https://github.com/anthropics/anthropic-sdk-java/commit/03c696c530ad131290300b582d148e9146588a13))
* **internal:** fix example formatting ([#194](https://github.com/anthropics/anthropic-sdk-java/issues/194)) ([fb9fedc](https://github.com/anthropics/anthropic-sdk-java/commit/fb9fedce66ceb96e0112f4e082c241544f42c82b))
* **internal:** generate more tests ([fec918b](https://github.com/anthropics/anthropic-sdk-java/commit/fec918b389692cf51bbe76f2a6f2e1931bb9fa59))
* **internal:** make multipart assertions more robust ([9799aee](https://github.com/anthropics/anthropic-sdk-java/commit/9799aee94846a5daca1967d2c8e9fd3f047cf3f4))
* **internal:** make test classes internal ([#180](https://github.com/anthropics/anthropic-sdk-java/issues/180)) ([c7df54f](https://github.com/anthropics/anthropic-sdk-java/commit/c7df54fe0c94faad36d9be82125bf21e53c35484))
* **internal:** refactor query param serialization impl and tests ([#184](https://github.com/anthropics/anthropic-sdk-java/issues/184)) ([71df800](https://github.com/anthropics/anthropic-sdk-java/commit/71df800c076b9b267af28258ce7e9cdb8d5542ad))
* **internal:** refactor some test assertions ([03c696c](https://github.com/anthropics/anthropic-sdk-java/commit/03c696c530ad131290300b582d148e9146588a13))
* **internal:** reformat some tests ([#187](https://github.com/anthropics/anthropic-sdk-java/issues/187)) ([fec918b](https://github.com/anthropics/anthropic-sdk-java/commit/fec918b389692cf51bbe76f2a6f2e1931bb9fa59))
* **internal:** remove unnecessary `assertNotNull` calls ([9799aee](https://github.com/anthropics/anthropic-sdk-java/commit/9799aee94846a5daca1967d2c8e9fd3f047cf3f4))
* **internal:** remove unnecessary import ([a6bad98](https://github.com/anthropics/anthropic-sdk-java/commit/a6bad98ad22e4078e2a790b042275481b0664c20))
* **internal:** rename `getPathParam` ([#185](https://github.com/anthropics/anthropic-sdk-java/issues/185)) ([03c696c](https://github.com/anthropics/anthropic-sdk-java/commit/03c696c530ad131290300b582d148e9146588a13))
* **internal:** reorder some params methodsc ([03c696c](https://github.com/anthropics/anthropic-sdk-java/commit/03c696c530ad131290300b582d148e9146588a13))


### Documentation

* add `build` method comments ([#182](https://github.com/anthropics/anthropic-sdk-java/issues/182)) ([90be423](https://github.com/anthropics/anthropic-sdk-java/commit/90be4238d274d449a9c6bb0f59d23804d4f4ce6f))
* deduplicate and refine comments ([#176](https://github.com/anthropics/anthropic-sdk-java/issues/176)) ([709270e](https://github.com/anthropics/anthropic-sdk-java/commit/709270ea812864cb9b611986848507a4447b530e))
* fix streaming helpers code snippet ([#200](https://github.com/anthropics/anthropic-sdk-java/issues/200)) ([7e90def](https://github.com/anthropics/anthropic-sdk-java/commit/7e90deff6596f1e52b2229815e1026f234516f2c))
* minor readme tweak ([#198](https://github.com/anthropics/anthropic-sdk-java/issues/198)) ([4bfd861](https://github.com/anthropics/anthropic-sdk-java/commit/4bfd861ebb8d43dd54bd436581b0476a1c8c1ab4))
* refine comments on multipart params ([#192](https://github.com/anthropics/anthropic-sdk-java/issues/192)) ([9799aee](https://github.com/anthropics/anthropic-sdk-java/commit/9799aee94846a5daca1967d2c8e9fd3f047cf3f4))
* update readme exception docs ([ecb7c02](https://github.com/anthropics/anthropic-sdk-java/commit/ecb7c029af66c01dcd3e5929ed651ccf4b123348))

## 0.8.0 (2025-03-13)

Full Changelog: [v0.7.0...v0.8.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.7.0...v0.8.0)

### ⚠ BREAKING CHANGES

* **client:** move classes into subpackages and shorten names ([#173](https://github.com/anthropics/anthropic-sdk-java/issues/173))

### Chores

* **client:** move classes into subpackages and shorten names ([#173](https://github.com/anthropics/anthropic-sdk-java/issues/173)) ([f5edb0c](https://github.com/anthropics/anthropic-sdk-java/commit/f5edb0cbba8fc3601d83fdb7f9c6483abdd1b121))
* **internal:** add `.kotlin` to `.gitignore` ([#165](https://github.com/anthropics/anthropic-sdk-java/issues/165)) ([31f4b52](https://github.com/anthropics/anthropic-sdk-java/commit/31f4b5243a27de6b785a951f93829048752b81ad))
* **internal:** don't use `JvmOverloads` in interfaces ([1193767](https://github.com/anthropics/anthropic-sdk-java/commit/11937673640ce034896912881ae8db89087e4b19))
* **internal:** make `regionMissing` test more robust ([23989ce](https://github.com/anthropics/anthropic-sdk-java/commit/23989ce7eb7c43a2458d8c25513c5adb2a0529f8))
* **internal:** reenable warnings as errors ([#169](https://github.com/anthropics/anthropic-sdk-java/issues/169)) ([1193767](https://github.com/anthropics/anthropic-sdk-java/commit/11937673640ce034896912881ae8db89087e4b19))
* **internal:** remove extra empty newlines ([#175](https://github.com/anthropics/anthropic-sdk-java/issues/175)) ([a372a5f](https://github.com/anthropics/anthropic-sdk-java/commit/a372a5f06586959948d8a6bb47b38aff484cce86))
* **internal:** use `getOrNull` instead of `orElse(null)` ([#167](https://github.com/anthropics/anthropic-sdk-java/issues/167)) ([898c39b](https://github.com/anthropics/anthropic-sdk-java/commit/898c39b10a7c9491ddd7284ee59cd65572f0642a))


### Documentation

* document `JsonValue` construction in readme ([#172](https://github.com/anthropics/anthropic-sdk-java/issues/172)) ([19de052](https://github.com/anthropics/anthropic-sdk-java/commit/19de0521dda6504c49836014bb46dd05aa353826))
* revise readme docs about nested params ([#171](https://github.com/anthropics/anthropic-sdk-java/issues/171)) ([96d79ec](https://github.com/anthropics/anthropic-sdk-java/commit/96d79ecc315efb94fd23734ffec1713c910870c4))
* update examples ([61a5d0b](https://github.com/anthropics/anthropic-sdk-java/commit/61a5d0b996f588d48919930f52d7ac214827146f))

## 0.7.0 (2025-03-06)

Full Changelog: [v0.6.0...v0.7.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.6.0...v0.7.0)

### Features

* **client:** accept `InputStream` and `Path` for file params ([#162](https://github.com/anthropics/anthropic-sdk-java/issues/162)) ([803e738](https://github.com/anthropics/anthropic-sdk-java/commit/803e7389c5704943e3b2092e6a9bdd678455d97c))
* **client:** detect binary incompatible jackson versions ([#164](https://github.com/anthropics/anthropic-sdk-java/issues/164)) ([2bb461b](https://github.com/anthropics/anthropic-sdk-java/commit/2bb461b2a3017796fca523765e35b9a63636cc86))


### Chores

* **ci:** actually run more examples ([d3bd8ef](https://github.com/anthropics/anthropic-sdk-java/commit/d3bd8ef397ef6e6965cf0887bcb59f74f2fe6adc))
* **ci:** run more examples ([25cdaa0](https://github.com/anthropics/anthropic-sdk-java/commit/25cdaa0360b9fa79f628a93b6ec8db63a641f344))
* **client:** expose `Optional`, not nullable, from `ClientOptions` ([#158](https://github.com/anthropics/anthropic-sdk-java/issues/158)) ([2b96d8e](https://github.com/anthropics/anthropic-sdk-java/commit/2b96d8e549e9aaad15c3bac5a0ced8df00b75aff))


### Documentation

* note required fields in `builder` javadoc ([#156](https://github.com/anthropics/anthropic-sdk-java/issues/156)) ([f3b9086](https://github.com/anthropics/anthropic-sdk-java/commit/f3b9086ae4239fe98b24a7c54885257b90e55176))
* remove extra example stuff ([c21759b](https://github.com/anthropics/anthropic-sdk-java/commit/c21759ba68a032fb8f9ba3977904b5d169698c7f))

## 0.6.0 (2025-03-05)

Full Changelog: [v0.5.0...v0.6.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.5.0...v0.6.0)

### ⚠ BREAKING CHANGES

* **client:** refactor multipart formdata impl ([#152](https://github.com/anthropics/anthropic-sdk-java/issues/152))

### Features

* **api:** add support for disabling tool calls ([#147](https://github.com/anthropics/anthropic-sdk-java/issues/147)) ([584abcf](https://github.com/anthropics/anthropic-sdk-java/commit/584abcfc4c6695e2f7181bbe8970e3d90b912bfe))
* **client:** add Bedrock and Vertex support ([#111](https://github.com/anthropics/anthropic-sdk-java/issues/111)) ([e637f76](https://github.com/anthropics/anthropic-sdk-java/commit/e637f760d15e30f209464b3ae160bf22de586b82))
* **client:** allow configuring timeouts granularly ([#149](https://github.com/anthropics/anthropic-sdk-java/issues/149)) ([273e179](https://github.com/anthropics/anthropic-sdk-java/commit/273e179a2835e8cd6821f3004d5285fa8aa93783))
* **client:** support raw response access ([#151](https://github.com/anthropics/anthropic-sdk-java/issues/151)) ([2c2ad9b](https://github.com/anthropics/anthropic-sdk-java/commit/2c2ad9beef9d5ab7f2fb7360808d0acaf96b7b01))


### Chores

* **client:** refactor multipart formdata impl ([#152](https://github.com/anthropics/anthropic-sdk-java/issues/152)) ([b6af3af](https://github.com/anthropics/anthropic-sdk-java/commit/b6af3af6435016bfe38168a17253e7b92a400e0c))
* **internal:** fix bedrock test when AWS_REGION env is set ([06bd99e](https://github.com/anthropics/anthropic-sdk-java/commit/06bd99e9b6bd3b6436c31aafd886748808e0bf71))
* **internal:** refactor `ErrorHandlingTest` ([#148](https://github.com/anthropics/anthropic-sdk-java/issues/148)) ([d6973c0](https://github.com/anthropics/anthropic-sdk-java/commit/d6973c082319a36ed6311ca3385be9dc444db16f))
* **internal:** use `assertNotNull` in tests ([b049ff4](https://github.com/anthropics/anthropic-sdk-java/commit/b049ff4eddb328af821ecf86730f6135c896419c))


### Documentation

* add raw response readme documentation ([#153](https://github.com/anthropics/anthropic-sdk-java/issues/153)) ([17144cc](https://github.com/anthropics/anthropic-sdk-java/commit/17144cc8f0b0857dea653061005df5bfb0029e5d))
* update URLs from stainlessapi.com to stainless.com ([#146](https://github.com/anthropics/anthropic-sdk-java/issues/146)) ([562878a](https://github.com/anthropics/anthropic-sdk-java/commit/562878aeb3e03ebecc6d40ce9163e5844735589f))

## 0.5.0 (2025-02-27)

Full Changelog: [v0.4.0...v0.5.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.4.0...v0.5.0)

### Features

* **api:** add URL source blocks for images and PDFs ([#143](https://github.com/anthropics/anthropic-sdk-java/issues/143)) ([1664d96](https://github.com/anthropics/anthropic-sdk-java/commit/1664d96aca824d3272c4b26e3b5701beec98142b))
* **client:** allow omitting params object when none required ([#138](https://github.com/anthropics/anthropic-sdk-java/issues/138)) ([bb32e01](https://github.com/anthropics/anthropic-sdk-java/commit/bb32e01917891afa85bf68776708f25873f7c510))


### Bug Fixes

* **api:** support `.list()` without arguments. ([#131](https://github.com/anthropics/anthropic-sdk-java/issues/131)) ([617a61e](https://github.com/anthropics/anthropic-sdk-java/commit/617a61e3a0720d99f281a964cd1e01ead95c2ae4))
* **client:** add missing `@JvmStatic` ([#139](https://github.com/anthropics/anthropic-sdk-java/issues/139)) ([22911b2](https://github.com/anthropics/anthropic-sdk-java/commit/22911b210b10cfa1f4dd157aa1fe659ddf76113c))


### Chores

* **client:** use deep identity methods for primitive array types ([#141](https://github.com/anthropics/anthropic-sdk-java/issues/141)) ([b63432c](https://github.com/anthropics/anthropic-sdk-java/commit/b63432cc1dbb0184004f4033ac676276787a42f8))
* **internal:** add async service tests ([#140](https://github.com/anthropics/anthropic-sdk-java/issues/140)) ([4cea171](https://github.com/anthropics/anthropic-sdk-java/commit/4cea17133eaa308f2ff5fb47db0e2842ebbf1975))
* **internal:** improve sync service tests ([4cea171](https://github.com/anthropics/anthropic-sdk-java/commit/4cea17133eaa308f2ff5fb47db0e2842ebbf1975))
* **internal:** refactor `ServiceParamsTest` ([#142](https://github.com/anthropics/anthropic-sdk-java/issues/142)) ([382a795](https://github.com/anthropics/anthropic-sdk-java/commit/382a795d6907951674a9d52002da8aacb0350552))
* **internal:** update spec ([#134](https://github.com/anthropics/anthropic-sdk-java/issues/134)) ([5fd7122](https://github.com/anthropics/anthropic-sdk-java/commit/5fd71229e9b996af7178a0ee2e332780d97e0c4b))


### Documentation

* add source file links to readme ([#137](https://github.com/anthropics/anthropic-sdk-java/issues/137)) ([2fbdb1c](https://github.com/anthropics/anthropic-sdk-java/commit/2fbdb1c0fe3c6d775528b0645b5335e219267319))
* add thinking examples ([eea6f93](https://github.com/anthropics/anthropic-sdk-java/commit/eea6f9327aa80e2e8323a8a0a6f5a50e1d8b4c26))
* readme parameter tweaks ([4cea171](https://github.com/anthropics/anthropic-sdk-java/commit/4cea17133eaa308f2ff5fb47db0e2842ebbf1975))

## 0.4.0 (2025-02-24)

Full Changelog: [v0.3.0...v0.4.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.3.0...v0.4.0)

### Features

* **api:** add claude-3.7 + support for thinking ([ff25a37](https://github.com/anthropics/anthropic-sdk-java/commit/ff25a379cd981af94be9858c55eb293f06519639))

## 0.3.0 (2025-02-21)

Full Changelog: [v0.2.0...v0.3.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.2.0...v0.3.0)

### Features

* **client:** add an `AsyncStreamResponse#onCompleteFuture()` method ([#126](https://github.com/anthropics/anthropic-sdk-java/issues/126)) ([36473c8](https://github.com/anthropics/anthropic-sdk-java/commit/36473c86ebc32d83273e4fd92b136a9a4d81d90f))
* **client:** get rid of annoying checked exceptions ([#124](https://github.com/anthropics/anthropic-sdk-java/issues/124)) ([da9d44d](https://github.com/anthropics/anthropic-sdk-java/commit/da9d44d1d704ad2fabea8f5c3664e21a0002e88d))
* **client:** support `JsonField#asX()` for known values ([#118](https://github.com/anthropics/anthropic-sdk-java/issues/118)) ([f3eb6d4](https://github.com/anthropics/anthropic-sdk-java/commit/f3eb6d43c4f9a0ec1024322192155936e6eb7c47))
* **client:** update enum `asX` methods ([#117](https://github.com/anthropics/anthropic-sdk-java/issues/117)) ([d7ce356](https://github.com/anthropics/anthropic-sdk-java/commit/d7ce356315b40e869851292bf74c9cbee76d10c5))


### Bug Fixes

* **client:** add missing `streamHandlerExecutor` method ([#121](https://github.com/anthropics/anthropic-sdk-java/issues/121)) ([d7eee9f](https://github.com/anthropics/anthropic-sdk-java/commit/d7eee9f2dc066deb0bde222bfa35aa83007aa1f9))
* **client:** prevent `IOException` when closing stream early ([#128](https://github.com/anthropics/anthropic-sdk-java/issues/128)) ([25405b3](https://github.com/anthropics/anthropic-sdk-java/commit/25405b3562a71a0a0d3e62194d8e37d7464cd6c7))


### Chores

* **ci:** update gradle actions to v4 ([#123](https://github.com/anthropics/anthropic-sdk-java/issues/123)) ([1d0d249](https://github.com/anthropics/anthropic-sdk-java/commit/1d0d249137c44dc4c7fa4d35da3bd2e57d9cbd56))
* **docs:** add faq to readme ([#127](https://github.com/anthropics/anthropic-sdk-java/issues/127)) ([8c74fb4](https://github.com/anthropics/anthropic-sdk-java/commit/8c74fb4d06c8e9bcd5301f499524a65439401ede))
* **docs:** add streaming info to readme ([d7eee9f](https://github.com/anthropics/anthropic-sdk-java/commit/d7eee9f2dc066deb0bde222bfa35aa83007aa1f9))
* **docs:** reorganize readme ([#119](https://github.com/anthropics/anthropic-sdk-java/issues/119)) ([64dc7b9](https://github.com/anthropics/anthropic-sdk-java/commit/64dc7b9395ad81b90057e45ec5bed74b64cdafd2))
* **internal:** get rid of configuration cache ([#122](https://github.com/anthropics/anthropic-sdk-java/issues/122)) ([632b4fd](https://github.com/anthropics/anthropic-sdk-java/commit/632b4fd1f2b918167db20568fba861a367dadbfd))
* **internal:** make body class constructors private ([ac8128c](https://github.com/anthropics/anthropic-sdk-java/commit/ac8128c92f8d849ec7954a808866399f6b48bbf6))
* **internal:** make body classes for multipart requests ([ac8128c](https://github.com/anthropics/anthropic-sdk-java/commit/ac8128c92f8d849ec7954a808866399f6b48bbf6))
* **internal:** misc formatting changes ([ac8128c](https://github.com/anthropics/anthropic-sdk-java/commit/ac8128c92f8d849ec7954a808866399f6b48bbf6))
* **internal:** optimize build and test perf ([d14a7b6](https://github.com/anthropics/anthropic-sdk-java/commit/d14a7b6b2b157fb7533e7db1359eff116563c83d))
* **internal:** refactor `PhantomReachableClosingAsyncStreamResponse` impl ([#112](https://github.com/anthropics/anthropic-sdk-java/issues/112)) ([a87231c](https://github.com/anthropics/anthropic-sdk-java/commit/a87231c5eef48120b28d3de4e3c1b12f78bafec0))
* **internal:** rename internal body classes ([ac8128c](https://github.com/anthropics/anthropic-sdk-java/commit/ac8128c92f8d849ec7954a808866399f6b48bbf6))
* **internal:** update formatter ([#115](https://github.com/anthropics/anthropic-sdk-java/issues/115)) ([d14a7b6](https://github.com/anthropics/anthropic-sdk-java/commit/d14a7b6b2b157fb7533e7db1359eff116563c83d))
* **internal:** update some formatting in `Values.kt` ([f3eb6d4](https://github.com/anthropics/anthropic-sdk-java/commit/f3eb6d43c4f9a0ec1024322192155936e6eb7c47))
* **internal:** use better test example values ([#116](https://github.com/anthropics/anthropic-sdk-java/issues/116)) ([ac8128c](https://github.com/anthropics/anthropic-sdk-java/commit/ac8128c92f8d849ec7954a808866399f6b48bbf6))


### Documentation

* add immutability explanation to readme ([#130](https://github.com/anthropics/anthropic-sdk-java/issues/130)) ([81915c1](https://github.com/anthropics/anthropic-sdk-java/commit/81915c1df9c17192f6940dd7982325c7cc6c38d0))
* add more documentation to `AsyncStreamResponse` ([36473c8](https://github.com/anthropics/anthropic-sdk-java/commit/36473c86ebc32d83273e4fd92b136a9a4d81d90f))
* add more phantom reachability docs ([a87231c](https://github.com/anthropics/anthropic-sdk-java/commit/a87231c5eef48120b28d3de4e3c1b12f78bafec0))
* add stream cancellation example ([520fe0c](https://github.com/anthropics/anthropic-sdk-java/commit/520fe0c6a86cb0576585a0f71015d4943a4b6075))
* add token counting example ([9d029a3](https://github.com/anthropics/anthropic-sdk-java/commit/9d029a305c02f4010ede74007215515607cb03d5))
* remove unnecessary catch clauses in readme ([#125](https://github.com/anthropics/anthropic-sdk-java/issues/125)) ([a49f55a](https://github.com/anthropics/anthropic-sdk-java/commit/a49f55ae97273da3373d8d490cd356072ee72f7e))
* remove unnecessary checked exception signatures ([5bb9829](https://github.com/anthropics/anthropic-sdk-java/commit/5bb98291b390ff3708467413ed0428acc4d050f1))
* use `onCompleteFuture()` in examples ([8c45c54](https://github.com/anthropics/anthropic-sdk-java/commit/8c45c54d3382cdc02e6e90f7cf1af358ce403f1a))

## 0.2.0 (2025-02-12)

Full Changelog: [v0.1.0...v0.2.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0...v0.2.0)

### Features

* **client:** remove unnecessary enums ([899302d](https://github.com/anthropics/anthropic-sdk-java/commit/899302d66120d87a16a0593b198097d547348215))
* **client:** remove unnecessary enums ([#110](https://github.com/anthropics/anthropic-sdk-java/issues/110)) ([9f62353](https://github.com/anthropics/anthropic-sdk-java/commit/9f6235372e5401c553d95d3541c5eff4b15c483d))
* **client:** send client-side timeout headers ([#106](https://github.com/anthropics/anthropic-sdk-java/issues/106)) ([b3d911a](https://github.com/anthropics/anthropic-sdk-java/commit/b3d911ad983b308c9be9c51b5e0fc4cd37046148))


### Bug Fixes

* **api:** add missing `@MustBeClosed` annotations ([#109](https://github.com/anthropics/anthropic-sdk-java/issues/109)) ([1200422](https://github.com/anthropics/anthropic-sdk-java/commit/1200422e7992c22b57de03a48b10430964d33112))
* **api:** switch `CompletableFuture&lt;Void&gt;` to `CompletableFuture<Void?>` ([1200422](https://github.com/anthropics/anthropic-sdk-java/commit/1200422e7992c22b57de03a48b10430964d33112))
* **client:** add missing validation calls on response ([1200422](https://github.com/anthropics/anthropic-sdk-java/commit/1200422e7992c22b57de03a48b10430964d33112))
* **client:** always provide a body for `PATCH` methods ([1200422](https://github.com/anthropics/anthropic-sdk-java/commit/1200422e7992c22b57de03a48b10430964d33112))


### Chores

* **internal:** minor formatting/style changes ([1200422](https://github.com/anthropics/anthropic-sdk-java/commit/1200422e7992c22b57de03a48b10430964d33112))
* **internal:** rename some tests ([1200422](https://github.com/anthropics/anthropic-sdk-java/commit/1200422e7992c22b57de03a48b10430964d33112))


### Documentation

* add tools example ([7183a54](https://github.com/anthropics/anthropic-sdk-java/commit/7183a5495f50bb9e004329e06e2d34a0517b4bf1))
* fix typo in example ([55662e9](https://github.com/anthropics/anthropic-sdk-java/commit/55662e9c447fffe7a712227e605afcb9d139e84f))

## 0.1.0 (2025-01-31)

Full Changelog: [v0.1.0-alpha.11...v0.1.0](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.11...v0.1.0)

### Features

* **client:** helpers for discriminated union variants with one required prop ([#98](https://github.com/anthropics/anthropic-sdk-java/issues/98)) ([03c6ff6](https://github.com/anthropics/anthropic-sdk-java/commit/03c6ff6ea48d331cabf5633b6bce664f3d3b04dc))


### Bug Fixes

* **client:** don't leak responses when retrying ([#103](https://github.com/anthropics/anthropic-sdk-java/issues/103)) ([052894b](https://github.com/anthropics/anthropic-sdk-java/commit/052894b2a757a4436194266fe41677239b6fa17a))


### Chores

* **api:** update openapi spec url ([#104](https://github.com/anthropics/anthropic-sdk-java/issues/104)) ([eabbf47](https://github.com/anthropics/anthropic-sdk-java/commit/eabbf47bb7844afe3c0f5573dd7533da6a07d612))
* **internal:** simplify object construction ([#99](https://github.com/anthropics/anthropic-sdk-java/issues/99)) ([df51ab4](https://github.com/anthropics/anthropic-sdk-java/commit/df51ab48521b81e544fe4c5abe2d059852335110))


### Documentation

* fix incorrect additional properties info ([#105](https://github.com/anthropics/anthropic-sdk-java/issues/105)) ([535ea7e](https://github.com/anthropics/anthropic-sdk-java/commit/535ea7e20d76541ca974f40d78822a7ca89d7927))
* format examples ([4b73f0a](https://github.com/anthropics/anthropic-sdk-java/commit/4b73f0a5856c5d02e121c142428264cb5103b631))
* update examples to use shorthand ([52ddf54](https://github.com/anthropics/anthropic-sdk-java/commit/52ddf5497f53f2cbfc705acade9811ebc392c41d))
* update to beta ([cfba991](https://github.com/anthropics/anthropic-sdk-java/commit/cfba9919e160107ce3c3876265c41c4976694f54))

## 0.1.0-alpha.11 (2025-01-29)

Full Changelog: [v0.1.0-alpha.10...v0.1.0-alpha.11](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.10...v0.1.0-alpha.11)

### Chores

* **internal:** improve `RetryingHttpClientTest` ([#97](https://github.com/anthropics/anthropic-sdk-java/issues/97)) ([314215c](https://github.com/anthropics/anthropic-sdk-java/commit/314215cf62e2e6c6b65cfb71d48747056d6091cb))


### Documentation

* update feedback link ([51c5b70](https://github.com/anthropics/anthropic-sdk-java/commit/51c5b703d9c79ace259ff02a3ff7dae333f5438c))

## 0.1.0-alpha.10 (2025-01-29)

Full Changelog: [v0.1.0-alpha.9...v0.1.0-alpha.10](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.9...v0.1.0-alpha.10)

### ⚠ BREAKING CHANGES

* **client:** better union variant method and variable names ([#82](https://github.com/anthropics/anthropic-sdk-java/issues/82))

### Features

* **api:** add citations ([#78](https://github.com/anthropics/anthropic-sdk-java/issues/78)) ([f206f8a](https://github.com/anthropics/anthropic-sdk-java/commit/f206f8a2b3334714f8dfde4d4a4fc602a8233272))
* **client:** add `_queryParams` and `_headers` methods ([#94](https://github.com/anthropics/anthropic-sdk-java/issues/94)) ([6387b49](https://github.com/anthropics/anthropic-sdk-java/commit/6387b498b486af6a669f103fb2144431a7a40670))
* **client:** add `close` method ([#87](https://github.com/anthropics/anthropic-sdk-java/issues/87)) ([2ef94d1](https://github.com/anthropics/anthropic-sdk-java/commit/2ef94d196ba402fd7af3db48aed98e7f57afca90))
* **client:** better union variant method and variable names ([#82](https://github.com/anthropics/anthropic-sdk-java/issues/82)) ([f961513](https://github.com/anthropics/anthropic-sdk-java/commit/f9615133f292297ce37019cfb2db40b08c3e4c39))


### Bug Fixes

* **client:** async streaming flakiness ([#85](https://github.com/anthropics/anthropic-sdk-java/issues/85)) ([fbc58f3](https://github.com/anthropics/anthropic-sdk-java/commit/fbc58f3931c1d11f16cd1095818d13c7e8f47e28))
* **client:** make some classes and constructors non-public ([#90](https://github.com/anthropics/anthropic-sdk-java/issues/90)) ([803559d](https://github.com/anthropics/anthropic-sdk-java/commit/803559d4b43e90543f700080d768a81a831aa9b8))
* examples ([0a7cd8c](https://github.com/anthropics/anthropic-sdk-java/commit/0a7cd8c951078ecbee42c71b84ea0b03b33c6fd7))


### Chores

* add max retries to test ([#83](https://github.com/anthropics/anthropic-sdk-java/issues/83)) ([8b96530](https://github.com/anthropics/anthropic-sdk-java/commit/8b96530c976f3ebdc48c7832e1cab7a6b9e98c99))
* **api:** deprecate some models ([#93](https://github.com/anthropics/anthropic-sdk-java/issues/93)) ([e88f509](https://github.com/anthropics/anthropic-sdk-java/commit/e88f509fbe355f54053efb516b00fe8ce5438deb))
* **docs:** updates ([#81](https://github.com/anthropics/anthropic-sdk-java/issues/81)) ([1c064b5](https://github.com/anthropics/anthropic-sdk-java/commit/1c064b5fdd4e5c8708f7c50a8d1a1737f9b55704))
* **internal:** fix release ([#86](https://github.com/anthropics/anthropic-sdk-java/issues/86)) ([122923d](https://github.com/anthropics/anthropic-sdk-java/commit/122923d1a3006b052966d0ba5226a1a7091f9174))
* **internal:** remove some unnecessary `constructor` keywords ([803559d](https://github.com/anthropics/anthropic-sdk-java/commit/803559d4b43e90543f700080d768a81a831aa9b8))
* **internal:** shorten `model` method impl ([#92](https://github.com/anthropics/anthropic-sdk-java/issues/92)) ([10c45b2](https://github.com/anthropics/anthropic-sdk-java/commit/10c45b28377ac8ebb84f474c09792b031056bf6d))
* **internal:** swap `checkNotNull` to `checkRequired` ([#80](https://github.com/anthropics/anthropic-sdk-java/issues/80)) ([7bc70d7](https://github.com/anthropics/anthropic-sdk-java/commit/7bc70d70d4900dd481300a9fdce2b7c95d23150e))


### Documentation

* `async` and `sync` method comments ([#89](https://github.com/anthropics/anthropic-sdk-java/issues/89)) ([b7dbed7](https://github.com/anthropics/anthropic-sdk-java/commit/b7dbed7759c78c9bd9ba6b660afe5718b995e5a0))
* add client documentation ([#88](https://github.com/anthropics/anthropic-sdk-java/issues/88)) ([ac678e4](https://github.com/anthropics/anthropic-sdk-java/commit/ac678e4e238b634faed95a9e52018a5443d9e29b))
* builder, enum, and union comments ([#91](https://github.com/anthropics/anthropic-sdk-java/issues/91)) ([e8ad558](https://github.com/anthropics/anthropic-sdk-java/commit/e8ad558347d04ffea57863568453fb824289ca82))
* many more examples ([#84](https://github.com/anthropics/anthropic-sdk-java/issues/84)) ([52f73db](https://github.com/anthropics/anthropic-sdk-java/commit/52f73dbe747e42ea9dda87283db7073d2a59570e))


### Refactors

* **internal:** extract request preparation logic ([6387b49](https://github.com/anthropics/anthropic-sdk-java/commit/6387b498b486af6a669f103fb2144431a7a40670))

## 0.1.0-alpha.9 (2025-01-22)

Full Changelog: [v0.1.0-alpha.8...v0.1.0-alpha.9](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.8...v0.1.0-alpha.9)

### Features

* **client:** make message roundtripping more robust ([#75](https://github.com/anthropics/anthropic-sdk-java/issues/75)) ([3153b8b](https://github.com/anthropics/anthropic-sdk-java/commit/3153b8b4512d8e97daa3a80907c8c246dbf6778c))
* **client:** support results endpoint ([#73](https://github.com/anthropics/anthropic-sdk-java/issues/73)) ([361a2d2](https://github.com/anthropics/anthropic-sdk-java/commit/361a2d21e12329600447b0703fa5a863ab725d1f))


### Bug Fixes

* **client:** add missing default headers ([#72](https://github.com/anthropics/anthropic-sdk-java/issues/72)) ([4bfb8c5](https://github.com/anthropics/anthropic-sdk-java/commit/4bfb8c5bc3f2d7372243d727937bec1cedd468df))
* **client:** make service impl constructors internal ([#70](https://github.com/anthropics/anthropic-sdk-java/issues/70)) ([77f8873](https://github.com/anthropics/anthropic-sdk-java/commit/77f88730bd9066a91d667f9a432beef9e47b0e9e))


### Chores

* **internal:** add file comment ([#74](https://github.com/anthropics/anthropic-sdk-java/issues/74)) ([70def92](https://github.com/anthropics/anthropic-sdk-java/commit/70def920ea6c7e358f9b464411417408770ac627))
* **internal:** move `StreamResponse` method ([#65](https://github.com/anthropics/anthropic-sdk-java/issues/65)) ([083a7b5](https://github.com/anthropics/anthropic-sdk-java/commit/083a7b5746329527eac1d12fbe6e10a6ca522035))
* **internal:** refactor streaming implementation ([#64](https://github.com/anthropics/anthropic-sdk-java/issues/64)) ([02dcd90](https://github.com/anthropics/anthropic-sdk-java/commit/02dcd9031064cfd7e7a6a9fc25b14d7b3adddc78))
* **internal:** remove space ([#63](https://github.com/anthropics/anthropic-sdk-java/issues/63)) ([b3a86b3](https://github.com/anthropics/anthropic-sdk-java/commit/b3a86b36ff3c4c7135931125a0958e960986ada8))
* **internal:** upgrade kotlin compiler and gradle ([#66](https://github.com/anthropics/anthropic-sdk-java/issues/66)) ([8685797](https://github.com/anthropics/anthropic-sdk-java/commit/86857974a752405318ca92fe4d593af757742743))


### Documentation

* add javadoc.io badge ([#68](https://github.com/anthropics/anthropic-sdk-java/issues/68)) ([9853408](https://github.com/anthropics/anthropic-sdk-java/commit/98534089861eb8f3bbd78863bcbc1ed69bcf80dc))
* add more documentation ([#67](https://github.com/anthropics/anthropic-sdk-java/issues/67)) ([c179f7c](https://github.com/anthropics/anthropic-sdk-java/commit/c179f7cf2648d8df5d110df8e2cee2e658d1a739))
* generate merged core + okhttp docs ([#61](https://github.com/anthropics/anthropic-sdk-java/issues/61)) ([c2802d1](https://github.com/anthropics/anthropic-sdk-java/commit/c2802d114cf04ebf49d9d3988c094732f9ab5d3f))
* more enum documentation ([#71](https://github.com/anthropics/anthropic-sdk-java/issues/71)) ([21c6ef2](https://github.com/anthropics/anthropic-sdk-java/commit/21c6ef237d88a506915eb7cb0eb4a79d6b603528))
* move up requirements section ([#77](https://github.com/anthropics/anthropic-sdk-java/issues/77)) ([a3243cb](https://github.com/anthropics/anthropic-sdk-java/commit/a3243cb562af8897792c0d3e51327d6f7230605f))
* update readme ([#76](https://github.com/anthropics/anthropic-sdk-java/issues/76)) ([fe53290](https://github.com/anthropics/anthropic-sdk-java/commit/fe5329055b49ef2dcd57bb4b307ec0614c538551))

## 0.1.0-alpha.8 (2025-01-15)

Full Changelog: [v0.1.0-alpha.7...v0.1.0-alpha.8](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.7...v0.1.0-alpha.8)

### Chores

* **internal:** add and tweak check functions ([#55](https://github.com/anthropics/anthropic-sdk-java/issues/55)) ([16f8002](https://github.com/anthropics/anthropic-sdk-java/commit/16f80028849f54f8feab7314e33d557e4a923581))
* **internal:** remove unused gradle task ([#60](https://github.com/anthropics/anthropic-sdk-java/issues/60)) ([f503120](https://github.com/anthropics/anthropic-sdk-java/commit/f50312015016e33fefb08a07365d01bf9e11d07d))
* **internal:** tweak client options nullability handling ([16f8002](https://github.com/anthropics/anthropic-sdk-java/commit/16f80028849f54f8feab7314e33d557e4a923581))
* simplify examples involving lists ([#57](https://github.com/anthropics/anthropic-sdk-java/issues/57)) ([b9f1145](https://github.com/anthropics/anthropic-sdk-java/commit/b9f114543501938c386f659417e312844900dd56))
* simplify examples involving unions ([#58](https://github.com/anthropics/anthropic-sdk-java/issues/58)) ([e800907](https://github.com/anthropics/anthropic-sdk-java/commit/e800907343dfa88baf644eafa3953098072fcda0))


### Documentation

* don't mention a non-existent SDK ([#59](https://github.com/anthropics/anthropic-sdk-java/issues/59)) ([421a9ab](https://github.com/anthropics/anthropic-sdk-java/commit/421a9ab64779d1bb34fb10cd7ad014defe2660df))

## 0.1.0-alpha.7 (2025-01-14)

Full Changelog: [v0.1.0-alpha.6...v0.1.0-alpha.7](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.6...v0.1.0-alpha.7)

### ⚠ BREAKING CHANGES

* **client:** switch query params objects to use `QueryParams` ([#31](https://github.com/anthropics/anthropic-sdk-java/issues/31))

### Features

* **api:** add message batch delete endpoint ([#29](https://github.com/anthropics/anthropic-sdk-java/issues/29)) ([4cfead7](https://github.com/anthropics/anthropic-sdk-java/commit/4cfead7e723bf66c870ed2bc13d1f7778e572de9))
* **client:** add more builder convenience methods for lists ([#46](https://github.com/anthropics/anthropic-sdk-java/issues/46)) ([40210f9](https://github.com/anthropics/anthropic-sdk-java/commit/40210f90ff6c1c700042efdbe2649921c061bd78))
* **client:** add various convenience setters to models ([#44](https://github.com/anthropics/anthropic-sdk-java/issues/44)) ([2588011](https://github.com/anthropics/anthropic-sdk-java/commit/25880112453645c2bb9d7d333bede61835f22410))
* **client:** allow passing null or optional for nullable fields ([#40](https://github.com/anthropics/anthropic-sdk-java/issues/40)) ([f1594bf](https://github.com/anthropics/anthropic-sdk-java/commit/f1594bf97bfcba21ae6258622f15b1d1db8a07b3))
* **client:** allow setting arbitrary JSON for top-level body params ([2588011](https://github.com/anthropics/anthropic-sdk-java/commit/25880112453645c2bb9d7d333bede61835f22410))
* **client:** expose getters for `JsonField` of body params ([2588011](https://github.com/anthropics/anthropic-sdk-java/commit/25880112453645c2bb9d7d333bede61835f22410))
* **client:** put body field in params, add more convenience methods, and add missing docs ([#37](https://github.com/anthropics/anthropic-sdk-java/issues/37)) ([bc9974b](https://github.com/anthropics/anthropic-sdk-java/commit/bc9974b330f8f6032a69a984f9d59b15e7c43af6))


### Bug Fixes

* **client:** add some missing `validate()` calls ([#49](https://github.com/anthropics/anthropic-sdk-java/issues/49)) ([3030d05](https://github.com/anthropics/anthropic-sdk-java/commit/3030d057d53c7dd5dfd7c566204876e0903ff1bb))
* **client:** consistently throw on omitting required fields ([2588011](https://github.com/anthropics/anthropic-sdk-java/commit/25880112453645c2bb9d7d333bede61835f22410))
* **client:** convert `JsonField` containing list type to mutable in builder ([2588011](https://github.com/anthropics/anthropic-sdk-java/commit/25880112453645c2bb9d7d333bede61835f22410))


### Chores

* **internal:** add some missing newlines between methods ([#48](https://github.com/anthropics/anthropic-sdk-java/issues/48)) ([67e7461](https://github.com/anthropics/anthropic-sdk-java/commit/67e74612794995bf05acce426224752d03466455))
* **internal:** extract a `checkRequired` function ([#54](https://github.com/anthropics/anthropic-sdk-java/issues/54)) ([1562284](https://github.com/anthropics/anthropic-sdk-java/commit/1562284ae76888974318e1623fceee61ae3f2880))
* **internal:** fix up root `build.gradle.kts` formatting ([#50](https://github.com/anthropics/anthropic-sdk-java/issues/50)) ([b766f44](https://github.com/anthropics/anthropic-sdk-java/commit/b766f44dfaa6b7c67cd6ed620cd6db4256de8edd))
* **internal:** refactor `validate` methods ([3030d05](https://github.com/anthropics/anthropic-sdk-java/commit/3030d057d53c7dd5dfd7c566204876e0903ff1bb))
* **internal:** remove unused Gradle imports ([#51](https://github.com/anthropics/anthropic-sdk-java/issues/51)) ([acd68e0](https://github.com/anthropics/anthropic-sdk-java/commit/acd68e0e9fcfc99232ac53f709965b0d1bb4f2f0))
* **internal:** remove unused or unnecessary Gradle imports ([#52](https://github.com/anthropics/anthropic-sdk-java/issues/52)) ([5c2320d](https://github.com/anthropics/anthropic-sdk-java/commit/5c2320dfd370d3952e11ee8382e9f860e54b7bca))
* **internal:** update examples ([#41](https://github.com/anthropics/anthropic-sdk-java/issues/41)) ([8dc8b63](https://github.com/anthropics/anthropic-sdk-java/commit/8dc8b63e1f5f8f98e2c590e549bbb4bfc1c319a2))


### Documentation

* add params class javadocs ([#43](https://github.com/anthropics/anthropic-sdk-java/issues/43)) ([6f0ce7b](https://github.com/anthropics/anthropic-sdk-java/commit/6f0ce7b62d8f8f985d06f52881ccaed66911adb1))
* add some missing javadocs ([#38](https://github.com/anthropics/anthropic-sdk-java/issues/38)) ([49a9056](https://github.com/anthropics/anthropic-sdk-java/commit/49a90567fc27cbadabf13cb0dc3a95125501d27a))
* publish dokka javadoc ([#53](https://github.com/anthropics/anthropic-sdk-java/issues/53)) ([8bd0316](https://github.com/anthropics/anthropic-sdk-java/commit/8bd03162f0e6800a0b8e03d854eaf69088b5948e))
* **readme:** fix misplaced period ([#45](https://github.com/anthropics/anthropic-sdk-java/issues/45)) ([bcdf8cd](https://github.com/anthropics/anthropic-sdk-java/commit/bcdf8cd51de09e2b5c54788bd22d54c88f532339))
* update some builder method javadocs ([#47](https://github.com/anthropics/anthropic-sdk-java/issues/47)) ([94a426b](https://github.com/anthropics/anthropic-sdk-java/commit/94a426ba16cf5fc852751c4fce67d4a8ef80267d))


### Styles

* **internal:** explicitly add some method return types ([2588011](https://github.com/anthropics/anthropic-sdk-java/commit/25880112453645c2bb9d7d333bede61835f22410))
* **internal:** move headers and query params setters below others ([2588011](https://github.com/anthropics/anthropic-sdk-java/commit/25880112453645c2bb9d7d333bede61835f22410))
* **internal:** simplify existing convenience setters on params ([2588011](https://github.com/anthropics/anthropic-sdk-java/commit/25880112453645c2bb9d7d333bede61835f22410))
* **internal:** sort fields ([#39](https://github.com/anthropics/anthropic-sdk-java/issues/39)) ([de172c3](https://github.com/anthropics/anthropic-sdk-java/commit/de172c38c727faeb76e602e970fb4f290b2cbd8f))


### Refactors

* **client:** switch query params objects to use `QueryParams` ([#31](https://github.com/anthropics/anthropic-sdk-java/issues/31)) ([29a101a](https://github.com/anthropics/anthropic-sdk-java/commit/29a101a34d1e2a33867fdc3f946dffb10c030aa4))
* **internal:** use constructor to deserialize json ([#32](https://github.com/anthropics/anthropic-sdk-java/issues/32)) ([6f08181](https://github.com/anthropics/anthropic-sdk-java/commit/6f0818132c13db29fb76800258820b8785607bc5))

## 0.1.0-alpha.6 (2024-12-28)

Full Changelog: [v0.1.0-alpha.5...v0.1.0-alpha.6](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.5...v0.1.0-alpha.6)

### Chores

* bump testing data uri ([#27](https://github.com/anthropics/anthropic-sdk-java/issues/27)) ([3261fbe](https://github.com/anthropics/anthropic-sdk-java/commit/3261fbe5818d21b3423873472243bccb899cb469))
* **docs:** add example project ([#25](https://github.com/anthropics/anthropic-sdk-java/issues/25)) ([9ba2956](https://github.com/anthropics/anthropic-sdk-java/commit/9ba2956a29bb23f00d2bb36fbf7563b552b56ede))
* **docs:** fix code block language ([#28](https://github.com/anthropics/anthropic-sdk-java/issues/28)) ([a686284](https://github.com/anthropics/anthropic-sdk-java/commit/a686284937af4e0c8f9b936899464c8e7c89f302))
* **docs:** update readme ([#24](https://github.com/anthropics/anthropic-sdk-java/issues/24)) ([d0891a2](https://github.com/anthropics/anthropic-sdk-java/commit/d0891a22de46658b1e82a3ebbe406f30ad69c387))
* format example ([729ca6a](https://github.com/anthropics/anthropic-sdk-java/commit/729ca6a49260477a2846d1d3d6b214499ef97e1d))
* update parameter examples in tests and docs ([#22](https://github.com/anthropics/anthropic-sdk-java/issues/22)) ([22fdc9c](https://github.com/anthropics/anthropic-sdk-java/commit/22fdc9c74f61fb6f634f2da28b0a6526e08652bd))


### Documentation

* add note about feedback ([79fc77b](https://github.com/anthropics/anthropic-sdk-java/commit/79fc77bb42a65585f8478e00736470f5008384fc))

## 0.1.0-alpha.5 (2024-12-17)

Full Changelog: [v0.1.0-alpha.4...v0.1.0-alpha.5](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.4...v0.1.0-alpha.5)

### Features

* **api:** general availability updates ([#21](https://github.com/anthropics/anthropic-sdk-java/issues/21)) ([a44228a](https://github.com/anthropics/anthropic-sdk-java/commit/a44228a42e6a591fe547cd1ea10eb8e2a98d9bf8))


### Chores

* **api:** update spec version ([#19](https://github.com/anthropics/anthropic-sdk-java/issues/19)) ([ecefc79](https://github.com/anthropics/anthropic-sdk-java/commit/ecefc796d89d2d1559d32729d801e46a8e4e271a))
* **internal:** remove unused and expand used wildcard imports ([#17](https://github.com/anthropics/anthropic-sdk-java/issues/17)) ([7a6d445](https://github.com/anthropics/anthropic-sdk-java/commit/7a6d445935d5f614b5dbb2755c0b339ad1879478))
* **internal:** remove unused and expand used wildcard imports ([#18](https://github.com/anthropics/anthropic-sdk-java/issues/18)) ([54bb13a](https://github.com/anthropics/anthropic-sdk-java/commit/54bb13af76d5628748be0d746c3dd43e3f9040f4))
* **internal:** remove unused imports ([#13](https://github.com/anthropics/anthropic-sdk-java/issues/13)) ([d7dcdbc](https://github.com/anthropics/anthropic-sdk-java/commit/d7dcdbc3b45e1942dc1cc9390bebd569321b788e))
* **internal:** update spec ([#20](https://github.com/anthropics/anthropic-sdk-java/issues/20)) ([bbe65de](https://github.com/anthropics/anthropic-sdk-java/commit/bbe65dece430c970d6e99ebf02b9dede955bfb0d))
* **test:** remove unused imports ([#15](https://github.com/anthropics/anthropic-sdk-java/issues/15)) ([9315104](https://github.com/anthropics/anthropic-sdk-java/commit/93151040179a609dfd362659e1d9c44a5d482339))
* **test:** use `JsonValue` instead of `JsonString` ([#16](https://github.com/anthropics/anthropic-sdk-java/issues/16)) ([13429e3](https://github.com/anthropics/anthropic-sdk-java/commit/13429e38d5a569e2f479283f24ebee08eecea88c))

## 0.1.0-alpha.4 (2024-12-11)

Full Changelog: [v0.1.0-alpha.3...v0.1.0-alpha.4](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.3...v0.1.0-alpha.4)

### Chores

* update example values in tests and docs ([#9](https://github.com/anthropics/anthropic-sdk-java/issues/9)) ([5f50cbb](https://github.com/anthropics/anthropic-sdk-java/commit/5f50cbb47bdec4c97f5839359735898a0b9d2857))


### Styles

* **internal:** make enum value definitions less verbose ([#11](https://github.com/anthropics/anthropic-sdk-java/issues/11)) ([cd0507b](https://github.com/anthropics/anthropic-sdk-java/commit/cd0507b1b6af02fb3c20ce9c4785f48a6de31af0))
* **internal:** move enum identity methods to bottom of class ([#12](https://github.com/anthropics/anthropic-sdk-java/issues/12)) ([804f3ec](https://github.com/anthropics/anthropic-sdk-java/commit/804f3ecac30aab1156d204df4d289a6553eb1a18))

## 0.1.0-alpha.3 (2024-12-10)

Full Changelog: [v0.1.0-alpha.2...v0.1.0-alpha.3](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.2...v0.1.0-alpha.3)

### Features

* docs: add example code ([#8](https://github.com/anthropics/anthropic-sdk-java/issues/8)) ([13e3a83](https://github.com/anthropics/anthropic-sdk-java/commit/13e3a83147fda14ff732481553d2e071487a453d))


### Documentation

* use latest sonnet in example snippets ([#6](https://github.com/anthropics/anthropic-sdk-java/issues/6)) ([a8f9175](https://github.com/anthropics/anthropic-sdk-java/commit/a8f91754a7ad26a8328a20dbbc4ee0051ae8aa06))

## 0.1.0-alpha.2 (2024-12-10)

Full Changelog: [v0.1.0-alpha.1...v0.1.0-alpha.2](https://github.com/anthropics/anthropic-sdk-java/compare/v0.1.0-alpha.1...v0.1.0-alpha.2)

### Chores

* **internal:** configure sonatype ([#4](https://github.com/anthropics/anthropic-sdk-java/issues/4)) ([d626be5](https://github.com/anthropics/anthropic-sdk-java/commit/d626be512503da86d9172cf1eb7ea952edeea120))


### Documentation

* add note about alpha to readme ([bda246c](https://github.com/anthropics/anthropic-sdk-java/commit/bda246c273b0c2308f15919f2ef45ee85e915a78))

## 0.1.0-alpha.1 (2024-12-09)

Full Changelog: [v0.0.1-alpha.0...v0.1.0-alpha.1](https://github.com/anthropics/anthropic-sdk-java/compare/v0.0.1-alpha.0...v0.1.0-alpha.1)

### Features

* **java:** initial commit ([#2](https://github.com/anthropics/anthropic-sdk-java/issues/2)) ([213302e](https://github.com/anthropics/anthropic-sdk-java/commit/213302eb35e90468977cb397df6bfe2d0c37ece5))

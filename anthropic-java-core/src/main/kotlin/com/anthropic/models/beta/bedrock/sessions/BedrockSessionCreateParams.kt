package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.Params
import com.anthropic.core.allMaxBy
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.opentelemetry.putField
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentityParams
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserContentBlock
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMessageEventParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsAgentParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.anthropic.models.beta.sessions.BetaManagedAgentsMemoryStoreResourceParam
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import io.opentelemetry.api.common.AttributeKey
import io.opentelemetry.api.common.Attributes
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates a session. In a session that has an `s3_mount` or `s3_object` resource, `initial_events`
 * start the sandbox, and the request does not wait for it: if the sandbox does not start, the
 * session is still created. In such a session, `session.error` events report a failed mount or
 * copy, or a `working_directory` that cannot be created, and can report other causes. Messages the
 * session accepted in `initial_events` are kept if the sandbox does not start, so do not send them
 * again. In a session with no S3 resource and no S3 skills folder, a request with `initial_events`
 * can wait for the sandbox and fail if it does not start.
 */
class BedrockSessionCreateParams
private constructor(
    private val betas: List<AnthropicBeta>?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Agent identifier. Accepts the `agent` ID string, which pins the latest version for the
     * session, or an `agent` object with both id and version specified.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun agent(): Agent = body.agent()

    /**
     * ARN of the sandbox where the session's built-in tools run. Up to 2048 printable ASCII
     * characters, with no space and no `#`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun environmentId(): String = body.environmentId()

    /**
     * Enforced spend ceiling for the session. Omit to create an uncapped session. Every model the
     * session can run (the agent's model and the model of each agent in its `multiagent` roster)
     * must have a list price, or the request fails with a 400 error. If the service does not
     * support this field, the request fails with a 400 error that says `budget` is an unknown
     * field, and the session is not created. A retry does not help. A session created without this
     * field has no spend ceiling, so send the request again without it only if you accept that.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun budget(): Optional<BetaManagedAgentsBudgetLimit> = body.budget()

    /**
     * The IAM role that the session runs as, in your account, as an object: `{"type": "aws_role",
     * "role_arn": "<role ARN>"}`. It is not the execution role of the sandbox that `environment_id`
     * names. `role_arn` is the older name for this field. New code uses this field. A request with
     * both fails with a 400 error. If the agent has a list of allowed roles, which no response
     * shows, the role must be in that list, also when the session takes the agent's role, or the
     * request fails with a 400 error. If that happens, use a new agent, which has no list.
     *
     * If you sign in as an IAM role, name the role here. If you leave out this field and
     * `role_arn`, Amazon Bedrock can add a role, the session can take the agent's
     * `execution_identity`, or the request can fail with a 400 error. To be sure of the role, name
     * it.
     *
     * If you signed in through an identity provider (`person_actor`), you cannot name a role: a
     * request that holds this field or `role_arn` fails. Amazon Bedrock can also refuse every agent
     * operation, such as create agent and list agents. Leave out this field and `role_arn`, and
     * send in `agent` only the ID of an agent that has an `execution_identity`. Only a caller that
     * signs in as an IAM role can create that agent and give you its ID. The session runs as the
     * agent's role. A create-session request on an agent with no role fails with a 400 error.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun executionIdentity(): Optional<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
        body.executionIdentity()

    /**
     * Initial events to send to the `session` at creation, processed in order. Supports only
     * `user.message` events. Maximum 50 events. Null is treated as absent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun initialEvents(): Optional<List<BetaManagedAgentsBedrockUserMessageEventParams>> =
        body.initialEvents()

    /**
     * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64 chars,
     * values up to 512 chars.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = body.metadata()

    /**
     * Resources for the session's sandbox. Maximum 8 `memory_store` entries, and 20 of the other
     * types together. Null is treated as absent.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resources(): Optional<List<BetaManagedAgentsBedrockSessionResourceParams>> =
        body.resources()

    /**
     * IAM role the session runs as, in your account. Up to 2048 characters. This is the older name
     * for `execution_identity`, and every rule in that field's text applies to it. A request with
     * both fields fails with a 400 error. An empty string does not leave this field out: the
     * request fails with a 400 error.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun roleArn(): Optional<String> = body.roleArn()

    /**
     * Human-readable session title.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun title(): Optional<String> = body.title()

    /**
     * Absolute path in the sandbox where the session's built-in tools start. Up to 1024 printable
     * ASCII characters, with no ".." segment. Defaults to `/mnt/workspace`, which null and an empty
     * string also select.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun workingDirectory(): Optional<String> = body.workingDirectory()

    /**
     * Returns the raw JSON value of [agent].
     *
     * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _agent(): JsonField<Agent> = body._agent()

    /**
     * Returns the raw JSON value of [environmentId].
     *
     * Unlike [environmentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _environmentId(): JsonField<String> = body._environmentId()

    /**
     * Returns the raw JSON value of [budget].
     *
     * Unlike [budget], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _budget(): JsonField<BetaManagedAgentsBudgetLimit> = body._budget()

    /**
     * Returns the raw JSON value of [executionIdentity].
     *
     * Unlike [executionIdentity], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _executionIdentity(): JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
        body._executionIdentity()

    /**
     * Returns the raw JSON value of [initialEvents].
     *
     * Unlike [initialEvents], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _initialEvents(): JsonField<List<BetaManagedAgentsBedrockUserMessageEventParams>> =
        body._initialEvents()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<Metadata> = body._metadata()

    /**
     * Returns the raw JSON value of [resources].
     *
     * Unlike [resources], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _resources(): JsonField<List<BetaManagedAgentsBedrockSessionResourceParams>> =
        body._resources()

    /**
     * Returns the raw JSON value of [roleArn].
     *
     * Unlike [roleArn], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _roleArn(): JsonField<String> = body._roleArn()

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _title(): JsonField<String> = body._title()

    /**
     * Returns the raw JSON value of [workingDirectory].
     *
     * Unlike [workingDirectory], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _workingDirectory(): JsonField<String> = body._workingDirectory()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BedrockSessionCreateParams].
         *
         * The following fields are required:
         * ```java
         * .agent()
         * .environmentId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BedrockSessionCreateParams]. */
    class Builder internal constructor() {

        private var betas: MutableList<AnthropicBeta>? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(bedrockSessionCreateParams: BedrockSessionCreateParams) = apply {
            betas = bedrockSessionCreateParams.betas?.toMutableList()
            body = bedrockSessionCreateParams.body.toBuilder()
            additionalHeaders = bedrockSessionCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = bedrockSessionCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * This endpoint is in beta: requests must send `managed-agents-2026-04-01` in this header.
         */
        fun betas(betas: List<AnthropicBeta>?) = apply { this.betas = betas?.toMutableList() }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<AnthropicBeta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [AnthropicBeta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: AnthropicBeta) = apply {
            betas = (betas ?: mutableListOf()).apply { add(beta) }
        }

        /**
         * Sets [addBeta] to an arbitrary [String].
         *
         * You should usually call [addBeta] with a well-typed [AnthropicBeta] constant instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun addBeta(value: String) = addBeta(AnthropicBeta.of(value))

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [agent]
         * - [environmentId]
         * - [budget]
         * - [executionIdentity]
         * - [initialEvents]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Agent identifier. Accepts the `agent` ID string, which pins the latest version for the
         * session, or an `agent` object with both id and version specified.
         */
        fun agent(agent: Agent) = apply { body.agent(agent) }

        /**
         * Sets [Builder.agent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agent(agent: JsonField<Agent>) = apply { body.agent(agent) }

        /** Alias for calling [agent] with `Agent.ofString(string)`. */
        fun agent(string: String) = apply { body.agent(string) }

        /**
         * Alias for calling [agent] with
         * `Agent.ofBetaManagedAgentsAgentParams(betaManagedAgentsAgentParams)`.
         */
        fun agent(betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams) = apply {
            body.agent(betaManagedAgentsAgentParams)
        }

        /**
         * Alias for calling [agent] with
         * `Agent.ofBetaManagedAgentsBedrockAgentWithOverridesParams(betaManagedAgentsBedrockAgentWithOverridesParams)`.
         */
        fun agent(
            betaManagedAgentsBedrockAgentWithOverridesParams:
                BetaManagedAgentsBedrockAgentWithOverridesParams
        ) = apply { body.agent(betaManagedAgentsBedrockAgentWithOverridesParams) }

        /**
         * ARN of the sandbox where the session's built-in tools run. Up to 2048 printable ASCII
         * characters, with no space and no `#`.
         */
        fun environmentId(environmentId: String) = apply { body.environmentId(environmentId) }

        /**
         * Sets [Builder.environmentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.environmentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun environmentId(environmentId: JsonField<String>) = apply {
            body.environmentId(environmentId)
        }

        /**
         * Enforced spend ceiling for the session. Omit to create an uncapped session. Every model
         * the session can run (the agent's model and the model of each agent in its `multiagent`
         * roster) must have a list price, or the request fails with a 400 error. If the service
         * does not support this field, the request fails with a 400 error that says `budget` is an
         * unknown field, and the session is not created. A retry does not help. A session created
         * without this field has no spend ceiling, so send the request again without it only if you
         * accept that.
         */
        fun budget(budget: BetaManagedAgentsBudgetLimit) = apply { body.budget(budget) }

        /**
         * Sets [Builder.budget] to an arbitrary JSON value.
         *
         * You should usually call [Builder.budget] with a well-typed [BetaManagedAgentsBudgetLimit]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun budget(budget: JsonField<BetaManagedAgentsBudgetLimit>) = apply { body.budget(budget) }

        /**
         * Alias for calling [budget] with the following:
         * ```java
         * BetaManagedAgentsBudgetLimit.builder()
         *     .maxListCost(maxListCost)
         *     .build()
         * ```
         */
        fun limitBudget(maxListCost: BetaMonetaryAmount) = apply { body.limitBudget(maxListCost) }

        /**
         * The IAM role that the session runs as, in your account, as an object: `{"type":
         * "aws_role", "role_arn": "<role ARN>"}`. It is not the execution role of the sandbox that
         * `environment_id` names. `role_arn` is the older name for this field. New code uses this
         * field. A request with both fails with a 400 error. If the agent has a list of allowed
         * roles, which no response shows, the role must be in that list, also when the session
         * takes the agent's role, or the request fails with a 400 error. If that happens, use a new
         * agent, which has no list.
         *
         * If you sign in as an IAM role, name the role here. If you leave out this field and
         * `role_arn`, Amazon Bedrock can add a role, the session can take the agent's
         * `execution_identity`, or the request can fail with a 400 error. To be sure of the role,
         * name it.
         *
         * If you signed in through an identity provider (`person_actor`), you cannot name a role: a
         * request that holds this field or `role_arn` fails. Amazon Bedrock can also refuse every
         * agent operation, such as create agent and list agents. Leave out this field and
         * `role_arn`, and send in `agent` only the ID of an agent that has an `execution_identity`.
         * Only a caller that signs in as an IAM role can create that agent and give you its ID. The
         * session runs as the agent's role. A create-session request on an agent with no role fails
         * with a 400 error.
         */
        fun executionIdentity(executionIdentity: BetaManagedAgentsAwsRoleExecutionIdentityParams) =
            apply {
                body.executionIdentity(executionIdentity)
            }

        /**
         * Sets [Builder.executionIdentity] to an arbitrary JSON value.
         *
         * You should usually call [Builder.executionIdentity] with a well-typed
         * [BetaManagedAgentsAwsRoleExecutionIdentityParams] value instead. This method is primarily
         * for setting the field to an undocumented or not yet supported value.
         */
        fun executionIdentity(
            executionIdentity: JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams>
        ) = apply { body.executionIdentity(executionIdentity) }

        /**
         * Alias for calling [executionIdentity] with the following:
         * ```java
         * BetaManagedAgentsAwsRoleExecutionIdentityParams.builder()
         *     .roleArn(roleArn)
         *     .build()
         * ```
         */
        fun awsRoleExecutionIdentity(roleArn: String) = apply {
            body.awsRoleExecutionIdentity(roleArn)
        }

        /**
         * Initial events to send to the `session` at creation, processed in order. Supports only
         * `user.message` events. Maximum 50 events. Null is treated as absent.
         */
        fun initialEvents(initialEvents: List<BetaManagedAgentsBedrockUserMessageEventParams>?) =
            apply {
                body.initialEvents(initialEvents)
            }

        /** Alias for calling [Builder.initialEvents] with `initialEvents.orElse(null)`. */
        fun initialEvents(
            initialEvents: Optional<List<BetaManagedAgentsBedrockUserMessageEventParams>>
        ) = initialEvents(initialEvents.getOrNull())

        /**
         * Sets [Builder.initialEvents] to an arbitrary JSON value.
         *
         * You should usually call [Builder.initialEvents] with a well-typed
         * `List<BetaManagedAgentsBedrockUserMessageEventParams>` value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun initialEvents(
            initialEvents: JsonField<List<BetaManagedAgentsBedrockUserMessageEventParams>>
        ) = apply { body.initialEvents(initialEvents) }

        /**
         * Adds a single [BetaManagedAgentsBedrockUserMessageEventParams] to [initialEvents].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addInitialEvent(initialEvent: BetaManagedAgentsBedrockUserMessageEventParams) = apply {
            body.addInitialEvent(initialEvent)
        }

        /**
         * Alias for calling [addInitialEvent] with the following:
         * ```java
         * BetaManagedAgentsBedrockUserMessageEventParams.builder()
         *     .content(content)
         *     .build()
         * ```
         */
        fun addUserMessageInitialEvent(content: List<BetaManagedAgentsBedrockUserContentBlock>) =
            apply {
                body.addUserMessageInitialEvent(content)
            }

        /**
         * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64
         * chars, values up to 512 chars.
         */
        fun metadata(metadata: Metadata) = apply { body.metadata(metadata) }

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { body.metadata(metadata) }

        /**
         * Resources for the session's sandbox. Maximum 8 `memory_store` entries, and 20 of the
         * other types together. Null is treated as absent.
         */
        fun resources(resources: List<BetaManagedAgentsBedrockSessionResourceParams>?) = apply {
            body.resources(resources)
        }

        /** Alias for calling [Builder.resources] with `resources.orElse(null)`. */
        fun resources(resources: Optional<List<BetaManagedAgentsBedrockSessionResourceParams>>) =
            resources(resources.getOrNull())

        /**
         * Sets [Builder.resources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resources] with a well-typed
         * `List<BetaManagedAgentsBedrockSessionResourceParams>` value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun resources(resources: JsonField<List<BetaManagedAgentsBedrockSessionResourceParams>>) =
            apply {
                body.resources(resources)
            }

        /**
         * Adds a single [BetaManagedAgentsBedrockSessionResourceParams] to [resources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addResource(resource: BetaManagedAgentsBedrockSessionResourceParams) = apply {
            body.addResource(resource)
        }

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionResourceParams.ofMemoryStore(memoryStore)`.
         */
        fun addResource(memoryStore: BetaManagedAgentsMemoryStoreResourceParam) = apply {
            body.addResource(memoryStore)
        }

        /**
         * Alias for calling [addResource] with the following:
         * ```java
         * BetaManagedAgentsMemoryStoreResourceParam.builder()
         *     .memoryStoreId(memoryStoreId)
         *     .build()
         * ```
         */
        fun addMemoryStoreResource(memoryStoreId: String) = apply {
            body.addMemoryStoreResource(memoryStoreId)
        }

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionResourceParams.ofS3Mount(s3Mount)`.
         */
        fun addResource(s3Mount: BetaManagedAgentsS3MountResourceParams) = apply {
            body.addResource(s3Mount)
        }

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionResourceParams.ofS3Object(s3Object)`.
         */
        fun addResource(s3Object: BetaManagedAgentsS3ObjectResourceParams) = apply {
            body.addResource(s3Object)
        }

        /**
         * Alias for calling [addResource] with
         * `BetaManagedAgentsBedrockSessionResourceParams.ofSandboxPath(sandboxPath)`.
         */
        fun addResource(sandboxPath: BetaManagedAgentsSandboxPathResourceParams) = apply {
            body.addResource(sandboxPath)
        }

        /**
         * Alias for calling [addResource] with the following:
         * ```java
         * BetaManagedAgentsSandboxPathResourceParams.builder()
         *     .path(path)
         *     .build()
         * ```
         */
        fun addSandboxPathResource(path: String) = apply { body.addSandboxPathResource(path) }

        /**
         * IAM role the session runs as, in your account. Up to 2048 characters. This is the older
         * name for `execution_identity`, and every rule in that field's text applies to it. A
         * request with both fields fails with a 400 error. An empty string does not leave this
         * field out: the request fails with a 400 error.
         */
        fun roleArn(roleArn: String) = apply { body.roleArn(roleArn) }

        /**
         * Sets [Builder.roleArn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.roleArn] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun roleArn(roleArn: JsonField<String>) = apply { body.roleArn(roleArn) }

        /** Human-readable session title. */
        fun title(title: String?) = apply { body.title(title) }

        /** Alias for calling [Builder.title] with `title.orElse(null)`. */
        fun title(title: Optional<String>) = title(title.getOrNull())

        /**
         * Sets [Builder.title] to an arbitrary JSON value.
         *
         * You should usually call [Builder.title] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun title(title: JsonField<String>) = apply { body.title(title) }

        /**
         * Absolute path in the sandbox where the session's built-in tools start. Up to 1024
         * printable ASCII characters, with no ".." segment. Defaults to `/mnt/workspace`, which
         * null and an empty string also select.
         */
        fun workingDirectory(workingDirectory: String?) = apply {
            body.workingDirectory(workingDirectory)
        }

        /** Alias for calling [Builder.workingDirectory] with `workingDirectory.orElse(null)`. */
        fun workingDirectory(workingDirectory: Optional<String>) =
            workingDirectory(workingDirectory.getOrNull())

        /**
         * Sets [Builder.workingDirectory] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workingDirectory] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun workingDirectory(workingDirectory: JsonField<String>) = apply {
            body.workingDirectory(workingDirectory)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [BedrockSessionCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .agent()
         * .environmentId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BedrockSessionCreateParams =
            BedrockSessionCreateParams(
                betas?.toImmutable(),
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("managed-agents-2026-04-01") - it) }
                                .joinToString(","),
                        )
                    }
                }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.sessions.create",
            route = "/v1/sessions",
            requestAttributes = {
                Attributes.builder()
                    .putField(
                        AttributeKey.stringKey("anthropic.session.environment.id"),
                        _environmentId(),
                    )
                    .build()
            },
            responseAttributes = { response ->
                if (response is BetaManagedAgentsBedrockSession) {
                    Attributes.builder()
                        .putField(
                            AttributeKey.stringKey("gen_ai.agent.name"),
                            response._agent().asKnown().getOrNull()?._name(),
                        )
                        .putField(
                            AttributeKey.stringKey("gen_ai.request.model"),
                            response
                                ._agent()
                                .asKnown()
                                .getOrNull()
                                ?._model()
                                ?.asKnown()
                                ?.getOrNull()
                                ?._id()
                                ?.asKnown()
                                ?.getOrNull()
                                ?._value(),
                        )
                        .build()
                } else {
                    Attributes.empty()
                }
            },
        )

    /** Request parameters for creating a `session` on Amazon Bedrock. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val agent: JsonField<Agent>,
        private val environmentId: JsonField<String>,
        private val budget: JsonField<BetaManagedAgentsBudgetLimit>,
        private val executionIdentity: JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams>,
        private val initialEvents: JsonField<List<BetaManagedAgentsBedrockUserMessageEventParams>>,
        private val metadata: JsonField<Metadata>,
        private val resources: JsonField<List<BetaManagedAgentsBedrockSessionResourceParams>>,
        private val roleArn: JsonField<String>,
        private val title: JsonField<String>,
        private val workingDirectory: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("agent") @ExcludeMissing agent: JsonField<Agent> = JsonMissing.of(),
            @JsonProperty("environment_id")
            @ExcludeMissing
            environmentId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("budget")
            @ExcludeMissing
            budget: JsonField<BetaManagedAgentsBudgetLimit> = JsonMissing.of(),
            @JsonProperty("execution_identity")
            @ExcludeMissing
            executionIdentity: JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
                JsonMissing.of(),
            @JsonProperty("initial_events")
            @ExcludeMissing
            initialEvents: JsonField<List<BetaManagedAgentsBedrockUserMessageEventParams>> =
                JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("resources")
            @ExcludeMissing
            resources: JsonField<List<BetaManagedAgentsBedrockSessionResourceParams>> =
                JsonMissing.of(),
            @JsonProperty("role_arn") @ExcludeMissing roleArn: JsonField<String> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
            @JsonProperty("working_directory")
            @ExcludeMissing
            workingDirectory: JsonField<String> = JsonMissing.of(),
        ) : this(
            agent,
            environmentId,
            budget,
            executionIdentity,
            initialEvents,
            metadata,
            resources,
            roleArn,
            title,
            workingDirectory,
            mutableMapOf(),
        )

        /**
         * Agent identifier. Accepts the `agent` ID string, which pins the latest version for the
         * session, or an `agent` object with both id and version specified.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun agent(): Agent = agent.getRequired("agent")

        /**
         * ARN of the sandbox where the session's built-in tools run. Up to 2048 printable ASCII
         * characters, with no space and no `#`.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun environmentId(): String = environmentId.getRequired("environment_id")

        /**
         * Enforced spend ceiling for the session. Omit to create an uncapped session. Every model
         * the session can run (the agent's model and the model of each agent in its `multiagent`
         * roster) must have a list price, or the request fails with a 400 error. If the service
         * does not support this field, the request fails with a 400 error that says `budget` is an
         * unknown field, and the session is not created. A retry does not help. A session created
         * without this field has no spend ceiling, so send the request again without it only if you
         * accept that.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun budget(): Optional<BetaManagedAgentsBudgetLimit> = budget.getOptional("budget")

        /**
         * The IAM role that the session runs as, in your account, as an object: `{"type":
         * "aws_role", "role_arn": "<role ARN>"}`. It is not the execution role of the sandbox that
         * `environment_id` names. `role_arn` is the older name for this field. New code uses this
         * field. A request with both fails with a 400 error. If the agent has a list of allowed
         * roles, which no response shows, the role must be in that list, also when the session
         * takes the agent's role, or the request fails with a 400 error. If that happens, use a new
         * agent, which has no list.
         *
         * If you sign in as an IAM role, name the role here. If you leave out this field and
         * `role_arn`, Amazon Bedrock can add a role, the session can take the agent's
         * `execution_identity`, or the request can fail with a 400 error. To be sure of the role,
         * name it.
         *
         * If you signed in through an identity provider (`person_actor`), you cannot name a role: a
         * request that holds this field or `role_arn` fails. Amazon Bedrock can also refuse every
         * agent operation, such as create agent and list agents. Leave out this field and
         * `role_arn`, and send in `agent` only the ID of an agent that has an `execution_identity`.
         * Only a caller that signs in as an IAM role can create that agent and give you its ID. The
         * session runs as the agent's role. A create-session request on an agent with no role fails
         * with a 400 error.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun executionIdentity(): Optional<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
            executionIdentity.getOptional("execution_identity")

        /**
         * Initial events to send to the `session` at creation, processed in order. Supports only
         * `user.message` events. Maximum 50 events. Null is treated as absent.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun initialEvents(): Optional<List<BetaManagedAgentsBedrockUserMessageEventParams>> =
            initialEvents.getOptional("initial_events")

        /**
         * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64
         * chars, values up to 512 chars.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * Resources for the session's sandbox. Maximum 8 `memory_store` entries, and 20 of the
         * other types together. Null is treated as absent.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun resources(): Optional<List<BetaManagedAgentsBedrockSessionResourceParams>> =
            resources.getOptional("resources")

        /**
         * IAM role the session runs as, in your account. Up to 2048 characters. This is the older
         * name for `execution_identity`, and every rule in that field's text applies to it. A
         * request with both fields fails with a 400 error. An empty string does not leave this
         * field out: the request fails with a 400 error.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun roleArn(): Optional<String> = roleArn.getOptional("role_arn")

        /**
         * Human-readable session title.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * Absolute path in the sandbox where the session's built-in tools start. Up to 1024
         * printable ASCII characters, with no ".." segment. Defaults to `/mnt/workspace`, which
         * null and an empty string also select.
         *
         * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun workingDirectory(): Optional<String> = workingDirectory.getOptional("working_directory")

        /**
         * Returns the raw JSON value of [agent].
         *
         * Unlike [agent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent") @ExcludeMissing fun _agent(): JsonField<Agent> = agent

        /**
         * Returns the raw JSON value of [environmentId].
         *
         * Unlike [environmentId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("environment_id")
        @ExcludeMissing
        fun _environmentId(): JsonField<String> = environmentId

        /**
         * Returns the raw JSON value of [budget].
         *
         * Unlike [budget], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("budget")
        @ExcludeMissing
        fun _budget(): JsonField<BetaManagedAgentsBudgetLimit> = budget

        /**
         * Returns the raw JSON value of [executionIdentity].
         *
         * Unlike [executionIdentity], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("execution_identity")
        @ExcludeMissing
        fun _executionIdentity(): JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
            executionIdentity

        /**
         * Returns the raw JSON value of [initialEvents].
         *
         * Unlike [initialEvents], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("initial_events")
        @ExcludeMissing
        fun _initialEvents(): JsonField<List<BetaManagedAgentsBedrockUserMessageEventParams>> =
            initialEvents

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [resources].
         *
         * Unlike [resources], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("resources")
        @ExcludeMissing
        fun _resources(): JsonField<List<BetaManagedAgentsBedrockSessionResourceParams>> = resources

        /**
         * Returns the raw JSON value of [roleArn].
         *
         * Unlike [roleArn], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("role_arn") @ExcludeMissing fun _roleArn(): JsonField<String> = roleArn

        /**
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

        /**
         * Returns the raw JSON value of [workingDirectory].
         *
         * Unlike [workingDirectory], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("working_directory")
        @ExcludeMissing
        fun _workingDirectory(): JsonField<String> = workingDirectory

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .agent()
             * .environmentId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var agent: JsonField<Agent>? = null
            private var environmentId: JsonField<String>? = null
            private var budget: JsonField<BetaManagedAgentsBudgetLimit> = JsonMissing.of()
            private var executionIdentity:
                JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams> =
                JsonMissing.of()
            private var initialEvents:
                JsonField<MutableList<BetaManagedAgentsBedrockUserMessageEventParams>>? =
                null
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var resources:
                JsonField<MutableList<BetaManagedAgentsBedrockSessionResourceParams>>? =
                null
            private var roleArn: JsonField<String> = JsonMissing.of()
            private var title: JsonField<String> = JsonMissing.of()
            private var workingDirectory: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                agent = body.agent
                environmentId = body.environmentId
                budget = body.budget
                executionIdentity = body.executionIdentity
                initialEvents =
                    body.initialEvents.map { it.toMutableList() }.takeUnless { it.isMissing() }
                metadata = body.metadata
                resources = body.resources.map { it.toMutableList() }.takeUnless { it.isMissing() }
                roleArn = body.roleArn
                title = body.title
                workingDirectory = body.workingDirectory
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Agent identifier. Accepts the `agent` ID string, which pins the latest version for
             * the session, or an `agent` object with both id and version specified.
             */
            fun agent(agent: Agent) = agent(JsonField.of(agent))

            /**
             * Sets [Builder.agent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agent] with a well-typed [Agent] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun agent(agent: JsonField<Agent>) = apply { this.agent = agent }

            /** Alias for calling [agent] with `Agent.ofString(string)`. */
            fun agent(string: String) = agent(Agent.ofString(string))

            /**
             * Alias for calling [agent] with
             * `Agent.ofBetaManagedAgentsAgentParams(betaManagedAgentsAgentParams)`.
             */
            fun agent(betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams) =
                agent(Agent.ofBetaManagedAgentsAgentParams(betaManagedAgentsAgentParams))

            /**
             * Alias for calling [agent] with
             * `Agent.ofBetaManagedAgentsBedrockAgentWithOverridesParams(betaManagedAgentsBedrockAgentWithOverridesParams)`.
             */
            fun agent(
                betaManagedAgentsBedrockAgentWithOverridesParams:
                    BetaManagedAgentsBedrockAgentWithOverridesParams
            ) =
                agent(
                    Agent.ofBetaManagedAgentsBedrockAgentWithOverridesParams(
                        betaManagedAgentsBedrockAgentWithOverridesParams
                    )
                )

            /**
             * ARN of the sandbox where the session's built-in tools run. Up to 2048 printable ASCII
             * characters, with no space and no `#`.
             */
            fun environmentId(environmentId: String) = environmentId(JsonField.of(environmentId))

            /**
             * Sets [Builder.environmentId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.environmentId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun environmentId(environmentId: JsonField<String>) = apply {
                this.environmentId = environmentId
            }

            /**
             * Enforced spend ceiling for the session. Omit to create an uncapped session. Every
             * model the session can run (the agent's model and the model of each agent in its
             * `multiagent` roster) must have a list price, or the request fails with a 400 error.
             * If the service does not support this field, the request fails with a 400 error that
             * says `budget` is an unknown field, and the session is not created. A retry does not
             * help. A session created without this field has no spend ceiling, so send the request
             * again without it only if you accept that.
             */
            fun budget(budget: BetaManagedAgentsBudgetLimit) = budget(JsonField.of(budget))

            /**
             * Sets [Builder.budget] to an arbitrary JSON value.
             *
             * You should usually call [Builder.budget] with a well-typed
             * [BetaManagedAgentsBudgetLimit] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun budget(budget: JsonField<BetaManagedAgentsBudgetLimit>) = apply {
                this.budget = budget
            }

            /**
             * Alias for calling [budget] with the following:
             * ```java
             * BetaManagedAgentsBudgetLimit.builder()
             *     .maxListCost(maxListCost)
             *     .build()
             * ```
             */
            fun limitBudget(maxListCost: BetaMonetaryAmount) =
                budget(BetaManagedAgentsBudgetLimit.builder().maxListCost(maxListCost).build())

            /**
             * The IAM role that the session runs as, in your account, as an object: `{"type":
             * "aws_role", "role_arn": "<role ARN>"}`. It is not the execution role of the sandbox
             * that `environment_id` names. `role_arn` is the older name for this field. New code
             * uses this field. A request with both fails with a 400 error. If the agent has a list
             * of allowed roles, which no response shows, the role must be in that list, also when
             * the session takes the agent's role, or the request fails with a 400 error. If that
             * happens, use a new agent, which has no list.
             *
             * If you sign in as an IAM role, name the role here. If you leave out this field and
             * `role_arn`, Amazon Bedrock can add a role, the session can take the agent's
             * `execution_identity`, or the request can fail with a 400 error. To be sure of the
             * role, name it.
             *
             * If you signed in through an identity provider (`person_actor`), you cannot name a
             * role: a request that holds this field or `role_arn` fails. Amazon Bedrock can also
             * refuse every agent operation, such as create agent and list agents. Leave out this
             * field and `role_arn`, and send in `agent` only the ID of an agent that has an
             * `execution_identity`. Only a caller that signs in as an IAM role can create that
             * agent and give you its ID. The session runs as the agent's role. A create-session
             * request on an agent with no role fails with a 400 error.
             */
            fun executionIdentity(
                executionIdentity: BetaManagedAgentsAwsRoleExecutionIdentityParams
            ) = executionIdentity(JsonField.of(executionIdentity))

            /**
             * Sets [Builder.executionIdentity] to an arbitrary JSON value.
             *
             * You should usually call [Builder.executionIdentity] with a well-typed
             * [BetaManagedAgentsAwsRoleExecutionIdentityParams] value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun executionIdentity(
                executionIdentity: JsonField<BetaManagedAgentsAwsRoleExecutionIdentityParams>
            ) = apply { this.executionIdentity = executionIdentity }

            /**
             * Alias for calling [executionIdentity] with the following:
             * ```java
             * BetaManagedAgentsAwsRoleExecutionIdentityParams.builder()
             *     .roleArn(roleArn)
             *     .build()
             * ```
             */
            fun awsRoleExecutionIdentity(roleArn: String) =
                executionIdentity(
                    BetaManagedAgentsAwsRoleExecutionIdentityParams.builder()
                        .roleArn(roleArn)
                        .build()
                )

            /**
             * Initial events to send to the `session` at creation, processed in order. Supports
             * only `user.message` events. Maximum 50 events. Null is treated as absent.
             */
            fun initialEvents(
                initialEvents: List<BetaManagedAgentsBedrockUserMessageEventParams>?
            ) = initialEvents(JsonField.ofNullable(initialEvents))

            /** Alias for calling [Builder.initialEvents] with `initialEvents.orElse(null)`. */
            fun initialEvents(
                initialEvents: Optional<List<BetaManagedAgentsBedrockUserMessageEventParams>>
            ) = initialEvents(initialEvents.getOrNull())

            /**
             * Sets [Builder.initialEvents] to an arbitrary JSON value.
             *
             * You should usually call [Builder.initialEvents] with a well-typed
             * `List<BetaManagedAgentsBedrockUserMessageEventParams>` value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun initialEvents(
                initialEvents: JsonField<List<BetaManagedAgentsBedrockUserMessageEventParams>>
            ) = apply { this.initialEvents = initialEvents.map { it.toMutableList() } }

            /**
             * Adds a single [BetaManagedAgentsBedrockUserMessageEventParams] to [initialEvents].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addInitialEvent(initialEvent: BetaManagedAgentsBedrockUserMessageEventParams) =
                apply {
                    initialEvents =
                        (initialEvents ?: JsonField.of(mutableListOf())).also {
                            checkKnown("initialEvents", it).add(initialEvent)
                        }
                }

            /**
             * Alias for calling [addInitialEvent] with the following:
             * ```java
             * BetaManagedAgentsBedrockUserMessageEventParams.builder()
             *     .content(content)
             *     .build()
             * ```
             */
            fun addUserMessageInitialEvent(
                content: List<BetaManagedAgentsBedrockUserContentBlock>
            ) =
                addInitialEvent(
                    BetaManagedAgentsBedrockUserMessageEventParams.builder()
                        .content(content)
                        .build()
                )

            /**
             * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64
             * chars, values up to 512 chars.
             */
            fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /**
             * Resources for the session's sandbox. Maximum 8 `memory_store` entries, and 20 of the
             * other types together. Null is treated as absent.
             */
            fun resources(resources: List<BetaManagedAgentsBedrockSessionResourceParams>?) =
                resources(JsonField.ofNullable(resources))

            /** Alias for calling [Builder.resources] with `resources.orElse(null)`. */
            fun resources(
                resources: Optional<List<BetaManagedAgentsBedrockSessionResourceParams>>
            ) = resources(resources.getOrNull())

            /**
             * Sets [Builder.resources] to an arbitrary JSON value.
             *
             * You should usually call [Builder.resources] with a well-typed
             * `List<BetaManagedAgentsBedrockSessionResourceParams>` value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun resources(
                resources: JsonField<List<BetaManagedAgentsBedrockSessionResourceParams>>
            ) = apply { this.resources = resources.map { it.toMutableList() } }

            /**
             * Adds a single [BetaManagedAgentsBedrockSessionResourceParams] to [resources].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addResource(resource: BetaManagedAgentsBedrockSessionResourceParams) = apply {
                resources =
                    (resources ?: JsonField.of(mutableListOf())).also {
                        checkKnown("resources", it).add(resource)
                    }
            }

            /**
             * Alias for calling [addResource] with
             * `BetaManagedAgentsBedrockSessionResourceParams.ofMemoryStore(memoryStore)`.
             */
            fun addResource(memoryStore: BetaManagedAgentsMemoryStoreResourceParam) =
                addResource(
                    BetaManagedAgentsBedrockSessionResourceParams.ofMemoryStore(memoryStore)
                )

            /**
             * Alias for calling [addResource] with the following:
             * ```java
             * BetaManagedAgentsMemoryStoreResourceParam.builder()
             *     .memoryStoreId(memoryStoreId)
             *     .build()
             * ```
             */
            fun addMemoryStoreResource(memoryStoreId: String) =
                addResource(
                    BetaManagedAgentsMemoryStoreResourceParam.builder()
                        .memoryStoreId(memoryStoreId)
                        .build()
                )

            /**
             * Alias for calling [addResource] with
             * `BetaManagedAgentsBedrockSessionResourceParams.ofS3Mount(s3Mount)`.
             */
            fun addResource(s3Mount: BetaManagedAgentsS3MountResourceParams) =
                addResource(BetaManagedAgentsBedrockSessionResourceParams.ofS3Mount(s3Mount))

            /**
             * Alias for calling [addResource] with
             * `BetaManagedAgentsBedrockSessionResourceParams.ofS3Object(s3Object)`.
             */
            fun addResource(s3Object: BetaManagedAgentsS3ObjectResourceParams) =
                addResource(BetaManagedAgentsBedrockSessionResourceParams.ofS3Object(s3Object))

            /**
             * Alias for calling [addResource] with
             * `BetaManagedAgentsBedrockSessionResourceParams.ofSandboxPath(sandboxPath)`.
             */
            fun addResource(sandboxPath: BetaManagedAgentsSandboxPathResourceParams) =
                addResource(
                    BetaManagedAgentsBedrockSessionResourceParams.ofSandboxPath(sandboxPath)
                )

            /**
             * Alias for calling [addResource] with the following:
             * ```java
             * BetaManagedAgentsSandboxPathResourceParams.builder()
             *     .path(path)
             *     .build()
             * ```
             */
            fun addSandboxPathResource(path: String) =
                addResource(BetaManagedAgentsSandboxPathResourceParams.builder().path(path).build())

            /**
             * IAM role the session runs as, in your account. Up to 2048 characters. This is the
             * older name for `execution_identity`, and every rule in that field's text applies to
             * it. A request with both fields fails with a 400 error. An empty string does not leave
             * this field out: the request fails with a 400 error.
             */
            fun roleArn(roleArn: String) = roleArn(JsonField.of(roleArn))

            /**
             * Sets [Builder.roleArn] to an arbitrary JSON value.
             *
             * You should usually call [Builder.roleArn] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun roleArn(roleArn: JsonField<String>) = apply { this.roleArn = roleArn }

            /** Human-readable session title. */
            fun title(title: String?) = title(JsonField.ofNullable(title))

            /** Alias for calling [Builder.title] with `title.orElse(null)`. */
            fun title(title: Optional<String>) = title(title.getOrNull())

            /**
             * Sets [Builder.title] to an arbitrary JSON value.
             *
             * You should usually call [Builder.title] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun title(title: JsonField<String>) = apply { this.title = title }

            /**
             * Absolute path in the sandbox where the session's built-in tools start. Up to 1024
             * printable ASCII characters, with no ".." segment. Defaults to `/mnt/workspace`, which
             * null and an empty string also select.
             */
            fun workingDirectory(workingDirectory: String?) =
                workingDirectory(JsonField.ofNullable(workingDirectory))

            /**
             * Alias for calling [Builder.workingDirectory] with `workingDirectory.orElse(null)`.
             */
            fun workingDirectory(workingDirectory: Optional<String>) =
                workingDirectory(workingDirectory.getOrNull())

            /**
             * Sets [Builder.workingDirectory] to an arbitrary JSON value.
             *
             * You should usually call [Builder.workingDirectory] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun workingDirectory(workingDirectory: JsonField<String>) = apply {
                this.workingDirectory = workingDirectory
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .agent()
             * .environmentId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("agent", agent),
                    checkRequired("environmentId", environmentId),
                    budget,
                    executionIdentity,
                    (initialEvents ?: JsonMissing.of()).map { it.toImmutable() },
                    metadata,
                    (resources ?: JsonMissing.of()).map { it.toImmutable() },
                    roleArn,
                    title,
                    workingDirectory,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            agent().validate()
            environmentId()
            budget().ifPresent { it.validate() }
            executionIdentity().ifPresent { it.validate() }
            initialEvents().ifPresent { it.forEach { it.validate() } }
            metadata().ifPresent { it.validate() }
            resources().ifPresent { it.forEach { it.validate() } }
            roleArn()
            title()
            workingDirectory()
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
        @JvmSynthetic
        internal fun validity(): Int =
            (agent.asKnown().getOrNull()?.validity() ?: 0) +
                (if (environmentId.asKnown().isPresent) 1 else 0) +
                (budget.asKnown().getOrNull()?.validity() ?: 0) +
                (executionIdentity.asKnown().getOrNull()?.validity() ?: 0) +
                (initialEvents.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (resources.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (roleArn.asKnown().isPresent) 1 else 0) +
                (if (title.asKnown().isPresent) 1 else 0) +
                (if (workingDirectory.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                agent == other.agent &&
                environmentId == other.environmentId &&
                budget == other.budget &&
                executionIdentity == other.executionIdentity &&
                initialEvents == other.initialEvents &&
                metadata == other.metadata &&
                resources == other.resources &&
                roleArn == other.roleArn &&
                title == other.title &&
                workingDirectory == other.workingDirectory &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                agent,
                environmentId,
                budget,
                executionIdentity,
                initialEvents,
                metadata,
                resources,
                roleArn,
                title,
                workingDirectory,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{agent=$agent, environmentId=$environmentId, budget=$budget, executionIdentity=$executionIdentity, initialEvents=$initialEvents, metadata=$metadata, resources=$resources, roleArn=$roleArn, title=$title, workingDirectory=$workingDirectory, additionalProperties=$additionalProperties}"
    }

    /**
     * Agent identifier. Accepts the `agent` ID string, which pins the latest version for the
     * session, or an `agent` object with both id and version specified.
     */
    @JsonDeserialize(using = Agent.Deserializer::class)
    @JsonSerialize(using = Agent.Serializer::class)
    class Agent
    private constructor(
        private val string: String? = null,
        private val betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams? = null,
        private val betaManagedAgentsBedrockAgentWithOverridesParams:
            BetaManagedAgentsBedrockAgentWithOverridesParams? =
            null,
        private val _json: JsonValue? = null,
    ) {

        fun id(): Optional<String> =
            when {
                string != null -> Optional.empty()
                betaManagedAgentsAgentParams != null ->
                    Optional.of(betaManagedAgentsAgentParams.id())
                betaManagedAgentsBedrockAgentWithOverridesParams != null ->
                    Optional.of(betaManagedAgentsBedrockAgentWithOverridesParams.id())
                else -> _json.getProperty<String>("id").asKnown()
            }

        fun version(): Optional<Int> =
            when {
                string != null -> Optional.empty()
                betaManagedAgentsAgentParams != null -> betaManagedAgentsAgentParams.version()
                betaManagedAgentsBedrockAgentWithOverridesParams != null ->
                    betaManagedAgentsBedrockAgentWithOverridesParams.version()
                else -> _json.getProperty<Int>("version").asKnown()
            }

        fun string(): Optional<String> = Optional.ofNullable(string)

        /**
         * Specification for an Agent. Provide a specific `version` or use the short-form
         * `agent="agent_id"` for the most recent version
         */
        fun betaManagedAgentsAgentParams(): Optional<BetaManagedAgentsAgentParams> =
            Optional.ofNullable(betaManagedAgentsAgentParams)

        /**
         * Reference to an `agent` plus optional configuration overrides. Each provided field
         * replaces the agent's value for this session; the agent resource is unchanged.
         */
        fun betaManagedAgentsBedrockAgentWithOverridesParams():
            Optional<BetaManagedAgentsBedrockAgentWithOverridesParams> =
            Optional.ofNullable(betaManagedAgentsBedrockAgentWithOverridesParams)

        fun isString(): Boolean = string != null

        fun isBetaManagedAgentsAgentParams(): Boolean = betaManagedAgentsAgentParams != null

        fun isBetaManagedAgentsBedrockAgentWithOverridesParams(): Boolean =
            betaManagedAgentsBedrockAgentWithOverridesParams != null

        fun asString(): String = string.getOrThrow("string")

        /**
         * Specification for an Agent. Provide a specific `version` or use the short-form
         * `agent="agent_id"` for the most recent version
         */
        fun asBetaManagedAgentsAgentParams(): BetaManagedAgentsAgentParams =
            betaManagedAgentsAgentParams.getOrThrow("betaManagedAgentsAgentParams")

        /**
         * Reference to an `agent` plus optional configuration overrides. Each provided field
         * replaces the agent's value for this session; the agent resource is unchanged.
         */
        fun asBetaManagedAgentsBedrockAgentWithOverridesParams():
            BetaManagedAgentsBedrockAgentWithOverridesParams =
            betaManagedAgentsBedrockAgentWithOverridesParams.getOrThrow(
                "betaManagedAgentsBedrockAgentWithOverridesParams"
            )

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = agent.accept(new Agent.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitString(String string) {
         *         return Optional.of(string.toString());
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
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                string != null -> visitor.visitString(string)
                betaManagedAgentsAgentParams != null ->
                    visitor.visitBetaManagedAgentsAgentParams(betaManagedAgentsAgentParams)
                betaManagedAgentsBedrockAgentWithOverridesParams != null ->
                    visitor.visitBetaManagedAgentsBedrockAgentWithOverridesParams(
                        betaManagedAgentsBedrockAgentWithOverridesParams
                    )
                else -> visitor.unknown(_json)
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
        fun validate(): Agent = apply {
            if (validated) {
                return@apply
            }

            when {
                string != null -> {}
                betaManagedAgentsAgentParams != null -> betaManagedAgentsAgentParams.validate()
                betaManagedAgentsBedrockAgentWithOverridesParams != null ->
                    betaManagedAgentsBedrockAgentWithOverridesParams.validate()
                else -> throw AnthropicInvalidDataException("Unknown Agent: $_json")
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                string != null -> 1
                betaManagedAgentsAgentParams != null -> betaManagedAgentsAgentParams.validity()
                betaManagedAgentsBedrockAgentWithOverridesParams != null ->
                    betaManagedAgentsBedrockAgentWithOverridesParams.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Agent &&
                string == other.string &&
                betaManagedAgentsAgentParams == other.betaManagedAgentsAgentParams &&
                betaManagedAgentsBedrockAgentWithOverridesParams ==
                    other.betaManagedAgentsBedrockAgentWithOverridesParams
        }

        override fun hashCode(): Int =
            Objects.hash(
                string,
                betaManagedAgentsAgentParams,
                betaManagedAgentsBedrockAgentWithOverridesParams,
            )

        override fun toString(): String =
            when {
                string != null -> "Agent{string=$string}"
                betaManagedAgentsAgentParams != null ->
                    "Agent{betaManagedAgentsAgentParams=$betaManagedAgentsAgentParams}"
                betaManagedAgentsBedrockAgentWithOverridesParams != null ->
                    "Agent{betaManagedAgentsBedrockAgentWithOverridesParams=$betaManagedAgentsBedrockAgentWithOverridesParams}"
                _json != null -> "Agent{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Agent")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Agent(string = string)

            /**
             * Specification for an Agent. Provide a specific `version` or use the short-form
             * `agent="agent_id"` for the most recent version
             */
            @JvmStatic
            fun ofBetaManagedAgentsAgentParams(
                betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams
            ) = Agent(betaManagedAgentsAgentParams = betaManagedAgentsAgentParams)

            /**
             * Returns an immutable instance of [Agent] whose [ofBetaManagedAgentsAgentParams]
             * variant is built from the given required [id].
             */
            @JvmStatic
            fun ofBetaManagedAgentsAgentParams(id: String) =
                ofBetaManagedAgentsAgentParams(BetaManagedAgentsAgentParams.of(id))

            /**
             * Reference to an `agent` plus optional configuration overrides. Each provided field
             * replaces the agent's value for this session; the agent resource is unchanged.
             */
            @JvmStatic
            fun ofBetaManagedAgentsBedrockAgentWithOverridesParams(
                betaManagedAgentsBedrockAgentWithOverridesParams:
                    BetaManagedAgentsBedrockAgentWithOverridesParams
            ) =
                Agent(
                    betaManagedAgentsBedrockAgentWithOverridesParams =
                        betaManagedAgentsBedrockAgentWithOverridesParams
                )

            /**
             * Returns an immutable instance of [Agent] whose
             * [ofBetaManagedAgentsBedrockAgentWithOverridesParams] variant is built from the given
             * required [id].
             */
            @JvmStatic
            fun ofBetaManagedAgentsBedrockAgentWithOverridesParams(id: String) =
                ofBetaManagedAgentsBedrockAgentWithOverridesParams(
                    BetaManagedAgentsBedrockAgentWithOverridesParams.of(id)
                )
        }

        /** An interface that defines how to map each variant of [Agent] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitString(string: String): T

            /**
             * Specification for an Agent. Provide a specific `version` or use the short-form
             * `agent="agent_id"` for the most recent version
             */
            fun visitBetaManagedAgentsAgentParams(
                betaManagedAgentsAgentParams: BetaManagedAgentsAgentParams
            ): T

            /**
             * Reference to an `agent` plus optional configuration overrides. Each provided field
             * replaces the agent's value for this session; the agent resource is unchanged.
             */
            fun visitBetaManagedAgentsBedrockAgentWithOverridesParams(
                betaManagedAgentsBedrockAgentWithOverridesParams:
                    BetaManagedAgentsBedrockAgentWithOverridesParams
            ): T

            /**
             * Maps an unknown variant of [Agent] to a value of type [T].
             *
             * An instance of [Agent] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Agent: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Agent>(Agent::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Agent {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsAgentParams>())
                                ?.let { Agent(betaManagedAgentsAgentParams = it, _json = json) },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<
                                        BetaManagedAgentsBedrockAgentWithOverridesParams
                                    >(),
                                )
                                ?.let {
                                    Agent(
                                        betaManagedAgentsBedrockAgentWithOverridesParams = it,
                                        _json = json,
                                    )
                                },
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                Agent(string = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Agent(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Agent>(Agent::class) {

            override fun serialize(
                value: Agent,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.betaManagedAgentsAgentParams != null ->
                        generator.writeObject(value.betaManagedAgentsAgentParams)
                    value.betaManagedAgentsBedrockAgentWithOverridesParams != null ->
                        generator.writeObject(
                            value.betaManagedAgentsBedrockAgentWithOverridesParams
                        )
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Agent")
                }
            }
        }
    }

    /**
     * Arbitrary key-value metadata attached to the session. Maximum 16 pairs, keys up to 64 chars,
     * values up to 512 chars.
     */
    class Metadata
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Metadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                additionalProperties = metadata.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Metadata = Metadata(additionalProperties.toImmutable())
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockSessionCreateParams &&
            betas == other.betas &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(betas, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "BedrockSessionCreateParams{betas=$betas, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}

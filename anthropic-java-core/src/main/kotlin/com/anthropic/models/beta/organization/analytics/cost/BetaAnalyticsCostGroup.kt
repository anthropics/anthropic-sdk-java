package com.anthropic.models.beta.organization.analytics.cost

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsActor
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsActorType
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsApiActor
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsClaudeTagCategory
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsContextWindow
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsFederatedActor
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsGroupedCostType
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsReportUserActor
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsServiceAccountActor
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsServiceTier
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsSpeed
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsTokenType
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsUsageCostInferenceGeo
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** The dimension values one cost row is broken out by, including `cost_type` and `token_type`. */
class BetaAnalyticsCostGroup
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val actor: JsonField<BetaAnalyticsActor>,
    private val actorType: JsonField<BetaAnalyticsActorType>,
    private val agentId: JsonField<String>,
    private val apiKeyId: JsonField<String>,
    private val claudeProjectId: JsonField<String>,
    private val claudeTagCategory: JsonField<BetaAnalyticsClaudeTagCategory>,
    private val claudeTagUserId: JsonField<String>,
    private val contextWindow: JsonField<BetaAnalyticsContextWindow>,
    private val costType: JsonField<BetaAnalyticsGroupedCostType>,
    private val deploymentId: JsonField<String>,
    private val environmentId: JsonField<String>,
    private val inferenceGeo: JsonField<BetaAnalyticsUsageCostInferenceGeo>,
    private val model: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val product: JsonField<String>,
    private val rbacGroupId: JsonField<String>,
    private val serviceTier: JsonField<BetaAnalyticsServiceTier>,
    private val sessionId: JsonField<String>,
    private val slackChannelId: JsonField<String>,
    private val speed: JsonField<BetaAnalyticsSpeed>,
    private val tags: JsonField<Tags>,
    private val tokenType: JsonField<BetaAnalyticsTokenType>,
    private val userProfileId: JsonField<String>,
    private val workspaceId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("actor")
        @ExcludeMissing
        actor: JsonField<BetaAnalyticsActor> = JsonMissing.of(),
        @JsonProperty("actor_type")
        @ExcludeMissing
        actorType: JsonField<BetaAnalyticsActorType> = JsonMissing.of(),
        @JsonProperty("agent_id") @ExcludeMissing agentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("api_key_id") @ExcludeMissing apiKeyId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("claude_project_id")
        @ExcludeMissing
        claudeProjectId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("claude_tag_category")
        @ExcludeMissing
        claudeTagCategory: JsonField<BetaAnalyticsClaudeTagCategory> = JsonMissing.of(),
        @JsonProperty("claude_tag_user_id")
        @ExcludeMissing
        claudeTagUserId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("context_window")
        @ExcludeMissing
        contextWindow: JsonField<BetaAnalyticsContextWindow> = JsonMissing.of(),
        @JsonProperty("cost_type")
        @ExcludeMissing
        costType: JsonField<BetaAnalyticsGroupedCostType> = JsonMissing.of(),
        @JsonProperty("deployment_id")
        @ExcludeMissing
        deploymentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("environment_id")
        @ExcludeMissing
        environmentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("inference_geo")
        @ExcludeMissing
        inferenceGeo: JsonField<BetaAnalyticsUsageCostInferenceGeo> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("product") @ExcludeMissing product: JsonField<String> = JsonMissing.of(),
        @JsonProperty("rbac_group_id")
        @ExcludeMissing
        rbacGroupId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("service_tier")
        @ExcludeMissing
        serviceTier: JsonField<BetaAnalyticsServiceTier> = JsonMissing.of(),
        @JsonProperty("session_id") @ExcludeMissing sessionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("slack_channel_id")
        @ExcludeMissing
        slackChannelId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("speed")
        @ExcludeMissing
        speed: JsonField<BetaAnalyticsSpeed> = JsonMissing.of(),
        @JsonProperty("tags") @ExcludeMissing tags: JsonField<Tags> = JsonMissing.of(),
        @JsonProperty("token_type")
        @ExcludeMissing
        tokenType: JsonField<BetaAnalyticsTokenType> = JsonMissing.of(),
        @JsonProperty("user_profile_id")
        @ExcludeMissing
        userProfileId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("workspace_id")
        @ExcludeMissing
        workspaceId: JsonField<String> = JsonMissing.of(),
    ) : this(
        actor,
        actorType,
        agentId,
        apiKeyId,
        claudeProjectId,
        claudeTagCategory,
        claudeTagUserId,
        contextWindow,
        costType,
        deploymentId,
        environmentId,
        inferenceGeo,
        model,
        organizationId,
        product,
        rbacGroupId,
        serviceTier,
        sessionId,
        slackChannelId,
        speed,
        tags,
        tokenType,
        userProfileId,
        workspaceId,
        mutableMapOf(),
    )

    /**
     * The identity the usage is attributed to: the user if one is attributed, else the service
     * account, else the federated (cloud-platform) identity, else the API key. Populated only when
     * `actor` is in `group_by[]`; null for usage with no attributable identity, and for users' and
     * federated identities' usage when the reader is a member who can see only some workspaces.
     * Distinct identities the server cannot render also read null, each as its own row.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun actor(): Optional<BetaAnalyticsActor> = actor.getOptional("actor")

    /**
     * Kind of identity the usage is attributed to; matches `actor.type` when `actor` is set.
     * Populated only when `actor_type` is in `group_by[]`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun actorType(): Optional<BetaAnalyticsActorType> = actorType.getOptional("actor_type")

    /**
     * Claude Managed Agents agent whose session incurred the usage. Populated only when `agent_id`
     * is in `group_by[]`; null for usage outside a managed session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun agentId(): Optional<String> = agentId.getOptional("agent_id")

    /**
     * API key that authenticated the requests, as a tagged API key ID, whichever identity `actor`
     * resolves to. Populated only when `api_key_id` is in `group_by[]`; null for usage not
     * authenticated by an API key.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun apiKeyId(): Optional<String> = apiKeyId.getOptional("api_key_id")

    /**
     * claude.ai Project the usage ran in, as its Project ID (for example `claude_proj_...` or
     * `chan_...`), never the Project name. Claude Enterprise organizations only: where the
     * organization can't use this dimension, a request that groups or filters by it gets a 400.
     * Null unless `claude_project_id` is in `group_by[]`; also null for usage outside a Project,
     * for products that do not record a Project, for most usage from before Project IDs were
     * captured, and for some usage that had no Project assigned when it ran. Grouping by it cannot
     * be combined with `group_by[]=rbac_group_id` or the `rbac_group_ids[]` filter. Grouped only by
     * it, by Project tags, or by both (on `/cost`, `cost_type` and `token_type` don't count as
     * other dimensions), the date range may span at most 3 days with `time_bucket_width` "1h" and
     * at most 6 hours with "1m"; a parent organization's API key can group by it only with daily
     * buckets or none, and can't group by a Project tag. Grouping by it or a Project tag with any
     * other dimension needs daily buckets or none, an `ending_at`, and a date range of at most 3
     * days; a parent organization's API key can't group that way.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun claudeProjectId(): Optional<String> = claudeProjectId.getOptional("claude_project_id")

    /**
     * Claude Tag (Claude in Slack) spend category: `engaged` (a person addressed Claude in a
     * channel or thread), `proactive` (Claude responded without being addressed), `scheduled` (a
     * scheduled routine ran), `monitoring` (Claude watching a channel it was asked to monitor), or
     * `dm` (direct messages with Claude). Populated only when `claude_tag_category` is in
     * `group_by[]`; null for usage that is not Claude Tag. New categories may be added over time.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun claudeTagCategory(): Optional<BetaAnalyticsClaudeTagCategory> =
        claudeTagCategory.getOptional("claude_tag_category")

    /**
     * Slack user ID (for example `U0123ABCDEF`) of the member the Claude Tag (Claude in Slack)
     * usage is attributed to, not a claude.ai user ID. Populated only when `claude_tag_user_id` is
     * in `group_by[]`; null for usage that is not Claude Tag and for Claude Tag usage that is not
     * attributed to a single user (for example `monitoring`, and `proactive` usage Claude
     * initiated), so per-user rows can sum to less than the Claude Tag total. Cannot be combined
     * with `group_by[]=rbac_group_id` or the `rbac_group_ids[]` filter.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun claudeTagUserId(): Optional<String> = claudeTagUserId.getOptional("claude_tag_user_id")

    /**
     * Context-window pricing tier of the usage or cost. Null unless `context_window` is in
     * `group_by[]`; it can also be null on grouped rows with no context-window tier, such as code
     * execution.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contextWindow(): Optional<BetaAnalyticsContextWindow> =
        contextWindow.getOptional("context_window")

    /**
     * Cost component breakdown; null when returning the combined total.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun costType(): Optional<BetaAnalyticsGroupedCostType> = costType.getOptional("cost_type")

    /**
     * Deployment that started the Claude Managed Agents session. Populated only when
     * `deployment_id` is in `group_by[]`; null for usage outside a managed session and for sessions
     * no deployment started.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun deploymentId(): Optional<String> = deploymentId.getOptional("deployment_id")

    /**
     * Claude Managed Agents environment the session ran in. Populated only when `environment_id` is
     * in `group_by[]`; null for usage outside a managed session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun environmentId(): Optional<String> = environmentId.getOptional("environment_id")

    /**
     * Inference region of the usage or cost. Null unless `inference_geo` is in `group_by[]`; it can
     * also be null on grouped rows where the region is not set (the rows that
     * `inference_geos[]=not_available` matches).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun inferenceGeo(): Optional<BetaAnalyticsUsageCostInferenceGeo> =
        inferenceGeo.getOptional("inference_geo")

    /**
     * Model that produced the usage or cost, as a model name in the form the `models[]` filter
     * accepts (for example, `claude-opus-5-5`). Null unless `model` is in `group_by[]`; it can also
     * be null on grouped rows whose usage or cost is not attributed to a specific model, such as
     * code execution or some flat fees.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun model(): Optional<String> = model.getOptional("model")

    /**
     * UUID of the child organization the usage belongs to, on a parent organization's report across
     * its children. Null unless `organization_id` is in `group_by[]`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun organizationId(): Optional<String> = organizationId.getOptional("organization_id")

    /**
     * Product surface that produced the usage or cost. Null unless product is in `group_by[]`; it
     * can also be null on grouped rows whose usage cannot be attributed to a known surface. Values
     * include `chat`, `claude_code`, `cowork`, `office_agent`, `claude_in_chrome`, `claude_design`,
     * `claude_tag`, `chat_cowork_unified`, `claude_meetings`, and `science`. `claude_tag` is Claude
     * Tag, the Claude product in Slack. `chat_cowork_unified` is Chat and Cowork unified, Cowork's
     * features inside claude.ai chat: chat and Cowork usage by a member who has it turned on is
     * reported under this value instead of `chat` or `cowork`. It is accepted as a filter only
     * where Chat and Cowork unified is available. `claude_meetings` is work that Claude Meetings
     * runs for the organization rather than for a user account. Some of that work is reported under
     * `claude_code` instead, including work from before the organization's reports began to show
     * `claude_meetings`. Other Claude Meetings usage, such as Claude using a member's connectors in
     * a meeting, is reported as a member's own usage and not under `claude_meetings`. `science` is
     * Claude Science. Use of the Claude Science plugin in chat and Cowork can be reported under
     * `chat`, `cowork`, or `chat_cowork_unified` instead. `cc_security_autopatch` is work that
     * Claude Security runs for the organization. Some unattributed usage is reported as "other".
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun product(): Optional<String> = product.getOptional("product")

    /**
     * RBAC group (team) the usage is attributed to, in the public tagged `rbac_group_...` spelling
     * — the same spelling the activity resources use for this key, so the same team has one id
     * across resources and it round-trips as an `rbac_group_ids[]` filter value. Populated only
     * when `rbac_group_id` is in `group_by[]`. Any-membership semantics: a user in several groups
     * contributes their full usage to each of those groups' rows, so the named-group rows overlap
     * and their sum can exceed the org total. A null value is the single unassigned row: users in
     * no group on that (UTC) day. For the true org total, run the same query without `group_by[]`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rbacGroupId(): Optional<String> = rbacGroupId.getOptional("rbac_group_id")

    /**
     * Service tier the usage was served at. Populated only when `service_tier` is in `group_by[]`;
     * null for usage with no service tier (for example, code execution).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun serviceTier(): Optional<BetaAnalyticsServiceTier> = serviceTier.getOptional("service_tier")

    /**
     * Claude Managed Agents session that incurred the usage. Populated only when `session_id` is in
     * `group_by[]`; null for usage outside a managed session.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sessionId(): Optional<String> = sessionId.getOptional("session_id")

    /**
     * Slack channel the usage originated from. Populated only when `slack_channel_id` is in
     * `group_by[]`; null for usage outside Slack, for some Claude Tag usage that has no channel
     * recorded, and for usage recorded before channel attribution was enabled.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun slackChannelId(): Optional<String> = slackChannelId.getOptional("slack_channel_id")

    /**
     * Inference speed mode of the usage or cost: `fast` or `standard`. Null unless `speed` is in
     * `group_by[]`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun speed(): Optional<BetaAnalyticsSpeed> = speed.getOptional("speed")

    /**
     * The row's value for each tag in `group_by[]`, under its namespace, as in `{"claude_project":
     * {"cost_code": "CC4410"}}`. A value is null for usage with no value for that key. Keys match
     * ignoring case, so a row's key can differ in case from the key you sent. Under `claude_apps`,
     * a value that isn't one of the key's values shows as `anthropic:unknown:<id>`, where `<id>` is
     * the value's ID, or as `anthropic:unknown` if it has no ID. You can filter on these labels.
     * Null unless a tag is in `group_by[]`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tags(): Optional<Tags> = tags.getOptional("tags")

    /**
     * Token type when `cost_type` is `tokens`; null otherwise.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tokenType(): Optional<BetaAnalyticsTokenType> = tokenType.getOptional("token_type")

    /**
     * User profile the usage was attributed to, as a tagged `uprof_` ID. Populated only when
     * `user_profile_id` is in `group_by[]`; null for usage that named no profile.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun userProfileId(): Optional<String> = userProfileId.getOptional("user_profile_id")

    /**
     * Workspace the usage occurred in, as a tagged workspace ID, including a Claude Platform
     * organization's default workspace. Populated only when `workspace_id` is in `group_by[]`; null
     * for usage in a Claude Enterprise organization's default workspace, which is its only
     * workspace.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun workspaceId(): Optional<String> = workspaceId.getOptional("workspace_id")

    /**
     * Returns the raw JSON value of [actor].
     *
     * Unlike [actor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("actor") @ExcludeMissing fun _actor(): JsonField<BetaAnalyticsActor> = actor

    /**
     * Returns the raw JSON value of [actorType].
     *
     * Unlike [actorType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("actor_type")
    @ExcludeMissing
    fun _actorType(): JsonField<BetaAnalyticsActorType> = actorType

    /**
     * Returns the raw JSON value of [agentId].
     *
     * Unlike [agentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent_id") @ExcludeMissing fun _agentId(): JsonField<String> = agentId

    /**
     * Returns the raw JSON value of [apiKeyId].
     *
     * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("api_key_id") @ExcludeMissing fun _apiKeyId(): JsonField<String> = apiKeyId

    /**
     * Returns the raw JSON value of [claudeProjectId].
     *
     * Unlike [claudeProjectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("claude_project_id")
    @ExcludeMissing
    fun _claudeProjectId(): JsonField<String> = claudeProjectId

    /**
     * Returns the raw JSON value of [claudeTagCategory].
     *
     * Unlike [claudeTagCategory], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("claude_tag_category")
    @ExcludeMissing
    fun _claudeTagCategory(): JsonField<BetaAnalyticsClaudeTagCategory> = claudeTagCategory

    /**
     * Returns the raw JSON value of [claudeTagUserId].
     *
     * Unlike [claudeTagUserId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("claude_tag_user_id")
    @ExcludeMissing
    fun _claudeTagUserId(): JsonField<String> = claudeTagUserId

    /**
     * Returns the raw JSON value of [contextWindow].
     *
     * Unlike [contextWindow], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("context_window")
    @ExcludeMissing
    fun _contextWindow(): JsonField<BetaAnalyticsContextWindow> = contextWindow

    /**
     * Returns the raw JSON value of [costType].
     *
     * Unlike [costType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cost_type")
    @ExcludeMissing
    fun _costType(): JsonField<BetaAnalyticsGroupedCostType> = costType

    /**
     * Returns the raw JSON value of [deploymentId].
     *
     * Unlike [deploymentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("deployment_id")
    @ExcludeMissing
    fun _deploymentId(): JsonField<String> = deploymentId

    /**
     * Returns the raw JSON value of [environmentId].
     *
     * Unlike [environmentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("environment_id")
    @ExcludeMissing
    fun _environmentId(): JsonField<String> = environmentId

    /**
     * Returns the raw JSON value of [inferenceGeo].
     *
     * Unlike [inferenceGeo], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("inference_geo")
    @ExcludeMissing
    fun _inferenceGeo(): JsonField<BetaAnalyticsUsageCostInferenceGeo> = inferenceGeo

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [product].
     *
     * Unlike [product], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product") @ExcludeMissing fun _product(): JsonField<String> = product

    /**
     * Returns the raw JSON value of [rbacGroupId].
     *
     * Unlike [rbacGroupId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rbac_group_id")
    @ExcludeMissing
    fun _rbacGroupId(): JsonField<String> = rbacGroupId

    /**
     * Returns the raw JSON value of [serviceTier].
     *
     * Unlike [serviceTier], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("service_tier")
    @ExcludeMissing
    fun _serviceTier(): JsonField<BetaAnalyticsServiceTier> = serviceTier

    /**
     * Returns the raw JSON value of [sessionId].
     *
     * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

    /**
     * Returns the raw JSON value of [slackChannelId].
     *
     * Unlike [slackChannelId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("slack_channel_id")
    @ExcludeMissing
    fun _slackChannelId(): JsonField<String> = slackChannelId

    /**
     * Returns the raw JSON value of [speed].
     *
     * Unlike [speed], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("speed") @ExcludeMissing fun _speed(): JsonField<BetaAnalyticsSpeed> = speed

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<Tags> = tags

    /**
     * Returns the raw JSON value of [tokenType].
     *
     * Unlike [tokenType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("token_type")
    @ExcludeMissing
    fun _tokenType(): JsonField<BetaAnalyticsTokenType> = tokenType

    /**
     * Returns the raw JSON value of [userProfileId].
     *
     * Unlike [userProfileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("user_profile_id")
    @ExcludeMissing
    fun _userProfileId(): JsonField<String> = userProfileId

    /**
     * Returns the raw JSON value of [workspaceId].
     *
     * Unlike [workspaceId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("workspace_id")
    @ExcludeMissing
    fun _workspaceId(): JsonField<String> = workspaceId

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
         * Returns a mutable builder for constructing an instance of [BetaAnalyticsCostGroup].
         *
         * The following fields are required:
         * ```java
         * .actor()
         * .actorType()
         * .agentId()
         * .apiKeyId()
         * .claudeProjectId()
         * .claudeTagCategory()
         * .claudeTagUserId()
         * .contextWindow()
         * .costType()
         * .deploymentId()
         * .environmentId()
         * .inferenceGeo()
         * .model()
         * .organizationId()
         * .product()
         * .rbacGroupId()
         * .serviceTier()
         * .sessionId()
         * .slackChannelId()
         * .speed()
         * .tags()
         * .tokenType()
         * .userProfileId()
         * .workspaceId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaAnalyticsCostGroup]. */
    class Builder internal constructor() {

        private var actor: JsonField<BetaAnalyticsActor>? = null
        private var actorType: JsonField<BetaAnalyticsActorType>? = null
        private var agentId: JsonField<String>? = null
        private var apiKeyId: JsonField<String>? = null
        private var claudeProjectId: JsonField<String>? = null
        private var claudeTagCategory: JsonField<BetaAnalyticsClaudeTagCategory>? = null
        private var claudeTagUserId: JsonField<String>? = null
        private var contextWindow: JsonField<BetaAnalyticsContextWindow>? = null
        private var costType: JsonField<BetaAnalyticsGroupedCostType>? = null
        private var deploymentId: JsonField<String>? = null
        private var environmentId: JsonField<String>? = null
        private var inferenceGeo: JsonField<BetaAnalyticsUsageCostInferenceGeo>? = null
        private var model: JsonField<String>? = null
        private var organizationId: JsonField<String>? = null
        private var product: JsonField<String>? = null
        private var rbacGroupId: JsonField<String>? = null
        private var serviceTier: JsonField<BetaAnalyticsServiceTier>? = null
        private var sessionId: JsonField<String>? = null
        private var slackChannelId: JsonField<String>? = null
        private var speed: JsonField<BetaAnalyticsSpeed>? = null
        private var tags: JsonField<Tags>? = null
        private var tokenType: JsonField<BetaAnalyticsTokenType>? = null
        private var userProfileId: JsonField<String>? = null
        private var workspaceId: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaAnalyticsCostGroup: BetaAnalyticsCostGroup) = apply {
            actor = betaAnalyticsCostGroup.actor
            actorType = betaAnalyticsCostGroup.actorType
            agentId = betaAnalyticsCostGroup.agentId
            apiKeyId = betaAnalyticsCostGroup.apiKeyId
            claudeProjectId = betaAnalyticsCostGroup.claudeProjectId
            claudeTagCategory = betaAnalyticsCostGroup.claudeTagCategory
            claudeTagUserId = betaAnalyticsCostGroup.claudeTagUserId
            contextWindow = betaAnalyticsCostGroup.contextWindow
            costType = betaAnalyticsCostGroup.costType
            deploymentId = betaAnalyticsCostGroup.deploymentId
            environmentId = betaAnalyticsCostGroup.environmentId
            inferenceGeo = betaAnalyticsCostGroup.inferenceGeo
            model = betaAnalyticsCostGroup.model
            organizationId = betaAnalyticsCostGroup.organizationId
            product = betaAnalyticsCostGroup.product
            rbacGroupId = betaAnalyticsCostGroup.rbacGroupId
            serviceTier = betaAnalyticsCostGroup.serviceTier
            sessionId = betaAnalyticsCostGroup.sessionId
            slackChannelId = betaAnalyticsCostGroup.slackChannelId
            speed = betaAnalyticsCostGroup.speed
            tags = betaAnalyticsCostGroup.tags
            tokenType = betaAnalyticsCostGroup.tokenType
            userProfileId = betaAnalyticsCostGroup.userProfileId
            workspaceId = betaAnalyticsCostGroup.workspaceId
            additionalProperties = betaAnalyticsCostGroup.additionalProperties.toMutableMap()
        }

        /**
         * The identity the usage is attributed to: the user if one is attributed, else the service
         * account, else the federated (cloud-platform) identity, else the API key. Populated only
         * when `actor` is in `group_by[]`; null for usage with no attributable identity, and for
         * users' and federated identities' usage when the reader is a member who can see only some
         * workspaces. Distinct identities the server cannot render also read null, each as its own
         * row.
         */
        fun actor(actor: BetaAnalyticsActor?) = actor(JsonField.ofNullable(actor))

        /** Alias for calling [Builder.actor] with `actor.orElse(null)`. */
        fun actor(actor: Optional<BetaAnalyticsActor>) = actor(actor.getOrNull())

        /**
         * Sets [Builder.actor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.actor] with a well-typed [BetaAnalyticsActor] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun actor(actor: JsonField<BetaAnalyticsActor>) = apply { this.actor = actor }

        /** Alias for calling [actor] with `BetaAnalyticsActor.ofUser(user)`. */
        fun actor(user: BetaAnalyticsReportUserActor) = actor(BetaAnalyticsActor.ofUser(user))

        /** Alias for calling [actor] with `BetaAnalyticsActor.ofServiceAccount(serviceAccount)`. */
        fun actor(serviceAccount: BetaAnalyticsServiceAccountActor) =
            actor(BetaAnalyticsActor.ofServiceAccount(serviceAccount))

        /**
         * Alias for calling [actor] with the following:
         * ```java
         * BetaAnalyticsServiceAccountActor.builder()
         *     .serviceAccountId(serviceAccountId)
         *     .build()
         * ```
         */
        fun serviceAccountActor(serviceAccountId: String) =
            actor(
                BetaAnalyticsServiceAccountActor.builder()
                    .serviceAccountId(serviceAccountId)
                    .build()
            )

        /** Alias for calling [actor] with `BetaAnalyticsActor.ofFederated(federated)`. */
        fun actor(federated: BetaAnalyticsFederatedActor) =
            actor(BetaAnalyticsActor.ofFederated(federated))

        /** Alias for calling [actor] with `BetaAnalyticsActor.ofApi(api)`. */
        fun actor(api: BetaAnalyticsApiActor) = actor(BetaAnalyticsActor.ofApi(api))

        /**
         * Alias for calling [actor] with the following:
         * ```java
         * BetaAnalyticsApiActor.builder()
         *     .apiKeyId(apiKeyId)
         *     .build()
         * ```
         */
        fun apiActor(apiKeyId: String) =
            actor(BetaAnalyticsApiActor.builder().apiKeyId(apiKeyId).build())

        /**
         * Kind of identity the usage is attributed to; matches `actor.type` when `actor` is set.
         * Populated only when `actor_type` is in `group_by[]`.
         */
        fun actorType(actorType: BetaAnalyticsActorType?) =
            actorType(JsonField.ofNullable(actorType))

        /** Alias for calling [Builder.actorType] with `actorType.orElse(null)`. */
        fun actorType(actorType: Optional<BetaAnalyticsActorType>) =
            actorType(actorType.getOrNull())

        /**
         * Sets [Builder.actorType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.actorType] with a well-typed [BetaAnalyticsActorType]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun actorType(actorType: JsonField<BetaAnalyticsActorType>) = apply {
            this.actorType = actorType
        }

        /**
         * Claude Managed Agents agent whose session incurred the usage. Populated only when
         * `agent_id` is in `group_by[]`; null for usage outside a managed session.
         */
        fun agentId(agentId: String?) = agentId(JsonField.ofNullable(agentId))

        /** Alias for calling [Builder.agentId] with `agentId.orElse(null)`. */
        fun agentId(agentId: Optional<String>) = agentId(agentId.getOrNull())

        /**
         * Sets [Builder.agentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agentId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agentId(agentId: JsonField<String>) = apply { this.agentId = agentId }

        /**
         * API key that authenticated the requests, as a tagged API key ID, whichever identity
         * `actor` resolves to. Populated only when `api_key_id` is in `group_by[]`; null for usage
         * not authenticated by an API key.
         */
        fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

        /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
        fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

        /**
         * Sets [Builder.apiKeyId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.apiKeyId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

        /**
         * claude.ai Project the usage ran in, as its Project ID (for example `claude_proj_...` or
         * `chan_...`), never the Project name. Claude Enterprise organizations only: where the
         * organization can't use this dimension, a request that groups or filters by it gets a 400.
         * Null unless `claude_project_id` is in `group_by[]`; also null for usage outside a
         * Project, for products that do not record a Project, for most usage from before Project
         * IDs were captured, and for some usage that had no Project assigned when it ran. Grouping
         * by it cannot be combined with `group_by[]=rbac_group_id` or the `rbac_group_ids[]`
         * filter. Grouped only by it, by Project tags, or by both (on `/cost`, `cost_type` and
         * `token_type` don't count as other dimensions), the date range may span at most 3 days
         * with `time_bucket_width` "1h" and at most 6 hours with "1m"; a parent organization's API
         * key can group by it only with daily buckets or none, and can't group by a Project tag.
         * Grouping by it or a Project tag with any other dimension needs daily buckets or none, an
         * `ending_at`, and a date range of at most 3 days; a parent organization's API key can't
         * group that way.
         */
        fun claudeProjectId(claudeProjectId: String?) =
            claudeProjectId(JsonField.ofNullable(claudeProjectId))

        /** Alias for calling [Builder.claudeProjectId] with `claudeProjectId.orElse(null)`. */
        fun claudeProjectId(claudeProjectId: Optional<String>) =
            claudeProjectId(claudeProjectId.getOrNull())

        /**
         * Sets [Builder.claudeProjectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.claudeProjectId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun claudeProjectId(claudeProjectId: JsonField<String>) = apply {
            this.claudeProjectId = claudeProjectId
        }

        /**
         * Claude Tag (Claude in Slack) spend category: `engaged` (a person addressed Claude in a
         * channel or thread), `proactive` (Claude responded without being addressed), `scheduled`
         * (a scheduled routine ran), `monitoring` (Claude watching a channel it was asked to
         * monitor), or `dm` (direct messages with Claude). Populated only when
         * `claude_tag_category` is in `group_by[]`; null for usage that is not Claude Tag. New
         * categories may be added over time.
         */
        fun claudeTagCategory(claudeTagCategory: BetaAnalyticsClaudeTagCategory?) =
            claudeTagCategory(JsonField.ofNullable(claudeTagCategory))

        /** Alias for calling [Builder.claudeTagCategory] with `claudeTagCategory.orElse(null)`. */
        fun claudeTagCategory(claudeTagCategory: Optional<BetaAnalyticsClaudeTagCategory>) =
            claudeTagCategory(claudeTagCategory.getOrNull())

        /**
         * Sets [Builder.claudeTagCategory] to an arbitrary JSON value.
         *
         * You should usually call [Builder.claudeTagCategory] with a well-typed
         * [BetaAnalyticsClaudeTagCategory] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun claudeTagCategory(claudeTagCategory: JsonField<BetaAnalyticsClaudeTagCategory>) =
            apply {
                this.claudeTagCategory = claudeTagCategory
            }

        /**
         * Slack user ID (for example `U0123ABCDEF`) of the member the Claude Tag (Claude in Slack)
         * usage is attributed to, not a claude.ai user ID. Populated only when `claude_tag_user_id`
         * is in `group_by[]`; null for usage that is not Claude Tag and for Claude Tag usage that
         * is not attributed to a single user (for example `monitoring`, and `proactive` usage
         * Claude initiated), so per-user rows can sum to less than the Claude Tag total. Cannot be
         * combined with `group_by[]=rbac_group_id` or the `rbac_group_ids[]` filter.
         */
        fun claudeTagUserId(claudeTagUserId: String?) =
            claudeTagUserId(JsonField.ofNullable(claudeTagUserId))

        /** Alias for calling [Builder.claudeTagUserId] with `claudeTagUserId.orElse(null)`. */
        fun claudeTagUserId(claudeTagUserId: Optional<String>) =
            claudeTagUserId(claudeTagUserId.getOrNull())

        /**
         * Sets [Builder.claudeTagUserId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.claudeTagUserId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun claudeTagUserId(claudeTagUserId: JsonField<String>) = apply {
            this.claudeTagUserId = claudeTagUserId
        }

        /**
         * Context-window pricing tier of the usage or cost. Null unless `context_window` is in
         * `group_by[]`; it can also be null on grouped rows with no context-window tier, such as
         * code execution.
         */
        fun contextWindow(contextWindow: BetaAnalyticsContextWindow?) =
            contextWindow(JsonField.ofNullable(contextWindow))

        /** Alias for calling [Builder.contextWindow] with `contextWindow.orElse(null)`. */
        fun contextWindow(contextWindow: Optional<BetaAnalyticsContextWindow>) =
            contextWindow(contextWindow.getOrNull())

        /**
         * Sets [Builder.contextWindow] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contextWindow] with a well-typed
         * [BetaAnalyticsContextWindow] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun contextWindow(contextWindow: JsonField<BetaAnalyticsContextWindow>) = apply {
            this.contextWindow = contextWindow
        }

        /** Cost component breakdown; null when returning the combined total. */
        fun costType(costType: BetaAnalyticsGroupedCostType?) =
            costType(JsonField.ofNullable(costType))

        /** Alias for calling [Builder.costType] with `costType.orElse(null)`. */
        fun costType(costType: Optional<BetaAnalyticsGroupedCostType>) =
            costType(costType.getOrNull())

        /**
         * Sets [Builder.costType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.costType] with a well-typed
         * [BetaAnalyticsGroupedCostType] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun costType(costType: JsonField<BetaAnalyticsGroupedCostType>) = apply {
            this.costType = costType
        }

        /**
         * Deployment that started the Claude Managed Agents session. Populated only when
         * `deployment_id` is in `group_by[]`; null for usage outside a managed session and for
         * sessions no deployment started.
         */
        fun deploymentId(deploymentId: String?) = deploymentId(JsonField.ofNullable(deploymentId))

        /** Alias for calling [Builder.deploymentId] with `deploymentId.orElse(null)`. */
        fun deploymentId(deploymentId: Optional<String>) = deploymentId(deploymentId.getOrNull())

        /**
         * Sets [Builder.deploymentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deploymentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun deploymentId(deploymentId: JsonField<String>) = apply {
            this.deploymentId = deploymentId
        }

        /**
         * Claude Managed Agents environment the session ran in. Populated only when
         * `environment_id` is in `group_by[]`; null for usage outside a managed session.
         */
        fun environmentId(environmentId: String?) =
            environmentId(JsonField.ofNullable(environmentId))

        /** Alias for calling [Builder.environmentId] with `environmentId.orElse(null)`. */
        fun environmentId(environmentId: Optional<String>) =
            environmentId(environmentId.getOrNull())

        /**
         * Sets [Builder.environmentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.environmentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun environmentId(environmentId: JsonField<String>) = apply {
            this.environmentId = environmentId
        }

        /**
         * Inference region of the usage or cost. Null unless `inference_geo` is in `group_by[]`; it
         * can also be null on grouped rows where the region is not set (the rows that
         * `inference_geos[]=not_available` matches).
         */
        fun inferenceGeo(inferenceGeo: BetaAnalyticsUsageCostInferenceGeo?) =
            inferenceGeo(JsonField.ofNullable(inferenceGeo))

        /** Alias for calling [Builder.inferenceGeo] with `inferenceGeo.orElse(null)`. */
        fun inferenceGeo(inferenceGeo: Optional<BetaAnalyticsUsageCostInferenceGeo>) =
            inferenceGeo(inferenceGeo.getOrNull())

        /**
         * Sets [Builder.inferenceGeo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inferenceGeo] with a well-typed
         * [BetaAnalyticsUsageCostInferenceGeo] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun inferenceGeo(inferenceGeo: JsonField<BetaAnalyticsUsageCostInferenceGeo>) = apply {
            this.inferenceGeo = inferenceGeo
        }

        /**
         * Model that produced the usage or cost, as a model name in the form the `models[]` filter
         * accepts (for example, `claude-opus-5-5`). Null unless `model` is in `group_by[]`; it can
         * also be null on grouped rows whose usage or cost is not attributed to a specific model,
         * such as code execution or some flat fees.
         */
        fun model(model: String?) = model(JsonField.ofNullable(model))

        /** Alias for calling [Builder.model] with `model.orElse(null)`. */
        fun model(model: Optional<String>) = model(model.getOrNull())

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<String>) = apply { this.model = model }

        /**
         * UUID of the child organization the usage belongs to, on a parent organization's report
         * across its children. Null unless `organization_id` is in `group_by[]`.
         */
        fun organizationId(organizationId: String?) =
            organizationId(JsonField.ofNullable(organizationId))

        /** Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`. */
        fun organizationId(organizationId: Optional<String>) =
            organizationId(organizationId.getOrNull())

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) = apply {
            this.organizationId = organizationId
        }

        /**
         * Product surface that produced the usage or cost. Null unless product is in `group_by[]`;
         * it can also be null on grouped rows whose usage cannot be attributed to a known surface.
         * Values include `chat`, `claude_code`, `cowork`, `office_agent`, `claude_in_chrome`,
         * `claude_design`, `claude_tag`, `chat_cowork_unified`, `claude_meetings`, and `science`.
         * `claude_tag` is Claude Tag, the Claude product in Slack. `chat_cowork_unified` is Chat
         * and Cowork unified, Cowork's features inside claude.ai chat: chat and Cowork usage by a
         * member who has it turned on is reported under this value instead of `chat` or `cowork`.
         * It is accepted as a filter only where Chat and Cowork unified is available.
         * `claude_meetings` is work that Claude Meetings runs for the organization rather than for
         * a user account. Some of that work is reported under `claude_code` instead, including work
         * from before the organization's reports began to show `claude_meetings`. Other Claude
         * Meetings usage, such as Claude using a member's connectors in a meeting, is reported as a
         * member's own usage and not under `claude_meetings`. `science` is Claude Science. Use of
         * the Claude Science plugin in chat and Cowork can be reported under `chat`, `cowork`, or
         * `chat_cowork_unified` instead. `cc_security_autopatch` is work that Claude Security runs
         * for the organization. Some unattributed usage is reported as "other".
         */
        fun product(product: String?) = product(JsonField.ofNullable(product))

        /** Alias for calling [Builder.product] with `product.orElse(null)`. */
        fun product(product: Optional<String>) = product(product.getOrNull())

        /**
         * Sets [Builder.product] to an arbitrary JSON value.
         *
         * You should usually call [Builder.product] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun product(product: JsonField<String>) = apply { this.product = product }

        /**
         * RBAC group (team) the usage is attributed to, in the public tagged `rbac_group_...`
         * spelling — the same spelling the activity resources use for this key, so the same team
         * has one id across resources and it round-trips as an `rbac_group_ids[]` filter value.
         * Populated only when `rbac_group_id` is in `group_by[]`. Any-membership semantics: a user
         * in several groups contributes their full usage to each of those groups' rows, so the
         * named-group rows overlap and their sum can exceed the org total. A null value is the
         * single unassigned row: users in no group on that (UTC) day. For the true org total, run
         * the same query without `group_by[]`.
         */
        fun rbacGroupId(rbacGroupId: String?) = rbacGroupId(JsonField.ofNullable(rbacGroupId))

        /** Alias for calling [Builder.rbacGroupId] with `rbacGroupId.orElse(null)`. */
        fun rbacGroupId(rbacGroupId: Optional<String>) = rbacGroupId(rbacGroupId.getOrNull())

        /**
         * Sets [Builder.rbacGroupId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rbacGroupId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun rbacGroupId(rbacGroupId: JsonField<String>) = apply { this.rbacGroupId = rbacGroupId }

        /**
         * Service tier the usage was served at. Populated only when `service_tier` is in
         * `group_by[]`; null for usage with no service tier (for example, code execution).
         */
        fun serviceTier(serviceTier: BetaAnalyticsServiceTier?) =
            serviceTier(JsonField.ofNullable(serviceTier))

        /** Alias for calling [Builder.serviceTier] with `serviceTier.orElse(null)`. */
        fun serviceTier(serviceTier: Optional<BetaAnalyticsServiceTier>) =
            serviceTier(serviceTier.getOrNull())

        /**
         * Sets [Builder.serviceTier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serviceTier] with a well-typed
         * [BetaAnalyticsServiceTier] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun serviceTier(serviceTier: JsonField<BetaAnalyticsServiceTier>) = apply {
            this.serviceTier = serviceTier
        }

        /**
         * Claude Managed Agents session that incurred the usage. Populated only when `session_id`
         * is in `group_by[]`; null for usage outside a managed session.
         */
        fun sessionId(sessionId: String?) = sessionId(JsonField.ofNullable(sessionId))

        /** Alias for calling [Builder.sessionId] with `sessionId.orElse(null)`. */
        fun sessionId(sessionId: Optional<String>) = sessionId(sessionId.getOrNull())

        /**
         * Sets [Builder.sessionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

        /**
         * Slack channel the usage originated from. Populated only when `slack_channel_id` is in
         * `group_by[]`; null for usage outside Slack, for some Claude Tag usage that has no channel
         * recorded, and for usage recorded before channel attribution was enabled.
         */
        fun slackChannelId(slackChannelId: String?) =
            slackChannelId(JsonField.ofNullable(slackChannelId))

        /** Alias for calling [Builder.slackChannelId] with `slackChannelId.orElse(null)`. */
        fun slackChannelId(slackChannelId: Optional<String>) =
            slackChannelId(slackChannelId.getOrNull())

        /**
         * Sets [Builder.slackChannelId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.slackChannelId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun slackChannelId(slackChannelId: JsonField<String>) = apply {
            this.slackChannelId = slackChannelId
        }

        /**
         * Inference speed mode of the usage or cost: `fast` or `standard`. Null unless `speed` is
         * in `group_by[]`.
         */
        fun speed(speed: BetaAnalyticsSpeed?) = speed(JsonField.ofNullable(speed))

        /** Alias for calling [Builder.speed] with `speed.orElse(null)`. */
        fun speed(speed: Optional<BetaAnalyticsSpeed>) = speed(speed.getOrNull())

        /**
         * Sets [Builder.speed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.speed] with a well-typed [BetaAnalyticsSpeed] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun speed(speed: JsonField<BetaAnalyticsSpeed>) = apply { this.speed = speed }

        /**
         * The row's value for each tag in `group_by[]`, under its namespace, as in
         * `{"claude_project": {"cost_code": "CC4410"}}`. A value is null for usage with no value
         * for that key. Keys match ignoring case, so a row's key can differ in case from the key
         * you sent. Under `claude_apps`, a value that isn't one of the key's values shows as
         * `anthropic:unknown:<id>`, where `<id>` is the value's ID, or as `anthropic:unknown` if it
         * has no ID. You can filter on these labels. Null unless a tag is in `group_by[]`.
         */
        fun tags(tags: Tags?) = tags(JsonField.ofNullable(tags))

        /** Alias for calling [Builder.tags] with `tags.orElse(null)`. */
        fun tags(tags: Optional<Tags>) = tags(tags.getOrNull())

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed [Tags] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tags(tags: JsonField<Tags>) = apply { this.tags = tags }

        /** Token type when `cost_type` is `tokens`; null otherwise. */
        fun tokenType(tokenType: BetaAnalyticsTokenType?) =
            tokenType(JsonField.ofNullable(tokenType))

        /** Alias for calling [Builder.tokenType] with `tokenType.orElse(null)`. */
        fun tokenType(tokenType: Optional<BetaAnalyticsTokenType>) =
            tokenType(tokenType.getOrNull())

        /**
         * Sets [Builder.tokenType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tokenType] with a well-typed [BetaAnalyticsTokenType]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun tokenType(tokenType: JsonField<BetaAnalyticsTokenType>) = apply {
            this.tokenType = tokenType
        }

        /**
         * User profile the usage was attributed to, as a tagged `uprof_` ID. Populated only when
         * `user_profile_id` is in `group_by[]`; null for usage that named no profile.
         */
        fun userProfileId(userProfileId: String?) =
            userProfileId(JsonField.ofNullable(userProfileId))

        /** Alias for calling [Builder.userProfileId] with `userProfileId.orElse(null)`. */
        fun userProfileId(userProfileId: Optional<String>) =
            userProfileId(userProfileId.getOrNull())

        /**
         * Sets [Builder.userProfileId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userProfileId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun userProfileId(userProfileId: JsonField<String>) = apply {
            this.userProfileId = userProfileId
        }

        /**
         * Workspace the usage occurred in, as a tagged workspace ID, including a Claude Platform
         * organization's default workspace. Populated only when `workspace_id` is in `group_by[]`;
         * null for usage in a Claude Enterprise organization's default workspace, which is its only
         * workspace.
         */
        fun workspaceId(workspaceId: String?) = workspaceId(JsonField.ofNullable(workspaceId))

        /** Alias for calling [Builder.workspaceId] with `workspaceId.orElse(null)`. */
        fun workspaceId(workspaceId: Optional<String>) = workspaceId(workspaceId.getOrNull())

        /**
         * Sets [Builder.workspaceId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workspaceId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun workspaceId(workspaceId: JsonField<String>) = apply { this.workspaceId = workspaceId }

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
         * Returns an immutable instance of [BetaAnalyticsCostGroup].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .actor()
         * .actorType()
         * .agentId()
         * .apiKeyId()
         * .claudeProjectId()
         * .claudeTagCategory()
         * .claudeTagUserId()
         * .contextWindow()
         * .costType()
         * .deploymentId()
         * .environmentId()
         * .inferenceGeo()
         * .model()
         * .organizationId()
         * .product()
         * .rbacGroupId()
         * .serviceTier()
         * .sessionId()
         * .slackChannelId()
         * .speed()
         * .tags()
         * .tokenType()
         * .userProfileId()
         * .workspaceId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaAnalyticsCostGroup =
            BetaAnalyticsCostGroup(
                checkRequired("actor", actor),
                checkRequired("actorType", actorType),
                checkRequired("agentId", agentId),
                checkRequired("apiKeyId", apiKeyId),
                checkRequired("claudeProjectId", claudeProjectId),
                checkRequired("claudeTagCategory", claudeTagCategory),
                checkRequired("claudeTagUserId", claudeTagUserId),
                checkRequired("contextWindow", contextWindow),
                checkRequired("costType", costType),
                checkRequired("deploymentId", deploymentId),
                checkRequired("environmentId", environmentId),
                checkRequired("inferenceGeo", inferenceGeo),
                checkRequired("model", model),
                checkRequired("organizationId", organizationId),
                checkRequired("product", product),
                checkRequired("rbacGroupId", rbacGroupId),
                checkRequired("serviceTier", serviceTier),
                checkRequired("sessionId", sessionId),
                checkRequired("slackChannelId", slackChannelId),
                checkRequired("speed", speed),
                checkRequired("tags", tags),
                checkRequired("tokenType", tokenType),
                checkRequired("userProfileId", userProfileId),
                checkRequired("workspaceId", workspaceId),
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
    fun validate(): BetaAnalyticsCostGroup = apply {
        if (validated) {
            return@apply
        }

        actor().ifPresent { it.validate() }
        actorType().ifPresent { it.validate() }
        agentId()
        apiKeyId()
        claudeProjectId()
        claudeTagCategory().ifPresent { it.validate() }
        claudeTagUserId()
        contextWindow().ifPresent { it.validate() }
        costType().ifPresent { it.validate() }
        deploymentId()
        environmentId()
        inferenceGeo().ifPresent { it.validate() }
        model()
        organizationId()
        product()
        rbacGroupId()
        serviceTier().ifPresent { it.validate() }
        sessionId()
        slackChannelId()
        speed().ifPresent { it.validate() }
        tags().ifPresent { it.validate() }
        tokenType().ifPresent { it.validate() }
        userProfileId()
        workspaceId()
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
        (actor.asKnown().getOrNull()?.validity() ?: 0) +
            (actorType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (agentId.asKnown().isPresent) 1 else 0) +
            (if (apiKeyId.asKnown().isPresent) 1 else 0) +
            (if (claudeProjectId.asKnown().isPresent) 1 else 0) +
            (claudeTagCategory.asKnown().getOrNull()?.validity() ?: 0) +
            (if (claudeTagUserId.asKnown().isPresent) 1 else 0) +
            (contextWindow.asKnown().getOrNull()?.validity() ?: 0) +
            (costType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (deploymentId.asKnown().isPresent) 1 else 0) +
            (if (environmentId.asKnown().isPresent) 1 else 0) +
            (inferenceGeo.asKnown().getOrNull()?.validity() ?: 0) +
            (if (model.asKnown().isPresent) 1 else 0) +
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            (if (product.asKnown().isPresent) 1 else 0) +
            (if (rbacGroupId.asKnown().isPresent) 1 else 0) +
            (serviceTier.asKnown().getOrNull()?.validity() ?: 0) +
            (if (sessionId.asKnown().isPresent) 1 else 0) +
            (if (slackChannelId.asKnown().isPresent) 1 else 0) +
            (speed.asKnown().getOrNull()?.validity() ?: 0) +
            (tags.asKnown().getOrNull()?.validity() ?: 0) +
            (tokenType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (userProfileId.asKnown().isPresent) 1 else 0) +
            (if (workspaceId.asKnown().isPresent) 1 else 0)

    /**
     * The row's value for each tag in `group_by[]`, under its namespace, as in `{"claude_project":
     * {"cost_code": "CC4410"}}`. A value is null for usage with no value for that key. Keys match
     * ignoring case, so a row's key can differ in case from the key you sent. Under `claude_apps`,
     * a value that isn't one of the key's values shows as `anthropic:unknown:<id>`, where `<id>` is
     * the value's ID, or as `anthropic:unknown` if it has no ID. You can filter on these labels.
     * Null unless a tag is in `group_by[]`.
     */
    class Tags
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

            /** Returns a mutable builder for constructing an instance of [Tags]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Tags]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(tags: Tags) = apply {
                additionalProperties = tags.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Tags].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Tags = Tags(additionalProperties.toImmutable())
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
        fun validate(): Tags = apply {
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

            return other is Tags && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Tags{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaAnalyticsCostGroup &&
            actor == other.actor &&
            actorType == other.actorType &&
            agentId == other.agentId &&
            apiKeyId == other.apiKeyId &&
            claudeProjectId == other.claudeProjectId &&
            claudeTagCategory == other.claudeTagCategory &&
            claudeTagUserId == other.claudeTagUserId &&
            contextWindow == other.contextWindow &&
            costType == other.costType &&
            deploymentId == other.deploymentId &&
            environmentId == other.environmentId &&
            inferenceGeo == other.inferenceGeo &&
            model == other.model &&
            organizationId == other.organizationId &&
            product == other.product &&
            rbacGroupId == other.rbacGroupId &&
            serviceTier == other.serviceTier &&
            sessionId == other.sessionId &&
            slackChannelId == other.slackChannelId &&
            speed == other.speed &&
            tags == other.tags &&
            tokenType == other.tokenType &&
            userProfileId == other.userProfileId &&
            workspaceId == other.workspaceId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            actor,
            actorType,
            agentId,
            apiKeyId,
            claudeProjectId,
            claudeTagCategory,
            claudeTagUserId,
            contextWindow,
            costType,
            deploymentId,
            environmentId,
            inferenceGeo,
            model,
            organizationId,
            product,
            rbacGroupId,
            serviceTier,
            sessionId,
            slackChannelId,
            speed,
            tags,
            tokenType,
            userProfileId,
            workspaceId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaAnalyticsCostGroup{actor=$actor, actorType=$actorType, agentId=$agentId, apiKeyId=$apiKeyId, claudeProjectId=$claudeProjectId, claudeTagCategory=$claudeTagCategory, claudeTagUserId=$claudeTagUserId, contextWindow=$contextWindow, costType=$costType, deploymentId=$deploymentId, environmentId=$environmentId, inferenceGeo=$inferenceGeo, model=$model, organizationId=$organizationId, product=$product, rbacGroupId=$rbacGroupId, serviceTier=$serviceTier, sessionId=$sessionId, slackChannelId=$slackChannelId, speed=$speed, tags=$tags, tokenType=$tokenType, userProfileId=$userProfileId, workspaceId=$workspaceId, additionalProperties=$additionalProperties}"
}

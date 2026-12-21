package com.anthropic.models.beta.organization.claudetag.bundles.credentials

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

/** How a credential authenticates. A response can have a type that is not listed here. */
@JsonDeserialize(using = BetaClaudeTagBundleCredentialAuth.Deserializer::class)
@JsonSerialize(using = BetaClaudeTagBundleCredentialAuth.Serializer::class)
class BetaClaudeTagBundleCredentialAuth
private constructor(
    private val bearer: BetaClaudeTagBundleCredentialBearerAuth? = null,
    private val basic: BetaClaudeTagBundleCredentialBasicAuth? = null,
    private val anthropicOidc: BetaClaudeTagBundleCredentialAnthropicOidcAuth? = null,
    private val awsSigV4: BetaClaudeTagBundleCredentialAwsSigV4Auth? = null,
    private val bodyParam: BetaClaudeTagBundleCredentialBodyParamAuth? = null,
    private val gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth? = null,
    private val mcpOAuth: BetaClaudeTagBundleCredentialMcpOAuthAuth? = null,
    private val oauth2AuthorizationCode: BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth? =
        null,
    private val oauth2ClientCredentials: BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth? =
        null,
    private val oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth? = null,
    private val gcpIap: BetaClaudeTagBundleCredentialGcpIapAuth? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            bearer != null -> Type.BEARER
            basic != null -> Type.BASIC
            anthropicOidc != null -> Type.ANTHROPIC_OIDC
            awsSigV4 != null -> Type.AWS_SIGV4
            bodyParam != null -> Type.BODY_PARAM
            gcpServiceAccountKey != null -> Type.GCP_SERVICE_ACCOUNT_KEY
            mcpOAuth != null -> Type.MCP_OAUTH
            oauth2AuthorizationCode != null -> Type.OAUTH2_AUTHORIZATION_CODE
            oauth2ClientCredentials != null -> Type.OAUTH2_CLIENT_CREDENTIALS
            oauth2JwtBearer != null -> Type.OAUTH2_JWT_BEARER
            gcpIap != null -> Type.GCP_IAP
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun scope(): Optional<String> =
        when {
            bearer != null -> Optional.empty()
            basic != null -> Optional.empty()
            anthropicOidc != null -> Optional.empty()
            awsSigV4 != null -> Optional.empty()
            bodyParam != null -> Optional.empty()
            gcpServiceAccountKey != null -> Optional.of(gcpServiceAccountKey.scope())
            mcpOAuth != null -> Optional.empty()
            oauth2AuthorizationCode != null -> Optional.empty()
            oauth2ClientCredentials != null -> Optional.empty()
            oauth2JwtBearer != null -> oauth2JwtBearer.scope()
            gcpIap != null -> Optional.empty()
            else -> _json.getProperty<String>("scope").asKnown()
        }

    fun subject(): Optional<String> =
        when {
            bearer != null -> Optional.empty()
            basic != null -> Optional.empty()
            anthropicOidc != null -> Optional.empty()
            awsSigV4 != null -> Optional.empty()
            bodyParam != null -> Optional.empty()
            gcpServiceAccountKey != null -> gcpServiceAccountKey.subject()
            mcpOAuth != null -> Optional.empty()
            oauth2AuthorizationCode != null -> Optional.empty()
            oauth2ClientCredentials != null -> Optional.empty()
            oauth2JwtBearer != null -> oauth2JwtBearer.subject()
            gcpIap != null -> Optional.empty()
            else -> _json.getProperty<String>("subject").asKnown()
        }

    /** The credential sends fixed headers. */
    fun bearer(): Optional<BetaClaudeTagBundleCredentialBearerAuth> = Optional.ofNullable(bearer)

    /**
     * The credential sends a username and password by HTTP Basic authentication. Neither is
     * returned.
     */
    fun basic(): Optional<BetaClaudeTagBundleCredentialBasicAuth> = Optional.ofNullable(basic)

    /** A credential of the type `anthropic_oidc`, which is managed in claude.ai. */
    fun anthropicOidc(): Optional<BetaClaudeTagBundleCredentialAnthropicOidcAuth> =
        Optional.ofNullable(anthropicOidc)

    /** A credential of the type `aws_sigv4`, which is managed in claude.ai. */
    fun awsSigV4(): Optional<BetaClaudeTagBundleCredentialAwsSigV4Auth> =
        Optional.ofNullable(awsSigV4)

    /** A credential of the type `body_param`, which is managed in claude.ai. */
    fun bodyParam(): Optional<BetaClaudeTagBundleCredentialBodyParamAuth> =
        Optional.ofNullable(bodyParam)

    /** An access token that Claude Tag gets with a Google Cloud service-account key. */
    fun gcpServiceAccountKey(): Optional<BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth> =
        Optional.ofNullable(gcpServiceAccountKey)

    /** A credential of the type `mcp_oauth`, which is managed in claude.ai. */
    fun mcpOAuth(): Optional<BetaClaudeTagBundleCredentialMcpOAuthAuth> =
        Optional.ofNullable(mcpOAuth)

    /** A credential of the type `oauth2_authorization_code`, which is managed in claude.ai. */
    fun oauth2AuthorizationCode():
        Optional<BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth> =
        Optional.ofNullable(oauth2AuthorizationCode)

    /** A credential of the type `oauth2_client_credentials`, which is managed in claude.ai. */
    fun oauth2ClientCredentials():
        Optional<BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth> =
        Optional.ofNullable(oauth2ClientCredentials)

    /** An access token that Claude Tag gets with a signed JWT (RFC 7523). */
    fun oauth2JwtBearer(): Optional<BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth> =
        Optional.ofNullable(oauth2JwtBearer)

    /** A credential of the type `gcp_iap`, which is managed in claude.ai. */
    fun gcpIap(): Optional<BetaClaudeTagBundleCredentialGcpIapAuth> = Optional.ofNullable(gcpIap)

    fun isBearer(): Boolean = bearer != null

    fun isBasic(): Boolean = basic != null

    fun isAnthropicOidc(): Boolean = anthropicOidc != null

    fun isAwsSigV4(): Boolean = awsSigV4 != null

    fun isBodyParam(): Boolean = bodyParam != null

    fun isGcpServiceAccountKey(): Boolean = gcpServiceAccountKey != null

    fun isMcpOAuth(): Boolean = mcpOAuth != null

    fun isOAuth2AuthorizationCode(): Boolean = oauth2AuthorizationCode != null

    fun isOAuth2ClientCredentials(): Boolean = oauth2ClientCredentials != null

    fun isOAuth2JwtBearer(): Boolean = oauth2JwtBearer != null

    fun isGcpIap(): Boolean = gcpIap != null

    /** The credential sends fixed headers. */
    fun asBearer(): BetaClaudeTagBundleCredentialBearerAuth = bearer.getOrThrow("bearer")

    /**
     * The credential sends a username and password by HTTP Basic authentication. Neither is
     * returned.
     */
    fun asBasic(): BetaClaudeTagBundleCredentialBasicAuth = basic.getOrThrow("basic")

    /** A credential of the type `anthropic_oidc`, which is managed in claude.ai. */
    fun asAnthropicOidc(): BetaClaudeTagBundleCredentialAnthropicOidcAuth =
        anthropicOidc.getOrThrow("anthropicOidc")

    /** A credential of the type `aws_sigv4`, which is managed in claude.ai. */
    fun asAwsSigV4(): BetaClaudeTagBundleCredentialAwsSigV4Auth = awsSigV4.getOrThrow("awsSigV4")

    /** A credential of the type `body_param`, which is managed in claude.ai. */
    fun asBodyParam(): BetaClaudeTagBundleCredentialBodyParamAuth =
        bodyParam.getOrThrow("bodyParam")

    /** An access token that Claude Tag gets with a Google Cloud service-account key. */
    fun asGcpServiceAccountKey(): BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth =
        gcpServiceAccountKey.getOrThrow("gcpServiceAccountKey")

    /** A credential of the type `mcp_oauth`, which is managed in claude.ai. */
    fun asMcpOAuth(): BetaClaudeTagBundleCredentialMcpOAuthAuth = mcpOAuth.getOrThrow("mcpOAuth")

    /** A credential of the type `oauth2_authorization_code`, which is managed in claude.ai. */
    fun asOAuth2AuthorizationCode(): BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth =
        oauth2AuthorizationCode.getOrThrow("oauth2AuthorizationCode")

    /** A credential of the type `oauth2_client_credentials`, which is managed in claude.ai. */
    fun asOAuth2ClientCredentials(): BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth =
        oauth2ClientCredentials.getOrThrow("oauth2ClientCredentials")

    /** An access token that Claude Tag gets with a signed JWT (RFC 7523). */
    fun asOAuth2JwtBearer(): BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth =
        oauth2JwtBearer.getOrThrow("oauth2JwtBearer")

    /** A credential of the type `gcp_iap`, which is managed in claude.ai. */
    fun asGcpIap(): BetaClaudeTagBundleCredentialGcpIapAuth = gcpIap.getOrThrow("gcpIap")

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
     * Optional<String> result = betaClaudeTagBundleCredentialAuth.accept(new BetaClaudeTagBundleCredentialAuth.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitBearer(BetaClaudeTagBundleCredentialBearerAuth bearer) {
     *         return Optional.of(bearer.toString());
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
            bearer != null -> visitor.visitBearer(bearer)
            basic != null -> visitor.visitBasic(basic)
            anthropicOidc != null -> visitor.visitAnthropicOidc(anthropicOidc)
            awsSigV4 != null -> visitor.visitAwsSigV4(awsSigV4)
            bodyParam != null -> visitor.visitBodyParam(bodyParam)
            gcpServiceAccountKey != null -> visitor.visitGcpServiceAccountKey(gcpServiceAccountKey)
            mcpOAuth != null -> visitor.visitMcpOAuth(mcpOAuth)
            oauth2AuthorizationCode != null ->
                visitor.visitOAuth2AuthorizationCode(oauth2AuthorizationCode)
            oauth2ClientCredentials != null ->
                visitor.visitOAuth2ClientCredentials(oauth2ClientCredentials)
            oauth2JwtBearer != null -> visitor.visitOAuth2JwtBearer(oauth2JwtBearer)
            gcpIap != null -> visitor.visitGcpIap(gcpIap)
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
    fun validate(): BetaClaudeTagBundleCredentialAuth = apply {
        if (validated) {
            return@apply
        }

        when {
            bearer != null -> bearer.validate()
            basic != null -> basic.validate()
            anthropicOidc != null -> anthropicOidc.validate()
            awsSigV4 != null -> awsSigV4.validate()
            bodyParam != null -> bodyParam.validate()
            gcpServiceAccountKey != null -> gcpServiceAccountKey.validate()
            mcpOAuth != null -> mcpOAuth.validate()
            oauth2AuthorizationCode != null -> oauth2AuthorizationCode.validate()
            oauth2ClientCredentials != null -> oauth2ClientCredentials.validate()
            oauth2JwtBearer != null -> oauth2JwtBearer.validate()
            gcpIap != null -> gcpIap.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaClaudeTagBundleCredentialAuth: $_json"
                )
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
            bearer != null -> bearer.validity()
            basic != null -> basic.validity()
            anthropicOidc != null -> anthropicOidc.validity()
            awsSigV4 != null -> awsSigV4.validity()
            bodyParam != null -> bodyParam.validity()
            gcpServiceAccountKey != null -> gcpServiceAccountKey.validity()
            mcpOAuth != null -> mcpOAuth.validity()
            oauth2AuthorizationCode != null -> oauth2AuthorizationCode.validity()
            oauth2ClientCredentials != null -> oauth2ClientCredentials.validity()
            oauth2JwtBearer != null -> oauth2JwtBearer.validity()
            gcpIap != null -> gcpIap.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaClaudeTagBundleCredentialAuth &&
            bearer == other.bearer &&
            basic == other.basic &&
            anthropicOidc == other.anthropicOidc &&
            awsSigV4 == other.awsSigV4 &&
            bodyParam == other.bodyParam &&
            gcpServiceAccountKey == other.gcpServiceAccountKey &&
            mcpOAuth == other.mcpOAuth &&
            oauth2AuthorizationCode == other.oauth2AuthorizationCode &&
            oauth2ClientCredentials == other.oauth2ClientCredentials &&
            oauth2JwtBearer == other.oauth2JwtBearer &&
            gcpIap == other.gcpIap
    }

    override fun hashCode(): Int =
        Objects.hash(
            bearer,
            basic,
            anthropicOidc,
            awsSigV4,
            bodyParam,
            gcpServiceAccountKey,
            mcpOAuth,
            oauth2AuthorizationCode,
            oauth2ClientCredentials,
            oauth2JwtBearer,
            gcpIap,
        )

    override fun toString(): String =
        when {
            bearer != null -> "BetaClaudeTagBundleCredentialAuth{bearer=$bearer}"
            basic != null -> "BetaClaudeTagBundleCredentialAuth{basic=$basic}"
            anthropicOidc != null ->
                "BetaClaudeTagBundleCredentialAuth{anthropicOidc=$anthropicOidc}"
            awsSigV4 != null -> "BetaClaudeTagBundleCredentialAuth{awsSigV4=$awsSigV4}"
            bodyParam != null -> "BetaClaudeTagBundleCredentialAuth{bodyParam=$bodyParam}"
            gcpServiceAccountKey != null ->
                "BetaClaudeTagBundleCredentialAuth{gcpServiceAccountKey=$gcpServiceAccountKey}"
            mcpOAuth != null -> "BetaClaudeTagBundleCredentialAuth{mcpOAuth=$mcpOAuth}"
            oauth2AuthorizationCode != null ->
                "BetaClaudeTagBundleCredentialAuth{oauth2AuthorizationCode=$oauth2AuthorizationCode}"
            oauth2ClientCredentials != null ->
                "BetaClaudeTagBundleCredentialAuth{oauth2ClientCredentials=$oauth2ClientCredentials}"
            oauth2JwtBearer != null ->
                "BetaClaudeTagBundleCredentialAuth{oauth2JwtBearer=$oauth2JwtBearer}"
            gcpIap != null -> "BetaClaudeTagBundleCredentialAuth{gcpIap=$gcpIap}"
            _json != null -> "BetaClaudeTagBundleCredentialAuth{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid BetaClaudeTagBundleCredentialAuth")
        }

    companion object {

        /** The credential sends fixed headers. */
        @JvmStatic
        fun ofBearer(bearer: BetaClaudeTagBundleCredentialBearerAuth) =
            BetaClaudeTagBundleCredentialAuth(bearer = bearer)

        /**
         * Returns an immutable instance of [BetaClaudeTagBundleCredentialAuth] whose [ofBearer]
         * variant is built from the given required [headers].
         */
        @JvmStatic
        fun ofBearer(headers: List<BetaClaudeTagBundleCredentialHeader>) =
            ofBearer(BetaClaudeTagBundleCredentialBearerAuth.of(headers))

        /**
         * The credential sends a username and password by HTTP Basic authentication. Neither is
         * returned.
         */
        @JvmStatic
        fun ofBasic(basic: BetaClaudeTagBundleCredentialBasicAuth) =
            BetaClaudeTagBundleCredentialAuth(basic = basic)

        /** A credential of the type `anthropic_oidc`, which is managed in claude.ai. */
        @JvmStatic
        fun ofAnthropicOidc(anthropicOidc: BetaClaudeTagBundleCredentialAnthropicOidcAuth) =
            BetaClaudeTagBundleCredentialAuth(anthropicOidc = anthropicOidc)

        /** A credential of the type `aws_sigv4`, which is managed in claude.ai. */
        @JvmStatic
        fun ofAwsSigV4(awsSigV4: BetaClaudeTagBundleCredentialAwsSigV4Auth) =
            BetaClaudeTagBundleCredentialAuth(awsSigV4 = awsSigV4)

        /** A credential of the type `body_param`, which is managed in claude.ai. */
        @JvmStatic
        fun ofBodyParam(bodyParam: BetaClaudeTagBundleCredentialBodyParamAuth) =
            BetaClaudeTagBundleCredentialAuth(bodyParam = bodyParam)

        /** An access token that Claude Tag gets with a Google Cloud service-account key. */
        @JvmStatic
        fun ofGcpServiceAccountKey(
            gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth
        ) = BetaClaudeTagBundleCredentialAuth(gcpServiceAccountKey = gcpServiceAccountKey)

        /** A credential of the type `mcp_oauth`, which is managed in claude.ai. */
        @JvmStatic
        fun ofMcpOAuth(mcpOAuth: BetaClaudeTagBundleCredentialMcpOAuthAuth) =
            BetaClaudeTagBundleCredentialAuth(mcpOAuth = mcpOAuth)

        /** A credential of the type `oauth2_authorization_code`, which is managed in claude.ai. */
        @JvmStatic
        fun ofOAuth2AuthorizationCode(
            oauth2AuthorizationCode: BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth
        ) = BetaClaudeTagBundleCredentialAuth(oauth2AuthorizationCode = oauth2AuthorizationCode)

        /** A credential of the type `oauth2_client_credentials`, which is managed in claude.ai. */
        @JvmStatic
        fun ofOAuth2ClientCredentials(
            oauth2ClientCredentials: BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth
        ) = BetaClaudeTagBundleCredentialAuth(oauth2ClientCredentials = oauth2ClientCredentials)

        /** An access token that Claude Tag gets with a signed JWT (RFC 7523). */
        @JvmStatic
        fun ofOAuth2JwtBearer(oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth) =
            BetaClaudeTagBundleCredentialAuth(oauth2JwtBearer = oauth2JwtBearer)

        /** A credential of the type `gcp_iap`, which is managed in claude.ai. */
        @JvmStatic
        fun ofGcpIap(gcpIap: BetaClaudeTagBundleCredentialGcpIapAuth) =
            BetaClaudeTagBundleCredentialAuth(gcpIap = gcpIap)
    }

    /**
     * An interface that defines how to map each variant of [BetaClaudeTagBundleCredentialAuth] to a
     * value of type [T].
     */
    interface Visitor<out T> {

        /** The credential sends fixed headers. */
        fun visitBearer(bearer: BetaClaudeTagBundleCredentialBearerAuth): T

        /**
         * The credential sends a username and password by HTTP Basic authentication. Neither is
         * returned.
         */
        fun visitBasic(basic: BetaClaudeTagBundleCredentialBasicAuth): T

        /** A credential of the type `anthropic_oidc`, which is managed in claude.ai. */
        fun visitAnthropicOidc(anthropicOidc: BetaClaudeTagBundleCredentialAnthropicOidcAuth): T

        /** A credential of the type `aws_sigv4`, which is managed in claude.ai. */
        fun visitAwsSigV4(awsSigV4: BetaClaudeTagBundleCredentialAwsSigV4Auth): T

        /** A credential of the type `body_param`, which is managed in claude.ai. */
        fun visitBodyParam(bodyParam: BetaClaudeTagBundleCredentialBodyParamAuth): T

        /** An access token that Claude Tag gets with a Google Cloud service-account key. */
        fun visitGcpServiceAccountKey(
            gcpServiceAccountKey: BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth
        ): T

        /** A credential of the type `mcp_oauth`, which is managed in claude.ai. */
        fun visitMcpOAuth(mcpOAuth: BetaClaudeTagBundleCredentialMcpOAuthAuth): T

        /** A credential of the type `oauth2_authorization_code`, which is managed in claude.ai. */
        fun visitOAuth2AuthorizationCode(
            oauth2AuthorizationCode: BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth
        ): T

        /** A credential of the type `oauth2_client_credentials`, which is managed in claude.ai. */
        fun visitOAuth2ClientCredentials(
            oauth2ClientCredentials: BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth
        ): T

        /** An access token that Claude Tag gets with a signed JWT (RFC 7523). */
        fun visitOAuth2JwtBearer(
            oauth2JwtBearer: BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth
        ): T

        /** A credential of the type `gcp_iap`, which is managed in claude.ai. */
        fun visitGcpIap(gcpIap: BetaClaudeTagBundleCredentialGcpIapAuth): T

        /**
         * Maps an unknown variant of [BetaClaudeTagBundleCredentialAuth] to a value of type [T].
         *
         * An instance of [BetaClaudeTagBundleCredentialAuth] can contain an unknown variant if it
         * was deserialized from data that doesn't match any known variant. For example, if the SDK
         * is on an older version than the API, then the API may respond with new variants that the
         * SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException("Unknown BetaClaudeTagBundleCredentialAuth: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaClaudeTagBundleCredentialAuth>(
            BetaClaudeTagBundleCredentialAuth::class
        ) {

        override fun ObjectCodec.deserialize(node: JsonNode): BetaClaudeTagBundleCredentialAuth {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "bearer" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialBearerAuth>(),
                        )
                        ?.let { BetaClaudeTagBundleCredentialAuth(bearer = it, _json = json) }
                        ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "basic" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialBasicAuth>(),
                        )
                        ?.let { BetaClaudeTagBundleCredentialAuth(basic = it, _json = json) }
                        ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "anthropic_oidc" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialAnthropicOidcAuth>(),
                        )
                        ?.let {
                            BetaClaudeTagBundleCredentialAuth(anthropicOidc = it, _json = json)
                        } ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "aws_sigv4" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialAwsSigV4Auth>(),
                        )
                        ?.let { BetaClaudeTagBundleCredentialAuth(awsSigV4 = it, _json = json) }
                        ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "body_param" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialBodyParamAuth>(),
                        )
                        ?.let { BetaClaudeTagBundleCredentialAuth(bodyParam = it, _json = json) }
                        ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "gcp_service_account_key" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth>(),
                        )
                        ?.let {
                            BetaClaudeTagBundleCredentialAuth(
                                gcpServiceAccountKey = it,
                                _json = json,
                            )
                        } ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "mcp_oauth" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialMcpOAuthAuth>(),
                        )
                        ?.let { BetaClaudeTagBundleCredentialAuth(mcpOAuth = it, _json = json) }
                        ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "oauth2_authorization_code" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<
                                BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth
                            >(),
                        )
                        ?.let {
                            BetaClaudeTagBundleCredentialAuth(
                                oauth2AuthorizationCode = it,
                                _json = json,
                            )
                        } ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "oauth2_client_credentials" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<
                                BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth
                            >(),
                        )
                        ?.let {
                            BetaClaudeTagBundleCredentialAuth(
                                oauth2ClientCredentials = it,
                                _json = json,
                            )
                        } ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "oauth2_jwt_bearer" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth>(),
                        )
                        ?.let {
                            BetaClaudeTagBundleCredentialAuth(oauth2JwtBearer = it, _json = json)
                        } ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
                "gcp_iap" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaClaudeTagBundleCredentialGcpIapAuth>(),
                        )
                        ?.let { BetaClaudeTagBundleCredentialAuth(gcpIap = it, _json = json) }
                        ?: BetaClaudeTagBundleCredentialAuth(_json = json)
                }
            }

            return BetaClaudeTagBundleCredentialAuth(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaClaudeTagBundleCredentialAuth>(
            BetaClaudeTagBundleCredentialAuth::class
        ) {

        override fun serialize(
            value: BetaClaudeTagBundleCredentialAuth,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.bearer != null -> generator.writeObject(value.bearer)
                value.basic != null -> generator.writeObject(value.basic)
                value.anthropicOidc != null -> generator.writeObject(value.anthropicOidc)
                value.awsSigV4 != null -> generator.writeObject(value.awsSigV4)
                value.bodyParam != null -> generator.writeObject(value.bodyParam)
                value.gcpServiceAccountKey != null ->
                    generator.writeObject(value.gcpServiceAccountKey)
                value.mcpOAuth != null -> generator.writeObject(value.mcpOAuth)
                value.oauth2AuthorizationCode != null ->
                    generator.writeObject(value.oauth2AuthorizationCode)
                value.oauth2ClientCredentials != null ->
                    generator.writeObject(value.oauth2ClientCredentials)
                value.oauth2JwtBearer != null -> generator.writeObject(value.oauth2JwtBearer)
                value.gcpIap != null -> generator.writeObject(value.gcpIap)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid BetaClaudeTagBundleCredentialAuth")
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

            @JvmField val BEARER = Type(JsonField.of("bearer"))

            @JvmField val BASIC = Type(JsonField.of("basic"))

            @JvmField val ANTHROPIC_OIDC = Type(JsonField.of("anthropic_oidc"))

            @JvmField val AWS_SIGV4 = Type(JsonField.of("aws_sigv4"))

            @JvmField val BODY_PARAM = Type(JsonField.of("body_param"))

            @JvmField val GCP_SERVICE_ACCOUNT_KEY = Type(JsonField.of("gcp_service_account_key"))

            @JvmField val MCP_OAUTH = Type(JsonField.of("mcp_oauth"))

            @JvmField
            val OAUTH2_AUTHORIZATION_CODE = Type(JsonField.of("oauth2_authorization_code"))

            @JvmField
            val OAUTH2_CLIENT_CREDENTIALS = Type(JsonField.of("oauth2_client_credentials"))

            @JvmField val OAUTH2_JWT_BEARER = Type(JsonField.of("oauth2_jwt_bearer"))

            @JvmField val GCP_IAP = Type(JsonField.of("gcp_iap"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "bearer" -> BEARER
                    "basic" -> BASIC
                    "anthropic_oidc" -> ANTHROPIC_OIDC
                    "aws_sigv4" -> AWS_SIGV4
                    "body_param" -> BODY_PARAM
                    "gcp_service_account_key" -> GCP_SERVICE_ACCOUNT_KEY
                    "mcp_oauth" -> MCP_OAUTH
                    "oauth2_authorization_code" -> OAUTH2_AUTHORIZATION_CODE
                    "oauth2_client_credentials" -> OAUTH2_CLIENT_CREDENTIALS
                    "oauth2_jwt_bearer" -> OAUTH2_JWT_BEARER
                    "gcp_iap" -> GCP_IAP
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            BEARER,
            BASIC,
            ANTHROPIC_OIDC,
            AWS_SIGV4,
            BODY_PARAM,
            GCP_SERVICE_ACCOUNT_KEY,
            MCP_OAUTH,
            OAUTH2_AUTHORIZATION_CODE,
            OAUTH2_CLIENT_CREDENTIALS,
            OAUTH2_JWT_BEARER,
            GCP_IAP,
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
            BEARER,
            BASIC,
            ANTHROPIC_OIDC,
            AWS_SIGV4,
            BODY_PARAM,
            GCP_SERVICE_ACCOUNT_KEY,
            MCP_OAUTH,
            OAUTH2_AUTHORIZATION_CODE,
            OAUTH2_CLIENT_CREDENTIALS,
            OAUTH2_JWT_BEARER,
            GCP_IAP,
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
                BEARER -> Value.BEARER
                BASIC -> Value.BASIC
                ANTHROPIC_OIDC -> Value.ANTHROPIC_OIDC
                AWS_SIGV4 -> Value.AWS_SIGV4
                BODY_PARAM -> Value.BODY_PARAM
                GCP_SERVICE_ACCOUNT_KEY -> Value.GCP_SERVICE_ACCOUNT_KEY
                MCP_OAUTH -> Value.MCP_OAUTH
                OAUTH2_AUTHORIZATION_CODE -> Value.OAUTH2_AUTHORIZATION_CODE
                OAUTH2_CLIENT_CREDENTIALS -> Value.OAUTH2_CLIENT_CREDENTIALS
                OAUTH2_JWT_BEARER -> Value.OAUTH2_JWT_BEARER
                GCP_IAP -> Value.GCP_IAP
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
                BEARER -> Known.BEARER
                BASIC -> Known.BASIC
                ANTHROPIC_OIDC -> Known.ANTHROPIC_OIDC
                AWS_SIGV4 -> Known.AWS_SIGV4
                BODY_PARAM -> Known.BODY_PARAM
                GCP_SERVICE_ACCOUNT_KEY -> Known.GCP_SERVICE_ACCOUNT_KEY
                MCP_OAUTH -> Known.MCP_OAUTH
                OAUTH2_AUTHORIZATION_CODE -> Known.OAUTH2_AUTHORIZATION_CODE
                OAUTH2_CLIENT_CREDENTIALS -> Known.OAUTH2_CLIENT_CREDENTIALS
                OAUTH2_JWT_BEARER -> Known.OAUTH2_JWT_BEARER
                GCP_IAP -> Known.GCP_IAP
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

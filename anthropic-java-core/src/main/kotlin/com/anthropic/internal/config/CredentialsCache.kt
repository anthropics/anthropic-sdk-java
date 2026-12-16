package com.anthropic.internal.config

import com.anthropic.core.JsonValue
import com.anthropic.core.auth.AccessToken
import com.anthropic.errors.AnthropicException
import com.anthropic.errors.AnthropicIoException
import com.anthropic.internal.securefs.SecureFsException
import com.anthropic.internal.securefs.SecureFsException.Code
import com.anthropic.internal.securefs.TrustedPath
import com.anthropic.internal.securefs.readSecretFile
import com.anthropic.internal.securefs.writeSecretFile
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.databind.json.JsonMapper
import java.nio.file.Path
import java.time.Instant
import java.util.Collections

internal data class CachedTokenData(
    @get:JsonProperty("type") val type: String? = null,
    @get:JsonProperty("access_token") val accessToken: String? = null,
    @get:JsonProperty("expires_at") val expiresAt: Long? = null,
    @get:JsonProperty("refresh_token") val refreshToken: String? = null,
    private val additionalProperties: MutableMap<String, JsonValue> = mutableMapOf(),
) {

    @JsonCreator
    private constructor(
        @JsonProperty("type") type: String?,
        @JsonProperty("access_token") accessToken: String?,
        @JsonProperty("expires_at") expiresAt: Long?,
        @JsonProperty("refresh_token") refreshToken: String?,
    ) : this(type, accessToken, expiresAt, refreshToken, mutableMapOf())

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)
}

internal open class CredentialsCache(path: Path, private val mapper: JsonMapper) {
    private val path = TrustedPath.trust(path.toString())

    /**
     * The full credential record, even if it is expired or has no `refresh_token`. Null if the file
     * is absent, unreadable, or malformed JSON. Throws if another user can access the file.
     */
    internal fun readRecord(): CachedTokenData? =
        try {
            readSecretFile(path)?.let { mapper.readValue(it, CachedTokenData::class.java) }
        } catch (e: SecureFsException) {
            if (e.code == Code.INSECURE_PERMISSIONS) {
                throw AnthropicException(
                    "Failed to read credentials file: ${e.message.orEmpty()}",
                    e,
                )
            }
            null
        } catch (e: Exception) {
            null
        }

    /** Atomically write the full credential record, readable by its owner only. */
    internal open fun writeRecord(record: CachedTokenData) {
        val json = mapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(record)
        try {
            writeSecretFile(path, json)
        } catch (e: SecureFsException) {
            throw AnthropicIoException(
                "Failed to write credentials file: ${e.message.orEmpty()}",
                e,
            )
        }
    }

    fun read(): AccessToken? {
        val record = readRecord() ?: return null
        val token = record.accessToken ?: return null
        val expiry = record.expiresAt?.let { Instant.ofEpochSecond(it) }
        return AccessToken(token, expiry)
    }
}

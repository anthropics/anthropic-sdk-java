package com.anthropic.config

import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicIoException
import com.anthropic.internal.config.CachedTokenData
import com.anthropic.internal.config.CredentialsCache
import com.anthropic.internal.securefs.SecureFsException
import com.anthropic.internal.securefs.TrustedPath
import com.anthropic.internal.securefs.writeSecretFile
import java.nio.file.Files
import java.nio.file.Path
import java.time.Instant
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir

internal class CredentialsCacheTest {

    @Test
    fun readCachedToken(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("test.json")
        val expiresAt = Instant.now().plusSeconds(3600).epochSecond
        credFile.writeSecret(
            """
        {
            "type": "access_token",
            "access_token": "cached-token",
            "expires_at": $expiresAt
        }
        """
                .trimIndent()
        )

        val cache = CredentialsCache(credFile, jsonMapper())
        val token = cache.read()

        assertThat(token).isNotNull
        assertThat(token!!.token).isEqualTo("cached-token")
        assertThat(token.expiresAt).isNotNull
    }

    @Test
    fun readReturnsNullWhenFileMissing(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("nonexistent.json")

        val cache = CredentialsCache(credFile, jsonMapper())
        val token = cache.read()

        assertThat(token).isNull()
    }

    @Test
    fun writeCreatesFile(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("new.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        val expiresAt = Instant.now().plusSeconds(3600).epochSecond

        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "new-token",
                expiresAt = expiresAt,
                refreshToken = null,
            )
        )

        assertThat(Files.exists(credFile)).isTrue()
        val content = credFile.toFile().readText()
        assertThat(content).contains("new-token")
        assertThat(content).contains("access_token")
    }

    @Test
    fun readReturnsExpiredToken(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("expired.json")
        val expiresAt = Instant.now().minusSeconds(60).epochSecond
        credFile.writeSecret(
            """
            {
                "type": "access_token",
                "access_token": "expired-token",
                "expires_at": $expiresAt
            }
            """
                .trimIndent()
        )

        val cache = CredentialsCache(credFile, jsonMapper())
        val token = cache.read()

        assertThat(token).isNotNull
        assertThat(token!!.token).isEqualTo("expired-token")
        assertThat(token.isExpired()).isTrue()
    }

    @Test
    fun readRecordReturnsFullRecord(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("full.json")
        val expiresAt = Instant.now().plusSeconds(3600).epochSecond
        credFile.writeSecret(
            """
            {
                "type": "access_token",
                "access_token": "at",
                "expires_at": $expiresAt,
                "refresh_token": "rt"
            }
            """
                .trimIndent()
        )

        val cache = CredentialsCache(credFile, jsonMapper())
        val record = cache.readRecord()

        assertThat(record).isNotNull
        assertThat(record!!.accessToken).isEqualTo("at")
        assertThat(record.refreshToken).isEqualTo("rt")
        assertThat(record.expiresAt).isEqualTo(expiresAt)
    }

    @Test
    fun readRecordReturnsNullWhenMissing(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("nope.json")

        val cache = CredentialsCache(credFile, jsonMapper())

        assertThat(cache.readRecord()).isNull()
    }

    @Test
    fun readRecordReturnsNullOnMalformedJson(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("bad.json")
        credFile.writeSecret("{not json")

        val cache = CredentialsCache(credFile, jsonMapper())

        assertThat(cache.readRecord()).isNull()
    }

    @Test
    fun writeRecordPersistsAllFields(@TempDir tempDir: Path) {
        val credFile = tempDir.resolve("wr.json")
        val cache = CredentialsCache(credFile, jsonMapper())
        val expiresAt = Instant.now().plusSeconds(3600).epochSecond

        cache.writeRecord(
            CachedTokenData(
                type = "access_token",
                accessToken = "at-new",
                expiresAt = expiresAt,
                refreshToken = "rt-new",
            )
        )

        val roundTrip = cache.readRecord()
        assertThat(roundTrip).isNotNull
        assertThat(roundTrip!!.type).isEqualTo("access_token")
        assertThat(roundTrip.accessToken).isEqualTo("at-new")
        assertThat(roundTrip.expiresAt).isEqualTo(expiresAt)
        assertThat(roundTrip.refreshToken).isEqualTo("rt-new")
    }

    @Test
    fun writeRecordThrowsWhenFileCannotBeWritten(@TempDir tempDir: Path) {
        val cache = CredentialsCache(Files.createDirectory(tempDir.resolve("dir")), jsonMapper())

        assertThatThrownBy { cache.writeRecord(CachedTokenData(accessToken = "at")) }
            .isInstanceOf(AnthropicIoException::class.java)
            .hasCauseInstanceOf(SecureFsException::class.java)
    }
}

internal fun Path.writeSecret(text: String) =
    writeSecretFile(TrustedPath.trust(toString()), text.toByteArray())

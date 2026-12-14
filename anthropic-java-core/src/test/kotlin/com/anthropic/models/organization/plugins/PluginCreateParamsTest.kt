package com.anthropic.models.organization.plugins

import com.anthropic.core.MultipartField
import java.io.InputStream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginCreateParamsTest {

    @Test
    fun create() {
        PluginCreateParams.builder()
            .addFile(MultipartField.of("Example data".byteInputStream()))
            .marketplaceId("marketplace_id")
            .releaseNotes("release_notes")
            .build()
    }

    @Test
    fun body() {
        val params =
            PluginCreateParams.builder()
                .addFile(MultipartField.of("Example data".byteInputStream()))
                .marketplaceId("marketplace_id")
                .releaseNotes("release_notes")
                .build()

        val body = params._body()

        assertThat(body.filterValues { !it.value.isNull() })
            .usingRecursiveComparison()
            // TODO(AssertJ): Replace this and the `mapValues` below with:
            // https://github.com/assertj/assertj/issues/3165
            .withEqualsForType(
                { a, b -> a.readBytes() contentEquals b.readBytes() },
                InputStream::class.java,
            )
            .isEqualTo(
                mapOf(
                        "files" to
                            MultipartField.of(
                                listOf(MultipartField.of("Example data".byteInputStream()))
                            ),
                        "marketplace_id" to MultipartField.of("marketplace_id"),
                        "release_notes" to MultipartField.of("release_notes"),
                    )
                    .mapValues { (_, field) ->
                        field.map { (it as? ByteArray)?.inputStream() ?: it }
                    }
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            PluginCreateParams.builder()
                .addFile(MultipartField.of("Example data".byteInputStream()))
                .build()

        val body = params._body()

        assertThat(body.filterValues { !it.value.isNull() })
            .usingRecursiveComparison()
            // TODO(AssertJ): Replace this and the `mapValues` below with:
            // https://github.com/assertj/assertj/issues/3165
            .withEqualsForType(
                { a, b -> a.readBytes() contentEquals b.readBytes() },
                InputStream::class.java,
            )
            .isEqualTo(
                mapOf(
                        "files" to
                            MultipartField.of(
                                listOf(MultipartField.of("Example data".byteInputStream()))
                            )
                    )
                    .mapValues { (_, field) ->
                        field.map { (it as? ByteArray)?.inputStream() ?: it }
                    }
            )
    }
}

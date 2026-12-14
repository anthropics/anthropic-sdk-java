package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.MultipartField
import java.io.InputStream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceValidateArchiveParamsTest {

    @Test
    fun create() {
        PluginMarketplaceValidateArchiveParams.builder()
            .archive("Example data".byteInputStream())
            .build()
    }

    @Test
    fun body() {
        val params =
            PluginMarketplaceValidateArchiveParams.builder()
                .archive("Example data".byteInputStream())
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
                mapOf("archive" to MultipartField.of("Example data".byteInputStream())).mapValues {
                    (_, field) ->
                    field.map { (it as? ByteArray)?.inputStream() ?: it }
                }
            )
    }
}

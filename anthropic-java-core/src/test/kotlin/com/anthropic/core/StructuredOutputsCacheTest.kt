package com.anthropic.core

import com.fasterxml.jackson.databind.type.TypeFactory
import java.lang.ref.WeakReference
import java.util.concurrent.Executors
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.Isolated

private class ReloadableOutput(val label: String?)

@Isolated
internal class StructuredOutputsCacheTest {

    @Test
    fun schemaCachesReleaseOutputClassLoader() {
        val loader = loadOutputSchema()
        // Jackson also caches the type. Isolate this test and release that independent reference.
        TypeFactory.defaultInstance().clearCache()

        var attempts = 0
        while (loader.get() != null && attempts++ < 50) {
            System.gc()
            Thread.sleep(100)
        }

        assertThat(loader.get()).isNull()
    }

    private fun loadOutputSchema(): WeakReference<ClassLoader> {
        val output = ReloadableOutput::class.java
        val bytes =
            checkNotNull(output.getResourceAsStream("ReloadableOutput.class")).use {
                it.readBytes()
            }
        val loader =
            object : ClassLoader(output.classLoader) {
                fun loadCopy(): Class<*> = defineClass(output.name, bytes, 0, bytes.size)
            }
        val schema = extractSchema(loader.loadCopy())
        assertThat(schema.path("properties").path("label").path("type").map { it.asText() })
            .containsExactlyInAnyOrder("string", "null")
        return WeakReference(loader)
    }

    @Test
    fun concurrentCallersCanEditTheirOwnSchemas() {
        val executor = Executors.newFixedThreadPool(4)
        try {
            val results =
                List(8) {
                    executor.submit<Boolean> {
                        val schema = extractSchema(ReloadableOutput::class.java)
                        schema.withObject("/properties").remove("label") != null
                    }
                }
            assertThat(results.map { it.get() }).containsOnly(true)
            assertThat(extractSchema(ReloadableOutput::class.java).path("properties").has("label"))
                .isTrue()
        } finally {
            executor.shutdownNow()
        }
    }
}

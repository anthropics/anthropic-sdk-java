package com.anthropic.detekt

import io.gitlab.arturbosch.detekt.rules.KotlinCoreEnvironmentTest
import io.gitlab.arturbosch.detekt.rules.style.ForbiddenImport
import io.gitlab.arturbosch.detekt.rules.style.ForbiddenMethodCall
import io.gitlab.arturbosch.detekt.test.lint
import io.gitlab.arturbosch.detekt.test.lintWithContext
import io.gitlab.arturbosch.detekt.test.yamlConfigFromContent
import java.io.File
import org.assertj.core.api.Assertions.assertThat
import org.jetbrains.kotlin.cli.jvm.compiler.KotlinCoreEnvironment
import org.junit.jupiter.api.Test

@KotlinCoreEnvironmentTest
internal class DetektConfigTest(private val env: KotlinCoreEnvironment) {

    @Test
    fun rawCalls() {
        val code =
            """
            import java.io.File // banned
            import java.io.FileNotFoundException
            import java.nio.channels.FileChannel // banned
            import java.nio.file.* // banned
            import java.nio.file.Files // banned
            import java.nio.file.Files.readAllBytes // banned
            import java.nio.file.Path
            import java.nio.file.Paths
            import kotlin.io.path.* // banned
            import kotlin.io.path.name
            import kotlin.io.path.readText // banned

            fun call() {
                Paths.get("x").toFile().readText() // banned
                Paths.get("x").toRealPath() // banned
                ProcessBuilder("true").start() // banned
                java.lang.ProcessBuilder("true") // banned
                Runtime.getRuntime().exec("true") // banned
                Runtime.getRuntime().availableProcessors()
            }
            """
                .trimIndent()
        val style =
            yamlConfigFromContent(File("../config/detekt/detekt.yml").readText()).subConfig("style")

        val findings =
            ForbiddenImport(style).lint(code) +
                ForbiddenMethodCall(style).lintWithContext(env, code)

        assertThat(findings.map { it.location.source.line }.sorted())
            .isEqualTo(
                code.lines().mapIndexedNotNull { i, line ->
                    (i + 1).takeIf { line.endsWith("// banned") }
                }
            )
    }
}

package com.anthropic.internal.secureprocess

import com.anthropic.internal.securefs.TrustedPath
import com.anthropic.internal.secureprocess.SecureProcessException.Code
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import java.nio.file.Path
import java.nio.file.attribute.PosixFilePermissions
import java.time.Duration
import kotlin.io.path.Path
import kotlin.io.path.createDirectories
import kotlin.io.path.createSymbolicLinkPointingTo
import kotlin.io.path.deleteIfExists
import kotlin.io.path.readText
import kotlin.io.path.setPosixFilePermissions
import kotlin.io.path.writeText

internal val ANYWHERE = Programs(notInside = emptyList())
internal val LONG = Duration.ofSeconds(20) // ends a call that hangs, and measures nothing
internal val EXECUTABLE = PosixFilePermissions.fromString("rwxr-xr-x")

/** What ends an exchange of a shell. */
internal fun end(marker: String) = "echo $marker $?; echo $marker >&2\n"

/**
 * Runs the cases of cases.json. What the child got is read back from a file that it writes, because
 * the module takes escape sequences and control characters out of output.
 *
 * @param shell Prints what the marker cases say.
 */
internal class RunCase(private val base: Path, private val shell: Session) {

    private val out = base.resolve("out")
    private val sh = ANYWHERE.at("/bin/sh")

    val table: JsonNode =
        ObjectMapper()
            .readTree(javaClass.getResource("cases.json")!!.readText().replace("\${BASE}", "$base"))

    init {
        for (entry in table["tree"]) {
            val path = base.resolve((entry["dir"] ?: entry["link"] ?: entry["file"]).asText())
            when {
                entry.has("dir") -> path.createDirectories()
                entry.has("link") -> path.createSymbolicLinkPointingTo(Path(entry["to"].asText()))
                else -> {
                    path.writeText("#!/bin/sh\n${entry["script"].asText()}\n")
                    if (entry["executable"].asBoolean()) path.setPosixFilePermissions(EXECUTABLE)
                }
            }
        }
    }

    /** What the case gives, and what it should give. */
    fun run(area: String, case: JsonNode): Pair<Any, Any> {
        out.deleteIfExists()
        case["host"]?.let { host -> TestHooks.hostEnv = { vars(host) } }
        try {
            return when (area) {
                "args" -> args(case)
                "env" -> env(case)
                "programs" -> programs(case)
                "clean" -> clean(case)
                else -> marker(case)
            }
        } finally {
            TestHooks.hostEnv = System::getenv
        }
    }

    private fun args(case: JsonNode): Pair<Any, Any> {
        val want = if (case.has("refused")) "refused" else strings(case["argv"])
        val dump = "out=$1; shift; for a; do printf \"%s\\0\" \"\$a\"; done > \"\$out\""
        val args =
            try {
                Args("-c").value(dump).literal("sh").path(trust(out)).with(case["parts"])
            } catch (e: SecureProcessException) {
                return refusal(e) to want
            }
        runHere(sh, args)
        return written() to want
    }

    private fun env(case: JsonNode): Pair<Any, Any> {
        val want = if (case.has("refused")) "refused" else vars(case["sees"])
        // With no shell in between: a shell adds variables of its own.
        val cp = ANYWHERE.at("/usr/bin/cp")
        val args = Args("/proc/self/environ").path(trust(out))
        val call = case["call"]
        val env =
            when (call["kind"].asText()) {
                "exactly" -> Env.Exactly(vars(call["vars"]))
                "host-without" -> Env.HostWithout(strings(call["names"]), vars(call["add"]))
                else -> null
            }
        try {
            if (env == null) runHere(cp, args)
            else Session(cp, args, env, trust(base)).use { it.exchange(10, LONG) { "" } }
        } catch (e: SecureProcessException) {
            // CLOSED: it had ended before the exchange.
            if (e.code !in setOf(Code.UNEXPECTED_EXIT, Code.CLOSED)) return refusal(e) to want
        }
        return written().associate { it.substringBefore("=") to it.substringAfter("=") } to want
    }

    private fun programs(case: JsonNode): Pair<Any, Any> {
        val want =
            case["prints"]?.let { RunResult.Whole("ok", it.asText()) }
                ?: case["answer"]?.asText()
                ?: "refused"
        val got =
            try {
                val programs = Programs(strings(case["notInside"]).map(TrustedPath::trust))
                val program =
                    case["find"]?.let { programs.find(it.asText()) }
                        ?: case["at"]?.let { programs.at(it.asText()) }
                program?.let { runHere(it, Args().with(case["parts"])) } ?: "none"
            } catch (e: SecureProcessException) {
                if (e.code == Code.CANNOT_START) "cannot-start" else refusal(e)
            }
        return got to want
    }

    private fun clean(case: JsonNode): Pair<Any, Any> {
        val args = Args("-c").value("printf '${octal(case["hex"].asText())}'")
        val got = runHere(sh, args, case.path("maxBytes").asInt(1 shl 20))
        val want =
            case["head"]?.let { RunResult.Truncated(it.asText()) }
                ?: RunResult.Whole("ok", case["text"].asText())
        return got to want
    }

    private fun marker(case: JsonNode): Pair<Any, Any> {
        var previous = ""
        var current = ""
        val filled = { text: String ->
            Regex("""\{MARK(?::(\d+):(\d+))?}""").replace(text.replace("{PREVIOUS}", previous)) {
                val (from, to) = it.destructured
                if (from.isEmpty()) current else current.substring(from.toInt(), to.toInt())
            }
        }
        // The call before this one, so that there is a marker that no longer counts. It also takes
        // in whatever followed the marker's line in the case before.
        shell.exchange(10, LONG) { marker ->
            previous = marker
            end(marker)
        }
        val got =
            shell.exchange(case["maxBytes"].asInt(), LONG) { marker ->
                current = marker
                val writes =
                    listOf("stdout" to "", "stderr" to " >&2").flatMap { (stream, to) ->
                        strings(case[stream]).map {
                            "printf '${if (it.startsWith("{")) filled(it) else octal(it)}'$to"
                        }
                    }
                writes.joinToString(
                    if (case.has("pause")) "; /bin/sleep 0.02; " else "; ",
                    postfix = "\n",
                )
            }
        val answer = case["answer"]
        val text = { field: String -> filled(answer[field].asText()) }
        val want =
            if (answer["truncated"].asBoolean()) {
                Exchange.Truncated(text("stdoutHead"), text("stderrHead"), text("rest"))
            } else {
                Exchange.Whole(text("stdout"), text("stderr"), text("rest"))
            }
        return got to want
    }

    private fun runHere(program: Program, args: Args, maxBytes: Int = 1 shl 20) =
        run(program, args, trust(base), LONG, maxBytes, mapOf(0 to "ok"))

    private fun written(): List<String> = out.readText().split("\u0000").dropLast(1)
}

private fun Args.with(parts: JsonNode?): Args =
    parts?.fold(this) { args, part ->
        val value = part.path("value").asText()
        when {
            part.has("literal") -> args.literal(part["literal"].asText())
            part.has("attached") -> args.option(part["attached"].asText(), value)
            part.has("value") -> args.value(value)
            else -> args.path(TrustedPath.trust(part["path"].asText()))
        }
    } ?: this

private fun refusal(e: SecureProcessException): String =
    if (e.code == Code.INVALID_ARGUMENT) "refused" else throw e

private fun trust(path: Path) = TrustedPath.trust(path.toString())

private fun strings(list: JsonNode?): List<String> = list?.map { it.asText() }.orEmpty()

private fun vars(map: JsonNode?): Map<String, String> =
    map?.fields()?.asSequence().orEmpty().associate { (name, value) -> name to value.asText() }

private fun octal(hex: String) =
    hex.chunked(2).joinToString("") { "\\" + it.toInt(16).toString(8).padStart(3, '0') }

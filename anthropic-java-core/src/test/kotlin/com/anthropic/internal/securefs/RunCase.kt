package com.anthropic.internal.securefs

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.SequenceInputStream
import java.net.URI
import java.nio.channels.Channels
import java.nio.file.Files
import java.nio.file.LinkOption
import java.nio.file.LinkOption.NOFOLLOW_LINKS
import java.nio.file.Path
import java.nio.file.Paths
import java.nio.file.attribute.FileTime
import java.util.Enumeration
import java.util.concurrent.TimeUnit
import kotlin.io.path.createDirectories
import kotlin.io.path.createDirectory
import kotlin.io.path.createLinkPointingTo
import kotlin.io.path.createSymbolicLinkPointingTo
import kotlin.io.path.deleteExisting
import kotlin.io.path.exists
import kotlin.io.path.isDirectory
import kotlin.io.path.isRegularFile
import kotlin.io.path.isSymbolicLink
import kotlin.io.path.listDirectoryEntries
import kotlin.io.path.moveTo
import kotlin.io.path.name
import kotlin.io.path.readBytes
import kotlin.io.path.readSymbolicLink
import kotlin.io.path.readText
import kotlin.io.path.writeBytes
import kotlin.streams.asSequence
import org.assertj.core.api.Assertions.assertThat

internal val JSON = ObjectMapper()

/**
 * Runs one case of cases.json.
 *
 * @param base A new, empty directory, as its real path.
 * @param fifo Java cannot make a fifo, and a mkfifo process per case takes longer than the case. So
 *   every fifo is a hard link to this one.
 */
internal fun runCase(unfilled: JsonNode, unfilledFixtures: JsonNode, base: Path, fifo: Path) {
    val box = Sandbox(base, fifo)
    // The placeholder is replaced in every string of the case.
    fun fill(node: JsonNode) = JSON.readTree(node.toString().replace("\${BASE}", "$base"))
    val case = fill(unfilled)
    val fixtures = fill(unfilledFixtures)
    case["fixtures"].texts().flatMap { fixtures[it] }.forEach(box::make)
    case.path("tree").forEach(box::make)
    // No case changes anything outside its roots.
    box.before["outside"] = snapshot(box.at("outside"))
    for (check in case.findParents("is").filter { it.text("is") == "unchanged" }) {
        box.before[check.text("path")] = snapshot(box.at(check.text("path")))
    }
    val home = System.getProperty("user.home")
    val environment = TestHooks.environment
    TestHooks.environment = box.env::get
    try {
        case["steps"].forEachIndexed { i, step ->
            try {
                runStep(step, box)
            } catch (e: Throwable) {
                throw AssertionError("step ${i + 1} ${show(step)}", e)
            }
        }
    } finally {
        TestHooks.environment = environment
        System.setProperty("user.home", home)
    }
    case.path("after").forEach(box::check)
    assertThat(snapshot(box.at("outside")))
        .describedAs("outside is unchanged")
        .isEqualTo(box.before["outside"])
    assertThat(openDescriptors(base)).describedAs("open descriptors").isEmpty()
    assertThat(openDescriptors(Paths.get("/proc/self").toRealPath().resolve("mem"))).isEmpty()
    assertThat(box.leftoverTempNames()).describedAs("temp names left behind").isEmpty()
}

private fun runStep(step: JsonNode, box: Sandbox) {
    if (!step.has("call")) return box.during(listOf(step))
    val got =
        try {
            call(step, box)
        } catch (e: SecureFsException) {
            return expectError(step, e, box)
        }
    expectValue(step, got, box)
    if (step.has("as") && got is Root) box.roots[step.text("as")] = got
}

/** Makes the call a step describes. Unit is a call that returns nothing, and null is absent. */
private fun call(step: JsonNode, box: Sandbox): Any? {
    val path =
        if (step.has("pathUtf16")) fromUtf16(step.text("pathUtf16")) else step.path("path").asText()
    // Not asked for by a call that is not on a root.
    val root by lazy { box.roots[step.text("on")] ?: error("no root is called ${step["on"]}") }
    return when (step.text("call")) {
        "trusted-path" -> trusted(step["trusted"])
        "root-at" -> Root.at(trusted(step["dir"])!!, option(step, "replacedFiles"))
        "root-ensure" -> Root.ensure(trusted(step["dir"])!!, option(step, "replacedFiles"))
        "locate" -> {
            val dirs = step["dirs"].map { trusted(it)!! }
            val located = Root.locate(dirs, path, option(step, "replacedFiles"))
            if (step.has("as")) box.roots[step.text("as")] = located.root
            located.path
        }
        "read-secret-file" -> readSecretFile(trusted(step["file"])!!)
        "read-config-file" -> readConfigFile(trusted(step["file"])!!)
        "read-unchecked-file" -> readUncheckedFile(trusted(step["file"])!!)
        "write-secret-file" -> writeSecretFile(trusted(step["file"])!!, bytesOf(step))
        "open-upload-file" ->
            openUploadFile(trusted(step["file"])!!).use { Channels.newInputStream(it).readBytes() }
        "write-download-file" ->
            writeDownloadFile(
                trusted(step["file"])!!,
                bytesOf(step).inputStream(),
                option(step, "ifExists"),
            )
        "read" -> root.read(path, limit(step["maxBytes"]))
        "read-stream" ->
            root.readStream(path) {
                val readChunks = step.path("readChunks").asBoolean(true)
                val bytes = if (readChunks) it.content.readBytes() else ByteArray(0)
                Root.OpenFile(it.size, bytes.inputStream())
            }
        "stat" -> root.stat(path)
        "walk" -> {
            val entries = mutableListOf<Root.Entry>()
            root.walk(
                path,
                option(step, "ifUnlistable"),
                limit(step.path("maxEntries")),
                step["maxDepth"]?.asInt(),
            ) {
                entries.add(it)
                if (it.path == step["duringAt"]?.asText()) box.during(step["during"])
                when (it.path) {
                    step["stopAt"]?.asText() -> Root.Verdict.STOP
                    in step.path("skipAt").texts() -> Root.Verdict.SKIP
                    else -> Root.Verdict.CONTINUE
                }
            }
            entries
        }
        "write" ->
            if (step.has("chunks")) {
                val chunks = iterator {
                    for (chunk in step["chunks"].texts()) yield(chunk.byteInputStream())
                    box.during(step.path("during"))
                }
                val stream =
                    SequenceInputStream(
                        object : Enumeration<InputStream> {
                            override fun hasMoreElements() = chunks.hasNext()

                            override fun nextElement() = chunks.next()
                        }
                    )
                root.write(path, stream, limit(step["maxBytes"]), option(step, "ifExists"))
            } else {
                root.write(path, bytesOf(step), option(step, "ifExists"))
            }
        "remove" -> root.remove(path)
        "remove-tree" -> root.removeTree(path)
        "rename" -> root.rename(step.text("from"), step.text("to"))
        "write-tree" -> {
            // A sequence hands over one entry at a time, so a step in between is done when the
            // module asks for the next entry.
            val entries =
                step["entries"].asSequence().mapNotNull {
                    when {
                        !it.has("kind") -> {
                            box.during(listOf(it))
                            null
                        }
                        it.text("kind") == "dir" -> Root.TreeEntry.Dir(it.text("path"))
                        else ->
                            Root.TreeEntry.File(
                                it.text("path"),
                                it["executable"].asBoolean(),
                                bytesOf(it),
                            )
                    }
                }
            root.writeTree(
                path,
                entries.asIterable(),
                limit(step["maxEntries"]),
                limit(step["maxTotalBytes"]),
            )
        }
        "ensure-root" -> root.ensureRoot(path)
        "create-root" -> root.createRoot(path)
        "with-read-only" -> root.withReadOnly(step["dirs"].map { trusted(it)!! })
        "path-for-subprocess" -> root.pathForSubprocess(path).value
        "inside-any" -> insideAny(step["dirs"].map { trusted(it)!! })(step.text("resolved"))
        "name-accepted" -> nameProblem(step.text("name"), step["windows"].asBoolean()) == null
        "same-name" -> {
            val windows = step["windows"].asBoolean()
            foldName(step.text("a"), windows) == foldName(step.text("b"), windows)
        }
        "destroy" -> (root as OwnedRoot).destroy()
        else -> throw AssertionError("unknown call $step")
    }
}

private fun expectValue(step: JsonNode, returned: Any?, box: Sandbox) {
    val want = step["expect"]
    if (want.has("error")) {
        throw AssertionError("expected $want, but it succeeded with ${show(returned ?: "absent")}")
    }
    if (want.has("absent")) return assertThat(returned).describedAs("absent").isNull()
    val got = returned ?: throw AssertionError("expected $want, got absent")
    when {
        want.has("ok") ->
            if (step.text("call") == "trusted-path") {
                assertThat(got).isInstanceOf(TrustedPath::class.java)
            }
        want.has("root") -> {
            assertThat(got).isInstanceOf(Root::class.java)
            assertThat(if (got is OwnedRoot) "owned" else "plain")
                .describedAs("kind of root")
                .isEqualTo(want.text("root"))
        }
        want.has("string") -> assertThat(got).isEqualTo(want.text("string"))
        want.has("boolean") -> assertThat(got).isEqualTo(want["boolean"].asBoolean())
        want.has("stat") -> {
            val stat = got as Root.Stat
            assertThat(lower(stat.kind)).describedAs("kind").isEqualTo(want["stat"].text("kind"))
            expectInfo(stat, want["stat"], box, step.text("path"))
        }
        want.has("entries") -> {
            val entries = (got as List<*>).filterIsInstance<Root.Entry>()
            assertThat(entries.map { "${lower(it.kind)} ${it.path}" })
                .describedAs("entries")
                .isEqualTo(want["entries"].map { "${it.text("kind")} ${it.text("path")}" })
            entries.zip(want["entries"]) { entry, wanted ->
                expectInfo(entry, wanted, box, entry.path)
            }
        }
        got is Root.OpenFile -> {
            if (want.has("size")) {
                assertThat(got.size).describedAs("reported size").isEqualTo(want["size"].asLong())
            }
            if (hasContent(want)) expectBytes(got.content.readBytes(), want, "content")
        }
        hasContent(want) -> expectBytes(got as ByteArray, want, "content")
        else -> throw AssertionError("unknown expectation $want")
    }
}

private fun expectInfo(got: Root.Stat, want: JsonNode, box: Sandbox, what: String) {
    if (want.has("size")) {
        assertThat(got.size).describedAs("size of $what").isEqualTo(want["size"].asLong())
    }
    if (want.has("executable")) {
        assertThat(got.executable)
            .describedAs("executable bit of $what")
            .isEqualTo(want["executable"].asBoolean())
    }
    if (want.has("sameTimesAs")) {
        val times =
            listOf("lastModifiedTime", "ctime").map {
                val time = attribute(box.at(want.text("sameTimesAs")), it, NOFOLLOW_LINKS)
                (time as FileTime).to(TimeUnit.NANOSECONDS)
            }
        assertThat(listOf(got.mtimeNs, got.ctimeNs)).describedAs("times of $what").isEqualTo(times)
    }
}

private fun expectError(step: JsonNode, e: SecureFsException, box: Sandbox) {
    val want = step["expect"]
    val base = box.base.toString()
    assertThat(lower(e.code))
        .describedAs(e.message!!.replace(base, "<BASE>"))
        .isEqualTo(want.path("error").asText())
    if (want.has("errno")) assertThat(e.errno).isEqualTo(want.text("errno"))
    if (want.has("errorPath")) assertThat(e.path).isEqualTo(want.text("errorPath"))
    if (step.has("on")) assertThat(e).hasMessageNotContaining(base)
    for (part in want.path("messageHas").texts()) assertThat(e).hasMessageContaining(part)
    for (part in want.path("messageLacks").texts()) assertThat(e).hasMessageNotContaining(part)
}

private fun expectBytes(got: ByteArray, want: JsonNode, what: String) {
    if (got.contentEquals(bytesOf(want))) return
    val start = String(got.copyOf(minOf(got.size, 40)), Charsets.ISO_8859_1)
    throw AssertionError("$what: expected ${show(want)}, got ${got.size} bytes $start")
}

/** The temp directory of one case, and what the runner itself does to the disk. */
private class Sandbox(val base: Path, private val fifo: Path) {
    val roots = mutableMapOf<String, Root>()
    val env = mutableMapOf<String, String>()
    val before = mutableMapOf<String, List<String>>()

    /** Temp names the case itself put there. */
    private val planted = mutableSetOf<Path>()

    fun at(relative: String): Path = Paths.get("$base/$relative")

    fun make(entry: JsonNode) {
        val kind = entry.text("kind")
        // Only a URI can spell a name that is not valid UTF-8, and it spells it as the table does.
        val at =
            if (entry.has("rawPath")) Paths.get(URI("${base.toUri()}${entry.text("rawPath")}"))
            else at(entry.text("path"))
        makeParents(at.parent)
        if (TEMP_NAME.matches(at.name)) planted.add(at)
        when (kind) {
            "link" -> {
                val target = entry.text("target")
                // A Path drops a separator at the end and doubled ones, and the table means the
                // text as it stands.
                if (Paths.get(target).toString() == target) {
                    at.createSymbolicLinkPointingTo(Paths.get(target))
                } else {
                    sh("ln", "-s", "--", target, at.toString())
                }
                return
            }
            "hard-link" -> {
                at.createLinkPointingTo(at(entry.text("target")))
                return
            }
            "dir" -> at.createDirectories()
            "file" -> at.writeBytes(bytesOf(entry))
            "fifo" -> at.createLinkPointingTo(fifo)
            else -> throw AssertionError("unknown kind $entry")
        }
        chmod(at, entry.path("mode").asText(if (kind == "dir") "755" else "644"))
    }

    private fun makeParents(dir: Path) {
        if (dir.isDirectory()) return
        makeParents(dir.parent)
        dir.createDirectory()
        chmod(dir, "755")
    }

    /** What the runner's own code does in the middle of a call. */
    fun during(steps: Iterable<JsonNode>) {
        for (step in steps) if (step.has("host")) host(step) else step["check"].forEach(::check)
    }

    private fun host(step: JsonNode) {
        when (step.text("host")) {
            "add" -> step["entries"].forEach(::make)
            "remove" -> removeAll(at(step.text("path")))
            "rename" -> at(step.text("from")).moveTo(at(step.text("to")))
            "chmod" -> chmod(at(step.text("path")), step.text("mode"))
            "set-env" -> {
                env[step.text("name")] = step.text("value")
                // A JVM has its home in this property and never reads the variable.
                if (step.text("name") == "HOME") {
                    System.setProperty("user.home", step.text("value"))
                }
            }
            "unset-env" -> env.remove(step.text("name"))
            else -> throw AssertionError("unknown host step $step")
        }
    }

    fun check(want: JsonNode) {
        val path = want.text("path")
        val at = at(path)
        if (want.text("is") == "unchanged") {
            assertThat(snapshot(at)).describedAs("$path is unchanged").isEqualTo(before[path])
            return
        }
        assertThat(kindOf(at)).describedAs("$path is").isEqualTo(want.text("is"))
        if (want.has("mode")) {
            assertThat(modeOf(at)).describedAs("mode of $path").isEqualTo(want.text("mode"))
        }
        if (hasContent(want)) expectBytes(at.readBytes(), want, "content of $path")
        if (want.has("names")) {
            assertThat(namesIn(at).map { it.toString() })
                .describedAs("names in $path")
                .isEqualTo(want["names"].texts())
        }
        if (want.has("target")) {
            assertThat(at.readSymbolicLink().toString())
                .describedAs("target of $path")
                .isEqualTo(want.text("target"))
        }
    }

    fun leftoverTempNames(): List<Path> =
        Files.walk(base).use { all ->
            all.asSequence().filter { TEMP_NAME.matches(it.name) && it !in planted }.toList()
        }
}

private fun trusted(node: JsonNode): TrustedPath? {
    val at =
        when {
            node.has("trust") -> TrustedPath.trust(node.text("trust"))
            node.has("fromEnv") -> TrustedPath.fromEnv(node.text("fromEnv"))
            node.has("home") -> TrustedPath.home()
            else -> throw AssertionError("unknown trusted path $node")
        }
    val names = node.path("child").texts() + node.path("childUtf16").texts().map(::fromUtf16)
    return names.fold(at) { dir, name -> dir!!.child(name) }
}

private fun limit(value: JsonNode): Long? = if (value.isNumber) value.asLong() else null

private inline fun <reified E : Enum<E>> option(step: JsonNode, key: String): E =
    enumValueOf(step.text(key).uppercase().replace('-', '_'))

private fun lower(value: Enum<*>): String = value.name.lowercase().replace('_', '-')

private fun hasContent(node: JsonNode): Boolean = node.has("text") || node.has("hex")

private fun bytesOf(node: JsonNode): ByteArray {
    val piece =
        if (node.has("hex")) {
            node.text("hex").chunked(2).map { it.toInt(16).toByte() }.toByteArray()
        } else {
            node.path("text").asText().toByteArray()
        }
    val out = ByteArrayOutputStream()
    repeat(node.path("times").asInt(1)) { out.write(piece, 0, piece.size) }
    return out.toByteArray()
}

/** A string from its UTF-16 units in hex, for strings that JSON cannot be trusted to hold. */
private fun fromUtf16(hex: String): String =
    hex.chunked(4).map { it.toInt(16).toChar() }.joinToString("")

private fun JsonNode.text(key: String): String = this[key].asText()

private fun JsonNode.texts(): List<String> = map { it.asText() }

private fun show(value: Any): String {
    val text = value.toString()
    return if (text.length > 300) text.take(300) + "..." else text
}

private fun kindOf(at: Path): String =
    when {
        at.isSymbolicLink() -> "link"
        at.isRegularFile(NOFOLLOW_LINKS) -> "file"
        at.isDirectory(NOFOLLOW_LINKS) -> "dir"
        at.exists(NOFOLLOW_LINKS) -> "other"
        else -> "missing"
    }

/** Every entry at and below a path: its name, then its kind, mode, and content or link target. */
internal fun snapshot(at: Path, shown: String = "."): List<String> {
    val kind = kindOf(at)
    val found =
        when (kind) {
            "missing" -> ""
            "link" -> " ${at.readSymbolicLink()}"
            "file" -> " ${modeOf(at)} ${at.readText(Charsets.ISO_8859_1)}"
            else -> " ${modeOf(at)}"
        }
    val below = if (kind == "dir") namesIn(at) else emptyList()
    return listOf("$shown $kind$found") +
        below.flatMap { name -> snapshot(at.resolve(name), "$shown/$name") }
}

internal fun namesIn(dir: Path): List<Path> =
    // A Path compares by its bytes.
    dir.listDirectoryEntries().map { it.fileName }.sorted()

internal fun modeOf(path: Path): String =
    (attribute(path, "mode", NOFOLLOW_LINKS) as Int).and("7777".toInt(8)).toString(8)

internal fun attribute(path: Path, name: String, vararg options: LinkOption): Any =
    Files.getAttribute(path, "unix:$name", *options)

internal fun chmod(path: Path, mode: String) {
    Files.setAttribute(path, "unix:mode", mode.toInt(8))
}

/** With everything in it. A link is removed, not followed. */
internal fun removeAll(path: Path) {
    if (path.isDirectory(NOFOLLOW_LINKS)) path.listDirectoryEntries().forEach(::removeAll)
    path.deleteExisting()
}

internal fun sh(vararg command: String) {
    val exitCode = ProcessBuilder(*command).inheritIO().start().waitFor()
    check(exitCode == 0) { command.joinToString(" ") }
}

/**
 * The descriptors that lead into a directory. No plain count: the JVM opens and closes its own at
 * any time.
 */
internal fun openDescriptors(below: Path): List<String> =
    Paths.get("/proc/self/fd")
        .listDirectoryEntries()
        .mapNotNull {
            try {
                it.readSymbolicLink().toString()
            } catch (e: IOException) {
                // The listing's own.
                null
            }
        }
        .filter { it.startsWith(below.toString()) }

private val TEMP_NAME = Regex("\\.secure-fs-tmp-[0-9a-f]{16}")

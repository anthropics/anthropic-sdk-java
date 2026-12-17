package com.anthropic.internal.securefs

import com.fasterxml.jackson.databind.JsonNode
import java.io.IOException
import java.lang.reflect.InvocationTargetException
import java.net.URI
import java.nio.channels.SeekableByteChannel
import java.nio.file.LinkOption.NOFOLLOW_LINKS
import java.nio.file.Path
import java.nio.file.Paths
import java.nio.file.attribute.FileTime
import java.util.IdentityHashMap
import java.util.concurrent.Callable
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.io.path.createDirectories
import kotlin.io.path.createSymbolicLinkPointingTo
import kotlin.io.path.deleteIfExists
import kotlin.io.path.exists
import kotlin.io.path.isDirectory
import kotlin.io.path.isRegularFile
import kotlin.io.path.moveTo
import kotlin.io.path.readBytes
import kotlin.io.path.writeText
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assumptions.assumeFalse
import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.Timeout
import org.junit.jupiter.api.condition.EnabledOnOs
import org.junit.jupiter.api.condition.OS
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.api.parallel.Isolated
import org.junit.jupiter.params.Parameter
import org.junit.jupiter.params.ParameterizedClass
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.MethodSource
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.Mockito.mock
import org.mockito.Mockito.withSettings

/**
 * The tests need fifos, mode bits, /proc and names that are not UTF-8, and have only been run on
 * Linux. What the module has for its tests is static, so nothing else runs meanwhile.
 */
@EnabledOnOs(OS.LINUX)
@Isolated
@Timeout(300, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
@ParameterizedClass(name = "{0} lookup")
@ValueSource(strings = ["anchored", "portable"])
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
internal class SecureFsTest {

    @Parameter lateinit var lookup: String

    private val table = JSON.readTree(javaClass.getResource("cases.json"))

    private lateinit var fifo: Path

    @BeforeAll
    fun makeTheFifo(@TempDir temp: Path) {
        fifo = temp.resolve("fifo")
        sh("mkfifo", fifo.toString())
    }

    @BeforeEach
    fun setUp() {
        TestHooks.anchoring = lookup == "anchored"
    }

    @AfterEach
    fun tearDown() {
        TestHooks.anchoring = true
    }

    fun cases(): List<Arguments> = table["cases"].map { Arguments.of(it["name"].asText(), it) }

    // One broken open of a fifo blocks for ever.
    @ParameterizedTest(name = "{0}")
    @MethodSource("cases")
    @Timeout(60, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    fun cases(name: String, case: JsonNode, @TempDir empty: Path) {
        val unmet =
            listOfNotNull(
                // A JVM cannot change its umask, and Java has the change time only by path.
                "sets-umask",
                "anchored-times",
                "not-root-user".takeIf { attribute(Paths.get("/proc/self"), "uid") == 0 },
                if (lookup == "portable") "anchored-lookup" else "portable-lookup",
            )
        for (need in case.path("requires").map { it.asText() }) {
            assumeFalse(need in unmet, "needs $need")
        }

        runCase(case, table["fixtures"], empty.toRealPath(), fifo)
    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    internal inner class WhatTheTableCannotSay {
        private lateinit var base: Path
        private lateinit var dir: Path
        private lateinit var root: Root

        private fun at(path: String) = TrustedPath.trust("$base/$path")

        @BeforeEach
        fun setUp(@TempDir temp: Path) {
            base = temp.toRealPath()
            dir = base.resolve("root")
            put(dir.resolve("d/f"), "inside")
            put(dir.resolve("a.txt"), "A")
            root = Root.at(at("root"), Root.ReplacedFiles.KEEP_PERMISSIONS)
        }

        @Test
        fun aConfigFileThatTheRootUserOwnsIsRead() {
            val file = Paths.get("/etc/hostname")
            assumeTrue(file.isRegularFile(), "no /etc/hostname")
            val mode = attribute(file, "mode") as Int
            assumeTrue(
                attribute(file, "uid") == 0 && mode and "022".toInt(8) == 0,
                "no /etc/hostname that only the root user can write",
            )

            assertThat(readConfigFile(TrustedPath.trust("$file"))).isEqualTo(file.readBytes())
        }

        @ParameterizedTest(name = "a config file that someone else owns, read by {0}: {1}")
        @CsvSource("another user, INSECURE_PERMISSIONS", "the root user, ok")
        fun aConfigFileThatSomeoneElseOwns(reader: String, expected: String) {
            val file = put(base.resolve("config"), "")
            chmod(file, "644")
            val owner = attribute(file, "uid") as Int
            assumeFalse(
                owner == 0 && reader != "the root user",
                "a file that the root user owns is fine for everyone",
            )
            val uid = TestHooks.uid
            TestHooks.uid = { if (reader == "the root user") 0u else owner.toUInt() + 1u }

            try {
                assertThat(outcome { readConfigFile(at("config")) }).isEqualTo(expected)
            } finally {
                TestHooks.uid = uid
            }
        }

        @Test
        fun aConfigFileAndASecretFileAreReadOnAnInterruptedThread() {
            chmod(put(base.resolve("file"), "DATA"), "600")
            Thread.currentThread().interrupt()

            try {
                assertThat(readConfigFile(at("file"))).isEqualTo(DATA)
                assertThat(readSecretFile(at("file"))).isEqualTo(DATA)
                assertThat(Thread.currentThread().isInterrupted).isTrue()
            } finally {
                Thread.interrupted()
            }
        }

        @Test
        fun aNotFoundThatTheCallbackOfReadStreamThrowsDoesNotMeanThatThereIsNoFile() {
            val thrown = SecureFsException(SecureFsException.Code.NOT_FOUND, "elsewhere")

            assertThatThrownBy { root.readStream<Unit>("a.txt") { throw thrown } }.isSameAs(thrown)
        }

        @Test
        fun readOnlyAPathThroughALinkWhoseTargetIsNotValidUtf8RefusesEveryChange() {
            // Only a URI can spell such a name.
            val odd = Paths.get(URI("file:///%C3%28")).fileName
            dir.resolve(odd).createSymbolicLinkPointingTo(Paths.get("."))
            dir.resolve("to-odd").createSymbolicLinkPointingTo(odd)
            val guarded = root.withReadOnly(listOf(at("root/to-odd")))

            val outcomes =
                listOf(
                    outcome { guarded.write("unrelated", DATA, REPLACE) },
                    outcome { guarded.ensureRoot("unrelated") },
                    outcome { guarded.read("a.txt", maxBytes = 1000) },
                    outcome { guarded.read("to-odd/a.txt", maxBytes = 1000) },
                    outcome { insideAny(listOf(at("root/to-odd"))) },
                )

            assertThat(outcomes)
                .containsExactly("READ_ONLY", "READ_ONLY", "ok", "INVALID_PATH", "INVALID_PATH")
            assertThat(dir.resolve("unrelated")).doesNotExist()
        }

        @Test
        fun removeTreeAnEntryThatSomeoneElseRemovesFirstIsNoFailureAndTheRestGoes() {
            put(dir.resolve("d/g"), "")

            withCalls(
                before = { op, args, _ ->
                    if (op == "status" && "${args[0]}" == "f") dir.resolve("d/f").deleteIfExists()
                }
            ) {
                root.removeTree("d")
            }

            assertThat(dir.resolve("d")).doesNotExist()
        }

        @Test
        fun theTemporaryFileOfAReplacingWriteIsOwnerOnlyUntilItHasTheOldMode() {
            chmod(dir.resolve("d/f"), "664")
            val seen = mutableListOf<String>()

            withCalls(
                before = { op, _, _ ->
                    // The temporary name sorts first.
                    val temp = dir.resolve("d").resolve(namesIn(dir.resolve("d")).first())
                    if (op == "setMode" || op == "write") seen.add("$op ${modeOf(temp)}")
                }
            ) {
                root.write("d/f", DATA, REPLACE)
            }

            assertThat(seen).containsExactly("setMode 600", "write 664")
            assertThat(modeOf(dir.resolve("d/f"))).isEqualTo("664")
        }

        // ENOTSUP and EOPNOTSUPP have one text.
        @ParameterizedTest(name = "a disk that has no {0} and says {1} is written all the same")
        @CsvSource(
            "syncFile, Invalid argument",
            "syncFile, Operation not supported",
            "syncFile, Function not implemented",
            "setMode, Operation not supported",
        )
        fun aDiskThatCannotDoAStepIsWrittenAllTheSame(op: String, text: String) {
            chmod(dir.resolve("a.txt"), "644")

            withCalls(failing(op, text)) { root.write("a.txt", DATA, REPLACE) }

            assertThat(dir.resolve("a.txt")).hasContent("DATA")
        }

        @ParameterizedTest(
            name = "a replacing write whose {0} fails with {2} leaves the old file and nothing else"
        )
        @CsvSource(
            "syncFile, Input/output error, EIO",
            "syncFile, Das Argument ist ung\u00fcltig, UNKNOWN",
            "write, No space left on device, ENOSPC",
            "move, Input/output error, EIO",
        )
        fun aReplacingWriteThatFailsLeavesTheOldFileAndNothingElse(
            op: String,
            text: String,
            errno: String,
        ) {
            val before = snapshot(dir)

            val failed = outcome {
                withCalls(failing(op, text)) { root.write("a.txt", DATA, REPLACE) }
            }

            assertThat(failed).isEqualTo("IO $errno")
            assertThat(snapshot(dir)).isEqualTo(before)
            assertThat(openDescriptors(base)).isEmpty()
        }

        @Test
        fun aFileThatIsReplacedBetweenTheLookAndTheChangeTimeIsLookedAtAgain() {
            val next = put(dir.resolve("next"), "longer")
            var size: Long? = null

            withCalls(
                before = { op, _, _ ->
                    if (op == "ctimeNs" && next.exists()) {
                        next.moveTo(dir.resolve("a.txt"), overwrite = true)
                    }
                }
            ) {
                size = root.stat("a.txt")?.size
            }

            assertThat(size).isEqualTo("longer".length.toLong())
        }

        @Test
        fun writesFromManyThreadsIntoADirectoryThatTheFirstOfThemMakesAllArrive() {
            val pool = Executors.newFixedThreadPool(16)

            val outcomes =
                (0 until 100).flatMap { round ->
                    val writes =
                        (0 until 16).map {
                            Callable { outcome { root.write("new$round/a/b/$it", DATA, NEW) } }
                        }
                    pool.invokeAll(writes).map { it.get() }
                }
            pool.shutdown()

            assertThat(outcomes).containsOnly("ok")
        }

        private fun fill(dir: Path, tag: String) {
            for (name in listOf("f", "g", "h", "m", "t/u/x")) put(dir.resolve(name), tag)
        }

        private fun swap(path: Path) {
            // A directory for a directory: through a link to a file, a module that follows it would
            // only fail.
            val alike = if (path.isDirectory(NOFOLLOW_LINKS)) "t" else "f"
            if (path.exists(NOFOLLOW_LINKS)) removeAll(path)
            path.createSymbolicLinkPointingTo(Paths.get("../../outside/$alike"))
        }

        private fun renew() {
            removeAll(dir)
            fill(dir.resolve("d"), "inside")
            // A mode that a replacing write has to set, and that nothing outside has.
            chmod(dir.resolve("d/g"), "640")
            put(dir.resolve("top"), "in")
        }

        private var outsideCtimeNs = 0L

        private fun ifOutside(stat: Root.Stat): String {
            val size = stat.kind == Root.Kind.FILE && stat.size == "OUTSIDE".length.toLong()
            return if (size || stat.ctimeNs == outsideCtimeNs) " OUTSIDE" else ""
        }

        private fun listed(ifUnlistable: Root.IfUnlistable, seen: StringBuilder) =
            root.walk("d", ifUnlistable, maxEntries = null, maxDepth = null) {
                seen.append(it.path).append(ifOutside(it))
                Root.Verdict.CONTINUE
            }

        private val tree =
            listOf(Root.TreeEntry.File("a/b", true, DATA), Root.TreeEntry.File("c", false, DATA))

        private val ops =
            mapOf(
                "read" to
                    Op("f") { seen -> root.read("d/f", 1000)?.let { seen.append(String(it)) } },
                "readStream" to
                    Op("f") { seen ->
                        root.readStream("d/f") { seen.append(String(it.content.readBytes())) }
                    },
                "stat" to Op("f") { seen -> root.stat("d/f")?.let { seen.append(ifOutside(it)) } },
                "walk, skip" to Op("t") { seen -> listed(Root.IfUnlistable.SKIP, seen) },
                "walk, refuse" to Op("t") { seen -> listed(Root.IfUnlistable.REFUSE, seen) },
                "write, refuse" to Op("w") { root.write("d/w", DATA, NEW) },
                "write, replace" to Op("g") { root.write("d/g", DATA, REPLACE) },
                "remove" to Op("h") { root.remove("d/h") },
                "removeTree" to Op("t") { root.removeTree("d/t") },
                "rename, from" to Op("m") { root.rename("d/m", "got") },
                "rename, to" to Op("n") { root.rename("top", "d/n") },
                "createRoot" to Op("c") { root.ensureRoot("d").createRoot("c") },
                "ensureRoot" to Op("e") { root.ensureRoot("d").ensureRoot("e").ensureRoot("e") },
                "writeTree" to Op("i") { root.ensureRoot("d").writeTree("i", tree, null, null) },
                "destroy" to Op("o") { root.ensureRoot("d").createRoot("o").destroy() },
                "pathForSubprocess" to Op("f") { root.pathForSubprocess("d/f") },
            )

        fun swaps(): List<Arguments> =
            listOf("the parent", "the entry").flatMap { swapped ->
                ops.keys.map { Arguments.of(swapped, it) }
            } + listOf("write, replace", "writeTree").map { Arguments.of("the temporary name", it) }

        @ParameterizedTest(
            name =
                "a link that leaves, put there right before any one OS call, in place of {0}: {1}"
        )
        @MethodSource("swaps")
        fun aLinkThatLeavesPutThereRightBeforeAnyOneOsCall(swapped: String, op: String) {
            assumeTrue(
                lookup == "anchored",
                "the portable lookup holds nothing in place, so a swapped directory wins",
            )
            val outside = base.resolve("outside")
            val parent = dir.resolve("d")
            val (entry, call) = ops.getValue(op)
            fill(outside, "OUTSIDE")
            put(outside.resolve("only-outside"), "")
            val ctime = attribute(outside.resolve("f"), "ctime") as FileTime
            outsideCtimeNs = ctime.to(TimeUnit.NANOSECONDS)
            // The clock of a file system is coarse, and what is made inside needs a later time.
            Thread.sleep(20)
            val before = snapshot(outside)
            renew()
            var calls = 0
            withCalls(before = { _, _, n -> calls = n }) { call(StringBuilder()) }
            val wins = mutableListOf<String>()

            for (k in 1..calls) {
                renew()
                val seen = StringBuilder()
                val swapIt = { name: String, _: List<Any?>, n: Int ->
                    if (n == k) {
                        seen.append("$name: ")
                        when (swapped) {
                            "the parent" -> {
                                parent.moveTo(dir.resolve("d.was"))
                                parent.createSymbolicLinkPointingTo(Paths.get("../outside"))
                            }
                            "the entry" -> swap(parent.resolve(entry))
                            else ->
                                namesIn(parent)
                                    .filter { "$it".startsWith(TEMP_PREFIX) }
                                    .forEach { swap(parent.resolve(it)) }
                        }
                    }
                }
                outcome { withCalls(swapIt) { call(seen) } }
                if (
                    snapshot(outside) != before ||
                        snapshot(dir).any { TEMP_PREFIX in it } ||
                        "OUTSIDE" in seen ||
                        "only-outside" in seen
                ) {
                    wins.add("call $k, $seen")
                }
            }

            assertThat(wins).isEmpty()
            assertThat(openDescriptors(base)).isEmpty()
        }
    }
}

/** The entry of d that a call is about, and the call, which adds what it read. */
private data class Op(val entry: String, val call: (seen: StringBuilder) -> Unit)

private val REPLACE = Root.IfExists.REPLACE
private val NEW = Root.IfExists.REFUSE
private const val TEMP_PREFIX = ".secure-fs-tmp-"
private val DATA = "DATA".toByteArray()

private fun put(file: Path, content: String): Path {
    file.parent.createDirectories()
    file.writeText(content)
    return file
}

/** "ok", or the code of the refusal, with its errno if it has one. */
private fun outcome(call: () -> Unit): String =
    try {
        call()
        "ok"
    } catch (e: SecureFsException) {
        listOfNotNull(e.code, e.errno).joinToString(" ")
    }

/**
 * Every file system call of a lookup goes through a Dir, or the open file that a Dir hands out.
 * [before] runs right before each one, with its name, its arguments and its number. It can change
 * the disk, or throw what the call is to fail with.
 */
private fun withCalls(before: (op: String, args: List<Any?>, n: Int) -> Unit, run: () -> Unit) {
    var n = 0
    val reals = IdentityHashMap<Any, Any>()
    fun inFront(real: Any?): Any? {
        val type =
            when (real) {
                is Dir -> Dir::class.java
                is SeekableByteChannel -> SeekableByteChannel::class.java
                else -> return real
            }
        val settings =
            withSettings().stubOnly().defaultAnswer { call ->
                val args = call.arguments.map { reals[it] ?: it }
                val op = call.method.name
                if (op !in listOf("getPath", "isOpen", "close")) before(op, args, ++n)
                try {
                    inFront(call.method.invoke(real, *args.toTypedArray()))
                } catch (e: InvocationTargetException) {
                    throw e.targetException
                }
            }
        return mock(type, settings).also { reals[it] = real }
    }
    TestHooks.wrap = { inFront(it)!! as Dir }
    try {
        run()
    } finally {
        TestHooks.wrap = { it }
    }
}

/** The first call of [op] fails with the text that the C library has for an errno. */
private fun failing(op: String, text: String): (String, List<Any?>, Int) -> Unit {
    var done = false
    return { name, _, _ ->
        if (name == op && !done) {
            done = true
            throw IOException(text)
        }
    }
}

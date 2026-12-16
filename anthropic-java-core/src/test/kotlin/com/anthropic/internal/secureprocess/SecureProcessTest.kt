package com.anthropic.internal.secureprocess

import com.anthropic.internal.securefs.Root
import com.anthropic.internal.securefs.TrustedPath
import com.anthropic.internal.secureprocess.SecureProcessException.Code
import java.io.File
import java.io.IOException
import java.lang.ProcessBuilder.Redirect
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.time.Duration
import java.util.concurrent.CompletableFuture
import kotlin.io.path.createDirectories
import kotlin.io.path.deleteExisting
import kotlin.io.path.exists
import kotlin.io.path.fileSize
import kotlin.io.path.readText
import kotlin.io.path.setPosixFilePermissions
import kotlin.io.path.writeText
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assumptions.assumeFalse
import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.DynamicTest.dynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.condition.EnabledOnOs
import org.junit.jupiter.api.condition.OS
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.api.parallel.Execution
import org.junit.jupiter.api.parallel.ExecutionMode
import org.junitpioneer.jupiter.SetSystemProperty

/**
 * The tests read /proc and have only been run on Linux. The test hook that the table needs is
 * static.
 */
@EnabledOnOs(OS.LINUX)
@Execution(ExecutionMode.SAME_THREAD)
internal class SecureProcessTest {

    @TempDir lateinit var base: Path

    private val sessions = mutableListOf<Session>()

    @AfterEach
    fun closeSessions() {
        sessions.forEach { it.close() }
    }

    @TestFactory
    fun cases(): List<DynamicTest> {
        val runner = RunCase(base.toRealPath(), shell(EMPTY))
        return listOf("args", "env", "programs", "clean", "marker").flatMap { area ->
            runner.table[area].map { case ->
                dynamicTest("$area: ${case["name"].asText()}") {
                    for (need in case.path("requires").map { it.asText() }) {
                        assumeFalse(need in UNMET, "needs $need")
                    }

                    val (got, want) = runner.run(area, case)

                    assertThat(got).isEqualTo(want)
                }
            }
        }
    }

    @Test
    fun whatPathForSubprocessReturnsIsAWorkingDirectoryOrAnArgument() {
        plant("work/tool", "true")
        val root = Root.at(cwd(), Root.ReplacedFiles.OWNER_ONLY)

        val result =
            run(
                script("pwd; echo \"$1\""),
                Args().path(root.pathForSubprocess("work/tool")),
                root.pathForSubprocess("work"),
                LONG,
                1000,
                OK,
            )

        assertThat(result).isEqualTo(RunResult.Whole("ok", "$base/work\n$base/work/tool\n"))
    }

    @Test
    fun anExpectedExitCodeComesBackAsTheCallersWordAndAnyOtherThrowsWithATerminalSafeStderr() {
        val program = script("""printf "\033[31mproblem\n" >&2; exit $1""")
        val exits = mapOf(0 to "found", 1 to "nothing")

        val result = runHere(program, Args("1"), exits = exits)
        val error = failure { runHere(program, Args("3"), exits = exits) }

        assertThat(result).isEqualTo(RunResult.Whole("nothing", ""))
        assertThat(error.code).isEqualTo(Code.UNEXPECTED_EXIT)
        assertThat(error).hasMessage("script ended with an exit code that is not expected (3)")
        assertThat(error.stderr).isEqualTo("problem\n")
    }

    @Test
    fun theEndByASignalIsNotAnExitCode() {
        val error = failure { runHere(script("kill -KILL $$")) }

        assertThat(error.code).isEqualTo(Code.KILLED)
        assertThat(error).hasMessageContaining("(9)")
    }

    @Test
    fun aChildProcessThatRunStartsReadsNothingFromStdin() {
        val result = runHere(ANYWHERE.at("/bin/cat"))

        assertThat(result).isEqualTo(RunResult.Whole("ok", ""))
    }

    @Test
    fun atTheTimeLimitTheChildAndItsChildrenAreGoneAndTheErrorHasWhatWasReadTerminalSafe() {
        val program = script("""/bin/sleep 60 & printf "\033[31m$!\n"; wait""")

        val error = failure { runHere(program, timeout = Duration.ofSeconds(5)) }

        assertThat(error.code).isEqualTo(Code.TIMED_OUT)
        assertThat(error.output).matches("\\d+\n")
        assertThat(isGone(error.output)).isTrue()
    }

    @Test
    fun atTheCapTheChildIsStoppedAndTheResultHasAHeadAndNoStdout() {
        val program = script("echo $$ > pid; while :; do echo 123456789; done")

        val result = runHere(program, maxBytes = 15)

        assertThat(result).isEqualTo(RunResult.Truncated("123456789\n12345"))
        assertThat(isRunning(written("pid"))).isFalse()
    }

    @Test
    fun afterTheExitOfTheChildItsOutputIsReadToTheEndOfThePipesForAtMost2SAndNeverPastTheTimeLimit() {
        assumeTrue(ANYWHERE.find("setsid") != null, "no setsid on the PATH")
        val program =
            script(
                """
                setsid /bin/sh -c '
                    echo $$ > "$0"
                    while kill -0 "$1" 2> /dev/null; do /bin/sleep 0.01; done
                    echo late
                    exec /bin/sleep 60
                ' "$1" $$ &
                until [ -s "$1" ]; do /bin/sleep 0.01; done
                # More than a pipe holds, so the script can't end before somebody reads. Otherwise the
                # JVM would close the pipe, and "late" would be lost.
                head -c 2000000 /dev/zero | tr '\0' .
                echo bye
                """
            )
        val max = 3_000_000

        val result = runHere(program, Args("one"), maxBytes = max) as RunResult.Whole
        val start = System.nanoTime()
        val error = failure {
            runHere(program, Args("two"), timeout = Duration.ofSeconds(1), maxBytes = max)
        }
        val took = Duration.ofNanos(System.nanoTime() - start)
        runHere(script("kill -KILL $(cat one two); true"))

        assertThat(result.exit).isEqualTo("ok")
        assertThat(result.stdout.trimStart('.')).isEqualTo("bye\nlate\n")
        assertThat(error.code).isEqualTo(Code.TIMED_OUT)
        assertThat(took).isLessThan(Duration.ofSeconds(2))
    }

    @Test
    fun anInterruptThatHasFiredStartsNothingAndALaterOneStopsTheChild() {
        val program = script("echo $$ > started; exec /bin/sleep 60")
        val caller = Thread.currentThread()

        caller.interrupt()
        val before = failure { runHere(program) }
        val interruptedBefore = Thread.interrupted()
        val startedBefore = base.resolve("started").exists()
        CompletableFuture.runAsync { written("started") }.thenRun(caller::interrupt)
        val during = failure { runHere(program) }
        val interruptedDuring = Thread.interrupted()

        assertThat(listOf(before.code, during.code)).containsOnly(Code.ABORTED)
        assertThat(listOf(interruptedBefore, interruptedDuring)).containsOnly(true)
        assertThat(startedBefore).isFalse()
        assertThat(during).hasCauseInstanceOf(InterruptedException::class.java)
        assertThat(isRunning(written("started"))).isFalse()
    }

    @Test
    fun aMissingWorkingDirectoryIsToldApartFromAMissingProgram() {
        val program = script("true")

        val noDirectory = failure { run(program, Args(), missing(), LONG, 1000, OK) }
        base.resolve("bin/script").deleteExisting()
        val noProgram = failure { runHere(program) }

        assertThat(listOf(noDirectory.code, noProgram.code)).containsOnly(Code.CANNOT_START)
        assertThat(noDirectory).hasMessageContaining("the working directory is missing")
        assertThat(noProgram.message).doesNotContain("the working directory is missing")
    }

    @Test
    fun aSessionAnswersCallsOneAtATime() {
        val session = shell(EMPTY)

        val (one, two) =
            listOf("one", "two").map { word ->
                CompletableFuture.supplyAsync {
                    session.exchange(100, LONG) { marker ->
                        "echo $word; echo not $word >&2; ${end(marker)}"
                    }
                }
            }

        assertThat(one.join()).isEqualTo(Exchange.Whole("one\n", "not one\n", " 0"))
        assertThat(two.join()).isEqualTo(Exchange.Whole("two\n", "not two\n", " 0"))
    }

    @Test
    fun aTimeLimitClosesTheSessionAndStopsWhatTheShellStartedAlsoOutsideItsGroup() {
        assumeTrue(ANYWHERE.find("setsid") != null, "no setsid on the PATH")
        val session = shell(HOST)

        val error = failure {
            session.exchange(100, Duration.ofSeconds(5)) {
                """setsid /bin/sh -c 'setsid /bin/sleep 60 & printf "\033[31m$!\n"; wait' & wait""" +
                    "\n"
            }
        }
        val next = failure { session.exchange(100, LONG) { "" } }

        assertThat(error.code).isEqualTo(Code.TIMED_OUT)
        assertThat(error.output).matches("\\d+\n")
        assertThat(isRunning(error.output)).isFalse()
        assertThat(session.closed).isTrue()
        assertThat(next.code).isEqualTo(Code.CLOSED)
    }

    @Test
    fun aShellThatEndsInTheMiddleOfAnExchangeIsAnErrorWithWhatItSaid() {
        val session = shell(EMPTY)

        val error = failure {
            session.exchange(100, LONG) {
                """printf "a\033[31mb\n"; printf "c\033[31md\n" >&2; exit 3""" + "\n"
            }
        }
        val killed = failure { shell(EMPTY).exchange(100, LONG) { "echo out; kill -KILL $$\n" } }

        assertThat(error.code).isEqualTo(Code.UNEXPECTED_EXIT)
        assertThat(error.exitCode).isEqualTo(3)
        assertThat(error.output).isEqualTo("ab\n")
        assertThat(error.stderr).isEqualTo("cd\n")
        assertThat(session.closed).isTrue()
        assertThat(killed.code).isEqualTo(Code.KILLED)
        assertThat(killed.exitCode).isNull()
        assertThat(killed.output).isEqualTo("out\n")
        assertThat(killed).hasMessageContaining("(9)")
    }

    @Test
    fun inputForAChildThatNeverReadsDoesNotOutlastTheTimeLimit() {
        val session = sessionOf(script("exec /bin/sleep 60"), EMPTY)

        val error = failure { session.exchange(10, Duration.ofSeconds(1)) { "x".repeat(4 shl 20) } }

        assertThat(error.code).isEqualTo(Code.TIMED_OUT)
    }

    @Test
    fun aSessionThatCannotStartSaysSoAtTheStart() {
        val error = failure { Session(ANYWHERE.at("/bin/sh"), Args(), EMPTY, missing()) }

        assertThat(error.code).isEqualTo(Code.CANNOT_START)
        assertThat(error).hasMessage("sh could not be started: the working directory is missing")
    }

    @Test
    fun anEmptyOrRelativePathEntryIsNotSearchedAlthoughTheWorkingDirectoryHasTheProgram() {
        plant("tool", "true")

        assertThat(hostProcess("find")).isEqualTo("false")
    }

    @Test
    fun aProgramIsRefusedIfTheHelperOfTheJdkWouldLoadLibrariesFromANotInsideDirectory() {
        val programs = Programs(listOf(TrustedPath.trust(File("").absolutePath)))

        val refused =
            try {
                listOf(
                        "LD_LIBRARY_PATH" to "",
                        "LD_LIBRARY_PATH" to "/opt",
                        "LD_LIBRARY_PATH" to "/opt:",
                        "LD_LIBRARY_PATH" to "lib;/opt",
                        "LD_LIBRARY_PATH" to "../elsewhere",
                        "LD_PRELOAD" to "./a.so",
                    )
                    .filter { variable ->
                        TestHooks.hostEnv = { mapOf(variable) }
                        runCatching { programs.at("/bin/sh") }.isFailure
                    }
            } finally {
                TestHooks.hostEnv = System::getenv
            }

        assertThat(refused)
            .containsExactly(
                "LD_LIBRARY_PATH" to "/opt:",
                "LD_LIBRARY_PATH" to "lib;/opt",
                "LD_PRELOAD" to "./a.so",
            )
    }

    @Test
    fun argsRefusesHalfASurrogatePairInThePlaceOfAString() {
        val errors =
            listOf(
                failure { Args().value("a\ud800b") },
                failure { Args().option("--option=", "a\ud800b") },
            )

        assertThat(errors.map { it.code }).containsOnly(Code.INVALID_ARGUMENT)
    }

    @Test
    fun timeoutAndMaxBytesAreCheckedBeforeAnythingStarts() {
        val program = script("echo > started")
        val session = shell(EMPTY)
        var asked = 0

        val timeouts =
            listOf(
                Duration.ZERO,
                Duration.ofMillis(-1),
                Duration.ofNanos(999_999),
                Duration.ofMillis(1L shl 31),
            )
        val limits = timeouts.map { it to 1000 } + listOf(LONG to -1, LONG to (1 shl 29) + 1)
        val errors =
            limits.flatMap { (timeout, maxBytes) ->
                listOf(
                    failure { runHere(program, timeout = timeout, maxBytes = maxBytes) },
                    failure { session.exchange(maxBytes, timeout) { "${asked++}" } },
                )
            }

        assertThat(errors.map { it.code }).containsOnly(Code.INVALID_ARGUMENT)
        assertThat(base.resolve("started")).doesNotExist()
        assertThat(asked).isZero()
    }

    @Test
    @SetSystemProperty(key = "os.name", value = "Windows 11")
    fun onWindowsEveryStartIsRefused() {
        assertStartsAreRefused("Windows is not supported")
    }

    @Test
    @SetSystemProperty(key = "java.specification.version", value = "1.8")
    fun onJava8EveryStartIsRefused() {
        assertStartsAreRefused("this needs Java 9 or later")
    }

    private fun assertStartsAreRefused(detail: String) {
        val program = script("true")

        val errors = listOf(failure { runHere(program) }, failure { sessionOf(program, EMPTY) })

        assertThat(errors.map { it.code }).containsOnly(Code.CANNOT_START)
        assertThat(errors.map { it.message }).containsOnly("script could not be started: $detail")
    }

    @Test
    fun anInterruptThatHasFiredLeavesTheSessionUsableAndALaterOneClosesIt() {
        val session = shell(EMPTY)
        var asked = 0
        val caller = Thread.currentThread()

        caller.interrupt()
        val before = failure { session.exchange(100, LONG) { "${asked++}" } }
        val interruptedBefore = Thread.interrupted()
        val halfPair = failure { session.exchange(100, LONG) { "\ud800" } }
        CompletableFuture.runAsync { written("pid") }.thenRun(caller::interrupt)
        val during = failure { session.exchange(100, LONG) { "echo $$ > pid; /bin/sleep 60\n" } }
        val interruptedDuring = Thread.interrupted()

        assertThat(listOf(before.code, during.code)).containsOnly(Code.ABORTED)
        assertThat(listOf(interruptedBefore, interruptedDuring)).containsOnly(true)
        assertThat(asked).isZero()
        assertThat(halfPair)
            .hasMessage("sh not an argument this module accepts: input is not Unicode text")
        assertThat(during).hasCauseInstanceOf(InterruptedException::class.java)
        assertThat(session.closed).isTrue()
        assertThat(isRunning(written("pid"))).isFalse()
    }

    @Test
    fun aStopSendsNothingButSigkillAlsoToAProcessOutsideTheGroup() {
        assumeTrue(ANYWHERE.find("setsid") != null, "no setsid on the PATH")
        val session =
            sessionOf(
                script(
                    """
                    trap 'echo > ran' TERM
                    setsid /bin/sh -c 'trap "echo > ran" TERM; /bin/sleep 60 & echo $$ > job; wait' &
                    wait
                    """
                ),
                EMPTY,
            )
        val job = written("job")

        session.close()

        assertThat(base.resolve("ran")).doesNotExist()
        assertThat(isRunning(job)).isFalse()
    }

    @Test
    fun aStopFindsAProcessInTheSessionOfTheChildThatHasLeftTheGroupAndLostItsParent() {
        assumeTrue(ANYWHERE.find("timeout") != null, "no timeout on the PATH")
        val session = shell(HOST)
        // timeout makes a group of its own, and the shell in brackets is gone at once.
        session.exchange(100, LONG) { marker ->
            """(timeout 60 /bin/sh -c "echo \$\$ > pid; exec /bin/sleep 60" &); ${end(marker)}"""
        }
        val pid = written("pid")

        session.close()

        assertThat(isRunning(pid)).isFalse()
    }

    @Test
    fun aStopFindsWhatStartsWhileItListsTheProcesses() {
        assumeTrue(ANYWHERE.find("timeout") != null, "no timeout on the PATH")
        val session = shell(HOST)
        val loop = "while :; do (sleep 0.3; echo >> late) & /bin/true; done"
        session.exchange(100, LONG) { marker ->
            "timeout 60 /bin/sh -c 'echo > late; echo > ready; $loop' & ${end(marker)}"
        }
        written("ready")

        session.close()

        val before = base.resolve("late").fileSize()
        Thread.sleep(600)
        assertThat(base.resolve("late").fileSize()).isEqualTo(before)
    }

    @Test
    fun aProcOfAnotherPidNamespaceIsNotUsedAndTheGroupIsStillStopped() {
        // No --mount-proc: /proc stays the one from outside. The shell stays as pid 1 in there and
        // reaps the orphans.
        val unshare = arrayOf("unshare", "-Urpf", "/bin/sh", "-c", "\"$0\" \"$@\"; exit $?")
        val allowed = ProcessBuilder("/bin/sh", "-c", "unshare -Urpf true").start().waitFor()
        assumeTrue(allowed == 0, "this host does not allow a pid namespace")

        assertThat(hostProcess("close-a-session", *unshare))
            .isEqualTo("/proc is ours: false, the job writes: false")
    }

    @Test
    fun whenTheHostProcessExitsTheChildrenAndWhatTheyStartedAreStoppedAlsoOutsideTheGroup() {
        assumeTrue(ANYWHERE.find("setsid") != null, "no setsid on the PATH")

        hostProcess("exit")

        assertThat(written("pids").trim().lines()).hasSize(2).allMatch(::isGone)
    }

    @Test
    fun whenTheHostProcessExitsAChildProcessWhoseStartIsInProgressIsStopped() {
        hostProcess("exit-during-a-start")

        assertThat(isGone(written("pid"))).isTrue()
    }

    @Test
    fun whenASignalKillsTheHostProcessTheChildIsStopped() {
        hostProcess("killed")

        assertThat(isGone(written("pid"))).isTrue()
    }

    private fun cwd() = TrustedPath.trust(base.toString())

    private fun missing() = TrustedPath.trust("$base/missing")

    private fun plant(file: String, body: String): String {
        val path = base.resolve(file)
        path.parent.createDirectories()
        path.writeText("#!/bin/sh\n$body\n")
        return path.setPosixFilePermissions(EXECUTABLE).toString()
    }

    private fun script(body: String) = ANYWHERE.at(plant("bin/script", body))

    private fun runHere(
        program: Program,
        args: Args = Args(),
        timeout: Duration = LONG,
        maxBytes: Int = 1000,
        exits: Map<Int, String> = OK,
    ) = run(program, args, cwd(), timeout, maxBytes, exits)

    /** Closed when the test is over, however it ends. */
    private fun sessionOf(program: Program, env: Env) =
        Session(program, Args(), env, cwd()).also { sessions += it }

    private fun shell(env: Env) = sessionOf(ANYWHERE.at("/bin/sh"), env)

    private fun failure(call: () -> Unit) = assertThrows<SecureProcessException> { call() }

    /** What the file in base holds, once its last line is complete. */
    private fun written(file: String): String {
        val path = base.resolve(file)
        repeat(2000) {
            if (path.exists()) path.readText().let { if (it.endsWith("\n")) return it }
            Thread.sleep(10)
        }
        throw AssertionError("nothing was written to $file")
    }

    private fun isRunning(pid: String): Boolean {
        val stat =
            try {
                Files.readAllBytes(Paths.get("/proc/${pid.trim()}/stat"))
            } catch (e: IOException) {
                return false
            }
        return stat.toString(Charsets.ISO_8859_1).substringAfterLast(") ")[0] !in "ZX"
    }

    /** What got SIGKILL takes a moment to go. Gives up after 20 s. */
    private fun isGone(pid: String): Boolean {
        repeat(2000) {
            if (!isRunning(pid)) return true
            Thread.sleep(10)
        }
        return false
    }

    /**
     * What HostProcess prints in a JVM of its own, whose working directory is base. before: what
     * starts that JVM.
     */
    private fun hostProcess(scenario: String, vararg before: String): String {
        val java = System.getProperty("java.home") + "/bin/java"
        val classPath = System.getProperty("java.class.path")
        val main = "com.anthropic.internal.secureprocess.HostProcessKt"
        // In a pid namespace of its own a JVM has the pid of another one, whose file in /tmp it
        // would warn about.
        return ProcessBuilder(*before, java, "-XX:-UsePerfData", "-cp", classPath, main, scenario)
            .directory(base.toFile())
            .redirectError(Redirect.INHERIT)
            .apply { environment()["PATH"] = ":.:" }
            .start()
            .inputStream
            .reader()
            .readText()
    }

    private companion object {
        // ProcessBuilder cannot set argv[0], Args is a builder, and a list in the place of one
        // value
        // does not compile.
        val UNMET = listOf("argv0", "args-template", "untyped-values")

        val EMPTY = Env.Exactly(emptyMap())
        val HOST = Env.HostWithout(emptyList())
        val OK = mapOf(0 to "ok")
    }
}

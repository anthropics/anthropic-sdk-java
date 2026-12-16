// The one way to start a process and to signal one. There is no shell, no bare program name, no
// inherited environment and no call without a time limit and a cap on the output. POSIX only: on
// Windows every start is refused. So is every start on Java 8.
//
// Without the setsid program (macOS) a child keeps the terminal of the host, a stop reaches only
// the child and its descendants, and a SIGKILL to the host ends only the child. A Program runs its
// path as written, so the links in it are followed again at every start. Where the native encoding
// of the JVM is not UTF-8, other characters in a variable arrive as '?'.
package com.anthropic.internal.secureprocess

import com.anthropic.internal.securefs.HostPath
import com.anthropic.internal.securefs.TrustedPath
import com.anthropic.internal.securefs.insideAny
import com.anthropic.internal.securefs.resolveTrusted
import com.anthropic.internal.secureprocess.SecureProcessException.Code
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.nio.charset.Charset
import java.nio.file.AccessDeniedException
import java.nio.file.Files
import java.nio.file.NoSuchFileException
import java.nio.file.Paths
import java.nio.file.attribute.BasicFileAttributes
import java.time.Duration
import java.util.Optional
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Semaphore
import java.util.concurrent.TimeUnit.MILLISECONDS
import java.util.concurrent.TimeUnit.NANOSECONDS
import java.util.concurrent.atomic.AtomicReference
import java.util.concurrent.locks.LockSupport
import java.util.concurrent.locks.ReentrantLock
import java.util.stream.Stream
import kotlin.concurrent.thread
import kotlin.concurrent.withLock
import kotlin.jvm.optionals.getOrNull
import kotlin.math.abs
import kotlin.streams.toList

/**
 * Starts the program with an empty stdin, a short list of variables and a fixed PATH, and waits for
 * its end. An interrupt of the caller stops the child: the call fails with ABORTED, and the thread
 * stays interrupted.
 *
 * @param maxBytes The cap on stdout. At the cap the child is stopped, and the result is the head.
 * @param exits The expected exit codes, and what each one means: {0: "found", 1: "nothing"}. Any
 *   other one throws. So does one above 128, which is how the JVM reports the end by a signal.
 */
@JvmSynthetic
internal fun run(
    program: Program,
    args: Args,
    cwd: HostPath,
    timeout: Duration,
    maxBytes: Int,
    exits: Map<Int, String>,
): RunResult {
    val name = program.name
    checkLimits(timeout, maxBytes, name)
    if (Thread.currentThread().isInterrupted) throw SecureProcessException(Code.ABORTED, name)

    val child = Child(program, args, minimalEnv(), cwd.value, isSession = false)
    val stdout = Head(maxBytes)
    val stderr = Head(STDERR_MAX_BYTES)
    val stopped = AtomicReference<Stopped>()
    child.read(child.process.inputStream) { chunk, length ->
        stdout.add(chunk, length)
        if (stdout.overflowed && stopped.compareAndSet(null, Stopped.FULL)) child.stop()
    }
    child.read(child.process.errorStream, stderr::add)
    child.watch {}
    val interrupt =
        try {
            if (!child.ended.await(timeout.toNanos(), NANOSECONDS)) {
                stopped.compareAndSet(null, Stopped.TIMED_OUT)
            }
            null
        } catch (e: InterruptedException) {
            stopped.compareAndSet(null, Stopped.ABORTED)
            Thread.currentThread().interrupt()
            e
        }
    child.stop()

    fun failure(code: Code, fact: Int? = null, output: String = "") =
        SecureProcessException(code, name, fact, null, stderr.text(), output, interrupt)
    when (stopped.get()) {
        Stopped.ABORTED -> throw failure(Code.ABORTED)
        Stopped.TIMED_OUT -> throw failure(Code.TIMED_OUT, output = stdout.text())
        Stopped.FULL -> return RunResult.Truncated(stdout.text())
        null -> {}
    }
    val (code, fact) = child.ending()
    val exit = exits[fact].takeIf { code != Code.KILLED } ?: throw failure(code, fact)
    return RunResult.Whole(exit, stdout.text())
}

/** A cut result has a head and no stdout, so that it cannot be read as a whole one. */
internal sealed class RunResult {
    /** exit: the caller's word for the exit code. */
    data class Whole(val exit: String, val stdout: String) : RunResult()

    data class Truncated(val head: String) : RunResult()
}

/**
 * A program that stays, such as a shell, and answers one exchange after the other. The constructor
 * throws if the child cannot be started.
 */
internal class Session(program: Program, args: Args, env: Env, cwd: HostPath) : AutoCloseable {

    private val name = program.name
    private val child = Child(program, args, sessionEnv(env), cwd.value, isSession = true)
    private val turn = ReentrantLock()
    /** Why the session is over, and the exit code or the signal. The first reason counts. */
    private val ending = AtomicReference<Pair<Code, Int?>>()
    @Volatile private var waiting: Waiting? = null

    init {
        // Output that nobody waits for, such as a background job's, is read and dropped, so that
        // its writer never blocks.
        child.read(child.process.inputStream) { chunk, size -> waiting?.stdout?.add(chunk, size) }
        child.read(child.process.errorStream) { chunk, size -> waiting?.stderr?.add(chunk, size) }
        child.watch { stop(child.ending()) }
    }

    /** True from a time limit, an interrupt, close() or the exit of the child on. */
    val closed: Boolean
        get() = ending.get() != null || child.exited

    /**
     * Writes what input returns, then reads stdout and stderr, each up to the marker and the end of
     * its line. Calls run one at a time. A time limit, an interrupt or the end of the child closes
     * the session.
     */
    fun exchange(maxBytes: Int, timeout: Duration, input: (marker: String) -> String): Exchange =
        turn.withLock {
            checkLimits(timeout, maxBytes, name)
            // Nothing has been written yet, so the session is still good for the next call.
            if (Thread.currentThread().isInterrupted) {
                throw SecureProcessException(Code.ABORTED, name)
            }
            // Fresh for every call, and nothing in it needs quoting in a shell. This rules out a
            // match by accident, not one on purpose: the child can read the marker, and so can
            // whatever an earlier call left running.
            val marker = "end-" + UUID.randomUUID().toString().replace("-", "")
            val text = input(marker)
            if (!Charsets.UTF_8.newEncoder().canEncode(text)) {
                throw invalid("input is not Unicode text", name)
            }
            val done = Semaphore(0)
            val stdout = Answer(marker, maxBytes, done)
            val stderr = Answer(marker, maxBytes, done)
            // Before the look at closed, or a stop in between would not be noticed.
            waiting = Waiting(stdout, stderr, done)
            if (closed) {
                close() // waits for a stop that is going on
                throw SecureProcessException(Code.CLOSED, name)
            }
            // On a thread of its own: a child that does not read would block the write past the
            // time limit.
            inBackground("write") {
                try {
                    child.process.outputStream.write(text.toByteArray())
                    child.process.outputStream.flush()
                } catch (e: IOException) {
                    // A broken pipe only means that the child went away.
                }
            }
            var interrupt: InterruptedException? = null
            try {
                done.tryAcquire(2, timeout.toNanos(), NANOSECONDS)
            } catch (e: InterruptedException) {
                interrupt = e
                Thread.currentThread().interrupt()
            }
            // The output of the exchange ends here.
            waiting = null
            val rest = stdout.rest
            if (rest != null && stderr.rest != null) {
                return if (stdout.output.overflowed || stderr.output.overflowed) {
                    Exchange.Truncated(stdout.text(), stderr.text(), rest)
                } else {
                    Exchange.Whole(stdout.text(), stderr.text(), rest)
                }
            }
            val why = if (interrupt == null) Code.TIMED_OUT else Code.ABORTED
            // The caller hears why once the stop is over.
            val (code, fact) = stop(why to null)
            val output = stdout.text()
            throw SecureProcessException(code, name, fact, null, stderr.text(), output, interrupt)
        }

    /**
     * Stops the child and what it started, any number of times. Returns once they are gone, and
     * never throws.
     */
    override fun close() {
        stop(Code.CLOSED to null)
    }

    /** Returns the reason that counts. */
    private fun stop(why: Pair<Code, Int?>): Pair<Code, Int?> {
        ending.compareAndSet(null, why)
        waiting?.done?.release(2)
        child.stop()
        return ending.get()
    }
}

/**
 * rest: what follows the marker on its line of stdout. The cap counts for each stream, and the head
 * is kept.
 */
internal sealed class Exchange {
    abstract val rest: String

    data class Whole(val stdout: String, val stderr: String, override val rest: String) : Exchange()

    data class Truncated(
        val stdoutHead: String,
        val stderrHead: String,
        override val rest: String,
    ) : Exchange()
}

/**
 * Makes every Program, none from a directory that untrusted parties can write, and none at all if
 * the JVM's own LD_LIBRARY_PATH or the like leads into one. It looks at no "#!" line and no cwd.
 *
 * @param notInside What untrusted parties can write, such as the workdir.
 */
internal class Programs(private val notInside: List<TrustedPath>) {

    /**
     * A fixed absolute path, such as /bin/bash. It must not lead into a notInside directory or
     * through a link in one. path, and the name of find: written in the source. Nothing checks
     * that.
     */
    fun at(path: String): Program {
        val name = File(path).name
        if (!path.startsWith("/")) throw invalid("the program is not an absolute path", name)
        val untrusted = untrusted(name)
        val places =
            try {
                placesOf(path)
            } catch (e: NoSuchFileException) {
                throw cannotStart(name, "ENOENT")
            } catch (e: AccessDeniedException) {
                throw cannotStart(name, "EACCES")
            } catch (e: Exception) {
                throw cannotStart(name)
            }
        if (places.any(untrusted)) {
            throw invalid(
                "the program is inside a notInside directory, or a link on the way to it is",
                name,
            )
        }
        return FoundProgram(path, name)
    }

    /** The first program of that name on the host PATH. What at would refuse is passed over. */
    fun find(name: String): Program? {
        val untrusted = untrusted(name)
        for (dir in keptEntries("PATH", TestHooks.hostEnv()["PATH"].orEmpty())) {
            try {
                val places = placesOf("$dir/$name")
                if (places.none(untrusted) && isExecutableFile(places[0])) {
                    // Resolved, so that no start walks a dot-dot in it again: that may step out of
                    // a notInside directory.
                    return FoundProgram("${Paths.get(dir).toRealPath()}/$name", name)
                }
            } catch (e: Exception) {
                // Nothing is there.
            }
        }
        return null
    }

    /** Whether a place is inside one of the directories. */
    private fun untrusted(name: String): (place: String) -> Boolean {
        val (untrusted, variable) =
            try {
                insideAny(notInside).let { it to loaderVariableInto(it) }
            } catch (e: Exception) {
                throw invalid("a notInside or library directory could not be resolved", name)
            }
        if (variable != null) {
            throw invalid("an entry of $variable leads into a notInside directory", name)
        }
        return untrusted
    }

    /** The JDK starts programs through a helper with the JVM's variables and working directory. */
    private fun loaderVariableInto(untrusted: (place: String) -> Boolean): String? =
        TestHooks.hostEnv()
            .entries
            .firstOrNull { (name, value) ->
                isLoaders(name) &&
                    value.isNotEmpty() &&
                    entries(name, value).second.any {
                        resolveTrusted(File(it).absolutePath).any(untrusted)
                    }
            }
            ?.key

    /** Where a path leads, then where each link on the way sits. Fails if nothing is there. */
    private fun placesOf(path: String): List<String> {
        Files.readAttributes(Paths.get(path), BasicFileAttributes::class.java)
        return resolveTrusted(path)
    }
}

/**
 * A program file to run. Only Programs makes one. file: what the kernel gets, and what the program
 * is told its name is.
 */
internal sealed class Program(val file: String, val name: String)

private class FoundProgram(file: String, name: String) : Program(file, name)

/**
 * An argument list, as in Args("-n --no-config").option("--regexp=", pattern).path(dir). Each call
 * makes a new one. A literal or a prefix must stand in the source. Nothing checks that.
 */
internal class Args private constructor(val list: List<String>, private val values: Int) {

    constructor(literal: String = "") : this(words(literal), 0)

    /** The literal text is split on whitespace and trusted. */
    fun literal(literal: String) = Args(list + words(literal), values)

    /**
     * Each value is one argument and meets no shell. A value that starts with '-' is refused: see
     * option.
     */
    fun value(value: String) = option("", value)

    fun path(path: HostPath) = value(path.value)

    /** A value with literal text attached in front of it, as one argument. */
    fun option(prefix: String, value: String): Args {
        val position = "value ${values + 1}"
        if ('\u0000' in value) throw invalid("$position contains a NUL")
        // A character that the JVM cannot encode for argv would reach the child as '?'.
        if (!NATIVE_CHARSET.newEncoder().canEncode(value)) {
            throw invalid(
                "$position is not Unicode text that this JVM's native encoding can pass on"
            )
        }
        // With nothing but dashes in front, the value would choose the option.
        if (prefix.matches(Regex("-+"))) throw invalid("$position would name the option itself")
        if (prefix.isEmpty() && value.startsWith("-")) {
            throw invalid(
                "$position starts with '-'. Attach it to literal text, " +
                    """as in option("--option=", value) or option("./", value)"""
            )
        }
        return Args(list + (prefix + value), values + 1)
    }
}

/**
 * What the child of a Session sees. PATH and the loader's variables lose their empty and relative
 * entries. What a program reads for itself (PYTHONPATH, BASH_ENV) is handed on.
 */
internal sealed class Env(val add: Map<String, String>) {
    /**
     * The host's variables without names. An entry is a name, or a prefix that ends in '*'. This is
     * no boundary.
     */
    class HostWithout(val names: List<String>, add: Map<String, String> = emptyMap()) : Env(add)

    /**
     * These, and a PATH if they have none. Here and in add, an empty name, '=' in a name and a NUL
     * are refused.
     */
    class Exactly(vars: Map<String, String>) : Env(vars)
}

internal class SecureProcessException(
    val code: Code,
    /** The file name only. Empty in Args. */
    program: String,
    /** The exit code, the signal or the errno. */
    fact: Any? = null,
    detail: String? = null,
    /** Bounded and terminal-safe. It may contain host paths. */
    val stderr: String = "",
    /**
     * From stdout, if an exchange failed or a run hit its time limit. Bounded and terminal-safe.
     */
    val output: String = "",
    cause: Throwable? = null,
) :
    RuntimeException(
        buildString {
            if (program.isNotEmpty()) append("$program ")
            append(code.message)
            if (fact != null) append(" ($fact)")
            if (detail != null) append(": $detail")
        },
        cause,
    ) {

    /** Of UNEXPECTED_EXIT. */
    val exitCode: Int? = if (code == Code.UNEXPECTED_EXIT) fact as? Int else null

    enum class Code(val message: String) {
        INVALID_ARGUMENT("not an argument this module accepts"),
        CANNOT_START("could not be started"),
        TIMED_OUT("ran longer than its time limit"),
        ABORTED("was aborted"),
        UNEXPECTED_EXIT("ended with an exit code that is not expected"),
        KILLED("was ended by a signal"),
        CLOSED("is not running any more"),
    }
}

internal object TestHooks {

    /** A JVM cannot change its own environment. */
    var hostEnv: () -> Map<String, String> = System::getenv

    /** Runs between the spawn of a process and the note of it. */
    var afterSpawn: () -> Unit = {}
}

/** One spawned process and what it started. isSession: stdin is a pipe. Else stdin is empty. */
private class Child(
    program: Program,
    args: Args,
    env: Map<String, String>,
    cwd: String,
    isSession: Boolean,
) {

    val process: Process
    /** Opens once the child is gone and its output has been read. */
    val ended = CountDownLatch(1)

    /** True from the moment the child itself is gone, even if something else holds its pipes. */
    val exited
        get() = !process.isAlive

    private var tree: ProcessTree? = null
    /** Kills the group once this process is gone. Null if none was started. */
    private var watchdog: Process? = null
    /** One for each pipe that is read. */
    private val open = CountDownLatch(2)
    /** The start is over: the process is noted, or there is none. */
    private val started = CountDownLatch(1)
    @Volatile private var stopped = false

    init {
        val name = program.name
        if (System.getProperty("os.name").startsWith("Windows")) {
            throw cannotStart(name, detail = "Windows is not supported")
        }
        if (System.getProperty("java.specification.version").toDouble() < 9) {
            throw cannotStart(name, detail = "this needs Java 9 or later")
        }
        // Behind setsid(1) a failed exec is only an exit code, 126 or 127. So the usual reasons are
        // looked at first.
        if (!File(cwd).isDirectory) {
            throw cannotStart(name, detail = "the working directory is missing")
        }
        if (!isExecutableFile(program.file)) {
            throw cannotStart(name, if (File(program.file).exists()) "EACCES" else "ENOENT")
        }

        // A new session: the child leads a group that can be signaled as one, and has no terminal
        // to prompt on.
        val builder =
            ProcessBuilder(listOfNotNull(SETSID, program.file) + args.list).directory(File(cwd))
        if (!isSession) builder.redirectInput(File("/dev/null"))
        // The map starts as a copy of the host's.
        builder.environment().clear()
        builder.environment().putAll(env)
        // Before the start, so that the hook at the end of the JVM knows of a start in progress.
        live += this
        try {
            process = builder.start()
            TestHooks.afterSpawn()
            tree = ProcessTree(process)
        } catch (e: IOException) {
            // The JDK's own error names the path and the arguments, so nothing of it is kept.
            throw cannotStart(name)
        } finally {
            if (tree == null) {
                live -= this
                started.countDown()
            }
        }
    }

    private fun startWatchdog(leader: Long): Process? {
        // Its stdin ends when this process does, whatever ends it. The child has no group until it
        // has run setsid(1).
        val script = "read _; kill -KILL -\$0 || kill -KILL \$0"
        return try {
            ProcessBuilder(listOfNotNull(SETSID, "/bin/sh", "-c", script, leader.toString()))
                .directory(File("/"))
                .redirectErrorStream(true)
                .redirectOutput(File("/dev/null"))
                .apply { environment().clear() }
                .start()
        } catch (e: IOException) {
            null
        }
    }

    /**
     * Reads a pipe to its end, so a noisy child never blocks. The thread stays while anything holds
     * the pipe open.
     */
    fun read(pipe: InputStream, take: (chunk: ByteArray, length: Int) -> Unit) {
        inBackground("read") {
            val chunk = ByteArray(64 * 1024)
            // The JVM closes a pipe once the child has exited, and takes the monitor of the stream
            // to do so. A writer would die of the broken pipe, and the shell that started it would
            // go on.
            try {
                synchronized(pipe) {
                    generateSequence { pipe.read(chunk).takeIf { it >= 0 } }
                        .forEach { take(chunk, it) }
                }
            } catch (e: IOException) {
                // The pipe was closed under the read. That is an end like any other.
            }
            this.open.countDown()
        }
    }

    /**
     * Starts the watchdog, then waits for the exit on a thread of its own. Call it after read.
     * then: runs after the exit, once the output has been read.
     */
    fun watch(then: () -> Unit) {
        // The watchdog takes a while to start, and the JVM closes the pipes of a child that exits
        // before somebody reads them.
        try {
            synchronized(this) { if (!stopped) watchdog = tree?.let { startWatchdog(it.leader) } }
        } finally {
            started.countDown()
        }
        inBackground("wait") {
            process.waitFor()
            val end = System.nanoTime() + MILLISECONDS.toNanos(DRAIN_MS)
            val wanted = !stopped
            // What it left behind, also what holds no pipe. This waits for a stop that is going on.
            stop()
            live -= this
            // What the child wrote last is still in the pipes, and they end once it is read. Only a
            // process that no listing finds can keep them open. After a stop nobody wants the rest.
            if (wanted) open.await(end - System.nanoTime(), NANOSECONDS)
            ended.countDown()
            then()
        }
    }

    /** The JVM reports the end by a signal as 128 plus its number. */
    fun ending(): Pair<Code, Int> {
        val code = process.exitValue()
        return if (code > 128) Code.KILLED to code - 128 else Code.UNEXPECTED_EXIT to code
    }

    /** Stops the child and what it started, any number of times. Returns when it is done. */
    @Synchronized
    fun stop() {
        if (stopped) return
        stopped = true
        // The waits in there have limits of their own. An interrupt would make them a busy loop.
        val interrupted = Thread.interrupted()
        stopTree(REAP_MS)
        if (interrupted) Thread.currentThread().interrupt()
    }

    private fun stopTree(reapMs: Long) {
        tree?.stop(reapMs)
        watchdog?.destroyForcibly()
    }

    private companion object {
        // The children have a session of their own, so the end of the host does not reach them by
        // itself. The shutdown hook stops them, and the watchdogs do if a signal kills the host: a
        // signal handler would change what the signal does.
        val live: MutableSet<Child> = ConcurrentHashMap.newKeySet()

        init {
            val stopAll =
                thread(start = false, name = "secure-process-exit") {
                    for (child in live) {
                        // The hook can come during a start, so it waits for the note of the
                        // process.
                        child.started.await(REAP_MS, MILLISECONDS)
                        child.stopTree(reapMs = 0)
                    }
                }
            Runtime.getRuntime().addShutdownHook(stopAll)
        }
    }
}

/** Lists and signals a child, the leader, and what it started. */
private class ProcessTree(private val process: Process) {

    private val handle = Handle.of(process)
    val leader = handle.pid
    private val linux = System.getProperty("os.name") == "Linux"
    /**
     * What all listings found: a later one may not lead there again. The exit hook can come during
     * a stop.
     */
    private val found: MutableSet<Handle> = ConcurrentHashMap.newKeySet()

    fun stop(reapMs: Long) {
        if (linux && !procIsOurs()) return stopBlind(reapMs)
        // The listing comes before the signal: once a parent is gone, nothing leads to a child that
        // left the group. It also tells whether a shell for the group is needed, and is what is
        // left when none starts.
        list()
        // Nothing is alive, so the shell for the group is spared: the listing has every member of
        // the group.
        if (found.none { it.isAlive }) return
        if (SETSID != null && ours()) send(-leader, "KILL")
        // Each by its own number as well, or one that leaves the group right after the listing
        // would get none.
        found.forEach { it.destroyForcibly() }
        // A listing misses what starts while it is made. So on Linux another one follows until it
        // adds nothing, because a process that got SIGKILL starts no more.
        val end = System.nanoTime() + MILLISECONDS.toNanos(REAP_MS)
        do {
            val known = found.size
            if (linux) list()
            found.forEach { it.destroyForcibly() }
        } while (found.size > known && System.nanoTime() - end < 0)
        // So that the leader and what was listed are gone when the call returns. A process that is
        // stuck in the kernel does not die on time, and the caller's time limit still has to hold.
        waitWhile(reapMs, ::left)
    }

    /**
     * Linux with no /proc to go by, which ProcessHandle reads as well. So only the group is
     * signaled.
     */
    private fun stopBlind(reapMs: Long) {
        // a stranger, who may lead a group of its own
        if (!process.isAlive && send(leader, "0")) return
        val target = if (SETSID != null) -leader else leader
        // nobody is left, or no shell was to be had
        if (!send(target, "KILL")) process.destroyForcibly()
        waitWhile(reapMs) { process.isAlive }
    }

    /**
     * Adds every process that descends from one that was found, and on Linux every process of the
     * leader's session.
     */
    private fun list() {
        // Without setsid(1) the leader shares our session, so its number says nothing about who
        // belongs to it.
        val ownSession = SETSID != null && ours()
        // First of all: the listing can fail, for example for want of a descriptor.
        if (process.isAlive) found += handle
        if (!linux) {
            found.toList().forEach { found += it.descendants() }
            return
        }
        val table = File("/proc").list().orEmpty().mapNotNull { it.toLongOrNull()?.let(::readProc) }
        val pids = found.filter { it.isAlive }.mapTo(mutableSetOf()) { it.pid }
        do {
            val more = table.filter { it.parent in pids || (ownSession && it.session == leader) }
        } while (pids.addAll(more.map { it.pid }))
        found += pids.mapNotNull { Handle.of(it) }
    }

    /**
     * Until the leader is reaped the number is ours. After that it stays reserved while its group
     * or its session has members, so a process that answers to it now is a stranger.
     */
    private fun ours() = process.isAlive || Handle.of(leader) == null

    /**
     * Whether one of them is still running. A process that has ended counts as alive until it is
     * reaped, and in a container nobody may ever reap it. So Linux looks at the state.
     */
    private fun left() = found.any { it.isAlive && (!linux || readProc(it.pid)?.over == false) }
}

/** over: it has ended and only waits to be reaped. */
private class Proc(val pid: Long, val parent: Long, val session: Long, val over: Boolean)

/** Null if it is gone. */
private fun readProc(pid: Long): Proc? =
    try {
        val stat = String(Files.readAllBytes(Paths.get("/proc/$pid/stat")), Charsets.ISO_8859_1)
        // The name, in brackets, can hold anything. After the last bracket come the state, the
        // parent, the group and the session.
        val (state, parent, _, session) = stat.substringAfterLast(") ").split(" ")
        Proc(pid, parent.toLong(), session.toLong(), state == "Z" || state == "X")
    } catch (e: Exception) {
        null
    }

/**
 * A /proc that was mounted for another pid namespace has other numbers for the same processes, so a
 * signal would go to a stranger.
 */
private fun procIsOurs(): Boolean =
    try {
        Files.readSymbolicLink(Paths.get("/proc/self")).toString() ==
            Handle.current().pid.toString()
    } catch (e: Exception) {
        false
    }

/** A [java.lang.ProcessHandle], which needs Java 9. It never means a later process with its pid. */
private data class Handle(private val handle: Any) {

    val pid
        get() = call("pid") as Long

    val isAlive
        get() = call("isAlive") as Boolean

    fun descendants() = (call("descendants") as Stream<*>).toList().filterNotNull().map(::Handle)

    fun destroyForcibly() = call("destroyForcibly")

    private fun call(method: String): Any = CLASS.getMethod(method).invoke(handle)

    companion object {
        private val CLASS = Class.forName("java.lang.ProcessHandle")

        fun current() = Handle(CLASS.getMethod("current").invoke(null))

        fun of(process: Process) = Handle(Process::class.java.getMethod("toHandle").invoke(process))

        fun of(pid: Long): Handle? {
            val handle: Any = CLASS.getMethod("of", Long::class.java).invoke(null, pid)
            return (handle as Optional<*>).getOrNull()?.let(::Handle)
        }
    }
}

/**
 * Java cannot signal a group, a shell can. False: it did not get the signal. With 0, which only
 * asks: nobody is there.
 */
private fun send(pid: Long, signal: String): Boolean {
    // 0 is this process's own group, 1 is init, -1 is everything this user runs
    if (abs(pid) <= 1) return false
    return try {
        val shell =
            ProcessBuilder("/bin/sh", "-c", "kill -$signal $pid")
                .directory(File("/"))
                .apply { environment().clear() }
                .start()
        shell.waitFor(REAP_MS, MILLISECONDS) && shell.exitValue() == 0
    } catch (e: Exception) {
        false // no process is to be had, so the listing has to do
    }
}

/** At most ms. */
private inline fun waitWhile(ms: Long, running: () -> Boolean) {
    val end = System.nanoTime() + MILLISECONDS.toNanos(ms)
    while (running() && System.nanoTime() - end < 0) {
        LockSupport.parkNanos(MILLISECONDS.toNanos(POLL_MS))
    }
}

private fun inBackground(what: String, block: () -> Unit) {
    // a session that nobody closed must not keep the JVM alive
    thread(isDaemon = true, name = "secure-process-$what", block = block)
}

/** The exchange in flight. done: one permit from each stream, or two from a stop. */
private class Waiting(val stdout: Answer, val stderr: Answer, val done: Semaphore)

/** What one stream brings of an exchange. Its reader and the caller are two threads. */
private class Answer(private val marker: String, maxBytes: Int, private val done: Semaphore) {

    /** What came before the marker. */
    val output = Head(maxBytes)
    /** What follows the marker on its line, once the line is over. */
    @Volatile
    var rest: String? = null
        private set

    /**
     * From the marker on. Until it comes, the last bytes, which may be its start. One character for
     * each byte.
     */
    private var held = ""

    @Synchronized
    fun add(chunk: ByteArray, length: Int) {
        if (rest != null) return
        val bytes = held + String(chunk, 0, length, Charsets.ISO_8859_1)
        val at = bytes.indexOf(marker)
        val before = if (at < 0) maxOf(0, bytes.length - marker.length + 1) else at
        output.add(bytes.take(before).toByteArray(Charsets.ISO_8859_1), before)
        held = bytes.drop(before)
        if (at < 0) return
        val line = held.drop(marker.length).take(REST_MAX_BYTES)
        if ('\n' in line || line.length == REST_MAX_BYTES) {
            rest = toText(line.substringBefore('\n').toByteArray(Charsets.ISO_8859_1))
            done.release()
        }
    }

    /** The output. If the marker never came, all that did. */
    @Synchronized
    fun text(): String {
        if (marker !in held) output.add(held.toByteArray(Charsets.ISO_8859_1), held.length)
        return output.text()
    }
}

/**
 * Keeps the first bytes and counts the rest as overflow. Its reader and the caller are two threads.
 */
private class Head(private val maxBytes: Int) {

    private val bytes = ByteArrayOutputStream()
    var overflowed = false
        private set

    @Synchronized
    fun add(chunk: ByteArray, length: Int) {
        val room = maxBytes - bytes.size()
        if (length > room) overflowed = true
        bytes.write(chunk, 0, minOf(length, room))
    }

    @Synchronized fun text() = toText(bytes.toByteArray())
}

private enum class Stopped {
    TIMED_OUT,
    ABORTED,
    FULL,
}

/** A short allow-list and a fixed PATH. No HOME. */
private fun minimalEnv(): Map<String, String> =
    TestHooks.hostEnv().filterKeys { it in setOf("LANG", "LC_ALL", "LC_CTYPE", "TZ", "TMPDIR") } +
        ("PATH" to FALLBACK_PATH)

private fun sessionEnv(env: Env): Map<String, String> {
    if (
        env.add.any { (name, value) -> name.isEmpty() || '=' in name || '\u0000' in name + value }
    ) {
        throw invalid(
            "a variable has an empty name, '=' or a NUL in its name, or a NUL in its value"
        )
    }
    val host =
        when (env) {
            is Env.Exactly -> emptyMap()
            is Env.HostWithout ->
                TestHooks.hostEnv().filterKeys { name ->
                    env.names.none {
                        if (it.endsWith("*")) name.startsWith(it.dropLast(1)) else name == it
                    }
                }
        }
    val vars = mutableMapOf("PATH" to FALLBACK_PATH)
    for ((name, value) in host + env.add) {
        if (name == "PATH" || isLoaders(name)) {
            val kept = keptEntries(name, value).joinToString(":")
            // A variable of the loader's of which nothing is left is not passed on.
            if (kept.isNotEmpty()) vars[name] = kept
        } else {
            vars[name] = value
        }
    }
    return vars
}

private fun isLoaders(name: String) = name.matches(LOADER_PATH) || name.matches(LOADER_FILES)

private fun keptEntries(name: String, value: String) = entries(name, value).first

/**
 * The entries that are kept, then the others. An empty or relative entry means the working
 * directory. glibc takes ';' in its search path too, and a space in LD_PRELOAD. It looks for a file
 * name with no slash on that path, not in the working directory, so it stays.
 */
private fun entries(name: String, value: String): Pair<List<String>, List<String>> {
    val separators =
        when {
            name.matches(LOADER_PATH) -> charArrayOf(':', ';')
            name == "LD_PRELOAD" -> charArrayOf(':', ' ')
            else -> charArrayOf(':')
        }
    val bareNameStays = name == "LD_PRELOAD" || name == "LD_AUDIT"
    return value.split(*separators).partition {
        it.startsWith("/") || (bareNameStays && it.isNotEmpty() && '/' !in it)
    }
}

private fun isExecutableFile(path: String) =
    Files.isRegularFile(Paths.get(path)) && Files.isExecutable(Paths.get(path))

private fun words(literal: String) = literal.split(Regex("\\s+")).filter { it.isNotEmpty() }

private fun toText(bytes: ByteArray) = bytes.decodeToString().replace(UNPRINTABLE, "")

private fun checkLimits(timeout: Duration, maxBytes: Int, program: String) {
    if (timeout !in Duration.ofMillis(1)..Duration.ofMillis(MAX_TIMEOUT_MS)) {
        throw invalid("timeout must be from 1 ms to $MAX_TIMEOUT_MS ms", program)
    }
    // 0 is a cap like any other.
    if (maxBytes !in 0..LARGEST_CAP) {
        throw invalid(
            "maxBytes must be a whole number that is not negative, and at most $LARGEST_CAP",
            program,
        )
    }
}

private fun invalid(detail: String, program: String = "") =
    SecureProcessException(Code.INVALID_ARGUMENT, program, detail = detail)

private fun cannotStart(program: String, errno: String? = null, detail: String? = null) =
    SecureProcessException(Code.CANNOT_START, program, errno, detail)

// Where the loader looks for the libraries of a program, and which files it pulls in, before the
// program runs a line of its own. The DYLD_ names are those of macOS.
private val LOADER_PATH = Regex("(LD_LIBRARY|DYLD_([A-Z]+_)?(LIBRARY|FRAMEWORK))_PATH")
private val LOADER_FILES = Regex("LD_PRELOAD|LD_AUDIT|DYLD_INSERT_LIBRARIES")

// String sequences (DCS, SOS, OSC, PM, APC) end at BEL, at ST or with their line, so none swallows
// the rest. Every ESC and C1 character is matched by some branch, so the text that is left cannot
// form a sequence again.
private val UNPRINTABLE =
    Regex(
        """\x1b[PX\]^_][^\x07\x1b\x9c\n]*(?:\x07|\x1b\\|\x9c)?""" +
            """|\x1b\[[0-?]*[ -/]*[@-~]""" + // CSI
            """|\x1b[ -/]*[0-~]""" + // every other escape
            """|[\x00-\x08\x0b-\x1f\x7f-\x9f]""" // control characters, except tab and newline
    )

/** Java cannot make a child lead a session, setsid(1) can. Fixed places, never the PATH. */
private val SETSID = listOf("/usr/bin/setsid", "/bin/setsid").firstOrNull(::isExecutableFile)

private val NATIVE_CHARSET = Charset.forName(System.getProperty("sun.jnu.encoding", "UTF-8"))
private const val STDERR_MAX_BYTES = 8 * 1024
private const val REST_MAX_BYTES = 1024
private const val MAX_TIMEOUT_MS = Int.MAX_VALUE.toLong()
// What is read becomes a string, which may hold no more than 1 shl 30 characters.
private const val LARGEST_CAP = 1 shl 29
/** How long a process outside the group may hold the pipes open after the child has exited. */
private const val DRAIN_MS = 2000L
/** How long what got SIGKILL has to disappear before the call returns without it. */
private const val REAP_MS = 2000L
/** How often that wait looks whether they are gone. */
private const val POLL_MS = 20L

// The PATH of every child process of run, and of a session with nothing left of its own. To glibc
// and to bash an empty PATH means the working directory, and without one bash takes the PATH it was
// built with.
private const val FALLBACK_PATH = "/usr/bin:/bin"

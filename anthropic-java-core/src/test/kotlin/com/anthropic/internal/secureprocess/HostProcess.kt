package com.anthropic.internal.secureprocess

import com.anthropic.internal.securefs.TrustedPath
import java.io.File
import java.lang.management.ManagementFactory
import java.nio.file.Files
import java.nio.file.Paths
import kotlin.concurrent.thread
import kotlin.system.exitProcess

/**
 * What a test only sees from a host process of its own: the working directory, the pid namespace
 * and the end.
 */
fun main(scenario: Array<String>) {
    val sh = ANYWHERE.at("/bin/sh")
    val cwd = TrustedPath.trust(".")
    val shell by lazy { Session(sh, Args(), Env.Exactly(emptyMap()), cwd) }
    when (scenario[0]) {
        "find" -> print(ANYWHERE.find("tool") != null)
        "exit" -> {
            // The job prints the marker, so both pids are written when the answer is here.
            shell.exchange(100, LONG) { marker ->
                """
                echo $$ > pids
                setsid /bin/sh -c "echo \$\$ >> pids; ${end(marker)} exec /bin/sleep 60" &
                """
            }
            exitProcess(0)
        }
        "killed" ->
            shell.exchange(100, LONG) { "echo $$ > pid; kill -KILL \$PPID; exec /bin/sleep 60\n" }
        "exit-during-a-start" -> {
            TestHooks.afterSpawn = { Thread.sleep(500) }
            val args = Args("-c").value("echo $$ > pid; exec /bin/sleep 60")
            thread { run(sh, args, cwd, LONG, 0, emptyMap()) }
            for (i in 1..2000) if (File("pid").length() == 0L) Thread.sleep(10)
            exitProcess(0)
        }
        "close-a-session" -> {
            // With no /proc to look at, that the job has stopped writing is what shows that it is
            // gone.
            shell.exchange(100, LONG) { marker ->
                """
                /bin/sh -c 'while :; do echo >> beat; /bin/sleep 0.02; done' &
                until [ -s beat ]; do /bin/sleep 0.02; done
                ${end(marker)}
                """
            }
            shell.close()
            val beats = File("beat").length()
            Thread.sleep(300)
            val pid = ManagementFactory.getRuntimeMXBean().name.substringBefore("@")
            val procIsOurs = Files.readSymbolicLink(Paths.get("/proc/self")).toString() == pid
            print("/proc is ours: $procIsOurs, the job writes: ${File("beat").length() > beats}")
        }
    }
}

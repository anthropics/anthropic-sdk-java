// The one way to the file system. An untrusted path is checked inside the call that uses it.
// - Confinement: no call on a Root reaches anything outside it. Against code that writes in the
//   root in the middle of a call, this holds only where the JDK has SecureDirectoryStream, as on
//   Linux.
// - Read-only directories: no call changes what the caller marked. This does not hold against such
//   code, or against whoever can rename the directory.
// - Secrets and modes: what a call creates is owner-only, whatever the umask is, but for a
//   download. A secret or config file that another user could have written is refused. Its parent
//   directories are not checked, and the root user skips the owner check. A file that is renamed
//   into place between the check and the open is not seen.
// - Bounds: a call ends and stays within its caps, but not against such code. readUncheckedFile,
//   openUploadFile and writeDownloadFile have none.
// - Terminal-safe text: what a call returns holds no character that a terminal acts on, but for the
//   path from locate.
// - Windows: it has no owners and none of these modes, so Secrets and modes does not hold. Nor does
//   Read-only directories for a path that goes through a junction.
// - New directories: each is made in Root.at's directory, which must be writable and is outside a
//   narrower root.
// - Encoding: where the system's is not UTF-8, a name or a link target that it cannot hold is
//   refused or not listed.
// - Errors: where the C library's messages are not English, most OS errors are IO with the errno
//   UNKNOWN.
package com.anthropic.internal.securefs

import com.anthropic.internal.securefs.Root.Kind
import com.anthropic.internal.securefs.Root.ReplacedFiles
import com.anthropic.internal.securefs.SecureFsException.Code
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.nio.ByteBuffer
import java.nio.channels.Channels
import java.nio.channels.FileChannel
import java.nio.channels.SeekableByteChannel
import java.nio.charset.MalformedInputException
import java.nio.file.AccessDeniedException
import java.nio.file.DirectoryIteratorException
import java.nio.file.DirectoryStream
import java.nio.file.FileAlreadyExistsException
import java.nio.file.FileSystemException
import java.nio.file.FileSystemLoopException
import java.nio.file.FileSystems
import java.nio.file.Files
import java.nio.file.InvalidPathException
import java.nio.file.LinkOption.NOFOLLOW_LINKS
import java.nio.file.NoSuchFileException
import java.nio.file.NotDirectoryException
import java.nio.file.NotLinkException
import java.nio.file.OpenOption
import java.nio.file.Path
import java.nio.file.Paths
import java.nio.file.SecureDirectoryStream
import java.nio.file.StandardCopyOption
import java.nio.file.StandardOpenOption
import java.nio.file.attribute.BasicFileAttributes
import java.nio.file.attribute.FileAttribute
import java.nio.file.attribute.FileTime
import java.nio.file.attribute.PosixFileAttributeView
import java.nio.file.attribute.PosixFileAttributes
import java.nio.file.attribute.PosixFilePermission
import java.nio.file.attribute.PosixFilePermissions
import java.security.SecureRandom
import java.text.Normalizer
import java.util.Locale
import java.util.concurrent.TimeUnit

/** @property errno The name of the OS error, such as EACCES. Only with the code IO. */
internal class SecureFsException(
    val code: Code,
    path: String,
    detail: String? = null,
    val errno: String? = null,
) :
    RuntimeException(
        buildString {
            append(code.message)
            if (errno != null) append(" ($errno)")
            append(": \"${printable(path).replace("\\", "\\\\").replace("\"", "\\\"")}\"")
            if (detail != null) append(". $detail")
        }
    ) {

    /** The path as the caller wrote it, made printable. */
    val path: String = printable(path)

    enum class Code(val message: String) {
        INVALID_PATH("not a path this module accepts"),
        ESCAPES_ROOT("path leads outside the root"),
        NOT_FOUND("no such file or directory"),
        EXISTS("already exists"),
        NOT_A_FILE("not a regular file"),
        NOT_A_DIRECTORY("not a directory"),
        READ_ONLY("inside a read-only directory"),
        TOO_LARGE("larger than the limit"),
        LIMIT_EXCEEDED("more entries or bytes than the limit"),
        INSECURE_PERMISSIONS("owner or permissions are too open"),
        IO("file system error"),
    }
}

/**
 * A location chosen by someone the program trusts. The only way to name a place that is not inside
 * a Root.
 */
internal class TrustedPath private constructor(val path: Path) : HostPath {

    /** To show to someone, or to hand to a process. */
    override val value: String = path.toString()

    /** One more name, from anyone. A link at the name is followed. */
    fun child(name: String): TrustedPath = trust(value + File.separator + parseName(name))

    companion object {

        /** States that whoever chose this string may point anywhere the process can reach. */
        fun trust(path: String): TrustedPath =
            try {
                TrustedPath(Paths.get(path).toAbsolutePath().normalize())
            } catch (e: InvalidPathException) {
                throw SecureFsException(Code.INVALID_PATH, path)
            }

        /** The value of an environment variable, trimmed. Unset or empty is null. */
        fun fromEnv(variable: String): TrustedPath? =
            TestHooks.environment(variable)
                ?.trim(' ', '\t', '\r', '\n')
                ?.takeIf { it.isNotEmpty() }
                ?.let(::trust)

        fun home(): TrustedPath {
            val home = System.getProperty("user.home")
            // The JDK says "?" where it cannot tell.
            if (!Paths.get(home).isAbsolute) {
                throw SecureFsException(Code.INVALID_PATH, "~", "the home directory is not known")
            }
            return trust(home)
        }
    }
}

/**
 * A directory that untrusted paths cannot leave. A path is relative and from anyone, and "" is the
 * root.
 */
internal open class Root(protected val state: State) {

    /**
     * A replaced file keeps its mode, for a tree that people edit too, or becomes 0600. A new file
     * is owner-only.
     */
    enum class ReplacedFiles {
        KEEP_PERMISSIONS,
        OWNER_ONLY,
    }

    enum class Kind {
        FILE,
        DIR,
        LINK,
        OTHER,
    }

    /** @property ctimeNs The modification time on Windows, where Java has no change time. */
    open class Stat(status: Status, val ctimeNs: Long) {
        val kind: Kind = status.kind
        val size: Long = status.size
        val mtimeNs: Long = status.mtimeNs
        val executable: Boolean = PosixFilePermission.OWNER_EXECUTE in status.mode
    }

    class Entry(val path: String, status: Status, ctimeNs: Long) : Stat(status, ctimeNs)

    data class Located(val root: Root, val path: String)

    /**
     * SKIP_NAMES passes over a name that cannot be handed back. SKIP also passes over what the OS
     * does not show.
     */
    enum class IfUnlistable {
        SKIP,
        SKIP_NAMES,
        REFUSE,
    }

    enum class Verdict {
        CONTINUE,
        SKIP,
        STOP,
    }

    class OpenFile(val size: Long, val content: InputStream)

    enum class IfExists {
        REPLACE,
        REFUSE,
    }

    sealed class TreeEntry(val path: String) {
        class Dir(path: String) : TreeEntry(path)

        class File(path: String, val executable: Boolean, val content: ByteArray) : TreeEntry(path)
    }

    companion object {

        /**
         * The directory at a trusted path. Links on the way are followed, so no untrusted party may
         * write on the way.
         */
        fun at(dir: TrustedPath, replacedFiles: ReplacedFiles): Root =
            Root(State(dir, replacedFiles))

        /**
         * The same, created owner-only with any missing parents. One that is there is taken as it
         * is, owner and mode too.
         */
        fun ensure(dir: TrustedPath, replacedFiles: ReplacedFiles): Root {
            try {
                // Before Java 20 createDirectories refuses a link to a directory.
                if (!Files.isDirectory(dir.path)) {
                    Files.createDirectories(dir.path, *created(DIR_MODE))
                }
            } catch (e: IOException) {
                // Something that is no directory is there or on the way. Which errno says so
                // differs between runtimes.
                if (errnoOf(e) in setOf("EEXIST", "ENOENT", "ELOOP")) {
                    throw SecureFsException(Code.NOT_A_DIRECTORY, dir.value)
                }
                throw translate(e, dir.value)
            }
            return at(dir, replacedFiles)
        }

        /**
         * The first of [dirs] that holds [path], and the way from there. A relative path starts at
         * the first.
         */
        fun locate(dirs: List<TrustedPath>, path: String, replacedFiles: ReplacedFiles): Located {
            val start = if (dirs.isEmpty() || File(path).isAbsolute) "" else "${dirs[0].value}/"
            val names = mutableListOf<String>()
            for (part in splitPath(start + path)) {
                if (part != "..") names.add(part) else names.removeLastOrNull()
            }
            for (dir in dirs) {
                val real =
                    try {
                        dir.path.toRealPath()
                    } catch (e: IOException) {
                        // Then only as it was written.
                        dir.path
                    }
                for (top in listOf(dir.path, real)) {
                    val prefix = splitPath(top.toString())
                    if (names.startsWith(prefix)) {
                        return Located(
                            at(dir, replacedFiles),
                            names.drop(prefix.size).joinToString("/"),
                        )
                    }
                }
            }
            throw SecureFsException(Code.ESCAPES_ROOT, path)
        }
    }

    /** The whole file, or null if there is none. */
    fun read(path: String, maxBytes: Long?): ByteArray? = ifThere {
        withFile(path) { Channels.newInputStream(it).readCapped(maxBytes, path) }
    }

    /** The file as a stream, or null if there is none. It is closed when [use] ends. */
    fun <T : Any> readStream(path: String, use: (OpenFile) -> T): T? {
        // A not-found that use itself throws does not mean that there is no file.
        var opened = false
        return try {
            withFile(path) {
                opened = true
                use(OpenFile(it.size(), Channels.newInputStream(it)))
            }
        } catch (e: SecureFsException) {
            if (opened || !e.isAbsent) throw e
            null
        }
    }

    /** What is at the path, or null if nothing is. The kind is never LINK. */
    fun stat(path: String): Stat? = ifThere {
        state.lookup(parsePath(path), path, followLeaf = true) { (dir, leaf) ->
            dir.withTimes(leaf ?: Paths.get("."), ::Stat)
        }
    }

    /**
     * Calls [visit] for every entry below [path], sorted, parents first. Links are reported and
     * never entered. [visit] can return SKIP to stay out of a directory, or STOP. A directory more
     * than 128 levels down is refused.
     *
     * @param maxEntries How many entries the call may list in all.
     * @param maxDepth 1 lists the directory itself. null is the whole tree.
     */
    fun walk(
        path: String,
        ifUnlistable: IfUnlistable,
        maxEntries: Long?,
        maxDepth: Int?,
        visit: (Entry) -> Verdict,
    ) {
        var entriesLeft = maxEntries ?: Long.MAX_VALUE

        // An entry that was removed since it was listed is not a gap in the listing.
        val gone = { e: IOException ->
            if (ifUnlistable == IfUnlistable.SKIP || e is NoSuchFileException) null else throw e
        }

        // False: the caller said stop.
        fun descend(dir: Dir, prefix: String, depth: Int): Boolean {
            try {
                val listed = mutableListOf<Path>()
                try {
                    dir.list { name ->
                        val text = name.toString()
                        when {
                            TEMP_NAME.matches(text) -> {}
                            // Only names that the other methods would take back, and that mean the
                            // same file when they do.
                            name.isText() && nameProblem(text, WINDOWS) == null -> {
                                if (--entriesLeft < 0) {
                                    throw SecureFsException(Code.LIMIT_EXCEEDED, path)
                                }
                                listed.add(name)
                            }
                            ifUnlistable == IfUnlistable.REFUSE ->
                                throw SecureFsException(
                                    Code.INVALID_PATH,
                                    path,
                                    "the directory has a name that cannot be listed",
                                )
                        }
                    }
                } catch (e: IOException) {
                    // The portable lookup only finds out here that a directory cannot be opened.
                    if (depth == 1) throw e
                    gone(e)
                    return true
                }
                // A Path compares by its bytes, which is also by code point. A String goes by
                // UTF-16 units.
                for (name in listed.sorted()) {
                    val at = if (prefix.isEmpty()) name.toString() else "$prefix/$name"
                    val entry =
                        try {
                            dir.withTimes(name) { status, ctimeNs -> Entry(at, status, ctimeNs) }
                        } catch (e: IOException) {
                            gone(e)
                        } ?: continue
                    val verdict = visit(entry)
                    if (verdict == Verdict.STOP) return false
                    if (
                        entry.kind != Kind.DIR ||
                            verdict == Verdict.SKIP ||
                            depth >= (maxDepth ?: Int.MAX_VALUE)
                    ) {
                        continue
                    }
                    if (depth > MAX_LEVELS) throw SecureFsException(Code.INVALID_PATH, path)
                    val child =
                        try {
                            dir.openDir(name)
                        } catch (e: IOException) {
                            gone(e)
                        } ?: continue
                    if (!descend(child, at, depth + 1)) return false
                }
                return true
            } finally {
                quietly(dir::close)
            }
        }

        val names = parsePath(path)
        state.lookup(names, path, followLeaf = true) { found ->
            descend(found.openLeafDir(path), names.joinToString("/"), 1)
        }
    }

    /** Creates the file. If one is there already, REPLACE swaps it atomically and REFUSE throws. */
    fun write(path: String, data: ByteArray, ifExists: IfExists) =
        write(path, data.inputStream(), maxBytes = null, ifExists)

    /**
     * A write that is refused before it starts never touches the stream, so the caller closes it.
     */
    fun write(path: String, data: InputStream, maxBytes: Long?, ifExists: IfExists) {
        val replace = ifExists == IfExists.REPLACE
        state.lookup(
            parsePath(path),
            path,
            followLeaf = replace,
            makeParents = true,
            changes = true,
        ) { (dir, leaf) ->
            if (leaf == null) {
                throw SecureFsException(if (replace) Code.NOT_A_FILE else Code.EXISTS, path)
            }
            val existing = dir.statusIfThere(leaf)
            if (existing != null && !replace) throw SecureFsException(Code.EXISTS, path)
            if (existing != null && existing.kind != Kind.FILE) {
                throw SecureFsException(Code.NOT_A_FILE, path)
            }
            val mode =
                if (existing != null && state.replacedFiles == ReplacedFiles.KEEP_PERMISSIONS) {
                    existing.mode
                } else {
                    FILE_MODE
                }
            if (replace) dir.writeViaTemp(leaf, mode, data, path, maxBytes)
            else dir.writeExclusive(leaf, mode, data, path, maxBytes)
        }
    }

    /** Removes a file or a link. */
    fun remove(path: String) =
        withEntry(path) { dir, leaf ->
            if (dir.status(leaf).kind == Kind.DIR) throw SecureFsException(Code.NOT_A_FILE, path)
            dir.delete(leaf)
        }

    /**
     * Removes what is at the path, with everything in it. Nothing there is no failure. Links are
     * removed, not entered. The root itself is refused, and so is a directory more than 128 levels
     * down.
     */
    fun removeTree(path: String) {
        try {
            withEntry(path) { dir, leaf -> dir.removeEntry(leaf) }
        } catch (e: SecureFsException) {
            if (e.code != Code.NOT_FOUND) throw e
        }
    }

    /** Moves a file or directory. Refuses if the destination exists. */
    fun rename(from: String, to: String) =
        withEntry(from) { dir, leaf ->
            dir.status(leaf)
            state.lookup(parsePath(to), to, makeParents = true, changes = true) { target ->
                if (target.leaf == null || target.dir.statusIfThere(target.leaf) != null) {
                    throw SecureFsException(Code.EXISTS, to)
                }
                dir.move(leaf, target.dir, target.leaf)
            }
        }

    /**
     * Writes a whole directory in this one, or nothing. One name, from anyone. Refuses if it exists
     * at the start.
     *
     * @param maxEntries Counts what the call creates, not what is handed in.
     */
    fun writeTree(
        name: String,
        entries: Iterable<TreeEntry>,
        maxEntries: Long?,
        maxTotalBytes: Long?,
    ): OwnedRoot {
        var entriesLeft = maxEntries ?: Long.MAX_VALUE
        fun count() {
            if (--entriesLeft < 0) throw SecureFsException(Code.LIMIT_EXCEEDED, name)
        }
        val budget = Budget(maxTotalBytes ?: Long.MAX_VALUE)
        // The parent stays open throughout, so that the last step and the removal after a failure
        // reach the same directory.
        val floor =
            state.lookup(listOf(parseName(name)), name, changes = true) { (dir, _, names) ->
                val leaf = Paths.get(name)
                if (dir.statusIfThere(leaf) != null) throw SecureFsException(Code.EXISTS, name)
                val tempName = tempName()
                val temp = Paths.get(tempName)
                dir.makeDirectory(temp)
                try {
                    val staged = state.copy(floor = names.dropLast(1) + tempName)
                    for (entry in entries) {
                        staged.lookup(
                            parsePath(entry.path),
                            entry.path,
                            makeParents = true,
                            onMkdir = ::count,
                        ) { at ->
                            if (at.leaf == null) {
                                throw SecureFsException(Code.INVALID_PATH, entry.path)
                            }
                            when (entry) {
                                is TreeEntry.Dir -> if (at.dir.makeMissing(at.leaf)) count()
                                is TreeEntry.File -> {
                                    count()
                                    at.dir.writeExclusive(
                                        at.leaf,
                                        if (entry.executable) EXECUTABLE_MODE else FILE_MODE,
                                        entry.content.inputStream(),
                                        entry.path,
                                        common = budget,
                                    )
                                }
                            }
                        }
                    }
                    dir.move(temp, dir, leaf)
                } catch (e: Exception) {
                    quietly { dir.removeEntry(temp) }
                    throw e
                }
                names
            }
        return OwnedRoot(state.copy(floor = floor, replacedFiles = ReplacedFiles.OWNER_ONLY))
    }

    /**
     * A narrower root at a directory in this one, created if it is missing. One name, from anyone,
     * and never a path.
     */
    fun ensureRoot(name: String): Root {
        parseName(name)
        val floor =
            try {
                state.lookup(listOf(name), name, followLeaf = true) { found ->
                    quietly(found.openLeafDir(name)::close)
                    found.names
                }
            } catch (e: SecureFsException) {
                if (e.code != Code.NOT_FOUND) throw e
                // The extra name is never touched: it makes the directory itself one of the parents
                // to create.
                state.lookup(listOf(name, tempName()), name, makeParents = true, changes = true) {
                    it.names.dropLast(1)
                }
            }
        return Root(state.copy(floor = floor))
    }

    /**
     * A new directory in this one. Refuses if anything is already there. One name, like ensureRoot.
     */
    fun createRoot(name: String): OwnedRoot {
        val floor =
            state.lookup(listOf(parseName(name)), name, changes = true) { (dir, _, names) ->
                dir.makeDirectory(Paths.get(name))
                names
            }
        return OwnedRoot(state.copy(floor = floor, replacedFiles = ReplacedFiles.OWNER_ONLY))
    }

    /**
     * The same root, refusing every change under these directories, by any path or link. Touches
     * nothing.
     */
    fun withReadOnly(dirs: List<TrustedPath>): Root =
        Root(state.copy(readOnly = state.readOnly + dirs))

    /**
     * Where something inside this root is on the host, for a process to be spawned on it. The
     * process looks the path up again, so what was checked here holds for this instant only.
     */
    fun pathForSubprocess(path: String): SubprocessPath =
        state.lookup(parsePath(path), path, followLeaf = true) { (dir, leaf, names) ->
            dir.status(leaf ?: Paths.get("."))
            CheckedPath(names.fold(state.top.path.toRealPath(), Path::resolve).toString())
        }

    private fun <T> withFile(path: String, read: (SeekableByteChannel) -> T): T =
        state.lookup(parsePath(path), path, followLeaf = true) { (dir, leaf) ->
            // Java cannot open without blocking, so a fifo has to be noticed before the open.
            if (leaf == null || dir.status(leaf).kind != Kind.FILE) {
                throw SecureFsException(Code.NOT_A_FILE, path)
            }
            dir.openFile(leaf).use(read)
        }

    /** For a call that removes or moves what is at the path. The root itself is refused. */
    private fun withEntry(path: String, use: (dir: Dir, leaf: Path) -> Unit) =
        state.lookup(parsePath(path), path, changes = true) { (dir, leaf) ->
            if (leaf == null) throw SecureFsException(Code.INVALID_PATH, path)
            use(dir, leaf)
        }
}

/** A root this process created. Only such a root can delete itself. */
internal class OwnedRoot(state: State) : Root(state) {

    /** Removes the directory and everything in it. */
    fun destroy() {
        val name = state.floor.last()
        val parent = state.copy(floor = state.floor.dropLast(1))
        ifThere {
            parent.lookup(listOf(name), "", changes = true) { (dir) ->
                val leaf = Paths.get(name)
                if (dir.status(leaf).kind != Kind.DIR) {
                    throw SecureFsException(Code.NOT_A_DIRECTORY, "")
                }
                dir.removeEntry(leaf)
            }
        }
    }
}

/**
 * Where something in a Root is on the host, for a process. Its name may come from anyone, so it is
 * no TrustedPath. Sealed, so that nothing but a Root makes one from a string.
 */
internal sealed class SubprocessPath(override val value: String) : HostPath

private class CheckedPath(value: String) : SubprocessPath(value)

/** What the process module takes as a working directory or an argument. */
internal sealed interface HostPath {
    val value: String
}

/**
 * A secret this program wrote, or null if there is none. Refused if anyone else can read or write
 * it.
 */
@JvmSynthetic
internal fun readSecretFile(path: TrustedPath): ByteArray? =
    readChecked(path, forbidden = 0b000_111_111, fix = "chmod 600")

/**
 * A file that decides where secrets go, or null if there is none. Refused if anyone else can change
 * it.
 */
@JvmSynthetic
internal fun readConfigFile(path: TrustedPath): ByteArray? =
    readChecked(path, forbidden = 0b000_010_010, fix = "chmod go-w")

/**
 * No checks and no caps. For a file that someone else puts in place and rotates, such as a
 * projected token.
 */
@JvmSynthetic
internal fun readUncheckedFile(path: TrustedPath): ByteArray? = ifThere {
    translating(path.value) { Files.readAllBytes(path.path) }
}

/**
 * Owner-only from the first instant, replaced atomically. Missing parents are owner-only. A link
 * there is replaced.
 */
@JvmSynthetic
internal fun writeSecretFile(path: TrustedPath, data: ByteArray) {
    val parent = TrustedPath.trust(path.path.parent.toString())
    val name = path.path.fileName.toString()
    Root.ensure(parent, ReplacedFiles.OWNER_ONLY)
    State(parent, ReplacedFiles.OWNER_ONLY).lookup(listOf(name), path.value) { (dir) ->
        dir.writeViaTemp(Paths.get(name), FILE_MODE, data.inputStream(), path.value)
        // So that the rename itself is on disk after a crash. Best effort: not every file system
        // allows it.
        quietly { FileChannel.open(parent.path).use { it.force(true) } }
    }
}

/** A file to send, read-only. The errors are the JDK's own. The caller closes it. */
@JvmSynthetic
internal fun openUploadFile(path: TrustedPath): SeekableByteChannel =
    Files.newByteChannel(path.path)

/**
 * A response to save, written in place. A new file gets what the umask leaves of 0666. The errors
 * are the JDK's own.
 */
@JvmSynthetic
internal fun writeDownloadFile(path: TrustedPath, data: InputStream, ifExists: Root.IfExists) {
    val out =
        when (ifExists) {
            Root.IfExists.REPLACE -> Files.newOutputStream(path.path)
            Root.IfExists.REFUSE -> Files.newOutputStream(path.path, StandardOpenOption.CREATE_NEW)
        }
    out.use { data.copyTo(it, CHUNK_BYTES) }
}

/**
 * Where a trusted path leads, then where each link on the way sits. Missing names are kept as
 * written.
 */
@JvmSynthetic
internal fun resolveTrusted(path: String): List<String> =
    translating(path) { walkTrusted(Paths.get(path)).places.map { it.toString() } }

/**
 * Whether a resolved host path is inside one of the directories. For the process module, so that
 * both fold alike.
 */
@JvmSynthetic
internal fun insideAny(dirs: List<TrustedPath>): (String) -> Boolean {
    val prefixes = dirs.map { foldNames(splitPath(resolveTrusted(it.value).first())) }
    return { resolved ->
        val names = foldNames(splitPath(resolved))
        prefixes.any { names.startsWith(it) }
    }
}

/**
 * One spelling for the names that some file system takes for one entry. Only for refusing: it folds
 * too much.
 */
@JvmSynthetic
internal fun foldName(name: String, windows: Boolean): String {
    // Lower case alone keeps the long s, the dotless i and the final sigma apart, upper case alone
    // the capital sharp s.
    val folded =
        Normalizer.normalize(name.replace(HFS_IGNORED, ""), Normalizer.Form.NFD)
            .lowercase()
            .uppercase()
            .lowercase()
    return if (windows) folded.substringBefore(':').trimEnd('.', ' ') else folded
}

private fun foldNames(names: List<String>): List<String> = names.map { foldName(it, WINDOWS) }

/** Why a name from untrusted input is refused, or null. */
@JvmSynthetic
internal fun nameProblem(name: String, windows: Boolean): String? =
    when {
        // Half a surrogate pair has no UTF-8 form, so no file can have the name.
        UNPRINTABLE.containsMatchIn(name) -> "the name has a character that cannot be shown"
        // What a listing leaves out, no input can name. Or an archive could plant what nobody sees.
        TEMP_NAME.matches(name) -> "the name is reserved for temporary files"
        windows && WINDOWS_ALIAS.containsMatchIn(name) ->
            "Windows takes the name for another file or for a device"
        else -> null
    }

private fun checkName(name: String, shown: String) {
    nameProblem(name, WINDOWS)?.let { throw SecureFsException(Code.INVALID_PATH, shown, it) }
}

/** A relative path, as a list of names. The empty list is the root itself. */
private fun parsePath(path: String): List<String> {
    if (path.toByteArray().size > MAX_PATH_BYTES) {
        throw SecureFsException(Code.INVALID_PATH, path, "the path is too long")
    }
    if (path.indexOfAny(SEPARATORS) == 0) {
        throw SecureFsException(Code.INVALID_PATH, path, "the path must be relative")
    }
    val names = mutableListOf<String>()
    for (part in splitPath(path)) {
        // Collapsed before lookup, as Path.normalize does: a/../b is b, whatever a is.
        if (part != "..") names.add(part)
        else names.removeLastOrNull() ?: throw SecureFsException(Code.ESCAPES_ROOT, path)
    }
    if (names.size > MAX_LEVELS) {
        throw SecureFsException(Code.INVALID_PATH, path, "the path is too long")
    }
    names.forEach { checkName(it, path) }
    return names
}

private fun parseName(name: String): String {
    if (name in setOf("", ".", "..") || name.indexOfAny(SEPARATORS) >= 0) {
        throw SecureFsException(Code.INVALID_PATH, name, "one file name is expected")
    }
    checkName(name, name)
    return name
}

// GraalVM refuses to build a native image that holds a SecureRandom, so it is no top-level value.
private fun tempName(): String =
    ".secure-fs-tmp-%016x".format(Locale.ROOT, SecureRandom().nextLong())

private fun List<String>.startsWith(prefix: List<String>): Boolean = take(prefix.size) == prefix

private fun splitPath(path: String): List<String> =
    path.split(*SEPARATORS).filter { it.isNotEmpty() && it != "." }

/** One name, for the OS. Where the locale is not UTF-8, Java has no bytes for some names. */
private fun nameOf(name: String, shown: String): Path =
    try {
        Paths.get(name)
    } catch (e: InvalidPathException) {
        throw SecureFsException(
            Code.INVALID_PATH,
            shown,
            "the name cannot be written in this system's encoding",
        )
    }

/**
 * False for bytes that are not valid in the system's encoding: their text is another name, or none.
 */
private fun Path.isText(): Boolean =
    try {
        // Such bytes are U+FFFD in the text. Asked first: a link's target can end in a separator,
        // which get drops.
        '\ufffd' !in toString() || Paths.get(toString()) == this
    } catch (e: InvalidPathException) {
        false
    }

/**
 * What a root is: a trusted directory, and the real names from there down to the root. Nothing is
 * held open.
 */
internal data class State(
    val top: TrustedPath,
    val replacedFiles: ReplacedFiles,
    val floor: List<String> = emptyList(),
    val readOnly: List<TrustedPath> = emptyList(),
)

/**
 * @property leaf null for the root itself.
 * @property names The real names from the top, after every link was resolved.
 */
private data class Found(val dir: Dir, val leaf: Path?, val names: List<String>)

/** Looks names up one at a time below the root and hands over the open parent of the last one. */
private fun <T> State.lookup(
    names: List<String>,
    shown: String,
    followLeaf: Boolean = false,
    makeParents: Boolean = false,
    changes: Boolean = false,
    onMkdir: () -> Unit = {},
    use: (Found) -> T,
): T {
    val guard = if (changes && readOnly.isNotEmpty()) readOnlyGuard(shown) else null
    val parts = (floor + names).toMutableList()
    var links = 0
    var steps = 0
    restart@ while (true) {
        // -1 until the top is open.
        var i = -1
        try {
            var dir = openTop(top.path)
            try {
                i = 0
                while (i < parts.size) {
                    val part = parts[i]
                    if (++steps > MAX_STEPS) throw SecureFsException(Code.ESCAPES_ROOT, shown)
                    // Only a link's target has '..'. What comes before it is real, so dropping one
                    // name is what the OS does.
                    if (part == "..") {
                        if (i <= floor.size) throw SecureFsException(Code.ESCAPES_ROOT, shown)
                        parts.subList(i - 1, i + 1).clear()
                        continue@restart
                    }
                    // Everything before position i is real by the time this runs, so the comparison
                    // is on real names.
                    val name = nameOf(part, shown)
                    guard?.invoke(parts.subList(0, i + 1), dir.statusIfThere(name), false)
                    val isLeaf = i == parts.lastIndex && i >= floor.size
                    if (isLeaf && !followLeaf) break
                    if (makeParents && !isLeaf && i >= floor.size && dir.makeMissing(name)) {
                        onMkdir()
                    }
                    val child = if (isLeaf) null else dir.openDir(name)
                    if (child == null) {
                        val link = dir.readLink(name)
                        if (link == null && isLeaf) break
                        // It was a link a moment ago and is none now.
                        if (link == null) throw NotDirectoryException(null)
                        // Not isAbsolute: Windows has forms that have a root and are not absolute.
                        if (i < floor.size || ++links > MAX_LINKS || link.root != null) {
                            throw SecureFsException(Code.ESCAPES_ROOT, shown)
                        }
                        val target = splitPath(link.toString())
                        target.forEach { if (it != "..") checkName(it, shown) }
                        parts.removeAt(i)
                        parts.addAll(i, target)
                        continue@restart
                    }
                    quietly(dir::close)
                    dir = child
                    i++
                }
                val leaf = if (parts.size > floor.size) nameOf(parts.last(), shown) else null
                guard?.invoke(parts, dir.statusIfThere(leaf ?: Paths.get(".")), true)
                return use(Found(dir, leaf, parts))
            } finally {
                quietly(dir::close)
            }
        } catch (e: IOException) {
            if (errnoOf(e) == "ENOTDIR" && i < floor.size) {
                throw SecureFsException(Code.NOT_A_DIRECTORY, "", "the root is not a directory")
            }
            throw translate(e, shown)
        }
    }
}

private fun Found.openLeafDir(shown: String): Dir =
    // For the root itself a second handle, because the caller closes what it is given.
    dir.openDir(leaf ?: Paths.get(".")) ?: throw SecureFsException(Code.ESCAPES_ROOT, shown)

private fun openTop(top: Path): Dir {
    // Looked at first: the open below waits for a writer if it is given a fifo.
    if (!Files.readAttributes(top, BasicFileAttributes::class.java).isDirectory) {
        throw NotDirectoryException(null)
    }
    val stream = if (TestHooks.anchoring) Files.newDirectoryStream(top) else null
    if (stream is SecureDirectoryStream) return TestHooks.wrap(AnchoredDir(stream, top, top))
    stream?.close()
    return TestHooks.wrap(PlainDir(top))
}

/** For this module's tests only. */
internal object TestHooks {

    /** A JVM cannot change its own environment. */
    var environment: (String) -> String? = System::getenv

    /** false forces the portable lookup. */
    var anchoring: Boolean = true

    /** What stands in front of a lookup's first directory, to run code before a call. */
    var wrap: (Dir) -> Dir = { it }

    var uid: () -> UInt = ::effectiveUid
}

/**
 * A directory reached during a lookup. Every operation on an entry goes through it, by the entry's
 * name. A name is a Path, which keeps the bytes of a name that is not valid UTF-8. Only deleting
 * meets one.
 */
internal interface Dir : Closeable {

    /**
     * Where the directory was when reached. The anchored lookup uses it where Java has no call by
     * descriptor.
     */
    val path: Path

    fun status(name: Path): Status

    /** null if nothing has the name. */
    fun statusIfThere(name: Path): Status? =
        try {
            status(name)
        } catch (e: NoSuchFileException) {
            null
        }

    /**
     * Never follows a link. Only for what was looked at and is a directory: given a fifo, Java
     * waits for a writer.
     */
    fun child(name: Path): Dir

    /** Owner-only. Refuses if anything has the name. */
    fun makeDirectory(name: Path)

    /** Never follows a link. */
    fun openFile(name: Path): SeekableByteChannel

    /** Owner-only. Refuses if anything has the name. */
    fun createFile(name: Path): SeekableByteChannel

    /** Here and not at its one caller, so that a test can let it fail. */
    fun syncFile(channel: SeekableByteChannel) {
        if (channel is FileChannel) channel.force(true)
    }

    fun setMode(name: Path, mode: Set<PosixFilePermission>)

    fun delete(name: Path)

    fun deleteDirectory(name: Path)

    /** rename(2): replaces a file, or an empty directory. */
    fun move(name: Path, to: Dir, toName: Path)

    /**
     * The names, one at a time, so that a caller who throws takes no more of them from the OS. Once
     * per Dir.
     */
    fun list(each: (Path) -> Unit)

    /**
     * The link's target, or null if no link has the name. There is no readlinkat, so it is read by
     * path.
     */
    fun readLink(name: Path): Path? = linkTarget(path.resolve(name))

    /**
     * By path, because only the "unix" view has the change time. null if the file there is not the
     * one of [status].
     */
    fun ctimeNs(name: Path, status: Status): Long? {
        if (!POSIX) return status.mtimeNs
        return try {
            val found: Map<String, Any> =
                Files.readAttributes(path.resolve(name), "unix:ctime,fileKey", NOFOLLOW_LINKS)
            (found.getValue("ctime") as FileTime).to(TimeUnit.NANOSECONDS).takeIf {
                found["fileKey"] == status.key
            }
        } catch (e: NoSuchFileException) {
            // Nothing at the path says as little about the directory as another file does.
            null
        }
    }
}

/** What lstat tells about an entry. */
internal class Status(found: BasicFileAttributes) {
    val kind: Kind =
        when {
            // A Windows junction is a directory that is also "other". It counts as a link without a
            // target.
            found.isSymbolicLink || (found.isDirectory && found.isOther) -> Kind.LINK
            found.isRegularFile -> Kind.FILE
            found.isDirectory -> Kind.DIR
            else -> Kind.OTHER
        }
    val size: Long = found.size()
    val mtimeNs: Long = found.lastModifiedTime().to(TimeUnit.NANOSECONDS)
    val mode: Set<PosixFilePermission> = (found as? PosixFileAttributes)?.permissions().orEmpty()

    /** Device and inode number: equal for the same file and for no other. null on Windows. */
    val key: Any? = found.fileKey()
}

/**
 * SecureDirectoryStream: names resolve against an open descriptor, so a swapped parent cannot
 * redirect them.
 *
 * @property top The trusted directory the lookup started from.
 */
private class AnchoredDir(
    private val stream: SecureDirectoryStream<Path>,
    override val path: Path,
    private val top: Path,
) : Dir {

    override fun status(name: Path) = Status(view(name).readAttributes())

    override fun child(name: Path) =
        AnchoredDir(stream.newDirectoryStream(name, NOFOLLOW_LINKS), path.resolve(name), top)

    /**
     * There is no mkdirat: it is made in the top, which must be writable and on the same mount, and
     * moved here.
     */
    override fun makeDirectory(name: Path) {
        // A move replaces an empty directory, so no other thread may make it between the look and
        // the move.
        synchronized(AnchoredDir::class.java) {
            if (statusIfThere(name) != null) throw FileAlreadyExistsException(null)
            val temp = top.resolve(tempName())
            Files.createDirectory(temp, *created(DIR_MODE))
            try {
                // The source is an absolute path, so the OS does not look at the descriptor on that
                // side.
                stream.move(temp, stream, name)
            } catch (e: IOException) {
                quietly { Files.deleteIfExists(temp) }
                throw e
            }
        }
    }

    override fun openFile(name: Path): SeekableByteChannel = stream.newByteChannel(name, READ)

    override fun createFile(name: Path): SeekableByteChannel =
        stream.newByteChannel(name, CREATE, *created(FILE_MODE))

    override fun setMode(name: Path, mode: Set<PosixFilePermission>) =
        view(name).setPermissions(mode)

    override fun delete(name: Path) = stream.deleteFile(name)

    override fun deleteDirectory(name: Path) = stream.deleteDirectory(name)

    override fun move(name: Path, to: Dir, toName: Path) =
        stream.move(name, (to as AnchoredDir).stream, toName)

    override fun list(each: (Path) -> Unit) = stream.forEachName(each)

    override fun close() = stream.close()

    private fun view(name: Path): PosixFileAttributeView =
        stream.getFileAttributeView(name, PosixFileAttributeView::class.java, NOFOLLOW_LINKS)
}

/** Everywhere else: names resolve against a path whose components were each looked at. */
private class PlainDir(override val path: Path) : Dir {

    override fun status(name: Path) =
        Status(
            Files.readAttributes(
                path.resolve(name),
                if (POSIX) PosixFileAttributes::class.java else BasicFileAttributes::class.java,
                NOFOLLOW_LINKS,
            )
        )

    override fun child(name: Path) = PlainDir(path.resolve(name))

    override fun makeDirectory(name: Path) {
        Files.createDirectory(path.resolve(name), *created(DIR_MODE))
    }

    override fun openFile(name: Path): SeekableByteChannel =
        Files.newByteChannel(path.resolve(name), READ)

    override fun createFile(name: Path): SeekableByteChannel =
        Files.newByteChannel(path.resolve(name), CREATE, *created(FILE_MODE))

    override fun setMode(name: Path, mode: Set<PosixFilePermission>) {
        if (POSIX) {
            Files.getFileAttributeView(
                    path.resolve(name),
                    PosixFileAttributeView::class.java,
                    NOFOLLOW_LINKS,
                )
                .setPermissions(mode)
        }
    }

    override fun delete(name: Path) = Files.delete(path.resolve(name))

    override fun deleteDirectory(name: Path) = Files.delete(path.resolve(name))

    override fun move(name: Path, to: Dir, toName: Path) {
        Files.move(path.resolve(name), to.path.resolve(toName), StandardCopyOption.ATOMIC_MOVE)
    }

    override fun list(each: (Path) -> Unit) =
        Files.newDirectoryStream(path).use { it.forEachName(each) }

    override fun close() {}
}

private fun created(mode: Set<PosixFilePermission>): Array<FileAttribute<*>> =
    if (POSIX) arrayOf(PosixFilePermissions.asFileAttribute(mode)) else emptyArray()

private fun DirectoryStream<Path>.forEachName(each: (Path) -> Unit) {
    try {
        forEach { each(it.fileName) }
    } catch (e: DirectoryIteratorException) {
        throw checkNotNull(e.cause)
    }
}

/** null if the entry is a link. */
private fun Dir.openDir(name: Path): Dir? =
    when (status(name).kind) {
        Kind.LINK -> null
        Kind.DIR -> child(name)
        else -> throw NotDirectoryException(null)
    }

/** False: something has the name already. */
private fun Dir.makeMissing(name: Path): Boolean =
    try {
        makeDirectory(name)
        true
    } catch (e: FileAlreadyExistsException) {
        false
    }

/** null: no link is there. */
private fun linkTarget(path: Path): Path? {
    val target =
        try {
            Files.readSymbolicLink(path)
        } catch (e: NotLinkException) {
            return null
        } catch (e: IOException) {
            if (errnoOf(e) in setOf("ENOENT", "ENOTDIR")) return null
            throw e
        }
    // In a string, bytes that are not UTF-8 are U+FFFD, which names another entry.
    if (!target.isText()) throw MalformedInputException(0)
    return target
}

/**
 * @property places What resolveTrusted returns.
 * @property ups Each '..' on the way, as an entry of the directory it steps out of. Moving that
 *   directory moves the path.
 */
private data class Walked(val places: List<Path>, val ups: List<Path>)

private fun walkTrusted(path: Path): Walked {
    val links = mutableListOf<Path>()
    val ups = mutableListOf<Path>()
    var at = path.root
    val rest = ArrayDeque(namesOf(path))
    var steps = 0
    while (rest.isNotEmpty()) {
        if (++steps > MAX_STEPS) throw FileSystemLoopException(null)
        val name = rest.removeFirst()
        // normalize steps up for '..'. A link's target can contain it, and so can a path that is
        // handed over as written.
        val next = at.resolve(name).normalize()
        if (name == "..") ups.add(at.resolve(name))
        val target = if (name == "..") null else linkTarget(next)
        if (target == null) {
            at = next
            continue
        }
        links.add(next)
        if (links.size > MAX_TRUSTED_LINKS) throw FileSystemLoopException(null)
        if (target.isAbsolute) at = target.root
        rest.addAll(0, if (target.isAbsolute) namesOf(target) else splitPath(target.toString()))
    }
    return Walked(listOf(at) + links, ups)
}

/**
 * The names after the root, as written. relativize drops a '..' with the name before it, which can
 * be a link.
 */
private fun namesOf(path: Path): List<String> =
    splitPath(path.toString().removePrefix(path.root.toString()))

/**
 * Refuses an entry, with its names counted from the top, that is inside a read-only directory.
 * whole: or that contains one. Both sides are resolved first. Every link and every '..' that a
 * read-only path goes through is read-only too.
 */
private fun State.readOnlyGuard(
    shown: String
): (names: List<String>, entry: Status?, whole: Boolean) -> Unit {
    // Some disks give an entry a second name, such as the short names of a Windows disk on Linux.
    // So an entry counts under the names of the first path that led to it. Windows itself has no
    // such names left: parsePath refuses them.
    val known = mutableMapOf<Any, List<String>>()
    fun enter(parent: List<String>, name: String, key: Any?): List<String> {
        val names = parent + foldNames(listOf(name))
        return if (key == null) names else known.getOrPut(key) { names }
    }
    val namesAt = mutableMapOf<Path, List<String>>()
    fun namesOf(path: Path): List<String> {
        val up = path.parent ?: return foldNames(splitPath(path.toString()))
        return namesAt[path]
            ?: enter(namesOf(up), path.fileName.toString(), keyOf(path)).also { namesAt[path] = it }
    }
    val start: List<String>
    val dirs = mutableListOf<List<String>>()
    try {
        start = namesOf(walkTrusted(top.path).places.first())
        for (path in readOnly) {
            val (places, ups) = walkTrusted(path.path)
            places.mapTo(dirs, ::namesOf)
            ups.mapTo(dirs) { namesOf(it.parent) + ".." }
        }
    } catch (e: IOException) {
        throw SecureFsException(
            Code.READ_ONLY,
            shown,
            "a read-only directory could not be resolved",
        )
    }
    // What the names lead to so far, by their number. The lookup asks about each entry on the way
    // in turn.
    val real = mutableMapOf(0 to start)
    return { names, entry, whole ->
        val last = names.size
        if (last > 0) real[last] = enter(real.getValue(last - 1), names.last(), entry?.key)
        val target = real.getValue(last)
        if (dirs.any { target.startsWith(it) || (whole && it.startsWith(target)) }) {
            throw SecureFsException(Code.READ_ONLY, shown)
        }
    }
}

/** null if nothing is there, and on Windows. */
private fun keyOf(path: Path): Any? =
    try {
        Files.readAttributes(path, BasicFileAttributes::class.java, NOFOLLOW_LINKS).fileKey()
    } catch (e: IOException) {
        if (errnoOf(e) in setOf("ENOENT", "ENOTDIR")) null else throw e
    }

/** Reads to the end, not to the size stat reported: the file can grow in between. */
private fun InputStream.readCapped(maxBytes: Long?, shown: String): ByteArray {
    val out = ByteArrayOutputStream()
    val buffer = ByteArray(CHUNK_BYTES)
    while (true) {
        val n = read(buffer)
        if (n == -1) break
        if (out.size().toLong() + n > (maxBytes ?: Long.MAX_VALUE)) {
            throw SecureFsException(Code.TOO_LARGE, shown)
        }
        out.write(buffer, 0, n)
    }
    return out.toByteArray()
}

private fun readChecked(path: TrustedPath, forbidden: Int, fix: String): ByteArray? = ifThere {
    val shown = path.value
    translating(shown) {
        // Windows has neither uids nor these mode bits.
        val attributes = if (POSIX) "unix:isRegularFile,mode,uid" else "isRegularFile"
        val found: Map<String, Any> = Files.readAttributes(path.path, attributes)
        if (found["isRegularFile"] != true) throw SecureFsException(Code.NOT_A_FILE, shown)
        if (POSIX) {
            val mode = found.getValue("mode") as Int
            val owner = (found.getValue("uid") as Int).toUInt()
            val uid = TestHooks.uid()
            // A container that runs as the root user and reads a bind-mounted home is common.
            val ownerOk = uid == 0u || owner == uid || owner == 0u
            if (!ownerOk || (mode and forbidden) != 0) {
                throw SecureFsException(
                    Code.INSECURE_PERMISSIONS,
                    shown,
                    "It belongs to uid $owner with mode ${octal(mode)}. " +
                        "It must belong to uid $uid or to the root user, " +
                        "with none of the bits ${octal(forbidden)}. " +
                        "Fix: ${if (ownerOk) fix else "chown $uid"}",
                )
            }
        }
        // Unlike newByteChannel, this reads on an interrupted thread, on Java 11 and later.
        Files.newInputStream(path.path).use { it.readCapped(MAX_CHECKED_BYTES, shown) }
    }
}

/**
 * The effective uid of this process, for which Java has no call. A uid in a container often has no
 * name.
 */
private fun effectiveUid(): UInt =
    try {
        // On Linux this directory belongs to it.
        uidOf(Paths.get("/proc/self"))
    } catch (e: NoSuchFileException) {
        // So does a new file, anywhere.
        val mine = Files.createTempFile(null, null)
        try {
            uidOf(mine)
        } finally {
            Files.delete(mine)
        }
    }

private fun uidOf(path: Path): UInt {
    val uid: Any = Files.getAttribute(path, "unix:uid")
    return (uid as Int).toUInt()
}

private fun octal(mode: Int): String =
    "0" + (mode and 0b111_111_111).toString(radix = 8).padStart(3, '0')

/**
 * The look and the change time are two calls. If the file is replaced in between, both are made
 * again.
 */
private fun <T> Dir.withTimes(name: Path, make: (Status, ctimeNs: Long) -> T): T {
    repeat(8) {
        val status = status(name)
        ctimeNs(name, status)?.let { ctimeNs ->
            return make(status, ctimeNs)
        }
    }
    // The entry is there, but the path of its directory leads elsewhere by now.
    throw IOException()
}

private fun Dir.writeViaTemp(
    leaf: Path,
    mode: Set<PosixFilePermission>,
    data: InputStream,
    shown: String,
    maxBytes: Long? = null,
) {
    val temp = Paths.get(tempName())
    writeExclusive(temp, mode, data, shown, maxBytes)
    try {
        move(temp, this, leaf)
    } catch (e: IOException) {
        quietly { delete(temp) }
        throw e
    }
}

private class Budget(var bytes: Long)

/** @param common What is left of a limit on all the files of a tree together. */
private fun Dir.writeExclusive(
    name: Path,
    mode: Set<PosixFilePermission>,
    data: InputStream,
    shown: String,
    maxBytes: Long? = null,
    common: Budget? = null,
) {
    val budget = common ?: Budget(maxBytes ?: Long.MAX_VALUE)
    val channel = createFile(name)
    try {
        // Before any data is in the file. Without it the file stays owner-only.
        if (mode != FILE_MODE) ignoreNotOnThisDisk { setMode(name, mode) }
        val buffer = ByteArray(CHUNK_BYTES)
        while (true) {
            val n = data.read(buffer)
            if (n == -1) break
            budget.bytes -= n
            if (budget.bytes < 0) {
                throw SecureFsException(
                    if (common != null) Code.LIMIT_EXCEEDED else Code.TOO_LARGE,
                    shown,
                )
            }
            val left = ByteBuffer.wrap(buffer, 0, n)
            while (left.hasRemaining()) channel.write(left)
        }
        // Not for an entry of a tree that is being staged: nothing syncs the rename that puts the
        // tree in place.
        if (common == null) ignoreNotOnThisDisk { syncFile(channel) }
        // Inside the try: some network disks say only now that the data did not fit.
        channel.close()
    } catch (e: Exception) {
        quietly(channel::close)
        quietly { delete(name) }
        throw e
    }
}

private fun Dir.removeEntry(name: Path, depth: Int = 1) {
    if (status(name).kind != Kind.DIR) return delete(name)
    // Each level holds a directory open.
    if (depth > MAX_LEVELS + 1) throw FileSystemException(null, null, "File name too long")
    val child = openDir(name) ?: return delete(name)
    try {
        val entries = mutableListOf<Path>()
        child.list { entries.add(it) }
        for (entry in entries) {
            try {
                child.removeEntry(entry, depth + 1)
            } catch (e: NoSuchFileException) {
                // Or removeTree would take an entry that someone else removed first for a missing
                // tree, and leave the rest.
            }
        }
    } finally {
        quietly(child::close)
    }
    deleteDirectory(name)
}

/** For a step that some disks cannot do at all, such as network and FUSE mounts. */
private inline fun ignoreNotOnThisDisk(step: () -> Unit) {
    try {
        step()
    } catch (e: IOException) {
        if (errnoOf(e) !in setOf("EINVAL", "ENOTSUP", "ENOSYS")) throw e
    }
}

/**
 * For a step whose failure does not count: it wrote nothing, or an earlier failure is the one to
 * report.
 */
private inline fun quietly(step: () -> Unit) {
    try {
        step()
    } catch (ignored: IOException) {}
}

/** Java's file system errors have host paths in their text, so they are translated. */
private fun translate(e: IOException, shown: String): SecureFsException {
    if (e is MalformedInputException) {
        return SecureFsException(
            Code.INVALID_PATH,
            shown,
            "a link on the way has a target that is not valid UTF-8",
        )
    }
    val errno = errnoOf(e)
    val code = ERRNO_CODES[errno] ?: return SecureFsException(Code.IO, shown, errno = errno)
    return SecureFsException(code, shown)
}

private inline fun <T> translating(shown: String, call: () -> T): T =
    try {
        call()
    } catch (e: IOException) {
        throw translate(e, shown)
    }

/**
 * A file that is not there, also because its parent is a file, is an ordinary answer. Every other
 * refusal throws. So does a root that is itself no directory, which is the path "". Or a caller
 * would take the root for gone.
 */
private inline fun <T> ifThere(call: () -> T): T? =
    try {
        call()
    } catch (e: SecureFsException) {
        if (e.isAbsent) null else throw e
    }

private val SecureFsException.isAbsent: Boolean
    get() = code == Code.NOT_FOUND || (code == Code.NOT_A_DIRECTORY && path.isNotEmpty())

/**
 * From the class of the exception, or from the C library's text, which is known in English. Else
 * UNKNOWN.
 */
private fun errnoOf(e: IOException): String =
    when (e) {
        is NoSuchFileException -> "ENOENT"
        is FileAlreadyExistsException -> "EEXIST"
        is NotDirectoryException -> "ENOTDIR"
        is FileSystemLoopException -> "ELOOP"
        is AccessDeniedException -> "EACCES"
        else -> {
            val text = (if (e is FileSystemException) e.reason else e.message).orEmpty()
            // Not equals: the JDK puts words of its own behind some.
            ERRNO_BY_TEXT.firstOrNull { (known, _) -> text.startsWith(known) }?.second ?: "UNKNOWN"
        }
    }

private fun printable(path: String): String = path.replace(UNPRINTABLE, "\ufffd")

private val ERRNO_CODES =
    mapOf(
        "ENOENT" to Code.NOT_FOUND,
        "EEXIST" to Code.EXISTS,
        "EISDIR" to Code.NOT_A_FILE,
        "ENOTDIR" to Code.NOT_A_DIRECTORY,
        "ENAMETOOLONG" to Code.INVALID_PATH,
    )

private val ERRNO_BY_TEXT =
    listOf(
        "Not a directory" to "ENOTDIR",
        "Is a directory" to "EISDIR",
        "Too many levels of symbolic links" to "ELOOP",
        "File name too long" to "ENAMETOOLONG",
        "Invalid argument" to "EINVAL",
        "Operation not permitted" to "EPERM",
        "No such device or address" to "ENXIO",
        "No space left on device" to "ENOSPC",
        "Too many open files in system" to "ENFILE",
        "Too many open files" to "EMFILE",
        "Operation not supported" to "ENOTSUP",
        "Function not implemented" to "ENOSYS",
        "Input/output error" to "EIO",
        // As musl spells them.
        "Symbolic link loop" to "ELOOP",
        "Filename too long" to "ENAMETOOLONG",
        "Not supported" to "ENOTSUP",
    )

private val FILE_MODE = PosixFilePermissions.fromString("rw-------")
private val EXECUTABLE_MODE = PosixFilePermissions.fromString("rwx------") // writeTree entries only
private val DIR_MODE = PosixFilePermissions.fromString("rwx------")
private val READ: Set<OpenOption> = setOf(StandardOpenOption.READ, NOFOLLOW_LINKS)
private val CREATE: Set<OpenOption> =
    setOf(StandardOpenOption.WRITE, StandardOpenOption.CREATE_NEW, NOFOLLOW_LINKS)
private const val CHUNK_BYTES = 64 * 1024
private const val MAX_LINKS = 8 // links followed in one lookup
// Names looked at in one lookup. A link, and each '..' in its target, starts again from the top.
private const val MAX_STEPS = 8192
// The OS limit for a path. The anchored lookup seldom hands the OS the whole path.
private const val MAX_PATH_BYTES = 4096
// Names in a path. walk and removeTree go one level deeper, for writeTree's temporary directory.
private const val MAX_LEVELS = 128
// The kernel's limit, for a path the OS would resolve itself.
private const val MAX_TRUSTED_LINKS = 40
private const val MAX_CHECKED_BYTES = 1024 * 1024L // readSecretFile and readConfigFile
// Windows has no mode bits.
private val POSIX = "posix" in FileSystems.getDefault().supportedFileAttributeViews()
private val WINDOWS = File.separatorChar == '\\'
private val SEPARATORS = if (WINDOWS) charArrayOf('\\', '/') else charArrayOf('/')
private val TEMP_NAME = Regex("\\.secure-fs-tmp-[0-9a-f]{16}")
// A trailing dot or space, a colon, a short name, a device with or without an extension.
private val WINDOWS_ALIAS =
    Regex(
        "(?i)[. ]\\z|:|~[0-9]|^(con|prn|aux|nul|(com|lpt)[1-9\u00b9\u00b2\u00b3]|con(in|out)\\$) *(\\.|\\z)"
    )
// C0, DEL, C1, the line separators, the characters that reorder text, and half a surrogate pair.
private val UNPRINTABLE =
    Regex("[\\x00-\\x1f\\x7f-\\x9f\\u061c\\u200e\\u200f\\u2028-\\u202e\\u2066-\\u2069]|\\p{Cs}")
private val HFS_IGNORED = Regex("[\u200c-\u200f\u202a-\u202e\u206a-\u206f\ufeff]")

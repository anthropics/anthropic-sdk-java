package com.anthropic.example;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.anthropic.example.BetaMemoryToolExample.FileSystemMemoryToolHandler;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class BetaMemoryToolExampleTest {

    @Test
    void strReplaceRejectsEmptyOldStr(@TempDir Path tempDir) {
        FileSystemMemoryToolHandler handler = new FileSystemMemoryToolHandler(tempDir);
        handler.create("/memories/notes.txt", "favorite color: purple");

        assertThatThrownBy(() -> handler.strReplace("/memories/notes.txt", "", "x"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("old_str must not be empty");
    }

    @Test
    void deleteAndRenameRejectSandboxRoot(@TempDir Path tempDir) {
        FileSystemMemoryToolHandler handler = new FileSystemMemoryToolHandler(tempDir);
        handler.create("/memories/notes.txt", "hello");

        assertThatThrownBy(() -> handler.delete("/memories"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Cannot delete root directory");
        assertThatThrownBy(() -> handler.delete("/memories/"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Cannot delete root directory");
        assertThatThrownBy(() -> handler.rename("/memories", "/memories/sub"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> handler.rename("/memories/notes.txt", "/memories"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(Files.isDirectory(tempDir)).isTrue();
    }

    @Test
    void doubleSlashStaysWithinSandbox(@TempDir Path tempDir) throws IOException {
        FileSystemMemoryToolHandler handler = new FileSystemMemoryToolHandler(tempDir);
        handler.create("/memories//nested//notes.txt", "hello");

        assertThat(Files.readString(tempDir.resolve("nested/notes.txt"), UTF_8)).isEqualTo("hello");
        assertThat(handler.view("/memories//nested//notes.txt", Optional.empty()))
                .contains("hello");
    }

    @Test
    void createAndRenameRejectSymlinkEscapeForNewChild(@TempDir Path outerDir) throws IOException {
        Path sandbox = outerDir.resolve("sandbox");
        Path outside = outerDir.resolve("outside");
        Files.createDirectories(sandbox);
        Files.createDirectories(outside);

        Path link = sandbox.resolve("escape");
        try {
            Files.createSymbolicLink(link, outside);
        } catch (UnsupportedOperationException | FileSystemException e) {
            Assumptions.assumeTrue(false, "Symbolic links require elevated privileges on this host: " + e.getMessage());
        }

        FileSystemMemoryToolHandler handler = new FileSystemMemoryToolHandler(sandbox);
        handler.create("/memories/local.txt", "inside");

        assertThatThrownBy(() -> handler.create("/memories/escape/new.txt", "escaped"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> handler.rename("/memories/local.txt", "/memories/escape/moved.txt"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(Files.exists(outside.resolve("new.txt"))).isFalse();
        assertThat(Files.exists(outside.resolve("moved.txt"))).isFalse();
    }
}

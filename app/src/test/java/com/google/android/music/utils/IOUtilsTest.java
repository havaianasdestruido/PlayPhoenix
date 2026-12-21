package com.google.android.music.utils;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import org.junit.Test;

public class IOUtilsTest {
    @Test
    public void writableDirectoryIsProbedAndProbeIsRemoved() throws IOException {
        File directory = Files.createTempDirectory("playphoenix-writable").toFile();
        try {
            assertTrue(IOUtils.isWritableDirectory(directory));
            assertTrue("probe file must be deleted", directory.list().length == 0);
        } finally {
            Files.deleteIfExists(directory.toPath());
        }
    }

    @Test
    public void nonDirectoryIsRejected() throws IOException {
        File file = Files.createTempFile("playphoenix-not-directory", ".tmp").toFile();
        try {
            assertFalse(IOUtils.isWritableDirectory(file));
        } finally {
            Files.deleteIfExists(file.toPath());
        }
    }

    @Test
    public void missingDirectoryIsRejected() throws IOException {
        File parent = Files.createTempDirectory("playphoenix-missing").toFile();
        File missing = new File(parent, "missing");
        try {
            assertFalse(IOUtils.isWritableDirectory(missing));
        } finally {
            Files.deleteIfExists(parent.toPath());
        }
    }

    @Test
    public void nullDirectoryIsRejected() {
        assertFalse(IOUtils.isWritableDirectory(null));
    }
}

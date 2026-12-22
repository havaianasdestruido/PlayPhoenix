package com.google.android.music.server;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

public class PlayPhoenixServerConfigTest {
    @Test public void trimsAndRemovesTrailingSlash() {
        assertEquals("https://music.example.org", PlayPhoenixServerConfig.normalizeAndValidate(" https://music.example.org/ "));
    }

    @Test public void allowsHttpForLoopbackOnly() {
        assertEquals("http://127.0.0.1:8787", PlayPhoenixServerConfig.normalizeAndValidate("http://127.0.0.1:8787"));
        assertEquals("http://localhost:8787", PlayPhoenixServerConfig.normalizeAndValidate("http://localhost:8787"));
        assertEquals("http://10.0.2.2:8787", PlayPhoenixServerConfig.normalizeAndValidate("http://10.0.2.2:8787"));
        assertEquals("http://192.168.1.4:8787", PlayPhoenixServerConfig.normalizeAndValidate("http://192.168.1.4:8787"));
        assertInvalid("http://music.example.org");
    }

    @Test public void rejectsUnsupportedOrAmbiguousUrls() {
        assertInvalid("");
        assertInvalid("ftp://music.example.org");
        assertInvalid("https://user:pass@music.example.org");
        assertInvalid("https://music.example.org?target=other");
        assertInvalid("https://music.example.org/#fragment");
    }

    @Test public void createsPingEndpointFromSelectedBase() {
        assertEquals("https://music.example.org/v1/ping",
                PlayPhoenixServerConfig.pingUrl("https://music.example.org/"));
    }

    @Test public void exposesCapabilitiesAndSearchEndpoints() {
        assertEquals("https://music.example.org/v1/capabilities",
                PlayPhoenixServerConfig.capabilitiesUrl("https://music.example.org"));
        assertEquals("https://music.example.org/v1/tracks?q=blue+sky",
                PlayPhoenixServerConfig.tracksUrl("https://music.example.org", "blue sky"));
        assertEquals("https://music.example.org/v1/tracks",
                PlayPhoenixServerConfig.tracksUrl("https://music.example.org", " "));
    }

    private static void assertInvalid(String value) {
        try {
            PlayPhoenixServerConfig.normalizeAndValidate(value);
            fail("Expected URL to be rejected: " + value);
        } catch (IllegalArgumentException expected) {
            // Expected.
        }
    }
}

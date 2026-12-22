package com.google.android.music.server;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

public class PlayPhoenixTrackTest {
    @Test public void resolvesServerRelativeStreamUrl() {
        PlayPhoenixTrack track = PlayPhoenixTrack.fromFields("album/song.mp3", "Song",
                "/v1/tracks/album/song.mp3/stream", "http://192.168.1.4:3000");
        assertEquals("Song", track.title);
        assertEquals("http://192.168.1.4:3000/v1/tracks/album/song.mp3/stream", track.streamUrl);
    }

    @Test public void rejectsForeignStreamHost() {
        try {
            PlayPhoenixTrack.fromFields("x", "X", "https://other.example/audio", "https://music.example");
            fail("Expected cross-host stream URL to be rejected");
        } catch (IllegalArgumentException expected) { }
    }
}

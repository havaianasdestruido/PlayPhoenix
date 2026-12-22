package com.google.android.music.server;

import java.net.URI;
import org.json.JSONObject;

/** A track returned by PlayPhoenixSrv's version 1 library endpoint. */
public final class PlayPhoenixTrack {
    public final String id;
    public final String title;
    public final String streamUrl;

    private PlayPhoenixTrack(String id, String title, String streamUrl) {
        this.id = id;
        this.title = title;
        this.streamUrl = streamUrl;
    }

    public static PlayPhoenixTrack fromJson(JSONObject json, String baseUrl) {
        return fromFields(json.optString("id", ""), json.optString("title", ""),
                json.optString("streamUrl", ""), baseUrl);
    }

    public static PlayPhoenixTrack fromFields(String id, String title, String stream, String baseUrl) {
        if (id.isEmpty() || title.isEmpty() || stream.isEmpty()) {
            throw new IllegalArgumentException("Track is missing id, title, or streamUrl.");
        }
        try {
            URI base = new URI(PlayPhoenixServerConfig.normalizeAndValidate(baseUrl) + "/");
            URI resolved = base.resolve(stream);
            String normalizedBase = base.normalize().toString();
            if (!("http".equalsIgnoreCase(resolved.getScheme())
                    || "https".equalsIgnoreCase(resolved.getScheme()))
                    || resolved.getHost() == null || resolved.getRawUserInfo() != null) {
                throw new IllegalArgumentException("Track stream URL is invalid.");
            }
            // PlayPhoenixSrv returns same-origin relative URLs; reject a server response
            // that attempts to send credentials or redirect playback to another host.
            if (!base.getHost().equalsIgnoreCase(resolved.getHost())
                    || base.getPort() != resolved.getPort()
                    || !base.getScheme().equalsIgnoreCase(resolved.getScheme())) {
                throw new IllegalArgumentException("Track stream URL must use the selected server.");
            }
            return new PlayPhoenixTrack(id, title, resolved.toString());
        } catch (java.net.URISyntaxException invalid) {
            throw new IllegalArgumentException("Track stream URL is invalid.", invalid);
        }
    }
}

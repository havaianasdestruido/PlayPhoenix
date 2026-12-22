package com.google.android.music.server;

import android.content.Context;
import android.preference.PreferenceManager;
import java.net.URI;
import java.net.URLEncoder;
import java.net.URISyntaxException;

/** User-selected base URL for a self-hosted PlayPhoenixSrv instance. */
public final class PlayPhoenixServerConfig {
    private static final String PREF_BASE_URL = "playphoenix_server_base_url";
    private static final String DEFAULT_BASE_URL = "http://10.0.2.2:3000";

    private PlayPhoenixServerConfig() { }

    public static String getBaseUrl(Context context) {
        String configured = PreferenceManager.getDefaultSharedPreferences(context)
                .getString(PREF_BASE_URL, DEFAULT_BASE_URL);
        return configured == null || configured.trim().isEmpty() ? DEFAULT_BASE_URL : configured;
    }

    public static void setBaseUrl(Context context, String value) {
        String normalized = normalizeAndValidate(value);
        PreferenceManager.getDefaultSharedPreferences(context).edit()
                .putString(PREF_BASE_URL, normalized).apply();
    }

    public static String normalizeAndValidate(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter a server URL.");
        }
        String candidate = value.trim();
        if (candidate.endsWith("/")) {
            candidate = candidate.substring(0, candidate.length() - 1);
        }
        try {
            URI uri = new URI(candidate);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (scheme == null || host == null || uri.getRawUserInfo() != null
                    || uri.getQuery() != null || uri.getFragment() != null
                    || !("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))) {
                throw new IllegalArgumentException("Use an HTTP or HTTPS server URL without credentials, query, or fragment.");
            }
            boolean local = "localhost".equalsIgnoreCase(host) || "127.0.0.1".equals(host)
                    || "::1".equals(host) || "10.0.2.2".equals(host) || host.endsWith(".local")
                    || isPrivateIpv4(host);
            if ("http".equalsIgnoreCase(scheme) && !local) {
                throw new IllegalArgumentException("Remote servers must use HTTPS. HTTP is allowed for loopback and private LAN addresses.");
            }
            return uri.toString();
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Enter a valid server URL.", e);
        }
    }

    private static boolean isLoopback(String host) {
        return "localhost".equalsIgnoreCase(host) || "127.0.0.1".equals(host)
                || "::1".equals(host) || "10.0.2.2".equals(host);
    }

    private static boolean isPrivateIpv4(String host) {
        String[] octets = host.split("\\.");
        if (octets.length != 4) return false;
        int[] values = new int[4];
        try {
            for (int i = 0; i < 4; i++) {
                values[i] = Integer.parseInt(octets[i]);
                if (values[i] < 0 || values[i] > 255) return false;
            }
        } catch (NumberFormatException invalid) {
            return false;
        }
        return values[0] == 10 || (values[0] == 192 && values[1] == 168)
                || (values[0] == 172 && values[1] >= 16 && values[1] <= 31);
    }

    public static String pingUrl(String baseUrl) {
        return endpoint(baseUrl, "/v1/ping");
    }

    public static String capabilitiesUrl(String baseUrl) {
        return endpoint(baseUrl, "/v1/capabilities");
    }

    public static String tracksUrl(String baseUrl, String query) {
        String url = endpoint(baseUrl, "/v1/tracks");
        if (query == null || query.trim().isEmpty()) return url;
        try {
            return url + "?q=" + URLEncoder.encode(query.trim(), "UTF-8");
        } catch (java.io.UnsupportedEncodingException impossible) {
            throw new AssertionError(impossible);
        }
    }

    private static String endpoint(String baseUrl, String path) {
        return normalizeAndValidate(baseUrl) + path;
    }
}

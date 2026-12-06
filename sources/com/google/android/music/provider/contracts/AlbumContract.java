package com.google.android.music.provider.contracts;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.store.MusicContent;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class AlbumContract {
    public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "album");

    public static Uri getAllAlbumsUri() {
        return CONTENT_URI;
    }

    public static Uri getAlbumsUri(long albumId) {
        if (albumId >= 0) {
            return Uri.withAppendedPath(CONTENT_URI, Long.toString(albumId));
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Invalid album id:");
        sb.append(albumId);
        throw new IllegalArgumentException(sb.toString());
    }

    public static Uri getNautilusAlbumsUri(String nautilusAlbumId) {
        if (!TextUtils.isEmpty(nautilusAlbumId)) {
            return Uri.withAppendedPath(CONTENT_URI, nautilusAlbumId);
        }
        String valueOf = String.valueOf(nautilusAlbumId);
        throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid album id:".concat(valueOf) : new String("Invalid album id:"));
    }

    public static Uri getAudioInAlbumUri(long albumId) {
        if (albumId < 0) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Invalid album id:");
            sb.append(albumId);
            throw new IllegalArgumentException(sb.toString());
        }
        return Uri.withAppendedPath(getAlbumsUri(albumId), "audio");
    }

    public static Uri getAudioInNautilusAlbumUri(String nautilusAlbumId) {
        if (TextUtils.isEmpty(nautilusAlbumId)) {
            String valueOf = String.valueOf(nautilusAlbumId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid album id:".concat(valueOf) : new String("Invalid album id:"));
        }
        return Uri.withAppendedPath(getNautilusAlbumsUri(nautilusAlbumId), "audio");
    }

    public static int getAudioInNautilusAlbumCount(Context context, String nautilusAlbumId, boolean shouldFilter) {
        return MusicContent.getNautilusCount(context, getAudioInNautilusAlbumUri(nautilusAlbumId), "Nid", shouldFilter);
    }

    public static Uri getStoreAlbumUri(String storeAlbumId) {
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendPath("store");
        buildUpon.appendQueryParameter("storeAlbumId", storeAlbumId);
        return buildUpon.build();
    }

    public static Uri getLockerAlbumUri(String albumMetajamId) {
        if (TextUtils.isEmpty(albumMetajamId)) {
            String valueOf = String.valueOf(albumMetajamId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid album metajamId: ".concat(valueOf) : new String("Invalid album metajamId: "));
        }
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter("metajamId", albumMetajamId);
        buildUpon.appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_ALL);
        return buildUpon.build();
    }

    public static String getAlbumIdFromUri(final Uri uri) {
        String uri2 = uri.toString();
        if (uri2.startsWith(CONTENT_URI.toString())) {
            Matcher matcher = Pattern.compile("album/([a-zA-Z0-9]+)/?").matcher(uri2);
            return !matcher.find() ? "" : matcher.group(1);
        }
        return "";
    }
}

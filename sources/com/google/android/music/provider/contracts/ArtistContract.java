package com.google.android.music.provider.contracts;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public final class ArtistContract {
    public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "artists");

    public static Uri addHasVideoParam(Uri uri) {
        return uri.buildUpon().appendQueryParameter("hasVideo", "true").build();
    }

    public static Uri getAllArtistsUri() {
        return CONTENT_URI;
    }

    public static Uri getArtistsUri(long artistId) {
        if (artistId < 0) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Invalid artist id:");
            sb.append(artistId);
            throw new IllegalArgumentException(sb.toString());
        }
        return Uri.withAppendedPath(CONTENT_URI, Long.toString(artistId));
    }

    public static Uri getNautilusArtistsUri(String nautilusArtistId) {
        if (TextUtils.isEmpty(nautilusArtistId)) {
            String valueOf = String.valueOf(nautilusArtistId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid artist id:".concat(valueOf) : new String("Invalid artist id:"));
        }
        return Uri.withAppendedPath(CONTENT_URI, nautilusArtistId);
    }

    public static Uri getAudioByArtistUri(long artistId, String sortParam) {
        if (artistId < 0) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Invalid artist id:");
            sb.append(artistId);
            throw new IllegalArgumentException(sb.toString());
        }
        Uri withAppendedPath = Uri.withAppendedPath(getArtistsUri(artistId), "audio");
        if (!TextUtils.isEmpty(sortParam)) {
            return withAppendedPath.buildUpon().appendQueryParameter("order", sortParam).build();
        }
        return withAppendedPath;
    }

    public static Uri getAudioByNautilusArtistUri(String nautilusArtistId, String sortParam) {
        if (TextUtils.isEmpty(nautilusArtistId)) {
            String valueOf = String.valueOf(nautilusArtistId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid artist id:".concat(valueOf) : new String("Invalid artist id:"));
        }
        Uri withAppendedPath = Uri.withAppendedPath(getNautilusArtistsUri(nautilusArtistId), "audio");
        if (!TextUtils.isEmpty(sortParam)) {
            return withAppendedPath.buildUpon().appendQueryParameter("order", sortParam).build();
        }
        return withAppendedPath;
    }

    public static Uri getAlbumsByArtistsUri(long artistId) {
        if (artistId < 0) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Invalid artistId: ");
            sb.append(artistId);
            throw new IllegalArgumentException(sb.toString());
        }
        return Uri.withAppendedPath(getArtistsUri(artistId), "album");
    }

    public static Uri getAlbumsByNautilusArtistsUri(String nautilusArtistId) {
        if (TextUtils.isEmpty(nautilusArtistId)) {
            String valueOf = String.valueOf(nautilusArtistId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid artistId: ".concat(valueOf) : new String("Invalid artistId: "));
        }
        return Uri.withAppendedPath(getNautilusArtistsUri(nautilusArtistId), "album");
    }

    public static int getAlbumsByNautilusArtistCount(Context context, String nautilusArtistId, boolean shouldFilter) {
        return MusicContent.getNautilusCount(context, getAlbumsByNautilusArtistsUri(nautilusArtistId), "StoreAlbumId", shouldFilter);
    }

    public static Uri getTopSongsByArtistUri(String nautilusArtistId) {
        if (TextUtils.isEmpty(nautilusArtistId)) {
            String valueOf = String.valueOf(nautilusArtistId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid artistId: ".concat(valueOf) : new String("Invalid artistId: "));
        }
        return Uri.withAppendedPath(getNautilusArtistsUri(nautilusArtistId), "topsongs");
    }

    public static int getTopSongsCountByArtist(Context context, String nautilusArtistId, boolean shouldFilter) {
        return MusicContent.getNautilusCount(context, getTopSongsByArtistUri(nautilusArtistId), "ArtistMetajamId", shouldFilter);
    }

    public static Uri getRelatedArtistsUri(String nautilusArtistId) {
        if (TextUtils.isEmpty(nautilusArtistId)) {
            String valueOf = String.valueOf(nautilusArtistId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid artistId: ".concat(valueOf) : new String("Invalid artistId: "));
        }
        return Uri.withAppendedPath(getNautilusArtistsUri(nautilusArtistId), "artists");
    }

    public static Uri getArtistArtUrlUri(String nautilusArtistId) {
        if (TextUtils.isEmpty(nautilusArtistId)) {
            String valueOf = String.valueOf(nautilusArtistId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid artistId: ".concat(valueOf) : new String("Invalid artistId: "));
        }
        return Uri.withAppendedPath(getNautilusArtistsUri(nautilusArtistId), "artUrl");
    }

    public static Uri getLockerArtistUri(String artistMetajamId) {
        if (TextUtils.isEmpty(artistMetajamId)) {
            String valueOf = String.valueOf(artistMetajamId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid artist metajamId: ".concat(valueOf) : new String("Invalid artist metajamId: "));
        }
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter("metajamId", artistMetajamId);
        buildUpon.appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_ALL);
        return buildUpon.build();
    }
}

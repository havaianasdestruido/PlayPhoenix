package com.google.android.music.provider.contracts;

import android.net.Uri;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public final class KeepOnContract {
    public static final Uri CONTENT_URI = MusicContent.KEEP_ON_URI;
    private static final Uri ALBUM_URI = Uri.withAppendedPath(MusicContent.KEEP_ON_URI, "album");
    private static final Uri RADIO_URI = Uri.withAppendedPath(MusicContent.KEEP_ON_URI, "radio_stations");
    private static final Uri AUTOPLAYLIST_URI = Uri.withAppendedPath(MusicContent.KEEP_ON_URI, "auto_playlists");
    private static final Uri PLAYLIST_URI = Uri.withAppendedPath(MusicContent.KEEP_ON_URI, "playlists");

    public static Uri getUriForKeepOnId(long keepOnId) {
        return CONTENT_URI.buildUpon().appendPath(String.valueOf(keepOnId)).build();
    }

    public static Uri getKeeponAlbumUri(long albumId) {
        return ALBUM_URI.buildUpon().appendPath(String.valueOf(albumId)).build();
    }

    public static Uri getKeeponRadioStationUri(long radioStationId) {
        return RADIO_URI.buildUpon().appendPath(String.valueOf(radioStationId)).build();
    }

    public static Uri getKeeponAutoPlaylistUri(long playlistId) {
        return AUTOPLAYLIST_URI.buildUpon().appendPath(String.valueOf(playlistId)).build();
    }

    public static Uri getKeeponPlaylistUri(long playlistId) {
        return PLAYLIST_URI.buildUpon().appendPath(String.valueOf(playlistId)).build();
    }

    /* loaded from: classes2.dex */
    public static final class Members {
        public static Uri getKeepOnMembersUri(long keepOnId) {
            return Uri.withAppendedPath(KeepOnContract.getUriForKeepOnId(keepOnId), "members");
        }

        public static Uri getKeepOnMembersLongTermCacheUri(long keepOnId) {
            return getKeepOnMembersUri(keepOnId).buildUpon().appendQueryParameter("longTermCacheCopy", TrackJson.MEDIA_TYPE_TRACK).build();
        }
    }
}

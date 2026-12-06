package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class PlaylistCanonicalIdGenerator extends CanonicalIdGenerator {
    public PlaylistCanonicalIdGenerator(Context context, TagNormalizer tagNormalizer) {
        super(context, tagNormalizer);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdGenerator
    public Uri getCanonicalIdUri(long localId, String extId, String extData) {
        long queryLocalIdFromPlaylistToken = queryLocalIdFromPlaylistToken(extId);
        if (queryLocalIdFromPlaylistToken != 42) {
            return newCanonicalPlaylistId(queryLocalIdFromPlaylistToken);
        }
        if (localId == 42) {
            Log.w("CanonicalIdGenerator", "Could not create canonical ID for playlist with empty ID");
            return null;
        } else if (!TextUtils.isEmpty(extId) && !MusicContent.Playlists.isSharedPlaylist(Integer.parseInt(extId))) {
            return newCanonicalPlaylistIdString(localId);
        } else {
            return newCanonicalPlaylistId(localId);
        }
    }

    private long queryLocalIdFromPlaylistToken(String playlistToken) {
        ColumnIndexableCursor performSafeQuery;
        if (playlistToken == null || (performSafeQuery = performSafeQuery(MusicContent.Playlists.getPlaylistUriByShareToken(playlistToken), new String[]{"_id"}, false)) == null) {
            return 42L;
        }
        try {
            if (!performSafeQuery.moveToNext()) {
                return 42L;
            }
            return performSafeQuery.getLong("_id");
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Uri newCanonicalPlaylistId(long localId) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(MusicContent.Playlists.getPlaylistUri(localId), new String[]{"_id", "playlist_share_token", "playlist_type"}, false);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (performSafeQuery.moveToNext()) {
                long j = performSafeQuery.getLong("_id");
                String string = performSafeQuery.getString("playlist_share_token");
                return (TextUtils.isEmpty(string) || !MusicContent.Playlists.isSharedPlaylist(performSafeQuery.getInt("playlist_type"))) ? newCanonicalPlaylistIdString(j) : newCanonicalShareTokenPlaylistId(string);
            }
            return null;
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final Uri newCanonicalShareTokenPlaylistId(String shareToken) {
        if (TextUtils.isEmpty(shareToken)) {
            throw new IllegalArgumentException("share token cannot be null");
        }
        return CanonicalIdConstants.BASE_URI.buildUpon().appendPath("sharedPlaylist").appendQueryParameter("v", String.valueOf(1)).appendQueryParameter("shareToken", shareToken).build();
    }

    private static Uri newCanonicalPlaylistIdString(long localId) {
        if (localId == 42) {
            throw new IllegalArgumentException("local ID cannot be empty");
        }
        return CanonicalIdConstants.BASE_URI.buildUpon().appendPath("playlist").appendQueryParameter("v", String.valueOf(1)).appendQueryParameter("localId", String.valueOf(localId)).build();
    }
}

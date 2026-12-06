package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class PlaylistCanonicalIdParser extends CanonicalIdParser {
    public PlaylistCanonicalIdParser(Context context, MusicPreferences musicPreferences) {
        super(context, musicPreferences);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdParser
    public SongList getSongList(Uri canonicalId, boolean shouldFilter) {
        long localId = getLocalId(canonicalId);
        if (localId == 42 || localId <= 0) {
            String shareToken = getShareToken(canonicalId);
            if (TextUtils.isEmpty(shareToken)) {
                throw new IllegalArgumentException("Playlist local ID is empty and has no share token");
            }
            return getSharedWithMeSongList(shareToken);
        }
        return getPlaylistSongList(localId, shouldFilter);
    }

    private SongList getPlaylistSongList(long localId, boolean shouldFilter) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(MusicContent.Playlists.getPlaylistUri(localId), new String[]{"_id", "playlist_name", "playlist_share_token", "playlist_type"}, false);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (performSafeQuery.moveToNext()) {
                long j = performSafeQuery.getLong("_id");
                String string = performSafeQuery.getString("playlist_name");
                String string2 = performSafeQuery.getString("playlist_share_token");
                int i = performSafeQuery.getInt("playlist_type");
                return (TextUtils.isEmpty(string2) || !MusicContent.Playlists.isSharedPlaylist(i)) ? new PlaylistSongList(j, string, i, null, null, string2, null, null, shouldFilter) : new SharedWithMeSongList(j, string2, string, null, null, null, null);
            }
            return null;
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }

    private SongList getSharedWithMeSongList(String shareToken) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(MusicContent.SharedWithMePlaylist.getUri(shareToken), new String[]{"_id", MusicContent.SharedWithMePlaylist.SHARE_TOKEN, MusicContent.SharedWithMePlaylist.NAME}, true);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (!performSafeQuery.moveToNext()) {
                return null;
            }
            return new SharedWithMeSongList(performSafeQuery.getLong("_id"), performSafeQuery.getString(MusicContent.SharedWithMePlaylist.SHARE_TOKEN), performSafeQuery.getString(MusicContent.SharedWithMePlaylist.NAME), null, null, null, null);
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }
}

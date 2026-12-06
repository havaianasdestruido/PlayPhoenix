package com.google.android.music.icing;

import android.content.Context;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class IcingHelper {
    private static final String[] TRACK_PROJECTION = {"_id", "title", "hasRemote", "album_id", "SongId"};
    private static final String[] ARTIST_PROJECTION = {"artist"};
    private static final String[] PLAYLIST_PROJECTION = {"playlist_name", "playlist_type", "playlist_art_url"};

    public static TrackResult queryTrack(final Context context, final long id, final boolean usingSongId) {
        ColumnIndexableCursor query;
        if (usingSongId) {
            query = MusicUtils.query(context, AudioContract.CONTENT_URI, TRACK_PROJECTION, "SongId=?", new String[]{String.valueOf(id)}, null);
        } else {
            query = MusicUtils.query(context, AudioContract.getAudioUri(id), TRACK_PROJECTION, null, null, null);
        }
        TrackResult trackResult = null;
        String string = null;
        trackResult = null;
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    int columnIndex = query.getColumnIndex("_id");
                    int columnIndex2 = query.getColumnIndex("title");
                    int columnIndex3 = query.getColumnIndex("hasRemote");
                    int columnIndex4 = query.getColumnIndex("album_id");
                    int columnIndex5 = query.getColumnIndex("SongId");
                    long j = -1;
                    long j2 = query.isNull(columnIndex) ? -1L : query.getLong(columnIndex);
                    boolean z = !query.isNull(columnIndex3) && query.getInt(columnIndex3) > 0;
                    if (!query.isNull(columnIndex2)) {
                        string = query.getString(columnIndex2);
                    }
                    String str = string;
                    long j3 = query.isNull(columnIndex4) ? -1L : query.getLong(columnIndex4);
                    if (!query.isNull(columnIndex5)) {
                        j = query.getLong(columnIndex5);
                    }
                    trackResult = TrackResult.create(j2, z, j3, str, j);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return trackResult;
    }

    public static ArtistResult queryArtist(final Context context, final long artistId) {
        String string;
        ColumnIndexableCursor query = MusicUtils.query(context, ArtistContract.getArtistsUri(artistId), ARTIST_PROJECTION, null, null, null);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    string = query.getString(0);
                    IOUtils.safeClose(query);
                    return ArtistResult.create(artistId, string);
                }
            } catch (Throwable th) {
                IOUtils.safeClose(query);
                throw th;
            }
        }
        string = null;
        IOUtils.safeClose(query);
        return ArtistResult.create(artistId, string);
    }

    public static PlaylistResult queryPlaylist(final Context context, final long playlistId) {
        PlaylistResult create;
        ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.Playlists.getPlaylistUri(playlistId), PLAYLIST_PROJECTION, null, null, null);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    create = PlaylistResult.create(playlistId, query.getString(0), query.getInt(1), query.getString(2));
                    return create;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        create = null;
        return create;
    }

    /* loaded from: classes2.dex */
    public static abstract class TrackResult {
        public abstract long getAlbumId();

        public abstract boolean getHasRemote();

        public abstract long getId();

        public abstract long getSongId();

        public abstract String getTitle();

        public static TrackResult create(final long id, final boolean hasRemote, final long albumId, final String title, final long songId) {
            return new AutoValue_IcingHelper_TrackResult(id, hasRemote, title, albumId, songId);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class ArtistResult {
        public abstract long getId();

        public abstract String getName();

        public static ArtistResult create(final long id, final String name) {
            return new AutoValue_IcingHelper_ArtistResult(id, name);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class PlaylistResult {
        public abstract String getArtUrl();

        public abstract long getId();

        public abstract String getName();

        public abstract int getType();

        public static PlaylistResult create(final long id, final String name, final int type, final String artUrl) {
            return new AutoValue_IcingHelper_PlaylistResult(id, name, type, artUrl);
        }
    }
}

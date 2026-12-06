package com.google.android.music.firebase.appindex;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes2.dex */
public class IndexingQueryHelper {
    private final ContentResolver contentResolver;
    static final String[] MUSIC_PROJECTION = {"audio_id", "title", "Nid", "AlbumArtLocation", "duration", "artist", "artist_id", "ArtistArtLocation", "album_id", "album", "AlbumArtist", "AlbumArtistId", "ArtistMetajamId", "Domain", "localCopyExists", "playCount"};
    static final String[] PLAYLISTS_PROJECTION = {"_id", "playlist_name", "playlist_description", "playlist_share_token", "keeponSongCount", "keeponDownloadedSongCount"};
    static final String[] TRACK_DATA_PROJECTION = {"album_id", "artist_id", "AlbumArtistId", "tracksInAlbumCount", "tracksInArtistCount"};
    static final Uri ALL_TRACKS_CONTENT_URI = AudioContract.CONTENT_URI.buildUpon().appendQueryParameter("fullReindex", String.valueOf(true)).appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_ALL).build();

    /* loaded from: classes2.dex */
    public interface CursorConsumer {
        void accept(ColumnIndexableCursor cursor);
    }

    public IndexingQueryHelper(ContentResolver contentResolver) {
        this.contentResolver = contentResolver;
    }

    public void queryAllSongs(CursorConsumer consumer) {
        query(ALL_TRACKS_CONTENT_URI, MUSIC_PROJECTION, consumer);
    }

    public void queryAllPlaylists(CursorConsumer consumer) {
        query(MusicContent.Playlists.CONTENT_URI, PLAYLISTS_PROJECTION, consumer);
    }

    public void queryTrackStatistics(long trackLocalId, CursorConsumer consumer) {
        query(AudioContract.getAudioUri(trackLocalId), TRACK_DATA_PROJECTION, consumer);
    }

    public void queryTrack(Long localId, CursorConsumer consumer) {
        query(AudioContract.getAudioUri(localId.longValue()), MUSIC_PROJECTION, consumer);
    }

    public void queryPlaylist(Long localId, CursorConsumer consumer) {
        query(MusicContent.Playlists.getPlaylistUri(localId.longValue()), PLAYLISTS_PROJECTION, consumer);
    }

    public Collection<String> getUrisToDeleteWhenRemovingTrack(final long localId) {
        if (localId <= 0) {
            StringBuilder sb = new StringBuilder(56);
            sb.append("Invalid id=");
            sb.append(localId);
            sb.append(", returning empty result.");
            Log.e("IndexQueryHelper", sb.toString());
            return Collections.emptyList();
        }
        final ArrayList arrayList = new ArrayList();
        queryTrackStatistics(localId, new CursorConsumer(arrayList, localId) { // from class: com.google.android.music.firebase.appindex.IndexingQueryHelper$$Lambda$0
            private final Collection arg$1;
            private final long arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = arrayList;
                this.arg$2 = localId;
            }

            @Override // com.google.android.music.firebase.appindex.IndexingQueryHelper.CursorConsumer
            public void accept(ColumnIndexableCursor columnIndexableCursor) {
                IndexingQueryHelper.lambda$getUrisToDeleteWhenRemovingTrack$0$IndexingQueryHelper(this.arg$1, this.arg$2, columnIndexableCursor);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$getUrisToDeleteWhenRemovingTrack$0$IndexingQueryHelper(Collection collection, long j, ColumnIndexableCursor columnIndexableCursor) {
        collection.add(IndexableCreator.createUri(j, "track"));
        if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
            if (columnIndexableCursor.getInt("tracksInAlbumCount") <= 1) {
                long j2 = columnIndexableCursor.getLong("album_id");
                if (j2 > 0) {
                    collection.add(IndexableCreator.createUri(j2, "album"));
                }
            }
            if (columnIndexableCursor.getInt("tracksInArtistCount") <= 1) {
                long j3 = columnIndexableCursor.getLong("AlbumArtistId");
                if (j3 > 0) {
                    collection.add(IndexableCreator.createUri(j3, "albumartist"));
                }
            }
        }
    }

    private void query(Uri uri, String[] projection, CursorConsumer consumer) {
        Cursor query = this.contentResolver.query(uri, projection, null, null, null);
        if (query != null) {
            try {
                consumer.accept(ColumnIndexableCursor.newCursor(query));
            } catch (Throwable th) {
                if (query != null) {
                    try {
                        query.close();
                    } catch (Throwable th2) {
                        ThrowableExtension.addSuppressed(th, th2);
                    }
                }
                throw th;
            }
        }
        if (query != null) {
            query.close();
        }
    }
}

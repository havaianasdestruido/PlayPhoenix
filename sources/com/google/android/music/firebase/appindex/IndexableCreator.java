package com.google.android.music.firebase.appindex;

import com.google.android.music.firebase.appindex.IndexingQueryHelper;
import com.google.android.music.log.Log;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.common.base.Optional;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.firebase.appindexing.Indexable;
import com.google.firebase.appindexing.builders.IndexableBuilder;
import com.google.firebase.appindexing.builders.Indexables;
import com.google.firebase.appindexing.builders.MusicAlbumBuilder;
import com.google.firebase.appindexing.builders.MusicGroupBuilder;
import com.google.firebase.appindexing.builders.MusicPlaylistBuilder;
import com.google.firebase.appindexing.builders.MusicRecordingBuilder;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class IndexableCreator {
    private static final String[] ALBUM_ART_PRIORITY = {"AlbumArtLocation", "ArtistArtLocation"};
    private static final String[] ARTIST_ART_PRIORITY = {"ArtistArtLocation", "AlbumArtLocation"};
    private final IndexingQueryHelper queryHelper;

    /* loaded from: classes2.dex */
    static class Batch {
        final Collection<Indexable> indexablesToAdd;
        final Collection<String> urisToDelete;

        public Batch(Collection<Indexable> indexablesToAdd, Collection<String> urisToDelete) {
            this.indexablesToAdd = indexablesToAdd;
            this.urisToDelete = urisToDelete;
        }
    }

    public IndexableCreator(IndexingQueryHelper queryHelper) {
        this.queryHelper = queryHelper;
    }

    public static String createUri(long localId, String type) {
        return String.format("content://play.google.com/music/i/%s/%s?play=1", type, Long.valueOf(localId));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addSongFromCursor(ColumnIndexableCursor cursor, Collection<Indexable> results) {
        if (cursor.getInt("Domain") == 6) {
            Log.v("FirebaseIndexables", "Unexpected domain: podcast, skip.");
            return;
        }
        MusicRecordingBuilder musicRecordingBuilder = Indexables.musicRecordingBuilder();
        musicRecordingBuilder.setName(cursor.getString("title"));
        long j = cursor.getLong("audio_id");
        musicRecordingBuilder.setUrl(createUri(j, "track"));
        setImage(musicRecordingBuilder, cursor, ALBUM_ART_PRIORITY);
        musicRecordingBuilder.setDuration(cursor.getInt("duration"));
        Indexable.Metadata.Builder builder = new Indexable.Metadata.Builder();
        builder.setScore(cursor.getInt("playCount"));
        musicRecordingBuilder.setMetadata(builder);
        builder.setWorksOffline(cursor.getInt("localCopyExists") != 0);
        MusicGroupBuilder musicGroupBuilder = Indexables.musicGroupBuilder();
        musicGroupBuilder.setName(cursor.getString("artist"));
        long j2 = cursor.getLong("artist_id");
        setImage(musicGroupBuilder, cursor, ARTIST_ART_PRIORITY);
        if (j2 != 0) {
            musicGroupBuilder.setUrl(createUri(j2, "albumartist"));
            addToResult(musicGroupBuilder.build(), results);
            musicRecordingBuilder.setByArtist(musicGroupBuilder);
        } else {
            StringBuilder sb = new StringBuilder(69);
            sb.append("Wrong artist artistId=");
            sb.append(j2);
            sb.append(" track=");
            sb.append(j);
            Log.e("FirebaseIndexables", sb.toString());
        }
        MusicAlbumBuilder musicAlbumBuilder = Indexables.musicAlbumBuilder();
        setImage(musicAlbumBuilder, cursor, ALBUM_ART_PRIORITY);
        musicAlbumBuilder.setName(cursor.getString("album"));
        long j3 = cursor.getLong("album_id");
        if (j3 > 0) {
            musicAlbumBuilder.setUrl(createUri(j3, "album"));
            addToResult(musicAlbumBuilder.build(), results);
        }
        musicRecordingBuilder.setInAlbum(musicAlbumBuilder);
        addToResult(musicRecordingBuilder.build(), results);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addPlaylistFromCursor(ColumnIndexableCursor cursor, Collection<Indexable> results) {
        MusicPlaylistBuilder musicPlaylistBuilder = Indexables.musicPlaylistBuilder();
        musicPlaylistBuilder.setName(cursor.getString("playlist_name"));
        musicPlaylistBuilder.setUrl(createUri(cursor.getLong("_id"), "playlist"));
        if (!cursor.isNull("playlist_description")) {
            musicPlaylistBuilder.setDescription(cursor.getString("playlist_description"));
        }
        int i = cursor.getInt("keeponSongCount");
        musicPlaylistBuilder.setMetadata(new Indexable.Metadata.Builder().setWorksOffline(i > 0 && i == cursor.getInt("keeponDownloadedSongCount")));
        addToResult(musicPlaylistBuilder.build(), results);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Batch createIndexables(Collection<IndexData> toIndex) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (IndexData indexData : toIndex) {
            int type = indexData.getType();
            if (type == 0) {
                addIndexablesForTrack(Long.valueOf(indexData.getId()), hashSet);
            } else if (type == 1) {
                addIndexablesToPlaylist(Long.valueOf(indexData.getId()), hashSet);
            } else if (type == 2) {
                removeIndexablesForTrack(indexData.getId(), hashSet2);
            } else if (type == 3) {
                removeIndexablesForPlaylist(indexData.getId(), hashSet2);
            } else {
                StringBuilder sb = new StringBuilder(24);
                sb.append("Unknown type=");
                sb.append(type);
                throw new IllegalStateException(sb.toString());
            }
        }
        return new Batch(hashSet, hashSet2);
    }

    private void removeIndexablesForTrack(long localId, Set<String> toDeleteResult) {
        toDeleteResult.addAll(this.queryHelper.getUrisToDeleteWhenRemovingTrack(localId));
    }

    private void removeIndexablesForPlaylist(long localId, Set<String> toDeleteResult) {
        if (localId < 0) {
            return;
        }
        toDeleteResult.addAll(Collections.singletonList(createUri(localId, "playlist")));
    }

    private void addIndexablesForTrack(final Long localId, final Set<Indexable> result) {
        this.queryHelper.queryTrack(localId, new IndexingQueryHelper.CursorConsumer(this, result, localId) { // from class: com.google.android.music.firebase.appindex.IndexableCreator$$Lambda$0
            private final IndexableCreator arg$1;
            private final Set arg$2;
            private final Long arg$3;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = result;
                this.arg$3 = localId;
            }

            @Override // com.google.android.music.firebase.appindex.IndexingQueryHelper.CursorConsumer
            public void accept(ColumnIndexableCursor columnIndexableCursor) {
                this.arg$1.lambda$addIndexablesForTrack$0$IndexableCreator(this.arg$2, this.arg$3, columnIndexableCursor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$addIndexablesForTrack$0$IndexableCreator(Set set, Long l, ColumnIndexableCursor columnIndexableCursor) {
        if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
            addSongFromCursor(columnIndexableCursor, set);
            return;
        }
        String valueOf = String.valueOf(l);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
        sb.append("Track not found. Id=");
        sb.append(valueOf);
        Log.e("FirebaseIndexables", sb.toString());
    }

    private void addIndexablesToPlaylist(final Long localId, final Set<Indexable> result) {
        this.queryHelper.queryPlaylist(localId, new IndexingQueryHelper.CursorConsumer(this, result, localId) { // from class: com.google.android.music.firebase.appindex.IndexableCreator$$Lambda$1
            private final IndexableCreator arg$1;
            private final Set arg$2;
            private final Long arg$3;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = result;
                this.arg$3 = localId;
            }

            @Override // com.google.android.music.firebase.appindex.IndexingQueryHelper.CursorConsumer
            public void accept(ColumnIndexableCursor columnIndexableCursor) {
                this.arg$1.lambda$addIndexablesToPlaylist$1$IndexableCreator(this.arg$2, this.arg$3, columnIndexableCursor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$addIndexablesToPlaylist$1$IndexableCreator(Set set, Long l, ColumnIndexableCursor columnIndexableCursor) {
        if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
            addPlaylistFromCursor(columnIndexableCursor, set);
            return;
        }
        String valueOf = String.valueOf(l);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
        sb.append("Playlist not found. Id=");
        sb.append(valueOf);
        Log.e("FirebaseIndexables", sb.toString());
    }

    private void addToResult(Indexable indexable, Collection<Indexable> results) {
        results.add(indexable);
    }

    private static void setImage(IndexableBuilder<?> indexableBuilder, final ColumnIndexableCursor cursor, String[] artPriority) {
        Optional firstMatch = FluentIterable.from(artPriority).firstMatch(new Predicate(cursor) { // from class: com.google.android.music.firebase.appindex.IndexableCreator$$Lambda$2
            private final ColumnIndexableCursor arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = cursor;
            }

            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return IndexableCreator.lambda$setImage$2$IndexableCreator(this.arg$1, (String) obj);
            }
        });
        if (firstMatch.isPresent()) {
            indexableBuilder.setImage(cursor.getString((String) firstMatch.get()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$setImage$2$IndexableCreator(ColumnIndexableCursor columnIndexableCursor, String str) {
        return !columnIndexableCursor.isNull(str);
    }
}

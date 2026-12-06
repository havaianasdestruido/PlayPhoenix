package com.google.android.music.icing.database;

import android.content.ContentValues;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.icing.IcingTrack;
import com.google.android.music.store.utils.DatabaseRepositoryHelper;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.store.utils.IdExtractor;
import com.google.android.music.store.utils.Mapper;
import com.google.android.music.utils.ColumnIndexableCursor;
import java.util.Collection;

/* loaded from: classes2.dex */
public class TopTracksDatabaseRepository {
    private DatabaseRepositoryHelper<IcingTrack> mDatabaseRepositoryHelper;

    public TopTracksDatabaseRepository(DatabaseWrapperProvider databaseWrapperProvider) {
        this.mDatabaseRepositoryHelper = new DatabaseRepositoryHelper<>(databaseWrapperProvider, "TOP_TRACKS", "Id", new TrackIdExtractor(), new CursorTrackMapper(), new TrackContentValuesMapper());
    }

    public void add(Collection<IcingTrack> tracks) {
        this.mDatabaseRepositoryHelper.replace(tracks);
    }

    public void deleteNotEqualVersions(int version) {
        DatabaseRepositoryHelper<IcingTrack> databaseRepositoryHelper = this.mDatabaseRepositoryHelper;
        StringBuilder sb = new StringBuilder(22);
        sb.append("Version <> ");
        sb.append(version);
        databaseRepositoryHelper.delete(sb.toString(), null);
    }

    public void clean() {
        this.mDatabaseRepositoryHelper.delete(null, null);
    }

    /* loaded from: classes2.dex */
    private static class TrackIdExtractor implements IdExtractor<IcingTrack> {
        private TrackIdExtractor() {
        }

        @Override // com.google.android.music.store.utils.IdExtractor
        public String getIdAsString(IcingTrack track) {
            return track.getId();
        }
    }

    /* loaded from: classes2.dex */
    private static class TrackContentValuesMapper implements Mapper<IcingTrack, ContentValues> {
        private TrackContentValuesMapper() {
        }

        @Override // com.google.android.music.store.utils.Mapper
        public ContentValues map(IcingTrack track) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PublicContentProviderConstants.Account.NAME_COLUMN, track.getName());
            contentValues.put("Url", track.getUrl());
            contentValues.put("ArtistName", track.getArtistName());
            contentValues.put("Version", Integer.valueOf(track.getVersion()));
            return contentValues;
        }
    }

    /* loaded from: classes2.dex */
    private static class CursorTrackMapper implements Mapper<ColumnIndexableCursor, IcingTrack> {
        private CursorTrackMapper() {
        }

        @Override // com.google.android.music.store.utils.Mapper
        public IcingTrack map(ColumnIndexableCursor cursor) {
            return IcingTrack.newBuilder().setId(cursor.getString("Id")).setName(cursor.getString(PublicContentProviderConstants.Account.NAME_COLUMN)).setUrl(cursor.getString("Url")).setArtistName(cursor.getString("ArtistName")).setVersion(cursor.getInt("Version")).build();
        }
    }
}

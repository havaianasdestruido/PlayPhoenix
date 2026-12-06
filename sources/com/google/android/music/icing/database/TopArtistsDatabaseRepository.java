package com.google.android.music.icing.database;

import android.content.ContentValues;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.icing.IcingArtist;
import com.google.android.music.store.utils.DatabaseRepositoryHelper;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.store.utils.IdExtractor;
import com.google.android.music.store.utils.Mapper;
import com.google.android.music.utils.ColumnIndexableCursor;
import java.util.Collection;

/* loaded from: classes2.dex */
public class TopArtistsDatabaseRepository {
    private DatabaseRepositoryHelper<IcingArtist> mDatabaseRepositoryHelper;

    public TopArtistsDatabaseRepository(DatabaseWrapperProvider databaseWrapperProvider) {
        this.mDatabaseRepositoryHelper = new DatabaseRepositoryHelper<>(databaseWrapperProvider, "TOP_ARTISTS", "Id", new ArtistIdExtractor(), new CursorArtistMapper(), new ArtistContentValuesMapper());
    }

    public void add(Collection<IcingArtist> artists) {
        this.mDatabaseRepositoryHelper.replace(artists);
    }

    public void deleteNotEqualVersions(int version) {
        DatabaseRepositoryHelper<IcingArtist> databaseRepositoryHelper = this.mDatabaseRepositoryHelper;
        StringBuilder sb = new StringBuilder(22);
        sb.append("Version <> ");
        sb.append(version);
        databaseRepositoryHelper.delete(sb.toString(), null);
    }

    public void clean() {
        this.mDatabaseRepositoryHelper.delete(null, null);
    }

    /* loaded from: classes2.dex */
    private static class ArtistIdExtractor implements IdExtractor<IcingArtist> {
        private ArtistIdExtractor() {
        }

        @Override // com.google.android.music.store.utils.IdExtractor
        public String getIdAsString(IcingArtist artist) {
            return artist.getId();
        }
    }

    /* loaded from: classes2.dex */
    private static class ArtistContentValuesMapper implements Mapper<IcingArtist, ContentValues> {
        private ArtistContentValuesMapper() {
        }

        @Override // com.google.android.music.store.utils.Mapper
        public ContentValues map(IcingArtist artist) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PublicContentProviderConstants.Account.NAME_COLUMN, artist.getName());
            contentValues.put("Url", artist.getUrl());
            contentValues.put("Version", Integer.valueOf(artist.getVersion()));
            return contentValues;
        }
    }

    /* loaded from: classes2.dex */
    private static class CursorArtistMapper implements Mapper<ColumnIndexableCursor, IcingArtist> {
        private CursorArtistMapper() {
        }

        @Override // com.google.android.music.store.utils.Mapper
        public IcingArtist map(ColumnIndexableCursor cursor) {
            return IcingArtist.newBuilder().setId(cursor.getString("Id")).setName(cursor.getString(PublicContentProviderConstants.Account.NAME_COLUMN)).setUrl(cursor.getString("Url")).setVersion(cursor.getInt("Version")).build();
        }
    }
}

package com.google.android.music.icing.database;

import android.content.ContentValues;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.icing.IcingAlbum;
import com.google.android.music.store.utils.DatabaseRepositoryHelper;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.store.utils.IdExtractor;
import com.google.android.music.store.utils.Mapper;
import com.google.android.music.utils.ColumnIndexableCursor;
import java.util.Collection;

/* loaded from: classes2.dex */
public class TopAlbumsDatabaseRepository {
    private DatabaseRepositoryHelper<IcingAlbum> mDatabaseRepositoryHelper;

    public TopAlbumsDatabaseRepository(DatabaseWrapperProvider databaseWrapperProvider) {
        this.mDatabaseRepositoryHelper = new DatabaseRepositoryHelper<>(databaseWrapperProvider, "TOP_ALBUMS", "Id", new AlbumIdExtractor(), new CursorAlbumMapper(), new AlbumContentValuesMapper());
    }

    public void add(Collection<IcingAlbum> albums) {
        this.mDatabaseRepositoryHelper.replace(albums);
    }

    public void deleteNotEqualVersions(int version) {
        DatabaseRepositoryHelper<IcingAlbum> databaseRepositoryHelper = this.mDatabaseRepositoryHelper;
        StringBuilder sb = new StringBuilder(22);
        sb.append("Version <> ");
        sb.append(version);
        databaseRepositoryHelper.delete(sb.toString(), null);
    }

    public void clean() {
        this.mDatabaseRepositoryHelper.delete(null, null);
    }

    /* loaded from: classes2.dex */
    private static class AlbumIdExtractor implements IdExtractor<IcingAlbum> {
        private AlbumIdExtractor() {
        }

        @Override // com.google.android.music.store.utils.IdExtractor
        public String getIdAsString(IcingAlbum album) {
            return album.getId();
        }
    }

    /* loaded from: classes2.dex */
    private static class AlbumContentValuesMapper implements Mapper<IcingAlbum, ContentValues> {
        private AlbumContentValuesMapper() {
        }

        @Override // com.google.android.music.store.utils.Mapper
        public ContentValues map(IcingAlbum album) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PublicContentProviderConstants.Account.NAME_COLUMN, album.getName());
            contentValues.put("Url", album.getUrl());
            contentValues.put("ArtistName", album.getArtistName());
            contentValues.put("Version", Integer.valueOf(album.getVersion()));
            return contentValues;
        }
    }

    /* loaded from: classes2.dex */
    private static class CursorAlbumMapper implements Mapper<ColumnIndexableCursor, IcingAlbum> {
        private CursorAlbumMapper() {
        }

        @Override // com.google.android.music.store.utils.Mapper
        public IcingAlbum map(ColumnIndexableCursor cursor) {
            return IcingAlbum.newBuilder().setId(cursor.getString("Id")).setName(cursor.getString(PublicContentProviderConstants.Account.NAME_COLUMN)).setUrl(cursor.getString("Url")).setArtistName(cursor.getString("ArtistName")).setVersion(cursor.getInt("Version")).build();
        }
    }
}

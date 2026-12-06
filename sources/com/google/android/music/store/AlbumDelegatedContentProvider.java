package com.google.android.music.store;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.music.content.providers.BaseDelegatedContentProvider;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.MainstageContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.NautilusContentProviderHelper;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class AlbumDelegatedContentProvider extends BaseDelegatedContentProvider {
    private static HashMap<String, String> sAlbumArtistClustersProjectionMap;
    private Context mContext;
    private ExecutorService mExecutor;
    private MusicPreferences mMusicPreferences;
    private Store mStore;
    private final int ALL_ALBUMS = 401;
    private UriMatcher mUriMatcher = new UriMatcher(0);

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        sAlbumArtistClustersProjectionMap = hashMap;
        MusicContentProvider.addMappings(hashMap, "_id", "c_album_id", "album_id", "c_album_id", "album_name", "c_album", "album_sort", "c_canonicalAlbum", "album_art", "(SELECT AlbumArtLocation FROM MUSIC as t1 WHERE t1.AlbumId=MUSIC.AlbumId AND t1.AlbumArtLocation NOT NULL ORDER BY LocalCopyType DESC LIMIT 1)", "album_artist", "c_artist", "album_artist_sort", "c_canonicalArtist", "album_artist_id", "c_artistId", "SongCount", "c_songCount", "KeepOnId", "KEEPON.KeepOnId", "album_description_attr_license_url", "null", "hasLocal", "EXISTS(select 1 from MUSIC WHERE AlbumId=c_album_id AND LocalCopyType IN (100,200,300) LIMIT 1)", "hasRemote", "EXISTS(select 1 from MUSIC WHERE AlbumId=c_album_id AND LocalCopyType != 300 LIMIT 1)");
    }

    public AlbumDelegatedContentProvider(Context context, Store store, ExecutorService executor, MusicPreferences musicPreferences) {
        this.mContext = context;
        this.mStore = store;
        this.mExecutor = executor;
        this.mMusicPreferences = musicPreferences;
        addUri("album", 401);
        addUri("album/artists", 403);
        addUri("album/store", 404);
        addUri("album/*", 402);
    }

    private void addUri(String path, int code) {
        this.mUriMatcher.addURI("com.google.android.music.MusicContent", path, code);
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        int deletePersistentNautilusTracksFromAlbum;
        boolean z;
        int match = this.mUriMatcher.match(uri);
        if (match != 402) {
            deletePersistentNautilusTracksFromAlbum = 0;
            z = false;
        } else {
            long parseLong = Long.parseLong(uri.getLastPathSegment());
            if ("NAUTILUS".equals(uri.getQueryParameter("deleteMode"))) {
                deletePersistentNautilusTracksFromAlbum = this.mStore.deletePersistentNautilusTracksFromAlbum(parseLong);
                z = deletePersistentNautilusTracksFromAlbum > 0;
            } else {
                throw new UnsupportedOperationException("Full deletion not supported on Albums.");
            }
        }
        ContentResolver contentResolver = this.mContext.getContentResolver();
        contentResolver.notifyChange(uri, (ContentObserver) null, z);
        if (match == 402) {
            contentResolver.notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
        } else {
            contentResolver.notifyChange(MusicContent.Recent.CONTENT_URI, (ContentObserver) null, false);
            contentResolver.notifyChange(MainstageContract.CONTENT_URI, (ContentObserver) null, false);
        }
        return deletePersistentNautilusTracksFromAlbum;
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public String getType(Uri uri) {
        switch (this.mUriMatcher.match(uri)) {
            case 401:
            case 403:
            case 404:
                return "vnd.android.cursor.dir/vnd.google.music.album";
            case 402:
                return "vnd.android.cursor.item/vnd.google.music.album";
            default:
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 12);
                sb.append("Unknown URI ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return query(uri, projection, selection, selectionArgs, sortOrder, null);
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
        MusicContentQuery musicContentQuery = new MusicContentQuery(uri, projection, selection, selectionArgs, sortOrder, cancellationSignal);
        MusicContentQueryState musicContentQueryState = new MusicContentQueryState(musicContentQuery);
        switch (this.mUriMatcher.match(uri)) {
            case 401:
                return getAllAlbumsCursor(musicContentQuery, musicContentQueryState);
            case 402:
                return getAlbumIdCursor(musicContentQuery, musicContentQueryState);
            case 403:
                return getAllAlbumsSortedByArtistCursor(musicContentQuery, musicContentQueryState);
            case 404:
                return getPurchasedAlbumsCursor(musicContentQuery, musicContentQueryState);
            default:
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 12);
                sb.append("Unknown URI ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public List<Pair<String, String>> getSupportedUris() {
        return ImmutableList.of(new Pair("com.google.android.music.MusicContent", "album"), new Pair("com.google.android.music.MusicContent", "album/artists"), new Pair("com.google.android.music.MusicContent", "album/store"), new Pair("com.google.android.music.MusicContent", "album/*"));
    }

    private Cursor getAllAlbumsCursor(MusicContentQuery query, MusicContentQueryState queryState) {
        String str;
        String str2;
        String concat;
        String concat2;
        int musicFilterIndex = MusicContentProvider.getMusicFilterIndex(query.uri);
        if (queryState.existsCheck) {
            queryState.qb.setTables("MUSIC");
        } else if (MusicContentProvider.hasCount(query.projectionIn)) {
            if (musicFilterIndex == 0 && !this.mMusicPreferences.isExplicitRestrictedByParentControl()) {
                return MusicContentProvider.countGroups(this.mStore, "MUSIC", "AlbumId");
            }
            MusicContentProvider.appendMusicFilteringCondition(queryState.conditions, musicFilterIndex, false, this.mMusicPreferences.isExplicitRestrictedByParentControl());
            return MusicContentProvider.countGroups(this.mStore, "MUSIC", "AlbumIdSourceText", queryState.conditions.toString());
        } else {
            String queryParameter = query.uri.getQueryParameter("metajamId");
            boolean z = !TextUtils.isEmpty(queryParameter);
            if (z) {
                StringBuilder sb = queryState.conditions;
                String valueOf = String.valueOf("StoreAlbumId=");
                String valueOf2 = String.valueOf(DbUtils.quoteStringValue(queryParameter));
                MusicContentProvider.appendAndCondition(sb, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
            }
            if (musicFilterIndex != 3 || z) {
                str = "MUSIC LEFT  JOIN KEEPON ON (MUSIC.AlbumId = KEEPON.AlbumId) ";
            } else {
                str = "MUSIC INDEXED BY MUSIC_DOMAIN_ALBUMID_SOURCE_TEXT_INDEX  LEFT  JOIN KEEPON ON (MUSIC.AlbumId = KEEPON.AlbumId) ";
            }
            queryState.qb.setTables(str);
            queryState.groupBy = "MUSIC.AlbumIdSourceText";
            query.sortOrder = "MUSIC.AlbumIdSourceText";
            String queryParameter2 = query.uri.getQueryParameter("order");
            if (queryParameter2 != null && queryParameter2.length() > 0) {
                if ("artist".equals(queryParameter2)) {
                    query.sortOrder = "MUSIC.CanonicalAlbumArtist, MUSIC.CanonicalAlbum";
                } else if (!"album".equals(queryParameter2)) {
                    String valueOf3 = String.valueOf(queryParameter2);
                    throw new IllegalArgumentException(valueOf3.length() != 0 ? "Invalid album sort parameter: ".concat(valueOf3) : new String("Invalid album sort parameter: "));
                }
            }
            StringBuilder sb2 = new StringBuilder();
            MusicContentProvider.appendMusicFilteringCondition(sb2, musicFilterIndex, false, this.mMusicPreferences.isExplicitRestrictedByParentControl());
            String str3 = "";
            if (sb2.length() > 0) {
                String valueOf4 = String.valueOf(sb2.toString());
                str2 = valueOf4.length() != 0 ? " WHERE ".concat(valueOf4) : new String(" WHERE ");
            } else {
                str2 = "";
            }
            StringBuilder sb3 = queryState.conditions;
            if (queryState.groupBy == null) {
                concat = "";
            } else {
                String valueOf5 = String.valueOf(queryState.groupBy);
                concat = valueOf5.length() != 0 ? " GROUP BY ".concat(valueOf5) : new String(" GROUP BY ");
            }
            if (query.sortOrder == null) {
                concat2 = "";
            } else {
                String valueOf6 = String.valueOf(query.sortOrder);
                concat2 = valueOf6.length() != 0 ? " ORDER BY ".concat(valueOf6) : new String(" ORDER BY ");
            }
            if (queryState.limit != null) {
                String valueOf7 = String.valueOf(queryState.limit);
                str3 = valueOf7.length() != 0 ? " LIMIT ".concat(valueOf7) : new String(" LIMIT ");
            }
            StringBuilder sb4 = new StringBuilder(String.valueOf(str2).length() + 65 + String.valueOf(concat).length() + String.valueOf(concat2).length() + String.valueOf(str3).length());
            sb4.append("MUSIC.AlbumIdSourceText IN (SELECT AlbumIdSourceText FROM MUSIC");
            sb4.append(str2);
            sb4.append(concat);
            sb4.append(concat2);
            sb4.append(str3);
            sb4.append(") ");
            MusicContentProvider.appendAndCondition(sb3, sb4.toString());
            queryState.limit = null;
        }
        MusicContentProvider.appendMusicFilteringCondition(queryState.conditions, musicFilterIndex, false, this.mMusicPreferences.isExplicitRestrictedByParentControl());
        queryState.projection = MusicContentProvider.sAlbumsProjectionMap;
        return MusicContentProvider.executeQueryWithState(this.mContext, this.mStore, query, queryState);
    }

    private Cursor getAlbumIdCursor(MusicContentQuery query, MusicContentQueryState queryState) {
        String lastPathSegment = query.uri.getLastPathSegment();
        if (MusicUtils.isNautilusId(lastPathSegment)) {
            if (query.uri.getBooleanQueryParameter("onlyInDb", false)) {
                StringBuilder sb = queryState.conditions;
                String valueOf = String.valueOf("StoreAlbumId=");
                String valueOf2 = String.valueOf(DbUtils.quoteStringValue(lastPathSegment));
                MusicContentProvider.appendAndCondition(sb, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
            } else {
                NautilusContentProviderHelper.NautilusQueryResult query2 = NautilusContentProviderHelper.query(this.mExecutor, this.mContext, this.mUriMatcher.match(query.uri), query.uri, lastPathSegment, query.projectionIn);
                if (query2 == null) {
                    return null;
                }
                queryState.nautilusCursor = query2.getCursor();
                String l = Long.toString(query2.getLocalId());
                StringBuilder sb2 = queryState.conditions;
                String valueOf3 = String.valueOf("MUSIC.AlbumId=");
                String valueOf4 = String.valueOf(l);
                MusicContentProvider.appendAndCondition(sb2, valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3));
            }
        } else {
            StringBuilder sb3 = queryState.conditions;
            String valueOf5 = String.valueOf("MUSIC.AlbumId=");
            String valueOf6 = String.valueOf(lastPathSegment);
            MusicContentProvider.appendAndCondition(sb3, valueOf6.length() != 0 ? valueOf5.concat(valueOf6) : new String(valueOf5));
        }
        if (queryState.existsCheck || MusicContentProvider.hasCount(query.projectionIn)) {
            queryState.qb.setTables("MUSIC");
        } else {
            queryState.qb.setTables("MUSIC LEFT  JOIN KEEPON ON (MUSIC.AlbumId = KEEPON.AlbumId) ");
            queryState.groupBy = "MUSIC.AlbumId";
        }
        query.sortOrder = null;
        queryState.projection = MusicContentProvider.sAlbumsProjectionMap;
        return MusicContentProvider.executeQueryWithState(this.mContext, this.mStore, query, queryState);
    }

    private Cursor getAllAlbumsSortedByArtistCursor(MusicContentQuery query, MusicContentQueryState queryState) {
        if (queryState.existsCheck || MusicContentProvider.hasCount(query.projectionIn)) {
            throw new UnsupportedOperationException();
        }
        StringBuilder sb = new StringBuilder();
        String filter = Filters.getFilter(MusicContentProvider.getMusicFilterIndex(query.uri));
        boolean z = filter.length() > 0;
        sb.setLength(0);
        sb.append("SELECT ");
        sb.append(DbUtils.formatProjection(query.projectionIn, sAlbumArtistClustersProjectionMap));
        sb.append(" FROM (SELECT AlbumId AS c_album_id, Album AS c_album, AlbumArtist AS c_artist, AlbumArtistId AS c_artistId, CanonicalAlbumArtist AS c_canonicalArtist, CanonicalAlbum AS c_canonicalAlbum, count(distinct(SongId)) AS c_songCount FROM MUSIC");
        if (z) {
            sb.append(" WHERE ");
            sb.append(filter);
        }
        sb.append(" GROUP BY AlbumId, AlbumArtistId UNION SELECT AlbumId AS c_album_id, Album AS c_album, Artist AS c_artist, ArtistId AS c_artistId, CanonicalArtist AS c_canonicalArtist, CanonicalAlbum AS c_canonicalAlbum, count(distinct(SongId)) AS c_songCount FROM MUSIC WHERE (ArtistId<>AlbumArtistId) AND EXISTS(SELECT 1 FROM MUSIC AS m WHERE m.AlbumArtistId=MUSIC.ArtistId");
        if (z) {
            sb.append(" AND ");
            sb.append(filter);
        }
        sb.append(" LIMIT 1) ");
        if (z) {
            sb.append(" AND ");
            sb.append(filter);
        }
        sb.append(" GROUP BY AlbumId, ArtistId) LEFT JOIN KEEPON ON (c_album_id=AlbumId) ORDER BY c_canonicalArtist, c_canonicalAlbum");
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            ColumnIndexableCursor rawQuery = beginRead.rawQuery(sb.toString(), null);
            if (rawQuery != null) {
                rawQuery.setNotificationUri(this.mContext.getContentResolver(), query.uri);
                rawQuery.getCount();
            }
            return rawQuery;
        } finally {
            this.mStore.endRead(beginRead);
        }
    }

    private Cursor getPurchasedAlbumsCursor(MusicContentQuery query, MusicContentQueryState queryState) {
        String queryParameter = query.uri.getQueryParameter("storeAlbumId");
        boolean z = !TextUtils.isEmpty(queryParameter);
        if (z) {
            StringBuilder sb = queryState.conditions;
            String valueOf = String.valueOf("StoreAlbumId=");
            String valueOf2 = String.valueOf(DbUtils.quoteStringValue(queryParameter));
            MusicContentProvider.appendAndCondition(sb, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        } else {
            MusicContentProvider.appendMusicFilteringCondition(queryState.conditions, query.uri, true, this.mMusicPreferences.isExplicitRestrictedByParentControl());
        }
        MusicContentProvider.appendAndCondition(queryState.conditions, "TrackType IN (2,3,1)");
        if (queryState.existsCheck || MusicContentProvider.hasCount(query.projectionIn)) {
            queryState.qb.setTables("MUSIC");
            query.sortOrder = null;
        } else {
            queryState.qb.setTables("MUSIC LEFT  JOIN KEEPON ON (MUSIC.AlbumId = KEEPON.AlbumId) ");
            queryState.groupBy = "MUSIC.AlbumId";
            if (z) {
                query.sortOrder = null;
            } else {
                query.sortOrder = "MUSIC.CanonicalAlbum";
                String queryParameter2 = query.uri.getQueryParameter("order");
                if (queryParameter2 != null && queryParameter2.length() > 0) {
                    if ("artist".equals(queryParameter2)) {
                        query.sortOrder = "MUSIC.CanonicalAlbumArtist, MUSIC.CanonicalAlbum";
                    } else if (!"album".equals(queryParameter2)) {
                        String valueOf3 = String.valueOf(queryParameter2);
                        throw new IllegalArgumentException(valueOf3.length() != 0 ? "Invalid album sort parameter: ".concat(valueOf3) : new String("Invalid album sort parameter: "));
                    }
                }
            }
        }
        queryState.projection = MusicContentProvider.sAlbumsProjectionMap;
        return MusicContentProvider.executeQueryWithState(this.mContext, this.mStore, query, queryState);
    }
}

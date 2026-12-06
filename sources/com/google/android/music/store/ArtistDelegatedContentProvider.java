package com.google.android.music.store;

import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.music.content.providers.BaseDelegatedContentProvider;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.NautilusContentProviderHelper;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class ArtistDelegatedContentProvider extends BaseDelegatedContentProvider {
    private Context mContext;
    private ExecutorService mExecutor;
    private MusicPreferences mMusicPreferences;
    private Store mStore;
    private List<Pair<String, String>> mSupportedUris = new ArrayList();
    private UriMatcher mUriMatcher = new UriMatcher(0);

    public ArtistDelegatedContentProvider(Context context, Store store, ExecutorService executor, MusicPreferences musicPreferences) {
        this.mContext = context;
        this.mStore = store;
        this.mExecutor = executor;
        this.mMusicPreferences = musicPreferences;
        addUri("artists", 500);
        addUri("artists/*", 501);
        addUri("artists/*/album", 502);
        addUri("artists/*/topsongs", 503);
        addUri("artists/*/artists", 504);
        addUri("artists/*/artUrl", 505);
    }

    private void addUri(String path, int code) {
        this.mUriMatcher.addURI("com.google.android.music.MusicContent", path, code);
        this.mSupportedUris.add(new Pair<>("com.google.android.music.MusicContent", path));
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public String getType(Uri uri) {
        switch (this.mUriMatcher.match(uri)) {
            case 500:
            case 501:
            case 504:
                return "vnd.android.cursor.dir/vnd.google.music.artist";
            case 502:
                return "vnd.android.cursor.dir/vnd.google.music.album";
            case 503:
                return "vnd.android.cursor.item/vnd.google.xaudio";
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
            case 500:
                return getAllArtistsCursor(musicContentQuery, musicContentQueryState);
            case 501:
                return getArtistByIdCursor(musicContentQuery, musicContentQueryState);
            case 502:
                return getAlbumsForArtistCursor(musicContentQuery, musicContentQueryState);
            case 503:
                return getTopSongsForArtistCursor(musicContentQuery);
            case 504:
                return getRelatedArtistsForArtistCursor(musicContentQuery);
            case 505:
                return getArtistArtUrlCursor(musicContentQuery);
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
        return ImmutableList.copyOf((Collection) this.mSupportedUris);
    }

    private Cursor getAllArtistsCursor(MusicContentQuery query, MusicContentQueryState queryState) {
        String str;
        String concat;
        String concat2;
        int musicFilterIndex = MusicContentProvider.getMusicFilterIndex(query.uri);
        String str2 = "MUSIC";
        if (queryState.existsCheck) {
            queryState.qb.setTables("MUSIC");
        } else if (MusicContentProvider.hasCount(query.projectionIn)) {
            if (musicFilterIndex == 0 && !this.mMusicPreferences.isExplicitRestrictedByParentControl()) {
                return MusicContentProvider.countGroups(this.mStore, "MUSIC", "AlbumArtistId");
            }
            MusicContentProvider.appendMusicFilteringCondition(queryState.conditions, musicFilterIndex, false, this.mMusicPreferences.isExplicitRestrictedByParentControl());
            return MusicContentProvider.countGroups(this.mStore, "MUSIC", "CanonicalAlbumArtist", queryState.conditions.toString());
        } else {
            String queryParameter = query.uri.getQueryParameter("metajamId");
            boolean z = !TextUtils.isEmpty(queryParameter);
            if (z) {
                StringBuilder sb = queryState.conditions;
                String valueOf = String.valueOf("ArtistMetajamId=");
                String valueOf2 = String.valueOf(DbUtils.quoteStringValue(queryParameter));
                MusicContentProvider.appendAndCondition(sb, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
            }
            if (musicFilterIndex != 4 && musicFilterIndex != 5 && !z && !this.mMusicPreferences.isExplicitRestrictedByParentControl()) {
                str2 = "MUSIC INDEXED BY MUSIC_DOMAIN_CANONICAL_ALBUM_ARTIST_INDEX";
            }
            queryState.qb.setTables(str2);
            queryState.groupBy = "MUSIC.CanonicalAlbumArtist";
            query.sortOrder = "MUSIC.CanonicalAlbumArtist";
            StringBuilder sb2 = new StringBuilder();
            MusicContentProvider.appendMusicFilteringCondition(sb2, musicFilterIndex, false, this.mMusicPreferences.isExplicitRestrictedByParentControl());
            String str3 = "";
            if (sb2.length() > 0) {
                String valueOf3 = String.valueOf(sb2.toString());
                str = valueOf3.length() != 0 ? " WHERE ".concat(valueOf3) : new String(" WHERE ");
            } else {
                str = "";
            }
            StringBuilder sb3 = queryState.conditions;
            if (queryState.groupBy == null) {
                concat = "";
            } else {
                String valueOf4 = String.valueOf(queryState.groupBy);
                concat = valueOf4.length() != 0 ? " GROUP BY ".concat(valueOf4) : new String(" GROUP BY ");
            }
            if (query.sortOrder == null) {
                concat2 = "";
            } else {
                String valueOf5 = String.valueOf(query.sortOrder);
                concat2 = valueOf5.length() != 0 ? " ORDER BY ".concat(valueOf5) : new String(" ORDER BY ");
            }
            if (queryState.limit != null) {
                String valueOf6 = String.valueOf(queryState.limit);
                str3 = valueOf6.length() != 0 ? " LIMIT ".concat(valueOf6) : new String(" LIMIT ");
            }
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 71 + String.valueOf(concat).length() + String.valueOf(concat2).length() + String.valueOf(str3).length());
            sb4.append("MUSIC.CanonicalAlbumArtist IN (SELECT CanonicalAlbumArtist FROM MUSIC");
            sb4.append(str);
            sb4.append(concat);
            sb4.append(concat2);
            sb4.append(str3);
            sb4.append(") ");
            MusicContentProvider.appendAndCondition(sb3, sb4.toString());
            queryState.limit = null;
        }
        queryState.projection = MusicContentProvider.sAlbumArtistsProjectionMap;
        MusicContentProvider.appendMusicFilteringCondition(queryState.conditions, musicFilterIndex, false, this.mMusicPreferences.isExplicitRestrictedByParentControl());
        return MusicContentProvider.executeQueryWithState(this.mContext, this.mStore, query, queryState);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #0 {all -> 0x00c5, blocks: (B:10:0x003c, B:13:0x0042, B:16:0x004b, B:18:0x0056, B:20:0x0073, B:22:0x0079, B:25:0x008b, B:27:0x00b0, B:17:0x0051), top: B:33:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.database.Cursor getArtistByIdCursor(com.google.android.music.store.MusicContentQuery r20, com.google.android.music.store.MusicContentQueryState r21) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            r2 = r21
            android.content.UriMatcher r3 = r1.mUriMatcher
            android.net.Uri r4 = r0.uri
            int r7 = r3.match(r4)
            android.net.Uri r3 = r0.uri
            java.lang.String r9 = r3.getLastPathSegment()
            boolean r3 = com.google.android.music.utils.MusicUtils.isNautilusId(r9)
            if (r3 == 0) goto L2f
            java.util.concurrent.ExecutorService r5 = r1.mExecutor
            android.content.Context r6 = r1.mContext
            android.net.Uri r8 = r0.uri
            java.lang.String[] r10 = r0.projectionIn
            com.google.android.music.store.NautilusContentProviderHelper$NautilusQueryResult r0 = com.google.android.music.store.NautilusContentProviderHelper.query(r5, r6, r7, r8, r9, r10)
            if (r0 != 0) goto L2a
            r0 = 0
            goto L2e
        L2a:
            android.database.Cursor r0 = r0.getCursor()
        L2e:
            return r0
        L2f:
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]
            r4 = 0
            r3[r4] = r9
            com.google.android.music.store.Store r4 = r1.mStore
            com.google.android.music.store.DatabaseWrapper r4 = r4.beginRead()
            boolean r5 = r2.existsCheck     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r6 = "MUSIC"
            if (r5 != 0) goto L51
            java.lang.String[] r5 = r0.projectionIn     // Catch: java.lang.Throwable -> Lc5
            boolean r5 = com.google.android.music.store.MusicContentProvider.hasCount(r5)     // Catch: java.lang.Throwable -> Lc5
            if (r5 == 0) goto L4b
            goto L51
        L4b:
            android.database.sqlite.SQLiteQueryBuilder r5 = r2.qb     // Catch: java.lang.Throwable -> Lc5
            r5.setTables(r6)     // Catch: java.lang.Throwable -> Lc5
            goto L56
        L51:
            android.database.sqlite.SQLiteQueryBuilder r5 = r2.qb     // Catch: java.lang.Throwable -> Lc5
            r5.setTables(r6)     // Catch: java.lang.Throwable -> Lc5
        L56:
            android.database.sqlite.SQLiteQueryBuilder r5 = r2.qb     // Catch: java.lang.Throwable -> Lc5
            java.util.HashMap<java.lang.String, java.lang.String> r7 = com.google.android.music.store.MusicContentProvider.sAlbumArtistsProjectionMap     // Catch: java.lang.Throwable -> Lc5
            r5.setProjectionMap(r7)     // Catch: java.lang.Throwable -> Lc5
            android.database.sqlite.SQLiteQueryBuilder r11 = r2.qb     // Catch: java.lang.Throwable -> Lc5
            java.lang.String[] r12 = r0.projectionIn     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r13 = "MUSIC.AlbumArtistId=?"
            java.lang.String r15 = "MUSIC.AlbumArtistId"
            r16 = 0
            r17 = 0
            r18 = 0
            r10 = r4
            r14 = r3
            com.google.android.music.utils.ColumnIndexableCursor r5 = r10.query(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Lc5
            if (r5 == 0) goto L8b
            int r7 = r5.getCount()     // Catch: java.lang.Throwable -> Lc5
            if (r7 <= 0) goto L8b
            android.content.Context r2 = r1.mContext     // Catch: java.lang.Throwable -> Lc5
            android.content.ContentResolver r2 = r2.getContentResolver()     // Catch: java.lang.Throwable -> Lc5
            android.net.Uri r0 = r0.uri     // Catch: java.lang.Throwable -> Lc5
            r5.setNotificationUri(r2, r0)     // Catch: java.lang.Throwable -> Lc5
            com.google.android.music.store.Store r0 = r1.mStore
            r0.endRead(r4)
            return r5
        L8b:
            com.google.android.music.utils.IOUtils.safeClose(r5)     // Catch: java.lang.Throwable -> Lc5
            android.database.sqlite.SQLiteQueryBuilder r5 = r2.qb     // Catch: java.lang.Throwable -> Lc5
            r5.setTables(r6)     // Catch: java.lang.Throwable -> Lc5
            android.database.sqlite.SQLiteQueryBuilder r5 = r2.qb     // Catch: java.lang.Throwable -> Lc5
            java.util.HashMap<java.lang.String, java.lang.String> r6 = com.google.android.music.store.MusicContentProvider.sTrackArtistsProjectionMap     // Catch: java.lang.Throwable -> Lc5
            r5.setProjectionMap(r6)     // Catch: java.lang.Throwable -> Lc5
            android.database.sqlite.SQLiteQueryBuilder r11 = r2.qb     // Catch: java.lang.Throwable -> Lc5
            java.lang.String[] r12 = r0.projectionIn     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r13 = "MUSIC.ArtistId=?"
            java.lang.String r15 = "MUSIC.ArtistId"
            r16 = 0
            r17 = 0
            r18 = 0
            r10 = r4
            r14 = r3
            com.google.android.music.utils.ColumnIndexableCursor r2 = r10.query(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Lc5
            if (r2 == 0) goto Lbe
            android.content.Context r3 = r1.mContext     // Catch: java.lang.Throwable -> Lc5
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Throwable -> Lc5
            android.net.Uri r0 = r0.uri     // Catch: java.lang.Throwable -> Lc5
            r2.setNotificationUri(r3, r0)     // Catch: java.lang.Throwable -> Lc5
            r2.getCount()     // Catch: java.lang.Throwable -> Lc5
        Lbe:
            com.google.android.music.store.Store r0 = r1.mStore
            r0.endRead(r4)
            return r2
        Lc5:
            r0 = move-exception
            com.google.android.music.store.Store r2 = r1.mStore
            r2.endRead(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.ArtistDelegatedContentProvider.getArtistByIdCursor(com.google.android.music.store.MusicContentQuery, com.google.android.music.store.MusicContentQueryState):android.database.Cursor");
    }

    private Cursor getAlbumsForArtistCursor(MusicContentQuery query, MusicContentQueryState queryState) {
        int match = this.mUriMatcher.match(query.uri);
        String str = query.uri.getPathSegments().get(1);
        if (MusicUtils.isNautilusId(str)) {
            if (isDownloadedOnlyMode()) {
                MatrixCursor matrixCursor = new MatrixCursor(query.projectionIn, 0);
                matrixCursor.setNotificationUri(this.mContext.getContentResolver(), query.uri);
                return matrixCursor;
            }
            NautilusContentProviderHelper.NautilusQueryResult query2 = NautilusContentProviderHelper.query(this.mExecutor, this.mContext, match, query.uri, str, query.projectionIn);
            if (query2 == null) {
                return null;
            }
            return query2.getCursor();
        }
        if (queryState.existsCheck || MusicContentProvider.hasCount(query.projectionIn)) {
            queryState.qb.setTables("MUSIC");
            query.sortOrder = null;
        } else {
            queryState.qb.setTables("MUSIC LEFT  JOIN KEEPON ON (MUSIC.AlbumId = KEEPON.AlbumId) ");
            queryState.groupBy = "MUSIC.AlbumId";
            query.sortOrder = "MUSIC.CanonicalAlbum";
        }
        queryState.projection = MusicContentProvider.sAlbumsProjectionMap;
        StringBuilder sb = queryState.conditions;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 39 + String.valueOf(str).length());
        sb2.append("MUSIC.AlbumArtistId=");
        sb2.append(str);
        sb2.append(" OR ");
        sb2.append("MUSIC");
        sb2.append(".");
        sb2.append("ArtistId");
        sb2.append("=");
        sb2.append(str);
        MusicContentProvider.appendAndCondition(sb, sb2.toString());
        MusicContentProvider.appendMusicFilteringCondition(queryState.conditions, query.uri, true, this.mMusicPreferences.isExplicitRestrictedByParentControl());
        return MusicContentProvider.executeQueryWithState(this.mContext, this.mStore, query, queryState);
    }

    private Cursor getTopSongsForArtistCursor(MusicContentQuery query) {
        int match = this.mUriMatcher.match(query.uri);
        if (isDownloadedOnlyMode()) {
            MatrixCursor matrixCursor = new MatrixCursor(query.projectionIn, 0);
            matrixCursor.setNotificationUri(this.mContext.getContentResolver(), query.uri);
            return matrixCursor;
        }
        String str = query.uri.getPathSegments().get(1);
        if (MusicUtils.isNautilusId(str)) {
            NautilusContentProviderHelper.NautilusQueryResult query2 = NautilusContentProviderHelper.query(this.mExecutor, this.mContext, match, query.uri, str, query.projectionIn);
            if (query2 != null) {
                return query2.getCursor();
            }
            return null;
        }
        throw new IllegalArgumentException("Top songs query is only supported fornautilus artists.");
    }

    private Cursor getRelatedArtistsForArtistCursor(MusicContentQuery query) {
        int match = this.mUriMatcher.match(query.uri);
        if (isDownloadedOnlyMode()) {
            MatrixCursor matrixCursor = new MatrixCursor(query.projectionIn, 0);
            matrixCursor.setNotificationUri(this.mContext.getContentResolver(), query.uri);
            return matrixCursor;
        }
        String str = query.uri.getPathSegments().get(1);
        if (MusicUtils.isNautilusId(str)) {
            NautilusContentProviderHelper.NautilusQueryResult query2 = NautilusContentProviderHelper.query(this.mExecutor, this.mContext, match, query.uri, str, query.projectionIn);
            if (query2 != null) {
                return query2.getCursor();
            }
            return null;
        }
        throw new IllegalArgumentException("Related artists query is only supported fornautilus artists.");
    }

    private Cursor getArtistArtUrlCursor(MusicContentQuery query) {
        int match = this.mUriMatcher.match(query.uri);
        String str = query.uri.getPathSegments().get(1);
        if (MusicUtils.isNautilusId(str)) {
            NautilusContentProviderHelper.NautilusQueryResult query2 = NautilusContentProviderHelper.query(this.mExecutor, this.mContext, match, query.uri, str, query.projectionIn);
            if (query2 != null) {
                return query2.getCursor();
            }
            return null;
        }
        throw new IllegalArgumentException("Artist art url query is only supported for nautilus artists.");
    }

    private boolean isDownloadedOnlyMode() {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(this.mContext, obj).isDownloadedOnlyMode();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }
}

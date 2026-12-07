package com.google.android.music.store;

import android.accounts.Account;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.AlbumJson;
import com.google.android.music.cloudclient.ArtistJson;
import com.google.android.music.cloudclient.FetchRadioStationAnnotationResponseJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.http.client.HttpResponseException;

/* loaded from: classes2.dex */
public class NautilusContentProviderHelper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);

    /* loaded from: classes2.dex */
    public static class NautilusQueryResult {
        private final Cursor mCursor;
        private final List<Long> mExcludeIds;
        private final long mLocalId;

        public NautilusQueryResult(Cursor cursor, long localId, List<Long> excludeIds) {
            this.mCursor = cursor;
            this.mLocalId = localId;
            this.mExcludeIds = excludeIds;
        }

        public Cursor getCursor() {
            return this.mCursor;
        }

        public long getLocalId() {
            return this.mLocalId;
        }

        public String getExcludeClause(String column) {
            return DbUtils.getNotInClause(column, this.mExcludeIds);
        }
    }

    /* loaded from: classes2.dex */
    private static class NautilusQueryTask implements Callable<NautilusQueryResult> {
        private Context mContext;
        private String mNautilusId;
        private String[] mProjection;
        private Uri mUri;
        private int mUriType;

        public NautilusQueryTask(Context context, int type, Uri uri, String nid, String[] projection) {
            this.mContext = context;
            this.mUriType = type;
            this.mUri = uri;
            this.mNautilusId = nid;
            this.mProjection = projection;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public NautilusQueryResult call() throws Exception {
            long generateLocalId;
            int i;
            FetchRadioStationAnnotationResponseJson radioStationAnnotation;
            AlbumJson album;
            AlbumJson album2;
            MatrixCursor matrixCursor = new MatrixCursor(this.mProjection);
            ArrayList arrayList = new ArrayList();
            int i2 = this.mUriType;
            if (i2 == 402) {
                AlbumJson album3 = NautilusContentProviderHelper.getAlbum(this.mContext, this.mNautilusId);
                if (ProjectionUtils.isHasDifferentArtistProjection(this.mProjection)) {
                    String str = null;
                    Iterator<Track> it = album3.mTracks.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i = 0;
                            break;
                        }
                        Track next = it.next();
                        if (str != null && !str.equals(next.mArtist)) {
                            i = 1;
                            break;
                        }
                        str = next.mArtist;
                    }
                    matrixCursor.addRow(new Object[]{Integer.valueOf(i)});
                } else {
                    matrixCursor.addRow(ProjectionUtils.project(album3, this.mProjection));
                }
                generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), album3);
            } else {
                if (i2 != 1707) {
                    switch (i2) {
                        case 301:
                            Track track = NautilusContentProviderHelper.getTrack(this.mContext, this.mNautilusId);
                            matrixCursor.addRow(ProjectionUtils.project(track, this.mProjection));
                            generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), track);
                            break;
                        case 302:
                            AlbumJson album4 = NautilusContentProviderHelper.getAlbum(this.mContext, this.mNautilusId);
                            if (album4 != null && album4.mTracks != null) {
                                if (MusicContentProvider.hasCount(this.mProjection)) {
                                    matrixCursor.addRow(new Object[]{Integer.valueOf(album4.mTracks.size())});
                                    for (Track track2 : album4.mTracks) {
                                        arrayList.add(Long.valueOf(NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), track2)));
                                    }
                                } else {
                                    for (Track track3 : album4.mTracks) {
                                        matrixCursor.addRow(ProjectionUtils.project(track3, this.mProjection));
                                        arrayList.add(Long.valueOf(NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), track3)));
                                    }
                                }
                                generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), album4);
                                break;
                            }
                            break;
                        case 303:
                            ArtistJson artist = NautilusContentProviderHelper.getArtist(this.mContext, this.mNautilusId);
                            if (artist != null && artist.mAlbums != null) {
                                if (MusicContentProvider.hasCount(this.mProjection)) {
                                    int i3 = 0;
                                    for (AlbumJson albumJson : artist.mAlbums) {
                                        List<Track> list = albumJson.mTracks;
                                        if (list == null && (album2 = NautilusContentProviderHelper.getAlbum(this.mContext, albumJson.mAlbumId)) != null) {
                                            list = album2.mTracks;
                                        }
                                        if (list != null) {
                                            i3 += list.size();
                                        }
                                    }
                                    matrixCursor.addRow(new Object[]{Integer.valueOf(i3)});
                                } else {
                                    for (AlbumJson albumJson2 : artist.mAlbums) {
                                        List<Track> list2 = albumJson2.mTracks;
                                        if (list2 == null && (album = NautilusContentProviderHelper.getAlbum(this.mContext, albumJson2.mAlbumId)) != null) {
                                            list2 = album.mTracks;
                                        }
                                        if (list2 != null) {
                                            for (Track track4 : list2) {
                                                matrixCursor.addRow(ProjectionUtils.project(track4, this.mProjection));
                                                arrayList.add(Long.valueOf(NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), track4)));
                                            }
                                        }
                                    }
                                }
                                generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), artist);
                                break;
                            }
                            break;
                        default:
                            switch (i2) {
                                case 501:
                                    ArtistJson artist2 = NautilusContentProviderHelper.getArtist(this.mContext, this.mNautilusId);
                                    if (artist2 != null) {
                                        matrixCursor.addRow(ProjectionUtils.project(artist2, this.mProjection));
                                        generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), artist2);
                                        break;
                                    }
                                    break;
                                case 502:
                                    ArtistJson artist3 = NautilusContentProviderHelper.getArtist(this.mContext, this.mNautilusId);
                                    if (artist3 != null && artist3.mAlbums != null) {
                                        if (MusicContentProvider.hasCount(this.mProjection)) {
                                            matrixCursor.addRow(new Object[]{Integer.valueOf(artist3.mAlbums.size())});
                                            for (AlbumJson albumJson3 : artist3.mAlbums) {
                                                arrayList.add(Long.valueOf(NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), albumJson3)));
                                            }
                                        } else {
                                            for (AlbumJson albumJson4 : artist3.mAlbums) {
                                                matrixCursor.addRow(ProjectionUtils.project(albumJson4, this.mProjection));
                                                arrayList.add(Long.valueOf(NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), albumJson4)));
                                            }
                                        }
                                        generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), artist3);
                                        break;
                                    }
                                    break;
                                case 503:
                                    ArtistJson artist4 = NautilusContentProviderHelper.getArtist(this.mContext, this.mNautilusId);
                                    boolean equals = "true".equals(this.mUri.getQueryParameter("hasVideo"));
                                    if (artist4 != null && artist4.mTopTracks != null) {
                                        if (MusicContentProvider.hasCount(this.mProjection)) {
                                            matrixCursor.addRow(new Object[]{Integer.valueOf(artist4.mTopTracks.size())});
                                        } else {
                                            for (Track track5 : artist4.mTopTracks) {
                                                if (!equals || (track5.mPrimaryVideo != null && !TextUtils.isEmpty(track5.mPrimaryVideo.mId))) {
                                                    matrixCursor.addRow(ProjectionUtils.project(track5, this.mProjection));
                                                }
                                            }
                                        }
                                        generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), artist4);
                                        break;
                                    }
                                    break;
                                case 504:
                                    ArtistJson artist5 = NautilusContentProviderHelper.getArtist(this.mContext, this.mNautilusId);
                                    if (artist5 != null && artist5.mRelatedArtists != null) {
                                        if (MusicContentProvider.hasCount(this.mProjection)) {
                                            matrixCursor.addRow(new Object[]{Integer.valueOf(artist5.mRelatedArtists.size())});
                                        } else {
                                            for (ArtistJson artistJson : artist5.mRelatedArtists) {
                                                matrixCursor.addRow(ProjectionUtils.project(artistJson, this.mProjection));
                                            }
                                        }
                                        generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), artist5);
                                        break;
                                    }
                                    break;
                                case 505:
                                    if (this.mProjection.length <= 1) {
                                        String artistArtUrl = NautilusContentProviderHelper.getArtistArtUrl(this.mContext, this.mNautilusId);
                                        if (!TextUtils.isEmpty(artistArtUrl)) {
                                            matrixCursor.addRow(new Object[]{artistArtUrl});
                                            break;
                                        }
                                    } else {
                                        Log.e("NautilusContentProvider", "Only one column is supported for querying artist art url.");
                                        break;
                                    }
                                    break;
                                default:
                                    switch (i2) {
                                        case 1703:
                                            String queryParameter = this.mUri.getQueryParameter("seedId");
                                            MixDescriptor.Type valueOf = MixDescriptor.Type.valueOf(this.mUri.getQueryParameter("seedType"));
                                            if (!TextUtils.isEmpty(queryParameter) && valueOf != null) {
                                                FetchRadioStationAnnotationResponseJson radioStationAnnotation2 = NautilusContentProviderHelper.getRadioStationAnnotation(this.mContext, queryParameter, valueOf);
                                                if (radioStationAnnotation2 != null && radioStationAnnotation2.mPrimaryStation != null) {
                                                    matrixCursor.addRow(ProjectionUtils.project(radioStationAnnotation2.mPrimaryStation, this.mProjection));
                                                }
                                                generateLocalId = NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), queryParameter, valueOf);
                                                break;
                                            }
                                            break;
                                        case 1704:
                                        case 1705:
                                            addRowForRadioStationCluster(matrixCursor);
                                            break;
                                    }
                            }
                    }
                } else {
                    String queryParameter2 = this.mUri.getQueryParameter("seedId");
                    MixDescriptor.Type valueOf2 = MixDescriptor.Type.valueOf(this.mUri.getQueryParameter("seedType"));
                    if (!TextUtils.isEmpty(queryParameter2) && valueOf2 != null && (radioStationAnnotation = NautilusContentProviderHelper.getRadioStationAnnotation(this.mContext, queryParameter2, valueOf2)) != null && radioStationAnnotation.mRelatedGroups != null) {
                        for (FetchRadioStationAnnotationResponseJson.RelatedGroup relatedGroup : radioStationAnnotation.mRelatedGroups) {
                            matrixCursor.addRow(ProjectionUtils.project(relatedGroup, this.mProjection));
                        }
                    }
                }
                generateLocalId = -1;
            }
            matrixCursor.setNotificationUri(this.mContext.getContentResolver(), this.mUri);
            matrixCursor.getCount();
            return new NautilusQueryResult(matrixCursor, generateLocalId, arrayList);
        }

        private void addRowForRadioStationCluster(MatrixCursor cursor) {
            FetchRadioStationAnnotationResponseJson radioStationAnnotation;
            String queryParameter = this.mUri.getQueryParameter("seedId");
            MixDescriptor.Type valueOf = MixDescriptor.Type.valueOf(this.mUri.getQueryParameter("seedType"));
            if (TextUtils.isEmpty(queryParameter) || valueOf == null || (radioStationAnnotation = NautilusContentProviderHelper.getRadioStationAnnotation(this.mContext, queryParameter, valueOf)) == null || radioStationAnnotation.mRelatedGroups == null) {
                return;
            }
            FetchRadioStationAnnotationResponseJson.RelatedGroup relatedGroup = radioStationAnnotation.mRelatedGroups.get(Integer.parseInt(this.mUri.getQueryParameter("index")));
            int parseInt = Integer.parseInt(this.mUri.getQueryParameter("size"));
            int i = 0;
            if (relatedGroup == null) {
                return;
            }
            int i2 = this.mUriType;
            if (i2 == 1704) {
                if (relatedGroup.mGroupEntities != null && relatedGroup.mGroupType == FetchRadioStationAnnotationResponseJson.RelatedGroup.GroupType.ARTIST.getRemoteValue()) {
                    for (FetchRadioStationAnnotationResponseJson.RelatedGroup.GroupEntity groupEntity : relatedGroup.mGroupEntities) {
                        if (i < parseInt) {
                            cursor.addRow(ProjectionUtils.project(groupEntity.mArtist, this.mProjection));
                            i++;
                        } else {
                            return;
                        }
                    }
                }
            } else if (i2 == 1705) {
                if (relatedGroup.mGroupEntities != null && relatedGroup.mGroupType == FetchRadioStationAnnotationResponseJson.RelatedGroup.GroupType.STATION.getRemoteValue()) {
                    for (FetchRadioStationAnnotationResponseJson.RelatedGroup.GroupEntity groupEntity2 : relatedGroup.mGroupEntities) {
                        if (i < parseInt) {
                            cursor.addRow(ProjectionUtils.project(groupEntity2.mStation, this.mProjection));
                            i++;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                int i3 = this.mUriType;
                StringBuilder sb = new StringBuilder(29);
                sb.append("Unknown URI type: ");
                sb.append(i3);
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(sb.toString());
                int i4 = this.mUriType;
                StringBuilder sb2 = new StringBuilder(68);
                sb2.append("addRowForRadioStationCluster called on Unknown Uri type: ");
                sb2.append(i4);
                Log.e("NautilusContentProvider", sb2.toString(), illegalArgumentException);
                throw illegalArgumentException;
            }
        }
    }

    public static NautilusQueryResult query(ExecutorService executor, Context context, int uriType, Uri uri, String nautilusId, String[] projection) {
        NautilusQueryResult nautilusQueryResult;
        try {
            nautilusQueryResult = (NautilusQueryResult) executor.submit(new NautilusQueryTask(context, uriType, uri, nautilusId, projection)).get(30L, TimeUnit.SECONDS);
        } catch (Exception e) {
            Log.w("NautilusContentProvider", e.getMessage(), e);
            nautilusQueryResult = null;
        }
        if (nautilusQueryResult == null) {
            return new NautilusQueryResult(new MatrixCursor(projection), -1L, new LinkedList());
        }
        return nautilusQueryResult;
    }

    public static Uri insert(Context context, Store store, int type, Uri uri, String nid) {
        String[] split;
        Uri insertTracks;
        AlbumJson album;
        boolean parseBoolean = Boolean.parseBoolean(uri.getQueryParameter("addToLibrary"));
        if (type != 306) {
            switch (type) {
                case 301:
                    Track track = getTrack(context, nid);
                    if (track == null) {
                        String valueOf = String.valueOf(nid);
                        Log.w("NautilusContentProvider", valueOf.length() != 0 ? "Couldn't get the track for id: ".concat(valueOf) : new String("Couldn't get the track for id: "));
                        return null;
                    }
                    insertTracks = insertTracks(context, store, Lists.newArrayList(track), parseBoolean);
                    break;
                case 302:
                    AlbumJson album2 = getAlbum(context, nid);
                    if (album2 == null) {
                        String valueOf2 = String.valueOf(nid);
                        Log.w("NautilusContentProvider", valueOf2.length() != 0 ? "Couldn't get the album for id: ".concat(valueOf2) : new String("Couldn't get the album for id: "));
                        return null;
                    } else if (album2.mTracks == null || album2.mTracks.size() == 0) {
                        String valueOf3 = String.valueOf(nid);
                        Log.w("NautilusContentProvider", valueOf3.length() != 0 ? "The album doesn't contain any tracks: ".concat(valueOf3) : new String("The album doesn't contain any tracks: "));
                        return null;
                    } else {
                        insertTracks = insertTracks(context, store, album2.mTracks, parseBoolean);
                        break;
                    }
                case 303:
                    ArtistJson artist = getArtist(context, nid);
                    if (artist == null) {
                        String valueOf4 = String.valueOf(nid);
                        Log.w("NautilusContentProvider", valueOf4.length() != 0 ? "Couldn't get the artist for id: ".concat(valueOf4) : new String("Couldn't get the artist for id: "));
                        return null;
                    } else if (artist.mAlbums == null || artist.mAlbums.size() == 0) {
                        String valueOf5 = String.valueOf(nid);
                        Log.w("NautilusContentProvider", valueOf5.length() != 0 ? "The artist doesn't contain any albums: ".concat(valueOf5) : new String("The artist doesn't contain any albums: "));
                        return null;
                    } else {
                        ArrayList newArrayList = Lists.newArrayList();
                        for (AlbumJson albumJson : artist.mAlbums) {
                            List<Track> list = albumJson.mTracks;
                            if (list == null && (album = getAlbum(context, albumJson.mAlbumId)) != null) {
                                list = album.mTracks;
                            }
                            if (list != null) {
                                newArrayList.addAll(list);
                            }
                        }
                        insertTracks = insertTracks(context, store, newArrayList, parseBoolean);
                        break;
                    }
                    // unreachable: break;
                default:
                    insertTracks = null;
                    break;
            }
        } else {
            ArrayList arrayList = new ArrayList();
            for (String str : nid.split(",")) {
                Track track2 = getTrack(context, str);
                if (track2 == null) {
                    String valueOf6 = String.valueOf(str);
                    Log.w("NautilusContentProvider", valueOf6.length() != 0 ? "Couldn't get the track for id: ".concat(valueOf6) : new String("Couldn't get the track for id: "));
                } else {
                    arrayList.add(track2);
                }
            }
            insertTracks = insertTracks(context, store, Lists.newArrayList(arrayList), parseBoolean);
        }
        if (insertTracks != null && parseBoolean) {
            context.getContentResolver().notifyChange(MusicContent.CONTENT_URI, null);
            RecentItemsManager.updateRecentItemsAsync(context);
        }
        return insertTracks;
    }

    public static Cursor merge(Cursor to, Cursor from, String mergeOnColumn, List<Integer> fallbackOnMergeColsIdx) {
        HashMap hashMap = new HashMap();
        int columnIndexOrThrow = from.getColumnIndexOrThrow(mergeOnColumn);
        while (from.moveToNext()) {
            if (!from.isNull(columnIndexOrThrow)) {
                hashMap.put(from.getString(columnIndexOrThrow), Integer.valueOf(from.getPosition()));
            }
        }
        MatrixCursor matrixCursor = new MatrixCursor(to.getColumnNames());
        while (to.moveToNext()) {
            Integer num = (Integer) hashMap.get(!to.isNull(columnIndexOrThrow) ? to.getString(columnIndexOrThrow) : null);
            if (num != null) {
                if (from.moveToPosition(num.intValue())) {
                    if (fallbackOnMergeColsIdx.isEmpty()) {
                        DbUtils.addRowToMatrixCursor(matrixCursor, from);
                    } else {
                        DbUtils.addRowToMatrixCursorWithFallback(matrixCursor, from, to, fallbackOnMergeColsIdx);
                    }
                } else {
                    String valueOf = String.valueOf(num);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
                    sb.append("Failed to move the source cursor to position: ");
                    sb.append(valueOf);
                    Log.wtf("NautilusContentProvider", sb.toString());
                }
            } else {
                DbUtils.addRowToMatrixCursor(matrixCursor, to);
            }
        }
        return matrixCursor;
    }

    public static Cursor merge(Cursor... cursors) {
        if (cursors == null || cursors.length == 0) {
            return null;
        }
        if (cursors.length == 1) {
            return cursors[0];
        }
        String[] columnNames = cursors[0].getColumnNames();
        if (MusicContentProvider.hasCount(columnNames)) {
            int i = 0;
            for (Cursor cursor : cursors) {
                if (cursor.moveToFirst()) {
                    i = (int) (i + cursor.getLong(0));
                }
            }
            MatrixCursor matrixCursor = new MatrixCursor(columnNames);
            matrixCursor.addRow(new Object[]{Integer.valueOf(i)});
            return matrixCursor;
        } else if (ProjectionUtils.isHasDifferentArtistProjection(columnNames)) {
            int i2 = 0;
            for (Cursor cursor2 : cursors) {
                if (cursor2.moveToFirst()) {
                    i2 += cursor2.getInt(0);
                }
            }
            MatrixCursor matrixCursor2 = new MatrixCursor(columnNames);
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(i2 == 0 ? 0 : 1);
            matrixCursor2.addRow(objArr);
            return matrixCursor2;
        } else {
            return new CustomMergeCursor(cursors);
        }
    }

    public static long generateLocalId(TagNormalizer normalizer, ArtistJson artist) {
        return generateLocalIdForNautilusArtist(normalizer, artist.mName);
    }

    public static long generateLocalIdForNautilusArtist(TagNormalizer normalizer, String artistName) {
        String canonicalString = getCanonicalString(normalizer, artistName);
        if (canonicalString == null) {
            return -1L;
        }
        long generateId = Store.generateId(canonicalString);
        if (LOGV) {
            Log.d("NautilusContentProvider", String.format("Artist: key=%s, id=%d", canonicalString, Long.valueOf(generateId)));
        }
        return generateId;
    }

    public static long generateLocalId(TagNormalizer normalizer, AlbumJson album) {
        return generateLocalIdForNautilusAlbum(normalizer, album.mName, album.mAlbumArtist);
    }

    public static long generateLocalIdForNautilusAlbum(TagNormalizer normalizer, String canonicalName, String canonicalArtist) {
        String canonicalString = getCanonicalString(normalizer, canonicalName);
        String canonicalString2 = getCanonicalString(normalizer, canonicalArtist);
        if (canonicalString2 == null || canonicalString == null) {
            return -1L;
        }
        StringBuilder sb = new StringBuilder(256);
        sb.append(canonicalString);
        sb.append((char) 31);
        sb.append(canonicalString2);
        String sb2 = sb.toString();
        long generateId = Store.generateId(sb2);
        if (LOGV) {
            Log.d("NautilusContentProvider", String.format("Album: key=%s, id=%d", sb2, Long.valueOf(generateId)));
        }
        return generateId;
    }

    public static long generateLocalId(TagNormalizer normalizer, Track track) {
        String canonicalString = getCanonicalString(normalizer, track.mAlbumArtist);
        String canonicalString2 = getCanonicalString(normalizer, track.mArtist);
        String canonicalString3 = getCanonicalString(normalizer, track.mAlbum);
        String canonicalString4 = getCanonicalString(normalizer, track.mTitle);
        if (canonicalString == null || canonicalString2 == null || canonicalString3 == null || canonicalString4 == null) {
            return -1L;
        }
        StringBuilder sb = new StringBuilder(256);
        sb.append(canonicalString3);
        sb.append((char) 31);
        sb.append(canonicalString);
        sb.append((char) 31);
        sb.append(canonicalString4);
        sb.append((char) 31);
        sb.append(track.mDiscNumber);
        sb.append((char) 31);
        sb.append(track.mTrackNumber);
        if (!canonicalString2.equals(canonicalString)) {
            sb.append((char) 31);
            sb.append(canonicalString2);
        }
        String sb2 = sb.toString();
        long generateId = Store.generateId(sb2);
        if (LOGV) {
            Log.d("NautilusContentProvider", String.format("Track: key=%s, id=%d", sb2, Long.valueOf(generateId)));
        }
        return generateId;
    }

    public static long generateLocalId(TagNormalizer normalizer, String seedId, MixDescriptor.Type seedType) {
        if (TextUtils.isEmpty(seedId)) {
            return -1L;
        }
        String valueOf = String.valueOf(seedType.name());
        String valueOf2 = String.valueOf(seedId);
        String canonicalString = getCanonicalString(normalizer, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        if (canonicalString == null) {
            return -1L;
        }
        long generateId = Store.generateId(canonicalString);
        if (LOGV) {
            Log.d("NautilusContentProvider", String.format("Radio station annotation: key=%s, id=%d", canonicalString, Long.valueOf(generateId)));
        }
        return generateId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getArtistArtUrl(Context context, String nid) {
        ContentCache contentCache = ContentCache.getInstance(context);
        String artistArtUrl = contentCache.getArtistArtUrl(nid);
        if (!TextUtils.isEmpty(artistArtUrl)) {
            return artistArtUrl;
        }
        ArtistJson artist = contentCache.getArtist(nid);
        if (artist != null) {
            return artist.mArtistArtRef;
        }
        try {
            ArtistJson nautilusArtist = getCloudClient(context).getNautilusArtist(nid, 0, 0, false);
            if (nautilusArtist != null) {
                contentCache.putArtistArtUrl(nid, nautilusArtist.mArtistArtRef);
                return nautilusArtist.mArtistArtRef;
            }
            return null;
        } catch (IOException e) {
            Log.w("NautilusContentProvider", e.getMessage(), e);
            return null;
        } catch (InterruptedException e2) {
            Log.w("NautilusContentProvider", e2.getMessage(), e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArtistJson getArtist(Context context, String nid) {
        ContentCache contentCache = ContentCache.getInstance(context);
        ArtistJson artist = contentCache.getArtist(nid);
        if (artist == null) {
            try {
                artist = getCloudClient(context).getNautilusArtist(nid, 20, 20, true);
                contentCache.putArtist(artist);
                return artist;
            } catch (IOException e) {
                Log.w("NautilusContentProvider", e.getMessage(), e);
                return artist;
            } catch (InterruptedException e2) {
                Log.w("NautilusContentProvider", e2.getMessage(), e2);
                return artist;
            }
        }
        return artist;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AlbumJson getAlbum(Context context, String nid) {
        ContentCache contentCache = ContentCache.getInstance(context);
        AlbumJson album = contentCache.getAlbum(nid);
        if (album == null) {
            try {
                album = getCloudClient(context).getNautilusAlbum(nid);
                contentCache.putAlbum(album);
                return album;
            } catch (InterruptedException e) {
                Log.w("NautilusContentProvider", e.getMessage(), e);
                return album;
            } catch (HttpResponseException e2) {
                if (e2.getStatusCode() != 404) {
                    Log.w("NautilusContentProvider", e2.getMessage(), e2);
                    return album;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(nid).length() + 50);
                sb.append("Album not found by id:");
                sb.append(nid);
                sb.append(". Clearing the Recent table.");
                Log.i("NautilusContentProvider", sb.toString());
                RecentItemsManager.deleteNautilusAlbum(context, nid);
                return album;
            } catch (IOException e3) {
                Log.w("NautilusContentProvider", e3.getMessage(), e3);
                return album;
            }
        }
        return album;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Track getTrack(Context context, String nid) {
        ContentCache contentCache = ContentCache.getInstance(context);
        Track track = contentCache.getTrack(nid);
        if (track == null) {
            try {
                track = getCloudClient(context).getNautilusTrack(nid);
                contentCache.putTrack(track);
                return track;
            } catch (IOException e) {
                Log.w("NautilusContentProvider", e.getMessage(), e);
                return track;
            } catch (InterruptedException e2) {
                Log.w("NautilusContentProvider", e2.getMessage(), e2);
                return track;
            }
        }
        return track;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static FetchRadioStationAnnotationResponseJson getRadioStationAnnotation(Context context, String seedId, MixDescriptor.Type seedType) {
        ContentCache contentCache = ContentCache.getInstance(context);
        FetchRadioStationAnnotationResponseJson radioStationAnnotation = contentCache.getRadioStationAnnotation(seedId);
        if (radioStationAnnotation == null) {
            try {
                radioStationAnnotation = getCloudClient(context).getRadioStationAnnotation(seedId, seedType);
                contentCache.putRadioStationAnnotation(seedId, radioStationAnnotation);
                return radioStationAnnotation;
            } catch (IOException e) {
                Log.w("NautilusContentProvider", e.getMessage(), e);
                return radioStationAnnotation;
            } catch (InterruptedException e2) {
                Log.w("NautilusContentProvider", e2.getMessage(), e2);
                return radioStationAnnotation;
            }
        }
        return radioStationAnnotation;
    }

    private static MusicCloud getCloudClient(Context context) {
        return Factory.getMusicCloud(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Uri insertTracks(Context context, Store store, List<Track> tracks, boolean addToLibrary) {
        List<Long> tryToInsertOrUpdateExternalSongs;
        Object obj = new Object();
        try {
            Account streamingAccount = MusicPreferences.getMusicPreferences(context, obj).getStreamingAccount();
            MusicPreferences.releaseMusicPreferences(obj);
            if (streamingAccount == null || (tryToInsertOrUpdateExternalSongs = store.tryToInsertOrUpdateExternalSongs(Store.computeAccountHash(streamingAccount), tracks, addToLibrary)) == null || tryToInsertOrUpdateExternalSongs.size() <= 0) {
                return null;
            }
            int size = tryToInsertOrUpdateExternalSongs.size();
            StringBuilder sb = new StringBuilder(41);
            sb.append("Successfully inserted ");
            sb.append(size);
            sb.append(" tracks.");
            Log.i("NautilusContentProvider", sb.toString());
            return AudioContract.getSelectedAudioUri(tryToInsertOrUpdateExternalSongs);
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    private static String getCanonicalString(TagNormalizer normalizer, String s) {
        String normalize = s != null ? normalizer.normalize(s) : null;
        if (TextUtils.isEmpty(normalize) && s != null) {
            return s;
        }
        return normalize;
    }
}

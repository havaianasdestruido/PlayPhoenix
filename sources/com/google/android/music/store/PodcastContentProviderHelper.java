package com.google.android.music.store;

import android.accounts.Account;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.cloudclient.FetchRadioStationAnnotationResponseJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.PodcastBrowseHierarchyJson;
import com.google.android.music.cloudclient.PodcastBrowseResponseJson;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.provider.contracts.PodcastEpisodeContract;
import com.google.android.music.provider.contracts.PodcastSeriesContract;
import com.google.android.music.sync.SyncManager;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class PodcastContentProviderHelper {
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private static HashMap<String, String> sEpisodeMapping;
    private static Set<String> sLocalStatusColumns;
    private final ContentCache mCache;
    private final Context mContext;
    private final boolean mDownloadedOnly;
    private final MusicCloud mMusicCloud;
    private final Store mStore;
    private final Uri mUri;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        sEpisodeMapping = hashMap;
        MusicContentProvider.addDefaultEpisodeMappings(hashMap);
        MusicContentProvider.addMapping(sEpisodeMapping, "hasLocal", "EXISTS ( SELECT 1 FROM MUSIC WHERE MUSIC.Id=MusicId AND LocalCopyType IN (100,200,300) LIMIT 1)");
        MusicContentProvider.addMapping(sEpisodeMapping, "episode_downloaded", "EXISTS ( SELECT 1 FROM MUSIC WHERE MUSIC.Id=MusicId AND LocalCopyType=200 LIMIT 1)");
        sLocalStatusColumns = ImmutableSet.of("series_autodownload", "series_notify", "series_sort_type", "series_subscribed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PodcastContentProviderHelper(Context context, ContentCache cache, MusicCloud musicCloud, Store store, Uri uri, boolean downloadedOnly) {
        this.mCache = cache;
        this.mContext = context;
        this.mMusicCloud = musicCloud;
        this.mStore = store;
        this.mDownloadedOnly = downloadedOnly;
        this.mUri = uri;
    }

    private MatrixCursor emptyCursor(final String[] projection) {
        MatrixCursor matrixCursor = new MatrixCursor(projection, 0);
        matrixCursor.setNotificationUri(this.mContext.getContentResolver(), this.mUri);
        return matrixCursor;
    }

    private Optional<Uri> doSubscriptionUpdate(com.google.android.music.cloudclient.PodcastSeries series, boolean subscribe, boolean notify, String sortType) {
        Optional<Uri> absent = Optional.absent();
        boolean z = true;
        boolean z2 = notify && !series.mNotify;
        if (series.mSubscribed == subscribe && series.mNotify == notify) {
            z = false;
        }
        series.mDirty = z;
        series.mSubscribed = subscribe;
        series.mNotify = notify;
        long convertToSchemaSortType = PodcastSeriesContract.convertToSchemaSortType(sortType);
        if (convertToSchemaSortType != series.mSortType) {
            absent = Optional.of(PodcastEpisodeContract.getEpisodesBySeriesUri(series.mSeriesId));
        }
        series.mSortType = convertToSchemaSortType;
        if (!subscribe) {
            series.mAutodownload = false;
        }
        if (z2) {
            series.mNewnessTimestampMillis = new Date().getTime();
        }
        return absent;
    }

    private void updateKeepon(boolean updateOrInsertResult, boolean autodownload, String seriesId) {
        KeepOnManager.Item build = KeepOnManager.Item.newBuilder().setId(getSeriesFromDatabase(seriesId).mId).setType(5).build();
        if (updateOrInsertResult) {
            if (autodownload) {
                KeepOnUpdater.selectItem(this.mContext, build, true);
            } else {
                KeepOnUpdater.deselectItem(this.mContext, build, true);
            }
        }
    }

    private void updateUri(Optional<Uri> uri) {
        if (uri.isPresent()) {
            this.mContext.getContentResolver().notifyChange(uri.get(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean unsubscribeFromSeries() {
        boolean z;
        String lastPathSegment = this.mUri.getLastPathSegment();
        Optional<Uri> absent = Optional.absent();
        com.google.android.music.cloudclient.PodcastSeries seriesFromDatabase = getSeriesFromDatabase(lastPathSegment);
        if (seriesFromDatabase != null) {
            absent = doSubscriptionUpdate(seriesFromDatabase, false, false, "reverseChronological");
            z = updateOrInsertSeries(this.mStore, seriesFromDatabase);
        } else {
            String valueOf = String.valueOf(lastPathSegment);
            Log.e("PodcastContentProvider", valueOf.length() != 0 ? "failed to unsubscribe from series because it was not in database: ".concat(valueOf) : new String("failed to unsubscribe from series because it was not in database: "));
            z = false;
        }
        updateKeepon(z, false, lastPathSegment);
        this.mCache.putSeries(seriesFromDatabase);
        updateUri(absent);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean updateSeriesNewness() {
        String lastPathSegment = this.mUri.getLastPathSegment();
        if ("series".equals(lastPathSegment)) {
            return this.mStore.updateAllSeriesNewnessTimestamp();
        }
        return this.mStore.updateSeriesNewnessTimestamp(lastPathSegment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean updateSeriesSubscription() {
        boolean z;
        String lastPathSegment = this.mUri.getLastPathSegment();
        boolean equals = "true".equals(this.mUri.getQueryParameter("notify"));
        boolean equals2 = "true".equals(this.mUri.getQueryParameter("autodownload"));
        String queryParameter = this.mUri.getQueryParameter("sortType");
        Optional<Uri> absent = Optional.absent();
        com.google.android.music.cloudclient.PodcastSeries seriesFromDatabase = getSeriesFromDatabase(lastPathSegment);
        if (seriesFromDatabase != null) {
            absent = doSubscriptionUpdate(seriesFromDatabase, true, equals, queryParameter);
            z = updateOrInsertSeries(this.mStore, seriesFromDatabase);
        } else {
            String valueOf = String.valueOf(lastPathSegment);
            Log.e("PodcastContentProvider", valueOf.length() != 0 ? "failed to update series (not in db): ".concat(valueOf) : new String("failed to update series (not in db): "));
            z = false;
        }
        updateKeepon(z, equals2, lastPathSegment);
        updateUri(absent);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean subscribeToSeries() {
        boolean z;
        String lastPathSegment = this.mUri.getLastPathSegment();
        boolean equals = "true".equals(this.mUri.getQueryParameter("notify"));
        boolean equals2 = "true".equals(this.mUri.getQueryParameter("autodownload"));
        String queryParameter = this.mUri.getQueryParameter("sortType");
        Optional<Uri> absent = Optional.absent();
        com.google.android.music.cloudclient.PodcastSeries seriesFromDatabase = getSeriesFromDatabase(lastPathSegment);
        if (seriesFromDatabase != null && seriesFromDatabase.mSubscribed) {
            absent = doSubscriptionUpdate(seriesFromDatabase, true, equals, queryParameter);
            z = updateOrInsertSeries(this.mStore, seriesFromDatabase);
        } else {
            com.google.android.music.cloudclient.PodcastSeries seriesFromCache = getSeriesFromCache(lastPathSegment);
            if (seriesFromCache != null) {
                absent = doSubscriptionUpdate(seriesFromCache, true, equals, queryParameter);
                z = updateOrInsertSeries(this.mStore, seriesFromCache);
                if (z) {
                    evictSeriesFromCache(lastPathSegment);
                }
            } else {
                com.google.android.music.cloudclient.PodcastSeries seriesFromServer = getSeriesFromServer(lastPathSegment);
                if (seriesFromServer != null) {
                    absent = doSubscriptionUpdate(seriesFromServer, true, equals, queryParameter);
                    z = updateOrInsertSeries(this.mStore, seriesFromServer);
                } else {
                    String valueOf = String.valueOf(lastPathSegment);
                    Log.e("PodcastContentProvider", valueOf.length() != 0 ? "failed to subscribe to series: ".concat(valueOf) : new String("failed to subscribe to series: "));
                    z = false;
                }
            }
        }
        updateKeepon(z, equals2, lastPathSegment);
        updateUri(absent);
        return z;
    }

    private void evictSeriesFromCache(String seriesId) {
        this.mCache.removeSeries(seriesId);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor getSeriesDetail(final String[] projection) {
        String lastPathSegment = this.mUri.getLastPathSegment();
        boolean equals = "true".equals(this.mUri.getQueryParameter("localStatus"));
        boolean containsAll = sLocalStatusColumns.containsAll(ImmutableSet.copyOf(projection));
        Preconditions.checkArgument(!equals || containsAll, "Non-local status projection requested in an explicit local status only request.");
        com.google.android.music.cloudclient.PodcastSeries seriesFromDatabase = containsAll ? getSeriesFromDatabase(lastPathSegment) : getSeries(lastPathSegment);
        MatrixCursor emptyCursor = emptyCursor(projection);
        if (seriesFromDatabase != null) {
            emptyCursor.addRow(ProjectionUtils.project(seriesFromDatabase, projection));
        }
        return emptyCursor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor getSeriesEpisodes(final String[] projection) {
        String lastPathSegment = this.mUri.getLastPathSegment();
        boolean booleanQueryParameter = this.mUri.getBooleanQueryParameter("pcSeriesContinueFetch", false);
        com.google.android.music.cloudclient.PodcastSeries series = getSeries(lastPathSegment);
        MatrixCursor emptyCursor = emptyCursor(projection);
        if (series != null && booleanQueryParameter && series.mContinuationToken != null && !series.mContinuationToken.isEmpty()) {
            com.google.android.music.cloudclient.PodcastSeries seriesFromServer = getSeriesFromServer(lastPathSegment, series.mContinuationToken);
            if (seriesFromServer != null) {
                series.mEpisodes.addAll(seriesFromServer.mEpisodes);
                series.mContinuationToken = seriesFromServer.mContinuationToken;
                if (getSeriesFromDatabase(lastPathSegment) != null && series.mSubscribed) {
                    if (DEBUG) {
                        StringBuilder sb = new StringBuilder(String.valueOf(lastPathSegment).length() + 35);
                        sb.append("Adding older episodes to ");
                        sb.append(lastPathSegment);
                        sb.append(" in Store.");
                        Log.d("PodcastContentProvider", sb.toString());
                    }
                    series.mContinuationToken = seriesFromServer.mContinuationToken;
                    updateOrInsertSeries(this.mStore, series);
                } else if (getSeriesFromCache(lastPathSegment) != null) {
                    if (DEBUG) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(lastPathSegment).length() + 39);
                        sb2.append("Adding older episodes to ");
                        sb2.append(lastPathSegment);
                        sb2.append(" in the cache.");
                        Log.d("PodcastContentProvider", sb2.toString());
                    }
                    for (com.google.android.music.cloudclient.PodcastEpisode podcastEpisode : seriesFromServer.mEpisodes) {
                        this.mCache.putEpisode(podcastEpisode);
                    }
                } else {
                    String valueOf = String.valueOf(lastPathSegment);
                    Log.wtf("PodcastContentProvider", valueOf.length() != 0 ? "Loaded more episodes for a series that does not exist: ".concat(valueOf) : new String("Loaded more episodes for a series that does not exist: "));
                }
                this.mContext.getContentResolver().notifyChange(PodcastSeriesContract.getSeriesUri(lastPathSegment), null);
                this.mContext.getContentResolver().notifyChange(PodcastEpisodeContract.getEpisodesBySeriesUri(lastPathSegment), null);
                if (projection.length == 1 && projection[0].equals("PodcastSeriesFetchStatus")) {
                    emptyCursor.addRow(new Integer[]{0});
                    return emptyCursor;
                }
            } else {
                Log.w("PodcastContentProvider", "Failed to fetch more episodes.");
                if (projection.length == 1 && projection[0].equals("PodcastSeriesFetchStatus")) {
                    emptyCursor.addRow(new Integer[]{1});
                    return emptyCursor;
                }
            }
        }
        if (series != null) {
            for (com.google.android.music.cloudclient.PodcastEpisode podcastEpisode2 : series.mEpisodes) {
                emptyCursor.addRow(ProjectionUtils.project(podcastEpisode2, projection));
            }
        }
        return emptyCursor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor getPodlistEpisodes(final String[] projection) {
        FetchRadioStationAnnotationResponseJson podlist = getPodlist(this.mUri.getLastPathSegment());
        MatrixCursor emptyCursor = emptyCursor(projection);
        if (podlist != null && podlist.mPrimaryStation != null && podlist.mPrimaryStation.mPlayableItems != null) {
            for (com.google.android.music.cloudclient.PodcastEpisode podcastEpisode : getEpisodesWithMetadataForPlayableItems(podlist.mPrimaryStation.mPlayableItems)) {
                if (!this.mDownloadedOnly || podcastEpisode.mHasLocal != 0) {
                    emptyCursor.addRow(ProjectionUtils.project(podcastEpisode, projection));
                }
            }
        }
        return emptyCursor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor getEpisode(final String[] projection) {
        String lastPathSegment = this.mUri.getLastPathSegment();
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("PODCAST_EPISODE LEFT  JOIN PODCAST_SERIES ON (PODCAST_SERIES.SourceId = PODCAST_EPISODE.SeriesSourceId) ");
        sQLiteQueryBuilder.setProjectionMap(sEpisodeMapping);
        String[] strArr = {lastPathSegment};
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query(sQLiteQueryBuilder, projection, "PODCAST_EPISODE.SourceId = ?", strArr, (String) null, (String) null, (String) null, (String) null, (CancellationSignal) null);
            if (query != null && query.getCount() > 0) {
                query.setNotificationUri(this.mContext.getContentResolver(), this.mUri);
                query.moveToPrevious();
                return query;
            } else if (this.mDownloadedOnly) {
                return null;
            } else {
                com.google.android.music.cloudclient.PodcastEpisode episode = this.mCache.getEpisode(lastPathSegment);
                if (episode == null) {
                    try {
                        episode = this.mMusicCloud.getEpisodeById(lastPathSegment);
                        if (episode != null) {
                            this.mCache.putEpisode(episode);
                        }
                    } catch (IOException | InterruptedException e) {
                        String valueOf = String.valueOf(lastPathSegment);
                        Log.e("PodcastContentProvider", valueOf.length() != 0 ? "Failed to retrieve episode ".concat(valueOf) : new String("Failed to retrieve episode "), e);
                    }
                }
                if (episode == null) {
                    return null;
                }
                MatrixCursor matrixCursor = new MatrixCursor(projection);
                matrixCursor.addRow(ProjectionUtils.project(episode, projection));
                return matrixCursor;
            }
        } finally {
            this.mStore.endRead(beginRead);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor getPodlist(final String[] projection) {
        FetchRadioStationAnnotationResponseJson podlist = getPodlist(this.mUri.getLastPathSegment());
        if (podlist != null && podlist.mPrimaryStation != null) {
            MatrixCursor emptyCursor = emptyCursor(projection);
            emptyCursor.addRow(ProjectionUtils.project(podlist.mPrimaryStation, projection));
            return emptyCursor;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor getBrowseSubgroups(final String[] projection) {
        if (this.mDownloadedOnly) {
            return emptyCursor(projection);
        }
        String lastPathSegment = this.mUri.getLastPathSegment();
        PodcastBrowseHierarchyJson podcastBrowseHierarchy = this.mCache.getPodcastBrowseHierarchy();
        if (podcastBrowseHierarchy == null) {
            try {
                podcastBrowseHierarchy = this.mMusicCloud.getPodcastBrowseHierarchy();
                if (podcastBrowseHierarchy != null) {
                    this.mCache.putPodcastBrowseHierarchy(podcastBrowseHierarchy);
                }
            } catch (IOException | InterruptedException e) {
                Log.e("PodcastContentProvider", "Failed to fetch podcast browse hierarchy.", e);
            }
        }
        if (podcastBrowseHierarchy == null) {
            return emptyCursor(projection);
        }
        MatrixCursor emptyCursor = emptyCursor(projection);
        for (PodcastBrowseHierarchyJson.PodcastBrowseCategory podcastBrowseCategory : podcastBrowseHierarchy.groups) {
            if (podcastBrowseCategory.id.equals(lastPathSegment)) {
                for (PodcastBrowseHierarchyJson.PodcastBrowseCategory podcastBrowseCategory2 : podcastBrowseCategory.subgroups) {
                    emptyCursor.addRow(ProjectionUtils.project(podcastBrowseCategory2, projection));
                }
            }
        }
        return emptyCursor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Uri insertSeries(Store store, String seriesMetajamIds) {
        String[] split;
        boolean parseBoolean = Boolean.parseBoolean(this.mUri.getQueryParameter("addToLibrary"));
        ArrayList arrayList = new ArrayList();
        for (String str : seriesMetajamIds.split(",")) {
            com.google.android.music.cloudclient.PodcastSeries series = getSeries(str);
            if (series == null || series.mEpisodes == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29);
                sb.append("Series ");
                sb.append(str);
                sb.append(" contains no episodes.");
                Log.w("PodcastContentProvider", sb.toString());
            } else {
                updateOrInsertSeries(store, series);
                arrayList.addAll(series.mEpisodes);
            }
        }
        Uri insertEpisodes = insertEpisodes(store, Lists.newArrayList(arrayList), parseBoolean);
        if (insertEpisodes != null && parseBoolean) {
            this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, null);
            RecentItemsManager.updateRecentItemsAsync(this.mContext);
        }
        return insertEpisodes;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Uri insertPodlist(Store store, String seriesPodlistIds) {
        String[] split;
        ArrayList arrayList = new ArrayList();
        for (String str : seriesPodlistIds.split(",")) {
            FetchRadioStationAnnotationResponseJson podlist = getPodlist(str);
            if (podlist == null || podlist.mPrimaryStation == null || podlist.mPrimaryStation.mPlayableItems == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 30);
                sb.append("Podlist ");
                sb.append(str);
                sb.append(" contains no episodes.");
                Log.w("PodcastContentProvider", sb.toString());
            } else {
                for (FetchRadioStationAnnotationResponseJson.StationAnnotation.PlayableItem playableItem : podlist.mPrimaryStation.mPlayableItems) {
                    if (playableItem.mEpisode != null) {
                        arrayList.add(playableItem.mEpisode);
                    }
                }
            }
        }
        return insertEpisodes(store, Lists.newArrayList(arrayList), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.net.Uri insertEpisodes(com.google.android.music.store.Store r7, java.lang.String r8) {
        /*
            r6 = this;
            android.net.Uri r0 = r6.mUri
            java.lang.String r1 = "addToLibrary"
            java.lang.String r0 = r0.getQueryParameter(r1)
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            java.lang.String r1 = ","
            java.lang.String[] r8 = r8.split(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            int r3 = r8.length
            r4 = 0
        L1e:
            if (r4 >= r3) goto L31
            r5 = r8[r4]
            com.google.android.music.cloudclient.PodcastEpisode r5 = r6.getEpisode(r5)
            r1.add(r5)
            java.lang.String r5 = r5.mSeriesId
            r2.add(r5)
            int r4 = r4 + 1
            goto L1e
        L31:
            java.util.Iterator r8 = r2.iterator()
        L35:
            boolean r2 = r8.hasNext()
            r3 = 0
            if (r2 == 0) goto L6d
            java.lang.Object r2 = r8.next()
            java.lang.String r2 = (java.lang.String) r2
            com.google.android.music.cloudclient.PodcastSeries r4 = r6.getSeries(r2)
            if (r4 == 0) goto L50
            boolean r4 = r6.updateOrInsertSeries(r7, r4)
            if (r4 != 0) goto L4f
            goto L50
        L4f:
            goto L35
        L50:
            java.lang.String r7 = "Series insert failed for "
            java.lang.String r8 = java.lang.String.valueOf(r2)
            int r0 = r8.length()
            if (r0 == 0) goto L61
            java.lang.String r7 = r7.concat(r8)
            goto L67
        L61:
            java.lang.String r8 = new java.lang.String
            r8.<init>(r7)
            r7 = r8
        L67:
            java.lang.String r8 = "PodcastContentProvider"
            android.util.Log.e(r8, r7)
            return r3
        L6d:
            java.util.ArrayList r8 = com.google.common.collect.Lists.newArrayList(r1)
            android.net.Uri r7 = r6.insertEpisodes(r7, r8, r0)
            if (r7 == 0) goto L89
            if (r0 == 0) goto L89
            android.content.Context r8 = r6.mContext
            android.content.ContentResolver r8 = r8.getContentResolver()
            android.net.Uri r0 = com.google.android.music.store.MusicContent.CONTENT_URI
            r8.notifyChange(r0, r3)
            android.content.Context r8 = r6.mContext
            com.google.android.music.store.RecentItemsManager.updateRecentItemsAsync(r8)
        L89:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.PodcastContentProviderHelper.insertEpisodes(com.google.android.music.store.Store, java.lang.String):android.net.Uri");
    }

    private boolean updateOrInsertSeries(Store store, com.google.android.music.cloudclient.PodcastSeries series) {
        boolean insertSeries;
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(this.mContext, obj);
        try {
            Account streamingAccount = musicPreferences.getStreamingAccount();
            if (streamingAccount != null) {
                if (getSeriesFromDatabase(series.mSeriesId) != null) {
                    insertSeries = store.updateSeries(Store.computeAccountHash(streamingAccount), series);
                } else {
                    insertSeries = store.insertSeries(Store.computeAccountHash(streamingAccount), series);
                }
                if (series.mDirty) {
                    SyncManager.requestSyncUserInitiated(musicPreferences);
                }
                return insertSeries;
            }
            return false;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    private Uri insertEpisodes(Store store, List<com.google.android.music.cloudclient.PodcastEpisode> episodes, boolean addToLibrary) {
        List<Long> tryToInsertOrUpdatePodcastEpisodes;
        Object obj = new Object();
        try {
            Account streamingAccount = MusicPreferences.getMusicPreferences(this.mContext, obj).getStreamingAccount();
            MusicPreferences.releaseMusicPreferences(obj);
            if (streamingAccount == null || (tryToInsertOrUpdatePodcastEpisodes = store.tryToInsertOrUpdatePodcastEpisodes(Store.computeAccountHash(streamingAccount), episodes)) == null || tryToInsertOrUpdatePodcastEpisodes.size() <= 0) {
                return null;
            }
            int size = tryToInsertOrUpdatePodcastEpisodes.size();
            StringBuilder sb = new StringBuilder(43);
            sb.append("Successfully inserted ");
            sb.append(size);
            sb.append(" episodes.");
            Log.i("PodcastContentProvider", sb.toString());
            return AudioContract.getSelectedAudioUri(tryToInsertOrUpdatePodcastEpisodes);
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    private com.google.android.music.cloudclient.PodcastSeries getSeries(String seriesId) {
        com.google.android.music.cloudclient.PodcastSeries seriesFromDatabase = getSeriesFromDatabase(seriesId);
        if (seriesFromDatabase != null && (seriesFromDatabase.mSubscribed || this.mDownloadedOnly)) {
            return seriesFromDatabase;
        }
        com.google.android.music.cloudclient.PodcastSeries seriesFromCache = getSeriesFromCache(seriesId);
        if (seriesFromCache == null && !this.mDownloadedOnly && (seriesFromCache = getSeriesFromServer(seriesId)) != null) {
            this.mCache.putSeries(seriesFromCache);
        }
        if (seriesFromCache == null) {
            return seriesFromDatabase;
        }
        if (seriesFromDatabase == null) {
            return seriesFromCache;
        }
        return mergeSeriesMetadata(seriesFromCache, seriesFromDatabase);
    }

    private com.google.android.music.cloudclient.PodcastEpisode getEpisode(String episodeId) {
        com.google.android.music.cloudclient.PodcastEpisode episode = this.mStore.getEpisode(episodeId);
        if (episode == null) {
            episode = this.mCache.getEpisode(episodeId);
        }
        if (episode == null && !this.mDownloadedOnly) {
            try {
                com.google.android.music.cloudclient.PodcastEpisode episodeById = this.mMusicCloud.getEpisodeById(episodeId);
                this.mCache.putEpisode(episodeById);
                return episodeById;
            } catch (IOException | InterruptedException e) {
                String valueOf = String.valueOf(episodeId);
                Log.e("PodcastContentProvider", valueOf.length() != 0 ? "Failed to retrieve episode ".concat(valueOf) : new String("Failed to retrieve episode "), e);
                return null;
            }
        }
        return episode;
    }

    private FetchRadioStationAnnotationResponseJson getPodlist(String podlistId) {
        FetchRadioStationAnnotationResponseJson radioStationAnnotation = this.mCache.getRadioStationAnnotation(podlistId);
        if (radioStationAnnotation == null && !this.mDownloadedOnly) {
            try {
                radioStationAnnotation = this.mMusicCloud.getRadioStationAnnotation(podlistId, MixDescriptor.Type.CURATED_SEED);
            } catch (IOException | InterruptedException e) {
                String valueOf = String.valueOf(podlistId);
                Log.w("PodcastContentProvider", valueOf.length() != 0 ? "Failed to retrieve Podlist: ".concat(valueOf) : new String("Failed to retrieve Podlist: "), e);
            }
            if (radioStationAnnotation != null) {
                this.mCache.putRadioStationAnnotation(podlistId, radioStationAnnotation);
            }
        }
        return radioStationAnnotation;
    }

    private com.google.android.music.cloudclient.PodcastSeries getSeriesFromDatabase(String seriesId) {
        return this.mStore.getSeries(seriesId, true, this.mDownloadedOnly);
    }

    private com.google.android.music.cloudclient.PodcastSeries getSeriesFromCache(String seriesId) {
        return this.mCache.getSeries(seriesId);
    }

    private com.google.android.music.cloudclient.PodcastSeries getSeriesFromServer(String seriesId) {
        return getSeriesFromServer(seriesId, null);
    }

    private com.google.android.music.cloudclient.PodcastSeries getSeriesFromServer(String seriesId, String continuationToken) {
        if (this.mDownloadedOnly) {
            return null;
        }
        try {
            com.google.android.music.cloudclient.PodcastSeries seriesById = this.mMusicCloud.getSeriesById(seriesId, continuationToken);
            for (com.google.android.music.cloudclient.PodcastEpisode podcastEpisode : seriesById.mEpisodes) {
                podcastEpisode.mSeriesId = seriesId;
            }
            return seriesById;
        } catch (IOException | InterruptedException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor listSubscribedAndPinnedSeries(String[] projection) {
        List<com.google.android.music.cloudclient.PodcastSeries> subscribedAndPinnedSeries = this.mStore.getSubscribedAndPinnedSeries();
        MatrixCursor emptyCursor = emptyCursor(projection);
        for (com.google.android.music.cloudclient.PodcastSeries podcastSeries : subscribedAndPinnedSeries) {
            if (!this.mDownloadedOnly || podcastSeries.hasDownloadedEpisodes()) {
                emptyCursor.addRow(ProjectionUtils.project(podcastSeries, projection));
            }
        }
        return emptyCursor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cursor listPodcastSeriesForBrowse(String[] projection) {
        String queryParameter = this.mUri.getQueryParameter("id");
        PodcastBrowseResponseJson podcastBrowseResponse = this.mCache.getPodcastBrowseResponse(queryParameter);
        if (podcastBrowseResponse == null) {
            try {
                podcastBrowseResponse = this.mMusicCloud.getPodcastSeriesByBrowseId(queryParameter);
                this.mCache.putPodcastBrowseResponse(queryParameter, podcastBrowseResponse);
            } catch (IOException | InterruptedException e) {
                String valueOf = String.valueOf(queryParameter);
                Log.e("PodcastContentProvider", valueOf.length() != 0 ? "Failed to fetch series for browse id ".concat(valueOf) : new String("Failed to fetch series for browse id "), e);
                return emptyCursor(projection);
            }
        }
        MatrixCursor emptyCursor = emptyCursor(projection);
        for (com.google.android.music.cloudclient.PodcastSeries podcastSeries : podcastBrowseResponse.series) {
            com.google.android.music.cloudclient.PodcastSeries seriesFromDatabase = getSeriesFromDatabase(podcastSeries.mSeriesId);
            if (seriesFromDatabase != null) {
                mergeSeriesMetadata(podcastSeries, seriesFromDatabase);
            }
            emptyCursor.addRow(ProjectionUtils.project(podcastSeries, projection));
        }
        return emptyCursor;
    }

    private com.google.android.music.cloudclient.PodcastSeries mergeSeriesMetadata(com.google.android.music.cloudclient.PodcastSeries canonicalSeries, com.google.android.music.cloudclient.PodcastSeries fromSeries) {
        canonicalSeries.mId = fromSeries.mId;
        canonicalSeries.mLocalCopyType = fromSeries.mLocalCopyType;
        mergePlaybackMetadata(canonicalSeries.mEpisodes, fromSeries.mEpisodes);
        return canonicalSeries;
    }

    private List<com.google.android.music.cloudclient.PodcastEpisode> getEpisodesWithMetadataForPlayableItems(List<FetchRadioStationAnnotationResponseJson.StationAnnotation.PlayableItem> playableItems) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (FetchRadioStationAnnotationResponseJson.StationAnnotation.PlayableItem playableItem : playableItems) {
            if (playableItem.mEpisode != null) {
                arrayList.add(playableItem.mEpisode);
                com.google.android.music.cloudclient.PodcastEpisode episode = this.mStore.getEpisode(playableItem.mEpisode.mEpisodeId);
                if (episode != null) {
                    arrayList2.add(episode);
                }
            }
        }
        mergePlaybackMetadata(arrayList, arrayList2);
        return arrayList;
    }

    private List<com.google.android.music.cloudclient.PodcastEpisode> mergePlaybackMetadata(List<com.google.android.music.cloudclient.PodcastEpisode> canonicalEpisodes, List<com.google.android.music.cloudclient.PodcastEpisode> fromEpisodes) {
        HashMap hashMap = new HashMap();
        for (com.google.android.music.cloudclient.PodcastEpisode podcastEpisode : fromEpisodes) {
            if (podcastEpisode.mId > 0 || podcastEpisode.mKeptOff || podcastEpisode.mLastPlayedPositionMillis > 0 || podcastEpisode.mMusicId > 0) {
                hashMap.put(podcastEpisode.mEpisodeId, podcastEpisode);
            }
        }
        for (com.google.android.music.cloudclient.PodcastEpisode podcastEpisode2 : canonicalEpisodes) {
            com.google.android.music.cloudclient.PodcastEpisode podcastEpisode3 = (com.google.android.music.cloudclient.PodcastEpisode) hashMap.get(podcastEpisode2.mEpisodeId);
            if (podcastEpisode3 != null) {
                podcastEpisode2.mId = podcastEpisode3.mId;
                podcastEpisode2.mKeptOff = podcastEpisode3.mKeptOff;
                podcastEpisode2.mLastPlayedPositionMillis = podcastEpisode3.mLastPlayedPositionMillis;
                podcastEpisode2.mMusicId = podcastEpisode3.mMusicId;
                podcastEpisode2.mHasLocal = podcastEpisode3.mHasLocal;
            }
        }
        return canonicalEpisodes;
    }
}

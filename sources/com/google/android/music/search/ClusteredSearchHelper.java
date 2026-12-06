package com.google.android.music.search;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.CancellationSignal;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.cloudclient.AlbumJson;
import com.google.android.music.cloudclient.ArtistJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.SearchClientResponseJson;
import com.google.android.music.search.AutoValue_ClusteredSearchHelper;
import com.google.android.music.search.SearchClusterInfo;
import com.google.android.music.store.ContentCache;
import com.google.android.music.store.DatabaseSearchHelper;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.NautilusContentProviderHelper;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.store.Store;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes2.dex */
public abstract class ClusteredSearchHelper {
    static final int[] DEFAULT_SEGMENT_ORDER;
    private static final HashMap<Integer, String> FALLBACK_SEARCH_CLUSTER_IDS;
    private MusicCloud mCloud;
    private int mMaxServerResults;
    private int mMinSearchLength;
    private String[] mProjection;
    private final Exclusions mExclusions = new Exclusions();
    DatabaseSearchHelperProvider mDbProvider = new DatabaseSearchHelperProvider(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract CancellationSignal getCancellationSignal();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Context getContext();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract ExecutorService getExecutor();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getFilterIndex();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getMaxResults();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract List<String> getProjectionList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String getQuery();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getSearchResultType();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getTimeoutInMillis();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String getVoiceActionParam();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean isGlobalSearch();

    static {
        HashMap<Integer, String> hashMap = new HashMap<>();
        FALLBACK_SEARCH_CLUSTER_IDS = hashMap;
        hashMap.put(5, "search_genre");
        FALLBACK_SEARCH_CLUSTER_IDS.put(2, "search_artist");
        FALLBACK_SEARCH_CLUSTER_IDS.put(3, "search_album");
        FALLBACK_SEARCH_CLUSTER_IDS.put(1, "search_track");
        FALLBACK_SEARCH_CLUSTER_IDS.put(6, "search_radio");
        FALLBACK_SEARCH_CLUSTER_IDS.put(4, "search_playlist");
        FALLBACK_SEARCH_CLUSTER_IDS.put(8, "search_video");
        FALLBACK_SEARCH_CLUSTER_IDS.put(7, "search_situation");
        FALLBACK_SEARCH_CLUSTER_IDS.put(9, "search_podcast_series");
        FALLBACK_SEARCH_CLUSTER_IDS.put(0, "");
        DEFAULT_SEGMENT_ORDER = new int[]{5, 2, 3, 1, 6, 4, 8, 7, 9};
    }

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract ClusteredSearchHelper autoBuild();

        public abstract Builder cancellationSignal(CancellationSignal signal);

        public abstract Builder context(Context context);

        public abstract Builder executor(ExecutorService executor);

        public abstract Builder filterIndex(int filterIndex);

        public abstract Builder globalSearch(boolean isGlobalSearch);

        public abstract Builder maxResults(int maxResults);

        public abstract Builder projectionList(List<String> projectionList);

        public abstract Builder query(String query);

        public abstract Builder searchResultType(int searchResultType);

        public abstract Builder timeoutInMillis(int timeoutInMillis);

        public abstract Builder voiceActionParam(String voiceActionParam);

        public ClusteredSearchHelper build() {
            ClusteredSearchHelper autoBuild = autoBuild();
            autoBuild.init();
            return autoBuild;
        }
    }

    public static Builder builder() {
        return new AutoValue_ClusteredSearchHelper.Builder().searchResultType(2).maxResults(1000).timeoutInMillis(15000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        this.mCloud = Factory.getMusicCloud(getContext());
        this.mMinSearchLength = Gservices.getInt(getContext().getContentResolver(), "music_min_search_length", 1);
        this.mMaxServerResults = ConfigUtils.getSearchClientMaxResults();
        validate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] getProjection() {
        if (this.mProjection == null) {
            this.mProjection = (String[]) getProjectionList().toArray(new String[0]);
        }
        return this.mProjection;
    }

    private void validate() {
        Preconditions.checkArgument(!TextUtils.isEmpty(getQuery()), "query must not be empty");
        Preconditions.checkArgument(getQuery().length() >= this.mMinSearchLength, "query must be longer than the minimum search length.");
        boolean z = getTimeoutInMillis() >= 1000;
        int timeoutInMillis = getTimeoutInMillis();
        StringBuilder sb = new StringBuilder(53);
        sb.append("Search timeout must be >= 1000 but it was ");
        sb.append(timeoutInMillis);
        Preconditions.checkArgument(z, sb.toString());
    }

    public static SearchCursor emptyQuery(String[] projection) {
        SearchCursor searchCursor = new SearchCursor(new MatrixCursor(projection, 0));
        searchCursor.setClusterList(new ArrayList(0));
        searchCursor.setQuery("");
        return searchCursor;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.music.search.SearchCursor query() {
        /*
            r5 = this;
            java.lang.String r0 = r5.getQuery()
            int r0 = r0.length()
            int r1 = r5.mMinSearchLength
            if (r0 >= r1) goto L23
            android.database.MatrixCursor r0 = new android.database.MatrixCursor
            java.lang.String[] r1 = r5.getProjection()
            r0.<init>(r1)
            com.google.android.music.search.SearchCursor r1 = new com.google.android.music.search.SearchCursor
            r1.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.setClusterList(r0)
            return r1
        L23:
            int r0 = r5.getSearchResultType()
            r1 = 3
            if (r0 == r1) goto L58
            java.util.concurrent.Future r0 = r5.fetchServerResults()
            r1 = 0
            int r2 = r5.getTimeoutInMillis()     // Catch: java.lang.Exception -> L3d java.util.concurrent.TimeoutException -> L48
            long r2 = (long) r2     // Catch: java.lang.Exception -> L3d java.util.concurrent.TimeoutException -> L48
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L3d java.util.concurrent.TimeoutException -> L48
            java.lang.Object r0 = r0.get(r2, r4)     // Catch: java.lang.Exception -> L3d java.util.concurrent.TimeoutException -> L48
            com.google.android.music.cloudclient.SearchClientResponseJson r0 = (com.google.android.music.cloudclient.SearchClientResponseJson) r0     // Catch: java.lang.Exception -> L3d java.util.concurrent.TimeoutException -> L48
            goto L4b
        L3d:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.String r2 = "ClusteredSearchHelper"
            android.util.Log.e(r2, r0)
            goto L4a
        L48:
            r0 = move-exception
        L4a:
            r0 = r1
        L4b:
            if (r0 != 0) goto L53
            r0 = 1
            com.google.android.music.search.SearchCursor r0 = r5.doLocalOnlySearch(r0)
            return r0
        L53:
            com.google.android.music.search.SearchCursor r0 = r5.doRemoteAndLocalSearch(r0)
            return r0
        L58:
            r0 = 0
            com.google.android.music.search.SearchCursor r0 = r5.doLocalOnlySearch(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.search.ClusteredSearchHelper.query():com.google.android.music.search.SearchCursor");
    }

    Future<SearchClientResponseJson> fetchServerResults() {
        final Future<SearchClientResponseJson> submit = getExecutor().submit(new Callable<SearchClientResponseJson>() { // from class: com.google.android.music.search.ClusteredSearchHelper.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public SearchClientResponseJson call() throws Exception {
                SearchClientResponseJson searchResponse = ContentCache.getInstance(ClusteredSearchHelper.this.getContext()).getSearchResponse(ClusteredSearchHelper.this.getQuery());
                if (searchResponse != null) {
                    return searchResponse;
                }
                SearchClientResponseJson search = Factory.getMusicCloud(ClusteredSearchHelper.this.getContext()).search(ClusteredSearchHelper.this.getQuery(), null, ClusteredSearchHelper.this.mMaxServerResults, ClusteredSearchHelper.this.getVoiceActionParam());
                ContentCache.getInstance(ClusteredSearchHelper.this.getContext()).putSearchResponse(ClusteredSearchHelper.this.getQuery(), search);
                return search;
            }
        });
        if (getCancellationSignal() != null) {
            getCancellationSignal().setOnCancelListener(new CancellationSignal.OnCancelListener(this) { // from class: com.google.android.music.search.ClusteredSearchHelper.2
                @Override // android.os.CancellationSignal.OnCancelListener
                public void onCancel() {
                    submit.cancel(true);
                }
            });
        }
        return submit;
    }

    SearchCursor doRemoteAndLocalSearch(SearchClientResponseJson response) {
        if (response.clusterDetail == null || response.clusterDetail.isEmpty()) {
            return doFallbackSearchSorting(response);
        }
        List<CursorTypeSet> fetchLocalAndRemoteSearchResults = fetchLocalAndRemoteSearchResults(response);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (getSearchResultType() == 2) {
            populateByMergingRemoteAndLocal(fetchLocalAndRemoteSearchResults, response, arrayList, arrayList2);
        } else {
            populateBySeparatingRemoteAndLocal(fetchLocalAndRemoteSearchResults, response, arrayList, arrayList2);
        }
        SearchCursor fromCursorList = SearchCursor.fromCursorList(arrayList2, getProjection());
        fromCursorList.setQuery(getQuery());
        fromCursorList.setClusterList(arrayList);
        if (!TextUtils.isEmpty(response.suggestedQuery)) {
            fromCursorList.setSuggestedQuery(response.suggestedQuery);
        }
        return fromCursorList;
    }

    private List<CursorTypeSet> fetchLocalAndRemoteSearchResults(SearchClientResponseJson response) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SearchClientResponseJson.ClusterDetail clusterDetail : response.clusterDetail) {
            CursorTypeSet cursorTypeSet = new CursorTypeSet(clusterDetail.cluster.type);
            if (clusterDetail.entries != null) {
                for (SearchClientResponseJson.SearchClientResponseEntry searchClientResponseEntry : clusterDetail.entries) {
                    if (searchClientResponseEntry.type == 4) {
                        addPlaylistEntry(arrayList2, cursorTypeSet.navigational, searchClientResponseEntry, TagNormalizer.getDefaultInstance());
                    } else {
                        addEntryToCursor(cursorTypeSet.remote, cursorTypeSet.navigational, searchClientResponseEntry, TagNormalizer.getDefaultInstance());
                    }
                }
            }
            if (clusterDetail.cluster.category == 1 || getSearchResultType() == 1) {
                cursorTypeSet.local = performLocalQuery(clusterDetail.cluster.type);
            }
            if (!arrayList2.isEmpty()) {
                Preconditions.checkState(cursorTypeSet.remote.getCount() == 0, "remoteCursor and remotePlaylists should not be populated simultaneously, but both currently have items");
                cursorTypeSet.remote = DatabaseSearchHelper.dedupeNautilusPlaylists(arrayList2, cursorTypeSet.local, getProjection());
                arrayList2.clear();
            }
            arrayList.add(cursorTypeSet);
        }
        return arrayList;
    }

    private SearchClusterInfo createSearchClusterInfo(SearchClientResponseJson.ClusterDetail clusterDetail, int startIndex, int itemCount, int clusterPosition, int clusterOrigin) {
        SearchClusterInfo.Builder newBuilder = SearchClusterInfo.newBuilder();
        String str = clusterDetail.displayName;
        if (TextUtils.isEmpty(str)) {
            if (clusterDetail.cluster.category == 1) {
                str = getFallbackClusterTitle(clusterDetail.cluster.type);
            } else if (clusterDetail.cluster.category == 2) {
                str = getBestMatchClusterName();
            } else {
                str = "";
            }
        }
        newBuilder.setName(str);
        String str2 = clusterDetail.resultToken;
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        newBuilder.setResultToken(str2);
        newBuilder.setType(clusterDetail.cluster.type);
        newBuilder.setCategory(clusterDetail.cluster.category);
        newBuilder.setClusterPosition(clusterPosition);
        newBuilder.setStartIndex(startIndex);
        newBuilder.setEndIndex((startIndex + itemCount) - 1);
        newBuilder.setId(clusterDetail.cluster.id);
        newBuilder.setClusterOrigin(clusterOrigin);
        return newBuilder.build();
    }

    private void populateByMergingRemoteAndLocal(List<CursorTypeSet> cursorTypeSets, SearchClientResponseJson response, List<SearchClusterInfo> clusters, List<Cursor> resultCursors) {
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < cursorTypeSets.size(); i3++) {
            SearchClientResponseJson.ClusterDetail clusterDetail = response.clusterDetail.get(i3);
            int addAllResultsToCursorList = cursorTypeSets.get(i3).addAllResultsToCursorList(resultCursors);
            if (addAllResultsToCursorList != 0) {
                clusters.add(createSearchClusterInfo(clusterDetail, i, addAllResultsToCursorList, i2, 3));
                i += addAllResultsToCursorList;
                i2++;
            }
        }
    }

    private void populateBySeparatingRemoteAndLocal(List<CursorTypeSet> cursorTypeSets, SearchClientResponseJson response, List<SearchClusterInfo> clusters, List<Cursor> resultCursors) {
        int addRemoteResultsToCursorList;
        int[] iArr = {2, 1};
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < 2) {
            int i4 = iArr[i];
            int i5 = i3;
            int i6 = i2;
            for (int i7 = 0; i7 < cursorTypeSets.size(); i7++) {
                CursorTypeSet cursorTypeSet = cursorTypeSets.get(i7);
                SearchClientResponseJson.ClusterDetail clusterDetail = response.clusterDetail.get(i7);
                if (clusterDetail.cluster.category != 2) {
                    if (i4 != 1) {
                        addRemoteResultsToCursorList = i4 != 2 ? 0 : cursorTypeSet.addLocalResultsToCursorList(resultCursors);
                    } else {
                        addRemoteResultsToCursorList = cursorTypeSet.addRemoteResultsToCursorList(resultCursors);
                    }
                    if (addRemoteResultsToCursorList != 0) {
                        clusters.add(createSearchClusterInfo(clusterDetail, i6, addRemoteResultsToCursorList, i5, i4));
                        i6 += addRemoteResultsToCursorList;
                        i5++;
                    }
                }
            }
            i++;
            i2 = i6;
            i3 = i5;
        }
    }

    SearchCursor doFallbackSearchSorting(SearchClientResponseJson response) {
        int[] iArr;
        int[] iArr2;
        int addRemoteResultsToCursorList;
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        if (response.clusterOrder != null && !response.clusterOrder.isEmpty()) {
            iArr2 = new int[response.clusterOrder.size()];
            for (int i3 = 0; i3 < response.clusterOrder.size(); i3++) {
                int intValue = response.clusterOrder.get(i3).intValue();
                hashMap.put(Integer.valueOf(intValue), new CursorTypeSet(intValue));
                iArr2[i3] = intValue;
            }
        } else {
            int i4 = 0;
            while (true) {
                iArr = DEFAULT_SEGMENT_ORDER;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = iArr[i4];
                hashMap.put(Integer.valueOf(i5), new CursorTypeSet(i5));
                i4++;
            }
            iArr2 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        SearchClientResponseJson.SearchClientResponseEntry searchClientResponseEntry = null;
        float f = 0.0f;
        for (SearchClientResponseJson.SearchClientResponseEntry searchClientResponseEntry2 : response.entries) {
            if (hashMap.containsKey(Integer.valueOf(searchClientResponseEntry2.type))) {
                CursorTypeSet cursorTypeSet = (CursorTypeSet) hashMap.get(Integer.valueOf(searchClientResponseEntry2.type));
                if (searchClientResponseEntry2.type == 4) {
                    addPlaylistEntry(arrayList, cursorTypeSet.navigational, searchClientResponseEntry2, TagNormalizer.getDefaultInstance());
                } else {
                    addEntryToCursor(cursorTypeSet.remote, cursorTypeSet.navigational, searchClientResponseEntry2, TagNormalizer.getDefaultInstance());
                }
                if (searchClientResponseEntry2.navigationalResult && searchClientResponseEntry2.navigationalConfidence > f) {
                    f = searchClientResponseEntry2.navigationalConfidence;
                    searchClientResponseEntry = searchClientResponseEntry2;
                }
            }
        }
        for (int i6 : iArr2) {
            ((CursorTypeSet) hashMap.get(Integer.valueOf(i6))).local = performLocalQuery(i6);
        }
        if (hashMap.containsKey(4)) {
            CursorTypeSet cursorTypeSet2 = (CursorTypeSet) hashMap.get(4);
            cursorTypeSet2.remote = DatabaseSearchHelper.dedupeNautilusPlaylists(arrayList, cursorTypeSet2.local, getProjection());
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (getSearchResultType() == 2) {
            if (searchClientResponseEntry == null) {
                i = 0;
                i2 = 0;
            } else {
                MatrixCursor matrixCursor = new MatrixCursor(getProjection());
                addEntryToCursor(matrixCursor, matrixCursor, searchClientResponseEntry, TagNormalizer.getDefaultInstance());
                arrayList2.add(matrixCursor);
                SearchClusterInfo.Builder newBuilder = SearchClusterInfo.newBuilder();
                newBuilder.setClusterPosition(0);
                newBuilder.setName(getBestMatchClusterName());
                newBuilder.setStartIndex(0);
                newBuilder.setEndIndex(0);
                newBuilder.setCategory(2);
                newBuilder.setType(searchClientResponseEntry.type);
                newBuilder.setId("search_best_match");
                newBuilder.setClusterOrigin(3);
                arrayList3.add(newBuilder.build());
                i = 1;
                i2 = 1;
            }
            for (int i7 : iArr2) {
                int addAllResultsToCursorList = ((CursorTypeSet) hashMap.get(Integer.valueOf(i7))).addAllResultsToCursorList(arrayList2);
                if (addAllResultsToCursorList > 0) {
                    SearchClusterInfo.Builder newBuilder2 = SearchClusterInfo.newBuilder();
                    newBuilder2.setClusterPosition(i);
                    newBuilder2.setType(i7);
                    newBuilder2.setName(getFallbackClusterTitle(i7));
                    newBuilder2.setCategory(1);
                    newBuilder2.setStartIndex(i2);
                    i2 += addAllResultsToCursorList;
                    newBuilder2.setEndIndex(i2 - 1);
                    newBuilder2.setId(FALLBACK_SEARCH_CLUSTER_IDS.get(Integer.valueOf(i7)));
                    newBuilder2.setClusterOrigin(3);
                    arrayList3.add(newBuilder2.build());
                    i++;
                }
            }
        } else if (getSearchResultType() == 1) {
            int[] iArr3 = {2, 1};
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (i8 < 2) {
                int i11 = iArr3[i8];
                int i12 = i10;
                int i13 = i9;
                for (int i14 : iArr2) {
                    CursorTypeSet cursorTypeSet3 = (CursorTypeSet) hashMap.get(Integer.valueOf(i14));
                    if (i11 != 1) {
                        addRemoteResultsToCursorList = i11 != 2 ? 0 : cursorTypeSet3.addLocalResultsToCursorList(arrayList2);
                    } else {
                        addRemoteResultsToCursorList = cursorTypeSet3.addRemoteResultsToCursorList(arrayList2);
                    }
                    if (addRemoteResultsToCursorList > 0) {
                        SearchClusterInfo.Builder newBuilder3 = SearchClusterInfo.newBuilder();
                        newBuilder3.setClusterPosition(i13);
                        newBuilder3.setType(i14);
                        newBuilder3.setName(getFallbackClusterTitle(i14));
                        newBuilder3.setCategory(1);
                        newBuilder3.setStartIndex(i12);
                        i12 += addRemoteResultsToCursorList;
                        newBuilder3.setEndIndex(i12 - 1);
                        newBuilder3.setId(FALLBACK_SEARCH_CLUSTER_IDS.get(Integer.valueOf(i14)));
                        newBuilder3.setClusterOrigin(i11);
                        arrayList3.add(newBuilder3.build());
                        i13++;
                    }
                }
                i8++;
                i9 = i13;
                i10 = i12;
            }
        }
        SearchCursor fromCursorList = SearchCursor.fromCursorList(arrayList2, getProjection());
        fromCursorList.setQuery(getQuery());
        fromCursorList.setClusterList(arrayList3);
        return fromCursorList;
    }

    private SearchCursor doLocalOnlySearch(boolean timeout) {
        int[] iArr = {2, 3, 1, 4};
        ArrayList arrayList = new ArrayList(4);
        ArrayList arrayList2 = new ArrayList(4);
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            Cursor performLocalQuery = performLocalQuery(iArr[i2]);
            if (performLocalQuery != null && performLocalQuery.getCount() != 0) {
                arrayList.add(performLocalQuery);
                SearchClusterInfo.Builder newBuilder = SearchClusterInfo.newBuilder();
                newBuilder.setCategory(1);
                newBuilder.setType(iArr[i2]);
                newBuilder.setStartIndex(i);
                newBuilder.setEndIndex((performLocalQuery.getCount() + i) - 1);
                newBuilder.setResultToken("");
                newBuilder.setName(getFallbackClusterTitle(iArr[i2]));
                newBuilder.setClusterPosition(i2);
                newBuilder.setId(FALLBACK_SEARCH_CLUSTER_IDS.get(Integer.valueOf(iArr[i2])));
                newBuilder.setClusterOrigin(2);
                arrayList2.add(newBuilder.build());
                i += performLocalQuery.getCount();
            }
        }
        SearchCursor fromCursorList = SearchCursor.fromCursorList(arrayList, getProjection());
        fromCursorList.setClusterList(arrayList2);
        fromCursorList.setLocalOnly(true);
        fromCursorList.setConnectionTimeout(timeout);
        fromCursorList.setQuery(getQuery());
        return fromCursorList;
    }

    private Cursor performLocalQuery(int type) {
        Cursor searchTracks;
        DatabaseWrapper beginRead = this.mDbProvider.beginRead();
        try {
            DatabaseSearchHelper databaseSearchHelper = this.mDbProvider.getDatabaseSearchHelper(beginRead);
            if (type == 1) {
                searchTracks = databaseSearchHelper.searchTracks(this.mExclusions.trackIds);
            } else if (type == 2) {
                searchTracks = databaseSearchHelper.searchArtists(this.mExclusions.artistIds, this.mExclusions.artistMetajamIds);
            } else if (type == 3) {
                searchTracks = databaseSearchHelper.searchAlbums(this.mExclusions.albumIds);
            } else {
                searchTracks = type != 4 ? null : databaseSearchHelper.searchPlaylists();
            }
            return searchTracks;
        } finally {
            this.mDbProvider.endRead(beginRead);
        }
    }

    private void addPlaylistEntry(List<Object[]> resultsList, MatrixCursor navigationalCursor, SearchClientResponseJson.SearchClientResponseEntry entry, TagNormalizer normalizer) {
        Preconditions.checkArgument(entry.type == 4, "addPlaylistEntry can only be called on playlist entities");
        Object[] project = ProjectionUtils.project(entry.playlist, getProjection());
        if (entry.navigationalResult) {
            navigationalCursor.addRow(project);
        } else {
            resultsList.add(project);
        }
    }

    private void addEntryToCursor(MatrixCursor resultsCursor, MatrixCursor navigationalCursor, SearchClientResponseJson.SearchClientResponseEntry entry, TagNormalizer normalizer) {
        Object[] project;
        switch (entry.type) {
            case 1:
                Track track = entry.track;
                if (getSearchResultType() == 2) {
                    this.mExclusions.trackIds.add(Long.valueOf(NautilusContentProviderHelper.generateLocalId(normalizer, track)));
                }
                project = ProjectionUtils.project(track, getProjection());
                break;
            case 2:
                ArtistJson artistJson = entry.artist;
                if (getSearchResultType() == 2) {
                    this.mExclusions.artistIds.add(Long.valueOf(NautilusContentProviderHelper.generateLocalId(normalizer, artistJson)));
                    this.mExclusions.artistMetajamIds.add(artistJson.mArtistId);
                }
                project = ProjectionUtils.project(artistJson, getProjection());
                break;
            case 3:
                AlbumJson albumJson = entry.album;
                if (getSearchResultType() == 2) {
                    this.mExclusions.albumIds.add(Long.valueOf(NautilusContentProviderHelper.generateLocalId(normalizer, albumJson)));
                }
                project = ProjectionUtils.project(albumJson, getProjection());
                break;
            case 4:
                project = ProjectionUtils.project(entry.playlist, getProjection());
                break;
            case 5:
                project = ProjectionUtils.project(entry.genre, getProjection());
                break;
            case 6:
                project = ProjectionUtils.project(entry.station, getProjection());
                break;
            case 7:
                project = ProjectionUtils.project(entry.situation, getProjection());
                break;
            case 8:
                project = ProjectionUtils.project(entry.video, getProjection());
                break;
            case 9:
                project = ProjectionUtils.project(entry.podcastSeries, getProjection());
                break;
            default:
                int i = entry.type;
                String valueOf = String.valueOf(entry);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
                sb.append("Illegal response entry type=");
                sb.append(i);
                sb.append(" entry=");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
        }
        if (!TextUtils.isEmpty(entry.searchEntryContext)) {
            addSearchEntryContextToRow(project, getProjection(), entry.searchEntryContext);
        }
        if (entry.navigationalResult) {
            navigationalCursor.addRow(project);
        } else {
            resultsCursor.addRow(project);
        }
    }

    void addSearchEntryContextToRow(Object[] row, String[] projection, String searchEntryContext) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(projection);
        Preconditions.checkNotNull(searchEntryContext);
        int i = 0;
        for (String str : projection) {
            if ("searchEntryContext".equals(str)) {
                row[i] = searchEntryContext;
                return;
            }
            i++;
        }
    }

    private String getFallbackClusterTitle(int type) {
        Resources resources = getContext().getResources();
        switch (type) {
            case 1:
                return resources.getString(R.string.tracks_title);
            case 2:
                return resources.getString(R.string.artists_title);
            case 3:
                return resources.getString(R.string.albums_title);
            case 4:
                return resources.getString(R.string.playlists_title);
            case 5:
                return resources.getString(R.string.genres_title);
            case 6:
                return resources.getString(R.string.radio_stations_title);
            case 7:
                return resources.getString(R.string.situations_cluster_title);
            case 8:
                return resources.getString(R.string.videos_cluster_title);
            case 9:
                return resources.getString(R.string.series_title);
            default:
                return "";
        }
    }

    private String getBestMatchClusterName() {
        return getContext().getString(R.string.bestmatch_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class Exclusions {
        final List<Long> albumIds;
        final List<Long> artistIds;
        final List<String> artistMetajamIds;
        final List<Long> trackIds;

        private Exclusions() {
            this.albumIds = new ArrayList();
            this.artistIds = new ArrayList();
            this.artistMetajamIds = new ArrayList();
            this.trackIds = new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CursorTypeSet {
        public Cursor local;
        public MatrixCursor navigational;
        public MatrixCursor remote;
        public final int type;

        CursorTypeSet(int type) {
            this.remote = new MatrixCursor(ClusteredSearchHelper.this.getProjection());
            this.navigational = new MatrixCursor(ClusteredSearchHelper.this.getProjection());
            this.type = type;
        }

        int addAllResultsToCursorList(List<Cursor> cursors) {
            int i = 0;
            if (this.navigational.getCount() > 0) {
                cursors.add(this.navigational);
                i = 0 + this.navigational.getCount();
            }
            Cursor cursor = this.local;
            if (cursor != null && cursor.getCount() > 0) {
                cursors.add(this.local);
                i += this.local.getCount();
            }
            if (this.remote.getCount() > 0) {
                cursors.add(this.remote);
                return i + this.remote.getCount();
            }
            return i;
        }

        int addRemoteResultsToCursorList(List<Cursor> cursors) {
            int i = 0;
            if (this.navigational.getCount() > 0) {
                cursors.add(this.navigational);
                i = 0 + this.navigational.getCount();
            }
            if (this.remote.getCount() > 0) {
                cursors.add(this.remote);
                return i + this.remote.getCount();
            }
            return i;
        }

        int addLocalResultsToCursorList(List<Cursor> cursors) {
            Cursor cursor = this.local;
            if (cursor == null || cursor.getCount() <= 0) {
                return 0;
            }
            cursors.add(this.local);
            return 0 + this.local.getCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class DatabaseSearchHelperProvider {
        final ClusteredSearchHelper helper;

        DatabaseSearchHelperProvider(ClusteredSearchHelper helper) {
            this.helper = helper;
        }

        DatabaseSearchHelper getDatabaseSearchHelper(DatabaseWrapper db) {
            return new DatabaseSearchHelper(db, this.helper.getQuery(), this.helper.getFilterIndex(), this.helper.getProjection(), this.helper.getCancellationSignal(), this.helper.isGlobalSearch());
        }

        DatabaseWrapper beginRead() {
            return Store.getInstance(this.helper.getContext()).beginRead();
        }

        void endRead(DatabaseWrapper db) {
            Store.getInstance(this.helper.getContext()).endRead(db);
        }
    }
}

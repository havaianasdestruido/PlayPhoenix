package com.google.android.music.sync.api;

import android.accounts.Account;
import android.accounts.AuthenticatorException;
import android.content.ContentResolver;
import android.content.Context;
import android.net.http.AndroidHttpClient;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.ActivityEventJson;
import com.google.android.music.cloudclient.AddBlacklistItemsRequestJson;
import com.google.android.music.cloudclient.GetBlacklistItemsResponseJson;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.RecordUserActivityRequestJson;
import com.google.android.music.cloudclient.RecordUserActivityResponseJson;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.BlacklistItem;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.Store;
import com.google.android.music.sync.api.MusicApiClient;
import com.google.android.music.sync.common.AuthInfo;
import com.google.android.music.sync.common.SyncHttpException;
import com.google.android.music.sync.google.model.BatchMutatePlaylistEntryRequest;
import com.google.android.music.sync.google.model.BatchMutatePlaylistRequest;
import com.google.android.music.sync.google.model.BatchMutatePodcastSeriesRequest;
import com.google.android.music.sync.google.model.BatchMutateResponse;
import com.google.android.music.sync.google.model.BatchMutateTrackRequest;
import com.google.android.music.sync.google.model.ConfigEntry;
import com.google.android.music.sync.google.model.ConfigEntryFeed;
import com.google.android.music.sync.google.model.FeedAsPostRequest;
import com.google.android.music.sync.google.model.MusicQueueableSyncEntity;
import com.google.android.music.sync.google.model.RadioEditStationsRequest;
import com.google.android.music.sync.google.model.RadioGetStationsResponse;
import com.google.android.music.sync.google.model.SyncableBlacklistItem;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.sync.google.model.SyncablePlaylistEntryFeed;
import com.google.android.music.sync.google.model.SyncablePlaylistFeed;
import com.google.android.music.sync.google.model.SyncablePodcastEpisode;
import com.google.android.music.sync.google.model.SyncablePodcastEpisodeFeed;
import com.google.android.music.sync.google.model.SyncablePodcastSeries;
import com.google.android.music.sync.google.model.SyncablePodcastSeriesFeed;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.sync.google.model.TrackFeed;
import com.google.android.music.sync.google.model.TrackTombstone;
import com.google.android.music.utils.DebugUtils;
import com.google.common.io.Closeables;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import repackaged.com.google.api.client.json.GenericJson;

/* loaded from: classes2.dex */
public class MusicApiClientImpl implements MusicApiClient {
    private final AuthInfo mAuthInfo;
    private final Context mContext;
    private final MusicHttpClient mHttpClient;
    private final ContentResolver mResolver;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);
    private static final Track sTrackInstance = new Track();
    private static final SyncablePlaylist sPlaylistInstance = new SyncablePlaylist();
    private static final SyncablePlaylistEntry sPlaylistEntryInstance = new SyncablePlaylistEntry();
    private static final SyncableRadioStation sRadioStationInstance = new SyncableRadioStation();
    private static final ConfigEntry sConfigEntryInstance = new ConfigEntry();
    private static final SyncableBlacklistItem sBlacklistItemInstance = new SyncableBlacklistItem();
    private static final SyncablePodcastSeries sPodcastSeriesInstance = new SyncablePodcastSeries();
    private static final SyncablePodcastEpisode sPodcastEpisodeInstance = new SyncablePodcastEpisode();
    private final boolean mLogHttp = DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP);
    private String mLoggingId = null;
    private String mAndroidId = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public interface HttpRequestCreator {
        HttpUriRequest createRequest(String uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class GetRequestCreator implements HttpRequestCreator {
        private String mEtag;

        @Override // com.google.android.music.sync.api.MusicApiClientImpl.HttpRequestCreator
        public HttpUriRequest createRequest(String uri) {
            HttpGet httpGet = new HttpGet(uri);
            httpGet.addHeader("Connection", "Keep-Alive");
            if (!TextUtils.isEmpty(this.mEtag)) {
                httpGet.addHeader("If-None-Match", this.mEtag);
            }
            return httpGet;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PostRequestCreator implements HttpRequestCreator {
        private final HttpEntity mEntity;

        public PostRequestCreator(HttpEntity entity) {
            this.mEntity = entity;
        }

        @Override // com.google.android.music.sync.api.MusicApiClientImpl.HttpRequestCreator
        public HttpUriRequest createRequest(String uri) {
            HttpPost httpPost = new HttpPost(uri);
            httpPost.addHeader("Connection", "Keep-Alive");
            httpPost.addHeader("Content-Type", "application/json");
            httpPost.setEntity(this.mEntity);
            return httpPost;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PutRequestCreator implements HttpRequestCreator {
        private final HttpEntity mEntity;

        public PutRequestCreator(HttpEntity entity) {
            this.mEntity = entity;
        }

        @Override // com.google.android.music.sync.api.MusicApiClientImpl.HttpRequestCreator
        public HttpUriRequest createRequest(String uri) {
            HttpPost httpPost = new HttpPost(uri);
            httpPost.addHeader("Connection", "Keep-Alive");
            httpPost.addHeader("Content-Type", "application/json");
            httpPost.addHeader("X-HTTP-Method-Override", "PUT");
            httpPost.setEntity(this.mEntity);
            return httpPost;
        }
    }

    /* loaded from: classes2.dex */
    private static class DeleteRequestCreator implements HttpRequestCreator {
        @Override // com.google.android.music.sync.api.MusicApiClientImpl.HttpRequestCreator
        public HttpUriRequest createRequest(String uri) {
            HttpPost httpPost = new HttpPost(uri);
            httpPost.addHeader("Connection", "Keep-Alive");
            httpPost.addHeader("Content-Type", "application/json");
            httpPost.addHeader("X-HTTP-Method-Override", "DELETE");
            return httpPost;
        }
    }

    public MusicApiClientImpl(Context context, AuthInfo authInfo) {
        this.mContext = context;
        this.mAuthInfo = authInfo;
        this.mHttpClient = Factory.getNewMusicHttpClient(context);
        this.mResolver = context.getContentResolver();
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public void close() {
        this.mHttpClient.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MethodExecutionResult {
        public String mEtag;
        public InputStream mInputStream;

        public MethodExecutionResult(InputStream inputStream, String etag) {
            this.mInputStream = inputStream;
            this.mEtag = etag;
        }
    }

    private String getLoggingId() {
        if (this.mLoggingId == null) {
            try {
                this.mLoggingId = MusicPreferences.getMusicPreferences(this.mContext, this).getLoggingId();
            } finally {
                MusicPreferences.releaseMusicPreferences(this);
            }
        }
        return this.mLoggingId;
    }

    private String getAndroidId() {
        if (this.mAndroidId == null) {
            this.mAndroidId = String.valueOf(Gservices.getLong(this.mContext.getContentResolver(), "android_id", 0L));
        }
        return this.mAndroidId;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x025e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.google.android.music.sync.api.MusicApiClientImpl.MethodExecutionResult createAndExecuteMethod(com.google.android.music.sync.api.MusicApiClientImpl.HttpRequestCreator r19, android.accounts.Account r20, java.lang.String r21) throws com.google.android.music.sync.common.SyncHttpException, java.io.IOException, android.accounts.AuthenticatorException, com.google.android.music.sync.api.ConflictException, com.google.android.music.sync.api.BadRequestException, com.google.android.music.sync.api.ForbiddenException, com.google.android.music.sync.api.ServiceUnavailableException, com.google.android.music.sync.api.ResourceNotFoundException, com.google.android.music.sync.api.NotModifiedException {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.sync.api.MusicApiClientImpl.createAndExecuteMethod(com.google.android.music.sync.api.MusicApiClientImpl$HttpRequestCreator, android.accounts.Account, java.lang.String):com.google.android.music.sync.api.MusicApiClientImpl$MethodExecutionResult");
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public <T extends GenericJson & MusicQueueableSyncEntity> void mutateItem(Account account, T item, MusicApiClient.OpType opType) throws SyncHttpException, IOException, AuthenticatorException, InvalidDataException, ConflictException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException {
        HttpRequestCreator httpRequestCreator;
        if (item == null) {
            throw new InvalidDataException("Trying to upsync a null entity in a mutation.");
        }
        MusicUrl musicUrl = null;
        if (opType == MusicApiClient.OpType.INSERT) {
            T t = item;
            t.validateForUpstreamInsert();
            musicUrl = t.getFeedUrl(this.mContext);
            httpRequestCreator = new PostRequestCreator(AndroidHttpClient.getCompressedEntity(t.serializeAsJson(), this.mResolver));
        } else if (opType == MusicApiClient.OpType.UPDATE) {
            HttpRequestCreator makeUpdateRequestCreator = makeUpdateRequestCreator(item);
            T t2 = item;
            String remoteId = t2.getRemoteId();
            if (item instanceof Track) {
                Track track = (Track) item;
                if (!track.hasLockerId()) {
                    remoteId = track.getNormalizedNautilusId();
                }
            }
            musicUrl = t2.getUrl(this.mContext, remoteId);
            httpRequestCreator = makeUpdateRequestCreator;
        } else if (opType != MusicApiClient.OpType.DELETE) {
            httpRequestCreator = null;
        } else {
            T t3 = item;
            t3.validateForUpstreamDelete();
            musicUrl = t3.getUrl(this.mContext, t3.getRemoteId());
            httpRequestCreator = new DeleteRequestCreator();
        }
        if (musicUrl == null) {
            throw new IllegalStateException("Missing url");
        }
        try {
            InputStream inputStream = createAndExecuteMethod(httpRequestCreator, account, musicUrl.toString()).mInputStream;
            try {
                if (opType == MusicApiClient.OpType.DELETE) {
                    return;
                }
                MusicQueueableSyncEntity musicQueueableSyncEntity = (MusicQueueableSyncEntity) LegacyJsonUtils.parseFromJsonInputStream(item.getClass(), inputStream);
                if (opType == MusicApiClient.OpType.INSERT) {
                    item.setRemoteId(musicQueueableSyncEntity.getRemoteId());
                }
            } finally {
                Closeables.closeQuietly(inputStream);
            }
        } catch (NotModifiedException e) {
            throw new SyncHttpException("Unexpected not-modified status returned on a mutation", e, 304);
        }
    }

    private <T extends MusicQueueableSyncEntity> HttpRequestCreator makeUpdateRequestCreator(T item) throws IOException {
        byte[] serializeAsJson;
        item.validateForUpstreamUpdate();
        if (item instanceof Track) {
            serializeAsJson = Track.filterForRatingsUpdate((Track) Track.class.cast(item)).serializeAsJson();
        } else {
            serializeAsJson = item.serializeAsJson();
        }
        return new PutRequestCreator(AndroidHttpClient.getCompressedEntity(serializeAsJson, this.mResolver));
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public <T extends MusicQueueableSyncEntity> List<BatchMutateResponse.MutateResponse> mutateItems(Account account, List<T> items) throws SyncHttpException, IOException, AuthenticatorException, InvalidDataException, BadRequestException, ForbiddenException, ResourceNotFoundException, ServiceUnavailableException {
        byte[] jsonByteArray;
        if (items.isEmpty()) {
            return new ArrayList();
        }
        T t = items.get(0);
        MusicUrl batchMutationUrl = t.getBatchMutationUrl(this.mContext);
        if (t instanceof SyncablePlaylist) {
            BatchMutatePlaylistRequest batchMutatePlaylistRequest = new BatchMutatePlaylistRequest();
            for (T t2 : items) {
                SyncablePlaylist syncablePlaylist = (SyncablePlaylist) SyncablePlaylist.class.cast(t2);
                BatchMutatePlaylistRequest.MutatePlaylistRequest mutatePlaylistRequest = new BatchMutatePlaylistRequest.MutatePlaylistRequest();
                if (syncablePlaylist.mIsDeleted) {
                    syncablePlaylist.validateForUpstreamDelete();
                    mutatePlaylistRequest.mDeletePlaylistRemoteId = syncablePlaylist.mRemoteId;
                } else if (syncablePlaylist.mRemoteId != null) {
                    syncablePlaylist.validateForUpstreamUpdate();
                    mutatePlaylistRequest.mUpdatePlaylist = syncablePlaylist;
                } else {
                    syncablePlaylist.validateForUpstreamInsert();
                    mutatePlaylistRequest.mCreatePlaylist = syncablePlaylist;
                }
                batchMutatePlaylistRequest.addRequest(mutatePlaylistRequest);
            }
            jsonByteArray = batchMutatePlaylistRequest.serializeAsJson();
        } else if (t instanceof SyncablePlaylistEntry) {
            BatchMutatePlaylistEntryRequest batchMutatePlaylistEntryRequest = new BatchMutatePlaylistEntryRequest();
            for (T t3 : items) {
                SyncablePlaylistEntry syncablePlaylistEntry = (SyncablePlaylistEntry) SyncablePlaylistEntry.class.cast(t3);
                BatchMutatePlaylistEntryRequest.MutatePlaylistEntryRequest mutatePlaylistEntryRequest = new BatchMutatePlaylistEntryRequest.MutatePlaylistEntryRequest();
                if (syncablePlaylistEntry.mIsDeleted) {
                    syncablePlaylistEntry.validateForUpstreamDelete();
                    mutatePlaylistEntryRequest.mDeletePlaylistEntryRemoteId = syncablePlaylistEntry.mRemoteId;
                } else if (syncablePlaylistEntry.mRemoteId != null) {
                    syncablePlaylistEntry.validateForUpstreamUpdate();
                    mutatePlaylistEntryRequest.mUpdatePlaylistEntry = syncablePlaylistEntry;
                } else {
                    syncablePlaylistEntry.validateForUpstreamInsert();
                    mutatePlaylistEntryRequest.mCreatePlaylistEntry = syncablePlaylistEntry;
                }
                batchMutatePlaylistEntryRequest.addRequest(mutatePlaylistEntryRequest);
            }
            if (LOGV) {
                Log.d("MusicApiClient", new String(batchMutatePlaylistEntryRequest.serializeAsJson()));
            }
            jsonByteArray = batchMutatePlaylistEntryRequest.serializeAsJson();
        } else if (t instanceof Track) {
            BatchMutateTrackRequest batchMutateTrackRequest = new BatchMutateTrackRequest();
            for (T t4 : items) {
                Track track = (Track) Track.class.cast(t4);
                BatchMutateTrackRequest.MutateTrackRequest mutateTrackRequest = new BatchMutateTrackRequest.MutateTrackRequest();
                if (track.isInsert()) {
                    track.validateForUpstreamInsert();
                    mutateTrackRequest.mCreateTrack = track;
                } else {
                    track.validateForUpstreamUpdate();
                    mutateTrackRequest.mUpdateTrack = Track.filterForRatingsUpdate(track);
                }
                batchMutateTrackRequest.addRequest(mutateTrackRequest);
            }
            if (LOGV) {
                Log.d("MusicApiClient", new String(batchMutateTrackRequest.serializeAsJson()));
            }
            jsonByteArray = batchMutateTrackRequest.serializeAsJson();
        } else if (t instanceof TrackTombstone) {
            BatchMutateTrackRequest batchMutateTrackRequest2 = new BatchMutateTrackRequest();
            for (T t5 : items) {
                TrackTombstone trackTombstone = (TrackTombstone) TrackTombstone.class.cast(t5);
                BatchMutateTrackRequest.MutateTrackRequest mutateTrackRequest2 = new BatchMutateTrackRequest.MutateTrackRequest();
                trackTombstone.validateForUpstreamDelete();
                mutateTrackRequest2.mDeleteTrackRemoteId = trackTombstone.getRemoteId();
                batchMutateTrackRequest2.addRequest(mutateTrackRequest2);
            }
            Log.d("MusicApiClient", new String(batchMutateTrackRequest2.serializeAsJson()));
            jsonByteArray = batchMutateTrackRequest2.serializeAsJson();
        } else if (t instanceof SyncableRadioStation) {
            RadioEditStationsRequest radioEditStationsRequest = new RadioEditStationsRequest();
            for (T t6 : items) {
                SyncableRadioStation syncableRadioStation = (SyncableRadioStation) SyncableRadioStation.class.cast(t6);
                RadioEditStationsRequest.MutateRadioStationRequest mutateRadioStationRequest = new RadioEditStationsRequest.MutateRadioStationRequest();
                if (syncableRadioStation.mIsDeleted) {
                    syncableRadioStation.validateForUpstreamDelete();
                    mutateRadioStationRequest.mDeleteId = syncableRadioStation.mRemoteId;
                } else if (syncableRadioStation.mRemoteId != null) {
                    syncableRadioStation.validateForUpstreamUpdate();
                    mutateRadioStationRequest.mUpdateRadioStation = syncableRadioStation;
                } else {
                    syncableRadioStation.validateForUpstreamInsert();
                    if (Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_radio_create_or_get", true)) {
                        mutateRadioStationRequest.mCreateOrGetRadioStation = syncableRadioStation;
                    } else {
                        mutateRadioStationRequest.mCreateRadioStation = syncableRadioStation;
                    }
                }
                radioEditStationsRequest.addRequest(mutateRadioStationRequest);
            }
            if (LOGV) {
                Log.d("MusicApiClient", new String(LegacyJsonUtils.toJsonString(radioEditStationsRequest)));
            }
            jsonByteArray = LegacyJsonUtils.toJsonByteArray(radioEditStationsRequest);
        } else if (t instanceof SyncableBlacklistItem) {
            AddBlacklistItemsRequestJson addBlacklistItemsRequestJson = new AddBlacklistItemsRequestJson();
            for (T t7 : items) {
                addBlacklistItemsRequestJson.addBlacklistItem((SyncableBlacklistItem) SyncableBlacklistItem.class.cast(t7));
            }
            if (LOGV) {
                Log.d("MusicApiClient", new String(LegacyJsonUtils.toJsonString(addBlacklistItemsRequestJson)));
            }
            jsonByteArray = LegacyJsonUtils.toJsonByteArray(addBlacklistItemsRequestJson);
        } else if (t instanceof SyncablePodcastSeries) {
            BatchMutatePodcastSeriesRequest batchMutatePodcastSeriesRequest = new BatchMutatePodcastSeriesRequest();
            for (T t8 : items) {
                SyncablePodcastSeries syncablePodcastSeries = (SyncablePodcastSeries) SyncablePodcastSeries.class.cast(t8);
                syncablePodcastSeries.validateForUpstreamUpdate();
                batchMutatePodcastSeriesRequest.addRequest(new BatchMutatePodcastSeriesRequest.MutatePodcastSeriesRequest(syncablePodcastSeries));
            }
            if (LOGV) {
                Log.d("MusicApiClient", new String(LegacyJsonUtils.toJsonString(batchMutatePodcastSeriesRequest)));
            }
            jsonByteArray = LegacyJsonUtils.toJsonByteArray(batchMutatePodcastSeriesRequest);
        } else {
            Log.wtf("MusicApiClient", "Unrecognized item type in a batch mutate.");
            throw new InvalidDataException("Unrecognized item type in a batch mutate.");
        }
        try {
            InputStream inputStream = createAndExecuteMethod(new PostRequestCreator(AndroidHttpClient.getCompressedEntity(jsonByteArray, this.mResolver)), account, batchMutationUrl.toString()).mInputStream;
            try {
                BatchMutateResponse parseFromJsonInputStream = BatchMutateResponse.parseFromJsonInputStream(inputStream);
                if (parseFromJsonInputStream.mMutateResponses == null) {
                    throw new IOException("Received empty data in batch mutate response.");
                }
                if (parseFromJsonInputStream.mMutateResponses.size() != items.size()) {
                    throw new IOException(String.format("Mismatch between number of entries in request and response (%s, %s)", Integer.valueOf(items.size()), Integer.valueOf(parseFromJsonInputStream.mMutateResponses.size())));
                }
                return parseFromJsonInputStream.mMutateResponses;
            } finally {
                Closeables.closeQuietly(inputStream);
            }
        } catch (ConflictException e) {
            throw new SyncHttpException("Unexpected conflict status returned on a batched mutation", e, 409);
        } catch (NotModifiedException e2) {
            throw new SyncHttpException("Unexpected not-modified status returned on a batched mutation", e2, 304);
        }
    }

    public <T extends MusicQueueableSyncEntity> MusicApiClient.GetResult<T> getItems(Account account, int pageSize, String etag, long updatedMin, String continuationToken, T itemInstance, boolean supportsPost, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, InvalidDataException, ResourceNotFoundException, NotModifiedException {
        MusicUrl musicUrl;
        HttpRequestCreator httpRequestCreator;
        InputStream inputStream;
        MusicQueueableSyncEntity.Feed feed;
        String str;
        boolean z = false;
        if (supportsPost && Gservices.getBoolean(this.mContext.getContentResolver(), "music_use_downstream_posts", true)) {
            FeedAsPostRequest feedAsPostRequest = new FeedAsPostRequest();
            if (continuationToken != null) {
                feedAsPostRequest.mStartToken = continuationToken;
            }
            feedAsPostRequest.mMaxResults = pageSize;
            httpRequestCreator = new PostRequestCreator(AndroidHttpClient.getCompressedEntity(feedAsPostRequest.serializeAsJson(), this.mResolver));
            musicUrl = itemInstance.getFeedUrlAsPost(this.mContext);
        } else {
            MusicUrl feedUrl = itemInstance.getFeedUrl(this.mContext);
            GetRequestCreator getRequestCreator = new GetRequestCreator();
            getRequestCreator.mEtag = etag;
            if (continuationToken != null) {
                feedUrl.set("start-token", continuationToken);
            }
            feedUrl.set("max-results", Integer.valueOf(pageSize));
            musicUrl = feedUrl;
            httpRequestCreator = getRequestCreator;
        }
        if (updatedMin != 0) {
            musicUrl.set("updated-min", Long.valueOf(updatedMin));
        }
        List<T> list = null;
        String string = Gservices.getString(this.mContext.getContentResolver(), "music_sync_server_options", null);
        if (!TextUtils.isEmpty(string)) {
            musicUrl.set("server-opts", string);
        }
        if (protocolState.containsKey("is_manual_sync") && ((Boolean) protocolState.get("is_manual_sync")).booleanValue()) {
            z = true;
        }
        if (z) {
            musicUrl.set("refresh", TrackJson.MEDIA_TYPE_TRACK);
        }
        if (!TextUtils.isEmpty((String) protocolState.get("tickle_type"))) {
            musicUrl.set("new-results-expected", "true");
        }
        if (Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_tickle_payload", true)) {
            String str2 = (String) protocolState.get("sync_hint");
            if (!TextUtils.isEmpty(str2)) {
                musicUrl.set("context-token", str2);
            }
        }
        try {
            try {
                MethodExecutionResult createAndExecuteMethod = createAndExecuteMethod(httpRequestCreator, account, musicUrl.toString());
                inputStream = createAndExecuteMethod.mInputStream;
                try {
                    String str3 = createAndExecuteMethod.mEtag;
                    if (inputStream != null) {
                        if (itemInstance instanceof Track) {
                            feed = TrackFeed.parseFromJsonInputStream(inputStream);
                        } else if (itemInstance instanceof SyncablePlaylist) {
                            feed = SyncablePlaylistFeed.parseFromJsonInputStream(inputStream);
                        } else if (itemInstance instanceof SyncablePlaylistEntry) {
                            feed = SyncablePlaylistEntryFeed.parseFromJsonInputStream(inputStream);
                        } else if (itemInstance instanceof SyncableRadioStation) {
                            feed = RadioGetStationsResponse.parseFromJsonInputStream(inputStream);
                        } else if (itemInstance instanceof ConfigEntry) {
                            feed = ConfigEntryFeed.parseFromJsonInputStream(inputStream);
                        } else if (itemInstance instanceof SyncablePodcastSeries) {
                            feed = SyncablePodcastSeriesFeed.parseFromJsonInputStream(inputStream);
                        } else if (itemInstance instanceof SyncablePodcastEpisode) {
                            feed = SyncablePodcastEpisodeFeed.parseFromJsonInputStream(inputStream);
                        } else if (itemInstance instanceof SyncableBlacklistItem) {
                            GetBlacklistItemsResponseJson parseFromJsonInputStream = GetBlacklistItemsResponseJson.parseFromJsonInputStream(inputStream);
                            if (parseFromJsonInputStream.mMinLastModifiedIgnore) {
                                handleBlacklistItemsNewList(parseFromJsonInputStream, account, protocolState);
                                feed = null;
                            } else {
                                feed = parseFromJsonInputStream;
                            }
                        } else {
                            feed = null;
                        }
                        if (feed != null) {
                            if (feed.getItemList() == null) {
                                String valueOf = String.valueOf(itemInstance.getClass().getSimpleName());
                                Log.w("MusicApiClient", valueOf.length() != 0 ? "No content in 'data' field in GET sync response for ".concat(valueOf) : new String("No content in 'data' field in GET sync response for "));
                            } else {
                                list = feed.getItemList();
                            }
                            str = feed.getNextPageToken();
                        } else {
                            str = null;
                        }
                        if (list == null) {
                            list = Collections.EMPTY_LIST;
                        }
                        MusicApiClient.GetResult<T> getResult = new MusicApiClient.GetResult<>(list.iterator(), str, str3);
                        Closeables.closeQuietly(inputStream);
                        return getResult;
                    }
                    throw new IOException("Received an empty entity body in a getEntity request.");
                } catch (InvalidDataException e) {
                    e = e;
                    String valueOf2 = String.valueOf(e.getMessage());
                    throw new IOException(valueOf2.length() != 0 ? "Invalid data on fetch from server: ".concat(valueOf2) : new String("Invalid data on fetch from server: "));
                } catch (ConflictException e2) {
                    throw new SyncHttpException("Conflict detected, but this should not happen for a get.", e2, 409);
                } catch (Throwable th) {
                    th = th;
                    Closeables.closeQuietly(inputStream);
                    throw th;
                }
            } catch (InvalidDataException e3) {
                /* JADX unused: e = e3; */
            } catch (ConflictException e4) {
                /* JADX unused: e = e4; */
            }
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            inputStream = null;
        }
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public MusicApiClient.GetResult<Track> getTracks(Account account, int pageSize, String etag, long updatedMin, String continuationToken, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException, NotModifiedException {
        return getItems(account, pageSize, etag, updatedMin, continuationToken, sTrackInstance, true, protocolState);
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public MusicApiClient.GetResult<SyncablePlaylist> getPlaylists(Account account, int pageSize, String etag, long updatedMin, String continuationToken, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException, NotModifiedException {
        return getItems(account, pageSize, etag, updatedMin, continuationToken, sPlaylistInstance, true, protocolState);
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public MusicApiClient.GetResult<SyncablePlaylistEntry> getPlaylistEntries(Account account, int pageSize, String etag, long updatedMin, String continuationToken, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException, NotModifiedException {
        return getItems(account, pageSize, etag, updatedMin, continuationToken, sPlaylistEntryInstance, true, protocolState);
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public MusicApiClient.GetResult<SyncableRadioStation> getRadioStations(Account account, int pageSize, String etag, long updatedMin, String continuationToken, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException, NotModifiedException {
        return getItems(account, pageSize, etag, updatedMin, continuationToken, sRadioStationInstance, true, protocolState);
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public MusicApiClient.GetResult<SyncableBlacklistItem> getBlacklistItems(Account account, int pageSize, String etag, long updatedMin, String continuationToken, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException, NotModifiedException {
        return getItems(account, pageSize, etag, updatedMin, continuationToken, sBlacklistItemInstance, false, protocolState);
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public MusicApiClient.GetResult<SyncablePodcastSeries> getPodcastSeries(Account account, int pageSize, String etag, long updatedMin, String continuationToken, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException, NotModifiedException {
        return getItems(account, pageSize, etag, updatedMin, continuationToken, sPodcastSeriesInstance, false, protocolState);
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public MusicApiClient.GetResult<SyncablePodcastEpisode> getPodcastEpisodes(Account account, int pageSize, String etag, long updatedMin, String continuationToken, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException, NotModifiedException {
        return getItems(account, pageSize, etag, updatedMin, continuationToken, sPodcastEpisodeInstance, false, protocolState);
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public MusicApiClient.GetResult<ConfigEntry> getConfig(Account account, HashMap<String, Object> protocolState) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, NotModifiedException, ResourceNotFoundException {
        return getItems(account, 0, null, 0L, null, sConfigEntryInstance, false, protocolState);
    }

    private <T extends GenericJson & MusicQueueableSyncEntity> MusicQueueableSyncEntity getItem(Account account, String id, T itemInstance) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException {
        try {
            try {
                try {
                    InputStream inputStream = createAndExecuteMethod(new GetRequestCreator(), account, itemInstance.getUrl(this.mContext, id).toString()).mInputStream;
                    if (inputStream == null) {
                        throw new IOException("Received an empty entity body in a getEntity request.");
                    }
                    MusicQueueableSyncEntity musicQueueableSyncEntity = (MusicQueueableSyncEntity) LegacyJsonUtils.parseFromJsonInputStream(itemInstance.getClass(), inputStream);
                    Closeables.closeQuietly(inputStream);
                    return musicQueueableSyncEntity;
                } catch (InvalidDataException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    throw new IOException(valueOf.length() != 0 ? "Invalid data on fetch from server: ".concat(valueOf) : new String("Invalid data on fetch from server: "));
                } catch (NotModifiedException e2) {
                    throw new SyncHttpException("Not-modified status, but this should not happen for a get.", e2, 304);
                }
            } catch (ConflictException e3) {
                throw new SyncHttpException("Conflict detected, but this should not happen for a get.", e3, 409);
            }
        } catch (Throwable th) {
            Closeables.closeQuietly((java.io.InputStream) null);
            throw th;
        }
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public Track getTrack(Account account, String id) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException {
        return (Track) Track.class.cast(getItem(account, id, sTrackInstance));
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public SyncablePlaylist getPlaylist(Account account, String id) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException {
        return (SyncablePlaylist) SyncablePlaylist.class.cast(getItem(account, id, sPlaylistInstance));
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public SyncablePlaylistEntry getPlaylistEntry(Account account, String id) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ResourceNotFoundException {
        return (SyncablePlaylistEntry) SyncablePlaylistEntry.class.cast(getItem(account, id, sPlaylistEntryInstance));
    }

    @Override // com.google.android.music.sync.api.MusicApiClient
    public RecordUserActivityResponseJson sendActivityEvents(Account account, List<ActivityEventJson> activityEvents) throws SyncHttpException, IOException, AuthenticatorException, BadRequestException, ForbiddenException, ServiceUnavailableException, ConflictException, ResourceNotFoundException, NotModifiedException {
        if (activityEvents == null || activityEvents.size() == 0) {
            Log.w("MusicApiClient", "Activity events list is null or empty. Skip reporting.");
            return null;
        }
        MusicUrl forRecordUserActivity = MusicUrl.forRecordUserActivity(this.mContext);
        RecordUserActivityRequestJson recordUserActivityRequestJson = new RecordUserActivityRequestJson();
        for (ActivityEventJson activityEventJson : activityEvents) {
            recordUserActivityRequestJson.mEvents.add(activityEventJson);
        }
        InputStream inputStream = createAndExecuteMethod(new PostRequestCreator(AndroidHttpClient.getCompressedEntity(LegacyJsonUtils.toJsonByteArray(recordUserActivityRequestJson), this.mResolver)), account, forRecordUserActivity.toString()).mInputStream;
        try {
            return (RecordUserActivityResponseJson) LegacyJsonUtils.parseFromJsonInputStream(RecordUserActivityResponseJson.class, inputStream);
        } finally {
            Closeables.closeQuietly(inputStream);
        }
    }

    private void handleBlacklistItemsNewList(GetBlacklistItemsResponseJson feed, Account account, HashMap<String, Object> protocolState) {
        List<SyncableBlacklistItem> itemList = feed.getItemList();
        ArrayList arrayList = new ArrayList();
        for (SyncableBlacklistItem syncableBlacklistItem : itemList) {
            BlacklistItem blacklistItem = new BlacklistItem();
            blacklistItem.reset();
            syncableBlacklistItem.formatAsBlacklistItem(blacklistItem);
            blacklistItem.setSourceAccount(Store.computeAccountHash(account));
            blacklistItem.setNeedsSync(false);
            if (LOGV) {
                String str = syncableBlacklistItem.mRemoteId;
                long j = syncableBlacklistItem.mDismissalTimestampMillsec;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
                sb.append("Inserting blacklist item ");
                sb.append(str);
                sb.append(" at timestamp ");
                sb.append(j);
                Log.v("MusicApiClient", sb.toString());
            }
            arrayList.add(blacklistItem);
        }
        long replaceStaleItems = BlacklistItem.replaceStaleItems(account, Store.getInstance(this.mContext), arrayList);
        if (((Long) Long.class.cast(protocolState.get("merger_blacklist_item_version"))).longValue() < replaceStaleItems) {
            protocolState.put("merger_blacklist_item_version", Long.valueOf(replaceStaleItems));
        }
    }
}

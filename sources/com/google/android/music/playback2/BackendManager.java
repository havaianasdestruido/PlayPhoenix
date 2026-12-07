package com.google.android.music.playback2;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.art.ArtType;
import com.google.android.music.cloudclient.ActivityEventContextJson;
import com.google.android.music.cloudclient.ActivityEventResultJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.PodcastEpisode;
import com.google.android.music.cloudclient.RemoteTrackId;
import com.google.android.music.document.Document;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.download.cache.OutOfSpaceException;
import com.google.android.music.download.stream2.StreamingClient;
import com.google.android.music.download.stream2.StreamingContent;
import com.google.android.music.log.Log;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ActivityEventsUtils;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.PlayQueue;
import com.google.android.music.store.Store;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.DistilledContextTokenProvider;
import com.google.android.music.utils.SystemUtils;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class BackendManager {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final Context mContext;
    private final MusicPreferences mMusicPreferences;
    private final PlayQueue mPlayQueue;
    private final Store mStore;
    private final StreamingClient mStreamingClient;
    private final WoodstockManager mWoodstockManager;

    public void preDownloadArt(int queuePosition) {
        int i;
        PlayQueueItem playQueueItem = this.mPlayQueue.getPlayQueueItem(queuePosition);
        if (playQueueItem != null) {
            if (Build.VERSION.SDK_INT < 19 || SystemUtils.isLowMemory(this.mContext)) {
                i = 256;
            } else {
                i = 1024;
            }
            Document document = new Document();
            document.setType(Document.Type.TRACK);
            document.setId(playQueueItem.getId().getId());
            Factory.getArtResolver(this.mContext).getArt(Factory.getArtDescriptorFactory().createArtDescriptor(ArtType.NOTIFICATION, i, 1.0f, document), null);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class Content {
        public abstract ContentIdentifier contentId();

        public abstract boolean isContentProtected();

        public abstract int localCopyType();

        public abstract boolean shouldStream();

        public abstract int status();

        public abstract String url();

        public static Content create(ContentIdentifier contentId, String url, boolean shouldStream, int localCopyType, boolean isContentProtected, int status) {
            return new AutoValue_BackendManager_Content(contentId, url, shouldStream, localCopyType, isContentProtected, status);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class CachedContent {
        public abstract boolean isContentProtected();

        public abstract boolean shouldStream();

        public abstract String url();

        static CachedContent create(boolean shouldStream, boolean isContentProtected, String url) {
            return new AutoValue_BackendManager_CachedContent(shouldStream, isContentProtected, url);
        }
    }

    public BackendManager(Context context, MusicPreferences musicPreferences, PlayQueue playQueue, Store store, StreamingClient streamingClient, WoodstockManager woodstockManager) {
        this.mContext = context;
        this.mMusicPreferences = musicPreferences;
        this.mPlayQueue = playQueue;
        this.mStore = store;
        this.mStreamingClient = streamingClient;
        this.mWoodstockManager = woodstockManager;
    }

    public long getPodcastPlayPositionMillis(ContentIdentifier songId) {
        if (!songId.isPodcastDomain()) {
            Log.w("BackendManager", "Tried to get playposition for a non-podcast.");
        }
        PodcastEpisode episodeByMusicId = this.mStore.getEpisodeByMusicId(Long.valueOf(songId.getId()));
        long j = 0;
        if (episodeByMusicId == null) {
            if (LOGV) {
                long id = songId.getId();
                StringBuilder sb = new StringBuilder(56);
                sb.append("Podcast episode cannot be found. id=");
                sb.append(id);
                Log.w("BackendManager", sb.toString());
            }
            return 0L;
        }
        long j2 = episodeByMusicId.mLastPlayedPositionMillis;
        if (ConfigUtils.getPodcastEpisodeRestartGap() + j2 <= episodeByMusicId.mDurationMillis) {
            j = j2;
        } else if (LOGV) {
            long j3 = episodeByMusicId.mDurationMillis;
            StringBuilder sb2 = new StringBuilder(106);
            sb2.append("Resetting position, episode was fully played. position=");
            sb2.append(j2);
            sb2.append(", duration=");
            sb2.append(j3);
            Log.w("BackendManager", sb2.toString());
        }
        if (LOGV) {
            Log.d("BackendManager", String.format("Retrieving playposition of: %d for metajam ID: %s", Long.valueOf(j), episodeByMusicId.mEpisodeId));
        }
        return j;
    }

    public PlayQueueItem setCurrentPositionAndGetItem(int position) {
        PlayQueueItem playQueueItem = this.mPlayQueue.getPlayQueueItem(position);
        if (playQueueItem == null) {
            StringBuilder sb = new StringBuilder(53);
            sb.append("Failed to get play queue item at position ");
            sb.append(position);
            Log.w("BackendManager", sb.toString());
            return null;
        }
        this.mPlayQueue.setCurrentPosition(position);
        return playQueueItem;
    }

    public PlayQueueItem getPlayQueueItem(int position) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(40);
            sb.append("getPlayQueueItem at position ");
            sb.append(position);
            Log.d("BackendManager", sb.toString());
        }
        return this.mPlayQueue.getPlayQueueItem(position);
    }

    public int getPlayQueueLength() {
        return this.mPlayQueue.getQueueLength();
    }

    public Content resolveContent(PlayQueueItem item, boolean isRemoteCopyPrefered) {
        int i;
        ContentIdentifier contentIdentifier = null;
        String str;
        boolean z;
        boolean z2;
        if (LOGV) {
            String valueOf = String.valueOf(item);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
            sb.append("resolveContent for ");
            sb.append(valueOf);
            Log.d("BackendManager", sb.toString());
        }
        ContentIdentifier id = item.getId();
        try {
            Store store = Store.getInstance(this.mContext);
            if (isRemoteCopyPrefered) {
                i = 1;
            } else {
                i = 0;
            }
            try {
                MusicFile summaryMusicFile = MusicFile.getSummaryMusicFile(this.mStore, store.getPreferredMusicId(id, i).getId());
                ContentIdentifier contentIdentifier2 = new ContentIdentifier(summaryMusicFile.getLocalId(), ContentIdentifier.Domain.fromDBValue(summaryMusicFile.getDomain().getDBValue()));
                int localCopyType = summaryMusicFile.getLocalCopyType();
                if (contentIdentifier2.isCacheable()) {
                    if (localCopyType == 0) {
                        str = null;
                        z = true;
                        z2 = false;
                    } else if (localCopyType == 100 || localCopyType == 200) {
                        CachedContent resolveCachedContent = resolveCachedContent(CacheUtils.resolveMusicPath(this.mContext, summaryMusicFile), summaryMusicFile);
                        if (resolveCachedContent != null) {
                            boolean shouldStream = resolveCachedContent.shouldStream();
                            boolean isContentProtected = resolveCachedContent.isContentProtected();
                            str = resolveCachedContent.url();
                            z = shouldStream;
                            z2 = isContentProtected;
                        } else {
                            return contentWithError(contentIdentifier2, 16);
                        }
                    } else if (localCopyType == 300) {
                        long localId = summaryMusicFile.getLocalId();
                        StringBuilder sb2 = new StringBuilder(81);
                        sb2.append("Event logging MUSIC_START_PLAYBACK_REQUESTED: ");
                        sb2.append(localId);
                        sb2.append(" local playback");
                        Log.d("BackendManager", sb2.toString());
                        String valueOf2 = String.valueOf(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI);
                        String sourceId = summaryMusicFile.getSourceId();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 1 + String.valueOf(sourceId).length());
                        sb3.append(valueOf2);
                        sb3.append("/");
                        sb3.append(sourceId);
                        str = sb3.toString();
                        z = false;
                        z2 = false;
                    } else {
                        str = null;
                        z = false;
                        z2 = false;
                    }
                } else {
                    str = null;
                    z = true;
                    z2 = false;
                }
                return Content.create(contentIdentifier2, str, z, localCopyType, z2, 0);
            } catch (DataNotFoundException e) {
                String valueOf3 = String.valueOf(e);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 22);
                sb4.append("DataNotFoundException ");
                sb4.append(valueOf3);
                Log.w("BackendManager", sb4.toString());
                return contentWithError(contentIdentifier, 1);
            }
        } catch (FileNotFoundException e2) {
            Log.e("BackendManager", "Failed to dedupe the track", e2);
            return contentWithError(id, 1);
        }
    }

    private Content contentWithError(ContentIdentifier id, int status) {
        return Content.create(id, null, false, 0, false, status);
    }

    CachedContent resolveCachedContent(File location, MusicFile file) {
        if (location == null || !location.exists()) {
            return CachedContent.create(true, false, null);
        }
        String absolutePath = location.getAbsolutePath();
        boolean isLocalCopyCp = this.mStore.getMusicFileDatabaseRepository().isLocalCopyCp(file.getLocalId());
        if (isLocalCopyCp) {
            if (!file.isNautilus()) {
                long localId = file.getLocalId();
                int trackType = file.getTrackType();
                StringBuilder sb = new StringBuilder(77);
                sb.append("CP file is no longer nautilus: ");
                sb.append(localId);
                sb.append(" track type is ");
                sb.append(trackType);
                Log.i("BackendManager", sb.toString());
            } else if (file.getDomain() != ContentIdentifier.Domain.WOODSTOCK && this.mMusicPreferences.isNautilusStatusStale()) {
                return null;
            }
        }
        return CachedContent.create(isLocalCopyCp, isLocalCopyCp, absolutePath);
    }

    public boolean isLocallyPlayable(PlayQueueItem item, boolean isRemoteCopyPrefered) {
        int i;
        if (item == null) {
            return false;
        }
        ContentIdentifier id = item.getId();
        try {
            Store store = Store.getInstance(this.mContext);
            if (isRemoteCopyPrefered) {
                i = 1;
            } else {
                i = 0;
            }
            try {
                MusicFile summaryMusicFile = MusicFile.getSummaryMusicFile(this.mStore, store.getPreferredMusicId(id, i).getId());
                ContentIdentifier contentIdentifier = new ContentIdentifier(summaryMusicFile.getLocalId(), ContentIdentifier.Domain.fromDBValue(summaryMusicFile.getDomain().getDBValue()));
                int localCopyType = summaryMusicFile.getLocalCopyType();
                if (contentIdentifier.isCacheable()) {
                    return (localCopyType == 100 || localCopyType == 200) ? resolveCachedContent(CacheUtils.resolveMusicPath(this.mContext, summaryMusicFile), summaryMusicFile) != null : localCopyType == 300;
                }
                return false;
            } catch (DataNotFoundException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                sb.append("DataNotFoundException ");
                sb.append(valueOf);
                Log.w("BackendManager", sb.toString());
                return false;
            }
        } catch (FileNotFoundException e2) {
            Log.e("BackendManager", "Failed to dedupe the track", e2);
            return false;
        }
    }

    public StreamingContent streamTrack(int queuePosition, PlayQueueItem item, boolean isCurrent, long seekPosInMillis, boolean isWoodstockMode, boolean isPodcastMode, boolean fromUserAction) throws OutOfSpaceException {
        StreamingContent streamNextTrack;
        String valueOf = String.valueOf(item);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
        sb.append("streamTrack is current: ");
        sb.append(isCurrent);
        sb.append(" for item: ");
        sb.append(valueOf);
        Log.d("BackendManager", sb.toString());
        if (!isCurrent) {
            streamNextTrack = this.mStreamingClient.streamNextTrack(item, true);
        } else {
            streamNextTrack = this.mStreamingClient.streamCurrentTrack(item, seekPosInMillis, fromUserAction);
        }
        if (LOGV) {
            Log.d("BackendManager", String.format("Streaming url %s at playposition %d", streamNextTrack.getUrl(), Long.valueOf(seekPosInMillis)));
        }
        prefetchTracks(queuePosition, isWoodstockMode, isPodcastMode);
        Log.d("BackendManager", "WaitForContentType would be invoked here for StreamTrack");
        return streamNextTrack;
    }

    public void prefetchTracks(int startQueuePosition, boolean isWoodstockMode, boolean isPodcastMode) {
        ArrayList arrayList = new ArrayList();
        int prefetchCount = getPrefetchCount(this.mContext, isWoodstockMode, isPodcastMode);
        int queueLength = this.mPlayQueue.getQueueLength();
        for (int i = 1; i <= prefetchCount; i++) {
            int i2 = startQueuePosition + i;
            if (i2 < queueLength) {
                PlayQueueItem playQueueItem = this.mPlayQueue.getPlayQueueItem(i2);
                if (playQueueItem != null) {
                    arrayList.add(playQueueItem);
                }
            }
        }
        try {
            if (!arrayList.isEmpty()) {
                this.mStreamingClient.prefetchTracks(arrayList);
            }
        } catch (OutOfSpaceException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb.append("OutOfSpaceException ");
            sb.append(valueOf);
            Log.d("BackendManager", sb.toString());
        }
    }

    public int getPrefetchCount(Context context, boolean isWoodstockMode, boolean isCurrentTrackPodcast) {
        if (isWoodstockMode) {
            this.mWoodstockManager.acquireLock("getPrefetchCount");
            try {
                int numberOfPrefetchesAllowed = this.mWoodstockManager.getNumberOfPrefetchesAllowed();
                if (LOGV) {
                    StringBuilder sb = new StringBuilder(43);
                    sb.append("getPrefetchCount: prefetchCount=");
                    sb.append(numberOfPrefetchesAllowed);
                    Log.d("BackendManager", sb.toString());
                }
                return numberOfPrefetchesAllowed;
            } finally {
                this.mWoodstockManager.releaseLock("getPrefetchCount");
            }
        } else if (isCurrentTrackPodcast) {
            return Gservices.getInt(context.getApplicationContext().getContentResolver(), "music_podcast_episode_prefetch_count", 0);
        } else {
            return Gservices.getInt(context.getApplicationContext().getContentResolver(), "music_playlist_prefetch_count", 5);
        }
    }

    public void reportRating(long musicId, int rating, ContainerDescriptor containerDescriptor) {
        RemoteTrackId remoteTrackId;
        boolean z = false;
        if (LOGV) {
            Log.d("BackendManager", String.format("reportRating: musicId=%s rating=%s", Long.valueOf(musicId), Integer.valueOf(rating)));
        }
        if (this.mMusicPreferences.isMusicServiceUser()) {
            MusicCloud musicCloud = Factory.getMusicCloud(this.mContext);
            ActivityEventContextJson activityEventContextJson = null;
            try {
                remoteTrackId = this.mStore.getServerTrackId(musicId);
            } catch (FileNotFoundException e) {
                Log.e("BackendManager", "reportRating: failed to load server track id", e);
                remoteTrackId = null;
            }
            if (remoteTrackId != null) {
                if (containerDescriptor != null && containerDescriptor.getType().isRadio()) {
                    if (containerDescriptor.getType() == ContainerDescriptor.Type.LUCKY_RADIO) {
                        activityEventContextJson = ActivityEventContextJson.createIFLRadioContext();
                    } else {
                        try {
                            activityEventContextJson = ActivityEventContextJson.createRadioContext(this.mStore.getRadioRemoteId(containerDescriptor.getLocalId()));
                        } catch (IOException e2) {
                            String valueOf = String.valueOf(containerDescriptor);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                            sb.append("Failed to find remote radio id for descriptor: ");
                            sb.append(valueOf);
                            Log.e("BackendManager", sb.toString());
                        }
                    }
                }
                if (activityEventContextJson != null) {
                    try {
                        if (ActivityEventResultJson.OK.equals(musicCloud.recordRealTimeRatingEvent(remoteTrackId, rating, activityEventContextJson).mEventResults.get(0).mCode)) {
                            z = true;
                        }
                    } catch (IOException | InterruptedException e3) {
                        String valueOf2 = String.valueOf(e3.getMessage());
                        Log.w("BackendManager", valueOf2.length() != 0 ? "Failed to send rating: ".concat(valueOf2) : new String("Failed to send rating: "));
                    }
                }
            }
            if (!z) {
                ActivityEventsUtils.storeRatingActivityEvent(this.mContext, musicId, rating, containerDescriptor, new DistilledContextTokenProvider(this.mContext).getDistilledContext());
            }
        }
    }

    public void updatePlayPosition(long posMillis, long playableId, ContainerDescriptor containerDescriptor, boolean localOnly) {
        Preconditions.checkNotNull(containerDescriptor);
        this.mStore.updatePlayPosition(Long.valueOf(playableId), posMillis);
        Uri containerUpdateUri = containerDescriptor.getContainerUpdateUri();
        if (containerUpdateUri != null) {
            this.mContext.getContentResolver().notifyChange(containerUpdateUri, (ContentObserver) null, true);
        }
        if (!localOnly) {
            try {
                String remoteId = this.mStore.getServerTrackId(playableId).getRemoteId();
                if (remoteId == null) {
                    Log.e("BackendManager", String.format("Unable to send playposition %d, no server id.", Long.valueOf(posMillis)));
                    return;
                }
                ActivityEventsUtils.sendRealTimePlayPositionEvent(this.mContext, remoteId, posMillis, containerDescriptor, new DistilledContextTokenProvider(this.mContext).getDistilledContext());
                Log.d("BackendManager", String.format("Finished updating play position %d for %s", Long.valueOf(posMillis), remoteId));
                return;
            } catch (FileNotFoundException e) {
                Log.e("BackendManager", String.format("Unable to send playposition %d, FileNotFound", Long.valueOf(posMillis)), e);
                return;
            }
        }
        try {
            String remoteId2 = this.mStore.getServerTrackId(playableId).getRemoteId();
            if (remoteId2 != null) {
                ActivityEventsUtils.removeStoredRealTimeEvents(this.mContext, remoteId2);
            }
        } catch (FileNotFoundException e2) {
            Log.w("BackendManager", "Cannot find by playable ID.");
        }
    }

    public void storeSkipEvent(ContainerDescriptor descriptor, ContentIdentifier identifier) {
        long id = identifier == null ? -1L : identifier.getId();
        if (this.mMusicPreferences.isMusicServiceUser() && id != -1 && descriptor != null) {
            ActivityEventsUtils.storeSkipActivityEvent(this.mContext, id, null, descriptor, new DistilledContextTokenProvider(this.mContext).getDistilledContext());
        }
    }
}

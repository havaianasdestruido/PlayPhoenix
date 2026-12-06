package com.google.android.music.playback2;

import android.content.Context;
import com.google.android.music.Feature;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ActivityEventsUtils;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.sync.google.ActivityEventsSyncManager;
import com.google.android.music.utils.DistilledContextTokenProvider;
import java.io.PrintWriter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes2.dex */
public class Offloader {
    private final ActivityEventsSyncManager mActivityEventsSyncManager;
    private final BackendManager mBackendManager;
    private final Context mContext;
    private final ExecutorService mExecutorService;
    private final MusicPreferences mMusicPreferences;

    public Offloader(ActivityEventsSyncManager activityEventsSyncManager, Context context, MusicPreferences musicPreferences, BackendManager backendManager, ExecutorService executorService) {
        this.mActivityEventsSyncManager = activityEventsSyncManager;
        this.mContext = context;
        this.mMusicPreferences = musicPreferences;
        this.mBackendManager = backendManager;
        this.mExecutorService = executorService;
    }

    public void markSongPlayed(final ContentIdentifier songId, final long duration, final long position, final ContainerDescriptor containerDescriptor, final boolean isWoodstockTrack, final boolean isExplicitTrackStart, final int terminationReason) {
        this.mExecutorService.execute(new Runnable() { // from class: com.google.android.music.playback2.Offloader.1
            @Override // java.lang.Runnable
            public void run() {
                String markSongPlayed = ActivityEventsUtils.markSongPlayed(Offloader.this.mContext, songId, duration, position, isWoodstockTrack, containerDescriptor, new DistilledContextTokenProvider(Offloader.this.mContext).getDistilledContext(), isExplicitTrackStart, terminationReason);
                if (Feature.get().isRealTimePlayEventReportingEnabled(Offloader.this.mContext) && markSongPlayed != null) {
                    Offloader.this.mActivityEventsSyncManager.queueSyncForEvent(markSongPlayed);
                }
            }
        });
    }

    public void updatePlayPosition(final long posMillis, final long audioId, final ContainerDescriptor containerDescriptor, final boolean localOnly) {
        try {
            this.mExecutorService.execute(new Runnable() { // from class: com.google.android.music.playback2.Offloader.2
                @Override // java.lang.Runnable
                public void run() {
                    Offloader.this.mBackendManager.updatePlayPosition(posMillis, audioId, containerDescriptor, localOnly);
                }
            });
        } catch (RejectedExecutionException e) {
            Log.d("Offloader", "Unable to perform play position update because executor is stopped.  Ignoring this update.");
        }
    }

    public void storeSkipEvent(final ContainerDescriptor descriptor, final ContentIdentifier identifier) {
        this.mExecutorService.execute(new Runnable() { // from class: com.google.android.music.playback2.Offloader.3
            @Override // java.lang.Runnable
            public void run() {
                Offloader.this.mBackendManager.storeSkipEvent(descriptor, identifier);
            }
        });
    }

    public void reportRating(final long musicId, final int rating, final ContainerDescriptor containerDescriptor) {
        this.mExecutorService.execute(new Runnable() { // from class: com.google.android.music.playback2.Offloader.5
            @Override // java.lang.Runnable
            public void run() {
                Offloader.this.mBackendManager.reportRating(musicId, rating, containerDescriptor);
            }
        });
    }

    public void destroy() {
        this.mExecutorService.shutdown();
    }

    public void dump(PrintWriter writer) {
        writer.println("Offloader:");
        writer.println(this.mExecutorService.toString());
    }

    public void preDownloadArt(final int queuePosition) {
        this.mExecutorService.execute(new Runnable() { // from class: com.google.android.music.playback2.Offloader.6
            @Override // java.lang.Runnable
            public void run() {
                Offloader.this.mBackendManager.preDownloadArt(queuePosition);
            }
        });
    }
}

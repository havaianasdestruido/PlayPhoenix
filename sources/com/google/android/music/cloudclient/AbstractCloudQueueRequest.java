package com.google.android.music.cloudclient;

import android.accounts.Account;
import android.content.Context;
import android.util.Log;
import com.google.android.music.mix.SoundAdsManager;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.QueueUtils;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DebugUtils;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class AbstractCloudQueueRequest<R1, R2> {
    protected static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CLOUD_CLIENT);
    private static final List<Integer> PODCAST_CONTAINER_TYPES = Lists.newArrayList(20, 21, 22);
    protected final Context mContext;
    protected final CloudQueueNetworkClient mNetworkClient;
    protected final Store mStore;

    public abstract R1 get();

    public abstract void onSuccess(R2 response);

    public AbstractCloudQueueRequest(Context context) {
        this.mContext = context;
        this.mStore = Store.getInstance(context);
        this.mNetworkClient = CloudQueueNetworkClient.getInstance(context);
    }

    public void onFailure(Throwable throwable) {
        Log.e("CloudQueueRequest", throwable.getMessage(), throwable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getSourceAccount() {
        Object obj = new Object();
        try {
            Account streamingAccount = MusicPreferences.getMusicPreferences(this.mContext, obj).getStreamingAccount();
            if (streamingAccount == null) {
                return 0;
            }
            return Store.computeAccountHash(streamingAccount);
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getCurrentPlayMode(DatabaseWrapper db) {
        List<CloudQueueContainerJson> cloudQueueContainers = this.mStore.getCloudQueueContainers(db, 0L, 1L);
        if (cloudQueueContainers != null && !cloudQueueContainers.isEmpty()) {
            int i = cloudQueueContainers.iterator().next().mType;
            if (i == 14) {
                return 4;
            }
            if (PODCAST_CONTAINER_TYPES.contains(Integer.valueOf(i))) {
                return 1;
            }
        }
        int cloudQueueRepeatMode = this.mStore.getCloudQueueRepeatMode(db);
        if (cloudQueueRepeatMode == 0) {
            return 1;
        }
        if (cloudQueueRepeatMode == 1) {
            return 2;
        }
        if (cloudQueueRepeatMode == 2) {
            return 3;
        }
        Log.w("CloudQueueRequest", "Couldn't deduce current play mode.");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getCurrentPlayingContainerKey(DatabaseWrapper db) {
        List<CloudQueueContainerJson> cloudQueueContainers = this.mStore.getCloudQueueContainers(db, 0L, 1L);
        if (cloudQueueContainers != null && !cloudQueueContainers.isEmpty()) {
            return cloudQueueContainers.iterator().next().mKey;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updatePlayModeState(DatabaseWrapper db, CloudQueuePlaySettingsJson playSettings) {
        int i = 0;
        this.mStore.setCloudQueueShuffleMode(db, playSettings.mShuffled ? 1 : 0);
        if (playSettings.mMode != 1) {
            if (playSettings.mMode == 2) {
                i = 1;
            } else if (playSettings.mMode == 3) {
                i = 2;
            } else if (playSettings.mMode != 4) {
                Log.e("CloudQueueRequest", "Cloud Queue Server is reporting an unknown play mode, so not overriding local play mode.");
                return;
            }
        }
        this.mStore.setCloudQueueRepeatMode(db, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getContentFilter() {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(this.mContext, obj).getContentFilter();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setContentFilter(int contentFilter) {
        if (contentFilter < 1 || contentFilter > 2) {
            StringBuilder sb = new StringBuilder(54);
            sb.append("Cannot set content filter to unknown value ");
            sb.append(contentFilter);
            Log.w("CloudQueueRequest", sb.toString());
            return;
        }
        Object obj = new Object();
        try {
            MusicPreferences.getMusicPreferences(this.mContext, obj).setContentFilter(contentFilter);
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateSoundAdList(List<TrackJson> tracks) {
        ArrayList arrayList = new ArrayList();
        for (TrackJson trackJson : tracks) {
            if (trackJson.mAudioAd) {
                arrayList.add(trackJson.mNautilusId);
            }
        }
        if (!arrayList.isEmpty()) {
            SoundAdsManager.initialize(this.mContext);
            SoundAdsManager.getInstance().addSoundAds(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void getQueueAfterServiceError() {
        GetCloudQueueResponseJson queueSynchronously = this.mNetworkClient.getQueueSynchronously();
        if (queueSynchronously != null) {
            new GetQueueRequest(this.mContext).onSuccess(queueSynchronously);
            QueueUtils.notifyChange(this.mContext);
        }
    }
}

package com.google.android.music.cloudclient;

import android.content.Context;
import android.util.Log;
import com.google.android.music.store.CloudQueuePlayQueue;
import com.google.android.music.store.DatabaseWrapper;
import java.io.IOException;

/* loaded from: classes.dex */
public class SetPlaySettingsRequest extends AbstractCloudQueueRequest<UpdateCloudQueueRequestJson, UpdateCloudQueueResponseJson> {
    public SetPlaySettingsRequest(Context context) {
        super(context);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public UpdateCloudQueueRequestJson get() {
        UpdateCloudQueueRequestJson updateCloudQueueRequestJson = new UpdateCloudQueueRequestJson();
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            long currentQueueVersion = CloudQueuePlayQueue.getInstance(this.mContext, this.mStore).getCurrentQueueVersion(beginRead);
            updateCloudQueueRequestJson.mSenderVersion = Long.valueOf(currentQueueVersion);
            updateCloudQueueRequestJson.mSettings = new CloudQueuePlaySettingsJson();
            updateCloudQueueRequestJson.mSettings.mShuffled = this.mStore.isCloudQueueInShuffleMode(beginRead);
            updateCloudQueueRequestJson.mSettings.mMode = getCurrentPlayMode(beginRead);
            if (updateCloudQueueRequestJson.mSettings.mMode == 4) {
                updateCloudQueueRequestJson.mSettings.mRadioContainerKey = getCurrentPlayingContainerKey(beginRead);
            }
            updateCloudQueueRequestJson.mSettings.mVersion = Long.valueOf(currentQueueVersion);
            updateCloudQueueRequestJson.mSettings.mContentFilter = getContentFilter();
            return updateCloudQueueRequestJson;
        } finally {
            this.mStore.endRead(beginRead);
        }
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public void onSuccess(UpdateCloudQueueResponseJson response) {
        if (LOGV) {
            String valueOf = String.valueOf(response.mVersion);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
            sb.append("Update cloud queue returned version: ");
            sb.append(valueOf);
            Log.d("CloudQueueRequest", sb.toString());
        }
        CloudQueuePlayQueue.getInstance(this.mContext, this.mStore).setLatestQueueVersion(response.mVersion.longValue());
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public void onFailure(Throwable throwable) {
        if (throwable instanceof IOException) {
            Log.w("CloudQueueRequest", "Unable to set repeat or shuffle mode in cloud queue, so getting the entire queue.");
            getQueueAfterServiceError();
            return;
        }
        Log.e("CloudQueueRequest", throwable.getMessage(), throwable);
    }
}

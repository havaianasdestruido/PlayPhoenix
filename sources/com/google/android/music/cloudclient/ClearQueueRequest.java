package com.google.android.music.cloudclient;

import android.content.Context;
import android.util.Log;
import com.google.android.music.store.CloudQueuePlayQueue;

/* loaded from: classes.dex */
public class ClearQueueRequest extends AbstractCloudQueueRequest<SetCloudQueueRequestJson, SetCloudQueueResponseJson> {
    public ClearQueueRequest(Context context) {
        super(context);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public SetCloudQueueRequestJson get() {
        SetCloudQueueRequestJson setCloudQueueRequestJson = new SetCloudQueueRequestJson();
        CloudQueueFlatQueueJson cloudQueueFlatQueueJson = new CloudQueueFlatQueueJson();
        setCloudQueueRequestJson.mQueue = cloudQueueFlatQueueJson;
        cloudQueueFlatQueueJson.mVersion = Long.valueOf(CloudQueuePlayQueue.getInstance(this.mContext, this.mStore).getCurrentQueueVersion());
        return setCloudQueueRequestJson;
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public void onSuccess(SetCloudQueueResponseJson response) {
        if (LOGV) {
            String valueOf = String.valueOf(response.mVersion);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
            sb.append("Clear cloud queue returned new version: ");
            sb.append(valueOf);
            Log.d("CloudQueueRequest", sb.toString());
        }
        CloudQueuePlayQueue.getInstance(this.mContext, this.mStore).setLatestQueueVersion(response.mVersion.longValue());
    }
}

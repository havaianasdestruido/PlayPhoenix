package com.google.android.music.cloudclient;

import android.content.Context;
import android.util.Log;
import com.google.android.music.store.CloudQueuePlayQueue;
import com.google.common.base.Optional;
import com.google.common.collect.Lists;
import java.io.IOException;

/* loaded from: classes.dex */
public class DeleteItemRequest extends AbstractCloudQueueRequest<UpdateCloudQueueRequestJson, UpdateCloudQueueResponseJson> {
    private final Optional<Runnable> mCallback;
    private final String mItemId;

    public DeleteItemRequest(Context context, String itemId, Optional<Runnable> callback) {
        super(context);
        this.mItemId = itemId;
        this.mCallback = callback;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public UpdateCloudQueueRequestJson get() {
        UpdateCloudQueueRequestJson updateCloudQueueRequestJson = new UpdateCloudQueueRequestJson();
        updateCloudQueueRequestJson.mSenderVersion = Long.valueOf(CloudQueuePlayQueue.getInstance(this.mContext, this.mStore).getCurrentQueueVersion());
        updateCloudQueueRequestJson.mItemIdsToDelete = Lists.newArrayList(this.mItemId);
        return updateCloudQueueRequestJson;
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
        if (this.mCallback.isPresent()) {
            this.mCallback.get().run();
        }
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public void onFailure(Throwable throwable) {
        if (throwable instanceof IOException) {
            Log.w("CloudQueueRequest", "Unable to delete item from cloud queue, so getting the entire queue.");
            getQueueAfterServiceError();
            return;
        }
        Log.e("CloudQueueRequest", throwable.getMessage(), throwable);
    }
}

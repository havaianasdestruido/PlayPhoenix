package com.google.android.music.cloudclient;

import android.content.Context;
import android.util.Log;
import com.google.android.music.store.CloudQueuePlayQueue;
import com.google.android.music.store.DatabaseWrapper;
import com.google.common.base.Optional;
import com.google.common.collect.Lists;

/* loaded from: classes.dex */
public class GetQueueRequest extends AbstractCloudQueueRequest<Void, GetCloudQueueResponseJson> {
    public GetQueueRequest(Context context) {
        super(context);
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public Void get() {
        return null;
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public void onSuccess(GetCloudQueueResponseJson response) {
        if (LOGV) {
            String valueOf = String.valueOf(response.mQueue);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
            sb.append("Get Cloud Queue returned queue: ");
            sb.append(valueOf);
            Log.d("CloudQueueRequest", sb.toString());
        }
        if (response.mQueue == null) {
            Log.e("CloudQueueRequest", "Cannot update local copy of cloud queue, since GetCloudQueueResponse returned a null queue.");
        } else if (response.mQueue.mVersion == null) {
            Log.e("CloudQueueRequest", "Cannot update local copy of cloud queue, since GetCloudQueueResponse returned a null queue version.");
        } else if (response.mQueue.mSettings == null) {
            Log.e("CloudQueueRequest", "Cannot update local copy of cloud queue, since GetCloudQueueResponse returned null play settings.");
        } else {
            if (response.mQueue.mItems == null) {
                response.mQueue.mItems = Lists.newArrayList();
            }
            if (response.mQueue.mItemIdsInUnshuffledOrder == null) {
                response.mQueue.mItemIdsInUnshuffledOrder = Lists.newArrayList();
            }
            if (response.mQueue.mTracks == null) {
                response.mQueue.mTracks = Lists.newArrayList();
            }
            if (response.mQueue.mContainers == null) {
                response.mQueue.mContainers = Lists.newArrayList();
            }
            if (response.mQueue.mItemIdsInShuffledOrder == null) {
                response.mQueue.mItemIdsInShuffledOrder = Lists.newArrayList();
            }
            Optional of = Optional.of(CloudQueuePlayQueue.getInstance(this.mContext, this.mStore));
            DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
            try {
                if (of.isPresent()) {
                    ((CloudQueuePlayQueue) of.get()).setCloudQueue(beginWriteTxn, response.mQueue, getSourceAccount());
                } else {
                    this.mStore.setCloudQueue(beginWriteTxn, response.mQueue, getSourceAccount());
                }
                updatePlayModeState(beginWriteTxn, response.mQueue.mSettings);
                setContentFilter(response.mQueue.mSettings.mContentFilter);
                updateSoundAdList(response.mQueue.mTracks);
                if (of.isPresent()) {
                    ((CloudQueuePlayQueue) of.get()).setLatestQueueVersion(beginWriteTxn, response.mQueue.mVersion.longValue());
                } else {
                    this.mStore.setLatestCloudQueueVersion(beginWriteTxn, response.mQueue.mVersion.longValue());
                }
                this.mStore.copyCloudQueueToLocalQueue();
                this.mStore.endWriteTxn(beginWriteTxn, true);
            } catch (Throwable th) {
                this.mStore.endWriteTxn(beginWriteTxn, false);
                throw th;
            }
        }
    }
}

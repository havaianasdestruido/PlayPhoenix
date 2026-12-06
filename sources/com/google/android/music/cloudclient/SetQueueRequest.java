package com.google.android.music.cloudclient;

import android.content.Context;
import android.util.Log;
import com.google.android.music.store.CloudQueuePlayQueue;
import com.google.android.music.store.DatabaseWrapper;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class SetQueueRequest extends AbstractCloudQueueRequest<SetCloudQueueRequestJson, SetCloudQueueResponseJson> {
    public SetQueueRequest(Context context) {
        super(context);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public SetCloudQueueRequestJson get() {
        SetCloudQueueRequestJson setCloudQueueRequestJson = new SetCloudQueueRequestJson();
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            long currentQueueVersion = CloudQueuePlayQueue.getInstance(this.mContext, this.mStore).getCurrentQueueVersion(beginWriteTxn);
            CloudQueueFlatQueueJson cloudQueueFlatQueueJson = new CloudQueueFlatQueueJson();
            setCloudQueueRequestJson.mQueue = cloudQueueFlatQueueJson;
            cloudQueueFlatQueueJson.mVersion = Long.valueOf(currentQueueVersion);
            cloudQueueFlatQueueJson.mContainers = this.mStore.getCloudQueueContainers(beginWriteTxn, 0L, null);
            cloudQueueFlatQueueJson.mTracks = this.mStore.getCloudQueueTracks(beginWriteTxn, 0L, null);
            cloudQueueFlatQueueJson.mItems = this.mStore.getCloudQueueItems(beginWriteTxn, 0L, 0L, null);
            cloudQueueFlatQueueJson.mSettings = new CloudQueuePlaySettingsJson();
            cloudQueueFlatQueueJson.mSettings.mMode = getCurrentPlayMode(beginWriteTxn);
            if (cloudQueueFlatQueueJson.mSettings.mMode == 4) {
                this.mStore.setCloudQueueShuffleMode(beginWriteTxn, 0);
            }
            cloudQueueFlatQueueJson.mSettings.mShuffled = this.mStore.isCloudQueueInShuffleMode(beginWriteTxn);
            if (cloudQueueFlatQueueJson.mSettings.mShuffled) {
                cloudQueueFlatQueueJson.mItemIdsInUnshuffledOrder = this.mStore.getCloudQueueItemIdsInOrder(beginWriteTxn, "ItemUnshuffledOrder");
                cloudQueueFlatQueueJson.mItemIdsInShuffledOrder = this.mStore.getCloudQueueItemIdsInOrder(beginWriteTxn, "ItemOrder");
            } else {
                cloudQueueFlatQueueJson.mItemIdsInUnshuffledOrder = this.mStore.getCloudQueueItemIdsInOrder(beginWriteTxn, "ItemOrder");
            }
            if (cloudQueueFlatQueueJson.mSettings.mMode == 4) {
                cloudQueueFlatQueueJson.mSettings.mRadioContainerKey = getCurrentPlayingContainerKey(beginWriteTxn);
            }
            cloudQueueFlatQueueJson.mSettings.mVersion = Long.valueOf(currentQueueVersion);
            cloudQueueFlatQueueJson.mSettings.mContentFilter = getContentFilter();
            HashSet newHashSet = Sets.newHashSet();
            for (CloudQueueItemJson cloudQueueItemJson : cloudQueueFlatQueueJson.mItems) {
                newHashSet.add(cloudQueueItemJson.mContainerKey);
            }
            ArrayList newArrayList = Lists.newArrayList();
            Iterator<CloudQueueContainerJson> it = cloudQueueFlatQueueJson.mContainers.iterator();
            while (true) {
                boolean z = true;
                if (it.hasNext()) {
                    CloudQueueContainerJson next = it.next();
                    if (cloudQueueFlatQueueJson.mSettings.mMode != 4 || !cloudQueueFlatQueueJson.mSettings.mRadioContainerKey.equals(next.mKey)) {
                        z = false;
                    }
                    if (newHashSet.contains(next.mKey) || z) {
                        newArrayList.add(next);
                    }
                } else {
                    cloudQueueFlatQueueJson.mContainers = newArrayList;
                    this.mStore.copyCloudQueueToLocalQueue();
                    this.mStore.endWriteTxn(beginWriteTxn, true);
                    return setCloudQueueRequestJson;
                }
            }
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public void onSuccess(SetCloudQueueResponseJson response) {
        if (LOGV) {
            String valueOf = String.valueOf(response.mVersion);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
            sb.append("Cloud Queue Server reports new version: ");
            sb.append(valueOf);
            Log.d("CloudQueueRequest", sb.toString());
        }
        CloudQueuePlayQueue.getInstance(this.mContext, this.mStore).updateQueueItemVersions(response.mVersion.longValue());
    }
}

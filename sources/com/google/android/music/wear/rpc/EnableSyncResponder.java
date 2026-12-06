package com.google.android.music.wear.rpc;

import android.util.Log;
import com.google.android.gms.wearable.DataMap;
import com.google.android.music.wear.WearMediaList;
import com.google.android.music.wear.WearMediaListUtils;
import com.google.android.music.wear.WearUiDataProvider;
import com.google.android.music.wear.util.Logging;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class EnableSyncResponder implements RpcResponder {
    private static final String TAG = EnableSyncResponder.class.getSimpleName();
    private final WearUiDataProvider mDataProvider;
    private final Set<Integer> mSupportedFileTypes;
    private final SyncEnabler mSyncEnabler;

    public EnableSyncResponder(SyncEnabler syncEnabler, WearUiDataProvider wearMusicDataProvider, Set<Integer> supportedFileTypes) {
        this.mSyncEnabler = (SyncEnabler) Preconditions.checkNotNull(syncEnabler);
        this.mDataProvider = (WearUiDataProvider) Preconditions.checkNotNull(wearMusicDataProvider);
        this.mSupportedFileTypes = ImmutableSet.copyOf((Collection) supportedFileTypes);
    }

    @Override // com.google.android.music.wear.rpc.RpcResponder
    public DataMap replyToRpc(String remoteNodeId, DataMap payload) {
        boolean z;
        if (payload != null) {
            z = payload.getBoolean("optOutAll", false);
        } else {
            Log.w(TAG, "Enable sync RPC payload missing");
            z = false;
        }
        if (Logging.isLoggable(3)) {
            String str = TAG;
            String valueOf = String.valueOf(remoteNodeId);
            Log.d(str, valueOf.length() != 0 ? "Enable sync RPC received from ".concat(valueOf) : new String("Enable sync RPC received from "));
        }
        boolean enableSyncToWear = this.mSyncEnabler.enableSyncToWear();
        DataMap dataMap = new DataMap();
        dataMap.putBoolean("success", enableSyncToWear);
        if (enableSyncToWear) {
            List<WearMediaList> eligibleMediaLists = this.mDataProvider.getEligibleMediaLists();
            if (z) {
                for (WearMediaList wearMediaList : eligibleMediaLists) {
                    this.mDataProvider.setSyncToWearEnabledForList(remoteNodeId, wearMediaList, false);
                }
            }
            ArrayList<DataMap> arrayList = new ArrayList<>(eligibleMediaLists.size());
            for (int i = 0; i < eligibleMediaLists.size(); i++) {
                WearMediaList wearMediaList2 = eligibleMediaLists.get(i);
                int supportedTrackCount = this.mDataProvider.getSupportedTrackCount(wearMediaList2, this.mSupportedFileTypes);
                if (supportedTrackCount > 0) {
                    DataMap dataMap2 = new DataMap();
                    dataMap2.putString("collectionId", wearMediaList2.getCollectionIdUsedOnWatch());
                    dataMap2.putString("collectionName", wearMediaList2.title);
                    dataMap2.putBoolean("collectionSideloaded", wearMediaList2.isSideloaded());
                    dataMap2.putInt("trackCount", supportedTrackCount);
                    dataMap2.putBoolean("syncEnabled", WearMediaListUtils.isSyncToNodeEnabled(this.mDataProvider, wearMediaList2, remoteNodeId));
                    arrayList.add(dataMap2);
                }
            }
            dataMap.putDataMapArrayList("collections", arrayList);
        }
        return dataMap;
    }
}

package com.google.android.music.wear.rpc;

import android.util.Log;
import com.google.android.gms.wearable.DataMap;
import com.google.android.music.wear.WearMediaList;
import com.google.android.music.wear.WearUiDataProvider;
import com.google.android.music.wear.util.Logging;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ModifyListSyncStatusResponder implements RpcResponder {
    private final WearUiDataProvider mDataProvider;

    public ModifyListSyncStatusResponder(WearUiDataProvider wearDataProvider) {
        this.mDataProvider = (WearUiDataProvider) Preconditions.checkNotNull(wearDataProvider);
    }

    @Override // com.google.android.music.wear.rpc.RpcResponder
    public DataMap replyToRpc(String remoteNodeId, DataMap payload) {
        if (Logging.isLoggable(3)) {
            String valueOf = String.valueOf(remoteNodeId);
            Log.d("ModifyListWearSync", valueOf.length() != 0 ? "Change sync state for lists RPC received from ".concat(valueOf) : new String("Change sync state for lists RPC received from "));
        }
        if (payload == null) {
            Log.e("ModifyListWearSync", "Payload empty");
            return new DataMap();
        }
        String[] stringArray = payload.getStringArray("collectionsToEnable");
        if (stringArray == null) {
            stringArray = new String[0];
        }
        String[] stringArray2 = payload.getStringArray("collectionsToDisable");
        if (stringArray2 == null) {
            stringArray2 = new String[0];
        }
        Map<String, WearMediaList> mediaListsByCollectionId = getMediaListsByCollectionId();
        for (String str : stringArray) {
            setSyncToNodeEnabled(true, mediaListsByCollectionId, str, remoteNodeId);
        }
        for (String str2 : stringArray2) {
            setSyncToNodeEnabled(false, mediaListsByCollectionId, str2, remoteNodeId);
        }
        return new DataMap();
    }

    private Map<String, WearMediaList> getMediaListsByCollectionId() {
        List<WearMediaList> eligibleMediaLists = this.mDataProvider.getEligibleMediaLists();
        HashMap newHashMapWithExpectedSize = Maps.newHashMapWithExpectedSize(eligibleMediaLists.size());
        for (WearMediaList wearMediaList : eligibleMediaLists) {
            newHashMapWithExpectedSize.put(wearMediaList.getCollectionIdUsedOnWatch(), wearMediaList);
        }
        return newHashMapWithExpectedSize;
    }

    private void setSyncToNodeEnabled(boolean enabled, Map<String, WearMediaList> mediaListsByCollectionId, String collectionId, String watchNodeId) {
        WearMediaList wearMediaList = mediaListsByCollectionId.get(collectionId);
        if (wearMediaList != null) {
            if (Log.isLoggable("ModifyListWearSync", 3)) {
                String str = enabled ? "Enabling" : "Disabling";
                String valueOf = String.valueOf(wearMediaList);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13 + String.valueOf(valueOf).length() + String.valueOf(watchNodeId).length());
                sb.append(str);
                sb.append(" sync of ");
                sb.append(valueOf);
                sb.append(" to ");
                sb.append(watchNodeId);
                Log.d("ModifyListWearSync", sb.toString());
            }
            this.mDataProvider.setSyncToWearEnabledForList(watchNodeId, wearMediaList, enabled);
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(collectionId).length() + 46);
        sb2.append("Media list ");
        sb2.append(collectionId);
        sb2.append(" did not exist. Cannot enable sync.");
        Log.w("ModifyListWearSync", sb2.toString());
    }
}

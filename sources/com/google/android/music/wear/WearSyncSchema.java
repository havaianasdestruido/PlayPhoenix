package com.google.android.music.wear;

import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class WearSyncSchema {

    /* loaded from: classes2.dex */
    public enum RpcIdentifier {
        SyncStatus("storage_usage"),
        EnableSync("enable_wear_sync"),
        SetListSync("change_sync_state_for_lists");
        
        public final String path;

        RpcIdentifier(String path) {
            this.path = (String) Preconditions.checkNotNull(path);
        }
    }
}

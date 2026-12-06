package com.google.android.wearable.datatransfer.internal;

import java.io.File;

/* loaded from: classes2.dex */
interface DataSyncListener {
    void onDataSyncCompleted(String nodeId, String path, File localTargetFile);

    void onDataSyncFailed(String nodeId, String path, File localTargetFile, int commonStatusCode, int appStatusCode);

    void onSyncingStarted();

    void onSyncingStopped(int syncStateFlags);
}

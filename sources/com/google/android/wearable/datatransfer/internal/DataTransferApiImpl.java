package com.google.android.wearable.datatransfer.internal;

import android.os.Looper;
import com.google.android.wearable.datatransfer.DataTransferApi;
import com.google.android.wearable.datatransfer.WearableDataApiClient;
import com.google.android.wearable.datatransfer.WearableDataCompat;
import com.google.android.wearable.datatransfer.internal.WearableDataCompatImpl;

/* loaded from: classes2.dex */
public final class DataTransferApiImpl implements DataTransferApi {
    @Override // com.google.android.wearable.datatransfer.DataTransferApi
    public WearableDataCompat.PendingResult<DataTransferApi.OpenConnectionResult> openConnection(WearableDataApiClient client, String nodeId, String path, long offset) {
        WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> newOpenConnectionPendingResult = newOpenConnectionPendingResult();
        client.openConnection(newOpenConnectionPendingResult, nodeId, path, offset);
        return newOpenConnectionPendingResult;
    }

    private static WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> newOpenConnectionPendingResult() {
        return new WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult>(Looper.getMainLooper()) { // from class: com.google.android.wearable.datatransfer.internal.DataTransferApiImpl.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.wearable.datatransfer.internal.WearableDataCompatImpl.AbstractPendingResult
            public DataTransferApi.OpenConnectionResult createFailedResult(int commonStatusCode) {
                return DataTransferApiImpl.failedOpenConnectionResult(commonStatusCode);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DataTransferApi.OpenConnectionResult failedOpenConnectionResult(final int commonStatusCode) {
        return new OpenConnectionResultImpl(null, commonStatusCode, 0, 0);
    }
}

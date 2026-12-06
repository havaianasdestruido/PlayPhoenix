package com.google.android.music.cloudclient;

import android.content.Context;
import android.util.Log;
import com.google.android.music.store.CloudQueuePlayQueue;
import java.io.IOException;

/* loaded from: classes.dex */
public class SyncQueueRequest extends AbstractCloudQueueRequest<SyncCloudQueueRequestJson, SyncCloudQueueResponseJson> {
    public SyncQueueRequest(Context context) {
        super(context);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public SyncCloudQueueRequestJson get() {
        SyncCloudQueueRequestJson syncCloudQueueRequestJson = new SyncCloudQueueRequestJson();
        syncCloudQueueRequestJson.mVersion = Long.valueOf(CloudQueuePlayQueue.getInstance(this.mContext, this.mStore).getCurrentQueueVersion());
        return syncCloudQueueRequestJson;
    }

    /* JADX WARN: Not initialized variable reg: 19, insn: 0x02be: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:112:0x02be */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e1  */
    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSuccess(com.google.android.music.cloudclient.SyncCloudQueueResponseJson r21) {
        /*
            Method dump skipped, instructions count: 755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.cloudclient.SyncQueueRequest.onSuccess(com.google.android.music.cloudclient.SyncCloudQueueResponseJson):void");
    }

    @Override // com.google.android.music.cloudclient.AbstractCloudQueueRequest
    public void onFailure(Throwable throwable) {
        if (throwable instanceof IOException) {
            Log.w("CloudQueueRequest", "Unable to sync with cloud queue, so getting the entire queue.");
            getQueueAfterServiceError();
            return;
        }
        Log.e("CloudQueueRequest", throwable.getMessage(), throwable);
    }
}

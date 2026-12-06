package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ConnectionlessInProgressCalls {
    private final Map<BasePendingResult<?>, Boolean> mPendingResultsInProgress = Collections.synchronizedMap(new WeakHashMap());
    private final Map<TaskCompletionSource<?>, Boolean> mTasksInProgress = Collections.synchronizedMap(new WeakHashMap());

    private void failCalls(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.mPendingResultsInProgress) {
            hashMap = new HashMap(this.mPendingResultsInProgress);
        }
        synchronized (this.mTasksInProgress) {
            hashMap2 = new HashMap(this.mTasksInProgress);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).forceFailureUnlessReady(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ApiException(status));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <TResult> void add(final TaskCompletionSource<TResult> taskCompletionSource, boolean z) {
        this.mTasksInProgress.put(taskCompletionSource, Boolean.valueOf(z));
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.common.api.internal.ConnectionlessInProgressCalls.2
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task task) {
                ConnectionlessInProgressCalls.this.mTasksInProgress.remove(taskCompletionSource);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean containsCallInProgress() {
        return (this.mPendingResultsInProgress.isEmpty() && this.mTasksInProgress.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void failAllCallsDueToConnectionSuspended(int r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The connection to Google Play services was lost"
            r0.<init>(r1)
            r1 = 1
            if (r4 != r1) goto L10
            java.lang.String r4 = " due to service disconnection."
        Lc:
            r0.append(r4)
            goto L16
        L10:
            r2 = 3
            if (r4 != r2) goto L16
            java.lang.String r4 = " due to dead object exception."
            goto Lc
        L16:
            if (r5 == 0) goto L21
            java.lang.String r4 = " Last reason for disconnect: "
            java.lang.StringBuilder r4 = r0.append(r4)
            r4.append(r5)
        L21:
            com.google.android.gms.common.api.Status r4 = new com.google.android.gms.common.api.Status
            r5 = 20
            java.lang.String r0 = r0.toString()
            r4.<init>(r5, r0)
            r3.failCalls(r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.ConnectionlessInProgressCalls.failAllCallsDueToConnectionSuspended(int, java.lang.String):void");
    }

    public void failAuthenticatedCalls() {
        failCalls(false, GoogleApiManager.SIGNED_OUT);
    }
}

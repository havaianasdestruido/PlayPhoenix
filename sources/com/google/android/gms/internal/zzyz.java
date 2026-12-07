package com.google.android.gms.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class zzyz {
    private final Map<zzyt<?>, Boolean> zzaMG = Collections.synchronizedMap(new WeakHashMap());
    private final Map<TaskCompletionSource<?>, Boolean> zzaMH = Collections.synchronizedMap(new WeakHashMap());

    private void zza(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.zzaMG) {
            hashMap = new HashMap(this.zzaMG);
        }
        synchronized (this.zzaMH) {
            hashMap2 = new HashMap(this.zzaMH);
        }
        for (Map.Entry entry : (java.util.Set<java.util.Map.Entry>) hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((zzyt) entry.getKey()).zzQ(status);
            }
        }
        for (Map.Entry entry2 : (java.util.Set<java.util.Map.Entry>) hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new com.google.android.gms.common.api.zza(status));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(final zzyt<? extends Result> zzytVar, boolean z) {
        this.zzaMG.put(zzytVar, Boolean.valueOf(z));
        zzytVar.zza(new PendingResult.zza() { // from class: com.google.android.gms.internal.zzyz.1
            @Override // com.google.android.gms.common.api.PendingResult.zza
            public void zzM(Status status) {
                zzyz.this.zzaMG.remove(zzytVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <TResult> void zza(final TaskCompletionSource<TResult> taskCompletionSource, boolean z) {
        this.zzaMH.put(taskCompletionSource, Boolean.valueOf(z));
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener<TResult>() { // from class: com.google.android.gms.internal.zzyz.2
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<TResult> task) {
                zzyz.this.zzaMH.remove(taskCompletionSource);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean zzxK() {
        return (this.zzaMG.isEmpty() && this.zzaMH.isEmpty()) ? false : true;
    }

    public void zzxL() {
        zza(false, zzzl.zzaNQ);
    }

    public void zzxM() {
        zza(true, zzaar.zzaPd);
    }
}

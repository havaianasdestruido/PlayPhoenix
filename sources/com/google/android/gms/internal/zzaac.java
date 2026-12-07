package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.zzb;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public abstract class zzaac<A extends Api.zzb, L> {
    private zzzw<L> zzaOL = null;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void zzb(A a2, TaskCompletionSource<Void> taskCompletionSource) throws RemoteException;

    public void zzyL() {
        this.zzaOL.clear();
    }
}

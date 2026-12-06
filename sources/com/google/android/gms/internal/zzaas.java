package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.zzb;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public abstract class zzaas<A extends Api.zzb, L> {
    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void zzc(A a2, TaskCompletionSource<Void> taskCompletionSource) throws RemoteException;
}

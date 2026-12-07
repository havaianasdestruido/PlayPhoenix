package com.google.android.gms.internal;

import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class zzaal extends zzyt<Status> {
    @Deprecated
    public zzaal(Looper looper) {
        super(looper);
    }

    public zzaal(GoogleApiClient googleApiClient) {
        super(googleApiClient);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzyt
    /* renamed from: zzd */
    public Status createFailedResult(Status status) {
        return status;
    }
}

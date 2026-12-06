package com.google.firebase;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaak;

/* loaded from: classes2.dex */
public class zza implements zzaak {
    @Override // com.google.android.gms.internal.zzaak
    public Exception zzO(Status status) {
        return status.getStatusCode() == 8 ? new FirebaseException(status.zzxh()) : new FirebaseApiNotAvailableException(status.zzxh());
    }
}

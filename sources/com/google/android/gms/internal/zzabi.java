package com.google.android.gms.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
abstract class zzabi<R extends Result> extends zzyr.zza<R, zzabj> {

    /* loaded from: classes.dex */
    static abstract class zza extends zzabi<Status> {
        public zza(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.internal.zzyt
        /* renamed from: zzd */
        public Status createFailedResult(Status status) {
            return status;
        }
    }

    public zzabi(GoogleApiClient googleApiClient) {
        super(zzabf.API, googleApiClient);
    }
}

package com.google.android.gms.internal;

import com.google.android.gms.awareness.fence.FenceQueryResult;
import com.google.android.gms.awareness.fence.FenceStateMap;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.contextmanager.ContextDataBuffer;
import com.google.android.gms.contextmanager.ContextManager;
import com.google.android.gms.contextmanager.CurrentContextResult;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public class zzaeg {

    /* loaded from: classes.dex */
    public static abstract class zza extends zzyr.zza<CurrentContextResult, zzaeh> {
        public zza(GoogleApiClient googleApiClient) {
            super(ContextManager.API, googleApiClient);
        }

        @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
        public /* synthetic */ void setResult(Object obj) {
            super.zzb((zza) ((CurrentContextResult) obj));
        }

        @Override // com.google.android.gms.internal.zzyt
        /* renamed from: zzac */
        public CurrentContextResult zzb(final Status status) {
            return new CurrentContextResult(this) { // from class: com.google.android.gms.internal.zzaeg.zza.1
                @Override // com.google.android.gms.contextmanager.CurrentContextResult
                public ContextDataBuffer getContextDataBuffer() {
                    return null;
                }

                @Override // com.google.android.gms.common.api.Result
                public Status getStatus() {
                    return status;
                }
            };
        }
    }

    /* loaded from: classes.dex */
    public static abstract class zzb extends zzyr.zza<FenceQueryResult, zzaeh> {
        public zzb(GoogleApiClient googleApiClient) {
            super(ContextManager.API, googleApiClient);
        }

        @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
        public /* synthetic */ void setResult(Object obj) {
            super.zzb((zzb) ((FenceQueryResult) obj));
        }

        @Override // com.google.android.gms.internal.zzyt
        /* renamed from: zzad */
        public FenceQueryResult zzb(final Status status) {
            return new FenceQueryResult(this) { // from class: com.google.android.gms.internal.zzaeg.zzb.1
                @Override // com.google.android.gms.awareness.fence.FenceQueryResult
                public FenceStateMap getFenceStateMap() {
                    return null;
                }

                @Override // com.google.android.gms.common.api.Result
                public Status getStatus() {
                    return status;
                }
            };
        }
    }

    /* loaded from: classes.dex */
    public static abstract class zze extends zzyr.zza<Status, zzaeh> {
        public zze(GoogleApiClient googleApiClient) {
            super(ContextManager.API, googleApiClient);
        }

        @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
        public /* synthetic */ void setResult(Object obj) {
            super.zzb((zze) ((Status) obj));
        }

        @Override // com.google.android.gms.internal.zzyt
        /* renamed from: zzd */
        public Status zzb(Status status) {
            return status;
        }
    }
}

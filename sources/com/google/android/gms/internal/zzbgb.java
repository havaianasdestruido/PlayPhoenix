package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.app.NotificationCompat;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;

/* loaded from: classes.dex */
public final class zzbgb {
    public static final Api.zzf<zzbgn> zzaiF = new Api.zzf<>();
    public static final Api.zzf<zzbgn> zzcqv = new Api.zzf<>();
    public static final Api.zza<zzbgn, zzbgd> zzaiG = new Api.zza<zzbgn, zzbgd>() { // from class: com.google.android.gms.internal.zzbgb.1
        @Override // com.google.android.gms.common.api.Api.zza
        public zzbgn zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, zzbgd zzbgdVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            if (zzbgdVar == null) {
                zzbgdVar = zzbgd.zzcqy;
            }
            return new zzbgn(context, looper, true, zzgVar, zzbgdVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    static final Api.zza<zzbgn, zza> zzcqw = new Api.zza<zzbgn, zza>() { // from class: com.google.android.gms.internal.zzbgb.2
        @Override // com.google.android.gms.common.api.Api.zza
        public zzbgn zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, zza zzaVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzbgn(context, looper, false, zzgVar, zzaVar.zzVX(), connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Scope zzamy = new Scope("profile");
    public static final Scope zzamz = new Scope(NotificationCompat.CATEGORY_EMAIL);
    public static final Api<zzbgd> API = new Api<>("SignIn.API", zzaiG, zzaiF);
    public static final Api<zza> zzaYz = new Api<>("SignIn.INTERNAL_API", zzcqw, zzcqv);

    /* loaded from: classes.dex */
    public static class zza implements Api.ApiOptions.HasOptions {
        private Bundle zzcqx = null;

        public Bundle zzVX() {
            return this.zzcqx;
        }
    }
}

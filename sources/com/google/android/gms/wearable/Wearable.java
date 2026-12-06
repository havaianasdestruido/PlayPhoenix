package com.google.android.gms.wearable;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.internal.zzag;
import com.google.android.gms.wearable.internal.zzah;
import com.google.android.gms.wearable.internal.zzby;
import com.google.android.gms.wearable.internal.zzcb;
import com.google.android.gms.wearable.internal.zzcs;
import com.google.android.gms.wearable.internal.zzcv;
import com.google.android.gms.wearable.internal.zzcy;
import com.google.android.gms.wearable.internal.zzg;
import com.google.android.gms.wearable.internal.zzj;
import com.google.android.gms.wearable.internal.zzn;
import com.google.android.gms.wearable.internal.zzq;

/* loaded from: classes.dex */
public class Wearable {
    public static final DataApi DataApi = new zzah();
    public static final CapabilityApi CapabilityApi = new zzn();
    public static final MessageApi MessageApi = new zzby();
    public static final NodeApi NodeApi = new zzcb();
    public static final ChannelApi ChannelApi = new zzq();
    public static final AncsApi AncsApi = new zzj();
    public static final AmsApi AmsApi = new zzg();
    public static final ConnectionApi ConnectionApi = new zzag();
    public static final TelephonyApi TelephonyApi = new zzcs();
    public static final WifiApi WifiApi = new zzcy();
    public static final Api.zzf<zzcv> zzaiF = new Api.zzf<>();
    private static final Api.zza<zzcv, WearableOptions> zzaiG = new Api.zza<zzcv, WearableOptions>() { // from class: com.google.android.gms.wearable.Wearable.1
        @Override // com.google.android.gms.common.api.Api.zza
        public zzcv zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, WearableOptions wearableOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            if (wearableOptions == null) {
                new WearableOptions(new WearableOptions.Builder());
            }
            return new zzcv(context, looper, connectionCallbacks, onConnectionFailedListener, zzgVar);
        }
    };
    public static final Api<WearableOptions> API = new Api<>("Wearable.API", zzaiG, zzaiF);

    /* loaded from: classes.dex */
    public static final class WearableOptions implements Api.ApiOptions.Optional {

        /* loaded from: classes.dex */
        public static class Builder {
        }

        private WearableOptions(Builder builder) {
        }
    }
}

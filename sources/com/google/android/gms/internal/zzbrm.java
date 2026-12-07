package com.google.android.gms.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.IntentSender;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzbrk;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.udc.CheckConsentRequest;
import com.google.android.gms.udc.ConsentFlowConfig;
import com.google.android.gms.udc.SettingDisplayInfo;
import com.google.android.gms.udc.SettingState;
import com.google.android.gms.udc.Udc;
import com.google.android.gms.udc.UdcApi;
import com.google.android.gms.udc.UdcCacheRequest;
import com.google.android.gms.udc.UdcCacheResponse;
import java.util.List;

/* loaded from: classes.dex */
public class zzbrm implements UdcApi {

    /* loaded from: classes.dex */
    protected static abstract class zza extends zzbrk.zza {
        protected zza() {
        }

        @Override // com.google.android.gms.internal.zzbrk
        public void zza(Status status, SettingDisplayInfo settingDisplayInfo, PendingIntent pendingIntent) {
            throw new UnsupportedOperationException("Unsupported onPendingIntentFetched callback");
        }

        public void zza(Status status, UdcCacheResponse udcCacheResponse) {
            throw new UnsupportedOperationException("Unsupported onPendingIntentFetched callback");
        }

        @Override // com.google.android.gms.internal.zzbrk
        public void zzb(Status status, PendingIntent pendingIntent) {
            throw new UnsupportedOperationException("Unsupported onPendingIntentFetched callback");
        }

        @Override // com.google.android.gms.internal.zzbrk
        public void zzb(Status status, byte[] bArr) {
            throw new UnsupportedOperationException("Unsupported onSettingsFetched callback");
        }

        @Override // com.google.android.gms.internal.zzbrk
        public void zzc(Status status, byte[] bArr) {
            throw new UnsupportedOperationException("Unsupported onOverviewConfigFetched callback");
        }

        @Override // com.google.android.gms.internal.zzbrk
        public void zzd(Status status, byte[] bArr) {
            throw new UnsupportedOperationException("Unsupported onConsentConfigFetched callback");
        }

        @Override // com.google.android.gms.internal.zzbrk
        public void zze(Status status, List<SettingState> list) {
            throw new UnsupportedOperationException("Unsupported onConsentStatusReceived callback");
        }

        @Override // com.google.android.gms.internal.zzbrk
        public void zze(Status status, byte[] bArr) {
            throw new UnsupportedOperationException("Unsupported onConsentWritten callback");
        }
    }

    /* loaded from: classes.dex */
    private static abstract class zzb extends zze<UdcApi.UdcConsentStatusResult> {
        protected zza zzcFA;

        /* loaded from: classes.dex */
        protected final class zza extends zzbrm.zza {
            protected zza() {
            }

            @Override // com.google.android.gms.internal.zzbrm.zza, com.google.android.gms.internal.zzbrk
            public void zze(Status status, List<SettingState> list) {
                zzb.this.zzb((zzb) new zzbrp(status, list));
            }
        }

        public zzb(GoogleApiClient googleApiClient) {
            super(googleApiClient);
            this.zzcFA = new zza();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzyt
        /* renamed from: zzfc */
        public UdcApi.UdcConsentStatusResult zzb(final Status status) {
            return new UdcApi.UdcConsentStatusResult(this) { // from class: com.google.android.gms.internal.zzbrm.zzb.1
                @Override // com.google.android.gms.common.api.Result
                public Status getStatus() {
                    return status;
                }

                @Override // com.google.android.gms.udc.UdcApi.UdcConsentStatusResult
                public void startConsentFlowForResult(Activity activity, int i, ConsentFlowConfig consentFlowConfig) throws IntentSender.SendIntentException {
                    throw new IllegalStateException("UdcApiImpl: No consent flow activity can be launched");
                }
            };
        }
    }

    /* loaded from: classes.dex */
    static abstract class zze<R extends Result> extends zzyr.zza<R, zzbro> {
        protected zze(GoogleApiClient googleApiClient) {
            super(Udc.API, googleApiClient);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
        public /* synthetic */ void setResult(Object obj) {
            super.zzb((zze<R>) ((Result) obj));
        }

        protected abstract void zza(Context context, zzbrl zzbrlVar) throws RemoteException;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzyr.zza
        public final void zza(zzbro zzbroVar) throws RemoteException {
            zza(zzbroVar.getContext(), (zzbrl) zzbroVar.zzzw());
        }
    }

    @Override // com.google.android.gms.udc.UdcApi
    public PendingResult<UdcApi.UdcConsentStatusResult> checkConsent(GoogleApiClient googleApiClient, final CheckConsentRequest checkConsentRequest) {
        return googleApiClient.zza((GoogleApiClient) new zzb(this, googleApiClient) { // from class: com.google.android.gms.internal.zzbrm.1
            @Override // com.google.android.gms.internal.zzbrm.zze
            protected void zza(Context context, zzbrl zzbrlVar) throws RemoteException {
                zzcfu zzcfuVar = new zzcfu();
                zzcfuVar.FF = checkConsentRequest.getAccountId();
                zzcfuVar.FG = checkConsentRequest.zzaaH();
                zzcfuVar.FJ = zzbrs.zzc(context, checkConsentRequest.getProductId(), checkConsentRequest.getProductContext());
                zzcfuVar.FH = 2;
                zzcfuVar.FI = 1;
                zzbrlVar.zze(this.zzcFA, zzcgg.zzf(zzcfuVar));
            }
        });
    }

    @Override // com.google.android.gms.udc.UdcApi
    public PendingResult<UdcApi.UdcCacheResult> getCachedSettings(GoogleApiClient googleApiClient, final UdcCacheRequest udcCacheRequest) {
        return googleApiClient.zza((GoogleApiClient) new zze<UdcApi.UdcCacheResult>(this, googleApiClient) { // from class: com.google.android.gms.internal.zzbrm.5
            @Override // com.google.android.gms.internal.zzbrm.zze
            protected void zza(Context context, zzbrl zzbrlVar) throws RemoteException {
                zzbrlVar.zza(new zza() { // from class: com.google.android.gms.internal.zzbrm.5.1
                    @Override // com.google.android.gms.internal.zzbrm.zza, com.google.android.gms.internal.zzbrk
                    public void zza(Status status, UdcCacheResponse udcCacheResponse) {
                        zzb((AnonymousClass5) new zzbrn(status, udcCacheResponse));
                    }
                }, udcCacheRequest);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyt
            /* renamed from: zzfb */
            public UdcApi.UdcCacheResult zzb(Status status) {
                return new zzbrn(status, null);
            }
        });
    }
}

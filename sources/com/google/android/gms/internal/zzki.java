package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.ads.AdRequest;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationBannerListener;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationInterstitialListener;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;

@zzlz
/* loaded from: classes.dex */
public final class zzki<NETWORK_EXTRAS extends NetworkExtras, SERVER_PARAMETERS extends MediationServerParameters> implements MediationBannerListener, MediationInterstitialListener {
    private final zzjx zzLt;

    public zzki(zzjx zzjxVar) {
        this.zzLt = zzjxVar;
    }

    @Override // com.google.ads.mediation.MediationBannerListener
    public void onFailedToReceiveAd(MediationBannerAdapter<?, ?> mediationBannerAdapter, final AdRequest.ErrorCode errorCode) {
        String valueOf = String.valueOf(errorCode);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
        sb.append("Adapter called onFailedToReceiveAd with error. ");
        sb.append(valueOf);
        zzqa.d(sb.toString());
        if (!zzeo.zzfd().zzlo()) {
            zzqa.w("onFailedToReceiveAd must be called on the main UI thread.");
            zzpz.zzYx.post(new Runnable() { // from class: com.google.android.gms.internal.zzki.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzki.this.zzLt.onAdFailedToLoad(zzkj.zza(errorCode));
                    } catch (RemoteException e) {
                        zzqa.w("Could not call onAdFailedToLoad.", e);
                    }
                }
            });
            return;
        }
        try {
            this.zzLt.onAdFailedToLoad(zzkj.zza(errorCode));
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdFailedToLoad.", e);
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialListener
    public void onFailedToReceiveAd(MediationInterstitialAdapter<?, ?> mediationInterstitialAdapter, final AdRequest.ErrorCode errorCode) {
        String valueOf = String.valueOf(errorCode);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
        sb.append("Adapter called onFailedToReceiveAd with error ");
        sb.append(valueOf);
        sb.append(".");
        zzqa.d(sb.toString());
        if (!zzeo.zzfd().zzlo()) {
            zzqa.w("onFailedToReceiveAd must be called on the main UI thread.");
            zzpz.zzYx.post(new Runnable() { // from class: com.google.android.gms.internal.zzki.10
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzki.this.zzLt.onAdFailedToLoad(zzkj.zza(errorCode));
                    } catch (RemoteException e) {
                        zzqa.w("Could not call onAdFailedToLoad.", e);
                    }
                }
            });
            return;
        }
        try {
            this.zzLt.onAdFailedToLoad(zzkj.zza(errorCode));
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdFailedToLoad.", e);
        }
    }
}

package com.google.android.gms.ads;

import android.content.Context;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;
import com.google.android.gms.internal.zzea;
import com.google.android.gms.internal.zzfj;

/* loaded from: classes.dex */
public final class InterstitialAd {
    private final zzfj zzrS;

    public InterstitialAd(Context context) {
        this.zzrS = new zzfj(context);
    }

    public void loadAd(AdRequest adRequest) {
        this.zzrS.zza(adRequest.zzbA());
    }

    public void setAdListener(AdListener adListener) {
        this.zzrS.setAdListener(adListener);
        if (adListener != null && (adListener instanceof zzea)) {
            this.zzrS.zza((zzea) adListener);
        } else if (adListener == null) {
            this.zzrS.zza((zzea) null);
        }
    }

    public void setAdUnitId(String str) {
        this.zzrS.setAdUnitId(str);
    }

    public void setRewardedVideoAdListener(RewardedVideoAdListener rewardedVideoAdListener) {
        this.zzrS.setRewardedVideoAdListener(rewardedVideoAdListener);
    }

    public void show() {
        this.zzrS.show();
    }

    public void zzd(boolean z) {
        this.zzrS.zzd(z);
    }
}

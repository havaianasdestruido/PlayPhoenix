package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzec;
import com.google.android.gms.internal.zzei;
import com.google.android.gms.internal.zzeo;
import com.google.android.gms.internal.zzet;
import com.google.android.gms.internal.zzeu;
import com.google.android.gms.internal.zzfh;
import com.google.android.gms.internal.zzgx;
import com.google.android.gms.internal.zzhp;
import com.google.android.gms.internal.zzhq;
import com.google.android.gms.internal.zzju;
import com.google.android.gms.internal.zzqa;

/* loaded from: classes.dex */
public class AdLoader {
    private final Context mContext;
    private final zzei zzrH;
    private final zzet zzrI;

    /* loaded from: classes.dex */
    public static class Builder {
        private final Context mContext;
        private final zzeu zzrJ;

        Builder(Context context, zzeu zzeuVar) {
            this.mContext = context;
            this.zzrJ = zzeuVar;
        }

        public Builder(Context context, String str) {
            this((Context) zzac.zzb(context, "context cannot be null"), zzeo.zzfe().zzb(context, str, new zzju()));
        }

        public AdLoader build() {
            try {
                return new AdLoader(this.mContext, this.zzrJ.zzcv());
            } catch (RemoteException e) {
                zzqa.e("Failed to build AdLoader.", e);
                return null;
            }
        }

        public Builder forAppInstallAd(NativeAppInstallAd.OnAppInstallAdLoadedListener onAppInstallAdLoadedListener) {
            try {
                this.zzrJ.zza(new zzhp(onAppInstallAdLoadedListener));
            } catch (RemoteException e) {
                zzqa.w("Failed to add app install ad listener", e);
            }
            return this;
        }

        public Builder forContentAd(NativeContentAd.OnContentAdLoadedListener onContentAdLoadedListener) {
            try {
                this.zzrJ.zza(new zzhq(onContentAdLoadedListener));
            } catch (RemoteException e) {
                zzqa.w("Failed to add content ad listener", e);
            }
            return this;
        }

        public Builder withAdListener(AdListener adListener) {
            try {
                this.zzrJ.zzb(new zzec(adListener));
            } catch (RemoteException e) {
                zzqa.w("Failed to set AdListener.", e);
            }
            return this;
        }

        public Builder withNativeAdOptions(NativeAdOptions nativeAdOptions) {
            try {
                this.zzrJ.zza(new zzgx(nativeAdOptions));
            } catch (RemoteException e) {
                zzqa.w("Failed to specify native ad options", e);
            }
            return this;
        }
    }

    AdLoader(Context context, zzet zzetVar) {
        this(context, zzetVar, zzei.zzeN());
    }

    AdLoader(Context context, zzet zzetVar, zzei zzeiVar) {
        this.mContext = context;
        this.zzrI = zzetVar;
        this.zzrH = zzeiVar;
    }

    private void zza(zzfh zzfhVar) {
        try {
            this.zzrI.zzf(this.zzrH.zza(this.mContext, zzfhVar));
        } catch (RemoteException e) {
            zzqa.e("Failed to load ad.", e);
        }
    }

    public void loadAd(AdRequest adRequest) {
        zza(adRequest.zzbA());
    }
}

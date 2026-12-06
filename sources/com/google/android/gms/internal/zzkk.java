package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.internal.zzgm;

@zzlz
/* loaded from: classes.dex */
public class zzkk implements MediationInterstitialAdapter {
    private Uri mUri;
    private Activity zzLD;
    private zzgm zzLE;
    private MediationInterstitialListener zzLF;

    public static boolean zzr(Context context) {
        return zzgm.zzo(context);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        zzqa.d("Destroying AdMobCustomTabsAdapter adapter.");
        try {
            this.zzLE.zzd(this.zzLD);
        } catch (Exception e) {
            zzqa.e("Exception while unbinding from CustomTabsService.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
        zzqa.d("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
        zzqa.d("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        this.zzLF = mediationInterstitialListener;
        if (mediationInterstitialListener == null) {
            zzqa.w("Listener not set for mediation. Returning.");
        } else if (!(context instanceof Activity)) {
            zzqa.w("AdMobCustomTabs can only work with Activity context. Bailing out.");
            this.zzLF.onAdFailedToLoad(this, 0);
        } else if (!zzr(context)) {
            zzqa.w("Default browser does not support custom tabs. Bailing out.");
            this.zzLF.onAdFailedToLoad(this, 0);
        } else {
            String string = bundle.getString("tab_url");
            if (TextUtils.isEmpty(string)) {
                zzqa.w("The tab_url retrieved from mediation metadata is empty. Bailing out.");
                this.zzLF.onAdFailedToLoad(this, 0);
                return;
            }
            this.zzLD = (Activity) context;
            this.mUri = Uri.parse(string);
            this.zzLE = new zzgm();
            this.zzLE.zza(new zzgm.zza(this) { // from class: com.google.android.gms.internal.zzkk.1
                @Override // com.google.android.gms.internal.zzgm.zza
                public void zzfS() {
                    zzqa.d("Hinting CustomTabsService for the load of the new url.");
                }

                @Override // com.google.android.gms.internal.zzgm.zza
                public void zzfT() {
                    zzqa.d("Disconnecting from CustomTabs service.");
                }
            });
            this.zzLE.zze(this.zzLD);
            this.zzLF.onAdLoaded(this);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        CustomTabsIntent build = new CustomTabsIntent.Builder(this.zzLE.zzfQ()).build();
        build.intent.setData(this.mUri);
        final AdOverlayInfoParcel adOverlayInfoParcel = new AdOverlayInfoParcel(new com.google.android.gms.ads.internal.overlay.zzc(build.intent), null, new com.google.android.gms.ads.internal.overlay.zzh() { // from class: com.google.android.gms.internal.zzkk.2
            @Override // com.google.android.gms.ads.internal.overlay.zzh
            public void onPause() {
                zzqa.d("AdMobCustomTabsAdapter overlay is paused.");
            }

            @Override // com.google.android.gms.ads.internal.overlay.zzh
            public void onResume() {
                zzqa.d("AdMobCustomTabsAdapter overlay is resumed.");
            }

            @Override // com.google.android.gms.ads.internal.overlay.zzh
            public void zzbY() {
                zzqa.d("AdMobCustomTabsAdapter overlay is closed.");
                zzkk.this.zzLF.onAdClosed(zzkk.this);
                try {
                    zzkk.this.zzLE.zzd(zzkk.this.zzLD);
                } catch (Exception e) {
                    zzqa.e("Exception while unbinding from CustomTabsService.", e);
                }
            }

            @Override // com.google.android.gms.ads.internal.overlay.zzh
            public void zzbZ() {
                zzqa.d("Opening AdMobCustomTabsAdapter overlay.");
                zzkk.this.zzLF.onAdOpened(zzkk.this);
            }
        }, null, new zzqc(0, 0, false));
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzkk.3
            @Override // java.lang.Runnable
            public void run() {
                com.google.android.gms.ads.internal.zzw.zzcV().zza(zzkk.this.zzLD, adOverlayInfoParcel);
            }
        });
        com.google.android.gms.ads.internal.zzw.zzdb().zzH(false);
    }
}

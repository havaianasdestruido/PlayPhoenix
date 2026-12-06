package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.NativeAdMapper;

@zzlz
/* loaded from: classes.dex */
public final class zzkd implements MediationBannerListener, MediationInterstitialListener, MediationNativeListener {
    private final zzjx zzLt;
    private NativeAdMapper zzLu;

    public zzkd(zzjx zzjxVar) {
        this.zzLt = zzjxVar;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdClicked(MediationBannerAdapter mediationBannerAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdClicked must be called on the main UI thread.");
        zzqa.d("Adapter called onAdClicked.");
        try {
            this.zzLt.onAdClicked();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdClicked.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdClicked(MediationInterstitialAdapter mediationInterstitialAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdClicked must be called on the main UI thread.");
        zzqa.d("Adapter called onAdClicked.");
        try {
            this.zzLt.onAdClicked();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdClicked.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public void onAdClicked(MediationNativeAdapter mediationNativeAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdClicked must be called on the main UI thread.");
        NativeAdMapper zzhr = zzhr();
        if (zzhr == null) {
            zzqa.w("Could not call onAdClicked since NativeAdMapper is null.");
        } else if (!zzhr.getOverrideClickHandling()) {
            zzqa.d("Could not call onAdClicked since setOverrideClickHandling is not set to true");
        } else {
            zzqa.d("Adapter called onAdClicked.");
            try {
                this.zzLt.onAdClicked();
            } catch (RemoteException e) {
                zzqa.w("Could not call onAdClicked.", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdClosed(MediationBannerAdapter mediationBannerAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdClosed must be called on the main UI thread.");
        zzqa.d("Adapter called onAdClosed.");
        try {
            this.zzLt.onAdClosed();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdClosed.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdClosed(MediationInterstitialAdapter mediationInterstitialAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdClosed must be called on the main UI thread.");
        zzqa.d("Adapter called onAdClosed.");
        try {
            this.zzLt.onAdClosed();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdClosed.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public void onAdClosed(MediationNativeAdapter mediationNativeAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdClosed must be called on the main UI thread.");
        zzqa.d("Adapter called onAdClosed.");
        try {
            this.zzLt.onAdClosed();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdClosed.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdFailedToLoad(MediationBannerAdapter mediationBannerAdapter, int i) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdFailedToLoad must be called on the main UI thread.");
        StringBuilder sb = new StringBuilder(55);
        sb.append("Adapter called onAdFailedToLoad with error. ");
        sb.append(i);
        zzqa.d(sb.toString());
        try {
            this.zzLt.onAdFailedToLoad(i);
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdFailedToLoad.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdFailedToLoad(MediationInterstitialAdapter mediationInterstitialAdapter, int i) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdFailedToLoad must be called on the main UI thread.");
        StringBuilder sb = new StringBuilder(55);
        sb.append("Adapter called onAdFailedToLoad with error ");
        sb.append(i);
        sb.append(".");
        zzqa.d(sb.toString());
        try {
            this.zzLt.onAdFailedToLoad(i);
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdFailedToLoad.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public void onAdFailedToLoad(MediationNativeAdapter mediationNativeAdapter, int i) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdFailedToLoad must be called on the main UI thread.");
        StringBuilder sb = new StringBuilder(55);
        sb.append("Adapter called onAdFailedToLoad with error ");
        sb.append(i);
        sb.append(".");
        zzqa.d(sb.toString());
        try {
            this.zzLt.onAdFailedToLoad(i);
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdFailedToLoad.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdLeftApplication(MediationBannerAdapter mediationBannerAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdLeftApplication must be called on the main UI thread.");
        zzqa.d("Adapter called onAdLeftApplication.");
        try {
            this.zzLt.onAdLeftApplication();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdLeftApplication.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdLeftApplication(MediationInterstitialAdapter mediationInterstitialAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdLeftApplication must be called on the main UI thread.");
        zzqa.d("Adapter called onAdLeftApplication.");
        try {
            this.zzLt.onAdLeftApplication();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdLeftApplication.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public void onAdLeftApplication(MediationNativeAdapter mediationNativeAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdLeftApplication must be called on the main UI thread.");
        zzqa.d("Adapter called onAdLeftApplication.");
        try {
            this.zzLt.onAdLeftApplication();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdLeftApplication.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdLoaded(MediationBannerAdapter mediationBannerAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdLoaded must be called on the main UI thread.");
        zzqa.d("Adapter called onAdLoaded.");
        try {
            this.zzLt.onAdLoaded();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdLoaded.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdLoaded(MediationInterstitialAdapter mediationInterstitialAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdLoaded must be called on the main UI thread.");
        zzqa.d("Adapter called onAdLoaded.");
        try {
            this.zzLt.onAdLoaded();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdLoaded.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public void onAdLoaded(MediationNativeAdapter mediationNativeAdapter, NativeAdMapper nativeAdMapper) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdLoaded must be called on the main UI thread.");
        zzqa.d("Adapter called onAdLoaded.");
        this.zzLu = nativeAdMapper;
        try {
            this.zzLt.onAdLoaded();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdLoaded.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerListener
    public void onAdOpened(MediationBannerAdapter mediationBannerAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdOpened must be called on the main UI thread.");
        zzqa.d("Adapter called onAdOpened.");
        try {
            this.zzLt.onAdOpened();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdOpened.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialListener
    public void onAdOpened(MediationInterstitialAdapter mediationInterstitialAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdOpened must be called on the main UI thread.");
        zzqa.d("Adapter called onAdOpened.");
        try {
            this.zzLt.onAdOpened();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdOpened.", e);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeListener
    public void onAdOpened(MediationNativeAdapter mediationNativeAdapter) {
        com.google.android.gms.common.internal.zzac.zzcU("onAdOpened must be called on the main UI thread.");
        zzqa.d("Adapter called onAdOpened.");
        try {
            this.zzLt.onAdOpened();
        } catch (RemoteException e) {
            zzqa.w("Could not call onAdOpened.", e);
        }
    }

    public NativeAdMapper zzhr() {
        return this.zzLu;
    }
}

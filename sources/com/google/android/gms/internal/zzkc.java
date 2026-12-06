package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.mediation.NativeAppInstallAdMapper;
import com.google.android.gms.ads.mediation.NativeContentAdMapper;
import com.google.android.gms.ads.mediation.OnContextChangedListener;
import com.google.android.gms.ads.reward.mediation.InitializableMediationRewardedVideoAdAdapter;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzjw;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzkc extends zzjw.zza {
    private final MediationAdapter zzLr;
    private zzkd zzLs;

    public zzkc(MediationAdapter mediationAdapter) {
        this.zzLr = mediationAdapter;
    }

    private Bundle zza(String str, zzef zzefVar, String str2) throws RemoteException {
        Bundle bundle;
        String valueOf = String.valueOf(str);
        zzqa.w(valueOf.length() != 0 ? "Server parameters: ".concat(valueOf) : new String("Server parameters: "));
        try {
            Bundle bundle2 = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                bundle = new Bundle();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    bundle.putString(next, jSONObject.getString(next));
                }
            } else {
                bundle = bundle2;
            }
            if (this.zzLr instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (zzefVar != null) {
                    bundle.putInt("tagForChildDirectedTreatment", zzefVar.zzzq);
                }
            }
            return bundle;
        } catch (Throwable th) {
            zzqa.w("Could not get Server Parameters Bundle.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void destroy() throws RemoteException {
        try {
            this.zzLr.onDestroy();
        } catch (Throwable th) {
            zzqa.w("Could not destroy adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public Bundle getInterstitialAdapterInfo() {
        MediationAdapter mediationAdapter = this.zzLr;
        if (mediationAdapter instanceof zzrh) {
            return ((zzrh) mediationAdapter).getInterstitialAdapterInfo();
        }
        String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
        zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a v2 MediationInterstitialAdapter: ".concat(valueOf) : new String("MediationAdapter is not a v2 MediationInterstitialAdapter: "));
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjw
    public IObjectWrapper getView() throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationBannerAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        try {
            return com.google.android.gms.dynamic.zzd.zzJ(((MediationBannerAdapter) mediationAdapter).getBannerView());
        } catch (Throwable th) {
            zzqa.w("Could not get banner view from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public boolean isInitialized() throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationRewardedVideoAdAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationRewardedVideoAdAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Check if adapter is initialized.");
        try {
            return ((MediationRewardedVideoAdAdapter) this.zzLr).isInitialized();
        } catch (Throwable th) {
            zzqa.w("Could not check if adapter is initialized.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void pause() throws RemoteException {
        try {
            this.zzLr.onPause();
        } catch (Throwable th) {
            zzqa.w("Could not pause adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void resume() throws RemoteException {
        try {
            this.zzLr.onResume();
        } catch (Throwable th) {
            zzqa.w("Could not resume adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void showInterstitial() throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationInterstitialAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzLr).showInterstitial();
        } catch (Throwable th) {
            zzqa.w("Could not show interstitial from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void showVideo() throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationRewardedVideoAdAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationRewardedVideoAdAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Show rewarded video ad from adapter.");
        try {
            ((MediationRewardedVideoAdAdapter) this.zzLr).showVideo();
        } catch (Throwable th) {
            zzqa.w("Could not show rewarded video ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzef zzefVar, String str, zzjx zzjxVar) throws RemoteException {
        zza(iObjectWrapper, zzefVar, str, (String) null, zzjxVar);
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzef zzefVar, String str, zzoh zzohVar, String str2) throws RemoteException {
        zzkb zzkbVar;
        Bundle bundle;
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationRewardedVideoAdAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationRewardedVideoAdAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Initialize rewarded video adapter.");
        try {
            MediationRewardedVideoAdAdapter mediationRewardedVideoAdAdapter = (MediationRewardedVideoAdAdapter) this.zzLr;
            Bundle zza = zza(str2, zzefVar, (String) null);
            if (zzefVar != null) {
                zzkb zzkbVar2 = new zzkb(zzefVar.zzzm == -1 ? null : new Date(zzefVar.zzzm), zzefVar.zzzn, zzefVar.zzzo != null ? new HashSet(zzefVar.zzzo) : null, zzefVar.zzzu, zzefVar.zzzp, zzefVar.zzzq, zzefVar.zzzB);
                bundle = zzefVar.zzzw != null ? zzefVar.zzzw.getBundle(mediationRewardedVideoAdAdapter.getClass().getName()) : null;
                zzkbVar = zzkbVar2;
            } else {
                zzkbVar = null;
                bundle = null;
            }
            mediationRewardedVideoAdAdapter.initialize((Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper), zzkbVar, str, new zzoi(zzohVar), zza, bundle);
        } catch (Throwable th) {
            zzqa.w("Could not initialize rewarded video adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzef zzefVar, String str, String str2, zzjx zzjxVar) throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationInterstitialAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Requesting interstitial ad from adapter.");
        try {
            MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) this.zzLr;
            mediationInterstitialAdapter.requestInterstitialAd((Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper), new zzkd(zzjxVar), zza(str, zzefVar, str2), new zzkb(zzefVar.zzzm == -1 ? null : new Date(zzefVar.zzzm), zzefVar.zzzn, zzefVar.zzzo != null ? new HashSet(zzefVar.zzzo) : null, zzefVar.zzzu, zzefVar.zzzp, zzefVar.zzzq, zzefVar.zzzB), zzefVar.zzzw != null ? zzefVar.zzzw.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzqa.w("Could not request interstitial ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzef zzefVar, String str, String str2, zzjx zzjxVar, zzgx zzgxVar, List<String> list) throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationNativeAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationNativeAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationNativeAdapter: "));
            throw new RemoteException();
        }
        try {
            MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) mediationAdapter;
            zzkg zzkgVar = new zzkg(zzefVar.zzzm == -1 ? null : new Date(zzefVar.zzzm), zzefVar.zzzn, zzefVar.zzzo != null ? new HashSet(zzefVar.zzzo) : null, zzefVar.zzzu, zzefVar.zzzp, zzefVar.zzzq, zzgxVar, list, zzefVar.zzzB);
            Bundle bundle = zzefVar.zzzw != null ? zzefVar.zzzw.getBundle(mediationNativeAdapter.getClass().getName()) : null;
            this.zzLs = new zzkd(zzjxVar);
            mediationNativeAdapter.requestNativeAd((Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper), this.zzLs, zza(str, zzefVar, str2), zzkgVar, bundle);
        } catch (Throwable th) {
            zzqa.w("Could not request native ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzej zzejVar, zzef zzefVar, String str, zzjx zzjxVar) throws RemoteException {
        zza(iObjectWrapper, zzejVar, zzefVar, str, null, zzjxVar);
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzej zzejVar, zzef zzefVar, String str, String str2, zzjx zzjxVar) throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationBannerAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Requesting banner ad from adapter.");
        try {
            MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) this.zzLr;
            mediationBannerAdapter.requestBannerAd((Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper), new zzkd(zzjxVar), zza(str, zzefVar, str2), com.google.android.gms.ads.zza.zza(zzejVar.width, zzejVar.height, zzejVar.zzzR), new zzkb(zzefVar.zzzm == -1 ? null : new Date(zzefVar.zzzm), zzefVar.zzzn, zzefVar.zzzo != null ? new HashSet(zzefVar.zzzo) : null, zzefVar.zzzu, zzefVar.zzzp, zzefVar.zzzq, zzefVar.zzzB), zzefVar.zzzw != null ? zzefVar.zzzw.getBundle(mediationBannerAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzqa.w("Could not request banner ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzoh zzohVar, List<String> list) throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof InitializableMediationRewardedVideoAdAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not an InitializableMediationRewardedVideoAdAdapter: ".concat(valueOf) : new String("MediationAdapter is not an InitializableMediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Initialize rewarded video adapter.");
        try {
            InitializableMediationRewardedVideoAdAdapter initializableMediationRewardedVideoAdAdapter = (InitializableMediationRewardedVideoAdAdapter) this.zzLr;
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                arrayList.add(zza(str, (zzef) null, (String) null));
            }
            initializableMediationRewardedVideoAdAdapter.initialize((Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper), new zzoi(zzohVar), arrayList);
        } catch (Throwable th) {
            zzqa.w("Could not initialize rewarded video adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(zzef zzefVar, String str, String str2) throws RemoteException {
        MediationAdapter mediationAdapter = this.zzLr;
        if (!(mediationAdapter instanceof MediationRewardedVideoAdAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationRewardedVideoAdAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationRewardedVideoAdAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Requesting rewarded video ad from adapter.");
        try {
            MediationRewardedVideoAdAdapter mediationRewardedVideoAdAdapter = (MediationRewardedVideoAdAdapter) this.zzLr;
            mediationRewardedVideoAdAdapter.loadAd(new zzkb(zzefVar.zzzm == -1 ? null : new Date(zzefVar.zzzm), zzefVar.zzzn, zzefVar.zzzo != null ? new HashSet(zzefVar.zzzo) : null, zzefVar.zzzu, zzefVar.zzzp, zzefVar.zzzq, zzefVar.zzzB), zza(str, zzefVar, str2), zzefVar.zzzw != null ? zzefVar.zzzw.getBundle(mediationRewardedVideoAdAdapter.getClass().getName()) : null);
        } catch (Throwable th) {
            zzqa.w("Could not load rewarded video ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zzd(zzef zzefVar, String str) throws RemoteException {
        zza(zzefVar, str, (String) null);
    }

    @Override // com.google.android.gms.internal.zzjw
    public zzjz zzhl() {
        NativeAdMapper zzhr = this.zzLs.zzhr();
        if (zzhr instanceof NativeAppInstallAdMapper) {
            return new zzke((NativeAppInstallAdMapper) zzhr);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.zzjw
    public zzka zzhm() {
        NativeAdMapper zzhr = this.zzLs.zzhr();
        if (zzhr instanceof NativeContentAdMapper) {
            return new zzkf((NativeContentAdMapper) zzhr);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.zzjw
    public Bundle zzhn() {
        MediationAdapter mediationAdapter = this.zzLr;
        if (mediationAdapter instanceof zzrg) {
            return ((zzrg) mediationAdapter).zzhn();
        }
        String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
        zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a v2 MediationBannerAdapter: ".concat(valueOf) : new String("MediationAdapter is not a v2 MediationBannerAdapter: "));
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjw
    public Bundle zzho() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjw
    public boolean zzhp() {
        return this.zzLr instanceof InitializableMediationRewardedVideoAdAdapter;
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
        try {
            ((OnContextChangedListener) this.zzLr).onContextChanged((Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper));
        } catch (Throwable th) {
            zzqa.d("Could not inform adapter of changed context", th);
        }
    }
}

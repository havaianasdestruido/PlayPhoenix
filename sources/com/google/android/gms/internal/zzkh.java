package com.google.android.gms.internal;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.ads.mediation.MediationAdapter;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzjw;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzkh<NETWORK_EXTRAS extends NetworkExtras, SERVER_PARAMETERS extends MediationServerParameters> extends zzjw.zza {
    private final MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> zzLx;
    private final NETWORK_EXTRAS zzLy;

    public zzkh(MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> mediationAdapter, NETWORK_EXTRAS network_extras) {
        this.zzLx = mediationAdapter;
        this.zzLy = network_extras;
    }

    private SERVER_PARAMETERS zza(String str, int i, String str2) throws RemoteException {
        HashMap hashMap;
        try {
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                hashMap = new HashMap(jSONObject.length());
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, jSONObject.getString(next));
                }
            } else {
                hashMap = new HashMap(0);
            }
            Class<SERVER_PARAMETERS> serverParametersType = this.zzLx.getServerParametersType();
            if (serverParametersType != null) {
                SERVER_PARAMETERS newInstance = serverParametersType.newInstance();
                newInstance.load(hashMap);
                return newInstance;
            }
            return null;
        } catch (Throwable th) {
            zzqa.w("Could not get MediationServerParameters.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void destroy() throws RemoteException {
        try {
            this.zzLx.destroy();
        } catch (Throwable th) {
            zzqa.w("Could not destroy adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public Bundle getInterstitialAdapterInfo() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjw
    public IObjectWrapper getView() throws RemoteException {
        MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> mediationAdapter = this.zzLx;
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
    public boolean isInitialized() {
        return true;
    }

    @Override // com.google.android.gms.internal.zzjw
    public void pause() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.zzjw
    public void resume() throws RemoteException {
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.zzjw
    public void showInterstitial() throws RemoteException {
        MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> mediationAdapter = this.zzLx;
        if (!(mediationAdapter instanceof MediationInterstitialAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Showing interstitial from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzLx).showInterstitial();
        } catch (Throwable th) {
            zzqa.w("Could not show interstitial from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void showVideo() {
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzef zzefVar, String str, zzjx zzjxVar) throws RemoteException {
        zza(iObjectWrapper, zzefVar, str, (String) null, zzjxVar);
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzef zzefVar, String str, zzoh zzohVar, String str2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzef zzefVar, String str, String str2, zzjx zzjxVar) throws RemoteException {
        MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> mediationAdapter = this.zzLx;
        if (!(mediationAdapter instanceof MediationInterstitialAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationInterstitialAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationInterstitialAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Requesting interstitial ad from adapter.");
        try {
            ((MediationInterstitialAdapter) this.zzLx).requestInterstitialAd(new zzki(zzjxVar), (Activity) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper), zza(str, zzefVar.zzzq, str2), zzkj.zzr(zzefVar), this.zzLy);
        } catch (Throwable th) {
            zzqa.w("Could not request interstitial ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzef zzefVar, String str, String str2, zzjx zzjxVar, zzgx zzgxVar, List<String> list) {
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzej zzejVar, zzef zzefVar, String str, zzjx zzjxVar) throws RemoteException {
        zza(iObjectWrapper, zzejVar, zzefVar, str, null, zzjxVar);
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzej zzejVar, zzef zzefVar, String str, String str2, zzjx zzjxVar) throws RemoteException {
        MediationAdapter<NETWORK_EXTRAS, SERVER_PARAMETERS> mediationAdapter = this.zzLx;
        if (!(mediationAdapter instanceof MediationBannerAdapter)) {
            String valueOf = String.valueOf(mediationAdapter.getClass().getCanonicalName());
            zzqa.w(valueOf.length() != 0 ? "MediationAdapter is not a MediationBannerAdapter: ".concat(valueOf) : new String("MediationAdapter is not a MediationBannerAdapter: "));
            throw new RemoteException();
        }
        zzqa.d("Requesting banner ad from adapter.");
        try {
            ((MediationBannerAdapter) this.zzLx).requestBannerAd(new zzki(zzjxVar), (Activity) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper), zza(str, zzefVar.zzzq, str2), zzkj.zzc(zzejVar), zzkj.zzr(zzefVar), this.zzLy);
        } catch (Throwable th) {
            zzqa.w("Could not request banner ad from adapter.", th);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(IObjectWrapper iObjectWrapper, zzoh zzohVar, List<String> list) {
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zza(zzef zzefVar, String str, String str2) {
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zzd(zzef zzefVar, String str) {
    }

    @Override // com.google.android.gms.internal.zzjw
    public zzjz zzhl() {
        return null;
    }

    @Override // com.google.android.gms.internal.zzjw
    public zzka zzhm() {
        return null;
    }

    @Override // com.google.android.gms.internal.zzjw
    public Bundle zzhn() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjw
    public Bundle zzho() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.zzjw
    public boolean zzhp() {
        return false;
    }

    @Override // com.google.android.gms.internal.zzjw
    public void zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
    }
}

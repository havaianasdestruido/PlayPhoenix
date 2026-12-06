package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.Window;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzdb;
import com.google.android.gms.internal.zzef;
import com.google.android.gms.internal.zzej;
import com.google.android.gms.internal.zzgg;
import com.google.android.gms.internal.zzic;
import com.google.android.gms.internal.zzii;
import com.google.android.gms.internal.zzjl;
import com.google.android.gms.internal.zzjm;
import com.google.android.gms.internal.zzjv;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzmi;
import com.google.android.gms.internal.zzmy;
import com.google.android.gms.internal.zzoj;
import com.google.android.gms.internal.zzoo;
import com.google.android.gms.internal.zzoq;
import com.google.android.gms.internal.zzow;
import com.google.android.gms.internal.zzpe;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpj;
import com.google.android.gms.internal.zzqc;
import com.google.android.gms.internal.zzqr;
import com.google.android.gms.internal.zzqs;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzm extends zzc implements zzic, zzii.zza {
    protected transient boolean zztU;
    private int zztV;
    private boolean zztW;
    private float zztX;
    private final zzoq zztY;

    @zzlz
    /* loaded from: classes.dex */
    private class zza extends zzpe {
        private final int zzua;

        public zza(int i) {
            this.zzua = i;
        }

        @Override // com.google.android.gms.internal.zzpe
        public void onStop() {
        }

        @Override // com.google.android.gms.internal.zzpe
        public void zzcz() {
            zzn zznVar = new zzn(zzm.this.zzsL.zzud, zzm.this.zzcw(), zzm.this.zztW, zzm.this.zztX, zzm.this.zzsL.zzud ? this.zzua : -1);
            int requestedOrientation = zzm.this.zzsL.zzvL.zzNu.getRequestedOrientation();
            if (requestedOrientation == -1) {
                requestedOrientation = zzm.this.zzsL.zzvL.orientation;
            }
            zzm zzmVar = zzm.this;
            final AdOverlayInfoParcel adOverlayInfoParcel = new AdOverlayInfoParcel(zzmVar, zzmVar, zzmVar, zzmVar.zzsL.zzvL.zzNu, requestedOrientation, zzm.this.zzsL.zzvG, zzm.this.zzsL.zzvL.zzSe, zznVar);
            zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.zzm.zza.1
                @Override // java.lang.Runnable
                public void run() {
                    zzw.zzcV().zza(zzm.this.zzsL.zzqm, adOverlayInfoParcel);
                }
            });
        }
    }

    public zzm(Context context, zzej zzejVar, String str, zzjv zzjvVar, zzqc zzqcVar, zze zzeVar) {
        super(context, zzejVar, str, zzjvVar, zzqcVar, zzeVar);
        this.zztV = -1;
        this.zztU = false;
        this.zztY = zzw.zzdw().zzjZ() ? new zzoq(context, str) : null;
    }

    static zzow.zza zzc(zzow.zza zzaVar) {
        try {
            String jSONObject = zzmy.zzb(zzaVar.zzVU).toString();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pubid", zzaVar.zzSU.zzvE);
            zzjl zzjlVar = new zzjl(jSONObject, null, Collections.singletonList("com.google.ads.mediation.admob.AdMobAdapter"), null, null, Collections.emptyList(), Collections.emptyList(), jSONObject2.toString(), null, Collections.emptyList(), Collections.emptyList(), null, null, null, null, null, Collections.emptyList());
            zzmi zzmiVar = zzaVar.zzVU;
            zzjm zzjmVar = new zzjm(Collections.singletonList(zzjlVar), Flags.zzDU.get().longValue(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), zzmiVar.zzKx, zzmiVar.zzKy, "", -1L, 0, 1, null, 0, -1, -1L, false);
            return new zzow.zza(zzaVar.zzSU, new zzmi(zzaVar.zzSU, zzmiVar.zzNw, zzmiVar.body, Collections.emptyList(), Collections.emptyList(), zzmiVar.zzRY, true, zzmiVar.zzSa, Collections.emptyList(), zzmiVar.zzKA, zzmiVar.orientation, zzmiVar.zzSc, zzmiVar.zzSd, zzmiVar.zzSe, zzmiVar.zzSf, zzmiVar.zzSg, null, zzmiVar.zzSi, zzmiVar.zzzU, zzmiVar.zzRs, zzmiVar.zzSj, zzmiVar.zzSk, zzmiVar.zzSn, zzmiVar.zzzV, zzmiVar.zzzW, null, Collections.emptyList(), Collections.emptyList(), zzmiVar.zzSr, zzmiVar.zzSs, zzmiVar.zzRH, zzmiVar.zzRI, zzmiVar.zzKx, zzmiVar.zzKy, zzmiVar.zzSt, null, zzmiVar.zzSv, zzmiVar.zzSw, zzmiVar.zzRT), zzjmVar, zzaVar.zzvK, zzaVar.errorCode, zzaVar.zzVO, zzaVar.zzVP, null);
        } catch (JSONException e) {
            zzpf.e("Unable to generate ad state for an interstitial ad with pooling.", e);
            return zzaVar;
        }
    }

    private void zzd(Bundle bundle) {
        zzw.zzcX().zzb(this.zzsL.zzqm, this.zzsL.zzvG.zzaZ, "gmob-apps", bundle, false);
    }

    @Override // com.google.android.gms.ads.internal.zzb, com.google.android.gms.internal.zzew
    public void showInterstitial() {
        String str;
        zzac.zzcU("showInterstitial must be called on the main UI thread.");
        if (this.zzsL.zzvL == null) {
            str = "The interstitial has not loaded.";
        } else {
            if (Flags.zzDF.get().booleanValue()) {
                String packageName = (this.zzsL.zzqm.getApplicationContext() != null ? this.zzsL.zzqm.getApplicationContext() : this.zzsL.zzqm).getPackageName();
                if (!this.zztU) {
                    zzpf.w("It is not recommended to show an interstitial before onAdLoaded completes.");
                    Bundle bundle = new Bundle();
                    bundle.putString("appid", packageName);
                    bundle.putString("action", "show_interstitial_before_load_finish");
                    zzd(bundle);
                }
                if (!zzw.zzcX().zzP(this.zzsL.zzqm)) {
                    zzpf.w("It is not recommended to show an interstitial when app is not in foreground.");
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("appid", packageName);
                    bundle2.putString("action", "show_interstitial_app_not_in_foreground");
                    zzd(bundle2);
                }
            }
            if (this.zzsL.zzdC()) {
                return;
            }
            if (this.zzsL.zzvL.zzRZ && this.zzsL.zzvL.zzKY != null) {
                try {
                    this.zzsL.zzvL.zzKY.showInterstitial();
                    return;
                } catch (RemoteException e) {
                    zzpf.w("Could not show interstitial.", e);
                    zzcx();
                    return;
                }
            } else if (this.zzsL.zzvL.zzNu == null) {
                str = "The interstitial failed to load.";
            } else if (!this.zzsL.zzvL.zzNu.zzlE()) {
                this.zzsL.zzvL.zzNu.zzK(true);
                if (this.zzsL.zzvL.zzVI != null) {
                    this.zzsN.zza(this.zzsL.zzvK, this.zzsL.zzvL);
                }
                com.google.android.gms.common.util.zzt.zzAR();
                final zzow zzowVar = this.zzsL.zzvL;
                if (zzowVar.zzdO()) {
                    new zzdb(this.zzsL.zzqm, zzowVar.zzNu.getView()).zza(zzowVar.zzNu);
                } else {
                    zzowVar.zzNu.zzlA().zza(new zzqs.zzc() { // from class: com.google.android.gms.ads.internal.zzm.1
                        @Override // com.google.android.gms.internal.zzqs.zzc
                        public void zzcq() {
                            new zzdb(zzm.this.zzsL.zzqm, zzowVar.zzNu.getView()).zza(zzowVar.zzNu);
                        }
                    });
                }
                Bitmap zzQ = this.zzsL.zzud ? zzw.zzcX().zzQ(this.zzsL.zzqm) : null;
                this.zztV = zzw.zzds().zzb(zzQ);
                if (Flags.zzEf.get().booleanValue() && zzQ != null) {
                    new zza(this.zztV).zziV();
                    return;
                }
                zzn zznVar = new zzn(this.zzsL.zzud, zzcw(), false, 0.0f, -1);
                int requestedOrientation = this.zzsL.zzvL.zzNu.getRequestedOrientation();
                if (requestedOrientation == -1) {
                    requestedOrientation = this.zzsL.zzvL.orientation;
                }
                zzw.zzcV().zza(this.zzsL.zzqm, new AdOverlayInfoParcel(this, this, this, this.zzsL.zzvL.zzNu, requestedOrientation, this.zzsL.zzvG, this.zzsL.zzvL.zzSe, zznVar));
                return;
            } else {
                str = "The interstitial is already showing.";
            }
        }
        zzpf.w(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.ads.internal.zzc
    public zzqr zza(zzow.zza zzaVar, zzf zzfVar, zzoo zzooVar) {
        zzqr zza2 = zzw.zzcY().zza(this.zzsL.zzqm, this.zzsL.zzvK, false, false, this.zzsL.zzvF, this.zzsL.zzvG, this.zzsG, this, this.zzsO);
        zza2.zzlA().zza(this, null, this, this, Flags.zzCL.get().booleanValue(), this, this, zzfVar, null, zzooVar);
        zza(zza2);
        zza2.zzbf(zzaVar.zzSU.zzRx);
        zzii.zza(zza2, this);
        return zza2;
    }

    @Override // com.google.android.gms.ads.internal.zzc, com.google.android.gms.ads.internal.zza
    public void zza(zzow.zza zzaVar, zzgg zzggVar) {
        if (!Flags.zzDp.get().booleanValue()) {
            super.zza(zzaVar, zzggVar);
        } else if (zzaVar.errorCode != -2) {
            super.zza(zzaVar, zzggVar);
        } else {
            Bundle bundle = zzaVar.zzSU.zzRk.zzzw.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
            boolean z = bundle == null || !bundle.containsKey("gw");
            boolean z2 = true ^ zzaVar.zzVU.zzRZ;
            if (z && z2) {
                this.zzsL.zzvM = zzc(zzaVar);
            }
            super.zza(this.zzsL.zzvM, zzggVar);
        }
    }

    @Override // com.google.android.gms.internal.zzic
    public void zza(boolean z, float f) {
        this.zztW = z;
        this.zztX = f;
    }

    @Override // com.google.android.gms.ads.internal.zzb, com.google.android.gms.ads.internal.zza
    public boolean zza(zzef zzefVar, zzgg zzggVar) {
        if (this.zzsL.zzvL != null) {
            zzpf.w("An interstitial is already loading. Aborting.");
            return false;
        }
        return super.zza(zzefVar, zzggVar);
    }

    @Override // com.google.android.gms.ads.internal.zzb
    protected boolean zza(zzef zzefVar, zzow zzowVar, boolean z) {
        if (this.zzsL.zzdB() && zzowVar.zzNu != null) {
            zzw.zzcZ().zzl(zzowVar.zzNu);
        }
        return this.zzsK.zzcJ();
    }

    @Override // com.google.android.gms.ads.internal.zzc, com.google.android.gms.ads.internal.zzb, com.google.android.gms.ads.internal.zza
    public boolean zza(zzow zzowVar, zzow zzowVar2) {
        if (super.zza(zzowVar, zzowVar2)) {
            if (this.zzsL.zzdB() || this.zzsL.zzwg == null || zzowVar2.zzVI == null) {
                return true;
            }
            this.zzsN.zza(this.zzsL.zzvK, zzowVar2, this.zzsL.zzwg);
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzii.zza
    public void zzb(zzoj zzojVar) {
        if (this.zzsL.zzvL != null) {
            if (this.zzsL.zzvL.zzSq != null) {
                zzw.zzcX().zza(this.zzsL.zzqm, this.zzsL.zzvG.zzaZ, this.zzsL.zzvL.zzSq);
            }
            if (this.zzsL.zzvL.zzSo != null) {
                zzojVar = this.zzsL.zzvL.zzSo;
            }
        }
        zza(zzojVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.ads.internal.zza
    public void zzbR() {
        zzcx();
        super.zzbR();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.ads.internal.zza
    public void zzbU() {
        super.zzbU();
        this.zztU = true;
    }

    @Override // com.google.android.gms.ads.internal.zzb, com.google.android.gms.ads.internal.overlay.zzh
    public void zzbY() {
        super.zzbY();
        if (zzw.zzdw().zzjZ()) {
            this.zztY.zzC(false);
        }
    }

    @Override // com.google.android.gms.ads.internal.zzb, com.google.android.gms.ads.internal.overlay.zzh
    public void zzbZ() {
        zzqs zzlA;
        recordImpression();
        super.zzbZ();
        if (this.zzsL.zzvL != null && this.zzsL.zzvL.zzNu != null && (zzlA = this.zzsL.zzvL.zzNu.zzlA()) != null) {
            zzlA.zzlY();
        }
        if (zzw.zzdw().zzjZ()) {
            zzw.zzdw().zza(this.zzsL.zzqm, this.zzsL.zzvE, zzw.zzdw().zzC(this.zzsL.zzqm));
            this.zztY.zzC(true);
        }
    }

    protected boolean zzcw() {
        Window window;
        if (!(this.zzsL.zzqm instanceof Activity) || (window = ((Activity) this.zzsL.zzqm).getWindow()) == null || window.getDecorView() == null) {
            return false;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        window.getDecorView().getGlobalVisibleRect(rect, null);
        window.getDecorView().getWindowVisibleDisplayFrame(rect2);
        return (rect.bottom == 0 || rect2.bottom == 0 || rect.top != rect2.top) ? false : true;
    }

    public void zzcx() {
        zzw.zzds().zzb(Integer.valueOf(this.zztV));
        if (this.zzsL.zzdB()) {
            this.zzsL.zzdy();
            this.zzsL.zzvL = null;
            this.zzsL.zzud = false;
            this.zztU = false;
        }
    }

    @Override // com.google.android.gms.internal.zzii.zza
    public void zzcy() {
        if (this.zzsL.zzvL != null && this.zzsL.zzvL.zzVN != null) {
            zzw.zzcX().zza(this.zzsL.zzqm, this.zzsL.zzvG.zzaZ, this.zzsL.zzvL.zzVN);
        }
        zzbV();
    }

    @Override // com.google.android.gms.internal.zzic
    public void zzg(boolean z) {
        this.zzsL.zzud = z;
    }
}

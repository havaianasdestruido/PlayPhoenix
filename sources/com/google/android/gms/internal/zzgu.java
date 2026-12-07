package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzgv;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzgu extends zzgw {
    private boolean zzGA;
    private zzjz zzGw;
    private zzka zzGx;
    private final com.google.android.gms.ads.internal.zzs zzGy;
    private zzgv zzGz;
    private Object zzrU;

    private zzgu(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar, zzgv.zza zzaVar) {
        super(context, zzsVar, null, zzawVar, null, zzaVar, null, null);
        this.zzGA = false;
        this.zzrU = new Object();
        this.zzGy = zzsVar;
    }

    public zzgu(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar, zzjz zzjzVar, zzgv.zza zzaVar) {
        this(context, zzsVar, zzawVar, zzaVar);
        this.zzGw = zzjzVar;
    }

    public zzgu(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar, zzka zzkaVar, zzgv.zza zzaVar) {
        this(context, zzsVar, zzawVar, zzaVar);
        this.zzGx = zzkaVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x002c -> B:20:0x002d). Please submit an issue!!! */
    @Override // com.google.android.gms.internal.zzgw, com.google.android.gms.internal.zzgv
    public View zza(View.OnClickListener onClickListener, boolean z) {
        IObjectWrapper iObjectWrapper;
        synchronized (this.zzrU){
            if (this.zzGz != null) {
                return this.zzGz.zza(onClickListener, z);
            }
            {
            }
                // zzpf.w("Failed to call getAdChoicesContent", e);
            // }
            if (this.zzGw != null) {
                try {
                    iObjectWrapper = this.zzGw.zzhq();
                } catch (Exception e2) {
                }
            } else {
                if (this.zzGx != null) {
                    try {
                        iObjectWrapper = this.zzGx.zzhq();
                    } catch (Exception e2) {
                    }
                }
                iObjectWrapper = null;
            }
            if (iObjectWrapper != null) {
                return (View) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper);
            }
            return null;
        }
    }

    @Override // com.google.android.gms.internal.zzgw
    public void zza(View view, Map<String, WeakReference<View>> map, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        synchronized (this.zzrU) {
            this.zzGA = true;
            try {
                if (this.zzGw != null) {
                    this.zzGw.zzm(com.google.android.gms.dynamic.zzd.zzJ(view));
                } else if (this.zzGx != null) {
                    this.zzGx.zzm(com.google.android.gms.dynamic.zzd.zzJ(view));
                }
            } catch (RemoteException e) {
                zzpf.w("Failed to call prepareAd", e);
            }
            this.zzGA = false;
        }
    }

    @Override // com.google.android.gms.internal.zzgw, com.google.android.gms.internal.zzgv
    public void zza(View view, Map<String, WeakReference<View>> map, JSONObject jSONObject, View view2) {
        com.google.android.gms.common.internal.zzac.zzcU("performClick must be called on the main UI thread.");
        synchronized (this.zzrU) {
            if (this.zzGz != null) {
                this.zzGz.zza(view, map, jSONObject, view2);
                this.zzGy.onAdClicked();
            } else {
                try {
                    if (this.zzGw != null && !this.zzGw.getOverrideClickHandling()) {
                        this.zzGw.zzl(com.google.android.gms.dynamic.zzd.zzJ(view));
                        this.zzGy.onAdClicked();
                    }
                    if (this.zzGx != null && !this.zzGx.getOverrideClickHandling()) {
                        this.zzGx.zzl(com.google.android.gms.dynamic.zzd.zzJ(view));
                        this.zzGy.onAdClicked();
                    }
                } catch (RemoteException e) {
                    zzpf.w("Failed to call performClick", e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.zzgw, com.google.android.gms.internal.zzgv
    public void zzb(View view, Map<String, WeakReference<View>> map) {
        com.google.android.gms.ads.internal.zzs zzsVar = null;
        com.google.android.gms.common.internal.zzac.zzcU("recordImpression must be called on the main UI thread.");
        synchronized (this.zzrU) {
            zzq(true);
            if (this.zzGz != null) {
                this.zzGz.zzb(view, map);
                this.zzGy.recordImpression();
            } else {
                try {
                    if (this.zzGw != null && !this.zzGw.getOverrideImpressionRecording()) {
                        this.zzGw.recordImpression();
                        zzsVar = this.zzGy;
                    } else if (this.zzGx != null && !this.zzGx.getOverrideImpressionRecording()) {
                        this.zzGx.recordImpression();
                        zzsVar = this.zzGy;
                    }
                    zzsVar.recordImpression();
                } catch (RemoteException e) {
                    zzpf.w("Failed to call recordImpression", e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.zzgw, com.google.android.gms.internal.zzgv
    public void zzc(View view, Map<String, WeakReference<View>> map) {
        synchronized (this.zzrU) {
            try {
                if (this.zzGw != null) {
                    this.zzGw.zzn(com.google.android.gms.dynamic.zzd.zzJ(view));
                } else if (this.zzGx != null) {
                    this.zzGx.zzn(com.google.android.gms.dynamic.zzd.zzJ(view));
                }
            } catch (RemoteException e) {
                zzpf.w("Failed to call untrackView", e);
            }
        }
    }

    public void zzc(zzgv zzgvVar) {
        synchronized (this.zzrU) {
            this.zzGz = zzgvVar;
        }
    }

    @Override // com.google.android.gms.internal.zzgw, com.google.android.gms.internal.zzgv
    public boolean zzgh() {
        synchronized (this.zzrU) {
            if (this.zzGz != null) {
                return this.zzGz.zzgh();
            }
            return this.zzGy.zzcI();
        }
    }

    public boolean zzgi() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzGA;
        }
        return z;
    }

    public zzgv zzgj() {
        zzgv zzgvVar;
        synchronized (this.zzrU) {
            zzgvVar = this.zzGz;
        }
        return zzgvVar;
    }

    @Override // com.google.android.gms.internal.zzgw
    public zzqr zzgk() {
        return null;
    }
}

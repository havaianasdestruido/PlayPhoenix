package com.google.android.gms.ads.internal;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzfb;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzny;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpm;
import com.google.android.gms.internal.zzqc;

@zzlz
/* loaded from: classes.dex */
public class zzq extends zzfb.zza {
    private static final Object zzuq = new Object();
    private static zzq zzur;
    private final Context mContext;
    private boolean zzut;
    private zzqc zzuv;
    private final Object zzrU = new Object();
    private float zzuu = -1.0f;
    private boolean zzus = false;

    zzq(Context context, zzqc zzqcVar) {
        this.mContext = context;
        this.zzuv = zzqcVar;
    }

    public static zzq zza(Context context, zzqc zzqcVar) {
        zzq zzqVar;
        synchronized (zzuq) {
            if (zzur == null) {
                zzur = new zzq(context.getApplicationContext(), zzqcVar);
            }
            zzqVar = zzur;
        }
        return zzqVar;
    }

    public static zzq zzcA() {
        zzq zzqVar;
        synchronized (zzuq) {
            zzqVar = zzur;
        }
        return zzqVar;
    }

    @Override // com.google.android.gms.internal.zzfb
    public void initialize() {
        synchronized (zzuq) {
            if (this.zzus) {
                zzpf.w("Mobile ads is initialized already.");
                return;
            }
            this.zzus = true;
            Flags.initialize(this.mContext);
            zzw.zzdb().zzc(this.mContext, this.zzuv);
            zzw.zzdc().initialize(this.mContext);
        }
    }

    @Override // com.google.android.gms.internal.zzfb
    public void setAppMuted(boolean z) {
        synchronized (this.zzrU) {
            this.zzut = z;
        }
    }

    @Override // com.google.android.gms.internal.zzfb
    public void setAppVolume(float f) {
        synchronized (this.zzrU) {
            this.zzuu = f;
        }
    }

    @Override // com.google.android.gms.internal.zzfb
    public void zzb(IObjectWrapper iObjectWrapper, String str) {
        if (iObjectWrapper == null) {
            zzpf.e("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper);
        if (context == null) {
            zzpf.e("Context is null. Failed to open debug menu.");
            return;
        }
        zzpm zzh = zzh(context);
        zzh.setAdUnitId(str);
        zzh.zzaZ(this.zzuv.zzaZ);
        zzh.showDialog();
    }

    @Override // com.google.android.gms.internal.zzfb
    public void zzc(String str, IObjectWrapper iObjectWrapper) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Flags.initialize(this.mContext);
        boolean booleanValue = Flags.zzEO.get().booleanValue() | Flags.zzDa.get().booleanValue();
        Runnable runnable = null;
        if (Flags.zzDa.get().booleanValue()) {
            booleanValue = true;
            final Runnable runnable2 = (Runnable) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper);
            runnable = new Runnable() { // from class: com.google.android.gms.ads.internal.zzq.1
                @Override // java.lang.Runnable
                public void run() {
                    zzw.zzcX().runOnUiThread(new Runnable() { // from class: com.google.android.gms.ads.internal.zzq.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            zzny.zza(zzq.this.mContext, runnable2);
                        }
                    });
                }
            };
        }
        if (booleanValue) {
            zzw.zzdt().zza(this.mContext, this.zzuv, str, runnable);
        }
    }

    public float zzcB() {
        float f;
        synchronized (this.zzrU) {
            f = this.zzuu;
        }
        return f;
    }

    public boolean zzcC() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzuu >= 0.0f;
        }
        return z;
    }

    public boolean zzcD() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzut;
        }
        return z;
    }

    zzpm zzh(Context context) {
        return new zzpm(context);
    }

    @Override // com.google.android.gms.internal.zzfb
    public void zzx(String str) {
        Flags.initialize(this.mContext);
        if (TextUtils.isEmpty(str) || !Flags.zzEO.get().booleanValue()) {
            return;
        }
        zzw.zzdt().zza(this.mContext, this.zzuv, str, (Runnable) null);
    }
}

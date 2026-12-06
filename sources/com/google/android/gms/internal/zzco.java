package com.google.android.gms.internal;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzcq;

@zzlz
/* loaded from: classes.dex */
public final class zzco extends zzcq.zza {
    private final zzav zzrZ;
    private final zzaw zzsa;
    private final zzat zzsb;
    private boolean zzsc = false;

    public zzco(String str, Context context, boolean z) {
        this.zzrZ = zzav.zza(str, context, z);
        this.zzsa = new zzaw(this.zzrZ);
        this.zzsb = z ? null : zzat.zzc(context);
    }

    private IObjectWrapper zza(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, boolean z) {
        try {
            Uri uri = (Uri) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper);
            Context context = (Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper2);
            return com.google.android.gms.dynamic.zzd.zzJ(z ? this.zzsa.zza(uri, context) : this.zzsa.zzb(uri, context));
        } catch (zzax e) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.zzcq
    public String getSignalsUrlKey() {
        return "ms";
    }

    @Override // com.google.android.gms.internal.zzcq
    public void setAdSenseDomainAndPath(String str, String str2) {
        this.zzsa.setAdSenseDomainAndPath(str, str2);
    }

    @Override // com.google.android.gms.internal.zzcq
    public void setGoogleAdUrlSuffixes(String str) {
        this.zzsa.setGoogleAdUrlSuffixes(str);
    }

    @Override // com.google.android.gms.internal.zzcq
    public IObjectWrapper zza(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        return zza(iObjectWrapper, iObjectWrapper2, true);
    }

    @Override // com.google.android.gms.internal.zzcq
    public String zza(IObjectWrapper iObjectWrapper, String str) {
        return this.zzrZ.zzb((Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper), str);
    }

    @Override // com.google.android.gms.internal.zzcq
    public String zza(IObjectWrapper iObjectWrapper, byte[] bArr) {
        Context context = (Context) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper);
        String zza = this.zzrZ.zza(context, bArr);
        zzat zzatVar = this.zzsb;
        if (zzatVar == null || !this.zzsc) {
            return zza;
        }
        String zza2 = this.zzsb.zza(zza, zzatVar.zza(context, bArr));
        this.zzsc = false;
        return zza2;
    }

    @Override // com.google.android.gms.internal.zzcq
    public boolean zza(IObjectWrapper iObjectWrapper) {
        return this.zzsa.zza((Uri) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.zzcq
    public IObjectWrapper zzb(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        return zza(iObjectWrapper, iObjectWrapper2, false);
    }

    @Override // com.google.android.gms.internal.zzcq
    public boolean zzb(IObjectWrapper iObjectWrapper) {
        return this.zzsa.isGoogleAdUrl((Uri) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.zzcq
    public boolean zzb(String str, boolean z) {
        if (this.zzsb == null) {
            return false;
        }
        this.zzsb.setAdvertisingIdInfo(new AdvertisingIdClient.Info(str, z));
        this.zzsc = true;
        return true;
    }

    @Override // com.google.android.gms.internal.zzcq
    public String zzc(IObjectWrapper iObjectWrapper) {
        return zza(iObjectWrapper, (byte[]) null);
    }

    @Override // com.google.android.gms.internal.zzcq
    public void zzd(IObjectWrapper iObjectWrapper) {
        this.zzsa.addTouchEvent((MotionEvent) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper));
    }
}

package com.google.android.gms.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.AdSize;

@zzlz
/* loaded from: classes.dex */
public class zzej extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzej> CREATOR = new zzek();
    public final int height;
    public final int heightPixels;
    public final int width;
    public final int widthPixels;
    public final String zzzR;
    public final boolean zzzS;
    public final zzej[] zzzT;
    public final boolean zzzU;
    public final boolean zzzV;
    public boolean zzzW;

    public zzej() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false);
    }

    public zzej(Context context, AdSize adSize) {
        this(context, new AdSize[]{adSize});
    }

    public zzej(Context context, AdSize[] adSizeArr) {
        int height;
        int i;
        String sb;
        AdSize adSize = adSizeArr[0];
        this.zzzS = false;
        boolean isFluid = adSize.isFluid();
        this.zzzV = isFluid;
        if (isFluid) {
            this.width = AdSize.BANNER.getWidth();
            height = AdSize.BANNER.getHeight();
        } else {
            this.width = adSize.getWidth();
            height = adSize.getHeight();
        }
        this.height = height;
        boolean z = this.width == -1;
        boolean z2 = this.height == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z) {
            this.widthPixels = (zzeo.zzfd().zzah(context) && zzeo.zzfd().zzai(context)) ? zza(displayMetrics) - zzeo.zzfd().zzaj(context) : zza(displayMetrics);
            double d = this.widthPixels / displayMetrics.density;
            i = (int) d;
            double d2 = i;
            Double.isNaN(d);
            Double.isNaN(d2);
            if (d - d2 >= 0.01d) {
                i++;
            }
        } else {
            i = this.width;
            this.widthPixels = zzeo.zzfd().zza(displayMetrics, this.width);
        }
        int zzc = z2 ? zzc(displayMetrics) : this.height;
        this.heightPixels = zzeo.zzfd().zza(displayMetrics, zzc);
        if (z || z2) {
            StringBuilder sb2 = new StringBuilder(26);
            sb2.append(i);
            sb2.append("x");
            sb2.append(zzc);
            sb2.append("_as");
            sb = sb2.toString();
        } else {
            sb = this.zzzV ? "320x50_mb" : adSize.toString();
        }
        this.zzzR = sb;
        if (adSizeArr.length > 1) {
            this.zzzT = new zzej[adSizeArr.length];
            for (int i2 = 0; i2 < adSizeArr.length; i2++) {
                this.zzzT[i2] = new zzej(context, adSizeArr[i2]);
            }
        } else {
            this.zzzT = null;
        }
        this.zzzU = false;
        this.zzzW = false;
    }

    public zzej(zzej zzejVar, zzej[] zzejVarArr) {
        this(zzejVar.zzzR, zzejVar.height, zzejVar.heightPixels, zzejVar.zzzS, zzejVar.width, zzejVar.widthPixels, zzejVarArr, zzejVar.zzzU, zzejVar.zzzV, zzejVar.zzzW);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzej(String str, int i, int i2, boolean z, int i3, int i4, zzej[] zzejVarArr, boolean z2, boolean z3, boolean z4) {
        this.zzzR = str;
        this.height = i;
        this.heightPixels = i2;
        this.zzzS = z;
        this.width = i3;
        this.widthPixels = i4;
        this.zzzT = zzejVarArr;
        this.zzzU = z2;
        this.zzzV = z3;
        this.zzzW = z4;
    }

    public static int zza(DisplayMetrics displayMetrics) {
        return displayMetrics.widthPixels;
    }

    public static int zzb(DisplayMetrics displayMetrics) {
        return (int) (zzc(displayMetrics) * displayMetrics.density);
    }

    private static int zzc(DisplayMetrics displayMetrics) {
        int i = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i <= 400) {
            return 32;
        }
        return i <= 720 ? 50 : 90;
    }

    public static zzej zzeO() {
        return new zzej("reward_mb", 0, 0, true, 0, 0, null, false, false, false);
    }

    public static zzej zzk(Context context) {
        return new zzej("320x50_mb", 0, 0, false, 0, 0, null, true, false, false);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzek.zza(this, parcel, i);
    }

    public AdSize zzeP() {
        return com.google.android.gms.ads.zza.zza(this.width, this.height, this.zzzR);
    }

    public void zzl(boolean z) {
        this.zzzW = z;
    }
}

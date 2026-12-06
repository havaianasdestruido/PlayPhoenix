package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzr implements Parcelable.Creator<TileOverlayOptions> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(TileOverlayOptions tileOverlayOptions, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, tileOverlayOptions.zzLM(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, tileOverlayOptions.isVisible());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, tileOverlayOptions.getZIndex());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, tileOverlayOptions.getFadeIn());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, tileOverlayOptions.getTransparency());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzle */
    public TileOverlayOptions createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        IBinder iBinder = null;
        boolean z = false;
        float f = 0.0f;
        boolean z2 = true;
        float f2 = 0.0f;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                iBinder = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
            } else if (zzgg == 3) {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg == 4) {
                f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
            } else if (zzgg == 5) {
                z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg != 6) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                f2 = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new TileOverlayOptions(iBinder, z, f, z2, f2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpC */
    public TileOverlayOptions[] newArray(int i) {
        return new TileOverlayOptions[i];
    }
}

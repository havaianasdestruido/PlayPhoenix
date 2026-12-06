package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.contextmanager.ContextData;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzafc implements Parcelable.Creator<zzafb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzafb zzafbVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzafbVar.zzaYk, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzeo */
    public zzafb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ArrayList arrayList = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            if (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz) != 3) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, ContextData.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzafb(arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzhl */
    public zzafb[] newArray(int i) {
        return new zzafb[i];
    }
}

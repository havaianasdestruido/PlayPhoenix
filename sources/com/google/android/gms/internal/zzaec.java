package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzaed;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzaec implements Parcelable.Creator<zzaed> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzaed zzaedVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzaedVar.zzaXn, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 3, zzaedVar.zzaXo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzaedVar.zzaXp, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzed */
    public zzaed createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ArrayList arrayList = null;
        ArrayList<String> arrayList2 = null;
        zzaeu zzaeuVar = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzaed.zza.CREATOR);
            } else if (zzgg == 3) {
                arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                zzaeuVar = (zzaeu) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzaeu.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzaed(arrayList, arrayList2, zzaeuVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgX */
    public zzaed[] newArray(int i) {
        return new zzaed[i];
    }
}

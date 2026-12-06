package com.google.android.gms.search.global;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.global.SetIncludeInGlobalSearchCall;

/* loaded from: classes.dex */
public class zzl implements Parcelable.Creator<SetIncludeInGlobalSearchCall.Response> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(SetIncludeInGlobalSearchCall.Response response, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) response.status, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzqd */
    public SetIncludeInGlobalSearchCall.Response createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Status status = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            if (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz) != 1) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                status = (Status) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Status.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new SetIncludeInGlobalSearchCall.Response(status);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvk */
    public SetIncludeInGlobalSearchCall.Response[] newArray(int i) {
        return new SetIncludeInGlobalSearchCall.Response[i];
    }
}

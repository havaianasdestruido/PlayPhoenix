package com.google.android.gms.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzbgm implements Parcelable.Creator<zzbgl> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzbgl zzbglVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzbglVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzbglVar.getAccount(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable[]) zzbglVar.zzWg(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzbglVar.getServerClientId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzqz */
    public zzbgl createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Account account = null;
        int i = 0;
        Scope[] scopeArr = null;
        String str = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Account.CREATOR);
            } else if (zzgg == 3) {
                scopeArr = (Scope[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, Scope.CREATOR);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzbgl(i, account, scopeArr, str);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvH */
    public zzbgl[] newArray(int i) {
        return new zzbgl[i];
    }
}

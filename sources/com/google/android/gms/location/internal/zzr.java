package com.google.android.gms.location.internal;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzr implements Parcelable.Creator<zzq> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzq zzqVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzqVar.zzbEP);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzqVar.zzbEQ, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzqVar.zzKt(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzqVar.mPendingIntent, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzqVar.zzKu(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzqVar.zzKv(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkb */
    public zzq createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        zzo zzoVar = null;
        IBinder iBinder = null;
        PendingIntent pendingIntent = null;
        IBinder iBinder2 = null;
        IBinder iBinder3 = null;
        int i = 1;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            switch (zzb.zzgg(zzdz)) {
                case 1:
                    i = zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    zzoVar = (zzo) zzb.zza(parcel, zzdz, zzo.CREATOR);
                    break;
                case 3:
                    iBinder = zzb.zzr(parcel, zzdz);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) zzb.zza(parcel, zzdz, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinder2 = zzb.zzr(parcel, zzdz);
                    break;
                case 6:
                    iBinder3 = zzb.zzr(parcel, zzdz);
                    break;
                default:
                    zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzq(i, zzoVar, iBinder, pendingIntent, iBinder2, iBinder3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzon */
    public zzq[] newArray(int i) {
        return new zzq[i];
    }
}

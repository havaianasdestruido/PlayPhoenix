package com.google.android.gms.location.internal;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzu implements Parcelable.Creator<zzt> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzt zztVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zztVar.getRequestId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zztVar.getExpirationTime());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zztVar.zzKw());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zztVar.getLatitude());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zztVar.getLongitude());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zztVar.getRadius());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zztVar.getTransitionTypes());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zztVar.zzKx());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zztVar.zzKy());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkd */
    public zzt createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        double d = 0.0d;
        double d2 = 0.0d;
        String str = null;
        long j = 0;
        int i = 0;
        short s = 0;
        float f = 0.0f;
        int i2 = 0;
        int i3 = -1;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            switch (zzb.zzgg(zzdz)) {
                case 1:
                    str = zzb.zzq(parcel, zzdz);
                    break;
                case 2:
                    j = zzb.zzi(parcel, zzdz);
                    break;
                case 3:
                    s = zzb.zzf(parcel, zzdz);
                    break;
                case 4:
                    d = zzb.zzn(parcel, zzdz);
                    break;
                case 5:
                    d2 = zzb.zzn(parcel, zzdz);
                    break;
                case 6:
                    f = zzb.zzl(parcel, zzdz);
                    break;
                case 7:
                    i = zzb.zzg(parcel, zzdz);
                    break;
                case 8:
                    i2 = zzb.zzg(parcel, zzdz);
                    break;
                case 9:
                    i3 = zzb.zzg(parcel, zzdz);
                    break;
                default:
                    zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzt(str, i, s, d, d2, f, j, i2, i3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzor */
    public zzt[] newArray(int i) {
        return new zzt[i];
    }
}

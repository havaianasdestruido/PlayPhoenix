package com.google.android.gms.plus.service.v2whitelisted.models;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.plus.service.v2whitelisted.models.zzc;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzf implements Parcelable.Creator<zzc.zza.C0152zza> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzc.zza.C0152zza c0152zza, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = c0152zza.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, c0152zza.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, c0152zza.zzciT);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, c0152zza.zzciU);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) c0152zza.zzciV, i, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) c0152zza.zzciW, i, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznR */
    public zzc.zza.C0152zza createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        zzc.zza.C0152zza.C0153zza c0153zza = null;
        zzc.zza.C0152zza.zzb zzbVar = null;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            int i2 = 1;
            if (zzgg != 1) {
                i2 = 2;
                if (zzgg != 2) {
                    i2 = 3;
                    if (zzgg != 3) {
                        i2 = 4;
                        if (zzgg != 4) {
                            i2 = 5;
                            if (zzgg != 5) {
                                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                            } else {
                                zzbVar = (zzc.zza.C0152zza.zzb) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzc.zza.C0152zza.zzb.CREATOR);
                            }
                        } else {
                            c0153zza = (zzc.zza.C0152zza.C0153zza) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzc.zza.C0152zza.C0153zza.CREATOR);
                        }
                    } else {
                        z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    }
                } else {
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
            hashSet.add(Integer.valueOf(i2));
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzc.zza.C0152zza(hashSet, i, z, z2, c0153zza, zzbVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzsW */
    public zzc.zza.C0152zza[] newArray(int i) {
        return new zzc.zza.C0152zza[i];
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class InterfaceC0020zzf extends ExtendableMessageNano<InterfaceC0020zzf> {
        public InterfaceC0020zzf clear() {
            return this;
        }

        @Override
        public InterfaceC0020zzf mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}

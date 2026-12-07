package com.google.android.gms.people.protomodel;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<zzb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzb zzbVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzbVar.getDeviceId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzbVar.getSourceStats(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzbVar.getDeviceDisplayName(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzbVar.getLastUpdatedTimestampMs(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznf */
    public zzb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        Long l = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 3) {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzt.CREATOR);
            } else if (zzgg == 4) {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 5) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                l = com.google.android.gms.common.internal.safeparcel.zzb.zzj(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzb(str, arrayList, str2, l);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzse */
    public zzb[] newArray(int i) {
        return new zzb[i];
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzc extends ExtendableMessageNano<zzc> {
        public zzc clear() {
            return this;
        }

        @Override
        public zzc mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class C0019zza extends ExtendableMessageNano<C0019zza> {
        public C0019zza clear() {
            return this;
        }

        @Override
        public C0019zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}

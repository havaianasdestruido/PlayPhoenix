package com.google.android.gms.maps.model;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzf implements Parcelable.Creator<LatLng> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(LatLng latLng, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, latLng.latitude);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, latLng.longitude);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkS */
    public LatLng createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        double d = 0.0d;
        double d2 = 0.0d;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                d = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, zzdz);
            } else if (zzgg != 3) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                d2 = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new LatLng(d, d2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpq */
    public LatLng[] newArray(int i) {
        return new LatLng[i];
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

package com.google.android.gms.location.places.personalized;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzf implements Parcelable.Creator<PlaceUserData> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(PlaceUserData placeUserData, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, placeUserData.getUserAccountName(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, placeUserData.getPlaceId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, placeUserData.getPlaceAliases(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, placeUserData.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkC */
    public PlaceUserData createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        String str = null;
        int i = 0;
        String str2 = null;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                str2 = zzb.zzq(parcel, zzdz);
            } else if (zzgg == 6) {
                arrayList = zzb.zzc(parcel, zzdz, PlaceAlias.CREATOR);
            } else if (zzgg != 1000) {
                zzb.zzb(parcel, zzdz);
            } else {
                i = zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new PlaceUserData(i, str, str2, arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoT */
    public PlaceUserData[] newArray(int i) {
        return new PlaceUserData[i];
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

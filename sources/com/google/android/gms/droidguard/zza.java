package com.google.android.gms.droidguard;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<DroidGuardResultsRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(DroidGuardResultsRequest droidGuardResultsRequest, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zzc(parcel, 1, droidGuardResultsRequest.mVersionCode);
        zzc.zza(parcel, 2, droidGuardResultsRequest.mExtras, false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgv */
    public DroidGuardResultsRequest createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        int i = 0;
        Bundle bundle = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = zzb.zzg(parcel, zzdz);
            } else if (zzgg != 2) {
                zzb.zzb(parcel, zzdz);
            } else {
                bundle = zzb.zzs(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new DroidGuardResultsRequest(i, bundle);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjI */
    public DroidGuardResultsRequest[] newArray(int i) {
        return new DroidGuardResultsRequest[i];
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

package com.google.android.gms.search.nativeapi;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appdatasearch.NativeApiInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.search.nativeapi.GetNativeApiInfoCall;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<GetNativeApiInfoCall.Response> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GetNativeApiInfoCall.Response response, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 1, (Parcelable) response.status, i, false);
        zzc.zza(parcel, 2, (Parcelable) response.nativeApiInfo, i, false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzqi */
    public GetNativeApiInfoCall.Response createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Status status = null;
        NativeApiInfo nativeApiInfo = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                status = (Status) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Status.CREATOR);
            } else if (zzgg != 2) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                nativeApiInfo = (NativeApiInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, NativeApiInfo.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GetNativeApiInfoCall.Response(status, nativeApiInfo);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvp */
    public GetNativeApiInfoCall.Response[] newArray(int i) {
        return new GetNativeApiInfoCall.Response[i];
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

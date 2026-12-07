package com.google.android.gms.contextmanager;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<ContextData> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(ContextData contextData, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 2, contextData.zzBF(), false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdT */
    public ContextData createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        byte[] bArr = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            if (zzb.zzgg(zzdz) != 2) {
                zzb.zzb(parcel, zzdz);
            } else {
                bArr = zzb.zzt(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new ContextData(bArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgJ */
    public ContextData[] newArray(int i) {
        return new ContextData[i];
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

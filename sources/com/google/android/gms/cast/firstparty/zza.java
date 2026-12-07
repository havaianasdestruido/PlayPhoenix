package com.google.android.gms.cast.firstparty;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<CastReceiver> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(CastReceiver castReceiver, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, castReceiver.getDeviceCert(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 3, castReceiver.getIntermediateCerts(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, castReceiver.getMessage(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, castReceiver.getSignature(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzda */
    public CastReceiver createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        String str = null;
        ArrayList<String> arrayList = null;
        String str2 = null;
        String str3 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 2) {
                str = zzb.zzq(parcel, zzdz);
            } else if (zzgg == 3) {
                arrayList = zzb.zzF(parcel, zzdz);
            } else if (zzgg == 4) {
                str2 = zzb.zzq(parcel, zzdz);
            } else if (zzgg != 5) {
                zzb.zzb(parcel, zzdz);
            } else {
                str3 = zzb.zzq(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new CastReceiver(str, arrayList, str2, str3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzfb */
    public CastReceiver[] newArray(int i) {
        return new CastReceiver[i];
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

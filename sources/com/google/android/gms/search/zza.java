package com.google.android.gms.search;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<GoogleNowAuthState> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GoogleNowAuthState googleNowAuthState, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 1, googleNowAuthState.getAuthCode(), false);
        zzc.zza(parcel, 2, googleNowAuthState.getAccessToken(), false);
        zzc.zza(parcel, 3, googleNowAuthState.getNextAllowedTimeMillis());
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpr */
    public GoogleNowAuthState createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        String str = null;
        long j = 0;
        String str2 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                str2 = zzb.zzq(parcel, zzdz);
            } else if (zzgg != 3) {
                zzb.zzb(parcel, zzdz);
            } else {
                j = zzb.zzi(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GoogleNowAuthState(str, str2, j);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuy */
    public GoogleNowAuthState[] newArray(int i) {
        return new GoogleNowAuthState[i];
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

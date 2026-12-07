package com.google.android.gms.ads.internal.purchase;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<GInAppPurchaseManagerInfoParcel> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GInAppPurchaseManagerInfoParcel gInAppPurchaseManagerInfoParcel, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, gInAppPurchaseManagerInfoParcel.zziL(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, gInAppPurchaseManagerInfoParcel.zziM(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, gInAppPurchaseManagerInfoParcel.zziN(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, gInAppPurchaseManagerInfoParcel.zziK(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzS */
    public GInAppPurchaseManagerInfoParcel[] newArray(int i) {
        return new GInAppPurchaseManagerInfoParcel[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzm */
    public GInAppPurchaseManagerInfoParcel createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        IBinder iBinder3 = null;
        IBinder iBinder4 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 3) {
                iBinder = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
            } else if (zzgg == 4) {
                iBinder2 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
            } else if (zzgg == 5) {
                iBinder3 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
            } else if (zzgg != 6) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                iBinder4 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GInAppPurchaseManagerInfoParcel(iBinder, iBinder2, iBinder3, iBinder4);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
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

package com.google.android.gms.herrevad;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<NetworkQualityReport> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(NetworkQualityReport networkQualityReport, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zzc(parcel, 2, networkQualityReport.mLatencyMicros);
        zzc.zza(parcel, 3, networkQualityReport.mDurationMicros);
        zzc.zza(parcel, 4, networkQualityReport.mBytesDownloaded);
        zzc.zza(parcel, 5, networkQualityReport.mBytesUploaded);
        zzc.zzc(parcel, 6, networkQualityReport.mMeasurementType);
        zzc.zza(parcel, 7, networkQualityReport.mCustomParams, false);
        zzc.zza(parcel, 8, networkQualityReport.mIsNoConnectivity);
        zzc.zzc(parcel, 9, networkQualityReport.mConnectivityType);
        zzc.zza(parcel, 10, networkQualityReport.mIsCaptivePortal);
        zzc.zza(parcel, 11, networkQualityReport.mHighPriority);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjl */
    public NetworkQualityReport createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        Bundle bundle = null;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 3:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 4:
                    j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 5:
                    j3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 6:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 8:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 9:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 10:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 11:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new NetworkQualityReport(i, j, j2, j3, i2, bundle, z, i3, z2, z3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznl */
    public NetworkQualityReport[] newArray(int i) {
        return new NetworkQualityReport[i];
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

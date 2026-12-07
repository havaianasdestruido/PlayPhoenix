package com.google.android.gms.search.administration;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.firebase.appindexing.internal.Thing;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<AppIndexingErrorInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(AppIndexingErrorInfo appIndexingErrorInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, appIndexingErrorInfo.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, appIndexingErrorInfo.zzcpq);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, appIndexingErrorInfo.errorCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, appIndexingErrorInfo.zzcpr, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, appIndexingErrorInfo.zzcps);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable) appIndexingErrorInfo.zzcpt, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, (Parcelable) appIndexingErrorInfo.zzcpu, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzps */
    public AppIndexingErrorInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        Thing thing = null;
        com.google.firebase.appindexing.internal.zza zzaVar = null;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 2:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 3:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 5:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 6:
                    thing = (Thing) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Thing.CREATOR);
                    break;
                case 7:
                    zzaVar = (com.google.firebase.appindexing.internal.zza) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, com.google.firebase.appindexing.internal.zza.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new AppIndexingErrorInfo(str, i, i2, str2, j, thing, zzaVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuz */
    public AppIndexingErrorInfo[] newArray(int i) {
        return new AppIndexingErrorInfo[i];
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

package com.google.android.gms.clearcut;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.clearcut.internal.PlayLoggerContext;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<LogEventParcelable> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(LogEventParcelable logEventParcelable, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 2, (Parcelable) logEventParcelable.playLoggerContext, i, false);
        zzc.zza(parcel, 3, logEventParcelable.logEventBytes, false);
        zzc.zza(parcel, 4, logEventParcelable.testCodes, false);
        zzc.zza(parcel, 5, logEventParcelable.mendelPackages, false);
        zzc.zza(parcel, 6, logEventParcelable.experimentIds, false);
        zzc.zza(parcel, 7, logEventParcelable.experimentTokens, false);
        zzc.zza(parcel, 8, logEventParcelable.addPhenotypeExperimentTokens);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdi */
    public LogEventParcelable createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        PlayLoggerContext playLoggerContext = null;
        byte[] bArr = null;
        int[] iArr = null;
        String[] strArr = null;
        int[] iArr2 = null;
        byte[][] bArr2 = null;
        boolean z = true;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            switch (zzb.zzgg(zzdz)) {
                case 2:
                    playLoggerContext = (PlayLoggerContext) zzb.zza(parcel, zzdz, PlayLoggerContext.CREATOR);
                    break;
                case 3:
                    bArr = zzb.zzt(parcel, zzdz);
                    break;
                case 4:
                    iArr = zzb.zzw(parcel, zzdz);
                    break;
                case 5:
                    strArr = zzb.zzC(parcel, zzdz);
                    break;
                case 6:
                    iArr2 = zzb.zzw(parcel, zzdz);
                    break;
                case 7:
                    bArr2 = zzb.zzu(parcel, zzdz);
                    break;
                case 8:
                    z = zzb.zzc(parcel, zzdz);
                    break;
                default:
                    zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new LogEventParcelable(playLoggerContext, bArr, iArr, strArr, iArr2, bArr2, z);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzfx */
    public LogEventParcelable[] newArray(int i) {
        return new LogEventParcelable[i];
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

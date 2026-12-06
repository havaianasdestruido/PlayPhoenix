package com.google.android.gms.location.reporting;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzc implements Parcelable.Creator<ReportingState> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(ReportingState reportingState, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, reportingState.getReportingEnabled());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, reportingState.getHistoryEnabled());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, reportingState.isAllowed());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, reportingState.isActive());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, reportingState.getExpectedOptInResult());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, reportingState.zzLb(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, reportingState.zzLa());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, reportingState.canAccessSettings());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkF */
    public ReportingState createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Integer num = null;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 3:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 5:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 6:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 7:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 8:
                    num = com.google.android.gms.common.internal.safeparcel.zzb.zzh(parcel, zzdz);
                    break;
                case 9:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 10:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new ReportingState(i, i2, z, z2, i3, i4, num, z3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoY */
    public ReportingState[] newArray(int i) {
        return new ReportingState[i];
    }
}

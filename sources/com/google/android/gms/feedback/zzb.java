package com.google.android.gms.feedback;

import android.app.ApplicationErrorReport;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzb implements Parcelable.Creator<FeedbackOptions> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(FeedbackOptions feedbackOptions, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, feedbackOptions.mAccountInUse, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, feedbackOptions.mPsdBundle, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, feedbackOptions.mDescription, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable) feedbackOptions.mApplicationErrorReport, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, feedbackOptions.mCategoryTag, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable) feedbackOptions.mBitmapTeleporter, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, feedbackOptions.mPackageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 10, feedbackOptions.mFileTeleporters, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, feedbackOptions.mExcludePii);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, (Parcelable) feedbackOptions.mThemeSettings, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, (Parcelable) feedbackOptions.mLogOptions, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgx */
    public FeedbackOptions createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        Bundle bundle = null;
        String str2 = null;
        ApplicationErrorReport applicationErrorReport = null;
        String str3 = null;
        BitmapTeleporter bitmapTeleporter = null;
        String str4 = null;
        ArrayList arrayList = null;
        ThemeSettings themeSettings = null;
        LogOptions logOptions = null;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 4:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 5:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    applicationErrorReport = (ApplicationErrorReport) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ApplicationErrorReport.CREATOR);
                    break;
                case 7:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 8:
                    bitmapTeleporter = (BitmapTeleporter) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, BitmapTeleporter.CREATOR);
                    break;
                case 9:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, FileTeleporter.CREATOR);
                    break;
                case 11:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 12:
                    themeSettings = (ThemeSettings) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ThemeSettings.CREATOR);
                    break;
                case 13:
                    logOptions = (LogOptions) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, LogOptions.CREATOR);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new FeedbackOptions(str, bundle, str2, applicationErrorReport, str3, bitmapTeleporter, str4, arrayList, z, themeSettings, logOptions);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjK */
    public FeedbackOptions[] newArray(int i) {
        return new FeedbackOptions[i];
    }
}

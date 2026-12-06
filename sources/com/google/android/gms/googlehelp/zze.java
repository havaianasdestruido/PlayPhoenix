package com.google.android.gms.googlehelp;

import android.accounts.Account;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.feedback.ErrorReport;
import com.google.android.gms.feedback.ThemeSettings;
import com.google.android.gms.googlehelp.internal.common.OverflowMenuItem;
import com.google.android.gms.googlehelp.internal.common.TogglingData;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zze implements Parcelable.Creator<GoogleHelp> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GoogleHelp googleHelp, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, googleHelp.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, googleHelp.zzbyj, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) googleHelp.zzbyk, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, googleHelp.mPsdBundle, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, googleHelp.zzbyo);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, googleHelp.zzbyp);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 7, googleHelp.zzbyq, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, googleHelp.zzbyr, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) googleHelp.zzbys, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, googleHelp.zzbyw, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, (Parcelable) googleHelp.zzbyx, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 16, googleHelp.zzbyy, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 17, googleHelp.zzbyz);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 18, googleHelp.zzbyA, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 19, googleHelp.zzbyt, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 20, googleHelp.zzbyu);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 21, googleHelp.zzbyv);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 22, googleHelp.zzbyB);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 23, (Parcelable) googleHelp.zzbyC, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 25, (Parcelable) googleHelp.mThemeSettings, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 28, googleHelp.zzbyl, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 31, (Parcelable) googleHelp.zzbyD, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 32, googleHelp.zzbyE);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 33, (Parcelable) googleHelp.zzbyF, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 34, googleHelp.zzbym, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 35, (Parcelable) googleHelp.zzbyn, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 36, googleHelp.zzbyG);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 37, googleHelp.zzbyH);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 38, googleHelp.zzbyI);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjh */
    public GoogleHelp createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        Account account = null;
        Bundle bundle = null;
        String str2 = null;
        String str3 = null;
        Bitmap bitmap = null;
        ArrayList<String> arrayList = null;
        Bundle bundle2 = null;
        Bitmap bitmap2 = null;
        byte[] bArr = null;
        String str4 = null;
        Uri uri = null;
        ArrayList arrayList2 = null;
        ThemeSettings themeSettings = null;
        ArrayList arrayList3 = null;
        ErrorReport errorReport = null;
        TogglingData togglingData = null;
        PendingIntent pendingIntent = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        boolean z5 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Account.CREATOR);
                    break;
                case 4:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 5:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 6:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 7:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    break;
                case 8:
                case 9:
                case 12:
                case 13:
                case 24:
                case 26:
                case 27:
                case 29:
                case 30:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 10:
                    bundle2 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 11:
                    bitmap2 = (Bitmap) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Bitmap.CREATOR);
                    break;
                case 14:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 15:
                    uri = (Uri) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Uri.CREATOR);
                    break;
                case 16:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, OverflowMenuItem.CREATOR);
                    break;
                case 17:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 18:
                    arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, OfflineSuggestion.CREATOR);
                    break;
                case 19:
                    bArr = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, zzdz);
                    break;
                case 20:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 21:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 22:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 23:
                    errorReport = (ErrorReport) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ErrorReport.CREATOR);
                    break;
                case 25:
                    themeSettings = (ThemeSettings) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ThemeSettings.CREATOR);
                    break;
                case 28:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 31:
                    togglingData = (TogglingData) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, TogglingData.CREATOR);
                    break;
                case 32:
                    i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 33:
                    pendingIntent = (PendingIntent) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PendingIntent.CREATOR);
                    break;
                case 34:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 35:
                    bitmap = (Bitmap) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Bitmap.CREATOR);
                    break;
                case 36:
                    i6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 37:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 38:
                    z5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GoogleHelp(i, str, account, bundle, str2, str3, bitmap, z, z2, arrayList, bundle2, bitmap2, bArr, i2, i3, str4, uri, arrayList2, i4, themeSettings, arrayList3, z3, errorReport, togglingData, i5, pendingIntent, i6, z4, z5);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznh */
    public GoogleHelp[] newArray(int i) {
        return new GoogleHelp[i];
    }
}

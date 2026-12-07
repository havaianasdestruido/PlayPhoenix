package com.google.android.gms.feedback;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.app.ApplicationErrorReport;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<ErrorReport> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(ErrorReport errorReport, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) errorReport.applicationErrorReport, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, errorReport.description, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, errorReport.packageVersion);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, errorReport.packageVersionName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, errorReport.device, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, errorReport.buildId, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, errorReport.buildType, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, errorReport.model, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, errorReport.product, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, errorReport.buildFingerprint, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 12, errorReport.sdk_int);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, errorReport.release, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, errorReport.incremental, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, errorReport.codename, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, errorReport.board, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, errorReport.brand, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, errorReport.runningApplications, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 19, errorReport.systemLog, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 20, errorReport.eventLog, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 21, errorReport.anrStackTraces, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 22, errorReport.screenshot, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 23, errorReport.screenshotBytes, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 24, errorReport.screenshotHeight);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 25, errorReport.screenshotWidth);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 26, errorReport.phoneType);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 27, errorReport.networkType);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 28, errorReport.networkName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 29, errorReport.account, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 30, errorReport.localeString, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 31, errorReport.psdBundle, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 32, errorReport.isSilentSend);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 33, errorReport.networkMcc);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 34, errorReport.networkMnc);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 35, errorReport.isCtlAllowed);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 36, errorReport.exceptionClassName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 37, errorReport.throwFileName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 38, errorReport.throwLineNumber);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 39, errorReport.throwClassName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 40, errorReport.throwMethodName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 41, errorReport.stackTrace, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 42, errorReport.exceptionMessage, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 43, errorReport.categoryTag, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 44, errorReport.color, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 45, errorReport.submittingPackageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 46, (Parcelable) errorReport.bitmapTeleporter, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 47, errorReport.screenshotPath, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 48, (Parcelable[]) errorReport.fileTeleporterList, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 49, errorReport.psdFilePaths, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 50, errorReport.excludePii);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 51, errorReport.launcher, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 52, (Parcelable) errorReport.themeSettings, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 53, (Parcelable) errorReport.logOptions, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 54, errorReport.suggestionSessionId, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 55, errorReport.suggestionShown);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 56, errorReport.classificationSignals, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 57, errorReport.highlightBounds, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgw */
    public ErrorReport createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ApplicationErrorReport applicationErrorReport = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String[] strArr = null;
        String[] strArr2 = null;
        String[] strArr3 = null;
        String str14 = null;
        String str15 = null;
        byte[] bArr = null;
        String str16 = null;
        String str17 = null;
        String str18 = null;
        Bundle bundle = null;
        String str19 = null;
        String str20 = null;
        String str21 = null;
        String str22 = null;
        String str23 = null;
        String str24 = null;
        String str25 = null;
        String str26 = null;
        String str27 = null;
        BitmapTeleporter bitmapTeleporter = null;
        String str28 = null;
        FileTeleporter[] fileTeleporterArr = null;
        String[] strArr4 = null;
        String str29 = null;
        ThemeSettings themeSettings = null;
        LogOptions logOptions = null;
        String str30 = null;
        Bundle bundle2 = null;
        ArrayList arrayList = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        boolean z3 = false;
        boolean z4 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    applicationErrorReport = (ApplicationErrorReport) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ApplicationErrorReport.CREATOR);
                    break;
                case 3:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 4:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 7:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 8:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 9:
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    str7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 11:
                    str8 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 12:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 13:
                    str9 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 14:
                    str10 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 15:
                    str11 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 16:
                    str12 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 17:
                    str13 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 18:
                    strArr = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
                    break;
                case 19:
                    strArr2 = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
                    break;
                case 20:
                    strArr3 = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
                    break;
                case 21:
                    str14 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 22:
                    str15 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 23:
                    bArr = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, zzdz);
                    break;
                case 24:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 25:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 26:
                    i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 27:
                    i6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 28:
                    str16 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 29:
                    str17 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 30:
                    str18 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 31:
                    bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 32:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 33:
                    i7 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 34:
                    i8 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 35:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 36:
                    str19 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 37:
                    str20 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 38:
                    i9 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 39:
                    str21 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 40:
                    str22 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 41:
                    str23 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 42:
                    str24 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 43:
                    str25 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 44:
                    str26 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 45:
                    str27 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 46:
                    bitmapTeleporter = (BitmapTeleporter) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, BitmapTeleporter.CREATOR);
                    break;
                case 47:
                    str28 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 48:
                    fileTeleporterArr = (FileTeleporter[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, FileTeleporter.CREATOR);
                    break;
                case 49:
                    strArr4 = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
                    break;
                case 50:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 51:
                    str29 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 52:
                    themeSettings = (ThemeSettings) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ThemeSettings.CREATOR);
                    break;
                case 53:
                    logOptions = (LogOptions) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, LogOptions.CREATOR);
                    break;
                case 54:
                    str30 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 55:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 56:
                    bundle2 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                    break;
                case 57:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, RectF.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new ErrorReport(applicationErrorReport, str, i, str2, str3, str4, str5, str6, str7, str8, i2, str9, str10, str11, str12, str13, strArr, strArr2, strArr3, str14, str15, bArr, i3, i4, i5, i6, str16, str17, str18, bundle, z, i7, i8, z2, str19, str20, i9, str21, str22, str23, str24, str25, str26, str27, bitmapTeleporter, str28, fileTeleporterArr, strArr4, z3, str29, themeSettings, logOptions, str30, z4, bundle2, arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjJ */
    public ErrorReport[] newArray(int i) {
        return new ErrorReport[i];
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

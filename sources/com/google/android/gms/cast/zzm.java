package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzm implements Parcelable.Creator<TextTrackStyle> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(TextTrackStyle textTrackStyle, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, textTrackStyle.getFontScale());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, textTrackStyle.getForegroundColor());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, textTrackStyle.getBackgroundColor());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, textTrackStyle.getEdgeType());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, textTrackStyle.getEdgeColor());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, textTrackStyle.getWindowType());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, textTrackStyle.getWindowColor());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, textTrackStyle.getWindowCornerRadius());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, textTrackStyle.getFontFamily(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, textTrackStyle.getFontGenericFamily());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 12, textTrackStyle.getFontStyle());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, textTrackStyle.zzawR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcY */
    public TextTrackStyle createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        float f = 0.0f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
                    break;
                case 3:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 6:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 8:
                    i6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 9:
                    i7 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 10:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 11:
                    i8 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 12:
                    i9 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 13:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new TextTrackStyle(f, i, i2, i3, i4, i5, i6, i7, str, i8, i9, str2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzeZ */
    public TextTrackStyle[] newArray(int i) {
        return new TextTrackStyle[i];
    }
}

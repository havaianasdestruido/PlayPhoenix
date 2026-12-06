package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzl implements Parcelable.Creator<MediaTrack> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(MediaTrack mediaTrack, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, mediaTrack.getId());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, mediaTrack.getType());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, mediaTrack.getContentId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, mediaTrack.getContentType(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, mediaTrack.getName(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, mediaTrack.getLanguage(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, mediaTrack.getSubtype());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, mediaTrack.zzawR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcX */
    public MediaTrack createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 3:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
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
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 9:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new MediaTrack(j, i, str, str2, str3, str4, i2, str5);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzeX */
    public MediaTrack[] newArray(int i) {
        return new MediaTrack[i];
    }
}

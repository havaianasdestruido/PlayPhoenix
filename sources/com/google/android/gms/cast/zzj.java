package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzj implements Parcelable.Creator<MediaQueueItem> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(MediaQueueItem mediaQueueItem, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) mediaQueueItem.getMedia(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, mediaQueueItem.getItemId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, mediaQueueItem.getAutoplay());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, mediaQueueItem.getStartTime());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, mediaQueueItem.getPlaybackDuration());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, mediaQueueItem.getPreloadTime());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, mediaQueueItem.getActiveTrackIds(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, mediaQueueItem.zzawR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcV */
    public MediaQueueItem createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        MediaInfo mediaInfo = null;
        long[] jArr = null;
        String str = null;
        int i = 0;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    mediaInfo = (MediaInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, MediaInfo.CREATOR);
                    break;
                case 3:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 5:
                    d = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, zzdz);
                    break;
                case 6:
                    d2 = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, zzdz);
                    break;
                case 7:
                    d3 = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, zzdz);
                    break;
                case 8:
                    jArr = com.google.android.gms.common.internal.safeparcel.zzb.zzx(parcel, zzdz);
                    break;
                case 9:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new MediaQueueItem(mediaInfo, i, z, d, d2, d3, jArr, str);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzeU */
    public MediaQueueItem[] newArray(int i) {
        return new MediaQueueItem[i];
    }
}

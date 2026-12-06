package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzk implements Parcelable.Creator<MediaStatus> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(MediaStatus mediaStatus, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) mediaStatus.getMediaInfo(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, mediaStatus.zzuf());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, mediaStatus.getCurrentItemId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, mediaStatus.getPlaybackRate());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, mediaStatus.getPlayerState());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, mediaStatus.getIdleReason());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, mediaStatus.getStreamPosition());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, mediaStatus.zzayQ);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, mediaStatus.getStreamVolume());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, mediaStatus.isMute());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, mediaStatus.getActiveTrackIds(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 13, mediaStatus.getLoadingItemId());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 14, mediaStatus.getPreloadedItemId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, mediaStatus.zzawR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 16, mediaStatus.zzayV);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 17, mediaStatus.zzayW, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, mediaStatus.isPlayingAd());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 19, (Parcelable) mediaStatus.getAdBreakStatus(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 20, (Parcelable) mediaStatus.getVideoInfo(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcW */
    public MediaStatus createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        double d = 0.0d;
        double d2 = 0.0d;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        MediaInfo mediaInfo = null;
        long[] jArr = null;
        String str = null;
        ArrayList arrayList = null;
        AdBreakStatus adBreakStatus = null;
        VideoInfo videoInfo = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z2 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    mediaInfo = (MediaInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, MediaInfo.CREATOR);
                    break;
                case 3:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 4:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    d = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, zzdz);
                    break;
                case 6:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 8:
                    j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 9:
                    j3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 10:
                    d2 = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, zzdz);
                    break;
                case 11:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 12:
                    jArr = com.google.android.gms.common.internal.safeparcel.zzb.zzx(parcel, zzdz);
                    break;
                case 13:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 14:
                    i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 15:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 16:
                    i6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 17:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, MediaQueueItem.CREATOR);
                    break;
                case 18:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 19:
                    adBreakStatus = (AdBreakStatus) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AdBreakStatus.CREATOR);
                    break;
                case 20:
                    videoInfo = (VideoInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, VideoInfo.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new MediaStatus(mediaInfo, j, i, d, i2, i3, j2, j3, d2, z, jArr, i4, i5, str, i6, arrayList, z2, adBreakStatus, videoInfo);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzeV */
    public MediaStatus[] newArray(int i) {
        return new MediaStatus[i];
    }
}

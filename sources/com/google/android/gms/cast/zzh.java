package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzh implements Parcelable.Creator<MediaInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(MediaInfo mediaInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, mediaInfo.getContentId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, mediaInfo.getStreamType());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, mediaInfo.getContentType(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) mediaInfo.getMetadata(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, mediaInfo.getStreamDuration());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, mediaInfo.getMediaTracks(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable) mediaInfo.getTextTrackStyle(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, mediaInfo.zzawR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 10, mediaInfo.getAdBreaks(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, mediaInfo.getAdBreakClips(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcT */
    public MediaInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        MediaMetadata mediaMetadata = null;
        ArrayList arrayList = null;
        TextTrackStyle textTrackStyle = null;
        String str3 = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        long j = 0;
        int i = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 5:
                    mediaMetadata = (MediaMetadata) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, MediaMetadata.CREATOR);
                    break;
                case 6:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 7:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, MediaTrack.CREATOR);
                    break;
                case 8:
                    textTrackStyle = (TextTrackStyle) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, TextTrackStyle.CREATOR);
                    break;
                case 9:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, AdBreakInfo.CREATOR);
                    break;
                case 11:
                    arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, AdBreakClipInfo.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new MediaInfo(str, i, str2, mediaMetadata, j, arrayList, textTrackStyle, str3, arrayList2, arrayList3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzeR */
    public MediaInfo[] newArray(int i) {
        return new MediaInfo[i];
    }
}

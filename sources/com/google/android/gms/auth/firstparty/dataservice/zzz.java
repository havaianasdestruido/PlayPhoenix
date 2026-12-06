package com.google.android.gms.auth.firstparty.dataservice;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzz implements Parcelable.Creator<PostSignInData> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(PostSignInData postSignInData, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, postSignInData.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) postSignInData.postSignInForeignIntent, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) postSignInData.accountInstallationCompletionAction, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbm */
    public PostSignInData createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Intent intent = null;
        int i = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                intent = (Intent) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Intent.CREATOR);
            } else if (zzgg != 3) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                pendingIntent = (PendingIntent) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PendingIntent.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new PostSignInData(i, intent, pendingIntent);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcD */
    public PostSignInData[] newArray(int i) {
        return new PostSignInData[i];
    }
}

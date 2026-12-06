package com.google.android.gms.appinvite.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appinvite.model.ContactPerson;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.people.model.AvatarReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzb implements Parcelable.Creator<ContactPerson> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(ContactPerson contactPerson, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zzc(parcel, 1, contactPerson.mVersionCode);
        zzc.zza(parcel, 2, contactPerson.getDisplayName(), false);
        zzc.zza(parcel, 3, contactPerson.getGaiaId(), false);
        zzc.zza(parcel, 4, contactPerson.getCp2Id(), false);
        zzc.zza(parcel, 5, (Parcelable) contactPerson.getAvatar(), i, false);
        zzc.zzc(parcel, 6, contactPerson.zzaiZ, false);
        zzc.zzc(parcel, 7, contactPerson.zzaja);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzag */
    public ContactPerson createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        Long l = null;
        AvatarReference avatarReference = null;
        ArrayList arrayList = null;
        int i = 0;
        int i2 = 0;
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
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 4:
                    l = com.google.android.gms.common.internal.safeparcel.zzb.zzj(parcel, zzdz);
                    break;
                case 5:
                    avatarReference = (AvatarReference) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AvatarReference.CREATOR);
                    break;
                case 6:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, ContactPerson.ContactMethod.CREATOR);
                    break;
                case 7:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new ContactPerson(i, str, str2, l, avatarReference, arrayList, i2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbp */
    public ContactPerson[] newArray(int i) {
        return new ContactPerson[i];
    }
}

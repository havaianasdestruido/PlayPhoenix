package com.google.android.gms.appinvite.model;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appinvite.model.ContactPerson;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.people.model.AvatarReference;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<ContactPerson.ContactMethod> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(ContactPerson.ContactMethod contactMethod, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zzc(parcel, 1, contactMethod.mVersionCode);
        zzc.zzc(parcel, 2, contactMethod.getType());
        zzc.zza(parcel, 3, contactMethod.getData(), false);
        zzc.zza(parcel, 4, (Parcelable) contactMethod.getAvatar(), i, false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaf */
    public ContactPerson.ContactMethod createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        String str = null;
        AvatarReference avatarReference = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 3) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                avatarReference = (AvatarReference) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AvatarReference.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new ContactPerson.ContactMethod(i, i2, str, avatarReference);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbo */
    public ContactPerson.ContactMethod[] newArray(int i) {
        return new ContactPerson.ContactMethod[i];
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

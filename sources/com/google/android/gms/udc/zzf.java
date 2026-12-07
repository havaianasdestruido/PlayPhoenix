package com.google.android.gms.udc;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.udc.UdcSettingsChangeResult;

/* loaded from: classes.dex */
public class zzf implements Parcelable.Creator<UdcSettingsChangeResult.SettingChangeInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(UdcSettingsChangeResult.SettingChangeInfo settingChangeInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, settingChangeInfo.getAccountName(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) settingChangeInfo.getConsistencyInfo(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzrQ */
    public UdcSettingsChangeResult.SettingChangeInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        ConsistencyInformation consistencyInformation = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 3) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                consistencyInformation = (ConsistencyInformation) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ConsistencyInformation.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new UdcSettingsChangeResult.SettingChangeInfo(str, consistencyInformation);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzxs */
    public UdcSettingsChangeResult.SettingChangeInfo[] newArray(int i) {
        return new UdcSettingsChangeResult.SettingChangeInfo[i];
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class InterfaceC0020zzf extends ExtendableMessageNano<InterfaceC0020zzf> {
        public InterfaceC0020zzf clear() {
            return this;
        }

        @Override
        public InterfaceC0020zzf mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}

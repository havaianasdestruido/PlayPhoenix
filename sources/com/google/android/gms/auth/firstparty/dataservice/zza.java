package com.google.android.gms.auth.firstparty.dataservice;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.auth.firstparty.shared.CaptchaSolution;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<AccountNameCheckRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(AccountNameCheckRequest accountNameCheckRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, accountNameCheckRequest.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, accountNameCheckRequest.zzani, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, accountNameCheckRequest.zzanj, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, accountNameCheckRequest.zzank, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) accountNameCheckRequest.callingAppDescription, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable) accountNameCheckRequest.zzanl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, (Parcelable) accountNameCheckRequest.zzanm, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaO */
    public AccountNameCheckRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        AppDescription appDescription = null;
        CaptchaSolution captchaSolution = null;
        Account account = null;
        int i = 0;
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
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 5:
                    appDescription = (AppDescription) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AppDescription.CREATOR);
                    break;
                case 6:
                    captchaSolution = (CaptchaSolution) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CaptchaSolution.CREATOR);
                    break;
                case 7:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Account.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new AccountNameCheckRequest(i, str, str2, str3, appDescription, captchaSolution, account);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcf */
    public AccountNameCheckRequest[] newArray(int i) {
        return new AccountNameCheckRequest[i];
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

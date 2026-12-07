package com.google.android.gms.common.internal;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.zzr;

/* loaded from: classes.dex */
public class zza extends zzr.zza {
    int zzsy;

    public static Account zza(zzr zzrVar) {
        if (zzrVar != null) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zzrVar.getAccount();
            } catch (RemoteException e) {
                Log.w("AccountAccessor", "Remote account accessor probably died");
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zza) {
            Account account = null;
            return account.equals(null);
        }
        return false;
    }

    @Override // com.google.android.gms.common.internal.zzr
    public Account getAccount() {
        int callingUid = Binder.getCallingUid();
        if (callingUid == this.zzsy) {
            return null;
        }
        if (GooglePlayServicesUtilLight.zzf(null, callingUid)) {
            this.zzsy = callingUid;
            return null;
        }
        throw new SecurityException("Caller is not GooglePlayServices");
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

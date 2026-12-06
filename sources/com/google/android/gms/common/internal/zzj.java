package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzr;
import java.util.Collection;

/* loaded from: classes.dex */
public class zzj extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzj> CREATOR = new zzk();
    final int version;
    final int zzaRN;
    int zzaRO;
    String zzaRP;
    IBinder zzaRQ;
    Scope[] zzaRR;
    Bundle zzaRS;
    Account zzaRT;
    com.google.android.gms.common.zzc[] zzaRU;

    public zzj(int i) {
        this.version = 3;
        this.zzaRO = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        this.zzaRN = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzj(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, com.google.android.gms.common.zzc[] zzcVarArr) {
        this.version = i;
        this.zzaRN = i2;
        this.zzaRO = i3;
        if ("com.google.android.gms".equals(str)) {
            this.zzaRP = "com.google.android.gms";
        } else {
            this.zzaRP = str;
        }
        if (i < 2) {
            this.zzaRT = zzdd(iBinder);
        } else {
            this.zzaRQ = iBinder;
            this.zzaRT = account;
        }
        this.zzaRR = scopeArr;
        this.zzaRS = bundle;
        this.zzaRU = zzcVarArr;
    }

    private Account zzdd(IBinder iBinder) {
        if (iBinder != null) {
            return zza.zza(zzr.zza.zzde(iBinder));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }

    public zzj zza(com.google.android.gms.common.zzc[] zzcVarArr) {
        this.zzaRU = zzcVarArr;
        return this;
    }

    public zzj zzb(zzr zzrVar) {
        if (zzrVar != null) {
            this.zzaRQ = zzrVar.asBinder();
        }
        return this;
    }

    public zzj zzcX(String str) {
        this.zzaRP = str;
        return this;
    }

    public zzj zzd(Account account) {
        this.zzaRT = account;
        return this;
    }

    public zzj zzf(Collection<Scope> collection) {
        this.zzaRR = (Scope[]) collection.toArray(new Scope[collection.size()]);
        return this;
    }

    public zzj zzv(Bundle bundle) {
        this.zzaRS = bundle;
        return this;
    }
}

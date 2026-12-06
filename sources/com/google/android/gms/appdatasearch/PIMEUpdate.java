package com.google.android.gms.appdatasearch;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PIMEUpdate extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PIMEUpdate> CREATOR = new zzr();
    public final Account account;
    public final long createdTimestamp;
    public final boolean inputByUser;
    public final long score;
    public final int sourceClass;
    public final String sourceCorpusHandle;
    public final String sourcePackageName;
    final byte[] zzagN;
    final byte[] zzagO;
    final Bundle zzagP;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PIMEUpdate(byte[] bArr, byte[] bArr2, int i, String str, String str2, boolean z, Bundle bundle, long j, long j2, Account account) {
        this.zzagN = bArr;
        this.zzagO = bArr2;
        this.sourceClass = i;
        this.sourcePackageName = str;
        this.sourceCorpusHandle = str2;
        this.inputByUser = z;
        this.zzagP = bundle;
        this.score = j;
        this.createdTimestamp = j2;
        this.account = account;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzr.zza(this, parcel, i);
    }
}

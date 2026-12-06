package com.google.android.gms.location.reporting;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzask;

/* loaded from: classes.dex */
public class OptInRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<OptInRequest> CREATOR = new zzb();
    private final String mTag;
    private final Account zzagc;

    public OptInRequest(Account account, String str) {
        this.zzagc = account;
        this.mTag = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OptInRequest) {
            OptInRequest optInRequest = (OptInRequest) obj;
            return this.zzagc.equals(optInRequest.zzagc) && zzaa.equal(this.mTag, optInRequest.mTag);
        }
        return false;
    }

    public Account getAccount() {
        return this.zzagc;
    }

    public String getTag() {
        return this.mTag;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzagc, this.mTag);
    }

    public String toString() {
        String valueOf = String.valueOf(zzask.zzi(this.zzagc));
        String str = this.mTag;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34 + String.valueOf(str).length());
        sb.append("UploadRequest{, mAccount=");
        sb.append(valueOf);
        sb.append(", mTag='");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}

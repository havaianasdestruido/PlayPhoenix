package com.google.android.gms.search;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class GoogleNowAuthState extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<GoogleNowAuthState> CREATOR = new zza();
    String zzcoY;
    String zzcoZ;
    long zzcpa;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleNowAuthState(String str, String str2, long j) {
        this.zzcoY = str;
        this.zzcoZ = str2;
        this.zzcpa = j;
    }

    public String getAccessToken() {
        return this.zzcoZ;
    }

    public String getAuthCode() {
        return this.zzcoY;
    }

    public long getNextAllowedTimeMillis() {
        return this.zzcpa;
    }

    public String toString() {
        String str = this.zzcoY;
        String str2 = this.zzcoZ;
        long j = this.zzcpa;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 74 + String.valueOf(str2).length());
        sb.append("mAuthCode = ");
        sb.append(str);
        sb.append("\nmAccessToken = ");
        sb.append(str2);
        sb.append("\nmNextAllowedTimeMillis = ");
        sb.append(j);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}

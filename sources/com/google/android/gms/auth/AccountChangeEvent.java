package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;

/* loaded from: classes.dex */
public class AccountChangeEvent extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new zza();
    final long mId;
    final int mVersion;
    final String zzakE;
    final int zzakF;
    final int zzakG;
    final String zzakH;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AccountChangeEvent(int i, long j, String str, int i2, int i3, String str2) {
        this.mVersion = i;
        this.mId = j;
        this.zzakE = (String) zzac.zzC(str);
        this.zzakF = i2;
        this.zzakG = i3;
        this.zzakH = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AccountChangeEvent) {
            AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
            return this.mVersion == accountChangeEvent.mVersion && this.mId == accountChangeEvent.mId && zzaa.equal(this.zzakE, accountChangeEvent.zzakE) && this.zzakF == accountChangeEvent.zzakF && this.zzakG == accountChangeEvent.zzakG && zzaa.equal(this.zzakH, accountChangeEvent.zzakH);
        }
        return false;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.mVersion), Long.valueOf(this.mId), this.zzakE, Integer.valueOf(this.zzakF), Integer.valueOf(this.zzakG), this.zzakH);
    }

    public String toString() {
        int i = this.zzakF;
        String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? "UNKNOWN" : "RENAMED_TO" : "RENAMED_FROM" : "REMOVED" : "ADDED";
        String str2 = this.zzakE;
        String str3 = this.zzakH;
        int i2 = this.zzakG;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 91 + String.valueOf(str).length() + String.valueOf(str3).length());
        sb.append("AccountChangeEvent {accountName = ");
        sb.append(str2);
        sb.append(", changeType = ");
        sb.append(str);
        sb.append(", changeData = ");
        sb.append(str3);
        sb.append(", eventIndex = ");
        sb.append(i2);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}

package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public final class Status extends com.google.android.gms.common.internal.safeparcel.zza implements Result, ReflectedParcelable {
    private final PendingIntent mPendingIntent;
    final int mVersionCode;
    private final int zzaGj;
    private final String zzaJP;
    public static final Status zzaLc = new Status(0);
    public static final Status zzaLd = new Status(14);
    public static final Status zzaLe = new Status(8);
    public static final Status zzaLf = new Status(15);
    public static final Status zzaLg = new Status(16);
    public static final Status zzaLh = new Status(17);
    public static final Status zzaLi = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new zzh();

    public Status(int i) {
        this(i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.mVersionCode = i;
        this.zzaGj = i2;
        this.zzaJP = str;
        this.mPendingIntent = pendingIntent;
    }

    public Status(int i, String str) {
        this(1, i, str, null);
    }

    public Status(int i, String str, PendingIntent pendingIntent) {
        this(1, i, str, pendingIntent);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            return this.mVersionCode == status.mVersionCode && this.zzaGj == status.zzaGj && zzaa.equal(this.zzaJP, status.zzaJP) && zzaa.equal(this.mPendingIntent, status.mPendingIntent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PendingIntent getPendingIntent() {
        return this.mPendingIntent;
    }

    public PendingIntent getResolution() {
        return this.mPendingIntent;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this;
    }

    public int getStatusCode() {
        return this.zzaGj;
    }

    public String getStatusMessage() {
        return this.zzaJP;
    }

    public boolean hasResolution() {
        return this.mPendingIntent != null;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.mVersionCode), Integer.valueOf(this.zzaGj), this.zzaJP, this.mPendingIntent);
    }

    public boolean isInterrupted() {
        return this.zzaGj == 14;
    }

    public boolean isSuccess() {
        return this.zzaGj <= 0;
    }

    public String toString() {
        return zzaa.zzB(this).zzh("statusCode", zzxh()).zzh("resolution", this.mPendingIntent).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }

    public String zzxh() {
        String str = this.zzaJP;
        return str != null ? str : CommonStatusCodes.getStatusCodeString(this.zzaGj);
    }
}

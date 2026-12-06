package com.google.android.gms.googlehelp.internal.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public class TogglingData extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<TogglingData> CREATOR = new zzi();
    String zzbyl;
    String zzbzA;
    String zzbzz;

    private TogglingData() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TogglingData(String str, String str2, String str3) {
        this.zzbyl = str;
        this.zzbzz = str2;
        this.zzbzA = str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }

    public TogglingData zzeC(String str) {
        this.zzbzA = str;
        return this;
    }
}

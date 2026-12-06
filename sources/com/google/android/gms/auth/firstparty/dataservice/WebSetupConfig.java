package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class WebSetupConfig extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<WebSetupConfig> CREATOR = new zzai();
    public final String url;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebSetupConfig(int i, String str) {
        this.version = i;
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzai.zza(this, parcel, i);
    }
}

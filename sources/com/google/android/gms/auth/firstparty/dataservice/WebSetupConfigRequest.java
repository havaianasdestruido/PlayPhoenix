package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;

/* loaded from: classes.dex */
public class WebSetupConfigRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<WebSetupConfigRequest> CREATOR = new zzaj();
    public final AppDescription callingAppDescription;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebSetupConfigRequest(int i, AppDescription appDescription) {
        this.version = i;
        this.callingAppDescription = (AppDescription) com.google.android.gms.common.internal.zzac.zzC(appDescription);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaj.zza(this, parcel, i);
    }
}

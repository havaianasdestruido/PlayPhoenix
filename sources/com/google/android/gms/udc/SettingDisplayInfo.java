package com.google.android.gms.udc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class SettingDisplayInfo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<SettingDisplayInfo> CREATOR = new zzg();
    private SettingState zzcFh;
    private String zzcFi;
    private String zzcFj;

    public SettingDisplayInfo() {
    }

    public SettingDisplayInfo(SettingState settingState, String str, String str2) {
        this.zzcFh = settingState;
        this.zzcFi = str;
        this.zzcFj = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SettingDisplayInfo) {
            SettingDisplayInfo settingDisplayInfo = (SettingDisplayInfo) obj;
            return zzaa.equal(this.zzcFi, settingDisplayInfo.zzcFi) && zzaa.equal(this.zzcFj, settingDisplayInfo.zzcFj) && zzaa.equal(this.zzcFh, settingDisplayInfo.zzcFh);
        }
        return false;
    }

    public SettingState getSettingState() {
        return this.zzcFh;
    }

    public String getSettingTitle() {
        return this.zzcFi;
    }

    public String getSettingValueCaption() {
        return this.zzcFj;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzcFh, this.zzcFi, this.zzcFj);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }
}

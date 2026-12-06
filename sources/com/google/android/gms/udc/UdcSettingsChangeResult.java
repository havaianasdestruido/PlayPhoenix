package com.google.android.gms.udc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.List;

/* loaded from: classes.dex */
public class UdcSettingsChangeResult extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<UdcSettingsChangeResult> CREATOR = new zzm();
    private final List<SettingChangeInfo> zzcFs;

    /* loaded from: classes.dex */
    public static class SettingChangeInfo extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<SettingChangeInfo> CREATOR = new zzf();
        private final String zzakE;
        private final ConsistencyInformation zzcFt;

        public SettingChangeInfo(String str, ConsistencyInformation consistencyInformation) {
            this.zzakE = str;
            this.zzcFt = consistencyInformation;
        }

        public String getAccountName() {
            return this.zzakE;
        }

        public ConsistencyInformation getConsistencyInfo() {
            return this.zzcFt;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzf.zza(this, parcel, i);
        }
    }

    public UdcSettingsChangeResult(List<SettingChangeInfo> list) {
        this.zzcFs = list;
    }

    public List<SettingChangeInfo> getSettingChangeInfos() {
        return this.zzcFs;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzm.zza(this, parcel, i);
    }
}

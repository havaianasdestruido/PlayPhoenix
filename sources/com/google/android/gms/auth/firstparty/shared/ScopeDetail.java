package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public class ScopeDetail extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<ScopeDetail> CREATOR = new zzk();
    String description;
    public FACLData friendPickerData;
    final int version;
    String zzanp;
    String zzaog;
    String zzapm;
    String zzapn;
    List<String> zzapo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ScopeDetail(int i, String str, String str2, String str3, String str4, String str5, List<String> list, FACLData fACLData) {
        this.version = i;
        this.description = str;
        this.zzanp = str2;
        this.zzapm = str3;
        this.zzapn = str4;
        this.zzaog = str5;
        this.zzapo = list;
        this.friendPickerData = fACLData;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }
}

package com.google.android.gms.cast.firstparty;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzwy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class CastReceiver extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CastReceiver> CREATOR = new zza();
    private final String zzaAa;
    private final String zzazY;
    private final List<String> zzazZ;
    private final String zzxU;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CastReceiver(String str, List<String> list, String str2, String str3) {
        this.zzazY = str;
        this.zzazZ = list;
        this.zzaAa = str2;
        this.zzxU = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CastReceiver) {
            CastReceiver castReceiver = (CastReceiver) obj;
            return zzwy.zza(this.zzazY, castReceiver.zzazY) && zzwy.zza(this.zzazZ, castReceiver.zzazZ) && zzwy.zza(this.zzaAa, castReceiver.zzaAa) && zzwy.zza(this.zzxU, castReceiver.zzxU);
        }
        return false;
    }

    public String getDeviceCert() {
        return this.zzazY;
    }

    public ArrayList<String> getIntermediateCerts() {
        return new ArrayList<>(this.zzazZ);
    }

    public String getMessage() {
        return this.zzaAa;
    }

    public String getSignature() {
        return this.zzxU;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzazY, this.zzazZ, this.zzaAa, this.zzxU);
    }

    public String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[4];
        objArr[0] = this.zzazY;
        objArr[1] = this.zzaAa;
        objArr[2] = this.zzxU;
        List<String> list = this.zzazZ;
        objArr[3] = list == null ? "NULL" : TextUtils.join(",", list);
        return String.format(locale, "Device Cert: %s\n\tMessage: %s\n\tSignature: %s\n\t ICA:%s", objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}

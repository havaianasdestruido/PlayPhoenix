package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.wearable.DataItemAsset;

/* loaded from: classes.dex */
public class DataItemAssetParcelable extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable, DataItemAsset {
    public static final Parcelable.Creator<DataItemAssetParcelable> CREATOR = new zzal();
    private final String zzBp;
    private final String zzGK;

    public DataItemAssetParcelable(DataItemAsset dataItemAsset) {
        this.zzGK = (String) com.google.android.gms.common.internal.zzac.zzC(dataItemAsset.getId());
        this.zzBp = (String) com.google.android.gms.common.internal.zzac.zzC(dataItemAsset.getDataItemKey());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataItemAssetParcelable(String str, String str2) {
        this.zzGK = str;
        this.zzBp = str2;
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    public String getDataItemKey() {
        return this.zzBp;
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    public String getId() {
        return this.zzGK;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("DataItemAssetParcelable[");
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        if (this.zzGK == null) {
            str = ",noid";
        } else {
            sb.append(",");
            str = this.zzGK;
        }
        sb.append(str);
        sb.append(", key=");
        sb.append(this.zzBp);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzal.zza(this, parcel, i);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* renamed from: zzacl */
    public DataItemAsset freeze() {
        return this;
    }
}

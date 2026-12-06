package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.AmsEntityUpdate;

/* loaded from: classes.dex */
public class zzh extends com.google.android.gms.common.internal.safeparcel.zza implements AmsEntityUpdate {
    public static final Parcelable.Creator<zzh> CREATOR = new zzi();
    private byte cX;
    private final byte cY;
    private final String mValue;

    public zzh(byte b, byte b2, String str) {
        this.cX = b;
        this.cY = b2;
        this.mValue = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return this.cX == zzhVar.cX && this.cY == zzhVar.cY && this.mValue.equals(zzhVar.mValue);
    }

    public byte getAttributeId() {
        return this.cY;
    }

    public byte getEntityId() {
        return this.cX;
    }

    public String getValue() {
        return this.mValue;
    }

    public int hashCode() {
        return ((((this.cX + 31) * 31) + this.cY) * 31) + this.mValue.hashCode();
    }

    public String toString() {
        byte b = this.cX;
        byte b2 = this.cY;
        String str = this.mValue;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 73);
        sb.append("AmsEntityUpdateParcelable{, mEntityId=");
        sb.append((int) b);
        sb.append(", mAttributeId=");
        sb.append((int) b2);
        sb.append(", mValue='");
        sb.append(str);
        sb.append("'");
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }
}

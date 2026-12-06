package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.AncsNotification;

/* loaded from: classes.dex */
public final class zzk extends com.google.android.gms.common.internal.safeparcel.zza implements AncsNotification {
    public static final Parcelable.Creator<zzk> CREATOR = new zzl();
    private final String dc;
    private final byte dd;
    private final byte de;
    private final byte df;
    private final byte dg;
    private final String mAppId;
    private int mId;
    private final String mPackageName;
    private final String zzaiV;
    private final String zzawO;
    private final String zzayh;
    private final String zzbpF;

    public zzk(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
        this.mId = i;
        this.mAppId = str;
        this.dc = str2;
        this.zzayh = str3;
        this.zzawO = str4;
        this.zzbpF = str5;
        this.zzaiV = str6;
        this.dd = b;
        this.de = b2;
        this.df = b3;
        this.dg = b4;
        this.mPackageName = str7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zzk zzkVar = (zzk) obj;
        if (this.mId == zzkVar.mId && this.dd == zzkVar.dd && this.de == zzkVar.de && this.df == zzkVar.df && this.dg == zzkVar.dg && this.mAppId.equals(zzkVar.mAppId)) {
            String str = this.dc;
            if (str == null ? zzkVar.dc == null : str.equals(zzkVar.dc)) {
                if (this.zzayh.equals(zzkVar.zzayh) && this.zzawO.equals(zzkVar.zzawO) && this.zzbpF.equals(zzkVar.zzbpF)) {
                    String str2 = this.zzaiV;
                    if (str2 == null ? zzkVar.zzaiV == null : str2.equals(zzkVar.zzaiV)) {
                        String str3 = this.mPackageName;
                        String str4 = zzkVar.mPackageName;
                        return str3 != null ? str3.equals(str4) : str4 == null;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public byte getCategoryCount() {
        return this.dg;
    }

    public byte getCategoryId() {
        return this.df;
    }

    public String getDateTime() {
        return this.dc;
    }

    public String getDisplayName() {
        String str = this.zzaiV;
        return str == null ? this.mAppId : str;
    }

    public byte getEventFlags() {
        return this.de;
    }

    public byte getEventId() {
        return this.dd;
    }

    public int getId() {
        return this.mId;
    }

    public String getNotificationText() {
        return this.zzayh;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public String getSubtitle() {
        return this.zzbpF;
    }

    public String getTitle() {
        return this.zzawO;
    }

    public int hashCode() {
        int hashCode = (((this.mId + 31) * 31) + this.mAppId.hashCode()) * 31;
        String str = this.dc;
        int hashCode2 = (((((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.zzayh.hashCode()) * 31) + this.zzawO.hashCode()) * 31) + this.zzbpF.hashCode()) * 31;
        String str2 = this.zzaiV;
        int hashCode3 = (((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.dd) * 31) + this.de) * 31) + this.df) * 31) + this.dg) * 31;
        String str3 = this.mPackageName;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        int i = this.mId;
        String str = this.mAppId;
        String str2 = this.dc;
        String str3 = this.zzayh;
        String str4 = this.zzawO;
        String str5 = this.zzbpF;
        String str6 = this.zzaiV;
        byte b = this.dd;
        byte b2 = this.de;
        byte b3 = this.df;
        byte b4 = this.dg;
        String str7 = this.mPackageName;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 211 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length() + String.valueOf(str7).length());
        sb.append("AncsNotificationParcelable{, id=");
        sb.append(i);
        sb.append(", appId='");
        sb.append(str);
        sb.append("'");
        sb.append(", dateTime='");
        sb.append(str2);
        sb.append("'");
        sb.append(", notificationText='");
        sb.append(str3);
        sb.append("'");
        sb.append(", title='");
        sb.append(str4);
        sb.append("'");
        sb.append(", subtitle='");
        sb.append(str5);
        sb.append("'");
        sb.append(", displayName='");
        sb.append(str6);
        sb.append("'");
        sb.append(", eventId=");
        sb.append((int) b);
        sb.append(", eventFlags=");
        sb.append((int) b2);
        sb.append(", categoryId=");
        sb.append((int) b3);
        sb.append(", categoryCount=");
        sb.append((int) b4);
        sb.append(", packageName='");
        sb.append(str7);
        sb.append("'");
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzl.zza(this, parcel, i);
    }
}

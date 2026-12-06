package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.zzwy;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class CastDevice extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new zze();
    private int zzJD;
    private String zzaxA;
    private String zzaxr;
    String zzaxs;
    private Inet4Address zzaxt;
    private String zzaxu;
    private String zzaxv;
    private String zzaxw;
    private int zzaxx;
    private List<WebImage> zzaxy;
    private int zzaxz;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CastDevice(String str, String str2, String str3, String str4, String str5, int i, List<WebImage> list, int i2, int i3, String str6) {
        this.zzaxr = zzck(str);
        String zzck = zzck(str2);
        this.zzaxs = zzck;
        if (!TextUtils.isEmpty(zzck)) {
            try {
                InetAddress byName = InetAddress.getByName(this.zzaxs);
                if (byName instanceof Inet4Address) {
                    this.zzaxt = (Inet4Address) byName;
                }
            } catch (UnknownHostException e) {
                String str7 = this.zzaxs;
                String valueOf = String.valueOf(e.getMessage());
                StringBuilder sb = new StringBuilder(String.valueOf(str7).length() + 48 + String.valueOf(valueOf).length());
                sb.append("Unable to convert host address (");
                sb.append(str7);
                sb.append(") to ipaddress: ");
                sb.append(valueOf);
                Log.i("CastDevice", sb.toString());
            }
        }
        this.zzaxu = zzck(str3);
        this.zzaxv = zzck(str4);
        this.zzaxw = zzck(str5);
        this.zzaxx = i;
        this.zzaxy = list == null ? new ArrayList<>() : list;
        this.zzaxz = i2;
        this.zzJD = i3;
        this.zzaxA = zzck(str6);
    }

    public static CastDevice getFromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(CastDevice.class.getClassLoader());
        return (CastDevice) bundle.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    private static String zzck(String str) {
        return str == null ? "" : str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CastDevice) {
            CastDevice castDevice = (CastDevice) obj;
            String str = this.zzaxr;
            return str == null ? castDevice.zzaxr == null : zzwy.zza(str, castDevice.zzaxr) && zzwy.zza(this.zzaxt, castDevice.zzaxt) && zzwy.zza(this.zzaxv, castDevice.zzaxv) && zzwy.zza(this.zzaxu, castDevice.zzaxu) && zzwy.zza(this.zzaxw, castDevice.zzaxw) && this.zzaxx == castDevice.zzaxx && zzwy.zza(this.zzaxy, castDevice.zzaxy) && this.zzaxz == castDevice.zzaxz && this.zzJD == castDevice.zzJD && zzwy.zza(this.zzaxA, castDevice.zzaxA);
        }
        return false;
    }

    public int getCapabilities() {
        return this.zzaxz;
    }

    public String getDeviceIdRaw() {
        return this.zzaxr;
    }

    public String getDeviceVersion() {
        return this.zzaxw;
    }

    public String getFriendlyName() {
        return this.zzaxu;
    }

    public List<WebImage> getIcons() {
        return Collections.unmodifiableList(this.zzaxy);
    }

    public String getModelName() {
        return this.zzaxv;
    }

    public String getServiceInstanceName() {
        return this.zzaxA;
    }

    public int getServicePort() {
        return this.zzaxx;
    }

    public int getStatus() {
        return this.zzJD;
    }

    public int hashCode() {
        String str = this.zzaxr;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public void putInBundle(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", this);
    }

    public String toString() {
        return String.format("\"%s\" (%s)", this.zzaxu, this.zzaxr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }
}

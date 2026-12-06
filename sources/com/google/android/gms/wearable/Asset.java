package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import java.util.Arrays;

/* loaded from: classes.dex */
public class Asset extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<Asset> CREATOR = new zza();
    private String ck;
    public ParcelFileDescriptor cl;
    public Uri uri;
    private byte[] zzbvA;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Asset(byte[] bArr, String str, ParcelFileDescriptor parcelFileDescriptor, Uri uri) {
        this.zzbvA = bArr;
        this.ck = str;
        this.cl = parcelFileDescriptor;
        this.uri = uri;
    }

    public static Asset createFromFd(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor != null) {
            return new Asset(null, null, parcelFileDescriptor, null);
        }
        throw new IllegalArgumentException("Asset fd cannot be null");
    }

    public static Asset createFromRef(String str) {
        if (str != null) {
            return new Asset(null, str, null, null);
        }
        throw new IllegalArgumentException("Asset digest cannot be null");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Asset) {
            Asset asset = (Asset) obj;
            return Arrays.equals(this.zzbvA, asset.zzbvA) && zzaa.equal(this.ck, asset.ck) && zzaa.equal(this.cl, asset.cl) && zzaa.equal(this.uri, asset.uri);
        }
        return false;
    }

    public byte[] getData() {
        return this.zzbvA;
    }

    public String getDigest() {
        return this.ck;
    }

    public ParcelFileDescriptor getFd() {
        return this.cl;
    }

    public Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.zzbvA, this.ck, this.cl, this.uri});
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Asset[@");
        sb.append(Integer.toHexString(hashCode()));
        if (this.ck == null) {
            str = ", nodigest";
        } else {
            sb.append(", ");
            str = this.ck;
        }
        sb.append(str);
        if (this.zzbvA != null) {
            sb.append(", size=");
            sb.append(this.zzbvA.length);
        }
        if (this.cl != null) {
            sb.append(", fd=");
            sb.append(this.cl);
        }
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i | 1);
    }
}

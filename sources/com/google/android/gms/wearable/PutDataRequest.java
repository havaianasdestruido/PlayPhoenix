package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class PutDataRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PutDataRequest> CREATOR = new zzc();
    private static final long cw = TimeUnit.MINUTES.toMillis(30);
    private static final Random cx = new SecureRandom();
    private final Bundle cy;
    private long cz;
    private final Uri mUri;
    private byte[] zzbvA;

    private PutDataRequest(Uri uri) {
        this(uri, new Bundle(), null, cw);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PutDataRequest(Uri uri, Bundle bundle, byte[] bArr, long j) {
        this.mUri = uri;
        this.cy = bundle;
        bundle.setClassLoader(DataItemAssetParcelable.class.getClassLoader());
        this.zzbvA = bArr;
        this.cz = j;
    }

    public static PutDataRequest create(String str) {
        return zzD(zzkZ(str));
    }

    public static PutDataRequest zzD(Uri uri) {
        return new PutDataRequest(uri);
    }

    private static Uri zzkZ(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("An empty path was supplied.");
        }
        if (str.startsWith("/")) {
            if (str.startsWith("//")) {
                throw new IllegalArgumentException("A path must start with a single / .");
            }
            return new Uri.Builder().scheme("wear").path(str).build();
        }
        throw new IllegalArgumentException("A path must start with a single / .");
    }

    public Map<String, Asset> getAssets() {
        HashMap hashMap = new HashMap();
        for (String str : this.cy.keySet()) {
            hashMap.put(str, (Asset) this.cy.getParcelable(str));
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public byte[] getData() {
        return this.zzbvA;
    }

    public Uri getUri() {
        return this.mUri;
    }

    public boolean isUrgent() {
        return this.cz == 0;
    }

    public PutDataRequest putAsset(String str, Asset asset) {
        zzac.zzC(str);
        zzac.zzC(asset);
        this.cy.putParcelable(str, asset);
        return this;
    }

    public PutDataRequest setData(byte[] bArr) {
        this.zzbvA = bArr;
        return this;
    }

    public PutDataRequest setUrgent() {
        this.cz = 0L;
        return this;
    }

    public String toString() {
        return toString(Log.isLoggable("DataMap", 3));
    }

    public String toString(boolean z) {
        String str;
        StringBuilder sb = new StringBuilder("PutDataRequest[");
        byte[] bArr = this.zzbvA;
        String valueOf = String.valueOf(bArr == null ? "null" : Integer.valueOf(bArr.length));
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 7);
        sb2.append("dataSz=");
        sb2.append(valueOf);
        sb.append(sb2.toString());
        int size = this.cy.size();
        StringBuilder sb3 = new StringBuilder(23);
        sb3.append(", numAssets=");
        sb3.append(size);
        sb.append(sb3.toString());
        String valueOf2 = String.valueOf(this.mUri);
        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 6);
        sb4.append(", uri=");
        sb4.append(valueOf2);
        sb.append(sb4.toString());
        long j = this.cz;
        StringBuilder sb5 = new StringBuilder(35);
        sb5.append(", syncDeadline=");
        sb5.append(j);
        sb.append(sb5.toString());
        if (z) {
            sb.append("]\n  assets: ");
            for (String str2 : this.cy.keySet()) {
                String valueOf3 = String.valueOf(this.cy.getParcelable(str2));
                StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 7 + String.valueOf(valueOf3).length());
                sb6.append("\n    ");
                sb6.append(str2);
                sb6.append(": ");
                sb6.append(valueOf3);
                sb.append(sb6.toString());
            }
            str = "\n  ]";
        } else {
            str = "]";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }

    public Bundle zzacd() {
        return this.cy;
    }

    public long zzace() {
        return this.cz;
    }
}

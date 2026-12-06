package com.google.android.gms.wearable;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.internal.zzbtd;
import com.google.android.gms.internal.zzcgg;

/* loaded from: classes.dex */
public class PutDataMapRequest {
    private final DataMap cu;
    private final PutDataRequest cv;

    private PutDataMapRequest(PutDataRequest putDataRequest, DataMap dataMap) {
        this.cv = putDataRequest;
        DataMap dataMap2 = new DataMap();
        this.cu = dataMap2;
        if (dataMap != null) {
            dataMap2.putAll(dataMap);
        }
    }

    public static PutDataMapRequest create(String str) {
        return new PutDataMapRequest(PutDataRequest.create(str), null);
    }

    public PutDataRequest asPutDataRequest() {
        zzbtd.zza zza = zzbtd.zza(this.cu);
        this.cv.setData(zzcgg.zzf(zza.eU));
        int size = zza.eV.size();
        for (int i = 0; i < size; i++) {
            String num = Integer.toString(i);
            Asset asset = zza.eV.get(i);
            if (num == null) {
                String valueOf = String.valueOf(asset);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
                sb.append("asset key cannot be null: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (asset == null) {
                String valueOf2 = String.valueOf(num);
                throw new IllegalStateException(valueOf2.length() != 0 ? "asset cannot be null: key=".concat(valueOf2) : new String("asset cannot be null: key="));
            } else {
                if (Log.isLoggable("DataMap", 3)) {
                    String valueOf3 = String.valueOf(asset);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(num).length() + 33 + String.valueOf(valueOf3).length());
                    sb2.append("asPutDataRequest: adding asset: ");
                    sb2.append(num);
                    sb2.append(" ");
                    sb2.append(valueOf3);
                    Log.d("DataMap", sb2.toString());
                }
                this.cv.putAsset(num, asset);
            }
        }
        return this.cv;
    }

    public DataMap getDataMap() {
        return this.cu;
    }

    public Uri getUri() {
        return this.cv.getUri();
    }

    public PutDataMapRequest setUrgent() {
        this.cv.setUrgent();
        return this;
    }
}

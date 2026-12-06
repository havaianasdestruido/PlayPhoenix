package com.google.android.gms.internal;

import com.google.android.music.cloudclient.TrackJson;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzib implements zzhy {
    private final zzic zzIb;

    public zzib(zzic zzicVar) {
        this.zzIb = zzicVar;
    }

    @Override // com.google.android.gms.internal.zzhy
    public void zza(zzqr zzqrVar, Map<String, String> map) {
        boolean equals = TrackJson.MEDIA_TYPE_TRACK.equals(map.get("transparentBackground"));
        boolean equals2 = TrackJson.MEDIA_TYPE_TRACK.equals(map.get("blur"));
        float f = 0.0f;
        try {
            if (map.get("blurRadius") != null) {
                f = Float.parseFloat(map.get("blurRadius"));
            }
        } catch (NumberFormatException e) {
            zzpf.e("Fail to parse float", e);
        }
        this.zzIb.zzg(equals);
        this.zzIb.zza(equals2, f);
    }
}

package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.music.cloudclient.TrackJson;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
class zzik implements zzhy {
    private int zzh(Map<String, String> map) throws NullPointerException, NumberFormatException {
        int parseInt = Integer.parseInt(map.get("playbackState"));
        if (parseInt < 0 || 3 < parseInt) {
            return 0;
        }
        return parseInt;
    }

    @Override // com.google.android.gms.internal.zzhy
    public void zza(zzqr zzqrVar, Map<String, String> map) {
        if (Flags.zzDM.get().booleanValue()) {
            zzqw zzlL = zzqrVar.zzlL();
            if (zzlL == null) {
                try {
                    zzqw zzqwVar = new zzqw(zzqrVar, Float.parseFloat(map.get("duration")));
                    zzqrVar.zza(zzqwVar);
                    zzlL = zzqwVar;
                } catch (NullPointerException | NumberFormatException e) {
                    zzpf.e("Unable to parse videoMeta message.", e);
                    com.google.android.gms.ads.internal.zzw.zzdb().zza(e, "VideoMetaGmsgHandler.onGmsg");
                    return;
                }
            }
            boolean equals = TrackJson.MEDIA_TYPE_TRACK.equals(map.get("muted"));
            float parseFloat = Float.parseFloat(map.get("currentTime"));
            int zzh = zzh(map);
            String str = map.get("aspectRatio");
            float parseFloat2 = TextUtils.isEmpty(str) ? 0.0f : Float.parseFloat(str);
            if (zzpf.zzao(3)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 79);
                sb.append("Video Meta GMSG: isMuted : ");
                sb.append(equals);
                sb.append(" , playbackState : ");
                sb.append(zzh);
                sb.append(" , aspectRatio : ");
                sb.append(str);
                zzpf.d(sb.toString());
            }
            zzlL.zza(parseFloat, zzh, equals, parseFloat2);
        }
    }
}

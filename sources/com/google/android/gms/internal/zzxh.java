package com.google.android.gms.internal;

import android.support.v4.app.NotificationCompat;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaStatus;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzxh extends zzwv {
    public static final String NAMESPACE = zzwy.zzcw("com.google.cast.media");
    private final List<zzxk> zzaAc;
    private final zzxk zzaAd;
    private final zzxk zzaAe;
    private final zzxk zzaAf;
    private final zzxk zzaHA;
    private final zzxk zzaHB;
    private final zzxk zzaHC;
    private long zzaHp;
    private MediaStatus zzaHq;
    private zza zzaHr;
    private final zzxk zzaHs;
    private final zzxk zzaHt;
    private final zzxk zzaHu;
    private final zzxk zzaHv;
    private final zzxk zzaHw;
    private final zzxk zzaHx;
    private final zzxk zzaHy;
    private final zzxk zzaHz;

    /* loaded from: classes.dex */
    public interface zza {
        void onAdBreakStatusUpdated();

        void onMetadataUpdated();

        void onPreloadStatusUpdated();

        void onQueueStatusUpdated();

        void onStatusUpdated();
    }

    /* loaded from: classes.dex */
    public static class zzb extends Exception {
    }

    public zzxh(String str) {
        super(NAMESPACE, com.google.android.gms.common.util.zzh.zzAM(), "MediaControlChannel", str, 1000L);
        this.zzaHs = new zzxk(this.zzvi, 86400000L);
        this.zzaHt = new zzxk(this.zzvi, 86400000L);
        this.zzaHu = new zzxk(this.zzvi, 86400000L);
        this.zzaHv = new zzxk(this.zzvi, 86400000L);
        this.zzaHw = new zzxk(this.zzvi, 86400000L);
        this.zzaAf = new zzxk(this.zzvi, 86400000L);
        this.zzaAe = new zzxk(this.zzvi, 86400000L);
        this.zzaAd = new zzxk(this.zzvi, 86400000L);
        this.zzaHx = new zzxk(this.zzvi, 86400000L);
        this.zzaHy = new zzxk(this.zzvi, 86400000L);
        this.zzaHz = new zzxk(this.zzvi, 86400000L);
        this.zzaHA = new zzxk(this.zzvi, 86400000L);
        this.zzaHB = new zzxk(this.zzvi, 86400000L);
        this.zzaHC = new zzxk(this.zzvi, 86400000L);
        ArrayList arrayList = new ArrayList();
        this.zzaAc = arrayList;
        arrayList.add(this.zzaHs);
        this.zzaAc.add(this.zzaHt);
        this.zzaAc.add(this.zzaHu);
        this.zzaAc.add(this.zzaHv);
        this.zzaAc.add(this.zzaHw);
        this.zzaAc.add(this.zzaAf);
        this.zzaAc.add(this.zzaAe);
        this.zzaAc.add(this.zzaAd);
        this.zzaAc.add(this.zzaHx);
        this.zzaAc.add(this.zzaHy);
        this.zzaAc.add(this.zzaHz);
        this.zzaAc.add(this.zzaHA);
        this.zzaAc.add(this.zzaHB);
        this.zzaAc.add(this.zzaHC);
        zzui();
    }

    private void onAdBreakStatusUpdated() {
        zza zzaVar = this.zzaHr;
        if (zzaVar != null) {
            zzaVar.onAdBreakStatusUpdated();
        }
    }

    private void onMetadataUpdated() {
        zza zzaVar = this.zzaHr;
        if (zzaVar != null) {
            zzaVar.onMetadataUpdated();
        }
    }

    private void onPreloadStatusUpdated() {
        zza zzaVar = this.zzaHr;
        if (zzaVar != null) {
            zzaVar.onPreloadStatusUpdated();
        }
    }

    private void onQueueStatusUpdated() {
        zza zzaVar = this.zzaHr;
        if (zzaVar != null) {
            zzaVar.onQueueStatusUpdated();
        }
    }

    private void onStatusUpdated() {
        zza zzaVar = this.zzaHr;
        if (zzaVar != null) {
            zzaVar.onStatusUpdated();
        }
    }

    private void zza(long j, JSONObject jSONObject) throws JSONException {
        int i;
        MediaStatus mediaStatus;
        boolean test = this.zzaHs.test(j);
        boolean z = true;
        boolean z2 = this.zzaHw.zzwu() && !this.zzaHw.test(j);
        if ((!this.zzaAf.zzwu() || this.zzaAf.test(j)) && (!this.zzaAe.zzwu() || this.zzaAe.test(j))) {
            z = false;
        }
        int i2 = z2 ? 2 : 0;
        if (z) {
            i2 |= 1;
        }
        if (test || (mediaStatus = this.zzaHq) == null) {
            this.zzaHq = new MediaStatus(jSONObject);
            this.zzaHp = this.zzvi.elapsedRealtime();
            i = 127;
        } else {
            i = mediaStatus.zza(jSONObject, i2);
        }
        if ((i & 1) != 0) {
            this.zzaHp = this.zzvi.elapsedRealtime();
            onStatusUpdated();
        }
        if ((i & 2) != 0) {
            this.zzaHp = this.zzvi.elapsedRealtime();
            onStatusUpdated();
        }
        if ((i & 4) != 0) {
            onMetadataUpdated();
        }
        if ((i & 8) != 0) {
            onQueueStatusUpdated();
        }
        if ((i & 16) != 0) {
            onPreloadStatusUpdated();
        }
        if ((i & 32) != 0) {
            this.zzaHp = this.zzvi.elapsedRealtime();
            onAdBreakStatusUpdated();
        }
        if ((i & 64) != 0) {
            this.zzaHp = this.zzvi.elapsedRealtime();
            onStatusUpdated();
        }
        for (zzxk zzxkVar : this.zzaAc) {
            zzxkVar.zze(j, 0);
        }
    }

    private void zzui() {
        this.zzaHp = 0L;
        this.zzaHq = null;
        for (zzxk zzxkVar : this.zzaAc) {
            zzxkVar.clear();
        }
    }

    public MediaStatus getMediaStatus() {
        return this.zzaHq;
    }

    @Override // com.google.android.gms.internal.zzwv
    protected boolean zzI(long j) {
        for (zzxk zzxkVar : this.zzaAc) {
            zzxkVar.zzf(j, 2102);
        }
        boolean z = false;
        synchronized (zzxk.zzqR) {
            Iterator<zzxk> it = this.zzaAc.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().zzwu()) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        return z;
    }

    public long zza(zzxj zzxjVar, double d, JSONObject jSONObject) throws IOException, zzb, IllegalArgumentException {
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Volume cannot be ");
            sb.append(d);
            throw new IllegalArgumentException(sb.toString());
        }
        JSONObject jSONObject2 = new JSONObject();
        long zzwg = zzwg();
        this.zzaAf.zza(zzwg, zzxjVar);
        zzap(true);
        try {
            jSONObject2.put("requestId", zzwg);
            jSONObject2.put("type", "SET_VOLUME");
            jSONObject2.put("mediaSessionId", zzuf());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("level", d);
            jSONObject2.put("volume", jSONObject3);
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException e) {
        }
        zzb(jSONObject2.toString(), zzwg, null);
        return zzwg;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042 A[Catch: JSONException -> 0x0048, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0048, blocks: (B:3:0x0012, B:7:0x0036, B:12:0x0042), top: B:17:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long zza(com.google.android.gms.internal.zzxj r7, long r8, int r10, org.json.JSONObject r11) throws java.io.IOException, com.google.android.gms.internal.zzxh.zzb {
        /*
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            long r1 = r6.zzwg()
            com.google.android.gms.internal.zzxk r3 = r6.zzaHw
            r3.zza(r1, r7)
            r7 = 1
            r6.zzap(r7)
            java.lang.String r3 = "requestId"
            r0.put(r3, r1)     // Catch: org.json.JSONException -> L48
            java.lang.String r3 = "type"
            java.lang.String r4 = "SEEK"
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L48
            java.lang.String r3 = "mediaSessionId"
            long r4 = r6.zzuf()     // Catch: org.json.JSONException -> L48
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L48
            java.lang.String r3 = "currentTime"
            double r8 = com.google.android.gms.internal.zzwy.zzK(r8)     // Catch: org.json.JSONException -> L48
            r0.put(r3, r8)     // Catch: org.json.JSONException -> L48
            java.lang.String r8 = "resumeState"
            if (r10 != r7) goto L3a
            java.lang.String r7 = "PLAYBACK_START"
        L36:
            r0.put(r8, r7)     // Catch: org.json.JSONException -> L48
            goto L40
        L3a:
            r7 = 2
            if (r10 != r7) goto L40
            java.lang.String r7 = "PLAYBACK_PAUSE"
            goto L36
        L40:
            if (r11 == 0) goto L49
            java.lang.String r7 = "customData"
            r0.put(r7, r11)     // Catch: org.json.JSONException -> L48
            goto L49
        L48:
            r7 = move-exception
        L49:
            java.lang.String r7 = r0.toString()
            r8 = 0
            r6.zzb(r7, r1, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzxh.zza(com.google.android.gms.internal.zzxj, long, int, org.json.JSONObject):long");
    }

    public long zza(zzxj zzxjVar, MediaInfo mediaInfo, boolean z, long j, long[] jArr, JSONObject jSONObject) throws IOException {
        JSONObject jSONObject2 = new JSONObject();
        long zzwg = zzwg();
        this.zzaHs.zza(zzwg, zzxjVar);
        zzap(true);
        try {
            jSONObject2.put("requestId", zzwg);
            jSONObject2.put("type", "LOAD");
            jSONObject2.put("media", mediaInfo.toJson());
            jSONObject2.put("autoplay", z);
            jSONObject2.put("currentTime", zzwy.zzK(j));
            if (jArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < jArr.length; i++) {
                    jSONArray.put(i, jArr[i]);
                }
                jSONObject2.put("activeTrackIds", jSONArray);
            }
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException e) {
        }
        zzb(jSONObject2.toString(), zzwg, null);
        return zzwg;
    }

    public long zza(zzxj zzxjVar, JSONObject jSONObject) throws IOException, zzb {
        JSONObject jSONObject2 = new JSONObject();
        long zzwg = zzwg();
        this.zzaHt.zza(zzwg, zzxjVar);
        zzap(true);
        try {
            jSONObject2.put("requestId", zzwg);
            jSONObject2.put("type", "PAUSE");
            jSONObject2.put("mediaSessionId", zzuf());
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException e) {
        }
        zzb(jSONObject2.toString(), zzwg, null);
        return zzwg;
    }

    public void zza(zza zzaVar) {
        this.zzaHr = zzaVar;
    }

    public long zzb(zzxj zzxjVar) throws IOException {
        JSONObject jSONObject = new JSONObject();
        long zzwg = zzwg();
        this.zzaAd.zza(zzwg, zzxjVar);
        zzap(true);
        try {
            jSONObject.put("requestId", zzwg);
            jSONObject.put("type", "GET_STATUS");
            if (this.zzaHq != null) {
                jSONObject.put("mediaSessionId", this.zzaHq.zzuf());
            }
        } catch (JSONException e) {
        }
        zzb(jSONObject.toString(), zzwg, null);
        return zzwg;
    }

    public long zzc(zzxj zzxjVar, JSONObject jSONObject) throws IOException, zzb {
        JSONObject jSONObject2 = new JSONObject();
        long zzwg = zzwg();
        this.zzaHu.zza(zzwg, zzxjVar);
        zzap(true);
        try {
            jSONObject2.put("requestId", zzwg);
            jSONObject2.put("type", "PLAY");
            jSONObject2.put("mediaSessionId", zzuf());
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException e) {
        }
        zzb(jSONObject2.toString(), zzwg, null);
        return zzwg;
    }

    @Override // com.google.android.gms.internal.zzww
    public final void zzcp(String str) {
        this.zzaAE.zzb("message received: %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            char c = 65535;
            switch (string.hashCode()) {
                case -1830647528:
                    if (string.equals("LOAD_CANCELLED")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1125000185:
                    if (string.equals("INVALID_REQUEST")) {
                        c = 4;
                        break;
                    }
                    break;
                case -262628938:
                    if (string.equals("LOAD_FAILED")) {
                        c = 2;
                        break;
                    }
                    break;
                case 431600379:
                    if (string.equals("INVALID_PLAYER_STATE")) {
                        c = 1;
                        break;
                    }
                    break;
                case 823510221:
                    if (string.equals("MEDIA_STATUS")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                JSONArray jSONArray = jSONObject.getJSONArray(NotificationCompat.CATEGORY_STATUS);
                if (jSONArray.length() > 0) {
                    zza(optLong, jSONArray.getJSONObject(0));
                    return;
                }
                this.zzaHq = null;
                onStatusUpdated();
                onMetadataUpdated();
                onQueueStatusUpdated();
                onPreloadStatusUpdated();
                this.zzaAd.zze(optLong, 0);
            } else if (c == 1) {
                this.zzaAE.zzf("received unexpected error: Invalid Player State.", new Object[0]);
                JSONObject optJSONObject = jSONObject.optJSONObject("customData");
                for (zzxk zzxkVar : this.zzaAc) {
                    zzxkVar.zzc(optLong, 2100, optJSONObject);
                }
            } else if (c == 2) {
                this.zzaHs.zzc(optLong, 2100, jSONObject.optJSONObject("customData"));
            } else if (c == 3) {
                this.zzaHs.zzc(optLong, 2101, jSONObject.optJSONObject("customData"));
            } else if (c == 4) {
                this.zzaAE.zzf("received unexpected error: Invalid Request.", new Object[0]);
                JSONObject optJSONObject2 = jSONObject.optJSONObject("customData");
                for (zzxk zzxkVar2 : this.zzaAc) {
                    zzxkVar2.zzc(optLong, 2100, optJSONObject2);
                }
            }
        } catch (JSONException e) {
            this.zzaAE.zzf("Message is malformed (%s); ignoring: %s", e.getMessage(), str);
        }
    }

    @Override // com.google.android.gms.internal.zzww
    public void zzd(long j, int i) {
        for (zzxk zzxkVar : this.zzaAc) {
            zzxkVar.zze(j, i);
        }
    }

    public long zzuf() throws zzb {
        MediaStatus mediaStatus = this.zzaHq;
        if (mediaStatus != null) {
            return mediaStatus.zzuf();
        }
        throw new zzb();
    }

    @Override // com.google.android.gms.internal.zzwv, com.google.android.gms.internal.zzww
    public void zzuj() {
        super.zzuj();
        zzui();
    }
}

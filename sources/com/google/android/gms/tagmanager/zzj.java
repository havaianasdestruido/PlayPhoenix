package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.internal.zzak;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
class zzj extends TrackingTag {
    private static final String ID = com.google.android.gms.internal.zzah.ARBITRARY_PIXEL.toString();
    private static final String URL = com.google.android.gms.internal.zzai.URL.toString();
    private static final String zzcsW = com.google.android.gms.internal.zzai.ADDITIONAL_PARAMS.toString();
    private static final String zzcsX = com.google.android.gms.internal.zzai.UNREPEATABLE.toString();
    static final String zzcsY;
    private static final Set<String> zzcsZ;
    private final Context mContext;
    private final zza zzcta;

    /* loaded from: classes.dex */
    public interface zza {
        HitSender zzXh();
    }

    static {
        String str = ID;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 17);
        sb.append("gtm_");
        sb.append(str);
        sb.append("_unrepeatable");
        zzcsY = sb.toString();
        zzcsZ = new HashSet();
    }

    public zzj(final Context context) {
        this(context, new zza() { // from class: com.google.android.gms.tagmanager.zzj.1
            @Override // com.google.android.gms.tagmanager.zzj.zza
            public HitSender zzXh() {
                return zzw.zzcc(context);
            }
        });
    }

    zzj(Context context, zza zzaVar) {
        super(ID, URL);
        this.zzcta = zzaVar;
        this.mContext = context;
    }

    private synchronized boolean zzjw(String str) {
        if (zzjy(str)) {
            return true;
        }
        if (zzjx(str)) {
            zzcsZ.add(str);
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.tagmanager.TrackingTag
    public void evaluateTrackingTag(Map<String, zzak.zza> map) {
        String zze = map.get(zzcsX) != null ? zzcw.zze(map.get(zzcsX)) : null;
        if (zze == null || !zzjw(zze)) {
            Uri.Builder buildUpon = Uri.parse(zzcw.zze(map.get(URL))).buildUpon();
            zzak.zza zzaVar = map.get(zzcsW);
            if (zzaVar != null) {
                Object zzj = zzcw.zzj(zzaVar);
                if (!(zzj instanceof List)) {
                    String valueOf = String.valueOf(buildUpon.build().toString());
                    Log.e(valueOf.length() != 0 ? "ArbitraryPixel: additional params not a list: not sending partial hit: ".concat(valueOf) : new String("ArbitraryPixel: additional params not a list: not sending partial hit: "));
                    return;
                }
                for (Object obj : (List) zzj) {
                    if (!(obj instanceof Map)) {
                        String valueOf2 = String.valueOf(buildUpon.build().toString());
                        Log.e(valueOf2.length() != 0 ? "ArbitraryPixel: additional params contains non-map: not sending partial hit: ".concat(valueOf2) : new String("ArbitraryPixel: additional params contains non-map: not sending partial hit: "));
                        return;
                    }
                    for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (((Map) obj).entrySet())) {
                        buildUpon.appendQueryParameter(entry.getKey().toString(), entry.getValue().toString());
                    }
                }
            }
            String uri = buildUpon.build().toString();
            this.zzcta.zzXh().sendHit(uri);
            String valueOf3 = String.valueOf(uri);
            Log.v(valueOf3.length() != 0 ? "ArbitraryPixel: url = ".concat(valueOf3) : new String("ArbitraryPixel: url = "));
            if (zze != null) {
                synchronized (zzj.class) {
                    zzcsZ.add(zze);
                    zzcr.zze(this.mContext, zzcsY, zze, "true");
                }
            }
        }
    }

    boolean zzjx(String str) {
        return this.mContext.getSharedPreferences(zzcsY, 0).contains(str);
    }

    boolean zzjy(String str) {
        return zzcsZ.contains(str);
    }
}

package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class zzv extends TrackingTag {
    private static final String ID = com.google.android.gms.internal.zzah.DATA_LAYER_WRITE.toString();
    private static final String VALUE = com.google.android.gms.internal.zzai.VALUE.toString();
    private static final String zzcue = com.google.android.gms.internal.zzai.CLEAR_PERSISTENT_DATA_LAYER_PREFIX.toString();
    private final DataLayer zzctb;

    public zzv(DataLayer dataLayer) {
        super(ID, VALUE);
        this.zzctb = dataLayer;
    }

    private void zza(zzak.zza zzaVar) {
        String zze;
        if (zzaVar == null || zzaVar == zzcw.zzYG() || (zze = zzcw.zze(zzaVar)) == zzcw.zzYL()) {
            return;
        }
        this.zzctb.zzjH(zze);
    }

    private void zzb(zzak.zza zzaVar) {
        if (zzaVar == null || zzaVar == zzcw.zzYG()) {
            return;
        }
        Object zzj = zzcw.zzj(zzaVar);
        if (zzj instanceof List) {
            for (Object obj : (List) zzj) {
                if (obj instanceof Map) {
                    this.zzctb.push((Map) obj);
                }
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.TrackingTag
    public void evaluateTrackingTag(Map<String, zzak.zza> map) {
        zzb(map.get(VALUE));
        zza(map.get(zzcue));
    }
}

package com.google.android.gms.internal;

import java.util.Map;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzcy implements zzda {
    private final zzcw zzwZ;
    private final zzje zzxa;
    private final zzhy zzxb = new zzhy() { // from class: com.google.android.gms.internal.zzcy.1
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            zzcy.this.zzwZ.zzb(zzqrVar, map);
        }
    };
    private final zzhy zzxc = new zzhy() { // from class: com.google.android.gms.internal.zzcy.2
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            zzcy.this.zzwZ.zza(zzcy.this, map);
        }
    };
    private final zzhy zzxd = new zzhy() { // from class: com.google.android.gms.internal.zzcy.3
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            zzcy.this.zzwZ.zzc(map);
        }
    };

    public zzcy(zzcw zzcwVar, zzje zzjeVar) {
        this.zzwZ = zzcwVar;
        this.zzxa = zzjeVar;
        zzc(zzjeVar);
        String valueOf = String.valueOf(this.zzwZ.zzec().zzdN());
        zzpf.d(valueOf.length() != 0 ? "Custom JS tracking ad unit: ".concat(valueOf) : new String("Custom JS tracking ad unit: "));
    }

    void zzc(zzje zzjeVar) {
        zzjeVar.zza("/updateActiveView", this.zzxb);
        zzjeVar.zza("/untrackActiveViewUnit", this.zzxc);
        zzjeVar.zza("/visibilityChanged", this.zzxd);
    }

    @Override // com.google.android.gms.internal.zzda
    public void zzc(JSONObject jSONObject, boolean z) {
        if (z) {
            this.zzwZ.zzb(this);
        } else {
            this.zzxa.zza("AFMA_updateActiveView", jSONObject);
        }
    }

    void zzd(zzje zzjeVar) {
        zzjeVar.zzb("/visibilityChanged", this.zzxd);
        zzjeVar.zzb("/untrackActiveViewUnit", this.zzxc);
        zzjeVar.zzb("/updateActiveView", this.zzxb);
    }

    @Override // com.google.android.gms.internal.zzda
    public boolean zzeg() {
        return true;
    }

    @Override // com.google.android.gms.internal.zzda
    public void zzeh() {
        zzd(this.zzxa);
    }
}

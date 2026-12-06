package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzbc extends zzbs {
    private static final String ID = com.google.android.gms.internal.zzah.LESS_THAN.toString();

    public zzbc() {
        super(ID);
    }

    @Override // com.google.android.gms.tagmanager.zzbs
    protected boolean zza(zzcv zzcvVar, zzcv zzcvVar2, Map<String, zzak.zza> map) {
        return zzcvVar.compareTo(zzcvVar2) < 0;
    }
}

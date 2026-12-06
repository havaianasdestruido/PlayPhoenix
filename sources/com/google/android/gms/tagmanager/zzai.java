package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzai extends zzbs {
    private static final String ID = com.google.android.gms.internal.zzah.GREATER_EQUALS.toString();

    public zzai() {
        super(ID);
    }

    @Override // com.google.android.gms.tagmanager.zzbs
    protected boolean zza(zzcv zzcvVar, zzcv zzcvVar2, Map<String, zzak.zza> map) {
        return zzcvVar.compareTo(zzcvVar2) >= 0;
    }
}
